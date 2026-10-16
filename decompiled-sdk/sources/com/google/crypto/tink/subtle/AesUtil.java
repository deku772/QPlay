package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class AesUtil {
    public static final int BLOCK_SIZE = 16;

    AesUtil() {
    }

    static byte[] dbl(final byte[] value) {
        if (value.length != 16) {
            throw new java.lang.IllegalArgumentException("value must be a block.");
        }
        byte[] res = new byte[16];
        for (int i = 0; i < 16; i++) {
            res[i] = (byte) ((value[i] << 1) & 254);
            if (i < 15) {
                res[i] = (byte) (res[i] | ((byte) ((value[i + 1] >> 7) & 1)));
            }
        }
        res[15] = (byte) (res[15] ^ ((byte) ((value[0] >> 7) & 135)));
        return res;
    }

    static byte[] cmacPad(final byte[] x) {
        if (x.length >= 16) {
            throw new java.lang.IllegalArgumentException("x must be smaller than a block.");
        }
        byte[] result = java.util.Arrays.copyOf(x, 16);
        result[x.length] = com.google.common.primitives.UnsignedBytes.MAX_POWER_OF_TWO;
        return result;
    }
}
