package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class XChaCha20Poly1305 extends com.google.crypto.tink.subtle.ChaCha20Poly1305Base {
    @Override // com.google.crypto.tink.subtle.ChaCha20Poly1305Base, com.google.crypto.tink.Aead
    public /* bridge */ /* synthetic */ byte[] decrypt(byte[] ciphertext, byte[] associatedData) throws java.security.GeneralSecurityException {
        return super.decrypt(ciphertext, associatedData);
    }

    @Override // com.google.crypto.tink.subtle.ChaCha20Poly1305Base, com.google.crypto.tink.Aead
    public /* bridge */ /* synthetic */ byte[] encrypt(byte[] plaintext, byte[] associatedData) throws java.security.GeneralSecurityException {
        return super.encrypt(plaintext, associatedData);
    }

    public XChaCha20Poly1305(final byte[] key) throws java.security.GeneralSecurityException {
        super(key);
    }

    @Override // com.google.crypto.tink.subtle.ChaCha20Poly1305Base
    com.google.crypto.tink.subtle.ChaCha20Base newChaCha20Instance(final byte[] key, int initialCounter) throws java.security.InvalidKeyException {
        return new com.google.crypto.tink.subtle.XChaCha20(key, initialCounter);
    }
}
