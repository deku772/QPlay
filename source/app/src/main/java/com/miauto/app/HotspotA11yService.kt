package com.miauto.app

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.AccessibilityServiceInfo
import android.content.ComponentName
import android.content.Context
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import com.andrerinas.openheadunit.utils.AppLog
import java.util.concurrent.atomic.AtomicReference

/**
 * 热点配置读写的 WeCar 兜底通道 —— 移植自 icar03-hotspot 的无障碍工作流（在那台车实测跑通）。
 *
 * ## 背景
 *
 * WeCar ROM 的 `getWifiApConfiguration` / `setWifiApConfiguration` 被签名权限挡死，
 * 第三方反射进不去（[CarHotspotConfig] 先试，失败才到这）。系统热点设置页是唯一
 * 读写入口，于是用无障碍自动化替代人手：**打开页面 → 抓取/填写 → 自动返回**。
 * 用户在 MiAuto 里点一个按钮，中间的页面跳转自动完成。
 *
 * ## 工作流
 *
 * **读取** [requestRead]：打开热点设置页 → 配对 title/summary 抓「热点名称 / 安全性 /
 * 密码（掩码）」→ 点开「热点密码」对话框读输入框明文 → 返回上屏。
 *
 * **写入** [requestWrite]：打开设置页 → 点「热点名称」→ 清空输入框填新名 → 确定 →
 * 点「热点密码」→ 填新密码 → 确定 → 返回。
 *
 * ## 事件纪律
 *
 * 不做轮询：`TYPE_WINDOW_STATE_CHANGED` 落到系统设置包且有待办任务时才启动流程，
 * 步骤之间用 `postDelayed` 等页面/对话框（实测 900-1100ms 稳）。读取到的明文密码
 * 只作凭据传递与日志记长度，与 icar03-hotspot 的脱敏纪律一致。
 */
class HotspotA11yService : AccessibilityService() {

    /* ---------------- 对外静态门面 ---------------- */

    /** (ssid, password) —— password 可能为空串；ssid 为 null 表示本次没读到。 */
    fun interface ReadCallback { fun onRead(ssid: String?, password: String?) }
    fun interface WriteCallback { fun onWritten(ok: Boolean, detail: String) }

    private sealed interface Job {
        data class Read(val callback: ReadCallback, val openedSettings: Boolean) : Job
        data class Write(
            val ssid: String,
            val password: String,
            val callback: WriteCallback,
            val openedSettings: Boolean,
        ) : Job
    }

    companion object {
        private const val TAG = "HotspotA11y"
        private const val SETTINGS_PKG = "com.android.settings"
        private const val STEP_DELAY_MS = 900L

        private val pendingJob = AtomicReference<Job?>(null)
        private val main = Handler(Looper.getMainLooper())

        /** 无障碍服务是否已在系统里启用（不等于已连接，onServiceConnected 才算活）。 */
        fun isEnabled(context: Context): Boolean {
            val key = runCatching {
                Settings.Secure.getString(
                    context.contentResolver, "enabled_accessibility_services"
                )
            }.getOrNull() ?: return false
            // 系统里两种写法并存：全限定（flattenToString）与短名（flattenToShortString），
            // 用 ComponentName 生成的两种形式都匹配，避免按机型/写入方式误判"未启用"。
            val cn = ComponentName(context.packageName, HotspotA11yService::class.java.name)
            return key.contains(cn.flattenToString()) || key.contains(cn.flattenToShortString())
        }

        /** 服务可达性探测：已连接的实例。 */
        @Volatile
        private var connected: HotspotA11yService? = null

        /**
         * 读取系统热点信息（反射通道失败后调用）。成功回调到主线程。
         * 内部：确认连接 → 记任务 → 打开热点设置页（等窗口事件驱动流程）。
         */
        fun requestRead(context: Context, onDone: ReadCallback) {
            val svc = connected
            if (svc == null) {
                AppLog.w("$TAG: 服务未连接（已启用=${isEnabled(context)}），无法自动读取")
                onDone.onRead(null, null)
                return
            }
            val opened = CarHotspotConfig.openTetherSettings(context)
            pendingJob.set(Job.Read(onDone, opened))
            AppLog.i("$TAG: 读取任务已排队（打开设置页=$opened）")
            if (!opened) {
                // 打不开设置页（极少见）：任务会在 2 秒后自动作废
                main.postDelayed({
                    failPending("无法打开系统热点设置页")
                }, 2000)
            }
        }

        /** 把名称/密码写进系统热点（反射通道失败后调用）。 */
        fun requestWrite(context: Context, ssid: String, password: String, onDone: WriteCallback) {
            val svc = connected
            if (svc == null) {
                AppLog.w("$TAG: 服务未连接（已启用=${isEnabled(context)}），无法自动写入")
                onDone.onWritten(false, "无障碍服务未连接，请到系统设置启用后重试")
                return
            }
            val opened = CarHotspotConfig.openTetherSettings(context)
            pendingJob.set(Job.Write(ssid, password, onDone, opened))
            AppLog.i("$TAG: 写入任务已排队（ssid=$ssid 打开设置页=$opened）")
            if (!opened) {
                main.postDelayed({
                    failPending("无法打开系统热点设置页")
                }, 2000)
            }
        }

        private fun failPending(reason: String) {
            when (val job = pendingJob.getAndSet(null)) {
                is Job.Read -> main.post { job.callback.onRead(null, null) }
                is Job.Write -> main.post { job.callback.onWritten(false, reason) }
                null -> Unit
            }
        }
    }

