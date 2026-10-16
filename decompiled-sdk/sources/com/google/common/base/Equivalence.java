package com.google.common.base;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class Equivalence<T> {
    protected abstract boolean doEquivalent(T t, T t2);

    protected abstract int doHash(T t);

    protected Equivalence() {
    }

    public final boolean equivalent(@org.checkerframework.checker.nullness.compatqual.NullableDecl T a, @org.checkerframework.checker.nullness.compatqual.NullableDecl T b) {
        if (a == b) {
            return true;
        }
        if (a == null || b == null) {
            return false;
        }
        return doEquivalent(a, b);
    }

    public final int hash(@org.checkerframework.checker.nullness.compatqual.NullableDecl T t) {
        if (t == null) {
            return 0;
        }
        return doHash(t);
    }

    public final <F> com.google.common.base.Equivalence<F> onResultOf(com.google.common.base.Function<F, ? extends T> function) {
        return new com.google.common.base.FunctionalEquivalence(function, this);
    }

    public final <S extends T> com.google.common.base.Equivalence.Wrapper<S> wrap(@org.checkerframework.checker.nullness.compatqual.NullableDecl S reference) {
        return new com.google.common.base.Equivalence.Wrapper<>(reference);
    }

    public static final class Wrapper<T> implements java.io.Serializable {
        private static final long serialVersionUID = 0;
        private final com.google.common.base.Equivalence<? super T> equivalence;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        private final T reference;

        private Wrapper(com.google.common.base.Equivalence<? super T> equivalence, @org.checkerframework.checker.nullness.compatqual.NullableDecl T reference) {
            this.equivalence = (com.google.common.base.Equivalence) com.google.common.base.Preconditions.checkNotNull(equivalence);
            this.reference = reference;
        }

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        public T get() {
            return this.reference;
        }

        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof com.google.common.base.Equivalence.Wrapper) {
                com.google.common.base.Equivalence.Wrapper<?> that = (com.google.common.base.Equivalence.Wrapper) obj;
                if (this.equivalence.equals(that.equivalence)) {
                    com.google.common.base.Equivalence<java.lang.Object> equivalence = this.equivalence;
                    return equivalence.equivalent(this.reference, that.reference);
                }
                return false;
            }
            return false;
        }

        public int hashCode() {
            return this.equivalence.hash(this.reference);
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.equivalence);
            java.lang.String strValueOf2 = java.lang.String.valueOf(this.reference);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 7 + java.lang.String.valueOf(strValueOf2).length()).append(strValueOf).append(".wrap(").append(strValueOf2).append(")").toString();
        }
    }

    public final <S extends T> com.google.common.base.Equivalence<java.lang.Iterable<S>> pairwise() {
        return new com.google.common.base.PairwiseEquivalence(this);
    }

    public final com.google.common.base.Predicate<T> equivalentTo(@org.checkerframework.checker.nullness.compatqual.NullableDecl T target) {
        return new com.google.common.base.Equivalence.EquivalentToPredicate(this, target);
    }

    private static final class EquivalentToPredicate<T> implements com.google.common.base.Predicate<T>, java.io.Serializable {
        private static final long serialVersionUID = 0;
        private final com.google.common.base.Equivalence<T> equivalence;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        private final T target;

        EquivalentToPredicate(com.google.common.base.Equivalence<T> equivalence, @org.checkerframework.checker.nullness.compatqual.NullableDecl T target) {
            this.equivalence = (com.google.common.base.Equivalence) com.google.common.base.Preconditions.checkNotNull(equivalence);
            this.target = target;
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(@org.checkerframework.checker.nullness.compatqual.NullableDecl T input) {
            return this.equivalence.equivalent(input, this.target);
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof com.google.common.base.Equivalence.EquivalentToPredicate)) {
                return false;
            }
            com.google.common.base.Equivalence.EquivalentToPredicate<?> that = (com.google.common.base.Equivalence.EquivalentToPredicate) obj;
            return this.equivalence.equals(that.equivalence) && com.google.common.base.Objects.equal(this.target, that.target);
        }

        public int hashCode() {
            return com.google.common.base.Objects.hashCode(this.equivalence, this.target);
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.equivalence);
            java.lang.String strValueOf2 = java.lang.String.valueOf(this.target);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 15 + java.lang.String.valueOf(strValueOf2).length()).append(strValueOf).append(".equivalentTo(").append(strValueOf2).append(")").toString();
        }
    }

    public static com.google.common.base.Equivalence<java.lang.Object> equals() {
        return com.google.common.base.Equivalence.Equals.INSTANCE;
    }

    public static com.google.common.base.Equivalence<java.lang.Object> identity() {
        return com.google.common.base.Equivalence.Identity.INSTANCE;
    }

    static final class Equals extends com.google.common.base.Equivalence<java.lang.Object> implements java.io.Serializable {
        static final com.google.common.base.Equivalence.Equals INSTANCE = new com.google.common.base.Equivalence.Equals();
        private static final long serialVersionUID = 1;

        Equals() {
        }

        @Override // com.google.common.base.Equivalence
        protected boolean doEquivalent(java.lang.Object a, java.lang.Object b) {
            return a.equals(b);
        }

        @Override // com.google.common.base.Equivalence
        protected int doHash(java.lang.Object o) {
            return o.hashCode();
        }

        private java.lang.Object readResolve() {
            return INSTANCE;
        }
    }

    static final class Identity extends com.google.common.base.Equivalence<java.lang.Object> implements java.io.Serializable {
        static final com.google.common.base.Equivalence.Identity INSTANCE = new com.google.common.base.Equivalence.Identity();
        private static final long serialVersionUID = 1;

        Identity() {
        }

        @Override // com.google.common.base.Equivalence
        protected boolean doEquivalent(java.lang.Object a, java.lang.Object b) {
            return false;
        }

        @Override // com.google.common.base.Equivalence
        protected int doHash(java.lang.Object o) {
            return java.lang.System.identityHashCode(o);
        }

        private java.lang.Object readResolve() {
            return INSTANCE;
        }
    }
}
