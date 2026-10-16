package com.google.gson.internal;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class LinkedHashTreeMap<K, V> extends java.util.AbstractMap<K, V> implements java.io.Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final java.util.Comparator<java.lang.Comparable> NATURAL_ORDER = new java.util.Comparator<java.lang.Comparable>() { // from class: com.google.gson.internal.LinkedHashTreeMap.1
        @Override // java.util.Comparator
        public int compare(java.lang.Comparable a, java.lang.Comparable b) {
            return a.compareTo(b);
        }
    };
    java.util.Comparator<? super K> comparator;
    private com.google.gson.internal.LinkedHashTreeMap<K, V>.EntrySet entrySet;
    final com.google.gson.internal.LinkedHashTreeMap.Node<K, V> header;
    private com.google.gson.internal.LinkedHashTreeMap<K, V>.KeySet keySet;
    int modCount;
    int size;
    com.google.gson.internal.LinkedHashTreeMap.Node<K, V>[] table;
    int threshold;

    public LinkedHashTreeMap() {
        this(NATURAL_ORDER);
    }

    public LinkedHashTreeMap(java.util.Comparator<? super K> comparator) {
        java.util.Comparator<? super K> comparator2;
        this.size = 0;
        this.modCount = 0;
        if (comparator != null) {
            comparator2 = comparator;
        } else {
            comparator2 = NATURAL_ORDER;
        }
        this.comparator = comparator2;
        this.header = new com.google.gson.internal.LinkedHashTreeMap.Node<>();
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V>[] nodeArr = new com.google.gson.internal.LinkedHashTreeMap.Node[16];
        this.table = nodeArr;
        this.threshold = (nodeArr.length / 2) + (nodeArr.length / 4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(java.lang.Object key) {
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> node = findByObject(key);
        if (node != null) {
            return node.value;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(java.lang.Object key) {
        return findByObject(key) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K key, V value) {
        if (key == null) {
            throw new java.lang.NullPointerException("key == null");
        }
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> created = find(key, true);
        V result = created.value;
        created.value = value;
        return result;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        java.util.Arrays.fill(this.table, (java.lang.Object) null);
        this.size = 0;
        this.modCount++;
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> header = this.header;
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> e = header.next;
        while (e != header) {
            com.google.gson.internal.LinkedHashTreeMap.Node<K, V> next = e.next;
            e.prev = null;
            e.next = null;
            e = next;
        }
        header.prev = header;
        header.next = header;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(java.lang.Object key) {
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> node = removeInternalByKey(key);
        if (node != null) {
            return node.value;
        }
        return null;
    }

    com.google.gson.internal.LinkedHashTreeMap.Node<K, V> find(K k, boolean z) {
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> node;
        int i;
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> node2;
        java.lang.Comparable comparable;
        int iCompare;
        java.util.Comparator<? super K> comparator = this.comparator;
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V>[] nodeArr = this.table;
        int iSecondaryHash = secondaryHash(k.hashCode());
        int length = iSecondaryHash & (nodeArr.length - 1);
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> node3 = nodeArr[length];
        if (node3 == null) {
            node = node3;
            i = 0;
        } else {
            if (comparator == NATURAL_ORDER) {
                comparable = (java.lang.Comparable) k;
            } else {
                comparable = null;
            }
            while (true) {
                if (comparable != null) {
                    iCompare = comparable.compareTo(node3.key);
                } else {
                    iCompare = comparator.compare(k, node3.key);
                }
                int i2 = iCompare;
                if (i2 == 0) {
                    return node3;
                }
                com.google.gson.internal.LinkedHashTreeMap.Node<K, V> node4 = i2 < 0 ? node3.left : node3.right;
                if (node4 == null) {
                    node = node3;
                    i = i2;
                    break;
                }
                node3 = node4;
            }
        }
        if (!z) {
            return null;
        }
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> node5 = this.header;
        if (node == null) {
            if (comparator == NATURAL_ORDER && !(k instanceof java.lang.Comparable)) {
                throw new java.lang.ClassCastException(k.getClass().getName() + " is not Comparable");
            }
            node2 = new com.google.gson.internal.LinkedHashTreeMap.Node<>(node, k, iSecondaryHash, node5, node5.prev);
            nodeArr[length] = node2;
        } else {
            node2 = new com.google.gson.internal.LinkedHashTreeMap.Node<>(node, k, iSecondaryHash, node5, node5.prev);
            if (i < 0) {
                node.left = node2;
            } else {
                node.right = node2;
            }
            rebalance(node, true);
        }
        int i3 = this.size;
        this.size = i3 + 1;
        if (i3 > this.threshold) {
            doubleCapacity();
        }
        this.modCount++;
        return node2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    com.google.gson.internal.LinkedHashTreeMap.Node<K, V> findByObject(java.lang.Object obj) {
        if (obj != 0) {
            try {
                return find(obj, false);
            } catch (java.lang.ClassCastException e) {
                return null;
            }
        }
        return null;
    }

    com.google.gson.internal.LinkedHashTreeMap.Node<K, V> findByEntry(java.util.Map.Entry<?, ?> entry) {
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> mine = findByObject(entry.getKey());
        boolean valuesEqual = mine != null && equal(mine.value, entry.getValue());
        if (valuesEqual) {
            return mine;
        }
        return null;
    }

    private boolean equal(java.lang.Object a, java.lang.Object b) {
        return a == b || (a != null && a.equals(b));
    }

    private static int secondaryHash(int h) {
        int h2 = h ^ ((h >>> 20) ^ (h >>> 12));
        return ((h2 >>> 7) ^ h2) ^ (h2 >>> 4);
    }

    void removeInternal(com.google.gson.internal.LinkedHashTreeMap.Node<K, V> node, boolean unlink) {
        if (unlink) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
            node.prev = null;
            node.next = null;
        }
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> left = node.left;
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> right = node.right;
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> originalParent = node.parent;
        if (left != null && right != null) {
            com.google.gson.internal.LinkedHashTreeMap.Node<K, V> adjacent = left.height > right.height ? left.last() : right.first();
            removeInternal(adjacent, false);
            int leftHeight = 0;
            com.google.gson.internal.LinkedHashTreeMap.Node<K, V> left2 = node.left;
            if (left2 != null) {
                leftHeight = left2.height;
                adjacent.left = left2;
                left2.parent = adjacent;
                node.left = null;
            }
            int rightHeight = 0;
            com.google.gson.internal.LinkedHashTreeMap.Node<K, V> right2 = node.right;
            if (right2 != null) {
                rightHeight = right2.height;
                adjacent.right = right2;
                right2.parent = adjacent;
                node.right = null;
            }
            adjacent.height = java.lang.Math.max(leftHeight, rightHeight) + 1;
            replaceInParent(node, adjacent);
            return;
        }
        if (left != null) {
            replaceInParent(node, left);
            node.left = null;
        } else if (right != null) {
            replaceInParent(node, right);
            node.right = null;
        } else {
            replaceInParent(node, null);
        }
        rebalance(originalParent, false);
        this.size--;
        this.modCount++;
    }

    com.google.gson.internal.LinkedHashTreeMap.Node<K, V> removeInternalByKey(java.lang.Object key) {
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> node = findByObject(key);
        if (node != null) {
            removeInternal(node, true);
        }
        return node;
    }

    private void replaceInParent(com.google.gson.internal.LinkedHashTreeMap.Node<K, V> node, com.google.gson.internal.LinkedHashTreeMap.Node<K, V> replacement) {
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> parent = node.parent;
        node.parent = null;
        if (replacement != null) {
            replacement.parent = parent;
        }
        if (parent != null) {
            if (parent.left == node) {
                parent.left = replacement;
                return;
            } else {
                if (parent.right != node) {
                    throw new java.lang.AssertionError();
                }
                parent.right = replacement;
                return;
            }
        }
        int i = node.hash;
        int index = i & (r2.length - 1);
        this.table[index] = replacement;
    }

    private void rebalance(com.google.gson.internal.LinkedHashTreeMap.Node<K, V> unbalanced, boolean insert) {
        int rightLeftHeight;
        for (com.google.gson.internal.LinkedHashTreeMap.Node<K, V> node = unbalanced; node != null; node = node.parent) {
            com.google.gson.internal.LinkedHashTreeMap.Node<K, V> left = node.left;
            com.google.gson.internal.LinkedHashTreeMap.Node<K, V> right = node.right;
            int leftHeight = left != null ? left.height : 0;
            int rightHeight = right != null ? right.height : 0;
            int delta = leftHeight - rightHeight;
            if (delta == -2) {
                com.google.gson.internal.LinkedHashTreeMap.Node<K, V> rightLeft = right.left;
                com.google.gson.internal.LinkedHashTreeMap.Node<K, V> rightRight = right.right;
                int rightRightHeight = rightRight != null ? rightRight.height : 0;
                rightLeftHeight = rightLeft != null ? rightLeft.height : 0;
                int rightDelta = rightLeftHeight - rightRightHeight;
                if (rightDelta == -1 || (rightDelta == 0 && !insert)) {
                    rotateLeft(node);
                } else {
                    if (rightDelta != 1) {
                        throw new java.lang.AssertionError();
                    }
                    rotateRight(right);
                    rotateLeft(node);
                }
                if (insert) {
                    return;
                }
            } else if (delta == 2) {
                com.google.gson.internal.LinkedHashTreeMap.Node<K, V> leftLeft = left.left;
                com.google.gson.internal.LinkedHashTreeMap.Node<K, V> leftRight = left.right;
                int leftRightHeight = leftRight != null ? leftRight.height : 0;
                rightLeftHeight = leftLeft != null ? leftLeft.height : 0;
                int leftDelta = rightLeftHeight - leftRightHeight;
                if (leftDelta == 1 || (leftDelta == 0 && !insert)) {
                    rotateRight(node);
                } else {
                    if (leftDelta != -1) {
                        throw new java.lang.AssertionError();
                    }
                    rotateLeft(left);
                    rotateRight(node);
                }
                if (insert) {
                    return;
                }
            } else if (delta == 0) {
                node.height = leftHeight + 1;
                if (insert) {
                    return;
                }
            } else {
                if (delta != -1 && delta != 1) {
                    throw new java.lang.AssertionError();
                }
                node.height = java.lang.Math.max(leftHeight, rightHeight) + 1;
                if (!insert) {
                    return;
                }
            }
        }
    }

    private void rotateLeft(com.google.gson.internal.LinkedHashTreeMap.Node<K, V> root) {
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> left = root.left;
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> pivot = root.right;
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> pivotLeft = pivot.left;
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> pivotRight = pivot.right;
        root.right = pivotLeft;
        if (pivotLeft != null) {
            pivotLeft.parent = root;
        }
        replaceInParent(root, pivot);
        pivot.left = root;
        root.parent = pivot;
        root.height = java.lang.Math.max(left != null ? left.height : 0, pivotLeft != null ? pivotLeft.height : 0) + 1;
        pivot.height = java.lang.Math.max(root.height, pivotRight != null ? pivotRight.height : 0) + 1;
    }

    private void rotateRight(com.google.gson.internal.LinkedHashTreeMap.Node<K, V> root) {
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> pivot = root.left;
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> right = root.right;
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> pivotLeft = pivot.left;
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> pivotRight = pivot.right;
        root.left = pivotRight;
        if (pivotRight != null) {
            pivotRight.parent = root;
        }
        replaceInParent(root, pivot);
        pivot.right = root;
        root.parent = pivot;
        root.height = java.lang.Math.max(right != null ? right.height : 0, pivotRight != null ? pivotRight.height : 0) + 1;
        pivot.height = java.lang.Math.max(root.height, pivotLeft != null ? pivotLeft.height : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public java.util.Set<java.util.Map.Entry<K, V>> entrySet() {
        com.google.gson.internal.LinkedHashTreeMap<K, V>.EntrySet result = this.entrySet;
        if (result != null) {
            return result;
        }
        com.google.gson.internal.LinkedHashTreeMap<K, V>.EntrySet entrySet = new com.google.gson.internal.LinkedHashTreeMap.EntrySet();
        this.entrySet = entrySet;
        return entrySet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public java.util.Set<K> keySet() {
        com.google.gson.internal.LinkedHashTreeMap<K, V>.KeySet result = this.keySet;
        if (result != null) {
            return result;
        }
        com.google.gson.internal.LinkedHashTreeMap<K, V>.KeySet keySet = new com.google.gson.internal.LinkedHashTreeMap.KeySet();
        this.keySet = keySet;
        return keySet;
    }

    static final class Node<K, V> implements java.util.Map.Entry<K, V> {
        final int hash;
        int height;
        final K key;
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> left;
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> next;
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> parent;
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> prev;
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> right;
        V value;

        Node() {
            this.key = null;
            this.hash = -1;
            this.prev = this;
            this.next = this;
        }

        Node(com.google.gson.internal.LinkedHashTreeMap.Node<K, V> parent, K key, int hash, com.google.gson.internal.LinkedHashTreeMap.Node<K, V> next, com.google.gson.internal.LinkedHashTreeMap.Node<K, V> prev) {
            this.parent = parent;
            this.key = key;
            this.hash = hash;
            this.height = 1;
            this.next = next;
            this.prev = prev;
            prev.next = this;
            next.prev = this;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.value;
        }

        @Override // java.util.Map.Entry
        public V setValue(V value) {
            V oldValue = this.value;
            this.value = value;
            return oldValue;
        }

        @Override // java.util.Map.Entry
        public boolean equals(java.lang.Object o) {
            if (!(o instanceof java.util.Map.Entry)) {
                return false;
            }
            java.util.Map.Entry other = (java.util.Map.Entry) o;
            K k = this.key;
            if (k == null) {
                if (other.getKey() != null) {
                    return false;
                }
            } else if (!k.equals(other.getKey())) {
                return false;
            }
            V v = this.value;
            if (v == null) {
                if (other.getValue() != null) {
                    return false;
                }
            } else if (!v.equals(other.getValue())) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k = this.key;
            int iHashCode = k == null ? 0 : k.hashCode();
            V v = this.value;
            return iHashCode ^ (v != null ? v.hashCode() : 0);
        }

        public java.lang.String toString() {
            return this.key + "=" + this.value;
        }

        public com.google.gson.internal.LinkedHashTreeMap.Node<K, V> first() {
            com.google.gson.internal.LinkedHashTreeMap.Node<K, V> node = this;
            com.google.gson.internal.LinkedHashTreeMap.Node<K, V> child = node.left;
            while (child != null) {
                node = child;
                child = node.left;
            }
            return node;
        }

        public com.google.gson.internal.LinkedHashTreeMap.Node<K, V> last() {
            com.google.gson.internal.LinkedHashTreeMap.Node<K, V> node = this;
            com.google.gson.internal.LinkedHashTreeMap.Node<K, V> child = node.right;
            while (child != null) {
                node = child;
                child = node.right;
            }
            return node;
        }
    }

    private void doubleCapacity() {
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V>[] nodeArrDoubleCapacity = doubleCapacity(this.table);
        this.table = nodeArrDoubleCapacity;
        this.threshold = (nodeArrDoubleCapacity.length / 2) + (nodeArrDoubleCapacity.length / 4);
    }

    static <K, V> com.google.gson.internal.LinkedHashTreeMap.Node<K, V>[] doubleCapacity(com.google.gson.internal.LinkedHashTreeMap.Node<K, V>[] oldTable) {
        int oldCapacity = oldTable.length;
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V>[] newTable = new com.google.gson.internal.LinkedHashTreeMap.Node[oldCapacity * 2];
        com.google.gson.internal.LinkedHashTreeMap.AvlIterator<K, V> iterator = new com.google.gson.internal.LinkedHashTreeMap.AvlIterator<>();
        com.google.gson.internal.LinkedHashTreeMap.AvlBuilder<K, V> leftBuilder = new com.google.gson.internal.LinkedHashTreeMap.AvlBuilder<>();
        com.google.gson.internal.LinkedHashTreeMap.AvlBuilder<K, V> rightBuilder = new com.google.gson.internal.LinkedHashTreeMap.AvlBuilder<>();
        for (int i = 0; i < oldCapacity; i++) {
            com.google.gson.internal.LinkedHashTreeMap.Node<K, V> root = oldTable[i];
            if (root != null) {
                iterator.reset(root);
                int leftSize = 0;
                int rightSize = 0;
                while (true) {
                    com.google.gson.internal.LinkedHashTreeMap.Node<K, V> node = iterator.next();
                    if (node == null) {
                        break;
                    }
                    if ((node.hash & oldCapacity) == 0) {
                        leftSize++;
                    } else {
                        rightSize++;
                    }
                }
                leftBuilder.reset(leftSize);
                rightBuilder.reset(rightSize);
                iterator.reset(root);
                while (true) {
                    com.google.gson.internal.LinkedHashTreeMap.Node<K, V> node2 = iterator.next();
                    if (node2 == null) {
                        break;
                    }
                    if ((node2.hash & oldCapacity) == 0) {
                        leftBuilder.add(node2);
                    } else {
                        rightBuilder.add(node2);
                    }
                }
                newTable[i] = leftSize > 0 ? leftBuilder.root() : null;
                newTable[i + oldCapacity] = rightSize > 0 ? rightBuilder.root() : null;
            }
        }
        return newTable;
    }

    static class AvlIterator<K, V> {
        private com.google.gson.internal.LinkedHashTreeMap.Node<K, V> stackTop;

        AvlIterator() {
        }

        void reset(com.google.gson.internal.LinkedHashTreeMap.Node<K, V> root) {
            com.google.gson.internal.LinkedHashTreeMap.Node<K, V> stackTop = null;
            for (com.google.gson.internal.LinkedHashTreeMap.Node<K, V> n = root; n != null; n = n.left) {
                n.parent = stackTop;
                stackTop = n;
            }
            this.stackTop = stackTop;
        }

        public com.google.gson.internal.LinkedHashTreeMap.Node<K, V> next() {
            com.google.gson.internal.LinkedHashTreeMap.Node<K, V> stackTop = this.stackTop;
            if (stackTop == null) {
                return null;
            }
            com.google.gson.internal.LinkedHashTreeMap.Node<K, V> stackTop2 = stackTop.parent;
            stackTop.parent = null;
            for (com.google.gson.internal.LinkedHashTreeMap.Node<K, V> n = stackTop.right; n != null; n = n.left) {
                n.parent = stackTop2;
                stackTop2 = n;
            }
            this.stackTop = stackTop2;
            return stackTop;
        }
    }

    static final class AvlBuilder<K, V> {
        private int leavesSkipped;
        private int leavesToSkip;
        private int size;
        private com.google.gson.internal.LinkedHashTreeMap.Node<K, V> stack;

        AvlBuilder() {
        }

        void reset(int targetSize) {
            int treeCapacity = (java.lang.Integer.highestOneBit(targetSize) * 2) - 1;
            this.leavesToSkip = treeCapacity - targetSize;
            this.size = 0;
            this.leavesSkipped = 0;
            this.stack = null;
        }

        void add(com.google.gson.internal.LinkedHashTreeMap.Node<K, V> node) {
            node.right = null;
            node.parent = null;
            node.left = null;
            node.height = 1;
            int i = this.leavesToSkip;
            if (i > 0) {
                int i2 = this.size;
                if ((i2 & 1) == 0) {
                    this.size = i2 + 1;
                    this.leavesToSkip = i - 1;
                    this.leavesSkipped++;
                }
            }
            node.parent = this.stack;
            this.stack = node;
            int i3 = this.size + 1;
            this.size = i3;
            int i4 = this.leavesToSkip;
            if (i4 > 0 && (i3 & 1) == 0) {
                this.size = i3 + 1;
                this.leavesToSkip = i4 - 1;
                this.leavesSkipped++;
            }
            for (int scale = 4; (this.size & (scale - 1)) == scale - 1; scale *= 2) {
                int i5 = this.leavesSkipped;
                if (i5 != 0) {
                    if (i5 == 1) {
                        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> right = this.stack;
                        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> center = right.parent;
                        this.stack = center;
                        center.right = right;
                        center.height = right.height + 1;
                        right.parent = center;
                        this.leavesSkipped = 0;
                    } else if (i5 == 2) {
                        this.leavesSkipped = 0;
                    }
                } else {
                    com.google.gson.internal.LinkedHashTreeMap.Node<K, V> right2 = this.stack;
                    com.google.gson.internal.LinkedHashTreeMap.Node<K, V> center2 = right2.parent;
                    com.google.gson.internal.LinkedHashTreeMap.Node<K, V> left = center2.parent;
                    center2.parent = left.parent;
                    this.stack = center2;
                    center2.left = left;
                    center2.right = right2;
                    center2.height = right2.height + 1;
                    left.parent = center2;
                    right2.parent = center2;
                }
            }
        }

        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> root() {
            com.google.gson.internal.LinkedHashTreeMap.Node<K, V> stackTop = this.stack;
            if (stackTop.parent != null) {
                throw new java.lang.IllegalStateException();
            }
            return stackTop;
        }
    }

    private abstract class LinkedTreeMapIterator<T> implements java.util.Iterator<T> {
        int expectedModCount;
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> lastReturned = null;
        com.google.gson.internal.LinkedHashTreeMap.Node<K, V> next;

        LinkedTreeMapIterator() {
            this.next = com.google.gson.internal.LinkedHashTreeMap.this.header.next;
            this.expectedModCount = com.google.gson.internal.LinkedHashTreeMap.this.modCount;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.next != com.google.gson.internal.LinkedHashTreeMap.this.header;
        }

        final com.google.gson.internal.LinkedHashTreeMap.Node<K, V> nextNode() {
            com.google.gson.internal.LinkedHashTreeMap.Node<K, V> e = this.next;
            if (e == com.google.gson.internal.LinkedHashTreeMap.this.header) {
                throw new java.util.NoSuchElementException();
            }
            if (com.google.gson.internal.LinkedHashTreeMap.this.modCount != this.expectedModCount) {
                throw new java.util.ConcurrentModificationException();
            }
            this.next = e.next;
            this.lastReturned = e;
            return e;
        }

        @Override // java.util.Iterator
        public final void remove() {
            com.google.gson.internal.LinkedHashTreeMap.Node<K, V> node = this.lastReturned;
            if (node == null) {
                throw new java.lang.IllegalStateException();
            }
            com.google.gson.internal.LinkedHashTreeMap.this.removeInternal(node, true);
            this.lastReturned = null;
            this.expectedModCount = com.google.gson.internal.LinkedHashTreeMap.this.modCount;
        }
    }

    final class EntrySet extends java.util.AbstractSet<java.util.Map.Entry<K, V>> {
        EntrySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return com.google.gson.internal.LinkedHashTreeMap.this.size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public java.util.Iterator<java.util.Map.Entry<K, V>> iterator() {
            return new com.google.gson.internal.LinkedHashTreeMap<K, V>.LinkedTreeMapIterator<java.util.Map.Entry<K, V>>() { // from class: com.google.gson.internal.LinkedHashTreeMap.EntrySet.1
                {
                    com.google.gson.internal.LinkedHashTreeMap linkedHashTreeMap = com.google.gson.internal.LinkedHashTreeMap.this;
                }

                @Override // java.util.Iterator
                public java.util.Map.Entry<K, V> next() {
                    return nextNode();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(java.lang.Object o) {
            return (o instanceof java.util.Map.Entry) && com.google.gson.internal.LinkedHashTreeMap.this.findByEntry((java.util.Map.Entry) o) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(java.lang.Object o) {
            com.google.gson.internal.LinkedHashTreeMap.Node<K, V> node;
            if (!(o instanceof java.util.Map.Entry) || (node = com.google.gson.internal.LinkedHashTreeMap.this.findByEntry((java.util.Map.Entry) o)) == null) {
                return false;
            }
            com.google.gson.internal.LinkedHashTreeMap.this.removeInternal(node, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            com.google.gson.internal.LinkedHashTreeMap.this.clear();
        }
    }

    final class KeySet extends java.util.AbstractSet<K> {
        KeySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return com.google.gson.internal.LinkedHashTreeMap.this.size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public java.util.Iterator<K> iterator() {
            return new com.google.gson.internal.LinkedHashTreeMap<K, V>.LinkedTreeMapIterator<K>() { // from class: com.google.gson.internal.LinkedHashTreeMap.KeySet.1
                {
                    com.google.gson.internal.LinkedHashTreeMap linkedHashTreeMap = com.google.gson.internal.LinkedHashTreeMap.this;
                }

                @Override // java.util.Iterator
                public K next() {
                    return nextNode().key;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(java.lang.Object o) {
            return com.google.gson.internal.LinkedHashTreeMap.this.containsKey(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(java.lang.Object key) {
            return com.google.gson.internal.LinkedHashTreeMap.this.removeInternalByKey(key) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            com.google.gson.internal.LinkedHashTreeMap.this.clear();
        }
    }

    private java.lang.Object writeReplace() throws java.io.ObjectStreamException {
        return new java.util.LinkedHashMap(this);
    }
}
