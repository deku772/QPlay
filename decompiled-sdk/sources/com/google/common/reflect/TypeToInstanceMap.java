package com.google.common.reflect;

@com.google.errorprone.annotations.DoNotMock("Use ImmutableTypeToInstanceMap or MutableTypeToInstanceMap")
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface TypeToInstanceMap<B> extends java.util.Map<com.google.common.reflect.TypeToken<? extends B>, B> {
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    <T extends B> T getInstance(com.google.common.reflect.TypeToken<T> typeToken);

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    <T extends B> T getInstance(java.lang.Class<T> cls);

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    <T extends B> T putInstance(com.google.common.reflect.TypeToken<T> typeToken, @org.checkerframework.checker.nullness.compatqual.NullableDecl T t);

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    <T extends B> T putInstance(java.lang.Class<T> cls, @org.checkerframework.checker.nullness.compatqual.NullableDecl T t);
}
