package com.qplay.usbbt

import java.nio.charset.StandardCharsets

/**
 * ICCOA BLE 广播帧编码器（空口原始 AD structure）。
 *
 * 与 `FallbackBleAdvertiser.buildAdvData()` / `buildScanResponse()` 逐字节对齐，
 * 目的是让外置 USB dongle（如 RTL8761B(U)）发出的广播与系统 `BluetoothLeAdvertiser` 发出的完全一致：
 * 手机 CarWith 靠 0xFCFB 服务 UUID + 0x0001 服务数据发现车机，0x0002 携带车机名。
 *
 * 系统栈会自动补 Flags（0x01/0x06），这里显式拼进去，保持 31 字节传统广播上限内。
 *
 * 主广播布局（29 字节）：
 * ```
 * [02] [01] [06]                 Flags：LE General Discoverable + BR/EDR not supported
 * [03] [03] [FB] [FC]            16-bit Service UUID 0xFCFB（小端）
 * [13] [16] [01] [00] [16B]      Service Data 0x0001：
 *                                 [0..1]  协议版本 "1.5" → 0x01 0x05
 *                                 [2]     serial（SDK 配对会话号）
 *                                 [3..8]  carId（6 字节）
 *                                 [9..12] modelId（4 字节）
 *                                 [13..14] vendorData（2 字节）
 *                                 [15]    RSSI 阈值（默认 -60 → 0xC4）
 * ```
 * 主广播合计 27 字节；扫描响应合计 20 字节：`[13] [16] [02] [00] [16B carName]`。
 */
object UsbBtAdvEncoder {

    private const val SERVICE_UUID16 = 0xFCFB
    private const val CAR_INFO_1_UUID16 = 0x0001
    private const val CAR_INFO_2_UUID16 = 0x0002
    private const val CAR_ID_LENGTH = 6
    private const val CAR_NAME_LENGTH = 16
    private const val DEFAULT_VENDOR_DATA = "0000"
    private const val DEFAULT_RSSI_THRESHOLD = -60

    /** 主广播最大 31 字节；扫描响应同样 31 字节。 */
    const val MAX_LEGACY_ADV_BYTES = 31

    /**
     * 生成主广播空口字节。
     * @param serial 必须与 SDK 写入 `serial_num_prefs` 的序列号一致，否则手机当成两个配对会话。
     */
    @JvmStatic
    fun buildAdvData(
        serial: Int,
        carId: ByteArray,
        modelIdHex: String,
        vendorDataHex: String = DEFAULT_VENDOR_DATA,
        rssiThreshold: Int = DEFAULT_RSSI_THRESHOLD,
    ): ByteArray {
        val payload = ByteArray(16)
        payload[0] = 0x01 // "1.5" major
        payload[1] = 0x05 // "1.5" minor
        payload[2] = (serial and 0xFF).toByte()
        val idLen = minOf(CAR_ID_LENGTH, carId.size)
        carId.copyInto(payload, destinationOffset = 3, startIndex = 0, endIndex = idLen)
        val model = hexToBytes(modelIdHex)
        require(model.size == 4) { "modelId must be 4 bytes hex, got '$modelIdHex'" }
        val vendor = hexToBytes(vendorDataHex)
        require(vendor.size == 2) { "vendorData must be 2 bytes hex, got '$vendorDataHex'" }
        model.copyInto(payload, 9)
        vendor.copyInto(payload, 13)
        payload[15] = rssiThreshold.toByte()

        val out = ByteArrayOutputStreamCompat(31)
        out.writeAd(0x01, byteArrayOf(0x06))
        out.writeAd(0x03, byteArrayOf((SERVICE_UUID16 and 0xFF).toByte(), ((SERVICE_UUID16 ushr 8) and 0xFF).toByte()))
        out.writeAd(0x16, byteArrayOf(
            (CAR_INFO_1_UUID16 and 0xFF).toByte(),
            ((CAR_INFO_1_UUID16 ushr 8) and 0xFF).toByte(),
        ) + payload) // AD 长度字段 = 1 + 2 + 16 = 19 (0x13)
        return out.toByteArray()
    }

    /** 生成扫描响应空口字节：Service Data 0x0002 携带 16 字节车机名。 */
    @JvmStatic
    fun buildScanResponse(carName: String?): ByteArray {
        val out = ByteArrayOutputStreamCompat(31)
        out.writeAd(0x16, byteArrayOf(
            (CAR_INFO_2_UUID16 and 0xFF).toByte(),
            ((CAR_INFO_2_UUID16 ushr 8) and 0xFF).toByte(),
        ) + encodeCarName(carName))
        return out.toByteArray()
    }

    /** 与 SDK `encodeCarName` 一致：超 16 字节逐字截断并追加省略号，补零到 16 字节。 */
    @JvmStatic
    fun encodeCarName(name: String?): ByteArray {
        var text = name ?: ""
        var ret = text.toByteArray(StandardCharsets.UTF_8)
        while (ret.size > CAR_NAME_LENGTH && text.isNotEmpty()) {
            text = text.substring(0, text.length - 1)
            ret = (text + "…").toByteArray(StandardCharsets.UTF_8)
        }
        val out = ByteArray(CAR_NAME_LENGTH)
        ret.copyInto(out, 0, 0, minOf(ret.size, CAR_NAME_LENGTH))
        return out
    }

    @JvmStatic
    fun hexToBytes(hex: String): ByteArray {
        val clean = hex.replace("[^0-9a-fA-F]".toRegex(), "")
        require(clean.length % 2 == 0) { "invalid hex: '$hex'" }
        val out = ByteArray(clean.length / 2)
        for (i in out.indices) {
            out[i] = ((clean[2 * i].hexVal() shl 4) or clean[2 * i + 1].hexVal()).toByte()
        }
        return out
    }

    private fun Char.hexVal(): Int = when (this) {
        in '0'..'9' -> this - '0'
        in 'a'..'f' -> this - 'a' + 10
        in 'A'..'F' -> this - 'A' + 10
        else -> throw IllegalArgumentException("invalid hex char '$this'")
    }

    /** 极简字节缓冲，避免为 31 字节再引入 java.io.ByteArrayOutputStream 的扩容开销。 */
    private class ByteArrayOutputStreamCompat(initial: Int) {
        private val buf = ByteArray(initial)
        private var len = 0

        fun writeAd(type: Int, value: ByteArray) {
            val total = 1 + value.size
            require(total <= 0xFF) { "AD structure too long: $total" }
            require(len + total + 1 <= buf.size) { "advertising data exceeds ${buf.size} bytes" }
            buf[len++] = total.toByte()
            buf[len++] = type.toByte()
            value.copyInto(buf, len)
            len += value.size
        }

        fun toByteArray(): ByteArray = buf.copyOf(len)
    }
}
