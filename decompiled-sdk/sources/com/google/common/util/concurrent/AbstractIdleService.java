package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class AbstractIdleService implements com.google.common.util.concurrent.Service {
    private final com.google.common.util.concurrent.Service delegate;
    private final com.google.common.base.Supplier<java.lang.String> threadNameSupplier;

    protected abstract void shutDown() throws java.lang.Exception;

    protected abstract void startUp() throws java.lang.Exception;

    private final class ThreadNameSupplier implements com.google.common.base.Supplier<java.lang.String> {
        private ThreadNameSupplier() {
        }

        @Override // com.google.common.base.Supplier
        public java.lang.String get() {
            java.lang.String strServiceName = com.google.common.util.concurrent.AbstractIdleService.this.serviceName();
            java.lang.String strValueOf = java.lang.String.valueOf(com.google.common.util.concurrent.AbstractIdleService.this.state());
            return new java.lang.StringBuilder(java.lang.String.valueOf(strServiceName).length() + 1 + java.lang.String.valueOf(strValueOf).length()).append(strServiceName).append(" ").append(strValueOf).toString();
        }
    }

    private final class DelegateService extends com.google.common.util.concurrent.AbstractService {
        private DelegateService() {
        }

        @Override // com.google.common.util.concurrent.AbstractService
        protected final void doStart() {
            com.google.common.util.concurrent.MoreExecutors.renamingDecorator(com.google.common.util.concurrent.AbstractIdleService.this.executor(), (com.google.common.base.Supplier<java.lang.String>) com.google.common.util.concurrent.AbstractIdleService.this.threadNameSupplier).execute(new java.lang.Runnable() { // from class: com.google.common.util.concurrent.AbstractIdleService.DelegateService.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.google.common.util.concurrent.AbstractIdleService.this.startUp();
                        com.google.common.util.concurrent.AbstractIdleService.DelegateService.this.notifyStarted();
                    } catch (java.lang.Throwable t) {
                        com.google.common.util.concurrent.AbstractIdleService.DelegateService.this.notifyFailed(t);
                    }
                }
            });
        }

        @Override // com.google.common.util.concurrent.AbstractService
        protected final void doStop() {
            com.google.common.util.concurrent.MoreExecutors.renamingDecorator(com.google.common.util.concurrent.AbstractIdleService.this.executor(), (com.google.common.base.Supplier<java.lang.String>) com.google.common.util.concurrent.AbstractIdleService.this.threadNameSupplier).execute(new java.lang.Runnable() { // from class: com.google.common.util.concurrent.AbstractIdleService.DelegateService.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.google.common.util.concurrent.AbstractIdleService.this.shutDown();
                        com.google.common.util.concurrent.AbstractIdleService.DelegateService.this.notifyStopped();
                    } catch (java.lang.Throwable t) {
                        com.google.common.util.concurrent.AbstractIdleService.DelegateService.this.notifyFailed(t);
                    }
                }
            });
        }

        @Override // com.google.common.util.concurrent.AbstractService
        public java.lang.String toString() {
            return com.google.common.util.concurrent.AbstractIdleService.this.toString();
        }
    }

    protected AbstractIdleService() {
        this.threadNameSupplier = new com.google.common.util.concurrent.AbstractIdleService.ThreadNameSupplier();
        this.delegate = new com.google.common.util.concurrent.AbstractIdleService.DelegateService();
    }

    protected java.util.concurrent.Executor executor() {
        return new java.util.concurrent.Executor() { // from class: com.google.common.util.concurrent.AbstractIdleService.1
            @Override // java.util.concurrent.Executor
            public void execute(java.lang.Runnable command) {
                com.google.common.util.concurrent.MoreExecutors.newThread((java.lang.String) com.google.common.util.concurrent.AbstractIdleService.this.threadNameSupplier.get(), command).start();
            }
        };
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

    protected java.lang.String serviceName() {
        return getClass().getSimpleName();
    }
}
