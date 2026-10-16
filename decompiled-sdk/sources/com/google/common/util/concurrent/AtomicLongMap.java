package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class AtomicLongMap<K> implements java.io.Serializable {

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private transient java.util.Map<K, java.lang.Long> asMap;
    private final java.util.concurrent.ConcurrentHashMap<K, java.util.concurrent.atomic.AtomicLong> map;

    private AtomicLongMap(java.util.concurrent.ConcurrentHashMap<K, java.util.concurrent.atomic.AtomicLong> map) {
        this.map = (java.util.concurrent.ConcurrentHashMap) com.google.common.base.Preconditions.checkNotNull(map);
    }

    public static <K> com.google.common.util.concurrent.AtomicLongMap<K> create() {
        return new com.google.common.util.concurrent.AtomicLongMap<>(new java.util.concurrent.ConcurrentHashMap());
    }

    public static <K> com.google.common.util.concurrent.AtomicLongMap<K> create(java.util.Map<? extends K, ? extends java.lang.Long> m) {
        com.google.common.util.concurrent.AtomicLongMap<K> result = create();
        result.putAll(m);
        return result;
    }

    public long get(K key) {
        java.util.concurrent.atomic.AtomicLong atomic = this.map.get(key);
        if (atomic == null) {
            return 0L;
        }
        return atomic.get();
    }

    public long incrementAndGet(K key) {
        return addAndGet(key, 1L);
    }

    public long decrementAndGet(K key) {
        return addAndGet(key, -1L);
    }

    public long addAndGet(K key, long delta) {
        java.util.concurrent.atomic.AtomicLong atomic;
        long oldValue;
        long newValue;
        do {
            atomic = this.map.get(key);
            if (atomic == null && (atomic = this.map.putIfAbsent(key, new java.util.concurrent.atomic.AtomicLong(delta))) == null) {
                return delta;
            }
            do {
                oldValue = atomic.get();
                if (oldValue != 0) {
                    newValue = oldValue + delta;
                }
            } while (!atomic.compareAndSet(oldValue, newValue));
            return newValue;
        } while (!this.map.replace(key, atomic, new java.util.concurrent.atomic.AtomicLong(delta)));
        return delta;
    }

    public long getAndIncrement(K key) {
        return getAndAdd(key, 1L);
    }

    public long getAndDecrement(K key) {
        return getAndAdd(key, -1L);
    }

    public long getAndAdd(K key, long delta) {
        java.util.concurrent.atomic.AtomicLong atomic;
        long oldValue;
        long newValue;
        do {
            atomic = this.map.get(key);
            if (atomic == null && (atomic = this.map.putIfAbsent(key, new java.util.concurrent.atomic.AtomicLong(delta))) == null) {
                return 0L;
            }
            do {
                oldValue = atomic.get();
                if (oldValue != 0) {
                    newValue = oldValue + delta;
                }
            } while (!atomic.compareAndSet(oldValue, newValue));
            return oldValue;
        } while (!this.map.replace(key, atomic, new java.util.concurrent.atomic.AtomicLong(delta)));
        return 0L;
    }

    public long put(K key, long newValue) {
        java.util.concurrent.atomic.AtomicLong atomic;
        long oldValue;
        do {
            atomic = this.map.get(key);
            if (atomic == null && (atomic = this.map.putIfAbsent(key, new java.util.concurrent.atomic.AtomicLong(newValue))) == null) {
                return 0L;
            }
            do {
                oldValue = atomic.get();
                if (oldValue == 0) {
                }
            } while (!atomic.compareAndSet(oldValue, newValue));
            return oldValue;
        } while (!this.map.replace(key, atomic, new java.util.concurrent.atomic.AtomicLong(newValue)));
        return 0L;
    }

    public void putAll(java.util.Map<? extends K, ? extends java.lang.Long> m) {
        for (java.util.Map.Entry<? extends K, ? extends java.lang.Long> entry : m.entrySet()) {
            put(entry.getKey(), entry.getValue().longValue());
        }
    }

    public long remove(K key) {
        long oldValue;
        java.util.concurrent.atomic.AtomicLong atomic = this.map.get(key);
        if (atomic == null) {
            return 0L;
        }
        do {
            oldValue = atomic.get();
            if (oldValue == 0) {
                break;
            }
        } while (!atomic.compareAndSet(oldValue, 0L));
        this.map.remove(key, atomic);
        return oldValue;
    }

    boolean remove(K key, long value) {
        java.util.concurrent.atomic.AtomicLong atomic = this.map.get(key);
        if (atomic == null) {
            return false;
        }
        long oldValue = atomic.get();
        if (oldValue != value) {
            return false;
        }
        if (oldValue != 0 && !atomic.compareAndSet(oldValue, 0L)) {
            return false;
        }
        this.map.remove(key, atomic);
        return true;
    }

    public boolean removeIfZero(K key) {
        return remove(key, 0L);
    }

    public void removeAllZeros() {
        java.util.Iterator<java.util.Map.Entry<K, java.util.concurrent.atomic.AtomicLong>> entryIterator = this.map.entrySet().iterator();
        while (entryIterator.hasNext()) {
            java.util.Map.Entry<K, java.util.concurrent.atomic.AtomicLong> entry = entryIterator.next();
            java.util.concurrent.atomic.AtomicLong atomic = entry.getValue();
            if (atomic != null && atomic.get() == 0) {
                entryIterator.remove();
            }
        }
    }

    public long sum() {
        long sum = 0;
        for (java.util.concurrent.atomic.AtomicLong value : this.map.values()) {
            sum += value.get();
        }
        return sum;
    }

    public java.util.Map<K, java.lang.Long> asMap() {
        java.util.Map<K, java.lang.Long> result = this.asMap;
        if (result != null) {
            return result;
        }
        java.util.Map<K, java.lang.Long> mapCreateAsMap = createAsMap();
        this.asMap = mapCreateAsMap;
        return mapCreateAsMap;
    }

    private java.util.Map<K, java.lang.Long> createAsMap() {
        return java.util.Collections.unmodifiableMap(com.google.common.collect.Maps.transformValues(this.map, new com.google.common.base.Function<java.util.concurrent.atomic.AtomicLong, java.lang.Long>(this) { // from class: com.google.common.util.concurrent.AtomicLongMap.1
            @Override // com.google.common.base.Function
            public java.lang.Long apply(java.util.concurrent.atomic.AtomicLong atomic) {
                return java.lang.Long.valueOf(atomic.get());
            }
        }));
    }

    public boolean containsKey(java.lang.Object key) {
        return this.map.containsKey(key);
    }

    public int size() {
        return this.map.size();
    }

    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    public void clear() {
        this.map.clear();
    }

    public java.lang.String toString() {
        return this.map.toString();
    }

    long putIfAbsent(K key, long newValue) {
        java.util.concurrent.atomic.AtomicLong atomic;
        do {
            atomic = this.map.get(key);
            if (atomic == null && (atomic = this.map.putIfAbsent(key, new java.util.concurrent.atomic.AtomicLong(newValue))) == null) {
                return 0L;
            }
            long oldValue = atomic.get();
            if (oldValue != 0) {
                return oldValue;
            }
        } while (!this.map.replace(key, atomic, new java.util.concurrent.atomic.AtomicLong(newValue)));
        return 0L;
    }

    boolean replace(K key, long expectedOldValue, long newValue) {
        if (expectedOldValue == 0) {
            return putIfAbsent(key, newValue) == 0;
        }
        java.util.concurrent.atomic.AtomicLong atomic = this.map.get(key);
        if (atomic == null) {
            return false;
        }
        return atomic.compareAndSet(expectedOldValue, newValue);
    }
}
