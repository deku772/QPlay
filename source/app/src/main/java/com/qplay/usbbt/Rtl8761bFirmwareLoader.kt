package com.qplay.usbbt

import android.content.Context
import java.io.ByteArrayOutputStream
import java.io.IOException

/**
 * RTL8761B(U) USB 蓝牙适配器的固件加载器。
 *
 * 这类芯片出厂 ROM 里只有最小启动代码：USB 枚举、Reset、ReadBdAddr 都正常，
 * 但 BD_ADDR 全 0、射频不工作，必须先由主机经 vendor HCI 命令 `0xFC20` 把
 * epatch 固件分片上传进去，才会变成标准 HCI 控制器。Linux 由 `btrtl.c` 做这件事，
 * 我们在用户态栈里照同样的协议实现，免 root、免系统驱动。
 *
 * 协议要点（对照 Linux `drivers/bluetooth/btrtl.c` / `btrtl.h`）：
 * - `0x1001` Read Local Version：ROM 状态为 hci_ver=0x0A、hci_rev=0x000B、lmp_subver=0x8761；
 *   固件加载完成后这些字段会变化，据此判断是否需要加载（幂等）。
 * - `0xFC6D` Read ROM Version：返回 `[status, rom_version]`，用于从 epatch 里挑对应补丁。
 * - 固件 `rtl8761bu_fw.bin` 是 epatch v1 格式：`"Realtech"` 头 + fw_version + num_patches，
 *   后接 chip_id[]、patch_length[]、patch_offset[]，尾部有扩展指令与签名 `51 04 FD 77`。
 *   按 `chip_id == rom_version + 1` 选出补丁，取 `[offset, offset+length-4)`，
 *   末尾拼 4 字节 fw_version，再拼 `rtl8761bu_config.bin`。
 * - `0xFC20` 分片上传：每片最多 252 字节，参数 = `[index] + data`；
 *   index 从 0 递增，到 0x7F 后回到 1，最后一片 `index |= 0x80`；
 *   回执 Command Complete 的 returns 为 `[status, index]`。
 */
object Rtl8761bFirmwareLoader {

    private const val TAG = "QPlay/UsbBt"

    const val OGF_VENDOR = 0x3F
    const val OCF_READ_ROM_VERSION = 0x6D   // 0xFC6D
    const val OCF_DOWNLOAD_FIRMWARE = 0x20  // 0xFC20

    const val ROM_LMP_SUBVERSION = 0x8761
    const val ROM_HCI_VERSION = 0x0A
    const val ROM_HCI_REVISION = 0x000B
    const val REALTEK_MANUFACTURER = 0x005D

    const val FRAG_LEN = 252
    const val EXTENSION_SIG = "51 04 FD 77"
    private const val FW_ASSET = "usbbt/rtl8761bu_fw.bin"
    private const val CFG_ASSET = "usbbt/rtl8761bu_config.bin"
    private const val DOWNLOAD_TIMEOUT_MS = 5000L

    /** 从 ReadLocalVersion 的参数里解析出关键版本字段。 */
    data class Version(
        val hciVersion: Int,
        val hciRevision: Int,
        val lmpVersion: Int,
        val lmpSubversion: Int,
        val manufacturer: Int,
    ) {
        /** 是否为尚未加载固件的 RTL8761B(U) ROM 状态（对应 btrtl 的 8761BU ic_info）。 */
        val isRom8761B: Boolean
            get() = lmpSubversion == ROM_LMP_SUBVERSION &&
                hciRevision == ROM_HCI_REVISION &&
                hciVersion == ROM_HCI_VERSION &&
                manufacturer == REALTEK_MANUFACTURER
    }

    /** 解析 `0x1001` 的 returns（首字节 status 已由 Hci.commandComplete 取出）。 */
    fun parseVersion(returns: ByteArray): Version? {
        if (returns.size < 8) return null
        return Version(
            hciVersion = returns[1].toInt() and 0xFF,
            hciRevision = u16(returns, 2),
            lmpVersion = returns[4].toInt() and 0xFF,
            // HCI Read Local Version 参数顺序：hci_ver(1) hci_rev(2) lmp_ver(1)
            // manufacturer(2, SIG 0x005D=Realtek) lmp_subver(2, 0x8761=RTL8761B ROM)
            manufacturer = u16(returns, 5),
            lmpSubversion = u16(returns, 7),
        )
    }

    /**
     * 从 epatch v1 固件里提取要下发的 payload，末尾追加 config。
     * 纯函数，便于 JVM 单测直接拿真实固件文件验证。
     */
    fun buildPayload(fw: ByteArray, romVersion: Int, config: ByteArray): ByteArray? {
        if (fw.size <= 14) return null
        val signature = String(fw, 0, 8, Charsets.US_ASCII)
        if (signature != "Realtech") return null
        val fwVersion = le32(fw, 8)
        val numPatches = le16(fw, 12)
        if (numPatches == 0) return null

        val extensionSig = byteArrayOf(0x51, 0x04, 0xFD.toByte(), 0x77)
        if (fw.size < 14 + 4 * numPatches + extensionSig.size + 3) return null
        val extStart = fw.size - extensionSig.size
        if (!fw.copyOfRange(extStart, extStart + 4).contentEquals(extensionSig)) return null

        // 从尾部反向找 project_id 指令（opcode=0, length=1），确认是 8761B (id=14)。
        var ptr = extStart
        var projectId = -1
        while (ptr >= 14 + 3) {
            val opcode = (fw[ptr - 1].toInt() and 0xFF)
            val length = (fw[ptr - 2].toInt() and 0xFF)
            val data = (fw[ptr - 3].toInt() and 0xFF)
            if (opcode == 0xFF) break
            if (length == 0) return null
            if (opcode == 0 && length == 1) {
                projectId = data
                break
            }
            ptr -= 3 + length
        }
        if (projectId != 14) return null

        val chipBase = 14
        val lenBase = chipBase + 2 * numPatches
        val offBase = lenBase + 2 * numPatches
        if (offBase + 4 * numPatches > fw.size) return null

        var patchLength = 0
        var patchOffset = 0
        for (i in 0 until numPatches) {
            val chipId = le16(fw, chipBase + 2 * i)
            if (chipId == romVersion + 1) {
                patchLength = le16(fw, lenBase + 2 * i)
                patchOffset = le32(fw, offBase + 4 * i)
                break
            }
        }
        if (patchOffset <= 0 || patchLength < 4) return null
        if (patchOffset.toLong() + patchLength > fw.size) return null

        val out = ByteArrayOutputStream(patchLength + config.size)
        out.write(fw, patchOffset, patchLength - 4)
        out.write(byteArrayOf(
            (fwVersion and 0xFF).toByte(),
            ((fwVersion ushr 8) and 0xFF).toByte(),
            ((fwVersion ushr 16) and 0xFF).toByte(),
            ((fwVersion ushr 24) and 0xFF).toByte(),
        ))
        out.write(config)
        return out.toByteArray()
    }

