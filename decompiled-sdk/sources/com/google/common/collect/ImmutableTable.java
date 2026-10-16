package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class ImmutableTable<R, C, V> extends com.google.common.collect.AbstractTable<R, C, V> implements java.io.Serializable {
    @Override // com.google.common.collect.Table
    public abstract com.google.common.collect.ImmutableMap<C, java.util.Map<R, V>> columnMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.AbstractTable
    public abstract com.google.common.collect.ImmutableSet<com.google.common.collect.Table.Cell<R, C, V>> createCellSet();

    abstract com.google.common.collect.ImmutableTable.SerializedForm createSerializedForm();

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.AbstractTable
    public abstract com.google.common.collect.ImmutableCollection<V> createValues();

    @Override // com.google.common.collect.Table
    public abstract com.google.common.collect.ImmutableMap<R, java.util.Map<C, V>> rowMap();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.Table
    public /* bridge */ /* synthetic */ java.util.Map column(java.lang.Object obj) {
        return column((com.google.common.collect.ImmutableTable<R, C, V>) obj);
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ boolean containsColumn(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        return super.containsColumn(obj);
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ boolean containsRow(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        return super.containsRow(obj);
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ java.lang.Object get(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj2) {
        return super.get(obj, obj2);
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.Table
    public /* bridge */ /* synthetic */ java.util.Map row(java.lang.Object obj) {
        return row((com.google.common.collect.ImmutableTable<R, C, V>) obj);
    }

    @Override // com.google.common.collect.AbstractTable
    public /* bridge */ /* synthetic */ java.lang.String toString() {
        return super.toString();
    }

    public static <R, C, V> com.google.common.collect.ImmutableTable<R, C, V> of() {
        return (com.google.common.collect.ImmutableTable<R, C, V>) com.google.common.collect.SparseImmutableTable.EMPTY;
    }

    public static <R, C, V> com.google.common.collect.ImmutableTable<R, C, V> of(R rowKey, C columnKey, V value) {
        return new com.google.common.collect.SingletonImmutableTable(rowKey, columnKey, value);
    }

    public static <R, C, V> com.google.common.collect.ImmutableTable<R, C, V> copyOf(com.google.common.collect.Table<? extends R, ? extends C, ? extends V> table) {
        if (table instanceof com.google.common.collect.ImmutableTable) {
            com.google.common.collect.ImmutableTable<R, C, V> parameterizedTable = (com.google.common.collect.ImmutableTable) table;
            return parameterizedTable;
        }
        return copyOf(table.cellSet());
    }

    private static <R, C, V> com.google.common.collect.ImmutableTable<R, C, V> copyOf(java.lang.Iterable<? extends com.google.common.collect.Table.Cell<? extends R, ? extends C, ? extends V>> cells) {
        com.google.common.collect.ImmutableTable.Builder<R, C, V> builder = builder();
        for (com.google.common.collect.Table.Cell<? extends R, ? extends C, ? extends V> cell : cells) {
            builder.put(cell);
        }
        return builder.build();
    }

    public static <R, C, V> com.google.common.collect.ImmutableTable.Builder<R, C, V> builder() {
        return new com.google.common.collect.ImmutableTable.Builder<>();
    }

    static <R, C, V> com.google.common.collect.Table.Cell<R, C, V> cellOf(R rowKey, C columnKey, V value) {
        return com.google.common.collect.Tables.immutableCell(com.google.common.base.Preconditions.checkNotNull(rowKey, "rowKey"), com.google.common.base.Preconditions.checkNotNull(columnKey, "columnKey"), com.google.common.base.Preconditions.checkNotNull(value, "value"));
    }

    @com.google.errorprone.annotations.DoNotMock
    public static final class Builder<R, C, V> {
        private final java.util.List<com.google.common.collect.Table.Cell<R, C, V>> cells = com.google.common.collect.Lists.newArrayList();

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        private java.util.Comparator<? super C> columnComparator;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        private java.util.Comparator<? super R> rowComparator;

        public com.google.common.collect.ImmutableTable.Builder<R, C, V> orderRowsBy(java.util.Comparator<? super R> rowComparator) {
            this.rowComparator = (java.util.Comparator) com.google.common.base.Preconditions.checkNotNull(rowComparator, "rowComparator");
            return this;
        }

        public com.google.common.collect.ImmutableTable.Builder<R, C, V> orderColumnsBy(java.util.Comparator<? super C> columnComparator) {
            this.columnComparator = (java.util.Comparator) com.google.common.base.Preconditions.checkNotNull(columnComparator, "columnComparator");
            return this;
        }

        public com.google.common.collect.ImmutableTable.Builder<R, C, V> put(R rowKey, C columnKey, V value) {
            this.cells.add(com.google.common.collect.ImmutableTable.cellOf(rowKey, columnKey, value));
            return this;
        }

        public com.google.common.collect.ImmutableTable.Builder<R, C, V> put(com.google.common.collect.Table.Cell<? extends R, ? extends C, ? extends V> cell) {
            if (cell instanceof com.google.common.collect.Tables.ImmutableCell) {
                com.google.common.base.Preconditions.checkNotNull(cell.getRowKey(), "row");
                com.google.common.base.Preconditions.checkNotNull(cell.getColumnKey(), "column");
                com.google.common.base.Preconditions.checkNotNull(cell.getValue(), "value");
                this.cells.add(cell);
            } else {
                put(cell.getRowKey(), cell.getColumnKey(), cell.getValue());
            }
            return this;
        }

        public com.google.common.collect.ImmutableTable.Builder<R, C, V> putAll(com.google.common.collect.Table<? extends R, ? extends C, ? extends V> table) {
            for (com.google.common.collect.Table.Cell<? extends R, ? extends C, ? extends V> cell : table.cellSet()) {
                put(cell);
            }
            return this;
        }

        public com.google.common.collect.ImmutableTable<R, C, V> build() {
            int size = this.cells.size();
            if (size == 0) {
                return com.google.common.collect.ImmutableTable.of();
            }
            if (size == 1) {
                return new com.google.common.collect.SingletonImmutableTable((com.google.common.collect.Table.Cell) com.google.common.collect.Iterables.getOnlyElement(this.cells));
            }
            return com.google.common.collect.RegularImmutableTable.forCells(this.cells, this.rowComparator, this.columnComparator);
        }
    }

    ImmutableTable() {
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public com.google.common.collect.ImmutableSet<com.google.common.collect.Table.Cell<R, C, V>> cellSet() {
        return (com.google.common.collect.ImmutableSet) super.cellSet();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.AbstractTable
    public final com.google.common.collect.UnmodifiableIterator<com.google.common.collect.Table.Cell<R, C, V>> cellIterator() {
        throw new java.lang.AssertionError("should never be called");
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public com.google.common.collect.ImmutableCollection<V> values() {
        return (com.google.common.collect.ImmutableCollection) super.values();
    }

    @Override // com.google.common.collect.AbstractTable
    final java.util.Iterator<V> valuesIterator() {
        throw new java.lang.AssertionError("should never be called");
    }

    @Override // com.google.common.collect.Table
    public com.google.common.collect.ImmutableMap<R, V> column(C columnKey) {
        com.google.common.base.Preconditions.checkNotNull(columnKey, "columnKey");
        return (com.google.common.collect.ImmutableMap) com.google.common.base.MoreObjects.firstNonNull((com.google.common.collect.ImmutableMap) columnMap().get(columnKey), com.google.common.collect.ImmutableMap.of());
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public com.google.common.collect.ImmutableSet<C> columnKeySet() {
        return columnMap().keySet();
    }

    @Override // com.google.common.collect.Table
    public com.google.common.collect.ImmutableMap<C, V> row(R rowKey) {
        com.google.common.base.Preconditions.checkNotNull(rowKey, "rowKey");
        return (com.google.common.collect.ImmutableMap) com.google.common.base.MoreObjects.firstNonNull((com.google.common.collect.ImmutableMap) rowMap().get(rowKey), com.google.common.collect.ImmutableMap.of());
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public com.google.common.collect.ImmutableSet<R> rowKeySet() {
        return rowMap().keySet();
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object rowKey, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object columnKey) {
        return get(rowKey, columnKey) != null;
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public boolean containsValue(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object value) {
        return values().contains(value);
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    @java.lang.Deprecated
    public final void clear() {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    @java.lang.Deprecated
    public final V put(R rowKey, C columnKey, V value) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    @java.lang.Deprecated
    public final void putAll(com.google.common.collect.Table<? extends R, ? extends C, ? extends V> table) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    @java.lang.Deprecated
    public final V remove(java.lang.Object rowKey, java.lang.Object columnKey) {
        throw new java.lang.UnsupportedOperationException();
    }

    static final class SerializedForm implements java.io.Serializable {
        private static final long serialVersionUID = 0;
        private final int[] cellColumnIndices;
        private final int[] cellRowIndices;
        private final java.lang.Object[] cellValues;
        private final java.lang.Object[] columnKeys;
        private final java.lang.Object[] rowKeys;

        private SerializedForm(java.lang.Object[] rowKeys, java.lang.Object[] columnKeys, java.lang.Object[] cellValues, int[] cellRowIndices, int[] cellColumnIndices) {
            this.rowKeys = rowKeys;
            this.columnKeys = columnKeys;
            this.cellValues = cellValues;
            this.cellRowIndices = cellRowIndices;
            this.cellColumnIndices = cellColumnIndices;
        }

        static com.google.common.collect.ImmutableTable.SerializedForm create(com.google.common.collect.ImmutableTable<?, ?, ?> table, int[] cellRowIndices, int[] cellColumnIndices) {
            return new com.google.common.collect.ImmutableTable.SerializedForm(table.rowKeySet().toArray(), table.columnKeySet().toArray(), table.values().toArray(), cellRowIndices, cellColumnIndices);
        }

        java.lang.Object readResolve() {
            java.lang.Object[] objArr = this.cellValues;
            if (objArr.length == 0) {
                return com.google.common.collect.ImmutableTable.of();
            }
            if (objArr.length == 1) {
                return com.google.common.collect.ImmutableTable.of(this.rowKeys[0], this.columnKeys[0], objArr[0]);
            }
            com.google.common.collect.ImmutableList.Builder<com.google.common.collect.Table.Cell<java.lang.Object, java.lang.Object, java.lang.Object>> cellListBuilder = new com.google.common.collect.ImmutableList.Builder<>(this.cellValues.length);
            int i = 0;
            while (true) {
                java.lang.Object[] objArr2 = this.cellValues;
                if (i < objArr2.length) {
                    cellListBuilder.add((com.google.common.collect.ImmutableList.Builder<com.google.common.collect.Table.Cell<java.lang.Object, java.lang.Object, java.lang.Object>>) com.google.common.collect.ImmutableTable.cellOf(this.rowKeys[this.cellRowIndices[i]], this.columnKeys[this.cellColumnIndices[i]], objArr2[i]));
                    i++;
                } else {
                    return com.google.common.collect.RegularImmutableTable.forOrderedComponents(cellListBuilder.build(), com.google.common.collect.ImmutableSet.copyOf(this.rowKeys), com.google.common.collect.ImmutableSet.copyOf(this.columnKeys));
                }
            }
        }
    }

    final java.lang.Object writeReplace() {
        return createSerializedForm();
    }
}
