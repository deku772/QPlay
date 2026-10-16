package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class Ed25519Constants {
    static final com.google.crypto.tink.subtle.Ed25519.CachedXYT[] B2;
    static final com.google.crypto.tink.subtle.Ed25519.CachedXYT[][] B_TABLE;
    static final long[] D;
    static final long[] D2;
    private static final java.math.BigInteger D2_BI;
    private static final java.math.BigInteger D_BI;
    private static final java.math.BigInteger P_BI;
    static final long[] SQRTM1;
    private static final java.math.BigInteger SQRTM1_BI;

    Ed25519Constants() {
    }

    static {
        java.math.BigInteger bigIntegerSubtract = java.math.BigInteger.valueOf(2L).pow(255).subtract(java.math.BigInteger.valueOf(19L));
        P_BI = bigIntegerSubtract;
        java.math.BigInteger bigIntegerMod = java.math.BigInteger.valueOf(-121665L).multiply(java.math.BigInteger.valueOf(121666L).modInverse(bigIntegerSubtract)).mod(bigIntegerSubtract);
        D_BI = bigIntegerMod;
        java.math.BigInteger bigIntegerMod2 = java.math.BigInteger.valueOf(2L).multiply(bigIntegerMod).mod(bigIntegerSubtract);
        D2_BI = bigIntegerMod2;
        java.math.BigInteger bigIntegerModPow = java.math.BigInteger.valueOf(2L).modPow(bigIntegerSubtract.subtract(java.math.BigInteger.ONE).divide(java.math.BigInteger.valueOf(4L)), bigIntegerSubtract);
        SQRTM1_BI = bigIntegerModPow;
        com.google.crypto.tink.subtle.Ed25519Constants.Point b = new com.google.crypto.tink.subtle.Ed25519Constants.Point();
        b.y = java.math.BigInteger.valueOf(4L).multiply(java.math.BigInteger.valueOf(5L).modInverse(bigIntegerSubtract)).mod(bigIntegerSubtract);
        b.x = recoverX(b.y);
        D = com.google.crypto.tink.subtle.Field25519.expand(toLittleEndian(bigIntegerMod));
        D2 = com.google.crypto.tink.subtle.Field25519.expand(toLittleEndian(bigIntegerMod2));
        SQRTM1 = com.google.crypto.tink.subtle.Field25519.expand(toLittleEndian(bigIntegerModPow));
        com.google.crypto.tink.subtle.Ed25519Constants.Point bi = b;
        B_TABLE = (com.google.crypto.tink.subtle.Ed25519.CachedXYT[][]) java.lang.reflect.Array.newInstance((java.lang.Class<?>) com.google.crypto.tink.subtle.Ed25519.CachedXYT.class, 32, 8);
        for (int i = 0; i < 32; i++) {
            com.google.crypto.tink.subtle.Ed25519Constants.Point bij = bi;
            for (int j = 0; j < 8; j++) {
                B_TABLE[i][j] = getCachedXYT(bij);
                bij = edwards(bij, bi);
            }
            for (int j2 = 0; j2 < 8; j2++) {
                bi = edwards(bi, bi);
            }
        }
        com.google.crypto.tink.subtle.Ed25519Constants.Point bi2 = b;
        com.google.crypto.tink.subtle.Ed25519Constants.Point b2 = edwards(b, b);
        B2 = new com.google.crypto.tink.subtle.Ed25519.CachedXYT[8];
        for (int i2 = 0; i2 < 8; i2++) {
            B2[i2] = getCachedXYT(bi2);
            bi2 = edwards(bi2, b2);
        }
    }

    private static class Point {
        private java.math.BigInteger x;
        private java.math.BigInteger y;

        private Point() {
        }
    }

    private static java.math.BigInteger recoverX(java.math.BigInteger y) {
        java.math.BigInteger bigIntegerSubtract = y.pow(2).subtract(java.math.BigInteger.ONE);
        java.math.BigInteger bigIntegerAdd = D_BI.multiply(y.pow(2)).add(java.math.BigInteger.ONE);
        java.math.BigInteger bigInteger = P_BI;
        java.math.BigInteger xx = bigIntegerSubtract.multiply(bigIntegerAdd.modInverse(bigInteger));
        java.math.BigInteger x = xx.modPow(bigInteger.add(java.math.BigInteger.valueOf(3L)).divide(java.math.BigInteger.valueOf(8L)), bigInteger);
        if (!x.pow(2).subtract(xx).mod(bigInteger).equals(java.math.BigInteger.ZERO)) {
            x = x.multiply(SQRTM1_BI).mod(bigInteger);
        }
        if (x.testBit(0)) {
            return bigInteger.subtract(x);
        }
        return x;
    }

    private static com.google.crypto.tink.subtle.Ed25519Constants.Point edwards(com.google.crypto.tink.subtle.Ed25519Constants.Point a, com.google.crypto.tink.subtle.Ed25519Constants.Point b) {
        com.google.crypto.tink.subtle.Ed25519Constants.Point o = new com.google.crypto.tink.subtle.Ed25519Constants.Point();
        java.math.BigInteger bigIntegerMultiply = D_BI.multiply(a.x.multiply(b.x).multiply(a.y).multiply(b.y));
        java.math.BigInteger bigInteger = P_BI;
        java.math.BigInteger xxyy = bigIntegerMultiply.mod(bigInteger);
        o.x = a.x.multiply(b.y).add(b.x.multiply(a.y)).multiply(java.math.BigInteger.ONE.add(xxyy).modInverse(bigInteger)).mod(bigInteger);
        o.y = a.y.multiply(b.y).add(a.x.multiply(b.x)).multiply(java.math.BigInteger.ONE.subtract(xxyy).modInverse(bigInteger)).mod(bigInteger);
        return o;
    }

    private static byte[] toLittleEndian(java.math.BigInteger n) {
        byte[] b = new byte[32];
        byte[] nBytes = n.toByteArray();
        java.lang.System.arraycopy(nBytes, 0, b, 32 - nBytes.length, nBytes.length);
        for (int i = 0; i < b.length / 2; i++) {
            byte t = b[i];
            b[i] = b[(b.length - i) - 1];
            b[(b.length - i) - 1] = t;
        }
        return b;
    }

    private static com.google.crypto.tink.subtle.Ed25519.CachedXYT getCachedXYT(com.google.crypto.tink.subtle.Ed25519Constants.Point p) {
        java.math.BigInteger bigIntegerAdd = p.y.add(p.x);
        java.math.BigInteger bigInteger = P_BI;
        return new com.google.crypto.tink.subtle.Ed25519.CachedXYT(com.google.crypto.tink.subtle.Field25519.expand(toLittleEndian(bigIntegerAdd.mod(bigInteger))), com.google.crypto.tink.subtle.Field25519.expand(toLittleEndian(p.y.subtract(p.x).mod(bigInteger))), com.google.crypto.tink.subtle.Field25519.expand(toLittleEndian(D2_BI.multiply(p.x).multiply(p.y).mod(bigInteger))));
    }
}
