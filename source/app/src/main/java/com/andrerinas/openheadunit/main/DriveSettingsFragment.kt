package com.andrerinas.openheadunit.main

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.view.View
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.andrerinas.openheadunit.R
import com.andrerinas.openheadunit.utils.Settings
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.qplay.app.update.UpdateChecker
import com.qplay.app.update.UpdatePromptController
import com.qplay.hicar.AppSettings
import com.qplay.hicar.BluetoothAddressPolicy
import com.qplay.hicar.WirelessPreferences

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

        bindHiCarSettings(view)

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
        view?.let {
            refreshUpdateBadge(it)
            refreshHiCarSettings(it)
        }
    }

    override fun onDestroyView() {
        updateController.release()
        super.onDestroyView()
    }

    // --- HiCar 连接设置 -------------------------------------------------
    // 2026-12-05 用户要求：HiCar 的配置项从首页面板搬到「设置」页并持久化
    // （openhc-wireless / openhc-settings），首页只保留配对码、二维码和开始按钮。

    private fun bindHiCarSettings(root: View) {
        root.findViewById<View>(R.id.da_hicar_transport).setOnClickListener {
            val prefs = WirelessPreferences(requireContext())
            MaterialAlertDialogBuilder(requireContext(), R.style.DarkAlertDialog)
                .setTitle(R.string.hicar_transport)
                .setSingleChoiceItems(
                    arrayOf(getString(R.string.hicar_wireless), getString(R.string.hicar_wired)),
                    if (prefs.hicarWired) 1 else 0,
                ) { dialog, which ->
                    prefs.hicarWired = which == 1
                    dialog.dismiss()
                    onHiCarSettingChanged(root)
                }
                .show()
        }
        root.findViewById<View>(R.id.da_hicar_hotspot).setOnClickListener {
            val prefs = WirelessPreferences(requireContext())
            val checked = !prefs.carHotspot
            if (checked && !syncHiCarHotspotCredentials(prefs)) {
                Toast.makeText(requireContext(), R.string.hicar_hotspot_need_config, Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            prefs.carHotspot = checked
            onHiCarSettingChanged(root)
        }
        root.findViewById<View>(R.id.da_hicar_band).setOnClickListener {
            val prefs = WirelessPreferences(requireContext())
            prefs.carHotspotFiveGhz = !prefs.carHotspotFiveGhz
            onHiCarSettingChanged(root)
        }
        root.findViewById<View>(R.id.da_hicar_bt).setOnClickListener { editHiCarBluetoothAddress(root) }
        refreshHiCarSettings(root)
    }

    private fun refreshHiCarSettings(root: View) {
        val prefs = WirelessPreferences(requireContext())
        root.findViewById<TextView>(R.id.da_hicar_transport_value).text =
            getString(if (prefs.hicarWired) R.string.hicar_wired else R.string.hicar_wireless)
        root.findViewById<TextView>(R.id.da_hicar_hotspot_value).text =
            getString(if (prefs.carHotspot) R.string.hicar_switch_on else R.string.hicar_switch_off)
        root.findViewById<TextView>(R.id.da_hicar_band_value).text =
            getString(if (prefs.carHotspotFiveGhz) R.string.hicar_band_value_5 else R.string.hicar_band_value_24)
        val address = AppSettings(requireContext()).manualBluetoothAddress
        root.findViewById<TextView>(R.id.da_hicar_bt_value).text =
            address?.takeIf { it.isNotBlank() } ?: getString(R.string.hicar_bt_not_set)
    }

    /** 车机热点模式需要热点 SSID/密码：没配过就从「连接设置 → 车载热点」同步一份。 */
    private fun syncHiCarHotspotCredentials(prefs: WirelessPreferences): Boolean {
        if (prefs.carHotspotName.isNotEmpty() && prefs.carHotspotPassword.length >= 8) return true
        val settings = Settings(requireContext())
        val name = settings.hotspotSsid
        val password = settings.hotspotPassword
        if (name.isEmpty() || password.length < 8) return false
        prefs.carHotspotName = name
        prefs.carHotspotPassword = password
        return true
    }

    /** 配置改动后刷新界面；无线会话若已在等待/投屏，先停掉，保证下次按新参数协商。 */
    private fun onHiCarSettingChanged(root: View) {
        refreshHiCarSettings(root)
        runCatching {
            val app = requireActivity().application as? com.qplay.hicar.HiCarApp ?: return@runCatching
            if (app.wirelessIfCreated?.state?.value?.active == true) app.wireless.stop()
        }
    }

    private fun editHiCarBluetoothAddress(root: View) {
        val ctx = requireContext()
        val appSettings = AppSettings(ctx)
        val input = EditText(ctx).apply {
            hint = "AA:BB:CC:DD:EE:FF"
            inputType = InputType.TYPE_CLASS_TEXT
            setText(appSettings.manualBluetoothAddress.orEmpty())
            setSelection(text.length)
        }
        MaterialAlertDialogBuilder(ctx, R.style.DarkAlertDialog)
            .setTitle(R.string.hicar_bt_address)
            .setMessage(getString(R.string.hicar_bt_help))
            .setView(input)
            .setPositiveButton(android.R.string.ok) { _, _ ->
                val normalized = BluetoothAddressPolicy.normalize(input.text?.toString())
                if (normalized == null) {
                    Toast.makeText(ctx, R.string.hicar_bt_invalid, Toast.LENGTH_LONG).show()
                } else {
                    appSettings.manualBluetoothAddress = normalized
                    onHiCarSettingChanged(root)
                }
            }
            .setNegativeButton(android.R.string.cancel, null)
            .show()
    }

    /** 宿主 Context：视图已销毁后返回 null，控制器据此静默收口（进度对话框不可取消，泄漏会锁死界面）。 */
    private fun hostContext(): Context? = if (isAdded && view != null) context else null
    /** 红点 = UpdateChecker 里留有待提示的新版本。 */
    private fun refreshUpdateBadge(root: View) {
        val pending = context?.let { UpdateChecker.pendingRelease(it) } != null
        root.findViewById<View>(R.id.da_update_badge)?.isVisible = pending
    }
}
