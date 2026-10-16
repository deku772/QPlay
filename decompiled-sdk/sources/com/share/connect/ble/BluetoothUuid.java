package com.share.connect.ble;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class BluetoothUuid {
    public static final android.os.ParcelUuid BASE_UUID = android.os.ParcelUuid.fromString("00000000-0000-1000-8000-00805F9B34FB");
    public static final int UUID_BYTES_128_BIT = 16;
    public static final int UUID_BYTES_16_BIT = 2;
    public static final int UUID_BYTES_32_BIT = 4;

    public static int getServiceIdentifierFromParcelUuid(android.os.ParcelUuid parcelUuid) {
        java.util.UUID uuid = parcelUuid.getUuid();
        long value = (uuid.getMostSignificantBits() & (-4294967296L)) >>> 32;
        return (int) value;
    }

    public static android.os.ParcelUuid parseUuidFrom(byte[] uuidBytes) {
        long shortUuid;
        if (uuidBytes == null) {
            throw new java.lang.IllegalArgumentException("uuidBytes cannot be null");
        }
        int length = uuidBytes.length;
        if (length == 2 || length == 4 || length == 16) {
            if (length == 16) {
                java.nio.ByteBuffer buf = java.nio.ByteBuffer.wrap(uuidBytes).order(java.nio.ByteOrder.LITTLE_ENDIAN);
                long msb = buf.getLong(8);
                long lsb = buf.getLong(0);
                return new android.os.ParcelUuid(new java.util.UUID(msb, lsb));
            }
            if (length == 2) {
                long shortUuid2 = uuidBytes[0] & com.google.common.primitives.UnsignedBytes.MAX_VALUE;
                shortUuid = shortUuid2 + ((uuidBytes[1] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 8);
            } else {
                long shortUuid3 = uuidBytes[0] & com.google.common.primitives.UnsignedBytes.MAX_VALUE;
                shortUuid = ((uuidBytes[3] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 24) + shortUuid3 + ((uuidBytes[1] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 8) + ((uuidBytes[2] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 16);
            }
            android.os.ParcelUuid parcelUuid = BASE_UUID;
            long msb2 = parcelUuid.getUuid().getMostSignificantBits() + (shortUuid << 32);
            long lsb2 = parcelUuid.getUuid().getLeastSignificantBits();
            return new android.os.ParcelUuid(new java.util.UUID(msb2, lsb2));
        }
        throw new java.lang.IllegalArgumentException("uuidBytes length invalid - " + length);
    }

    public static byte[] uuidToBytes(android.os.ParcelUuid uuid) {
        if (uuid == null) {
            throw new java.lang.IllegalArgumentException("uuid cannot be null");
        }
        if (is16BitUuid(uuid)) {
            int uuidVal = getServiceIdentifierFromParcelUuid(uuid);
            return new byte[]{(byte) (uuidVal & 255), (byte) ((65280 & uuidVal) >> 8)};
        }
        if (is32BitUuid(uuid)) {
            int uuidVal2 = getServiceIdentifierFromParcelUuid(uuid);
            return new byte[]{(byte) (uuidVal2 & 255), (byte) ((65280 & uuidVal2) >> 8), (byte) ((16711680 & uuidVal2) >> 16), (byte) (((-16777216) & uuidVal2) >> 24)};
        }
        long msb = uuid.getUuid().getMostSignificantBits();
        long lsb = uuid.getUuid().getLeastSignificantBits();
        byte[] uuidBytes = new byte[16];
        java.nio.ByteBuffer buf = java.nio.ByteBuffer.wrap(uuidBytes).order(java.nio.ByteOrder.LITTLE_ENDIAN);
        buf.putLong(8, msb);
        buf.putLong(0, lsb);
        return uuidBytes;
    }

    public static boolean is16BitUuid(android.os.ParcelUuid parcelUuid) {
        java.util.UUID uuid = parcelUuid.getUuid();
        return uuid.getLeastSignificantBits() == BASE_UUID.getUuid().getLeastSignificantBits() && (uuid.getMostSignificantBits() & (-281470681743361L)) == 4096;
    }

    public static boolean is32BitUuid(android.os.ParcelUuid parcelUuid) {
        java.util.UUID uuid = parcelUuid.getUuid();
        return uuid.getLeastSignificantBits() == BASE_UUID.getUuid().getLeastSignificantBits() && !is16BitUuid(parcelUuid) && (uuid.getMostSignificantBits() & 4294967295L) == 4096;
    }
}
