package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
abstract class AbstractTable<R, C, V> implements com.google.common.collect.Table<R, C, V> {

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    @com.google.errorprone.annotations.concurrent.LazyInit
    private transient java.util.Set<com.google.common.collect.Table.Cell<R, C, V>> cellSet;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    @com.google.errorprone.annotations.concurrent.LazyInit
    private transient java.util.Collection<V> values;

    abstract java.util.Iterator<com.google.common.collect.Table.Cell<R, C, V>> cellIterator();

    AbstractTable() {
    }

    @Override // com.google.common.collect.Table
    public boolean containsRow(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object rowKey) {
        return com.google.common.collect.Maps.safeContainsKey(rowMap(), rowKey);
    }

    @Override // com.google.common.collect.Table
    public boolean containsColumn(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object columnKey) {
        return com.google.common.collect.Maps.safeContainsKey(columnMap(), columnKey);
    }

    @Override // com.google.common.collect.Table
    public java.util.Set<R> rowKeySet() {
        return rowMap().keySet();
    }

    @Override // com.google.common.collect.Table
    public java.util.Set<C> columnKeySet() {
        return columnMap().keySet();
    }

    @Override // com.google.common.collect.Table
    public boolean containsValue(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object value) {
        for (java.util.Map<C, V> row : rowMap().values()) {
            if (row.containsValue(value)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.collect.Table
    public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object rowKey, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object columnKey) {
        java.util.Map<C, V> row = (java.util.Map) com.google.common.collect.Maps.safeGet(rowMap(), rowKey);
        return row != null && com.google.common.collect.Maps.safeContainsKey(row, columnKey);
    }

    @Override // com.google.common.collect.Table
    public V get(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj2) {
        java.util.Map map = (java.util.Map) com.google.common.collect.Maps.safeGet(rowMap(), obj);
        if (map == null) {
            return null;
        }
        return (V) com.google.common.collect.Maps.safeGet(map, obj2);
    }

    @Override // com.google.common.collect.Table
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // com.google.common.collect.Table
    public void clear() {
        com.google.common.collect.Iterators.clear(cellSet().iterator());
    }

    @Override // com.google.common.collect.Table
    public V remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj2) {
        java.util.Map map = (java.util.Map) com.google.common.collect.Maps.safeGet(rowMap(), obj);
        if (map == null) {
            return null;
        }
        return (V) com.google.common.collect.Maps.safeRemove(map, obj2);
    }

    @Override // com.google.common.collect.Table
    public V put(R rowKey, C columnKey, V value) {
        return row(rowKey).put(columnKey, value);
    }

    @Override // com.google.common.collect.Table
    public void putAll(com.google.common.collect.Table<? extends R, ? extends C, ? extends V> table) {
        for (com.google.common.collect.Table.Cell<? extends R, ? extends C, ? extends V> cell : table.cellSet()) {
            put(cell.getRowKey(), cell.getColumnKey(), cell.getValue());
        }
    }

    @Override // com.google.common.collect.Table
    public java.util.Set<com.google.common.collect.Table.Cell<R, C, V>> cellSet() {
        java.util.Set<com.google.common.collect.Table.Cell<R, C, V>> result = this.cellSet;
        if (result != null) {
            return result;
        }
        java.util.Set<com.google.common.collect.Table.Cell<R, C, V>> setCreateCellSet = createCellSet();
        this.cellSet = setCreateCellSet;
        return setCreateCellSet;
    }

    java.util.Set<com.google.common.collect.Table.Cell<R, C, V>> createCellSet() {
        return new com.google.common.collect.AbstractTable.CellSet();
    }

    class CellSet extends java.util.AbstractSet<com.google.common.collect.Table.Cell<R, C, V>> {
        CellSet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(java.lang.Object o) {
            if (!(o instanceof com.google.common.collect.Table.Cell)) {
                return false;
            }
            com.google.common.collect.Table.Cell<?, ?, ?> cell = (com.google.common.collect.Table.Cell) o;
            java.util.Map<C, V> row = (java.util.Map) com.google.common.collect.Maps.safeGet(com.google.common.collect.AbstractTable.this.rowMap(), cell.getRowKey());
            return row != null && com.google.common.collect.Collections2.safeContains(row.entrySet(), com.google.common.collect.Maps.immutableEntry(cell.getColumnKey(), cell.getValue()));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
            if (!(o instanceof com.google.common.collect.Table.Cell)) {
                return false;
            }
            com.google.common.collect.Table.Cell<?, ?, ?> cell = (com.google.common.collect.Table.Cell) o;
            java.util.Map<C, V> row = (java.util.Map) com.google.common.collect.Maps.safeGet(com.google.common.collect.AbstractTable.this.rowMap(), cell.getRowKey());
            return row != null && com.google.common.collect.Collections2.safeRemove(row.entrySet(), com.google.common.collect.Maps.immutableEntry(cell.getColumnKey(), cell.getValue()));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            com.google.common.collect.AbstractTable.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public java.util.Iterator<com.google.common.collect.Table.Cell<R, C, V>> iterator() {
            return com.google.common.collect.AbstractTable.this.cellIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return com.google.common.collect.AbstractTable.this.size();
        }
    }

    @Override // com.google.common.collect.Table
    public java.util.Collection<V> values() {
        java.util.Collection<V> result = this.values;
        if (result != null) {
            return result;
        }
        java.util.Collection<V> collectionCreateValues = createValues();
        this.values = collectionCreateValues;
        return collectionCreateValues;
    }

    java.util.Collection<V> createValues() {
        return new com.google.common.collect.AbstractTable.Values();
    }

    java.util.Iterator<V> valuesIterator() {
        return new com.google.common.collect.TransformedIterator<com.google.common.collect.Table.Cell<R, C, V>, V>(this, cellSet().iterator()) { // from class: com.google.common.collect.AbstractTable.1
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.TransformedIterator
            public V transform(com.google.common.collect.Table.Cell<R, C, V> cell) {
                return cell.getValue();
            }
        };
    }

    class Values extends java.util.AbstractCollection<V> {
        Values() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public java.util.Iterator<V> iterator() {
            return com.google.common.collect.AbstractTable.this.valuesIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(java.lang.Object o) {
            return com.google.common.collect.AbstractTable.this.containsValue(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            com.google.common.collect.AbstractTable.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return com.google.common.collect.AbstractTable.this.size();
        }
    }

    @Override // com.google.common.collect.Table
    public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        return com.google.common.collect.Tables.equalsImpl(this, obj);
    }

    @Override // com.google.common.collect.Table
    public int hashCode() {
        return cellSet().hashCode();
    }

    public java.lang.String toString() {
        return rowMap().toString();
    }
}
