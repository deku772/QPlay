package com.google.common.base;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class Converter<A, B> implements com.google.common.base.Function<A, B> {
    private final boolean handleNullAutomatically;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    @com.google.errorprone.annotations.concurrent.LazyInit
    private transient com.google.common.base.Converter<B, A> reverse;

    protected abstract A doBackward(B b);

    protected abstract B doForward(A a);

    protected Converter() {
        this(true);
    }

    Converter(boolean handleNullAutomatically) {
        this.handleNullAutomatically = handleNullAutomatically;
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public final B convert(@org.checkerframework.checker.nullness.compatqual.NullableDecl A a) {
        return correctedDoForward(a);
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    B correctedDoForward(@org.checkerframework.checker.nullness.compatqual.NullableDecl A a) {
        if (this.handleNullAutomatically) {
            if (a == null) {
                return null;
            }
            return (B) com.google.common.base.Preconditions.checkNotNull(doForward(a));
        }
        return doForward(a);
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    A correctedDoBackward(@org.checkerframework.checker.nullness.compatqual.NullableDecl B b) {
        if (this.handleNullAutomatically) {
            if (b == null) {
                return null;
            }
            return (A) com.google.common.base.Preconditions.checkNotNull(doBackward(b));
        }
        return doBackward(b);
    }

    public java.lang.Iterable<B> convertAll(final java.lang.Iterable<? extends A> fromIterable) {
        com.google.common.base.Preconditions.checkNotNull(fromIterable, "fromIterable");
        return new java.lang.Iterable<B>() { // from class: com.google.common.base.Converter.1
            @Override // java.lang.Iterable
            public java.util.Iterator<B> iterator() {
                return new java.util.Iterator<B>() { // from class: com.google.common.base.Converter.1.1
                    private final java.util.Iterator<? extends A> fromIterator;

                    {
                        this.fromIterator = fromIterable.iterator();
                    }

                    @Override // java.util.Iterator
                    public boolean hasNext() {
                        return this.fromIterator.hasNext();
                    }

                    @Override // java.util.Iterator
                    public B next() {
                        return (B) com.google.common.base.Converter.this.convert(this.fromIterator.next());
                    }

                    @Override // java.util.Iterator
                    public void remove() {
                        this.fromIterator.remove();
                    }
                };
            }
        };
    }

    public com.google.common.base.Converter<B, A> reverse() {
        com.google.common.base.Converter<B, A> result = this.reverse;
        if (result != null) {
            return result;
        }
        com.google.common.base.Converter.ReverseConverter reverseConverter = new com.google.common.base.Converter.ReverseConverter(this);
        this.reverse = reverseConverter;
        return reverseConverter;
    }

    private static final class ReverseConverter<A, B> extends com.google.common.base.Converter<B, A> implements java.io.Serializable {
        private static final long serialVersionUID = 0;
        final com.google.common.base.Converter<A, B> original;

        ReverseConverter(com.google.common.base.Converter<A, B> original) {
            this.original = original;
        }

        @Override // com.google.common.base.Converter
        protected A doForward(B b) {
            throw new java.lang.AssertionError();
        }

        @Override // com.google.common.base.Converter
        protected B doBackward(A a) {
            throw new java.lang.AssertionError();
        }

        @Override // com.google.common.base.Converter
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        A correctedDoForward(@org.checkerframework.checker.nullness.compatqual.NullableDecl B b) {
            return this.original.correctedDoBackward(b);
        }

        @Override // com.google.common.base.Converter
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        B correctedDoBackward(@org.checkerframework.checker.nullness.compatqual.NullableDecl A a) {
            return this.original.correctedDoForward(a);
        }

        @Override // com.google.common.base.Converter
        public com.google.common.base.Converter<A, B> reverse() {
            return this.original;
        }

        @Override // com.google.common.base.Converter, com.google.common.base.Function
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
            if (object instanceof com.google.common.base.Converter.ReverseConverter) {
                com.google.common.base.Converter.ReverseConverter<?, ?> that = (com.google.common.base.Converter.ReverseConverter) object;
                return this.original.equals(that.original);
            }
            return false;
        }

        public int hashCode() {
            return ~this.original.hashCode();
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.original);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 10).append(strValueOf).append(".reverse()").toString();
        }
    }

    public final <C> com.google.common.base.Converter<A, C> andThen(com.google.common.base.Converter<B, C> secondConverter) {
        return doAndThen(secondConverter);
    }

    <C> com.google.common.base.Converter<A, C> doAndThen(com.google.common.base.Converter<B, C> secondConverter) {
        return new com.google.common.base.Converter.ConverterComposition(this, (com.google.common.base.Converter) com.google.common.base.Preconditions.checkNotNull(secondConverter));
    }

    private static final class ConverterComposition<A, B, C> extends com.google.common.base.Converter<A, C> implements java.io.Serializable {
        private static final long serialVersionUID = 0;
        final com.google.common.base.Converter<A, B> first;
        final com.google.common.base.Converter<B, C> second;

        ConverterComposition(com.google.common.base.Converter<A, B> first, com.google.common.base.Converter<B, C> second) {
            this.first = first;
            this.second = second;
        }

        @Override // com.google.common.base.Converter
        protected C doForward(A a) {
            throw new java.lang.AssertionError();
        }

        @Override // com.google.common.base.Converter
        protected A doBackward(C c) {
            throw new java.lang.AssertionError();
        }

        @Override // com.google.common.base.Converter
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        C correctedDoForward(@org.checkerframework.checker.nullness.compatqual.NullableDecl A a) {
            return (C) this.second.correctedDoForward(this.first.correctedDoForward(a));
        }

        @Override // com.google.common.base.Converter
        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        A correctedDoBackward(@org.checkerframework.checker.nullness.compatqual.NullableDecl C c) {
            return (A) this.first.correctedDoBackward(this.second.correctedDoBackward(c));
        }

        @Override // com.google.common.base.Converter, com.google.common.base.Function
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
            if (!(object instanceof com.google.common.base.Converter.ConverterComposition)) {
                return false;
            }
            com.google.common.base.Converter.ConverterComposition<?, ?, ?> that = (com.google.common.base.Converter.ConverterComposition) object;
            return this.first.equals(that.first) && this.second.equals(that.second);
        }

        public int hashCode() {
            return (this.first.hashCode() * 31) + this.second.hashCode();
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.first);
            java.lang.String strValueOf2 = java.lang.String.valueOf(this.second);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 10 + java.lang.String.valueOf(strValueOf2).length()).append(strValueOf).append(".andThen(").append(strValueOf2).append(")").toString();
        }
    }

    @Override // com.google.common.base.Function
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    @java.lang.Deprecated
    public final B apply(@org.checkerframework.checker.nullness.compatqual.NullableDecl A a) {
        return convert(a);
    }

    @Override // com.google.common.base.Function
    public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
        return super.equals(object);
    }

    public static <A, B> com.google.common.base.Converter<A, B> from(com.google.common.base.Function<? super A, ? extends B> forwardFunction, com.google.common.base.Function<? super B, ? extends A> backwardFunction) {
        return new com.google.common.base.Converter.FunctionBasedConverter(forwardFunction, backwardFunction);
    }

    private static final class FunctionBasedConverter<A, B> extends com.google.common.base.Converter<A, B> implements java.io.Serializable {
        private final com.google.common.base.Function<? super B, ? extends A> backwardFunction;
        private final com.google.common.base.Function<? super A, ? extends B> forwardFunction;

        private FunctionBasedConverter(com.google.common.base.Function<? super A, ? extends B> forwardFunction, com.google.common.base.Function<? super B, ? extends A> backwardFunction) {
            this.forwardFunction = (com.google.common.base.Function) com.google.common.base.Preconditions.checkNotNull(forwardFunction);
            this.backwardFunction = (com.google.common.base.Function) com.google.common.base.Preconditions.checkNotNull(backwardFunction);
        }

        @Override // com.google.common.base.Converter
        protected B doForward(A a) {
            return this.forwardFunction.apply(a);
        }

        @Override // com.google.common.base.Converter
        protected A doBackward(B b) {
            return this.backwardFunction.apply(b);
        }

        @Override // com.google.common.base.Converter, com.google.common.base.Function
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
            if (!(object instanceof com.google.common.base.Converter.FunctionBasedConverter)) {
                return false;
            }
            com.google.common.base.Converter.FunctionBasedConverter<?, ?> that = (com.google.common.base.Converter.FunctionBasedConverter) object;
            return this.forwardFunction.equals(that.forwardFunction) && this.backwardFunction.equals(that.backwardFunction);
        }

        public int hashCode() {
            return (this.forwardFunction.hashCode() * 31) + this.backwardFunction.hashCode();
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.forwardFunction);
            java.lang.String strValueOf2 = java.lang.String.valueOf(this.backwardFunction);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 18 + java.lang.String.valueOf(strValueOf2).length()).append("Converter.from(").append(strValueOf).append(", ").append(strValueOf2).append(")").toString();
        }
    }

    public static <T> com.google.common.base.Converter<T, T> identity() {
        return com.google.common.base.Converter.IdentityConverter.INSTANCE;
    }

    private static final class IdentityConverter<T> extends com.google.common.base.Converter<T, T> implements java.io.Serializable {
        static final com.google.common.base.Converter.IdentityConverter<?> INSTANCE = new com.google.common.base.Converter.IdentityConverter<>();
        private static final long serialVersionUID = 0;

        private IdentityConverter() {
        }

        @Override // com.google.common.base.Converter
        protected T doForward(T t) {
            return t;
        }

        @Override // com.google.common.base.Converter
        protected T doBackward(T t) {
            return t;
        }

        @Override // com.google.common.base.Converter
        public com.google.common.base.Converter.IdentityConverter<T> reverse() {
            return this;
        }

        @Override // com.google.common.base.Converter
        <S> com.google.common.base.Converter<T, S> doAndThen(com.google.common.base.Converter<T, S> otherConverter) {
            return (com.google.common.base.Converter) com.google.common.base.Preconditions.checkNotNull(otherConverter, "otherConverter");
        }

        public java.lang.String toString() {
            return "Converter.identity()";
        }

        private java.lang.Object readResolve() {
            return INSTANCE;
        }
    }
}
