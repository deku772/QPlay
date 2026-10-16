package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class ImmediateFuture<V> implements com.google.common.util.concurrent.ListenableFuture<V> {
    static final com.google.common.util.concurrent.ListenableFuture<?> NULL = new com.google.common.util.concurrent.ImmediateFuture(null);
    private static final java.util.logging.Logger log = java.util.logging.Logger.getLogger(com.google.common.util.concurrent.ImmediateFuture.class.getName());

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private final V value;

    ImmediateFuture(@org.checkerframework.checker.nullness.compatqual.NullableDecl V value) {
        this.value = value;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(java.lang.Runnable listener, java.util.concurrent.Executor executor) {
        com.google.common.base.Preconditions.checkNotNull(listener, "Runnable was null.");
        com.google.common.base.Preconditions.checkNotNull(executor, "Executor was null.");
        try {
            executor.execute(listener);
        } catch (java.lang.RuntimeException e) {
            java.util.logging.Logger logger = log;
            java.util.logging.Level level = java.util.logging.Level.SEVERE;
            java.lang.String strValueOf = java.lang.String.valueOf(listener);
            java.lang.String strValueOf2 = java.lang.String.valueOf(executor);
            logger.log(level, new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 57 + java.lang.String.valueOf(strValueOf2).length()).append("RuntimeException while executing runnable ").append(strValueOf).append(" with executor ").append(strValueOf2).toString(), (java.lang.Throwable) e);
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean mayInterruptIfRunning) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public V get() {
        return this.value;
    }

    @Override // java.util.concurrent.Future
    public V get(long timeout, java.util.concurrent.TimeUnit unit) throws java.util.concurrent.ExecutionException {
        com.google.common.base.Preconditions.checkNotNull(unit);
        return get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }

    public java.lang.String toString() {
        java.lang.String string = super.toString();
        java.lang.String strValueOf = java.lang.String.valueOf(this.value);
        return new java.lang.StringBuilder(java.lang.String.valueOf(string).length() + 27 + java.lang.String.valueOf(strValueOf).length()).append(string).append("[status=SUCCESS, result=[").append(strValueOf).append("]]").toString();
    }

    static final class ImmediateFailedFuture<V> extends com.google.common.util.concurrent.AbstractFuture.TrustedFuture<V> {
        ImmediateFailedFuture(java.lang.Throwable thrown) {
            setException(thrown);
        }
    }

    static final class ImmediateCancelledFuture<V> extends com.google.common.util.concurrent.AbstractFuture.TrustedFuture<V> {
        ImmediateCancelledFuture() {
            cancel(false);
        }
    }
}
