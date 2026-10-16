package com.ucar.vehiclesdk.datacenter;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class ByteUtil {
    public static final java.lang.String DECODE_FORMAT = "UTF-8";

    public static int bytes2int(byte byte0, byte byte1, byte byte2, byte byte3) {
        int a = (byte3 & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 24;
        int b = (byte2 & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 16;
        int c = (byte1 & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 8;
        int d = byte0 & com.google.common.primitives.UnsignedBytes.MAX_VALUE;
        return a | b | c | d;
    }

    public static byte[] calendar2Bytes(java.util.Calendar calendar) {
        int time = (int) (calendar.getTimeInMillis() / 1000);
        return int2Bytes(time);
    }

    public static byte[] int2Bytes(int data) {
        byte[] bytes = new byte[4];
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] = (byte) (data & 255);
            data >>= 8;
        }
        return bytes;
    }

    public static java.lang.String bytes2String(byte[] b, int len) {
        if (b.length < len) {
            return null;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (int i = 0; i < len; i++) {
            sb.append(java.lang.String.format("%02x-", java.lang.Byte.valueOf(b[i])));
        }
        return sb.toString();
    }
}
