package com.andrerinas.openheadunit.carlife

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.SurfaceHolder
import android.view.SurfaceView
import android.view.View
import android.view.WindowManager
import android.widget.FrameLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.launch
import com.andrerinas.openheadunit.R
import com.andrerinas.openheadunit.utils.AppLog
import com.andrerinas.openheadunit.utils.OwnScreenStart

/**
 * CarLife 投屏页：全屏 SurfaceView，承载百度 CarLife H.264 视频流。
 *
 * 与 IcocaProjectionActivity 同构：
 *   - 单独 taskAffinity，切屏不重建 Surface
 *   - SurfaceHolder.Callback 绑定解码器
 *   - Back 键返回首页
 */
class CarLifeProjectionActivity : AppCompatActivity() {

    private lateinit var surfaceView: SurfaceView
    private lateinit var surfaceHost: FrameLayout
    private var surfaceBound = false
    private var lastW = 0
    private var lastH = 0
    private var videoW = 0
    private var videoH = 0

    /** 视频尺寸回调（等比缩放用）；onDestroy 里要摘掉，避免 Activity 泄漏。 */
    private val onVideoSize: (Int, Int) -> Unit = { w, h ->
        videoW = w
        videoH = h
        fitSurfaceToVideo()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // 与首页「旋转显示」保持一致（2026-12-03）。
        // 投屏页方向：优先用 Settings.projectionOrientation（默认跟随启动页）。
        com.andrerinas.openheadunit.utils.ScreenOrientationLock.apply(this, projectionScope = true)
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        setContentView(R.layout.activity_carlife_projection)

        surfaceView = findViewById(R.id.carlife_surface)
        surfaceView.holder.addCallback(surfaceCallback)
        surfaceHost = findViewById(R.id.carlife_surface_host)
        surfaceHost.addOnLayoutChangeListener { _, _, _, _, _, _, _, _, _ -> fitSurfaceToVideo() }
        CarLifeManager.onVideoSizeUi = onVideoSize

        // 初始化 CarLife SDK
        CarLifeManager.init(this)
        // 按首页「连接方式」档位决定走哪条链路：无线（同一局域网 UDP 广播）或 USB（AOA）。
        // 之前这里写死调 startConnect()，CarLife 就永远只走 AOA —— 用户那句
        // 「carlife 不支持无线吗」的根因（2026-12-03）。
        val wireless = !com.andrerinas.openheadunit.utils.Settings(this).usbLinkPreferred
        AppLog.i("CarLifeProjection: link = ${if (wireless) "wireless" else "usb(AOA)"}")
        // 首页无线档已经把链路连上了：这时再 startConnect() 会把 UDP 监听重置、
        // 让 ConnectClient 以为「又在连接」，画面反而起不来。已连就只绑 Surface。
        // 档位换了（无线 <-> 有线）必须换链路：只看 connected 会把旧链路的会话继续跑下去，
        // 表现就是「切换无线/有线没有区别」（2026-12-03）。
        if (CarLifeManager.state.value.connected && CarLifeManager.isWirelessMode() != wireless) {
            AppLog.i("CarLifeProjection: 档位变了（wireless=${!wireless} -> $wireless），先断开再按新档位重连")
            CarLifeManager.disconnect()
            CarLifeManager.startConnect(wireless)
        } else if (CarLifeManager.state.value.connected) {
            AppLog.i("CarLifeProjection: 已连接，跳过重连")
            // ★ 2026-12-03：即使 state 残留 connected=true，也必须把 7240 扫描器拉起来。
            // 之前这里直接跳过，手机断开或换 IP 后车机啥也不做 → 用户看到「没反应」。
            CarLifeManager.ensureWirelessScanning(wireless)
        com.qplay.app.floating.ProjectionRegistry.enter(this)
        } else {
            CarLifeManager.startConnect(wireless)
        }

        // 连接明细状态（2026-12-03）：SDK 的进度消息现在真的能收到了，逐条显示出来。
        // 连接成功后隐藏遮罩，露出 SurfaceView。
        val loading = findViewById<View>(R.id.carlife_loading)
        val statusText = findViewById<android.widget.TextView>(R.id.carlife_status)
        loading.visibility = View.VISIBLE
        lifecycleScope.launch {
            repeatOnLifecycle(androidx.lifecycle.Lifecycle.State.STARTED) {
                CarLifeManager.state.collect { s ->
                    statusText.text = s.message
                    if (s.connected) {
                        loading.visibility = View.GONE
                    } else {
                        loading.visibility = View.VISIBLE
                        // 失败态把进度环停掉，改成一句能看懂的原因，别再假装还在努力。
                        statusText.alpha = if (s.failed) 1f else 0.7f
                        statusText.setTextColor(
                            if (s.failed) 0xFFFF8A80.toInt() else 0xB3FFFFFF.toInt()
                        )
                    }
                    AppLog.i("CarLifeProjection: state connected=${s.connected} progress=${s.progress} msg=${s.message}")
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        // ★ 2026-12-03：每次回到投屏页都兜底确保 7240 扫描器在跑（幂等，重复调用无副作用）。
        // 覆盖「App 停在投屏页、用户去手机端操作、扫描器已停」的场景 —— 屏幕重新亮起/切回来即恢复。
        val wireless = !com.andrerinas.openheadunit.utils.Settings(this).usbLinkPreferred
        CarLifeManager.ensureWirelessScanning(wireless)
    }

    private val surfaceCallback = object : SurfaceHolder.Callback {
        override fun surfaceCreated(holder: SurfaceHolder) {
            val w = holder.surfaceFrame.width()
            val h = holder.surfaceFrame.height()
            AppLog.i("CarLifeProjection: surfaceCreated ${w}x${h}")
            CarLifeManager.bindSurface(holder.surface, w, h)
            surfaceBound = true
            lastW = w
            lastH = h
        }

        override fun surfaceChanged(holder: SurfaceHolder, format: Int, w: Int, h: Int) {
            AppLog.i("CarLifeProjection: surfaceChanged ${w}x${h}")
            if (w <= 0 || h <= 0) {
                return
            }
            // ★ 2026-12-03：旋转不重建只回调 surfaceChanged，方向变了必须重绑（由 CarLifeManager
            //   判断「协商方向 ↔ 屏幕方向」不一致并整段重连，补发 0x18007 对端不认）。
            //   只是同方向的尺寸变化（等比缩放留蓝边）不动解码器，否则会反复重建 Surface 冲突。
            val orientationChanged = surfaceBound && (w > h) != (lastW > lastH)
            val resized = w != lastW || h != lastH
            if (!surfaceBound || orientationChanged) {
                lastW = w
                lastH = h
                surfaceBound = true
                CarLifeManager.bindSurface(holder.surface, w, h)
            } else if (resized) {
                lastW = w
                lastH = h
                AppLog.i("CarLifeProjection: surface resized ${w}x${h}（方向未变，解码器保持运行）")
            }
        }

        override fun surfaceDestroyed(holder: SurfaceHolder) {
            AppLog.i("CarLifeProjection: surfaceDestroyed")
            CarLifeManager.unbindSurface()
            surfaceBound = false
            lastW = 0
            lastH = 0
        }
    }

    /** 触摸事件回传到手机端。 */
    override fun dispatchTouchEvent(ev: android.view.MotionEvent): Boolean {
        CarLifeManager.sendTouchEvent(ev)
        return super.dispatchTouchEvent(ev)
    }

    override fun onBackPressed() {
        if (com.qplay.app.floating.ProjectionExit.backToDesktop(this)) return
        exitToHome()
    }

    /** 回首页但**保持会话**（断开连接改到启动页做，2026-12-03 用户要求）。 */
    private fun exitToHome() {
        val intent = Intent(this, com.andrerinas.openheadunit.main.MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT or Intent.FLAG_ACTIVITY_SINGLE_TOP
        }
        OwnScreenStart.start(this, intent)
        finish()
    }

    /** 视频等比缩放居中，多出来的部分露蓝色底（旋转后不留黑边/不压扁）。 */
    private fun fitSurfaceToVideo() {
        if (videoW <= 0 || videoH <= 0) {
            return
        }
        val hostW = surfaceHost.width
        val hostH = surfaceHost.height
        if (hostW <= 0 || hostH <= 0) {
            return
        }
        val scale = minOf(hostW.toFloat() / videoW, hostH.toFloat() / videoH)
        val w = Math.round(videoW * scale)
        val h = Math.round(videoH * scale)
        val lp = surfaceView.layoutParams
        if (lp.width != w || lp.height != h) {
            lp.width = w
            lp.height = h
            surfaceView.layoutParams = lp
            AppLog.i("CarLifeProjection: letterbox ${videoW}x${videoH} -> ${w}x${h} (host ${hostW}x${hostH})")
        }
    }

    override fun onDestroy() {
        com.qplay.app.floating.ProjectionRegistry.leave(this)
        // 摘掉视频尺寸回调，避免静态单例持有已销毁的 Activity。
        if (CarLifeManager.onVideoSizeUi === onVideoSize) {
            CarLifeManager.onVideoSizeUi = null
        }
        super.onDestroy()
        // 只解绑 Surface，不停会话：断开连接在启动页控制（2026-12-03 用户要求）。
        CarLifeManager.unbindSurface()
        AppLog.i("CarLifeProjection: onDestroy")
    }

    companion object {
        fun intent(context: android.app.Activity): Intent =
            Intent(context, CarLifeProjectionActivity::class.java)
    }
}
