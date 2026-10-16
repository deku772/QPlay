package com.miauto.app;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.util.Log;
import android.view.MotionEvent;
import android.view.Surface;

import com.share.connect.WifiOwnerConfig;
import com.ucar.vehiclesdk.ICarConnectListener;
import com.ucar.vehiclesdk.ICarInitCallback;
import com.ucar.vehiclesdk.IPhoneDataListener;
import com.ucar.vehiclesdk.UCarAdapter;
import com.ucar.vehiclesdk.UCarCommon;
import com.ucar.vehiclesdk.UCarConfig;

import java.util.List;
import java.util.Random;

/**
 * MiAuto 车机端 ICCOA CarLink（小米 CarWith）SDK 生命周期管理器。
 *
 * <p>本类只管 SDK：初始化 / 广播 / 投屏 Surface / 回调转发。UI 与 BYD 输出通过
 * {@link Listener} 解耦（由 Activity 或 {@code IccoaNavigationBridge} 实现）。
 *
 * <p><b>★ init-once 状态机</b>：{@link UCarAdapter#init} 在 SDK 内部是「进程一次性」
 * （{@code sIsServiceInitialized} 守门）。重启只 {@code startAdvertise()}，绝不重复 init，
 * 否则 BLE 广播状态残留，手机扫不到、{@code onPinCode} 不再触发。
 * {@link #stop()} 断开但保留初始化标志。
 */
public class IccoaManager {

    private static final String TAG = "MiAuto/ICCOA";

    /** 事件回调。由 UI / 导航桥接实现。 */
    public interface Listener {
        void onLog(String msg);
        /** 已连接状态变化：0 断开 / 1 连接中 / 2 已连接 / 3 已建立 */
        void onConnectionState(int state);
        void onPinCode(String pinCode, String carDeviceName);
        void onCastStarted();
        /**
         * 连接失败。{@code errorCode} 见 {@code UCarConnectState.ErrorCode}：
         * 10003 无线建链失败 / 10004 USB 连接失败 / 10005 启动投屏失败 /
         * 10006 建链超时（鉴权通过后 10 秒内没建好） / 10007 用户确认超时。
         */
        default void onConnectFailed(int errorCode) { }
        /** 手机导航信息（POC-2 / BYD 仪表与 HUD 的数据源）。 */
        void onNavigation(UCarCommon.NavigationInfo info);
    }

    private final Context appCtx;
    private final Listener listener;
    private final Handler main = new Handler(Looper.getMainLooper());

    /**
     * 低端车机兜底：SDK 用扩展广播 API（startAdvertisingSet）发广播，部分老车机蓝牙芯片
     * 不支持该路径 —— 调用成功但射频无输出，手机永远扫不到。本广播器用传统 31 字节广播
     * 复刻同一份广播帧并行发出，并带来真实的失败错误码（诊断用）。
     */
    private final FallbackBleAdvertiser fallback;

    private UCarAdapter adapter = null;
    private Surface surface = null;

    /**
     * 投屏 Surface 的实际像素尺寸 —— UIBC 坐标映射的除数基准（见 {@link #sendTouch}）。
     * 0 表示尚未测量，此时退回协商用的 {@link #videoW}/{@link #videoH}。
     */
    private int displayW = 0, displayH = 0;

    /** 车机 ID（6 字节）：SDK 用它的十六进制串做广播字段，兜底广播要与之一致。 */
    private byte[] carIdBytes = null;

    /** {@link #tryStartCast()} 的重试预算（×500ms = 最长 10 秒）。 */
    private static final int CAST_RETRY_MAX = 20;
    private int castRetry = 0;

    // ---- 状态机 ----

    /**
     * SDK 的 {@code onConnectStateChanged} 真实语义：第二个参数是 {@code UCarConnectState.UCAR_DEVICE_*}
     * 状态码，第三个参数是附加信息（失败时是错误码）。
     */
    private static final int ST_DISCONNECTED = 1;
    private static final int ST_CONNECTED = 2;
    private static final int ST_CONNECT_FAILED = 3;
    private static final int ST_CAST_CONNECTED = 4;
    private static final int ST_CAST_DISCONNECTED = 5;
    /** 断开原因码：用户主动断开。 */
    private static final int DISCONNECT_BY_USER = 11;

    /** 兜底广播延后启动的时长：等 SDK 把本轮广播序列号写进 serial_num_prefs。 */
    private static final long FALLBACK_START_DELAY_MS = 800L;

    /**
     * 「SDK 迟迟没走到广播」的自救时限。
     *
     * <p>正常路径下兜底广播由 {@link #doAdvertise()} 顺带拉起，而 {@code doAdvertise()} 只在
     * {@code onInitSuccess} 之后才跑。可老车机上 SDK 初始化本身就可能出不来（原生库加载失败、
     * SecurityException、SDK 内部线程起不来…），一旦如此原实现**两条广播都不会发** —— 车机上
     * 表现为「App 能装能开，但手机永远发现不了车机」，且日志里除了 init 失败什么都没有。
     * 所以这里再加一道：启动后 5 秒仍未走到 {@code startAdvertise()}，就独立把兜底广播拉起来。
     *
     * <p>此时 SDK 没广播过，不存在「两条广播序列号不一致」的问题，镜像到的旧序列号反而是
     * 手机端记得的那一个会话号，安全。
     */
    private static final long EARLY_FALLBACK_MS = 5_000L;

    /** 协商中断自救时限（见 {@link #rescueRunnable}）。 */
    private static final long NEGOTIATION_RESCUE_MS = 90_000L;

    private volatile boolean sdkInitialized = false;
    private volatile boolean sdkReady = false;
    private volatile boolean castStarted = false;
    private volatile String lastPinCode = null;

