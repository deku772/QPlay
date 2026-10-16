package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class UncheckedExecutionException extends java.lang.RuntimeException {
    private static final long serialVersionUID = 0;

    protected UncheckedExecutionException() {
    }

    protected UncheckedExecutionException(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String message) {
        super(message);
    }

    public UncheckedExecutionException(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String message, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Throwable cause) {
        super(message, cause);
    }

    public UncheckedExecutionException(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Throwable cause) {
        super(cause);
    }
}
