package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class TreeBasedTable<R, C, V> extends com.google.common.collect.StandardRowSortedTable<R, C, V> {
    private static final long serialVersionUID = 0;
    private final java.util.Comparator<? super C> columnComparator;

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ java.util.Set cellSet() {
        return super.cellSet();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.StandardTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ java.util.Map column(java.lang.Object obj) {
        return super.column(obj);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ java.util.Set columnKeySet() {
        return super.columnKeySet();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ java.util.Map columnMap() {
        return super.columnMap();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj2) {
        return super.contains(obj, obj2);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ boolean containsColumn(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        return super.containsColumn(obj);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ boolean containsRow(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        return super.containsRow(obj);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ boolean containsValue(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        return super.containsValue(obj);
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ java.lang.Object get(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj2) {
        return super.get(obj, obj2);
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ java.lang.Object put(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3) {
        return super.put(obj, obj2, obj3);
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ void putAll(com.google.common.collect.Table table) {
        super.putAll(table);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ java.lang.Object remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj2) {
        return super.remove(obj, obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.StandardTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ java.util.Map row(java.lang.Object obj) {
        return row((com.google.common.collect.TreeBasedTable<R, C, V>) obj);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // com.google.common.collect.AbstractTable
    public /* bridge */ /* synthetic */ java.lang.String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ java.util.Collection values() {
        return super.values();
    }

    private static class Factory<C, V> implements com.google.common.base.Supplier<java.util.TreeMap<C, V>>, java.io.Serializable {
        private static final long serialVersionUID = 0;
        final java.util.Comparator<? super C> comparator;

        Factory(java.util.Comparator<? super C> comparator) {
            this.comparator = comparator;
        }

        @Override // com.google.common.base.Supplier
        public java.util.TreeMap<C, V> get() {
            return new java.util.TreeMap<>(this.comparator);
        }
    }

    public static <R extends java.lang.Comparable, C extends java.lang.Comparable, V> com.google.common.collect.TreeBasedTable<R, C, V> create() {
        return new com.google.common.collect.TreeBasedTable<>(com.google.common.collect.Ordering.natural(), com.google.common.collect.Ordering.natural());
    }

    public static <R, C, V> com.google.common.collect.TreeBasedTable<R, C, V> create(java.util.Comparator<? super R> rowComparator, java.util.Comparator<? super C> columnComparator) {
        com.google.common.base.Preconditions.checkNotNull(rowComparator);
        com.google.common.base.Preconditions.checkNotNull(columnComparator);
        return new com.google.common.collect.TreeBasedTable<>(rowComparator, columnComparator);
    }

    public static <R, C, V> com.google.common.collect.TreeBasedTable<R, C, V> create(com.google.common.collect.TreeBasedTable<R, C, ? extends V> table) {
        com.google.common.collect.TreeBasedTable<R, C, V> result = new com.google.common.collect.TreeBasedTable<>(table.rowComparator(), table.columnComparator());
        result.putAll(table);
        return result;
    }

    TreeBasedTable(java.util.Comparator<? super R> rowComparator, java.util.Comparator<? super C> columnComparator) {
        super(new java.util.TreeMap(rowComparator), new com.google.common.collect.TreeBasedTable.Factory(columnComparator));
        this.columnComparator = columnComparator;
    }

    @java.lang.Deprecated
    public java.util.Comparator<? super R> rowComparator() {
        return rowKeySet().comparator();
    }

    @java.lang.Deprecated
    public java.util.Comparator<? super C> columnComparator() {
        return this.columnComparator;
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.Table
    public java.util.SortedMap<C, V> row(R rowKey) {
        return new com.google.common.collect.TreeBasedTable.TreeRow(this, rowKey);
    }

    private class TreeRow extends com.google.common.collect.StandardTable<R, C, V>.Row implements java.util.SortedMap<C, V> {

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        final C lowerBound;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        final C upperBound;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        transient java.util.SortedMap<C, V> wholeRow;

        TreeRow(com.google.common.collect.TreeBasedTable treeBasedTable, R rowKey) {
            this(rowKey, null, null);
        }

        TreeRow(R rowKey, @org.checkerframework.checker.nullness.compatqual.NullableDecl C lowerBound, @org.checkerframework.checker.nullness.compatqual.NullableDecl C upperBound) {
            super(rowKey);
            this.lowerBound = lowerBound;
            this.upperBound = upperBound;
            com.google.common.base.Preconditions.checkArgument(lowerBound == null || upperBound == null || compare(lowerBound, upperBound) <= 0);
        }

        @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public java.util.SortedSet<C> keySet() {
            return new com.google.common.collect.Maps.SortedKeySet(this);
        }

        @Override // java.util.SortedMap
        public java.util.Comparator<? super C> comparator() {
            return com.google.common.collect.TreeBasedTable.this.columnComparator();
        }

        int compare(java.lang.Object a, java.lang.Object b) {
            java.util.Comparator<java.lang.Object> cmp = comparator();
            return cmp.compare(a, b);
        }

        boolean rangeContains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
            C c;
            C c2;
            return o != null && ((c = this.lowerBound) == null || compare(c, o) <= 0) && ((c2 = this.upperBound) == null || compare(c2, o) > 0);
        }

        @Override // java.util.SortedMap
        public java.util.SortedMap<C, V> subMap(C fromKey, C toKey) {
            com.google.common.base.Preconditions.checkArgument(rangeContains(com.google.common.base.Preconditions.checkNotNull(fromKey)) && rangeContains(com.google.common.base.Preconditions.checkNotNull(toKey)));
            return new com.google.common.collect.TreeBasedTable.TreeRow(this.rowKey, fromKey, toKey);
        }

        @Override // java.util.SortedMap
        public java.util.SortedMap<C, V> headMap(C toKey) {
            com.google.common.base.Preconditions.checkArgument(rangeContains(com.google.common.base.Preconditions.checkNotNull(toKey)));
            return new com.google.common.collect.TreeBasedTable.TreeRow(this.rowKey, this.lowerBound, toKey);
        }

        @Override // java.util.SortedMap
        public java.util.SortedMap<C, V> tailMap(C fromKey) {
            com.google.common.base.Preconditions.checkArgument(rangeContains(com.google.common.base.Preconditions.checkNotNull(fromKey)));
            return new com.google.common.collect.TreeBasedTable.TreeRow(this.rowKey, fromKey, this.upperBound);
        }

        @Override // java.util.SortedMap
        public C firstKey() {
            java.util.SortedMap<C, V> backing = backingRowMap();
            if (backing == null) {
                throw new java.util.NoSuchElementException();
            }
            return backingRowMap().firstKey();
        }

        @Override // java.util.SortedMap
        public C lastKey() {
            java.util.SortedMap<C, V> backing = backingRowMap();
            if (backing == null) {
                throw new java.util.NoSuchElementException();
            }
            return backingRowMap().lastKey();
        }

        java.util.SortedMap<C, V> wholeRow() {
            java.util.SortedMap<C, V> sortedMap = this.wholeRow;
            if (sortedMap == null || (sortedMap.isEmpty() && com.google.common.collect.TreeBasedTable.this.backingMap.containsKey(this.rowKey))) {
                this.wholeRow = (java.util.SortedMap) com.google.common.collect.TreeBasedTable.this.backingMap.get(this.rowKey);
            }
            return this.wholeRow;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.StandardTable.Row
        public java.util.SortedMap<C, V> backingRowMap() {
            return (java.util.SortedMap) super.backingRowMap();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.StandardTable.Row
        public java.util.SortedMap<C, V> computeBackingRowMap() {
            java.util.SortedMap<C, V> map = wholeRow();
            if (map != null) {
                C c = this.lowerBound;
                if (c != null) {
                    map = map.tailMap(c);
                }
                C c2 = this.upperBound;
                if (c2 != null) {
                    return map.headMap(c2);
                }
                return map;
            }
            return null;
        }

        @Override // com.google.common.collect.StandardTable.Row
        void maintainEmptyInvariant() {
            if (wholeRow() != null && this.wholeRow.isEmpty()) {
                com.google.common.collect.TreeBasedTable.this.backingMap.remove(this.rowKey);
                this.wholeRow = null;
                this.backingRowMap = null;
            }
        }

        @Override // com.google.common.collect.StandardTable.Row, java.util.AbstractMap, java.util.Map
        public boolean containsKey(java.lang.Object key) {
            return rangeContains(key) && super.containsKey(key);
        }

        @Override // com.google.common.collect.StandardTable.Row, java.util.AbstractMap, java.util.Map
        public V put(C c, V v) {
            com.google.common.base.Preconditions.checkArgument(rangeContains(com.google.common.base.Preconditions.checkNotNull(c)));
            return (V) super.put(c, v);
        }
    }

    @Override // com.google.common.collect.StandardRowSortedTable, com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public java.util.SortedSet<R> rowKeySet() {
        return super.rowKeySet();
    }

    @Override // com.google.common.collect.StandardRowSortedTable, com.google.common.collect.StandardTable, com.google.common.collect.Table
    public java.util.SortedMap<R, java.util.Map<C, V>> rowMap() {
        return super.rowMap();
    }

    @Override // com.google.common.collect.StandardTable
    java.util.Iterator<C> createColumnKeyIterator() {
        final java.util.Comparator<? super C> comparator = columnComparator();
        final java.util.Iterator<C> merged = com.google.common.collect.Iterators.mergeSorted(com.google.common.collect.Iterables.transform(this.backingMap.values(), new com.google.common.base.Function<java.util.Map<C, V>, java.util.Iterator<C>>(this) { // from class: com.google.common.collect.TreeBasedTable.1
            @Override // com.google.common.base.Function
            public java.util.Iterator<C> apply(java.util.Map<C, V> input) {
                return input.keySet().iterator();
            }
        }), comparator);
        return new com.google.common.collect.AbstractIterator<C>(this) { // from class: com.google.common.collect.TreeBasedTable.2

            @org.checkerframework.checker.nullness.compatqual.NullableDecl
            C lastValue;

            @Override // com.google.common.collect.AbstractIterator
            protected C computeNext() {
                while (merged.hasNext()) {
                    C c = (C) merged.next();
                    C c2 = this.lastValue;
                    if (!(c2 != null && comparator.compare(c, c2) == 0)) {
                        this.lastValue = c;
                        return c;
                    }
                }
                this.lastValue = null;
                return endOfData();
            }
        };
    }
}
