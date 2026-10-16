package com.share.connect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class ConnectState {
    private static final java.lang.String CONNECTED_STATE = "connected";
    private static final java.lang.String CONNECTING_STATE = "connecting";
    public static final java.lang.String CONN_TYPE_USB = "usb";
    public static final java.lang.String CONN_TYPE_WIFI = "wifi";
    public static final java.lang.String CONN_TYPE_WIFI_AP = "wifi_ap";
    public static final java.lang.String CONN_TYPE_WIFI_P2P = "wifi_p2p";
    public static final int CONN_WIFI_AP = 1002;
    public static final int CONN_WIFI_BOTH = 1003;
    public static final int CONN_WIFI_P2P = 1001;
    private static final java.lang.String DISCONNECT_STATE = "disconnect";
    public static final java.lang.String IDLE_STATE = "idle";
    private static final java.lang.String TAG = "ConnectState";
    public static final java.lang.String USB_CONNECTED_STATE = "usb_connected";
    public static final java.lang.String USB_CONNECTING_STATE = "usb_connecting";
    public static final java.lang.String USB_DISCONNECT_STATE = "usb_disconnect";
    public static final java.lang.String USB_PREPARED_STATE = "usb_prepare_connecting";
    public static final java.lang.String WIFI_CONNECTED_STATE = "wifi_connected";
    public static final java.lang.String WIFI_CONNECTING_STATE = "wifi_connecting";
    public static final java.lang.String WIFI_DISCONNECT_STATE = "wifi_disconnect";
    private static volatile com.share.connect.ConnectState mInstance = null;
    private volatile java.lang.String mCurrentState = IDLE_STATE;

    public static com.share.connect.ConnectState getInstance() {
        if (mInstance == null) {
            synchronized (com.share.connect.ConnectState.class) {
                if (mInstance == null) {
                    mInstance = new com.share.connect.ConnectState();
                }
            }
        }
        return mInstance;
    }

    public synchronized boolean isWirelessConnecting() {
        return this.mCurrentState.equals(WIFI_CONNECTING_STATE);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean isUsbConnecting() {
        /*
            r2 = this;
            monitor-enter(r2)
            java.lang.String r0 = r2.mCurrentState     // Catch: java.lang.Throwable -> L1b
            java.lang.String r1 = "usb_connecting"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Throwable -> L1b
            if (r0 != 0) goto L18
            java.lang.String r0 = r2.mCurrentState     // Catch: java.lang.Throwable -> L1b
            java.lang.String r1 = "usb_prepare_connecting"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Throwable -> L1b
            if (r0 == 0) goto L16
            goto L18
        L16:
            r0 = 0
            goto L19
        L18:
            r0 = 1
        L19:
            monitor-exit(r2)
            return r0
        L1b:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.share.connect.ConnectState.isUsbConnecting():boolean");
    }

    public synchronized boolean isWirelessConnected() {
        return this.mCurrentState.equals(WIFI_CONNECTED_STATE);
    }

    public synchronized boolean isUsbConnected() {
        return this.mCurrentState.equals(USB_CONNECTED_STATE);
    }

    public synchronized boolean isConnecting() {
        return this.mCurrentState.contains(CONNECTING_STATE);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean isIdle() {
        /*
            r2 = this;
            monitor-enter(r2)
            java.lang.String r0 = r2.mCurrentState     // Catch: java.lang.Throwable -> L17
            java.lang.String r1 = "idle"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L14
            boolean r0 = r2.isDisConnected()     // Catch: java.lang.Throwable -> L17
            if (r0 == 0) goto L12
            goto L14
        L12:
            r0 = 0
            goto L15
        L14:
            r0 = 1
        L15:
            monitor-exit(r2)
            return r0
        L17:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.share.connect.ConnectState.isIdle():boolean");
    }

    public synchronized boolean isConnected() {
        return this.mCurrentState.contains(CONNECTED_STATE);
    }

    public synchronized boolean isDisConnected() {
        return this.mCurrentState.contains(DISCONNECT_STATE);
    }

    public synchronized java.lang.String getCurrentState() {
        return this.mCurrentState;
    }

    public synchronized void setCurrentState(java.lang.String state) {
        com.easy.logger.EasyLog.d(TAG, "setCurrentState" + state);
        this.mCurrentState = state;
    }
}
