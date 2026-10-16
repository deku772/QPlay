package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class CombinedFuture<V> extends com.google.common.util.concurrent.AggregateFuture<java.lang.Object, V> {
    private com.google.common.util.concurrent.CombinedFuture<V>.CombinedFutureInterruptibleTask<?> task;

    CombinedFuture(com.google.common.collect.ImmutableCollection<? extends com.google.common.util.concurrent.ListenableFuture<?>> futures, boolean allMustSucceed, java.util.concurrent.Executor listenerExecutor, com.google.common.util.concurrent.AsyncCallable<V> callable) {
        super(futures, allMustSucceed, false);
        this.task = new com.google.common.util.concurrent.CombinedFuture.AsyncCallableInterruptibleTask(callable, listenerExecutor);
        init();
    }

    CombinedFuture(com.google.common.collect.ImmutableCollection<? extends com.google.common.util.concurrent.ListenableFuture<?>> futures, boolean allMustSucceed, java.util.concurrent.Executor listenerExecutor, java.util.concurrent.Callable<V> callable) {
        super(futures, allMustSucceed, false);
        this.task = new com.google.common.util.concurrent.CombinedFuture.CallableInterruptibleTask(callable, listenerExecutor);
        init();
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    void collectOneValue(int index, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object returnValue) {
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    void handleAllCompleted() {
        com.google.common.util.concurrent.CombinedFuture<V>.CombinedFutureInterruptibleTask<?> localTask = this.task;
        if (localTask != null) {
            localTask.execute();
        }
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    void releaseResources(com.google.common.util.concurrent.AggregateFuture.ReleaseResourcesReason reason) {
        super.releaseResources(reason);
        if (reason == com.google.common.util.concurrent.AggregateFuture.ReleaseResourcesReason.OUTPUT_FUTURE_DONE) {
            this.task = null;
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected void interruptTask() {
        com.google.common.util.concurrent.CombinedFuture<V>.CombinedFutureInterruptibleTask<?> localTask = this.task;
        if (localTask != null) {
            localTask.interruptTask();
        }
    }

    private abstract class CombinedFutureInterruptibleTask<T> extends com.google.common.util.concurrent.InterruptibleTask<T> {
        private final java.util.concurrent.Executor listenerExecutor;

        abstract void setValue(T t);

        CombinedFutureInterruptibleTask(java.util.concurrent.Executor listenerExecutor) {
            this.listenerExecutor = (java.util.concurrent.Executor) com.google.common.base.Preconditions.checkNotNull(listenerExecutor);
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        final boolean isDone() {
            return com.google.common.util.concurrent.CombinedFuture.this.isDone();
        }

        final void execute() {
            try {
                this.listenerExecutor.execute(this);
            } catch (java.util.concurrent.RejectedExecutionException e) {
                com.google.common.util.concurrent.CombinedFuture.this.setException(e);
            }
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        final void afterRanInterruptibly(T result, java.lang.Throwable error) {
            com.google.common.util.concurrent.CombinedFuture.this.task = null;
            if (error != null) {
                if (error instanceof java.util.concurrent.ExecutionException) {
                    com.google.common.util.concurrent.CombinedFuture.this.setException(error.getCause());
                    return;
                } else if (error instanceof java.util.concurrent.CancellationException) {
                    com.google.common.util.concurrent.CombinedFuture.this.cancel(false);
                    return;
                } else {
                    com.google.common.util.concurrent.CombinedFuture.this.setException(error);
                    return;
                }
            }
            setValue(result);
        }
    }

    private final class AsyncCallableInterruptibleTask extends com.google.common.util.concurrent.CombinedFuture<V>.CombinedFutureInterruptibleTask<com.google.common.util.concurrent.ListenableFuture<V>> {
        private final com.google.common.util.concurrent.AsyncCallable<V> callable;

        AsyncCallableInterruptibleTask(com.google.common.util.concurrent.AsyncCallable<V> callable, java.util.concurrent.Executor listenerExecutor) {
            super(listenerExecutor);
            this.callable = (com.google.common.util.concurrent.AsyncCallable) com.google.common.base.Preconditions.checkNotNull(callable);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.InterruptibleTask
        public com.google.common.util.concurrent.ListenableFuture<V> runInterruptibly() throws java.lang.Exception {
            com.google.common.util.concurrent.ListenableFuture<V> result = this.callable.call();
            return (com.google.common.util.concurrent.ListenableFuture) com.google.common.base.Preconditions.checkNotNull(result, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", this.callable);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.CombinedFuture.CombinedFutureInterruptibleTask
        public void setValue(com.google.common.util.concurrent.ListenableFuture<V> value) {
            com.google.common.util.concurrent.CombinedFuture.this.setFuture(value);
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        java.lang.String toPendingString() {
            return this.callable.toString();
        }
    }

    private final class CallableInterruptibleTask extends com.google.common.util.concurrent.CombinedFuture<V>.CombinedFutureInterruptibleTask<V> {
        private final java.util.concurrent.Callable<V> callable;

        CallableInterruptibleTask(java.util.concurrent.Callable<V> callable, java.util.concurrent.Executor listenerExecutor) {
            super(listenerExecutor);
            this.callable = (java.util.concurrent.Callable) com.google.common.base.Preconditions.checkNotNull(callable);
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        V runInterruptibly() throws java.lang.Exception {
            return this.callable.call();
        }

        @Override // com.google.common.util.concurrent.CombinedFuture.CombinedFutureInterruptibleTask
        void setValue(V value) {
            com.google.common.util.concurrent.CombinedFuture.this.set(value);
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        java.lang.String toPendingString() {
            return this.callable.toString();
        }
    }
}
