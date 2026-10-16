package com.google.common.graph;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class MapIteratorCache<K, V> {
    private final java.util.Map<K, V> backingMap;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private volatile transient java.util.Map.Entry<K, V> cacheEntry;

    MapIteratorCache(java.util.Map<K, V> backingMap) {
        this.backingMap = (java.util.Map) com.google.common.base.Preconditions.checkNotNull(backingMap);
    }

    public final V put(@org.checkerframework.checker.nullness.compatqual.NullableDecl K key, @org.checkerframework.checker.nullness.compatqual.NullableDecl V value) {
        clearCache();
        return this.backingMap.put(key, value);
    }

    public final V remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
        clearCache();
        return this.backingMap.remove(key);
    }

    public final void clear() {
        clearCache();
        this.backingMap.clear();
    }

    public V get(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
        V value = getIfCached(key);
        return value != null ? value : getWithoutCaching(key);
    }

    public final V getWithoutCaching(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
        return this.backingMap.get(key);
    }

    public final boolean containsKey(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
        return getIfCached(key) != null || this.backingMap.containsKey(key);
    }

    public final java.util.Set<K> unmodifiableKeySet() {
        return new java.util.AbstractSet<K>() { // from class: com.google.common.graph.MapIteratorCache.1
            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public com.google.common.collect.UnmodifiableIterator<K> iterator() {
                final java.util.Iterator<java.util.Map.Entry<K, V>> entryIterator = com.google.common.graph.MapIteratorCache.this.backingMap.entrySet().iterator();
                return new com.google.common.collect.UnmodifiableIterator<K>() { // from class: com.google.common.graph.MapIteratorCache.1.1
                    @Override // java.util.Iterator
                    public boolean hasNext() {
                        return entryIterator.hasNext();
                    }

                    @Override // java.util.Iterator
                    public K next() {
                        java.util.Map.Entry<K, V> entry = (java.util.Map.Entry) entryIterator.next();
                        com.google.common.graph.MapIteratorCache.this.cacheEntry = entry;
                        return entry.getKey();
                    }
                };
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return com.google.common.graph.MapIteratorCache.this.backingMap.size();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
                return com.google.common.graph.MapIteratorCache.this.containsKey(key);
            }
        };
    }

    protected V getIfCached(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
        java.util.Map.Entry<K, V> entry = this.cacheEntry;
        if (entry != null && entry.getKey() == key) {
            return entry.getValue();
        }
        return null;
    }

    protected void clearCache() {
        this.cacheEntry = null;
    }
}
