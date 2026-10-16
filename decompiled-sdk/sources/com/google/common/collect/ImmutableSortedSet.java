package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class ImmutableSortedSet<E> extends com.google.common.collect.ImmutableSortedSetFauxverideShim<E> implements java.util.NavigableSet<E>, com.google.common.collect.SortedIterable<E> {
    final transient java.util.Comparator<? super E> comparator;

    @com.google.errorprone.annotations.concurrent.LazyInit
    transient com.google.common.collect.ImmutableSortedSet<E> descendingSet;

    abstract com.google.common.collect.ImmutableSortedSet<E> createDescendingSet();

    @Override // java.util.NavigableSet
    public abstract com.google.common.collect.UnmodifiableIterator<E> descendingIterator();

    abstract com.google.common.collect.ImmutableSortedSet<E> headSetImpl(E e, boolean z);

    abstract int indexOf(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj);

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.SortedIterable
    public abstract com.google.common.collect.UnmodifiableIterator<E> iterator();

    abstract com.google.common.collect.ImmutableSortedSet<E> subSetImpl(E e, boolean z, E e2, boolean z2);

    abstract com.google.common.collect.ImmutableSortedSet<E> tailSetImpl(E e, boolean z);

    /* JADX WARN: Multi-variable type inference failed */
    public /* bridge */ /* synthetic */ java.util.NavigableSet headSet(java.lang.Object obj, boolean z) {
        return headSet((com.google.common.collect.ImmutableSortedSet<E>) obj, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* bridge */ /* synthetic */ java.util.SortedSet headSet(java.lang.Object obj) {
        return headSet((com.google.common.collect.ImmutableSortedSet<E>) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* bridge */ /* synthetic */ java.util.NavigableSet subSet(java.lang.Object obj, boolean z, java.lang.Object obj2, boolean z2) {
        return subSet((boolean) obj, z, (boolean) obj2, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* bridge */ /* synthetic */ java.util.NavigableSet tailSet(java.lang.Object obj, boolean z) {
        return tailSet((com.google.common.collect.ImmutableSortedSet<E>) obj, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* bridge */ /* synthetic */ java.util.SortedSet tailSet(java.lang.Object obj) {
        return tailSet((com.google.common.collect.ImmutableSortedSet<E>) obj);
    }

    static <E> com.google.common.collect.RegularImmutableSortedSet<E> emptySet(java.util.Comparator<? super E> comparator) {
        if (com.google.common.collect.Ordering.natural().equals(comparator)) {
            return (com.google.common.collect.RegularImmutableSortedSet<E>) com.google.common.collect.RegularImmutableSortedSet.NATURAL_EMPTY_SET;
        }
        return new com.google.common.collect.RegularImmutableSortedSet<>(com.google.common.collect.ImmutableList.of(), comparator);
    }

    public static <E> com.google.common.collect.ImmutableSortedSet<E> of() {
        return com.google.common.collect.RegularImmutableSortedSet.NATURAL_EMPTY_SET;
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;)Lcom/google/common/collect/ImmutableSortedSet<TE;>; */
    public static com.google.common.collect.ImmutableSortedSet of(java.lang.Comparable comparable) {
        return new com.google.common.collect.RegularImmutableSortedSet(com.google.common.collect.ImmutableList.of(comparable), com.google.common.collect.Ordering.natural());
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;)Lcom/google/common/collect/ImmutableSortedSet<TE;>; */
    public static com.google.common.collect.ImmutableSortedSet of(java.lang.Comparable comparable, java.lang.Comparable comparable2) {
        return construct(com.google.common.collect.Ordering.natural(), 2, comparable, comparable2);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;)Lcom/google/common/collect/ImmutableSortedSet<TE;>; */
    public static com.google.common.collect.ImmutableSortedSet of(java.lang.Comparable comparable, java.lang.Comparable comparable2, java.lang.Comparable comparable3) {
        return construct(com.google.common.collect.Ordering.natural(), 3, comparable, comparable2, comparable3);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;)Lcom/google/common/collect/ImmutableSortedSet<TE;>; */
    public static com.google.common.collect.ImmutableSortedSet of(java.lang.Comparable comparable, java.lang.Comparable comparable2, java.lang.Comparable comparable3, java.lang.Comparable comparable4) {
        return construct(com.google.common.collect.Ordering.natural(), 4, comparable, comparable2, comparable3, comparable4);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;TE;)Lcom/google/common/collect/ImmutableSortedSet<TE;>; */
    public static com.google.common.collect.ImmutableSortedSet of(java.lang.Comparable comparable, java.lang.Comparable comparable2, java.lang.Comparable comparable3, java.lang.Comparable comparable4, java.lang.Comparable comparable5) {
        return construct(com.google.common.collect.Ordering.natural(), 5, comparable, comparable2, comparable3, comparable4, comparable5);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;TE;TE;[TE;)Lcom/google/common/collect/ImmutableSortedSet<TE;>; */
    public static com.google.common.collect.ImmutableSortedSet of(java.lang.Comparable comparable, java.lang.Comparable comparable2, java.lang.Comparable comparable3, java.lang.Comparable comparable4, java.lang.Comparable comparable5, java.lang.Comparable comparable6, java.lang.Comparable... comparableArr) {
        java.lang.Comparable[] contents = new java.lang.Comparable[comparableArr.length + 6];
        contents[0] = comparable;
        contents[1] = comparable2;
        contents[2] = comparable3;
        contents[3] = comparable4;
        contents[4] = comparable5;
        contents[5] = comparable6;
        java.lang.System.arraycopy(comparableArr, 0, contents, 6, comparableArr.length);
        return construct(com.google.common.collect.Ordering.natural(), contents.length, contents);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>([TE;)Lcom/google/common/collect/ImmutableSortedSet<TE;>; */
    public static com.google.common.collect.ImmutableSortedSet copyOf(java.lang.Comparable[] comparableArr) {
        return construct(com.google.common.collect.Ordering.natural(), comparableArr.length, (java.lang.Object[]) comparableArr.clone());
    }

    public static <E> com.google.common.collect.ImmutableSortedSet<E> copyOf(java.lang.Iterable<? extends E> elements) {
        com.google.common.collect.Ordering<E> naturalOrder = com.google.common.collect.Ordering.natural();
        return copyOf(naturalOrder, elements);
    }

    public static <E> com.google.common.collect.ImmutableSortedSet<E> copyOf(java.util.Collection<? extends E> elements) {
        com.google.common.collect.Ordering<E> naturalOrder = com.google.common.collect.Ordering.natural();
        return copyOf((java.util.Comparator) naturalOrder, (java.util.Collection) elements);
    }

    public static <E> com.google.common.collect.ImmutableSortedSet<E> copyOf(java.util.Iterator<? extends E> elements) {
        com.google.common.collect.Ordering<E> naturalOrder = com.google.common.collect.Ordering.natural();
        return copyOf(naturalOrder, elements);
    }

    public static <E> com.google.common.collect.ImmutableSortedSet<E> copyOf(java.util.Comparator<? super E> comparator, java.util.Iterator<? extends E> elements) {
        return new com.google.common.collect.ImmutableSortedSet.Builder(comparator).addAll((java.util.Iterator) elements).build();
    }

    public static <E> com.google.common.collect.ImmutableSortedSet<E> copyOf(java.util.Comparator<? super E> comparator, java.lang.Iterable<? extends E> elements) {
        com.google.common.base.Preconditions.checkNotNull(comparator);
        boolean hasSameComparator = com.google.common.collect.SortedIterables.hasSameComparator(comparator, elements);
        if (hasSameComparator && (elements instanceof com.google.common.collect.ImmutableSortedSet)) {
            com.google.common.collect.ImmutableSortedSet<E> original = (com.google.common.collect.ImmutableSortedSet) elements;
            if (!original.isPartialView()) {
                return original;
            }
        }
        java.lang.Object[] array = com.google.common.collect.Iterables.toArray(elements);
        return construct(comparator, array.length, array);
    }

    public static <E> com.google.common.collect.ImmutableSortedSet<E> copyOf(java.util.Comparator<? super E> comparator, java.util.Collection<? extends E> elements) {
        return copyOf((java.util.Comparator) comparator, (java.lang.Iterable) elements);
    }

    public static <E> com.google.common.collect.ImmutableSortedSet<E> copyOfSorted(java.util.SortedSet<E> sortedSet) {
        java.util.Comparator<? super E> comparator = com.google.common.collect.SortedIterables.comparator(sortedSet);
        com.google.common.collect.ImmutableList<E> list = com.google.common.collect.ImmutableList.copyOf((java.util.Collection) sortedSet);
        if (list.isEmpty()) {
            return emptySet(comparator);
        }
        return new com.google.common.collect.RegularImmutableSortedSet(list, comparator);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <E> com.google.common.collect.ImmutableSortedSet<E> construct(java.util.Comparator<? super E> comparator, int i, E... eArr) {
        if (i == 0) {
            return emptySet(comparator);
        }
        com.google.common.collect.ObjectArrays.checkElementsNotNull(eArr, i);
        java.util.Arrays.sort(eArr, 0, i, comparator);
        int i2 = 1;
        for (int i3 = 1; i3 < i; i3++) {
            android.R.color colorVar = (java.lang.Object) eArr[i3];
            if (comparator.compare(colorVar, (java.lang.Object) eArr[i2 - 1]) != 0) {
                eArr[i2] = colorVar;
                i2++;
            }
        }
        java.util.Arrays.fill(eArr, i2, i, (java.lang.Object) null);
        if (i2 < eArr.length / 2) {
            eArr = (E[]) java.util.Arrays.copyOf(eArr, i2);
        }
        return new com.google.common.collect.RegularImmutableSortedSet(com.google.common.collect.ImmutableList.asImmutableList(eArr, i2), comparator);
    }

    public static <E> com.google.common.collect.ImmutableSortedSet.Builder<E> orderedBy(java.util.Comparator<E> comparator) {
        return new com.google.common.collect.ImmutableSortedSet.Builder<>(comparator);
    }

    public static <E extends java.lang.Comparable<?>> com.google.common.collect.ImmutableSortedSet.Builder<E> reverseOrder() {
        return new com.google.common.collect.ImmutableSortedSet.Builder<>(java.util.Collections.reverseOrder());
    }

    public static <E extends java.lang.Comparable<?>> com.google.common.collect.ImmutableSortedSet.Builder<E> naturalOrder() {
        return new com.google.common.collect.ImmutableSortedSet.Builder<>(com.google.common.collect.Ordering.natural());
    }

    public static final class Builder<E> extends com.google.common.collect.ImmutableSet.Builder<E> {
        private final java.util.Comparator<? super E> comparator;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableSet.Builder, com.google.common.collect.ImmutableCollection.ArrayBasedBuilder, com.google.common.collect.ImmutableCollection.Builder
        public /* bridge */ /* synthetic */ com.google.common.collect.ImmutableCollection.ArrayBasedBuilder add(java.lang.Object obj) {
            return add((com.google.common.collect.ImmutableSortedSet.Builder<E>) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableSet.Builder, com.google.common.collect.ImmutableCollection.ArrayBasedBuilder, com.google.common.collect.ImmutableCollection.Builder
        public /* bridge */ /* synthetic */ com.google.common.collect.ImmutableCollection.Builder add(java.lang.Object obj) {
            return add((com.google.common.collect.ImmutableSortedSet.Builder<E>) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableSet.Builder, com.google.common.collect.ImmutableCollection.ArrayBasedBuilder, com.google.common.collect.ImmutableCollection.Builder
        public /* bridge */ /* synthetic */ com.google.common.collect.ImmutableSet.Builder add(java.lang.Object obj) {
            return add((com.google.common.collect.ImmutableSortedSet.Builder<E>) obj);
        }

        public Builder(java.util.Comparator<? super E> comparator) {
            this.comparator = (java.util.Comparator) com.google.common.base.Preconditions.checkNotNull(comparator);
        }

        @Override // com.google.common.collect.ImmutableSet.Builder, com.google.common.collect.ImmutableCollection.ArrayBasedBuilder, com.google.common.collect.ImmutableCollection.Builder
        public com.google.common.collect.ImmutableSortedSet.Builder<E> add(E element) {
            super.add((com.google.common.collect.ImmutableSortedSet.Builder<E>) element);
            return this;
        }

        @Override // com.google.common.collect.ImmutableSet.Builder, com.google.common.collect.ImmutableCollection.ArrayBasedBuilder, com.google.common.collect.ImmutableCollection.Builder
        public com.google.common.collect.ImmutableSortedSet.Builder<E> add(E... elements) {
            super.add((java.lang.Object[]) elements);
            return this;
        }

        @Override // com.google.common.collect.ImmutableSet.Builder, com.google.common.collect.ImmutableCollection.ArrayBasedBuilder, com.google.common.collect.ImmutableCollection.Builder
        public com.google.common.collect.ImmutableSortedSet.Builder<E> addAll(java.lang.Iterable<? extends E> elements) {
            super.addAll((java.lang.Iterable) elements);
            return this;
        }

        @Override // com.google.common.collect.ImmutableSet.Builder, com.google.common.collect.ImmutableCollection.Builder
        public com.google.common.collect.ImmutableSortedSet.Builder<E> addAll(java.util.Iterator<? extends E> elements) {
            super.addAll((java.util.Iterator) elements);
            return this;
        }

        @Override // com.google.common.collect.ImmutableSet.Builder, com.google.common.collect.ImmutableCollection.Builder
        public com.google.common.collect.ImmutableSortedSet<E> build() {
            com.google.common.collect.ImmutableSortedSet<E> result = com.google.common.collect.ImmutableSortedSet.construct(this.comparator, this.size, this.contents);
            this.size = result.size();
            this.forceCopy = true;
            return result;
        }
    }

    int unsafeCompare(java.lang.Object a, java.lang.Object b) {
        return unsafeCompare(this.comparator, a, b);
    }

    static int unsafeCompare(java.util.Comparator<?> comparator, java.lang.Object a, java.lang.Object b) {
        return comparator.compare(a, b);
    }

    ImmutableSortedSet(java.util.Comparator<? super E> comparator) {
        this.comparator = comparator;
    }

    @Override // java.util.SortedSet, com.google.common.collect.SortedIterable
    public java.util.Comparator<? super E> comparator() {
        return this.comparator;
    }

    public com.google.common.collect.ImmutableSortedSet<E> headSet(E toElement) {
        return headSet((com.google.common.collect.ImmutableSortedSet<E>) toElement, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public com.google.common.collect.ImmutableSortedSet<E> headSet(E toElement, boolean inclusive) {
        return headSetImpl(com.google.common.base.Preconditions.checkNotNull(toElement), inclusive);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public com.google.common.collect.ImmutableSortedSet<E> subSet(E fromElement, E toElement) {
        return subSet((boolean) fromElement, true, (boolean) toElement, false);
    }

    public com.google.common.collect.ImmutableSortedSet<E> subSet(E fromElement, boolean fromInclusive, E toElement, boolean toInclusive) {
        com.google.common.base.Preconditions.checkNotNull(fromElement);
        com.google.common.base.Preconditions.checkNotNull(toElement);
        com.google.common.base.Preconditions.checkArgument(this.comparator.compare(fromElement, toElement) <= 0);
        return subSetImpl(fromElement, fromInclusive, toElement, toInclusive);
    }

    public com.google.common.collect.ImmutableSortedSet<E> tailSet(E fromElement) {
        return tailSet((com.google.common.collect.ImmutableSortedSet<E>) fromElement, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public com.google.common.collect.ImmutableSortedSet<E> tailSet(E fromElement, boolean inclusive) {
        return tailSetImpl(com.google.common.base.Preconditions.checkNotNull(fromElement), inclusive);
    }

    public E lower(E e) {
        return (E) com.google.common.collect.Iterators.getNext(headSet((com.google.common.collect.ImmutableSortedSet<E>) e, false).descendingIterator(), null);
    }

    public E floor(E e) {
        return (E) com.google.common.collect.Iterators.getNext(headSet((com.google.common.collect.ImmutableSortedSet<E>) e, true).descendingIterator(), null);
    }

    public E ceiling(E e) {
        return (E) com.google.common.collect.Iterables.getFirst(tailSet((com.google.common.collect.ImmutableSortedSet<E>) e, true), null);
    }

    public E higher(E e) {
        return (E) com.google.common.collect.Iterables.getFirst(tailSet((com.google.common.collect.ImmutableSortedSet<E>) e, false), null);
    }

    public E first() {
        return iterator().next();
    }

    public E last() {
        return descendingIterator().next();
    }

    @Override // java.util.NavigableSet
    @java.lang.Deprecated
    public final E pollFirst() {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    @java.lang.Deprecated
    public final E pollLast() {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public com.google.common.collect.ImmutableSortedSet<E> descendingSet() {
        com.google.common.collect.ImmutableSortedSet<E> result = this.descendingSet;
        if (result == null) {
            com.google.common.collect.ImmutableSortedSet<E> result2 = createDescendingSet();
            this.descendingSet = result2;
            result2.descendingSet = this;
            return result2;
        }
        return result;
    }

    private static class SerializedForm<E> implements java.io.Serializable {
        private static final long serialVersionUID = 0;
        final java.util.Comparator<? super E> comparator;
        final java.lang.Object[] elements;

        public SerializedForm(java.util.Comparator<? super E> comparator, java.lang.Object[] elements) {
            this.comparator = comparator;
            this.elements = elements;
        }

        /* JADX WARN: Multi-variable type inference failed */
        java.lang.Object readResolve() {
            return new com.google.common.collect.ImmutableSortedSet.Builder(this.comparator).add(this.elements).build();
        }
    }

    private void readObject(java.io.ObjectInputStream unused) throws java.io.InvalidObjectException {
        throw new java.io.InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    java.lang.Object writeReplace() {
        return new com.google.common.collect.ImmutableSortedSet.SerializedForm(this.comparator, toArray());
    }
}
