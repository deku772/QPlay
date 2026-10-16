package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class MapMakerInternalMap<K, V, E extends com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, E>, S extends com.google.common.collect.MapMakerInternalMap.Segment<K, V, E, S>> extends java.util.AbstractMap<K, V> implements java.util.concurrent.ConcurrentMap<K, V>, java.io.Serializable {
    static final long CLEANUP_EXECUTOR_DELAY_SECS = 60;
    static final int CONTAINS_VALUE_RETRIES = 3;
    static final int DRAIN_MAX = 16;
    static final int DRAIN_THRESHOLD = 63;
    static final int MAXIMUM_CAPACITY = 1073741824;
    static final int MAX_SEGMENTS = 65536;
    static final com.google.common.collect.MapMakerInternalMap.WeakValueReference<java.lang.Object, java.lang.Object, com.google.common.collect.MapMakerInternalMap.DummyInternalEntry> UNSET_WEAK_VALUE_REFERENCE = new com.google.common.collect.MapMakerInternalMap.WeakValueReference<java.lang.Object, java.lang.Object, com.google.common.collect.MapMakerInternalMap.DummyInternalEntry>() { // from class: com.google.common.collect.MapMakerInternalMap.1
        @Override // com.google.common.collect.MapMakerInternalMap.WeakValueReference
        public com.google.common.collect.MapMakerInternalMap.DummyInternalEntry getEntry() {
            return null;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.WeakValueReference
        public void clear() {
        }

        @Override // com.google.common.collect.MapMakerInternalMap.WeakValueReference
        public java.lang.Object get() {
            return null;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.WeakValueReference
        public com.google.common.collect.MapMakerInternalMap.WeakValueReference<java.lang.Object, java.lang.Object, com.google.common.collect.MapMakerInternalMap.DummyInternalEntry> copyFor(java.lang.ref.ReferenceQueue<java.lang.Object> queue, com.google.common.collect.MapMakerInternalMap.DummyInternalEntry entry) {
            return this;
        }
    };
    private static final long serialVersionUID = 5;
    final int concurrencyLevel;
    final transient com.google.common.collect.MapMakerInternalMap.InternalEntryHelper<K, V, E, S> entryHelper;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    transient java.util.Set<java.util.Map.Entry<K, V>> entrySet;
    final com.google.common.base.Equivalence<java.lang.Object> keyEquivalence;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    transient java.util.Set<K> keySet;
    final transient int segmentMask;
    final transient int segmentShift;
    final transient com.google.common.collect.MapMakerInternalMap.Segment<K, V, E, S>[] segments;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    transient java.util.Collection<V> values;

    interface InternalEntry<K, V, E extends com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, E>> {
        int getHash();

        K getKey();

        E getNext();

        V getValue();
    }

    interface InternalEntryHelper<K, V, E extends com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, E>, S extends com.google.common.collect.MapMakerInternalMap.Segment<K, V, E, S>> {
        E copy(S s, E e, @org.checkerframework.checker.nullness.compatqual.NullableDecl E e2);

        com.google.common.collect.MapMakerInternalMap.Strength keyStrength();

        E newEntry(S s, K k, int i, @org.checkerframework.checker.nullness.compatqual.NullableDecl E e);

        S newSegment(com.google.common.collect.MapMakerInternalMap<K, V, E, S> mapMakerInternalMap, int i, int i2);

        void setValue(S s, E e, V v);

        com.google.common.collect.MapMakerInternalMap.Strength valueStrength();
    }

    enum Strength {
        STRONG { // from class: com.google.common.collect.MapMakerInternalMap.Strength.1
            @Override // com.google.common.collect.MapMakerInternalMap.Strength
            com.google.common.base.Equivalence<java.lang.Object> defaultEquivalence() {
                return com.google.common.base.Equivalence.equals();
            }
        },
        WEAK { // from class: com.google.common.collect.MapMakerInternalMap.Strength.2
            @Override // com.google.common.collect.MapMakerInternalMap.Strength
            com.google.common.base.Equivalence<java.lang.Object> defaultEquivalence() {
                return com.google.common.base.Equivalence.identity();
            }
        };

        abstract com.google.common.base.Equivalence<java.lang.Object> defaultEquivalence();
    }

    interface StrongValueEntry<K, V, E extends com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, E>> extends com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, E> {
    }

    interface WeakValueEntry<K, V, E extends com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, E>> extends com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, E> {
        void clearValue();

        com.google.common.collect.MapMakerInternalMap.WeakValueReference<K, V, E> getValueReference();
    }

    interface WeakValueReference<K, V, E extends com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, E>> {
        void clear();

        com.google.common.collect.MapMakerInternalMap.WeakValueReference<K, V, E> copyFor(java.lang.ref.ReferenceQueue<V> referenceQueue, E e);

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        V get();

        E getEntry();
    }

    private MapMakerInternalMap(com.google.common.collect.MapMaker builder, com.google.common.collect.MapMakerInternalMap.InternalEntryHelper<K, V, E, S> entryHelper) {
        this.concurrencyLevel = java.lang.Math.min(builder.getConcurrencyLevel(), 65536);
        this.keyEquivalence = builder.getKeyEquivalence();
        this.entryHelper = entryHelper;
        int initialCapacity = java.lang.Math.min(builder.getInitialCapacity(), 1073741824);
        int segmentShift = 0;
        int segmentCount = 1;
        while (segmentCount < this.concurrencyLevel) {
            segmentShift++;
            segmentCount <<= 1;
        }
        this.segmentShift = 32 - segmentShift;
        this.segmentMask = segmentCount - 1;
        this.segments = newSegmentArray(segmentCount);
        int segmentCapacity = initialCapacity / segmentCount;
        int segmentSize = 1;
        while (segmentSize < (segmentCapacity * segmentCount < initialCapacity ? segmentCapacity + 1 : segmentCapacity)) {
            segmentSize <<= 1;
        }
        int i = 0;
        while (true) {
            com.google.common.collect.MapMakerInternalMap.Segment<K, V, E, S>[] segmentArr = this.segments;
            if (i < segmentArr.length) {
                segmentArr[i] = createSegment(segmentSize, -1);
                i++;
            } else {
                return;
            }
        }
    }

    static <K, V> com.google.common.collect.MapMakerInternalMap<K, V, ? extends com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, ?>, ?> create(com.google.common.collect.MapMaker builder) {
        if (builder.getKeyStrength() == com.google.common.collect.MapMakerInternalMap.Strength.STRONG && builder.getValueStrength() == com.google.common.collect.MapMakerInternalMap.Strength.STRONG) {
            return new com.google.common.collect.MapMakerInternalMap<>(builder, com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueEntry.Helper.instance());
        }
        if (builder.getKeyStrength() == com.google.common.collect.MapMakerInternalMap.Strength.STRONG && builder.getValueStrength() == com.google.common.collect.MapMakerInternalMap.Strength.WEAK) {
            return new com.google.common.collect.MapMakerInternalMap<>(builder, com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry.Helper.instance());
        }
        if (builder.getKeyStrength() == com.google.common.collect.MapMakerInternalMap.Strength.WEAK && builder.getValueStrength() == com.google.common.collect.MapMakerInternalMap.Strength.STRONG) {
            return new com.google.common.collect.MapMakerInternalMap<>(builder, com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueEntry.Helper.instance());
        }
        if (builder.getKeyStrength() == com.google.common.collect.MapMakerInternalMap.Strength.WEAK && builder.getValueStrength() == com.google.common.collect.MapMakerInternalMap.Strength.WEAK) {
            return new com.google.common.collect.MapMakerInternalMap<>(builder, com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry.Helper.instance());
        }
        throw new java.lang.AssertionError();
    }

    static <K> com.google.common.collect.MapMakerInternalMap<K, com.google.common.collect.MapMaker.Dummy, ? extends com.google.common.collect.MapMakerInternalMap.InternalEntry<K, com.google.common.collect.MapMaker.Dummy, ?>, ?> createWithDummyValues(com.google.common.collect.MapMaker builder) {
        if (builder.getKeyStrength() == com.google.common.collect.MapMakerInternalMap.Strength.STRONG && builder.getValueStrength() == com.google.common.collect.MapMakerInternalMap.Strength.STRONG) {
            return new com.google.common.collect.MapMakerInternalMap<>(builder, com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueEntry.Helper.instance());
        }
        if (builder.getKeyStrength() == com.google.common.collect.MapMakerInternalMap.Strength.WEAK && builder.getValueStrength() == com.google.common.collect.MapMakerInternalMap.Strength.STRONG) {
            return new com.google.common.collect.MapMakerInternalMap<>(builder, com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueEntry.Helper.instance());
        }
        if (builder.getValueStrength() == com.google.common.collect.MapMakerInternalMap.Strength.WEAK) {
            throw new java.lang.IllegalArgumentException("Map cannot have both weak and dummy values");
        }
        throw new java.lang.AssertionError();
    }

    static abstract class AbstractStrongKeyEntry<K, V, E extends com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, E>> implements com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, E> {
        final int hash;
        final K key;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        final E next;

        AbstractStrongKeyEntry(K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl E next) {
            this.key = key;
            this.hash = hash;
            this.next = next;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public K getKey() {
            return this.key;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public int getHash() {
            return this.hash;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public E getNext() {
            return this.next;
        }
    }

    static <K, V, E extends com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, E>> com.google.common.collect.MapMakerInternalMap.WeakValueReference<K, V, E> unsetWeakValueReference() {
        return (com.google.common.collect.MapMakerInternalMap.WeakValueReference<K, V, E>) UNSET_WEAK_VALUE_REFERENCE;
    }

    static final class StrongKeyStrongValueEntry<K, V> extends com.google.common.collect.MapMakerInternalMap.AbstractStrongKeyEntry<K, V, com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueEntry<K, V>> implements com.google.common.collect.MapMakerInternalMap.StrongValueEntry<K, V, com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueEntry<K, V>> {

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        private volatile V value;

        StrongKeyStrongValueEntry(K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueEntry<K, V> next) {
            super(key, hash, next);
            this.value = null;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        public V getValue() {
            return this.value;
        }

        void setValue(V value) {
            this.value = value;
        }

        com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueEntry<K, V> copy(com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueEntry<K, V> newNext) {
            com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueEntry<K, V> newEntry = new com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueEntry<>(this.key, this.hash, newNext);
            newEntry.value = this.value;
            return newEntry;
        }

        static final class Helper<K, V> implements com.google.common.collect.MapMakerInternalMap.InternalEntryHelper<K, V, com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueEntry<K, V>, com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueSegment<K, V>> {
            private static final com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueEntry.Helper<?, ?> INSTANCE = new com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueEntry.Helper<>();

            Helper() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ com.google.common.collect.MapMakerInternalMap.InternalEntry newEntry(com.google.common.collect.MapMakerInternalMap.Segment segment, java.lang.Object obj, int i, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.MapMakerInternalMap.InternalEntry internalEntry) {
                return newEntry((com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueSegment<com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueSegment<K, V>, V>) segment, (com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueSegment<K, V>) obj, i, (com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueEntry<com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueSegment<K, V>, V>) internalEntry);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ void setValue(com.google.common.collect.MapMakerInternalMap.Segment segment, com.google.common.collect.MapMakerInternalMap.InternalEntry internalEntry, java.lang.Object obj) {
                setValue((com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueSegment<K, com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueEntry<K, V>>) segment, (com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueEntry<K, com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueEntry<K, V>>) internalEntry, (com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueEntry<K, V>) obj);
            }

            static <K, V> com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueEntry.Helper<K, V> instance() {
                return (com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueEntry.Helper<K, V>) INSTANCE;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public com.google.common.collect.MapMakerInternalMap.Strength keyStrength() {
                return com.google.common.collect.MapMakerInternalMap.Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public com.google.common.collect.MapMakerInternalMap.Strength valueStrength() {
                return com.google.common.collect.MapMakerInternalMap.Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueSegment<K, V> newSegment(com.google.common.collect.MapMakerInternalMap<K, V, com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueEntry<K, V>, com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueSegment<K, V>> map, int initialCapacity, int maxSegmentSize) {
                return new com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueSegment<>(map, initialCapacity, maxSegmentSize);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueEntry<K, V> copy(com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueSegment<K, V> segment, com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueEntry<K, V> entry, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueEntry<K, V> newNext) {
                return entry.copy(newNext);
            }

            public void setValue(com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueSegment<K, V> segment, com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueEntry<K, V> entry, V value) {
                entry.setValue(value);
            }

            public com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueEntry<K, V> newEntry(com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueSegment<K, V> segment, K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueEntry<K, V> next) {
                return new com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueEntry<>(key, hash, next);
            }
        }
    }

    static final class StrongKeyWeakValueEntry<K, V> extends com.google.common.collect.MapMakerInternalMap.AbstractStrongKeyEntry<K, V, com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<K, V>> implements com.google.common.collect.MapMakerInternalMap.WeakValueEntry<K, V, com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<K, V>> {
        private volatile com.google.common.collect.MapMakerInternalMap.WeakValueReference<K, V, com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<K, V>> valueReference;

        StrongKeyWeakValueEntry(K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<K, V> next) {
            super(key, hash, next);
            this.valueReference = com.google.common.collect.MapMakerInternalMap.unsetWeakValueReference();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public V getValue() {
            return this.valueReference.get();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.WeakValueEntry
        public void clearValue() {
            this.valueReference.clear();
        }

        void setValue(V value, java.lang.ref.ReferenceQueue<V> queueForValues) {
            com.google.common.collect.MapMakerInternalMap.WeakValueReference<K, V, com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<K, V>> previous = this.valueReference;
            this.valueReference = new com.google.common.collect.MapMakerInternalMap.WeakValueReferenceImpl(queueForValues, value, this);
            previous.clear();
        }

        com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<K, V> copy(java.lang.ref.ReferenceQueue<V> referenceQueue, com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<K, V> strongKeyWeakValueEntry) {
            com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<K, V> strongKeyWeakValueEntry2 = new com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<>(this.key, this.hash, strongKeyWeakValueEntry);
            strongKeyWeakValueEntry2.valueReference = this.valueReference.copyFor(referenceQueue, strongKeyWeakValueEntry2);
            return strongKeyWeakValueEntry2;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.WeakValueEntry
        public com.google.common.collect.MapMakerInternalMap.WeakValueReference<K, V, com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<K, V>> getValueReference() {
            return this.valueReference;
        }

        static final class Helper<K, V> implements com.google.common.collect.MapMakerInternalMap.InternalEntryHelper<K, V, com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<K, V>, com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueSegment<K, V>> {
            private static final com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry.Helper<?, ?> INSTANCE = new com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry.Helper<>();

            Helper() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ com.google.common.collect.MapMakerInternalMap.InternalEntry newEntry(com.google.common.collect.MapMakerInternalMap.Segment segment, java.lang.Object obj, int i, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.MapMakerInternalMap.InternalEntry internalEntry) {
                return newEntry((com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueSegment<com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueSegment<K, V>, V>) segment, (com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueSegment<K, V>) obj, i, (com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueSegment<K, V>, V>) internalEntry);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ void setValue(com.google.common.collect.MapMakerInternalMap.Segment segment, com.google.common.collect.MapMakerInternalMap.InternalEntry internalEntry, java.lang.Object obj) {
                setValue((com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueSegment<K, com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<K, V>>) segment, (com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<K, com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<K, V>>) internalEntry, (com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<K, V>) obj);
            }

            static <K, V> com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry.Helper<K, V> instance() {
                return (com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry.Helper<K, V>) INSTANCE;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public com.google.common.collect.MapMakerInternalMap.Strength keyStrength() {
                return com.google.common.collect.MapMakerInternalMap.Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public com.google.common.collect.MapMakerInternalMap.Strength valueStrength() {
                return com.google.common.collect.MapMakerInternalMap.Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueSegment<K, V> newSegment(com.google.common.collect.MapMakerInternalMap<K, V, com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<K, V>, com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueSegment<K, V>> map, int initialCapacity, int maxSegmentSize) {
                return new com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueSegment<>(map, initialCapacity, maxSegmentSize);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<K, V> copy(com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueSegment<K, V> segment, com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<K, V> entry, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<K, V> newNext) {
                if (com.google.common.collect.MapMakerInternalMap.Segment.isCollected(entry)) {
                    return null;
                }
                return entry.copy(((com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueSegment) segment).queueForValues, newNext);
            }

            public void setValue(com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueSegment<K, V> segment, com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<K, V> entry, V value) {
                entry.setValue(value, ((com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueSegment) segment).queueForValues);
            }

            public com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<K, V> newEntry(com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueSegment<K, V> segment, K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<K, V> next) {
                return new com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<>(key, hash, next);
            }
        }
    }

    static final class StrongKeyDummyValueEntry<K> extends com.google.common.collect.MapMakerInternalMap.AbstractStrongKeyEntry<K, com.google.common.collect.MapMaker.Dummy, com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueEntry<K>> implements com.google.common.collect.MapMakerInternalMap.StrongValueEntry<K, com.google.common.collect.MapMaker.Dummy, com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueEntry<K>> {
        StrongKeyDummyValueEntry(K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueEntry<K> next) {
            super(key, hash, next);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public com.google.common.collect.MapMaker.Dummy getValue() {
            return com.google.common.collect.MapMaker.Dummy.VALUE;
        }

        void setValue(com.google.common.collect.MapMaker.Dummy value) {
        }

        com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueEntry<K> copy(com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueEntry<K> newNext) {
            return new com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueEntry<>(this.key, this.hash, newNext);
        }

        static final class Helper<K> implements com.google.common.collect.MapMakerInternalMap.InternalEntryHelper<K, com.google.common.collect.MapMaker.Dummy, com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueEntry<K>, com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueSegment<K>> {
            private static final com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueEntry.Helper<?> INSTANCE = new com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueEntry.Helper<>();

            Helper() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ com.google.common.collect.MapMakerInternalMap.InternalEntry newEntry(com.google.common.collect.MapMakerInternalMap.Segment segment, java.lang.Object obj, int i, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.MapMakerInternalMap.InternalEntry internalEntry) {
                return newEntry((com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueSegment<com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueSegment<K>>) segment, (com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueSegment<K>) obj, i, (com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueEntry<com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueSegment<K>>) internalEntry);
            }

            static <K> com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueEntry.Helper<K> instance() {
                return (com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueEntry.Helper<K>) INSTANCE;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public com.google.common.collect.MapMakerInternalMap.Strength keyStrength() {
                return com.google.common.collect.MapMakerInternalMap.Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public com.google.common.collect.MapMakerInternalMap.Strength valueStrength() {
                return com.google.common.collect.MapMakerInternalMap.Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueSegment<K> newSegment(com.google.common.collect.MapMakerInternalMap<K, com.google.common.collect.MapMaker.Dummy, com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueEntry<K>, com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueSegment<K>> map, int initialCapacity, int maxSegmentSize) {
                return new com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueSegment<>(map, initialCapacity, maxSegmentSize);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueEntry<K> copy(com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueSegment<K> segment, com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueEntry<K> entry, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueEntry<K> newNext) {
                return entry.copy(newNext);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public void setValue(com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueSegment<K> segment, com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueEntry<K> entry, com.google.common.collect.MapMaker.Dummy value) {
            }

            public com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueEntry<K> newEntry(com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueSegment<K> segment, K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueEntry<K> next) {
                return new com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueEntry<>(key, hash, next);
            }
        }
    }

    static abstract class AbstractWeakKeyEntry<K, V, E extends com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, E>> extends java.lang.ref.WeakReference<K> implements com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, E> {
        final int hash;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        final E next;

        AbstractWeakKeyEntry(java.lang.ref.ReferenceQueue<K> queue, K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl E next) {
            super(key, queue);
            this.hash = hash;
            this.next = next;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public K getKey() {
            return (K) get();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public int getHash() {
            return this.hash;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public E getNext() {
            return this.next;
        }
    }

    static final class WeakKeyDummyValueEntry<K> extends com.google.common.collect.MapMakerInternalMap.AbstractWeakKeyEntry<K, com.google.common.collect.MapMaker.Dummy, com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueEntry<K>> implements com.google.common.collect.MapMakerInternalMap.StrongValueEntry<K, com.google.common.collect.MapMaker.Dummy, com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueEntry<K>> {
        WeakKeyDummyValueEntry(java.lang.ref.ReferenceQueue<K> queue, K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueEntry<K> next) {
            super(queue, key, hash, next);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public com.google.common.collect.MapMaker.Dummy getValue() {
            return com.google.common.collect.MapMaker.Dummy.VALUE;
        }

        void setValue(com.google.common.collect.MapMaker.Dummy value) {
        }

        com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueEntry<K> copy(java.lang.ref.ReferenceQueue<K> queueForKeys, com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueEntry<K> newNext) {
            return new com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueEntry<>(queueForKeys, getKey(), this.hash, newNext);
        }

        static final class Helper<K> implements com.google.common.collect.MapMakerInternalMap.InternalEntryHelper<K, com.google.common.collect.MapMaker.Dummy, com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueEntry<K>, com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueSegment<K>> {
            private static final com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueEntry.Helper<?> INSTANCE = new com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueEntry.Helper<>();

            Helper() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ com.google.common.collect.MapMakerInternalMap.InternalEntry newEntry(com.google.common.collect.MapMakerInternalMap.Segment segment, java.lang.Object obj, int i, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.MapMakerInternalMap.InternalEntry internalEntry) {
                return newEntry((com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueSegment<com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueSegment<K>>) segment, (com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueSegment<K>) obj, i, (com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueEntry<com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueSegment<K>>) internalEntry);
            }

            static <K> com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueEntry.Helper<K> instance() {
                return (com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueEntry.Helper<K>) INSTANCE;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public com.google.common.collect.MapMakerInternalMap.Strength keyStrength() {
                return com.google.common.collect.MapMakerInternalMap.Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public com.google.common.collect.MapMakerInternalMap.Strength valueStrength() {
                return com.google.common.collect.MapMakerInternalMap.Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueSegment<K> newSegment(com.google.common.collect.MapMakerInternalMap<K, com.google.common.collect.MapMaker.Dummy, com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueEntry<K>, com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueSegment<K>> map, int initialCapacity, int maxSegmentSize) {
                return new com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueSegment<>(map, initialCapacity, maxSegmentSize);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueEntry<K> copy(com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueSegment<K> segment, com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueEntry<K> entry, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueEntry<K> newNext) {
                if (entry.getKey() == null) {
                    return null;
                }
                return entry.copy(((com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueSegment) segment).queueForKeys, newNext);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public void setValue(com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueSegment<K> segment, com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueEntry<K> entry, com.google.common.collect.MapMaker.Dummy value) {
            }

            public com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueEntry<K> newEntry(com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueSegment<K> segment, K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueEntry<K> next) {
                return new com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueEntry<>(((com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueSegment) segment).queueForKeys, key, hash, next);
            }
        }
    }

    static final class WeakKeyStrongValueEntry<K, V> extends com.google.common.collect.MapMakerInternalMap.AbstractWeakKeyEntry<K, V, com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueEntry<K, V>> implements com.google.common.collect.MapMakerInternalMap.StrongValueEntry<K, V, com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueEntry<K, V>> {

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        private volatile V value;

        WeakKeyStrongValueEntry(java.lang.ref.ReferenceQueue<K> queue, K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueEntry<K, V> next) {
            super(queue, key, hash, next);
            this.value = null;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        public V getValue() {
            return this.value;
        }

        void setValue(V value) {
            this.value = value;
        }

        com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueEntry<K, V> copy(java.lang.ref.ReferenceQueue<K> queueForKeys, com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueEntry<K, V> newNext) {
            com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueEntry<K, V> newEntry = new com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueEntry<>(queueForKeys, getKey(), this.hash, newNext);
            newEntry.setValue(this.value);
            return newEntry;
        }

        static final class Helper<K, V> implements com.google.common.collect.MapMakerInternalMap.InternalEntryHelper<K, V, com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueEntry<K, V>, com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueSegment<K, V>> {
            private static final com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueEntry.Helper<?, ?> INSTANCE = new com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueEntry.Helper<>();

            Helper() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ com.google.common.collect.MapMakerInternalMap.InternalEntry newEntry(com.google.common.collect.MapMakerInternalMap.Segment segment, java.lang.Object obj, int i, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.MapMakerInternalMap.InternalEntry internalEntry) {
                return newEntry((com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueSegment<com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueSegment<K, V>, V>) segment, (com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueSegment<K, V>) obj, i, (com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueEntry<com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueSegment<K, V>, V>) internalEntry);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ void setValue(com.google.common.collect.MapMakerInternalMap.Segment segment, com.google.common.collect.MapMakerInternalMap.InternalEntry internalEntry, java.lang.Object obj) {
                setValue((com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueSegment<K, com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueEntry<K, V>>) segment, (com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueEntry<K, com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueEntry<K, V>>) internalEntry, (com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueEntry<K, V>) obj);
            }

            static <K, V> com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueEntry.Helper<K, V> instance() {
                return (com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueEntry.Helper<K, V>) INSTANCE;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public com.google.common.collect.MapMakerInternalMap.Strength keyStrength() {
                return com.google.common.collect.MapMakerInternalMap.Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public com.google.common.collect.MapMakerInternalMap.Strength valueStrength() {
                return com.google.common.collect.MapMakerInternalMap.Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueSegment<K, V> newSegment(com.google.common.collect.MapMakerInternalMap<K, V, com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueEntry<K, V>, com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueSegment<K, V>> map, int initialCapacity, int maxSegmentSize) {
                return new com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueSegment<>(map, initialCapacity, maxSegmentSize);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueEntry<K, V> copy(com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueSegment<K, V> segment, com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueEntry<K, V> entry, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueEntry<K, V> newNext) {
                if (entry.getKey() == null) {
                    return null;
                }
                return entry.copy(((com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueSegment) segment).queueForKeys, newNext);
            }

            public void setValue(com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueSegment<K, V> segment, com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueEntry<K, V> entry, V value) {
                entry.setValue(value);
            }

            public com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueEntry<K, V> newEntry(com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueSegment<K, V> segment, K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueEntry<K, V> next) {
                return new com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueEntry<>(((com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueSegment) segment).queueForKeys, key, hash, next);
            }
        }
    }

    static final class WeakKeyWeakValueEntry<K, V> extends com.google.common.collect.MapMakerInternalMap.AbstractWeakKeyEntry<K, V, com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<K, V>> implements com.google.common.collect.MapMakerInternalMap.WeakValueEntry<K, V, com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<K, V>> {
        private volatile com.google.common.collect.MapMakerInternalMap.WeakValueReference<K, V, com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<K, V>> valueReference;

        WeakKeyWeakValueEntry(java.lang.ref.ReferenceQueue<K> queue, K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<K, V> next) {
            super(queue, key, hash, next);
            this.valueReference = com.google.common.collect.MapMakerInternalMap.unsetWeakValueReference();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public V getValue() {
            return this.valueReference.get();
        }

        com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<K, V> copy(java.lang.ref.ReferenceQueue<K> referenceQueue, java.lang.ref.ReferenceQueue<V> referenceQueue2, com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<K, V> weakKeyWeakValueEntry) {
            com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<K, V> weakKeyWeakValueEntry2 = new com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<>(referenceQueue, getKey(), this.hash, weakKeyWeakValueEntry);
            weakKeyWeakValueEntry2.valueReference = this.valueReference.copyFor(referenceQueue2, weakKeyWeakValueEntry2);
            return weakKeyWeakValueEntry2;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.WeakValueEntry
        public void clearValue() {
            this.valueReference.clear();
        }

        void setValue(V value, java.lang.ref.ReferenceQueue<V> queueForValues) {
            com.google.common.collect.MapMakerInternalMap.WeakValueReference<K, V, com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<K, V>> previous = this.valueReference;
            this.valueReference = new com.google.common.collect.MapMakerInternalMap.WeakValueReferenceImpl(queueForValues, value, this);
            previous.clear();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.WeakValueEntry
        public com.google.common.collect.MapMakerInternalMap.WeakValueReference<K, V, com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<K, V>> getValueReference() {
            return this.valueReference;
        }

        static final class Helper<K, V> implements com.google.common.collect.MapMakerInternalMap.InternalEntryHelper<K, V, com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<K, V>, com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueSegment<K, V>> {
            private static final com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry.Helper<?, ?> INSTANCE = new com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry.Helper<>();

            Helper() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ com.google.common.collect.MapMakerInternalMap.InternalEntry newEntry(com.google.common.collect.MapMakerInternalMap.Segment segment, java.lang.Object obj, int i, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.MapMakerInternalMap.InternalEntry internalEntry) {
                return newEntry((com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueSegment<com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueSegment<K, V>, V>) segment, (com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueSegment<K, V>) obj, i, (com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueSegment<K, V>, V>) internalEntry);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public /* bridge */ /* synthetic */ void setValue(com.google.common.collect.MapMakerInternalMap.Segment segment, com.google.common.collect.MapMakerInternalMap.InternalEntry internalEntry, java.lang.Object obj) {
                setValue((com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueSegment<K, com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<K, V>>) segment, (com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<K, com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<K, V>>) internalEntry, (com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<K, V>) obj);
            }

            static <K, V> com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry.Helper<K, V> instance() {
                return (com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry.Helper<K, V>) INSTANCE;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public com.google.common.collect.MapMakerInternalMap.Strength keyStrength() {
                return com.google.common.collect.MapMakerInternalMap.Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public com.google.common.collect.MapMakerInternalMap.Strength valueStrength() {
                return com.google.common.collect.MapMakerInternalMap.Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueSegment<K, V> newSegment(com.google.common.collect.MapMakerInternalMap<K, V, com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<K, V>, com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueSegment<K, V>> map, int initialCapacity, int maxSegmentSize) {
                return new com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueSegment<>(map, initialCapacity, maxSegmentSize);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.InternalEntryHelper
            public com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<K, V> copy(com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueSegment<K, V> segment, com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<K, V> entry, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<K, V> newNext) {
                if (entry.getKey() == null || com.google.common.collect.MapMakerInternalMap.Segment.isCollected(entry)) {
                    return null;
                }
                return entry.copy(((com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueSegment) segment).queueForKeys, ((com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueSegment) segment).queueForValues, newNext);
            }

            public void setValue(com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueSegment<K, V> segment, com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<K, V> entry, V value) {
                entry.setValue(value, ((com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueSegment) segment).queueForValues);
            }

            public com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<K, V> newEntry(com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueSegment<K, V> segment, K key, int hash, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<K, V> next) {
                return new com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<>(((com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueSegment) segment).queueForKeys, key, hash, next);
            }
        }
    }

    static final class DummyInternalEntry implements com.google.common.collect.MapMakerInternalMap.InternalEntry<java.lang.Object, java.lang.Object, com.google.common.collect.MapMakerInternalMap.DummyInternalEntry> {
        private DummyInternalEntry() {
            throw new java.lang.AssertionError();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public com.google.common.collect.MapMakerInternalMap.DummyInternalEntry getNext() {
            throw new java.lang.AssertionError();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public int getHash() {
            throw new java.lang.AssertionError();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public java.lang.Object getKey() {
            throw new java.lang.AssertionError();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.InternalEntry
        public java.lang.Object getValue() {
            throw new java.lang.AssertionError();
        }
    }

    static final class WeakValueReferenceImpl<K, V, E extends com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, E>> extends java.lang.ref.WeakReference<V> implements com.google.common.collect.MapMakerInternalMap.WeakValueReference<K, V, E> {
        final E entry;

        WeakValueReferenceImpl(java.lang.ref.ReferenceQueue<V> queue, V referent, E entry) {
            super(referent, queue);
            this.entry = entry;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.WeakValueReference
        public E getEntry() {
            return this.entry;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.WeakValueReference
        public com.google.common.collect.MapMakerInternalMap.WeakValueReference<K, V, E> copyFor(java.lang.ref.ReferenceQueue<V> queue, E entry) {
            return new com.google.common.collect.MapMakerInternalMap.WeakValueReferenceImpl(queue, get(), entry);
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

    E copyEntry(E e, E e2) {
        return (E) segmentFor(e.getHash()).copyEntry(e, e2);
    }

    int hash(java.lang.Object key) {
        int h = this.keyEquivalence.hash(key);
        return rehash(h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    void reclaimValue(com.google.common.collect.MapMakerInternalMap.WeakValueReference<K, V, E> weakValueReference) {
        com.google.common.collect.MapMakerInternalMap.InternalEntry entry = weakValueReference.getEntry();
        int hash = entry.getHash();
        segmentFor(hash).reclaimValue(entry.getKey(), hash, weakValueReference);
    }

    void reclaimKey(E entry) {
        int hash = entry.getHash();
        segmentFor(hash).reclaimKey(entry, hash);
    }

    boolean isLiveForTesting(com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, ?> entry) {
        return segmentFor(entry.getHash()).getLiveValueForTesting(entry) != null;
    }

    com.google.common.collect.MapMakerInternalMap.Segment<K, V, E, S> segmentFor(int hash) {
        return this.segments[(hash >>> this.segmentShift) & this.segmentMask];
    }

    com.google.common.collect.MapMakerInternalMap.Segment<K, V, E, S> createSegment(int initialCapacity, int maxSegmentSize) {
        return this.entryHelper.newSegment(this, initialCapacity, maxSegmentSize);
    }

    V getLiveValue(E e) {
        if (e.getKey() == null) {
            return null;
        }
        return (V) e.getValue();
    }

    final com.google.common.collect.MapMakerInternalMap.Segment<K, V, E, S>[] newSegmentArray(int ssize) {
        return new com.google.common.collect.MapMakerInternalMap.Segment[ssize];
    }

    static abstract class Segment<K, V, E extends com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, E>, S extends com.google.common.collect.MapMakerInternalMap.Segment<K, V, E, S>> extends java.util.concurrent.locks.ReentrantLock {
        volatile int count;
        final com.google.common.collect.MapMakerInternalMap<K, V, E, S> map;
        final int maxSegmentSize;
        int modCount;
        final java.util.concurrent.atomic.AtomicInteger readCount = new java.util.concurrent.atomic.AtomicInteger();

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        volatile java.util.concurrent.atomic.AtomicReferenceArray<E> table;
        int threshold;

        abstract E castForTesting(com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, ?> internalEntry);

        abstract S self();

        Segment(com.google.common.collect.MapMakerInternalMap<K, V, E, S> map, int initialCapacity, int maxSegmentSize) {
            this.map = map;
            this.maxSegmentSize = maxSegmentSize;
            initTable(newEntryArray(initialCapacity));
        }

        void maybeDrainReferenceQueues() {
        }

        void maybeClearReferenceQueues() {
        }

        void setValue(E entry, V value) {
            this.map.entryHelper.setValue(self(), entry, value);
        }

        E copyEntry(E e, E e2) {
            return (E) this.map.entryHelper.copy(self(), e, e2);
        }

        java.util.concurrent.atomic.AtomicReferenceArray<E> newEntryArray(int size) {
            return new java.util.concurrent.atomic.AtomicReferenceArray<>(size);
        }

        void initTable(java.util.concurrent.atomic.AtomicReferenceArray<E> newTable) {
            int length = (newTable.length() * 3) / 4;
            this.threshold = length;
            if (length == this.maxSegmentSize) {
                this.threshold = length + 1;
            }
            this.table = newTable;
        }

        java.lang.ref.ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            throw new java.lang.AssertionError();
        }

        java.lang.ref.ReferenceQueue<V> getValueReferenceQueueForTesting() {
            throw new java.lang.AssertionError();
        }

        com.google.common.collect.MapMakerInternalMap.WeakValueReference<K, V, E> getWeakValueReferenceForTesting(com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, ?> entry) {
            throw new java.lang.AssertionError();
        }

        com.google.common.collect.MapMakerInternalMap.WeakValueReference<K, V, E> newWeakValueReferenceForTesting(com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, ?> entry, V value) {
            throw new java.lang.AssertionError();
        }

        void setWeakValueReferenceForTesting(com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, ?> entry, com.google.common.collect.MapMakerInternalMap.WeakValueReference<K, V, ? extends com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, ?>> valueReference) {
            throw new java.lang.AssertionError();
        }

        void setTableEntryForTesting(int i, com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, ?> internalEntry) {
            this.table.set(i, castForTesting(internalEntry));
        }

        E copyForTesting(com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, ?> internalEntry, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, ?> internalEntry2) {
            return (E) this.map.entryHelper.copy(self(), castForTesting(internalEntry), castForTesting(internalEntry2));
        }

        void setValueForTesting(com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, ?> entry, V value) {
            this.map.entryHelper.setValue(self(), castForTesting(entry), value);
        }

        E newEntryForTesting(K k, int i, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, ?> internalEntry) {
            return (E) this.map.entryHelper.newEntry(self(), k, i, castForTesting(internalEntry));
        }

        boolean removeTableEntryForTesting(com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, ?> entry) {
            return removeEntryForTesting(castForTesting(entry));
        }

        E removeFromChainForTesting(com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, ?> internalEntry, com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, ?> internalEntry2) {
            return (E) removeFromChain(castForTesting(internalEntry), castForTesting(internalEntry2));
        }

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        V getLiveValueForTesting(com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, ?> entry) {
            return getLiveValue(castForTesting(entry));
        }

        void tryDrainReferenceQueues() {
            if (tryLock()) {
                try {
                    maybeDrainReferenceQueues();
                } finally {
                    unlock();
                }
            }
        }

        void drainKeyReferenceQueue(java.lang.ref.ReferenceQueue<K> referenceQueue) {
            int i = 0;
            do {
                java.lang.ref.Reference<? extends K> referencePoll = referenceQueue.poll();
                if (referencePoll != null) {
                    this.map.reclaimKey((com.google.common.collect.MapMakerInternalMap.InternalEntry) referencePoll);
                    i++;
                } else {
                    return;
                }
            } while (i != 16);
        }

        void drainValueReferenceQueue(java.lang.ref.ReferenceQueue<V> referenceQueue) {
            int i = 0;
            do {
                java.lang.ref.Reference<? extends V> referencePoll = referenceQueue.poll();
                if (referencePoll != null) {
                    this.map.reclaimValue((com.google.common.collect.MapMakerInternalMap.WeakValueReference) referencePoll);
                    i++;
                } else {
                    return;
                }
            } while (i != 16);
        }

        <T> void clearReferenceQueue(java.lang.ref.ReferenceQueue<T> referenceQueue) {
            while (referenceQueue.poll() != null) {
            }
        }

        E getFirst(int hash) {
            java.util.concurrent.atomic.AtomicReferenceArray<E> table = this.table;
            return table.get((table.length() - 1) & hash);
        }

        E getEntry(java.lang.Object obj, int i) {
            if (this.count != 0) {
                for (E e = (E) getFirst(i); e != null; e = (E) e.getNext()) {
                    if (e.getHash() == i) {
                        java.lang.Object key = e.getKey();
                        if (key == null) {
                            tryDrainReferenceQueues();
                        } else if (this.map.keyEquivalence.equivalent(obj, key)) {
                            return e;
                        }
                    }
                }
                return null;
            }
            return null;
        }

        E getLiveEntry(java.lang.Object obj, int i) {
            return (E) getEntry(obj, i);
        }

        V get(java.lang.Object obj, int i) {
            try {
                com.google.common.collect.MapMakerInternalMap.InternalEntry liveEntry = getLiveEntry(obj, i);
                if (liveEntry != null) {
                    V v = (V) liveEntry.getValue();
                    if (v == null) {
                        tryDrainReferenceQueues();
                    }
                    return v;
                }
                return null;
            } finally {
                postReadCleanup();
            }
        }

        boolean containsKey(java.lang.Object key, int hash) {
            try {
                boolean z = false;
                if (this.count == 0) {
                    return false;
                }
                com.google.common.collect.MapMakerInternalMap.InternalEntry liveEntry = getLiveEntry(key, hash);
                if (liveEntry != null) {
                    if (liveEntry.getValue() != null) {
                        z = true;
                    }
                }
                return z;
            } finally {
                postReadCleanup();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v1, types: [com.google.common.collect.MapMakerInternalMap$InternalEntry] */
        boolean containsValue(java.lang.Object value) {
            try {
                if (this.count != 0) {
                    java.util.concurrent.atomic.AtomicReferenceArray<E> table = this.table;
                    int length = table.length();
                    for (int i = 0; i < length; i++) {
                        for (E e = table.get(i); e != null; e = e.getNext()) {
                            V entryValue = getLiveValue(e);
                            if (entryValue != null && this.map.valueEquivalence().equivalent(value, entryValue)) {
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

        V put(K k, int i, V v, boolean z) {
            lock();
            try {
                preWriteCleanup();
                int i2 = this.count + 1;
                if (i2 > this.threshold) {
                    expand();
                    i2 = this.count + 1;
                }
                java.util.concurrent.atomic.AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                com.google.common.collect.MapMakerInternalMap.InternalEntry internalEntry = (com.google.common.collect.MapMakerInternalMap.InternalEntry) atomicReferenceArray.get(length);
                for (com.google.common.collect.MapMakerInternalMap.InternalEntry next = internalEntry; next != null; next = next.getNext()) {
                    java.lang.Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.map.keyEquivalence.equivalent(k, key)) {
                        V v2 = (V) next.getValue();
                        if (v2 == null) {
                            this.modCount++;
                            setValue(next, v);
                            this.count = this.count;
                            return null;
                        }
                        if (z) {
                            return v2;
                        }
                        this.modCount++;
                        setValue(next, v);
                        return v2;
                    }
                }
                this.modCount++;
                com.google.common.collect.MapMakerInternalMap.InternalEntry internalEntryNewEntry = this.map.entryHelper.newEntry(self(), k, i, internalEntry);
                setValue(internalEntryNewEntry, v);
                atomicReferenceArray.set(length, internalEntryNewEntry);
                this.count = i2;
                return null;
            } finally {
                unlock();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v5, types: [com.google.common.collect.MapMakerInternalMap$InternalEntry] */
        /* JADX WARN: Type inference failed for: r7v0, types: [com.google.common.collect.MapMakerInternalMap$InternalEntry] */
        void expand() {
            java.util.concurrent.atomic.AtomicReferenceArray<E> atomicReferenceArray = this.table;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i = this.count;
            java.util.concurrent.atomic.AtomicReferenceArray atomicReferenceArray2 = (java.util.concurrent.atomic.AtomicReferenceArray<E>) newEntryArray(length << 1);
            this.threshold = (atomicReferenceArray2.length() * 3) / 4;
            int length2 = atomicReferenceArray2.length() - 1;
            for (int i2 = 0; i2 < length; i2++) {
                E e = atomicReferenceArray.get(i2);
                if (e != null) {
                    ?? next = e.getNext();
                    int hash = e.getHash() & length2;
                    if (next == null) {
                        atomicReferenceArray2.set(hash, e);
                    } else {
                        E e2 = e;
                        int i3 = hash;
                        for (E next2 = next; next2 != null; next2 = next2.getNext()) {
                            int hash2 = next2.getHash() & length2;
                            if (hash2 != i3) {
                                i3 = hash2;
                                e2 = next2;
                            }
                        }
                        atomicReferenceArray2.set(i3, e2);
                        for (com.google.common.collect.MapMakerInternalMap.InternalEntry next3 = e; next3 != e2; next3 = next3.getNext()) {
                            int hash3 = next3.getHash() & length2;
                            com.google.common.collect.MapMakerInternalMap.InternalEntry internalEntryCopyEntry = copyEntry(next3, (com.google.common.collect.MapMakerInternalMap.InternalEntry) atomicReferenceArray2.get(hash3));
                            if (internalEntryCopyEntry != null) {
                                atomicReferenceArray2.set(hash3, internalEntryCopyEntry);
                            } else {
                                i--;
                            }
                        }
                    }
                }
            }
            this.table = atomicReferenceArray2;
            this.count = i;
        }

        boolean replace(K k, int i, V v, V v2) {
            lock();
            try {
                preWriteCleanup();
                java.util.concurrent.atomic.AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                com.google.common.collect.MapMakerInternalMap.InternalEntry internalEntry = (com.google.common.collect.MapMakerInternalMap.InternalEntry) atomicReferenceArray.get(length);
                for (com.google.common.collect.MapMakerInternalMap.InternalEntry next = internalEntry; next != null; next = next.getNext()) {
                    java.lang.Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.map.keyEquivalence.equivalent(k, key)) {
                        java.lang.Object value = next.getValue();
                        if (value != null) {
                            if (!this.map.valueEquivalence().equivalent(v, value)) {
                                return false;
                            }
                            this.modCount++;
                            setValue(next, v2);
                            return true;
                        }
                        if (isCollected(next)) {
                            int i2 = this.count - 1;
                            this.modCount++;
                            com.google.common.collect.MapMakerInternalMap.InternalEntry internalEntryRemoveFromChain = removeFromChain(internalEntry, next);
                            int i3 = this.count - 1;
                            atomicReferenceArray.set(length, internalEntryRemoveFromChain);
                            this.count = i3;
                        }
                        return false;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        V replace(K k, int i, V v) {
            lock();
            try {
                preWriteCleanup();
                java.util.concurrent.atomic.AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                com.google.common.collect.MapMakerInternalMap.InternalEntry internalEntry = (com.google.common.collect.MapMakerInternalMap.InternalEntry) atomicReferenceArray.get(length);
                for (com.google.common.collect.MapMakerInternalMap.InternalEntry next = internalEntry; next != null; next = next.getNext()) {
                    java.lang.Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.map.keyEquivalence.equivalent(k, key)) {
                        V v2 = (V) next.getValue();
                        if (v2 != null) {
                            this.modCount++;
                            setValue(next, v);
                            return v2;
                        }
                        if (isCollected(next)) {
                            int i2 = this.count - 1;
                            this.modCount++;
                            com.google.common.collect.MapMakerInternalMap.InternalEntry internalEntryRemoveFromChain = removeFromChain(internalEntry, next);
                            int i3 = this.count - 1;
                            atomicReferenceArray.set(length, internalEntryRemoveFromChain);
                            this.count = i3;
                        }
                        return null;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        V remove(java.lang.Object obj, int i) {
            lock();
            try {
                preWriteCleanup();
                int i2 = this.count - 1;
                java.util.concurrent.atomic.AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                com.google.common.collect.MapMakerInternalMap.InternalEntry internalEntry = (com.google.common.collect.MapMakerInternalMap.InternalEntry) atomicReferenceArray.get(length);
                for (com.google.common.collect.MapMakerInternalMap.InternalEntry next = internalEntry; next != null; next = next.getNext()) {
                    java.lang.Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                        V v = (V) next.getValue();
                        if (v == null && !isCollected(next)) {
                            return null;
                        }
                        this.modCount++;
                        com.google.common.collect.MapMakerInternalMap.InternalEntry internalEntryRemoveFromChain = removeFromChain(internalEntry, next);
                        int i3 = this.count - 1;
                        atomicReferenceArray.set(length, internalEntryRemoveFromChain);
                        this.count = i3;
                        return v;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        boolean remove(java.lang.Object obj, int i, java.lang.Object obj2) {
            lock();
            try {
                preWriteCleanup();
                int i2 = this.count - 1;
                java.util.concurrent.atomic.AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                com.google.common.collect.MapMakerInternalMap.InternalEntry internalEntry = (com.google.common.collect.MapMakerInternalMap.InternalEntry) atomicReferenceArray.get(length);
                for (com.google.common.collect.MapMakerInternalMap.InternalEntry next = internalEntry; next != null; next = next.getNext()) {
                    java.lang.Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                        boolean z = false;
                        if (this.map.valueEquivalence().equivalent(obj2, next.getValue())) {
                            z = true;
                        } else if (!isCollected(next)) {
                            return false;
                        }
                        this.modCount++;
                        com.google.common.collect.MapMakerInternalMap.InternalEntry internalEntryRemoveFromChain = removeFromChain(internalEntry, next);
                        int i3 = this.count - 1;
                        atomicReferenceArray.set(length, internalEntryRemoveFromChain);
                        this.count = i3;
                        return z;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        void clear() {
            if (this.count != 0) {
                lock();
                try {
                    java.util.concurrent.atomic.AtomicReferenceArray<E> table = this.table;
                    for (int i = 0; i < table.length(); i++) {
                        table.set(i, null);
                    }
                    maybeClearReferenceQueues();
                    this.readCount.set(0);
                    this.modCount++;
                    this.count = 0;
                } finally {
                    unlock();
                }
            }
        }

        E removeFromChain(E e, E e2) {
            int i = this.count;
            E e3 = (E) e2.getNext();
            for (com.google.common.collect.MapMakerInternalMap.InternalEntry next = e; next != e2; next = next.getNext()) {
                com.google.common.collect.MapMakerInternalMap.InternalEntry internalEntryCopyEntry = copyEntry(next, e3);
                if (internalEntryCopyEntry != null) {
                    e3 = (E) internalEntryCopyEntry;
                } else {
                    i--;
                }
            }
            this.count = i;
            return e3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v1, types: [com.google.common.collect.MapMakerInternalMap$InternalEntry] */
        /* JADX WARN: Type inference failed for: r6v3, types: [com.google.common.collect.MapMakerInternalMap$InternalEntry] */
        boolean reclaimKey(E e, int i) {
            lock();
            try {
                int i2 = this.count - 1;
                java.util.concurrent.atomic.AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                ?? r4 = (com.google.common.collect.MapMakerInternalMap.InternalEntry) atomicReferenceArray.get(length);
                for (E next = r4; next != null; next = next.getNext()) {
                    if (next == e) {
                        this.modCount++;
                        com.google.common.collect.MapMakerInternalMap.InternalEntry internalEntryRemoveFromChain = removeFromChain(r4, next);
                        int i3 = this.count - 1;
                        atomicReferenceArray.set(length, internalEntryRemoveFromChain);
                        this.count = i3;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        boolean reclaimValue(K k, int i, com.google.common.collect.MapMakerInternalMap.WeakValueReference<K, V, E> weakValueReference) {
            lock();
            try {
                int i2 = this.count - 1;
                java.util.concurrent.atomic.AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                com.google.common.collect.MapMakerInternalMap.InternalEntry internalEntry = (com.google.common.collect.MapMakerInternalMap.InternalEntry) atomicReferenceArray.get(length);
                for (com.google.common.collect.MapMakerInternalMap.InternalEntry next = internalEntry; next != null; next = next.getNext()) {
                    java.lang.Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.map.keyEquivalence.equivalent(k, key)) {
                        if (((com.google.common.collect.MapMakerInternalMap.WeakValueEntry) next).getValueReference() != weakValueReference) {
                            return false;
                        }
                        this.modCount++;
                        com.google.common.collect.MapMakerInternalMap.InternalEntry internalEntryRemoveFromChain = removeFromChain(internalEntry, next);
                        int i3 = this.count - 1;
                        atomicReferenceArray.set(length, internalEntryRemoveFromChain);
                        this.count = i3;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        boolean clearValueForTesting(K k, int i, com.google.common.collect.MapMakerInternalMap.WeakValueReference<K, V, ? extends com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, ?>> weakValueReference) {
            lock();
            try {
                java.util.concurrent.atomic.AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                com.google.common.collect.MapMakerInternalMap.InternalEntry internalEntry = (com.google.common.collect.MapMakerInternalMap.InternalEntry) atomicReferenceArray.get(length);
                for (com.google.common.collect.MapMakerInternalMap.InternalEntry next = internalEntry; next != null; next = next.getNext()) {
                    java.lang.Object key = next.getKey();
                    if (next.getHash() == i && key != null && this.map.keyEquivalence.equivalent(k, key)) {
                        if (((com.google.common.collect.MapMakerInternalMap.WeakValueEntry) next).getValueReference() != weakValueReference) {
                            return false;
                        }
                        atomicReferenceArray.set(length, removeFromChain(internalEntry, next));
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        boolean removeEntryForTesting(E e) {
            int hash = e.getHash();
            int i = this.count - 1;
            java.util.concurrent.atomic.AtomicReferenceArray<E> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & hash;
            com.google.common.collect.MapMakerInternalMap.InternalEntry internalEntry = (com.google.common.collect.MapMakerInternalMap.InternalEntry) atomicReferenceArray.get(length);
            for (com.google.common.collect.MapMakerInternalMap.InternalEntry next = internalEntry; next != null; next = next.getNext()) {
                if (next == e) {
                    this.modCount++;
                    com.google.common.collect.MapMakerInternalMap.InternalEntry internalEntryRemoveFromChain = removeFromChain(internalEntry, next);
                    int i2 = this.count - 1;
                    atomicReferenceArray.set(length, internalEntryRemoveFromChain);
                    this.count = i2;
                    return true;
                }
            }
            return false;
        }

        static <K, V, E extends com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, E>> boolean isCollected(E entry) {
            return entry.getValue() == null;
        }

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        V getLiveValue(E e) {
            if (e.getKey() == null) {
                tryDrainReferenceQueues();
                return null;
            }
            V v = (V) e.getValue();
            if (v == null) {
                tryDrainReferenceQueues();
                return null;
            }
            return v;
        }

        void postReadCleanup() {
            if ((this.readCount.incrementAndGet() & 63) == 0) {
                runCleanup();
            }
        }

        void preWriteCleanup() {
            runLockedCleanup();
        }

        void runCleanup() {
            runLockedCleanup();
        }

        void runLockedCleanup() {
            if (tryLock()) {
                try {
                    maybeDrainReferenceQueues();
                    this.readCount.set(0);
                } finally {
                    unlock();
                }
            }
        }
    }

    static final class StrongKeyStrongValueSegment<K, V> extends com.google.common.collect.MapMakerInternalMap.Segment<K, V, com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueEntry<K, V>, com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueSegment<K, V>> {
        StrongKeyStrongValueSegment(com.google.common.collect.MapMakerInternalMap<K, V, com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueEntry<K, V>, com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueSegment<K, V>> map, int initialCapacity, int maxSegmentSize) {
            super(map, initialCapacity, maxSegmentSize);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueSegment<K, V> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueEntry<K, V> castForTesting(com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, ?> entry) {
            return (com.google.common.collect.MapMakerInternalMap.StrongKeyStrongValueEntry) entry;
        }
    }

    static final class StrongKeyWeakValueSegment<K, V> extends com.google.common.collect.MapMakerInternalMap.Segment<K, V, com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<K, V>, com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueSegment<K, V>> {
        private final java.lang.ref.ReferenceQueue<V> queueForValues;

        StrongKeyWeakValueSegment(com.google.common.collect.MapMakerInternalMap<K, V, com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<K, V>, com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueSegment<K, V>> map, int initialCapacity, int maxSegmentSize) {
            super(map, initialCapacity, maxSegmentSize);
            this.queueForValues = new java.lang.ref.ReferenceQueue<>();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueSegment<K, V> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        java.lang.ref.ReferenceQueue<V> getValueReferenceQueueForTesting() {
            return this.queueForValues;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<K, V> castForTesting(com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, ?> entry) {
            return (com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry) entry;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public com.google.common.collect.MapMakerInternalMap.WeakValueReference<K, V, com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<K, V>> getWeakValueReferenceForTesting(com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, ?> e) {
            return castForTesting((com.google.common.collect.MapMakerInternalMap.InternalEntry) e).getValueReference();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public com.google.common.collect.MapMakerInternalMap.WeakValueReference<K, V, com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<K, V>> newWeakValueReferenceForTesting(com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, ?> e, V value) {
            return new com.google.common.collect.MapMakerInternalMap.WeakValueReferenceImpl(this.queueForValues, value, castForTesting((com.google.common.collect.MapMakerInternalMap.InternalEntry) e));
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void setWeakValueReferenceForTesting(com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, ?> e, com.google.common.collect.MapMakerInternalMap.WeakValueReference<K, V, ? extends com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, ?>> valueReference) {
            com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<K, V> entry = castForTesting((com.google.common.collect.MapMakerInternalMap.InternalEntry) e);
            com.google.common.collect.MapMakerInternalMap.WeakValueReference<K, V, com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry<K, V>> previous = ((com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry) entry).valueReference;
            ((com.google.common.collect.MapMakerInternalMap.StrongKeyWeakValueEntry) entry).valueReference = valueReference;
            previous.clear();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void maybeDrainReferenceQueues() {
            drainValueReferenceQueue(this.queueForValues);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForValues);
        }
    }

    static final class StrongKeyDummyValueSegment<K> extends com.google.common.collect.MapMakerInternalMap.Segment<K, com.google.common.collect.MapMaker.Dummy, com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueEntry<K>, com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueSegment<K>> {
        StrongKeyDummyValueSegment(com.google.common.collect.MapMakerInternalMap<K, com.google.common.collect.MapMaker.Dummy, com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueEntry<K>, com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueSegment<K>> map, int initialCapacity, int maxSegmentSize) {
            super(map, initialCapacity, maxSegmentSize);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueSegment<K> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueEntry<K> castForTesting(com.google.common.collect.MapMakerInternalMap.InternalEntry<K, com.google.common.collect.MapMaker.Dummy, ?> entry) {
            return (com.google.common.collect.MapMakerInternalMap.StrongKeyDummyValueEntry) entry;
        }
    }

    static final class WeakKeyStrongValueSegment<K, V> extends com.google.common.collect.MapMakerInternalMap.Segment<K, V, com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueEntry<K, V>, com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueSegment<K, V>> {
        private final java.lang.ref.ReferenceQueue<K> queueForKeys;

        WeakKeyStrongValueSegment(com.google.common.collect.MapMakerInternalMap<K, V, com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueEntry<K, V>, com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueSegment<K, V>> map, int initialCapacity, int maxSegmentSize) {
            super(map, initialCapacity, maxSegmentSize);
            this.queueForKeys = new java.lang.ref.ReferenceQueue<>();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueSegment<K, V> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        java.lang.ref.ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueEntry<K, V> castForTesting(com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, ?> entry) {
            return (com.google.common.collect.MapMakerInternalMap.WeakKeyStrongValueEntry) entry;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void maybeDrainReferenceQueues() {
            drainKeyReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForKeys);
        }
    }

    static final class WeakKeyWeakValueSegment<K, V> extends com.google.common.collect.MapMakerInternalMap.Segment<K, V, com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<K, V>, com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueSegment<K, V>> {
        private final java.lang.ref.ReferenceQueue<K> queueForKeys;
        private final java.lang.ref.ReferenceQueue<V> queueForValues;

        WeakKeyWeakValueSegment(com.google.common.collect.MapMakerInternalMap<K, V, com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<K, V>, com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueSegment<K, V>> map, int initialCapacity, int maxSegmentSize) {
            super(map, initialCapacity, maxSegmentSize);
            this.queueForKeys = new java.lang.ref.ReferenceQueue<>();
            this.queueForValues = new java.lang.ref.ReferenceQueue<>();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueSegment<K, V> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        java.lang.ref.ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        java.lang.ref.ReferenceQueue<V> getValueReferenceQueueForTesting() {
            return this.queueForValues;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<K, V> castForTesting(com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, ?> entry) {
            return (com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry) entry;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public com.google.common.collect.MapMakerInternalMap.WeakValueReference<K, V, com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<K, V>> getWeakValueReferenceForTesting(com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, ?> e) {
            return castForTesting((com.google.common.collect.MapMakerInternalMap.InternalEntry) e).getValueReference();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public com.google.common.collect.MapMakerInternalMap.WeakValueReference<K, V, com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<K, V>> newWeakValueReferenceForTesting(com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, ?> e, V value) {
            return new com.google.common.collect.MapMakerInternalMap.WeakValueReferenceImpl(this.queueForValues, value, castForTesting((com.google.common.collect.MapMakerInternalMap.InternalEntry) e));
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void setWeakValueReferenceForTesting(com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, ?> e, com.google.common.collect.MapMakerInternalMap.WeakValueReference<K, V, ? extends com.google.common.collect.MapMakerInternalMap.InternalEntry<K, V, ?>> valueReference) {
            com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<K, V> entry = castForTesting((com.google.common.collect.MapMakerInternalMap.InternalEntry) e);
            com.google.common.collect.MapMakerInternalMap.WeakValueReference<K, V, com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry<K, V>> previous = ((com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry) entry).valueReference;
            ((com.google.common.collect.MapMakerInternalMap.WeakKeyWeakValueEntry) entry).valueReference = valueReference;
            previous.clear();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void maybeDrainReferenceQueues() {
            drainKeyReferenceQueue(this.queueForKeys);
            drainValueReferenceQueue(this.queueForValues);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForKeys);
        }
    }

    static final class WeakKeyDummyValueSegment<K> extends com.google.common.collect.MapMakerInternalMap.Segment<K, com.google.common.collect.MapMaker.Dummy, com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueEntry<K>, com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueSegment<K>> {
        private final java.lang.ref.ReferenceQueue<K> queueForKeys;

        WeakKeyDummyValueSegment(com.google.common.collect.MapMakerInternalMap<K, com.google.common.collect.MapMaker.Dummy, com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueEntry<K>, com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueSegment<K>> map, int initialCapacity, int maxSegmentSize) {
            super(map, initialCapacity, maxSegmentSize);
            this.queueForKeys = new java.lang.ref.ReferenceQueue<>();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueSegment<K> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        java.lang.ref.ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueEntry<K> castForTesting(com.google.common.collect.MapMakerInternalMap.InternalEntry<K, com.google.common.collect.MapMaker.Dummy, ?> entry) {
            return (com.google.common.collect.MapMakerInternalMap.WeakKeyDummyValueEntry) entry;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void maybeDrainReferenceQueues() {
            drainKeyReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForKeys);
        }
    }

    static final class CleanupMapTask implements java.lang.Runnable {
        final java.lang.ref.WeakReference<com.google.common.collect.MapMakerInternalMap<?, ?, ?, ?>> mapReference;

        public CleanupMapTask(com.google.common.collect.MapMakerInternalMap<?, ?, ?, ?> map) {
            this.mapReference = new java.lang.ref.WeakReference<>(map);
        }

        @Override // java.lang.Runnable
        public void run() {
            com.google.common.collect.MapMakerInternalMap<?, ?, ?, ?> map = this.mapReference.get();
            if (map == null) {
                throw new java.util.concurrent.CancellationException();
            }
            for (com.google.common.collect.MapMakerInternalMap.Segment<?, ?, E, S> segment : map.segments) {
                segment.runCleanup();
            }
        }
    }

    com.google.common.collect.MapMakerInternalMap.Strength keyStrength() {
        return this.entryHelper.keyStrength();
    }

    com.google.common.collect.MapMakerInternalMap.Strength valueStrength() {
        return this.entryHelper.valueStrength();
    }

    com.google.common.base.Equivalence<java.lang.Object> valueEquivalence() {
        return this.entryHelper.valueStrength().defaultEquivalence();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        long sum = 0;
        com.google.common.collect.MapMakerInternalMap.Segment<K, V, E, S>[] segments = this.segments;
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

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        com.google.common.collect.MapMakerInternalMap.Segment<K, V, E, S>[] segments = this.segments;
        long sum = 0;
        for (com.google.common.collect.MapMakerInternalMap.Segment<K, V, E, S> segment : segments) {
            sum += segment.count;
        }
        int i = com.google.common.primitives.Ints.saturatedCast(sum);
        return i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
        if (key == null) {
            return null;
        }
        int hash = hash(key);
        return segmentFor(hash).get(key, hash);
    }

    E getEntry(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        if (obj == null) {
            return null;
        }
        int iHash = hash(obj);
        return (E) segmentFor(iHash).getEntry(obj, iHash);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
        if (key == null) {
            return false;
        }
        int hash = hash(key);
        return segmentFor(hash).containsKey(key, hash);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object value) {
        int i = 0;
        if (value == null) {
            return false;
        }
        com.google.common.collect.MapMakerInternalMap.Segment<K, V, E, S>[] segments = this.segments;
        long last = -1;
        int i2 = 0;
        while (i2 < 3) {
            long sum = 0;
            int length = segments.length;
            for (int i3 = i; i3 < length; i3++) {
                com.google.common.collect.MapMakerInternalMap.Segment<K, V, E, S> segment = segments[i3];
                int i4 = segment.count;
                java.util.concurrent.atomic.AtomicReferenceArray<E> table = segment.table;
                for (int j = 0; j < table.length(); j++) {
                    for (E next = table.get(j); next != null; next = next.getNext()) {
                        V v = segment.getLiveValue(next);
                        if (v != null && valueEquivalence().equivalent(value, v)) {
                            return true;
                        }
                    }
                }
                sum += segment.modCount;
            }
            if (sum != last) {
                last = sum;
                i2++;
                i = 0;
            } else {
                return false;
            }
        }
        return false;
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
        for (com.google.common.collect.MapMakerInternalMap.Segment<K, V, E, S> segment : this.segments) {
            segment.clear();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public java.util.Set<K> keySet() {
        java.util.Set<K> ks = this.keySet;
        if (ks != null) {
            return ks;
        }
        com.google.common.collect.MapMakerInternalMap.KeySet keySet = new com.google.common.collect.MapMakerInternalMap.KeySet();
        this.keySet = keySet;
        return keySet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public java.util.Collection<V> values() {
        java.util.Collection<V> vs = this.values;
        if (vs != null) {
            return vs;
        }
        com.google.common.collect.MapMakerInternalMap.Values values = new com.google.common.collect.MapMakerInternalMap.Values();
        this.values = values;
        return values;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public java.util.Set<java.util.Map.Entry<K, V>> entrySet() {
        java.util.Set<java.util.Map.Entry<K, V>> es = this.entrySet;
        if (es != null) {
            return es;
        }
        com.google.common.collect.MapMakerInternalMap.EntrySet entrySet = new com.google.common.collect.MapMakerInternalMap.EntrySet();
        this.entrySet = entrySet;
        return entrySet;
    }

    abstract class HashIterator<T> implements java.util.Iterator<T> {

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        com.google.common.collect.MapMakerInternalMap.Segment<K, V, E, S> currentSegment;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        java.util.concurrent.atomic.AtomicReferenceArray<E> currentTable;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        com.google.common.collect.MapMakerInternalMap<K, V, E, S>.WriteThroughEntry lastReturned;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        E nextEntry;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        com.google.common.collect.MapMakerInternalMap<K, V, E, S>.WriteThroughEntry nextExternal;
        int nextSegmentIndex;
        int nextTableIndex = -1;

        @Override // java.util.Iterator
        public abstract T next();

        HashIterator() {
            this.nextSegmentIndex = com.google.common.collect.MapMakerInternalMap.this.segments.length - 1;
            advance();
        }

        final void advance() {
            this.nextExternal = null;
            if (nextInChain() || nextInTable()) {
                return;
            }
            while (this.nextSegmentIndex >= 0) {
                com.google.common.collect.MapMakerInternalMap.Segment<K, V, E, S>[] segmentArr = com.google.common.collect.MapMakerInternalMap.this.segments;
                int i = this.nextSegmentIndex;
                this.nextSegmentIndex = i - 1;
                com.google.common.collect.MapMakerInternalMap.Segment<K, V, E, S> segment = segmentArr[i];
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
            E e = this.nextEntry;
            if (e == null) {
                return false;
            }
            while (true) {
                this.nextEntry = (E) e.getNext();
                E e2 = this.nextEntry;
                if (e2 != null) {
                    if (!advanceTo(e2)) {
                        e = this.nextEntry;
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
                    java.util.concurrent.atomic.AtomicReferenceArray<E> atomicReferenceArray = this.currentTable;
                    this.nextTableIndex = i - 1;
                    E e = atomicReferenceArray.get(i);
                    this.nextEntry = e;
                    if (e != null && (advanceTo(e) || nextInChain())) {
                        return true;
                    }
                } else {
                    return false;
                }
            }
        }

        boolean advanceTo(E entry) {
            com.google.common.collect.MapMakerInternalMap.Segment<K, V, E, S> segment;
            try {
                java.lang.Object key = entry.getKey();
                java.lang.Object liveValue = com.google.common.collect.MapMakerInternalMap.this.getLiveValue(entry);
                if (liveValue != null) {
                    this.nextExternal = new com.google.common.collect.MapMakerInternalMap.WriteThroughEntry(key, liveValue);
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

        com.google.common.collect.MapMakerInternalMap<K, V, E, S>.WriteThroughEntry nextEntry() {
            com.google.common.collect.MapMakerInternalMap<K, V, E, S>.WriteThroughEntry writeThroughEntry = this.nextExternal;
            if (writeThroughEntry == null) {
                throw new java.util.NoSuchElementException();
            }
            this.lastReturned = writeThroughEntry;
            advance();
            return this.lastReturned;
        }

        @Override // java.util.Iterator
        public void remove() {
            com.google.common.collect.CollectPreconditions.checkRemove(this.lastReturned != null);
            com.google.common.collect.MapMakerInternalMap.this.remove(this.lastReturned.getKey());
            this.lastReturned = null;
        }
    }

    final class KeyIterator extends com.google.common.collect.MapMakerInternalMap<K, V, E, S>.HashIterator<K> {
        KeyIterator(com.google.common.collect.MapMakerInternalMap this$0) {
            super();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.HashIterator, java.util.Iterator
        public K next() {
            return nextEntry().getKey();
        }
    }

    final class ValueIterator extends com.google.common.collect.MapMakerInternalMap<K, V, E, S>.HashIterator<V> {
        ValueIterator(com.google.common.collect.MapMakerInternalMap this$0) {
            super();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.HashIterator, java.util.Iterator
        public V next() {
            return nextEntry().getValue();
        }
    }

    final class WriteThroughEntry extends com.google.common.collect.AbstractMapEntry<K, V> {
        final K key;
        V value;

        WriteThroughEntry(K key, V value) {
            this.key = key;
            this.value = value;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public K getKey() {
            return this.key;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public V getValue() {
            return this.value;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
            if (!(object instanceof java.util.Map.Entry)) {
                return false;
            }
            java.util.Map.Entry<?, ?> that = (java.util.Map.Entry) object;
            return this.key.equals(that.getKey()) && this.value.equals(that.getValue());
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public int hashCode() {
            return this.key.hashCode() ^ this.value.hashCode();
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public V setValue(V v) {
            V v2 = (V) com.google.common.collect.MapMakerInternalMap.this.put(this.key, v);
            this.value = v;
            return v2;
        }
    }

    final class EntryIterator extends com.google.common.collect.MapMakerInternalMap<K, V, E, S>.HashIterator<java.util.Map.Entry<K, V>> {
        EntryIterator(com.google.common.collect.MapMakerInternalMap this$0) {
            super();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.HashIterator, java.util.Iterator
        public java.util.Map.Entry<K, V> next() {
            return nextEntry();
        }
    }

    final class KeySet extends com.google.common.collect.MapMakerInternalMap.SafeToArraySet<K> {
        KeySet() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public java.util.Iterator<K> iterator() {
            return new com.google.common.collect.MapMakerInternalMap.KeyIterator(com.google.common.collect.MapMakerInternalMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return com.google.common.collect.MapMakerInternalMap.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return com.google.common.collect.MapMakerInternalMap.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(java.lang.Object o) {
            return com.google.common.collect.MapMakerInternalMap.this.containsKey(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(java.lang.Object o) {
            return com.google.common.collect.MapMakerInternalMap.this.remove(o) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            com.google.common.collect.MapMakerInternalMap.this.clear();
        }
    }

    final class Values extends java.util.AbstractCollection<V> {
        Values() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public java.util.Iterator<V> iterator() {
            return new com.google.common.collect.MapMakerInternalMap.ValueIterator(com.google.common.collect.MapMakerInternalMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return com.google.common.collect.MapMakerInternalMap.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return com.google.common.collect.MapMakerInternalMap.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(java.lang.Object o) {
            return com.google.common.collect.MapMakerInternalMap.this.containsValue(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            com.google.common.collect.MapMakerInternalMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public java.lang.Object[] toArray() {
            return com.google.common.collect.MapMakerInternalMap.toArrayList(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) com.google.common.collect.MapMakerInternalMap.toArrayList(this).toArray(tArr);
        }
    }

    final class EntrySet extends com.google.common.collect.MapMakerInternalMap.SafeToArraySet<java.util.Map.Entry<K, V>> {
        EntrySet() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public java.util.Iterator<java.util.Map.Entry<K, V>> iterator() {
            return new com.google.common.collect.MapMakerInternalMap.EntryIterator(com.google.common.collect.MapMakerInternalMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(java.lang.Object o) {
            java.util.Map.Entry<?, ?> e;
            java.lang.Object key;
            java.lang.Object obj;
            return (o instanceof java.util.Map.Entry) && (key = (e = (java.util.Map.Entry) o).getKey()) != null && (obj = com.google.common.collect.MapMakerInternalMap.this.get(key)) != null && com.google.common.collect.MapMakerInternalMap.this.valueEquivalence().equivalent(e.getValue(), obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(java.lang.Object o) {
            java.util.Map.Entry<?, ?> e;
            java.lang.Object key;
            return (o instanceof java.util.Map.Entry) && (key = (e = (java.util.Map.Entry) o).getKey()) != null && com.google.common.collect.MapMakerInternalMap.this.remove(key, e.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return com.google.common.collect.MapMakerInternalMap.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return com.google.common.collect.MapMakerInternalMap.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            com.google.common.collect.MapMakerInternalMap.this.clear();
        }
    }

    private static abstract class SafeToArraySet<E> extends java.util.AbstractSet<E> {
        private SafeToArraySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public java.lang.Object[] toArray() {
            return com.google.common.collect.MapMakerInternalMap.toArrayList(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) com.google.common.collect.MapMakerInternalMap.toArrayList(this).toArray(tArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> java.util.ArrayList<E> toArrayList(java.util.Collection<E> c) {
        java.util.ArrayList<E> result = new java.util.ArrayList<>(c.size());
        com.google.common.collect.Iterators.addAll(result, c.iterator());
        return result;
    }

    java.lang.Object writeReplace() {
        return new com.google.common.collect.MapMakerInternalMap.SerializationProxy(this.entryHelper.keyStrength(), this.entryHelper.valueStrength(), this.keyEquivalence, this.entryHelper.valueStrength().defaultEquivalence(), this.concurrencyLevel, this);
    }

    static abstract class AbstractSerializationProxy<K, V> extends com.google.common.collect.ForwardingConcurrentMap<K, V> implements java.io.Serializable {
        private static final long serialVersionUID = 3;
        final int concurrencyLevel;
        transient java.util.concurrent.ConcurrentMap<K, V> delegate;
        final com.google.common.base.Equivalence<java.lang.Object> keyEquivalence;
        final com.google.common.collect.MapMakerInternalMap.Strength keyStrength;
        final com.google.common.base.Equivalence<java.lang.Object> valueEquivalence;
        final com.google.common.collect.MapMakerInternalMap.Strength valueStrength;

        AbstractSerializationProxy(com.google.common.collect.MapMakerInternalMap.Strength keyStrength, com.google.common.collect.MapMakerInternalMap.Strength valueStrength, com.google.common.base.Equivalence<java.lang.Object> keyEquivalence, com.google.common.base.Equivalence<java.lang.Object> valueEquivalence, int concurrencyLevel, java.util.concurrent.ConcurrentMap<K, V> delegate) {
            this.keyStrength = keyStrength;
            this.valueStrength = valueStrength;
            this.keyEquivalence = keyEquivalence;
            this.valueEquivalence = valueEquivalence;
            this.concurrencyLevel = concurrencyLevel;
            this.delegate = delegate;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingConcurrentMap, com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
        public java.util.concurrent.ConcurrentMap<K, V> delegate() {
            return this.delegate;
        }

        void writeMapTo(java.io.ObjectOutputStream out) throws java.io.IOException {
            out.writeInt(this.delegate.size());
            for (java.util.Map.Entry<K, V> entry : this.delegate.entrySet()) {
                out.writeObject(entry.getKey());
                out.writeObject(entry.getValue());
            }
            out.writeObject(null);
        }

        com.google.common.collect.MapMaker readMapMaker(java.io.ObjectInputStream in) throws java.io.IOException {
            int size = in.readInt();
            return new com.google.common.collect.MapMaker().initialCapacity(size).setKeyStrength(this.keyStrength).setValueStrength(this.valueStrength).keyEquivalence(this.keyEquivalence).concurrencyLevel(this.concurrencyLevel);
        }

        /* JADX WARN: Multi-variable type inference failed */
        void readEntries(java.io.ObjectInputStream objectInputStream) throws java.lang.ClassNotFoundException, java.io.IOException {
            while (true) {
                java.lang.Object object = objectInputStream.readObject();
                if (object != null) {
                    this.delegate.put(object, objectInputStream.readObject());
                } else {
                    return;
                }
            }
        }
    }

    private static final class SerializationProxy<K, V> extends com.google.common.collect.MapMakerInternalMap.AbstractSerializationProxy<K, V> {
        private static final long serialVersionUID = 3;

        SerializationProxy(com.google.common.collect.MapMakerInternalMap.Strength keyStrength, com.google.common.collect.MapMakerInternalMap.Strength valueStrength, com.google.common.base.Equivalence<java.lang.Object> keyEquivalence, com.google.common.base.Equivalence<java.lang.Object> valueEquivalence, int concurrencyLevel, java.util.concurrent.ConcurrentMap<K, V> delegate) {
            super(keyStrength, valueStrength, keyEquivalence, valueEquivalence, concurrencyLevel, delegate);
        }

        private void writeObject(java.io.ObjectOutputStream out) throws java.io.IOException {
            out.defaultWriteObject();
            writeMapTo(out);
        }

        private void readObject(java.io.ObjectInputStream in) throws java.lang.ClassNotFoundException, java.io.IOException {
            in.defaultReadObject();
            com.google.common.collect.MapMaker mapMaker = readMapMaker(in);
            this.delegate = mapMaker.makeMap();
            readEntries(in);
        }

        private java.lang.Object readResolve() {
            return this.delegate;
        }
    }
}