    /** SDK 是否已经真正调用过 {@code startAdvertise()}（用于 {@link #EARLY_FALLBACK_MS} 自救判定）。 */
    private volatile boolean advertiseAttempted = false;

    /** 手机是否已进入协商（收到过任意连接进度）。看门狗据此避让，绝不在握手中途重播。 */
    private volatile boolean negotiating = false;

    /**
     * 最近一次连接阶段（SDK 的 phase，取值 10/20/.../100）与对端设备 ID —— 失败时用来指明
     * 「死在哪一步」。
     */
    private volatile int lastPhase = 0;
    private volatile String lastDeviceId = null;

    /** 会话结束后重新广播的延时：留出 SDK 内部收尾时间，避免与断连流程竞争。 */
    private static final long RE_ADVERTISE_DELAY_MS = 1200L;

    /**
     * 配对码自动刷新周期。
     *
     * <p>车机一直在广播并不足以把手机叫回来：BLE 广播帧内容不变时，手机端 CarWith 不会重新
     * 弹出配对界面。用户一旦关掉那个弹窗，之后就必须手动去 CarWith 里找车机才能重连。
     * 荣耀车联 / HiCar 的车机端做法是周期性重播，本常量即那个周期。
     */
    private static final long AUTO_REFRESH_INTERVAL_MS = 30_000L;

    /** 会话是否正在进行（手机连接中或已连接）。由连接回调维护，看门狗据此避让。 */
    private volatile boolean sessionActive = false;

    /**
     * 会话结束后的重新广播。
     *
     * <p>车机端必须一直可被发现：手机断开后若不再广播，用户就得手动重启 App 才能重连。
     * 重新广播时会清掉旧配对码，手机因此走一次全新配对并下发【新的】配对码 —— 这就是
     * 「断开后自动刷新链接码」。
     */
    private final Runnable reAdvertiseRunnable = () -> {
        if (sdkReady && adapter != null) {
            log("会话结束 → 重新广播（等待手机再次连接，届时下发新的配对码）");
            reAdvertise();
        }
    };

    private void scheduleReAdvertise() {
        main.removeCallbacks(reAdvertiseRunnable);
        main.postDelayed(reAdvertiseRunnable, RE_ADVERTISE_DELAY_MS);
    }

    /**
     * 配对码看门狗：每隔 {@link #AUTO_REFRESH_INTERVAL_MS} 检查一次，仍未连上就重播一次。
     *
     * <p>这是「刷新出来的新码没人来连，之后就再也不刷新」的解法 —— 那种情况下手机端弹窗
     * 已经关掉，车机只能靠重播把它重新叫出来，否则用户点开 CarWith 也发现不了车机。
     *
     * <p>避让规则：手机正在连接或已连上（{@link #sessionActive}）、或画面已经投出去
     * （{@code castStarted}）时一律跳过，绝不打断进行中的会话。新码下发时计时会重置，
     * 保证用户拿到完整的 30 秒去输入。
     */
    private final Runnable autoRefreshRunnable = () -> {
        if (!sdkReady || adapter == null) return;
        if (sessionActive || castStarted || negotiating) {
            log("自动刷新：会话进行中，跳过本轮");
            scheduleAutoRefresh();
            return;
        }
        log("★ 自动刷新：超过 " + (AUTO_REFRESH_INTERVAL_MS / 1000) + " 秒未连接 → 重播以重新触发手机弹窗");
        reAdvertise();
        scheduleAutoRefresh();
    };

    private void scheduleAutoRefresh() {
        main.removeCallbacks(autoRefreshRunnable);
        main.postDelayed(autoRefreshRunnable, AUTO_REFRESH_INTERVAL_MS);
    }

    private void cancelAutoRefresh() {
        main.removeCallbacks(autoRefreshRunnable);
    }

    /**
     * 协商自救计时器。
     *
     * <p>手机一旦开始握手（收到任意 {@code onConnectingProgress}），看门狗就不再重播 ——
     * 重播会换掉广播序列号，而序列号在 ICCOA 协议里就是「配对会话号」：变了手机端会当成
     * 另一个会话，正在进行的握手会被打断（这正是「手机端总是提示连接失败」的一个典型成因）。
     *
     * <p>但握手也可能无疾而终（既不成功、也不回调失败），所以留一条 90 秒的自救通道：
     * 确实一直没有结果，就重新广播一次，让用户能重来。
     */
    private final Runnable rescueRunnable = () -> {
        if (sessionActive || castStarted) {
            log("协商自救：已连上，跳过");
            return;
        }
        log("★ 协商中断自救：握手超过 " + (NEGOTIATION_RESCUE_MS / 1000) + " 秒无结果 → 重播一次");
        negotiating = false;
        reAdvertise();
    };

    private void armRescue() {
        main.removeCallbacks(rescueRunnable);
        main.postDelayed(rescueRunnable, NEGOTIATION_RESCUE_MS);
    }

    private void cancelRescue() {
        main.removeCallbacks(rescueRunnable);
    }

    // ---- 屏幕尺寸 ----
    private int screenW = 1920, screenH = 720, videoW = 1920, videoH = 720;

    public IccoaManager(Context ctx, Listener listener) {
        this.appCtx = ctx.getApplicationContext();
        this.listener = listener;
        this.fallback = new FallbackBleAdvertiser(this.appCtx, this::log);
    }

    public void setScreenSize(int w, int h) {
        screenW = w; screenH = h; videoW = w; videoH = h;
    }

    public String getLastPinCode() { return lastPinCode; }

    /**
     * Surface 就绪 / 变化（Activity 的 surfaceChanged 回调里调用）。
     *
     * <p>不带尺寸的旧签名保留：拿不到 View 尺寸时退回协商值（触摸映射可能与画面略有偏差）。
     */
    public void setSurface(Surface s) {
        setSurface(s, 0, 0);
    }

