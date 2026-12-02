package com.andrerinas.openheadunit.main

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.andrerinas.openheadunit.App
import com.andrerinas.openheadunit.R
import com.andrerinas.openheadunit.aap.AapService
import com.andrerinas.openheadunit.carlife.CarLifeProjectionActivity
import com.andrerinas.openheadunit.connection.IcocaBridge
import com.andrerinas.openheadunit.icoca.IcocaProjectionActivity
import com.andrerinas.openheadunit.utils.AppLog
import com.andrerinas.openheadunit.utils.OwnScreenStart
import com.andrerinas.openheadunit.utils.ProjectionMode
import com.andrerinas.openheadunit.utils.SystemHome
import com.andrerinas.openheadunit.utils.Settings
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.miauto.app.update.UpdatePromptController
import kotlinx.coroutines.launch

/**
 * The car's standby screen for MiAuto.
 *
 * Unlike DiAuto, whose standby screen drives an Android Auto connection, this screen is a status
 * board for the ICCOA CarLink (Xiaomi CarWith) link. The link advertises itself continuously, so
 * there is nothing to start: the screen simply mirrors the [IcocaBridge] phase and surfaces the
 * pairing code the moment the SDK issues one.
 *
 * That is why there are no "start pairing" / "pair with Bluetooth" buttons — the phone initiates
 * everything, exactly like HiCar and Honor CarLink. The only control that can appear is a
 * contextual "Open projection" button, and only while a phone is already connected, so that
 * backing out of the projection screen is not a dead end.
 */
class HomeFragment : Fragment() {
    private val app get() = App.provide(requireContext())

