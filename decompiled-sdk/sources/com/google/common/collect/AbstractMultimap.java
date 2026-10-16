package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
abstract class AbstractMultimap<K, V> implements com.google.common.collect.Multimap<K, V> {

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private transient java.util.Map<K, java.util.Collection<V>> asMap;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private transient java.util.Collection<java.util.Map.Entry<K, V>> entries;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private transient java.util.Set<K> keySet;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private transient com.google.common.collect.Multiset<K> keys;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private transient java.util.Collection<V> values;

    abstract java.util.Map<K, java.util.Collection<V>> createAsMap();

    abstract java.util.Collection<java.util.Map.Entry<K, V>> createEntries();

    abstract java.util.Set<K> createKeySet();

    abstract com.google.common.collect.Multiset<K> createKeys();

    abstract java.util.Collection<V> createValues();

    abstract java.util.Iterator<java.util.Map.Entry<K, V>> entryIterator();

    AbstractMultimap() {
    }

    @Override // com.google.common.collect.Multimap
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // com.google.common.collect.Multimap
    public boolean containsValue(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object value) {
        for (java.util.Collection<V> collection : asMap().values()) {
            if (collection.contains(value)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.collect.Multimap
    public boolean containsEntry(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object value) {
        java.util.Collection<V> collection = asMap().get(key);
        return collection != null && collection.contains(value);
    }

    @Override // com.google.common.collect.Multimap
    public boolean remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object value) {
        java.util.Collection<V> collection = asMap().get(key);
        return collection != null && collection.remove(value);
    }

    @Override // com.google.common.collect.Multimap
    public boolean put(@org.checkerframework.checker.nullness.compatqual.NullableDecl K key, @org.checkerframework.checker.nullness.compatqual.NullableDecl V value) {
        return get(key).add(value);
    }

    @Override // com.google.common.collect.Multimap
    public boolean putAll(@org.checkerframework.checker.nullness.compatqual.NullableDecl K key, java.lang.Iterable<? extends V> values) {
        com.google.common.base.Preconditions.checkNotNull(values);
        if (values instanceof java.util.Collection) {
            java.util.Collection<? extends V> valueCollection = (java.util.Collection) values;
            return !valueCollection.isEmpty() && get(key).addAll(valueCollection);
        }
        java.util.Iterator<? extends V> valueItr = values.iterator();
        return valueItr.hasNext() && com.google.common.collect.Iterators.addAll(get(key), valueItr);
    }

    @Override // com.google.common.collect.Multimap
    public boolean putAll(com.google.common.collect.Multimap<? extends K, ? extends V> multimap) {
        boolean changed = false;
        for (java.util.Map.Entry<? extends K, ? extends V> entry : multimap.entries()) {
            changed |= put(entry.getKey(), entry.getValue());
        }
        return changed;
    }

    @Override // com.google.common.collect.Multimap
    public java.util.Collection<V> replaceValues(@org.checkerframework.checker.nullness.compatqual.NullableDecl K key, java.lang.Iterable<? extends V> values) {
        com.google.common.base.Preconditions.checkNotNull(values);
        java.util.Collection<V> result = removeAll(key);
        putAll(key, values);
        return result;
    }

    @Override // com.google.common.collect.Multimap
    public java.util.Collection<java.util.Map.Entry<K, V>> entries() {
        java.util.Collection<java.util.Map.Entry<K, V>> result = this.entries;
        if (result != null) {
            return result;
        }
        java.util.Collection<java.util.Map.Entry<K, V>> collectionCreateEntries = createEntries();
        this.entries = collectionCreateEntries;
        return collectionCreateEntries;
    }

    class Entries extends com.google.common.collect.Multimaps.Entries<K, V> {
        Entries() {
        }

        @Override // com.google.common.collect.Multimaps.Entries
        com.google.common.collect.Multimap<K, V> multimap() {
            return com.google.common.collect.AbstractMultimap.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public java.util.Iterator<java.util.Map.Entry<K, V>> iterator() {
            return com.google.common.collect.AbstractMultimap.this.entryIterator();
        }
    }

    class EntrySet extends com.google.common.collect.AbstractMultimap<K, V>.Entries implements java.util.Set<java.util.Map.Entry<K, V>> {
        EntrySet(com.google.common.collect.AbstractMultimap this$0) {
            super();
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return com.google.common.collect.Sets.hashCodeImpl(this);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
            return com.google.common.collect.Sets.equalsImpl(this, obj);
        }
    }

    @Override // com.google.common.collect.Multimap
    public java.util.Set<K> keySet() {
        java.util.Set<K> result = this.keySet;
        if (result != null) {
            return result;
        }
        java.util.Set<K> setCreateKeySet = createKeySet();
        this.keySet = setCreateKeySet;
        return setCreateKeySet;
    }

    @Override // com.google.common.collect.Multimap
    public com.google.common.collect.Multiset<K> keys() {
        com.google.common.collect.Multiset<K> result = this.keys;
        if (result != null) {
            return result;
        }
        com.google.common.collect.Multiset<K> multisetCreateKeys = createKeys();
        this.keys = multisetCreateKeys;
        return multisetCreateKeys;
    }

    @Override // com.google.common.collect.Multimap
    public java.util.Collection<V> values() {
        java.util.Collection<V> result = this.values;
        if (result != null) {
            return result;
        }
        java.util.Collection<V> collectionCreateValues = createValues();
        this.values = collectionCreateValues;
        return collectionCreateValues;
    }

    class Values extends java.util.AbstractCollection<V> {
        Values() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public java.util.Iterator<V> iterator() {
            return com.google.common.collect.AbstractMultimap.this.valueIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return com.google.common.collect.AbstractMultimap.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
            return com.google.common.collect.AbstractMultimap.this.containsValue(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            com.google.common.collect.AbstractMultimap.this.clear();
        }
    }

    java.util.Iterator<V> valueIterator() {
        return com.google.common.collect.Maps.valueIterator(entries().iterator());
    }

    @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    public java.util.Map<K, java.util.Collection<V>> asMap() {
        java.util.Map<K, java.util.Collection<V>> result = this.asMap;
        if (result != null) {
            return result;
        }
        java.util.Map<K, java.util.Collection<V>> mapCreateAsMap = createAsMap();
        this.asMap = mapCreateAsMap;
        return mapCreateAsMap;
    }

    @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
        return com.google.common.collect.Multimaps.equalsImpl(this, object);
    }

    @Override // com.google.common.collect.Multimap
    public int hashCode() {
        return asMap().hashCode();
    }

    public java.lang.String toString() {
        return asMap().toString();
    }
}
