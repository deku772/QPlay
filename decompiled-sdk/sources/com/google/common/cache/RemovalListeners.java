package com.google.common.cache;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class RemovalListeners {
    private RemovalListeners() {
    }

    public static <K, V> com.google.common.cache.RemovalListener<K, V> asynchronous(final com.google.common.cache.RemovalListener<K, V> listener, final java.util.concurrent.Executor executor) {
        com.google.common.base.Preconditions.checkNotNull(listener);
        com.google.common.base.Preconditions.checkNotNull(executor);
        return new com.google.common.cache.RemovalListener<K, V>() { // from class: com.google.common.cache.RemovalListeners.1
            @Override // com.google.common.cache.RemovalListener
            public void onRemoval(final com.google.common.cache.RemovalNotification<K, V> notification) {
                executor.execute(new java.lang.Runnable() { // from class: com.google.common.cache.RemovalListeners.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        listener.onRemoval(notification);
                    }
                });
            }
        };
    }
}
