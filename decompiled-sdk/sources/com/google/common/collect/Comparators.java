package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Comparators {
    private Comparators() {
    }

    public static <T, S extends T> java.util.Comparator<java.lang.Iterable<S>> lexicographical(java.util.Comparator<T> comparator) {
        return new com.google.common.collect.LexicographicalOrdering((java.util.Comparator) com.google.common.base.Preconditions.checkNotNull(comparator));
    }

    public static <T> boolean isInOrder(java.lang.Iterable<? extends T> iterable, java.util.Comparator<T> comparator) {
        com.google.common.base.Preconditions.checkNotNull(comparator);
        java.util.Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            T prev = it.next();
            while (it.hasNext()) {
                T next = it.next();
                if (comparator.compare(prev, next) > 0) {
                    return false;
                }
                prev = next;
            }
            return true;
        }
        return true;
    }

    public static <T> boolean isInStrictOrder(java.lang.Iterable<? extends T> iterable, java.util.Comparator<T> comparator) {
        com.google.common.base.Preconditions.checkNotNull(comparator);
        java.util.Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            T prev = it.next();
            while (it.hasNext()) {
                T next = it.next();
                if (comparator.compare(prev, next) >= 0) {
                    return false;
                }
                prev = next;
            }
            return true;
        }
        return true;
    }

    public static <T extends java.lang.Comparable<? super T>> T min(T a, T b) {
        return a.compareTo(b) <= 0 ? a : b;
    }

    public static <T> T min(@org.checkerframework.checker.nullness.compatqual.NullableDecl T a, @org.checkerframework.checker.nullness.compatqual.NullableDecl T b, java.util.Comparator<T> comparator) {
        return comparator.compare(a, b) <= 0 ? a : b;
    }

    public static <T extends java.lang.Comparable<? super T>> T max(T a, T b) {
        return a.compareTo(b) >= 0 ? a : b;
    }

    public static <T> T max(@org.checkerframework.checker.nullness.compatqual.NullableDecl T a, @org.checkerframework.checker.nullness.compatqual.NullableDecl T b, java.util.Comparator<T> comparator) {
        return comparator.compare(a, b) >= 0 ? a : b;
    }
}
