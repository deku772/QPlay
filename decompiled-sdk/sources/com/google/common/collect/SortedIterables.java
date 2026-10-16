package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class SortedIterables {
    private SortedIterables() {
    }

    public static boolean hasSameComparator(java.util.Comparator<?> comparator, java.lang.Iterable<?> elements) {
        java.util.Comparator<?> comparator2;
        com.google.common.base.Preconditions.checkNotNull(comparator);
        com.google.common.base.Preconditions.checkNotNull(elements);
        if (elements instanceof java.util.SortedSet) {
            comparator2 = comparator((java.util.SortedSet) elements);
        } else if (elements instanceof com.google.common.collect.SortedIterable) {
            comparator2 = ((com.google.common.collect.SortedIterable) elements).comparator();
        } else {
            return false;
        }
        return comparator.equals(comparator2);
    }

    public static <E> java.util.Comparator<? super E> comparator(java.util.SortedSet<E> sortedSet) {
        java.util.Comparator<? super E> result = sortedSet.comparator();
        if (result == null) {
            return com.google.common.collect.Ordering.natural();
        }
        return result;
    }
}
