package com.share.connect.ble;

@com.android.tools.r8.annotations.SynthesizedClassMap({com.share.connect.ble.$$Lambda$BluetoothLeService$KF5iOWSwSN9tqrwQHa1dbMC9SQ.class})
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class BluetoothLeService extends android.app.Service {
    public static final int ADVERTISING_INTERVAL = 48;
    public static final int CONNECT_TIMEOUT = 30000;
    private static final int DELAY_NOTIFY_SERVICE_READY_MS = 50;
    private static final java.lang.String TAG = "BLEService";
    private static final int WAIT_FOR_ADVERTISE_TIMEOUT_MS = 1500;
    private android.bluetooth.BluetoothAdapter mBluetoothAdapter;
    private android.bluetooth.BluetoothGatt mBluetoothGatt;
    private android.bluetooth.BluetoothGattServer mBluetoothGattServer;
    private android.bluetooth.le.BluetoothLeAdvertiser mBluetoothLeAdvertiser;
    private com.share.connect.ble.CompatLeScanner mBluetoothLeScanner;
    private android.bluetooth.BluetoothManager mBluetoothManager;
    private java.lang.String mCarId;
    private java.lang.String mCarName;
    private java.lang.String mCarShortName;
    private com.share.connect.ble.BluetoothLeService.BleConnectDelayer mDelayer;
    private com.share.connect.ble.DeviceCache mDeviceCache;
    private java.lang.String mExpectPhoneId;
    private com.share.connect.ble.BluetoothLeService.GattClientCallback mGattCallback;
    private final com.share.connect.ble.BluetoothLeService.GattServerCallback mGattServerCallback;
    private android.os.Handler mMainHandler;
    private java.lang.String mModelId;
    private java.lang.String mProtocolVersion;
    private int mRSSIThreshold;
    private com.share.connect.ble.CompatLeScanner.ScanCallback mScanCallback;
    private android.content.BroadcastReceiver mStateReceiver;
    private final com.share.connect.ble.BluetoothLeService.BleServiceStub mStub;
    private java.lang.String mTargetGattClientMacAddress;
    private java.lang.String mTargetGattServerMacAddress;
    private android.bluetooth.le.AdvertisingSetCallback mUnionAdvertisingSetCallback;
    private java.lang.String mVendorCustomData;
    private int mWifiBandSupported;
    private java.lang.String mWifiDirectMacAddress;
    private final java.lang.Runnable mConnectStopper = new java.lang.Runnable() { // from class: com.share.connect.ble.BluetoothLeService.1
        @Override // java.lang.Runnable
        public void run() {
            com.easy.logger.EasyLog.w(com.share.connect.ble.BluetoothLeService.TAG, "Connect timeout, take this as failure.");
            com.share.connect.ble.BluetoothLeService.this.mStub.connectDone();
            com.share.connect.ble.BluetoothLeService.this.disconnect();
            com.share.connect.ble.BluetoothLeService.this.notifyFailure(3, 1);
        }
    };
    private final java.util.concurrent.atomic.AtomicBoolean mIsTargetGattServerConnected = new java.util.concurrent.atomic.AtomicBoolean(false);
    private final java.util.concurrent.atomic.AtomicInteger mState = new java.util.concurrent.atomic.AtomicInteger(0);
    private final java.util.List<com.share.connect.ble.BluetoothLeObserver> mObservers = new java.util.ArrayList();
    private boolean mIsReconnect = false;
    private java.util.concurrent.CountDownLatch mBleServiceReadyLatch = null;

    interface OnDeviceDisconnectListener {
        void onDisconnect();
    }

    public BluetoothLeService() {
        this.mGattServerCallback = new com.share.connect.ble.BluetoothLeService.GattServerCallback();
        this.mStub = new com.share.connect.ble.BluetoothLeService.BleServiceStub();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        android.bluetooth.BluetoothManager bluetoothManager = (android.bluetooth.BluetoothManager) getSystemService("bluetooth");
        this.mBluetoothManager = bluetoothManager;
        if (bluetoothManager != null) {
            this.mBluetoothAdapter = bluetoothManager.getAdapter();
        }
        if (this.mBluetoothManager == null || this.mBluetoothAdapter == null) {
            com.easy.logger.EasyLog.e(TAG, "mBluetoothManager=" + this.mBluetoothManager + ", mBluetoothAdapter=" + this.mBluetoothAdapter);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        close();
    }

    @Override // android.app.Service
    public android.os.IBinder onBind(android.content.Intent intent) {
        return this.mStub;
    }

    public synchronized void open() {
        com.easy.logger.EasyLog.i(TAG, "Opening...");
        this.mMainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        android.os.HandlerThread delayerThread = new android.os.HandlerThread("ConnectDelayer");
        delayerThread.start();
        if (delayerThread.getLooper() != null) {
            this.mDelayer = new com.share.connect.ble.BluetoothLeService.BleConnectDelayer(delayerThread.getLooper());
        }
        checkBtState(1);
    }

    public synchronized void close() {
        com.easy.logger.EasyLog.i(TAG, "Closing...");
        android.os.Handler mainHandler = this.mMainHandler;
        if (mainHandler != null) {
            mainHandler.removeCallbacksAndMessages(null);
            this.mMainHandler = null;
        }
        android.os.Handler delayer = this.mDelayer;
        if (delayer != null) {
            delayer.removeCallbacksAndMessages(null);
            android.os.Looper looper = delayer.getLooper();
            if (looper != null) {
                looper.quitSafely();
            }
            this.mDelayer = null;
        }
        try {
            unregisterReceiver(this.mStateReceiver);
        } catch (java.lang.Exception e) {
        }
        stopAdvertising();
        if (this.mBluetoothAdapter.isEnabled()) {
            android.bluetooth.BluetoothGatt bluetoothGatt = this.mBluetoothGatt;
            if (bluetoothGatt != null) {
                bluetoothGatt.close();
            }
            android.bluetooth.BluetoothGattServer bluetoothGattServer = this.mBluetoothGattServer;
            if (bluetoothGattServer != null) {
                bluetoothGattServer.close();
            }
            com.share.connect.ble.CompatLeScanner compatLeScanner = this.mBluetoothLeScanner;
            if (compatLeScanner != null && this.mScanCallback != null) {
                compatLeScanner.stopScan();
            }
        }
        disconnect();
        this.mBluetoothLeAdvertiser = null;
        this.mBluetoothGatt = null;
        this.mBluetoothGattServer = null;
        this.mBluetoothLeScanner = null;
        this.mScanCallback = null;
        com.easy.logger.EasyLog.i(TAG, "Closed.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkBtState(final int retryCount) {
        android.bluetooth.BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
        if (bluetoothAdapter != null) {
            if (bluetoothAdapter.isEnabled()) {
                if (!setupBt()) {
                    if (retryCount > 0) {
                        checkBtState(retryCount - 1);
                        return;
                    } else {
                        notifyFailure(1, 2);
                        return;
                    }
                }
                return;
            }
            android.content.IntentFilter filter = new android.content.IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED");
            android.content.BroadcastReceiver broadcastReceiver = new android.content.BroadcastReceiver() { // from class: com.share.connect.ble.BluetoothLeService.2
                @Override // android.content.BroadcastReceiver
                public void onReceive(android.content.Context context, android.content.Intent intent) {
                    int bluetoothState = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", 0);
                    com.easy.logger.EasyLog.i(com.share.connect.ble.BluetoothLeService.TAG, "Received bluetooth state: " + bluetoothState);
                    if (bluetoothState == 12) {
                        try {
                            com.share.connect.ble.BluetoothLeService bluetoothLeService = com.share.connect.ble.BluetoothLeService.this;
                            bluetoothLeService.unregisterReceiver(bluetoothLeService.mStateReceiver);
                        } catch (java.lang.RuntimeException e) {
                        }
                        if (!com.share.connect.ble.BluetoothLeService.this.setupBt()) {
                            int i = retryCount;
                            if (i > 0) {
                                com.share.connect.ble.BluetoothLeService.this.checkBtState(i - 1);
                            } else {
                                com.share.connect.ble.BluetoothLeService.this.notifyFailure(1, 2);
                            }
                        }
                    }
                }
            };
            this.mStateReceiver = broadcastReceiver;
            registerReceiver(broadcastReceiver, filter);
            boolean enableAction = this.mBluetoothAdapter.enable();
            com.easy.logger.EasyLog.i(TAG, "Enabling Bluetooth Action: " + enableAction);
            if (!enableAction) {
                try {
                    unregisterReceiver(this.mStateReceiver);
                } catch (java.lang.RuntimeException e) {
                }
                notifyFailure(1, 2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean setupBt() {
        try {
            if (!initialize()) {
                return false;
            }
            startBleServer();
            return true;
        } catch (java.lang.IllegalStateException e) {
            com.easy.logger.EasyLog.w(TAG, "Setup Bt failed because of illegal state.", e);
            return false;
        }
    }

    public void startScan() {
        com.easy.logger.EasyLog.i(TAG, "Starting scan...");
        com.share.connect.ble.DeviceCache deviceCache = new com.share.connect.ble.DeviceCache();
        this.mDeviceCache = deviceCache;
        deviceCache.setOnDeviceChangeCallback(new com.share.connect.ble.DeviceCache.OnDeviceChangeCallback() { // from class: com.share.connect.ble.BluetoothLeService.3
            @Override // com.share.connect.ble.DeviceCache.OnDeviceChangeCallback
            public void onDeviceMatch(com.share.connect.ble.DeviceCache.BtDevice device) {
                com.share.connect.ble.BluetoothLeService.this.notifyDeviceChange(true, device);
            }

            @Override // com.share.connect.ble.DeviceCache.OnDeviceChangeCallback
            public void onDeviceLost(com.share.connect.ble.DeviceCache.BtDevice device) {
                com.share.connect.ble.BluetoothLeService.this.notifyDeviceChange(false, device);
            }
        });
        com.share.connect.ble.CompatLeScanner compatLeScanner = this.mBluetoothLeScanner;
        java.util.List<android.bluetooth.le.ScanFilter> listBuildScanFilters = buildScanFilters();
        android.bluetooth.le.ScanSettings scanSettingsBuildScanSettings = buildScanSettings();
        com.share.connect.ble.CompatLeScanner.ScanCallback scanCallback = new com.share.connect.ble.CompatLeScanner.ScanCallback() { // from class: com.share.connect.ble.BluetoothLeService.4
            @Override // com.share.connect.ble.CompatLeScanner.ScanCallback
            public void onScanResult(int callbackType, android.bluetooth.le.ScanResult result) {
                if (com.share.connect.ble.BluetoothLeService.this.mDeviceCache != null) {
                    if (callbackType == 1) {
                        com.share.connect.ble.BluetoothLeService.this.mDeviceCache.match(result);
                        return;
                    } else {
                        if (callbackType == 0) {
                            com.share.connect.ble.BluetoothLeService.this.mDeviceCache.lost(result);
                            return;
                        }
                        return;
                    }
                }
                com.easy.logger.EasyLog.w(com.share.connect.ble.BluetoothLeService.TAG, "onScanResult invoked when mDeviceCache is null.");
            }

            @Override // com.share.connect.ble.CompatLeScanner.ScanCallback
            public void onScanFailed(int errorCode) {
                com.easy.logger.EasyLog.e(com.share.connect.ble.BluetoothLeService.TAG, "Start scanning failed with error code: " + errorCode);
                com.share.connect.ble.BluetoothLeService.this.notifyFailure(2, 1);
            }
        };
        this.mScanCallback = scanCallback;
        compatLeScanner.startScan(listBuildScanFilters, scanSettingsBuildScanSettings, scanCallback);
    }

    public void stopScan() {
        com.easy.logger.EasyLog.i(TAG, "Stopping scan...");
        this.mDeviceCache = null;
        if (!this.mBluetoothAdapter.isEnabled()) {
            com.easy.logger.EasyLog.w(TAG, "Stop scan after bluetooth down, do nothing.");
            return;
        }
        com.share.connect.ble.CompatLeScanner compatLeScanner = this.mBluetoothLeScanner;
        if (compatLeScanner != null && this.mScanCallback != null) {
            compatLeScanner.stopScan();
            this.mScanCallback = null;
            com.easy.logger.EasyLog.i(TAG, "Stop scan success");
        }
    }

    public synchronized void connect(final java.lang.String address) {
        com.easy.logger.EasyLog.i(TAG, "Connecting device=" + address);
        if (this.mBluetoothAdapter == null) {
            com.easy.logger.EasyLog.e(TAG, "BluetoothAdapter not initialized.");
            notifyFailure(3, 2);
            return;
        }
        if (address == null) {
            com.easy.logger.EasyLog.e(TAG, "Invalid address.");
            notifyFailure(3, 4);
            return;
        }
        if (!changeState(0, 1)) {
            com.easy.logger.EasyLog.w(TAG, "Conflicted. state is busy now.");
            notifyFailure(3, 6);
            return;
        }
        if (this.mBluetoothGatt != null) {
            com.easy.logger.EasyLog.w(TAG, "Disconnecting existing different bluetoothGatt connection.");
            this.mGattCallback.connectDone();
            this.mGattServerCallback.setDisconnectListener(this.mTargetGattServerMacAddress, new com.share.connect.ble.BluetoothLeService.OnDeviceDisconnectListener() { // from class: com.share.connect.ble.BluetoothLeService.5
                @Override // com.share.connect.ble.BluetoothLeService.OnDeviceDisconnectListener
                public void onDisconnect() {
                    com.share.connect.ble.BluetoothLeService.this.connectRunner(address).run();
                }
            });
            this.mBluetoothGatt.close();
            this.mBluetoothGatt = null;
            android.os.Handler handler = this.mMainHandler;
            if (handler != null) {
                handler.postDelayed(connectRunner(address), 500L);
            } else {
                com.easy.logger.EasyLog.w(TAG, "Handler is null, share service may already closed.");
                notifyFailure(3, 1);
            }
        } else {
            connectRunner(address).run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public java.lang.Runnable connectRunner(final java.lang.String address) {
        return new java.lang.Runnable() { // from class: com.share.connect.ble.BluetoothLeService.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    android.bluetooth.BluetoothDevice device = com.share.connect.ble.BluetoothLeService.this.getLeDevice(address);
                    com.share.connect.ble.BluetoothLeService.this.mGattCallback = new com.share.connect.ble.BluetoothLeService.GattClientCallback();
                    com.share.connect.ble.BluetoothLeService.this.mGattCallback.setPositive(true);
                    com.share.connect.utils.DebugTools.setCheckPoint("Ble-connect");
                    com.share.connect.ble.BluetoothLeService bluetoothLeService = com.share.connect.ble.BluetoothLeService.this;
                    bluetoothLeService.mBluetoothGatt = device.connectGatt(bluetoothLeService, false, bluetoothLeService.mGattCallback, 2);
                    com.share.connect.ble.BluetoothLeService.this.mTargetGattServerMacAddress = address;
                    com.share.connect.ble.BluetoothLeService.this.setConnectTimeout(true);
                } catch (java.lang.IllegalArgumentException e) {
                    com.easy.logger.EasyLog.e(com.share.connect.ble.BluetoothLeService.TAG, "Connect failed because of illegal argument.", e);
                    com.share.connect.ble.BluetoothLeService.this.notifyFailure(3, 1);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public android.bluetooth.BluetoothDevice getLeDevice(java.lang.String address) {
        android.bluetooth.BluetoothDevice device = this.mBluetoothAdapter.getRemoteDevice(address);
        int bondState = device.getBondState();
        com.easy.logger.EasyLog.i(TAG, "Bond state = " + bondState);
        return device;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConnectTimeout(boolean enable) {
        com.easy.logger.EasyLog.i(TAG, "setConnectTimeout: " + enable);
        if (enable) {
            android.os.Handler handler = this.mMainHandler;
            if (handler != null) {
                handler.postDelayed(this.mConnectStopper, 30000L);
                return;
            } else {
                com.easy.logger.EasyLog.w(TAG, "Enable timeout but handler is null, closed?");
                notifyFailure(3, 1);
                return;
            }
        }
        android.os.Handler handler2 = this.mMainHandler;
        if (handler2 != null) {
            handler2.removeCallbacks(this.mConnectStopper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writeLocalCharacteristic(java.util.UUID uuid, byte[] value) {
        android.bluetooth.BluetoothGattCharacteristic characteristic = this.mBluetoothGattServer.getService(com.share.connect.ble.Constants.ServiceInfo.SHARE_SERVICE_UUID.getUuid()).getCharacteristic(uuid);
        if (characteristic == null) {
            com.easy.logger.EasyLog.e(TAG, "notify server info failed. characteristic is null ");
            notifyFailure(3, 1);
        } else if (!characteristic.setValue(value)) {
            com.easy.logger.EasyLog.e(TAG, "notify server info failed. setting characteristic not successful");
            notifyFailure(3, 1);
        } else {
            this.mBluetoothGattServer.notifyCharacteristicChanged(this.mBluetoothAdapter.getRemoteDevice(this.mTargetGattClientMacAddress), characteristic, true);
        }
    }

    public synchronized void disconnect() {
        com.easy.logger.EasyLog.i(TAG, "disconnect...");
        resetState();
        if (this.mBluetoothGatt != null) {
            com.easy.logger.EasyLog.i(TAG, "close exist bluetoothGatt connection");
            this.mBluetoothGatt.close();
            this.mBluetoothGatt = null;
        }
        if (this.mBluetoothGattServer != null && !android.text.TextUtils.isEmpty(this.mTargetGattClientMacAddress)) {
            try {
                android.bluetooth.BluetoothDevice targetClient = this.mBluetoothAdapter.getRemoteDevice(this.mTargetGattClientMacAddress);
                com.easy.logger.EasyLog.i(TAG, "cancelConnection for " + this.mTargetGattClientMacAddress);
                this.mBluetoothGattServer.cancelConnection(targetClient);
            } catch (java.lang.IllegalArgumentException e) {
                com.easy.logger.EasyLog.e(TAG, "cancelConnection failed because of illegal argument.", e);
            }
            setConnectTimeout(false);
            this.mTargetGattClientMacAddress = null;
            this.mTargetGattServerMacAddress = null;
            this.mIsTargetGattServerConnected.set(false);
        } else {
            setConnectTimeout(false);
            this.mTargetGattClientMacAddress = null;
            this.mTargetGattServerMacAddress = null;
            this.mIsTargetGattServerConnected.set(false);
        }
    }

    public void registerServiceCallback(com.share.connect.ble.BluetoothLeObserver observer) {
        synchronized (this.mObservers) {
            if (!this.mObservers.contains(observer)) {
                this.mObservers.add(observer);
            }
        }
    }

    public void unregisterServiceCallback(com.share.connect.ble.BluetoothLeObserver observer) {
        synchronized (this.mObservers) {
            this.mObservers.remove(observer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifySuccess(int operationCode) {
        synchronized (this.mObservers) {
            for (com.share.connect.ble.BluetoothLeObserver observer : this.mObservers) {
                try {
                    observer.onSuccess(operationCode);
                } catch (android.os.RemoteException e) {
                    com.easy.logger.EasyLog.e(TAG, "Observer.onSuccess(" + operationCode + ") failed.", e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyServerAddressSent() {
        synchronized (this.mObservers) {
            for (com.share.connect.ble.BluetoothLeObserver observer : this.mObservers) {
                try {
                    observer.onServerAddressSent();
                } catch (java.lang.Exception e) {
                    com.easy.logger.EasyLog.e(TAG, "notifyServerAddressSent Exception", e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyFailure(int operationCode, int errorCode) {
        synchronized (this.mObservers) {
            for (com.share.connect.ble.BluetoothLeObserver observer : this.mObservers) {
                try {
                    observer.onFailure(operationCode, errorCode);
                } catch (android.os.RemoteException e) {
                    com.easy.logger.EasyLog.e(TAG, "Observer.onFailure(" + operationCode + ", " + errorCode + ") failed.", e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyDeviceChange(boolean isMatch, com.share.connect.ble.DeviceCache.BtDevice device) {
        synchronized (this.mObservers) {
            for (com.share.connect.ble.BluetoothLeObserver observer : this.mObservers) {
                if (isMatch) {
                    try {
                        observer.onDeviceMatch(device);
                    } catch (android.os.RemoteException e) {
                        com.easy.logger.EasyLog.e(TAG, "Observer." + (isMatch ? "onDeviceMatch" : "onDeviceLost") + " failed", e);
                    }
                } else {
                    observer.onDeviceLost(device);
                }
            }
        }
    }

    private boolean initialize() {
        this.mBluetoothLeAdvertiser = this.mBluetoothAdapter.getBluetoothLeAdvertiser();
        this.mBluetoothLeScanner = com.share.connect.ble.CompatLeScanner.fromScanner(this.mBluetoothAdapter.getBluetoothLeScanner());
        com.easy.logger.EasyLog.i(TAG, "initialize: advertiser=" + (this.mBluetoothLeAdvertiser != null) + ", scanner=" + (this.mBluetoothLeScanner != null));
        return (this.mBluetoothLeAdvertiser == null || this.mBluetoothLeScanner == null) ? false : true;
    }

    public void startBleServer() {
        if (!startGattServer()) {
            return;
        }
        try {
            startAdvertising();
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.i(TAG, "startAdvertising() e:" + e);
        }
    }

    private void startAdvertising() throws java.lang.IllegalStateException, java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.IllegalArgumentException {
        int duration;
        com.easy.logger.EasyLog.i(TAG, "Starting advertiser.");
        android.bluetooth.le.AdvertisingSetParameters.Builder builder = new android.bluetooth.le.AdvertisingSetParameters.Builder().setConnectable(true).setScannable(true).setLegacyMode(true).setPrimaryPhy(1).setTxPowerLevel(1);
        try {
            java.lang.reflect.Field intervalField = android.bluetooth.le.AdvertisingSetParameters.Builder.class.getDeclaredField("mInterval");
            intervalField.setAccessible(true);
            intervalField.set(builder, 48);
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "set Advertising interval failed. ", e);
        }
        android.bluetooth.le.AdvertisingSetParameters parameters = builder.build();
        android.bluetooth.le.AdvertiseSettings settings = buildAdvertiseSettings(true);
        android.bluetooth.le.AdvertiseData unionData = buildUnionAdvertiseData();
        android.bluetooth.le.AdvertiseData unionScanResponse = buildUnionScanResponse();
        int timeoutMillis = settings.getTimeout();
        if (timeoutMillis <= 0) {
            duration = 0;
        } else {
            duration = timeoutMillis >= 10 ? timeoutMillis / 10 : 1;
        }
        android.bluetooth.le.BluetoothLeAdvertiser bluetoothLeAdvertiser = this.mBluetoothLeAdvertiser;
        if (bluetoothLeAdvertiser != null) {
            android.bluetooth.le.AdvertisingSetCallback advertisingSetCallback = new android.bluetooth.le.AdvertisingSetCallback() { // from class: com.share.connect.ble.BluetoothLeService.7
                @Override // android.bluetooth.le.AdvertisingSetCallback
                public void onAdvertisingSetStarted(android.bluetooth.le.AdvertisingSet advertisingSet, int txPower, int status) {
                    com.easy.logger.EasyLog.i(com.share.connect.ble.BluetoothLeService.TAG, "onAdvertisingSetStarted status " + status + " advertisingSet: " + advertisingSet + " txPower " + txPower);
                    if (status == 0) {
                        com.share.connect.ble.BluetoothLeService.this.notifySuccess(1);
                    } else {
                        com.share.connect.ble.BluetoothLeService.this.notifyFailure(1, 3);
                    }
                    com.share.connect.ble.BluetoothLeService.this.countDownServiceReady();
                }

                @Override // android.bluetooth.le.AdvertisingSetCallback
                public void onAdvertisingEnabled(android.bluetooth.le.AdvertisingSet advertisingSet, boolean enable, int status) {
                    if (!enable) {
                        android.bluetooth.le.AdvertisingSetCallback callback = com.share.connect.ble.BluetoothLeService.this.mUnionAdvertisingSetCallback;
                        if (callback != null) {
                            com.share.connect.ble.BluetoothLeService.this.mBluetoothLeAdvertiser.stopAdvertisingSet(callback);
                            return;
                        }
                        return;
                    }
                    com.easy.logger.EasyLog.e(com.share.connect.ble.BluetoothLeService.TAG, "Legacy advertiser should be only disabled on timeout, but was enabled!");
                }
            };
            this.mUnionAdvertisingSetCallback = advertisingSetCallback;
            bluetoothLeAdvertiser.startAdvertisingSet(parameters, unionData, unionScanResponse, null, null, duration, 0, advertisingSetCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void stopAdvertising() {
        com.easy.logger.EasyLog.i(TAG, "Stopping advertisers.");
        if (this.mBluetoothAdapter.isEnabled() && this.mBluetoothLeAdvertiser != null && this.mUnionAdvertisingSetCallback != null) {
            java.util.concurrent.CountDownLatch countDownLatch = this.mBleServiceReadyLatch;
            if (countDownLatch != null) {
                try {
                    boolean result = countDownLatch.await(1500L, java.util.concurrent.TimeUnit.MILLISECONDS);
                    if (!result) {
                        com.easy.logger.EasyLog.i(TAG, "Waiting for advertising ready timeout");
                    }
                } catch (java.lang.InterruptedException e) {
                    com.easy.logger.EasyLog.e(TAG, "BluetoothLeService READY.await() failed.", e);
                }
                this.mBleServiceReadyLatch = null;
            }
            this.mBluetoothLeAdvertiser.stopAdvertisingSet(this.mUnionAdvertisingSetCallback);
            this.mGattServerCallback.resetState();
            this.mUnionAdvertisingSetCallback = null;
        } else {
            this.mGattServerCallback.resetState();
            this.mUnionAdvertisingSetCallback = null;
        }
    }

    private boolean startGattServer() {
        com.easy.logger.EasyLog.i(TAG, "Starting Gatt Server");
        if (this.mBluetoothGattServer != null) {
            com.easy.logger.EasyLog.w(TAG, "startGattServer while mBluetoothGattServer is not null");
            this.mBluetoothGattServer.close();
            this.mBluetoothGattServer = null;
        }
        this.mGattServerCallback.resetState();
        this.mGattServerCallback.setPositive(false);
        android.bluetooth.BluetoothGattServer bluetoothGattServerOpenGattServer = this.mBluetoothManager.openGattServer(this, this.mGattServerCallback);
        this.mBluetoothGattServer = bluetoothGattServerOpenGattServer;
        if (bluetoothGattServerOpenGattServer == null) {
            com.easy.logger.EasyLog.e(TAG, "Opening gatt server failed.");
            notifyFailure(1, 3);
        } else {
            this.mBleServiceReadyLatch = new java.util.concurrent.CountDownLatch(2);
            this.mBluetoothGattServer.addService(buildUnionShareService());
        }
        return this.mBluetoothGattServer != null;
    }

    private android.bluetooth.BluetoothGattService buildUnionShareService() {
        android.bluetooth.BluetoothGattService unionShareService = new android.bluetooth.BluetoothGattService(com.share.connect.ble.Constants.ServiceInfo.SHARE_SERVICE_UUID.getUuid(), 0);
        android.bluetooth.BluetoothGattCharacteristic clientInfoCharacteristic = new android.bluetooth.BluetoothGattCharacteristic(com.share.connect.ble.Constants.ServiceInfo.CLIENT_INFO_CHARACTERISTIC_UUID.getUuid(), 8, 16);
        android.bluetooth.BluetoothGattCharacteristic serverInfoCharacteristic = new android.bluetooth.BluetoothGattCharacteristic(com.share.connect.ble.Constants.ServiceInfo.SERVER_CONNECTION_INFO_CHARACTERISTIC_UUID.getUuid(), 16, 1);
        android.bluetooth.BluetoothGattDescriptor notifyDescriptor = new android.bluetooth.BluetoothGattDescriptor(com.share.connect.ble.Constants.ServiceInfo.CCCD_UUID.getUuid(), 16);
        serverInfoCharacteristic.addDescriptor(notifyDescriptor);
        unionShareService.addCharacteristic(clientInfoCharacteristic);
        unionShareService.addCharacteristic(serverInfoCharacteristic);
        return unionShareService;
    }

    private android.bluetooth.le.AdvertiseData buildUnionAdvertiseData() {
        return com.share.connect.ble.BleAdvertisementBuilder.buildAdvertisingData(this.mProtocolVersion, this.mCarId, this.mModelId, this.mVendorCustomData, this.mRSSIThreshold, this.mIsReconnect, com.share.connect.ble.CarBluetoothMacRecord.getMacInfo(this.mExpectPhoneId, getApplicationContext()), getApplicationContext());
    }

    private android.bluetooth.le.AdvertiseData buildUnionScanResponse() {
        return com.share.connect.ble.BleAdvertisementBuilder.buildScanResponse(this.mCarShortName);
    }

    private java.lang.String trimByByteLength(java.lang.String origin, int byteLength) {
        while (com.share.connect.ble.BleUtils.stringToBytes(origin).length > byteLength) {
            origin = origin.substring(0, origin.length() - 1);
        }
        com.easy.logger.EasyLog.d(TAG, "Trim string: " + origin);
        return origin;
    }

    private android.bluetooth.le.AdvertiseSettings buildAdvertiseSettings(boolean isLowPower) {
        android.bluetooth.le.AdvertiseSettings.Builder settingsBuilder = new android.bluetooth.le.AdvertiseSettings.Builder();
        settingsBuilder.setAdvertiseMode(2);
        settingsBuilder.setTxPowerLevel(3);
        settingsBuilder.setTimeout(0);
        return settingsBuilder.build();
    }

    private java.util.List<android.bluetooth.le.ScanFilter> buildScanFilters() {
        java.util.List<android.bluetooth.le.ScanFilter> scanFilters = new java.util.ArrayList<>();
        android.bluetooth.le.ScanFilter.Builder unionFilter = new android.bluetooth.le.ScanFilter.Builder();
        unionFilter.setServiceUuid(com.share.connect.ble.Constants.ServiceInfo.ADV_SERVICE_UUID);
        scanFilters.add(unionFilter.build());
        return scanFilters;
    }

    private android.bluetooth.le.ScanSettings buildScanSettings() {
        android.bluetooth.le.ScanSettings.Builder builder = new android.bluetooth.le.ScanSettings.Builder();
        builder.setScanMode(2);
        return builder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean subscribeCharacteristic(java.util.UUID uuid) {
        android.bluetooth.BluetoothGatt bluetoothGatt = this.mBluetoothGatt;
        if (bluetoothGatt != null) {
            java.util.List<android.bluetooth.BluetoothGattService> services = bluetoothGatt.getServices();
            if (services != null && services.size() > 0) {
                for (android.bluetooth.BluetoothGattService bluetoothGattService : services) {
                    android.bluetooth.BluetoothGattCharacteristic gattCharacteristic = bluetoothGattService.getCharacteristic(uuid);
                    if (gattCharacteristic != null) {
                        return this.mBluetoothGatt.setCharacteristicNotification(gattCharacteristic, true);
                    }
                }
            }
            com.easy.logger.EasyLog.w(TAG, "writeCharacteristic: Characteristic(" + com.share.connect.ble.Constants.getCharacteristicMeaning(uuid.toString()) + ") not found.");
            return false;
        }
        com.easy.logger.EasyLog.w(TAG, "subscribeCharacteristic: mBluetoothGatt is null, already disconnected ?");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean writeCharacteristic(java.util.UUID uuid, byte[] value) {
        com.easy.logger.EasyLog.d(TAG, "Trying to send write characteristic(" + com.share.connect.ble.Constants.getCharacteristicMeaning(uuid.toString()) + ") request to remote gatt server, value=" + com.share.connect.ble.BleUtils.bytes2Hex(value));
        android.bluetooth.BluetoothGatt bluetoothGatt = this.mBluetoothGatt;
        if (bluetoothGatt == null) {
            com.easy.logger.EasyLog.w(TAG, "writeCharacteristic: mBluetoothGatt is null, already disconnected ?");
            return false;
        }
        java.util.List<android.bluetooth.BluetoothGattService> services = bluetoothGatt.getServices();
        if (services != null && services.size() > 0) {
            for (android.bluetooth.BluetoothGattService bluetoothGattService : services) {
                android.bluetooth.BluetoothGattCharacteristic gattCharacteristic = bluetoothGattService.getCharacteristic(uuid);
                if (gattCharacteristic != null) {
                    gattCharacteristic.setValue(value);
                    return this.mBluetoothGatt.writeCharacteristic(gattCharacteristic);
                }
            }
        }
        com.easy.logger.EasyLog.w(TAG, "writeCharacteristic: Characteristic(" + com.share.connect.ble.Constants.getCharacteristicMeaning(uuid.toString()) + ") not found.");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean changeState(int oldState, int newState) {
        com.easy.logger.EasyLog.i(TAG, "Change state to " + newState + " if current state is " + oldState);
        boolean isSuccess = this.mState.compareAndSet(oldState, newState);
        if (isSuccess) {
            com.easy.logger.EasyLog.i(TAG, "Change state to " + newState + " success");
        } else {
            com.easy.logger.EasyLog.w(TAG, "Change state to " + newState + " failed");
        }
        return isSuccess;
    }

    private void resetState() {
        com.easy.logger.EasyLog.i(TAG, "Reset state.");
        this.mState.set(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public org.json.JSONObject generateClientInfo(java.lang.String pinCodeOrAuthentication) throws org.json.JSONException {
        try {
            org.json.JSONObject clientInfo = new org.json.JSONObject();
            clientInfo.put("id", this.mCarId);
            clientInfo.put("name", this.mCarName);
            clientInfo.put("pinCodeOrAuthentication", pinCodeOrAuthentication);
            clientInfo.put("band", this.mWifiBandSupported);
            clientInfo.put("mac", this.mWifiDirectMacAddress);
            com.easy.logger.EasyLog.d(TAG, "Client info: " + clientInfo.toString());
            return clientInfo;
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "Generate receiver info failed.", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public org.json.JSONObject generateServerInfo(java.lang.String ssid, java.lang.String password, java.lang.String macAddress, int frequency, java.lang.String name, int connectType) throws org.json.JSONException {
        try {
            org.json.JSONObject senderInfo = new org.json.JSONObject();
            senderInfo.put("name", name);
            senderInfo.put("ssid", ssid);
            senderInfo.put("psk", password);
            senderInfo.put("mac", macAddress);
            senderInfo.put("freq", frequency);
            senderInfo.put("port", 0);
            senderInfo.put("type", connectType);
            return senderInfo;
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "Generate server info failed.", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void countDownServiceReady() {
        new java.lang.Thread(new java.lang.Runnable() { // from class: com.share.connect.ble.-$$Lambda$BluetoothLeService$KF5iOWSwSN9tqrwQHa1dbMC9-SQ
            @Override // java.lang.Runnable
            public final void run() throws java.lang.InterruptedException {
                this.f$0.lambda$countDownServiceReady$0$BluetoothLeService();
            }
        }).start();
    }

    public /* synthetic */ void lambda$countDownServiceReady$0$BluetoothLeService() throws java.lang.InterruptedException {
        try {
            java.lang.Thread.sleep(50L);
            java.util.concurrent.CountDownLatch latch = this.mBleServiceReadyLatch;
            if (latch != null) {
                latch.countDown();
            }
        } catch (java.lang.InterruptedException e) {
            com.easy.logger.EasyLog.e(TAG, "delay to count down service ready failed.", e);
        }
    }

    private class BleServiceStub extends com.share.connect.ble.IBluetoothLe.Stub {
        private androidx.collection.ArrayMap<java.lang.String, java.lang.Integer> mCache;

        private BleServiceStub() {
            this.mCache = new androidx.collection.ArrayMap<>();
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public void stopAdvertise() throws android.os.RemoteException {
            com.share.connect.ble.BluetoothLeService.this.stopAdvertising();
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public void open(java.lang.String carId, java.lang.String modelId, java.lang.String name, java.lang.String shortName, java.lang.String version, java.lang.String customData, boolean isReconnect, int rssiThreshold, java.lang.String phoneId) {
            com.share.connect.ble.BluetoothLeService.this.mCarId = carId;
            com.share.connect.ble.BluetoothLeService.this.mModelId = modelId;
            com.share.connect.ble.BluetoothLeService bluetoothLeService = com.share.connect.ble.BluetoothLeService.this;
            java.lang.String str = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            bluetoothLeService.mCarName = name == null ? com.share.connect.ShareLinkService.ACTION_INIT_SERVICE : name;
            com.share.connect.ble.BluetoothLeService bluetoothLeService2 = com.share.connect.ble.BluetoothLeService.this;
            if (shortName != null) {
                str = shortName;
            }
            bluetoothLeService2.mCarShortName = str;
            com.share.connect.ble.BluetoothLeService.this.mProtocolVersion = version;
            com.share.connect.ble.BluetoothLeService.this.mVendorCustomData = customData;
            com.share.connect.ble.BluetoothLeService.this.mIsReconnect = isReconnect;
            com.share.connect.ble.BluetoothLeService.this.mRSSIThreshold = rssiThreshold;
            com.share.connect.ble.BluetoothLeService.this.mExpectPhoneId = phoneId;
            com.share.connect.ble.BluetoothLeService.this.open();
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public void startScan() {
            com.share.connect.ble.BluetoothLeService.this.startScan();
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public void stopScan() {
            com.share.connect.ble.BluetoothLeService.this.stopScan();
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public boolean isDeviceInMatch(java.lang.String id) {
            if (com.share.connect.ble.BluetoothLeService.this.mDeviceCache != null) {
                return com.share.connect.ble.BluetoothLeService.this.mDeviceCache.containsId(id);
            }
            return false;
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public java.util.Map getDevicesSignal(int start, int length) {
            if (com.share.connect.ble.BluetoothLeService.this.mDeviceCache == null) {
                com.easy.logger.EasyLog.w(com.share.connect.ble.BluetoothLeService.TAG, "Call signal list while scanning is stopped.");
                return java.util.Collections.emptyMap();
            }
            if (start == 0 || this.mCache.isEmpty()) {
                this.mCache.clear();
                this.mCache = com.share.connect.ble.BluetoothLeService.this.mDeviceCache.getSignalMap();
            }
            if (this.mCache.size() <= start) {
                return java.util.Collections.emptyMap();
            }
            androidx.collection.ArrayMap<java.lang.String, java.lang.Integer> signals = new androidx.collection.ArrayMap<>();
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                int index = i + start;
                if (index >= this.mCache.size()) {
                    this.mCache.clear();
                    break;
                }
                signals.put((java.lang.String) this.mCache.keyAt(start + i), (java.lang.Integer) this.mCache.valueAt(start + i));
                i++;
            }
            return signals;
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public boolean connect(java.lang.String id) {
            if (com.share.connect.ble.BluetoothLeService.this.mDeviceCache != null) {
                java.lang.String mac = com.share.connect.ble.BluetoothLeService.this.mDeviceCache.getMacById(id);
                if (android.text.TextUtils.isEmpty(mac) || com.share.connect.ble.BluetoothLeService.this.mDelayer == null) {
                    com.easy.logger.EasyLog.w(com.share.connect.ble.BluetoothLeService.TAG, com.share.connect.ble.BluetoothLeService.this.mDelayer == null ? "Internal error." : "Can't find mac in scan cache.");
                    return false;
                }
                com.share.connect.ble.BluetoothLeService.this.mDelayer.connect(mac);
                return true;
            }
            com.easy.logger.EasyLog.w(com.share.connect.ble.BluetoothLeService.TAG, "Cache is null, do not connect when scan has stopped.");
            return false;
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public void disconnect() {
            if (com.share.connect.ble.BluetoothLeService.this.mDelayer != null) {
                com.share.connect.ble.BluetoothLeService.this.mDelayer.disconnect();
            }
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public void connectDone() {
            com.easy.logger.EasyLog.d(com.share.connect.ble.BluetoothLeService.TAG, "connectDone...");
            if (com.share.connect.ble.BluetoothLeService.this.mGattCallback != null) {
                com.share.connect.ble.BluetoothLeService.this.mGattCallback.connectDone();
            }
            com.share.connect.ble.BluetoothLeService.this.mGattServerCallback.connectDone();
            com.share.connect.ble.BluetoothLeService.this.setConnectTimeout(false);
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public void disconnectWithoutState() {
            com.easy.logger.EasyLog.e(com.share.connect.ble.BluetoothLeService.TAG, "TEST-ONLY METHOD INVOKED!!");
            if (com.share.connect.ble.BluetoothLeService.this.mBluetoothGatt != null) {
                com.easy.logger.EasyLog.d(com.share.connect.ble.BluetoothLeService.TAG, "disconnect gatt client");
                com.share.connect.ble.BluetoothLeService.this.mBluetoothGatt.close();
                com.share.connect.ble.BluetoothLeService.this.mBluetoothGatt = null;
            }
            if (com.share.connect.ble.BluetoothLeService.this.mBluetoothGattServer != null && !android.text.TextUtils.isEmpty(com.share.connect.ble.BluetoothLeService.this.mTargetGattClientMacAddress)) {
                com.easy.logger.EasyLog.d(com.share.connect.ble.BluetoothLeService.TAG, "cancelConnection for " + com.share.connect.ble.BluetoothLeService.this.mTargetGattClientMacAddress);
                try {
                    com.share.connect.ble.BluetoothLeService.this.mBluetoothGattServer.cancelConnection(com.share.connect.ble.BluetoothLeService.this.mBluetoothAdapter.getRemoteDevice(com.share.connect.ble.BluetoothLeService.this.mTargetGattClientMacAddress));
                } catch (java.lang.IllegalArgumentException e) {
                    com.easy.logger.EasyLog.e(com.share.connect.ble.BluetoothLeService.TAG, "cancelConnection failed because of illegal argument.", e);
                }
            }
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public void close() {
            com.share.connect.ble.BluetoothLeService.this.close();
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public void registerBluetoothLeObserver(com.share.connect.ble.BluetoothLeObserver observer) {
            com.share.connect.ble.BluetoothLeService.this.registerServiceCallback(observer);
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public void unregisterBluetoothLeObserver(com.share.connect.ble.BluetoothLeObserver observer) {
            com.share.connect.ble.BluetoothLeService.this.unregisterServiceCallback(observer);
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public void setBandSupported(int band) {
            com.share.connect.ble.BluetoothLeService.this.mWifiBandSupported = band;
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public void setP2pDeviceMac(java.lang.String macAddress) {
            if (!android.text.TextUtils.isEmpty(com.share.connect.ble.BluetoothLeService.this.mWifiDirectMacAddress) && !android.text.TextUtils.equals(com.share.connect.ble.BluetoothLeService.this.mWifiDirectMacAddress, macAddress)) {
                com.easy.logger.EasyLog.e(com.share.connect.ble.BluetoothLeService.TAG, "Warning!!!! Mac address changed from " + com.share.connect.ble.BluetoothLeService.this.mWifiDirectMacAddress + " to " + macAddress);
            }
            com.share.connect.ble.BluetoothLeService.this.mWifiDirectMacAddress = macAddress;
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public void notifyServerInfo(java.lang.String ssid, java.lang.String password, java.lang.String macAddress, int frequency, int connectType) {
            com.easy.logger.EasyLog.i(com.share.connect.ble.BluetoothLeService.TAG, "Ready to notify server info: m:" + (!macAddress.equalsIgnoreCase("02:00:00:00:00:00")) + ", f:" + frequency);
            com.share.connect.utils.DebugTools.setCheckPoint("Ble-notifyCharacteristic");
            com.share.connect.ble.BluetoothLeService bluetoothLeService = com.share.connect.ble.BluetoothLeService.this;
            byte[] info = com.share.connect.ble.BleUtils.stringToBytes(bluetoothLeService.generateServerInfo(ssid, password, macAddress, frequency, bluetoothLeService.mCarShortName, connectType).toString());
            if (info == null || com.share.connect.ble.BluetoothLeService.this.mTargetGattClientMacAddress == null) {
                com.share.connect.ble.BluetoothLeService.this.notifyFailure(6, 1);
                return;
            }
            com.share.connect.ble.BluetoothLeService.this.writeLocalCharacteristic(com.share.connect.ble.Constants.ServiceInfo.SERVER_CONNECTION_INFO_CHARACTERISTIC_UUID.getUuid(), info);
            com.share.connect.ble.BluetoothLeService.this.notifyServerAddressSent();
            connectDone();
            com.share.connect.ble.BluetoothLeService.this.changeState(1, 0);
        }

        @Override // com.share.connect.ble.IBluetoothLe
        public void allowProcessNewConnection() throws org.json.JSONException {
            com.share.connect.ble.BluetoothLeService.this.mGattServerCallback.allowProcessNewConnection();
        }
    }

    private class GattServerCallback extends android.bluetooth.BluetoothGattServerCallback {
        private static final java.lang.String TAG = "GattServerCallback";
        private com.share.connect.ble.BluetoothLeService.OnDeviceDisconnectListener mDisconnectListener;
        private boolean mIsAllowProcessNewConnection;
        private boolean mIsConnectDone;
        private boolean mIsPositive;
        private java.lang.String mListenMac;
        private java.util.List<android.util.Pair<android.bluetooth.BluetoothDevice, java.lang.String>> mPendingProcessClientInfo;
        private java.util.Map<java.lang.String, byte[]> mWriteCache;
        private java.util.Map<java.lang.String, java.util.UUID> mWriteCacheCharacteristic;

        private GattServerCallback() {
            this.mIsConnectDone = true;
            this.mIsPositive = true;
            this.mWriteCache = new androidx.collection.ArrayMap();
            this.mWriteCacheCharacteristic = new androidx.collection.ArrayMap();
            this.mPendingProcessClientInfo = new java.util.LinkedList();
            this.mIsAllowProcessNewConnection = true;
        }

        void setPositive(boolean positive) {
            com.easy.logger.EasyLog.i(TAG, "Set positive: " + positive);
            this.mIsPositive = positive;
        }

        private byte[] handleWriteRequest(android.bluetooth.BluetoothDevice device, android.bluetooth.BluetoothGattCharacteristic characteristic, boolean preparedWrite, int offset, byte[] value) {
            if (preparedWrite) {
                this.mWriteCacheCharacteristic.put(device.getAddress(), characteristic.getUuid());
                byte[] cache = this.mWriteCache.get(device.getAddress());
                if (cache == null) {
                    cache = new byte[1024];
                    this.mWriteCache.put(device.getAddress(), cache);
                }
                if (offset >= 0 && value.length + offset <= cache.length) {
                    java.lang.System.arraycopy(value, 0, cache, offset, value.length);
                    return null;
                }
                return null;
            }
            return value;
        }

        private void handleNewClientInfo(android.bluetooth.BluetoothDevice device, byte[] info) throws org.json.JSONException {
            if (this.mIsAllowProcessNewConnection || device.getAddress().equals(com.share.connect.ble.BluetoothLeService.this.mTargetGattClientMacAddress)) {
                connectStart();
                com.share.connect.ble.BluetoothLeService.this.mTargetGattClientMacAddress = device.getAddress();
                com.share.connect.ble.BluetoothLeService.this.dealClientInfo(com.share.connect.ble.BleUtils.bytesToString(info));
                return;
            }
            com.easy.logger.EasyLog.i(TAG, "There is already a phone connecting, caching client info. phone address:" + device.getAddress());
            this.mPendingProcessClientInfo.add(new android.util.Pair<>(device, com.share.connect.ble.BleUtils.bytesToString(info)));
        }

        private boolean isAllowDeviceConnect(android.bluetooth.BluetoothDevice device, byte[] info) throws org.json.JSONException {
            if (com.share.connect.ble.BluetoothLeService.this.mExpectPhoneId != null) {
                try {
                    java.lang.String clientValue = com.share.connect.ble.BleUtils.bytesToString(info);
                    org.json.JSONObject clientInfo = new org.json.JSONObject(clientValue);
                    java.lang.String phoneId = clientInfo.getString("id");
                    java.lang.String expectPhoneMacSha256 = com.share.connect.ble.CarBluetoothMacRecord.getMacInfo(com.share.connect.ble.BluetoothLeService.this.mExpectPhoneId, com.share.connect.ble.BluetoothLeService.this);
                    if (expectPhoneMacSha256 == null) {
                        com.easy.logger.EasyLog.e(TAG, "invalid expect phone id : " + com.share.connect.ble.BluetoothLeService.this.mExpectPhoneId);
                        return true;
                    }
                    java.lang.String currentPhoneMacSha256 = com.share.connect.utils.ShaUtil.sha256(device.getAddress());
                    if (!com.share.connect.ble.BluetoothLeService.this.mExpectPhoneId.equalsIgnoreCase(phoneId) && !expectPhoneMacSha256.equalsIgnoreCase(currentPhoneMacSha256)) {
                        com.easy.logger.EasyLog.w(TAG, "expect directed ble connection, but this device id " + phoneId + " is not equal expected device id " + com.share.connect.ble.BluetoothLeService.this.mExpectPhoneId);
                        com.share.connect.ble.BluetoothLeService.this.mBluetoothGattServer.cancelConnection(device);
                        return false;
                    }
                } catch (java.lang.Exception e) {
                    com.easy.logger.EasyLog.w(TAG, "Parsing client id failed.", e);
                }
            }
            return true;
        }

        public void allowProcessNewConnection() throws org.json.JSONException {
            if (!this.mPendingProcessClientInfo.isEmpty()) {
                android.util.Pair<android.bluetooth.BluetoothDevice, java.lang.String> clientInfo = this.mPendingProcessClientInfo.get(0);
                android.bluetooth.BluetoothDevice device = (android.bluetooth.BluetoothDevice) clientInfo.first;
                com.share.connect.ble.BluetoothLeService.this.mTargetGattClientMacAddress = device.getAddress();
                com.easy.logger.EasyLog.i(TAG, "process cached client info. phone address:" + device.getAddress());
                connectStart();
                com.share.connect.ble.BluetoothLeService.this.dealClientInfo((java.lang.String) clientInfo.second);
                this.mPendingProcessClientInfo.remove(0);
                return;
            }
            this.mIsAllowProcessNewConnection = true;
        }

        public void setDisconnectListener(java.lang.String listenMac, com.share.connect.ble.BluetoothLeService.OnDeviceDisconnectListener listener) {
            this.mListenMac = listenMac;
            this.mDisconnectListener = listener;
        }

        void connectDone() {
            try {
                this.mIsConnectDone = true;
                if (this.mIsPositive) {
                    android.bluetooth.BluetoothDevice targetClient = com.share.connect.ble.BluetoothLeService.this.mBluetoothAdapter.getRemoteDevice(com.share.connect.ble.BluetoothLeService.this.mTargetGattClientMacAddress);
                    com.easy.logger.EasyLog.i(TAG, "connectDone for " + com.share.connect.ble.BluetoothLeService.this.mTargetGattClientMacAddress);
                    com.share.connect.ble.BluetoothLeService.this.mBluetoothGattServer.cancelConnection(targetClient);
                }
            } catch (java.lang.IllegalArgumentException e) {
                com.easy.logger.EasyLog.w(TAG, "cancelConnection for " + com.share.connect.ble.BluetoothLeService.this.mTargetGattClientMacAddress + " failed: " + e.getMessage());
            }
        }

        private void connectStart() {
            this.mIsConnectDone = false;
            this.mIsAllowProcessNewConnection = false;
        }

        void resetState() {
            this.mPendingProcessClientInfo.clear();
            this.mIsAllowProcessNewConnection = true;
        }

        @Override // android.bluetooth.BluetoothGattServerCallback
        public void onConnectionStateChange(android.bluetooth.BluetoothDevice device, int status, int newState) {
            if (device == null) {
                com.easy.logger.EasyLog.e(TAG, "bluetooth device cannot be null.");
                return;
            }
            com.easy.logger.EasyLog.i(TAG, "onConnectionStateChange: device=" + device + ", targetMac=" + com.share.connect.ble.BluetoothLeService.this.mTargetGattClientMacAddress + ", status=" + status + ", newState=" + newState);
            if (android.text.TextUtils.equals(device.getAddress(), com.share.connect.ble.BluetoothLeService.this.mTargetGattServerMacAddress) && newState == 0) {
                com.easy.logger.EasyLog.i(TAG, "Client(self) disconnected with GATT server.");
                com.share.connect.ble.BluetoothLeService.this.mIsTargetGattServerConnected.set(false);
            }
            if (android.text.TextUtils.equals(device.getAddress(), this.mListenMac)) {
                com.easy.logger.EasyLog.e(TAG, "Listen device disconnected.");
                com.share.connect.ble.BluetoothLeService.OnDeviceDisconnectListener onDeviceDisconnectListener = this.mDisconnectListener;
                if (onDeviceDisconnectListener != null) {
                    onDeviceDisconnectListener.onDisconnect();
                }
                this.mListenMac = null;
                this.mDisconnectListener = null;
            }
            boolean isTargetDevice = android.text.TextUtils.equals(com.share.connect.ble.BluetoothLeService.this.mTargetGattClientMacAddress, device.getAddress());
            if (!this.mIsConnectDone && isTargetDevice) {
                if (status != 0 || newState == 0) {
                    connectDone();
                    resetState();
                    com.share.connect.ble.BluetoothLeService.this.notifyFailure(4, 1);
                }
            }
        }

        @Override // android.bluetooth.BluetoothGattServerCallback
        public void onServiceAdded(int status, android.bluetooth.BluetoothGattService service) {
            com.easy.logger.EasyLog.i(TAG, "onServiceAdded: " + com.share.connect.ble.Constants.getServiceMeaning(service.getUuid().toString()));
            com.share.connect.ble.BluetoothLeService.this.countDownServiceReady();
        }

        @Override // android.bluetooth.BluetoothGattServerCallback
        public void onMtuChanged(android.bluetooth.BluetoothDevice device, int mtu) {
            com.easy.logger.EasyLog.d(TAG, "onMtuChanged: device=" + device.getAddress() + ", mtu=" + mtu);
        }

        @Override // android.bluetooth.BluetoothGattServerCallback
        public void onCharacteristicWriteRequest(android.bluetooth.BluetoothDevice device, int requestId, android.bluetooth.BluetoothGattCharacteristic characteristic, boolean preparedWrite, boolean responseNeeded, int offset, byte[] value) throws org.json.JSONException {
            byte[] info;
            com.easy.logger.EasyLog.d(TAG, "onCharacteristicWriteRequest: device=" + device + ", requestId=" + requestId + ", offset=" + offset + ", preparedWrite=" + preparedWrite + ", responseNeeded=" + responseNeeded + ", characteristic={" + characteristic.getUuid() + ", " + com.share.connect.ble.BleUtils.bytes2Hex(value) + "}");
            if (com.share.connect.ble.BluetoothLeService.this.mBluetoothGattServer != null && responseNeeded) {
                com.share.connect.ble.BluetoothLeService.this.mBluetoothGattServer.sendResponse(device, requestId, 0, offset, value);
            }
            if (com.share.connect.ble.Constants.ServiceInfo.CLIENT_INFO_CHARACTERISTIC_UUID.getUuid().equals(characteristic.getUuid()) && (info = handleWriteRequest(device, characteristic, preparedWrite, offset, value)) != null && isAllowDeviceConnect(device, info)) {
                handleNewClientInfo(device, info);
            }
        }

        @Override // android.bluetooth.BluetoothGattServerCallback
        public void onExecuteWrite(android.bluetooth.BluetoothDevice device, int requestId, boolean execute) throws org.json.JSONException {
            com.easy.logger.EasyLog.d(TAG, "onExecuteWrite: device=" + device + ", requestId=" + requestId + ", execute=" + execute);
            byte[] cache = this.mWriteCache.remove(device.getAddress());
            java.util.UUID characteristicUuid = this.mWriteCacheCharacteristic.remove(device.getAddress());
            if (characteristicUuid == null) {
                com.easy.logger.EasyLog.w(TAG, "Characteristic Uuid is null.");
                return;
            }
            if (cache == null) {
                com.easy.logger.EasyLog.w(TAG, "Cache byte[] is null.");
                return;
            }
            com.easy.logger.EasyLog.d(TAG, "Cache byte: " + com.share.connect.ble.BleUtils.bytes2Hex(cache));
            if (com.share.connect.ble.BluetoothLeService.this.mBluetoothGattServer != null) {
                com.share.connect.ble.BluetoothLeService.this.mBluetoothGattServer.sendResponse(device, requestId, 0, 0, null);
            }
            if (com.share.connect.ble.Constants.ServiceInfo.CLIENT_INFO_CHARACTERISTIC_UUID.getUuid().equals(characteristicUuid)) {
                handleNewClientInfo(device, cache);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dealClientInfo(java.lang.String value) throws org.json.JSONException {
        com.easy.logger.EasyLog.i(TAG, "Client info: " + value);
        try {
            org.json.JSONObject clientInfo = new org.json.JSONObject(value);
            java.lang.String phoneId = clientInfo.getString("id");
            java.lang.String name = clientInfo.getString("name");
            java.lang.String model = clientInfo.getString("model");
            int band = clientInfo.getInt("band");
            java.lang.String mac = clientInfo.getString("mac");
            int expectConnectType = clientInfo.optInt("type", 1001);
            java.lang.String manufactures = clientInfo.optString("manufactures", null);
            int channel = clientInfo.optInt("channel", 0);
            synchronized (this.mObservers) {
                for (com.share.connect.ble.BluetoothLeObserver observer : this.mObservers) {
                    try {
                        observer.onClientInfoReceived(phoneId, name, model, band, mac, expectConnectType, manufactures, channel);
                    } catch (android.os.RemoteException e) {
                        com.easy.logger.EasyLog.e(TAG, "Observer.onClientInfoReceived(...) failed.", e);
                        notifyFailure(4, 1);
                    }
                }
            }
        } catch (java.lang.Exception e2) {
            com.easy.logger.EasyLog.e(TAG, "Parsing client info failed.", e2);
            notifyFailure(4, 1);
        }
    }

    private class GattClientCallback extends android.bluetooth.BluetoothGattCallback {
        private static final java.lang.String TAG = "GattClientCallback";
        private boolean mIsConnectDone;
        private java.util.concurrent.atomic.AtomicBoolean mIsConnected;
        private boolean mIsPositive;
        private int mRetryCount;

        private GattClientCallback() {
            this.mRetryCount = 2;
            this.mIsConnectDone = false;
            this.mIsPositive = false;
            this.mIsConnected = new java.util.concurrent.atomic.AtomicBoolean(false);
        }

        void connectDone() {
            com.easy.logger.EasyLog.d(TAG, "Connect done.");
            this.mIsConnectDone = true;
            if (this.mIsPositive && com.share.connect.ble.BluetoothLeService.this.mBluetoothGatt != null) {
                com.share.connect.ble.BluetoothLeService.this.mBluetoothGatt.close();
            }
        }

        void setPositive(boolean positive) {
            com.easy.logger.EasyLog.i(TAG, "Set positive: " + positive);
            this.mIsPositive = positive;
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onConnectionStateChange(android.bluetooth.BluetoothGatt gatt, int status, int newState) {
            int i;
            com.easy.logger.EasyLog.i(TAG, "onConnectionStateChange: isConnectDone=" + this.mIsConnectDone + ", device=" + gatt.getDevice() + ", targetDevice=" + com.share.connect.ble.BluetoothLeService.this.mTargetGattServerMacAddress + ", status=" + status + ", newState=" + newState);
            boolean isTargetDevice = android.text.TextUtils.equals(com.share.connect.ble.BluetoothLeService.this.mTargetGattServerMacAddress, java.util.Objects.toString(gatt.getDevice()));
            if (status != 0) {
                com.easy.logger.EasyLog.w(TAG, "Gatt client status: " + status);
                if (!this.mIsConnectDone && isTargetDevice) {
                    if (status != 133 || (i = this.mRetryCount) <= 0) {
                        com.share.connect.ble.BluetoothLeService.this.notifyFailure(3, 1);
                    } else {
                        this.mRetryCount = i - 1;
                        com.easy.logger.EasyLog.w(TAG, "Gatt reconnect...");
                        gatt.close();
                        if (com.share.connect.ble.BluetoothLeService.this.mMainHandler != null) {
                            com.share.connect.ble.BluetoothLeService.this.mMainHandler.postDelayed(new java.lang.Runnable() { // from class: com.share.connect.ble.BluetoothLeService.GattClientCallback.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        android.bluetooth.BluetoothDevice device = com.share.connect.ble.BluetoothLeService.this.mBluetoothAdapter.getRemoteDevice(com.share.connect.ble.BluetoothLeService.this.mTargetGattServerMacAddress);
                                        com.share.connect.ble.BluetoothLeService.this.mBluetoothGatt = device.connectGatt(com.share.connect.ble.BluetoothLeService.this, false, com.share.connect.ble.BluetoothLeService.this.mGattCallback);
                                    } catch (java.lang.IllegalArgumentException e) {
                                        com.easy.logger.EasyLog.e(com.share.connect.ble.BluetoothLeService.GattClientCallback.TAG, "Reconnect failed because of illegal argument.", e);
                                        com.share.connect.ble.BluetoothLeService.this.notifyFailure(3, 1);
                                    }
                                }
                            }, 300L);
                        } else {
                            com.easy.logger.EasyLog.w(TAG, "Handler is null, cancel reconnect.");
                            com.share.connect.ble.BluetoothLeService.this.notifyFailure(3, 1);
                        }
                    }
                } else {
                    gatt.close();
                }
                if (status == 257) {
                    com.easy.logger.EasyLog.e(TAG, "Receives GATT_FAILURE !!");
                    if (com.share.connect.BuildConfig.DEBUG) {
                        throw new java.lang.RuntimeException("Receives GATT_FAILURE, Keeps the logs please.");
                    }
                    return;
                }
                return;
            }
            if (newState == 0) {
                com.easy.logger.EasyLog.w(TAG, "Gatt disconnected");
                if (!this.mIsConnectDone && isTargetDevice) {
                    com.share.connect.ble.BluetoothLeService.this.disconnect();
                    return;
                } else {
                    gatt.close();
                    return;
                }
            }
            if (newState == 2 && !this.mIsConnectDone && isTargetDevice) {
                com.share.connect.ble.BluetoothLeService.this.mIsTargetGattServerConnected.set(true);
                if (!this.mIsConnected.compareAndSet(false, true)) {
                    com.easy.logger.EasyLog.w(TAG, "Twice in onConnectionStateChange, ignored.");
                    return;
                }
                com.share.connect.utils.DebugTools.check("Ble-connect");
                com.share.connect.utils.DebugTools.setCheckPoint("Ble-discoverServices");
                boolean requestMtuAction = gatt.requestMtu(512);
                if (!requestMtuAction) {
                    discoverServices(gatt);
                }
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onMtuChanged(android.bluetooth.BluetoothGatt gatt, int mtu, int status) {
            com.easy.logger.EasyLog.d(TAG, "onMtuChanged: mtu=" + mtu + ", status=" + status);
            com.easy.logger.EasyLog.d(TAG, "Connected, Trying discoverService...");
            discoverServices(gatt);
        }

        private void discoverServices(android.bluetooth.BluetoothGatt gatt) {
            boolean discoverServiceAction = gatt.discoverServices();
            if (discoverServiceAction) {
                com.easy.logger.EasyLog.d(TAG, "Discover service action success.");
            } else {
                com.easy.logger.EasyLog.e(TAG, "Discover service action failed.");
                com.share.connect.ble.BluetoothLeService.this.notifyFailure(3, 1);
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onServicesDiscovered(android.bluetooth.BluetoothGatt gatt, int status) {
            com.easy.logger.EasyLog.d(TAG, "onServicesDiscovered: connectDone=" + this.mIsConnectDone + ", device=" + gatt.getDevice() + ", targetDevice=" + com.share.connect.ble.BluetoothLeService.this.mTargetGattServerMacAddress + ", status=" + status);
            boolean isTargetDevice = android.text.TextUtils.equals(com.share.connect.ble.BluetoothLeService.this.mTargetGattServerMacAddress, java.util.Objects.toString(gatt.getDevice()));
            if (status != 0) {
                com.easy.logger.EasyLog.w(TAG, "ServicesDiscover failed with status: " + status);
                if (!this.mIsConnectDone && isTargetDevice) {
                    com.share.connect.ble.BluetoothLeService.this.notifyFailure(3, 1);
                    return;
                } else {
                    gatt.close();
                    return;
                }
            }
            if (!this.mIsConnectDone && isTargetDevice) {
                com.easy.logger.EasyLog.d(TAG, "Connected and services discovered ! Hooyaaah!");
                com.share.connect.utils.DebugTools.check("Ble-discoverServices");
                if (com.share.connect.BuildConfig.DEBUG) {
                    com.share.connect.ble.BleUtils.printBluetoothGattServices(gatt.getServices(), TAG);
                }
                com.share.connect.utils.DebugTools.setCheckPoint("Ble-writeCharacteristics");
                if (gatt.getService(com.share.connect.ble.Constants.ServiceInfo.SHARE_SERVICE_UUID.getUuid()) != null) {
                    java.lang.String pin = java.util.UUID.randomUUID().toString().substring(0, 6);
                    boolean writeClientInfo = com.share.connect.ble.BluetoothLeService.this.writeCharacteristic(com.share.connect.ble.Constants.ServiceInfo.CLIENT_INFO_CHARACTERISTIC_UUID.getUuid(), com.share.connect.ble.BleUtils.stringToBytes(com.share.connect.ble.BluetoothLeService.this.generateClientInfo(pin).toString()));
                    if (writeClientInfo) {
                        com.share.connect.ble.BluetoothLeService.this.subscribeCharacteristic(com.share.connect.ble.Constants.ServiceInfo.SERVER_CONNECTION_INFO_CHARACTERISTIC_UUID.getUuid());
                        com.share.connect.ble.BluetoothLeService.this.setConnectTimeout(false);
                        synchronized (com.share.connect.ble.BluetoothLeService.this.mObservers) {
                            for (com.share.connect.ble.BluetoothLeObserver observer : com.share.connect.ble.BluetoothLeService.this.mObservers) {
                                try {
                                    observer.onPinAvailable(pin);
                                } catch (android.os.RemoteException e) {
                                    com.easy.logger.EasyLog.e(TAG, "Error when invoke onPinAvailable.", e);
                                }
                            }
                        }
                        return;
                    }
                    com.share.connect.ble.BluetoothLeService.this.notifyFailure(6, 1);
                }
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicChanged(android.bluetooth.BluetoothGatt gatt, android.bluetooth.BluetoothGattCharacteristic characteristic) throws org.json.JSONException {
            com.easy.logger.EasyLog.d(TAG, "onCharacteristicChanged: connectDone=" + this.mIsConnectDone + ", device=" + gatt.getDevice() + ", targetDevice=" + com.share.connect.ble.BluetoothLeService.this.mTargetGattServerMacAddress + ", characteristic=" + com.share.connect.ble.Constants.getCharacteristicMeaning(characteristic.getUuid().toString()) + ", value=" + com.share.connect.ble.BleUtils.bytes2Hex(characteristic.getValue()));
            boolean isTargetDevice = android.text.TextUtils.equals(com.share.connect.ble.BluetoothLeService.this.mTargetGattServerMacAddress, java.util.Objects.toString(gatt.getDevice()));
            if (!this.mIsConnectDone && isTargetDevice && com.share.connect.ble.Constants.ServiceInfo.SERVER_CONNECTION_INFO_CHARACTERISTIC_UUID.getUuid().equals(characteristic.getUuid())) {
                java.lang.String value = com.share.connect.ble.BleUtils.bytesToString(com.share.connect.ble.BleUtils.trimBytes(characteristic.getValue()));
                com.share.connect.ble.BluetoothLeService.this.dealServerInfo(value);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dealServerInfo(java.lang.String value) throws org.json.JSONException {
        try {
            org.json.JSONObject serverInfo = new org.json.JSONObject(value);
            java.lang.String ssid = serverInfo.getString("ssid");
            java.lang.String passphrase = serverInfo.getString("psk");
            java.lang.String mac = serverInfo.getString("mac");
            int frequency = serverInfo.getInt("freq");
            synchronized (this.mObservers) {
                for (com.share.connect.ble.BluetoothLeObserver observer : this.mObservers) {
                    try {
                        observer.onServerInfoReceived(ssid, passphrase, mac, frequency);
                    } catch (android.os.RemoteException e) {
                        com.easy.logger.EasyLog.e(TAG, "Observer.onServerInfoReceived(...) failed.", e);
                        notifyFailure(3, 1);
                    }
                }
            }
        } catch (java.lang.Exception e2) {
            com.easy.logger.EasyLog.e(TAG, "Parsing server info failed.", e2);
            notifyFailure(3, 1);
        }
    }

    @androidx.annotation.WorkerThread
    private class BleConnectDelayer extends android.os.Handler {
        private static final int CONNECT = 1;
        private static final int DELAY_TIME = 200;
        private static final int DISCONNECT = 2;
        private static final java.lang.String TAG = "BLEService-Delayer";

        BleConnectDelayer(android.os.Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(android.os.Message msg) throws java.lang.InterruptedException {
            final java.util.concurrent.CountDownLatch latch = new java.util.concurrent.CountDownLatch(1);
            int i = msg.what;
            if (i != 1) {
                if (i == 2) {
                    if (com.share.connect.ble.BluetoothLeService.this.mMainHandler != null) {
                        com.share.connect.ble.BluetoothLeService.this.mMainHandler.post(new java.lang.Runnable() { // from class: com.share.connect.ble.BluetoothLeService.BleConnectDelayer.2
                            @Override // java.lang.Runnable
                            public void run() {
                                com.share.connect.ble.BluetoothLeService.this.disconnect();
                                latch.countDown();
                            }
                        });
                    }
                    try {
                        latch.await();
                        java.lang.Thread.sleep(200L);
                        return;
                    } catch (java.lang.Exception e) {
                        return;
                    }
                }
                com.easy.logger.EasyLog.d(TAG, "Unable handle msg.what=" + msg.what);
                return;
            }
            final java.lang.String address = (java.lang.String) msg.obj;
            if (com.share.connect.ble.BluetoothLeService.this.mMainHandler != null) {
                com.share.connect.ble.BluetoothLeService.this.mMainHandler.post(new java.lang.Runnable() { // from class: com.share.connect.ble.BluetoothLeService.BleConnectDelayer.1
                    @Override // java.lang.Runnable
                    public void run() {
                        com.share.connect.ble.BluetoothLeService.this.connect(address);
                        latch.countDown();
                    }
                });
            } else {
                com.easy.logger.EasyLog.w(TAG, "Receive connect message but handler is null.");
                com.share.connect.ble.BluetoothLeService.this.notifyFailure(3, 1);
            }
            try {
                latch.await();
                java.lang.Thread.sleep(200L);
            } catch (java.lang.Exception e2) {
            }
        }

        public synchronized void connect(java.lang.String address) {
            com.easy.logger.EasyLog.d(TAG, "Post connectMsg");
            android.os.Message connectMsg = obtainMessage();
            connectMsg.what = 1;
            connectMsg.obj = address;
            sendMessage(connectMsg);
        }

        public synchronized void disconnect() {
            com.easy.logger.EasyLog.d(TAG, "Post disconnectMsg");
            android.os.Message disconnectMsg = obtainMessage();
            disconnectMsg.what = 2;
            sendMessage(disconnectMsg);
        }
    }
}
