package com.google.common.cache;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class LocalCache<K, V> extends java.util.AbstractMap<K, V> implements java.util.concurrent.ConcurrentMap<K, V> {
    static final int CONTAINS_VALUE_RETRIES = 3;
    static final int DRAIN_MAX = 16;
    static final int DRAIN_THRESHOLD = 63;
    static final int MAXIMUM_CAPACITY = 1073741824;
    static final int MAX_SEGMENTS = 65536;
    final int concurrencyLevel;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    final com.google.common.cache.CacheLoader<? super K, V> defaultLoader;
    final com.google.common.cache.LocalCache.EntryFactory entryFactory;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    java.util.Set<java.util.Map.Entry<K, V>> entrySet;
    final long expireAfterAccessNanos;
    final long expireAfterWriteNanos;
    final com.google.common.cache.AbstractCache.StatsCounter globalStatsCounter;
    final com.google.common.base.Equivalence<java.lang.Object> keyEquivalence;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    java.util.Set<K> keySet;
    final com.google.common.cache.LocalCache.Strength keyStrength;
    final long maxWeight;
    final long refreshNanos;
    final com.google.common.cache.RemovalListener<K, V> removalListener;
    final java.util.Queue<com.google.common.cache.RemovalNotification<K, V>> removalNotificationQueue;
    final int segmentMask;
    final int segmentShift;
    final com.google.common.cache.LocalCache.Segment<K, V>[] segments;
    final com.google.common.base.Ticker ticker;
    final com.google.common.base.Equivalence<java.lang.Object> valueEquivalence;
    final com.google.common.cache.LocalCache.Strength valueStrength;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    java.util.Collection<V> values;
    final com.google.common.cache.Weigher<K, V> weigher;
    static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(com.google.common.cache.LocalCache.class.getName());
    static final com.google.common.cache.LocalCache.ValueReference<java.lang.Object, java.lang.Object> UNSET = new com.google.common.cache.LocalCache.ValueReference<java.lang.Object, java.lang.Object>() { // from class: com.google.common.cache.LocalCache.1
        @Override // com.google.common.cache.LocalCache.ValueReference
        public java.lang.Object get() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public int getWeight() {
            return 0;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public com.google.common.cache.ReferenceEntry<java.lang.Object, java.lang.Object> getEntry() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public com.google.common.cache.LocalCache.ValueReference<java.lang.Object, java.lang.Object> copyFor(java.lang.ref.ReferenceQueue<java.lang.Object> queue, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object value, com.google.common.cache.ReferenceEntry<java.lang.Object, java.lang.Object> entry) {
            return this;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isLoading() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isActive() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public java.lang.Object waitForValue() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public void notifyNewValue(java.lang.Object newValue) {
        }
    };
    static final java.util.Queue<?> DISCARDING_QUEUE = new java.util.AbstractQueue<java.lang.Object>() { // from class: com.google.common.cache.LocalCache.2
        @Override // java.util.Queue
        public boolean offer(java.lang.Object o) {
            return true;
        }

        @Override // java.util.Queue
        public java.lang.Object peek() {
            return null;
        }

        @Override // java.util.Queue
        public java.lang.Object poll() {
            return null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public java.util.Iterator<java.lang.Object> iterator() {
            return com.google.common.collect.ImmutableSet.of().iterator();
        }
    };

    enum Strength {
        STRONG { // from class: com.google.common.cache.LocalCache.Strength.1
            @Override // com.google.common.cache.LocalCache.Strength
            <K, V> com.google.common.cache.LocalCache.ValueReference<K, V> referenceValue(com.google.common.cache.LocalCache.Segment<K, V> segment, com.google.common.cache.ReferenceEntry<K, V> entry, V value, int weight) {
                if (weight == 1) {
                    return new com.google.common.cache.LocalCache.StrongValueReference(value);
                }
                return new com.google.common.cache.LocalCache.WeightedStrongValueReference(value, weight);
            }

            @Override // com.google.common.cache.LocalCache.Strength
            com.google.common.base.Equivalence<java.lang.Object> defaultEquivalence() {
                return com.google.common.base.Equivalence.equals();
            }
        },
        SOFT { // from class: com.google.common.cache.LocalCache.Strength.2
            @Override // com.google.common.cache.LocalCache.Strength
            <K, V> com.google.common.cache.LocalCache.ValueReference<K, V> referenceValue(com.google.common.cache.LocalCache.Segment<K, V> segment, com.google.common.cache.ReferenceEntry<K, V> entry, V value, int weight) {
                if (weight == 1) {
                    return new com.google.common.cache.LocalCache.SoftValueReference(segment.valueReferenceQueue, value, entry);
                }
                return new com.google.common.cache.LocalCache.WeightedSoftValueReference(segment.valueReferenceQueue, value, entry, weight);
            }

            @Override // com.google.common.cache.LocalCache.Strength
            com.google.common.base.Equivalence<java.lang.Object> defaultEquivalence() {
                return com.google.common.base.Equivalence.identity();
            }
        },
        WEAK { // from class: com.google.common.cache.LocalCache.Strength.3
            @Override // com.google.common.cache.LocalCache.Strength
            <K, V> com.google.common.cache.LocalCache.ValueReference<K, V> referenceValue(com.google.common.cache.LocalCache.Segment<K, V> segment, com.google.common.cache.ReferenceEntry<K, V> entry, V value, int weight) {
                if (weight == 1) {
                    return new com.google.common.cache.LocalCache.WeakValueReference(segment.valueReferenceQueue, value, entry);
                }
                return new com.google.common.cache.LocalCache.WeightedWeakValueReference(segment.valueReferenceQueue, value, entry, weight);
            }

            @Override // com.google.common.cache.LocalCache.Strength
            com.google.common.base.Equivalence<java.lang.Object> defaultEquivalence() {
                return com.google.common.base.Equivalence.identity();
            }
        };

        abstract com.google.common.base.Equivalence<java.lang.Object> defaultEquivalence();

        abstract <K, V> com.google.common.cache.LocalCache.ValueReference<K, V> referenceValue(com.google.common.cache.LocalCache.Segment<K, V> segment, com.google.common.cache.ReferenceEntry<K, V> referenceEntry, V v, int i);
    }

    interface ValueReference<K, V> {
        com.google.common.cache.LocalCache.ValueReference<K, V> copyFor(java.lang.ref.ReferenceQueue<V> referenceQueue, @org.checkerframework.checker.nullness.compatqual.NullableDecl V v, com.google.common.cache.ReferenceEntry<K, V> referenceEntry);

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        V get();

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        com.google.common.cache.ReferenceEntry<K, V> getEntry();

        int getWeight();

        boolean isActive();

        boolean isLoading();

        void notifyNewValue(@org.checkerframework.checker.nullness.compatqual.NullableDecl V v);

        V waitForValue() throws java.util.concurrent.ExecutionException;
    }

    LocalCache(com.google.common.cache.CacheBuilder<? super K, ? super V> cacheBuilder, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.cache.CacheLoader<? super K, V> cacheLoader) {
        java.util.Queue<com.google.common.cache.RemovalNotification<K, V>> concurrentLinkedQueue;
        this.concurrencyLevel = java.lang.Math.min(cacheBuilder.getConcurrencyLevel(), 65536);
        com.google.common.cache.LocalCache.Strength keyStrength = cacheBuilder.getKeyStrength();
        this.keyStrength = keyStrength;
        this.valueStrength = cacheBuilder.getValueStrength();
        this.keyEquivalence = cacheBuilder.getKeyEquivalence();
        this.valueEquivalence = cacheBuilder.getValueEquivalence();
        long maximumWeight = cacheBuilder.getMaximumWeight();
        this.maxWeight = maximumWeight;
        this.weigher = (com.google.common.cache.Weigher<K, V>) cacheBuilder.getWeigher();
        this.expireAfterAccessNanos = cacheBuilder.getExpireAfterAccessNanos();
        this.expireAfterWriteNanos = cacheBuilder.getExpireAfterWriteNanos();
        this.refreshNanos = cacheBuilder.getRefreshNanos();
        com.google.common.cache.CacheBuilder.NullListener nullListener = (com.google.common.cache.RemovalListener<K, V>) cacheBuilder.getRemovalListener();
        this.removalListener = nullListener;
        if (nullListener == com.google.common.cache.CacheBuilder.NullListener.INSTANCE) {
            concurrentLinkedQueue = discardingQueue();
        } else {
            concurrentLinkedQueue = new java.util.concurrent.ConcurrentLinkedQueue<>();
        }
        this.removalNotificationQueue = concurrentLinkedQueue;
        this.ticker = cacheBuilder.getTicker(recordsTime());
        this.entryFactory = com.google.common.cache.LocalCache.EntryFactory.getFactory(keyStrength, usesAccessEntries(), usesWriteEntries());
        this.globalStatsCounter = cacheBuilder.getStatsCounterSupplier().get();
        this.defaultLoader = cacheLoader;
        int iMin = java.lang.Math.min(cacheBuilder.getInitialCapacity(), 1073741824);
        if (evictsBySize() && !customWeigher()) {
            iMin = (int) java.lang.Math.min(iMin, maximumWeight);
        }
        int i = 0;
        int i2 = 1;
        while (i2 < this.concurrencyLevel && (!evictsBySize() || i2 * 20 <= this.maxWeight)) {
            i++;
            i2 <<= 1;
        }
        this.segmentShift = 32 - i;
        this.segmentMask = i2 - 1;
        this.segments = newSegmentArray(i2);
        int i3 = iMin / i2;
        int i4 = 1;
        while (i4 < (i3 * i2 < iMin ? i3 + 1 : i3)) {
            i4 <<= 1;
        }
        if (evictsBySize()) {
            long j = this.maxWeight;
            long j2 = (j / i2) + 1;
            long j3 = j % i2;
            int i5 = 0;
            while (true) {
                com.google.common.cache.LocalCache.Segment<K, V>[] segmentArr = this.segments;
                if (i5 < segmentArr.length) {
                    if (i5 == j3) {
                        j2--;
                    }
                    segmentArr[i5] = createSegment(i4, j2, cacheBuilder.getStatsCounterSupplier().get());
                    i5++;
                } else {
                    return;
                }
            }
        } else {
            int i6 = 0;
            while (true) {
                com.google.common.cache.LocalCache.Segment<K, V>[] segmentArr2 = this.segments;
                if (i6 < segmentArr2.length) {
                    segmentArr2[i6] = createSegment(i4, -1L, cacheBuilder.getStatsCounterSupplier().get());
                    i6++;
                } else {
                    return;
                }
            }
        }
    }

    boolean evictsBySize() {
        return this.maxWeight >= 0;
    }

    boolean customWeigher() {
        return this.weigher != com.google.common.cache.CacheBuilder.OneWeigher.INSTANCE;
    }

    boolean expires() {
        return expiresAfterWrite() || expiresAfterAccess();
    }

    boolean expiresAfterWrite() {
        return this.expireAfterWriteNanos > 0;
    }

    boolean expiresAfterAccess() {
        return this.expireAfterAccessNanos > 0;
    }

    boolean refreshes() {
        return this.refreshNanos > 0;
    }

    boolean usesAccessQueue() {
        return expiresAfterAccess() || evictsBySize();
    }

    boolean usesWriteQueue() {
        return expiresAfterWrite();
    }

    boolean recordsWrite() {
        return expiresAfterWrite() || refreshes();
    }

    boolean recordsAccess() {
        return expiresAfterAccess();
    }

    boolean recordsTime() {
        return recordsWrite() || recordsAccess();
    }

    boolean usesWriteEntries() {
        return usesWriteQueue() || recordsWrite();
    }

    boolean usesAccessEntries() {
        return usesAccessQueue() || recordsAccess();
    }

    boolean usesKeyReferences() {
        return this.keyStrength != com.google.common.cache.LocalCache.Strength.STRONG;
    }

    boolean usesValueReferences() {
        return this.valueStrength != com.google.common.cache.LocalCache.Strength.STRONG;
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.google.common.cache.LocalCache$EntryFactory, still in use, count: 1, list:
  (r0v0 com.google.common.cache.LocalCache$EntryFactory) from 0x0058: FILLED_NEW_ARRAY 
  (r0v0 com.google.common.cache.LocalCache$EntryFactory)
  (r1v1 com.google.common.cache.LocalCache$EntryFactory)
  (r3v1 com.google.common.cache.LocalCache$EntryFactory)
  (r5v1 com.google.common.cache.LocalCache$EntryFactory)
  (r7v1 com.google.common.cache.LocalCache$EntryFactory)
  (r9v1 com.google.common.cache.LocalCache$EntryFactory)
  (r11v1 com.google.common.cache.LocalCache$EntryFactory)
  (r13v1 com.google.common.cache.LocalCache$EntryFactory)
 A[WRAPPED] (LINE:550) elemType: com.google.common.cache.LocalCache$EntryFactory
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    static abstract class EntryFactory {
        STRONG { // from class: com.google.common.cache.LocalCache.EntryFactory.1
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.ReferenceEntry<K, V> newEntry(com.google.common.cache.LocalCache.Segment<K, V> segment, K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.cache.ReferenceEntry<K, V> next) {
                return new com.google.common.cache.LocalCache.StrongEntry(key, hash, next);
            }
        },
        STRONG_ACCESS { // from class: com.google.common.cache.LocalCache.EntryFactory.2
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.ReferenceEntry<K, V> newEntry(com.google.common.cache.LocalCache.Segment<K, V> segment, K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.cache.ReferenceEntry<K, V> next) {
                return new com.google.common.cache.LocalCache.StrongAccessEntry(key, hash, next);
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.ReferenceEntry<K, V> copyEntry(com.google.common.cache.LocalCache.Segment<K, V> segment, com.google.common.cache.ReferenceEntry<K, V> original, com.google.common.cache.ReferenceEntry<K, V> newNext) {
                com.google.common.cache.ReferenceEntry<K, V> newEntry = super.copyEntry(segment, original, newNext);
                copyAccessEntry(original, newEntry);
                return newEntry;
            }
        },
        STRONG_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.3
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.ReferenceEntry<K, V> newEntry(com.google.common.cache.LocalCache.Segment<K, V> segment, K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.cache.ReferenceEntry<K, V> next) {
                return new com.google.common.cache.LocalCache.StrongWriteEntry(key, hash, next);
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.ReferenceEntry<K, V> copyEntry(com.google.common.cache.LocalCache.Segment<K, V> segment, com.google.common.cache.ReferenceEntry<K, V> original, com.google.common.cache.ReferenceEntry<K, V> newNext) {
                com.google.common.cache.ReferenceEntry<K, V> newEntry = super.copyEntry(segment, original, newNext);
                copyWriteEntry(original, newEntry);
                return newEntry;
            }
        },
        STRONG_ACCESS_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.4
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.ReferenceEntry<K, V> newEntry(com.google.common.cache.LocalCache.Segment<K, V> segment, K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.cache.ReferenceEntry<K, V> next) {
                return new com.google.common.cache.LocalCache.StrongAccessWriteEntry(key, hash, next);
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.ReferenceEntry<K, V> copyEntry(com.google.common.cache.LocalCache.Segment<K, V> segment, com.google.common.cache.ReferenceEntry<K, V> original, com.google.common.cache.ReferenceEntry<K, V> newNext) {
                com.google.common.cache.ReferenceEntry<K, V> newEntry = super.copyEntry(segment, original, newNext);
                copyAccessEntry(original, newEntry);
                copyWriteEntry(original, newEntry);
                return newEntry;
            }
        },
        WEAK { // from class: com.google.common.cache.LocalCache.EntryFactory.5
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.ReferenceEntry<K, V> newEntry(com.google.common.cache.LocalCache.Segment<K, V> segment, K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.cache.ReferenceEntry<K, V> next) {
                return new com.google.common.cache.LocalCache.WeakEntry(segment.keyReferenceQueue, key, hash, next);
            }
        },
        WEAK_ACCESS { // from class: com.google.common.cache.LocalCache.EntryFactory.6
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.ReferenceEntry<K, V> newEntry(com.google.common.cache.LocalCache.Segment<K, V> segment, K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.cache.ReferenceEntry<K, V> next) {
                return new com.google.common.cache.LocalCache.WeakAccessEntry(segment.keyReferenceQueue, key, hash, next);
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.ReferenceEntry<K, V> copyEntry(com.google.common.cache.LocalCache.Segment<K, V> segment, com.google.common.cache.ReferenceEntry<K, V> original, com.google.common.cache.ReferenceEntry<K, V> newNext) {
                com.google.common.cache.ReferenceEntry<K, V> newEntry = super.copyEntry(segment, original, newNext);
                copyAccessEntry(original, newEntry);
                return newEntry;
            }
        },
        WEAK_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.7
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.ReferenceEntry<K, V> newEntry(com.google.common.cache.LocalCache.Segment<K, V> segment, K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.cache.ReferenceEntry<K, V> next) {
                return new com.google.common.cache.LocalCache.WeakWriteEntry(segment.keyReferenceQueue, key, hash, next);
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.ReferenceEntry<K, V> copyEntry(com.google.common.cache.LocalCache.Segment<K, V> segment, com.google.common.cache.ReferenceEntry<K, V> original, com.google.common.cache.ReferenceEntry<K, V> newNext) {
                com.google.common.cache.ReferenceEntry<K, V> newEntry = super.copyEntry(segment, original, newNext);
                copyWriteEntry(original, newEntry);
                return newEntry;
            }
        },
        WEAK_ACCESS_WRITE { // from class: com.google.common.cache.LocalCache.EntryFactory.8
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.ReferenceEntry<K, V> newEntry(com.google.common.cache.LocalCache.Segment<K, V> segment, K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.cache.ReferenceEntry<K, V> next) {
                return new com.google.common.cache.LocalCache.WeakAccessWriteEntry(segment.keyReferenceQueue, key, hash, next);
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.ReferenceEntry<K, V> copyEntry(com.google.common.cache.LocalCache.Segment<K, V> segment, com.google.common.cache.ReferenceEntry<K, V> original, com.google.common.cache.ReferenceEntry<K, V> newNext) {
                com.google.common.cache.ReferenceEntry<K, V> newEntry = super.copyEntry(segment, original, newNext);
                copyAccessEntry(original, newEntry);
                copyWriteEntry(original, newEntry);
                return newEntry;
            }
        };

        static final int ACCESS_MASK = 1;
        static final int WEAK_MASK = 4;
        static final int WRITE_MASK = 2;
        static final com.google.common.cache.LocalCache.EntryFactory[] factories = {new com.google.common.cache.LocalCache.EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.1
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.ReferenceEntry<K, V> newEntry(com.google.common.cache.LocalCache.Segment<K, V> segment, K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.cache.ReferenceEntry<K, V> next) {
                return new com.google.common.cache.LocalCache.StrongEntry(key, hash, next);
            }
        }, new com.google.common.cache.LocalCache.EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.2
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.ReferenceEntry<K, V> newEntry(com.google.common.cache.LocalCache.Segment<K, V> segment, K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.cache.ReferenceEntry<K, V> next) {
                return new com.google.common.cache.LocalCache.StrongAccessEntry(key, hash, next);
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.ReferenceEntry<K, V> copyEntry(com.google.common.cache.LocalCache.Segment<K, V> segment, com.google.common.cache.ReferenceEntry<K, V> original, com.google.common.cache.ReferenceEntry<K, V> newNext) {
                com.google.common.cache.ReferenceEntry<K, V> newEntry = super.copyEntry(segment, original, newNext);
                copyAccessEntry(original, newEntry);
                return newEntry;
            }
        }, new com.google.common.cache.LocalCache.EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.3
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.ReferenceEntry<K, V> newEntry(com.google.common.cache.LocalCache.Segment<K, V> segment, K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.cache.ReferenceEntry<K, V> next) {
                return new com.google.common.cache.LocalCache.StrongWriteEntry(key, hash, next);
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.ReferenceEntry<K, V> copyEntry(com.google.common.cache.LocalCache.Segment<K, V> segment, com.google.common.cache.ReferenceEntry<K, V> original, com.google.common.cache.ReferenceEntry<K, V> newNext) {
                com.google.common.cache.ReferenceEntry<K, V> newEntry = super.copyEntry(segment, original, newNext);
                copyWriteEntry(original, newEntry);
                return newEntry;
            }
        }, new com.google.common.cache.LocalCache.EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.4
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.ReferenceEntry<K, V> newEntry(com.google.common.cache.LocalCache.Segment<K, V> segment, K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.cache.ReferenceEntry<K, V> next) {
                return new com.google.common.cache.LocalCache.StrongAccessWriteEntry(key, hash, next);
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.ReferenceEntry<K, V> copyEntry(com.google.common.cache.LocalCache.Segment<K, V> segment, com.google.common.cache.ReferenceEntry<K, V> original, com.google.common.cache.ReferenceEntry<K, V> newNext) {
                com.google.common.cache.ReferenceEntry<K, V> newEntry = super.copyEntry(segment, original, newNext);
                copyAccessEntry(original, newEntry);
                copyWriteEntry(original, newEntry);
                return newEntry;
            }
        }, new com.google.common.cache.LocalCache.EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.5
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.ReferenceEntry<K, V> newEntry(com.google.common.cache.LocalCache.Segment<K, V> segment, K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.cache.ReferenceEntry<K, V> next) {
                return new com.google.common.cache.LocalCache.WeakEntry(segment.keyReferenceQueue, key, hash, next);
            }
        }, new com.google.common.cache.LocalCache.EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.6
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.ReferenceEntry<K, V> newEntry(com.google.common.cache.LocalCache.Segment<K, V> segment, K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.cache.ReferenceEntry<K, V> next) {
                return new com.google.common.cache.LocalCache.WeakAccessEntry(segment.keyReferenceQueue, key, hash, next);
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.ReferenceEntry<K, V> copyEntry(com.google.common.cache.LocalCache.Segment<K, V> segment, com.google.common.cache.ReferenceEntry<K, V> original, com.google.common.cache.ReferenceEntry<K, V> newNext) {
                com.google.common.cache.ReferenceEntry<K, V> newEntry = super.copyEntry(segment, original, newNext);
                copyAccessEntry(original, newEntry);
                return newEntry;
            }
        }, new com.google.common.cache.LocalCache.EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.7
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.ReferenceEntry<K, V> newEntry(com.google.common.cache.LocalCache.Segment<K, V> segment, K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.cache.ReferenceEntry<K, V> next) {
                return new com.google.common.cache.LocalCache.WeakWriteEntry(segment.keyReferenceQueue, key, hash, next);
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.ReferenceEntry<K, V> copyEntry(com.google.common.cache.LocalCache.Segment<K, V> segment, com.google.common.cache.ReferenceEntry<K, V> original, com.google.common.cache.ReferenceEntry<K, V> newNext) {
                com.google.common.cache.ReferenceEntry<K, V> newEntry = super.copyEntry(segment, original, newNext);
                copyWriteEntry(original, newEntry);
                return newEntry;
            }
        }, new com.google.common.cache.LocalCache.EntryFactory() { // from class: com.google.common.cache.LocalCache.EntryFactory.8
            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.ReferenceEntry<K, V> newEntry(com.google.common.cache.LocalCache.Segment<K, V> segment, K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.cache.ReferenceEntry<K, V> next) {
                return new com.google.common.cache.LocalCache.WeakAccessWriteEntry(segment.keyReferenceQueue, key, hash, next);
            }

            @Override // com.google.common.cache.LocalCache.EntryFactory
            <K, V> com.google.common.cache.ReferenceEntry<K, V> copyEntry(com.google.common.cache.LocalCache.Segment<K, V> segment, com.google.common.cache.ReferenceEntry<K, V> original, com.google.common.cache.ReferenceEntry<K, V> newNext) {
                com.google.common.cache.ReferenceEntry<K, V> newEntry = super.copyEntry(segment, original, newNext);
                copyAccessEntry(original, newEntry);
                copyWriteEntry(original, newEntry);
                return newEntry;
            }
        }};

        abstract <K, V> com.google.common.cache.ReferenceEntry<K, V> newEntry(com.google.common.cache.LocalCache.Segment<K, V> segment, K k, int i, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.cache.ReferenceEntry<K, V> referenceEntry);

        private EntryFactory() {
        }

        public static com.google.common.cache.LocalCache.EntryFactory valueOf(java.lang.String name) {
            return (com.google.common.cache.LocalCache.EntryFactory) java.lang.Enum.valueOf(com.google.common.cache.LocalCache.EntryFactory.class, name);
        }

        public static com.google.common.cache.LocalCache.EntryFactory[] values() {
            return (com.google.common.cache.LocalCache.EntryFactory[]) $VALUES.clone();
        }

        static {
        }

        static com.google.common.cache.LocalCache.EntryFactory getFactory(com.google.common.cache.LocalCache.Strength strength, boolean z, boolean z2) {
            return factories[(strength == com.google.common.cache.LocalCache.Strength.WEAK ? 4 : 0) | (z ? 1 : 0) | (z2 ? 2 : 0)];
        }

        <K, V> com.google.common.cache.ReferenceEntry<K, V> copyEntry(com.google.common.cache.LocalCache.Segment<K, V> segment, com.google.common.cache.ReferenceEntry<K, V> original, com.google.common.cache.ReferenceEntry<K, V> newNext) {
            return newEntry(segment, original.getKey(), original.getHash(), newNext);
        }

        <K, V> void copyAccessEntry(com.google.common.cache.ReferenceEntry<K, V> original, com.google.common.cache.ReferenceEntry<K, V> newEntry) {
            newEntry.setAccessTime(original.getAccessTime());
            com.google.common.cache.LocalCache.connectAccessOrder(original.getPreviousInAccessQueue(), newEntry);
            com.google.common.cache.LocalCache.connectAccessOrder(newEntry, original.getNextInAccessQueue());
            com.google.common.cache.LocalCache.nullifyAccessOrder(original);
        }

        <K, V> void copyWriteEntry(com.google.common.cache.ReferenceEntry<K, V> original, com.google.common.cache.ReferenceEntry<K, V> newEntry) {
            newEntry.setWriteTime(original.getWriteTime());
            com.google.common.cache.LocalCache.connectWriteOrder(original.getPreviousInWriteQueue(), newEntry);
            com.google.common.cache.LocalCache.connectWriteOrder(newEntry, original.getNextInWriteQueue());
            com.google.common.cache.LocalCache.nullifyWriteOrder(original);
        }
    }

    static <K, V> com.google.common.cache.LocalCache.ValueReference<K, V> unset() {
        return (com.google.common.cache.LocalCache.ValueReference<K, V>) UNSET;
    }

    private enum NullEntry implements com.google.common.cache.ReferenceEntry<java.lang.Object, java.lang.Object> {
        INSTANCE;

        @Override // com.google.common.cache.ReferenceEntry
        public com.google.common.cache.LocalCache.ValueReference<java.lang.Object, java.lang.Object> getValueReference() {
            return null;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void setValueReference(com.google.common.cache.LocalCache.ValueReference<java.lang.Object, java.lang.Object> valueReference) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        public com.google.common.cache.ReferenceEntry<java.lang.Object, java.lang.Object> getNext() {
            return null;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public int getHash() {
            return 0;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public java.lang.Object getKey() {
            return null;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public long getAccessTime() {
            return 0L;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void setAccessTime(long time) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        public com.google.common.cache.ReferenceEntry<java.lang.Object, java.lang.Object> getNextInAccessQueue() {
            return this;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void setNextInAccessQueue(com.google.common.cache.ReferenceEntry<java.lang.Object, java.lang.Object> next) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        public com.google.common.cache.ReferenceEntry<java.lang.Object, java.lang.Object> getPreviousInAccessQueue() {
            return this;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void setPreviousInAccessQueue(com.google.common.cache.ReferenceEntry<java.lang.Object, java.lang.Object> previous) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        public long getWriteTime() {
            return 0L;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void setWriteTime(long time) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        public com.google.common.cache.ReferenceEntry<java.lang.Object, java.lang.Object> getNextInWriteQueue() {
            return this;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void setNextInWriteQueue(com.google.common.cache.ReferenceEntry<java.lang.Object, java.lang.Object> next) {
        }

        @Override // com.google.common.cache.ReferenceEntry
        public com.google.common.cache.ReferenceEntry<java.lang.Object, java.lang.Object> getPreviousInWriteQueue() {
            return this;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void setPreviousInWriteQueue(com.google.common.cache.ReferenceEntry<java.lang.Object, java.lang.Object> previous) {
        }
    }

    static abstract class AbstractReferenceEntry<K, V> implements com.google.common.cache.ReferenceEntry<K, V> {
        AbstractReferenceEntry() {
        }

        @Override // com.google.common.cache.ReferenceEntry
        public com.google.common.cache.LocalCache.ValueReference<K, V> getValueReference() {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void setValueReference(com.google.common.cache.LocalCache.ValueReference<K, V> valueReference) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public com.google.common.cache.ReferenceEntry<K, V> getNext() {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public int getHash() {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public K getKey() {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public long getAccessTime() {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void setAccessTime(long time) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public com.google.common.cache.ReferenceEntry<K, V> getNextInAccessQueue() {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void setNextInAccessQueue(com.google.common.cache.ReferenceEntry<K, V> next) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public com.google.common.cache.ReferenceEntry<K, V> getPreviousInAccessQueue() {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void setPreviousInAccessQueue(com.google.common.cache.ReferenceEntry<K, V> previous) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public long getWriteTime() {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void setWriteTime(long time) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public com.google.common.cache.ReferenceEntry<K, V> getNextInWriteQueue() {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void setNextInWriteQueue(com.google.common.cache.ReferenceEntry<K, V> next) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public com.google.common.cache.ReferenceEntry<K, V> getPreviousInWriteQueue() {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void setPreviousInWriteQueue(com.google.common.cache.ReferenceEntry<K, V> previous) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    static <K, V> com.google.common.cache.ReferenceEntry<K, V> nullEntry() {
        return com.google.common.cache.LocalCache.NullEntry.INSTANCE;
    }

    static <E> java.util.Queue<E> discardingQueue() {
        return (java.util.Queue<E>) DISCARDING_QUEUE;
    }

    static class StrongEntry<K, V> extends com.google.common.cache.LocalCache.AbstractReferenceEntry<K, V> {
        final int hash;
        final K key;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        final com.google.common.cache.ReferenceEntry<K, V> next;
        volatile com.google.common.cache.LocalCache.ValueReference<K, V> valueReference = com.google.common.cache.LocalCache.unset();

        StrongEntry(K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.cache.ReferenceEntry<K, V> next) {
            this.key = key;
            this.hash = hash;
            this.next = next;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public K getKey() {
            return this.key;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public com.google.common.cache.LocalCache.ValueReference<K, V> getValueReference() {
            return this.valueReference;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void setValueReference(com.google.common.cache.LocalCache.ValueReference<K, V> valueReference) {
            this.valueReference = valueReference;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public int getHash() {
            return this.hash;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public com.google.common.cache.ReferenceEntry<K, V> getNext() {
            return this.next;
        }
    }

    static final class StrongAccessEntry<K, V> extends com.google.common.cache.LocalCache.StrongEntry<K, V> {
        volatile long accessTime;
        com.google.common.cache.ReferenceEntry<K, V> nextAccess;
        com.google.common.cache.ReferenceEntry<K, V> previousAccess;

        StrongAccessEntry(K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.cache.ReferenceEntry<K, V> next) {
            super(key, hash, next);
            this.accessTime = Long.MAX_VALUE;
            this.nextAccess = com.google.common.cache.LocalCache.nullEntry();
            this.previousAccess = com.google.common.cache.LocalCache.nullEntry();
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public long getAccessTime() {
            return this.accessTime;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void setAccessTime(long time) {
            this.accessTime = time;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public com.google.common.cache.ReferenceEntry<K, V> getNextInAccessQueue() {
            return this.nextAccess;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void setNextInAccessQueue(com.google.common.cache.ReferenceEntry<K, V> next) {
            this.nextAccess = next;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public com.google.common.cache.ReferenceEntry<K, V> getPreviousInAccessQueue() {
            return this.previousAccess;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void setPreviousInAccessQueue(com.google.common.cache.ReferenceEntry<K, V> previous) {
            this.previousAccess = previous;
        }
    }

    static final class StrongWriteEntry<K, V> extends com.google.common.cache.LocalCache.StrongEntry<K, V> {
        com.google.common.cache.ReferenceEntry<K, V> nextWrite;
        com.google.common.cache.ReferenceEntry<K, V> previousWrite;
        volatile long writeTime;

        StrongWriteEntry(K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.cache.ReferenceEntry<K, V> next) {
            super(key, hash, next);
            this.writeTime = Long.MAX_VALUE;
            this.nextWrite = com.google.common.cache.LocalCache.nullEntry();
            this.previousWrite = com.google.common.cache.LocalCache.nullEntry();
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public long getWriteTime() {
            return this.writeTime;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void setWriteTime(long time) {
            this.writeTime = time;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public com.google.common.cache.ReferenceEntry<K, V> getNextInWriteQueue() {
            return this.nextWrite;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void setNextInWriteQueue(com.google.common.cache.ReferenceEntry<K, V> next) {
            this.nextWrite = next;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public com.google.common.cache.ReferenceEntry<K, V> getPreviousInWriteQueue() {
            return this.previousWrite;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void setPreviousInWriteQueue(com.google.common.cache.ReferenceEntry<K, V> previous) {
            this.previousWrite = previous;
        }
    }

    static final class StrongAccessWriteEntry<K, V> extends com.google.common.cache.LocalCache.StrongEntry<K, V> {
        volatile long accessTime;
        com.google.common.cache.ReferenceEntry<K, V> nextAccess;
        com.google.common.cache.ReferenceEntry<K, V> nextWrite;
        com.google.common.cache.ReferenceEntry<K, V> previousAccess;
        com.google.common.cache.ReferenceEntry<K, V> previousWrite;
        volatile long writeTime;

        StrongAccessWriteEntry(K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.cache.ReferenceEntry<K, V> next) {
            super(key, hash, next);
            this.accessTime = Long.MAX_VALUE;
            this.nextAccess = com.google.common.cache.LocalCache.nullEntry();
            this.previousAccess = com.google.common.cache.LocalCache.nullEntry();
            this.writeTime = Long.MAX_VALUE;
            this.nextWrite = com.google.common.cache.LocalCache.nullEntry();
            this.previousWrite = com.google.common.cache.LocalCache.nullEntry();
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public long getAccessTime() {
            return this.accessTime;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void setAccessTime(long time) {
            this.accessTime = time;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public com.google.common.cache.ReferenceEntry<K, V> getNextInAccessQueue() {
            return this.nextAccess;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void setNextInAccessQueue(com.google.common.cache.ReferenceEntry<K, V> next) {
            this.nextAccess = next;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public com.google.common.cache.ReferenceEntry<K, V> getPreviousInAccessQueue() {
            return this.previousAccess;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void setPreviousInAccessQueue(com.google.common.cache.ReferenceEntry<K, V> previous) {
            this.previousAccess = previous;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public long getWriteTime() {
            return this.writeTime;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void setWriteTime(long time) {
            this.writeTime = time;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public com.google.common.cache.ReferenceEntry<K, V> getNextInWriteQueue() {
            return this.nextWrite;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void setNextInWriteQueue(com.google.common.cache.ReferenceEntry<K, V> next) {
            this.nextWrite = next;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public com.google.common.cache.ReferenceEntry<K, V> getPreviousInWriteQueue() {
            return this.previousWrite;
        }

        @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
        public void setPreviousInWriteQueue(com.google.common.cache.ReferenceEntry<K, V> previous) {
            this.previousWrite = previous;
        }
    }

    static class WeakEntry<K, V> extends java.lang.ref.WeakReference<K> implements com.google.common.cache.ReferenceEntry<K, V> {
        final int hash;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        final com.google.common.cache.ReferenceEntry<K, V> next;
        volatile com.google.common.cache.LocalCache.ValueReference<K, V> valueReference;

        WeakEntry(java.lang.ref.ReferenceQueue<K> queue, K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.cache.ReferenceEntry<K, V> next) {
            super(key, queue);
            this.valueReference = com.google.common.cache.LocalCache.unset();
            this.hash = hash;
            this.next = next;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public K getKey() {
            return (K) get();
        }

        public long getAccessTime() {
            throw new java.lang.UnsupportedOperationException();
        }

        public void setAccessTime(long time) {
            throw new java.lang.UnsupportedOperationException();
        }

        public com.google.common.cache.ReferenceEntry<K, V> getNextInAccessQueue() {
            throw new java.lang.UnsupportedOperationException();
        }

        public void setNextInAccessQueue(com.google.common.cache.ReferenceEntry<K, V> next) {
            throw new java.lang.UnsupportedOperationException();
        }

        public com.google.common.cache.ReferenceEntry<K, V> getPreviousInAccessQueue() {
            throw new java.lang.UnsupportedOperationException();
        }

        public void setPreviousInAccessQueue(com.google.common.cache.ReferenceEntry<K, V> previous) {
            throw new java.lang.UnsupportedOperationException();
        }

        public long getWriteTime() {
            throw new java.lang.UnsupportedOperationException();
        }

        public void setWriteTime(long time) {
            throw new java.lang.UnsupportedOperationException();
        }

        public com.google.common.cache.ReferenceEntry<K, V> getNextInWriteQueue() {
            throw new java.lang.UnsupportedOperationException();
        }

        public void setNextInWriteQueue(com.google.common.cache.ReferenceEntry<K, V> next) {
            throw new java.lang.UnsupportedOperationException();
        }

        public com.google.common.cache.ReferenceEntry<K, V> getPreviousInWriteQueue() {
            throw new java.lang.UnsupportedOperationException();
        }

        public void setPreviousInWriteQueue(com.google.common.cache.ReferenceEntry<K, V> previous) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.cache.ReferenceEntry
        public com.google.common.cache.LocalCache.ValueReference<K, V> getValueReference() {
            return this.valueReference;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public void setValueReference(com.google.common.cache.LocalCache.ValueReference<K, V> valueReference) {
            this.valueReference = valueReference;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public int getHash() {
            return this.hash;
        }

        @Override // com.google.common.cache.ReferenceEntry
        public com.google.common.cache.ReferenceEntry<K, V> getNext() {
            return this.next;
        }
    }

    static final class WeakAccessEntry<K, V> extends com.google.common.cache.LocalCache.WeakEntry<K, V> {
        volatile long accessTime;
        com.google.common.cache.ReferenceEntry<K, V> nextAccess;
        com.google.common.cache.ReferenceEntry<K, V> previousAccess;

        WeakAccessEntry(java.lang.ref.ReferenceQueue<K> queue, K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.cache.ReferenceEntry<K, V> next) {
            super(queue, key, hash, next);
            this.accessTime = Long.MAX_VALUE;
            this.nextAccess = com.google.common.cache.LocalCache.nullEntry();
            this.previousAccess = com.google.common.cache.LocalCache.nullEntry();
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public long getAccessTime() {
            return this.accessTime;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void setAccessTime(long time) {
            this.accessTime = time;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public com.google.common.cache.ReferenceEntry<K, V> getNextInAccessQueue() {
            return this.nextAccess;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void setNextInAccessQueue(com.google.common.cache.ReferenceEntry<K, V> next) {
            this.nextAccess = next;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public com.google.common.cache.ReferenceEntry<K, V> getPreviousInAccessQueue() {
            return this.previousAccess;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void setPreviousInAccessQueue(com.google.common.cache.ReferenceEntry<K, V> previous) {
            this.previousAccess = previous;
        }
    }

    static final class WeakWriteEntry<K, V> extends com.google.common.cache.LocalCache.WeakEntry<K, V> {
        com.google.common.cache.ReferenceEntry<K, V> nextWrite;
        com.google.common.cache.ReferenceEntry<K, V> previousWrite;
        volatile long writeTime;

        WeakWriteEntry(java.lang.ref.ReferenceQueue<K> queue, K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.cache.ReferenceEntry<K, V> next) {
            super(queue, key, hash, next);
            this.writeTime = Long.MAX_VALUE;
            this.nextWrite = com.google.common.cache.LocalCache.nullEntry();
            this.previousWrite = com.google.common.cache.LocalCache.nullEntry();
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public long getWriteTime() {
            return this.writeTime;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void setWriteTime(long time) {
            this.writeTime = time;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public com.google.common.cache.ReferenceEntry<K, V> getNextInWriteQueue() {
            return this.nextWrite;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void setNextInWriteQueue(com.google.common.cache.ReferenceEntry<K, V> next) {
            this.nextWrite = next;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public com.google.common.cache.ReferenceEntry<K, V> getPreviousInWriteQueue() {
            return this.previousWrite;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void setPreviousInWriteQueue(com.google.common.cache.ReferenceEntry<K, V> previous) {
            this.previousWrite = previous;
        }
    }

    static final class WeakAccessWriteEntry<K, V> extends com.google.common.cache.LocalCache.WeakEntry<K, V> {
        volatile long accessTime;
        com.google.common.cache.ReferenceEntry<K, V> nextAccess;
        com.google.common.cache.ReferenceEntry<K, V> nextWrite;
        com.google.common.cache.ReferenceEntry<K, V> previousAccess;
        com.google.common.cache.ReferenceEntry<K, V> previousWrite;
        volatile long writeTime;

        WeakAccessWriteEntry(java.lang.ref.ReferenceQueue<K> queue, K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.cache.ReferenceEntry<K, V> next) {
            super(queue, key, hash, next);
            this.accessTime = Long.MAX_VALUE;
            this.nextAccess = com.google.common.cache.LocalCache.nullEntry();
            this.previousAccess = com.google.common.cache.LocalCache.nullEntry();
            this.writeTime = Long.MAX_VALUE;
            this.nextWrite = com.google.common.cache.LocalCache.nullEntry();
            this.previousWrite = com.google.common.cache.LocalCache.nullEntry();
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public long getAccessTime() {
            return this.accessTime;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void setAccessTime(long time) {
            this.accessTime = time;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public com.google.common.cache.ReferenceEntry<K, V> getNextInAccessQueue() {
            return this.nextAccess;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void setNextInAccessQueue(com.google.common.cache.ReferenceEntry<K, V> next) {
            this.nextAccess = next;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public com.google.common.cache.ReferenceEntry<K, V> getPreviousInAccessQueue() {
            return this.previousAccess;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void setPreviousInAccessQueue(com.google.common.cache.ReferenceEntry<K, V> previous) {
            this.previousAccess = previous;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public long getWriteTime() {
            return this.writeTime;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void setWriteTime(long time) {
            this.writeTime = time;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public com.google.common.cache.ReferenceEntry<K, V> getNextInWriteQueue() {
            return this.nextWrite;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void setNextInWriteQueue(com.google.common.cache.ReferenceEntry<K, V> next) {
            this.nextWrite = next;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public com.google.common.cache.ReferenceEntry<K, V> getPreviousInWriteQueue() {
            return this.previousWrite;
        }

        @Override // com.google.common.cache.LocalCache.WeakEntry, com.google.common.cache.ReferenceEntry
        public void setPreviousInWriteQueue(com.google.common.cache.ReferenceEntry<K, V> previous) {
            this.previousWrite = previous;
        }
    }

    static class WeakValueReference<K, V> extends java.lang.ref.WeakReference<V> implements com.google.common.cache.LocalCache.ValueReference<K, V> {
        final com.google.common.cache.ReferenceEntry<K, V> entry;

        WeakValueReference(java.lang.ref.ReferenceQueue<V> queue, V referent, com.google.common.cache.ReferenceEntry<K, V> entry) {
            super(referent, queue);
            this.entry = entry;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public int getWeight() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public com.google.common.cache.ReferenceEntry<K, V> getEntry() {
            return this.entry;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public void notifyNewValue(V newValue) {
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public com.google.common.cache.LocalCache.ValueReference<K, V> copyFor(java.lang.ref.ReferenceQueue<V> queue, V value, com.google.common.cache.ReferenceEntry<K, V> entry) {
            return new com.google.common.cache.LocalCache.WeakValueReference(queue, value, entry);
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isLoading() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isActive() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public V waitForValue() {
            return get();
        }
    }

    static class SoftValueReference<K, V> extends java.lang.ref.SoftReference<V> implements com.google.common.cache.LocalCache.ValueReference<K, V> {
        final com.google.common.cache.ReferenceEntry<K, V> entry;

        SoftValueReference(java.lang.ref.ReferenceQueue<V> queue, V referent, com.google.common.cache.ReferenceEntry<K, V> entry) {
            super(referent, queue);
            this.entry = entry;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public int getWeight() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public com.google.common.cache.ReferenceEntry<K, V> getEntry() {
            return this.entry;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public void notifyNewValue(V newValue) {
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public com.google.common.cache.LocalCache.ValueReference<K, V> copyFor(java.lang.ref.ReferenceQueue<V> queue, V value, com.google.common.cache.ReferenceEntry<K, V> entry) {
            return new com.google.common.cache.LocalCache.SoftValueReference(queue, value, entry);
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isLoading() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isActive() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public V waitForValue() {
            return get();
        }
    }

    static class StrongValueReference<K, V> implements com.google.common.cache.LocalCache.ValueReference<K, V> {
        final V referent;

        StrongValueReference(V referent) {
            this.referent = referent;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public V get() {
            return this.referent;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public int getWeight() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public com.google.common.cache.ReferenceEntry<K, V> getEntry() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public com.google.common.cache.LocalCache.ValueReference<K, V> copyFor(java.lang.ref.ReferenceQueue<V> queue, V value, com.google.common.cache.ReferenceEntry<K, V> entry) {
            return this;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isLoading() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isActive() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public V waitForValue() {
            return get();
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public void notifyNewValue(V newValue) {
        }
    }

    static final class WeightedWeakValueReference<K, V> extends com.google.common.cache.LocalCache.WeakValueReference<K, V> {
        final int weight;

        WeightedWeakValueReference(java.lang.ref.ReferenceQueue<V> queue, V referent, com.google.common.cache.ReferenceEntry<K, V> entry, int weight) {
            super(queue, referent, entry);
            this.weight = weight;
        }

        @Override // com.google.common.cache.LocalCache.WeakValueReference, com.google.common.cache.LocalCache.ValueReference
        public int getWeight() {
            return this.weight;
        }

        @Override // com.google.common.cache.LocalCache.WeakValueReference, com.google.common.cache.LocalCache.ValueReference
        public com.google.common.cache.LocalCache.ValueReference<K, V> copyFor(java.lang.ref.ReferenceQueue<V> queue, V value, com.google.common.cache.ReferenceEntry<K, V> entry) {
            return new com.google.common.cache.LocalCache.WeightedWeakValueReference(queue, value, entry, this.weight);
        }
    }

    static final class WeightedSoftValueReference<K, V> extends com.google.common.cache.LocalCache.SoftValueReference<K, V> {
        final int weight;

        WeightedSoftValueReference(java.lang.ref.ReferenceQueue<V> queue, V referent, com.google.common.cache.ReferenceEntry<K, V> entry, int weight) {
            super(queue, referent, entry);
            this.weight = weight;
        }

        @Override // com.google.common.cache.LocalCache.SoftValueReference, com.google.common.cache.LocalCache.ValueReference
        public int getWeight() {
            return this.weight;
        }

        @Override // com.google.common.cache.LocalCache.SoftValueReference, com.google.common.cache.LocalCache.ValueReference
        public com.google.common.cache.LocalCache.ValueReference<K, V> copyFor(java.lang.ref.ReferenceQueue<V> queue, V value, com.google.common.cache.ReferenceEntry<K, V> entry) {
            return new com.google.common.cache.LocalCache.WeightedSoftValueReference(queue, value, entry, this.weight);
        }
    }

    static final class WeightedStrongValueReference<K, V> extends com.google.common.cache.LocalCache.StrongValueReference<K, V> {
        final int weight;

        WeightedStrongValueReference(V referent, int weight) {
            super(referent);
            this.weight = weight;
        }

        @Override // com.google.common.cache.LocalCache.StrongValueReference, com.google.common.cache.LocalCache.ValueReference
        public int getWeight() {
            return this.weight;
        }
    }

    static int rehash(int h) {
        int h2 = h + ((h << 15) ^ (-12931));
        int h3 = h2 ^ (h2 >>> 10);
        int h4 = h3 + (h3 << 3);
        int h5 = h4 ^ (h4 >>> 6);
        int h6 = h5 + (h5 << 2) + (h5 << 14);
        return (h6 >>> 16) ^ h6;
    }

    com.google.common.cache.ReferenceEntry<K, V> newEntry(K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.cache.ReferenceEntry<K, V> next) {
        com.google.common.cache.LocalCache.Segment<K, V> segment = segmentFor(hash);
        segment.lock();
        try {
            return segment.newEntry(key, hash, next);
        } finally {
            segment.unlock();
        }
    }

    com.google.common.cache.ReferenceEntry<K, V> copyEntry(com.google.common.cache.ReferenceEntry<K, V> original, com.google.common.cache.ReferenceEntry<K, V> newNext) {
        int hash = original.getHash();
        return segmentFor(hash).copyEntry(original, newNext);
    }

    /* JADX WARN: Multi-variable type inference failed */
    com.google.common.cache.LocalCache.ValueReference<K, V> newValueReference(com.google.common.cache.ReferenceEntry<K, V> entry, V value, int weight) {
        int hash = entry.getHash();
        return this.valueStrength.referenceValue(segmentFor(hash), entry, com.google.common.base.Preconditions.checkNotNull(value), weight);
    }

    int hash(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
        int h = this.keyEquivalence.hash(key);
        return rehash(h);
    }

    void reclaimValue(com.google.common.cache.LocalCache.ValueReference<K, V> valueReference) {
        com.google.common.cache.ReferenceEntry<K, V> entry = valueReference.getEntry();
        int hash = entry.getHash();
        segmentFor(hash).reclaimValue(entry.getKey(), hash, valueReference);
    }

    void reclaimKey(com.google.common.cache.ReferenceEntry<K, V> entry) {
        int hash = entry.getHash();
        segmentFor(hash).reclaimKey(entry, hash);
    }

    boolean isLive(com.google.common.cache.ReferenceEntry<K, V> entry, long now) {
        return segmentFor(entry.getHash()).getLiveValue(entry, now) != null;
    }

    com.google.common.cache.LocalCache.Segment<K, V> segmentFor(int hash) {
        return this.segments[(hash >>> this.segmentShift) & this.segmentMask];
    }

    com.google.common.cache.LocalCache.Segment<K, V> createSegment(int initialCapacity, long maxSegmentWeight, com.google.common.cache.AbstractCache.StatsCounter statsCounter) {
        return new com.google.common.cache.LocalCache.Segment<>(this, initialCapacity, maxSegmentWeight, statsCounter);
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    V getLiveValue(com.google.common.cache.ReferenceEntry<K, V> entry, long now) {
        V value;
        if (entry.getKey() == null || (value = entry.getValueReference().get()) == null || isExpired(entry, now)) {
            return null;
        }
        return value;
    }

    boolean isExpired(com.google.common.cache.ReferenceEntry<K, V> entry, long now) {
        com.google.common.base.Preconditions.checkNotNull(entry);
        if (!expiresAfterAccess() || now - entry.getAccessTime() < this.expireAfterAccessNanos) {
            return expiresAfterWrite() && now - entry.getWriteTime() >= this.expireAfterWriteNanos;
        }
        return true;
    }

    static <K, V> void connectAccessOrder(com.google.common.cache.ReferenceEntry<K, V> previous, com.google.common.cache.ReferenceEntry<K, V> next) {
        previous.setNextInAccessQueue(next);
        next.setPreviousInAccessQueue(previous);
    }

    static <K, V> void nullifyAccessOrder(com.google.common.cache.ReferenceEntry<K, V> nulled) {
        com.google.common.cache.ReferenceEntry<K, V> nullEntry = nullEntry();
        nulled.setNextInAccessQueue(nullEntry);
        nulled.setPreviousInAccessQueue(nullEntry);
    }

    static <K, V> void connectWriteOrder(com.google.common.cache.ReferenceEntry<K, V> previous, com.google.common.cache.ReferenceEntry<K, V> next) {
        previous.setNextInWriteQueue(next);
        next.setPreviousInWriteQueue(previous);
    }

    static <K, V> void nullifyWriteOrder(com.google.common.cache.ReferenceEntry<K, V> nulled) {
        com.google.common.cache.ReferenceEntry<K, V> nullEntry = nullEntry();
        nulled.setNextInWriteQueue(nullEntry);
        nulled.setPreviousInWriteQueue(nullEntry);
    }

    void processPendingNotifications() {
        while (true) {
            com.google.common.cache.RemovalNotification<K, V> notification = this.removalNotificationQueue.poll();
            if (notification != null) {
                try {
                    this.removalListener.onRemoval(notification);
                } catch (java.lang.Throwable e) {
                    logger.log(java.util.logging.Level.WARNING, "Exception thrown by removal listener", e);
                }
            } else {
                return;
            }
        }
    }

    final com.google.common.cache.LocalCache.Segment<K, V>[] newSegmentArray(int ssize) {
        return new com.google.common.cache.LocalCache.Segment[ssize];
    }

    static class Segment<K, V> extends java.util.concurrent.locks.ReentrantLock {
        final java.util.Queue<com.google.common.cache.ReferenceEntry<K, V>> accessQueue;
        volatile int count;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        final java.lang.ref.ReferenceQueue<K> keyReferenceQueue;
        final com.google.common.cache.LocalCache<K, V> map;
        final long maxSegmentWeight;
        int modCount;
        final java.util.concurrent.atomic.AtomicInteger readCount = new java.util.concurrent.atomic.AtomicInteger();
        final java.util.Queue<com.google.common.cache.ReferenceEntry<K, V>> recencyQueue;
        final com.google.common.cache.AbstractCache.StatsCounter statsCounter;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        volatile java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ReferenceEntry<K, V>> table;
        int threshold;
        long totalWeight;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        final java.lang.ref.ReferenceQueue<V> valueReferenceQueue;
        final java.util.Queue<com.google.common.cache.ReferenceEntry<K, V>> writeQueue;

        Segment(com.google.common.cache.LocalCache<K, V> map, int initialCapacity, long maxSegmentWeight, com.google.common.cache.AbstractCache.StatsCounter statsCounter) {
            java.util.Queue<com.google.common.cache.ReferenceEntry<K, V>> queueDiscardingQueue;
            java.util.Queue<com.google.common.cache.ReferenceEntry<K, V>> queueDiscardingQueue2;
            java.util.Queue<com.google.common.cache.ReferenceEntry<K, V>> queueDiscardingQueue3;
            this.map = map;
            this.maxSegmentWeight = maxSegmentWeight;
            this.statsCounter = (com.google.common.cache.AbstractCache.StatsCounter) com.google.common.base.Preconditions.checkNotNull(statsCounter);
            initTable(newEntryArray(initialCapacity));
            this.keyReferenceQueue = map.usesKeyReferences() ? new java.lang.ref.ReferenceQueue<>() : null;
            this.valueReferenceQueue = map.usesValueReferences() ? new java.lang.ref.ReferenceQueue<>() : null;
            if (map.usesAccessQueue()) {
                queueDiscardingQueue = new java.util.concurrent.ConcurrentLinkedQueue<>();
            } else {
                queueDiscardingQueue = com.google.common.cache.LocalCache.discardingQueue();
            }
            this.recencyQueue = queueDiscardingQueue;
            if (map.usesWriteQueue()) {
                queueDiscardingQueue2 = new com.google.common.cache.LocalCache.WriteQueue<>();
            } else {
                queueDiscardingQueue2 = com.google.common.cache.LocalCache.discardingQueue();
            }
            this.writeQueue = queueDiscardingQueue2;
            if (map.usesAccessQueue()) {
                queueDiscardingQueue3 = new com.google.common.cache.LocalCache.AccessQueue<>();
            } else {
                queueDiscardingQueue3 = com.google.common.cache.LocalCache.discardingQueue();
            }
            this.accessQueue = queueDiscardingQueue3;
        }

        java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ReferenceEntry<K, V>> newEntryArray(int size) {
            return new java.util.concurrent.atomic.AtomicReferenceArray<>(size);
        }

        void initTable(java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ReferenceEntry<K, V>> newTable) {
            this.threshold = (newTable.length() * 3) / 4;
            if (!this.map.customWeigher()) {
                int i = this.threshold;
                if (i == this.maxSegmentWeight) {
                    this.threshold = i + 1;
                }
            }
            this.table = newTable;
        }

        /* JADX WARN: Multi-variable type inference failed */
        com.google.common.cache.ReferenceEntry<K, V> newEntry(K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.cache.ReferenceEntry<K, V> next) {
            return this.map.entryFactory.newEntry(this, com.google.common.base.Preconditions.checkNotNull(key), hash, next);
        }

        com.google.common.cache.ReferenceEntry<K, V> copyEntry(com.google.common.cache.ReferenceEntry<K, V> original, com.google.common.cache.ReferenceEntry<K, V> newNext) {
            if (original.getKey() == null) {
                return null;
            }
            com.google.common.cache.LocalCache.ValueReference<K, V> valueReference = original.getValueReference();
            V value = valueReference.get();
            if (value == null && valueReference.isActive()) {
                return null;
            }
            com.google.common.cache.ReferenceEntry<K, V> newEntry = this.map.entryFactory.copyEntry(this, original, newNext);
            newEntry.setValueReference(valueReference.copyFor(this.valueReferenceQueue, value, newEntry));
            return newEntry;
        }

        void setValue(com.google.common.cache.ReferenceEntry<K, V> entry, K key, V value, long now) {
            com.google.common.cache.LocalCache.ValueReference<K, V> previous = entry.getValueReference();
            int weight = this.map.weigher.weigh(key, value);
            com.google.common.base.Preconditions.checkState(weight >= 0, "Weights must be non-negative");
            com.google.common.cache.LocalCache.ValueReference<K, V> valueReference = this.map.valueStrength.referenceValue(this, entry, value, weight);
            entry.setValueReference(valueReference);
            recordWrite(entry, weight, now);
            previous.notifyNewValue(value);
        }

        V get(K key, int hash, com.google.common.cache.CacheLoader<? super K, V> loader) throws java.util.concurrent.ExecutionException {
            com.google.common.cache.ReferenceEntry<K, V> e;
            com.google.common.base.Preconditions.checkNotNull(key);
            com.google.common.base.Preconditions.checkNotNull(loader);
            try {
                try {
                    if (this.count != 0 && (e = getEntry(key, hash)) != null) {
                        long now = this.map.ticker.read();
                        V value = getLiveValue(e, now);
                        if (value != null) {
                            recordRead(e, now);
                            this.statsCounter.recordHits(1);
                            return scheduleRefresh(e, key, hash, value, now, loader);
                        }
                        com.google.common.cache.LocalCache.ValueReference<K, V> valueReference = e.getValueReference();
                        if (valueReference.isLoading()) {
                            return waitForLoadingValue(e, key, valueReference);
                        }
                    }
                    return lockedGetOrLoad(key, hash, loader);
                } catch (java.util.concurrent.ExecutionException ee) {
                    java.lang.Throwable cause = ee.getCause();
                    if (cause instanceof java.lang.Error) {
                        throw new com.google.common.util.concurrent.ExecutionError((java.lang.Error) cause);
                    }
                    if (cause instanceof java.lang.RuntimeException) {
                        throw new com.google.common.util.concurrent.UncheckedExecutionException(cause);
                    }
                    throw ee;
                }
            } finally {
                postReadCleanup();
            }
        }

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        V get(java.lang.Object key, int hash) {
            try {
                if (this.count != 0) {
                    long now = this.map.ticker.read();
                    com.google.common.cache.ReferenceEntry<K, V> e = getLiveEntry(key, hash, now);
                    if (e == null) {
                        return null;
                    }
                    V value = e.getValueReference().get();
                    if (value != null) {
                        recordRead(e, now);
                        return scheduleRefresh(e, e.getKey(), hash, value, now, this.map.defaultLoader);
                    }
                    tryDrainReferenceQueues();
                }
                return null;
            } finally {
                postReadCleanup();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0047, code lost:
        
            r2 = r4.getValueReference();
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0051, code lost:
        
            if (r2.isLoading() == false) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0053, code lost:
        
            r18 = false;
            r14 = r4;
            r11 = r6;
            r21 = r10;
            r1 = r2;
            r10 = r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x005f, code lost:
        
            r1 = r2.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0065, code lost:
        
            if (r1 != null) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x006e, code lost:
        
            r14 = r4;
            r21 = r10;
            r10 = r5;
            r18 = r11;
            r11 = r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0082, code lost:
        
            enqueueNotification(r2, r24, r1, r2.getWeight(), com.google.common.cache.RemovalCause.COLLECTED);
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0086, code lost:
        
            r14 = r4;
            r21 = r10;
            r18 = r11;
            r10 = r5;
            r11 = r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0095, code lost:
        
            if (r22.map.isExpired(r14, r2) == false) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0098, code lost:
        
            enqueueNotification(r2, r24, r1, r2.getWeight(), com.google.common.cache.RemovalCause.EXPIRED);
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x00a9, code lost:
        
            r22.writeQueue.remove(r14);
            r22.accessQueue.remove(r14);
            r22.count = r0;
            r1 = r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x00b9, code lost:
        
            recordLockedRead(r14, r2);
            r22.statsCounter.recordHits(1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x00c3, code lost:
        
            unlock();
            postWriteCleanup();
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x00c9, code lost:
        
            return r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x00ca, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00d5, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0111, code lost:
        
            if (r18 == false) goto L48;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0113, code lost:
        
            r2 = new com.google.common.cache.LocalCache.LoadingValueReference<>();
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0118, code lost:
        
            if (r14 != null) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x011a, code lost:
        
            r4 = newEntry(r23, r24, r10);
            r4.setValueReference(r2);
            r2.set(r11, r4);
            r10 = r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0127, code lost:
        
            r14.setValueReference(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x012a, code lost:
        
            r10 = r2;
            r4 = r14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x012d, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x013c, code lost:
        
            r4 = r14;
            r10 = r21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x013f, code lost:
        
            unlock();
            postWriteCleanup();
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x0146, code lost:
        
            if (r18 == false) goto L66;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x0148, code lost:
        
            monitor-enter(r4);
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x014b, code lost:
        
            r0 = loadSync(r23, r24, r10, r25);
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x014f, code lost:
        
            monitor-exit(r4);
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x0150, code lost:
        
            r22.statsCounter.recordMisses(1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x0156, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x0157, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x0159, code lost:
        
            throw r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x015a, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x015c, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x015f, code lost:
        
            r22.statsCounter.recordMisses(1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x0165, code lost:
        
            throw r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x016c, code lost:
        
            return waitForLoadingValue(r4, r23, r1);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        V lockedGetOrLoad(K r23, int r24, com.google.common.cache.CacheLoader<? super K, V> r25) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 379
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.lockedGetOrLoad(java.lang.Object, int, com.google.common.cache.CacheLoader):java.lang.Object");
        }

        V waitForLoadingValue(com.google.common.cache.ReferenceEntry<K, V> e, K key, com.google.common.cache.LocalCache.ValueReference<K, V> valueReference) throws java.util.concurrent.ExecutionException {
            if (!valueReference.isLoading()) {
                throw new java.lang.AssertionError();
            }
            com.google.common.base.Preconditions.checkState(!java.lang.Thread.holdsLock(e), "Recursive load of: %s", key);
            try {
                V value = valueReference.waitForValue();
                if (value == null) {
                    java.lang.String strValueOf = java.lang.String.valueOf(key);
                    throw new com.google.common.cache.CacheLoader.InvalidCacheLoadException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 35).append("CacheLoader returned null for key ").append(strValueOf).append(".").toString());
                }
                long now = this.map.ticker.read();
                recordRead(e, now);
                return value;
            } finally {
                this.statsCounter.recordMisses(1);
            }
        }

        V loadSync(K key, int hash, com.google.common.cache.LocalCache.LoadingValueReference<K, V> loadingValueReference, com.google.common.cache.CacheLoader<? super K, V> loader) throws java.util.concurrent.ExecutionException {
            com.google.common.util.concurrent.ListenableFuture<V> loadingFuture = loadingValueReference.loadFuture(key, loader);
            return getAndRecordStats(key, hash, loadingValueReference, loadingFuture);
        }

        com.google.common.util.concurrent.ListenableFuture<V> loadAsync(final K key, final int hash, final com.google.common.cache.LocalCache.LoadingValueReference<K, V> loadingValueReference, com.google.common.cache.CacheLoader<? super K, V> loader) {
            final com.google.common.util.concurrent.ListenableFuture<V> loadingFuture = loadingValueReference.loadFuture(key, loader);
            loadingFuture.addListener(new java.lang.Runnable() { // from class: com.google.common.cache.LocalCache.Segment.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.google.common.cache.LocalCache.Segment.this.getAndRecordStats(key, hash, loadingValueReference, loadingFuture);
                    } catch (java.lang.Throwable t) {
                        com.google.common.cache.LocalCache.logger.log(java.util.logging.Level.WARNING, "Exception thrown during refresh", t);
                        loadingValueReference.setException(t);
                    }
                }
            }, com.google.common.util.concurrent.MoreExecutors.directExecutor());
            return loadingFuture;
        }

        V getAndRecordStats(K k, int i, com.google.common.cache.LocalCache.LoadingValueReference<K, V> loadingValueReference, com.google.common.util.concurrent.ListenableFuture<V> listenableFuture) throws java.util.concurrent.ExecutionException {
            V v = null;
            try {
                V v2 = (V) com.google.common.util.concurrent.Uninterruptibles.getUninterruptibly(listenableFuture);
                if (v2 == null) {
                    java.lang.String strValueOf = java.lang.String.valueOf(k);
                    throw new com.google.common.cache.CacheLoader.InvalidCacheLoadException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 35).append("CacheLoader returned null for key ").append(strValueOf).append(".").toString());
                }
                this.statsCounter.recordLoadSuccess(loadingValueReference.elapsedNanos());
                storeLoadedValue(k, i, loadingValueReference, v2);
                return v2;
            } finally {
                if (v == null) {
                    this.statsCounter.recordLoadException(loadingValueReference.elapsedNanos());
                    removeLoadingValue(k, i, loadingValueReference);
                }
            }
        }

        V scheduleRefresh(com.google.common.cache.ReferenceEntry<K, V> entry, K key, int hash, V oldValue, long now, com.google.common.cache.CacheLoader<? super K, V> loader) {
            V newValue;
            if (this.map.refreshes() && now - entry.getWriteTime() > this.map.refreshNanos && !entry.getValueReference().isLoading() && (newValue = refresh(key, hash, loader, true)) != null) {
                return newValue;
            }
            return oldValue;
        }

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        V refresh(K k, int i, com.google.common.cache.CacheLoader<? super K, V> cacheLoader, boolean z) {
            com.google.common.cache.LocalCache.LoadingValueReference<K, V> loadingValueReferenceInsertLoadingValueReference = insertLoadingValueReference(k, i, z);
            if (loadingValueReferenceInsertLoadingValueReference == null) {
                return null;
            }
            com.google.common.util.concurrent.ListenableFuture<V> listenableFutureLoadAsync = loadAsync(k, i, loadingValueReferenceInsertLoadingValueReference, cacheLoader);
            if (listenableFutureLoadAsync.isDone()) {
                try {
                    return (V) com.google.common.util.concurrent.Uninterruptibles.getUninterruptibly(listenableFutureLoadAsync);
                } catch (java.lang.Throwable th) {
                }
            }
            return null;
        }

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        com.google.common.cache.LocalCache.LoadingValueReference<K, V> insertLoadingValueReference(K key, int hash, boolean checkTime) {
            lock();
            try {
                long now = this.map.ticker.read();
                preWriteCleanup(now);
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ReferenceEntry<K, V>> table = this.table;
                int index = (table.length() - 1) & hash;
                com.google.common.cache.ReferenceEntry<K, V> first = table.get(index);
                for (com.google.common.cache.ReferenceEntry<K, V> e = first; e != null; e = e.getNext()) {
                    K entryKey = e.getKey();
                    if (e.getHash() == hash && entryKey != null && this.map.keyEquivalence.equivalent(key, entryKey)) {
                        com.google.common.cache.LocalCache.ValueReference<K, V> valueReference = e.getValueReference();
                        if (!valueReference.isLoading() && (!checkTime || now - e.getWriteTime() >= this.map.refreshNanos)) {
                            this.modCount++;
                            com.google.common.cache.LocalCache.LoadingValueReference<K, V> loadingValueReference = new com.google.common.cache.LocalCache.LoadingValueReference<>(valueReference);
                            e.setValueReference(loadingValueReference);
                            return loadingValueReference;
                        }
                        return null;
                    }
                }
                this.modCount++;
                com.google.common.cache.LocalCache.LoadingValueReference<K, V> loadingValueReference2 = new com.google.common.cache.LocalCache.LoadingValueReference<>();
                com.google.common.cache.ReferenceEntry<K, V> e2 = newEntry(key, hash, first);
                e2.setValueReference(loadingValueReference2);
                table.set(index, e2);
                return loadingValueReference2;
            } finally {
                unlock();
                postWriteCleanup();
            }
        }

        void tryDrainReferenceQueues() {
            if (tryLock()) {
                try {
                    drainReferenceQueues();
                } finally {
                    unlock();
                }
            }
        }

        void drainReferenceQueues() {
            if (this.map.usesKeyReferences()) {
                drainKeyReferenceQueue();
            }
            if (this.map.usesValueReferences()) {
                drainValueReferenceQueue();
            }
        }

        void drainKeyReferenceQueue() {
            int i = 0;
            do {
                java.lang.ref.Reference<? extends K> referencePoll = this.keyReferenceQueue.poll();
                if (referencePoll != null) {
                    this.map.reclaimKey((com.google.common.cache.ReferenceEntry) referencePoll);
                    i++;
                } else {
                    return;
                }
            } while (i != 16);
        }

        void drainValueReferenceQueue() {
            int i = 0;
            do {
                java.lang.ref.Reference<? extends V> referencePoll = this.valueReferenceQueue.poll();
                if (referencePoll != null) {
                    this.map.reclaimValue((com.google.common.cache.LocalCache.ValueReference) referencePoll);
                    i++;
                } else {
                    return;
                }
            } while (i != 16);
        }

        void clearReferenceQueues() {
            if (this.map.usesKeyReferences()) {
                clearKeyReferenceQueue();
            }
            if (this.map.usesValueReferences()) {
                clearValueReferenceQueue();
            }
        }

        void clearKeyReferenceQueue() {
            while (this.keyReferenceQueue.poll() != null) {
            }
        }

        void clearValueReferenceQueue() {
            while (this.valueReferenceQueue.poll() != null) {
            }
        }

        void recordRead(com.google.common.cache.ReferenceEntry<K, V> entry, long now) {
            if (this.map.recordsAccess()) {
                entry.setAccessTime(now);
            }
            this.recencyQueue.add(entry);
        }

        void recordLockedRead(com.google.common.cache.ReferenceEntry<K, V> entry, long now) {
            if (this.map.recordsAccess()) {
                entry.setAccessTime(now);
            }
            this.accessQueue.add(entry);
        }

        void recordWrite(com.google.common.cache.ReferenceEntry<K, V> entry, int weight, long now) {
            drainRecencyQueue();
            this.totalWeight += weight;
            if (this.map.recordsAccess()) {
                entry.setAccessTime(now);
            }
            if (this.map.recordsWrite()) {
                entry.setWriteTime(now);
            }
            this.accessQueue.add(entry);
            this.writeQueue.add(entry);
        }

        void drainRecencyQueue() {
            while (true) {
                com.google.common.cache.ReferenceEntry<K, V> e = this.recencyQueue.poll();
                if (e != null) {
                    if (this.accessQueue.contains(e)) {
                        this.accessQueue.add(e);
                    }
                } else {
                    return;
                }
            }
        }

        void tryExpireEntries(long now) {
            if (tryLock()) {
                try {
                    expireEntries(now);
                } finally {
                    unlock();
                }
            }
        }

        void expireEntries(long now) {
            com.google.common.cache.ReferenceEntry<K, V> e;
            com.google.common.cache.ReferenceEntry<K, V> e2;
            drainRecencyQueue();
            do {
                e = this.writeQueue.peek();
                if (e == null || !this.map.isExpired(e, now)) {
                    do {
                        e2 = this.accessQueue.peek();
                        if (e2 == null || !this.map.isExpired(e2, now)) {
                            return;
                        }
                    } while (removeEntry(e2, e2.getHash(), com.google.common.cache.RemovalCause.EXPIRED));
                    throw new java.lang.AssertionError();
                }
            } while (removeEntry(e, e.getHash(), com.google.common.cache.RemovalCause.EXPIRED));
            throw new java.lang.AssertionError();
        }

        void enqueueNotification(@org.checkerframework.checker.nullness.compatqual.NullableDecl K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl V value, int weight, com.google.common.cache.RemovalCause cause) {
            this.totalWeight -= weight;
            if (cause.wasEvicted()) {
                this.statsCounter.recordEviction();
            }
            if (this.map.removalNotificationQueue != com.google.common.cache.LocalCache.DISCARDING_QUEUE) {
                com.google.common.cache.RemovalNotification<K, V> notification = com.google.common.cache.RemovalNotification.create(key, value, cause);
                this.map.removalNotificationQueue.offer(notification);
            }
        }

        void evictEntries(com.google.common.cache.ReferenceEntry<K, V> newest) {
            if (!this.map.evictsBySize()) {
                return;
            }
            drainRecencyQueue();
            if (newest.getValueReference().getWeight() > this.maxSegmentWeight && !removeEntry(newest, newest.getHash(), com.google.common.cache.RemovalCause.SIZE)) {
                throw new java.lang.AssertionError();
            }
            while (this.totalWeight > this.maxSegmentWeight) {
                com.google.common.cache.ReferenceEntry<K, V> e = getNextEvictable();
                if (!removeEntry(e, e.getHash(), com.google.common.cache.RemovalCause.SIZE)) {
                    throw new java.lang.AssertionError();
                }
            }
        }

        com.google.common.cache.ReferenceEntry<K, V> getNextEvictable() {
            for (com.google.common.cache.ReferenceEntry<K, V> e : this.accessQueue) {
                int weight = e.getValueReference().getWeight();
                if (weight > 0) {
                    return e;
                }
            }
            throw new java.lang.AssertionError();
        }

        com.google.common.cache.ReferenceEntry<K, V> getFirst(int hash) {
            java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ReferenceEntry<K, V>> table = this.table;
            return table.get((table.length() - 1) & hash);
        }

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        com.google.common.cache.ReferenceEntry<K, V> getEntry(java.lang.Object key, int hash) {
            for (com.google.common.cache.ReferenceEntry<K, V> e = getFirst(hash); e != null; e = e.getNext()) {
                if (e.getHash() == hash) {
                    K entryKey = e.getKey();
                    if (entryKey == null) {
                        tryDrainReferenceQueues();
                    } else if (this.map.keyEquivalence.equivalent(key, entryKey)) {
                        return e;
                    }
                }
            }
            return null;
        }

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        com.google.common.cache.ReferenceEntry<K, V> getLiveEntry(java.lang.Object key, int hash, long now) {
            com.google.common.cache.ReferenceEntry<K, V> e = getEntry(key, hash);
            if (e == null) {
                return null;
            }
            if (this.map.isExpired(e, now)) {
                tryExpireEntries(now);
                return null;
            }
            return e;
        }

        V getLiveValue(com.google.common.cache.ReferenceEntry<K, V> entry, long now) {
            if (entry.getKey() == null) {
                tryDrainReferenceQueues();
                return null;
            }
            V value = entry.getValueReference().get();
            if (value == null) {
                tryDrainReferenceQueues();
                return null;
            }
            if (this.map.isExpired(entry, now)) {
                tryExpireEntries(now);
                return null;
            }
            return value;
        }

        boolean containsKey(java.lang.Object key, int hash) {
            try {
                if (this.count == 0) {
                    return false;
                }
                long now = this.map.ticker.read();
                com.google.common.cache.ReferenceEntry<K, V> e = getLiveEntry(key, hash, now);
                if (e == null) {
                    return false;
                }
                return e.getValueReference().get() != null;
            } finally {
                postReadCleanup();
            }
        }

        boolean containsValue(java.lang.Object value) {
            try {
                if (this.count != 0) {
                    long now = this.map.ticker.read();
                    java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ReferenceEntry<K, V>> table = this.table;
                    int length = table.length();
                    for (int i = 0; i < length; i++) {
                        for (com.google.common.cache.ReferenceEntry<K, V> e = table.get(i); e != null; e = e.getNext()) {
                            V entryValue = getLiveValue(e, now);
                            if (entryValue != null && this.map.valueEquivalence.equivalent(value, entryValue)) {
                                postReadCleanup();
                                return true;
                            }
                        }
                    }
                }
                return false;
            } finally {
                postReadCleanup();
            }
        }

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        V put(K key, int hash, V value, boolean onlyIfAbsent) {
            int newCount;
            lock();
            try {
                long now = this.map.ticker.read();
                preWriteCleanup(now);
                int newCount2 = this.count + 1;
                if (newCount2 > this.threshold) {
                    expand();
                    int newCount3 = this.count + 1;
                }
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ReferenceEntry<K, V>> table = this.table;
                int index = hash & (table.length() - 1);
                com.google.common.cache.ReferenceEntry<K, V> first = table.get(index);
                for (com.google.common.cache.ReferenceEntry<K, V> e = first; e != null; e = e.getNext()) {
                    K entryKey = e.getKey();
                    if (e.getHash() == hash && entryKey != null && this.map.keyEquivalence.equivalent(key, entryKey)) {
                        com.google.common.cache.LocalCache.ValueReference<K, V> valueReference = e.getValueReference();
                        V entryValue = valueReference.get();
                        if (entryValue != null) {
                            if (onlyIfAbsent) {
                                recordLockedRead(e, now);
                                return entryValue;
                            }
                            this.modCount++;
                            enqueueNotification(key, hash, entryValue, valueReference.getWeight(), com.google.common.cache.RemovalCause.REPLACED);
                            setValue(e, key, value, now);
                            evictEntries(e);
                            return entryValue;
                        }
                        this.modCount++;
                        if (valueReference.isActive()) {
                            enqueueNotification(key, hash, entryValue, valueReference.getWeight(), com.google.common.cache.RemovalCause.COLLECTED);
                            setValue(e, key, value, now);
                            newCount = this.count;
                        } else {
                            setValue(e, key, value, now);
                            newCount = this.count + 1;
                        }
                        this.count = newCount;
                        evictEntries(e);
                        return null;
                    }
                }
                this.modCount++;
                com.google.common.cache.ReferenceEntry<K, V> newEntry = newEntry(key, hash, first);
                setValue(newEntry, key, value, now);
                table.set(index, newEntry);
                int newCount4 = this.count + 1;
                this.count = newCount4;
                evictEntries(newEntry);
                return null;
            } finally {
                unlock();
                postWriteCleanup();
            }
        }

        void expand() {
            java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ReferenceEntry<K, V>> oldTable = this.table;
            int oldCapacity = oldTable.length();
            if (oldCapacity >= 1073741824) {
                return;
            }
            int newCount = this.count;
            java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ReferenceEntry<K, V>> newTable = newEntryArray(oldCapacity << 1);
            this.threshold = (newTable.length() * 3) / 4;
            int newMask = newTable.length() - 1;
            for (int oldIndex = 0; oldIndex < oldCapacity; oldIndex++) {
                com.google.common.cache.ReferenceEntry<K, V> head = oldTable.get(oldIndex);
                if (head != null) {
                    com.google.common.cache.ReferenceEntry<K, V> next = head.getNext();
                    int headIndex = head.getHash() & newMask;
                    if (next == null) {
                        newTable.set(headIndex, head);
                    } else {
                        com.google.common.cache.ReferenceEntry<K, V> tail = head;
                        int tailIndex = headIndex;
                        for (com.google.common.cache.ReferenceEntry<K, V> e = next; e != null; e = e.getNext()) {
                            int newIndex = e.getHash() & newMask;
                            if (newIndex != tailIndex) {
                                tailIndex = newIndex;
                                tail = e;
                            }
                        }
                        newTable.set(tailIndex, tail);
                        for (com.google.common.cache.ReferenceEntry<K, V> e2 = head; e2 != tail; e2 = e2.getNext()) {
                            int newIndex2 = e2.getHash() & newMask;
                            com.google.common.cache.ReferenceEntry<K, V> newNext = newTable.get(newIndex2);
                            com.google.common.cache.ReferenceEntry<K, V> newFirst = copyEntry(e2, newNext);
                            if (newFirst != null) {
                                newTable.set(newIndex2, newFirst);
                            } else {
                                removeCollectedEntry(e2);
                                newCount--;
                            }
                        }
                    }
                }
            }
            this.table = newTable;
            this.count = newCount;
        }

        boolean replace(K key, int hash, V oldValue, V newValue) throws java.lang.Throwable {
            lock();
            try {
                long now = this.map.ticker.read();
                preWriteCleanup(now);
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ReferenceEntry<K, V>> table = this.table;
                int index = hash & (table.length() - 1);
                com.google.common.cache.ReferenceEntry<K, V> first = table.get(index);
                com.google.common.cache.ReferenceEntry<K, V> next = first;
                while (true) {
                    com.google.common.cache.ReferenceEntry<K, V> e = next;
                    if (e == null) {
                        unlock();
                        postWriteCleanup();
                        return false;
                    }
                    K entryKey = e.getKey();
                    if (e.getHash() == hash && entryKey != null && this.map.keyEquivalence.equivalent(key, entryKey)) {
                        com.google.common.cache.LocalCache.ValueReference<K, V> valueReference = e.getValueReference();
                        V entryValue = valueReference.get();
                        if (entryValue == null) {
                            if (valueReference.isActive()) {
                                int i = this.count - 1;
                                this.modCount++;
                                com.google.common.cache.ReferenceEntry<K, V> newFirst = removeValueFromChain(first, e, entryKey, hash, entryValue, valueReference, com.google.common.cache.RemovalCause.COLLECTED);
                                int newCount = this.count - 1;
                                table.set(index, newFirst);
                                this.count = newCount;
                            }
                            unlock();
                            postWriteCleanup();
                            return false;
                        }
                        if (!this.map.valueEquivalence.equivalent(oldValue, entryValue)) {
                            recordLockedRead(e, now);
                            unlock();
                            postWriteCleanup();
                            return false;
                        }
                        this.modCount++;
                        enqueueNotification(key, hash, entryValue, valueReference.getWeight(), com.google.common.cache.RemovalCause.REPLACED);
                        setValue(e, key, newValue, now);
                        evictEntries(e);
                        unlock();
                        postWriteCleanup();
                        return true;
                    }
                    com.google.common.cache.ReferenceEntry<K, V> e2 = e;
                    int index2 = index;
                    long now2 = now;
                    try {
                        next = e2.getNext();
                        now = now2;
                        index = index2;
                    } catch (java.lang.Throwable th) {
                        th = th;
                        unlock();
                        postWriteCleanup();
                        throw th;
                    }
                }
            } catch (java.lang.Throwable th2) {
                th = th2;
            }
        }

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        V replace(K key, int hash, V newValue) {
            lock();
            try {
                long now = this.map.ticker.read();
                preWriteCleanup(now);
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ReferenceEntry<K, V>> table = this.table;
                int index = hash & (table.length() - 1);
                com.google.common.cache.ReferenceEntry<K, V> first = table.get(index);
                com.google.common.cache.ReferenceEntry<K, V> e = first;
                while (e != null) {
                    K entryKey = e.getKey();
                    if (e.getHash() == hash && entryKey != null && this.map.keyEquivalence.equivalent(key, entryKey)) {
                        com.google.common.cache.LocalCache.ValueReference<K, V> valueReference = e.getValueReference();
                        V entryValue = valueReference.get();
                        if (entryValue != null) {
                            this.modCount++;
                            com.google.common.cache.ReferenceEntry<K, V> e2 = e;
                            enqueueNotification(key, hash, entryValue, valueReference.getWeight(), com.google.common.cache.RemovalCause.REPLACED);
                            setValue(e2, key, newValue, now);
                            evictEntries(e2);
                            return entryValue;
                        }
                        if (valueReference.isActive()) {
                            int i = this.count - 1;
                            this.modCount++;
                            com.google.common.cache.ReferenceEntry<K, V> newFirst = removeValueFromChain(first, e, entryKey, hash, entryValue, valueReference, com.google.common.cache.RemovalCause.COLLECTED);
                            int newCount = this.count - 1;
                            table.set(index, newFirst);
                            this.count = newCount;
                        }
                        return null;
                    }
                    com.google.common.cache.ReferenceEntry<K, V> e3 = e;
                    int index2 = index;
                    long now2 = now;
                    e = e3.getNext();
                    index = index2;
                    now = now2;
                }
                return null;
            } finally {
                unlock();
                postWriteCleanup();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0047, code lost:
        
            r7 = r15.getValueReference();
            r3 = r7.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0051, code lost:
        
            if (r3 == null) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0053, code lost:
        
            r17 = com.google.common.cache.RemovalCause.EXPLICIT;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x005c, code lost:
        
            if (r7.isActive() == false) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x005e, code lost:
        
            r17 = com.google.common.cache.RemovalCause.COLLECTED;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0062, code lost:
        
            r19.modCount++;
            r1 = removeValueFromChain(r2, r15, r3, r21, r3, r7, r17);
            r3 = r19.count - 1;
            r1.set(r14, r1);
            r19.count = r3;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0089, code lost:
        
            return r3;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0091, code lost:
        
            return null;
         */
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        V remove(java.lang.Object r20, int r21) {
            /*
                r19 = this;
                r9 = r19
                r10 = r21
                r19.lock()
                com.google.common.cache.LocalCache<K, V> r0 = r9.map     // Catch: java.lang.Throwable -> La5
                com.google.common.base.Ticker r0 = r0.ticker     // Catch: java.lang.Throwable -> La5
                long r0 = r0.read()     // Catch: java.lang.Throwable -> La5
                r11 = r0
                r9.preWriteCleanup(r11)     // Catch: java.lang.Throwable -> La5
                int r0 = r9.count     // Catch: java.lang.Throwable -> La5
                int r0 = r0 + (-1)
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ReferenceEntry<K, V>> r1 = r9.table     // Catch: java.lang.Throwable -> La5
                r13 = r1
                int r1 = r13.length()     // Catch: java.lang.Throwable -> La5
                int r1 = r1 + (-1)
                r14 = r10 & r1
                java.lang.Object r1 = r13.get(r14)     // Catch: java.lang.Throwable -> La5
                r2 = r1
                com.google.common.cache.ReferenceEntry r2 = (com.google.common.cache.ReferenceEntry) r2     // Catch: java.lang.Throwable -> La5
                r1 = r2
                r15 = r1
            L2b:
                r1 = 0
                if (r15 == 0) goto L9d
                java.lang.Object r3 = r15.getKey()     // Catch: java.lang.Throwable -> La5
                r8 = r3
                int r3 = r15.getHash()     // Catch: java.lang.Throwable -> La5
                if (r3 != r10) goto L95
                if (r8 == 0) goto L95
                com.google.common.cache.LocalCache<K, V> r3 = r9.map     // Catch: java.lang.Throwable -> La5
                com.google.common.base.Equivalence<java.lang.Object> r3 = r3.keyEquivalence     // Catch: java.lang.Throwable -> La5
                r6 = r20
                boolean r3 = r3.equivalent(r6, r8)     // Catch: java.lang.Throwable -> La5
                if (r3 == 0) goto L92
                com.google.common.cache.LocalCache$ValueReference r7 = r15.getValueReference()     // Catch: java.lang.Throwable -> La5
                java.lang.Object r3 = r7.get()     // Catch: java.lang.Throwable -> La5
                r16 = r3
                if (r16 == 0) goto L58
                com.google.common.cache.RemovalCause r1 = com.google.common.cache.RemovalCause.EXPLICIT     // Catch: java.lang.Throwable -> La5
                r17 = r1
                goto L62
            L58:
                boolean r3 = r7.isActive()     // Catch: java.lang.Throwable -> La5
                if (r3 == 0) goto L8a
                com.google.common.cache.RemovalCause r1 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> La5
                r17 = r1
            L62:
                int r1 = r9.modCount     // Catch: java.lang.Throwable -> La5
                int r1 = r1 + 1
                r9.modCount = r1     // Catch: java.lang.Throwable -> La5
                r1 = r19
                r3 = r15
                r4 = r8
                r5 = r21
                r6 = r16
                r18 = r8
                r8 = r17
                com.google.common.cache.ReferenceEntry r1 = r1.removeValueFromChain(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> La5
                int r3 = r9.count     // Catch: java.lang.Throwable -> La5
                int r3 = r3 + (-1)
                r13.set(r14, r1)     // Catch: java.lang.Throwable -> La5
                r9.count = r3     // Catch: java.lang.Throwable -> La5
                r19.unlock()
                r19.postWriteCleanup()
                return r16
            L8a:
                r19.unlock()
                r19.postWriteCleanup()
                return r1
            L92:
                r18 = r8
                goto L97
            L95:
                r18 = r8
            L97:
                com.google.common.cache.ReferenceEntry r1 = r15.getNext()     // Catch: java.lang.Throwable -> La5
                r15 = r1
                goto L2b
            L9d:
                r19.unlock()
                r19.postWriteCleanup()
                return r1
            La5:
                r0 = move-exception
                r19.unlock()
                r19.postWriteCleanup()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.remove(java.lang.Object, int):java.lang.Object");
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0048, code lost:
        
            r7 = r16.getValueReference();
            r1 = r7.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x005b, code lost:
        
            if (r21.map.valueEquivalence.equivalent(r24, r1) == false) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x005d, code lost:
        
            r3 = com.google.common.cache.RemovalCause.EXPLICIT;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
        
            if (r1 != null) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0067, code lost:
        
            if (r7.isActive() == false) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0069, code lost:
        
            r3 = com.google.common.cache.RemovalCause.COLLECTED;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x006c, code lost:
        
            r21.modCount++;
            r18 = r3;
            r1 = removeValueFromChain(r2, r16, r1, r23, r1, r7, r18);
            r3 = r21.count - 1;
            r1.set(r15, r1);
            r21.count = r3;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0093, code lost:
        
            if (r18 != com.google.common.cache.RemovalCause.EXPLICIT) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0096, code lost:
        
            r13 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x009e, code lost:
        
            return r13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x00aa, code lost:
        
            return false;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        boolean remove(java.lang.Object r22, int r23, java.lang.Object r24) {
            /*
                r21 = this;
                r9 = r21
                r10 = r23
                r21.lock()
                com.google.common.cache.LocalCache<K, V> r0 = r9.map     // Catch: java.lang.Throwable -> Lc0
                com.google.common.base.Ticker r0 = r0.ticker     // Catch: java.lang.Throwable -> Lc0
                long r0 = r0.read()     // Catch: java.lang.Throwable -> Lc0
                r11 = r0
                r9.preWriteCleanup(r11)     // Catch: java.lang.Throwable -> Lc0
                int r0 = r9.count     // Catch: java.lang.Throwable -> Lc0
                r13 = 1
                int r0 = r0 - r13
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ReferenceEntry<K, V>> r1 = r9.table     // Catch: java.lang.Throwable -> Lc0
                r14 = r1
                int r1 = r14.length()     // Catch: java.lang.Throwable -> Lc0
                int r1 = r1 - r13
                r15 = r10 & r1
                java.lang.Object r1 = r14.get(r15)     // Catch: java.lang.Throwable -> Lc0
                r2 = r1
                com.google.common.cache.ReferenceEntry r2 = (com.google.common.cache.ReferenceEntry) r2     // Catch: java.lang.Throwable -> Lc0
                r1 = r2
                r16 = r1
            L2b:
                r17 = 0
                if (r16 == 0) goto Lb8
                java.lang.Object r1 = r16.getKey()     // Catch: java.lang.Throwable -> Lc0
                r8 = r1
                int r1 = r16.getHash()     // Catch: java.lang.Throwable -> Lc0
                if (r1 != r10) goto Lae
                if (r8 == 0) goto Lae
                com.google.common.cache.LocalCache<K, V> r1 = r9.map     // Catch: java.lang.Throwable -> Lc0
                com.google.common.base.Equivalence<java.lang.Object> r1 = r1.keyEquivalence     // Catch: java.lang.Throwable -> Lc0
                r6 = r22
                boolean r1 = r1.equivalent(r6, r8)     // Catch: java.lang.Throwable -> Lc0
                if (r1 == 0) goto Lab
                com.google.common.cache.LocalCache$ValueReference r7 = r16.getValueReference()     // Catch: java.lang.Throwable -> Lc0
                java.lang.Object r1 = r7.get()     // Catch: java.lang.Throwable -> Lc0
                r5 = r1
                com.google.common.cache.LocalCache<K, V> r1 = r9.map     // Catch: java.lang.Throwable -> Lc0
                com.google.common.base.Equivalence<java.lang.Object> r1 = r1.valueEquivalence     // Catch: java.lang.Throwable -> Lc0
                r4 = r24
                boolean r1 = r1.equivalent(r4, r5)     // Catch: java.lang.Throwable -> Lc0
                if (r1 == 0) goto L61
                com.google.common.cache.RemovalCause r1 = com.google.common.cache.RemovalCause.EXPLICIT     // Catch: java.lang.Throwable -> Lc0
                r3 = r1
                goto L6c
            L61:
                if (r5 != 0) goto L9f
                boolean r1 = r7.isActive()     // Catch: java.lang.Throwable -> Lc0
                if (r1 == 0) goto L9f
                com.google.common.cache.RemovalCause r1 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> Lc0
                r3 = r1
            L6c:
                int r1 = r9.modCount     // Catch: java.lang.Throwable -> Lc0
                int r1 = r1 + r13
                r9.modCount = r1     // Catch: java.lang.Throwable -> Lc0
                r1 = r21
                r18 = r3
                r3 = r16
                r4 = r8
                r19 = r5
                r5 = r23
                r6 = r19
                r20 = r8
                r8 = r18
                com.google.common.cache.ReferenceEntry r1 = r1.removeValueFromChain(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> Lc0
                int r3 = r9.count     // Catch: java.lang.Throwable -> Lc0
                int r3 = r3 - r13
                r14.set(r15, r1)     // Catch: java.lang.Throwable -> Lc0
                r9.count = r3     // Catch: java.lang.Throwable -> Lc0
                com.google.common.cache.RemovalCause r0 = com.google.common.cache.RemovalCause.EXPLICIT     // Catch: java.lang.Throwable -> Lc0
                r4 = r18
                if (r4 != r0) goto L96
                goto L98
            L96:
                r13 = r17
            L98:
                r21.unlock()
                r21.postWriteCleanup()
                return r13
            L9f:
                r19 = r5
                r20 = r8
                r21.unlock()
                r21.postWriteCleanup()
                return r17
            Lab:
                r20 = r8
                goto Lb0
            Lae:
                r20 = r8
            Lb0:
                com.google.common.cache.ReferenceEntry r1 = r16.getNext()     // Catch: java.lang.Throwable -> Lc0
                r16 = r1
                goto L2b
            Lb8:
                r21.unlock()
                r21.postWriteCleanup()
                return r17
            Lc0:
                r0 = move-exception
                r21.unlock()
                r21.postWriteCleanup()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.remove(java.lang.Object, int, java.lang.Object):boolean");
        }

        boolean storeLoadedValue(K key, int hash, com.google.common.cache.LocalCache.LoadingValueReference<K, V> oldValueReference, V newValue) {
            com.google.common.cache.ReferenceEntry<K, V> e;
            com.google.common.cache.ReferenceEntry<K, V> e2;
            lock();
            try {
                long now = this.map.ticker.read();
                preWriteCleanup(now);
                int newCount = this.count + 1;
                if (newCount > this.threshold) {
                    expand();
                    newCount = this.count + 1;
                }
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ReferenceEntry<K, V>> table = this.table;
                int index = hash & (table.length() - 1);
                com.google.common.cache.ReferenceEntry<K, V> first = table.get(index);
                for (com.google.common.cache.ReferenceEntry<K, V> e3 = first; e3 != null; e3 = e3.getNext()) {
                    K entryKey = e3.getKey();
                    if (e3.getHash() == hash && entryKey != null && this.map.keyEquivalence.equivalent(key, entryKey)) {
                        com.google.common.cache.LocalCache.ValueReference<K, V> valueReference = e3.getValueReference();
                        V entryValue = valueReference.get();
                        if (oldValueReference == valueReference) {
                            e = e3;
                        } else {
                            if (entryValue != null || valueReference == com.google.common.cache.LocalCache.UNSET) {
                                enqueueNotification(key, hash, newValue, 0, com.google.common.cache.RemovalCause.REPLACED);
                                return false;
                            }
                            e = e3;
                        }
                        this.modCount++;
                        if (oldValueReference.isActive()) {
                            com.google.common.cache.RemovalCause cause = entryValue == null ? com.google.common.cache.RemovalCause.COLLECTED : com.google.common.cache.RemovalCause.REPLACED;
                            e2 = e;
                            enqueueNotification(key, hash, entryValue, oldValueReference.getWeight(), cause);
                            newCount--;
                        } else {
                            e2 = e;
                        }
                        setValue(e2, key, newValue, now);
                        this.count = newCount;
                        evictEntries(e2);
                        return true;
                    }
                }
                this.modCount++;
                com.google.common.cache.ReferenceEntry<K, V> newEntry = newEntry(key, hash, first);
                setValue(newEntry, key, newValue, now);
                table.set(index, newEntry);
                this.count = newCount;
                evictEntries(newEntry);
                unlock();
                postWriteCleanup();
                return true;
            } finally {
                unlock();
                postWriteCleanup();
            }
        }

        void clear() {
            if (this.count != 0) {
                lock();
                try {
                    long now = this.map.ticker.read();
                    preWriteCleanup(now);
                    java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ReferenceEntry<K, V>> table = this.table;
                    for (int i = 0; i < table.length(); i++) {
                        for (com.google.common.cache.ReferenceEntry<K, V> e = table.get(i); e != null; e = e.getNext()) {
                            if (e.getValueReference().isActive()) {
                                K key = e.getKey();
                                V value = e.getValueReference().get();
                                com.google.common.cache.RemovalCause cause = (key == null || value == null) ? com.google.common.cache.RemovalCause.COLLECTED : com.google.common.cache.RemovalCause.EXPLICIT;
                                enqueueNotification(key, e.getHash(), value, e.getValueReference().getWeight(), cause);
                            }
                        }
                    }
                    for (int i2 = 0; i2 < table.length(); i2++) {
                        table.set(i2, null);
                    }
                    clearReferenceQueues();
                    this.writeQueue.clear();
                    this.accessQueue.clear();
                    this.readCount.set(0);
                    this.modCount++;
                    this.count = 0;
                } finally {
                    unlock();
                    postWriteCleanup();
                }
            }
        }

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        com.google.common.cache.ReferenceEntry<K, V> removeValueFromChain(com.google.common.cache.ReferenceEntry<K, V> first, com.google.common.cache.ReferenceEntry<K, V> entry, @org.checkerframework.checker.nullness.compatqual.NullableDecl K key, int hash, V value, com.google.common.cache.LocalCache.ValueReference<K, V> valueReference, com.google.common.cache.RemovalCause cause) {
            enqueueNotification(key, hash, value, valueReference.getWeight(), cause);
            this.writeQueue.remove(entry);
            this.accessQueue.remove(entry);
            if (valueReference.isLoading()) {
                valueReference.notifyNewValue(null);
                return first;
            }
            return removeEntryFromChain(first, entry);
        }

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        com.google.common.cache.ReferenceEntry<K, V> removeEntryFromChain(com.google.common.cache.ReferenceEntry<K, V> first, com.google.common.cache.ReferenceEntry<K, V> entry) {
            int newCount = this.count;
            com.google.common.cache.ReferenceEntry<K, V> newFirst = entry.getNext();
            for (com.google.common.cache.ReferenceEntry<K, V> e = first; e != entry; e = e.getNext()) {
                com.google.common.cache.ReferenceEntry<K, V> next = copyEntry(e, newFirst);
                if (next != null) {
                    newFirst = next;
                } else {
                    removeCollectedEntry(e);
                    newCount--;
                }
            }
            this.count = newCount;
            return newFirst;
        }

        void removeCollectedEntry(com.google.common.cache.ReferenceEntry<K, V> entry) {
            enqueueNotification(entry.getKey(), entry.getHash(), entry.getValueReference().get(), entry.getValueReference().getWeight(), com.google.common.cache.RemovalCause.COLLECTED);
            this.writeQueue.remove(entry);
            this.accessQueue.remove(entry);
        }

        boolean reclaimKey(com.google.common.cache.ReferenceEntry<K, V> entry, int hash) {
            lock();
            try {
                int i = this.count - 1;
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ReferenceEntry<K, V>> table = this.table;
                int index = (table.length() - 1) & hash;
                com.google.common.cache.ReferenceEntry<K, V> first = table.get(index);
                com.google.common.cache.ReferenceEntry<K, V> e = first;
                while (e != null) {
                    if (e != entry) {
                        com.google.common.cache.ReferenceEntry<K, V> newFirst = e.getNext();
                        e = newFirst;
                    } else {
                        this.modCount++;
                        com.google.common.cache.ReferenceEntry<K, V> newFirst2 = removeValueFromChain(first, e, e.getKey(), hash, e.getValueReference().get(), e.getValueReference(), com.google.common.cache.RemovalCause.COLLECTED);
                        int newCount = this.count - 1;
                        table.set(index, newFirst2);
                        this.count = newCount;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
                postWriteCleanup();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x003a, code lost:
        
            r3 = r14.getValueReference();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0041, code lost:
        
            if (r3 != r21) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
        
            r18.modCount++;
            r1 = removeValueFromChain(r2, r14, r3, r20, r21.get(), r21, com.google.common.cache.RemovalCause.COLLECTED);
            r3 = r18.count - 1;
            r1.set(r13, r1);
            r18.count = r3;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0076, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0077, code lost:
        
            unlock();
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0080, code lost:
        
            if (isHeldByCurrentThread() != false) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0082, code lost:
        
            postWriteCleanup();
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0085, code lost:
        
            return false;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        boolean reclaimValue(K r19, int r20, com.google.common.cache.LocalCache.ValueReference<K, V> r21) {
            /*
                r18 = this;
                r9 = r18
                r10 = r20
                r18.lock()
                int r0 = r9.count     // Catch: java.lang.Throwable -> L9a
                r11 = 1
                int r0 = r0 - r11
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ReferenceEntry<K, V>> r1 = r9.table     // Catch: java.lang.Throwable -> L9a
                r12 = r1
                int r1 = r12.length()     // Catch: java.lang.Throwable -> L9a
                int r1 = r1 - r11
                r13 = r10 & r1
                java.lang.Object r1 = r12.get(r13)     // Catch: java.lang.Throwable -> L9a
                r2 = r1
                com.google.common.cache.ReferenceEntry r2 = (com.google.common.cache.ReferenceEntry) r2     // Catch: java.lang.Throwable -> L9a
                r1 = r2
                r14 = r1
            L1e:
                r1 = 0
                if (r14 == 0) goto L8c
                java.lang.Object r3 = r14.getKey()     // Catch: java.lang.Throwable -> L9a
                r15 = r3
                int r3 = r14.getHash()     // Catch: java.lang.Throwable -> L9a
                if (r3 != r10) goto L86
                if (r15 == 0) goto L86
                com.google.common.cache.LocalCache<K, V> r3 = r9.map     // Catch: java.lang.Throwable -> L9a
                com.google.common.base.Equivalence<java.lang.Object> r3 = r3.keyEquivalence     // Catch: java.lang.Throwable -> L9a
                r8 = r19
                boolean r3 = r3.equivalent(r8, r15)     // Catch: java.lang.Throwable -> L9a
                if (r3 == 0) goto L86
                com.google.common.cache.LocalCache$ValueReference r3 = r14.getValueReference()     // Catch: java.lang.Throwable -> L9a
                r7 = r3
                r6 = r21
                if (r7 != r6) goto L77
                int r1 = r9.modCount     // Catch: java.lang.Throwable -> L9a
                int r1 = r1 + r11
                r9.modCount = r1     // Catch: java.lang.Throwable -> L9a
                java.lang.Object r16 = r21.get()     // Catch: java.lang.Throwable -> L9a
                com.google.common.cache.RemovalCause r17 = com.google.common.cache.RemovalCause.COLLECTED     // Catch: java.lang.Throwable -> L9a
                r1 = r18
                r3 = r14
                r4 = r15
                r5 = r20
                r6 = r16
                r16 = r7
                r7 = r21
                r8 = r17
                com.google.common.cache.ReferenceEntry r1 = r1.removeValueFromChain(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L9a
                int r3 = r9.count     // Catch: java.lang.Throwable -> L9a
                int r3 = r3 - r11
                r12.set(r13, r1)     // Catch: java.lang.Throwable -> L9a
                r9.count = r3     // Catch: java.lang.Throwable -> L9a
                r18.unlock()
                boolean r0 = r18.isHeldByCurrentThread()
                if (r0 != 0) goto L76
                r18.postWriteCleanup()
            L76:
                return r11
            L77:
                r16 = r7
                r18.unlock()
                boolean r3 = r18.isHeldByCurrentThread()
                if (r3 != 0) goto L85
                r18.postWriteCleanup()
            L85:
                return r1
            L86:
                com.google.common.cache.ReferenceEntry r1 = r14.getNext()     // Catch: java.lang.Throwable -> L9a
                r14 = r1
                goto L1e
            L8c:
                r18.unlock()
                boolean r3 = r18.isHeldByCurrentThread()
                if (r3 != 0) goto L99
                r18.postWriteCleanup()
            L99:
                return r1
            L9a:
                r0 = move-exception
                r18.unlock()
                boolean r1 = r18.isHeldByCurrentThread()
                if (r1 != 0) goto La7
                r18.postWriteCleanup()
            La7:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.Segment.reclaimValue(java.lang.Object, int, com.google.common.cache.LocalCache$ValueReference):boolean");
        }

        boolean removeLoadingValue(K key, int hash, com.google.common.cache.LocalCache.LoadingValueReference<K, V> valueReference) {
            lock();
            try {
                java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ReferenceEntry<K, V>> table = this.table;
                int index = (table.length() - 1) & hash;
                com.google.common.cache.ReferenceEntry<K, V> first = table.get(index);
                for (com.google.common.cache.ReferenceEntry<K, V> e = first; e != null; e = e.getNext()) {
                    K entryKey = e.getKey();
                    if (e.getHash() == hash && entryKey != null && this.map.keyEquivalence.equivalent(key, entryKey)) {
                        com.google.common.cache.LocalCache.ValueReference<K, V> v = e.getValueReference();
                        if (v != valueReference) {
                            return false;
                        }
                        if (valueReference.isActive()) {
                            e.setValueReference(valueReference.getOldValue());
                        } else {
                            com.google.common.cache.ReferenceEntry<K, V> newFirst = removeEntryFromChain(first, e);
                            table.set(index, newFirst);
                        }
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
                postWriteCleanup();
            }
        }

        boolean removeEntry(com.google.common.cache.ReferenceEntry<K, V> entry, int hash, com.google.common.cache.RemovalCause cause) {
            int i = this.count - 1;
            java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ReferenceEntry<K, V>> table = this.table;
            int index = hash & (table.length() - 1);
            com.google.common.cache.ReferenceEntry<K, V> first = table.get(index);
            for (com.google.common.cache.ReferenceEntry<K, V> e = first; e != null; e = e.getNext()) {
                if (e == entry) {
                    this.modCount++;
                    com.google.common.cache.ReferenceEntry<K, V> newFirst = removeValueFromChain(first, e, e.getKey(), hash, e.getValueReference().get(), e.getValueReference(), cause);
                    int newCount = this.count - 1;
                    table.set(index, newFirst);
                    this.count = newCount;
                    return true;
                }
            }
            return false;
        }

        void postReadCleanup() {
            if ((this.readCount.incrementAndGet() & 63) == 0) {
                cleanUp();
            }
        }

        void preWriteCleanup(long now) {
            runLockedCleanup(now);
        }

        void postWriteCleanup() {
            runUnlockedCleanup();
        }

        void cleanUp() {
            long now = this.map.ticker.read();
            runLockedCleanup(now);
            runUnlockedCleanup();
        }

        void runLockedCleanup(long now) {
            if (tryLock()) {
                try {
                    drainReferenceQueues();
                    expireEntries(now);
                    this.readCount.set(0);
                } finally {
                    unlock();
                }
            }
        }

        void runUnlockedCleanup() {
            if (!isHeldByCurrentThread()) {
                this.map.processPendingNotifications();
            }
        }
    }

    static class LoadingValueReference<K, V> implements com.google.common.cache.LocalCache.ValueReference<K, V> {
        final com.google.common.util.concurrent.SettableFuture<V> futureValue;
        volatile com.google.common.cache.LocalCache.ValueReference<K, V> oldValue;
        final com.google.common.base.Stopwatch stopwatch;

        public LoadingValueReference() {
            this(com.google.common.cache.LocalCache.unset());
        }

        public LoadingValueReference(com.google.common.cache.LocalCache.ValueReference<K, V> oldValue) {
            this.futureValue = com.google.common.util.concurrent.SettableFuture.create();
            this.stopwatch = com.google.common.base.Stopwatch.createUnstarted();
            this.oldValue = oldValue;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isLoading() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public boolean isActive() {
            return this.oldValue.isActive();
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public int getWeight() {
            return this.oldValue.getWeight();
        }

        public boolean set(@org.checkerframework.checker.nullness.compatqual.NullableDecl V newValue) {
            return this.futureValue.set(newValue);
        }

        public boolean setException(java.lang.Throwable t) {
            return this.futureValue.setException(t);
        }

        private com.google.common.util.concurrent.ListenableFuture<V> fullyFailedFuture(java.lang.Throwable t) {
            return com.google.common.util.concurrent.Futures.immediateFailedFuture(t);
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public void notifyNewValue(@org.checkerframework.checker.nullness.compatqual.NullableDecl V newValue) {
            if (newValue != null) {
                set(newValue);
            } else {
                this.oldValue = com.google.common.cache.LocalCache.unset();
            }
        }

        public com.google.common.util.concurrent.ListenableFuture<V> loadFuture(K key, com.google.common.cache.CacheLoader<? super K, V> loader) {
            try {
                this.stopwatch.start();
                V previousValue = this.oldValue.get();
                if (previousValue == null) {
                    V newValue = loader.load(key);
                    return set(newValue) ? this.futureValue : com.google.common.util.concurrent.Futures.immediateFuture(newValue);
                }
                com.google.common.util.concurrent.ListenableFuture<V> newValue2 = loader.reload(key, previousValue);
                if (newValue2 == null) {
                    return com.google.common.util.concurrent.Futures.immediateFuture(null);
                }
                return com.google.common.util.concurrent.Futures.transform(newValue2, new com.google.common.base.Function<V, V>() { // from class: com.google.common.cache.LocalCache.LoadingValueReference.1
                    @Override // com.google.common.base.Function
                    public V apply(V newValue3) {
                        com.google.common.cache.LocalCache.LoadingValueReference.this.set(newValue3);
                        return newValue3;
                    }
                }, com.google.common.util.concurrent.MoreExecutors.directExecutor());
            } catch (java.lang.Throwable t) {
                com.google.common.util.concurrent.ListenableFuture<V> result = setException(t) ? this.futureValue : fullyFailedFuture(t);
                if (t instanceof java.lang.InterruptedException) {
                    java.lang.Thread.currentThread().interrupt();
                }
                return result;
            }
        }

        public long elapsedNanos() {
            return this.stopwatch.elapsed(java.util.concurrent.TimeUnit.NANOSECONDS);
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public V waitForValue() throws java.util.concurrent.ExecutionException {
            return (V) com.google.common.util.concurrent.Uninterruptibles.getUninterruptibly(this.futureValue);
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public V get() {
            return this.oldValue.get();
        }

        public com.google.common.cache.LocalCache.ValueReference<K, V> getOldValue() {
            return this.oldValue;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public com.google.common.cache.ReferenceEntry<K, V> getEntry() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.ValueReference
        public com.google.common.cache.LocalCache.ValueReference<K, V> copyFor(java.lang.ref.ReferenceQueue<V> queue, @org.checkerframework.checker.nullness.compatqual.NullableDecl V value, com.google.common.cache.ReferenceEntry<K, V> entry) {
            return this;
        }
    }

    static final class WriteQueue<K, V> extends java.util.AbstractQueue<com.google.common.cache.ReferenceEntry<K, V>> {
        final com.google.common.cache.ReferenceEntry<K, V> head = new com.google.common.cache.LocalCache.AbstractReferenceEntry<K, V>(this) { // from class: com.google.common.cache.LocalCache.WriteQueue.1
            com.google.common.cache.ReferenceEntry<K, V> nextWrite = this;
            com.google.common.cache.ReferenceEntry<K, V> previousWrite = this;

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public long getWriteTime() {
                return Long.MAX_VALUE;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public void setWriteTime(long time) {
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public com.google.common.cache.ReferenceEntry<K, V> getNextInWriteQueue() {
                return this.nextWrite;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public void setNextInWriteQueue(com.google.common.cache.ReferenceEntry<K, V> next) {
                this.nextWrite = next;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public com.google.common.cache.ReferenceEntry<K, V> getPreviousInWriteQueue() {
                return this.previousWrite;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public void setPreviousInWriteQueue(com.google.common.cache.ReferenceEntry<K, V> previous) {
                this.previousWrite = previous;
            }
        };

        WriteQueue() {
        }

        @Override // java.util.Queue
        public boolean offer(com.google.common.cache.ReferenceEntry<K, V> entry) {
            com.google.common.cache.LocalCache.connectWriteOrder(entry.getPreviousInWriteQueue(), entry.getNextInWriteQueue());
            com.google.common.cache.LocalCache.connectWriteOrder(this.head.getPreviousInWriteQueue(), entry);
            com.google.common.cache.LocalCache.connectWriteOrder(entry, this.head);
            return true;
        }

        @Override // java.util.Queue
        public com.google.common.cache.ReferenceEntry<K, V> peek() {
            com.google.common.cache.ReferenceEntry<K, V> next = this.head.getNextInWriteQueue();
            if (next == this.head) {
                return null;
            }
            return next;
        }

        @Override // java.util.Queue
        public com.google.common.cache.ReferenceEntry<K, V> poll() {
            com.google.common.cache.ReferenceEntry<K, V> next = this.head.getNextInWriteQueue();
            if (next == this.head) {
                return null;
            }
            remove(next);
            return next;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(java.lang.Object o) {
            com.google.common.cache.ReferenceEntry<K, V> e = (com.google.common.cache.ReferenceEntry) o;
            com.google.common.cache.ReferenceEntry<K, V> previous = e.getPreviousInWriteQueue();
            com.google.common.cache.ReferenceEntry<K, V> next = e.getNextInWriteQueue();
            com.google.common.cache.LocalCache.connectWriteOrder(previous, next);
            com.google.common.cache.LocalCache.nullifyWriteOrder(e);
            return next != com.google.common.cache.LocalCache.NullEntry.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(java.lang.Object o) {
            com.google.common.cache.ReferenceEntry<K, V> e = (com.google.common.cache.ReferenceEntry) o;
            return e.getNextInWriteQueue() != com.google.common.cache.LocalCache.NullEntry.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.head.getNextInWriteQueue() == this.head;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            int size = 0;
            for (com.google.common.cache.ReferenceEntry<K, V> e = this.head.getNextInWriteQueue(); e != this.head; e = e.getNextInWriteQueue()) {
                size++;
            }
            return size;
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            com.google.common.cache.ReferenceEntry<K, V> e = this.head.getNextInWriteQueue();
            while (true) {
                com.google.common.cache.ReferenceEntry<K, V> referenceEntry = this.head;
                if (e != referenceEntry) {
                    com.google.common.cache.ReferenceEntry<K, V> next = e.getNextInWriteQueue();
                    com.google.common.cache.LocalCache.nullifyWriteOrder(e);
                    e = next;
                } else {
                    referenceEntry.setNextInWriteQueue(referenceEntry);
                    com.google.common.cache.ReferenceEntry<K, V> referenceEntry2 = this.head;
                    referenceEntry2.setPreviousInWriteQueue(referenceEntry2);
                    return;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public java.util.Iterator<com.google.common.cache.ReferenceEntry<K, V>> iterator() {
            return new com.google.common.collect.AbstractSequentialIterator<com.google.common.cache.ReferenceEntry<K, V>>(peek()) { // from class: com.google.common.cache.LocalCache.WriteQueue.2
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.AbstractSequentialIterator
                public com.google.common.cache.ReferenceEntry<K, V> computeNext(com.google.common.cache.ReferenceEntry<K, V> previous) {
                    com.google.common.cache.ReferenceEntry<K, V> next = previous.getNextInWriteQueue();
                    if (next == com.google.common.cache.LocalCache.WriteQueue.this.head) {
                        return null;
                    }
                    return next;
                }
            };
        }
    }

    static final class AccessQueue<K, V> extends java.util.AbstractQueue<com.google.common.cache.ReferenceEntry<K, V>> {
        final com.google.common.cache.ReferenceEntry<K, V> head = new com.google.common.cache.LocalCache.AbstractReferenceEntry<K, V>(this) { // from class: com.google.common.cache.LocalCache.AccessQueue.1
            com.google.common.cache.ReferenceEntry<K, V> nextAccess = this;
            com.google.common.cache.ReferenceEntry<K, V> previousAccess = this;

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public long getAccessTime() {
                return Long.MAX_VALUE;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public void setAccessTime(long time) {
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public com.google.common.cache.ReferenceEntry<K, V> getNextInAccessQueue() {
                return this.nextAccess;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public void setNextInAccessQueue(com.google.common.cache.ReferenceEntry<K, V> next) {
                this.nextAccess = next;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public com.google.common.cache.ReferenceEntry<K, V> getPreviousInAccessQueue() {
                return this.previousAccess;
            }

            @Override // com.google.common.cache.LocalCache.AbstractReferenceEntry, com.google.common.cache.ReferenceEntry
            public void setPreviousInAccessQueue(com.google.common.cache.ReferenceEntry<K, V> previous) {
                this.previousAccess = previous;
            }
        };

        AccessQueue() {
        }

        @Override // java.util.Queue
        public boolean offer(com.google.common.cache.ReferenceEntry<K, V> entry) {
            com.google.common.cache.LocalCache.connectAccessOrder(entry.getPreviousInAccessQueue(), entry.getNextInAccessQueue());
            com.google.common.cache.LocalCache.connectAccessOrder(this.head.getPreviousInAccessQueue(), entry);
            com.google.common.cache.LocalCache.connectAccessOrder(entry, this.head);
            return true;
        }

        @Override // java.util.Queue
        public com.google.common.cache.ReferenceEntry<K, V> peek() {
            com.google.common.cache.ReferenceEntry<K, V> next = this.head.getNextInAccessQueue();
            if (next == this.head) {
                return null;
            }
            return next;
        }

        @Override // java.util.Queue
        public com.google.common.cache.ReferenceEntry<K, V> poll() {
            com.google.common.cache.ReferenceEntry<K, V> next = this.head.getNextInAccessQueue();
            if (next == this.head) {
                return null;
            }
            remove(next);
            return next;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(java.lang.Object o) {
            com.google.common.cache.ReferenceEntry<K, V> e = (com.google.common.cache.ReferenceEntry) o;
            com.google.common.cache.ReferenceEntry<K, V> previous = e.getPreviousInAccessQueue();
            com.google.common.cache.ReferenceEntry<K, V> next = e.getNextInAccessQueue();
            com.google.common.cache.LocalCache.connectAccessOrder(previous, next);
            com.google.common.cache.LocalCache.nullifyAccessOrder(e);
            return next != com.google.common.cache.LocalCache.NullEntry.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(java.lang.Object o) {
            com.google.common.cache.ReferenceEntry<K, V> e = (com.google.common.cache.ReferenceEntry) o;
            return e.getNextInAccessQueue() != com.google.common.cache.LocalCache.NullEntry.INSTANCE;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.head.getNextInAccessQueue() == this.head;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            int size = 0;
            for (com.google.common.cache.ReferenceEntry<K, V> e = this.head.getNextInAccessQueue(); e != this.head; e = e.getNextInAccessQueue()) {
                size++;
            }
            return size;
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            com.google.common.cache.ReferenceEntry<K, V> e = this.head.getNextInAccessQueue();
            while (true) {
                com.google.common.cache.ReferenceEntry<K, V> referenceEntry = this.head;
                if (e != referenceEntry) {
                    com.google.common.cache.ReferenceEntry<K, V> next = e.getNextInAccessQueue();
                    com.google.common.cache.LocalCache.nullifyAccessOrder(e);
                    e = next;
                } else {
                    referenceEntry.setNextInAccessQueue(referenceEntry);
                    com.google.common.cache.ReferenceEntry<K, V> referenceEntry2 = this.head;
                    referenceEntry2.setPreviousInAccessQueue(referenceEntry2);
                    return;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public java.util.Iterator<com.google.common.cache.ReferenceEntry<K, V>> iterator() {
            return new com.google.common.collect.AbstractSequentialIterator<com.google.common.cache.ReferenceEntry<K, V>>(peek()) { // from class: com.google.common.cache.LocalCache.AccessQueue.2
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.AbstractSequentialIterator
                public com.google.common.cache.ReferenceEntry<K, V> computeNext(com.google.common.cache.ReferenceEntry<K, V> previous) {
                    com.google.common.cache.ReferenceEntry<K, V> next = previous.getNextInAccessQueue();
                    if (next == com.google.common.cache.LocalCache.AccessQueue.this.head) {
                        return null;
                    }
                    return next;
                }
            };
        }
    }

    public void cleanUp() {
        for (com.google.common.cache.LocalCache.Segment<K, V> segment : this.segments) {
            segment.cleanUp();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        long sum = 0;
        com.google.common.cache.LocalCache.Segment<K, V>[] segments = this.segments;
        for (int i = 0; i < segments.length; i++) {
            if (segments[i].count != 0) {
                return false;
            }
            sum += segments[i].modCount;
        }
        if (sum == 0) {
            return true;
        }
        for (int i2 = 0; i2 < segments.length; i2++) {
            if (segments[i2].count != 0) {
                return false;
            }
            sum -= segments[i2].modCount;
        }
        return sum == 0;
    }

    long longSize() {
        com.google.common.cache.LocalCache.Segment<K, V>[] segments = this.segments;
        long sum = 0;
        for (com.google.common.cache.LocalCache.Segment<K, V> segment : segments) {
            sum += java.lang.Math.max(0, segment.count);
        }
        return sum;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return com.google.common.primitives.Ints.saturatedCast(longSize());
    }

    @Override // java.util.AbstractMap, java.util.Map
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public V get(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
        if (key == null) {
            return null;
        }
        int hash = hash(key);
        return segmentFor(hash).get(key, hash);
    }

    V get(K key, com.google.common.cache.CacheLoader<? super K, V> loader) throws java.util.concurrent.ExecutionException {
        int hash = hash(com.google.common.base.Preconditions.checkNotNull(key));
        return segmentFor(hash).get(key, hash, loader);
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public V getIfPresent(java.lang.Object key) {
        int hash = hash(com.google.common.base.Preconditions.checkNotNull(key));
        V value = segmentFor(hash).get(key, hash);
        if (value == null) {
            this.globalStatsCounter.recordMisses(1);
        } else {
            this.globalStatsCounter.recordHits(1);
        }
        return value;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public V getOrDefault(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key, @org.checkerframework.checker.nullness.compatqual.NullableDecl V defaultValue) {
        V result = get(key);
        return result != null ? result : defaultValue;
    }

    V getOrLoad(K key) throws java.util.concurrent.ExecutionException {
        return get(key, this.defaultLoader);
    }

    /* JADX WARN: Multi-variable type inference failed */
    com.google.common.collect.ImmutableMap<K, V> getAllPresent(java.lang.Iterable<?> keys) {
        int hits = 0;
        int misses = 0;
        java.util.LinkedHashMap linkedHashMapNewLinkedHashMap = com.google.common.collect.Maps.newLinkedHashMap();
        for (java.lang.Object key : keys) {
            V value = get(key);
            if (value == null) {
                misses++;
            } else {
                linkedHashMapNewLinkedHashMap.put(key, value);
                hits++;
            }
        }
        this.globalStatsCounter.recordHits(hits);
        this.globalStatsCounter.recordMisses(misses);
        return com.google.common.collect.ImmutableMap.copyOf((java.util.Map) linkedHashMapNewLinkedHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    com.google.common.collect.ImmutableMap<K, V> getAll(java.lang.Iterable<? extends K> keys) throws java.util.concurrent.ExecutionException {
        int hits = 0;
        int misses = 0;
        java.util.LinkedHashMap linkedHashMapNewLinkedHashMap = com.google.common.collect.Maps.newLinkedHashMap();
        java.util.LinkedHashSet linkedHashSetNewLinkedHashSet = com.google.common.collect.Sets.newLinkedHashSet();
        for (K key : keys) {
            java.lang.Object obj = get(key);
            if (!linkedHashMapNewLinkedHashMap.containsKey(key)) {
                linkedHashMapNewLinkedHashMap.put(key, obj);
                if (obj == null) {
                    misses++;
                    linkedHashSetNewLinkedHashSet.add(key);
                } else {
                    hits++;
                }
            }
        }
        try {
            if (!linkedHashSetNewLinkedHashSet.isEmpty()) {
                try {
                    java.util.Map<K, V> newEntries = loadAll(linkedHashSetNewLinkedHashSet, this.defaultLoader);
                    for (java.lang.Object obj2 : linkedHashSetNewLinkedHashSet) {
                        V value = newEntries.get(obj2);
                        if (value == null) {
                            java.lang.String strValueOf = java.lang.String.valueOf(obj2);
                            throw new com.google.common.cache.CacheLoader.InvalidCacheLoadException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 37).append("loadAll failed to return a value for ").append(strValueOf).toString());
                        }
                        linkedHashMapNewLinkedHashMap.put(obj2, value);
                    }
                } catch (com.google.common.cache.CacheLoader.UnsupportedLoadingOperationException e) {
                    for (java.lang.Object obj3 : linkedHashSetNewLinkedHashSet) {
                        misses--;
                        linkedHashMapNewLinkedHashMap.put(obj3, get(obj3, this.defaultLoader));
                    }
                }
            }
            return com.google.common.collect.ImmutableMap.copyOf((java.util.Map) linkedHashMapNewLinkedHashMap);
        } finally {
            this.globalStatsCounter.recordHits(hits);
            this.globalStatsCounter.recordMisses(misses);
        }
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    java.util.Map<K, V> loadAll(java.util.Set<? extends K> set, com.google.common.cache.CacheLoader<? super K, V> cacheLoader) throws java.util.concurrent.ExecutionException {
        com.google.common.base.Preconditions.checkNotNull(cacheLoader);
        com.google.common.base.Preconditions.checkNotNull(set);
        com.google.common.base.Stopwatch stopwatchCreateStarted = com.google.common.base.Stopwatch.createStarted();
        boolean z = false;
        try {
            try {
                try {
                    java.util.Map<? super K, V> mapLoadAll = cacheLoader.loadAll(set);
                    boolean z2 = true;
                    if (mapLoadAll == null) {
                        this.globalStatsCounter.recordLoadException(stopwatchCreateStarted.elapsed(java.util.concurrent.TimeUnit.NANOSECONDS));
                        java.lang.String strValueOf = java.lang.String.valueOf(cacheLoader);
                        throw new com.google.common.cache.CacheLoader.InvalidCacheLoadException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 31).append(strValueOf).append(" returned null map from loadAll").toString());
                    }
                    stopwatchCreateStarted.stop();
                    boolean z3 = false;
                    for (java.util.Map.Entry<K, V> entry : mapLoadAll.entrySet()) {
                        K key = entry.getKey();
                        V value = entry.getValue();
                        if (key == null || value == null) {
                            z3 = true;
                        } else {
                            put(key, value);
                        }
                    }
                    if (z3) {
                        this.globalStatsCounter.recordLoadException(stopwatchCreateStarted.elapsed(java.util.concurrent.TimeUnit.NANOSECONDS));
                        java.lang.String strValueOf2 = java.lang.String.valueOf(cacheLoader);
                        throw new com.google.common.cache.CacheLoader.InvalidCacheLoadException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf2).length() + 42).append(strValueOf2).append(" returned null keys or values from loadAll").toString());
                    }
                    this.globalStatsCounter.recordLoadSuccess(stopwatchCreateStarted.elapsed(java.util.concurrent.TimeUnit.NANOSECONDS));
                    return mapLoadAll;
                } catch (java.lang.RuntimeException e) {
                    throw new com.google.common.util.concurrent.UncheckedExecutionException(e);
                } catch (java.lang.Exception e2) {
                    throw new java.util.concurrent.ExecutionException(e2);
                }
            } catch (com.google.common.cache.CacheLoader.UnsupportedLoadingOperationException e3) {
                throw e3;
            } catch (java.lang.Error e4) {
                throw new com.google.common.util.concurrent.ExecutionError(e4);
            } catch (java.lang.InterruptedException e5) {
                java.lang.Thread.currentThread().interrupt();
                throw new java.util.concurrent.ExecutionException(e5);
            }
        } finally {
            if (!z) {
                this.globalStatsCounter.recordLoadException(stopwatchCreateStarted.elapsed(java.util.concurrent.TimeUnit.NANOSECONDS));
            }
        }
    }

    com.google.common.cache.ReferenceEntry<K, V> getEntry(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
        if (key == null) {
            return null;
        }
        int hash = hash(key);
        return segmentFor(hash).getEntry(key, hash);
    }

    void refresh(K key) {
        int hash = hash(com.google.common.base.Preconditions.checkNotNull(key));
        segmentFor(hash).refresh(key, hash, this.defaultLoader, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
        if (key == null) {
            return false;
        }
        int hash = hash(key);
        return segmentFor(hash).containsKey(key, hash);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
    
        r2 = r13.modCount;
        r9 = r9 + r2;
        r12 = r12 + 1;
        r5 = r16;
        r3 = r3;
     */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean containsValue(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = 0
            if (r1 != 0) goto L8
            return r2
        L8:
            com.google.common.base.Ticker r3 = r0.ticker
            long r3 = r3.read()
            com.google.common.cache.LocalCache$Segment<K, V>[] r5 = r0.segments
            r6 = -1
            r8 = 0
        L13:
            r9 = 3
            if (r8 >= r9) goto L80
            r9 = 0
            int r11 = r5.length
            r12 = r2
        L1a:
            if (r12 >= r11) goto L6e
            r13 = r5[r12]
            int r14 = r13.count
            java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ReferenceEntry<K, V>> r15 = r13.table
            r16 = 0
            r2 = r16
        L26:
            r16 = r5
            int r5 = r15.length()
            if (r2 >= r5) goto L5e
            java.lang.Object r5 = r15.get(r2)
            com.google.common.cache.ReferenceEntry r5 = (com.google.common.cache.ReferenceEntry) r5
        L34:
            if (r5 == 0) goto L55
            r17 = r11
            java.lang.Object r11 = r13.getLiveValue(r5, r3)
            if (r11 == 0) goto L4a
            r18 = r3
            com.google.common.base.Equivalence<java.lang.Object> r3 = r0.valueEquivalence
            boolean r3 = r3.equivalent(r1, r11)
            if (r3 == 0) goto L4c
            r3 = 1
            return r3
        L4a:
            r18 = r3
        L4c:
            com.google.common.cache.ReferenceEntry r5 = r5.getNext()
            r11 = r17
            r3 = r18
            goto L34
        L55:
            r18 = r3
            r17 = r11
            int r2 = r2 + 1
            r5 = r16
            goto L26
        L5e:
            r18 = r3
            r17 = r11
            int r2 = r13.modCount
            long r2 = (long) r2
            long r9 = r9 + r2
            int r12 = r12 + 1
            r5 = r16
            r3 = r18
            r2 = 0
            goto L1a
        L6e:
            r18 = r3
            r16 = r5
            int r2 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r2 != 0) goto L77
            goto L84
        L77:
            r6 = r9
            int r8 = r8 + 1
            r5 = r16
            r3 = r18
            r2 = 0
            goto L13
        L80:
            r18 = r3
            r16 = r5
        L84:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache.containsValue(java.lang.Object):boolean");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K key, V value) {
        com.google.common.base.Preconditions.checkNotNull(key);
        com.google.common.base.Preconditions.checkNotNull(value);
        int hash = hash(key);
        return segmentFor(hash).put(key, hash, value, false);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V putIfAbsent(K key, V value) {
        com.google.common.base.Preconditions.checkNotNull(key);
        com.google.common.base.Preconditions.checkNotNull(value);
        int hash = hash(key);
        return segmentFor(hash).put(key, hash, value, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(java.util.Map<? extends K, ? extends V> m) {
        for (java.util.Map.Entry<? extends K, ? extends V> e : m.entrySet()) {
            put(e.getKey(), e.getValue());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
        if (key == null) {
            return null;
        }
        int hash = hash(key);
        return segmentFor(hash).remove(key, hash);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object value) {
        if (key == null || value == null) {
            return false;
        }
        int hash = hash(key);
        return segmentFor(hash).remove(key, hash, value);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(K key, @org.checkerframework.checker.nullness.compatqual.NullableDecl V oldValue, V newValue) {
        com.google.common.base.Preconditions.checkNotNull(key);
        com.google.common.base.Preconditions.checkNotNull(newValue);
        if (oldValue == null) {
            return false;
        }
        int hash = hash(key);
        return segmentFor(hash).replace(key, hash, oldValue, newValue);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V replace(K key, V value) {
        com.google.common.base.Preconditions.checkNotNull(key);
        com.google.common.base.Preconditions.checkNotNull(value);
        int hash = hash(key);
        return segmentFor(hash).replace(key, hash, value);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        for (com.google.common.cache.LocalCache.Segment<K, V> segment : this.segments) {
            segment.clear();
        }
    }

    void invalidateAll(java.lang.Iterable<?> keys) {
        for (java.lang.Object key : keys) {
            remove(key);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public java.util.Set<K> keySet() {
        java.util.Set<K> ks = this.keySet;
        if (ks != null) {
            return ks;
        }
        com.google.common.cache.LocalCache.KeySet keySet = new com.google.common.cache.LocalCache.KeySet();
        this.keySet = keySet;
        return keySet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public java.util.Collection<V> values() {
        java.util.Collection<V> vs = this.values;
        if (vs != null) {
            return vs;
        }
        com.google.common.cache.LocalCache.Values values = new com.google.common.cache.LocalCache.Values();
        this.values = values;
        return values;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public java.util.Set<java.util.Map.Entry<K, V>> entrySet() {
        java.util.Set<java.util.Map.Entry<K, V>> es = this.entrySet;
        if (es != null) {
            return es;
        }
        com.google.common.cache.LocalCache.EntrySet entrySet = new com.google.common.cache.LocalCache.EntrySet();
        this.entrySet = entrySet;
        return entrySet;
    }

    abstract class HashIterator<T> implements java.util.Iterator<T> {

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        com.google.common.cache.LocalCache.Segment<K, V> currentSegment;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ReferenceEntry<K, V>> currentTable;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        com.google.common.cache.LocalCache<K, V>.WriteThroughEntry lastReturned;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        com.google.common.cache.ReferenceEntry<K, V> nextEntry;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        com.google.common.cache.LocalCache<K, V>.WriteThroughEntry nextExternal;
        int nextSegmentIndex;
        int nextTableIndex = -1;

        @Override // java.util.Iterator
        public abstract T next();

        HashIterator() {
            this.nextSegmentIndex = com.google.common.cache.LocalCache.this.segments.length - 1;
            advance();
        }

        final void advance() {
            this.nextExternal = null;
            if (nextInChain() || nextInTable()) {
                return;
            }
            while (this.nextSegmentIndex >= 0) {
                com.google.common.cache.LocalCache.Segment<K, V>[] segmentArr = com.google.common.cache.LocalCache.this.segments;
                int i = this.nextSegmentIndex;
                this.nextSegmentIndex = i - 1;
                com.google.common.cache.LocalCache.Segment<K, V> segment = segmentArr[i];
                this.currentSegment = segment;
                if (segment.count != 0) {
                    this.currentTable = this.currentSegment.table;
                    this.nextTableIndex = r0.length() - 1;
                    if (nextInTable()) {
                        return;
                    }
                }
            }
        }

        boolean nextInChain() {
            com.google.common.cache.ReferenceEntry<K, V> referenceEntry = this.nextEntry;
            if (referenceEntry == null) {
                return false;
            }
            while (true) {
                this.nextEntry = referenceEntry.getNext();
                com.google.common.cache.ReferenceEntry<K, V> referenceEntry2 = this.nextEntry;
                if (referenceEntry2 != null) {
                    if (!advanceTo(referenceEntry2)) {
                        referenceEntry = this.nextEntry;
                    } else {
                        return true;
                    }
                } else {
                    return false;
                }
            }
        }

        boolean nextInTable() {
            while (true) {
                int i = this.nextTableIndex;
                if (i >= 0) {
                    java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.cache.ReferenceEntry<K, V>> atomicReferenceArray = this.currentTable;
                    this.nextTableIndex = i - 1;
                    com.google.common.cache.ReferenceEntry<K, V> referenceEntry = atomicReferenceArray.get(i);
                    this.nextEntry = referenceEntry;
                    if (referenceEntry != null && (advanceTo(referenceEntry) || nextInChain())) {
                        return true;
                    }
                } else {
                    return false;
                }
            }
        }

        boolean advanceTo(com.google.common.cache.ReferenceEntry<K, V> entry) {
            com.google.common.cache.LocalCache.Segment<K, V> segment;
            try {
                long now = com.google.common.cache.LocalCache.this.ticker.read();
                K key = entry.getKey();
                java.lang.Object liveValue = com.google.common.cache.LocalCache.this.getLiveValue(entry, now);
                if (liveValue != null) {
                    this.nextExternal = new com.google.common.cache.LocalCache.WriteThroughEntry(key, liveValue);
                    return true;
                }
                return false;
            } finally {
                this.currentSegment.postReadCleanup();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.nextExternal != null;
        }

        com.google.common.cache.LocalCache<K, V>.WriteThroughEntry nextEntry() {
            com.google.common.cache.LocalCache<K, V>.WriteThroughEntry writeThroughEntry = this.nextExternal;
            if (writeThroughEntry == null) {
                throw new java.util.NoSuchElementException();
            }
            this.lastReturned = writeThroughEntry;
            advance();
            return this.lastReturned;
        }

        @Override // java.util.Iterator
        public void remove() {
            com.google.common.base.Preconditions.checkState(this.lastReturned != null);
            com.google.common.cache.LocalCache.this.remove(this.lastReturned.getKey());
            this.lastReturned = null;
        }
    }

    final class KeyIterator extends com.google.common.cache.LocalCache<K, V>.HashIterator<K> {
        KeyIterator(com.google.common.cache.LocalCache this$0) {
            super();
        }

        @Override // com.google.common.cache.LocalCache.HashIterator, java.util.Iterator
        public K next() {
            return nextEntry().getKey();
        }
    }

    final class ValueIterator extends com.google.common.cache.LocalCache<K, V>.HashIterator<V> {
        ValueIterator(com.google.common.cache.LocalCache this$0) {
            super();
        }

        @Override // com.google.common.cache.LocalCache.HashIterator, java.util.Iterator
        public V next() {
            return nextEntry().getValue();
        }
    }

    final class WriteThroughEntry implements java.util.Map.Entry<K, V> {
        final K key;
        V value;

        WriteThroughEntry(K key, V value) {
            this.key = key;
            this.value = value;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.value;
        }

        @Override // java.util.Map.Entry
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
            if (!(object instanceof java.util.Map.Entry)) {
                return false;
            }
            java.util.Map.Entry<?, ?> that = (java.util.Map.Entry) object;
            return this.key.equals(that.getKey()) && this.value.equals(that.getValue());
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.key.hashCode() ^ this.value.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = (V) com.google.common.cache.LocalCache.this.put(this.key, v);
            this.value = v;
            return v2;
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(getKey());
            java.lang.String strValueOf2 = java.lang.String.valueOf(getValue());
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 1 + java.lang.String.valueOf(strValueOf2).length()).append(strValueOf).append("=").append(strValueOf2).toString();
        }
    }

    final class EntryIterator extends com.google.common.cache.LocalCache<K, V>.HashIterator<java.util.Map.Entry<K, V>> {
        EntryIterator(com.google.common.cache.LocalCache this$0) {
            super();
        }

        @Override // com.google.common.cache.LocalCache.HashIterator, java.util.Iterator
        public java.util.Map.Entry<K, V> next() {
            return nextEntry();
        }
    }

    abstract class AbstractCacheSet<T> extends java.util.AbstractSet<T> {
        AbstractCacheSet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return com.google.common.cache.LocalCache.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return com.google.common.cache.LocalCache.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            com.google.common.cache.LocalCache.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public java.lang.Object[] toArray() {
            return com.google.common.cache.LocalCache.toArrayList(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public <E> E[] toArray(E[] eArr) {
            return (E[]) com.google.common.cache.LocalCache.toArrayList(this).toArray(eArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> java.util.ArrayList<E> toArrayList(java.util.Collection<E> c) {
        java.util.ArrayList<E> result = new java.util.ArrayList<>(c.size());
        com.google.common.collect.Iterators.addAll(result, c.iterator());
        return result;
    }

    final class KeySet extends com.google.common.cache.LocalCache<K, V>.AbstractCacheSet<K> {
        KeySet() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public java.util.Iterator<K> iterator() {
            return new com.google.common.cache.LocalCache.KeyIterator(com.google.common.cache.LocalCache.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(java.lang.Object o) {
            return com.google.common.cache.LocalCache.this.containsKey(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(java.lang.Object o) {
            return com.google.common.cache.LocalCache.this.remove(o) != null;
        }
    }

    final class Values extends java.util.AbstractCollection<V> {
        Values() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return com.google.common.cache.LocalCache.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return com.google.common.cache.LocalCache.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            com.google.common.cache.LocalCache.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public java.util.Iterator<V> iterator() {
            return new com.google.common.cache.LocalCache.ValueIterator(com.google.common.cache.LocalCache.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(java.lang.Object o) {
            return com.google.common.cache.LocalCache.this.containsValue(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public java.lang.Object[] toArray() {
            return com.google.common.cache.LocalCache.toArrayList(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <E> E[] toArray(E[] eArr) {
            return (E[]) com.google.common.cache.LocalCache.toArrayList(this).toArray(eArr);
        }
    }

    final class EntrySet extends com.google.common.cache.LocalCache<K, V>.AbstractCacheSet<java.util.Map.Entry<K, V>> {
        EntrySet() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public java.util.Iterator<java.util.Map.Entry<K, V>> iterator() {
            return new com.google.common.cache.LocalCache.EntryIterator(com.google.common.cache.LocalCache.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(java.lang.Object o) {
            java.util.Map.Entry<?, ?> e;
            java.lang.Object key;
            java.lang.Object obj;
            return (o instanceof java.util.Map.Entry) && (key = (e = (java.util.Map.Entry) o).getKey()) != null && (obj = com.google.common.cache.LocalCache.this.get(key)) != null && com.google.common.cache.LocalCache.this.valueEquivalence.equivalent(e.getValue(), obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(java.lang.Object o) {
            java.util.Map.Entry<?, ?> e;
            java.lang.Object key;
            return (o instanceof java.util.Map.Entry) && (key = (e = (java.util.Map.Entry) o).getKey()) != null && com.google.common.cache.LocalCache.this.remove(key, e.getValue());
        }
    }

    static class ManualSerializationProxy<K, V> extends com.google.common.cache.ForwardingCache<K, V> implements java.io.Serializable {
        private static final long serialVersionUID = 1;
        final int concurrencyLevel;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        transient com.google.common.cache.Cache<K, V> delegate;
        final long expireAfterAccessNanos;
        final long expireAfterWriteNanos;
        final com.google.common.base.Equivalence<java.lang.Object> keyEquivalence;
        final com.google.common.cache.LocalCache.Strength keyStrength;
        final com.google.common.cache.CacheLoader<? super K, V> loader;
        final long maxWeight;
        final com.google.common.cache.RemovalListener<? super K, ? super V> removalListener;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        final com.google.common.base.Ticker ticker;
        final com.google.common.base.Equivalence<java.lang.Object> valueEquivalence;
        final com.google.common.cache.LocalCache.Strength valueStrength;
        final com.google.common.cache.Weigher<K, V> weigher;

        ManualSerializationProxy(com.google.common.cache.LocalCache<K, V> cache) {
            this(cache.keyStrength, cache.valueStrength, cache.keyEquivalence, cache.valueEquivalence, cache.expireAfterWriteNanos, cache.expireAfterAccessNanos, cache.maxWeight, cache.weigher, cache.concurrencyLevel, cache.removalListener, cache.ticker, cache.defaultLoader);
        }

        private ManualSerializationProxy(com.google.common.cache.LocalCache.Strength keyStrength, com.google.common.cache.LocalCache.Strength valueStrength, com.google.common.base.Equivalence<java.lang.Object> keyEquivalence, com.google.common.base.Equivalence<java.lang.Object> valueEquivalence, long expireAfterWriteNanos, long expireAfterAccessNanos, long maxWeight, com.google.common.cache.Weigher<K, V> weigher, int concurrencyLevel, com.google.common.cache.RemovalListener<? super K, ? super V> removalListener, com.google.common.base.Ticker ticker, com.google.common.cache.CacheLoader<? super K, V> loader) {
            this.keyStrength = keyStrength;
            this.valueStrength = valueStrength;
            this.keyEquivalence = keyEquivalence;
            this.valueEquivalence = valueEquivalence;
            this.expireAfterWriteNanos = expireAfterWriteNanos;
            this.expireAfterAccessNanos = expireAfterAccessNanos;
            this.maxWeight = maxWeight;
            this.weigher = weigher;
            this.concurrencyLevel = concurrencyLevel;
            this.removalListener = removalListener;
            this.ticker = (ticker == com.google.common.base.Ticker.systemTicker() || ticker == com.google.common.cache.CacheBuilder.NULL_TICKER) ? null : ticker;
            this.loader = loader;
        }

        com.google.common.cache.CacheBuilder<K, V> recreateCacheBuilder() {
            com.google.common.cache.CacheBuilder<K, V> cacheBuilder = (com.google.common.cache.CacheBuilder<K, V>) com.google.common.cache.CacheBuilder.newBuilder().setKeyStrength(this.keyStrength).setValueStrength(this.valueStrength).keyEquivalence(this.keyEquivalence).valueEquivalence(this.valueEquivalence).concurrencyLevel(this.concurrencyLevel).removalListener(this.removalListener);
            cacheBuilder.strictParsing = false;
            long j = this.expireAfterWriteNanos;
            if (j > 0) {
                cacheBuilder.expireAfterWrite(j, java.util.concurrent.TimeUnit.NANOSECONDS);
            }
            long j2 = this.expireAfterAccessNanos;
            if (j2 > 0) {
                cacheBuilder.expireAfterAccess(j2, java.util.concurrent.TimeUnit.NANOSECONDS);
            }
            if (this.weigher != com.google.common.cache.CacheBuilder.OneWeigher.INSTANCE) {
                cacheBuilder.weigher(this.weigher);
                long j3 = this.maxWeight;
                if (j3 != -1) {
                    cacheBuilder.maximumWeight(j3);
                }
            } else {
                long j4 = this.maxWeight;
                if (j4 != -1) {
                    cacheBuilder.maximumSize(j4);
                }
            }
            com.google.common.base.Ticker ticker = this.ticker;
            if (ticker != null) {
                cacheBuilder.ticker(ticker);
            }
            return cacheBuilder;
        }

        private void readObject(java.io.ObjectInputStream objectInputStream) throws java.lang.ClassNotFoundException, java.io.IOException {
            objectInputStream.defaultReadObject();
            this.delegate = (com.google.common.cache.Cache<K, V>) recreateCacheBuilder().build();
        }

        private java.lang.Object readResolve() {
            return this.delegate;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.cache.ForwardingCache, com.google.common.collect.ForwardingObject
        public com.google.common.cache.Cache<K, V> delegate() {
            return this.delegate;
        }
    }

    static final class LoadingSerializationProxy<K, V> extends com.google.common.cache.LocalCache.ManualSerializationProxy<K, V> implements com.google.common.cache.LoadingCache<K, V>, java.io.Serializable {
        private static final long serialVersionUID = 1;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        transient com.google.common.cache.LoadingCache<K, V> autoDelegate;

        LoadingSerializationProxy(com.google.common.cache.LocalCache<K, V> cache) {
            super(cache);
        }

        private void readObject(java.io.ObjectInputStream objectInputStream) throws java.lang.ClassNotFoundException, java.io.IOException {
            objectInputStream.defaultReadObject();
            this.autoDelegate = (com.google.common.cache.LoadingCache<K, V>) recreateCacheBuilder().build(this.loader);
        }

        @Override // com.google.common.cache.LoadingCache
        public V get(K key) throws java.util.concurrent.ExecutionException {
            return this.autoDelegate.get(key);
        }

        @Override // com.google.common.cache.LoadingCache
        public V getUnchecked(K key) {
            return this.autoDelegate.getUnchecked(key);
        }

        @Override // com.google.common.cache.LoadingCache
        public com.google.common.collect.ImmutableMap<K, V> getAll(java.lang.Iterable<? extends K> keys) throws java.util.concurrent.ExecutionException {
            return this.autoDelegate.getAll(keys);
        }

        @Override // com.google.common.cache.LoadingCache, com.google.common.base.Function
        public final V apply(K key) {
            return this.autoDelegate.apply(key);
        }

        @Override // com.google.common.cache.LoadingCache
        public void refresh(K key) {
            this.autoDelegate.refresh(key);
        }

        private java.lang.Object readResolve() {
            return this.autoDelegate;
        }
    }

    static class LocalManualCache<K, V> implements com.google.common.cache.Cache<K, V>, java.io.Serializable {
        private static final long serialVersionUID = 1;
        final com.google.common.cache.LocalCache<K, V> localCache;

        LocalManualCache(com.google.common.cache.CacheBuilder<? super K, ? super V> builder) {
            this(new com.google.common.cache.LocalCache(builder, null));
        }

        private LocalManualCache(com.google.common.cache.LocalCache<K, V> localCache) {
            this.localCache = localCache;
        }

        @Override // com.google.common.cache.Cache
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        public V getIfPresent(java.lang.Object key) {
            return this.localCache.getIfPresent(key);
        }

        @Override // com.google.common.cache.Cache
        public V get(K key, final java.util.concurrent.Callable<? extends V> valueLoader) throws java.util.concurrent.ExecutionException {
            com.google.common.base.Preconditions.checkNotNull(valueLoader);
            return this.localCache.get(key, new com.google.common.cache.CacheLoader<java.lang.Object, V>(this) { // from class: com.google.common.cache.LocalCache.LocalManualCache.1
                @Override // com.google.common.cache.CacheLoader
                public V load(java.lang.Object obj) throws java.lang.Exception {
                    return (V) valueLoader.call();
                }
            });
        }

        @Override // com.google.common.cache.Cache
        public com.google.common.collect.ImmutableMap<K, V> getAllPresent(java.lang.Iterable<?> keys) {
            return this.localCache.getAllPresent(keys);
        }

        @Override // com.google.common.cache.Cache
        public void put(K key, V value) {
            this.localCache.put(key, value);
        }

        @Override // com.google.common.cache.Cache
        public void putAll(java.util.Map<? extends K, ? extends V> m) {
            this.localCache.putAll(m);
        }

        @Override // com.google.common.cache.Cache
        public void invalidate(java.lang.Object key) {
            com.google.common.base.Preconditions.checkNotNull(key);
            this.localCache.remove(key);
        }

        @Override // com.google.common.cache.Cache
        public void invalidateAll(java.lang.Iterable<?> keys) {
            this.localCache.invalidateAll(keys);
        }

        @Override // com.google.common.cache.Cache
        public void invalidateAll() {
            this.localCache.clear();
        }

        @Override // com.google.common.cache.Cache
        public long size() {
            return this.localCache.longSize();
        }

        @Override // com.google.common.cache.Cache
        public java.util.concurrent.ConcurrentMap<K, V> asMap() {
            return this.localCache;
        }

        @Override // com.google.common.cache.Cache
        public com.google.common.cache.CacheStats stats() {
            com.google.common.cache.AbstractCache.SimpleStatsCounter aggregator = new com.google.common.cache.AbstractCache.SimpleStatsCounter();
            aggregator.incrementBy(this.localCache.globalStatsCounter);
            for (com.google.common.cache.LocalCache.Segment<K, V> segment : this.localCache.segments) {
                aggregator.incrementBy(segment.statsCounter);
            }
            return aggregator.snapshot();
        }

        @Override // com.google.common.cache.Cache
        public void cleanUp() {
            this.localCache.cleanUp();
        }

        java.lang.Object writeReplace() {
            return new com.google.common.cache.LocalCache.ManualSerializationProxy(this.localCache);
        }
    }

    static class LocalLoadingCache<K, V> extends com.google.common.cache.LocalCache.LocalManualCache<K, V> implements com.google.common.cache.LoadingCache<K, V> {
        private static final long serialVersionUID = 1;

        LocalLoadingCache(com.google.common.cache.CacheBuilder<? super K, ? super V> builder, com.google.common.cache.CacheLoader<? super K, V> loader) {
            super();
        }

        @Override // com.google.common.cache.LoadingCache
        public V get(K key) throws java.util.concurrent.ExecutionException {
            return this.localCache.getOrLoad(key);
        }

        @Override // com.google.common.cache.LoadingCache
        public V getUnchecked(K key) {
            try {
                return get(key);
            } catch (java.util.concurrent.ExecutionException e) {
                throw new com.google.common.util.concurrent.UncheckedExecutionException(e.getCause());
            }
        }

        @Override // com.google.common.cache.LoadingCache
        public com.google.common.collect.ImmutableMap<K, V> getAll(java.lang.Iterable<? extends K> keys) throws java.util.concurrent.ExecutionException {
            return this.localCache.getAll(keys);
        }

        @Override // com.google.common.cache.LoadingCache
        public void refresh(K key) {
            this.localCache.refresh(key);
        }

        @Override // com.google.common.cache.LoadingCache, com.google.common.base.Function
        public final V apply(K key) {
            return getUnchecked(key);
        }

        @Override // com.google.common.cache.LocalCache.LocalManualCache
        java.lang.Object writeReplace() {
            return new com.google.common.cache.LocalCache.LoadingSerializationProxy(this.localCache);
        }
    }
}
