package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class LexicographicalOrdering<T> extends com.google.common.collect.Ordering<java.lang.Iterable<T>> implements java.io.Serializable {
    private static final long serialVersionUID = 0;
    final java.util.Comparator<? super T> elementOrder;

    LexicographicalOrdering(java.util.Comparator<? super T> elementOrder) {
        this.elementOrder = elementOrder;
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(java.lang.Iterable<T> leftIterable, java.lang.Iterable<T> rightIterable) {
        java.util.Iterator<T> left = leftIterable.iterator();
        java.util.Iterator<T> right = rightIterable.iterator();
        while (left.hasNext()) {
            if (!right.hasNext()) {
                return 1;
            }
            int result = this.elementOrder.compare(left.next(), right.next());
            if (result != 0) {
                return result;
            }
        }
        if (right.hasNext()) {
            return -1;
        }
        return 0;
    }

    @Override // java.util.Comparator
    public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof com.google.common.collect.LexicographicalOrdering) {
            com.google.common.collect.LexicographicalOrdering<?> that = (com.google.common.collect.LexicographicalOrdering) object;
            return this.elementOrder.equals(that.elementOrder);
        }
        return false;
    }

    public int hashCode() {
        return this.elementOrder.hashCode() ^ 2075626741;
    }

    public java.lang.String toString() {
        java.lang.String strValueOf = java.lang.String.valueOf(this.elementOrder);
        return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 18).append(strValueOf).append(".lexicographical()").toString();
    }
}
