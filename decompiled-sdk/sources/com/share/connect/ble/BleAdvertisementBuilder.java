package com.share.connect.ble;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class BleAdvertisementBuilder {
    private static final int BLE_PHONE_BT_CRC16_LENGTH = 2;
    private static final int BLE_RSSI_THRESHOLD_LENGTH = 1;
    private static final int CAR_ID_LENGTH = 6;
    private static final int CAR_NAME_LENGTH = 16;
    private static final java.lang.String LAST_SERIAL_NUM = "last_serial_num";
    private static final int MODEL_ID_LENGTH = 4;
    private static final byte[] SERIAL_NUM;
    private static final int SERIAL_NUM_LENGTH = 1;
    private static final java.lang.String SERIAL_NUM_PREFS = "serial_num_prefs";
    private static final java.lang.String TAG = "BleAdvertisementBuilder";
    private static final int VENDOR_DATA_LENGTH = 2;
    private static final int VERSION_PART_NUM = 2;
    private static final java.lang.String VERSION_SEPARATOR = "\\.";

    static {
        byte[] bArr = new byte[1];
        SERIAL_NUM = bArr;
        new java.util.Random().nextBytes(bArr);
    }

    private BleAdvertisementBuilder() {
    }

    private static byte[] encodeCarId(java.lang.String carId) {
        return java.util.Arrays.copyOfRange(com.google.common.io.BaseEncoding.base16().lowerCase().decode(carId.toLowerCase()), 0, 6);
    }

    private static byte[] generateSerialNumber(boolean isReconnect, android.content.Context context) {
        android.content.SharedPreferences sp = context.getSharedPreferences(SERIAL_NUM_PREFS, 0);
        if (!isReconnect) {
            int lastSerialNum = sp.getInt(LAST_SERIAL_NUM, 0);
            com.easy.logger.EasyLog.i(TAG, "advertising new serial number");
            byte[] bArr = SERIAL_NUM;
            bArr[0] = (byte) (bArr[0] + 1);
            while (true) {
                byte[] bArr2 = SERIAL_NUM;
                if (lastSerialNum != bArr2[0]) {
                    break;
                }
                new java.util.Random().nextBytes(bArr2);
            }
        }
        java.lang.StringBuilder sbAppend = new java.lang.StringBuilder().append("advertising serial number is :");
        byte[] bArr3 = SERIAL_NUM;
        com.easy.logger.EasyLog.i(TAG, sbAppend.append((int) bArr3[0]).toString());
        sp.edit().putInt(LAST_SERIAL_NUM, bArr3[0]).apply();
        return bArr3;
    }

    private static byte[] encodeCarName(java.lang.String name) {
        byte[] ret = name.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        while (ret.length > 16 && !name.isEmpty()) {
            name = name.substring(0, name.length() - 1);
            ret = com.share.connect.ble.BleUtils.stringToBytes(name + "…");
        }
        if (ret.length < 16) {
            return java.util.Arrays.copyOfRange(ret, 0, 16);
        }
        return ret;
    }

    private static byte[] encodeVersion(java.lang.String version) {
        java.lang.String[] part = version.split(VERSION_SEPARATOR);
        if (part.length < 2) {
            throw new java.lang.IllegalArgumentException();
        }
        byte[] ret = new byte[2];
        for (int i = 0; i < 2; i++) {
            ret[i] = (byte) java.lang.Integer.parseInt(part[i]);
        }
        return ret;
    }

    public static android.bluetooth.le.AdvertiseData buildScanResponse(java.lang.String carName) {
        if (carName == null) {
            throw new java.lang.IllegalArgumentException();
        }
        return new android.bluetooth.le.AdvertiseData.Builder().addServiceData(com.share.connect.ble.Constants.ServiceInfo.ADV_CAR_INFO_2_UUID, com.share.connect.utils.Bytes.concat(encodeCarName(carName))).build();
    }

    private static byte[] encodeCarModelId(java.lang.String modelId) {
        return java.util.Arrays.copyOfRange(com.google.common.io.BaseEncoding.base16().lowerCase().decode(modelId.toLowerCase()), 0, 4);
    }

    private static byte[] encodeVendorData(java.lang.String vendorData) {
        return java.util.Arrays.copyOfRange(com.google.common.io.BaseEncoding.base16().lowerCase().decode(vendorData.toLowerCase()), 0, 2);
    }

    private static byte[] encodeRSSIThreshold(int threshold) {
        byte[] ret = {(byte) threshold};
        return ret;
    }

    private static byte[] encodePhoneBtMacCrc16(java.lang.String phoneBtMacSha256) {
        if (phoneBtMacSha256 != null) {
            byte[] btMac = com.share.connect.ble.BleUtils.hexStringToByteArray(phoneBtMacSha256);
            int result = com.share.connect.ble.BleUtils.getCrc16(btMac);
            byte[] ret = {(byte) ((65280 & result) >> 8), (byte) (result & 255)};
            return ret;
        }
        return new byte[0];
    }

    public static android.bluetooth.le.AdvertiseData buildAdvertisingData(java.lang.String version, java.lang.String carId, java.lang.String modelId, java.lang.String vendorData, int rssiThreshold, boolean isReconnect, java.lang.String phoneBtMacSha256, android.content.Context context) {
        if (version == null || carId == null || modelId == null || vendorData == null) {
            throw new java.lang.IllegalArgumentException();
        }
        return new android.bluetooth.le.AdvertiseData.Builder().addServiceUuid(com.share.connect.ble.Constants.ServiceInfo.ADV_SERVICE_UUID).addServiceData(com.share.connect.ble.Constants.ServiceInfo.ADV_CAR_INFO_1_UUID, com.share.connect.utils.Bytes.concat(encodeVersion(version), generateSerialNumber(isReconnect, context), encodeCarId(carId), encodeCarModelId(modelId), encodeVendorData(vendorData), encodeRSSIThreshold(rssiThreshold), encodePhoneBtMacCrc16(phoneBtMacSha256))).build();
    }
}