    /**
     * Surface 就绪 / 变化，并带上 **Surface 的实际像素尺寸**。
     *
     * <p>尺寸不是可有可无的：{@code startCast(surface, w, h)} 里的 w/h 只被 SDK 用于 UIBC
     * 坐标映射（{@code sourceX = x / w * sourceWidth}），而 SDK 内部的
     * {@code startCast} 根本不把 w/h 传给解码器（见 {@code CastManager#startCast}）。
     * 车机是「协商成横屏 1920x720、View 却按竖屏测量」这类不一致时，传错尺寸会让点击整体偏移、
     * 甚至只有屏幕左半边能点。所以这里优先用 Surface 的真实尺寸。
     */
    public void setSurface(Surface s, int viewW, int viewH) {
        this.surface = s;
        castRetry = 0;          // 新 Surface 到位，重试预算重置

        if (viewW > 0 && viewH > 0 && (viewW != displayW || viewH != displayH)) {
            boolean wasCasting = castStarted;
            log("投屏 Surface 尺寸 = " + viewW + "x" + viewH
                    + "（协商值 " + videoW + "x" + videoH + "）→ 触摸坐标按 Surface 实际尺寸映射");
            displayW = viewW;
            displayH = viewH;
            if (wasCasting) {
                // 旋转/尺寸变化把 Surface 从 SDK 脚下换掉了：重新绑定，否则画面与触摸都会错位。
                log("尺寸变化，重新绑定投屏 Surface");
                castStarted = false;
            }
        }
        tryStartCast();
    }

    // ==================================================================
    // 反向控制：车机屏幕触摸 → 手机（ICCOA 的 UIBC 通道）
    // ==================================================================

    /** 已成功回传的触摸动作数；日志节流用，避免拖拽时刷屏。 */
    private int touchSent = 0;
    /** 「被拒」的告警只打一次，避免每个 ACTION_MOVE 都刷一行。 */
    private boolean touchWarned = false;

    /**
     * 把车机屏幕上的触摸事件回传给手机（反向控制）。
     *
     * <p><b>为什么不用 SDK 自带的 {@code UCarSurfaceView}</b>：它的 {@code onTouchEvent} 末尾
     * 调用 {@code super.onTouchEvent()}，而 {@link android.view.SurfaceView} 非 clickable 时对
     * ACTION_DOWN 返回 false —— 手势不会被该 View 捕获，后续 MOVE/UP 根本收不到，于是「单点一下
     * 可能灵、拖拽/长按/滑动必失效」，手机端还会残留一根按下的手指。这里改成由投屏页的
     * OnTouchListener 返回 true 锁定整个手势，本方法只负责逐事件转发。
     *
     * <p><b>坐标语义</b>：{@code startCast(surface, w, h)} 传入的 w/h 就是 SDK 内部的 display
     * 尺寸基准（{@code UibcManager.setDisplayWidth/Height}），SDK 再用
     * {@code x / displayWidth * sourceWidth} 映射到手机屏幕。所以这里必须传 <b>View 内像素坐标</b>，
     * 且 startCast 传入的 w/h 要与该 View 的实际像素尺寸一致，否则点击会整体偏移。
     *
     * <p>事件动作原样透传 {@link MotionEvent#getAction()}（含多指的 pointer index 位），与 SDK
     * 官方 demo 的 {@code UCarSurfaceView} 保持一致，不擅自改成 {@code getActionMasked()}。
     *
     * @return true 表示已交给 SDK（不代表手机端已执行）
     */
    public boolean sendTouch(MotionEvent e) {
        if (e == null) return false;
        UCarAdapter a = adapter;
        if (a == null) return false;

        int count = e.getPointerCount();
        int[] trackID = new int[count];
        int[] x = new int[count];
        int[] y = new int[count];
        for (int i = 0; i < count; i++) {
            trackID[i] = e.getPointerId(i);
            x[i] = (int) e.getX(i);
            y[i] = (int) e.getY(i);
        }

        boolean ok;
        try {
            ok = a.sendTouchEvent(e.getAction(), count, trackID, x, y);
        } catch (Throwable t) {
            ok = false;
            log("触摸回传异常: " + t);
        }

        if (ok) {
            if (touchSent++ == 0) {
                log("✓ 触摸回传已接通 —— 车机屏幕可以直接操作手机（UIBC）");
            }
        } else if (!touchWarned) {
            touchWarned = true;
            log("✗ 触摸回传被 SDK 拒绝：需「投屏已启动 + 手机视频尺寸已知 + 加密已协商」。"
                    + "细节见 UibcManager 标签（encryption is not settled / source size haven't been initialized）");
        }
        return ok;
    }

    /** 触摸回传的成功计数（诊断页/日志用）。 */
    public int getTouchSentCount() { return touchSent; }

    /** 新会话开始时清零，好让「接通/被拒」各只打一次。 */
    private void resetTouchStats() {
        touchSent = 0;
        touchWarned = false;
    }

    /** 投屏是否已在跑 —— 触摸回传只有此时才有意义。 */
    public boolean isCasting() { return castStarted; }

    // ==================================================================
    // 主入口
    // ==================================================================

