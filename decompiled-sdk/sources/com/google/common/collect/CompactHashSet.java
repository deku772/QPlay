package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class CompactHashSet<E> extends java.util.AbstractSet<E> implements java.io.Serializable {
    static final double HASH_FLOODING_FPP = 0.001d;
    private static final int MAX_HASH_BUCKET_LENGTH = 9;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    transient java.lang.Object[] elements;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private transient int[] entries;
    private transient int metadata;
    private transient int size;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private transient java.lang.Object table;

    public static <E> com.google.common.collect.CompactHashSet<E> create() {
        return new com.google.common.collect.CompactHashSet<>();
    }

    public static <E> com.google.common.collect.CompactHashSet<E> create(java.util.Collection<? extends E> collection) {
        com.google.common.collect.CompactHashSet<E> set = createWithExpectedSize(collection.size());
        set.addAll(collection);
        return set;
    }

    @java.lang.SafeVarargs
    public static <E> com.google.common.collect.CompactHashSet<E> create(E... elements) {
        com.google.common.collect.CompactHashSet<E> set = createWithExpectedSize(elements.length);
        java.util.Collections.addAll(set, elements);
        return set;
    }

    public static <E> com.google.common.collect.CompactHashSet<E> createWithExpectedSize(int expectedSize) {
        return new com.google.common.collect.CompactHashSet<>(expectedSize);
    }

    CompactHashSet() {
        init(3);
    }

    CompactHashSet(int expectedSize) {
        init(expectedSize);
    }

    void init(int expectedSize) {
        com.google.common.base.Preconditions.checkArgument(expectedSize >= 0, "Expected size must be >= 0");
        this.metadata = com.google.common.primitives.Ints.constrainToRange(expectedSize, 1, 1073741823);
    }

    boolean needsAllocArrays() {
        return this.table == null;
    }

    int allocArrays() {
        com.google.common.base.Preconditions.checkState(needsAllocArrays(), "Arrays already allocated");
        int expectedSize = this.metadata;
        int buckets = com.google.common.collect.CompactHashing.tableSize(expectedSize);
        this.table = com.google.common.collect.CompactHashing.createTable(buckets);
        setHashTableMask(buckets - 1);
        this.entries = new int[expectedSize];
        this.elements = new java.lang.Object[expectedSize];
        return expectedSize;
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    java.util.Set<E> delegateOrNull() {
        java.lang.Object obj = this.table;
        if (obj instanceof java.util.Set) {
            return (java.util.Set) obj;
        }
        return null;
    }

    private java.util.Set<E> createHashFloodingResistantDelegate(int tableSize) {
        return new java.util.LinkedHashSet(tableSize, 1.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    java.util.Set<E> convertToHashFloodingResistantImplementation() {
        java.util.Set<E> setCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(hashTableMask() + 1);
        int iFirstEntryIndex = firstEntryIndex();
        while (iFirstEntryIndex >= 0) {
            setCreateHashFloodingResistantDelegate.add(this.elements[iFirstEntryIndex]);
            iFirstEntryIndex = getSuccessor(iFirstEntryIndex);
        }
        this.table = setCreateHashFloodingResistantDelegate;
        this.entries = null;
        this.elements = null;
        incrementModCount();
        return setCreateHashFloodingResistantDelegate;
    }

    boolean isUsingHashFloodingResistance() {
        return delegateOrNull() != null;
    }

    private void setHashTableMask(int mask) {
        int hashTableBits = 32 - java.lang.Integer.numberOfLeadingZeros(mask);
        this.metadata = com.google.common.collect.CompactHashing.maskCombine(this.metadata, hashTableBits, 31);
    }

    private int hashTableMask() {
        return (1 << (this.metadata & 31)) - 1;
    }

    void incrementModCount() {
        this.metadata += 32;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(@org.checkerframework.checker.nullness.compatqual.NullableDecl E object) {
        int entryIndex;
        int entry;
        if (needsAllocArrays()) {
            allocArrays();
        }
        java.util.Set<E> delegate = delegateOrNull();
        if (delegate != null) {
            return delegate.add(object);
        }
        int[] entries = this.entries;
        java.lang.Object[] elements = this.elements;
        int newEntryIndex = this.size;
        int newSize = newEntryIndex + 1;
        int hash = com.google.common.collect.Hashing.smearedHash(object);
        int mask = hashTableMask();
        int tableIndex = hash & mask;
        int next = com.google.common.collect.CompactHashing.tableGet(this.table, tableIndex);
        if (next == 0) {
            if (newSize > mask) {
                mask = resizeTable(mask, com.google.common.collect.CompactHashing.newCapacity(mask), hash, newEntryIndex);
            } else {
                com.google.common.collect.CompactHashing.tableSet(this.table, tableIndex, newEntryIndex + 1);
            }
        } else {
            int hashPrefix = com.google.common.collect.CompactHashing.getHashPrefix(hash, mask);
            int bucketLength = 0;
            do {
                entryIndex = next - 1;
                entry = entries[entryIndex];
                if (com.google.common.collect.CompactHashing.getHashPrefix(entry, mask) == hashPrefix && com.google.common.base.Objects.equal(object, elements[entryIndex])) {
                    return false;
                }
                next = com.google.common.collect.CompactHashing.getNext(entry, mask);
                bucketLength++;
            } while (next != 0);
            if (bucketLength >= 9) {
                return convertToHashFloodingResistantImplementation().add(object);
            }
            if (newSize > mask) {
                mask = resizeTable(mask, com.google.common.collect.CompactHashing.newCapacity(mask), hash, newEntryIndex);
            } else {
                entries[entryIndex] = com.google.common.collect.CompactHashing.maskCombine(entry, newEntryIndex + 1, mask);
            }
        }
        resizeMeMaybe(newSize);
        insertEntry(newEntryIndex, object, hash, mask);
        this.size = newSize;
        incrementModCount();
        return true;
    }

    void insertEntry(int entryIndex, @org.checkerframework.checker.nullness.compatqual.NullableDecl E object, int hash, int mask) {
        this.entries[entryIndex] = com.google.common.collect.CompactHashing.maskCombine(hash, 0, mask);
        this.elements[entryIndex] = object;
    }

    private void resizeMeMaybe(int newSize) {
        int newCapacity;
        int entriesSize = this.entries.length;
        if (newSize > entriesSize && (newCapacity = java.lang.Math.min(1073741823, (java.lang.Math.max(1, entriesSize >>> 1) + entriesSize) | 1)) != entriesSize) {
            resizeEntries(newCapacity);
        }
    }

    void resizeEntries(int newCapacity) {
        this.entries = java.util.Arrays.copyOf(this.entries, newCapacity);
        this.elements = java.util.Arrays.copyOf(this.elements, newCapacity);
    }

    private int resizeTable(int mask, int newCapacity, int targetHash, int targetEntryIndex) {
        java.lang.Object newTable = com.google.common.collect.CompactHashing.createTable(newCapacity);
        int newMask = newCapacity - 1;
        if (targetEntryIndex != 0) {
            com.google.common.collect.CompactHashing.tableSet(newTable, targetHash & newMask, targetEntryIndex + 1);
        }
        java.lang.Object table = this.table;
        int[] entries = this.entries;
        for (int tableIndex = 0; tableIndex <= mask; tableIndex++) {
            int next = com.google.common.collect.CompactHashing.tableGet(table, tableIndex);
            while (next != 0) {
                int entryIndex = next - 1;
                int entry = entries[entryIndex];
                int hash = com.google.common.collect.CompactHashing.getHashPrefix(entry, mask) | tableIndex;
                int newTableIndex = hash & newMask;
                int newNext = com.google.common.collect.CompactHashing.tableGet(newTable, newTableIndex);
                com.google.common.collect.CompactHashing.tableSet(newTable, newTableIndex, next);
                entries[entryIndex] = com.google.common.collect.CompactHashing.maskCombine(hash, newNext, newMask);
                next = com.google.common.collect.CompactHashing.getNext(entry, mask);
            }
        }
        this.table = newTable;
        setHashTableMask(newMask);
        return newMask;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
        if (needsAllocArrays()) {
            return false;
        }
        java.util.Set<E> delegate = delegateOrNull();
        if (delegate != null) {
            return delegate.contains(object);
        }
        int hash = com.google.common.collect.Hashing.smearedHash(object);
        int mask = hashTableMask();
        int next = com.google.common.collect.CompactHashing.tableGet(this.table, hash & mask);
        if (next == 0) {
            return false;
        }
        int hashPrefix = com.google.common.collect.CompactHashing.getHashPrefix(hash, mask);
        do {
            int entryIndex = next - 1;
            int entry = this.entries[entryIndex];
            if (com.google.common.collect.CompactHashing.getHashPrefix(entry, mask) == hashPrefix && com.google.common.base.Objects.equal(object, this.elements[entryIndex])) {
                return true;
            }
            next = com.google.common.collect.CompactHashing.getNext(entry, mask);
        } while (next != 0);
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
        if (needsAllocArrays()) {
            return false;
        }
        java.util.Set<E> delegate = delegateOrNull();
        if (delegate != null) {
            return delegate.remove(object);
        }
        int mask = hashTableMask();
        int index = com.google.common.collect.CompactHashing.remove(object, null, mask, this.table, this.entries, this.elements, null);
        if (index == -1) {
            return false;
        }
        moveLastEntry(index, mask);
        this.size--;
        incrementModCount();
        return true;
    }

    void moveLastEntry(int dstIndex, int mask) {
        int entryIndex;
        int entry;
        int srcIndex = size() - 1;
        if (dstIndex < srcIndex) {
            java.lang.Object[] objArr = this.elements;
            java.lang.Object object = objArr[srcIndex];
            objArr[dstIndex] = object;
            objArr[srcIndex] = null;
            int[] iArr = this.entries;
            iArr[dstIndex] = iArr[srcIndex];
            iArr[srcIndex] = 0;
            int tableIndex = com.google.common.collect.Hashing.smearedHash(object) & mask;
            int next = com.google.common.collect.CompactHashing.tableGet(this.table, tableIndex);
            int srcNext = srcIndex + 1;
            if (next == srcNext) {
                com.google.common.collect.CompactHashing.tableSet(this.table, tableIndex, dstIndex + 1);
                return;
            }
            do {
                entryIndex = next - 1;
                entry = this.entries[entryIndex];
                next = com.google.common.collect.CompactHashing.getNext(entry, mask);
            } while (next != srcNext);
            this.entries[entryIndex] = com.google.common.collect.CompactHashing.maskCombine(entry, dstIndex + 1, mask);
            return;
        }
        this.elements[dstIndex] = null;
        this.entries[dstIndex] = 0;
    }

    int firstEntryIndex() {
        return isEmpty() ? -1 : 0;
    }

    int getSuccessor(int entryIndex) {
        if (entryIndex + 1 < this.size) {
            return entryIndex + 1;
        }
        return -1;
    }

    int adjustAfterRemove(int indexBeforeRemove, int indexRemoved) {
        return indexBeforeRemove - 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public java.util.Iterator<E> iterator() {
        java.util.Set<E> delegate = delegateOrNull();
        if (delegate != null) {
            return delegate.iterator();
        }
        return new java.util.Iterator<E>() { // from class: com.google.common.collect.CompactHashSet.1
            int currentIndex;
            int expectedMetadata;
            int indexToRemove = -1;

            {
                this.expectedMetadata = com.google.common.collect.CompactHashSet.this.metadata;
                this.currentIndex = com.google.common.collect.CompactHashSet.this.firstEntryIndex();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.currentIndex >= 0;
            }

            @Override // java.util.Iterator
            public E next() {
                checkForConcurrentModification();
                if (!hasNext()) {
                    throw new java.util.NoSuchElementException();
                }
                this.indexToRemove = this.currentIndex;
                java.lang.Object[] objArr = com.google.common.collect.CompactHashSet.this.elements;
                int i = this.currentIndex;
                E e = (E) objArr[i];
                this.currentIndex = com.google.common.collect.CompactHashSet.this.getSuccessor(i);
                return e;
            }

            @Override // java.util.Iterator
            public void remove() {
                checkForConcurrentModification();
                com.google.common.collect.CollectPreconditions.checkRemove(this.indexToRemove >= 0);
                incrementExpectedModCount();
                com.google.common.collect.CompactHashSet compactHashSet = com.google.common.collect.CompactHashSet.this;
                compactHashSet.remove(compactHashSet.elements[this.indexToRemove]);
                this.currentIndex = com.google.common.collect.CompactHashSet.this.adjustAfterRemove(this.currentIndex, this.indexToRemove);
                this.indexToRemove = -1;
            }

            void incrementExpectedModCount() {
                this.expectedMetadata += 32;
            }

            private void checkForConcurrentModification() {
                if (com.google.common.collect.CompactHashSet.this.metadata != this.expectedMetadata) {
                    throw new java.util.ConcurrentModificationException();
                }
            }
        };
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        java.util.Set<E> delegate = delegateOrNull();
        return delegate != null ? delegate.size() : this.size;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public java.lang.Object[] toArray() {
        if (needsAllocArrays()) {
            return new java.lang.Object[0];
        }
        java.util.Set<E> delegate = delegateOrNull();
        return delegate != null ? delegate.toArray() : java.util.Arrays.copyOf(this.elements, this.size);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (needsAllocArrays()) {
            if (tArr.length > 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        java.util.Set<E> setDelegateOrNull = delegateOrNull();
        if (setDelegateOrNull != null) {
            return (T[]) setDelegateOrNull.toArray(tArr);
        }
        return (T[]) com.google.common.collect.ObjectArrays.toArrayImpl(this.elements, 0, this.size, tArr);
    }

    public void trimToSize() {
        if (needsAllocArrays()) {
            return;
        }
        java.util.Set<E> delegate = delegateOrNull();
        if (delegate != null) {
            java.util.Set<E> newDelegate = createHashFloodingResistantDelegate(size());
            newDelegate.addAll(delegate);
            this.table = newDelegate;
            return;
        }
        int size = this.size;
        if (size < this.entries.length) {
            resizeEntries(size);
        }
        int minimumTableSize = com.google.common.collect.CompactHashing.tableSize(size);
        int mask = hashTableMask();
        if (minimumTableSize < mask) {
            resizeTable(mask, minimumTableSize, 0, 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        incrementModCount();
        java.util.Set<E> delegate = delegateOrNull();
        if (delegate == null) {
            java.util.Arrays.fill(this.elements, 0, this.size, (java.lang.Object) null);
            com.google.common.collect.CompactHashing.tableClear(this.table);
            java.util.Arrays.fill(this.entries, 0, this.size, 0);
            this.size = 0;
            return;
        }
        this.metadata = com.google.common.primitives.Ints.constrainToRange(size(), 3, 1073741823);
        delegate.clear();
        this.table = null;
        this.size = 0;
    }

    private void writeObject(java.io.ObjectOutputStream stream) throws java.io.IOException {
        stream.defaultWriteObject();
        stream.writeInt(size());
        java.util.Iterator<E> it = iterator();
        while (it.hasNext()) {
            E e = it.next();
            stream.writeObject(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(java.io.ObjectInputStream stream) throws java.lang.ClassNotFoundException, java.io.IOException {
        stream.defaultReadObject();
        int elementCount = stream.readInt();
        if (elementCount < 0) {
            throw new java.io.InvalidObjectException(new java.lang.StringBuilder(25).append("Invalid size: ").append(elementCount).toString());
        }
        init(elementCount);
        for (int i = 0; i < elementCount; i++) {
            add(stream.readObject());
        }
    }
}
