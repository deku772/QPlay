package com.qplay.usbbt

import java.security.SecureRandom
import java.util.UUID

/**
 * dongle 的 ATT/GATT 服务端：外置蓝牙模式下，手机扫到广播会连上来做 ICCOA 服务发现，
 * 并向 Client Info 特征写入包含验证码的 JSON。
 *
 * 属性布局按 ICCOA SDK（`com.share.connect.ble.BluetoothLeService.buildUnionShareService()`，
 * 从 icar-sdk.dex 反编译核实）+ Android `openGattServer()` 自动挂载的 GAP/GATT 基础特征实现：
 * ```
 * 0x1800 GAP        → 0x2A00 Device Name（dongle 本机名）、0x2A01 Appearance
 * 0x1801 GATT       → 0x2B2A Database Hash、0x2A05 Service Changed + CCCD 0x2902
 * 2abcc850-9935-4f8a-ba84-123456789100  UnionShare（service）
 *   ├─ ...9101  props=WRITE(0x08)  手机写 Client Info JSON（含 pinCodeOrAuthentication）
 *   └─ ...9102  props=NOTIFY(0x10) 车机通知 Server Connection Info，带 CCCD 0x2902
 * ```
 *
 * 小米 14:58 verbose 栈日志显示：LE 连上后先读 0x2A01 Appearance、0x2A00 Device Name，
 * 再 `pending service discovery, read db hash first`（0x2B2A）；缺这几项会 5s RNR 超时、
 * 10s App 主动断开且始终不发 0x2800。
 *
 * 传输能力：ATT MTU 上限由控制器 LE ACL 缓冲决定（[maxMtu]，27B 缓冲时为 23；
 * 启用 LE DLE 后可到 247）。手机端 ICCOA 的 Client Info JSON 约 180B，MTU 23 下
 * 实测手机两次 Prepare Write 后都发 Execute Write(flag=0 取消) 并断开，因此必须抬高 MTU。
 *
 * 线程：[onAcl] 在 USB 读线程上回调，回应只走 ACL 写（不等回执、不碰命令等待），
 * 可在读线程就地回。所有状态都在 [lock] 里。
 */
private const val ATT_CHANNEL = 0x0004
private const val ATT_MTU_MIN = 23

private const val SERVICE_TYPE = 0x2800
private const val CHAR_DECL_TYPE = 0x2803
private const val CCCD_TYPE = 0x2902

private const val CHAR_PROP_READ = 0x02
private const val CHAR_PROP_WRITE = 0x08
private const val CHAR_PROP_NOTIFY = 0x10
private const val CHAR_PROP_INDICATE = 0x20

private const val OP_ERROR = 0x01
private const val OP_MTU_REQ = 0x02
private const val OP_MTU_RSP = 0x03
private const val OP_FIND_INFO_REQ = 0x04
private const val OP_FIND_INFO_RSP = 0x05
private const val OP_READ_BY_TYPE_REQ = 0x08
private const val OP_READ_BY_TYPE_RSP = 0x09
private const val OP_READ_REQ = 0x0A
private const val OP_READ_RSP = 0x0B
private const val OP_READ_BLOB_REQ = 0x0C
private const val OP_READ_BLOB_RSP = 0x0D
private const val OP_READ_BY_GROUP_REQ = 0x10
private const val OP_READ_BY_GROUP_RSP = 0x11
private const val OP_WRITE_REQ = 0x12
private const val OP_WRITE_RSP = 0x13
private const val OP_PREPARE_WRITE_REQ = 0x16
private const val OP_PREPARE_WRITE_RSP = 0x17
private const val OP_EXECUTE_WRITE_REQ = 0x18
private const val OP_EXECUTE_WRITE_RSP = 0x19
private const val OP_WRITE_CMD = 0x52

private const val ERR_INVALID_HANDLE = 0x01
private const val ERR_READ_NOT_PERMITTED = 0x02
private const val ERR_WRITE_NOT_PERMITTED = 0x03
private const val ERR_INVALID_OFFSET = 0x07
private const val ERR_ATTRIBUTE_NOT_FOUND = 0x0A
private const val ERR_UNSUPPORTED_GROUP_TYPE = 0x10

