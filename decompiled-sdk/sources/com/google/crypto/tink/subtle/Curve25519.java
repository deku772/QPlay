package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class Curve25519 {
    static final byte[][] BANNED_PUBLIC_KEYS = {new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new byte[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new byte[]{-32, -21, 122, 124, 59, 65, -72, -82, com.google.common.base.Ascii.SYN, 86, -29, -6, -15, -97, -60, 106, -38, 9, -115, -21, -100, 50, -79, -3, -122, 98, 5, com.google.common.base.Ascii.SYN, 95, 73, -72, 0}, new byte[]{95, -100, -107, -68, -93, 80, -116, 36, -79, -48, -79, 85, -100, -125, -17, 91, 4, 68, 92, -60, 88, com.google.common.base.Ascii.FS, -114, -122, -40, 34, 78, -35, -48, -97, 17, 87}, new byte[]{-20, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, com.google.common.base.Ascii.DEL}, new byte[]{-19, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, com.google.common.base.Ascii.DEL}, new byte[]{-18, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, com.google.common.base.Ascii.DEL}};

    Curve25519() {
    }

    private static void monty(long[] x2, long[] z2, long[] x3, long[] z3, long[] x, long[] z, long[] xprime, long[] zprime, long[] qmqp) {
        long[] origx = java.util.Arrays.copyOf(x, 10);
        long[] zzz = new long[19];
        long[] xx = new long[19];
        long[] zz = new long[19];
        long[] xxprime = new long[19];
        long[] zzprime = new long[19];
        long[] zzzprime = new long[19];
        long[] xxxprime = new long[19];
        com.google.crypto.tink.subtle.Field25519.sum(x, z);
        com.google.crypto.tink.subtle.Field25519.sub(z, origx);
        long[] origxprime = java.util.Arrays.copyOf(xprime, 10);
        com.google.crypto.tink.subtle.Field25519.sum(xprime, zprime);
        com.google.crypto.tink.subtle.Field25519.sub(zprime, origxprime);
        com.google.crypto.tink.subtle.Field25519.product(xxprime, xprime, z);
        com.google.crypto.tink.subtle.Field25519.product(zzprime, x, zprime);
        com.google.crypto.tink.subtle.Field25519.reduceSizeByModularReduction(xxprime);
        com.google.crypto.tink.subtle.Field25519.reduceCoefficients(xxprime);
        com.google.crypto.tink.subtle.Field25519.reduceSizeByModularReduction(zzprime);
        com.google.crypto.tink.subtle.Field25519.reduceCoefficients(zzprime);
        java.lang.System.arraycopy(xxprime, 0, origxprime, 0, 10);
        com.google.crypto.tink.subtle.Field25519.sum(xxprime, zzprime);
        com.google.crypto.tink.subtle.Field25519.sub(zzprime, origxprime);
        com.google.crypto.tink.subtle.Field25519.square(xxxprime, xxprime);
        com.google.crypto.tink.subtle.Field25519.square(zzzprime, zzprime);
        com.google.crypto.tink.subtle.Field25519.product(zzprime, zzzprime, qmqp);
        com.google.crypto.tink.subtle.Field25519.reduceSizeByModularReduction(zzprime);
        com.google.crypto.tink.subtle.Field25519.reduceCoefficients(zzprime);
        java.lang.System.arraycopy(xxxprime, 0, x3, 0, 10);
        java.lang.System.arraycopy(zzprime, 0, z3, 0, 10);
        com.google.crypto.tink.subtle.Field25519.square(xx, x);
        com.google.crypto.tink.subtle.Field25519.square(zz, z);
        com.google.crypto.tink.subtle.Field25519.product(x2, xx, zz);
        com.google.crypto.tink.subtle.Field25519.reduceSizeByModularReduction(x2);
        com.google.crypto.tink.subtle.Field25519.reduceCoefficients(x2);
        com.google.crypto.tink.subtle.Field25519.sub(zz, xx);
        java.util.Arrays.fill(zzz, 10, zzz.length - 1, 0L);
        com.google.crypto.tink.subtle.Field25519.scalarProduct(zzz, zz, 121665L);
        com.google.crypto.tink.subtle.Field25519.reduceCoefficients(zzz);
        com.google.crypto.tink.subtle.Field25519.sum(zzz, xx);
        com.google.crypto.tink.subtle.Field25519.product(z2, zz, zzz);
        com.google.crypto.tink.subtle.Field25519.reduceSizeByModularReduction(z2);
        com.google.crypto.tink.subtle.Field25519.reduceCoefficients(z2);
    }

    static void swapConditional(long[] a, long[] b, int iswap) {
        int swap = -iswap;
        for (int i = 0; i < 10; i++) {
            int x = (((int) a[i]) ^ ((int) b[i])) & swap;
            a[i] = ((int) a[i]) ^ x;
            b[i] = ((int) b[i]) ^ x;
        }
    }

    static void copyConditional(long[] a, long[] b, int icopy) {
        int copy = -icopy;
        for (int i = 0; i < 10; i++) {
            int x = (((int) a[i]) ^ ((int) b[i])) & copy;
            a[i] = ((int) a[i]) ^ x;
        }
    }

    static void curveMult(long[] resultx, byte[] n, byte[] qBytes) throws java.security.InvalidKeyException {
        validatePubKeyAndClearMsb(qBytes);
        long[] q = com.google.crypto.tink.subtle.Field25519.expand(qBytes);
        long[] nqpqx = new long[19];
        long[] nqpqz = new long[19];
        nqpqz[0] = 1;
        long[] nqx = new long[19];
        nqx[0] = 1;
        long[] nqz = new long[19];
        long[] nqpqx2 = new long[19];
        long[] nqpqz2 = new long[19];
        nqpqz2[0] = 1;
        long[] t = new long[19];
        long[] nqpqx3 = new long[19];
        nqpqx3[0] = 1;
        long[] nqz2 = new long[19];
        java.lang.System.arraycopy(q, 0, nqpqx, 0, 10);
        int i = 0;
        long[] nqpqz22 = nqpqz2;
        while (i < 32) {
            int b = n[(32 - i) - 1] & com.google.common.primitives.UnsignedBytes.MAX_VALUE;
            long[] nqx2 = nqx;
            int j = 0;
            long[] nqz3 = nqz;
            long[] nqz4 = nqpqz22;
            long[] nqpqz23 = nqpqx2;
            long[] nqpqx22 = nqpqz;
            long[] nqpqz3 = t;
            long[] t2 = nqz2;
            long[] jArr = nqpqx3;
            long[] nqpqx4 = nqpqx;
            long[] nqpqx5 = jArr;
            while (j < 8) {
                int bit = (b >> (7 - j)) & 1;
                swapConditional(nqx2, nqpqx4, bit);
                swapConditional(nqz3, nqpqx22, bit);
                long[] jArr2 = nqpqz3;
                long[] nqz22 = nqpqx5;
                long[] t3 = nqpqz3;
                long[] nqx22 = nqpqz23;
                int b2 = b;
                long[] nqpqx23 = nqpqz23;
                long[] nqpqx24 = nqz4;
                long[] nqz5 = nqz3;
                long[] nqz6 = nqx2;
                long[] nqx3 = nqx2;
                long[] nqpqz24 = nqz4;
                monty(jArr2, nqpqx5, nqx22, nqpqx24, nqz6, nqz5, nqpqx4, nqpqx22, q);
                swapConditional(t3, nqpqx23, bit);
                swapConditional(nqz22, nqpqz24, bit);
                nqx2 = t3;
                nqpqz3 = nqx3;
                nqz3 = nqz22;
                long[] t4 = nqpqx4;
                nqpqx4 = nqpqx23;
                nqpqz23 = t4;
                t2 = nqpqx22;
                nqpqx22 = nqpqz24;
                nqz4 = t2;
                j++;
                nqpqx5 = nqz5;
                b = b2;
            }
            long[] nqz23 = nqpqx5;
            long[] nqpqz4 = nqpqx22;
            long[] t5 = t2;
            t = nqpqz3;
            long[] nqpqx25 = nqpqz23;
            i++;
            nqpqz22 = nqz4;
            nqpqx = nqpqx4;
            nqpqx2 = nqpqx25;
            nqz = nqz3;
            nqx = nqx2;
            nqpqz = nqpqz4;
            nqpqx3 = nqz23;
            nqz2 = t5;
        }
        long[] zmone = new long[10];
        com.google.crypto.tink.subtle.Field25519.inverse(zmone, nqz);
        com.google.crypto.tink.subtle.Field25519.mult(resultx, nqx, zmone);
        if (!isCollinear(q, resultx, nqpqx, nqpqz)) {
            throw new java.lang.IllegalStateException("Arithmetic error in curve multiplication with the public key: " + com.google.crypto.tink.subtle.Hex.encode(qBytes));
        }
    }

    private static void validatePubKeyAndClearMsb(byte[] pubKey) throws java.security.InvalidKeyException {
        if (pubKey.length != 32) {
            throw new java.security.InvalidKeyException("Public key length is not 32-byte");
        }
        pubKey[31] = (byte) (pubKey[31] & com.google.common.base.Ascii.DEL);
        int i = 0;
        while (true) {
            byte[][] bArr = BANNED_PUBLIC_KEYS;
            if (i < bArr.length) {
                if (!com.google.crypto.tink.subtle.Bytes.equal(bArr[i], pubKey)) {
                    i++;
                } else {
                    throw new java.security.InvalidKeyException("Banned public key: " + com.google.crypto.tink.subtle.Hex.encode(bArr[i]));
                }
            } else {
                return;
            }
        }
    }

    private static boolean isCollinear(long[] x1, long[] x2, long[] x3, long[] z3) {
        long[] x1multx2 = new long[10];
        long[] x1addx2 = new long[10];
        long[] lhs = new long[11];
        long[] t = new long[11];
        long[] t2 = new long[11];
        com.google.crypto.tink.subtle.Field25519.mult(x1multx2, x1, x2);
        com.google.crypto.tink.subtle.Field25519.sum(x1addx2, x1, x2);
        long[] a = new long[10];
        a[0] = 486662;
        com.google.crypto.tink.subtle.Field25519.sum(t, x1addx2, a);
        com.google.crypto.tink.subtle.Field25519.mult(t, t, z3);
        com.google.crypto.tink.subtle.Field25519.sum(t, x3);
        com.google.crypto.tink.subtle.Field25519.mult(t, t, x1multx2);
        com.google.crypto.tink.subtle.Field25519.mult(t, t, x3);
        com.google.crypto.tink.subtle.Field25519.scalarProduct(lhs, t, 4L);
        com.google.crypto.tink.subtle.Field25519.reduceCoefficients(lhs);
        com.google.crypto.tink.subtle.Field25519.mult(t, x1multx2, z3);
        com.google.crypto.tink.subtle.Field25519.sub(t, t, z3);
        com.google.crypto.tink.subtle.Field25519.mult(t2, x1addx2, x3);
        com.google.crypto.tink.subtle.Field25519.sum(t, t, t2);
        com.google.crypto.tink.subtle.Field25519.square(t, t);
        return com.google.crypto.tink.subtle.Bytes.equal(com.google.crypto.tink.subtle.Field25519.contract(lhs), com.google.crypto.tink.subtle.Field25519.contract(t));
    }
}
