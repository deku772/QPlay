package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class ImmutableSortedMap<K, V> extends com.google.common.collect.ImmutableSortedMapFauxverideShim<K, V> implements java.util.NavigableMap<K, V> {
    private static final long serialVersionUID = 0;
    private transient com.google.common.collect.ImmutableSortedMap<K, V> descendingMap;
    private final transient com.google.common.collect.RegularImmutableSortedSet<K> keySet;
    private final transient com.google.common.collect.ImmutableList<V> valueList;
    private static final java.util.Comparator<java.lang.Comparable> NATURAL_ORDER = com.google.common.collect.Ordering.natural();
    private static final com.google.common.collect.ImmutableSortedMap<java.lang.Comparable, java.lang.Object> NATURAL_EMPTY_MAP = new com.google.common.collect.ImmutableSortedMap<>(com.google.common.collect.ImmutableSortedSet.emptySet(com.google.common.collect.Ordering.natural()), com.google.common.collect.ImmutableList.of());

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableMap
    public /* bridge */ /* synthetic */ java.util.NavigableMap headMap(java.lang.Object obj, boolean z) {
        return headMap((com.google.common.collect.ImmutableSortedMap<K, V>) obj, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableMap, java.util.SortedMap
    public /* bridge */ /* synthetic */ java.util.SortedMap headMap(java.lang.Object obj) {
        return headMap((com.google.common.collect.ImmutableSortedMap<K, V>) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableMap
    public /* bridge */ /* synthetic */ java.util.NavigableMap subMap(java.lang.Object obj, boolean z, java.lang.Object obj2, boolean z2) {
        return subMap((boolean) obj, z, (boolean) obj2, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableMap
    public /* bridge */ /* synthetic */ java.util.NavigableMap tailMap(java.lang.Object obj, boolean z) {
        return tailMap((com.google.common.collect.ImmutableSortedMap<K, V>) obj, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableMap, java.util.SortedMap
    public /* bridge */ /* synthetic */ java.util.SortedMap tailMap(java.lang.Object obj) {
        return tailMap((com.google.common.collect.ImmutableSortedMap<K, V>) obj);
    }

    static <K, V> com.google.common.collect.ImmutableSortedMap<K, V> emptyMap(java.util.Comparator<? super K> comparator) {
        if (com.google.common.collect.Ordering.natural().equals(comparator)) {
            return of();
        }
        return new com.google.common.collect.ImmutableSortedMap<>(com.google.common.collect.ImmutableSortedSet.emptySet(comparator), com.google.common.collect.ImmutableList.of());
    }

    public static <K, V> com.google.common.collect.ImmutableSortedMap<K, V> of() {
        return (com.google.common.collect.ImmutableSortedMap<K, V>) NATURAL_EMPTY_MAP;
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;)Lcom/google/common/collect/ImmutableSortedMap<TK;TV;>; */
    public static com.google.common.collect.ImmutableSortedMap of(java.lang.Comparable comparable, java.lang.Object obj) {
        return of(com.google.common.collect.Ordering.natural(), comparable, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> com.google.common.collect.ImmutableSortedMap<K, V> of(java.util.Comparator<? super K> comparator, K k1, V v1) {
        return new com.google.common.collect.ImmutableSortedMap<>(new com.google.common.collect.RegularImmutableSortedSet(com.google.common.collect.ImmutableList.of(k1), (java.util.Comparator) com.google.common.base.Preconditions.checkNotNull(comparator)), com.google.common.collect.ImmutableList.of(v1));
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;)Lcom/google/common/collect/ImmutableSortedMap<TK;TV;>; */
    public static com.google.common.collect.ImmutableSortedMap of(java.lang.Comparable comparable, java.lang.Object obj, java.lang.Comparable comparable2, java.lang.Object obj2) {
        return ofEntries(entryOf(comparable, obj), entryOf(comparable2, obj2));
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;TK;TV;)Lcom/google/common/collect/ImmutableSortedMap<TK;TV;>; */
    public static com.google.common.collect.ImmutableSortedMap of(java.lang.Comparable comparable, java.lang.Object obj, java.lang.Comparable comparable2, java.lang.Object obj2, java.lang.Comparable comparable3, java.lang.Object obj3) {
        return ofEntries(entryOf(comparable, obj), entryOf(comparable2, obj2), entryOf(comparable3, obj3));
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;TK;TV;TK;TV;)Lcom/google/common/collect/ImmutableSortedMap<TK;TV;>; */
    public static com.google.common.collect.ImmutableSortedMap of(java.lang.Comparable comparable, java.lang.Object obj, java.lang.Comparable comparable2, java.lang.Object obj2, java.lang.Comparable comparable3, java.lang.Object obj3, java.lang.Comparable comparable4, java.lang.Object obj4) {
        return ofEntries(entryOf(comparable, obj), entryOf(comparable2, obj2), entryOf(comparable3, obj3), entryOf(comparable4, obj4));
    }

    /* JADX WARN: Incorrect types in method signature: <K::Ljava/lang/Comparable<-TK;>;V:Ljava/lang/Object;>(TK;TV;TK;TV;TK;TV;TK;TV;TK;TV;)Lcom/google/common/collect/ImmutableSortedMap<TK;TV;>; */
    public static com.google.common.collect.ImmutableSortedMap of(java.lang.Comparable comparable, java.lang.Object obj, java.lang.Comparable comparable2, java.lang.Object obj2, java.lang.Comparable comparable3, java.lang.Object obj3, java.lang.Comparable comparable4, java.lang.Object obj4, java.lang.Comparable comparable5, java.lang.Object obj5) {
        return ofEntries(entryOf(comparable, obj), entryOf(comparable2, obj2), entryOf(comparable3, obj3), entryOf(comparable4, obj4), entryOf(comparable5, obj5));
    }

    private static <K extends java.lang.Comparable<? super K>, V> com.google.common.collect.ImmutableSortedMap<K, V> ofEntries(java.util.Map.Entry<K, V>... entries) {
        return fromEntries(com.google.common.collect.Ordering.natural(), false, entries, entries.length);
    }

    public static <K, V> com.google.common.collect.ImmutableSortedMap<K, V> copyOf(java.util.Map<? extends K, ? extends V> map) {
        com.google.common.collect.Ordering<K> naturalOrder = (com.google.common.collect.Ordering) NATURAL_ORDER;
        return copyOfInternal(map, naturalOrder);
    }

    public static <K, V> com.google.common.collect.ImmutableSortedMap<K, V> copyOf(java.util.Map<? extends K, ? extends V> map, java.util.Comparator<? super K> comparator) {
        return copyOfInternal(map, (java.util.Comparator) com.google.common.base.Preconditions.checkNotNull(comparator));
    }

    public static <K, V> com.google.common.collect.ImmutableSortedMap<K, V> copyOf(java.lang.Iterable<? extends java.util.Map.Entry<? extends K, ? extends V>> entries) {
        com.google.common.collect.Ordering<K> naturalOrder = (com.google.common.collect.Ordering) NATURAL_ORDER;
        return copyOf(entries, naturalOrder);
    }

    public static <K, V> com.google.common.collect.ImmutableSortedMap<K, V> copyOf(java.lang.Iterable<? extends java.util.Map.Entry<? extends K, ? extends V>> entries, java.util.Comparator<? super K> comparator) {
        return fromEntries((java.util.Comparator) com.google.common.base.Preconditions.checkNotNull(comparator), false, entries);
    }

    public static <K, V> com.google.common.collect.ImmutableSortedMap<K, V> copyOfSorted(java.util.SortedMap<K, ? extends V> map) {
        java.util.Comparator<? super K> comparator = map.comparator();
        if (comparator == null) {
            comparator = NATURAL_ORDER;
        }
        if (map instanceof com.google.common.collect.ImmutableSortedMap) {
            com.google.common.collect.ImmutableSortedMap<K, V> kvMap = (com.google.common.collect.ImmutableSortedMap) map;
            if (!kvMap.isPartialView()) {
                return kvMap;
            }
        }
        return fromEntries(comparator, true, map.entrySet());
    }

    private static <K, V> com.google.common.collect.ImmutableSortedMap<K, V> copyOfInternal(java.util.Map<? extends K, ? extends V> map, java.util.Comparator<? super K> comparator) {
        boolean sameComparator = false;
        if (map instanceof java.util.SortedMap) {
            java.util.SortedMap<?, ?> sortedMap = (java.util.SortedMap) map;
            java.util.Comparator<?> comparator2 = sortedMap.comparator();
            sameComparator = comparator2 == null ? comparator == NATURAL_ORDER : comparator.equals(comparator2);
        }
        if (sameComparator && (map instanceof com.google.common.collect.ImmutableSortedMap)) {
            com.google.common.collect.ImmutableSortedMap<K, V> kvMap = (com.google.common.collect.ImmutableSortedMap) map;
            if (!kvMap.isPartialView()) {
                return kvMap;
            }
        }
        return fromEntries(comparator, sameComparator, map.entrySet());
    }

    private static <K, V> com.google.common.collect.ImmutableSortedMap<K, V> fromEntries(java.util.Comparator<? super K> comparator, boolean sameComparator, java.lang.Iterable<? extends java.util.Map.Entry<? extends K, ? extends V>> entries) {
        java.util.Map.Entry<K, V>[] entryArray = (java.util.Map.Entry[]) com.google.common.collect.Iterables.toArray(entries, EMPTY_ENTRY_ARRAY);
        return fromEntries(comparator, sameComparator, entryArray, entryArray.length);
    }

    private static <K, V> com.google.common.collect.ImmutableSortedMap<K, V> fromEntries(final java.util.Comparator<? super K> comparator, boolean sameComparator, java.util.Map.Entry<K, V>[] entryArray, int size) {
        if (size == 0) {
            return emptyMap(comparator);
        }
        if (size == 1) {
            return of(comparator, entryArray[0].getKey(), entryArray[0].getValue());
        }
        java.lang.Object[] keys = new java.lang.Object[size];
        java.lang.Object[] values = new java.lang.Object[size];
        if (sameComparator) {
            for (int i = 0; i < size; i++) {
                java.lang.Object key = entryArray[i].getKey();
                java.lang.Object value = entryArray[i].getValue();
                com.google.common.collect.CollectPreconditions.checkEntryNotNull(key, value);
                keys[i] = key;
                values[i] = value;
            }
        } else {
            java.util.Arrays.sort(entryArray, 0, size, new java.util.Comparator<java.util.Map.Entry<K, V>>() { // from class: com.google.common.collect.ImmutableSortedMap.1
                @Override // java.util.Comparator
                public int compare(java.util.Map.Entry<K, V> e1, java.util.Map.Entry<K, V> e2) {
                    return comparator.compare(e1.getKey(), e2.getKey());
                }
            });
            java.lang.Object key2 = entryArray[0].getKey();
            keys[0] = key2;
            values[0] = entryArray[0].getValue();
            com.google.common.collect.CollectPreconditions.checkEntryNotNull(keys[0], values[0]);
            for (int i2 = 1; i2 < size; i2++) {
                java.lang.Object key3 = entryArray[i2].getKey();
                V value2 = entryArray[i2].getValue();
                com.google.common.collect.CollectPreconditions.checkEntryNotNull(key3, value2);
                keys[i2] = key3;
                values[i2] = value2;
                checkNoConflict(comparator.compare(key2, key3) != 0, "key", entryArray[i2 - 1], entryArray[i2]);
                key2 = key3;
            }
        }
        return new com.google.common.collect.ImmutableSortedMap<>(new com.google.common.collect.RegularImmutableSortedSet(com.google.common.collect.ImmutableList.asImmutableList(keys), comparator), com.google.common.collect.ImmutableList.asImmutableList(values));
    }

    public static <K extends java.lang.Comparable<?>, V> com.google.common.collect.ImmutableSortedMap.Builder<K, V> naturalOrder() {
        return new com.google.common.collect.ImmutableSortedMap.Builder<>(com.google.common.collect.Ordering.natural());
    }

    public static <K, V> com.google.common.collect.ImmutableSortedMap.Builder<K, V> orderedBy(java.util.Comparator<K> comparator) {
        return new com.google.common.collect.ImmutableSortedMap.Builder<>(comparator);
    }

    public static <K extends java.lang.Comparable<?>, V> com.google.common.collect.ImmutableSortedMap.Builder<K, V> reverseOrder() {
        return new com.google.common.collect.ImmutableSortedMap.Builder<>(com.google.common.collect.Ordering.natural().reverse());
    }

    public static class Builder<K, V> extends com.google.common.collect.ImmutableMap.Builder<K, V> {
        private final java.util.Comparator<? super K> comparator;
        private transient java.lang.Object[] keys;
        private transient java.lang.Object[] values;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableMap.Builder
        public /* bridge */ /* synthetic */ com.google.common.collect.ImmutableMap.Builder put(java.lang.Object obj, java.lang.Object obj2) {
            return put((com.google.common.collect.ImmutableSortedMap.Builder<K, V>) obj, obj2);
        }

        public Builder(java.util.Comparator<? super K> comparator) {
            this(comparator, 4);
        }

        private Builder(java.util.Comparator<? super K> comparator, int initialCapacity) {
            this.comparator = (java.util.Comparator) com.google.common.base.Preconditions.checkNotNull(comparator);
            this.keys = new java.lang.Object[initialCapacity];
            this.values = new java.lang.Object[initialCapacity];
        }

        private void ensureCapacity(int minCapacity) {
            java.lang.Object[] objArr = this.keys;
            if (minCapacity > objArr.length) {
                int newCapacity = com.google.common.collect.ImmutableCollection.Builder.expandedCapacity(objArr.length, minCapacity);
                this.keys = java.util.Arrays.copyOf(this.keys, newCapacity);
                this.values = java.util.Arrays.copyOf(this.values, newCapacity);
            }
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        public com.google.common.collect.ImmutableSortedMap.Builder<K, V> put(K key, V value) {
            ensureCapacity(this.size + 1);
            com.google.common.collect.CollectPreconditions.checkEntryNotNull(key, value);
            this.keys[this.size] = key;
            this.values[this.size] = value;
            this.size++;
            return this;
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        public com.google.common.collect.ImmutableSortedMap.Builder<K, V> put(java.util.Map.Entry<? extends K, ? extends V> entry) {
            super.put((java.util.Map.Entry) entry);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        public com.google.common.collect.ImmutableSortedMap.Builder<K, V> putAll(java.util.Map<? extends K, ? extends V> map) {
            super.putAll((java.util.Map) map);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        public com.google.common.collect.ImmutableSortedMap.Builder<K, V> putAll(java.lang.Iterable<? extends java.util.Map.Entry<? extends K, ? extends V>> entries) {
            super.putAll((java.lang.Iterable) entries);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        @java.lang.Deprecated
        public com.google.common.collect.ImmutableSortedMap.Builder<K, V> orderEntriesByValue(java.util.Comparator<? super V> valueComparator) {
            throw new java.lang.UnsupportedOperationException("Not available on ImmutableSortedMap.Builder");
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        public com.google.common.collect.ImmutableSortedMap<K, V> build() {
            int i = this.size;
            if (i == 0) {
                return com.google.common.collect.ImmutableSortedMap.emptyMap(this.comparator);
            }
            if (i == 1) {
                return com.google.common.collect.ImmutableSortedMap.of(this.comparator, this.keys[0], this.values[0]);
            }
            java.lang.Object[] sortedKeys = java.util.Arrays.copyOf(this.keys, this.size);
            java.util.Arrays.sort(sortedKeys, this.comparator);
            java.lang.Object[] sortedValues = new java.lang.Object[this.size];
            for (int i2 = 0; i2 < this.size; i2++) {
                if (i2 > 0 && this.comparator.compare(sortedKeys[i2 - 1], sortedKeys[i2]) == 0) {
                    java.lang.String strValueOf = java.lang.String.valueOf(sortedKeys[i2 - 1]);
                    java.lang.String strValueOf2 = java.lang.String.valueOf(sortedKeys[i2]);
                    throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 57 + java.lang.String.valueOf(strValueOf2).length()).append("keys required to be distinct but compared as equal: ").append(strValueOf).append(" and ").append(strValueOf2).toString());
                }
                int index = java.util.Arrays.binarySearch(sortedKeys, this.keys[i2], this.comparator);
                sortedValues[index] = this.values[i2];
            }
            return new com.google.common.collect.ImmutableSortedMap<>(new com.google.common.collect.RegularImmutableSortedSet(com.google.common.collect.ImmutableList.asImmutableList(sortedKeys), this.comparator), com.google.common.collect.ImmutableList.asImmutableList(sortedValues));
        }
    }

    ImmutableSortedMap(com.google.common.collect.RegularImmutableSortedSet<K> keySet, com.google.common.collect.ImmutableList<V> valueList) {
        this(keySet, valueList, null);
    }

    ImmutableSortedMap(com.google.common.collect.RegularImmutableSortedSet<K> keySet, com.google.common.collect.ImmutableList<V> valueList, com.google.common.collect.ImmutableSortedMap<K, V> descendingMap) {
        this.keySet = keySet;
        this.valueList = valueList;
        this.descendingMap = descendingMap;
    }

    @Override // java.util.Map
    public int size() {
        return this.valueList.size();
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public V get(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
        int index = this.keySet.indexOf(key);
        if (index == -1) {
            return null;
        }
        return this.valueList.get(index);
    }

    @Override // com.google.common.collect.ImmutableMap
    boolean isPartialView() {
        return this.keySet.isPartialView() || this.valueList.isPartialView();
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public com.google.common.collect.ImmutableSet<java.util.Map.Entry<K, V>> entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.ImmutableMap
    com.google.common.collect.ImmutableSet<java.util.Map.Entry<K, V>> createEntrySet() {
        return isEmpty() ? com.google.common.collect.ImmutableSet.of() : new com.google.common.collect.ImmutableMapEntrySet<K, V>() { // from class: com.google.common.collect.ImmutableSortedMap.1EntrySet
            @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.SortedIterable
            public com.google.common.collect.UnmodifiableIterator<java.util.Map.Entry<K, V>> iterator() {
                return asList().iterator();
            }

            @Override // com.google.common.collect.ImmutableSet
            com.google.common.collect.ImmutableList<java.util.Map.Entry<K, V>> createAsList() {
                return new com.google.common.collect.ImmutableList<java.util.Map.Entry<K, V>>() { // from class: com.google.common.collect.ImmutableSortedMap.1EntrySet.1
                    @Override // java.util.List
                    public java.util.Map.Entry<K, V> get(int index) {
                        return new java.util.AbstractMap.SimpleImmutableEntry(com.google.common.collect.ImmutableSortedMap.this.keySet.asList().get(index), com.google.common.collect.ImmutableSortedMap.this.valueList.get(index));
                    }

                    @Override // com.google.common.collect.ImmutableCollection
                    boolean isPartialView() {
                        return true;
                    }

                    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
                    public int size() {
                        return com.google.common.collect.ImmutableSortedMap.this.size();
                    }
                };
            }

            @Override // com.google.common.collect.ImmutableMapEntrySet
            com.google.common.collect.ImmutableMap<K, V> map() {
                return com.google.common.collect.ImmutableSortedMap.this;
            }
        };
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public com.google.common.collect.ImmutableSortedSet<K> keySet() {
        return this.keySet;
    }

    @Override // com.google.common.collect.ImmutableMap
    com.google.common.collect.ImmutableSet<K> createKeySet() {
        throw new java.lang.AssertionError("should never be called");
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public com.google.common.collect.ImmutableCollection<V> values() {
        return this.valueList;
    }

    @Override // com.google.common.collect.ImmutableMap
    com.google.common.collect.ImmutableCollection<V> createValues() {
        throw new java.lang.AssertionError("should never be called");
    }

    @Override // java.util.SortedMap
    public java.util.Comparator<? super K> comparator() {
        return keySet().comparator();
    }

    @Override // java.util.SortedMap
    public K firstKey() {
        return keySet().first();
    }

    @Override // java.util.SortedMap
    public K lastKey() {
        return keySet().last();
    }

    private com.google.common.collect.ImmutableSortedMap<K, V> getSubMap(int fromIndex, int toIndex) {
        if (fromIndex == 0 && toIndex == size()) {
            return this;
        }
        if (fromIndex == toIndex) {
            return emptyMap(comparator());
        }
        return new com.google.common.collect.ImmutableSortedMap<>(this.keySet.getSubSet(fromIndex, toIndex), this.valueList.subList(fromIndex, toIndex));
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public com.google.common.collect.ImmutableSortedMap<K, V> headMap(K toKey) {
        return headMap((com.google.common.collect.ImmutableSortedMap<K, V>) toKey, false);
    }

    @Override // java.util.NavigableMap
    public com.google.common.collect.ImmutableSortedMap<K, V> headMap(K k, boolean z) {
        return getSubMap(0, this.keySet.headIndex(com.google.common.base.Preconditions.checkNotNull(k), z));
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public com.google.common.collect.ImmutableSortedMap<K, V> subMap(K fromKey, K toKey) {
        return subMap((boolean) fromKey, true, (boolean) toKey, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableMap
    public com.google.common.collect.ImmutableSortedMap<K, V> subMap(K k, boolean fromInclusive, K k2, boolean toInclusive) {
        com.google.common.base.Preconditions.checkNotNull(k);
        com.google.common.base.Preconditions.checkNotNull(k2);
        com.google.common.base.Preconditions.checkArgument(comparator().compare(k, k2) <= 0, "expected fromKey <= toKey but %s > %s", k, k2);
        return headMap((com.google.common.collect.ImmutableSortedMap<K, V>) k2, toInclusive).tailMap((com.google.common.collect.ImmutableSortedMap<K, V>) k, fromInclusive);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public com.google.common.collect.ImmutableSortedMap<K, V> tailMap(K fromKey) {
        return tailMap((com.google.common.collect.ImmutableSortedMap<K, V>) fromKey, true);
    }

    @Override // java.util.NavigableMap
    public com.google.common.collect.ImmutableSortedMap<K, V> tailMap(K k, boolean z) {
        return getSubMap(this.keySet.tailIndex(com.google.common.base.Preconditions.checkNotNull(k), z), size());
    }

    @Override // java.util.NavigableMap
    public java.util.Map.Entry<K, V> lowerEntry(K key) {
        return headMap((com.google.common.collect.ImmutableSortedMap<K, V>) key, false).lastEntry();
    }

    @Override // java.util.NavigableMap
    public K lowerKey(K k) {
        return (K) com.google.common.collect.Maps.keyOrNull(lowerEntry(k));
    }

    @Override // java.util.NavigableMap
    public java.util.Map.Entry<K, V> floorEntry(K key) {
        return headMap((com.google.common.collect.ImmutableSortedMap<K, V>) key, true).lastEntry();
    }

    @Override // java.util.NavigableMap
    public K floorKey(K k) {
        return (K) com.google.common.collect.Maps.keyOrNull(floorEntry(k));
    }

    @Override // java.util.NavigableMap
    public java.util.Map.Entry<K, V> ceilingEntry(K key) {
        return tailMap((com.google.common.collect.ImmutableSortedMap<K, V>) key, true).firstEntry();
    }

    @Override // java.util.NavigableMap
    public K ceilingKey(K k) {
        return (K) com.google.common.collect.Maps.keyOrNull(ceilingEntry(k));
    }

    @Override // java.util.NavigableMap
    public java.util.Map.Entry<K, V> higherEntry(K key) {
        return tailMap((com.google.common.collect.ImmutableSortedMap<K, V>) key, false).firstEntry();
    }

    @Override // java.util.NavigableMap
    public K higherKey(K k) {
        return (K) com.google.common.collect.Maps.keyOrNull(higherEntry(k));
    }

    @Override // java.util.NavigableMap
    public java.util.Map.Entry<K, V> firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return entrySet().asList().get(0);
    }

    @Override // java.util.NavigableMap
    public java.util.Map.Entry<K, V> lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return entrySet().asList().get(size() - 1);
    }

    @Override // java.util.NavigableMap
    @java.lang.Deprecated
    public final java.util.Map.Entry<K, V> pollFirstEntry() {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.NavigableMap
    @java.lang.Deprecated
    public final java.util.Map.Entry<K, V> pollLastEntry() {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.NavigableMap
    public com.google.common.collect.ImmutableSortedMap<K, V> descendingMap() {
        com.google.common.collect.ImmutableSortedMap<K, V> result = this.descendingMap;
        if (result == null) {
            if (isEmpty()) {
                return emptyMap(com.google.common.collect.Ordering.from(comparator()).reverse());
            }
            return new com.google.common.collect.ImmutableSortedMap<>((com.google.common.collect.RegularImmutableSortedSet) this.keySet.descendingSet(), this.valueList.reverse(), this);
        }
        return result;
    }

    @Override // java.util.NavigableMap
    public com.google.common.collect.ImmutableSortedSet<K> navigableKeySet() {
        return this.keySet;
    }

    @Override // java.util.NavigableMap
    public com.google.common.collect.ImmutableSortedSet<K> descendingKeySet() {
        return this.keySet.descendingSet();
    }

    private static class SerializedForm<K, V> extends com.google.common.collect.ImmutableMap.SerializedForm<K, V> {
        private static final long serialVersionUID = 0;
        private final java.util.Comparator<? super K> comparator;

        SerializedForm(com.google.common.collect.ImmutableSortedMap<K, V> sortedMap) {
            super(sortedMap);
            this.comparator = sortedMap.comparator();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ImmutableMap.SerializedForm
        public com.google.common.collect.ImmutableSortedMap.Builder<K, V> makeBuilder(int size) {
            return new com.google.common.collect.ImmutableSortedMap.Builder<>(this.comparator);
        }
    }

    @Override // com.google.common.collect.ImmutableMap
    java.lang.Object writeReplace() {
        return new com.google.common.collect.ImmutableSortedMap.SerializedForm(this);
    }
}
