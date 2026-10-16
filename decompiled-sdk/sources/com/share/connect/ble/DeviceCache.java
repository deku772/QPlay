package com.share.connect.ble;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class DeviceCache {
    private static final java.lang.String TAG = "DeviceCache";
    private androidx.collection.ArrayMap<java.lang.String, com.share.connect.ble.DeviceCache.BtDevice> mCache = new androidx.collection.ArrayMap<>();
    private com.share.connect.ble.DeviceCache.OnDeviceChangeCallback mCallback;

    public interface OnDeviceChangeCallback {
        void onDeviceLost(com.share.connect.ble.DeviceCache.BtDevice btDevice);

        void onDeviceMatch(com.share.connect.ble.DeviceCache.BtDevice btDevice);
    }

    DeviceCache() {
    }

    androidx.collection.ArrayMap<java.lang.String, java.lang.Integer> getSignalMap() {
        androidx.collection.ArrayMap<java.lang.String, java.lang.Integer> signalMap = new androidx.collection.ArrayMap<>();
        for (com.share.connect.ble.DeviceCache.BtDevice device : this.mCache.values()) {
            signalMap.put(device.getVin(), java.lang.Integer.valueOf(device.getSignal()));
        }
        return signalMap;
    }

    private boolean containsMac(java.lang.String mac) {
        for (com.share.connect.ble.DeviceCache.BtDevice device : this.mCache.values()) {
            if (android.text.TextUtils.equals(mac, device.mac)) {
                return true;
            }
        }
        return false;
    }

    @androidx.annotation.Nullable
    private com.share.connect.ble.DeviceCache.BtDevice getByMac(java.lang.String mac) {
        for (com.share.connect.ble.DeviceCache.BtDevice device : this.mCache.values()) {
            if (android.text.TextUtils.equals(mac, device.mac)) {
                return device;
            }
        }
        return null;
    }

    boolean containsId(java.lang.String id) {
        return this.mCache.containsKey(id);
    }

    java.lang.String getMacById(java.lang.String id) {
        com.share.connect.ble.DeviceCache.BtDevice device = (com.share.connect.ble.DeviceCache.BtDevice) this.mCache.get(id);
        if (device == null) {
            com.easy.logger.EasyLog.w(TAG, "Try to get mac with an id which is not exist.");
            return com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        }
        return device.mac;
    }

    void match(android.bluetooth.le.ScanResult result) {
        com.share.connect.ble.DeviceCache.BtDevice device;
        if (isValid(result)) {
            try {
                android.os.ParcelUuid serviceUuid = result.getScanRecord().getServiceUuids().get(0);
                if (com.share.connect.ble.Constants.ServiceInfo.ADV_SERVICE_UUID.equals(serviceUuid) && (device = parse(result)) != null) {
                    matchInternal(device);
                }
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(TAG, "Parse data error: " + e.getMessage() + ", ignored.");
            }
        }
    }

    @androidx.annotation.Nullable
    private com.share.connect.ble.DeviceCache.BtDevice parse(android.bluetooth.le.ScanResult result) {
        java.lang.String id = com.share.connect.ble.BleUtils.bytesToString(result.getScanRecord().getServiceData(com.share.connect.ble.Constants.ServiceInfo.ADV_CAR_INFO_1_UUID));
        java.lang.String name = com.share.connect.ble.BleUtils.bytesToString(result.getScanRecord().getServiceData(com.share.connect.ble.Constants.ServiceInfo.ADV_CAR_INFO_2_UUID));
        if (!android.text.TextUtils.isEmpty(id) && !android.text.TextUtils.isEmpty(name)) {
            android.util.Log.d(TAG, java.lang.String.format("parse: id=%s, name=%s", id, name));
            com.share.connect.ble.DeviceCache.BtDevice device = new com.share.connect.ble.DeviceCache.BtDevice();
            device.setVin(id).setPName(name);
            device.setSignal(result.getRssi());
            device.setMac(result.getDevice().getAddress());
            return device;
        }
        com.easy.logger.EasyLog.w(TAG, "Package data missing, illegal content:\n" + com.share.connect.ble.BleUtils.bytes2Hex(result.getScanRecord().getBytes()));
        return null;
    }

    private void matchInternal(com.share.connect.ble.DeviceCache.BtDevice device) {
        java.lang.String mac = device.mac;
        java.lang.String id = device.getVin();
        java.lang.String name = device.getPName();
        boolean hasSameId = containsId(id);
        boolean hasSameMac = containsMac(mac);
        if (hasSameId) {
            if (hasSameMac) {
                return;
            }
            com.share.connect.ble.DeviceCache.BtDevice oldDevice = (com.share.connect.ble.DeviceCache.BtDevice) this.mCache.get(id);
            this.mCache.put(id, device);
            if (oldDevice != null) {
                java.lang.String oldName = oldDevice.getPName();
                if (!android.text.TextUtils.equals(oldName, name)) {
                    this.mCallback.onDeviceMatch(device);
                    return;
                }
                return;
            }
            return;
        }
        this.mCache.put(id, device);
        this.mCallback.onDeviceMatch(device);
    }

    void lost(android.bluetooth.le.ScanResult result) {
        if (isValid(result)) {
            lostInternal(result.getDevice().getAddress());
        }
    }

    private void lostInternal(java.lang.String mac) {
        do {
            com.share.connect.ble.DeviceCache.BtDevice device = getByMac(mac);
            if (device != null) {
                this.mCache.remove(device.getVin());
                this.mCallback.onDeviceLost(device);
            }
        } while (getByMac(mac) != null);
    }

    private boolean isValid(android.bluetooth.le.ScanResult result) {
        android.bluetooth.le.ScanRecord record = result.getScanRecord();
        if (record == null) {
            com.easy.logger.EasyLog.e(TAG, "ScanRecord is null.");
            return false;
        }
        android.bluetooth.BluetoothDevice device = result.getDevice();
        if (device == null) {
            com.easy.logger.EasyLog.e(TAG, "BluetoothDevice is null.");
            return false;
        }
        android.os.ParcelUuid serviceUuid = record.getServiceUuids() != null ? record.getServiceUuids().get(0) : null;
        if (serviceUuid == null) {
            com.easy.logger.EasyLog.e(TAG, "Service UUID is null, it shouldn't happen.");
            return false;
        }
        return true;
    }

    void setOnDeviceChangeCallback(com.share.connect.ble.DeviceCache.OnDeviceChangeCallback callback) {
        this.mCallback = callback;
    }

    class BtDevice extends com.share.connect.Device {
        private int mSignal;
        private java.lang.String mac;

        BtDevice() {
        }

        public java.lang.String getMac() {
            return this.mac;
        }

        public com.share.connect.ble.DeviceCache.BtDevice setMac(java.lang.String mac) {
            this.mac = mac;
            return this;
        }

        public int getSignal() {
            return this.mSignal;
        }

        public com.share.connect.ble.DeviceCache.BtDevice setSignal(int signal) {
            this.mSignal = signal;
            return this;
        }
    }
}
