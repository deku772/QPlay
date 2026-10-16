package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class MapFieldLite<K, V> extends java.util.LinkedHashMap<K, V> {
    private static final com.google.crypto.tink.shaded.protobuf.MapFieldLite EMPTY_MAP_FIELD;
    private boolean isMutable;

    private MapFieldLite() {
        this.isMutable = true;
    }

    private MapFieldLite(java.util.Map<K, V> mapData) {
        super(mapData);
        this.isMutable = true;
    }

    static {
        com.google.crypto.tink.shaded.protobuf.MapFieldLite mapFieldLite = new com.google.crypto.tink.shaded.protobuf.MapFieldLite();
        EMPTY_MAP_FIELD = mapFieldLite;
        mapFieldLite.makeImmutable();
    }

    public static <K, V> com.google.crypto.tink.shaded.protobuf.MapFieldLite<K, V> emptyMapField() {
        return EMPTY_MAP_FIELD;
    }

    public void mergeFrom(com.google.crypto.tink.shaded.protobuf.MapFieldLite<K, V> other) {
        ensureMutable();
        if (!other.isEmpty()) {
            putAll(other);
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public java.util.Set<java.util.Map.Entry<K, V>> entrySet() {
        return isEmpty() ? java.util.Collections.emptySet() : super.entrySet();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        ensureMutable();
        super.clear();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        ensureMutable();
        com.google.crypto.tink.shaded.protobuf.Internal.checkNotNull(k);
        com.google.crypto.tink.shaded.protobuf.Internal.checkNotNull(v);
        return (V) super.put(k, v);
    }

    public V put(java.util.Map.Entry<K, V> entry) {
        return put(entry.getKey(), entry.getValue());
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void putAll(java.util.Map<? extends K, ? extends V> m) {
        ensureMutable();
        checkForNullKeysAndValues(m);
        super.putAll(m);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V remove(java.lang.Object obj) {
        ensureMutable();
        return (V) super.remove(obj);
    }

    private static void checkForNullKeysAndValues(java.util.Map<?, ?> m) {
        for (java.lang.Object key : m.keySet()) {
            com.google.crypto.tink.shaded.protobuf.Internal.checkNotNull(key);
            com.google.crypto.tink.shaded.protobuf.Internal.checkNotNull(m.get(key));
        }
    }

    private static boolean equals(java.lang.Object a, java.lang.Object b) {
        if ((a instanceof byte[]) && (b instanceof byte[])) {
            return java.util.Arrays.equals((byte[]) a, (byte[]) b);
        }
        return a.equals(b);
    }

    static <K, V> boolean equals(java.util.Map<K, V> a, java.util.Map<K, V> b) {
        if (a == b) {
            return true;
        }
        if (a.size() != b.size()) {
            return false;
        }
        for (java.util.Map.Entry<K, V> entry : a.entrySet()) {
            if (!b.containsKey(entry.getKey()) || !equals(entry.getValue(), b.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(java.lang.Object object) {
        return (object instanceof java.util.Map) && equals((java.util.Map) this, (java.util.Map) object);
    }

    private static int calculateHashCodeForObject(java.lang.Object a) {
        if (a instanceof byte[]) {
            return com.google.crypto.tink.shaded.protobuf.Internal.hashCode((byte[]) a);
        }
        if (a instanceof com.google.crypto.tink.shaded.protobuf.Internal.EnumLite) {
            throw new java.lang.UnsupportedOperationException();
        }
        return a.hashCode();
    }

    static <K, V> int calculateHashCodeForMap(java.util.Map<K, V> a) {
        int result = 0;
        for (java.util.Map.Entry<K, V> entry : a.entrySet()) {
            result += calculateHashCodeForObject(entry.getKey()) ^ calculateHashCodeForObject(entry.getValue());
        }
        return result;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return calculateHashCodeForMap(this);
    }

    private static java.lang.Object copy(java.lang.Object object) {
        if (object instanceof byte[]) {
            byte[] data = (byte[]) object;
            return java.util.Arrays.copyOf(data, data.length);
        }
        return object;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <K, V> java.util.Map<K, V> copy(java.util.Map<K, V> map) {
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        for (java.util.Map.Entry<K, V> entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), copy(entry.getValue()));
        }
        return linkedHashMap;
    }

    public com.google.crypto.tink.shaded.protobuf.MapFieldLite<K, V> mutableCopy() {
        return isEmpty() ? new com.google.crypto.tink.shaded.protobuf.MapFieldLite<>() : new com.google.crypto.tink.shaded.protobuf.MapFieldLite<>(this);
    }

    public void makeImmutable() {
        this.isMutable = false;
    }

    public boolean isMutable() {
        return this.isMutable;
    }

    private void ensureMutable() {
        if (!isMutable()) {
            throw new java.lang.UnsupportedOperationException();
        }
    }
}
