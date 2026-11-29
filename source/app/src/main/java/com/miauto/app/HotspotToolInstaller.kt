package com.miauto.app

import android.content.Context
import android.content.Intent
import android.os.Handler
import android.os.Looper
import com.andrerinas.openheadunit.utils.AppLog
import com.miauto.app.update.InstallDispatcher
import java.io.File

/**
 * 「关闭车机热点」工具（icar03-hotspot，com.icar03.hotspot）的分发安装器。
 *
 * 车机上没有任何应用商店，用户要求主页点击即装（不扫码、不 ADB 推送）。方案：APK 内置
 * assets（v1.3 已定型，约 41KB，对包体无感），点击后复制到 cacheDir 交给
 * [InstallDispatcher]：有 root/Shizuku → `pm install` 静默装；否则回退系统安装界面
 * （FileProvider content URI，Android 8+ 需一次性「允许安装未知应用」授权 —— 与应用内
 * OTA 更新同一条通道，provider_paths 的 cache-path 已覆盖 cacheDir）。
 *
 * 与 InstallDispatcher 常规编排（UpdateChecker）的差异：目标包**不是 MiAuto 自身**，
 * 同签名预校验（signatureOk）必须跳过 —— 静默 `pm install` 对第三方 APK 本就合法
 * （pm 只校验目标包自身，不校验调用方），这里不复用那条编排只取其通道与回退。
 */
object HotspotToolInstaller {

    /** icar03-hotspot 的包名（仓库 app/AndroidManifest.xml，与车机已装版本一致）。 */
    const val PACKAGE = "com.icar03.hotspot"

    /** assets 内的 APK 路径与文件名（随 icar03-hotspot 发版同步更新；v1.3 修复「只能关不能开」并在开机/每次开启前自动固定名称密码）。 */
    private const val ASSET_PATH = "hotspot/iCar03-HotspotControl-v1.3.apk"

    private val main = Handler(Looper.getMainLooper())

    /** 工具是否已安装（PackageManager 只读调用，任意线程安全）。 */
    fun installed(context: Context): Boolean = try {
        context.packageManager.getPackageInfo(PACKAGE, 0) != null
    } catch (_: Exception) {
        false
    }

    /** 直接拉起工具（已安装时用；包被禁用或无 launcher 入口时返回 false）。 */
    fun launch(context: Context): Boolean {
        return try {
            val intent = context.packageManager.getLaunchIntentForPackage(PACKAGE)
            if (intent == null) {
                AppLog.i("热点工具：${PACKAGE} 无 launcher 入口（包被禁用？）")
                return false
            }
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
            true
        } catch (t: Throwable) {
            AppLog.w("热点工具拉起失败: $t")
            false
        }
    }

    /**
     * 安装（线程契约同 [InstallDispatcher]：主线程探通道 —— root/Shizuku 授权弹窗只在
     * 主线程弹；`pm install` 阻塞数秒，放后台线程防 ANR）。
     *
     * 系统安装界面路径弹出后**不回调** —— 安装器自己看得见界面，无需 Toast；
     * 静默装成功回调 [onSilentInstalled]（主线程）；无法继续时回调 [onFailed]（主线程）。
     */
    fun install(
        context: Context,
        onSilentInstalled: () -> Unit,
        onFailed: (String) -> Unit
    ) {
        val dispatcher = InstallDispatcher(context)
        val channel = dispatcher.privilegedChannel()
        Thread {
            var failure: String? = null
            var silent = false
            try {
                val apk = copyFromAssets(context)
                val result = if (channel != null) {
                    dispatcher.silentInstall(apk, channel)
                } else {
                    InstallDispatcher.Result.NeedsSystemInstaller(
                        dispatcher.systemInstallIntent(apk), "no privileged channel"
                    )
                }
                when (result) {
                    is InstallDispatcher.Result.InstalledSilently -> {
                        AppLog.i("热点工具：$channel 静默安装完成")
                        silent = true
                    }
                    is InstallDispatcher.Result.NeedsSystemInstaller -> {
                        if (!InstallDispatcher.canRequestPackageInstalls(context)) {
                            AppLog.i("热点工具：未授权「允许安装未知应用」，先引导授权（授权后重按按钮继续）")
                            try {
                                context.startActivity(
                                    InstallDispatcher.unknownSourcesIntent(context)
                                        .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                )
                            } catch (t: Throwable) {
                                AppLog.w("热点工具：未知来源授权页拉起失败: $t")
                                failure = "unknown sources settings unavailable"
                            }
                        } else {
                            context.startActivity(
                                result.intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                            )
                            // 系统安装界面已在前台，安装结果由用户在该界面完成，这里不再回调。
                        }
                    }
                }
            } catch (t: Throwable) {
                AppLog.w("热点工具安装失败: $t")
                failure = t.message ?: "install failed"
            }
            val fail = failure
            val done = silent
            main.post {
                if (fail != null) onFailed(fail) else if (done) onSilentInstalled()
            }
        }.start()
    }

    /** assets → cacheDir/hotspot/（provider_paths 的 cache-path 已覆盖；每次覆盖写，幂等）。 */
    private fun copyFromAssets(context: Context): File {
        val dir = File(context.cacheDir, "hotspot").apply { mkdirs() }
        val out = File(dir, ASSET_PATH.substringAfterLast('/'))
        context.assets.open(ASSET_PATH).use { input ->
            out.outputStream().use { output -> input.copyTo(output) }
        }
        AppLog.i("热点工具 APK 就绪：${out.absolutePath} (${out.length()}B)")
        return out
    }
}
