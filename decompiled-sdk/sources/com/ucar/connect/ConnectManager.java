package com.ucar.connect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class ConnectManager {
    private static final com.ucar.connect.ConnectManager INSTANCE = new com.ucar.connect.ConnectManager();
    private static final java.lang.String TAG = "ConnectManager";

    private ConnectManager() {
    }

    public static com.ucar.connect.ConnectManager getInstance() {
        return INSTANCE;
    }

    public void registerServerSocket(int port, boolean isUCarMessage) {
        java.lang.String currentState = com.share.connect.ConnectState.getInstance().getCurrentState();
        if (currentState.equals(com.share.connect.ConnectState.USB_CONNECTED_STATE)) {
            com.ucar.connect.aoa.AOAConnectManager.getInstance().registerServerSocket(port, isUCarMessage);
        } else if (currentState.equals(com.share.connect.ConnectState.WIFI_CONNECTED_STATE)) {
            com.easy.logger.EasyLog.d(TAG, "Not need register socket , because the current connect type is " + currentState);
        } else {
            com.easy.logger.EasyLog.e(TAG, "The current connect state is " + currentState + " , is not allowed register server socket");
        }
    }
}
