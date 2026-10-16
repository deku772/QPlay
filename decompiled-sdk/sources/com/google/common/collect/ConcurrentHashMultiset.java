package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class ConcurrentHashMultiset<E> extends com.google.common.collect.AbstractMultiset<E> implements java.io.Serializable {
    private static final long serialVersionUID = 1;
    private final transient java.util.concurrent.ConcurrentMap<E, java.util.concurrent.atomic.AtomicInteger> countMap;

    @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public /* bridge */ /* synthetic */ boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public /* bridge */ /* synthetic */ java.util.Set elementSet() {
        return super.elementSet();
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public /* bridge */ /* synthetic */ java.util.Set entrySet() {
        return super.entrySet();
    }

    private static class FieldSettersHolder {
        static final com.google.common.collect.Serialization.FieldSetter<com.google.common.collect.ConcurrentHashMultiset> COUNT_MAP_FIELD_SETTER = com.google.common.collect.Serialization.getFieldSetter(com.google.common.collect.ConcurrentHashMultiset.class, "countMap");

        private FieldSettersHolder() {
        }
    }

    public static <E> com.google.common.collect.ConcurrentHashMultiset<E> create() {
        return new com.google.common.collect.ConcurrentHashMultiset<>(new java.util.concurrent.ConcurrentHashMap());
    }

    public static <E> com.google.common.collect.ConcurrentHashMultiset<E> create(java.lang.Iterable<? extends E> elements) {
        com.google.common.collect.ConcurrentHashMultiset<E> multiset = create();
        com.google.common.collect.Iterables.addAll(multiset, elements);
        return multiset;
    }

    public static <E> com.google.common.collect.ConcurrentHashMultiset<E> create(java.util.concurrent.ConcurrentMap<E, java.util.concurrent.atomic.AtomicInteger> countMap) {
        return new com.google.common.collect.ConcurrentHashMultiset<>(countMap);
    }

    ConcurrentHashMultiset(java.util.concurrent.ConcurrentMap<E, java.util.concurrent.atomic.AtomicInteger> countMap) {
        com.google.common.base.Preconditions.checkArgument(countMap.isEmpty(), "the backing map (%s) must be empty", countMap);
        this.countMap = countMap;
    }

    @Override // com.google.common.collect.Multiset
    public int count(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object element) {
        java.util.concurrent.atomic.AtomicInteger existingCounter = (java.util.concurrent.atomic.AtomicInteger) com.google.common.collect.Maps.safeGet(this.countMap, element);
        if (existingCounter == null) {
            return 0;
        }
        return existingCounter.get();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public int size() {
        long sum = 0;
        for (java.util.concurrent.atomic.AtomicInteger value : this.countMap.values()) {
            sum += value.get();
        }
        return com.google.common.primitives.Ints.saturatedCast(sum);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public java.lang.Object[] toArray() {
        return snapshot().toArray();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) snapshot().toArray(tArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private java.util.List<E> snapshot() {
        java.util.ArrayList arrayListNewArrayListWithExpectedSize = com.google.common.collect.Lists.newArrayListWithExpectedSize(size());
        for (com.google.common.collect.Multiset.Entry entry : entrySet()) {
            java.lang.Object element = entry.getElement();
            for (int count = entry.getCount(); count > 0; count--) {
                arrayListNewArrayListWithExpectedSize.add(element);
            }
        }
        return arrayListNewArrayListWithExpectedSize;
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public int add(E element, int occurrences) {
        java.util.concurrent.atomic.AtomicInteger existingCounter;
        int oldValue;
        java.util.concurrent.atomic.AtomicInteger newCounter;
        int newValue;
        com.google.common.base.Preconditions.checkNotNull(element);
        if (occurrences == 0) {
            return count(element);
        }
        com.google.common.collect.CollectPreconditions.checkPositive(occurrences, "occurences");
        do {
            existingCounter = (java.util.concurrent.atomic.AtomicInteger) com.google.common.collect.Maps.safeGet(this.countMap, element);
            if (existingCounter == null && (existingCounter = this.countMap.putIfAbsent(element, new java.util.concurrent.atomic.AtomicInteger(occurrences))) == null) {
                return 0;
            }
            do {
                oldValue = existingCounter.get();
                if (oldValue != 0) {
                    try {
                        newValue = com.google.common.math.IntMath.checkedAdd(oldValue, occurrences);
                    } catch (java.lang.ArithmeticException e) {
                        throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(65).append("Overflow adding ").append(occurrences).append(" occurrences to a count of ").append(oldValue).toString());
                    }
                } else {
                    newCounter = new java.util.concurrent.atomic.AtomicInteger(occurrences);
                    if (this.countMap.putIfAbsent(element, newCounter) == null) {
                        break;
                    }
                }
            } while (!existingCounter.compareAndSet(oldValue, newValue));
            return oldValue;
        } while (!this.countMap.replace(element, existingCounter, newCounter));
        return 0;
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public int remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object element, int occurrences) {
        int oldValue;
        int newValue;
        if (occurrences == 0) {
            return count(element);
        }
        com.google.common.collect.CollectPreconditions.checkPositive(occurrences, "occurences");
        java.util.concurrent.atomic.AtomicInteger existingCounter = (java.util.concurrent.atomic.AtomicInteger) com.google.common.collect.Maps.safeGet(this.countMap, element);
        if (existingCounter == null) {
            return 0;
        }
        do {
            oldValue = existingCounter.get();
            if (oldValue != 0) {
                newValue = java.lang.Math.max(0, oldValue - occurrences);
            } else {
                return 0;
            }
        } while (!existingCounter.compareAndSet(oldValue, newValue));
        if (newValue == 0) {
            this.countMap.remove(element, existingCounter);
        }
        return oldValue;
    }

    public boolean removeExactly(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object element, int occurrences) {
        int oldValue;
        int newValue;
        if (occurrences == 0) {
            return true;
        }
        com.google.common.collect.CollectPreconditions.checkPositive(occurrences, "occurences");
        java.util.concurrent.atomic.AtomicInteger existingCounter = (java.util.concurrent.atomic.AtomicInteger) com.google.common.collect.Maps.safeGet(this.countMap, element);
        if (existingCounter == null) {
            return false;
        }
        do {
            oldValue = existingCounter.get();
            if (oldValue < occurrences) {
                return false;
            }
            newValue = oldValue - occurrences;
        } while (!existingCounter.compareAndSet(oldValue, newValue));
        if (newValue == 0) {
            this.countMap.remove(element, existingCounter);
        }
        return true;
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public int setCount(E element, int count) {
        java.util.concurrent.atomic.AtomicInteger existingCounter;
        int oldValue;
        java.util.concurrent.atomic.AtomicInteger newCounter;
        com.google.common.base.Preconditions.checkNotNull(element);
        com.google.common.collect.CollectPreconditions.checkNonnegative(count, "count");
        do {
            existingCounter = (java.util.concurrent.atomic.AtomicInteger) com.google.common.collect.Maps.safeGet(this.countMap, element);
            if (existingCounter == null && (count == 0 || (existingCounter = this.countMap.putIfAbsent(element, new java.util.concurrent.atomic.AtomicInteger(count))) == null)) {
                return 0;
            }
            do {
                oldValue = existingCounter.get();
                if (oldValue == 0) {
                    if (count == 0) {
                        return 0;
                    }
                    newCounter = new java.util.concurrent.atomic.AtomicInteger(count);
                    if (this.countMap.putIfAbsent(element, newCounter) == null) {
                        break;
                    }
                }
            } while (!existingCounter.compareAndSet(oldValue, count));
            if (count == 0) {
                this.countMap.remove(element, existingCounter);
            }
            return oldValue;
        } while (!this.countMap.replace(element, existingCounter, newCounter));
        return 0;
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public boolean setCount(E element, int expectedOldCount, int newCount) {
        com.google.common.base.Preconditions.checkNotNull(element);
        com.google.common.collect.CollectPreconditions.checkNonnegative(expectedOldCount, "oldCount");
        com.google.common.collect.CollectPreconditions.checkNonnegative(newCount, "newCount");
        java.util.concurrent.atomic.AtomicInteger existingCounter = (java.util.concurrent.atomic.AtomicInteger) com.google.common.collect.Maps.safeGet(this.countMap, element);
        if (existingCounter == null) {
            if (expectedOldCount != 0) {
                return false;
            }
            return newCount == 0 || this.countMap.putIfAbsent(element, new java.util.concurrent.atomic.AtomicInteger(newCount)) == null;
        }
        int oldValue = existingCounter.get();
        if (oldValue == expectedOldCount) {
            if (oldValue == 0) {
                if (newCount == 0) {
                    this.countMap.remove(element, existingCounter);
                    return true;
                }
                java.util.concurrent.atomic.AtomicInteger newCounter = new java.util.concurrent.atomic.AtomicInteger(newCount);
                return this.countMap.putIfAbsent(element, newCounter) == null || this.countMap.replace(element, existingCounter, newCounter);
            }
            if (existingCounter.compareAndSet(oldValue, newCount)) {
                if (newCount == 0) {
                    this.countMap.remove(element, existingCounter);
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.collect.AbstractMultiset
    java.util.Set<E> createElementSet() {
        final java.util.Set<E> delegate = this.countMap.keySet();
        return new com.google.common.collect.ForwardingSet<E>(this) { // from class: com.google.common.collect.ConcurrentHashMultiset.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
            public java.util.Set<E> delegate() {
                return delegate;
            }

            @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
            public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
                return object != null && com.google.common.collect.Collections2.safeContains(delegate, object);
            }

            @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
            public boolean containsAll(java.util.Collection<?> collection) {
                return standardContainsAll(collection);
            }

            @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
            public boolean remove(java.lang.Object object) {
                return object != null && com.google.common.collect.Collections2.safeRemove(delegate, object);
            }

            @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
            public boolean removeAll(java.util.Collection<?> c) {
                return standardRemoveAll(c);
            }
        };
    }

    @Override // com.google.common.collect.AbstractMultiset
    java.util.Iterator<E> elementIterator() {
        throw new java.lang.AssertionError("should never be called");
    }

    @Override // com.google.common.collect.AbstractMultiset
    @java.lang.Deprecated
    public java.util.Set<com.google.common.collect.Multiset.Entry<E>> createEntrySet() {
        return new com.google.common.collect.ConcurrentHashMultiset.EntrySet();
    }

    @Override // com.google.common.collect.AbstractMultiset
    int distinctElements() {
        return this.countMap.size();
    }

    @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.countMap.isEmpty();
    }

    @Override // com.google.common.collect.AbstractMultiset
    java.util.Iterator<com.google.common.collect.Multiset.Entry<E>> entryIterator() {
        final java.util.Iterator<com.google.common.collect.Multiset.Entry<E>> readOnlyIterator = new com.google.common.collect.AbstractIterator<com.google.common.collect.Multiset.Entry<E>>() { // from class: com.google.common.collect.ConcurrentHashMultiset.2
            private final java.util.Iterator<java.util.Map.Entry<E, java.util.concurrent.atomic.AtomicInteger>> mapEntries;

            {
                this.mapEntries = com.google.common.collect.ConcurrentHashMultiset.this.countMap.entrySet().iterator();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.AbstractIterator
            public com.google.common.collect.Multiset.Entry<E> computeNext() {
                while (this.mapEntries.hasNext()) {
                    java.util.Map.Entry<E, java.util.concurrent.atomic.AtomicInteger> mapEntry = this.mapEntries.next();
                    int count = mapEntry.getValue().get();
                    if (count != 0) {
                        return com.google.common.collect.Multisets.immutableEntry(mapEntry.getKey(), count);
                    }
                }
                return endOfData();
            }
        };
        return new com.google.common.collect.ForwardingIterator<com.google.common.collect.Multiset.Entry<E>>() { // from class: com.google.common.collect.ConcurrentHashMultiset.3

            @org.checkerframework.checker.nullness.compatqual.NullableDecl
            private com.google.common.collect.Multiset.Entry<E> last;

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.ForwardingIterator, com.google.common.collect.ForwardingObject
            public java.util.Iterator<com.google.common.collect.Multiset.Entry<E>> delegate() {
                return readOnlyIterator;
            }

            @Override // com.google.common.collect.ForwardingIterator, java.util.Iterator
            public com.google.common.collect.Multiset.Entry<E> next() {
                com.google.common.collect.Multiset.Entry<E> entry = (com.google.common.collect.Multiset.Entry) super.next();
                this.last = entry;
                return entry;
            }

            @Override // com.google.common.collect.ForwardingIterator, java.util.Iterator
            public void remove() {
                com.google.common.collect.CollectPreconditions.checkRemove(this.last != null);
                com.google.common.collect.ConcurrentHashMultiset.this.setCount(this.last.getElement(), 0);
                this.last = null;
            }
        };
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.Multiset
    public java.util.Iterator<E> iterator() {
        return com.google.common.collect.Multisets.iteratorImpl(this);
    }

    @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.countMap.clear();
    }

    private class EntrySet extends com.google.common.collect.AbstractMultiset<E>.EntrySet {
        private EntrySet() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.AbstractMultiset.EntrySet, com.google.common.collect.Multisets.EntrySet
        public com.google.common.collect.ConcurrentHashMultiset<E> multiset() {
            return com.google.common.collect.ConcurrentHashMultiset.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public java.lang.Object[] toArray() {
            return snapshot().toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) snapshot().toArray(tArr);
        }

        private java.util.List<com.google.common.collect.Multiset.Entry<E>> snapshot() {
            java.util.List<com.google.common.collect.Multiset.Entry<E>> list = com.google.common.collect.Lists.newArrayListWithExpectedSize(size());
            com.google.common.collect.Iterators.addAll(list, iterator());
            return list;
        }
    }

    private void writeObject(java.io.ObjectOutputStream stream) throws java.io.IOException {
        stream.defaultWriteObject();
        stream.writeObject(this.countMap);
    }

    private void readObject(java.io.ObjectInputStream stream) throws java.lang.IllegalAccessException, java.lang.ClassNotFoundException, java.io.IOException, java.lang.IllegalArgumentException {
        stream.defaultReadObject();
        java.util.concurrent.ConcurrentMap<E, java.lang.Integer> deserializedCountMap = (java.util.concurrent.ConcurrentMap) stream.readObject();
        com.google.common.collect.ConcurrentHashMultiset.FieldSettersHolder.COUNT_MAP_FIELD_SETTER.set((com.google.common.collect.Serialization.FieldSetter<com.google.common.collect.ConcurrentHashMultiset>) this, (java.lang.Object) deserializedCountMap);
    }
}
