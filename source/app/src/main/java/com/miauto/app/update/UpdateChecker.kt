package com.miauto.app.update

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import com.andrerinas.openheadunit.utils.AppLog
import java.util.concurrent.atomic.AtomicBoolean

/**
 * 更新检测/下载的调度编排（技术方案 §5.7）。
 *
 * - 触发点：**冷启动后台延迟触发**（调用方在 App.onCreate 里排，避开启动关键路径）
 *   + 设置页「检查更新」手动按钮（先手动、后自动，灰度节奏）。
 * - **in-flight 守卫**：同一时刻最多一次检测、一次下载（手动按钮在检测中显示进行中状态）。
 * - 总开关：`Settings.Global` `miauto_update_check`（默认 0/关，灰度期），
 *   数据源开关 `miauto_update_source`（`html`|`api`，默认 `html`）——
 *   **每次现读**（工程铁律：只在启动时读一次会导致「连着手机改开关永不生效」）。
 * - 节流：自动检测 ≥24h 一次；失败退避（连续失败翻倍，封顶 7 天）。
 * - 会话门禁：**提示与安装都受 §5.6 硬门禁** —— 是否「会话中」只认
 *   [com.miauto.app.IccoaManager.isCastActive()]，本类不自行推断。
 */
object UpdateChecker {

    /** 总开关（`Settings.Global`，默认关）。 */
    const val KEY_ENABLE = "miauto_update_check"

    /** 数据源开关（`Settings.Global`：`html` 默认 / `api` 兜底）。 */
    const val KEY_SOURCE = "miauto_update_source"

    const val SOURCE_HTML = "html"
    const val SOURCE_API = "api"

    private const val PREFS_NAME = "miauto_update_state"
    private const val KEY_LAST_CHECK_TS = "last_check_ts"
    private const val KEY_FAIL_STREAK = "fail_streak"
    private const val KEY_PENDING_VERSION = "pending_version"
    private const val KEY_PENDING_APK = "pending_apk_url"
    private const val KEY_PENDING_SHA = "pending_sha_url"

    private const val AUTO_INTERVAL_MS = 24L * 60 * 60 * 1000
    private const val MAX_BACKOFF_MS = 7L * 24 * 60 * 60 * 1000
    private const val MAX_BACKOFF_STREAK = 5

    private val checkInFlight = AtomicBoolean(false)
    private val downloadInFlight = AtomicBoolean(false)

    /** 下载→安装的分阶段回调（主线程）。 */
    sealed class Stage {
        object Downloading : Stage()
        object Installing : Stage()
        object Installed : Stage()

        /**
         * 需要拉起系统安装界面。
         *
         * @param pmFailure 静默安装失败的 pm 错误码（无提权通道时为 null）——
         *   UI 据此区分「无 root/Shizuku」与「静默装失败」两种回退提示
         */
        data class NeedsSystem(
            val intent: Intent,
            val reason: String,
            val pmFailure: String? = null
        ) : Stage()

        /**
         * @param kind 失败分类（UI 按 kind 映射文案，见 [UpdateFailKind]）；
         *   reason 仅进日志
         */
        data class Failed(
            val reason: String,
            val kind: UpdateFailKind = UpdateFailKind.OTHER
        ) : Stage()
    }

    fun isChecking(): Boolean = checkInFlight.get()

    fun isDownloading(): Boolean = downloadInFlight.get()

