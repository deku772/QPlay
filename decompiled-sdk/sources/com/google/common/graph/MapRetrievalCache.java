package com.google.common.graph;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class MapRetrievalCache<K, V> extends com.google.common.graph.MapIteratorCache<K, V> {

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private volatile transient com.google.common.graph.MapRetrievalCache.CacheEntry<K, V> cacheEntry1;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private volatile transient com.google.common.graph.MapRetrievalCache.CacheEntry<K, V> cacheEntry2;

    MapRetrievalCache(java.util.Map<K, V> backingMap) {
        super(backingMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.graph.MapIteratorCache
    public V get(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        V value = getIfCached(obj);
        if (value != null) {
            return value;
        }
        V value2 = getWithoutCaching(obj);
        if (value2 != null) {
            addToCache(obj, value2);
        }
        return value2;
    }

    @Override // com.google.common.graph.MapIteratorCache
    protected V getIfCached(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        V v = (V) super.getIfCached(obj);
        if (v != null) {
            return v;
        }
        com.google.common.graph.MapRetrievalCache.CacheEntry<K, V> cacheEntry = this.cacheEntry1;
        if (cacheEntry != null && cacheEntry.key == obj) {
            return cacheEntry.value;
        }
        com.google.common.graph.MapRetrievalCache.CacheEntry<K, V> cacheEntry2 = this.cacheEntry2;
        if (cacheEntry2 != null && cacheEntry2.key == obj) {
            addToCache(cacheEntry2);
            return cacheEntry2.value;
        }
        return null;
    }

    @Override // com.google.common.graph.MapIteratorCache
    protected void clearCache() {
        super.clearCache();
        this.cacheEntry1 = null;
        this.cacheEntry2 = null;
    }

    private void addToCache(K key, V value) {
        addToCache(new com.google.common.graph.MapRetrievalCache.CacheEntry<>(key, value));
    }

    private void addToCache(com.google.common.graph.MapRetrievalCache.CacheEntry<K, V> entry) {
        this.cacheEntry2 = this.cacheEntry1;
        this.cacheEntry1 = entry;
    }

    private static final class CacheEntry<K, V> {
        final K key;
        final V value;

        CacheEntry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }
}
