package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class Striped<L> {
    private static final int ALL_SET = -1;
    private static final int LARGE_LAZY_CUTOFF = 1024;
    private static final com.google.common.base.Supplier<java.util.concurrent.locks.ReadWriteLock> READ_WRITE_LOCK_SUPPLIER = new com.google.common.base.Supplier<java.util.concurrent.locks.ReadWriteLock>() { // from class: com.google.common.util.concurrent.Striped.5
        @Override // com.google.common.base.Supplier
        public java.util.concurrent.locks.ReadWriteLock get() {
            return new java.util.concurrent.locks.ReentrantReadWriteLock();
        }
    };
    private static final com.google.common.base.Supplier<java.util.concurrent.locks.ReadWriteLock> WEAK_SAFE_READ_WRITE_LOCK_SUPPLIER = new com.google.common.base.Supplier<java.util.concurrent.locks.ReadWriteLock>() { // from class: com.google.common.util.concurrent.Striped.6
        @Override // com.google.common.base.Supplier
        public java.util.concurrent.locks.ReadWriteLock get() {
            return new com.google.common.util.concurrent.Striped.WeakSafeReadWriteLock();
        }
    };

    public abstract L get(java.lang.Object obj);

    public abstract L getAt(int i);

    abstract int indexFor(java.lang.Object obj);

    public abstract int size();

    private Striped() {
    }

    public java.lang.Iterable<L> bulkGet(java.lang.Iterable<?> keys) {
        java.lang.Object[] array = com.google.common.collect.Iterables.toArray(keys, java.lang.Object.class);
        if (array.length == 0) {
            return com.google.common.collect.ImmutableList.of();
        }
        int[] stripes = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            stripes[i] = indexFor(array[i]);
        }
        java.util.Arrays.sort(stripes);
        int previousStripe = stripes[0];
        array[0] = getAt(previousStripe);
        for (int i2 = 1; i2 < array.length; i2++) {
            int currentStripe = stripes[i2];
            if (currentStripe == previousStripe) {
                array[i2] = array[i2 - 1];
            } else {
                array[i2] = getAt(currentStripe);
                previousStripe = currentStripe;
            }
        }
        java.util.List<L> asList = java.util.Arrays.asList(array);
        return java.util.Collections.unmodifiableList(asList);
    }

    static <L> com.google.common.util.concurrent.Striped<L> custom(int stripes, com.google.common.base.Supplier<L> supplier) {
        return new com.google.common.util.concurrent.Striped.CompactStriped(stripes, supplier);
    }

    public static com.google.common.util.concurrent.Striped<java.util.concurrent.locks.Lock> lock(int stripes) {
        return custom(stripes, new com.google.common.base.Supplier<java.util.concurrent.locks.Lock>() { // from class: com.google.common.util.concurrent.Striped.1
            @Override // com.google.common.base.Supplier
            public java.util.concurrent.locks.Lock get() {
                return new com.google.common.util.concurrent.Striped.PaddedLock();
            }
        });
    }

    public static com.google.common.util.concurrent.Striped<java.util.concurrent.locks.Lock> lazyWeakLock(int stripes) {
        return lazy(stripes, new com.google.common.base.Supplier<java.util.concurrent.locks.Lock>() { // from class: com.google.common.util.concurrent.Striped.2
            @Override // com.google.common.base.Supplier
            public java.util.concurrent.locks.Lock get() {
                return new java.util.concurrent.locks.ReentrantLock(false);
            }
        });
    }

    private static <L> com.google.common.util.concurrent.Striped<L> lazy(int stripes, com.google.common.base.Supplier<L> supplier) {
        if (stripes < LARGE_LAZY_CUTOFF) {
            return new com.google.common.util.concurrent.Striped.SmallLazyStriped(stripes, supplier);
        }
        return new com.google.common.util.concurrent.Striped.LargeLazyStriped(stripes, supplier);
    }

    public static com.google.common.util.concurrent.Striped<java.util.concurrent.Semaphore> semaphore(int stripes, final int permits) {
        return custom(stripes, new com.google.common.base.Supplier<java.util.concurrent.Semaphore>() { // from class: com.google.common.util.concurrent.Striped.3
            @Override // com.google.common.base.Supplier
            public java.util.concurrent.Semaphore get() {
                return new com.google.common.util.concurrent.Striped.PaddedSemaphore(permits);
            }
        });
    }

    public static com.google.common.util.concurrent.Striped<java.util.concurrent.Semaphore> lazyWeakSemaphore(int stripes, final int permits) {
        return lazy(stripes, new com.google.common.base.Supplier<java.util.concurrent.Semaphore>() { // from class: com.google.common.util.concurrent.Striped.4
            @Override // com.google.common.base.Supplier
            public java.util.concurrent.Semaphore get() {
                return new java.util.concurrent.Semaphore(permits, false);
            }
        });
    }

    public static com.google.common.util.concurrent.Striped<java.util.concurrent.locks.ReadWriteLock> readWriteLock(int stripes) {
        return custom(stripes, READ_WRITE_LOCK_SUPPLIER);
    }

    public static com.google.common.util.concurrent.Striped<java.util.concurrent.locks.ReadWriteLock> lazyWeakReadWriteLock(int stripes) {
        return lazy(stripes, WEAK_SAFE_READ_WRITE_LOCK_SUPPLIER);
    }

    private static final class WeakSafeReadWriteLock implements java.util.concurrent.locks.ReadWriteLock {
        private final java.util.concurrent.locks.ReadWriteLock delegate = new java.util.concurrent.locks.ReentrantReadWriteLock();

        WeakSafeReadWriteLock() {
        }

        @Override // java.util.concurrent.locks.ReadWriteLock
        public java.util.concurrent.locks.Lock readLock() {
            return new com.google.common.util.concurrent.Striped.WeakSafeLock(this.delegate.readLock(), this);
        }

        @Override // java.util.concurrent.locks.ReadWriteLock
        public java.util.concurrent.locks.Lock writeLock() {
            return new com.google.common.util.concurrent.Striped.WeakSafeLock(this.delegate.writeLock(), this);
        }
    }

    private static final class WeakSafeLock extends com.google.common.util.concurrent.ForwardingLock {
        private final java.util.concurrent.locks.Lock delegate;
        private final com.google.common.util.concurrent.Striped.WeakSafeReadWriteLock strongReference;

        WeakSafeLock(java.util.concurrent.locks.Lock delegate, com.google.common.util.concurrent.Striped.WeakSafeReadWriteLock strongReference) {
            this.delegate = delegate;
            this.strongReference = strongReference;
        }

        @Override // com.google.common.util.concurrent.ForwardingLock
        java.util.concurrent.locks.Lock delegate() {
            return this.delegate;
        }

        @Override // com.google.common.util.concurrent.ForwardingLock, java.util.concurrent.locks.Lock
        public java.util.concurrent.locks.Condition newCondition() {
            return new com.google.common.util.concurrent.Striped.WeakSafeCondition(this.delegate.newCondition(), this.strongReference);
        }
    }

    private static final class WeakSafeCondition extends com.google.common.util.concurrent.ForwardingCondition {
        private final java.util.concurrent.locks.Condition delegate;
        private final com.google.common.util.concurrent.Striped.WeakSafeReadWriteLock strongReference;

        WeakSafeCondition(java.util.concurrent.locks.Condition delegate, com.google.common.util.concurrent.Striped.WeakSafeReadWriteLock strongReference) {
            this.delegate = delegate;
            this.strongReference = strongReference;
        }

        @Override // com.google.common.util.concurrent.ForwardingCondition
        java.util.concurrent.locks.Condition delegate() {
            return this.delegate;
        }
    }

    private static abstract class PowerOfTwoStriped<L> extends com.google.common.util.concurrent.Striped<L> {
        final int mask;

        PowerOfTwoStriped(int stripes) {
            super();
            com.google.common.base.Preconditions.checkArgument(stripes > 0, "Stripes must be positive");
            this.mask = stripes > 1073741824 ? -1 : com.google.common.util.concurrent.Striped.ceilToPowerOfTwo(stripes) - 1;
        }

        @Override // com.google.common.util.concurrent.Striped
        final int indexFor(java.lang.Object key) {
            int hash = com.google.common.util.concurrent.Striped.smear(key.hashCode());
            return this.mask & hash;
        }

        @Override // com.google.common.util.concurrent.Striped
        public final L get(java.lang.Object key) {
            return getAt(indexFor(key));
        }
    }

    private static class CompactStriped<L> extends com.google.common.util.concurrent.Striped.PowerOfTwoStriped<L> {
        private final java.lang.Object[] array;

        private CompactStriped(int stripes, com.google.common.base.Supplier<L> supplier) {
            super(stripes);
            com.google.common.base.Preconditions.checkArgument(stripes <= 1073741824, "Stripes must be <= 2^30)");
            this.array = new java.lang.Object[this.mask + 1];
            int i = 0;
            while (true) {
                java.lang.Object[] objArr = this.array;
                if (i < objArr.length) {
                    objArr[i] = supplier.get();
                    i++;
                } else {
                    return;
                }
            }
        }

        @Override // com.google.common.util.concurrent.Striped
        public L getAt(int i) {
            return (L) this.array[i];
        }

        @Override // com.google.common.util.concurrent.Striped
        public int size() {
            return this.array.length;
        }
    }

    static class SmallLazyStriped<L> extends com.google.common.util.concurrent.Striped.PowerOfTwoStriped<L> {
        final java.util.concurrent.atomic.AtomicReferenceArray<com.google.common.util.concurrent.Striped.SmallLazyStriped.ArrayReference<? extends L>> locks;
        final java.lang.ref.ReferenceQueue<L> queue;
        final int size;
        final com.google.common.base.Supplier<L> supplier;

        SmallLazyStriped(int stripes, com.google.common.base.Supplier<L> supplier) {
            super(stripes);
            this.queue = new java.lang.ref.ReferenceQueue<>();
            int i = this.mask == -1 ? Integer.MAX_VALUE : this.mask + 1;
            this.size = i;
            this.locks = new java.util.concurrent.atomic.AtomicReferenceArray<>(i);
            this.supplier = supplier;
        }

        @Override // com.google.common.util.concurrent.Striped
        public L getAt(int i) {
            if (this.size != Integer.MAX_VALUE) {
                com.google.common.base.Preconditions.checkElementIndex(i, size());
            }
            com.google.common.util.concurrent.Striped.SmallLazyStriped.ArrayReference<? extends L> arrayReference = this.locks.get(i);
            L l = arrayReference == null ? null : (L) arrayReference.get();
            if (l != null) {
                return l;
            }
            L l2 = this.supplier.get();
            com.google.common.util.concurrent.Striped.SmallLazyStriped.ArrayReference<? extends L> arrayReference2 = new com.google.common.util.concurrent.Striped.SmallLazyStriped.ArrayReference<>(l2, i, this.queue);
            while (!this.locks.compareAndSet(i, arrayReference, arrayReference2)) {
                arrayReference = this.locks.get(i);
                L l3 = (L) (arrayReference == null ? null : arrayReference.get());
                if (l3 != null) {
                    return l3;
                }
            }
            drainQueue();
            return l2;
        }

        private void drainQueue() {
            while (true) {
                java.lang.ref.Reference<? extends L> ref = this.queue.poll();
                if (ref != null) {
                    com.google.common.util.concurrent.Striped.SmallLazyStriped.ArrayReference<? extends L> arrayRef = (com.google.common.util.concurrent.Striped.SmallLazyStriped.ArrayReference) ref;
                    this.locks.compareAndSet(arrayRef.index, arrayRef, null);
                } else {
                    return;
                }
            }
        }

        @Override // com.google.common.util.concurrent.Striped
        public int size() {
            return this.size;
        }

        private static final class ArrayReference<L> extends java.lang.ref.WeakReference<L> {
            final int index;

            ArrayReference(L referent, int index, java.lang.ref.ReferenceQueue<L> queue) {
                super(referent, queue);
                this.index = index;
            }
        }
    }

    static class LargeLazyStriped<L> extends com.google.common.util.concurrent.Striped.PowerOfTwoStriped<L> {
        final java.util.concurrent.ConcurrentMap<java.lang.Integer, L> locks;
        final int size;
        final com.google.common.base.Supplier<L> supplier;

        LargeLazyStriped(int stripes, com.google.common.base.Supplier<L> supplier) {
            super(stripes);
            this.size = this.mask == -1 ? Integer.MAX_VALUE : this.mask + 1;
            this.supplier = supplier;
            this.locks = new com.google.common.collect.MapMaker().weakValues().makeMap();
        }

        @Override // com.google.common.util.concurrent.Striped
        public L getAt(int i) {
            if (this.size != Integer.MAX_VALUE) {
                com.google.common.base.Preconditions.checkElementIndex(i, size());
            }
            L l = this.locks.get(java.lang.Integer.valueOf(i));
            if (l != null) {
                return l;
            }
            L l2 = this.supplier.get();
            return (L) com.google.common.base.MoreObjects.firstNonNull(this.locks.putIfAbsent(java.lang.Integer.valueOf(i), l2), l2);
        }

        @Override // com.google.common.util.concurrent.Striped
        public int size() {
            return this.size;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int ceilToPowerOfTwo(int x) {
        return 1 << com.google.common.math.IntMath.log2(x, java.math.RoundingMode.CEILING);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int smear(int hashCode) {
        int hashCode2 = hashCode ^ ((hashCode >>> 20) ^ (hashCode >>> 12));
        return ((hashCode2 >>> 7) ^ hashCode2) ^ (hashCode2 >>> 4);
    }

    private static class PaddedLock extends java.util.concurrent.locks.ReentrantLock {
        long unused1;
        long unused2;
        long unused3;

        PaddedLock() {
            super(false);
        }
    }

    private static class PaddedSemaphore extends java.util.concurrent.Semaphore {
        long unused1;
        long unused2;
        long unused3;

        PaddedSemaphore(int permits) {
            super(permits, false);
        }
    }
}
