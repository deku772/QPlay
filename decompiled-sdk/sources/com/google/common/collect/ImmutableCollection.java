package com.google.common.collect;

@com.google.errorprone.annotations.DoNotMock("Use ImmutableList.of or another implementation")
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class ImmutableCollection<E> extends java.util.AbstractCollection<E> implements java.io.Serializable {
    private static final java.lang.Object[] EMPTY_ARRAY = new java.lang.Object[0];

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public abstract boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj);

    abstract boolean isPartialView();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.SortedIterable
    public abstract com.google.common.collect.UnmodifiableIterator<E> iterator();

    ImmutableCollection() {
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final java.lang.Object[] toArray() {
        return toArray(EMPTY_ARRAY);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        com.google.common.base.Preconditions.checkNotNull(tArr);
        int size = size();
        if (tArr.length < size) {
            java.lang.Object[] objArrInternalArray = internalArray();
            if (objArrInternalArray != null) {
                return (T[]) com.google.common.collect.Platform.copy(objArrInternalArray, internalArrayStart(), internalArrayEnd(), tArr);
            }
            tArr = (T[]) com.google.common.collect.ObjectArrays.newArray(tArr, size);
        } else if (tArr.length > size) {
            tArr[size] = null;
        }
        copyIntoArray(tArr, 0);
        return tArr;
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    java.lang.Object[] internalArray() {
        return null;
    }

    int internalArrayStart() {
        throw new java.lang.UnsupportedOperationException();
    }

    int internalArrayEnd() {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @java.lang.Deprecated
    public final boolean add(E e) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @java.lang.Deprecated
    public final boolean remove(java.lang.Object object) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @java.lang.Deprecated
    public final boolean addAll(java.util.Collection<? extends E> newElements) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @java.lang.Deprecated
    public final boolean removeAll(java.util.Collection<?> oldElements) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @java.lang.Deprecated
    public final boolean retainAll(java.util.Collection<?> elementsToKeep) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @java.lang.Deprecated
    public final void clear() {
        throw new java.lang.UnsupportedOperationException();
    }

    public com.google.common.collect.ImmutableList<E> asList() {
        return isEmpty() ? com.google.common.collect.ImmutableList.of() : com.google.common.collect.ImmutableList.asImmutableList(toArray());
    }

    int copyIntoArray(java.lang.Object[] dst, int offset) {
        com.google.common.collect.UnmodifiableIterator<E> it = iterator();
        while (it.hasNext()) {
            E e = it.next();
            dst[offset] = e;
            offset++;
        }
        return offset;
    }

    java.lang.Object writeReplace() {
        return new com.google.common.collect.ImmutableList.SerializedForm(toArray());
    }

    @com.google.errorprone.annotations.DoNotMock
    public static abstract class Builder<E> {
        static final int DEFAULT_INITIAL_CAPACITY = 4;

        public abstract com.google.common.collect.ImmutableCollection.Builder<E> add(E e);

        public abstract com.google.common.collect.ImmutableCollection<E> build();

        static int expandedCapacity(int oldCapacity, int minCapacity) {
            if (minCapacity < 0) {
                throw new java.lang.AssertionError("cannot store more than MAX_VALUE elements");
            }
            int newCapacity = (oldCapacity >> 1) + oldCapacity + 1;
            if (newCapacity < minCapacity) {
                newCapacity = java.lang.Integer.highestOneBit(minCapacity - 1) << 1;
            }
            if (newCapacity < 0) {
                return Integer.MAX_VALUE;
            }
            return newCapacity;
        }

        Builder() {
        }

        public com.google.common.collect.ImmutableCollection.Builder<E> add(E... elements) {
            for (E element : elements) {
                add((com.google.common.collect.ImmutableCollection.Builder<E>) element);
            }
            return this;
        }

        public com.google.common.collect.ImmutableCollection.Builder<E> addAll(java.lang.Iterable<? extends E> elements) {
            for (E element : elements) {
                add((com.google.common.collect.ImmutableCollection.Builder<E>) element);
            }
            return this;
        }

        public com.google.common.collect.ImmutableCollection.Builder<E> addAll(java.util.Iterator<? extends E> elements) {
            while (elements.hasNext()) {
                add((com.google.common.collect.ImmutableCollection.Builder<E>) elements.next());
            }
            return this;
        }
    }

    static abstract class ArrayBasedBuilder<E> extends com.google.common.collect.ImmutableCollection.Builder<E> {
        java.lang.Object[] contents;
        boolean forceCopy;
        int size;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.ImmutableCollection.Builder
        public /* bridge */ /* synthetic */ com.google.common.collect.ImmutableCollection.Builder add(java.lang.Object obj) {
            return add((com.google.common.collect.ImmutableCollection.ArrayBasedBuilder<E>) obj);
        }

        ArrayBasedBuilder(int initialCapacity) {
            com.google.common.collect.CollectPreconditions.checkNonnegative(initialCapacity, "initialCapacity");
            this.contents = new java.lang.Object[initialCapacity];
            this.size = 0;
        }

        private void getReadyToExpandTo(int minCapacity) {
            java.lang.Object[] objArr = this.contents;
            if (objArr.length < minCapacity) {
                this.contents = java.util.Arrays.copyOf(objArr, expandedCapacity(objArr.length, minCapacity));
                this.forceCopy = false;
            } else if (this.forceCopy) {
                this.contents = (java.lang.Object[]) objArr.clone();
                this.forceCopy = false;
            }
        }

        @Override // com.google.common.collect.ImmutableCollection.Builder
        public com.google.common.collect.ImmutableCollection.ArrayBasedBuilder<E> add(E element) {
            com.google.common.base.Preconditions.checkNotNull(element);
            getReadyToExpandTo(this.size + 1);
            java.lang.Object[] objArr = this.contents;
            int i = this.size;
            this.size = i + 1;
            objArr[i] = element;
            return this;
        }

        @Override // com.google.common.collect.ImmutableCollection.Builder
        public com.google.common.collect.ImmutableCollection.Builder<E> add(E... elements) {
            com.google.common.collect.ObjectArrays.checkElementsNotNull(elements);
            getReadyToExpandTo(this.size + elements.length);
            java.lang.System.arraycopy(elements, 0, this.contents, this.size, elements.length);
            this.size += elements.length;
            return this;
        }

        @Override // com.google.common.collect.ImmutableCollection.Builder
        public com.google.common.collect.ImmutableCollection.Builder<E> addAll(java.lang.Iterable<? extends E> elements) {
            if (elements instanceof java.util.Collection) {
                java.util.Collection<?> collection = (java.util.Collection) elements;
                getReadyToExpandTo(this.size + collection.size());
                if (collection instanceof com.google.common.collect.ImmutableCollection) {
                    com.google.common.collect.ImmutableCollection<?> immutableCollection = (com.google.common.collect.ImmutableCollection) collection;
                    this.size = immutableCollection.copyIntoArray(this.contents, this.size);
                    return this;
                }
            }
            super.addAll(elements);
            return this;
        }
    }
}
