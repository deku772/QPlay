package com.google.common.primitives;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Bytes {
    private Bytes() {
    }

    public static int hashCode(byte value) {
        return value;
    }

    public static boolean contains(byte[] array, byte target) {
        for (byte value : array) {
            if (value == target) {
                return true;
            }
        }
        return false;
    }

    public static int indexOf(byte[] array, byte target) {
        return indexOf(array, target, 0, array.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int indexOf(byte[] array, byte target, int start, int end) {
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
    public static int indexOf(byte[] r4, byte[] r5) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.primitives.Bytes.indexOf(byte[], byte[]):int");
    }

    public static int lastIndexOf(byte[] array, byte target) {
        return lastIndexOf(array, target, 0, array.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int lastIndexOf(byte[] array, byte target, int start, int end) {
        for (int i = end - 1; i >= start; i--) {
            if (array[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static byte[] concat(byte[]... arrays) {
        int length = 0;
        for (byte[] bArr : arrays) {
            length += bArr.length;
        }
        byte[] result = new byte[length];
        int pos = 0;
        for (byte[] array : arrays) {
            java.lang.System.arraycopy(array, 0, result, pos, array.length);
            pos += array.length;
        }
        return result;
    }

    public static byte[] ensureCapacity(byte[] array, int minLength, int padding) {
        com.google.common.base.Preconditions.checkArgument(minLength >= 0, "Invalid minLength: %s", minLength);
        com.google.common.base.Preconditions.checkArgument(padding >= 0, "Invalid padding: %s", padding);
        return array.length < minLength ? java.util.Arrays.copyOf(array, minLength + padding) : array;
    }

    public static byte[] toArray(java.util.Collection<? extends java.lang.Number> collection) {
        if (collection instanceof com.google.common.primitives.Bytes.ByteArrayAsList) {
            return ((com.google.common.primitives.Bytes.ByteArrayAsList) collection).toByteArray();
        }
        java.lang.Object[] boxedArray = collection.toArray();
        int len = boxedArray.length;
        byte[] array = new byte[len];
        for (int i = 0; i < len; i++) {
            array[i] = ((java.lang.Number) com.google.common.base.Preconditions.checkNotNull(boxedArray[i])).byteValue();
        }
        return array;
    }

    public static java.util.List<java.lang.Byte> asList(byte... backingArray) {
        if (backingArray.length == 0) {
            return java.util.Collections.emptyList();
        }
        return new com.google.common.primitives.Bytes.ByteArrayAsList(backingArray);
    }

    private static class ByteArrayAsList extends java.util.AbstractList<java.lang.Byte> implements java.util.RandomAccess, java.io.Serializable {
        private static final long serialVersionUID = 0;
        final byte[] array;
        final int end;
        final int start;

        ByteArrayAsList(byte[] array) {
            this(array, 0, array.length);
        }

        ByteArrayAsList(byte[] array, int start, int end) {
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
        public java.lang.Byte get(int index) {
            com.google.common.base.Preconditions.checkElementIndex(index, size());
            return java.lang.Byte.valueOf(this.array[this.start + index]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(java.lang.Object target) {
            return (target instanceof java.lang.Byte) && com.google.common.primitives.Bytes.indexOf(this.array, ((java.lang.Byte) target).byteValue(), this.start, this.end) != -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(java.lang.Object target) {
            int i;
            if ((target instanceof java.lang.Byte) && (i = com.google.common.primitives.Bytes.indexOf(this.array, ((java.lang.Byte) target).byteValue(), this.start, this.end)) >= 0) {
                return i - this.start;
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(java.lang.Object target) {
            int i;
            if ((target instanceof java.lang.Byte) && (i = com.google.common.primitives.Bytes.lastIndexOf(this.array, ((java.lang.Byte) target).byteValue(), this.start, this.end)) >= 0) {
                return i - this.start;
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public java.lang.Byte set(int index, java.lang.Byte element) {
            com.google.common.base.Preconditions.checkElementIndex(index, size());
            byte[] bArr = this.array;
            int i = this.start;
            byte oldValue = bArr[i + index];
            bArr[i + index] = ((java.lang.Byte) com.google.common.base.Preconditions.checkNotNull(element)).byteValue();
            return java.lang.Byte.valueOf(oldValue);
        }

        @Override // java.util.AbstractList, java.util.List
        public java.util.List<java.lang.Byte> subList(int fromIndex, int toIndex) {
            int size = size();
            com.google.common.base.Preconditions.checkPositionIndexes(fromIndex, toIndex, size);
            if (fromIndex == toIndex) {
                return java.util.Collections.emptyList();
            }
            byte[] bArr = this.array;
            int i = this.start;
            return new com.google.common.primitives.Bytes.ByteArrayAsList(bArr, i + fromIndex, i + toIndex);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
            if (object == this) {
                return true;
            }
            if (object instanceof com.google.common.primitives.Bytes.ByteArrayAsList) {
                com.google.common.primitives.Bytes.ByteArrayAsList that = (com.google.common.primitives.Bytes.ByteArrayAsList) object;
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
                result = (result * 31) + com.google.common.primitives.Bytes.hashCode(this.array[i]);
            }
            return result;
        }

        @Override // java.util.AbstractCollection
        public java.lang.String toString() {
            java.lang.StringBuilder builder = new java.lang.StringBuilder(size() * 5);
            builder.append('[').append((int) this.array[this.start]);
            int i = this.start;
            while (true) {
                i++;
                if (i < this.end) {
                    builder.append(", ").append((int) this.array[i]);
                } else {
                    return builder.append(']').toString();
                }
            }
        }

        byte[] toByteArray() {
            return java.util.Arrays.copyOfRange(this.array, this.start, this.end);
        }
    }

    public static void reverse(byte[] array) {
        com.google.common.base.Preconditions.checkNotNull(array);
        reverse(array, 0, array.length);
    }

    public static void reverse(byte[] array, int fromIndex, int toIndex) {
        com.google.common.base.Preconditions.checkNotNull(array);
        com.google.common.base.Preconditions.checkPositionIndexes(fromIndex, toIndex, array.length);
        int i = fromIndex;
        for (int j = toIndex - 1; i < j; j--) {
            byte tmp = array[i];
            array[i] = array[j];
            array[j] = tmp;
            i++;
        }
    }
}
