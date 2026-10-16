package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class ThreadFactoryBuilder {
    private java.lang.String nameFormat = null;
    private java.lang.Boolean daemon = null;
    private java.lang.Integer priority = null;
    private java.lang.Thread.UncaughtExceptionHandler uncaughtExceptionHandler = null;
    private java.util.concurrent.ThreadFactory backingThreadFactory = null;

    public com.google.common.util.concurrent.ThreadFactoryBuilder setNameFormat(java.lang.String nameFormat) {
        format(nameFormat, 0);
        this.nameFormat = nameFormat;
        return this;
    }

    public com.google.common.util.concurrent.ThreadFactoryBuilder setDaemon(boolean daemon) {
        this.daemon = java.lang.Boolean.valueOf(daemon);
        return this;
    }

    public com.google.common.util.concurrent.ThreadFactoryBuilder setPriority(int priority) {
        com.google.common.base.Preconditions.checkArgument(priority >= 1, "Thread priority (%s) must be >= %s", priority, 1);
        com.google.common.base.Preconditions.checkArgument(priority <= 10, "Thread priority (%s) must be <= %s", priority, 10);
        this.priority = java.lang.Integer.valueOf(priority);
        return this;
    }

    public com.google.common.util.concurrent.ThreadFactoryBuilder setUncaughtExceptionHandler(java.lang.Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.uncaughtExceptionHandler = (java.lang.Thread.UncaughtExceptionHandler) com.google.common.base.Preconditions.checkNotNull(uncaughtExceptionHandler);
        return this;
    }

    public com.google.common.util.concurrent.ThreadFactoryBuilder setThreadFactory(java.util.concurrent.ThreadFactory backingThreadFactory) {
        this.backingThreadFactory = (java.util.concurrent.ThreadFactory) com.google.common.base.Preconditions.checkNotNull(backingThreadFactory);
        return this;
    }

    @com.google.errorprone.annotations.CheckReturnValue
    public java.util.concurrent.ThreadFactory build() {
        return doBuild(this);
    }

    private static java.util.concurrent.ThreadFactory doBuild(com.google.common.util.concurrent.ThreadFactoryBuilder builder) {
        final java.util.concurrent.ThreadFactory backingThreadFactory;
        final java.lang.String nameFormat = builder.nameFormat;
        final java.lang.Boolean daemon = builder.daemon;
        final java.lang.Integer priority = builder.priority;
        final java.lang.Thread.UncaughtExceptionHandler uncaughtExceptionHandler = builder.uncaughtExceptionHandler;
        java.util.concurrent.ThreadFactory threadFactory = builder.backingThreadFactory;
        if (threadFactory != null) {
            backingThreadFactory = threadFactory;
        } else {
            backingThreadFactory = java.util.concurrent.Executors.defaultThreadFactory();
        }
        final java.util.concurrent.atomic.AtomicLong count = nameFormat != null ? new java.util.concurrent.atomic.AtomicLong(0L) : null;
        return new java.util.concurrent.ThreadFactory() { // from class: com.google.common.util.concurrent.ThreadFactoryBuilder.1
            @Override // java.util.concurrent.ThreadFactory
            public java.lang.Thread newThread(java.lang.Runnable runnable) {
                java.lang.Thread thread = backingThreadFactory.newThread(runnable);
                java.lang.String str = nameFormat;
                if (str != null) {
                    thread.setName(com.google.common.util.concurrent.ThreadFactoryBuilder.format(str, java.lang.Long.valueOf(count.getAndIncrement())));
                }
                java.lang.Boolean bool = daemon;
                if (bool != null) {
                    thread.setDaemon(bool.booleanValue());
                }
                java.lang.Integer num = priority;
                if (num != null) {
                    thread.setPriority(num.intValue());
                }
                java.lang.Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = uncaughtExceptionHandler;
                if (uncaughtExceptionHandler2 != null) {
                    thread.setUncaughtExceptionHandler(uncaughtExceptionHandler2);
                }
                return thread;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.String format(java.lang.String format, java.lang.Object... args) {
        return java.lang.String.format(java.util.Locale.ROOT, format, args);
    }
}
