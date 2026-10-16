package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface FutureCallback<V> {
    void onFailure(java.lang.Throwable th);

    void onSuccess(@org.checkerframework.checker.nullness.compatqual.NullableDecl V v);
}
