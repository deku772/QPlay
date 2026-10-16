package com.google.common.math;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class DoubleMath {
    static final int MAX_FACTORIAL = 170;
    private static final double MAX_INT_AS_DOUBLE = 2.147483647E9d;
    private static final double MAX_LONG_AS_DOUBLE_PLUS_ONE = 9.223372036854776E18d;
    private static final double MIN_INT_AS_DOUBLE = -2.147483648E9d;
    private static final double MIN_LONG_AS_DOUBLE = -9.223372036854776E18d;
    private static final double LN_2 = java.lang.Math.log(2.0d);
    static final double[] everySixteenthFactorial = {1.0d, 2.0922789888E13d, 2.631308369336935E35d, 1.2413915592536073E61d, 1.2688693218588417E89d, 7.156945704626381E118d, 9.916779348709496E149d, 1.974506857221074E182d, 3.856204823625804E215d, 5.5502938327393044E249d, 4.7147236359920616E284d};

    static double roundIntermediate(double x, java.math.RoundingMode mode) {
        if (!com.google.common.math.DoubleUtils.isFinite(x)) {
            throw new java.lang.ArithmeticException("input is infinite or NaN");
        }
        switch (com.google.common.math.DoubleMath.AnonymousClass1.$SwitchMap$java$math$RoundingMode[mode.ordinal()]) {
            case 1:
                com.google.common.math.MathPreconditions.checkRoundingUnnecessary(isMathematicalInteger(x));
                return x;
            case 2:
                if (x >= 0.0d || isMathematicalInteger(x)) {
                    return x;
                }
                return ((long) x) - 1;
            case 3:
                if (x <= 0.0d || isMathematicalInteger(x)) {
                    return x;
                }
                return ((long) x) + 1;
            case 4:
                return x;
            case 5:
                if (isMathematicalInteger(x)) {
                    return x;
                }
                return ((long) x) + (x > 0.0d ? 1 : -1);
            case 6:
                return java.lang.Math.rint(x);
            case 7:
                double z = java.lang.Math.rint(x);
                if (java.lang.Math.abs(x - z) == 0.5d) {
                    return java.lang.Math.copySign(0.5d, x) + x;
                }
                return z;
            case 8:
                double z2 = java.lang.Math.rint(x);
                if (java.lang.Math.abs(x - z2) == 0.5d) {
                    return x;
                }
                return z2;
            default:
                throw new java.lang.AssertionError();
        }
    }

    /* renamed from: com.google.common.math.DoubleMath$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$java$math$RoundingMode;

        static {
            int[] iArr = new int[java.math.RoundingMode.values().length];
            $SwitchMap$java$math$RoundingMode = iArr;
            try {
                iArr[java.math.RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[java.math.RoundingMode.FLOOR.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[java.math.RoundingMode.CEILING.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[java.math.RoundingMode.DOWN.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[java.math.RoundingMode.UP.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[java.math.RoundingMode.HALF_EVEN.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[java.math.RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[java.math.RoundingMode.HALF_DOWN.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError e8) {
            }
        }
    }

    public static int roundToInt(double x, java.math.RoundingMode mode) {
        double z = roundIntermediate(x, mode);
        com.google.common.math.MathPreconditions.checkInRangeForRoundingInputs((z > -2.147483649E9d) & (z < 2.147483648E9d), x, mode);
        return (int) z;
    }

    public static long roundToLong(double x, java.math.RoundingMode mode) {
        double z = roundIntermediate(x, mode);
        com.google.common.math.MathPreconditions.checkInRangeForRoundingInputs((MIN_LONG_AS_DOUBLE - z < 1.0d) & (z < MAX_LONG_AS_DOUBLE_PLUS_ONE), x, mode);
        return (long) z;
    }

    public static java.math.BigInteger roundToBigInteger(double x, java.math.RoundingMode mode) {
        double x2 = roundIntermediate(x, mode);
        if ((MIN_LONG_AS_DOUBLE - x2 < 1.0d) & (x2 < MAX_LONG_AS_DOUBLE_PLUS_ONE)) {
            return java.math.BigInteger.valueOf((long) x2);
        }
        int exponent = java.lang.Math.getExponent(x2);
        long significand = com.google.common.math.DoubleUtils.getSignificand(x2);
        java.math.BigInteger result = java.math.BigInteger.valueOf(significand).shiftLeft(exponent - 52);
        return x2 < 0.0d ? result.negate() : result;
    }

    public static boolean isPowerOfTwo(double x) {
        if (x <= 0.0d || !com.google.common.math.DoubleUtils.isFinite(x)) {
            return false;
        }
        long significand = com.google.common.math.DoubleUtils.getSignificand(x);
        return ((significand - 1) & significand) == 0;
    }

    public static double log2(double x) {
        return java.lang.Math.log(x) / LN_2;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int log2(double r9, java.math.RoundingMode r11) {
        /*
            r0 = 0
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L10
            boolean r0 = com.google.common.math.DoubleUtils.isFinite(r9)
            if (r0 == 0) goto L10
            r0 = r2
            goto L11
        L10:
            r0 = r1
        L11:
            java.lang.String r3 = "x must be positive and finite"
            com.google.common.base.Preconditions.checkArgument(r0, r3)
            int r0 = java.lang.Math.getExponent(r9)
            boolean r3 = com.google.common.math.DoubleUtils.isNormal(r9)
            if (r3 != 0) goto L2a
            r1 = 4841369599423283200(0x4330000000000000, double:4.503599627370496E15)
            double r1 = r1 * r9
            int r1 = log2(r1, r11)
            int r1 = r1 + (-52)
            return r1
        L2a:
            int[] r3 = com.google.common.math.DoubleMath.AnonymousClass1.$SwitchMap$java$math$RoundingMode
            int r4 = r11.ordinal()
            r3 = r3[r4]
            switch(r3) {
                case 1: goto L63;
                case 2: goto L6a;
                case 3: goto L5d;
                case 4: goto L53;
                case 5: goto L49;
                case 6: goto L3b;
                case 7: goto L3b;
                case 8: goto L3b;
                default: goto L35;
            }
        L35:
            java.lang.AssertionError r1 = new java.lang.AssertionError
            r1.<init>()
            throw r1
        L3b:
            double r3 = com.google.common.math.DoubleUtils.scaleNormalize(r9)
            double r5 = r3 * r3
            r7 = 4611686018427387904(0x4000000000000000, double:2.0)
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 <= 0) goto L48
            r1 = r2
        L48:
            goto L6c
        L49:
            if (r0 < 0) goto L4c
            r1 = r2
        L4c:
            boolean r3 = isPowerOfTwo(r9)
            r2 = r2 ^ r3
            r1 = r1 & r2
            goto L6c
        L53:
            if (r0 >= 0) goto L56
            r1 = r2
        L56:
            boolean r3 = isPowerOfTwo(r9)
            r2 = r2 ^ r3
            r1 = r1 & r2
            goto L6c
        L5d:
            boolean r1 = isPowerOfTwo(r9)
            r1 = r1 ^ r2
            goto L6c
        L63:
            boolean r1 = isPowerOfTwo(r9)
            com.google.common.math.MathPreconditions.checkRoundingUnnecessary(r1)
        L6a:
            r1 = 0
        L6c:
            if (r1 == 0) goto L71
            int r2 = r0 + 1
            goto L72
        L71:
            r2 = r0
        L72:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.math.DoubleMath.log2(double, java.math.RoundingMode):int");
    }

    public static boolean isMathematicalInteger(double x) {
        return com.google.common.math.DoubleUtils.isFinite(x) && (x == 0.0d || 52 - java.lang.Long.numberOfTrailingZeros(com.google.common.math.DoubleUtils.getSignificand(x)) <= java.lang.Math.getExponent(x));
    }

    public static double factorial(int n) {
        com.google.common.math.MathPreconditions.checkNonNegative("n", n);
        if (n > MAX_FACTORIAL) {
            return Double.POSITIVE_INFINITY;
        }
        double accum = 1.0d;
        for (int i = (n & (-16)) + 1; i <= n; i++) {
            accum *= i;
        }
        return everySixteenthFactorial[n >> 4] * accum;
    }

    public static boolean fuzzyEquals(double a, double b, double tolerance) {
        com.google.common.math.MathPreconditions.checkNonNegative("tolerance", tolerance);
        return java.lang.Math.copySign(a - b, 1.0d) <= tolerance || a == b || (java.lang.Double.isNaN(a) && java.lang.Double.isNaN(b));
    }

    public static int fuzzyCompare(double a, double b, double tolerance) {
        if (fuzzyEquals(a, b, tolerance)) {
            return 0;
        }
        if (a < b) {
            return -1;
        }
        if (a > b) {
            return 1;
        }
        return com.google.common.primitives.Booleans.compare(java.lang.Double.isNaN(a), java.lang.Double.isNaN(b));
    }

    @java.lang.Deprecated
    public static double mean(double... values) {
        com.google.common.base.Preconditions.checkArgument(values.length > 0, "Cannot take mean of 0 values");
        long count = 1;
        double mean = checkFinite(values[0]);
        for (int index = 1; index < values.length; index++) {
            checkFinite(values[index]);
            count++;
            mean += (values[index] - mean) / count;
        }
        return mean;
    }

    @java.lang.Deprecated
    public static double mean(int... values) {
        com.google.common.base.Preconditions.checkArgument(values.length > 0, "Cannot take mean of 0 values");
        long sum = 0;
        for (int i : values) {
            sum += i;
        }
        return sum / values.length;
    }

    @java.lang.Deprecated
    public static double mean(long... values) {
        com.google.common.base.Preconditions.checkArgument(values.length > 0, "Cannot take mean of 0 values");
        long count = 1;
        double mean = values[0];
        for (int index = 1; index < values.length; index++) {
            count++;
            mean += (values[index] - mean) / count;
        }
        return mean;
    }

    @java.lang.Deprecated
    public static double mean(java.lang.Iterable<? extends java.lang.Number> values) {
        return mean(values.iterator());
    }

    @java.lang.Deprecated
    public static double mean(java.util.Iterator<? extends java.lang.Number> values) {
        com.google.common.base.Preconditions.checkArgument(values.hasNext(), "Cannot take mean of 0 values");
        long count = 1;
        double mean = checkFinite(values.next().doubleValue());
        while (values.hasNext()) {
            double value = checkFinite(values.next().doubleValue());
            count++;
            mean += (value - mean) / count;
        }
        return mean;
    }

    private static double checkFinite(double argument) {
        com.google.common.base.Preconditions.checkArgument(com.google.common.math.DoubleUtils.isFinite(argument));
        return argument;
    }

    private DoubleMath() {
    }
}
