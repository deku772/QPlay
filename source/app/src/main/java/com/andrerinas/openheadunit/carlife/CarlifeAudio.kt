package com.andrerinas.openheadunit.carlife

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFocusRequest
import android.media.AudioFormat
import android.media.AudioManager
import android.media.AudioTrack
import android.os.Build
import java.util.concurrent.LinkedBlockingQueue
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicLong

/**
 * CarLife+ 音频播放（2026-12-03 新增）：MEDIA(音乐) / TTS(导航播报) / VR(语音助手)。
 *
 * 实测（无线 CarLife+ 打通后）：MEDIA 通道按 12 字节帧头持续收流，每 10 秒约 1.8MB，
 * 正好等于 48kHz 双声道 16bit PCM 的码率（192KB/s），但当时只在 [account] 里计数、没人播放，
 * 所以「能下一首/暂停，就是没声音」。
 *
 * 报文格式（Baidu CommonParams + PackageHeadAnalyseModule）：
 *   MEDIA 0x30001 MUSIC_INIT (protobuf CarlifeMusicInit: 1=sampleRate 2=channelConfig 3=sampleFormat)
 *         0x30002 MUSIC_STOP / 0x30003 MUSIC_PAUSE / 0x30004 MUSIC_RESUME_PLAY
 *         0x30005 MUSIC_SEEK_TO / 0x30006 MUSIC_DATA (裸 PCM)
 *   TTS   0x40001 INIT / 0x40002 END / 0x40003 DATA
 *   VR    0x50002 INIT / 0x50003 DATA / 0x50004 STOP / 0x50006 INTERRUPT
 * body 在开启内容加密时是 AES/ECB/PKCS5 密文（会话密钥同 CMD），明文/密文首帧自适应判定。
 */
