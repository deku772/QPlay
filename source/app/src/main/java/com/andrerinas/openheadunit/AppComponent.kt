package com.andrerinas.openheadunit

import android.app.NotificationManager
import android.content.Context
import android.net.wifi.WifiManager
import com.andrerinas.openheadunit.connection.CommManager
import com.andrerinas.openheadunit.connection.IcocaBridge
import com.andrerinas.openheadunit.utils.SUExecutor
import com.andrerinas.openheadunit.utils.Settings

class AppComponent(private val app: App) {

    val settings = Settings(app)

    val notificationManager: NotificationManager
        get() = app.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
    val wifiManager: WifiManager
        get() = app.getSystemService(Context.WIFI_SERVICE) as WifiManager

    /**
     * ICCOA-only CommManager: key return channel + connection-state shell. The AA
     * transport/decoders it used to own are gone, so it no longer takes decoders.
     */
    val commManager = CommManager(app, settings)

    /**
     * MiAuto's ICCOA CarLink (Xiaomi CarWith) link. Process-scoped: the SDK must be initialised
     * once per process, so this bridge outlives any single activity and is the single owner of
     * the [com.miauto.app.IccoaManager] instance.
     */
    val icocaBridge = IcocaBridge(app)

    val suExecutor = SUExecutor()
}
