package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
abstract class AbstractRangeSet<C extends java.lang.Comparable> implements com.google.common.collect.RangeSet<C> {
    @Override // com.google.common.collect.RangeSet
    public abstract boolean encloses(com.google.common.collect.Range<C> range);

    @Override // com.google.common.collect.RangeSet
    public abstract com.google.common.collect.Range<C> rangeContaining(C c);

    AbstractRangeSet() {
    }

    @Override // com.google.common.collect.RangeSet
    public boolean contains(C value) {
        return rangeContaining(value) != null;
    }

    @Override // com.google.common.collect.RangeSet
    public boolean isEmpty() {
        return asRanges().isEmpty();
    }

    @Override // com.google.common.collect.RangeSet
    public void add(com.google.common.collect.Range<C> range) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.RangeSet
    public void remove(com.google.common.collect.Range<C> range) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // com.google.common.collect.RangeSet
    public void clear() {
        remove(com.google.common.collect.Range.all());
    }

    @Override // com.google.common.collect.RangeSet
    public boolean enclosesAll(com.google.common.collect.RangeSet<C> other) {
        return enclosesAll(other.asRanges());
    }

    @Override // com.google.common.collect.RangeSet
    public boolean enclosesAll(java.lang.Iterable<com.google.common.collect.Range<C>> ranges) {
        for (com.google.common.collect.Range<C> range : ranges) {
            if (!encloses(range)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.common.collect.RangeSet
    public void addAll(com.google.common.collect.RangeSet<C> other) {
        addAll(other.asRanges());
    }

    @Override // com.google.common.collect.RangeSet
    public void addAll(java.lang.Iterable<com.google.common.collect.Range<C>> ranges) {
        for (com.google.common.collect.Range<C> range : ranges) {
            add(range);
        }
    }

    @Override // com.google.common.collect.RangeSet
    public void removeAll(com.google.common.collect.RangeSet<C> other) {
        removeAll(other.asRanges());
    }

    @Override // com.google.common.collect.RangeSet
    public void removeAll(java.lang.Iterable<com.google.common.collect.Range<C>> ranges) {
        for (com.google.common.collect.Range<C> range : ranges) {
            remove(range);
        }
    }

    @Override // com.google.common.collect.RangeSet
    public boolean intersects(com.google.common.collect.Range<C> otherRange) {
        return !subRangeSet(otherRange).isEmpty();
    }

    @Override // com.google.common.collect.RangeSet
    public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof com.google.common.collect.RangeSet) {
            com.google.common.collect.RangeSet<?> other = (com.google.common.collect.RangeSet) obj;
            return asRanges().equals(other.asRanges());
        }
        return false;
    }

    @Override // com.google.common.collect.RangeSet
    public final int hashCode() {
        return asRanges().hashCode();
    }

    @Override // com.google.common.collect.RangeSet
    public final java.lang.String toString() {
        return asRanges().toString();
    }
}
