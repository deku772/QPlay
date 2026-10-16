package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class ImmutableMultimap<K, V> extends com.google.common.collect.BaseImmutableMultimap<K, V> implements java.io.Serializable {
    private static final long serialVersionUID = 0;
    final transient com.google.common.collect.ImmutableMap<K, ? extends com.google.common.collect.ImmutableCollection<V>> map;
    final transient int size;

    @Override // com.google.common.collect.Multimap
    public abstract com.google.common.collect.ImmutableCollection<V> get(K k);

    public abstract com.google.common.collect.ImmutableMultimap<V, K> inverse();

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ boolean containsEntry(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj2) {
        return super.containsEntry(obj, obj2);
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    public /* bridge */ /* synthetic */ boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        return super.equals(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ java.util.Collection get(java.lang.Object obj) {
        return get((com.google.common.collect.ImmutableMultimap<K, V>) obj);
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    @java.lang.Deprecated
    public /* bridge */ /* synthetic */ java.util.Collection replaceValues(java.lang.Object obj, java.lang.Iterable iterable) {
        return replaceValues((com.google.common.collect.ImmutableMultimap<K, V>) obj, iterable);
    }

    @Override // com.google.common.collect.AbstractMultimap
    public /* bridge */ /* synthetic */ java.lang.String toString() {
        return super.toString();
    }

    public static <K, V> com.google.common.collect.ImmutableMultimap<K, V> of() {
        return com.google.common.collect.ImmutableListMultimap.of();
    }

    public static <K, V> com.google.common.collect.ImmutableMultimap<K, V> of(K k1, V v1) {
        return com.google.common.collect.ImmutableListMultimap.of((java.lang.Object) k1, (java.lang.Object) v1);
    }

    public static <K, V> com.google.common.collect.ImmutableMultimap<K, V> of(K k1, V v1, K k2, V v2) {
        return com.google.common.collect.ImmutableListMultimap.of((java.lang.Object) k1, (java.lang.Object) v1, (java.lang.Object) k2, (java.lang.Object) v2);
    }

    public static <K, V> com.google.common.collect.ImmutableMultimap<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3) {
        return com.google.common.collect.ImmutableListMultimap.of((java.lang.Object) k1, (java.lang.Object) v1, (java.lang.Object) k2, (java.lang.Object) v2, (java.lang.Object) k3, (java.lang.Object) v3);
    }

    public static <K, V> com.google.common.collect.ImmutableMultimap<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4) {
        return com.google.common.collect.ImmutableListMultimap.of((java.lang.Object) k1, (java.lang.Object) v1, (java.lang.Object) k2, (java.lang.Object) v2, (java.lang.Object) k3, (java.lang.Object) v3, (java.lang.Object) k4, (java.lang.Object) v4);
    }

    public static <K, V> com.google.common.collect.ImmutableMultimap<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        return com.google.common.collect.ImmutableListMultimap.of((java.lang.Object) k1, (java.lang.Object) v1, (java.lang.Object) k2, (java.lang.Object) v2, (java.lang.Object) k3, (java.lang.Object) v3, (java.lang.Object) k4, (java.lang.Object) v4, (java.lang.Object) k5, (java.lang.Object) v5);
    }

    public static <K, V> com.google.common.collect.ImmutableMultimap.Builder<K, V> builder() {
        return new com.google.common.collect.ImmutableMultimap.Builder<>();
    }

    @com.google.errorprone.annotations.DoNotMock
    public static class Builder<K, V> {
        java.util.Map<K, java.util.Collection<V>> builderMap = com.google.common.collect.Platform.preservesInsertionOrderOnPutsMap();

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        java.util.Comparator<? super K> keyComparator;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        java.util.Comparator<? super V> valueComparator;

        java.util.Collection<V> newMutableValueCollection() {
            return new java.util.ArrayList();
        }

        public com.google.common.collect.ImmutableMultimap.Builder<K, V> put(K key, V value) {
            com.google.common.collect.CollectPreconditions.checkEntryNotNull(key, value);
            java.util.Collection<V> valueCollection = this.builderMap.get(key);
            if (valueCollection == null) {
                java.util.Map<K, java.util.Collection<V>> map = this.builderMap;
                java.util.Collection<V> collectionNewMutableValueCollection = newMutableValueCollection();
                valueCollection = collectionNewMutableValueCollection;
                map.put(key, collectionNewMutableValueCollection);
            }
            valueCollection.add(value);
            return this;
        }

        public com.google.common.collect.ImmutableMultimap.Builder<K, V> put(java.util.Map.Entry<? extends K, ? extends V> entry) {
            return put(entry.getKey(), entry.getValue());
        }

        public com.google.common.collect.ImmutableMultimap.Builder<K, V> putAll(java.lang.Iterable<? extends java.util.Map.Entry<? extends K, ? extends V>> entries) {
            for (java.util.Map.Entry<? extends K, ? extends V> entry : entries) {
                put(entry);
            }
            return this;
        }

        public com.google.common.collect.ImmutableMultimap.Builder<K, V> putAll(K key, java.lang.Iterable<? extends V> values) {
            if (key == null) {
                java.lang.String strValueOf = java.lang.String.valueOf(com.google.common.collect.Iterables.toString(values));
                throw new java.lang.NullPointerException(strValueOf.length() != 0 ? "null key in entry: null=".concat(strValueOf) : new java.lang.String("null key in entry: null="));
            }
            java.util.Collection<V> valueCollection = this.builderMap.get(key);
            if (valueCollection != null) {
                for (V value : values) {
                    com.google.common.collect.CollectPreconditions.checkEntryNotNull(key, value);
                    valueCollection.add(value);
                }
                return this;
            }
            java.util.Iterator<? extends V> valuesItr = values.iterator();
            if (!valuesItr.hasNext()) {
                return this;
            }
            java.util.Collection<V> valueCollection2 = newMutableValueCollection();
            while (valuesItr.hasNext()) {
                V value2 = valuesItr.next();
                com.google.common.collect.CollectPreconditions.checkEntryNotNull(key, value2);
                valueCollection2.add(value2);
            }
            this.builderMap.put(key, valueCollection2);
            return this;
        }

        public com.google.common.collect.ImmutableMultimap.Builder<K, V> putAll(K key, V... values) {
            return putAll((com.google.common.collect.ImmutableMultimap.Builder<K, V>) key, java.util.Arrays.asList(values));
        }

        public com.google.common.collect.ImmutableMultimap.Builder<K, V> putAll(com.google.common.collect.Multimap<? extends K, ? extends V> multimap) {
            for (java.util.Map.Entry<? extends K, ? extends java.util.Collection<? extends V>> entry : multimap.asMap().entrySet()) {
                putAll((com.google.common.collect.ImmutableMultimap.Builder<K, V>) entry.getKey(), entry.getValue());
            }
            return this;
        }

        public com.google.common.collect.ImmutableMultimap.Builder<K, V> orderKeysBy(java.util.Comparator<? super K> keyComparator) {
            this.keyComparator = (java.util.Comparator) com.google.common.base.Preconditions.checkNotNull(keyComparator);
            return this;
        }

        public com.google.common.collect.ImmutableMultimap.Builder<K, V> orderValuesBy(java.util.Comparator<? super V> valueComparator) {
            this.valueComparator = (java.util.Comparator) com.google.common.base.Preconditions.checkNotNull(valueComparator);
            return this;
        }

        com.google.common.collect.ImmutableMultimap.Builder<K, V> combine(com.google.common.collect.ImmutableMultimap.Builder<K, V> other) {
            for (java.util.Map.Entry<K, java.util.Collection<V>> entry : other.builderMap.entrySet()) {
                putAll((com.google.common.collect.ImmutableMultimap.Builder<K, V>) entry.getKey(), entry.getValue());
            }
            return this;
        }

        public com.google.common.collect.ImmutableMultimap<K, V> build() {
            java.util.Collection<java.util.Map.Entry<K, java.util.Collection<V>>> mapEntries = this.builderMap.entrySet();
            java.util.Comparator<? super K> comparator = this.keyComparator;
            if (comparator != null) {
                mapEntries = com.google.common.collect.Ordering.from(comparator).onKeys().immutableSortedCopy(mapEntries);
            }
            return com.google.common.collect.ImmutableListMultimap.fromMapEntries(mapEntries, this.valueComparator);
        }
    }

    public static <K, V> com.google.common.collect.ImmutableMultimap<K, V> copyOf(com.google.common.collect.Multimap<? extends K, ? extends V> multimap) {
        if (multimap instanceof com.google.common.collect.ImmutableMultimap) {
            com.google.common.collect.ImmutableMultimap<K, V> kvMultimap = (com.google.common.collect.ImmutableMultimap) multimap;
            if (!kvMultimap.isPartialView()) {
                return kvMultimap;
            }
        }
        return com.google.common.collect.ImmutableListMultimap.copyOf((com.google.common.collect.Multimap) multimap);
    }

    public static <K, V> com.google.common.collect.ImmutableMultimap<K, V> copyOf(java.lang.Iterable<? extends java.util.Map.Entry<? extends K, ? extends V>> entries) {
        return com.google.common.collect.ImmutableListMultimap.copyOf((java.lang.Iterable) entries);
    }

    static class FieldSettersHolder {
        static final com.google.common.collect.Serialization.FieldSetter<com.google.common.collect.ImmutableMultimap> MAP_FIELD_SETTER = com.google.common.collect.Serialization.getFieldSetter(com.google.common.collect.ImmutableMultimap.class, "map");
        static final com.google.common.collect.Serialization.FieldSetter<com.google.common.collect.ImmutableMultimap> SIZE_FIELD_SETTER = com.google.common.collect.Serialization.getFieldSetter(com.google.common.collect.ImmutableMultimap.class, "size");

        FieldSettersHolder() {
        }
    }

    ImmutableMultimap(com.google.common.collect.ImmutableMap<K, ? extends com.google.common.collect.ImmutableCollection<V>> map, int size) {
        this.map = map;
        this.size = size;
    }

    @Override // com.google.common.collect.Multimap
    @java.lang.Deprecated
    public com.google.common.collect.ImmutableCollection<V> removeAll(java.lang.Object key) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    @java.lang.Deprecated
    public com.google.common.collect.ImmutableCollection<V> replaceValues(K key, java.lang.Iterable<? extends V> values) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Multimap
    @java.lang.Deprecated
    public void clear() {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    @java.lang.Deprecated
    public boolean put(K key, V value) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    @java.lang.Deprecated
    public boolean putAll(K key, java.lang.Iterable<? extends V> values) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    @java.lang.Deprecated
    public boolean putAll(com.google.common.collect.Multimap<? extends K, ? extends V> multimap) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    @java.lang.Deprecated
    public boolean remove(java.lang.Object key, java.lang.Object value) {
        throw new java.lang.UnsupportedOperationException();
    }

    boolean isPartialView() {
        return this.map.isPartialView();
    }

    @Override // com.google.common.collect.Multimap
    public boolean containsKey(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
        return this.map.containsKey(key);
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public boolean containsValue(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object value) {
        return value != null && super.containsValue(value);
    }

    @Override // com.google.common.collect.Multimap
    public int size() {
        return this.size;
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public com.google.common.collect.ImmutableSet<K> keySet() {
        return this.map.keySet();
    }

    @Override // com.google.common.collect.AbstractMultimap
    java.util.Set<K> createKeySet() {
        throw new java.lang.AssertionError("unreachable");
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    public com.google.common.collect.ImmutableMap<K, java.util.Collection<V>> asMap() {
        return this.map;
    }

    @Override // com.google.common.collect.AbstractMultimap
    java.util.Map<K, java.util.Collection<V>> createAsMap() {
        throw new java.lang.AssertionError("should never be called");
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public com.google.common.collect.ImmutableCollection<java.util.Map.Entry<K, V>> entries() {
        return (com.google.common.collect.ImmutableCollection) super.entries();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.AbstractMultimap
    public com.google.common.collect.ImmutableCollection<java.util.Map.Entry<K, V>> createEntries() {
        return new com.google.common.collect.ImmutableMultimap.EntryCollection(this);
    }

    private static class EntryCollection<K, V> extends com.google.common.collect.ImmutableCollection<java.util.Map.Entry<K, V>> {
        private static final long serialVersionUID = 0;
        final com.google.common.collect.ImmutableMultimap<K, V> multimap;

        EntryCollection(com.google.common.collect.ImmutableMultimap<K, V> multimap) {
            this.multimap = multimap;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.SortedIterable
        public com.google.common.collect.UnmodifiableIterator<java.util.Map.Entry<K, V>> iterator() {
            return this.multimap.entryIterator();
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return this.multimap.isPartialView();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.multimap.size();
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(java.lang.Object object) {
            if (object instanceof java.util.Map.Entry) {
                java.util.Map.Entry<?, ?> entry = (java.util.Map.Entry) object;
                return this.multimap.containsEntry(entry.getKey(), entry.getValue());
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.AbstractMultimap
    public com.google.common.collect.UnmodifiableIterator<java.util.Map.Entry<K, V>> entryIterator() {
        return new com.google.common.collect.UnmodifiableIterator<java.util.Map.Entry<K, V>>() { // from class: com.google.common.collect.ImmutableMultimap.1
            final java.util.Iterator<? extends java.util.Map.Entry<K, ? extends com.google.common.collect.ImmutableCollection<V>>> asMapItr;
            K currentKey = null;
            java.util.Iterator<V> valueItr = com.google.common.collect.Iterators.emptyIterator();

            {
                this.asMapItr = com.google.common.collect.ImmutableMultimap.this.map.entrySet().iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.valueItr.hasNext() || this.asMapItr.hasNext();
            }

            @Override // java.util.Iterator
            public java.util.Map.Entry<K, V> next() {
                if (!this.valueItr.hasNext()) {
                    java.util.Map.Entry<K, ? extends com.google.common.collect.ImmutableCollection<V>> entry = this.asMapItr.next();
                    this.currentKey = entry.getKey();
                    this.valueItr = entry.getValue().iterator();
                }
                return com.google.common.collect.Maps.immutableEntry(this.currentKey, this.valueItr.next());
            }
        };
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public com.google.common.collect.ImmutableMultiset<K> keys() {
        return (com.google.common.collect.ImmutableMultiset) super.keys();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.AbstractMultimap
    public com.google.common.collect.ImmutableMultiset<K> createKeys() {
        return new com.google.common.collect.ImmutableMultimap.Keys();
    }

    class Keys extends com.google.common.collect.ImmutableMultiset<K> {
        Keys() {
        }

        @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
            return com.google.common.collect.ImmutableMultimap.this.containsKey(object);
        }

        @Override // com.google.common.collect.Multiset
        public int count(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object element) {
            java.util.Collection<V> values = com.google.common.collect.ImmutableMultimap.this.map.get(element);
            if (values == null) {
                return 0;
            }
            return values.size();
        }

        @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.Multiset
        public com.google.common.collect.ImmutableSet<K> elementSet() {
            return com.google.common.collect.ImmutableMultimap.this.keySet();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
        public int size() {
            return com.google.common.collect.ImmutableMultimap.this.size();
        }

        @Override // com.google.common.collect.ImmutableMultiset
        com.google.common.collect.Multiset.Entry<K> getEntry(int index) {
            java.util.Map.Entry<K, ? extends java.util.Collection<V>> entry = com.google.common.collect.ImmutableMultimap.this.map.entrySet().asList().get(index);
            return com.google.common.collect.Multisets.immutableEntry(entry.getKey(), entry.getValue().size());
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return true;
        }

        @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
        java.lang.Object writeReplace() {
            return new com.google.common.collect.ImmutableMultimap.KeysSerializedForm(com.google.common.collect.ImmutableMultimap.this);
        }
    }

    private static final class KeysSerializedForm implements java.io.Serializable {
        final com.google.common.collect.ImmutableMultimap<?, ?> multimap;

        KeysSerializedForm(com.google.common.collect.ImmutableMultimap<?, ?> multimap) {
            this.multimap = multimap;
        }

        java.lang.Object readResolve() {
            return this.multimap.keys();
        }
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public com.google.common.collect.ImmutableCollection<V> values() {
        return (com.google.common.collect.ImmutableCollection) super.values();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.AbstractMultimap
    public com.google.common.collect.ImmutableCollection<V> createValues() {
        return new com.google.common.collect.ImmutableMultimap.Values(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.AbstractMultimap
    public com.google.common.collect.UnmodifiableIterator<V> valueIterator() {
        return new com.google.common.collect.UnmodifiableIterator<V>() { // from class: com.google.common.collect.ImmutableMultimap.2
            java.util.Iterator<? extends com.google.common.collect.ImmutableCollection<V>> valueCollectionItr;
            java.util.Iterator<V> valueItr = com.google.common.collect.Iterators.emptyIterator();

            {
                this.valueCollectionItr = com.google.common.collect.ImmutableMultimap.this.map.values().iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.valueItr.hasNext() || this.valueCollectionItr.hasNext();
            }

            @Override // java.util.Iterator
            public V next() {
                if (!this.valueItr.hasNext()) {
                    this.valueItr = this.valueCollectionItr.next().iterator();
                }
                return this.valueItr.next();
            }
        };
    }

    private static final class Values<K, V> extends com.google.common.collect.ImmutableCollection<V> {
        private static final long serialVersionUID = 0;
        private final transient com.google.common.collect.ImmutableMultimap<K, V> multimap;

        Values(com.google.common.collect.ImmutableMultimap<K, V> multimap) {
            this.multimap = multimap;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
            return this.multimap.containsValue(object);
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.SortedIterable
        public com.google.common.collect.UnmodifiableIterator<V> iterator() {
            return this.multimap.valueIterator();
        }

        @Override // com.google.common.collect.ImmutableCollection
        int copyIntoArray(java.lang.Object[] dst, int offset) {
            com.google.common.collect.UnmodifiableIterator<? extends com.google.common.collect.ImmutableCollection<V>> it = this.multimap.map.values().iterator();
            while (it.hasNext()) {
                com.google.common.collect.ImmutableCollection<V> valueCollection = it.next();
                offset = valueCollection.copyIntoArray(dst, offset);
            }
            return offset;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.multimap.size();
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return true;
        }
    }
}
