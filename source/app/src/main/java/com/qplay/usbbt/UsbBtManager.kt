package com.qplay.usbbt

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.util.Log
import com.andrerinas.openheadunit.App
import com.qplay.app.BleAdvertiseStatus

/**
 * QPlay 外置 USB 蓝牙的进程级入口。
 *
 * 开启后，BLE 广播改由插在 USB 口上的 RTL8761B(U) 等标准 HCI dongle 通过用户态 HCI 栈发出，
 * 不再走系统 `BluetoothAdapter` / `BluetoothLeAdvertiser`。用于绕开车机内置 BLE4.2 控制器
 * 「能发广播但接受不了 BLE 连接」的硬件缺陷，以及系统栈单例无法指定外置 hci1 的限制。
 *
 * 默认开启（需实际插着 dongle 才生效）；关闭或没插 dongle 时 QPlay 的蓝牙路径与改动前完全一致。
 * 免 root：只使用公开的 `UsbManager` API，首次弹一次 USB 授权框。
 */
object UsbBtManager {

    private const val TAG = "QPlay/UsbBt"

    private val main = Handler(Looper.getMainLooper())

    @Volatile
    private var controller: UsbBtController? = null

    @Volatile
    private var host: UsbBtHost? = null

    @Volatile
    private var busy = false

    @Volatile
    @get:JvmStatic
    var status: String = "未启用"
        private set

    @Volatile
    @get:JvmStatic
    var bdAddress: String? = null
        private set

    @Volatile
    var dongleText: String? = null
        private set

    @Volatile
    var info: UsbBtController.Info? = null
        private set

    @JvmStatic
    fun isReady(): Boolean = controller != null

    /** 是否有手机正连在外置 dongle 上（用于协商期间暂停压制 SDK 内置广播，避免 SDK BLE 服务被反复关闭）。 */
    @Volatile
    @JvmStatic
    var phoneConnected: Boolean = false
        private set

    fun readyHost(): UsbBtHost? = host

    /**
     * 外置模式是否生效：开关打开 **且** USB 口上确实插着标准 HCI dongle。
     *
     * 默认开关为开，但没插 dongle 时必须返回 false，让 [com.qplay.app.FallbackBleAdvertiser]
     * 照常走系统蓝牙兜底广播，避免"装了apk但没插dongle"时广播完全起不来。
     */
    @JvmStatic
    fun enabled(context: Context): Boolean = try {
        val app = context.applicationContext
        App.provide(app).settings.usbBtExternalEnabled && UsbBtDongles.find(app) != null
    } catch (e: Throwable) {
        Log.w(TAG, "读外置蓝牙开关失败，按关闭处理：${e.javaClass.simpleName}")
        false
    }

    /**
     * 初始化外置蓝牙栈。调用前需已拿到该 dongle 的 USB 权限。
     * 阻塞（HCI 初始化逐条等回执），必须在后台线程调用。
     */
    @JvmStatic
    fun start(context: Context, dongle: UsbBtDongle): Boolean {
        stop()
        // 主线自带 HiCar 外置蓝牙栈（com.qplay.hicar.usb.UsbBluetooth，默认关）：
        // 两套用户态栈不能同时 claim 同一个 USB 接口，接管前先停掉它。
        try {
            val hicar = Class.forName("com.qplay.hicar.usb.UsbBluetooth")
            hicar.getMethod("stop").invoke(hicar.getField("INSTANCE").get(null))
        } catch (ignored: Throwable) {
            // 不含 HiCar 外置栈的基线没有这个类，忽略即可
        }
        val app = context.applicationContext
        val ctrl = UsbBtController(app) { line -> Log.i(TAG, line) }
        // 设备名与 SDK 广播使用的车机名一致（MiAutoCar），避免手机连上后读 0x2A00 校验不通过即断开。
        return when (val result = ctrl.start(dongle, "MiAutoCar", true)) {
            is UsbBtController.StartResult.Started -> {
                controller = ctrl
                val keyStore = LinkKeyPrefs(app)
                val created = UsbBtHost(ctrl, { line -> Log.i(TAG, line) }, keyStore)
                created.linkEvents = object : UsbBtHost.LinkEvents {
                    override fun onPhoneConnected(address: String) {
                        phoneConnected = true
                        Log.i(TAG, "手机连上 dongle：$address")
                    }

                    override fun onPhoneDisconnected(address: String) {
                        phoneConnected = false
                        Log.i(TAG, "手机断开 dongle：$address")
                    }
                }
                host = created
                bdAddress = result.info.bdAddress
                dongleText = result.dongle
                info = result.info
                status = "已就绪"
                Log.i(TAG, "外置蓝牙就绪：${result.dongle}，地址 ${result.info.bdAddress}")
                true
            }
            else -> {
                status = describe(result)
                Log.w(TAG, "外置蓝牙没起来：$status")
                dongleText = dongle.describe()
                ctrl.stop()
                false
            }
        }
    }

    /** 打开开关后拉起：找 dongle → 申请 USB 权限 → 后台初始化。 */
    /** Java 友好的回调接口（避免 lambda 需要返回 kotlin.Unit）。 */
    fun interface Callback { fun onDone(ok: Boolean) }

