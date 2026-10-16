package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class AbstractFuture<V> extends com.google.common.util.concurrent.internal.InternalFutureFailureAccess implements com.google.common.util.concurrent.ListenableFuture<V> {
    private static final com.google.common.util.concurrent.AbstractFuture.AtomicHelper ATOMIC_HELPER;
    private static final boolean GENERATE_CANCELLATION_CAUSES;
    private static final java.lang.Object NULL;
    private static final long SPIN_THRESHOLD_NANOS = 1000;
    private static final java.util.logging.Logger log;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private volatile com.google.common.util.concurrent.AbstractFuture.Listener listeners;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private volatile java.lang.Object value;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private volatile com.google.common.util.concurrent.AbstractFuture.Waiter waiters;

    interface Trusted<V> extends com.google.common.util.concurrent.ListenableFuture<V> {
    }

    static {
        boolean generateCancellationCauses;
        com.google.common.util.concurrent.AbstractFuture.AtomicHelper helper;
        try {
            generateCancellationCauses = java.lang.Boolean.parseBoolean(java.lang.System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (java.lang.SecurityException e) {
            generateCancellationCauses = false;
        }
        GENERATE_CANCELLATION_CAUSES = generateCancellationCauses;
        log = java.util.logging.Logger.getLogger(com.google.common.util.concurrent.AbstractFuture.class.getName());
        java.lang.Throwable thrownUnsafeFailure = null;
        java.lang.Throwable thrownAtomicReferenceFieldUpdaterFailure = null;
        try {
            helper = new com.google.common.util.concurrent.AbstractFuture.UnsafeAtomicHelper();
        } catch (java.lang.Throwable unsafeFailure) {
            thrownUnsafeFailure = unsafeFailure;
            try {
                helper = new com.google.common.util.concurrent.AbstractFuture.SafeAtomicHelper(java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(com.google.common.util.concurrent.AbstractFuture.Waiter.class, java.lang.Thread.class, "thread"), java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(com.google.common.util.concurrent.AbstractFuture.Waiter.class, com.google.common.util.concurrent.AbstractFuture.Waiter.class, "next"), java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(com.google.common.util.concurrent.AbstractFuture.class, com.google.common.util.concurrent.AbstractFuture.Waiter.class, "waiters"), java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(com.google.common.util.concurrent.AbstractFuture.class, com.google.common.util.concurrent.AbstractFuture.Listener.class, "listeners"), java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(com.google.common.util.concurrent.AbstractFuture.class, java.lang.Object.class, "value"));
            } catch (java.lang.Throwable atomicReferenceFieldUpdaterFailure) {
                thrownAtomicReferenceFieldUpdaterFailure = atomicReferenceFieldUpdaterFailure;
                helper = new com.google.common.util.concurrent.AbstractFuture.SynchronizedHelper();
            }
        }
        ATOMIC_HELPER = helper;
        if (thrownAtomicReferenceFieldUpdaterFailure != null) {
            java.util.logging.Logger logger = log;
            logger.log(java.util.logging.Level.SEVERE, "UnsafeAtomicHelper is broken!", thrownUnsafeFailure);
            logger.log(java.util.logging.Level.SEVERE, "SafeAtomicHelper is broken!", thrownAtomicReferenceFieldUpdaterFailure);
        }
        NULL = new java.lang.Object();
    }

    static abstract class TrustedFuture<V> extends com.google.common.util.concurrent.AbstractFuture<V> implements com.google.common.util.concurrent.AbstractFuture.Trusted<V> {
        TrustedFuture() {
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final V get() throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
            return (V) super.get();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final V get(long j, java.util.concurrent.TimeUnit timeUnit) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.util.concurrent.TimeoutException {
            return (V) super.get(j, timeUnit);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final boolean isDone() {
            return super.isDone();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, com.google.common.util.concurrent.ListenableFuture
        public final void addListener(java.lang.Runnable listener, java.util.concurrent.Executor executor) {
            super.addListener(listener, executor);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final boolean cancel(boolean mayInterruptIfRunning) {
            return super.cancel(mayInterruptIfRunning);
        }
    }

    private static final class Waiter {
        static final com.google.common.util.concurrent.AbstractFuture.Waiter TOMBSTONE = new com.google.common.util.concurrent.AbstractFuture.Waiter(false);

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        volatile com.google.common.util.concurrent.AbstractFuture.Waiter next;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        volatile java.lang.Thread thread;

        Waiter(boolean unused) {
        }

        Waiter() {
            com.google.common.util.concurrent.AbstractFuture.ATOMIC_HELPER.putThread(this, java.lang.Thread.currentThread());
        }

        void setNext(com.google.common.util.concurrent.AbstractFuture.Waiter next) {
            com.google.common.util.concurrent.AbstractFuture.ATOMIC_HELPER.putNext(this, next);
        }

        void unpark() {
            java.lang.Thread w = this.thread;
            if (w != null) {
                this.thread = null;
                java.util.concurrent.locks.LockSupport.unpark(w);
            }
        }
    }

    private void removeWaiter(com.google.common.util.concurrent.AbstractFuture.Waiter node) {
        node.thread = null;
        while (true) {
            com.google.common.util.concurrent.AbstractFuture.Waiter pred = null;
            com.google.common.util.concurrent.AbstractFuture.Waiter curr = this.waiters;
            if (curr == com.google.common.util.concurrent.AbstractFuture.Waiter.TOMBSTONE) {
                return;
            }
            while (curr != null) {
                com.google.common.util.concurrent.AbstractFuture.Waiter succ = curr.next;
                if (curr.thread != null) {
                    pred = curr;
                } else if (pred != null) {
                    pred.next = succ;
                    if (pred.thread == null) {
                        break;
                    }
                } else if (!ATOMIC_HELPER.casWaiters(this, curr, succ)) {
                    break;
                }
                curr = succ;
            }
            return;
        }
    }

    private static final class Listener {
        static final com.google.common.util.concurrent.AbstractFuture.Listener TOMBSTONE = new com.google.common.util.concurrent.AbstractFuture.Listener(null, null);
        final java.util.concurrent.Executor executor;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        com.google.common.util.concurrent.AbstractFuture.Listener next;
        final java.lang.Runnable task;

        Listener(java.lang.Runnable task, java.util.concurrent.Executor executor) {
            this.task = task;
            this.executor = executor;
        }
    }

    private static final class Failure {
        static final com.google.common.util.concurrent.AbstractFuture.Failure FALLBACK_INSTANCE = new com.google.common.util.concurrent.AbstractFuture.Failure(new java.lang.Throwable("Failure occurred while trying to finish a future.") { // from class: com.google.common.util.concurrent.AbstractFuture.Failure.1
            @Override // java.lang.Throwable
            public synchronized java.lang.Throwable fillInStackTrace() {
                return this;
            }
        });
        final java.lang.Throwable exception;

        Failure(java.lang.Throwable exception) {
            this.exception = (java.lang.Throwable) com.google.common.base.Preconditions.checkNotNull(exception);
        }
    }

    private static final class Cancellation {
        static final com.google.common.util.concurrent.AbstractFuture.Cancellation CAUSELESS_CANCELLED;
        static final com.google.common.util.concurrent.AbstractFuture.Cancellation CAUSELESS_INTERRUPTED;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        final java.lang.Throwable cause;
        final boolean wasInterrupted;

        static {
            if (com.google.common.util.concurrent.AbstractFuture.GENERATE_CANCELLATION_CAUSES) {
                CAUSELESS_CANCELLED = null;
                CAUSELESS_INTERRUPTED = null;
            } else {
                CAUSELESS_CANCELLED = new com.google.common.util.concurrent.AbstractFuture.Cancellation(false, null);
                CAUSELESS_INTERRUPTED = new com.google.common.util.concurrent.AbstractFuture.Cancellation(true, null);
            }
        }

        Cancellation(boolean wasInterrupted, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Throwable cause) {
            this.wasInterrupted = wasInterrupted;
            this.cause = cause;
        }
    }

    private static final class SetFuture<V> implements java.lang.Runnable {
        final com.google.common.util.concurrent.ListenableFuture<? extends V> future;
        final com.google.common.util.concurrent.AbstractFuture<V> owner;

        SetFuture(com.google.common.util.concurrent.AbstractFuture<V> owner, com.google.common.util.concurrent.ListenableFuture<? extends V> future) {
            this.owner = owner;
            this.future = future;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((com.google.common.util.concurrent.AbstractFuture) this.owner).value == this) {
                java.lang.Object valueToSet = com.google.common.util.concurrent.AbstractFuture.getFutureValue(this.future);
                if (com.google.common.util.concurrent.AbstractFuture.ATOMIC_HELPER.casValue(this.owner, this, valueToSet)) {
                    com.google.common.util.concurrent.AbstractFuture.complete(this.owner);
                }
            }
        }
    }

    protected AbstractFuture() {
    }

    @Override // java.util.concurrent.Future
    public V get(long timeout, java.util.concurrent.TimeUnit unit) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.util.concurrent.TimeoutException {
        long timeoutNanos = unit.toNanos(timeout);
        long remainingNanos = timeoutNanos;
        if (java.lang.Thread.interrupted()) {
            throw new java.lang.InterruptedException();
        }
        java.lang.Object localValue = this.value;
        if ((localValue != null) & (!(localValue instanceof com.google.common.util.concurrent.AbstractFuture.SetFuture))) {
            return getDoneValue(localValue);
        }
        long endNanos = remainingNanos > 0 ? java.lang.System.nanoTime() + remainingNanos : 0L;
        if (remainingNanos >= SPIN_THRESHOLD_NANOS) {
            com.google.common.util.concurrent.AbstractFuture.Waiter oldHead = this.waiters;
            if (oldHead != com.google.common.util.concurrent.AbstractFuture.Waiter.TOMBSTONE) {
                com.google.common.util.concurrent.AbstractFuture.Waiter node = new com.google.common.util.concurrent.AbstractFuture.Waiter();
                do {
                    node.setNext(oldHead);
                    if (ATOMIC_HELPER.casWaiters(this, oldHead, node)) {
                        do {
                            com.google.common.util.concurrent.OverflowAvoidingLockSupport.parkNanos(this, remainingNanos);
                            if (java.lang.Thread.interrupted()) {
                                removeWaiter(node);
                                throw new java.lang.InterruptedException();
                            }
                            java.lang.Object localValue2 = this.value;
                            if ((localValue2 != null) & (!(localValue2 instanceof com.google.common.util.concurrent.AbstractFuture.SetFuture))) {
                                return getDoneValue(localValue2);
                            }
                            remainingNanos = endNanos - java.lang.System.nanoTime();
                        } while (remainingNanos >= SPIN_THRESHOLD_NANOS);
                        removeWaiter(node);
                    } else {
                        oldHead = this.waiters;
                    }
                } while (oldHead != com.google.common.util.concurrent.AbstractFuture.Waiter.TOMBSTONE);
            }
            return getDoneValue(this.value);
        }
        while (remainingNanos > 0) {
            java.lang.Object localValue3 = this.value;
            if ((localValue3 != null) & (!(localValue3 instanceof com.google.common.util.concurrent.AbstractFuture.SetFuture))) {
                return getDoneValue(localValue3);
            }
            if (java.lang.Thread.interrupted()) {
                throw new java.lang.InterruptedException();
            }
            remainingNanos = endNanos - java.lang.System.nanoTime();
        }
        java.lang.String futureToString = toString();
        java.lang.String unitString = unit.toString().toLowerCase(java.util.Locale.ROOT);
        java.lang.String lowerCase = unit.toString().toLowerCase(java.util.Locale.ROOT);
        java.lang.String message = new java.lang.StringBuilder(java.lang.String.valueOf(lowerCase).length() + 28).append("Waited ").append(timeout).append(" ").append(lowerCase).toString();
        if (remainingNanos + SPIN_THRESHOLD_NANOS < 0) {
            java.lang.String message2 = java.lang.String.valueOf(message).concat(" (plus ");
            long overWaitNanos = -remainingNanos;
            long overWaitUnits = unit.convert(overWaitNanos, java.util.concurrent.TimeUnit.NANOSECONDS);
            long remainingNanos2 = overWaitNanos - unit.toNanos(overWaitUnits);
            boolean shouldShowExtraNanos = overWaitUnits == 0 || remainingNanos2 > SPIN_THRESHOLD_NANOS;
            if (overWaitUnits > 0) {
                java.lang.String strValueOf = java.lang.String.valueOf(message2);
                java.lang.String message3 = new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 21 + java.lang.String.valueOf(unitString).length()).append(strValueOf).append(overWaitUnits).append(" ").append(unitString).toString();
                if (shouldShowExtraNanos) {
                    message3 = java.lang.String.valueOf(message3).concat(",");
                }
                message2 = java.lang.String.valueOf(message3).concat(" ");
            }
            if (shouldShowExtraNanos) {
                java.lang.String strValueOf2 = java.lang.String.valueOf(message2);
                message2 = new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf2).length() + 33).append(strValueOf2).append(remainingNanos2).append(" nanoseconds ").toString();
            }
            message = java.lang.String.valueOf(message2).concat("delay)");
        }
        if (isDone()) {
            throw new java.util.concurrent.TimeoutException(java.lang.String.valueOf(message).concat(" but future completed as timeout expired"));
        }
        throw new java.util.concurrent.TimeoutException(new java.lang.StringBuilder(java.lang.String.valueOf(message).length() + 5 + java.lang.String.valueOf(futureToString).length()).append(message).append(" for ").append(futureToString).toString());
    }

    @Override // java.util.concurrent.Future
    public V get() throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
        java.lang.Object localValue;
        if (java.lang.Thread.interrupted()) {
            throw new java.lang.InterruptedException();
        }
        java.lang.Object localValue2 = this.value;
        if ((localValue2 != null) & (!(localValue2 instanceof com.google.common.util.concurrent.AbstractFuture.SetFuture))) {
            return getDoneValue(localValue2);
        }
        com.google.common.util.concurrent.AbstractFuture.Waiter oldHead = this.waiters;
        if (oldHead != com.google.common.util.concurrent.AbstractFuture.Waiter.TOMBSTONE) {
            com.google.common.util.concurrent.AbstractFuture.Waiter node = new com.google.common.util.concurrent.AbstractFuture.Waiter();
            do {
                node.setNext(oldHead);
                if (ATOMIC_HELPER.casWaiters(this, oldHead, node)) {
                    do {
                        java.util.concurrent.locks.LockSupport.park(this);
                        if (java.lang.Thread.interrupted()) {
                            removeWaiter(node);
                            throw new java.lang.InterruptedException();
                        }
                        localValue = this.value;
                    } while (!((localValue != null) & (!(localValue instanceof com.google.common.util.concurrent.AbstractFuture.SetFuture))));
                    return getDoneValue(localValue);
                }
                oldHead = this.waiters;
            } while (oldHead != com.google.common.util.concurrent.AbstractFuture.Waiter.TOMBSTONE);
        }
        return getDoneValue(this.value);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private V getDoneValue(java.lang.Object obj) throws java.util.concurrent.ExecutionException {
        if (obj instanceof com.google.common.util.concurrent.AbstractFuture.Cancellation) {
            throw cancellationExceptionWithCause("Task was cancelled.", ((com.google.common.util.concurrent.AbstractFuture.Cancellation) obj).cause);
        }
        if (obj instanceof com.google.common.util.concurrent.AbstractFuture.Failure) {
            throw new java.util.concurrent.ExecutionException(((com.google.common.util.concurrent.AbstractFuture.Failure) obj).exception);
        }
        if (obj == NULL) {
            return null;
        }
        return obj;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        java.lang.Object localValue = this.value;
        return (true ^ (localValue instanceof com.google.common.util.concurrent.AbstractFuture.SetFuture)) & (localValue != null);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        java.lang.Object localValue = this.value;
        return localValue instanceof com.google.common.util.concurrent.AbstractFuture.Cancellation;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean mayInterruptIfRunning) {
        java.lang.Object valueToSet;
        java.lang.Object localValue = this.value;
        boolean rValue = false;
        if ((localValue == null) | (localValue instanceof com.google.common.util.concurrent.AbstractFuture.SetFuture)) {
            if (GENERATE_CANCELLATION_CAUSES) {
                valueToSet = new com.google.common.util.concurrent.AbstractFuture.Cancellation(mayInterruptIfRunning, new java.util.concurrent.CancellationException("Future.cancel() was called."));
            } else if (mayInterruptIfRunning) {
                valueToSet = com.google.common.util.concurrent.AbstractFuture.Cancellation.CAUSELESS_INTERRUPTED;
            } else {
                valueToSet = com.google.common.util.concurrent.AbstractFuture.Cancellation.CAUSELESS_CANCELLED;
            }
            com.google.common.util.concurrent.AbstractFuture<V> abstractFuture = this;
            while (true) {
                if (ATOMIC_HELPER.casValue(abstractFuture, localValue, valueToSet)) {
                    rValue = true;
                    if (mayInterruptIfRunning) {
                        abstractFuture.interruptTask();
                    }
                    complete(abstractFuture);
                    if (!(localValue instanceof com.google.common.util.concurrent.AbstractFuture.SetFuture)) {
                        break;
                    }
                    com.google.common.util.concurrent.ListenableFuture<?> futureToPropagateTo = ((com.google.common.util.concurrent.AbstractFuture.SetFuture) localValue).future;
                    if (futureToPropagateTo instanceof com.google.common.util.concurrent.AbstractFuture.Trusted) {
                        com.google.common.util.concurrent.AbstractFuture<V> abstractFuture2 = (com.google.common.util.concurrent.AbstractFuture) futureToPropagateTo;
                        localValue = abstractFuture2.value;
                        if (!(localValue == null) && !(localValue instanceof com.google.common.util.concurrent.AbstractFuture.SetFuture)) {
                            break;
                        }
                        abstractFuture = abstractFuture2;
                    } else {
                        futureToPropagateTo.cancel(mayInterruptIfRunning);
                        break;
                    }
                } else {
                    localValue = abstractFuture.value;
                    if (!(localValue instanceof com.google.common.util.concurrent.AbstractFuture.SetFuture)) {
                        break;
                    }
                }
            }
        }
        return rValue;
    }

    protected void interruptTask() {
    }

    protected final boolean wasInterrupted() {
        java.lang.Object localValue = this.value;
        return (localValue instanceof com.google.common.util.concurrent.AbstractFuture.Cancellation) && ((com.google.common.util.concurrent.AbstractFuture.Cancellation) localValue).wasInterrupted;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(java.lang.Runnable listener, java.util.concurrent.Executor executor) {
        com.google.common.util.concurrent.AbstractFuture.Listener oldHead;
        com.google.common.base.Preconditions.checkNotNull(listener, "Runnable was null.");
        com.google.common.base.Preconditions.checkNotNull(executor, "Executor was null.");
        if (!isDone() && (oldHead = this.listeners) != com.google.common.util.concurrent.AbstractFuture.Listener.TOMBSTONE) {
            com.google.common.util.concurrent.AbstractFuture.Listener newNode = new com.google.common.util.concurrent.AbstractFuture.Listener(listener, executor);
            do {
                newNode.next = oldHead;
                if (ATOMIC_HELPER.casListeners(this, oldHead, newNode)) {
                    return;
                } else {
                    oldHead = this.listeners;
                }
            } while (oldHead != com.google.common.util.concurrent.AbstractFuture.Listener.TOMBSTONE);
        }
        executeListener(listener, executor);
    }

    protected boolean set(@org.checkerframework.checker.nullness.compatqual.NullableDecl V value) {
        java.lang.Object valueToSet = value == null ? NULL : value;
        if (ATOMIC_HELPER.casValue(this, null, valueToSet)) {
            complete(this);
            return true;
        }
        return false;
    }

    protected boolean setException(java.lang.Throwable throwable) {
        java.lang.Object valueToSet = new com.google.common.util.concurrent.AbstractFuture.Failure((java.lang.Throwable) com.google.common.base.Preconditions.checkNotNull(throwable));
        if (ATOMIC_HELPER.casValue(this, null, valueToSet)) {
            complete(this);
            return true;
        }
        return false;
    }

    protected boolean setFuture(com.google.common.util.concurrent.ListenableFuture<? extends V> future) {
        com.google.common.util.concurrent.AbstractFuture.Failure failure;
        com.google.common.base.Preconditions.checkNotNull(future);
        java.lang.Object localValue = this.value;
        if (localValue == null) {
            if (future.isDone()) {
                java.lang.Object value = getFutureValue(future);
                if (!ATOMIC_HELPER.casValue(this, null, value)) {
                    return false;
                }
                complete(this);
                return true;
            }
            com.google.common.util.concurrent.AbstractFuture.SetFuture valueToSet = new com.google.common.util.concurrent.AbstractFuture.SetFuture(this, future);
            if (ATOMIC_HELPER.casValue(this, null, valueToSet)) {
                try {
                    future.addListener(valueToSet, com.google.common.util.concurrent.DirectExecutor.INSTANCE);
                } catch (java.lang.Throwable t) {
                    try {
                        failure = new com.google.common.util.concurrent.AbstractFuture.Failure(t);
                    } catch (java.lang.Throwable th) {
                        failure = com.google.common.util.concurrent.AbstractFuture.Failure.FALLBACK_INSTANCE;
                    }
                    ATOMIC_HELPER.casValue(this, valueToSet, failure);
                }
                return true;
            }
            localValue = this.value;
        }
        if (localValue instanceof com.google.common.util.concurrent.AbstractFuture.Cancellation) {
            future.cancel(((com.google.common.util.concurrent.AbstractFuture.Cancellation) localValue).wasInterrupted);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static java.lang.Object getFutureValue(com.google.common.util.concurrent.ListenableFuture<?> listenableFuture) {
        java.lang.Throwable throwable;
        java.lang.Object v;
        if (listenableFuture instanceof com.google.common.util.concurrent.AbstractFuture.Trusted) {
            java.lang.Object v2 = ((com.google.common.util.concurrent.AbstractFuture) listenableFuture).value;
            if (v2 instanceof com.google.common.util.concurrent.AbstractFuture.Cancellation) {
                com.google.common.util.concurrent.AbstractFuture.Cancellation c = (com.google.common.util.concurrent.AbstractFuture.Cancellation) v2;
                if (c.wasInterrupted) {
                    if (c.cause != null) {
                        v = new com.google.common.util.concurrent.AbstractFuture.Cancellation(false, c.cause);
                    } else {
                        v = com.google.common.util.concurrent.AbstractFuture.Cancellation.CAUSELESS_CANCELLED;
                    }
                    return v;
                }
                return v2;
            }
            return v2;
        }
        if ((listenableFuture instanceof com.google.common.util.concurrent.internal.InternalFutureFailureAccess) && (throwable = com.google.common.util.concurrent.internal.InternalFutures.tryInternalFastPathGetFailure((com.google.common.util.concurrent.internal.InternalFutureFailureAccess) listenableFuture)) != null) {
            return new com.google.common.util.concurrent.AbstractFuture.Failure(throwable);
        }
        boolean wasCancelled = listenableFuture.isCancelled();
        if ((!GENERATE_CANCELLATION_CAUSES) & wasCancelled) {
            return com.google.common.util.concurrent.AbstractFuture.Cancellation.CAUSELESS_CANCELLED;
        }
        try {
            java.lang.Object v3 = getUninterruptibly(listenableFuture);
            if (!wasCancelled) {
                return v3 == null ? NULL : v3;
            }
            java.lang.String strValueOf = java.lang.String.valueOf(listenableFuture);
            return new com.google.common.util.concurrent.AbstractFuture.Cancellation(false, new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 84).append("get() did not throw CancellationException, despite reporting isCancelled() == true: ").append(strValueOf).toString()));
        } catch (java.util.concurrent.CancellationException cancellation) {
            if (!wasCancelled) {
                java.lang.String strValueOf2 = java.lang.String.valueOf(listenableFuture);
                return new com.google.common.util.concurrent.AbstractFuture.Failure(new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf2).length() + 77).append("get() threw CancellationException, despite reporting isCancelled() == false: ").append(strValueOf2).toString(), cancellation));
            }
            return new com.google.common.util.concurrent.AbstractFuture.Cancellation(false, cancellation);
        } catch (java.util.concurrent.ExecutionException exception) {
            if (wasCancelled) {
                java.lang.String strValueOf3 = java.lang.String.valueOf(listenableFuture);
                return new com.google.common.util.concurrent.AbstractFuture.Cancellation(false, new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf3).length() + 84).append("get() did not throw CancellationException, despite reporting isCancelled() == true: ").append(strValueOf3).toString(), exception));
            }
            return new com.google.common.util.concurrent.AbstractFuture.Failure(exception.getCause());
        } catch (java.lang.Throwable t) {
            return new com.google.common.util.concurrent.AbstractFuture.Failure(t);
        }
    }

    private static <V> V getUninterruptibly(java.util.concurrent.Future<V> future) throws java.util.concurrent.ExecutionException {
        V v;
        boolean interrupted = false;
        while (true) {
            try {
                v = future.get();
                break;
            } catch (java.lang.InterruptedException e) {
                interrupted = true;
            } catch (java.lang.Throwable th) {
                if (interrupted) {
                    java.lang.Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (interrupted) {
            java.lang.Thread.currentThread().interrupt();
        }
        return v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void complete(com.google.common.util.concurrent.AbstractFuture<?> future) {
        com.google.common.util.concurrent.AbstractFuture.Listener next = null;
        while (true) {
            future.releaseWaiters();
            future.afterDone();
            next = future.clearListeners(next);
            while (next != null) {
                com.google.common.util.concurrent.AbstractFuture.Listener curr = next;
                next = next.next;
                java.lang.Runnable task = curr.task;
                if (task instanceof com.google.common.util.concurrent.AbstractFuture.SetFuture) {
                    com.google.common.util.concurrent.AbstractFuture.SetFuture<?> setFuture = (com.google.common.util.concurrent.AbstractFuture.SetFuture) task;
                    future = setFuture.owner;
                    if (((com.google.common.util.concurrent.AbstractFuture) future).value == setFuture) {
                        java.lang.Object valueToSet = getFutureValue(setFuture.future);
                        if (ATOMIC_HELPER.casValue(future, setFuture, valueToSet)) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    executeListener(task, curr.executor);
                }
            }
            return;
        }
    }

    protected void afterDone() {
    }

    @Override // com.google.common.util.concurrent.internal.InternalFutureFailureAccess
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    protected final java.lang.Throwable tryInternalFastPathGetFailure() {
        if (this instanceof com.google.common.util.concurrent.AbstractFuture.Trusted) {
            java.lang.Object obj = this.value;
            if (obj instanceof com.google.common.util.concurrent.AbstractFuture.Failure) {
                return ((com.google.common.util.concurrent.AbstractFuture.Failure) obj).exception;
            }
            return null;
        }
        return null;
    }

    final void maybePropagateCancellationTo(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.util.concurrent.Future<?> related) {
        if ((related != null) & isCancelled()) {
            related.cancel(wasInterrupted());
        }
    }

    private void releaseWaiters() {
        com.google.common.util.concurrent.AbstractFuture.Waiter head;
        do {
            head = this.waiters;
        } while (!ATOMIC_HELPER.casWaiters(this, head, com.google.common.util.concurrent.AbstractFuture.Waiter.TOMBSTONE));
        for (com.google.common.util.concurrent.AbstractFuture.Waiter currentWaiter = head; currentWaiter != null; currentWaiter = currentWaiter.next) {
            currentWaiter.unpark();
        }
    }

    private com.google.common.util.concurrent.AbstractFuture.Listener clearListeners(com.google.common.util.concurrent.AbstractFuture.Listener onto) {
        com.google.common.util.concurrent.AbstractFuture.Listener head;
        do {
            head = this.listeners;
        } while (!ATOMIC_HELPER.casListeners(this, head, com.google.common.util.concurrent.AbstractFuture.Listener.TOMBSTONE));
        com.google.common.util.concurrent.AbstractFuture.Listener reversedList = onto;
        while (head != null) {
            com.google.common.util.concurrent.AbstractFuture.Listener tmp = head;
            head = head.next;
            tmp.next = reversedList;
            reversedList = tmp;
        }
        return reversedList;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder builder = new java.lang.StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            builder.append(getClass().getSimpleName());
        } else {
            builder.append(getClass().getName());
        }
        builder.append('@').append(java.lang.Integer.toHexString(java.lang.System.identityHashCode(this))).append("[status=");
        if (isCancelled()) {
            builder.append("CANCELLED");
        } else if (isDone()) {
            addDoneString(builder);
        } else {
            addPendingString(builder);
        }
        return builder.append("]").toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    protected java.lang.String pendingToString() {
        if (this instanceof java.util.concurrent.ScheduledFuture) {
            return new java.lang.StringBuilder(41).append("remaining delay=[").append(((java.util.concurrent.ScheduledFuture) this).getDelay(java.util.concurrent.TimeUnit.MILLISECONDS)).append(" ms]").toString();
        }
        return null;
    }

    private void addPendingString(java.lang.StringBuilder builder) {
        java.lang.String pendingDescription;
        int truncateLength = builder.length();
        builder.append("PENDING");
        java.lang.Object localValue = this.value;
        if (localValue instanceof com.google.common.util.concurrent.AbstractFuture.SetFuture) {
            builder.append(", setFuture=[");
            appendUserObject(builder, ((com.google.common.util.concurrent.AbstractFuture.SetFuture) localValue).future);
            builder.append("]");
        } else {
            try {
                pendingDescription = com.google.common.base.Strings.emptyToNull(pendingToString());
            } catch (java.lang.RuntimeException | java.lang.StackOverflowError e) {
                java.lang.String strValueOf = java.lang.String.valueOf(e.getClass());
                pendingDescription = new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 38).append("Exception thrown from implementation: ").append(strValueOf).toString();
            }
            if (pendingDescription != null) {
                builder.append(", info=[").append(pendingDescription).append("]");
            }
        }
        if (isDone()) {
            builder.delete(truncateLength, builder.length());
            addDoneString(builder);
        }
    }

    private void addDoneString(java.lang.StringBuilder builder) {
        try {
            java.lang.Object uninterruptibly = getUninterruptibly(this);
            builder.append("SUCCESS, result=[");
            appendResultObject(builder, uninterruptibly);
            builder.append("]");
        } catch (java.util.concurrent.CancellationException e) {
            builder.append("CANCELLED");
        } catch (java.lang.RuntimeException e2) {
            builder.append("UNKNOWN, cause=[").append(e2.getClass()).append(" thrown from get()]");
        } catch (java.util.concurrent.ExecutionException e3) {
            builder.append("FAILURE, cause=[").append(e3.getCause()).append("]");
        }
    }

    private void appendResultObject(java.lang.StringBuilder builder, java.lang.Object o) {
        if (o == null) {
            builder.append("null");
        } else if (o == this) {
            builder.append("this future");
        } else {
            builder.append(o.getClass().getName()).append("@").append(java.lang.Integer.toHexString(java.lang.System.identityHashCode(o)));
        }
    }

    private void appendUserObject(java.lang.StringBuilder builder, java.lang.Object o) {
        try {
            if (o == this) {
                builder.append("this future");
            } else {
                builder.append(o);
            }
        } catch (java.lang.RuntimeException | java.lang.StackOverflowError e) {
            builder.append("Exception thrown from implementation: ").append(e.getClass());
        }
    }

    private static void executeListener(java.lang.Runnable runnable, java.util.concurrent.Executor executor) {
        try {
            executor.execute(runnable);
        } catch (java.lang.RuntimeException e) {
            java.util.logging.Logger logger = log;
            java.util.logging.Level level = java.util.logging.Level.SEVERE;
            java.lang.String strValueOf = java.lang.String.valueOf(runnable);
            java.lang.String strValueOf2 = java.lang.String.valueOf(executor);
            logger.log(level, new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 57 + java.lang.String.valueOf(strValueOf2).length()).append("RuntimeException while executing runnable ").append(strValueOf).append(" with executor ").append(strValueOf2).toString(), (java.lang.Throwable) e);
        }
    }

    private static abstract class AtomicHelper {
        abstract boolean casListeners(com.google.common.util.concurrent.AbstractFuture<?> abstractFuture, com.google.common.util.concurrent.AbstractFuture.Listener listener, com.google.common.util.concurrent.AbstractFuture.Listener listener2);

        abstract boolean casValue(com.google.common.util.concurrent.AbstractFuture<?> abstractFuture, java.lang.Object obj, java.lang.Object obj2);

        abstract boolean casWaiters(com.google.common.util.concurrent.AbstractFuture<?> abstractFuture, com.google.common.util.concurrent.AbstractFuture.Waiter waiter, com.google.common.util.concurrent.AbstractFuture.Waiter waiter2);

        abstract void putNext(com.google.common.util.concurrent.AbstractFuture.Waiter waiter, com.google.common.util.concurrent.AbstractFuture.Waiter waiter2);

        abstract void putThread(com.google.common.util.concurrent.AbstractFuture.Waiter waiter, java.lang.Thread thread);

        private AtomicHelper() {
        }
    }

    private static final class UnsafeAtomicHelper extends com.google.common.util.concurrent.AbstractFuture.AtomicHelper {
        static final long LISTENERS_OFFSET;
        static final sun.misc.Unsafe UNSAFE;
        static final long VALUE_OFFSET;
        static final long WAITERS_OFFSET;
        static final long WAITER_NEXT_OFFSET;
        static final long WAITER_THREAD_OFFSET;

        private UnsafeAtomicHelper() {
            super();
        }

        static {
            sun.misc.Unsafe unsafe;
            try {
                unsafe = sun.misc.Unsafe.getUnsafe();
            } catch (java.lang.SecurityException e) {
                try {
                    unsafe = (sun.misc.Unsafe) java.security.AccessController.doPrivileged(new java.security.PrivilegedExceptionAction<sun.misc.Unsafe>() { // from class: com.google.common.util.concurrent.AbstractFuture.UnsafeAtomicHelper.1
                        @Override // java.security.PrivilegedExceptionAction
                        public sun.misc.Unsafe run() throws java.lang.Exception {
                            for (java.lang.reflect.Field f : sun.misc.Unsafe.class.getDeclaredFields()) {
                                f.setAccessible(true);
                                java.lang.Object x = f.get(null);
                                if (sun.misc.Unsafe.class.isInstance(x)) {
                                    return (sun.misc.Unsafe) sun.misc.Unsafe.class.cast(x);
                                }
                            }
                            throw new java.lang.NoSuchFieldError("the Unsafe");
                        }
                    });
                } catch (java.security.PrivilegedActionException e2) {
                    throw new java.lang.RuntimeException("Could not initialize intrinsics", e2.getCause());
                }
            }
            try {
                WAITERS_OFFSET = unsafe.objectFieldOffset(com.google.common.util.concurrent.AbstractFuture.class.getDeclaredField("waiters"));
                LISTENERS_OFFSET = unsafe.objectFieldOffset(com.google.common.util.concurrent.AbstractFuture.class.getDeclaredField("listeners"));
                VALUE_OFFSET = unsafe.objectFieldOffset(com.google.common.util.concurrent.AbstractFuture.class.getDeclaredField("value"));
                WAITER_THREAD_OFFSET = unsafe.objectFieldOffset(com.google.common.util.concurrent.AbstractFuture.Waiter.class.getDeclaredField("thread"));
                WAITER_NEXT_OFFSET = unsafe.objectFieldOffset(com.google.common.util.concurrent.AbstractFuture.Waiter.class.getDeclaredField("next"));
                UNSAFE = unsafe;
            } catch (java.lang.Exception e3) {
                com.google.common.base.Throwables.throwIfUnchecked(e3);
                throw new java.lang.RuntimeException(e3);
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        void putThread(com.google.common.util.concurrent.AbstractFuture.Waiter waiter, java.lang.Thread newValue) {
            UNSAFE.putObject(waiter, WAITER_THREAD_OFFSET, newValue);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        void putNext(com.google.common.util.concurrent.AbstractFuture.Waiter waiter, com.google.common.util.concurrent.AbstractFuture.Waiter newValue) {
            UNSAFE.putObject(waiter, WAITER_NEXT_OFFSET, newValue);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        boolean casWaiters(com.google.common.util.concurrent.AbstractFuture<?> future, com.google.common.util.concurrent.AbstractFuture.Waiter expect, com.google.common.util.concurrent.AbstractFuture.Waiter update) {
            return UNSAFE.compareAndSwapObject(future, WAITERS_OFFSET, expect, update);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        boolean casListeners(com.google.common.util.concurrent.AbstractFuture<?> future, com.google.common.util.concurrent.AbstractFuture.Listener expect, com.google.common.util.concurrent.AbstractFuture.Listener update) {
            return UNSAFE.compareAndSwapObject(future, LISTENERS_OFFSET, expect, update);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        boolean casValue(com.google.common.util.concurrent.AbstractFuture<?> future, java.lang.Object expect, java.lang.Object update) {
            return UNSAFE.compareAndSwapObject(future, VALUE_OFFSET, expect, update);
        }
    }

    private static final class SafeAtomicHelper extends com.google.common.util.concurrent.AbstractFuture.AtomicHelper {
        final java.util.concurrent.atomic.AtomicReferenceFieldUpdater<com.google.common.util.concurrent.AbstractFuture, com.google.common.util.concurrent.AbstractFuture.Listener> listenersUpdater;
        final java.util.concurrent.atomic.AtomicReferenceFieldUpdater<com.google.common.util.concurrent.AbstractFuture, java.lang.Object> valueUpdater;
        final java.util.concurrent.atomic.AtomicReferenceFieldUpdater<com.google.common.util.concurrent.AbstractFuture.Waiter, com.google.common.util.concurrent.AbstractFuture.Waiter> waiterNextUpdater;
        final java.util.concurrent.atomic.AtomicReferenceFieldUpdater<com.google.common.util.concurrent.AbstractFuture.Waiter, java.lang.Thread> waiterThreadUpdater;
        final java.util.concurrent.atomic.AtomicReferenceFieldUpdater<com.google.common.util.concurrent.AbstractFuture, com.google.common.util.concurrent.AbstractFuture.Waiter> waitersUpdater;

        SafeAtomicHelper(java.util.concurrent.atomic.AtomicReferenceFieldUpdater<com.google.common.util.concurrent.AbstractFuture.Waiter, java.lang.Thread> waiterThreadUpdater, java.util.concurrent.atomic.AtomicReferenceFieldUpdater<com.google.common.util.concurrent.AbstractFuture.Waiter, com.google.common.util.concurrent.AbstractFuture.Waiter> waiterNextUpdater, java.util.concurrent.atomic.AtomicReferenceFieldUpdater<com.google.common.util.concurrent.AbstractFuture, com.google.common.util.concurrent.AbstractFuture.Waiter> waitersUpdater, java.util.concurrent.atomic.AtomicReferenceFieldUpdater<com.google.common.util.concurrent.AbstractFuture, com.google.common.util.concurrent.AbstractFuture.Listener> listenersUpdater, java.util.concurrent.atomic.AtomicReferenceFieldUpdater<com.google.common.util.concurrent.AbstractFuture, java.lang.Object> valueUpdater) {
            super();
            this.waiterThreadUpdater = waiterThreadUpdater;
            this.waiterNextUpdater = waiterNextUpdater;
            this.waitersUpdater = waitersUpdater;
            this.listenersUpdater = listenersUpdater;
            this.valueUpdater = valueUpdater;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        void putThread(com.google.common.util.concurrent.AbstractFuture.Waiter waiter, java.lang.Thread newValue) {
            this.waiterThreadUpdater.lazySet(waiter, newValue);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        void putNext(com.google.common.util.concurrent.AbstractFuture.Waiter waiter, com.google.common.util.concurrent.AbstractFuture.Waiter newValue) {
            this.waiterNextUpdater.lazySet(waiter, newValue);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        boolean casWaiters(com.google.common.util.concurrent.AbstractFuture<?> future, com.google.common.util.concurrent.AbstractFuture.Waiter expect, com.google.common.util.concurrent.AbstractFuture.Waiter update) {
            return this.waitersUpdater.compareAndSet(future, expect, update);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        boolean casListeners(com.google.common.util.concurrent.AbstractFuture<?> future, com.google.common.util.concurrent.AbstractFuture.Listener expect, com.google.common.util.concurrent.AbstractFuture.Listener update) {
            return this.listenersUpdater.compareAndSet(future, expect, update);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        boolean casValue(com.google.common.util.concurrent.AbstractFuture<?> future, java.lang.Object expect, java.lang.Object update) {
            return this.valueUpdater.compareAndSet(future, expect, update);
        }
    }

    private static final class SynchronizedHelper extends com.google.common.util.concurrent.AbstractFuture.AtomicHelper {
        private SynchronizedHelper() {
            super();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        void putThread(com.google.common.util.concurrent.AbstractFuture.Waiter waiter, java.lang.Thread newValue) {
            waiter.thread = newValue;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        void putNext(com.google.common.util.concurrent.AbstractFuture.Waiter waiter, com.google.common.util.concurrent.AbstractFuture.Waiter newValue) {
            waiter.next = newValue;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        boolean casWaiters(com.google.common.util.concurrent.AbstractFuture<?> future, com.google.common.util.concurrent.AbstractFuture.Waiter expect, com.google.common.util.concurrent.AbstractFuture.Waiter update) {
            synchronized (future) {
                if (((com.google.common.util.concurrent.AbstractFuture) future).waiters == expect) {
                    ((com.google.common.util.concurrent.AbstractFuture) future).waiters = update;
                    return true;
                }
                return false;
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        boolean casListeners(com.google.common.util.concurrent.AbstractFuture<?> future, com.google.common.util.concurrent.AbstractFuture.Listener expect, com.google.common.util.concurrent.AbstractFuture.Listener update) {
            synchronized (future) {
                if (((com.google.common.util.concurrent.AbstractFuture) future).listeners == expect) {
                    ((com.google.common.util.concurrent.AbstractFuture) future).listeners = update;
                    return true;
                }
                return false;
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        boolean casValue(com.google.common.util.concurrent.AbstractFuture<?> future, java.lang.Object expect, java.lang.Object update) {
            synchronized (future) {
                if (((com.google.common.util.concurrent.AbstractFuture) future).value == expect) {
                    ((com.google.common.util.concurrent.AbstractFuture) future).value = update;
                    return true;
                }
                return false;
            }
        }
    }

    private static java.util.concurrent.CancellationException cancellationExceptionWithCause(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String message, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Throwable cause) {
        java.util.concurrent.CancellationException exception = new java.util.concurrent.CancellationException(message);
        exception.initCause(cause);
        return exception;
    }
}
