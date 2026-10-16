package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
abstract class RegularImmutableTable<R, C, V> extends com.google.common.collect.ImmutableTable<R, C, V> {
    abstract com.google.common.collect.Table.Cell<R, C, V> getCell(int i);

    abstract V getValue(int i);

    RegularImmutableTable() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.AbstractTable
    public final com.google.common.collect.ImmutableSet<com.google.common.collect.Table.Cell<R, C, V>> createCellSet() {
        return isEmpty() ? com.google.common.collect.ImmutableSet.of() : new com.google.common.collect.RegularImmutableTable.CellSet();
    }

    private final class CellSet extends com.google.common.collect.IndexedImmutableSet<com.google.common.collect.Table.Cell<R, C, V>> {
        private CellSet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return com.google.common.collect.RegularImmutableTable.this.size();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.IndexedImmutableSet
        public com.google.common.collect.Table.Cell<R, C, V> get(int index) {
            return com.google.common.collect.RegularImmutableTable.this.getCell(index);
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
            if (!(object instanceof com.google.common.collect.Table.Cell)) {
                return false;
            }
            com.google.common.collect.Table.Cell<?, ?, ?> cell = (com.google.common.collect.Table.Cell) object;
            java.lang.Object value = com.google.common.collect.RegularImmutableTable.this.get(cell.getRowKey(), cell.getColumnKey());
            return value != null && value.equals(cell.getValue());
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.AbstractTable
    public final com.google.common.collect.ImmutableCollection<V> createValues() {
        return isEmpty() ? com.google.common.collect.ImmutableList.of() : new com.google.common.collect.RegularImmutableTable.Values();
    }

    private final class Values extends com.google.common.collect.ImmutableList<V> {
        private Values() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return com.google.common.collect.RegularImmutableTable.this.size();
        }

        @Override // java.util.List
        public V get(int i) {
            return (V) com.google.common.collect.RegularImmutableTable.this.getValue(i);
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return true;
        }
    }

    static <R, C, V> com.google.common.collect.RegularImmutableTable<R, C, V> forCells(java.util.List<com.google.common.collect.Table.Cell<R, C, V>> cells, @org.checkerframework.checker.nullness.compatqual.NullableDecl final java.util.Comparator<? super R> rowComparator, @org.checkerframework.checker.nullness.compatqual.NullableDecl final java.util.Comparator<? super C> columnComparator) {
        com.google.common.base.Preconditions.checkNotNull(cells);
        if (rowComparator != null || columnComparator != null) {
            java.util.Comparator<com.google.common.collect.Table.Cell<R, C, V>> comparator = new java.util.Comparator<com.google.common.collect.Table.Cell<R, C, V>>() { // from class: com.google.common.collect.RegularImmutableTable.1
                @Override // java.util.Comparator
                public int compare(com.google.common.collect.Table.Cell<R, C, V> cell1, com.google.common.collect.Table.Cell<R, C, V> cell2) {
                    int rowCompare;
                    java.util.Comparator comparator2 = rowComparator;
                    if (comparator2 == null) {
                        rowCompare = 0;
                    } else {
                        rowCompare = comparator2.compare(cell1.getRowKey(), cell2.getRowKey());
                    }
                    if (rowCompare != 0) {
                        return rowCompare;
                    }
                    java.util.Comparator comparator3 = columnComparator;
                    if (comparator3 == null) {
                        return 0;
                    }
                    return comparator3.compare(cell1.getColumnKey(), cell2.getColumnKey());
                }
            };
            java.util.Collections.sort(cells, comparator);
        }
        return forCellsInternal(cells, rowComparator, columnComparator);
    }

    static <R, C, V> com.google.common.collect.RegularImmutableTable<R, C, V> forCells(java.lang.Iterable<com.google.common.collect.Table.Cell<R, C, V>> cells) {
        return forCellsInternal(cells, null, null);
    }

    private static <R, C, V> com.google.common.collect.RegularImmutableTable<R, C, V> forCellsInternal(java.lang.Iterable<com.google.common.collect.Table.Cell<R, C, V>> cells, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.util.Comparator<? super R> rowComparator, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.util.Comparator<? super C> columnComparator) {
        com.google.common.collect.ImmutableSet<R> rowSpace;
        com.google.common.collect.ImmutableSet<C> columnSpace;
        java.util.Set<R> rowSpaceBuilder = new java.util.LinkedHashSet<>();
        java.util.Set<C> columnSpaceBuilder = new java.util.LinkedHashSet<>();
        com.google.common.collect.ImmutableList<com.google.common.collect.Table.Cell<R, C, V>> cellList = com.google.common.collect.ImmutableList.copyOf(cells);
        for (com.google.common.collect.Table.Cell<R, C, V> cell : cells) {
            rowSpaceBuilder.add(cell.getRowKey());
            columnSpaceBuilder.add(cell.getColumnKey());
        }
        if (rowComparator == null) {
            rowSpace = com.google.common.collect.ImmutableSet.copyOf((java.util.Collection) rowSpaceBuilder);
        } else {
            rowSpace = com.google.common.collect.ImmutableSet.copyOf((java.util.Collection) com.google.common.collect.ImmutableList.sortedCopyOf(rowComparator, rowSpaceBuilder));
        }
        if (columnComparator == null) {
            columnSpace = com.google.common.collect.ImmutableSet.copyOf((java.util.Collection) columnSpaceBuilder);
        } else {
            columnSpace = com.google.common.collect.ImmutableSet.copyOf((java.util.Collection) com.google.common.collect.ImmutableList.sortedCopyOf(columnComparator, columnSpaceBuilder));
        }
        return forOrderedComponents(cellList, rowSpace, columnSpace);
    }

    static <R, C, V> com.google.common.collect.RegularImmutableTable<R, C, V> forOrderedComponents(com.google.common.collect.ImmutableList<com.google.common.collect.Table.Cell<R, C, V>> cellList, com.google.common.collect.ImmutableSet<R> rowSpace, com.google.common.collect.ImmutableSet<C> columnSpace) {
        if (cellList.size() > (rowSpace.size() * columnSpace.size()) / 2) {
            return new com.google.common.collect.DenseImmutableTable(cellList, rowSpace, columnSpace);
        }
        return new com.google.common.collect.SparseImmutableTable(cellList, rowSpace, columnSpace);
    }

    final void checkNoDuplicate(R rowKey, C columnKey, V existingValue, V newValue) {
        com.google.common.base.Preconditions.checkArgument(existingValue == null, "Duplicate key: (row=%s, column=%s), values: [%s, %s].", rowKey, columnKey, newValue, existingValue);
    }
}
