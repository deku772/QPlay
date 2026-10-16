package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class ExecutionError extends java.lang.Error {
    private static final long serialVersionUID = 0;

    protected ExecutionError() {
    }

    protected ExecutionError(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String message) {
        super(message);
    }

    public ExecutionError(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String message, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Error cause) {
        super(message, cause);
    }

    public ExecutionError(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Error cause) {
        super(cause);
    }
}
