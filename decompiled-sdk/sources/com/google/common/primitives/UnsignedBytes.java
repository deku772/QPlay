package com.google.common.primitives;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class UnsignedBytes {
    public static final byte MAX_POWER_OF_TWO = Byte.MIN_VALUE;
    public static final byte MAX_VALUE = -1;
    private static final int UNSIGNED_MASK = 255;

    private UnsignedBytes() {
    }

    public static int toInt(byte value) {
        return value & MAX_VALUE;
    }

    public static byte checkedCast(long value) {
        com.google.common.base.Preconditions.checkArgument((value >> 8) == 0, "out of range: %s", value);
        return (byte) value;
    }

    public static byte saturatedCast(long value) {
        if (value > toInt((byte) -1)) {
            return (byte) -1;
        }
        if (value < 0) {
            return (byte) 0;
        }
        return (byte) value;
    }

    public static int compare(byte a, byte b) {
        return toInt(a) - toInt(b);
    }

    public static byte min(byte... array) {
        com.google.common.base.Preconditions.checkArgument(array.length > 0);
        int min = toInt(array[0]);
        for (int i = 1; i < array.length; i++) {
            int next = toInt(array[i]);
            if (next < min) {
                min = next;
            }
        }
        return (byte) min;
    }

    public static byte max(byte... array) {
        com.google.common.base.Preconditions.checkArgument(array.length > 0);
        int max = toInt(array[0]);
        for (int i = 1; i < array.length; i++) {
            int next = toInt(array[i]);
            if (next > max) {
                max = next;
            }
        }
        return (byte) max;
    }

    public static java.lang.String toString(byte x) {
        return toString(x, 10);
    }

    public static java.lang.String toString(byte x, int radix) {
        com.google.common.base.Preconditions.checkArgument(radix >= 2 && radix <= 36, "radix (%s) must be between Character.MIN_RADIX and Character.MAX_RADIX", radix);
        return java.lang.Integer.toString(toInt(x), radix);
    }

    public static byte parseUnsignedByte(java.lang.String string) {
        return parseUnsignedByte(string, 10);
    }

    public static byte parseUnsignedByte(java.lang.String string, int radix) throws java.lang.NumberFormatException {
        int parse = java.lang.Integer.parseInt((java.lang.String) com.google.common.base.Preconditions.checkNotNull(string), radix);
        if ((parse >> 8) == 0) {
            return (byte) parse;
        }
        throw new java.lang.NumberFormatException(new java.lang.StringBuilder(25).append("out of range: ").append(parse).toString());
    }

    public static java.lang.String join(java.lang.String separator, byte... array) {
        com.google.common.base.Preconditions.checkNotNull(separator);
        if (array.length == 0) {
            return com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        }
        java.lang.StringBuilder builder = new java.lang.StringBuilder(array.length * (separator.length() + 3));
        builder.append(toInt(array[0]));
        for (int i = 1; i < array.length; i++) {
            builder.append(separator).append(toString(array[i]));
        }
        return builder.toString();
    }

    public static java.util.Comparator<byte[]> lexicographicalComparator() {
        return com.google.common.primitives.UnsignedBytes.LexicographicalComparatorHolder.BEST_COMPARATOR;
    }

    static java.util.Comparator<byte[]> lexicographicalComparatorJavaImpl() {
        return com.google.common.primitives.UnsignedBytes.LexicographicalComparatorHolder.PureJavaComparator.INSTANCE;
    }

    static class LexicographicalComparatorHolder {
        static final java.lang.String UNSAFE_COMPARATOR_NAME = java.lang.String.valueOf(com.google.common.primitives.UnsignedBytes.LexicographicalComparatorHolder.class.getName()).concat("$UnsafeComparator");
        static final java.util.Comparator<byte[]> BEST_COMPARATOR = getBestComparator();

        LexicographicalComparatorHolder() {
        }

        enum UnsafeComparator implements java.util.Comparator<byte[]> {
            INSTANCE;

            static final boolean BIG_ENDIAN = java.nio.ByteOrder.nativeOrder().equals(java.nio.ByteOrder.BIG_ENDIAN);
            static final int BYTE_ARRAY_BASE_OFFSET;
            static final sun.misc.Unsafe theUnsafe;

            static {
                sun.misc.Unsafe unsafe = getUnsafe();
                theUnsafe = unsafe;
                int iArrayBaseOffset = unsafe.arrayBaseOffset(byte[].class);
                BYTE_ARRAY_BASE_OFFSET = iArrayBaseOffset;
                if (!"64".equals(java.lang.System.getProperty("sun.arch.data.model")) || iArrayBaseOffset % 8 != 0 || unsafe.arrayIndexScale(byte[].class) != 1) {
                    throw new java.lang.Error();
                }
            }

            private static sun.misc.Unsafe getUnsafe() {
                try {
                    return sun.misc.Unsafe.getUnsafe();
                } catch (java.lang.SecurityException e) {
                    try {
                        return (sun.misc.Unsafe) java.security.AccessController.doPrivileged(new java.security.PrivilegedExceptionAction<sun.misc.Unsafe>() { // from class: com.google.common.primitives.UnsignedBytes.LexicographicalComparatorHolder.UnsafeComparator.1
                            @Override // java.security.PrivilegedExceptionAction
                            public sun.misc.Unsafe run() throws java.lang.Exception {
                                for (java.lang.reflect.Field f : sun.misc.Unsafe.class.getDeclaredFields()) {
                                    f.setAccessible(true);
                                    java.lang.Object x = f.get(null);
                                    if (sun.misc.Unsafe.class.isInstance(x)) {
                                        return (sun.misc.Unsafe) sun.misc.Unsafe.class.cast(x);
                                    }
                                }
                                throw new java.lang.NoSuchFieldError("the Unsafe");
                            }
                        });
                    } catch (java.security.PrivilegedActionException e2) {
                        throw new java.lang.RuntimeException("Could not initialize intrinsics", e2.getCause());
                    }
                }
            }

            @Override // java.util.Comparator
            public int compare(byte[] left, byte[] right) {
                int minLength = java.lang.Math.min(left.length, right.length);
                int strideLimit = minLength & (-8);
                int i = 0;
                while (i < strideLimit) {
                    sun.misc.Unsafe unsafe = theUnsafe;
                    int i2 = BYTE_ARRAY_BASE_OFFSET;
                    long lw = unsafe.getLong(left, i2 + i);
                    long rw = unsafe.getLong(right, i2 + i);
                    if (lw == rw) {
                        i += 8;
                    } else {
                        if (BIG_ENDIAN) {
                            return com.google.common.primitives.UnsignedLongs.compare(lw, rw);
                        }
                        int n = java.lang.Long.numberOfTrailingZeros(lw ^ rw) & (-8);
                        return ((int) ((lw >>> n) & 255)) - ((int) ((rw >>> n) & 255));
                    }
                }
                while (i < minLength) {
                    int result = com.google.common.primitives.UnsignedBytes.compare(left[i], right[i]);
                    if (result == 0) {
                        i++;
                    } else {
                        return result;
                    }
                }
                return left.length - right.length;
            }

            @Override // java.lang.Enum
            public java.lang.String toString() {
                return "UnsignedBytes.lexicographicalComparator() (sun.misc.Unsafe version)";
            }
        }

        enum PureJavaComparator implements java.util.Comparator<byte[]> {
            INSTANCE;

            @Override // java.util.Comparator
            public int compare(byte[] left, byte[] right) {
                int minLength = java.lang.Math.min(left.length, right.length);
                for (int i = 0; i < minLength; i++) {
                    int result = com.google.common.primitives.UnsignedBytes.compare(left[i], right[i]);
                    if (result != 0) {
                        return result;
                    }
                }
                int i2 = left.length;
                return i2 - right.length;
            }

            @Override // java.lang.Enum
            public java.lang.String toString() {
                return "UnsignedBytes.lexicographicalComparator() (pure Java version)";
            }
        }

        static java.util.Comparator<byte[]> getBestComparator() {
            try {
                java.lang.Class<?> theClass = java.lang.Class.forName(UNSAFE_COMPARATOR_NAME);
                java.util.Comparator<byte[]> comparator = (java.util.Comparator) theClass.getEnumConstants()[0];
                return comparator;
            } catch (java.lang.Throwable th) {
                return com.google.common.primitives.UnsignedBytes.lexicographicalComparatorJavaImpl();
            }
        }
    }

    private static byte flip(byte b) {
        return (byte) (b ^ MAX_POWER_OF_TWO);
    }

    public static void sort(byte[] array) {
        com.google.common.base.Preconditions.checkNotNull(array);
        sort(array, 0, array.length);
    }

    public static void sort(byte[] array, int fromIndex, int toIndex) {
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

    public static void sortDescending(byte[] array) {
        com.google.common.base.Preconditions.checkNotNull(array);
        sortDescending(array, 0, array.length);
    }

    public static void sortDescending(byte[] array, int fromIndex, int toIndex) {
        com.google.common.base.Preconditions.checkNotNull(array);
        com.google.common.base.Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        for (int i = fromIndex; i < toIndex; i++) {
            array[i] = (byte) (array[i] ^ com.google.common.base.Ascii.DEL);
        }
        java.util.Arrays.sort(array, fromIndex, toIndex);
        for (int i2 = fromIndex; i2 < toIndex; i2++) {
            array[i2] = (byte) (array[i2] ^ com.google.common.base.Ascii.DEL);
        }
    }
}
