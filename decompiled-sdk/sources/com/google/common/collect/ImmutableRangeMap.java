package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class ImmutableRangeMap<K extends java.lang.Comparable<?>, V> implements com.google.common.collect.RangeMap<K, V>, java.io.Serializable {
    private static final com.google.common.collect.ImmutableRangeMap<java.lang.Comparable<?>, java.lang.Object> EMPTY = new com.google.common.collect.ImmutableRangeMap<>(com.google.common.collect.ImmutableList.of(), com.google.common.collect.ImmutableList.of());
    private static final long serialVersionUID = 0;
    private final transient com.google.common.collect.ImmutableList<com.google.common.collect.Range<K>> ranges;
    private final transient com.google.common.collect.ImmutableList<V> values;

    public static <K extends java.lang.Comparable<?>, V> com.google.common.collect.ImmutableRangeMap<K, V> of() {
        return (com.google.common.collect.ImmutableRangeMap<K, V>) EMPTY;
    }

    public static <K extends java.lang.Comparable<?>, V> com.google.common.collect.ImmutableRangeMap<K, V> of(com.google.common.collect.Range<K> range, V value) {
        return new com.google.common.collect.ImmutableRangeMap<>(com.google.common.collect.ImmutableList.of(range), com.google.common.collect.ImmutableList.of(value));
    }

    public static <K extends java.lang.Comparable<?>, V> com.google.common.collect.ImmutableRangeMap<K, V> copyOf(com.google.common.collect.RangeMap<K, ? extends V> rangeMap) {
        if (rangeMap instanceof com.google.common.collect.ImmutableRangeMap) {
            return (com.google.common.collect.ImmutableRangeMap) rangeMap;
        }
        java.util.Map<com.google.common.collect.Range<K>, ? extends V> map = rangeMap.asMapOfRanges();
        com.google.common.collect.ImmutableList.Builder<com.google.common.collect.Range<K>> rangesBuilder = new com.google.common.collect.ImmutableList.Builder<>(map.size());
        com.google.common.collect.ImmutableList.Builder<V> valuesBuilder = new com.google.common.collect.ImmutableList.Builder<>(map.size());
        for (java.util.Map.Entry<com.google.common.collect.Range<K>, ? extends V> entry : map.entrySet()) {
            rangesBuilder.add((com.google.common.collect.ImmutableList.Builder<com.google.common.collect.Range<K>>) entry.getKey());
            valuesBuilder.add((com.google.common.collect.ImmutableList.Builder<V>) entry.getValue());
        }
        return new com.google.common.collect.ImmutableRangeMap<>(rangesBuilder.build(), valuesBuilder.build());
    }

    public static <K extends java.lang.Comparable<?>, V> com.google.common.collect.ImmutableRangeMap.Builder<K, V> builder() {
        return new com.google.common.collect.ImmutableRangeMap.Builder<>();
    }

    @com.google.errorprone.annotations.DoNotMock
    public static final class Builder<K extends java.lang.Comparable<?>, V> {
        private final java.util.List<java.util.Map.Entry<com.google.common.collect.Range<K>, V>> entries = com.google.common.collect.Lists.newArrayList();

        public com.google.common.collect.ImmutableRangeMap.Builder<K, V> put(com.google.common.collect.Range<K> range, V value) {
            com.google.common.base.Preconditions.checkNotNull(range);
            com.google.common.base.Preconditions.checkNotNull(value);
            com.google.common.base.Preconditions.checkArgument(!range.isEmpty(), "Range must not be empty, but was %s", range);
            this.entries.add(com.google.common.collect.Maps.immutableEntry(range, value));
            return this;
        }

        public com.google.common.collect.ImmutableRangeMap.Builder<K, V> putAll(com.google.common.collect.RangeMap<K, ? extends V> rangeMap) {
            for (java.util.Map.Entry<com.google.common.collect.Range<K>, ? extends V> entry : rangeMap.asMapOfRanges().entrySet()) {
                put(entry.getKey(), entry.getValue());
            }
            return this;
        }

        public com.google.common.collect.ImmutableRangeMap<K, V> build() {
            java.util.Collections.sort(this.entries, com.google.common.collect.Range.rangeLexOrdering().onKeys());
            com.google.common.collect.ImmutableList.Builder builder = new com.google.common.collect.ImmutableList.Builder(this.entries.size());
            com.google.common.collect.ImmutableList.Builder builder2 = new com.google.common.collect.ImmutableList.Builder(this.entries.size());
            for (int i = 0; i < this.entries.size(); i++) {
                com.google.common.collect.Range<K> key = this.entries.get(i).getKey();
                if (i > 0) {
                    com.google.common.collect.Range<K> key2 = this.entries.get(i - 1).getKey();
                    if (key.isConnected(key2) && !key.intersection(key2).isEmpty()) {
                        java.lang.String strValueOf = java.lang.String.valueOf(key2);
                        java.lang.String strValueOf2 = java.lang.String.valueOf(key);
                        throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 47 + java.lang.String.valueOf(strValueOf2).length()).append("Overlapping ranges: range ").append(strValueOf).append(" overlaps with entry ").append(strValueOf2).toString());
                    }
                }
                builder.add((com.google.common.collect.ImmutableList.Builder) key);
                builder2.add((com.google.common.collect.ImmutableList.Builder) this.entries.get(i).getValue());
            }
            return new com.google.common.collect.ImmutableRangeMap<>(builder.build(), builder2.build());
        }
    }

    ImmutableRangeMap(com.google.common.collect.ImmutableList<com.google.common.collect.Range<K>> ranges, com.google.common.collect.ImmutableList<V> values) {
        this.ranges = ranges;
        this.values = values;
    }

    @Override // com.google.common.collect.RangeMap
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public V get(K key) {
        int index = com.google.common.collect.SortedLists.binarySearch(this.ranges, (com.google.common.base.Function<? super E, com.google.common.collect.Cut>) com.google.common.collect.Range.lowerBoundFn(), com.google.common.collect.Cut.belowValue(key), com.google.common.collect.SortedLists.KeyPresentBehavior.ANY_PRESENT, com.google.common.collect.SortedLists.KeyAbsentBehavior.NEXT_LOWER);
        if (index == -1) {
            return null;
        }
        com.google.common.collect.Range<K> range = this.ranges.get(index);
        if (range.contains(key)) {
            return this.values.get(index);
        }
        return null;
    }

    @Override // com.google.common.collect.RangeMap
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public java.util.Map.Entry<com.google.common.collect.Range<K>, V> getEntry(K key) {
        int index = com.google.common.collect.SortedLists.binarySearch(this.ranges, (com.google.common.base.Function<? super E, com.google.common.collect.Cut>) com.google.common.collect.Range.lowerBoundFn(), com.google.common.collect.Cut.belowValue(key), com.google.common.collect.SortedLists.KeyPresentBehavior.ANY_PRESENT, com.google.common.collect.SortedLists.KeyAbsentBehavior.NEXT_LOWER);
        if (index == -1) {
            return null;
        }
        com.google.common.collect.Range<K> range = this.ranges.get(index);
        if (range.contains(key)) {
            return com.google.common.collect.Maps.immutableEntry(range, this.values.get(index));
        }
        return null;
    }

    @Override // com.google.common.collect.RangeMap
    public com.google.common.collect.Range<K> span() {
        if (this.ranges.isEmpty()) {
            throw new java.util.NoSuchElementException();
        }
        com.google.common.collect.Range<K> firstRange = this.ranges.get(0);
        com.google.common.collect.Range<K> lastRange = this.ranges.get(r1.size() - 1);
        return com.google.common.collect.Range.create(firstRange.lowerBound, lastRange.upperBound);
    }

    @Override // com.google.common.collect.RangeMap
    @java.lang.Deprecated
    public void put(com.google.common.collect.Range<K> range, V value) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.RangeMap
    @java.lang.Deprecated
    public void putCoalescing(com.google.common.collect.Range<K> range, V value) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.RangeMap
    @java.lang.Deprecated
    public void putAll(com.google.common.collect.RangeMap<K, V> rangeMap) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.RangeMap
    @java.lang.Deprecated
    public void clear() {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.RangeMap
    @java.lang.Deprecated
    public void remove(com.google.common.collect.Range<K> range) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.RangeMap
    public com.google.common.collect.ImmutableMap<com.google.common.collect.Range<K>, V> asMapOfRanges() {
        if (this.ranges.isEmpty()) {
            return com.google.common.collect.ImmutableMap.of();
        }
        com.google.common.collect.RegularImmutableSortedSet<com.google.common.collect.Range<K>> rangeSet = new com.google.common.collect.RegularImmutableSortedSet<>(this.ranges, com.google.common.collect.Range.rangeLexOrdering());
        return new com.google.common.collect.ImmutableSortedMap(rangeSet, this.values);
    }

    @Override // com.google.common.collect.RangeMap
    public com.google.common.collect.ImmutableMap<com.google.common.collect.Range<K>, V> asDescendingMapOfRanges() {
        if (this.ranges.isEmpty()) {
            return com.google.common.collect.ImmutableMap.of();
        }
        com.google.common.collect.RegularImmutableSortedSet<com.google.common.collect.Range<K>> rangeSet = new com.google.common.collect.RegularImmutableSortedSet<>(this.ranges.reverse(), com.google.common.collect.Range.rangeLexOrdering().reverse());
        return new com.google.common.collect.ImmutableSortedMap(rangeSet, this.values.reverse());
    }

    @Override // com.google.common.collect.RangeMap
    public com.google.common.collect.ImmutableRangeMap<K, V> subRangeMap(final com.google.common.collect.Range<K> range) {
        if (((com.google.common.collect.Range) com.google.common.base.Preconditions.checkNotNull(range)).isEmpty()) {
            return of();
        }
        if (this.ranges.isEmpty() || range.encloses(span())) {
            return this;
        }
        final int iBinarySearch = com.google.common.collect.SortedLists.binarySearch(this.ranges, (com.google.common.base.Function<? super E, java.lang.Comparable>) com.google.common.collect.Range.upperBoundFn(), range.lowerBound, com.google.common.collect.SortedLists.KeyPresentBehavior.FIRST_AFTER, com.google.common.collect.SortedLists.KeyAbsentBehavior.NEXT_HIGHER);
        int iBinarySearch2 = com.google.common.collect.SortedLists.binarySearch(this.ranges, (com.google.common.base.Function<? super E, java.lang.Comparable>) com.google.common.collect.Range.lowerBoundFn(), range.upperBound, com.google.common.collect.SortedLists.KeyPresentBehavior.ANY_PRESENT, com.google.common.collect.SortedLists.KeyAbsentBehavior.NEXT_HIGHER);
        if (iBinarySearch >= iBinarySearch2) {
            return of();
        }
        final int i = iBinarySearch2 - iBinarySearch;
        return (com.google.common.collect.ImmutableRangeMap<K, V>) new com.google.common.collect.ImmutableRangeMap<K, V>(this, new com.google.common.collect.ImmutableList<com.google.common.collect.Range<K>>() { // from class: com.google.common.collect.ImmutableRangeMap.1
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return i;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.List
            public com.google.common.collect.Range<K> get(int index) {
                com.google.common.base.Preconditions.checkElementIndex(index, i);
                return (index == 0 || index == i + (-1)) ? ((com.google.common.collect.Range) com.google.common.collect.ImmutableRangeMap.this.ranges.get(iBinarySearch + index)).intersection(range) : (com.google.common.collect.Range) com.google.common.collect.ImmutableRangeMap.this.ranges.get(iBinarySearch + index);
            }

            @Override // com.google.common.collect.ImmutableCollection
            boolean isPartialView() {
                return true;
            }
        }, this.values.subList(iBinarySearch, iBinarySearch2)) { // from class: com.google.common.collect.ImmutableRangeMap.2
            @Override // com.google.common.collect.ImmutableRangeMap, com.google.common.collect.RangeMap
            public /* bridge */ /* synthetic */ java.util.Map asDescendingMapOfRanges() {
                return super.asDescendingMapOfRanges();
            }

            @Override // com.google.common.collect.ImmutableRangeMap, com.google.common.collect.RangeMap
            public /* bridge */ /* synthetic */ java.util.Map asMapOfRanges() {
                return super.asMapOfRanges();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.ImmutableRangeMap, com.google.common.collect.RangeMap
            public com.google.common.collect.ImmutableRangeMap<K, V> subRangeMap(com.google.common.collect.Range<K> subRange) {
                if (range.isConnected(subRange)) {
                    return this.subRangeMap((com.google.common.collect.Range) subRange.intersection(range));
                }
                return com.google.common.collect.ImmutableRangeMap.of();
            }
        };
    }

    @Override // com.google.common.collect.RangeMap
    public int hashCode() {
        return asMapOfRanges().hashCode();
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
    public java.lang.String toString() {
        return asMapOfRanges().toString();
    }

    private static class SerializedForm<K extends java.lang.Comparable<?>, V> implements java.io.Serializable {
        private static final long serialVersionUID = 0;
        private final com.google.common.collect.ImmutableMap<com.google.common.collect.Range<K>, V> mapOfRanges;

        SerializedForm(com.google.common.collect.ImmutableMap<com.google.common.collect.Range<K>, V> mapOfRanges) {
            this.mapOfRanges = mapOfRanges;
        }

        java.lang.Object readResolve() {
            if (this.mapOfRanges.isEmpty()) {
                return com.google.common.collect.ImmutableRangeMap.of();
            }
            return createRangeMap();
        }

        java.lang.Object createRangeMap() {
            com.google.common.collect.ImmutableRangeMap.Builder<K, V> builder = new com.google.common.collect.ImmutableRangeMap.Builder<>();
            com.google.common.collect.UnmodifiableIterator<java.util.Map.Entry<com.google.common.collect.Range<K>, V>> it = this.mapOfRanges.entrySet().iterator();
            while (it.hasNext()) {
                java.util.Map.Entry<com.google.common.collect.Range<K>, V> entry = it.next();
                builder.put(entry.getKey(), entry.getValue());
            }
            return builder.build();
        }
    }

    java.lang.Object writeReplace() {
        return new com.google.common.collect.ImmutableRangeMap.SerializedForm(asMapOfRanges());
    }
}