    /** 启动（或重启）投屏链路。权限由调用方（Activity）负责。 */
    public void start() {
        log("=== 启动（ICCOA CarWith · 低端车机加固版）===");
        log("环境：Android " + android.os.Build.VERSION.RELEASE
                + " (API " + android.os.Build.VERSION.SDK_INT + ")"
                + " ABI=" + java.util.Arrays.toString(android.os.Build.SUPPORTED_ABIS)
                + " 机型=" + android.os.Build.MANUFACTURER + " " + android.os.Build.MODEL);
        logNativeLibCheck();
        if (sdkInitialized && adapter != null) {
            log("重启：SDK 已初始化，仅重新广播");
            reAdvertise();
            return;
        }
        // ★ 兜底广播与 SDK 解耦：不管 SDK 初始化成不成功，5 秒后只要没走到 startAdvertise()
        //   就把兜底广播独立拉起来（见 EARLY_FALLBACK_MS 的说明）。
        advertiseAttempted = false;
        main.removeCallbacks(earlyFallbackRunnable);
        main.postDelayed(earlyFallbackRunnable, EARLY_FALLBACK_MS);
        UCarConfig config;
        try {
            config = buildConfig();
        } catch (Throwable t) {
            log("✗ 配置构造失败: " + t);
            return;
        }
        try {
            adapter = UCarAdapter.getInstance();
            adapter.registerCarConnectListener(connectListener);
            adapter.registerPhoneDataListener(phoneDataListener);
        } catch (Throwable t) {
            log("✗ getInstance/register 异常: " + t);
            return;
        }
        initSdk(config);
    }

    /**
     * 原生库自检 —— 只读，不改行为，纯粹为了让老车机上的失败原因一眼可见。
     *
     * <p>SDK 的解码器 {@code libovmsink.so} 与 USB 通道 {@code libusbio.so} **只编了 arm64-v8a**。
     * 32 位车机上这两个库不存在，SDK 初始化会失败，而失败点在 SDK 内部线程里、异常可能被吞掉，
     * 车机上就只看到「App 正常打开、配对码不出现、手机扫不到」。这里提前把结论写进日志。
     */
    private void logNativeLibCheck() {
        try {
            String nativeDir = appCtx.getApplicationInfo().nativeLibraryDir;
            java.io.File dir = nativeDir == null ? null : new java.io.File(nativeDir);
            String[] names = dir == null ? null : dir.list();
            int count = names == null ? 0 : names.length;
            boolean sink = false, usbio = false;
            if (names != null) {
                for (String n : names) {
                    if ("libovmsink.so".equals(n)) sink = true;
                    else if ("libusbio.so".equals(n)) usbio = true;
                }
            }
            log("原生库自检：nativeLibraryDir 内 " + count + " 个 .so，"
                    + "libovmsink.so=" + (sink ? "有" : "缺") + " libusbio.so=" + (usbio ? "有" : "缺"));
            if (!sink) {
                log("✗✗ 缺 libovmsink.so —— 本机装载的是 32 位/非 arm64 包（或安装时被裁掉了 arm64 原生库）。"
                        + "SDK 初始化必然失败，投屏走不通；BLE 发现仍可靠兜底广播。");
            }
        } catch (Throwable t) {
            log("原生库自检异常（忽略）: " + t);
        }
    }

    private void initSdk(UCarConfig config) {
        boolean posted;
        try {
            posted = adapter.init(appCtx, config, new ICarInitCallback() {
                @Override
                public void onInitSuccess() {
                    log("★ onInitSuccess()");
                    sdkReady = true;
                    sdkInitialized = true;   // ★ init-once 守门
                    enableUsbTransport();
                    main.post(() -> safe("doAdvertise", IccoaManager.this::doAdvertise));
                    main.post(IccoaManager.this::scheduleAutoRefresh);   // ★ 启动配对码看门狗
                }

                @Override
                public void onInitFailed(int errCode) {
                    log("✗ onInitFailed(" + errCode + ")"
                            + (errCode == 10001 ? " ← HandlerThread 启动失败" : ""));
                    // SDK 起不来 → 广播链路不能跟着哑掉，兜底广播照发。
                    startFallbackRescue("SDK 初始化失败 onInitFailed(" + errCode + ")");
                }
            });
        } catch (Throwable t) {
            // init() 里最可能是 UnsatisfiedLinkError（缺 arm64 原生库）或 SecurityException。
            log("✗ init() 抛异常: " + t);
            startFallbackRescue("SDK init 抛异常 " + t.getClass().getSimpleName());
            return;
        }
        if (!posted) {
            log("✗ init() 返回 false —— 任务未提交");
            startFallbackRescue("SDK init 未提交任务");
        }
    }

    /** 5 秒兜底：SDK 没走到 startAdvertise() 就独立拉起传统广播。 */
    private final Runnable earlyFallbackRunnable =
            () -> startFallbackRescue("SDK 5 秒内未走到 startAdvertise()");

    /**
     * 独立拉起兜底广播（不依赖 SDK 状态）。
     *
     * <p>三种触发：SDK 初始化失败 / init 抛异常 / 5 秒内没广播。都意味着「SDK 这条路发不出
     * 广播」，此时车机唯一被手机发现的机会就是这条传统广播。
     */
    private void startFallbackRescue(String reason) {
        if (fallback.isRunning()) {
            log("兜底广播已在运行，忽略自救（" + reason + "）");
            return;
        }
        if (advertiseAttempted) {
            log("SDK 已走到 startAdvertise()，无需自救（" + reason + "）");
            return;
        }
        log("★ 启动兜底广播自救： " + reason);
        if (carIdBytes == null || carIdBytes.length != 6) {
            byte[] id = new byte[6];
            new Random().nextBytes(id);
            carIdBytes = id;
            log("! 自救时 carId 不可用，临时随机一个（手机端会当成陌生车机，需重新配对）");
        }
        startFallback();
    }

    /**
     * 重播：先停旧广播，再启新广播。
     *
     * <p><b>必须先 {@code stopAdvertise()}</b> —— 对一条已经在广播中的链路重复调用
     * {@code startAdvertise()} 会被 SDK 直接忽略，广播帧内容不变，手机端因此不会重新发现
     * 车机、也就不会重新弹窗。只有「停-启」才是一次真正的重播。
     */
    private void reAdvertise() {
        if (adapter == null) return;
        try {
            adapter.registerCarConnectListener(connectListener);
            adapter.registerPhoneDataListener(phoneDataListener);
        } catch (Throwable t) {
            log("reAdvertise 重新注册异常: " + t);
        }
        try { adapter.stopAdvertise(); } catch (Throwable t) { log("stopAdvertise(重播前) 异常: " + t); }
        main.removeCallbacks(fallbackStartRunnable);
        main.removeCallbacks(earlyFallbackRunnable);
        fallback.stop();   // 兜底广播同样「停-启」，否则广播帧不变手机不会重新弹窗
        sdkReady = true;
        castStarted = false;
        castRetry = 0;
        lastPinCode = null;
        negotiating = false;
        lastPhase = 0;
        resetTouchStats();
        cancelRescue();
        doAdvertise();
    }

