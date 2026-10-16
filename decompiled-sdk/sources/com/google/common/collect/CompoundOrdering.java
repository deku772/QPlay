package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class CompoundOrdering<T> extends com.google.common.collect.Ordering<T> implements java.io.Serializable {
    private static final long serialVersionUID = 0;
    final java.util.Comparator<? super T>[] comparators;

    CompoundOrdering(java.util.Comparator<? super T> primary, java.util.Comparator<? super T> secondary) {
        this.comparators = new java.util.Comparator[]{primary, secondary};
    }

    CompoundOrdering(java.lang.Iterable<? extends java.util.Comparator<? super T>> comparators) {
        this.comparators = (java.util.Comparator[]) com.google.common.collect.Iterables.toArray(comparators, new java.util.Comparator[0]);
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(T left, T right) {
        int i = 0;
        while (true) {
            java.util.Comparator<? super T>[] comparatorArr = this.comparators;
            if (i < comparatorArr.length) {
                int result = comparatorArr[i].compare(left, right);
                if (result == 0) {
                    i++;
                } else {
                    return result;
                }
            } else {
                return 0;
            }
        }
    }

    @Override // java.util.Comparator
    public boolean equals(java.lang.Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof com.google.common.collect.CompoundOrdering) {
            com.google.common.collect.CompoundOrdering<?> that = (com.google.common.collect.CompoundOrdering) object;
            return java.util.Arrays.equals(this.comparators, that.comparators);
        }
        return false;
    }

    public int hashCode() {
        return java.util.Arrays.hashCode(this.comparators);
    }

    public java.lang.String toString() {
        java.lang.String string = java.util.Arrays.toString(this.comparators);
        return new java.lang.StringBuilder(java.lang.String.valueOf(string).length() + 19).append("Ordering.compound(").append(string).append(")").toString();
    }
}
