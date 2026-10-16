package com.google.common.base;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class FinalizableReferenceQueue implements java.io.Closeable {
    private static final java.lang.String FINALIZER_CLASS_NAME = "com.google.common.base.internal.Finalizer";
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(com.google.common.base.FinalizableReferenceQueue.class.getName());
    private static final java.lang.reflect.Method startFinalizer;
    final java.lang.ref.PhantomReference<java.lang.Object> frqRef;
    final java.lang.ref.ReferenceQueue<java.lang.Object> queue;
    final boolean threadStarted;

    interface FinalizerLoader {
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        java.lang.Class<?> loadFinalizer();
    }

    static {
        java.lang.Class<?> finalizer = loadFinalizer(new com.google.common.base.FinalizableReferenceQueue.SystemLoader(), new com.google.common.base.FinalizableReferenceQueue.DecoupledLoader(), new com.google.common.base.FinalizableReferenceQueue.DirectLoader());
        startFinalizer = getStartFinalizer(finalizer);
    }

    public FinalizableReferenceQueue() {
        java.lang.ref.ReferenceQueue<java.lang.Object> referenceQueue = new java.lang.ref.ReferenceQueue<>();
        this.queue = referenceQueue;
        java.lang.ref.PhantomReference<java.lang.Object> phantomReference = new java.lang.ref.PhantomReference<>(this, referenceQueue);
        this.frqRef = phantomReference;
        boolean threadStarted = false;
        try {
            startFinalizer.invoke(null, com.google.common.base.FinalizableReference.class, referenceQueue, phantomReference);
            threadStarted = true;
        } catch (java.lang.IllegalAccessException impossible) {
            throw new java.lang.AssertionError(impossible);
        } catch (java.lang.Throwable t) {
            logger.log(java.util.logging.Level.INFO, "Failed to start reference finalizer thread. Reference cleanup will only occur when new references are created.", t);
        }
        this.threadStarted = threadStarted;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.frqRef.enqueue();
        cleanUp();
    }

    /* JADX WARN: Multi-variable type inference failed */
    void cleanUp() {
        if (this.threadStarted) {
            return;
        }
        while (true) {
            java.lang.ref.Reference<? extends java.lang.Object> referencePoll = this.queue.poll();
            if (referencePoll != 0) {
                referencePoll.clear();
                try {
                    ((com.google.common.base.FinalizableReference) referencePoll).finalizeReferent();
                } catch (java.lang.Throwable t) {
                    logger.log(java.util.logging.Level.SEVERE, "Error cleaning up after reference.", t);
                }
            } else {
                return;
            }
        }
    }

    private static java.lang.Class<?> loadFinalizer(com.google.common.base.FinalizableReferenceQueue.FinalizerLoader... loaders) {
        for (com.google.common.base.FinalizableReferenceQueue.FinalizerLoader loader : loaders) {
            java.lang.Class<?> finalizer = loader.loadFinalizer();
            if (finalizer != null) {
                return finalizer;
            }
        }
        throw new java.lang.AssertionError();
    }

    static class SystemLoader implements com.google.common.base.FinalizableReferenceQueue.FinalizerLoader {
        static boolean disabled;

        SystemLoader() {
        }

        @Override // com.google.common.base.FinalizableReferenceQueue.FinalizerLoader
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        public java.lang.Class<?> loadFinalizer() {
            if (disabled) {
                return null;
            }
            try {
                java.lang.ClassLoader systemLoader = java.lang.ClassLoader.getSystemClassLoader();
                if (systemLoader == null) {
                    return null;
                }
                try {
                    return systemLoader.loadClass(com.google.common.base.FinalizableReferenceQueue.FINALIZER_CLASS_NAME);
                } catch (java.lang.ClassNotFoundException e) {
                    return null;
                }
            } catch (java.lang.SecurityException e2) {
                com.google.common.base.FinalizableReferenceQueue.logger.info("Not allowed to access system class loader.");
                return null;
            }
        }
    }

    static class DecoupledLoader implements com.google.common.base.FinalizableReferenceQueue.FinalizerLoader {
        private static final java.lang.String LOADING_ERROR = "Could not load Finalizer in its own class loader. Loading Finalizer in the current class loader instead. As a result, you will not be able to garbage collect this class loader. To support reclaiming this class loader, either resolve the underlying issue, or move Guava to your system class path.";

        DecoupledLoader() {
        }

        @Override // com.google.common.base.FinalizableReferenceQueue.FinalizerLoader
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        public java.lang.Class<?> loadFinalizer() {
            try {
                java.lang.ClassLoader finalizerLoader = newLoader(getBaseUrl());
                return finalizerLoader.loadClass(com.google.common.base.FinalizableReferenceQueue.FINALIZER_CLASS_NAME);
            } catch (java.lang.Exception e) {
                com.google.common.base.FinalizableReferenceQueue.logger.log(java.util.logging.Level.WARNING, LOADING_ERROR, (java.lang.Throwable) e);
                return null;
            }
        }

        java.net.URL getBaseUrl() throws java.io.IOException {
            java.lang.String finalizerPath = java.lang.String.valueOf(com.google.common.base.FinalizableReferenceQueue.FINALIZER_CLASS_NAME.replace('.', '/')).concat(".class");
            java.net.URL finalizerUrl = getClass().getClassLoader().getResource(finalizerPath);
            if (finalizerUrl == null) {
                throw new java.io.FileNotFoundException(finalizerPath);
            }
            java.lang.String urlString = finalizerUrl.toString();
            if (!urlString.endsWith(finalizerPath)) {
                java.lang.String strValueOf = java.lang.String.valueOf(urlString);
                throw new java.io.IOException(strValueOf.length() != 0 ? "Unsupported path style: ".concat(strValueOf) : new java.lang.String("Unsupported path style: "));
            }
            return new java.net.URL(finalizerUrl, urlString.substring(0, urlString.length() - finalizerPath.length()));
        }

        java.net.URLClassLoader newLoader(java.net.URL base) {
            return new java.net.URLClassLoader(new java.net.URL[]{base}, null);
        }
    }

    static class DirectLoader implements com.google.common.base.FinalizableReferenceQueue.FinalizerLoader {
        DirectLoader() {
        }

        @Override // com.google.common.base.FinalizableReferenceQueue.FinalizerLoader
        public java.lang.Class<?> loadFinalizer() {
            try {
                return java.lang.Class.forName(com.google.common.base.FinalizableReferenceQueue.FINALIZER_CLASS_NAME);
            } catch (java.lang.ClassNotFoundException e) {
                throw new java.lang.AssertionError(e);
            }
        }
    }

    static java.lang.reflect.Method getStartFinalizer(java.lang.Class<?> finalizer) {
        try {
            return finalizer.getMethod("startFinalizer", java.lang.Class.class, java.lang.ref.ReferenceQueue.class, java.lang.ref.PhantomReference.class);
        } catch (java.lang.NoSuchMethodException e) {
            throw new java.lang.AssertionError(e);
        }
    }
}
