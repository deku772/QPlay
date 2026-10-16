package com.ucar.protocol;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class ByteUtil {
    private ByteUtil() {
    }

    public static int readIntFromBytes(byte[] byteArray, int start) {
        com.ucar.protocol.ParamValidation.checkNotNullParameter(byteArray, "byteArray");
        if (byteArray.length < start + 4) {
            throw new com.ucar.protocol.ProtocolException("Read int from protocol bytes error");
        }
        return ((byteArray[start] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 24) | ((byteArray[start + 1] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 16) | ((byteArray[start + 2] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 8) | (byteArray[start + 3] & com.google.common.primitives.UnsignedBytes.MAX_VALUE);
    }

    public static void writeIntToBytes(byte[] byteArray, int start, int value) {
        com.ucar.protocol.ParamValidation.checkNotNullParameter(byteArray, "byteArray");
        if (byteArray.length < start + 4) {
            throw new com.ucar.protocol.ProtocolException("Read int from protocol bytes error");
        }
        byteArray[start] = (byte) ((value >>> 24) & 255);
        byteArray[start + 1] = (byte) ((value >>> 16) & 255);
        byteArray[start + 2] = (byte) ((value >>> 8) & 255);
        byteArray[start + 3] = (byte) (value & 255);
    }

    public static short readShortFromBytes(byte[] byteArray, int start) {
        com.ucar.protocol.ParamValidation.checkNotNullParameter(byteArray, "byteArray");
        if (byteArray.length < start + 2) {
            throw new com.ucar.protocol.ProtocolException("Read int from protocol bytes error");
        }
        return (short) ((((byteArray[start] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 8) | (byteArray[start + 1] & com.google.common.primitives.UnsignedBytes.MAX_VALUE)) & 65535);
    }

    public static void writeShortToBytes(byte[] byteArray, int start, short value) {
        com.ucar.protocol.ParamValidation.checkNotNullParameter(byteArray, "byteArray");
        if (byteArray.length < start + 2) {
            throw new com.ucar.protocol.ProtocolException("Read int from protocol bytes error");
        }
        byteArray[start] = (byte) ((value >>> 8) & 255);
        byteArray[start + 1] = (byte) (value & 255);
    }
}
