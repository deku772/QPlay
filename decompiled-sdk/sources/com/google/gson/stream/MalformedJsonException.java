package com.google.gson.stream;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class MalformedJsonException extends java.io.IOException {
    private static final long serialVersionUID = 1;

    public MalformedJsonException(java.lang.String msg) {
        super(msg);
    }

    public MalformedJsonException(java.lang.String msg, java.lang.Throwable throwable) {
        super(msg);
        initCause(throwable);
    }

    public MalformedJsonException(java.lang.Throwable throwable) {
        initCause(throwable);
    }
}
