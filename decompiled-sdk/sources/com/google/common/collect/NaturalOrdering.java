package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class NaturalOrdering extends com.google.common.collect.Ordering<java.lang.Comparable> implements java.io.Serializable {
    static final com.google.common.collect.NaturalOrdering INSTANCE = new com.google.common.collect.NaturalOrdering();
    private static final long serialVersionUID = 0;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private transient com.google.common.collect.Ordering<java.lang.Comparable> nullsFirst;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private transient com.google.common.collect.Ordering<java.lang.Comparable> nullsLast;

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(java.lang.Comparable left, java.lang.Comparable right) {
        com.google.common.base.Preconditions.checkNotNull(left);
        com.google.common.base.Preconditions.checkNotNull(right);
        return left.compareTo(right);
    }

    @Override // com.google.common.collect.Ordering
    public <S extends java.lang.Comparable> com.google.common.collect.Ordering<S> nullsFirst() {
        com.google.common.collect.Ordering<S> ordering = (com.google.common.collect.Ordering<S>) this.nullsFirst;
        if (ordering == null) {
            com.google.common.collect.Ordering<S> orderingNullsFirst = super.nullsFirst();
            this.nullsFirst = orderingNullsFirst;
            return orderingNullsFirst;
        }
        return ordering;
    }

    @Override // com.google.common.collect.Ordering
    public <S extends java.lang.Comparable> com.google.common.collect.Ordering<S> nullsLast() {
        com.google.common.collect.Ordering<S> ordering = (com.google.common.collect.Ordering<S>) this.nullsLast;
        if (ordering == null) {
            com.google.common.collect.Ordering<S> orderingNullsLast = super.nullsLast();
            this.nullsLast = orderingNullsLast;
            return orderingNullsLast;
        }
        return ordering;
    }

    @Override // com.google.common.collect.Ordering
    public <S extends java.lang.Comparable> com.google.common.collect.Ordering<S> reverse() {
        return com.google.common.collect.ReverseNaturalOrdering.INSTANCE;
    }

    private java.lang.Object readResolve() {
        return INSTANCE;
    }

    public java.lang.String toString() {
        return "Ordering.natural()";
    }

    private NaturalOrdering() {
    }
}
