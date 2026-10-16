package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class ForwardingSortedMultiset<E> extends com.google.common.collect.ForwardingMultiset<E> implements com.google.common.collect.SortedMultiset<E> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
    public abstract com.google.common.collect.SortedMultiset<E> delegate();

    protected ForwardingSortedMultiset() {
    }

    @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
    public java.util.NavigableSet<E> elementSet() {
        return delegate().elementSet();
    }

    protected class StandardElementSet extends com.google.common.collect.SortedMultisets.NavigableElementSet<E> {
        public StandardElementSet(com.google.common.collect.ForwardingSortedMultiset this$0) {
            super(this$0);
        }
    }

    @Override // com.google.common.collect.SortedMultiset, com.google.common.collect.SortedIterable
    public java.util.Comparator<? super E> comparator() {
        return delegate().comparator();
    }

    @Override // com.google.common.collect.SortedMultiset
    public com.google.common.collect.SortedMultiset<E> descendingMultiset() {
        return delegate().descendingMultiset();
    }

    protected abstract class StandardDescendingMultiset extends com.google.common.collect.DescendingMultiset<E> {
        public StandardDescendingMultiset() {
        }

        @Override // com.google.common.collect.DescendingMultiset
        com.google.common.collect.SortedMultiset<E> forwardMultiset() {
            return com.google.common.collect.ForwardingSortedMultiset.this;
        }
    }

    @Override // com.google.common.collect.SortedMultiset
    public com.google.common.collect.Multiset.Entry<E> firstEntry() {
        return delegate().firstEntry();
    }

    protected com.google.common.collect.Multiset.Entry<E> standardFirstEntry() {
        java.util.Iterator<com.google.common.collect.Multiset.Entry<E>> entryIterator = entrySet().iterator();
        if (!entryIterator.hasNext()) {
            return null;
        }
        com.google.common.collect.Multiset.Entry<E> entry = entryIterator.next();
        return com.google.common.collect.Multisets.immutableEntry(entry.getElement(), entry.getCount());
    }

    @Override // com.google.common.collect.SortedMultiset
    public com.google.common.collect.Multiset.Entry<E> lastEntry() {
        return delegate().lastEntry();
    }

    protected com.google.common.collect.Multiset.Entry<E> standardLastEntry() {
        java.util.Iterator<com.google.common.collect.Multiset.Entry<E>> entryIterator = descendingMultiset().entrySet().iterator();
        if (!entryIterator.hasNext()) {
            return null;
        }
        com.google.common.collect.Multiset.Entry<E> entry = entryIterator.next();
        return com.google.common.collect.Multisets.immutableEntry(entry.getElement(), entry.getCount());
    }

    @Override // com.google.common.collect.SortedMultiset
    public com.google.common.collect.Multiset.Entry<E> pollFirstEntry() {
        return delegate().pollFirstEntry();
    }

    protected com.google.common.collect.Multiset.Entry<E> standardPollFirstEntry() {
        java.util.Iterator<com.google.common.collect.Multiset.Entry<E>> entryIterator = entrySet().iterator();
        if (!entryIterator.hasNext()) {
            return null;
        }
        com.google.common.collect.Multiset.Entry<E> entry = entryIterator.next();
        com.google.common.collect.Multiset.Entry<E> entry2 = com.google.common.collect.Multisets.immutableEntry(entry.getElement(), entry.getCount());
        entryIterator.remove();
        return entry2;
    }

    @Override // com.google.common.collect.SortedMultiset
    public com.google.common.collect.Multiset.Entry<E> pollLastEntry() {
        return delegate().pollLastEntry();
    }

    protected com.google.common.collect.Multiset.Entry<E> standardPollLastEntry() {
        java.util.Iterator<com.google.common.collect.Multiset.Entry<E>> entryIterator = descendingMultiset().entrySet().iterator();
        if (!entryIterator.hasNext()) {
            return null;
        }
        com.google.common.collect.Multiset.Entry<E> entry = entryIterator.next();
        com.google.common.collect.Multiset.Entry<E> entry2 = com.google.common.collect.Multisets.immutableEntry(entry.getElement(), entry.getCount());
        entryIterator.remove();
        return entry2;
    }

    @Override // com.google.common.collect.SortedMultiset
    public com.google.common.collect.SortedMultiset<E> headMultiset(E upperBound, com.google.common.collect.BoundType boundType) {
        return delegate().headMultiset(upperBound, boundType);
    }

    @Override // com.google.common.collect.SortedMultiset
    public com.google.common.collect.SortedMultiset<E> subMultiset(E lowerBound, com.google.common.collect.BoundType lowerBoundType, E upperBound, com.google.common.collect.BoundType upperBoundType) {
        return delegate().subMultiset(lowerBound, lowerBoundType, upperBound, upperBoundType);
    }

    protected com.google.common.collect.SortedMultiset<E> standardSubMultiset(E lowerBound, com.google.common.collect.BoundType lowerBoundType, E upperBound, com.google.common.collect.BoundType upperBoundType) {
        return tailMultiset(lowerBound, lowerBoundType).headMultiset(upperBound, upperBoundType);
    }

    @Override // com.google.common.collect.SortedMultiset
    public com.google.common.collect.SortedMultiset<E> tailMultiset(E lowerBound, com.google.common.collect.BoundType boundType) {
        return delegate().tailMultiset(lowerBound, boundType);
    }
}
