package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface BlockingService {
    com.google.crypto.tink.shaded.protobuf.Message callBlockingMethod(com.google.crypto.tink.shaded.protobuf.Descriptors.MethodDescriptor method, com.google.crypto.tink.shaded.protobuf.RpcController controller, com.google.crypto.tink.shaded.protobuf.Message request) throws com.google.crypto.tink.shaded.protobuf.ServiceException;

    com.google.crypto.tink.shaded.protobuf.Descriptors.ServiceDescriptor getDescriptorForType();

    com.google.crypto.tink.shaded.protobuf.Message getRequestPrototype(com.google.crypto.tink.shaded.protobuf.Descriptors.MethodDescriptor method);

    com.google.crypto.tink.shaded.protobuf.Message getResponsePrototype(com.google.crypto.tink.shaded.protobuf.Descriptors.MethodDescriptor method);
}
