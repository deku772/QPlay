package com.google.common.collect;

@com.google.errorprone.annotations.Immutable(containerOf = {"R", "C", "V"})
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class SparseImmutableTable<R, C, V> extends com.google.common.collect.RegularImmutableTable<R, C, V> {
    static final com.google.common.collect.ImmutableTable<java.lang.Object, java.lang.Object, java.lang.Object> EMPTY = new com.google.common.collect.SparseImmutableTable(com.google.common.collect.ImmutableList.of(), com.google.common.collect.ImmutableSet.of(), com.google.common.collect.ImmutableSet.of());
    private final int[] cellColumnInRowIndices;
    private final int[] cellRowIndices;
    private final com.google.common.collect.ImmutableMap<C, com.google.common.collect.ImmutableMap<R, V>> columnMap;
    private final com.google.common.collect.ImmutableMap<R, com.google.common.collect.ImmutableMap<C, V>> rowMap;

    SparseImmutableTable(com.google.common.collect.ImmutableList<com.google.common.collect.Table.Cell<R, C, V>> cellList, com.google.common.collect.ImmutableSet<R> rowSpace, com.google.common.collect.ImmutableSet<C> columnSpace) {
        java.util.Map<R, java.lang.Integer> rowIndex = com.google.common.collect.Maps.indexMap(rowSpace);
        java.util.Map<R, java.util.Map<C, V>> rows = com.google.common.collect.Maps.newLinkedHashMap();
        com.google.common.collect.UnmodifiableIterator<R> it = rowSpace.iterator();
        while (it.hasNext()) {
            rows.put(it.next(), new java.util.LinkedHashMap<>());
        }
        java.util.Map<C, java.util.Map<R, V>> columns = com.google.common.collect.Maps.newLinkedHashMap();
        com.google.common.collect.UnmodifiableIterator<C> it2 = columnSpace.iterator();
        while (it2.hasNext()) {
            columns.put(it2.next(), new java.util.LinkedHashMap<>());
        }
        int[] cellRowIndices = new int[cellList.size()];
        int[] cellColumnInRowIndices = new int[cellList.size()];
        for (int i = 0; i < cellList.size(); i++) {
            com.google.common.collect.Table.Cell<R, C, V> cell = cellList.get(i);
            R rowKey = cell.getRowKey();
            C columnKey = cell.getColumnKey();
            V value = cell.getValue();
            cellRowIndices[i] = rowIndex.get(rowKey).intValue();
            java.util.Map<C, V> thisRow = rows.get(rowKey);
            cellColumnInRowIndices[i] = thisRow.size();
            V oldValue = thisRow.put(columnKey, value);
            checkNoDuplicate(rowKey, columnKey, oldValue, value);
            columns.get(columnKey).put(rowKey, value);
        }
        this.cellRowIndices = cellRowIndices;
        this.cellColumnInRowIndices = cellColumnInRowIndices;
        com.google.common.collect.ImmutableMap.Builder<R, com.google.common.collect.ImmutableMap<C, V>> rowBuilder = new com.google.common.collect.ImmutableMap.Builder<>(rows.size());
        for (java.util.Map.Entry<R, java.util.Map<C, V>> row : rows.entrySet()) {
            rowBuilder.put(row.getKey(), com.google.common.collect.ImmutableMap.copyOf((java.util.Map) row.getValue()));
        }
        this.rowMap = rowBuilder.build();
        com.google.common.collect.ImmutableMap.Builder<C, com.google.common.collect.ImmutableMap<R, V>> columnBuilder = new com.google.common.collect.ImmutableMap.Builder<>(columns.size());
        for (java.util.Map.Entry<C, java.util.Map<R, V>> col : columns.entrySet()) {
            columnBuilder.put(col.getKey(), com.google.common.collect.ImmutableMap.copyOf((java.util.Map) col.getValue()));
        }
        this.columnMap = columnBuilder.build();
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.Table
    public com.google.common.collect.ImmutableMap<C, java.util.Map<R, V>> columnMap() {
        com.google.common.collect.ImmutableMap<C, com.google.common.collect.ImmutableMap<R, V>> columnMap = this.columnMap;
        return com.google.common.collect.ImmutableMap.copyOf((java.util.Map) columnMap);
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.Table
    public com.google.common.collect.ImmutableMap<R, java.util.Map<C, V>> rowMap() {
        com.google.common.collect.ImmutableMap<R, com.google.common.collect.ImmutableMap<C, V>> rowMap = this.rowMap;
        return com.google.common.collect.ImmutableMap.copyOf((java.util.Map) rowMap);
    }

    @Override // com.google.common.collect.Table
    public int size() {
        return this.cellRowIndices.length;
    }

    @Override // com.google.common.collect.RegularImmutableTable
    com.google.common.collect.Table.Cell<R, C, V> getCell(int index) {
        int rowIndex = this.cellRowIndices[index];
        java.util.Map.Entry<R, com.google.common.collect.ImmutableMap<C, V>> rowEntry = this.rowMap.entrySet().asList().get(rowIndex);
        com.google.common.collect.ImmutableMap<C, V> row = rowEntry.getValue();
        int columnIndex = this.cellColumnInRowIndices[index];
        java.util.Map.Entry<C, V> colEntry = row.entrySet().asList().get(columnIndex);
        return cellOf(rowEntry.getKey(), colEntry.getKey(), colEntry.getValue());
    }

    @Override // com.google.common.collect.RegularImmutableTable
    V getValue(int index) {
        int rowIndex = this.cellRowIndices[index];
        com.google.common.collect.ImmutableMap<C, V> row = this.rowMap.values().asList().get(rowIndex);
        int columnIndex = this.cellColumnInRowIndices[index];
        return row.values().asList().get(columnIndex);
    }

    @Override // com.google.common.collect.ImmutableTable
    com.google.common.collect.ImmutableTable.SerializedForm createSerializedForm() {
        java.util.Map<C, java.lang.Integer> columnKeyToIndex = com.google.common.collect.Maps.indexMap(columnKeySet());
        int[] cellColumnIndices = new int[cellSet().size()];
        int i = 0;
        com.google.common.collect.UnmodifiableIterator<com.google.common.collect.Table.Cell<R, C, V>> it = cellSet().iterator();
        while (it.hasNext()) {
            com.google.common.collect.Table.Cell<R, C, V> cell = it.next();
            cellColumnIndices[i] = columnKeyToIndex.get(cell.getColumnKey()).intValue();
            i++;
        }
        return com.google.common.collect.ImmutableTable.SerializedForm.create(this, this.cellRowIndices, cellColumnIndices);
    }
}
