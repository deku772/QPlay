package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class ForwardingMap<K, V> extends com.google.common.collect.ForwardingObject implements java.util.Map<K, V> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingObject
    public abstract java.util.Map<K, V> delegate();

    protected ForwardingMap() {
    }

    @Override // java.util.Map
    public int size() {
        return delegate().size();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return delegate().isEmpty();
    }

    public V remove(java.lang.Object key) {
        return delegate().remove(key);
    }

    public void clear() {
        delegate().clear();
    }

    @Override // java.util.Map
    public boolean containsKey(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
        return delegate().containsKey(key);
    }

    public boolean containsValue(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object value) {
        return delegate().containsValue(value);
    }

    @Override // java.util.Map
    public V get(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
        return delegate().get(key);
    }

    public V put(K key, V value) {
        return delegate().put(key, value);
    }

    public void putAll(java.util.Map<? extends K, ? extends V> map) {
        delegate().putAll(map);
    }

    public java.util.Set<K> keySet() {
        return delegate().keySet();
    }

    public java.util.Collection<V> values() {
        return delegate().values();
    }

    public java.util.Set<java.util.Map.Entry<K, V>> entrySet() {
        return delegate().entrySet();
    }

    @Override // java.util.Map
    public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
        return object == this || delegate().equals(object);
    }

    @Override // java.util.Map
    public int hashCode() {
        return delegate().hashCode();
    }

    protected void standardPutAll(java.util.Map<? extends K, ? extends V> map) {
        com.google.common.collect.Maps.putAllImpl(this, map);
    }

    protected V standardRemove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
        java.util.Iterator<java.util.Map.Entry<K, V>> entryIterator = entrySet().iterator();
        while (entryIterator.hasNext()) {
            java.util.Map.Entry<K, V> entry = entryIterator.next();
            if (com.google.common.base.Objects.equal(entry.getKey(), key)) {
                V value = entry.getValue();
                entryIterator.remove();
                return value;
            }
        }
        return null;
    }

    protected void standardClear() {
        com.google.common.collect.Iterators.clear(entrySet().iterator());
    }

    protected class StandardKeySet extends com.google.common.collect.Maps.KeySet<K, V> {
        public StandardKeySet(com.google.common.collect.ForwardingMap this$0) {
            super(this$0);
        }
    }

    protected boolean standardContainsKey(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
        return com.google.common.collect.Maps.containsKeyImpl(this, key);
    }

    protected class StandardValues extends com.google.common.collect.Maps.Values<K, V> {
        public StandardValues(com.google.common.collect.ForwardingMap this$0) {
            super(this$0);
        }
    }

    protected boolean standardContainsValue(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object value) {
        return com.google.common.collect.Maps.containsValueImpl(this, value);
    }

    protected abstract class StandardEntrySet extends com.google.common.collect.Maps.EntrySet<K, V> {
        public StandardEntrySet() {
        }

        @Override // com.google.common.collect.Maps.EntrySet
        java.util.Map<K, V> map() {
            return com.google.common.collect.ForwardingMap.this;
        }
    }

    protected boolean standardIsEmpty() {
        return !entrySet().iterator().hasNext();
    }

    protected boolean standardEquals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
        return com.google.common.collect.Maps.equalsImpl(this, object);
    }

    protected int standardHashCode() {
        return com.google.common.collect.Sets.hashCodeImpl(entrySet());
    }

    protected java.lang.String standardToString() {
        return com.google.common.collect.Maps.toStringImpl(this);
    }
}
