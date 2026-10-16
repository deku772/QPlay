package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface Parser<MessageType> {
    MessageType parseDelimitedFrom(java.io.InputStream input) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

    MessageType parseDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

    MessageType parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

    MessageType parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

    MessageType parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

    MessageType parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

    MessageType parseFrom(java.io.InputStream input) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

    MessageType parseFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

    MessageType parseFrom(java.nio.ByteBuffer data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

    MessageType parseFrom(java.nio.ByteBuffer data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

    MessageType parseFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

    MessageType parseFrom(byte[] data, int off, int len) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

    MessageType parseFrom(byte[] data, int off, int len, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

    MessageType parseFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

    MessageType parsePartialDelimitedFrom(java.io.InputStream input) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

    MessageType parsePartialDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

    MessageType parsePartialFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

    MessageType parsePartialFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

    MessageType parsePartialFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

    MessageType parsePartialFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

    MessageType parsePartialFrom(java.io.InputStream input) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

    MessageType parsePartialFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

    MessageType parsePartialFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

    MessageType parsePartialFrom(byte[] data, int off, int len) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

    MessageType parsePartialFrom(byte[] data, int off, int len, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

    MessageType parsePartialFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
}
