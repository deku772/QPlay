package com.google.crypto.tink.hybrid.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class RsaKem {
    static final byte[] EMPTY_AAD = new byte[0];
    static final int MIN_RSA_KEY_LENGTH_BITS = 2048;

    private RsaKem() {
    }

    static void validateRsaModulus(java.math.BigInteger mod) throws java.security.GeneralSecurityException {
        if (mod.bitLength() < MIN_RSA_KEY_LENGTH_BITS) {
            throw new java.security.GeneralSecurityException(java.lang.String.format("RSA key must be of at least size %d bits, but got %d", java.lang.Integer.valueOf(MIN_RSA_KEY_LENGTH_BITS), java.lang.Integer.valueOf(mod.bitLength())));
        }
    }

    static int bigIntSizeInBytes(java.math.BigInteger mod) {
        return (mod.bitLength() + 7) / 8;
    }

    static byte[] bigIntToByteArray(java.math.BigInteger bigInt, int size) {
        byte[] value = bigInt.toByteArray();
        if (value.length == size) {
            return value;
        }
        byte[] result = new byte[size];
        if (value.length == result.length + 1) {
            if (value[0] != 0) {
                throw new java.lang.IllegalArgumentException("Value is one-byte longer than the expected size, but its first byte is not 0");
            }
            java.lang.System.arraycopy(value, 1, result, 0, result.length);
        } else if (value.length < result.length) {
            java.lang.System.arraycopy(value, 0, result, result.length - value.length, value.length);
        } else {
            throw new java.lang.IllegalArgumentException(java.lang.String.format("Value has invalid length, must be of length at most (%d + 1), but got %d", java.lang.Integer.valueOf(size), java.lang.Integer.valueOf(value.length)));
        }
        return result;
    }

    static byte[] generateSecret(java.math.BigInteger max) {
        int maxSizeInBytes = bigIntSizeInBytes(max);
        java.util.Random rand = new java.security.SecureRandom();
        while (true) {
            java.math.BigInteger r = new java.math.BigInteger(max.bitLength(), rand);
            if (r.signum() > 0 && r.compareTo(max) < 0) {
                return bigIntToByteArray(r, maxSizeInBytes);
            }
        }
    }

    static java.security.KeyPair generateRsaKeyPair(int keySize) throws java.security.NoSuchAlgorithmException {
        try {
            java.security.KeyPairGenerator rsaGenerator = java.security.KeyPairGenerator.getInstance("RSA");
            rsaGenerator.initialize(keySize);
            return rsaGenerator.generateKeyPair();
        } catch (java.security.NoSuchAlgorithmException e) {
            throw new java.lang.IllegalStateException("No support for RSA algorithm.", e);
        }
    }
}
