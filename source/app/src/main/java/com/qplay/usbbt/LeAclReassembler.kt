package com.qplay.usbbt

/**
 * HCI ACL 的 L2CAP 分片重组（LE 固定通道 4 / ATT）。
 *
 * 控制器上的 `LE_READ_BUFFER_SIZE` 报 27B（或 DLE 没真正生效时手机按 27B 分片），
 * 手机的 180B Client Info Write Request 会被拆成多条 ACL 包：
 * - 第 1 条 PB=1（或 PB=2），带 4B L2CAP 头（长度 + CID=0x0004）+ 首段 ATT 数据；
 * - 后续 PB=0，纯续包数据，没有 L2CAP 头。
 *
 * 以前把每条 ACL 包都当一条完整 ATT PDU 处理，于是第一片的 20B 残片被当成完整
 * Client Info JSON 交给 SDK，解析必然失败；后续续包则被当成非法 ATT 操作码丢掉。
 * 这里按句柄拼回完整 L2CAP PDU 再交给 ATT 状态机，无论 DLE 是否真正生效都能正确处理。
 */
class LeAclReassembler {

    private class Pending(val expected: Int, val data: ByteArray)

    private val pending = HashMap<Int, Pending>()

    /** 喂入一条 ACL 包；返回完整的 L2CAP PDU（含 4B 头）或 null（还需等待续包）。 */
    fun feed(handle: Int, packetBoundary: Int, payload: ByteArray): ByteArray? {
        if (payload.size < 4) return null
        // 已处于分片重组中：RTL8761B 启用 LE DLE 后，多片 L2CAP 首片标 PB=2，
        // 后续续片却标 PB=1（而非规范 PB=0）。只要未凑满首片 L2CAP 声明的总长，
        // 就不看 PB 标志，一律按续包拼接，否则 173B Client Info Write Request 会全被丢弃。
        val p = pending[handle]
        if (p != null) {
            val merged = p.data + payload
            if (merged.size >= p.expected) {
                pending.remove(handle)
                return merged.copyOf(p.expected)
            }
            pending[handle] = Pending(p.expected, merged)
            return null
        }
        val len = Hci.u16(payload, 0)
        val total = len + 4
        // 防异常长度把重组器拖死（ATT/L2CAP 单次 PDU 不会超过 2KB）
        if (total > 2048) return null
        return when (packetBoundary) {
            2, 1 -> { // 完整 L2CAP PDU 或分片首包：L2CAP 长度字段给出总长
                if (total <= payload.size) {
                    pending.remove(handle)
                    payload.copyOf(total)
                } else {
                    pending[handle] = Pending(total, payload.copyOf(payload.size))
                    null
                }
            }
            0 -> null // 没有首包的孤立续包
            else -> null
        }
    }

    fun clear(handle: Int) {
        pending.remove(handle)
    }

    fun clearAll() {
        pending.clear()
    }
}
