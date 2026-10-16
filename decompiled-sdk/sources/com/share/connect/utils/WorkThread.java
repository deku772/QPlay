package com.share.connect.utils;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class WorkThread {
    private static final int CORE_SIZE = 0;
    private static final int KEEP_ALIVE_TIME = 20;
    private static final int MAX_SIZE = Integer.MAX_VALUE;
    private static final java.lang.String TAG = "WorkThread";
    private java.util.concurrent.ExecutorService mExecutor;
    private static final java.util.concurrent.TimeUnit KEEP_ALIVE_UNIT = java.util.concurrent.TimeUnit.SECONDS;
    private static final java.util.concurrent.BlockingQueue<java.lang.Runnable> QUEUE = new java.util.concurrent.SynchronousQueue();

    public static class HOLDER {
        static com.share.connect.utils.WorkThread instance = new com.share.connect.utils.WorkThread();
    }

    private WorkThread() {
        this.mExecutor = new java.util.concurrent.ThreadPoolExecutor(0, Integer.MAX_VALUE, 20L, KEEP_ALIVE_UNIT, QUEUE);
    }

    public static void submit(final java.lang.Runnable runnable, final java.lang.String taskName) {
        com.easy.logger.EasyLog.i(TAG, "Submit task: " + taskName);
        try {
            com.share.connect.utils.WorkThread.HOLDER.instance.mExecutor.submit(new java.lang.Runnable() { // from class: com.share.connect.utils.WorkThread.1
                @Override // java.lang.Runnable
                public void run() {
                    long id = android.os.SystemClock.currentThreadTimeMillis();
                    com.easy.logger.EasyLog.i(com.share.connect.utils.WorkThread.TAG, "Executing task: " + taskName + "[" + id + "]");
                    runnable.run();
                    com.easy.logger.EasyLog.i(com.share.connect.utils.WorkThread.TAG, "Task: " + taskName + "[" + id + "] executed.");
                }
            });
        } catch (java.util.concurrent.RejectedExecutionException reject) {
            com.easy.logger.EasyLog.e(TAG, "Submit runnable failed with RejectedExecutionException.", reject);
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "Submit runnable failed.", e);
        }
    }
}
