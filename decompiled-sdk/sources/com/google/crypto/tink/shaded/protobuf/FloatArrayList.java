package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class FloatArrayList extends com.google.crypto.tink.shaded.protobuf.AbstractProtobufList<java.lang.Float> implements com.google.crypto.tink.shaded.protobuf.Internal.FloatList, java.util.RandomAccess, com.google.crypto.tink.shaded.protobuf.PrimitiveNonBoxingCollection {
    private static final com.google.crypto.tink.shaded.protobuf.FloatArrayList EMPTY_LIST;
    private float[] array;
    private int size;

    static {
        com.google.crypto.tink.shaded.protobuf.FloatArrayList floatArrayList = new com.google.crypto.tink.shaded.protobuf.FloatArrayList(new float[0], 0);
        EMPTY_LIST = floatArrayList;
        floatArrayList.makeImmutable();
    }

    public static com.google.crypto.tink.shaded.protobuf.FloatArrayList emptyList() {
        return EMPTY_LIST;
    }

    FloatArrayList() {
        this(new float[10], 0);
    }

    private FloatArrayList(float[] other, int size) {
        this.array = other;
        this.size = size;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int fromIndex, int toIndex) {
        ensureIsMutable();
        if (toIndex < fromIndex) {
            throw new java.lang.IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.array;
        java.lang.System.arraycopy(fArr, toIndex, fArr, fromIndex, this.size - toIndex);
        this.size -= toIndex - fromIndex;
        this.modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(java.lang.Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof com.google.crypto.tink.shaded.protobuf.FloatArrayList)) {
            return super.equals(o);
        }
        com.google.crypto.tink.shaded.protobuf.FloatArrayList other = (com.google.crypto.tink.shaded.protobuf.FloatArrayList) o;
        if (this.size != other.size) {
            return false;
        }
        float[] arr = other.array;
        for (int i = 0; i < this.size; i++) {
            if (java.lang.Float.floatToIntBits(this.array[i]) != java.lang.Float.floatToIntBits(arr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int result = 1;
        for (int i = 0; i < this.size; i++) {
            result = (result * 31) + java.lang.Float.floatToIntBits(this.array[i]);
        }
        return result;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList, com.google.crypto.tink.shaded.protobuf.Internal.BooleanList
    /* renamed from: mutableCopyWithCapacity */
    public com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<java.lang.Float> mutableCopyWithCapacity2(int capacity) {
        if (capacity < this.size) {
            throw new java.lang.IllegalArgumentException();
        }
        return new com.google.crypto.tink.shaded.protobuf.FloatArrayList(java.util.Arrays.copyOf(this.array, capacity), this.size);
    }

    @Override // java.util.AbstractList, java.util.List
    public java.lang.Float get(int index) {
        return java.lang.Float.valueOf(getFloat(index));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.FloatList
    public float getFloat(int index) {
        ensureIndexInRange(index);
        return this.array[index];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(java.lang.Object element) {
        if (!(element instanceof java.lang.Float)) {
            return -1;
        }
        float unboxedElement = ((java.lang.Float) element).floatValue();
        int numElems = size();
        for (int i = 0; i < numElems; i++) {
            if (this.array[i] == unboxedElement) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(java.lang.Object element) {
        return indexOf(element) != -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public java.lang.Float set(int index, java.lang.Float element) {
        return java.lang.Float.valueOf(setFloat(index, element.floatValue()));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.FloatList
    public float setFloat(int index, float element) {
        ensureIsMutable();
        ensureIndexInRange(index);
        float[] fArr = this.array;
        float previousValue = fArr[index];
        fArr[index] = element;
        return previousValue;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(java.lang.Float element) {
        addFloat(element.floatValue());
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public void add(int index, java.lang.Float element) {
        addFloat(index, element.floatValue());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.FloatList
    public void addFloat(float element) {
        ensureIsMutable();
        int i = this.size;
        float[] fArr = this.array;
        if (i == fArr.length) {
            int length = ((i * 3) / 2) + 1;
            float[] newArray = new float[length];
            java.lang.System.arraycopy(fArr, 0, newArray, 0, i);
            this.array = newArray;
        }
        float[] fArr2 = this.array;
        int i2 = this.size;
        this.size = i2 + 1;
        fArr2[i2] = element;
    }

    private void addFloat(int index, float element) {
        int i;
        ensureIsMutable();
        if (index < 0 || index > (i = this.size)) {
            throw new java.lang.IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(index));
        }
        float[] fArr = this.array;
        if (i < fArr.length) {
            java.lang.System.arraycopy(fArr, index, fArr, index + 1, i - index);
        } else {
            int length = ((i * 3) / 2) + 1;
            float[] newArray = new float[length];
            java.lang.System.arraycopy(fArr, 0, newArray, 0, index);
            java.lang.System.arraycopy(this.array, index, newArray, index + 1, this.size - index);
            this.array = newArray;
        }
        this.array[index] = element;
        this.size++;
        this.modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(java.util.Collection<? extends java.lang.Float> collection) {
        ensureIsMutable();
        com.google.crypto.tink.shaded.protobuf.Internal.checkNotNull(collection);
        if (!(collection instanceof com.google.crypto.tink.shaded.protobuf.FloatArrayList)) {
            return super.addAll(collection);
        }
        com.google.crypto.tink.shaded.protobuf.FloatArrayList list = (com.google.crypto.tink.shaded.protobuf.FloatArrayList) collection;
        int i = list.size;
        if (i == 0) {
            return false;
        }
        int i2 = this.size;
        int overflow = Integer.MAX_VALUE - i2;
        if (overflow < i) {
            throw new java.lang.OutOfMemoryError();
        }
        int newSize = i2 + i;
        float[] fArr = this.array;
        if (newSize > fArr.length) {
            this.array = java.util.Arrays.copyOf(fArr, newSize);
        }
        java.lang.System.arraycopy(list.array, 0, this.array, this.size, list.size);
        this.size = newSize;
        this.modCount++;
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public java.lang.Float remove(int index) {
        ensureIsMutable();
        ensureIndexInRange(index);
        float[] fArr = this.array;
        float value = fArr[index];
        if (index < this.size - 1) {
            java.lang.System.arraycopy(fArr, index + 1, fArr, index, (r2 - index) - 1);
        }
        this.size--;
        this.modCount++;
        return java.lang.Float.valueOf(value);
    }

    private void ensureIndexInRange(int index) {
        if (index < 0 || index >= this.size) {
            throw new java.lang.IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(index));
        }
    }

    private java.lang.String makeOutOfBoundsExceptionMessage(int index) {
        return "Index:" + index + ", Size:" + this.size;
    }
}
