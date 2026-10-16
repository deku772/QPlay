package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class ImmutableSetMultimap<K, V> extends com.google.common.collect.ImmutableMultimap<K, V> implements com.google.common.collect.SetMultimap<K, V> {
    private static final long serialVersionUID = 0;
    private final transient com.google.common.collect.ImmutableSet<V> emptySet;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    @com.google.errorprone.annotations.concurrent.LazyInit
    private transient com.google.common.collect.ImmutableSet<java.util.Map.Entry<K, V>> entries;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    @com.google.errorprone.annotations.concurrent.LazyInit
    private transient com.google.common.collect.ImmutableSetMultimap<V, K> inverse;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ com.google.common.collect.ImmutableCollection get(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        return get((com.google.common.collect.ImmutableSetMultimap<K, V>) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ java.util.Collection get(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        return get((com.google.common.collect.ImmutableSetMultimap<K, V>) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ java.util.Set get(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        return get((com.google.common.collect.ImmutableSetMultimap<K, V>) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    @java.lang.Deprecated
    public /* bridge */ /* synthetic */ com.google.common.collect.ImmutableCollection replaceValues(java.lang.Object obj, java.lang.Iterable iterable) {
        return replaceValues((com.google.common.collect.ImmutableSetMultimap<K, V>) obj, iterable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    @java.lang.Deprecated
    public /* bridge */ /* synthetic */ java.util.Collection replaceValues(java.lang.Object obj, java.lang.Iterable iterable) {
        return replaceValues((com.google.common.collect.ImmutableSetMultimap<K, V>) obj, iterable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    @java.lang.Deprecated
    public /* bridge */ /* synthetic */ java.util.Set replaceValues(java.lang.Object obj, java.lang.Iterable iterable) {
        return replaceValues((com.google.common.collect.ImmutableSetMultimap<K, V>) obj, iterable);
    }

    public static <K, V> com.google.common.collect.ImmutableSetMultimap<K, V> of() {
        return com.google.common.collect.EmptyImmutableSetMultimap.INSTANCE;
    }

    public static <K, V> com.google.common.collect.ImmutableSetMultimap<K, V> of(K k1, V v1) {
        com.google.common.collect.ImmutableSetMultimap.Builder<K, V> builder = builder();
        builder.put((com.google.common.collect.ImmutableSetMultimap.Builder<K, V>) k1, (K) v1);
        return builder.build();
    }

    public static <K, V> com.google.common.collect.ImmutableSetMultimap<K, V> of(K k1, V v1, K k2, V v2) {
        com.google.common.collect.ImmutableSetMultimap.Builder<K, V> builder = builder();
        builder.put((com.google.common.collect.ImmutableSetMultimap.Builder<K, V>) k1, (K) v1);
        builder.put((com.google.common.collect.ImmutableSetMultimap.Builder<K, V>) k2, (K) v2);
        return builder.build();
    }

    public static <K, V> com.google.common.collect.ImmutableSetMultimap<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3) {
        com.google.common.collect.ImmutableSetMultimap.Builder<K, V> builder = builder();
        builder.put((com.google.common.collect.ImmutableSetMultimap.Builder<K, V>) k1, (K) v1);
        builder.put((com.google.common.collect.ImmutableSetMultimap.Builder<K, V>) k2, (K) v2);
        builder.put((com.google.common.collect.ImmutableSetMultimap.Builder<K, V>) k3, (K) v3);
        return builder.build();
    }

    public static <K, V> com.google.common.collect.ImmutableSetMultimap<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4) {
        com.google.common.collect.ImmutableSetMultimap.Builder<K, V> builder = builder();
        builder.put((com.google.common.collect.ImmutableSetMultimap.Builder<K, V>) k1, (K) v1);
        builder.put((com.google.common.collect.ImmutableSetMultimap.Builder<K, V>) k2, (K) v2);
        builder.put((com.google.common.collect.ImmutableSetMultimap.Builder<K, V>) k3, (K) v3);
        builder.put((com.google.common.collect.ImmutableSetMultimap.Builder<K, V>) k4, (K) v4);
        return builder.build();
    }

    public static <K, V> com.google.common.collect.ImmutableSetMultimap<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        com.google.common.collect.ImmutableSetMultimap.Builder<K, V> builder = builder();
        builder.put((com.google.common.collect.ImmutableSetMultimap.Builder<K, V>) k1, (K) v1);
        builder.put((com.google.common.collect.ImmutableSetMultimap.Builder<K, V>) k2, (K) v2);
        builder.put((com.google.common.collect.ImmutableSetMultimap.Builder<K, V>) k3, (K) v3);
        builder.put((com.google.common.collect.ImmutableSetMultimap.Builder<K, V>) k4, (K) v4);
        builder.put((com.google.common.collect.ImmutableSetMultimap.Builder<K, V>) k5, (K) v5);
        return builder.build();
    }

    public static <K, V> com.google.common.collect.ImmutableSetMultimap.Builder<K, V> builder() {
        return new com.google.common.collect.ImmutableSetMultimap.Builder<>();
    }

    public static final class Builder<K, V> extends com.google.common.collect.ImmutableMultimap.Builder<K, V> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableMultimap.Builder
        public /* bridge */ /* synthetic */ com.google.common.collect.ImmutableMultimap.Builder put(java.lang.Object obj, java.lang.Object obj2) {
            return put((com.google.common.collect.ImmutableSetMultimap.Builder<K, V>) obj, obj2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableMultimap.Builder
        public /* bridge */ /* synthetic */ com.google.common.collect.ImmutableMultimap.Builder putAll(java.lang.Object obj, java.lang.Iterable iterable) {
            return putAll((com.google.common.collect.ImmutableSetMultimap.Builder<K, V>) obj, iterable);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableMultimap.Builder
        public /* bridge */ /* synthetic */ com.google.common.collect.ImmutableMultimap.Builder putAll(java.lang.Object obj, java.lang.Object[] objArr) {
            return putAll((com.google.common.collect.ImmutableSetMultimap.Builder<K, V>) obj, objArr);
        }

        @Override // com.google.common.collect.ImmutableMultimap.Builder
        java.util.Collection<V> newMutableValueCollection() {
            return com.google.common.collect.Platform.preservesInsertionOrderOnAddsSet();
        }

        @Override // com.google.common.collect.ImmutableMultimap.Builder
        public com.google.common.collect.ImmutableSetMultimap.Builder<K, V> put(K key, V value) {
            super.put((com.google.common.collect.ImmutableSetMultimap.Builder<K, V>) key, (K) value);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.Builder
        public com.google.common.collect.ImmutableSetMultimap.Builder<K, V> put(java.util.Map.Entry<? extends K, ? extends V> entry) {
            super.put((java.util.Map.Entry) entry);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.Builder
        public com.google.common.collect.ImmutableSetMultimap.Builder<K, V> putAll(java.lang.Iterable<? extends java.util.Map.Entry<? extends K, ? extends V>> entries) {
            super.putAll((java.lang.Iterable) entries);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.Builder
        public com.google.common.collect.ImmutableSetMultimap.Builder<K, V> putAll(K key, java.lang.Iterable<? extends V> values) {
            super.putAll((com.google.common.collect.ImmutableSetMultimap.Builder<K, V>) key, (java.lang.Iterable) values);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.Builder
        public com.google.common.collect.ImmutableSetMultimap.Builder<K, V> putAll(K key, V... values) {
            return putAll((com.google.common.collect.ImmutableSetMultimap.Builder<K, V>) key, (java.lang.Iterable) java.util.Arrays.asList(values));
        }

        @Override // com.google.common.collect.ImmutableMultimap.Builder
        public com.google.common.collect.ImmutableSetMultimap.Builder<K, V> putAll(com.google.common.collect.Multimap<? extends K, ? extends V> multimap) {
            for (java.util.Map.Entry<? extends K, ? extends java.util.Collection<? extends V>> entry : multimap.asMap().entrySet()) {
                putAll((com.google.common.collect.ImmutableSetMultimap.Builder<K, V>) entry.getKey(), (java.lang.Iterable) entry.getValue());
            }
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.Builder
        public com.google.common.collect.ImmutableSetMultimap.Builder<K, V> orderKeysBy(java.util.Comparator<? super K> keyComparator) {
            super.orderKeysBy((java.util.Comparator) keyComparator);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.Builder
        public com.google.common.collect.ImmutableSetMultimap.Builder<K, V> orderValuesBy(java.util.Comparator<? super V> valueComparator) {
            super.orderValuesBy((java.util.Comparator) valueComparator);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.Builder
        public com.google.common.collect.ImmutableSetMultimap<K, V> build() {
            java.util.Collection<java.util.Map.Entry<K, java.util.Collection<V>>> mapEntries = this.builderMap.entrySet();
            if (this.keyComparator != null) {
                mapEntries = com.google.common.collect.Ordering.from(this.keyComparator).onKeys().immutableSortedCopy(mapEntries);
            }
            return com.google.common.collect.ImmutableSetMultimap.fromMapEntries(mapEntries, this.valueComparator);
        }
    }

    public static <K, V> com.google.common.collect.ImmutableSetMultimap<K, V> copyOf(com.google.common.collect.Multimap<? extends K, ? extends V> multimap) {
        return copyOf(multimap, null);
    }

    private static <K, V> com.google.common.collect.ImmutableSetMultimap<K, V> copyOf(com.google.common.collect.Multimap<? extends K, ? extends V> multimap, java.util.Comparator<? super V> valueComparator) {
        com.google.common.base.Preconditions.checkNotNull(multimap);
        if (multimap.isEmpty() && valueComparator == null) {
            return of();
        }
        if (multimap instanceof com.google.common.collect.ImmutableSetMultimap) {
            com.google.common.collect.ImmutableSetMultimap<K, V> kvMultimap = (com.google.common.collect.ImmutableSetMultimap) multimap;
            if (!kvMultimap.isPartialView()) {
                return kvMultimap;
            }
        }
        return fromMapEntries(multimap.asMap().entrySet(), valueComparator);
    }

    public static <K, V> com.google.common.collect.ImmutableSetMultimap<K, V> copyOf(java.lang.Iterable<? extends java.util.Map.Entry<? extends K, ? extends V>> entries) {
        return new com.google.common.collect.ImmutableSetMultimap.Builder().putAll((java.lang.Iterable) entries).build();
    }

    static <K, V> com.google.common.collect.ImmutableSetMultimap<K, V> fromMapEntries(java.util.Collection<? extends java.util.Map.Entry<? extends K, ? extends java.util.Collection<? extends V>>> mapEntries, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.util.Comparator<? super V> valueComparator) {
        if (mapEntries.isEmpty()) {
            return of();
        }
        com.google.common.collect.ImmutableMap.Builder<K, com.google.common.collect.ImmutableSet<V>> builder = new com.google.common.collect.ImmutableMap.Builder<>(mapEntries.size());
        int size = 0;
        for (java.util.Map.Entry<? extends K, ? extends java.util.Collection<? extends V>> entry : mapEntries) {
            K key = entry.getKey();
            java.util.Collection<? extends V> values = entry.getValue();
            com.google.common.collect.ImmutableSet<V> set = valueSet(valueComparator, values);
            if (!set.isEmpty()) {
                builder.put(key, set);
                size += set.size();
            }
        }
        return new com.google.common.collect.ImmutableSetMultimap<>(builder.build(), size, valueComparator);
    }

    ImmutableSetMultimap(com.google.common.collect.ImmutableMap<K, com.google.common.collect.ImmutableSet<V>> map, int size, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.util.Comparator<? super V> valueComparator) {
        super(map, size);
        this.emptySet = emptySet(valueComparator);
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.Multimap
    public com.google.common.collect.ImmutableSet<V> get(@org.checkerframework.checker.nullness.compatqual.NullableDecl K key) {
        com.google.common.collect.ImmutableSet<V> set = (com.google.common.collect.ImmutableSet) this.map.get(key);
        return (com.google.common.collect.ImmutableSet) com.google.common.base.MoreObjects.firstNonNull(set, this.emptySet);
    }

    @Override // com.google.common.collect.ImmutableMultimap
    public com.google.common.collect.ImmutableSetMultimap<V, K> inverse() {
        com.google.common.collect.ImmutableSetMultimap<V, K> result = this.inverse;
        if (result != null) {
            return result;
        }
        com.google.common.collect.ImmutableSetMultimap<V, K> immutableSetMultimapInvert = invert();
        this.inverse = immutableSetMultimapInvert;
        return immutableSetMultimapInvert;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private com.google.common.collect.ImmutableSetMultimap<V, K> invert() {
        com.google.common.collect.ImmutableSetMultimap.Builder builder = builder();
        com.google.common.collect.UnmodifiableIterator it = entries().iterator();
        while (it.hasNext()) {
            java.util.Map.Entry<K, V> entry = (java.util.Map.Entry) it.next();
            builder.put((com.google.common.collect.ImmutableSetMultimap.Builder) entry.getValue(), (java.lang.Object) entry.getKey());
        }
        com.google.common.collect.ImmutableSetMultimap<V, K> invertedMultimap = builder.build();
        invertedMultimap.inverse = this;
        return invertedMultimap;
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.Multimap
    @java.lang.Deprecated
    public com.google.common.collect.ImmutableSet<V> removeAll(java.lang.Object key) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    @java.lang.Deprecated
    public com.google.common.collect.ImmutableSet<V> replaceValues(K key, java.lang.Iterable<? extends V> values) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public com.google.common.collect.ImmutableSet<java.util.Map.Entry<K, V>> entries() {
        com.google.common.collect.ImmutableSet<java.util.Map.Entry<K, V>> result = this.entries;
        if (result != null) {
            return result;
        }
        com.google.common.collect.ImmutableSetMultimap.EntrySet entrySet = new com.google.common.collect.ImmutableSetMultimap.EntrySet(this);
        this.entries = entrySet;
        return entrySet;
    }

    private static final class EntrySet<K, V> extends com.google.common.collect.ImmutableSet<java.util.Map.Entry<K, V>> {
        private final transient com.google.common.collect.ImmutableSetMultimap<K, V> multimap;

        EntrySet(com.google.common.collect.ImmutableSetMultimap<K, V> multimap) {
            this.multimap = multimap;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
            if (object instanceof java.util.Map.Entry) {
                java.util.Map.Entry<?, ?> entry = (java.util.Map.Entry) object;
                return this.multimap.containsEntry(entry.getKey(), entry.getValue());
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.multimap.size();
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.SortedIterable
        public com.google.common.collect.UnmodifiableIterator<java.util.Map.Entry<K, V>> iterator() {
            return this.multimap.entryIterator();
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return false;
        }
    }

    private static <V> com.google.common.collect.ImmutableSet<V> valueSet(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.util.Comparator<? super V> valueComparator, java.util.Collection<? extends V> values) {
        if (valueComparator == null) {
            return com.google.common.collect.ImmutableSet.copyOf((java.util.Collection) values);
        }
        return com.google.common.collect.ImmutableSortedSet.copyOf((java.util.Comparator) valueComparator, (java.util.Collection) values);
    }

    private static <V> com.google.common.collect.ImmutableSet<V> emptySet(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.util.Comparator<? super V> valueComparator) {
        if (valueComparator == null) {
            return com.google.common.collect.ImmutableSet.of();
        }
        return com.google.common.collect.ImmutableSortedSet.emptySet(valueComparator);
    }

    private static <V> com.google.common.collect.ImmutableSet.Builder<V> valuesBuilder(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.util.Comparator<? super V> valueComparator) {
        if (valueComparator == null) {
            return new com.google.common.collect.ImmutableSet.Builder<>();
        }
        return new com.google.common.collect.ImmutableSortedSet.Builder(valueComparator);
    }

    private void writeObject(java.io.ObjectOutputStream stream) throws java.io.IOException {
        stream.defaultWriteObject();
        stream.writeObject(valueComparator());
        com.google.common.collect.Serialization.writeMultimap(this, stream);
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    java.util.Comparator<? super V> valueComparator() {
        com.google.common.collect.ImmutableSet<V> immutableSet = this.emptySet;
        if (immutableSet instanceof com.google.common.collect.ImmutableSortedSet) {
            return ((com.google.common.collect.ImmutableSortedSet) immutableSet).comparator();
        }
        return null;
    }

    private static final class SetFieldSettersHolder {
        static final com.google.common.collect.Serialization.FieldSetter<com.google.common.collect.ImmutableSetMultimap> EMPTY_SET_FIELD_SETTER = com.google.common.collect.Serialization.getFieldSetter(com.google.common.collect.ImmutableSetMultimap.class, "emptySet");

        private SetFieldSettersHolder() {
        }
    }

    private void readObject(java.io.ObjectInputStream stream) throws java.lang.IllegalAccessException, java.lang.ClassNotFoundException, java.io.IOException, java.lang.IllegalArgumentException {
        stream.defaultReadObject();
        java.util.Comparator<java.lang.Object> valueComparator = (java.util.Comparator) stream.readObject();
        int keyCount = stream.readInt();
        if (keyCount < 0) {
            throw new java.io.InvalidObjectException(new java.lang.StringBuilder(29).append("Invalid key count ").append(keyCount).toString());
        }
        com.google.common.collect.ImmutableMap.Builder<java.lang.Object, com.google.common.collect.ImmutableSet<java.lang.Object>> builder = com.google.common.collect.ImmutableMap.builder();
        int tmpSize = 0;
        for (int i = 0; i < keyCount; i++) {
            java.lang.Object key = stream.readObject();
            int valueCount = stream.readInt();
            if (valueCount <= 0) {
                throw new java.io.InvalidObjectException(new java.lang.StringBuilder(31).append("Invalid value count ").append(valueCount).toString());
            }
            com.google.common.collect.ImmutableSet.Builder<java.lang.Object> valuesBuilder = valuesBuilder(valueComparator);
            for (int j = 0; j < valueCount; j++) {
                valuesBuilder.add((com.google.common.collect.ImmutableSet.Builder<java.lang.Object>) stream.readObject());
            }
            com.google.common.collect.ImmutableSet<java.lang.Object> valueSet = valuesBuilder.build();
            if (valueSet.size() != valueCount) {
                java.lang.String strValueOf = java.lang.String.valueOf(key);
                throw new java.io.InvalidObjectException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 40).append("Duplicate key-value pairs exist for key ").append(strValueOf).toString());
            }
            builder.put(key, valueSet);
            tmpSize += valueCount;
        }
        try {
            com.google.common.collect.ImmutableMap<java.lang.Object, com.google.common.collect.ImmutableSet<java.lang.Object>> tmpMap = builder.build();
            com.google.common.collect.ImmutableMultimap.FieldSettersHolder.MAP_FIELD_SETTER.set((com.google.common.collect.Serialization.FieldSetter<com.google.common.collect.ImmutableMultimap>) this, (java.lang.Object) tmpMap);
            com.google.common.collect.ImmutableMultimap.FieldSettersHolder.SIZE_FIELD_SETTER.set((com.google.common.collect.Serialization.FieldSetter<com.google.common.collect.ImmutableMultimap>) this, tmpSize);
            com.google.common.collect.ImmutableSetMultimap.SetFieldSettersHolder.EMPTY_SET_FIELD_SETTER.set((com.google.common.collect.Serialization.FieldSetter<com.google.common.collect.ImmutableSetMultimap>) this, (java.lang.Object) emptySet(valueComparator));
        } catch (java.lang.IllegalArgumentException e) {
            throw ((java.io.InvalidObjectException) new java.io.InvalidObjectException(e.getMessage()).initCause(e));
        }
    }
}
