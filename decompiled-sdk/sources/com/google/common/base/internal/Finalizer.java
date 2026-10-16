package com.google.common.base.internal;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class Finalizer implements java.lang.Runnable {
    private static final java.lang.String FINALIZABLE_REFERENCE = "com.google.common.base.FinalizableReference";

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private static final java.lang.reflect.Constructor<java.lang.Thread> bigThreadConstructor;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private static final java.lang.reflect.Field inheritableThreadLocals;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(com.google.common.base.internal.Finalizer.class.getName());
    private final java.lang.ref.WeakReference<java.lang.Class<?>> finalizableReferenceClassReference;
    private final java.lang.ref.PhantomReference<java.lang.Object> frqReference;
    private final java.lang.ref.ReferenceQueue<java.lang.Object> queue;

    static {
        java.lang.reflect.Constructor<java.lang.Thread> bigThreadConstructor2 = getBigThreadConstructor();
        bigThreadConstructor = bigThreadConstructor2;
        inheritableThreadLocals = bigThreadConstructor2 == null ? getInheritableThreadLocalsField() : null;
    }

    public static void startFinalizer(java.lang.Class<?> finalizableReferenceClass, java.lang.ref.ReferenceQueue<java.lang.Object> queue, java.lang.ref.PhantomReference<java.lang.Object> frqReference) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        if (!finalizableReferenceClass.getName().equals(FINALIZABLE_REFERENCE)) {
            throw new java.lang.IllegalArgumentException("Expected com.google.common.base.FinalizableReference.");
        }
        com.google.common.base.internal.Finalizer finalizer = new com.google.common.base.internal.Finalizer(finalizableReferenceClass, queue, frqReference);
        java.lang.String threadName = com.google.common.base.internal.Finalizer.class.getName();
        java.lang.Thread thread = null;
        java.lang.reflect.Constructor<java.lang.Thread> constructor = bigThreadConstructor;
        if (constructor != null) {
            try {
                thread = constructor.newInstance((java.lang.ThreadGroup) null, finalizer, threadName, 0L, false);
            } catch (java.lang.Throwable t) {
                logger.log(java.util.logging.Level.INFO, "Failed to create a thread without inherited thread-local values", t);
            }
        }
        if (thread == null) {
            thread = new java.lang.Thread((java.lang.ThreadGroup) null, finalizer, threadName);
        }
        thread.setDaemon(true);
        try {
            java.lang.reflect.Field field = inheritableThreadLocals;
            if (field != null) {
                field.set(thread, null);
            }
        } catch (java.lang.Throwable t2) {
            logger.log(java.util.logging.Level.INFO, "Failed to clear thread local values inherited by reference finalizer thread.", t2);
        }
        thread.start();
    }

    private Finalizer(java.lang.Class<?> finalizableReferenceClass, java.lang.ref.ReferenceQueue<java.lang.Object> queue, java.lang.ref.PhantomReference<java.lang.Object> frqReference) {
        this.queue = queue;
        this.finalizableReferenceClassReference = new java.lang.ref.WeakReference<>(finalizableReferenceClass);
        this.frqReference = frqReference;
    }

    @Override // java.lang.Runnable
    public void run() {
        while (cleanUp(this.queue.remove())) {
        }
    }

    private boolean cleanUp(java.lang.ref.Reference<?> reference) {
        java.lang.ref.Reference<? extends java.lang.Object> referencePoll;
        java.lang.reflect.Method finalizeReferentMethod = getFinalizeReferentMethod();
        if (finalizeReferentMethod == null) {
            return false;
        }
        do {
            reference.clear();
            if (reference == this.frqReference) {
                return false;
            }
            try {
                finalizeReferentMethod.invoke(reference, new java.lang.Object[0]);
            } catch (java.lang.Throwable t) {
                logger.log(java.util.logging.Level.SEVERE, "Error cleaning up after reference.", t);
            }
            referencePoll = this.queue.poll();
            reference = referencePoll;
        } while (referencePoll != null);
        return true;
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private java.lang.reflect.Method getFinalizeReferentMethod() {
        java.lang.Class<?> finalizableReferenceClass = this.finalizableReferenceClassReference.get();
        if (finalizableReferenceClass == null) {
            return null;
        }
        try {
            return finalizableReferenceClass.getMethod("finalizeReferent", new java.lang.Class[0]);
        } catch (java.lang.NoSuchMethodException e) {
            throw new java.lang.AssertionError(e);
        }
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private static java.lang.reflect.Field getInheritableThreadLocalsField() {
        try {
            java.lang.reflect.Field inheritableThreadLocals2 = java.lang.Thread.class.getDeclaredField("inheritableThreadLocals");
            inheritableThreadLocals2.setAccessible(true);
            return inheritableThreadLocals2;
        } catch (java.lang.Throwable th) {
            logger.log(java.util.logging.Level.INFO, "Couldn't access Thread.inheritableThreadLocals. Reference finalizer threads will inherit thread local values.");
            return null;
        }
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private static java.lang.reflect.Constructor<java.lang.Thread> getBigThreadConstructor() {
        try {
            return java.lang.Thread.class.getConstructor(java.lang.ThreadGroup.class, java.lang.Runnable.class, java.lang.String.class, java.lang.Long.TYPE, java.lang.Boolean.TYPE);
        } catch (java.lang.Throwable th) {
            return null;
        }
    }
}
