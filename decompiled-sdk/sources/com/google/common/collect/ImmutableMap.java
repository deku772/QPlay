package com.google.common.collect;

@com.google.errorprone.annotations.DoNotMock("Use ImmutableMap.of or another implementation")
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class ImmutableMap<K, V> implements java.util.Map<K, V>, java.io.Serializable {
    static final java.util.Map.Entry<?, ?>[] EMPTY_ENTRY_ARRAY = new java.util.Map.Entry[0];

    @com.google.errorprone.annotations.concurrent.LazyInit
    private transient com.google.common.collect.ImmutableSet<java.util.Map.Entry<K, V>> entrySet;

    @com.google.errorprone.annotations.concurrent.LazyInit
    private transient com.google.common.collect.ImmutableSet<K> keySet;

    @com.google.errorprone.annotations.concurrent.LazyInit
    private transient com.google.common.collect.ImmutableSetMultimap<K, V> multimapView;

    @com.google.errorprone.annotations.concurrent.LazyInit
    private transient com.google.common.collect.ImmutableCollection<V> values;

    abstract com.google.common.collect.ImmutableSet<java.util.Map.Entry<K, V>> createEntrySet();

    abstract com.google.common.collect.ImmutableSet<K> createKeySet();

    abstract com.google.common.collect.ImmutableCollection<V> createValues();

    @Override // java.util.Map
    public abstract V get(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj);

    abstract boolean isPartialView();

    public static <K, V> com.google.common.collect.ImmutableMap<K, V> of() {
        return (com.google.common.collect.ImmutableMap<K, V>) com.google.common.collect.RegularImmutableMap.EMPTY;
    }

    public static <K, V> com.google.common.collect.ImmutableMap<K, V> of(K k1, V v1) {
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(k1, v1);
        return com.google.common.collect.RegularImmutableMap.create(1, new java.lang.Object[]{k1, v1});
    }

    public static <K, V> com.google.common.collect.ImmutableMap<K, V> of(K k1, V v1, K k2, V v2) {
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(k1, v1);
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(k2, v2);
        return com.google.common.collect.RegularImmutableMap.create(2, new java.lang.Object[]{k1, v1, k2, v2});
    }

    public static <K, V> com.google.common.collect.ImmutableMap<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3) {
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(k1, v1);
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(k2, v2);
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(k3, v3);
        return com.google.common.collect.RegularImmutableMap.create(3, new java.lang.Object[]{k1, v1, k2, v2, k3, v3});
    }

    public static <K, V> com.google.common.collect.ImmutableMap<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4) {
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(k1, v1);
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(k2, v2);
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(k3, v3);
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(k4, v4);
        return com.google.common.collect.RegularImmutableMap.create(4, new java.lang.Object[]{k1, v1, k2, v2, k3, v3, k4, v4});
    }

    public static <K, V> com.google.common.collect.ImmutableMap<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(k1, v1);
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(k2, v2);
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(k3, v3);
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(k4, v4);
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(k5, v5);
        return com.google.common.collect.RegularImmutableMap.create(5, new java.lang.Object[]{k1, v1, k2, v2, k3, v3, k4, v4, k5, v5});
    }

    static <K, V> java.util.Map.Entry<K, V> entryOf(K key, V value) {
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(key, value);
        return new java.util.AbstractMap.SimpleImmutableEntry(key, value);
    }

    public static <K, V> com.google.common.collect.ImmutableMap.Builder<K, V> builder() {
        return new com.google.common.collect.ImmutableMap.Builder<>();
    }

    public static <K, V> com.google.common.collect.ImmutableMap.Builder<K, V> builderWithExpectedSize(int expectedSize) {
        com.google.common.collect.CollectPreconditions.checkNonnegative(expectedSize, "expectedSize");
        return new com.google.common.collect.ImmutableMap.Builder<>(expectedSize);
    }

    static void checkNoConflict(boolean safe, java.lang.String conflictDescription, java.util.Map.Entry<?, ?> entry1, java.util.Map.Entry<?, ?> entry2) {
        if (!safe) {
            throw conflictException(conflictDescription, entry1, entry2);
        }
    }

    static java.lang.IllegalArgumentException conflictException(java.lang.String conflictDescription, java.lang.Object entry1, java.lang.Object entry2) {
        java.lang.String strValueOf = java.lang.String.valueOf(entry1);
        java.lang.String strValueOf2 = java.lang.String.valueOf(entry2);
        return new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(conflictDescription).length() + 34 + java.lang.String.valueOf(strValueOf).length() + java.lang.String.valueOf(strValueOf2).length()).append("Multiple entries with same ").append(conflictDescription).append(": ").append(strValueOf).append(" and ").append(strValueOf2).toString());
    }

    @com.google.errorprone.annotations.DoNotMock
    public static class Builder<K, V> {
        java.lang.Object[] alternatingKeysAndValues;
        boolean entriesUsed;
        int size;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        java.util.Comparator<? super V> valueComparator;

        public Builder() {
            this(4);
        }

        Builder(int initialCapacity) {
            this.alternatingKeysAndValues = new java.lang.Object[initialCapacity * 2];
            this.size = 0;
            this.entriesUsed = false;
        }

        private void ensureCapacity(int minCapacity) {
            int i = minCapacity * 2;
            java.lang.Object[] objArr = this.alternatingKeysAndValues;
            if (i > objArr.length) {
                this.alternatingKeysAndValues = java.util.Arrays.copyOf(objArr, com.google.common.collect.ImmutableCollection.Builder.expandedCapacity(objArr.length, minCapacity * 2));
                this.entriesUsed = false;
            }
        }

        public com.google.common.collect.ImmutableMap.Builder<K, V> put(K key, V value) {
            ensureCapacity(this.size + 1);
            com.google.common.collect.CollectPreconditions.checkEntryNotNull(key, value);
            java.lang.Object[] objArr = this.alternatingKeysAndValues;
            int i = this.size;
            objArr[i * 2] = key;
            objArr[(i * 2) + 1] = value;
            this.size = i + 1;
            return this;
        }

        public com.google.common.collect.ImmutableMap.Builder<K, V> put(java.util.Map.Entry<? extends K, ? extends V> entry) {
            return put(entry.getKey(), entry.getValue());
        }

        public com.google.common.collect.ImmutableMap.Builder<K, V> putAll(java.util.Map<? extends K, ? extends V> map) {
            return putAll(map.entrySet());
        }

        public com.google.common.collect.ImmutableMap.Builder<K, V> putAll(java.lang.Iterable<? extends java.util.Map.Entry<? extends K, ? extends V>> entries) {
            if (entries instanceof java.util.Collection) {
                ensureCapacity(this.size + ((java.util.Collection) entries).size());
            }
            for (java.util.Map.Entry<? extends K, ? extends V> entry : entries) {
                put(entry);
            }
            return this;
        }

        public com.google.common.collect.ImmutableMap.Builder<K, V> orderEntriesByValue(java.util.Comparator<? super V> valueComparator) {
            com.google.common.base.Preconditions.checkState(this.valueComparator == null, "valueComparator was already set");
            this.valueComparator = (java.util.Comparator) com.google.common.base.Preconditions.checkNotNull(valueComparator, "valueComparator");
            return this;
        }

        public com.google.common.collect.ImmutableMap<K, V> build() {
            sortEntries();
            this.entriesUsed = true;
            return com.google.common.collect.RegularImmutableMap.create(this.size, this.alternatingKeysAndValues);
        }

        void sortEntries() {
            int i;
            if (this.valueComparator != null) {
                if (this.entriesUsed) {
                    this.alternatingKeysAndValues = java.util.Arrays.copyOf(this.alternatingKeysAndValues, this.size * 2);
                }
                java.util.Map.Entry<K, V>[] entries = new java.util.Map.Entry[this.size];
                int i2 = 0;
                while (true) {
                    i = this.size;
                    if (i2 >= i) {
                        break;
                    }
                    java.lang.Object[] objArr = this.alternatingKeysAndValues;
                    entries[i2] = new java.util.AbstractMap.SimpleImmutableEntry<>(objArr[i2 * 2], objArr[(i2 * 2) + 1]);
                    i2++;
                }
                java.util.Arrays.sort(entries, 0, i, com.google.common.collect.Ordering.from(this.valueComparator).onResultOf(com.google.common.collect.Maps.valueFunction()));
                for (int i3 = 0; i3 < this.size; i3++) {
                    this.alternatingKeysAndValues[i3 * 2] = entries[i3].getKey();
                    this.alternatingKeysAndValues[(i3 * 2) + 1] = entries[i3].getValue();
                }
            }
        }
    }

    public static <K, V> com.google.common.collect.ImmutableMap<K, V> copyOf(java.util.Map<? extends K, ? extends V> map) {
        if ((map instanceof com.google.common.collect.ImmutableMap) && !(map instanceof java.util.SortedMap)) {
            com.google.common.collect.ImmutableMap<K, V> kvMap = (com.google.common.collect.ImmutableMap) map;
            if (!kvMap.isPartialView()) {
                return kvMap;
            }
        }
        return copyOf(map.entrySet());
    }

    public static <K, V> com.google.common.collect.ImmutableMap<K, V> copyOf(java.lang.Iterable<? extends java.util.Map.Entry<? extends K, ? extends V>> entries) {
        int initialCapacity;
        if (entries instanceof java.util.Collection) {
            initialCapacity = ((java.util.Collection) entries).size();
        } else {
            initialCapacity = 4;
        }
        com.google.common.collect.ImmutableMap.Builder<K, V> builder = new com.google.common.collect.ImmutableMap.Builder<>(initialCapacity);
        builder.putAll(entries);
        return builder.build();
    }

    static abstract class IteratorBasedImmutableMap<K, V> extends com.google.common.collect.ImmutableMap<K, V> {
        abstract com.google.common.collect.UnmodifiableIterator<java.util.Map.Entry<K, V>> entryIterator();

        IteratorBasedImmutableMap() {
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public /* bridge */ /* synthetic */ java.util.Set entrySet() {
            return super.entrySet();
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public /* bridge */ /* synthetic */ java.util.Set keySet() {
            return super.keySet();
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public /* bridge */ /* synthetic */ java.util.Collection values() {
            return super.values();
        }

        @Override // com.google.common.collect.ImmutableMap
        com.google.common.collect.ImmutableSet<K> createKeySet() {
            return new com.google.common.collect.ImmutableMapKeySet(this);
        }

        @Override // com.google.common.collect.ImmutableMap
        com.google.common.collect.ImmutableSet<java.util.Map.Entry<K, V>> createEntrySet() {
            return new com.google.common.collect.ImmutableMapEntrySet<K, V>() { // from class: com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap.1EntrySetImpl
                @Override // com.google.common.collect.ImmutableMapEntrySet
                com.google.common.collect.ImmutableMap<K, V> map() {
                    return com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap.this;
                }

                @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.SortedIterable
                public com.google.common.collect.UnmodifiableIterator<java.util.Map.Entry<K, V>> iterator() {
                    return com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap.this.entryIterator();
                }
            };
        }

        @Override // com.google.common.collect.ImmutableMap
        com.google.common.collect.ImmutableCollection<V> createValues() {
            return new com.google.common.collect.ImmutableMapValues(this);
        }
    }

    ImmutableMap() {
    }

    @Override // java.util.Map
    @java.lang.Deprecated
    public final V put(K k, V v) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.Map
    @java.lang.Deprecated
    public final V remove(java.lang.Object o) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.Map
    @java.lang.Deprecated
    public final void putAll(java.util.Map<? extends K, ? extends V> map) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.Map
    @java.lang.Deprecated
    public final void clear() {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public boolean containsKey(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
        return get(key) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object value) {
        return values().contains(value);
    }

    @Override // java.util.Map
    public final V getOrDefault(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key, @org.checkerframework.checker.nullness.compatqual.NullableDecl V defaultValue) {
        V result = get(key);
        return result != null ? result : defaultValue;
    }

    @Override // java.util.Map
    public com.google.common.collect.ImmutableSet<java.util.Map.Entry<K, V>> entrySet() {
        com.google.common.collect.ImmutableSet<java.util.Map.Entry<K, V>> result = this.entrySet;
        if (result != null) {
            return result;
        }
        com.google.common.collect.ImmutableSet<java.util.Map.Entry<K, V>> immutableSetCreateEntrySet = createEntrySet();
        this.entrySet = immutableSetCreateEntrySet;
        return immutableSetCreateEntrySet;
    }

    @Override // java.util.Map
    public com.google.common.collect.ImmutableSet<K> keySet() {
        com.google.common.collect.ImmutableSet<K> result = this.keySet;
        if (result != null) {
            return result;
        }
        com.google.common.collect.ImmutableSet<K> immutableSetCreateKeySet = createKeySet();
        this.keySet = immutableSetCreateKeySet;
        return immutableSetCreateKeySet;
    }

    com.google.common.collect.UnmodifiableIterator<K> keyIterator() {
        final com.google.common.collect.UnmodifiableIterator<java.util.Map.Entry<K, V>> entryIterator = entrySet().iterator();
        return new com.google.common.collect.UnmodifiableIterator<K>(this) { // from class: com.google.common.collect.ImmutableMap.1
            @Override // java.util.Iterator
            public boolean hasNext() {
                return entryIterator.hasNext();
            }

            @Override // java.util.Iterator
            public K next() {
                return (K) ((java.util.Map.Entry) entryIterator.next()).getKey();
            }
        };
    }

    @Override // java.util.Map
    public com.google.common.collect.ImmutableCollection<V> values() {
        com.google.common.collect.ImmutableCollection<V> result = this.values;
        if (result != null) {
            return result;
        }
        com.google.common.collect.ImmutableCollection<V> immutableCollectionCreateValues = createValues();
        this.values = immutableCollectionCreateValues;
        return immutableCollectionCreateValues;
    }

    public com.google.common.collect.ImmutableSetMultimap<K, V> asMultimap() {
        if (isEmpty()) {
            return com.google.common.collect.ImmutableSetMultimap.of();
        }
        com.google.common.collect.ImmutableSetMultimap<K, V> result = this.multimapView;
        if (result == null) {
            com.google.common.collect.ImmutableSetMultimap<K, V> immutableSetMultimap = new com.google.common.collect.ImmutableSetMultimap<>(new com.google.common.collect.ImmutableMap.MapViewOfValuesAsSingletonSets(), size(), null);
            this.multimapView = immutableSetMultimap;
            return immutableSetMultimap;
        }
        return result;
    }

    private final class MapViewOfValuesAsSingletonSets extends com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap<K, com.google.common.collect.ImmutableSet<V>> {
        private MapViewOfValuesAsSingletonSets() {
        }

        @Override // java.util.Map
        public int size() {
            return com.google.common.collect.ImmutableMap.this.size();
        }

        @Override // com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap, com.google.common.collect.ImmutableMap
        com.google.common.collect.ImmutableSet<K> createKeySet() {
            return com.google.common.collect.ImmutableMap.this.keySet();
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public boolean containsKey(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
            return com.google.common.collect.ImmutableMap.this.containsKey(key);
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public com.google.common.collect.ImmutableSet<V> get(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
            java.lang.Object obj = com.google.common.collect.ImmutableMap.this.get(key);
            if (obj == null) {
                return null;
            }
            return com.google.common.collect.ImmutableSet.of(obj);
        }

        @Override // com.google.common.collect.ImmutableMap
        boolean isPartialView() {
            return com.google.common.collect.ImmutableMap.this.isPartialView();
        }

        @Override // com.google.common.collect.ImmutableMap, java.util.Map
        public int hashCode() {
            return com.google.common.collect.ImmutableMap.this.hashCode();
        }

        @Override // com.google.common.collect.ImmutableMap
        boolean isHashCodeFast() {
            return com.google.common.collect.ImmutableMap.this.isHashCodeFast();
        }

        @Override // com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap
        com.google.common.collect.UnmodifiableIterator<java.util.Map.Entry<K, com.google.common.collect.ImmutableSet<V>>> entryIterator() {
            final java.util.Iterator<java.util.Map.Entry<K, V>> backingIterator = com.google.common.collect.ImmutableMap.this.entrySet().iterator();
            return new com.google.common.collect.UnmodifiableIterator<java.util.Map.Entry<K, com.google.common.collect.ImmutableSet<V>>>(this) { // from class: com.google.common.collect.ImmutableMap.MapViewOfValuesAsSingletonSets.1
                @Override // java.util.Iterator
                public boolean hasNext() {
                    return backingIterator.hasNext();
                }

                @Override // java.util.Iterator
                public java.util.Map.Entry<K, com.google.common.collect.ImmutableSet<V>> next() {
                    final java.util.Map.Entry<K, V> backingEntry = (java.util.Map.Entry) backingIterator.next();
                    return new com.google.common.collect.AbstractMapEntry<K, com.google.common.collect.ImmutableSet<V>>(this) { // from class: com.google.common.collect.ImmutableMap.MapViewOfValuesAsSingletonSets.1.1
                        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
                        public K getKey() {
                            return (K) backingEntry.getKey();
                        }

                        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
                        public com.google.common.collect.ImmutableSet<V> getValue() {
                            return com.google.common.collect.ImmutableSet.of(backingEntry.getValue());
                        }
                    };
                }
            };
        }
    }

    @Override // java.util.Map
    public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
        return com.google.common.collect.Maps.equalsImpl(this, object);
    }

    @Override // java.util.Map
    public int hashCode() {
        return com.google.common.collect.Sets.hashCodeImpl(entrySet());
    }

    boolean isHashCodeFast() {
        return false;
    }

    public java.lang.String toString() {
        return com.google.common.collect.Maps.toStringImpl(this);
    }

    static class SerializedForm<K, V> implements java.io.Serializable {
        private static final boolean USE_LEGACY_SERIALIZATION = true;
        private static final long serialVersionUID = 0;
        private final java.lang.Object keys;
        private final java.lang.Object values;

        SerializedForm(com.google.common.collect.ImmutableMap<K, V> map) {
            java.lang.Object[] keys = new java.lang.Object[map.size()];
            java.lang.Object[] values = new java.lang.Object[map.size()];
            int i = 0;
            com.google.common.collect.UnmodifiableIterator<java.util.Map.Entry<K, V>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                java.util.Map.Entry<K, V> next = it.next();
                keys[i] = next.getKey();
                values[i] = next.getValue();
                i++;
            }
            this.keys = keys;
            this.values = values;
        }

        final java.lang.Object readResolve() {
            java.lang.Object obj = this.keys;
            if (!(obj instanceof com.google.common.collect.ImmutableSet)) {
                return legacyReadResolve();
            }
            com.google.common.collect.ImmutableSet<K> keySet = (com.google.common.collect.ImmutableSet) obj;
            com.google.common.collect.ImmutableCollection<V> values = (com.google.common.collect.ImmutableCollection) this.values;
            com.google.common.collect.ImmutableMap.Builder<K, V> builder = makeBuilder(keySet.size());
            com.google.common.collect.UnmodifiableIterator<K> keyIter = keySet.iterator();
            com.google.common.collect.UnmodifiableIterator<V> valueIter = values.iterator();
            while (keyIter.hasNext()) {
                builder.put(keyIter.next(), valueIter.next());
            }
            return builder.build();
        }

        /* JADX WARN: Multi-variable type inference failed */
        final java.lang.Object legacyReadResolve() {
            java.lang.Object[] objArr = (java.lang.Object[]) this.keys;
            java.lang.Object[] objArr2 = (java.lang.Object[]) this.values;
            com.google.common.collect.ImmutableMap.Builder<K, V> builderMakeBuilder = makeBuilder(objArr.length);
            for (int i = 0; i < objArr.length; i++) {
                builderMakeBuilder.put(objArr[i], objArr2[i]);
            }
            return builderMakeBuilder.build();
        }

        com.google.common.collect.ImmutableMap.Builder<K, V> makeBuilder(int size) {
            return new com.google.common.collect.ImmutableMap.Builder<>(size);
        }
    }

    java.lang.Object writeReplace() {
        return new com.google.common.collect.ImmutableMap.SerializedForm(this);
    }
}