class CarlifeAudio(
    private val channel: CarlifeChannel,
    private val usage: Int,
    private val contentType: Int,
) {

    private val tag = "Audio/" + channel.name

    @Volatile
    private var track: AudioTrack? = null

    @Volatile
    private var sampleRate = 48000
    @Volatile
    private var channels = 2
    @Volatile
    private var bits = 16
    @Volatile
    private var bufferBytes = 0

    /** 0 = 未知，1 = 密文，2 = 明文；首帧 INIT 决定。 */
    @Volatile
    private var crypto = 0

    private val queue = LinkedBlockingQueue<ByteArray>(256)

    /**
     * 未对齐的尾巴：手机端 DATA 包的长度是随机的（不是 4 字节帧的整数倍，实测 4094B），
     * AudioTrack 只接受整帧写入，余数写不进去会一直返回 0 并丢字节 → 声音每隔一会儿就咔一下。
     * 这里把余数留到下一包拼齐再写。
     */
    private var carry: ByteArray = ByteArray(0)

    @Volatile
    private var writer: Thread? = null
    @Volatile
    private var running = true
    @Volatile
    private var playing = false

    private val packets = AtomicLong()
    private val bytes = AtomicLong()
    private val dropped = AtomicLong()
    private val stalls = AtomicLong()

    /** 解包失败被丢弃的包数（密文通道里解不出像 PCM 的数据）。 */
    private val decryptFails = AtomicLong()
    private var loggedInit = 0

    private val lock = Any()

    /** 音频焦点：只在音乐/播报开始时申请一次，stop/release 时放掉。 */
    private var focusRequest: AudioFocusRequest? = null
    @Volatile
    private var hasFocus = false

    // ---------------------------------------------------------------- 入口

    private fun isInit(id: Int) = when (channel) {
        CarlifeChannel.MEDIA -> id == MSG_MEDIA_INIT
        CarlifeChannel.TTS -> id == MSG_NAVI_TTS_INIT
        CarlifeChannel.VR -> id == MSG_VR_AUDIO_INIT
        else -> false
    }

    private fun isData(id: Int) = when (channel) {
        CarlifeChannel.MEDIA -> id == MSG_MEDIA_DATA
        CarlifeChannel.TTS -> id == MSG_NAVI_TTS_DATA
        CarlifeChannel.VR -> id == MSG_VR_AUDIO_DATA
        else -> false
    }

    /** 一帧音频报文（body 已是 CarlifeFrame 剥离 12 字节头后的负载）。 */
    fun onFrame(id: Int, body: ByteArray?, key: ByteArray?) {
        if (!running || body == null || body.isEmpty()) {
            return
        }
        if (isInit(id)) {
            onInit(id, body, key)
            return
        }
        if (isData(id)) {
            onData(body, key)
            return
        }
        onControl(id)
    }

    // ---------------------------------------------------------------- 初始化

    private fun onInit(id: Int, body: ByteArray, key: ByteArray?) {
        var params: IntArray? = null
        var plain = body
        if (crypto != 2 && key != null) {
            val dec = Aes.decrypt(key, body)
            if (dec != null && dec !== body) {
                params = parseInit(dec)
                if (params != null) {
                    crypto = 1
                    plain = dec
                }
            }
        }
        if (params == null) {
            params = parseInit(body)
            if (params != null) {
                crypto = 2
                plain = body
            }
        }
        if (params == null) {
            if (loggedInit < 3) {
                loggedInit++
                CpLog.w(tag, "INIT 0x" + Integer.toHexString(id) + " could not be parsed ("
                        + body.size + "B, head " + hex(body, 0, 24) + ", crypto=" + crypto + ")")
            }
            return
        }
        if (loggedInit < 3) {
            loggedInit++
            CpLog.i(tag, "INIT: sampleRate=" + params[0] + " channels=" + params[1]
                    + " bits=" + params[2] + " (" + body.size + "B, "
                    + (if (crypto == 1) "AES" else "plaintext") + ", head " + hex(body, 0, 24) + ")")
        }
        applyParams(params[0], params[1], params[2])
    }

    /**
     * 解析 CarlifeMusicInit / CarlifeTTSInit 这类 init protobuf：取字段 1/2/3 的 varint。
     * 认不出（采样率不合理）返回 null，交给调用方换明文/密文再试。
     */
    private fun parseInit(b: ByteArray): IntArray? {
        val vals = HashMap<Int, Int>()
        var i = 0
        while (i < b.size && vals.size < 8) {
            val k = readVarint(b, i) ?: break
            i = k.second
            val key = k.first.toInt()
            val field = key ushr 3
            val wire = key and 7
            when (wire) {
                0 -> {
                    val v = readVarint(b, i) ?: break
                    i = v.second
                    if (field in 1..8) {
                        vals[field] = v.first.toInt()
                    }
                }
                2 -> {
                    val v = readVarint(b, i) ?: break
                    i = v.second + v.first.toInt()
                }
                else -> break
            }
            if (i < 0 || i > b.size) {
                break
            }
        }
        val rate = vals[1] ?: return null
        if (rate < 8000 || rate > 192000) {
            return null
        }
        val ch = vals[2] ?: 2
        val bit = vals[3] ?: 16
        return intArrayOf(rate, if (ch == 1) 1 else 2, if (bit == 8) 8 else 16)
    }

    private fun readVarint(b: ByteArray, start: Int): Pair<Long, Int>? {
        var value = 0L
        var shift = 0
        var i = start
        while (i < b.size && shift < 64) {
            val x = b[i].toInt() and 0xff
            value = value or ((x and 0x7f).toLong() shl shift)
            i++
            if (x and 0x80 == 0) {
                return Pair(value, i)
            }
            shift += 7
        }
        return null
    }

    private fun applyParams(rate: Int, ch: Int, bit: Int) {
        synchronized(lock) {
            if (track != null && rate == sampleRate && ch == channels && bit == bits) {
                return
            }
            sampleRate = rate
            channels = ch
            bits = bit
            carry = ByteArray(0)
            releaseTrackLocked()
            val chMask = if (ch == 1) AudioFormat.CHANNEL_OUT_MONO else AudioFormat.CHANNEL_OUT_STEREO
            val encoding = if (bit == 8) AudioFormat.ENCODING_PCM_8BIT else AudioFormat.ENCODING_PCM_16BIT
            val min = AudioTrack.getMinBufferSize(rate, chMask, encoding)
            bufferBytes = if (min > 0) min * 3 else rate * ch * bit / 8 / 5
            val t = try {
                AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(usage)
                            .setContentType(contentType)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setSampleRate(rate)
                            .setChannelMask(chMask)
                            .setEncoding(encoding)
                            .build()
                    )
                    .setBufferSizeInBytes(bufferBytes)
                    .setTransferMode(AudioTrack.MODE_STREAM)
                    .build()
            } catch (e: Throwable) {
                CpLog.e(tag, "AudioTrack create failed (rate=" + rate + " ch=" + ch
                        + " bits=" + bit + ")", e)
                null
            }
            if (t == null) {
                return
            }
            track = t
            playing = false
            CpLog.i(tag, "AudioTrack ready: " + rate + "Hz " + ch + "ch " + bit + "bit, buffer="
                    + bufferBytes + "B (min=" + min + ")")
            startWriter()
        }
    }

    // ---------------------------------------------------------------- 数据

    private fun onData(body: ByteArray, key: ByteArray?) {
        val pcm = payload(body, key)
        if (pcm.isEmpty()) {
            return
        }
        // 拼成整帧（channels × bits/8 字节一帧）再入队，余数留给下一包。
        val frameBytes = (channels * (bits / 8)).coerceAtLeast(1)
        var chunk: ByteArray
        synchronized(lock) {
            val buf = if (carry.isEmpty()) pcm else carry + pcm
            val usable = buf.size - buf.size % frameBytes
            if (usable <= 0) {
                carry = buf
                return
            }
            chunk = buf.copyOf(usable)
            carry = if (usable == buf.size) ByteArray(0) else buf.copyOfRange(usable, buf.size)
        }
        // 低延迟：积压太多说明播放端被卡住，丢掉最旧的（宁可卡一下也不要越放越晚）
        if (queue.size > 60) {
            var n = 0
            while (queue.size > 20 && n < 64) {
                queue.poll() ?: break
                n++
            }
            if (n > 0) {
                dropped.addAndGet(n.toLong())
            }
        }
        packets.incrementAndGet()
        bytes.addAndGet(pcm.size.toLong())
        if (!queue.offer(chunk)) {
            dropped.incrementAndGet()
        }
        requestFocusIfNeeded()
        if (packets.get() % 500L == 1L) {
            // underruns > 0 说明 AudioTrack 缓冲被写空（CPU 抢不过来/数据断档），正是咔哒声来源。
            val ur = if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.N) {
                try { track?.underrunCount ?: -1 } catch (ignored: Throwable) { -1 }
            } else -1
            CpLog.i(tag, "audio packets=" + packets.get() + " bytes=" + bytes.get()
                    + " dropped=" + dropped.get() + " stalls=" + stalls.get()
                    + " decryptFails=" + decryptFails.get()
                    + " underruns=" + ur + " queue=" + queue.size
                    + " track=" + (track != null) + " focus=" + hasFocus)
        }
    }

    /**
     * 解出 PCM 明文（2026-12-03 修正版）。
     *
     * 实测事实：会话密钥 16B ASCII（如 `1b9ce672-d797-41`）对 CMD 通道是标准 AES/ECB/PKCS5
     * （离线解 0x10008 body 得到 {1920,886,60}，解 0x10026 得到合法 protobuf），但 MEDIA 的
     * DATA 每包固定 4096B，用 PKCS5 解只有 BadPadding —— 因为 4096 正好是 PCM 块大小：
     * 要么是本机按 16 字节硬切的 NoPadding 整块密文，要么干脆就是明文 PCM（首包全 0 即静音）。
     * 所以不再「一次解不开就丢」，而是把三种候选都算出来，用 16bit 采样平滑度挑最像 PCM 的：
     * 真 PCM（含静音）相邻采样差远小于随机字节，错误解密的结果等价随机。
     */
    private fun payload(body: ByteArray, key: ByteArray?): ByteArray {
        if (body.isEmpty()) return body
        if (crypto == 2 || key == null) return evenLength(body)
        val cands = ArrayList<ByteArray>(3)
        if (body.size % 16 == 0) {
            val pkcs5 = Aes.decrypt(key, body)
            if (pkcs5 != null && pkcs5 !== body) cands.add(pkcs5)
            Aes.decryptRaw(key, body)?.let { if (it !== body) cands.add(it) }
        }
        cands.add(body)
        var best: ByteArray? = null
        var bestScore = Double.MAX_VALUE
        for (c in cands) {
            val pcm = evenLength(c)
            if (pcm.size < 64) continue
            val s = pcmScore(pcm)
            if (s < bestScore) { bestScore = s; best = pcm }
        }
        // 真 PCM 的平滑度得分通常 < 0.3，随机/错误解密 >= 0.8；落中间时按密文通道语义丢弃
        if (best == null || (crypto == 1 && bestScore > 0.6)) {
            val n = decryptFails.incrementAndGet()
            if (n == 1L || n % 200L == 0L) {
                CpLog.w(tag, "no plausible PCM in packet, dropping (total=" + n
                        + ", " + body.size + "B, head " + hex(body, 0, 16)
                        + ", score=" + String.format("%.3f", bestScore) + ")")
            }
            return ByteArray(0)
        }
        return best
    }

    private fun evenLength(b: ByteArray): ByteArray =
            if (b.size % 2 == 0) b else b.copyOf(b.size - 1)

    /**
     * 16bit 小端 PCM 平滑度：平均相邻采样差 / 平均幅度。
     * 静音（全 0）→ 0；正常音乐 → 0.05~0.3；随机字节 → ~1.0。
     */
    private fun pcmScore(pcm: ByteArray): Double {
        val n = pcm.size / 2
        if (n < 2) return Double.MAX_VALUE
        var sum = 0.0
        var delta = 0.0
        var prev = ((pcm[1].toInt() shl 8) or (pcm[0].toInt() and 0xff)).toShort().toInt()
        var i = 1
        while (i < n) {
            val idx = i * 2
            val s = ((pcm[idx + 1].toInt() shl 8) or (pcm[idx].toInt() and 0xff)).toShort().toInt()
            sum += kotlin.math.abs(s)
            delta += kotlin.math.abs(s - prev)
            prev = s
            i++
        }
        return delta / (sum + 64.0 * (n - 1))
    }

    private fun onControl(id: Int) {
        when (id) {
            MSG_MEDIA_PAUSE, MSG_NAVI_TTS_END, MSG_VR_AUDIO_STOP -> pause()
            MSG_MEDIA_RESUME_PLAY -> resume()
            MSG_MEDIA_STOP, MSG_VR_AUDIO_INTERRUPT -> stopAndFlush()
            MSG_MEDIA_SEEK_TO -> flush()
            else -> CpLog.i(tag, "control 0x" + Integer.toHexString(id) + " (ignored)")
        }
    }

    // ---------------------------------------------------------------- 播放

    private fun startWriter() {
        if (writer != null) {
            return
        }
        val w = Thread({
            while (running) {
                val data = try {
                    queue.poll(300, TimeUnit.MILLISECONDS)
                } catch (e: InterruptedException) {
                    break
                }
                if (data == null) {
                    if (playing && queue.isEmpty()) {
                        // 静音时段：保持 track 开着，别频繁 pause/play
                        continue
                    }
                    continue
                }
                val t = track ?: continue
                try {
                    if (!playing) {
                        t.play()
                        playing = true
                    }
                    var off = 0
                    var retries = 0
                    while (off < data.size && running) {
                        val n = t.write(data, off, data.size - off)
                        if (n > 0) {
                            off += n
                            retries = 0
                            continue
                        }
                        if (n < 0) {
                            // 负数 = 播放器失效（track 被释放/设备切换），丢掉这块、重建 track
                            CpLog.w(tag, "AudioTrack.write failed " + n + " (state=" + t.playState
                                    + "), dropping packet and rebuilding track")
                            rebuildTrack()
                            break
                        }
                        // 0 = 这次一个字节都没进去（缓冲满/播放器忙）：小睡后重试，绝不丢掉半包
                        if (++retries == 1) {
                            CpLog.w(tag, "AudioTrack.write 0 at off=" + off + "/" + data.size
                                    + " state=" + t.playState + ", retrying")
                            stalls.incrementAndGet()
                        }
                        if (retries > 400) {
                            CpLog.w(tag, "AudioTrack stalled 400x, dropping rest of packet ("
                                    + (data.size - off) + "B)")
                            dropped.incrementAndGet()
                            break
                        }
                        Thread.sleep(2)
                    }
                } catch (e: Throwable) {
                    CpLog.e(tag, "writer failed, rebuilding track", e)
                    rebuildTrack()
                }
            }
        }, "carlife-audio-" + channel.name)
        w.isDaemon = true
        writer = w
        w.start()
    }

    private fun pause() {
        synchronized(lock) {
            val t = track ?: return
            try {
                if (t.playState == AudioTrack.PLAYSTATE_PLAYING) {
                    t.pause()
                }
            } catch (ignored: Throwable) {
            }
            playing = false
        }
        CpLog.i(tag, "pause")
    }

    private fun resume() {
        val t = track ?: return
        try {
            t.play()
            playing = true
        } catch (e: Throwable) {
            CpLog.w(tag, "resume failed: " + e.message)
        }
        CpLog.i(tag, "resume")
    }

    private fun flush() {
        queue.clear()
        synchronized(lock) {
            try {
                track?.pause()
                track?.flush()
            } catch (ignored: Throwable) {
            }
            playing = false
        }
    }

    private fun stopAndFlush() {
        flush()
        CpLog.i(tag, "stop (packets=" + packets.get() + " bytes=" + bytes.get() + ")")
    }

    // ---------------------------------------------------------------- 焦点

    private fun requestFocusIfNeeded() {
        if (hasFocus) {
            return
        }
        val ctx = CarlifeAudioContext.get() ?: return
        val am = ctx.getSystemService(Context.AUDIO_SERVICE) as? AudioManager ?: return
        hasFocus = try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val attrs = AudioAttributes.Builder()
                    .setUsage(usage)
                    .setContentType(contentType)
                    .build()
                val req = AudioFocusRequest.Builder(AudioManager.AUDIOFOCUS_GAIN)
                    .setAudioAttributes(attrs)
                    .setOnAudioFocusChangeListener { }
                    .build()
                focusRequest = req
                am.requestAudioFocus(req) == AudioManager.AUDIOFOCUS_REQUEST_GRANTED
            } else {
                @Suppress("DEPRECATION")
                val res = am.requestAudioFocus(
                    null, AudioManager.STREAM_MUSIC, AudioManager.AUDIOFOCUS_GAIN
                )
                res == AudioManager.AUDIOFOCUS_REQUEST_GRANTED
            }
        } catch (e: Throwable) {
            CpLog.w(tag, "requestAudioFocus failed: " + e.message)
            false
        }
    }

    private fun abandonFocus() {
        if (!hasFocus) {
            return
        }
        hasFocus = false
        val ctx = CarlifeAudioContext.get() ?: return
        val am = ctx.getSystemService(Context.AUDIO_SERVICE) as? AudioManager ?: return
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                focusRequest?.let { am.abandonAudioFocusRequest(it) }
            } else {
                @Suppress("DEPRECATION")
                am.abandonAudioFocus(null)
            }
        } catch (ignored: Throwable) {
        }
    }

    // ---------------------------------------------------------------- 收尾

    /** 丢掉坏掉的 track，按当前参数重建一个（失败就等下一次 INIT）。 */
    private fun rebuildTrack() {
        synchronized(lock) { releaseTrackLocked() }
        playing = false
        applyParams(sampleRate, channels, bits)
    }

    private fun releaseTrackLocked() {
        val t = track ?: return
        track = null
        try {
            t.pause()
            t.flush()
            t.release()
        } catch (ignored: Throwable) {
        }
    }

    /** 保留实例，清状态（重连后重新来）。 */
    fun reset() {
        flush()
        synchronized(lock) { releaseTrackLocked() }
        crypto = 0
        loggedInit = 0
        packets.set(0)
        bytes.set(0)
        dropped.set(0)
    }

    /** 彻底停掉：断开播放线程、放焦点。 */
    fun release() {
        running = false
        val w = writer
        writer = null
        w?.interrupt()
        queue.clear()
        synchronized(lock) { releaseTrackLocked() }
        abandonFocus()
        CpLog.i(tag, "released (packets=" + packets.get() + " bytes=" + bytes.get()
                + " dropped=" + dropped.get() + ")")
    }

    /** 诊断用。 */
    fun stats(): String {
        return channel.name + " packets=" + packets.get() + " bytes=" + bytes.get() +
            " dropped=" + dropped.get() + " queue=" + queue.size + " track=" + (track != null)
    }

    companion object {
        /** 来自 Baidu CommonParams：音乐。 */
        const val MSG_MEDIA_INIT = 0x00030001
        const val MSG_MEDIA_STOP = 0x00030002
        const val MSG_MEDIA_PAUSE = 0x00030003
        const val MSG_MEDIA_RESUME_PLAY = 0x00030004
        const val MSG_MEDIA_SEEK_TO = 0x00030005
        const val MSG_MEDIA_DATA = 0x00030006

        /** 导航播报。 */
        const val MSG_NAVI_TTS_INIT = 0x00040001
        const val MSG_NAVI_TTS_END = 0x00040002
        const val MSG_NAVI_TTS_DATA = 0x00040003

        /** 语音助手。 */
        const val MSG_VR_AUDIO_INIT = 0x00050002
        const val MSG_VR_AUDIO_DATA = 0x00050003
        const val MSG_VR_AUDIO_STOP = 0x00050004
        const val MSG_VR_AUDIO_INTERRUPT = 0x00050006

        private fun hex(b: ByteArray, off: Int, len: Int): String {
            val sb = StringBuilder()
            var i = off
            val end = minOf(b.size, off + len)
            while (i < end) {
                sb.append(String.format("%02x", b[i]))
                i++
            }
            return sb.toString()
        }
    }
}

/** 给 AudioTrack 找 Context（Bridge 启动时塞一次）。 */
object CarlifeAudioContext {
    @Volatile
    private var ctx: Context? = null

    @JvmStatic
    fun set(c: Context) {
        ctx = c.applicationContext
    }

    @JvmStatic
    fun get(): Context? = ctx
}
