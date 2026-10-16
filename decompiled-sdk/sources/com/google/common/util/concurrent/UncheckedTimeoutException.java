package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class UncheckedTimeoutException extends java.lang.RuntimeException {
    private static final long serialVersionUID = 0;

    public UncheckedTimeoutException() {
    }

    public UncheckedTimeoutException(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String message) {
        super(message);
    }

    public UncheckedTimeoutException(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Throwable cause) {
        super(cause);
    }

    public UncheckedTimeoutException(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String message, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Throwable cause) {
        super(message, cause);
    }
}
