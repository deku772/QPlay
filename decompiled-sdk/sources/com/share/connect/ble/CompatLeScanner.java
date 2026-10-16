package com.share.connect.ble;

@androidx.annotation.RequiresApi(api = 21)
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class CompatLeScanner {
    private static final java.lang.String TAG = "CompatLeScanner";
    private com.share.connect.ble.CompatLeScanner.ScanCallback mCallback;
    private android.bluetooth.le.BluetoothLeScanner mInternalScanner;
    private androidx.collection.ArrayMap<android.bluetooth.BluetoothDevice, android.bluetooth.le.ScanResult> mScanResultMap = new androidx.collection.ArrayMap<>();
    private boolean mFailurePosted = false;
    private android.bluetooth.le.ScanCallback mMatchScanCallback = new android.bluetooth.le.ScanCallback() { // from class: com.share.connect.ble.CompatLeScanner.1
        @Override // android.bluetooth.le.ScanCallback
        public void onScanResult(int callbackType, android.bluetooth.le.ScanResult result) {
            com.share.connect.ble.CompatLeScanner.this.doMatch(result);
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanFailed(int errorCode) {
            com.easy.logger.EasyLog.e(com.share.connect.ble.CompatLeScanner.TAG, "MatchCallback: onScanFailed with reason: " + errorCode);
            com.share.connect.ble.CompatLeScanner.this.doFailed(errorCode);
        }
    };
    private android.bluetooth.le.ScanCallback mLostScanCallback = new android.bluetooth.le.ScanCallback() { // from class: com.share.connect.ble.CompatLeScanner.2
        @Override // android.bluetooth.le.ScanCallback
        public void onScanResult(int callbackType, android.bluetooth.le.ScanResult result) {
            android.bluetooth.BluetoothDevice device = result.getDevice();
            if (callbackType == 4 && com.share.connect.ble.CompatLeScanner.this.mScanResultMap.containsKey(device)) {
                com.share.connect.ble.CompatLeScanner.this.doLost(result);
            }
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanFailed(int errorCode) {
            com.easy.logger.EasyLog.e(com.share.connect.ble.CompatLeScanner.TAG, "LostCallback: onScanFailed with reason: " + errorCode);
            com.share.connect.ble.CompatLeScanner.this.doFailed(errorCode);
        }
    };

    interface ScanCallback {
        public static final int CALLBACK_TYPE_LOST = 0;
        public static final int CALLBACK_TYPE_MATCH = 1;

        void onScanFailed(int i);

        void onScanResult(int i, android.bluetooth.le.ScanResult scanResult);
    }

    CompatLeScanner() {
    }

    @androidx.annotation.Nullable
    static com.share.connect.ble.CompatLeScanner fromScanner(android.bluetooth.le.BluetoothLeScanner scanner) {
        if (scanner == null) {
            return null;
        }
        com.share.connect.ble.CompatLeScanner s = new com.share.connect.ble.CompatLeScanner();
        s.mInternalScanner = scanner;
        return s;
    }

    public void startScan(java.util.List<android.bluetooth.le.ScanFilter> filters, android.bluetooth.le.ScanSettings settings, com.share.connect.ble.CompatLeScanner.ScanCallback callback) {
        com.easy.logger.EasyLog.d(TAG, "startScan...");
        synchronized (this) {
            this.mCallback = callback;
            this.mFailurePosted = false;
        }
        android.bluetooth.le.ScanSettings matchSettingsWrapper = new android.bluetooth.le.ScanSettings.Builder().setScanMode(settings.getScanMode()).setCallbackType(1).build();
        android.bluetooth.le.ScanSettings lostSettingsWrapper = new android.bluetooth.le.ScanSettings.Builder().setScanMode(settings.getScanMode()).setCallbackType(4).build();
        try {
            com.easy.logger.EasyLog.d(TAG, "Start match scanner...");
            this.mInternalScanner.startScan(filters, matchSettingsWrapper, this.mMatchScanCallback);
            com.easy.logger.EasyLog.d(TAG, "Start lost scanner...");
            this.mInternalScanner.startScan(filters, lostSettingsWrapper, this.mLostScanCallback);
        } catch (java.lang.IllegalStateException e) {
            com.easy.logger.EasyLog.w(TAG, "Scan start failed because of illegal state.", e);
        }
    }

    public void stopScan() {
        com.easy.logger.EasyLog.d(TAG, "stopScan...");
        try {
            this.mInternalScanner.stopScan(this.mMatchScanCallback);
            this.mInternalScanner.stopScan(this.mLostScanCallback);
        } catch (java.lang.IllegalStateException e) {
            com.easy.logger.EasyLog.w(TAG, "Scan stop failed because of illegal state, not a problem.", e);
        }
        synchronized (this) {
            this.mCallback = null;
        }
        this.mScanResultMap.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void doMatch(android.bluetooth.le.ScanResult result) {
        this.mScanResultMap.put(result.getDevice(), result);
        com.share.connect.ble.CompatLeScanner.ScanCallback scanCallback = this.mCallback;
        if (scanCallback != null) {
            scanCallback.onScanResult(1, result);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void doLost(android.bluetooth.le.ScanResult result) {
        android.bluetooth.le.ScanResult result2 = (android.bluetooth.le.ScanResult) this.mScanResultMap.remove(result.getDevice());
        if (result2 == null) {
            com.easy.logger.EasyLog.d(TAG, "CompatLeScanner doLost can not find Map key, result is null");
            return;
        }
        com.share.connect.ble.CompatLeScanner.ScanCallback scanCallback = this.mCallback;
        if (scanCallback != null) {
            scanCallback.onScanResult(0, result2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void doFailed(int errorCode) {
        if (!this.mFailurePosted) {
            com.share.connect.ble.CompatLeScanner.ScanCallback scanCallback = this.mCallback;
            if (scanCallback != null) {
                scanCallback.onScanFailed(errorCode);
            }
            this.mFailurePosted = true;
        }
    }
}
