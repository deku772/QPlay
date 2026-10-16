package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class AesCtrJceCipher implements com.google.crypto.tink.subtle.IndCpaCipher {
    private static final java.lang.String CIPHER_ALGORITHM = "AES/CTR/NoPadding";
    private static final java.lang.String KEY_ALGORITHM = "AES";
    private static final int MIN_IV_SIZE_IN_BYTES = 12;
    private final int blockSize;
    private final int ivSize;
    private final javax.crypto.spec.SecretKeySpec keySpec;
    public static final com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility FIPS = com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;
    private static final java.lang.ThreadLocal<javax.crypto.Cipher> localCipher = new java.lang.ThreadLocal<javax.crypto.Cipher>() { // from class: com.google.crypto.tink.subtle.AesCtrJceCipher.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public javax.crypto.Cipher initialValue() {
            try {
                return com.google.crypto.tink.subtle.EngineFactory.CIPHER.getInstance(com.google.crypto.tink.subtle.AesCtrJceCipher.CIPHER_ALGORITHM);
            } catch (java.security.GeneralSecurityException ex) {
                throw new java.lang.IllegalStateException(ex);
            }
        }
    };

    public AesCtrJceCipher(final byte[] key, int ivSize) throws java.security.GeneralSecurityException {
        if (!FIPS.isCompatible()) {
            throw new java.security.GeneralSecurityException("Can not use AES-CTR in FIPS-mode, as BoringCrypto module is not available.");
        }
        com.google.crypto.tink.subtle.Validators.validateAesKeySize(key.length);
        this.keySpec = new javax.crypto.spec.SecretKeySpec(key, KEY_ALGORITHM);
        int blockSize = localCipher.get().getBlockSize();
        this.blockSize = blockSize;
        if (ivSize < 12 || ivSize > blockSize) {
            throw new java.security.GeneralSecurityException("invalid IV size");
        }
        this.ivSize = ivSize;
    }

    @Override // com.google.crypto.tink.subtle.IndCpaCipher
    public byte[] encrypt(final byte[] plaintext) throws java.security.GeneralSecurityException {
        int length = plaintext.length;
        int i = this.ivSize;
        if (length > Integer.MAX_VALUE - i) {
            throw new java.security.GeneralSecurityException("plaintext length can not exceed " + (Integer.MAX_VALUE - this.ivSize));
        }
        byte[] ciphertext = new byte[plaintext.length + i];
        byte[] iv = com.google.crypto.tink.subtle.Random.randBytes(i);
        java.lang.System.arraycopy(iv, 0, ciphertext, 0, this.ivSize);
        doCtr(plaintext, 0, plaintext.length, ciphertext, this.ivSize, iv, true);
        return ciphertext;
    }

    @Override // com.google.crypto.tink.subtle.IndCpaCipher
    public byte[] decrypt(final byte[] ciphertext) throws java.security.GeneralSecurityException {
        int length = ciphertext.length;
        int i = this.ivSize;
        if (length < i) {
            throw new java.security.GeneralSecurityException("ciphertext too short");
        }
        byte[] iv = new byte[i];
        java.lang.System.arraycopy(ciphertext, 0, iv, 0, i);
        int length2 = ciphertext.length;
        int i2 = this.ivSize;
        byte[] plaintext = new byte[length2 - i2];
        doCtr(ciphertext, i2, ciphertext.length - i2, plaintext, 0, iv, false);
        return plaintext;
    }

    private void doCtr(final byte[] input, int inputOffset, int inputLen, byte[] output, int outputOffset, final byte[] iv, boolean encrypt) throws java.security.GeneralSecurityException {
        javax.crypto.Cipher cipher = localCipher.get();
        byte[] counter = new byte[this.blockSize];
        java.lang.System.arraycopy(iv, 0, counter, 0, this.ivSize);
        javax.crypto.spec.IvParameterSpec paramSpec = new javax.crypto.spec.IvParameterSpec(counter);
        if (encrypt) {
            cipher.init(1, this.keySpec, paramSpec);
        } else {
            cipher.init(2, this.keySpec, paramSpec);
        }
        int numBytes = cipher.doFinal(input, inputOffset, inputLen, output, outputOffset);
        if (numBytes != inputLen) {
            throw new java.security.GeneralSecurityException("stored output's length does not match input's length");
        }
    }
}
