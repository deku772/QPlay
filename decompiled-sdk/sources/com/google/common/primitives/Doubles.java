package com.google.common.primitives;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Doubles extends com.google.common.primitives.DoublesMethodsForWeb {
    public static final int BYTES = 8;
    static final java.util.regex.Pattern FLOATING_POINT_PATTERN = fpPattern();

    private Doubles() {
    }

    public static int hashCode(double value) {
        return java.lang.Double.valueOf(value).hashCode();
    }

    public static int compare(double a, double b) {
        return java.lang.Double.compare(a, b);
    }

    public static boolean isFinite(double value) {
        return Double.NEGATIVE_INFINITY < value && value < Double.POSITIVE_INFINITY;
    }

    public static boolean contains(double[] array, double target) {
        for (double value : array) {
            if (value == target) {
                return true;
            }
        }
        return false;
    }

    public static int indexOf(double[] array, double target) {
        return indexOf(array, target, 0, array.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int indexOf(double[] array, double target, int start, int end) {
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
    public static int indexOf(double[] r6, double[] r7) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.primitives.Doubles.indexOf(double[], double[]):int");
    }

    public static int lastIndexOf(double[] array, double target) {
        return lastIndexOf(array, target, 0, array.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int lastIndexOf(double[] array, double target, int start, int end) {
        for (int i = end - 1; i >= start; i--) {
            if (array[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static double min(double... array) {
        com.google.common.base.Preconditions.checkArgument(array.length > 0);
        double min = array[0];
        for (int i = 1; i < array.length; i++) {
            min = java.lang.Math.min(min, array[i]);
        }
        return min;
    }

    public static double max(double... array) {
        com.google.common.base.Preconditions.checkArgument(array.length > 0);
        double max = array[0];
        for (int i = 1; i < array.length; i++) {
            max = java.lang.Math.max(max, array[i]);
        }
        return max;
    }

    public static double constrainToRange(double value, double min, double max) {
        if (min <= max) {
            return java.lang.Math.min(java.lang.Math.max(value, min), max);
        }
        throw new java.lang.IllegalArgumentException(com.google.common.base.Strings.lenientFormat("min (%s) must be less than or equal to max (%s)", java.lang.Double.valueOf(min), java.lang.Double.valueOf(max)));
    }

    public static double[] concat(double[]... arrays) {
        int length = 0;
        for (double[] dArr : arrays) {
            length += dArr.length;
        }
        double[] result = new double[length];
        int pos = 0;
        for (double[] array : arrays) {
            java.lang.System.arraycopy(array, 0, result, pos, array.length);
            pos += array.length;
        }
        return result;
    }

    private static final class DoubleConverter extends com.google.common.base.Converter<java.lang.String, java.lang.Double> implements java.io.Serializable {
        static final com.google.common.primitives.Doubles.DoubleConverter INSTANCE = new com.google.common.primitives.Doubles.DoubleConverter();
        private static final long serialVersionUID = 1;

        private DoubleConverter() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.Converter
        public java.lang.Double doForward(java.lang.String value) {
            return java.lang.Double.valueOf(value);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.Converter
        public java.lang.String doBackward(java.lang.Double value) {
            return value.toString();
        }

        public java.lang.String toString() {
            return "Doubles.stringConverter()";
        }

        private java.lang.Object readResolve() {
            return INSTANCE;
        }
    }

    public static com.google.common.base.Converter<java.lang.String, java.lang.Double> stringConverter() {
        return com.google.common.primitives.Doubles.DoubleConverter.INSTANCE;
    }

    public static double[] ensureCapacity(double[] array, int minLength, int padding) {
        com.google.common.base.Preconditions.checkArgument(minLength >= 0, "Invalid minLength: %s", minLength);
        com.google.common.base.Preconditions.checkArgument(padding >= 0, "Invalid padding: %s", padding);
        return array.length < minLength ? java.util.Arrays.copyOf(array, minLength + padding) : array;
    }

    public static java.lang.String join(java.lang.String separator, double... array) {
        com.google.common.base.Preconditions.checkNotNull(separator);
        if (array.length == 0) {
            return com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        }
        java.lang.StringBuilder builder = new java.lang.StringBuilder(array.length * 12);
        builder.append(array[0]);
        for (int i = 1; i < array.length; i++) {
            builder.append(separator).append(array[i]);
        }
        return builder.toString();
    }

    public static java.util.Comparator<double[]> lexicographicalComparator() {
        return com.google.common.primitives.Doubles.LexicographicalComparator.INSTANCE;
    }

    private enum LexicographicalComparator implements java.util.Comparator<double[]> {
        INSTANCE;

        @Override // java.util.Comparator
        public int compare(double[] left, double[] right) {
            int minLength = java.lang.Math.min(left.length, right.length);
            for (int i = 0; i < minLength; i++) {
                int result = java.lang.Double.compare(left[i], right[i]);
                if (result != 0) {
                    return result;
                }
            }
            int i2 = left.length;
            return i2 - right.length;
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
            return "Doubles.lexicographicalComparator()";
        }
    }

    public static void sortDescending(double[] array) {
        com.google.common.base.Preconditions.checkNotNull(array);
        sortDescending(array, 0, array.length);
    }

    public static void sortDescending(double[] array, int fromIndex, int toIndex) {
        com.google.common.base.Preconditions.checkNotNull(array);
        com.google.common.base.Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        java.util.Arrays.sort(array, fromIndex, toIndex);
        reverse(array, fromIndex, toIndex);
    }

    public static void reverse(double[] array) {
        com.google.common.base.Preconditions.checkNotNull(array);
        reverse(array, 0, array.length);
    }

    public static void reverse(double[] array, int fromIndex, int toIndex) {
        com.google.common.base.Preconditions.checkNotNull(array);
        com.google.common.base.Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        int i = fromIndex;
        for (int j = toIndex - 1; i < j; j--) {
            double tmp = array[i];
            array[i] = array[j];
            array[j] = tmp;
            i++;
        }
    }

    public static double[] toArray(java.util.Collection<? extends java.lang.Number> collection) {
        if (collection instanceof com.google.common.primitives.Doubles.DoubleArrayAsList) {
            return ((com.google.common.primitives.Doubles.DoubleArrayAsList) collection).toDoubleArray();
        }
        java.lang.Object[] boxedArray = collection.toArray();
        int len = boxedArray.length;
        double[] array = new double[len];
        for (int i = 0; i < len; i++) {
            array[i] = ((java.lang.Number) com.google.common.base.Preconditions.checkNotNull(boxedArray[i])).doubleValue();
        }
        return array;
    }

    public static java.util.List<java.lang.Double> asList(double... backingArray) {
        if (backingArray.length == 0) {
            return java.util.Collections.emptyList();
        }
        return new com.google.common.primitives.Doubles.DoubleArrayAsList(backingArray);
    }

    private static class DoubleArrayAsList extends java.util.AbstractList<java.lang.Double> implements java.util.RandomAccess, java.io.Serializable {
        private static final long serialVersionUID = 0;
        final double[] array;
        final int end;
        final int start;

        DoubleArrayAsList(double[] array) {
            this(array, 0, array.length);
        }

        DoubleArrayAsList(double[] array, int start, int end) {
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
        public java.lang.Double get(int index) {
            com.google.common.base.Preconditions.checkElementIndex(index, size());
            return java.lang.Double.valueOf(this.array[this.start + index]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(java.lang.Object target) {
            return (target instanceof java.lang.Double) && com.google.common.primitives.Doubles.indexOf(this.array, ((java.lang.Double) target).doubleValue(), this.start, this.end) != -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(java.lang.Object target) {
            int i;
            if ((target instanceof java.lang.Double) && (i = com.google.common.primitives.Doubles.indexOf(this.array, ((java.lang.Double) target).doubleValue(), this.start, this.end)) >= 0) {
                return i - this.start;
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(java.lang.Object target) {
            int i;
            if ((target instanceof java.lang.Double) && (i = com.google.common.primitives.Doubles.lastIndexOf(this.array, ((java.lang.Double) target).doubleValue(), this.start, this.end)) >= 0) {
                return i - this.start;
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public java.lang.Double set(int index, java.lang.Double element) {
            com.google.common.base.Preconditions.checkElementIndex(index, size());
            double[] dArr = this.array;
            int i = this.start;
            double oldValue = dArr[i + index];
            dArr[i + index] = ((java.lang.Double) com.google.common.base.Preconditions.checkNotNull(element)).doubleValue();
            return java.lang.Double.valueOf(oldValue);
        }

        @Override // java.util.AbstractList, java.util.List
        public java.util.List<java.lang.Double> subList(int fromIndex, int toIndex) {
            int size = size();
            com.google.common.base.Preconditions.checkPositionIndexes(fromIndex, toIndex, size);
            if (fromIndex == toIndex) {
                return java.util.Collections.emptyList();
            }
            double[] dArr = this.array;
            int i = this.start;
            return new com.google.common.primitives.Doubles.DoubleArrayAsList(dArr, i + fromIndex, i + toIndex);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
            if (object == this) {
                return true;
            }
            if (object instanceof com.google.common.primitives.Doubles.DoubleArrayAsList) {
                com.google.common.primitives.Doubles.DoubleArrayAsList that = (com.google.common.primitives.Doubles.DoubleArrayAsList) object;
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
                result = (result * 31) + com.google.common.primitives.Doubles.hashCode(this.array[i]);
            }
            return result;
        }

        @Override // java.util.AbstractCollection
        public java.lang.String toString() {
            java.lang.StringBuilder builder = new java.lang.StringBuilder(size() * 12);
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

        double[] toDoubleArray() {
            return java.util.Arrays.copyOfRange(this.array, this.start, this.end);
        }
    }

    private static java.util.regex.Pattern fpPattern() {
        java.lang.String completeDec = java.lang.String.valueOf("(?:\\d+#(?:\\.\\d*#)?|\\.\\d+#)").concat("(?:[eE][+-]?\\d+#)?[fFdD]?");
        java.lang.String completeHex = new java.lang.StringBuilder(java.lang.String.valueOf("(?:[0-9a-fA-F]+#(?:\\.[0-9a-fA-F]*#)?|\\.[0-9a-fA-F]+#)").length() + 25).append("0[xX]").append("(?:[0-9a-fA-F]+#(?:\\.[0-9a-fA-F]*#)?|\\.[0-9a-fA-F]+#)").append("[pP][+-]?\\d+#[fFdD]?").toString();
        java.lang.String fpPattern = new java.lang.StringBuilder(java.lang.String.valueOf(completeDec).length() + 23 + java.lang.String.valueOf(completeHex).length()).append("[+-]?(?:NaN|Infinity|").append(completeDec).append("|").append(completeHex).append(")").toString();
        return java.util.regex.Pattern.compile(fpPattern.replace("#", "+"));
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public static java.lang.Double tryParse(java.lang.String string) {
        if (FLOATING_POINT_PATTERN.matcher(string).matches()) {
            try {
                return java.lang.Double.valueOf(java.lang.Double.parseDouble(string));
            } catch (java.lang.NumberFormatException e) {
                return null;
            }
        }
        return null;
    }
}
