package com.qplay.usbbt

import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class AttGattServerTest {

    private fun pdu(vararg bytes: Int): ByteArray = bytes.map { it.toByte() }.toByteArray()

    private fun u16(data: ByteArray, off: Int): Int =
        (data[off].toInt() and 0xFF) or ((data[off + 1].toInt() and 0xFF) shl 8)

    @Test
    fun attributeTable_matchesIccoaUnionShare() {
        val server = AttGattServer("QPlay", {})
        val service = server.attrs.first { it.serviceUuid?.size == 16 }
        assertEquals("2abcc850-9935-4f8a-ba84-123456789100", uuidName(service.serviceUuid!!))
        assertEquals(12, service.handle)

        val decls = server.attrs.filter { it.kind.name == "CHAR_DECL" }
        assertEquals(6, decls.size) // Device Name + Appearance + Database Hash + Service Changed + Client Info + Server Info
        val clientInfoDecl = server.attrs.first { it.charUuid?.let { u -> uuidName(u) == "2abcc850-9935-4f8a-ba84-123456789101" } == true }
        assertEquals(0x08, clientInfoDecl.props) // WRITE
        val serverInfoDecl = server.attrs.first { it.charUuid?.let { u -> uuidName(u) == "2abcc850-9935-4f8a-ba84-123456789102" } == true }
        assertEquals(0x10, serverInfoDecl.props) // NOTIFY
        assertTrue(server.attrs.any { it.kind.name == "CCCD" && it.ownerCharUuid?.contentEquals(serverInfoDecl.charUuid) == true })
        assertTrue(decls.isNotEmpty())
    }

    @Test
    fun readByGroupType_returns16BitThen128BitServices() {
        val server = AttGattServer("QPlay", {})
        val responses = ArrayList<ByteArray>()
        server.sender = { _, pdu -> responses += pdu }
        server.onConnected(24, "REDMI K90")
        val req = pdu(0x10, 0x01, 0x00, 0xFF, 0xFF, 0x00, 0x28)
        server.onAcl(24, pdu(0x04, 0x00, 0x04, 0x00) + req)

        assertEquals(1, responses.size)
        val first = responses[0]
        assertEquals(0x11, first[0].toInt() and 0xFF)
        assertEquals(6, first[1].toInt() and 0xFF) // handle(2)+endGroupHandle(2)+uuid(2)
        assertEquals(1, u16(first, 2))
        assertEquals(5, u16(first, 4)) // GAP 组结束句柄 = Appearance 值句柄
        assertEquals(0x1800, u16(first, 6))
        assertEquals(6, u16(first, 8))
        assertEquals(11, u16(first, 10)) // GATT 组结束句柄 = Service Changed CCCD
        assertEquals(0x1801, u16(first, 12))
        assertEquals(14, first.size) // 2 + 两项 × (handle2 + endGroup2 + uuid2)
        responses.clear()

        // 手机读回 GAP/GATT 后从 handle 12 继续发现 128-bit UnionShare
        server.onAcl(24, pdu(0x04, 0x00, 0x04, 0x00) + pdu(0x10, 0x0C, 0x00, 0xFF, 0xFF, 0x00, 0x28))
        assertEquals(1, responses.size)
        val second = responses[0]
        assertEquals(0x11, second[0].toInt() and 0xFF)
        assertEquals(20, second[1].toInt() and 0xFF) // handle(2)+endGroupHandle(2)+uuid(16)
        assertEquals(12, u16(second, 2))
        assertEquals(17, u16(second, 4)) // UnionShare 组结束句柄 = Server Info CCCD
        assertEquals("2abcc850-9935-4f8a-ba84-123456789100", uuidName(second.copyOfRange(6, 22)))
        assertEquals(22, second.size)
    }

    @Test
    fun mtuExchange_responsesNeverExceedNegotiatedMtu() {
        val server = AttGattServer("QPlay", {})
        val responses = ArrayList<ByteArray>()
        server.sender = { _, pdu -> responses += pdu }
        server.onConnected(24, "REDMI K90")

        server.onAcl(24, pdu(0x04, 0x00, 0x04, 0x00) + pdu(0x02, 0x05, 0x02)) // 手机要 MTU 517
        assertEquals(0x03, responses.last()[0].toInt() and 0xFF)
        assertEquals(23, u16(responses.last(), 1))
        responses.clear()

        server.onAcl(24, pdu(0x04, 0x00, 0x04, 0x00) + pdu(0x08, 0x01, 0x00, 0xFF, 0xFF, 0x03, 0x28))
        assertTrue("ATT 响应 ${responses.last().size}B 超过协商 MTU 23B", responses.last().size <= 23)
    }

    @Test
    fun readByType_charDeclarationFor128BitCharacteristic() {
        val server = AttGattServer("QPlay", {})
        val responses = ArrayList<ByteArray>()
        server.sender = { _, pdu -> responses += pdu }
        server.onConnected(24, "REDMI K90")

        server.onAcl(24, pdu(0x04, 0x00, 0x04, 0x00) + pdu(0x08, 0x0D, 0x00, 0xFF, 0xFF, 0x03, 0x28))
        assertEquals(1, responses.size)
        val rsp = responses[0]
        assertEquals(0x09, rsp[0].toInt() and 0xFF)
        assertEquals(21, rsp[1].toInt() and 0xFF) // handle(2)+props(1)+valueHandle(2)+uuid(16)
        assertEquals(13, u16(rsp, 2))
        assertEquals(0x08, rsp[4].toInt() and 0xFF)
        assertEquals(14, u16(rsp, 5))
        assertEquals("2abcc850-9935-4f8a-ba84-123456789101", uuidName(rsp.copyOfRange(7, 23)))
    }

    @Test
    fun prepareAndExecuteWrite_clientInfoExtractsPinCode() {
        val server = AttGattServer("QPlay", {})
        var received: String? = null
        server.onClientInfo = { received = it }
        val responses = ArrayList<ByteArray>()
        server.sender = { _, pdu -> responses += pdu }
        server.onConnected(24, "REDMI K90")

        val json = "{\"name\":\"REDMI K90\",\"pinCodeOrAuthentication\":\"565862\"}".toByteArray(Charsets.UTF_8)
        val chunk = json.copyOfRange(0, 18)
        // Prepare Write 到 handle 14（Client Info 特征值）；应答必须回显 handle+offset+value，
        // 否则 Android gatt_check_write_long_terminate 会判 GATT_ERROR(133) 并取消长写。
        server.onAcl(24, pdu(0x04, 0x00, 0x04, 0x00) + byteArrayOf(0x16, 0x0E, 0x00, 0x00, 0x00) + chunk)
        val rsp1 = responses.last()
        assertEquals(0x17, rsp1[0].toInt() and 0xFF)
        assertEquals(0x000E, u16(rsp1, 1))
        assertEquals(0, u16(rsp1, 3))
        assertArrayEquals(chunk, rsp1.copyOfRange(5, rsp1.size))
        server.onAcl(24, pdu(0x04, 0x00, 0x04, 0x00) + pdu(0x16, 0x0E, 0x00, chunk.size, 0x00) +
            json.copyOfRange(18, json.size))
        val rsp2 = responses.last()
        assertEquals(0x17, rsp2[0].toInt() and 0xFF)
        assertEquals(chunk.size, u16(rsp2, 3))
        assertArrayEquals(json.copyOfRange(18, json.size), rsp2.copyOfRange(5, rsp2.size))
        server.onAcl(24, pdu(0x04, 0x00, 0x04, 0x00) + pdu(0x18, 0x01))
        assertEquals(0x19, responses.last()[0].toInt() and 0xFF)
        assertNotNull(received)
        assertTrue(received!!.contains("565862"))
    }

    @Test
    fun leMeta_acceptsBothStandardAndEnhancedConnectionComplete() {
        // subevent 0x01, status=0, handle=0x0018, role=0(slave), addr_type=1, addr=58:6F:C4:24:03:13
        val std = pdu(0x01, 0x00, 0x18, 0x00, 0x00, 0x01, 0x13, 0x03, 0x24, 0xC4, 0x6F, 0x58,
            0x18, 0x00, 0x00, 0x00, 0x64, 0x00, 0x01)
        val a = Hci.leMeta(Hci.Event(Hci.EVT_LE_META, std))
        assertNotNull(a)
        assertEquals(24, a!!.handle)
        assertEquals("58:6F:C4:24:03:13", a.peerAddress)

        // subevent 0x0A (Enhanced) 前 12 字节相同，后接 local_rpa/peer_rpa/参数
        val enhanced = std.copyOf(31)
        enhanced[0] = 0x0A
        val b = Hci.leMeta(Hci.Event(Hci.EVT_LE_META, enhanced))
        assertNotNull(b)
        assertEquals(24, b!!.handle)
        assertEquals("58:6F:C4:24:03:13", b.peerAddress)
    }

    @Test
    fun cccdSubscribe_notifiesServerInfoInMtuSizedChunks() {
        val server = AttGattServer("QPlay", {})
        val sent = ArrayList<ByteArray>()
        server.sender = { _, pdu -> sent += pdu }
        server.onConnected(24, "REDMI K90")
        // 小米 ICCOA 客户端只做本地 setCharacteristicNotification，不写 CCCD；
        // 与内置 Android GATT Server 一致，已连接客户端即使未写 CCCD 也应收到通知。
        assertTrue(server.notifyServerInfo("{}".toByteArray(Charsets.UTF_8)))
        assertEquals(0x1B, sent.last()[0].toInt() and 0xFF)
        sent.clear()

        // 订阅 Server Info 的 CCCD（handle 17）写入 0x0001
        server.onAcl(24, pdu(0x04, 0x00, 0x04, 0x00) + pdu(0x12, 0x11, 0x00, 0x01, 0x00))
        assertEquals(0x13, sent.last()[0].toInt() and 0xFF)
        sent.clear()

        val info = "{\"ssid\":\"DIRECT-vs-264BA4\",\"psk\":\"12345678\",\"mac\":\"02:00\",\"freq\":5180}"
            .toByteArray(Charsets.UTF_8)
        assertTrue(server.notifyServerInfo(info))
        assertTrue(sent.size > 1)
        for (p in sent) {
            assertEquals(0x1B, p[0].toInt() and 0xFF) // ATT Handle Value Notification
            assertEquals(16, u16(p, 1))                // Server Info 特征值句柄
            assertTrue("通知包 ${p.size}B 超过协商 MTU 23B", p.size <= 23)
        }
        val joined = sent.fold(ByteArray(0)) { acc, p -> acc + p.copyOfRange(3, p.size) }
        assertEquals(String(info, Charsets.UTF_8), String(joined, Charsets.UTF_8))
    }

    @Test
    fun leDataLengthChange_parsesEffectiveOctets() {
        // 0x3E subevent 0x05, handle=0x0018, tx=251B/2120us, rx=251B/2120us
        val ev = Hci.Event(Hci.EVT_LE_META, pdu(
            0x05, 0x18, 0x00,
            0xFB, 0x00, 0x48, 0x08,
            0xFB, 0x00, 0x48, 0x08,
        ))
        val dlc = Hci.leDataLengthChange(ev)
        assertNotNull(dlc)
        assertEquals(24, dlc!!.handle)
        assertEquals(251, dlc.maxTxOctets)
        assertEquals(2120, dlc.maxTxTime)
        assertEquals(251, dlc.maxRxOctets)
        assertEquals(2120, dlc.maxRxTime)
        // 连接完成事件不能被误判成 DLE 事件
        val conn = Hci.Event(Hci.EVT_LE_META, pdu(0x01, 0x00, 0x18, 0x00, 0x00, 0x01,
            0x13, 0x03, 0x24, 0xC4, 0x6F, 0x58, 0x18, 0x00, 0x00, 0x00, 0x64, 0x00, 0x01))
        assertEquals(null, Hci.leDataLengthChange(conn))
    }

    @Test
    fun mtuFollowsDleNegotiationDynamically() {
        var leAcl = 27
        val server = AttGattServer("QPlay", {}, maxMtu = 23, maxMtuProvider = { leAcl - 4 })
        val sent = ArrayList<ByteArray>()
        server.sender = { _, pdu -> sent += pdu }
        server.onConnected(24, "REDMI K90")
        server.onAcl(24, pdu(0x04, 0x00, 0x04, 0x00) + pdu(0x02, 0x05, 0x02))
        assertEquals(23, u16(sent.last(), 1))

        // DLE 生效后同一服务端应能直接回 247，不必重建
        leAcl = 251
        sent.clear()
        server.onAcl(24, pdu(0x04, 0x00, 0x04, 0x00) + pdu(0x02, 0x17, 0x02))
        assertEquals(247, u16(sent.last(), 1))
    }

    @Test
    fun leAclReassemblyRebuildsFragmentedClientInfo() {
        val json = "{\"id\":\"81536a\",\"name\":\"REDMI K90\",\"pinCodeOrAuthentication\":\"720300\"}".toByteArray(Charsets.UTF_8)
        val att = byteArrayOf(0x12.toByte(), 0x0E, 0x00) + json // Write Request handle 0x000E
        val l2cap = byteArrayOf((att.size and 0xFF).toByte(), ((att.size ushr 8) and 0xFF).toByte(), 0x04, 0x00) + att
        val reassembler = LeAclReassembler()
        var assembled: ByteArray? = null
        var offset = 0
        while (offset < l2cap.size) {
            val end = minOf(offset + 27, l2cap.size)
            val pb = if (offset == 0) 1 else 0
            assembled = reassembler.feed(24, pb, l2cap.copyOfRange(offset, end))
            if (assembled == null) assertEquals(true, end < l2cap.size)
            offset = end
        }
        assertEquals(json.size + 7, assembled?.size)
        val server = AttGattServer("QPlay", {}, maxMtu = 247)
        var got: String? = null
        server.onClientInfo = { got = it }
        server.onAcl(24, assembled!!)
        assertEquals(String(json, Charsets.UTF_8), got)
    }

    @Test
    fun leAclReassemblyHandlesCompletePacketAndClear() {
        val payload = pdu(0x03, 0x00, 0x04, 0x00, 0x02, 0x05, 0x02)
        val r = LeAclReassembler()
        assertEquals(7, r.feed(24, 2, payload)?.size)
        // 残留续包在断开后必须清干净，避免串到下一条链路
        val l2cap = pdu(0x40, 0x00, 0x04, 0x00) + ByteArray(64)
        assertEquals(null, r.feed(24, 1, l2cap.copyOfRange(0, 27)))
        r.clear(24)
        assertEquals(null, r.feed(24, 0, l2cap.copyOfRange(27, 54)))
    }

    @Test
    fun readByType_gapAndGattFoundationCharacteristicsMatchAndroidStack() {
        val server = AttGattServer("MiAutoCar", {})
        val responses = ArrayList<ByteArray>()
        server.sender = { _, pdu -> responses += pdu }

        // 小米栈连上后先读 0x2A01 Appearance（btm_ble_read_remote_cod）
        server.onAcl(24, pdu(0x04, 0x00, 0x04, 0x00) + pdu(0x08, 0x01, 0x00, 0xFF, 0xFF, 0x01, 0x2A))
        val appearance = responses.last()
        assertEquals(0x09, appearance[0].toInt() and 0xFF)
        assertEquals(4, appearance[1].toInt() and 0xFF) // handle(2) + 2B value
        assertEquals(5, u16(appearance, 2))
        assertEquals(0x0040, u16(appearance, 4))

        // 再读 0x2A00 Device Name（RNR 走 GATT 特征）
        server.onAcl(24, pdu(0x04, 0x00, 0x04, 0x00) + pdu(0x08, 0x01, 0x00, 0xFF, 0xFF, 0x00, 0x2A))
        val name = responses.last()
        assertEquals(0x09, name[0].toInt() and 0xFF)
        assertEquals(3, u16(name, 2))
        assertEquals("MiAutoCar", String(name.copyOfRange(4, name.size), Charsets.UTF_8))

        // Android 12+ pending service discovery 前读 0x2B2A Database Hash（必须 16B 合法值）
        server.onAcl(24, pdu(0x04, 0x00, 0x04, 0x00) + pdu(0x08, 0x01, 0x00, 0xFF, 0xFF, 0x2A, 0x2B))
        val dbHash = responses.last()
        assertEquals(0x09, dbHash[0].toInt() and 0xFF)
        assertEquals(18, dbHash[1].toInt() and 0xFF) // handle(2) + 16B hash
        assertEquals(8, u16(dbHash, 2))
        assertEquals("QPlayICCOA-DB001", String(dbHash.copyOfRange(4, dbHash.size), Charsets.UTF_8))
        assertTrue("响应 ${dbHash.size}B 超过协商 MTU 23B", dbHash.size <= 23)
    }

    @Test
    fun serviceChangedCccdDoesNotTriggerServerInfoNotification() {
        val server = AttGattServer("MiAutoCar", {})
        val sent = ArrayList<ByteArray>()
        server.sender = { _, pdu -> sent += pdu }
        server.onConnected(24, "REDMI K90")

        // Service Changed CCCD（handle 11）写 INDICATE=0x0002，只回写响应 0x13，
        // 不能误置 ICCOA 订阅位（日志必须标注"未显式写 CCCD"而非"已订阅"）
        val logs = ArrayList<String>()
        val loggedServer = AttGattServer("MiAutoCar", { logs += it })
        loggedServer.sender = { _, pdu -> sent += pdu }
        loggedServer.onConnected(24, "REDMI K90")
        loggedServer.onAcl(24, pdu(0x04, 0x00, 0x04, 0x00) + pdu(0x12, 0x0B, 0x00, 0x02, 0x00))
        assertTrue(sent.all { it[0].toInt() and 0xFF == 0x13 })
        assertTrue(loggedServer.notifyServerInfo("{}".toByteArray(Charsets.UTF_8)))
        assertEquals(0x1B, sent.last()[0].toInt() and 0xFF)
        assertTrue(logs.any { it.contains("未显式写 CCCD") })

        // 再订阅 Server Info CCCD（handle 17）后应正常下发且不再打回退日志
        logs.clear()
        sent.clear()
        loggedServer.onAcl(24, pdu(0x04, 0x00, 0x04, 0x00) + pdu(0x12, 0x11, 0x00, 0x01, 0x00))
        assertTrue(loggedServer.notifyServerInfo("{}".toByteArray(Charsets.UTF_8)))
        assertEquals(0x1B, sent.last()[0].toInt() and 0xFF)
        assertFalse(logs.any { it.contains("未显式写 CCCD") })
    }

    @Test
    fun firstAclPacketWithoutLeMetaStillServesFoundationCharacteristics() {
        // RTL8761B 不上报 0x3E LE Meta，首包补登记路径仍须正常应答基础特征与 0x2800
        val server = AttGattServer("MiAutoCar", {})
        val responses = ArrayList<ByteArray>()
        server.sender = { _, pdu -> responses += pdu }

        server.onAcl(24, pdu(0x04, 0x00, 0x04, 0x00) + pdu(0x08, 0x01, 0x00, 0xFF, 0xFF, 0x2A, 0x2B))
        assertEquals(0x09, responses.last()[0].toInt() and 0xFF)
        responses.clear()

        server.onAcl(24, pdu(0x04, 0x00, 0x04, 0x00) + pdu(0x10, 0x01, 0x00, 0xFF, 0xFF, 0x00, 0x28))
        assertEquals(0x11, responses.last()[0].toInt() and 0xFF)
    }

    @Test
    fun dleAclFragmentsWithPb2FirstAndPb1ContinuationStillDeliverClientInfo() {
        // RTL8761B 启用 DLE 后：首片标 PB=2（带 4B L2CAP 头 + 首段 ATT），
        // 后续续片标 PB=1（无 L2CAP 头）。重组器必须按 L2CAP 总长拼齐再交给 ATT。
        val json = "{\"id\":\"81536a\",\"name\":\"REDMI K90\",\"model\":\"REDMI K90\"," +
            "\"pinCodeOrAuthentication\":\"722025\",\"band\":1,\"mac\":\"5e:ac:79:02:dd:ca\"," +
            "\"type\":1002,\"manufacturer\":\"Xiaomi\",\"channel\":64}"
        val req = pdu(0x12, 0x0E, 0x00) + json.toByteArray(Charsets.UTF_8)
        val l2cap = ByteArray(4 + req.size)
        l2cap[0] = (req.size and 0xFF).toByte()
        l2cap[1] = ((req.size ushr 8) and 0xFF).toByte()
        l2cap[2] = 0x04
        req.copyInto(l2cap, 4)

        val received = ArrayList<String>()
        val responses = ArrayList<ByteArray>()
        val server = AttGattServer("MiAutoCar", {}, onClientInfo = { received += it })
        server.sender = { _, pdu -> responses += pdu }

        val reassembler = LeAclReassembler()
        var offset = 0
        var first = true
        while (offset < l2cap.size) {
            val end = minOf(offset + 27, l2cap.size)
            val chunk = l2cap.copyOfRange(offset, end)
            val pb = if (first) 2 else 1
            first = false
            val full = reassembler.feed(24, pb, chunk)
            if (full != null) server.onAcl(24, full)
            offset = end
        }

        assertEquals(1, received.size)
        assertEquals(json, received[0])
        assertEquals(1, responses.size)
        assertEquals(0x13, responses[0][0].toInt() and 0xFF) // Write Response
    }

    @Test
    fun hostToControllerAclUsesPbZeroAsIn1024Baseline() {
        // RTL8761B 固件对 Host→Controller 的 PB=2 挂起不发射，10:42 基线用 PB=0。
        // 这里锁住 HCI ACL 头：句柄 24 / PB=0 / 长度 = 4B L2CAP + ATT PDU。
        val l2cap = pdu(0x04, 0x00, 0x04, 0x00) + pdu(0x09, 0x12, 0x08, 0x00) +
            "QPlayICCOA-DB001".toByteArray(Charsets.UTF_8)
        val packet = Hci.aclPacket(24, 0, l2cap)
        assertEquals(0x18, packet[0].toInt() and 0xFF)
        assertEquals(0x00, packet[1].toInt() and 0xFF) // PB=0：flags=0x0018，非 PB=2 的 0x2018
        assertEquals(l2cap.size, u16(packet, 2))
        assertEquals(4, u16(packet, 4))
        assertEquals(4, u16(packet, 6))
    }
}
