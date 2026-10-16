package com.google.crypto.tink;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class BinaryKeysetWriter implements com.google.crypto.tink.KeysetWriter {
    private final java.io.OutputStream outputStream;

    private BinaryKeysetWriter(java.io.OutputStream stream) {
        this.outputStream = stream;
    }

    public static com.google.crypto.tink.KeysetWriter withOutputStream(java.io.OutputStream stream) {
        return new com.google.crypto.tink.BinaryKeysetWriter(stream);
    }

    public static com.google.crypto.tink.KeysetWriter withFile(java.io.File file) throws java.io.IOException {
        return new com.google.crypto.tink.BinaryKeysetWriter(new java.io.FileOutputStream(file));
    }

    @Override // com.google.crypto.tink.KeysetWriter
    public void write(com.google.crypto.tink.proto.Keyset keyset) throws java.io.IOException {
        try {
            keyset.writeTo(this.outputStream);
        } finally {
            this.outputStream.close();
        }
    }

    @Override // com.google.crypto.tink.KeysetWriter
    public void write(com.google.crypto.tink.proto.EncryptedKeyset keyset) throws java.io.IOException {
        try {
            keyset.writeTo(this.outputStream);
        } finally {
            this.outputStream.close();
        }
    }
}
