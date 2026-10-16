package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class AesGcmJce implements com.google.crypto.tink.Aead {
    private static final int IV_SIZE_IN_BYTES = 12;
    private static final int TAG_SIZE_IN_BYTES = 16;
    private final javax.crypto.SecretKey keySpec;
    public static final com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility FIPS = com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;
    private static final java.lang.ThreadLocal<javax.crypto.Cipher> localCipher = new java.lang.ThreadLocal<javax.crypto.Cipher>() { // from class: com.google.crypto.tink.subtle.AesGcmJce.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public javax.crypto.Cipher initialValue() {
            try {
                return com.google.crypto.tink.subtle.EngineFactory.CIPHER.getInstance("AES/GCM/NoPadding");
            } catch (java.security.GeneralSecurityException ex) {
                throw new java.lang.IllegalStateException(ex);
            }
        }
    };

    public AesGcmJce(final byte[] key) throws java.security.GeneralSecurityException {
        if (!FIPS.isCompatible()) {
            throw new java.security.GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        com.google.crypto.tink.subtle.Validators.validateAesKeySize(key.length);
        this.keySpec = new javax.crypto.spec.SecretKeySpec(key, "AES");
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] encrypt(final byte[] plaintext, final byte[] associatedData) throws java.security.GeneralSecurityException {
        if (plaintext.length > 2147483619) {
            throw new java.security.GeneralSecurityException("plaintext too long");
        }
        byte[] ciphertext = new byte[plaintext.length + 12 + 16];
        byte[] iv = com.google.crypto.tink.subtle.Random.randBytes(12);
        java.lang.System.arraycopy(iv, 0, ciphertext, 0, 12);
        java.security.spec.AlgorithmParameterSpec params = getParams(iv);
        java.lang.ThreadLocal<javax.crypto.Cipher> threadLocal = localCipher;
        threadLocal.get().init(1, this.keySpec, params);
        if (associatedData != null && associatedData.length != 0) {
            threadLocal.get().updateAAD(associatedData);
        }
        int written = threadLocal.get().doFinal(plaintext, 0, plaintext.length, ciphertext, 12);
        if (written != plaintext.length + 16) {
            int actualTagSize = written - plaintext.length;
            throw new java.security.GeneralSecurityException(java.lang.String.format("encryption failed; GCM tag must be %s bytes, but got only %s bytes", 16, java.lang.Integer.valueOf(actualTagSize)));
        }
        return ciphertext;
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] decrypt(final byte[] ciphertext, final byte[] associatedData) throws java.security.GeneralSecurityException {
        if (ciphertext.length < 28) {
            throw new java.security.GeneralSecurityException("ciphertext too short");
        }
        java.security.spec.AlgorithmParameterSpec params = getParams(ciphertext, 0, 12);
        java.lang.ThreadLocal<javax.crypto.Cipher> threadLocal = localCipher;
        threadLocal.get().init(2, this.keySpec, params);
        if (associatedData != null && associatedData.length != 0) {
            threadLocal.get().updateAAD(associatedData);
        }
        return threadLocal.get().doFinal(ciphertext, 12, ciphertext.length - 12);
    }

    private static java.security.spec.AlgorithmParameterSpec getParams(final byte[] iv) throws java.security.GeneralSecurityException {
        return getParams(iv, 0, iv.length);
    }

    private static java.security.spec.AlgorithmParameterSpec getParams(final byte[] buf, int offset, int len) throws java.security.GeneralSecurityException {
        if (com.google.crypto.tink.subtle.SubtleUtil.isAndroid() && com.google.crypto.tink.subtle.SubtleUtil.androidApiLevel() <= 19) {
            return new javax.crypto.spec.IvParameterSpec(buf, offset, len);
        }
        return new javax.crypto.spec.GCMParameterSpec(com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT, buf, offset, len);
    }
}
