package com.google.common.base;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Objects extends com.google.common.base.ExtraObjectsMethodsForWeb {
    private Objects() {
    }

    public static boolean equal(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object a, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object b) {
        return a == b || (a != null && a.equals(b));
    }

    public static int hashCode(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object... objects) {
        return java.util.Arrays.hashCode(objects);
    }
}