private const val GAP_SERVICE_UUID = 0x1800
private const val GATT_SERVICE_UUID = 0x1801
private const val DEVICE_NAME_UUID = 0x2A00
private const val APPEARANCE_UUID = 0x2A01
private const val SERVICE_CHANGED_UUID = 0x2A05
private const val DATABASE_HASH_UUID = 0x2B2A

/** 外观值：0x0040 = Computer/车机类（2B 小端），与 Android 系统栈 GAP 特征同形。 */
private val APPEARANCE_VALUE = uuid16Bytes(0x0040)

/** 固定 16B Database Hash：Android 12+ 服务发现前会先读 0x2B2A 校验缓存，必须是合法 16 字节。 */
private val DATABASE_HASH_VALUE = "QPlayICCOA-DB001".toByteArray(Charsets.UTF_8)

private val UNION_SERVICE_UUID = UUID.fromString("2abcc850-9935-4f8a-ba84-123456789100")
private val CLIENT_INFO_UUID = UUID.fromString("2abcc850-9935-4f8a-ba84-123456789101")
private val SERVER_INFO_UUID = UUID.fromString("2abcc850-9935-4f8a-ba84-123456789102")

private fun u16(data: ByteArray, offset: Int): Int =
    (data[offset].toInt() and 0xFF) or ((data[offset + 1].toInt() and 0xFF) shl 8)

private fun hex(data: ByteArray): String = data.joinToString(" ") { "%02X".format(it) }

/** UUID 在 ATT 空中的字节序：128 位整体小端；16 位Bluetooth Base UUID 压缩为 2 字节小端。 */
private fun uuidBytes(uuid: UUID): ByteArray {
    val short = (uuid.mostSignificantBits ushr 32).toInt() and 0xFFFF
    // 蓝牙 Base UUID 的 leastSignificantBits = 0x800000805F9B34FB（有符号 Long = -9223371485494954757）
    if (uuid.mostSignificantBits == (short.toLong() shl 32) &&
        uuid.leastSignificantBits == -9223371485494954757L
    ) {
        return byteArrayOf((short and 0xFF).toByte(), ((short ushr 8) and 0xFF).toByte())
    }
    val out = ByteArray(16)
    var v = uuid.leastSignificantBits
    for (i in 0..7) {
        out[i] = v.toByte()
        v = v ushr 8
    }
    v = uuid.mostSignificantBits
    for (i in 8..15) {
        out[i] = v.toByte()
        v = v ushr 8
    }
    return out
}

private fun uuid16Bytes(v: Int): ByteArray =
    byteArrayOf((v and 0xFF).toByte(), ((v ushr 8) and 0xFF).toByte())

internal fun uuidName(bytes: ByteArray): String = when (bytes.size) {
    2 -> "0x%04X".format(u16(bytes, 0))
    16 -> {
        val le = ByteArray(16)
        for (i in 0..7) {
            le[i] = bytes[15 - i]
            le[8 + i] = bytes[7 - i]
        }
        val msb = (0 until 8).fold(0L) { acc, i -> (acc shl 8) or (le[i].toLong() and 0xFF) }
        val lsb = (8 until 16).fold(0L) { acc, i -> (acc shl 8) or (le[i].toLong() and 0xFF) }
        UUID(msb, lsb).toString()
    }
    else -> hex(bytes)
}

private class ByteWriter(size: Int) {
    private val out = ByteArray(size)
    private var pos = 0

    fun u8(v: Int): ByteWriter {
        out[pos++] = v.toByte()
        return this
    }

    fun u16(v: Int): ByteWriter {
        out[pos++] = (v and 0xFF).toByte()
        out[pos++] = ((v ushr 8) and 0xFF).toByte()
        return this
    }

    fun bytes(data: ByteArray): ByteWriter {
        data.copyInto(out, pos)
        pos += data.size
        return this
    }

    fun toByteArray(): ByteArray = out.copyOf(pos)
}

