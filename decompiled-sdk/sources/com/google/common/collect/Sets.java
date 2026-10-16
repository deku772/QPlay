package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Sets {
    private Sets() {
    }

    static abstract class ImprovedAbstractSet<E> extends java.util.AbstractSet<E> {
        ImprovedAbstractSet() {
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(java.util.Collection<?> c) {
            return com.google.common.collect.Sets.removeAllImpl(this, c);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(java.util.Collection<?> c) {
            return super.retainAll((java.util.Collection) com.google.common.base.Preconditions.checkNotNull(c));
        }
    }

    public static <E extends java.lang.Enum<E>> com.google.common.collect.ImmutableSet<E> immutableEnumSet(E anElement, E... otherElements) {
        return com.google.common.collect.ImmutableEnumSet.asImmutable(java.util.EnumSet.of((java.lang.Enum) anElement, (java.lang.Enum[]) otherElements));
    }

    public static <E extends java.lang.Enum<E>> com.google.common.collect.ImmutableSet<E> immutableEnumSet(java.lang.Iterable<E> elements) {
        if (elements instanceof com.google.common.collect.ImmutableEnumSet) {
            return (com.google.common.collect.ImmutableEnumSet) elements;
        }
        if (elements instanceof java.util.Collection) {
            java.util.Collection<E> collection = (java.util.Collection) elements;
            if (collection.isEmpty()) {
                return com.google.common.collect.ImmutableSet.of();
            }
            return com.google.common.collect.ImmutableEnumSet.asImmutable(java.util.EnumSet.copyOf((java.util.Collection) collection));
        }
        java.util.Iterator<E> itr = elements.iterator();
        if (itr.hasNext()) {
            java.util.EnumSet<E> enumSet = java.util.EnumSet.of((java.lang.Enum) itr.next());
            com.google.common.collect.Iterators.addAll(enumSet, itr);
            return com.google.common.collect.ImmutableEnumSet.asImmutable(enumSet);
        }
        return com.google.common.collect.ImmutableSet.of();
    }

    public static <E extends java.lang.Enum<E>> java.util.EnumSet<E> newEnumSet(java.lang.Iterable<E> iterable, java.lang.Class<E> elementType) {
        java.util.EnumSet<E> set = java.util.EnumSet.noneOf(elementType);
        com.google.common.collect.Iterables.addAll(set, iterable);
        return set;
    }

    public static <E> java.util.HashSet<E> newHashSet() {
        return new java.util.HashSet<>();
    }

    public static <E> java.util.HashSet<E> newHashSet(E... elements) {
        java.util.HashSet<E> set = newHashSetWithExpectedSize(elements.length);
        java.util.Collections.addAll(set, elements);
        return set;
    }

    public static <E> java.util.HashSet<E> newHashSet(java.lang.Iterable<? extends E> elements) {
        if (elements instanceof java.util.Collection) {
            return new java.util.HashSet<>((java.util.Collection) elements);
        }
        return newHashSet(elements.iterator());
    }

    public static <E> java.util.HashSet<E> newHashSet(java.util.Iterator<? extends E> elements) {
        java.util.HashSet<E> set = newHashSet();
        com.google.common.collect.Iterators.addAll(set, elements);
        return set;
    }

    public static <E> java.util.HashSet<E> newHashSetWithExpectedSize(int expectedSize) {
        return new java.util.HashSet<>(com.google.common.collect.Maps.capacity(expectedSize));
    }

    public static <E> java.util.Set<E> newConcurrentHashSet() {
        return java.util.Collections.newSetFromMap(new java.util.concurrent.ConcurrentHashMap());
    }

    public static <E> java.util.Set<E> newConcurrentHashSet(java.lang.Iterable<? extends E> elements) {
        java.util.Set<E> set = newConcurrentHashSet();
        com.google.common.collect.Iterables.addAll(set, elements);
        return set;
    }

    public static <E> java.util.LinkedHashSet<E> newLinkedHashSet() {
        return new java.util.LinkedHashSet<>();
    }

    public static <E> java.util.LinkedHashSet<E> newLinkedHashSet(java.lang.Iterable<? extends E> elements) {
        if (elements instanceof java.util.Collection) {
            return new java.util.LinkedHashSet<>((java.util.Collection) elements);
        }
        java.util.LinkedHashSet<E> set = newLinkedHashSet();
        com.google.common.collect.Iterables.addAll(set, elements);
        return set;
    }

    public static <E> java.util.LinkedHashSet<E> newLinkedHashSetWithExpectedSize(int expectedSize) {
        return new java.util.LinkedHashSet<>(com.google.common.collect.Maps.capacity(expectedSize));
    }

    public static <E extends java.lang.Comparable> java.util.TreeSet<E> newTreeSet() {
        return new java.util.TreeSet<>();
    }

    public static <E extends java.lang.Comparable> java.util.TreeSet<E> newTreeSet(java.lang.Iterable<? extends E> elements) {
        java.util.TreeSet<E> set = newTreeSet();
        com.google.common.collect.Iterables.addAll(set, elements);
        return set;
    }

    public static <E> java.util.TreeSet<E> newTreeSet(java.util.Comparator<? super E> comparator) {
        return new java.util.TreeSet<>((java.util.Comparator) com.google.common.base.Preconditions.checkNotNull(comparator));
    }

    public static <E> java.util.Set<E> newIdentityHashSet() {
        return java.util.Collections.newSetFromMap(com.google.common.collect.Maps.newIdentityHashMap());
    }

    public static <E> java.util.concurrent.CopyOnWriteArraySet<E> newCopyOnWriteArraySet() {
        return new java.util.concurrent.CopyOnWriteArraySet<>();
    }

    public static <E> java.util.concurrent.CopyOnWriteArraySet<E> newCopyOnWriteArraySet(java.lang.Iterable<? extends E> elements) {
        java.util.Collection<? extends E> elementsCollection;
        if (elements instanceof java.util.Collection) {
            elementsCollection = (java.util.Collection) elements;
        } else {
            elementsCollection = com.google.common.collect.Lists.newArrayList(elements);
        }
        return new java.util.concurrent.CopyOnWriteArraySet<>(elementsCollection);
    }

    public static <E extends java.lang.Enum<E>> java.util.EnumSet<E> complementOf(java.util.Collection<E> collection) {
        if (collection instanceof java.util.EnumSet) {
            return java.util.EnumSet.complementOf((java.util.EnumSet) collection);
        }
        com.google.common.base.Preconditions.checkArgument(!collection.isEmpty(), "collection is empty; use the other version of this method");
        java.lang.Class<E> type = collection.iterator().next().getDeclaringClass();
        return makeComplementByHand(collection, type);
    }

    public static <E extends java.lang.Enum<E>> java.util.EnumSet<E> complementOf(java.util.Collection<E> collection, java.lang.Class<E> type) {
        com.google.common.base.Preconditions.checkNotNull(collection);
        if (collection instanceof java.util.EnumSet) {
            return java.util.EnumSet.complementOf((java.util.EnumSet) collection);
        }
        return makeComplementByHand(collection, type);
    }

    private static <E extends java.lang.Enum<E>> java.util.EnumSet<E> makeComplementByHand(java.util.Collection<E> collection, java.lang.Class<E> type) {
        java.util.EnumSet<E> result = java.util.EnumSet.allOf(type);
        result.removeAll(collection);
        return result;
    }

    @java.lang.Deprecated
    public static <E> java.util.Set<E> newSetFromMap(java.util.Map<E, java.lang.Boolean> map) {
        return java.util.Collections.newSetFromMap(map);
    }

    public static abstract class SetView<E> extends java.util.AbstractSet<E> {
        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public abstract com.google.common.collect.UnmodifiableIterator<E> iterator();

        private SetView() {
        }

        public com.google.common.collect.ImmutableSet<E> immutableCopy() {
            return com.google.common.collect.ImmutableSet.copyOf((java.util.Collection) this);
        }

        public <S extends java.util.Set<E>> S copyInto(S set) {
            set.addAll(this);
            return set;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @java.lang.Deprecated
        public final boolean add(E e) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @java.lang.Deprecated
        public final boolean remove(java.lang.Object object) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @java.lang.Deprecated
        public final boolean addAll(java.util.Collection<? extends E> newElements) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        @java.lang.Deprecated
        public final boolean removeAll(java.util.Collection<?> oldElements) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @java.lang.Deprecated
        public final boolean retainAll(java.util.Collection<?> elementsToKeep) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @java.lang.Deprecated
        public final void clear() {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    public static <E> com.google.common.collect.Sets.SetView<E> union(final java.util.Set<? extends E> set1, final java.util.Set<? extends E> set2) {
        com.google.common.base.Preconditions.checkNotNull(set1, "set1");
        com.google.common.base.Preconditions.checkNotNull(set2, "set2");
        return new com.google.common.collect.Sets.SetView<E>() { // from class: com.google.common.collect.Sets.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                int size = set1.size();
                for (E e : set2) {
                    if (!set1.contains(e)) {
                        size++;
                    }
                }
                return size;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean isEmpty() {
                return set1.isEmpty() && set2.isEmpty();
            }

            @Override // com.google.common.collect.Sets.SetView, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public com.google.common.collect.UnmodifiableIterator<E> iterator() {
                return new com.google.common.collect.AbstractIterator<E>() { // from class: com.google.common.collect.Sets.1.1
                    final java.util.Iterator<? extends E> itr1;
                    final java.util.Iterator<? extends E> itr2;

                    {
                        this.itr1 = set1.iterator();
                        this.itr2 = set2.iterator();
                    }

                    @Override // com.google.common.collect.AbstractIterator
                    protected E computeNext() {
                        if (this.itr1.hasNext()) {
                            return this.itr1.next();
                        }
                        while (this.itr2.hasNext()) {
                            E e = this.itr2.next();
                            if (!set1.contains(e)) {
                                return e;
                            }
                        }
                        return endOfData();
                    }
                };
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(java.lang.Object object) {
                return set1.contains(object) || set2.contains(object);
            }

            @Override // com.google.common.collect.Sets.SetView
            public <S extends java.util.Set<E>> S copyInto(S set) {
                set.addAll(set1);
                set.addAll(set2);
                return set;
            }

            @Override // com.google.common.collect.Sets.SetView
            public com.google.common.collect.ImmutableSet<E> immutableCopy() {
                return new com.google.common.collect.ImmutableSet.Builder().addAll((java.lang.Iterable) set1).addAll((java.lang.Iterable) set2).build();
            }
        };
    }

    public static <E> com.google.common.collect.Sets.SetView<E> intersection(final java.util.Set<E> set1, final java.util.Set<?> set2) {
        com.google.common.base.Preconditions.checkNotNull(set1, "set1");
        com.google.common.base.Preconditions.checkNotNull(set2, "set2");
        return new com.google.common.collect.Sets.SetView<E>() { // from class: com.google.common.collect.Sets.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.common.collect.Sets.SetView, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public com.google.common.collect.UnmodifiableIterator<E> iterator() {
                return new com.google.common.collect.AbstractIterator<E>() { // from class: com.google.common.collect.Sets.2.1
                    final java.util.Iterator<E> itr;

                    {
                        this.itr = set1.iterator();
                    }

                    @Override // com.google.common.collect.AbstractIterator
                    protected E computeNext() {
                        while (this.itr.hasNext()) {
                            E e = this.itr.next();
                            if (set2.contains(e)) {
                                return e;
                            }
                        }
                        return endOfData();
                    }
                };
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                int size = 0;
                for (E e : set1) {
                    if (set2.contains(e)) {
                        size++;
                    }
                }
                return size;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean isEmpty() {
                return java.util.Collections.disjoint(set2, set1);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(java.lang.Object object) {
                return set1.contains(object) && set2.contains(object);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean containsAll(java.util.Collection<?> collection) {
                return set1.containsAll(collection) && set2.containsAll(collection);
            }
        };
    }

    public static <E> com.google.common.collect.Sets.SetView<E> difference(final java.util.Set<E> set1, final java.util.Set<?> set2) {
        com.google.common.base.Preconditions.checkNotNull(set1, "set1");
        com.google.common.base.Preconditions.checkNotNull(set2, "set2");
        return new com.google.common.collect.Sets.SetView<E>() { // from class: com.google.common.collect.Sets.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.common.collect.Sets.SetView, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public com.google.common.collect.UnmodifiableIterator<E> iterator() {
                return new com.google.common.collect.AbstractIterator<E>() { // from class: com.google.common.collect.Sets.3.1
                    final java.util.Iterator<E> itr;

                    {
                        this.itr = set1.iterator();
                    }

                    @Override // com.google.common.collect.AbstractIterator
                    protected E computeNext() {
                        while (this.itr.hasNext()) {
                            E e = this.itr.next();
                            if (!set2.contains(e)) {
                                return e;
                            }
                        }
                        return endOfData();
                    }
                };
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                int size = 0;
                for (E e : set1) {
                    if (!set2.contains(e)) {
                        size++;
                    }
                }
                return size;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean isEmpty() {
                return set2.containsAll(set1);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(java.lang.Object element) {
                return set1.contains(element) && !set2.contains(element);
            }
        };
    }

    public static <E> com.google.common.collect.Sets.SetView<E> symmetricDifference(final java.util.Set<? extends E> set1, final java.util.Set<? extends E> set2) {
        com.google.common.base.Preconditions.checkNotNull(set1, "set1");
        com.google.common.base.Preconditions.checkNotNull(set2, "set2");
        return new com.google.common.collect.Sets.SetView<E>() { // from class: com.google.common.collect.Sets.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.common.collect.Sets.SetView, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public com.google.common.collect.UnmodifiableIterator<E> iterator() {
                final java.util.Iterator<E> it = set1.iterator();
                final java.util.Iterator<E> it2 = set2.iterator();
                return new com.google.common.collect.AbstractIterator<E>() { // from class: com.google.common.collect.Sets.4.1
                    @Override // com.google.common.collect.AbstractIterator
                    public E computeNext() {
                        while (it.hasNext()) {
                            E e = (E) it.next();
                            if (!set2.contains(e)) {
                                return e;
                            }
                        }
                        while (it2.hasNext()) {
                            E e2 = (E) it2.next();
                            if (!set1.contains(e2)) {
                                return e2;
                            }
                        }
                        return endOfData();
                    }
                };
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                int size = 0;
                for (E e : set1) {
                    if (!set2.contains(e)) {
                        size++;
                    }
                }
                for (E e2 : set2) {
                    if (!set1.contains(e2)) {
                        size++;
                    }
                }
                return size;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean isEmpty() {
                return set1.equals(set2);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(java.lang.Object element) {
                return set1.contains(element) ^ set2.contains(element);
            }
        };
    }

    public static <E> java.util.Set<E> filter(java.util.Set<E> unfiltered, com.google.common.base.Predicate<? super E> predicate) {
        if (unfiltered instanceof java.util.SortedSet) {
            return filter((java.util.SortedSet) unfiltered, (com.google.common.base.Predicate) predicate);
        }
        if (unfiltered instanceof com.google.common.collect.Sets.FilteredSet) {
            com.google.common.collect.Sets.FilteredSet<E> filtered = (com.google.common.collect.Sets.FilteredSet) unfiltered;
            com.google.common.base.Predicate<E> combinedPredicate = com.google.common.base.Predicates.and(filtered.predicate, predicate);
            return new com.google.common.collect.Sets.FilteredSet((java.util.Set) filtered.unfiltered, combinedPredicate);
        }
        return new com.google.common.collect.Sets.FilteredSet((java.util.Set) com.google.common.base.Preconditions.checkNotNull(unfiltered), (com.google.common.base.Predicate) com.google.common.base.Preconditions.checkNotNull(predicate));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> java.util.SortedSet<E> filter(java.util.SortedSet<E> sortedSet, com.google.common.base.Predicate<? super E> predicate) {
        if (sortedSet instanceof com.google.common.collect.Sets.FilteredSet) {
            com.google.common.collect.Sets.FilteredSet<E> filtered = (com.google.common.collect.Sets.FilteredSet) sortedSet;
            com.google.common.base.Predicate<E> combinedPredicate = com.google.common.base.Predicates.and(filtered.predicate, predicate);
            return new com.google.common.collect.Sets.FilteredSortedSet((java.util.SortedSet) filtered.unfiltered, combinedPredicate);
        }
        return new com.google.common.collect.Sets.FilteredSortedSet((java.util.SortedSet) com.google.common.base.Preconditions.checkNotNull(sortedSet), (com.google.common.base.Predicate) com.google.common.base.Preconditions.checkNotNull(predicate));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> java.util.NavigableSet<E> filter(java.util.NavigableSet<E> navigableSet, com.google.common.base.Predicate<? super E> predicate) {
        if (navigableSet instanceof com.google.common.collect.Sets.FilteredSet) {
            com.google.common.collect.Sets.FilteredSet<E> filtered = (com.google.common.collect.Sets.FilteredSet) navigableSet;
            com.google.common.base.Predicate<E> combinedPredicate = com.google.common.base.Predicates.and(filtered.predicate, predicate);
            return new com.google.common.collect.Sets.FilteredNavigableSet((java.util.NavigableSet) filtered.unfiltered, combinedPredicate);
        }
        return new com.google.common.collect.Sets.FilteredNavigableSet((java.util.NavigableSet) com.google.common.base.Preconditions.checkNotNull(navigableSet), (com.google.common.base.Predicate) com.google.common.base.Preconditions.checkNotNull(predicate));
    }

    private static class FilteredSet<E> extends com.google.common.collect.Collections2.FilteredCollection<E> implements java.util.Set<E> {
        FilteredSet(java.util.Set<E> unfiltered, com.google.common.base.Predicate<? super E> predicate) {
            super(unfiltered, predicate);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
            return com.google.common.collect.Sets.equalsImpl(this, object);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return com.google.common.collect.Sets.hashCodeImpl(this);
        }
    }

    private static class FilteredSortedSet<E> extends com.google.common.collect.Sets.FilteredSet<E> implements java.util.SortedSet<E> {
        FilteredSortedSet(java.util.SortedSet<E> unfiltered, com.google.common.base.Predicate<? super E> predicate) {
            super(unfiltered, predicate);
        }

        @Override // java.util.SortedSet
        public java.util.Comparator<? super E> comparator() {
            return ((java.util.SortedSet) this.unfiltered).comparator();
        }

        @Override // java.util.SortedSet
        public java.util.SortedSet<E> subSet(E fromElement, E toElement) {
            return new com.google.common.collect.Sets.FilteredSortedSet(((java.util.SortedSet) this.unfiltered).subSet(fromElement, toElement), this.predicate);
        }

        @Override // java.util.SortedSet
        public java.util.SortedSet<E> headSet(E toElement) {
            return new com.google.common.collect.Sets.FilteredSortedSet(((java.util.SortedSet) this.unfiltered).headSet(toElement), this.predicate);
        }

        @Override // java.util.SortedSet
        public java.util.SortedSet<E> tailSet(E fromElement) {
            return new com.google.common.collect.Sets.FilteredSortedSet(((java.util.SortedSet) this.unfiltered).tailSet(fromElement), this.predicate);
        }

        @Override // java.util.SortedSet
        public E first() {
            return (E) com.google.common.collect.Iterators.find(this.unfiltered.iterator(), this.predicate);
        }

        public E last() {
            java.util.SortedSet sortedSetHeadSet = (java.util.SortedSet) this.unfiltered;
            while (true) {
                E e = (java.lang.Object) sortedSetHeadSet.last();
                if (this.predicate.apply(e)) {
                    return e;
                }
                sortedSetHeadSet = sortedSetHeadSet.headSet(e);
            }
        }
    }

    private static class FilteredNavigableSet<E> extends com.google.common.collect.Sets.FilteredSortedSet<E> implements java.util.NavigableSet<E> {
        FilteredNavigableSet(java.util.NavigableSet<E> unfiltered, com.google.common.base.Predicate<? super E> predicate) {
            super(unfiltered, predicate);
        }

        java.util.NavigableSet<E> unfiltered() {
            return (java.util.NavigableSet) this.unfiltered;
        }

        @Override // java.util.NavigableSet
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        public E lower(E e) {
            return (E) com.google.common.collect.Iterators.find(unfiltered().headSet(e, false).descendingIterator(), this.predicate, null);
        }

        @Override // java.util.NavigableSet
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        public E floor(E e) {
            return (E) com.google.common.collect.Iterators.find(unfiltered().headSet(e, true).descendingIterator(), this.predicate, null);
        }

        @Override // java.util.NavigableSet
        public E ceiling(E e) {
            return (E) com.google.common.collect.Iterables.find(unfiltered().tailSet(e, true), this.predicate, null);
        }

        @Override // java.util.NavigableSet
        public E higher(E e) {
            return (E) com.google.common.collect.Iterables.find(unfiltered().tailSet(e, false), this.predicate, null);
        }

        @Override // java.util.NavigableSet
        public E pollFirst() {
            return (E) com.google.common.collect.Iterables.removeFirstMatching(unfiltered(), this.predicate);
        }

        @Override // java.util.NavigableSet
        public E pollLast() {
            return (E) com.google.common.collect.Iterables.removeFirstMatching(unfiltered().descendingSet(), this.predicate);
        }

        @Override // java.util.NavigableSet
        public java.util.NavigableSet<E> descendingSet() {
            return com.google.common.collect.Sets.filter((java.util.NavigableSet) unfiltered().descendingSet(), (com.google.common.base.Predicate) this.predicate);
        }

        @Override // java.util.NavigableSet
        public java.util.Iterator<E> descendingIterator() {
            return com.google.common.collect.Iterators.filter(unfiltered().descendingIterator(), this.predicate);
        }

        @Override // com.google.common.collect.Sets.FilteredSortedSet, java.util.SortedSet
        public E last() {
            return (E) com.google.common.collect.Iterators.find(unfiltered().descendingIterator(), this.predicate);
        }

        @Override // java.util.NavigableSet
        public java.util.NavigableSet<E> subSet(E fromElement, boolean fromInclusive, E toElement, boolean toInclusive) {
            return com.google.common.collect.Sets.filter((java.util.NavigableSet) unfiltered().subSet(fromElement, fromInclusive, toElement, toInclusive), (com.google.common.base.Predicate) this.predicate);
        }

        @Override // java.util.NavigableSet
        public java.util.NavigableSet<E> headSet(E toElement, boolean inclusive) {
            return com.google.common.collect.Sets.filter((java.util.NavigableSet) unfiltered().headSet(toElement, inclusive), (com.google.common.base.Predicate) this.predicate);
        }

        @Override // java.util.NavigableSet
        public java.util.NavigableSet<E> tailSet(E fromElement, boolean inclusive) {
            return com.google.common.collect.Sets.filter((java.util.NavigableSet) unfiltered().tailSet(fromElement, inclusive), (com.google.common.base.Predicate) this.predicate);
        }
    }

    public static <B> java.util.Set<java.util.List<B>> cartesianProduct(java.util.List<? extends java.util.Set<? extends B>> sets) {
        return com.google.common.collect.Sets.CartesianSet.create(sets);
    }

    @java.lang.SafeVarargs
    public static <B> java.util.Set<java.util.List<B>> cartesianProduct(java.util.Set<? extends B>... sets) {
        return cartesianProduct(java.util.Arrays.asList(sets));
    }

    private static final class CartesianSet<E> extends com.google.common.collect.ForwardingCollection<java.util.List<E>> implements java.util.Set<java.util.List<E>> {
        private final transient com.google.common.collect.ImmutableList<com.google.common.collect.ImmutableSet<E>> axes;
        private final transient com.google.common.collect.CartesianList<E> delegate;

        static <E> java.util.Set<java.util.List<E>> create(java.util.List<? extends java.util.Set<? extends E>> sets) {
            com.google.common.collect.ImmutableList.Builder<com.google.common.collect.ImmutableSet<E>> axesBuilder = new com.google.common.collect.ImmutableList.Builder<>(sets.size());
            for (java.util.Set<? extends E> set : sets) {
                com.google.common.collect.ImmutableSet<E> copy = com.google.common.collect.ImmutableSet.copyOf((java.util.Collection) set);
                if (copy.isEmpty()) {
                    return com.google.common.collect.ImmutableSet.of();
                }
                axesBuilder.add((com.google.common.collect.ImmutableList.Builder<com.google.common.collect.ImmutableSet<E>>) copy);
            }
            final com.google.common.collect.ImmutableList<com.google.common.collect.ImmutableSet<E>> axes = axesBuilder.build();
            com.google.common.collect.ImmutableList<java.util.List<E>> listAxes = new com.google.common.collect.ImmutableList<java.util.List<E>>() { // from class: com.google.common.collect.Sets.CartesianSet.1
                @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
                public int size() {
                    return axes.size();
                }

                @Override // java.util.List
                public java.util.List<E> get(int i) {
                    return ((com.google.common.collect.ImmutableSet) axes.get(i)).asList();
                }

                @Override // com.google.common.collect.ImmutableCollection
                boolean isPartialView() {
                    return true;
                }
            };
            return new com.google.common.collect.Sets.CartesianSet(axes, new com.google.common.collect.CartesianList(listAxes));
        }

        private CartesianSet(com.google.common.collect.ImmutableList<com.google.common.collect.ImmutableSet<E>> axes, com.google.common.collect.CartesianList<E> delegate) {
            this.axes = axes;
            this.delegate = delegate;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        public java.util.Collection<java.util.List<E>> delegate() {
            return this.delegate;
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
            if (!(object instanceof java.util.List)) {
                return false;
            }
            java.util.List<?> list = (java.util.List) object;
            if (list.size() != this.axes.size()) {
                return false;
            }
            int i = 0;
            for (java.lang.Object o : list) {
                if (!this.axes.get(i).contains(o)) {
                    return false;
                }
                i++;
            }
            return true;
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
            if (object instanceof com.google.common.collect.Sets.CartesianSet) {
                com.google.common.collect.Sets.CartesianSet<?> that = (com.google.common.collect.Sets.CartesianSet) object;
                return this.axes.equals(that.axes);
            }
            return super.equals(object);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            int adjust = size() - 1;
            for (int i = 0; i < this.axes.size(); i++) {
                adjust = ~(~(adjust * 31));
            }
            int hash = 1;
            com.google.common.collect.UnmodifiableIterator<com.google.common.collect.ImmutableSet<E>> it = this.axes.iterator();
            while (it.hasNext()) {
                java.util.Set<E> axis = it.next();
                hash = ~(~((hash * 31) + ((size() / axis.size()) * axis.hashCode())));
            }
            return ~(~(hash + adjust));
        }
    }

    public static <E> java.util.Set<java.util.Set<E>> powerSet(java.util.Set<E> set) {
        return new com.google.common.collect.Sets.PowerSet(set);
    }

    private static final class SubSet<E> extends java.util.AbstractSet<E> {
        private final com.google.common.collect.ImmutableMap<E, java.lang.Integer> inputSet;
        private final int mask;

        SubSet(com.google.common.collect.ImmutableMap<E, java.lang.Integer> inputSet, int mask) {
            this.inputSet = inputSet;
            this.mask = mask;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public java.util.Iterator<E> iterator() {
            return new com.google.common.collect.UnmodifiableIterator<E>() { // from class: com.google.common.collect.Sets.SubSet.1
                final com.google.common.collect.ImmutableList<E> elements;
                int remainingSetBits;

                {
                    this.elements = com.google.common.collect.Sets.SubSet.this.inputSet.keySet().asList();
                    this.remainingSetBits = com.google.common.collect.Sets.SubSet.this.mask;
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.remainingSetBits != 0;
                }

                @Override // java.util.Iterator
                public E next() {
                    int index = java.lang.Integer.numberOfTrailingZeros(this.remainingSetBits);
                    if (index == 32) {
                        throw new java.util.NoSuchElementException();
                    }
                    this.remainingSetBits &= ~(1 << index);
                    return this.elements.get(index);
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return java.lang.Integer.bitCount(this.mask);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
            java.lang.Integer index = this.inputSet.get(o);
            return (index == null || (this.mask & (1 << index.intValue())) == 0) ? false : true;
        }
    }

    private static final class PowerSet<E> extends java.util.AbstractSet<java.util.Set<E>> {
        final com.google.common.collect.ImmutableMap<E, java.lang.Integer> inputSet;

        PowerSet(java.util.Set<E> input) {
            com.google.common.base.Preconditions.checkArgument(input.size() <= 30, "Too many elements to create power set: %s > 30", input.size());
            this.inputSet = com.google.common.collect.Maps.indexMap(input);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return 1 << this.inputSet.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public java.util.Iterator<java.util.Set<E>> iterator() {
            return new com.google.common.collect.AbstractIndexedListIterator<java.util.Set<E>>(size()) { // from class: com.google.common.collect.Sets.PowerSet.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.AbstractIndexedListIterator
                public java.util.Set<E> get(int setBits) {
                    return new com.google.common.collect.Sets.SubSet(com.google.common.collect.Sets.PowerSet.this.inputSet, setBits);
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
            if (obj instanceof java.util.Set) {
                java.util.Set<?> set = (java.util.Set) obj;
                return this.inputSet.keySet().containsAll(set);
            }
            return false;
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
            if (obj instanceof com.google.common.collect.Sets.PowerSet) {
                com.google.common.collect.Sets.PowerSet<?> that = (com.google.common.collect.Sets.PowerSet) obj;
                return this.inputSet.keySet().equals(that.inputSet.keySet());
            }
            return super.equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return this.inputSet.keySet().hashCode() << (this.inputSet.size() - 1);
        }

        @Override // java.util.AbstractCollection
        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.inputSet);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 10).append("powerSet(").append(strValueOf).append(")").toString();
        }
    }

    public static <E> java.util.Set<java.util.Set<E>> combinations(java.util.Set<E> set, int size) {
        com.google.common.collect.ImmutableMap<E, java.lang.Integer> index = com.google.common.collect.Maps.indexMap(set);
        com.google.common.collect.CollectPreconditions.checkNonnegative(size, "size");
        com.google.common.base.Preconditions.checkArgument(size <= index.size(), "size (%s) must be <= set.size() (%s)", size, index.size());
        if (size == 0) {
            return com.google.common.collect.ImmutableSet.of(com.google.common.collect.ImmutableSet.of());
        }
        if (size == index.size()) {
            return com.google.common.collect.ImmutableSet.of(index.keySet());
        }
        return new com.google.common.collect.Sets.AnonymousClass5(size, index);
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* renamed from: com.google.common.collect.Sets$5, reason: invalid class name */
    class AnonymousClass5<E> extends java.util.AbstractSet<java.util.Set<E>> {
        final /* synthetic */ com.google.common.collect.ImmutableMap val$index;
        final /* synthetic */ int val$size;

        AnonymousClass5(int i, com.google.common.collect.ImmutableMap immutableMap) {
            this.val$size = i;
            this.val$index = immutableMap;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
            if (!(o instanceof java.util.Set)) {
                return false;
            }
            java.util.Set<?> s = (java.util.Set) o;
            return s.size() == this.val$size && this.val$index.keySet().containsAll(s);
        }

        /* renamed from: com.google.common.collect.Sets$5$1, reason: invalid class name */
        class AnonymousClass1 extends com.google.common.collect.AbstractIterator<java.util.Set<E>> {
            final java.util.BitSet bits;

            AnonymousClass1() {
                this.bits = new java.util.BitSet(com.google.common.collect.Sets.AnonymousClass5.this.val$index.size());
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.AbstractIterator
            public java.util.Set<E> computeNext() {
                if (this.bits.isEmpty()) {
                    this.bits.set(0, com.google.common.collect.Sets.AnonymousClass5.this.val$size);
                } else {
                    int firstSetBit = this.bits.nextSetBit(0);
                    int bitToFlip = this.bits.nextClearBit(firstSetBit);
                    if (bitToFlip == com.google.common.collect.Sets.AnonymousClass5.this.val$index.size()) {
                        return endOfData();
                    }
                    this.bits.set(0, (bitToFlip - firstSetBit) - 1);
                    this.bits.clear((bitToFlip - firstSetBit) - 1, bitToFlip);
                    this.bits.set(bitToFlip);
                }
                final java.util.BitSet copy = (java.util.BitSet) this.bits.clone();
                return new java.util.AbstractSet<E>() { // from class: com.google.common.collect.Sets.5.1.1
                    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                    public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
                        java.lang.Integer i = (java.lang.Integer) com.google.common.collect.Sets.AnonymousClass5.this.val$index.get(o);
                        return i != null && copy.get(i.intValue());
                    }

                    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                    public java.util.Iterator<E> iterator() {
                        return new com.google.common.collect.AbstractIterator<E>() { // from class: com.google.common.collect.Sets.5.1.1.1
                            int i = -1;

                            @Override // com.google.common.collect.AbstractIterator
                            protected E computeNext() {
                                int iNextSetBit = copy.nextSetBit(this.i + 1);
                                this.i = iNextSetBit;
                                if (iNextSetBit == -1) {
                                    return endOfData();
                                }
                                return com.google.common.collect.Sets.AnonymousClass5.this.val$index.keySet().asList().get(this.i);
                            }
                        };
                    }

                    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                    public int size() {
                        return com.google.common.collect.Sets.AnonymousClass5.this.val$size;
                    }
                };
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public java.util.Iterator<java.util.Set<E>> iterator() {
            return new com.google.common.collect.Sets.AnonymousClass5.AnonymousClass1();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return com.google.common.math.IntMath.binomial(this.val$index.size(), this.val$size);
        }

        @Override // java.util.AbstractCollection
        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.val$index.keySet());
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 32).append("Sets.combinations(").append(strValueOf).append(", ").append(this.val$size).append(")").toString();
        }
    }

    static int hashCodeImpl(java.util.Set<?> s) {
        int hashCode = 0;
        java.util.Iterator<?> it = s.iterator();
        while (it.hasNext()) {
            java.lang.Object o = it.next();
            hashCode = ~(~(hashCode + (o != null ? o.hashCode() : 0)));
        }
        return hashCode;
    }

    static boolean equalsImpl(java.util.Set<?> s, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
        if (s == object) {
            return true;
        }
        if (!(object instanceof java.util.Set)) {
            return false;
        }
        java.util.Set<?> o = (java.util.Set) object;
        try {
            if (s.size() == o.size()) {
                if (s.containsAll(o)) {
                    return true;
                }
            }
            return false;
        } catch (java.lang.ClassCastException | java.lang.NullPointerException e) {
            return false;
        }
    }

    public static <E> java.util.NavigableSet<E> unmodifiableNavigableSet(java.util.NavigableSet<E> set) {
        if ((set instanceof com.google.common.collect.ImmutableCollection) || (set instanceof com.google.common.collect.Sets.UnmodifiableNavigableSet)) {
            return set;
        }
        return new com.google.common.collect.Sets.UnmodifiableNavigableSet(set);
    }

    static final class UnmodifiableNavigableSet<E> extends com.google.common.collect.ForwardingSortedSet<E> implements java.util.NavigableSet<E>, java.io.Serializable {
        private static final long serialVersionUID = 0;
        private final java.util.NavigableSet<E> delegate;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        private transient com.google.common.collect.Sets.UnmodifiableNavigableSet<E> descendingSet;
        private final java.util.SortedSet<E> unmodifiableDelegate;

        UnmodifiableNavigableSet(java.util.NavigableSet<E> delegate) {
            this.delegate = (java.util.NavigableSet) com.google.common.base.Preconditions.checkNotNull(delegate);
            this.unmodifiableDelegate = java.util.Collections.unmodifiableSortedSet(delegate);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingSortedSet, com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        public java.util.SortedSet<E> delegate() {
            return this.unmodifiableDelegate;
        }

        @Override // java.util.NavigableSet
        public E lower(E e) {
            return this.delegate.lower(e);
        }

        @Override // java.util.NavigableSet
        public E floor(E e) {
            return this.delegate.floor(e);
        }

        @Override // java.util.NavigableSet
        public E ceiling(E e) {
            return this.delegate.ceiling(e);
        }

        @Override // java.util.NavigableSet
        public E higher(E e) {
            return this.delegate.higher(e);
        }

        @Override // java.util.NavigableSet
        public E pollFirst() {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // java.util.NavigableSet
        public E pollLast() {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // java.util.NavigableSet
        public java.util.NavigableSet<E> descendingSet() {
            com.google.common.collect.Sets.UnmodifiableNavigableSet<E> result = this.descendingSet;
            if (result == null) {
                com.google.common.collect.Sets.UnmodifiableNavigableSet<E> result2 = new com.google.common.collect.Sets.UnmodifiableNavigableSet<>(this.delegate.descendingSet());
                this.descendingSet = result2;
                result2.descendingSet = this;
                return result2;
            }
            return result;
        }

        @Override // java.util.NavigableSet
        public java.util.Iterator<E> descendingIterator() {
            return com.google.common.collect.Iterators.unmodifiableIterator(this.delegate.descendingIterator());
        }

        @Override // java.util.NavigableSet
        public java.util.NavigableSet<E> subSet(E fromElement, boolean fromInclusive, E toElement, boolean toInclusive) {
            return com.google.common.collect.Sets.unmodifiableNavigableSet(this.delegate.subSet(fromElement, fromInclusive, toElement, toInclusive));
        }

        @Override // java.util.NavigableSet
        public java.util.NavigableSet<E> headSet(E toElement, boolean inclusive) {
            return com.google.common.collect.Sets.unmodifiableNavigableSet(this.delegate.headSet(toElement, inclusive));
        }

        @Override // java.util.NavigableSet
        public java.util.NavigableSet<E> tailSet(E fromElement, boolean inclusive) {
            return com.google.common.collect.Sets.unmodifiableNavigableSet(this.delegate.tailSet(fromElement, inclusive));
        }
    }

    public static <E> java.util.NavigableSet<E> synchronizedNavigableSet(java.util.NavigableSet<E> navigableSet) {
        return com.google.common.collect.Synchronized.navigableSet(navigableSet);
    }

    static boolean removeAllImpl(java.util.Set<?> set, java.util.Iterator<?> iterator) {
        boolean changed = false;
        while (iterator.hasNext()) {
            changed |= set.remove(iterator.next());
        }
        return changed;
    }

    static boolean removeAllImpl(java.util.Set<?> set, java.util.Collection<?> collection) {
        com.google.common.base.Preconditions.checkNotNull(collection);
        if (collection instanceof com.google.common.collect.Multiset) {
            collection = ((com.google.common.collect.Multiset) collection).elementSet();
        }
        if ((collection instanceof java.util.Set) && collection.size() > set.size()) {
            return com.google.common.collect.Iterators.removeAll(set.iterator(), collection);
        }
        return removeAllImpl(set, collection.iterator());
    }

    static class DescendingSet<E> extends com.google.common.collect.ForwardingNavigableSet<E> {
        private final java.util.NavigableSet<E> forward;

        DescendingSet(java.util.NavigableSet<E> forward) {
            this.forward = forward;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingNavigableSet, com.google.common.collect.ForwardingSortedSet, com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        public java.util.NavigableSet<E> delegate() {
            return this.forward;
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public E lower(E e) {
            return this.forward.higher(e);
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public E floor(E e) {
            return this.forward.ceiling(e);
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public E ceiling(E e) {
            return this.forward.floor(e);
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public E higher(E e) {
            return this.forward.lower(e);
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public E pollFirst() {
            return this.forward.pollLast();
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public E pollLast() {
            return this.forward.pollFirst();
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public java.util.NavigableSet<E> descendingSet() {
            return this.forward;
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public java.util.Iterator<E> descendingIterator() {
            return this.forward.iterator();
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public java.util.NavigableSet<E> subSet(E fromElement, boolean fromInclusive, E toElement, boolean toInclusive) {
            return this.forward.subSet(toElement, toInclusive, fromElement, fromInclusive).descendingSet();
        }

        @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
        public java.util.SortedSet<E> subSet(E fromElement, E toElement) {
            return standardSubSet(fromElement, toElement);
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public java.util.NavigableSet<E> headSet(E toElement, boolean inclusive) {
            return this.forward.tailSet(toElement, inclusive).descendingSet();
        }

        @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
        public java.util.SortedSet<E> headSet(E toElement) {
            return standardHeadSet(toElement);
        }

        @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
        public java.util.NavigableSet<E> tailSet(E fromElement, boolean inclusive) {
            return this.forward.headSet(fromElement, inclusive).descendingSet();
        }

        @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
        public java.util.SortedSet<E> tailSet(E fromElement) {
            return standardTailSet(fromElement);
        }

        @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
        public java.util.Comparator<? super E> comparator() {
            java.util.Comparator<? super E> forwardComparator = this.forward.comparator();
            if (forwardComparator == null) {
                return com.google.common.collect.Ordering.natural().reverse();
            }
            return reverse(forwardComparator);
        }

        private static <T> com.google.common.collect.Ordering<T> reverse(java.util.Comparator<T> forward) {
            return com.google.common.collect.Ordering.from(forward).reverse();
        }

        @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
        public E first() {
            return this.forward.last();
        }

        @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
        public E last() {
            return this.forward.first();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public java.util.Iterator<E> iterator() {
            return this.forward.descendingIterator();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public java.lang.Object[] toArray() {
            return standardToArray();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) standardToArray(tArr);
        }

        @Override // com.google.common.collect.ForwardingObject
        public java.lang.String toString() {
            return standardToString();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <K extends java.lang.Comparable<? super K>> java.util.NavigableSet<K> subSet(java.util.NavigableSet<K> navigableSet, com.google.common.collect.Range<K> range) {
        if (navigableSet.comparator() != null && navigableSet.comparator() != com.google.common.collect.Ordering.natural() && range.hasLowerBound() && range.hasUpperBound()) {
            com.google.common.base.Preconditions.checkArgument(navigableSet.comparator().compare(range.lowerEndpoint(), range.upperEndpoint()) <= 0, "set is using a custom comparator which is inconsistent with the natural ordering.");
        }
        if (range.hasLowerBound() && range.hasUpperBound()) {
            return navigableSet.subSet(range.lowerEndpoint(), range.lowerBoundType() == com.google.common.collect.BoundType.CLOSED, range.upperEndpoint(), range.upperBoundType() == com.google.common.collect.BoundType.CLOSED);
        }
        if (range.hasLowerBound()) {
            return navigableSet.tailSet(range.lowerEndpoint(), range.lowerBoundType() == com.google.common.collect.BoundType.CLOSED);
        }
        if (range.hasUpperBound()) {
            return navigableSet.headSet(range.upperEndpoint(), range.upperBoundType() == com.google.common.collect.BoundType.CLOSED);
        }
        return (java.util.NavigableSet) com.google.common.base.Preconditions.checkNotNull(navigableSet);
    }
}
