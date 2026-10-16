package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
abstract class WrappingExecutorService implements java.util.concurrent.ExecutorService {
    private final java.util.concurrent.ExecutorService delegate;

    protected abstract <T> java.util.concurrent.Callable<T> wrapTask(java.util.concurrent.Callable<T> callable);

    protected WrappingExecutorService(java.util.concurrent.ExecutorService delegate) {
        this.delegate = (java.util.concurrent.ExecutorService) com.google.common.base.Preconditions.checkNotNull(delegate);
    }

    protected java.lang.Runnable wrapTask(java.lang.Runnable command) {
        final java.util.concurrent.Callable<java.lang.Object> wrapped = wrapTask(java.util.concurrent.Executors.callable(command, null));
        return new java.lang.Runnable(this) { // from class: com.google.common.util.concurrent.WrappingExecutorService.1
            @Override // java.lang.Runnable
            public void run() throws java.lang.Exception {
                try {
                    wrapped.call();
                } catch (java.lang.Exception e) {
                    com.google.common.base.Throwables.throwIfUnchecked(e);
                    throw new java.lang.RuntimeException(e);
                }
            }
        };
    }

    private <T> com.google.common.collect.ImmutableList<java.util.concurrent.Callable<T>> wrapTasks(java.util.Collection<? extends java.util.concurrent.Callable<T>> tasks) {
        com.google.common.collect.ImmutableList.Builder<java.util.concurrent.Callable<T>> builder = com.google.common.collect.ImmutableList.builder();
        for (java.util.concurrent.Callable<T> task : tasks) {
            builder.add((com.google.common.collect.ImmutableList.Builder<java.util.concurrent.Callable<T>>) wrapTask(task));
        }
        return builder.build();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable command) {
        this.delegate.execute(wrapTask(command));
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> java.util.concurrent.Future<T> submit(java.util.concurrent.Callable<T> task) {
        return this.delegate.submit(wrapTask((java.util.concurrent.Callable) com.google.common.base.Preconditions.checkNotNull(task)));
    }

    @Override // java.util.concurrent.ExecutorService
    public final java.util.concurrent.Future<?> submit(java.lang.Runnable task) {
        return this.delegate.submit(wrapTask(task));
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> java.util.concurrent.Future<T> submit(java.lang.Runnable task, T result) {
        return this.delegate.submit(wrapTask(task), result);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> java.util.List<java.util.concurrent.Future<T>> invokeAll(java.util.Collection<? extends java.util.concurrent.Callable<T>> tasks) throws java.lang.InterruptedException {
        return this.delegate.invokeAll(wrapTasks(tasks));
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> java.util.List<java.util.concurrent.Future<T>> invokeAll(java.util.Collection<? extends java.util.concurrent.Callable<T>> tasks, long timeout, java.util.concurrent.TimeUnit unit) throws java.lang.InterruptedException {
        return this.delegate.invokeAll(wrapTasks(tasks), timeout, unit);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> T invokeAny(java.util.Collection<? extends java.util.concurrent.Callable<T>> collection) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
        return (T) this.delegate.invokeAny(wrapTasks(collection));
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> T invokeAny(java.util.Collection<? extends java.util.concurrent.Callable<T>> collection, long j, java.util.concurrent.TimeUnit timeUnit) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.util.concurrent.TimeoutException {
        return (T) this.delegate.invokeAny(wrapTasks(collection), j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        this.delegate.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final java.util.List<java.lang.Runnable> shutdownNow() {
        return this.delegate.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return this.delegate.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return this.delegate.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long timeout, java.util.concurrent.TimeUnit unit) throws java.lang.InterruptedException {
        return this.delegate.awaitTermination(timeout, unit);
    }
}
