package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class FilteredKeyMultimap<K, V> extends com.google.common.collect.AbstractMultimap<K, V> implements com.google.common.collect.FilteredMultimap<K, V> {
    final com.google.common.base.Predicate<? super K> keyPredicate;
    final com.google.common.collect.Multimap<K, V> unfiltered;

    FilteredKeyMultimap(com.google.common.collect.Multimap<K, V> unfiltered, com.google.common.base.Predicate<? super K> keyPredicate) {
        this.unfiltered = (com.google.common.collect.Multimap) com.google.common.base.Preconditions.checkNotNull(unfiltered);
        this.keyPredicate = (com.google.common.base.Predicate) com.google.common.base.Preconditions.checkNotNull(keyPredicate);
    }

    public com.google.common.collect.Multimap<K, V> unfiltered() {
        return this.unfiltered;
    }

    @Override // com.google.common.collect.FilteredMultimap
    public com.google.common.base.Predicate<? super java.util.Map.Entry<K, V>> entryPredicate() {
        return com.google.common.collect.Maps.keyPredicateOnEntries(this.keyPredicate);
    }

    @Override // com.google.common.collect.Multimap
    public int size() {
        int size = 0;
        for (java.util.Collection<V> collection : asMap().values()) {
            size += collection.size();
        }
        return size;
    }

    @Override // com.google.common.collect.Multimap
    public boolean containsKey(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
        if (this.unfiltered.containsKey(key)) {
            return this.keyPredicate.apply(key);
        }
        return false;
    }

    @Override // com.google.common.collect.Multimap
    public java.util.Collection<V> removeAll(java.lang.Object key) {
        return containsKey(key) ? this.unfiltered.removeAll(key) : unmodifiableEmptyCollection();
    }

    java.util.Collection<V> unmodifiableEmptyCollection() {
        if (this.unfiltered instanceof com.google.common.collect.SetMultimap) {
            return com.google.common.collect.ImmutableSet.of();
        }
        return com.google.common.collect.ImmutableList.of();
    }

    @Override // com.google.common.collect.Multimap
    public void clear() {
        keySet().clear();
    }

    @Override // com.google.common.collect.AbstractMultimap
    java.util.Set<K> createKeySet() {
        return com.google.common.collect.Sets.filter(this.unfiltered.keySet(), this.keyPredicate);
    }

    @Override // com.google.common.collect.Multimap
    public java.util.Collection<V> get(K key) {
        if (this.keyPredicate.apply(key)) {
            return this.unfiltered.get(key);
        }
        if (this.unfiltered instanceof com.google.common.collect.SetMultimap) {
            return new com.google.common.collect.FilteredKeyMultimap.AddRejectingSet(key);
        }
        return new com.google.common.collect.FilteredKeyMultimap.AddRejectingList(key);
    }

    static class AddRejectingSet<K, V> extends com.google.common.collect.ForwardingSet<V> {
        final K key;

        AddRejectingSet(K key) {
            this.key = key;
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Queue
        public boolean add(V element) {
            java.lang.String strValueOf = java.lang.String.valueOf(this.key);
            throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 32).append("Key does not satisfy predicate: ").append(strValueOf).toString());
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection
        public boolean addAll(java.util.Collection<? extends V> collection) {
            com.google.common.base.Preconditions.checkNotNull(collection);
            java.lang.String strValueOf = java.lang.String.valueOf(this.key);
            throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 32).append("Key does not satisfy predicate: ").append(strValueOf).toString());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        public java.util.Set<V> delegate() {
            return java.util.Collections.emptySet();
        }
    }

    static class AddRejectingList<K, V> extends com.google.common.collect.ForwardingList<V> {
        final K key;

        AddRejectingList(K key) {
            this.key = key;
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Queue
        public boolean add(V v) {
            add(0, v);
            return true;
        }

        @Override // com.google.common.collect.ForwardingList, java.util.List
        public void add(int index, V element) {
            com.google.common.base.Preconditions.checkPositionIndex(index, 0);
            java.lang.String strValueOf = java.lang.String.valueOf(this.key);
            throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 32).append("Key does not satisfy predicate: ").append(strValueOf).toString());
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection
        public boolean addAll(java.util.Collection<? extends V> collection) {
            addAll(0, collection);
            return true;
        }

        @Override // com.google.common.collect.ForwardingList, java.util.List
        public boolean addAll(int index, java.util.Collection<? extends V> elements) {
            com.google.common.base.Preconditions.checkNotNull(elements);
            com.google.common.base.Preconditions.checkPositionIndex(index, 0);
            java.lang.String strValueOf = java.lang.String.valueOf(this.key);
            throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 32).append("Key does not satisfy predicate: ").append(strValueOf).toString());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingList, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        public java.util.List<V> delegate() {
            return java.util.Collections.emptyList();
        }
    }

    @Override // com.google.common.collect.AbstractMultimap
    java.util.Iterator<java.util.Map.Entry<K, V>> entryIterator() {
        throw new java.lang.AssertionError("should never be called");
    }

    @Override // com.google.common.collect.AbstractMultimap
    java.util.Collection<java.util.Map.Entry<K, V>> createEntries() {
        return new com.google.common.collect.FilteredKeyMultimap.Entries();
    }

    class Entries extends com.google.common.collect.ForwardingCollection<java.util.Map.Entry<K, V>> {
        Entries() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        public java.util.Collection<java.util.Map.Entry<K, V>> delegate() {
            return com.google.common.collect.Collections2.filter(com.google.common.collect.FilteredKeyMultimap.this.unfiltered.entries(), com.google.common.collect.FilteredKeyMultimap.this.entryPredicate());
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
            if (obj instanceof java.util.Map.Entry) {
                java.util.Map.Entry entry = (java.util.Map.Entry) obj;
                if (com.google.common.collect.FilteredKeyMultimap.this.unfiltered.containsKey(entry.getKey()) && com.google.common.collect.FilteredKeyMultimap.this.keyPredicate.apply((java.lang.Object) entry.getKey())) {
                    return com.google.common.collect.FilteredKeyMultimap.this.unfiltered.remove(entry.getKey(), entry.getValue());
                }
                return false;
            }
            return false;
        }
    }

    @Override // com.google.common.collect.AbstractMultimap
    java.util.Collection<V> createValues() {
        return new com.google.common.collect.FilteredMultimapValues(this);
    }

    @Override // com.google.common.collect.AbstractMultimap
    java.util.Map<K, java.util.Collection<V>> createAsMap() {
        return com.google.common.collect.Maps.filterKeys(this.unfiltered.asMap(), this.keyPredicate);
    }

    @Override // com.google.common.collect.AbstractMultimap
    com.google.common.collect.Multiset<K> createKeys() {
        return com.google.common.collect.Multisets.filter(this.unfiltered.keys(), this.keyPredicate);
    }
}
