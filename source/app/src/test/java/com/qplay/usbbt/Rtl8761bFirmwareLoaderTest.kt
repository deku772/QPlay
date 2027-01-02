package com.qplay.usbbt

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class Rtl8761bFirmwareLoaderTest {

    @Test
    fun parseVersion_detectsRom8761B() {
        // 2026-12-31 实机抓包（0bda:a725）：
        // 02 01 10 00 0a 0b 00 0a 5d 00 61 87
        // → returns（含 status）: 00 | hci_ver=0a | hci_rev=0b00 | lmp_ver=0a
        //                          | mfg=5d00(Realtek) | lmp_subver=6187(0x8761)
        val v = Rtl8761bFirmwareLoader.parseVersion(
            intArrayOf(0x00, 0x0A, 0x0B, 0x00, 0x0A, 0x5D, 0x00, 0x61, 0x87).map { it.toByte() }.toByteArray(),
        )
        assertNotNull(v)
        assertTrue(v!!.isRom8761B)
        assertEquals(0x8761, v.lmpSubversion)
        assertEquals(0x005D, v.manufacturer)
        assertEquals(0x000B, v.hciRevision)
    }

    @Test
    fun parseVersion_afterFirmwareDoesNotLookLikeRom() {
        // 固件加载后 hci_rev / lmp_subver 会变化，不再命中 ROM 状态
        val v = Rtl8761bFirmwareLoader.parseVersion(
            intArrayOf(0x00, 0x0A, 0x22, 0xD9, 0x0A, 0x5D, 0x00, 0x22, 0xBB).map { it.toByte() }.toByteArray(),
        )
        assertNotNull(v)
        assertEquals(false, v!!.isRom8761B)
    }

    @Test
    fun vendorOpcodes_matchBtrtl() {
        assertEquals(0xFC6D, Hci.opcode(Rtl8761bFirmwareLoader.OGF_VENDOR,
            Rtl8761bFirmwareLoader.OCF_READ_ROM_VERSION))
        assertEquals(0xFC20, Hci.opcode(Rtl8761bFirmwareLoader.OGF_VENDOR,
            Rtl8761bFirmwareLoader.OCF_DOWNLOAD_FIRMWARE))
    }

    @Test
    fun buildPayload_withRealFirmware_romVersion1() {
        val fw = File("src/main/assets/usbbt/rtl8761bu_fw.bin").readBytes()
        val cfg = File("src/main/assets/usbbt/rtl8761bu_config.bin").readBytes()
        val payload = Rtl8761bFirmwareLoader.buildPayload(fw, 1, cfg)
        assertNotNull(payload)
        // rom_version=1 → chip_id=2 → patch_length=30204，末尾替换 4 字节 fw_version + 6 字节 config
        assertEquals(30204 + cfg.size, payload!!.size)
        // 末尾 4 字节按 btrtl 规则替换为 epatch 头里的 fw_version=0xdfc6d922（小端）
        assertEquals("22d9c6df", payload.copyOfRange(30200, 30204).joinToString("") { "%02x".format(it) })
        assertEquals(cfg.toList(), payload.copyOfRange(30204, payload.size).toList())
    }

    @Test
    fun fragments_obeysIndexWrapAndEndMarker() {
        val payload = ByteArray(252 * 130 + 7) { (it % 251).toByte() }
        val parts = Rtl8761bFirmwareLoader.fragments(payload)
        assertEquals(131, parts.size)
        // 第 0 片 index=0，第 0x7f 片后回到 1
        assertEquals(0, parts[0][0].toInt() and 0xFF)
        assertEquals(0x7F, parts[127][0].toInt() and 0xFF)
        assertEquals(1, parts[128][0].toInt() and 0xFF)
        // 最后一片带 0x80 结束标记，长度 7
        assertEquals(0x80 or 3, parts[130][0].toInt() and 0xFF)
        assertEquals(8, parts[130].size)
        assertEquals(253, parts[0].size)
    }
}
