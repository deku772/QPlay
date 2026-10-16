package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class ServiceManager implements com.google.common.util.concurrent.ServiceManagerBridge {
    private final com.google.common.collect.ImmutableList<com.google.common.util.concurrent.Service> services;
    private final com.google.common.util.concurrent.ServiceManager.ServiceManagerState state;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(com.google.common.util.concurrent.ServiceManager.class.getName());
    private static final com.google.common.util.concurrent.ListenerCallQueue.Event<com.google.common.util.concurrent.ServiceManager.Listener> HEALTHY_EVENT = new com.google.common.util.concurrent.ListenerCallQueue.Event<com.google.common.util.concurrent.ServiceManager.Listener>() { // from class: com.google.common.util.concurrent.ServiceManager.1
        @Override // com.google.common.util.concurrent.ListenerCallQueue.Event
        public void call(com.google.common.util.concurrent.ServiceManager.Listener listener) {
            listener.healthy();
        }

        public java.lang.String toString() {
            return "healthy()";
        }
    };
    private static final com.google.common.util.concurrent.ListenerCallQueue.Event<com.google.common.util.concurrent.ServiceManager.Listener> STOPPED_EVENT = new com.google.common.util.concurrent.ListenerCallQueue.Event<com.google.common.util.concurrent.ServiceManager.Listener>() { // from class: com.google.common.util.concurrent.ServiceManager.2
        @Override // com.google.common.util.concurrent.ListenerCallQueue.Event
        public void call(com.google.common.util.concurrent.ServiceManager.Listener listener) {
            listener.stopped();
        }

        public java.lang.String toString() {
            return "stopped()";
        }
    };

    public static abstract class Listener {
        public void healthy() {
        }

        public void stopped() {
        }

        public void failure(com.google.common.util.concurrent.Service service) {
        }
    }

    public ServiceManager(java.lang.Iterable<? extends com.google.common.util.concurrent.Service> services) {
        com.google.common.collect.ImmutableList<com.google.common.util.concurrent.Service> copy = com.google.common.collect.ImmutableList.copyOf(services);
        if (copy.isEmpty()) {
            logger.log(java.util.logging.Level.WARNING, "ServiceManager configured with no services.  Is your application configured properly?", (java.lang.Throwable) new com.google.common.util.concurrent.ServiceManager.EmptyServiceManagerWarning());
            copy = com.google.common.collect.ImmutableList.of(new com.google.common.util.concurrent.ServiceManager.NoOpService());
        }
        com.google.common.util.concurrent.ServiceManager.ServiceManagerState serviceManagerState = new com.google.common.util.concurrent.ServiceManager.ServiceManagerState(copy);
        this.state = serviceManagerState;
        this.services = copy;
        java.lang.ref.WeakReference<com.google.common.util.concurrent.ServiceManager.ServiceManagerState> stateReference = new java.lang.ref.WeakReference<>(serviceManagerState);
        com.google.common.collect.UnmodifiableIterator<com.google.common.util.concurrent.Service> it = copy.iterator();
        while (it.hasNext()) {
            com.google.common.util.concurrent.Service service = it.next();
            service.addListener(new com.google.common.util.concurrent.ServiceManager.ServiceListener(service, stateReference), com.google.common.util.concurrent.MoreExecutors.directExecutor());
            com.google.common.base.Preconditions.checkArgument(service.state() == com.google.common.util.concurrent.Service.State.NEW, "Can only manage NEW services, %s", service);
        }
        this.state.markReady();
    }

    public void addListener(com.google.common.util.concurrent.ServiceManager.Listener listener, java.util.concurrent.Executor executor) {
        this.state.addListener(listener, executor);
    }

    public com.google.common.util.concurrent.ServiceManager startAsync() {
        com.google.common.collect.UnmodifiableIterator<com.google.common.util.concurrent.Service> it = this.services.iterator();
        while (it.hasNext()) {
            com.google.common.util.concurrent.Service service = it.next();
            com.google.common.util.concurrent.Service.State state = service.state();
            com.google.common.base.Preconditions.checkState(state == com.google.common.util.concurrent.Service.State.NEW, "Service %s is %s, cannot start it.", service, state);
        }
        com.google.common.collect.UnmodifiableIterator<com.google.common.util.concurrent.Service> it2 = this.services.iterator();
        while (it2.hasNext()) {
            com.google.common.util.concurrent.Service service2 = it2.next();
            try {
                this.state.tryStartTiming(service2);
                service2.startAsync();
            } catch (java.lang.IllegalStateException e) {
                java.util.logging.Logger logger2 = logger;
                java.util.logging.Level level = java.util.logging.Level.WARNING;
                java.lang.String strValueOf = java.lang.String.valueOf(service2);
                logger2.log(level, new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 24).append("Unable to start Service ").append(strValueOf).toString(), (java.lang.Throwable) e);
            }
        }
        return this;
    }

    public void awaitHealthy() {
        this.state.awaitHealthy();
    }

    public void awaitHealthy(long timeout, java.util.concurrent.TimeUnit unit) throws java.util.concurrent.TimeoutException {
        this.state.awaitHealthy(timeout, unit);
    }

    public com.google.common.util.concurrent.ServiceManager stopAsync() {
        com.google.common.collect.UnmodifiableIterator<com.google.common.util.concurrent.Service> it = this.services.iterator();
        while (it.hasNext()) {
            com.google.common.util.concurrent.Service service = it.next();
            service.stopAsync();
        }
        return this;
    }

    public void awaitStopped() {
        this.state.awaitStopped();
    }

    public void awaitStopped(long timeout, java.util.concurrent.TimeUnit unit) throws java.util.concurrent.TimeoutException {
        this.state.awaitStopped(timeout, unit);
    }

    public boolean isHealthy() {
        com.google.common.collect.UnmodifiableIterator<com.google.common.util.concurrent.Service> it = this.services.iterator();
        while (it.hasNext()) {
            com.google.common.util.concurrent.Service service = it.next();
            if (!service.isRunning()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.common.util.concurrent.ServiceManagerBridge
    public com.google.common.collect.ImmutableSetMultimap<com.google.common.util.concurrent.Service.State, com.google.common.util.concurrent.Service> servicesByState() {
        return this.state.servicesByState();
    }

    public com.google.common.collect.ImmutableMap<com.google.common.util.concurrent.Service, java.lang.Long> startupTimes() {
        return this.state.startupTimes();
    }

    public java.lang.String toString() {
        return com.google.common.base.MoreObjects.toStringHelper((java.lang.Class<?>) com.google.common.util.concurrent.ServiceManager.class).add("services", com.google.common.collect.Collections2.filter(this.services, com.google.common.base.Predicates.not(com.google.common.base.Predicates.instanceOf(com.google.common.util.concurrent.ServiceManager.NoOpService.class)))).toString();
    }

    private static final class ServiceManagerState {
        final com.google.common.util.concurrent.Monitor.Guard awaitHealthGuard;
        final com.google.common.util.concurrent.ListenerCallQueue<com.google.common.util.concurrent.ServiceManager.Listener> listeners;
        final com.google.common.util.concurrent.Monitor monitor = new com.google.common.util.concurrent.Monitor();
        final int numberOfServices;
        boolean ready;
        final com.google.common.collect.SetMultimap<com.google.common.util.concurrent.Service.State, com.google.common.util.concurrent.Service> servicesByState;
        final java.util.Map<com.google.common.util.concurrent.Service, com.google.common.base.Stopwatch> startupTimers;
        final com.google.common.collect.Multiset<com.google.common.util.concurrent.Service.State> states;
        final com.google.common.util.concurrent.Monitor.Guard stoppedGuard;
        boolean transitioned;

        final class AwaitHealthGuard extends com.google.common.util.concurrent.Monitor.Guard {
            AwaitHealthGuard() {
                super(com.google.common.util.concurrent.ServiceManager.ServiceManagerState.this.monitor);
            }

            @Override // com.google.common.util.concurrent.Monitor.Guard
            public boolean isSatisfied() {
                return com.google.common.util.concurrent.ServiceManager.ServiceManagerState.this.states.count(com.google.common.util.concurrent.Service.State.RUNNING) == com.google.common.util.concurrent.ServiceManager.ServiceManagerState.this.numberOfServices || com.google.common.util.concurrent.ServiceManager.ServiceManagerState.this.states.contains(com.google.common.util.concurrent.Service.State.STOPPING) || com.google.common.util.concurrent.ServiceManager.ServiceManagerState.this.states.contains(com.google.common.util.concurrent.Service.State.TERMINATED) || com.google.common.util.concurrent.ServiceManager.ServiceManagerState.this.states.contains(com.google.common.util.concurrent.Service.State.FAILED);
            }
        }

        final class StoppedGuard extends com.google.common.util.concurrent.Monitor.Guard {
            StoppedGuard() {
                super(com.google.common.util.concurrent.ServiceManager.ServiceManagerState.this.monitor);
            }

            @Override // com.google.common.util.concurrent.Monitor.Guard
            public boolean isSatisfied() {
                return com.google.common.util.concurrent.ServiceManager.ServiceManagerState.this.states.count(com.google.common.util.concurrent.Service.State.TERMINATED) + com.google.common.util.concurrent.ServiceManager.ServiceManagerState.this.states.count(com.google.common.util.concurrent.Service.State.FAILED) == com.google.common.util.concurrent.ServiceManager.ServiceManagerState.this.numberOfServices;
            }
        }

        ServiceManagerState(com.google.common.collect.ImmutableCollection<com.google.common.util.concurrent.Service> services) {
            com.google.common.collect.SetMultimap<com.google.common.util.concurrent.Service.State, com.google.common.util.concurrent.Service> setMultimapBuild = com.google.common.collect.MultimapBuilder.enumKeys(com.google.common.util.concurrent.Service.State.class).linkedHashSetValues().build();
            this.servicesByState = setMultimapBuild;
            this.states = setMultimapBuild.keys();
            this.startupTimers = com.google.common.collect.Maps.newIdentityHashMap();
            this.awaitHealthGuard = new com.google.common.util.concurrent.ServiceManager.ServiceManagerState.AwaitHealthGuard();
            this.stoppedGuard = new com.google.common.util.concurrent.ServiceManager.ServiceManagerState.StoppedGuard();
            this.listeners = new com.google.common.util.concurrent.ListenerCallQueue<>();
            this.numberOfServices = services.size();
            setMultimapBuild.putAll(com.google.common.util.concurrent.Service.State.NEW, services);
        }

        void tryStartTiming(com.google.common.util.concurrent.Service service) {
            this.monitor.enter();
            try {
                com.google.common.base.Stopwatch stopwatch = this.startupTimers.get(service);
                if (stopwatch == null) {
                    this.startupTimers.put(service, com.google.common.base.Stopwatch.createStarted());
                }
            } finally {
                this.monitor.leave();
            }
        }

        void markReady() {
            this.monitor.enter();
            try {
                if (!this.transitioned) {
                    this.ready = true;
                    return;
                }
                java.util.List<com.google.common.util.concurrent.Service> servicesInBadStates = com.google.common.collect.Lists.newArrayList();
                com.google.common.collect.UnmodifiableIterator<com.google.common.util.concurrent.Service> it = servicesByState().values().iterator();
                while (it.hasNext()) {
                    com.google.common.util.concurrent.Service service = it.next();
                    if (service.state() != com.google.common.util.concurrent.Service.State.NEW) {
                        servicesInBadStates.add(service);
                    }
                }
                java.lang.String strValueOf = java.lang.String.valueOf(servicesInBadStates);
                throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 89).append("Services started transitioning asynchronously before the ServiceManager was constructed: ").append(strValueOf).toString());
            } finally {
                this.monitor.leave();
            }
        }

        void addListener(com.google.common.util.concurrent.ServiceManager.Listener listener, java.util.concurrent.Executor executor) {
            this.listeners.addListener(listener, executor);
        }

        void awaitHealthy() {
            this.monitor.enterWhenUninterruptibly(this.awaitHealthGuard);
            try {
                checkHealthy();
            } finally {
                this.monitor.leave();
            }
        }

        void awaitHealthy(long timeout, java.util.concurrent.TimeUnit unit) throws java.util.concurrent.TimeoutException {
            this.monitor.enter();
            try {
                if (!this.monitor.waitForUninterruptibly(this.awaitHealthGuard, timeout, unit)) {
                    java.lang.String strValueOf = java.lang.String.valueOf(com.google.common.collect.Multimaps.filterKeys((com.google.common.collect.SetMultimap) this.servicesByState, com.google.common.base.Predicates.in(com.google.common.collect.ImmutableSet.of(com.google.common.util.concurrent.Service.State.NEW, com.google.common.util.concurrent.Service.State.STARTING))));
                    throw new java.util.concurrent.TimeoutException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 93).append("Timeout waiting for the services to become healthy. The following services have not started: ").append(strValueOf).toString());
                }
                checkHealthy();
            } finally {
                this.monitor.leave();
            }
        }

        void awaitStopped() {
            this.monitor.enterWhenUninterruptibly(this.stoppedGuard);
            this.monitor.leave();
        }

        void awaitStopped(long timeout, java.util.concurrent.TimeUnit unit) throws java.util.concurrent.TimeoutException {
            this.monitor.enter();
            try {
                if (!this.monitor.waitForUninterruptibly(this.stoppedGuard, timeout, unit)) {
                    java.lang.String strValueOf = java.lang.String.valueOf(com.google.common.collect.Multimaps.filterKeys((com.google.common.collect.SetMultimap) this.servicesByState, com.google.common.base.Predicates.not(com.google.common.base.Predicates.in(java.util.EnumSet.of(com.google.common.util.concurrent.Service.State.TERMINATED, com.google.common.util.concurrent.Service.State.FAILED)))));
                    throw new java.util.concurrent.TimeoutException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 83).append("Timeout waiting for the services to stop. The following services have not stopped: ").append(strValueOf).toString());
                }
            } finally {
                this.monitor.leave();
            }
        }

        com.google.common.collect.ImmutableSetMultimap<com.google.common.util.concurrent.Service.State, com.google.common.util.concurrent.Service> servicesByState() {
            com.google.common.collect.ImmutableSetMultimap.Builder<com.google.common.util.concurrent.Service.State, com.google.common.util.concurrent.Service> builder = com.google.common.collect.ImmutableSetMultimap.builder();
            this.monitor.enter();
            try {
                for (java.util.Map.Entry<? extends com.google.common.util.concurrent.Service.State, ? extends com.google.common.util.concurrent.Service> entry : this.servicesByState.entries()) {
                    if (!(entry.getValue() instanceof com.google.common.util.concurrent.ServiceManager.NoOpService)) {
                        builder.put(entry);
                    }
                }
                this.monitor.leave();
                return builder.build();
            } catch (java.lang.Throwable th) {
                this.monitor.leave();
                throw th;
            }
        }

        com.google.common.collect.ImmutableMap<com.google.common.util.concurrent.Service, java.lang.Long> startupTimes() {
            this.monitor.enter();
            try {
                java.util.List<java.util.Map.Entry<com.google.common.util.concurrent.Service, java.lang.Long>> loadTimes = com.google.common.collect.Lists.newArrayListWithCapacity(this.startupTimers.size());
                for (java.util.Map.Entry<com.google.common.util.concurrent.Service, com.google.common.base.Stopwatch> entry : this.startupTimers.entrySet()) {
                    com.google.common.util.concurrent.Service service = entry.getKey();
                    com.google.common.base.Stopwatch stopWatch = entry.getValue();
                    if (!stopWatch.isRunning() && !(service instanceof com.google.common.util.concurrent.ServiceManager.NoOpService)) {
                        loadTimes.add(com.google.common.collect.Maps.immutableEntry(service, java.lang.Long.valueOf(stopWatch.elapsed(java.util.concurrent.TimeUnit.MILLISECONDS))));
                    }
                }
                this.monitor.leave();
                java.util.Collections.sort(loadTimes, com.google.common.collect.Ordering.natural().onResultOf(new com.google.common.base.Function<java.util.Map.Entry<com.google.common.util.concurrent.Service, java.lang.Long>, java.lang.Long>(this) { // from class: com.google.common.util.concurrent.ServiceManager.ServiceManagerState.1
                    @Override // com.google.common.base.Function
                    public java.lang.Long apply(java.util.Map.Entry<com.google.common.util.concurrent.Service, java.lang.Long> input) {
                        return input.getValue();
                    }
                }));
                return com.google.common.collect.ImmutableMap.copyOf(loadTimes);
            } catch (java.lang.Throwable th) {
                this.monitor.leave();
                throw th;
            }
        }

        void transitionService(com.google.common.util.concurrent.Service service, com.google.common.util.concurrent.Service.State from, com.google.common.util.concurrent.Service.State to) {
            com.google.common.base.Preconditions.checkNotNull(service);
            com.google.common.base.Preconditions.checkArgument(from != to);
            this.monitor.enter();
            try {
                this.transitioned = true;
                if (!this.ready) {
                    return;
                }
                com.google.common.base.Preconditions.checkState(this.servicesByState.remove(from, service), "Service %s not at the expected location in the state map %s", service, from);
                com.google.common.base.Preconditions.checkState(this.servicesByState.put(to, service), "Service %s in the state map unexpectedly at %s", service, to);
                com.google.common.base.Stopwatch stopwatch = this.startupTimers.get(service);
                if (stopwatch == null) {
                    stopwatch = com.google.common.base.Stopwatch.createStarted();
                    this.startupTimers.put(service, stopwatch);
                }
                if (to.compareTo(com.google.common.util.concurrent.Service.State.RUNNING) >= 0 && stopwatch.isRunning()) {
                    stopwatch.stop();
                    if (!(service instanceof com.google.common.util.concurrent.ServiceManager.NoOpService)) {
                        com.google.common.util.concurrent.ServiceManager.logger.log(java.util.logging.Level.FINE, "Started {0} in {1}.", new java.lang.Object[]{service, stopwatch});
                    }
                }
                if (to == com.google.common.util.concurrent.Service.State.FAILED) {
                    enqueueFailedEvent(service);
                }
                if (this.states.count(com.google.common.util.concurrent.Service.State.RUNNING) == this.numberOfServices) {
                    enqueueHealthyEvent();
                } else if (this.states.count(com.google.common.util.concurrent.Service.State.TERMINATED) + this.states.count(com.google.common.util.concurrent.Service.State.FAILED) == this.numberOfServices) {
                    enqueueStoppedEvent();
                }
            } finally {
                this.monitor.leave();
                dispatchListenerEvents();
            }
        }

        void enqueueStoppedEvent() {
            this.listeners.enqueue(com.google.common.util.concurrent.ServiceManager.STOPPED_EVENT);
        }

        void enqueueHealthyEvent() {
            this.listeners.enqueue(com.google.common.util.concurrent.ServiceManager.HEALTHY_EVENT);
        }

        void enqueueFailedEvent(final com.google.common.util.concurrent.Service service) {
            this.listeners.enqueue(new com.google.common.util.concurrent.ListenerCallQueue.Event<com.google.common.util.concurrent.ServiceManager.Listener>(this) { // from class: com.google.common.util.concurrent.ServiceManager.ServiceManagerState.2
                @Override // com.google.common.util.concurrent.ListenerCallQueue.Event
                public void call(com.google.common.util.concurrent.ServiceManager.Listener listener) {
                    listener.failure(service);
                }

                public java.lang.String toString() {
                    java.lang.String strValueOf = java.lang.String.valueOf(service);
                    return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 18).append("failed({service=").append(strValueOf).append("})").toString();
                }
            });
        }

        void dispatchListenerEvents() {
            com.google.common.base.Preconditions.checkState(!this.monitor.isOccupiedByCurrentThread(), "It is incorrect to execute listeners with the monitor held.");
            this.listeners.dispatch();
        }

        void checkHealthy() {
            if (this.states.count(com.google.common.util.concurrent.Service.State.RUNNING) != this.numberOfServices) {
                java.lang.String strValueOf = java.lang.String.valueOf(com.google.common.collect.Multimaps.filterKeys((com.google.common.collect.SetMultimap) this.servicesByState, com.google.common.base.Predicates.not(com.google.common.base.Predicates.equalTo(com.google.common.util.concurrent.Service.State.RUNNING))));
                java.lang.IllegalStateException exception = new java.lang.IllegalStateException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 79).append("Expected to be healthy after starting. The following services are not running: ").append(strValueOf).toString());
                throw exception;
            }
        }
    }

    private static final class ServiceListener extends com.google.common.util.concurrent.Service.Listener {
        final com.google.common.util.concurrent.Service service;
        final java.lang.ref.WeakReference<com.google.common.util.concurrent.ServiceManager.ServiceManagerState> state;

        ServiceListener(com.google.common.util.concurrent.Service service, java.lang.ref.WeakReference<com.google.common.util.concurrent.ServiceManager.ServiceManagerState> state) {
            this.service = service;
            this.state = state;
        }

        @Override // com.google.common.util.concurrent.Service.Listener
        public void starting() {
            com.google.common.util.concurrent.ServiceManager.ServiceManagerState state = this.state.get();
            if (state != null) {
                state.transitionService(this.service, com.google.common.util.concurrent.Service.State.NEW, com.google.common.util.concurrent.Service.State.STARTING);
                if (!(this.service instanceof com.google.common.util.concurrent.ServiceManager.NoOpService)) {
                    com.google.common.util.concurrent.ServiceManager.logger.log(java.util.logging.Level.FINE, "Starting {0}.", this.service);
                }
            }
        }

        @Override // com.google.common.util.concurrent.Service.Listener
        public void running() {
            com.google.common.util.concurrent.ServiceManager.ServiceManagerState state = this.state.get();
            if (state != null) {
                state.transitionService(this.service, com.google.common.util.concurrent.Service.State.STARTING, com.google.common.util.concurrent.Service.State.RUNNING);
            }
        }

        @Override // com.google.common.util.concurrent.Service.Listener
        public void stopping(com.google.common.util.concurrent.Service.State from) {
            com.google.common.util.concurrent.ServiceManager.ServiceManagerState state = this.state.get();
            if (state != null) {
                state.transitionService(this.service, from, com.google.common.util.concurrent.Service.State.STOPPING);
            }
        }

        @Override // com.google.common.util.concurrent.Service.Listener
        public void terminated(com.google.common.util.concurrent.Service.State from) {
            com.google.common.util.concurrent.ServiceManager.ServiceManagerState state = this.state.get();
            if (state != null) {
                if (!(this.service instanceof com.google.common.util.concurrent.ServiceManager.NoOpService)) {
                    com.google.common.util.concurrent.ServiceManager.logger.log(java.util.logging.Level.FINE, "Service {0} has terminated. Previous state was: {1}", new java.lang.Object[]{this.service, from});
                }
                state.transitionService(this.service, from, com.google.common.util.concurrent.Service.State.TERMINATED);
            }
        }

        @Override // com.google.common.util.concurrent.Service.Listener
        public void failed(com.google.common.util.concurrent.Service.State from, java.lang.Throwable failure) {
            com.google.common.util.concurrent.ServiceManager.ServiceManagerState state = this.state.get();
            if (state != null) {
                boolean log = !(this.service instanceof com.google.common.util.concurrent.ServiceManager.NoOpService);
                if (log) {
                    java.util.logging.Logger logger = com.google.common.util.concurrent.ServiceManager.logger;
                    java.util.logging.Level level = java.util.logging.Level.SEVERE;
                    java.lang.String strValueOf = java.lang.String.valueOf(this.service);
                    java.lang.String strValueOf2 = java.lang.String.valueOf(from);
                    logger.log(level, new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 34 + java.lang.String.valueOf(strValueOf2).length()).append("Service ").append(strValueOf).append(" has failed in the ").append(strValueOf2).append(" state.").toString(), failure);
                }
                state.transitionService(this.service, from, com.google.common.util.concurrent.Service.State.FAILED);
            }
        }
    }

    private static final class NoOpService extends com.google.common.util.concurrent.AbstractService {
        private NoOpService() {
        }

        @Override // com.google.common.util.concurrent.AbstractService
        protected void doStart() {
            notifyStarted();
        }

        @Override // com.google.common.util.concurrent.AbstractService
        protected void doStop() {
            notifyStopped();
        }
    }

    private static final class EmptyServiceManagerWarning extends java.lang.Throwable {
        private EmptyServiceManagerWarning() {
        }
    }
}
