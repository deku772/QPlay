package com.qplay.usbbt

import android.content.Context
import android.hardware.usb.UsbDeviceConnection
import android.hardware.usb.UsbManager
import android.util.Log
import java.util.ArrayDeque

/**
 * 外置蓝牙控制器：把 dongle 拉起来并按顺序做完 HCI 初始化，之后供上层（L2CAP / SDP / RFCOMM）使用。
 *
 * 初始化序列 16 步与 CarUp 4.0 一致（见《OpenHC-外置蓝牙移植方案评估》第八节）：
 * Reset → 读版本 → 读特性 → **读地址** → **读缓冲** → 事件掩码 → SSP → 查询模式 → 默认链路策略
 * → 设备类 → 本机名 → 查询响应功率 → EIR → 查询扫描类型 → 翻页扫描类型 → **扫描使能**。
 *
 * 只走经典蓝牙（BR/EDR）：不发任何 LE 命令，也不开 LE Meta 事件——HiCar 的扫码路径用不到。
 */
class UsbBtController(
    private val context: Context,
    private val log: (String) -> Unit,
) {

    /** 初始化完读回来的控制器信息。 */
    data class Info(
        val bdAddress: String,
        val hciVersion: Int,
        val hciRevision: Int,
        val lmpVersion: Int,
        val manufacturer: Int,
        val aclMtu: Int,
        val aclMaxPackets: Int,
        val scoMtu: Int,
        val scoMaxPackets: Int,
    )

    /** 启动结果。 */
    sealed class StartResult {
        data class Started(val info: Info, val dongle: String) : StartResult()

        object NoDongle : StartResult()

        object NoUsbHost : StartResult()

        data class NoPermission(val device: String) : StartResult()

        data class ClaimFailed(val reason: String) : StartResult()

        data class InitFailed(val step: String, val status: Int) : StartResult()
    }

    /** 异步事件（连接、断开、配对请求等）往这里抛；在事件线程上回调。 */
    @Volatile
    var onEvent: ((Hci.Event) -> Unit)? = null

    /** ACL 数据往这里抛；在 ACL 线程上回调。 */
    @Volatile
    var onAcl: ((handle: Int, packetBoundary: Int, payload: ByteArray) -> Unit)? = null

    /** LE 链路的 ACL 数据（ATT/GATT 走固定通道 4）；在 ACL 线程上回调。 */
    @Volatile
    var onLeAcl: ((handle: Int, packetBoundary: Int, payload: ByteArray) -> Unit)? = null

    /**
     * 控制器 LE ACL 单包上限（LE_READ_BUFFER_SIZE 实测，默认 27B）。
     * ATT MTU 不能超过它减去 L2CAP 头 4B，否则手机发超大 ATT PDU 会被控制器拒收。
     */
    @Volatile
    var leAclDataLen: Int = 27
        private set

    /** LE LL Features byte0 bit5：固件是否支持 DLE（决定能否单包发 122B Server Info）。 */
    @Volatile
    private var leDleFeature: Boolean = false

    // ── LE 连接登记：广播（ADV_IND 可连接）上手机连进来时，控制器自动建链、自动停广播。

    private val leConnLock = Object()
    private val leHandles = HashSet<Int>()
    private val lePeers = HashMap<Int, String>()

    /** 广播挂起标志：LE 连接断开后要不要把广播再挂回去（beacon 还在等手机时是 true）。 */
    @Volatile
    private var advertisingWanted: Boolean = false

    @Volatile
    private var lastAdvData: ByteArray? = null

    @Volatile
    private var lastScanRsp: ByteArray = ByteArray(0)

    /** 静态随机 LE 地址（每次 dongle 启动生成一次）：绕开手机对固定公共地址 8A:88:1B:40:1E:3B 的
     *  GATT 缓存 / 已配对记录，使手机每轮都走完整的 ICCOA 服务发现与 ...9101 写入。 */
        private set

    fun isLeHandle(handle: Int): Boolean = synchronized(leConnLock) { handle in leHandles }

    fun registerLeHandle(handle: Int, peerAddress: String) {
        synchronized(leConnLock) {
            leHandles += handle
            lePeers[handle] = peerAddress
        }
    }

    /**
     * LE 链路建立/断开通知（补登记路径专用）。
     *
     * RTL8761B 固件在手机连上来时**不一定**上报 `EVT_LE_META` 的 LE Connection Complete，
     * 我们是从第一条 CID 4 ATT 数据反推出句柄的；若只靠 LE Meta 通知上层，
     * `UsbBtManager.phoneConnected` 会一直为 false，IccoaManager 的 500ms 压制巡检
     * 就会在 Client Info 之后继续反复关闭 SDK 的 BluetoothLeService，打断 P2P 建组。
     */
    @Volatile
    var onLeLinkState: ((connected: Boolean, peer: String) -> Unit)? = null

    /** 清登记，返回对端地址（不是 LE 链路返回 null）。 */
    fun clearLeHandle(handle: Int): String? {
        val peer = synchronized(leConnLock) {
            if (leHandles.remove(handle)) lePeers.remove(handle) else null
        }
        if (peer != null) onLeLinkState?.invoke(false, peer)
        return peer
    }

    /** LE 链路断开后，beacon 还挂着的话把广播重新开起来（LE 可连接广播在连接建立时被控制器自动停了）。 */
    fun restartAdvertisingIfWanted() {
        if (!advertisingWanted) return
        val data = lastAdvData ?: return
        val rsp = lastScanRsp
        Thread({ startLeAdvertising(data, rsp) }, "usbbt-adv-restart").start()
    }

    @Volatile
    var info: Info? = null
        private set

    @Volatile
    var isReady: Boolean = false
        private set

    private var connection: UsbDeviceConnection? = null
    private var transport: UsbHciTransport? = null
    private var dongle: UsbBtDongle? = null

    /** 报给手机的设备名，初始化时写进控制器；[rename] 之后立即改。 */
    @Volatile
    var localName: String = DEFAULT_NAME
        private set

    /** 开着时手机能在蓝牙列表里搜到这颗接收器。 */
    private var discoverable: Boolean = true

    private val pendingLock = java.lang.Object()

    /**
     * 在飞命令的等待者：按 opcode 分桶，桶内按**发出顺序**排队。
     *
     * HCI 的回执没有序号，但控制器是按顺序处理命令的 —— 第 N 条命令的回执一定先于第 N+1 条。
     * 所以同 opcode 的多条命令也能按发出顺序对上号。
     *
     * 为什么不能按 opcode 存一个槽位（老做法）：上一条命令超时后**迟到**的回执会被下一条
     * 同 opcode 的命令冒领。实测踩过：CREATE_CONNECTION 等满 2 秒放弃，26 毫秒后它的
     * Command Status 才到，被紧接着发出的第二条 CREATE_CONNECTION 认领 —— 第二条于是以为
     * 「自己的命令被控制器接受了」，其实那条回执是第一条的。
     *
     * 现在超时的那条留在桶里标成**孤儿**：它迟到的回执销掉孤儿自己，不会算到别人头上。
     */
    private class Waiter(val opcode: Int) {
        /** 等回执的线程填这里；[UsbBtController.post] 出去的命令没有线程等，直接标 done。 */
        @Volatile
        var complete: Hci.CommandComplete? = null

        @Volatile
        var status: Int? = null

        @Volatile
        var done = false

        /** 超时了，但回执还在路上（孤儿）。它的回执只能销到自己头上。 */
        @Volatile
        var orphan = false

        /** 变成孤儿的时间；用来判断「回执是不是等得太久，干脆放弃这个孤儿」。 */
        @Volatile
        var orphanAt = 0L
    }

    private val waiters = HashMap<Int, ArrayDeque<Waiter>>()

    /**
     * 广播命令的串行锁：republish 时「停」和「启动」会从两个线程同时进来，而 send 的回执
     * 按 opcode 认领 —— 两条 LE_SET_ADVERTISE_ENABLE 同时在飞，一条会把另一条的回执抢走，
     * 被抢的那条等满超时报「没有回执」，广播状态也就乱了。start/stop 全程串行化。
     */
    private val advertisingLock = java.lang.Object()

    /** 找设备 → 申请权限（由调用方负责，见 [UsbBtPermission]）→ 打开 → claim → 初始化。 */
    fun start(device: UsbBtDongle, localName: String = "", discoverable: Boolean = true): StartResult {
        this.localName = localName.trim().ifEmpty { DEFAULT_NAME }
        this.discoverable = discoverable
        this.dongle = device
        val manager = context.getSystemService(Context.USB_SERVICE) as? UsbManager ?: return StartResult.NoUsbHost
        if (!manager.hasPermission(device.device)) {
            return StartResult.NoPermission(device.describe())
        }
        val opened = try {
            manager.openDevice(device.device)
        } catch (e: RuntimeException) {
            log("openDevice 失败：${e.javaClass.simpleName}")
            null
        } ?: return StartResult.ClaimFailed("openDevice 返回 null（权限没生效或被系统拦了）")

        connection = opened
        val link = UsbHciTransport(
            connection = opened,
            dongle = device,
            listener = object : UsbHciTransport.Listener {
                override fun onEvent(event: Hci.Event) = handleEvent(event)
                override fun onAcl(handle: Int, packetBoundary: Int, payload: ByteArray) {
                    // ATT 固定通道 CID 0x0004 只出现在 BLE 链路上。即使 LE Connection Complete
                    // 子事件没被登记成功（如 Enhanced 0x0A 或事件被吞），也必须把 ATT 交给
                    // GATT 服务端，否则手机服务发现请求会被经典 L2capLayer 当未知 CID 丢弃，
                    // 表现就是「能扫到、能连上、十几秒后手机超时断开」。
                    val cid = if (payload.size >= 4) {
                        (payload[2].toInt() and 0xFF) or ((payload[3].toInt() and 0xFF) shl 8)
                    } else -1
                    if (isLeHandle(handle) || cid == 0x0004) {
                        if (!isLeHandle(handle)) {
                            registerLeHandle(handle, "LE-ATT")
                            onLeLinkState?.invoke(true, "LE-ATT")
                            log("LE 句柄补登记：$handle（来自 CID 4 ATT 数据）")
                            // 固件支持 DLE 位时才在连接期下发 LE_SET_DATA_LENGTH；
                            // 否则严格复现 10:42 基线命令序列，避免影响服务发现时序。
                            if (leDleFeature) applyLeDataLength(handle)
                            else log("LE DLE 对照诊断：固件不支持 DLE，连接期不下发 LE_SET_DATA_LENGTH，完全复现 10:42 HCI 命令序列")
                        }
                        onLeAcl?.invoke(handle, packetBoundary, payload)
                    } else {
                        onAcl?.invoke(handle, packetBoundary, payload)
                    }
                }

                override fun onTransportClosed(reason: String) {
                    log("传输层关闭：$reason")
                    isReady = false
                }
            },
            log = log,
        )
        transport = link
        if (!link.start()) {
            closeQuietly()
            return StartResult.ClaimFailed(link.reason.ifEmpty { "claim 失败" })
        }
        val failure = initialise()
        if (failure != null) {
            closeQuietly()
            return failure
        }
        isReady = true
        return StartResult.Started(checkNotNull(info), device.describe())
    }

    /**
     * 发一条初始化命令；只有 Reset 没回执时再试几次。
     *
     * 刚被上一个进程放开、或系统刚枚举完的接收器，第一次 Reset 常常石沉大海：
     * 上一个进程刚放手时控制器还在收尾（或者它自己有个没撤掉的寻呼在跑），
     * 要到 2～3 秒后才回 Reset 的回执。实测 2026-12-05 13:58：Reset 的回执
     * 在第 2.5 秒和第 5 秒各来一次，而通用命令超时是 2 秒 —— 每次都刚好输在起跑线上，
     * 初始化直接判失败（「初始化卡在『Reset（没有回执）』」）。
     * 隔一分钟再拉一次就正常了（68 毫秒跑完 16 步）。
     *
     * 所以初始化这一步要有耐心：Reset 给 5 秒（它把控制器拉回干净状态，重发没有副作用），
     * 再试 3 次；别的命令 3 秒、只试一次（重发可能改变控制器状态）。
     */
    private fun sendWithResetRetry(step: String, packet: ByteArray): Hci.CommandComplete? {
        val isReset = step == "Reset"
        val timeout = if (isReset) INIT_RESET_TIMEOUT_MS else INIT_COMMAND_TIMEOUT_MS
        var result = send(packet, timeout)
        if (result != null || !isReset) return result
        repeat(RESET_RETRY_TIMES) {
            try {
                Thread.sleep(RESET_RETRY_GAP_MS)
            } catch (e: InterruptedException) {
                Thread.currentThread().interrupt()
                return result
            }
            result = send(packet, timeout)
            if (result != null) return result
        }
        return result
    }

    /**
     * 等控制器 ready：发一条最轻的命令探活，拿到回执就算 ready。
     *
     * 从上一个进程手里接过来的控制器，固件要几秒才恢复响应。等它 ready 再发初始化序列，
     * 每条命令的回执就都是毫秒级 —— 比「每条命令都等满超时再重试」快得多，也准得多。
     *
     * 探活用的是 ReadBdAddr：只读，不改任何控制器状态。
     */
    private fun awaitControllerReady(): Boolean {
        val deadline = System.currentTimeMillis() + READY_TIMEOUT_MS
        var attempt = 0
        while (System.currentTimeMillis() < deadline) {
            attempt++
            val began = System.currentTimeMillis()
            val probe = send(Hci.command(Hci.READ_BD_ADDR), READY_PROBE_TIMEOUT_MS)
            val spent = System.currentTimeMillis() - began
            if (probe != null) {
                log("控制器就绪：探活第 $attempt 次就拿到回执（等了 $spent 毫秒）")
                return true
            }
            // 拔插后旧 UsbDeviceConnection 已失效时 send() 会 0ms 立即返回 null，
            // 不退避会在 20 秒内空转几十万次刷屏日志；0ms 失败时休眠 50ms 并降频输出。
            if (spent < 50L) {
                try {
                    Thread.sleep(50L)
                } catch (_: InterruptedException) {
                    Thread.currentThread().interrupt()
                    return false
                }
            }
            if (attempt == 1 || attempt % 20 == 0) {
                log("控制器还没就绪：探活第 $attempt 次没有回执（等了 $spent 毫秒），再等等")
            }
        }
        return false
    }

    /** 初始化序列。返回 null 表示成功；否则是失败的那一步。 */
    private fun initialise(): StartResult? {
        // 控制器刚从上一个进程交到我们手里（应用重启、APK 重装、USB 刚被 claim）时，
        // CSR 固件要几秒才恢复响应：这段时间里发出去的命令，回执会迟到 5 秒以上。
        //
        // 2026-12-05 实测（14:11 那次）：Reset 的回执在 5.541 秒后才到，而当时的等待上限是 5 秒 ——
        // 差 541 毫秒，三次重试的回执（5.5s / 5.5s / 5.5s）全被判成「没有回执」，初始化直接失败。
        // 而同一个控制器在**已经 ready** 的时候，16 步初始化只要 68 毫秒。
        //
        // 所以先探一次活：拿到回执说明固件 ready 了，后面的命令就都是毫秒级。
        // 探活用 ReadBdAddr（只读，不改任何状态）。
        if (!awaitControllerReady()) {
            log("等控制器就绪超时了，接着往下试初始化序列")
        }
        // 必需项：失败就整体失败。其余（读版本、查询模式、扫描类型等）有些旧控制器不认，失败只记日志。
        // 先 Reset，再按芯片类型补固件：RTL8761B(U) 的 ROM 里没有完整固件，
        // 不灌固件的话 BD_ADDR 全 0、射频不工作，后续 HCI 命令虽回 status=0 但空中全静默。
        // CSR8510 等免固件芯片在 ensureLoaded 里读到非 8761B ROM 版本后直接跳过。
        val resetResult = sendWithResetRetry("Reset", Hci.command(Hci.RESET))
        if (resetResult == null) return StartResult.InitFailed("Reset（没有回执）", -1)
        if (resetResult.status != 0) return StartResult.InitFailed("Reset", resetResult.status)
        if (!Rtl8761bFirmwareLoader.ensureLoaded(
                context,
                dongle?.device?.vendorId ?: -1,
                { packet, timeout -> send(packet, timeout) },
                log,
            )
        ) {
            return StartResult.InitFailed("RTL8761B 固件加载", -1)
        }

        val mustSucceed = setOf(
            "ReadBdAddr", "ReadBufferSize", "SetEventMask",
            "WriteSimplePairingMode", "WriteClassOfDevice", "WriteLocalName", "WriteScanEnable",
        )
        val order = listOf(
            "ReadLocalVersion" to Hci.command(Hci.READ_LOCAL_VERSION),
            "ReadLocalFeatures" to Hci.command(Hci.READ_LOCAL_SUPPORTED_FEATURES),
            "ReadBdAddr" to Hci.command(Hci.READ_BD_ADDR),
            "ReadBufferSize" to Hci.command(Hci.READ_BUFFER_SIZE),
            "SetEventMask" to Hci.command(Hci.SET_EVENT_MASK, Hci.eventMask()),
            "WriteSimplePairingMode" to Hci.command(Hci.WRITE_SIMPLE_PAIRING_MODE, byteArrayOf(1)),
            "WriteInquiryMode" to Hci.command(Hci.WRITE_INQUIRY_MODE, byteArrayOf(Hci.INQUIRY_MODE_RSSI_EIR.toByte())),
            "WriteDefaultLinkPolicy" to Hci.command(Hci.WRITE_DEFAULT_LINK_POLICY_SETTINGS, Hci.le16(0x0005)),
            "WriteClassOfDevice" to Hci.command(Hci.WRITE_CLASS_OF_DEVICE, Hci.classOfDevice(DEFAULT_CLASS_OF_DEVICE)),
            "WriteLocalName" to Hci.command(Hci.WRITE_LOCAL_NAME, Hci.localName(localName)),
            // 扩展查询响应（EIR）：设备名 + FE35 服务 UUID。
            // 手机 HiCar 在经典蓝牙发现阶段按 FE35 过滤设备，EIR 里没有这个 UUID 就找不到车机。
            "WriteExtendedInquiryResponse" to Hci.command(Hci.WRITE_EXTENDED_INQUIRY_RESPONSE, Hci.extendedInquiryResponse(Hci.eirPayload(localName))),
            "ReadInquiryResponseTxPower" to Hci.command(Hci.READ_INQUIRY_RESPONSE_TX_POWER),
            "WriteInquiryScanType" to Hci.command(Hci.WRITE_INQUIRY_SCAN_TYPE, byteArrayOf(1)),
            "WritePageScanType" to Hci.command(Hci.WRITE_PAGE_SCAN_TYPE, byteArrayOf(0)),
            // 默认窗口只有 11ms/1.28s，手机寻呼大概率撞不上；拉到半周期，配对才稳。
            "WritePageScanActivity" to Hci.command(Hci.WRITE_PAGE_SCAN_ACTIVITY, Hci.pageScanActivity(PAGE_SCAN_INTERVAL, PAGE_SCAN_WINDOW)),
            // 「可被发现」关掉时也留 page scan（0x2）：已配对的手机要能连进来。
            "WriteScanEnable" to Hci.command(Hci.WRITE_SCAN_ENABLE, byteArrayOf((if (discoverable) Hci.SCAN_ENABLE_BOTH else Hci.SCAN_ENABLE_PAGE).toByte())),
        )
        var bdAddress: String? = null
        var version = 0
        var revision = 0
        var lmpVersion = 0
        var manufacturer = 0
        var aclMtu = 0
        var aclMax = 0
        var scoMtu = 0
        var scoMax = 0

        for ((step, packet) in order) {
            val opcode = Hci.opcodeOf(packet)
            val result = sendWithResetRetry(step, packet)
            if (result == null) {
                if (step in mustSucceed) return StartResult.InitFailed("$step（没有回执）", -1)
                log("初始化 $step：没有回执，跳过（非必需）")
                continue
            }
            if (result.status != 0) {
                if (step in mustSucceed) return StartResult.InitFailed(step, result.status)
                log("初始化 $step：状态 0x${result.status.toString(16)}，跳过（非必需）")
                continue
            }
            when (opcode) {
                Hci.READ_BD_ADDR -> bdAddress = Hci.bdAddress(result.returns, 1)
                Hci.READ_LOCAL_VERSION -> {
                    version = Hci.u8(result.returns, 1)
                    revision = Hci.u16(result.returns, 2)
                    lmpVersion = Hci.u8(result.returns, 4)
                    manufacturer = Hci.u16(result.returns, 5)
                }

                Hci.READ_BUFFER_SIZE -> {
                    aclMtu = Hci.u16(result.returns, 1)
                    scoMtu = Hci.u8(result.returns, 3)
                    aclMax = Hci.u16(result.returns, 4)
                    scoMax = Hci.u16(result.returns, 6)
                }
            }
        }

        if (bdAddress == null) return StartResult.InitFailed("ReadBdAddr（读不到地址）", -1)

        // 读回两个状态：手机搜不到 / 配对不上时，先看这里到底是不是「可被发现」。
        // 写命令回 0 只代表控制器收下了，不代表它真开了扫描。
        val scan = send(Hci.command(Hci.READ_SCAN_ENABLE), COMMAND_TIMEOUT_MS)
        if (scan == null) {
            log("读回扫描使能：没有回执")
        } else if (scan.status != 0) {
            log("读回扫描使能：状态 0x${scan.status.toString(16)}")
        } else {
            val mode = scan.returns.getOrNull(1)?.toInt()?.and(0xFF)
            log("读回扫描使能：0x${mode?.toString(16) ?: "?"}（0=不可见 1=可被查询 2=可被连接 3=两者都开）")
        }
        val readName = send(Hci.command(Hci.READ_LOCAL_NAME), COMMAND_TIMEOUT_MS)
        if (readName != null && readName.status == 0 && readName.returns.size > 2) {
            val text = readName.returns.copyOfRange(1, readName.returns.size)
                .takeWhile { it.toInt() != 0 }
                .toByteArray()
                .toString(Charsets.UTF_8)
            log("读回本机名：「$text」")
        }

        negotiateLeDataLength()

        info = Info(
            bdAddress = bdAddress,
            hciVersion = version,
            hciRevision = revision,
            lmpVersion = lmpVersion,
            manufacturer = manufacturer,
            aclMtu = if (aclMtu > 0) aclMtu else 1021,
            aclMaxPackets = if (aclMax > 0) aclMax else 10,
            scoMtu = scoMtu,
            scoMaxPackets = scoMax,
        )
        return null
    }

    /**
     * 尝试启用 BT 4.2 LE 数据长度扩展（DLE）。
     *
     * <p>RTL8761B 固件加载后 LE_READ_BUFFER_SIZE 默认只有 27B，ATT MTU 被迫锁在 23。
     * 手机端 ICCOA 的 Client Info JSON 约 180B，MTU 23 下只能走 Prepare Write，
     * 实测手机连发两次 Prepare Write 后都发 Execute Write(flag=0 取消) 并 10 秒后断开。
     * 若控制器支持 DLE，写 suggested default 251B 后重新读 LE buffer；
     * 成功则 ATT MTU 可提到 247，Client Info 一包写完。不支持则维持 27B/23 的保守值。
     */
    private fun negotiateLeDataLength() {
        fun readLeBuf(): Int {
            val r = send(Hci.command(Hci.LE_READ_BUFFER_SIZE), COMMAND_TIMEOUT_MS)
            // CommandComplete.returns 首字节是 status，故参数从 offset 1 起（小端）。
            val len = if (r != null && r.status == 0 && r.returns.size >= 3) Hci.u16(r.returns, 1) else -1
            log("LE 读缓冲：status=${r?.status?.toString(16) ?: "无回执"}，ACL 数据长度=${len}B，returns=${r?.let { Hci.hex(it.returns) } ?: "-"}")
            return len
        }
        val feats = send(Hci.command(Hci.LE_READ_LOCAL_SUPPORTED_FEATURES), COMMAND_TIMEOUT_MS)
        // LE LL Features byte0 bit5 = LE Data Packet Length Extension (DLE)。
        // 小米 ICCOA 客户端把每次 ATT Notification 当完整 JSON 解析（ConnectInfoEnvelope.g），
        // 122B Server Info 必须单包送达，因此 MTU 23 是硬阻塞；先核实固件是否具备 DLE 位。
        val dleSupported = feats != null && feats.status == 0 && feats.returns.size >= 2 &&
            (feats.returns[1].toInt() and 0x20) != 0
        leDleFeature = dleSupported
        log("LE 读本地特性：status=${feats?.status?.toString(16) ?: "无回执"}，" +
            "returns=${feats?.let { Hci.hex(it.returns) } ?: "-"}，DLE(bit5)=$dleSupported")
        val before = readLeBuf()
        val max = send(Hci.command(Hci.LE_READ_MAX_DATA_LENGTH), COMMAND_TIMEOUT_MS)
        log("LE 读最大数据长度：status=${max?.status?.toString(16) ?: "无回执"}，returns=${max?.let { Hci.hex(it.returns) } ?: "-"}")
        // RTL8761B 固件下 LE_READ_MAX_DATA_LENGTH 只回 2B 参数（非规范 8B）、
        // 写 suggested default 后 LE_READ_BUFFER_SIZE 仍报 27B，因此不靠这两条命令判能力，
        // 改为无条件试发 suggested 251B，最终以连接后的 LE Data Length Change 事件为准。
        val wr = send(
            Hci.command(Hci.LE_WRITE_SUGGESTED_DEFAULT_DATA_LENGTH, byteArrayOf(0xFB.toByte(), 0x00, 0x48, 0x08)),
            COMMAND_TIMEOUT_MS,
        )
        log("LE 写建议默认数据长度 251B/2120us：status=${wr?.status?.toString(16) ?: "无回执"}")
        val after = readLeBuf()
        leAclDataLen = if (after > 0) after else if (before > 0) before else 27
        log("LE DLE 初始化：LE_READ_BUFFER_SIZE ${before}B → ${after}B → ATT MTU 上限 ${attMtuLimit()}B（连接后以 Data Length Change 为准）")
    }

    /** 按控制器 LE ACL 缓冲算 ATT MTU 上限（减去 L2CAP 头 4B，下限 23）。 */
    fun attMtuLimit(): Int = (leAclDataLen - 4).coerceIn(23, 517)

    /** LE 连接建立后无条件试发 DLE 251B；status=0 时乐观抬升 ATT MTU 做实包验证。 */
    fun applyLeDataLength(handle: Int): Int? {
        val r = send(
            Hci.command(Hci.LE_SET_DATA_LENGTH, byteArrayOf(
                (handle and 0xFF).toByte(), ((handle ushr 8) and 0xFF).toByte(),
                0xFB.toByte(), 0x00, 0x48, 0x08,
            )),
            COMMAND_TIMEOUT_MS,
        )
        val status = r?.status
        log("LE Set Data Length（句柄 $handle → 251B）：status=${status?.toString(16) ?: "无回执"}")
        if (status == 0 && leDleFeature) {
            // 固件 LE LL Features 明确声明支持 DLE（bit5），且 LE_SET_DATA_LENGTH 成功：
            // 立即抬升 ATT MTU 上限到 247，使 122B Server Info 能单包通知送达
            // （小米 ConnectInfoEnvelope 逐包 Gson.fromJson，不接受跨包拼接）。
            leAclDataLen = 251
            log("LE DLE 已启用（固件支持 bit5 + LE_SET_DATA_LENGTH status=0）：ATT MTU 上限 247B")
        } else {
            val buf = send(Hci.command(Hci.LE_READ_BUFFER_SIZE), COMMAND_TIMEOUT_MS)
            val len = if (buf != null && buf.status == 0 && buf.returns.size >= 3) Hci.u16(buf.returns, 1) else -1
            // 固件不支持 DLE（bit5=0）时必须保持 27B → ATT MTU 23，避免破坏 10:42 基线。
            log("LE DLE 对照诊断：dleFeature=$leDleFeature，保持真实 ATT MTU 上限 ${attMtuLimit()}B（LE_READ_BUFFER_SIZE=${len}B）")
        }
        return status
    }

    /** 收到 HCI_LE_Data_Length_Change：同步链路实际生效的 ACL 长度，ATT MTU 随之调整。 */
    fun onLeDataLengthChange(dlc: Hci.LeDataLengthChange) {
        val effective = minOf(dlc.maxTxOctets, dlc.maxRxOctets)
        leAclDataLen = effective
        log("LE Data Length Change（句柄 ${dlc.handle}）：tx=${dlc.maxTxOctets}B/${dlc.maxTxTime}us，rx=${dlc.maxRxOctets}B/${dlc.maxRxTime}us → ATT MTU 上限 ${attMtuLimit()}B")
    }

    /** 改本机名（HiCar 里会显示成车机名）。返回 HCI 状态码，0 表示成功。 */
    fun rename(name: String): Int {
        val status = sendStatus(Hci.command(Hci.WRITE_LOCAL_NAME, Hci.localName(name)))
        if (status == 0) localName = name.trim().ifEmpty { DEFAULT_NAME }
        return status
    }

    /** 写扩展查询响应（EIR）：HiCar 的服务 UUID 放这里。不写就只保留名字。 */
    fun writeExtendedInquiryResponse(eir: ByteArray): Int =
        sendStatus(Hci.command(Hci.WRITE_EXTENDED_INQUIRY_RESPONSE, Hci.extendedInquiryResponse(eir)))

    /**
     * 在 dongle 上启动传统 BLE 广播（外置模式：广播地址 = dongle 公共地址 = FE35 服务地址）。
     *
     * 参数与系统蓝牙 `startAdvertising` 低延迟档一致：ADV_IND 可连接不定向、公共地址、
     * 间隔 160×0.625ms（约 100ms）、三个通道全开。[advData] 用 `BleAdvertisement.legacyAdvertisingData`
     * 拼出的空口数据（Flags + Service Data），系统蓝牙栈平时自己加的 Flags 这里由调用方拼进去。
     *
     * 先停再设再开：广播开着时控制器多半拒绝改参数，而 [stopLeAdvertising] 与这里的重复停是幂等的。
     * 全部命令状态 0 才算成功。
     */
    fun startLeAdvertising(advData: ByteArray, scanRsp: ByteArray = ByteArray(0)): Boolean {
        if (classicOnlyMode()) {
            writeScanEnable(3)
            log("经典蓝牙可发现 A/B：scan_enable=0x3，不发 LE 广播，请用系统蓝牙搜 CSR8510A10 / 00:1A:7D:DA:71:13")
            return false
        }
        synchronized(advertisingLock) {
            diagnoseLeRadioIfNeeded()
            // CSR8510 不能同时做经典扫描和 LE 广播：scan_enable=0x3 时广播发不出去。
            // 2026-12-26 手机 OTG 实测：写成 0x2（保留 page scan）时 HCI 全部返回 0、
            // 广播持续运行两分钟不中断，但 nRF Connect 始终扫不到 00:1A:7D:DA:71:13 ——
            // 说明 page scan 仍占用射频、把 LE 广播压住了。这里彻底关掉经典扫描做 A/B 验证；
            // 停广播后 restoreScanEnable() 会把经典扫描恢复回去。
            writeScanEnable(0)
            log("LE 广播：经典扫描彻底关 0x0（排除 page scan 抢射频），再开 LE 广播")
            log("LE 广播：读回扫描使能 0x${readScanEnableMode()?.toString(16) ?: "?"}")
            // 先停（重复停返回「已在停」也算过）：保证参数能在干净状态下设置。
            val stop = send(Hci.command(Hci.LE_SET_ADVERTISE_ENABLE, byteArrayOf(0)), COMMAND_TIMEOUT_MS)
            if (stop != null && stop.status != 0) {
                log("LE 广播：先停旧广播失败，状态 0x${Integer.toHexString(stop.status)}")
            }
            // 用控制器公共地址（8A:88:1B:40:1E:3B）广播：与 10:42 唯一跑通完整服务发现的配置一致。
            val steps = listOf(
                "LE 广播参数" to Hci.command(
                    Hci.LE_SET_ADVERTISING_PARAMETERS,
                    Hci.leAdvertisingParameters(160, 0x00),
                ),
                "LE 扫描响应" to Hci.command(Hci.LE_SET_SCAN_RESPONSE_DATA, Hci.leAdvertisingData(scanRsp)),
                "LE 广播数据" to Hci.command(Hci.LE_SET_ADVERTISING_DATA, Hci.leAdvertisingData(advData)),
                "LE 开广播" to Hci.command(Hci.LE_SET_ADVERTISE_ENABLE, byteArrayOf(1)),
            )
            var failed = false
            for ((step, packet) in steps) {
                val result = send(packet, COMMAND_TIMEOUT_MS)
                if (result == null) {
                    log("LE 广播：$step 没有回执")
                    failed = true
                    break
                }
                if (result.status != 0) {
                    log("LE 广播：$step 状态 0x${Integer.toHexString(result.status)}")
                    failed = true
                    break
                }
            }
            if (failed) {
                restoreScanEnable()
                return false
            }
            advertisingWanted = true
            lastAdvData = advData
            lastScanRsp = scanRsp
        }
        return true
    }

    /**
     * A/B 诊断：读回 dongle 的 LE 能力并尝试打开被部分 CSR/Broadcom ROM 默认关闭的 LE 射频开关。
     * 仅当 debug.qplay.usbbt.minadv=1 时执行，不影响正常路径。
     */
    private fun sysPropOn(name: String): Boolean = try {
        val sp = Class.forName("android.os.SystemProperties")
        "1" == sp.getMethod("get", String::class.java).invoke(null, name)
    } catch (e: Throwable) {
        false
    }

    /** A/B：只开经典蓝牙 Inquiry+Page scan（0x3），不发 LE 广播。 */
    private fun classicOnlyMode(): Boolean = sysPropOn("debug.qplay.usbbt.classic")

    private fun diagnoseLeRadioIfNeeded() {
        if (!sysPropOn("debug.qplay.usbbt.minadv")) return
        val probes = listOf(
            "LE 读本地版本" to Hci.command(Hci.READ_LOCAL_VERSION),
            "LE 读本地特性" to Hci.command(Hci.READ_LOCAL_SUPPORTED_FEATURES),
            "LE 读支持命令" to Hci.command(Hci.READ_LOCAL_SUPPORTED_COMMANDS),
            "LE 读 LE 特性" to Hci.command(Hci.LE_READ_LOCAL_SUPPORTED_FEATURES),
            "LE 读支持状态" to Hci.command(Hci.LE_READ_SUPPORTED_STATES),
            "LE 读缓冲" to Hci.command(Hci.LE_READ_BUFFER_SIZE),
            "LE 读广播发射功率" to Hci.command(Hci.LE_READ_ADVERTISING_CHANNEL_TX_POWER),
            "LE 设事件掩码" to Hci.command(Hci.LE_SET_EVENT_MASK, ByteArray(8) { 0xFF.toByte() }),
            "LE Host Support 开" to Hci.command(Hci.WRITE_LE_HOST_SUPPORT, byteArrayOf(1, 0)),
            "LE 发射机测试 2402MHz" to Hci.command(Hci.LE_TRANSMITTER_TEST, byteArrayOf(0, 0x25, 0)),
            "LE 结束测试" to Hci.command(Hci.LE_TEST_END),
        )
        for ((name, packet) in probes) {
            val r = send(packet, COMMAND_TIMEOUT_MS)
            log("LE 诊断 $name：status=${r?.status?.toString(16) ?: "无回执"}，returns=${r?.let { Hci.hex(it.returns) } ?: "-"}")
        }
    }

    /** 停掉 dongle 的 BLE 广播。重复调用无害。停完按 discoverable 恢复经典扫描。 */
    fun stopLeAdvertising(): Boolean {
        synchronized(advertisingLock) {
            val result = send(Hci.command(Hci.LE_SET_ADVERTISE_ENABLE, byteArrayOf(0)), COMMAND_TIMEOUT_MS)
            if (result == null) {
                log("LE 广播：停广播没有回执")
                return false
            }
            // 0x0C「命令不允许」通常意味着本来就没在广播，不算失败。
            if (result.status != 0 && result.status != 0x0C) {
                log("LE 广播：停广播状态 0x${Integer.toHexString(result.status)}")
                return false
            }
            advertisingWanted = false
            restoreScanEnable()
        }
        return true
    }

    /**
     * 经典扫描恢复到应用自己维护的状态。
     *
     * 「可被发现」（inquiry）开着时是 0x3；关掉时也要留 0x2（只关可被查询、保留可被连接）：
     * 关掉 page scan 之后**已经配对过的手机也连不上** —— 经典连接的建立要车机在 page scan 状态里
     * 才会被应答，手机侧会等到 Page Timeout。
     */
    fun restoreScanEnable() {
        val mode = if (discoverable) Hci.SCAN_ENABLE_BOTH else Hci.SCAN_ENABLE_PAGE
        writeScanEnable(mode)
        log("LE 广播：恢复经典扫描 0x$mode")
    }

    /** 写设备类。 */
    fun writeClassOfDevice(classOfDevice: Int): Int =
        sendStatus(Hci.command(Hci.WRITE_CLASS_OF_DEVICE, Hci.classOfDevice(classOfDevice)))

    /** 扫描使能：0 不可见、1 可被查询、2 可被连接、3 两者。 */
    fun writeScanEnable(mode: Int): Int =
        sendStatus(Hci.command(Hci.WRITE_SCAN_ENABLE, byteArrayOf(mode.toByte())))

    /**
     * 读回当前扫描使能。读不到返回 null。
     *
     * 写命令回 0 只代表控制器收下了，不代表它真按那个值生效了 —— 扫描状态是这台机子上
     * 最容易「写成功但没生效」的地方，出了问题先读回来看一眼。
     */
    fun readScanEnableMode(): Int? {
        val result = send(Hci.command(Hci.READ_SCAN_ENABLE), COMMAND_TIMEOUT_MS)
        if (result == null || result.status != 0) return null
        return result.returns.getOrNull(1)?.toInt()?.and(0xFF)
    }

    /** 发一条命令并等 Command Complete，只回报状态码；超时返回 -1。 */
    fun sendStatus(packet: ByteArray, timeoutMs: Long = COMMAND_TIMEOUT_MS): Int =
        send(packet, timeoutMs)?.status ?: -1

    /**
     * 只把命令写下去，不等回执。
     *
     * 必须用在「事件线程里回事件」的场合（IO 能力、数字比对、归还缓冲额度……）：
     * 事件线程跑去等回执，而回执正是这条线程读出来的，只会自己把自己锁住两秒，
     * 这期间手机那边早就超时了。
     *
     * 写出去的命令照样登记进回执账本（见 [Waiter]）：控制器会回它的回执，
     * 不登记的话这条回执会被后面同 opcode 的命令冒领。
     */
    fun post(packet: ByteArray): Boolean {
        val link = transport ?: return false
        val waiter = Waiter(Hci.opcodeOf(packet))
        synchronized(pendingLock) {
            waiters.getOrPut(waiter.opcode) { ArrayDeque() }.addLast(waiter)
            // 没人等这条回执：直接标成已了结，回执来的时候销掉就行。
            waiter.done = true
        }
        if (!link.writeCommand(packet)) {
            synchronized(pendingLock) { waiters[waiter.opcode]?.remove(waiter) }
            return false
        }
        return true
    }

    /** 发一条命令并等 Command Complete。超时返回 null。 */
    fun send(packet: ByteArray, timeoutMs: Long = COMMAND_TIMEOUT_MS): Hci.CommandComplete? {
        val link = transport ?: return null
        val waiter = Waiter(Hci.opcodeOf(packet))
        synchronized(pendingLock) {
            waiters.getOrPut(waiter.opcode) { ArrayDeque() }.addLast(waiter)
        }
        if (!link.writeCommand(packet)) {
            synchronized(pendingLock) { waiters[waiter.opcode]?.remove(waiter) }
            return null
        }
        val deadline = System.currentTimeMillis() + timeoutMs
        synchronized(pendingLock) {
            while (!waiter.done) {
                val left = deadline - System.currentTimeMillis()
                if (left <= 0) break
                try {
                    pendingLock.wait(left)
                } catch (e: InterruptedException) {
                    Thread.currentThread().interrupt()
                    break
                }
            }
        }
        if (!waiter.done) {
            // 超时：把自己标成孤儿**留在桶里** ——
            // 它迟到的回执必须销在自己头上，不能算到后面那条同 opcode 的命令头上。
            synchronized(pendingLock) {
                waiter.orphan = true
                waiter.orphanAt = System.currentTimeMillis()
                pendingLock.notifyAll()
            }
            return null
        }
        waiter.complete?.let { return it }
        return waiter.status?.let { Hci.CommandComplete(1, waiter.opcode, it, ByteArray(0)) }
    }

    /**
     * 把一条回执交给该 opcode 桶里**最早**的那条命令。
     *
     * 桶里排头的可能是孤儿（上一条超时的）：它的回执迟到，销掉孤儿自己就完事，
     * 绝不能算给后面那条。孤儿等太久（超过 [ORPHAN_GRACE_MS]）就当它的回执丢了，
     * 放行给后面那条 —— 别让后面那条无限等下去。
     */
    private fun deliver(opcode: Int, fill: (Waiter) -> Unit) {
        synchronized(pendingLock) {
            val bucket = waiters[opcode] ?: return
            while (true) {
                val head = bucket.peekFirst() ?: return
                if (!head.orphan) {
                    bucket.pollFirst()
                    fill(head)
                    head.done = true
                    pendingLock.notifyAll()
                    return
                }
                if (System.currentTimeMillis() - head.orphanAt < ORPHAN_GRACE_MS) {
                    // 这条回执八成是孤儿的：销掉孤儿，别给后面那条。
                    bucket.pollFirst()
                    pendingLock.notifyAll()
                    return
                }
                // 孤儿等太久了，放弃它，让后面那条接这条回执。
                bucket.pollFirst()
            }
        }
    }

    /** 写一包 ACL。 */
    fun writeAcl(handle: Int, packetBoundary: Int, payload: ByteArray): Boolean =
        transport?.writeAcl(handle, packetBoundary, payload) ?: false

    /**
     * 发送一条完整的 L2CAP PDU（含 4B L2CAP 头），按控制器 LE ACL 能力自动分片。
     *
     * DLE 未真正生效时单包上限就是 27B，而 Server Info 之类的 ATT 响应可能超过 27B；
     * 直接整包写会被固件截断或拒收。首片 PB=1（带 L2CAP 头），续片 PB=0，正好是 HCI 规范。
     */
    /**
     * 发一条 LE ATT 的 L2CAP PDU。
     *
     * 单包（27B 控制器缓冲下所有 ATT 响应都走这条）**必须用 PB=0**：10:42 唯一跑通
     * 完整服务发现 + Prepare Write 的基线就是 PB=0；11:16 引入 [LeAclReassembler] 时
     * 顺手把这里改成 PB=2 后，RTL8761B 固件虽然 `bulkTransfer` 成功返回，却再也不把
     * ACL 包发到空中，手机栈连不上任何 ATT 应答（只发 0x2B2A/0x2A00 就 10 秒超时）。
     * PB=2 只用于手机→车机方向（对端控制器按「完整 L2CAP PDU」解释）；
     * 本端固件对 Host→Controller 的 PB=2 会一直等续包，因此回包保持 PB=0。
     */
    fun writeLeAcl(handle: Int, l2capPdu: ByteArray): Boolean {
        val max = leAclDataLen.coerceAtLeast(27)
        if (l2capPdu.size <= max) return writeAcl(handle, 0, l2capPdu)
        var offset = 0
        while (offset < l2capPdu.size) {
            val end = minOf(offset + max, l2capPdu.size)
            val pb = if (offset == 0) 1 else 0 // 分片首包 1、续包 0
            if (!writeAcl(handle, pb, l2capPdu.copyOfRange(offset, end))) return false
            offset = end
        }
        return true
    }

    private fun handleEvent(event: Hci.Event) {
        when (event.code) {
            Hci.EVT_COMMAND_COMPLETE -> {
                val complete = Hci.commandComplete(event) ?: return
                deliver(complete.opcode) { it.complete = complete }
            }

            Hci.EVT_COMMAND_STATUS -> {
                val status = Hci.commandStatus(event) ?: return
                // 建链、断链、接受连接这类命令控制器只回 Command Status，真正的结果在别的事件里。
                deliver(status.opcode) { it.status = status.status }
                if (status.status != 0) {
                    log("命令 0x${status.opcode.toString(16)} 被拒：0x${status.status.toString(16)}")
                }
            }
        }
        onEvent?.invoke(event)
    }

    /**
     * 改报给手机的设备名。栈没跑起来时返回 false —— 名字存在设置里，下次启动会写进去。
     *
     * 手机可能已经把旧名字记进配对记录，改名后那边要重新扫一次才认；不影响配对密钥。
     */
    fun renameAndRemember(newName: String): Boolean {
        if (!isReady) return false
        if (rename(newName) != 0) return false
        localName = newName.trim().ifEmpty { DEFAULT_NAME }
        return true
    }

    /**
     * 开 / 关「可被发现」。关掉只是别人搜不到，已经配对过的手机照样能连。
     *
     * 「照样能连」的前提是 page scan 还开着（0x2）：经典连接的建立要车机在 page scan 状态里
     * 才会被应答，写成 0x0 的话连配对过的手机也只会等到 Page Timeout。
     */
    fun setDiscoverable(on: Boolean): Boolean {
        if (!isReady) return false
        val mode = if (on) Hci.SCAN_ENABLE_BOTH else Hci.SCAN_ENABLE_PAGE
        if (writeScanEnable(mode) != 0) return false
        discoverable = on
        return true
    }

    /** 停掉：关传输层、清状态。 */
    fun stop() {        isReady = false
        closeQuietly()
    }

    private fun closeQuietly() {
        try {
            transport?.close()
        } catch (e: RuntimeException) {
            Log.w(TAG, "关闭传输层失败：${e.javaClass.simpleName}")
        }
        transport = null
        connection = null
        synchronized(pendingLock) {
            waiters.clear()
            pendingLock.notifyAll()
        }
    }

    companion object {
        private const val TAG = "QPlay-UsbBt"

        /** 常见车载音响的设备类：Audio/Video 大类 + Car audio 次类。手机不按它过滤，留着只为显示正常。 */
        const val DEFAULT_CLASS_OF_DEVICE = 0x240404

        /** 默认本机名。真正投屏前会被 HiCar 侧的命名覆盖。 */
        const val DEFAULT_NAME = "QPlay"

        private const val COMMAND_TIMEOUT_MS = 2000L

        /** 初始化阶段普通命令的等待上限：控制器刚被换手时比平时慢。 */
        private const val INIT_COMMAND_TIMEOUT_MS = 3000L

        /**
         * 初始化阶段 Reset 的等待上限。
         *
         * 上一个进程刚放手时控制器还在收尾，Reset 的回执要好几秒才来
         * （实测 2026-12-05：13:58 那次第 2.5 秒、第 5 秒各来一次；14:11 那次 5.5 秒一次，
         * 比 5 秒的超时上限还多 541 毫秒，三次重试全被判成「没有回执」）。
         *
         * 现在前面有 [awaitControllerReady] 探活挡着，固件 ready 之后 Reset 是毫秒级回执，
         * 这个上限只是兜底。
         */
        private const val INIT_RESET_TIMEOUT_MS = 6000L

        /** Reset 没回执时重试几次（每次都重新发一遍 Reset）。 */
        private const val RESET_RETRY_TIMES = 2

        /**
         * 等控制器 ready 的总时限。
         *
         * 实测固件从接手到恢复响应要 5～6 秒，给 20 秒余量。
         */
        private const val READY_TIMEOUT_MS = 20_000L

        /** 单次探活等回执的上限：固件没 ready 时回执会迟到 5 秒多，所以要比平常宽。 */
        private const val READY_PROBE_TIMEOUT_MS = 8_000L

        /**
         * 孤儿回执的宽限期：命令超时后，它的回执最多再等这么久就该到了。
         *
         * 超过这个时间还没来，就当这条回执丢了，放行给后面同 opcode 的命令 ——
         * 不然后面那条会被一直卡住。
         */
        private const val ORPHAN_GRACE_MS = 2000L

        /** 翻页扫描：周期 1.28s，窗口 0.64s（单位 0.625ms）。 */
        const val PAGE_SCAN_INTERVAL = 0x0800
        const val PAGE_SCAN_WINDOW = 0x0400

        /** 第一次 Reset 没回执时，隔多久再发一次。 */
        private const val RESET_RETRY_GAP_MS = 500L
    }
}
