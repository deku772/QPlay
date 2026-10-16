package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class CartesianList<E> extends java.util.AbstractList<java.util.List<E>> implements java.util.RandomAccess {
    private final transient com.google.common.collect.ImmutableList<java.util.List<E>> axes;
    private final transient int[] axesSizeProduct;

    static <E> java.util.List<java.util.List<E>> create(java.util.List<? extends java.util.List<? extends E>> lists) {
        com.google.common.collect.ImmutableList.Builder<java.util.List<E>> axesBuilder = new com.google.common.collect.ImmutableList.Builder<>(lists.size());
        for (java.util.List<? extends E> list : lists) {
            java.util.List<E> copy = com.google.common.collect.ImmutableList.copyOf((java.util.Collection) list);
            if (copy.isEmpty()) {
                return com.google.common.collect.ImmutableList.of();
            }
            axesBuilder.add((com.google.common.collect.ImmutableList.Builder<java.util.List<E>>) copy);
        }
        return new com.google.common.collect.CartesianList(axesBuilder.build());
    }

    CartesianList(com.google.common.collect.ImmutableList<java.util.List<E>> axes) {
        this.axes = axes;
        int[] axesSizeProduct = new int[axes.size() + 1];
        axesSizeProduct[axes.size()] = 1;
        try {
            for (int i = axes.size() - 1; i >= 0; i--) {
                axesSizeProduct[i] = com.google.common.math.IntMath.checkedMultiply(axesSizeProduct[i + 1], axes.get(i).size());
            }
            this.axesSizeProduct = axesSizeProduct;
        } catch (java.lang.ArithmeticException e) {
            throw new java.lang.IllegalArgumentException("Cartesian product too large; must have size at most Integer.MAX_VALUE");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getAxisIndexForProductIndex(int index, int axis) {
        return (index / this.axesSizeProduct[axis + 1]) % this.axes.get(axis).size();
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(java.lang.Object o) {
        if (!(o instanceof java.util.List)) {
            return -1;
        }
        java.util.List<?> list = (java.util.List) o;
        if (list.size() != this.axes.size()) {
            return -1;
        }
        java.util.ListIterator<E> listIterator = list.listIterator();
        int computedIndex = 0;
        while (listIterator.hasNext()) {
            int axisIndex = listIterator.nextIndex();
            int elemIndex = this.axes.get(axisIndex).indexOf(listIterator.next());
            if (elemIndex == -1) {
                return -1;
            }
            computedIndex += this.axesSizeProduct[axisIndex + 1] * elemIndex;
        }
        return computedIndex;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(java.lang.Object o) {
        if (!(o instanceof java.util.List)) {
            return -1;
        }
        java.util.List<?> list = (java.util.List) o;
        if (list.size() != this.axes.size()) {
            return -1;
        }
        java.util.ListIterator<E> listIterator = list.listIterator();
        int computedIndex = 0;
        while (listIterator.hasNext()) {
            int axisIndex = listIterator.nextIndex();
            int elemIndex = this.axes.get(axisIndex).lastIndexOf(listIterator.next());
            if (elemIndex == -1) {
                return -1;
            }
            computedIndex += this.axesSizeProduct[axisIndex + 1] * elemIndex;
        }
        return computedIndex;
    }

    @Override // java.util.AbstractList, java.util.List
    public com.google.common.collect.ImmutableList<E> get(final int index) {
        com.google.common.base.Preconditions.checkElementIndex(index, size());
        return new com.google.common.collect.ImmutableList<E>() { // from class: com.google.common.collect.CartesianList.1
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return com.google.common.collect.CartesianList.this.axes.size();
            }

            @Override // java.util.List
            public E get(int i) {
                com.google.common.base.Preconditions.checkElementIndex(i, size());
                return (E) ((java.util.List) com.google.common.collect.CartesianList.this.axes.get(i)).get(com.google.common.collect.CartesianList.this.getAxisIndexForProductIndex(index, i));
            }

            @Override // com.google.common.collect.ImmutableCollection
            boolean isPartialView() {
                return true;
            }
        };
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.axesSizeProduct[0];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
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
}
