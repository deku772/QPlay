package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
abstract class AggregateFutureState<OutputT> extends com.google.common.util.concurrent.AbstractFuture.TrustedFuture<OutputT> {
    private static final com.google.common.util.concurrent.AggregateFutureState.AtomicHelper ATOMIC_HELPER;
    private static final java.util.logging.Logger log = java.util.logging.Logger.getLogger(com.google.common.util.concurrent.AggregateFutureState.class.getName());
    private volatile int remaining;
    private volatile java.util.Set<java.lang.Throwable> seenExceptions = null;

    abstract void addInitialException(java.util.Set<java.lang.Throwable> set);

    static /* synthetic */ int access$306(com.google.common.util.concurrent.AggregateFutureState x0) {
        int i = x0.remaining - 1;
        x0.remaining = i;
        return i;
    }

    static {
        com.google.common.util.concurrent.AggregateFutureState.AtomicHelper helper;
        java.lang.Throwable thrownReflectionFailure = null;
        try {
            helper = new com.google.common.util.concurrent.AggregateFutureState.SafeAtomicHelper(java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(com.google.common.util.concurrent.AggregateFutureState.class, java.util.Set.class, "seenExceptions"), java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(com.google.common.util.concurrent.AggregateFutureState.class, "remaining"));
        } catch (java.lang.Throwable reflectionFailure) {
            thrownReflectionFailure = reflectionFailure;
            helper = new com.google.common.util.concurrent.AggregateFutureState.SynchronizedAtomicHelper();
        }
        ATOMIC_HELPER = helper;
        if (thrownReflectionFailure != null) {
            log.log(java.util.logging.Level.SEVERE, "SafeAtomicHelper is broken!", thrownReflectionFailure);
        }
    }

    AggregateFutureState(int remainingFutures) {
        this.remaining = remainingFutures;
    }

    final java.util.Set<java.lang.Throwable> getOrInitSeenExceptions() {
        java.util.Set<java.lang.Throwable> seenExceptionsLocal = this.seenExceptions;
        if (seenExceptionsLocal == null) {
            java.util.Set<java.lang.Throwable> seenExceptionsLocal2 = com.google.common.collect.Sets.newConcurrentHashSet();
            addInitialException(seenExceptionsLocal2);
            ATOMIC_HELPER.compareAndSetSeenExceptions(this, null, seenExceptionsLocal2);
            return this.seenExceptions;
        }
        return seenExceptionsLocal;
    }

    final int decrementRemainingAndGet() {
        return ATOMIC_HELPER.decrementAndGetRemainingCount(this);
    }

    final void clearSeenExceptions() {
        this.seenExceptions = null;
    }

    private static abstract class AtomicHelper {
        abstract void compareAndSetSeenExceptions(com.google.common.util.concurrent.AggregateFutureState aggregateFutureState, java.util.Set<java.lang.Throwable> set, java.util.Set<java.lang.Throwable> set2);

        abstract int decrementAndGetRemainingCount(com.google.common.util.concurrent.AggregateFutureState aggregateFutureState);

        private AtomicHelper() {
        }
    }

    private static final class SafeAtomicHelper extends com.google.common.util.concurrent.AggregateFutureState.AtomicHelper {
        final java.util.concurrent.atomic.AtomicIntegerFieldUpdater<com.google.common.util.concurrent.AggregateFutureState> remainingCountUpdater;
        final java.util.concurrent.atomic.AtomicReferenceFieldUpdater<com.google.common.util.concurrent.AggregateFutureState, java.util.Set<java.lang.Throwable>> seenExceptionsUpdater;

        SafeAtomicHelper(java.util.concurrent.atomic.AtomicReferenceFieldUpdater seenExceptionsUpdater, java.util.concurrent.atomic.AtomicIntegerFieldUpdater remainingCountUpdater) {
            super();
            this.seenExceptionsUpdater = seenExceptionsUpdater;
            this.remainingCountUpdater = remainingCountUpdater;
        }

        @Override // com.google.common.util.concurrent.AggregateFutureState.AtomicHelper
        void compareAndSetSeenExceptions(com.google.common.util.concurrent.AggregateFutureState state, java.util.Set<java.lang.Throwable> expect, java.util.Set<java.lang.Throwable> update) {
            this.seenExceptionsUpdater.compareAndSet(state, expect, update);
        }

        @Override // com.google.common.util.concurrent.AggregateFutureState.AtomicHelper
        int decrementAndGetRemainingCount(com.google.common.util.concurrent.AggregateFutureState state) {
            return this.remainingCountUpdater.decrementAndGet(state);
        }
    }

    private static final class SynchronizedAtomicHelper extends com.google.common.util.concurrent.AggregateFutureState.AtomicHelper {
        private SynchronizedAtomicHelper() {
            super();
        }

        @Override // com.google.common.util.concurrent.AggregateFutureState.AtomicHelper
        void compareAndSetSeenExceptions(com.google.common.util.concurrent.AggregateFutureState state, java.util.Set<java.lang.Throwable> expect, java.util.Set<java.lang.Throwable> update) {
            synchronized (state) {
                if (state.seenExceptions == expect) {
                    state.seenExceptions = update;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AggregateFutureState.AtomicHelper
        int decrementAndGetRemainingCount(com.google.common.util.concurrent.AggregateFutureState state) {
            int iAccess$306;
            synchronized (state) {
                iAccess$306 = com.google.common.util.concurrent.AggregateFutureState.access$306(state);
            }
            return iAccess$306;
        }
    }
}
