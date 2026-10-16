package com.google.crypto.tink.streamingaead;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class StreamingAeadHelper implements com.google.crypto.tink.StreamingAead {
    com.google.crypto.tink.PrimitiveSet<com.google.crypto.tink.StreamingAead> primitives;

    public StreamingAeadHelper(com.google.crypto.tink.PrimitiveSet<com.google.crypto.tink.StreamingAead> primitives) throws java.security.GeneralSecurityException {
        if (primitives.getPrimary() == null) {
            throw new java.security.GeneralSecurityException("Missing primary primitive.");
        }
        this.primitives = primitives;
    }

    @Override // com.google.crypto.tink.StreamingAead
    public java.nio.channels.WritableByteChannel newEncryptingChannel(java.nio.channels.WritableByteChannel ciphertextDestination, byte[] associatedData) throws java.security.GeneralSecurityException, java.io.IOException {
        return this.primitives.getPrimary().getPrimitive().newEncryptingChannel(ciphertextDestination, associatedData);
    }

    @Override // com.google.crypto.tink.StreamingAead
    public java.nio.channels.ReadableByteChannel newDecryptingChannel(java.nio.channels.ReadableByteChannel ciphertextChannel, byte[] associatedData) throws java.security.GeneralSecurityException, java.io.IOException {
        return new com.google.crypto.tink.streamingaead.ReadableByteChannelDecrypter(this.primitives, ciphertextChannel, associatedData);
    }

    @Override // com.google.crypto.tink.StreamingAead
    public java.nio.channels.SeekableByteChannel newSeekableDecryptingChannel(java.nio.channels.SeekableByteChannel ciphertextChannel, byte[] associatedData) throws java.security.GeneralSecurityException, java.io.IOException {
        return new com.google.crypto.tink.streamingaead.SeekableByteChannelDecrypter(this.primitives, ciphertextChannel, associatedData);
    }

    @Override // com.google.crypto.tink.StreamingAead
    public java.io.InputStream newDecryptingStream(java.io.InputStream ciphertextStream, byte[] associatedData) throws java.security.GeneralSecurityException, java.io.IOException {
        return new com.google.crypto.tink.streamingaead.InputStreamDecrypter(this.primitives, ciphertextStream, associatedData);
    }

    @Override // com.google.crypto.tink.StreamingAead
    public java.io.OutputStream newEncryptingStream(java.io.OutputStream ciphertext, byte[] associatedData) throws java.security.GeneralSecurityException, java.io.IOException {
        return this.primitives.getPrimary().getPrimitive().newEncryptingStream(ciphertext, associatedData);
    }
}
