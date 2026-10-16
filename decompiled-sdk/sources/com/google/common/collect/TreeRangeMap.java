package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class TreeRangeMap<K extends java.lang.Comparable, V> implements com.google.common.collect.RangeMap<K, V> {
    private static final com.google.common.collect.RangeMap EMPTY_SUB_RANGE_MAP = new com.google.common.collect.RangeMap() { // from class: com.google.common.collect.TreeRangeMap.1
        @Override // com.google.common.collect.RangeMap
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        public java.lang.Object get(java.lang.Comparable key) {
            return null;
        }

        @Override // com.google.common.collect.RangeMap
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        public java.util.Map.Entry<com.google.common.collect.Range, java.lang.Object> getEntry(java.lang.Comparable key) {
            return null;
        }

        @Override // com.google.common.collect.RangeMap
        public com.google.common.collect.Range span() {
            throw new java.util.NoSuchElementException();
        }

        @Override // com.google.common.collect.RangeMap
        public void put(com.google.common.collect.Range range, java.lang.Object value) {
            com.google.common.base.Preconditions.checkNotNull(range);
            java.lang.String strValueOf = java.lang.String.valueOf(range);
            throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 46).append("Cannot insert range ").append(strValueOf).append(" into an empty subRangeMap").toString());
        }

        @Override // com.google.common.collect.RangeMap
        public void putCoalescing(com.google.common.collect.Range range, java.lang.Object value) {
            com.google.common.base.Preconditions.checkNotNull(range);
            java.lang.String strValueOf = java.lang.String.valueOf(range);
            throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 46).append("Cannot insert range ").append(strValueOf).append(" into an empty subRangeMap").toString());
        }

        @Override // com.google.common.collect.RangeMap
        public void putAll(com.google.common.collect.RangeMap rangeMap) {
            if (!rangeMap.asMapOfRanges().isEmpty()) {
                throw new java.lang.IllegalArgumentException("Cannot putAll(nonEmptyRangeMap) into an empty subRangeMap");
            }
        }

        @Override // com.google.common.collect.RangeMap
        public void clear() {
        }

        @Override // com.google.common.collect.RangeMap
        public void remove(com.google.common.collect.Range range) {
            com.google.common.base.Preconditions.checkNotNull(range);
        }

        @Override // com.google.common.collect.RangeMap
        public java.util.Map<com.google.common.collect.Range, java.lang.Object> asMapOfRanges() {
            return java.util.Collections.emptyMap();
        }

        @Override // com.google.common.collect.RangeMap
        public java.util.Map<com.google.common.collect.Range, java.lang.Object> asDescendingMapOfRanges() {
            return java.util.Collections.emptyMap();
        }

        @Override // com.google.common.collect.RangeMap
        public com.google.common.collect.RangeMap subRangeMap(com.google.common.collect.Range range) {
            com.google.common.base.Preconditions.checkNotNull(range);
            return this;
        }
    };
    private final java.util.NavigableMap<com.google.common.collect.Cut<K>, com.google.common.collect.TreeRangeMap.RangeMapEntry<K, V>> entriesByLowerBound = com.google.common.collect.Maps.newTreeMap();

    public static <K extends java.lang.Comparable, V> com.google.common.collect.TreeRangeMap<K, V> create() {
        return new com.google.common.collect.TreeRangeMap<>();
    }

    private TreeRangeMap() {
    }

    private static final class RangeMapEntry<K extends java.lang.Comparable, V> extends com.google.common.collect.AbstractMapEntry<com.google.common.collect.Range<K>, V> {
        private final com.google.common.collect.Range<K> range;
        private final V value;

        RangeMapEntry(com.google.common.collect.Cut<K> lowerBound, com.google.common.collect.Cut<K> upperBound, V value) {
            this(com.google.common.collect.Range.create(lowerBound, upperBound), value);
        }

        RangeMapEntry(com.google.common.collect.Range<K> range, V value) {
            this.range = range;
            this.value = value;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public com.google.common.collect.Range<K> getKey() {
            return this.range;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public V getValue() {
            return this.value;
        }

        public boolean contains(K value) {
            return this.range.contains(value);
        }

        com.google.common.collect.Cut<K> getLowerBound() {
            return (com.google.common.collect.Cut<K>) this.range.lowerBound;
        }

        com.google.common.collect.Cut<K> getUpperBound() {
            return (com.google.common.collect.Cut<K>) this.range.upperBound;
        }
    }

    @Override // com.google.common.collect.RangeMap
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public V get(K key) {
        java.util.Map.Entry<com.google.common.collect.Range<K>, V> entry = getEntry(key);
        if (entry == null) {
            return null;
        }
        return entry.getValue();
    }

    @Override // com.google.common.collect.RangeMap
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public java.util.Map.Entry<com.google.common.collect.Range<K>, V> getEntry(K key) {
        java.util.Map.Entry<com.google.common.collect.Cut<K>, com.google.common.collect.TreeRangeMap.RangeMapEntry<K, V>> mapEntry = this.entriesByLowerBound.floorEntry(com.google.common.collect.Cut.belowValue(key));
        if (mapEntry != null && mapEntry.getValue().contains(key)) {
            return mapEntry.getValue();
        }
        return null;
    }

    @Override // com.google.common.collect.RangeMap
    public void put(com.google.common.collect.Range<K> range, V value) {
        if (!range.isEmpty()) {
            com.google.common.base.Preconditions.checkNotNull(value);
            remove(range);
            this.entriesByLowerBound.put(range.lowerBound, new com.google.common.collect.TreeRangeMap.RangeMapEntry(range, value));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.RangeMap
    public void putCoalescing(com.google.common.collect.Range<K> range, V value) {
        if (this.entriesByLowerBound.isEmpty()) {
            put(range, value);
        } else {
            com.google.common.collect.Range<K> coalescedRange = coalescedRange(range, com.google.common.base.Preconditions.checkNotNull(value));
            put(coalescedRange, value);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.common.collect.Range<K> coalescedRange(com.google.common.collect.Range<K> range, V v) {
        return coalesce(coalesce(range, v, this.entriesByLowerBound.lowerEntry(range.lowerBound)), v, this.entriesByLowerBound.floorEntry(range.upperBound));
    }

    private static <K extends java.lang.Comparable, V> com.google.common.collect.Range<K> coalesce(com.google.common.collect.Range<K> range, V v, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.util.Map.Entry<com.google.common.collect.Cut<K>, com.google.common.collect.TreeRangeMap.RangeMapEntry<K, V>> entry) {
        if (entry != null && entry.getValue().getKey().isConnected(range) && entry.getValue().getValue().equals(v)) {
            return (com.google.common.collect.Range<K>) range.span(entry.getValue().getKey());
        }
        return range;
    }

    @Override // com.google.common.collect.RangeMap
    public void putAll(com.google.common.collect.RangeMap<K, V> rangeMap) {
        for (java.util.Map.Entry<com.google.common.collect.Range<K>, V> entry : rangeMap.asMapOfRanges().entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.common.collect.RangeMap
    public void clear() {
        this.entriesByLowerBound.clear();
    }

    @Override // com.google.common.collect.RangeMap
    public com.google.common.collect.Range<K> span() {
        java.util.Map.Entry<com.google.common.collect.Cut<K>, com.google.common.collect.TreeRangeMap.RangeMapEntry<K, V>> firstEntry = this.entriesByLowerBound.firstEntry();
        java.util.Map.Entry<com.google.common.collect.Cut<K>, com.google.common.collect.TreeRangeMap.RangeMapEntry<K, V>> lastEntry = this.entriesByLowerBound.lastEntry();
        if (firstEntry == null) {
            throw new java.util.NoSuchElementException();
        }
        return com.google.common.collect.Range.create(firstEntry.getValue().getKey().lowerBound, lastEntry.getValue().getKey().upperBound);
    }

    private void putRangeMapEntry(com.google.common.collect.Cut<K> lowerBound, com.google.common.collect.Cut<K> upperBound, V value) {
        this.entriesByLowerBound.put(lowerBound, new com.google.common.collect.TreeRangeMap.RangeMapEntry(lowerBound, upperBound, value));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.RangeMap
    public void remove(com.google.common.collect.Range<K> range) {
        if (range.isEmpty()) {
            return;
        }
        java.util.Map.Entry entryLowerEntry = this.entriesByLowerBound.lowerEntry(range.lowerBound);
        if (entryLowerEntry != null) {
            com.google.common.collect.TreeRangeMap.RangeMapEntry rangeMapEntry = (com.google.common.collect.TreeRangeMap.RangeMapEntry) entryLowerEntry.getValue();
            if (rangeMapEntry.getUpperBound().compareTo((com.google.common.collect.Cut) range.lowerBound) > 0) {
                if (rangeMapEntry.getUpperBound().compareTo((com.google.common.collect.Cut) range.upperBound) > 0) {
                    putRangeMapEntry(range.upperBound, rangeMapEntry.getUpperBound(), ((com.google.common.collect.TreeRangeMap.RangeMapEntry) entryLowerEntry.getValue()).getValue());
                }
                putRangeMapEntry(rangeMapEntry.getLowerBound(), range.lowerBound, ((com.google.common.collect.TreeRangeMap.RangeMapEntry) entryLowerEntry.getValue()).getValue());
            }
        }
        java.util.Map.Entry entryLowerEntry2 = this.entriesByLowerBound.lowerEntry(range.upperBound);
        if (entryLowerEntry2 != null) {
            com.google.common.collect.TreeRangeMap.RangeMapEntry rangeMapEntry2 = (com.google.common.collect.TreeRangeMap.RangeMapEntry) entryLowerEntry2.getValue();
            if (rangeMapEntry2.getUpperBound().compareTo((com.google.common.collect.Cut) range.upperBound) > 0) {
                putRangeMapEntry(range.upperBound, rangeMapEntry2.getUpperBound(), ((com.google.common.collect.TreeRangeMap.RangeMapEntry) entryLowerEntry2.getValue()).getValue());
            }
        }
        this.entriesByLowerBound.subMap(range.lowerBound, range.upperBound).clear();
    }

    @Override // com.google.common.collect.RangeMap
    public java.util.Map<com.google.common.collect.Range<K>, V> asMapOfRanges() {
        return new com.google.common.collect.TreeRangeMap.AsMapOfRanges(this.entriesByLowerBound.values());
    }

    @Override // com.google.common.collect.RangeMap
    public java.util.Map<com.google.common.collect.Range<K>, V> asDescendingMapOfRanges() {
        return new com.google.common.collect.TreeRangeMap.AsMapOfRanges(this.entriesByLowerBound.descendingMap().values());
    }

    private final class AsMapOfRanges extends com.google.common.collect.Maps.IteratorBasedAbstractMap<com.google.common.collect.Range<K>, V> {
        final java.lang.Iterable<java.util.Map.Entry<com.google.common.collect.Range<K>, V>> entryIterable;

        AsMapOfRanges(java.lang.Iterable<com.google.common.collect.TreeRangeMap.RangeMapEntry<K, V>> entryIterable) {
            this.entryIterable = entryIterable;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
            return get(key) != null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
            if (key instanceof com.google.common.collect.Range) {
                com.google.common.collect.Range<?> range = (com.google.common.collect.Range) key;
                com.google.common.collect.TreeRangeMap.RangeMapEntry<K, V> rangeMapEntry = (com.google.common.collect.TreeRangeMap.RangeMapEntry) com.google.common.collect.TreeRangeMap.this.entriesByLowerBound.get(range.lowerBound);
                if (rangeMapEntry != null && rangeMapEntry.getKey().equals(range)) {
                    return rangeMapEntry.getValue();
                }
                return null;
            }
            return null;
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap, java.util.AbstractMap, java.util.Map
        public int size() {
            return com.google.common.collect.TreeRangeMap.this.entriesByLowerBound.size();
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap
        java.util.Iterator<java.util.Map.Entry<com.google.common.collect.Range<K>, V>> entryIterator() {
            return this.entryIterable.iterator();
        }
    }

    @Override // com.google.common.collect.RangeMap
    public com.google.common.collect.RangeMap<K, V> subRangeMap(com.google.common.collect.Range<K> subRange) {
        if (subRange.equals(com.google.common.collect.Range.all())) {
            return this;
        }
        return new com.google.common.collect.TreeRangeMap.SubRangeMap(subRange);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.common.collect.RangeMap<K, V> emptySubRangeMap() {
        return EMPTY_SUB_RANGE_MAP;
    }

    private class SubRangeMap implements com.google.common.collect.RangeMap<K, V> {
        private final com.google.common.collect.Range<K> subRange;

        SubRangeMap(com.google.common.collect.Range<K> subRange) {
            this.subRange = subRange;
        }

        @Override // com.google.common.collect.RangeMap
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        public V get(K k) {
            if (this.subRange.contains(k)) {
                return (V) com.google.common.collect.TreeRangeMap.this.get(k);
            }
            return null;
        }

        @Override // com.google.common.collect.RangeMap
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        public java.util.Map.Entry<com.google.common.collect.Range<K>, V> getEntry(K k) {
            java.util.Map.Entry<com.google.common.collect.Range<K>, V> entry;
            if (this.subRange.contains(k) && (entry = com.google.common.collect.TreeRangeMap.this.getEntry(k)) != null) {
                return com.google.common.collect.Maps.immutableEntry(entry.getKey().intersection(this.subRange), entry.getValue());
            }
            return null;
        }

        @Override // com.google.common.collect.RangeMap
        public com.google.common.collect.Range<K> span() {
            com.google.common.collect.Cut cut;
            com.google.common.collect.Cut upperBound;
            java.util.Map.Entry<com.google.common.collect.Cut<K>, com.google.common.collect.TreeRangeMap.RangeMapEntry<K, V>> lowerEntry = com.google.common.collect.TreeRangeMap.this.entriesByLowerBound.floorEntry(this.subRange.lowerBound);
            if (lowerEntry == null || lowerEntry.getValue().getUpperBound().compareTo((com.google.common.collect.Cut) this.subRange.lowerBound) <= 0) {
                cut = (com.google.common.collect.Cut) com.google.common.collect.TreeRangeMap.this.entriesByLowerBound.ceilingKey(this.subRange.lowerBound);
                if (cut == null || cut.compareTo((com.google.common.collect.Cut) this.subRange.upperBound) >= 0) {
                    throw new java.util.NoSuchElementException();
                }
            } else {
                cut = this.subRange.lowerBound;
            }
            java.util.Map.Entry<com.google.common.collect.Cut<K>, com.google.common.collect.TreeRangeMap.RangeMapEntry<K, V>> upperEntry = com.google.common.collect.TreeRangeMap.this.entriesByLowerBound.lowerEntry(this.subRange.upperBound);
            if (upperEntry == null) {
                throw new java.util.NoSuchElementException();
            }
            if (upperEntry.getValue().getUpperBound().compareTo((com.google.common.collect.Cut) this.subRange.upperBound) >= 0) {
                upperBound = this.subRange.upperBound;
            } else {
                upperBound = upperEntry.getValue().getUpperBound();
            }
            return com.google.common.collect.Range.create(cut, upperBound);
        }

        @Override // com.google.common.collect.RangeMap
        public void put(com.google.common.collect.Range<K> range, V value) {
            com.google.common.base.Preconditions.checkArgument(this.subRange.encloses(range), "Cannot put range %s into a subRangeMap(%s)", range, this.subRange);
            com.google.common.collect.TreeRangeMap.this.put(range, value);
        }

        @Override // com.google.common.collect.RangeMap
        public void putCoalescing(com.google.common.collect.Range<K> range, V value) {
            if (!com.google.common.collect.TreeRangeMap.this.entriesByLowerBound.isEmpty() && this.subRange.encloses(range)) {
                com.google.common.collect.Range<K> coalescedRange = com.google.common.collect.TreeRangeMap.this.coalescedRange(range, com.google.common.base.Preconditions.checkNotNull(value));
                put(coalescedRange.intersection(this.subRange), value);
            } else {
                put(range, value);
            }
        }

        @Override // com.google.common.collect.RangeMap
        public void putAll(com.google.common.collect.RangeMap<K, V> rangeMap) {
            if (rangeMap.asMapOfRanges().isEmpty()) {
                return;
            }
            com.google.common.collect.Range<K> span = rangeMap.span();
            com.google.common.base.Preconditions.checkArgument(this.subRange.encloses(span), "Cannot putAll rangeMap with span %s into a subRangeMap(%s)", span, this.subRange);
            com.google.common.collect.TreeRangeMap.this.putAll(rangeMap);
        }

        @Override // com.google.common.collect.RangeMap
        public void clear() {
            com.google.common.collect.TreeRangeMap.this.remove(this.subRange);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.RangeMap
        public void remove(com.google.common.collect.Range<K> range) {
            if (range.isConnected(this.subRange)) {
                com.google.common.collect.TreeRangeMap.this.remove(range.intersection(this.subRange));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.RangeMap
        public com.google.common.collect.RangeMap<K, V> subRangeMap(com.google.common.collect.Range<K> range) {
            if (!range.isConnected(this.subRange)) {
                return com.google.common.collect.TreeRangeMap.this.emptySubRangeMap();
            }
            return com.google.common.collect.TreeRangeMap.this.subRangeMap(range.intersection(this.subRange));
        }

        @Override // com.google.common.collect.RangeMap
        public java.util.Map<com.google.common.collect.Range<K>, V> asMapOfRanges() {
            return new com.google.common.collect.TreeRangeMap.SubRangeMap.SubRangeMapAsMap();
        }

        @Override // com.google.common.collect.RangeMap
        public java.util.Map<com.google.common.collect.Range<K>, V> asDescendingMapOfRanges() {
            return new com.google.common.collect.TreeRangeMap<K, V>.SubRangeMap.SubRangeMapAsMap() { // from class: com.google.common.collect.TreeRangeMap.SubRangeMap.1
                @Override // com.google.common.collect.TreeRangeMap.SubRangeMap.SubRangeMapAsMap
                java.util.Iterator<java.util.Map.Entry<com.google.common.collect.Range<K>, V>> entryIterator() {
                    if (com.google.common.collect.TreeRangeMap.SubRangeMap.this.subRange.isEmpty()) {
                        return com.google.common.collect.Iterators.emptyIterator();
                    }
                    final java.util.Iterator<V> it = com.google.common.collect.TreeRangeMap.this.entriesByLowerBound.headMap(com.google.common.collect.TreeRangeMap.SubRangeMap.this.subRange.upperBound, false).descendingMap().values().iterator();
                    return new com.google.common.collect.AbstractIterator<java.util.Map.Entry<com.google.common.collect.Range<K>, V>>() { // from class: com.google.common.collect.TreeRangeMap.SubRangeMap.1.1
                        /* JADX INFO: Access modifiers changed from: protected */
                        @Override // com.google.common.collect.AbstractIterator
                        public java.util.Map.Entry<com.google.common.collect.Range<K>, V> computeNext() {
                            if (it.hasNext()) {
                                com.google.common.collect.TreeRangeMap.RangeMapEntry<K, V> entry = (com.google.common.collect.TreeRangeMap.RangeMapEntry) it.next();
                                if (entry.getUpperBound().compareTo((com.google.common.collect.Cut) com.google.common.collect.TreeRangeMap.SubRangeMap.this.subRange.lowerBound) > 0) {
                                    return com.google.common.collect.Maps.immutableEntry(entry.getKey().intersection(com.google.common.collect.TreeRangeMap.SubRangeMap.this.subRange), entry.getValue());
                                }
                                return (java.util.Map.Entry) endOfData();
                            }
                            return (java.util.Map.Entry) endOfData();
                        }
                    };
                }
            };
        }

        @Override // com.google.common.collect.RangeMap
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
            if (o instanceof com.google.common.collect.RangeMap) {
                com.google.common.collect.RangeMap<?, ?> rangeMap = (com.google.common.collect.RangeMap) o;
                return asMapOfRanges().equals(rangeMap.asMapOfRanges());
            }
            return false;
        }

        @Override // com.google.common.collect.RangeMap
        public int hashCode() {
            return asMapOfRanges().hashCode();
        }

        @Override // com.google.common.collect.RangeMap
        public java.lang.String toString() {
            return asMapOfRanges().toString();
        }

        class SubRangeMapAsMap extends java.util.AbstractMap<com.google.common.collect.Range<K>, V> {
            SubRangeMapAsMap() {
            }

            @Override // java.util.AbstractMap, java.util.Map
            public boolean containsKey(java.lang.Object key) {
                return get(key) != null;
            }

            @Override // java.util.AbstractMap, java.util.Map
            public V get(java.lang.Object key) {
                try {
                    if (key instanceof com.google.common.collect.Range) {
                        com.google.common.collect.Range<K> r = (com.google.common.collect.Range) key;
                        if (com.google.common.collect.TreeRangeMap.SubRangeMap.this.subRange.encloses(r) && !r.isEmpty()) {
                            com.google.common.collect.TreeRangeMap.RangeMapEntry<K, V> candidate = null;
                            if (r.lowerBound.compareTo((com.google.common.collect.Cut) com.google.common.collect.TreeRangeMap.SubRangeMap.this.subRange.lowerBound) == 0) {
                                java.util.Map.Entry<com.google.common.collect.Cut<K>, com.google.common.collect.TreeRangeMap.RangeMapEntry<K, V>> entry = com.google.common.collect.TreeRangeMap.this.entriesByLowerBound.floorEntry(r.lowerBound);
                                if (entry != null) {
                                    candidate = entry.getValue();
                                }
                            } else {
                                candidate = (com.google.common.collect.TreeRangeMap.RangeMapEntry) com.google.common.collect.TreeRangeMap.this.entriesByLowerBound.get(r.lowerBound);
                            }
                            if (candidate != null && candidate.getKey().isConnected(com.google.common.collect.TreeRangeMap.SubRangeMap.this.subRange) && candidate.getKey().intersection(com.google.common.collect.TreeRangeMap.SubRangeMap.this.subRange).equals(r)) {
                                return candidate.getValue();
                            }
                        }
                        return null;
                    }
                    return null;
                } catch (java.lang.ClassCastException e) {
                    return null;
                }
            }

            @Override // java.util.AbstractMap, java.util.Map
            public V remove(java.lang.Object obj) {
                V v = (V) get(obj);
                if (v != null) {
                    com.google.common.collect.TreeRangeMap.this.remove((com.google.common.collect.Range) obj);
                    return v;
                }
                return null;
            }

            @Override // java.util.AbstractMap, java.util.Map
            public void clear() {
                com.google.common.collect.TreeRangeMap.SubRangeMap.this.clear();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public boolean removeEntryIf(com.google.common.base.Predicate<? super java.util.Map.Entry<com.google.common.collect.Range<K>, V>> predicate) {
                java.util.List<com.google.common.collect.Range<K>> toRemove = com.google.common.collect.Lists.newArrayList();
                for (java.util.Map.Entry<com.google.common.collect.Range<K>, V> entry : entrySet()) {
                    if (predicate.apply(entry)) {
                        toRemove.add(entry.getKey());
                    }
                }
                for (com.google.common.collect.Range<K> range : toRemove) {
                    com.google.common.collect.TreeRangeMap.this.remove(range);
                }
                return !toRemove.isEmpty();
            }

            @Override // java.util.AbstractMap, java.util.Map
            public java.util.Set<com.google.common.collect.Range<K>> keySet() {
                return new com.google.common.collect.Maps.KeySet<com.google.common.collect.Range<K>, V>(this) { // from class: com.google.common.collect.TreeRangeMap.SubRangeMap.SubRangeMapAsMap.1
                    @Override // com.google.common.collect.Maps.KeySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                    public boolean remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
                        return com.google.common.collect.TreeRangeMap.SubRangeMap.SubRangeMapAsMap.this.remove(o) != null;
                    }

                    @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                    public boolean retainAll(java.util.Collection<?> c) {
                        return com.google.common.collect.TreeRangeMap.SubRangeMap.SubRangeMapAsMap.this.removeEntryIf(com.google.common.base.Predicates.compose(com.google.common.base.Predicates.not(com.google.common.base.Predicates.in(c)), com.google.common.collect.Maps.keyFunction()));
                    }
                };
            }

            @Override // java.util.AbstractMap, java.util.Map
            public java.util.Set<java.util.Map.Entry<com.google.common.collect.Range<K>, V>> entrySet() {
                return new com.google.common.collect.Maps.EntrySet<com.google.common.collect.Range<K>, V>() { // from class: com.google.common.collect.TreeRangeMap.SubRangeMap.SubRangeMapAsMap.2
                    @Override // com.google.common.collect.Maps.EntrySet
                    java.util.Map<com.google.common.collect.Range<K>, V> map() {
                        return com.google.common.collect.TreeRangeMap.SubRangeMap.SubRangeMapAsMap.this;
                    }

                    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                    public java.util.Iterator<java.util.Map.Entry<com.google.common.collect.Range<K>, V>> iterator() {
                        return com.google.common.collect.TreeRangeMap.SubRangeMap.SubRangeMapAsMap.this.entryIterator();
                    }

                    @Override // com.google.common.collect.Maps.EntrySet, com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                    public boolean retainAll(java.util.Collection<?> c) {
                        return com.google.common.collect.TreeRangeMap.SubRangeMap.SubRangeMapAsMap.this.removeEntryIf(com.google.common.base.Predicates.not(com.google.common.base.Predicates.in(c)));
                    }

                    @Override // com.google.common.collect.Maps.EntrySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                    public int size() {
                        return com.google.common.collect.Iterators.size(iterator());
                    }

                    @Override // com.google.common.collect.Maps.EntrySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                    public boolean isEmpty() {
                        return !iterator().hasNext();
                    }
                };
            }

            java.util.Iterator<java.util.Map.Entry<com.google.common.collect.Range<K>, V>> entryIterator() {
                if (com.google.common.collect.TreeRangeMap.SubRangeMap.this.subRange.isEmpty()) {
                    return com.google.common.collect.Iterators.emptyIterator();
                }
                final java.util.Iterator<V> it = com.google.common.collect.TreeRangeMap.this.entriesByLowerBound.tailMap((com.google.common.collect.Cut) com.google.common.base.MoreObjects.firstNonNull(com.google.common.collect.TreeRangeMap.this.entriesByLowerBound.floorKey(com.google.common.collect.TreeRangeMap.SubRangeMap.this.subRange.lowerBound), com.google.common.collect.TreeRangeMap.SubRangeMap.this.subRange.lowerBound), true).values().iterator();
                return new com.google.common.collect.AbstractIterator<java.util.Map.Entry<com.google.common.collect.Range<K>, V>>() { // from class: com.google.common.collect.TreeRangeMap.SubRangeMap.SubRangeMapAsMap.3
                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // com.google.common.collect.AbstractIterator
                    public java.util.Map.Entry<com.google.common.collect.Range<K>, V> computeNext() {
                        while (it.hasNext()) {
                            com.google.common.collect.TreeRangeMap.RangeMapEntry<K, V> entry = (com.google.common.collect.TreeRangeMap.RangeMapEntry) it.next();
                            if (entry.getLowerBound().compareTo((com.google.common.collect.Cut) com.google.common.collect.TreeRangeMap.SubRangeMap.this.subRange.upperBound) < 0) {
                                if (entry.getUpperBound().compareTo((com.google.common.collect.Cut) com.google.common.collect.TreeRangeMap.SubRangeMap.this.subRange.lowerBound) > 0) {
                                    return com.google.common.collect.Maps.immutableEntry(entry.getKey().intersection(com.google.common.collect.TreeRangeMap.SubRangeMap.this.subRange), entry.getValue());
                                }
                            } else {
                                return (java.util.Map.Entry) endOfData();
                            }
                        }
                        return (java.util.Map.Entry) endOfData();
                    }
                };
            }

            @Override // java.util.AbstractMap, java.util.Map
            public java.util.Collection<V> values() {
                return new com.google.common.collect.Maps.Values<com.google.common.collect.Range<K>, V>(this) { // from class: com.google.common.collect.TreeRangeMap.SubRangeMap.SubRangeMapAsMap.4
                    @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
                    public boolean removeAll(java.util.Collection<?> c) {
                        return com.google.common.collect.TreeRangeMap.SubRangeMap.SubRangeMapAsMap.this.removeEntryIf(com.google.common.base.Predicates.compose(com.google.common.base.Predicates.in(c), com.google.common.collect.Maps.valueFunction()));
                    }

                    @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
                    public boolean retainAll(java.util.Collection<?> c) {
                        return com.google.common.collect.TreeRangeMap.SubRangeMap.SubRangeMapAsMap.this.removeEntryIf(com.google.common.base.Predicates.compose(com.google.common.base.Predicates.not(com.google.common.base.Predicates.in(c)), com.google.common.collect.Maps.valueFunction()));
                    }
                };
            }
        }
    }

    @Override // com.google.common.collect.RangeMap
    public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
        if (o instanceof com.google.common.collect.RangeMap) {
            com.google.common.collect.RangeMap<?, ?> rangeMap = (com.google.common.collect.RangeMap) o;
            return asMapOfRanges().equals(rangeMap.asMapOfRanges());
        }
        return false;
    }

    @Override // com.google.common.collect.RangeMap
    public int hashCode() {
        return asMapOfRanges().hashCode();
    }

    @Override // com.google.common.collect.RangeMap
    public java.lang.String toString() {
        return this.entriesByLowerBound.values().toString();
    }
}
