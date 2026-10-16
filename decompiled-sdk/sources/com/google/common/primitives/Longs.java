package com.google.common.primitives;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Longs {
    public static final int BYTES = 8;
    public static final long MAX_POWER_OF_TWO = 4611686018427387904L;

    private Longs() {
    }

    public static int hashCode(long value) {
        return (int) ((value >>> 32) ^ value);
    }

    public static int compare(long a, long b) {
        if (a < b) {
            return -1;
        }
        return a > b ? 1 : 0;
    }

    public static boolean contains(long[] array, long target) {
        for (long value : array) {
            if (value == target) {
                return true;
            }
        }
        return false;
    }

    public static int indexOf(long[] array, long target) {
        return indexOf(array, target, 0, array.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int indexOf(long[] array, long target, int start, int end) {
        for (int i = start; i < end; i++) {
            if (array[i] == target) {
                return i;
            }
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
    
        r0 = r0 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int indexOf(long[] r6, long[] r7) {
        /*
            java.lang.String r0 = "array"
            com.google.common.base.Preconditions.checkNotNull(r6, r0)
            java.lang.String r0 = "target"
            com.google.common.base.Preconditions.checkNotNull(r7, r0)
            int r0 = r7.length
            if (r0 != 0) goto Lf
            r0 = 0
            return r0
        Lf:
            r0 = 0
        L10:
            int r1 = r6.length
            int r2 = r7.length
            int r1 = r1 - r2
            int r1 = r1 + 1
            if (r0 >= r1) goto L2d
            r1 = 0
        L18:
            int r2 = r7.length
            if (r1 >= r2) goto L2c
            int r2 = r0 + r1
            r2 = r6[r2]
            r4 = r7[r1]
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L29
        L26:
            int r0 = r0 + 1
            goto L10
        L29:
            int r1 = r1 + 1
            goto L18
        L2c:
            return r0
        L2d:
            r0 = -1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.primitives.Longs.indexOf(long[], long[]):int");
    }

    public static int lastIndexOf(long[] array, long target) {
        return lastIndexOf(array, target, 0, array.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int lastIndexOf(long[] array, long target, int start, int end) {
        for (int i = end - 1; i >= start; i--) {
            if (array[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static long min(long... array) {
        com.google.common.base.Preconditions.checkArgument(array.length > 0);
        long min = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }
        }
        return min;
    }

    public static long max(long... array) {
        com.google.common.base.Preconditions.checkArgument(array.length > 0);
        long max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        return max;
    }

    public static long constrainToRange(long value, long min, long max) {
        com.google.common.base.Preconditions.checkArgument(min <= max, "min (%s) must be less than or equal to max (%s)", min, max);
        return java.lang.Math.min(java.lang.Math.max(value, min), max);
    }

    public static long[] concat(long[]... arrays) {
        int length = 0;
        for (long[] jArr : arrays) {
            length += jArr.length;
        }
        long[] result = new long[length];
        int pos = 0;
        for (long[] array : arrays) {
            java.lang.System.arraycopy(array, 0, result, pos, array.length);
            pos += array.length;
        }
        return result;
    }

    public static byte[] toByteArray(long value) {
        byte[] result = new byte[8];
        for (int i = 7; i >= 0; i--) {
            result[i] = (byte) (255 & value);
            value >>= 8;
        }
        return result;
    }

    public static long fromByteArray(byte[] bytes) {
        com.google.common.base.Preconditions.checkArgument(bytes.length >= 8, "array too small: %s < %s", bytes.length, 8);
        return fromBytes(bytes[0], bytes[1], bytes[2], bytes[3], bytes[4], bytes[5], bytes[6], bytes[7]);
    }

    public static long fromBytes(byte b1, byte b2, byte b3, byte b4, byte b5, byte b6, byte b7, byte b8) {
        return ((b1 & 255) << 56) | ((b2 & 255) << 48) | ((b3 & 255) << 40) | ((b4 & 255) << 32) | ((b5 & 255) << 24) | ((b6 & 255) << 16) | ((b7 & 255) << 8) | (255 & b8);
    }

    static final class AsciiDigits {
        private static final byte[] asciiDigits;

        private AsciiDigits() {
        }

        static {
            byte[] result = new byte[com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT];
            java.util.Arrays.fill(result, (byte) -1);
            for (int i = 0; i < 10; i++) {
                result[i + 48] = (byte) i;
            }
            for (int i2 = 0; i2 < 26; i2++) {
                result[i2 + 65] = (byte) (i2 + 10);
                result[i2 + 97] = (byte) (i2 + 10);
            }
            asciiDigits = result;
        }

        static int digit(char c) {
            if (c < 128) {
                return asciiDigits[c];
            }
            return -1;
        }
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public static java.lang.Long tryParse(java.lang.String string) {
        return tryParse(string, 10);
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public static java.lang.Long tryParse(java.lang.String string, int radix) {
        if (((java.lang.String) com.google.common.base.Preconditions.checkNotNull(string)).isEmpty()) {
            return null;
        }
        if (radix < 2 || radix > 36) {
            throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(65).append("radix must be between MIN_RADIX and MAX_RADIX but was ").append(radix).toString());
        }
        boolean negative = string.charAt(0) == '-';
        int index = negative ? 1 : 0;
        if (index == string.length()) {
            return null;
        }
        int index2 = index + 1;
        int digit = com.google.common.primitives.Longs.AsciiDigits.digit(string.charAt(index));
        if (digit < 0 || digit >= radix) {
            return null;
        }
        long accum = -digit;
        long cap = Long.MIN_VALUE / radix;
        while (index2 < string.length()) {
            int index3 = index2 + 1;
            int digit2 = com.google.common.primitives.Longs.AsciiDigits.digit(string.charAt(index2));
            if (digit2 < 0 || digit2 >= radix || accum < cap) {
                return null;
            }
            long accum2 = accum * radix;
            if (accum2 < digit2 - Long.MIN_VALUE) {
                return null;
            }
            accum = accum2 - digit2;
            index2 = index3;
        }
        if (negative) {
            return java.lang.Long.valueOf(accum);
        }
        if (accum == Long.MIN_VALUE) {
            return null;
        }
        return java.lang.Long.valueOf(-accum);
    }

    private static final class LongConverter extends com.google.common.base.Converter<java.lang.String, java.lang.Long> implements java.io.Serializable {
        static final com.google.common.primitives.Longs.LongConverter INSTANCE = new com.google.common.primitives.Longs.LongConverter();
        private static final long serialVersionUID = 1;

        private LongConverter() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.Converter
        public java.lang.Long doForward(java.lang.String value) {
            return java.lang.Long.decode(value);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.Converter
        public java.lang.String doBackward(java.lang.Long value) {
            return value.toString();
        }

        public java.lang.String toString() {
            return "Longs.stringConverter()";
        }

        private java.lang.Object readResolve() {
            return INSTANCE;
        }
    }

    public static com.google.common.base.Converter<java.lang.String, java.lang.Long> stringConverter() {
        return com.google.common.primitives.Longs.LongConverter.INSTANCE;
    }

    public static long[] ensureCapacity(long[] array, int minLength, int padding) {
        com.google.common.base.Preconditions.checkArgument(minLength >= 0, "Invalid minLength: %s", minLength);
        com.google.common.base.Preconditions.checkArgument(padding >= 0, "Invalid padding: %s", padding);
        return array.length < minLength ? java.util.Arrays.copyOf(array, minLength + padding) : array;
    }

    public static java.lang.String join(java.lang.String separator, long... array) {
        com.google.common.base.Preconditions.checkNotNull(separator);
        if (array.length == 0) {
            return com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        }
        java.lang.StringBuilder builder = new java.lang.StringBuilder(array.length * 10);
        builder.append(array[0]);
        for (int i = 1; i < array.length; i++) {
            builder.append(separator).append(array[i]);
        }
        return builder.toString();
    }

    public static java.util.Comparator<long[]> lexicographicalComparator() {
        return com.google.common.primitives.Longs.LexicographicalComparator.INSTANCE;
    }

    private enum LexicographicalComparator implements java.util.Comparator<long[]> {
        INSTANCE;

        @Override // java.util.Comparator
        public int compare(long[] left, long[] right) {
            int minLength = java.lang.Math.min(left.length, right.length);
            for (int i = 0; i < minLength; i++) {
                int result = com.google.common.primitives.Longs.compare(left[i], right[i]);
                if (result != 0) {
                    return result;
                }
            }
            int i2 = left.length;
            return i2 - right.length;
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
            return "Longs.lexicographicalComparator()";
        }
    }

    public static void sortDescending(long[] array) {
        com.google.common.base.Preconditions.checkNotNull(array);
        sortDescending(array, 0, array.length);
    }

    public static void sortDescending(long[] array, int fromIndex, int toIndex) {
        com.google.common.base.Preconditions.checkNotNull(array);
        com.google.common.base.Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        java.util.Arrays.sort(array, fromIndex, toIndex);
        reverse(array, fromIndex, toIndex);
    }

    public static void reverse(long[] array) {
        com.google.common.base.Preconditions.checkNotNull(array);
        reverse(array, 0, array.length);
    }

    public static void reverse(long[] array, int fromIndex, int toIndex) {
        com.google.common.base.Preconditions.checkNotNull(array);
        com.google.common.base.Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        int i = fromIndex;
        for (int j = toIndex - 1; i < j; j--) {
            long tmp = array[i];
            array[i] = array[j];
            array[j] = tmp;
            i++;
        }
    }

    public static long[] toArray(java.util.Collection<? extends java.lang.Number> collection) {
        if (collection instanceof com.google.common.primitives.Longs.LongArrayAsList) {
            return ((com.google.common.primitives.Longs.LongArrayAsList) collection).toLongArray();
        }
        java.lang.Object[] boxedArray = collection.toArray();
        int len = boxedArray.length;
        long[] array = new long[len];
        for (int i = 0; i < len; i++) {
            array[i] = ((java.lang.Number) com.google.common.base.Preconditions.checkNotNull(boxedArray[i])).longValue();
        }
        return array;
    }

    public static java.util.List<java.lang.Long> asList(long... backingArray) {
        if (backingArray.length == 0) {
            return java.util.Collections.emptyList();
        }
        return new com.google.common.primitives.Longs.LongArrayAsList(backingArray);
    }

    private static class LongArrayAsList extends java.util.AbstractList<java.lang.Long> implements java.util.RandomAccess, java.io.Serializable {
        private static final long serialVersionUID = 0;
        final long[] array;
        final int end;
        final int start;

        LongArrayAsList(long[] array) {
            this(array, 0, array.length);
        }

        LongArrayAsList(long[] array, int start, int end) {
            this.array = array;
            this.start = start;
            this.end = end;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.end - this.start;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public java.lang.Long get(int index) {
            com.google.common.base.Preconditions.checkElementIndex(index, size());
            return java.lang.Long.valueOf(this.array[this.start + index]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(java.lang.Object target) {
            return (target instanceof java.lang.Long) && com.google.common.primitives.Longs.indexOf(this.array, ((java.lang.Long) target).longValue(), this.start, this.end) != -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(java.lang.Object target) {
            int i;
            if ((target instanceof java.lang.Long) && (i = com.google.common.primitives.Longs.indexOf(this.array, ((java.lang.Long) target).longValue(), this.start, this.end)) >= 0) {
                return i - this.start;
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(java.lang.Object target) {
            int i;
            if ((target instanceof java.lang.Long) && (i = com.google.common.primitives.Longs.lastIndexOf(this.array, ((java.lang.Long) target).longValue(), this.start, this.end)) >= 0) {
                return i - this.start;
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public java.lang.Long set(int index, java.lang.Long element) {
            com.google.common.base.Preconditions.checkElementIndex(index, size());
            long[] jArr = this.array;
            int i = this.start;
            long oldValue = jArr[i + index];
            jArr[i + index] = ((java.lang.Long) com.google.common.base.Preconditions.checkNotNull(element)).longValue();
            return java.lang.Long.valueOf(oldValue);
        }

        @Override // java.util.AbstractList, java.util.List
        public java.util.List<java.lang.Long> subList(int fromIndex, int toIndex) {
            int size = size();
            com.google.common.base.Preconditions.checkPositionIndexes(fromIndex, toIndex, size);
            if (fromIndex == toIndex) {
                return java.util.Collections.emptyList();
            }
            long[] jArr = this.array;
            int i = this.start;
            return new com.google.common.primitives.Longs.LongArrayAsList(jArr, i + fromIndex, i + toIndex);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
            if (object == this) {
                return true;
            }
            if (object instanceof com.google.common.primitives.Longs.LongArrayAsList) {
                com.google.common.primitives.Longs.LongArrayAsList that = (com.google.common.primitives.Longs.LongArrayAsList) object;
                int size = size();
                if (that.size() != size) {
                    return false;
                }
                for (int i = 0; i < size; i++) {
                    if (this.array[this.start + i] != that.array[that.start + i]) {
                        return false;
                    }
                }
                return true;
            }
            return super.equals(object);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int result = 1;
            for (int i = this.start; i < this.end; i++) {
                result = (result * 31) + com.google.common.primitives.Longs.hashCode(this.array[i]);
            }
            return result;
        }

        @Override // java.util.AbstractCollection
        public java.lang.String toString() {
            java.lang.StringBuilder builder = new java.lang.StringBuilder(size() * 10);
            builder.append('[').append(this.array[this.start]);
            int i = this.start;
            while (true) {
                i++;
                if (i < this.end) {
                    builder.append(", ").append(this.array[i]);
                } else {
                    return builder.append(']').toString();
                }
            }
        }

        long[] toLongArray() {
            return java.util.Arrays.copyOfRange(this.array, this.start, this.end);
        }
    }
}
