package com.google.common.base;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Throwables {
    private static final java.lang.String JAVA_LANG_ACCESS_CLASSNAME = "sun.misc.JavaLangAccess";
    static final java.lang.String SHARED_SECRETS_CLASSNAME = "sun.misc.SharedSecrets";

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private static final java.lang.reflect.Method getStackTraceDepthMethod;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private static final java.lang.reflect.Method getStackTraceElementMethod;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private static final java.lang.Object jla;

    private Throwables() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X extends java.lang.Throwable */
    public static <X extends java.lang.Throwable> void throwIfInstanceOf(java.lang.Throwable throwable, java.lang.Class<X> declaredType) throws java.lang.Throwable {
        com.google.common.base.Preconditions.checkNotNull(throwable);
        if (declaredType.isInstance(throwable)) {
            throw declaredType.cast(throwable);
        }
    }

    @java.lang.Deprecated
    public static <X extends java.lang.Throwable> void propagateIfInstanceOf(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Throwable throwable, java.lang.Class<X> declaredType) throws java.lang.Throwable {
        if (throwable != null) {
            throwIfInstanceOf(throwable, declaredType);
        }
    }

    public static void throwIfUnchecked(java.lang.Throwable throwable) {
        com.google.common.base.Preconditions.checkNotNull(throwable);
        if (throwable instanceof java.lang.RuntimeException) {
            throw ((java.lang.RuntimeException) throwable);
        }
        if (throwable instanceof java.lang.Error) {
            throw ((java.lang.Error) throwable);
        }
    }

    @java.lang.Deprecated
    public static void propagateIfPossible(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Throwable throwable) {
        if (throwable != null) {
            throwIfUnchecked(throwable);
        }
    }

    public static <X extends java.lang.Throwable> void propagateIfPossible(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Throwable throwable, java.lang.Class<X> declaredType) throws java.lang.Throwable {
        propagateIfInstanceOf(throwable, declaredType);
        propagateIfPossible(throwable);
    }

    public static <X1 extends java.lang.Throwable, X2 extends java.lang.Throwable> void propagateIfPossible(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Throwable throwable, java.lang.Class<X1> declaredType1, java.lang.Class<X2> declaredType2) throws java.lang.Throwable {
        com.google.common.base.Preconditions.checkNotNull(declaredType2);
        propagateIfInstanceOf(throwable, declaredType1);
        propagateIfPossible(throwable, declaredType2);
    }

    @java.lang.Deprecated
    public static java.lang.RuntimeException propagate(java.lang.Throwable throwable) {
        throwIfUnchecked(throwable);
        throw new java.lang.RuntimeException(throwable);
    }

    public static java.lang.Throwable getRootCause(java.lang.Throwable throwable) {
        java.lang.Throwable slowPointer = throwable;
        boolean advanceSlowPointer = false;
        while (true) {
            java.lang.Throwable cause = throwable.getCause();
            if (cause != null) {
                throwable = cause;
                if (throwable == slowPointer) {
                    throw new java.lang.IllegalArgumentException("Loop in causal chain detected.", throwable);
                }
                if (advanceSlowPointer) {
                    slowPointer = slowPointer.getCause();
                }
                advanceSlowPointer = !advanceSlowPointer;
            } else {
                return throwable;
            }
        }
    }

    public static java.util.List<java.lang.Throwable> getCausalChain(java.lang.Throwable throwable) {
        com.google.common.base.Preconditions.checkNotNull(throwable);
        java.util.List<java.lang.Throwable> causes = new java.util.ArrayList<>(4);
        causes.add(throwable);
        java.lang.Throwable slowPointer = throwable;
        boolean advanceSlowPointer = false;
        while (true) {
            java.lang.Throwable cause = throwable.getCause();
            if (cause != null) {
                throwable = cause;
                causes.add(throwable);
                if (throwable == slowPointer) {
                    throw new java.lang.IllegalArgumentException("Loop in causal chain detected.", throwable);
                }
                if (advanceSlowPointer) {
                    slowPointer = slowPointer.getCause();
                }
                advanceSlowPointer = !advanceSlowPointer;
            } else {
                return java.util.Collections.unmodifiableList(causes);
            }
        }
    }

    public static <X extends java.lang.Throwable> X getCauseAs(java.lang.Throwable throwable, java.lang.Class<X> expectedCauseType) {
        try {
            return expectedCauseType.cast(throwable.getCause());
        } catch (java.lang.ClassCastException e) {
            e.initCause(throwable);
            throw e;
        }
    }

    public static java.lang.String getStackTraceAsString(java.lang.Throwable throwable) {
        java.io.StringWriter stringWriter = new java.io.StringWriter();
        throwable.printStackTrace(new java.io.PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public static java.util.List<java.lang.StackTraceElement> lazyStackTrace(java.lang.Throwable throwable) {
        if (lazyStackTraceIsLazy()) {
            return jlaStackTrace(throwable);
        }
        return java.util.Collections.unmodifiableList(java.util.Arrays.asList(throwable.getStackTrace()));
    }

    public static boolean lazyStackTraceIsLazy() {
        return (getStackTraceElementMethod == null || getStackTraceDepthMethod == null) ? false : true;
    }

    private static java.util.List<java.lang.StackTraceElement> jlaStackTrace(final java.lang.Throwable t) {
        com.google.common.base.Preconditions.checkNotNull(t);
        return new java.util.AbstractList<java.lang.StackTraceElement>() { // from class: com.google.common.base.Throwables.1
            @Override // java.util.AbstractList, java.util.List
            public java.lang.StackTraceElement get(int n) {
                return (java.lang.StackTraceElement) com.google.common.base.Throwables.invokeAccessibleNonThrowingMethod(com.google.common.base.Throwables.getStackTraceElementMethod, com.google.common.base.Throwables.jla, t, java.lang.Integer.valueOf(n));
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return ((java.lang.Integer) com.google.common.base.Throwables.invokeAccessibleNonThrowingMethod(com.google.common.base.Throwables.getStackTraceDepthMethod, com.google.common.base.Throwables.jla, t)).intValue();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.Object invokeAccessibleNonThrowingMethod(java.lang.reflect.Method method, java.lang.Object receiver, java.lang.Object... params) {
        try {
            return method.invoke(receiver, params);
        } catch (java.lang.IllegalAccessException e) {
            throw new java.lang.RuntimeException(e);
        } catch (java.lang.reflect.InvocationTargetException e2) {
            throw propagate(e2.getCause());
        }
    }

    static {
        java.lang.Object jla2 = getJLA();
        jla = jla2;
        getStackTraceElementMethod = jla2 == null ? null : getGetMethod();
        getStackTraceDepthMethod = jla2 != null ? getSizeMethod() : null;
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private static java.lang.Object getJLA() {
        try {
            java.lang.Class<?> sharedSecrets = java.lang.Class.forName(SHARED_SECRETS_CLASSNAME, false, null);
            java.lang.reflect.Method langAccess = sharedSecrets.getMethod("getJavaLangAccess", new java.lang.Class[0]);
            return langAccess.invoke(null, new java.lang.Object[0]);
        } catch (java.lang.ThreadDeath death) {
            throw death;
        } catch (java.lang.Throwable th) {
            return null;
        }
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private static java.lang.reflect.Method getGetMethod() {
        return getJlaMethod("getStackTraceElement", java.lang.Throwable.class, java.lang.Integer.TYPE);
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private static java.lang.reflect.Method getSizeMethod() throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        try {
            java.lang.reflect.Method getStackTraceDepth = getJlaMethod("getStackTraceDepth", java.lang.Throwable.class);
            if (getStackTraceDepth == null) {
                return null;
            }
            getStackTraceDepth.invoke(getJLA(), new java.lang.Throwable());
            return getStackTraceDepth;
        } catch (java.lang.IllegalAccessException | java.lang.UnsupportedOperationException | java.lang.reflect.InvocationTargetException e) {
            return null;
        }
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private static java.lang.reflect.Method getJlaMethod(java.lang.String name, java.lang.Class<?>... parameterTypes) throws java.lang.ThreadDeath {
        try {
            return java.lang.Class.forName(JAVA_LANG_ACCESS_CLASSNAME, false, null).getMethod(name, parameterTypes);
        } catch (java.lang.ThreadDeath death) {
            throw death;
        } catch (java.lang.Throwable th) {
            return null;
        }
    }
}
