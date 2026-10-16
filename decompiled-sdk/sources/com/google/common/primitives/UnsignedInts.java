package com.google.common.primitives;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class UnsignedInts {
    static final long INT_MASK = 4294967295L;

    private UnsignedInts() {
    }

    static int flip(int value) {
        return Integer.MIN_VALUE ^ value;
    }

    public static int compare(int a, int b) {
        return com.google.common.primitives.Ints.compare(flip(a), flip(b));
    }

    public static long toLong(int value) {
        return value & INT_MASK;
    }

    public static int checkedCast(long value) {
        com.google.common.base.Preconditions.checkArgument((value >> 32) == 0, "out of range: %s", value);
        return (int) value;
    }

    public static int saturatedCast(long value) {
        if (value <= 0) {
            return 0;
        }
        if (value >= 4294967296L) {
            return -1;
        }
        return (int) value;
    }

    public static int min(int... array) {
        com.google.common.base.Preconditions.checkArgument(array.length > 0);
        int min = flip(array[0]);
        for (int i = 1; i < array.length; i++) {
            int next = flip(array[i]);
            if (next < min) {
                min = next;
            }
        }
        int i2 = flip(min);
        return i2;
    }

    public static int max(int... array) {
        com.google.common.base.Preconditions.checkArgument(array.length > 0);
        int max = flip(array[0]);
        for (int i = 1; i < array.length; i++) {
            int next = flip(array[i]);
            if (next > max) {
                max = next;
            }
        }
        int i2 = flip(max);
        return i2;
    }

    public static java.lang.String join(java.lang.String separator, int... array) {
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

    public static java.util.Comparator<int[]> lexicographicalComparator() {
        return com.google.common.primitives.UnsignedInts.LexicographicalComparator.INSTANCE;
    }

    enum LexicographicalComparator implements java.util.Comparator<int[]> {
        INSTANCE;

        @Override // java.util.Comparator
        public int compare(int[] left, int[] right) {
            int minLength = java.lang.Math.min(left.length, right.length);
            for (int i = 0; i < minLength; i++) {
                if (left[i] != right[i]) {
                    return com.google.common.primitives.UnsignedInts.compare(left[i], right[i]);
                }
            }
            int i2 = left.length;
            return i2 - right.length;
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
            return "UnsignedInts.lexicographicalComparator()";
        }
    }

    public static void sort(int[] array) {
        com.google.common.base.Preconditions.checkNotNull(array);
        sort(array, 0, array.length);
    }

    public static void sort(int[] array, int fromIndex, int toIndex) {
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

    public static void sortDescending(int[] array) {
        com.google.common.base.Preconditions.checkNotNull(array);
        sortDescending(array, 0, array.length);
    }

    public static void sortDescending(int[] array, int fromIndex, int toIndex) {
        com.google.common.base.Preconditions.checkNotNull(array);
        com.google.common.base.Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        for (int i = fromIndex; i < toIndex; i++) {
            array[i] = Integer.MAX_VALUE ^ array[i];
        }
        java.util.Arrays.sort(array, fromIndex, toIndex);
        for (int i2 = fromIndex; i2 < toIndex; i2++) {
            array[i2] = array[i2] ^ Integer.MAX_VALUE;
        }
    }

    public static int divide(int dividend, int divisor) {
        return (int) (toLong(dividend) / toLong(divisor));
    }

    public static int remainder(int dividend, int divisor) {
        return (int) (toLong(dividend) % toLong(divisor));
    }

    public static int decode(java.lang.String stringValue) {
        com.google.common.primitives.ParseRequest request = com.google.common.primitives.ParseRequest.fromString(stringValue);
        try {
            return parseUnsignedInt(request.rawValue, request.radix);
        } catch (java.lang.NumberFormatException e) {
            java.lang.String strValueOf = java.lang.String.valueOf(stringValue);
            java.lang.NumberFormatException decodeException = new java.lang.NumberFormatException(strValueOf.length() != 0 ? "Error parsing value: ".concat(strValueOf) : new java.lang.String("Error parsing value: "));
            decodeException.initCause(e);
            throw decodeException;
        }
    }

    public static int parseUnsignedInt(java.lang.String s) {
        return parseUnsignedInt(s, 10);
    }

    public static int parseUnsignedInt(java.lang.String string, int radix) throws java.lang.NumberFormatException {
        com.google.common.base.Preconditions.checkNotNull(string);
        long result = java.lang.Long.parseLong(string, radix);
        if ((INT_MASK & result) != result) {
            throw new java.lang.NumberFormatException(new java.lang.StringBuilder(java.lang.String.valueOf(string).length() + 69).append("Input ").append(string).append(" in base ").append(radix).append(" is not in the range of an unsigned integer").toString());
        }
        return (int) result;
    }

    public static java.lang.String toString(int x) {
        return toString(x, 10);
    }

    public static java.lang.String toString(int x, int radix) {
        long asLong = x & INT_MASK;
        return java.lang.Long.toString(asLong, radix);
    }
}
