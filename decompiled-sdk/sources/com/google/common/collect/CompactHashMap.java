package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class CompactHashMap<K, V> extends java.util.AbstractMap<K, V> implements java.io.Serializable {
    static final double HASH_FLOODING_FPP = 0.001d;
    private static final int MAX_HASH_BUCKET_LENGTH = 9;
    private static final java.lang.Object NOT_FOUND = new java.lang.Object();

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    transient int[] entries;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private transient java.util.Set<java.util.Map.Entry<K, V>> entrySetView;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private transient java.util.Set<K> keySetView;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    transient java.lang.Object[] keys;
    private transient int metadata;
    private transient int size;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private transient java.lang.Object table;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    transient java.lang.Object[] values;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private transient java.util.Collection<V> valuesView;

    static /* synthetic */ int access$710(com.google.common.collect.CompactHashMap x0) {
        int i = x0.size;
        x0.size = i - 1;
        return i;
    }

    public static <K, V> com.google.common.collect.CompactHashMap<K, V> create() {
        return new com.google.common.collect.CompactHashMap<>();
    }

    public static <K, V> com.google.common.collect.CompactHashMap<K, V> createWithExpectedSize(int expectedSize) {
        return new com.google.common.collect.CompactHashMap<>(expectedSize);
    }

    CompactHashMap() {
        init(3);
    }

    CompactHashMap(int expectedSize) {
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
        this.keys = new java.lang.Object[expectedSize];
        this.values = new java.lang.Object[expectedSize];
        return expectedSize;
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    java.util.Map<K, V> delegateOrNull() {
        java.lang.Object obj = this.table;
        if (obj instanceof java.util.Map) {
            return (java.util.Map) obj;
        }
        return null;
    }

    java.util.Map<K, V> createHashFloodingResistantDelegate(int tableSize) {
        return new java.util.LinkedHashMap(tableSize, 1.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    java.util.Map<K, V> convertToHashFloodingResistantImplementation() {
        java.util.Map<K, V> mapCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(hashTableMask() + 1);
        int iFirstEntryIndex = firstEntryIndex();
        while (iFirstEntryIndex >= 0) {
            mapCreateHashFloodingResistantDelegate.put(this.keys[iFirstEntryIndex], this.values[iFirstEntryIndex]);
            iFirstEntryIndex = getSuccessor(iFirstEntryIndex);
        }
        this.table = mapCreateHashFloodingResistantDelegate;
        this.entries = null;
        this.keys = null;
        this.values = null;
        incrementModCount();
        return mapCreateHashFloodingResistantDelegate;
    }

    private void setHashTableMask(int mask) {
        int hashTableBits = 32 - java.lang.Integer.numberOfLeadingZeros(mask);
        this.metadata = com.google.common.collect.CompactHashing.maskCombine(this.metadata, hashTableBits, 31);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int hashTableMask() {
        return (1 << (this.metadata & 31)) - 1;
    }

    void incrementModCount() {
        this.metadata += 32;
    }

    void accessEntry(int index) {
    }

    @Override // java.util.AbstractMap, java.util.Map
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public V put(@org.checkerframework.checker.nullness.compatqual.NullableDecl K k, @org.checkerframework.checker.nullness.compatqual.NullableDecl V v) {
        int iResizeTable;
        if (needsAllocArrays()) {
            allocArrays();
        }
        java.util.Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.put(k, v);
        }
        int[] iArr = this.entries;
        java.lang.Object[] objArr = this.keys;
        java.lang.Object[] objArr2 = this.values;
        int i = this.size;
        int i2 = i + 1;
        int iSmearedHash = com.google.common.collect.Hashing.smearedHash(k);
        int iHashTableMask = hashTableMask();
        int i3 = iSmearedHash & iHashTableMask;
        int iTableGet = com.google.common.collect.CompactHashing.tableGet(this.table, i3);
        if (iTableGet == 0) {
            if (i2 > iHashTableMask) {
                iResizeTable = resizeTable(iHashTableMask, com.google.common.collect.CompactHashing.newCapacity(iHashTableMask), iSmearedHash, i);
            } else {
                com.google.common.collect.CompactHashing.tableSet(this.table, i3, i + 1);
                iResizeTable = iHashTableMask;
            }
        } else {
            int hashPrefix = com.google.common.collect.CompactHashing.getHashPrefix(iSmearedHash, iHashTableMask);
            int i4 = 0;
            while (true) {
                int i5 = iTableGet - 1;
                int i6 = iArr[i5];
                int i7 = i3;
                if (com.google.common.collect.CompactHashing.getHashPrefix(i6, iHashTableMask) == hashPrefix && com.google.common.base.Objects.equal(k, objArr[i5])) {
                    V v2 = (V) objArr2[i5];
                    objArr2[i5] = v;
                    accessEntry(i5);
                    return v2;
                }
                int next = com.google.common.collect.CompactHashing.getNext(i6, iHashTableMask);
                i4++;
                if (next != 0) {
                    iTableGet = next;
                    i3 = i7;
                } else {
                    if (i4 >= 9) {
                        return convertToHashFloodingResistantImplementation().put(k, v);
                    }
                    if (i2 > iHashTableMask) {
                        iResizeTable = resizeTable(iHashTableMask, com.google.common.collect.CompactHashing.newCapacity(iHashTableMask), iSmearedHash, i);
                    } else {
                        iArr[i5] = com.google.common.collect.CompactHashing.maskCombine(i6, i + 1, iHashTableMask);
                        iResizeTable = iHashTableMask;
                    }
                }
            }
        }
        resizeMeMaybe(i2);
        insertEntry(i, k, v, iSmearedHash, iResizeTable);
        this.size = i2;
        incrementModCount();
        return null;
    }

    void insertEntry(int entryIndex, @org.checkerframework.checker.nullness.compatqual.NullableDecl K key, @org.checkerframework.checker.nullness.compatqual.NullableDecl V value, int hash, int mask) {
        this.entries[entryIndex] = com.google.common.collect.CompactHashing.maskCombine(hash, 0, mask);
        this.keys[entryIndex] = key;
        this.values[entryIndex] = value;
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
        this.keys = java.util.Arrays.copyOf(this.keys, newCapacity);
        this.values = java.util.Arrays.copyOf(this.values, newCapacity);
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

    /* JADX INFO: Access modifiers changed from: private */
    public int indexOf(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
        if (needsAllocArrays()) {
            return -1;
        }
        int hash = com.google.common.collect.Hashing.smearedHash(key);
        int mask = hashTableMask();
        int next = com.google.common.collect.CompactHashing.tableGet(this.table, hash & mask);
        if (next == 0) {
            return -1;
        }
        int hashPrefix = com.google.common.collect.CompactHashing.getHashPrefix(hash, mask);
        do {
            int entryIndex = next - 1;
            int entry = this.entries[entryIndex];
            if (com.google.common.collect.CompactHashing.getHashPrefix(entry, mask) == hashPrefix && com.google.common.base.Objects.equal(key, this.keys[entryIndex])) {
                return entryIndex;
            }
            next = com.google.common.collect.CompactHashing.getNext(entry, mask);
        } while (next != 0);
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
        java.util.Map<K, V> delegate = delegateOrNull();
        return delegate != null ? delegate.containsKey(key) : indexOf(key) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        java.util.Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.get(obj);
        }
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return null;
        }
        accessEntry(iIndexOf);
        return (V) this.values[iIndexOf];
    }

    @Override // java.util.AbstractMap, java.util.Map
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public V remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        java.util.Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.remove(obj);
        }
        V v = (V) removeHelper(obj);
        if (v == NOT_FOUND) {
            return null;
        }
        return v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public java.lang.Object removeHelper(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
        if (needsAllocArrays()) {
            return NOT_FOUND;
        }
        int mask = hashTableMask();
        int index = com.google.common.collect.CompactHashing.remove(key, null, mask, this.table, this.entries, this.keys, null);
        if (index == -1) {
            return NOT_FOUND;
        }
        java.lang.Object oldValue = this.values[index];
        moveLastEntry(index, mask);
        this.size--;
        incrementModCount();
        return oldValue;
    }

    void moveLastEntry(int dstIndex, int mask) {
        int entryIndex;
        int entry;
        int srcIndex = size() - 1;
        if (dstIndex < srcIndex) {
            java.lang.Object[] objArr = this.keys;
            java.lang.Object key = objArr[srcIndex];
            objArr[dstIndex] = key;
            java.lang.Object[] objArr2 = this.values;
            objArr2[dstIndex] = objArr2[srcIndex];
            objArr[srcIndex] = null;
            objArr2[srcIndex] = null;
            int[] iArr = this.entries;
            iArr[dstIndex] = iArr[srcIndex];
            iArr[srcIndex] = 0;
            int tableIndex = com.google.common.collect.Hashing.smearedHash(key) & mask;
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
        this.keys[dstIndex] = null;
        this.values[dstIndex] = null;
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

    private abstract class Itr<T> implements java.util.Iterator<T> {
        int currentIndex;
        int expectedMetadata;
        int indexToRemove;

        abstract T getOutput(int i);

        private Itr() {
            this.expectedMetadata = com.google.common.collect.CompactHashMap.this.metadata;
            this.currentIndex = com.google.common.collect.CompactHashMap.this.firstEntryIndex();
            this.indexToRemove = -1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.currentIndex >= 0;
        }

        @Override // java.util.Iterator
        public T next() {
            checkForConcurrentModification();
            if (!hasNext()) {
                throw new java.util.NoSuchElementException();
            }
            int i = this.currentIndex;
            this.indexToRemove = i;
            T result = getOutput(i);
            this.currentIndex = com.google.common.collect.CompactHashMap.this.getSuccessor(this.currentIndex);
            return result;
        }

        @Override // java.util.Iterator
        public void remove() {
            checkForConcurrentModification();
            com.google.common.collect.CollectPreconditions.checkRemove(this.indexToRemove >= 0);
            incrementExpectedModCount();
            com.google.common.collect.CompactHashMap compactHashMap = com.google.common.collect.CompactHashMap.this;
            compactHashMap.remove(compactHashMap.keys[this.indexToRemove]);
            this.currentIndex = com.google.common.collect.CompactHashMap.this.adjustAfterRemove(this.currentIndex, this.indexToRemove);
            this.indexToRemove = -1;
        }

        void incrementExpectedModCount() {
            this.expectedMetadata += 32;
        }

        private void checkForConcurrentModification() {
            if (com.google.common.collect.CompactHashMap.this.metadata != this.expectedMetadata) {
                throw new java.util.ConcurrentModificationException();
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public java.util.Set<K> keySet() {
        java.util.Set<K> set = this.keySetView;
        if (set != null) {
            return set;
        }
        java.util.Set<K> setCreateKeySet = createKeySet();
        this.keySetView = setCreateKeySet;
        return setCreateKeySet;
    }

    java.util.Set<K> createKeySet() {
        return new com.google.common.collect.CompactHashMap.KeySetView();
    }

    class KeySetView extends java.util.AbstractSet<K> {
        KeySetView() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return com.google.common.collect.CompactHashMap.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(java.lang.Object o) {
            return com.google.common.collect.CompactHashMap.this.containsKey(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
            java.util.Map<K, V> delegate = com.google.common.collect.CompactHashMap.this.delegateOrNull();
            if (delegate != null) {
                return delegate.keySet().remove(o);
            }
            return com.google.common.collect.CompactHashMap.this.removeHelper(o) != com.google.common.collect.CompactHashMap.NOT_FOUND;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public java.util.Iterator<K> iterator() {
            return com.google.common.collect.CompactHashMap.this.keySetIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            com.google.common.collect.CompactHashMap.this.clear();
        }
    }

    java.util.Iterator<K> keySetIterator() {
        java.util.Map<K, V> delegate = delegateOrNull();
        if (delegate != null) {
            return delegate.keySet().iterator();
        }
        return new com.google.common.collect.CompactHashMap<K, V>.Itr<K>() { // from class: com.google.common.collect.CompactHashMap.1
            @Override // com.google.common.collect.CompactHashMap.Itr
            K getOutput(int i) {
                return (K) com.google.common.collect.CompactHashMap.this.keys[i];
            }
        };
    }

    @Override // java.util.AbstractMap, java.util.Map
    public java.util.Set<java.util.Map.Entry<K, V>> entrySet() {
        java.util.Set<java.util.Map.Entry<K, V>> set = this.entrySetView;
        if (set != null) {
            return set;
        }
        java.util.Set<java.util.Map.Entry<K, V>> setCreateEntrySet = createEntrySet();
        this.entrySetView = setCreateEntrySet;
        return setCreateEntrySet;
    }

    java.util.Set<java.util.Map.Entry<K, V>> createEntrySet() {
        return new com.google.common.collect.CompactHashMap.EntrySetView();
    }

    class EntrySetView extends java.util.AbstractSet<java.util.Map.Entry<K, V>> {
        EntrySetView() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return com.google.common.collect.CompactHashMap.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            com.google.common.collect.CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public java.util.Iterator<java.util.Map.Entry<K, V>> iterator() {
            return com.google.common.collect.CompactHashMap.this.entrySetIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
            java.util.Map<K, V> delegate = com.google.common.collect.CompactHashMap.this.delegateOrNull();
            if (delegate != null) {
                return delegate.entrySet().contains(o);
            }
            if (!(o instanceof java.util.Map.Entry)) {
                return false;
            }
            java.util.Map.Entry<?, ?> entry = (java.util.Map.Entry) o;
            int index = com.google.common.collect.CompactHashMap.this.indexOf(entry.getKey());
            return index != -1 && com.google.common.base.Objects.equal(com.google.common.collect.CompactHashMap.this.values[index], entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
            java.util.Map<K, V> delegate = com.google.common.collect.CompactHashMap.this.delegateOrNull();
            if (delegate != null) {
                return delegate.entrySet().remove(o);
            }
            if (!(o instanceof java.util.Map.Entry)) {
                return false;
            }
            java.util.Map.Entry<?, ?> entry = (java.util.Map.Entry) o;
            if (com.google.common.collect.CompactHashMap.this.needsAllocArrays()) {
                return false;
            }
            int mask = com.google.common.collect.CompactHashMap.this.hashTableMask();
            int index = com.google.common.collect.CompactHashing.remove(entry.getKey(), entry.getValue(), mask, com.google.common.collect.CompactHashMap.this.table, com.google.common.collect.CompactHashMap.this.entries, com.google.common.collect.CompactHashMap.this.keys, com.google.common.collect.CompactHashMap.this.values);
            if (index == -1) {
                return false;
            }
            com.google.common.collect.CompactHashMap.this.moveLastEntry(index, mask);
            com.google.common.collect.CompactHashMap.access$710(com.google.common.collect.CompactHashMap.this);
            com.google.common.collect.CompactHashMap.this.incrementModCount();
            return true;
        }
    }

    java.util.Iterator<java.util.Map.Entry<K, V>> entrySetIterator() {
        java.util.Map<K, V> delegate = delegateOrNull();
        if (delegate != null) {
            return delegate.entrySet().iterator();
        }
        return new com.google.common.collect.CompactHashMap<K, V>.Itr<java.util.Map.Entry<K, V>>() { // from class: com.google.common.collect.CompactHashMap.2
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.CompactHashMap.Itr
            public java.util.Map.Entry<K, V> getOutput(int entry) {
                return new com.google.common.collect.CompactHashMap.MapEntry(entry);
            }
        };
    }

    final class MapEntry extends com.google.common.collect.AbstractMapEntry<K, V> {

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        private final K key;
        private int lastKnownIndex;

        MapEntry(int i) {
            this.key = (K) com.google.common.collect.CompactHashMap.this.keys[i];
            this.lastKnownIndex = i;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        public K getKey() {
            return this.key;
        }

        private void updateLastKnownIndex() {
            int i = this.lastKnownIndex;
            if (i == -1 || i >= com.google.common.collect.CompactHashMap.this.size() || !com.google.common.base.Objects.equal(this.key, com.google.common.collect.CompactHashMap.this.keys[this.lastKnownIndex])) {
                this.lastKnownIndex = com.google.common.collect.CompactHashMap.this.indexOf(this.key);
            }
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        public V getValue() {
            java.util.Map<K, V> mapDelegateOrNull = com.google.common.collect.CompactHashMap.this.delegateOrNull();
            if (mapDelegateOrNull != null) {
                return mapDelegateOrNull.get(this.key);
            }
            updateLastKnownIndex();
            if (this.lastKnownIndex == -1) {
                return null;
            }
            return (V) com.google.common.collect.CompactHashMap.this.values[this.lastKnownIndex];
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public V setValue(V v) {
            java.util.Map<K, V> mapDelegateOrNull = com.google.common.collect.CompactHashMap.this.delegateOrNull();
            if (mapDelegateOrNull != null) {
                return mapDelegateOrNull.put(this.key, v);
            }
            updateLastKnownIndex();
            if (this.lastKnownIndex == -1) {
                com.google.common.collect.CompactHashMap.this.put(this.key, v);
                return null;
            }
            V v2 = (V) com.google.common.collect.CompactHashMap.this.values[this.lastKnownIndex];
            com.google.common.collect.CompactHashMap.this.values[this.lastKnownIndex] = v;
            return v2;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        java.util.Map<K, V> delegate = delegateOrNull();
        return delegate != null ? delegate.size() : this.size;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object value) {
        java.util.Map<K, V> delegate = delegateOrNull();
        if (delegate != null) {
            return delegate.containsValue(value);
        }
        for (int i = 0; i < this.size; i++) {
            if (com.google.common.base.Objects.equal(value, this.values[i])) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public java.util.Collection<V> values() {
        java.util.Collection<V> collection = this.valuesView;
        if (collection != null) {
            return collection;
        }
        java.util.Collection<V> collectionCreateValues = createValues();
        this.valuesView = collectionCreateValues;
        return collectionCreateValues;
    }

    java.util.Collection<V> createValues() {
        return new com.google.common.collect.CompactHashMap.ValuesView();
    }

    class ValuesView extends java.util.AbstractCollection<V> {
        ValuesView() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return com.google.common.collect.CompactHashMap.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            com.google.common.collect.CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public java.util.Iterator<V> iterator() {
            return com.google.common.collect.CompactHashMap.this.valuesIterator();
        }
    }

    java.util.Iterator<V> valuesIterator() {
        java.util.Map<K, V> delegate = delegateOrNull();
        if (delegate != null) {
            return delegate.values().iterator();
        }
        return new com.google.common.collect.CompactHashMap<K, V>.Itr<V>() { // from class: com.google.common.collect.CompactHashMap.3
            @Override // com.google.common.collect.CompactHashMap.Itr
            V getOutput(int i) {
                return (V) com.google.common.collect.CompactHashMap.this.values[i];
            }
        };
    }

    public void trimToSize() {
        if (needsAllocArrays()) {
            return;
        }
        java.util.Map<K, V> delegate = delegateOrNull();
        if (delegate != null) {
            java.util.Map<K, V> newDelegate = createHashFloodingResistantDelegate(size());
            newDelegate.putAll(delegate);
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

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        incrementModCount();
        java.util.Map<K, V> delegate = delegateOrNull();
        if (delegate == null) {
            java.util.Arrays.fill(this.keys, 0, this.size, (java.lang.Object) null);
            java.util.Arrays.fill(this.values, 0, this.size, (java.lang.Object) null);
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
        java.util.Iterator<java.util.Map.Entry<K, V>> entryIterator = entrySetIterator();
        while (entryIterator.hasNext()) {
            java.util.Map.Entry<K, V> e = entryIterator.next();
            stream.writeObject(e.getKey());
            stream.writeObject(e.getValue());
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
            put(stream.readObject(), stream.readObject());
        }
    }
}
