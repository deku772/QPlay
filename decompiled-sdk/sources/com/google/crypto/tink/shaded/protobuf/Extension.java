package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class Extension<ContainingType extends com.google.crypto.tink.shaded.protobuf.MessageLite, Type> extends com.google.crypto.tink.shaded.protobuf.ExtensionLite<ContainingType, Type> {

    protected enum ExtensionType {
        IMMUTABLE,
        MUTABLE,
        PROTO1
    }

    public enum MessageType {
        PROTO1,
        PROTO2
    }

    protected abstract java.lang.Object fromReflectionType(java.lang.Object value);

    public abstract com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor getDescriptor();

    protected abstract com.google.crypto.tink.shaded.protobuf.Extension.ExtensionType getExtensionType();

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionLite
    public abstract com.google.crypto.tink.shaded.protobuf.Message getMessageDefaultInstance();

    protected abstract java.lang.Object singularFromReflectionType(java.lang.Object value);

    protected abstract java.lang.Object singularToReflectionType(java.lang.Object value);

    protected abstract java.lang.Object toReflectionType(java.lang.Object value);

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionLite
    final boolean isLite() {
        return false;
    }

    public com.google.crypto.tink.shaded.protobuf.Extension.MessageType getMessageType() {
        return com.google.crypto.tink.shaded.protobuf.Extension.MessageType.PROTO2;
    }
}
