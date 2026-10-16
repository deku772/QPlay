package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class X25519 {
    public static byte[] generatePrivateKey() {
        byte[] privateKey = com.google.crypto.tink.subtle.Random.randBytes(32);
        privateKey[0] = (byte) (privateKey[0] | 7);
        privateKey[31] = (byte) (privateKey[31] & 63);
        privateKey[31] = (byte) (privateKey[31] | com.google.common.primitives.UnsignedBytes.MAX_POWER_OF_TWO);
        return privateKey;
    }

    public static byte[] computeSharedSecret(byte[] privateKey, byte[] peersPublicValue) throws java.security.InvalidKeyException {
        if (privateKey.length != 32) {
            throw new java.security.InvalidKeyException("Private key must have 32 bytes.");
        }
        long[] x = new long[11];
        byte[] e = java.util.Arrays.copyOf(privateKey, 32);
        e[0] = (byte) (e[0] & 248);
        e[31] = (byte) (e[31] & com.google.common.base.Ascii.DEL);
        e[31] = (byte) (e[31] | com.google.common.primitives.SignedBytes.MAX_POWER_OF_TWO);
        com.google.crypto.tink.subtle.Curve25519.curveMult(x, e, peersPublicValue);
        return com.google.crypto.tink.subtle.Field25519.contract(x);
    }

    public static byte[] publicFromPrivate(byte[] privateKey) throws java.security.InvalidKeyException {
        if (privateKey.length != 32) {
            throw new java.security.InvalidKeyException("Private key must have 32 bytes.");
        }
        byte[] base = new byte[32];
        base[0] = 9;
        return computeSharedSecret(privateKey, base);
    }
}
