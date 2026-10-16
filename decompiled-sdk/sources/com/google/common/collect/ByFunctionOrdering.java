package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class ByFunctionOrdering<F, T> extends com.google.common.collect.Ordering<F> implements java.io.Serializable {
    private static final long serialVersionUID = 0;
    final com.google.common.base.Function<F, ? extends T> function;
    final com.google.common.collect.Ordering<T> ordering;

    ByFunctionOrdering(com.google.common.base.Function<F, ? extends T> function, com.google.common.collect.Ordering<T> ordering) {
        this.function = (com.google.common.base.Function) com.google.common.base.Preconditions.checkNotNull(function);
        this.ordering = (com.google.common.collect.Ordering) com.google.common.base.Preconditions.checkNotNull(ordering);
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(F f, F f2) {
        return this.ordering.compare(this.function.apply(f), this.function.apply(f2));
    }

    @Override // java.util.Comparator
    public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof com.google.common.collect.ByFunctionOrdering)) {
            return false;
        }
        com.google.common.collect.ByFunctionOrdering<?, ?> that = (com.google.common.collect.ByFunctionOrdering) object;
        return this.function.equals(that.function) && this.ordering.equals(that.ordering);
    }

    public int hashCode() {
        return com.google.common.base.Objects.hashCode(this.function, this.ordering);
    }

    public java.lang.String toString() {
        java.lang.String strValueOf = java.lang.String.valueOf(this.ordering);
        java.lang.String strValueOf2 = java.lang.String.valueOf(this.function);
        return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 13 + java.lang.String.valueOf(strValueOf2).length()).append(strValueOf).append(".onResultOf(").append(strValueOf2).append(")").toString();
    }
}
