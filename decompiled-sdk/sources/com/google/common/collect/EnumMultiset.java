package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class EnumMultiset<E extends java.lang.Enum<E>> extends com.google.common.collect.AbstractMultiset<E> implements java.io.Serializable {
    private static final long serialVersionUID = 0;
    private transient int[] counts;
    private transient int distinctElements;
    private transient E[] enumConstants;
    private transient long size;
    private transient java.lang.Class<E> type;

    @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public /* bridge */ /* synthetic */ boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public /* bridge */ /* synthetic */ java.util.Set elementSet() {
        return super.elementSet();
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public /* bridge */ /* synthetic */ java.util.Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public /* bridge */ /* synthetic */ boolean setCount(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj, int i, int i2) {
        return super.setCount(obj, i, i2);
    }

    static /* synthetic */ int access$210(com.google.common.collect.EnumMultiset x0) {
        int i = x0.distinctElements;
        x0.distinctElements = i - 1;
        return i;
    }

    static /* synthetic */ long access$322(com.google.common.collect.EnumMultiset x0, long x1) {
        long j = x0.size - x1;
        x0.size = j;
        return j;
    }

    public static <E extends java.lang.Enum<E>> com.google.common.collect.EnumMultiset<E> create(java.lang.Class<E> type) {
        return new com.google.common.collect.EnumMultiset<>(type);
    }

    public static <E extends java.lang.Enum<E>> com.google.common.collect.EnumMultiset<E> create(java.lang.Iterable<E> elements) {
        java.util.Iterator<E> iterator = elements.iterator();
        com.google.common.base.Preconditions.checkArgument(iterator.hasNext(), "EnumMultiset constructor passed empty Iterable");
        com.google.common.collect.EnumMultiset<E> multiset = new com.google.common.collect.EnumMultiset<>(iterator.next().getDeclaringClass());
        com.google.common.collect.Iterables.addAll(multiset, elements);
        return multiset;
    }

    public static <E extends java.lang.Enum<E>> com.google.common.collect.EnumMultiset<E> create(java.lang.Iterable<E> elements, java.lang.Class<E> type) {
        com.google.common.collect.EnumMultiset<E> result = create(type);
        com.google.common.collect.Iterables.addAll(result, elements);
        return result;
    }

    private EnumMultiset(java.lang.Class<E> type) {
        this.type = type;
        com.google.common.base.Preconditions.checkArgument(type.isEnum());
        E[] enumConstants = type.getEnumConstants();
        this.enumConstants = enumConstants;
        this.counts = new int[enumConstants.length];
    }

    private boolean isActuallyE(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
        if (!(o instanceof java.lang.Enum)) {
            return false;
        }
        java.lang.Enum<?> e = (java.lang.Enum) o;
        int index = e.ordinal();
        E[] eArr = this.enumConstants;
        return index < eArr.length && eArr[index] == e;
    }

    void checkIsE(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object element) {
        com.google.common.base.Preconditions.checkNotNull(element);
        if (!isActuallyE(element)) {
            java.lang.String strValueOf = java.lang.String.valueOf(this.type);
            java.lang.String strValueOf2 = java.lang.String.valueOf(element);
            throw new java.lang.ClassCastException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 21 + java.lang.String.valueOf(strValueOf2).length()).append("Expected an ").append(strValueOf).append(" but got ").append(strValueOf2).toString());
        }
    }

    @Override // com.google.common.collect.AbstractMultiset
    int distinctElements() {
        return this.distinctElements;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public int size() {
        return com.google.common.primitives.Ints.saturatedCast(this.size);
    }

    @Override // com.google.common.collect.Multiset
    public int count(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object element) {
        if (!isActuallyE(element)) {
            return 0;
        }
        java.lang.Enum<?> e = (java.lang.Enum) element;
        return this.counts[e.ordinal()];
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public int add(E element, int occurrences) {
        checkIsE(element);
        com.google.common.collect.CollectPreconditions.checkNonnegative(occurrences, "occurrences");
        if (occurrences == 0) {
            return count(element);
        }
        int index = element.ordinal();
        int oldCount = this.counts[index];
        long newCount = oldCount + occurrences;
        com.google.common.base.Preconditions.checkArgument(newCount <= 2147483647L, "too many occurrences: %s", newCount);
        this.counts[index] = (int) newCount;
        if (oldCount == 0) {
            this.distinctElements++;
        }
        this.size += occurrences;
        return oldCount;
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public int remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object element, int occurrences) {
        if (!isActuallyE(element)) {
            return 0;
        }
        java.lang.Enum<?> e = (java.lang.Enum) element;
        com.google.common.collect.CollectPreconditions.checkNonnegative(occurrences, "occurrences");
        if (occurrences == 0) {
            return count(element);
        }
        int index = e.ordinal();
        int[] iArr = this.counts;
        int oldCount = iArr[index];
        if (oldCount == 0) {
            return 0;
        }
        if (oldCount <= occurrences) {
            iArr[index] = 0;
            this.distinctElements--;
            this.size -= oldCount;
        } else {
            iArr[index] = oldCount - occurrences;
            this.size -= occurrences;
        }
        return oldCount;
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public int setCount(E element, int count) {
        checkIsE(element);
        com.google.common.collect.CollectPreconditions.checkNonnegative(count, "count");
        int index = element.ordinal();
        int[] iArr = this.counts;
        int oldCount = iArr[index];
        iArr[index] = count;
        this.size += count - oldCount;
        if (oldCount == 0 && count > 0) {
            this.distinctElements++;
        } else if (oldCount > 0 && count == 0) {
            this.distinctElements--;
        }
        return oldCount;
    }

    @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        java.util.Arrays.fill(this.counts, 0);
        this.size = 0L;
        this.distinctElements = 0;
    }

    abstract class Itr<T> implements java.util.Iterator<T> {
        int index = 0;
        int toRemove = -1;

        abstract T output(int i);

        Itr() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (this.index < com.google.common.collect.EnumMultiset.this.enumConstants.length) {
                int[] iArr = com.google.common.collect.EnumMultiset.this.counts;
                int i = this.index;
                if (iArr[i] <= 0) {
                    this.index = i + 1;
                } else {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new java.util.NoSuchElementException();
            }
            T result = output(this.index);
            int i = this.index;
            this.toRemove = i;
            this.index = i + 1;
            return result;
        }

        @Override // java.util.Iterator
        public void remove() {
            com.google.common.collect.CollectPreconditions.checkRemove(this.toRemove >= 0);
            if (com.google.common.collect.EnumMultiset.this.counts[this.toRemove] > 0) {
                com.google.common.collect.EnumMultiset.access$210(com.google.common.collect.EnumMultiset.this);
                com.google.common.collect.EnumMultiset.access$322(com.google.common.collect.EnumMultiset.this, r0.counts[this.toRemove]);
                com.google.common.collect.EnumMultiset.this.counts[this.toRemove] = 0;
            }
            this.toRemove = -1;
        }
    }

    @Override // com.google.common.collect.AbstractMultiset
    java.util.Iterator<E> elementIterator() {
        return new com.google.common.collect.EnumMultiset<E>.Itr<E>() { // from class: com.google.common.collect.EnumMultiset.1
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.EnumMultiset.Itr
            public E output(int i) {
                return (E) com.google.common.collect.EnumMultiset.this.enumConstants[i];
            }
        };
    }

    @Override // com.google.common.collect.AbstractMultiset
    java.util.Iterator<com.google.common.collect.Multiset.Entry<E>> entryIterator() {
        return new com.google.common.collect.EnumMultiset<E>.Itr<com.google.common.collect.Multiset.Entry<E>>() { // from class: com.google.common.collect.EnumMultiset.2
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.EnumMultiset.Itr
            public com.google.common.collect.Multiset.Entry<E> output(final int i) {
                return new com.google.common.collect.Multisets.AbstractEntry<E>() { // from class: com.google.common.collect.EnumMultiset.2.1
                    @Override // com.google.common.collect.Multiset.Entry
                    public E getElement() {
                        return (E) com.google.common.collect.EnumMultiset.this.enumConstants[i];
                    }

                    @Override // com.google.common.collect.Multiset.Entry
                    public int getCount() {
                        return com.google.common.collect.EnumMultiset.this.counts[i];
                    }
                };
            }
        };
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.Multiset
    public java.util.Iterator<E> iterator() {
        return com.google.common.collect.Multisets.iteratorImpl(this);
    }

    private void writeObject(java.io.ObjectOutputStream stream) throws java.io.IOException {
        stream.defaultWriteObject();
        stream.writeObject(this.type);
        com.google.common.collect.Serialization.writeMultiset(this, stream);
    }

    private void readObject(java.io.ObjectInputStream stream) throws java.lang.ClassNotFoundException, java.io.IOException {
        stream.defaultReadObject();
        java.lang.Class<E> localType = (java.lang.Class) stream.readObject();
        this.type = localType;
        E[] enumConstants = localType.getEnumConstants();
        this.enumConstants = enumConstants;
        this.counts = new int[enumConstants.length];
        com.google.common.collect.Serialization.populateMultiset(this, stream);
    }
}
