package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Futures extends com.google.common.util.concurrent.GwtFuturesCatchingSpecialization {
    private Futures() {
    }

    public static <V> com.google.common.util.concurrent.ListenableFuture<V> immediateFuture(@org.checkerframework.checker.nullness.compatqual.NullableDecl V v) {
        if (v == null) {
            return (com.google.common.util.concurrent.ListenableFuture<V>) com.google.common.util.concurrent.ImmediateFuture.NULL;
        }
        return new com.google.common.util.concurrent.ImmediateFuture(v);
    }

    public static com.google.common.util.concurrent.ListenableFuture<java.lang.Void> immediateVoidFuture() {
        return com.google.common.util.concurrent.ImmediateFuture.NULL;
    }

    public static <V> com.google.common.util.concurrent.ListenableFuture<V> immediateFailedFuture(java.lang.Throwable throwable) {
        com.google.common.base.Preconditions.checkNotNull(throwable);
        return new com.google.common.util.concurrent.ImmediateFuture.ImmediateFailedFuture(throwable);
    }

    public static <V> com.google.common.util.concurrent.ListenableFuture<V> immediateCancelledFuture() {
        return new com.google.common.util.concurrent.ImmediateFuture.ImmediateCancelledFuture();
    }

    public static <O> com.google.common.util.concurrent.ListenableFuture<O> submit(java.util.concurrent.Callable<O> callable, java.util.concurrent.Executor executor) {
        com.google.common.util.concurrent.TrustedListenableFutureTask<O> task = com.google.common.util.concurrent.TrustedListenableFutureTask.create(callable);
        executor.execute(task);
        return task;
    }

    public static com.google.common.util.concurrent.ListenableFuture<java.lang.Void> submit(java.lang.Runnable runnable, java.util.concurrent.Executor executor) {
        com.google.common.util.concurrent.TrustedListenableFutureTask<java.lang.Void> task = com.google.common.util.concurrent.TrustedListenableFutureTask.create(runnable, null);
        executor.execute(task);
        return task;
    }

    public static <O> com.google.common.util.concurrent.ListenableFuture<O> submitAsync(com.google.common.util.concurrent.AsyncCallable<O> callable, java.util.concurrent.Executor executor) {
        com.google.common.util.concurrent.TrustedListenableFutureTask<O> task = com.google.common.util.concurrent.TrustedListenableFutureTask.create(callable);
        executor.execute(task);
        return task;
    }

    public static <O> com.google.common.util.concurrent.ListenableFuture<O> scheduleAsync(com.google.common.util.concurrent.AsyncCallable<O> callable, long delay, java.util.concurrent.TimeUnit timeUnit, java.util.concurrent.ScheduledExecutorService executorService) {
        com.google.common.util.concurrent.TrustedListenableFutureTask<O> task = com.google.common.util.concurrent.TrustedListenableFutureTask.create(callable);
        final java.util.concurrent.Future<?> scheduled = executorService.schedule(task, delay, timeUnit);
        task.addListener(new java.lang.Runnable() { // from class: com.google.common.util.concurrent.Futures.1
            @Override // java.lang.Runnable
            public void run() {
                scheduled.cancel(false);
            }
        }, com.google.common.util.concurrent.MoreExecutors.directExecutor());
        return task;
    }

    public static <V, X extends java.lang.Throwable> com.google.common.util.concurrent.ListenableFuture<V> catching(com.google.common.util.concurrent.ListenableFuture<? extends V> input, java.lang.Class<X> exceptionType, com.google.common.base.Function<? super X, ? extends V> fallback, java.util.concurrent.Executor executor) {
        return com.google.common.util.concurrent.AbstractCatchingFuture.create(input, exceptionType, fallback, executor);
    }

    public static <V, X extends java.lang.Throwable> com.google.common.util.concurrent.ListenableFuture<V> catchingAsync(com.google.common.util.concurrent.ListenableFuture<? extends V> input, java.lang.Class<X> exceptionType, com.google.common.util.concurrent.AsyncFunction<? super X, ? extends V> fallback, java.util.concurrent.Executor executor) {
        return com.google.common.util.concurrent.AbstractCatchingFuture.create(input, exceptionType, fallback, executor);
    }

    public static <V> com.google.common.util.concurrent.ListenableFuture<V> withTimeout(com.google.common.util.concurrent.ListenableFuture<V> delegate, long time, java.util.concurrent.TimeUnit unit, java.util.concurrent.ScheduledExecutorService scheduledExecutor) {
        if (delegate.isDone()) {
            return delegate;
        }
        return com.google.common.util.concurrent.TimeoutFuture.create(delegate, time, unit, scheduledExecutor);
    }

    public static <I, O> com.google.common.util.concurrent.ListenableFuture<O> transformAsync(com.google.common.util.concurrent.ListenableFuture<I> input, com.google.common.util.concurrent.AsyncFunction<? super I, ? extends O> function, java.util.concurrent.Executor executor) {
        return com.google.common.util.concurrent.AbstractTransformFuture.create(input, function, executor);
    }

    public static <I, O> com.google.common.util.concurrent.ListenableFuture<O> transform(com.google.common.util.concurrent.ListenableFuture<I> input, com.google.common.base.Function<? super I, ? extends O> function, java.util.concurrent.Executor executor) {
        return com.google.common.util.concurrent.AbstractTransformFuture.create(input, function, executor);
    }

    public static <I, O> java.util.concurrent.Future<O> lazyTransform(final java.util.concurrent.Future<I> input, final com.google.common.base.Function<? super I, ? extends O> function) {
        com.google.common.base.Preconditions.checkNotNull(input);
        com.google.common.base.Preconditions.checkNotNull(function);
        return new java.util.concurrent.Future<O>() { // from class: com.google.common.util.concurrent.Futures.2
            @Override // java.util.concurrent.Future
            public boolean cancel(boolean mayInterruptIfRunning) {
                return input.cancel(mayInterruptIfRunning);
            }

            @Override // java.util.concurrent.Future
            public boolean isCancelled() {
                return input.isCancelled();
            }

            @Override // java.util.concurrent.Future
            public boolean isDone() {
                return input.isDone();
            }

            @Override // java.util.concurrent.Future
            public O get() throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
                return applyTransformation(input.get());
            }

            @Override // java.util.concurrent.Future
            public O get(long timeout, java.util.concurrent.TimeUnit unit) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.util.concurrent.TimeoutException {
                return applyTransformation(input.get(timeout, unit));
            }

            private O applyTransformation(I i) throws java.util.concurrent.ExecutionException {
                try {
                    return (O) function.apply(i);
                } catch (java.lang.Throwable th) {
                    throw new java.util.concurrent.ExecutionException(th);
                }
            }
        };
    }

    @java.lang.SafeVarargs
    public static <V> com.google.common.util.concurrent.ListenableFuture<java.util.List<V>> allAsList(com.google.common.util.concurrent.ListenableFuture<? extends V>... futures) {
        return new com.google.common.util.concurrent.CollectionFuture.ListFuture(com.google.common.collect.ImmutableList.copyOf(futures), true);
    }

    public static <V> com.google.common.util.concurrent.ListenableFuture<java.util.List<V>> allAsList(java.lang.Iterable<? extends com.google.common.util.concurrent.ListenableFuture<? extends V>> futures) {
        return new com.google.common.util.concurrent.CollectionFuture.ListFuture(com.google.common.collect.ImmutableList.copyOf(futures), true);
    }

    @java.lang.SafeVarargs
    public static <V> com.google.common.util.concurrent.Futures.FutureCombiner<V> whenAllComplete(com.google.common.util.concurrent.ListenableFuture<? extends V>... futures) {
        return new com.google.common.util.concurrent.Futures.FutureCombiner<>(false, com.google.common.collect.ImmutableList.copyOf(futures));
    }

    public static <V> com.google.common.util.concurrent.Futures.FutureCombiner<V> whenAllComplete(java.lang.Iterable<? extends com.google.common.util.concurrent.ListenableFuture<? extends V>> futures) {
        return new com.google.common.util.concurrent.Futures.FutureCombiner<>(false, com.google.common.collect.ImmutableList.copyOf(futures));
    }

    @java.lang.SafeVarargs
    public static <V> com.google.common.util.concurrent.Futures.FutureCombiner<V> whenAllSucceed(com.google.common.util.concurrent.ListenableFuture<? extends V>... futures) {
        return new com.google.common.util.concurrent.Futures.FutureCombiner<>(true, com.google.common.collect.ImmutableList.copyOf(futures));
    }

    public static <V> com.google.common.util.concurrent.Futures.FutureCombiner<V> whenAllSucceed(java.lang.Iterable<? extends com.google.common.util.concurrent.ListenableFuture<? extends V>> futures) {
        return new com.google.common.util.concurrent.Futures.FutureCombiner<>(true, com.google.common.collect.ImmutableList.copyOf(futures));
    }

    public static final class FutureCombiner<V> {
        private final boolean allMustSucceed;
        private final com.google.common.collect.ImmutableList<com.google.common.util.concurrent.ListenableFuture<? extends V>> futures;

        private FutureCombiner(boolean allMustSucceed, com.google.common.collect.ImmutableList<com.google.common.util.concurrent.ListenableFuture<? extends V>> futures) {
            this.allMustSucceed = allMustSucceed;
            this.futures = futures;
        }

        public <C> com.google.common.util.concurrent.ListenableFuture<C> callAsync(com.google.common.util.concurrent.AsyncCallable<C> combiner, java.util.concurrent.Executor executor) {
            return new com.google.common.util.concurrent.CombinedFuture(this.futures, this.allMustSucceed, executor, combiner);
        }

        public <C> com.google.common.util.concurrent.ListenableFuture<C> call(java.util.concurrent.Callable<C> combiner, java.util.concurrent.Executor executor) {
            return new com.google.common.util.concurrent.CombinedFuture(this.futures, this.allMustSucceed, executor, combiner);
        }

        public com.google.common.util.concurrent.ListenableFuture<?> run(final java.lang.Runnable combiner, java.util.concurrent.Executor executor) {
            return call(new java.util.concurrent.Callable<java.lang.Void>(this) { // from class: com.google.common.util.concurrent.Futures.FutureCombiner.1
                @Override // java.util.concurrent.Callable
                public java.lang.Void call() throws java.lang.Exception {
                    combiner.run();
                    return null;
                }
            }, executor);
        }
    }

    public static <V> com.google.common.util.concurrent.ListenableFuture<V> nonCancellationPropagating(com.google.common.util.concurrent.ListenableFuture<V> future) {
        if (future.isDone()) {
            return future;
        }
        com.google.common.util.concurrent.Futures.NonCancellationPropagatingFuture<V> output = new com.google.common.util.concurrent.Futures.NonCancellationPropagatingFuture<>(future);
        future.addListener(output, com.google.common.util.concurrent.MoreExecutors.directExecutor());
        return output;
    }

    private static final class NonCancellationPropagatingFuture<V> extends com.google.common.util.concurrent.AbstractFuture.TrustedFuture<V> implements java.lang.Runnable {
        private com.google.common.util.concurrent.ListenableFuture<V> delegate;

        NonCancellationPropagatingFuture(com.google.common.util.concurrent.ListenableFuture<V> delegate) {
            this.delegate = delegate;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.google.common.util.concurrent.ListenableFuture<V> localDelegate = this.delegate;
            if (localDelegate != null) {
                setFuture(localDelegate);
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture
        protected java.lang.String pendingToString() {
            com.google.common.util.concurrent.ListenableFuture<V> localDelegate = this.delegate;
            if (localDelegate != null) {
                java.lang.String strValueOf = java.lang.String.valueOf(localDelegate);
                return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 11).append("delegate=[").append(strValueOf).append("]").toString();
            }
            return null;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture
        protected void afterDone() {
            this.delegate = null;
        }
    }

    @java.lang.SafeVarargs
    public static <V> com.google.common.util.concurrent.ListenableFuture<java.util.List<V>> successfulAsList(com.google.common.util.concurrent.ListenableFuture<? extends V>... futures) {
        return new com.google.common.util.concurrent.CollectionFuture.ListFuture(com.google.common.collect.ImmutableList.copyOf(futures), false);
    }

    public static <V> com.google.common.util.concurrent.ListenableFuture<java.util.List<V>> successfulAsList(java.lang.Iterable<? extends com.google.common.util.concurrent.ListenableFuture<? extends V>> futures) {
        return new com.google.common.util.concurrent.CollectionFuture.ListFuture(com.google.common.collect.ImmutableList.copyOf(futures), false);
    }

    public static <T> com.google.common.collect.ImmutableList<com.google.common.util.concurrent.ListenableFuture<T>> inCompletionOrder(java.lang.Iterable<? extends com.google.common.util.concurrent.ListenableFuture<? extends T>> futures) {
        java.util.Collection<com.google.common.util.concurrent.ListenableFuture<? extends T>> collection;
        if (futures instanceof java.util.Collection) {
            collection = (java.util.Collection) futures;
        } else {
            collection = com.google.common.collect.ImmutableList.copyOf(futures);
        }
        com.google.common.util.concurrent.ListenableFuture<? extends T>[] copy = (com.google.common.util.concurrent.ListenableFuture[]) collection.toArray(new com.google.common.util.concurrent.ListenableFuture[collection.size()]);
        final com.google.common.util.concurrent.Futures.InCompletionOrderState<T> state = new com.google.common.util.concurrent.Futures.InCompletionOrderState<>(copy);
        com.google.common.collect.ImmutableList.Builder<com.google.common.util.concurrent.AbstractFuture<T>> delegatesBuilder = com.google.common.collect.ImmutableList.builder();
        for (int i = 0; i < copy.length; i++) {
            delegatesBuilder.add((com.google.common.collect.ImmutableList.Builder<com.google.common.util.concurrent.AbstractFuture<T>>) new com.google.common.util.concurrent.Futures.InCompletionOrderFuture<>(state));
        }
        final com.google.common.collect.ImmutableList<com.google.common.util.concurrent.AbstractFuture<T>> delegates = delegatesBuilder.build();
        for (int i2 = 0; i2 < copy.length; i2++) {
            final int localI = i2;
            copy[i2].addListener(new java.lang.Runnable() { // from class: com.google.common.util.concurrent.Futures.3
                @Override // java.lang.Runnable
                public void run() {
                    state.recordInputCompletion(delegates, localI);
                }
            }, com.google.common.util.concurrent.MoreExecutors.directExecutor());
        }
        return delegates;
    }

    private static final class InCompletionOrderFuture<T> extends com.google.common.util.concurrent.AbstractFuture<T> {
        private com.google.common.util.concurrent.Futures.InCompletionOrderState<T> state;

        private InCompletionOrderFuture(com.google.common.util.concurrent.Futures.InCompletionOrderState<T> state) {
            this.state = state;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public boolean cancel(boolean interruptIfRunning) {
            com.google.common.util.concurrent.Futures.InCompletionOrderState<T> localState = this.state;
            if (!super.cancel(interruptIfRunning)) {
                return false;
            }
            localState.recordOutputCancellation(interruptIfRunning);
            return true;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture
        protected void afterDone() {
            this.state = null;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture
        protected java.lang.String pendingToString() {
            com.google.common.util.concurrent.Futures.InCompletionOrderState<T> localState = this.state;
            if (localState == null) {
                return null;
            }
            int length = ((com.google.common.util.concurrent.Futures.InCompletionOrderState) localState).inputFutures.length;
            return new java.lang.StringBuilder(49).append("inputCount=[").append(length).append("], remaining=[").append(((com.google.common.util.concurrent.Futures.InCompletionOrderState) localState).incompleteOutputCount.get()).append("]").toString();
        }
    }

    private static final class InCompletionOrderState<T> {
        private volatile int delegateIndex;
        private final java.util.concurrent.atomic.AtomicInteger incompleteOutputCount;
        private final com.google.common.util.concurrent.ListenableFuture<? extends T>[] inputFutures;
        private boolean shouldInterrupt;
        private boolean wasCancelled;

        private InCompletionOrderState(com.google.common.util.concurrent.ListenableFuture<? extends T>[] inputFutures) {
            this.wasCancelled = false;
            this.shouldInterrupt = true;
            this.delegateIndex = 0;
            this.inputFutures = inputFutures;
            this.incompleteOutputCount = new java.util.concurrent.atomic.AtomicInteger(inputFutures.length);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void recordOutputCancellation(boolean interruptIfRunning) {
            this.wasCancelled = true;
            if (!interruptIfRunning) {
                this.shouldInterrupt = false;
            }
            recordCompletion();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void recordInputCompletion(com.google.common.collect.ImmutableList<com.google.common.util.concurrent.AbstractFuture<T>> delegates, int inputFutureIndex) {
            com.google.common.util.concurrent.ListenableFuture<? extends T>[] listenableFutureArr = this.inputFutures;
            com.google.common.util.concurrent.ListenableFuture<? extends T> inputFuture = listenableFutureArr[inputFutureIndex];
            listenableFutureArr[inputFutureIndex] = null;
            for (int i = this.delegateIndex; i < delegates.size(); i++) {
                if (delegates.get(i).setFuture(inputFuture)) {
                    recordCompletion();
                    this.delegateIndex = i + 1;
                    return;
                }
            }
            int i2 = delegates.size();
            this.delegateIndex = i2;
        }

        private void recordCompletion() {
            if (this.incompleteOutputCount.decrementAndGet() == 0 && this.wasCancelled) {
                for (com.google.common.util.concurrent.ListenableFuture<?> toCancel : this.inputFutures) {
                    if (toCancel != null) {
                        toCancel.cancel(this.shouldInterrupt);
                    }
                }
            }
        }
    }

    public static <V> void addCallback(com.google.common.util.concurrent.ListenableFuture<V> future, com.google.common.util.concurrent.FutureCallback<? super V> callback, java.util.concurrent.Executor executor) {
        com.google.common.base.Preconditions.checkNotNull(callback);
        future.addListener(new com.google.common.util.concurrent.Futures.CallbackListener(future, callback), executor);
    }

    private static final class CallbackListener<V> implements java.lang.Runnable {
        final com.google.common.util.concurrent.FutureCallback<? super V> callback;
        final java.util.concurrent.Future<V> future;

        CallbackListener(java.util.concurrent.Future<V> future, com.google.common.util.concurrent.FutureCallback<? super V> callback) {
            this.future = future;
            this.callback = callback;
        }

        @Override // java.lang.Runnable
        public void run() {
            java.lang.Throwable thTryInternalFastPathGetFailure;
            java.util.concurrent.Future<V> future = this.future;
            if ((future instanceof com.google.common.util.concurrent.internal.InternalFutureFailureAccess) && (thTryInternalFastPathGetFailure = com.google.common.util.concurrent.internal.InternalFutures.tryInternalFastPathGetFailure((com.google.common.util.concurrent.internal.InternalFutureFailureAccess) future)) != null) {
                this.callback.onFailure(thTryInternalFastPathGetFailure);
                return;
            }
            try {
                this.callback.onSuccess(com.google.common.util.concurrent.Futures.getDone(this.future));
            } catch (java.lang.Error | java.lang.RuntimeException e) {
                this.callback.onFailure(e);
            } catch (java.util.concurrent.ExecutionException e2) {
                this.callback.onFailure(e2.getCause());
            }
        }

        public java.lang.String toString() {
            return com.google.common.base.MoreObjects.toStringHelper(this).addValue(this.callback).toString();
        }
    }

    public static <V> V getDone(java.util.concurrent.Future<V> future) throws java.util.concurrent.ExecutionException {
        com.google.common.base.Preconditions.checkState(future.isDone(), "Future was expected to be done: %s", future);
        return (V) com.google.common.util.concurrent.Uninterruptibles.getUninterruptibly(future);
    }

    public static <V, X extends java.lang.Exception> V getChecked(java.util.concurrent.Future<V> future, java.lang.Class<X> cls) throws java.lang.Exception {
        return (V) com.google.common.util.concurrent.FuturesGetChecked.getChecked(future, cls);
    }

    public static <V, X extends java.lang.Exception> V getChecked(java.util.concurrent.Future<V> future, java.lang.Class<X> cls, long j, java.util.concurrent.TimeUnit timeUnit) throws java.lang.Exception {
        return (V) com.google.common.util.concurrent.FuturesGetChecked.getChecked(future, cls, j, timeUnit);
    }

    public static <V> V getUnchecked(java.util.concurrent.Future<V> future) {
        com.google.common.base.Preconditions.checkNotNull(future);
        try {
            return (V) com.google.common.util.concurrent.Uninterruptibles.getUninterruptibly(future);
        } catch (java.util.concurrent.ExecutionException e) {
            wrapAndThrowUnchecked(e.getCause());
            throw new java.lang.AssertionError();
        }
    }

    private static void wrapAndThrowUnchecked(java.lang.Throwable cause) {
        if (cause instanceof java.lang.Error) {
            throw new com.google.common.util.concurrent.ExecutionError((java.lang.Error) cause);
        }
        throw new com.google.common.util.concurrent.UncheckedExecutionException(cause);
    }
}
