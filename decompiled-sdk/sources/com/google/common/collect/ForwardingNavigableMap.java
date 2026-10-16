package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class ForwardingNavigableMap<K, V> extends com.google.common.collect.ForwardingSortedMap<K, V> implements java.util.NavigableMap<K, V> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingSortedMap, com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
    public abstract java.util.NavigableMap<K, V> delegate();

    protected ForwardingNavigableMap() {
    }

    @Override // java.util.NavigableMap
    public java.util.Map.Entry<K, V> lowerEntry(K key) {
        return delegate().lowerEntry(key);
    }

    protected java.util.Map.Entry<K, V> standardLowerEntry(K key) {
        return headMap(key, false).lastEntry();
    }

    @Override // java.util.NavigableMap
    public K lowerKey(K key) {
        return delegate().lowerKey(key);
    }

    protected K standardLowerKey(K k) {
        return (K) com.google.common.collect.Maps.keyOrNull(lowerEntry(k));
    }

    @Override // java.util.NavigableMap
    public java.util.Map.Entry<K, V> floorEntry(K key) {
        return delegate().floorEntry(key);
    }

    protected java.util.Map.Entry<K, V> standardFloorEntry(K key) {
        return headMap(key, true).lastEntry();
    }

    @Override // java.util.NavigableMap
    public K floorKey(K key) {
        return delegate().floorKey(key);
    }

    protected K standardFloorKey(K k) {
        return (K) com.google.common.collect.Maps.keyOrNull(floorEntry(k));
    }

    @Override // java.util.NavigableMap
    public java.util.Map.Entry<K, V> ceilingEntry(K key) {
        return delegate().ceilingEntry(key);
    }

    protected java.util.Map.Entry<K, V> standardCeilingEntry(K key) {
        return tailMap(key, true).firstEntry();
    }

    @Override // java.util.NavigableMap
    public K ceilingKey(K key) {
        return delegate().ceilingKey(key);
    }

    protected K standardCeilingKey(K k) {
        return (K) com.google.common.collect.Maps.keyOrNull(ceilingEntry(k));
    }

    @Override // java.util.NavigableMap
    public java.util.Map.Entry<K, V> higherEntry(K key) {
        return delegate().higherEntry(key);
    }

    protected java.util.Map.Entry<K, V> standardHigherEntry(K key) {
        return tailMap(key, false).firstEntry();
    }

    @Override // java.util.NavigableMap
    public K higherKey(K key) {
        return delegate().higherKey(key);
    }

    protected K standardHigherKey(K k) {
        return (K) com.google.common.collect.Maps.keyOrNull(higherEntry(k));
    }

    @Override // java.util.NavigableMap
    public java.util.Map.Entry<K, V> firstEntry() {
        return delegate().firstEntry();
    }

    protected java.util.Map.Entry<K, V> standardFirstEntry() {
        return (java.util.Map.Entry) com.google.common.collect.Iterables.getFirst(entrySet(), null);
    }

    protected K standardFirstKey() {
        java.util.Map.Entry<K, V> entry = firstEntry();
        if (entry == null) {
            throw new java.util.NoSuchElementException();
        }
        return entry.getKey();
    }

    @Override // java.util.NavigableMap
    public java.util.Map.Entry<K, V> lastEntry() {
        return delegate().lastEntry();
    }

    protected java.util.Map.Entry<K, V> standardLastEntry() {
        return (java.util.Map.Entry) com.google.common.collect.Iterables.getFirst(descendingMap().entrySet(), null);
    }

    protected K standardLastKey() {
        java.util.Map.Entry<K, V> entry = lastEntry();
        if (entry == null) {
            throw new java.util.NoSuchElementException();
        }
        return entry.getKey();
    }

    @Override // java.util.NavigableMap
    public java.util.Map.Entry<K, V> pollFirstEntry() {
        return delegate().pollFirstEntry();
    }

    protected java.util.Map.Entry<K, V> standardPollFirstEntry() {
        return (java.util.Map.Entry) com.google.common.collect.Iterators.pollNext(entrySet().iterator());
    }

    @Override // java.util.NavigableMap
    public java.util.Map.Entry<K, V> pollLastEntry() {
        return delegate().pollLastEntry();
    }

    protected java.util.Map.Entry<K, V> standardPollLastEntry() {
        return (java.util.Map.Entry) com.google.common.collect.Iterators.pollNext(descendingMap().entrySet().iterator());
    }

    @Override // java.util.NavigableMap
    public java.util.NavigableMap<K, V> descendingMap() {
        return delegate().descendingMap();
    }

    protected class StandardDescendingMap extends com.google.common.collect.Maps.DescendingMap<K, V> {
        public StandardDescendingMap() {
        }

        @Override // com.google.common.collect.Maps.DescendingMap
        java.util.NavigableMap<K, V> forward() {
            return com.google.common.collect.ForwardingNavigableMap.this;
        }

        @Override // com.google.common.collect.Maps.DescendingMap
        protected java.util.Iterator<java.util.Map.Entry<K, V>> entryIterator() {
            return new java.util.Iterator<java.util.Map.Entry<K, V>>() { // from class: com.google.common.collect.ForwardingNavigableMap.StandardDescendingMap.1
                private java.util.Map.Entry<K, V> nextOrNull;
                private java.util.Map.Entry<K, V> toRemove = null;

                {
                    this.nextOrNull = com.google.common.collect.ForwardingNavigableMap.StandardDescendingMap.this.forward().lastEntry();
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.nextOrNull != null;
                }

                @Override // java.util.Iterator
                public java.util.Map.Entry<K, V> next() {
                    if (!hasNext()) {
                        throw new java.util.NoSuchElementException();
                    }
                    try {
                        java.util.Map.Entry<K, V> entry = this.nextOrNull;
                        this.toRemove = entry;
                        this.nextOrNull = com.google.common.collect.ForwardingNavigableMap.StandardDescendingMap.this.forward().lowerEntry(this.nextOrNull.getKey());
                        return entry;
                    } catch (java.lang.Throwable th) {
                        this.toRemove = this.nextOrNull;
                        this.nextOrNull = com.google.common.collect.ForwardingNavigableMap.StandardDescendingMap.this.forward().lowerEntry(this.nextOrNull.getKey());
                        throw th;
                    }
                }

                @Override // java.util.Iterator
                public void remove() {
                    com.google.common.collect.CollectPreconditions.checkRemove(this.toRemove != null);
                    com.google.common.collect.ForwardingNavigableMap.StandardDescendingMap.this.forward().remove(this.toRemove.getKey());
                    this.toRemove = null;
                }
            };
        }
    }

    @Override // java.util.NavigableMap
    public java.util.NavigableSet<K> navigableKeySet() {
        return delegate().navigableKeySet();
    }

    protected class StandardNavigableKeySet extends com.google.common.collect.Maps.NavigableKeySet<K, V> {
        public StandardNavigableKeySet(com.google.common.collect.ForwardingNavigableMap this$0) {
            super(this$0);
        }
    }

    @Override // java.util.NavigableMap
    public java.util.NavigableSet<K> descendingKeySet() {
        return delegate().descendingKeySet();
    }

    protected java.util.NavigableSet<K> standardDescendingKeySet() {
        return descendingMap().navigableKeySet();
    }

    @Override // com.google.common.collect.ForwardingSortedMap
    protected java.util.SortedMap<K, V> standardSubMap(K fromKey, K toKey) {
        return subMap(fromKey, true, toKey, false);
    }

    @Override // java.util.NavigableMap
    public java.util.NavigableMap<K, V> subMap(K fromKey, boolean fromInclusive, K toKey, boolean toInclusive) {
        return delegate().subMap(fromKey, fromInclusive, toKey, toInclusive);
    }

    @Override // java.util.NavigableMap
    public java.util.NavigableMap<K, V> headMap(K toKey, boolean inclusive) {
        return delegate().headMap(toKey, inclusive);
    }

    @Override // java.util.NavigableMap
    public java.util.NavigableMap<K, V> tailMap(K fromKey, boolean inclusive) {
        return delegate().tailMap(fromKey, inclusive);
    }

    protected java.util.SortedMap<K, V> standardHeadMap(K toKey) {
        return headMap(toKey, false);
    }

    protected java.util.SortedMap<K, V> standardTailMap(K fromKey) {
        return tailMap(fromKey, true);
    }
}
