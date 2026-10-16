package com.ucar.protocol;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class ParamValidation {
    public static void checkNotNullParameter(java.lang.Object value, java.lang.String paramName) {
        if (value == null) {
            throwParameterIsNullNPE(paramName);
        }
    }

    public static void checkNotNullExpressionValue(java.lang.Object value, java.lang.String expression) {
        if (value == null) {
            throw ((java.lang.NullPointerException) sanitizeStackTrace(new java.lang.NullPointerException(expression + " must not be null")));
        }
    }

    private static void throwParameterIsNullNPE(java.lang.String paramName) {
        throw ((java.lang.NullPointerException) sanitizeStackTrace(new java.lang.NullPointerException(createParameterIsNullExceptionMessage(paramName))));
    }

    private static <T extends java.lang.Throwable> T sanitizeStackTrace(T t) {
        return (T) sanitizeStackTrace(t, com.ucar.protocol.ParamValidation.class.getName());
    }

    private static <T extends java.lang.Throwable> T sanitizeStackTrace(T throwable, java.lang.String classNameToDrop) {
        java.lang.StackTraceElement[] stackTrace = throwable.getStackTrace();
        int size = stackTrace.length;
        int lastIntrinsic = -1;
        for (int i = 0; i < size; i++) {
            if (classNameToDrop.equals(stackTrace[i].getClassName())) {
                lastIntrinsic = i;
            }
        }
        int i2 = lastIntrinsic + 1;
        java.lang.StackTraceElement[] newStackTrace = (java.lang.StackTraceElement[]) java.util.Arrays.copyOfRange(stackTrace, i2, size);
        throwable.setStackTrace(newStackTrace);
        return throwable;
    }

    private static java.lang.String createParameterIsNullExceptionMessage(java.lang.String paramName) {
        java.lang.StackTraceElement[] stackTraceElements = java.lang.Thread.currentThread().getStackTrace();
        java.lang.StackTraceElement caller = stackTraceElements[4];
        java.lang.String className = caller.getClassName();
        java.lang.String methodName = caller.getMethodName();
        return "Parameter specified as non-null is null: method " + className + "." + methodName + ", parameter " + paramName;
    }

    public static boolean areEqual(java.lang.Object first, java.lang.Object second) {
        return java.util.Objects.equals(first, second);
    }
}
