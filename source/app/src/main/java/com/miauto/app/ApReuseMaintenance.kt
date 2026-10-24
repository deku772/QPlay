package com.miauto.app

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Handler
import android.os.Looper
import java.util.concurrent.Executors
import java.util.concurrent.atomic.AtomicBoolean

/**
 * AP 复用的注入维护层（方案 G4 / D-A3'）—— IccoaManager 与注入器之间的常驻桥。
 *
 * <p><b>职责</b>（全部后台串行，绝不阻塞主线程）：
 * <ol>
 *   <li><b>建链前注入</b>：`IccoaManager.start()` 时 prime 一次 —— flag+transport 门卫通过
 *       才 bind SDK 服务（flag 关时零副作用，不 bind），把手填凭据注入
 *       `mSsid/mPassphrase/mChannel/mIsSystemApEnabled`；</li>
 *   <li><b>热点状态跟随</b>：监听 `WIFI_AP_STATE_CHANGED`，state=13（已开启）防抖重注入、
 *       state=11（已关闭）作废补偿代次 —— SDK 自己的接收器此时会清空全部注入字段
 *       （反编译 67 行），重注入必须挂在「重新开启」上；</li>
 *   <li><b>tether 网口就绪补地址</b>：`TETHER_STATE_CHANGED` 时重注入，把
 *       `mIpAddress/mMac` 补齐（SDK 只在自己的广播里填，用户先开热点时序下永远为 null）；</li>
 *   <li><b>路径二补偿</b>：手机协商开始后按 1s/2.5s/5s 三次尝试 —— 若 SDK 的 reuse 没命中
 *       （手填名 ≠ 手机请求名）且 `mIsApCreated=false`，直接跑注入的 notifier 把凭据推给手机。
 *       会话建立后不再补偿（能建链说明凭据已到）；</li>
 *   <li><b>诊断埋点</b>（G5）：结构化日志，凭据只出 SSID 尾 4 位 + 密码长度，永不落全值。</li>
 * </ol>
 *
 * <p><b>为什么补偿走「代次（generation）」</b>：断连、热点关闭、新一轮 prime 都应让进行中的
 * 补偿序列作废，否则会把上一轮的凭据推给下一台手机。代次在单线程 executor 上单调递增，
 * 每次延迟任务携带发起时的代次，执行前校验。
 */
