package com.google.common.base;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class FunctionalEquivalence<F, T> extends com.google.common.base.Equivalence<F> implements java.io.Serializable {
    private static final long serialVersionUID = 0;
    private final com.google.common.base.Function<F, ? extends T> function;
    private final com.google.common.base.Equivalence<T> resultEquivalence;

    FunctionalEquivalence(com.google.common.base.Function<F, ? extends T> function, com.google.common.base.Equivalence<T> resultEquivalence) {
        this.function = (com.google.common.base.Function) com.google.common.base.Preconditions.checkNotNull(function);
        this.resultEquivalence = (com.google.common.base.Equivalence) com.google.common.base.Preconditions.checkNotNull(resultEquivalence);
    }

    @Override // com.google.common.base.Equivalence
    protected boolean doEquivalent(F f, F f2) {
        return this.resultEquivalence.equivalent(this.function.apply(f), this.function.apply(f2));
    }

    @Override // com.google.common.base.Equivalence
    protected int doHash(F f) {
        return this.resultEquivalence.hash(this.function.apply(f));
    }

    public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof com.google.common.base.FunctionalEquivalence)) {
            return false;
        }
        com.google.common.base.FunctionalEquivalence<?, ?> that = (com.google.common.base.FunctionalEquivalence) obj;
        return this.function.equals(that.function) && this.resultEquivalence.equals(that.resultEquivalence);
    }

    public int hashCode() {
        return com.google.common.base.Objects.hashCode(this.function, this.resultEquivalence);
    }

    public java.lang.String toString() {
        java.lang.String strValueOf = java.lang.String.valueOf(this.resultEquivalence);
        java.lang.String strValueOf2 = java.lang.String.valueOf(this.function);
        return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 13 + java.lang.String.valueOf(strValueOf2).length()).append(strValueOf).append(".onResultOf(").append(strValueOf2).append(")").toString();
    }
}