    /** 总开关每次现读（灰度期默认关）。 */
    fun isEnabled(context: Context): Boolean {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.JELLY_BEAN_MR1) return false
        return try {
            Settings.Global.getString(context.contentResolver, KEY_ENABLE) == "1"
        } catch (_: Exception) {
            false
        }
    }

    /** 数据源每次现读：`api` 走 API 兜底，其余（含 null）走网页。 */
    fun sourceName(context: Context): String {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.JELLY_BEAN_MR1) return SOURCE_HTML
        return try {
            Settings.Global.getString(context.contentResolver, KEY_SOURCE) ?: SOURCE_HTML
        } catch (_: Exception) {
            SOURCE_HTML
        }
    }

    /**
     * 会话门禁事实源（唯一）：投屏/连接会话活跃期间不提示、不安装。
     */
    fun isCastActive(context: Context): Boolean =
        com.andrerinas.openheadunit.App.provide(context).icocaBridge.manager.isCastActive()

    /** 待提示的新版本（设置页红点/徽标的数据源）；无则 null。 */
    fun pendingRelease(context: Context): RemoteRelease? {
        val prefs = prefs(context)
        val version = prefs.getString(KEY_PENDING_VERSION, null) ?: return null
        val apk = prefs.getString(KEY_PENDING_APK, null) ?: return null
        val sha = prefs.getString(KEY_PENDING_SHA, null) ?: return null
        return RemoteRelease(version, apk, sha)
    }

    /**
     * 手动/自动检测入口。
     *
     * @param manual true 表示用户点按钮（结果必须回调给 UI）；false 表示冷启动自动检测
     *               （只更新红点态，不弹窗）
     */
    fun check(context: Context, manual: Boolean, onResult: (UpdateDecision) -> Unit) {
        if (!checkInFlight.compareAndSet(false, true)) {
            // 撞车（冷启动检测与手动点击同时发生）：必须回调，否则手动入口的进度对话框会永久挂起。
            // 回调 InvalidSource 让 UI 提示「稍后重试」，日志说明真实原因。
            AppLog.i("更新检测：已有检测在飞行，忽略本次请求（manual=$manual）")
            if (manual) postMain { onResult(UpdateDecision.InvalidSource) }
            return
        }
        val appCtx = context.applicationContext
        Thread({
            try {
                val decision = runCheck(appCtx)
                postMain { onResult(decision) }
            } catch (e: Exception) {
                AppLog.w("更新检测：未预期异常 ${e.javaClass.simpleName}: ${e.message}")
                postMain { onResult(UpdateDecision.InvalidSource) }
            } finally {
                checkInFlight.set(false)
            }
        }, "miauto-update-check").start()
    }

    /**
     * 冷启动自动检测：开关关 / 会话中 / 节流未到，任一不满足直接跳过（静默）。
     */
    fun maybeAutoCheck(context: Context) {
        val appCtx = context.applicationContext
        if (!isEnabled(appCtx)) return
        if (isCastActive(appCtx)) {
            AppLog.i("更新检测：投屏会话进行中，跳过本轮自动检测")
            return
        }
        val prefs = prefs(appCtx)
        val last = prefs.getLong(KEY_LAST_CHECK_TS, 0L)
        if (last > 0L) {
            val interval = backoffInterval(prefs.getInt(KEY_FAIL_STREAK, 0))
            if (System.currentTimeMillis() - last < interval) return
        }
        AppLog.i("更新检测：冷启动自动检测触发（数据源=${sourceName(appCtx)}）")
        check(appCtx, manual = false) { decision ->
            if (decision is UpdateDecision.UpdateAvailable) {
                AppLog.i("更新检测：发现新版本 ${decision.release.versionName}，设置页红点已置位")
            }
        }
    }

    /** 下载 + 校验 + 安装分发。下载在后台线程，安装分发回主线程（root 授权弹窗需要）。 */
    fun downloadAndInstall(
        context: Context,
        release: RemoteRelease,
        onStage: (Stage) -> Unit
    ) {
        if (!downloadInFlight.compareAndSet(false, true)) {
            // 同上：撞车也要回调，别让 UI 的进度对话框挂起
            AppLog.i("更新下载：已有下载在飞行，忽略本次请求")
            postMain { onStage(Stage.Failed("download already in flight")) }
            return
        }
        val appCtx = context.applicationContext
        Thread({
            try {
                postMain { onStage(Stage.Downloading) }
                when (val result = UpdateDownloader(appCtx).download(release)) {
                    is UpdateDownloader.Result.Failure -> {
                        AppLog.w("更新下载：失败（${result.reason}）")
                        postMain { onStage(Stage.Failed(result.reason, result.kind)) }
                        downloadInFlight.set(false)
                    }
                    is UpdateDownloader.Result.Success -> dispatchInstall(appCtx, result, onStage)
                }
            } catch (e: Exception) {
                AppLog.w("更新下载：未预期异常 ${e.javaClass.simpleName}: ${e.message}")
                postMain { onStage(Stage.Failed(e.message ?: "unknown")) }
                downloadInFlight.set(false)
            }
        }, "miauto-update-download").start()
    }

    /**
     * 安装分发编排（下载在后台线程发起，本方法再起一条分发线程）。
     *
     * 线程契约（见 [InstallDispatcher]）：
     *  - 会话重查 + 同签名预校验：只读/PM 调用，走分发线程（后台）；
     *  - 提权通道（root/Shizuku 授权弹窗）：回主线程；
     *  - `pm install`（阻塞数秒）：再起后台线程，结果回主线程 —— 不压主线程防 ANR。
     */
    private fun dispatchInstall(
        context: Context,
        downloaded: UpdateDownloader.Result.Success,
        onStage: (Stage) -> Unit
    ) {
        val dispatcher = InstallDispatcher(context)
        Thread({
            try {
                // 分发层会话重查（方案 §5.6「UI 层 + 分发层双重拦」）：UI 只在点击时查过一次，
                // 而下载要 30–60s —— 期间用户开始投屏的话，root/Shizuku 静默装会杀进程重启，
                // 等于主动制造断链黑屏（本 App 最不可触碰的不变量）。安装包保留，会话结束后重试。
                if (isCastActive(context)) {
                    AppLog.w("更新安装：下载完成但投屏会话已开始，推迟安装（安装包已保留）")
                    postMain {
                        onStage(Stage.Failed("cast session active", UpdateFailKind.CAST_ACTIVE))
                    }
                    downloadInFlight.set(false)
                    return@Thread
                }
                if (!dispatcher.signatureOk(downloaded.apk)) {
                    postMain {
                        onStage(Stage.Failed("signature mismatch", UpdateFailKind.SIGNATURE_MISMATCH))
                    }
                    downloadInFlight.set(false)
                    return@Thread
                }
                postMain {
                    onStage(Stage.Installing)
                    val via = dispatcher.privilegedChannel() // root/Shizuku 授权弹窗（主线程）
                    if (via == null) {
                        AppLog.i("更新安装：无 root/Shizuku 提权通道，回退系统安装界面")
                        onStage(
                            Stage.NeedsSystem(
                                dispatcher.systemInstallIntent(downloaded.apk),
                                "shell install unavailable"
                            )
                        )
                        downloadInFlight.set(false)
                        return@postMain
                    }
                    Thread({
                        try {
                            when (val r = dispatcher.silentInstall(downloaded.apk, via)) {
                                is InstallDispatcher.Result.InstalledSilently -> {
                                    AppLog.i("更新安装：静默安装成功，进程即将被系统结束")
                                    postMain {
                                        clearPending(context)
                                        onStage(Stage.Installed)
                                        downloadInFlight.set(false)
                                    }
                                }
                                is InstallDispatcher.Result.NeedsSystemInstaller -> {
                                    postMain {
                                        onStage(Stage.NeedsSystem(r.intent, r.reason, r.pmFailure))
                                        downloadInFlight.set(false)
                                    }
                                }
                            }
                        } catch (e: Exception) {
                            AppLog.w("更新安装：未预期异常 ${e.javaClass.simpleName}: ${e.message}")
                            postMain {
                                onStage(Stage.Failed(e.message ?: "unknown"))
                                downloadInFlight.set(false)
                            }
                        }
                    }, "miauto-update-install").start()
                }
            } catch (e: Exception) {
                AppLog.w("更新安装：分发未预期异常 ${e.javaClass.simpleName}: ${e.message}")
                postMain { onStage(Stage.Failed(e.message ?: "unknown")) }
                downloadInFlight.set(false)
            }
        }, "miauto-update-dispatch").start()
    }

    private fun runCheck(context: Context): UpdateDecision {
        val source = if (sourceName(context) == SOURCE_API) GiteeApiSource() else GiteeHtmlSource()
        val remote = try {
            source.fetchLatest()
        } catch (e: Exception) {
            AppLog.w("更新检测：数据源抛异常 ${e.javaClass.simpleName}: ${e.message}")
            null
        }
        val local = localVersionName(context)
        val decision = UpdatePolicy(local).decide(remote)
        persist(context, decision)
        return decision
    }

    private fun persist(context: Context, decision: UpdateDecision) {
        val prefs = prefs(context)
        val editor = prefs.edit()
        editor.putLong(KEY_LAST_CHECK_TS, System.currentTimeMillis())
        when (decision) {
            is UpdateDecision.UpToDate -> {
                editor.putInt(KEY_FAIL_STREAK, 0)
                editor.remove(KEY_PENDING_VERSION)
                editor.remove(KEY_PENDING_APK)
                editor.remove(KEY_PENDING_SHA)
                AppLog.i("更新检测：已是最新版本（本地 ${localVersionName(context)}）")
            }
            is UpdateDecision.InvalidSource -> {
                editor.putInt(KEY_FAIL_STREAK, prefs.getInt(KEY_FAIL_STREAK, 0) + 1)
                AppLog.i("更新检测：数据源无效，本轮静默放弃（连续失败 ${prefs.getInt(KEY_FAIL_STREAK, 0) + 1} 次）")
            }
            is UpdateDecision.UpdateAvailable -> {
                editor.putInt(KEY_FAIL_STREAK, 0)
                editor.putString(KEY_PENDING_VERSION, decision.release.versionName)
                editor.putString(KEY_PENDING_APK, decision.release.apkUrl)
                editor.putString(KEY_PENDING_SHA, decision.release.sha256Url)
                AppLog.i("更新检测：发现新版本 ${decision.release.versionName}（本地 ${localVersionName(context)}）")
            }
        }
        editor.apply()
    }

    private fun clearPending(context: Context) {
        prefs(context).edit()
            .remove(KEY_PENDING_VERSION)
            .remove(KEY_PENDING_APK)
            .remove(KEY_PENDING_SHA)
            .apply()
    }

    /** 失败退避：连续失败翻倍，封顶 7 天。 */
    internal fun backoffInterval(failStreak: Int): Long {
        val streak = failStreak.coerceIn(0, MAX_BACKOFF_STREAK)
        val interval = AUTO_INTERVAL_MS shl streak
        return minOf(interval, MAX_BACKOFF_MS)
    }

    private fun localVersionName(context: Context): String =
        try {
            context.packageManager.getPackageInfo(context.packageName, 0).versionName ?: ""
        } catch (_: Exception) {
            ""
        }

    private fun prefs(context: Context): SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private fun postMain(block: () -> Unit) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            block()
        } else {
            Handler(Looper.getMainLooper()).post(block)
        }
    }
}
