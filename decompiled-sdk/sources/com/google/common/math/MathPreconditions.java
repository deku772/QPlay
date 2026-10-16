package com.google.common.math;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class MathPreconditions {
    static int checkPositive(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String role, int x) {
        if (x <= 0) {
            throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(role).length() + 26).append(role).append(" (").append(x).append(") must be > 0").toString());
        }
        return x;
    }

    static long checkPositive(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String role, long x) {
        if (x <= 0) {
            throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(role).length() + 35).append(role).append(" (").append(x).append(") must be > 0").toString());
        }
        return x;
    }

    static java.math.BigInteger checkPositive(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String role, java.math.BigInteger x) {
        if (x.signum() <= 0) {
            java.lang.String strValueOf = java.lang.String.valueOf(x);
            throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(role).length() + 15 + java.lang.String.valueOf(strValueOf).length()).append(role).append(" (").append(strValueOf).append(") must be > 0").toString());
        }
        return x;
    }

    static int checkNonNegative(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String role, int x) {
        if (x < 0) {
            throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(role).length() + 27).append(role).append(" (").append(x).append(") must be >= 0").toString());
        }
        return x;
    }

    static long checkNonNegative(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String role, long x) {
        if (x < 0) {
            throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(role).length() + 36).append(role).append(" (").append(x).append(") must be >= 0").toString());
        }
        return x;
    }

    static java.math.BigInteger checkNonNegative(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String role, java.math.BigInteger x) {
        if (x.signum() < 0) {
            java.lang.String strValueOf = java.lang.String.valueOf(x);
            throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(role).length() + 16 + java.lang.String.valueOf(strValueOf).length()).append(role).append(" (").append(strValueOf).append(") must be >= 0").toString());
        }
        return x;
    }

    static double checkNonNegative(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String role, double x) {
        if (x < 0.0d) {
            throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(role).length() + 40).append(role).append(" (").append(x).append(") must be >= 0").toString());
        }
        return x;
    }

    static void checkRoundingUnnecessary(boolean condition) {
        if (!condition) {
            throw new java.lang.ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
        }
    }

    static void checkInRangeForRoundingInputs(boolean condition, double input, java.math.RoundingMode mode) {
        if (!condition) {
            java.lang.String strValueOf = java.lang.String.valueOf(mode);
            throw new java.lang.ArithmeticException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 83).append("rounded value is out of range for input ").append(input).append(" and rounding mode ").append(strValueOf).toString());
        }
    }

    static void checkNoOverflow(boolean condition, java.lang.String methodName, int a, int b) {
        if (!condition) {
            throw new java.lang.ArithmeticException(new java.lang.StringBuilder(java.lang.String.valueOf(methodName).length() + 36).append("overflow: ").append(methodName).append("(").append(a).append(", ").append(b).append(")").toString());
        }
    }

    static void checkNoOverflow(boolean condition, java.lang.String methodName, long a, long b) {
        if (!condition) {
            throw new java.lang.ArithmeticException(new java.lang.StringBuilder(java.lang.String.valueOf(methodName).length() + 54).append("overflow: ").append(methodName).append("(").append(a).append(", ").append(b).append(")").toString());
        }
    }

    private MathPreconditions() {
    }
}
