package com.andrerinas.openheadunit.main

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.andrerinas.openheadunit.R
import com.google.android.material.appbar.MaterialToolbar
import com.miauto.app.update.UpdateChecker
import com.miauto.app.update.UpdatePromptController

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
            R.id.da_about to R.id.aboutFragment
        ).forEach { (button, destination) ->
            view.findViewById<View>(button).setOnClickListener { findNavController().navigate(destination) }
        }

        // 检查更新：与设置列表「信息」类目共用 UpdatePromptController（门禁/对话框/文案一份实现）。
        // 入口放在设置根层，不再要求用户钻进「显示与性能」再滚到列表底部。
        updateController = UpdatePromptController(object : UpdatePromptController.Host {
            override fun contextOrNull(): Context? = hostContext()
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

    /** 宿主 Context：视图已销毁后返回 null，控制器据此静默收口（进度对话框不可取消，泄漏会锁死界面）。 */
    private fun hostContext(): Context? = if (isAdded && view != null) context else null

    /** 红点 = UpdateChecker 里留有待提示的新版本。 */
    private fun refreshUpdateBadge(root: View) {
        val pending = context?.let { UpdateChecker.pendingRelease(it) } != null
        root.findViewById<View>(R.id.da_update_badge)?.isVisible = pending
    }
}
