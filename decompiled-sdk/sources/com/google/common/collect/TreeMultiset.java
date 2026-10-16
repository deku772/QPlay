package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class TreeMultiset<E> extends com.google.common.collect.AbstractSortedMultiset<E> implements java.io.Serializable {
    private static final long serialVersionUID = 1;
    private final transient com.google.common.collect.TreeMultiset.AvlNode<E> header;
    private final transient com.google.common.collect.GeneralRange<E> range;
    private final transient com.google.common.collect.TreeMultiset.Reference<com.google.common.collect.TreeMultiset.AvlNode<E>> rootReference;

    private enum Aggregate {
        SIZE { // from class: com.google.common.collect.TreeMultiset.Aggregate.1
            @Override // com.google.common.collect.TreeMultiset.Aggregate
            int nodeAggregate(com.google.common.collect.TreeMultiset.AvlNode<?> node) {
                return ((com.google.common.collect.TreeMultiset.AvlNode) node).elemCount;
            }

            @Override // com.google.common.collect.TreeMultiset.Aggregate
            long treeAggregate(@org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.TreeMultiset.AvlNode<?> root) {
                if (root == null) {
                    return 0L;
                }
                return ((com.google.common.collect.TreeMultiset.AvlNode) root).totalCount;
            }
        },
        DISTINCT { // from class: com.google.common.collect.TreeMultiset.Aggregate.2
            @Override // com.google.common.collect.TreeMultiset.Aggregate
            int nodeAggregate(com.google.common.collect.TreeMultiset.AvlNode<?> node) {
                return 1;
            }

            @Override // com.google.common.collect.TreeMultiset.Aggregate
            long treeAggregate(@org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.TreeMultiset.AvlNode<?> root) {
                if (root == null) {
                    return 0L;
                }
                return ((com.google.common.collect.TreeMultiset.AvlNode) root).distinctElements;
            }
        };

        abstract int nodeAggregate(com.google.common.collect.TreeMultiset.AvlNode<?> avlNode);

        abstract long treeAggregate(@org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.TreeMultiset.AvlNode<?> avlNode);
    }

    @Override // com.google.common.collect.AbstractSortedMultiset, com.google.common.collect.SortedMultiset, com.google.common.collect.SortedIterable
    public /* bridge */ /* synthetic */ java.util.Comparator comparator() {
        return super.comparator();
    }

    @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public /* bridge */ /* synthetic */ boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.AbstractSortedMultiset, com.google.common.collect.SortedMultiset
    public /* bridge */ /* synthetic */ com.google.common.collect.SortedMultiset descendingMultiset() {
        return super.descendingMultiset();
    }

    @Override // com.google.common.collect.AbstractSortedMultiset, com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public /* bridge */ /* synthetic */ java.util.NavigableSet elementSet() {
        return super.elementSet();
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public /* bridge */ /* synthetic */ java.util.Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.AbstractSortedMultiset, com.google.common.collect.SortedMultiset
    public /* bridge */ /* synthetic */ com.google.common.collect.Multiset.Entry firstEntry() {
        return super.firstEntry();
    }

    @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.AbstractSortedMultiset, com.google.common.collect.SortedMultiset
    public /* bridge */ /* synthetic */ com.google.common.collect.Multiset.Entry lastEntry() {
        return super.lastEntry();
    }

    @Override // com.google.common.collect.AbstractSortedMultiset, com.google.common.collect.SortedMultiset
    public /* bridge */ /* synthetic */ com.google.common.collect.Multiset.Entry pollFirstEntry() {
        return super.pollFirstEntry();
    }

    @Override // com.google.common.collect.AbstractSortedMultiset, com.google.common.collect.SortedMultiset
    public /* bridge */ /* synthetic */ com.google.common.collect.Multiset.Entry pollLastEntry() {
        return super.pollLastEntry();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractSortedMultiset, com.google.common.collect.SortedMultiset
    public /* bridge */ /* synthetic */ com.google.common.collect.SortedMultiset subMultiset(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj, com.google.common.collect.BoundType boundType, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj2, com.google.common.collect.BoundType boundType2) {
        return super.subMultiset(obj, boundType, obj2, boundType2);
    }

    public static <E extends java.lang.Comparable> com.google.common.collect.TreeMultiset<E> create() {
        return new com.google.common.collect.TreeMultiset<>(com.google.common.collect.Ordering.natural());
    }

    public static <E> com.google.common.collect.TreeMultiset<E> create(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.util.Comparator<? super E> comparator) {
        if (comparator == null) {
            return new com.google.common.collect.TreeMultiset<>(com.google.common.collect.Ordering.natural());
        }
        return new com.google.common.collect.TreeMultiset<>(comparator);
    }

    public static <E extends java.lang.Comparable> com.google.common.collect.TreeMultiset<E> create(java.lang.Iterable<? extends E> elements) {
        com.google.common.collect.TreeMultiset<E> multiset = create();
        com.google.common.collect.Iterables.addAll(multiset, elements);
        return multiset;
    }

    TreeMultiset(com.google.common.collect.TreeMultiset.Reference<com.google.common.collect.TreeMultiset.AvlNode<E>> rootReference, com.google.common.collect.GeneralRange<E> range, com.google.common.collect.TreeMultiset.AvlNode<E> endLink) {
        super(range.comparator());
        this.rootReference = rootReference;
        this.range = range;
        this.header = endLink;
    }

    TreeMultiset(java.util.Comparator<? super E> comparator) {
        super(comparator);
        this.range = com.google.common.collect.GeneralRange.all(comparator);
        com.google.common.collect.TreeMultiset.AvlNode<E> avlNode = new com.google.common.collect.TreeMultiset.AvlNode<>(null, 1);
        this.header = avlNode;
        successor(avlNode, avlNode);
        this.rootReference = new com.google.common.collect.TreeMultiset.Reference<>();
    }

    private long aggregateForEntries(com.google.common.collect.TreeMultiset.Aggregate aggr) {
        com.google.common.collect.TreeMultiset.AvlNode<E> root = this.rootReference.get();
        long total = aggr.treeAggregate(root);
        if (this.range.hasLowerBound()) {
            total -= aggregateBelowRange(aggr, root);
        }
        if (this.range.hasUpperBound()) {
            return total - aggregateAboveRange(aggr, root);
        }
        return total;
    }

    private long aggregateBelowRange(com.google.common.collect.TreeMultiset.Aggregate aggr, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.TreeMultiset.AvlNode<E> node) {
        if (node == null) {
            return 0L;
        }
        int cmp = comparator().compare(this.range.getLowerEndpoint(), ((com.google.common.collect.TreeMultiset.AvlNode) node).elem);
        if (cmp >= 0) {
            if (cmp == 0) {
                int i = com.google.common.collect.TreeMultiset.AnonymousClass4.$SwitchMap$com$google$common$collect$BoundType[this.range.getLowerBoundType().ordinal()];
                if (i == 1) {
                    return aggr.nodeAggregate(node) + aggr.treeAggregate(((com.google.common.collect.TreeMultiset.AvlNode) node).left);
                }
                if (i != 2) {
                    throw new java.lang.AssertionError();
                }
                return aggr.treeAggregate(((com.google.common.collect.TreeMultiset.AvlNode) node).left);
            }
            return aggr.treeAggregate(((com.google.common.collect.TreeMultiset.AvlNode) node).left) + aggr.nodeAggregate(node) + aggregateBelowRange(aggr, ((com.google.common.collect.TreeMultiset.AvlNode) node).right);
        }
        return aggregateBelowRange(aggr, ((com.google.common.collect.TreeMultiset.AvlNode) node).left);
    }

    /* renamed from: com.google.common.collect.TreeMultiset$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$google$common$collect$BoundType;

        static {
            int[] iArr = new int[com.google.common.collect.BoundType.values().length];
            $SwitchMap$com$google$common$collect$BoundType = iArr;
            try {
                iArr[com.google.common.collect.BoundType.OPEN.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$common$collect$BoundType[com.google.common.collect.BoundType.CLOSED.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
        }
    }

    private long aggregateAboveRange(com.google.common.collect.TreeMultiset.Aggregate aggr, @org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.TreeMultiset.AvlNode<E> node) {
        if (node == null) {
            return 0L;
        }
        int cmp = comparator().compare(this.range.getUpperEndpoint(), ((com.google.common.collect.TreeMultiset.AvlNode) node).elem);
        if (cmp <= 0) {
            if (cmp == 0) {
                int i = com.google.common.collect.TreeMultiset.AnonymousClass4.$SwitchMap$com$google$common$collect$BoundType[this.range.getUpperBoundType().ordinal()];
                if (i == 1) {
                    return aggr.nodeAggregate(node) + aggr.treeAggregate(((com.google.common.collect.TreeMultiset.AvlNode) node).right);
                }
                if (i != 2) {
                    throw new java.lang.AssertionError();
                }
                return aggr.treeAggregate(((com.google.common.collect.TreeMultiset.AvlNode) node).right);
            }
            return aggr.treeAggregate(((com.google.common.collect.TreeMultiset.AvlNode) node).right) + aggr.nodeAggregate(node) + aggregateAboveRange(aggr, ((com.google.common.collect.TreeMultiset.AvlNode) node).left);
        }
        return aggregateAboveRange(aggr, ((com.google.common.collect.TreeMultiset.AvlNode) node).right);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public int size() {
        return com.google.common.primitives.Ints.saturatedCast(aggregateForEntries(com.google.common.collect.TreeMultiset.Aggregate.SIZE));
    }

    @Override // com.google.common.collect.AbstractMultiset
    int distinctElements() {
        return com.google.common.primitives.Ints.saturatedCast(aggregateForEntries(com.google.common.collect.TreeMultiset.Aggregate.DISTINCT));
    }

    static int distinctElements(@org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.TreeMultiset.AvlNode<?> node) {
        if (node == null) {
            return 0;
        }
        return ((com.google.common.collect.TreeMultiset.AvlNode) node).distinctElements;
    }

    @Override // com.google.common.collect.Multiset
    public int count(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object element) {
        try {
            com.google.common.collect.TreeMultiset.AvlNode<E> root = this.rootReference.get();
            if (this.range.contains(element) && root != null) {
                return root.count(comparator(), element);
            }
            return 0;
        } catch (java.lang.ClassCastException | java.lang.NullPointerException e) {
            return 0;
        }
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public int add(@org.checkerframework.checker.nullness.compatqual.NullableDecl E element, int occurrences) {
        com.google.common.collect.CollectPreconditions.checkNonnegative(occurrences, "occurrences");
        if (occurrences == 0) {
            return count(element);
        }
        com.google.common.base.Preconditions.checkArgument(this.range.contains(element));
        com.google.common.collect.TreeMultiset.AvlNode<E> root = this.rootReference.get();
        if (root == null) {
            comparator().compare(element, element);
            com.google.common.collect.TreeMultiset.AvlNode<E> newRoot = new com.google.common.collect.TreeMultiset.AvlNode<>(element, occurrences);
            com.google.common.collect.TreeMultiset.AvlNode<E> avlNode = this.header;
            successor(avlNode, newRoot, avlNode);
            this.rootReference.checkAndSet(root, newRoot);
            return 0;
        }
        int[] result = new int[1];
        this.rootReference.checkAndSet(root, root.add(comparator(), element, occurrences, result));
        return result[0];
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public int remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object element, int occurrences) {
        com.google.common.collect.CollectPreconditions.checkNonnegative(occurrences, "occurrences");
        if (occurrences == 0) {
            return count(element);
        }
        com.google.common.collect.TreeMultiset.AvlNode<E> root = this.rootReference.get();
        int[] result = new int[1];
        try {
            if (this.range.contains(element) && root != null) {
                com.google.common.collect.TreeMultiset.AvlNode<E> newRoot = root.remove(comparator(), element, occurrences, result);
                this.rootReference.checkAndSet(root, newRoot);
                return result[0];
            }
            return 0;
        } catch (java.lang.ClassCastException | java.lang.NullPointerException e) {
            return 0;
        }
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public int setCount(@org.checkerframework.checker.nullness.compatqual.NullableDecl E element, int count) {
        com.google.common.collect.CollectPreconditions.checkNonnegative(count, "count");
        if (!this.range.contains(element)) {
            com.google.common.base.Preconditions.checkArgument(count == 0);
            return 0;
        }
        com.google.common.collect.TreeMultiset.AvlNode<E> root = this.rootReference.get();
        if (root == null) {
            if (count > 0) {
                add(element, count);
            }
            return 0;
        }
        int[] result = new int[1];
        com.google.common.collect.TreeMultiset.AvlNode<E> newRoot = root.setCount(comparator(), element, count, result);
        this.rootReference.checkAndSet(root, newRoot);
        return result[0];
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public boolean setCount(@org.checkerframework.checker.nullness.compatqual.NullableDecl E element, int oldCount, int newCount) {
        com.google.common.collect.CollectPreconditions.checkNonnegative(newCount, "newCount");
        com.google.common.collect.CollectPreconditions.checkNonnegative(oldCount, "oldCount");
        com.google.common.base.Preconditions.checkArgument(this.range.contains(element));
        com.google.common.collect.TreeMultiset.AvlNode<E> root = this.rootReference.get();
        if (root == null) {
            if (oldCount != 0) {
                return false;
            }
            if (newCount > 0) {
                add(element, newCount);
            }
            return true;
        }
        int[] result = new int[1];
        com.google.common.collect.TreeMultiset.AvlNode<E> newRoot = root.setCount(comparator(), element, oldCount, newCount, result);
        this.rootReference.checkAndSet(root, newRoot);
        return result[0] == oldCount;
    }

    @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        if (this.range.hasLowerBound() || this.range.hasUpperBound()) {
            com.google.common.collect.Iterators.clear(entryIterator());
            return;
        }
        com.google.common.collect.TreeMultiset.AvlNode<E> current = ((com.google.common.collect.TreeMultiset.AvlNode) this.header).succ;
        while (true) {
            com.google.common.collect.TreeMultiset.AvlNode<E> avlNode = this.header;
            if (current == avlNode) {
                successor(avlNode, avlNode);
                this.rootReference.clear();
                return;
            }
            com.google.common.collect.TreeMultiset.AvlNode<E> next = ((com.google.common.collect.TreeMultiset.AvlNode) current).succ;
            ((com.google.common.collect.TreeMultiset.AvlNode) current).elemCount = 0;
            ((com.google.common.collect.TreeMultiset.AvlNode) current).left = null;
            ((com.google.common.collect.TreeMultiset.AvlNode) current).right = null;
            ((com.google.common.collect.TreeMultiset.AvlNode) current).pred = null;
            ((com.google.common.collect.TreeMultiset.AvlNode) current).succ = null;
            current = next;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.common.collect.Multiset.Entry<E> wrapEntry(final com.google.common.collect.TreeMultiset.AvlNode<E> baseEntry) {
        return new com.google.common.collect.Multisets.AbstractEntry<E>() { // from class: com.google.common.collect.TreeMultiset.1
            @Override // com.google.common.collect.Multiset.Entry
            public E getElement() {
                return (E) baseEntry.getElement();
            }

            @Override // com.google.common.collect.Multiset.Entry
            public int getCount() {
                int result = baseEntry.getCount();
                if (result == 0) {
                    return com.google.common.collect.TreeMultiset.this.count(getElement());
                }
                return result;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public com.google.common.collect.TreeMultiset.AvlNode<E> firstNode() {
        com.google.common.collect.TreeMultiset.AvlNode<E> node;
        com.google.common.collect.TreeMultiset.AvlNode<E> root = this.rootReference.get();
        if (root == null) {
            return null;
        }
        if (this.range.hasLowerBound()) {
            E endpoint = this.range.getLowerEndpoint();
            node = this.rootReference.get().ceiling(comparator(), endpoint);
            if (node == null) {
                return null;
            }
            if (this.range.getLowerBoundType() == com.google.common.collect.BoundType.OPEN && comparator().compare(endpoint, node.getElement()) == 0) {
                node = ((com.google.common.collect.TreeMultiset.AvlNode) node).succ;
            }
        } else {
            node = ((com.google.common.collect.TreeMultiset.AvlNode) this.header).succ;
        }
        if (node == this.header || !this.range.contains(node.getElement())) {
            return null;
        }
        return node;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public com.google.common.collect.TreeMultiset.AvlNode<E> lastNode() {
        com.google.common.collect.TreeMultiset.AvlNode<E> node;
        com.google.common.collect.TreeMultiset.AvlNode<E> root = this.rootReference.get();
        if (root == null) {
            return null;
        }
        if (this.range.hasUpperBound()) {
            E endpoint = this.range.getUpperEndpoint();
            node = this.rootReference.get().floor(comparator(), endpoint);
            if (node == null) {
                return null;
            }
            if (this.range.getUpperBoundType() == com.google.common.collect.BoundType.OPEN && comparator().compare(endpoint, node.getElement()) == 0) {
                node = ((com.google.common.collect.TreeMultiset.AvlNode) node).pred;
            }
        } else {
            node = ((com.google.common.collect.TreeMultiset.AvlNode) this.header).pred;
        }
        if (node == this.header || !this.range.contains(node.getElement())) {
            return null;
        }
        return node;
    }

    @Override // com.google.common.collect.AbstractMultiset
    java.util.Iterator<E> elementIterator() {
        return com.google.common.collect.Multisets.elementIterator(entryIterator());
    }

    @Override // com.google.common.collect.AbstractMultiset
    java.util.Iterator<com.google.common.collect.Multiset.Entry<E>> entryIterator() {
        return new java.util.Iterator<com.google.common.collect.Multiset.Entry<E>>() { // from class: com.google.common.collect.TreeMultiset.2
            com.google.common.collect.TreeMultiset.AvlNode<E> current;

            @org.checkerframework.checker.nullness.compatqual.NullableDecl
            com.google.common.collect.Multiset.Entry<E> prevEntry;

            {
                this.current = com.google.common.collect.TreeMultiset.this.firstNode();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.current == null) {
                    return false;
                }
                if (com.google.common.collect.TreeMultiset.this.range.tooHigh(this.current.getElement())) {
                    this.current = null;
                    return false;
                }
                return true;
            }

            @Override // java.util.Iterator
            public com.google.common.collect.Multiset.Entry<E> next() {
                if (hasNext()) {
                    com.google.common.collect.Multiset.Entry<E> result = com.google.common.collect.TreeMultiset.this.wrapEntry(this.current);
                    this.prevEntry = result;
                    if (((com.google.common.collect.TreeMultiset.AvlNode) this.current).succ == com.google.common.collect.TreeMultiset.this.header) {
                        this.current = null;
                    } else {
                        this.current = ((com.google.common.collect.TreeMultiset.AvlNode) this.current).succ;
                    }
                    return result;
                }
                throw new java.util.NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                com.google.common.collect.CollectPreconditions.checkRemove(this.prevEntry != null);
                com.google.common.collect.TreeMultiset.this.setCount(this.prevEntry.getElement(), 0);
                this.prevEntry = null;
            }
        };
    }

    @Override // com.google.common.collect.AbstractSortedMultiset
    java.util.Iterator<com.google.common.collect.Multiset.Entry<E>> descendingEntryIterator() {
        return new java.util.Iterator<com.google.common.collect.Multiset.Entry<E>>() { // from class: com.google.common.collect.TreeMultiset.3
            com.google.common.collect.TreeMultiset.AvlNode<E> current;
            com.google.common.collect.Multiset.Entry<E> prevEntry = null;

            {
                this.current = com.google.common.collect.TreeMultiset.this.lastNode();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.current == null) {
                    return false;
                }
                if (com.google.common.collect.TreeMultiset.this.range.tooLow(this.current.getElement())) {
                    this.current = null;
                    return false;
                }
                return true;
            }

            @Override // java.util.Iterator
            public com.google.common.collect.Multiset.Entry<E> next() {
                if (hasNext()) {
                    com.google.common.collect.Multiset.Entry<E> result = com.google.common.collect.TreeMultiset.this.wrapEntry(this.current);
                    this.prevEntry = result;
                    if (((com.google.common.collect.TreeMultiset.AvlNode) this.current).pred == com.google.common.collect.TreeMultiset.this.header) {
                        this.current = null;
                    } else {
                        this.current = ((com.google.common.collect.TreeMultiset.AvlNode) this.current).pred;
                    }
                    return result;
                }
                throw new java.util.NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                com.google.common.collect.CollectPreconditions.checkRemove(this.prevEntry != null);
                com.google.common.collect.TreeMultiset.this.setCount(this.prevEntry.getElement(), 0);
                this.prevEntry = null;
            }
        };
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.Multiset
    public java.util.Iterator<E> iterator() {
        return com.google.common.collect.Multisets.iteratorImpl(this);
    }

    @Override // com.google.common.collect.SortedMultiset
    public com.google.common.collect.SortedMultiset<E> headMultiset(@org.checkerframework.checker.nullness.compatqual.NullableDecl E upperBound, com.google.common.collect.BoundType boundType) {
        return new com.google.common.collect.TreeMultiset(this.rootReference, this.range.intersect(com.google.common.collect.GeneralRange.upTo(comparator(), upperBound, boundType)), this.header);
    }

    @Override // com.google.common.collect.SortedMultiset
    public com.google.common.collect.SortedMultiset<E> tailMultiset(@org.checkerframework.checker.nullness.compatqual.NullableDecl E lowerBound, com.google.common.collect.BoundType boundType) {
        return new com.google.common.collect.TreeMultiset(this.rootReference, this.range.intersect(com.google.common.collect.GeneralRange.downTo(comparator(), lowerBound, boundType)), this.header);
    }

    private static final class Reference<T> {

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        private T value;

        private Reference() {
        }

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        public T get() {
            return this.value;
        }

        public void checkAndSet(@org.checkerframework.checker.nullness.compatqual.NullableDecl T expected, T newValue) {
            if (this.value != expected) {
                throw new java.util.ConcurrentModificationException();
            }
            this.value = newValue;
        }

        void clear() {
            this.value = null;
        }
    }

    private static final class AvlNode<E> {
        private int distinctElements;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        private final E elem;
        private int elemCount;
        private int height;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        private com.google.common.collect.TreeMultiset.AvlNode<E> left;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        private com.google.common.collect.TreeMultiset.AvlNode<E> pred;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        private com.google.common.collect.TreeMultiset.AvlNode<E> right;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        private com.google.common.collect.TreeMultiset.AvlNode<E> succ;
        private long totalCount;

        AvlNode(@org.checkerframework.checker.nullness.compatqual.NullableDecl E elem, int elemCount) {
            com.google.common.base.Preconditions.checkArgument(elemCount > 0);
            this.elem = elem;
            this.elemCount = elemCount;
            this.totalCount = elemCount;
            this.distinctElements = 1;
            this.height = 1;
            this.left = null;
            this.right = null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int count(java.util.Comparator<? super E> comparator, E e) {
            int iCompare = comparator.compare(e, this.elem);
            if (iCompare < 0) {
                com.google.common.collect.TreeMultiset.AvlNode<E> avlNode = this.left;
                if (avlNode == null) {
                    return 0;
                }
                return avlNode.count(comparator, e);
            }
            if (iCompare > 0) {
                com.google.common.collect.TreeMultiset.AvlNode<E> avlNode2 = this.right;
                if (avlNode2 == null) {
                    return 0;
                }
                return avlNode2.count(comparator, e);
            }
            return this.elemCount;
        }

        private com.google.common.collect.TreeMultiset.AvlNode<E> addRightChild(E e, int count) {
            com.google.common.collect.TreeMultiset.AvlNode<E> avlNode = new com.google.common.collect.TreeMultiset.AvlNode<>(e, count);
            this.right = avlNode;
            com.google.common.collect.TreeMultiset.successor(this, avlNode, this.succ);
            this.height = java.lang.Math.max(2, this.height);
            this.distinctElements++;
            this.totalCount += count;
            return this;
        }

        private com.google.common.collect.TreeMultiset.AvlNode<E> addLeftChild(E e, int count) {
            com.google.common.collect.TreeMultiset.AvlNode<E> avlNode = new com.google.common.collect.TreeMultiset.AvlNode<>(e, count);
            this.left = avlNode;
            com.google.common.collect.TreeMultiset.successor(this.pred, avlNode, this);
            this.height = java.lang.Math.max(2, this.height);
            this.distinctElements++;
            this.totalCount += count;
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        com.google.common.collect.TreeMultiset.AvlNode<E> add(java.util.Comparator<? super E> comparator, @org.checkerframework.checker.nullness.compatqual.NullableDecl E e, int i, int[] iArr) {
            int iCompare = comparator.compare(e, this.elem);
            if (iCompare < 0) {
                com.google.common.collect.TreeMultiset.AvlNode<E> avlNode = this.left;
                if (avlNode == null) {
                    iArr[0] = 0;
                    return addLeftChild(e, i);
                }
                int i2 = avlNode.height;
                com.google.common.collect.TreeMultiset.AvlNode<E> avlNodeAdd = avlNode.add(comparator, e, i, iArr);
                this.left = avlNodeAdd;
                if (iArr[0] == 0) {
                    this.distinctElements++;
                }
                this.totalCount += i;
                return avlNodeAdd.height == i2 ? this : rebalance();
            }
            if (iCompare > 0) {
                com.google.common.collect.TreeMultiset.AvlNode<E> avlNode2 = this.right;
                if (avlNode2 == null) {
                    iArr[0] = 0;
                    return addRightChild(e, i);
                }
                int i3 = avlNode2.height;
                com.google.common.collect.TreeMultiset.AvlNode<E> avlNodeAdd2 = avlNode2.add(comparator, e, i, iArr);
                this.right = avlNodeAdd2;
                if (iArr[0] == 0) {
                    this.distinctElements++;
                }
                this.totalCount += i;
                return avlNodeAdd2.height == i3 ? this : rebalance();
            }
            int i4 = this.elemCount;
            iArr[0] = i4;
            com.google.common.base.Preconditions.checkArgument(((long) i4) + ((long) i) <= 2147483647L);
            this.elemCount += i;
            this.totalCount += i;
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        com.google.common.collect.TreeMultiset.AvlNode<E> remove(java.util.Comparator<? super E> comparator, @org.checkerframework.checker.nullness.compatqual.NullableDecl E e, int i, int[] iArr) {
            int iCompare = comparator.compare(e, this.elem);
            if (iCompare < 0) {
                com.google.common.collect.TreeMultiset.AvlNode<E> avlNode = this.left;
                if (avlNode == null) {
                    iArr[0] = 0;
                    return this;
                }
                this.left = avlNode.remove(comparator, e, i, iArr);
                if (iArr[0] > 0) {
                    if (i >= iArr[0]) {
                        this.distinctElements--;
                        this.totalCount -= iArr[0];
                    } else {
                        this.totalCount -= i;
                    }
                }
                return iArr[0] == 0 ? this : rebalance();
            }
            if (iCompare > 0) {
                com.google.common.collect.TreeMultiset.AvlNode<E> avlNode2 = this.right;
                if (avlNode2 == null) {
                    iArr[0] = 0;
                    return this;
                }
                this.right = avlNode2.remove(comparator, e, i, iArr);
                if (iArr[0] > 0) {
                    if (i >= iArr[0]) {
                        this.distinctElements--;
                        this.totalCount -= iArr[0];
                    } else {
                        this.totalCount -= i;
                    }
                }
                return rebalance();
            }
            int i2 = this.elemCount;
            iArr[0] = i2;
            if (i >= i2) {
                return deleteMe();
            }
            this.elemCount = i2 - i;
            this.totalCount -= i;
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        com.google.common.collect.TreeMultiset.AvlNode<E> setCount(java.util.Comparator<? super E> comparator, @org.checkerframework.checker.nullness.compatqual.NullableDecl E e, int i, int[] iArr) {
            int iCompare = comparator.compare(e, this.elem);
            if (iCompare < 0) {
                com.google.common.collect.TreeMultiset.AvlNode<E> avlNode = this.left;
                if (avlNode == null) {
                    iArr[0] = 0;
                    return i > 0 ? addLeftChild(e, i) : this;
                }
                this.left = avlNode.setCount(comparator, e, i, iArr);
                if (i == 0 && iArr[0] != 0) {
                    this.distinctElements--;
                } else if (i > 0 && iArr[0] == 0) {
                    this.distinctElements++;
                }
                this.totalCount += i - iArr[0];
                return rebalance();
            }
            if (iCompare > 0) {
                com.google.common.collect.TreeMultiset.AvlNode<E> avlNode2 = this.right;
                if (avlNode2 == null) {
                    iArr[0] = 0;
                    return i > 0 ? addRightChild(e, i) : this;
                }
                this.right = avlNode2.setCount(comparator, e, i, iArr);
                if (i == 0 && iArr[0] != 0) {
                    this.distinctElements--;
                } else if (i > 0 && iArr[0] == 0) {
                    this.distinctElements++;
                }
                this.totalCount += i - iArr[0];
                return rebalance();
            }
            iArr[0] = this.elemCount;
            if (i == 0) {
                return deleteMe();
            }
            this.totalCount += i - r2;
            this.elemCount = i;
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        com.google.common.collect.TreeMultiset.AvlNode<E> setCount(java.util.Comparator<? super E> comparator, @org.checkerframework.checker.nullness.compatqual.NullableDecl E e, int i, int i2, int[] iArr) {
            int iCompare = comparator.compare(e, this.elem);
            if (iCompare < 0) {
                com.google.common.collect.TreeMultiset.AvlNode<E> avlNode = this.left;
                if (avlNode == null) {
                    iArr[0] = 0;
                    if (i == 0 && i2 > 0) {
                        return addLeftChild(e, i2);
                    }
                    return this;
                }
                this.left = avlNode.setCount(comparator, e, i, i2, iArr);
                if (iArr[0] == i) {
                    if (i2 == 0 && iArr[0] != 0) {
                        this.distinctElements--;
                    } else if (i2 > 0 && iArr[0] == 0) {
                        this.distinctElements++;
                    }
                    this.totalCount += i2 - iArr[0];
                }
                return rebalance();
            }
            if (iCompare > 0) {
                com.google.common.collect.TreeMultiset.AvlNode<E> avlNode2 = this.right;
                if (avlNode2 == null) {
                    iArr[0] = 0;
                    if (i == 0 && i2 > 0) {
                        return addRightChild(e, i2);
                    }
                    return this;
                }
                this.right = avlNode2.setCount(comparator, e, i, i2, iArr);
                if (iArr[0] == i) {
                    if (i2 == 0 && iArr[0] != 0) {
                        this.distinctElements--;
                    } else if (i2 > 0 && iArr[0] == 0) {
                        this.distinctElements++;
                    }
                    this.totalCount += i2 - iArr[0];
                }
                return rebalance();
            }
            int i3 = this.elemCount;
            iArr[0] = i3;
            if (i == i3) {
                if (i2 == 0) {
                    return deleteMe();
                }
                this.totalCount += i2 - i3;
                this.elemCount = i2;
            }
            return this;
        }

        private com.google.common.collect.TreeMultiset.AvlNode<E> deleteMe() {
            int oldElemCount = this.elemCount;
            this.elemCount = 0;
            com.google.common.collect.TreeMultiset.successor(this.pred, this.succ);
            com.google.common.collect.TreeMultiset.AvlNode<E> avlNode = this.left;
            if (avlNode == null) {
                return this.right;
            }
            com.google.common.collect.TreeMultiset.AvlNode<E> avlNode2 = this.right;
            if (avlNode2 == null) {
                return avlNode;
            }
            if (avlNode.height >= avlNode2.height) {
                com.google.common.collect.TreeMultiset.AvlNode<E> newTop = this.pred;
                newTop.left = avlNode.removeMax(newTop);
                newTop.right = this.right;
                newTop.distinctElements = this.distinctElements - 1;
                newTop.totalCount = this.totalCount - oldElemCount;
                return newTop.rebalance();
            }
            com.google.common.collect.TreeMultiset.AvlNode<E> newTop2 = this.succ;
            newTop2.right = avlNode2.removeMin(newTop2);
            newTop2.left = this.left;
            newTop2.distinctElements = this.distinctElements - 1;
            newTop2.totalCount = this.totalCount - oldElemCount;
            return newTop2.rebalance();
        }

        private com.google.common.collect.TreeMultiset.AvlNode<E> removeMin(com.google.common.collect.TreeMultiset.AvlNode<E> node) {
            com.google.common.collect.TreeMultiset.AvlNode<E> avlNode = this.left;
            if (avlNode == null) {
                return this.right;
            }
            this.left = avlNode.removeMin(node);
            this.distinctElements--;
            this.totalCount -= node.elemCount;
            return rebalance();
        }

        private com.google.common.collect.TreeMultiset.AvlNode<E> removeMax(com.google.common.collect.TreeMultiset.AvlNode<E> node) {
            com.google.common.collect.TreeMultiset.AvlNode<E> avlNode = this.right;
            if (avlNode == null) {
                return this.left;
            }
            this.right = avlNode.removeMax(node);
            this.distinctElements--;
            this.totalCount -= node.elemCount;
            return rebalance();
        }

        private void recomputeMultiset() {
            this.distinctElements = com.google.common.collect.TreeMultiset.distinctElements(this.left) + 1 + com.google.common.collect.TreeMultiset.distinctElements(this.right);
            this.totalCount = this.elemCount + totalCount(this.left) + totalCount(this.right);
        }

        private void recomputeHeight() {
            this.height = java.lang.Math.max(height(this.left), height(this.right)) + 1;
        }

        private void recompute() {
            recomputeMultiset();
            recomputeHeight();
        }

        private com.google.common.collect.TreeMultiset.AvlNode<E> rebalance() {
            int iBalanceFactor = balanceFactor();
            if (iBalanceFactor == -2) {
                if (this.right.balanceFactor() > 0) {
                    this.right = this.right.rotateRight();
                }
                return rotateLeft();
            }
            if (iBalanceFactor == 2) {
                if (this.left.balanceFactor() < 0) {
                    this.left = this.left.rotateLeft();
                }
                return rotateRight();
            }
            recomputeHeight();
            return this;
        }

        private int balanceFactor() {
            return height(this.left) - height(this.right);
        }

        private com.google.common.collect.TreeMultiset.AvlNode<E> rotateLeft() {
            com.google.common.base.Preconditions.checkState(this.right != null);
            com.google.common.collect.TreeMultiset.AvlNode<E> newTop = this.right;
            this.right = newTop.left;
            newTop.left = this;
            newTop.totalCount = this.totalCount;
            newTop.distinctElements = this.distinctElements;
            recompute();
            newTop.recomputeHeight();
            return newTop;
        }

        private com.google.common.collect.TreeMultiset.AvlNode<E> rotateRight() {
            com.google.common.base.Preconditions.checkState(this.left != null);
            com.google.common.collect.TreeMultiset.AvlNode<E> newTop = this.left;
            this.left = newTop.right;
            newTop.right = this;
            newTop.totalCount = this.totalCount;
            newTop.distinctElements = this.distinctElements;
            recompute();
            newTop.recomputeHeight();
            return newTop;
        }

        private static long totalCount(@org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.TreeMultiset.AvlNode<?> node) {
            if (node == null) {
                return 0L;
            }
            return ((com.google.common.collect.TreeMultiset.AvlNode) node).totalCount;
        }

        private static int height(@org.checkerframework.checker.nullness.compatqual.NullableDecl com.google.common.collect.TreeMultiset.AvlNode<?> node) {
            if (node == null) {
                return 0;
            }
            return ((com.google.common.collect.TreeMultiset.AvlNode) node).height;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        public com.google.common.collect.TreeMultiset.AvlNode<E> ceiling(java.util.Comparator<? super E> comparator, E e) {
            int iCompare = comparator.compare(e, this.elem);
            if (iCompare < 0) {
                com.google.common.collect.TreeMultiset.AvlNode<E> avlNode = this.left;
                return avlNode == null ? this : (com.google.common.collect.TreeMultiset.AvlNode) com.google.common.base.MoreObjects.firstNonNull(avlNode.ceiling(comparator, e), this);
            }
            if (iCompare == 0) {
                return this;
            }
            com.google.common.collect.TreeMultiset.AvlNode<E> avlNode2 = this.right;
            if (avlNode2 == null) {
                return null;
            }
            return avlNode2.ceiling(comparator, e);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        public com.google.common.collect.TreeMultiset.AvlNode<E> floor(java.util.Comparator<? super E> comparator, E e) {
            int iCompare = comparator.compare(e, this.elem);
            if (iCompare > 0) {
                com.google.common.collect.TreeMultiset.AvlNode<E> avlNode = this.right;
                return avlNode == null ? this : (com.google.common.collect.TreeMultiset.AvlNode) com.google.common.base.MoreObjects.firstNonNull(avlNode.floor(comparator, e), this);
            }
            if (iCompare == 0) {
                return this;
            }
            com.google.common.collect.TreeMultiset.AvlNode<E> avlNode2 = this.left;
            if (avlNode2 == null) {
                return null;
            }
            return avlNode2.floor(comparator, e);
        }

        E getElement() {
            return this.elem;
        }

        int getCount() {
            return this.elemCount;
        }

        public java.lang.String toString() {
            return com.google.common.collect.Multisets.immutableEntry(getElement(), getCount()).toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void successor(com.google.common.collect.TreeMultiset.AvlNode<T> a, com.google.common.collect.TreeMultiset.AvlNode<T> b) {
        ((com.google.common.collect.TreeMultiset.AvlNode) a).succ = b;
        ((com.google.common.collect.TreeMultiset.AvlNode) b).pred = a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void successor(com.google.common.collect.TreeMultiset.AvlNode<T> a, com.google.common.collect.TreeMultiset.AvlNode<T> b, com.google.common.collect.TreeMultiset.AvlNode<T> c) {
        successor(a, b);
        successor(b, c);
    }

    private void writeObject(java.io.ObjectOutputStream stream) throws java.io.IOException {
        stream.defaultWriteObject();
        stream.writeObject(elementSet().comparator());
        com.google.common.collect.Serialization.writeMultiset(this, stream);
    }

    private void readObject(java.io.ObjectInputStream stream) throws java.lang.IllegalAccessException, java.lang.ClassNotFoundException, java.io.IOException, java.lang.IllegalArgumentException {
        stream.defaultReadObject();
        java.util.Comparator<? super E> comparator = (java.util.Comparator) stream.readObject();
        com.google.common.collect.Serialization.getFieldSetter(com.google.common.collect.AbstractSortedMultiset.class, "comparator").set((com.google.common.collect.Serialization.FieldSetter) this, (java.lang.Object) comparator);
        com.google.common.collect.Serialization.getFieldSetter(com.google.common.collect.TreeMultiset.class, "range").set((com.google.common.collect.Serialization.FieldSetter) this, (java.lang.Object) com.google.common.collect.GeneralRange.all(comparator));
        com.google.common.collect.Serialization.getFieldSetter(com.google.common.collect.TreeMultiset.class, "rootReference").set((com.google.common.collect.Serialization.FieldSetter) this, (java.lang.Object) new com.google.common.collect.TreeMultiset.Reference());
        com.google.common.collect.TreeMultiset.AvlNode<E> header = new com.google.common.collect.TreeMultiset.AvlNode<>(null, 1);
        com.google.common.collect.Serialization.getFieldSetter(com.google.common.collect.TreeMultiset.class, "header").set((com.google.common.collect.Serialization.FieldSetter) this, (java.lang.Object) header);
        successor(header, header);
        com.google.common.collect.Serialization.populateMultiset(this, stream);
    }
}
