package com.share.connect.utils;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class DebugTools {
    private static final java.lang.String TAG = "DebugTools";
    private static final android.util.ArrayMap<java.lang.String, java.lang.Long> mCheckPoints = new android.util.ArrayMap<>();

    public static void setCheckPoint(java.lang.String event) {
        long start = java.lang.System.currentTimeMillis();
        com.easy.logger.EasyLog.d(TAG, "Event: " + event + " start.");
        android.util.ArrayMap<java.lang.String, java.lang.Long> arrayMap = mCheckPoints;
        synchronized (arrayMap) {
            arrayMap.put(event, java.lang.Long.valueOf(start));
        }
    }

    public static void check(java.lang.String event) {
        long end = java.lang.System.currentTimeMillis();
        android.util.ArrayMap<java.lang.String, java.lang.Long> arrayMap = mCheckPoints;
        synchronized (arrayMap) {
            if (arrayMap.containsKey(event)) {
                java.lang.Object obj = arrayMap.remove(event);
                if (obj != null) {
                    long start = ((java.lang.Long) obj).longValue();
                    long cost = end - start;
                    com.easy.logger.EasyLog.d(TAG, "Event: " + event + " cost " + cost + " ms.");
                }
            } else {
                com.easy.logger.EasyLog.w(TAG, "Event: " + event + " not exist.");
            }
        }
    }
}