    /* ---------------- 服务生命周期 ---------------- */

    override fun onServiceConnected() {
        super.onServiceConnected()
        // 在 XML 配置的基础上补齐运行时 flags：REPORT_VIEW_IDS(0x10) 在本工程的 aapt2
        // framework attrs 里不存在（icar03-hotspot 的教训），不补则 viewId 探测全空。
        val info = serviceInfo ?: AccessibilityServiceInfo()
        info.eventTypes = AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED or
                AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED
        info.feedbackType = AccessibilityServiceInfo.FEEDBACK_GENERIC
        info.flags = info.flags or AccessibilityServiceInfo.FLAG_INCLUDE_NOT_IMPORTANT_VIEWS or 0x10
        info.notificationTimeout = 300
        serviceInfo = info
        connected = this
        AppLog.i("$TAG: 已连接（热点信息读写助手）")
    }

    override fun onDestroy() {
        connected = null
        failPending("服务已销毁")
        super.onDestroy()
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event == null || event.eventType != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) return
        val job = pendingJob.get() ?: return
        val pkg = event.packageName?.toString() ?: return
        if (pkg != SETTINGS_PKG) return
        // 窗口刚换到设置页，等它把列表 inflate 完再干活
        main.removeCallbacksAndMessages(STEP_TOKEN)
        main.postAtTime({ runJobNow() }, STEP_TOKEN, android.os.SystemClock.uptimeMillis() + STEP_DELAY_MS)
    }

    private val STEP_TOKEN = Any()

    override fun onInterrupt() = Unit

    /* ---------------- 读取流程 ---------------- */

    private fun runJobNow() {
        when (val job = pendingJob.get()) {
            is Job.Read -> doReadPage(job)
            is Job.Write -> doSetCredentials(job, step = 0)
            null -> Unit
        }
    }

    private fun doReadPage(job: Job.Read) {
        val all = allNodes()
        val titles = ArrayList<String>()
        val sums = ArrayList<String>()
        for (n in all) {
            val id = viewIdOf(n) ?: continue
            val t = n.text?.toString() ?: continue
            when {
                id.endsWith("id/title") -> titles.add(t.trim())
                id.endsWith("id/summary") -> sums.add(t.trim())
            }
        }
        var ssid = ""
        var passMask = ""
        val n = minOf(titles.size, sums.size)
        for (i in 0 until n) {
            val k = titles[i]
            val v = sums[i]
            if (k.contains("名称") || k.equals("name", true) || k.equals("SSID", true)) ssid = v
            else if (k.contains("密码") || k.equals("password", true)) passMask = v
        }
        if (ssid.isEmpty()) {
            finishRead(job, ssid, null, maskKept = true)
            return
        }
        // 有名称 → 顺手点开「热点密码」拿明文（成功的话连密码也一起回填）
        val pwdRow = findByText(all, "热点密码")
        val target = pwdRow?.let { clickableParent(it) }
        val clicked = target != null && target.performAction(AccessibilityNodeInfo.ACTION_CLICK)
        AppLog.v("$TAG: 读取：点开密码对话框=$clicked")
        if (clicked) {
            main.postDelayed({
                val pass = readDialogEditTextText()
                goBack()
                main.postDelayed({ finishRead(job, ssid, pass, maskKept = false) }, 600)
            }, STEP_DELAY_MS)
        } else {
            finishRead(job, ssid, null, maskKept = true)
        }
    }

    /** 密码对话框里的输入框明文；WeCar 版本实测 EditText 里放的是真实密码。 */
    private fun readDialogEditTextText(): String? {
        for (n in allNodes()) {
            val cls = n.className?.toString() ?: ""
            if (n.isEditable || cls.endsWith("EditText")) {
                val t = n.text?.toString()
                if (!t.isNullOrBlank()) {
                    AppLog.v("$TAG: 读到密码明文（${t.length} 位）")
                    return t
                }
            }
        }
        return null
    }

    private fun finishRead(job: Job.Read, ssid: String, password: String?, maskKept: Boolean) {
        if (pendingJob.getAndSet(null) != null) {
            AppLog.i("$TAG: 读取完成 ssid=${ssid.ifEmpty { "(空)" }} 密码=${if (maskKept) "未取到明文" else "已取到"}")
            if (job.openedSettings) goBack()
            main.post { job.callback.onRead(ssid.ifEmpty { null }, password) }
        }
    }

    /* ---------------- 写入流程 ---------------- */

    private fun doSetCredentials(job: Job.Write, step: Int) {
        val label = if (step == 0) "热点名称" else "热点密码"
        val value = if (step == 0) job.ssid else job.password
        if (step == 1 && value.isEmpty()) {
            finishWrite(job, true, "名称已写入，密码留空（保持开放网络或原密码）")
            return
        }
        val all = allNodes()
        val row = findByText(all, label)
        val target = row?.let { clickableParent(it) }
        val clicked = target != null && target.performAction(AccessibilityNodeInfo.ACTION_CLICK)
        AppLog.v("$TAG: 写入：点开「$label」=$clicked")
        if (!clicked) {
            finishWrite(job, false, "找不到「$label」入口（系统页面结构与预期不符）")
            return
        }
        main.postDelayed({ doSetDialog(job, step, value) }, STEP_DELAY_MS)
    }

    private fun doSetDialog(job: Job.Write, step: Int, value: String) {
        val all = allNodes()
        val edit = all.firstOrNull { n ->
            val cls = n.className?.toString() ?: ""
            n.isEditable || cls.endsWith("EditText")
        }
        if (edit == null) {
            finishWrite(job, false, "对话框里没找到输入框")
            return
        }
        val args = Bundle()
        args.putCharSequence(
            AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE, value
        )
        val set = edit.performAction(AccessibilityNodeInfo.ACTION_SET_TEXT, args)
        AppLog.v("$TAG: 写入 ${if (step == 0) "名称" else "密码"} = $set")

        val btn = all.firstOrNull { n ->
            if (!n.isClickable()) return@firstOrNull false
            val id = viewIdOf(n)
            val t = n.text?.toString() ?: ""
            (id != null && (id.endsWith("button1") || id.endsWith("button_positive"))) ||
                    t.contains("确定") || t.contains("保存") || t.equals("OK", true)
        }
        if (btn != null) btn.performAction(AccessibilityNodeInfo.ACTION_CLICK)
        else AppLog.w("$TAG: 没找到确认按钮（对话框结构变化？）")

        if (step == 0) {
            main.postDelayed({ doSetCredentials(job, 1) }, 1100)
        } else {
            main.postDelayed({ finishWrite(job, true, "名称与密码已写入车机热点") }, 800)
        }
    }

    private fun finishWrite(job: Job.Write, ok: Boolean, detail: String) {
        if (pendingJob.getAndSet(null) != null) {
            AppLog.i("$TAG: 写入${if (ok) "[OK]" else "[FAIL]"} $detail")
            if (job.openedSettings) goBack()
            main.post { job.callback.onWritten(ok, detail) }
        }
    }

    /* ---------------- 节点工具 ---------------- */

    private fun goBack() {
        performGlobalAction(GLOBAL_ACTION_BACK)
    }

    private fun allNodes(): List<AccessibilityNodeInfo> {
        val root = rootInActiveWindow ?: return emptyList()
        val out = ArrayList<AccessibilityNodeInfo>()
        collect(root, out, 0)
        return out
    }

    private fun collect(node: AccessibilityNodeInfo, out: MutableList<AccessibilityNodeInfo>, depth: Int) {
        if (depth > 30) return
        out.add(node)
        for (i in 0 until node.childCount) {
            node.getChild(i)?.let { collect(it, out, depth + 1) }
        }
    }

    private fun viewIdOf(n: AccessibilityNodeInfo): String? = n.viewIdResourceName

    private fun findByText(all: List<AccessibilityNodeInfo>, text: String): AccessibilityNodeInfo? =
        all.firstOrNull { it.text?.toString()?.contains(text) == true }

    private fun clickableParent(n: AccessibilityNodeInfo): AccessibilityNodeInfo? {
        var cur: AccessibilityNodeInfo? = n
        repeat(4) {
            cur?.let { c -> if (c.isClickable()) return c }
            cur = cur?.parent
        }
        return cur
    }
}
