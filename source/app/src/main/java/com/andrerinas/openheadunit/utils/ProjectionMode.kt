package com.andrerinas.openheadunit.utils

import android.content.Context

/**
 * 投屏模式枚举：首页三选一。
 *
 * - CARLINK：ICCOA CarLink（小米 CarWith / OPPO Car+ / vivo Jovi InCar 等），现有能力
 * - CARLIFE：百度 CarLife 协议，手机端需安装百度 CarLife App（官方预装不算额外）
 * - CARPLAY：苹果 CarPlay（iAP2 协议），iPhone 零安装
 *
 * 同一时刻只运行一个投屏会话，切换模式即退出当前会话。
 */
enum class ProjectionMode(val label: String, val description: String) {
    CARLINK("CarLink", "ICCOA 车联（小米/OPPO/vivo）"),
    CARLIFE("CarLife", "百度 CarLife（安卓手机）"),
    CARPLAY("CarPlay", "苹果 CarPlay（iPhone）");

    companion object {
        private const val PREFS_KEY = "projection_mode"

        fun fromName(name: String?): ProjectionMode =
            values().firstOrNull { it.name == name } ?: CARLINK

        fun current(context: Context): ProjectionMode {
            val saved = fromName(Settings(context).projectionMode)
            // 2026-12-04 CarLife 档下线（首页入口已隐藏）：老版本存过 CARLIFE 的机器如果原样读回，
            // 首页会高亮一个看不见的档位、状态区还按 CarLife 渲染。这里直接回落到 CarLink 并覆盖存档。
            if (saved == CARLIFE) {
                save(context, CARLINK)
                return CARLINK
            }
            return saved
        }

        fun save(context: Context, mode: ProjectionMode) {
            Settings(context).projectionMode = mode.name
        }
    }
}