    /**
     * 用户主动「刷新配对码」：立刻重播一次，不必等看门狗的 30 秒周期。
     *
     * <p>与自动刷新走同一条路径，重播后看门狗重新计时。
     */
    public void refreshPairing() {
        log("=== 手动刷新配对码 ===");
        if (!sdkReady || adapter == null) {
            log("刷新失败：SDK 尚未就绪");
            return;
        }
        reAdvertise();
        scheduleAutoRefresh();
    }

    public void stop() {
        log("=== 停止 ===");
        main.removeCallbacks(fallbackStartRunnable);
        main.removeCallbacks(earlyFallbackRunnable);
        fallback.stop();
        if (adapter != null) {
            try { adapter.pauseCast(); } catch (Throwable t) { log("pauseCast 异常: " + t); }
            try { adapter.disconnect(); } catch (Throwable t) { log("disconnect 异常: " + t); }
            try { adapter.stopAdvertise(); } catch (Throwable t) { log("stopAdvertise 异常: " + t); }
            try {
                adapter.unregisterCarConnectListener(connectListener);
                adapter.unregisterPhoneDataListener(phoneDataListener);
            } catch (Throwable ignored) { }
        }
        main.removeCallbacks(reAdvertiseRunnable);
        cancelAutoRefresh();
        cancelRescue();
        sessionActive = false;
        castStarted = false;
        negotiating = false;
        sdkReady = false;
        lastPinCode = null;
        resetTouchStats();
        // 保留 sdkInitialized —— init() 进程一次性，重启只走 reAdvertise()。
    }

    /**
     * 仅断开当前会话（用户主动点「断开」），保持广播 —— 手机可立即重新连接。
     *
     * <p>与 {@link #stop()} 的区别：{@code stop()} 会停掉广播（相当于彻底关机位），
     * 本方法只拆会话，车机仍可被发现。
     */
    public void disconnectSession() {
        log("=== 断开当前会话（保持广播）===");
        if (adapter != null) {
            try { adapter.pauseCast(); } catch (Throwable t) { log("pauseCast 异常: " + t); }
            try { adapter.disconnect(); } catch (Throwable t) { log("disconnect 异常: " + t); }
        }
        sessionActive = false;
        castStarted = false;
        lastPinCode = null;
        scheduleReAdvertise();
        scheduleAutoRefresh();
    }

    // ==================================================================
    // 广播 / 投屏
    // ==================================================================

    private void doAdvertise() {
        if (adapter == null) return;
        advertiseAttempted = true;                 // 自救计时器从此不再触发
        main.removeCallbacks(earlyFallbackRunnable);
        boolean ok = adapter.startAdvertise();
        log((ok ? "✓ " : "✗ ") + "startAdvertise() = " + ok);
        // ★ 低端车机兜底：SDK 走扩展广播，老芯片可能「成功但无声」。并行再发一条传统广播，
        //   帧内容与 SDK 完全一致。
        //   延后 800ms：SDK 是在 startAdvertise() 的 worker 线程里生成广播序列号并写入
        //   serial_num_prefs 的，兜底广播必须读到同一个序列号。序列号在 ICCOA 里是「配对
        //   会话号」，两条广播序列号不一致时，手机端会把同一台车看成两个会话并反复重置配对。
        main.removeCallbacks(fallbackStartRunnable);
        main.postDelayed(fallbackStartRunnable, FALLBACK_START_DELAY_MS);
        tryStartCast();
    }

    /** 兜底广播的启动动作（延后执行，见 {@link #doAdvertise()}）。 */
    private final Runnable fallbackStartRunnable = this::startFallback;

    private void startFallback() {
        fallback.start(carIdBytes);
    }

    /**
     * 启用 USB（AOA）有线通道。
     *
     * <p>SDK 自带 USB 有线连接能力（{@code enableUsbDeviceDetection}），但 MiAuto 从没打开过它。
     * 对蓝牙栈老旧、BLE 广播发不出去的车机，有线是唯一稳的路径：手机插车机 USB 数据口即可，
     * 完全绕开 BLE 发现。SDK 内部会自己处理 AOA 模式切换与鉴权（PIN 由 carId 派生）。
     */
    private void enableUsbTransport() {
        if (adapter == null) return;
        try {
            adapter.enableUsbDeviceDetection(true);
            log("✓ 已启用 USB 有线通道（enableUsbDeviceDetection(true)）：插上数据线即可尝试连接");
        } catch (Throwable t) {
            log("✗ enableUsbDeviceDetection 失败: " + t);
        }
    }

    /**
     * 尝试起投。
     *
     * <p>重试有上限：停车待机页没有 Surface，无上限重试会变成一个永不停止的 500ms 定时器
     * （待机页常驻，等于白耗电）。Surface 稍后就绪的常见情形由 {@link #setSurface} 兜底，
     * 这里的十秒预算只用于「Surface 已设但尚未 valid」的短暂窗口。
     */
    private void tryStartCast() {
        if (!sdkReady || castStarted || adapter == null) return;
        Surface s = surface;
        if (s == null || !s.isValid()) {
            if (castRetry < CAST_RETRY_MAX) {
                castRetry++;
                main.postDelayed(this::tryStartCast, 500);
            }
            return;
        }
        castRetry = 0;
        // UIBC 坐标的除数基准：优先用 Surface 实际尺寸（见 setSurface 的说明）。
        int dw = displayW > 0 ? displayW : videoW;
        int dh = displayH > 0 ? displayH : videoH;
        boolean ok = adapter.startCast(s, dw, dh);
        castStarted = ok;
        log((ok ? "✓ " : "✗ ") + "startCast(" + dw + "x" + dh + ") = " + ok
                + (ok ? "（触摸映射基准 " + dw + "x" + dh + "）" : ""));
        if (ok) {
            main.post(listener::onCastStarted);
        }
    }

