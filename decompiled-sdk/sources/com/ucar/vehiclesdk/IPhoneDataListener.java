package com.ucar.vehiclesdk;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface IPhoneDataListener {
    com.ucar.vehiclesdk.UCarCommon.AudioAttributes getAudioAttributesByType(com.ucar.vehiclesdk.UCarCommon.AudioType audioType);

    void onAppListStateChanged(java.lang.String str, java.util.List<java.lang.Integer> list, com.ucar.vehiclesdk.UCarCommon.AppListState appListState);

    void onAppStateChanged(java.lang.String str, int i, boolean z, int i2, int i3, com.ucar.vehiclesdk.UCarCommon.AppState appState);

    void onAudioFocusChanged(com.ucar.vehiclesdk.UCarCommon.AudioType audioType, int i);

    void onCallInfoReceived(java.lang.String str, com.ucar.vehiclesdk.UCarCommon.CallInfo callInfo);

    void onMusicInfoReceived(java.lang.String str, com.ucar.vehiclesdk.UCarCommon.MusicInfo musicInfo);

    void onNavigationInfoReceived(java.lang.String str, com.ucar.vehiclesdk.UCarCommon.NavigationInfo navigationInfo);

    void onPOIReceived(java.lang.String str, com.ucar.vehiclesdk.UCarCommon.POIAddress pOIAddress);

    void onPhoneStateInfoReceived(java.lang.String str, com.ucar.vehiclesdk.UCarCommon.PhoneStateInfo phoneStateInfo);
}
