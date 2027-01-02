package com.qplay.usbbt

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** 钉住外置 CSR8510 广播帧与 SDK BleAdvertisementBuilder 的逐字节一致性。 */
class UsbBtAdvEncoderTest {

    private val carId = byteArrayOf(0x11, 0x22, 0x33, 0x44, 0x55, 0x66)

    private fun ByteArray.ints(): List<Int> = map { it.toInt() and 0xFF }

    @Test
    fun `adv data matches SDK 0xFCFB and 0x0001 layout`() {
        val adv = UsbBtAdvEncoder.buildAdvData(
            serial = 0xAB,
            carId = carId,
            modelIdHex = "01020304",
            vendorDataHex = "0000",
            rssiThreshold = -60,
        )
        // [02 01 06] + [03 03 FB FC] + [13 16 01 00 + 16B] = 27B
        assertEquals(27, adv.size)
        assertTrue(adv.size <= UsbBtAdvEncoder.MAX_LEGACY_ADV_BYTES)
        assertEquals(listOf(0x02, 0x01, 0x06), adv.copyOfRange(0, 3).ints())
        assertEquals(listOf(0x03, 0x03, 0xFB, 0xFC), adv.copyOfRange(3, 7).ints())
        // Service Data 0x0001：长度 0x13=19（1 type + 2 uuid + 16 payload）、类型 0x16、UUID 小端 01 00
        assertEquals(listOf(0x13, 0x16, 0x01, 0x00), adv.copyOfRange(7, 11).ints())
        val payload = adv.copyOfRange(11, 27)
        assertEquals(16, payload.size)
        assertEquals(
            listOf(0x01, 0x05, 0xAB, 0x11, 0x22, 0x33, 0x44, 0x55, 0x66,
                0x01, 0x02, 0x03, 0x04, 0x00, 0x00, 0xC4),
            payload.ints(),
        )
    }

    @Test
    fun `scan response carries 16-byte car name under 0x0002`() {
        val rsp = UsbBtAdvEncoder.buildScanResponse("五菱星辰")
        // 长度字段 0x13=19（1 type + 2 uuid + 16 name），整条 AD structure 20B
        assertEquals(20, rsp.size)
        assertEquals(listOf(0x13, 0x16, 0x02, 0x00), rsp.copyOfRange(0, 4).ints())
        val name = rsp.copyOfRange(4, 20)
        assertEquals(16, name.size)
        assertEquals("五菱星辰", String(name.copyOf(12), Charsets.UTF_8))
        assertEquals(0.toByte(), name[15])
    }

    @Test
    fun `long car name is truncated with ellipsis and zero padded`() {
        val name = UsbBtAdvEncoder.encodeCarName("一二三四五六七八九十十一十二十三十四")
        assertEquals(16, name.size)
        assertEquals(0.toByte(), name[15])
        assertTrue(String(name, Charsets.UTF_8).contains("…"))
    }

    @Test
    fun `hexToBytes parses model and vendor ids`() {
        assertEquals(listOf(0x01, 0x02, 0x03, 0x04), UsbBtAdvEncoder.hexToBytes("01020304").ints())
        assertEquals(listOf(0xAB, 0xCD), UsbBtAdvEncoder.hexToBytes("abcd").ints())
    }
}
