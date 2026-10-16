package com.ucar.vehiclesdk.connect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface IConnectCallback {
    void onAuthenticationOk(java.lang.String str);

    void onConnectFailed(java.lang.String str, int i);

    void onConnected();

    void onDisconnected(java.lang.String str, boolean z);

    void onPinCode(java.lang.String str, java.lang.String str2);

    void onProgress(java.lang.String str, int i);

    void onReceivedClientAddress(java.lang.String str, java.lang.String str2);

    void onReceivedDeviceId(java.lang.String str);

    void onReconfigureWifi(com.share.connect.WifiOwnerConfig wifiOwnerConfig);

    int onSelectWorkMode(int i);

    void onShareLinkServiceConnected();

    void onShareLinkServiceDisconnected();

    void onUserInterventionNeeded(boolean z);
}
