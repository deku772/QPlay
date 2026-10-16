package com.google.common.cache;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class AbstractCache<K, V> implements com.google.common.cache.Cache<K, V> {

    public interface StatsCounter {
        void recordEviction();

        void recordHits(int i);

        void recordLoadException(long j);

        void recordLoadSuccess(long j);

        void recordMisses(int i);

        com.google.common.cache.CacheStats snapshot();
    }

    protected AbstractCache() {
    }

    @Override // com.google.common.cache.Cache
    public V get(K key, java.util.concurrent.Callable<? extends V> valueLoader) throws java.util.concurrent.ExecutionException {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.cache.Cache
    public com.google.common.collect.ImmutableMap<K, V> getAllPresent(java.lang.Iterable<?> keys) {
        V value;
        java.util.LinkedHashMap linkedHashMapNewLinkedHashMap = com.google.common.collect.Maps.newLinkedHashMap();
        for (java.lang.Object key : keys) {
            if (!linkedHashMapNewLinkedHashMap.containsKey(key) && (value = getIfPresent(key)) != null) {
                linkedHashMapNewLinkedHashMap.put(key, value);
            }
        }
        return com.google.common.collect.ImmutableMap.copyOf((java.util.Map) linkedHashMapNewLinkedHashMap);
    }

    @Override // com.google.common.cache.Cache
    public void put(K key, V value) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.cache.Cache
    public void putAll(java.util.Map<? extends K, ? extends V> m) {
        for (java.util.Map.Entry<? extends K, ? extends V> entry : m.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.common.cache.Cache
    public void cleanUp() {
    }

    @Override // com.google.common.cache.Cache
    public long size() {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.cache.Cache
    public void invalidate(java.lang.Object key) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.cache.Cache
    public void invalidateAll(java.lang.Iterable<?> keys) {
        for (java.lang.Object key : keys) {
            invalidate(key);
        }
    }

    @Override // com.google.common.cache.Cache
    public void invalidateAll() {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.cache.Cache
    public com.google.common.cache.CacheStats stats() {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.cache.Cache
    public java.util.concurrent.ConcurrentMap<K, V> asMap() {
        throw new java.lang.UnsupportedOperationException();
    }

    public static final class SimpleStatsCounter implements com.google.common.cache.AbstractCache.StatsCounter {
        private final com.google.common.cache.LongAddable hitCount = com.google.common.cache.LongAddables.create();
        private final com.google.common.cache.LongAddable missCount = com.google.common.cache.LongAddables.create();
        private final com.google.common.cache.LongAddable loadSuccessCount = com.google.common.cache.LongAddables.create();
        private final com.google.common.cache.LongAddable loadExceptionCount = com.google.common.cache.LongAddables.create();
        private final com.google.common.cache.LongAddable totalLoadTime = com.google.common.cache.LongAddables.create();
        private final com.google.common.cache.LongAddable evictionCount = com.google.common.cache.LongAddables.create();

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        public void recordHits(int count) {
            this.hitCount.add(count);
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        public void recordMisses(int count) {
            this.missCount.add(count);
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        public void recordLoadSuccess(long loadTime) {
            this.loadSuccessCount.increment();
            this.totalLoadTime.add(loadTime);
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        public void recordLoadException(long loadTime) {
            this.loadExceptionCount.increment();
            this.totalLoadTime.add(loadTime);
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        public void recordEviction() {
            this.evictionCount.increment();
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        public com.google.common.cache.CacheStats snapshot() {
            return new com.google.common.cache.CacheStats(negativeToMaxValue(this.hitCount.sum()), negativeToMaxValue(this.missCount.sum()), negativeToMaxValue(this.loadSuccessCount.sum()), negativeToMaxValue(this.loadExceptionCount.sum()), negativeToMaxValue(this.totalLoadTime.sum()), negativeToMaxValue(this.evictionCount.sum()));
        }

        private static long negativeToMaxValue(long value) {
            if (value >= 0) {
                return value;
            }
            return Long.MAX_VALUE;
        }

        public void incrementBy(com.google.common.cache.AbstractCache.StatsCounter other) {
            com.google.common.cache.CacheStats otherStats = other.snapshot();
            this.hitCount.add(otherStats.hitCount());
            this.missCount.add(otherStats.missCount());
            this.loadSuccessCount.add(otherStats.loadSuccessCount());
            this.loadExceptionCount.add(otherStats.loadExceptionCount());
            this.totalLoadTime.add(otherStats.totalLoadTime());
            this.evictionCount.add(otherStats.evictionCount());
        }
    }
}
