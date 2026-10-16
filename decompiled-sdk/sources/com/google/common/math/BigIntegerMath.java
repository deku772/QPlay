package com.google.common.math;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class BigIntegerMath {
    static final int SQRT2_PRECOMPUTE_THRESHOLD = 256;
    static final java.math.BigInteger SQRT2_PRECOMPUTED_BITS = new java.math.BigInteger("16a09e667f3bcc908b2fb1366ea957d3e3adec17512775099da2f590b0667322a", 16);
    private static final double LN_10 = java.lang.Math.log(10.0d);
    private static final double LN_2 = java.lang.Math.log(2.0d);

    public static java.math.BigInteger ceilingPowerOfTwo(java.math.BigInteger x) {
        return java.math.BigInteger.ZERO.setBit(log2(x, java.math.RoundingMode.CEILING));
    }

    public static java.math.BigInteger floorPowerOfTwo(java.math.BigInteger x) {
        return java.math.BigInteger.ZERO.setBit(log2(x, java.math.RoundingMode.FLOOR));
    }

    public static boolean isPowerOfTwo(java.math.BigInteger x) {
        com.google.common.base.Preconditions.checkNotNull(x);
        return x.signum() > 0 && x.getLowestSetBit() == x.bitLength() - 1;
    }

    public static int log2(java.math.BigInteger x, java.math.RoundingMode mode) {
        com.google.common.math.MathPreconditions.checkPositive("x", (java.math.BigInteger) com.google.common.base.Preconditions.checkNotNull(x));
        int logFloor = x.bitLength() - 1;
        switch (com.google.common.math.BigIntegerMath.AnonymousClass1.$SwitchMap$java$math$RoundingMode[mode.ordinal()]) {
            case 1:
                com.google.common.math.MathPreconditions.checkRoundingUnnecessary(isPowerOfTwo(x));
            case 2:
            case 3:
                return logFloor;
            case 4:
            case 5:
                return isPowerOfTwo(x) ? logFloor : logFloor + 1;
            case 6:
            case 7:
            case 8:
                if (logFloor < SQRT2_PRECOMPUTE_THRESHOLD) {
                    java.math.BigInteger halfPower = SQRT2_PRECOMPUTED_BITS.shiftRight(256 - logFloor);
                    if (x.compareTo(halfPower) <= 0) {
                        return logFloor;
                    }
                    return logFloor + 1;
                }
                java.math.BigInteger x2 = x.pow(2);
                int logX2Floor = x2.bitLength() - 1;
                return logX2Floor < (logFloor * 2) + 1 ? logFloor : logFloor + 1;
            default:
                throw new java.lang.AssertionError();
        }
    }

    /* renamed from: com.google.common.math.BigIntegerMath$1, reason: invalid class name */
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
                $SwitchMap$java$math$RoundingMode[java.math.RoundingMode.DOWN.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[java.math.RoundingMode.FLOOR.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[java.math.RoundingMode.UP.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[java.math.RoundingMode.CEILING.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[java.math.RoundingMode.HALF_DOWN.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[java.math.RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[java.math.RoundingMode.HALF_EVEN.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError e8) {
            }
        }
    }

    public static int log10(java.math.BigInteger x, java.math.RoundingMode mode) {
        com.google.common.math.MathPreconditions.checkPositive("x", x);
        if (fitsInLong(x)) {
            return com.google.common.math.LongMath.log10(x.longValue(), mode);
        }
        int approxLog10 = (int) ((log2(x, java.math.RoundingMode.FLOOR) * LN_2) / LN_10);
        java.math.BigInteger approxPow = java.math.BigInteger.TEN.pow(approxLog10);
        int approxCmp = approxPow.compareTo(x);
        if (approxCmp > 0) {
            do {
                approxLog10--;
                approxPow = approxPow.divide(java.math.BigInteger.TEN);
                approxCmp = approxPow.compareTo(x);
            } while (approxCmp > 0);
        } else {
            java.math.BigInteger nextPow = java.math.BigInteger.TEN.multiply(approxPow);
            int nextCmp = nextPow.compareTo(x);
            while (nextCmp <= 0) {
                approxLog10++;
                approxPow = nextPow;
                approxCmp = nextCmp;
                nextPow = java.math.BigInteger.TEN.multiply(approxPow);
                nextCmp = nextPow.compareTo(x);
            }
        }
        int floorLog = approxLog10;
        java.math.BigInteger floorPow = approxPow;
        int floorCmp = approxCmp;
        switch (com.google.common.math.BigIntegerMath.AnonymousClass1.$SwitchMap$java$math$RoundingMode[mode.ordinal()]) {
            case 1:
                com.google.common.math.MathPreconditions.checkRoundingUnnecessary(floorCmp == 0);
            case 2:
            case 3:
                return floorLog;
            case 4:
            case 5:
                return floorPow.equals(x) ? floorLog : floorLog + 1;
            case 6:
            case 7:
            case 8:
                java.math.BigInteger x2 = x.pow(2);
                java.math.BigInteger halfPowerSquared = floorPow.pow(2).multiply(java.math.BigInteger.TEN);
                return x2.compareTo(halfPowerSquared) <= 0 ? floorLog : floorLog + 1;
            default:
                throw new java.lang.AssertionError();
        }
    }

    public static java.math.BigInteger sqrt(java.math.BigInteger x, java.math.RoundingMode mode) {
        com.google.common.math.MathPreconditions.checkNonNegative("x", x);
        if (fitsInLong(x)) {
            return java.math.BigInteger.valueOf(com.google.common.math.LongMath.sqrt(x.longValue(), mode));
        }
        java.math.BigInteger sqrtFloor = sqrtFloor(x);
        switch (com.google.common.math.BigIntegerMath.AnonymousClass1.$SwitchMap$java$math$RoundingMode[mode.ordinal()]) {
            case 1:
                com.google.common.math.MathPreconditions.checkRoundingUnnecessary(sqrtFloor.pow(2).equals(x));
            case 2:
            case 3:
                return sqrtFloor;
            case 4:
            case 5:
                int sqrtFloorInt = sqrtFloor.intValue();
                boolean sqrtFloorIsExact = sqrtFloorInt * sqrtFloorInt == x.intValue() && sqrtFloor.pow(2).equals(x);
                return sqrtFloorIsExact ? sqrtFloor : sqrtFloor.add(java.math.BigInteger.ONE);
            case 6:
            case 7:
            case 8:
                java.math.BigInteger halfSquare = sqrtFloor.pow(2).add(sqrtFloor);
                return halfSquare.compareTo(x) >= 0 ? sqrtFloor : sqrtFloor.add(java.math.BigInteger.ONE);
            default:
                throw new java.lang.AssertionError();
        }
    }

    private static java.math.BigInteger sqrtFloor(java.math.BigInteger x) {
        java.math.BigInteger sqrt0;
        java.math.BigInteger sqrt02;
        int log2 = log2(x, java.math.RoundingMode.FLOOR);
        if (log2 < 1023) {
            sqrt0 = sqrtApproxWithDoubles(x);
        } else {
            int shift = (log2 - 52) & (-2);
            sqrt0 = sqrtApproxWithDoubles(x.shiftRight(shift)).shiftLeft(shift >> 1);
        }
        java.math.BigInteger sqrt1 = sqrt0.add(x.divide(sqrt0)).shiftRight(1);
        if (sqrt0.equals(sqrt1)) {
            return sqrt0;
        }
        do {
            sqrt02 = sqrt1;
            sqrt1 = sqrt02.add(x.divide(sqrt02)).shiftRight(1);
        } while (sqrt1.compareTo(sqrt02) < 0);
        return sqrt02;
    }

    private static java.math.BigInteger sqrtApproxWithDoubles(java.math.BigInteger x) {
        return com.google.common.math.DoubleMath.roundToBigInteger(java.lang.Math.sqrt(com.google.common.math.DoubleUtils.bigToDouble(x)), java.math.RoundingMode.HALF_EVEN);
    }

    public static double roundToDouble(java.math.BigInteger x, java.math.RoundingMode mode) {
        return com.google.common.math.BigIntegerMath.BigIntegerToDoubleRounder.INSTANCE.roundToDouble(x, mode);
    }

    private static class BigIntegerToDoubleRounder extends com.google.common.math.ToDoubleRounder<java.math.BigInteger> {
        static final com.google.common.math.BigIntegerMath.BigIntegerToDoubleRounder INSTANCE = new com.google.common.math.BigIntegerMath.BigIntegerToDoubleRounder();

        private BigIntegerToDoubleRounder() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.math.ToDoubleRounder
        public double roundToDoubleArbitrarily(java.math.BigInteger bigInteger) {
            return com.google.common.math.DoubleUtils.bigToDouble(bigInteger);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.math.ToDoubleRounder
        public int sign(java.math.BigInteger bigInteger) {
            return bigInteger.signum();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.math.ToDoubleRounder
        public java.math.BigInteger toX(double d, java.math.RoundingMode mode) {
            return com.google.common.math.DoubleMath.roundToBigInteger(d, mode);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.math.ToDoubleRounder
        public java.math.BigInteger minus(java.math.BigInteger a, java.math.BigInteger b) {
            return a.subtract(b);
        }
    }

    public static java.math.BigInteger divide(java.math.BigInteger p, java.math.BigInteger q, java.math.RoundingMode mode) {
        java.math.BigDecimal pDec = new java.math.BigDecimal(p);
        java.math.BigDecimal qDec = new java.math.BigDecimal(q);
        return pDec.divide(qDec, 0, mode).toBigIntegerExact();
    }

    public static java.math.BigInteger factorial(int n) {
        com.google.common.math.MathPreconditions.checkNonNegative("n", n);
        if (n < com.google.common.math.LongMath.factorials.length) {
            return java.math.BigInteger.valueOf(com.google.common.math.LongMath.factorials[n]);
        }
        int approxSize = com.google.common.math.IntMath.divide(com.google.common.math.IntMath.log2(n, java.math.RoundingMode.CEILING) * n, 64, java.math.RoundingMode.CEILING);
        java.util.ArrayList<java.math.BigInteger> bignums = new java.util.ArrayList<>(approxSize);
        int startingNumber = com.google.common.math.LongMath.factorials.length;
        long product = com.google.common.math.LongMath.factorials[startingNumber - 1];
        int shift = java.lang.Long.numberOfTrailingZeros(product);
        long product2 = product >> shift;
        int productBits = com.google.common.math.LongMath.log2(product2, java.math.RoundingMode.FLOOR) + 1;
        int bits = com.google.common.math.LongMath.log2(startingNumber, java.math.RoundingMode.FLOOR) + 1;
        int nextPowerOfTwo = 1 << (bits - 1);
        long num = startingNumber;
        while (num <= n) {
            int startingNumber2 = startingNumber;
            if ((nextPowerOfTwo & num) != 0) {
                bits++;
                nextPowerOfTwo <<= 1;
            }
            int tz = java.lang.Long.numberOfTrailingZeros(num);
            long normalizedNum = num >> tz;
            shift += tz;
            int normalizedBits = bits - tz;
            if (normalizedBits + productBits >= 64) {
                bignums.add(java.math.BigInteger.valueOf(product2));
                product2 = 1;
            }
            product2 *= normalizedNum;
            productBits = com.google.common.math.LongMath.log2(product2, java.math.RoundingMode.FLOOR) + 1;
            num++;
            startingNumber = startingNumber2;
        }
        if (product2 > 1) {
            bignums.add(java.math.BigInteger.valueOf(product2));
        }
        return listProduct(bignums).shiftLeft(shift);
    }

    static java.math.BigInteger listProduct(java.util.List<java.math.BigInteger> nums) {
        return listProduct(nums, 0, nums.size());
    }

    static java.math.BigInteger listProduct(java.util.List<java.math.BigInteger> nums, int start, int end) {
        int i = end - start;
        if (i == 0) {
            return java.math.BigInteger.ONE;
        }
        if (i == 1) {
            return nums.get(start);
        }
        if (i == 2) {
            return nums.get(start).multiply(nums.get(start + 1));
        }
        if (i == 3) {
            return nums.get(start).multiply(nums.get(start + 1)).multiply(nums.get(start + 2));
        }
        int m = (end + start) >>> 1;
        return listProduct(nums, start, m).multiply(listProduct(nums, m, end));
    }

    public static java.math.BigInteger binomial(int n, int k) {
        com.google.common.math.MathPreconditions.checkNonNegative("n", n);
        com.google.common.math.MathPreconditions.checkNonNegative("k", k);
        com.google.common.base.Preconditions.checkArgument(k <= n, "k (%s) > n (%s)", k, n);
        if (k > (n >> 1)) {
            k = n - k;
        }
        if (k < com.google.common.math.LongMath.biggestBinomials.length && n <= com.google.common.math.LongMath.biggestBinomials[k]) {
            return java.math.BigInteger.valueOf(com.google.common.math.LongMath.binomial(n, k));
        }
        java.math.BigInteger accum = java.math.BigInteger.ONE;
        long numeratorAccum = n;
        long denominatorAccum = 1;
        int bits = com.google.common.math.LongMath.log2(n, java.math.RoundingMode.CEILING);
        int numeratorBits = bits;
        for (int i = 1; i < k; i++) {
            int p = n - i;
            int q = i + 1;
            if (numeratorBits + bits >= 63) {
                accum = accum.multiply(java.math.BigInteger.valueOf(numeratorAccum)).divide(java.math.BigInteger.valueOf(denominatorAccum));
                numeratorAccum = p;
                denominatorAccum = q;
                numeratorBits = bits;
            } else {
                numeratorAccum *= p;
                denominatorAccum *= q;
                numeratorBits += bits;
            }
        }
        return accum.multiply(java.math.BigInteger.valueOf(numeratorAccum)).divide(java.math.BigInteger.valueOf(denominatorAccum));
    }

    static boolean fitsInLong(java.math.BigInteger x) {
        return x.bitLength() <= 63;
    }

    private BigIntegerMath() {
    }
}