    // ==================================================================
    // SDK 回调
    // ==================================================================

    private final ICarConnectListener connectListener = new ICarConnectListener() {
        @Override
        public void onPinCode(String pinCode, String carDeviceName) {
            lastPinCode = pinCode;
            log("★ onPinCode pinCode=" + pinCode + " carDeviceName=" + carDeviceName);
            // 新码下发 → 看门狗重新计时，保证用户拿到完整的有效期去确认，不会刚出码就被重播顶掉。
            scheduleAutoRefresh();
            main.post(() -> listener.onPinCode(pinCode, carDeviceName));
        }

        /**
         * SDK 的真实签名语义是 {@code (deviceID, state, parameter)} —— <b>不是</b>「旧状态 → 新状态」。
         *
         * <p>{@code state} 取 {@code UCarConnectState.UCAR_DEVICE_*}：
         * 1 已断开（parameter==11 = 用户主动断开）、2 已连接、<b>3 连接失败（parameter = 错误码）</b>、
         * 4 投屏已连接、5 投屏已停止、6 手机回桌面、7 手机回前台。
         *
         * <p>旧代码按「旧/新状态」解读，把 {@code 3}（= 连接失败）当成「已建立」，于是手机端一报
         * 失败，车机这边反而认为连上了：错误码被丢弃、看门狗停摆、兜底广播被关掉 —— 之后手机
         * 再也连不上，表现就是「手机端总是提示连接失败」。
         */
        @Override
        public void onConnectStateChanged(String deviceID, int state, int param) {
            lastDeviceId = deviceID;
            log("onConnectStateChanged state=" + stateName(state) + " param=" + param + peerInfo());
            switch (state) {
                case ST_CONNECTED:
                case ST_CAST_CONNECTED:
                    // 真连上了：撤销待执行的重新广播，免得刚连上就被重播打断。
                    sessionActive = true;
                    negotiating = false;
                    cancelRescue();
                    main.removeCallbacks(reAdvertiseRunnable);
                    break;

                case ST_CONNECT_FAILED:
                    // 失败：如实记录错误码 + 死在哪一步，然后安排重播让手机能重试。
                    log("✗✗ 连接失败：错误码 " + param + "（" + errorName(param) + "）"
                            + "；中止于阶段 " + lastPhaseName() + "；稍后自动重播供手机重试");
                    sessionActive = false;
                    castStarted = false;
                    negotiating = false;
                    lastPinCode = null;
                    cancelRescue();
                    scheduleReAdvertise();
                    scheduleAutoRefresh();
                    final int code = param;
                    main.post(() -> listener.onConnectFailed(code));
                    break;

                case ST_DISCONNECTED:
                case ST_CAST_DISCONNECTED:
                    // 会话结束（含手机自己退出投屏）。清掉过期配对码并延时重播：手机端 CarWith
                    // 会重新发现车机、触发一次全新配对（新的 onPinCode）。
                    sessionActive = false;
                    castStarted = false;
                    negotiating = false;
                    lastPinCode = null;
                    cancelRescue();
                    if (param == DISCONNECT_BY_USER) log("（断开原因：用户主动断开）");
                    scheduleReAdvertise();
                    scheduleAutoRefresh();
                    break;

                default:
                    // 6/7 = 手机回桌面 / 回前台，会话本身没变，不动状态机。
                    break;
            }
            final int st = state;
            main.post(() -> listener.onConnectionState(st));
        }

        @Override
        public void onConnectingProgress(String phoneId, int progress) {
            lastPhase = progress;
            log("onConnectingProgress phase=" + progress + "（" + phaseName(progress) + "）");
            if (progress >= 10 && !sessionActive) {
                // 手机已经找到我们、正在握手：让看门狗避开，并启动 90 秒自救计时。
                negotiating = true;
                armRescue();
            }
        }

        @Override
        public void onReconfigureWifiInfo(WifiOwnerConfig config) {
            log("onReconfigureWifiInfo ssid=" + (config == null ? "?" : config.getSsid()));
        }

        @Override
        public void onRethinkBluetoothConnect(boolean rethink) {
            log("onRethinkBluetoothConnect=" + rethink);
        }

        @Override
        public UCarCommon.WorkMode onSelectWorkMode(String deviceID, UCarCommon.WorkMode supported) {
            UCarCommon.WorkMode chosen;
            if (supported == null) {
                chosen = UCarCommon.WorkMode.NONE;
            } else if (supported.isSupportAppWindowCast()) {
                chosen = UCarCommon.WorkMode.APP_WINDOW_CAST;
            } else if (supported.isSupportAppFullScreenCast()) {
                chosen = UCarCommon.WorkMode.APP_FULLSCREEN_CAST;
            } else if (supported.isSupportNormalCast()) {
                chosen = UCarCommon.WorkMode.NORMAL_CAST;
            } else if (supported.isSupportDataTransfer()) {
                chosen = UCarCommon.WorkMode.DATA_TRANSFER;
            } else {
                chosen = UCarCommon.WorkMode.NONE;
            }
            log("onSelectWorkMode 手机支持=" + workModeName(supported)
                    + " → 车机选择=" + workModeName(chosen));
            return chosen;
        }
    };

