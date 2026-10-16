package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class FilteredMultimapValues<K, V> extends java.util.AbstractCollection<V> {
    private final com.google.common.collect.FilteredMultimap<K, V> multimap;

    FilteredMultimapValues(com.google.common.collect.FilteredMultimap<K, V> multimap) {
        this.multimap = (com.google.common.collect.FilteredMultimap) com.google.common.base.Preconditions.checkNotNull(multimap);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public java.util.Iterator<V> iterator() {
        return com.google.common.collect.Maps.valueIterator(this.multimap.entries().iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
        return this.multimap.containsValue(o);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.multimap.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
        com.google.common.base.Predicate<? super java.util.Map.Entry<K, V>> entryPredicate = this.multimap.entryPredicate();
        java.util.Iterator<java.util.Map.Entry<K, V>> unfilteredItr = this.multimap.unfiltered().entries().iterator();
        while (unfilteredItr.hasNext()) {
            java.util.Map.Entry<K, V> entry = unfilteredItr.next();
            if (entryPredicate.apply(entry) && com.google.common.base.Objects.equal(entry.getValue(), o)) {
                unfilteredItr.remove();
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(java.util.Collection<?> c) {
        return com.google.common.collect.Iterables.removeIf(this.multimap.unfiltered().entries(), com.google.common.base.Predicates.and(this.multimap.entryPredicate(), com.google.common.collect.Maps.valuePredicateOnEntries(com.google.common.base.Predicates.in(c))));
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(java.util.Collection<?> c) {
        return com.google.common.collect.Iterables.removeIf(this.multimap.unfiltered().entries(), com.google.common.base.Predicates.and(this.multimap.entryPredicate(), com.google.common.collect.Maps.valuePredicateOnEntries(com.google.common.base.Predicates.not(com.google.common.base.Predicates.in(c)))));
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.multimap.clear();
    }
}
