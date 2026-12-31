package com.qplay.usbbt

import java.lang.reflect.InvocationTargetException
import java.lang.reflect.Proxy

/**
 * 外置 USB 蓝牙与 ICCOA SDK 之间的会话桥。
 *
 * 外置 LE 连接不经过系统 `BluetoothGattServer`，因此 SDK 的 `GattServerCallback`
 * 收不到手机写入的 Client Info，也不会向手机发 Server Connection Info。本桥把两条链路接上：
 *
 * 1. 手机向 `...9101` 写完 Client Info 后，反射调用 SDK 的
 *    `BluetoothLeService.dealClientInfo(json)`（public，只解析 JSON 并通知 mObservers），
 *    驱动 SDK 观察者完成配对码校验与 P2P 建组；同时把 `mTargetGattClientMacAddress`
 *    设为手机 MAC，避免 SDK 的 `notifyServerInfo()` 因目标地址为空走 `notifyFailure(6,1)`。
 * 2. 在 SDK 的 `mObservers` 里挂一个代理观察者；`onServerInfoReceived(ssid, psk, mac, freq)`
 *    触发时按 SDK `generateServerInfo()` 同款 JSON 结构，经外置 ATT 的 `...9102` 通知发给手机。
 *
 * 只用于外置路径 A/B；拔掉 dongle 或关闭外置开关时不会被调用，内置链路完全不受影响。
 */
object ExternalBleBridge {

    private var installedOn: Any? = null
    private var proxyInstalledOn: Any? = null
    private var connectType: Int = 1001

    @JvmStatic
    fun onClientInfo(json: String, log: (String) -> Unit) {
        val service = findBleService(log) ?: return
        try {
            val mac = Regex("\"mac\"\\s*:\\s*\"([^\"]+)\"").find(json)?.groupValues?.get(1)
            connectType = Regex("\"type\"\\s*:\\s*(\\d+)")
                .find(json)?.groupValues?.get(1)?.toIntOrNull() ?: 1001
            if (!mac.isNullOrEmpty()) {
                val macField = service.javaClass.getDeclaredField("mTargetGattClientMacAddress")
                macField.isAccessible = true
                macField.set(service, mac)
            }
            ensureSdkObserverRegistered(service, log)
            installObserver(service, log)
            installServerInfoProxy(service, log)
            // 真实 icar-sdk.dex 中 dealClientInfo 是 PRIVATE（反编译源码误标 public），
            // 必须用 getDeclaredMethod + setAccessible，getMethod 会抛 NoSuchMethodException。
            val deal = service.javaClass.getDeclaredMethod("dealClientInfo", String::class.java)
            deal.isAccessible = true
            deal.invoke(service, json)
            log("外置桥：Client Info 已交给 ICCOA SDK（mac=$mac，type=$connectType）")
        } catch (t: Throwable) {
            log("外置桥：转发 Client Info 失败：${t.javaClass.simpleName}: ${t.message}")
        }
    }

    /**
     * 500ms 外置压制巡检调用的 `ShareLinkService.stopAdvertise()` 会执行 `closeBluetooth()`，
     * 从 `BluetoothLeService.mObservers` 注销 `ShareLinkService.mBluetoothLeObserver`；
     * 而 SDK 只在 `WifiP2pObserver.onOpenSuccess()` 且 `mIsBleOpened == false` 时才重新注册。
     * 一旦初次 open() 已把 `mIsBleOpened` 置 true，这个 observer 就永久缺失，
     * `dealClientInfo()` 只打印 "Client info:" 却不会触发 `notifyClientInfo` / P2P 建组。
     * 在转发 Client Info 前补回该 observer，即可复用内置成功路径的同一套 SDK 状态机。
     */
    private fun ensureSdkObserverRegistered(service: Any, log: (String) -> Unit) {
        try {
            val shareLink = findService("com.share.connect.ShareLinkService") ?: return
            val obsField = shareLink.javaClass.getDeclaredField("mBluetoothLeObserver")
            obsField.isAccessible = true
            val sdkObserver = obsField.get(shareLink) ?: return
            val listField = service.javaClass.getDeclaredField("mObservers")
            listField.isAccessible = true
            @Suppress("UNCHECKED_CAST")
            val list = listField.get(service) as? MutableList<Any> ?: return
            val exists = synchronized(list) { list.any { it === sdkObserver } }
            if (!exists) {
                synchronized(list) { list.add(sdkObserver) }
                log("外置桥：补回被 stopAdvertise() 注销的 SDK BluetoothLeObserver")
            } else {
                log("外置桥：SDK BluetoothLeObserver 已在位")
            }
        } catch (t: Throwable) {
            log("外置桥：补注册 SDK observer 失败：${t.javaClass.simpleName}: ${t.message}")
        }
    }

