package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class RegularImmutableMultiset<E> extends com.google.common.collect.ImmutableMultiset<E> {
    static final com.google.common.collect.RegularImmutableMultiset<java.lang.Object> EMPTY = new com.google.common.collect.RegularImmutableMultiset<>(com.google.common.collect.ObjectCountHashMap.create());
    final transient com.google.common.collect.ObjectCountHashMap<E> contents;

    @com.google.errorprone.annotations.concurrent.LazyInit
    private transient com.google.common.collect.ImmutableSet<E> elementSet;
    private final transient int size;

    RegularImmutableMultiset(com.google.common.collect.ObjectCountHashMap<E> contents) {
        this.contents = contents;
        long size = 0;
        for (int i = 0; i < contents.size(); i++) {
            size += contents.getValue(i);
        }
        int i2 = com.google.common.primitives.Ints.saturatedCast(size);
        this.size = i2;
    }

    @Override // com.google.common.collect.ImmutableCollection
    boolean isPartialView() {
        return false;
    }

    @Override // com.google.common.collect.Multiset
    public int count(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object element) {
        return this.contents.get(element);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public int size() {
        return this.size;
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.Multiset
    public com.google.common.collect.ImmutableSet<E> elementSet() {
        com.google.common.collect.ImmutableSet<E> result = this.elementSet;
        if (result != null) {
            return result;
        }
        com.google.common.collect.RegularImmutableMultiset.ElementSet elementSet = new com.google.common.collect.RegularImmutableMultiset.ElementSet();
        this.elementSet = elementSet;
        return elementSet;
    }

    private final class ElementSet extends com.google.common.collect.IndexedImmutableSet<E> {
        private ElementSet() {
        }

        @Override // com.google.common.collect.IndexedImmutableSet
        E get(int index) {
            return com.google.common.collect.RegularImmutableMultiset.this.contents.getKey(index);
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
            return com.google.common.collect.RegularImmutableMultiset.this.contains(object);
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return com.google.common.collect.RegularImmutableMultiset.this.contents.size();
        }
    }

    @Override // com.google.common.collect.ImmutableMultiset
    com.google.common.collect.Multiset.Entry<E> getEntry(int index) {
        return this.contents.getEntry(index);
    }

    private static class SerializedForm implements java.io.Serializable {
        private static final long serialVersionUID = 0;
        final int[] counts;
        final java.lang.Object[] elements;

        SerializedForm(com.google.common.collect.Multiset<?> multiset) {
            int distinct = multiset.entrySet().size();
            this.elements = new java.lang.Object[distinct];
            this.counts = new int[distinct];
            int i = 0;
            for (com.google.common.collect.Multiset.Entry<?> entry : multiset.entrySet()) {
                this.elements[i] = entry.getElement();
                this.counts[i] = entry.getCount();
                i++;
            }
        }

        java.lang.Object readResolve() {
            com.google.common.collect.ImmutableMultiset.Builder<java.lang.Object> builder = new com.google.common.collect.ImmutableMultiset.Builder<>(this.elements.length);
            int i = 0;
            while (true) {
                java.lang.Object[] objArr = this.elements;
                if (i < objArr.length) {
                    builder.addCopies(objArr[i], this.counts[i]);
                    i++;
                } else {
                    return builder.build();
                }
            }
        }
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
    java.lang.Object writeReplace() {
        return new com.google.common.collect.RegularImmutableMultiset.SerializedForm(this);
    }
}
