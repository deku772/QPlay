package com.google.common.util.concurrent;

@com.google.errorprone.annotations.DoNotMock("Use the methods in Futures (like immediateFuture) or SettableFuture")
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface ListenableFuture<V> extends java.util.concurrent.Future<V> {
    void addListener(java.lang.Runnable runnable, java.util.concurrent.Executor executor);
}
