package com.google.common.eventbus;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class Subscriber {
    private com.google.common.eventbus.EventBus bus;
    private final java.util.concurrent.Executor executor;
    private final java.lang.reflect.Method method;
    final java.lang.Object target;

    static com.google.common.eventbus.Subscriber create(com.google.common.eventbus.EventBus bus, java.lang.Object listener, java.lang.reflect.Method method) {
        if (isDeclaredThreadSafe(method)) {
            return new com.google.common.eventbus.Subscriber(bus, listener, method);
        }
        return new com.google.common.eventbus.Subscriber.SynchronizedSubscriber(bus, listener, method);
    }

    private Subscriber(com.google.common.eventbus.EventBus bus, java.lang.Object target, java.lang.reflect.Method method) {
        this.bus = bus;
        this.target = com.google.common.base.Preconditions.checkNotNull(target);
        this.method = method;
        method.setAccessible(true);
        this.executor = bus.executor();
    }

    final void dispatchEvent(final java.lang.Object event) {
        this.executor.execute(new java.lang.Runnable() { // from class: com.google.common.eventbus.Subscriber.1
            @Override // java.lang.Runnable
            public void run() throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
                try {
                    com.google.common.eventbus.Subscriber.this.invokeSubscriberMethod(event);
                } catch (java.lang.reflect.InvocationTargetException e) {
                    com.google.common.eventbus.Subscriber.this.bus.handleSubscriberException(e.getCause(), com.google.common.eventbus.Subscriber.this.context(event));
                }
            }
        });
    }

    void invokeSubscriberMethod(java.lang.Object event) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        try {
            this.method.invoke(this.target, com.google.common.base.Preconditions.checkNotNull(event));
        } catch (java.lang.IllegalAccessException e) {
            java.lang.String strValueOf = java.lang.String.valueOf(event);
            throw new java.lang.Error(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 28).append("Method became inaccessible: ").append(strValueOf).toString(), e);
        } catch (java.lang.IllegalArgumentException e2) {
            java.lang.String strValueOf2 = java.lang.String.valueOf(event);
            throw new java.lang.Error(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf2).length() + 33).append("Method rejected target/argument: ").append(strValueOf2).toString(), e2);
        } catch (java.lang.reflect.InvocationTargetException e3) {
            if (e3.getCause() instanceof java.lang.Error) {
                throw ((java.lang.Error) e3.getCause());
            }
            throw e3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.common.eventbus.SubscriberExceptionContext context(java.lang.Object event) {
        return new com.google.common.eventbus.SubscriberExceptionContext(this.bus, event, this.target, this.method);
    }

    public final int hashCode() {
        return ((this.method.hashCode() + 31) * 31) + java.lang.System.identityHashCode(this.target);
    }

    public final boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        if (!(obj instanceof com.google.common.eventbus.Subscriber)) {
            return false;
        }
        com.google.common.eventbus.Subscriber that = (com.google.common.eventbus.Subscriber) obj;
        return this.target == that.target && this.method.equals(that.method);
    }

    private static boolean isDeclaredThreadSafe(java.lang.reflect.Method method) {
        return method.getAnnotation(com.google.common.eventbus.AllowConcurrentEvents.class) != null;
    }

    static final class SynchronizedSubscriber extends com.google.common.eventbus.Subscriber {
        private SynchronizedSubscriber(com.google.common.eventbus.EventBus bus, java.lang.Object target, java.lang.reflect.Method method) {
            super(bus, target, method);
        }

        @Override // com.google.common.eventbus.Subscriber
        void invokeSubscriberMethod(java.lang.Object event) throws java.lang.reflect.InvocationTargetException {
            synchronized (this) {
                super.invokeSubscriberMethod(event);
            }
        }
    }
}