    private lateinit var updateController: UpdatePromptController

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, state: Bundle?): View =
        inflater.inflate(R.layout.fragment_home, container, false)

    override fun onResume() {
        super.onResume()
        // WiFi 站点 IP 可能在设置页/系统设置里变化，回到首页刷新一次（iCAR03，2026-11-28）。
        updateIpAddress()
        setupModeSelection()
    }

    /** 三模式选择（CarLink / CarLife / CarPlay）：切换即持久化 + 更新提示文本。 */
    private fun setupModeSelection() {
        val currentMode = ProjectionMode.current(requireContext())
        updateModeHint(currentMode)
        highlightModeButton(currentMode)

        view?.findViewById<Button>(R.id.mode_carlink)?.setOnClickListener { switchMode(ProjectionMode.CARLINK) }
        view?.findViewById<Button>(R.id.mode_carlife)?.setOnClickListener { switchMode(ProjectionMode.CARLIFE) }
        view?.findViewById<Button>(R.id.mode_carplay)?.setOnClickListener { switchMode(ProjectionMode.CARPLAY) }
    }

    private fun switchMode(mode: ProjectionMode) {
        ProjectionMode.save(requireContext(), mode)
        updateModeHint(mode)
        highlightModeButton(mode)
        AppLog.i("HomeFragment: mode switched to $mode")
    }

    private fun highlightModeButton(mode: ProjectionMode) {
        val ctx = requireContext()
        view?.findViewById<Button>(R.id.mode_carlink)?.setBackgroundColor(
            if (mode == ProjectionMode.CARLINK) ctx.getColor(com.andrerinas.openheadunit.R.color.da_accent) else ctx.getColor(com.andrerinas.openheadunit.R.color.da_surface)
        )
        view?.findViewById<Button>(R.id.mode_carlife)?.setBackgroundColor(
            if (mode == ProjectionMode.CARLIFE) ctx.getColor(com.andrerinas.openheadunit.R.color.da_accent) else ctx.getColor(com.andrerinas.openheadunit.R.color.da_surface)
        )
        view?.findViewById<Button>(R.id.mode_carplay)?.setBackgroundColor(
            if (mode == ProjectionMode.CARPLAY) ctx.getColor(com.andrerinas.openheadunit.R.color.da_accent) else ctx.getColor(com.andrerinas.openheadunit.R.color.da_surface)
        )
    }

    private fun updateModeHint(mode: ProjectionMode) {
        val hint = view?.findViewById<TextView>(R.id.mode_hint) ?: return
        hint.text = when (mode) {
            ProjectionMode.CARLINK -> getString(R.string.mode_carlink_desc)
            ProjectionMode.CARLIFE -> getString(R.string.mode_carlife_desc)
            ProjectionMode.CARPLAY -> getString(R.string.mode_carplay_desc)
        }
    }

    override fun onDestroyView() {
        // 进度对话框 setCancelable(false)：视图销毁后必须收口，否则挂住 Activity 锁死界面。
        if (::updateController.isInitialized) updateController.release()
        super.onDestroyView()
    }

    /** 赞赏二维码放大弹窗：二维码小图在卡片里点开看，方便手机扫；下方附开发者微信。 */
    private fun showRewardDialog() {
        val size = (resources.displayMetrics.widthPixels * 0.55f).toInt()
        val pad = size / 24
        val image = ImageView(requireContext()).apply {
            setImageResource(R.drawable.wechat_tip)
            adjustViewBounds = true
            scaleType = ImageView.ScaleType.FIT_CENTER
            setPadding(pad, pad, pad, pad)
            layoutParams = ViewGroup.LayoutParams(size, ViewGroup.LayoutParams.WRAP_CONTENT)
        }
        // 0.3.10：赞助码下面直接给开发者微信，方便用户扫码后加好友反馈问题。
        val wechat = TextView(requireContext()).apply {
            text = getString(R.string.setup_developer_wechat)
            textSize = 16f
            setTextColor(ContextCompat.getColor(requireContext(), R.color.da_text))
            gravity = android.view.Gravity.CENTER
            setTextIsSelectable(true) // 长按可复制微信号
            setPadding(pad, 0, pad, pad)
        }
        val container = android.widget.LinearLayout(requireContext()).apply {
            orientation = android.widget.LinearLayout.VERTICAL
            gravity = android.view.Gravity.CENTER_HORIZONTAL
            addView(image)
            addView(wechat)
        }
        MaterialAlertDialogBuilder(requireContext())
            .setView(container)
            .setPositiveButton(android.R.string.ok, null)
            .show()
    }

    /**
     * 首页常驻显示车机在已连接 WiFi 上的 IP + adb 端口 5555，省掉另开工具查地址。
     * 用 station IP（不是热点/AP 地址）—— adb connect <ip>:5555 走的就是这个网段。
     * 读不到时给一句提示而不是空白，避免司机误以为功能坏了。
     */
    private fun updateIpAddress() {
        val root = view ?: return
        val ip = com.andrerinas.openheadunit.utils.NetworkAddresses.stationIpv4(requireContext())
        root.findViewById<TextView>(R.id.home_ip_address)?.text =
            if (ip.isNullOrBlank()) getString(R.string.home_ip_unavailable)
            else getString(R.string.home_ip_address, ip)
    }

    override fun onViewCreated(view: View, state: Bundle?) {
        updateIpAddress()
        // 首页左上角：品牌名后直接跟版本号（0.2.9.6 用户要求，便于一眼确认装的是哪版）。
        view.findViewById<TextView>(R.id.version_label)?.text =
            "v" + com.andrerinas.openheadunit.BuildConfig.VERSION_NAME
        // 赞赏二维码（0.3.1 用户要求）：放在首页状态卡右半边，点开可放大扫码。
        view.findViewById<View>(R.id.reward_qr)?.setOnClickListener { showRewardDialog() }
        view.findViewById<View>(R.id.settings_button).setOnClickListener {
            startActivity(Intent(requireContext(), SettingsActivity::class.java))
        }
        // 软件更新检测升级（iCAR03，2026-11-28 用户要求）：首页直达，与设置页共用
        // UpdatePromptController（会话门禁/in-flight 守卫/不可取消进度框/下载安装全在一处）。
        updateController = UpdatePromptController(object : UpdatePromptController.Host {
            override fun contextOrNull(): Context? = if (isAdded && view != null) context else null
            override fun onUpdateStateChanged() = Unit
            override fun launchIntent(intent: Intent) { startActivity(intent) }
        })
        view.findViewById<View>(R.id.update_check_button)?.setOnClickListener {
            updateController.start()
        }
        // 无线/有线 Tab（iCAR03，2026-11-17 用户决策：通道严格互斥，切 Tab 即生效）：
        // · 选无线 → 关 USB 检测（插线不抢连接），只走 BLE 广播 + P2P/热点；
        // · 选有线 → 停广播（手机扫不到、不会弹窗），只开 USB 检测，插线即连；拔线即停不回无线。
        // 切换时若另一条通道正连着（方案 A）：立即断开会话再按新通道重启链路。
        view.findViewById<com.google.android.material.button.MaterialButtonToggleGroup>(R.id.link_mode_tabs)?.let { tabs ->
            tabs.check(if (app.settings.usbLinkPreferred) R.id.link_mode_usb else R.id.link_mode_wireless)
            tabs.addOnButtonCheckedListener { _, checkedId, isChecked ->
                if (!isChecked) return@addOnButtonCheckedListener
                val wantUsb = checkedId == R.id.link_mode_usb
                if (app.settings.usbLinkPreferred == wantUsb) return@addOnButtonCheckedListener
                app.settings.usbLinkPreferred = wantUsb
                AppLog.i("Home: 连接方式 Tab → ${if (wantUsb) "USB 有线" else "无线"}（严格互斥：断开当前连接并切换通道）")
                app.icocaBridge.switchLinkChannel(wantUsb)
                render(app.icocaBridge.state.value)
            }
        }
        // 分辨率档（iCAR03，2026-11-17）：主页直接选 2K/1080p，默认 2K（把协商画布等比
        // 放大到长边 2560，手机端按更高分辨率编码、车机缩放显示）；1080p = 面板原生档。
        // 画布在 SDK init 时定死 → 改档需重连生效：正在会话则立即断开（与通道切换同一套
        // 语义），下次连接按新档协商。
        view.findViewById<com.google.android.material.button.MaterialButtonToggleGroup>(R.id.cast_resolution_tabs)?.let { tabs ->
            tabs.check(if (app.settings.castResolution == 1) R.id.cast_resolution_1080 else R.id.cast_resolution_2k)
            tabs.addOnButtonCheckedListener { _, checkedId, isChecked ->
                if (!isChecked) return@addOnButtonCheckedListener
                val want1080 = checkedId == R.id.cast_resolution_1080
                if (app.settings.castResolution == (if (want1080) 1 else 0)) return@addOnButtonCheckedListener
                app.settings.castResolution = if (want1080) 1 else 0
                AppLog.i("Home: 投屏分辨率档 → ${if (want1080) "1080p" else "2K"}（改档需重连生效）")
                app.icocaBridge.reinitForResolution()
                Toast.makeText(requireContext(), R.string.cast_res_changed, Toast.LENGTH_SHORT).show()
                render(app.icocaBridge.state.value)
            }
        }
        // 投屏帧率快捷档（移植自 ICCOA demo 的配置驱动理念）：30/60 直接切，与设置页 castFps 同源。
        // 只写偏好即可 —— buildConfig 在下次 SDK init/重连时读取；会话中不打断当前连接。
        view.findViewById<com.google.android.material.button.MaterialButtonToggleGroup>(R.id.cast_fps_tabs)?.let { tabs ->
            tabs.check(if (app.settings.castFps == 60) R.id.cast_fps_60 else R.id.cast_fps_30)
            tabs.addOnButtonCheckedListener { _, checkedId, isChecked ->
                if (!isChecked) return@addOnButtonCheckedListener
                val want60 = checkedId == R.id.cast_fps_60
                val fps = if (want60) 60 else 30
                if (app.settings.castFps == fps) return@addOnButtonCheckedListener
                app.settings.castFps = fps
                AppLog.i("Home: 投屏帧率 → ${fps}fps（下次连接生效）")
                render(app.icocaBridge.state.value)
            }
        }
        // 热点控制工具（iCAR03，2026-11-29 由「关闭工具」更名为「控制工具」）：「热点控制工具」App（com.icar03.hotspot）内置分发。
        // 已装 → 直接拉起；未装 → assets 复制 APK 后走 InstallDispatcher（root/Shizuku 静默装，
        // 否则系统安装界面 —— 与应用内 OTA 同一条通道，首次需一次性「允许安装未知应用」授权）。
        view.findViewById<View>(R.id.hotspot_tool_button)?.setOnClickListener {
            val ctx = requireContext().applicationContext
            if (com.miauto.app.HotspotToolInstaller.installed(ctx)) {
                if (!com.miauto.app.HotspotToolInstaller.launch(ctx)) {
                    Toast.makeText(ctx, R.string.hotspot_tool_failed, Toast.LENGTH_SHORT).show()
                }
            } else {
                com.miauto.app.HotspotToolInstaller.install(
                    ctx,
                    onSilentInstalled = {
                        Toast.makeText(ctx, R.string.hotspot_tool_installed, Toast.LENGTH_SHORT).show()
                    },
                    onFailed = {
                        Toast.makeText(ctx, R.string.hotspot_tool_failed, Toast.LENGTH_SHORT).show()
                    }
                )
            }
        }
        // 手动打开系统热点设置（iCAR03，2026-11-29）：车机 ROM 各异，内置「热点控制工具」未必
        // 适配所有机型；给一个直连系统热点页的入口，让用户自行打开并固定热点（仅提示、不强制）。
        view.findViewById<View>(R.id.hotspot_system_settings_button)?.setOnClickListener {
            com.andrerinas.openheadunit.utils.SystemIntentLauncher.open(
                requireContext(),
                android.content.Intent("com.android.settings.WIFI_TETHER_SETTINGS")
            )
        }
        // Going back to the car does not tear down a connection or disable reconnect. It must
        // actually reach the car's own launcher though — moveTaskToBack() only revealed whatever
        // happened to be behind us (often this very app, when a service started it at boot).
        view.findViewById<View>(R.id.exit_button).setOnClickListener {
            SystemHome.go(requireContext())
        }
        view.findViewById<View>(R.id.wifi_button).setOnClickListener { openProjection() }
        // Disconnect lives here rather than on the mirror: the projection page is a full-screen
        // phone image with no room for a control that cannot be mis-hit (an overlay button there
        // swallowed its own taps and leaked the rest to the phone). Ends the session *and* stops
        // the link — no auto-reconnect — so the card flips to "Disconnected" + "Connect".
        view.findViewById<View>(R.id.disconnect_button)?.setOnClickListener {
            AppLog.i("Home: disconnect tapped — ending the session")
            app.icocaBridge.disconnectSession()
        }
        // Manual "Connect": the link is deliberately stopped after a user-initiated disconnect
        // (no advertising at all, so the phone cannot come back by itself). This is the only way
        // to bring it back — hence a first-class button rather than a settings item.
        //
        // 三种「没在广播」的态共用这颗按钮，语义各不相同：
        //   已断开 → 恢复广播（`connect()`）；等待热点 → 去系统设置开热点；
        //   热点已就绪 → **现在才起链**（热点开关归用户，MiAuto 不自动接管）。
        view.findViewById<View>(R.id.connect_button)?.setOnClickListener {
            when (app.icocaBridge.state.value.phase) {
                IcocaBridge.Phase.WaitingForHotspot -> (activity as? MainActivity)?.retryLinkStart()
                IcocaBridge.Phase.HotspotReady -> (activity as? MainActivity)?.startLinkFromReady()
                else -> if (!app.icocaBridge.connect()) {
                    Toast.makeText(requireContext(), R.string.da_connect_failed, Toast.LENGTH_SHORT).show()
                }
            }
        }
        // Manual "refresh pairing code". The link already re-broadcasts itself every 30 seconds,
        // but a car has no keyboard and a phone whose dialog was dismissed will not come back on
        // its own — this gives the driver an immediate retry without waiting out the cycle.
        view.findViewById<View>(R.id.refresh_pin_button)?.setOnClickListener {
            app.icocaBridge.refreshPairing()
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                app.icocaBridge.state.collect { render(it) }
            }
        }

        // Keep the AA service alive so the process (and with it the BLE advertisement) is not
        // reaped while the car sits on the standby screen.
        if (app.settings.autoStartOnBoot || app.settings.autoStartOnScreenOn) {
            ContextCompat.startForegroundService(requireContext(), Intent(requireContext(), AapService::class.java))
        }
    }

    /**
     * Paints one link state onto the standby screen.
     *
     * The pairing code is driven purely by the presence of a code, not by the phase: the SDK hands
     * one out a moment after the phone starts pairing and withdraws it once the session is up, so
     * keying the visibility off the value itself keeps the card from flickering through phases.
     */
    private fun render(state: IcocaBridge.State) {
        val view = view ?: return

        val status = when (state.phase) {
            IcocaBridge.Phase.Idle,
            IcocaBridge.Phase.Advertising -> getString(R.string.da_ready)

            // 有线档：车机不广播、只等数据线 —— 说「等待手机连接」会让司机去手机上找这台车。
            IcocaBridge.Phase.AwaitingUsb -> getString(R.string.da_waiting_usb)

            // 车载热点模式但热点没开：车机**没有**在广播，说「就绪」会让司机拿着手机白等。
            IcocaBridge.Phase.WaitingForHotspot -> getString(R.string.da_waiting_hotspot)
            // 热点已开但还没起链（等用户点连接）—— 同样不是在广播，不能显示「等待手机连接」。
            IcocaBridge.Phase.HotspotReady -> getString(R.string.da_hotspot_ready)
            IcocaBridge.Phase.Disconnected -> getString(R.string.da_stopped)
            IcocaBridge.Phase.Pairing -> getString(R.string.da_connecting)
            IcocaBridge.Phase.Connected -> getString(R.string.da_connected)
        }
        view.findViewById<TextView>(R.id.connection_status)?.text = status

        // 热点提示（iCAR03，2026-11-29 修订：车载热点改为推荐方式）：
        // · 「车载热点」连接方式（ap）：热点开着是正常态，给正向提示；关着时明确提示去打开并固定
        //   ——不再要求用户关闭（关掉反而连不上）；
        // · Wi-Fi 直连（p2p）：热点与 P2P 抢射频，开着用温和文案提醒「可能连不上」，仅作建议；
        // · USB 有线档：不抢射频，只提示热点已关。
        // 任一档都不阻塞连接动作 —— 热点开关只是提示，用户可自行决定。
        view.findViewById<TextView>(R.id.hotspot_notice)?.let { notice ->
            val carHotspotMode = !app.settings.usbLinkPreferred &&
                app.settings.wifiConnectionMode == 3 && app.settings.nativeApTransport == 1
            val hotspotState = com.miauto.app.CarHotspotStatus.probe(requireContext())
            val hotspotOn = hotspotState == com.miauto.app.HotspotState.ENABLED
            when {
                carHotspotMode && hotspotOn -> {
                    notice.setText(R.string.hotspot_ap_on_notice)
                    notice.setTextColor(ContextCompat.getColor(requireContext(), R.color.da_ok))
                }
                carHotspotMode && hotspotState == com.miauto.app.HotspotState.UNKNOWN -> {
                    // 部分车机 ROM 读不到 AP 状态：不能断言「已关闭」，只提示自行确认。
                    notice.setText(R.string.hotspot_ap_unknown_notice)
                    notice.setTextColor(ContextCompat.getColor(requireContext(), R.color.da_muted))
                }
                carHotspotMode -> {
                    // 车载热点方式但热点没开：这是最常见的「配好了却连不上」原因，给出可执行指引。
                    notice.setText(R.string.hotspot_ap_off_notice)
                    notice.setTextColor(ContextCompat.getColor(requireContext(), R.color.da_warn))
                }
                !app.settings.usbLinkPreferred && hotspotOn -> {
                    notice.setText(R.string.hotspot_on_warning)
                    notice.setTextColor(ContextCompat.getColor(requireContext(), R.color.da_warn))
                }
                else -> {
                    // USB 档不关心热点；只有 Wi-Fi 直连档才用「热点已关，射频可用」这句。
                    notice.setText(
                        if (app.settings.usbLinkPreferred) R.string.hotspot_usb_notice
                        else R.string.hotspot_off_notice
                    )
                    notice.setTextColor(ContextCompat.getColor(requireContext(), R.color.da_muted))
                }
            }
        }

        // 热点关闭工具按钮：装好后从「安装」翻成「打开」（installer 只装不拉起，装完给个明确入口）。
        view.findViewById<TextView>(R.id.hotspot_tool_button)?.let { button ->
            button.setText(
                if (com.miauto.app.HotspotToolInstaller.installed(requireContext()))
                    R.string.hotspot_tool_open else R.string.hotspot_tool_install
            )
        }

        // Null-tolerant lookups: the layout has an orientation-specific variant, and a missing view
        // must never take the standby screen down while it is the only thing the driver can see.
        val code = state.pinCode
        val codeBlock = view.findViewById<View>(R.id.pairing_code_block)
        if (codeBlock != null) {
            if (code.isNullOrBlank()) {
                codeBlock.visibility = View.GONE
            } else {
                view.findViewById<TextView>(R.id.pairing_code)?.text = code
                codeBlock.visibility = View.VISIBLE
            }
        }

        val connected = state.phase == IcocaBridge.Phase.Connected
        view.findViewById<View>(R.id.wifi_button)?.visibility =
            if (connected) View.VISIBLE else View.GONE

        // Disconnecting only makes sense while there is a session to end.
        view.findViewById<View>(R.id.disconnect_button)?.visibility =
            if (connected) View.VISIBLE else View.GONE

        // Stopped by the user: the car is no longer advertising, so "Connect" is the only way back.
        // 「等待开启车载热点」「热点已就绪」同属「没在广播」—— 复用这颗按钮，文案与动作按阶段区分。
        // 阶段与「SDK 是否真的起链」的一致性由 IcocaBridge.refreshHotspotReadiness() 统一收敛：
        // 热点恢复时它以 isAdvertisingArmed 为准把界面拉回 HotspotReady。这里只读 state，
        // 不再额外读实时字段兜底 —— 冷启动 / 刚点连接的窗口会把正常起链误判成「还没连接」。
        val stopped = state.phase == IcocaBridge.Phase.Disconnected
        val waitingHotspot = state.phase == IcocaBridge.Phase.WaitingForHotspot
        val hotspotReady = state.phase == IcocaBridge.Phase.HotspotReady
        view.findViewById<View>(R.id.connect_button)?.let { button ->
            button.visibility = if (stopped || waitingHotspot || hotspotReady) View.VISIBLE else View.GONE
            (button as? TextView)?.setText(
                if (waitingHotspot) R.string.hotspot_gate_open_settings else R.string.da_reconnect
            )
        }

        // Refresh is pointless once a session is up, so it is the mirror image of "Open projection".
        // While stopped, waiting for the hotspot or holding a ready one, there is nothing to
        // refresh either — advertising is off entirely. Same for the wired tab: no broadcast to
        // refresh, so the button would only ever report a failure.
        view.findViewById<View>(R.id.refresh_pin_button)?.visibility =
            if (connected || stopped || waitingHotspot || hotspotReady ||
                state.phase == IcocaBridge.Phase.AwaitingUsb
            ) View.GONE else View.VISIBLE

        // The instructions under the card change with the state: while stopped, telling the driver
        // to "open CarWith and tap this car" would be actively wrong — the car is not advertising.
        view.findViewById<TextView>(R.id.hint_text)?.setText(
            when {
                stopped -> R.string.da_stopped_hint
                waitingHotspot -> R.string.da_waiting_hotspot_hint
                hotspotReady -> R.string.da_hotspot_ready_hint
                state.phase == IcocaBridge.Phase.AwaitingUsb -> R.string.da_waiting_usb_hint
                // 有线档：车机已完全静默，插线是唯一入口 —— 给司机的主指引就是插线。
                app.settings.usbLinkPreferred -> R.string.link_mode_usb_hint
                else -> R.string.da_hint
            }
        )
    }

    private fun openProjection() {
        // REORDER_TO_FRONT: the mirror lives in its own task, so this either re-creates it (first
        // time) or just brings the existing instance forward — surface and decoder stay as they are.
        OwnScreenStart.start(requireActivity(), IcocaProjectionActivity.intent(requireContext()))
    }

    companion object {
        // Retained for existing automation entry points; self projection has no standby control.
    }
}
