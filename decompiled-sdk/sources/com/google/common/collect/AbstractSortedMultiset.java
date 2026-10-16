package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
abstract class AbstractSortedMultiset<E> extends com.google.common.collect.AbstractMultiset<E> implements com.google.common.collect.SortedMultiset<E> {

    @com.google.common.collect.GwtTransient
    final java.util.Comparator<? super E> comparator;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private transient com.google.common.collect.SortedMultiset<E> descendingMultiset;

    abstract java.util.Iterator<com.google.common.collect.Multiset.Entry<E>> descendingEntryIterator();

    AbstractSortedMultiset() {
        this(com.google.common.collect.Ordering.natural());
    }

    AbstractSortedMultiset(java.util.Comparator<? super E> comparator) {
        this.comparator = (java.util.Comparator) com.google.common.base.Preconditions.checkNotNull(comparator);
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public java.util.NavigableSet<E> elementSet() {
        return (java.util.NavigableSet) super.elementSet();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.AbstractMultiset
    public java.util.NavigableSet<E> createElementSet() {
        return new com.google.common.collect.SortedMultisets.NavigableElementSet(this);
    }

    @Override // com.google.common.collect.SortedMultiset, com.google.common.collect.SortedIterable
    public java.util.Comparator<? super E> comparator() {
        return this.comparator;
    }

    @Override // com.google.common.collect.SortedMultiset
    public com.google.common.collect.Multiset.Entry<E> firstEntry() {
        java.util.Iterator<com.google.common.collect.Multiset.Entry<E>> entryIterator = entryIterator();
        if (entryIterator.hasNext()) {
            return entryIterator.next();
        }
        return null;
    }

    @Override // com.google.common.collect.SortedMultiset
    public com.google.common.collect.Multiset.Entry<E> lastEntry() {
        java.util.Iterator<com.google.common.collect.Multiset.Entry<E>> entryIterator = descendingEntryIterator();
        if (entryIterator.hasNext()) {
            return entryIterator.next();
        }
        return null;
    }

    @Override // com.google.common.collect.SortedMultiset
    public com.google.common.collect.Multiset.Entry<E> pollFirstEntry() {
        java.util.Iterator<com.google.common.collect.Multiset.Entry<E>> entryIterator = entryIterator();
        if (entryIterator.hasNext()) {
            com.google.common.collect.Multiset.Entry<E> result = entryIterator.next();
            com.google.common.collect.Multiset.Entry<E> result2 = com.google.common.collect.Multisets.immutableEntry(result.getElement(), result.getCount());
            entryIterator.remove();
            return result2;
        }
        return null;
    }

    @Override // com.google.common.collect.SortedMultiset
    public com.google.common.collect.Multiset.Entry<E> pollLastEntry() {
        java.util.Iterator<com.google.common.collect.Multiset.Entry<E>> entryIterator = descendingEntryIterator();
        if (entryIterator.hasNext()) {
            com.google.common.collect.Multiset.Entry<E> result = entryIterator.next();
            com.google.common.collect.Multiset.Entry<E> result2 = com.google.common.collect.Multisets.immutableEntry(result.getElement(), result.getCount());
            entryIterator.remove();
            return result2;
        }
        return null;
    }

    @Override // com.google.common.collect.SortedMultiset
    public com.google.common.collect.SortedMultiset<E> subMultiset(@org.checkerframework.checker.nullness.compatqual.NullableDecl E fromElement, com.google.common.collect.BoundType fromBoundType, @org.checkerframework.checker.nullness.compatqual.NullableDecl E toElement, com.google.common.collect.BoundType toBoundType) {
        com.google.common.base.Preconditions.checkNotNull(fromBoundType);
        com.google.common.base.Preconditions.checkNotNull(toBoundType);
        return tailMultiset(fromElement, fromBoundType).headMultiset(toElement, toBoundType);
    }

    java.util.Iterator<E> descendingIterator() {
        return com.google.common.collect.Multisets.iteratorImpl(descendingMultiset());
    }

    @Override // com.google.common.collect.SortedMultiset
    public com.google.common.collect.SortedMultiset<E> descendingMultiset() {
        com.google.common.collect.SortedMultiset<E> result = this.descendingMultiset;
        if (result != null) {
            return result;
        }
        com.google.common.collect.SortedMultiset<E> sortedMultisetCreateDescendingMultiset = createDescendingMultiset();
        this.descendingMultiset = sortedMultisetCreateDescendingMultiset;
        return sortedMultisetCreateDescendingMultiset;
    }

    com.google.common.collect.SortedMultiset<E> createDescendingMultiset() {
        return new com.google.common.collect.DescendingMultiset<E>() { // from class: com.google.common.collect.AbstractSortedMultiset.1DescendingMultisetImpl
            @Override // com.google.common.collect.DescendingMultiset
            com.google.common.collect.SortedMultiset<E> forwardMultiset() {
                return com.google.common.collect.AbstractSortedMultiset.this;
            }

            @Override // com.google.common.collect.DescendingMultiset
            java.util.Iterator<com.google.common.collect.Multiset.Entry<E>> entryIterator() {
                return com.google.common.collect.AbstractSortedMultiset.this.descendingEntryIterator();
            }

            @Override // com.google.common.collect.DescendingMultiset, com.google.common.collect.ForwardingCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public java.util.Iterator<E> iterator() {
                return com.google.common.collect.AbstractSortedMultiset.this.descendingIterator();
            }
        };
    }
}
