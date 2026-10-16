package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class HashBiMap<K, V> extends java.util.AbstractMap<K, V> implements com.google.common.collect.BiMap<K, V>, java.io.Serializable {
    private static final int ABSENT = -1;
    private static final int ENDPOINT = -2;
    private transient java.util.Set<java.util.Map.Entry<K, V>> entrySet;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private transient int firstInInsertionOrder;
    private transient int[] hashTableKToV;
    private transient int[] hashTableVToK;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    @com.google.errorprone.annotations.concurrent.LazyInit
    private transient com.google.common.collect.BiMap<V, K> inverse;
    private transient java.util.Set<K> keySet;
    transient K[] keys;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private transient int lastInInsertionOrder;
    transient int modCount;
    private transient int[] nextInBucketKToV;
    private transient int[] nextInBucketVToK;
    private transient int[] nextInInsertionOrder;
    private transient int[] prevInInsertionOrder;
    transient int size;
    private transient java.util.Set<V> valueSet;
    transient V[] values;

    public static <K, V> com.google.common.collect.HashBiMap<K, V> create() {
        return create(16);
    }

    public static <K, V> com.google.common.collect.HashBiMap<K, V> create(int expectedSize) {
        return new com.google.common.collect.HashBiMap<>(expectedSize);
    }

    public static <K, V> com.google.common.collect.HashBiMap<K, V> create(java.util.Map<? extends K, ? extends V> map) {
        com.google.common.collect.HashBiMap<K, V> bimap = create(map.size());
        bimap.putAll(map);
        return bimap;
    }

    private HashBiMap(int expectedSize) {
        init(expectedSize);
    }

    void init(int i) {
        com.google.common.collect.CollectPreconditions.checkNonnegative(i, "expectedSize");
        int iClosedTableSize = com.google.common.collect.Hashing.closedTableSize(i, 1.0d);
        this.size = 0;
        this.keys = (K[]) new java.lang.Object[i];
        this.values = (V[]) new java.lang.Object[i];
        this.hashTableKToV = createFilledWithAbsent(iClosedTableSize);
        this.hashTableVToK = createFilledWithAbsent(iClosedTableSize);
        this.nextInBucketKToV = createFilledWithAbsent(i);
        this.nextInBucketVToK = createFilledWithAbsent(i);
        this.firstInInsertionOrder = -2;
        this.lastInInsertionOrder = -2;
        this.prevInInsertionOrder = createFilledWithAbsent(i);
        this.nextInInsertionOrder = createFilledWithAbsent(i);
    }

    private static int[] createFilledWithAbsent(int size) {
        int[] array = new int[size];
        java.util.Arrays.fill(array, -1);
        return array;
    }

    private static int[] expandAndFillWithAbsent(int[] array, int newSize) {
        int oldSize = array.length;
        int[] result = java.util.Arrays.copyOf(array, newSize);
        java.util.Arrays.fill(result, oldSize, newSize, -1);
        return result;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    private void ensureCapacity(int i) {
        int[] iArr = this.nextInBucketKToV;
        if (iArr.length < i) {
            int iExpandedCapacity = com.google.common.collect.ImmutableCollection.Builder.expandedCapacity(iArr.length, i);
            this.keys = (K[]) java.util.Arrays.copyOf(this.keys, iExpandedCapacity);
            this.values = (V[]) java.util.Arrays.copyOf(this.values, iExpandedCapacity);
            this.nextInBucketKToV = expandAndFillWithAbsent(this.nextInBucketKToV, iExpandedCapacity);
            this.nextInBucketVToK = expandAndFillWithAbsent(this.nextInBucketVToK, iExpandedCapacity);
            this.prevInInsertionOrder = expandAndFillWithAbsent(this.prevInInsertionOrder, iExpandedCapacity);
            this.nextInInsertionOrder = expandAndFillWithAbsent(this.nextInInsertionOrder, iExpandedCapacity);
        }
        if (this.hashTableKToV.length < i) {
            int iClosedTableSize = com.google.common.collect.Hashing.closedTableSize(i, 1.0d);
            this.hashTableKToV = createFilledWithAbsent(iClosedTableSize);
            this.hashTableVToK = createFilledWithAbsent(iClosedTableSize);
            for (int i2 = 0; i2 < this.size; i2++) {
                int iBucket = bucket(com.google.common.collect.Hashing.smearedHash(this.keys[i2]));
                int[] iArr2 = this.nextInBucketKToV;
                int[] iArr3 = this.hashTableKToV;
                iArr2[i2] = iArr3[iBucket];
                iArr3[iBucket] = i2;
                int iBucket2 = bucket(com.google.common.collect.Hashing.smearedHash(this.values[i2]));
                int[] iArr4 = this.nextInBucketVToK;
                int[] iArr5 = this.hashTableVToK;
                iArr4[i2] = iArr5[iBucket2];
                iArr5[iBucket2] = i2;
            }
        }
    }

    private int bucket(int hash) {
        return (this.hashTableKToV.length - 1) & hash;
    }

    int findEntryByKey(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
        return findEntryByKey(key, com.google.common.collect.Hashing.smearedHash(key));
    }

    int findEntryByKey(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key, int keyHash) {
        return findEntry(key, keyHash, this.hashTableKToV, this.nextInBucketKToV, this.keys);
    }

    int findEntryByValue(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object value) {
        return findEntryByValue(value, com.google.common.collect.Hashing.smearedHash(value));
    }

    int findEntryByValue(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object value, int valueHash) {
        return findEntry(value, valueHash, this.hashTableVToK, this.nextInBucketVToK, this.values);
    }

    int findEntry(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o, int oHash, int[] hashTable, int[] nextInBucket, java.lang.Object[] array) {
        int entry = hashTable[bucket(oHash)];
        while (entry != -1) {
            if (!com.google.common.base.Objects.equal(array[entry], o)) {
                entry = nextInBucket[entry];
            } else {
                return entry;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
        return findEntryByKey(key) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object value) {
        return findEntryByValue(value) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public V get(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
        int entry = findEntryByKey(key);
        if (entry == -1) {
            return null;
        }
        return this.values[entry];
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    K getInverse(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object value) {
        int entry = findEntryByValue(value);
        if (entry == -1) {
            return null;
        }
        return this.keys[entry];
    }

    @Override // java.util.AbstractMap, java.util.Map, com.google.common.collect.BiMap
    public V put(@org.checkerframework.checker.nullness.compatqual.NullableDecl K key, @org.checkerframework.checker.nullness.compatqual.NullableDecl V value) {
        return put(key, value, false);
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    V put(@org.checkerframework.checker.nullness.compatqual.NullableDecl K key, @org.checkerframework.checker.nullness.compatqual.NullableDecl V value, boolean force) {
        int keyHash = com.google.common.collect.Hashing.smearedHash(key);
        int entryForKey = findEntryByKey(key, keyHash);
        if (entryForKey != -1) {
            V oldValue = this.values[entryForKey];
            if (com.google.common.base.Objects.equal(oldValue, value)) {
                return value;
            }
            replaceValueInEntry(entryForKey, value, force);
            return oldValue;
        }
        int valueHash = com.google.common.collect.Hashing.smearedHash(value);
        int valueEntry = findEntryByValue(value, valueHash);
        if (force) {
            if (valueEntry != -1) {
                removeEntryValueHashKnown(valueEntry, valueHash);
            }
        } else {
            com.google.common.base.Preconditions.checkArgument(valueEntry == -1, "Value already present: %s", value);
        }
        ensureCapacity(this.size + 1);
        K[] kArr = this.keys;
        int i = this.size;
        kArr[i] = key;
        this.values[i] = value;
        insertIntoTableKToV(i, keyHash);
        insertIntoTableVToK(this.size, valueHash);
        setSucceeds(this.lastInInsertionOrder, this.size);
        setSucceeds(this.size, -2);
        this.size++;
        this.modCount++;
        return null;
    }

    @Override // com.google.common.collect.BiMap
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public V forcePut(@org.checkerframework.checker.nullness.compatqual.NullableDecl K key, @org.checkerframework.checker.nullness.compatqual.NullableDecl V value) {
        return put(key, value, true);
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    K putInverse(@org.checkerframework.checker.nullness.compatqual.NullableDecl V value, @org.checkerframework.checker.nullness.compatqual.NullableDecl K key, boolean force) {
        int valueHash = com.google.common.collect.Hashing.smearedHash(value);
        int entryForValue = findEntryByValue(value, valueHash);
        if (entryForValue != -1) {
            K oldKey = this.keys[entryForValue];
            if (com.google.common.base.Objects.equal(oldKey, key)) {
                return key;
            }
            replaceKeyInEntry(entryForValue, key, force);
            return oldKey;
        }
        int predecessor = this.lastInInsertionOrder;
        int keyHash = com.google.common.collect.Hashing.smearedHash(key);
        int keyEntry = findEntryByKey(key, keyHash);
        if (force) {
            if (keyEntry != -1) {
                predecessor = this.prevInInsertionOrder[keyEntry];
                removeEntryKeyHashKnown(keyEntry, keyHash);
            }
        } else {
            com.google.common.base.Preconditions.checkArgument(keyEntry == -1, "Key already present: %s", key);
        }
        ensureCapacity(this.size + 1);
        K[] kArr = this.keys;
        int i = this.size;
        kArr[i] = key;
        this.values[i] = value;
        insertIntoTableKToV(i, keyHash);
        insertIntoTableVToK(this.size, valueHash);
        int successor = predecessor == -2 ? this.firstInInsertionOrder : this.nextInInsertionOrder[predecessor];
        setSucceeds(predecessor, this.size);
        setSucceeds(this.size, successor);
        this.size++;
        this.modCount++;
        return null;
    }

    private void setSucceeds(int prev, int next) {
        if (prev == -2) {
            this.firstInInsertionOrder = next;
        } else {
            this.nextInInsertionOrder[prev] = next;
        }
        if (next == -2) {
            this.lastInInsertionOrder = prev;
        } else {
            this.prevInInsertionOrder[next] = prev;
        }
    }

    private void insertIntoTableKToV(int entry, int keyHash) {
        com.google.common.base.Preconditions.checkArgument(entry != -1);
        int keyBucket = bucket(keyHash);
        int[] iArr = this.nextInBucketKToV;
        int[] iArr2 = this.hashTableKToV;
        iArr[entry] = iArr2[keyBucket];
        iArr2[keyBucket] = entry;
    }

    private void insertIntoTableVToK(int entry, int valueHash) {
        com.google.common.base.Preconditions.checkArgument(entry != -1);
        int valueBucket = bucket(valueHash);
        int[] iArr = this.nextInBucketVToK;
        int[] iArr2 = this.hashTableVToK;
        iArr[entry] = iArr2[valueBucket];
        iArr2[valueBucket] = entry;
    }

    private void deleteFromTableKToV(int entry, int keyHash) {
        com.google.common.base.Preconditions.checkArgument(entry != -1);
        int keyBucket = bucket(keyHash);
        int[] iArr = this.hashTableKToV;
        if (iArr[keyBucket] == entry) {
            int[] iArr2 = this.nextInBucketKToV;
            iArr[keyBucket] = iArr2[entry];
            iArr2[entry] = -1;
            return;
        }
        int prevInBucket = iArr[keyBucket];
        int entryInBucket = this.nextInBucketKToV[prevInBucket];
        while (entryInBucket != -1) {
            if (entryInBucket == entry) {
                int[] iArr3 = this.nextInBucketKToV;
                iArr3[prevInBucket] = iArr3[entry];
                iArr3[entry] = -1;
                return;
            }
            prevInBucket = entryInBucket;
            entryInBucket = this.nextInBucketKToV[entryInBucket];
        }
        java.lang.String strValueOf = java.lang.String.valueOf(this.keys[entry]);
        throw new java.lang.AssertionError(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 32).append("Expected to find entry with key ").append(strValueOf).toString());
    }

    private void deleteFromTableVToK(int entry, int valueHash) {
        com.google.common.base.Preconditions.checkArgument(entry != -1);
        int valueBucket = bucket(valueHash);
        int[] iArr = this.hashTableVToK;
        if (iArr[valueBucket] == entry) {
            int[] iArr2 = this.nextInBucketVToK;
            iArr[valueBucket] = iArr2[entry];
            iArr2[entry] = -1;
            return;
        }
        int prevInBucket = iArr[valueBucket];
        int entryInBucket = this.nextInBucketVToK[prevInBucket];
        while (entryInBucket != -1) {
            if (entryInBucket == entry) {
                int[] iArr3 = this.nextInBucketVToK;
                iArr3[prevInBucket] = iArr3[entry];
                iArr3[entry] = -1;
                return;
            }
            prevInBucket = entryInBucket;
            entryInBucket = this.nextInBucketVToK[entryInBucket];
        }
        java.lang.String strValueOf = java.lang.String.valueOf(this.values[entry]);
        throw new java.lang.AssertionError(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 34).append("Expected to find entry with value ").append(strValueOf).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceValueInEntry(int entry, @org.checkerframework.checker.nullness.compatqual.NullableDecl V newValue, boolean force) {
        com.google.common.base.Preconditions.checkArgument(entry != -1);
        int newValueHash = com.google.common.collect.Hashing.smearedHash(newValue);
        int newValueIndex = findEntryByValue(newValue, newValueHash);
        if (newValueIndex != -1) {
            if (force) {
                removeEntryValueHashKnown(newValueIndex, newValueHash);
                if (entry == this.size) {
                    entry = newValueIndex;
                }
            } else {
                java.lang.String strValueOf = java.lang.String.valueOf(newValue);
                throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 30).append("Value already present in map: ").append(strValueOf).toString());
            }
        }
        deleteFromTableVToK(entry, com.google.common.collect.Hashing.smearedHash(this.values[entry]));
        this.values[entry] = newValue;
        insertIntoTableVToK(entry, newValueHash);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceKeyInEntry(int entry, @org.checkerframework.checker.nullness.compatqual.NullableDecl K newKey, boolean force) {
        com.google.common.base.Preconditions.checkArgument(entry != -1);
        int newKeyHash = com.google.common.collect.Hashing.smearedHash(newKey);
        int newKeyIndex = findEntryByKey(newKey, newKeyHash);
        int newPredecessor = this.lastInInsertionOrder;
        int newSuccessor = -2;
        if (newKeyIndex != -1) {
            if (force) {
                newPredecessor = this.prevInInsertionOrder[newKeyIndex];
                newSuccessor = this.nextInInsertionOrder[newKeyIndex];
                removeEntryKeyHashKnown(newKeyIndex, newKeyHash);
                if (entry == this.size) {
                    entry = newKeyIndex;
                }
            } else {
                java.lang.String strValueOf = java.lang.String.valueOf(newKey);
                throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 28).append("Key already present in map: ").append(strValueOf).toString());
            }
        }
        if (newPredecessor == entry) {
            newPredecessor = this.prevInInsertionOrder[entry];
        } else if (newPredecessor == this.size) {
            newPredecessor = newKeyIndex;
        }
        if (newSuccessor == entry) {
            newSuccessor = this.nextInInsertionOrder[entry];
        } else if (newSuccessor == this.size) {
            newSuccessor = newKeyIndex;
        }
        int oldPredecessor = this.prevInInsertionOrder[entry];
        int oldSuccessor = this.nextInInsertionOrder[entry];
        setSucceeds(oldPredecessor, oldSuccessor);
        deleteFromTableKToV(entry, com.google.common.collect.Hashing.smearedHash(this.keys[entry]));
        this.keys[entry] = newKey;
        insertIntoTableKToV(entry, com.google.common.collect.Hashing.smearedHash(newKey));
        setSucceeds(newPredecessor, entry);
        setSucceeds(entry, newSuccessor);
    }

    @Override // java.util.AbstractMap, java.util.Map
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public V remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
        int keyHash = com.google.common.collect.Hashing.smearedHash(key);
        int entry = findEntryByKey(key, keyHash);
        if (entry == -1) {
            return null;
        }
        V value = this.values[entry];
        removeEntryKeyHashKnown(entry, keyHash);
        return value;
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    K removeInverse(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object value) {
        int valueHash = com.google.common.collect.Hashing.smearedHash(value);
        int entry = findEntryByValue(value, valueHash);
        if (entry == -1) {
            return null;
        }
        K key = this.keys[entry];
        removeEntryValueHashKnown(entry, valueHash);
        return key;
    }

    void removeEntry(int entry) {
        removeEntryKeyHashKnown(entry, com.google.common.collect.Hashing.smearedHash(this.keys[entry]));
    }

    private void removeEntry(int entry, int keyHash, int valueHash) {
        com.google.common.base.Preconditions.checkArgument(entry != -1);
        deleteFromTableKToV(entry, keyHash);
        deleteFromTableVToK(entry, valueHash);
        int oldPredecessor = this.prevInInsertionOrder[entry];
        int oldSuccessor = this.nextInInsertionOrder[entry];
        setSucceeds(oldPredecessor, oldSuccessor);
        moveEntryToIndex(this.size - 1, entry);
        K[] kArr = this.keys;
        int i = this.size;
        kArr[i - 1] = null;
        this.values[i - 1] = null;
        this.size = i - 1;
        this.modCount++;
    }

    void removeEntryKeyHashKnown(int entry, int keyHash) {
        removeEntry(entry, keyHash, com.google.common.collect.Hashing.smearedHash(this.values[entry]));
    }

    void removeEntryValueHashKnown(int entry, int valueHash) {
        removeEntry(entry, com.google.common.collect.Hashing.smearedHash(this.keys[entry]), valueHash);
    }

    private void moveEntryToIndex(int src, int dest) {
        if (src == dest) {
            return;
        }
        int predecessor = this.prevInInsertionOrder[src];
        int successor = this.nextInInsertionOrder[src];
        setSucceeds(predecessor, dest);
        setSucceeds(dest, successor);
        K[] kArr = this.keys;
        K key = kArr[src];
        V[] vArr = this.values;
        V value = vArr[src];
        kArr[dest] = key;
        vArr[dest] = value;
        int keyHash = com.google.common.collect.Hashing.smearedHash(key);
        int keyBucket = bucket(keyHash);
        int[] iArr = this.hashTableKToV;
        if (iArr[keyBucket] == src) {
            iArr[keyBucket] = dest;
        } else {
            int prevInBucket = iArr[keyBucket];
            int entryInBucket = this.nextInBucketKToV[prevInBucket];
            while (entryInBucket != src) {
                prevInBucket = entryInBucket;
                entryInBucket = this.nextInBucketKToV[entryInBucket];
            }
            this.nextInBucketKToV[prevInBucket] = dest;
        }
        int[] iArr2 = this.nextInBucketKToV;
        iArr2[dest] = iArr2[src];
        iArr2[src] = -1;
        int valueHash = com.google.common.collect.Hashing.smearedHash(value);
        int valueBucket = bucket(valueHash);
        int[] iArr3 = this.hashTableVToK;
        if (iArr3[valueBucket] == src) {
            iArr3[valueBucket] = dest;
        } else {
            int prevInBucket2 = iArr3[valueBucket];
            int entryInBucket2 = this.nextInBucketVToK[prevInBucket2];
            while (entryInBucket2 != src) {
                prevInBucket2 = entryInBucket2;
                entryInBucket2 = this.nextInBucketVToK[entryInBucket2];
            }
            this.nextInBucketVToK[prevInBucket2] = dest;
        }
        int[] iArr4 = this.nextInBucketVToK;
        iArr4[dest] = iArr4[src];
        iArr4[src] = -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        java.util.Arrays.fill(this.keys, 0, this.size, (java.lang.Object) null);
        java.util.Arrays.fill(this.values, 0, this.size, (java.lang.Object) null);
        java.util.Arrays.fill(this.hashTableKToV, -1);
        java.util.Arrays.fill(this.hashTableVToK, -1);
        java.util.Arrays.fill(this.nextInBucketKToV, 0, this.size, -1);
        java.util.Arrays.fill(this.nextInBucketVToK, 0, this.size, -1);
        java.util.Arrays.fill(this.prevInInsertionOrder, 0, this.size, -1);
        java.util.Arrays.fill(this.nextInInsertionOrder, 0, this.size, -1);
        this.size = 0;
        this.firstInInsertionOrder = -2;
        this.lastInInsertionOrder = -2;
        this.modCount++;
    }

    static abstract class View<K, V, T> extends java.util.AbstractSet<T> {
        final com.google.common.collect.HashBiMap<K, V> biMap;

        abstract T forEntry(int i);

        View(com.google.common.collect.HashBiMap<K, V> biMap) {
            this.biMap = biMap;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public java.util.Iterator<T> iterator() {
            return new java.util.Iterator<T>() { // from class: com.google.common.collect.HashBiMap.View.1
                private int expectedModCount;
                private int index;
                private int indexToRemove = -1;
                private int remaining;

                {
                    this.index = ((com.google.common.collect.HashBiMap) com.google.common.collect.HashBiMap.View.this.biMap).firstInInsertionOrder;
                    this.expectedModCount = com.google.common.collect.HashBiMap.View.this.biMap.modCount;
                    this.remaining = com.google.common.collect.HashBiMap.View.this.biMap.size;
                }

                private void checkForComodification() {
                    if (com.google.common.collect.HashBiMap.View.this.biMap.modCount != this.expectedModCount) {
                        throw new java.util.ConcurrentModificationException();
                    }
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    checkForComodification();
                    return this.index != -2 && this.remaining > 0;
                }

                @Override // java.util.Iterator
                public T next() {
                    if (!hasNext()) {
                        throw new java.util.NoSuchElementException();
                    }
                    T t = (T) com.google.common.collect.HashBiMap.View.this.forEntry(this.index);
                    this.indexToRemove = this.index;
                    this.index = ((com.google.common.collect.HashBiMap) com.google.common.collect.HashBiMap.View.this.biMap).nextInInsertionOrder[this.index];
                    this.remaining--;
                    return t;
                }

                @Override // java.util.Iterator
                public void remove() {
                    checkForComodification();
                    com.google.common.collect.CollectPreconditions.checkRemove(this.indexToRemove != -1);
                    com.google.common.collect.HashBiMap.View.this.biMap.removeEntry(this.indexToRemove);
                    if (this.index == com.google.common.collect.HashBiMap.View.this.biMap.size) {
                        this.index = this.indexToRemove;
                    }
                    this.indexToRemove = -1;
                    this.expectedModCount = com.google.common.collect.HashBiMap.View.this.biMap.modCount;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.biMap.size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.biMap.clear();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public java.util.Set<K> keySet() {
        java.util.Set<K> result = this.keySet;
        if (result != null) {
            return result;
        }
        com.google.common.collect.HashBiMap.KeySet keySet = new com.google.common.collect.HashBiMap.KeySet();
        this.keySet = keySet;
        return keySet;
    }

    final class KeySet extends com.google.common.collect.HashBiMap.View<K, V, K> {
        KeySet() {
            super(com.google.common.collect.HashBiMap.this);
        }

        @Override // com.google.common.collect.HashBiMap.View
        K forEntry(int entry) {
            return com.google.common.collect.HashBiMap.this.keys[entry];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
            return com.google.common.collect.HashBiMap.this.containsKey(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
            int oHash = com.google.common.collect.Hashing.smearedHash(o);
            int entry = com.google.common.collect.HashBiMap.this.findEntryByKey(o, oHash);
            if (entry != -1) {
                com.google.common.collect.HashBiMap.this.removeEntryKeyHashKnown(entry, oHash);
                return true;
            }
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public java.util.Set<V> values() {
        java.util.Set<V> result = this.valueSet;
        if (result != null) {
            return result;
        }
        com.google.common.collect.HashBiMap.ValueSet valueSet = new com.google.common.collect.HashBiMap.ValueSet();
        this.valueSet = valueSet;
        return valueSet;
    }

    final class ValueSet extends com.google.common.collect.HashBiMap.View<K, V, V> {
        ValueSet() {
            super(com.google.common.collect.HashBiMap.this);
        }

        @Override // com.google.common.collect.HashBiMap.View
        V forEntry(int entry) {
            return com.google.common.collect.HashBiMap.this.values[entry];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
            return com.google.common.collect.HashBiMap.this.containsValue(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
            int oHash = com.google.common.collect.Hashing.smearedHash(o);
            int entry = com.google.common.collect.HashBiMap.this.findEntryByValue(o, oHash);
            if (entry != -1) {
                com.google.common.collect.HashBiMap.this.removeEntryValueHashKnown(entry, oHash);
                return true;
            }
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public java.util.Set<java.util.Map.Entry<K, V>> entrySet() {
        java.util.Set<java.util.Map.Entry<K, V>> result = this.entrySet;
        if (result != null) {
            return result;
        }
        com.google.common.collect.HashBiMap.EntrySet entrySet = new com.google.common.collect.HashBiMap.EntrySet();
        this.entrySet = entrySet;
        return entrySet;
    }

    final class EntrySet extends com.google.common.collect.HashBiMap.View<K, V, java.util.Map.Entry<K, V>> {
        EntrySet() {
            super(com.google.common.collect.HashBiMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
            if (!(o instanceof java.util.Map.Entry)) {
                return false;
            }
            java.util.Map.Entry<?, ?> e = (java.util.Map.Entry) o;
            java.lang.Object k = e.getKey();
            java.lang.Object v = e.getValue();
            int eIndex = com.google.common.collect.HashBiMap.this.findEntryByKey(k);
            return eIndex != -1 && com.google.common.base.Objects.equal(v, com.google.common.collect.HashBiMap.this.values[eIndex]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
            if (o instanceof java.util.Map.Entry) {
                java.util.Map.Entry<?, ?> e = (java.util.Map.Entry) o;
                java.lang.Object k = e.getKey();
                java.lang.Object v = e.getValue();
                int kHash = com.google.common.collect.Hashing.smearedHash(k);
                int eIndex = com.google.common.collect.HashBiMap.this.findEntryByKey(k, kHash);
                if (eIndex != -1 && com.google.common.base.Objects.equal(v, com.google.common.collect.HashBiMap.this.values[eIndex])) {
                    com.google.common.collect.HashBiMap.this.removeEntryKeyHashKnown(eIndex, kHash);
                    return true;
                }
                return false;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.HashBiMap.View
        public java.util.Map.Entry<K, V> forEntry(int entry) {
            return new com.google.common.collect.HashBiMap.EntryForKey(entry);
        }
    }

    final class EntryForKey extends com.google.common.collect.AbstractMapEntry<K, V> {
        int index;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        final K key;

        EntryForKey(int index) {
            this.key = com.google.common.collect.HashBiMap.this.keys[index];
            this.index = index;
        }

        void updateIndex() {
            int i = this.index;
            if (i == -1 || i > com.google.common.collect.HashBiMap.this.size || !com.google.common.base.Objects.equal(com.google.common.collect.HashBiMap.this.keys[this.index], this.key)) {
                this.index = com.google.common.collect.HashBiMap.this.findEntryByKey(this.key);
            }
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public K getKey() {
            return this.key;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        public V getValue() {
            updateIndex();
            if (this.index == -1) {
                return null;
            }
            return com.google.common.collect.HashBiMap.this.values[this.index];
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public V setValue(V v) {
            updateIndex();
            if (this.index == -1) {
                return (V) com.google.common.collect.HashBiMap.this.put(this.key, v);
            }
            V v2 = com.google.common.collect.HashBiMap.this.values[this.index];
            if (!com.google.common.base.Objects.equal(v2, v)) {
                com.google.common.collect.HashBiMap.this.replaceValueInEntry(this.index, v, false);
                return v2;
            }
            return v;
        }
    }

    @Override // com.google.common.collect.BiMap
    public com.google.common.collect.BiMap<V, K> inverse() {
        com.google.common.collect.BiMap<V, K> result = this.inverse;
        if (result != null) {
            return result;
        }
        com.google.common.collect.HashBiMap.Inverse inverse = new com.google.common.collect.HashBiMap.Inverse(this);
        this.inverse = inverse;
        return inverse;
    }

    static class Inverse<K, V> extends java.util.AbstractMap<V, K> implements com.google.common.collect.BiMap<V, K>, java.io.Serializable {
        private final com.google.common.collect.HashBiMap<K, V> forward;
        private transient java.util.Set<java.util.Map.Entry<V, K>> inverseEntrySet;

        Inverse(com.google.common.collect.HashBiMap<K, V> forward) {
            this.forward = forward;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.forward.size;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
            return this.forward.containsValue(key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        public K get(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
            return this.forward.getInverse(key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsValue(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object value) {
            return this.forward.containsKey(value);
        }

        @Override // java.util.AbstractMap, java.util.Map, com.google.common.collect.BiMap
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        public K put(@org.checkerframework.checker.nullness.compatqual.NullableDecl V value, @org.checkerframework.checker.nullness.compatqual.NullableDecl K key) {
            return this.forward.putInverse(value, key, false);
        }

        @Override // com.google.common.collect.BiMap
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        public K forcePut(@org.checkerframework.checker.nullness.compatqual.NullableDecl V value, @org.checkerframework.checker.nullness.compatqual.NullableDecl K key) {
            return this.forward.putInverse(value, key, true);
        }

        @Override // com.google.common.collect.BiMap
        public com.google.common.collect.BiMap<K, V> inverse() {
            return this.forward;
        }

        @Override // java.util.AbstractMap, java.util.Map
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        public K remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object value) {
            return this.forward.removeInverse(value);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.forward.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public java.util.Set<V> keySet() {
            return this.forward.values();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public java.util.Set<K> values() {
            return this.forward.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public java.util.Set<java.util.Map.Entry<V, K>> entrySet() {
            java.util.Set<java.util.Map.Entry<V, K>> result = this.inverseEntrySet;
            if (result != null) {
                return result;
            }
            com.google.common.collect.HashBiMap.InverseEntrySet inverseEntrySet = new com.google.common.collect.HashBiMap.InverseEntrySet(this.forward);
            this.inverseEntrySet = inverseEntrySet;
            return inverseEntrySet;
        }

        private void readObject(java.io.ObjectInputStream in) throws java.lang.ClassNotFoundException, java.io.IOException {
            in.defaultReadObject();
            ((com.google.common.collect.HashBiMap) this.forward).inverse = this;
        }
    }

    static class InverseEntrySet<K, V> extends com.google.common.collect.HashBiMap.View<K, V, java.util.Map.Entry<V, K>> {
        InverseEntrySet(com.google.common.collect.HashBiMap<K, V> biMap) {
            super(biMap);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
            if (!(o instanceof java.util.Map.Entry)) {
                return false;
            }
            java.util.Map.Entry<?, ?> e = (java.util.Map.Entry) o;
            java.lang.Object v = e.getKey();
            java.lang.Object k = e.getValue();
            int eIndex = this.biMap.findEntryByValue(v);
            return eIndex != -1 && com.google.common.base.Objects.equal(this.biMap.keys[eIndex], k);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(java.lang.Object o) {
            if (o instanceof java.util.Map.Entry) {
                java.util.Map.Entry<?, ?> e = (java.util.Map.Entry) o;
                java.lang.Object v = e.getKey();
                java.lang.Object k = e.getValue();
                int vHash = com.google.common.collect.Hashing.smearedHash(v);
                int eIndex = this.biMap.findEntryByValue(v, vHash);
                if (eIndex != -1 && com.google.common.base.Objects.equal(this.biMap.keys[eIndex], k)) {
                    this.biMap.removeEntryValueHashKnown(eIndex, vHash);
                    return true;
                }
                return false;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.HashBiMap.View
        public java.util.Map.Entry<V, K> forEntry(int entry) {
            return new com.google.common.collect.HashBiMap.EntryForValue(this.biMap, entry);
        }
    }

    static final class EntryForValue<K, V> extends com.google.common.collect.AbstractMapEntry<V, K> {
        final com.google.common.collect.HashBiMap<K, V> biMap;
        int index;
        final V value;

        EntryForValue(com.google.common.collect.HashBiMap<K, V> biMap, int index) {
            this.biMap = biMap;
            this.value = biMap.values[index];
            this.index = index;
        }

        private void updateIndex() {
            int i = this.index;
            if (i == -1 || i > this.biMap.size || !com.google.common.base.Objects.equal(this.value, this.biMap.values[this.index])) {
                this.index = this.biMap.findEntryByValue(this.value);
            }
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public V getKey() {
            return this.value;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public K getValue() {
            updateIndex();
            if (this.index == -1) {
                return null;
            }
            return this.biMap.keys[this.index];
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public K setValue(K key) {
            updateIndex();
            if (this.index == -1) {
                return this.biMap.putInverse(this.value, key, false);
            }
            K oldKey = this.biMap.keys[this.index];
            if (!com.google.common.base.Objects.equal(oldKey, key)) {
                this.biMap.replaceKeyInEntry(this.index, key, false);
                return oldKey;
            }
            return key;
        }
    }

    private void writeObject(java.io.ObjectOutputStream stream) throws java.io.IOException {
        stream.defaultWriteObject();
        com.google.common.collect.Serialization.writeMap(this, stream);
    }

    private void readObject(java.io.ObjectInputStream stream) throws java.lang.ClassNotFoundException, java.io.IOException {
        stream.defaultReadObject();
        int size = com.google.common.collect.Serialization.readCount(stream);
        init(16);
        com.google.common.collect.Serialization.populateMap(this, stream, size);
    }
}
