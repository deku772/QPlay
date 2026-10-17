package com.andrerinas.openheadunit.icoca

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.KeyEvent
import android.view.SurfaceHolder
import android.view.SurfaceView
import android.view.View
import android.view.WindowManager
import android.widget.ImageView
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.andrerinas.openheadunit.App
import com.andrerinas.openheadunit.R
import com.andrerinas.openheadunit.connection.IcocaBridge
import com.andrerinas.openheadunit.main.MainActivity
import com.andrerinas.openheadunit.utils.AppLog
import com.andrerinas.openheadunit.utils.OwnScreenStart
import com.andrerinas.openheadunit.utils.SystemHome
import kotlinx.coroutines.launch

/**
 * Full-screen host for the ICCOA CarLink phone stream.
 *
 * The ICCOA SDK does not decode video itself — it hands the H.264 stream to a Surface supplied via
 * `UCarAdapter.startCast(surface, w, h)`. This activity exists purely to own that surface.
 *
 * There is no button on this screen, and that is deliberate: a full-screen mirror must not carry an
 * affordance that can swallow mirror taps. Leaving the mirror is done with the car's Back key
 * (to MiAuto's home) or the phone's own Home ([IcocaBridge.carHomeRequested]); disconnecting lives
 * on the standby screen.
 *
 * It does not reuse `AapProjectionActivity`: that one is wired into the Android Auto session, and
 * MiAuto never opens an AA session, so all of its branches would be unreachable.
 */
class IcocaProjectionActivity : AppCompatActivity() {

    /** 是否已用真实尺寸绑过一次 Surface（见 surfaceCreated 里的兜底绑定）。 */
    private val surfaceBound = java.util.concurrent.atomic.AtomicBoolean(false)

    /** Kept as a field so `onStart` can re-bind the same surface (see below). */
    private lateinit var surfaceView: SurfaceView

    /** Same reason as [surfaceView]; the holder callbacks and `onStart` both need it. */
    private lateinit var bridge: IcocaBridge

    /**
     * 本页所有延时任务的落点。
     *
     * 刻意不用 `View.postDelayed`：View 用的是窗口共享 Handler，`onDestroy` 里没法只清掉本页那些
     * （`View.removeCallbacks(null)` 是 no-op）。统一挂这里，销毁时一次清空。
     */
    private val ui = android.os.Handler(android.os.Looper.getMainLooper())

    /**
     * 绑定代次。每次 `surfaceChanged`/`surfaceCreated`/`surfaceDestroyed` 自增，
     * 让那些「延迟兜底绑定」自动作废 —— 否则兜底会在终态已经绑好之后再来一次多余的换面。
     */
    private var bindGeneration = 0

    /** 占位图当前是否显示中（避免重复淡出 / 重复 arm）。 */
    private var placeholderShown = false

    /** 这一次的占位图该停留多久再淡出（「手机回桌面」那条路会放宽，见 [LAST_FRAME_HOLD_SLOW_MS]）。 */
    private var placeholderHoldMs = LAST_FRAME_HOLD_MS

    /** 淡出占位图（延时跑）。 */
    private val fadePlaceholder = Runnable { hideLastFramePlaceholder(fade = true) }

    /** 兜底撤掉占位图（万一 `castStarted` 一直不来）。 */
    private val dropPlaceholder = Runnable { hideLastFramePlaceholder(fade = false) }

    /**
     * 此刻该用哪个尺寸去绑 Surface：取「此刻」的真实值，而不是回调当时的快照
     * （兜底是延时执行的，那时 Surface 早已是终态；用旧快照会多换一次输出面、多等一个关键帧）。
     * 取值顺序见 `SurfaceBindPolicy.pickFallbackSize`。
     *
     * @param cbW/cbH 当初那条回调给的尺寸（最后兜底用）
     */
    private fun resolveBindSize(cbW: Int, cbH: Int): IntArray {
        val frame = surfaceView.holder?.surfaceFrame
        return bridge.pickFallbackSurfaceSize(
            frame?.width() ?: 0,
            frame?.height() ?: 0,
            surfaceView.width,
            surfaceView.height,
            cbW,
            cbH,
        )
    }

