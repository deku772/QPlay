package com.google.common.reflect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class MutableTypeToInstanceMap<B> extends com.google.common.collect.ForwardingMap<com.google.common.reflect.TypeToken<? extends B>, B> implements com.google.common.reflect.TypeToInstanceMap<B> {
    private final java.util.Map<com.google.common.reflect.TypeToken<? extends B>, B> backingMap = com.google.common.collect.Maps.newHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ForwardingMap, java.util.Map, com.google.common.collect.BiMap
    @java.lang.Deprecated
    public /* bridge */ /* synthetic */ java.lang.Object put(java.lang.Object obj, java.lang.Object obj2) {
        return put((com.google.common.reflect.TypeToken<? extends com.google.common.reflect.TypeToken<? extends B>>) obj, (com.google.common.reflect.TypeToken<? extends B>) obj2);
    }

    @Override // com.google.common.reflect.TypeToInstanceMap
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public <T extends B> T getInstance(java.lang.Class<T> cls) {
        return (T) trustedGet(com.google.common.reflect.TypeToken.of((java.lang.Class) cls));
    }

    @Override // com.google.common.reflect.TypeToInstanceMap
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public <T extends B> T getInstance(com.google.common.reflect.TypeToken<T> typeToken) {
        return (T) trustedGet(typeToken.rejectTypeVariables());
    }

    @Override // com.google.common.reflect.TypeToInstanceMap
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public <T extends B> T putInstance(java.lang.Class<T> cls, @org.checkerframework.checker.nullness.compatqual.NullableDecl T t) {
        return (T) trustedPut(com.google.common.reflect.TypeToken.of((java.lang.Class) cls), t);
    }

    @Override // com.google.common.reflect.TypeToInstanceMap
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public <T extends B> T putInstance(com.google.common.reflect.TypeToken<T> typeToken, @org.checkerframework.checker.nullness.compatqual.NullableDecl T t) {
        return (T) trustedPut(typeToken.rejectTypeVariables(), t);
    }

    @java.lang.Deprecated
    public B put(com.google.common.reflect.TypeToken<? extends B> key, B value) {
        throw new java.lang.UnsupportedOperationException("Please use putInstance() instead.");
    }

    @Override // com.google.common.collect.ForwardingMap, java.util.Map, com.google.common.collect.BiMap
    @java.lang.Deprecated
    public void putAll(java.util.Map<? extends com.google.common.reflect.TypeToken<? extends B>, ? extends B> map) {
        throw new java.lang.UnsupportedOperationException("Please use putInstance() instead.");
    }

    @Override // com.google.common.collect.ForwardingMap, java.util.Map
    public java.util.Set<java.util.Map.Entry<com.google.common.reflect.TypeToken<? extends B>, B>> entrySet() {
        return com.google.common.reflect.MutableTypeToInstanceMap.UnmodifiableEntry.transformEntries(super.entrySet());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
    public java.util.Map<com.google.common.reflect.TypeToken<? extends B>, B> delegate() {
        return this.backingMap;
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private <T extends B> T trustedPut(com.google.common.reflect.TypeToken<T> typeToken, @org.checkerframework.checker.nullness.compatqual.NullableDecl T t) {
        return this.backingMap.put(typeToken, t);
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private <T extends B> T trustedGet(com.google.common.reflect.TypeToken<T> typeToken) {
        return this.backingMap.get(typeToken);
    }

    private static final class UnmodifiableEntry<K, V> extends com.google.common.collect.ForwardingMapEntry<K, V> {
        private final java.util.Map.Entry<K, V> delegate;

        static <K, V> java.util.Set<java.util.Map.Entry<K, V>> transformEntries(final java.util.Set<java.util.Map.Entry<K, V>> entries) {
            return new com.google.common.collect.ForwardingSet<java.util.Map.Entry<K, V>>() { // from class: com.google.common.reflect.MutableTypeToInstanceMap.UnmodifiableEntry.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
                public java.util.Set<java.util.Map.Entry<K, V>> delegate() {
                    return entries;
                }

                @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public java.util.Iterator<java.util.Map.Entry<K, V>> iterator() {
                    return com.google.common.reflect.MutableTypeToInstanceMap.UnmodifiableEntry.transformEntries(super.iterator());
                }

                @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
                public java.lang.Object[] toArray() {
                    return standardToArray();
                }

                @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
                public <T> T[] toArray(T[] tArr) {
                    return (T[]) standardToArray(tArr);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <K, V> java.util.Iterator<java.util.Map.Entry<K, V>> transformEntries(java.util.Iterator<java.util.Map.Entry<K, V>> entries) {
            return com.google.common.collect.Iterators.transform(entries, new com.google.common.base.Function<java.util.Map.Entry<K, V>, java.util.Map.Entry<K, V>>() { // from class: com.google.common.reflect.MutableTypeToInstanceMap.UnmodifiableEntry.2
                @Override // com.google.common.base.Function
                public java.util.Map.Entry<K, V> apply(java.util.Map.Entry<K, V> entry) {
                    return new com.google.common.reflect.MutableTypeToInstanceMap.UnmodifiableEntry(entry);
                }
            });
        }

        private UnmodifiableEntry(java.util.Map.Entry<K, V> delegate) {
            this.delegate = (java.util.Map.Entry) com.google.common.base.Preconditions.checkNotNull(delegate);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingMapEntry, com.google.common.collect.ForwardingObject
        public java.util.Map.Entry<K, V> delegate() {
            return this.delegate;
        }

        @Override // com.google.common.collect.ForwardingMapEntry, java.util.Map.Entry
        public V setValue(V value) {
            throw new java.lang.UnsupportedOperationException();
        }
    }
}
