package com.google.common.primitives;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class SignedBytes {
    public static final byte MAX_POWER_OF_TWO = 64;

    private SignedBytes() {
    }

    public static byte checkedCast(long value) {
        byte result = (byte) value;
        com.google.common.base.Preconditions.checkArgument(((long) result) == value, "Out of range: %s", value);
        return result;
    }

    public static byte saturatedCast(long value) {
        if (value > 127) {
            return com.google.common.base.Ascii.DEL;
        }
        if (value < -128) {
            return com.google.common.primitives.UnsignedBytes.MAX_POWER_OF_TWO;
        }
        return (byte) value;
    }

    public static int compare(byte a, byte b) {
        return a - b;
    }

    public static byte min(byte... array) {
        com.google.common.base.Preconditions.checkArgument(array.length > 0);
        byte min = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }
        }
        return min;
    }

    public static byte max(byte... array) {
        com.google.common.base.Preconditions.checkArgument(array.length > 0);
        byte max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        return max;
    }

    public static java.lang.String join(java.lang.String separator, byte... array) {
        com.google.common.base.Preconditions.checkNotNull(separator);
        if (array.length == 0) {
            return com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        }
        java.lang.StringBuilder builder = new java.lang.StringBuilder(array.length * 5);
        builder.append((int) array[0]);
        for (int i = 1; i < array.length; i++) {
            builder.append(separator).append((int) array[i]);
        }
        return builder.toString();
    }

    public static java.util.Comparator<byte[]> lexicographicalComparator() {
        return com.google.common.primitives.SignedBytes.LexicographicalComparator.INSTANCE;
    }

    private enum LexicographicalComparator implements java.util.Comparator<byte[]> {
        INSTANCE;

        @Override // java.util.Comparator
        public int compare(byte[] left, byte[] right) {
            int minLength = java.lang.Math.min(left.length, right.length);
            for (int i = 0; i < minLength; i++) {
                int result = com.google.common.primitives.SignedBytes.compare(left[i], right[i]);
                if (result != 0) {
                    return result;
                }
            }
            int i2 = left.length;
            return i2 - right.length;
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
            return "SignedBytes.lexicographicalComparator()";
        }
    }

    public static void sortDescending(byte[] array) {
        com.google.common.base.Preconditions.checkNotNull(array);
        sortDescending(array, 0, array.length);
    }

    public static void sortDescending(byte[] array, int fromIndex, int toIndex) {
        com.google.common.base.Preconditions.checkNotNull(array);
        com.google.common.base.Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        java.util.Arrays.sort(array, fromIndex, toIndex);
        com.google.common.primitives.Bytes.reverse(array, fromIndex, toIndex);
    }
}
