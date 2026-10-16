package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
abstract class InterruptibleTask<T> extends java.util.concurrent.atomic.AtomicReference<java.lang.Runnable> implements java.lang.Runnable {
    private static final java.lang.Runnable DONE;
    private static final java.lang.Runnable INTERRUPTING;
    private static final int MAX_BUSY_WAIT_SPINS = 1000;
    private static final java.lang.Runnable PARKED;

    abstract void afterRanInterruptibly(@org.checkerframework.checker.nullness.compatqual.NullableDecl T t, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Throwable th);

    abstract boolean isDone();

    abstract T runInterruptibly() throws java.lang.Exception;

    abstract java.lang.String toPendingString();

    InterruptibleTask() {
    }

    static {
        DONE = new com.google.common.util.concurrent.InterruptibleTask.DoNothingRunnable();
        INTERRUPTING = new com.google.common.util.concurrent.InterruptibleTask.DoNothingRunnable();
        PARKED = new com.google.common.util.concurrent.InterruptibleTask.DoNothingRunnable();
    }

    private static final class DoNothingRunnable implements java.lang.Runnable {
        private DoNothingRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() throws java.lang.Exception {
        /*
            r12 = this;
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r1 = 0
            boolean r1 = r12.compareAndSet(r1, r0)
            if (r1 != 0) goto Lc
            return
        Lc:
            boolean r1 = r12.isDone()
            r2 = 1
            r1 = r1 ^ r2
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 1000(0x3e8, float:1.401E-42)
            if (r1 == 0) goto L70
            java.lang.Object r7 = r12.runInterruptibly()     // Catch: java.lang.Throwable -> L1f
            r3 = r7
            goto L70
        L1f:
            r7 = move-exception
            r4 = r7
            java.lang.Runnable r7 = com.google.common.util.concurrent.InterruptibleTask.DONE
            boolean r7 = r12.compareAndSet(r0, r7)
            if (r7 != 0) goto L6a
            r7 = 0
            r8 = 0
            java.lang.Object r9 = r12.get()
            java.lang.Runnable r9 = (java.lang.Runnable) r9
        L31:
            java.lang.Runnable r10 = com.google.common.util.concurrent.InterruptibleTask.INTERRUPTING
            if (r9 == r10) goto L40
            java.lang.Runnable r11 = com.google.common.util.concurrent.InterruptibleTask.PARKED
            if (r9 != r11) goto L3a
            goto L40
        L3a:
            if (r7 == 0) goto L6a
            r0.interrupt()
            goto L6a
        L40:
            int r8 = r8 + 1
            if (r8 <= r6) goto L5f
            java.lang.Runnable r11 = com.google.common.util.concurrent.InterruptibleTask.PARKED
            if (r9 == r11) goto L4e
            boolean r10 = r12.compareAndSet(r10, r11)
            if (r10 == 0) goto L62
        L4e:
            boolean r10 = java.lang.Thread.interrupted()
            if (r10 != 0) goto L59
            if (r7 == 0) goto L57
            goto L59
        L57:
            r10 = r5
            goto L5a
        L59:
            r10 = r2
        L5a:
            r7 = r10
            java.util.concurrent.locks.LockSupport.park(r12)
            goto L62
        L5f:
            java.lang.Thread.yield()
        L62:
            java.lang.Object r10 = r12.get()
            r9 = r10
            java.lang.Runnable r9 = (java.lang.Runnable) r9
            goto L31
        L6a:
            if (r1 == 0) goto Lbc
        L6c:
            r12.afterRanInterruptibly(r3, r4)
            goto Lbc
        L70:
            java.lang.Runnable r7 = com.google.common.util.concurrent.InterruptibleTask.DONE
            boolean r7 = r12.compareAndSet(r0, r7)
            if (r7 != 0) goto Lb9
            r7 = 0
            r8 = 0
            java.lang.Object r9 = r12.get()
            java.lang.Runnable r9 = (java.lang.Runnable) r9
        L80:
            java.lang.Runnable r10 = com.google.common.util.concurrent.InterruptibleTask.INTERRUPTING
            if (r9 == r10) goto L8f
            java.lang.Runnable r11 = com.google.common.util.concurrent.InterruptibleTask.PARKED
            if (r9 != r11) goto L89
            goto L8f
        L89:
            if (r7 == 0) goto Lb9
            r0.interrupt()
            goto Lb9
        L8f:
            int r8 = r8 + 1
            if (r8 <= r6) goto Lae
            java.lang.Runnable r11 = com.google.common.util.concurrent.InterruptibleTask.PARKED
            if (r9 == r11) goto L9d
            boolean r10 = r12.compareAndSet(r10, r11)
            if (r10 == 0) goto Lb1
        L9d:
            boolean r10 = java.lang.Thread.interrupted()
            if (r10 != 0) goto La8
            if (r7 == 0) goto La6
            goto La8
        La6:
            r10 = r5
            goto La9
        La8:
            r10 = r2
        La9:
            r7 = r10
            java.util.concurrent.locks.LockSupport.park(r12)
            goto Lb1
        Lae:
            java.lang.Thread.yield()
        Lb1:
            java.lang.Object r10 = r12.get()
            r9 = r10
            java.lang.Runnable r9 = (java.lang.Runnable) r9
            goto L80
        Lb9:
            if (r1 == 0) goto Lbc
            goto L6c
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.util.concurrent.InterruptibleTask.run():void");
    }

    final void interruptTask() {
        java.lang.Runnable currentRunner = get();
        if ((currentRunner instanceof java.lang.Thread) && compareAndSet(currentRunner, INTERRUPTING)) {
            try {
                ((java.lang.Thread) currentRunner).interrupt();
            } finally {
                java.lang.Runnable prev = getAndSet(DONE);
                if (prev == PARKED) {
                    java.util.concurrent.locks.LockSupport.unpark((java.lang.Thread) currentRunner);
                }
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final java.lang.String toString() {
        java.lang.String result;
        java.lang.Runnable state = get();
        if (state == DONE) {
            result = "running=[DONE]";
        } else if (state == INTERRUPTING) {
            result = "running=[INTERRUPTED]";
        } else if (state instanceof java.lang.Thread) {
            java.lang.String name = ((java.lang.Thread) state).getName();
            result = new java.lang.StringBuilder(java.lang.String.valueOf(name).length() + 21).append("running=[RUNNING ON ").append(name).append("]").toString();
        } else {
            result = "running=[NOT STARTED YET]";
        }
        java.lang.String pendingString = toPendingString();
        return new java.lang.StringBuilder(java.lang.String.valueOf(result).length() + 2 + java.lang.String.valueOf(pendingString).length()).append(result).append(", ").append(pendingString).toString();
    }
}
