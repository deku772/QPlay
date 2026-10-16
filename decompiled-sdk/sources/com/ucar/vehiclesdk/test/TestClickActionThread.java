package com.ucar.vehiclesdk.test;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class TestClickActionThread extends java.lang.Thread {
    private static final int FIXED_INTERVAL = 100;
    private static final int MAX_TIME = 1000;
    private static final int MIN_TIME = 100;
    private static final java.lang.String TAG = "TestCilckActionThread";
    private long mSleepTime;
    private int[] mTrackID;
    private int mVideoDisplayHeight;
    private int mVideoDisplayWidth;
    private int[] mX;
    private int[] mY;
    private boolean mIsRunning = false;
    private java.util.Random mRandom = new java.util.Random();
    private int mPointerCount = 1;

    public TestClickActionThread(int width, int height) {
        this.mVideoDisplayHeight = height;
        this.mVideoDisplayWidth = width;
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        this.mIsRunning = true;
        super.start();
    }

    @Override // java.lang.Thread
    public void interrupt() {
        this.mIsRunning = false;
        super.interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws java.lang.InterruptedException {
        super.run();
        while (this.mIsRunning && !interrupted()) {
            int i = this.mPointerCount;
            this.mTrackID = new int[i];
            this.mX = new int[i];
            this.mY = new int[i];
            for (int i2 = 0; i2 < this.mPointerCount; i2++) {
                this.mTrackID[i2] = 0;
                this.mX[i2] = this.mRandom.nextInt(this.mVideoDisplayWidth);
                this.mY[i2] = this.mRandom.nextInt(this.mVideoDisplayHeight);
            }
            com.ucar.vehiclesdk.UCarAdapter.getInstance().sendTouchEvent(com.ucar.vehiclesdk.UCarCommon.KeyEventActionType.KEY_EVENT_ACTION_DOWN.getValue(), this.mPointerCount, this.mTrackID, this.mX, this.mY);
            try {
                java.lang.Thread.sleep(100L);
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(TAG, "sleep duration 1 error.", e);
            }
            com.ucar.vehiclesdk.UCarAdapter.getInstance().sendTouchEvent(com.ucar.vehiclesdk.UCarCommon.KeyEventActionType.KEY_EVENT_ACTION_UP.getValue(), this.mPointerCount, this.mTrackID, this.mX, this.mY);
            long jNextInt = this.mRandom.nextInt(901) + 100;
            this.mSleepTime = jNextInt;
            try {
                java.lang.Thread.sleep(jNextInt);
            } catch (java.lang.Exception e2) {
                com.easy.logger.EasyLog.e(TAG, "sleep duration 2 error.", e2);
            }
        }
    }
}
