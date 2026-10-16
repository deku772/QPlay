package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class SourceContextProto {
    private static com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor descriptor;
    static final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor internal_static_google_protobuf_SourceContext_descriptor;
    static final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internal_static_google_protobuf_SourceContext_fieldAccessorTable;

    private SourceContextProto() {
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
        java.lang.String[] descriptorData = {"\n$google/protobuf/source_context.proto\u0012\u000fgoogle.protobuf\",\n\rSourceContext\u0012\u001b\n\tfile_name\u0018\u0001 \u0001(\tR\bfileNameB\u008a\u0001\n\u0013com.google.protobufB\u0012SourceContextProtoP\u0001Z6google.golang.org/protobuf/types/known/sourcecontextpb¢\u0002\u0003GPBª\u0002\u001eGoogle.Protobuf.WellKnownTypesb\u0006proto3"};
        descriptor = com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(descriptorData, new com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor[0]);
        com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor2 = getDescriptor().getMessageTypes().get(0);
        internal_static_google_protobuf_SourceContext_descriptor = descriptor2;
        internal_static_google_protobuf_SourceContext_fieldAccessorTable = new com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable(descriptor2, new java.lang.String[]{"FileName"});
    }
}
