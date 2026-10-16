package com.ucar.vehiclesdk;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface ICarConnectListener {
    void onConnectStateChanged(java.lang.String str, int i, int i2);

    void onConnectingProgress(java.lang.String str, int i);

    void onPinCode(java.lang.String str, java.lang.String str2);

    com.ucar.vehiclesdk.UCarCommon.WorkMode onSelectWorkMode(java.lang.String str, com.ucar.vehiclesdk.UCarCommon.WorkMode workMode);

    default void onReconfigureWifiInfo(com.share.connect.WifiOwnerConfig config) {
    }

    default void onRethinkBluetoothConnect(boolean isCarLinkConnect) {
    }
}
