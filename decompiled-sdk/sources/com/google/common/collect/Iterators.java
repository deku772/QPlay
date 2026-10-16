package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Iterators {
    private Iterators() {
    }

    static <T> com.google.common.collect.UnmodifiableIterator<T> emptyIterator() {
        return emptyListIterator();
    }

    static <T> com.google.common.collect.UnmodifiableListIterator<T> emptyListIterator() {
        return (com.google.common.collect.UnmodifiableListIterator<T>) com.google.common.collect.Iterators.ArrayItr.EMPTY;
    }

    private enum EmptyModifiableIterator implements java.util.Iterator<java.lang.Object> {
        INSTANCE;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public java.lang.Object next() {
            throw new java.util.NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            com.google.common.collect.CollectPreconditions.checkRemove(false);
        }
    }

    static <T> java.util.Iterator<T> emptyModifiableIterator() {
        return com.google.common.collect.Iterators.EmptyModifiableIterator.INSTANCE;
    }

    public static <T> com.google.common.collect.UnmodifiableIterator<T> unmodifiableIterator(final java.util.Iterator<? extends T> iterator) {
        com.google.common.base.Preconditions.checkNotNull(iterator);
        if (iterator instanceof com.google.common.collect.UnmodifiableIterator) {
            com.google.common.collect.UnmodifiableIterator<T> result = (com.google.common.collect.UnmodifiableIterator) iterator;
            return result;
        }
        return new com.google.common.collect.UnmodifiableIterator<T>() { // from class: com.google.common.collect.Iterators.1
            @Override // java.util.Iterator
            public boolean hasNext() {
                return iterator.hasNext();
            }

            @Override // java.util.Iterator
            public T next() {
                return (T) iterator.next();
            }
        };
    }

    @java.lang.Deprecated
    public static <T> com.google.common.collect.UnmodifiableIterator<T> unmodifiableIterator(com.google.common.collect.UnmodifiableIterator<T> iterator) {
        return (com.google.common.collect.UnmodifiableIterator) com.google.common.base.Preconditions.checkNotNull(iterator);
    }

    public static int size(java.util.Iterator<?> iterator) {
        long count = 0;
        while (iterator.hasNext()) {
            iterator.next();
            count++;
        }
        return com.google.common.primitives.Ints.saturatedCast(count);
    }

    public static boolean contains(java.util.Iterator<?> iterator, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object element) {
        if (element == null) {
            while (iterator.hasNext()) {
                if (iterator.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (iterator.hasNext()) {
            if (element.equals(iterator.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean removeAll(java.util.Iterator<?> removeFrom, java.util.Collection<?> elementsToRemove) {
        com.google.common.base.Preconditions.checkNotNull(elementsToRemove);
        boolean result = false;
        while (removeFrom.hasNext()) {
            if (elementsToRemove.contains(removeFrom.next())) {
                removeFrom.remove();
                result = true;
            }
        }
        return result;
    }

    public static <T> boolean removeIf(java.util.Iterator<T> removeFrom, com.google.common.base.Predicate<? super T> predicate) {
        com.google.common.base.Preconditions.checkNotNull(predicate);
        boolean modified = false;
        while (removeFrom.hasNext()) {
            if (predicate.apply(removeFrom.next())) {
                removeFrom.remove();
                modified = true;
            }
        }
        return modified;
    }

    public static boolean retainAll(java.util.Iterator<?> removeFrom, java.util.Collection<?> elementsToRetain) {
        com.google.common.base.Preconditions.checkNotNull(elementsToRetain);
        boolean result = false;
        while (removeFrom.hasNext()) {
            if (!elementsToRetain.contains(removeFrom.next())) {
                removeFrom.remove();
                result = true;
            }
        }
        return result;
    }

    public static boolean elementsEqual(java.util.Iterator<?> iterator1, java.util.Iterator<?> iterator2) {
        while (iterator1.hasNext()) {
            if (!iterator2.hasNext()) {
                return false;
            }
            java.lang.Object o1 = iterator1.next();
            java.lang.Object o2 = iterator2.next();
            if (!com.google.common.base.Objects.equal(o1, o2)) {
                return false;
            }
        }
        return !iterator2.hasNext();
    }

    public static java.lang.String toString(java.util.Iterator<?> iterator) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder().append('[');
        boolean first = true;
        while (iterator.hasNext()) {
            if (!first) {
                sb.append(", ");
            }
            first = false;
            sb.append(iterator.next());
        }
        return sb.append(']').toString();
    }

    public static <T> T getOnlyElement(java.util.Iterator<T> iterator) {
        T first = iterator.next();
        if (!iterator.hasNext()) {
            return first;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder().append("expected one element but was: <").append(first);
        for (int i = 0; i < 4 && iterator.hasNext(); i++) {
            sb.append(", ").append(iterator.next());
        }
        if (iterator.hasNext()) {
            sb.append(", ...");
        }
        sb.append('>');
        throw new java.lang.IllegalArgumentException(sb.toString());
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public static <T> T getOnlyElement(java.util.Iterator<? extends T> it, @org.checkerframework.checker.nullness.compatqual.NullableDecl T t) {
        return it.hasNext() ? (T) getOnlyElement(it) : t;
    }

    public static <T> T[] toArray(java.util.Iterator<? extends T> it, java.lang.Class<T> cls) {
        return (T[]) com.google.common.collect.Iterables.toArray(com.google.common.collect.Lists.newArrayList(it), cls);
    }

    public static <T> boolean addAll(java.util.Collection<T> addTo, java.util.Iterator<? extends T> iterator) {
        com.google.common.base.Preconditions.checkNotNull(addTo);
        com.google.common.base.Preconditions.checkNotNull(iterator);
        boolean wasModified = false;
        while (iterator.hasNext()) {
            wasModified |= addTo.add(iterator.next());
        }
        return wasModified;
    }

    public static int frequency(java.util.Iterator<?> iterator, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object element) {
        int count = 0;
        while (contains(iterator, element)) {
            count++;
        }
        return count;
    }

    public static <T> java.util.Iterator<T> cycle(final java.lang.Iterable<T> iterable) {
        com.google.common.base.Preconditions.checkNotNull(iterable);
        return new java.util.Iterator<T>() { // from class: com.google.common.collect.Iterators.2
            java.util.Iterator<T> iterator = com.google.common.collect.Iterators.emptyModifiableIterator();

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.iterator.hasNext() || iterable.iterator().hasNext();
            }

            @Override // java.util.Iterator
            public T next() {
                if (!this.iterator.hasNext()) {
                    java.util.Iterator<T> it = iterable.iterator();
                    this.iterator = it;
                    if (!it.hasNext()) {
                        throw new java.util.NoSuchElementException();
                    }
                }
                return this.iterator.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.iterator.remove();
            }
        };
    }

    @java.lang.SafeVarargs
    public static <T> java.util.Iterator<T> cycle(T... elements) {
        return cycle(com.google.common.collect.Lists.newArrayList(elements));
    }

    private static <T> java.util.Iterator<T> consumingForArray(final T... elements) {
        return new com.google.common.collect.UnmodifiableIterator<T>() { // from class: com.google.common.collect.Iterators.3
            int index = 0;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.index < elements.length;
            }

            @Override // java.util.Iterator
            public T next() {
                if (!hasNext()) {
                    throw new java.util.NoSuchElementException();
                }
                java.lang.Object[] objArr = elements;
                int i = this.index;
                T t = (T) objArr[i];
                objArr[i] = null;
                this.index = i + 1;
                return t;
            }
        };
    }

    public static <T> java.util.Iterator<T> concat(java.util.Iterator<? extends T> a, java.util.Iterator<? extends T> b) {
        com.google.common.base.Preconditions.checkNotNull(a);
        com.google.common.base.Preconditions.checkNotNull(b);
        return concat(consumingForArray(a, b));
    }

    public static <T> java.util.Iterator<T> concat(java.util.Iterator<? extends T> a, java.util.Iterator<? extends T> b, java.util.Iterator<? extends T> c) {
        com.google.common.base.Preconditions.checkNotNull(a);
        com.google.common.base.Preconditions.checkNotNull(b);
        com.google.common.base.Preconditions.checkNotNull(c);
        return concat(consumingForArray(a, b, c));
    }

    public static <T> java.util.Iterator<T> concat(java.util.Iterator<? extends T> a, java.util.Iterator<? extends T> b, java.util.Iterator<? extends T> c, java.util.Iterator<? extends T> d) {
        com.google.common.base.Preconditions.checkNotNull(a);
        com.google.common.base.Preconditions.checkNotNull(b);
        com.google.common.base.Preconditions.checkNotNull(c);
        com.google.common.base.Preconditions.checkNotNull(d);
        return concat(consumingForArray(a, b, c, d));
    }

    public static <T> java.util.Iterator<T> concat(java.util.Iterator<? extends T>... inputs) {
        return concatNoDefensiveCopy((java.util.Iterator[]) java.util.Arrays.copyOf(inputs, inputs.length));
    }

    public static <T> java.util.Iterator<T> concat(java.util.Iterator<? extends java.util.Iterator<? extends T>> inputs) {
        return new com.google.common.collect.Iterators.ConcatenatedIterator(inputs);
    }

    static <T> java.util.Iterator<T> concatNoDefensiveCopy(java.util.Iterator<? extends T>... inputs) {
        for (java.util.Iterator<? extends T> input : (java.util.Iterator[]) com.google.common.base.Preconditions.checkNotNull(inputs)) {
            com.google.common.base.Preconditions.checkNotNull(input);
        }
        return concat(consumingForArray(inputs));
    }

    public static <T> com.google.common.collect.UnmodifiableIterator<java.util.List<T>> partition(java.util.Iterator<T> iterator, int size) {
        return partitionImpl(iterator, size, false);
    }

    public static <T> com.google.common.collect.UnmodifiableIterator<java.util.List<T>> paddedPartition(java.util.Iterator<T> iterator, int size) {
        return partitionImpl(iterator, size, true);
    }

    private static <T> com.google.common.collect.UnmodifiableIterator<java.util.List<T>> partitionImpl(final java.util.Iterator<T> iterator, final int size, final boolean pad) {
        com.google.common.base.Preconditions.checkNotNull(iterator);
        com.google.common.base.Preconditions.checkArgument(size > 0);
        return new com.google.common.collect.UnmodifiableIterator<java.util.List<T>>() { // from class: com.google.common.collect.Iterators.4
            @Override // java.util.Iterator
            public boolean hasNext() {
                return iterator.hasNext();
            }

            @Override // java.util.Iterator
            public java.util.List<T> next() {
                if (!hasNext()) {
                    throw new java.util.NoSuchElementException();
                }
                java.lang.Object[] array = new java.lang.Object[size];
                int count = 0;
                while (count < size && iterator.hasNext()) {
                    array[count] = iterator.next();
                    count++;
                }
                for (int i = count; i < size; i++) {
                    array[i] = null;
                }
                java.util.List<T> list = java.util.Collections.unmodifiableList(java.util.Arrays.asList(array));
                return (pad || count == size) ? list : list.subList(0, count);
            }
        };
    }

    public static <T> com.google.common.collect.UnmodifiableIterator<T> filter(final java.util.Iterator<T> unfiltered, final com.google.common.base.Predicate<? super T> retainIfTrue) {
        com.google.common.base.Preconditions.checkNotNull(unfiltered);
        com.google.common.base.Preconditions.checkNotNull(retainIfTrue);
        return new com.google.common.collect.AbstractIterator<T>() { // from class: com.google.common.collect.Iterators.5
            @Override // com.google.common.collect.AbstractIterator
            protected T computeNext() {
                while (unfiltered.hasNext()) {
                    T t = (T) unfiltered.next();
                    if (retainIfTrue.apply(t)) {
                        return t;
                    }
                }
                return endOfData();
            }
        };
    }

    public static <T> com.google.common.collect.UnmodifiableIterator<T> filter(java.util.Iterator<?> unfiltered, java.lang.Class<T> desiredType) {
        return filter(unfiltered, com.google.common.base.Predicates.instanceOf(desiredType));
    }

    public static <T> boolean any(java.util.Iterator<T> iterator, com.google.common.base.Predicate<? super T> predicate) {
        return indexOf(iterator, predicate) != -1;
    }

    public static <T> boolean all(java.util.Iterator<T> iterator, com.google.common.base.Predicate<? super T> predicate) {
        com.google.common.base.Preconditions.checkNotNull(predicate);
        while (iterator.hasNext()) {
            T element = iterator.next();
            if (!predicate.apply(element)) {
                return false;
            }
        }
        return true;
    }

    public static <T> T find(java.util.Iterator<T> iterator, com.google.common.base.Predicate<? super T> predicate) {
        com.google.common.base.Preconditions.checkNotNull(iterator);
        com.google.common.base.Preconditions.checkNotNull(predicate);
        while (iterator.hasNext()) {
            T t = iterator.next();
            if (predicate.apply(t)) {
                return t;
            }
        }
        throw new java.util.NoSuchElementException();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public static <T> T find(java.util.Iterator<? extends T> it, com.google.common.base.Predicate<? super T> predicate, @org.checkerframework.checker.nullness.compatqual.NullableDecl T t) {
        com.google.common.base.Preconditions.checkNotNull(it);
        com.google.common.base.Preconditions.checkNotNull(predicate);
        while (it.hasNext()) {
            T next = it.next();
            if (predicate.apply(next)) {
                return next;
            }
        }
        return t;
    }

    public static <T> com.google.common.base.Optional<T> tryFind(java.util.Iterator<T> iterator, com.google.common.base.Predicate<? super T> predicate) {
        com.google.common.base.Preconditions.checkNotNull(iterator);
        com.google.common.base.Preconditions.checkNotNull(predicate);
        while (iterator.hasNext()) {
            T t = iterator.next();
            if (predicate.apply(t)) {
                return com.google.common.base.Optional.of(t);
            }
        }
        return com.google.common.base.Optional.absent();
    }

    public static <T> int indexOf(java.util.Iterator<T> iterator, com.google.common.base.Predicate<? super T> predicate) {
        com.google.common.base.Preconditions.checkNotNull(predicate, "predicate");
        int i = 0;
        while (iterator.hasNext()) {
            T current = iterator.next();
            if (!predicate.apply(current)) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    public static <F, T> java.util.Iterator<T> transform(java.util.Iterator<F> fromIterator, final com.google.common.base.Function<? super F, ? extends T> function) {
        com.google.common.base.Preconditions.checkNotNull(function);
        return new com.google.common.collect.TransformedIterator<F, T>(fromIterator) { // from class: com.google.common.collect.Iterators.6
            @Override // com.google.common.collect.TransformedIterator
            T transform(F f) {
                return (T) function.apply(f);
            }
        };
    }

    public static <T> T get(java.util.Iterator<T> iterator, int position) {
        checkNonnegative(position);
        int skipped = advance(iterator, position);
        if (!iterator.hasNext()) {
            throw new java.lang.IndexOutOfBoundsException(new java.lang.StringBuilder(91).append("position (").append(position).append(") must be less than the number of elements that remained (").append(skipped).append(")").toString());
        }
        return iterator.next();
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public static <T> T get(java.util.Iterator<? extends T> it, int i, @org.checkerframework.checker.nullness.compatqual.NullableDecl T t) {
        checkNonnegative(i);
        advance(it, i);
        return (T) getNext(it, t);
    }

    static void checkNonnegative(int position) {
        if (position < 0) {
            throw new java.lang.IndexOutOfBoundsException(new java.lang.StringBuilder(43).append("position (").append(position).append(") must not be negative").toString());
        }
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public static <T> T getNext(java.util.Iterator<? extends T> iterator, @org.checkerframework.checker.nullness.compatqual.NullableDecl T defaultValue) {
        return iterator.hasNext() ? iterator.next() : defaultValue;
    }

    public static <T> T getLast(java.util.Iterator<T> iterator) {
        T current;
        do {
            current = iterator.next();
        } while (iterator.hasNext());
        return current;
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public static <T> T getLast(java.util.Iterator<? extends T> it, @org.checkerframework.checker.nullness.compatqual.NullableDecl T t) {
        return it.hasNext() ? (T) getLast(it) : t;
    }

    public static int advance(java.util.Iterator<?> iterator, int numberToAdvance) {
        com.google.common.base.Preconditions.checkNotNull(iterator);
        com.google.common.base.Preconditions.checkArgument(numberToAdvance >= 0, "numberToAdvance must be nonnegative");
        int i = 0;
        while (i < numberToAdvance && iterator.hasNext()) {
            iterator.next();
            i++;
        }
        return i;
    }

    public static <T> java.util.Iterator<T> limit(final java.util.Iterator<T> iterator, final int limitSize) {
        com.google.common.base.Preconditions.checkNotNull(iterator);
        com.google.common.base.Preconditions.checkArgument(limitSize >= 0, "limit is negative");
        return new java.util.Iterator<T>() { // from class: com.google.common.collect.Iterators.7
            private int count;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.count < limitSize && iterator.hasNext();
            }

            @Override // java.util.Iterator
            public T next() {
                if (!hasNext()) {
                    throw new java.util.NoSuchElementException();
                }
                this.count++;
                return (T) iterator.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                iterator.remove();
            }
        };
    }

    public static <T> java.util.Iterator<T> consumingIterator(final java.util.Iterator<T> iterator) {
        com.google.common.base.Preconditions.checkNotNull(iterator);
        return new com.google.common.collect.UnmodifiableIterator<T>() { // from class: com.google.common.collect.Iterators.8
            @Override // java.util.Iterator
            public boolean hasNext() {
                return iterator.hasNext();
            }

            @Override // java.util.Iterator
            public T next() {
                T t = (T) iterator.next();
                iterator.remove();
                return t;
            }

            public java.lang.String toString() {
                return "Iterators.consumingIterator(...)";
            }
        };
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    static <T> T pollNext(java.util.Iterator<T> iterator) {
        if (iterator.hasNext()) {
            T result = iterator.next();
            iterator.remove();
            return result;
        }
        return null;
    }

    static void clear(java.util.Iterator<?> iterator) {
        com.google.common.base.Preconditions.checkNotNull(iterator);
        while (iterator.hasNext()) {
            iterator.next();
            iterator.remove();
        }
    }

    @java.lang.SafeVarargs
    public static <T> com.google.common.collect.UnmodifiableIterator<T> forArray(T... array) {
        return forArray(array, 0, array.length, 0);
    }

    static <T> com.google.common.collect.UnmodifiableListIterator<T> forArray(T[] array, int offset, int length, int index) {
        com.google.common.base.Preconditions.checkArgument(length >= 0);
        int end = offset + length;
        com.google.common.base.Preconditions.checkPositionIndexes(offset, end, array.length);
        com.google.common.base.Preconditions.checkPositionIndex(index, length);
        if (length == 0) {
            return emptyListIterator();
        }
        return new com.google.common.collect.Iterators.ArrayItr(array, offset, length, index);
    }

    private static final class ArrayItr<T> extends com.google.common.collect.AbstractIndexedListIterator<T> {
        static final com.google.common.collect.UnmodifiableListIterator<java.lang.Object> EMPTY = new com.google.common.collect.Iterators.ArrayItr(new java.lang.Object[0], 0, 0, 0);
        private final T[] array;
        private final int offset;

        ArrayItr(T[] array, int offset, int length, int index) {
            super(length, index);
            this.array = array;
            this.offset = offset;
        }

        @Override // com.google.common.collect.AbstractIndexedListIterator
        protected T get(int index) {
            return this.array[this.offset + index];
        }
    }

    public static <T> com.google.common.collect.UnmodifiableIterator<T> singletonIterator(@org.checkerframework.checker.nullness.compatqual.NullableDecl final T value) {
        return new com.google.common.collect.UnmodifiableIterator<T>() { // from class: com.google.common.collect.Iterators.9
            boolean done;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return !this.done;
            }

            @Override // java.util.Iterator
            public T next() {
                if (this.done) {
                    throw new java.util.NoSuchElementException();
                }
                this.done = true;
                return (T) value;
            }
        };
    }

    public static <T> com.google.common.collect.UnmodifiableIterator<T> forEnumeration(final java.util.Enumeration<T> enumeration) {
        com.google.common.base.Preconditions.checkNotNull(enumeration);
        return new com.google.common.collect.UnmodifiableIterator<T>() { // from class: com.google.common.collect.Iterators.10
            @Override // java.util.Iterator
            public boolean hasNext() {
                return enumeration.hasMoreElements();
            }

            @Override // java.util.Iterator
            public T next() {
                return (T) enumeration.nextElement();
            }
        };
    }

    public static <T> java.util.Enumeration<T> asEnumeration(final java.util.Iterator<T> iterator) {
        com.google.common.base.Preconditions.checkNotNull(iterator);
        return new java.util.Enumeration<T>() { // from class: com.google.common.collect.Iterators.11
            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return iterator.hasNext();
            }

            @Override // java.util.Enumeration
            public T nextElement() {
                return (T) iterator.next();
            }
        };
    }

    private static class PeekingImpl<E> implements com.google.common.collect.PeekingIterator<E> {
        private boolean hasPeeked;
        private final java.util.Iterator<? extends E> iterator;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        private E peekedElement;

        public PeekingImpl(java.util.Iterator<? extends E> iterator) {
            this.iterator = (java.util.Iterator) com.google.common.base.Preconditions.checkNotNull(iterator);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.hasPeeked || this.iterator.hasNext();
        }

        @Override // com.google.common.collect.PeekingIterator, java.util.Iterator
        public E next() {
            if (!this.hasPeeked) {
                return this.iterator.next();
            }
            E result = this.peekedElement;
            this.hasPeeked = false;
            this.peekedElement = null;
            return result;
        }

        @Override // com.google.common.collect.PeekingIterator, java.util.Iterator
        public void remove() {
            com.google.common.base.Preconditions.checkState(!this.hasPeeked, "Can't remove after you've peeked at next");
            this.iterator.remove();
        }

        @Override // com.google.common.collect.PeekingIterator
        public E peek() {
            if (!this.hasPeeked) {
                this.peekedElement = this.iterator.next();
                this.hasPeeked = true;
            }
            return this.peekedElement;
        }
    }

    public static <T> com.google.common.collect.PeekingIterator<T> peekingIterator(java.util.Iterator<? extends T> iterator) {
        if (iterator instanceof com.google.common.collect.Iterators.PeekingImpl) {
            com.google.common.collect.Iterators.PeekingImpl<T> peeking = (com.google.common.collect.Iterators.PeekingImpl) iterator;
            return peeking;
        }
        return new com.google.common.collect.Iterators.PeekingImpl(iterator);
    }

    @java.lang.Deprecated
    public static <T> com.google.common.collect.PeekingIterator<T> peekingIterator(com.google.common.collect.PeekingIterator<T> iterator) {
        return (com.google.common.collect.PeekingIterator) com.google.common.base.Preconditions.checkNotNull(iterator);
    }

    public static <T> com.google.common.collect.UnmodifiableIterator<T> mergeSorted(java.lang.Iterable<? extends java.util.Iterator<? extends T>> iterators, java.util.Comparator<? super T> comparator) {
        com.google.common.base.Preconditions.checkNotNull(iterators, "iterators");
        com.google.common.base.Preconditions.checkNotNull(comparator, "comparator");
        return new com.google.common.collect.Iterators.MergingIterator(iterators, comparator);
    }

    private static class MergingIterator<T> extends com.google.common.collect.UnmodifiableIterator<T> {
        final java.util.Queue<com.google.common.collect.PeekingIterator<T>> queue;

        public MergingIterator(java.lang.Iterable<? extends java.util.Iterator<? extends T>> iterators, final java.util.Comparator<? super T> itemComparator) {
            java.util.Comparator<com.google.common.collect.PeekingIterator<T>> heapComparator = new java.util.Comparator<com.google.common.collect.PeekingIterator<T>>(this) { // from class: com.google.common.collect.Iterators.MergingIterator.1
                @Override // java.util.Comparator
                public int compare(com.google.common.collect.PeekingIterator<T> o1, com.google.common.collect.PeekingIterator<T> o2) {
                    return itemComparator.compare(o1.peek(), o2.peek());
                }
            };
            this.queue = new java.util.PriorityQueue(2, heapComparator);
            for (java.util.Iterator<? extends T> iterator : iterators) {
                if (iterator.hasNext()) {
                    this.queue.add(com.google.common.collect.Iterators.peekingIterator(iterator));
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.queue.isEmpty();
        }

        @Override // java.util.Iterator
        public T next() {
            com.google.common.collect.PeekingIterator<T> nextIter = this.queue.remove();
            T next = nextIter.next();
            if (nextIter.hasNext()) {
                this.queue.add(nextIter);
            }
            return next;
        }
    }

    private static class ConcatenatedIterator<T> implements java.util.Iterator<T> {
        private java.util.Iterator<? extends T> iterator = com.google.common.collect.Iterators.emptyIterator();

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        private java.util.Deque<java.util.Iterator<? extends java.util.Iterator<? extends T>>> metaIterators;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        private java.util.Iterator<? extends T> toRemove;
        private java.util.Iterator<? extends java.util.Iterator<? extends T>> topMetaIterator;

        ConcatenatedIterator(java.util.Iterator<? extends java.util.Iterator<? extends T>> metaIterator) {
            this.topMetaIterator = (java.util.Iterator) com.google.common.base.Preconditions.checkNotNull(metaIterator);
        }

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        private java.util.Iterator<? extends java.util.Iterator<? extends T>> getTopMetaIterator() {
            while (true) {
                java.util.Iterator<? extends java.util.Iterator<? extends T>> it = this.topMetaIterator;
                if (it == null || !it.hasNext()) {
                    java.util.Deque<java.util.Iterator<? extends java.util.Iterator<? extends T>>> deque = this.metaIterators;
                    if (deque != null && !deque.isEmpty()) {
                        this.topMetaIterator = this.metaIterators.removeFirst();
                    } else {
                        return null;
                    }
                } else {
                    return this.topMetaIterator;
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (!((java.util.Iterator) com.google.common.base.Preconditions.checkNotNull(this.iterator)).hasNext()) {
                java.util.Iterator<? extends java.util.Iterator<? extends T>> topMetaIterator = getTopMetaIterator();
                this.topMetaIterator = topMetaIterator;
                if (topMetaIterator == null) {
                    return false;
                }
                java.util.Iterator<? extends T> next = topMetaIterator.next();
                this.iterator = next;
                if (next instanceof com.google.common.collect.Iterators.ConcatenatedIterator) {
                    com.google.common.collect.Iterators.ConcatenatedIterator concatenatedIterator = (com.google.common.collect.Iterators.ConcatenatedIterator) next;
                    this.iterator = concatenatedIterator.iterator;
                    if (this.metaIterators == null) {
                        this.metaIterators = new java.util.ArrayDeque();
                    }
                    this.metaIterators.addFirst(this.topMetaIterator);
                    if (concatenatedIterator.metaIterators != null) {
                        while (!concatenatedIterator.metaIterators.isEmpty()) {
                            this.metaIterators.addFirst(concatenatedIterator.metaIterators.removeLast());
                        }
                    }
                    this.topMetaIterator = concatenatedIterator.topMetaIterator;
                }
            }
            return true;
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext()) {
                java.util.Iterator<? extends T> it = this.iterator;
                this.toRemove = it;
                return it.next();
            }
            throw new java.util.NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            com.google.common.collect.CollectPreconditions.checkRemove(this.toRemove != null);
            this.toRemove.remove();
            this.toRemove = null;
        }
    }

    static <T> java.util.ListIterator<T> cast(java.util.Iterator<T> iterator) {
        return (java.util.ListIterator) iterator;
    }
}