    private final IPhoneDataListener phoneDataListener = new IPhoneDataListener() {
        @Override
        public void onNavigationInfoReceived(String phoneId, UCarCommon.NavigationInfo info) {
            listener.onNavigation(info);
        }

        @Override public void onMusicInfoReceived(String phoneId, UCarCommon.MusicInfo info) { }
        @Override public void onCallInfoReceived(String phoneId, UCarCommon.CallInfo info) { }
        @Override public void onPhoneStateInfoReceived(String phoneId, UCarCommon.PhoneStateInfo info) { }
        @Override public void onPOIReceived(String phoneId, UCarCommon.POIAddress poi) { }
        @Override public void onAudioFocusChanged(UCarCommon.AudioType type, int focus) { }

        @Override
        @SuppressWarnings("rawtypes")
        public void onAppListStateChanged(String phoneId, List list, UCarCommon.AppListState state) { }

        @Override
        public void onAppStateChanged(String phoneId, int state, boolean flag,
                                      int a, int b, UCarCommon.AppState appState) { }

        @Override
        public UCarCommon.AudioAttributes getAudioAttributesByType(UCarCommon.AudioType type) {
            return null;
        }
    };

    // ==================================================================
    // 配置构造（SDK 硬校验，越界即抛）
    // ==================================================================

    private UCarConfig buildConfig() {
        byte[] carId = generateCarId();
        if (carId == null || carId.length != 6) {
            carId = new byte[6];
            new Random().nextBytes(carId);
            log("! carId 长度异常，强制随机 6 字节");
        }
        carIdBytes = carId;   // 兜底广播要与 SDK 用同一个 carId
        android.util.DisplayMetrics dm = appCtx.getResources().getDisplayMetrics();
        int densityDpi = dm.densityDpi;
        int dpi = clamp(320, 120, 640);
        int realDpi = clamp(densityDpi, 120, 640);
        int fps = clamp(60, 15, 60);
        int sw = Math.max(1, screenW), sh = Math.max(1, screenH);
        int vw = Math.max(1, videoW), vh = Math.max(1, videoH);

        UCarCommon.WorkMode workMode = new UCarCommon.WorkMode.Builder()
                .setSupportNormalCast(true)
                .setSupportAppFullScreenCast(false)
                .setSupportAppWindowCast(false)
                .build();

        String transport = transportMode();
        boolean supportP2p = !"ap".equals(transport);
        boolean supportSoftAp = !"p2p".equals(transport);
        log("建链方式：transport=" + transport + "（supportP2P=" + supportP2p
                + " supportSoftAP=" + supportSoftAp + "）");

        return new UCarConfig.Builder()
                .setCarBrMac(carId)                  // 必须恰好 6 字节
                .setDpi(dpi)                         // 120..640
                .setRealDpi(realDpi)                 // 120..640
                .setFps(fps)                         // 15..60
                .setScreenWidth(sw)
                .setScreenHeight(sh)
                .setVideoDisplayWidth(vw)
                .setVideoDisplayHeight(vh)
                .setSupportP2P(supportP2p)
                .setSupportSoftAP(supportSoftAp)
                .setSupportCamera(false)
                .setSupportHevc(false)
                .setSupportMic(true)
                .setUseCustomAudioRecord(false)
                .setSupportStereoRecord(false)
                .setSupportLowLatencyDecodingMode(false)
                .setSupportPOINav(false)
                .setCcdFilePath("ccd.data")
                .setSupportedWorkModes(workMode)
                .build();
    }

    private static int clamp(int v, int lo, int hi) {
        return v < lo ? lo : (v > hi ? hi : v);
    }

    /** 建链方式偏好的存储位置（键 {@code transport}，取值 p2p / ap / both）。 */
    private static final String PREF_FILE = "mi_auto_lowend";
    private static final String PREF_TRANSPORT = "transport";

    /**
     * 建链方式：{@code p2p}（默认）/ {@code ap} / {@code both}。
     *
     * <p><b>默认只用 Wi-Fi P2P</b>：SDK 的 SoftAP 分支是靠反射调 {@code WifiManager
     * .setWifiApConfiguration} / {@code ConnectivityManager.startTethering} 这类系统 API
     * 建热点的，普通签名应用没有权限，失败后手机连不上车机热点，报「连接失败，请尝试重新
     * 开启手机 WLAN」。P2P 组网普通应用即可完成，兼容性最好；SDK 里也有「手机要 AP、车机只
     * 支持 P2P 时自动改用 P2P」的兜底分支。
     *
     * <p>要改成只用热点或两者都开：写一个偏好即可（见交付文档里的 adb 命令）。
     */
    private String transportMode() {
        try {
            String v = appCtx.getSharedPreferences(PREF_FILE, Context.MODE_PRIVATE)
                    .getString(PREF_TRANSPORT, "p2p");
            if ("ap".equals(v) || "both".equals(v) || "p2p".equals(v)) return v;
            log("! transport 取值非法（" + v + "），按 p2p 处理");
        } catch (Throwable ignored) {
        }
        return "p2p";
    }

    private byte[] generateCarId() {
        SharedPreferences prefs = appCtx.getSharedPreferences("car_id_prefs", Context.MODE_PRIVATE);
        String saved = prefs.getString("car_id_key", "");
        if (saved != null && !saved.isEmpty()) {
            try {
                byte[] cached = Base64.decode(saved, Base64.NO_WRAP);
                if (cached != null && cached.length == 6) return cached;
                log("carId 缓存长度≠6，作废重生成");
            } catch (Throwable t) {
                log("carId 缓存解码失败: " + t);
            }
        }
        byte[] raw = getBluetoothMac();
        if (raw == null || raw.length != 6) {
            raw = new byte[6];
            new Random().nextBytes(raw);
        }
        prefs.edit().putString("car_id_key", Base64.encodeToString(raw, Base64.NO_WRAP)).apply();
        return raw;
    }

