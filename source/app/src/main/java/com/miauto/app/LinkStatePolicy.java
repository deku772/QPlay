package com.miauto.app;

/**
 * 「断开之后要不要自己连回去」的纯判定。
 *
 * <p><b>背景</b>：SDK 的所有断开都走同一个回调 {@code onConnectStateChanged(deviceID, 1|5, param)}，
 * 但不能一律重播 —— 车机一重新广播，手机端 CarWith 就会把熟悉的车机自动连回来，用户点了「断开」
 * 却发现几秒后又连上了。反过来，网络抖动导致的断连又必须自动恢复。
 *
 * <p>所以判定拆成两条独立输入：
 * <ul>
 *   <li>{@code paused}：车机侧是否已进入「等用户点连接」的停机状态（用户手动断开时会置位）；</li>
 *   <li>{@code param}：SDK 给的断开原因，{@code 11 = DISCONNECT_BY_USER}（{@code UCarConnectState
 *       .DISCONNECT_BY_USER}）表示对端用户主动断开，属于「人的决定」，同样不该自动连回去。</li>
 * </ul>
 * 其余（{@code param = -1} / 其他）一律视为异常断连 → 自动重连。
 *
 * <p>抽成独立类的原因与 {@link CastGate} 相同：这两种行为在车机上才看得出差别，
 * 放在 JVM 单测里把四条不变式钉死，比上车试错便宜得多（见 {@code LinkStatePolicyTest}）。
 */
final class LinkStatePolicy {

    /** SDK 的 {@code UCarConnectState.DISCONNECT_BY_USER}。 */
    static final int DISCONNECT_BY_USER = 11;

    enum Action {
        /** 保持停机：不重新广播，等用户点「连接」。 */
        STAY_STOPPED,
        /** 异常断连：重新广播，让手机自动连回来。 */
        AUTO_RECONNECT,
    }

    private LinkStatePolicy() { }

    /**
     * @param param  SDK 断开回调的第三个参数（原因码）
     * @param paused 车机侧是否已处于「用户要求停机」状态
     */
    static Action onDisconnected(int param, boolean paused) {
        if (paused) return Action.STAY_STOPPED;
        if (param == DISCONNECT_BY_USER) return Action.STAY_STOPPED;
        return Action.AUTO_RECONNECT;
    }
}
