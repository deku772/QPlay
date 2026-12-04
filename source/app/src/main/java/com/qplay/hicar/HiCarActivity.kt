package com.qplay.hicar

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.addCallback
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import io.github.gcbond.openhc.platform.media.VideoDecoder
import io.github.gcbond.openhc.platform.net.VpnConsent
import kotlinx.coroutines.launch

/**
 * HiCar 第三种连接方式的入口页：插上华为/荣耀手机走有线投屏。
 *
 * 连接的调度全部在 [ConnectionController]（从 OpenHC 移植）；本页只做三件事：
 * 把状态画成字、把解码器的 Surface 交给 [ProjectionView]、把触摸转发给手机。
 */
class HiCarActivity : ComponentActivity() {

    private lateinit var controller: ConnectionController
    private lateinit var projection: ProjectionView
    private lateinit var overlay: LinearLayout
    private lateinit var statusText: TextView
    private lateinit var pinText: TextView
    private lateinit var action: Button
    private var autoStartOffered = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        controller = HiCarHost.controller(this)

        val root = FrameLayout(this).apply { setBackgroundColor(Color.BLACK) }
        projection = ProjectionView(this).apply {
            visibility = View.GONE
            onInput = { input -> controller.sendInput(input) }
        }
        root.addView(projection, FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT))

        overlay = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(64, 64, 64, 64)
        }
        statusText = TextView(this).apply {
            setTextColor(Color.WHITE)
            textSize = 20f
            gravity = Gravity.CENTER
        }
        pinText = TextView(this).apply {
            setTextColor(Color.WHITE)
            textSize = 56f
            gravity = Gravity.CENTER
            visibility = View.GONE
        }
        action = Button(this).apply {
            text = "开始连接"
            setOnClickListener { toggleConnection() }
        }
        overlay.addView(
            TextView(this).apply {
                setTextColor(Color.WHITE)
                textSize = 26f
                gravity = Gravity.CENTER
                text = "HiCar（USB 有线）"
            },
        )
        overlay.addView(statusText)
        overlay.addView(pinText)
        overlay.addView(
            action,
            LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
                topMargin = 48
            },
        )
        overlay.addView(
            TextView(this).apply {
                setTextColor(Color.parseColor("#9E9E9E"))
                textSize = 14f
                gravity = Gravity.CENTER
                setPadding(0, 32, 0, 0)
                text = "用 USB 数据线把手机接到车机。首次连接手机上会弹出授权/连接码。"
            },
        )
        root.addView(overlay, FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT))
        setContentView(root)

        onBackPressedDispatcher.addCallback(this) {
            if (controller.state.value.active) controller.stop() else finish()
        }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch { controller.state.collect { render(it) } }
                launch { controller.decoder.collect { decoder -> attachDecoder(decoder) } }
                launch {
                    controller.touchResets.collect { key ->
                        if (key != 0) projection.resetTouches()
                    }
                }
            }
        }

        // 已插好线就直接开始，否则等用户点按钮。
        controller.checkPlug { plugged ->
            if (plugged && !autoStartOffered) {
                autoStartOffered = true
                runOnUiThread { startConnection() }
            }
        }
    }

    private fun toggleConnection() {
        if (controller.state.value.active) {
            controller.stop()
        } else {
            startConnection()
        }
    }

    private fun startConnection() {
        when (val consent = VpnConsent.check(this)) {
            VpnConsent.Status.Granted -> begin()
            is VpnConsent.Status.NeedsUserConsent -> startActivityForResult(consent.intent, VPN_REQUEST)
            is VpnConsent.Status.Unavailable -> statusText.text = "这台车机不能用有线连接：${consent.reason}"
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == VPN_REQUEST && resultCode == RESULT_OK) begin()
    }

    private fun begin() {
        ContextCompat.startForegroundService(this, Intent(this, ConnectionService::class.java))
        controller.start()
    }

    private fun attachDecoder(decoder: VideoDecoder?) {
        // 有画面才显示投影层；解码器建不起来时状态里会写原因。
        projection.attachDecoder(decoder)
        projection.visibility = if (decoder != null) View.VISIBLE else View.GONE
    }

    private fun render(state: ConnectionUiState) {
        projection.setVideoSize(state.videoWidth, state.videoHeight)
        val projecting = state.phase == Phase.PROJECTING
        overlay.visibility = if (projecting && state.firstFrame) View.GONE else View.VISIBLE
        projection.visibility = if (projecting) View.VISIBLE else View.GONE

        pinText.visibility = if (state.pinCode != null) View.VISIBLE else View.GONE
        pinText.text = state.pinCode.orEmpty()

        action.text = if (state.active) "停止" else "开始连接"

        val step = state.step?.let { " · ${stepText(it)}" }.orEmpty()
        statusText.text = when {
            state.decoderProblem != null -> "解码器不可用：${state.decoderProblem}"
            state.notice != null -> noticeText(state.notice)
            projecting -> if (state.firstFrame) "投屏中" else "已连接，等待画面$step"
            state.pinCode != null -> "请在手机上输入连接码"
            else -> "${phaseText(state.phase)}$step"
        }
    }

    private fun phaseText(phase: Phase): String = when (phase) {
        Phase.IDLE -> "未连接"
        Phase.PREPARING -> "准备中"
        Phase.WAITING_FOR_PHONE -> "请插上手机"
        Phase.USB_DEBUGGING_ON -> "请关掉手机的 USB 调试"
        Phase.WAITING_USB_PERMISSION -> "请在系统弹框里允许 USB 访问"
        Phase.CONFIRM_ON_PHONE -> "请在手机上确认连接"
        Phase.CONNECTING -> "正在连接"
        Phase.PAIRING -> "首次配对"
        Phase.PROJECTING -> "投屏中"
        Phase.STOPPING -> "正在断开"
        Phase.REPLUG_REQUIRED -> "请拔线等 5 秒再插"
    }

    private fun stepText(step: Step): String = when (step) {
        Step.USB_PERMISSION_PHONE -> "手机端 USB 授权"
        Step.USB_PERMISSION_NETWORK -> "网络端 USB 授权"
        Step.SENDING_CAR_INFO -> "发送车机信息"
        Step.PHONE_SWITCH -> "等待手机切换"
        Step.PHONE_SWITCH_SLOW -> "手机切换较慢"
        Step.OPENING_NETWORK -> "建立网络"
        Step.WAITING_PHONE_LINK -> "等待手机连上"
        Step.HANDSHAKE -> "握手"
        Step.WAITING_AUTH -> "等待认证"
        Step.AUTHENTICATING -> "认证中"
        Step.DEVICE_SESSION -> "设备会话"
        Step.WAITING_PROJECTION -> "等待投屏"
        Step.NEGOTIATING -> "协商画面"
        Step.REPLUG_UNPLUG -> "请拔线"
        Step.REPLUG_WAIT -> "等待重新插入"
    }

    private fun noticeText(notice: Notice): String = when (notice) {
        Notice.IdentityMissing -> "缺少 HiCar 身份文件（identity），无法连接"
        is Notice.IdentityInvalid -> "身份文件不可用：${notice.reason}"
        Notice.VpnConsentRequired -> "需要允许 QPlay 使用 VPN 才能有线连接"
        is Notice.VpnUnavailable -> "VPN 不可用：${notice.reason}"
        is Notice.TrustStoreCorrupt -> "配对记录损坏：${notice.reason}"
        is Notice.TrustStoreUnavailable -> "配对记录不可用：${notice.reason}"
        is Notice.StartFailed -> "启动失败：${notice.reason}"
        is Notice.Ended -> "上次连接结束：${notice.cause}"
    }

    private companion object {
        const val VPN_REQUEST = 7
    }
}
