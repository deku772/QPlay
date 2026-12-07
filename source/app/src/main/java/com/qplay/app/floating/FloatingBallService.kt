package com.qplay.app.floating

import android.annotation.SuppressLint
import android.app.Notification
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.graphics.PixelFormat
import android.graphics.drawable.GradientDrawable
import android.os.Build
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.WindowManager
import android.widget.ImageView
import androidx.core.app.NotificationCompat
import com.andrerinas.openheadunit.App
import com.andrerinas.openheadunit.R
import com.andrerinas.openheadunit.utils.AppLog
import com.andrerinas.openheadunit.utils.AppPermissions

/**
 * 半透明悬浮球。
 *
 * 交互：
 * - 单击（tap）：返回 QPlay 首页（从投屏页按返回键的等价路径，不销毁投屏实例）。
 * - 双击（double tap）：回系统桌面（HOME）。
 * - 长按（long press）：回到最近的投屏页（含从桌面回投屏）。
 * - 拖动：改变位置，退出时记住，下次启动沿用。
 *
 * 为什么用前台服务：Android 9+ 后台服务里 addView(TYPE_APPLICATION_OVERLAY) 会被
 * 「应用后台不允许启动窗口」限制；前台服务带常驻通知，属于可见进程，Overlay 才稳。
 * 这也和车载 ROM（Chery/WeCar）的后台管控兼容。
 */
class FloatingBallService : Service() {

    private var windowManager: WindowManager? = null
    private var ballView: View? = null
    private var layoutParams: WindowManager.LayoutParams? = null

    private val handler = Handler(Looper.getMainLooper())
    private var singleTapPending = false
    private val singleTapRunnable = Runnable {
        if (singleTapPending) {
            singleTapPending = false
            goHome()
        }
    }
    // 长按 600ms：与双击的 350ms 判定窗分开，避免慢双击被当成长按。
    private val longPressRunnable = Runnable {
        if (!moved && !singleTapPending) {
            longPressFired = true
            ballView?.alpha = 1f
            reopenProjection()
        }
    }
    private var longPressFired = false

    private var downX = 0f
    private var downY = 0f
    private var lastX = 0
    private var lastY = 0
    private var moved = false
    private val touchSlop = 12f

    override fun onCreate() {
        super.onCreate()
        startForeground(NOTIFICATION_ID, buildNotification())
        if (!AppPermissions.isOverlayGranted(this)) {
            AppLog.w(TAG + ": overlay permission not granted, stopping")
            stopSelf()
            return
        }
        addBall()
        AppLog.i(TAG + ": started")
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        return START_NOT_STICKY
    }

    @SuppressLint("InflateParams")
    private fun addBall() {
        val wm = getSystemService(Context.WINDOW_SERVICE) as WindowManager
        windowManager = wm

        val ball = ImageView(this).apply {
            val size = dp(52)
            layoutParams = android.widget.FrameLayout.LayoutParams(size, size)
            // 半透明圆底 + 白色圆点。用 GradientDrawable 避免额外 drawable 资源和版本兼容问题。
            val bg = GradientDrawable().apply {
                shape = GradientDrawable.OVAL
                setColor(0x66000000) // 40% 黑
                setStroke(dp(1), 0x88FFFFFF.toInt())
            }
            background = bg
            val dot = GradientDrawable().apply {
                shape = GradientDrawable.OVAL
                setColor(0xCCFFFFFF.toInt())
            }
            dot.setSize(dp(16), dp(16))
            setImageDrawable(dot)
            scaleType = ImageView.ScaleType.CENTER
            alpha = 0.78f
            contentDescription = "QPlay 悬浮球"
        }

        val prefs = getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val display = wm.defaultDisplay
        val w = display.width
        val h = display.height
        val x = prefs.getInt(KEY_X, -1).takeIf { it >= 0 } ?: (w - dp(52) - dp(16))
        val y = prefs.getInt(KEY_Y, -1).takeIf { it >= 0 } ?: (h / 3)

        val type = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
        else
            @Suppress("DEPRECATION") WindowManager.LayoutParams.TYPE_PHONE

        val lp = WindowManager.LayoutParams(
            dp(52), dp(52), type,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                    WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL or
                    WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.START
            this.x = x
            this.y = y
        }
        layoutParams = lp

        ball.setOnTouchListener { v, event -> handleTouch(v, event) }
        try {
            wm.addView(ball, lp)
            ballView = ball
        } catch (e: Exception) {
            AppLog.e(TAG + ": addView failed", e)
            stopSelf()
        }
    }