    @JvmStatic
    fun enable(context: Context, onDone: Callback = Callback {}) {
        if (busy) {
            onDone.onDone(false)
            return
        }
        if (isReady()) {
            onDone.onDone(true)
            return
        }
        val app = context.applicationContext
        val dongle = UsbBtDongles.find(app)
        if (dongle == null) {
            status = "未找到 USB 蓝牙接收器"
            Log.w(TAG, "$status；USB 设备：\n${UsbBtDongles.describeAll(app)}")
            onDone.onDone(false)
            return
        }
        busy = true
        status = "等待 USB 授权"
        UsbBtPermission.request(app, dongle.device) { granted ->
            if (!granted) {
                busy = false
                status = "USB 权限被拒绝"
                Log.w(TAG, status)
                onDone.onDone(false)
                return@request
            }
            Thread({
                val ok = try {
                    start(app, dongle)
                } catch (t: Throwable) {
                    status = "初始化异常：${t.javaClass.simpleName}"
                    Log.w(TAG, "初始化外置蓝牙异常：${t.message}")
                    false
                }
                main.post {
                    busy = false
                    onDone.onDone(ok)
                }
            }, "qplay-usbbt-start").start()
        }
    }

    /**
     * 在 dongle 上发 ICCOA 广播（0xFCFB + 0x0001，扫描响应 0x0002）。
     * 返回 true 表示 HCI 命令全部回执 0；失败会写 BleAdvertiseStatus 供界面诊断。
     */
    @JvmStatic
    fun advertise(advData: ByteArray, scanRsp: ByteArray = ByteArray(0)): Boolean {
        val ctrl = controller
        if (ctrl == null) {
            BleAdvertiseStatus.fallback("✗ 外置蓝牙未就绪，无法广播", false)
            return false
        }
        val ok = try {
            ctrl.startLeAdvertising(advData, scanRsp)
        } catch (t: Throwable) {
            Log.w(TAG, "外置广播异常：${t.message}")
            false
        }
        if (ok) {
            BleAdvertiseStatus.fallback("✓ 外置广播已启动（dongle $bdAddress）", true)
            Log.i(TAG, "外置 BLE 广播已启动：${advData.size}B adv + ${scanRsp.size}B scanRsp，地址 $bdAddress")
        } else {
            BleAdvertiseStatus.fallback("✗ 外置广播启动失败（HCI 命令未全部成功）", false)
        }
        return ok
    }

    /** 把 ICCOA SDK 生成的 Server Connection Info 经外置 ATT 通知发给手机。 */
    @JvmStatic
    fun notifyServerInfo(value: ByteArray): Boolean = try {
        readyHost()?.notifyServerInfo(value) == true
    } catch (t: Throwable) {
        Log.w(TAG, "外置 Server Info 通知异常：${t.message}")
        false
    }

    @JvmStatic
    fun stopAdvertising() {
        try {
            controller?.stopLeAdvertising()
        } catch (t: Throwable) {
            Log.w(TAG, "停外置广播异常：${t.message}")
        }
    }

    @JvmStatic
    fun stop() {
        try {
            host?.shutdown()
        } catch (t: Throwable) {
            Log.w(TAG, "停外置蓝牙主机异常：${t.message}")
        }
        controller?.stop()
        host = null
        controller = null
        phoneConnected = false
        bdAddress = null
        info = null
    }

    /** 诊断文本，供设置页与 adb 排障。 */
    @JvmStatic
    fun describe(context: Context): String = buildString {
        appendLine("外置蓝牙：$status")
        dongleText?.let { appendLine("接收器：$it") }
        bdAddress?.let { appendLine("蓝牙地址：$it") }
        info?.let { appendLine("HCI 版本：${it.hciVersion}，ACL MTU：${it.aclMtu}") }
        appendLine("USB 设备枚举：")
        append(UsbBtDongles.describeAll(context))
    }

    private fun describe(result: UsbBtController.StartResult): String = when (result) {
        UsbBtController.StartResult.NoDongle -> "未找到 USB 蓝牙接收器"
        UsbBtController.StartResult.NoUsbHost -> "这台车机没有 USB host"
        is UsbBtController.StartResult.NoPermission -> "USB 权限未授予"
        is UsbBtController.StartResult.ClaimFailed -> "接口被内核驱动占用：${result.reason}"
        is UsbBtController.StartResult.InitFailed -> "初始化卡在「${result.step}」，状态码 ${result.status}"
        is UsbBtController.StartResult.Started -> "已就绪"
    }

    /** 链路密钥持久化：回连时不必重新配对。 */
    private class LinkKeyPrefs(context: Context) : UsbBtHost.LinkKeyStore {
        private val prefs = context.getSharedPreferences("qplay_usbbt_linkkeys", Context.MODE_PRIVATE)

        override fun load(): Map<String, ByteArray> = prefs.all.mapNotNull { (k, v) ->
            val raw = v as? String ?: return@mapNotNull null
            try {
                UsbBtAdvEncoder.hexToBytes(raw).takeIf { it.isNotEmpty() }?.let { k to it }
            } catch (e: IllegalArgumentException) {
                null
            }
        }.toMap()

        override fun save(address: String, key: ByteArray) {
            prefs.edit().putString(address.uppercase(), key.joinToString("") { "%02X".format(it) }).apply()
        }

        override fun remove(address: String) {
            prefs.edit().remove(address.uppercase()).apply()
        }
    }
}
