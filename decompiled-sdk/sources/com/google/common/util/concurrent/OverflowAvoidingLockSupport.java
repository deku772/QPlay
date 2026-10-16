package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class OverflowAvoidingLockSupport {
    static final long MAX_NANOSECONDS_THRESHOLD = 2147483647999999999L;

    private OverflowAvoidingLockSupport() {
    }

    static void parkNanos(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object blocker, long nanos) {
        java.util.concurrent.locks.LockSupport.parkNanos(blocker, java.lang.Math.min(nanos, MAX_NANOSECONDS_THRESHOLD));
    }
}
