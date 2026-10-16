package com.andrerinas.openheadunit.connection

import android.content.Context
import android.view.MotionEvent
import android.view.Surface
import com.andrerinas.openheadunit.utils.AppLog
import com.miauto.app.IccoaManager
import com.ucar.vehiclesdk.UCarCommon
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Bridges the MiAuto ICCOA CarLink SDK (a plain Java facade, [IccoaManager]) into DiAuto's
 * reactive architecture.
 *
 * DiAuto drives every consumer from a single `StateFlow` (see `CommManager.connectionState`);
 * the ICCOA SDK instead pushes callbacks on worker threads. This class is the adapter between
 * the two: it implements [IccoaManager.Listener], folds the raw callbacks into one observable
 * [state], and exposes the navigation stream the BYD cluster / HUD outputs consume.
 *
 * MiAuto is ICCOA-only — there is no Android Auto path at runtime — so this bridge (not
 * `CommManager`) is the source of truth for both the home screen and the projection activity.
 */
class IcocaBridge(context: Context) : IccoaManager.Listener {

    /** Coarse connection phase, mapped from the SDK's numeric state. */
    enum class Phase {
        /** Not started, or stopped by the user. */
        Idle,

        /** BLE advertising; waiting for a phone to discover us. */
        Advertising,

        /** Phone found us and is pairing / negotiating (PIN exchanged, Wi-Fi or USB negotiated). */
        Pairing,

        /** Session established; the phone may now push video. */
        Connected,
    }

    data class State(
        val phase: Phase = Phase.Idle,
        /** Pairing code to show on screen, if the SDK handed one out. */
        val pinCode: String? = null,
        val carDeviceName: String? = null,
        /** Last raw SDK log line, kept for the diagnostics screen. */
        val lastLog: String? = null,
    )

    private val _state = MutableStateFlow(State())
    val state: StateFlow<State> = _state.asStateFlow()

    private val _navigation = MutableStateFlow<UCarCommon.NavigationInfo?>(null)

    /** Latest navigation snapshot from the phone (ICCOA `NotifyNavigationInfo`). */
    val navigation: StateFlow<UCarCommon.NavigationInfo?> = _navigation.asStateFlow()

    /** The underlying SDK facade. Public so projection / navigation code can reach raw APIs. */
    val manager = IccoaManager(context.applicationContext, this)

    @Volatile
    private var started = false

    /** Starts (or restarts) the ICCOA link: SDK init once, then BLE advertising. */
    fun start() {
        if (started) {
            AppLog.i("ICCOA: start() ignored — already started; restarting advertise")
            manager.start() // init-once inside; falls through to reAdvertise()
            return
        }
        started = true
        AppLog.i("ICCOA: start()")
        updatePhase(Phase.Advertising)
        manager.start()
    }

    /** Stops advertising and tears the session down, keeping the SDK initialised for a restart. */
    fun stop() {
        if (!started) return
        started = false
        AppLog.i("ICCOA: stop()")
        manager.stop()
        _state.update { it.copy(phase = Phase.Idle, pinCode = null) }
    }

    val isStarted: Boolean get() = started

    /**
     * Drops the current session but keeps the link alive and advertising, so the phone can come
     * straight back without the user restarting the app. Backs the projection screen's disconnect
     * affordance, which must not behave like a power-off.
     */
    fun disconnectSession() {
        AppLog.i("ICCOA: disconnectSession()")
        manager.disconnectSession()
        _state.update { it.copy(phase = Phase.Advertising, pinCode = null) }
    }

    /**
     * User-triggered "refresh pairing code": re-broadcasts immediately so the phone re-prompts,
     * instead of waiting for the 30-second watchdog. The stale code is cleared at once so the
     * screen never shows a code that is already dead.
     */
    fun refreshPairing() {
        AppLog.i("ICCOA: refreshPairing()")
        manager.refreshPairing()
        _state.update { it.copy(pinCode = null) }
    }

    /** Native screen size handed to the SDK; drives the negotiated stream resolution. */
    fun setScreenSize(width: Int, height: Int) = manager.setScreenSize(width, height)

    /**
     * Hands the projection [surface] to the SDK. Idempotent: the SDK ignores a repeated call for
     * an already-casting surface, and [IccoaManager] only starts the cast once.
     */
    fun setSurface(surface: Surface) = manager.setSurface(surface)

