package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface RpcController {
    java.lang.String errorText();

    boolean failed();

    boolean isCanceled();

    void notifyOnCancel(com.google.crypto.tink.shaded.protobuf.RpcCallback<java.lang.Object> callback);

    void reset();

    void setFailed(java.lang.String reason);

    void startCancel();
}
