package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class TimestampProto {
    private static com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor descriptor;
    static final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor internal_static_google_protobuf_Timestamp_descriptor;
    static final com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internal_static_google_protobuf_Timestamp_fieldAccessorTable;

    private TimestampProto() {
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
        java.lang.String[] descriptorData = {"\n\u001fgoogle/protobuf/timestamp.proto\u0012\u000fgoogle.protobuf\";\n\tTimestamp\u0012\u0018\n\u0007seconds\u0018\u0001 \u0001(\u0003R\u0007seconds\u0012\u0014\n\u0005nanos\u0018\u0002 \u0001(\u0005R\u0005nanosB\u0085\u0001\n\u0013com.google.protobufB\u000eTimestampProtoP\u0001Z2google.golang.org/protobuf/types/known/timestamppbø\u0001\u0001¢\u0002\u0003GPBª\u0002\u001eGoogle.Protobuf.WellKnownTypesb\u0006proto3"};
        descriptor = com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(descriptorData, new com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor[0]);
        com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor2 = getDescriptor().getMessageTypes().get(0);
        internal_static_google_protobuf_Timestamp_descriptor = descriptor2;
        internal_static_google_protobuf_Timestamp_fieldAccessorTable = new com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable(descriptor2, new java.lang.String[]{"Seconds", "Nanos"});
    }
}
