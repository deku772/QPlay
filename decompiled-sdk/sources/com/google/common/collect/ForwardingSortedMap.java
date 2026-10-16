package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class ForwardingSortedMap<K, V> extends com.google.common.collect.ForwardingMap<K, V> implements java.util.SortedMap<K, V> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
    public abstract java.util.SortedMap<K, V> delegate();

    protected ForwardingSortedMap() {
    }

    @Override // java.util.SortedMap
    public java.util.Comparator<? super K> comparator() {
        return delegate().comparator();
    }

    @Override // java.util.SortedMap
    public K firstKey() {
        return delegate().firstKey();
    }

    @Override // java.util.SortedMap
    public java.util.SortedMap<K, V> headMap(K toKey) {
        return delegate().headMap(toKey);
    }

    @Override // java.util.SortedMap
    public K lastKey() {
        return delegate().lastKey();
    }

    @Override // java.util.SortedMap
    public java.util.SortedMap<K, V> subMap(K fromKey, K toKey) {
        return delegate().subMap(fromKey, toKey);
    }

    @Override // java.util.SortedMap
    public java.util.SortedMap<K, V> tailMap(K fromKey) {
        return delegate().tailMap(fromKey);
    }

    protected class StandardKeySet extends com.google.common.collect.Maps.SortedKeySet<K, V> {
        public StandardKeySet(com.google.common.collect.ForwardingSortedMap this$0) {
            super(this$0);
        }
    }

    private int unsafeCompare(java.lang.Object k1, java.lang.Object k2) {
        java.util.Comparator<? super K> comparator = comparator();
        if (comparator == null) {
            return ((java.lang.Comparable) k1).compareTo(k2);
        }
        return comparator.compare(k1, k2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ForwardingMap
    protected boolean standardContainsKey(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        try {
            java.lang.Object ceilingKey = tailMap(obj).firstKey();
            return unsafeCompare(ceilingKey, obj) == 0;
        } catch (java.lang.ClassCastException | java.lang.NullPointerException | java.util.NoSuchElementException e) {
            return false;
        }
    }

    protected java.util.SortedMap<K, V> standardSubMap(K fromKey, K toKey) {
        com.google.common.base.Preconditions.checkArgument(unsafeCompare(fromKey, toKey) <= 0, "fromKey must be <= toKey");
        return tailMap(fromKey).headMap(toKey);
    }
}
