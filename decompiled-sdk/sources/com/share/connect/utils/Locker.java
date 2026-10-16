package com.share.connect.utils;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class Locker {
    private static final java.lang.String TAG = "Locker";
    private static final java.lang.Object WAKE_LOCK_CHECK = new java.lang.Object();
    private static android.os.PowerManager.WakeLock sWakeLock;

    public static void acquireLock(android.content.Context context) {
        synchronized (WAKE_LOCK_CHECK) {
            android.os.PowerManager manager = (android.os.PowerManager) context.getSystemService("power");
            if (sWakeLock == null) {
                sWakeLock = manager.newWakeLock(1, "vivoShare::AppWakeLock");
                com.easy.logger.EasyLog.i(TAG, "Acquire wake lock.");
                sWakeLock.acquire(3600000L);
            } else {
                com.easy.logger.EasyLog.w(TAG, "Already on lock.");
            }
        }
    }

    public static void releaseLock() {
        synchronized (WAKE_LOCK_CHECK) {
            if (sWakeLock != null) {
                com.easy.logger.EasyLog.i(TAG, "Release wake lock.");
                sWakeLock.release();
                sWakeLock = null;
            } else {
                com.easy.logger.EasyLog.w(TAG, "Lock was release already.");
            }
        }
    }
}