    /**
     * 外置路径下 SDK 的 `writeLocalCharacteristic()` 走系统 GATT Server，手机根本连不到它；
     * 真正的 P2P 建组结果从 `ShareLinkService.mBluetoothLe.notifyServerInfo(...)` 发出。
     * 用一个动态代理包住 SDK 的 IBluetoothLe，在 notifyServerInfo 时把同款 Server Info JSON
     * 经外置 ATT 的 ...9102 通知发给手机，其余调用原样透传。
     */
    private fun installServerInfoProxy(service: Any, log: (String) -> Unit) {
        if (proxyInstalledOn === service) return
        try {
            val shareLink = findService("com.share.connect.ShareLinkService") ?: return
            val field = shareLink.javaClass.getDeclaredField("mBluetoothLe")
            field.isAccessible = true
            val real = field.get(shareLink) ?: return
            val iface = Class.forName("com.share.connect.ble.IBluetoothLe")
            val proxy = Proxy.newProxyInstance(iface.classLoader, arrayOf(iface)) { _, method, args ->
                // 外置路径下不能透传 notifyServerInfo：SDK 的 BleServiceStub.notifyServerInfo()
                // 会调 writeLocalCharacteristic() → mBluetoothGattServer.getService()，
                // 而强制外置已把系统 GATT Server 关掉（mBluetoothGattServer == null），
                // 直接 NPE 崩在主线程。这里替代 SDK 的「写本地特征 + 通知」那一步：
                // 按 generateServerInfo() 同款 JSON 经外置 ATT ...9102 下发，并补齐 SDK 状态机回调。
                if (method.name == "notifyServerInfo" && args != null && args.size >= 5) {
                    val ssid = args[0] as? String ?: ""
                    val psk = args[1] as? String ?: ""
                    val mac = args[2] as? String ?: ""
                    val freq = args[3] as? Int ?: 0
                    val type = args[4] as? Int ?: connectType
                    val name = readFieldString(service, "mCarShortName") ?: "QPlay"
                    val info = org.json.JSONObject().apply {
                        put("name", name)
                        put("ssid", ssid)
                        put("psk", psk)
                        put("mac", mac)
                        put("freq", freq)
                        put("port", 0)
                        put("type", type)
                    }.toString().toByteArray(Charsets.UTF_8)
                    val sent = UsbBtManager.notifyServerInfo(info)
                    log("外置桥：SDK 生成 Server Info（ssid=$ssid，freq=$freq），经外置 ATT 下发=$sent")
                    invokeQuietly(service, "notifyServerAddressSent", log)
                    invokeQuietly(service, "setConnectTimeout", log, false)
                    invokeQuietly(service, "changeState", log, 1, 0)
                    return@newProxyInstance null
                }
                try {
                    method.invoke(real, *(args ?: emptyArray()))
                } catch (e: InvocationTargetException) {
                    log("外置桥：IBluetoothLe.${method.name} 透传异常：${e.targetException}")
                    null
                } catch (t: Throwable) {
                    log("外置桥：IBluetoothLe.${method.name} 透传失败：${t.javaClass.simpleName}: ${t.message}")
                    null
                }
            }
            field.set(shareLink, proxy)
            proxyInstalledOn = service
            log("外置桥：已挂接 IBluetoothLe.notifyServerInfo 代理")
        } catch (t: Throwable) {
            log("外置桥：挂接 Server Info 代理失败：${t.javaClass.simpleName}: ${t.message}")
        }
    }