    @android.annotation.SuppressLint("MissingPermission")
    private byte[] getBluetoothMac() {
        byte[] macBytes = new byte[6];
        try {
            android.bluetooth.BluetoothManager bm =
                    (android.bluetooth.BluetoothManager) appCtx.getSystemService(Context.BLUETOOTH_SERVICE);
            android.bluetooth.BluetoothAdapter a = (bm == null) ? null : bm.getAdapter();
            String mac = (a == null) ? null : a.getAddress();
            if (mac != null) {
                String[] seg = mac.split(":");
                if (seg.length == 6) {
                    for (int i = 0; i < 6; i++) macBytes[i] = (byte) Integer.parseInt(seg[i], 16);
                    return macBytes;
                }
            }
        } catch (Throwable t) {
            log("读蓝牙 MAC 被拒（缺 BLUETOOTH_CONNECT？）: " + t);
        }
        new Random().nextBytes(macBytes);
        return macBytes;
    }

    private void log(String msg) {
        Log.i(TAG, msg);
        try { listener.onLog(msg); } catch (Throwable ignored) { }
    }

    private void safe(String where, Runnable r) {
        try { r.run(); } catch (Throwable t) { log("!!! " + where + " 异常: " + t); }
    }

    /** SDK 连接状态码 → 名称。 */
    private static String stateName(int s) {
        switch (s) {
            case ST_DISCONNECTED: return "DISCONNECTED(1)";
            case ST_CONNECTED: return "CONNECTED(2)";
            case ST_CONNECT_FAILED: return "CONNECT_FAILED(3)";
            case ST_CAST_CONNECTED: return "CAST_CONNECTED(4)";
            case ST_CAST_DISCONNECTED: return "CAST_DISCONNECTED(5)";
            case 6: return "PHONE_GO_HOME(6)";
            case 7: return "PHONE_BACK_FOREGROUND(7)";
            default: return "STATE_" + s;
        }
    }

    /** 错误码 → 人话（UCarConnectState.ErrorCode）。这是判断「为什么连不上」的关键信息。 */
    private static String errorName(int code) {
        switch (code) {
            case 10001: return "SDK 初始化失败 ERROR_INIT_FAILED";
            case 10002: return "参数非法 ERROR_INVALID_PARAMETER";
            case 10003: return "无线建链失败 ERROR_WIRELESS_CONNECT_FAILED —— Wi-Fi P2P/热点没建成或手机没连上";
            case 10004: return "USB 连接失败 ERROR_USB_CONNECT_FAILED";
            case 10005: return "启动投屏失败 ERROR_START_CAST_FAILED —— 车机侧 startCast 失败（Surface/编解码）";
            case 10006: return "建链超时 ERROR_CONNECT_TIMEOUT —— 鉴权通过后 10 秒内没建好链路";
            case 10007: return "用户确认超时 ERROR_USER_INTERVENTION_TIMEOUT —— 手机端迟迟没确认";
            case 10008: return "连接内部错误 ERROR_CONNECT_INNER_FAILED";
            default: return "未知错误码";
        }
    }

    /**
     * 连接阶段（SDK 的 {@code onConnectingProgress} 给的是 phase，取值 10..100）→ 人话。
     * 搞清「死在哪一阶段」比错误码更直观（映射见 SDK 的 UCarAdapter.sProgressMap）。
     */
    private static String phaseName(int phase) {
        switch (phase) {
            case 10: return "收到手机信息 → 开始建 Wi-Fi";
            case 20: return "Wi-Fi 直连组/热点已建立（或 USB 已就绪）";
            case 30: return "服务端地址已下发";
            case 40: return "Wi-Fi 已连上手机（或 USB 网络就绪）";
            case 50: return "收到手机密钥协商（校验配对码）";
            case 60: return "鉴权通过";
            case 70: return "收到手机 IP 与工作模式";
            case 80: return "数据通道已建立";
            case 90: return "投屏会话已就绪（WFD sink ready）";
            case 100: return "连接完成";
            default: return "未知阶段";
        }
    }

    private String lastPhaseName() {
        int p = lastPhase;
        return p <= 0 ? "尚未开始（手机还没发来任何进度）" : ("phase " + p + " " + phaseName(p));
    }

    /** 工作模式可读名（避免只打出一个对象哈希）。 */
    private static String workModeName(UCarCommon.WorkMode m) {
        if (m == null) return "null";
        StringBuilder sb = new StringBuilder();
        if (m.isSupportNormalCast()) sb.append("NORMAL_CAST ");
        if (m.isSupportAppFullScreenCast()) sb.append("APP_FULLSCREEN_CAST ");
        if (m.isSupportAppWindowCast()) sb.append("APP_WINDOW_CAST ");
        if (m.isSupportDataTransfer()) sb.append("DATA_TRANSFER ");
        return sb.length() == 0 ? ("无可用模式(" + m.toInt() + ")") : sb.toString().trim();
    }

    /** 失败时附带对端与链路信息：通道类型（P2P/SoftAP/USB）+ 当前握手阶段。 */
    private String peerInfo() {
        if (adapter == null) return "";
        try {
            String dev = lastDeviceId == null ? "" : lastDeviceId;
            return " / 通道=" + connectTypeName(adapter.getConnectType(dev))
                    + " / phase=" + adapter.getCurrentConnectPhase();
        } catch (Throwable t) {
            return "";
        }
    }

    /** UCarConnectState.ConnectType：1 Wi-Fi P2P / 2 USB / 3 SoftAP。 */
    private static String connectTypeName(int type) {
        switch (type) {
            case 1: return "Wi-Fi P2P(1)";
            case 2: return "USB(2)";
            case 3: return "SoftAP(3)";
            default: return "未知(" + type + ")";
        }
    }
}
