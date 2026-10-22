package com.andrerinas.openheadunit.location

import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.IBinder

class GpsLocationService : Service() {
    private var gpsLocation: GpsLocation? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (gpsLocation == null) {
            gpsLocation = GpsLocation(this)
        }

        gpsLocation?.start()

        // 不用 START_STICKY：本服务的生命周期由调用方显式 start/stop（AapService 连接时、
        // IccoaManager 随链路起停）。粘性重启会让它在链路已经结束时自己又跑起来，
        // 而那边的 locationFeedRunning 还以为是"停着的"，两边从此对不上。
        return START_NOT_STICKY
    }

    override fun onDestroy() {
        super.onDestroy()

        gpsLocation?.stop()
    }

    override fun onBind(intent: Intent): IBinder? {
        return null
    }

    companion object {
        fun intent(context: Context): Intent {
            return Intent(context, GpsLocationService::class.java)
        }
    }

}