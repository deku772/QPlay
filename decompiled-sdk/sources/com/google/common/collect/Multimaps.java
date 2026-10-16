package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Multimaps {
    private Multimaps() {
    }

    public static <K, V> com.google.common.collect.Multimap<K, V> newMultimap(java.util.Map<K, java.util.Collection<V>> map, com.google.common.base.Supplier<? extends java.util.Collection<V>> factory) {
        return new com.google.common.collect.Multimaps.CustomMultimap(map, factory);
    }

    private static class CustomMultimap<K, V> extends com.google.common.collect.AbstractMapBasedMultimap<K, V> {
        private static final long serialVersionUID = 0;
        transient com.google.common.base.Supplier<? extends java.util.Collection<V>> factory;

        CustomMultimap(java.util.Map<K, java.util.Collection<V>> map, com.google.common.base.Supplier<? extends java.util.Collection<V>> factory) {
            super(map);
            this.factory = (com.google.common.base.Supplier) com.google.common.base.Preconditions.checkNotNull(factory);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        java.util.Set<K> createKeySet() {
            return createMaybeNavigableKeySet();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        java.util.Map<K, java.util.Collection<V>> createAsMap() {
            return createMaybeNavigableAsMap();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap
        protected java.util.Collection<V> createCollection() {
            return this.factory.get();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap
        <E> java.util.Collection<E> unmodifiableCollectionSubclass(java.util.Collection<E> collection) {
            if (collection instanceof java.util.NavigableSet) {
                return com.google.common.collect.Sets.unmodifiableNavigableSet((java.util.NavigableSet) collection);
            }
            if (collection instanceof java.util.SortedSet) {
                return java.util.Collections.unmodifiableSortedSet((java.util.SortedSet) collection);
            }
            if (collection instanceof java.util.Set) {
                return java.util.Collections.unmodifiableSet((java.util.Set) collection);
            }
            if (collection instanceof java.util.List) {
                return java.util.Collections.unmodifiableList((java.util.List) collection);
            }
            return java.util.Collections.unmodifiableCollection(collection);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap
        java.util.Collection<V> wrapCollection(K key, java.util.Collection<V> collection) {
            if (collection instanceof java.util.List) {
                return wrapList(key, (java.util.List) collection, null);
            }
            if (collection instanceof java.util.NavigableSet) {
                return new com.google.common.collect.AbstractMapBasedMultimap.WrappedNavigableSet(key, (java.util.NavigableSet) collection, null);
            }
            if (collection instanceof java.util.SortedSet) {
                return new com.google.common.collect.AbstractMapBasedMultimap.WrappedSortedSet(key, (java.util.SortedSet) collection, null);
            }
            if (collection instanceof java.util.Set) {
                return new com.google.common.collect.AbstractMapBasedMultimap.WrappedSet(key, (java.util.Set) collection);
            }
            return new com.google.common.collect.AbstractMapBasedMultimap.WrappedCollection(key, collection, null);
        }

        private void writeObject(java.io.ObjectOutputStream stream) throws java.io.IOException {
            stream.defaultWriteObject();
            stream.writeObject(this.factory);
            stream.writeObject(backingMap());
        }

        private void readObject(java.io.ObjectInputStream stream) throws java.lang.ClassNotFoundException, java.io.IOException {
            stream.defaultReadObject();
            this.factory = (com.google.common.base.Supplier) stream.readObject();
            java.util.Map<K, java.util.Collection<V>> map = (java.util.Map) stream.readObject();
            setMap(map);
        }
    }

    public static <K, V> com.google.common.collect.ListMultimap<K, V> newListMultimap(java.util.Map<K, java.util.Collection<V>> map, com.google.common.base.Supplier<? extends java.util.List<V>> factory) {
        return new com.google.common.collect.Multimaps.CustomListMultimap(map, factory);
    }

    private static class CustomListMultimap<K, V> extends com.google.common.collect.AbstractListMultimap<K, V> {
        private static final long serialVersionUID = 0;
        transient com.google.common.base.Supplier<? extends java.util.List<V>> factory;

        CustomListMultimap(java.util.Map<K, java.util.Collection<V>> map, com.google.common.base.Supplier<? extends java.util.List<V>> factory) {
            super(map);
            this.factory = (com.google.common.base.Supplier) com.google.common.base.Preconditions.checkNotNull(factory);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        java.util.Set<K> createKeySet() {
            return createMaybeNavigableKeySet();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        java.util.Map<K, java.util.Collection<V>> createAsMap() {
            return createMaybeNavigableAsMap();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.AbstractListMultimap, com.google.common.collect.AbstractMapBasedMultimap
        public java.util.List<V> createCollection() {
            return this.factory.get();
        }

        private void writeObject(java.io.ObjectOutputStream stream) throws java.io.IOException {
            stream.defaultWriteObject();
            stream.writeObject(this.factory);
            stream.writeObject(backingMap());
        }

        private void readObject(java.io.ObjectInputStream stream) throws java.lang.ClassNotFoundException, java.io.IOException {
            stream.defaultReadObject();
            this.factory = (com.google.common.base.Supplier) stream.readObject();
            java.util.Map<K, java.util.Collection<V>> map = (java.util.Map) stream.readObject();
            setMap(map);
        }
    }

    public static <K, V> com.google.common.collect.SetMultimap<K, V> newSetMultimap(java.util.Map<K, java.util.Collection<V>> map, com.google.common.base.Supplier<? extends java.util.Set<V>> factory) {
        return new com.google.common.collect.Multimaps.CustomSetMultimap(map, factory);
    }

    private static class CustomSetMultimap<K, V> extends com.google.common.collect.AbstractSetMultimap<K, V> {
        private static final long serialVersionUID = 0;
        transient com.google.common.base.Supplier<? extends java.util.Set<V>> factory;

        CustomSetMultimap(java.util.Map<K, java.util.Collection<V>> map, com.google.common.base.Supplier<? extends java.util.Set<V>> factory) {
            super(map);
            this.factory = (com.google.common.base.Supplier) com.google.common.base.Preconditions.checkNotNull(factory);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        java.util.Set<K> createKeySet() {
            return createMaybeNavigableKeySet();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        java.util.Map<K, java.util.Collection<V>> createAsMap() {
            return createMaybeNavigableAsMap();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        public java.util.Set<V> createCollection() {
            return this.factory.get();
        }

        @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        <E> java.util.Collection<E> unmodifiableCollectionSubclass(java.util.Collection<E> collection) {
            if (collection instanceof java.util.NavigableSet) {
                return com.google.common.collect.Sets.unmodifiableNavigableSet((java.util.NavigableSet) collection);
            }
            if (collection instanceof java.util.SortedSet) {
                return java.util.Collections.unmodifiableSortedSet((java.util.SortedSet) collection);
            }
            return java.util.Collections.unmodifiableSet((java.util.Set) collection);
        }

        @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        java.util.Collection<V> wrapCollection(K key, java.util.Collection<V> collection) {
            if (collection instanceof java.util.NavigableSet) {
                return new com.google.common.collect.AbstractMapBasedMultimap.WrappedNavigableSet(key, (java.util.NavigableSet) collection, null);
            }
            if (collection instanceof java.util.SortedSet) {
                return new com.google.common.collect.AbstractMapBasedMultimap.WrappedSortedSet(key, (java.util.SortedSet) collection, null);
            }
            return new com.google.common.collect.AbstractMapBasedMultimap.WrappedSet(key, (java.util.Set) collection);
        }

        private void writeObject(java.io.ObjectOutputStream stream) throws java.io.IOException {
            stream.defaultWriteObject();
            stream.writeObject(this.factory);
            stream.writeObject(backingMap());
        }

        private void readObject(java.io.ObjectInputStream stream) throws java.lang.ClassNotFoundException, java.io.IOException {
            stream.defaultReadObject();
            this.factory = (com.google.common.base.Supplier) stream.readObject();
            java.util.Map<K, java.util.Collection<V>> map = (java.util.Map) stream.readObject();
            setMap(map);
        }
    }

    public static <K, V> com.google.common.collect.SortedSetMultimap<K, V> newSortedSetMultimap(java.util.Map<K, java.util.Collection<V>> map, com.google.common.base.Supplier<? extends java.util.SortedSet<V>> factory) {
        return new com.google.common.collect.Multimaps.CustomSortedSetMultimap(map, factory);
    }

    private static class CustomSortedSetMultimap<K, V> extends com.google.common.collect.AbstractSortedSetMultimap<K, V> {
        private static final long serialVersionUID = 0;
        transient com.google.common.base.Supplier<? extends java.util.SortedSet<V>> factory;
        transient java.util.Comparator<? super V> valueComparator;

        CustomSortedSetMultimap(java.util.Map<K, java.util.Collection<V>> map, com.google.common.base.Supplier<? extends java.util.SortedSet<V>> factory) {
            super(map);
            this.factory = (com.google.common.base.Supplier) com.google.common.base.Preconditions.checkNotNull(factory);
            this.valueComparator = factory.get().comparator();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        java.util.Set<K> createKeySet() {
            return createMaybeNavigableKeySet();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        java.util.Map<K, java.util.Collection<V>> createAsMap() {
            return createMaybeNavigableAsMap();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.AbstractSortedSetMultimap, com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        public java.util.SortedSet<V> createCollection() {
            return this.factory.get();
        }

        @Override // com.google.common.collect.SortedSetMultimap
        public java.util.Comparator<? super V> valueComparator() {
            return this.valueComparator;
        }

        private void writeObject(java.io.ObjectOutputStream stream) throws java.io.IOException {
            stream.defaultWriteObject();
            stream.writeObject(this.factory);
            stream.writeObject(backingMap());
        }

        private void readObject(java.io.ObjectInputStream stream) throws java.lang.ClassNotFoundException, java.io.IOException {
            stream.defaultReadObject();
            com.google.common.base.Supplier<? extends java.util.SortedSet<V>> supplier = (com.google.common.base.Supplier) stream.readObject();
            this.factory = supplier;
            this.valueComparator = supplier.get().comparator();
            java.util.Map<K, java.util.Collection<V>> map = (java.util.Map) stream.readObject();
            setMap(map);
        }
    }

    public static <K, V, M extends com.google.common.collect.Multimap<K, V>> M invertFrom(com.google.common.collect.Multimap<? extends V, ? extends K> source, M dest) {
        com.google.common.base.Preconditions.checkNotNull(dest);
        for (java.util.Map.Entry<? extends V, ? extends K> entry : source.entries()) {
            dest.put(entry.getValue(), entry.getKey());
        }
        return dest;
    }

    public static <K, V> com.google.common.collect.Multimap<K, V> synchronizedMultimap(com.google.common.collect.Multimap<K, V> multimap) {
        return com.google.common.collect.Synchronized.multimap(multimap, null);
    }

    public static <K, V> com.google.common.collect.Multimap<K, V> unmodifiableMultimap(com.google.common.collect.Multimap<K, V> delegate) {
        if ((delegate instanceof com.google.common.collect.Multimaps.UnmodifiableMultimap) || (delegate instanceof com.google.common.collect.ImmutableMultimap)) {
            return delegate;
        }
        return new com.google.common.collect.Multimaps.UnmodifiableMultimap(delegate);
    }

    @java.lang.Deprecated
    public static <K, V> com.google.common.collect.Multimap<K, V> unmodifiableMultimap(com.google.common.collect.ImmutableMultimap<K, V> delegate) {
        return (com.google.common.collect.Multimap) com.google.common.base.Preconditions.checkNotNull(delegate);
    }

    private static class UnmodifiableMultimap<K, V> extends com.google.common.collect.ForwardingMultimap<K, V> implements java.io.Serializable {
        private static final long serialVersionUID = 0;
        final com.google.common.collect.Multimap<K, V> delegate;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        transient java.util.Collection<java.util.Map.Entry<K, V>> entries;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        transient java.util.Set<K> keySet;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        transient com.google.common.collect.Multiset<K> keys;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        transient java.util.Map<K, java.util.Collection<V>> map;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        transient java.util.Collection<V> values;

        UnmodifiableMultimap(com.google.common.collect.Multimap<K, V> delegate) {
            this.delegate = (com.google.common.collect.Multimap) com.google.common.base.Preconditions.checkNotNull(delegate);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.ForwardingObject
        public com.google.common.collect.Multimap<K, V> delegate() {
            return this.delegate;
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public void clear() {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public java.util.Map<K, java.util.Collection<V>> asMap() {
            java.util.Map<K, java.util.Collection<V>> result = this.map;
            if (result == null) {
                java.util.Map<K, java.util.Collection<V>> result2 = java.util.Collections.unmodifiableMap(com.google.common.collect.Maps.transformValues(this.delegate.asMap(), new com.google.common.base.Function<java.util.Collection<V>, java.util.Collection<V>>(this) { // from class: com.google.common.collect.Multimaps.UnmodifiableMultimap.1
                    @Override // com.google.common.base.Function
                    public java.util.Collection<V> apply(java.util.Collection<V> collection) {
                        return com.google.common.collect.Multimaps.unmodifiableValueCollection(collection);
                    }
                }));
                this.map = result2;
                return result2;
            }
            return result;
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public java.util.Collection<java.util.Map.Entry<K, V>> entries() {
            java.util.Collection<java.util.Map.Entry<K, V>> result = this.entries;
            if (result == null) {
                java.util.Collection<java.util.Map.Entry<K, V>> result2 = com.google.common.collect.Multimaps.unmodifiableEntries(this.delegate.entries());
                this.entries = result2;
                return result2;
            }
            return result;
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public java.util.Collection<V> get(K key) {
            return com.google.common.collect.Multimaps.unmodifiableValueCollection(this.delegate.get(key));
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public com.google.common.collect.Multiset<K> keys() {
            com.google.common.collect.Multiset<K> result = this.keys;
            if (result == null) {
                com.google.common.collect.Multiset<K> result2 = com.google.common.collect.Multisets.unmodifiableMultiset(this.delegate.keys());
                this.keys = result2;
                return result2;
            }
            return result;
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public java.util.Set<K> keySet() {
            java.util.Set<K> result = this.keySet;
            if (result == null) {
                java.util.Set<K> result2 = java.util.Collections.unmodifiableSet(this.delegate.keySet());
                this.keySet = result2;
                return result2;
            }
            return result;
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public boolean put(K key, V value) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public boolean putAll(K key, java.lang.Iterable<? extends V> values) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public boolean putAll(com.google.common.collect.Multimap<? extends K, ? extends V> multimap) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public boolean remove(java.lang.Object key, java.lang.Object value) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public java.util.Collection<V> removeAll(java.lang.Object key) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public java.util.Collection<V> replaceValues(K key, java.lang.Iterable<? extends V> values) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public java.util.Collection<V> values() {
            java.util.Collection<V> result = this.values;
            if (result == null) {
                java.util.Collection<V> result2 = java.util.Collections.unmodifiableCollection(this.delegate.values());
                this.values = result2;
                return result2;
            }
            return result;
        }
    }

    private static class UnmodifiableListMultimap<K, V> extends com.google.common.collect.Multimaps.UnmodifiableMultimap<K, V> implements com.google.common.collect.ListMultimap<K, V> {
        private static final long serialVersionUID = 0;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public /* bridge */ /* synthetic */ java.util.Collection get(java.lang.Object obj) {
            return get((com.google.common.collect.Multimaps.UnmodifiableListMultimap<K, V>) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public /* bridge */ /* synthetic */ java.util.Collection replaceValues(java.lang.Object obj, java.lang.Iterable iterable) {
            return replaceValues((com.google.common.collect.Multimaps.UnmodifiableListMultimap<K, V>) obj, iterable);
        }

        UnmodifiableListMultimap(com.google.common.collect.ListMultimap<K, V> delegate) {
            super(delegate);
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.ForwardingObject
        public com.google.common.collect.ListMultimap<K, V> delegate() {
            return (com.google.common.collect.ListMultimap) super.delegate();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public java.util.List<V> get(K key) {
            return java.util.Collections.unmodifiableList(delegate().get((com.google.common.collect.ListMultimap<K, V>) key));
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public java.util.List<V> removeAll(java.lang.Object key) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public java.util.List<V> replaceValues(K key, java.lang.Iterable<? extends V> values) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    private static class UnmodifiableSetMultimap<K, V> extends com.google.common.collect.Multimaps.UnmodifiableMultimap<K, V> implements com.google.common.collect.SetMultimap<K, V> {
        private static final long serialVersionUID = 0;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public /* bridge */ /* synthetic */ java.util.Collection get(java.lang.Object obj) {
            return get((com.google.common.collect.Multimaps.UnmodifiableSetMultimap<K, V>) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public /* bridge */ /* synthetic */ java.util.Collection replaceValues(java.lang.Object obj, java.lang.Iterable iterable) {
            return replaceValues((com.google.common.collect.Multimaps.UnmodifiableSetMultimap<K, V>) obj, iterable);
        }

        UnmodifiableSetMultimap(com.google.common.collect.SetMultimap<K, V> delegate) {
            super(delegate);
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.ForwardingObject
        public com.google.common.collect.SetMultimap<K, V> delegate() {
            return (com.google.common.collect.SetMultimap) super.delegate();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public java.util.Set<V> get(K key) {
            return java.util.Collections.unmodifiableSet(delegate().get((com.google.common.collect.SetMultimap<K, V>) key));
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public java.util.Set<java.util.Map.Entry<K, V>> entries() {
            return com.google.common.collect.Maps.unmodifiableEntrySet(delegate().entries());
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public java.util.Set<V> removeAll(java.lang.Object key) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public java.util.Set<V> replaceValues(K key, java.lang.Iterable<? extends V> values) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    private static class UnmodifiableSortedSetMultimap<K, V> extends com.google.common.collect.Multimaps.UnmodifiableSetMultimap<K, V> implements com.google.common.collect.SortedSetMultimap<K, V> {
        private static final long serialVersionUID = 0;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public /* bridge */ /* synthetic */ java.util.Collection get(java.lang.Object obj) {
            return get((com.google.common.collect.Multimaps.UnmodifiableSortedSetMultimap<K, V>) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public /* bridge */ /* synthetic */ java.util.Set get(java.lang.Object obj) {
            return get((com.google.common.collect.Multimaps.UnmodifiableSortedSetMultimap<K, V>) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public /* bridge */ /* synthetic */ java.util.Collection replaceValues(java.lang.Object obj, java.lang.Iterable iterable) {
            return replaceValues((com.google.common.collect.Multimaps.UnmodifiableSortedSetMultimap<K, V>) obj, iterable);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public /* bridge */ /* synthetic */ java.util.Set replaceValues(java.lang.Object obj, java.lang.Iterable iterable) {
            return replaceValues((com.google.common.collect.Multimaps.UnmodifiableSortedSetMultimap<K, V>) obj, iterable);
        }

        UnmodifiableSortedSetMultimap(com.google.common.collect.SortedSetMultimap<K, V> delegate) {
            super(delegate);
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.ForwardingObject
        public com.google.common.collect.SortedSetMultimap<K, V> delegate() {
            return (com.google.common.collect.SortedSetMultimap) super.delegate();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public java.util.SortedSet<V> get(K key) {
            return java.util.Collections.unmodifiableSortedSet(delegate().get((com.google.common.collect.SortedSetMultimap<K, V>) key));
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public java.util.SortedSet<V> removeAll(java.lang.Object key) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public java.util.SortedSet<V> replaceValues(K key, java.lang.Iterable<? extends V> values) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.SortedSetMultimap
        public java.util.Comparator<? super V> valueComparator() {
            return delegate().valueComparator();
        }
    }

    public static <K, V> com.google.common.collect.SetMultimap<K, V> synchronizedSetMultimap(com.google.common.collect.SetMultimap<K, V> multimap) {
        return com.google.common.collect.Synchronized.setMultimap(multimap, null);
    }

    public static <K, V> com.google.common.collect.SetMultimap<K, V> unmodifiableSetMultimap(com.google.common.collect.SetMultimap<K, V> delegate) {
        if ((delegate instanceof com.google.common.collect.Multimaps.UnmodifiableSetMultimap) || (delegate instanceof com.google.common.collect.ImmutableSetMultimap)) {
            return delegate;
        }
        return new com.google.common.collect.Multimaps.UnmodifiableSetMultimap(delegate);
    }

    @java.lang.Deprecated
    public static <K, V> com.google.common.collect.SetMultimap<K, V> unmodifiableSetMultimap(com.google.common.collect.ImmutableSetMultimap<K, V> delegate) {
        return (com.google.common.collect.SetMultimap) com.google.common.base.Preconditions.checkNotNull(delegate);
    }

    public static <K, V> com.google.common.collect.SortedSetMultimap<K, V> synchronizedSortedSetMultimap(com.google.common.collect.SortedSetMultimap<K, V> multimap) {
        return com.google.common.collect.Synchronized.sortedSetMultimap(multimap, null);
    }

    public static <K, V> com.google.common.collect.SortedSetMultimap<K, V> unmodifiableSortedSetMultimap(com.google.common.collect.SortedSetMultimap<K, V> delegate) {
        if (delegate instanceof com.google.common.collect.Multimaps.UnmodifiableSortedSetMultimap) {
            return delegate;
        }
        return new com.google.common.collect.Multimaps.UnmodifiableSortedSetMultimap(delegate);
    }

    public static <K, V> com.google.common.collect.ListMultimap<K, V> synchronizedListMultimap(com.google.common.collect.ListMultimap<K, V> multimap) {
        return com.google.common.collect.Synchronized.listMultimap(multimap, null);
    }

    public static <K, V> com.google.common.collect.ListMultimap<K, V> unmodifiableListMultimap(com.google.common.collect.ListMultimap<K, V> delegate) {
        if ((delegate instanceof com.google.common.collect.Multimaps.UnmodifiableListMultimap) || (delegate instanceof com.google.common.collect.ImmutableListMultimap)) {
            return delegate;
        }
        return new com.google.common.collect.Multimaps.UnmodifiableListMultimap(delegate);
    }

    @java.lang.Deprecated
    public static <K, V> com.google.common.collect.ListMultimap<K, V> unmodifiableListMultimap(com.google.common.collect.ImmutableListMultimap<K, V> delegate) {
        return (com.google.common.collect.ListMultimap) com.google.common.base.Preconditions.checkNotNull(delegate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <V> java.util.Collection<V> unmodifiableValueCollection(java.util.Collection<V> collection) {
        if (collection instanceof java.util.SortedSet) {
            return java.util.Collections.unmodifiableSortedSet((java.util.SortedSet) collection);
        }
        if (collection instanceof java.util.Set) {
            return java.util.Collections.unmodifiableSet((java.util.Set) collection);
        }
        if (collection instanceof java.util.List) {
            return java.util.Collections.unmodifiableList((java.util.List) collection);
        }
        return java.util.Collections.unmodifiableCollection(collection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> java.util.Collection<java.util.Map.Entry<K, V>> unmodifiableEntries(java.util.Collection<java.util.Map.Entry<K, V>> entries) {
        if (entries instanceof java.util.Set) {
            return com.google.common.collect.Maps.unmodifiableEntrySet((java.util.Set) entries);
        }
        return new com.google.common.collect.Maps.UnmodifiableEntries(java.util.Collections.unmodifiableCollection(entries));
    }

    public static <K, V> java.util.Map<K, java.util.List<V>> asMap(com.google.common.collect.ListMultimap<K, V> listMultimap) {
        return listMultimap.asMap();
    }

    public static <K, V> java.util.Map<K, java.util.Set<V>> asMap(com.google.common.collect.SetMultimap<K, V> setMultimap) {
        return setMultimap.asMap();
    }

    public static <K, V> java.util.Map<K, java.util.SortedSet<V>> asMap(com.google.common.collect.SortedSetMultimap<K, V> sortedSetMultimap) {
        return sortedSetMultimap.asMap();
    }

    public static <K, V> java.util.Map<K, java.util.Collection<V>> asMap(com.google.common.collect.Multimap<K, V> multimap) {
        return multimap.asMap();
    }

    public static <K, V> com.google.common.collect.SetMultimap<K, V> forMap(java.util.Map<K, V> map) {
        return new com.google.common.collect.Multimaps.MapMultimap(map);
    }

    private static class MapMultimap<K, V> extends com.google.common.collect.AbstractMultimap<K, V> implements com.google.common.collect.SetMultimap<K, V>, java.io.Serializable {
        private static final long serialVersionUID = 7845222491160860175L;
        final java.util.Map<K, V> map;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimap
        public /* bridge */ /* synthetic */ java.util.Collection get(java.lang.Object obj) {
            return get((com.google.common.collect.Multimaps.MapMultimap<K, V>) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public /* bridge */ /* synthetic */ java.util.Collection replaceValues(java.lang.Object obj, java.lang.Iterable iterable) {
            return replaceValues((com.google.common.collect.Multimaps.MapMultimap<K, V>) obj, iterable);
        }

        MapMultimap(java.util.Map<K, V> map) {
            this.map = (java.util.Map) com.google.common.base.Preconditions.checkNotNull(map);
        }

        @Override // com.google.common.collect.Multimap
        public int size() {
            return this.map.size();
        }

        @Override // com.google.common.collect.Multimap
        public boolean containsKey(java.lang.Object key) {
            return this.map.containsKey(key);
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean containsValue(java.lang.Object value) {
            return this.map.containsValue(value);
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean containsEntry(java.lang.Object key, java.lang.Object value) {
            return this.map.entrySet().contains(com.google.common.collect.Maps.immutableEntry(key, value));
        }

        @Override // com.google.common.collect.Multimap
        public java.util.Set<V> get(final K key) {
            return new com.google.common.collect.Sets.ImprovedAbstractSet<V>() { // from class: com.google.common.collect.Multimaps.MapMultimap.1
                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public java.util.Iterator<V> iterator() {
                    return new java.util.Iterator<V>() { // from class: com.google.common.collect.Multimaps.MapMultimap.1.1
                        int i;

                        @Override // java.util.Iterator
                        public boolean hasNext() {
                            return this.i == 0 && com.google.common.collect.Multimaps.MapMultimap.this.map.containsKey(key);
                        }

                        @Override // java.util.Iterator
                        public V next() {
                            if (!hasNext()) {
                                throw new java.util.NoSuchElementException();
                            }
                            this.i++;
                            return com.google.common.collect.Multimaps.MapMultimap.this.map.get(key);
                        }

                        @Override // java.util.Iterator
                        public void remove() {
                            com.google.common.collect.CollectPreconditions.checkRemove(this.i == 1);
                            this.i = -1;
                            com.google.common.collect.Multimaps.MapMultimap.this.map.remove(key);
                        }
                    };
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public int size() {
                    return com.google.common.collect.Multimaps.MapMultimap.this.map.containsKey(key) ? 1 : 0;
                }
            };
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean put(K key, V value) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean putAll(K key, java.lang.Iterable<? extends V> values) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean putAll(com.google.common.collect.Multimap<? extends K, ? extends V> multimap) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public java.util.Set<V> replaceValues(K key, java.lang.Iterable<? extends V> values) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean remove(java.lang.Object key, java.lang.Object value) {
            return this.map.entrySet().remove(com.google.common.collect.Maps.immutableEntry(key, value));
        }

        @Override // com.google.common.collect.Multimap
        public java.util.Set<V> removeAll(java.lang.Object key) {
            java.util.Set<V> values = new java.util.HashSet<>(2);
            if (!this.map.containsKey(key)) {
                return values;
            }
            values.add(this.map.remove(key));
            return values;
        }

        @Override // com.google.common.collect.Multimap
        public void clear() {
            this.map.clear();
        }

        @Override // com.google.common.collect.AbstractMultimap
        java.util.Set<K> createKeySet() {
            return this.map.keySet();
        }

        @Override // com.google.common.collect.AbstractMultimap
        java.util.Collection<V> createValues() {
            return this.map.values();
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public java.util.Set<java.util.Map.Entry<K, V>> entries() {
            return this.map.entrySet();
        }

        @Override // com.google.common.collect.AbstractMultimap
        java.util.Collection<java.util.Map.Entry<K, V>> createEntries() {
            throw new java.lang.AssertionError("unreachable");
        }

        @Override // com.google.common.collect.AbstractMultimap
        com.google.common.collect.Multiset<K> createKeys() {
            return new com.google.common.collect.Multimaps.Keys(this);
        }

        @Override // com.google.common.collect.AbstractMultimap
        java.util.Iterator<java.util.Map.Entry<K, V>> entryIterator() {
            return this.map.entrySet().iterator();
        }

        @Override // com.google.common.collect.AbstractMultimap
        java.util.Map<K, java.util.Collection<V>> createAsMap() {
            return new com.google.common.collect.Multimaps.AsMap(this);
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public int hashCode() {
            return this.map.hashCode();
        }
    }

    public static <K, V1, V2> com.google.common.collect.Multimap<K, V2> transformValues(com.google.common.collect.Multimap<K, V1> fromMultimap, com.google.common.base.Function<? super V1, V2> function) {
        com.google.common.base.Preconditions.checkNotNull(function);
        com.google.common.collect.Maps.EntryTransformer<K, V1, V2> transformer = com.google.common.collect.Maps.asEntryTransformer(function);
        return transformEntries(fromMultimap, transformer);
    }

    public static <K, V1, V2> com.google.common.collect.ListMultimap<K, V2> transformValues(com.google.common.collect.ListMultimap<K, V1> fromMultimap, com.google.common.base.Function<? super V1, V2> function) {
        com.google.common.base.Preconditions.checkNotNull(function);
        com.google.common.collect.Maps.EntryTransformer<K, V1, V2> transformer = com.google.common.collect.Maps.asEntryTransformer(function);
        return transformEntries((com.google.common.collect.ListMultimap) fromMultimap, (com.google.common.collect.Maps.EntryTransformer) transformer);
    }

    public static <K, V1, V2> com.google.common.collect.Multimap<K, V2> transformEntries(com.google.common.collect.Multimap<K, V1> fromMap, com.google.common.collect.Maps.EntryTransformer<? super K, ? super V1, V2> transformer) {
        return new com.google.common.collect.Multimaps.TransformedEntriesMultimap(fromMap, transformer);
    }

    public static <K, V1, V2> com.google.common.collect.ListMultimap<K, V2> transformEntries(com.google.common.collect.ListMultimap<K, V1> fromMap, com.google.common.collect.Maps.EntryTransformer<? super K, ? super V1, V2> transformer) {
        return new com.google.common.collect.Multimaps.TransformedEntriesListMultimap(fromMap, transformer);
    }

    private static class TransformedEntriesMultimap<K, V1, V2> extends com.google.common.collect.AbstractMultimap<K, V2> {
        final com.google.common.collect.Multimap<K, V1> fromMultimap;
        final com.google.common.collect.Maps.EntryTransformer<? super K, ? super V1, V2> transformer;

        TransformedEntriesMultimap(com.google.common.collect.Multimap<K, V1> fromMultimap, com.google.common.collect.Maps.EntryTransformer<? super K, ? super V1, V2> transformer) {
            this.fromMultimap = (com.google.common.collect.Multimap) com.google.common.base.Preconditions.checkNotNull(fromMultimap);
            this.transformer = (com.google.common.collect.Maps.EntryTransformer) com.google.common.base.Preconditions.checkNotNull(transformer);
        }

        java.util.Collection<V2> transform(K key, java.util.Collection<V1> values) {
            com.google.common.base.Function<? super V1, V2> function = com.google.common.collect.Maps.asValueToValueFunction(this.transformer, key);
            if (values instanceof java.util.List) {
                return com.google.common.collect.Lists.transform((java.util.List) values, function);
            }
            return com.google.common.collect.Collections2.transform(values, function);
        }

        @Override // com.google.common.collect.AbstractMultimap
        java.util.Map<K, java.util.Collection<V2>> createAsMap() {
            return com.google.common.collect.Maps.transformEntries(this.fromMultimap.asMap(), new com.google.common.collect.Maps.EntryTransformer<K, java.util.Collection<V1>, java.util.Collection<V2>>() { // from class: com.google.common.collect.Multimaps.TransformedEntriesMultimap.1
                @Override // com.google.common.collect.Maps.EntryTransformer
                public /* bridge */ /* synthetic */ java.lang.Object transformEntry(java.lang.Object obj, java.lang.Object obj2) {
                    return transformEntry((com.google.common.collect.Multimaps.TransformedEntriesMultimap.AnonymousClass1) obj, (java.util.Collection) obj2);
                }

                public java.util.Collection<V2> transformEntry(K key, java.util.Collection<V1> value) {
                    return com.google.common.collect.Multimaps.TransformedEntriesMultimap.this.transform(key, value);
                }
            });
        }

        @Override // com.google.common.collect.Multimap
        public void clear() {
            this.fromMultimap.clear();
        }

        @Override // com.google.common.collect.Multimap
        public boolean containsKey(java.lang.Object key) {
            return this.fromMultimap.containsKey(key);
        }

        @Override // com.google.common.collect.AbstractMultimap
        java.util.Collection<java.util.Map.Entry<K, V2>> createEntries() {
            return new com.google.common.collect.AbstractMultimap.Entries();
        }

        @Override // com.google.common.collect.AbstractMultimap
        java.util.Iterator<java.util.Map.Entry<K, V2>> entryIterator() {
            return com.google.common.collect.Iterators.transform(this.fromMultimap.entries().iterator(), com.google.common.collect.Maps.asEntryToEntryFunction(this.transformer));
        }

        @Override // com.google.common.collect.Multimap
        public java.util.Collection<V2> get(K key) {
            return transform(key, this.fromMultimap.get(key));
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean isEmpty() {
            return this.fromMultimap.isEmpty();
        }

        @Override // com.google.common.collect.AbstractMultimap
        java.util.Set<K> createKeySet() {
            return this.fromMultimap.keySet();
        }

        @Override // com.google.common.collect.AbstractMultimap
        com.google.common.collect.Multiset<K> createKeys() {
            return this.fromMultimap.keys();
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean put(K key, V2 value) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean putAll(K key, java.lang.Iterable<? extends V2> values) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean putAll(com.google.common.collect.Multimap<? extends K, ? extends V2> multimap) {
            throw new java.lang.UnsupportedOperationException();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean remove(java.lang.Object obj, java.lang.Object value) {
            return get(obj).remove(value);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimap
        public java.util.Collection<V2> removeAll(java.lang.Object obj) {
            return transform(obj, this.fromMultimap.removeAll(obj));
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public java.util.Collection<V2> replaceValues(K key, java.lang.Iterable<? extends V2> values) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimap
        public int size() {
            return this.fromMultimap.size();
        }

        @Override // com.google.common.collect.AbstractMultimap
        java.util.Collection<V2> createValues() {
            return com.google.common.collect.Collections2.transform(this.fromMultimap.entries(), com.google.common.collect.Maps.asEntryToValueFunction(this.transformer));
        }
    }

    private static final class TransformedEntriesListMultimap<K, V1, V2> extends com.google.common.collect.Multimaps.TransformedEntriesMultimap<K, V1, V2> implements com.google.common.collect.ListMultimap<K, V2> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.TransformedEntriesMultimap, com.google.common.collect.Multimap
        public /* bridge */ /* synthetic */ java.util.Collection get(java.lang.Object obj) {
            return get((com.google.common.collect.Multimaps.TransformedEntriesListMultimap<K, V1, V2>) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.TransformedEntriesMultimap, com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public /* bridge */ /* synthetic */ java.util.Collection replaceValues(java.lang.Object obj, java.lang.Iterable iterable) {
            return replaceValues((com.google.common.collect.Multimaps.TransformedEntriesListMultimap<K, V1, V2>) obj, iterable);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.TransformedEntriesMultimap
        /* bridge */ /* synthetic */ java.util.Collection transform(java.lang.Object obj, java.util.Collection collection) {
            return transform((com.google.common.collect.Multimaps.TransformedEntriesListMultimap<K, V1, V2>) obj, collection);
        }

        TransformedEntriesListMultimap(com.google.common.collect.ListMultimap<K, V1> fromMultimap, com.google.common.collect.Maps.EntryTransformer<? super K, ? super V1, V2> transformer) {
            super(fromMultimap, transformer);
        }

        @Override // com.google.common.collect.Multimaps.TransformedEntriesMultimap
        java.util.List<V2> transform(K key, java.util.Collection<V1> values) {
            return com.google.common.collect.Lists.transform((java.util.List) values, com.google.common.collect.Maps.asValueToValueFunction(this.transformer, key));
        }

        @Override // com.google.common.collect.Multimaps.TransformedEntriesMultimap, com.google.common.collect.Multimap
        public java.util.List<V2> get(K key) {
            return transform((com.google.common.collect.Multimaps.TransformedEntriesListMultimap<K, V1, V2>) key, (java.util.Collection) this.fromMultimap.get(key));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.TransformedEntriesMultimap, com.google.common.collect.Multimap
        public java.util.List<V2> removeAll(java.lang.Object obj) {
            return transform((com.google.common.collect.Multimaps.TransformedEntriesListMultimap<K, V1, V2>) obj, (java.util.Collection) this.fromMultimap.removeAll(obj));
        }

        @Override // com.google.common.collect.Multimaps.TransformedEntriesMultimap, com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public java.util.List<V2> replaceValues(K key, java.lang.Iterable<? extends V2> values) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    public static <K, V> com.google.common.collect.ImmutableListMultimap<K, V> index(java.lang.Iterable<V> values, com.google.common.base.Function<? super V, K> keyFunction) {
        return index(values.iterator(), keyFunction);
    }

    public static <K, V> com.google.common.collect.ImmutableListMultimap<K, V> index(java.util.Iterator<V> values, com.google.common.base.Function<? super V, K> keyFunction) {
        com.google.common.base.Preconditions.checkNotNull(keyFunction);
        com.google.common.collect.ImmutableListMultimap.Builder<K, V> builder = com.google.common.collect.ImmutableListMultimap.builder();
        while (values.hasNext()) {
            V value = values.next();
            com.google.common.base.Preconditions.checkNotNull(value, values);
            builder.put((com.google.common.collect.ImmutableListMultimap.Builder<K, V>) keyFunction.apply(value), (K) value);
        }
        return builder.build();
    }

    static class Keys<K, V> extends com.google.common.collect.AbstractMultiset<K> {
        final com.google.common.collect.Multimap<K, V> multimap;

        Keys(com.google.common.collect.Multimap<K, V> multimap) {
            this.multimap = multimap;
        }

        @Override // com.google.common.collect.AbstractMultiset
        java.util.Iterator<com.google.common.collect.Multiset.Entry<K>> entryIterator() {
            return new com.google.common.collect.TransformedIterator<java.util.Map.Entry<K, java.util.Collection<V>>, com.google.common.collect.Multiset.Entry<K>>(this, this.multimap.asMap().entrySet().iterator()) { // from class: com.google.common.collect.Multimaps.Keys.1
                /* JADX INFO: Access modifiers changed from: package-private */
                @Override // com.google.common.collect.TransformedIterator
                public com.google.common.collect.Multiset.Entry<K> transform(final java.util.Map.Entry<K, java.util.Collection<V>> backingEntry) {
                    return new com.google.common.collect.Multisets.AbstractEntry<K>(this) { // from class: com.google.common.collect.Multimaps.Keys.1.1
                        @Override // com.google.common.collect.Multiset.Entry
                        public K getElement() {
                            return (K) backingEntry.getKey();
                        }

                        @Override // com.google.common.collect.Multiset.Entry
                        public int getCount() {
                            return ((java.util.Collection) backingEntry.getValue()).size();
                        }
                    };
                }
            };
        }

        @Override // com.google.common.collect.AbstractMultiset
        int distinctElements() {
            return this.multimap.asMap().size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
        public int size() {
            return this.multimap.size();
        }

        @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
        public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object element) {
            return this.multimap.containsKey(element);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.Multiset
        public java.util.Iterator<K> iterator() {
            return com.google.common.collect.Maps.keyIterator(this.multimap.entries().iterator());
        }

        @Override // com.google.common.collect.Multiset
        public int count(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object element) {
            java.util.Collection<V> values = (java.util.Collection) com.google.common.collect.Maps.safeGet(this.multimap.asMap(), element);
            if (values == null) {
                return 0;
            }
            return values.size();
        }

        @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
        public int remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object element, int occurrences) {
            com.google.common.collect.CollectPreconditions.checkNonnegative(occurrences, "occurrences");
            if (occurrences == 0) {
                return count(element);
            }
            java.util.Collection<V> values = (java.util.Collection) com.google.common.collect.Maps.safeGet(this.multimap.asMap(), element);
            if (values == null) {
                return 0;
            }
            int oldCount = values.size();
            if (occurrences >= oldCount) {
                values.clear();
            } else {
                java.util.Iterator<V> iterator = values.iterator();
                for (int i = 0; i < occurrences; i++) {
                    iterator.next();
                    iterator.remove();
                }
            }
            return oldCount;
        }

        @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.multimap.clear();
        }

        @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
        public java.util.Set<K> elementSet() {
            return this.multimap.keySet();
        }

        @Override // com.google.common.collect.AbstractMultiset
        java.util.Iterator<K> elementIterator() {
            throw new java.lang.AssertionError("should never be called");
        }
    }

    static abstract class Entries<K, V> extends java.util.AbstractCollection<java.util.Map.Entry<K, V>> {
        abstract com.google.common.collect.Multimap<K, V> multimap();

        Entries() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return multimap().size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
            if (o instanceof java.util.Map.Entry) {
                java.util.Map.Entry<?, ?> entry = (java.util.Map.Entry) o;
                return multimap().containsEntry(entry.getKey(), entry.getValue());
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
            if (o instanceof java.util.Map.Entry) {
                java.util.Map.Entry<?, ?> entry = (java.util.Map.Entry) o;
                return multimap().remove(entry.getKey(), entry.getValue());
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            multimap().clear();
        }
    }

    static final class AsMap<K, V> extends com.google.common.collect.Maps.ViewCachingAbstractMap<K, java.util.Collection<V>> {
        private final com.google.common.collect.Multimap<K, V> multimap;

        AsMap(com.google.common.collect.Multimap<K, V> multimap) {
            this.multimap = (com.google.common.collect.Multimap) com.google.common.base.Preconditions.checkNotNull(multimap);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.multimap.keySet().size();
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        protected java.util.Set<java.util.Map.Entry<K, java.util.Collection<V>>> createEntrySet() {
            return new com.google.common.collect.Multimaps.AsMap.EntrySet();
        }

        void removeValuesForKey(java.lang.Object key) {
            this.multimap.keySet().remove(key);
        }

        class EntrySet extends com.google.common.collect.Maps.EntrySet<K, java.util.Collection<V>> {
            EntrySet() {
            }

            @Override // com.google.common.collect.Maps.EntrySet
            java.util.Map<K, java.util.Collection<V>> map() {
                return com.google.common.collect.Multimaps.AsMap.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public java.util.Iterator<java.util.Map.Entry<K, java.util.Collection<V>>> iterator() {
                return com.google.common.collect.Maps.asMapEntryIterator(com.google.common.collect.Multimaps.AsMap.this.multimap.keySet(), new com.google.common.base.Function<K, java.util.Collection<V>>() { // from class: com.google.common.collect.Multimaps.AsMap.EntrySet.1
                    @Override // com.google.common.base.Function
                    public /* bridge */ /* synthetic */ java.lang.Object apply(java.lang.Object obj) {
                        return apply((com.google.common.collect.Multimaps.AsMap.EntrySet.AnonymousClass1) obj);
                    }

                    @Override // com.google.common.base.Function
                    public java.util.Collection<V> apply(K key) {
                        return com.google.common.collect.Multimaps.AsMap.this.multimap.get(key);
                    }
                });
            }

            @Override // com.google.common.collect.Maps.EntrySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(java.lang.Object o) {
                if (!contains(o)) {
                    return false;
                }
                java.util.Map.Entry<?, ?> entry = (java.util.Map.Entry) o;
                com.google.common.collect.Multimaps.AsMap.this.removeValuesForKey(entry.getKey());
                return true;
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public java.util.Collection<V> get(java.lang.Object key) {
            if (containsKey(key)) {
                return this.multimap.get(key);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public java.util.Collection<V> remove(java.lang.Object key) {
            if (containsKey(key)) {
                return this.multimap.removeAll(key);
            }
            return null;
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap, java.util.AbstractMap, java.util.Map
        public java.util.Set<K> keySet() {
            return this.multimap.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return this.multimap.isEmpty();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(java.lang.Object key) {
            return this.multimap.containsKey(key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.multimap.clear();
        }
    }

    public static <K, V> com.google.common.collect.Multimap<K, V> filterKeys(com.google.common.collect.Multimap<K, V> unfiltered, com.google.common.base.Predicate<? super K> keyPredicate) {
        if (unfiltered instanceof com.google.common.collect.SetMultimap) {
            return filterKeys((com.google.common.collect.SetMultimap) unfiltered, (com.google.common.base.Predicate) keyPredicate);
        }
        if (unfiltered instanceof com.google.common.collect.ListMultimap) {
            return filterKeys((com.google.common.collect.ListMultimap) unfiltered, (com.google.common.base.Predicate) keyPredicate);
        }
        if (unfiltered instanceof com.google.common.collect.FilteredKeyMultimap) {
            com.google.common.collect.FilteredKeyMultimap<K, V> prev = (com.google.common.collect.FilteredKeyMultimap) unfiltered;
            return new com.google.common.collect.FilteredKeyMultimap(prev.unfiltered, com.google.common.base.Predicates.and(prev.keyPredicate, keyPredicate));
        }
        if (unfiltered instanceof com.google.common.collect.FilteredMultimap) {
            return filterFiltered((com.google.common.collect.FilteredMultimap) unfiltered, com.google.common.collect.Maps.keyPredicateOnEntries(keyPredicate));
        }
        return new com.google.common.collect.FilteredKeyMultimap(unfiltered, keyPredicate);
    }

    public static <K, V> com.google.common.collect.SetMultimap<K, V> filterKeys(com.google.common.collect.SetMultimap<K, V> unfiltered, com.google.common.base.Predicate<? super K> keyPredicate) {
        if (unfiltered instanceof com.google.common.collect.FilteredKeySetMultimap) {
            com.google.common.collect.FilteredKeySetMultimap<K, V> prev = (com.google.common.collect.FilteredKeySetMultimap) unfiltered;
            return new com.google.common.collect.FilteredKeySetMultimap(prev.unfiltered(), com.google.common.base.Predicates.and(prev.keyPredicate, keyPredicate));
        }
        if (unfiltered instanceof com.google.common.collect.FilteredSetMultimap) {
            return filterFiltered((com.google.common.collect.FilteredSetMultimap) unfiltered, com.google.common.collect.Maps.keyPredicateOnEntries(keyPredicate));
        }
        return new com.google.common.collect.FilteredKeySetMultimap(unfiltered, keyPredicate);
    }

    public static <K, V> com.google.common.collect.ListMultimap<K, V> filterKeys(com.google.common.collect.ListMultimap<K, V> unfiltered, com.google.common.base.Predicate<? super K> keyPredicate) {
        if (unfiltered instanceof com.google.common.collect.FilteredKeyListMultimap) {
            com.google.common.collect.FilteredKeyListMultimap<K, V> prev = (com.google.common.collect.FilteredKeyListMultimap) unfiltered;
            return new com.google.common.collect.FilteredKeyListMultimap(prev.unfiltered(), com.google.common.base.Predicates.and(prev.keyPredicate, keyPredicate));
        }
        return new com.google.common.collect.FilteredKeyListMultimap(unfiltered, keyPredicate);
    }

    public static <K, V> com.google.common.collect.Multimap<K, V> filterValues(com.google.common.collect.Multimap<K, V> unfiltered, com.google.common.base.Predicate<? super V> valuePredicate) {
        return filterEntries(unfiltered, com.google.common.collect.Maps.valuePredicateOnEntries(valuePredicate));
    }

    public static <K, V> com.google.common.collect.SetMultimap<K, V> filterValues(com.google.common.collect.SetMultimap<K, V> unfiltered, com.google.common.base.Predicate<? super V> valuePredicate) {
        return filterEntries((com.google.common.collect.SetMultimap) unfiltered, com.google.common.collect.Maps.valuePredicateOnEntries(valuePredicate));
    }

    public static <K, V> com.google.common.collect.Multimap<K, V> filterEntries(com.google.common.collect.Multimap<K, V> unfiltered, com.google.common.base.Predicate<? super java.util.Map.Entry<K, V>> entryPredicate) {
        com.google.common.base.Preconditions.checkNotNull(entryPredicate);
        if (unfiltered instanceof com.google.common.collect.SetMultimap) {
            return filterEntries((com.google.common.collect.SetMultimap) unfiltered, (com.google.common.base.Predicate) entryPredicate);
        }
        if (unfiltered instanceof com.google.common.collect.FilteredMultimap) {
            return filterFiltered((com.google.common.collect.FilteredMultimap) unfiltered, entryPredicate);
        }
        return new com.google.common.collect.FilteredEntryMultimap((com.google.common.collect.Multimap) com.google.common.base.Preconditions.checkNotNull(unfiltered), entryPredicate);
    }

    public static <K, V> com.google.common.collect.SetMultimap<K, V> filterEntries(com.google.common.collect.SetMultimap<K, V> unfiltered, com.google.common.base.Predicate<? super java.util.Map.Entry<K, V>> entryPredicate) {
        com.google.common.base.Preconditions.checkNotNull(entryPredicate);
        if (unfiltered instanceof com.google.common.collect.FilteredSetMultimap) {
            return filterFiltered((com.google.common.collect.FilteredSetMultimap) unfiltered, (com.google.common.base.Predicate) entryPredicate);
        }
        return new com.google.common.collect.FilteredEntrySetMultimap((com.google.common.collect.SetMultimap) com.google.common.base.Preconditions.checkNotNull(unfiltered), entryPredicate);
    }

    private static <K, V> com.google.common.collect.Multimap<K, V> filterFiltered(com.google.common.collect.FilteredMultimap<K, V> multimap, com.google.common.base.Predicate<? super java.util.Map.Entry<K, V>> entryPredicate) {
        com.google.common.base.Predicate<java.util.Map.Entry<K, V>> predicate = com.google.common.base.Predicates.and(multimap.entryPredicate(), entryPredicate);
        return new com.google.common.collect.FilteredEntryMultimap(multimap.unfiltered(), predicate);
    }

    private static <K, V> com.google.common.collect.SetMultimap<K, V> filterFiltered(com.google.common.collect.FilteredSetMultimap<K, V> multimap, com.google.common.base.Predicate<? super java.util.Map.Entry<K, V>> entryPredicate) {
        com.google.common.base.Predicate<java.util.Map.Entry<K, V>> predicate = com.google.common.base.Predicates.and(multimap.entryPredicate(), entryPredicate);
        return new com.google.common.collect.FilteredEntrySetMultimap(multimap.unfiltered(), predicate);
    }

    static boolean equalsImpl(com.google.common.collect.Multimap<?, ?> multimap, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
        if (object == multimap) {
            return true;
        }
        if (object instanceof com.google.common.collect.Multimap) {
            com.google.common.collect.Multimap<?, ?> that = (com.google.common.collect.Multimap) object;
            return multimap.asMap().equals(that.asMap());
        }
        return false;
    }
}
