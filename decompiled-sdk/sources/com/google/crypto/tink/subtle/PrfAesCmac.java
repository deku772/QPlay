package com.google.crypto.tink.subtle;

@com.google.errorprone.annotations.Immutable
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class PrfAesCmac implements com.google.crypto.tink.prf.Prf {
    public static final com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility FIPS = com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;
    private final javax.crypto.SecretKey keySpec;
    private byte[] subKey1;
    private byte[] subKey2;

    private static javax.crypto.Cipher instance() throws java.security.GeneralSecurityException {
        if (!FIPS.isCompatible()) {
            throw new java.security.GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
        }
        return com.google.crypto.tink.subtle.EngineFactory.CIPHER.getInstance("AES/ECB/NoPadding");
    }

    public PrfAesCmac(final byte[] key) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.Validators.validateAesKeySize(key.length);
        this.keySpec = new javax.crypto.spec.SecretKeySpec(key, "AES");
        generateSubKeys();
    }

    @Override // com.google.crypto.tink.prf.Prf
    public byte[] compute(final byte[] data, int outputLength) throws java.security.GeneralSecurityException {
        byte[] mLast;
        if (outputLength > 16) {
            throw new java.security.InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        javax.crypto.Cipher aes = instance();
        aes.init(1, this.keySpec);
        int n = java.lang.Math.max(1, (int) java.lang.Math.ceil(data.length / 16.0d));
        boolean flag = n * 16 == data.length;
        if (flag) {
            mLast = com.google.crypto.tink.subtle.Bytes.xor(data, (n - 1) * 16, this.subKey1, 0, 16);
        } else {
            mLast = com.google.crypto.tink.subtle.Bytes.xor(com.google.crypto.tink.subtle.AesUtil.cmacPad(java.util.Arrays.copyOfRange(data, (n - 1) * 16, data.length)), this.subKey2);
        }
        byte[] x = new byte[16];
        for (int i = 0; i < n - 1; i++) {
            byte[] y = com.google.crypto.tink.subtle.Bytes.xor(x, 0, data, i * 16, 16);
            x = aes.doFinal(y);
        }
        byte[] y2 = com.google.crypto.tink.subtle.Bytes.xor(mLast, x);
        byte[] output = java.util.Arrays.copyOf(aes.doFinal(y2), outputLength);
        return output;
    }

    private void generateSubKeys() throws java.security.GeneralSecurityException {
        javax.crypto.Cipher aes = instance();
        aes.init(1, this.keySpec);
        byte[] zeroes = new byte[16];
        byte[] l = aes.doFinal(zeroes);
        byte[] bArrDbl = com.google.crypto.tink.subtle.AesUtil.dbl(l);
        this.subKey1 = bArrDbl;
        this.subKey2 = com.google.crypto.tink.subtle.AesUtil.dbl(bArrDbl);
    }
}