    /** 生成 `0xFC20` 分片参数列表（含 index 字节），供单测核对分片规则。 */
    fun fragments(payload: ByteArray): List<ByteArray> {
        val count = payload.size / FRAG_LEN + 1
        val out = ArrayList<ByteArray>(count)
        var index = 0
        var offset = 0
        for (i in 0 until count) {
            val len = if (i == count - 1) payload.size % FRAG_LEN else FRAG_LEN
            var cmdIndex = index++
            if (cmdIndex == 0x7F) index = 1
            if (i == count - 1) cmdIndex = cmdIndex or 0x80
            val frag = ByteArray(1 + len)
            frag[0] = cmdIndex.toByte()
            if (len > 0) System.arraycopy(payload, offset, frag, 1, len)
            out.add(frag)
            offset += FRAG_LEN
        }
        return out
    }

    /**
     * 检测并加载固件。返回 true 表示控制器就绪（含「本来就已加载、无需再下」的情况）。
     * 非 Realtek / 已加载固件的设备立即返回 true，不影响 CSR8510 等免固件芯片。
     */
    fun ensureLoaded(
        context: Context,
        vendorId: Int,
        send: (ByteArray, Long) -> Hci.CommandComplete?,
        log: (String) -> Unit,
    ): Boolean {
        val versionReply = send(Hci.command(Hci.READ_LOCAL_VERSION), DOWNLOAD_TIMEOUT_MS)
            ?: return true // 读不到版本不强行灌固件，交给后续初始化报具体失败
        val version = parseVersion(versionReply.returns) ?: return true
        if (!version.isRom8761B) return true

        // 只对 Realtek VID 下发，避免把固件误灌到别的厂同 lmp_subver 的芯片。
        if (vendorId != 0x0BDA && vendorId != 0x2357) return true

        val romReply = send(Hci.command(Hci.opcode(OGF_VENDOR, OCF_READ_ROM_VERSION)), DOWNLOAD_TIMEOUT_MS)
            ?: return false
        if (romReply.status != 0 || romReply.returns.size < 2) return false
        val romVersion = romReply.returns[1].toInt() and 0xFF

        val fw = try {
            context.assets.open(FW_ASSET).use { it.readBytes() }
        } catch (e: IOException) {
            log("RTL8761B 固件缺失：$FW_ASSET")
            return false
        }
        val cfg = try {
            context.assets.open(CFG_ASSET).use { it.readBytes() }
        } catch (e: IOException) {
            log("RTL8761B 配置缺失：$CFG_ASSET")
            return false
        }
        val payload = buildPayload(fw, romVersion, cfg)
        if (payload == null) {
            log("RTL8761B epatch 解析失败：rom_version=$romVersion, fw=${fw.size}B, cfg=${cfg.size}B")
            return false
        }
        val parts = fragments(payload)
        log("RTL8761B 开始加载固件：rom_version=$romVersion, payload=${payload.size}B, 分 ${parts.size} 片")

        for ((i, frag) in parts.withIndex()) {
            val reply = send(Hci.command(Hci.opcode(OGF_VENDOR, OCF_DOWNLOAD_FIRMWARE), frag), DOWNLOAD_TIMEOUT_MS)
                ?: return false.also { log("RTL8761B 固件分片 #$i 无回执") }
            // 末片 index 带 0x80 结束标记，控制器会原样回执，必须按完整字节比对
            if (reply.status != 0 || reply.returns.size < 2 ||
                (reply.returns[1].toInt() and 0xFF) != (frag[0].toInt() and 0xFF)
            ) {
                log("RTL8761B 固件分片 #$i 失败：status=0x${reply.status.toString(16)} " +
                    "returns=${Hci.hex(reply.returns)}")
                return false
            }
        }
        val after = send(Hci.command(Hci.READ_LOCAL_VERSION), DOWNLOAD_TIMEOUT_MS)
        val afterVersion = after?.let { parseVersion(it.returns) }
        log("RTL8761B 固件加载完成：hci_rev=0x${afterVersion?.hciRevision?.toString(16)} " +
            "lmp_subver=0x${afterVersion?.lmpSubversion?.toString(16)}")
        return true
    }

    private fun u16(data: ByteArray, offset: Int): Int =
        (data[offset].toInt() and 0xFF) or ((data[offset + 1].toInt() and 0xFF) shl 8)

    private fun le16(data: ByteArray, offset: Int): Int = u16(data, offset)

    private fun le32(data: ByteArray, offset: Int): Int =
        u16(data, offset) or (u16(data, offset + 2) shl 16)
}
