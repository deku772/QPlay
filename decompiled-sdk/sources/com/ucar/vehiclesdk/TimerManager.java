package com.ucar.vehiclesdk;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class TimerManager {
    private static final long CONNECT_TIME_OUT_MS = 10000;
    private static final long HEART_BEAT_TIME_OUT_MS = 7000;
    private static final java.lang.String TAG = "TimerManager";
    private java.util.Timer mConnectTimer;
    private java.util.TimerTask mConnectTimerTask;
    private java.util.Timer mHeartBeatTimer;
    private java.util.TimerTask mHeartBeatTimerTask;
    private com.ucar.vehiclesdk.TimerManager.ITimeOutListener mTimeOutListener;

    public interface ITimeOutListener {
        void onConnectTimeout();

        void onHeartBeatTimeout();
    }

    public void TimerManager() {
    }

    public void registerTimeOutListener(com.ucar.vehiclesdk.TimerManager.ITimeOutListener listener) {
        this.mTimeOutListener = listener;
    }

    public void unregisterTimeOutListener() {
        this.mTimeOutListener = null;
    }

    private void initConnectTimer() {
        this.mConnectTimerTask = new java.util.TimerTask() { // from class: com.ucar.vehiclesdk.TimerManager.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.TimerManager.TAG, "connect time out");
                if (com.ucar.vehiclesdk.TimerManager.this.mTimeOutListener != null) {
                    com.ucar.vehiclesdk.TimerManager.this.mTimeOutListener.onConnectTimeout();
                }
            }
        };
        this.mConnectTimer = new java.util.Timer();
    }

    public void scheduleConnectTimer() {
        initConnectTimer();
        if (this.mConnectTimer != null) {
            com.easy.logger.EasyLog.d(TAG, "schedule connect timer");
            this.mConnectTimer.schedule(this.mConnectTimerTask, CONNECT_TIME_OUT_MS);
        }
    }

    public void cancelConnectTimer() {
        if (this.mConnectTimer != null) {
            com.easy.logger.EasyLog.d(TAG, "cancel connect timer");
            this.mConnectTimer.cancel();
            this.mConnectTimerTask = null;
            this.mConnectTimer = null;
        }
    }

    private void initHeartBeatTimer() {
        this.mHeartBeatTimerTask = new java.util.TimerTask() { // from class: com.ucar.vehiclesdk.TimerManager.2
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.TimerManager.TAG, "heart beat time out");
                if (com.ucar.vehiclesdk.TimerManager.this.mTimeOutListener != null) {
                    com.ucar.vehiclesdk.TimerManager.this.mTimeOutListener.onHeartBeatTimeout();
                }
            }
        };
        this.mHeartBeatTimer = new java.util.Timer();
    }

    public void scheduleHeartBeatTimer() {
        initHeartBeatTimer();
        if (this.mHeartBeatTimer != null) {
            com.easy.logger.EasyLog.d(TAG, "schedule heart beat timer");
            this.mHeartBeatTimer.schedule(this.mHeartBeatTimerTask, HEART_BEAT_TIME_OUT_MS);
        }
    }

    public void cancelHeartBeatTimer() {
        if (this.mHeartBeatTimer != null) {
            com.easy.logger.EasyLog.d(TAG, "cancel heart beat timer");
            this.mHeartBeatTimer.cancel();
            this.mHeartBeatTimerTask = null;
            this.mHeartBeatTimer = null;
        }
    }
}
