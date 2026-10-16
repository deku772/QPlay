package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
abstract class NonceBasedStreamingAead implements com.google.crypto.tink.StreamingAead {
    public abstract int getCiphertextOffset();

    public abstract int getCiphertextOverhead();

    public abstract int getCiphertextSegmentSize();

    public abstract int getHeaderLength();

    public abstract int getPlaintextSegmentSize();

    public abstract com.google.crypto.tink.subtle.StreamSegmentDecrypter newStreamSegmentDecrypter() throws java.security.GeneralSecurityException;

    public abstract com.google.crypto.tink.subtle.StreamSegmentEncrypter newStreamSegmentEncrypter(byte[] associatedData) throws java.security.GeneralSecurityException;

    NonceBasedStreamingAead() {
    }

    @Override // com.google.crypto.tink.StreamingAead
    public java.nio.channels.WritableByteChannel newEncryptingChannel(java.nio.channels.WritableByteChannel ciphertextChannel, byte[] associatedData) throws java.security.GeneralSecurityException, java.io.IOException {
        return new com.google.crypto.tink.subtle.StreamingAeadEncryptingChannel(this, ciphertextChannel, associatedData);
    }

    @Override // com.google.crypto.tink.StreamingAead
    public java.nio.channels.ReadableByteChannel newDecryptingChannel(java.nio.channels.ReadableByteChannel ciphertextChannel, byte[] associatedData) throws java.security.GeneralSecurityException, java.io.IOException {
        return new com.google.crypto.tink.subtle.StreamingAeadDecryptingChannel(this, ciphertextChannel, associatedData);
    }

    @Override // com.google.crypto.tink.StreamingAead
    public java.nio.channels.SeekableByteChannel newSeekableDecryptingChannel(java.nio.channels.SeekableByteChannel ciphertextSource, byte[] associatedData) throws java.security.GeneralSecurityException, java.io.IOException {
        return new com.google.crypto.tink.subtle.StreamingAeadSeekableDecryptingChannel(this, ciphertextSource, associatedData);
    }

    @Override // com.google.crypto.tink.StreamingAead
    public java.io.OutputStream newEncryptingStream(java.io.OutputStream ciphertext, byte[] associatedData) throws java.security.GeneralSecurityException, java.io.IOException {
        return new com.google.crypto.tink.subtle.StreamingAeadEncryptingStream(this, ciphertext, associatedData);
    }

    @Override // com.google.crypto.tink.StreamingAead
    public java.io.InputStream newDecryptingStream(java.io.InputStream ciphertextStream, byte[] associatedData) throws java.security.GeneralSecurityException, java.io.IOException {
        return new com.google.crypto.tink.subtle.StreamingAeadDecryptingStream(this, ciphertextStream, associatedData);
    }
}
