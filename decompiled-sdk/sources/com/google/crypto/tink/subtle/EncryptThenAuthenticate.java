package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class EncryptThenAuthenticate implements com.google.crypto.tink.Aead {
    private final com.google.crypto.tink.subtle.IndCpaCipher cipher;
    private final com.google.crypto.tink.Mac mac;
    private final int macLength;

    public EncryptThenAuthenticate(final com.google.crypto.tink.subtle.IndCpaCipher cipher, final com.google.crypto.tink.Mac mac, int macLength) {
        this.cipher = cipher;
        this.mac = mac;
        this.macLength = macLength;
    }

    public static com.google.crypto.tink.Aead newAesCtrHmac(final byte[] aesCtrKey, int ivSize, java.lang.String hmacAlgorithm, final byte[] hmacKey, int tagSize) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.IndCpaCipher cipher = new com.google.crypto.tink.subtle.AesCtrJceCipher(aesCtrKey, ivSize);
        javax.crypto.spec.SecretKeySpec hmacKeySpec = new javax.crypto.spec.SecretKeySpec(hmacKey, "HMAC");
        com.google.crypto.tink.Mac hmac = new com.google.crypto.tink.subtle.PrfMac(new com.google.crypto.tink.subtle.PrfHmacJce(hmacAlgorithm, hmacKeySpec), tagSize);
        return new com.google.crypto.tink.subtle.EncryptThenAuthenticate(cipher, hmac, tagSize);
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] encrypt(final byte[] plaintext, final byte[] associatedData) throws java.security.GeneralSecurityException {
        byte[] ciphertext = this.cipher.encrypt(plaintext);
        byte[] aad = associatedData;
        if (aad == null) {
            aad = new byte[0];
        }
        byte[] aadLengthInBits = java.util.Arrays.copyOf(java.nio.ByteBuffer.allocate(8).putLong(aad.length * 8).array(), 8);
        byte[] macValue = this.mac.computeMac(com.google.crypto.tink.subtle.Bytes.concat(aad, ciphertext, aadLengthInBits));
        return com.google.crypto.tink.subtle.Bytes.concat(ciphertext, macValue);
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] decrypt(final byte[] ciphertext, final byte[] associatedData) throws java.security.GeneralSecurityException {
        int length = ciphertext.length;
        int i = this.macLength;
        if (length < i) {
            throw new java.security.GeneralSecurityException("ciphertext too short");
        }
        byte[] rawCiphertext = java.util.Arrays.copyOfRange(ciphertext, 0, ciphertext.length - i);
        byte[] macValue = java.util.Arrays.copyOfRange(ciphertext, ciphertext.length - this.macLength, ciphertext.length);
        byte[] aad = associatedData;
        if (aad == null) {
            aad = new byte[0];
        }
        byte[] aadLengthInBits = java.util.Arrays.copyOf(java.nio.ByteBuffer.allocate(8).putLong(aad.length * 8).array(), 8);
        this.mac.verifyMac(macValue, com.google.crypto.tink.subtle.Bytes.concat(aad, rawCiphertext, aadLengthInBits));
        return this.cipher.decrypt(rawCiphertext);
    }
}
