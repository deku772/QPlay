package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class AnyProto {
    private static com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor descriptor;
    static final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor internal_static_google_protobuf_Any_descriptor;
    static final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internal_static_google_protobuf_Any_fieldAccessorTable;

    private AnyProto() {
    }

    public static void registerAllExtensions(com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite registry) {
    }

    public static void registerAllExtensions(com.google.crypto.tink.shaded.protobuf.ExtensionRegistry registry) {
        registerAllExtensions((com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite) registry);
    }

    public static com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        java.lang.String[] descriptorData = {"\n\u0019google/protobuf/any.proto\u0012\u000fgoogle.protobuf\"6\n\u0003Any\u0012\u0019\n\btype_url\u0018\u0001 \u0001(\tR\u0007typeUrl\u0012\u0014\n\u0005value\u0018\u0002 \u0001(\fR\u0005valueBv\n\u0013com.google.protobufB\bAnyProtoP\u0001Z,google.golang.org/protobuf/types/known/anypb¢\u0002\u0003GPBª\u0002\u001eGoogle.Protobuf.WellKnownTypesb\u0006proto3"};
        descriptor = com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(descriptorData, new com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor[0]);
        com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor2 = getDescriptor().getMessageTypes().get(0);
        internal_static_google_protobuf_Any_descriptor = descriptor2;
        internal_static_google_protobuf_Any_fieldAccessorTable = new com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable(descriptor2, new java.lang.String[]{"TypeUrl", "Value"});
    }
}
