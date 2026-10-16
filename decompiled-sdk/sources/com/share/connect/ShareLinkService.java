package com.share.connect;

@com.android.tools.r8.annotations.SynthesizedClassMap({com.share.connect.$$Lambda$ShareLinkService$IWyafxPBKWUnOf_PKxReTtG_0.class, com.share.connect.$$Lambda$ShareLinkService$UEmw4pD8tyqgAOnPkIWQPsLUOE.class, com.share.connect.$$Lambda$ShareLinkService$kPCs2qK9jGKFTXPSYwHOtTYexLM.class})
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class ShareLinkService extends android.app.Service {
    public static final java.lang.String ACTION_INIT_SERVICE = "";
    private static final int AUTH_TIMEOUT = 20000;
    private static final int DEFAULT_ADVERTISING_RSSI_THRESHOLD = -60;
    private static final java.lang.String DEFAULT_DEVICE_ID = "-1";
    public static final java.lang.String EXTRA_KEY_BLE_RSSI_THRESHOLD = "ble_rssi_threshold";
    public static final java.lang.String EXTRA_KEY_CAR_ID = "car_id";
    public static final java.lang.String EXTRA_KEY_CAR_NAME = "car_name";
    public static final java.lang.String EXTRA_KEY_CAR_SHORT_NAME = "car_short_name";
    public static final java.lang.String EXTRA_KEY_CAR_VENDOR_CUSTOM_DATA = "car_vendor_custom_data";
    public static final java.lang.String EXTRA_KEY_MODEL_ID = "mod_id";
    public static final java.lang.String EXTRA_KEY_PROTOCOL_VERSION = "protocol_version";
    public static final java.lang.String EXTRA_KEY_SCREEN_INFO = "screen_info";
    public static final java.lang.String EXTRA_KEY_SUPPORT_WORK_MODES = "support_work_modes";
    private static final int OPEN_TIMEOUT = 10000;
    private static final java.lang.String OPPO_CUSTOMIZED_PREFIX = "OPPO ";
    private static final java.lang.String OPPO_MANUFACTURERS = "oppo";
    private static final java.lang.String TAG = "ShareLink";
    private static final int USB_PIN_CODE_LEN = 6;
    private static final int USER_CONFIRM_TIMEOUT = 15000;
    private static final java.lang.String WIFI_DEFAULT_MAC_ADDRESS = "02:00:00:00:00:00";
    private int mActualConnectType;
    private com.share.connect.security.UCarAuthService mAuthService;
    private int mBleRSSIThreshold;
    private com.share.connect.ble.IBluetoothLe mBluetoothLe;
    private java.lang.String mCarId;
    private java.lang.String mCarName;
    private java.lang.String mCarShortName;
    private int mDayOrNightMode;
    private java.lang.String mExpectPhoneId;
    private boolean mIsHandleGoInfo;
    private java.lang.String mModelId;
    private java.lang.String mP2pPinCode;
    private java.lang.String mPassword;
    private int mPhoneStaChannel;
    private java.lang.String mProtocolVersion;
    private java.lang.String mScreenInfo;
    private java.lang.String mSsid;
    private int mSupportConnectType;
    private int mSupportWorkModes;
    private java.lang.String mUsbPinCode;
    private java.lang.String mVendorData;
    private com.share.connect.wifiap.IWifiAp mWifiAp;
    private com.share.connect.WifiOwnerConfig mWifiConfig;
    private com.share.connect.wifip2p.IWifiP2p mWifiP2p;
    private boolean mIsReconnect = false;
    private boolean mIsBleOpened = false;
    private boolean mIsSupportRealWifiAddress = false;
    private boolean mIsEnabledUsbScanningByUser = false;
    private boolean mIsSupportApStaCoexist = false;
    private boolean mIsAllowReconfigureWifi = false;
    private boolean mSsidNeedPrefix = false;
    private final com.share.connect.ConnectSession mSession = new com.share.connect.ConnectSession();
    private final com.share.connect.ConnectState mConnectState = com.share.connect.ConnectState.getInstance();
    private final java.util.concurrent.CountDownLatch READY = new java.util.concurrent.CountDownLatch(3);
    private final com.share.connect.ShareObservers mObservers = new com.share.connect.ShareObservers();
    private final com.share.connect.ShareLinkService.ShareLinkStub mStub = new com.share.connect.ShareLinkService.ShareLinkStub();
    private final android.os.Handler mMainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
    private final java.lang.Runnable mOpenTimeout = new java.lang.Runnable() { // from class: com.share.connect.-$$Lambda$ShareLinkService$kPCs2qK9jGKFTXPSYwHOtTYexLM
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.lambda$new$0$ShareLinkService();
        }
    };
    private final java.lang.Runnable mAuthTimeout = new java.lang.Runnable() { // from class: com.share.connect.-$$Lambda$ShareLinkService$UEmw4pD8tyqgAOnPkIWQPsLUO-E
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.lambda$new$1$ShareLinkService();
        }
    };
    private final java.lang.Runnable mUserConfirmTimeout = new java.lang.Runnable() { // from class: com.share.connect.-$$Lambda$ShareLinkService$IWyafxPBKWUn-Of_PKxReTtG_-0
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.lambda$new$2$ShareLinkService();
        }
    };
    private final android.content.ServiceConnection mConnBleService = new android.content.ServiceConnection() { // from class: com.share.connect.ShareLinkService.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(android.content.ComponentName name, android.os.IBinder service) {
            com.easy.logger.EasyLog.i(com.share.connect.ShareLinkService.TAG, "Bluetooth service connected");
            com.share.connect.ShareLinkService.this.mBluetoothLe = com.share.connect.ble.IBluetoothLe.Stub.asInterface(service);
            com.share.connect.ShareLinkService.this.READY.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(android.content.ComponentName name) {
            com.easy.logger.EasyLog.e(com.share.connect.ShareLinkService.TAG, "Bluetooth service disconnected");
            com.share.connect.ShareLinkService.this.mBluetoothLe = null;
        }
    };
    private final android.content.ServiceConnection mConnWifiP2p = new android.content.ServiceConnection() { // from class: com.share.connect.ShareLinkService.2
        @Override // android.content.ServiceConnection
        public void onServiceConnected(android.content.ComponentName name, android.os.IBinder service) {
            com.easy.logger.EasyLog.i(com.share.connect.ShareLinkService.TAG, "WifiP2p service connected");
            com.share.connect.ShareLinkService.this.mWifiP2p = com.share.connect.wifip2p.IWifiP2p.Stub.asInterface(service);
            com.share.connect.ShareLinkService.this.READY.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(android.content.ComponentName name) {
            com.easy.logger.EasyLog.e(com.share.connect.ShareLinkService.TAG, "WifiP2p service disconnected");
            com.share.connect.ShareLinkService.this.mWifiP2p = null;
        }
    };
    private final android.content.ServiceConnection mConnWifiAp = new android.content.ServiceConnection() { // from class: com.share.connect.ShareLinkService.3
        @Override // android.content.ServiceConnection
        public void onServiceConnected(android.content.ComponentName name, android.os.IBinder service) {
            com.easy.logger.EasyLog.i(com.share.connect.ShareLinkService.TAG, "WifiAp service connected");
            com.share.connect.ShareLinkService.this.mWifiAp = com.share.connect.wifiap.IWifiAp.Stub.asInterface(service);
            com.share.connect.ShareLinkService.this.READY.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(android.content.ComponentName name) {
            com.easy.logger.EasyLog.e(com.share.connect.ShareLinkService.TAG, "WifiAp service disconnected");
            com.share.connect.ShareLinkService.this.mWifiAp = null;
        }
    };
    private com.share.connect.ble.BluetoothLeObserver mBluetoothLeObserver = new com.share.connect.ble.BluetoothLeObserver.Stub() { // from class: com.share.connect.ShareLinkService.7
        private static final java.lang.String TAG = "ShareLink-BleObserver";

        @Override // com.share.connect.ble.BluetoothLeObserver
        public void onSuccess(int operationCode) {
            com.easy.logger.EasyLog.d(TAG, "onSuccess: " + operationCode);
            if (operationCode == 1) {
                com.share.connect.ShareLinkService.this.enableOpenTimeout(false);
                com.share.connect.ShareLinkService.this.mObservers.notifyOpenResult(true);
            }
            com.share.connect.ShareLinkService.this.mIsBleOpened = true;
        }

        @Override // com.share.connect.ble.BluetoothLeObserver
        public void onFailure(int operationCode, int errorCode) {
            com.easy.logger.EasyLog.d(TAG, "onFailure: " + operationCode + ", " + errorCode);
            if (operationCode == 1) {
                com.share.connect.ShareLinkService.this.close();
                com.share.connect.ShareLinkService.this.enableOpenTimeout(false);
                com.share.connect.ShareLinkService.this.mObservers.notifyOpenResult(false);
            } else {
                if (operationCode == 2) {
                    com.share.connect.ShareLinkService.this.stopScan();
                    return;
                }
                if (operationCode == 3 || operationCode == 5 || operationCode == 6) {
                    if (errorCode != 6) {
                        handleBleConnectFailed();
                    }
                } else if (operationCode == 4) {
                    handleBleConnectFailed();
                }
            }
        }

        @Override // com.share.connect.ble.BluetoothLeObserver
        public void onDeviceMatch(com.share.connect.Device device) {
            com.share.connect.ShareLinkService.this.mObservers.notifyDeviceMatch(device);
        }

        @Override // com.share.connect.ble.BluetoothLeObserver
        public void onDeviceLost(com.share.connect.Device device) {
            com.share.connect.ShareLinkService.this.mObservers.notifyDeviceLost(device);
        }

        @Override // com.share.connect.ble.BluetoothLeObserver
        public void onPinAvailable(java.lang.String pin) {
        }

        @Override // com.share.connect.ble.BluetoothLeObserver
        public void onServerInfoReceived(java.lang.String ssid, java.lang.String password, java.lang.String macAddress, int frequency) {
            try {
                com.easy.logger.EasyLog.d(TAG, "onServerInfoReceived");
                com.share.connect.ShareLinkService.this.mWifiP2p.connectGroupOwner(ssid, password, macAddress, frequency);
            } catch (android.os.RemoteException e) {
                com.easy.logger.EasyLog.e(TAG, "Connect group owner failed.", e);
                com.share.connect.ShareLinkService.this.mObservers.notifyConnectFailed(7);
            }
        }

        @Override // com.share.connect.ble.BluetoothLeObserver
        public void onClientInfoReceived(java.lang.String phoneId, java.lang.String name, java.lang.String model, int band, java.lang.String mac, int expectConnectType, java.lang.String manufactures, int channel) {
            boolean z = false;
            com.share.connect.ShareLinkService.this.enableUserConfirmTimeout(false);
            if (!com.share.connect.ShareLinkService.this.mConnectState.isConnected() || (com.share.connect.ShareLinkService.this.mSession.getClientId().equals(phoneId) && !com.share.connect.ShareLinkService.this.mConnectState.isUsbConnected())) {
                com.share.connect.ShareLinkService.this.mSession.reset();
                com.share.connect.ShareLinkService.this.mSession.setClientId(phoneId).setClientName(name).setClientBand(band).setClientP2pMac(mac);
                com.share.connect.ShareLinkService.this.enableAuthTimeout(true);
                com.share.connect.ShareLinkService.this.disconnectUsbInternal();
                com.share.connect.ShareLinkService.this.enableUsbDeviceScanning(false);
                com.share.connect.ShareLinkService.this.mConnectState.setCurrentState(com.share.connect.ConnectState.WIFI_CONNECTING_STATE);
                com.share.connect.ShareLinkService.this.mIsHandleGoInfo = false;
                com.share.connect.ShareLinkService shareLinkService = com.share.connect.ShareLinkService.this;
                if (model.startsWith(com.share.connect.ShareLinkService.OPPO_CUSTOMIZED_PREFIX) && manufactures == null) {
                    z = true;
                }
                shareLinkService.mSsidNeedPrefix = z;
                com.share.connect.ShareLinkService.this.mPhoneStaChannel = channel;
                if (model.startsWith(com.share.connect.ShareLinkService.OPPO_CUSTOMIZED_PREFIX) && manufactures == null) {
                    manufactures = "oppo";
                } else if (manufactures != null) {
                    manufactures = manufactures.toLowerCase(java.util.Locale.CHINA);
                }
                com.share.connect.ShareLinkService.this.mObservers.notifyClientInfo(phoneId, model, manufactures);
                com.share.connect.ShareLinkService.this.mObservers.notifyProgress(1);
                com.share.connect.ShareLinkService.this.createWifiConnection(expectConnectType);
                return;
            }
            com.easy.logger.EasyLog.d(TAG, "new other client info received, need skip, because current state is " + com.share.connect.ShareLinkService.this.mConnectState.getCurrentState());
        }

        @Override // com.share.connect.ble.BluetoothLeObserver
        public void onServerAddressSent() {
            com.share.connect.ShareLinkService.this.mObservers.notifyProgress(4);
        }

        private void handleBleConnectFailed() {
            if (com.share.connect.ConnectState.getInstance().isWirelessConnecting()) {
                com.share.connect.ShareLinkService.this.disconnectWirelessInternal();
                com.share.connect.ShareLinkService.this.mObservers.notifyConnectFailed(4);
            }
        }
    };
    private com.share.connect.wifip2p.WifiP2pObserver mWifiP2pObserver = new com.share.connect.wifip2p.WifiP2pObserver.Stub() { // from class: com.share.connect.ShareLinkService.8
        private static final java.lang.String TAG = "ShareLink-P2pObserver";

        @Override // com.share.connect.wifip2p.WifiP2pObserver
        public void onOpenSuccess() throws android.os.RemoteException {
            com.easy.logger.EasyLog.d(TAG, "onOpenSuccess");
            if (com.share.connect.ShareLinkService.this.mWifiP2p != null && com.share.connect.ConnectState.getInstance().isWirelessConnecting() && com.share.connect.ShareLinkService.this.mSession.getClientConnectType() == 1001) {
                com.share.connect.ShareLinkService.this.mWifiP2p.createGroupForClient(com.share.connect.ShareLinkService.this.mSession.getClientBand(), com.share.connect.ShareLinkService.this.mSession.getClientP2pMac(), com.share.connect.ShareLinkService.this.mPhoneStaChannel);
            }
            com.share.connect.ShareLinkService.this.mActualConnectType = 1001;
            if (com.share.connect.ShareLinkService.this.mBluetoothLe != null && !com.share.connect.ShareLinkService.this.mIsBleOpened) {
                com.share.connect.ShareLinkService.this.mBluetoothLe.registerBluetoothLeObserver(com.share.connect.ShareLinkService.this.mBluetoothLeObserver);
                com.share.connect.ShareLinkService.this.mBluetoothLe.open(com.share.connect.ShareLinkService.this.mCarId, com.share.connect.ShareLinkService.this.mModelId, com.share.connect.ShareLinkService.this.mCarName, com.share.connect.ShareLinkService.this.mCarShortName, com.share.connect.ShareLinkService.this.mProtocolVersion, com.share.connect.ShareLinkService.this.mVendorData, com.share.connect.ShareLinkService.this.mIsReconnect, com.share.connect.ShareLinkService.this.mBleRSSIThreshold, com.share.connect.ShareLinkService.this.mExpectPhoneId);
            }
        }

        @Override // com.share.connect.wifip2p.WifiP2pObserver
        public void onOpenFailed() {
            com.easy.logger.EasyLog.d(TAG, "onOpenFailed");
            com.share.connect.ShareLinkService.this.close();
            com.share.connect.ShareLinkService.this.enableOpenTimeout(false);
            com.share.connect.ShareLinkService.this.mObservers.notifyOpenResult(false);
        }

        @Override // com.share.connect.wifip2p.WifiP2pObserver
        public void onDeviceChanged(java.lang.String localMacAddress) throws android.os.RemoteException {
            com.easy.logger.EasyLog.d(TAG, "onDeviceChanged: " + localMacAddress);
            com.share.connect.ShareLinkService.this.mBluetoothLe.setP2pDeviceMac(localMacAddress);
        }

        @Override // com.share.connect.wifip2p.WifiP2pObserver
        public void onGroupCreated(android.net.wifi.p2p.WifiP2pGroup group, int frequency) throws java.net.SocketException {
            com.easy.logger.EasyLog.d(TAG, "onGroupCreated: Group owner mac: " + group.getOwner().deviceAddress + ", frequency: " + frequency);
            android.content.pm.ApplicationInfo appInfo = com.share.connect.ShareLinkService.this.getApplicationInfo();
            if ((appInfo.flags & 2) != 0) {
                com.easy.logger.EasyLog.i(TAG, "ssid:" + group.getNetworkName() + ", pw:" + group.getPassphrase());
            }
            if (com.share.connect.ShareLinkService.this.mConnectState.isWirelessConnecting() && !com.share.connect.ShareLinkService.this.mIsHandleGoInfo) {
                com.share.connect.ShareLinkService.this.mIsHandleGoInfo = true;
                try {
                    com.easy.logger.EasyLog.d(TAG, "start UCarAuthService...");
                    com.share.connect.ShareLinkService.this.mObservers.notifyProgress(2);
                    java.lang.String localAddress = "0.0.0.0";
                    java.net.NetworkInterface ifnet = java.net.NetworkInterface.getByName(group.getInterface());
                    if (ifnet != null) {
                        java.util.Iterator it = java.util.Collections.list(ifnet.getInetAddresses()).iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            java.net.InetAddress a = (java.net.InetAddress) it.next();
                            if (a instanceof java.net.Inet4Address) {
                                localAddress = a.getHostAddress();
                                break;
                            }
                        }
                    }
                    com.share.connect.ShareLinkService.this.startAuthService(localAddress);
                } catch (java.io.IOException e) {
                    com.easy.logger.EasyLog.e(TAG, "NetworkInterface.getByName cause exception" + e.toString());
                }
                try {
                    boolean z = com.share.connect.ShareLinkService.this.mIsSupportRealWifiAddress;
                    java.lang.String str = com.share.connect.ShareLinkService.WIFI_DEFAULT_MAC_ADDRESS;
                    java.lang.String ownerAddress = z ? group.getOwner().deviceAddress : com.share.connect.ShareLinkService.WIFI_DEFAULT_MAC_ADDRESS;
                    if (com.share.connect.ShareLinkService.this.mIsAllowReconfigureWifi) {
                        com.share.connect.ShareLinkService.this.mWifiConfig = new com.share.connect.WifiOwnerConfig();
                        com.share.connect.ShareLinkService.this.mWifiConfig.setSsid(group.getNetworkName());
                        com.share.connect.ShareLinkService.this.mWifiConfig.setPassphrase(group.getPassphrase());
                        com.share.connect.WifiOwnerConfig wifiOwnerConfig = com.share.connect.ShareLinkService.this.mWifiConfig;
                        if (com.share.connect.ShareLinkService.this.mIsSupportRealWifiAddress) {
                            str = group.getOwner().deviceAddress;
                        }
                        wifiOwnerConfig.setMac(str);
                        com.share.connect.ShareLinkService.this.mWifiConfig.setFrequency(frequency);
                        com.share.connect.ShareLinkService.this.mWifiConfig.setType(1001);
                        com.share.connect.ShareLinkService.this.mObservers.notifyReconfigureWifi(com.share.connect.ShareLinkService.this.mWifiConfig);
                        com.share.connect.ShareLinkService.this.mBluetoothLe.notifyServerInfo(com.share.connect.ShareLinkService.this.mWifiConfig.getSsid(), com.share.connect.ShareLinkService.this.mWifiConfig.getPassphrase(), com.share.connect.ShareLinkService.this.mWifiConfig.getMac(), com.share.connect.ShareLinkService.this.mWifiConfig.getFrequency(), com.share.connect.ShareLinkService.this.mWifiConfig.getType());
                        return;
                    }
                    com.share.connect.ShareLinkService.this.mBluetoothLe.notifyServerInfo(group.getNetworkName(), group.getPassphrase(), ownerAddress, frequency, 1001);
                } catch (android.os.RemoteException e2) {
                    com.easy.logger.EasyLog.e(TAG, "notifyServerInfo failed.", e2);
                    com.share.connect.ShareLinkService.this.mObservers.notifyConnectFailed(7);
                }
            }
        }

        @Override // com.share.connect.wifip2p.WifiP2pObserver
        public void onConnected() throws android.os.RemoteException {
            com.share.connect.ShareLinkService.this.onWirelessConnected();
        }

        @Override // com.share.connect.wifip2p.WifiP2pObserver
        public void onDisconnected(boolean isUserClose) {
            com.share.connect.ShareLinkService.this.onWirelessDisconnected(isUserClose);
        }

        @Override // com.share.connect.wifip2p.WifiP2pObserver
        public void onCreateGroupFailed() {
            com.easy.logger.EasyLog.w(TAG, "wifi onCreateGroupFailed, state=" + com.share.connect.ShareLinkService.this.mConnectState.getCurrentState());
            com.share.connect.ShareLinkService.this.handleConnectFailed(2);
        }

        @Override // com.share.connect.wifip2p.WifiP2pObserver
        public void onAcceptFailed() {
            com.easy.logger.EasyLog.w(TAG, "wifi onAcceptFailed, state=" + com.share.connect.ShareLinkService.this.mConnectState.getCurrentState());
            com.share.connect.ShareLinkService.this.handleConnectFailed(3);
        }

        @Override // com.share.connect.wifip2p.WifiP2pObserver
        public void onConnectFailed() {
            com.easy.logger.EasyLog.w(TAG, "wifi onConnectFailed, state=" + com.share.connect.ShareLinkService.this.mConnectState.getCurrentState());
            com.share.connect.ShareLinkService.this.handleConnectFailed(3);
        }
    };
    private com.share.connect.wifiap.WifiApObserver mWifiApObserver = new com.share.connect.wifiap.WifiApObserver.Stub() { // from class: com.share.connect.ShareLinkService.9
        private static final java.lang.String TAG = "ShareLink-ApObserver";

        @Override // com.share.connect.wifiap.WifiApObserver
        public void onOpenSuccess() throws android.os.RemoteException {
            com.easy.logger.EasyLog.d(TAG, "WifiApService onOpenSuccess");
            if (com.share.connect.ShareLinkService.this.mWifiAp != null && com.share.connect.ConnectState.getInstance().isWirelessConnecting() && com.share.connect.ShareLinkService.this.mSession.getClientConnectType() == 1002) {
                com.share.connect.ShareLinkService.this.mWifiAp.createSoftAp(com.share.connect.ShareLinkService.this.mPhoneStaChannel, com.share.connect.ShareLinkService.this.mSsid, com.share.connect.ShareLinkService.this.mPassword, com.share.connect.ShareLinkService.this.mIsSupportApStaCoexist, com.share.connect.ShareLinkService.this.mSsidNeedPrefix);
            }
            com.share.connect.ShareLinkService.this.mActualConnectType = 1002;
            if (com.share.connect.ShareLinkService.this.mBluetoothLe != null && !com.share.connect.ShareLinkService.this.mIsBleOpened) {
                com.share.connect.ShareLinkService.this.mBluetoothLe.registerBluetoothLeObserver(com.share.connect.ShareLinkService.this.mBluetoothLeObserver);
                com.share.connect.ShareLinkService.this.mBluetoothLe.open(com.share.connect.ShareLinkService.this.mCarId, com.share.connect.ShareLinkService.this.mModelId, com.share.connect.ShareLinkService.this.mCarName, com.share.connect.ShareLinkService.this.mCarShortName, com.share.connect.ShareLinkService.this.mProtocolVersion, com.share.connect.ShareLinkService.this.mVendorData, com.share.connect.ShareLinkService.this.mIsReconnect, com.share.connect.ShareLinkService.this.mBleRSSIThreshold, com.share.connect.ShareLinkService.this.mExpectPhoneId);
            }
        }

        @Override // com.share.connect.wifiap.WifiApObserver
        public void onOpenFailed() {
            com.easy.logger.EasyLog.d(TAG, "onOpenFailed");
            com.share.connect.ShareLinkService.this.close();
            com.share.connect.ShareLinkService.this.enableOpenTimeout(false);
            com.share.connect.ShareLinkService.this.mObservers.notifyOpenResult(false);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x011a -> B:23:0x012f). Please report as a decompilation issue!!! */
        @Override // com.share.connect.wifiap.WifiApObserver
        public void onApCreated(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, int i) {
            boolean zIsWirelessConnecting = com.share.connect.ShareLinkService.this.mConnectState.isWirelessConnecting();
            java.lang.String str5 = TAG;
            if (zIsWirelessConnecting && !com.share.connect.ShareLinkService.this.mIsHandleGoInfo) {
                com.easy.logger.EasyLog.d(TAG, "onApCreated start, ssid:" + str2 + " password:" + str3 + " macAddress:" + str4 + " frequency:" + i + " localAddress:" + str);
                com.share.connect.ShareLinkService.this.mIsHandleGoInfo = true;
                com.share.connect.ShareLinkService.this.mObservers.notifyProgress(2);
                com.share.connect.ShareLinkService.this.startAuthService(str);
                if (android.text.TextUtils.isEmpty(str4)) {
                    str4 = com.share.connect.ShareLinkService.WIFI_DEFAULT_MAC_ADDRESS;
                }
                try {
                    java.lang.String str6 = com.share.connect.ShareLinkService.this.mIsSupportRealWifiAddress ? str4 : com.share.connect.ShareLinkService.WIFI_DEFAULT_MAC_ADDRESS;
                    if (com.share.connect.ShareLinkService.this.mIsAllowReconfigureWifi) {
                        com.share.connect.ShareLinkService.this.mWifiConfig = new com.share.connect.WifiOwnerConfig();
                        com.share.connect.ShareLinkService.this.mWifiConfig.setSsid(str2);
                        com.share.connect.ShareLinkService.this.mWifiConfig.setPassphrase(str3);
                        com.share.connect.ShareLinkService.this.mWifiConfig.setMac(str6);
                        com.share.connect.ShareLinkService.this.mWifiConfig.setFrequency(i);
                        com.share.connect.ShareLinkService.this.mWifiConfig.setType(1002);
                        com.share.connect.ShareLinkService.this.mObservers.notifyReconfigureWifi(com.share.connect.ShareLinkService.this.mWifiConfig);
                        com.share.connect.ShareLinkService.this.mBluetoothLe.notifyServerInfo(com.share.connect.ShareLinkService.this.mWifiConfig.getSsid(), com.share.connect.ShareLinkService.this.mWifiConfig.getPassphrase(), com.share.connect.ShareLinkService.this.mWifiConfig.getMac(), com.share.connect.ShareLinkService.this.mWifiConfig.getFrequency(), com.share.connect.ShareLinkService.this.mWifiConfig.getType());
                        str5 = str5;
                    } else {
                        com.share.connect.ShareLinkService.this.mBluetoothLe.notifyServerInfo(str2, str3, str6, i, 1002);
                        str5 = str5;
                    }
                } catch (java.lang.Exception e) {
                    com.easy.logger.EasyLog.e(str5, "notifyServerInfo failed.", e);
                    com.share.connect.ShareObservers shareObservers = com.share.connect.ShareLinkService.this.mObservers;
                    shareObservers.notifyConnectFailed(7);
                    str5 = shareObservers;
                }
                return;
            }
            com.easy.logger.EasyLog.d(TAG, "soft ap is created, but the ble is not coming");
        }

        @Override // com.share.connect.wifiap.WifiApObserver
        public void onApCreateFailed() {
            com.easy.logger.EasyLog.w(TAG, "softAp is created failed, state=" + com.share.connect.ShareLinkService.this.mConnectState.getCurrentState());
            com.share.connect.ShareLinkService.this.handleConnectFailed(8);
        }

        @Override // com.share.connect.wifiap.WifiApObserver
        public void onConnected() throws android.os.RemoteException {
            com.share.connect.ShareLinkService.this.onWirelessConnected();
        }

        @Override // com.share.connect.wifiap.WifiApObserver
        public void onDisconnected(boolean isUserClose) {
            com.share.connect.ShareLinkService.this.onWirelessDisconnected(isUserClose);
        }

        @Override // com.share.connect.wifiap.WifiApObserver
        public void onAcceptFailed() {
            com.easy.logger.EasyLog.w(TAG, "wifi onAcceptFailed, state=" + com.share.connect.ShareLinkService.this.mConnectState.getCurrentState());
            com.share.connect.ShareLinkService.this.handleConnectFailed(3);
        }
    };

    public /* synthetic */ void lambda$new$0$ShareLinkService() {
        com.easy.logger.EasyLog.w(TAG, "No response in 10000current state:" + this.mConnectState.getCurrentState());
        if (this.mConnectState.isIdle()) {
            com.easy.logger.EasyLog.w(TAG, "take this as open failure.");
            close();
            this.mObservers.notifyOpenResult(false);
        }
    }

    public /* synthetic */ void lambda$new$1$ShareLinkService() {
        com.easy.logger.EasyLog.w(TAG, "key negotiation not finished in 20000");
        resetConnection();
        this.mObservers.notifyConnectFailed(6);
    }

    public /* synthetic */ void lambda$new$2$ShareLinkService() {
        com.easy.logger.EasyLog.w(TAG, "user confirm not finished in 15000");
        this.mObservers.notifyNeedUserIntervention(true);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        close();
        this.mObservers.clear();
        try {
            unbindService(this.mConnBleService);
        } catch (java.lang.Exception e) {
        }
        try {
            unbindService(this.mConnWifiP2p);
        } catch (java.lang.Exception e2) {
        }
    }

    @Override // android.app.Service
    public android.os.IBinder onBind(android.content.Intent intent) {
        startServices();
        return this.mStub;
    }

    @Override // android.app.Service
    public int onStartCommand(android.content.Intent intent, int flags, int startId) {
        if (intent != null && android.text.TextUtils.equals(intent.getAction(), ACTION_INIT_SERVICE)) {
            this.mCarId = intent.getStringExtra(EXTRA_KEY_CAR_ID);
            this.mModelId = intent.getStringExtra(EXTRA_KEY_MODEL_ID);
            this.mCarName = intent.getStringExtra(EXTRA_KEY_CAR_NAME);
            this.mCarShortName = intent.getStringExtra(EXTRA_KEY_CAR_SHORT_NAME);
            this.mProtocolVersion = intent.getStringExtra(EXTRA_KEY_PROTOCOL_VERSION);
            this.mVendorData = intent.getStringExtra(EXTRA_KEY_CAR_VENDOR_CUSTOM_DATA);
            this.mBleRSSIThreshold = intent.getIntExtra(EXTRA_KEY_BLE_RSSI_THRESHOLD, DEFAULT_ADVERTISING_RSSI_THRESHOLD);
            this.mSupportWorkModes = intent.getIntExtra(EXTRA_KEY_SUPPORT_WORK_MODES, 1);
            this.mScreenInfo = intent.getStringExtra(EXTRA_KEY_SCREEN_INFO);
            com.easy.logger.EasyLog.d(TAG, "carId: " + this.mCarId + ",modelId: " + this.mModelId + ",carName: " + this.mCarName + ",carShortName: " + this.mCarShortName + ",protocolVersion: " + this.mProtocolVersion + ",vendorData: " + this.mVendorData + ",bleRSSIThreshold: " + this.mBleRSSIThreshold + ",supportWorkModes: " + this.mSupportWorkModes + ",screenInfo: " + this.mScreenInfo);
        }
        return super.onStartCommand(intent, flags, startId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startAuthService(java.lang.String address) {
        if (this.mAuthService != null) {
            com.easy.logger.EasyLog.d(TAG, "stop existing auth service");
            this.mAuthService.stop();
        }
        com.share.connect.security.UCarAuthService uCarAuthService = new com.share.connect.security.UCarAuthService(this, new com.share.connect.security.UCarAuthService.UCarAuthObserver() { // from class: com.share.connect.ShareLinkService.4
            private java.lang.String mLastConnectState = com.share.connect.ConnectState.IDLE_STATE;

            @Override // com.share.connect.security.UCarAuthService.UCarAuthObserver
            public void onClientKeyNegotiationReceived(java.lang.String phoneId, java.lang.String phoneModel, java.lang.String productName, int protocolVersion) {
                if (com.share.connect.ShareLinkService.this.mConnectState.isUsbConnected()) {
                    com.share.connect.ShareLinkService.this.mObservers.notifyClientHello(phoneId, phoneModel, com.share.connect.ConnectState.CONN_TYPE_USB, productName, protocolVersion);
                    com.share.connect.ShareLinkService.this.mAuthService.setPinCode(com.share.connect.ShareLinkService.this.mUsbPinCode);
                } else {
                    int connectType = com.share.connect.ShareLinkService.this.mSession.getClientConnectType();
                    com.easy.logger.EasyLog.d(com.share.connect.ShareLinkService.TAG, "onClientKeyNegotiationReceived connectType = " + connectType);
                    com.share.connect.ShareLinkService.this.mObservers.notifyClientHello(phoneId, phoneModel, 1002 == connectType ? com.share.connect.ConnectState.CONN_TYPE_WIFI_AP : com.share.connect.ConnectState.CONN_TYPE_WIFI_P2P, productName, protocolVersion);
                    com.share.connect.ShareLinkService.this.mAuthService.setPinCode(com.share.connect.ShareLinkService.this.mP2pPinCode);
                }
                com.share.connect.ShareLinkService.this.enableAuthTimeout(true);
                com.share.connect.ShareLinkService.this.mObservers.notifyProgress(7);
                this.mLastConnectState = com.share.connect.ShareLinkService.this.mConnectState.getCurrentState();
            }

            @Override // com.share.connect.security.UCarAuthService.UCarAuthObserver
            public void onServerKeyNegotiationSent() {
                com.share.connect.ShareLinkService.this.mObservers.notifyAuthenticationOk();
                com.share.connect.ShareLinkService.this.mObservers.notifyProgress(8);
            }

            @Override // com.share.connect.security.UCarAuthService.UCarAuthObserver
            public void onClientConnectionInfoReceived(java.lang.String address2, int selectedWorkMode) {
                com.share.connect.ShareLinkService.this.mAuthService.stop();
                com.share.connect.ShareLinkService.this.mAuthService = null;
                com.share.connect.ShareLinkService.this.enableAuthTimeout(false);
                com.share.connect.ShareLinkService.this.mConnectState.setCurrentState(this.mLastConnectState);
                com.share.connect.ShareLinkService.this.mObservers.notifyProgress(9);
                com.share.connect.ShareLinkService.this.mObservers.notifyClientAddress(address2, selectedWorkMode);
            }

            @Override // com.share.connect.security.UCarAuthService.UCarAuthObserver
            public void onUserInterventionNeeded() {
                com.share.connect.ShareLinkService.this.enableAuthTimeout(false);
                com.share.connect.ShareLinkService.this.mObservers.notifyNeedUserIntervention(false);
                if (this.mLastConnectState.contains(com.share.connect.ConnectState.CONN_TYPE_WIFI)) {
                    com.share.connect.ShareLinkService.this.mConnectState.setCurrentState(com.share.connect.ConnectState.IDLE_STATE);
                    if (com.share.connect.ShareLinkService.this.mBluetoothLe != null) {
                        try {
                            com.share.connect.ShareLinkService.this.mBluetoothLe.allowProcessNewConnection();
                        } catch (android.os.RemoteException e) {
                            com.easy.logger.EasyLog.e(com.share.connect.ShareLinkService.TAG, "call failed.", e);
                        }
                    }
                    com.share.connect.ShareLinkService shareLinkService = com.share.connect.ShareLinkService.this;
                    shareLinkService.enableUsbDeviceScanning(shareLinkService.mIsEnabledUsbScanningByUser);
                }
            }

            @Override // com.share.connect.security.UCarAuthService.UCarAuthObserver
            public int onSelectWorkMode(int supportedWorkModes) {
                return com.share.connect.ShareLinkService.this.mObservers.notifySelectWorkMode(supportedWorkModes);
            }
        }, this.mSupportWorkModes, this.mDayOrNightMode, this.mScreenInfo, this.mExpectPhoneId != null);
        this.mAuthService = uCarAuthService;
        uCarAuthService.start(address);
    }

    public void open(int connectType, java.lang.String ssid, java.lang.String password) {
        this.mSupportConnectType = connectType;
        this.mSsid = ssid;
        this.mPassword = password;
        this.mIsBleOpened = false;
        if (connectType != 1001 && connectType != 1002 && connectType != 1003) {
            com.easy.logger.EasyLog.e(TAG, "wifi connectType error !!!");
        } else {
            this.mConnectState.setCurrentState(com.share.connect.ConnectState.IDLE_STATE);
            com.share.connect.utils.WorkThread.submit(new java.lang.Runnable() { // from class: com.share.connect.ShareLinkService.5
                @Override // java.lang.Runnable
                public void run() throws java.lang.InterruptedException {
                    try {
                        com.easy.logger.EasyLog.i(com.share.connect.ShareLinkService.TAG, "Open: Waiting for services bound, start at: " + android.os.SystemClock.elapsedRealtime());
                        com.share.connect.ShareLinkService.this.READY.await(10L, java.util.concurrent.TimeUnit.SECONDS);
                    } catch (java.lang.InterruptedException e) {
                        com.easy.logger.EasyLog.e(com.share.connect.ShareLinkService.TAG, "READY.await() failed", e);
                    }
                    com.easy.logger.EasyLog.i(com.share.connect.ShareLinkService.TAG, "Open: services bound at: " + android.os.SystemClock.elapsedRealtime());
                    try {
                        if (com.share.connect.ShareLinkService.this.mSupportConnectType != 1001 || com.share.connect.ShareLinkService.this.mWifiP2p == null) {
                            if (com.share.connect.ShareLinkService.this.mSupportConnectType != 1002 || com.share.connect.ShareLinkService.this.mWifiAp == null) {
                                if (com.share.connect.ShareLinkService.this.mSupportConnectType == 1003 && com.share.connect.ShareLinkService.this.mWifiAp != null && com.share.connect.ShareLinkService.this.mWifiP2p != null) {
                                    com.share.connect.ShareLinkService.this.enableOpenTimeout(true);
                                    com.share.connect.ShareLinkService.this.mSession.setClientConnectType(1001);
                                    com.share.connect.ShareLinkService.this.mWifiP2p.registerWifiP2pObserver(com.share.connect.ShareLinkService.this.mWifiP2pObserver);
                                    com.share.connect.ShareLinkService.this.mWifiP2p.open();
                                } else {
                                    com.easy.logger.EasyLog.e(com.share.connect.ShareLinkService.TAG, "Open failed: wifi Services binds failed");
                                    com.share.connect.ShareLinkService.this.enableOpenTimeout(false);
                                    com.share.connect.ShareLinkService.this.mObservers.notifyOpenResult(false);
                                }
                            } else {
                                com.share.connect.ShareLinkService.this.enableOpenTimeout(true);
                                com.share.connect.ShareLinkService.this.mSession.setClientConnectType(1002);
                                com.share.connect.ShareLinkService.this.mWifiAp.registerWifiApObserver(com.share.connect.ShareLinkService.this.mWifiApObserver);
                                com.share.connect.ShareLinkService.this.mWifiAp.open();
                            }
                        } else {
                            com.share.connect.ShareLinkService.this.enableOpenTimeout(true);
                            com.share.connect.ShareLinkService.this.mSession.setClientConnectType(1001);
                            com.share.connect.ShareLinkService.this.mWifiP2p.registerWifiP2pObserver(com.share.connect.ShareLinkService.this.mWifiP2pObserver);
                            com.share.connect.ShareLinkService.this.mWifiP2p.open();
                        }
                    } catch (java.lang.Exception e2) {
                        com.easy.logger.EasyLog.e(com.share.connect.ShareLinkService.TAG, "Open failed.", e2);
                        com.share.connect.ShareLinkService.this.enableOpenTimeout(false);
                        com.share.connect.ShareLinkService.this.mObservers.notifyOpenResult(false);
                    }
                }
            }, "Open() waiting services");
        }
    }

    public void close() {
        com.easy.logger.EasyLog.i(TAG, "Closing...");
        com.share.connect.utils.Locker.releaseLock();
        try {
            this.mIsEnabledUsbScanningByUser = false;
            com.share.connect.wifip2p.IWifiP2p iWifiP2p = this.mWifiP2p;
            if (iWifiP2p != null && this.mActualConnectType == 1001) {
                iWifiP2p.unregisterWifiP2pObserver(this.mWifiP2pObserver);
                this.mWifiP2p.close();
            }
            com.share.connect.wifiap.IWifiAp iWifiAp = this.mWifiAp;
            if (iWifiAp != null && this.mActualConnectType == 1002) {
                iWifiAp.unregisterWifiApObserver(this.mWifiApObserver);
                this.mWifiAp.close();
            }
            closeBluetooth();
            com.share.connect.security.UCarAuthService uCarAuthService = this.mAuthService;
            if (uCarAuthService != null) {
                uCarAuthService.stop();
            }
            com.ucar.connect.aoa.AOAConnectManager.getInstance().deInit();
            this.mConnectState.setCurrentState(com.share.connect.ConnectState.IDLE_STATE);
            this.mSession.reset();
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "close failed", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enableOpenTimeout(boolean enable) {
        com.easy.logger.EasyLog.i(TAG, "enableOpenTimeout: " + enable);
        this.mMainHandler.removeCallbacks(this.mOpenTimeout);
        if (enable) {
            this.mMainHandler.postDelayed(this.mOpenTimeout, 10000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enableUserConfirmTimeout(boolean enable) {
        com.easy.logger.EasyLog.i(TAG, "enableUserConfirmTimeout: " + enable);
        this.mMainHandler.removeCallbacks(this.mUserConfirmTimeout);
        if (enable) {
            this.mMainHandler.postDelayed(this.mUserConfirmTimeout, 15000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enableAuthTimeout(boolean enabled) {
        com.easy.logger.EasyLog.i(TAG, "enableAuthTimeout: " + enabled);
        this.mMainHandler.removeCallbacks(this.mAuthTimeout);
        if (enabled) {
            this.mMainHandler.postDelayed(this.mAuthTimeout, 20000L);
        }
    }

    public void startScan() {
        com.share.connect.ble.IBluetoothLe iBluetoothLe = this.mBluetoothLe;
        if (iBluetoothLe != null) {
            try {
                iBluetoothLe.startScan();
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(TAG, "Scan devices failed.", e);
            }
        }
    }

    public void stopScan() {
        com.share.connect.ble.IBluetoothLe iBluetoothLe = this.mBluetoothLe;
        if (iBluetoothLe != null) {
            try {
                iBluetoothLe.stopScan();
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(TAG, "Stop scan failed.", e);
            }
        }
    }

    public void disconnect() {
        com.easy.logger.EasyLog.d(TAG, "Disconnect.");
        boolean isUserClose = isUserCloseWifi();
        clearRequestsWhileDisconnect();
        enableOpenTimeout(false);
        resetConnection();
        this.mObservers.notifyDisconnected(isUserClose);
    }

    private boolean isUserCloseWifi() {
        try {
            com.share.connect.wifip2p.IWifiP2p iWifiP2p = this.mWifiP2p;
            if (iWifiP2p != null && this.mActualConnectType == 1001) {
                return iWifiP2p.isUserClose();
            }
            com.share.connect.wifiap.IWifiAp iWifiAp = this.mWifiAp;
            if (iWifiAp != null && this.mActualConnectType == 1002) {
                return iWifiAp.isUserClose();
            }
            return false;
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.w(TAG, "isUserClose failed.", e);
            return false;
        }
    }

    private void resetConnection() {
        disconnectWirelessInternal();
        disconnectUsbInternal();
        this.mConnectState.setCurrentState(com.share.connect.ConnectState.IDLE_STATE);
        this.mSession.reset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void disconnectWirelessInternal() {
        try {
            com.share.connect.ble.IBluetoothLe iBluetoothLe = this.mBluetoothLe;
            if (iBluetoothLe != null) {
                iBluetoothLe.close();
            }
            com.share.connect.wifip2p.IWifiP2p iWifiP2p = this.mWifiP2p;
            if (iWifiP2p != null && this.mActualConnectType == 1001) {
                iWifiP2p.cancelConnect();
            }
            com.share.connect.wifiap.IWifiAp iWifiAp = this.mWifiAp;
            if (iWifiAp != null && this.mActualConnectType == 1002) {
                iWifiAp.cancelConnect();
            }
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.w(TAG, "Disconnect failed.", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRequestsWhileDisconnect() {
        com.ucar.protocol.channel.socket.FutureRequestManager.getInstance().clearRequestsWhileDisconnect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void disconnectUsbInternal() {
        com.ucar.connect.aoa.AOAConnectManager.getInstance().deInit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onWirelessDisconnected(boolean isUserClose) {
        com.easy.logger.EasyLog.w(TAG, "wifi onDisconnected, state=" + this.mConnectState.getCurrentState());
        if (this.mConnectState.isWirelessConnecting() || this.mConnectState.isWirelessConnected()) {
            com.share.connect.utils.Locker.releaseLock();
            enableAuthTimeout(false);
            disconnectWirelessInternal();
            if (this.mAuthService != null) {
                com.easy.logger.EasyLog.w(TAG, "key negotiation ongoing");
                this.mAuthService.stop();
                this.mObservers.notifyConnectFailed(6);
            } else {
                this.mObservers.notifyDisconnected(isUserClose);
            }
            this.mConnectState.setCurrentState(com.share.connect.ConnectState.IDLE_STATE);
            return;
        }
        com.easy.logger.EasyLog.d(TAG, "ignored wifi event");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onWirelessConnected() {
        com.easy.logger.EasyLog.w(TAG, "wifi onConnected, state = " + this.mConnectState.getCurrentState());
        com.share.connect.utils.Locker.acquireLock(this);
        if (this.mConnectState.isWirelessConnecting()) {
            this.mObservers.notifyConnected();
            this.mObservers.notifyProgress(5);
            this.mConnectState.setCurrentState(com.share.connect.ConnectState.WIFI_CONNECTED_STATE);
            return;
        }
        com.easy.logger.EasyLog.d(TAG, "ignored wifi event");
    }

    private void startServices() {
        startBleService();
        startWifiService();
        startAOAConnectManager();
    }

    private void startAOAConnectManager() {
        if (this.mCarId != null) {
            byte[] pinCode = java.util.Arrays.copyOfRange(com.google.common.io.BaseEncoding.base16().lowerCase().decode(this.mCarId.toLowerCase()), 0, 6);
            this.mUsbPinCode = com.google.common.io.BaseEncoding.base64().encode(pinCode);
        }
        com.ucar.connect.aoa.AOAConnectManager.getInstance().init(getApplicationContext(), this.mModelId, this.mCarId, this.mCarShortName, this.mUsbPinCode, this.mProtocolVersion, this.mVendorData);
        com.ucar.connect.aoa.AOAConnectManager.getInstance().setListener(new com.ucar.connect.aoa.AOAConnectManager.AOAConnectListener() { // from class: com.share.connect.ShareLinkService.6
            @Override // com.ucar.connect.aoa.AOAConnectManager.AOAConnectListener
            public void usbPlugged(java.lang.String modelName, java.lang.String manufacturers) {
                com.easy.logger.EasyLog.d(com.share.connect.ShareLinkService.TAG, "usbPlugged: ");
                com.share.connect.ShareLinkService.this.mConnectState.setCurrentState(com.share.connect.ConnectState.USB_CONNECTING_STATE);
                com.share.connect.ShareLinkService.this.mObservers.notifyClientInfo("-1", modelName, manufacturers);
            }

            @Override // com.ucar.connect.aoa.AOAConnectManager.AOAConnectListener
            public void usbConnected() {
                com.easy.logger.EasyLog.d(com.share.connect.ShareLinkService.TAG, "usbConnected: ");
                com.share.connect.ShareLinkService.this.mConnectState.setCurrentState(com.share.connect.ConnectState.USB_PREPARED_STATE);
                com.share.connect.ShareLinkService.this.mObservers.notifyProgress(3);
                com.share.connect.ShareLinkService.this.enableUserConfirmTimeout(true);
            }

            @Override // com.ucar.connect.aoa.AOAConnectManager.AOAConnectListener
            public void networkReady() {
                com.easy.logger.EasyLog.d(com.share.connect.ShareLinkService.TAG, "aoa NetworkReady: ");
                com.share.connect.ShareLinkService.this.mConnectState.setCurrentState(com.share.connect.ConnectState.USB_CONNECTED_STATE);
                com.share.connect.ShareLinkService.this.enableUserConfirmTimeout(false);
                com.share.connect.ShareLinkService.this.enableAuthTimeout(true);
                com.share.connect.ShareLinkService.this.mObservers.notifyConnected();
                com.share.connect.ShareLinkService.this.mObservers.notifyProgress(6);
                com.share.connect.ShareLinkService.this.startAuthService(com.ucar.connect.aoa.CommonParams.SERVER_LOCALHOST_URL);
            }

            @Override // com.ucar.connect.aoa.AOAConnectManager.AOAConnectListener
            public void disconnected() {
                com.easy.logger.EasyLog.d(com.share.connect.ShareLinkService.TAG, "aoa disconnected: ");
                com.share.connect.ShareLinkService.this.enableUserConfirmTimeout(false);
                if (com.share.connect.ShareLinkService.this.mConnectState.isUsbConnected()) {
                    com.share.connect.ShareLinkService.this.clearRequestsWhileDisconnect();
                    com.share.connect.ShareLinkService.this.enableAuthTimeout(false);
                    com.share.connect.ShareLinkService.this.mConnectState.setCurrentState(com.share.connect.ConnectState.USB_DISCONNECT_STATE);
                    com.share.connect.ShareLinkService.this.mObservers.notifyDisconnected(false);
                    com.share.connect.ShareLinkService.this.mConnectState.setCurrentState(com.share.connect.ConnectState.IDLE_STATE);
                    return;
                }
                if (com.share.connect.ShareLinkService.this.mConnectState.isUsbConnecting()) {
                    com.share.connect.ShareLinkService.this.mObservers.notifyConnectFailed(5);
                    com.share.connect.ShareLinkService.this.mConnectState.setCurrentState(com.share.connect.ConnectState.IDLE_STATE);
                }
            }
        });
    }

    private void startBleService() {
        com.easy.logger.EasyLog.i(TAG, "start BluetoothLe service");
        android.content.Intent intent = new android.content.Intent();
        intent.setClass(this, com.share.connect.ble.BluetoothLeService.class);
        bindService(intent, this.mConnBleService, 1);
    }

    private void startWifiService() {
        com.easy.logger.EasyLog.i(TAG, "start Wifi service");
        bindService(new android.content.Intent().setClass(this, com.share.connect.wifip2p.WifiP2pService.class), this.mConnWifiP2p, 1);
        bindService(new android.content.Intent().setClass(this, com.share.connect.wifiap.WifiApService.class), this.mConnWifiAp, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createWifiConnection(int expectConnectType) {
        try {
            com.easy.logger.EasyLog.i(TAG, "expectConnectType = " + expectConnectType);
            if (expectConnectType == 1002) {
                int i = this.mSupportConnectType;
                if (i == 1001 && this.mWifiP2p != null) {
                    com.easy.logger.EasyLog.i(TAG, "phone expect ap connection, but car only supports p2p connection,use p2p instead, createGroupForClient.");
                    this.mWifiP2p.createGroupForClient(this.mSession.getClientBand(), this.mSession.getClientP2pMac(), this.mPhoneStaChannel);
                    return;
                }
                if (i == 1002 && this.mWifiAp != null) {
                    com.easy.logger.EasyLog.i(TAG, "phone expect ap connection, car only supports ap connection,direct createSoftAp.");
                    this.mWifiAp.createSoftAp(this.mPhoneStaChannel, this.mSsid, this.mPassword, this.mIsSupportApStaCoexist, this.mSsidNeedPrefix);
                    return;
                }
                if (i == 1003 && this.mWifiAp != null) {
                    com.easy.logger.EasyLog.i(TAG, "phone expect ap connection, car supports ap&P2P connection, need close possible p2p connection and open ap");
                    this.mSession.setClientConnectType(1002);
                    com.share.connect.wifip2p.IWifiP2p iWifiP2p = this.mWifiP2p;
                    if (iWifiP2p != null) {
                        iWifiP2p.unregisterWifiP2pObserver(this.mWifiP2pObserver);
                        this.mWifiP2p.close();
                    }
                    com.share.connect.wifiap.IWifiAp iWifiAp = this.mWifiAp;
                    if (iWifiAp != null) {
                        iWifiAp.registerWifiApObserver(this.mWifiApObserver);
                        this.mWifiAp.open();
                        return;
                    }
                    return;
                }
                return;
            }
            int i2 = this.mSupportConnectType;
            if (i2 == 1001 && this.mWifiP2p != null) {
                com.easy.logger.EasyLog.d(TAG, "phone expect p2p connection, car only supports p2p connection, direct createGroupForClient.");
                this.mWifiP2p.createGroupForClient(this.mSession.getClientBand(), this.mSession.getClientP2pMac(), this.mPhoneStaChannel);
                return;
            }
            if (i2 == 1003) {
                com.easy.logger.EasyLog.i(TAG, "phone expect p2p connection, car supports ap&P2P connection,need close possible ap connection and open p2p");
                this.mSession.setClientConnectType(1001);
                com.share.connect.wifiap.IWifiAp iWifiAp2 = this.mWifiAp;
                if (iWifiAp2 != null) {
                    iWifiAp2.unregisterWifiApObserver(this.mWifiApObserver);
                    this.mWifiAp.close();
                }
                com.share.connect.wifip2p.IWifiP2p iWifiP2p2 = this.mWifiP2p;
                if (iWifiP2p2 != null) {
                    iWifiP2p2.registerWifiP2pObserver(this.mWifiP2pObserver);
                    this.mWifiP2p.open();
                    return;
                }
                return;
            }
            com.easy.logger.EasyLog.i(TAG, "the phone don't support wireless connection. please plugin USB to connect");
            disconnectWirelessInternal();
            this.mObservers.notifyConnectFailed(3);
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "create wifi connection failed." + e.toString());
            disconnectWirelessInternal();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enableUsbDeviceScanning(boolean enable) {
        com.easy.logger.EasyLog.d(TAG, "set usb device scanning: " + enable);
        if (enable) {
            if (this.mConnectState.isIdle()) {
                com.ucar.connect.aoa.AOAConnectManager.getInstance().startUsbDeviceScanning();
                return;
            } else {
                com.easy.logger.EasyLog.i(TAG, "Can't enable usb device scanning, current state is " + com.share.connect.ConnectState.getInstance().getCurrentState());
                return;
            }
        }
        com.ucar.connect.aoa.AOAConnectManager.getInstance().stopUsbDeviceScanning();
    }

    private class ShareLinkStub extends com.share.connect.IShareLinkManager.Stub {
        private ShareLinkStub() {
        }

        @Override // com.share.connect.IShareLinkManager
        public void open(boolean isReconnect, int connectType, int[] allowedChannelList, boolean isSupportRealWifiAddress, java.lang.String ssid, java.lang.String password, boolean isApStaCoexist, boolean isAllowReconfigureWifi, java.lang.String phoneId) {
            com.share.connect.ShareLinkService.this.mIsReconnect = isReconnect;
            com.share.connect.ShareLinkService.this.mIsSupportRealWifiAddress = isSupportRealWifiAddress;
            com.share.connect.ShareLinkService.this.mIsSupportApStaCoexist = isApStaCoexist;
            com.share.connect.ShareLinkService.this.mIsAllowReconfigureWifi = isAllowReconfigureWifi;
            com.share.connect.ShareLinkService.this.mExpectPhoneId = phoneId;
            com.share.connect.wifip2p.WifiUtils.updateWifiChannelMaps(allowedChannelList);
            com.share.connect.ShareLinkService.this.open(connectType, ssid, password);
        }

        @Override // com.share.connect.IShareLinkManager
        public void stopAdvertise() throws android.os.RemoteException {
            com.share.connect.ShareLinkService.this.enableOpenTimeout(false);
            com.share.connect.ShareLinkService.this.closeBluetooth();
            if (com.share.connect.ShareLinkService.this.mConnectState.isWirelessConnecting()) {
                com.share.connect.ShareLinkService.this.mConnectState.setCurrentState(com.share.connect.ConnectState.IDLE_STATE);
                if (com.share.connect.ShareLinkService.this.mMainHandler.hasCallbacks(com.share.connect.ShareLinkService.this.mAuthTimeout)) {
                    com.share.connect.ShareLinkService.this.mObservers.notifyConnectFailed(6);
                }
                com.share.connect.ShareLinkService.this.enableAuthTimeout(false);
            }
        }

        @Override // com.share.connect.IShareLinkManager
        public void enableUsbDeviceScanning(boolean enable) throws android.os.RemoteException {
            com.share.connect.ShareLinkService.this.mIsEnabledUsbScanningByUser = enable;
            com.share.connect.ShareLinkService.this.enableUsbDeviceScanning(enable);
        }

        @Override // com.share.connect.IShareLinkManager
        public void close() {
            com.share.connect.ShareLinkService.this.close();
        }

        @Override // com.share.connect.IShareLinkManager
        public void startScan() {
            com.share.connect.ShareLinkService.this.startScan();
        }

        @Override // com.share.connect.IShareLinkManager
        public void stopScan() {
            com.share.connect.ShareLinkService.this.stopScan();
        }

        @Override // com.share.connect.IShareLinkManager
        public boolean isDeviceInMatch(java.lang.String id) throws android.os.RemoteException {
            if (com.share.connect.ShareLinkService.this.mBluetoothLe != null) {
                return com.share.connect.ShareLinkService.this.mBluetoothLe.isDeviceInMatch(id);
            }
            com.easy.logger.EasyLog.w(com.share.connect.ShareLinkService.TAG, "Bluetooth not initialize");
            return false;
        }

        @Override // com.share.connect.IShareLinkManager
        public java.util.Map getDevicesSignal(int start, int length) throws android.os.RemoteException {
            if (com.share.connect.ShareLinkService.this.mBluetoothLe != null) {
                return com.share.connect.ShareLinkService.this.mBluetoothLe.getDevicesSignal(start, length);
            }
            com.easy.logger.EasyLog.w(com.share.connect.ShareLinkService.TAG, "getDevicesSignal when bluetooth haven't initialized");
            return java.util.Collections.emptyMap();
        }

        @Override // com.share.connect.IShareLinkManager
        public void connect(java.lang.String carId) {
            com.easy.logger.EasyLog.w(com.share.connect.ShareLinkService.TAG, "unSupport method call");
        }

        @Override // com.share.connect.IShareLinkManager
        public void disconnect() {
            com.share.connect.ShareLinkService.this.disconnect();
        }

        @Override // com.share.connect.IShareLinkManager
        public void disconnectBle() throws android.os.RemoteException {
            com.share.connect.ShareLinkService.this.mBluetoothLe.disconnectWithoutState();
        }

        @Override // com.share.connect.IShareLinkManager
        public void registerLinkObserver(com.share.connect.ShareLinkObserver observer) {
            com.share.connect.ShareLinkService.this.mObservers.add(observer);
        }

        @Override // com.share.connect.IShareLinkManager
        public void unregisterLinkObserver(com.share.connect.ShareLinkObserver observer) {
            com.share.connect.ShareLinkService.this.mObservers.remove(observer);
        }

        @Override // com.share.connect.IShareLinkManager
        public void updatePinCode(java.lang.String pinCode) {
            com.share.connect.ShareLinkService.this.mP2pPinCode = pinCode;
        }

        @Override // com.share.connect.IShareLinkManager
        public void updateDayOrNightMode(int mode) {
            com.share.connect.ShareLinkService.this.mDayOrNightMode = mode;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleConnectFailed(int errorCode) {
        if (this.mConnectState.isWirelessConnecting() || this.mConnectState.isWirelessConnected()) {
            disconnectWirelessInternal();
            this.mObservers.notifyConnectFailed(errorCode);
        } else {
            com.easy.logger.EasyLog.d(TAG, "ignored wifi connect event");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeBluetooth() {
        try {
            com.share.connect.ble.IBluetoothLe iBluetoothLe = this.mBluetoothLe;
            if (iBluetoothLe != null) {
                iBluetoothLe.unregisterBluetoothLeObserver(this.mBluetoothLeObserver);
                this.mBluetoothLe.close();
            }
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "closeBluetooth failed", e);
        }
    }
}