    /**
     * Hands the projection [surface] to the SDK **along with its real pixel size**.
     *
     * The size is not cosmetic: `UCarAdapter.startCast(surface, w, h)` uses `w`/`h` only as the
     * divisor for UIBC touch mapping (`sourceX = x / w * sourceWidth`) — the decoder never sees
     * them. Passing the negotiated stream size instead of the surface's own size offsets every
     * touch (and on a portrait/landscape mismatch leaves only part of the screen clickable).
     */
    fun setSurface(surface: Surface, width: Int, height: Int) =
        manager.setSurface(surface, width, height)

    /**
     * 反向控制：把车机屏幕上的触摸事件回传给手机（ICCOA UIBC 通道）。
     *
     * 调用方（投屏页的 `OnTouchListener`）**必须返回 true** 来锁定整个手势；返回 false 的话
     * ACTION_DOWN 之后不再收到 MOVE/UP，拖拽与长按会失效、手机端还会残留按下的手指。
     *
     * 坐标用 View 内像素即可 —— `startCast(surface, w, h)` 传入的 w/h 就是 SDK 的 display 尺寸
     * 基准，而投屏 SurfaceView 是满屏的，两者坐标系一致。
     */
    fun sendTouch(event: MotionEvent): Boolean = manager.sendTouch(event)

    /** 触摸回传的累计成功次数（诊断用）。 */
    fun touchSentCount(): Int = manager.getTouchSentCount()

    /** Last PIN the SDK issued, or null. Useful when the projection activity opens late. */
    fun lastPinCode(): String? = manager.lastPinCode

    // ------------------------------------------------------------------
    // IccoaManager.Listener — called on SDK worker threads, hence the StateFlow.
    // ------------------------------------------------------------------

    override fun onLog(msg: String?) {
        AppLog.i("ICCOA: $msg")
        _state.update { it.copy(lastLog = msg) }
    }

    /**
     * SDK 的连接状态码是 `UCarConnectState.UCAR_DEVICE_*`：
     * `2` 已连接、`4` 投屏已连接、`1` 已断开、`5` 投屏已停止、`3` **连接失败**、`6/7` 手机回桌面/回前台。
     *
     * 以前把 `3` 当成"已建立"，手机端一报连接失败，车机屏幕反而显示已连接；现在按真实语义映射。
     */
    override fun onConnectionState(stateCode: Int) {
        val phase = when (stateCode) {
            2, 4 -> Phase.Connected
            1, 3, 5 -> Phase.Advertising
            else -> return // 6/7：手机回桌面 / 回前台，不改变界面阶段
        }
        AppLog.i("ICCOA: connection state $stateCode -> $phase")
        updatePhase(phase)
    }

    /** 连接失败：错误码是判断"为什么连不上"的关键，单独记一条醒目的日志。 */
    override fun onConnectFailed(errorCode: Int) {
        AppLog.w("ICCOA: connect failed, errorCode=$errorCode")
    }

    override fun onPinCode(pinCode: String?, carDeviceName: String?) {
        AppLog.i("ICCOA: pinCode=$pinCode carDeviceName=$carDeviceName")
        _state.update {
            it.copy(phase = Phase.Pairing, pinCode = pinCode, carDeviceName = carDeviceName)
        }
    }

    override fun onCastStarted() {
        AppLog.i("ICCOA: cast started")
        updatePhase(Phase.Connected)
    }

    override fun onNavigation(info: UCarCommon.NavigationInfo?) {
        _navigation.value = info
    }

    /**
     * Moves the phase and keeps the stored PIN honest: a code only means something while the SDK is
     * still pairing.
     *
     * Leaving it up after the session opens would show a code that no longer matches anything, and
     * leaving it up after a drop is worse — the phone is about to be issued a *different* one, so
     * the screen would invite the user to type a code that is already dead. Clearing on every
     * non-pairing phase is what makes the code "refresh itself" across reconnects.
     */
    private fun updatePhase(phase: Phase) {
        _state.update { current ->
            current.copy(
                phase = phase,
                pinCode = if (phase == Phase.Pairing) current.pinCode else null,
            )
        }
    }
}
