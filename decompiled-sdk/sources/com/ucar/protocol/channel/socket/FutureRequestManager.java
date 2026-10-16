package com.ucar.protocol.channel.socket;

@com.android.tools.r8.annotations.SynthesizedClassMap({com.ucar.protocol.channel.socket.$$Lambda$FutureRequestManager$wg84h_H4gVPboR33rB2wsdFFao.class})
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class FutureRequestManager {
    private static final com.ucar.protocol.channel.socket.FutureRequestManager INSTANCE = new com.ucar.protocol.channel.socket.FutureRequestManager();
    private static final java.lang.String TAG = "FutureRequestManager";
    private volatile boolean mWorking = false;
    private final java.util.concurrent.DelayQueue<com.ucar.protocol.channel.socket.RequestFuture<?>> mTimeoutQueue = new java.util.concurrent.DelayQueue<>();
    private final java.util.Map<java.lang.Integer, com.ucar.protocol.channel.socket.RequestFuture<?>> mRequestFutures = new java.util.HashMap();
    private final java.lang.Object mLock = new java.lang.Object();

    public static com.ucar.protocol.channel.socket.FutureRequestManager getInstance() {
        return INSTANCE;
    }

    private FutureRequestManager() {
        final com.ucar.protocol.log.ProtocolLogger logger = com.ucar.protocol.ProtocolConfig.getLogger();
        java.lang.Thread workingThread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.ucar.protocol.channel.socket.-$$Lambda$FutureRequestManager$wg84h_H4gVPboR33rB2wsdFFa-o
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$new$0$FutureRequestManager(logger);
            }
        }, "req-timeout-task");
        workingThread.setDaemon(true);
        workingThread.start();
    }

    public /* synthetic */ void lambda$new$0$FutureRequestManager(com.ucar.protocol.log.ProtocolLogger logger) {
        this.mWorking = true;
        while (this.mWorking) {
            try {
                com.ucar.protocol.channel.socket.RequestFuture<?> future = (com.ucar.protocol.channel.socket.RequestFuture) this.mTimeoutQueue.take();
                if (future != null && !future.isCancelled() && !future.isDone()) {
                    synchronized (this.mLock) {
                        if (this.mRequestFutures.remove(java.lang.Integer.valueOf(future.getRequestId())) != null) {
                            java.lang.String msg = "request " + future.getRequestId() + " timeout: " + future.getTimeoutMs();
                            logger.e(TAG, msg);
                            future.fail(new java.util.concurrent.TimeoutException(msg));
                        }
                    }
                }
            } catch (java.lang.InterruptedException e) {
            }
        }
        logger.i(TAG, "FutureRequest timeout thread exit.");
    }

    public void addRequest(com.ucar.protocol.channel.socket.RequestFuture<?> future) {
        if (future == null) {
            return;
        }
        int requestId = future.getRequestId();
        synchronized (this.mLock) {
            if (this.mRequestFutures.containsKey(java.lang.Integer.valueOf(requestId))) {
                com.ucar.protocol.ProtocolConfig.getLogger().w(TAG, "request id: " + requestId + " repeat add.");
            }
            this.mRequestFutures.put(java.lang.Integer.valueOf(requestId), future);
        }
        this.mTimeoutQueue.put((java.util.concurrent.DelayQueue<com.ucar.protocol.channel.socket.RequestFuture<?>>) future);
    }

    public void removeRequest(int reqId) {
        synchronized (this.mLock) {
            this.mRequestFutures.remove(java.lang.Integer.valueOf(reqId));
        }
    }

    public void complete(com.ucar.protocol.UCarMessage message) {
        com.ucar.protocol.channel.socket.RequestFuture<?> future;
        int seqId = message.getSeqId();
        synchronized (this.mLock) {
            future = this.mRequestFutures.remove(java.lang.Integer.valueOf(seqId));
        }
        if (future != null) {
            future.handleMessage(message);
        } else {
            com.ucar.protocol.ProtocolConfig.getLogger().w(TAG, "receive timeout or unknown response: " + seqId);
        }
    }

    public void clearRequestsWhileDisconnect() {
        synchronized (this.mLock) {
            java.util.Set<java.util.Map.Entry<java.lang.Integer, com.ucar.protocol.channel.socket.RequestFuture<?>>> entrySet = this.mRequestFutures.entrySet();
            for (java.util.Map.Entry<java.lang.Integer, com.ucar.protocol.channel.socket.RequestFuture<?>> entry : entrySet) {
                com.ucar.protocol.ProtocolConfig.getLogger().w(TAG, "request id: " + entry.getKey() + " need force failed.");
                entry.getValue().fail(new java.io.IOException("ucar device disconnected, we need force failed"));
            }
            this.mRequestFutures.clear();
        }
        this.mTimeoutQueue.clear();
    }

    public java.util.Map<java.lang.Integer, com.ucar.protocol.channel.socket.RequestFuture<?>> getRequestFutures() {
        return this.mRequestFutures;
    }

    public void stop() {
        this.mWorking = false;
    }
}
