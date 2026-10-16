package com.google.common.hash;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
abstract class Striped64 extends java.lang.Number {
    private static final sun.misc.Unsafe UNSAFE;
    private static final long baseOffset;
    private static final long busyOffset;
    volatile transient long base;
    volatile transient int busy;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    volatile transient com.google.common.hash.Striped64.Cell[] cells;
    static final java.lang.ThreadLocal<int[]> threadHashCode = new java.lang.ThreadLocal<>();
    static final java.util.Random rng = new java.util.Random();
    static final int NCPU = java.lang.Runtime.getRuntime().availableProcessors();

    abstract long fn(long j, long j2);

    static final class Cell {
        private static final sun.misc.Unsafe UNSAFE;
        private static final long valueOffset;
        volatile long p0;
        volatile long p1;
        volatile long p2;
        volatile long p3;
        volatile long p4;
        volatile long p5;
        volatile long p6;
        volatile long q0;
        volatile long q1;
        volatile long q2;
        volatile long q3;
        volatile long q4;
        volatile long q5;
        volatile long q6;
        volatile long value;

        Cell(long x) {
            this.value = x;
        }

        final boolean cas(long cmp, long val) {
            return UNSAFE.compareAndSwapLong(this, valueOffset, cmp, val);
        }

        static {
            try {
                sun.misc.Unsafe unsafe = com.google.common.hash.Striped64.getUnsafe();
                UNSAFE = unsafe;
                valueOffset = unsafe.objectFieldOffset(com.google.common.hash.Striped64.Cell.class.getDeclaredField("value"));
            } catch (java.lang.Exception e) {
                throw new java.lang.Error(e);
            }
        }
    }

    static {
        try {
            sun.misc.Unsafe unsafe = getUnsafe();
            UNSAFE = unsafe;
            baseOffset = unsafe.objectFieldOffset(com.google.common.hash.Striped64.class.getDeclaredField("base"));
            busyOffset = unsafe.objectFieldOffset(com.google.common.hash.Striped64.class.getDeclaredField("busy"));
        } catch (java.lang.Exception e) {
            throw new java.lang.Error(e);
        }
    }

    Striped64() {
    }

    final boolean casBase(long cmp, long val) {
        return UNSAFE.compareAndSwapLong(this, baseOffset, cmp, val);
    }

    final boolean casBusy() {
        return UNSAFE.compareAndSwapInt(this, busyOffset, 0, 1);
    }

