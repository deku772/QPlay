package com.google.crypto.tink.hybrid.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class RsaKemHybridEncrypt implements com.google.crypto.tink.HybridEncrypt {
    private final com.google.crypto.tink.aead.subtle.AeadFactory aeadFactory;
    private final java.lang.String hkdfHmacAlgo;
    private final byte[] hkdfSalt;
    private final java.security.interfaces.RSAPublicKey recipientPublicKey;

    public RsaKemHybridEncrypt(final java.security.interfaces.RSAPublicKey recipientPublicKey, java.lang.String hkdfHmacAlgo, final byte[] hkdfSalt, com.google.crypto.tink.aead.subtle.AeadFactory aeadFactory) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.hybrid.subtle.RsaKem.validateRsaModulus(recipientPublicKey.getModulus());
        this.recipientPublicKey = recipientPublicKey;
        this.hkdfHmacAlgo = hkdfHmacAlgo;
        this.hkdfSalt = hkdfSalt;
        this.aeadFactory = aeadFactory;
    }

    @Override // com.google.crypto.tink.HybridEncrypt
    public byte[] encrypt(final byte[] plaintext, final byte[] contextInfo) throws java.lang.IllegalStateException, java.security.GeneralSecurityException {
        java.math.BigInteger mod = this.recipientPublicKey.getModulus();
        byte[] sharedSecret = com.google.crypto.tink.hybrid.subtle.RsaKem.generateSecret(mod);
        javax.crypto.Cipher rsaCipher = javax.crypto.Cipher.getInstance("RSA/ECB/NoPadding");
        rsaCipher.init(1, this.recipientPublicKey);
        byte[] token = rsaCipher.doFinal(sharedSecret);
        byte[] demKey = com.google.crypto.tink.subtle.Hkdf.computeHkdf(this.hkdfHmacAlgo, sharedSecret, this.hkdfSalt, contextInfo, this.aeadFactory.getKeySizeInBytes());
        com.google.crypto.tink.Aead aead = this.aeadFactory.createAead(demKey);
        byte[] ciphertext = aead.encrypt(plaintext, com.google.crypto.tink.hybrid.subtle.RsaKem.EMPTY_AAD);
        return java.nio.ByteBuffer.allocate(token.length + ciphertext.length).put(token).put(ciphertext).array();
    }
}
