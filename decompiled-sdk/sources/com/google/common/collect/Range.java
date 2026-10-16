package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Range<C extends java.lang.Comparable> extends com.google.common.collect.RangeGwtSerializationDependencies implements com.google.common.base.Predicate<C>, java.io.Serializable {
    private static final com.google.common.collect.Range<java.lang.Comparable> ALL = new com.google.common.collect.Range<>(com.google.common.collect.Cut.belowAll(), com.google.common.collect.Cut.aboveAll());
    private static final long serialVersionUID = 0;
    final com.google.common.collect.Cut<C> lowerBound;
    final com.google.common.collect.Cut<C> upperBound;

    static class LowerBoundFn implements com.google.common.base.Function<com.google.common.collect.Range, com.google.common.collect.Cut> {
        static final com.google.common.collect.Range.LowerBoundFn INSTANCE = new com.google.common.collect.Range.LowerBoundFn();

        LowerBoundFn() {
        }

        @Override // com.google.common.base.Function
        public com.google.common.collect.Cut apply(com.google.common.collect.Range range) {
            return range.lowerBound;
        }
    }

    static class UpperBoundFn implements com.google.common.base.Function<com.google.common.collect.Range, com.google.common.collect.Cut> {
        static final com.google.common.collect.Range.UpperBoundFn INSTANCE = new com.google.common.collect.Range.UpperBoundFn();

        UpperBoundFn() {
        }

        @Override // com.google.common.base.Function
        public com.google.common.collect.Cut apply(com.google.common.collect.Range range) {
            return range.upperBound;
        }
    }

    static <C extends java.lang.Comparable<?>> com.google.common.base.Function<com.google.common.collect.Range<C>, com.google.common.collect.Cut<C>> lowerBoundFn() {
        return com.google.common.collect.Range.LowerBoundFn.INSTANCE;
    }

    static <C extends java.lang.Comparable<?>> com.google.common.base.Function<com.google.common.collect.Range<C>, com.google.common.collect.Cut<C>> upperBoundFn() {
        return com.google.common.collect.Range.UpperBoundFn.INSTANCE;
    }

    static <C extends java.lang.Comparable<?>> com.google.common.collect.Ordering<com.google.common.collect.Range<C>> rangeLexOrdering() {
        return (com.google.common.collect.Ordering<com.google.common.collect.Range<C>>) com.google.common.collect.Range.RangeLexOrdering.INSTANCE;
    }

    static <C extends java.lang.Comparable<?>> com.google.common.collect.Range<C> create(com.google.common.collect.Cut<C> lowerBound, com.google.common.collect.Cut<C> upperBound) {
        return new com.google.common.collect.Range<>(lowerBound, upperBound);
    }

    public static <C extends java.lang.Comparable<?>> com.google.common.collect.Range<C> open(C lower, C upper) {
        return create(com.google.common.collect.Cut.aboveValue(lower), com.google.common.collect.Cut.belowValue(upper));
    }

    public static <C extends java.lang.Comparable<?>> com.google.common.collect.Range<C> closed(C lower, C upper) {
        return create(com.google.common.collect.Cut.belowValue(lower), com.google.common.collect.Cut.aboveValue(upper));
    }

    public static <C extends java.lang.Comparable<?>> com.google.common.collect.Range<C> closedOpen(C lower, C upper) {
        return create(com.google.common.collect.Cut.belowValue(lower), com.google.common.collect.Cut.belowValue(upper));
    }

    public static <C extends java.lang.Comparable<?>> com.google.common.collect.Range<C> openClosed(C lower, C upper) {
        return create(com.google.common.collect.Cut.aboveValue(lower), com.google.common.collect.Cut.aboveValue(upper));
    }

    public static <C extends java.lang.Comparable<?>> com.google.common.collect.Range<C> range(C lower, com.google.common.collect.BoundType lowerType, C upper, com.google.common.collect.BoundType upperType) {
        com.google.common.base.Preconditions.checkNotNull(lowerType);
        com.google.common.base.Preconditions.checkNotNull(upperType);
        com.google.common.collect.Cut<C> lowerBound = lowerType == com.google.common.collect.BoundType.OPEN ? com.google.common.collect.Cut.aboveValue(lower) : com.google.common.collect.Cut.belowValue(lower);
        com.google.common.collect.Cut<C> upperBound = upperType == com.google.common.collect.BoundType.OPEN ? com.google.common.collect.Cut.belowValue(upper) : com.google.common.collect.Cut.aboveValue(upper);
        return create(lowerBound, upperBound);
    }

    public static <C extends java.lang.Comparable<?>> com.google.common.collect.Range<C> lessThan(C endpoint) {
        return create(com.google.common.collect.Cut.belowAll(), com.google.common.collect.Cut.belowValue(endpoint));
    }

    public static <C extends java.lang.Comparable<?>> com.google.common.collect.Range<C> atMost(C endpoint) {
        return create(com.google.common.collect.Cut.belowAll(), com.google.common.collect.Cut.aboveValue(endpoint));
    }

    /* renamed from: com.google.common.collect.Range$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$common$collect$BoundType;

        static {
            int[] iArr = new int[com.google.common.collect.BoundType.values().length];
            $SwitchMap$com$google$common$collect$BoundType = iArr;
            try {
                iArr[com.google.common.collect.BoundType.OPEN.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$common$collect$BoundType[com.google.common.collect.BoundType.CLOSED.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
        }
    }

    public static <C extends java.lang.Comparable<?>> com.google.common.collect.Range<C> upTo(C endpoint, com.google.common.collect.BoundType boundType) {
        int i = com.google.common.collect.Range.AnonymousClass1.$SwitchMap$com$google$common$collect$BoundType[boundType.ordinal()];
        if (i == 1) {
            return lessThan(endpoint);
        }
        if (i == 2) {
            return atMost(endpoint);
        }
        throw new java.lang.AssertionError();
    }

    public static <C extends java.lang.Comparable<?>> com.google.common.collect.Range<C> greaterThan(C endpoint) {
        return create(com.google.common.collect.Cut.aboveValue(endpoint), com.google.common.collect.Cut.aboveAll());
    }

    public static <C extends java.lang.Comparable<?>> com.google.common.collect.Range<C> atLeast(C endpoint) {
        return create(com.google.common.collect.Cut.belowValue(endpoint), com.google.common.collect.Cut.aboveAll());
    }

    public static <C extends java.lang.Comparable<?>> com.google.common.collect.Range<C> downTo(C endpoint, com.google.common.collect.BoundType boundType) {
        int i = com.google.common.collect.Range.AnonymousClass1.$SwitchMap$com$google$common$collect$BoundType[boundType.ordinal()];
        if (i == 1) {
            return greaterThan(endpoint);
        }
        if (i == 2) {
            return atLeast(endpoint);
        }
        throw new java.lang.AssertionError();
    }

    public static <C extends java.lang.Comparable<?>> com.google.common.collect.Range<C> all() {
        return (com.google.common.collect.Range<C>) ALL;
    }

    public static <C extends java.lang.Comparable<?>> com.google.common.collect.Range<C> singleton(C value) {
        return closed(value, value);
    }

    public static <C extends java.lang.Comparable<?>> com.google.common.collect.Range<C> encloseAll(java.lang.Iterable<C> values) {
        com.google.common.base.Preconditions.checkNotNull(values);
        if (values instanceof java.util.SortedSet) {
            java.util.SortedSet<? extends C> set = cast(values);
            java.util.Comparator<?> comparator = set.comparator();
            if (com.google.common.collect.Ordering.natural().equals(comparator) || comparator == null) {
                return closed((java.lang.Comparable) set.first(), (java.lang.Comparable) set.last());
            }
        }
        java.util.Iterator<C> valueIterator = values.iterator();
        java.lang.Comparable comparable = (java.lang.Comparable) com.google.common.base.Preconditions.checkNotNull(valueIterator.next());
        java.lang.Comparable comparable2 = comparable;
        while (valueIterator.hasNext()) {
            java.lang.Comparable comparable3 = (java.lang.Comparable) com.google.common.base.Preconditions.checkNotNull(valueIterator.next());
            comparable = (java.lang.Comparable) com.google.common.collect.Ordering.natural().min(comparable, comparable3);
            comparable2 = (java.lang.Comparable) com.google.common.collect.Ordering.natural().max(comparable2, comparable3);
        }
        return closed(comparable, comparable2);
    }

    private Range(com.google.common.collect.Cut<C> lowerBound, com.google.common.collect.Cut<C> upperBound) {
        this.lowerBound = (com.google.common.collect.Cut) com.google.common.base.Preconditions.checkNotNull(lowerBound);
        this.upperBound = (com.google.common.collect.Cut) com.google.common.base.Preconditions.checkNotNull(upperBound);
        if (lowerBound.compareTo((com.google.common.collect.Cut) upperBound) > 0 || lowerBound == com.google.common.collect.Cut.aboveAll() || upperBound == com.google.common.collect.Cut.belowAll()) {
            java.lang.String strValueOf = java.lang.String.valueOf(toString(lowerBound, upperBound));
            throw new java.lang.IllegalArgumentException(strValueOf.length() != 0 ? "Invalid range: ".concat(strValueOf) : new java.lang.String("Invalid range: "));
        }
    }

    public boolean hasLowerBound() {
        return this.lowerBound != com.google.common.collect.Cut.belowAll();
    }

    public C lowerEndpoint() {
        return (C) this.lowerBound.endpoint();
    }

    public com.google.common.collect.BoundType lowerBoundType() {
        return this.lowerBound.typeAsLowerBound();
    }

    public boolean hasUpperBound() {
        return this.upperBound != com.google.common.collect.Cut.aboveAll();
    }

    public C upperEndpoint() {
        return (C) this.upperBound.endpoint();
    }

    public com.google.common.collect.BoundType upperBoundType() {
        return this.upperBound.typeAsUpperBound();
    }

    public boolean isEmpty() {
        return this.lowerBound.equals(this.upperBound);
    }

    public boolean contains(C value) {
        com.google.common.base.Preconditions.checkNotNull(value);
        return this.lowerBound.isLessThan(value) && !this.upperBound.isLessThan(value);
    }

    @Override // com.google.common.base.Predicate
    @java.lang.Deprecated
    public boolean apply(C input) {
        return contains(input);
    }

    public boolean containsAll(java.lang.Iterable<? extends C> values) {
        if (com.google.common.collect.Iterables.isEmpty(values)) {
            return true;
        }
        if (values instanceof java.util.SortedSet) {
            java.util.SortedSet<? extends C> set = cast(values);
            java.util.Comparator<?> comparator = set.comparator();
            if (com.google.common.collect.Ordering.natural().equals(comparator) || comparator == null) {
                return contains((java.lang.Comparable) set.first()) && contains((java.lang.Comparable) set.last());
            }
        }
        for (C value : values) {
            if (!contains(value)) {
                return false;
            }
        }
        return true;
    }

    public boolean encloses(com.google.common.collect.Range<C> other) {
        return this.lowerBound.compareTo((com.google.common.collect.Cut) other.lowerBound) <= 0 && this.upperBound.compareTo((com.google.common.collect.Cut) other.upperBound) >= 0;
    }

    public boolean isConnected(com.google.common.collect.Range<C> other) {
        return this.lowerBound.compareTo((com.google.common.collect.Cut) other.upperBound) <= 0 && other.lowerBound.compareTo((com.google.common.collect.Cut) this.upperBound) <= 0;
    }

    public com.google.common.collect.Range<C> intersection(com.google.common.collect.Range<C> connectedRange) {
        int lowerCmp = this.lowerBound.compareTo((com.google.common.collect.Cut) connectedRange.lowerBound);
        int upperCmp = this.upperBound.compareTo((com.google.common.collect.Cut) connectedRange.upperBound);
        if (lowerCmp >= 0 && upperCmp <= 0) {
            return this;
        }
        if (lowerCmp <= 0 && upperCmp >= 0) {
            return connectedRange;
        }
        com.google.common.collect.Cut<C> newLower = lowerCmp >= 0 ? this.lowerBound : connectedRange.lowerBound;
        com.google.common.collect.Cut<C> newUpper = upperCmp <= 0 ? this.upperBound : connectedRange.upperBound;
        return create(newLower, newUpper);
    }

    public com.google.common.collect.Range<C> gap(com.google.common.collect.Range<C> otherRange) {
        if (this.lowerBound.compareTo((com.google.common.collect.Cut) otherRange.upperBound) < 0 && otherRange.lowerBound.compareTo((com.google.common.collect.Cut) this.upperBound) < 0) {
            java.lang.String strValueOf = java.lang.String.valueOf(this);
            java.lang.String strValueOf2 = java.lang.String.valueOf(otherRange);
            throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 39 + java.lang.String.valueOf(strValueOf2).length()).append("Ranges have a nonempty intersection: ").append(strValueOf).append(", ").append(strValueOf2).toString());
        }
        boolean isThisFirst = this.lowerBound.compareTo((com.google.common.collect.Cut) otherRange.lowerBound) < 0;
        com.google.common.collect.Range<C> firstRange = isThisFirst ? this : otherRange;
        com.google.common.collect.Range<C> secondRange = isThisFirst ? otherRange : this;
        return create(firstRange.upperBound, secondRange.lowerBound);
    }

    public com.google.common.collect.Range<C> span(com.google.common.collect.Range<C> other) {
        int lowerCmp = this.lowerBound.compareTo((com.google.common.collect.Cut) other.lowerBound);
        int upperCmp = this.upperBound.compareTo((com.google.common.collect.Cut) other.upperBound);
        if (lowerCmp <= 0 && upperCmp >= 0) {
            return this;
        }
        if (lowerCmp >= 0 && upperCmp <= 0) {
            return other;
        }
        com.google.common.collect.Cut<C> newLower = lowerCmp <= 0 ? this.lowerBound : other.lowerBound;
        com.google.common.collect.Cut<C> newUpper = upperCmp >= 0 ? this.upperBound : other.upperBound;
        return create(newLower, newUpper);
    }

    public com.google.common.collect.Range<C> canonical(com.google.common.collect.DiscreteDomain<C> domain) {
        com.google.common.base.Preconditions.checkNotNull(domain);
        com.google.common.collect.Cut<C> lower = this.lowerBound.canonical(domain);
        com.google.common.collect.Cut<C> upper = this.upperBound.canonical(domain);
        return (lower == this.lowerBound && upper == this.upperBound) ? this : create(lower, upper);
    }

    @Override // com.google.common.base.Predicate
    public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
        if (!(object instanceof com.google.common.collect.Range)) {
            return false;
        }
        com.google.common.collect.Range<?> other = (com.google.common.collect.Range) object;
        return this.lowerBound.equals(other.lowerBound) && this.upperBound.equals(other.upperBound);
    }

    public int hashCode() {
        return (this.lowerBound.hashCode() * 31) + this.upperBound.hashCode();
    }

    public java.lang.String toString() {
        return toString(this.lowerBound, this.upperBound);
    }

    private static java.lang.String toString(com.google.common.collect.Cut<?> lowerBound, com.google.common.collect.Cut<?> upperBound) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(16);
        lowerBound.describeAsLowerBound(sb);
        sb.append("..");
        upperBound.describeAsUpperBound(sb);
        return sb.toString();
    }

    private static <T> java.util.SortedSet<T> cast(java.lang.Iterable<T> iterable) {
        return (java.util.SortedSet) iterable;
    }

    java.lang.Object readResolve() {
        if (equals(ALL)) {
            return all();
        }
        return this;
    }

    static int compareOrThrow(java.lang.Comparable left, java.lang.Comparable right) {
        return left.compareTo(right);
    }

    private static class RangeLexOrdering extends com.google.common.collect.Ordering<com.google.common.collect.Range<?>> implements java.io.Serializable {
        static final com.google.common.collect.Ordering<com.google.common.collect.Range<?>> INSTANCE = new com.google.common.collect.Range.RangeLexOrdering();
        private static final long serialVersionUID = 0;

        private RangeLexOrdering() {
        }

        @Override // com.google.common.collect.Ordering, java.util.Comparator
        public int compare(com.google.common.collect.Range<?> left, com.google.common.collect.Range<?> right) {
            return com.google.common.collect.ComparisonChain.start().compare(left.lowerBound, right.lowerBound).compare(left.upperBound, right.upperBound).result();
        }
    }
}
