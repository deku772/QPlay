package com.google.common.math;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
abstract class ToDoubleRounder<X extends java.lang.Number & java.lang.Comparable<X>> {
    abstract X minus(X x, X x2);

    abstract double roundToDoubleArbitrarily(X x);

    abstract int sign(X x);

    abstract X toX(double d, java.math.RoundingMode roundingMode);

    ToDoubleRounder() {
    }

    final double roundToDouble(X x, java.math.RoundingMode mode) {
        double roundCeilingAsDouble;
        java.lang.Number x2;
        java.lang.Number x3;
        double roundFloorAsDouble;
        com.google.common.base.Preconditions.checkNotNull(x, "x");
        com.google.common.base.Preconditions.checkNotNull(mode, "mode");
        double roundArbitrarily = roundToDoubleArbitrarily(x);
        if (java.lang.Double.isInfinite(roundArbitrarily)) {
            switch (com.google.common.math.ToDoubleRounder.AnonymousClass1.$SwitchMap$java$math$RoundingMode[mode.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    return sign(x) * Double.MAX_VALUE;
                case 5:
                    return roundArbitrarily == Double.POSITIVE_INFINITY ? Double.MAX_VALUE : Double.NEGATIVE_INFINITY;
                case 6:
                    return roundArbitrarily == Double.POSITIVE_INFINITY ? Double.POSITIVE_INFINITY : -1.7976931348623157E308d;
                case 7:
                    return roundArbitrarily;
                case 8:
                    java.lang.String strValueOf = java.lang.String.valueOf(x);
                    throw new java.lang.ArithmeticException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 44).append(strValueOf).append(" cannot be represented precisely as a double").toString());
            }
        }
        java.lang.Number x4 = toX(roundArbitrarily, java.math.RoundingMode.UNNECESSARY);
        int cmpXToRoundArbitrarily = ((java.lang.Comparable) x).compareTo(x4);
        switch (com.google.common.math.ToDoubleRounder.AnonymousClass1.$SwitchMap$java$math$RoundingMode[mode.ordinal()]) {
            case 1:
                if (sign(x) < 0) {
                    return cmpXToRoundArbitrarily <= 0 ? roundArbitrarily : java.lang.Math.nextUp(roundArbitrarily);
                }
                if (cmpXToRoundArbitrarily >= 0) {
                    return roundArbitrarily;
                }
                return com.google.common.math.DoubleUtils.nextDown(roundArbitrarily);
            case 2:
            case 3:
            case 4:
                if (cmpXToRoundArbitrarily >= 0) {
                    roundFloorAsDouble = roundArbitrarily;
                    x3 = x4;
                    roundCeilingAsDouble = java.lang.Math.nextUp(roundArbitrarily);
                    if (roundCeilingAsDouble != Double.POSITIVE_INFINITY) {
                        x2 = toX(roundCeilingAsDouble, java.math.RoundingMode.CEILING);
                    } else {
                        return roundFloorAsDouble;
                    }
                } else {
                    roundCeilingAsDouble = roundArbitrarily;
                    x2 = x4;
                    double roundFloorAsDouble2 = com.google.common.math.DoubleUtils.nextDown(roundArbitrarily);
                    if (roundFloorAsDouble2 != Double.NEGATIVE_INFINITY) {
                        x3 = toX(roundFloorAsDouble2, java.math.RoundingMode.FLOOR);
                        roundFloorAsDouble = roundFloorAsDouble2;
                    } else {
                        return roundCeilingAsDouble;
                    }
                }
                int diff = ((java.lang.Comparable) minus(x, x3)).compareTo(minus(x2, x));
                if (diff < 0) {
                    return roundFloorAsDouble;
                }
                if (diff > 0) {
                    return roundCeilingAsDouble;
                }
                int i = com.google.common.math.ToDoubleRounder.AnonymousClass1.$SwitchMap$java$math$RoundingMode[mode.ordinal()];
                if (i == 2) {
                    if ((java.lang.Double.doubleToRawLongBits(roundFloorAsDouble) & 1) == 0) {
                        return roundFloorAsDouble;
                    }
                    return roundCeilingAsDouble;
                }
                if (i == 3) {
                    return sign(x) >= 0 ? roundFloorAsDouble : roundCeilingAsDouble;
                }
                if (i == 4) {
                    return sign(x) >= 0 ? roundCeilingAsDouble : roundFloorAsDouble;
                }
                throw new java.lang.AssertionError("impossible");
            case 5:
                if (cmpXToRoundArbitrarily >= 0) {
                    return roundArbitrarily;
                }
                return com.google.common.math.DoubleUtils.nextDown(roundArbitrarily);
            case 6:
                return cmpXToRoundArbitrarily <= 0 ? roundArbitrarily : java.lang.Math.nextUp(roundArbitrarily);
            case 7:
                if (sign(x) >= 0) {
                    return cmpXToRoundArbitrarily <= 0 ? roundArbitrarily : java.lang.Math.nextUp(roundArbitrarily);
                }
                if (cmpXToRoundArbitrarily >= 0) {
                    return roundArbitrarily;
                }
                return com.google.common.math.DoubleUtils.nextDown(roundArbitrarily);
            case 8:
                com.google.common.math.MathPreconditions.checkRoundingUnnecessary(cmpXToRoundArbitrarily == 0);
                return roundArbitrarily;
            default:
                throw new java.lang.AssertionError("impossible");
        }
    }

    /* renamed from: com.google.common.math.ToDoubleRounder$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$java$math$RoundingMode;

        static {
            int[] iArr = new int[java.math.RoundingMode.values().length];
            $SwitchMap$java$math$RoundingMode = iArr;
            try {
                iArr[java.math.RoundingMode.DOWN.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[java.math.RoundingMode.HALF_EVEN.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[java.math.RoundingMode.HALF_DOWN.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[java.math.RoundingMode.HALF_UP.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[java.math.RoundingMode.FLOOR.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[java.math.RoundingMode.CEILING.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[java.math.RoundingMode.UP.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[java.math.RoundingMode.UNNECESSARY.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError e8) {
            }
        }
    }
}
