package com.ucar.protocol;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class ProtocolParser {
    public static final int PROTOCOL_MAJOR_VERSION_INDEX = 3;
    public static final int PROTOCOL_MINOR_VERSION_INDEX = 2;

    public static byte[] parseVersionToByteArray(int version) {
        byte[] byteArray = {(byte) ((version >>> 24) & 255), (byte) ((version >>> 16) & 255), (byte) ((version >>> 8) & 255), (byte) (version & 255)};
        return byteArray;
    }

    public static java.lang.String parseVersionToString(int version) {
        byte[] byteArray = {(byte) ((version >>> 24) & 255), (byte) ((version >>> 16) & 255), (byte) ((version >>> 8) & 255), (byte) (version & 255)};
        java.lang.String major = java.lang.String.format(java.util.Locale.ENGLISH, "%d", java.lang.Integer.valueOf(java.lang.Byte.toUnsignedInt(byteArray[3])));
        java.lang.String minor = java.lang.String.format(java.util.Locale.ENGLISH, "%d", java.lang.Integer.valueOf(java.lang.Byte.toUnsignedInt(byteArray[2])));
        return java.lang.String.format("%s.%s", major, minor);
    }

    public static int getMajorVersion(int version) {
        return parseVersionToByteArray(version)[3];
    }

    public static int getMinorVersion(int version) {
        return parseVersionToByteArray(version)[2];
    }
}
