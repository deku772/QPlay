package com.ucar.vehiclesdk.cast;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface CastListener {
    void onWfdAudioInitialized(com.ucar.vehiclesdk.UCarCommon.AudioFormat audioFormat);

    void onWfdSinkReady(java.lang.String str, int i, int i2, boolean z);

    void onWfdSinkStopped(java.lang.String str);
}
