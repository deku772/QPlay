package com.google.common.io;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Closer implements java.io.Closeable {
    private static final com.google.common.io.Closer.Suppressor SUPPRESSOR;
    private final java.util.Deque<java.io.Closeable> stack = new java.util.ArrayDeque(4);
    final com.google.common.io.Closer.Suppressor suppressor;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private java.lang.Throwable thrown;

    interface Suppressor {
        void suppress(java.io.Closeable closeable, java.lang.Throwable th, java.lang.Throwable th2);
    }

    static {
        com.google.common.io.Closer.Suppressor suppressor;
        if (com.google.common.io.Closer.SuppressingSuppressor.isAvailable()) {
            suppressor = com.google.common.io.Closer.SuppressingSuppressor.INSTANCE;
        } else {
            suppressor = com.google.common.io.Closer.LoggingSuppressor.INSTANCE;
        }
        SUPPRESSOR = suppressor;
    }

    public static com.google.common.io.Closer create() {
        return new com.google.common.io.Closer(SUPPRESSOR);
    }

    Closer(com.google.common.io.Closer.Suppressor suppressor) {
        this.suppressor = (com.google.common.io.Closer.Suppressor) com.google.common.base.Preconditions.checkNotNull(suppressor);
    }

    public <C extends java.io.Closeable> C register(@org.checkerframework.checker.nullness.compatqual.NullableDecl C closeable) {
        if (closeable != null) {
            this.stack.addFirst(closeable);
        }
        return closeable;
    }

    public java.lang.RuntimeException rethrow(java.lang.Throwable e) throws java.lang.Throwable {
        com.google.common.base.Preconditions.checkNotNull(e);
        this.thrown = e;
        com.google.common.base.Throwables.propagateIfPossible(e, java.io.IOException.class);
        throw new java.lang.RuntimeException(e);
    }

    public <X extends java.lang.Exception> java.lang.RuntimeException rethrow(java.lang.Throwable e, java.lang.Class<X> declaredType) throws java.lang.Exception {
        com.google.common.base.Preconditions.checkNotNull(e);
        this.thrown = e;
        com.google.common.base.Throwables.propagateIfPossible(e, java.io.IOException.class);
        com.google.common.base.Throwables.propagateIfPossible(e, declaredType);
        throw new java.lang.RuntimeException(e);
    }

    public <X1 extends java.lang.Exception, X2 extends java.lang.Exception> java.lang.RuntimeException rethrow(java.lang.Throwable e, java.lang.Class<X1> declaredType1, java.lang.Class<X2> declaredType2) throws java.lang.Exception {
        com.google.common.base.Preconditions.checkNotNull(e);
        this.thrown = e;
        com.google.common.base.Throwables.propagateIfPossible(e, java.io.IOException.class);
        com.google.common.base.Throwables.propagateIfPossible(e, declaredType1, declaredType2);
        throw new java.lang.RuntimeException(e);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.lang.Throwable {
        java.lang.Throwable throwable = this.thrown;
        while (!this.stack.isEmpty()) {
            java.io.Closeable closeable = this.stack.removeFirst();
            try {
                closeable.close();
            } catch (java.lang.Throwable e) {
                if (throwable == null) {
                    throwable = e;
                } else {
                    this.suppressor.suppress(closeable, throwable, e);
                }
            }
        }
        if (this.thrown == null && throwable != null) {
            com.google.common.base.Throwables.propagateIfPossible(throwable, java.io.IOException.class);
            throw new java.lang.AssertionError(throwable);
        }
    }

    static final class LoggingSuppressor implements com.google.common.io.Closer.Suppressor {
        static final com.google.common.io.Closer.LoggingSuppressor INSTANCE = new com.google.common.io.Closer.LoggingSuppressor();

        LoggingSuppressor() {
        }

        @Override // com.google.common.io.Closer.Suppressor
        public void suppress(java.io.Closeable closeable, java.lang.Throwable thrown, java.lang.Throwable suppressed) {
            java.util.logging.Logger logger = com.google.common.io.Closeables.logger;
            java.util.logging.Level level = java.util.logging.Level.WARNING;
            java.lang.String strValueOf = java.lang.String.valueOf(closeable);
            logger.log(level, new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 42).append("Suppressing exception thrown when closing ").append(strValueOf).toString(), suppressed);
        }
    }

    static final class SuppressingSuppressor implements com.google.common.io.Closer.Suppressor {
        static final com.google.common.io.Closer.SuppressingSuppressor INSTANCE = new com.google.common.io.Closer.SuppressingSuppressor();
        static final java.lang.reflect.Method addSuppressed = addSuppressedMethodOrNull();

        SuppressingSuppressor() {
        }

        static boolean isAvailable() {
            return addSuppressed != null;
        }

        private static java.lang.reflect.Method addSuppressedMethodOrNull() {
            try {
                return java.lang.Throwable.class.getMethod("addSuppressed", java.lang.Throwable.class);
            } catch (java.lang.Throwable th) {
                return null;
            }
        }

        @Override // com.google.common.io.Closer.Suppressor
        public void suppress(java.io.Closeable closeable, java.lang.Throwable thrown, java.lang.Throwable suppressed) {
            if (thrown == suppressed) {
                return;
            }
            try {
                addSuppressed.invoke(thrown, suppressed);
            } catch (java.lang.Throwable th) {
                com.google.common.io.Closer.LoggingSuppressor.INSTANCE.suppress(closeable, thrown, suppressed);
            }
        }
    }
}
