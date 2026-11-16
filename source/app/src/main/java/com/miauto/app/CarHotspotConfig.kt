package com.miauto.app

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.net.wifi.WifiConfiguration
import android.net.wifi.WifiManager
import com.andrerinas.openheadunit.utils.AppLog

/**
 * 车**机系统热点**的配置读写（名称/密码），不走原生设置界面。
 *
 * 二级通道（源自 icar03-hotspot 项目在 iCAR03/WeCar ROM 上的实测定案）：
 *
 * 1. **反射 `WifiManager.get/setWifiApConfiguration`** —— 标准 AOSP 路线。多数普通
 *    ROM 只要求 CHANGE_WIFI_STATE，第三方 app 反射即可成功；项目坚持反射优先就是为
 *    「别人装这个 App 的车机跟我们不一样」的兼容性：别的车可能一步到位。
 * 2. **WeCar 兜底** —— 本车 `WifiServiceImpl` 对这两个 API 加了签名级权限，反射必被拒
 *    （icar03-hotspot 实测 `setWifiApConfiguration` 被签名权限挡、`getWifiApConfiguration`
 *    返回不可用）。此时由 [HotspotA11yService] 打开系统热点页自动抓取/填写后返回，
 *    用户全程停留在 MiAuto 的操作流里，不要求手动操作系统设置。
 *
 * 读写结果统一回调给连接设置页（ConnectionSetupFragment），凭据最终落到
 * `settings.hotspotSsid/Password` + [ApReusePrefs]（同一份）。
 */
object CarHotspotConfig {

    private const val TAG = "CarHotspotConfig"

    data class Result(
        val ok: Boolean,
        /** 成功读到的热点名（写通道无意义，为 null）。 */
        val ssid: String? = null,
        /** 成功读到的密码（可能为空串）。 */
        val password: String? = null,
        /** 人话结论，用于 UI 直显与日志。 */
        val detail: String,
    )

    /** 读：反射通道。返回 null = 本 ROM 不放行（调用方降级无障碍），异常全部吞掉。 */
    fun readConfigOrNull(context: Context): Pair<String, String>? {
        val app = context.applicationContext
        return try {
            val wm = app.getSystemService(Context.WIFI_SERVICE) as? WifiManager ?: return null
            @SuppressLint("DiscardCompanion") // hidden API：框架区，反射是唯一入口
            val m = wm.javaClass.getMethod("getWifiApConfiguration")
            m.isAccessible = true
            val cfg = m.invoke(wm) ?: return null
            val ssid = (cfg.javaClass.getField("SSID").get(cfg) as? String)?.trim('"')
            val psk = (cfg.javaClass.getField("preSharedKey").get(cfg) as? String)?.trim('"') ?: ""
            if (ssid.isNullOrBlank()) null
            else Pair(ssid, psk).also {
                AppLog.i("$TAG: 反射读取成功 ssid=$ssid（密码长度 ${psk.length}）")
            }
        } catch (t: Throwable) {
            AppLog.v("$TAG: 反射读取被拒（${t.javaClass.simpleName}: ${t.message}）→ 本 ROM 降级无障碍通道")
            null
        }
    }

    /** 写：反射通道。返回 true = 已写入；false/异常 = 调用方降级无障碍。 */
    fun writeConfigOrNull(context: Context, ssid: String, password: String): Result {
        val app = context.applicationContext
        if (ssid.isBlank()) return Result(false, detail = "热点名称为空")
        if (password.isNotEmpty() && password.length < 8) return Result(false, detail = "WPA2 密码至少 8 位")
        return try {
            val wm = app.getSystemService(Context.WIFI_SERVICE) as? WifiManager
                ?: return Result(false, detail = "Wi-Fi 服务不可用")
            val conf = WifiConfiguration().apply {
                SSID = ssid
                if (password.isEmpty()) {
                    preSharedKey = null
                    allowedKeyManagement.set(WifiConfiguration.KeyMgmt.NONE)
                } else {
                    preSharedKey = password
                    allowedKeyManagement.set(WifiConfiguration.KeyMgmt.WPA2_PSK)
                }
                allowedAuthAlgorithms.set(WifiConfiguration.AuthAlgorithm.OPEN)
            }
            val methods = wm.javaClass.methods.filter { it.name == "setWifiApConfiguration" }
            var last: Throwable? = null
            for (m in methods) {
                try {
                    m.isAccessible = true
                    val args = m.parameterTypes.map { p ->
                        when (p) {
                            WifiConfiguration::class.java -> conf
                            Boolean::class.javaPrimitiveType, Boolean::class.java -> true
                            Int::class.javaPrimitiveType, Int::class.java -> 0
                            else -> null
                        }
                    }.toTypedArray()
                    val r = m.invoke(wm, *args)
                    if (r != false) {
                        AppLog.i("$TAG: 反射写入成功 ssid=$ssid（签名 ${m.parameterTypes.contentToString()}）")
                        return Result(true, ssid = ssid, password = password, detail = "已通过系统 API 写入")
                    }
                } catch (t: Throwable) {
                    last = t
                }
            }
            val why = last?.let { "${it.javaClass.simpleName}: ${it.message}" } ?: "方法返回 false"
            Result(false, detail = "反射写入被拒（$why）")
        } catch (t: Throwable) {
            Result(false, detail = "反射写入异常（${t.javaClass.simpleName}: ${t.message}）")
        }
    }

    /** 热点设置页的各路 Intent（无障碍通道的目标界面，失败方回落给用户自己打开）。 */
    fun openTetherSettings(context: Context): Boolean {
        val acts = listOf(
            "com.android.settings.WIFI_TETHER_SETTINGS",
            "android.settings.TETHER_SETTINGS",
            "android.settings.WIFI_AP_SETTINGS",
            "android.settings.WIRELESS_SETTINGS",
        )
        for (a in acts) {
            runCatching {
                context.startActivity(Intent(a).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
                return true
            }
        }
        return false
    }
}
