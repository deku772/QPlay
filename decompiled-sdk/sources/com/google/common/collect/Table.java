package com.google.common.collect;

@com.google.errorprone.annotations.DoNotMock("Use ImmutableTable, HashBasedTable, or another implementation")
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface Table<R, C, V> {

    public interface Cell<R, C, V> {
        boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj);

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        C getColumnKey();

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        R getRowKey();

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        V getValue();

        int hashCode();
    }

    java.util.Set<com.google.common.collect.Table.Cell<R, C, V>> cellSet();

    void clear();

    java.util.Map<R, V> column(C c);

    java.util.Set<C> columnKeySet();

    java.util.Map<C, java.util.Map<R, V>> columnMap();

    boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj2);

    boolean containsColumn(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj);

    boolean containsRow(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj);

    boolean containsValue(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj);

    boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj);

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    V get(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj2);

    int hashCode();

    boolean isEmpty();

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    V put(R r, C c, V v);

    void putAll(com.google.common.collect.Table<? extends R, ? extends C, ? extends V> table);

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    V remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj2);

    java.util.Map<C, V> row(R r);

    java.util.Set<R> rowKeySet();

    java.util.Map<R, java.util.Map<C, V>> rowMap();

    int size();

    java.util.Collection<V> values();
}
