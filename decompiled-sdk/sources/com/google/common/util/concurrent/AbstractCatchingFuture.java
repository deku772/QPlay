package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
abstract class AbstractCatchingFuture<V, X extends java.lang.Throwable, F, T> extends com.google.common.util.concurrent.FluentFuture.TrustedFuture<V> implements java.lang.Runnable {

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    java.lang.Class<X> exceptionType;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    F fallback;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    com.google.common.util.concurrent.ListenableFuture<? extends V> inputFuture;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    abstract T doFallback(F f, X x) throws java.lang.Exception;

    abstract void setResult(@org.checkerframework.checker.nullness.compatqual.NullableDecl T t);

    static <V, X extends java.lang.Throwable> com.google.common.util.concurrent.ListenableFuture<V> create(com.google.common.util.concurrent.ListenableFuture<? extends V> input, java.lang.Class<X> exceptionType, com.google.common.base.Function<? super X, ? extends V> fallback, java.util.concurrent.Executor executor) {
        com.google.common.util.concurrent.AbstractCatchingFuture.CatchingFuture<V, X> future = new com.google.common.util.concurrent.AbstractCatchingFuture.CatchingFuture<>(input, exceptionType, fallback);
        input.addListener(future, com.google.common.util.concurrent.MoreExecutors.rejectionPropagatingExecutor(executor, future));
        return future;
    }

    static <X extends java.lang.Throwable, V> com.google.common.util.concurrent.ListenableFuture<V> create(com.google.common.util.concurrent.ListenableFuture<? extends V> input, java.lang.Class<X> exceptionType, com.google.common.util.concurrent.AsyncFunction<? super X, ? extends V> fallback, java.util.concurrent.Executor executor) {
        com.google.common.util.concurrent.AbstractCatchingFuture.AsyncCatchingFuture<V, X> future = new com.google.common.util.concurrent.AbstractCatchingFuture.AsyncCatchingFuture<>(input, exceptionType, fallback);
        input.addListener(future, com.google.common.util.concurrent.MoreExecutors.rejectionPropagatingExecutor(executor, future));
        return future;
    }

