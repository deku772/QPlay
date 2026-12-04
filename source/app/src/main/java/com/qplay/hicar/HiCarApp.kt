package com.qplay.hicar

import android.app.Application
import android.util.Log
import com.qplay.hicar.startup.BootStart
import com.qplay.hicar.startup.ProjectionSurfacer
import com.qplay.hicar.wifi.CarHotspotAuto
import com.qplay.hicar.wifi.ScanPause
import com.qplay.hicar.wifi.createCarHotspotAuto
import com.qplay.hicar.wifi.createScanPause
import com.qplay.hicar.wireless.LePairingNames
import com.qplay.hicar.wireless.WirelessController

/**
 * HiCar 子系统的进程级容器（对应 OpenHC 的 `OpenHcApp`）。
 *
 * QPlay 自己的 `com.andrerinas.openheadunit.App` 继承本类，于是进程里同时有原有初始化与 HiCar 的单例：
 * 无线链路需要唯一的调度器，以及「界面是否可见」「WiFi 扫描暂停」「自动打开车机热点」这些跨 Activity/Service 的状态。
 *
 * 为什么不做成独立 Application：清单里只能声明一个 `android:name`，替换掉 `App` 会丢掉崩溃兜底、主题、
 * 开机自启同步等既有初始化。
 */
abstract class HiCarApp : Application() {

    /** 有线投屏的总调度，进程内唯一。 */
    val connection: ConnectionController by lazy { ConnectionController(this) }

    private val wirelessLazy = lazy {
        WirelessController(
            this,
            wiredActive = { connection.state.value.active },
            // 有线在准备或等插线、车机上又没插着手机：只是在等插线，认识的手机蓝牙连上时让给无线。
            wiredWaitingForPhone = {
                connection.state.value.phase in WIRED_WAITING_PHASES && !BootStart.phonePlugged(this)
            },
            stopWiredWaiting = { connection.stop() },
            resumeWiredWaiting = { connection.start() },
            phoneOnCable = { BootStart.phonePlugged(this) },
        ).also { controller ->
            controller.addHostListener { surfacer.onStateChanged() }
        }
    }

    /** 无线投屏的总调度，进程内唯一；和有线互斥（有线在进行时不开始）。 */
    val wireless: WirelessController by wirelessLazy

    /** 无线调度已经建了才返回它：只想看一眼状态时不为此去建。 */
    internal val wirelessIfCreated: WirelessController? get() = if (wirelessLazy.isInitialized()) wireless else null

    /** 「连接时暂停车机 WiFi 扫描」（可选，默认关）。 */
    internal val scanPause: ScanPause by lazy { createScanPause(this) }

    /** 「自动打开车机热点」（可选，默认关）。 */
    internal val carHotspotAuto: CarHotspotAuto by lazy { createCarHotspotAuto(this) }

    /** 本应用有没有界面在前台。 */
    internal val uiVisibility = UiVisibility()

    /** 开机静默连接：手机连上时把界面带到前台（静默关着时什么都不做）。 */
    private val surfacer by lazy { ProjectionSurfacer(this) }

    override fun onCreate() {
        super.onCreate()
        // 崩溃报告页跑在 :crash 独立进程，不能在这里做任何业务初始化（否则报告页会被拖死）。
        if (isCrashReportProcess()) {
            Log.i("QPlayHiCar", "crash 进程：跳过 HiCar 初始化")
            return
        }
        registerActivityLifecycleCallbacks(uiVisibility)
        // 有线开始时无线让出等回连，有线结束后无线再回到等待。
        connection.addHostListener {
            wireless.onWiredChanged()
            surfacer.onStateChanged()
        }
        // 「补全手机蓝牙配对」上次没改回去的车机蓝牙名称：现在改回去，蓝牙关着就等它打开。
        LePairingNames.restoreIfNeeded(this, "应用启动")
        // 上次暂停了车机 WiFi 扫描、没来得及恢复（进程中途没了）：现在恢复。
        scanPause.recover("应用启动")
        // 上次自动打开的车机热点没来得及关：现在关掉。
        carHotspotAuto.recover("应用启动")
    }

    private fun isCrashReportProcess(): Boolean = try {
        com.qplay.app.CrashCollector.isCrashReportProcess(this)
    } catch (t: Throwable) {
        false
    }

    private companion object {
        /** 有线还没接上手机的阶段：准备中、等插线。 */
        val WIRED_WAITING_PHASES = setOf(Phase.PREPARING, Phase.WAITING_FOR_PHONE)
    }
}
