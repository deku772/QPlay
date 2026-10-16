package com.share.connect.ble;

@android.annotation.SuppressLint({"PrivateApi"})
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class BluetoothAdapterProxy {
    public static java.lang.String ACTION_BLE_STATE_CHANGED = null;
    public static int STATE_BLE_ON = 0;
    private static final java.lang.String TAG = "BluetoothAdapterProxy";

    BluetoothAdapterProxy() {
    }

    static {
        try {
            java.lang.reflect.Field actionBleStateChanged = android.bluetooth.BluetoothAdapter.class.getField("ACTION_BLE_STATE_CHANGED");
            ACTION_BLE_STATE_CHANGED = (java.lang.String) actionBleStateChanged.get(null);
        } catch (java.lang.IllegalAccessException | java.lang.NoSuchFieldException e) {
            com.easy.logger.EasyLog.e(TAG, "Exception trace:", e);
        }
        try {
            java.lang.reflect.Field stateBleOn = android.bluetooth.BluetoothAdapter.class.getField("STATE_BLE_ON");
            STATE_BLE_ON = ((java.lang.Integer) stateBleOn.get(null)).intValue();
        } catch (java.lang.IllegalAccessException | java.lang.NoSuchFieldException e2) {
            com.easy.logger.EasyLog.e(TAG, "Exception trace:", e2);
        }
    }

    public static boolean isLeEnabled(android.bluetooth.BluetoothAdapter adapter) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        try {
            java.lang.reflect.Method isLeEnabled = android.bluetooth.BluetoothAdapter.class.getDeclaredMethod("isLeEnabled", new java.lang.Class[0]);
            return ((java.lang.Boolean) isLeEnabled.invoke(adapter, new java.lang.Object[0])).booleanValue();
        } catch (java.lang.IllegalAccessException | java.lang.NoSuchMethodException | java.lang.reflect.InvocationTargetException e) {
            com.easy.logger.EasyLog.e(TAG, "isLeEnabled invoke failed.", e);
            return false;
        }
    }

    public static boolean enableBLE(android.bluetooth.BluetoothAdapter adapter) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        try {
            java.lang.reflect.Method enableBLE = android.bluetooth.BluetoothAdapter.class.getDeclaredMethod("enableBLE", new java.lang.Class[0]);
            return ((java.lang.Boolean) enableBLE.invoke(adapter, new java.lang.Object[0])).booleanValue();
        } catch (java.lang.IllegalAccessException | java.lang.NoSuchMethodException | java.lang.reflect.InvocationTargetException e) {
            com.easy.logger.EasyLog.e(TAG, "enableBLE invoke failed.", e);
            return false;
        }
    }

    public static boolean disableBLE(android.bluetooth.BluetoothAdapter adapter) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        try {
            java.lang.reflect.Method disableBLE = android.bluetooth.BluetoothAdapter.class.getDeclaredMethod("disableBLE", new java.lang.Class[0]);
            return ((java.lang.Boolean) disableBLE.invoke(adapter, new java.lang.Object[0])).booleanValue();
        } catch (java.lang.IllegalAccessException | java.lang.NoSuchMethodException | java.lang.reflect.InvocationTargetException e) {
            com.easy.logger.EasyLog.e(TAG, "disableBLE invoke failed.", e);
            return false;
        }
    }
}
