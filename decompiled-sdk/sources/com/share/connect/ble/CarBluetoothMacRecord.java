package com.share.connect.ble;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class CarBluetoothMacRecord {
    private static final java.lang.String PREF_FILE_BLUETOOTH_MAC = "car_bluetooth_sha265_config";
    private static final java.lang.String TAG = "CarBluetoothMacRecord";
    private android.content.SharedPreferences mSharedPreferences;

    public CarBluetoothMacRecord(android.content.Context context) {
        this.mSharedPreferences = context.getSharedPreferences(PREF_FILE_BLUETOOTH_MAC, 0);
    }

    public void addAction(java.lang.String phoneId, java.lang.String macInfo) {
        android.content.SharedPreferences sharedPreferences = this.mSharedPreferences;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString(phoneId, macInfo).apply();
            com.easy.logger.EasyLog.d(TAG, "sav successfully, phoneId:" + phoneId + " macInfo:" + macInfo);
        }
    }

    public void deleteAction(java.lang.String phoneId) {
        android.content.SharedPreferences sharedPreferences = this.mSharedPreferences;
        if (sharedPreferences != null) {
            sharedPreferences.edit().remove(phoneId).apply();
            com.easy.logger.EasyLog.d(TAG, "delete successfully, phoneId: " + phoneId);
        }
    }

    public static java.lang.String getPhoneIdByBtMac(java.lang.String mac, android.content.Context context) throws java.security.NoSuchAlgorithmException {
        if (android.text.TextUtils.isEmpty(mac)) {
            com.easy.logger.EasyLog.d(TAG, "mac empty");
            return null;
        }
        java.lang.String hashMac = com.share.connect.utils.ShaUtil.sha256(mac);
        android.content.SharedPreferences sharedPreferences = context.getSharedPreferences(PREF_FILE_BLUETOOTH_MAC, 0);
        if (sharedPreferences != null) {
            java.util.Map<java.lang.String, ?> savedRecords = sharedPreferences.getAll();
            for (java.lang.String key : savedRecords.keySet()) {
                try {
                } catch (java.lang.ClassCastException e) {
                    com.easy.logger.EasyLog.e(TAG, "get mac failed: ", e);
                }
                if (hashMac.equalsIgnoreCase(sharedPreferences.getString(key, null))) {
                    com.easy.logger.EasyLog.d(TAG, "contain: " + hashMac);
                    return key;
                }
                continue;
            }
        }
        com.easy.logger.EasyLog.d(TAG, "not contain: " + hashMac);
        return null;
    }

    public static java.lang.String getMacInfo(java.lang.String phoneId, android.content.Context context) {
        if (android.text.TextUtils.isEmpty(phoneId)) {
            com.easy.logger.EasyLog.d(TAG, "phoneId empty");
            return null;
        }
        android.content.SharedPreferences sharedPreferences = context.getSharedPreferences(PREF_FILE_BLUETOOTH_MAC, 0);
        if (sharedPreferences != null) {
            try {
                return sharedPreferences.getString(phoneId, null);
            } catch (java.lang.ClassCastException e) {
                com.easy.logger.EasyLog.e(TAG, "get mac failed: ", e);
            }
        }
        return null;
    }
}
