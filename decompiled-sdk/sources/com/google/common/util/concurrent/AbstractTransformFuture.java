package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
abstract class AbstractTransformFuture<I, O, F, T> extends com.google.common.util.concurrent.FluentFuture.TrustedFuture<O> implements java.lang.Runnable {

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    F function;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    com.google.common.util.concurrent.ListenableFuture<? extends I> inputFuture;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    abstract T doTransform(F f, @org.checkerframework.checker.nullness.compatqual.NullableDecl I i) throws java.lang.Exception;

    abstract void setResult(@org.checkerframework.checker.nullness.compatqual.NullableDecl T t);

    static <I, O> com.google.common.util.concurrent.ListenableFuture<O> create(com.google.common.util.concurrent.ListenableFuture<I> input, com.google.common.util.concurrent.AsyncFunction<? super I, ? extends O> function, java.util.concurrent.Executor executor) {
        com.google.common.base.Preconditions.checkNotNull(executor);
        com.google.common.util.concurrent.AbstractTransformFuture.AsyncTransformFuture<I, O> output = new com.google.common.util.concurrent.AbstractTransformFuture.AsyncTransformFuture<>(input, function);
        input.addListener(output, com.google.common.util.concurrent.MoreExecutors.rejectionPropagatingExecutor(executor, output));
        return output;
    }

    static <I, O> com.google.common.util.concurrent.ListenableFuture<O> create(com.google.common.util.concurrent.ListenableFuture<I> input, com.google.common.base.Function<? super I, ? extends O> function, java.util.concurrent.Executor executor) {
        com.google.common.base.Preconditions.checkNotNull(function);
        com.google.common.util.concurrent.AbstractTransformFuture.TransformFuture<I, O> output = new com.google.common.util.concurrent.AbstractTransformFuture.TransformFuture<>(input, function);
        input.addListener(output, com.google.common.util.concurrent.MoreExecutors.rejectionPropagatingExecutor(executor, output));
        return output;
    }

    AbstractTransformFuture(com.google.common.util.concurrent.ListenableFuture<? extends I> listenableFuture, F f) {
        this.inputFuture = (com.google.common.util.concurrent.ListenableFuture) com.google.common.base.Preconditions.checkNotNull(listenableFuture);
        this.function = (F) com.google.common.base.Preconditions.checkNotNull(f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        com.google.common.util.concurrent.ListenableFuture<? extends I> localInputFuture = this.inputFuture;
        F localFunction = this.function;
        if (isCancelled() | (localInputFuture == null) | (localFunction == null)) {
            return;
        }
        this.inputFuture = null;
        if (localInputFuture.isCancelled()) {
            setFuture(localInputFuture);
            return;
        }
        try {
            try {
                java.lang.Object objDoTransform = doTransform(localFunction, com.google.common.util.concurrent.Futures.getDone(localInputFuture));
                this.function = null;
                setResult(objDoTransform);
            } catch (java.lang.Throwable t) {
                try {
                    setException(t);
                } finally {
                    this.function = null;
                }
            }
        } catch (java.lang.Error e) {
            setException(e);
        } catch (java.util.concurrent.CancellationException e2) {
            cancel(false);
        } catch (java.lang.RuntimeException e3) {
            setException(e3);
        } catch (java.util.concurrent.ExecutionException e4) {
            setException(e4.getCause());
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected final void afterDone() {
        maybePropagateCancellationTo(this.inputFuture);
        this.inputFuture = null;
        this.function = null;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected java.lang.String pendingToString() {
        com.google.common.util.concurrent.ListenableFuture<? extends I> localInputFuture = this.inputFuture;
        F localFunction = this.function;
        java.lang.String superString = super.pendingToString();
        java.lang.String resultString = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        if (localInputFuture != null) {
            java.lang.String strValueOf = java.lang.String.valueOf(localInputFuture);
            resultString = new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 16).append("inputFuture=[").append(strValueOf).append("], ").toString();
        }
        if (localFunction != null) {
            java.lang.String strValueOf2 = java.lang.String.valueOf(localFunction);
            return new java.lang.StringBuilder(java.lang.String.valueOf(resultString).length() + 11 + java.lang.String.valueOf(strValueOf2).length()).append(resultString).append("function=[").append(strValueOf2).append("]").toString();
        }
        if (superString != null) {
            java.lang.String strValueOf3 = java.lang.String.valueOf(resultString);
            java.lang.String strValueOf4 = java.lang.String.valueOf(superString);
            return strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new java.lang.String(strValueOf3);
        }
        return null;
    }

    private static final class AsyncTransformFuture<I, O> extends com.google.common.util.concurrent.AbstractTransformFuture<I, O, com.google.common.util.concurrent.AsyncFunction<? super I, ? extends O>, com.google.common.util.concurrent.ListenableFuture<? extends O>> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.util.concurrent.AbstractTransformFuture
        /* bridge */ /* synthetic */ java.lang.Object doTransform(java.lang.Object obj, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj2) throws java.lang.Exception {
            return doTransform((com.google.common.util.concurrent.AsyncFunction<? super com.google.common.util.concurrent.AsyncFunction<? super I, ? extends O>, ? extends O>) obj, (com.google.common.util.concurrent.AsyncFunction<? super I, ? extends O>) obj2);
        }

        AsyncTransformFuture(com.google.common.util.concurrent.ListenableFuture<? extends I> inputFuture, com.google.common.util.concurrent.AsyncFunction<? super I, ? extends O> function) {
            super(inputFuture, function);
        }

        /* JADX WARN: Multi-variable type inference failed */
        com.google.common.util.concurrent.ListenableFuture<? extends O> doTransform(com.google.common.util.concurrent.AsyncFunction<? super I, ? extends O> function, @org.checkerframework.checker.nullness.compatqual.NullableDecl I i) throws java.lang.Exception {
            com.google.common.util.concurrent.ListenableFuture<? extends O> outputFuture = function.apply(i);
            com.google.common.base.Preconditions.checkNotNull(outputFuture, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", function);
            return outputFuture;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.util.concurrent.AbstractTransformFuture
        public void setResult(com.google.common.util.concurrent.ListenableFuture<? extends O> listenableFuture) {
            setFuture(listenableFuture);
        }
    }

    private static final class TransformFuture<I, O> extends com.google.common.util.concurrent.AbstractTransformFuture<I, O, com.google.common.base.Function<? super I, ? extends O>, O> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.util.concurrent.AbstractTransformFuture
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        /* bridge */ /* synthetic */ java.lang.Object doTransform(java.lang.Object obj, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj2) throws java.lang.Exception {
            return doTransform((com.google.common.base.Function<? super com.google.common.base.Function<? super I, ? extends O>, ? extends O>) obj, (com.google.common.base.Function<? super I, ? extends O>) obj2);
        }

        TransformFuture(com.google.common.util.concurrent.ListenableFuture<? extends I> inputFuture, com.google.common.base.Function<? super I, ? extends O> function) {
            super(inputFuture, function);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        O doTransform(com.google.common.base.Function<? super I, ? extends O> function, @org.checkerframework.checker.nullness.compatqual.NullableDecl I i) {
            return function.apply(i);
        }

        @Override // com.google.common.util.concurrent.AbstractTransformFuture
        void setResult(@org.checkerframework.checker.nullness.compatqual.NullableDecl O result) {
            set(result);
        }
    }
}
