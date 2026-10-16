package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class ExplicitOrdering<T> extends com.google.common.collect.Ordering<T> implements java.io.Serializable {
    private static final long serialVersionUID = 0;
    final com.google.common.collect.ImmutableMap<T, java.lang.Integer> rankMap;

    ExplicitOrdering(java.util.List<T> valuesInOrder) {
        this(com.google.common.collect.Maps.indexMap(valuesInOrder));
    }

    ExplicitOrdering(com.google.common.collect.ImmutableMap<T, java.lang.Integer> rankMap) {
        this.rankMap = rankMap;
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(T left, T right) {
        return rank(left) - rank(right);
    }

    private int rank(T value) {
        java.lang.Integer rank = this.rankMap.get(value);
        if (rank == null) {
            throw new com.google.common.collect.Ordering.IncomparableValueException(value);
        }
        return rank.intValue();
    }

    @Override // java.util.Comparator
    public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
        if (object instanceof com.google.common.collect.ExplicitOrdering) {
            com.google.common.collect.ExplicitOrdering<?> that = (com.google.common.collect.ExplicitOrdering) object;
            return this.rankMap.equals(that.rankMap);
        }
        return false;
    }

    public int hashCode() {
        return this.rankMap.hashCode();
    }

    public java.lang.String toString() {
        java.lang.String strValueOf = java.lang.String.valueOf(this.rankMap.keySet());
        return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 19).append("Ordering.explicit(").append(strValueOf).append(")").toString();
    }
}
