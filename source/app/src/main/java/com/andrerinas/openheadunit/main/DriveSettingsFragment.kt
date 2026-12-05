package com.andrerinas.openheadunit.main

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.andrerinas.openheadunit.R
import com.andrerinas.openheadunit.utils.Settings
import com.google.android.material.appbar.MaterialToolbar
import com.qplay.app.update.UpdateChecker
import com.qplay.app.update.UpdatePromptController

/**
 * 设置根页（2026-12-05 用户要求）：拆成「通用设置」+「模式设置」两段。
 *  - 通用设置：连接设置 / 设备信息 / 自动连接 / 显示与性能 / 权限 / 关于 / 检查更新。
 *  - 模式设置：HiCar / CarLink / CarPlay 三张卡，各模式专属项点卡进 ModeSettingsFragment。
 * HiCar 的四张配置卡（连接方式/车机热点/频段/蓝牙地址）已随拆分移入「HiCar 设置」。
 */
class DriveSettingsFragment : Fragment(R.layout.fragment_drive_settings) {

    private lateinit var updateController: UpdatePromptController

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        view.findViewById<MaterialToolbar>(R.id.toolbar).setNavigationOnClickListener {
            requireActivity().finish()
        }
        mapOf(
            R.id.da_connection_setup to R.id.connectionSetupFragment,
            // 设备信息单独拎出来放在「连接设置」正下方（2026-12-02 用户要求），
            // 不再藏在「显示与性能」→ 完整列表 → 滚到底部的「信息」分类里。
            R.id.da_device_info to R.id.deviceInfoFragment,
            R.id.da_automation to R.id.autoStartFragment,
            R.id.da_display to R.id.settingsFragment,
            R.id.da_permissions to R.id.permissionsFragment,
            R.id.da_about to R.id.aboutFragment,
            // 2026-12-05：模式专属设置（HiCar / CarLink / CarPlay 各归各名下）。
            R.id.mode_settings_hicar to R.id.modeSettingsFragment,
            R.id.mode_settings_carlink to R.id.modeSettingsFragment,
            R.id.mode_settings_carplay to R.id.modeSettingsFragment,
        ).forEach { (card, destination) ->
            view.findViewById<View>(card).setOnClickListener {
                val args = Bundle().apply {
                    putString("mode", when (card) {
                        R.id.mode_settings_hicar -> "hicar"
                        R.id.mode_settings_carplay -> "carplay"
                        else -> "carlink"
                    })
                }
                findNavController().navigate(destination, args)
            }
        }

        // 检查更新：与设置列表「信息」类目共用 UpdatePromptController（门禁/对话框/文案一份实现）。
        updateController = UpdatePromptController(object : UpdatePromptController.Host {
            override fun contextOrNull(): Context? = runCatching { requireContext() }.getOrNull()
            override fun onUpdateStateChanged() = refreshUpdateBadge(view)
            override fun launchIntent(intent: Intent) {
                startActivity(intent)
            }
        })
        view.findViewById<View>(R.id.da_update).setOnClickListener { updateController.start() }
        refreshUpdateBadge(view)
    }

    override fun onResume() {
        super.onResume()
        // 红点态可能被冷启动自动检测/上一轮手动检测改变，每次回前台重取
        view?.let { refreshUpdateBadge(it) }
    }

    override fun onDestroyView() {
        updateController.release()
        super.onDestroyView()
    }

    private fun refreshUpdateBadge(view: View) {
        val badge = view.findViewById<View>(R.id.da_update_badge) ?: return
        val ctx = runCatching { requireContext() }.getOrNull() ?: return
        badge.visibility = if (UpdateChecker.pendingRelease(ctx) != null) View.VISIBLE else View.GONE
    }
}
