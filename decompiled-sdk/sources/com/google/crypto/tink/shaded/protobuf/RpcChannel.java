package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface RpcChannel {
    void callMethod(com.google.crypto.tink.shaded.protobuf.Descriptors.MethodDescriptor method, com.google.crypto.tink.shaded.protobuf.RpcController controller, com.google.crypto.tink.shaded.protobuf.Message request, com.google.crypto.tink.shaded.protobuf.Message responsePrototype, com.google.crypto.tink.shaded.protobuf.RpcCallback<com.google.crypto.tink.shaded.protobuf.Message> done);
}
