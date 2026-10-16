package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Hex {
    public static java.lang.String encode(final byte[] bytes) {
        java.lang.StringBuilder result = new java.lang.StringBuilder(bytes.length * 2);
        for (byte b : bytes) {
            int val = b & com.google.common.primitives.UnsignedBytes.MAX_VALUE;
            result.append("0123456789abcdef".charAt(val / 16));
            result.append("0123456789abcdef".charAt(val % 16));
        }
        return result.toString();
    }

    public static byte[] decode(java.lang.String hex) {
        if (hex.length() % 2 != 0) {
            throw new java.lang.IllegalArgumentException("Expected a string of even length");
        }
        int size = hex.length() / 2;
        byte[] result = new byte[size];
        for (int i = 0; i < size; i++) {
            int hi = java.lang.Character.digit(hex.charAt(i * 2), 16);
            int lo = java.lang.Character.digit(hex.charAt((i * 2) + 1), 16);
            if (hi == -1 || lo == -1) {
                throw new java.lang.IllegalArgumentException("input is not hexadecimal");
            }
            result[i] = (byte) ((hi * 16) + lo);
        }
        return result;
    }
}
