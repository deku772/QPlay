package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Collections2 {
    private Collections2() {
    }

    public static <E> java.util.Collection<E> filter(java.util.Collection<E> unfiltered, com.google.common.base.Predicate<? super E> predicate) {
        if (unfiltered instanceof com.google.common.collect.Collections2.FilteredCollection) {
            return ((com.google.common.collect.Collections2.FilteredCollection) unfiltered).createCombined(predicate);
        }
        return new com.google.common.collect.Collections2.FilteredCollection((java.util.Collection) com.google.common.base.Preconditions.checkNotNull(unfiltered), (com.google.common.base.Predicate) com.google.common.base.Preconditions.checkNotNull(predicate));
    }

    static boolean safeContains(java.util.Collection<?> collection, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
        com.google.common.base.Preconditions.checkNotNull(collection);
        try {
            return collection.contains(object);
        } catch (java.lang.ClassCastException | java.lang.NullPointerException e) {
            return false;
        }
    }

    static boolean safeRemove(java.util.Collection<?> collection, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
        com.google.common.base.Preconditions.checkNotNull(collection);
        try {
            return collection.remove(object);
        } catch (java.lang.ClassCastException | java.lang.NullPointerException e) {
            return false;
        }
    }

    static class FilteredCollection<E> extends java.util.AbstractCollection<E> {
        final com.google.common.base.Predicate<? super E> predicate;
        final java.util.Collection<E> unfiltered;

        FilteredCollection(java.util.Collection<E> unfiltered, com.google.common.base.Predicate<? super E> predicate) {
            this.unfiltered = unfiltered;
            this.predicate = predicate;
        }

        com.google.common.collect.Collections2.FilteredCollection<E> createCombined(com.google.common.base.Predicate<? super E> newPredicate) {
            return new com.google.common.collect.Collections2.FilteredCollection<>(this.unfiltered, com.google.common.base.Predicates.and(this.predicate, newPredicate));
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(E element) {
            com.google.common.base.Preconditions.checkArgument(this.predicate.apply(element));
            return this.unfiltered.add(element);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(java.util.Collection<? extends E> collection) {
            for (E element : collection) {
                com.google.common.base.Preconditions.checkArgument(this.predicate.apply(element));
            }
            return this.unfiltered.addAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            com.google.common.collect.Iterables.removeIf(this.unfiltered, this.predicate);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object element) {
            if (com.google.common.collect.Collections2.safeContains(this.unfiltered, element)) {
                return this.predicate.apply(element);
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(java.util.Collection<?> collection) {
            return com.google.common.collect.Collections2.containsAllImpl(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return !com.google.common.collect.Iterables.any(this.unfiltered, this.predicate);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public java.util.Iterator<E> iterator() {
            return com.google.common.collect.Iterators.filter(this.unfiltered.iterator(), this.predicate);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(java.lang.Object element) {
            return contains(element) && this.unfiltered.remove(element);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(java.util.Collection<?> collection) {
            boolean changed = false;
            java.util.Iterator<E> itr = this.unfiltered.iterator();
            while (itr.hasNext()) {
                E e = itr.next();
                if (this.predicate.apply(e) && collection.contains(e)) {
                    itr.remove();
                    changed = true;
                }
            }
            return changed;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(java.util.Collection<?> collection) {
            boolean changed = false;
            java.util.Iterator<E> itr = this.unfiltered.iterator();
            while (itr.hasNext()) {
                E e = itr.next();
                if (this.predicate.apply(e) && !collection.contains(e)) {
                    itr.remove();
                    changed = true;
                }
            }
            return changed;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            int size = 0;
            for (E e : this.unfiltered) {
                if (this.predicate.apply(e)) {
                    size++;
                }
            }
            return size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public java.lang.Object[] toArray() {
            return com.google.common.collect.Lists.newArrayList(iterator()).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) com.google.common.collect.Lists.newArrayList(iterator()).toArray(tArr);
        }
    }

    public static <F, T> java.util.Collection<T> transform(java.util.Collection<F> fromCollection, com.google.common.base.Function<? super F, T> function) {
        return new com.google.common.collect.Collections2.TransformedCollection(fromCollection, function);
    }

    static class TransformedCollection<F, T> extends java.util.AbstractCollection<T> {
        final java.util.Collection<F> fromCollection;
        final com.google.common.base.Function<? super F, ? extends T> function;

        TransformedCollection(java.util.Collection<F> fromCollection, com.google.common.base.Function<? super F, ? extends T> function) {
            this.fromCollection = (java.util.Collection) com.google.common.base.Preconditions.checkNotNull(fromCollection);
            this.function = (com.google.common.base.Function) com.google.common.base.Preconditions.checkNotNull(function);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.fromCollection.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.fromCollection.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public java.util.Iterator<T> iterator() {
            return com.google.common.collect.Iterators.transform(this.fromCollection.iterator(), this.function);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.fromCollection.size();
        }
    }

    static boolean containsAllImpl(java.util.Collection<?> self, java.util.Collection<?> c) {
        for (java.lang.Object o : c) {
            if (!self.contains(o)) {
                return false;
            }
        }
        return true;
    }

    static java.lang.String toStringImpl(java.util.Collection<?> collection) {
        java.lang.StringBuilder sb = newStringBuilderForCollection(collection.size()).append('[');
        boolean first = true;
        for (java.lang.Object o : collection) {
            if (!first) {
                sb.append(", ");
            }
            first = false;
            if (o == collection) {
                sb.append("(this Collection)");
            } else {
                sb.append(o);
            }
        }
        return sb.append(']').toString();
    }

    static java.lang.StringBuilder newStringBuilderForCollection(int size) {
        com.google.common.collect.CollectPreconditions.checkNonnegative(size, "size");
        return new java.lang.StringBuilder((int) java.lang.Math.min(size * 8, 1073741824L));
    }

    public static <E extends java.lang.Comparable<? super E>> java.util.Collection<java.util.List<E>> orderedPermutations(java.lang.Iterable<E> elements) {
        return orderedPermutations(elements, com.google.common.collect.Ordering.natural());
    }

    public static <E> java.util.Collection<java.util.List<E>> orderedPermutations(java.lang.Iterable<E> elements, java.util.Comparator<? super E> comparator) {
        return new com.google.common.collect.Collections2.OrderedPermutationCollection(elements, comparator);
    }

    private static final class OrderedPermutationCollection<E> extends java.util.AbstractCollection<java.util.List<E>> {
        final java.util.Comparator<? super E> comparator;
        final com.google.common.collect.ImmutableList<E> inputList;
        final int size;

        OrderedPermutationCollection(java.lang.Iterable<E> input, java.util.Comparator<? super E> comparator) {
            com.google.common.collect.ImmutableList<E> immutableListSortedCopyOf = com.google.common.collect.ImmutableList.sortedCopyOf(comparator, input);
            this.inputList = immutableListSortedCopyOf;
            this.comparator = comparator;
            this.size = calculateSize(immutableListSortedCopyOf, comparator);
        }

        private static <E> int calculateSize(java.util.List<E> sortedInputList, java.util.Comparator<? super E> comparator) {
            int permutations = 1;
            int n = 1;
            int r = 1;
            while (n < sortedInputList.size()) {
                int comparison = comparator.compare(sortedInputList.get(n - 1), sortedInputList.get(n));
                if (comparison < 0) {
                    permutations = com.google.common.math.IntMath.saturatedMultiply(permutations, com.google.common.math.IntMath.binomial(n, r));
                    r = 0;
                    if (permutations == Integer.MAX_VALUE) {
                        return Integer.MAX_VALUE;
                    }
                }
                n++;
                r++;
            }
            return com.google.common.math.IntMath.saturatedMultiply(permutations, com.google.common.math.IntMath.binomial(n, r));
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public java.util.Iterator<java.util.List<E>> iterator() {
            return new com.google.common.collect.Collections2.OrderedPermutationIterator(this.inputList, this.comparator);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
            if (obj instanceof java.util.List) {
                java.util.List<?> list = (java.util.List) obj;
                return com.google.common.collect.Collections2.isPermutation(this.inputList, list);
            }
            return false;
        }

        @Override // java.util.AbstractCollection
        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.inputList);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 30).append("orderedPermutationCollection(").append(strValueOf).append(")").toString();
        }
    }

    private static final class OrderedPermutationIterator<E> extends com.google.common.collect.AbstractIterator<java.util.List<E>> {
        final java.util.Comparator<? super E> comparator;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        java.util.List<E> nextPermutation;

        OrderedPermutationIterator(java.util.List<E> list, java.util.Comparator<? super E> comparator) {
            this.nextPermutation = com.google.common.collect.Lists.newArrayList(list);
            this.comparator = comparator;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.AbstractIterator
        public java.util.List<E> computeNext() {
            java.util.List<E> list = this.nextPermutation;
            if (list == null) {
                return endOfData();
            }
            com.google.common.collect.ImmutableList<E> next = com.google.common.collect.ImmutableList.copyOf((java.util.Collection) list);
            calculateNextPermutation();
            return next;
        }

        void calculateNextPermutation() {
            int j = findNextJ();
            if (j == -1) {
                this.nextPermutation = null;
                return;
            }
            int l = findNextL(j);
            java.util.Collections.swap(this.nextPermutation, j, l);
            int n = this.nextPermutation.size();
            java.util.Collections.reverse(this.nextPermutation.subList(j + 1, n));
        }

        int findNextJ() {
            for (int size = this.nextPermutation.size() - 2; size >= 0; size--) {
                if (this.comparator.compare(this.nextPermutation.get(size), this.nextPermutation.get(size + 1)) < 0) {
                    return size;
                }
            }
            return -1;
        }

        int findNextL(int i) {
            E e = this.nextPermutation.get(i);
            for (int size = this.nextPermutation.size() - 1; size > i; size--) {
                if (this.comparator.compare(e, this.nextPermutation.get(size)) < 0) {
                    return size;
                }
            }
            throw new java.lang.AssertionError("this statement should be unreachable");
        }
    }

    public static <E> java.util.Collection<java.util.List<E>> permutations(java.util.Collection<E> elements) {
        return new com.google.common.collect.Collections2.PermutationCollection(com.google.common.collect.ImmutableList.copyOf((java.util.Collection) elements));
    }

    private static final class PermutationCollection<E> extends java.util.AbstractCollection<java.util.List<E>> {
        final com.google.common.collect.ImmutableList<E> inputList;

        PermutationCollection(com.google.common.collect.ImmutableList<E> input) {
            this.inputList = input;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return com.google.common.math.IntMath.factorial(this.inputList.size());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public java.util.Iterator<java.util.List<E>> iterator() {
            return new com.google.common.collect.Collections2.PermutationIterator(this.inputList);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
            if (obj instanceof java.util.List) {
                java.util.List<?> list = (java.util.List) obj;
                return com.google.common.collect.Collections2.isPermutation(this.inputList, list);
            }
            return false;
        }

        @Override // java.util.AbstractCollection
        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.inputList);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 14).append("permutations(").append(strValueOf).append(")").toString();
        }
    }

    private static class PermutationIterator<E> extends com.google.common.collect.AbstractIterator<java.util.List<E>> {
        final int[] c;
        int j;
        final java.util.List<E> list;
        final int[] o;

        PermutationIterator(java.util.List<E> list) {
            this.list = new java.util.ArrayList(list);
            int n = list.size();
            int[] iArr = new int[n];
            this.c = iArr;
            int[] iArr2 = new int[n];
            this.o = iArr2;
            java.util.Arrays.fill(iArr, 0);
            java.util.Arrays.fill(iArr2, 1);
            this.j = Integer.MAX_VALUE;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.AbstractIterator
        public java.util.List<E> computeNext() {
            if (this.j <= 0) {
                return endOfData();
            }
            com.google.common.collect.ImmutableList<E> next = com.google.common.collect.ImmutableList.copyOf((java.util.Collection) this.list);
            calculateNextPermutation();
            return next;
        }

        void calculateNextPermutation() {
            int size = this.list.size() - 1;
            this.j = size;
            int s = 0;
            if (size == -1) {
                return;
            }
            while (true) {
                int[] iArr = this.c;
                int i = this.j;
                int q = iArr[i] + this.o[i];
                if (q < 0) {
                    switchDirection();
                } else if (q == i + 1) {
                    if (i != 0) {
                        s++;
                        switchDirection();
                    } else {
                        return;
                    }
                } else {
                    java.util.Collections.swap(this.list, (i - iArr[i]) + s, (i - q) + s);
                    this.c[this.j] = q;
                    return;
                }
            }
        }

        void switchDirection() {
            int[] iArr = this.o;
            int i = this.j;
            iArr[i] = -iArr[i];
            this.j = i - 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isPermutation(java.util.List<?> first, java.util.List<?> second) {
        if (first.size() != second.size()) {
            return false;
        }
        com.google.common.collect.ObjectCountHashMap<?> firstCounts = counts(first);
        com.google.common.collect.ObjectCountHashMap<?> secondCounts = counts(second);
        if (first.size() != second.size()) {
            return false;
        }
        for (int i = 0; i < first.size(); i++) {
            if (firstCounts.getValue(i) != secondCounts.get(firstCounts.getKey(i))) {
                return false;
            }
        }
        return true;
    }

    private static <E> com.google.common.collect.ObjectCountHashMap<E> counts(java.util.Collection<E> collection) {
        com.google.common.collect.ObjectCountHashMap<E> map = new com.google.common.collect.ObjectCountHashMap<>();
        for (E e : collection) {
            map.put(e, map.get(e) + 1);
        }
        return map;
    }
}
