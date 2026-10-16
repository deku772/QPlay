package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Lists {
    private Lists() {
    }

    public static <E> java.util.ArrayList<E> newArrayList() {
        return new java.util.ArrayList<>();
    }

    @java.lang.SafeVarargs
    public static <E> java.util.ArrayList<E> newArrayList(E... elements) {
        com.google.common.base.Preconditions.checkNotNull(elements);
        int capacity = computeArrayListCapacity(elements.length);
        java.util.ArrayList<E> list = new java.util.ArrayList<>(capacity);
        java.util.Collections.addAll(list, elements);
        return list;
    }

    public static <E> java.util.ArrayList<E> newArrayList(java.lang.Iterable<? extends E> elements) {
        com.google.common.base.Preconditions.checkNotNull(elements);
        if (elements instanceof java.util.Collection) {
            return new java.util.ArrayList<>((java.util.Collection) elements);
        }
        return newArrayList(elements.iterator());
    }

    public static <E> java.util.ArrayList<E> newArrayList(java.util.Iterator<? extends E> elements) {
        java.util.ArrayList<E> list = newArrayList();
        com.google.common.collect.Iterators.addAll(list, elements);
        return list;
    }

    static int computeArrayListCapacity(int arraySize) {
        com.google.common.collect.CollectPreconditions.checkNonnegative(arraySize, "arraySize");
        return com.google.common.primitives.Ints.saturatedCast(arraySize + 5 + (arraySize / 10));
    }

    public static <E> java.util.ArrayList<E> newArrayListWithCapacity(int initialArraySize) {
        com.google.common.collect.CollectPreconditions.checkNonnegative(initialArraySize, "initialArraySize");
        return new java.util.ArrayList<>(initialArraySize);
    }

    public static <E> java.util.ArrayList<E> newArrayListWithExpectedSize(int estimatedSize) {
        return new java.util.ArrayList<>(computeArrayListCapacity(estimatedSize));
    }

    public static <E> java.util.LinkedList<E> newLinkedList() {
        return new java.util.LinkedList<>();
    }

    public static <E> java.util.LinkedList<E> newLinkedList(java.lang.Iterable<? extends E> elements) {
        java.util.LinkedList<E> list = newLinkedList();
        com.google.common.collect.Iterables.addAll(list, elements);
        return list;
    }

    public static <E> java.util.concurrent.CopyOnWriteArrayList<E> newCopyOnWriteArrayList() {
        return new java.util.concurrent.CopyOnWriteArrayList<>();
    }

    public static <E> java.util.concurrent.CopyOnWriteArrayList<E> newCopyOnWriteArrayList(java.lang.Iterable<? extends E> elements) {
        java.util.Collection<? extends E> elementsCollection;
        if (elements instanceof java.util.Collection) {
            elementsCollection = (java.util.Collection) elements;
        } else {
            elementsCollection = newArrayList(elements);
        }
        return new java.util.concurrent.CopyOnWriteArrayList<>(elementsCollection);
    }

    public static <E> java.util.List<E> asList(@org.checkerframework.checker.nullness.compatqual.NullableDecl E first, E[] rest) {
        return new com.google.common.collect.Lists.OnePlusArrayList(first, rest);
    }

    public static <E> java.util.List<E> asList(@org.checkerframework.checker.nullness.compatqual.NullableDecl E first, @org.checkerframework.checker.nullness.compatqual.NullableDecl E second, E[] rest) {
        return new com.google.common.collect.Lists.TwoPlusArrayList(first, second, rest);
    }

    private static class OnePlusArrayList<E> extends java.util.AbstractList<E> implements java.io.Serializable, java.util.RandomAccess {
        private static final long serialVersionUID = 0;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        final E first;
        final E[] rest;

        OnePlusArrayList(@org.checkerframework.checker.nullness.compatqual.NullableDecl E e, E[] eArr) {
            this.first = e;
            this.rest = (E[]) ((java.lang.Object[]) com.google.common.base.Preconditions.checkNotNull(eArr));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return com.google.common.math.IntMath.saturatedAdd(this.rest.length, 1);
        }

        @Override // java.util.AbstractList, java.util.List
        public E get(int index) {
            com.google.common.base.Preconditions.checkElementIndex(index, size());
            return index == 0 ? this.first : this.rest[index - 1];
        }
    }

    private static class TwoPlusArrayList<E> extends java.util.AbstractList<E> implements java.io.Serializable, java.util.RandomAccess {
        private static final long serialVersionUID = 0;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        final E first;
        final E[] rest;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        final E second;

        TwoPlusArrayList(@org.checkerframework.checker.nullness.compatqual.NullableDecl E e, @org.checkerframework.checker.nullness.compatqual.NullableDecl E e2, E[] eArr) {
            this.first = e;
            this.second = e2;
            this.rest = (E[]) ((java.lang.Object[]) com.google.common.base.Preconditions.checkNotNull(eArr));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return com.google.common.math.IntMath.saturatedAdd(this.rest.length, 2);
        }

        @Override // java.util.AbstractList, java.util.List
        public E get(int index) {
            if (index == 0) {
                return this.first;
            }
            if (index == 1) {
                return this.second;
            }
            com.google.common.base.Preconditions.checkElementIndex(index, size());
            return this.rest[index - 2];
        }
    }

    public static <B> java.util.List<java.util.List<B>> cartesianProduct(java.util.List<? extends java.util.List<? extends B>> lists) {
        return com.google.common.collect.CartesianList.create(lists);
    }

    @java.lang.SafeVarargs
    public static <B> java.util.List<java.util.List<B>> cartesianProduct(java.util.List<? extends B>... lists) {
        return cartesianProduct(java.util.Arrays.asList(lists));
    }

    public static <F, T> java.util.List<T> transform(java.util.List<F> fromList, com.google.common.base.Function<? super F, ? extends T> function) {
        if (fromList instanceof java.util.RandomAccess) {
            return new com.google.common.collect.Lists.TransformingRandomAccessList(fromList, function);
        }
        return new com.google.common.collect.Lists.TransformingSequentialList(fromList, function);
    }

    private static class TransformingSequentialList<F, T> extends java.util.AbstractSequentialList<T> implements java.io.Serializable {
        private static final long serialVersionUID = 0;
        final java.util.List<F> fromList;
        final com.google.common.base.Function<? super F, ? extends T> function;

        TransformingSequentialList(java.util.List<F> fromList, com.google.common.base.Function<? super F, ? extends T> function) {
            this.fromList = (java.util.List) com.google.common.base.Preconditions.checkNotNull(fromList);
            this.function = (com.google.common.base.Function) com.google.common.base.Preconditions.checkNotNull(function);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.fromList.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.fromList.size();
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public java.util.ListIterator<T> listIterator(int index) {
            return new com.google.common.collect.TransformedListIterator<F, T>(this.fromList.listIterator(index)) { // from class: com.google.common.collect.Lists.TransformingSequentialList.1
                @Override // com.google.common.collect.TransformedIterator
                T transform(F from) {
                    return com.google.common.collect.Lists.TransformingSequentialList.this.function.apply(from);
                }
            };
        }
    }

    private static class TransformingRandomAccessList<F, T> extends java.util.AbstractList<T> implements java.util.RandomAccess, java.io.Serializable {
        private static final long serialVersionUID = 0;
        final java.util.List<F> fromList;
        final com.google.common.base.Function<? super F, ? extends T> function;

        TransformingRandomAccessList(java.util.List<F> fromList, com.google.common.base.Function<? super F, ? extends T> function) {
            this.fromList = (java.util.List) com.google.common.base.Preconditions.checkNotNull(fromList);
            this.function = (com.google.common.base.Function) com.google.common.base.Preconditions.checkNotNull(function);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.fromList.clear();
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int i) {
            return this.function.apply(this.fromList.get(i));
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public java.util.Iterator<T> iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public java.util.ListIterator<T> listIterator(int index) {
            return new com.google.common.collect.TransformedListIterator<F, T>(this.fromList.listIterator(index)) { // from class: com.google.common.collect.Lists.TransformingRandomAccessList.1
                @Override // com.google.common.collect.TransformedIterator
                T transform(F from) {
                    return com.google.common.collect.Lists.TransformingRandomAccessList.this.function.apply(from);
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.fromList.isEmpty();
        }

        @Override // java.util.AbstractList, java.util.List
        public T remove(int i) {
            return this.function.apply(this.fromList.remove(i));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.fromList.size();
        }
    }

    public static <T> java.util.List<java.util.List<T>> partition(java.util.List<T> list, int size) {
        com.google.common.base.Preconditions.checkNotNull(list);
        com.google.common.base.Preconditions.checkArgument(size > 0);
        if (list instanceof java.util.RandomAccess) {
            return new com.google.common.collect.Lists.RandomAccessPartition(list, size);
        }
        return new com.google.common.collect.Lists.Partition(list, size);
    }

    private static class Partition<T> extends java.util.AbstractList<java.util.List<T>> {
        final java.util.List<T> list;
        final int size;

        Partition(java.util.List<T> list, int size) {
            this.list = list;
            this.size = size;
        }

        @Override // java.util.AbstractList, java.util.List
        public java.util.List<T> get(int index) {
            com.google.common.base.Preconditions.checkElementIndex(index, size());
            int i = this.size;
            int start = index * i;
            int end = java.lang.Math.min(i + start, this.list.size());
            return this.list.subList(start, end);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return com.google.common.math.IntMath.divide(this.list.size(), this.size, java.math.RoundingMode.CEILING);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.list.isEmpty();
        }
    }

    private static class RandomAccessPartition<T> extends com.google.common.collect.Lists.Partition<T> implements java.util.RandomAccess {
        RandomAccessPartition(java.util.List<T> list, int size) {
            super(list, size);
        }
    }

    public static com.google.common.collect.ImmutableList<java.lang.Character> charactersOf(java.lang.String string) {
        return new com.google.common.collect.Lists.StringAsImmutableList((java.lang.String) com.google.common.base.Preconditions.checkNotNull(string));
    }

    public static java.util.List<java.lang.Character> charactersOf(java.lang.CharSequence sequence) {
        return new com.google.common.collect.Lists.CharSequenceAsList((java.lang.CharSequence) com.google.common.base.Preconditions.checkNotNull(sequence));
    }

    private static final class StringAsImmutableList extends com.google.common.collect.ImmutableList<java.lang.Character> {
        private final java.lang.String string;

        StringAsImmutableList(java.lang.String string) {
            this.string = string;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int indexOf(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
            if (object instanceof java.lang.Character) {
                return this.string.indexOf(((java.lang.Character) object).charValue());
            }
            return -1;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int lastIndexOf(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
            if (object instanceof java.lang.Character) {
                return this.string.lastIndexOf(((java.lang.Character) object).charValue());
            }
            return -1;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public com.google.common.collect.ImmutableList<java.lang.Character> subList(int fromIndex, int toIndex) {
            com.google.common.base.Preconditions.checkPositionIndexes(fromIndex, toIndex, size());
            return com.google.common.collect.Lists.charactersOf(this.string.substring(fromIndex, toIndex));
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return false;
        }

        @Override // java.util.List
        public java.lang.Character get(int index) {
            com.google.common.base.Preconditions.checkElementIndex(index, size());
            return java.lang.Character.valueOf(this.string.charAt(index));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.string.length();
        }
    }

    private static final class CharSequenceAsList extends java.util.AbstractList<java.lang.Character> {
        private final java.lang.CharSequence sequence;

        CharSequenceAsList(java.lang.CharSequence sequence) {
            this.sequence = sequence;
        }

        @Override // java.util.AbstractList, java.util.List
        public java.lang.Character get(int index) {
            com.google.common.base.Preconditions.checkElementIndex(index, size());
            return java.lang.Character.valueOf(this.sequence.charAt(index));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.sequence.length();
        }
    }

    public static <T> java.util.List<T> reverse(java.util.List<T> list) {
        if (list instanceof com.google.common.collect.ImmutableList) {
            return ((com.google.common.collect.ImmutableList) list).reverse();
        }
        if (list instanceof com.google.common.collect.Lists.ReverseList) {
            return ((com.google.common.collect.Lists.ReverseList) list).getForwardList();
        }
        if (list instanceof java.util.RandomAccess) {
            return new com.google.common.collect.Lists.RandomAccessReverseList(list);
        }
        return new com.google.common.collect.Lists.ReverseList(list);
    }

    private static class ReverseList<T> extends java.util.AbstractList<T> {
        private final java.util.List<T> forwardList;

        ReverseList(java.util.List<T> forwardList) {
            this.forwardList = (java.util.List) com.google.common.base.Preconditions.checkNotNull(forwardList);
        }

        java.util.List<T> getForwardList() {
            return this.forwardList;
        }

        private int reverseIndex(int index) {
            int size = size();
            com.google.common.base.Preconditions.checkElementIndex(index, size);
            return (size - 1) - index;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int reversePosition(int index) {
            int size = size();
            com.google.common.base.Preconditions.checkPositionIndex(index, size);
            return size - index;
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int index, @org.checkerframework.checker.nullness.compatqual.NullableDecl T element) {
            this.forwardList.add(reversePosition(index), element);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.forwardList.clear();
        }

        @Override // java.util.AbstractList, java.util.List
        public T remove(int index) {
            return this.forwardList.remove(reverseIndex(index));
        }

        @Override // java.util.AbstractList
        protected void removeRange(int fromIndex, int toIndex) {
            subList(fromIndex, toIndex).clear();
        }

        @Override // java.util.AbstractList, java.util.List
        public T set(int index, @org.checkerframework.checker.nullness.compatqual.NullableDecl T element) {
            return this.forwardList.set(reverseIndex(index), element);
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int index) {
            return this.forwardList.get(reverseIndex(index));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.forwardList.size();
        }

        @Override // java.util.AbstractList, java.util.List
        public java.util.List<T> subList(int fromIndex, int toIndex) {
            com.google.common.base.Preconditions.checkPositionIndexes(fromIndex, toIndex, size());
            return com.google.common.collect.Lists.reverse(this.forwardList.subList(reversePosition(toIndex), reversePosition(fromIndex)));
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public java.util.Iterator<T> iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public java.util.ListIterator<T> listIterator(int index) {
            int start = reversePosition(index);
            final java.util.ListIterator<T> forwardIterator = this.forwardList.listIterator(start);
            return new java.util.ListIterator<T>() { // from class: com.google.common.collect.Lists.ReverseList.1
                boolean canRemoveOrSet;

                @Override // java.util.ListIterator
                public void add(T e) {
                    forwardIterator.add(e);
                    forwardIterator.previous();
                    this.canRemoveOrSet = false;
                }

                @Override // java.util.ListIterator, java.util.Iterator
                public boolean hasNext() {
                    return forwardIterator.hasPrevious();
                }

                @Override // java.util.ListIterator
                public boolean hasPrevious() {
                    return forwardIterator.hasNext();
                }

                @Override // java.util.ListIterator, java.util.Iterator
                public T next() {
                    if (!hasNext()) {
                        throw new java.util.NoSuchElementException();
                    }
                    this.canRemoveOrSet = true;
                    return (T) forwardIterator.previous();
                }

                @Override // java.util.ListIterator
                public int nextIndex() {
                    return com.google.common.collect.Lists.ReverseList.this.reversePosition(forwardIterator.nextIndex());
                }

                @Override // java.util.ListIterator
                public T previous() {
                    if (!hasPrevious()) {
                        throw new java.util.NoSuchElementException();
                    }
                    this.canRemoveOrSet = true;
                    return (T) forwardIterator.next();
                }

                @Override // java.util.ListIterator
                public int previousIndex() {
                    return nextIndex() - 1;
                }

                @Override // java.util.ListIterator, java.util.Iterator
                public void remove() {
                    com.google.common.collect.CollectPreconditions.checkRemove(this.canRemoveOrSet);
                    forwardIterator.remove();
                    this.canRemoveOrSet = false;
                }

                @Override // java.util.ListIterator
                public void set(T e) {
                    com.google.common.base.Preconditions.checkState(this.canRemoveOrSet);
                    forwardIterator.set(e);
                }
            };
        }
    }

    private static class RandomAccessReverseList<T> extends com.google.common.collect.Lists.ReverseList<T> implements java.util.RandomAccess {
        RandomAccessReverseList(java.util.List<T> forwardList) {
            super(forwardList);
        }
    }

    static int hashCodeImpl(java.util.List<?> list) {
        int hashCode = 1;
        java.util.Iterator<?> it = list.iterator();
        while (it.hasNext()) {
            java.lang.Object o = it.next();
            hashCode = ~(~((hashCode * 31) + (o == null ? 0 : o.hashCode())));
        }
        return hashCode;
    }

    static boolean equalsImpl(java.util.List<?> thisList, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object other) {
        if (other == com.google.common.base.Preconditions.checkNotNull(thisList)) {
            return true;
        }
        if (!(other instanceof java.util.List)) {
            return false;
        }
        java.util.List<?> otherList = (java.util.List) other;
        int size = thisList.size();
        if (size != otherList.size()) {
            return false;
        }
        if ((thisList instanceof java.util.RandomAccess) && (otherList instanceof java.util.RandomAccess)) {
            for (int i = 0; i < size; i++) {
                if (!com.google.common.base.Objects.equal(thisList.get(i), otherList.get(i))) {
                    return false;
                }
            }
            return true;
        }
        return com.google.common.collect.Iterators.elementsEqual(thisList.iterator(), otherList.iterator());
    }

    static <E> boolean addAllImpl(java.util.List<E> list, int index, java.lang.Iterable<? extends E> elements) {
        boolean changed = false;
        java.util.ListIterator<E> listIterator = list.listIterator(index);
        for (E e : elements) {
            listIterator.add(e);
            changed = true;
        }
        return changed;
    }

    static int indexOfImpl(java.util.List<?> list, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object element) {
        if (list instanceof java.util.RandomAccess) {
            return indexOfRandomAccess(list, element);
        }
        java.util.ListIterator<?> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (com.google.common.base.Objects.equal(element, listIterator.next())) {
                return listIterator.previousIndex();
            }
        }
        return -1;
    }

    private static int indexOfRandomAccess(java.util.List<?> list, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object element) {
        int size = list.size();
        if (element == null) {
            for (int i = 0; i < size; i++) {
                if (list.get(i) == null) {
                    return i;
                }
            }
            return -1;
        }
        for (int i2 = 0; i2 < size; i2++) {
            if (element.equals(list.get(i2))) {
                return i2;
            }
        }
        return -1;
    }

    static int lastIndexOfImpl(java.util.List<?> list, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object element) {
        if (list instanceof java.util.RandomAccess) {
            return lastIndexOfRandomAccess(list, element);
        }
        java.util.ListIterator<?> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (com.google.common.base.Objects.equal(element, listIterator.previous())) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    private static int lastIndexOfRandomAccess(java.util.List<?> list, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object element) {
        if (element == null) {
            for (int i = list.size() - 1; i >= 0; i--) {
                if (list.get(i) == null) {
                    return i;
                }
            }
            return -1;
        }
        for (int i2 = list.size() - 1; i2 >= 0; i2--) {
            if (element.equals(list.get(i2))) {
                return i2;
            }
        }
        return -1;
    }

    static <E> java.util.ListIterator<E> listIteratorImpl(java.util.List<E> list, int index) {
        return new com.google.common.collect.Lists.AbstractListWrapper(list).listIterator(index);
    }

    static <E> java.util.List<E> subListImpl(java.util.List<E> list, int fromIndex, int toIndex) {
        java.util.List<E> wrapper;
        if (list instanceof java.util.RandomAccess) {
            wrapper = new com.google.common.collect.Lists.RandomAccessListWrapper<E>(list) { // from class: com.google.common.collect.Lists.1
                private static final long serialVersionUID = 0;

                @Override // java.util.AbstractList, java.util.List
                public java.util.ListIterator<E> listIterator(int index) {
                    return this.backingList.listIterator(index);
                }
            };
        } else {
            wrapper = new com.google.common.collect.Lists.AbstractListWrapper<E>(list) { // from class: com.google.common.collect.Lists.2
                private static final long serialVersionUID = 0;

                @Override // java.util.AbstractList, java.util.List
                public java.util.ListIterator<E> listIterator(int index) {
                    return this.backingList.listIterator(index);
                }
            };
        }
        return wrapper.subList(fromIndex, toIndex);
    }

    private static class AbstractListWrapper<E> extends java.util.AbstractList<E> {
        final java.util.List<E> backingList;

        AbstractListWrapper(java.util.List<E> backingList) {
            this.backingList = (java.util.List) com.google.common.base.Preconditions.checkNotNull(backingList);
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int index, E element) {
            this.backingList.add(index, element);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int index, java.util.Collection<? extends E> c) {
            return this.backingList.addAll(index, c);
        }

        @Override // java.util.AbstractList, java.util.List
        public E get(int index) {
            return this.backingList.get(index);
        }

        @Override // java.util.AbstractList, java.util.List
        public E remove(int index) {
            return this.backingList.remove(index);
        }

        @Override // java.util.AbstractList, java.util.List
        public E set(int index, E element) {
            return this.backingList.set(index, element);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(java.lang.Object o) {
            return this.backingList.contains(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.backingList.size();
        }
    }

    private static class RandomAccessListWrapper<E> extends com.google.common.collect.Lists.AbstractListWrapper<E> implements java.util.RandomAccess {
        RandomAccessListWrapper(java.util.List<E> backingList) {
            super(backingList);
        }
    }

    static <T> java.util.List<T> cast(java.lang.Iterable<T> iterable) {
        return (java.util.List) iterable;
    }
}
