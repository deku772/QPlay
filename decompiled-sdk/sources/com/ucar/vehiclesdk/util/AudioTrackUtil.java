package com.ucar.vehiclesdk.util;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class AudioTrackUtil {
    private static final int DEFAULT_HARDWARE_LATENCY = 200;
    private static final java.lang.String SP_KEY_HW_LATENCY = "hwl";
    private static final java.lang.String SP_NAME = "at_info";
    private static final java.lang.String TAG = "AudioTrackUtil";
    private static final java.util.concurrent.atomic.AtomicBoolean sIsInvoked = new java.util.concurrent.atomic.AtomicBoolean(false);

    private AudioTrackUtil() {
    }

    public static int getHWLatency(android.content.Context context) {
        android.content.SharedPreferences sp = context.getSharedPreferences(SP_NAME, 0);
        return sp.getInt(SP_KEY_HW_LATENCY, 200);
    }

    public static void tryRefreshHWLatency(android.content.Context context, android.media.AudioTrack track) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        if (sIsInvoked.compareAndSet(false, true)) {
            try {
                java.lang.reflect.Method getLatencyMethod = android.media.AudioTrack.class.getMethod("getLatency", (java.lang.Class[]) null);
                try {
                    int sHWLatency = ((java.lang.Integer) getLatencyMethod.invoke(track, new java.lang.Object[0])).intValue();
                    android.content.SharedPreferences sp = context.getSharedPreferences(SP_NAME, 0);
                    sp.edit().putInt(SP_KEY_HW_LATENCY, sHWLatency).apply();
                } catch (java.lang.Exception e) {
                    com.easy.logger.EasyLog.e(TAG, "invoke getLatency failed.", e);
                }
            } catch (java.lang.Exception e2) {
                com.easy.logger.EasyLog.e(TAG, "get getLatency method failed.", e2);
            }
        }
    }
}
