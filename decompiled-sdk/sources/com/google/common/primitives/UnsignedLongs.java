package com.google.common.primitives;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class UnsignedLongs {
    public static final long MAX_VALUE = -1;

    private UnsignedLongs() {
    }

    private static long flip(long a) {
        return Long.MIN_VALUE ^ a;
    }

    public static int compare(long a, long b) {
        return com.google.common.primitives.Longs.compare(flip(a), flip(b));
    }

    public static long min(long... array) {
        com.google.common.base.Preconditions.checkArgument(array.length > 0);
        long min = flip(array[0]);
        for (int i = 1; i < array.length; i++) {
            long next = flip(array[i]);
            if (next < min) {
                min = next;
            }
        }
        return flip(min);
    }

    public static long max(long... array) {
        com.google.common.base.Preconditions.checkArgument(array.length > 0);
        long max = flip(array[0]);
        for (int i = 1; i < array.length; i++) {
            long next = flip(array[i]);
            if (next > max) {
                max = next;
            }
        }
        return flip(max);
    }

    public static java.lang.String join(java.lang.String separator, long... array) {
        com.google.common.base.Preconditions.checkNotNull(separator);
        if (array.length == 0) {
            return com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        }
        java.lang.StringBuilder builder = new java.lang.StringBuilder(array.length * 5);
        builder.append(toString(array[0]));
        for (int i = 1; i < array.length; i++) {
            builder.append(separator).append(toString(array[i]));
        }
        return builder.toString();
    }

    public static java.util.Comparator<long[]> lexicographicalComparator() {
        return com.google.common.primitives.UnsignedLongs.LexicographicalComparator.INSTANCE;
    }

    enum LexicographicalComparator implements java.util.Comparator<long[]> {
        INSTANCE;

        @Override // java.util.Comparator
        public int compare(long[] left, long[] right) {
            int minLength = java.lang.Math.min(left.length, right.length);
            for (int i = 0; i < minLength; i++) {
                if (left[i] != right[i]) {
                    return com.google.common.primitives.UnsignedLongs.compare(left[i], right[i]);
                }
            }
            int i2 = left.length;
            return i2 - right.length;
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
            return "UnsignedLongs.lexicographicalComparator()";
        }
    }

    public static void sort(long[] array) {
        com.google.common.base.Preconditions.checkNotNull(array);
        sort(array, 0, array.length);
    }

    public static void sort(long[] array, int fromIndex, int toIndex) {
        com.google.common.base.Preconditions.checkNotNull(array);
        com.google.common.base.Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        for (int i = fromIndex; i < toIndex; i++) {
            array[i] = flip(array[i]);
        }
        java.util.Arrays.sort(array, fromIndex, toIndex);
        for (int i2 = fromIndex; i2 < toIndex; i2++) {
            array[i2] = flip(array[i2]);
        }
    }

    public static void sortDescending(long[] array) {
        com.google.common.base.Preconditions.checkNotNull(array);
        sortDescending(array, 0, array.length);
    }

    public static void sortDescending(long[] array, int fromIndex, int toIndex) {
        com.google.common.base.Preconditions.checkNotNull(array);
        com.google.common.base.Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        for (int i = fromIndex; i < toIndex; i++) {
            array[i] = Long.MAX_VALUE ^ array[i];
        }
        java.util.Arrays.sort(array, fromIndex, toIndex);
        for (int i2 = fromIndex; i2 < toIndex; i2++) {
            array[i2] = array[i2] ^ Long.MAX_VALUE;
        }
    }

    public static long divide(long dividend, long divisor) {
        if (divisor < 0) {
            if (compare(dividend, divisor) < 0) {
                return 0L;
            }
            return 1L;
        }
        if (dividend >= 0) {
            return dividend / divisor;
        }
        long quotient = ((dividend >>> 1) / divisor) << 1;
        long rem = dividend - (quotient * divisor);
        return (compare(rem, divisor) < 0 ? 0 : 1) + quotient;
    }

    public static long remainder(long dividend, long divisor) {
        if (divisor < 0) {
            if (compare(dividend, divisor) < 0) {
                return dividend;
            }
            return dividend - divisor;
        }
        if (dividend >= 0) {
            return dividend % divisor;
        }
        long quotient = ((dividend >>> 1) / divisor) << 1;
        long rem = dividend - (quotient * divisor);
        return rem - (compare(rem, divisor) >= 0 ? divisor : 0L);
    }

    public static long parseUnsignedLong(java.lang.String string) {
        return parseUnsignedLong(string, 10);
    }

    public static long parseUnsignedLong(java.lang.String string, int radix) {
        com.google.common.base.Preconditions.checkNotNull(string);
        if (string.length() == 0) {
            throw new java.lang.NumberFormatException("empty string");
        }
        if (radix < 2 || radix > 36) {
            throw new java.lang.NumberFormatException(new java.lang.StringBuilder(26).append("illegal radix: ").append(radix).toString());
        }
        int maxSafePos = com.google.common.primitives.UnsignedLongs.ParseOverflowDetection.maxSafeDigits[radix] - 1;
        long value = 0;
        for (int pos = 0; pos < string.length(); pos++) {
            int digit = java.lang.Character.digit(string.charAt(pos), radix);
            if (digit == -1) {
                throw new java.lang.NumberFormatException(string);
            }
            if (pos > maxSafePos && com.google.common.primitives.UnsignedLongs.ParseOverflowDetection.overflowInParse(value, digit, radix)) {
                java.lang.String strValueOf = java.lang.String.valueOf(string);
                throw new java.lang.NumberFormatException(strValueOf.length() != 0 ? "Too large for unsigned long: ".concat(strValueOf) : new java.lang.String("Too large for unsigned long: "));
            }
            value = (radix * value) + digit;
        }
        return value;
    }

    public static long decode(java.lang.String stringValue) {
        com.google.common.primitives.ParseRequest request = com.google.common.primitives.ParseRequest.fromString(stringValue);
        try {
            return parseUnsignedLong(request.rawValue, request.radix);
        } catch (java.lang.NumberFormatException e) {
            java.lang.String strValueOf = java.lang.String.valueOf(stringValue);
            java.lang.NumberFormatException decodeException = new java.lang.NumberFormatException(strValueOf.length() != 0 ? "Error parsing value: ".concat(strValueOf) : new java.lang.String("Error parsing value: "));
            decodeException.initCause(e);
            throw decodeException;
        }
    }

    private static final class ParseOverflowDetection {
        static final long[] maxValueDivs = new long[37];
        static final int[] maxValueMods = new int[37];
        static final int[] maxSafeDigits = new int[37];

        private ParseOverflowDetection() {
        }

        static {
            java.math.BigInteger overflow = new java.math.BigInteger("10000000000000000", 16);
            for (int i = 2; i <= 36; i++) {
                maxValueDivs[i] = com.google.common.primitives.UnsignedLongs.divide(-1L, i);
                maxValueMods[i] = (int) com.google.common.primitives.UnsignedLongs.remainder(-1L, i);
                maxSafeDigits[i] = overflow.toString(i).length() - 1;
            }
        }

        static boolean overflowInParse(long current, int digit, int radix) {
            if (current < 0) {
                return true;
            }
            long[] jArr = maxValueDivs;
            if (current < jArr[radix]) {
                return false;
            }
            return current > jArr[radix] || digit > maxValueMods[radix];
        }
    }

    public static java.lang.String toString(long x) {
        return toString(x, 10);
    }

    public static java.lang.String toString(long x, int radix) {
        long quotient;
        com.google.common.base.Preconditions.checkArgument(radix >= 2 && radix <= 36, "radix (%s) must be between Character.MIN_RADIX and Character.MAX_RADIX", radix);
        if (x == 0) {
            return "0";
        }
        if (x > 0) {
            return java.lang.Long.toString(x, radix);
        }
        char[] buf = new char[64];
        int i = buf.length;
        if (((radix - 1) & radix) == 0) {
            int shift = java.lang.Integer.numberOfTrailingZeros(radix);
            int mask = radix - 1;
            do {
                i--;
                buf[i] = java.lang.Character.forDigit(((int) x) & mask, radix);
                x >>>= shift;
            } while (x != 0);
        } else {
            if ((radix & 1) == 0) {
                quotient = (x >>> 1) / (radix >>> 1);
            } else {
                long quotient2 = radix;
                quotient = divide(x, quotient2);
            }
            long rem = x - (radix * quotient);
            i--;
            buf[i] = java.lang.Character.forDigit((int) rem, radix);
            long x2 = quotient;
            while (x2 > 0) {
                i--;
                buf[i] = java.lang.Character.forDigit((int) (x2 % radix), radix);
                x2 /= radix;
            }
        }
        return new java.lang.String(buf, i, buf.length - i);
    }
}
