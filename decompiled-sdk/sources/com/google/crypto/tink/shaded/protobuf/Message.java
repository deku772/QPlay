package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface Message extends com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder {

    public interface Builder extends com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder {
        com.google.crypto.tink.shaded.protobuf.Message.Builder addRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value);

        com.google.crypto.tink.shaded.protobuf.Message build();

        com.google.crypto.tink.shaded.protobuf.Message buildPartial();

        com.google.crypto.tink.shaded.protobuf.Message.Builder clear();

        com.google.crypto.tink.shaded.protobuf.Message.Builder clearField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field);

        com.google.crypto.tink.shaded.protobuf.Message.Builder clearOneof(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof);

        /* renamed from: clone */
        com.google.crypto.tink.shaded.protobuf.Message.Builder m2clone();

        @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptorForType();

        com.google.crypto.tink.shaded.protobuf.Message.Builder getFieldBuilder(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field);

        com.google.crypto.tink.shaded.protobuf.Message.Builder getRepeatedFieldBuilder(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, int index);

        boolean mergeDelimitedFrom(java.io.InputStream input) throws java.io.IOException;

        boolean mergeDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException;

        com.google.crypto.tink.shaded.protobuf.Message.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

        com.google.crypto.tink.shaded.protobuf.Message.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

        com.google.crypto.tink.shaded.protobuf.Message.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException;

        com.google.crypto.tink.shaded.protobuf.Message.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException;

        com.google.crypto.tink.shaded.protobuf.Message.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.Message other);

        com.google.crypto.tink.shaded.protobuf.Message.Builder mergeFrom(java.io.InputStream input) throws java.io.IOException;

        com.google.crypto.tink.shaded.protobuf.Message.Builder mergeFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException;

        com.google.crypto.tink.shaded.protobuf.Message.Builder mergeFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

        com.google.crypto.tink.shaded.protobuf.Message.Builder mergeFrom(byte[] data, int off, int len) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

        com.google.crypto.tink.shaded.protobuf.Message.Builder mergeFrom(byte[] data, int off, int len, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

        com.google.crypto.tink.shaded.protobuf.Message.Builder mergeFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

        com.google.crypto.tink.shaded.protobuf.Message.Builder mergeUnknownFields(com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields);

        com.google.crypto.tink.shaded.protobuf.Message.Builder newBuilderForField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field);

        com.google.crypto.tink.shaded.protobuf.Message.Builder setField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value);

        com.google.crypto.tink.shaded.protobuf.Message.Builder setRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, int index, java.lang.Object value);

        com.google.crypto.tink.shaded.protobuf.Message.Builder setUnknownFields(com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields);
    }

    boolean equals(java.lang.Object other);

    com.google.crypto.tink.shaded.protobuf.Parser<? extends com.google.crypto.tink.shaded.protobuf.Message> getParserForType();

    int hashCode();

    com.google.crypto.tink.shaded.protobuf.Message.Builder newBuilderForType();

    com.google.crypto.tink.shaded.protobuf.Message.Builder toBuilder();

    java.lang.String toString();
}
