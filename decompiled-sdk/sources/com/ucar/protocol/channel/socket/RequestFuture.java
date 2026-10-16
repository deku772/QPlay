package com.ucar.protocol.channel.socket;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class RequestFuture<ResT> extends com.google.common.util.concurrent.AbstractFuture<ResT> implements java.util.concurrent.Delayed {
    public static final long DEFAULT_REQUEST_TIME_OUT = 3000;
    private final com.ucar.protocol.channel.FutureCallback<ResT> callback;
    private final int mRequestId;
    private final long mStart;
    private final long mTimeoutMs;

    public RequestFuture(com.ucar.protocol.channel.FutureCallback<ResT> callback, int requestId) {
        this(callback, 3000L, requestId);
    }

    public RequestFuture(com.ucar.protocol.channel.FutureCallback<ResT> callback, long timeoutMs, int requestId) {
        this.mStart = android.os.SystemClock.uptimeMillis();
        this.callback = callback;
        this.mTimeoutMs = timeoutMs;
        this.mRequestId = requestId;
    }

    public long getTimeoutMs() {
        return this.mTimeoutMs;
    }

    public com.ucar.protocol.channel.FutureCallback<ResT> getCallback() {
        return this.callback;
    }

    public void fail(java.lang.Exception exception) {
        com.ucar.protocol.channel.FutureCallback<ResT> futureCallback = this.callback;
        if (futureCallback != null) {
            futureCallback.failed(exception);
        }
        setException(exception);
    }

    public int getRequestId() {
        return this.mRequestId;
    }

    void handleMessage(com.ucar.protocol.UCarMessage message) {
        com.ucar.protocol.channel.FutureCallback<ResT> futureCallback = this.callback;
        if (futureCallback != null) {
            ResT res = futureCallback.convertMessage(message);
            if (!isCancelled()) {
                set(res);
                this.callback.completed(res);
            }
            if (!(res instanceof com.ucar.protocol.channel.socket.DefaultFutureCallback) && message != null) {
                message.release();
            }
        }
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(java.util.concurrent.TimeUnit unit) {
        long j = this.mTimeoutMs;
        if (j == 0) {
            return 0L;
        }
        return unit.convert((this.mStart + j) - android.os.SystemClock.uptimeMillis(), java.util.concurrent.TimeUnit.MILLISECONDS);
    }

    @Override // java.lang.Comparable
    public int compareTo(java.util.concurrent.Delayed o) {
        return (int) (getDelay(java.util.concurrent.TimeUnit.MILLISECONDS) - o.getDelay(java.util.concurrent.TimeUnit.MILLISECONDS));
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    @androidx.annotation.NonNull
    public java.lang.String toString() {
        return "RequestFuture{start=" + this.mStart + ", timeoutMs=" + this.mTimeoutMs + ", requestId=" + this.mRequestId + '}';
    }
}
