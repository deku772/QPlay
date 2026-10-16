package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class CompactLinkedHashSet<E> extends com.google.common.collect.CompactHashSet<E> {
    private static final int ENDPOINT = -2;
    private transient int firstEntry;
    private transient int lastEntry;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private transient int[] predecessor;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private transient int[] successor;

    public static <E> com.google.common.collect.CompactLinkedHashSet<E> create() {
        return new com.google.common.collect.CompactLinkedHashSet<>();
    }

    public static <E> com.google.common.collect.CompactLinkedHashSet<E> create(java.util.Collection<? extends E> collection) {
        com.google.common.collect.CompactLinkedHashSet<E> set = createWithExpectedSize(collection.size());
        set.addAll(collection);
        return set;
    }

    @java.lang.SafeVarargs
    public static <E> com.google.common.collect.CompactLinkedHashSet<E> create(E... elements) {
        com.google.common.collect.CompactLinkedHashSet<E> set = createWithExpectedSize(elements.length);
        java.util.Collections.addAll(set, elements);
        return set;
    }

    public static <E> com.google.common.collect.CompactLinkedHashSet<E> createWithExpectedSize(int expectedSize) {
        return new com.google.common.collect.CompactLinkedHashSet<>(expectedSize);
    }

    CompactLinkedHashSet() {
    }

    CompactLinkedHashSet(int expectedSize) {
        super(expectedSize);
    }

    @Override // com.google.common.collect.CompactHashSet
    void init(int expectedSize) {
        super.init(expectedSize);
        this.firstEntry = -2;
        this.lastEntry = -2;
    }

    @Override // com.google.common.collect.CompactHashSet
    int allocArrays() {
        int expectedSize = super.allocArrays();
        this.predecessor = new int[expectedSize];
        this.successor = new int[expectedSize];
        return expectedSize;
    }

    @Override // com.google.common.collect.CompactHashSet
    java.util.Set<E> convertToHashFloodingResistantImplementation() {
        java.util.Set<E> result = super.convertToHashFloodingResistantImplementation();
        this.predecessor = null;
        this.successor = null;
        return result;
    }

    private int getPredecessor(int entry) {
        return this.predecessor[entry] - 1;
    }

    @Override // com.google.common.collect.CompactHashSet
    int getSuccessor(int entry) {
        return this.successor[entry] - 1;
    }

    private void setSuccessor(int entry, int succ) {
        this.successor[entry] = succ + 1;
    }

    private void setPredecessor(int entry, int pred) {
        this.predecessor[entry] = pred + 1;
    }

    private void setSucceeds(int pred, int succ) {
        if (pred == -2) {
            this.firstEntry = succ;
        } else {
            setSuccessor(pred, succ);
        }
        if (succ == -2) {
            this.lastEntry = pred;
        } else {
            setPredecessor(succ, pred);
        }
    }

    @Override // com.google.common.collect.CompactHashSet
    void insertEntry(int entryIndex, @org.checkerframework.checker.nullness.compatqual.NullableDecl E object, int hash, int mask) {
        super.insertEntry(entryIndex, object, hash, mask);
        setSucceeds(this.lastEntry, entryIndex);
        setSucceeds(entryIndex, -2);
    }

    @Override // com.google.common.collect.CompactHashSet
    void moveLastEntry(int dstIndex, int mask) {
        int srcIndex = size() - 1;
        super.moveLastEntry(dstIndex, mask);
        setSucceeds(getPredecessor(dstIndex), getSuccessor(dstIndex));
        if (dstIndex < srcIndex) {
            setSucceeds(getPredecessor(srcIndex), dstIndex);
            setSucceeds(dstIndex, getSuccessor(srcIndex));
        }
        this.predecessor[srcIndex] = 0;
        this.successor[srcIndex] = 0;
    }

    @Override // com.google.common.collect.CompactHashSet
    void resizeEntries(int newCapacity) {
        super.resizeEntries(newCapacity);
        this.predecessor = java.util.Arrays.copyOf(this.predecessor, newCapacity);
        this.successor = java.util.Arrays.copyOf(this.successor, newCapacity);
    }

    @Override // com.google.common.collect.CompactHashSet
    int firstEntryIndex() {
        return this.firstEntry;
    }

    @Override // com.google.common.collect.CompactHashSet
    int adjustAfterRemove(int indexBeforeRemove, int indexRemoved) {
        return indexBeforeRemove >= size() ? indexRemoved : indexBeforeRemove;
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public java.lang.Object[] toArray() {
        return com.google.common.collect.ObjectArrays.toArrayImpl(this);
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        return (T[]) com.google.common.collect.ObjectArrays.toArrayImpl(this, tArr);
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        this.firstEntry = -2;
        this.lastEntry = -2;
        int[] iArr = this.predecessor;
        if (iArr != null) {
            java.util.Arrays.fill(iArr, 0, size(), 0);
            java.util.Arrays.fill(this.successor, 0, size(), 0);
        }
        super.clear();
    }
}
