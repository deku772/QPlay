package com.google.crypto.tink;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class BinaryKeysetReader implements com.google.crypto.tink.KeysetReader {
    private final java.io.InputStream inputStream;

    public static com.google.crypto.tink.KeysetReader withInputStream(java.io.InputStream stream) {
        return new com.google.crypto.tink.BinaryKeysetReader(stream);
    }

    public static com.google.crypto.tink.KeysetReader withBytes(final byte[] bytes) {
        return new com.google.crypto.tink.BinaryKeysetReader(new java.io.ByteArrayInputStream(bytes));
    }

    public static com.google.crypto.tink.KeysetReader withFile(java.io.File file) throws java.io.IOException {
        return new com.google.crypto.tink.BinaryKeysetReader(new java.io.FileInputStream(file));
    }

    private BinaryKeysetReader(java.io.InputStream stream) {
        this.inputStream = stream;
    }

    @Override // com.google.crypto.tink.KeysetReader
    public com.google.crypto.tink.proto.Keyset read() throws java.io.IOException {
        try {
            return com.google.crypto.tink.proto.Keyset.parseFrom(this.inputStream, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
        } finally {
            this.inputStream.close();
        }
    }

    @Override // com.google.crypto.tink.KeysetReader
    public com.google.crypto.tink.proto.EncryptedKeyset readEncrypted() throws java.io.IOException {
        try {
            return com.google.crypto.tink.proto.EncryptedKeyset.parseFrom(this.inputStream, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
        } finally {
            this.inputStream.close();
        }
    }
}