class AttGattServer(
    /** GAP 设备名特征里的值（dongle 本机名）。 */
    deviceName: String,
    private val log: (String) -> Unit,
    /** 收到手机写入的 Client Info JSON 时回调（可为空）。 */
    var onClientInfo: ((String) -> Unit)? = null,
    /** 控制器允许的 ATT MTU 上限（LE ACL 缓冲 - 4B L2CAP 头）。 */
    private val maxMtu: Int = ATT_MTU_MIN,
    /** DLE 协商是异步的：每次 MTU 请求时实时读取当前链路能力，避免错过 Data Length Change 时序。 */
    private val maxMtuProvider: (() -> Int)? = null,
) {
    /** 回 ATT PDU：调用方负责包 L2CAP 头（固定通道 4）再写 ACL。 */
    var sender: ((handle: Int, attPdu: ByteArray) -> Unit)? = null

    private fun currentMaxMtu(): Int =
        (maxMtuProvider?.invoke() ?: maxMtu).coerceAtLeast(ATT_MTU_MIN)

    private val lock = Object()

    private class Client(val handle: Int, val address: String) {
        var mtu: Int = ATT_MTU_MIN
        /** 手机是否已订阅 Server Connection Info 的通知（CCCD 0x2902 = 0x0001）。 */
        var cccdSubscribed: Boolean = false
        /** Prepare Write 缓存：handle → 按 offset 写入的字节。 */
        val prepared = HashMap<Int, HashMap<Int, Byte>>()
    }

    private val clients = HashMap<Int, Client>()

    // ── 属性表

    internal enum class Kind { SERVICE, CHAR_DECL, VALUE, CCCD }

    internal class Attr(
        val handle: Int,
        val kind: Kind,
        /** 属性自己的类型 UUID（空中字节序：2 或 16 字节）。 */
        val type: ByteArray,
        val serviceUuid: ByteArray? = null,
        val charUuid: ByteArray? = null,
        val props: Int = 0,
        val valueHandle: Int = 0,
        var nameBytes: ByteArray? = null,
        val readable: Boolean = false,
        val writable: Boolean = false,
        /** CCCD 所属特征 UUID（空中字节序）。 */
        val ownerCharUuid: ByteArray? = null,
    )

    internal val attrs: List<Attr>

    init {
        val table = ArrayList<Attr>()
        var h = 1
        fun attr(
            kind: Kind,
            type: ByteArray,
            serviceUuid: ByteArray? = null,
            charUuid: ByteArray? = null,
            props: Int = 0,
            valueHandle: Int = 0,
            nameBytes: ByteArray? = null,
            readable: Boolean = false,
            writable: Boolean = false,
            ownerCharUuid: ByteArray? = null,
        ): Attr {
            val a = Attr(h, kind, type, serviceUuid, charUuid, props, valueHandle, nameBytes,
                readable, writable, ownerCharUuid)
            h += 1
            table += a
            return a
        }

        val gap = uuid16Bytes(GAP_SERVICE_UUID)
        val deviceNameUuid = uuid16Bytes(DEVICE_NAME_UUID)
        val appearanceUuid = uuid16Bytes(APPEARANCE_UUID)
        val gatt = uuid16Bytes(GATT_SERVICE_UUID)
        val databaseHashUuid = uuid16Bytes(DATABASE_HASH_UUID)
        val serviceChangedUuid = uuid16Bytes(SERVICE_CHANGED_UUID)
        val unionService = uuidBytes(UNION_SERVICE_UUID)
        val clientInfo = uuidBytes(CLIENT_INFO_UUID)
        val serverInfo = uuidBytes(SERVER_INFO_UUID)
        val cccd = uuid16Bytes(CCCD_TYPE)
        val declType = uuid16Bytes(CHAR_DECL_TYPE)
        val serviceType = uuid16Bytes(SERVICE_TYPE)

        // 与 Android openGattServer() 自动挂载的 GAP / GATT 基础特征保持一致：
        // 小米栈连上后会先读 0x2A01 Appearance、0x2A00 Device Name、0x2B2A Database Hash。
        attr(Kind.SERVICE, serviceType, serviceUuid = gap)
        attr(Kind.CHAR_DECL, declType, charUuid = deviceNameUuid, props = CHAR_PROP_READ, valueHandle = h + 1)
        attr(Kind.VALUE, deviceNameUuid, nameBytes = deviceName.toByteArray(Charsets.UTF_8), readable = true)
        attr(Kind.CHAR_DECL, declType, charUuid = appearanceUuid, props = CHAR_PROP_READ, valueHandle = h + 1)
        attr(Kind.VALUE, appearanceUuid, nameBytes = APPEARANCE_VALUE, readable = true)
        attr(Kind.SERVICE, serviceType, serviceUuid = gatt)
        attr(Kind.CHAR_DECL, declType, charUuid = databaseHashUuid, props = CHAR_PROP_READ, valueHandle = h + 1)
        attr(Kind.VALUE, databaseHashUuid, nameBytes = DATABASE_HASH_VALUE, readable = true)
        attr(Kind.CHAR_DECL, declType, charUuid = serviceChangedUuid, props = CHAR_PROP_INDICATE, valueHandle = h + 1)
        attr(Kind.VALUE, serviceChangedUuid)
        attr(Kind.CCCD, cccd, readable = true, writable = true, ownerCharUuid = serviceChangedUuid)

        // ICCOA UnionShare：手机发现 ...9100 后向 ...9101 写 Client Info（含验证码）。
        attr(Kind.SERVICE, serviceType, serviceUuid = unionService)
        attr(Kind.CHAR_DECL, declType, charUuid = clientInfo, props = CHAR_PROP_WRITE, valueHandle = h + 1)
        attr(Kind.VALUE, clientInfo, writable = true)
        attr(Kind.CHAR_DECL, declType, charUuid = serverInfo, props = CHAR_PROP_NOTIFY, valueHandle = h + 1)
        attr(Kind.VALUE, serverInfo, readable = true)
        attr(Kind.CCCD, cccd, readable = true, writable = true, ownerCharUuid = serverInfo)

        attrs = table
    }

    private fun byHandle(handle: Int): Attr? = attrs.firstOrNull { it.handle == handle }

    /** 把一组 (handle, value) 按 MTU 上限拼成 Read By Type / Find Info 响应；同组条目长度必须一致。 */
    private fun packItems(op: Int, itemLen: Int, items: List<ByteArray>, maxLen: Int): ByteArray {
        val perPacket = (maxLen - 2) / itemLen
        val count = minOf(items.size, perPacket.coerceAtLeast(1))
        val out = ByteWriter(2 + count * itemLen).u8(op).u8(itemLen)
        for (i in 0 until count) out.bytes(items[i])
        return out.toByteArray()
    }

    // ── 入口

    fun onConnected(handle: Int, peerAddress: String) {
        synchronized(lock) {
            clients[handle] = Client(handle, peerAddress)
        }
        log("ATT：对端 $peerAddress 连上（句柄 $handle），ICCOA GATT 服务端就绪")
    }

    fun onDisconnected(handle: Int, peerAddress: String) {
        synchronized(lock) {
            clients.remove(handle)
        }
        log("ATT：对端 $peerAddress 断开（句柄 $handle）")
    }

    /**
     * 把 ICCOA SDK 生成的 Server Connection Info 以 ATT Notification 发给已订阅 CCCD 的手机。
     * 协商 MTU 23 → 单包最多 20 字节 payload（1B opcode + 2B handle + 20B value = 23B），
     * 长 JSON 按序分包发送；Notification 不需要对端回执。
     */
    fun notifyServerInfo(value: ByteArray): Boolean {
        val target = synchronized(lock) {
            // 内置成功轮实测：小米 ICCOA 客户端只调 setCharacteristicNotification()
            // （本地注册），并不写 CCCD 0x2902；Android 系统 GATT Server 的
            // notifyCharacteristicChanged() 也不校验 CCCD 就直接下发。因此外置 ATT
            // 优先选已订阅的客户端，否则回退到当前唯一连接的 LE 客户端，
            // 否则 Server Info 永远发不出去、P2P 停在 phase=30。
            clients.values.firstOrNull { it.cccdSubscribed } ?: clients.values.firstOrNull()
        }
        if (target == null) {
            log("ATT：没有已连接的 LE 手机，跳过 Server Info 下发（${value.size}B）")
            return false
        }
        if (!target.cccdSubscribed) {
            log("ATT：对端 ${target.address} 未显式写 CCCD，按内置 Android GATT Server 行为直接下发通知")
        }
        val handle = attrs.firstOrNull {
            it.kind == Kind.VALUE && it.type.contentEquals(uuidBytes(SERVER_INFO_UUID))
        }?.handle
        if (handle == null) {
            log("ATT：属性表里找不到 Server Info 特征句柄")
            return false
        }
        val chunkSize = (target.mtu - 3).coerceAtLeast(1)
        var packets = 0
        for (offset in value.indices step chunkSize) {
            val chunk = value.copyOfRange(offset, minOf(offset + chunkSize, value.size))
            val pdu = ByteWriter(3 + chunk.size).u8(0x1B).u16(handle).bytes(chunk).toByteArray()
            send(target.handle, pdu)
            packets++
        }
        log("ATT：已向 ${target.address} 发 Server Connection Info（${value.size}B，分 $packets 包通知）")
        return true
    }

    /** LE ACL 到了：payload = L2CAP 头（4 字节）+ ATT PDU，固定通道 4。 */
    fun onAcl(handle: Int, payload: ByteArray) {
        if (payload.size < 5) return
        val cid = (payload[2].toInt() and 0xFF) or ((payload[3].toInt() and 0xFF) shl 8)
        if (cid != ATT_CHANNEL) return
        // 即使 LE Connection Complete 事件没登记成功也不要丢 ATT 请求（RTL8761B 不上报 0x3E LE Meta）。
        val client = synchronized(lock) {
            clients.getOrPut(handle) { Client(handle, "LE-ATT") }
        }
        val pdu = payload.copyOfRange(4, payload.size)
        val response = synchronized(lock) { respond(client, pdu) } ?: return
        send(handle, response)
    }

    private fun send(handle: Int, attPdu: ByteArray) {
        sender?.invoke(handle, attPdu)
    }

    // ── ATT 状态机（在 lock 里调用）

    private fun respond(client: Client, pdu: ByteArray): ByteArray? {
        if (pdu.isEmpty()) return null
        val op = pdu[0].toInt() and 0xFF
        return when (op) {
            OP_MTU_REQ -> {
                val asked = if (pdu.size >= 3) u16(pdu, 1) else ATT_MTU_MIN
                // 回给对端的值同时约束本端所有 ATT 响应，必须严格不超过它，
                // 也不超过控制器 LE ACL 缓冲能力，否则手机 BLE 栈会按「超出协商 MTU」丢弃响应。
                val limit = currentMaxMtu()
                val granted = asked.coerceIn(ATT_MTU_MIN, limit)
                client.mtu = granted
                log("ATT：对端 ${client.address} 要 MTU $asked，回 $granted（LE ACL 缓冲 ${limit + 4}B）")
                ByteWriter(3).u8(OP_MTU_RSP).u16(granted).toByteArray()
            }

            OP_FIND_INFO_REQ -> findInformation(client, pdu)
            OP_READ_BY_GROUP_REQ -> readByGroupType(client, pdu)
            OP_READ_BY_TYPE_REQ -> readByType(client, pdu)
            OP_READ_REQ -> read(client, pdu)
            OP_READ_BLOB_REQ -> readBlob(client, pdu)
            OP_WRITE_REQ -> write(client, pdu, expectReply = true)
            OP_WRITE_CMD -> {
                write(client, pdu, expectReply = false)
                null
            }

            OP_PREPARE_WRITE_REQ -> prepareWrite(client, pdu)
            OP_EXECUTE_WRITE_REQ -> executeWrite(client, pdu)
            else -> {
                log("ATT：对端 ${client.address} 发来不认识的 opcode 0x${op.toString(16)}，忽略")
                null
            }
        }
    }

    private fun findInformation(client: Client, pdu: ByteArray): ByteArray {
        if (pdu.size < 5) return error(OP_FIND_INFO_REQ, 0, ERR_INVALID_HANDLE)
        val start = u16(pdu, 1)
        val end = u16(pdu, 3)
        val found = attrs.filter { it.handle in start..end }
        if (found.isEmpty()) return error(OP_FIND_INFO_REQ, end, ERR_ATTRIBUTE_NOT_FOUND)
        // 16 位 / 128 位 UUID 的条目长度不同，分组分别回（ATT 规定同一响应条目必须等长）。
        val groups = found.groupBy { it.type.size }.toSortedMap()
        val (_, first) = groups.entries.first()
        val itemLen = 2 + first.first().type.size
        val items = first.map { a ->
            ByteWriter(itemLen).u16(a.handle).bytes(a.type).toByteArray()
        }
        return packItems(OP_FIND_INFO_RSP, itemLen, items, client.mtu)
    }

    private fun readByGroupType(client: Client, pdu: ByteArray): ByteArray {
        if (pdu.size < 7) return error(OP_READ_BY_GROUP_REQ, 0, ERR_INVALID_HANDLE)
        val start = u16(pdu, 1)
        val end = u16(pdu, 3)
        val type = pdu.copyOfRange(5, pdu.size)
        if (!type.contentEquals(uuid16Bytes(SERVICE_TYPE))) {
            return error(OP_READ_BY_GROUP_REQ, end, ERR_UNSUPPORTED_GROUP_TYPE)
        }
        // 7 字节 = 按范围发现全部服务；23 字节 = 按 128 位服务 UUID 过滤请求。
        val filter = if (pdu.size >= 23) pdu.copyOfRange(7, 23) else null
        var services = attrs.filter { it.kind == Kind.SERVICE && it.handle in start..end }
        if (filter != null) services = services.filter { it.serviceUuid?.contentEquals(filter) == true }
        if (services.isEmpty()) return error(OP_READ_BY_GROUP_REQ, end, ERR_ATTRIBUTE_NOT_FOUND)
        val groups = services.groupBy { it.serviceUuid!!.size }.toSortedMap()
        val first = groups.entries.first().value
        // ATT Read By Group Type Response 每项必须是：
        // Attribute Handle(2) + End Group Handle(2) + Attribute Value(UUID 2 或 16)。
        // 漏掉 End Group Handle 会让手机把 UUID 误当结束句柄，跳过 128-bit UnionShare 服务。
        val itemLen = 4 + first.first().serviceUuid!!.size
        val items = first.map { s ->
            val nextService = attrs.firstOrNull { it.handle > s.handle && it.kind == Kind.SERVICE }
            val endGroupHandle = (nextService?.handle ?: (attrs.last().handle + 1)) - 1
            ByteWriter(itemLen).u16(s.handle).u16(endGroupHandle).bytes(s.serviceUuid!!).toByteArray()
        }
        return packItems(OP_READ_BY_GROUP_RSP, itemLen, items, client.mtu)
    }

    private fun readByType(client: Client, pdu: ByteArray): ByteArray {
        if (pdu.size < 7) return error(OP_READ_BY_TYPE_REQ, 0, ERR_INVALID_HANDLE)
        val start = u16(pdu, 1)
        val end = u16(pdu, 3)
        // 23 字节 = opcode(1)+start(2)+end(2)+type(2)+128 位 UUID(16) 的按 UUID 过滤请求。
        val type = if (pdu.size >= 23) pdu.copyOfRange(7, 23) else pdu.copyOfRange(5, pdu.size)
        val inRange = attrs.filter { it.handle in start..end }

        if (type.contentEquals(uuid16Bytes(CHAR_DECL_TYPE))) {
            val decls = inRange.filter { it.kind == Kind.CHAR_DECL }
            if (decls.isEmpty()) return error(OP_READ_BY_TYPE_REQ, 0xFFFF, ERR_ATTRIBUTE_NOT_FOUND)
            val groups = decls.groupBy { it.charUuid!!.size }.toSortedMap()
            val first = groups.entries.first().value
            val itemLen = 2 + 1 + 2 + first.first().charUuid!!.size
            val items = first.map { d ->
                ByteWriter(itemLen).u16(d.handle).u8(d.props).u16(d.valueHandle).bytes(d.charUuid!!).toByteArray()
            }
            return packItems(OP_READ_BY_TYPE_RSP, itemLen, items, client.mtu)
        }

        val matches = inRange.filter { it.type.contentEquals(type) && (it.kind == Kind.VALUE || it.kind == Kind.CCCD) }
        val values = ArrayList<Pair<Attr, ByteArray>>()
        for (a in matches) {
            val value = readValue(client, a) ?: continue
            values += a to value
        }
        // 与 10:42 唯一跑通完整服务发现的版本保持一致：找不到属性时回 0xFFFF。
        if (values.isEmpty()) return error(OP_READ_BY_TYPE_REQ, 0xFFFF, ERR_ATTRIBUTE_NOT_FOUND)
        val groups = values.groupBy { 2 + it.second.size }.toSortedMap()
        val (itemLen, first) = groups.entries.first()
        if (itemLen > client.mtu) return error(OP_READ_BY_TYPE_REQ, 0xFFFF, ERR_ATTRIBUTE_NOT_FOUND)
        val items = first.map { (a, value) ->
            ByteWriter(itemLen).u16(a.handle).bytes(value).toByteArray()
        }
        return packItems(OP_READ_BY_TYPE_RSP, itemLen, items, client.mtu)
    }

    /** 读单个属性值；不可读返回 null（调用方转成错误响应）。 */
    private fun readValue(client: Client, a: Attr): ByteArray? {
        if (a.nameBytes != null) return a.nameBytes
        if (!a.readable) return null
        return when (a.kind) {
            Kind.CCCD -> client.prepared[a.handle]?.let { map ->
                val v = ByteArray(2)
                map[0]?.let { v[0] = it }
                map[1]?.let { v[1] = it }
                v
            } ?: byteArrayOf(0x00, 0x00)
            Kind.VALUE -> ByteArray(0) // Server Connection Info：手机一般只订阅不读
            Kind.CHAR_DECL -> ByteWriter(5).u8(a.props).u16(a.valueHandle).bytes(a.charUuid!!).toByteArray()
            Kind.SERVICE -> a.serviceUuid
        }
    }

    private fun read(client: Client, pdu: ByteArray): ByteArray {
        if (pdu.size < 3) return error(OP_READ_REQ, 0, ERR_INVALID_HANDLE)
        val handle = u16(pdu, 1)
        val attr = byHandle(handle) ?: return error(OP_READ_REQ, handle, ERR_INVALID_HANDLE)
        val value = when (attr.kind) {
            Kind.VALUE, Kind.CCCD -> readValue(client, attr) ?: return error(OP_READ_REQ, handle, ERR_READ_NOT_PERMITTED)
            Kind.CHAR_DECL -> ByteWriter(5).u8(attr.props).u16(attr.valueHandle).bytes(attr.charUuid!!).toByteArray()
            Kind.SERVICE -> attr.serviceUuid ?: ByteArray(0)
        }
        return ByteWriter(1 + value.size).u8(OP_READ_RSP).bytes(value).toByteArray()
    }

    private fun readBlob(client: Client, pdu: ByteArray): ByteArray {
        if (pdu.size < 5) return error(OP_READ_BLOB_REQ, 0, ERR_INVALID_HANDLE)
        val handle = u16(pdu, 1)
        val offset = u16(pdu, 3)
        val attr = byHandle(handle) ?: return error(OP_READ_BLOB_REQ, handle, ERR_INVALID_HANDLE)
        val full = readValue(client, attr) ?: return error(OP_READ_BLOB_REQ, handle, ERR_READ_NOT_PERMITTED)
        if (offset >= full.size) return error(OP_READ_BLOB_REQ, handle, ERR_INVALID_OFFSET)
        return ByteWriter(1 + (full.size - offset)).u8(OP_READ_BLOB_RSP)
            .bytes(full.copyOfRange(offset, full.size)).toByteArray()
    }

    private fun write(client: Client, pdu: ByteArray, expectReply: Boolean): ByteArray? {
        if (pdu.size < 3) return if (expectReply) error(OP_WRITE_REQ, 0, ERR_INVALID_HANDLE) else null
        val handle = u16(pdu, 1)
        val value = pdu.copyOfRange(3, pdu.size)
        val attr = byHandle(handle) ?: return if (expectReply) error(OP_WRITE_REQ, handle, ERR_INVALID_HANDLE) else null
        if (!attr.writable) {
            return if (expectReply) error(OP_WRITE_REQ, handle, ERR_WRITE_NOT_PERMITTED) else null
        }
        commitValue(client, attr, value)
        return if (expectReply) ByteWriter(1).u8(OP_WRITE_RSP).toByteArray() else null
    }

    private fun prepareWrite(client: Client, pdu: ByteArray): ByteArray {
        if (pdu.size < 5) return error(OP_PREPARE_WRITE_REQ, 0, ERR_INVALID_HANDLE)
        val handle = u16(pdu, 1)
        val offset = u16(pdu, 3)
        val value = pdu.copyOfRange(5, pdu.size)
        val attr = byHandle(handle) ?: return error(OP_PREPARE_WRITE_REQ, handle, ERR_INVALID_HANDLE)
        if (!attr.writable) return error(OP_PREPARE_WRITE_REQ, handle, ERR_WRITE_NOT_PERMITTED)
        val map = client.prepared.getOrPut(handle) { HashMap() }
        for (i in value.indices) map[offset + i] = value[i]
        // ATT 规范 Vol 3 Part F 3.4.6.1：Prepare Write Response 必须回显 handle + offset + 本次写入的 value。
        // Android gatt_check_write_long_terminate() 会用回显值逐字节比对 p_clcb->counter 与待写缓冲，
        // 只回 5 字节会让 value.len=0 != counter，触发 GATT_ERROR(133) 并发送 Execute Write Cancel。
        return ByteWriter(5 + value.size)
            .u8(OP_PREPARE_WRITE_RSP).u16(handle).u16(offset).bytes(value).toByteArray()
    }

    private fun executeWrite(client: Client, pdu: ByteArray): ByteArray {
        if (pdu.size < 2) return error(OP_EXECUTE_WRITE_REQ, 0, ERR_INVALID_HANDLE)
        val execute = (pdu[1].toInt() and 0xFF) == 0x01
        if (execute) {
            for ((handle, map) in client.prepared) {
                val attr = byHandle(handle) ?: continue
                val maxOffset = map.keys.maxOrNull() ?: -1
                if (maxOffset < 0) continue
                val value = ByteArray(maxOffset + 1)
                for ((off, b) in map) value[off] = b
                commitValue(client, attr, value)
            }
        }
        client.prepared.clear()
        return ByteWriter(1).u8(OP_EXECUTE_WRITE_RSP).toByteArray()
    }

    private fun commitValue(client: Client, attr: Attr, value: ByteArray) {
        if (attr.kind == Kind.CCCD) {
            // 只有 Server Info 的 CCCD 才代表 ICCOA 通知订阅；Service Changed 的 CCCD 不能误置位。
            val isServerInfoCccd = attr.ownerCharUuid?.contentEquals(uuidBytes(SERVER_INFO_UUID)) == true
            val notifyOn = value.size >= 2 && (u16(value, 0) and 0x0001) != 0
            if (isServerInfoCccd) client.cccdSubscribed = notifyOn
            log("ATT：对端 ${client.address} 设 ${uuidName(attr.ownerCharUuid ?: attr.type)} 通知开关 ${hex(value)}" +
                (if (isServerInfoCccd) "（${if (notifyOn) "已订阅" else "已取消"}）" else "（非 ICCOA 通道，忽略）"))
            return
        }
        val text = String(value, Charsets.UTF_8)
        val pin = Regex("\"pinCodeOrAuthentication\"\\s*:\\s*\"?([0-9A-Za-z]+)\"?").find(text)?.groupValues?.get(1)
        val name = Regex("\"name\"\\s*:\\s*\"([^\"]+)\"").find(text)?.groupValues?.get(1)
        log("ATT：对端 ${client.address} 写 ${uuidName(attr.type)}（${value.size}B）" +
            (if (pin != null) "，验证码/认证码=$pin" else "") + (if (name != null) "，设备=$name" else ""))
        if (attr.type.contentEquals(uuidBytes(CLIENT_INFO_UUID))) {
            onClientInfo?.invoke(text)
        }
    }

    private fun error(requestOpcode: Int, handle: Int, code: Int): ByteArray =
        ByteWriter(5).u8(OP_ERROR).u8(requestOpcode).u16(handle).u8(code).toByteArray()
}
