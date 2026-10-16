package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class AbstractService implements com.google.common.util.concurrent.Service {
    private static final com.google.common.util.concurrent.ListenerCallQueue.Event<com.google.common.util.concurrent.Service.Listener> STARTING_EVENT = new com.google.common.util.concurrent.ListenerCallQueue.Event<com.google.common.util.concurrent.Service.Listener>() { // from class: com.google.common.util.concurrent.AbstractService.1
        @Override // com.google.common.util.concurrent.ListenerCallQueue.Event
        public void call(com.google.common.util.concurrent.Service.Listener listener) {
            listener.starting();
        }

        public java.lang.String toString() {
            return "starting()";
        }
    };
    private static final com.google.common.util.concurrent.ListenerCallQueue.Event<com.google.common.util.concurrent.Service.Listener> RUNNING_EVENT = new com.google.common.util.concurrent.ListenerCallQueue.Event<com.google.common.util.concurrent.Service.Listener>() { // from class: com.google.common.util.concurrent.AbstractService.2
        @Override // com.google.common.util.concurrent.ListenerCallQueue.Event
        public void call(com.google.common.util.concurrent.Service.Listener listener) {
            listener.running();
        }

        public java.lang.String toString() {
            return "running()";
        }
    };
    private static final com.google.common.util.concurrent.ListenerCallQueue.Event<com.google.common.util.concurrent.Service.Listener> STOPPING_FROM_STARTING_EVENT = stoppingEvent(com.google.common.util.concurrent.Service.State.STARTING);
    private static final com.google.common.util.concurrent.ListenerCallQueue.Event<com.google.common.util.concurrent.Service.Listener> STOPPING_FROM_RUNNING_EVENT = stoppingEvent(com.google.common.util.concurrent.Service.State.RUNNING);
    private static final com.google.common.util.concurrent.ListenerCallQueue.Event<com.google.common.util.concurrent.Service.Listener> TERMINATED_FROM_NEW_EVENT = terminatedEvent(com.google.common.util.concurrent.Service.State.NEW);
    private static final com.google.common.util.concurrent.ListenerCallQueue.Event<com.google.common.util.concurrent.Service.Listener> TERMINATED_FROM_STARTING_EVENT = terminatedEvent(com.google.common.util.concurrent.Service.State.STARTING);
    private static final com.google.common.util.concurrent.ListenerCallQueue.Event<com.google.common.util.concurrent.Service.Listener> TERMINATED_FROM_RUNNING_EVENT = terminatedEvent(com.google.common.util.concurrent.Service.State.RUNNING);
    private static final com.google.common.util.concurrent.ListenerCallQueue.Event<com.google.common.util.concurrent.Service.Listener> TERMINATED_FROM_STOPPING_EVENT = terminatedEvent(com.google.common.util.concurrent.Service.State.STOPPING);
    private final com.google.common.util.concurrent.Monitor monitor = new com.google.common.util.concurrent.Monitor();
    private final com.google.common.util.concurrent.Monitor.Guard isStartable = new com.google.common.util.concurrent.AbstractService.IsStartableGuard();
    private final com.google.common.util.concurrent.Monitor.Guard isStoppable = new com.google.common.util.concurrent.AbstractService.IsStoppableGuard();
    private final com.google.common.util.concurrent.Monitor.Guard hasReachedRunning = new com.google.common.util.concurrent.AbstractService.HasReachedRunningGuard();
    private final com.google.common.util.concurrent.Monitor.Guard isStopped = new com.google.common.util.concurrent.AbstractService.IsStoppedGuard();
    private final com.google.common.util.concurrent.ListenerCallQueue<com.google.common.util.concurrent.Service.Listener> listeners = new com.google.common.util.concurrent.ListenerCallQueue<>();
    private volatile com.google.common.util.concurrent.AbstractService.StateSnapshot snapshot = new com.google.common.util.concurrent.AbstractService.StateSnapshot(com.google.common.util.concurrent.Service.State.NEW);

    protected abstract void doStart();

    protected abstract void doStop();

    private static com.google.common.util.concurrent.ListenerCallQueue.Event<com.google.common.util.concurrent.Service.Listener> terminatedEvent(final com.google.common.util.concurrent.Service.State from) {
        return new com.google.common.util.concurrent.ListenerCallQueue.Event<com.google.common.util.concurrent.Service.Listener>() { // from class: com.google.common.util.concurrent.AbstractService.3
            @Override // com.google.common.util.concurrent.ListenerCallQueue.Event
            public void call(com.google.common.util.concurrent.Service.Listener listener) {
                listener.terminated(from);
            }

            public java.lang.String toString() {
                java.lang.String strValueOf = java.lang.String.valueOf(from);
                return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 21).append("terminated({from = ").append(strValueOf).append("})").toString();
            }
        };
    }

    private static com.google.common.util.concurrent.ListenerCallQueue.Event<com.google.common.util.concurrent.Service.Listener> stoppingEvent(final com.google.common.util.concurrent.Service.State from) {
        return new com.google.common.util.concurrent.ListenerCallQueue.Event<com.google.common.util.concurrent.Service.Listener>() { // from class: com.google.common.util.concurrent.AbstractService.4
            @Override // com.google.common.util.concurrent.ListenerCallQueue.Event
            public void call(com.google.common.util.concurrent.Service.Listener listener) {
                listener.stopping(from);
            }

            public java.lang.String toString() {
                java.lang.String strValueOf = java.lang.String.valueOf(from);
                return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 19).append("stopping({from = ").append(strValueOf).append("})").toString();
            }
        };
    }

    private final class IsStartableGuard extends com.google.common.util.concurrent.Monitor.Guard {
        IsStartableGuard() {
            super(com.google.common.util.concurrent.AbstractService.this.monitor);
        }

        @Override // com.google.common.util.concurrent.Monitor.Guard
        public boolean isSatisfied() {
            return com.google.common.util.concurrent.AbstractService.this.state() == com.google.common.util.concurrent.Service.State.NEW;
        }
    }

    private final class IsStoppableGuard extends com.google.common.util.concurrent.Monitor.Guard {
        IsStoppableGuard() {
            super(com.google.common.util.concurrent.AbstractService.this.monitor);
        }

        @Override // com.google.common.util.concurrent.Monitor.Guard
        public boolean isSatisfied() {
            return com.google.common.util.concurrent.AbstractService.this.state().compareTo(com.google.common.util.concurrent.Service.State.RUNNING) <= 0;
        }
    }

    private final class HasReachedRunningGuard extends com.google.common.util.concurrent.Monitor.Guard {
        HasReachedRunningGuard() {
            super(com.google.common.util.concurrent.AbstractService.this.monitor);
        }

        @Override // com.google.common.util.concurrent.Monitor.Guard
        public boolean isSatisfied() {
            return com.google.common.util.concurrent.AbstractService.this.state().compareTo(com.google.common.util.concurrent.Service.State.RUNNING) >= 0;
        }
    }

    private final class IsStoppedGuard extends com.google.common.util.concurrent.Monitor.Guard {
        IsStoppedGuard() {
            super(com.google.common.util.concurrent.AbstractService.this.monitor);
        }

        @Override // com.google.common.util.concurrent.Monitor.Guard
        public boolean isSatisfied() {
            return com.google.common.util.concurrent.AbstractService.this.state().isTerminal();
        }
    }

    protected AbstractService() {
    }

    protected void doCancelStart() {
    }

    @Override // com.google.common.util.concurrent.Service
    public final com.google.common.util.concurrent.Service startAsync() {
        if (this.monitor.enterIf(this.isStartable)) {
            try {
                this.snapshot = new com.google.common.util.concurrent.AbstractService.StateSnapshot(com.google.common.util.concurrent.Service.State.STARTING);
                enqueueStartingEvent();
                doStart();
            } finally {
                try {
                    return this;
                } finally {
                }
            }
            return this;
        }
        java.lang.String strValueOf = java.lang.String.valueOf(this);
        throw new java.lang.IllegalStateException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 33).append("Service ").append(strValueOf).append(" has already been started").toString());
    }

    @Override // com.google.common.util.concurrent.Service
    public final com.google.common.util.concurrent.Service stopAsync() {
        if (this.monitor.enterIf(this.isStoppable)) {
            try {
                com.google.common.util.concurrent.Service.State previous = state();
                switch (com.google.common.util.concurrent.AbstractService.AnonymousClass6.$SwitchMap$com$google$common$util$concurrent$Service$State[previous.ordinal()]) {
                    case 1:
                        this.snapshot = new com.google.common.util.concurrent.AbstractService.StateSnapshot(com.google.common.util.concurrent.Service.State.TERMINATED);
                        enqueueTerminatedEvent(com.google.common.util.concurrent.Service.State.NEW);
                        break;
                    case 2:
                        this.snapshot = new com.google.common.util.concurrent.AbstractService.StateSnapshot(com.google.common.util.concurrent.Service.State.STARTING, true, null);
                        enqueueStoppingEvent(com.google.common.util.concurrent.Service.State.STARTING);
                        doCancelStart();
                        break;
                    case 3:
                        this.snapshot = new com.google.common.util.concurrent.AbstractService.StateSnapshot(com.google.common.util.concurrent.Service.State.STOPPING);
                        enqueueStoppingEvent(com.google.common.util.concurrent.Service.State.RUNNING);
                        doStop();
                        break;
                    case 4:
                    case 5:
                    case 6:
                        java.lang.String strValueOf = java.lang.String.valueOf(previous);
                        throw new java.lang.AssertionError(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 45).append("isStoppable is incorrectly implemented, saw: ").append(strValueOf).toString());
                }
            } finally {
                try {
                } finally {
                }
            }
        }
        return this;
    }

    /* renamed from: com.google.common.util.concurrent.AbstractService$6, reason: invalid class name */
    static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] $SwitchMap$com$google$common$util$concurrent$Service$State;

        static {
            int[] iArr = new int[com.google.common.util.concurrent.Service.State.values().length];
            $SwitchMap$com$google$common$util$concurrent$Service$State = iArr;
            try {
                iArr[com.google.common.util.concurrent.Service.State.NEW.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$common$util$concurrent$Service$State[com.google.common.util.concurrent.Service.State.STARTING.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$common$util$concurrent$Service$State[com.google.common.util.concurrent.Service.State.RUNNING.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$common$util$concurrent$Service$State[com.google.common.util.concurrent.Service.State.STOPPING.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$common$util$concurrent$Service$State[com.google.common.util.concurrent.Service.State.TERMINATED.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$common$util$concurrent$Service$State[com.google.common.util.concurrent.Service.State.FAILED.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError e6) {
            }
        }
    }

    @Override // com.google.common.util.concurrent.Service
    public final void awaitRunning() {
        this.monitor.enterWhenUninterruptibly(this.hasReachedRunning);
        try {
            checkCurrentState(com.google.common.util.concurrent.Service.State.RUNNING);
        } finally {
            this.monitor.leave();
        }
    }

    @Override // com.google.common.util.concurrent.Service
    public final void awaitRunning(long timeout, java.util.concurrent.TimeUnit unit) throws java.util.concurrent.TimeoutException {
        if (this.monitor.enterWhenUninterruptibly(this.hasReachedRunning, timeout, unit)) {
            try {
                checkCurrentState(com.google.common.util.concurrent.Service.State.RUNNING);
                return;
            } finally {
                this.monitor.leave();
            }
        }
        java.lang.String strValueOf = java.lang.String.valueOf(this);
        throw new java.util.concurrent.TimeoutException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 50).append("Timed out waiting for ").append(strValueOf).append(" to reach the RUNNING state.").toString());
    }

    @Override // com.google.common.util.concurrent.Service
    public final void awaitTerminated() {
        this.monitor.enterWhenUninterruptibly(this.isStopped);
        try {
            checkCurrentState(com.google.common.util.concurrent.Service.State.TERMINATED);
        } finally {
            this.monitor.leave();
        }
    }

    @Override // com.google.common.util.concurrent.Service
    public final void awaitTerminated(long timeout, java.util.concurrent.TimeUnit unit) throws java.util.concurrent.TimeoutException {
        if (this.monitor.enterWhenUninterruptibly(this.isStopped, timeout, unit)) {
            try {
                checkCurrentState(com.google.common.util.concurrent.Service.State.TERMINATED);
            } finally {
                this.monitor.leave();
            }
        } else {
            java.lang.String strValueOf = java.lang.String.valueOf(this);
            java.lang.String strValueOf2 = java.lang.String.valueOf(state());
            throw new java.util.concurrent.TimeoutException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 65 + java.lang.String.valueOf(strValueOf2).length()).append("Timed out waiting for ").append(strValueOf).append(" to reach a terminal state. Current state: ").append(strValueOf2).toString());
        }
    }

    private void checkCurrentState(com.google.common.util.concurrent.Service.State expected) {
        com.google.common.util.concurrent.Service.State actual = state();
        if (actual != expected) {
            if (actual == com.google.common.util.concurrent.Service.State.FAILED) {
                java.lang.String strValueOf = java.lang.String.valueOf(this);
                java.lang.String strValueOf2 = java.lang.String.valueOf(expected);
                throw new java.lang.IllegalStateException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 56 + java.lang.String.valueOf(strValueOf2).length()).append("Expected the service ").append(strValueOf).append(" to be ").append(strValueOf2).append(", but the service has FAILED").toString(), failureCause());
            }
            java.lang.String strValueOf3 = java.lang.String.valueOf(this);
            java.lang.String strValueOf4 = java.lang.String.valueOf(expected);
            java.lang.String strValueOf5 = java.lang.String.valueOf(actual);
            throw new java.lang.IllegalStateException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf3).length() + 38 + java.lang.String.valueOf(strValueOf4).length() + java.lang.String.valueOf(strValueOf5).length()).append("Expected the service ").append(strValueOf3).append(" to be ").append(strValueOf4).append(", but was ").append(strValueOf5).toString());
        }
    }

    protected final void notifyStarted() {
        this.monitor.enter();
        try {
            if (this.snapshot.state != com.google.common.util.concurrent.Service.State.STARTING) {
                java.lang.String strValueOf = java.lang.String.valueOf(this.snapshot.state);
                java.lang.IllegalStateException failure = new java.lang.IllegalStateException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 43).append("Cannot notifyStarted() when the service is ").append(strValueOf).toString());
                notifyFailed(failure);
                throw failure;
            }
            if (this.snapshot.shutdownWhenStartupFinishes) {
                this.snapshot = new com.google.common.util.concurrent.AbstractService.StateSnapshot(com.google.common.util.concurrent.Service.State.STOPPING);
                doStop();
            } else {
                this.snapshot = new com.google.common.util.concurrent.AbstractService.StateSnapshot(com.google.common.util.concurrent.Service.State.RUNNING);
                enqueueRunningEvent();
            }
        } finally {
            this.monitor.leave();
            dispatchListenerEvents();
        }
    }

    protected final void notifyStopped() {
        this.monitor.enter();
        try {
            com.google.common.util.concurrent.Service.State previous = state();
            switch (com.google.common.util.concurrent.AbstractService.AnonymousClass6.$SwitchMap$com$google$common$util$concurrent$Service$State[previous.ordinal()]) {
                case 1:
                case 5:
                case 6:
                    java.lang.String strValueOf = java.lang.String.valueOf(previous);
                    throw new java.lang.IllegalStateException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 43).append("Cannot notifyStopped() when the service is ").append(strValueOf).toString());
                case 2:
                case 3:
                case 4:
                    this.snapshot = new com.google.common.util.concurrent.AbstractService.StateSnapshot(com.google.common.util.concurrent.Service.State.TERMINATED);
                    enqueueTerminatedEvent(previous);
                    break;
            }
        } finally {
            this.monitor.leave();
            dispatchListenerEvents();
        }
    }

    protected final void notifyFailed(java.lang.Throwable cause) {
        com.google.common.base.Preconditions.checkNotNull(cause);
        this.monitor.enter();
        try {
            com.google.common.util.concurrent.Service.State previous = state();
            int i = com.google.common.util.concurrent.AbstractService.AnonymousClass6.$SwitchMap$com$google$common$util$concurrent$Service$State[previous.ordinal()];
            if (i != 1) {
                if (i == 2 || i == 3 || i == 4) {
                    this.snapshot = new com.google.common.util.concurrent.AbstractService.StateSnapshot(com.google.common.util.concurrent.Service.State.FAILED, false, cause);
                    enqueueFailedEvent(previous, cause);
                } else if (i != 5) {
                }
                return;
            }
            java.lang.String strValueOf = java.lang.String.valueOf(previous);
            throw new java.lang.IllegalStateException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 22).append("Failed while in state:").append(strValueOf).toString(), cause);
        } finally {
            this.monitor.leave();
            dispatchListenerEvents();
        }
    }

    @Override // com.google.common.util.concurrent.Service
    public final boolean isRunning() {
        return state() == com.google.common.util.concurrent.Service.State.RUNNING;
    }

    @Override // com.google.common.util.concurrent.Service
    public final com.google.common.util.concurrent.Service.State state() {
        return this.snapshot.externalState();
    }

    @Override // com.google.common.util.concurrent.Service
    public final java.lang.Throwable failureCause() {
        return this.snapshot.failureCause();
    }

    @Override // com.google.common.util.concurrent.Service
    public final void addListener(com.google.common.util.concurrent.Service.Listener listener, java.util.concurrent.Executor executor) {
        this.listeners.addListener(listener, executor);
    }

    public java.lang.String toString() {
        java.lang.String simpleName = getClass().getSimpleName();
        java.lang.String strValueOf = java.lang.String.valueOf(state());
        return new java.lang.StringBuilder(java.lang.String.valueOf(simpleName).length() + 3 + java.lang.String.valueOf(strValueOf).length()).append(simpleName).append(" [").append(strValueOf).append("]").toString();
    }

    private void dispatchListenerEvents() {
        if (!this.monitor.isOccupiedByCurrentThread()) {
            this.listeners.dispatch();
        }
    }

    private void enqueueStartingEvent() {
        this.listeners.enqueue(STARTING_EVENT);
    }

    private void enqueueRunningEvent() {
        this.listeners.enqueue(RUNNING_EVENT);
    }

    private void enqueueStoppingEvent(com.google.common.util.concurrent.Service.State from) {
        if (from == com.google.common.util.concurrent.Service.State.STARTING) {
            this.listeners.enqueue(STOPPING_FROM_STARTING_EVENT);
        } else {
            if (from == com.google.common.util.concurrent.Service.State.RUNNING) {
                this.listeners.enqueue(STOPPING_FROM_RUNNING_EVENT);
                return;
            }
            throw new java.lang.AssertionError();
        }
    }

    private void enqueueTerminatedEvent(com.google.common.util.concurrent.Service.State from) {
        switch (com.google.common.util.concurrent.AbstractService.AnonymousClass6.$SwitchMap$com$google$common$util$concurrent$Service$State[from.ordinal()]) {
            case 1:
                this.listeners.enqueue(TERMINATED_FROM_NEW_EVENT);
                return;
            case 2:
                this.listeners.enqueue(TERMINATED_FROM_STARTING_EVENT);
                return;
            case 3:
                this.listeners.enqueue(TERMINATED_FROM_RUNNING_EVENT);
                return;
            case 4:
                this.listeners.enqueue(TERMINATED_FROM_STOPPING_EVENT);
                return;
            case 5:
            case 6:
                throw new java.lang.AssertionError();
            default:
                return;
        }
    }

    private void enqueueFailedEvent(final com.google.common.util.concurrent.Service.State from, final java.lang.Throwable cause) {
        this.listeners.enqueue(new com.google.common.util.concurrent.ListenerCallQueue.Event<com.google.common.util.concurrent.Service.Listener>(this) { // from class: com.google.common.util.concurrent.AbstractService.5
            @Override // com.google.common.util.concurrent.ListenerCallQueue.Event
            public void call(com.google.common.util.concurrent.Service.Listener listener) {
                listener.failed(from, cause);
            }

            public java.lang.String toString() {
                java.lang.String strValueOf = java.lang.String.valueOf(from);
                java.lang.String strValueOf2 = java.lang.String.valueOf(cause);
                return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 27 + java.lang.String.valueOf(strValueOf2).length()).append("failed({from = ").append(strValueOf).append(", cause = ").append(strValueOf2).append("})").toString();
            }
        });
    }

    private static final class StateSnapshot {

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        final java.lang.Throwable failure;
        final boolean shutdownWhenStartupFinishes;
        final com.google.common.util.concurrent.Service.State state;

        StateSnapshot(com.google.common.util.concurrent.Service.State internalState) {
            this(internalState, false, null);
        }

        StateSnapshot(com.google.common.util.concurrent.Service.State internalState, boolean shutdownWhenStartupFinishes, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Throwable failure) {
            com.google.common.base.Preconditions.checkArgument(!shutdownWhenStartupFinishes || internalState == com.google.common.util.concurrent.Service.State.STARTING, "shutdownWhenStartupFinishes can only be set if state is STARTING. Got %s instead.", internalState);
            com.google.common.base.Preconditions.checkArgument(!((internalState == com.google.common.util.concurrent.Service.State.FAILED) ^ (failure != null)), "A failure cause should be set if and only if the state is failed.  Got %s and %s instead.", internalState, failure);
            this.state = internalState;
            this.shutdownWhenStartupFinishes = shutdownWhenStartupFinishes;
            this.failure = failure;
        }

        com.google.common.util.concurrent.Service.State externalState() {
            if (this.shutdownWhenStartupFinishes && this.state == com.google.common.util.concurrent.Service.State.STARTING) {
                return com.google.common.util.concurrent.Service.State.STOPPING;
            }
            return this.state;
        }

        java.lang.Throwable failureCause() {
            com.google.common.base.Preconditions.checkState(this.state == com.google.common.util.concurrent.Service.State.FAILED, "failureCause() is only valid if the service has failed, service is %s", this.state);
            return this.failure;
        }
    }
}
