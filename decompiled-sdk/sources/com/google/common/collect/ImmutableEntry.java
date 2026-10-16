package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class ImmutableEntry<K, V> extends com.google.common.collect.AbstractMapEntry<K, V> implements java.io.Serializable {
    private static final long serialVersionUID = 0;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    final K key;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    final V value;

    ImmutableEntry(@org.checkerframework.checker.nullness.compatqual.NullableDecl K key, @org.checkerframework.checker.nullness.compatqual.NullableDecl V value) {
        this.key = key;
        this.value = value;
    }

    @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public final K getKey() {
        return this.key;
    }

    @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public final V getValue() {
        return this.value;
    }

    @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
    public final V setValue(V value) {
        throw new java.lang.UnsupportedOperationException();
    }
}
