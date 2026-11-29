package com.andrerinas.openheadunit.main

import android.content.Intent
import android.os.Bundle
import android.provider.Settings as SystemSettings
import android.text.InputType
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.andrerinas.openheadunit.App
import com.andrerinas.openheadunit.R
import com.andrerinas.openheadunit.utils.Settings
import com.andrerinas.openheadunit.utils.SystemIntentLauncher
import com.miauto.app.ApReusePrefs
import com.miauto.app.CarHotspotStatus
import com.miauto.app.HotspotState
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import com.google.android.material.dialog.MaterialAlertDialogBuilder

/** A guided entry point to the existing native wireless transports. */
class ConnectionSetupFragment : Fragment() {
    private val settings get() = Settings(requireContext())
    private var content: LinearLayout? = null
    private var pendingCarHotspotSetup = false

    /** 最近一次热点开关操作的结论（静默成功/失败/已拉起设置页），重新进入页面时显示。 */
    private var hotspotActionResult: String? = null;

    override fun onCreate(state: Bundle?) {
        super.onCreate(state)
        pendingCarHotspotSetup = state?.getBoolean("pending_car_hotspot") ?: false
    }
    override fun onSaveInstanceState(outState: Bundle) {
        outState.putBoolean("pending_car_hotspot", pendingCarHotspotSetup)
        super.onSaveInstanceState(outState)
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, state: Bundle?): View =
        ScrollView(requireContext()).apply {
            setBackgroundColor(color(R.color.da_background))
            isFillViewport = true
            content = LinearLayout(context).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(dp(32), dp(20), dp(32), dp(32))
            }
            addView(content)
        }

    override fun onResume() { super.onResume(); render() }
    override fun onDestroyView() { content = null; super.onDestroyView() }

    private fun render() {
        val root = content ?: return
        val scroll = root.parent as? ScrollView
        val previousScroll = scroll?.scrollY ?: 0
        root.removeAllViews()
        root.addView(MaterialToolbar(requireContext()).apply {
            title = getString(R.string.da_connection_setup)
            setTitleTextColor(color(R.color.da_text))
            setNavigationIcon(R.drawable.ic_arrow_back_white)
            setNavigationOnClickListener { findNavController().popBackStack() }
        })
        text(root, getString(R.string.setup_intro), 28)
        text(root, getString(R.string.setup_saved_details_hint), 16)
        card(root, getString(R.string.setup_choose_connection)) { box ->
            // 启动页的 Tab（在主页"已断开连接"卡片上，2026-11-17 用户决策）才是"无线/有线"的选择处；
            // 这里只保留无线两档。2026-11-29 用户决策：Wi-Fi 直连为主（兼容性最好，OPPO 也只能用直连），
            // 车载热点降为备选。
            val options = listOf(
                Triple(0, getString(R.string.setup_wi_fi_direct), getString(R.string.setup_wifi_direct_hint)),
                Triple(1, getString(R.string.setup_built_in_car_hotspot), getString(R.string.setup_car_hotspot_hint))
            )
            val wide = resources.configuration.screenWidthDp >= 850
            val choices = LinearLayout(requireContext()).apply {
                orientation = if (wide) LinearLayout.HORIZONTAL else LinearLayout.VERTICAL
            }
            box.addView(choices)
            for ((index, choice) in options.withIndex()) {
                val (mode, title, hint) = choice
                val option = LinearLayout(requireContext()).apply { orientation = LinearLayout.VERTICAL }
                choices.addView(option, if (wide) LinearLayout.LayoutParams(0, -2, 1f).apply {
                    if (index > 0) marginStart = dp(16)
                } else LinearLayout.LayoutParams(-1, -2))
                val selected = if (pendingCarHotspotSetup) mode == 1 else settings.wifiConnectionMode == 3 && settings.nativeApTransport == mode
                button(option, if (selected) "✓  $title" else title, selected) {
                    if (mode == 1) { pendingCarHotspotSetup = true; render() } else selectMode(mode)
                }
                text(option, hint, 16)
            }
        }
        if (pendingCarHotspotSetup || (settings.wifiConnectionMode == 3 && settings.nativeApTransport == 1)) {
            card(root, getString(R.string.setup_configure_hotspot)) { box ->
                // iCAR03（2026-11-29 用户决策）：车载热点是备选方式 —— 部分手机（如 OPPO Car+）连接时
                // 会关闭 Wi-Fi、只能走直连，所以默认推荐 Wi-Fi 直连；这里仍保留完整的开热点引导。
                text(box, getString(R.string.setup_hotspot_instructions), 16)
                text(box, when (com.andrerinas.openheadunit.utils.SoftApStateReader.read(requireContext())) {
                    com.andrerinas.openheadunit.aap.SoftApState.ENABLED -> getString(R.string.setup_hotspot_on)
                    com.andrerinas.openheadunit.aap.SoftApState.NOT_ENABLED -> getString(R.string.setup_hotspot_off)
                    else -> getString(R.string.setup_hotspot_unknown)
                }, 16)
                button(box, getString(R.string.setup_open_car_hotspot_settings)) { openSystem(Intent("com.android.settings.WIFI_TETHER_SETTINGS")) }
                addRewardQr(box)
                // 热点读写已收敛为“从车机读取”一个按钮（2026-11-16 用户决策）：反射通就填，
                // 不通就无障碍自动抓，都不行提示一句，不再单设“写入”入口。
                addHotspotReadButton(box)
                if (hotspotActionResult != null) text(box, hotspotActionResult!!, 16)
                button(box, if (pendingCarHotspotSetup) getString(R.string.setup_save_and_use_hotspot) else getString(R.string.setup_edit_hotspot, settings.hotspotSsid.ifEmpty { getString(R.string.setup_not_set) })) { editHotspot(pendingCarHotspotSetup) }
                // 已保存过热点凭据：不必再填一遍，一键启用该模式（0.2.9.6）。
                if (pendingCarHotspotSetup && settings.hotspotSsid.isNotBlank()) {
                    button(box, getString(R.string.setup_use_saved_hotspot, settings.hotspotSsid)) {
                        selectMode(1)
                    }
                }
                if (pendingCarHotspotSetup) text(box, getString(R.string.setup_hotspot_pending), 16)

                // 「自动开启热点」开关已移除（2026-10-30）：热点开关的所有权交还用户。
                // 该开关从来没有实现过（代码里没有任何 setWifiApEnabled/startTethering 调用），
                // 摆在这里只会让人以为 MiAuto 会替自己开关热点；而一旦真的去接管，AP 复用判定
                // 失败时 SDK 会先 stopTethering 把用户刚打开的热点关掉（实测 caller:com.miauto.app）。

                // --- AP 通道复用不再单设任何入口（2026-10-24 用户决策）---
                // 复用车机热点 = 「车载热点」连接方式本身：selectMode 写 transport=ap 并保证 flag 默认开；
                // 凭据由上方「编辑热点」对话框统一保存（同步写 ApReusePrefs）；状态展示与跳转
                // 由本卡片既有的状态文本和「打开车载热点设置」承担。偏好键不变，注入逻辑在
                // IccoaManager 建链前照常读取（transport=ap && flag=true 才注入）。
            }
        } else if (settings.wifiConnectionMode != 3) {
            card(root, getString(R.string.setup_select_mode)) { box ->
                text(box, getString(R.string.setup_existing_connection_hint), 16)
            }
        } else {
            card(root, getString(R.string.setup_prepare_car)) { box ->
                text(box, getString(R.string.setup_wifi_direct_instructions), 16)
                button(box, getString(R.string.native_local_hotspot_wifi_settings)) { openSystem(Intent(SystemSettings.ACTION_WIFI_SETTINGS)) }
                // AP/P2P 射频互斥（实测定案：热点开启时 setWifiEnabled(true) 直接失败，
                // P2P 建链报 10003/10008）。关闭热点需要系统特权（TETHER_PRIVILEGED），
                // 第三方 app 无法代做 → 探测到 ENABLED 就引导用户去系统设置手动关闭；
                // UNKNOWN 按「未开启」处理、不阻塞（见 CarHotspotStatus 的三级回退纪律）。
                if (CarHotspotStatus.probe(requireContext()) == HotspotState.ENABLED) {
                    text(box, getString(R.string.setup_p2p_hotspot_conflict_hint), 16)
                    button(box, getString(R.string.setup_p2p_turn_off_hotspot)) {
                        openSystem(Intent("com.android.settings.WIFI_TETHER_SETTINGS"))
                    }
                }
            }
        }
        card(root, getString(R.string.setup_pair_and_connect)) { box ->
            text(box, getString(R.string.setup_pair_instructions), 16)
            button(box, getString(R.string.setup_open_bluetooth_settings)) { openSystem(Intent(SystemSettings.ACTION_BLUETOOTH_SETTINGS)) }
            button(box, getString(R.string.setup_review_app_permissions)) { findNavController().navigate(R.id.permissionsFragment) }
            button(box, getString(R.string.setup_done_return_to_diauto)) { requireActivity().finish() }.isEnabled = !pendingCarHotspotSetup
        }
        scroll?.post { scroll.scrollTo(0, previousScroll) }
    }

    private fun selectMode(mode: Int) {
        pendingCarHotspotSetup = false
        // 先读旧值再写：transport 实际变化且 SDK 已初始化时，改动在本进程内不会生效
        // （IccoaManager.start() init-once，buildConfig() 只在首次初始化读 transport）。
        val oldTransport = ApReusePrefs.transport(requireContext())
        val newTransport = if (mode == 1) "ap" else "p2p"
        settings.nativeApTransport = mode
        settings.wifiConnectionMode = 3
        // 「复用车机热点」开关已删除：选「车载热点」即等于复用（transport=ap + flag 置回默认开，
        // 自愈历史上手动关过 flag 的存量设备）；Wi-Fi Direct → p2p，注入自然不生效。
        ApReusePrefs.setTransport(requireContext(), newTransport)
        if (mode == 1) ApReusePrefs.setFlag(requireContext(), true)
        val sdkLive = App.provide(requireContext()).icocaBridge.manager.isSdkInitialized()
        if (newTransport != oldTransport && sdkLive) {
            MaterialAlertDialogBuilder(requireContext(), R.style.DarkAlertDialog)
                .setTitle(getString(R.string.setup_restart_needed_title))
                .setMessage(getString(R.string.setup_restart_needed_msg))
                .setPositiveButton(getString(R.string.setup_restart_needed_now)) { _, _ -> restartApp() }
                .setNegativeButton(getString(R.string.setup_restart_needed_later), null)
                .show()
        }
        render()
    }

    /**
     * 排一个 200ms 后拉起 MainActivity 的闹钟再杀进程 —— 建链方式（transport）只在
     * SDK 首次初始化时被读取，进程死亡重启是唯一能让新模式生效的路径（见 IccoaManager
     * 的 init-once 注释）。AlarmManager 挂在系统层，不受 exitProcess 影响。
     *
     * 注意用 am.set() 而非 setExactAndAllowWhileIdle：targetSdk 31+ 无
     * SCHEDULE_EXACT_ALARM 权限时后者直接抛 SecurityException；200ms 的非精确
     * 闹钟在前台交互场景（无 doze）误差可忽略，不必为它加权限。
     */
    private fun restartApp() {
        val ctx = requireContext().applicationContext
        val pi = android.app.PendingIntent.getActivity(
            ctx, 0,
            Intent(ctx, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
            android.app.PendingIntent.FLAG_UPDATE_CURRENT or android.app.PendingIntent.FLAG_IMMUTABLE
        )
        val am = ctx.getSystemService(android.content.Context.ALARM_SERVICE) as android.app.AlarmManager
        am.set(
            android.app.AlarmManager.ELAPSED_REALTIME_WAKEUP,
            android.os.SystemClock.elapsedRealtime() + 200, pi
        )
        kotlin.system.exitProcess(0)
    }

    private fun editHotspot(select: Boolean) {
        val fields = LinearLayout(requireContext()).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(24), dp(12), dp(24), dp(12))
        }
        text(fields, getString(R.string.setup_hotspot_copy_hint), 16)
        val name = EditText(requireContext()).apply { hint = getString(R.string.setup_hotspot_name); setText(settings.hotspotSsid); setSingleLine() }
        val secret = EditText(requireContext()).apply {
            hint = getString(R.string.setup_hotspot_password); setText(settings.hotspotPassword); setSingleLine()
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
        }
        name.imeOptions = android.view.inputmethod.EditorInfo.IME_ACTION_NEXT or android.view.inputmethod.EditorInfo.IME_FLAG_NO_EXTRACT_UI
        secret.imeOptions = android.view.inputmethod.EditorInfo.IME_ACTION_DONE or android.view.inputmethod.EditorInfo.IME_FLAG_NO_EXTRACT_UI
        fun hideKeyboard() {
            val token = secret.windowToken ?: name.windowToken
            (requireContext().getSystemService(android.content.Context.INPUT_METHOD_SERVICE) as android.view.inputmethod.InputMethodManager)
                .hideSoftInputFromWindow(token, 0)
            name.clearFocus(); secret.clearFocus()
        }
        name.setOnEditorActionListener { _, action, _ ->
            if (action == android.view.inputmethod.EditorInfo.IME_ACTION_NEXT) { secret.requestFocus(); true } else false
        }
        secret.setOnEditorActionListener { _, action, _ ->
            if (action == android.view.inputmethod.EditorInfo.IME_ACTION_DONE) { hideKeyboard(); true } else false
        }
        fields.addView(name); fields.addView(secret)
        fields.addView(CheckBox(requireContext()).apply {
            text = getString(R.string.setup_show_password)
            setOnCheckedChangeListener { _, checked ->
                secret.transformationMethod = if (checked) null else android.text.method.PasswordTransformationMethod.getInstance()
                secret.setSelection(secret.text.length)
            }
        })
        val dialog = MaterialAlertDialogBuilder(requireContext(), R.style.DarkAlertDialog)
            .setTitle(getString(R.string.setup_car_hotspot_details))
            .setView(ScrollView(requireContext()).apply { addView(fields) })
            .setPositiveButton(getString(R.string.setup_save_details), null).setNegativeButton(R.string.cancel) { _, _ -> hideKeyboard() }
            .setNeutralButton(getString(R.string.setup_hide_keyboard), null).create()
        dialog.setOnShowListener {
            dialog.window?.setSoftInputMode(android.view.WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE)
            dialog.getButton(android.app.AlertDialog.BUTTON_NEUTRAL).setOnClickListener { hideKeyboard() }
            dialog.getButton(android.app.AlertDialog.BUTTON_POSITIVE).setOnClickListener {
                val ssid = name.text.toString().trim()
                val password = secret.text.toString()
                if (ssid.isEmpty() || '\u0000' in ssid || ssid.toByteArray(Charsets.UTF_8).size > 32) {
                    name.error = getString(R.string.setup_invalid_hotspot_name); return@setOnClickListener
                }
                if (password.length !in 8..63 || password.any { it.code !in 32..126 }) {
                    secret.error = getString(R.string.setup_invalid_hotspot_password); return@setOnClickListener
                }
                settings.hotspotSsid = ssid
                settings.hotspotPassword = password
                // 同一份凭据同步给 ICCOA AP 复用注入（ApReusePrefs）——热点凭据从此只有这一个编辑入口。
                ApReusePrefs.setCredentials(requireContext(), ssid, password)
                hideKeyboard()
                dialog.dismiss()
                if (select) selectMode(1) else render()
            }
        }
        dialog.show()
    }

    /** 跳系统设置页：BYD 车机的前台抢占与三级回退都由 [SystemIntentLauncher] 统一处理。 */
    private fun openSystem(intent: Intent) = SystemIntentLauncher.open(requireContext(), intent)

    /**
     * 单一入口「从车机读取热点信息」（简化版，2026-11-16）：反射读 → 不通走无障碍自动抓，
     * 覆盖读、填、返回一件事。结果以内联文本回显，无障碍未启用时提醒并代开系统页。
     */
    private fun addHotspotReadButton(box: LinearLayout) {
        val ctx = requireContext()
        button(box, getString(R.string.setup_read_car_hotspot)) {
            val viaReflection = com.miauto.app.CarHotspotConfig.readConfigOrNull(ctx)
            val readDone = fun(ssid: String?, pass: String?): Unit {
                if (!isAdded) return
                if (ssid.isNullOrBlank()) {
                    hotspotActionResult = getString(R.string.setup_read_fail_a11y)
                } else {
                    applyReadCredentials(ssid, pass ?: "")
                    hotspotActionResult = getString(R.string.setup_read_ok_a11y, ssid)
                }
                render()
            }
            if (viaReflection != null) {
                readDone(viaReflection.first, viaReflection.second)
                return@button
            }
            if (!com.miauto.app.HotspotA11yService.isEnabled(ctx)) {
                hotspotActionResult = getString(R.string.setup_read_need_a11y)
                render()
                openSystem(Intent(android.provider.Settings.ACTION_ACCESSIBILITY_SETTINGS))
                return@button
            }
            hotspotActionResult = getString(R.string.setup_read_working)
            render()
            com.miauto.app.HotspotA11yService.requestRead(ctx, readDone)
        }
    }

    /** 读取到的凭据写进本地（MiAuto 的连接凭据 + ICCOA AP 复用注入共用这一份）。 */
    private fun applyReadCredentials(ssid: String, pass: String) {
        settings.hotspotSsid = ssid
        settings.hotspotPassword = pass
        ApReusePrefs.setCredentials(requireContext(), ssid, pass)
    }

    // 「写入车机热点」按钮已移除（2026-11-16）：本车上热点模式本身拿不到握手，
    // 写通道没有实际使用场景，读通道足够。

    private fun card(parent: LinearLayout, title: String, body: (LinearLayout) -> Unit) {
        val box = LinearLayout(requireContext()).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(24), dp(20), dp(24), dp(20))
            setBackgroundResource(R.drawable.da_card)
        }
        parent.addView(box, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(20) })
        text(box, title, 22)
        body(box)
    }
    private fun text(parent: LinearLayout, value: String, size: Int, warn: Boolean = false) {
        parent.addView(TextView(requireContext()).apply {
            text = value; textSize = size.toFloat()
            setTextColor(color(if (warn) R.color.da_warn else if (size >= 22) R.color.da_text else R.color.da_muted))
            setPadding(0, dp(8), 0, dp(12))
        })
    }
    private fun button(parent: LinearLayout, title: String, selected: Boolean = false, action: () -> Unit): MaterialButton =
        MaterialButton(requireContext()).apply {
            text = title; isAllCaps = false; textSize = 18f; minHeight = dp(60); cornerRadius = dp(16)
            backgroundTintList = android.content.res.ColorStateList.valueOf(color(if (selected) R.color.da_accent else R.color.da_surface))
            setTextColor(color(if (selected) R.color.da_background else R.color.da_text))
            strokeWidth = dp(1)
            strokeColor = android.content.res.ColorStateList.valueOf(color(if (selected) R.color.da_accent else R.color.da_muted))
            setOnClickListener { action() }
            parent.addView(this, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(8) })
        }
    /** 赞赏二维码（2026-11-29 用户提供）：缩略图放在「打开车载热点设置」下方，点开可放大到屏幕 60% 宽。 */
    private fun addRewardQr(box: LinearLayout) {
        val ctx = requireContext()
        val column = LinearLayout(ctx).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(0, dp(16), 0, dp(4))
        }
        val qr = ImageView(ctx).apply {
            setImageResource(R.drawable.wechat_tip)
            adjustViewBounds = true
            scaleType = ImageView.ScaleType.FIT_CENTER
            contentDescription = getString(R.string.setup_reward_qr_desc)
            setOnClickListener { showRewardDialog() }
        }
        // 固定宽度 + adjustViewBounds：高度按原图 1:1 推导，不会被拉伸变形。
        column.addView(qr, LinearLayout.LayoutParams(dp(220), LinearLayout.LayoutParams.WRAP_CONTENT))
        column.addView(TextView(ctx).apply {
            text = getString(R.string.setup_reward_caption)
            textSize = 14f
            gravity = Gravity.CENTER
            setTextColor(color(R.color.da_muted))
            setPadding(0, dp(6), 0, 0)
        }, LinearLayout.LayoutParams(-1, -2))
        box.addView(column, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(8) })
    }

    private fun showRewardDialog() {
        val ctx = requireContext()
        val width = (resources.displayMetrics.widthPixels * 0.6f).toInt()
        val image = ImageView(ctx).apply {
            setImageResource(R.drawable.wechat_tip)
            adjustViewBounds = true
            scaleType = ImageView.ScaleType.FIT_CENTER
            contentDescription = getString(R.string.setup_reward_qr_desc)
        }
        MaterialAlertDialogBuilder(ctx)
            .setTitle(getString(R.string.setup_reward_caption))
            .setView(image, dp(24), dp(16), dp(24), 0)
            .setPositiveButton(android.R.string.ok, null)
            .show()
            .window?.setLayout(width, ViewGroup.LayoutParams.WRAP_CONTENT)
    }

    private fun dp(value: Int) = (value * resources.displayMetrics.density).toInt()
    private fun color(id: Int) = ContextCompat.getColor(requireContext(), id)
}