    private fun handleTouch(v: View, event: MotionEvent): Boolean {
        val lp = layoutParams ?: return false
        when (event.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                downX = event.rawX
                downY = event.rawY
                lastX = lp.x
                lastY = lp.y
                moved = false
                longPressFired = false
                handler.removeCallbacks(longPressRunnable)
                handler.postDelayed(longPressRunnable, LONG_PRESS_MS)
                v.alpha = 1f
                return true
            }
            MotionEvent.ACTION_MOVE -> {
                val dx = event.rawX - downX
                val dy = event.rawY - downY
                if (!moved && (kotlin.math.abs(dx) > touchSlop || kotlin.math.abs(dy) > touchSlop)) {
                    moved = true
                    handler.removeCallbacks(longPressRunnable)
                }
                if (moved) {
                    lp.x = (lastX + dx).toInt()
                    lp.y = (lastY + dy).toInt()
                    try {
                        windowManager?.updateViewLayout(v, lp)
                    } catch (_: Exception) {
                    }
                }
                return true
            }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                v.alpha = 0.78f
                handler.removeCallbacks(longPressRunnable)
                if (event.actionMasked == MotionEvent.ACTION_CANCEL) return true
                // 长按已经执行过回投屏，抬手不能再触发单击/双击。
                if (longPressFired) {
                    longPressFired = false
                    return true
                }
                if (!moved) {
                    // 单击延迟 DOUBLE_TAP_MS 执行；期间若第二次点击到达则取消单击、改走双击。
                    // 这样单击不会在双击前抢先跳走。
                    if (singleTapPending) {
                        handler.removeCallbacks(singleTapRunnable)
                        singleTapPending = false
                        goDesktop()
                    } else {
                        singleTapPending = true
                        handler.postDelayed(singleTapRunnable, DOUBLE_TAP_MS)
                    }
                } else {
                    savePosition(lp.x, lp.y)
                }
                return true
            }
        }
        return false
    }

    /** 单击：回到 QPlay 首页。走 OwnScreenStart 的 REORDER_TO_FRONT，投屏实例保留。 */
    private fun goHome() {
        try {
            val intent = Intent(this, com.andrerinas.openheadunit.main.MainActivity::class.java)
                .addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT or Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
        } catch (e: Exception) {
            AppLog.e(TAG + ": goHome failed", e)
            goDesktop()
        }
    }

    /** 长按：回到最近投屏页（含从系统桌面/主页回投屏）。没有投屏记录时退回 QPlay 首页。 */
    private fun reopenProjection() {
        if (!ProjectionRegistry.reopen(this)) goHome()
    }

    /** 双击：回系统桌面。 */
    private fun goDesktop() {
        try {
            val home = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(home)
        } catch (e: Exception) {
            AppLog.e(TAG + ": goDesktop failed", e)
        }
    }

    private fun savePosition(x: Int, y: Int) {
        getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
            .putInt(KEY_X, x).putInt(KEY_Y, y).apply()
    }

    private fun buildNotification(): Notification {
        val intent = Intent(this, com.andrerinas.openheadunit.main.MainActivity::class.java)
        val pi = PendingIntent.getActivity(
            this, 0, intent,
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M)
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            else PendingIntent.FLAG_UPDATE_CURRENT
        )
        return NotificationCompat.Builder(this, App.defaultChannel)
            .setSmallIcon(R.drawable.ic_stat_aa)
            .setContentTitle("QPlay 悬浮球")
            .setContentText("单击回 QPlay，双击回桌面，长按回投屏")
            .setContentIntent(pi)
            .setOngoing(true)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .build()
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()

    override fun onDestroy() {
        singleTapPending = false
        longPressFired = false
        handler.removeCallbacks(singleTapRunnable)
        handler.removeCallbacks(longPressRunnable)
        ballView?.let { v ->
            try {
                windowManager?.removeViewImmediate(v)
            } catch (_: Exception) {
            }
        }
        ballView = null
        AppLog.i(TAG + ": destroyed")
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null

    companion object {
        private const val TAG = "QPlay/FloatingBall"
        private const val NOTIFICATION_ID = 20261207
        private const val PREFS = "qplay_floating_ball"
        private const val KEY_X = "x"
        private const val KEY_Y = "y"
        const val DOUBLE_TAP_MS = 350L
        private const val LONG_PRESS_MS = 600L

        fun start(context: Context) {
            if (!AppPermissions.isOverlayGranted(context)) {
                AppLog.w(TAG + ": start skipped, no overlay permission")
                return
            }
            val intent = Intent(context, FloatingBallService::class.java)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                context.startForegroundService(intent)
            } else {
                context.startService(intent)
            }
        }

        fun stop(context: Context) {
            context.stopService(Intent(context, FloatingBallService::class.java))
        }
    }
}
