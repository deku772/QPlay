package com.andrerinas.openheadunit.carlife

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.SurfaceHolder
import android.view.SurfaceView
import android.view.View
import android.view.WindowManager
import androidx.appcompat.app.AppCompatActivity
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
    private var surfaceBound = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        setContentView(R.layout.activity_carlife_projection)

        surfaceView = findViewById(R.id.carlife_surface)
        surfaceView.holder.addCallback(surfaceCallback)

        // 初始化 CarLife SDK
        CarLifeManager.init(this)
        CarLifeManager.startConnect()

        // 隐藏加载占位
        findViewById<View>(R.id.carlife_loading)?.visibility = View.VISIBLE
    }

    private val surfaceCallback = object : SurfaceHolder.Callback {
        override fun surfaceCreated(holder: SurfaceHolder) {
            val w = holder.surfaceFrame.width()
            val h = holder.surfaceFrame.height()
            AppLog.i("CarLifeProjection: surfaceCreated ${w}x${h}")
            CarLifeManager.bindSurface(holder.surface, w, h)
            surfaceBound = true
        }

        override fun surfaceChanged(holder: SurfaceHolder, format: Int, w: Int, h: Int) {
            AppLog.i("CarLifeProjection: surfaceChanged ${w}x${h}")
            if (!surfaceBound) {
                CarLifeManager.bindSurface(holder.surface, w, h)
                surfaceBound = true
            }
        }

        override fun surfaceDestroyed(holder: SurfaceHolder) {
            AppLog.i("CarLifeProjection: surfaceDestroyed")
            CarLifeManager.unbindSurface()
            surfaceBound = false
        }
    }

    /** 触摸事件回传到手机端。 */
    override fun dispatchTouchEvent(ev: android.view.MotionEvent): Boolean {
        CarLifeManager.sendTouchEvent(ev)
        return super.dispatchTouchEvent(ev)
    }

    override fun onBackPressed() {
        CarLifeManager.disconnect()
        val intent = Intent(this, com.andrerinas.openheadunit.main.MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT or Intent.FLAG_ACTIVITY_SINGLE_TOP
        }
        OwnScreenStart.start(this, intent)
        finish()
    }

    override fun onDestroy() {
        super.onDestroy()
        CarLifeManager.unbindSurface()
        CarLifeManager.uninit()
        AppLog.i("CarLifeProjection: onDestroy")
    }

    companion object {
        fun intent(context: android.app.Activity): Intent =
            Intent(context, CarLifeProjectionActivity::class.java)
    }
}
