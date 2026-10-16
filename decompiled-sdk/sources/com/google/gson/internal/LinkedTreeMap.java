package com.google.gson.internal;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class LinkedTreeMap<K, V> extends java.util.AbstractMap<K, V> implements java.io.Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final java.util.Comparator<java.lang.Comparable> NATURAL_ORDER = new java.util.Comparator<java.lang.Comparable>() { // from class: com.google.gson.internal.LinkedTreeMap.1
        @Override // java.util.Comparator
        public int compare(java.lang.Comparable a, java.lang.Comparable b) {
            return a.compareTo(b);
        }
    };
    java.util.Comparator<? super K> comparator;
    private com.google.gson.internal.LinkedTreeMap<K, V>.EntrySet entrySet;
    final com.google.gson.internal.LinkedTreeMap.Node<K, V> header;
    private com.google.gson.internal.LinkedTreeMap<K, V>.KeySet keySet;
    int modCount;
    com.google.gson.internal.LinkedTreeMap.Node<K, V> root;
    int size;

    public LinkedTreeMap() {
        this(NATURAL_ORDER);
    }

    public LinkedTreeMap(java.util.Comparator<? super K> comparator) {
        java.util.Comparator<? super K> comparator2;
        this.size = 0;
        this.modCount = 0;
        this.header = new com.google.gson.internal.LinkedTreeMap.Node<>();
        if (comparator != null) {
            comparator2 = comparator;
        } else {
            comparator2 = NATURAL_ORDER;
        }
        this.comparator = comparator2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(java.lang.Object key) {
        com.google.gson.internal.LinkedTreeMap.Node<K, V> node = findByObject(key);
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
        com.google.gson.internal.LinkedTreeMap.Node<K, V> created = find(key, true);
        V result = created.value;
        created.value = value;
        return result;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.root = null;
        this.size = 0;
        this.modCount++;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> header = this.header;
        header.prev = header;
        header.next = header;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(java.lang.Object key) {
        com.google.gson.internal.LinkedTreeMap.Node<K, V> node = removeInternalByKey(key);
        if (node != null) {
            return node.value;
        }
        return null;
    }

    com.google.gson.internal.LinkedTreeMap.Node<K, V> find(K k, boolean z) {
        com.google.gson.internal.LinkedTreeMap.Node<K, V> node;
        java.lang.Comparable comparable;
        int iCompare;
        java.util.Comparator<? super K> comparator = this.comparator;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> node2 = this.root;
        int i = 0;
        if (node2 != null) {
            if (comparator == NATURAL_ORDER) {
                comparable = (java.lang.Comparable) k;
            } else {
                comparable = null;
            }
            while (true) {
                if (comparable != null) {
                    iCompare = comparable.compareTo(node2.key);
                } else {
                    iCompare = comparator.compare(k, node2.key);
                }
                i = iCompare;
                if (i == 0) {
                    return node2;
                }
                com.google.gson.internal.LinkedTreeMap.Node<K, V> node3 = i < 0 ? node2.left : node2.right;
                if (node3 == null) {
                    break;
                }
                node2 = node3;
            }
        }
        if (!z) {
            return null;
        }
        com.google.gson.internal.LinkedTreeMap.Node<K, V> node4 = this.header;
        if (node2 == null) {
            if (comparator == NATURAL_ORDER && !(k instanceof java.lang.Comparable)) {
                throw new java.lang.ClassCastException(k.getClass().getName() + " is not Comparable");
            }
            node = new com.google.gson.internal.LinkedTreeMap.Node<>(node2, k, node4, node4.prev);
            this.root = node;
        } else {
            node = new com.google.gson.internal.LinkedTreeMap.Node<>(node2, k, node4, node4.prev);
            if (i < 0) {
                node2.left = node;
            } else {
                node2.right = node;
            }
            rebalance(node2, true);
        }
        this.size++;
        this.modCount++;
        return node;
    }

    /* JADX WARN: Multi-variable type inference failed */
    com.google.gson.internal.LinkedTreeMap.Node<K, V> findByObject(java.lang.Object obj) {
        if (obj != 0) {
            try {
                return find(obj, false);
            } catch (java.lang.ClassCastException e) {
                return null;
            }
        }
        return null;
    }

    com.google.gson.internal.LinkedTreeMap.Node<K, V> findByEntry(java.util.Map.Entry<?, ?> entry) {
        com.google.gson.internal.LinkedTreeMap.Node<K, V> mine = findByObject(entry.getKey());
        boolean valuesEqual = mine != null && equal(mine.value, entry.getValue());
        if (valuesEqual) {
            return mine;
        }
        return null;
    }

    private boolean equal(java.lang.Object a, java.lang.Object b) {
        return a == b || (a != null && a.equals(b));
    }

    void removeInternal(com.google.gson.internal.LinkedTreeMap.Node<K, V> node, boolean unlink) {
        if (unlink) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }
        com.google.gson.internal.LinkedTreeMap.Node<K, V> left = node.left;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> right = node.right;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> originalParent = node.parent;
        if (left != null && right != null) {
            com.google.gson.internal.LinkedTreeMap.Node<K, V> adjacent = left.height > right.height ? left.last() : right.first();
            removeInternal(adjacent, false);
            int leftHeight = 0;
            com.google.gson.internal.LinkedTreeMap.Node<K, V> left2 = node.left;
            if (left2 != null) {
                leftHeight = left2.height;
                adjacent.left = left2;
                left2.parent = adjacent;
                node.left = null;
            }
            int rightHeight = 0;
            com.google.gson.internal.LinkedTreeMap.Node<K, V> right2 = node.right;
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

    com.google.gson.internal.LinkedTreeMap.Node<K, V> removeInternalByKey(java.lang.Object key) {
        com.google.gson.internal.LinkedTreeMap.Node<K, V> node = findByObject(key);
        if (node != null) {
            removeInternal(node, true);
        }
        return node;
    }

    private void replaceInParent(com.google.gson.internal.LinkedTreeMap.Node<K, V> node, com.google.gson.internal.LinkedTreeMap.Node<K, V> replacement) {
        com.google.gson.internal.LinkedTreeMap.Node<K, V> parent = node.parent;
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
        this.root = replacement;
    }

    private void rebalance(com.google.gson.internal.LinkedTreeMap.Node<K, V> unbalanced, boolean insert) {
        int rightLeftHeight;
        for (com.google.gson.internal.LinkedTreeMap.Node<K, V> node = unbalanced; node != null; node = node.parent) {
            com.google.gson.internal.LinkedTreeMap.Node<K, V> left = node.left;
            com.google.gson.internal.LinkedTreeMap.Node<K, V> right = node.right;
            int leftHeight = left != null ? left.height : 0;
            int rightHeight = right != null ? right.height : 0;
            int delta = leftHeight - rightHeight;
            if (delta == -2) {
                com.google.gson.internal.LinkedTreeMap.Node<K, V> rightLeft = right.left;
                com.google.gson.internal.LinkedTreeMap.Node<K, V> rightRight = right.right;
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
                com.google.gson.internal.LinkedTreeMap.Node<K, V> leftLeft = left.left;
                com.google.gson.internal.LinkedTreeMap.Node<K, V> leftRight = left.right;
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

    private void rotateLeft(com.google.gson.internal.LinkedTreeMap.Node<K, V> root) {
        com.google.gson.internal.LinkedTreeMap.Node<K, V> left = root.left;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> pivot = root.right;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> pivotLeft = pivot.left;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> pivotRight = pivot.right;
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

    private void rotateRight(com.google.gson.internal.LinkedTreeMap.Node<K, V> root) {
        com.google.gson.internal.LinkedTreeMap.Node<K, V> pivot = root.left;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> right = root.right;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> pivotLeft = pivot.left;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> pivotRight = pivot.right;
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
        com.google.gson.internal.LinkedTreeMap<K, V>.EntrySet result = this.entrySet;
        if (result != null) {
            return result;
        }
        com.google.gson.internal.LinkedTreeMap<K, V>.EntrySet entrySet = new com.google.gson.internal.LinkedTreeMap.EntrySet();
        this.entrySet = entrySet;
        return entrySet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public java.util.Set<K> keySet() {
        com.google.gson.internal.LinkedTreeMap<K, V>.KeySet result = this.keySet;
        if (result != null) {
            return result;
        }
        com.google.gson.internal.LinkedTreeMap<K, V>.KeySet keySet = new com.google.gson.internal.LinkedTreeMap.KeySet();
        this.keySet = keySet;
        return keySet;
    }

    static final class Node<K, V> implements java.util.Map.Entry<K, V> {
        int height;
        final K key;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> left;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> next;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> parent;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> prev;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> right;
        V value;

        Node() {
            this.key = null;
            this.prev = this;
            this.next = this;
        }

        Node(com.google.gson.internal.LinkedTreeMap.Node<K, V> parent, K key, com.google.gson.internal.LinkedTreeMap.Node<K, V> next, com.google.gson.internal.LinkedTreeMap.Node<K, V> prev) {
            this.parent = parent;
            this.key = key;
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

        public com.google.gson.internal.LinkedTreeMap.Node<K, V> first() {
            com.google.gson.internal.LinkedTreeMap.Node<K, V> node = this;
            com.google.gson.internal.LinkedTreeMap.Node<K, V> child = node.left;
            while (child != null) {
                node = child;
                child = node.left;
            }
            return node;
        }

        public com.google.gson.internal.LinkedTreeMap.Node<K, V> last() {
            com.google.gson.internal.LinkedTreeMap.Node<K, V> node = this;
            com.google.gson.internal.LinkedTreeMap.Node<K, V> child = node.right;
            while (child != null) {
                node = child;
                child = node.right;
            }
            return node;
        }
    }

    private abstract class LinkedTreeMapIterator<T> implements java.util.Iterator<T> {
        int expectedModCount;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> lastReturned = null;
        com.google.gson.internal.LinkedTreeMap.Node<K, V> next;

        LinkedTreeMapIterator() {
            this.next = com.google.gson.internal.LinkedTreeMap.this.header.next;
            this.expectedModCount = com.google.gson.internal.LinkedTreeMap.this.modCount;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.next != com.google.gson.internal.LinkedTreeMap.this.header;
        }

        final com.google.gson.internal.LinkedTreeMap.Node<K, V> nextNode() {
            com.google.gson.internal.LinkedTreeMap.Node<K, V> e = this.next;
            if (e == com.google.gson.internal.LinkedTreeMap.this.header) {
                throw new java.util.NoSuchElementException();
            }
            if (com.google.gson.internal.LinkedTreeMap.this.modCount != this.expectedModCount) {
                throw new java.util.ConcurrentModificationException();
            }
            this.next = e.next;
            this.lastReturned = e;
            return e;
        }

        @Override // java.util.Iterator
        public final void remove() {
            com.google.gson.internal.LinkedTreeMap.Node<K, V> node = this.lastReturned;
            if (node == null) {
                throw new java.lang.IllegalStateException();
            }
            com.google.gson.internal.LinkedTreeMap.this.removeInternal(node, true);
            this.lastReturned = null;
            this.expectedModCount = com.google.gson.internal.LinkedTreeMap.this.modCount;
        }
    }

    class EntrySet extends java.util.AbstractSet<java.util.Map.Entry<K, V>> {
        EntrySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return com.google.gson.internal.LinkedTreeMap.this.size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public java.util.Iterator<java.util.Map.Entry<K, V>> iterator() {
            return new com.google.gson.internal.LinkedTreeMap<K, V>.LinkedTreeMapIterator<java.util.Map.Entry<K, V>>() { // from class: com.google.gson.internal.LinkedTreeMap.EntrySet.1
                {
                    com.google.gson.internal.LinkedTreeMap linkedTreeMap = com.google.gson.internal.LinkedTreeMap.this;
                }

                @Override // java.util.Iterator
                public java.util.Map.Entry<K, V> next() {
                    return nextNode();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(java.lang.Object o) {
            return (o instanceof java.util.Map.Entry) && com.google.gson.internal.LinkedTreeMap.this.findByEntry((java.util.Map.Entry) o) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(java.lang.Object o) {
            com.google.gson.internal.LinkedTreeMap.Node<K, V> node;
            if (!(o instanceof java.util.Map.Entry) || (node = com.google.gson.internal.LinkedTreeMap.this.findByEntry((java.util.Map.Entry) o)) == null) {
                return false;
            }
            com.google.gson.internal.LinkedTreeMap.this.removeInternal(node, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            com.google.gson.internal.LinkedTreeMap.this.clear();
        }
    }

    final class KeySet extends java.util.AbstractSet<K> {
        KeySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return com.google.gson.internal.LinkedTreeMap.this.size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public java.util.Iterator<K> iterator() {
            return new com.google.gson.internal.LinkedTreeMap<K, V>.LinkedTreeMapIterator<K>() { // from class: com.google.gson.internal.LinkedTreeMap.KeySet.1
                {
                    com.google.gson.internal.LinkedTreeMap linkedTreeMap = com.google.gson.internal.LinkedTreeMap.this;
                }

                @Override // java.util.Iterator
                public K next() {
                    return nextNode().key;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(java.lang.Object o) {
            return com.google.gson.internal.LinkedTreeMap.this.containsKey(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(java.lang.Object key) {
            return com.google.gson.internal.LinkedTreeMap.this.removeInternalByKey(key) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            com.google.gson.internal.LinkedTreeMap.this.clear();
        }
    }

    private java.lang.Object writeReplace() throws java.io.ObjectStreamException {
        return new java.util.LinkedHashMap(this);
    }
}
