package com.ucar.util;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class ByteConvert {
    public static byte[] longToBytes(long n) {
        byte[] result = {(byte) (255 & (n >> 56)), (byte) ((n >> 48) & 255), (byte) ((n >> 40) & 255), (byte) ((n >> 32) & 255), (byte) ((n >> 24) & 255), (byte) ((n >> 16) & 255), (byte) ((n >> 8) & 255), (byte) (n & 255)};
        return result;
    }

    public static void longToBytes(long n, byte[] destination, int offset) {
        destination[offset + 7] = (byte) (n & 255);
        destination[offset + 6] = (byte) ((n >> 8) & 255);
        destination[offset + 5] = (byte) ((n >> 16) & 255);
        destination[offset + 4] = (byte) ((n >> 24) & 255);
        destination[offset + 3] = (byte) ((n >> 32) & 255);
        destination[offset + 2] = (byte) ((n >> 40) & 255);
        destination[offset + 1] = (byte) ((n >> 48) & 255);
        destination[offset] = (byte) ((n >> 56) & 255);
    }

    public static long bytesToLong(byte[] source) {
        return ((source[0] & 255) << 56) | ((source[1] & 255) << 48) | ((source[2] & 255) << 40) | ((source[3] & 255) << 32) | ((source[4] & 255) << 24) | ((source[5] & 255) << 16) | ((source[6] & 255) << 8) | (255 & source[7]);
    }

    public static long bytesToLong(byte[] source, int offset) {
        return ((source[offset] & 255) << 56) | ((source[offset + 1] & 255) << 48) | ((source[offset + 2] & 255) << 40) | ((source[offset + 3] & 255) << 32) | ((source[offset + 4] & 255) << 24) | ((source[offset + 5] & 255) << 16) | ((source[offset + 6] & 255) << 8) | (255 & source[offset + 7]);
    }

    public static byte[] intToBytes(int n) {
        byte[] result = {(byte) ((n >> 24) & 255), (byte) ((n >> 16) & 255), (byte) ((n >> 8) & 255), (byte) (n & 255)};
        return result;
    }

    public static void intToBytes(int n, byte[] destination, int offset) {
        destination[offset + 3] = (byte) (n & 255);
        destination[offset + 2] = (byte) ((n >> 8) & 255);
        destination[offset + 1] = (byte) ((n >> 16) & 255);
        destination[offset] = (byte) ((n >> 24) & 255);
    }

    public static int bytesToInt(byte[] source) {
        return (source[3] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) | ((source[2] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 8) | ((source[1] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 16) | ((source[0] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 24);
    }

    public static int bytesToInt(byte[] source, int offset) {
        return (source[offset + 3] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) | ((source[offset + 2] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 8) | ((source[offset + 1] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 16) | ((source[offset] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 24);
    }

    public static byte[] uintToBytes(long n) {
        byte[] result = {(byte) (255 & (n >> 24)), (byte) ((n >> 16) & 255), (byte) ((n >> 8) & 255), (byte) (n & 255)};
        return result;
    }

    public static void uintToBytes(long n, byte[] destination, int offset) {
        destination[offset + 3] = (byte) n;
        destination[offset + 2] = (byte) ((n >> 8) & 255);
        destination[offset + 1] = (byte) ((n >> 16) & 255);
        destination[offset] = (byte) ((n >> 24) & 255);
    }

    public static long bytesToUint(byte[] source) {
        return (source[3] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) | ((source[2] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 8) | ((source[1] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 16) | ((source[0] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 24);
    }

    public static long bytesToUint(byte[] source, int offset) {
        return (source[offset + 3] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) | ((source[offset + 2] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 8) | ((source[offset + 1] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 16) | ((source[offset] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 24);
    }

    public static byte[] shortToBytes(short n) {
        byte[] result = {(byte) ((n >> 8) & 255), (byte) (n & 255)};
        return result;
    }

    public static void shortToBytes(short n, byte[] destination, int offset) {
        destination[offset + 1] = (byte) (n & 255);
        destination[offset] = (byte) ((n >> 8) & 255);
    }

    public static short bytesToShort(byte[] source) {
        return (short) ((source[1] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) | ((source[0] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 8));
    }

    public static short bytesToShort(byte[] source, int offset) {
        return (short) ((source[offset + 1] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) | ((source[offset] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 8));
    }

    public static byte[] ushortToBytes(int n) {
        byte[] result = {(byte) ((n >> 8) & 255), (byte) (n & 255)};
        return result;
    }

    public static void ushortToBytes(int n, byte[] destination, int offset) {
        destination[offset + 1] = (byte) (n & 255);
        destination[offset] = (byte) ((n >> 8) & 255);
    }

    public static int bytesToUshort(byte[] source) {
        return (source[1] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) | ((source[0] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 8);
    }

    public static int bytesToUshort(byte[] source, int offset) {
        return (source[offset + 1] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) | ((source[offset] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 8);
    }

    public static byte[] ubyteToBytes(int n) {
        byte[] result = {(byte) (n & 255)};
        return result;
    }

    public static void ubyteToBytes(int n, byte[] destination, int offset) {
        destination[offset] = (byte) (n & 255);
    }

    public static int bytesToUbyte(byte[] source) {
        return source[0] & com.google.common.primitives.UnsignedBytes.MAX_VALUE;
    }

    public static int bytesToUbyte(byte[] source, int offset) {
        return source[offset] & com.google.common.primitives.UnsignedBytes.MAX_VALUE;
    }
}
