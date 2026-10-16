package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class MinMaxPriorityQueue<E> extends java.util.AbstractQueue<E> {
    private static final int DEFAULT_CAPACITY = 11;
    private static final int EVEN_POWERS_OF_TWO = 1431655765;
    private static final int ODD_POWERS_OF_TWO = -1431655766;
    private final com.google.common.collect.MinMaxPriorityQueue<E>.Heap maxHeap;
    final int maximumSize;
    private final com.google.common.collect.MinMaxPriorityQueue<E>.Heap minHeap;
    private int modCount;
    private java.lang.Object[] queue;
    private int size;

    public static <E extends java.lang.Comparable<E>> com.google.common.collect.MinMaxPriorityQueue<E> create() {
        return new com.google.common.collect.MinMaxPriorityQueue.Builder(com.google.common.collect.Ordering.natural()).create();
    }

    public static <E extends java.lang.Comparable<E>> com.google.common.collect.MinMaxPriorityQueue<E> create(java.lang.Iterable<? extends E> initialContents) {
        return new com.google.common.collect.MinMaxPriorityQueue.Builder(com.google.common.collect.Ordering.natural()).create(initialContents);
    }

    public static <B> com.google.common.collect.MinMaxPriorityQueue.Builder<B> orderedBy(java.util.Comparator<B> comparator) {
        return new com.google.common.collect.MinMaxPriorityQueue.Builder<>(comparator);
    }

    public static com.google.common.collect.MinMaxPriorityQueue.Builder<java.lang.Comparable> expectedSize(int expectedSize) {
        return new com.google.common.collect.MinMaxPriorityQueue.Builder(com.google.common.collect.Ordering.natural()).expectedSize(expectedSize);
    }

    public static com.google.common.collect.MinMaxPriorityQueue.Builder<java.lang.Comparable> maximumSize(int maximumSize) {
        return new com.google.common.collect.MinMaxPriorityQueue.Builder(com.google.common.collect.Ordering.natural()).maximumSize(maximumSize);
    }

    public static final class Builder<B> {
        private static final int UNSET_EXPECTED_SIZE = -1;
        private final java.util.Comparator<B> comparator;
        private int expectedSize;
        private int maximumSize;

        private Builder(java.util.Comparator<B> comparator) {
            this.expectedSize = -1;
            this.maximumSize = Integer.MAX_VALUE;
            this.comparator = (java.util.Comparator) com.google.common.base.Preconditions.checkNotNull(comparator);
        }

        public com.google.common.collect.MinMaxPriorityQueue.Builder<B> expectedSize(int expectedSize) {
            com.google.common.base.Preconditions.checkArgument(expectedSize >= 0);
            this.expectedSize = expectedSize;
            return this;
        }

        public com.google.common.collect.MinMaxPriorityQueue.Builder<B> maximumSize(int maximumSize) {
            com.google.common.base.Preconditions.checkArgument(maximumSize > 0);
            this.maximumSize = maximumSize;
            return this;
        }

        public <T extends B> com.google.common.collect.MinMaxPriorityQueue<T> create() {
            return create(java.util.Collections.emptySet());
        }

        public <T extends B> com.google.common.collect.MinMaxPriorityQueue<T> create(java.lang.Iterable<? extends T> initialContents) {
            com.google.common.collect.MinMaxPriorityQueue<T> queue = new com.google.common.collect.MinMaxPriorityQueue<>(this, com.google.common.collect.MinMaxPriorityQueue.initialQueueSize(this.expectedSize, this.maximumSize, initialContents));
            for (T element : initialContents) {
                queue.offer(element);
            }
            return queue;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public <T extends B> com.google.common.collect.Ordering<T> ordering() {
            return com.google.common.collect.Ordering.from(this.comparator);
        }
    }

    private MinMaxPriorityQueue(com.google.common.collect.MinMaxPriorityQueue.Builder<? super E> builder, int queueSize) {
        com.google.common.collect.Ordering<E> ordering = builder.ordering();
        com.google.common.collect.MinMaxPriorityQueue<E>.Heap heap = new com.google.common.collect.MinMaxPriorityQueue.Heap(ordering);
        this.minHeap = heap;
        com.google.common.collect.MinMaxPriorityQueue<E>.Heap heap2 = new com.google.common.collect.MinMaxPriorityQueue.Heap(ordering.reverse());
        this.maxHeap = heap2;
        heap.otherHeap = heap2;
        heap2.otherHeap = heap;
        this.maximumSize = ((com.google.common.collect.MinMaxPriorityQueue.Builder) builder).maximumSize;
        this.queue = new java.lang.Object[queueSize];
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.size;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue
    public boolean add(E element) {
        offer(element);
        return true;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public boolean addAll(java.util.Collection<? extends E> newElements) {
        boolean modified = false;
        for (E element : newElements) {
            offer(element);
            modified = true;
        }
        return modified;
    }

    @Override // java.util.Queue
    public boolean offer(E element) {
        com.google.common.base.Preconditions.checkNotNull(element);
        this.modCount++;
        int insertIndex = this.size;
        this.size = insertIndex + 1;
        growIfNeeded();
        heapForIndex(insertIndex).bubbleUp(insertIndex, element);
        return this.size <= this.maximumSize || pollLast() != element;
    }

    @Override // java.util.Queue
    public E poll() {
        if (isEmpty()) {
            return null;
        }
        return removeAndGet(0);
    }

    E elementData(int i) {
        return (E) this.queue[i];
    }

    @Override // java.util.Queue
    public E peek() {
        if (isEmpty()) {
            return null;
        }
        return elementData(0);
    }

    private int getMaxElementIndex() {
        int i = this.size;
        if (i != 1) {
            return (i == 2 || this.maxHeap.compareElements(1, 2) <= 0) ? 1 : 2;
        }
        return 0;
    }

    public E pollFirst() {
        return poll();
    }

    public E removeFirst() {
        return remove();
    }

    public E peekFirst() {
        return peek();
    }

    public E pollLast() {
        if (isEmpty()) {
            return null;
        }
        return removeAndGet(getMaxElementIndex());
    }

    public E removeLast() {
        if (isEmpty()) {
            throw new java.util.NoSuchElementException();
        }
        return removeAndGet(getMaxElementIndex());
    }

    public E peekLast() {
        if (isEmpty()) {
            return null;
        }
        return elementData(getMaxElementIndex());
    }

    com.google.common.collect.MinMaxPriorityQueue.MoveDesc<E> removeAt(int index) {
        com.google.common.base.Preconditions.checkPositionIndex(index, this.size);
        this.modCount++;
        int i = this.size - 1;
        this.size = i;
        if (i == index) {
            this.queue[i] = null;
            return null;
        }
        E actualLastElement = elementData(i);
        int lastElementAt = heapForIndex(this.size).swapWithConceptuallyLastElement(actualLastElement);
        if (lastElementAt == index) {
            this.queue[this.size] = null;
            return null;
        }
        E toTrickle = elementData(this.size);
        this.queue[this.size] = null;
        com.google.common.collect.MinMaxPriorityQueue.MoveDesc<E> changes = fillHole(index, toTrickle);
        if (lastElementAt < index) {
            if (changes == null) {
                return new com.google.common.collect.MinMaxPriorityQueue.MoveDesc<>(actualLastElement, toTrickle);
            }
            return new com.google.common.collect.MinMaxPriorityQueue.MoveDesc<>(actualLastElement, changes.replaced);
        }
        return changes;
    }

    private com.google.common.collect.MinMaxPriorityQueue.MoveDesc<E> fillHole(int index, E toTrickle) {
        com.google.common.collect.MinMaxPriorityQueue<E>.Heap heap = heapForIndex(index);
        int vacated = heap.fillHoleAt(index);
        int bubbledTo = heap.bubbleUpAlternatingLevels(vacated, toTrickle);
        if (bubbledTo == vacated) {
            return heap.tryCrossOverAndBubbleUp(index, vacated, toTrickle);
        }
        if (bubbledTo < index) {
            return new com.google.common.collect.MinMaxPriorityQueue.MoveDesc<>(toTrickle, elementData(index));
        }
        return null;
    }

    static class MoveDesc<E> {
        final E replaced;
        final E toTrickle;

        MoveDesc(E toTrickle, E replaced) {
            this.toTrickle = toTrickle;
            this.replaced = replaced;
        }
    }

    private E removeAndGet(int index) {
        E value = elementData(index);
        removeAt(index);
        return value;
    }

    private com.google.common.collect.MinMaxPriorityQueue<E>.Heap heapForIndex(int i) {
        return isEvenLevel(i) ? this.minHeap : this.maxHeap;
    }

    static boolean isEvenLevel(int index) {
        int oneBased = ~(~(index + 1));
        com.google.common.base.Preconditions.checkState(oneBased > 0, "negative index");
        return (EVEN_POWERS_OF_TWO & oneBased) > (ODD_POWERS_OF_TWO & oneBased);
    }

    boolean isIntact() {
        for (int i = 1; i < this.size; i++) {
            if (!heapForIndex(i).verifyIndex(i)) {
                return false;
            }
        }
        return true;
    }

    private class Heap {
        final com.google.common.collect.Ordering<E> ordering;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        com.google.common.collect.MinMaxPriorityQueue<E>.Heap otherHeap;

        Heap(com.google.common.collect.Ordering<E> ordering) {
            this.ordering = ordering;
        }

        int compareElements(int i, int i2) {
            return this.ordering.compare(com.google.common.collect.MinMaxPriorityQueue.this.elementData(i), com.google.common.collect.MinMaxPriorityQueue.this.elementData(i2));
        }

        com.google.common.collect.MinMaxPriorityQueue.MoveDesc<E> tryCrossOverAndBubbleUp(int removeIndex, int vacated, E toTrickle) {
            java.lang.Object objElementData;
            int crossOver = crossOver(vacated, toTrickle);
            if (crossOver == vacated) {
                return null;
            }
            if (crossOver < removeIndex) {
                objElementData = com.google.common.collect.MinMaxPriorityQueue.this.elementData(removeIndex);
            } else {
                objElementData = com.google.common.collect.MinMaxPriorityQueue.this.elementData(getParentIndex(removeIndex));
            }
            if (this.otherHeap.bubbleUpAlternatingLevels(crossOver, toTrickle) >= removeIndex) {
                return null;
            }
            return new com.google.common.collect.MinMaxPriorityQueue.MoveDesc<>(toTrickle, objElementData);
        }

        void bubbleUp(int index, E x) {
            com.google.common.collect.MinMaxPriorityQueue.Heap heap;
            int crossOver = crossOverUp(index, x);
            if (crossOver == index) {
                heap = this;
            } else {
                index = crossOver;
                heap = this.otherHeap;
            }
            heap.bubbleUpAlternatingLevels(index, x);
        }

        int bubbleUpAlternatingLevels(int i, E e) {
            while (i > 2) {
                int grandparentIndex = getGrandparentIndex(i);
                java.lang.Object objElementData = com.google.common.collect.MinMaxPriorityQueue.this.elementData(grandparentIndex);
                if (this.ordering.compare(objElementData, e) <= 0) {
                    break;
                }
                com.google.common.collect.MinMaxPriorityQueue.this.queue[i] = objElementData;
                i = grandparentIndex;
            }
            com.google.common.collect.MinMaxPriorityQueue.this.queue[i] = e;
            return i;
        }

        int findMin(int index, int len) {
            if (index >= com.google.common.collect.MinMaxPriorityQueue.this.size) {
                return -1;
            }
            com.google.common.base.Preconditions.checkState(index > 0);
            int limit = java.lang.Math.min(index, com.google.common.collect.MinMaxPriorityQueue.this.size - len) + len;
            int minIndex = index;
            for (int i = index + 1; i < limit; i++) {
                if (compareElements(i, minIndex) < 0) {
                    minIndex = i;
                }
            }
            return minIndex;
        }

        int findMinChild(int index) {
            return findMin(getLeftChildIndex(index), 2);
        }

        int findMinGrandChild(int index) {
            int leftChildIndex = getLeftChildIndex(index);
            if (leftChildIndex < 0) {
                return -1;
            }
            return findMin(getLeftChildIndex(leftChildIndex), 4);
        }

        int crossOverUp(int i, E e) {
            int rightChildIndex;
            if (i == 0) {
                com.google.common.collect.MinMaxPriorityQueue.this.queue[0] = e;
                return 0;
            }
            int parentIndex = getParentIndex(i);
            java.lang.Object objElementData = com.google.common.collect.MinMaxPriorityQueue.this.elementData(parentIndex);
            if (parentIndex != 0 && (rightChildIndex = getRightChildIndex(getParentIndex(parentIndex))) != parentIndex && getLeftChildIndex(rightChildIndex) >= com.google.common.collect.MinMaxPriorityQueue.this.size) {
                java.lang.Object objElementData2 = com.google.common.collect.MinMaxPriorityQueue.this.elementData(rightChildIndex);
                if (this.ordering.compare(objElementData2, objElementData) < 0) {
                    parentIndex = rightChildIndex;
                    objElementData = objElementData2;
                }
            }
            if (this.ordering.compare(objElementData, e) < 0) {
                com.google.common.collect.MinMaxPriorityQueue.this.queue[i] = objElementData;
                com.google.common.collect.MinMaxPriorityQueue.this.queue[parentIndex] = e;
                return parentIndex;
            }
            com.google.common.collect.MinMaxPriorityQueue.this.queue[i] = e;
            return i;
        }

        int swapWithConceptuallyLastElement(E e) {
            int rightChildIndex;
            int parentIndex = getParentIndex(com.google.common.collect.MinMaxPriorityQueue.this.size);
            if (parentIndex != 0 && (rightChildIndex = getRightChildIndex(getParentIndex(parentIndex))) != parentIndex && getLeftChildIndex(rightChildIndex) >= com.google.common.collect.MinMaxPriorityQueue.this.size) {
                java.lang.Object objElementData = com.google.common.collect.MinMaxPriorityQueue.this.elementData(rightChildIndex);
                if (this.ordering.compare(objElementData, e) < 0) {
                    com.google.common.collect.MinMaxPriorityQueue.this.queue[rightChildIndex] = e;
                    com.google.common.collect.MinMaxPriorityQueue.this.queue[com.google.common.collect.MinMaxPriorityQueue.this.size] = objElementData;
                    return rightChildIndex;
                }
            }
            return com.google.common.collect.MinMaxPriorityQueue.this.size;
        }

        int crossOver(int i, E e) {
            int iFindMinChild = findMinChild(i);
            if (iFindMinChild > 0 && this.ordering.compare(com.google.common.collect.MinMaxPriorityQueue.this.elementData(iFindMinChild), e) < 0) {
                com.google.common.collect.MinMaxPriorityQueue.this.queue[i] = com.google.common.collect.MinMaxPriorityQueue.this.elementData(iFindMinChild);
                com.google.common.collect.MinMaxPriorityQueue.this.queue[iFindMinChild] = e;
                return iFindMinChild;
            }
            return crossOverUp(i, e);
        }

        int fillHoleAt(int index) {
            while (true) {
                int minGrandchildIndex = findMinGrandChild(index);
                if (minGrandchildIndex > 0) {
                    com.google.common.collect.MinMaxPriorityQueue.this.queue[index] = com.google.common.collect.MinMaxPriorityQueue.this.elementData(minGrandchildIndex);
                    index = minGrandchildIndex;
                } else {
                    return index;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean verifyIndex(int i) {
            if (getLeftChildIndex(i) < com.google.common.collect.MinMaxPriorityQueue.this.size && compareElements(i, getLeftChildIndex(i)) > 0) {
                return false;
            }
            if (getRightChildIndex(i) < com.google.common.collect.MinMaxPriorityQueue.this.size && compareElements(i, getRightChildIndex(i)) > 0) {
                return false;
            }
            if (i <= 0 || compareElements(i, getParentIndex(i)) <= 0) {
                return i <= 2 || compareElements(getGrandparentIndex(i), i) <= 0;
            }
            return false;
        }

        private int getLeftChildIndex(int i) {
            return (i * 2) + 1;
        }

        private int getRightChildIndex(int i) {
            return (i * 2) + 2;
        }

        private int getParentIndex(int i) {
            return (i - 1) / 2;
        }

        private int getGrandparentIndex(int i) {
            return getParentIndex(getParentIndex(i));
        }
    }

    private class QueueIterator implements java.util.Iterator<E> {
        private boolean canRemove;
        private int cursor;
        private int expectedModCount;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        private java.util.Queue<E> forgetMeNot;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        private E lastFromForgetMeNot;
        private int nextCursor;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        private java.util.List<E> skipMe;

        private QueueIterator() {
            this.cursor = -1;
            this.nextCursor = -1;
            this.expectedModCount = com.google.common.collect.MinMaxPriorityQueue.this.modCount;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            checkModCount();
            nextNotInSkipMe(this.cursor + 1);
            if (this.nextCursor < com.google.common.collect.MinMaxPriorityQueue.this.size()) {
                return true;
            }
            java.util.Queue<E> queue = this.forgetMeNot;
            return (queue == null || queue.isEmpty()) ? false : true;
        }

        @Override // java.util.Iterator
        public E next() {
            checkModCount();
            nextNotInSkipMe(this.cursor + 1);
            if (this.nextCursor < com.google.common.collect.MinMaxPriorityQueue.this.size()) {
                int i = this.nextCursor;
                this.cursor = i;
                this.canRemove = true;
                return (E) com.google.common.collect.MinMaxPriorityQueue.this.elementData(i);
            }
            if (this.forgetMeNot != null) {
                this.cursor = com.google.common.collect.MinMaxPriorityQueue.this.size();
                E ePoll = this.forgetMeNot.poll();
                this.lastFromForgetMeNot = ePoll;
                if (ePoll != null) {
                    this.canRemove = true;
                    return ePoll;
                }
            }
            throw new java.util.NoSuchElementException("iterator moved past last element in queue.");
        }

        @Override // java.util.Iterator
        public void remove() {
            com.google.common.collect.CollectPreconditions.checkRemove(this.canRemove);
            checkModCount();
            this.canRemove = false;
            this.expectedModCount++;
            if (this.cursor < com.google.common.collect.MinMaxPriorityQueue.this.size()) {
                com.google.common.collect.MinMaxPriorityQueue.MoveDesc<E> moved = com.google.common.collect.MinMaxPriorityQueue.this.removeAt(this.cursor);
                if (moved != null) {
                    if (this.forgetMeNot == null) {
                        this.forgetMeNot = new java.util.ArrayDeque();
                        this.skipMe = new java.util.ArrayList(3);
                    }
                    if (!foundAndRemovedExactReference(this.skipMe, moved.toTrickle)) {
                        this.forgetMeNot.add(moved.toTrickle);
                    }
                    if (!foundAndRemovedExactReference(this.forgetMeNot, moved.replaced)) {
                        this.skipMe.add(moved.replaced);
                    }
                }
                this.cursor--;
                this.nextCursor--;
                return;
            }
            com.google.common.base.Preconditions.checkState(removeExact(this.lastFromForgetMeNot));
            this.lastFromForgetMeNot = null;
        }

        private boolean foundAndRemovedExactReference(java.lang.Iterable<E> elements, E target) {
            java.util.Iterator<E> it = elements.iterator();
            while (it.hasNext()) {
                E element = it.next();
                if (element == target) {
                    it.remove();
                    return true;
                }
            }
            return false;
        }

        private boolean removeExact(java.lang.Object target) {
            for (int i = 0; i < com.google.common.collect.MinMaxPriorityQueue.this.size; i++) {
                if (com.google.common.collect.MinMaxPriorityQueue.this.queue[i] == target) {
                    com.google.common.collect.MinMaxPriorityQueue.this.removeAt(i);
                    return true;
                }
            }
            return false;
        }

        private void checkModCount() {
            if (com.google.common.collect.MinMaxPriorityQueue.this.modCount != this.expectedModCount) {
                throw new java.util.ConcurrentModificationException();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        private void nextNotInSkipMe(int c) {
            if (this.nextCursor < c) {
                if (this.skipMe != null) {
                    while (c < com.google.common.collect.MinMaxPriorityQueue.this.size() && foundAndRemovedExactReference(this.skipMe, com.google.common.collect.MinMaxPriorityQueue.this.elementData(c))) {
                        c++;
                    }
                }
                this.nextCursor = c;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public java.util.Iterator<E> iterator() {
        return new com.google.common.collect.MinMaxPriorityQueue.QueueIterator();
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        for (int i = 0; i < this.size; i++) {
            this.queue[i] = null;
        }
        this.size = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public java.lang.Object[] toArray() {
        int i = this.size;
        java.lang.Object[] copyTo = new java.lang.Object[i];
        java.lang.System.arraycopy(this.queue, 0, copyTo, 0, i);
        return copyTo;
    }

    public java.util.Comparator<? super E> comparator() {
        return this.minHeap.ordering;
    }

    int capacity() {
        return this.queue.length;
    }

    static int initialQueueSize(int configuredExpectedSize, int maximumSize, java.lang.Iterable<?> initialContents) {
        int result;
        if (configuredExpectedSize == -1) {
            result = 11;
        } else {
            result = configuredExpectedSize;
        }
        if (initialContents instanceof java.util.Collection) {
            int initialSize = ((java.util.Collection) initialContents).size();
            result = java.lang.Math.max(result, initialSize);
        }
        int initialSize2 = capAtMaximumSize(result, maximumSize);
        return initialSize2;
    }

    private void growIfNeeded() {
        if (this.size > this.queue.length) {
            int newCapacity = calculateNewCapacity();
            java.lang.Object[] newQueue = new java.lang.Object[newCapacity];
            java.lang.Object[] objArr = this.queue;
            java.lang.System.arraycopy(objArr, 0, newQueue, 0, objArr.length);
            this.queue = newQueue;
        }
    }

    private int calculateNewCapacity() {
        int oldCapacity = this.queue.length;
        int newCapacity = oldCapacity < 64 ? (oldCapacity + 1) * 2 : com.google.common.math.IntMath.checkedMultiply(oldCapacity / 2, 3);
        return capAtMaximumSize(newCapacity, this.maximumSize);
    }

    private static int capAtMaximumSize(int queueSize, int maximumSize) {
        return java.lang.Math.min(queueSize - 1, maximumSize) + 1;
    }
}
