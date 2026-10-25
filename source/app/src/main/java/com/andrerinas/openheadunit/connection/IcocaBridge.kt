package com.andrerinas.openheadunit.connection

import android.content.Context
import android.graphics.Bitmap
import android.os.SystemClock
import android.view.MotionEvent
import android.view.Surface
import android.view.SurfaceView
import com.andrerinas.openheadunit.utils.AppLog
import com.miauto.app.IccoaManager
import com.ucar.vehiclesdk.UCarCommon
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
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

        /**
         * The user (here or on the phone) ended the session on purpose: advertising is stopped and
         * nothing reconnects on its own until the home screen's "Connect" button is pressed.
         *
         * Distinct from [Idle], which means "not started yet" — the standby screen shows a Connect
         * action here, whereas Idle is the pre-first-start state.
         */
        Disconnected,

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
    )

    private val _state = MutableStateFlow(State())
    val state: StateFlow<State> = _state.asStateFlow()

    private val _navigation = MutableStateFlow<UCarCommon.NavigationInfo?>(null)

    /** Latest navigation snapshot from the phone (ICCOA `NotifyNavigationInfo`). */
    val navigation: StateFlow<UCarCommon.NavigationInfo?> = _navigation.asStateFlow()

    /**
     * “The phone went back to its own launcher” — i.e. the driver pressed Home (or swiped home) on
     * the mirrored phone. The car is expected to follow it home; this is the *only* on-screen way
     * back to the car UI, which is why the projection screen has no separate “car home” button.
     *
     * A hot [SharedFlow] with no replay: the interest is “this just happened”, and a stale replay
     * would bounce the car home again the next time the mirror opens.
     */
    private val _carHomeRequested = MutableSharedFlow<Unit>(
        replay = 0,
        extraBufferCapacity = 1,
        onBufferOverflow = BufferOverflow.DROP_OLDEST,
    )
    val carHomeRequested: SharedFlow<Unit> = _carHomeRequested.asSharedFlow()

    /**
     * When the car last followed a `GO_TO_DESKTOP` report, and when the cast last (re)started —
     * the two inputs [PhoneGoHomePolicy] needs.
     *
     * Plain fields are enough: [IccoaManager] funnels every callback through its main-thread
     * `Handler` (`main.post` for both `onCastStarted` and `onConnectionState`), so both are written
     * and read on the car's main thread and can never be observed half-updated.
     */
    private var lastGoHomeAtMs: Long? = null
    private var lastCastStartedAtMs: Long? = null

    /**
     * Fires whenever the SDK re-attaches the decoder to a surface (`onCastStarted`).
     *
     * Not the same as [state] becoming [Phase.Connected]: when the driver comes back to the mirror
     * the phase is *already* Connected, so a state-based signal would never fire again. The
     * projection screen uses this as the start of its "first frame is coming" timer — the picture
     * lands ~1.2 s later (see `IccoaManager.onSurfaceDestroyed` for the measurement).
     */
    private val _castStarted = MutableSharedFlow<Unit>(
        replay = 0,
        extraBufferCapacity = 1,
        onBufferOverflow = BufferOverflow.DROP_OLDEST,
    )
    val castStarted: SharedFlow<Unit> = _castStarted.asSharedFlow()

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

    /**
     * 屏幕方向变更后重建协商画布（会话级生效）。
     *
     * UCarConfig 的 screen/video 尺寸只在 SDK init 时灌入、运行期改不了，而 start() 在
     * sdkInitialized 后只走 reAdvertise —— 不拆 SDK 的话「改了方向、重连还是老方向」。
     * 这里拆掉当前会话并 deInit，下一次 start() 会带新画布完整重init。
     */
    fun reinitForOrientation() {
        started = false
        AppLog.i("ICCOA: reinitForOrientation — tearing down for a fresh canvas")
        _state.update { it.copy(phase = Phase.Idle, pinCode = null) }
        manager.reinitForOrientation()
    }

    /** 用户在投屏中改方向但选择保持当前连接：下次断开时补拆 SDK（见 IccoaManager.markReinitPending）。 */
    fun markOrientationReinitPending() {
        manager.markReinitPending()
    }

    /** SDK 是否已初始化（init-once 守门为真时，重连不会重新协商画布）。 */
    fun isSdkInitialized(): Boolean = manager.isSdkInitialized()

    val isStarted: Boolean get() = started

    /**
     * True while a phone session is established.
     *
     * Anything that would put another screen on top of a running projection has to check this. The
     * equivalent Android Auto guard, `CommManager.isConnected`, cannot stand in for it: MiAuto ships
     * as an ICCOA-only build, so that one reads false for the entire drive and every "are we
     * projecting?" check built on it silently never fires.
     *
     * Deliberately **excludes** [Phase.Pairing], which is the opposite case: pairing needs the car to
     * show the PIN, the link is only ever started from `MainActivity`, and a session can be pairing
     * while the app sits backgrounded on someone else's screen. Suppressing an auto-start there would
     * strand the driver with the phone pairing into a screen nobody can see.
     */
    val isSessionConnected: Boolean
        get() = state.value.phase == Phase.Connected

    /**
     * Drops the current session **and stays down**: the link stops advertising, so the phone cannot
     * discover the car and cannot reconnect by itself. Backs the standby screen's "Disconnect".
     *
     * Staying down is the point — while the car keeps advertising, CarWith recognises it and
     * reconnects within seconds, which makes the button look broken. Coming back requires a
     * deliberate tap on "Connect" ([connect]).
     */
    fun disconnectSession() {
        AppLog.i("ICCOA: disconnectSession() — stopping the link, no auto-reconnect")
        manager.disconnectSession()
        _state.update { it.copy(phase = Phase.Disconnected, pinCode = null) }
    }

    /**
     * Manual "Connect" from the standby screen: leaves the stopped state and starts advertising
     * again, so the phone can find the car (or auto-connect to it) as usual.
     *
     * @return true when the SDK accepted the restart; false when it is not ready yet, in which case
     *         the phase is left at [Phase.Disconnected] so the button stays visible.
     */
    fun connect(): Boolean {
        AppLog.i("ICCOA: connect() — manual resume requested")
        if (!manager.resumeLink()) {
            AppLog.w("ICCOA: connect() refused — SDK not ready")
            return false
        }
        _state.update { it.copy(phase = Phase.Advertising, pinCode = null) }
        return true
    }

    /** True while the link is deliberately stopped by the user (standby screen shows "Connect"). */
    val isStoppedByUser: Boolean get() = manager.isPaused

    /**
     * 车机物理按键 → 手机（ICCOA 的按键回传通道）。会话没建立时返回 false，交给调用方按老路处理。
     *
     * MiAuto 运行期没有 AA 传输，方向盘按键只能走 ICCOA 这条通道，故 `CommManager` 把按键投到这里。
     */
    fun forwardKey(keyCode: Int, isPress: Boolean): Boolean =
        manager.sendKeyToPhone(keyCode, isPress)

    /** Whether a session is actually up (used to decide where physical keys should go). */
    val isSessionUp: Boolean get() = manager.isSessionActive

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
     * Tells the SDK the projection surface is gone (`surfaceDestroyed`). Without it the next bind
     * is a no-op and the picture stays black with audio playing — full rationale and the state
     * machine live in `IccoaManager.onSurfaceDestroyed()` / `CastGate`.
     */
    fun onSurfaceDestroyed() = manager.onSurfaceDestroyed()

    /**
     * Pauses the video decoder while the projection screen is still alive (`Activity.onPause`).
     *
     * Called *before* the surface is torn down so the SDK swaps its output to the internal dummy
     * surface while the real one is still valid. Doing it any later is what pushes the codec into
     * `hasError`, which makes `startCast()` rebuild the decoder on the way back — and a fresh
     * decoder has to wait for a keyframe, i.e. the long black gap. See
     * `IccoaManager.pauseCastWhileHidden()`.
     */
    fun pauseCasting() = manager.pauseCastWhileHidden()

    /**
     * 抓一张当前画面存为「最后一帧」，供下次回到投屏页时占位。
     *
     * **必须在 [pauseCasting] 之前调用**：那之后输出面已换成 SDK 的 dummy 面，拷到的未必是用户
     * 最后看到的那帧；也不能放在 `surfaceDestroyed` 里 —— 那时 Surface 已失效，`PixelCopy` 必失败。
     *
     * 异步、只在切出时执行一次，不介入渲染管线；API &lt; 26 静默降级为不占位。
     */
    fun captureLastFrame(view: SurfaceView) = manager.captureLastFrame(view)

    /**
     * 探测投屏 Surface 此刻是否已经真的出画（异步，结果在主线程回调）。
     *
     * 投屏页据此决定何时撤掉最后一帧占位图：手机侧不出帧就不撤，避免到点露出纯黑。
     */
    fun probeSurfaceContent(view: SurfaceView, cb: IccoaManager.ContentProbe) =
        manager.probeSurfaceContent(view, cb)

    /**
     * 把当前 Surface 重新交给 SDK 一次 —— 长时间等不到画面时的自救。
     *
     * 只有「画面一帧不动且没有任何错误回调」这一种情形需要它；调用方必须节流。
     *
     * @return true 表示确实发起了重绑（不代表随后一定出画）
     */
    fun forceRestartCast(): Boolean = manager.forceRestartCast()

    /**
     * 缓存的最后一帧；没有 / 已过期 / 已释放时返回 null。
     *
     * **调用方不要 `recycle()`**：位图仍归 `IccoaManager` 所有，下次切出还要用，
     * 用完让 ImageView 断掉引用即可（见投屏页的 `onStop`）。
     */
    fun lastFrame(): Bitmap? = manager.lastFrame()

    /**
     * 声明 UI 开始 / 结束显示 [lastFrame] 返回的那张位图（配对调用）。
     *
     * 登记期间缓存即使被作废也不会 `recycle()` 当前帧 —— 否则 ImageView 下一帧会去画一张
     * 已回收的位图。结束显示（ImageView 断掉引用）后必须调 `false`，才会真正释放。
     */
    fun setLastFrameDisplayed(displayed: Boolean) = manager.setLastFrameDisplayed(displayed)

    /**
     * 兜底绑定该用哪个尺寸（判据见 `SurfaceBindPolicy.pickFallbackSize`）。
     *
     * 兜底是延时执行的，那时 Surface / View 已是终态；用 `surfaceChanged` 当时的快照去绑，
     * 等于多换一次输出面、多等一个关键帧。
     */
    fun pickFallbackSurfaceSize(
        surfaceW: Int,
        surfaceH: Int,
        viewW: Int,
        viewH: Int,
        cbW: Int,
        cbH: Int,
    ): IntArray = manager.pickFallbackSurfaceSize(surfaceW, surfaceH, viewW, viewH, cbW, cbH)

    /**
     * Re-binds the surface when the screen comes back but no `surfaceCreated`/`surfaceChanged`
     * arrived — i.e. the activity was paused and its surface survived (car launcher drawn as an
     * overlay, multi-window, …). Without this the decoder stays attached to the SDK's dummy surface
     * forever, because those two callbacks are the only place that binds. Returns true if it rebound.
     */
    fun resumeCastingIfStillPaused(surface: Surface, width: Int, height: Int): Boolean =
        manager.resumeCastingIfStillPaused(surface, width, height)

    /**
     * True when this `surfaceChanged` size should be **skipped** — either invalid, or the first bind
     * of a surface whose orientation contradicts the negotiated canvas（旋转过渡态）.
     *
     * Binding both flips would re-attach the decoder twice within a second, and each re-attach costs
     * a keyframe. Rule and its exception in `SurfaceBindPolicy`：已成功绑过一次的表面一律立刻绑，
     * 避免竖屏车机每次尺寸变化都白等。
     */
    fun shouldDeferSurfaceBind(width: Int, height: Int): Boolean =
        manager.shouldDeferSurfaceBind(width, height)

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
        // Deliberately not folded into [state]: this runs for every SDK log line (several per
        // second during a session) and [state] drives the on-screen status text — one main-thread
        // round trip per log line, during projection, competing with the audio/video threads for
        // CPU. The line is still written to the app log, which is where it gets read from.
        AppLog.i("ICCOA: $msg")
    }

    /**
     * SDK 的连接状态码是 `UCarConnectState.UCAR_DEVICE_*`：
     * `2` 已连接、`4` 投屏已连接、`1` 已断开、`5` 投屏已停止、`3` **连接失败**、`6/7` 手机回桌面/回前台。
     *
     * 注意 `3` 是**连接失败**而非「已建立」，按真实语义映射。
     */
    override fun onConnectionState(stateCode: Int) {
        // 6 = UCAR_DEVICE_GO_TO_HOME：手机自己回桌面了（用户在镜像里按了手机的 Home/主屏手势，
        // 或直接在手机上退出 CarWith 界面）。车机跟着回车机首页 —— 这就是「返回车机」的唯一入口，
        // 所以投屏页不再需要一颗「返回车机」按钮。
        // 7 = UCAR_DEVICE_BACK_TO_FOREGROUND：手机回到自己的投屏界面，是 6 的反向信号。
        //
        // 这两个状态合起来走 [PhoneGoHomePolicy]：实测手机会在车机每次重新绑定画面后约 2 秒回报
        // 一次 6（而不是只在用户真按 Home 时报一次），无条件跟随就把司机卡在「投屏 ↔ 车机桌面」
        // 的弹跳圈里。判定规则与取证都在那个纯策略类里。
        if (stateCode == UCAR_DEVICE_GO_TO_HOME || stateCode == UCAR_DEVICE_BACK_TO_FOREGROUND) {
            val event = if (stateCode == UCAR_DEVICE_GO_TO_HOME) {
                PhoneGoHomePolicy.Event.GO_TO_DESKTOP
            } else {
                PhoneGoHomePolicy.Event.BACK_TO_FOREGROUND
            }
            val now = SystemClock.elapsedRealtime()
            val decision = PhoneGoHomePolicy.decide(event, now, lastGoHomeAtMs, lastCastStartedAtMs)
            if (decision.goHome) {
                lastGoHomeAtMs = now
                AppLog.i("ICCOA: 手机已回桌面（state=6）→ 车机跟随返回车机首页")
                _carHomeRequested.tryEmit(Unit)
            } else {
                AppLog.i("ICCOA: ${decision.detail.orEmpty()}")
                // 手机明确回到了自己的投屏界面：上一笔「已跟随回桌面」到此为止，
                // 否则司机关掉手机投屏后紧接着的那次真 Home 会被误当成重复上报。
                if (decision.ignored == PhoneGoHomePolicy.Ignore.BACK_TO_FOREGROUND) lastGoHomeAtMs = null
            }
            return
        }
        val phase = when (stateCode) {
            2, 4 -> Phase.Connected
            // 1/3/5 都是「会话不在了」。是否回到「广播中」取决于车机侧是不是被要求停机：
            // 用户手动断开 / 手机端主动断开 → Disconnected（等用户点「连接」）；
            // 异常断连 → Advertising（IccoaManager 已经开始重播，手机马上能连回来）。
            1, 3, 5 -> if (manager.isPaused) Phase.Disconnected else Phase.Advertising
            else -> return // 其它未识别的状态码：不改界面阶段
        }
        AppLog.i("ICCOA: connection state $stateCode -> $phase")
        // 会话边界：上一轮会话里「已经跟随过一次回桌面」不该影响这一轮，同理换面回声窗口。
        // lastCastStartedAtMs 只在断开时清 —— 连接分支紧接着就会由 onCastStarted 重新写。
        if (phase == Phase.Disconnected || phase == Phase.Advertising) {
            lastGoHomeAtMs = null
            lastCastStartedAtMs = null
        }
        updatePhase(phase)
    }

    /** 连接失败：错误码是判断"为什么连不上"的关键，单独记一条醒目的日志。 */
    override fun onConnectFailed(errorCode: Int) {
        AppLog.w("ICCOA: connect failed, errorCode=$errorCode")
    }

    override fun onPinCode(pinCode: String?, carDeviceName: String?) {
        // 不在这里落日志：IccoaManager.onPinCode 已按「空转期 5 分钟例报 / 会话期立即记」
        // 的节流策略记录，这里再打一遍就是每 30 秒两条重复行。状态更新照常。
        _state.update {
            it.copy(phase = Phase.Pairing, pinCode = pinCode, carDeviceName = carDeviceName)
        }
    }

    override fun onCastStarted() {
        AppLog.i("ICCOA: cast started")
        // 车机（重新）把解码器挂到一块新表面上，手机侧往往把这一眼当成「投屏被切走」，几秒后回报
        // 一次 GO_TO_DESKTOP。把这个时刻交给 [PhoneGoHomePolicy] 用来认回声。
        lastCastStartedAtMs = SystemClock.elapsedRealtime()
        updatePhase(Phase.Connected)
        _castStarted.tryEmit(Unit)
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

    private companion object {
        /** `UCarConnectState.UCAR_DEVICE_GO_TO_HOME` —— 手机回桌面。 */
        const val UCAR_DEVICE_GO_TO_HOME = 6

        /** `UCarConnectState.UCAR_DEVICE_BACK_TO_FOREGROUND` —— 手机回到投屏界面，6 的反向信号。 */
        const val UCAR_DEVICE_BACK_TO_FOREGROUND = 7
    }
}
