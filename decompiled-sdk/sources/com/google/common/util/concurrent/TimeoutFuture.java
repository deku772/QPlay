package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class TimeoutFuture<V> extends com.google.common.util.concurrent.FluentFuture.TrustedFuture<V> {

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private com.google.common.util.concurrent.ListenableFuture<V> delegateRef;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private java.util.concurrent.ScheduledFuture<?> timer;

    static <V> com.google.common.util.concurrent.ListenableFuture<V> create(com.google.common.util.concurrent.ListenableFuture<V> delegate, long time, java.util.concurrent.TimeUnit unit, java.util.concurrent.ScheduledExecutorService scheduledExecutor) {
        com.google.common.util.concurrent.TimeoutFuture<V> result = new com.google.common.util.concurrent.TimeoutFuture<>(delegate);
        com.google.common.util.concurrent.TimeoutFuture.Fire<V> fire = new com.google.common.util.concurrent.TimeoutFuture.Fire<>(result);
        ((com.google.common.util.concurrent.TimeoutFuture) result).timer = scheduledExecutor.schedule(fire, time, unit);
        delegate.addListener(fire, com.google.common.util.concurrent.MoreExecutors.directExecutor());
        return result;
    }

    private TimeoutFuture(com.google.common.util.concurrent.ListenableFuture<V> delegate) {
        this.delegateRef = (com.google.common.util.concurrent.ListenableFuture) com.google.common.base.Preconditions.checkNotNull(delegate);
    }

    private static final class Fire<V> implements java.lang.Runnable {

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        com.google.common.util.concurrent.TimeoutFuture<V> timeoutFutureRef;

        Fire(com.google.common.util.concurrent.TimeoutFuture<V> timeoutFuture) {
            this.timeoutFutureRef = timeoutFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.google.common.util.concurrent.ListenableFuture<? extends V> listenableFuture;
            com.google.common.util.concurrent.TimeoutFuture<V> timeoutFuture = this.timeoutFutureRef;
            if (timeoutFuture == null || (listenableFuture = ((com.google.common.util.concurrent.TimeoutFuture) timeoutFuture).delegateRef) == null) {
                return;
            }
            this.timeoutFutureRef = null;
            if (listenableFuture.isDone()) {
                timeoutFuture.setFuture(listenableFuture);
                return;
            }
            try {
                java.util.concurrent.ScheduledFuture<?> timer = ((com.google.common.util.concurrent.TimeoutFuture) timeoutFuture).timer;
                ((com.google.common.util.concurrent.TimeoutFuture) timeoutFuture).timer = null;
                java.lang.String message = "Timed out";
                if (timer != null) {
                    try {
                        long overDelayMs = java.lang.Math.abs(timer.getDelay(java.util.concurrent.TimeUnit.MILLISECONDS));
                        if (overDelayMs > 10) {
                            java.lang.String strValueOf = java.lang.String.valueOf("Timed out");
                            message = new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 66).append(strValueOf).append(" (timeout delayed by ").append(overDelayMs).append(" ms after scheduled time)").toString();
                        }
                    } finally {
                        timeoutFuture.setException(new com.google.common.util.concurrent.TimeoutFuture.TimeoutFutureException(message));
                    }
                }
                java.lang.String strValueOf2 = java.lang.String.valueOf(message);
                java.lang.String strValueOf3 = java.lang.String.valueOf(listenableFuture);
                message = new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf2).length() + 2 + java.lang.String.valueOf(strValueOf3).length()).append(strValueOf2).append(": ").append(strValueOf3).toString();
            } finally {
                listenableFuture.cancel(true);
            }
        }
    }

    private static final class TimeoutFutureException extends java.util.concurrent.TimeoutException {
        private TimeoutFutureException(java.lang.String message) {
            super(message);
        }

        @Override // java.lang.Throwable
        public synchronized java.lang.Throwable fillInStackTrace() {
            setStackTrace(new java.lang.StackTraceElement[0]);
            return this;
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected java.lang.String pendingToString() {
        com.google.common.util.concurrent.ListenableFuture<V> listenableFuture = this.delegateRef;
        java.util.concurrent.ScheduledFuture<?> localTimer = this.timer;
        if (listenableFuture != null) {
            java.lang.String strValueOf = java.lang.String.valueOf(listenableFuture);
            java.lang.String message = new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 14).append("inputFuture=[").append(strValueOf).append("]").toString();
            if (localTimer != null) {
                long delay = localTimer.getDelay(java.util.concurrent.TimeUnit.MILLISECONDS);
                if (delay > 0) {
                    java.lang.String strValueOf2 = java.lang.String.valueOf(message);
                    return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf2).length() + 43).append(strValueOf2).append(", remaining delay=[").append(delay).append(" ms]").toString();
                }
                return message;
            }
            return message;
        }
        return null;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected void afterDone() {
        maybePropagateCancellationTo(this.delegateRef);
        java.util.concurrent.Future<?> localTimer = this.timer;
        if (localTimer != null) {
            localTimer.cancel(false);
        }
        this.delegateRef = null;
        this.timer = null;
    }
}
