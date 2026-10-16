package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
abstract class ExtensionSchema<T extends com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite<T>> {
    abstract int extensionNumber(java.util.Map.Entry<?, ?> extension);

    abstract java.lang.Object findExtensionByNumber(com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry, com.google.crypto.tink.shaded.protobuf.MessageLite defaultInstance, int number);

    abstract com.google.crypto.tink.shaded.protobuf.FieldSet<T> getExtensions(java.lang.Object message);

    abstract com.google.crypto.tink.shaded.protobuf.FieldSet<T> getMutableExtensions(java.lang.Object message);

    abstract boolean hasExtensions(com.google.crypto.tink.shaded.protobuf.MessageLite prototype);

    abstract void makeImmutable(java.lang.Object message);

    abstract <UT, UB> UB parseExtension(com.google.crypto.tink.shaded.protobuf.Reader reader, java.lang.Object extension, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry, com.google.crypto.tink.shaded.protobuf.FieldSet<T> extensions, UB unknownFields, com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema<UT, UB> unknownFieldSchema) throws java.io.IOException;

    abstract void parseLengthPrefixedMessageSetItem(com.google.crypto.tink.shaded.protobuf.Reader reader, java.lang.Object extension, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry, com.google.crypto.tink.shaded.protobuf.FieldSet<T> extensions) throws java.io.IOException;

    abstract void parseMessageSetItem(com.google.crypto.tink.shaded.protobuf.ByteString data, java.lang.Object extension, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry, com.google.crypto.tink.shaded.protobuf.FieldSet<T> extensions) throws java.io.IOException;

    abstract void serializeExtension(com.google.crypto.tink.shaded.protobuf.Writer writer, java.util.Map.Entry<?, ?> extension) throws java.io.IOException;

    abstract void setExtensions(java.lang.Object message, com.google.crypto.tink.shaded.protobuf.FieldSet<T> extensions);

    ExtensionSchema() {
    }
}
