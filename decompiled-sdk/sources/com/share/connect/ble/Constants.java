package com.share.connect.ble;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class Constants {
    private static java.util.Map<java.lang.String, java.lang.String> CHARACTERISTIC_UUID_NAME_MAP = new java.util.HashMap();
    private static java.util.Map<java.lang.String, java.lang.String> SERVICE_UUID_NAME_MAP = null;
    public static final int TYPE_FIRST_CONNECT = 1;
    public static final int TYPE_NOT_FIRST_CONNECT = 2;

    static class Keys {
        static final java.lang.String KEY_AUTHENTICATION = "authentication";
        static final java.lang.String KEY_BAND = "band";
        static final java.lang.String KEY_CHANNEL = "channel";
        static final java.lang.String KEY_FREQ = "freq";
        static final java.lang.String KEY_ID = "id";
        static final java.lang.String KEY_MAC = "mac";
        static final java.lang.String KEY_MFRS = "manufactures";
        static final java.lang.String KEY_MODEL = "model";
        static final java.lang.String KEY_NAME = "name";
        static final java.lang.String KEY_PINCODEORAUTHENTICATION = "pinCodeOrAuthentication";
        static final java.lang.String KEY_PORT = "port";
        static final java.lang.String KEY_PSK = "psk";
        static final java.lang.String KEY_SSID = "ssid";
        static final java.lang.String KEY_TYPE = "type";

        Keys() {
        }
    }

    static class ServiceInfo {
        public static final android.os.ParcelUuid CCCD_UUID = android.os.ParcelUuid.fromString("00002902-0000-1000-8000-00805F9B34FB");
        static final android.os.ParcelUuid ADV_SERVICE_UUID = android.os.ParcelUuid.fromString("0000FCFB-0000-1000-8000-00805F9B34FB");
        static final android.os.ParcelUuid ADV_CAR_INFO_1_UUID = android.os.ParcelUuid.fromString("00000001-0000-1000-8000-00805F9B34FB");
        static final android.os.ParcelUuid ADV_CAR_INFO_2_UUID = android.os.ParcelUuid.fromString("00000002-0000-1000-8000-00805F9B34FB");
        static final android.os.ParcelUuid ADV_CAR_INFO_3_UUID = android.os.ParcelUuid.fromString("00000003-0000-1000-8000-00805F9B34FB");
        static final android.os.ParcelUuid SHARE_SERVICE_UUID = android.os.ParcelUuid.fromString("2abcc850-9935-4f8a-ba84-123456789100");
        static final android.os.ParcelUuid CLIENT_INFO_CHARACTERISTIC_UUID = android.os.ParcelUuid.fromString("2abcc850-9935-4f8a-ba84-123456789101");
        static final android.os.ParcelUuid SERVER_CONNECTION_INFO_CHARACTERISTIC_UUID = android.os.ParcelUuid.fromString("2abcc850-9935-4f8a-ba84-123456789102");

        ServiceInfo() {
        }
    }

    static {
        java.util.HashMap map = new java.util.HashMap();
        SERVICE_UUID_NAME_MAP = map;
        map.put("00001801-0000-1000-8000-00805f9b34fb", "Generic Attribute");
        SERVICE_UUID_NAME_MAP.put("00001800-0000-1000-8000-00805f9b34fb", "Generic Access");
        CHARACTERISTIC_UUID_NAME_MAP.put("00002a05-0000-1000-8000-00805f9b34fb", "Service Changed");
        CHARACTERISTIC_UUID_NAME_MAP.put("00002a00-0000-1000-8000-00805f9b34fb", "Device Name");
        CHARACTERISTIC_UUID_NAME_MAP.put("00002a01-0000-1000-8000-00805f9b34fb", "Appearance");
        CHARACTERISTIC_UUID_NAME_MAP.put("00002aa6-0000-1000-8000-00805f9b34fb", "Central Address Resolution");
        SERVICE_UUID_NAME_MAP.put(com.share.connect.ble.Constants.ServiceInfo.SHARE_SERVICE_UUID.toString(), "UnionShare");
        CHARACTERISTIC_UUID_NAME_MAP.put(com.share.connect.ble.Constants.ServiceInfo.CLIENT_INFO_CHARACTERISTIC_UUID.toString(), "Client info");
        CHARACTERISTIC_UUID_NAME_MAP.put(com.share.connect.ble.Constants.ServiceInfo.SERVER_CONNECTION_INFO_CHARACTERISTIC_UUID.toString(), "Server connection info");
    }

    static java.lang.String getServiceMeaning(java.lang.String uuid) {
        java.lang.String meaning = SERVICE_UUID_NAME_MAP.get(uuid);
        if (meaning != null) {
            return meaning;
        }
        return uuid;
    }

    static java.lang.String getCharacteristicMeaning(java.lang.String uuid) {
        java.lang.String meaning = CHARACTERISTIC_UUID_NAME_MAP.get(uuid);
        if (meaning != null) {
            return meaning;
        }
        return uuid;
    }
}
