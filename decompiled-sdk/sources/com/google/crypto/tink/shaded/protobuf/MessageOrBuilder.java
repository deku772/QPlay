package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface MessageOrBuilder extends com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder {
    java.util.List<java.lang.String> findInitializationErrors();

    java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> getAllFields();

    com.google.crypto.tink.shaded.protobuf.Message getDefaultInstanceForType();

    com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptorForType();

    java.lang.Object getField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field);

    java.lang.String getInitializationErrorString();

    com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor getOneofFieldDescriptor(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof);

    java.lang.Object getRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, int index);

    int getRepeatedFieldCount(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field);

    com.google.crypto.tink.shaded.protobuf.UnknownFieldSet getUnknownFields();

    boolean hasField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field);

    boolean hasOneof(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof);
}
