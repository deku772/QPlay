package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class ImmutableBiMap<K, V> extends com.google.common.collect.ImmutableMap<K, V> implements com.google.common.collect.BiMap<K, V> {
    @Override // com.google.common.collect.BiMap
    public abstract com.google.common.collect.ImmutableBiMap<V, K> inverse();

    public static <K, V> com.google.common.collect.ImmutableBiMap<K, V> of() {
        return com.google.common.collect.RegularImmutableBiMap.EMPTY;
    }

    public static <K, V> com.google.common.collect.ImmutableBiMap<K, V> of(K k1, V v1) {
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(k1, v1);
        return new com.google.common.collect.RegularImmutableBiMap(new java.lang.Object[]{k1, v1}, 1);
    }

    public static <K, V> com.google.common.collect.ImmutableBiMap<K, V> of(K k1, V v1, K k2, V v2) {
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(k1, v1);
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(k2, v2);
        return new com.google.common.collect.RegularImmutableBiMap(new java.lang.Object[]{k1, v1, k2, v2}, 2);
    }

    public static <K, V> com.google.common.collect.ImmutableBiMap<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3) {
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(k1, v1);
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(k2, v2);
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(k3, v3);
        return new com.google.common.collect.RegularImmutableBiMap(new java.lang.Object[]{k1, v1, k2, v2, k3, v3}, 3);
    }

    public static <K, V> com.google.common.collect.ImmutableBiMap<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4) {
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(k1, v1);
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(k2, v2);
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(k3, v3);
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(k4, v4);
        return new com.google.common.collect.RegularImmutableBiMap(new java.lang.Object[]{k1, v1, k2, v2, k3, v3, k4, v4}, 4);
    }

    public static <K, V> com.google.common.collect.ImmutableBiMap<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(k1, v1);
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(k2, v2);
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(k3, v3);
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(k4, v4);
        com.google.common.collect.CollectPreconditions.checkEntryNotNull(k5, v5);
        return new com.google.common.collect.RegularImmutableBiMap(new java.lang.Object[]{k1, v1, k2, v2, k3, v3, k4, v4, k5, v5}, 5);
    }

    public static <K, V> com.google.common.collect.ImmutableBiMap.Builder<K, V> builder() {
        return new com.google.common.collect.ImmutableBiMap.Builder<>();
    }

    public static <K, V> com.google.common.collect.ImmutableBiMap.Builder<K, V> builderWithExpectedSize(int expectedSize) {
        com.google.common.collect.CollectPreconditions.checkNonnegative(expectedSize, "expectedSize");
        return new com.google.common.collect.ImmutableBiMap.Builder<>(expectedSize);
    }

    public static final class Builder<K, V> extends com.google.common.collect.ImmutableMap.Builder<K, V> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableMap.Builder
        public /* bridge */ /* synthetic */ com.google.common.collect.ImmutableMap.Builder put(java.lang.Object obj, java.lang.Object obj2) {
            return put((com.google.common.collect.ImmutableBiMap.Builder<K, V>) obj, obj2);
        }

        public Builder() {
        }

        Builder(int size) {
            super(size);
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        public com.google.common.collect.ImmutableBiMap.Builder<K, V> put(K key, V value) {
            super.put((com.google.common.collect.ImmutableBiMap.Builder<K, V>) key, (K) value);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        public com.google.common.collect.ImmutableBiMap.Builder<K, V> put(java.util.Map.Entry<? extends K, ? extends V> entry) {
            super.put((java.util.Map.Entry) entry);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        public com.google.common.collect.ImmutableBiMap.Builder<K, V> putAll(java.util.Map<? extends K, ? extends V> map) {
            super.putAll((java.util.Map) map);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        public com.google.common.collect.ImmutableBiMap.Builder<K, V> putAll(java.lang.Iterable<? extends java.util.Map.Entry<? extends K, ? extends V>> entries) {
            super.putAll((java.lang.Iterable) entries);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        public com.google.common.collect.ImmutableBiMap.Builder<K, V> orderEntriesByValue(java.util.Comparator<? super V> valueComparator) {
            super.orderEntriesByValue((java.util.Comparator) valueComparator);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        public com.google.common.collect.ImmutableBiMap<K, V> build() {
            if (this.size == 0) {
                return com.google.common.collect.ImmutableBiMap.of();
            }
            sortEntries();
            this.entriesUsed = true;
            return new com.google.common.collect.RegularImmutableBiMap(this.alternatingKeysAndValues, this.size);
        }
    }

    public static <K, V> com.google.common.collect.ImmutableBiMap<K, V> copyOf(java.util.Map<? extends K, ? extends V> map) {
        if (map instanceof com.google.common.collect.ImmutableBiMap) {
            com.google.common.collect.ImmutableBiMap<K, V> bimap = (com.google.common.collect.ImmutableBiMap) map;
            if (!bimap.isPartialView()) {
                return bimap;
            }
        }
        return copyOf((java.lang.Iterable) map.entrySet());
    }

    public static <K, V> com.google.common.collect.ImmutableBiMap<K, V> copyOf(java.lang.Iterable<? extends java.util.Map.Entry<? extends K, ? extends V>> entries) {
        int estimatedSize;
        if (entries instanceof java.util.Collection) {
            estimatedSize = ((java.util.Collection) entries).size();
        } else {
            estimatedSize = 4;
        }
        return new com.google.common.collect.ImmutableBiMap.Builder(estimatedSize).putAll((java.lang.Iterable) entries).build();
    }

    ImmutableBiMap() {
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public com.google.common.collect.ImmutableSet<V> values() {
        return inverse().keySet();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.ImmutableMap
    public final com.google.common.collect.ImmutableSet<V> createValues() {
        throw new java.lang.AssertionError("should never be called");
    }

    @Override // com.google.common.collect.BiMap
    @java.lang.Deprecated
    public V forcePut(K key, V value) {
        throw new java.lang.UnsupportedOperationException();
    }

    private static class SerializedForm<K, V> extends com.google.common.collect.ImmutableMap.SerializedForm<K, V> {
        private static final long serialVersionUID = 0;

        SerializedForm(com.google.common.collect.ImmutableBiMap<K, V> bimap) {
            super(bimap);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ImmutableMap.SerializedForm
        public com.google.common.collect.ImmutableBiMap.Builder<K, V> makeBuilder(int size) {
            return new com.google.common.collect.ImmutableBiMap.Builder<>(size);
        }
    }

    @Override // com.google.common.collect.ImmutableMap
    java.lang.Object writeReplace() {
        return new com.google.common.collect.ImmutableBiMap.SerializedForm(this);
    }
}
