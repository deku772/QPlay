package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
abstract class AggregateFuture<InputT, OutputT> extends com.google.common.util.concurrent.AggregateFutureState<OutputT> {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(com.google.common.util.concurrent.AggregateFuture.class.getName());
    private final boolean allMustSucceed;
    private final boolean collectsValues;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private com.google.common.collect.ImmutableCollection<? extends com.google.common.util.concurrent.ListenableFuture<? extends InputT>> futures;

    enum ReleaseResourcesReason {
        OUTPUT_FUTURE_DONE,
        ALL_INPUT_FUTURES_PROCESSED
    }

    abstract void collectOneValue(int i, @org.checkerframework.checker.nullness.compatqual.NullableDecl InputT inputt);

    abstract void handleAllCompleted();

    AggregateFuture(com.google.common.collect.ImmutableCollection<? extends com.google.common.util.concurrent.ListenableFuture<? extends InputT>> futures, boolean allMustSucceed, boolean collectsValues) {
        super(futures.size());
        this.futures = (com.google.common.collect.ImmutableCollection) com.google.common.base.Preconditions.checkNotNull(futures);
        this.allMustSucceed = allMustSucceed;
        this.collectsValues = collectsValues;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected final void afterDone() {
        super.afterDone();
        com.google.common.collect.ImmutableCollection<? extends java.util.concurrent.Future<?>> localFutures = this.futures;
        releaseResources(com.google.common.util.concurrent.AggregateFuture.ReleaseResourcesReason.OUTPUT_FUTURE_DONE);
        if (isCancelled() & (localFutures != null)) {
            boolean wasInterrupted = wasInterrupted();
            com.google.common.collect.UnmodifiableIterator<? extends java.util.concurrent.Future<?>> it = localFutures.iterator();
            while (it.hasNext()) {
                java.util.concurrent.Future<?> future = it.next();
                future.cancel(wasInterrupted);
            }
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected final java.lang.String pendingToString() {
        com.google.common.collect.ImmutableCollection<? extends java.util.concurrent.Future<?>> localFutures = this.futures;
        if (localFutures != null) {
            java.lang.String strValueOf = java.lang.String.valueOf(localFutures);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 8).append("futures=").append(strValueOf).toString();
        }
        return super.pendingToString();
    }

    final void init() {
        if (this.futures.isEmpty()) {
            handleAllCompleted();
            return;
        }
        if (this.allMustSucceed) {
            final int index = 0;
            com.google.common.collect.UnmodifiableIterator<? extends com.google.common.util.concurrent.ListenableFuture<? extends InputT>> it = this.futures.iterator();
            while (it.hasNext()) {
                final com.google.common.util.concurrent.ListenableFuture<? extends InputT> future = it.next();
                int i = index + 1;
                future.addListener(new java.lang.Runnable() { // from class: com.google.common.util.concurrent.AggregateFuture.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (future.isCancelled()) {
                                com.google.common.util.concurrent.AggregateFuture.this.futures = null;
                                com.google.common.util.concurrent.AggregateFuture.this.cancel(false);
                            } else {
                                com.google.common.util.concurrent.AggregateFuture.this.collectValueFromNonCancelledFuture(index, future);
                            }
                        } finally {
                            com.google.common.util.concurrent.AggregateFuture.this.decrementCountAndMaybeComplete(null);
                        }
                    }
                }, com.google.common.util.concurrent.MoreExecutors.directExecutor());
                index = i;
            }
            return;
        }
        final com.google.common.collect.ImmutableCollection<? extends java.util.concurrent.Future<? extends InputT>> localFutures = this.collectsValues ? this.futures : null;
        java.lang.Runnable listener = new java.lang.Runnable() { // from class: com.google.common.util.concurrent.AggregateFuture.2
            @Override // java.lang.Runnable
            public void run() {
                com.google.common.util.concurrent.AggregateFuture.this.decrementCountAndMaybeComplete(localFutures);
            }
        };
        com.google.common.collect.UnmodifiableIterator<? extends com.google.common.util.concurrent.ListenableFuture<? extends InputT>> it2 = this.futures.iterator();
        while (it2.hasNext()) {
            it2.next().addListener(listener, com.google.common.util.concurrent.MoreExecutors.directExecutor());
        }
    }

    private void handleException(java.lang.Throwable throwable) {
        com.google.common.base.Preconditions.checkNotNull(throwable);
        if (this.allMustSucceed) {
            boolean completedWithFailure = setException(throwable);
            if (!completedWithFailure) {
                boolean firstTimeSeeingThisException = addCausalChain(getOrInitSeenExceptions(), throwable);
                if (firstTimeSeeingThisException) {
                    log(throwable);
                    return;
                }
            }
        }
        boolean completedWithFailure2 = throwable instanceof java.lang.Error;
        if (completedWithFailure2) {
            log(throwable);
        }
    }

    private static void log(java.lang.Throwable throwable) {
        java.lang.String message;
        if (throwable instanceof java.lang.Error) {
            message = "Input Future failed with Error";
        } else {
            message = "Got more than one input Future failure. Logging failures after the first";
        }
        logger.log(java.util.logging.Level.SEVERE, message, throwable);
    }

    @Override // com.google.common.util.concurrent.AggregateFutureState
    final void addInitialException(java.util.Set<java.lang.Throwable> seen) {
        com.google.common.base.Preconditions.checkNotNull(seen);
        if (!isCancelled()) {
            addCausalChain(seen, tryInternalFastPathGetFailure());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void collectValueFromNonCancelledFuture(int index, java.util.concurrent.Future<? extends InputT> future) {
        try {
            collectOneValue(index, com.google.common.util.concurrent.Futures.getDone(future));
        } catch (java.util.concurrent.ExecutionException e) {
            handleException(e.getCause());
        } catch (java.lang.Throwable t) {
            handleException(t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void decrementCountAndMaybeComplete(@org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.ImmutableCollection<? extends java.util.concurrent.Future<? extends InputT>> futuresIfNeedToCollectAtCompletion) {
        int newRemaining = decrementRemainingAndGet();
        com.google.common.base.Preconditions.checkState(newRemaining >= 0, "Less than 0 remaining futures");
        if (newRemaining == 0) {
            processCompleted(futuresIfNeedToCollectAtCompletion);
        }
    }

    private void processCompleted(@org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.ImmutableCollection<? extends java.util.concurrent.Future<? extends InputT>> futuresIfNeedToCollectAtCompletion) {
        if (futuresIfNeedToCollectAtCompletion != null) {
            int i = 0;
            com.google.common.collect.UnmodifiableIterator<? extends java.util.concurrent.Future<? extends InputT>> it = futuresIfNeedToCollectAtCompletion.iterator();
            while (it.hasNext()) {
                java.util.concurrent.Future<? extends InputT> future = it.next();
                if (!future.isCancelled()) {
                    collectValueFromNonCancelledFuture(i, future);
                }
                i++;
            }
        }
        clearSeenExceptions();
        handleAllCompleted();
        releaseResources(com.google.common.util.concurrent.AggregateFuture.ReleaseResourcesReason.ALL_INPUT_FUTURES_PROCESSED);
    }

    void releaseResources(com.google.common.util.concurrent.AggregateFuture.ReleaseResourcesReason reason) {
        com.google.common.base.Preconditions.checkNotNull(reason);
        this.futures = null;
    }

    private static boolean addCausalChain(java.util.Set<java.lang.Throwable> seen, java.lang.Throwable t) {
        while (t != null) {
            boolean firstTimeSeen = seen.add(t);
            if (firstTimeSeen) {
                t = t.getCause();
            } else {
                return false;
            }
        }
        return true;
    }
}