class ApReuseMaintenance(
    private val context: Context,
    // 用 Consumer 而非 Kotlin 函数类型：IccoaManager（Java）用 this::log 传入，void 返回
    // 只匹配 Consumer.accept，匹配不了要求返回 kotlin.Unit 的 (String) -> Unit。
    private val log: java.util.function.Consumer<String>,
) {

    private val executor = Executors.newSingleThreadExecutor { r ->
        Thread(r, "ApReuseMaintenance").apply { isDaemon = true }
    }
    private val main = Handler(Looper.getMainLooper())
    private val receiverRegistered = AtomicBoolean(false)

    /** 注入器与 backend 懒建：flag 关闭的进程连 bindService 都不该发生。 */
    @Volatile private var injector: ApServiceInjector? = null
    @Volatile private var backend: IccoaWifiApBackend? = null

    /** 补偿代次（仅 executor 线程读写）。 */
    private var generation = 0L

    // ---- G5 埋点计数（诊断报表可见） ----
    @Volatile var primeCount = 0L; private set
    @Volatile var injectSuccessCount = 0L; private set
    @Volatile var injectFailCount = 0L; private set
    @Volatile var compensateCount = 0L; private set

    private val receiver = object : BroadcastReceiver() {
        override fun onReceive(ctx: Context, intent: Intent) {
            when (intent.action) {
                CarHotspotStatus.STICKY_ACTION -> {
                    val raw = intent.getIntExtra(CarHotspotStatus.STICKY_EXTRA, -1)
                    when (raw) {
                        CarHotspotStatus.RAW_ENABLED ->
                            // 防抖 800ms：开热点瞬间 SDK 接收器也在跑，让它先清场我们再写入。
                            main.postDelayed({ prime("热点已开启(state=13) 重注入") }, REINJECT_DEBOUNCE_MS)
                        CarHotspotStatus.RAW_DISABLED -> {
                            executor.execute {
                                generation++
                                log.accept("[ApReuse] 热点已关闭(state=11)：代次作废（SDK 同时清空注入字段）")
                            }
                        }
                    }
                }
                "android.net.conn.TETHER_STATE_CHANGED" -> {
                    // 网口就绪 → 补 mIpAddress/mMac。SDK 自己也会在这条广播上走原生通知链
                    // （mSsid 非空时），我们只负责把地址字段补齐，通知交给 SDK。
                    executor.execute { primeLocked("tether 网口就绪 补地址", allowCompensation = false) }
                }
            }
        }
    }

    /** `IccoaManager.start()` 调用：注册广播 + 首次 prime。可重复调用（幂等）。 */
    fun onManagerStart() {
        if (receiverRegistered.compareAndSet(false, true)) {
            val filter = IntentFilter().apply {
                addAction(CarHotspotStatus.STICKY_ACTION)
                addAction("android.net.conn.TETHER_STATE_CHANGED")
            }
            runCatching { context.applicationContext.registerReceiver(receiver, filter) }
                .onFailure { log.accept("! [ApReuse] 注册热点广播失败：$it") }
        }
        prime("app 启动/重启 建链前注入")
    }

    /** 手机开始协商（onConnectingProgress ≥ 10）：安排路径二补偿序列。 */
    fun onNegotiationStart() {
        executor.execute {
            generation++
            val gen = generation
            for (delay in COMPENSATION_DELAYS_MS) {
                main.postDelayed({
                    executor.execute { compensateLocked(gen) }
                }, delay)
            }
            log.accept("[ApReuse] 协商开始 → 安排 ${COMPENSATION_DELAYS_MS.size} 次补偿窗口 " +
                    "(延迟 ${COMPENSATION_DELAYS_MS.joinToString("/")}ms, 代次=$gen)")
        }
    }

    /**
     * 协商预检（phase=10 钩子，G8b）。
     *
     * G8 原设计（主线程同步覆写 ShareLinkService + WifiApService）实测两个死结：
     *  1. onConnectingProgress 回调在主线程 —— bind 的 latch 等待在主线程被防死锁保护拒绝；
     *  2. 回调时序比 SDK BLE 线程的 createSoftAp 晚约 5ms —— 同步覆写永远赶不上当次判定。
     *
     * G8b 改走官方通道：actualSsid 由 `UCarConfig.setWifiSsid/setWifiPassword`（buildConfig，
     * init 时）经 `open()` 直通 —— 本钩子退化为**异步**确保注入（prime 曾因网口未就绪降级时，
     * 此刻网口多半已就绪），绝不阻塞主线程；错过当次判定由补偿窗与下一次自动重播兜住。
     * 门卫不过时完全静默；任何异常只降级，绝不向上抛。
     */
    fun preemptOnPhoneInfo() {
        if (!ApReuseGuard.isArmed(ApReusePrefs.flag(context), ApReusePrefs.transport(context))) return
        try {
            executor.execute { primeLocked("协商开始 补注入", allowCompensation = false) }
        } catch (t: Throwable) {
            log.accept("! [ApReuse] 协商预检失败（降级走补偿窗口）：$t")
        }
    }

    /** 通知里报真实信道：STA 频率 → 信道（镜像 SDK `getCurrentWifiFrequency` 口径）；取不到回退默认。 */
    private fun currentApChannel(): Int {
        val freq = try {
            val wm = context.applicationContext
                .getSystemService(android.content.Context.WIFI_SERVICE) as android.net.wifi.WifiManager
            wm.connectionInfo?.frequency ?: -1
        } catch (_: Throwable) {
            -1
        }
        val ch = ApServiceInjector.channelFromFrequency(freq)
        if (ch == 0) {
            log.accept("[ApReuse] STA 频率 $freq MHz 认不出信道 → 回退默认 ${ApReuseGuard.DEFAULT_CHANNEL}")
            return ApReuseGuard.DEFAULT_CHANNEL
        }
        return ch
    }

    /** 会话建立：只复查不补偿（能建链说明凭据已到或走了别的通道）。 */
    fun onSessionUp() {
        executor.execute {
            generation++
            val service = resolveServiceLocked() ?: return@execute
            val created = readApCreated(service)
            if (!ApReuseGuard.compensateOnSessionUp(created)) {
                log.accept("[ApReuse] 会话建立，mIsApCreated=true → 无需补偿")
            } else {
                log.accept("[ApReuse] 会话建立但 mIsApCreated=false（AP 凭据未通知过；" +
                        "若本次走的是 P2P/其它通道则属正常）")
            }
        }
    }

    /** 连接失败 / 断连：作废补偿序列（下一轮协商重新安排）。 */
    fun onSessionDown(reason: String) {
        executor.execute {
            generation++
            log.accept("[ApReuse] 会话结束（$reason）→ 补偿代次作废（=$generation）")
        }
    }

    // ---- internals（全部在 executor 线程执行；Locked 后缀示意，非锁） ----

    fun prime(reason: String) {
        executor.execute { primeLocked(reason, allowCompensation = false) }
    }

    private fun primeLocked(reason: String, allowCompensation: Boolean) {
        val flag = ApReusePrefs.flag(context)
        val transport = ApReusePrefs.transport(context)
        if (!ApReuseGuard.isArmed(flag, transport)) return   // 零副作用铁律：门卫不过连日志都不刷

        primeCount++
        val apState = CarHotspotStatus.probe(context)
        val ssid = ApReusePrefs.ssid(context)
        val password = ApReusePrefs.password(context)
        val injectorHealthy = resolveServiceLocked()?.let { injector?.selfCheck(it) == null } ?: false

        val decision = ApReusePolicy.decide(
            flag, transport, ApReuseGuard.mapState(apState), ssid, password, injectorHealthy
        )
        log.accept("[ApReuse] prime($reason)：state=$apState ssid=${ssid?.let { mask(it) }} " +
                "pwdLen=${password?.length ?: 0} healthy=$injectorHealthy → $decision " +
                "(prime=$primeCount ok=$injectSuccessCount fail=$injectFailCount)")

        if (decision != ApReusePolicy.Decision.REUSE) return

        val inj = injector ?: return
        val svc = resolveServiceLocked() ?: return
        if (readApCreated(svc) == true) {
            log.accept("[ApReuse] mIsApCreated=true（原生路径已通知过）→ 不覆写注入")
            return
        }
        val cfg = ApReuseConfig(ssid!!, password!!, currentApChannel())
        val result = inj.inject(svc, cfg)
        when (result) {
            is ApInjectResult.Injected -> injectSuccessCount++
            is ApInjectResult.Degraded -> injectFailCount++
        }
        log.accept("[ApReuse] 注入结果：$result")
    }

    private fun compensateLocked(gen: Long) {
        if (gen != generation) return   // 已被断连/热点关闭/新一轮作废
        val flag = ApReusePrefs.flag(context)
        val transport = ApReusePrefs.transport(context)
        if (!ApReuseGuard.isArmed(flag, transport)) return

        val inj = injector ?: return
        val svc = resolveServiceLocked() ?: return
        val apState = CarHotspotStatus.probe(context)
        val ssid = ApReusePrefs.ssid(context)
        val password = ApReusePrefs.password(context)
        val healthy = inj.selfCheck(svc) == null
        val decision = ApReusePolicy.decide(
            flag, transport, ApReuseGuard.mapState(apState), ssid, password, healthy
        )
        if (decision != ApReusePolicy.Decision.REUSE) {
            log.accept("[ApReuse] 补偿跳过：state=$apState decision=$decision (代次=$gen)")
            return
        }
        val created = readApCreated(svc)
        val notifier = runCatching {
            svc.javaClass.getDeclaredField(ApReuseRefs.F_AP_INFO_NOTIFIER).apply { isAccessible = true }
                .get(svc) as? Runnable
        }.getOrNull()
        if (!ApReuseGuard.shouldNotify(created, notifier != null)) {
            log.accept("[ApReuse] 补偿跳过：mIsApCreated=$created notifier=${notifier != null} (代次=$gen)")
            return
        }
        // G7 实证：prime 曾因网口未就绪降级 → notifier 没挂上 → 补偿全跳过。这里先补一次
        // 注入（此刻网口多半已就绪，顺带把地址填上），再跑通知。
        if (notifier == null) {
            val ssid2 = ApReusePrefs.ssid(context)
            val pwd2 = ApReusePrefs.password(context)
            if (ssid2 != null && pwd2 != null) {
                val r = inj.inject(svc, ApReuseConfig(ssid2, pwd2, currentApChannel()))
                if (r is ApInjectResult.Injected) injectSuccessCount++ else injectFailCount++
                log.accept("[ApReuse] 补偿前补注入：$r")
            }
        }
        val liveNotifier = runCatching {
            svc.javaClass.getDeclaredField(ApReuseRefs.F_AP_INFO_NOTIFIER).apply { isAccessible = true }
                .get(svc) as? Runnable
        }.getOrNull()
        if (liveNotifier == null) {
            log.accept("[ApReuse] 补偿放弃：补注入后 notifier 仍缺失 (代次=$gen)")
            return
        }
        liveNotifier.run()
        compensateCount++
        log.accept("[ApReuse] ★ 补偿 notifyOnApCreated 已执行 (第 $compensateCount 次, 代次=$gen) " +
                "ssid=${ssid?.let { mask(it) }} pwdLen=${password?.length ?: 0}")
    }

    /** 懒建 backend/injector 并解析出 WifiApService 外层实例；任何一步失败返回 null。 */
    @Synchronized
    private fun resolveServiceLocked(): Any? {
        if (injector == null) {
            val be = IccoaWifiApBackend(context) { msg -> log.accept(msg) }
            backend = be
            injector = ApServiceInjector(be, { msg -> log.accept(msg) })
        }
        val binder = backend!!.acquireBinder() ?: return null
        return injector!!.findOuterService(binder)
    }

    private fun readApCreated(service: Any): Boolean? = runCatching {
        service.javaClass.getDeclaredField(ApReuseRefs.F_IS_AP_CREATED).apply { isAccessible = true }
            .getBoolean(service)
    }.getOrNull()

    private fun mask(ssid: String): String = injector?.mask(ssid) ?: "****"

    private companion object {
        const val REINJECT_DEBOUNCE_MS = 800L
        val COMPENSATION_DELAYS_MS = listOf(1000L, 2500L, 5000L)
    }
}