    AbstractCatchingFuture(com.google.common.util.concurrent.ListenableFuture<? extends V> listenableFuture, java.lang.Class<X> cls, F f) {
        this.inputFuture = (com.google.common.util.concurrent.ListenableFuture) com.google.common.base.Preconditions.checkNotNull(listenableFuture);
        this.exceptionType = (java.lang.Class) com.google.common.base.Preconditions.checkNotNull(cls);
        this.fallback = (F) com.google.common.base.Preconditions.checkNotNull(f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [F, java.lang.Class<X extends java.lang.Throwable>] */
    @Override // java.lang.Runnable
    public final void run() throws java.util.concurrent.ExecutionException {
        com.google.common.util.concurrent.ListenableFuture<? extends V> listenableFuture = this.inputFuture;
        java.lang.Class<X> cls = this.exceptionType;
        F f = this.fallback;
        if (((f == null) | (listenableFuture == null) | (cls == null)) || isCancelled()) {
            return;
        }
        ?? r3 = (java.lang.Class<X>) null;
        this.inputFuture = null;
        java.lang.Object done = null;
        java.lang.Throwable cause = null;
        try {
            if (listenableFuture instanceof com.google.common.util.concurrent.internal.InternalFutureFailureAccess) {
                cause = com.google.common.util.concurrent.internal.InternalFutures.tryInternalFastPathGetFailure((com.google.common.util.concurrent.internal.InternalFutureFailureAccess) listenableFuture);
            }
            if (cause == null) {
                done = com.google.common.util.concurrent.Futures.getDone(listenableFuture);
            }
        } catch (java.util.concurrent.ExecutionException e) {
            cause = e.getCause();
            if (cause == null) {
                java.lang.String strValueOf = java.lang.String.valueOf(listenableFuture.getClass());
                java.lang.String strValueOf2 = java.lang.String.valueOf(e.getClass());
                cause = new java.lang.NullPointerException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 35 + java.lang.String.valueOf(strValueOf2).length()).append("Future type ").append(strValueOf).append(" threw ").append(strValueOf2).append(" without a cause").toString());
            }
        } catch (java.lang.Throwable th) {
            cause = th;
        }
        if (cause == null) {
            set(done);
            return;
        }
        if (!com.google.common.util.concurrent.Platform.isInstanceOfThrowableClass(cause, cls)) {
            setFuture(listenableFuture);
            return;
        }
        try {
            java.lang.Object objDoFallback = doFallback(f, cause);
            this.exceptionType = null;
            this.fallback = null;
            setResult(objDoFallback);
        } catch (java.lang.Throwable th2) {
            try {
                setException(th2);
            } finally {
                this.exceptionType = null;
                this.fallback = null;
            }
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected java.lang.String pendingToString() {
        com.google.common.util.concurrent.ListenableFuture<? extends V> localInputFuture = this.inputFuture;
        java.lang.Class<X> localExceptionType = this.exceptionType;
        F localFallback = this.fallback;
        java.lang.String superString = super.pendingToString();
        java.lang.String resultString = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        if (localInputFuture != null) {
            java.lang.String strValueOf = java.lang.String.valueOf(localInputFuture);
            resultString = new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 16).append("inputFuture=[").append(strValueOf).append("], ").toString();
        }
        if (localExceptionType != null && localFallback != null) {
            java.lang.String strValueOf2 = java.lang.String.valueOf(localExceptionType);
            java.lang.String strValueOf3 = java.lang.String.valueOf(localFallback);
            return new java.lang.StringBuilder(java.lang.String.valueOf(resultString).length() + 29 + java.lang.String.valueOf(strValueOf2).length() + java.lang.String.valueOf(strValueOf3).length()).append(resultString).append("exceptionType=[").append(strValueOf2).append("], fallback=[").append(strValueOf3).append("]").toString();
        }
        if (superString != null) {
            java.lang.String strValueOf4 = java.lang.String.valueOf(resultString);
            java.lang.String strValueOf5 = java.lang.String.valueOf(superString);
            return strValueOf5.length() != 0 ? strValueOf4.concat(strValueOf5) : new java.lang.String(strValueOf4);
        }
        return null;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected final void afterDone() {
        maybePropagateCancellationTo(this.inputFuture);
        this.inputFuture = null;
        this.exceptionType = null;
        this.fallback = null;
    }

    private static final class AsyncCatchingFuture<V, X extends java.lang.Throwable> extends com.google.common.util.concurrent.AbstractCatchingFuture<V, X, com.google.common.util.concurrent.AsyncFunction<? super X, ? extends V>, com.google.common.util.concurrent.ListenableFuture<? extends V>> {
        @Override // com.google.common.util.concurrent.AbstractCatchingFuture
        /* bridge */ /* synthetic */ java.lang.Object doFallback(java.lang.Object obj, java.lang.Throwable th) throws java.lang.Exception {
            return doFallback((com.google.common.util.concurrent.AsyncFunction<? super com.google.common.util.concurrent.AsyncFunction<? super X, ? extends V>, ? extends V>) obj, (com.google.common.util.concurrent.AsyncFunction<? super X, ? extends V>) th);
        }

        AsyncCatchingFuture(com.google.common.util.concurrent.ListenableFuture<? extends V> input, java.lang.Class<X> exceptionType, com.google.common.util.concurrent.AsyncFunction<? super X, ? extends V> fallback) {
            super(input, exceptionType, fallback);
        }

        /* JADX WARN: Multi-variable type inference failed */
        com.google.common.util.concurrent.ListenableFuture<? extends V> doFallback(com.google.common.util.concurrent.AsyncFunction<? super X, ? extends V> fallback, X x) throws java.lang.Exception {
            com.google.common.util.concurrent.ListenableFuture<? extends V> replacement = fallback.apply(x);
            com.google.common.base.Preconditions.checkNotNull(replacement, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", fallback);
            return replacement;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.AbstractCatchingFuture
        public void setResult(com.google.common.util.concurrent.ListenableFuture<? extends V> result) {
            setFuture(result);
        }
    }

    private static final class CatchingFuture<V, X extends java.lang.Throwable> extends com.google.common.util.concurrent.AbstractCatchingFuture<V, X, com.google.common.base.Function<? super X, ? extends V>, V> {
        @Override // com.google.common.util.concurrent.AbstractCatchingFuture
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        /* bridge */ /* synthetic */ java.lang.Object doFallback(java.lang.Object obj, java.lang.Throwable th) throws java.lang.Exception {
            return doFallback((com.google.common.base.Function<? super com.google.common.base.Function<? super X, ? extends V>, ? extends V>) obj, (com.google.common.base.Function<? super X, ? extends V>) th);
        }

        CatchingFuture(com.google.common.util.concurrent.ListenableFuture<? extends V> input, java.lang.Class<X> exceptionType, com.google.common.base.Function<? super X, ? extends V> fallback) {
            super(input, exceptionType, fallback);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        V doFallback(com.google.common.base.Function<? super X, ? extends V> fallback, X x) throws java.lang.Exception {
            return fallback.apply(x);
        }

        @Override // com.google.common.util.concurrent.AbstractCatchingFuture
        void setResult(@org.checkerframework.checker.nullness.compatqual.NullableDecl V result) {
            set(result);
        }
    }
}