    /* JADX WARN: Finally extract failed */
    final void retryUpdate(long x, @org.checkerframework.checker.nullness.compatqual.NullableDecl int[] hc, boolean wasUncontended) {
        int r;
        int[] hc2;
        boolean wasUncontended2;
        int i;
        boolean wasUncontended3;
        int m;
        int i2 = 0;
        if (hc == null) {
            int[] iArr = new int[1];
            hc2 = iArr;
            threadHashCode.set(iArr);
            int r2 = rng.nextInt();
            int i3 = r2 != 0 ? r2 : 1;
            hc2[0] = i3;
            r = i3;
        } else {
            r = hc[0];
            hc2 = hc;
        }
        int h = r;
        boolean collide = false;
        boolean wasUncontended4 = wasUncontended;
        while (true) {
            com.google.common.hash.Striped64.Cell[] as = this.cells;
            if (as != null) {
                int n = as.length;
                if (n <= 0) {
                    wasUncontended2 = wasUncontended4;
                } else {
                    com.google.common.hash.Striped64.Cell a = as[(n - 1) & h];
                    if (a == null) {
                        if (this.busy == 0) {
                            com.google.common.hash.Striped64.Cell r3 = new com.google.common.hash.Striped64.Cell(x);
                            if (this.busy == 0 && casBusy()) {
                                boolean created = false;
                                try {
                                    com.google.common.hash.Striped64.Cell[] rs = this.cells;
                                    if (rs != null && (m = rs.length) > 0) {
                                        int j = (m - 1) & h;
                                        if (rs[j] == null) {
                                            rs[j] = r3;
                                            created = true;
                                        }
                                    }
                                    this.busy = i2;
                                    if (created) {
                                        return;
                                    }
                                } catch (java.lang.Throwable th) {
                                    this.busy = i2;
                                    throw th;
                                }
                            }
                        }
                        collide = false;
                        int h2 = (h << 13) ^ h;
                        int h3 = h2 ^ (h2 >>> 17);
                        int h4 = h3 ^ (h3 << 5);
                        hc2[0] = h4;
                        h = h4;
                        wasUncontended3 = wasUncontended4;
                        i = 0;
                    } else {
                        if (!wasUncontended4) {
                            wasUncontended4 = true;
                        } else {
                            long v = a.value;
                            boolean wasUncontended5 = wasUncontended4;
                            if (!a.cas(v, fn(v, x))) {
                                if (n >= NCPU || this.cells != as) {
                                    collide = false;
                                    wasUncontended4 = wasUncontended5;
                                } else if (!collide) {
                                    collide = true;
                                    wasUncontended4 = wasUncontended5;
                                } else if (this.busy == 0 && casBusy()) {
                                    try {
                                        if (this.cells == as) {
                                            com.google.common.hash.Striped64.Cell[] rs2 = new com.google.common.hash.Striped64.Cell[n << 1];
                                            for (int i4 = 0; i4 < n; i4++) {
                                                rs2[i4] = as[i4];
                                            }
                                            this.cells = rs2;
                                        }
                                        i2 = 0;
                                        this.busy = 0;
                                        collide = false;
                                        wasUncontended4 = wasUncontended5;
                                    } finally {
                                    }
                                } else {
                                    wasUncontended4 = wasUncontended5;
                                }
                            } else {
                                return;
                            }
                        }
                        int h22 = (h << 13) ^ h;
                        int h32 = h22 ^ (h22 >>> 17);
                        int h42 = h32 ^ (h32 << 5);
                        hc2[0] = h42;
                        h = h42;
                        wasUncontended3 = wasUncontended4;
                        i = 0;
                    }
                    i2 = i;
                    wasUncontended4 = wasUncontended3;
                }
            } else {
                wasUncontended2 = wasUncontended4;
            }
            if (this.busy != 0 || this.cells != as || !casBusy()) {
                i = 0;
                long v2 = this.base;
                if (casBase(v2, fn(v2, x))) {
                    return;
                }
            } else {
                boolean init = false;
                try {
                    if (this.cells == as) {
                        com.google.common.hash.Striped64.Cell[] rs3 = new com.google.common.hash.Striped64.Cell[2];
                        rs3[h & 1] = new com.google.common.hash.Striped64.Cell(x);
                        this.cells = rs3;
                        init = true;
                    }
                    if (!init) {
                        i = 0;
                    } else {
                        return;
                    }
                } finally {
                }
            }
            wasUncontended3 = wasUncontended2;
            i2 = i;
            wasUncontended4 = wasUncontended3;
        }
    }

    final void internalReset(long initialValue) {
        com.google.common.hash.Striped64.Cell[] as = this.cells;
        this.base = initialValue;
        if (as != null) {
            for (com.google.common.hash.Striped64.Cell a : as) {
                if (a != null) {
                    a.value = initialValue;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static sun.misc.Unsafe getUnsafe() {
        try {
            return sun.misc.Unsafe.getUnsafe();
        } catch (java.lang.SecurityException e) {
            try {
                return (sun.misc.Unsafe) java.security.AccessController.doPrivileged(new java.security.PrivilegedExceptionAction<sun.misc.Unsafe>() { // from class: com.google.common.hash.Striped64.1
                    @Override // java.security.PrivilegedExceptionAction
                    public sun.misc.Unsafe run() throws java.lang.Exception {
                        for (java.lang.reflect.Field f : sun.misc.Unsafe.class.getDeclaredFields()) {
                            f.setAccessible(true);
                            java.lang.Object x = f.get(null);
                            if (sun.misc.Unsafe.class.isInstance(x)) {
                                return (sun.misc.Unsafe) sun.misc.Unsafe.class.cast(x);
                            }
                        }
                        throw new java.lang.NoSuchFieldError("the Unsafe");
                    }
                });
            } catch (java.security.PrivilegedActionException e2) {
                throw new java.lang.RuntimeException("Could not initialize intrinsics", e2.getCause());
            }
        }
    }
}
