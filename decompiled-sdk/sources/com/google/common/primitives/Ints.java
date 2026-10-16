package com.google.common.primitives;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Ints extends com.google.common.primitives.IntsMethodsForWeb {
    public static final int BYTES = 4;
    public static final int MAX_POWER_OF_TWO = 1073741824;

    private Ints() {
    }

    public static int hashCode(int value) {
        return value;
    }

    public static int checkedCast(long value) {
        int result = (int) value;
        com.google.common.base.Preconditions.checkArgument(((long) result) == value, "Out of range: %s", value);
        return result;
    }

    public static int saturatedCast(long value) {
        if (value > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (value < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) value;
    }

    public static int compare(int a, int b) {
        if (a < b) {
            return -1;
        }
        return a > b ? 1 : 0;
    }

    public static boolean contains(int[] array, int target) {
        for (int value : array) {
            if (value == target) {
                return true;
            }
        }
        return false;
    }

    public static int indexOf(int[] array, int target) {
        return indexOf(array, target, 0, array.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int indexOf(int[] array, int target, int start, int end) {
        for (int i = start; i < end; i++) {
            if (array[i] == target) {
                return i;
            }
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0024, code lost:
    
        r0 = r0 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int indexOf(int[] r4, int[] r5) {
        /*
            java.lang.String r0 = "array"
            com.google.common.base.Preconditions.checkNotNull(r4, r0)
            java.lang.String r0 = "target"
            com.google.common.base.Preconditions.checkNotNull(r5, r0)
            int r0 = r5.length
            if (r0 != 0) goto Lf
            r0 = 0
            return r0
        Lf:
            r0 = 0
        L10:
            int r1 = r4.length
            int r2 = r5.length
            int r1 = r1 - r2
            int r1 = r1 + 1
            if (r0 >= r1) goto L2b
            r1 = 0
        L18:
            int r2 = r5.length
            if (r1 >= r2) goto L2a
            int r2 = r0 + r1
            r2 = r4[r2]
            r3 = r5[r1]
            if (r2 == r3) goto L27
        L24:
            int r0 = r0 + 1
            goto L10
        L27:
            int r1 = r1 + 1
            goto L18
        L2a:
            return r0
        L2b:
            r0 = -1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.primitives.Ints.indexOf(int[], int[]):int");
    }

    public static int lastIndexOf(int[] array, int target) {
        return lastIndexOf(array, target, 0, array.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int lastIndexOf(int[] array, int target, int start, int end) {
        for (int i = end - 1; i >= start; i--) {
            if (array[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static int min(int... array) {
        com.google.common.base.Preconditions.checkArgument(array.length > 0);
        int min = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }
        }
        return min;
    }

    public static int max(int... array) {
        com.google.common.base.Preconditions.checkArgument(array.length > 0);
        int max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        return max;
    }

    public static int constrainToRange(int value, int min, int max) {
        com.google.common.base.Preconditions.checkArgument(min <= max, "min (%s) must be less than or equal to max (%s)", min, max);
        return java.lang.Math.min(java.lang.Math.max(value, min), max);
    }

    public static int[] concat(int[]... arrays) {
        int length = 0;
        for (int[] iArr : arrays) {
            length += iArr.length;
        }
        int[] result = new int[length];
        int pos = 0;
        for (int[] array : arrays) {
            java.lang.System.arraycopy(array, 0, result, pos, array.length);
            pos += array.length;
        }
        return result;
    }

    public static byte[] toByteArray(int value) {
        return new byte[]{(byte) (value >> 24), (byte) (value >> 16), (byte) (value >> 8), (byte) value};
    }

    public static int fromByteArray(byte[] bytes) {
        com.google.common.base.Preconditions.checkArgument(bytes.length >= 4, "array too small: %s < %s", bytes.length, 4);
        return fromBytes(bytes[0], bytes[1], bytes[2], bytes[3]);
    }

    public static int fromBytes(byte b1, byte b2, byte b3, byte b4) {
        return (b1 << com.google.common.base.Ascii.CAN) | ((b2 & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 16) | ((b3 & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 8) | (b4 & com.google.common.primitives.UnsignedBytes.MAX_VALUE);
    }

    private static final class IntConverter extends com.google.common.base.Converter<java.lang.String, java.lang.Integer> implements java.io.Serializable {
        static final com.google.common.primitives.Ints.IntConverter INSTANCE = new com.google.common.primitives.Ints.IntConverter();
        private static final long serialVersionUID = 1;

        private IntConverter() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.Converter
        public java.lang.Integer doForward(java.lang.String value) {
            return java.lang.Integer.decode(value);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.Converter
        public java.lang.String doBackward(java.lang.Integer value) {
            return value.toString();
        }

        public java.lang.String toString() {
            return "Ints.stringConverter()";
        }

        private java.lang.Object readResolve() {
            return INSTANCE;
        }
    }

    public static com.google.common.base.Converter<java.lang.String, java.lang.Integer> stringConverter() {
        return com.google.common.primitives.Ints.IntConverter.INSTANCE;
    }

    public static int[] ensureCapacity(int[] array, int minLength, int padding) {
        com.google.common.base.Preconditions.checkArgument(minLength >= 0, "Invalid minLength: %s", minLength);
        com.google.common.base.Preconditions.checkArgument(padding >= 0, "Invalid padding: %s", padding);
        return array.length < minLength ? java.util.Arrays.copyOf(array, minLength + padding) : array;
    }

    public static java.lang.String join(java.lang.String separator, int... array) {
        com.google.common.base.Preconditions.checkNotNull(separator);
        if (array.length == 0) {
            return com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        }
        java.lang.StringBuilder builder = new java.lang.StringBuilder(array.length * 5);
        builder.append(array[0]);
        for (int i = 1; i < array.length; i++) {
            builder.append(separator).append(array[i]);
        }
        return builder.toString();
    }

    public static java.util.Comparator<int[]> lexicographicalComparator() {
        return com.google.common.primitives.Ints.LexicographicalComparator.INSTANCE;
    }

    private enum LexicographicalComparator implements java.util.Comparator<int[]> {
        INSTANCE;

        @Override // java.util.Comparator
        public int compare(int[] left, int[] right) {
            int minLength = java.lang.Math.min(left.length, right.length);
            for (int i = 0; i < minLength; i++) {
                int result = com.google.common.primitives.Ints.compare(left[i], right[i]);
                if (result != 0) {
                    return result;
                }
            }
            int i2 = left.length;
            return i2 - right.length;
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
            return "Ints.lexicographicalComparator()";
        }
    }

    public static void sortDescending(int[] array) {
        com.google.common.base.Preconditions.checkNotNull(array);
        sortDescending(array, 0, array.length);
    }

    public static void sortDescending(int[] array, int fromIndex, int toIndex) {
        com.google.common.base.Preconditions.checkNotNull(array);
        com.google.common.base.Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        java.util.Arrays.sort(array, fromIndex, toIndex);
        reverse(array, fromIndex, toIndex);
    }

    public static void reverse(int[] array) {
        com.google.common.base.Preconditions.checkNotNull(array);
        reverse(array, 0, array.length);
    }

    public static void reverse(int[] array, int fromIndex, int toIndex) {
        com.google.common.base.Preconditions.checkNotNull(array);
        com.google.common.base.Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        int i = fromIndex;
        for (int j = toIndex - 1; i < j; j--) {
            int tmp = array[i];
            array[i] = array[j];
            array[j] = tmp;
            i++;
        }
    }

    public static int[] toArray(java.util.Collection<? extends java.lang.Number> collection) {
        if (collection instanceof com.google.common.primitives.Ints.IntArrayAsList) {
            return ((com.google.common.primitives.Ints.IntArrayAsList) collection).toIntArray();
        }
        java.lang.Object[] boxedArray = collection.toArray();
        int len = boxedArray.length;
        int[] array = new int[len];
        for (int i = 0; i < len; i++) {
            array[i] = ((java.lang.Number) com.google.common.base.Preconditions.checkNotNull(boxedArray[i])).intValue();
        }
        return array;
    }

    public static java.util.List<java.lang.Integer> asList(int... backingArray) {
        if (backingArray.length == 0) {
            return java.util.Collections.emptyList();
        }
        return new com.google.common.primitives.Ints.IntArrayAsList(backingArray);
    }

    private static class IntArrayAsList extends java.util.AbstractList<java.lang.Integer> implements java.util.RandomAccess, java.io.Serializable {
        private static final long serialVersionUID = 0;
        final int[] array;
        final int end;
        final int start;

        IntArrayAsList(int[] array) {
            this(array, 0, array.length);
        }

        IntArrayAsList(int[] array, int start, int end) {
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
        public java.lang.Integer get(int index) {
            com.google.common.base.Preconditions.checkElementIndex(index, size());
            return java.lang.Integer.valueOf(this.array[this.start + index]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(java.lang.Object target) {
            return (target instanceof java.lang.Integer) && com.google.common.primitives.Ints.indexOf(this.array, ((java.lang.Integer) target).intValue(), this.start, this.end) != -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(java.lang.Object target) {
            int i;
            if ((target instanceof java.lang.Integer) && (i = com.google.common.primitives.Ints.indexOf(this.array, ((java.lang.Integer) target).intValue(), this.start, this.end)) >= 0) {
                return i - this.start;
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(java.lang.Object target) {
            int i;
            if ((target instanceof java.lang.Integer) && (i = com.google.common.primitives.Ints.lastIndexOf(this.array, ((java.lang.Integer) target).intValue(), this.start, this.end)) >= 0) {
                return i - this.start;
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public java.lang.Integer set(int index, java.lang.Integer element) {
            com.google.common.base.Preconditions.checkElementIndex(index, size());
            int[] iArr = this.array;
            int i = this.start;
            int oldValue = iArr[i + index];
            iArr[i + index] = ((java.lang.Integer) com.google.common.base.Preconditions.checkNotNull(element)).intValue();
            return java.lang.Integer.valueOf(oldValue);
        }

        @Override // java.util.AbstractList, java.util.List
        public java.util.List<java.lang.Integer> subList(int fromIndex, int toIndex) {
            int size = size();
            com.google.common.base.Preconditions.checkPositionIndexes(fromIndex, toIndex, size);
            if (fromIndex == toIndex) {
                return java.util.Collections.emptyList();
            }
            int[] iArr = this.array;
            int i = this.start;
            return new com.google.common.primitives.Ints.IntArrayAsList(iArr, i + fromIndex, i + toIndex);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
            if (object == this) {
                return true;
            }
            if (object instanceof com.google.common.primitives.Ints.IntArrayAsList) {
                com.google.common.primitives.Ints.IntArrayAsList that = (com.google.common.primitives.Ints.IntArrayAsList) object;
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
                result = (result * 31) + com.google.common.primitives.Ints.hashCode(this.array[i]);
            }
            return result;
        }

        @Override // java.util.AbstractCollection
        public java.lang.String toString() {
            java.lang.StringBuilder builder = new java.lang.StringBuilder(size() * 5);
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

        int[] toIntArray() {
            return java.util.Arrays.copyOfRange(this.array, this.start, this.end);
        }
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public static java.lang.Integer tryParse(java.lang.String string) {
        return tryParse(string, 10);
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public static java.lang.Integer tryParse(java.lang.String string, int radix) {
        java.lang.Long result = com.google.common.primitives.Longs.tryParse(string, radix);
        if (result == null || result.longValue() != result.intValue()) {
            return null;
        }
        return java.lang.Integer.valueOf(result.intValue());
    }
}
