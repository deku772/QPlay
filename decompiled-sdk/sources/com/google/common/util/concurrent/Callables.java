package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Callables {
    private Callables() {
    }

    public static <T> java.util.concurrent.Callable<T> returning(@org.checkerframework.checker.nullness.compatqual.NullableDecl final T value) {
        return new java.util.concurrent.Callable<T>() { // from class: com.google.common.util.concurrent.Callables.1
            @Override // java.util.concurrent.Callable
            public T call() {
                return (T) value;
            }
        };
    }

    public static <T> com.google.common.util.concurrent.AsyncCallable<T> asAsyncCallable(final java.util.concurrent.Callable<T> callable, final com.google.common.util.concurrent.ListeningExecutorService listeningExecutorService) {
        com.google.common.base.Preconditions.checkNotNull(callable);
        com.google.common.base.Preconditions.checkNotNull(listeningExecutorService);
        return new com.google.common.util.concurrent.AsyncCallable<T>() { // from class: com.google.common.util.concurrent.Callables.2
            @Override // com.google.common.util.concurrent.AsyncCallable
            public com.google.common.util.concurrent.ListenableFuture<T> call() throws java.lang.Exception {
                return listeningExecutorService.submit((java.util.concurrent.Callable) callable);
            }
        };
    }

    static <T> java.util.concurrent.Callable<T> threadRenaming(final java.util.concurrent.Callable<T> callable, final com.google.common.base.Supplier<java.lang.String> nameSupplier) {
        com.google.common.base.Preconditions.checkNotNull(nameSupplier);
        com.google.common.base.Preconditions.checkNotNull(callable);
        return new java.util.concurrent.Callable<T>() { // from class: com.google.common.util.concurrent.Callables.3
            @Override // java.util.concurrent.Callable
            public T call() throws java.lang.Exception {
                java.lang.Thread threadCurrentThread = java.lang.Thread.currentThread();
                java.lang.String name = threadCurrentThread.getName();
                boolean zTrySetName = com.google.common.util.concurrent.Callables.trySetName((java.lang.String) nameSupplier.get(), threadCurrentThread);
                try {
                    return (T) callable.call();
                } finally {
                    if (zTrySetName) {
                        com.google.common.util.concurrent.Callables.trySetName(name, threadCurrentThread);
                    }
                }
            }
        };
    }

    static java.lang.Runnable threadRenaming(final java.lang.Runnable task, final com.google.common.base.Supplier<java.lang.String> nameSupplier) {
        com.google.common.base.Preconditions.checkNotNull(nameSupplier);
        com.google.common.base.Preconditions.checkNotNull(task);
        return new java.lang.Runnable() { // from class: com.google.common.util.concurrent.Callables.4
            @Override // java.lang.Runnable
            public void run() {
                java.lang.Thread currentThread = java.lang.Thread.currentThread();
                java.lang.String oldName = currentThread.getName();
                boolean restoreName = com.google.common.util.concurrent.Callables.trySetName((java.lang.String) nameSupplier.get(), currentThread);
                try {
                    task.run();
                } finally {
                    if (restoreName) {
                        com.google.common.util.concurrent.Callables.trySetName(oldName, currentThread);
                    }
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean trySetName(java.lang.String threadName, java.lang.Thread currentThread) {
        try {
            currentThread.setName(threadName);
            return true;
        } catch (java.lang.SecurityException e) {
            return false;
        }
    }
}
