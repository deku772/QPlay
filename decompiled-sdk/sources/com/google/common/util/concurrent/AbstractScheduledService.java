package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class AbstractScheduledService implements com.google.common.util.concurrent.Service {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(com.google.common.util.concurrent.AbstractScheduledService.class.getName());
    private final com.google.common.util.concurrent.AbstractService delegate = new com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate();

    protected abstract void runOneIteration() throws java.lang.Exception;

    protected abstract com.google.common.util.concurrent.AbstractScheduledService.Scheduler scheduler();

    public static abstract class Scheduler {
        abstract java.util.concurrent.Future<?> schedule(com.google.common.util.concurrent.AbstractService abstractService, java.util.concurrent.ScheduledExecutorService scheduledExecutorService, java.lang.Runnable runnable);

        public static com.google.common.util.concurrent.AbstractScheduledService.Scheduler newFixedDelaySchedule(final long initialDelay, final long delay, final java.util.concurrent.TimeUnit unit) {
            com.google.common.base.Preconditions.checkNotNull(unit);
            com.google.common.base.Preconditions.checkArgument(delay > 0, "delay must be > 0, found %s", delay);
            return new com.google.common.util.concurrent.AbstractScheduledService.Scheduler() { // from class: com.google.common.util.concurrent.AbstractScheduledService.Scheduler.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super();
                }

                @Override // com.google.common.util.concurrent.AbstractScheduledService.Scheduler
                public java.util.concurrent.Future<?> schedule(com.google.common.util.concurrent.AbstractService service, java.util.concurrent.ScheduledExecutorService executor, java.lang.Runnable task) {
                    return executor.scheduleWithFixedDelay(task, initialDelay, delay, unit);
                }
            };
        }

        public static com.google.common.util.concurrent.AbstractScheduledService.Scheduler newFixedRateSchedule(final long initialDelay, final long period, final java.util.concurrent.TimeUnit unit) {
            com.google.common.base.Preconditions.checkNotNull(unit);
            com.google.common.base.Preconditions.checkArgument(period > 0, "period must be > 0, found %s", period);
            return new com.google.common.util.concurrent.AbstractScheduledService.Scheduler() { // from class: com.google.common.util.concurrent.AbstractScheduledService.Scheduler.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super();
                }

                @Override // com.google.common.util.concurrent.AbstractScheduledService.Scheduler
                public java.util.concurrent.Future<?> schedule(com.google.common.util.concurrent.AbstractService service, java.util.concurrent.ScheduledExecutorService executor, java.lang.Runnable task) {
                    return executor.scheduleAtFixedRate(task, initialDelay, period, unit);
                }
            };
        }

        private Scheduler() {
        }
    }

    private final class ServiceDelegate extends com.google.common.util.concurrent.AbstractService {

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        private volatile java.util.concurrent.ScheduledExecutorService executorService;
        private final java.util.concurrent.locks.ReentrantLock lock;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        private volatile java.util.concurrent.Future<?> runningTask;
        private final java.lang.Runnable task;

        private ServiceDelegate() {
            this.lock = new java.util.concurrent.locks.ReentrantLock();
            this.task = new com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.Task();
        }

        class Task implements java.lang.Runnable {
            Task() {
            }

            @Override // java.lang.Runnable
            public void run() {
                com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.lock.lock();
                try {
                } finally {
                    try {
                    } finally {
                    }
                }
                if (com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.runningTask.isCancelled()) {
                    return;
                }
                com.google.common.util.concurrent.AbstractScheduledService.this.runOneIteration();
            }
        }

        @Override // com.google.common.util.concurrent.AbstractService
        protected final void doStart() {
            this.executorService = com.google.common.util.concurrent.MoreExecutors.renamingDecorator(com.google.common.util.concurrent.AbstractScheduledService.this.executor(), new com.google.common.base.Supplier<java.lang.String>() { // from class: com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.1
                @Override // com.google.common.base.Supplier
                public java.lang.String get() {
                    java.lang.String strServiceName = com.google.common.util.concurrent.AbstractScheduledService.this.serviceName();
                    java.lang.String strValueOf = java.lang.String.valueOf(com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.state());
                    return new java.lang.StringBuilder(java.lang.String.valueOf(strServiceName).length() + 1 + java.lang.String.valueOf(strValueOf).length()).append(strServiceName).append(" ").append(strValueOf).toString();
                }
            });
            this.executorService.execute(new java.lang.Runnable() { // from class: com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.2
                @Override // java.lang.Runnable
                public void run() {
                    com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.lock.lock();
                    try {
                        com.google.common.util.concurrent.AbstractScheduledService.this.startUp();
                        com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate serviceDelegate = com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this;
                        serviceDelegate.runningTask = com.google.common.util.concurrent.AbstractScheduledService.this.scheduler().schedule(com.google.common.util.concurrent.AbstractScheduledService.this.delegate, com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.executorService, com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.task);
                        com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.notifyStarted();
                    } finally {
                        try {
                        } finally {
                        }
                    }
                }
            });
        }

        @Override // com.google.common.util.concurrent.AbstractService
        protected final void doStop() {
            this.runningTask.cancel(false);
            this.executorService.execute(new java.lang.Runnable() { // from class: com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.lock.lock();
                        try {
                            if (com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.state() != com.google.common.util.concurrent.Service.State.STOPPING) {
                                return;
                            }
                            com.google.common.util.concurrent.AbstractScheduledService.this.shutDown();
                            com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.lock.unlock();
                            com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.notifyStopped();
                        } finally {
                            com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.lock.unlock();
                        }
                    } catch (java.lang.Throwable t) {
                        com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.this.notifyFailed(t);
                    }
                }
            });
        }

        @Override // com.google.common.util.concurrent.AbstractService
        public java.lang.String toString() {
            return com.google.common.util.concurrent.AbstractScheduledService.this.toString();
        }
    }

    protected AbstractScheduledService() {
    }

    protected void startUp() throws java.lang.Exception {
    }

    protected void shutDown() throws java.lang.Exception {
    }

    protected java.util.concurrent.ScheduledExecutorService executor() {
        final java.util.concurrent.ScheduledExecutorService executor = java.util.concurrent.Executors.newSingleThreadScheduledExecutor(new java.util.concurrent.ThreadFactory() { // from class: com.google.common.util.concurrent.AbstractScheduledService.1ThreadFactoryImpl
            @Override // java.util.concurrent.ThreadFactory
            public java.lang.Thread newThread(java.lang.Runnable runnable) {
                return com.google.common.util.concurrent.MoreExecutors.newThread(com.google.common.util.concurrent.AbstractScheduledService.this.serviceName(), runnable);
            }
        });
        addListener(new com.google.common.util.concurrent.Service.Listener(this) { // from class: com.google.common.util.concurrent.AbstractScheduledService.1
            @Override // com.google.common.util.concurrent.Service.Listener
            public void terminated(com.google.common.util.concurrent.Service.State from) {
                executor.shutdown();
            }

            @Override // com.google.common.util.concurrent.Service.Listener
            public void failed(com.google.common.util.concurrent.Service.State from, java.lang.Throwable failure) {
                executor.shutdown();
            }
        }, com.google.common.util.concurrent.MoreExecutors.directExecutor());
        return executor;
    }

    protected java.lang.String serviceName() {
        return getClass().getSimpleName();
    }

    public java.lang.String toString() {
        java.lang.String strServiceName = serviceName();
        java.lang.String strValueOf = java.lang.String.valueOf(state());
        return new java.lang.StringBuilder(java.lang.String.valueOf(strServiceName).length() + 3 + java.lang.String.valueOf(strValueOf).length()).append(strServiceName).append(" [").append(strValueOf).append("]").toString();
    }

    @Override // com.google.common.util.concurrent.Service
    public final boolean isRunning() {
        return this.delegate.isRunning();
    }

    @Override // com.google.common.util.concurrent.Service
    public final com.google.common.util.concurrent.Service.State state() {
        return this.delegate.state();
    }

    @Override // com.google.common.util.concurrent.Service
    public final void addListener(com.google.common.util.concurrent.Service.Listener listener, java.util.concurrent.Executor executor) {
        this.delegate.addListener(listener, executor);
    }

    @Override // com.google.common.util.concurrent.Service
    public final java.lang.Throwable failureCause() {
        return this.delegate.failureCause();
    }

    @Override // com.google.common.util.concurrent.Service
    public final com.google.common.util.concurrent.Service startAsync() {
        this.delegate.startAsync();
        return this;
    }

    @Override // com.google.common.util.concurrent.Service
    public final com.google.common.util.concurrent.Service stopAsync() {
        this.delegate.stopAsync();
        return this;
    }

    @Override // com.google.common.util.concurrent.Service
    public final void awaitRunning() {
        this.delegate.awaitRunning();
    }

    @Override // com.google.common.util.concurrent.Service
    public final void awaitRunning(long timeout, java.util.concurrent.TimeUnit unit) throws java.util.concurrent.TimeoutException {
        this.delegate.awaitRunning(timeout, unit);
    }

    @Override // com.google.common.util.concurrent.Service
    public final void awaitTerminated() {
        this.delegate.awaitTerminated();
    }

    @Override // com.google.common.util.concurrent.Service
    public final void awaitTerminated(long timeout, java.util.concurrent.TimeUnit unit) throws java.util.concurrent.TimeoutException {
        this.delegate.awaitTerminated(timeout, unit);
    }

    public static abstract class CustomScheduler extends com.google.common.util.concurrent.AbstractScheduledService.Scheduler {
        protected abstract com.google.common.util.concurrent.AbstractScheduledService.CustomScheduler.Schedule getNextSchedule() throws java.lang.Exception;

        public CustomScheduler() {
            super();
        }

        private class ReschedulableCallable extends com.google.common.util.concurrent.ForwardingFuture<java.lang.Void> implements java.util.concurrent.Callable<java.lang.Void> {

            @org.checkerframework.checker.nullness.compatqual.NullableDecl
            private java.util.concurrent.Future<java.lang.Void> currentFuture;
            private final java.util.concurrent.ScheduledExecutorService executor;
            private final java.util.concurrent.locks.ReentrantLock lock = new java.util.concurrent.locks.ReentrantLock();
            private final com.google.common.util.concurrent.AbstractService service;
            private final java.lang.Runnable wrappedRunnable;

            ReschedulableCallable(com.google.common.util.concurrent.AbstractService service, java.util.concurrent.ScheduledExecutorService executor, java.lang.Runnable runnable) {
                this.wrappedRunnable = runnable;
                this.executor = executor;
                this.service = service;
            }

            @Override // java.util.concurrent.Callable
            public java.lang.Void call() throws java.lang.Exception {
                this.wrappedRunnable.run();
                reschedule();
                return null;
            }

            public void reschedule() {
                try {
                    com.google.common.util.concurrent.AbstractScheduledService.CustomScheduler.Schedule schedule = com.google.common.util.concurrent.AbstractScheduledService.CustomScheduler.this.getNextSchedule();
                    java.lang.Throwable scheduleFailure = null;
                    this.lock.lock();
                    try {
                        java.util.concurrent.Future<java.lang.Void> future = this.currentFuture;
                        if (future == null || !future.isCancelled()) {
                            this.currentFuture = this.executor.schedule(this, schedule.delay, schedule.unit);
                        }
                    } catch (java.lang.Throwable e) {
                        scheduleFailure = e;
                    }
                    this.lock.unlock();
                    if (scheduleFailure != null) {
                        this.service.notifyFailed(scheduleFailure);
                    }
                } catch (java.lang.Throwable t) {
                    this.service.notifyFailed(t);
                }
            }

            @Override // com.google.common.util.concurrent.ForwardingFuture, java.util.concurrent.Future
            public boolean cancel(boolean mayInterruptIfRunning) {
                this.lock.lock();
                try {
                    return this.currentFuture.cancel(mayInterruptIfRunning);
                } finally {
                    this.lock.unlock();
                }
            }

            @Override // com.google.common.util.concurrent.ForwardingFuture, java.util.concurrent.Future
            public boolean isCancelled() {
                this.lock.lock();
                try {
                    return this.currentFuture.isCancelled();
                } finally {
                    this.lock.unlock();
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.util.concurrent.ForwardingFuture, com.google.common.collect.ForwardingObject
            public java.util.concurrent.Future<java.lang.Void> delegate() {
                throw new java.lang.UnsupportedOperationException("Only cancel and isCancelled is supported by this future");
            }
        }

        @Override // com.google.common.util.concurrent.AbstractScheduledService.Scheduler
        final java.util.concurrent.Future<?> schedule(com.google.common.util.concurrent.AbstractService service, java.util.concurrent.ScheduledExecutorService executor, java.lang.Runnable runnable) {
            com.google.common.util.concurrent.AbstractScheduledService.CustomScheduler.ReschedulableCallable task = new com.google.common.util.concurrent.AbstractScheduledService.CustomScheduler.ReschedulableCallable(service, executor, runnable);
            task.reschedule();
            return task;
        }

        protected static final class Schedule {
            private final long delay;
            private final java.util.concurrent.TimeUnit unit;

            public Schedule(long delay, java.util.concurrent.TimeUnit unit) {
                this.delay = delay;
                this.unit = (java.util.concurrent.TimeUnit) com.google.common.base.Preconditions.checkNotNull(unit);
            }
        }
    }
}
