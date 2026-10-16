package com.google.common.base;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class PairwiseEquivalence<T> extends com.google.common.base.Equivalence<java.lang.Iterable<T>> implements java.io.Serializable {
    private static final long serialVersionUID = 1;
    final com.google.common.base.Equivalence<? super T> elementEquivalence;

    PairwiseEquivalence(com.google.common.base.Equivalence<? super T> elementEquivalence) {
        this.elementEquivalence = (com.google.common.base.Equivalence) com.google.common.base.Preconditions.checkNotNull(elementEquivalence);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.base.Equivalence
    public boolean doEquivalent(java.lang.Iterable<T> iterableA, java.lang.Iterable<T> iterableB) {
        java.util.Iterator<T> iteratorA = iterableA.iterator();
        java.util.Iterator<T> iteratorB = iterableB.iterator();
        while (iteratorA.hasNext() && iteratorB.hasNext()) {
            if (!this.elementEquivalence.equivalent(iteratorA.next(), iteratorB.next())) {
                return false;
            }
        }
        return (iteratorA.hasNext() || iteratorB.hasNext()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.base.Equivalence
    public int doHash(java.lang.Iterable<T> iterable) {
        int hash = 78721;
        for (T element : iterable) {
            hash = (hash * 24943) + this.elementEquivalence.hash(element);
        }
        return hash;
    }

    public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
        if (object instanceof com.google.common.base.PairwiseEquivalence) {
            com.google.common.base.PairwiseEquivalence<?> that = (com.google.common.base.PairwiseEquivalence) object;
            return this.elementEquivalence.equals(that.elementEquivalence);
        }
        return false;
    }

    public int hashCode() {
        return this.elementEquivalence.hashCode() ^ 1185147655;
    }

    public java.lang.String toString() {
        java.lang.String strValueOf = java.lang.String.valueOf(this.elementEquivalence);
        return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 11).append(strValueOf).append(".pairwise()").toString();
    }
}
