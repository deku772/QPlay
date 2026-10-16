package com.google.crypto.tink.subtle;

@com.google.errorprone.annotations.Immutable
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class PrfHmacJce implements com.google.crypto.tink.prf.Prf {
    public static final com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility FIPS = com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;
    static final int MIN_KEY_SIZE_IN_BYTES = 16;
    private final java.lang.String algorithm;
    private final java.security.Key key;
    private final java.lang.ThreadLocal<javax.crypto.Mac> localMac;
    private final int maxOutputLength;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public PrfHmacJce(java.lang.String algorithm, java.security.Key key) throws java.security.GeneralSecurityException {
        java.lang.ThreadLocal<javax.crypto.Mac> threadLocal = new java.lang.ThreadLocal<javax.crypto.Mac>() { // from class: com.google.crypto.tink.subtle.PrfHmacJce.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // java.lang.ThreadLocal
            public javax.crypto.Mac initialValue() throws java.security.InvalidKeyException {
                try {
                    javax.crypto.Mac mac = com.google.crypto.tink.subtle.EngineFactory.MAC.getInstance(com.google.crypto.tink.subtle.PrfHmacJce.this.algorithm);
                    mac.init(com.google.crypto.tink.subtle.PrfHmacJce.this.key);
                    return mac;
                } catch (java.security.GeneralSecurityException ex) {
                    throw new java.lang.IllegalStateException(ex);
                }
            }
        };
        this.localMac = threadLocal;
        if (!FIPS.isCompatible()) {
            throw new java.security.GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.algorithm = algorithm;
        this.key = key;
        if (key.getEncoded().length < 16) {
            throw new java.security.InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        char c = 65535;
        switch (algorithm.hashCode()) {
            case -1823053428:
                if (algorithm.equals("HMACSHA1")) {
                    c = 0;
                    break;
                }
                break;
            case 392315023:
                if (algorithm.equals("HMACSHA224")) {
                    c = 1;
                    break;
                }
                break;
            case 392315118:
                if (algorithm.equals("HMACSHA256")) {
                    c = 2;
                    break;
                }
                break;
            case 392316170:
                if (algorithm.equals("HMACSHA384")) {
                    c = 3;
                    break;
                }
                break;
            case 392317873:
                if (algorithm.equals("HMACSHA512")) {
                    c = 4;
                    break;
                }
                break;
        }
        if (c == 0) {
            this.maxOutputLength = 20;
        } else if (c == 1) {
            this.maxOutputLength = 28;
        } else if (c == 2) {
            this.maxOutputLength = 32;
        } else if (c == 3) {
            this.maxOutputLength = 48;
        } else if (c == 4) {
            this.maxOutputLength = 64;
        } else {
            throw new java.security.NoSuchAlgorithmException("unknown Hmac algorithm: " + algorithm);
        }
        threadLocal.get();
    }

    @Override // com.google.crypto.tink.prf.Prf
    public byte[] compute(byte[] data, int outputLength) throws java.lang.IllegalStateException, java.security.GeneralSecurityException {
        if (outputLength > this.maxOutputLength) {
            throw new java.security.InvalidAlgorithmParameterException("tag size too big");
        }
        this.localMac.get().update(data);
        return java.util.Arrays.copyOf(this.localMac.get().doFinal(), outputLength);
    }

    public int getMaxOutputLength() {
        return this.maxOutputLength;
    }
}
