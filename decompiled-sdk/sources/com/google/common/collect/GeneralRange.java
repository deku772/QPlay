package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class GeneralRange<T> implements java.io.Serializable {
    private final java.util.Comparator<? super T> comparator;
    private final boolean hasLowerBound;
    private final boolean hasUpperBound;
    private final com.google.common.collect.BoundType lowerBoundType;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private final T lowerEndpoint;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private transient com.google.common.collect.GeneralRange<T> reverse;
    private final com.google.common.collect.BoundType upperBoundType;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private final T upperEndpoint;

    static <T extends java.lang.Comparable> com.google.common.collect.GeneralRange<T> from(com.google.common.collect.Range<T> range) {
        java.lang.Comparable comparableLowerEndpoint = range.hasLowerBound() ? range.lowerEndpoint() : null;
        com.google.common.collect.BoundType lowerBoundType = range.hasLowerBound() ? range.lowerBoundType() : com.google.common.collect.BoundType.OPEN;
        java.lang.Comparable comparableUpperEndpoint = range.hasUpperBound() ? range.upperEndpoint() : null;
        com.google.common.collect.BoundType upperBoundType = range.hasUpperBound() ? range.upperBoundType() : com.google.common.collect.BoundType.OPEN;
        return new com.google.common.collect.GeneralRange<>(com.google.common.collect.Ordering.natural(), range.hasLowerBound(), comparableLowerEndpoint, lowerBoundType, range.hasUpperBound(), comparableUpperEndpoint, upperBoundType);
    }

    static <T> com.google.common.collect.GeneralRange<T> all(java.util.Comparator<? super T> comparator) {
        return new com.google.common.collect.GeneralRange<>(comparator, false, null, com.google.common.collect.BoundType.OPEN, false, null, com.google.common.collect.BoundType.OPEN);
    }

    static <T> com.google.common.collect.GeneralRange<T> downTo(java.util.Comparator<? super T> comparator, @org.checkerframework.checker.nullness.compatqual.NullableDecl T endpoint, com.google.common.collect.BoundType boundType) {
        return new com.google.common.collect.GeneralRange<>(comparator, true, endpoint, boundType, false, null, com.google.common.collect.BoundType.OPEN);
    }

    static <T> com.google.common.collect.GeneralRange<T> upTo(java.util.Comparator<? super T> comparator, @org.checkerframework.checker.nullness.compatqual.NullableDecl T endpoint, com.google.common.collect.BoundType boundType) {
        return new com.google.common.collect.GeneralRange<>(comparator, false, null, com.google.common.collect.BoundType.OPEN, true, endpoint, boundType);
    }

    static <T> com.google.common.collect.GeneralRange<T> range(java.util.Comparator<? super T> comparator, @org.checkerframework.checker.nullness.compatqual.NullableDecl T lower, com.google.common.collect.BoundType lowerType, @org.checkerframework.checker.nullness.compatqual.NullableDecl T upper, com.google.common.collect.BoundType upperType) {
        return new com.google.common.collect.GeneralRange<>(comparator, true, lower, lowerType, true, upper, upperType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private GeneralRange(java.util.Comparator<? super T> comparator, boolean hasLowerBound, @org.checkerframework.checker.nullness.compatqual.NullableDecl T t, com.google.common.collect.BoundType lowerBoundType, boolean hasUpperBound, @org.checkerframework.checker.nullness.compatqual.NullableDecl T t2, com.google.common.collect.BoundType upperBoundType) {
        this.comparator = (java.util.Comparator) com.google.common.base.Preconditions.checkNotNull(comparator);
        this.hasLowerBound = hasLowerBound;
        this.hasUpperBound = hasUpperBound;
        this.lowerEndpoint = t;
        this.lowerBoundType = (com.google.common.collect.BoundType) com.google.common.base.Preconditions.checkNotNull(lowerBoundType);
        this.upperEndpoint = t2;
        this.upperBoundType = (com.google.common.collect.BoundType) com.google.common.base.Preconditions.checkNotNull(upperBoundType);
        if (hasLowerBound) {
            comparator.compare(t, t);
        }
        if (hasUpperBound) {
            comparator.compare(t2, t2);
        }
        if (hasLowerBound && hasUpperBound) {
            int cmp = comparator.compare(t, t2);
            com.google.common.base.Preconditions.checkArgument(cmp <= 0, "lowerEndpoint (%s) > upperEndpoint (%s)", t, t2);
            if (cmp == 0) {
                com.google.common.base.Preconditions.checkArgument((upperBoundType != com.google.common.collect.BoundType.OPEN) | (lowerBoundType != com.google.common.collect.BoundType.OPEN));
            }
        }
    }

    java.util.Comparator<? super T> comparator() {
        return this.comparator;
    }

    boolean hasLowerBound() {
        return this.hasLowerBound;
    }

    boolean hasUpperBound() {
        return this.hasUpperBound;
    }

    boolean isEmpty() {
        return (hasUpperBound() && tooLow(getUpperEndpoint())) || (hasLowerBound() && tooHigh(getLowerEndpoint()));
    }

    boolean tooLow(@org.checkerframework.checker.nullness.compatqual.NullableDecl T t) {
        if (!hasLowerBound()) {
            return false;
        }
        T lbound = getLowerEndpoint();
        int cmp = this.comparator.compare(t, lbound);
        return ((getLowerBoundType() == com.google.common.collect.BoundType.OPEN) & (cmp == 0)) | (cmp < 0);
    }

    boolean tooHigh(@org.checkerframework.checker.nullness.compatqual.NullableDecl T t) {
        if (!hasUpperBound()) {
            return false;
        }
        T ubound = getUpperEndpoint();
        int cmp = this.comparator.compare(t, ubound);
        return ((getUpperBoundType() == com.google.common.collect.BoundType.OPEN) & (cmp == 0)) | (cmp > 0);
    }

    boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl T t) {
        return (tooLow(t) || tooHigh(t)) ? false : true;
    }

    com.google.common.collect.GeneralRange<T> intersect(com.google.common.collect.GeneralRange<T> other) {
        int cmp;
        T upEnd;
        int cmp2;
        com.google.common.collect.BoundType upType;
        int cmp3;
        com.google.common.base.Preconditions.checkNotNull(other);
        com.google.common.base.Preconditions.checkArgument(this.comparator.equals(other.comparator));
        boolean hasLowBound = this.hasLowerBound;
        T lowEnd = getLowerEndpoint();
        com.google.common.collect.BoundType lowType = getLowerBoundType();
        if (!hasLowerBound()) {
            hasLowBound = other.hasLowerBound;
            lowEnd = other.getLowerEndpoint();
            lowType = other.getLowerBoundType();
        } else if (other.hasLowerBound() && ((cmp = this.comparator.compare(getLowerEndpoint(), other.getLowerEndpoint())) < 0 || (cmp == 0 && other.getLowerBoundType() == com.google.common.collect.BoundType.OPEN))) {
            lowEnd = other.getLowerEndpoint();
            lowType = other.getLowerBoundType();
        }
        boolean hasUpBound = this.hasUpperBound;
        T upEnd2 = getUpperEndpoint();
        com.google.common.collect.BoundType upType2 = getUpperBoundType();
        if (!hasUpperBound()) {
            hasUpBound = other.hasUpperBound;
            T upEnd3 = other.getUpperEndpoint();
            upType2 = other.getUpperBoundType();
            upEnd = upEnd3;
        } else if (other.hasUpperBound() && ((cmp2 = this.comparator.compare(getUpperEndpoint(), other.getUpperEndpoint())) > 0 || (cmp2 == 0 && other.getUpperBoundType() == com.google.common.collect.BoundType.OPEN))) {
            T upEnd4 = other.getUpperEndpoint();
            upType2 = other.getUpperBoundType();
            upEnd = upEnd4;
        } else {
            upEnd = upEnd2;
        }
        if (hasLowBound && hasUpBound && ((cmp3 = this.comparator.compare(lowEnd, upEnd)) > 0 || (cmp3 == 0 && lowType == com.google.common.collect.BoundType.OPEN && upType2 == com.google.common.collect.BoundType.OPEN))) {
            lowEnd = upEnd;
            lowType = com.google.common.collect.BoundType.OPEN;
            com.google.common.collect.BoundType upType3 = com.google.common.collect.BoundType.CLOSED;
            upType = upType3;
        } else {
            upType = upType2;
        }
        return new com.google.common.collect.GeneralRange<>(this.comparator, hasLowBound, lowEnd, lowType, hasUpBound, upEnd, upType);
    }

    public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        if (!(obj instanceof com.google.common.collect.GeneralRange)) {
            return false;
        }
        com.google.common.collect.GeneralRange<?> r = (com.google.common.collect.GeneralRange) obj;
        return this.comparator.equals(r.comparator) && this.hasLowerBound == r.hasLowerBound && this.hasUpperBound == r.hasUpperBound && getLowerBoundType().equals(r.getLowerBoundType()) && getUpperBoundType().equals(r.getUpperBoundType()) && com.google.common.base.Objects.equal(getLowerEndpoint(), r.getLowerEndpoint()) && com.google.common.base.Objects.equal(getUpperEndpoint(), r.getUpperEndpoint());
    }

    public int hashCode() {
        return com.google.common.base.Objects.hashCode(this.comparator, getLowerEndpoint(), getLowerBoundType(), getUpperEndpoint(), getUpperBoundType());
    }

    com.google.common.collect.GeneralRange<T> reverse() {
        com.google.common.collect.GeneralRange<T> result = this.reverse;
        if (result == null) {
            com.google.common.collect.GeneralRange<T> result2 = new com.google.common.collect.GeneralRange<>(com.google.common.collect.Ordering.from(this.comparator).reverse(), this.hasUpperBound, getUpperEndpoint(), getUpperBoundType(), this.hasLowerBound, getLowerEndpoint(), getLowerBoundType());
            result2.reverse = this;
            this.reverse = result2;
            return result2;
        }
        return result;
    }

    public java.lang.String toString() {
        java.lang.String strValueOf = java.lang.String.valueOf(this.comparator);
        char c = this.lowerBoundType == com.google.common.collect.BoundType.CLOSED ? '[' : '(';
        java.lang.String strValueOf2 = java.lang.String.valueOf(this.hasLowerBound ? this.lowerEndpoint : "-∞");
        java.lang.String strValueOf3 = java.lang.String.valueOf(this.hasUpperBound ? this.upperEndpoint : "∞");
        return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 4 + java.lang.String.valueOf(strValueOf2).length() + java.lang.String.valueOf(strValueOf3).length()).append(strValueOf).append(":").append(c).append(strValueOf2).append(',').append(strValueOf3).append(this.upperBoundType == com.google.common.collect.BoundType.CLOSED ? ']' : ')').toString();
    }

    T getLowerEndpoint() {
        return this.lowerEndpoint;
    }

    com.google.common.collect.BoundType getLowerBoundType() {
        return this.lowerBoundType;
    }

    T getUpperEndpoint() {
        return this.upperEndpoint;
    }

    com.google.common.collect.BoundType getUpperBoundType() {
        return this.upperBoundType;
    }
}
