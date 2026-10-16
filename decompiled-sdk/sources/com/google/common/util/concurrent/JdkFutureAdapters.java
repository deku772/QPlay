package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class JdkFutureAdapters {
    public static <V> com.google.common.util.concurrent.ListenableFuture<V> listenInPoolThread(java.util.concurrent.Future<V> future) {
        if (future instanceof com.google.common.util.concurrent.ListenableFuture) {
            return (com.google.common.util.concurrent.ListenableFuture) future;
        }
        return new com.google.common.util.concurrent.JdkFutureAdapters.ListenableFutureAdapter(future);
    }

    public static <V> com.google.common.util.concurrent.ListenableFuture<V> listenInPoolThread(java.util.concurrent.Future<V> future, java.util.concurrent.Executor executor) {
        com.google.common.base.Preconditions.checkNotNull(executor);
        if (future instanceof com.google.common.util.concurrent.ListenableFuture) {
            return (com.google.common.util.concurrent.ListenableFuture) future;
        }
        return new com.google.common.util.concurrent.JdkFutureAdapters.ListenableFutureAdapter(future, executor);
    }

    private static class ListenableFutureAdapter<V> extends com.google.common.util.concurrent.ForwardingFuture<V> implements com.google.common.util.concurrent.ListenableFuture<V> {
        private static final java.util.concurrent.Executor defaultAdapterExecutor;
        private static final java.util.concurrent.ThreadFactory threadFactory;
        private final java.util.concurrent.Executor adapterExecutor;
        private final java.util.concurrent.Future<V> delegate;
        private final com.google.common.util.concurrent.ExecutionList executionList;
        private final java.util.concurrent.atomic.AtomicBoolean hasListeners;

        static {
            java.util.concurrent.ThreadFactory threadFactoryBuild = new com.google.common.util.concurrent.ThreadFactoryBuilder().setDaemon(true).setNameFormat("ListenableFutureAdapter-thread-%d").build();
            threadFactory = threadFactoryBuild;
            defaultAdapterExecutor = java.util.concurrent.Executors.newCachedThreadPool(threadFactoryBuild);
        }

        ListenableFutureAdapter(java.util.concurrent.Future<V> delegate) {
            this(delegate, defaultAdapterExecutor);
        }

        ListenableFutureAdapter(java.util.concurrent.Future<V> delegate, java.util.concurrent.Executor adapterExecutor) {
            this.executionList = new com.google.common.util.concurrent.ExecutionList();
            this.hasListeners = new java.util.concurrent.atomic.AtomicBoolean(false);
            this.delegate = (java.util.concurrent.Future) com.google.common.base.Preconditions.checkNotNull(delegate);
            this.adapterExecutor = (java.util.concurrent.Executor) com.google.common.base.Preconditions.checkNotNull(adapterExecutor);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.util.concurrent.ForwardingFuture, com.google.common.collect.ForwardingObject
        public java.util.concurrent.Future<V> delegate() {
            return this.delegate;
        }

        @Override // com.google.common.util.concurrent.ListenableFuture
        public void addListener(java.lang.Runnable listener, java.util.concurrent.Executor exec) {
            this.executionList.add(listener, exec);
            if (this.hasListeners.compareAndSet(false, true)) {
                if (this.delegate.isDone()) {
                    this.executionList.execute();
                } else {
                    this.adapterExecutor.execute(new java.lang.Runnable() { // from class: com.google.common.util.concurrent.JdkFutureAdapters.ListenableFutureAdapter.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                com.google.common.util.concurrent.Uninterruptibles.getUninterruptibly(com.google.common.util.concurrent.JdkFutureAdapters.ListenableFutureAdapter.this.delegate);
                            } catch (java.lang.Throwable th) {
                            }
                            com.google.common.util.concurrent.JdkFutureAdapters.ListenableFutureAdapter.this.executionList.execute();
                        }
                    });
                }
            }
        }
    }

    private JdkFutureAdapters() {
    }
}
