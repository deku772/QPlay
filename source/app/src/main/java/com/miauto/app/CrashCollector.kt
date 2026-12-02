package com.miauto.app

import android.content.Context
import android.os.Build
import android.os.Looper
import android.util.Log
import java.io.File
import java.io.PrintWriter
import java.io.StringWriter
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * 兜底崩溃收集：把未捕获异常的完整堆栈写到**外部可访问目录**，
 * 让「打开就闪退、连日志都来不及导出」的车机也能事后取到原因。
 *
 * <p>0.3.7 引入。触发场景：Android 7.0 / API 24 老车机首次能装上 32 位包后闪退，
 * 没有 adb、没有 logcat，AppLog 的默认 logcat 后端又抓不到进程退出前的堆栈。
 *
 * <p>写入位置（按优先级）：
 * <ol>
 *   <li>{@code getExternalFilesDir(null)/crash/} —— 免权限，文件管理器/ADB 可直接取；</li>
 *   <li>内部 {@code filesDir/crash/} —— 外部存储不可用时兜底。</li>
 * </ol>
 * 最多保留 {@link #MAX_FILES} 份，避免反复闪退撑爆车机存储。
 *
 * <p>装好后立刻把默认 handler 换掉；处理完自己的落盘后再委托给原 handler
 * （保留 ROM 自带的崩溃对话框 / bugreport 行为）。
 */
object CrashCollector {

    private const val TAG = "MiAutoCrash"
    private const val DIR = "crash"
    private const val PREFIX = "crash-"
    private const val MAX_FILES = 5

    @Volatile
    private var installed = false

    fun install(context: Context) {
        if (installed) return
        synchronized(this) {
            if (installed) return
            installed = true
            val app = context.applicationContext
            val previous = Thread.getDefaultUncaughtExceptionHandler()
            Thread.setDefaultUncaughtExceptionHandler { thread, throwable ->
                try {
                    write(app, thread, throwable)
                } catch (t: Throwable) {
                    // 写失败绝不能吞掉原崩溃，也不能再抛（否则死循环）。
                    Log.e(TAG, "write crash log failed: $t")
                }
                // 主线程崩溃时原 handler（系统）负责杀进程与弹框；没有原 handler 就自己收尾。
                if (previous != null) {
                    try {
                        previous.uncaughtException(thread, throwable)
                    } catch (ignored: Throwable) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            android.os.Process.killProcess(android.os.Process.myPid())
                            System.exit(10)
                        }
                    }
                } else if (Looper.myLooper() == Looper.getMainLooper()) {
                    android.os.Process.killProcess(android.os.Process.myPid())
                    System.exit(10)
                }
            }
        }
    }

    /** 当前崩溃日志文件目录，供设置页/导出入口使用。 */
    fun crashDir(context: Context): File {
        val external = try {
            context.getExternalFilesDir(null)
        } catch (t: Throwable) {
            null
        }
        return File(external ?: context.filesDir, DIR)
    }

    private fun write(context: Context, thread: Thread, throwable: Throwable) {
        val now = Date()
        val stamp = SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(now)
        val dir = crashDir(context)
        if (!dir.exists() && !dir.mkdirs()) return

        val sw = StringWriter()
        PrintWriter(sw).use { throwable.printStackTrace(it) }

        val sb = StringBuilder()
        sb.append("MiAuto crash report\n")
        sb.append("time      : ").append(SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US).format(now)).append('\n')
        sb.append("device    : ").append(Build.MANUFACTURER).append(' ').append(Build.MODEL).append('\n')
        sb.append("android   : ").append(Build.VERSION.RELEASE).append(" (API ").append(Build.VERSION.SDK_INT).append(")\n")
        sb.append("abi       : ").append(Build.SUPPORTED_ABIS.joinToString(",")).append('\n')
        sb.append("process64 : ").append(if (Build.VERSION.SDK_INT >= 23) android.os.Process.is64Bit() else false).append('\n')
        sb.append("thread    : ").append(thread.name).append('\n')
        sb.append("app       : com.miauto.app\n")
        sb.append("\n--- stack trace ---\n")
        sb.append(sw.toString())

        val file = File(dir, "$PREFIX$stamp.txt")
        file.writeText(sb.toString(), Charsets.UTF_8)
        Log.e(TAG, "crash saved to ${file.absolutePath}", throwable)
        prune(dir)
    }

    private fun prune(dir: File) {
        val files = dir.listFiles { f -> f.name.startsWith(PREFIX) && f.name.endsWith(".txt") }
            ?.sortedByDescending { it.lastModified() }
            ?: return
        if (files.size > MAX_FILES) {
            files.drop(MAX_FILES).forEach { it.delete() }
        }
    }
}