    /** 统一的绑定入口：只在这里打日志和置位，避免三条路径各写一遍。 */
    private fun bindSurface(surface: android.view.Surface, w: Int, h: Int, reason: String) {
        if (w <= 0 || h <= 0) {
            AppLog.w("ICCOA projection: 忽略 ${w}x$h 的绑定（尺寸无效，reason=$reason）")
            return
        }
        AppLog.i("ICCOA projection: 绑定 ${w}x$h（$reason）")
        surfaceBound.set(true)
        bridge.setSurface(surface, w, h)
        // 尺寸与缓存帧不一致时 setSurface 已作废缓存，占位图必须立刻撤掉，否则是对着错位画面操作。
        if (placeholderShown && bridge.lastFrame() == null) hideLastFramePlaceholder(fade = false)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AppLog.i("ICCOA projection: onCreate ${Integer.toHexString(System.identityHashCode(this))}")
        // A projection session can run for a long time; never let the panel sleep mid-drive.
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        setContentView(R.layout.activity_icoca_projection)
        hideSystemUi()

        val bridge = App.provide(this).icocaBridge
        this.bridge = bridge
        surfaceView = findViewById(R.id.icoca_surface)
        surfaceView.holder.addCallback(
            object : SurfaceHolder.Callback {
                override fun surfaceCreated(holder: SurfaceHolder) {
                    // 这里不绑：此刻 View 尚未按最终方向测量完，绑上去会先挂一个错误尺寸再重挂。
                    // surfaceChanged 正常会紧跟着来。
                    AppLog.i("ICCOA projection: surfaceCreated — waiting for surfaceChanged to bind")
                    surfaceBound.set(false)   // 新 Surface 每次都要重置，否则二次进入后兜底失效
                    val generation = ++bindGeneration
                    // 保险：真机上也见过 surfaceChanged 不来（个别 ROM 尺寸没变时只回调 created）。
                    ui.postDelayed({
                        if (generation == bindGeneration && !surfaceBound.get()) {
                            // 不能直接用 surfaceView.width/height：View 可能还没测量完（=0）。
                            val size = resolveBindSize(0, 0)
                            if (size[0] > 0 && size[1] > 0) {
                                AppLog.w("ICCOA projection: no surfaceChanged — binding ${size[0]}x${size[1]} from surfaceCreated")
                                bindSurface(holder.surface, size[0], size[1], "surfaceCreated 兜底")
                            } else {
                                // 连 surfaceFrame 都还是 0（多发生在刚创建就被压后台）：再给一次机会。
                                AppLog.w("ICCOA projection: surfaceCreated 兜底尺寸仍无效 → 稍后重试一次")
                                ui.postDelayed({
                                    if (generation == bindGeneration && !surfaceBound.get()) {
                                        val retry = resolveBindSize(0, 0)
                                        if (retry[0] > 0 && retry[1] > 0) {
                                            AppLog.w("ICCOA projection: 重试兜底绑定 ${retry[0]}x${retry[1]}")
                                            bindSurface(holder.surface, retry[0], retry[1], "surfaceCreated 兜底（重试）")
                                        }
                                    }
                                }, BIND_SIZE_RETRY_MS)
                            }
                        }
                    }, SURFACE_BIND_FALLBACK_MS)
                }

                override fun surfaceChanged(holder: SurfaceHolder, format: Int, width: Int, height: Int) {
                    AppLog.i("ICCOA projection: surfaceChanged ${width}x$height")
                    if (bridge.shouldDeferSurfaceBind(width, height)) {
                        // 旋转过渡态：两次回调（先竖后横）若都绑，就是短时间内换两次输出面，
                        // 每换一次都要等一个关键帧。判据见 SurfaceBindPolicy。
                        AppLog.i("ICCOA projection: ${width}x$height 不适合立即绑定（无效尺寸或旋转过渡态）→ 先不绑，等终态尺寸")
                        val generation = ++bindGeneration
                        ui.postDelayed({
                            if (generation == bindGeneration && !surfaceBound.get()) {
                                val size = resolveBindSize(width, height)
                                AppLog.w("ICCOA projection: 过渡态之后没有终态回调 → 用 ${size[0]}x${size[1]} 兜底绑定")
                                bindSurface(holder.surface, size[0], size[1], "过渡态兜底")
                            }
                        }, ORIENTATION_SETTLE_MS)
                        return
                    }
                    ++bindGeneration   // 终态尺寸到了：作废上面两个兜底
                    // 每次真实尺寸变化都要重绑，否则 SDK 仍持有已失效的 Surface 引用。
                    // width/height 是 Surface 真实像素，同时是 UIBC 坐标基准 —— 传协商尺寸会让触摸偏移。
                    bindSurface(holder.surface, width, height, "surfaceChanged")
                }

                override fun surfaceDestroyed(holder: SurfaceHolder) {
                    AppLog.i("ICCOA projection: surfaceDestroyed")
                    surfaceBound.set(false)
                    ++bindGeneration
                    // 必须在这里重置投屏状态：否则切回时同尺寸不会重绑 —— 有声无画。
                    bridge.onSurfaceDestroyed()
                }
            }
        )

        // 反向控制：车机屏幕 → 手机（ICCOA 的 UIBC 通道）。
        // 必须返回 true 锁定整个手势 —— 否则 ACTION_DOWN 之后收不到 MOVE/UP，拖拽与长按会失效。
        // 坐标是 View 内像素，与 setSurface 传下去的 Surface 尺寸同坐标系。
        surfaceView.setOnTouchListener { _, event ->
            bridge.sendTouch(event)
            true
        }

        if (bridge.state.value.phase == IcocaBridge.Phase.Connected) {
            // Created while the session is already live (auto-open on connect): the first frame is
            // still on its way, so show the app's own "restoring" state instead of a black page.
            armResumeState()
        }

        // Back = 离开投屏回到 MiAuto 首页（那里才有连接状态与「断开连接」）。
        // 不下发给手机：司机按车机返回键的预期是退出投屏。
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                AppLog.i("ICCOA projection: back pressed — MiAuto home (activity kept)")
                // 本页独占任务（见清单），因此只是被 stop：实例、Surface 与解码器都留着，回来即恢复。
                OwnScreenStart.start(
                    this@IcocaProjectionActivity,
                    Intent(this@IcocaProjectionActivity, MainActivity::class.java)
                )
            }
        })

        // 断开即销毁：这个收集器刻意放在 repeatOnLifecycle 之外 —— 本页可能正被压在后台，
        // 只在 STARTED 时收就会漏掉「会话结束」，断开后投屏页会留在自己的任务里。
        lifecycleScope.launch {
            bridge.state.collect { state ->
                // Idle = 链路还没启动（初始值）；Disconnected = 会话真的被结束了。两种都不该留着本页。
                if (state.phase == IcocaBridge.Phase.Disconnected || state.phase == IcocaBridge.Phase.Idle) {
                    AppLog.i("ICCOA projection: session ended (${state.phase}) — closing")
                    finish()
                }
            }
        }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    bridge.state.collect { state ->
                        val connected = state.phase == IcocaBridge.Phase.Connected
                        findViewById<View>(R.id.icoca_hint)?.visibility =
                            if (connected) View.GONE else View.VISIBLE
                        if (!connected) findViewById<View>(R.id.icoca_resuming)?.visibility = View.GONE
                    }
                }
                launch {
                    // 画面回来了：解码器重挂面之后首帧还要一会儿，故延时撤恢复态。
                    bridge.castStarted.collect {
                        findViewById<View>(R.id.icoca_resuming)?.let { overlay ->
                            ui.postDelayed({ overlay.visibility = View.GONE }, RESUME_HOLD_MS)
                        }
                        // 占位图走同一条时间线淡出。SDK 没有可用的「首帧已渲染」信号，
                        // 只能按「重挂面 + 首帧耗时」定时 —— 宁可多盖半秒，也不要先闪一下黑。
                        ui.removeCallbacks(fadePlaceholder)
                        ui.postDelayed(fadePlaceholder, placeholderHoldMs)
                    }
                }
                launch {
                    // 手机端按 Home：SDK 上报 UCAR_DEVICE_GO_TO_HOME，车机跟着回桌面。
                    // 会话保持运行 —— 只是换屏，音频继续，点图标可直接回投屏。
                    bridge.carHomeRequested.collect {
                        AppLog.i("ICCOA projection: phone went home — car home (activity kept)")
                        resumeStatePending = true
                        // 刻意不 finish：回来复用同一个 SurfaceView，只有断连才销毁本页。
                        SystemHome.go(this@IcocaProjectionActivity)
                    }
                }
            }
        }
    }

    /**
     * Steering wheel media keys are driven on the phone while the mirror owns the screen.
     *
     * Back is deliberately *not* in this set: it leaves the mirror (see the Back callback above).
     * Volume is absent too — the head unit owns it.
     */
    override fun dispatchKeyEvent(event: KeyEvent): Boolean {
        // 只翻译真正的按下/抬起：ACTION_MULTIPLE 之类的残留动作若被当成「抬起」，会去清掉
        // MediaKeyMap 里为本次按下保存的键值缓存，给手机多发一个相反的 UP。
        val isDown = event.action == KeyEvent.ACTION_DOWN
        if ((isDown || event.action == KeyEvent.ACTION_UP) && event.keyCode in FORWARDED_KEY_CODES) {
            val forwarded = App.provide(this).commManager.sendKey(
                event.keyCode,
                isDown,
                event.downTime,
                "projection"
            )
            // Consumed once the phone took it; otherwise let the framework handle it.
            if (forwarded) return true
        }
        return super.dispatchKeyEvent(event)
    }

    override fun onStart() {
        super.onStart()
        AppLog.i("ICCOA projection: onStart ${Integer.toHexString(System.identityHashCode(this))}")
        isForeground = true
        // Surface 若熬过了这次切页（不会有 surfaceCreated/surfaceChanged），解码器还停在 SDK 的
        // dummy 面上，必须在这里重绑，否则一直黑屏。
        //
        // 刻意延时：返回过快时旧 Surface 的 surfaceDestroyed 还在收尾，此刻绑上去会命中
        // 「往将死的 Surface 换面」→ setOutputSurface failed → hasError → 重建解码器等关键帧。
        // 等 700ms 让收尾先落地，那时会由 surfaceCreated/surfaceChanged 完成绑定，这里自然空转。
        ui.postDelayed({
            val holder = surfaceView.holder
            val surface = holder.surface
            if (surface?.isValid == true) {
                // 优先用 Surface 真实像素尺寸：View 未测量完时 width/height 是 0，
                // 传 0 会让 UIBC 触摸坐标基准整个失效。
                val size = resolveBindSize(surfaceView.width, surfaceView.height)
                bridge.resumeCastingIfStillPaused(surface, size[0], size[1])
            }
        }, RESUME_REBIND_DELAY_MS)
        // 每次回来都从默认值起算：只有下面「已知要等很久」的那条路才放宽；
        // 不复位的话，走过一次「手机回桌面」后所有普通 BACK 往返都会多盖一秒，反而挡住实时画面。
        placeholderHoldMs = LAST_FRAME_HOLD_MS
        // 回来先拿最后一帧占位：Surface 重建后内容是空白的，解码器要等手机推来下一个可解码帧才出画。
        val hasPlaceholder = showLastFramePlaceholder()
        // 「手机回桌面」那条路：手机停在自己的 launcher 上几乎不出帧，首帧可能要好几秒 ——
        // 占位图留久一点，且没有占位图时才退回文字遮罩。
        // 普通的 BACK 往返刻意不盖遮罩：那条路手机正在出帧，而遮罩会吃掉司机的触摸。
        if (resumeStatePending) {
            resumeStatePending = false
            placeholderHoldMs = LAST_FRAME_HOLD_SLOW_MS
            if (!hasPlaceholder) armResumeState()
        }
    }

    /**
     * 用缓存的最后一帧铺满屏幕，挡住 Surface 重建到首帧到达之间的空窗。
     *
     * @return 是否真的显示了（没有缓存帧 / 已过期则返回 false，调用方应退回文字遮罩）
     */
    private fun showLastFramePlaceholder(): Boolean {
        // 已经盖着了就别再 arm 一次，否则会把淡出计时器一起重置。
        if (placeholderShown) return true
        val bmp = bridge.lastFrame() ?: return false
        if (bmp.isRecycled) return false
        val view = findViewById<ImageView>(R.id.icoca_last_frame) ?: return false
        AppLog.i("ICCOA projection: 用最后一帧占位 ${bmp.width}x${bmp.height}")
        // 上一次淡出可能还在跑（快进快出时），其收尾回调会把 view 设 GONE 并清图 ——
        // 不先 cancel，刚放上的这张会被那次动画连带撤掉。
        view.animate().cancel()
        view.setImageBitmap(bmp)
        view.alpha = 1f
        view.visibility = View.VISIBLE
        // 登记「正在显示」：缓存这才知道这张位图还不能回收。
        bridge.setLastFrameDisplayed(true)
        placeholderShown = true
        // 兜底：castStarted 一直不来也不能永远盖着。
        ui.removeCallbacks(dropPlaceholder)
        ui.postDelayed(dropPlaceholder, LAST_FRAME_MAX_MS)
        return true
    }

    /**
     * 撤掉占位图。默认走淡出：底层 Surface 是从黑跳到画面的，硬切会闪一下。
     *
     * <p>撤掉时必须 {@code setImageDrawable(null)}（见 [clearPlaceholderImage]）：位图归
     * `LastFrameCache` 所有，会被 `recycle()`；ImageView 若仍持有引用就会画到已回收的位图。
     *
     * @param fade true 走淡出动画；false 立即撤（页面已不可见 / 兜底超时）
     */
    private fun hideLastFramePlaceholder(fade: Boolean) {
        ui.removeCallbacks(dropPlaceholder)
        ui.removeCallbacks(fadePlaceholder)
        val view = findViewById<ImageView>(R.id.icoca_last_frame) ?: return
        // 淡出途中 view 仍是 VISIBLE（只是 alpha 在降），所以判据不能只看 placeholderShown。
        placeholderShown = false
        if (!fade || view.visibility != View.VISIBLE) {
            view.animate().cancel()          // 取消会走 onAnimationCancel → finish()，这里再兜一次
            clearPlaceholderImage(view)
            return
        }
        view.animate()
            .alpha(0f)
            .setDuration(LAST_FRAME_FADE_MS)
            .setListener(object : AnimatorListenerAdapter() {
                private fun finish(animation: Animator) {
                    animation.removeListener(this)
                    clearPlaceholderImage(view)
                }

                override fun onAnimationEnd(animation: Animator) = finish(animation)
                override fun onAnimationCancel(animation: Animator) = finish(animation)
            })
            .start()
    }

    /**
     * 断掉 ImageView 对缓存位图的引用。
     *
     * <p>位图归 {@code LastFrameCache} 所有（会话结束 / 尺寸变化时会 {@code recycle()}），
     * 所以必须先 {@code setImageDrawable(null)}、<b>其后</b>才注销「正在显示」—— 顺序反了
     * 缓存会在 ImageView 仍持有引用时回收位图，下一帧绘制崩在
     * {@code Canvas: trying to use a recycled bitmap}。
     */
    private fun clearPlaceholderImage(view: ImageView) {
        view.visibility = View.GONE
        view.alpha = 1f
        view.setImageDrawable(null)
        bridge.setLastFrameDisplayed(false)
    }

    /**
     * 在 `onPause` 暂停视频，而不是 `surfaceDestroyed`。
     *
     * `onPause` 时 Surface 仍然有效，SDK 只是把解码器输出换到它自己的 dummy 面；等到
     * `surfaceDestroyed` 就是从一个已死的 Surface 上换面，可能失败并把播放器标记 `hasError` ——
     * 那会让 `startCast()` 重建解码器，下次进来必须等一个关键帧（黑屏数秒的来源）。
     */
    override fun onPause() {
        AppLog.i("ICCOA projection: onPause — pausing video while the surface is still alive")
        // ★ 先抓帧，再暂停：pauseCasting() 之后输出面已换成 dummy 面，拷到的未必是用户最后看到
        //   的那帧；也不能挪到 surfaceDestroyed —— 那时 Surface 已经没了，PixelCopy 必然失败。
        //   PixelCopy 不占渲染管线、只在切出时跑一次，对推流帧率与延迟没有影响。
        if (surfaceBound.get()) {
            App.provide(this).icocaBridge.captureLastFrame(surfaceView)
        }
        App.provide(this).icocaBridge.pauseCasting()
        super.onPause()
    }

    /**
     * 显示「正在恢复投屏画面…」直到首帧预期到达或 [RESUME_MAX_MS] 超时。
     *
     * 定时器是唯一可用信号：SDK 没有为重挂面提供「首帧已渲染」回调，首帧时间取决于手机何时编码。
     */
    private fun armResumeState() {
        val overlay = findViewById<View>(R.id.icoca_resuming) ?: return
        AppLog.i("ICCOA projection: showing the resume state while the stream warms up")
        overlay.visibility = View.VISIBLE
        ui.postDelayed({ overlay.visibility = View.GONE }, RESUME_MAX_MS)
    }

    override fun onDestroy() {
        AppLog.i("ICCOA projection: onDestroy ${Integer.toHexString(System.identityHashCode(this))}")
        // 断掉占位图对缓存位图的引用：位图归 LastFrameCache 所有，会被 recycle()，
        // ImageView 若仍持有就会去画一张已回收的位图。
        hideLastFramePlaceholder(fade = false)
        // 兜底计时器都挂在本页 Handler 上：不清掉会短暂持有这个 Activity，回调里还会碰已销毁的 View。
        ui.removeCallbacksAndMessages(null)
        super.onDestroy()
    }

    override fun onStop() {
        isForeground = false
        // 页面不可见即撤掉占位图并断引用：会话可能在后台结束并 recycle 那张位图。
        hideLastFramePlaceholder(fade = false)
        super.onStop()
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) hideSystemUi()
    }

    @Suppress("DEPRECATION")
    private fun hideSystemUi() {
        window.decorView.systemUiVisibility = (
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                or View.SYSTEM_UI_FLAG_FULLSCREEN
                or View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                or View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                or View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
            )
    }

    companion object {
        /**
         * 下一次 onStart 走的是「已知要等很久」的那条路（由「手机回桌面」置位）：
         * 占位图停留放宽到 [LAST_FRAME_HOLD_SLOW_MS]，且没有占位图时退回文字遮罩。
         */
        @Volatile
        private var resumeStatePending = false

        /** Read by MainActivity to avoid stacking a second projection instance. */
        @Volatile
        var isForeground: Boolean = false
            private set

        /** surfaceChanged 没来时的兜底绑定延时。 */
        private const val SURFACE_BIND_FALLBACK_MS = 1_500L

        /** 兜底绑定时尺寸仍是 0（View 尚未测量）→ 隔多久再问一次。 */
        private const val BIND_SIZE_RETRY_MS = 400L

        /**
         * 占位图在「解码器已重新挂上面」之后还要停留多久才开始淡出。
         *
         * 取值偏向「多盖一会儿」：多留几百毫秒只是画面晚一点变实时，提前撤掉则会先看到一段纯黑。
         */
        private const val LAST_FRAME_HOLD_MS = 1_200L

        /** 「手机回桌面」那条路的占位图停留时间：手机几乎不出帧，首帧可能要好几秒。 */
        private const val LAST_FRAME_HOLD_SLOW_MS = 2_500L

        /** 占位图淡出时长。交叉淡出，避免底层 Surface 从黑跳到画面时闪一下。 */
        private const val LAST_FRAME_FADE_MS = 350L

        /** 兜底：`castStarted` 一直没来（手机静止不出帧）也不能永远盖着。 */
        private const val LAST_FRAME_MAX_MS = 6_000L

        /** 判定为旋转过渡态后，等终态尺寸的时长；超时仍无终态就用当前尺寸兜底绑一次。 */
        private const val ORIENTATION_SETTLE_MS = 1_200L

        /** 回前台后延迟多久再检查「Surface 还在但没人重绑」——避开 surfaceDestroyed 的收尾竞态。 */
        private const val RESUME_REBIND_DELAY_MS = 700L

        /** 首帧到达前的等待，到点撤掉恢复态。 */
        private const val RESUME_HOLD_MS = 2_500L

        /** 兜底：流一直没回来也不能永远盖着。 */
        private const val RESUME_MAX_MS = 6_000L

        /** Keys the steering wheel / hardware buttons drive on the phone. Back excluded: see above. */
        private val FORWARDED_KEY_CODES = setOf(
            KeyEvent.KEYCODE_MEDIA_NEXT,
            KeyEvent.KEYCODE_MEDIA_PREVIOUS,
            KeyEvent.KEYCODE_MEDIA_PLAY,
            KeyEvent.KEYCODE_MEDIA_PAUSE,
            KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE,
            KeyEvent.KEYCODE_MEDIA_STOP,
            KeyEvent.KEYCODE_HEADSETHOOK
        )

        fun intent(context: Context): Intent = Intent(context, IcocaProjectionActivity::class.java)
    }
}
