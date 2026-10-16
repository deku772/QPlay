package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class FuturesGetChecked {
    private static final com.google.common.collect.Ordering<java.lang.reflect.Constructor<?>> WITH_STRING_PARAM_FIRST = com.google.common.collect.Ordering.natural().onResultOf(new com.google.common.base.Function<java.lang.reflect.Constructor<?>, java.lang.Boolean>() { // from class: com.google.common.util.concurrent.FuturesGetChecked.1
        @Override // com.google.common.base.Function
        public java.lang.Boolean apply(java.lang.reflect.Constructor<?> input) {
            return java.lang.Boolean.valueOf(java.util.Arrays.asList(input.getParameterTypes()).contains(java.lang.String.class));
        }
    }).reverse();

    interface GetCheckedTypeValidator {
        void validateClass(java.lang.Class<? extends java.lang.Exception> cls);
    }

    static <V, X extends java.lang.Exception> V getChecked(java.util.concurrent.Future<V> future, java.lang.Class<X> cls) throws java.lang.Exception {
        return (V) getChecked(bestGetCheckedTypeValidator(), future, cls);
    }

    static <V, X extends java.lang.Exception> V getChecked(com.google.common.util.concurrent.FuturesGetChecked.GetCheckedTypeValidator validator, java.util.concurrent.Future<V> future, java.lang.Class<X> exceptionClass) throws java.lang.Exception {
        validator.validateClass(exceptionClass);
        try {
            return future.get();
        } catch (java.lang.InterruptedException e) {
            java.lang.Thread.currentThread().interrupt();
            throw newWithCause(exceptionClass, e);
        } catch (java.util.concurrent.ExecutionException e2) {
            wrapAndThrowExceptionOrError(e2.getCause(), exceptionClass);
            throw new java.lang.AssertionError();
        }
    }

    static <V, X extends java.lang.Exception> V getChecked(java.util.concurrent.Future<V> future, java.lang.Class<X> exceptionClass, long timeout, java.util.concurrent.TimeUnit unit) throws java.lang.Exception {
        bestGetCheckedTypeValidator().validateClass(exceptionClass);
        try {
            return future.get(timeout, unit);
        } catch (java.lang.InterruptedException e) {
            java.lang.Thread.currentThread().interrupt();
            throw newWithCause(exceptionClass, e);
        } catch (java.util.concurrent.ExecutionException e2) {
            wrapAndThrowExceptionOrError(e2.getCause(), exceptionClass);
            throw new java.lang.AssertionError();
        } catch (java.util.concurrent.TimeoutException e3) {
            throw newWithCause(exceptionClass, e3);
        }
    }

    private static com.google.common.util.concurrent.FuturesGetChecked.GetCheckedTypeValidator bestGetCheckedTypeValidator() {
        return com.google.common.util.concurrent.FuturesGetChecked.GetCheckedTypeValidatorHolder.BEST_VALIDATOR;
    }

    static com.google.common.util.concurrent.FuturesGetChecked.GetCheckedTypeValidator weakSetValidator() {
        return com.google.common.util.concurrent.FuturesGetChecked.GetCheckedTypeValidatorHolder.WeakSetValidator.INSTANCE;
    }

    static com.google.common.util.concurrent.FuturesGetChecked.GetCheckedTypeValidator classValueValidator() {
        return com.google.common.util.concurrent.FuturesGetChecked.GetCheckedTypeValidatorHolder.ClassValueValidator.INSTANCE;
    }

    static class GetCheckedTypeValidatorHolder {
        static final java.lang.String CLASS_VALUE_VALIDATOR_NAME = java.lang.String.valueOf(com.google.common.util.concurrent.FuturesGetChecked.GetCheckedTypeValidatorHolder.class.getName()).concat("$ClassValueValidator");
        static final com.google.common.util.concurrent.FuturesGetChecked.GetCheckedTypeValidator BEST_VALIDATOR = getBestValidator();

        GetCheckedTypeValidatorHolder() {
        }

        enum ClassValueValidator implements com.google.common.util.concurrent.FuturesGetChecked.GetCheckedTypeValidator {
            INSTANCE;

            private static final java.lang.ClassValue<java.lang.Boolean> isValidClass = new java.lang.ClassValue<java.lang.Boolean>() { // from class: com.google.common.util.concurrent.FuturesGetChecked.GetCheckedTypeValidatorHolder.ClassValueValidator.1
                @Override // java.lang.ClassValue
                protected /* bridge */ /* synthetic */ java.lang.Boolean computeValue(java.lang.Class cls) {
                    return computeValue((java.lang.Class<?>) cls);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.lang.ClassValue
                protected java.lang.Boolean computeValue(java.lang.Class<?> type) {
                    com.google.common.util.concurrent.FuturesGetChecked.checkExceptionClassValidity(type.asSubclass(java.lang.Exception.class));
                    return true;
                }
            };

            @Override // com.google.common.util.concurrent.FuturesGetChecked.GetCheckedTypeValidator
            public void validateClass(java.lang.Class<? extends java.lang.Exception> exceptionClass) {
                isValidClass.get(exceptionClass);
            }
        }

        enum WeakSetValidator implements com.google.common.util.concurrent.FuturesGetChecked.GetCheckedTypeValidator {
            INSTANCE;

            private static final java.util.Set<java.lang.ref.WeakReference<java.lang.Class<? extends java.lang.Exception>>> validClasses = new java.util.concurrent.CopyOnWriteArraySet();

            @Override // com.google.common.util.concurrent.FuturesGetChecked.GetCheckedTypeValidator
            public void validateClass(java.lang.Class<? extends java.lang.Exception> exceptionClass) {
                for (java.lang.ref.WeakReference<java.lang.Class<? extends java.lang.Exception>> knownGood : validClasses) {
                    if (exceptionClass.equals(knownGood.get())) {
                        return;
                    }
                }
                com.google.common.util.concurrent.FuturesGetChecked.checkExceptionClassValidity(exceptionClass);
                java.util.Set<java.lang.ref.WeakReference<java.lang.Class<? extends java.lang.Exception>>> set = validClasses;
                if (set.size() > 1000) {
                    set.clear();
                }
                set.add(new java.lang.ref.WeakReference<>(exceptionClass));
            }
        }

        static com.google.common.util.concurrent.FuturesGetChecked.GetCheckedTypeValidator getBestValidator() {
            try {
                java.lang.Class<?> theClass = java.lang.Class.forName(CLASS_VALUE_VALIDATOR_NAME);
                return (com.google.common.util.concurrent.FuturesGetChecked.GetCheckedTypeValidator) theClass.getEnumConstants()[0];
            } catch (java.lang.Throwable th) {
                return com.google.common.util.concurrent.FuturesGetChecked.weakSetValidator();
            }
        }
    }

    private static <X extends java.lang.Exception> void wrapAndThrowExceptionOrError(java.lang.Throwable cause, java.lang.Class<X> exceptionClass) throws java.lang.Exception {
        if (cause instanceof java.lang.Error) {
            throw new com.google.common.util.concurrent.ExecutionError((java.lang.Error) cause);
        }
        if (cause instanceof java.lang.RuntimeException) {
            throw new com.google.common.util.concurrent.UncheckedExecutionException(cause);
        }
        throw newWithCause(exceptionClass, cause);
    }

    private static boolean hasConstructorUsableByGetChecked(java.lang.Class<? extends java.lang.Exception> exceptionClass) {
        try {
            newWithCause(exceptionClass, new java.lang.Exception());
            return true;
        } catch (java.lang.Exception e) {
            return false;
        }
    }

    private static <X extends java.lang.Exception> X newWithCause(java.lang.Class<X> exceptionClass, java.lang.Throwable cause) {
        java.util.List<java.lang.reflect.Constructor<X>> constructors = java.util.Arrays.asList(exceptionClass.getConstructors());
        for (java.lang.reflect.Constructor<X> constructor : preferringStrings(constructors)) {
            X x = (X) newFromConstructor(constructor, cause);
            if (x != null) {
                if (x.getCause() == null) {
                    x.initCause(cause);
                }
                return x;
            }
        }
        java.lang.String strValueOf = java.lang.String.valueOf(exceptionClass);
        throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 82).append("No appropriate constructor for exception of type ").append(strValueOf).append(" in response to chained exception").toString(), cause);
    }

    private static <X extends java.lang.Exception> java.util.List<java.lang.reflect.Constructor<X>> preferringStrings(java.util.List<java.lang.reflect.Constructor<X>> list) {
        return (java.util.List<java.lang.reflect.Constructor<X>>) WITH_STRING_PARAM_FIRST.sortedCopy(list);
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private static <X> X newFromConstructor(java.lang.reflect.Constructor<X> constructor, java.lang.Throwable cause) {
        java.lang.Class<?>[] paramTypes = constructor.getParameterTypes();
        java.lang.Object[] params = new java.lang.Object[paramTypes.length];
        for (int i = 0; i < paramTypes.length; i++) {
            java.lang.Class<?> paramType = paramTypes[i];
            if (paramType.equals(java.lang.String.class)) {
                params[i] = cause.toString();
            } else {
                if (!paramType.equals(java.lang.Throwable.class)) {
                    return null;
                }
                params[i] = cause;
            }
        }
        try {
            return constructor.newInstance(params);
        } catch (java.lang.IllegalAccessException | java.lang.IllegalArgumentException | java.lang.InstantiationException | java.lang.reflect.InvocationTargetException e) {
            return null;
        }
    }

    static boolean isCheckedException(java.lang.Class<? extends java.lang.Exception> type) {
        return !java.lang.RuntimeException.class.isAssignableFrom(type);
    }

    static void checkExceptionClassValidity(java.lang.Class<? extends java.lang.Exception> exceptionClass) {
        com.google.common.base.Preconditions.checkArgument(isCheckedException(exceptionClass), "Futures.getChecked exception type (%s) must not be a RuntimeException", exceptionClass);
        com.google.common.base.Preconditions.checkArgument(hasConstructorUsableByGetChecked(exceptionClass), "Futures.getChecked exception type (%s) must be an accessible class with an accessible constructor whose parameters (if any) must be of type String and/or Throwable", exceptionClass);
    }

    private FuturesGetChecked() {
    }
}
