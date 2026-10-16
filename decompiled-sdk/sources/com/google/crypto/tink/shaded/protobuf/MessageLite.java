package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface MessageLite extends com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder {

    public interface Builder extends com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, java.lang.Cloneable {
        com.google.crypto.tink.shaded.protobuf.MessageLite build();

        com.google.crypto.tink.shaded.protobuf.MessageLite buildPartial();

        com.google.crypto.tink.shaded.protobuf.MessageLite.Builder clear();

        /* renamed from: clone */
        com.google.crypto.tink.shaded.protobuf.MessageLite.Builder m2clone();

        boolean mergeDelimitedFrom(java.io.InputStream input) throws java.io.IOException;

        boolean mergeDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException;

        com.google.crypto.tink.shaded.protobuf.MessageLite.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

        com.google.crypto.tink.shaded.protobuf.MessageLite.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

        com.google.crypto.tink.shaded.protobuf.MessageLite.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException;

        com.google.crypto.tink.shaded.protobuf.MessageLite.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException;

        com.google.crypto.tink.shaded.protobuf.MessageLite.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.MessageLite other);

        com.google.crypto.tink.shaded.protobuf.MessageLite.Builder mergeFrom(java.io.InputStream input) throws java.io.IOException;

        com.google.crypto.tink.shaded.protobuf.MessageLite.Builder mergeFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException;

        com.google.crypto.tink.shaded.protobuf.MessageLite.Builder mergeFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

        com.google.crypto.tink.shaded.protobuf.MessageLite.Builder mergeFrom(byte[] data, int off, int len) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

        com.google.crypto.tink.shaded.protobuf.MessageLite.Builder mergeFrom(byte[] data, int off, int len, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

        com.google.crypto.tink.shaded.protobuf.MessageLite.Builder mergeFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
    }

    com.google.crypto.tink.shaded.protobuf.Parser<? extends com.google.crypto.tink.shaded.protobuf.MessageLite> getParserForType();

    int getSerializedSize();

    com.google.crypto.tink.shaded.protobuf.MessageLite.Builder newBuilderForType();

    com.google.crypto.tink.shaded.protobuf.MessageLite.Builder toBuilder();

    byte[] toByteArray();

    com.google.crypto.tink.shaded.protobuf.ByteString toByteString();

    void writeDelimitedTo(java.io.OutputStream output) throws java.io.IOException;

    void writeTo(com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException;

    void writeTo(java.io.OutputStream output) throws java.io.IOException;
}
