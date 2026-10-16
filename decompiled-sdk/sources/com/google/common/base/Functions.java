package com.google.common.base;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Functions {
    private Functions() {
    }

    public static com.google.common.base.Function<java.lang.Object, java.lang.String> toStringFunction() {
        return com.google.common.base.Functions.ToStringFunction.INSTANCE;
    }

    private enum ToStringFunction implements com.google.common.base.Function<java.lang.Object, java.lang.String> {
        INSTANCE;

        @Override // com.google.common.base.Function
        public java.lang.String apply(java.lang.Object o) {
            com.google.common.base.Preconditions.checkNotNull(o);
            return o.toString();
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
            return "Functions.toStringFunction()";
        }
    }

    public static <E> com.google.common.base.Function<E, E> identity() {
        return com.google.common.base.Functions.IdentityFunction.INSTANCE;
    }

    private enum IdentityFunction implements com.google.common.base.Function<java.lang.Object, java.lang.Object> {
        INSTANCE;

        @Override // com.google.common.base.Function
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        public java.lang.Object apply(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
            return o;
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
            return "Functions.identity()";
        }
    }

    public static <K, V> com.google.common.base.Function<K, V> forMap(java.util.Map<K, V> map) {
        return new com.google.common.base.Functions.FunctionForMapNoDefault(map);
    }

    public static <K, V> com.google.common.base.Function<K, V> forMap(java.util.Map<K, ? extends V> map, @org.checkerframework.checker.nullness.compatqual.NullableDecl V defaultValue) {
        return new com.google.common.base.Functions.ForMapWithDefault(map, defaultValue);
    }

    private static class FunctionForMapNoDefault<K, V> implements com.google.common.base.Function<K, V>, java.io.Serializable {
        private static final long serialVersionUID = 0;
        final java.util.Map<K, V> map;

        FunctionForMapNoDefault(java.util.Map<K, V> map) {
            this.map = (java.util.Map) com.google.common.base.Preconditions.checkNotNull(map);
        }

        @Override // com.google.common.base.Function
        public V apply(@org.checkerframework.checker.nullness.compatqual.NullableDecl K key) {
            V result = this.map.get(key);
            com.google.common.base.Preconditions.checkArgument(result != null || this.map.containsKey(key), "Key '%s' not present in map", key);
            return result;
        }

        @Override // com.google.common.base.Function
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
            if (o instanceof com.google.common.base.Functions.FunctionForMapNoDefault) {
                com.google.common.base.Functions.FunctionForMapNoDefault<?, ?> that = (com.google.common.base.Functions.FunctionForMapNoDefault) o;
                return this.map.equals(that.map);
            }
            return false;
        }

        public int hashCode() {
            return this.map.hashCode();
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.map);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 18).append("Functions.forMap(").append(strValueOf).append(")").toString();
        }
    }

    private static class ForMapWithDefault<K, V> implements com.google.common.base.Function<K, V>, java.io.Serializable {
        private static final long serialVersionUID = 0;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        final V defaultValue;
        final java.util.Map<K, ? extends V> map;

        ForMapWithDefault(java.util.Map<K, ? extends V> map, @org.checkerframework.checker.nullness.compatqual.NullableDecl V defaultValue) {
            this.map = (java.util.Map) com.google.common.base.Preconditions.checkNotNull(map);
            this.defaultValue = defaultValue;
        }

        @Override // com.google.common.base.Function
        public V apply(@org.checkerframework.checker.nullness.compatqual.NullableDecl K key) {
            V result = this.map.get(key);
            return (result != null || this.map.containsKey(key)) ? result : this.defaultValue;
        }

        @Override // com.google.common.base.Function
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
            if (!(o instanceof com.google.common.base.Functions.ForMapWithDefault)) {
                return false;
            }
            com.google.common.base.Functions.ForMapWithDefault<?, ?> that = (com.google.common.base.Functions.ForMapWithDefault) o;
            return this.map.equals(that.map) && com.google.common.base.Objects.equal(this.defaultValue, that.defaultValue);
        }

        public int hashCode() {
            return com.google.common.base.Objects.hashCode(this.map, this.defaultValue);
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.map);
            java.lang.String strValueOf2 = java.lang.String.valueOf(this.defaultValue);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 33 + java.lang.String.valueOf(strValueOf2).length()).append("Functions.forMap(").append(strValueOf).append(", defaultValue=").append(strValueOf2).append(")").toString();
        }
    }

    public static <A, B, C> com.google.common.base.Function<A, C> compose(com.google.common.base.Function<B, C> g, com.google.common.base.Function<A, ? extends B> f) {
        return new com.google.common.base.Functions.FunctionComposition(g, f);
    }

    private static class FunctionComposition<A, B, C> implements com.google.common.base.Function<A, C>, java.io.Serializable {
        private static final long serialVersionUID = 0;
        private final com.google.common.base.Function<A, ? extends B> f;
        private final com.google.common.base.Function<B, C> g;

        public FunctionComposition(com.google.common.base.Function<B, C> g, com.google.common.base.Function<A, ? extends B> f) {
            this.g = (com.google.common.base.Function) com.google.common.base.Preconditions.checkNotNull(g);
            this.f = (com.google.common.base.Function) com.google.common.base.Preconditions.checkNotNull(f);
        }

        @Override // com.google.common.base.Function
        public C apply(@org.checkerframework.checker.nullness.compatqual.NullableDecl A a) {
            return (C) this.g.apply(this.f.apply(a));
        }

        @Override // com.google.common.base.Function
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
            if (!(obj instanceof com.google.common.base.Functions.FunctionComposition)) {
                return false;
            }
            com.google.common.base.Functions.FunctionComposition<?, ?, ?> that = (com.google.common.base.Functions.FunctionComposition) obj;
            return this.f.equals(that.f) && this.g.equals(that.g);
        }

        public int hashCode() {
            return this.f.hashCode() ^ this.g.hashCode();
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.g);
            java.lang.String strValueOf2 = java.lang.String.valueOf(this.f);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 2 + java.lang.String.valueOf(strValueOf2).length()).append(strValueOf).append("(").append(strValueOf2).append(")").toString();
        }
    }

    public static <T> com.google.common.base.Function<T, java.lang.Boolean> forPredicate(com.google.common.base.Predicate<T> predicate) {
        return new com.google.common.base.Functions.PredicateFunction(predicate);
    }

    private static class PredicateFunction<T> implements com.google.common.base.Function<T, java.lang.Boolean>, java.io.Serializable {
        private static final long serialVersionUID = 0;
        private final com.google.common.base.Predicate<T> predicate;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.base.Function
        public /* bridge */ /* synthetic */ java.lang.Boolean apply(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
            return apply((com.google.common.base.Functions.PredicateFunction<T>) obj);
        }

        private PredicateFunction(com.google.common.base.Predicate<T> predicate) {
            this.predicate = (com.google.common.base.Predicate) com.google.common.base.Preconditions.checkNotNull(predicate);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.common.base.Function
        public java.lang.Boolean apply(@org.checkerframework.checker.nullness.compatqual.NullableDecl T t) {
            return java.lang.Boolean.valueOf(this.predicate.apply(t));
        }

        @Override // com.google.common.base.Function
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
            if (obj instanceof com.google.common.base.Functions.PredicateFunction) {
                com.google.common.base.Functions.PredicateFunction<?> that = (com.google.common.base.Functions.PredicateFunction) obj;
                return this.predicate.equals(that.predicate);
            }
            return false;
        }

        public int hashCode() {
            return this.predicate.hashCode();
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.predicate);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 24).append("Functions.forPredicate(").append(strValueOf).append(")").toString();
        }
    }

    public static <E> com.google.common.base.Function<java.lang.Object, E> constant(@org.checkerframework.checker.nullness.compatqual.NullableDecl E value) {
        return new com.google.common.base.Functions.ConstantFunction(value);
    }

    private static class ConstantFunction<E> implements com.google.common.base.Function<java.lang.Object, E>, java.io.Serializable {
        private static final long serialVersionUID = 0;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        private final E value;

        public ConstantFunction(@org.checkerframework.checker.nullness.compatqual.NullableDecl E value) {
            this.value = value;
        }

        @Override // com.google.common.base.Function
        public E apply(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object from) {
            return this.value;
        }

        @Override // com.google.common.base.Function
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
            if (obj instanceof com.google.common.base.Functions.ConstantFunction) {
                com.google.common.base.Functions.ConstantFunction<?> that = (com.google.common.base.Functions.ConstantFunction) obj;
                return com.google.common.base.Objects.equal(this.value, that.value);
            }
            return false;
        }

        public int hashCode() {
            E e = this.value;
            if (e == null) {
                return 0;
            }
            return e.hashCode();
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.value);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 20).append("Functions.constant(").append(strValueOf).append(")").toString();
        }
    }

    public static <T> com.google.common.base.Function<java.lang.Object, T> forSupplier(com.google.common.base.Supplier<T> supplier) {
        return new com.google.common.base.Functions.SupplierFunction(supplier);
    }

    private static class SupplierFunction<T> implements com.google.common.base.Function<java.lang.Object, T>, java.io.Serializable {
        private static final long serialVersionUID = 0;
        private final com.google.common.base.Supplier<T> supplier;

        private SupplierFunction(com.google.common.base.Supplier<T> supplier) {
            this.supplier = (com.google.common.base.Supplier) com.google.common.base.Preconditions.checkNotNull(supplier);
        }

        @Override // com.google.common.base.Function
        public T apply(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object input) {
            return this.supplier.get();
        }

        @Override // com.google.common.base.Function
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
            if (obj instanceof com.google.common.base.Functions.SupplierFunction) {
                com.google.common.base.Functions.SupplierFunction<?> that = (com.google.common.base.Functions.SupplierFunction) obj;
                return this.supplier.equals(that.supplier);
            }
            return false;
        }

        public int hashCode() {
            return this.supplier.hashCode();
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.supplier);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 23).append("Functions.forSupplier(").append(strValueOf).append(")").toString();
        }
    }
}
