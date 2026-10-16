package com.ucar.vehiclesdk.connect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class UCarConnectProxy {
    public static final int CAR_ID_SIZE = 6;
    public static final int CUSTOM_FIELD_SIZE = 2;
    public static final java.lang.String DEFAULT_CUSTOM_DATA = "0000";
    private static final int PIN_CODE_LENGTH = 6;
    public static final int REFRESH_ADVERTISE_CYCLE_TIME = 120000;
    private static final java.lang.String TAG = "UCarConnectProxy";
    private int mBleRSSIThreshold;
    private com.ucar.vehiclesdk.connect.IConnectCallback mCallback;
    private java.lang.String mCarDeviceId;
    private java.lang.String mCarModelId;
    private java.lang.String mCarName;
    private java.lang.String mCarShortName;
    private android.content.Context mContext;
    private com.ucar.vehiclesdk.MDevice mMDevice;
    private java.lang.String mPinCode;
    private java.util.Timer mRefreshAdvertiseTimer;
    private java.lang.String mScreenInfo;
    private com.share.connect.IShareLinkManager mShareLinkManager;
    private int mSupportWorkModes;
    private com.ucar.vehiclesdk.UCarConfig mUCarConfig;
    private java.lang.String mVendorData;
    private boolean mIsServiceBound = false;
    private int mWirelessConnectType = 0;
    private volatile boolean mIsStoppedAdvertise = true;
    private android.content.ServiceConnection mShareLinkConnection = new android.content.ServiceConnection() { // from class: com.ucar.vehiclesdk.connect.UCarConnectProxy.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(android.content.ComponentName name, android.os.IBinder service) {
            com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.connect.UCarConnectProxy.TAG, "share link service connected.");
            com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mShareLinkManager = com.share.connect.IShareLinkManager.Stub.asInterface(service);
            try {
                if (!com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mIsServiceBound) {
                    com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mShareLinkManager.registerLinkObserver(com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mShareLinkObserver);
                    com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mIsServiceBound = true;
                }
                if (com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mCallback != null) {
                    com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.connect.UCarConnectProxy.TAG, "notify share link service connected");
                    com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mCallback.onShareLinkServiceConnected();
                }
            } catch (android.os.RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(android.content.ComponentName name) {
            com.easy.logger.EasyLog.w(com.ucar.vehiclesdk.connect.UCarConnectProxy.TAG, "share link service disconnected.");
            com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mIsServiceBound = false;
            if (com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mShareLinkManager != null) {
                if (com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mCallback != null) {
                    com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.connect.UCarConnectProxy.TAG, "notify share link service disconnected");
                    com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mCallback.onShareLinkServiceDisconnected();
                }
                try {
                    com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mShareLinkManager.unregisterLinkObserver(com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mShareLinkObserver);
                } catch (android.os.RemoteException e) {
                    e.printStackTrace();
                }
            }
        }
    };
    private com.share.connect.ShareLinkObserver.Stub mShareLinkObserver = new com.share.connect.ShareLinkObserver.Stub() { // from class: com.ucar.vehiclesdk.connect.UCarConnectProxy.2
        @Override // com.share.connect.ShareLinkObserver
        public void onOpenResult(boolean isSuccess) throws android.os.RemoteException {
            if (!isSuccess) {
                com.ucar.vehiclesdk.connect.UCarConnectProxy.this.handleConnectFailed(1);
            }
        }

        @Override // com.share.connect.ShareLinkObserver
        public void onScanResult(boolean isSuccess) throws android.os.RemoteException {
        }

        @Override // com.share.connect.ShareLinkObserver
        public void onDeviceDiscover(boolean isMatch, com.share.connect.Device device) throws android.os.RemoteException {
        }

        @Override // com.share.connect.ShareLinkObserver
        public void receivedClientInfo(java.lang.String deviceId, java.lang.String model, java.lang.String manufacturers) throws android.os.RemoteException {
            com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.connect.UCarConnectProxy.TAG, "received client info from: " + model);
            com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mMDevice = new com.ucar.vehiclesdk.MDevice();
            com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mMDevice.setId(deviceId);
            com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mMDevice.setModel(model);
            com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mMDevice.setManufacturers(manufacturers);
            if (com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mCallback != null) {
                com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mCallback.onReceivedDeviceId(deviceId);
            }
        }

        @Override // com.share.connect.ShareLinkObserver
        public void onConnected() throws android.os.RemoteException {
            if (com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mCallback != null) {
                com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mCallback.onConnected();
            }
        }

        @Override // com.share.connect.ShareLinkObserver
        public void receivedClientAddress(java.lang.String clientP2pAddress, int selectedWorkMode) throws android.os.RemoteException {
            com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mMDevice.setAddress(clientP2pAddress);
            com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mMDevice.setSelectedWorkMode(selectedWorkMode);
            com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.connect.UCarConnectProxy.TAG, "receivedClientAddress");
            if (com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mCallback != null) {
                com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mCallback.onReceivedClientAddress(com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mMDevice.getId(), clientP2pAddress);
            }
            if (com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mShareLinkManager != null) {
                com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mShareLinkManager.stopAdvertise();
            }
        }

        @Override // com.share.connect.ShareLinkObserver
        public void receivedClientHello(java.lang.String clientId, java.lang.String clientModel, java.lang.String connectionType, java.lang.String productName, int protocolVersion) throws android.os.RemoteException {
            com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mMDevice.setId(clientId);
            com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mMDevice.setProductName(productName);
            com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mMDevice.setProductIconName(productName);
            com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mMDevice.setProductIcon(com.ucar.vehiclesdk.util.BitmapUtil.decodeResource(com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mContext, com.ucar.sdk.R.drawable.ucar));
            com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mMDevice.setModel(clientModel);
            com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mMDevice.setProtocolVersion(protocolVersion);
            com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.connect.UCarConnectProxy.TAG, "receivedClientHello connectionType = " + connectionType);
            if (connectionType.equalsIgnoreCase(com.share.connect.ConnectState.CONN_TYPE_USB)) {
                com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mMDevice.setConnectType(2);
            } else if (connectionType.equalsIgnoreCase(com.share.connect.ConnectState.CONN_TYPE_WIFI_P2P)) {
                com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mMDevice.setConnectType(1);
            } else if (connectionType.equalsIgnoreCase(com.share.connect.ConnectState.CONN_TYPE_WIFI_AP)) {
                com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mMDevice.setConnectType(3);
            }
            if (com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mCallback != null) {
                com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mCallback.onReceivedDeviceId(clientId);
            }
        }

        @Override // com.share.connect.ShareLinkObserver
        public void onAuthenticationOk() throws android.os.RemoteException {
            if (com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mCallback != null) {
                com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mCallback.onAuthenticationOk(com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mMDevice.getId());
            }
        }

        @Override // com.share.connect.ShareLinkObserver
        public void onReconfigureWifi(com.share.connect.WifiOwnerConfig config) throws android.os.RemoteException {
            if (com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mCallback != null) {
                com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mCallback.onReconfigureWifi(config);
            }
        }

        @Override // com.share.connect.ShareLinkObserver
        public void onDisconnected(boolean isUserCloseWifi) throws android.os.RemoteException {
            com.easy.logger.EasyLog.i(com.ucar.vehiclesdk.connect.UCarConnectProxy.TAG, "onDisconnected");
            if (com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mCallback != null) {
                com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mCallback.onDisconnected(com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mMDevice.getId(), isUserCloseWifi);
            }
        }

        @Override // com.share.connect.ShareLinkObserver
        public void onConnectFailed(int reason) throws android.os.RemoteException {
            com.ucar.vehiclesdk.connect.UCarConnectProxy.this.handleConnectFailed(reason);
        }

        @Override // com.share.connect.ShareLinkObserver
        public void onProgress(int step) {
            com.ucar.vehiclesdk.connect.UCarConnectProxy.this.notifyProgress(step);
        }

        @Override // com.share.connect.ShareLinkObserver
        public void onUserInterventionNeeded(boolean isTimeout) {
            com.ucar.vehiclesdk.connect.UCarConnectProxy.this.notifyUserInterventionNeeded(isTimeout);
        }

        @Override // com.share.connect.ShareLinkObserver
        public int onSelectWorkMode(int supportedWorkModes) {
            return com.ucar.vehiclesdk.connect.UCarConnectProxy.this.notifySelectWorkMode(supportedWorkModes);
        }
    };

    public UCarConnectProxy(@androidx.annotation.NonNull android.content.Context context, @androidx.annotation.NonNull com.ucar.vehiclesdk.UCarConfig uCarConfig) {
        this.mContext = context;
        this.mUCarConfig = uCarConfig;
    }

    public boolean startConnect(byte[] carDeviceId, byte[] vendorCustomField, int bleRSSIThreshold, int supportWorkModes, java.lang.String screenInfo) {
        if (!initDeviceInfo(carDeviceId, vendorCustomField)) {
            return false;
        }
        this.mBleRSSIThreshold = bleRSSIThreshold;
        this.mSupportWorkModes = supportWorkModes;
        this.mScreenInfo = screenInfo;
        return bindConnectService();
    }

    private void readCarId(byte[] carDeviceId) {
        this.mCarDeviceId = com.google.common.io.BaseEncoding.base16().lowerCase().encode(carDeviceId);
        com.easy.logger.EasyLog.i(TAG, "get car id: " + this.mCarDeviceId);
    }

    private void readCarModel() throws java.io.IOException {
        com.share.connect.Device ccd = new com.share.connect.utils.CarVerifier(this.mContext, this.mUCarConfig.getCcdFilePath()).getDevice();
        if (ccd == null) {
            ccd = com.share.connect.Device.UNKNOWN_CAR;
        }
        this.mCarModelId = (ccd.getVid() + ccd.getPid()).toLowerCase();
    }

    private void readCarName() throws java.io.IOException {
        com.share.connect.Device ccd = new com.share.connect.utils.CarVerifier(this.mContext, this.mUCarConfig.getCcdFilePath()).getDevice();
        if (ccd == null) {
            ccd = com.share.connect.Device.UNKNOWN_CAR;
        }
        this.mCarName = ccd.getPName();
        this.mCarShortName = ccd.getShortName();
    }

    private void readVendorData(byte[] vendorCustomField) {
        if (vendorCustomField == null || vendorCustomField.length != 2) {
            com.easy.logger.EasyLog.w(TAG, "Invalid custom Data.");
            this.mVendorData = DEFAULT_CUSTOM_DATA;
        } else {
            this.mVendorData = com.google.common.io.BaseEncoding.base16().lowerCase().encode(vendorCustomField);
        }
        com.easy.logger.EasyLog.i(TAG, "get Custom Data: " + this.mVendorData);
    }

    private boolean initDeviceInfo(byte[] carDeviceId, byte[] vendorCustomField) throws java.io.IOException {
        if (carDeviceId == null || carDeviceId.length != 6) {
            com.easy.logger.EasyLog.e(TAG, "Invalid car id");
            return false;
        }
        readCarId(carDeviceId);
        readCarModel();
        readCarName();
        readVendorData(vendorCustomField);
        this.mMDevice = new com.ucar.vehiclesdk.MDevice();
        return true;
    }

    public void registerCallback(com.ucar.vehiclesdk.connect.IConnectCallback connectCallback) {
        this.mCallback = connectCallback;
    }

    public void unregisterCallback(com.ucar.vehiclesdk.connect.IConnectCallback connectCallback) {
        if (this.mCallback == connectCallback) {
            this.mCallback = null;
        }
    }

    private boolean bindConnectService() {
        com.easy.logger.EasyLog.i(TAG, "bind connect service");
        android.content.Intent intent = new android.content.Intent(this.mContext, (java.lang.Class<?>) com.share.connect.ShareLinkService.class);
        try {
            intent.setAction(com.share.connect.ShareLinkService.ACTION_INIT_SERVICE);
            intent.putExtra(com.share.connect.ShareLinkService.EXTRA_KEY_CAR_ID, this.mCarDeviceId);
            intent.putExtra(com.share.connect.ShareLinkService.EXTRA_KEY_MODEL_ID, this.mCarModelId);
            intent.putExtra(com.share.connect.ShareLinkService.EXTRA_KEY_CAR_NAME, this.mCarName);
            intent.putExtra(com.share.connect.ShareLinkService.EXTRA_KEY_CAR_SHORT_NAME, this.mCarShortName);
            intent.putExtra(com.share.connect.ShareLinkService.EXTRA_KEY_PROTOCOL_VERSION, "1.5");
            intent.putExtra(com.share.connect.ShareLinkService.EXTRA_KEY_CAR_VENDOR_CUSTOM_DATA, this.mVendorData);
            intent.putExtra(com.share.connect.ShareLinkService.EXTRA_KEY_BLE_RSSI_THRESHOLD, this.mBleRSSIThreshold);
            intent.putExtra(com.share.connect.ShareLinkService.EXTRA_KEY_SUPPORT_WORK_MODES, this.mSupportWorkModes);
            intent.putExtra(com.share.connect.ShareLinkService.EXTRA_KEY_SCREEN_INFO, this.mScreenInfo);
            intent.setPackage(this.mContext.getPackageName());
            this.mContext.startService(intent);
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "start connect service error.", e);
        }
        if (this.mIsServiceBound) {
            return true;
        }
        try {
            this.mContext.bindService(intent, this.mShareLinkConnection, 1);
            return true;
        } catch (java.lang.Exception e2) {
            com.easy.logger.EasyLog.e(TAG, "bind connect service error.", e2);
            return false;
        }
    }

    public boolean startAdvertise(boolean isReconnect, java.lang.String phoneId, com.ucar.vehiclesdk.UCarConfig carConfig) {
        if (this.mShareLinkManager == null) {
            com.easy.logger.EasyLog.e(TAG, "start advertise failed, mShareLinkManager is null");
            return false;
        }
        com.easy.logger.EasyLog.d(TAG, "start advertise is reconnect:" + isReconnect);
        if (!this.mIsStoppedAdvertise) {
            com.easy.logger.EasyLog.w(TAG, "already in advertised, need to stop first");
            stopAdvertise();
        }
        com.easy.logger.EasyLog.d(TAG, "start advertise running. sdk version is v1.5.3-202401092110-支持方控");
        startPeriodicGeneratePinCode();
        boolean isSupportAp = carConfig.isSupportSoftAP();
        boolean isSupportP2p = carConfig.isSupportP2P();
        boolean isSupportRealWifiAddress = carConfig.isSupportRealWifiAddress();
        if (isSupportP2p && isSupportAp) {
            this.mWirelessConnectType = com.share.connect.ConnectState.CONN_WIFI_BOTH;
        } else if (isSupportP2p) {
            this.mWirelessConnectType = 1001;
        } else if (isSupportAp) {
            this.mWirelessConnectType = 1002;
        }
        try {
            this.mShareLinkManager.open(isReconnect, this.mWirelessConnectType, carConfig.getAllowed5gChannels(), isSupportRealWifiAddress, carConfig.getWifiSsid(), carConfig.getWifiPassword(), carConfig.isApStaCoexist(), carConfig.isReconfigureWifi(), phoneId);
            this.mIsStoppedAdvertise = false;
            return true;
        } catch (android.os.RemoteException e) {
            handleConnectFailed(7);
            com.easy.logger.EasyLog.e(TAG, "startAdvertise failed", e);
            return false;
        }
    }

    public boolean stopAdvertise() {
        if (this.mShareLinkManager == null) {
            com.easy.logger.EasyLog.e(TAG, "stopAdvertise failed, mShareLinkManager is null");
            return false;
        }
        com.easy.logger.EasyLog.d(TAG, "stopAdvertise");
        stopPeriodicGeneratePinCode();
        try {
            this.mShareLinkManager.stopAdvertise();
            this.mIsStoppedAdvertise = true;
            return true;
        } catch (android.os.RemoteException e) {
            com.easy.logger.EasyLog.e(TAG, "stopAdvertise failed", e);
            return false;
        }
    }

    public void enableUsbDeviceScanning(boolean enable) {
        com.share.connect.IShareLinkManager iShareLinkManager = this.mShareLinkManager;
        if (iShareLinkManager != null) {
            try {
                iShareLinkManager.enableUsbDeviceScanning(enable);
            } catch (android.os.RemoteException e) {
                com.easy.logger.EasyLog.e(TAG, "enableUsbDeviceScanning failed", e);
            }
        }
    }

    private void stopPeriodicGeneratePinCode() {
        java.util.Timer timer = this.mRefreshAdvertiseTimer;
        if (timer != null) {
            timer.cancel();
            this.mRefreshAdvertiseTimer = null;
        }
    }

    private void startPeriodicGeneratePinCode() {
        stopPeriodicGeneratePinCode();
        java.util.Timer timer = new java.util.Timer();
        this.mRefreshAdvertiseTimer = timer;
        timer.schedule(new java.util.TimerTask() { // from class: com.ucar.vehiclesdk.connect.UCarConnectProxy.3
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mPinCode = com.share.connect.utils.RandomCodeGenerator.generatePinCode(6);
                try {
                    com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mShareLinkManager.updatePinCode(com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mPinCode);
                    if (com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mCallback != null && com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mCarName != null) {
                        com.easy.logger.EasyLog.i(com.ucar.vehiclesdk.connect.UCarConnectProxy.TAG, "notify pin code to car app");
                        com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mCallback.onPinCode(com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mPinCode, com.ucar.vehiclesdk.connect.UCarConnectProxy.this.mCarName);
                    }
                } catch (android.os.RemoteException e) {
                    com.ucar.vehiclesdk.connect.UCarConnectProxy.this.handleConnectFailed(7);
                    com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.connect.UCarConnectProxy.TAG, "updatePinCode failed", e);
                }
            }
        }, 0L, 120000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleConnectFailed(int reason) {
        com.easy.logger.EasyLog.i(TAG, "handleConnectFailed, reason: " + reason);
        switch (reason) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 8:
                notifyConnectFailed(com.ucar.vehiclesdk.UCarConnectState.ErrorCode.ERROR_WIRELESS_CONNECT_FAILED);
                break;
            case 5:
                notifyConnectFailed(com.ucar.vehiclesdk.UCarConnectState.ErrorCode.ERROR_USB_CONNECT_FAILED);
                break;
            case 6:
            case 7:
                notifyConnectFailed(com.ucar.vehiclesdk.UCarConnectState.ErrorCode.ERROR_CONNECT_INNER_FAILED);
                break;
        }
    }

    private void notifyConnectFailed(int errorCode) {
        com.ucar.vehiclesdk.connect.IConnectCallback iConnectCallback = this.mCallback;
        if (iConnectCallback != null) {
            iConnectCallback.onConnectFailed(this.mMDevice.getId(), errorCode);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyProgress(int step) {
        com.ucar.vehiclesdk.connect.IConnectCallback iConnectCallback = this.mCallback;
        if (iConnectCallback != null) {
            iConnectCallback.onProgress(this.mMDevice.getId(), step);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyUserInterventionNeeded(boolean isTimeout) {
        com.ucar.vehiclesdk.connect.IConnectCallback iConnectCallback = this.mCallback;
        if (iConnectCallback != null) {
            iConnectCallback.onUserInterventionNeeded(isTimeout);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int notifySelectWorkMode(int supportedWorkModes) {
        com.ucar.vehiclesdk.connect.IConnectCallback iConnectCallback = this.mCallback;
        if (iConnectCallback != null) {
            return iConnectCallback.onSelectWorkMode(supportedWorkModes);
        }
        return com.ucar.vehiclesdk.UCarCommon.WorkMode.NORMAL_CAST.toInt();
    }

    public void disconnectService() {
        if (this.mIsServiceBound) {
            try {
                this.mContext.unbindService(this.mShareLinkConnection);
                this.mShareLinkConnection = null;
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(TAG, "disconnectService Exception", e);
            }
        }
    }

    public void disconnect() {
        com.share.connect.IShareLinkManager iShareLinkManager = this.mShareLinkManager;
        if (iShareLinkManager != null) {
            try {
                iShareLinkManager.disconnect();
            } catch (android.os.RemoteException e) {
                com.easy.logger.EasyLog.e(TAG, "disconnect Exception", e);
            }
        }
    }

    public void close() {
        com.share.connect.IShareLinkManager iShareLinkManager = this.mShareLinkManager;
        if (iShareLinkManager != null) {
            try {
                iShareLinkManager.close();
            } catch (android.os.RemoteException e) {
                com.easy.logger.EasyLog.e(TAG, "close RemoteException", e);
            }
        }
    }

    public com.ucar.vehiclesdk.MDevice getMDevice(java.lang.String deviceID) {
        com.easy.logger.EasyLog.d(TAG, "getMDevice, mMDevice: " + this.mMDevice);
        return this.mMDevice;
    }

    public java.lang.String getDeviceId() {
        return this.mCarDeviceId;
    }

    public void updateDayOrNightMode(int mode) {
        com.share.connect.IShareLinkManager iShareLinkManager = this.mShareLinkManager;
        if (iShareLinkManager != null) {
            try {
                iShareLinkManager.updateDayOrNightMode(mode);
            } catch (android.os.RemoteException e) {
                com.easy.logger.EasyLog.e(TAG, "updateDayOrNightMode RemoteException", e);
            }
        }
    }
}
