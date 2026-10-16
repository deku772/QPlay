package com.google.crypto.tink.hybrid.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class RsaKemHybridDecrypt implements com.google.crypto.tink.HybridDecrypt {
    private final com.google.crypto.tink.aead.subtle.AeadFactory aeadFactory;
    private final java.lang.String hkdfHmacAlgo;
    private final byte[] hkdfSalt;
    private final java.security.interfaces.RSAPrivateKey recipientPrivateKey;

    public RsaKemHybridDecrypt(final java.security.interfaces.RSAPrivateKey recipientPrivateKey, java.lang.String hkdfHmacAlgo, final byte[] hkdfSalt, com.google.crypto.tink.aead.subtle.AeadFactory aeadFactory) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.hybrid.subtle.RsaKem.validateRsaModulus(recipientPrivateKey.getModulus());
        this.recipientPrivateKey = recipientPrivateKey;
        this.hkdfSalt = hkdfSalt;
        this.hkdfHmacAlgo = hkdfHmacAlgo;
        this.aeadFactory = aeadFactory;
    }

    @Override // com.google.crypto.tink.HybridDecrypt
    public byte[] decrypt(final byte[] ciphertext, final byte[] contextInfo) throws java.lang.IllegalStateException, java.security.GeneralSecurityException {
        int modSizeInBytes = com.google.crypto.tink.hybrid.subtle.RsaKem.bigIntSizeInBytes(this.recipientPrivateKey.getModulus());
        if (ciphertext.length < modSizeInBytes) {
            throw new java.security.GeneralSecurityException(java.lang.String.format("Ciphertext must be of at least size %d bytes, but got %d", java.lang.Integer.valueOf(modSizeInBytes), java.lang.Integer.valueOf(ciphertext.length)));
        }
        java.nio.ByteBuffer cipherBuffer = java.nio.ByteBuffer.wrap(ciphertext);
        byte[] token = new byte[modSizeInBytes];
        cipherBuffer.get(token);
        javax.crypto.Cipher rsaCipher = javax.crypto.Cipher.getInstance("RSA/ECB/NoPadding");
        rsaCipher.init(2, this.recipientPrivateKey);
        byte[] sharedSecret = rsaCipher.doFinal(token);
        byte[] demKey = com.google.crypto.tink.subtle.Hkdf.computeHkdf(this.hkdfHmacAlgo, sharedSecret, this.hkdfSalt, contextInfo, this.aeadFactory.getKeySizeInBytes());
        com.google.crypto.tink.Aead aead = this.aeadFactory.createAead(demKey);
        byte[] demPayload = new byte[cipherBuffer.remaining()];
        cipherBuffer.get(demPayload);
        return aead.decrypt(demPayload, com.google.crypto.tink.hybrid.subtle.RsaKem.EMPTY_AAD);
    }
}
