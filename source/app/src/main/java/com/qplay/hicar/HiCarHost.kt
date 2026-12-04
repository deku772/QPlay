package com.qplay.hicar

import android.content.Context

/**
 * 进程内唯一的 HiCar 连接调度器（对应 OpenHC 的 `OpenHcApp.connection`）。
 */
object HiCarHost {
    @Volatile
    private var instance: ConnectionController? = null

    fun controller(context: Context): ConnectionController =
        instance ?: synchronized(this) {
            instance ?: ConnectionController(context.applicationContext).also { instance = it }
        }

    fun peek(): ConnectionController? = instance
}
