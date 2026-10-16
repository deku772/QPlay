package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Multisets {
    private Multisets() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> com.google.common.collect.Multiset<E> unmodifiableMultiset(com.google.common.collect.Multiset<? extends E> multiset) {
        if ((multiset instanceof com.google.common.collect.Multisets.UnmodifiableMultiset) || (multiset instanceof com.google.common.collect.ImmutableMultiset)) {
            return multiset;
        }
        return new com.google.common.collect.Multisets.UnmodifiableMultiset((com.google.common.collect.Multiset) com.google.common.base.Preconditions.checkNotNull(multiset));
    }

    @java.lang.Deprecated
    public static <E> com.google.common.collect.Multiset<E> unmodifiableMultiset(com.google.common.collect.ImmutableMultiset<E> multiset) {
        return (com.google.common.collect.Multiset) com.google.common.base.Preconditions.checkNotNull(multiset);
    }

    static class UnmodifiableMultiset<E> extends com.google.common.collect.ForwardingMultiset<E> implements java.io.Serializable {
        private static final long serialVersionUID = 0;
        final com.google.common.collect.Multiset<? extends E> delegate;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        transient java.util.Set<E> elementSet;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        transient java.util.Set<com.google.common.collect.Multiset.Entry<E>> entrySet;

        UnmodifiableMultiset(com.google.common.collect.Multiset<? extends E> delegate) {
            this.delegate = delegate;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        public com.google.common.collect.Multiset<E> delegate() {
            return this.delegate;
        }

        java.util.Set<E> createElementSet() {
            return java.util.Collections.unmodifiableSet(this.delegate.elementSet());
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
        public java.util.Set<E> elementSet() {
            java.util.Set<E> es = this.elementSet;
            if (es != null) {
                return es;
            }
            java.util.Set<E> setCreateElementSet = createElementSet();
            this.elementSet = setCreateElementSet;
            return setCreateElementSet;
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
        public java.util.Set<com.google.common.collect.Multiset.Entry<E>> entrySet() {
            java.util.Set<com.google.common.collect.Multiset.Entry<E>> es = this.entrySet;
            if (es == null) {
                java.util.Set<com.google.common.collect.Multiset.Entry<E>> setUnmodifiableSet = java.util.Collections.unmodifiableSet(this.delegate.entrySet());
                this.entrySet = setUnmodifiableSet;
                return setUnmodifiableSet;
            }
            return es;
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public java.util.Iterator<E> iterator() {
            return com.google.common.collect.Iterators.unmodifiableIterator(this.delegate.iterator());
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Queue
        public boolean add(E element) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
        public int add(E element, int occurences) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection
        public boolean addAll(java.util.Collection<? extends E> elementsToAdd) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean remove(java.lang.Object element) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
        public int remove(java.lang.Object element, int occurrences) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean removeAll(java.util.Collection<?> elementsToRemove) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean retainAll(java.util.Collection<?> elementsToRetain) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public void clear() {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
        public int setCount(E element, int count) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
        public boolean setCount(E element, int oldCount, int newCount) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    public static <E> com.google.common.collect.SortedMultiset<E> unmodifiableSortedMultiset(com.google.common.collect.SortedMultiset<E> sortedMultiset) {
        return new com.google.common.collect.UnmodifiableSortedMultiset((com.google.common.collect.SortedMultiset) com.google.common.base.Preconditions.checkNotNull(sortedMultiset));
    }

    public static <E> com.google.common.collect.Multiset.Entry<E> immutableEntry(@org.checkerframework.checker.nullness.compatqual.NullableDecl E e, int n) {
        return new com.google.common.collect.Multisets.ImmutableEntry(e, n);
    }

    static class ImmutableEntry<E> extends com.google.common.collect.Multisets.AbstractEntry<E> implements java.io.Serializable {
        private static final long serialVersionUID = 0;
        private final int count;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        private final E element;

        ImmutableEntry(@org.checkerframework.checker.nullness.compatqual.NullableDecl E element, int count) {
            this.element = element;
            this.count = count;
            com.google.common.collect.CollectPreconditions.checkNonnegative(count, "count");
        }

        @Override // com.google.common.collect.Multiset.Entry
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        public final E getElement() {
            return this.element;
        }

        @Override // com.google.common.collect.Multiset.Entry
        public final int getCount() {
            return this.count;
        }

        public com.google.common.collect.Multisets.ImmutableEntry<E> nextInBucket() {
            return null;
        }
    }

    public static <E> com.google.common.collect.Multiset<E> filter(com.google.common.collect.Multiset<E> unfiltered, com.google.common.base.Predicate<? super E> predicate) {
        if (unfiltered instanceof com.google.common.collect.Multisets.FilteredMultiset) {
            com.google.common.collect.Multisets.FilteredMultiset<E> filtered = (com.google.common.collect.Multisets.FilteredMultiset) unfiltered;
            com.google.common.base.Predicate<E> combinedPredicate = com.google.common.base.Predicates.and(filtered.predicate, predicate);
            return new com.google.common.collect.Multisets.FilteredMultiset(filtered.unfiltered, combinedPredicate);
        }
        return new com.google.common.collect.Multisets.FilteredMultiset(unfiltered, predicate);
    }

    private static final class FilteredMultiset<E> extends com.google.common.collect.Multisets.ViewMultiset<E> {
        final com.google.common.base.Predicate<? super E> predicate;
        final com.google.common.collect.Multiset<E> unfiltered;

        FilteredMultiset(com.google.common.collect.Multiset<E> unfiltered, com.google.common.base.Predicate<? super E> predicate) {
            super();
            this.unfiltered = (com.google.common.collect.Multiset) com.google.common.base.Preconditions.checkNotNull(unfiltered);
            this.predicate = (com.google.common.base.Predicate) com.google.common.base.Preconditions.checkNotNull(predicate);
        }

        @Override // com.google.common.collect.Multisets.ViewMultiset, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.Multiset
        public com.google.common.collect.UnmodifiableIterator<E> iterator() {
            return com.google.common.collect.Iterators.filter(this.unfiltered.iterator(), this.predicate);
        }

        @Override // com.google.common.collect.AbstractMultiset
        java.util.Set<E> createElementSet() {
            return com.google.common.collect.Sets.filter(this.unfiltered.elementSet(), this.predicate);
        }

        @Override // com.google.common.collect.AbstractMultiset
        java.util.Iterator<E> elementIterator() {
            throw new java.lang.AssertionError("should never be called");
        }

        @Override // com.google.common.collect.AbstractMultiset
        java.util.Set<com.google.common.collect.Multiset.Entry<E>> createEntrySet() {
            return com.google.common.collect.Sets.filter(this.unfiltered.entrySet(), new com.google.common.base.Predicate<com.google.common.collect.Multiset.Entry<E>>() { // from class: com.google.common.collect.Multisets.FilteredMultiset.1
                @Override // com.google.common.base.Predicate
                public boolean apply(com.google.common.collect.Multiset.Entry<E> entry) {
                    return com.google.common.collect.Multisets.FilteredMultiset.this.predicate.apply(entry.getElement());
                }
            });
        }

        @Override // com.google.common.collect.AbstractMultiset
        java.util.Iterator<com.google.common.collect.Multiset.Entry<E>> entryIterator() {
            throw new java.lang.AssertionError("should never be called");
        }

        @Override // com.google.common.collect.Multiset
        public int count(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object element) {
            int count = this.unfiltered.count(element);
            if (count <= 0 || !this.predicate.apply(element)) {
                return 0;
            }
            return count;
        }

        @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
        public int add(@org.checkerframework.checker.nullness.compatqual.NullableDecl E element, int occurrences) {
            com.google.common.base.Preconditions.checkArgument(this.predicate.apply(element), "Element %s does not match predicate %s", element, this.predicate);
            return this.unfiltered.add(element, occurrences);
        }

        @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
        public int remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object element, int occurrences) {
            com.google.common.collect.CollectPreconditions.checkNonnegative(occurrences, "occurrences");
            if (occurrences == 0) {
                return count(element);
            }
            if (contains(element)) {
                return this.unfiltered.remove(element, occurrences);
            }
            return 0;
        }
    }

    static int inferDistinctElements(java.lang.Iterable<?> elements) {
        if (elements instanceof com.google.common.collect.Multiset) {
            return ((com.google.common.collect.Multiset) elements).elementSet().size();
        }
        return 11;
    }

    public static <E> com.google.common.collect.Multiset<E> union(final com.google.common.collect.Multiset<? extends E> multiset1, final com.google.common.collect.Multiset<? extends E> multiset2) {
        com.google.common.base.Preconditions.checkNotNull(multiset1);
        com.google.common.base.Preconditions.checkNotNull(multiset2);
        return new com.google.common.collect.Multisets.ViewMultiset<E>() { // from class: com.google.common.collect.Multisets.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
            public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object element) {
                return multiset1.contains(element) || multiset2.contains(element);
            }

            @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection
            public boolean isEmpty() {
                return multiset1.isEmpty() && multiset2.isEmpty();
            }

            @Override // com.google.common.collect.Multiset
            public int count(java.lang.Object element) {
                return java.lang.Math.max(multiset1.count(element), multiset2.count(element));
            }

            @Override // com.google.common.collect.AbstractMultiset
            java.util.Set<E> createElementSet() {
                return com.google.common.collect.Sets.union(multiset1.elementSet(), multiset2.elementSet());
            }

            @Override // com.google.common.collect.AbstractMultiset
            java.util.Iterator<E> elementIterator() {
                throw new java.lang.AssertionError("should never be called");
            }

            @Override // com.google.common.collect.AbstractMultiset
            java.util.Iterator<com.google.common.collect.Multiset.Entry<E>> entryIterator() {
                final java.util.Iterator<? extends com.google.common.collect.Multiset.Entry<? extends E>> iterator1 = multiset1.entrySet().iterator();
                final java.util.Iterator<? extends com.google.common.collect.Multiset.Entry<? extends E>> iterator2 = multiset2.entrySet().iterator();
                return new com.google.common.collect.AbstractIterator<com.google.common.collect.Multiset.Entry<E>>() { // from class: com.google.common.collect.Multisets.1.1
                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // com.google.common.collect.AbstractIterator
                    public com.google.common.collect.Multiset.Entry<E> computeNext() {
                        if (iterator1.hasNext()) {
                            com.google.common.collect.Multiset.Entry<? extends E> entry1 = (com.google.common.collect.Multiset.Entry) iterator1.next();
                            E element = entry1.getElement();
                            int count = java.lang.Math.max(entry1.getCount(), multiset2.count(element));
                            return com.google.common.collect.Multisets.immutableEntry(element, count);
                        }
                        while (iterator2.hasNext()) {
                            com.google.common.collect.Multiset.Entry<? extends E> entry2 = (com.google.common.collect.Multiset.Entry) iterator2.next();
                            E element2 = entry2.getElement();
                            if (!multiset1.contains(element2)) {
                                return com.google.common.collect.Multisets.immutableEntry(element2, entry2.getCount());
                            }
                        }
                        return endOfData();
                    }
                };
            }
        };
    }

    public static <E> com.google.common.collect.Multiset<E> intersection(final com.google.common.collect.Multiset<E> multiset1, final com.google.common.collect.Multiset<?> multiset2) {
        com.google.common.base.Preconditions.checkNotNull(multiset1);
        com.google.common.base.Preconditions.checkNotNull(multiset2);
        return new com.google.common.collect.Multisets.ViewMultiset<E>() { // from class: com.google.common.collect.Multisets.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.common.collect.Multiset
            public int count(java.lang.Object element) {
                int count1 = multiset1.count(element);
                if (count1 == 0) {
                    return 0;
                }
                return java.lang.Math.min(count1, multiset2.count(element));
            }

            @Override // com.google.common.collect.AbstractMultiset
            java.util.Set<E> createElementSet() {
                return com.google.common.collect.Sets.intersection(multiset1.elementSet(), multiset2.elementSet());
            }

            @Override // com.google.common.collect.AbstractMultiset
            java.util.Iterator<E> elementIterator() {
                throw new java.lang.AssertionError("should never be called");
            }

            @Override // com.google.common.collect.AbstractMultiset
            java.util.Iterator<com.google.common.collect.Multiset.Entry<E>> entryIterator() {
                final java.util.Iterator<com.google.common.collect.Multiset.Entry<E>> iterator1 = multiset1.entrySet().iterator();
                return new com.google.common.collect.AbstractIterator<com.google.common.collect.Multiset.Entry<E>>() { // from class: com.google.common.collect.Multisets.2.1
                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // com.google.common.collect.AbstractIterator
                    public com.google.common.collect.Multiset.Entry<E> computeNext() {
                        while (iterator1.hasNext()) {
                            com.google.common.collect.Multiset.Entry<E> entry1 = (com.google.common.collect.Multiset.Entry) iterator1.next();
                            E element = entry1.getElement();
                            int count = java.lang.Math.min(entry1.getCount(), multiset2.count(element));
                            if (count > 0) {
                                return com.google.common.collect.Multisets.immutableEntry(element, count);
                            }
                        }
                        return endOfData();
                    }
                };
            }
        };
    }

    public static <E> com.google.common.collect.Multiset<E> sum(final com.google.common.collect.Multiset<? extends E> multiset1, final com.google.common.collect.Multiset<? extends E> multiset2) {
        com.google.common.base.Preconditions.checkNotNull(multiset1);
        com.google.common.base.Preconditions.checkNotNull(multiset2);
        return new com.google.common.collect.Multisets.ViewMultiset<E>() { // from class: com.google.common.collect.Multisets.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
            public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object element) {
                return multiset1.contains(element) || multiset2.contains(element);
            }

            @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection
            public boolean isEmpty() {
                return multiset1.isEmpty() && multiset2.isEmpty();
            }

            @Override // com.google.common.collect.Multisets.ViewMultiset, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
            public int size() {
                return com.google.common.math.IntMath.saturatedAdd(multiset1.size(), multiset2.size());
            }

            @Override // com.google.common.collect.Multiset
            public int count(java.lang.Object element) {
                return multiset1.count(element) + multiset2.count(element);
            }

            @Override // com.google.common.collect.AbstractMultiset
            java.util.Set<E> createElementSet() {
                return com.google.common.collect.Sets.union(multiset1.elementSet(), multiset2.elementSet());
            }

            @Override // com.google.common.collect.AbstractMultiset
            java.util.Iterator<E> elementIterator() {
                throw new java.lang.AssertionError("should never be called");
            }

            @Override // com.google.common.collect.AbstractMultiset
            java.util.Iterator<com.google.common.collect.Multiset.Entry<E>> entryIterator() {
                final java.util.Iterator<? extends com.google.common.collect.Multiset.Entry<? extends E>> iterator1 = multiset1.entrySet().iterator();
                final java.util.Iterator<? extends com.google.common.collect.Multiset.Entry<? extends E>> iterator2 = multiset2.entrySet().iterator();
                return new com.google.common.collect.AbstractIterator<com.google.common.collect.Multiset.Entry<E>>() { // from class: com.google.common.collect.Multisets.3.1
                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // com.google.common.collect.AbstractIterator
                    public com.google.common.collect.Multiset.Entry<E> computeNext() {
                        if (iterator1.hasNext()) {
                            com.google.common.collect.Multiset.Entry<? extends E> entry1 = (com.google.common.collect.Multiset.Entry) iterator1.next();
                            E element = entry1.getElement();
                            int count = entry1.getCount() + multiset2.count(element);
                            return com.google.common.collect.Multisets.immutableEntry(element, count);
                        }
                        while (iterator2.hasNext()) {
                            com.google.common.collect.Multiset.Entry<? extends E> entry2 = (com.google.common.collect.Multiset.Entry) iterator2.next();
                            E element2 = entry2.getElement();
                            if (!multiset1.contains(element2)) {
                                return com.google.common.collect.Multisets.immutableEntry(element2, entry2.getCount());
                            }
                        }
                        return endOfData();
                    }
                };
            }
        };
    }

    public static <E> com.google.common.collect.Multiset<E> difference(final com.google.common.collect.Multiset<E> multiset1, final com.google.common.collect.Multiset<?> multiset2) {
        com.google.common.base.Preconditions.checkNotNull(multiset1);
        com.google.common.base.Preconditions.checkNotNull(multiset2);
        return new com.google.common.collect.Multisets.ViewMultiset<E>() { // from class: com.google.common.collect.Multisets.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.common.collect.Multiset
            public int count(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object element) {
                int count1 = multiset1.count(element);
                if (count1 == 0) {
                    return 0;
                }
                return java.lang.Math.max(0, count1 - multiset2.count(element));
            }

            @Override // com.google.common.collect.Multisets.ViewMultiset, com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection
            public void clear() {
                throw new java.lang.UnsupportedOperationException();
            }

            @Override // com.google.common.collect.AbstractMultiset
            java.util.Iterator<E> elementIterator() {
                final java.util.Iterator<com.google.common.collect.Multiset.Entry<E>> iterator1 = multiset1.entrySet().iterator();
                return new com.google.common.collect.AbstractIterator<E>() { // from class: com.google.common.collect.Multisets.4.1
                    @Override // com.google.common.collect.AbstractIterator
                    protected E computeNext() {
                        while (iterator1.hasNext()) {
                            com.google.common.collect.Multiset.Entry<E> entry1 = (com.google.common.collect.Multiset.Entry) iterator1.next();
                            E element = entry1.getElement();
                            if (entry1.getCount() > multiset2.count(element)) {
                                return element;
                            }
                        }
                        return endOfData();
                    }
                };
            }

            @Override // com.google.common.collect.AbstractMultiset
            java.util.Iterator<com.google.common.collect.Multiset.Entry<E>> entryIterator() {
                final java.util.Iterator<com.google.common.collect.Multiset.Entry<E>> iterator1 = multiset1.entrySet().iterator();
                return new com.google.common.collect.AbstractIterator<com.google.common.collect.Multiset.Entry<E>>() { // from class: com.google.common.collect.Multisets.4.2
                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // com.google.common.collect.AbstractIterator
                    public com.google.common.collect.Multiset.Entry<E> computeNext() {
                        while (iterator1.hasNext()) {
                            com.google.common.collect.Multiset.Entry<E> entry1 = (com.google.common.collect.Multiset.Entry) iterator1.next();
                            E element = entry1.getElement();
                            int count = entry1.getCount() - multiset2.count(element);
                            if (count > 0) {
                                return com.google.common.collect.Multisets.immutableEntry(element, count);
                            }
                        }
                        return endOfData();
                    }
                };
            }

            @Override // com.google.common.collect.Multisets.ViewMultiset, com.google.common.collect.AbstractMultiset
            int distinctElements() {
                return com.google.common.collect.Iterators.size(entryIterator());
            }
        };
    }

    public static boolean containsOccurrences(com.google.common.collect.Multiset<?> superMultiset, com.google.common.collect.Multiset<?> subMultiset) {
        com.google.common.base.Preconditions.checkNotNull(superMultiset);
        com.google.common.base.Preconditions.checkNotNull(subMultiset);
        for (com.google.common.collect.Multiset.Entry<?> entry : subMultiset.entrySet()) {
            int superCount = superMultiset.count(entry.getElement());
            if (superCount < entry.getCount()) {
                return false;
            }
        }
        return true;
    }

    public static boolean retainOccurrences(com.google.common.collect.Multiset<?> multisetToModify, com.google.common.collect.Multiset<?> multisetToRetain) {
        return retainOccurrencesImpl(multisetToModify, multisetToRetain);
    }

    private static <E> boolean retainOccurrencesImpl(com.google.common.collect.Multiset<E> multisetToModify, com.google.common.collect.Multiset<?> occurrencesToRetain) {
        com.google.common.base.Preconditions.checkNotNull(multisetToModify);
        com.google.common.base.Preconditions.checkNotNull(occurrencesToRetain);
        java.util.Iterator<com.google.common.collect.Multiset.Entry<E>> entryIterator = multisetToModify.entrySet().iterator();
        boolean changed = false;
        while (entryIterator.hasNext()) {
            com.google.common.collect.Multiset.Entry<E> entry = entryIterator.next();
            int retainCount = occurrencesToRetain.count(entry.getElement());
            if (retainCount == 0) {
                entryIterator.remove();
                changed = true;
            } else if (retainCount < entry.getCount()) {
                multisetToModify.setCount(entry.getElement(), retainCount);
                changed = true;
            }
        }
        return changed;
    }

    public static boolean removeOccurrences(com.google.common.collect.Multiset<?> multisetToModify, java.lang.Iterable<?> occurrencesToRemove) {
        if (occurrencesToRemove instanceof com.google.common.collect.Multiset) {
            return removeOccurrences(multisetToModify, (com.google.common.collect.Multiset<?>) occurrencesToRemove);
        }
        com.google.common.base.Preconditions.checkNotNull(multisetToModify);
        com.google.common.base.Preconditions.checkNotNull(occurrencesToRemove);
        boolean changed = false;
        for (java.lang.Object o : occurrencesToRemove) {
            changed |= multisetToModify.remove(o);
        }
        return changed;
    }

    public static boolean removeOccurrences(com.google.common.collect.Multiset<?> multisetToModify, com.google.common.collect.Multiset<?> occurrencesToRemove) {
        com.google.common.base.Preconditions.checkNotNull(multisetToModify);
        com.google.common.base.Preconditions.checkNotNull(occurrencesToRemove);
        boolean changed = false;
        java.util.Iterator<? extends com.google.common.collect.Multiset.Entry<?>> entryIterator = multisetToModify.entrySet().iterator();
        while (entryIterator.hasNext()) {
            com.google.common.collect.Multiset.Entry<?> entry = entryIterator.next();
            int removeCount = occurrencesToRemove.count(entry.getElement());
            if (removeCount >= entry.getCount()) {
                entryIterator.remove();
                changed = true;
            } else if (removeCount > 0) {
                multisetToModify.remove(entry.getElement(), removeCount);
                changed = true;
            }
        }
        return changed;
    }

    static abstract class AbstractEntry<E> implements com.google.common.collect.Multiset.Entry<E> {
        AbstractEntry() {
        }

        @Override // com.google.common.collect.Multiset.Entry
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
            if (!(object instanceof com.google.common.collect.Multiset.Entry)) {
                return false;
            }
            com.google.common.collect.Multiset.Entry<?> that = (com.google.common.collect.Multiset.Entry) object;
            return getCount() == that.getCount() && com.google.common.base.Objects.equal(getElement(), that.getElement());
        }

        @Override // com.google.common.collect.Multiset.Entry
        public int hashCode() {
            E e = getElement();
            return (e == null ? 0 : e.hashCode()) ^ getCount();
        }

        @Override // com.google.common.collect.Multiset.Entry
        public java.lang.String toString() {
            java.lang.String text = java.lang.String.valueOf(getElement());
            int n = getCount();
            return n == 1 ? text : new java.lang.StringBuilder(java.lang.String.valueOf(text).length() + 14).append(text).append(" x ").append(n).toString();
        }
    }

    static boolean equalsImpl(com.google.common.collect.Multiset<?> multiset, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
        if (object == multiset) {
            return true;
        }
        if (!(object instanceof com.google.common.collect.Multiset)) {
            return false;
        }
        com.google.common.collect.Multiset<?> that = (com.google.common.collect.Multiset) object;
        if (multiset.size() != that.size() || multiset.entrySet().size() != that.entrySet().size()) {
            return false;
        }
        for (com.google.common.collect.Multiset.Entry<?> entry : that.entrySet()) {
            if (multiset.count(entry.getElement()) != entry.getCount()) {
                return false;
            }
        }
        return true;
    }

    static <E> boolean addAllImpl(com.google.common.collect.Multiset<E> self, java.util.Collection<? extends E> elements) {
        com.google.common.base.Preconditions.checkNotNull(self);
        com.google.common.base.Preconditions.checkNotNull(elements);
        if (elements instanceof com.google.common.collect.Multiset) {
            return addAllImpl((com.google.common.collect.Multiset) self, cast(elements));
        }
        if (elements.isEmpty()) {
            return false;
        }
        return com.google.common.collect.Iterators.addAll(self, elements.iterator());
    }

    private static <E> boolean addAllImpl(com.google.common.collect.Multiset<E> self, com.google.common.collect.Multiset<? extends E> elements) {
        if (elements instanceof com.google.common.collect.AbstractMapBasedMultiset) {
            return addAllImpl((com.google.common.collect.Multiset) self, (com.google.common.collect.AbstractMapBasedMultiset) elements);
        }
        if (elements.isEmpty()) {
            return false;
        }
        for (com.google.common.collect.Multiset.Entry<? extends E> entry : elements.entrySet()) {
            self.add(entry.getElement(), entry.getCount());
        }
        return true;
    }

    private static <E> boolean addAllImpl(com.google.common.collect.Multiset<E> self, com.google.common.collect.AbstractMapBasedMultiset<? extends E> elements) {
        if (elements.isEmpty()) {
            return false;
        }
        elements.addTo(self);
        return true;
    }

    static boolean removeAllImpl(com.google.common.collect.Multiset<?> self, java.util.Collection<?> elementsToRemove) {
        java.util.Collection<?> collection;
        if (elementsToRemove instanceof com.google.common.collect.Multiset) {
            collection = ((com.google.common.collect.Multiset) elementsToRemove).elementSet();
        } else {
            collection = elementsToRemove;
        }
        return self.elementSet().removeAll(collection);
    }

    static boolean retainAllImpl(com.google.common.collect.Multiset<?> self, java.util.Collection<?> elementsToRetain) {
        java.util.Collection<?> collection;
        com.google.common.base.Preconditions.checkNotNull(elementsToRetain);
        if (elementsToRetain instanceof com.google.common.collect.Multiset) {
            collection = ((com.google.common.collect.Multiset) elementsToRetain).elementSet();
        } else {
            collection = elementsToRetain;
        }
        return self.elementSet().retainAll(collection);
    }

    static <E> int setCountImpl(com.google.common.collect.Multiset<E> self, E element, int count) {
        com.google.common.collect.CollectPreconditions.checkNonnegative(count, "count");
        int oldCount = self.count(element);
        int delta = count - oldCount;
        if (delta > 0) {
            self.add(element, delta);
        } else if (delta < 0) {
            self.remove(element, -delta);
        }
        return oldCount;
    }

    static <E> boolean setCountImpl(com.google.common.collect.Multiset<E> self, E element, int oldCount, int newCount) {
        com.google.common.collect.CollectPreconditions.checkNonnegative(oldCount, "oldCount");
        com.google.common.collect.CollectPreconditions.checkNonnegative(newCount, "newCount");
        if (self.count(element) == oldCount) {
            self.setCount(element, newCount);
            return true;
        }
        return false;
    }

    static <E> java.util.Iterator<E> elementIterator(java.util.Iterator<com.google.common.collect.Multiset.Entry<E>> entryIterator) {
        return new com.google.common.collect.TransformedIterator<com.google.common.collect.Multiset.Entry<E>, E>(entryIterator) { // from class: com.google.common.collect.Multisets.5
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.TransformedIterator
            public E transform(com.google.common.collect.Multiset.Entry<E> entry) {
                return entry.getElement();
            }
        };
    }

    static abstract class ElementSet<E> extends com.google.common.collect.Sets.ImprovedAbstractSet<E> {
        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public abstract java.util.Iterator<E> iterator();

        abstract com.google.common.collect.Multiset<E> multiset();

        ElementSet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            multiset().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(java.lang.Object o) {
            return multiset().contains(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(java.util.Collection<?> c) {
            return multiset().containsAll(c);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return multiset().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(java.lang.Object o) {
            return multiset().remove(o, Integer.MAX_VALUE) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return multiset().entrySet().size();
        }
    }

    static abstract class EntrySet<E> extends com.google.common.collect.Sets.ImprovedAbstractSet<com.google.common.collect.Multiset.Entry<E>> {
        abstract com.google.common.collect.Multiset<E> multiset();

        EntrySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
            if (!(o instanceof com.google.common.collect.Multiset.Entry)) {
                return false;
            }
            com.google.common.collect.Multiset.Entry<?> entry = (com.google.common.collect.Multiset.Entry) o;
            if (entry.getCount() <= 0) {
                return false;
            }
            int count = multiset().count(entry.getElement());
            return count == entry.getCount();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(java.lang.Object object) {
            if (object instanceof com.google.common.collect.Multiset.Entry) {
                com.google.common.collect.Multiset.Entry<?> entry = (com.google.common.collect.Multiset.Entry) object;
                java.lang.Object element = entry.getElement();
                int entryCount = entry.getCount();
                if (entryCount != 0) {
                    com.google.common.collect.Multiset<java.lang.Object> multiset = multiset();
                    return multiset.setCount(element, entryCount, 0);
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            multiset().clear();
        }
    }

    static <E> java.util.Iterator<E> iteratorImpl(com.google.common.collect.Multiset<E> multiset) {
        return new com.google.common.collect.Multisets.MultisetIteratorImpl(multiset, multiset.entrySet().iterator());
    }

    static final class MultisetIteratorImpl<E> implements java.util.Iterator<E> {
        private boolean canRemove;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        private com.google.common.collect.Multiset.Entry<E> currentEntry;
        private final java.util.Iterator<com.google.common.collect.Multiset.Entry<E>> entryIterator;
        private int laterCount;
        private final com.google.common.collect.Multiset<E> multiset;
        private int totalCount;

        MultisetIteratorImpl(com.google.common.collect.Multiset<E> multiset, java.util.Iterator<com.google.common.collect.Multiset.Entry<E>> entryIterator) {
            this.multiset = multiset;
            this.entryIterator = entryIterator;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.laterCount > 0 || this.entryIterator.hasNext();
        }

        @Override // java.util.Iterator
        public E next() {
            if (!hasNext()) {
                throw new java.util.NoSuchElementException();
            }
            if (this.laterCount == 0) {
                com.google.common.collect.Multiset.Entry<E> next = this.entryIterator.next();
                this.currentEntry = next;
                int count = next.getCount();
                this.laterCount = count;
                this.totalCount = count;
            }
            this.laterCount--;
            this.canRemove = true;
            return this.currentEntry.getElement();
        }

        @Override // java.util.Iterator
        public void remove() {
            com.google.common.collect.CollectPreconditions.checkRemove(this.canRemove);
            if (this.totalCount == 1) {
                this.entryIterator.remove();
            } else {
                this.multiset.remove(this.currentEntry.getElement());
            }
            this.totalCount--;
            this.canRemove = false;
        }
    }

    static int linearTimeSizeImpl(com.google.common.collect.Multiset<?> multiset) {
        long size = 0;
        for (com.google.common.collect.Multiset.Entry<?> entry : multiset.entrySet()) {
            size += entry.getCount();
        }
        return com.google.common.primitives.Ints.saturatedCast(size);
    }

    static <T> com.google.common.collect.Multiset<T> cast(java.lang.Iterable<T> iterable) {
        return (com.google.common.collect.Multiset) iterable;
    }

    public static <E> com.google.common.collect.ImmutableMultiset<E> copyHighestCountFirst(com.google.common.collect.Multiset<E> multiset) {
        com.google.common.collect.Multiset.Entry<E>[] entries = (com.google.common.collect.Multiset.Entry[]) multiset.entrySet().toArray(new com.google.common.collect.Multiset.Entry[0]);
        java.util.Arrays.sort(entries, com.google.common.collect.Multisets.DecreasingCount.INSTANCE);
        return com.google.common.collect.ImmutableMultiset.copyFromEntries(java.util.Arrays.asList(entries));
    }

    private static final class DecreasingCount implements java.util.Comparator<com.google.common.collect.Multiset.Entry<?>> {
        static final com.google.common.collect.Multisets.DecreasingCount INSTANCE = new com.google.common.collect.Multisets.DecreasingCount();

        private DecreasingCount() {
        }

        @Override // java.util.Comparator
        public int compare(com.google.common.collect.Multiset.Entry<?> entry1, com.google.common.collect.Multiset.Entry<?> entry2) {
            return entry2.getCount() - entry1.getCount();
        }
    }

    private static abstract class ViewMultiset<E> extends com.google.common.collect.AbstractMultiset<E> {
        private ViewMultiset() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
        public int size() {
            return com.google.common.collect.Multisets.linearTimeSizeImpl(this);
        }

        @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            elementSet().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.Multiset
        public java.util.Iterator<E> iterator() {
            return com.google.common.collect.Multisets.iteratorImpl(this);
        }

        @Override // com.google.common.collect.AbstractMultiset
        int distinctElements() {
            return elementSet().size();
        }
    }
}
