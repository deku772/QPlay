package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Atomics {
    private Atomics() {
    }

    public static <V> java.util.concurrent.atomic.AtomicReference<V> newReference() {
        return new java.util.concurrent.atomic.AtomicReference<>();
    }

    public static <V> java.util.concurrent.atomic.AtomicReference<V> newReference(@org.checkerframework.checker.nullness.compatqual.NullableDecl V initialValue) {
        return new java.util.concurrent.atomic.AtomicReference<>(initialValue);
    }

    public static <E> java.util.concurrent.atomic.AtomicReferenceArray<E> newReferenceArray(int length) {
        return new java.util.concurrent.atomic.AtomicReferenceArray<>(length);
    }

    public static <E> java.util.concurrent.atomic.AtomicReferenceArray<E> newReferenceArray(E[] array) {
        return new java.util.concurrent.atomic.AtomicReferenceArray<>(array);
    }
}
