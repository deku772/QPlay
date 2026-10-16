package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class FilteredEntryMultimap<K, V> extends com.google.common.collect.AbstractMultimap<K, V> implements com.google.common.collect.FilteredMultimap<K, V> {
    final com.google.common.base.Predicate<? super java.util.Map.Entry<K, V>> predicate;
    final com.google.common.collect.Multimap<K, V> unfiltered;

    FilteredEntryMultimap(com.google.common.collect.Multimap<K, V> unfiltered, com.google.common.base.Predicate<? super java.util.Map.Entry<K, V>> predicate) {
        this.unfiltered = (com.google.common.collect.Multimap) com.google.common.base.Preconditions.checkNotNull(unfiltered);
        this.predicate = (com.google.common.base.Predicate) com.google.common.base.Preconditions.checkNotNull(predicate);
    }

    @Override // com.google.common.collect.FilteredMultimap
    public com.google.common.collect.Multimap<K, V> unfiltered() {
        return this.unfiltered;
    }

    @Override // com.google.common.collect.FilteredMultimap
    public com.google.common.base.Predicate<? super java.util.Map.Entry<K, V>> entryPredicate() {
        return this.predicate;
    }

    @Override // com.google.common.collect.Multimap
    public int size() {
        return entries().size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean satisfies(K key, V value) {
        return this.predicate.apply(com.google.common.collect.Maps.immutableEntry(key, value));
    }

    final class ValuePredicate implements com.google.common.base.Predicate<V> {
        private final K key;

        ValuePredicate(K key) {
            this.key = key;
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(@org.checkerframework.checker.nullness.compatqual.NullableDecl V value) {
            return com.google.common.collect.FilteredEntryMultimap.this.satisfies(this.key, value);
        }
    }

    static <E> java.util.Collection<E> filterCollection(java.util.Collection<E> collection, com.google.common.base.Predicate<? super E> predicate) {
        if (collection instanceof java.util.Set) {
            return com.google.common.collect.Sets.filter((java.util.Set) collection, predicate);
        }
        return com.google.common.collect.Collections2.filter(collection, predicate);
    }

    @Override // com.google.common.collect.Multimap
    public boolean containsKey(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
        return asMap().get(key) != null;
    }

    @Override // com.google.common.collect.Multimap
    public java.util.Collection<V> removeAll(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
        return (java.util.Collection) com.google.common.base.MoreObjects.firstNonNull(asMap().remove(key), unmodifiableEmptyCollection());
    }

    java.util.Collection<V> unmodifiableEmptyCollection() {
        if (this.unfiltered instanceof com.google.common.collect.SetMultimap) {
            return java.util.Collections.emptySet();
        }
        return java.util.Collections.emptyList();
    }

    @Override // com.google.common.collect.Multimap
    public void clear() {
        entries().clear();
    }

    @Override // com.google.common.collect.Multimap
    public java.util.Collection<V> get(K key) {
        return filterCollection(this.unfiltered.get(key), new com.google.common.collect.FilteredEntryMultimap.ValuePredicate(key));
    }

    @Override // com.google.common.collect.AbstractMultimap
    java.util.Collection<java.util.Map.Entry<K, V>> createEntries() {
        return filterCollection(this.unfiltered.entries(), this.predicate);
    }

    @Override // com.google.common.collect.AbstractMultimap
    java.util.Collection<V> createValues() {
        return new com.google.common.collect.FilteredMultimapValues(this);
    }

    @Override // com.google.common.collect.AbstractMultimap
    java.util.Iterator<java.util.Map.Entry<K, V>> entryIterator() {
        throw new java.lang.AssertionError("should never be called");
    }

    @Override // com.google.common.collect.AbstractMultimap
    java.util.Map<K, java.util.Collection<V>> createAsMap() {
        return new com.google.common.collect.FilteredEntryMultimap.AsMap();
    }

    @Override // com.google.common.collect.AbstractMultimap
    java.util.Set<K> createKeySet() {
        return asMap().keySet();
    }

    boolean removeEntriesIf(com.google.common.base.Predicate<? super java.util.Map.Entry<K, java.util.Collection<V>>> predicate) {
        java.util.Iterator<java.util.Map.Entry<K, java.util.Collection<V>>> entryIterator = this.unfiltered.asMap().entrySet().iterator();
        boolean changed = false;
        while (entryIterator.hasNext()) {
            java.util.Map.Entry<K, java.util.Collection<V>> entry = entryIterator.next();
            K key = entry.getKey();
            java.util.Collection<V> collection = filterCollection(entry.getValue(), new com.google.common.collect.FilteredEntryMultimap.ValuePredicate(key));
            if (!collection.isEmpty() && predicate.apply(com.google.common.collect.Maps.immutableEntry(key, collection))) {
                if (collection.size() == entry.getValue().size()) {
                    entryIterator.remove();
                } else {
                    collection.clear();
                }
                changed = true;
            }
        }
        return changed;
    }

    class AsMap extends com.google.common.collect.Maps.ViewCachingAbstractMap<K, java.util.Collection<V>> {
        AsMap() {
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
            return get(key) != null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            com.google.common.collect.FilteredEntryMultimap.this.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public java.util.Collection<V> get(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
            java.util.Collection<V> result = com.google.common.collect.FilteredEntryMultimap.this.unfiltered.asMap().get(key);
            if (result == null) {
                return null;
            }
            java.util.Collection<V> result2 = com.google.common.collect.FilteredEntryMultimap.filterCollection(result, new com.google.common.collect.FilteredEntryMultimap.ValuePredicate(key));
            if (result2.isEmpty()) {
                return null;
            }
            return result2;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public java.util.Collection<V> remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
            java.util.Collection<V> collection = com.google.common.collect.FilteredEntryMultimap.this.unfiltered.asMap().get(key);
            if (collection == null) {
                return null;
            }
            java.util.List<V> result = com.google.common.collect.Lists.newArrayList();
            java.util.Iterator<V> itr = collection.iterator();
            while (itr.hasNext()) {
                V v = itr.next();
                if (com.google.common.collect.FilteredEntryMultimap.this.satisfies(key, v)) {
                    itr.remove();
                    result.add(v);
                }
            }
            if (result.isEmpty()) {
                return null;
            }
            if (com.google.common.collect.FilteredEntryMultimap.this.unfiltered instanceof com.google.common.collect.SetMultimap) {
                return java.util.Collections.unmodifiableSet(com.google.common.collect.Sets.newLinkedHashSet(result));
            }
            return java.util.Collections.unmodifiableList(result);
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        java.util.Set<K> createKeySet() {
            return new com.google.common.collect.Maps.KeySet<K, java.util.Collection<V>>() { // from class: com.google.common.collect.FilteredEntryMultimap.AsMap.1KeySetImpl
                @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean removeAll(java.util.Collection<?> c) {
                    return com.google.common.collect.FilteredEntryMultimap.this.removeEntriesIf(com.google.common.collect.Maps.keyPredicateOnEntries(com.google.common.base.Predicates.in(c)));
                }

                @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean retainAll(java.util.Collection<?> c) {
                    return com.google.common.collect.FilteredEntryMultimap.this.removeEntriesIf(com.google.common.collect.Maps.keyPredicateOnEntries(com.google.common.base.Predicates.not(com.google.common.base.Predicates.in(c))));
                }

                @Override // com.google.common.collect.Maps.KeySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
                    return com.google.common.collect.FilteredEntryMultimap.AsMap.this.remove(o) != null;
                }
            };
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        java.util.Set<java.util.Map.Entry<K, java.util.Collection<V>>> createEntrySet() {
            return new com.google.common.collect.Maps.EntrySet<K, java.util.Collection<V>>() { // from class: com.google.common.collect.FilteredEntryMultimap.AsMap.1EntrySetImpl
                @Override // com.google.common.collect.Maps.EntrySet
                java.util.Map<K, java.util.Collection<V>> map() {
                    return com.google.common.collect.FilteredEntryMultimap.AsMap.this;
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public java.util.Iterator<java.util.Map.Entry<K, java.util.Collection<V>>> iterator() {
                    return new com.google.common.collect.AbstractIterator<java.util.Map.Entry<K, java.util.Collection<V>>>() { // from class: com.google.common.collect.FilteredEntryMultimap.AsMap.1EntrySetImpl.1
                        final java.util.Iterator<java.util.Map.Entry<K, java.util.Collection<V>>> backingIterator;

                        {
                            this.backingIterator = com.google.common.collect.FilteredEntryMultimap.this.unfiltered.asMap().entrySet().iterator();
                        }

                        /* JADX INFO: Access modifiers changed from: protected */
                        @Override // com.google.common.collect.AbstractIterator
                        public java.util.Map.Entry<K, java.util.Collection<V>> computeNext() {
                            while (this.backingIterator.hasNext()) {
                                java.util.Map.Entry<K, java.util.Collection<V>> entry = this.backingIterator.next();
                                K key = entry.getKey();
                                java.util.Collection<V> collection = com.google.common.collect.FilteredEntryMultimap.filterCollection(entry.getValue(), new com.google.common.collect.FilteredEntryMultimap.ValuePredicate(key));
                                if (!collection.isEmpty()) {
                                    return com.google.common.collect.Maps.immutableEntry(key, collection);
                                }
                            }
                            return endOfData();
                        }
                    };
                }

                @Override // com.google.common.collect.Maps.EntrySet, com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean removeAll(java.util.Collection<?> c) {
                    return com.google.common.collect.FilteredEntryMultimap.this.removeEntriesIf(com.google.common.base.Predicates.in(c));
                }

                @Override // com.google.common.collect.Maps.EntrySet, com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean retainAll(java.util.Collection<?> c) {
                    return com.google.common.collect.FilteredEntryMultimap.this.removeEntriesIf(com.google.common.base.Predicates.not(com.google.common.base.Predicates.in(c)));
                }

                @Override // com.google.common.collect.Maps.EntrySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public int size() {
                    return com.google.common.collect.Iterators.size(iterator());
                }
            };
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        java.util.Collection<java.util.Collection<V>> createValues() {
            return new com.google.common.collect.Maps.Values<K, java.util.Collection<V>>() { // from class: com.google.common.collect.FilteredEntryMultimap.AsMap.1ValuesImpl
                @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
                public boolean remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
                    if (o instanceof java.util.Collection) {
                        java.util.Collection<?> c = (java.util.Collection) o;
                        java.util.Iterator<java.util.Map.Entry<K, java.util.Collection<V>>> entryIterator = com.google.common.collect.FilteredEntryMultimap.this.unfiltered.asMap().entrySet().iterator();
                        while (entryIterator.hasNext()) {
                            java.util.Map.Entry<K, java.util.Collection<V>> entry = entryIterator.next();
                            K key = entry.getKey();
                            java.util.Collection<V> collection = com.google.common.collect.FilteredEntryMultimap.filterCollection(entry.getValue(), new com.google.common.collect.FilteredEntryMultimap.ValuePredicate(key));
                            if (!collection.isEmpty() && c.equals(collection)) {
                                if (collection.size() == entry.getValue().size()) {
                                    entryIterator.remove();
                                    return true;
                                }
                                collection.clear();
                                return true;
                            }
                        }
                        return false;
                    }
                    return false;
                }

                @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
                public boolean removeAll(java.util.Collection<?> c) {
                    return com.google.common.collect.FilteredEntryMultimap.this.removeEntriesIf(com.google.common.collect.Maps.valuePredicateOnEntries(com.google.common.base.Predicates.in(c)));
                }

                @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
                public boolean retainAll(java.util.Collection<?> c) {
                    return com.google.common.collect.FilteredEntryMultimap.this.removeEntriesIf(com.google.common.collect.Maps.valuePredicateOnEntries(com.google.common.base.Predicates.not(com.google.common.base.Predicates.in(c))));
                }
            };
        }
    }

    @Override // com.google.common.collect.AbstractMultimap
    com.google.common.collect.Multiset<K> createKeys() {
        return new com.google.common.collect.FilteredEntryMultimap.Keys();
    }

    class Keys extends com.google.common.collect.Multimaps.Keys<K, V> {
        Keys() {
            super(com.google.common.collect.FilteredEntryMultimap.this);
        }

        @Override // com.google.common.collect.Multimaps.Keys, com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
        public int remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key, int occurrences) {
            com.google.common.collect.CollectPreconditions.checkNonnegative(occurrences, "occurrences");
            if (occurrences == 0) {
                return count(key);
            }
            java.util.Collection<V> collection = com.google.common.collect.FilteredEntryMultimap.this.unfiltered.asMap().get(key);
            if (collection == null) {
                return 0;
            }
            int oldCount = 0;
            java.util.Iterator<V> itr = collection.iterator();
            while (itr.hasNext()) {
                V v = itr.next();
                if (com.google.common.collect.FilteredEntryMultimap.this.satisfies(key, v) && (oldCount = oldCount + 1) <= occurrences) {
                    itr.remove();
                }
            }
            return oldCount;
        }

        @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
        public java.util.Set<com.google.common.collect.Multiset.Entry<K>> entrySet() {
            return new com.google.common.collect.Multisets.EntrySet<K>() { // from class: com.google.common.collect.FilteredEntryMultimap.Keys.1
                @Override // com.google.common.collect.Multisets.EntrySet
                com.google.common.collect.Multiset<K> multiset() {
                    return com.google.common.collect.FilteredEntryMultimap.Keys.this;
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public java.util.Iterator<com.google.common.collect.Multiset.Entry<K>> iterator() {
                    return com.google.common.collect.FilteredEntryMultimap.Keys.this.entryIterator();
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public int size() {
                    return com.google.common.collect.FilteredEntryMultimap.this.keySet().size();
                }

                private boolean removeEntriesIf(final com.google.common.base.Predicate<? super com.google.common.collect.Multiset.Entry<K>> predicate) {
                    return com.google.common.collect.FilteredEntryMultimap.this.removeEntriesIf(new com.google.common.base.Predicate<java.util.Map.Entry<K, java.util.Collection<V>>>(this) { // from class: com.google.common.collect.FilteredEntryMultimap.Keys.1.1
                        @Override // com.google.common.base.Predicate
                        public boolean apply(java.util.Map.Entry<K, java.util.Collection<V>> entry) {
                            return predicate.apply(com.google.common.collect.Multisets.immutableEntry(entry.getKey(), entry.getValue().size()));
                        }
                    });
                }

                @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean removeAll(java.util.Collection<?> c) {
                    return removeEntriesIf(com.google.common.base.Predicates.in(c));
                }

                @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean retainAll(java.util.Collection<?> c) {
                    return removeEntriesIf(com.google.common.base.Predicates.not(com.google.common.base.Predicates.in(c)));
                }
            };
        }
    }
}
