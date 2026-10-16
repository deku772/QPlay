package com.google.common.base;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Suppliers {

    private interface SupplierFunction<T> extends com.google.common.base.Function<com.google.common.base.Supplier<T>, T> {
    }

    private Suppliers() {
    }

    public static <F, T> com.google.common.base.Supplier<T> compose(com.google.common.base.Function<? super F, T> function, com.google.common.base.Supplier<F> supplier) {
        return new com.google.common.base.Suppliers.SupplierComposition(function, supplier);
    }

    private static class SupplierComposition<F, T> implements com.google.common.base.Supplier<T>, java.io.Serializable {
        private static final long serialVersionUID = 0;
        final com.google.common.base.Function<? super F, T> function;
        final com.google.common.base.Supplier<F> supplier;

        SupplierComposition(com.google.common.base.Function<? super F, T> function, com.google.common.base.Supplier<F> supplier) {
            this.function = (com.google.common.base.Function) com.google.common.base.Preconditions.checkNotNull(function);
            this.supplier = (com.google.common.base.Supplier) com.google.common.base.Preconditions.checkNotNull(supplier);
        }

        @Override // com.google.common.base.Supplier
        public T get() {
            return this.function.apply(this.supplier.get());
        }

        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
            if (!(obj instanceof com.google.common.base.Suppliers.SupplierComposition)) {
                return false;
            }
            com.google.common.base.Suppliers.SupplierComposition<?, ?> that = (com.google.common.base.Suppliers.SupplierComposition) obj;
            return this.function.equals(that.function) && this.supplier.equals(that.supplier);
        }

        public int hashCode() {
            return com.google.common.base.Objects.hashCode(this.function, this.supplier);
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.function);
            java.lang.String strValueOf2 = java.lang.String.valueOf(this.supplier);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 21 + java.lang.String.valueOf(strValueOf2).length()).append("Suppliers.compose(").append(strValueOf).append(", ").append(strValueOf2).append(")").toString();
        }
    }

    public static <T> com.google.common.base.Supplier<T> memoize(com.google.common.base.Supplier<T> delegate) {
        if ((delegate instanceof com.google.common.base.Suppliers.NonSerializableMemoizingSupplier) || (delegate instanceof com.google.common.base.Suppliers.MemoizingSupplier)) {
            return delegate;
        }
        if (delegate instanceof java.io.Serializable) {
            return new com.google.common.base.Suppliers.MemoizingSupplier(delegate);
        }
        return new com.google.common.base.Suppliers.NonSerializableMemoizingSupplier(delegate);
    }

    static class MemoizingSupplier<T> implements com.google.common.base.Supplier<T>, java.io.Serializable {
        private static final long serialVersionUID = 0;
        final com.google.common.base.Supplier<T> delegate;
        volatile transient boolean initialized;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        transient T value;

        MemoizingSupplier(com.google.common.base.Supplier<T> delegate) {
            this.delegate = (com.google.common.base.Supplier) com.google.common.base.Preconditions.checkNotNull(delegate);
        }

        @Override // com.google.common.base.Supplier
        public T get() {
            if (!this.initialized) {
                synchronized (this) {
                    if (!this.initialized) {
                        T t = this.delegate.get();
                        this.value = t;
                        this.initialized = true;
                        return t;
                    }
                }
            }
            return this.value;
        }

        public java.lang.String toString() {
            java.lang.Object string;
            if (this.initialized) {
                java.lang.String strValueOf = java.lang.String.valueOf(this.value);
                string = new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 25).append("<supplier that returned ").append(strValueOf).append(">").toString();
            } else {
                string = this.delegate;
            }
            java.lang.String strValueOf2 = java.lang.String.valueOf(string);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf2).length() + 19).append("Suppliers.memoize(").append(strValueOf2).append(")").toString();
        }
    }

    static class NonSerializableMemoizingSupplier<T> implements com.google.common.base.Supplier<T> {
        volatile com.google.common.base.Supplier<T> delegate;
        volatile boolean initialized;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        T value;

        NonSerializableMemoizingSupplier(com.google.common.base.Supplier<T> delegate) {
            this.delegate = (com.google.common.base.Supplier) com.google.common.base.Preconditions.checkNotNull(delegate);
        }

        @Override // com.google.common.base.Supplier
        public T get() {
            if (!this.initialized) {
                synchronized (this) {
                    if (!this.initialized) {
                        T t = this.delegate.get();
                        this.value = t;
                        this.initialized = true;
                        this.delegate = null;
                        return t;
                    }
                }
            }
            return this.value;
        }

        public java.lang.String toString() {
            java.lang.Object string;
            com.google.common.base.Supplier<T> delegate = this.delegate;
            if (delegate == null) {
                java.lang.String strValueOf = java.lang.String.valueOf(this.value);
                string = new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 25).append("<supplier that returned ").append(strValueOf).append(">").toString();
            } else {
                string = delegate;
            }
            java.lang.String strValueOf2 = java.lang.String.valueOf(string);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf2).length() + 19).append("Suppliers.memoize(").append(strValueOf2).append(")").toString();
        }
    }

    public static <T> com.google.common.base.Supplier<T> memoizeWithExpiration(com.google.common.base.Supplier<T> delegate, long duration, java.util.concurrent.TimeUnit unit) {
        return new com.google.common.base.Suppliers.ExpiringMemoizingSupplier(delegate, duration, unit);
    }

    static class ExpiringMemoizingSupplier<T> implements com.google.common.base.Supplier<T>, java.io.Serializable {
        private static final long serialVersionUID = 0;
        final com.google.common.base.Supplier<T> delegate;
        final long durationNanos;
        volatile transient long expirationNanos;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        volatile transient T value;

        ExpiringMemoizingSupplier(com.google.common.base.Supplier<T> delegate, long duration, java.util.concurrent.TimeUnit unit) {
            this.delegate = (com.google.common.base.Supplier) com.google.common.base.Preconditions.checkNotNull(delegate);
            this.durationNanos = unit.toNanos(duration);
            com.google.common.base.Preconditions.checkArgument(duration > 0, "duration (%s %s) must be > 0", duration, unit);
        }

        @Override // com.google.common.base.Supplier
        public T get() {
            long nanos = this.expirationNanos;
            long now = com.google.common.base.Platform.systemNanoTime();
            if (nanos == 0 || now - nanos >= 0) {
                synchronized (this) {
                    if (nanos == this.expirationNanos) {
                        T t = this.delegate.get();
                        this.value = t;
                        long nanos2 = now + this.durationNanos;
                        this.expirationNanos = nanos2 == 0 ? 1L : nanos2;
                        return t;
                    }
                }
            }
            return this.value;
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.delegate);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 62).append("Suppliers.memoizeWithExpiration(").append(strValueOf).append(", ").append(this.durationNanos).append(", NANOS)").toString();
        }
    }

    public static <T> com.google.common.base.Supplier<T> ofInstance(@org.checkerframework.checker.nullness.compatqual.NullableDecl T instance) {
        return new com.google.common.base.Suppliers.SupplierOfInstance(instance);
    }

    private static class SupplierOfInstance<T> implements com.google.common.base.Supplier<T>, java.io.Serializable {
        private static final long serialVersionUID = 0;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        final T instance;

        SupplierOfInstance(@org.checkerframework.checker.nullness.compatqual.NullableDecl T instance) {
            this.instance = instance;
        }

        @Override // com.google.common.base.Supplier
        public T get() {
            return this.instance;
        }

        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
            if (obj instanceof com.google.common.base.Suppliers.SupplierOfInstance) {
                com.google.common.base.Suppliers.SupplierOfInstance<?> that = (com.google.common.base.Suppliers.SupplierOfInstance) obj;
                return com.google.common.base.Objects.equal(this.instance, that.instance);
            }
            return false;
        }

        public int hashCode() {
            return com.google.common.base.Objects.hashCode(this.instance);
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.instance);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 22).append("Suppliers.ofInstance(").append(strValueOf).append(")").toString();
        }
    }

    public static <T> com.google.common.base.Supplier<T> synchronizedSupplier(com.google.common.base.Supplier<T> delegate) {
        return new com.google.common.base.Suppliers.ThreadSafeSupplier(delegate);
    }

    private static class ThreadSafeSupplier<T> implements com.google.common.base.Supplier<T>, java.io.Serializable {
        private static final long serialVersionUID = 0;
        final com.google.common.base.Supplier<T> delegate;

        ThreadSafeSupplier(com.google.common.base.Supplier<T> delegate) {
            this.delegate = (com.google.common.base.Supplier) com.google.common.base.Preconditions.checkNotNull(delegate);
        }

        @Override // com.google.common.base.Supplier
        public T get() {
            T t;
            synchronized (this.delegate) {
                t = this.delegate.get();
            }
            return t;
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.delegate);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 32).append("Suppliers.synchronizedSupplier(").append(strValueOf).append(")").toString();
        }
    }

    public static <T> com.google.common.base.Function<com.google.common.base.Supplier<T>, T> supplierFunction() {
        com.google.common.base.Suppliers.SupplierFunction<T> sf = com.google.common.base.Suppliers.SupplierFunctionImpl.INSTANCE;
        return sf;
    }

    private enum SupplierFunctionImpl implements com.google.common.base.Suppliers.SupplierFunction<java.lang.Object> {
        INSTANCE;

        @Override // com.google.common.base.Function
        public java.lang.Object apply(com.google.common.base.Supplier<java.lang.Object> input) {
            return input.get();
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
            return "Suppliers.supplierFunction()";
        }
    }
}
