package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface BiMap<K, V> extends java.util.Map<K, V> {
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    V forcePut(@org.checkerframework.checker.nullness.compatqual.NullableDecl K k, @org.checkerframework.checker.nullness.compatqual.NullableDecl V v);

    com.google.common.collect.BiMap<V, K> inverse();

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    V put(@org.checkerframework.checker.nullness.compatqual.NullableDecl K k, @org.checkerframework.checker.nullness.compatqual.NullableDecl V v);

    void putAll(java.util.Map<? extends K, ? extends V> map);

    @Override // java.util.Map
    java.util.Set<V> values();
}
