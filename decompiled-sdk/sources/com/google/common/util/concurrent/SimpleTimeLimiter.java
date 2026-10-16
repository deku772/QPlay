package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class SimpleTimeLimiter implements com.google.common.util.concurrent.TimeLimiter {
    private final java.util.concurrent.ExecutorService executor;

    private SimpleTimeLimiter(java.util.concurrent.ExecutorService executor) {
        this.executor = (java.util.concurrent.ExecutorService) com.google.common.base.Preconditions.checkNotNull(executor);
    }

    public static com.google.common.util.concurrent.SimpleTimeLimiter create(java.util.concurrent.ExecutorService executor) {
        return new com.google.common.util.concurrent.SimpleTimeLimiter(executor);
    }

    @Override // com.google.common.util.concurrent.TimeLimiter
    public <T> T newProxy(final T t, java.lang.Class<T> cls, final long j, final java.util.concurrent.TimeUnit timeUnit) throws java.lang.SecurityException {
        com.google.common.base.Preconditions.checkNotNull(t);
        com.google.common.base.Preconditions.checkNotNull(cls);
        com.google.common.base.Preconditions.checkNotNull(timeUnit);
        checkPositiveTimeout(j);
        com.google.common.base.Preconditions.checkArgument(cls.isInterface(), "interfaceType must be an interface type");
        final java.util.Set<java.lang.reflect.Method> setFindInterruptibleMethods = findInterruptibleMethods(cls);
        return (T) newProxy(cls, new java.lang.reflect.InvocationHandler() { // from class: com.google.common.util.concurrent.SimpleTimeLimiter.1
            @Override // java.lang.reflect.InvocationHandler
            public java.lang.Object invoke(java.lang.Object obj, final java.lang.reflect.Method method, final java.lang.Object[] args) throws java.lang.Throwable {
                java.util.concurrent.Callable<java.lang.Object> callable = new java.util.concurrent.Callable<java.lang.Object>() { // from class: com.google.common.util.concurrent.SimpleTimeLimiter.1.1
                    @Override // java.util.concurrent.Callable
                    public java.lang.Object call() throws java.lang.Exception {
                        try {
                            return method.invoke(t, args);
                        } catch (java.lang.reflect.InvocationTargetException e) {
                            throw com.google.common.util.concurrent.SimpleTimeLimiter.throwCause(e, false);
                        }
                    }
                };
                return com.google.common.util.concurrent.SimpleTimeLimiter.this.callWithTimeout(callable, j, timeUnit, setFindInterruptibleMethods.contains(method));
            }
        });
    }

    private static <T> T newProxy(java.lang.Class<T> interfaceType, java.lang.reflect.InvocationHandler handler) throws java.lang.IllegalArgumentException {
        java.lang.Object object = java.lang.reflect.Proxy.newProxyInstance(interfaceType.getClassLoader(), new java.lang.Class[]{interfaceType}, handler);
        return interfaceType.cast(object);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T> T callWithTimeout(java.util.concurrent.Callable<T> callable, long j, java.util.concurrent.TimeUnit timeUnit, boolean z) throws java.lang.Exception {
        com.google.common.base.Preconditions.checkNotNull(callable);
        com.google.common.base.Preconditions.checkNotNull(timeUnit);
        checkPositiveTimeout(j);
        java.util.concurrent.Future<T> futureSubmit = this.executor.submit(callable);
        try {
            if (z) {
                try {
                    return futureSubmit.get(j, timeUnit);
                } catch (java.lang.InterruptedException e) {
                    futureSubmit.cancel(true);
                    throw e;
                }
            }
            return (T) com.google.common.util.concurrent.Uninterruptibles.getUninterruptibly(futureSubmit, j, timeUnit);
        } catch (java.util.concurrent.ExecutionException e2) {
            throw throwCause(e2, true);
        } catch (java.util.concurrent.TimeoutException e3) {
            futureSubmit.cancel(true);
            throw new com.google.common.util.concurrent.UncheckedTimeoutException(e3);
        }
    }

    @Override // com.google.common.util.concurrent.TimeLimiter
    public <T> T callWithTimeout(java.util.concurrent.Callable<T> callable, long timeoutDuration, java.util.concurrent.TimeUnit timeoutUnit) throws java.lang.Exception {
        com.google.common.base.Preconditions.checkNotNull(callable);
        com.google.common.base.Preconditions.checkNotNull(timeoutUnit);
        checkPositiveTimeout(timeoutDuration);
        java.util.concurrent.Future<T> future = this.executor.submit(callable);
        try {
            return future.get(timeoutDuration, timeoutUnit);
        } catch (java.lang.InterruptedException | java.util.concurrent.TimeoutException e) {
            future.cancel(true);
            throw e;
        } catch (java.util.concurrent.ExecutionException e2) {
            wrapAndThrowExecutionExceptionOrError(e2.getCause());
            throw new java.lang.AssertionError();
        }
    }

    @Override // com.google.common.util.concurrent.TimeLimiter
    public <T> T callUninterruptiblyWithTimeout(java.util.concurrent.Callable<T> callable, long j, java.util.concurrent.TimeUnit timeUnit) throws java.util.concurrent.ExecutionException, java.util.concurrent.TimeoutException {
        com.google.common.base.Preconditions.checkNotNull(callable);
        com.google.common.base.Preconditions.checkNotNull(timeUnit);
        checkPositiveTimeout(j);
        java.util.concurrent.Future<T> futureSubmit = this.executor.submit(callable);
        try {
            return (T) com.google.common.util.concurrent.Uninterruptibles.getUninterruptibly(futureSubmit, j, timeUnit);
        } catch (java.util.concurrent.ExecutionException e) {
            wrapAndThrowExecutionExceptionOrError(e.getCause());
            throw new java.lang.AssertionError();
        } catch (java.util.concurrent.TimeoutException e2) {
            futureSubmit.cancel(true);
            throw e2;
        }
    }

    @Override // com.google.common.util.concurrent.TimeLimiter
    public void runWithTimeout(java.lang.Runnable runnable, long timeoutDuration, java.util.concurrent.TimeUnit timeoutUnit) throws java.lang.Exception {
        com.google.common.base.Preconditions.checkNotNull(runnable);
        com.google.common.base.Preconditions.checkNotNull(timeoutUnit);
        checkPositiveTimeout(timeoutDuration);
        java.util.concurrent.Future<?> future = this.executor.submit(runnable);
        try {
            future.get(timeoutDuration, timeoutUnit);
        } catch (java.lang.InterruptedException | java.util.concurrent.TimeoutException e) {
            future.cancel(true);
            throw e;
        } catch (java.util.concurrent.ExecutionException e2) {
            wrapAndThrowRuntimeExecutionExceptionOrError(e2.getCause());
            throw new java.lang.AssertionError();
        }
    }

    @Override // com.google.common.util.concurrent.TimeLimiter
    public void runUninterruptiblyWithTimeout(java.lang.Runnable runnable, long timeoutDuration, java.util.concurrent.TimeUnit timeoutUnit) throws java.util.concurrent.TimeoutException {
        com.google.common.base.Preconditions.checkNotNull(runnable);
        com.google.common.base.Preconditions.checkNotNull(timeoutUnit);
        checkPositiveTimeout(timeoutDuration);
        java.util.concurrent.Future<?> future = this.executor.submit(runnable);
        try {
            com.google.common.util.concurrent.Uninterruptibles.getUninterruptibly(future, timeoutDuration, timeoutUnit);
        } catch (java.util.concurrent.ExecutionException e) {
            wrapAndThrowRuntimeExecutionExceptionOrError(e.getCause());
            throw new java.lang.AssertionError();
        } catch (java.util.concurrent.TimeoutException e2) {
            future.cancel(true);
            throw e2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.Exception throwCause(java.lang.Exception e, boolean combineStackTraces) throws java.lang.Exception {
        java.lang.Throwable cause = e.getCause();
        if (cause == null) {
            throw e;
        }
        if (combineStackTraces) {
            java.lang.StackTraceElement[] combined = (java.lang.StackTraceElement[]) com.google.common.collect.ObjectArrays.concat(cause.getStackTrace(), e.getStackTrace(), java.lang.StackTraceElement.class);
            cause.setStackTrace(combined);
        }
        if (cause instanceof java.lang.Exception) {
            throw ((java.lang.Exception) cause);
        }
        if (cause instanceof java.lang.Error) {
            throw ((java.lang.Error) cause);
        }
        throw e;
    }

    private static java.util.Set<java.lang.reflect.Method> findInterruptibleMethods(java.lang.Class<?> interfaceType) throws java.lang.SecurityException {
        java.util.Set<java.lang.reflect.Method> set = com.google.common.collect.Sets.newHashSet();
        for (java.lang.reflect.Method m : interfaceType.getMethods()) {
            if (declaresInterruptedEx(m)) {
                set.add(m);
            }
        }
        return set;
    }

    private static boolean declaresInterruptedEx(java.lang.reflect.Method method) {
        for (java.lang.Class<?> exType : method.getExceptionTypes()) {
            if (exType == java.lang.InterruptedException.class) {
                return true;
            }
        }
        return false;
    }

    private void wrapAndThrowExecutionExceptionOrError(java.lang.Throwable cause) throws java.util.concurrent.ExecutionException {
        if (cause instanceof java.lang.Error) {
            throw new com.google.common.util.concurrent.ExecutionError((java.lang.Error) cause);
        }
        if (cause instanceof java.lang.RuntimeException) {
            throw new com.google.common.util.concurrent.UncheckedExecutionException(cause);
        }
        throw new java.util.concurrent.ExecutionException(cause);
    }

    private void wrapAndThrowRuntimeExecutionExceptionOrError(java.lang.Throwable cause) {
        if (cause instanceof java.lang.Error) {
            throw new com.google.common.util.concurrent.ExecutionError((java.lang.Error) cause);
        }
        throw new com.google.common.util.concurrent.UncheckedExecutionException(cause);
    }

    private static void checkPositiveTimeout(long timeoutDuration) {
        com.google.common.base.Preconditions.checkArgument(timeoutDuration > 0, "timeout must be positive: %s", timeoutDuration);
    }
}
