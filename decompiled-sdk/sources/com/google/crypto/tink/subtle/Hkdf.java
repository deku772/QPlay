package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Hkdf {
    public static byte[] computeHkdf(java.lang.String macAlgorithm, final byte[] ikm, final byte[] salt, final byte[] info, int size) throws java.lang.IllegalStateException, java.security.GeneralSecurityException {
        javax.crypto.Mac mac = com.google.crypto.tink.subtle.EngineFactory.MAC.getInstance(macAlgorithm);
        if (size > mac.getMacLength() * 255) {
            throw new java.security.GeneralSecurityException("size too large");
        }
        if (salt == null || salt.length == 0) {
            mac.init(new javax.crypto.spec.SecretKeySpec(new byte[mac.getMacLength()], macAlgorithm));
        } else {
            mac.init(new javax.crypto.spec.SecretKeySpec(salt, macAlgorithm));
        }
        byte[] prk = mac.doFinal(ikm);
        byte[] result = new byte[size];
        int ctr = 1;
        int pos = 0;
        mac.init(new javax.crypto.spec.SecretKeySpec(prk, macAlgorithm));
        byte[] digest = new byte[0];
        while (true) {
            mac.update(digest);
            mac.update(info);
            mac.update((byte) ctr);
            digest = mac.doFinal();
            if (digest.length + pos < size) {
                java.lang.System.arraycopy(digest, 0, result, pos, digest.length);
                pos += digest.length;
                ctr++;
            } else {
                java.lang.System.arraycopy(digest, 0, result, pos, size - pos);
                return result;
            }
        }
    }

    public static byte[] computeEciesHkdfSymmetricKey(final byte[] ephemeralPublicKeyBytes, final byte[] sharedSecret, java.lang.String hmacAlgo, final byte[] hkdfSalt, final byte[] hkdfInfo, int keySizeInBytes) throws java.security.GeneralSecurityException {
        byte[] hkdfInput = com.google.crypto.tink.subtle.Bytes.concat(ephemeralPublicKeyBytes, sharedSecret);
        return computeHkdf(hmacAlgo, hkdfInput, hkdfSalt, hkdfInfo, keySizeInBytes);
    }
}
