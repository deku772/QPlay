package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class ImmutableMultiset<E> extends com.google.common.collect.ImmutableMultisetGwtSerializationDependencies<E> implements com.google.common.collect.Multiset<E> {

    @com.google.errorprone.annotations.concurrent.LazyInit
    private transient com.google.common.collect.ImmutableList<E> asList;

    @com.google.errorprone.annotations.concurrent.LazyInit
    private transient com.google.common.collect.ImmutableSet<com.google.common.collect.Multiset.Entry<E>> entrySet;

    @Override // com.google.common.collect.Multiset
    public abstract com.google.common.collect.ImmutableSet<E> elementSet();

    abstract com.google.common.collect.Multiset.Entry<E> getEntry(int i);

    @Override // com.google.common.collect.ImmutableCollection
    abstract java.lang.Object writeReplace();

    public static <E> com.google.common.collect.ImmutableMultiset<E> of() {
        return com.google.common.collect.RegularImmutableMultiset.EMPTY;
    }

    public static <E> com.google.common.collect.ImmutableMultiset<E> of(E element) {
        return copyFromElements(element);
    }

    public static <E> com.google.common.collect.ImmutableMultiset<E> of(E e1, E e2) {
        return copyFromElements(e1, e2);
    }

    public static <E> com.google.common.collect.ImmutableMultiset<E> of(E e1, E e2, E e3) {
        return copyFromElements(e1, e2, e3);
    }

    public static <E> com.google.common.collect.ImmutableMultiset<E> of(E e1, E e2, E e3, E e4) {
        return copyFromElements(e1, e2, e3, e4);
    }

    public static <E> com.google.common.collect.ImmutableMultiset<E> of(E e1, E e2, E e3, E e4, E e5) {
        return copyFromElements(e1, e2, e3, e4, e5);
    }

    public static <E> com.google.common.collect.ImmutableMultiset<E> of(E e1, E e2, E e3, E e4, E e5, E e6, E... others) {
        return new com.google.common.collect.ImmutableMultiset.Builder().add((com.google.common.collect.ImmutableMultiset.Builder) e1).add((com.google.common.collect.ImmutableMultiset.Builder<E>) e2).add((com.google.common.collect.ImmutableMultiset.Builder<E>) e3).add((com.google.common.collect.ImmutableMultiset.Builder<E>) e4).add((com.google.common.collect.ImmutableMultiset.Builder<E>) e5).add((com.google.common.collect.ImmutableMultiset.Builder<E>) e6).add((java.lang.Object[]) others).build();
    }

    public static <E> com.google.common.collect.ImmutableMultiset<E> copyOf(E[] elements) {
        return copyFromElements(elements);
    }

    public static <E> com.google.common.collect.ImmutableMultiset<E> copyOf(java.lang.Iterable<? extends E> elements) {
        if (elements instanceof com.google.common.collect.ImmutableMultiset) {
            com.google.common.collect.ImmutableMultiset<E> result = (com.google.common.collect.ImmutableMultiset) elements;
            if (!result.isPartialView()) {
                return result;
            }
        }
        com.google.common.collect.ImmutableMultiset.Builder<E> builder = new com.google.common.collect.ImmutableMultiset.Builder<>(com.google.common.collect.Multisets.inferDistinctElements(elements));
        builder.addAll((java.lang.Iterable) elements);
        return builder.build();
    }

    public static <E> com.google.common.collect.ImmutableMultiset<E> copyOf(java.util.Iterator<? extends E> elements) {
        return new com.google.common.collect.ImmutableMultiset.Builder().addAll((java.util.Iterator) elements).build();
    }

    private static <E> com.google.common.collect.ImmutableMultiset<E> copyFromElements(E... elements) {
        return new com.google.common.collect.ImmutableMultiset.Builder().add((java.lang.Object[]) elements).build();
    }

    static <E> com.google.common.collect.ImmutableMultiset<E> copyFromEntries(java.util.Collection<? extends com.google.common.collect.Multiset.Entry<? extends E>> entries) {
        com.google.common.collect.ImmutableMultiset.Builder<E> builder = new com.google.common.collect.ImmutableMultiset.Builder<>(entries.size());
        for (com.google.common.collect.Multiset.Entry<? extends E> entry : entries) {
            builder.addCopies(entry.getElement(), entry.getCount());
        }
        return builder.build();
    }

    ImmutableMultiset() {
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.SortedIterable
    public com.google.common.collect.UnmodifiableIterator<E> iterator() {
        final java.util.Iterator<com.google.common.collect.Multiset.Entry<E>> entryIterator = entrySet().iterator();
        return new com.google.common.collect.UnmodifiableIterator<E>(this) { // from class: com.google.common.collect.ImmutableMultiset.1

            @org.checkerframework.checker.nullness.compatqual.NullableDecl
            E element;
            int remaining;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.remaining > 0 || entryIterator.hasNext();
            }

            @Override // java.util.Iterator
            public E next() {
                if (this.remaining <= 0) {
                    com.google.common.collect.Multiset.Entry<E> entry = (com.google.common.collect.Multiset.Entry) entryIterator.next();
                    this.element = entry.getElement();
                    this.remaining = entry.getCount();
                }
                this.remaining--;
                return this.element;
            }
        };
    }

    @Override // com.google.common.collect.ImmutableCollection
    public com.google.common.collect.ImmutableList<E> asList() {
        com.google.common.collect.ImmutableList<E> result = this.asList;
        if (result != null) {
            return result;
        }
        com.google.common.collect.ImmutableList<E> immutableListAsList = super.asList();
        this.asList = immutableListAsList;
        return immutableListAsList;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
        return count(object) > 0;
    }

    @Override // com.google.common.collect.Multiset
    @java.lang.Deprecated
    public final int add(E element, int occurrences) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Multiset
    @java.lang.Deprecated
    public final int remove(java.lang.Object element, int occurrences) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Multiset
    @java.lang.Deprecated
    public final int setCount(E element, int count) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Multiset
    @java.lang.Deprecated
    public final boolean setCount(E element, int oldCount, int newCount) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableCollection
    int copyIntoArray(java.lang.Object[] dst, int offset) {
        com.google.common.collect.UnmodifiableIterator<com.google.common.collect.Multiset.Entry<E>> it = entrySet().iterator();
        while (it.hasNext()) {
            com.google.common.collect.Multiset.Entry<E> entry = it.next();
            java.util.Arrays.fill(dst, offset, entry.getCount() + offset, entry.getElement());
            offset += entry.getCount();
        }
        return offset;
    }

    @Override // java.util.Collection, com.google.common.collect.Multiset
    public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
        return com.google.common.collect.Multisets.equalsImpl(this, object);
    }

    @Override // java.util.Collection, com.google.common.collect.Multiset
    public int hashCode() {
        return com.google.common.collect.Sets.hashCodeImpl(entrySet());
    }

    @Override // java.util.AbstractCollection, com.google.common.collect.Multiset
    public java.lang.String toString() {
        return entrySet().toString();
    }

    @Override // com.google.common.collect.Multiset
    public com.google.common.collect.ImmutableSet<com.google.common.collect.Multiset.Entry<E>> entrySet() {
        com.google.common.collect.ImmutableSet<com.google.common.collect.Multiset.Entry<E>> es = this.entrySet;
        if (es != null) {
            return es;
        }
        com.google.common.collect.ImmutableSet<com.google.common.collect.Multiset.Entry<E>> immutableSetCreateEntrySet = createEntrySet();
        this.entrySet = immutableSetCreateEntrySet;
        return immutableSetCreateEntrySet;
    }

    private com.google.common.collect.ImmutableSet<com.google.common.collect.Multiset.Entry<E>> createEntrySet() {
        return isEmpty() ? com.google.common.collect.ImmutableSet.of() : new com.google.common.collect.ImmutableMultiset.EntrySet();
    }

    private final class EntrySet extends com.google.common.collect.IndexedImmutableSet<com.google.common.collect.Multiset.Entry<E>> {
        private static final long serialVersionUID = 0;

        private EntrySet() {
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return com.google.common.collect.ImmutableMultiset.this.isPartialView();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.IndexedImmutableSet
        public com.google.common.collect.Multiset.Entry<E> get(int index) {
            return com.google.common.collect.ImmutableMultiset.this.getEntry(index);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return com.google.common.collect.ImmutableMultiset.this.elementSet().size();
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(java.lang.Object o) {
            if (!(o instanceof com.google.common.collect.Multiset.Entry)) {
                return false;
            }
            com.google.common.collect.Multiset.Entry<?> entry = (com.google.common.collect.Multiset.Entry) o;
            if (entry.getCount() <= 0) {
                return false;
            }
            int count = com.google.common.collect.ImmutableMultiset.this.count(entry.getElement());
            return count == entry.getCount();
        }

        @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return com.google.common.collect.ImmutableMultiset.this.hashCode();
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        java.lang.Object writeReplace() {
            return new com.google.common.collect.ImmutableMultiset.EntrySetSerializedForm(com.google.common.collect.ImmutableMultiset.this);
        }
    }

    static class EntrySetSerializedForm<E> implements java.io.Serializable {
        final com.google.common.collect.ImmutableMultiset<E> multiset;

        EntrySetSerializedForm(com.google.common.collect.ImmutableMultiset<E> multiset) {
            this.multiset = multiset;
        }

        java.lang.Object readResolve() {
            return this.multiset.entrySet();
        }
    }

    public static <E> com.google.common.collect.ImmutableMultiset.Builder<E> builder() {
        return new com.google.common.collect.ImmutableMultiset.Builder<>();
    }

    public static class Builder<E> extends com.google.common.collect.ImmutableCollection.Builder<E> {
        boolean buildInvoked;
        com.google.common.collect.ObjectCountHashMap<E> contents;
        boolean isLinkedHash;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableCollection.Builder
        public /* bridge */ /* synthetic */ com.google.common.collect.ImmutableCollection.Builder add(java.lang.Object obj) {
            return add((com.google.common.collect.ImmutableMultiset.Builder<E>) obj);
        }

        public Builder() {
            this(4);
        }

        Builder(int estimatedDistinct) {
            this.buildInvoked = false;
            this.isLinkedHash = false;
            this.contents = com.google.common.collect.ObjectCountHashMap.createWithExpectedSize(estimatedDistinct);
        }

        Builder(boolean forSubtype) {
            this.buildInvoked = false;
            this.isLinkedHash = false;
            this.contents = null;
        }

        @Override // com.google.common.collect.ImmutableCollection.Builder
        public com.google.common.collect.ImmutableMultiset.Builder<E> add(E element) {
            return addCopies(element, 1);
        }

        @Override // com.google.common.collect.ImmutableCollection.Builder
        public com.google.common.collect.ImmutableMultiset.Builder<E> add(E... elements) {
            super.add((java.lang.Object[]) elements);
            return this;
        }

        public com.google.common.collect.ImmutableMultiset.Builder<E> addCopies(E element, int occurrences) {
            if (occurrences == 0) {
                return this;
            }
            if (this.buildInvoked) {
                this.contents = new com.google.common.collect.ObjectCountHashMap<>(this.contents);
                this.isLinkedHash = false;
            }
            this.buildInvoked = false;
            com.google.common.base.Preconditions.checkNotNull(element);
            com.google.common.collect.ObjectCountHashMap<E> objectCountHashMap = this.contents;
            objectCountHashMap.put(element, objectCountHashMap.get(element) + occurrences);
            return this;
        }

        public com.google.common.collect.ImmutableMultiset.Builder<E> setCount(E e, int i) {
            if (i == 0 && !this.isLinkedHash) {
                this.contents = new com.google.common.collect.ObjectCountLinkedHashMap(this.contents);
                this.isLinkedHash = true;
            } else if (this.buildInvoked) {
                this.contents = new com.google.common.collect.ObjectCountHashMap<>(this.contents);
                this.isLinkedHash = false;
            }
            this.buildInvoked = false;
            com.google.common.base.Preconditions.checkNotNull(e);
            if (i == 0) {
                this.contents.remove(e);
            } else {
                this.contents.put(com.google.common.base.Preconditions.checkNotNull(e), i);
            }
            return this;
        }

        @Override // com.google.common.collect.ImmutableCollection.Builder
        public com.google.common.collect.ImmutableMultiset.Builder<E> addAll(java.lang.Iterable<? extends E> elements) {
            if (elements instanceof com.google.common.collect.Multiset) {
                com.google.common.collect.Multiset<? extends E> multiset = com.google.common.collect.Multisets.cast(elements);
                com.google.common.collect.ObjectCountHashMap<? extends E> backingMap = tryGetMap(multiset);
                if (backingMap != null) {
                    com.google.common.collect.ObjectCountHashMap<E> objectCountHashMap = this.contents;
                    objectCountHashMap.ensureCapacity(java.lang.Math.max(objectCountHashMap.size(), backingMap.size()));
                    for (int i = backingMap.firstIndex(); i >= 0; i = backingMap.nextIndex(i)) {
                        addCopies(backingMap.getKey(i), backingMap.getValue(i));
                    }
                } else {
                    java.util.Set<? extends com.google.common.collect.Multiset.Entry<? extends E>> entries = multiset.entrySet();
                    com.google.common.collect.ObjectCountHashMap<E> objectCountHashMap2 = this.contents;
                    objectCountHashMap2.ensureCapacity(java.lang.Math.max(objectCountHashMap2.size(), entries.size()));
                    for (com.google.common.collect.Multiset.Entry<E> entry : multiset.entrySet()) {
                        addCopies(entry.getElement(), entry.getCount());
                    }
                }
            } else {
                super.addAll((java.lang.Iterable) elements);
            }
            return this;
        }

        @Override // com.google.common.collect.ImmutableCollection.Builder
        public com.google.common.collect.ImmutableMultiset.Builder<E> addAll(java.util.Iterator<? extends E> elements) {
            super.addAll((java.util.Iterator) elements);
            return this;
        }

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        static <T> com.google.common.collect.ObjectCountHashMap<T> tryGetMap(java.lang.Iterable<T> iterable) {
            if (iterable instanceof com.google.common.collect.RegularImmutableMultiset) {
                return ((com.google.common.collect.RegularImmutableMultiset) iterable).contents;
            }
            if (iterable instanceof com.google.common.collect.AbstractMapBasedMultiset) {
                return ((com.google.common.collect.AbstractMapBasedMultiset) iterable).backingMap;
            }
            return null;
        }

        @Override // com.google.common.collect.ImmutableCollection.Builder
        public com.google.common.collect.ImmutableMultiset<E> build() {
            if (this.contents.size() == 0) {
                return com.google.common.collect.ImmutableMultiset.of();
            }
            if (this.isLinkedHash) {
                this.contents = new com.google.common.collect.ObjectCountHashMap<>(this.contents);
                this.isLinkedHash = false;
            }
            this.buildInvoked = true;
            return new com.google.common.collect.RegularImmutableMultiset(this.contents);
        }
    }
}
