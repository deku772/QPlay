package com.andrerinas.openheadunit.main

import android.content.Intent
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.FragmentActivity
import com.andrerinas.openheadunit.R
import com.andrerinas.openheadunit.connection.IcocaBridge
import com.andrerinas.openheadunit.utils.SystemIntentLauncher
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.miauto.app.AdvertiseGate
import com.miauto.app.HotspotState

/**
 * 热点闸的界面部分：弹窗、跳系统设置、Toast。
 *
 * <p>判定不在这里 —— 它在 [IcocaBridge.canAdvertise]（每一次广播前都会被问到）。这里只负责
 * 在 [IcocaBridge.hotspotBlocked] 到来时把用户引导到系统热点设置，并保证同一个 Activity 实例
 * 只打断一次。
 *
 * <p>「仍然继续」的 remembered 状态也放在 bridge 里：判定在 bridge 侧执行，30 秒空转重播同样
 * 会经过，状态跟着判定走才不会出现「界面以为跳过了、SDK 侧还在拦」的分裂。
 */
internal class HotspotAdvertisePrompt(
    private val activity: FragmentActivity,
    private val bridge: IcocaBridge,
    /** 用户选择「仍然继续」之后要走的路（回到 MainActivity 重试广播）。 */
    private val onContinueAnyway: () -> Unit,
) {

    private companion object {
        const val ACTION_TETHER_SETTINGS = "com.android.settings.WIFI_TETHER_SETTINGS"
    }

    /**
     * 本次 Activity 实例已经提示过一次。
     *
     * 语义是「同一实例只弹一次」：热点关着时广播闸会反复拦（30 秒一轮），但模态弹窗不该反复
     * 打断用户 —— 主屏的「等待开启车载热点」状态与「前往打开车载热点」按钮接着引导。
     */
    private var prompted = false

    private var dialog: AlertDialog? = null

    /**
     * 弹窗代次。`show()` 是 post 出去的（等窗口 attach），期间用户可能已经点了「去开热点」或闸
     * 已经放行 —— 代次一变，排到的那次展示就作废，避免用户从系统设置回来时撞上一个多余的弹窗。
     */
    private var generation = 0

    fun show(hotspot: HotspotState) {
        if (prompted || dialog?.isShowing == true) return
        prompted = true
        val mine = ++generation
        val uncertain = AdvertiseGate.isUncertain(hotspot)
        // 冷启动时广播闸可能早于窗口 attach 就拦下（SDK init 很快），post 一下更稳。
        activity.window.decorView.post {
            if (mine != generation) return@post
            if (activity.isFinishing || activity.isDestroyed) {
                prompted = false
                return@post
            }
            dialog = MaterialAlertDialogBuilder(activity, R.style.DarkAlertDialog)
                .setTitle(R.string.hotspot_gate_title)
                .setMessage(
                    if (uncertain) R.string.hotspot_gate_msg_unknown else R.string.hotspot_gate_msg_off
                )
                // 不可取消：热点没开就放行，等来的是一次静默失败（10003/10008）—— 让用户明确二选一。
                .setCancelable(false)
                .setPositiveButton(R.string.hotspot_gate_open_settings) { _, _ -> openSettingsFromUser() }
                .setNegativeButton(R.string.hotspot_gate_continue) { _, _ ->
                    bridge.bypassHotspotGate()
                    onContinueAnyway()
                }
                .setOnDismissListener { dialog = null }
                .show()
        }
    }

    /**
     * 用户主动要求去开热点（弹窗按钮 / 主屏按钮）。
     *
     * 先收掉弹窗：主屏上「车机还没有开始广播…」已经解释过原因，再叠一道窗只是多一次点击。
     */
    fun openSettingsFromUser() {
        dismiss()
        SystemIntentLauncher.open(activity, Intent(ACTION_TETHER_SETTINGS))
    }

    /**
     * 闸放行了：清掉「已提示」标记 —— 用户之后再把热点关掉时，还要能再提醒一次。
     *
     * 成功提示不在这里发：阶段从「等待热点」回到「广播中」的那一刻由主屏统一 Toast，
     * 这样按钮触发的恢复和热点广播触发的自动恢复共用同一句提示，不会两处重复。
     */
    fun onGatePassed() {
        prompted = false
        dismiss()
    }

    fun dismiss() {
        generation++
        dialog?.dismiss()
        dialog = null
    }
}
