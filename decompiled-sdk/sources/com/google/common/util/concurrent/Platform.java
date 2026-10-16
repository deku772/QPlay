package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class Platform {
    static boolean isInstanceOfThrowableClass(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Throwable t, java.lang.Class<? extends java.lang.Throwable> expectedClass) {
        return expectedClass.isInstance(t);
    }

    private Platform() {
    }
}
