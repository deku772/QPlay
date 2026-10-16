package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
abstract class ChaCha20Poly1305Base implements com.google.crypto.tink.Aead {
    public static final com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility FIPS = com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;
    private final com.google.crypto.tink.subtle.ChaCha20Base chacha20;
    private final com.google.crypto.tink.subtle.ChaCha20Base macKeyChaCha20;

    abstract com.google.crypto.tink.subtle.ChaCha20Base newChaCha20Instance(final byte[] key, int initialCounter) throws java.security.InvalidKeyException;

    public ChaCha20Poly1305Base(final byte[] key) throws java.security.GeneralSecurityException {
        if (!FIPS.isCompatible()) {
            throw new java.security.GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
        }
        this.chacha20 = newChaCha20Instance(key, 1);
        this.macKeyChaCha20 = newChaCha20Instance(key, 0);
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] encrypt(final byte[] plaintext, final byte[] associatedData) throws java.security.GeneralSecurityException {
        if (plaintext.length > (Integer.MAX_VALUE - this.chacha20.nonceSizeInBytes()) - 16) {
            throw new java.security.GeneralSecurityException("plaintext too long");
        }
        java.nio.ByteBuffer ciphertext = java.nio.ByteBuffer.allocate(plaintext.length + this.chacha20.nonceSizeInBytes() + 16);
        encrypt(ciphertext, plaintext, associatedData);
        return ciphertext.array();
    }

    private void encrypt(java.nio.ByteBuffer output, final byte[] plaintext, final byte[] associatedData) throws java.security.GeneralSecurityException {
        if (output.remaining() < plaintext.length + this.chacha20.nonceSizeInBytes() + 16) {
            throw new java.lang.IllegalArgumentException("Given ByteBuffer output is too small");
        }
        int firstPosition = output.position();
        this.chacha20.encrypt(output, plaintext);
        output.position(firstPosition);
        byte[] nonce = new byte[this.chacha20.nonceSizeInBytes()];
        output.get(nonce);
        output.limit(output.limit() - 16);
        byte[] aad = associatedData;
        if (aad == null) {
            aad = new byte[0];
        }
        byte[] tag = com.google.crypto.tink.subtle.Poly1305.computeMac(getMacKey(nonce), macDataRfc8439(aad, output));
        output.limit(output.limit() + 16);
        output.put(tag);
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] decrypt(final byte[] ciphertext, final byte[] associatedData) throws java.security.GeneralSecurityException {
        return decrypt(java.nio.ByteBuffer.wrap(ciphertext), associatedData);
    }

    private byte[] decrypt(java.nio.ByteBuffer ciphertext, final byte[] associatedData) throws java.security.GeneralSecurityException {
        if (ciphertext.remaining() < this.chacha20.nonceSizeInBytes() + 16) {
            throw new java.security.GeneralSecurityException("ciphertext too short");
        }
        int firstPosition = ciphertext.position();
        byte[] tag = new byte[16];
        ciphertext.position(ciphertext.limit() - 16);
        ciphertext.get(tag);
        ciphertext.position(firstPosition);
        ciphertext.limit(ciphertext.limit() - 16);
        byte[] nonce = new byte[this.chacha20.nonceSizeInBytes()];
        ciphertext.get(nonce);
        byte[] aad = associatedData;
        if (aad == null) {
            aad = new byte[0];
        }
        try {
            com.google.crypto.tink.subtle.Poly1305.verifyMac(getMacKey(nonce), macDataRfc8439(aad, ciphertext), tag);
            ciphertext.position(firstPosition);
            return this.chacha20.decrypt(ciphertext);
        } catch (java.security.GeneralSecurityException ex) {
            throw new javax.crypto.AEADBadTagException(ex.toString());
        }
    }

    private byte[] getMacKey(final byte[] nonce) throws java.security.GeneralSecurityException {
        java.nio.ByteBuffer firstBlock = this.macKeyChaCha20.chacha20Block(nonce, 0);
        byte[] result = new byte[32];
        firstBlock.get(result);
        return result;
    }

    private static byte[] macDataRfc8439(final byte[] aad, java.nio.ByteBuffer ciphertext) {
        int aadPaddedLen = aad.length % 16 == 0 ? aad.length : (aad.length + 16) - (aad.length % 16);
        int ciphertextLen = ciphertext.remaining();
        int ciphertextPaddedLen = ciphertextLen % 16 == 0 ? ciphertextLen : (ciphertextLen + 16) - (ciphertextLen % 16);
        java.nio.ByteBuffer macData = java.nio.ByteBuffer.allocate(aadPaddedLen + ciphertextPaddedLen + 16).order(java.nio.ByteOrder.LITTLE_ENDIAN);
        macData.put(aad);
        macData.position(aadPaddedLen);
        macData.put(ciphertext);
        macData.position(aadPaddedLen + ciphertextPaddedLen);
        macData.putLong(aad.length);
        macData.putLong(ciphertextLen);
        return macData.array();
    }
}