    private fun installObserver(service: Any, log: (String) -> Unit) {
        if (installedOn === service) return
        try {
            val obsClass = Class.forName("com.share.connect.ble.BluetoothLeObserver")
            val field = service.javaClass.getDeclaredField("mObservers")
            field.isAccessible = true
            @Suppress("UNCHECKED_CAST")
            val list = field.get(service) as? MutableList<Any> ?: return
            val proxy = Proxy.newProxyInstance(obsClass.classLoader, arrayOf(obsClass)) { _, method, args ->
                if (method.name == "onServerInfoReceived" && args != null && args.size >= 4) {
                    val ssid = args[0] as? String ?: ""
                    val psk = args[1] as? String ?: ""
                    val mac = args[2] as? String ?: ""
                    val freq = args[3] as? Int ?: 0
                    val name = readFieldString(service, "mCarShortName") ?: "QPlay"
                    val info = org.json.JSONObject().apply {
                        put("name", name)
                        put("ssid", ssid)
                        put("psk", psk)
                        put("mac", mac)
                        put("freq", freq)
                        put("port", 0)
                        put("type", connectType)
                    }.toString().toByteArray(Charsets.UTF_8)
                    log("外置桥：SDK 已生成 Server Info（ssid=$ssid，freq=$freq），经外置 ATT 下发")
                    UsbBtManager.notifyServerInfo(info)
                }
                null
            }
            synchronized(list) { list.add(proxy) }
            installedOn = service
            log("外置桥：已挂接 SDK BluetoothLeObserver")
        } catch (t: Throwable) {
            log("外置桥：挂接观察者失败：${t.javaClass.simpleName}: ${t.message}")
        }
    }

    /** 反射调用 SDK 私有状态机方法，任何异常只记日志，绝不让主线程崩溃。 */
    private fun invokeQuietly(service: Any, name: String, log: (String) -> Unit, vararg args: Any) {
        try {
            val types = args.map {
                when (it) {
                    is Int -> Int::class.javaPrimitiveType!!
                    is Boolean -> Boolean::class.javaPrimitiveType!!
                    else -> it.javaClass
                }
            }.toTypedArray()
            val m = service.javaClass.getDeclaredMethod(name, *types)
            m.isAccessible = true
            m.invoke(service, *args)
        } catch (t: Throwable) {
            log("外置桥：SDK $name 回调失败：${t.javaClass.simpleName}: ${t.message}")
        }
    }

    private fun readFieldString(obj: Any, name: String): String? = try {
        val f = obj.javaClass.getDeclaredField(name)
        f.isAccessible = true
        f.get(obj) as? String
    } catch (t: Throwable) {
        null
    }

    /** 从本进程 ActivityThread.mServices 里找指定 SDK Service 实例。 */
    private fun findService(name: String): Any? {
        val at = Class.forName("android.app.ActivityThread")
        val current = at.getMethod("currentActivityThread").invoke(null) ?: return null
        val field = at.getDeclaredField("mServices")
        field.isAccessible = true
        val services = field.get(current) as? Map<*, *> ?: return null
        return services.values.firstOrNull { it != null && it.javaClass.name == name }
    }

    private fun findBleService(log: (String) -> Unit): Any? = try {
        findService("com.share.connect.ble.BluetoothLeService")
    } catch (t: Throwable) {
        log("外置桥：查找 SDK BluetoothLeService 失败：${t.javaClass.simpleName}: ${t.message}")
        null
    }
}
