package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class AesSiv implements com.google.crypto.tink.DeterministicAead {
    private final byte[] aesCtrKey;
    private final com.google.crypto.tink.subtle.PrfAesCmac cmacForS2V;
    public static final com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility FIPS = com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;
    private static final java.util.Collection<java.lang.Integer> KEY_SIZES = java.util.Arrays.asList(64);
    private static final byte[] BLOCK_ZERO = new byte[16];
    private static final byte[] BLOCK_ONE = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1};

    public AesSiv(final byte[] key) throws java.security.GeneralSecurityException {
        if (!FIPS.isCompatible()) {
            throw new java.security.GeneralSecurityException("Can not use AES-SIV in FIPS-mode.");
        }
        if (!KEY_SIZES.contains(java.lang.Integer.valueOf(key.length))) {
            throw new java.security.InvalidKeyException("invalid key size: " + key.length + " bytes; key must have 64 bytes");
        }
        byte[] k1 = java.util.Arrays.copyOfRange(key, 0, key.length / 2);
        this.aesCtrKey = java.util.Arrays.copyOfRange(key, key.length / 2, key.length);
        this.cmacForS2V = new com.google.crypto.tink.subtle.PrfAesCmac(k1);
    }

    private byte[] s2v(final byte[]... s) throws java.security.GeneralSecurityException {
        byte[] result;
        byte[] currBlock;
        if (s.length == 0) {
            return this.cmacForS2V.compute(BLOCK_ONE, 16);
        }
        byte[] result2 = this.cmacForS2V.compute(BLOCK_ZERO, 16);
        for (int i = 0; i < s.length - 1; i++) {
            if (s[i] == null) {
                currBlock = new byte[0];
            } else {
                currBlock = s[i];
            }
            result2 = com.google.crypto.tink.subtle.Bytes.xor(com.google.crypto.tink.subtle.AesUtil.dbl(result2), this.cmacForS2V.compute(currBlock, 16));
        }
        int i2 = s.length;
        byte[] lastBlock = s[i2 - 1];
        if (lastBlock.length >= 16) {
            result = com.google.crypto.tink.subtle.Bytes.xorEnd(lastBlock, result2);
        } else {
            result = com.google.crypto.tink.subtle.Bytes.xor(com.google.crypto.tink.subtle.AesUtil.cmacPad(lastBlock), com.google.crypto.tink.subtle.AesUtil.dbl(result2));
        }
        return this.cmacForS2V.compute(result, 16);
    }

    @Override // com.google.crypto.tink.DeterministicAead
    public byte[] encryptDeterministically(final byte[] plaintext, final byte[] associatedData) throws java.security.GeneralSecurityException {
        if (plaintext.length > 2147483631) {
            throw new java.security.GeneralSecurityException("plaintext too long");
        }
        javax.crypto.Cipher aesCtr = com.google.crypto.tink.subtle.EngineFactory.CIPHER.getInstance("AES/CTR/NoPadding");
        byte[] computedIv = s2v(associatedData, plaintext);
        byte[] ivForJavaCrypto = (byte[]) computedIv.clone();
        ivForJavaCrypto[8] = (byte) (ivForJavaCrypto[8] & com.google.common.base.Ascii.DEL);
        ivForJavaCrypto[12] = (byte) (ivForJavaCrypto[12] & com.google.common.base.Ascii.DEL);
        aesCtr.init(1, new javax.crypto.spec.SecretKeySpec(this.aesCtrKey, "AES"), new javax.crypto.spec.IvParameterSpec(ivForJavaCrypto));
        byte[] ctrCiphertext = aesCtr.doFinal(plaintext);
        return com.google.crypto.tink.subtle.Bytes.concat(computedIv, ctrCiphertext);
    }

    @Override // com.google.crypto.tink.DeterministicAead
    public byte[] decryptDeterministically(final byte[] ciphertext, final byte[] associatedData) throws java.security.GeneralSecurityException {
        if (ciphertext.length < 16) {
            throw new java.security.GeneralSecurityException("Ciphertext too short.");
        }
        javax.crypto.Cipher aesCtr = com.google.crypto.tink.subtle.EngineFactory.CIPHER.getInstance("AES/CTR/NoPadding");
        byte[] expectedIv = java.util.Arrays.copyOfRange(ciphertext, 0, 16);
        byte[] ivForJavaCrypto = (byte[]) expectedIv.clone();
        ivForJavaCrypto[8] = (byte) (ivForJavaCrypto[8] & com.google.common.base.Ascii.DEL);
        ivForJavaCrypto[12] = (byte) (ivForJavaCrypto[12] & com.google.common.base.Ascii.DEL);
        aesCtr.init(2, new javax.crypto.spec.SecretKeySpec(this.aesCtrKey, "AES"), new javax.crypto.spec.IvParameterSpec(ivForJavaCrypto));
        byte[] ctrCiphertext = java.util.Arrays.copyOfRange(ciphertext, 16, ciphertext.length);
        byte[] decryptedPt = aesCtr.doFinal(ctrCiphertext);
        if (ctrCiphertext.length == 0 && decryptedPt == null && com.google.crypto.tink.subtle.SubtleUtil.isAndroid()) {
            decryptedPt = new byte[0];
        }
        byte[] computedIv = s2v(associatedData, decryptedPt);
        if (com.google.crypto.tink.subtle.Bytes.equal(expectedIv, computedIv)) {
            return decryptedPt;
        }
        throw new javax.crypto.AEADBadTagException("Integrity check failed.");
    }
}
