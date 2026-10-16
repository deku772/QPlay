package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class ImmutableSet<E> extends com.google.common.collect.ImmutableCollection<E> implements java.util.Set<E> {
    private static final int CUTOFF = 751619276;
    private static final double DESIRED_LOAD_FACTOR = 0.7d;
    static final int MAX_TABLE_SIZE = 1073741824;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    @com.google.errorprone.annotations.concurrent.LazyInit
    private transient com.google.common.collect.ImmutableList<E> asList;

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.SortedIterable
    public abstract com.google.common.collect.UnmodifiableIterator<E> iterator();

    public static <E> com.google.common.collect.ImmutableSet<E> of() {
        return com.google.common.collect.RegularImmutableSet.EMPTY;
    }

    public static <E> com.google.common.collect.ImmutableSet<E> of(E element) {
        return new com.google.common.collect.SingletonImmutableSet(element);
    }

    public static <E> com.google.common.collect.ImmutableSet<E> of(E e1, E e2) {
        return construct(2, e1, e2);
    }

    public static <E> com.google.common.collect.ImmutableSet<E> of(E e1, E e2, E e3) {
        return construct(3, e1, e2, e3);
    }

    public static <E> com.google.common.collect.ImmutableSet<E> of(E e1, E e2, E e3, E e4) {
        return construct(4, e1, e2, e3, e4);
    }

    public static <E> com.google.common.collect.ImmutableSet<E> of(E e1, E e2, E e3, E e4, E e5) {
        return construct(5, e1, e2, e3, e4, e5);
    }

    @java.lang.SafeVarargs
    public static <E> com.google.common.collect.ImmutableSet<E> of(E e1, E e2, E e3, E e4, E e5, E e6, E... others) {
        com.google.common.base.Preconditions.checkArgument(others.length <= 2147483641, "the total number of elements must fit in an int");
        java.lang.Object[] elements = new java.lang.Object[others.length + 6];
        elements[0] = e1;
        elements[1] = e2;
        elements[2] = e3;
        elements[3] = e4;
        elements[4] = e5;
        elements[5] = e6;
        java.lang.System.arraycopy(others, 0, elements, 6, others.length);
        return construct(elements.length, elements);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> com.google.common.collect.ImmutableSet<E> construct(int n, java.lang.Object... elements) {
        if (n == 0) {
            return of();
        }
        if (n == 1) {
            return of(elements[0]);
        }
        int tableSize = chooseTableSize(n);
        java.lang.Object[] table = new java.lang.Object[tableSize];
        int mask = tableSize - 1;
        int hashCode = 0;
        int uniques = 0;
        for (int i = 0; i < n; i++) {
            java.lang.Object element = com.google.common.collect.ObjectArrays.checkElementNotNull(elements[i], i);
            int hash = element.hashCode();
            int j = com.google.common.collect.Hashing.smear(hash);
            while (true) {
                int index = j & mask;
                java.lang.Object value = table[index];
                if (value == null) {
                    elements[uniques] = element;
                    table[index] = element;
                    hashCode += hash;
                    uniques++;
                    break;
                }
                if (value.equals(element)) {
                    break;
                }
                j++;
            }
        }
        java.util.Arrays.fill(elements, uniques, n, (java.lang.Object) null);
        if (uniques == 1) {
            return new com.google.common.collect.SingletonImmutableSet(elements[0], hashCode);
        }
        if (chooseTableSize(uniques) < tableSize / 2) {
            return construct(uniques, elements);
        }
        java.lang.Object[] uniqueElements = shouldTrim(uniques, elements.length) ? java.util.Arrays.copyOf(elements, uniques) : elements;
        return new com.google.common.collect.RegularImmutableSet(uniqueElements, hashCode, table, mask, uniques);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean shouldTrim(int actualUnique, int expectedUnique) {
        return actualUnique < (expectedUnique >> 1) + (expectedUnique >> 2);
    }

    static int chooseTableSize(int setSize) {
        int setSize2 = java.lang.Math.max(setSize, 2);
        if (setSize2 < CUTOFF) {
            int tableSize = java.lang.Integer.highestOneBit(setSize2 - 1) << 1;
            while (tableSize * DESIRED_LOAD_FACTOR < setSize2) {
                tableSize <<= 1;
            }
            return tableSize;
        }
        com.google.common.base.Preconditions.checkArgument(setSize2 < 1073741824, "collection too large");
        return 1073741824;
    }

    public static <E> com.google.common.collect.ImmutableSet<E> copyOf(java.util.Collection<? extends E> elements) {
        if ((elements instanceof com.google.common.collect.ImmutableSet) && !(elements instanceof java.util.SortedSet)) {
            com.google.common.collect.ImmutableSet<E> set = (com.google.common.collect.ImmutableSet) elements;
            if (!set.isPartialView()) {
                return set;
            }
        }
        java.lang.Object[] array = elements.toArray();
        return construct(array.length, array);
    }

    public static <E> com.google.common.collect.ImmutableSet<E> copyOf(java.lang.Iterable<? extends E> elements) {
        if (elements instanceof java.util.Collection) {
            return copyOf((java.util.Collection) elements);
        }
        return copyOf(elements.iterator());
    }

    public static <E> com.google.common.collect.ImmutableSet<E> copyOf(java.util.Iterator<? extends E> elements) {
        if (!elements.hasNext()) {
            return of();
        }
        E first = elements.next();
        if (!elements.hasNext()) {
            return of((java.lang.Object) first);
        }
        return new com.google.common.collect.ImmutableSet.Builder().add((com.google.common.collect.ImmutableSet.Builder) first).addAll((java.util.Iterator) elements).build();
    }

    public static <E> com.google.common.collect.ImmutableSet<E> copyOf(E[] elements) {
        int length = elements.length;
        if (length == 0) {
            return of();
        }
        if (length == 1) {
            return of((java.lang.Object) elements[0]);
        }
        return construct(elements.length, (java.lang.Object[]) elements.clone());
    }

    ImmutableSet() {
    }

    boolean isHashCodeFast() {
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
        if (object == this) {
            return true;
        }
        if ((object instanceof com.google.common.collect.ImmutableSet) && isHashCodeFast() && ((com.google.common.collect.ImmutableSet) object).isHashCodeFast() && hashCode() != object.hashCode()) {
            return false;
        }
        return com.google.common.collect.Sets.equalsImpl(this, object);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return com.google.common.collect.Sets.hashCodeImpl(this);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public com.google.common.collect.ImmutableList<E> asList() {
        com.google.common.collect.ImmutableList<E> result = this.asList;
        if (result != null) {
            return result;
        }
        com.google.common.collect.ImmutableList<E> immutableListCreateAsList = createAsList();
        this.asList = immutableListCreateAsList;
        return immutableListCreateAsList;
    }

    com.google.common.collect.ImmutableList<E> createAsList() {
        return com.google.common.collect.ImmutableList.asImmutableList(toArray());
    }

    private static class SerializedForm implements java.io.Serializable {
        private static final long serialVersionUID = 0;
        final java.lang.Object[] elements;

        SerializedForm(java.lang.Object[] elements) {
            this.elements = elements;
        }

        java.lang.Object readResolve() {
            return com.google.common.collect.ImmutableSet.copyOf(this.elements);
        }
    }

    @Override // com.google.common.collect.ImmutableCollection
    java.lang.Object writeReplace() {
        return new com.google.common.collect.ImmutableSet.SerializedForm(toArray());
    }

    public static <E> com.google.common.collect.ImmutableSet.Builder<E> builder() {
        return new com.google.common.collect.ImmutableSet.Builder<>();
    }

    public static <E> com.google.common.collect.ImmutableSet.Builder<E> builderWithExpectedSize(int expectedSize) {
        com.google.common.collect.CollectPreconditions.checkNonnegative(expectedSize, "expectedSize");
        return new com.google.common.collect.ImmutableSet.Builder<>(expectedSize);
    }

    public static class Builder<E> extends com.google.common.collect.ImmutableCollection.ArrayBasedBuilder<E> {
        private int hashCode;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        java.lang.Object[] hashTable;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableCollection.ArrayBasedBuilder, com.google.common.collect.ImmutableCollection.Builder
        public /* bridge */ /* synthetic */ com.google.common.collect.ImmutableCollection.ArrayBasedBuilder add(java.lang.Object obj) {
            return add((com.google.common.collect.ImmutableSet.Builder<E>) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableCollection.ArrayBasedBuilder, com.google.common.collect.ImmutableCollection.Builder
        public /* bridge */ /* synthetic */ com.google.common.collect.ImmutableCollection.Builder add(java.lang.Object obj) {
            return add((com.google.common.collect.ImmutableSet.Builder<E>) obj);
        }

        public Builder() {
            super(4);
        }

        Builder(int capacity) {
            super(capacity);
            this.hashTable = new java.lang.Object[com.google.common.collect.ImmutableSet.chooseTableSize(capacity)];
        }

        @Override // com.google.common.collect.ImmutableCollection.ArrayBasedBuilder, com.google.common.collect.ImmutableCollection.Builder
        public com.google.common.collect.ImmutableSet.Builder<E> add(E element) {
            com.google.common.base.Preconditions.checkNotNull(element);
            if (this.hashTable != null && com.google.common.collect.ImmutableSet.chooseTableSize(this.size) <= this.hashTable.length) {
                addDeduping(element);
                return this;
            }
            this.hashTable = null;
            super.add((com.google.common.collect.ImmutableSet.Builder<E>) element);
            return this;
        }

        @Override // com.google.common.collect.ImmutableCollection.ArrayBasedBuilder, com.google.common.collect.ImmutableCollection.Builder
        public com.google.common.collect.ImmutableSet.Builder<E> add(E... elements) {
            if (this.hashTable != null) {
                for (E e : elements) {
                    add((com.google.common.collect.ImmutableSet.Builder<E>) e);
                }
            } else {
                super.add((java.lang.Object[]) elements);
            }
            return this;
        }

        private void addDeduping(E element) {
            int mask = this.hashTable.length - 1;
            int hash = element.hashCode();
            int i = com.google.common.collect.Hashing.smear(hash);
            while (true) {
                int i2 = i & mask;
                java.lang.Object[] objArr = this.hashTable;
                java.lang.Object previous = objArr[i2];
                if (previous == null) {
                    objArr[i2] = element;
                    this.hashCode += hash;
                    super.add((com.google.common.collect.ImmutableSet.Builder<E>) element);
                    return;
                } else if (!previous.equals(element)) {
                    i = i2 + 1;
                } else {
                    return;
                }
            }
        }

        @Override // com.google.common.collect.ImmutableCollection.ArrayBasedBuilder, com.google.common.collect.ImmutableCollection.Builder
        public com.google.common.collect.ImmutableSet.Builder<E> addAll(java.lang.Iterable<? extends E> elements) {
            com.google.common.base.Preconditions.checkNotNull(elements);
            if (this.hashTable != null) {
                for (E e : elements) {
                    add((com.google.common.collect.ImmutableSet.Builder<E>) e);
                }
            } else {
                super.addAll((java.lang.Iterable) elements);
            }
            return this;
        }

        @Override // com.google.common.collect.ImmutableCollection.Builder
        public com.google.common.collect.ImmutableSet.Builder<E> addAll(java.util.Iterator<? extends E> elements) {
            com.google.common.base.Preconditions.checkNotNull(elements);
            while (elements.hasNext()) {
                add((com.google.common.collect.ImmutableSet.Builder<E>) elements.next());
            }
            return this;
        }

        @Override // com.google.common.collect.ImmutableCollection.Builder
        public com.google.common.collect.ImmutableSet<E> build() {
            com.google.common.collect.ImmutableSet<E> result;
            int i = this.size;
            if (i == 0) {
                return com.google.common.collect.ImmutableSet.of();
            }
            if (i == 1) {
                return com.google.common.collect.ImmutableSet.of(this.contents[0]);
            }
            if (this.hashTable == null || com.google.common.collect.ImmutableSet.chooseTableSize(this.size) != this.hashTable.length) {
                result = com.google.common.collect.ImmutableSet.construct(this.size, this.contents);
                this.size = result.size();
            } else {
                java.lang.Object[] uniqueElements = com.google.common.collect.ImmutableSet.shouldTrim(this.size, this.contents.length) ? java.util.Arrays.copyOf(this.contents, this.size) : this.contents;
                result = new com.google.common.collect.RegularImmutableSet<>(uniqueElements, this.hashCode, this.hashTable, r5.length - 1, this.size);
            }
            this.forceCopy = true;
            this.hashTable = null;
            return result;
        }
    }
}
