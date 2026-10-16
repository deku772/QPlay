package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class ImmutableSortedMultiset<E> extends com.google.common.collect.ImmutableSortedMultisetFauxverideShim<E> implements com.google.common.collect.SortedMultiset<E> {

    @com.google.errorprone.annotations.concurrent.LazyInit
    transient com.google.common.collect.ImmutableSortedMultiset<E> descendingMultiset;

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.Multiset
    public abstract com.google.common.collect.ImmutableSortedSet<E> elementSet();

    public abstract com.google.common.collect.ImmutableSortedMultiset<E> headMultiset(E e, com.google.common.collect.BoundType boundType);

    public abstract com.google.common.collect.ImmutableSortedMultiset<E> tailMultiset(E e, com.google.common.collect.BoundType boundType);

    /* JADX WARN: Multi-variable type inference failed */
    public /* bridge */ /* synthetic */ com.google.common.collect.SortedMultiset headMultiset(java.lang.Object obj, com.google.common.collect.BoundType boundType) {
        return headMultiset((com.google.common.collect.ImmutableSortedMultiset<E>) obj, boundType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.SortedMultiset
    public /* bridge */ /* synthetic */ com.google.common.collect.SortedMultiset subMultiset(java.lang.Object obj, com.google.common.collect.BoundType boundType, java.lang.Object obj2, com.google.common.collect.BoundType boundType2) {
        return subMultiset((com.google.common.collect.BoundType) obj, boundType, (com.google.common.collect.BoundType) obj2, boundType2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* bridge */ /* synthetic */ com.google.common.collect.SortedMultiset tailMultiset(java.lang.Object obj, com.google.common.collect.BoundType boundType) {
        return tailMultiset((com.google.common.collect.ImmutableSortedMultiset<E>) obj, boundType);
    }

    public static <E> com.google.common.collect.ImmutableSortedMultiset<E> of() {
        return (com.google.common.collect.ImmutableSortedMultiset<E>) com.google.common.collect.RegularImmutableSortedMultiset.NATURAL_EMPTY_MULTISET;
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static com.google.common.collect.ImmutableSortedMultiset of(java.lang.Comparable comparable) {
        com.google.common.collect.RegularImmutableSortedSet<E> elementSet = (com.google.common.collect.RegularImmutableSortedSet) com.google.common.collect.ImmutableSortedSet.of(comparable);
        long[] cumulativeCounts = {0, 1};
        return new com.google.common.collect.RegularImmutableSortedMultiset(elementSet, cumulativeCounts, 0, 1);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static com.google.common.collect.ImmutableSortedMultiset of(java.lang.Comparable comparable, java.lang.Comparable comparable2) {
        return copyOf(com.google.common.collect.Ordering.natural(), java.util.Arrays.asList(comparable, comparable2));
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static com.google.common.collect.ImmutableSortedMultiset of(java.lang.Comparable comparable, java.lang.Comparable comparable2, java.lang.Comparable comparable3) {
        return copyOf(com.google.common.collect.Ordering.natural(), java.util.Arrays.asList(comparable, comparable2, comparable3));
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static com.google.common.collect.ImmutableSortedMultiset of(java.lang.Comparable comparable, java.lang.Comparable comparable2, java.lang.Comparable comparable3, java.lang.Comparable comparable4) {
        return copyOf(com.google.common.collect.Ordering.natural(), java.util.Arrays.asList(comparable, comparable2, comparable3, comparable4));
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static com.google.common.collect.ImmutableSortedMultiset of(java.lang.Comparable comparable, java.lang.Comparable comparable2, java.lang.Comparable comparable3, java.lang.Comparable comparable4, java.lang.Comparable comparable5) {
        return copyOf(com.google.common.collect.Ordering.natural(), java.util.Arrays.asList(comparable, comparable2, comparable3, comparable4, comparable5));
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;TE;TE;[TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static com.google.common.collect.ImmutableSortedMultiset of(java.lang.Comparable comparable, java.lang.Comparable comparable2, java.lang.Comparable comparable3, java.lang.Comparable comparable4, java.lang.Comparable comparable5, java.lang.Comparable comparable6, java.lang.Comparable... comparableArr) {
        int size = comparableArr.length + 6;
        java.util.List<E> all = com.google.common.collect.Lists.newArrayListWithCapacity(size);
        java.util.Collections.addAll(all, comparable, comparable2, comparable3, comparable4, comparable5, comparable6);
        java.util.Collections.addAll(all, comparableArr);
        return copyOf(com.google.common.collect.Ordering.natural(), all);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>([TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static com.google.common.collect.ImmutableSortedMultiset copyOf(java.lang.Comparable[] comparableArr) {
        return copyOf(com.google.common.collect.Ordering.natural(), java.util.Arrays.asList(comparableArr));
    }

    public static <E> com.google.common.collect.ImmutableSortedMultiset<E> copyOf(java.lang.Iterable<? extends E> elements) {
        com.google.common.collect.Ordering<E> naturalOrder = com.google.common.collect.Ordering.natural();
        return copyOf(naturalOrder, elements);
    }

    public static <E> com.google.common.collect.ImmutableSortedMultiset<E> copyOf(java.util.Iterator<? extends E> elements) {
        com.google.common.collect.Ordering<E> naturalOrder = com.google.common.collect.Ordering.natural();
        return copyOf(naturalOrder, elements);
    }

    public static <E> com.google.common.collect.ImmutableSortedMultiset<E> copyOf(java.util.Comparator<? super E> comparator, java.util.Iterator<? extends E> elements) {
        com.google.common.base.Preconditions.checkNotNull(comparator);
        return new com.google.common.collect.ImmutableSortedMultiset.Builder(comparator).addAll((java.util.Iterator) elements).build();
    }

    public static <E> com.google.common.collect.ImmutableSortedMultiset<E> copyOf(java.util.Comparator<? super E> comparator, java.lang.Iterable<? extends E> elements) {
        if (elements instanceof com.google.common.collect.ImmutableSortedMultiset) {
            com.google.common.collect.ImmutableSortedMultiset<E> multiset = (com.google.common.collect.ImmutableSortedMultiset) elements;
            if (comparator.equals(multiset.comparator())) {
                if (multiset.isPartialView()) {
                    return copyOfSortedEntries(comparator, multiset.entrySet().asList());
                }
                return multiset;
            }
        }
        return new com.google.common.collect.ImmutableSortedMultiset.Builder(comparator).addAll((java.lang.Iterable) elements).build();
    }

    public static <E> com.google.common.collect.ImmutableSortedMultiset<E> copyOfSorted(com.google.common.collect.SortedMultiset<E> sortedMultiset) {
        return copyOfSortedEntries(sortedMultiset.comparator(), com.google.common.collect.Lists.newArrayList(sortedMultiset.entrySet()));
    }

    private static <E> com.google.common.collect.ImmutableSortedMultiset<E> copyOfSortedEntries(java.util.Comparator<? super E> comparator, java.util.Collection<com.google.common.collect.Multiset.Entry<E>> entries) {
        if (entries.isEmpty()) {
            return emptyMultiset(comparator);
        }
        com.google.common.collect.ImmutableList.Builder<E> elementsBuilder = new com.google.common.collect.ImmutableList.Builder<>(entries.size());
        long[] cumulativeCounts = new long[entries.size() + 1];
        int i = 0;
        for (com.google.common.collect.Multiset.Entry<E> entry : entries) {
            elementsBuilder.add((com.google.common.collect.ImmutableList.Builder<E>) entry.getElement());
            cumulativeCounts[i + 1] = cumulativeCounts[i] + entry.getCount();
            i++;
        }
        return new com.google.common.collect.RegularImmutableSortedMultiset(new com.google.common.collect.RegularImmutableSortedSet(elementsBuilder.build(), comparator), cumulativeCounts, 0, entries.size());
    }

    static <E> com.google.common.collect.ImmutableSortedMultiset<E> emptyMultiset(java.util.Comparator<? super E> comparator) {
        if (com.google.common.collect.Ordering.natural().equals(comparator)) {
            return (com.google.common.collect.ImmutableSortedMultiset<E>) com.google.common.collect.RegularImmutableSortedMultiset.NATURAL_EMPTY_MULTISET;
        }
        return new com.google.common.collect.RegularImmutableSortedMultiset(comparator);
    }

    ImmutableSortedMultiset() {
    }

    @Override // com.google.common.collect.SortedMultiset, com.google.common.collect.SortedIterable
    public final java.util.Comparator<? super E> comparator() {
        return elementSet().comparator();
    }

    @Override // com.google.common.collect.SortedMultiset
    public com.google.common.collect.ImmutableSortedMultiset<E> descendingMultiset() {
        com.google.common.collect.ImmutableSortedMultiset<E> descendingImmutableSortedMultiset;
        com.google.common.collect.ImmutableSortedMultiset<E> result = this.descendingMultiset;
        if (result == null) {
            if (isEmpty()) {
                descendingImmutableSortedMultiset = emptyMultiset(com.google.common.collect.Ordering.from(comparator()).reverse());
            } else {
                descendingImmutableSortedMultiset = new com.google.common.collect.DescendingImmutableSortedMultiset<>(this);
            }
            this.descendingMultiset = descendingImmutableSortedMultiset;
            return descendingImmutableSortedMultiset;
        }
        return result;
    }

    @Override // com.google.common.collect.SortedMultiset
    @java.lang.Deprecated
    public final com.google.common.collect.Multiset.Entry<E> pollFirstEntry() {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.SortedMultiset
    @java.lang.Deprecated
    public final com.google.common.collect.Multiset.Entry<E> pollLastEntry() {
        throw new java.lang.UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.SortedMultiset
    public com.google.common.collect.ImmutableSortedMultiset<E> subMultiset(E e, com.google.common.collect.BoundType lowerBoundType, E e2, com.google.common.collect.BoundType upperBoundType) {
        com.google.common.base.Preconditions.checkArgument(comparator().compare(e, e2) <= 0, "Expected lowerBound <= upperBound but %s > %s", e, e2);
        return tailMultiset((com.google.common.collect.ImmutableSortedMultiset<E>) e, lowerBoundType).headMultiset((com.google.common.collect.ImmutableSortedMultiset<E>) e2, upperBoundType);
    }

    public static <E> com.google.common.collect.ImmutableSortedMultiset.Builder<E> orderedBy(java.util.Comparator<E> comparator) {
        return new com.google.common.collect.ImmutableSortedMultiset.Builder<>(comparator);
    }

    public static <E extends java.lang.Comparable<?>> com.google.common.collect.ImmutableSortedMultiset.Builder<E> reverseOrder() {
        return new com.google.common.collect.ImmutableSortedMultiset.Builder<>(com.google.common.collect.Ordering.natural().reverse());
    }

    public static <E extends java.lang.Comparable<?>> com.google.common.collect.ImmutableSortedMultiset.Builder<E> naturalOrder() {
        return new com.google.common.collect.ImmutableSortedMultiset.Builder<>(com.google.common.collect.Ordering.natural());
    }

    public static class Builder<E> extends com.google.common.collect.ImmutableMultiset.Builder<E> {
        private final java.util.Comparator<? super E> comparator;
        private int[] counts;
        E[] elements;
        private boolean forceCopyElements;
        private int length;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableMultiset.Builder, com.google.common.collect.ImmutableCollection.Builder
        public /* bridge */ /* synthetic */ com.google.common.collect.ImmutableCollection.Builder add(java.lang.Object obj) {
            return add((com.google.common.collect.ImmutableSortedMultiset.Builder<E>) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableMultiset.Builder, com.google.common.collect.ImmutableCollection.Builder
        public /* bridge */ /* synthetic */ com.google.common.collect.ImmutableMultiset.Builder add(java.lang.Object obj) {
            return add((com.google.common.collect.ImmutableSortedMultiset.Builder<E>) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableMultiset.Builder
        public /* bridge */ /* synthetic */ com.google.common.collect.ImmutableMultiset.Builder addCopies(java.lang.Object obj, int i) {
            return addCopies((com.google.common.collect.ImmutableSortedMultiset.Builder<E>) obj, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableMultiset.Builder
        public /* bridge */ /* synthetic */ com.google.common.collect.ImmutableMultiset.Builder setCount(java.lang.Object obj, int i) {
            return setCount((com.google.common.collect.ImmutableSortedMultiset.Builder<E>) obj, i);
        }

        public Builder(java.util.Comparator<? super E> comparator) {
            super(true);
            this.comparator = (java.util.Comparator) com.google.common.base.Preconditions.checkNotNull(comparator);
            this.elements = (E[]) new java.lang.Object[4];
            this.counts = new int[4];
        }

        private void maintenance() {
            int i = this.length;
            E[] eArr = this.elements;
            if (i == eArr.length) {
                dedupAndCoalesce(true);
            } else if (this.forceCopyElements) {
                this.elements = (E[]) java.util.Arrays.copyOf(eArr, eArr.length);
            }
            this.forceCopyElements = false;
        }

        private void dedupAndCoalesce(boolean z) {
            int i = this.length;
            if (i == 0) {
                return;
            }
            java.lang.Object[] objArr = (E[]) java.util.Arrays.copyOf(this.elements, i);
            java.util.Arrays.sort(objArr, this.comparator);
            int i2 = 1;
            for (int i3 = 1; i3 < objArr.length; i3++) {
                if (this.comparator.compare((java.lang.Object) objArr[i2 - 1], (java.lang.Object) objArr[i3]) < 0) {
                    objArr[i2] = objArr[i3];
                    i2++;
                }
            }
            java.util.Arrays.fill(objArr, i2, this.length, (java.lang.Object) null);
            if (z) {
                int i4 = i2 * 4;
                int i5 = this.length;
                if (i4 > i5 * 3) {
                    objArr = (E[]) java.util.Arrays.copyOf(objArr, com.google.common.math.IntMath.saturatedAdd(i5, (i5 / 2) + 1));
                }
            }
            int[] iArr = new int[objArr.length];
            for (int i6 = 0; i6 < this.length; i6++) {
                int iBinarySearch = java.util.Arrays.binarySearch(objArr, 0, i2, this.elements[i6], this.comparator);
                int[] iArr2 = this.counts;
                if (iArr2[i6] >= 0) {
                    iArr[iBinarySearch] = iArr[iBinarySearch] + iArr2[i6];
                } else {
                    iArr[iBinarySearch] = ~iArr2[i6];
                }
            }
            this.elements = (E[]) objArr;
            this.counts = iArr;
            this.length = i2;
        }

        @Override // com.google.common.collect.ImmutableMultiset.Builder, com.google.common.collect.ImmutableCollection.Builder
        public com.google.common.collect.ImmutableSortedMultiset.Builder<E> add(E element) {
            return addCopies((com.google.common.collect.ImmutableSortedMultiset.Builder<E>) element, 1);
        }

        @Override // com.google.common.collect.ImmutableMultiset.Builder, com.google.common.collect.ImmutableCollection.Builder
        public com.google.common.collect.ImmutableSortedMultiset.Builder<E> add(E... elements) {
            for (E element : elements) {
                add((com.google.common.collect.ImmutableSortedMultiset.Builder<E>) element);
            }
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultiset.Builder
        public com.google.common.collect.ImmutableSortedMultiset.Builder<E> addCopies(E element, int occurrences) {
            com.google.common.base.Preconditions.checkNotNull(element);
            com.google.common.collect.CollectPreconditions.checkNonnegative(occurrences, "occurrences");
            if (occurrences == 0) {
                return this;
            }
            maintenance();
            E[] eArr = this.elements;
            int i = this.length;
            eArr[i] = element;
            this.counts[i] = occurrences;
            this.length = i + 1;
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultiset.Builder
        public com.google.common.collect.ImmutableSortedMultiset.Builder<E> setCount(E element, int count) {
            com.google.common.base.Preconditions.checkNotNull(element);
            com.google.common.collect.CollectPreconditions.checkNonnegative(count, "count");
            maintenance();
            E[] eArr = this.elements;
            int i = this.length;
            eArr[i] = element;
            this.counts[i] = ~count;
            this.length = i + 1;
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultiset.Builder, com.google.common.collect.ImmutableCollection.Builder
        public com.google.common.collect.ImmutableSortedMultiset.Builder<E> addAll(java.lang.Iterable<? extends E> elements) {
            if (elements instanceof com.google.common.collect.Multiset) {
                for (com.google.common.collect.Multiset.Entry<E> entry : ((com.google.common.collect.Multiset) elements).entrySet()) {
                    addCopies((com.google.common.collect.ImmutableSortedMultiset.Builder<E>) entry.getElement(), entry.getCount());
                }
            } else {
                for (E e : elements) {
                    add((com.google.common.collect.ImmutableSortedMultiset.Builder<E>) e);
                }
            }
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultiset.Builder, com.google.common.collect.ImmutableCollection.Builder
        public com.google.common.collect.ImmutableSortedMultiset.Builder<E> addAll(java.util.Iterator<? extends E> elements) {
            while (elements.hasNext()) {
                add((com.google.common.collect.ImmutableSortedMultiset.Builder<E>) elements.next());
            }
            return this;
        }

        private void dedupAndCoalesceAndDeleteEmpty() {
            dedupAndCoalesce(false);
            int size = 0;
            int i = 0;
            while (true) {
                int i2 = this.length;
                if (i < i2) {
                    int[] iArr = this.counts;
                    if (iArr[i] > 0) {
                        E[] eArr = this.elements;
                        eArr[size] = eArr[i];
                        iArr[size] = iArr[i];
                        size++;
                    }
                    i++;
                } else {
                    java.util.Arrays.fill(this.elements, size, i2, (java.lang.Object) null);
                    java.util.Arrays.fill(this.counts, size, this.length, 0);
                    this.length = size;
                    return;
                }
            }
        }

        @Override // com.google.common.collect.ImmutableMultiset.Builder, com.google.common.collect.ImmutableCollection.Builder
        public com.google.common.collect.ImmutableSortedMultiset<E> build() {
            dedupAndCoalesceAndDeleteEmpty();
            int i = this.length;
            if (i == 0) {
                return com.google.common.collect.ImmutableSortedMultiset.emptyMultiset(this.comparator);
            }
            com.google.common.collect.RegularImmutableSortedSet<E> elementSet = (com.google.common.collect.RegularImmutableSortedSet) com.google.common.collect.ImmutableSortedSet.construct(this.comparator, i, this.elements);
            long[] cumulativeCounts = new long[this.length + 1];
            for (int i2 = 0; i2 < this.length; i2++) {
                cumulativeCounts[i2 + 1] = cumulativeCounts[i2] + this.counts[i2];
            }
            this.forceCopyElements = true;
            return new com.google.common.collect.RegularImmutableSortedMultiset(elementSet, cumulativeCounts, 0, this.length);
        }
    }

    private static final class SerializedForm<E> implements java.io.Serializable {
        final java.util.Comparator<? super E> comparator;
        final int[] counts;
        final E[] elements;

        SerializedForm(com.google.common.collect.SortedMultiset<E> sortedMultiset) {
            this.comparator = sortedMultiset.comparator();
            int size = sortedMultiset.entrySet().size();
            this.elements = (E[]) new java.lang.Object[size];
            this.counts = new int[size];
            int i = 0;
            for (com.google.common.collect.Multiset.Entry<E> entry : sortedMultiset.entrySet()) {
                this.elements[i] = entry.getElement();
                this.counts[i] = entry.getCount();
                i++;
            }
        }

        java.lang.Object readResolve() {
            int n = this.elements.length;
            com.google.common.collect.ImmutableSortedMultiset.Builder<E> builder = new com.google.common.collect.ImmutableSortedMultiset.Builder<>(this.comparator);
            for (int i = 0; i < n; i++) {
                builder.addCopies((com.google.common.collect.ImmutableSortedMultiset.Builder<E>) this.elements[i], this.counts[i]);
            }
            return builder.build();
        }
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
    java.lang.Object writeReplace() {
        return new com.google.common.collect.ImmutableSortedMultiset.SerializedForm(this);
    }
}
