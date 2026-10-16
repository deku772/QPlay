package com.ucar.connect.aoa;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class AOAPreambleBuilder {
    private static final int CAR_ID_LENGTH = 12;
    private static final int CAR_NAME_LENGTH = 16;
    private static final int MODEL_ID_LENGTH = 8;
    private static final int PIN_CODE_LENGTH = 12;
    private static final int VENDOR_DATA_LENGTH = 4;
    private static final int VERSION_PART_NUM = 2;
    private static final java.lang.String VERSION_SEPARATOR = "\\.";

    private static java.lang.String encodeGenericString(java.lang.String raw, int maxLength) {
        if (raw == null) {
            return com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        }
        if (raw.length() > maxLength) {
            return raw.substring(0, maxLength);
        }
        return raw;
    }

    private static java.lang.String encodeCarName(java.lang.String name) {
        if (name == null) {
            return com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        }
        byte[] utf = name.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        if (utf.length > 16) {
            while (utf.length > 16 && !name.isEmpty()) {
                name = name.substring(0, name.length() - 1);
                utf = (name + "…").getBytes(java.nio.charset.StandardCharsets.UTF_8);
            }
            return new java.lang.String(utf, java.nio.charset.StandardCharsets.UTF_8);
        }
        return name;
    }

    private static java.lang.String encodeVersion(java.lang.String version) {
        if (version == null) {
            return com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        }
        java.lang.String[] part = version.split(VERSION_SEPARATOR);
        if (part.length < 2) {
            throw new java.lang.IllegalArgumentException();
        }
        byte[] raw = new byte[2];
        for (int i = 0; i < 2; i++) {
            raw[i] = (byte) java.lang.Integer.parseInt(part[i]);
        }
        return java.lang.String.format(java.util.Locale.ENGLISH, "%d.%d", java.lang.Integer.valueOf(java.lang.Byte.toUnsignedInt(raw[0])), java.lang.Integer.valueOf(java.lang.Byte.toUnsignedInt(raw[1])));
    }

    public static java.lang.String build(java.lang.String carId, java.lang.String modelId, java.lang.String carName, java.lang.String pinCode, java.lang.String protocolVersion, java.lang.String vendorData) {
        return java.lang.String.format("%s;%s;%s;%s;%s;%s", encodeGenericString(carId, 12), encodeGenericString(modelId, 8), encodeCarName(carName), encodeGenericString(pinCode, 12), encodeVersion(protocolVersion), encodeGenericString(vendorData, 4));
    }
}
