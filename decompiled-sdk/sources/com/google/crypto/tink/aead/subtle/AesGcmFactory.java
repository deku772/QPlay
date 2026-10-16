package com.google.crypto.tink.aead.subtle;

@com.google.errorprone.annotations.Immutable
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class AesGcmFactory implements com.google.crypto.tink.aead.subtle.AeadFactory {
    private final int keySizeInBytes;

    public AesGcmFactory(int keySizeInBytes) throws java.security.GeneralSecurityException {
        this.keySizeInBytes = validateAesKeySize(keySizeInBytes);
    }

    @Override // com.google.crypto.tink.aead.subtle.AeadFactory
    public int getKeySizeInBytes() {
        return this.keySizeInBytes;
    }

    @Override // com.google.crypto.tink.aead.subtle.AeadFactory
    public com.google.crypto.tink.Aead createAead(final byte[] symmetricKey) throws java.security.GeneralSecurityException {
        if (symmetricKey.length != getKeySizeInBytes()) {
            throw new java.security.GeneralSecurityException(java.lang.String.format("Symmetric key has incorrect length; expected %s, but got %s", java.lang.Integer.valueOf(getKeySizeInBytes()), java.lang.Integer.valueOf(symmetricKey.length)));
        }
        return new com.google.crypto.tink.subtle.AesGcmJce(symmetricKey);
    }

    private static int validateAesKeySize(int sizeInBytes) throws java.security.InvalidAlgorithmParameterException {
        if (sizeInBytes != 16 && sizeInBytes != 32) {
            throw new java.security.InvalidAlgorithmParameterException(java.lang.String.format("Invalid AES key size, expected 16 or 32, but got %d", java.lang.Integer.valueOf(sizeInBytes)));
        }
        return sizeInBytes;
    }
}
