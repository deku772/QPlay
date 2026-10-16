package com.share.connect.wifip2p;

@com.android.tools.r8.annotations.SynthesizedClassMap({com.share.connect.wifip2p.$$Lambda$WifiP2pService$BBaYOfB2Yzdpn5VQk0gMQcauJk0.class, com.share.connect.wifip2p.$$Lambda$WifiP2pService$TcE2wy3Vu2BWNSATQ7hikHJyrXg.class, com.share.connect.wifip2p.$$Lambda$WifiP2pService$_I9960C3klXbMYEN4UwFozX1ris.class, com.share.connect.wifip2p.$$Lambda$WifiP2pService$aT9zndVwOAoUWJZBzhTKNKrCa8g.class})
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class WifiP2pService extends android.app.Service {
    private static final int ACCEPT_TIMEOUT = 30000;
    private static final java.lang.String EXTRA_WIFI_AP_STATE = "wifi_state";
    private static final int JOIN_TIMEOUT = 20000;
    private static final int SCAN_DURATION = 5000;
    private static final java.lang.String TAG = "WifiP2pService";
    private static final int WAIT_AP_CLOSED_TIMEOUT = 3000;
    private static final int WAIT_TIME = 50;
    private static final java.lang.String WIFI_AP_STATE_CHANGED_ACTION = "android.net.wifi.WIFI_AP_STATE_CHANGED";
    private static final int WIFI_AP_STATE_DISABLED = 11;
    private static final int WIFI_AP_STATE_ENABLED = 13;
    private static final int WIFI_AP_STATE_ENABLING = 12;
    private static final int WIFI_AP_STATE_FAILED = 14;
    private android.net.wifi.p2p.WifiP2pManager.Channel mChannel;
    private java.lang.Runnable mGroupInfoNotifier;
    private android.os.Handler mMainHandler;
    private android.net.wifi.p2p.WifiP2pManager mP2pManager;
    private int mPreferBand;
    private int mPreferChannel;
    private com.share.connect.wifip2p.WifiP2pService.RescanRunner mRescanRunner;
    private java.lang.Thread mResetThread;
    private java.lang.String mTargetGroupMacAddress;
    private android.net.wifi.WifiManager mWifiManager;
    private android.content.BroadcastReceiver mWifiStateChangedReceiver;
    private final com.share.connect.wifip2p.WifiP2pService.WifiP2pStub mStub = new com.share.connect.wifip2p.WifiP2pService.WifiP2pStub();
    private volatile boolean mIsClientConnected = false;
    private boolean mIsGroupCreated = false;
    private java.util.concurrent.locks.ReentrantLock mLock = new java.util.concurrent.locks.ReentrantLock();
    private final java.util.concurrent.atomic.AtomicBoolean isRegisterApStateChangedListener = new java.util.concurrent.atomic.AtomicBoolean(false);
    private final java.lang.Runnable mJoinStopper = new java.lang.Runnable() { // from class: com.share.connect.wifip2p.-$$Lambda$WifiP2pService$BBaYOfB2Yzdpn5VQk0gMQcauJk0
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.lambda$new$0$WifiP2pService();
        }
    };
    private final java.lang.Runnable mAcceptStopper = new java.lang.Runnable() { // from class: com.share.connect.wifip2p.-$$Lambda$WifiP2pService$_I9960C3klXbMYEN4UwFozX1ris
        @Override // java.lang.Runnable
        public final void run() throws java.lang.InterruptedException {
            this.f$0.lambda$new$2$WifiP2pService();
        }
    };
    private final java.lang.Runnable mCloseApStopper = new java.lang.Runnable() { // from class: com.share.connect.wifip2p.-$$Lambda$WifiP2pService$aT9zndVwOAoUWJZBzhTKNKrCa8g
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.lambda$new$3$WifiP2pService();
        }
    };
    private android.content.BroadcastReceiver mApStateChangedReceiver = new android.content.BroadcastReceiver() { // from class: com.share.connect.wifip2p.WifiP2pService.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(android.content.Context context, android.content.Intent intent) throws java.lang.IllegalAccessException, java.lang.InterruptedException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
            if (com.share.connect.wifip2p.WifiP2pService.WIFI_AP_STATE_CHANGED_ACTION.equals(intent.getAction()) && 11 == intent.getIntExtra(com.share.connect.wifip2p.WifiP2pService.EXTRA_WIFI_AP_STATE, 4)) {
                com.easy.logger.EasyLog.i(com.share.connect.wifip2p.WifiP2pService.TAG, "SoftAp has been disabled, continue create group");
                com.share.connect.wifip2p.WifiP2pService.this.setCloseApListenerTimeout(false);
                com.share.connect.wifip2p.WifiP2pService.this.createGroupInternal();
            }
        }
    };
    private final com.share.connect.wifip2p.WifiP2pStateReceiver mReceiver = new com.share.connect.wifip2p.WifiP2pStateReceiver();
    private final java.util.List<com.share.connect.wifip2p.WifiP2pObserver> mObservers = new java.util.ArrayList();

    private class RescanRunner implements java.lang.Runnable {
        private RescanRunner() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.easy.logger.EasyLog.w(com.share.connect.wifip2p.WifiP2pService.TAG, "Haven't found p2p device in a single scan duration, rescanning.");
            com.share.connect.wifip2p.WifiP2pService.this.discoverForTarget(true);
        }
    }

    public /* synthetic */ void lambda$new$0$WifiP2pService() {
        com.easy.logger.EasyLog.w(TAG, "Haven't found p2p device, cancel peer discovery");
        stopPeerDiscovery();
        notifyOnConnectFailed();
    }

    public /* synthetic */ void lambda$new$2$WifiP2pService() throws java.lang.InterruptedException {
        if (!this.mIsClientConnected) {
            com.easy.logger.EasyLog.w(TAG, "No client join. notifyOnAcceptFailed");
            resetP2pNetworks();
            notifyOnAcceptFailed();
            return;
        }
        this.mP2pManager.requestPeers(this.mChannel, new android.net.wifi.p2p.WifiP2pManager.PeerListListener() { // from class: com.share.connect.wifip2p.-$$Lambda$WifiP2pService$TcE2wy3Vu2BWNSATQ7hikHJyrXg
            @Override // android.net.wifi.p2p.WifiP2pManager.PeerListListener
            public final void onPeersAvailable(android.net.wifi.p2p.WifiP2pDeviceList wifiP2pDeviceList) throws java.lang.InterruptedException {
                this.f$0.lambda$new$1$WifiP2pService(wifiP2pDeviceList);
            }
        });
    }

    public /* synthetic */ void lambda$new$1$WifiP2pService(android.net.wifi.p2p.WifiP2pDeviceList peers) throws java.lang.InterruptedException {
        if (!findValidClient(peers.getDeviceList())) {
            com.easy.logger.EasyLog.w(TAG, "No client join. notifyOnDisconnected");
            this.mIsClientConnected = false;
            reset();
            notifyOnDisconnected();
        }
    }

    public /* synthetic */ void lambda$new$3$WifiP2pService() {
        com.easy.logger.EasyLog.e(TAG, "close tethering failure");
        if (com.share.connect.ConnectState.getInstance().isWirelessConnecting()) {
            notifyCreateGroupFailed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean findValidClient(java.util.Collection<android.net.wifi.p2p.WifiP2pDevice> clients) {
        return !clients.isEmpty();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.mMainHandler = new android.os.Handler();
        this.mWifiManager = (android.net.wifi.WifiManager) getSystemService(com.share.connect.ConnectState.CONN_TYPE_WIFI);
        this.mP2pManager = (android.net.wifi.p2p.WifiP2pManager) getSystemService("wifip2p");
    }

    @Override // android.app.Service
    public void onDestroy() throws java.lang.InterruptedException {
        super.onDestroy();
        close();
    }

    @Override // android.app.Service
    public android.os.IBinder onBind(android.content.Intent intent) {
        return this.mStub;
    }

    public void open() {
        notifyOpenSuccess();
    }

    public void close() throws java.lang.InterruptedException {
        this.mReceiver.setOnThisDeviceChangedListener(null);
        this.mReceiver.register(this, false);
        reset();
    }

    private boolean needWaitCloseTethering() throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.ClassNotFoundException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        int apState = 0;
        try {
            java.lang.reflect.Method getWifiApStateMethod = android.net.wifi.WifiManager.class.getMethod("getWifiApState", new java.lang.Class[0]);
            apState = ((java.lang.Integer) getWifiApStateMethod.invoke(this.mWifiManager, new java.lang.Object[0])).intValue();
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "call getWifiApState method error: ", e);
        }
        if (apState == 13 || apState == 12 || apState == 14) {
            com.easy.logger.EasyLog.i(TAG, "wifi ap state = " + apState + ", stopTethering");
            setCloseApListenerTimeout(true);
            if (android.os.Build.VERSION.SDK_INT >= 30) {
                try {
                    java.lang.reflect.Method stopTetheringMethod = java.lang.Class.forName("android.net.TetheringManager").getMethod("stopTethering", java.lang.Integer.TYPE);
                    java.lang.Object TetheringManagerObject = getSystemService("tethering");
                    stopTetheringMethod.invoke(TetheringManagerObject, 0);
                } catch (java.lang.Exception e2) {
                    com.easy.logger.EasyLog.e(TAG, "call stopTetheringMethod error", e2);
                }
            } else {
                try {
                    android.net.ConnectivityManager connectivityManager = (android.net.ConnectivityManager) getSystemService("connectivity");
                    java.lang.reflect.Field internalConnectivityManagerField = android.net.ConnectivityManager.class.getDeclaredField("mService");
                    internalConnectivityManagerField.setAccessible(true);
                    java.lang.Object service = internalConnectivityManagerField.get(connectivityManager);
                    java.lang.Class<?> iConnectivityManagerClass = java.lang.Class.forName("android.net.IConnectivityManager");
                    java.lang.reflect.Method stopTetheringMethod2 = iConnectivityManagerClass.getDeclaredMethod("stopTethering", java.lang.Integer.TYPE, java.lang.String.class);
                    stopTetheringMethod2.invoke(service, 0, getPackageName());
                } catch (java.lang.Exception e3) {
                    com.easy.logger.EasyLog.e(TAG, "call old function for stopTethering error", e3);
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initialize() {
        this.mLock.lock();
        try {
            android.net.wifi.p2p.WifiP2pManager.Channel channel = this.mChannel;
            if (channel != null) {
                try {
                    channel.close();
                    this.mChannel = null;
                } catch (java.lang.Exception e) {
                    com.easy.logger.EasyLog.e(TAG, "Channel close failed.", e);
                }
            }
            this.mChannel = this.mP2pManager.initialize(this, getMainLooper(), null);
            this.mLock.unlock();
            if (this.mChannel != null) {
                if (isAndroidQ()) {
                    this.mP2pManager.requestDeviceInfo(this.mChannel, new android.net.wifi.p2p.WifiP2pManager.DeviceInfoListener() { // from class: com.share.connect.wifip2p.WifiP2pService.2
                        @Override // android.net.wifi.p2p.WifiP2pManager.DeviceInfoListener
                        public void onDeviceInfoAvailable(android.net.wifi.p2p.WifiP2pDevice self) throws java.lang.IllegalAccessException, java.lang.InterruptedException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
                            if (self != null) {
                                com.share.connect.wifip2p.WifiP2pService.this.createGroupInternal();
                            } else {
                                com.easy.logger.EasyLog.e(com.share.connect.wifip2p.WifiP2pService.TAG, "Device info is null.");
                                com.share.connect.wifip2p.WifiP2pService.this.notifyOpenFailed();
                            }
                        }
                    });
                    this.mReceiver.register(this, true);
                    this.mReceiver.setOnThisDeviceChangedListener(new com.share.connect.wifip2p.WifiP2pStateReceiver.OnThisDeviceChangedListener() { // from class: com.share.connect.wifip2p.WifiP2pService.3
                        @Override // com.share.connect.wifip2p.WifiP2pStateReceiver.OnThisDeviceChangedListener
                        public void onThisDeviceChanged(android.net.wifi.p2p.WifiP2pDevice device) {
                            com.share.connect.wifip2p.WifiP2pService.this.mLock.lock();
                            try {
                                if (com.share.connect.wifip2p.WifiP2pService.this.mChannel == null) {
                                    com.easy.logger.EasyLog.w(com.share.connect.wifip2p.WifiP2pService.TAG, "onThisDeviceChanged: mChannel is null, return!");
                                } else {
                                    com.easy.logger.EasyLog.d(com.share.connect.wifip2p.WifiP2pService.TAG, "Requesting device info...");
                                    com.share.connect.wifip2p.WifiP2pService.this.mP2pManager.requestDeviceInfo(com.share.connect.wifip2p.WifiP2pService.this.mChannel, new android.net.wifi.p2p.WifiP2pManager.DeviceInfoListener() { // from class: com.share.connect.wifip2p.WifiP2pService.3.1
                                        @Override // android.net.wifi.p2p.WifiP2pManager.DeviceInfoListener
                                        public void onDeviceInfoAvailable(android.net.wifi.p2p.WifiP2pDevice self) {
                                            if (self != null) {
                                                com.easy.logger.EasyLog.i(com.share.connect.wifip2p.WifiP2pService.TAG, "Device changed: " + self);
                                                com.share.connect.wifip2p.WifiP2pService.this.notifyDeviceChanged(self.deviceAddress);
                                            } else {
                                                com.easy.logger.EasyLog.e(com.share.connect.wifip2p.WifiP2pService.TAG, "Device info is null.");
                                            }
                                        }
                                    });
                                }
                            } finally {
                                com.share.connect.wifip2p.WifiP2pService.this.mLock.unlock();
                            }
                        }
                    });
                    return;
                } else {
                    this.mReceiver.setOnThisDeviceChangedListener(new com.share.connect.wifip2p.WifiP2pStateReceiver.OnThisDeviceChangedListener() { // from class: com.share.connect.wifip2p.WifiP2pService.4
                        @Override // com.share.connect.wifip2p.WifiP2pStateReceiver.OnThisDeviceChangedListener
                        public void onThisDeviceChanged(android.net.wifi.p2p.WifiP2pDevice device) throws java.lang.IllegalAccessException, java.lang.InterruptedException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
                            com.share.connect.wifip2p.WifiP2pService.this.mReceiver.setOnThisDeviceChangedListener(null);
                            com.share.connect.wifip2p.WifiP2pService.this.createGroupInternal();
                        }
                    });
                    this.mReceiver.register(this, true);
                    return;
                }
            }
            com.easy.logger.EasyLog.e(TAG, "P2pChannel is null");
            notifyOpenFailed();
        } catch (java.lang.Throwable th) {
            this.mLock.unlock();
            throw th;
        }
    }

    public void createWifiP2pGroup() throws java.lang.InterruptedException {
        if (this.mWifiManager.isWifiEnabled()) {
            initialize();
            return;
        }
        this.mWifiStateChangedReceiver = new android.content.BroadcastReceiver() { // from class: com.share.connect.wifip2p.WifiP2pService.5
            @Override // android.content.BroadcastReceiver
            public void onReceive(android.content.Context context, android.content.Intent intent) {
                int state = intent.getIntExtra(com.share.connect.wifip2p.WifiP2pService.EXTRA_WIFI_AP_STATE, 4);
                if (state == 3) {
                    com.share.connect.wifip2p.WifiP2pService.this.unregisterReceiver(this);
                    com.share.connect.wifip2p.WifiP2pService.this.initialize();
                }
            }
        };
        android.content.IntentFilter filter = new android.content.IntentFilter("android.net.wifi.WIFI_STATE_CHANGED");
        registerReceiver(this.mWifiStateChangedReceiver, filter);
        boolean isSuccess = this.mWifiManager.setWifiEnabled(true);
        if (!isSuccess) {
            com.easy.logger.EasyLog.e(TAG, "setWifiEnabled(true) failed, were hotspot or airplane mode activated?");
            notifyOpenFailed();
            close();
        }
    }

    public void connectGroupOwner(java.lang.String ssid, java.lang.String password, java.lang.String macAddress, int frequency) throws java.lang.IllegalAccessException, java.lang.InterruptedException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        com.easy.logger.EasyLog.i(TAG, "Connecting GO: " + ssid + ", mac=" + macAddress + ", frequency=" + frequency);
        if (android.text.TextUtils.isEmpty(macAddress)) {
            com.easy.logger.EasyLog.e(TAG, "Empty GO mac address.");
            notifyOnConnectFailed();
            return;
        }
        setJoinTimeout(true);
        this.mTargetGroupMacAddress = macAddress;
        boolean isConfigValid = (android.text.TextUtils.isEmpty(ssid) || android.text.TextUtils.isEmpty(password) || android.text.TextUtils.isEmpty(macAddress) || frequency == 0) ? false : true;
        com.share.connect.wifip2p.proxy.GroupInfo groupInfo = new com.share.connect.wifip2p.proxy.GroupInfo();
        groupInfo.setNetworkName(ssid).setPassphrase(password).setIsGroupOwner(false).setGroupOwner(macAddress).setFrequency(frequency);
        final android.net.wifi.p2p.WifiP2pConfig groupConfig = com.share.connect.wifip2p.proxy.WifiP2pConfigBuilderProxy.getConfig(groupInfo);
        if (isConfigValid && isAndroidQ() && groupConfig != null) {
            com.easy.logger.EasyLog.i(TAG, "Method selected: Q");
            resetP2pNetworks(new java.lang.Runnable() { // from class: com.share.connect.wifip2p.WifiP2pService.6
                @Override // java.lang.Runnable
                public void run() {
                    com.share.connect.utils.DebugTools.setCheckPoint("P2p-connectGroup");
                    com.share.connect.wifip2p.WifiP2pService.this.setupConnectListener();
                    com.share.connect.wifip2p.WifiP2pService.this.mP2pManager.connect(com.share.connect.wifip2p.WifiP2pService.this.mChannel, groupConfig, new com.share.connect.wifip2p.LogActionListener(com.share.connect.wifip2p.WifiP2pService.TAG, "Connect group on Q") { // from class: com.share.connect.wifip2p.WifiP2pService.6.1
                        @Override // com.share.connect.wifip2p.LogActionListener, android.net.wifi.p2p.WifiP2pManager.ActionListener
                        public void onFailure(int reason) throws java.lang.InterruptedException {
                            super.onFailure(reason);
                            com.share.connect.wifip2p.WifiP2pService.this.reset();
                            com.share.connect.wifip2p.WifiP2pService.this.notifyOnConnectFailed();
                        }
                    });
                }
            });
            return;
        }
        com.easy.logger.EasyLog.i(TAG, "Method selected: Classic");
        com.share.connect.wifip2p.WifiP2pService.RescanRunner rescanRunner = new com.share.connect.wifip2p.WifiP2pService.RescanRunner();
        this.mRescanRunner = rescanRunner;
        this.mMainHandler.postDelayed(rescanRunner, 5000L);
        resetP2pNetworks(new java.lang.Runnable() { // from class: com.share.connect.wifip2p.WifiP2pService.7
            @Override // java.lang.Runnable
            public void run() {
                com.share.connect.utils.DebugTools.setCheckPoint("P2p-discoverPeer");
                com.share.connect.wifip2p.WifiP2pService.this.discoverForTarget(false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void discoverForTarget(boolean isRetry) {
        stopPeerDiscovery();
        this.mMainHandler.postDelayed(new java.lang.Runnable() { // from class: com.share.connect.wifip2p.WifiP2pService.8
            @Override // java.lang.Runnable
            public void run() {
                com.share.connect.wifip2p.WifiP2pService.this.mReceiver.setOnPeersChangedListener(new com.share.connect.wifip2p.WifiP2pStateReceiver.OnPeersChangedListener() { // from class: com.share.connect.wifip2p.WifiP2pService.8.1
                    @Override // com.share.connect.wifip2p.WifiP2pStateReceiver.OnPeersChangedListener
                    public void onPeersChanged(android.net.wifi.p2p.WifiP2pDeviceList deviceList) {
                        android.net.wifi.p2p.WifiP2pDevice target = deviceList.get(com.share.connect.wifip2p.WifiP2pService.this.mTargetGroupMacAddress);
                        if (target != null) {
                            com.share.connect.wifip2p.WifiP2pService.this.mMainHandler.removeCallbacks(com.share.connect.wifip2p.WifiP2pService.this.mRescanRunner);
                            com.share.connect.wifip2p.WifiP2pService.this.mReceiver.setOnPeersChangedListener(null);
                            com.share.connect.utils.DebugTools.check("P2p-discoverPeer");
                            com.share.connect.wifip2p.WifiP2pService.this.connectP2pDevice(target);
                        }
                    }
                });
                com.share.connect.wifip2p.WifiP2pService.this.mP2pManager.discoverPeers(com.share.connect.wifip2p.WifiP2pService.this.mChannel, new com.share.connect.wifip2p.LogActionListener(com.share.connect.wifip2p.WifiP2pService.TAG, "Discover peers") { // from class: com.share.connect.wifip2p.WifiP2pService.8.2
                    @Override // com.share.connect.wifip2p.LogActionListener, android.net.wifi.p2p.WifiP2pManager.ActionListener
                    public void onFailure(int reason) throws java.lang.InterruptedException {
                        super.onFailure(reason);
                        com.share.connect.wifip2p.WifiP2pService.this.mMainHandler.removeCallbacks(com.share.connect.wifip2p.WifiP2pService.this.mRescanRunner);
                        com.share.connect.wifip2p.WifiP2pService.this.reset();
                        com.share.connect.wifip2p.WifiP2pService.this.notifyOnConnectFailed();
                    }
                });
            }
        }, isRetry ? 500L : 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectP2pDevice(android.net.wifi.p2p.WifiP2pDevice device) {
        java.lang.String str = "Found target device: " + device.deviceAddress;
        java.lang.String str2 = TAG;
        com.easy.logger.EasyLog.i(TAG, str);
        com.share.connect.utils.DebugTools.setCheckPoint("P2p-connectGroup");
        android.net.wifi.p2p.WifiP2pConfig config = new android.net.wifi.p2p.WifiP2pConfig();
        config.deviceAddress = device.deviceAddress;
        setupConnectListener();
        this.mP2pManager.connect(this.mChannel, config, new com.share.connect.wifip2p.LogActionListener(str2, "Connect device: " + config.deviceAddress) { // from class: com.share.connect.wifip2p.WifiP2pService.9
            @Override // com.share.connect.wifip2p.LogActionListener, android.net.wifi.p2p.WifiP2pManager.ActionListener
            public void onFailure(int reason) throws java.lang.InterruptedException {
                super.onFailure(reason);
                com.share.connect.wifip2p.WifiP2pService.this.reset();
                com.share.connect.wifip2p.WifiP2pService.this.notifyOnConnectFailed();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setJoinTimeout(boolean enable) {
        com.easy.logger.EasyLog.i(TAG, "setJoinTimeout: " + enable);
        if (enable) {
            this.mMainHandler.postDelayed(this.mJoinStopper, 20000L);
        } else {
            this.mMainHandler.removeCallbacks(this.mJoinStopper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAcceptTimeout(boolean enable) {
        com.easy.logger.EasyLog.i(TAG, "setAcceptTimeout: " + enable);
        if (isAcceptTimeoutPending()) {
            this.mMainHandler.removeCallbacks(this.mAcceptStopper);
        }
        if (enable) {
            this.mMainHandler.postDelayed(this.mAcceptStopper, 30000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isAcceptTimeoutPending() {
        return this.mMainHandler.hasCallbacks(this.mAcceptStopper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCloseApListenerTimeout(boolean enable) {
        com.easy.logger.EasyLog.i(TAG, "setCloseApListenerTimeout: " + enable);
        if (isCloseApTimeoutPending()) {
            this.mMainHandler.removeCallbacks(this.mCloseApStopper);
        }
        if (enable) {
            if (this.isRegisterApStateChangedListener.compareAndSet(false, true)) {
                android.content.IntentFilter filter = new android.content.IntentFilter(WIFI_AP_STATE_CHANGED_ACTION);
                registerReceiver(this.mApStateChangedReceiver, filter);
            }
            this.mMainHandler.postDelayed(this.mCloseApStopper, 3000L);
            return;
        }
        if (this.isRegisterApStateChangedListener.compareAndSet(true, false)) {
            try {
                unregisterReceiver(this.mApStateChangedReceiver);
            } catch (java.lang.Exception e) {
            }
        }
    }

    private boolean isCloseApTimeoutPending() {
        return this.mMainHandler.hasCallbacks(this.mCloseApStopper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopPeerDiscovery() {
        stopPeerDiscovery(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopPeerDiscovery(@androidx.annotation.Nullable android.net.wifi.p2p.WifiP2pManager.ActionListener listener) {
        com.easy.logger.EasyLog.i(TAG, "stopPeerDiscovery...");
        this.mReceiver.setOnPeersChangedListener(null);
        if (this.mChannel != null) {
            if (listener == null) {
                listener = new com.share.connect.wifip2p.LogActionListener(TAG, "Stop peer discovery");
            }
            this.mP2pManager.stopPeerDiscovery(this.mChannel, listener);
        }
    }

    public void resetP2pNetworks() throws java.lang.InterruptedException {
        this.mIsGroupCreated = false;
        resetP2pNetworks(null);
    }

    private void resetP2pNetworks(@androidx.annotation.Nullable final java.lang.Runnable actionAfter) throws java.lang.InterruptedException {
        com.easy.logger.EasyLog.i(TAG, "resetP2pNetworks...");
        java.lang.Thread thread = this.mResetThread;
        if (thread != null) {
            thread.interrupt();
            try {
                this.mResetThread.join(50L);
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(TAG, "Wait last reset thread error.", e);
            }
            this.mResetThread = null;
        }
        java.lang.Thread thread2 = new java.lang.Thread(new java.lang.Runnable() { // from class: com.share.connect.wifip2p.WifiP2pService.10
            @Override // java.lang.Runnable
            public void run() throws java.lang.InterruptedException {
                if (com.share.connect.wifip2p.WifiP2pService.this.mChannel != null) {
                    java.util.concurrent.TimeUnit latchWaitingUnit = java.util.concurrent.TimeUnit.SECONDS;
                    try {
                        java.util.concurrent.CountDownLatch latch = new java.util.concurrent.CountDownLatch(1);
                        com.share.connect.wifip2p.WifiP2pService.this.stopPeerDiscovery(new com.share.connect.wifip2p.LatchActionListener(com.share.connect.wifip2p.WifiP2pService.TAG, "Stop peer discovery", latch));
                        boolean isCountdown = latch.await(5L, latchWaitingUnit);
                        if (!isCountdown) {
                            com.easy.logger.EasyLog.w(com.share.connect.wifip2p.WifiP2pService.TAG, "Stop peer discovery timeout.");
                        }
                        com.easy.logger.EasyLog.d(com.share.connect.wifip2p.WifiP2pService.TAG, "Removing group...");
                        java.util.concurrent.CountDownLatch latch2 = new java.util.concurrent.CountDownLatch(1);
                        com.share.connect.wifip2p.WifiP2pService.this.mP2pManager.removeGroup(com.share.connect.wifip2p.WifiP2pService.this.mChannel, new com.share.connect.wifip2p.LatchActionListener(com.share.connect.wifip2p.WifiP2pService.TAG, "Remove group", latch2));
                        boolean isCountdown2 = latch2.await(5L, latchWaitingUnit);
                        if (!isCountdown2) {
                            com.easy.logger.EasyLog.w(com.share.connect.wifip2p.WifiP2pService.TAG, "Remove group timeout.");
                        }
                        com.easy.logger.EasyLog.d(com.share.connect.wifip2p.WifiP2pService.TAG, "Reset p2p channel...");
                        java.util.concurrent.CountDownLatch latch3 = new java.util.concurrent.CountDownLatch(1);
                        boolean isSuccess = com.share.connect.wifip2p.proxy.WifiP2pManagerProxy.setP2pChannel(com.share.connect.wifip2p.WifiP2pService.this.mP2pManager, com.share.connect.wifip2p.WifiP2pService.this.mChannel, 0, new com.share.connect.wifip2p.LatchActionListener(com.share.connect.wifip2p.WifiP2pService.TAG, "Reset channel", latch3));
                        if (isSuccess) {
                            boolean isCountdown3 = latch3.await(5L, latchWaitingUnit);
                            if (!isCountdown3) {
                                com.easy.logger.EasyLog.w(com.share.connect.wifip2p.WifiP2pService.TAG, "Reset p2p channel timeout.");
                            }
                        }
                        com.easy.logger.EasyLog.d(com.share.connect.wifip2p.WifiP2pService.TAG, "Cancel invited requests...");
                        java.util.concurrent.CountDownLatch latch4 = new java.util.concurrent.CountDownLatch(1);
                        com.share.connect.wifip2p.WifiP2pService.this.mP2pManager.cancelConnect(com.share.connect.wifip2p.WifiP2pService.this.mChannel, new com.share.connect.wifip2p.LatchActionListener(com.share.connect.wifip2p.WifiP2pService.TAG, "Cancel invited requests", latch4));
                        boolean isCountdown4 = latch4.await(5L, latchWaitingUnit);
                        if (!isCountdown4) {
                            com.easy.logger.EasyLog.w(com.share.connect.wifip2p.WifiP2pService.TAG, "Cancel invited requests timeout.");
                        }
                        com.share.connect.wifip2p.proxy.WifiP2pManagerProxy.deleteAllPersistentGroup(com.share.connect.wifip2p.WifiP2pService.this.mP2pManager, com.share.connect.wifip2p.WifiP2pService.this.mChannel);
                    } catch (java.lang.Exception e2) {
                        com.easy.logger.EasyLog.e(com.share.connect.wifip2p.WifiP2pService.TAG, "Latch await failed.", e2);
                    }
                } else {
                    com.easy.logger.EasyLog.w(com.share.connect.wifip2p.WifiP2pService.TAG, "Channel is null, resetP2pNetworks is not executable");
                }
                if (actionAfter != null) {
                    com.share.connect.wifip2p.WifiP2pService.this.mMainHandler.post(actionAfter);
                }
            }
        }, "Reset networks");
        this.mResetThread = thread2;
        thread2.start();
        this.mGroupInfoNotifier = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reset() throws java.lang.InterruptedException {
        com.easy.logger.EasyLog.i(TAG, "reset...");
        this.mReceiver.setOnPeersChangedListener(null);
        this.mReceiver.setOnConnectionChangedListener(null);
        if (!isAndroidQ()) {
            this.mReceiver.setOnThisDeviceChangedListener(null);
        }
        this.mTargetGroupMacAddress = null;
        setJoinTimeout(false);
        setAcceptTimeout(false);
        setCloseApListenerTimeout(false);
        resetP2pNetworks();
    }

    public void registerWifiP2pObserver(com.share.connect.wifip2p.WifiP2pObserver observer) {
        synchronized (this.mObservers) {
            if (!this.mObservers.contains(observer)) {
                this.mObservers.add(observer);
            }
        }
    }

    public void unregisterWifiP2pObserver(com.share.connect.wifip2p.WifiP2pObserver observer) {
        synchronized (this.mObservers) {
            this.mObservers.remove(observer);
        }
    }

    @com.android.tools.r8.annotations.SynthesizedClassMap({com.share.connect.wifip2p.$$Lambda$WifiP2pService$11$rPv6W1TAEFYkzKF1lg770abe4ZU.class})
    /* renamed from: com.share.connect.wifip2p.WifiP2pService$11, reason: invalid class name */
    class AnonymousClass11 implements com.share.connect.wifip2p.WifiP2pStateReceiver.OnConnectionChangedListener {
        final /* synthetic */ com.share.connect.wifip2p.proxy.GroupInfo val$groupProxy;

        AnonymousClass11(com.share.connect.wifip2p.proxy.GroupInfo groupInfo) {
            this.val$groupProxy = groupInfo;
        }

        @Override // com.share.connect.wifip2p.WifiP2pStateReceiver.OnConnectionChangedListener
        public void onConnectionChanged(android.net.wifi.p2p.WifiP2pInfo p2pInfo, final android.net.wifi.p2p.WifiP2pGroup wifiP2pGroup, android.net.NetworkInfo networkInfo) {
            if (p2pInfo != null && p2pInfo.groupFormed && p2pInfo.isGroupOwner && wifiP2pGroup != null) {
                if (com.share.connect.wifip2p.WifiP2pService.this.isAndroidQ()) {
                    com.share.connect.wifip2p.WifiP2pService.this.mP2pManager.requestGroupInfo(com.share.connect.wifip2p.WifiP2pService.this.mChannel, new com.share.connect.wifip2p.WifiP2pService.AnonymousClass11.AnonymousClass1());
                } else {
                    com.share.connect.utils.DebugTools.check("P2p-createGroup");
                    com.share.connect.wifip2p.WifiP2pService wifiP2pService = com.share.connect.wifip2p.WifiP2pService.this;
                    final com.share.connect.wifip2p.proxy.GroupInfo groupInfo = this.val$groupProxy;
                    wifiP2pService.mGroupInfoNotifier = new java.lang.Runnable() { // from class: com.share.connect.wifip2p.-$$Lambda$WifiP2pService$11$rPv6W1TAEFYkzKF1lg770abe4ZU
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.lambda$onConnectionChanged$0$WifiP2pService$11(wifiP2pGroup, groupInfo);
                        }
                    };
                    com.share.connect.wifip2p.WifiP2pService.this.mGroupInfoNotifier.run();
                }
                com.share.connect.utils.DebugTools.setCheckPoint("P2p-clientJoin");
                com.share.connect.wifip2p.WifiP2pService.this.mReceiver.setOnConnectionChangedListener(new com.share.connect.wifip2p.WifiP2pStateReceiver.OnConnectionChangedListener() { // from class: com.share.connect.wifip2p.WifiP2pService.11.2
                    @Override // com.share.connect.wifip2p.WifiP2pStateReceiver.OnConnectionChangedListener
                    public void onConnectionChanged(android.net.wifi.p2p.WifiP2pInfo p2pInfo2, android.net.wifi.p2p.WifiP2pGroup wifiP2pGroup2, android.net.NetworkInfo networkInfo2) {
                        boolean hasValidClient = false;
                        if (wifiP2pGroup2 != null) {
                            hasValidClient = com.share.connect.wifip2p.WifiP2pService.this.findValidClient(wifiP2pGroup2.getClientList());
                            com.easy.logger.EasyLog.d(com.share.connect.wifip2p.WifiP2pService.TAG, "hasValidClient=" + hasValidClient + ", clientConnected=" + com.share.connect.wifip2p.WifiP2pService.this.mIsClientConnected);
                        }
                        if (hasValidClient) {
                            com.share.connect.wifip2p.WifiP2pService.this.setAcceptTimeout(false);
                            if (!com.share.connect.wifip2p.WifiP2pService.this.mIsClientConnected && p2pInfo2 != null) {
                                com.share.connect.wifip2p.WifiP2pService.this.mIsClientConnected = true;
                                com.share.connect.utils.DebugTools.check("P2p-clientJoin");
                                com.share.connect.wifip2p.WifiP2pService.this.notifyOnConnected();
                                return;
                            }
                            return;
                        }
                        if (!com.share.connect.wifip2p.WifiP2pService.this.isAcceptTimeoutPending()) {
                            if (com.share.connect.wifip2p.WifiP2pService.this.mIsClientConnected) {
                                com.share.connect.wifip2p.WifiP2pService.this.mIsClientConnected = false;
                                com.share.connect.wifip2p.WifiP2pService.this.notifyOnDisconnected();
                                return;
                            }
                            return;
                        }
                        com.easy.logger.EasyLog.d(com.share.connect.wifip2p.WifiP2pService.TAG, "ignored acceptance timeout");
                    }
                });
            }
        }

        @com.android.tools.r8.annotations.SynthesizedClassMap({com.share.connect.wifip2p.$$Lambda$WifiP2pService$11$1$dJ41EXowppSc03ws65cPHhznzYY.class})
        /* renamed from: com.share.connect.wifip2p.WifiP2pService$11$1, reason: invalid class name */
        class AnonymousClass1 implements android.net.wifi.p2p.WifiP2pManager.GroupInfoListener {
            AnonymousClass1() {
            }

            @Override // android.net.wifi.p2p.WifiP2pManager.GroupInfoListener
            public void onGroupInfoAvailable(final android.net.wifi.p2p.WifiP2pGroup group) {
                com.easy.logger.EasyLog.d(com.share.connect.wifip2p.WifiP2pService.TAG, "Actually group: " + group);
                if (group != null) {
                    com.share.connect.utils.DebugTools.check("P2p-createGroup");
                    com.share.connect.wifip2p.WifiP2pService wifiP2pService = com.share.connect.wifip2p.WifiP2pService.this;
                    final com.share.connect.wifip2p.proxy.GroupInfo groupInfo = com.share.connect.wifip2p.WifiP2pService.AnonymousClass11.this.val$groupProxy;
                    wifiP2pService.mGroupInfoNotifier = new java.lang.Runnable() { // from class: com.share.connect.wifip2p.-$$Lambda$WifiP2pService$11$1$dJ41EXowppSc03ws65cPHhznzYY
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.lambda$onGroupInfoAvailable$0$WifiP2pService$11$1(group, groupInfo);
                        }
                    };
                    com.share.connect.wifip2p.WifiP2pService.this.mGroupInfoNotifier.run();
                    return;
                }
                com.easy.logger.EasyLog.w(com.share.connect.wifip2p.WifiP2pService.TAG, "Group in broadcast isn't null but request return null.");
            }

            public /* synthetic */ void lambda$onGroupInfoAvailable$0$WifiP2pService$11$1(android.net.wifi.p2p.WifiP2pGroup group, com.share.connect.wifip2p.proxy.GroupInfo groupProxy) {
                com.share.connect.wifip2p.WifiP2pService.this.notifyOnGroupCreated(group, groupProxy.getFrequency());
            }
        }

        public /* synthetic */ void lambda$onConnectionChanged$0$WifiP2pService$11(android.net.wifi.p2p.WifiP2pGroup wifiP2pGroup, com.share.connect.wifip2p.proxy.GroupInfo groupProxy) {
            com.share.connect.wifip2p.WifiP2pService.this.notifyOnGroupCreated(wifiP2pGroup, groupProxy.getFrequency());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupGroupListener(com.share.connect.wifip2p.proxy.GroupInfo groupProxy) {
        this.mIsClientConnected = false;
        this.mReceiver.setOnConnectionChangedListener(new com.share.connect.wifip2p.WifiP2pService.AnonymousClass11(groupProxy));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupConnectListener() {
        this.mReceiver.setOnConnectionChangedListener(new com.share.connect.wifip2p.WifiP2pStateReceiver.OnConnectionChangedListener() { // from class: com.share.connect.wifip2p.WifiP2pService.12
            private boolean isConnected = false;

            @Override // com.share.connect.wifip2p.WifiP2pStateReceiver.OnConnectionChangedListener
            public void onConnectionChanged(android.net.wifi.p2p.WifiP2pInfo p2pInfo, android.net.wifi.p2p.WifiP2pGroup wifiP2pGroup, android.net.NetworkInfo networkInfo) throws java.lang.InterruptedException {
                if (!this.isConnected && p2pInfo != null && p2pInfo.groupFormed && !p2pInfo.isGroupOwner && wifiP2pGroup != null && android.text.TextUtils.equals(wifiP2pGroup.getOwner().deviceAddress, com.share.connect.wifip2p.WifiP2pService.this.mTargetGroupMacAddress)) {
                    this.isConnected = true;
                    com.share.connect.wifip2p.WifiP2pService.this.stopPeerDiscovery();
                    com.share.connect.wifip2p.WifiP2pService.this.setJoinTimeout(false);
                    com.share.connect.wifip2p.WifiP2pService.this.notifyOnConnectedWhenReachable(p2pInfo.groupOwnerAddress, wifiP2pGroup.getInterface(), p2pInfo.isGroupOwner);
                }
                if (p2pInfo != null && this.isConnected && !p2pInfo.groupFormed) {
                    this.isConnected = false;
                    com.share.connect.wifip2p.WifiP2pService.this.reset();
                    com.share.connect.wifip2p.WifiP2pService.this.notifyOnDisconnected();
                }
                if (networkInfo == null) {
                    com.easy.logger.EasyLog.w(com.share.connect.wifip2p.WifiP2pService.TAG, "NetworkInfo is null FAILED");
                    com.share.connect.wifip2p.WifiP2pService.this.reset();
                    com.share.connect.wifip2p.WifiP2pService.this.notifyOnConnectFailed();
                    return;
                }
                java.lang.String networkTypeName = networkInfo.getTypeName();
                if (!android.text.TextUtils.isEmpty(networkTypeName) && networkTypeName.toUpperCase().contains("P2P") && networkInfo.getState() == android.net.NetworkInfo.State.DISCONNECTED && networkInfo.getDetailedState() == android.net.NetworkInfo.DetailedState.FAILED) {
                    if (!this.isConnected) {
                        com.easy.logger.EasyLog.w(com.share.connect.wifip2p.WifiP2pService.TAG, "NetworkInfo.getDetailedState(): FAILED");
                        com.share.connect.wifip2p.WifiP2pService.this.reset();
                        com.share.connect.wifip2p.WifiP2pService.this.notifyOnConnectFailed();
                    } else {
                        this.isConnected = false;
                        com.share.connect.wifip2p.WifiP2pService.this.reset();
                        com.share.connect.wifip2p.WifiP2pService.this.notifyOnDisconnected();
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createGroupInternal() throws java.lang.IllegalAccessException, java.lang.InterruptedException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        if (needWaitCloseTethering()) {
            com.easy.logger.EasyLog.w(TAG, "need wait tether closed");
            return;
        }
        int preferChannel = com.share.connect.wifip2p.WifiUtils.selectChannel(this.mPreferBand, this.mPreferChannel, this.mWifiManager);
        int frequency = com.share.connect.wifip2p.WifiUtils.getFrequencyByChannel(preferChannel);
        if (!isAndroidQ() && preferChannel == 0) {
            preferChannel = 36;
        }
        final com.share.connect.wifip2p.proxy.GroupInfo groupInfo = new com.share.connect.wifip2p.proxy.GroupInfo();
        groupInfo.setNetworkName("DIRECT-vs-" + java.util.UUID.randomUUID().toString().substring(0, 6).toUpperCase());
        groupInfo.setPassphrase(java.util.UUID.randomUUID().toString().substring(0, 8));
        groupInfo.setFrequency(frequency);
        groupInfo.setIsGroupOwner(true);
        if (frequency == 0) {
            groupInfo.setBand(2);
        }
        final android.net.wifi.p2p.WifiP2pConfig groupConfig = com.share.connect.wifip2p.proxy.WifiP2pConfigBuilderProxy.getConfig(groupInfo);
        final int actualChannel = preferChannel;
        resetP2pNetworks(new java.lang.Runnable() { // from class: com.share.connect.wifip2p.WifiP2pService.13
            @Override // java.lang.Runnable
            public void run() throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
                com.share.connect.utils.DebugTools.setCheckPoint("P2p-createGroup");
                com.share.connect.wifip2p.WifiP2pService.this.setupGroupListener(groupInfo);
                java.lang.String str = com.share.connect.wifip2p.WifiP2pService.TAG;
                final android.net.wifi.p2p.WifiP2pManager.ActionListener createGroupActionListener = new com.share.connect.wifip2p.LogActionListener(str, "Create group") { // from class: com.share.connect.wifip2p.WifiP2pService.13.1
                    @Override // com.share.connect.wifip2p.LogActionListener, android.net.wifi.p2p.WifiP2pManager.ActionListener
                    public void onFailure(int reason) throws java.lang.InterruptedException {
                        super.onFailure(reason);
                        com.share.connect.wifip2p.WifiP2pService.this.resetP2pNetworks();
                        com.share.connect.wifip2p.WifiP2pService.this.notifyCreateGroupFailed();
                    }
                };
                if (com.share.connect.wifip2p.WifiP2pService.this.isAndroidQ() && groupConfig != null) {
                    com.easy.logger.EasyLog.i(com.share.connect.wifip2p.WifiP2pService.TAG, "Method selected: Q");
                    com.share.connect.wifip2p.WifiP2pService.this.mP2pManager.createGroup(com.share.connect.wifip2p.WifiP2pService.this.mChannel, groupConfig, createGroupActionListener);
                } else {
                    com.easy.logger.EasyLog.i(com.share.connect.wifip2p.WifiP2pService.TAG, "Method selected: Classic");
                    com.share.connect.wifip2p.proxy.WifiP2pManagerProxy.setP2pChannel(com.share.connect.wifip2p.WifiP2pService.this.mP2pManager, com.share.connect.wifip2p.WifiP2pService.this.mChannel, actualChannel, new com.share.connect.wifip2p.LogActionListener(str, "Set channel to " + actualChannel) { // from class: com.share.connect.wifip2p.WifiP2pService.13.2
                        @Override // com.share.connect.wifip2p.LogActionListener, android.net.wifi.p2p.WifiP2pManager.ActionListener
                        public void onSuccess() {
                            super.onSuccess();
                            com.share.connect.wifip2p.WifiP2pService.this.mP2pManager.createGroup(com.share.connect.wifip2p.WifiP2pService.this.mChannel, createGroupActionListener);
                        }

                        @Override // com.share.connect.wifip2p.LogActionListener, android.net.wifi.p2p.WifiP2pManager.ActionListener
                        public void onFailure(int reason) {
                            super.onFailure(reason);
                            groupInfo.setFrequency(0);
                            com.share.connect.wifip2p.WifiP2pService.this.mP2pManager.createGroup(com.share.connect.wifip2p.WifiP2pService.this.mChannel, createGroupActionListener);
                        }
                    });
                }
            }
        });
    }

    private void notifyOpenSuccess() {
        synchronized (this.mObservers) {
            for (com.share.connect.wifip2p.WifiP2pObserver observer : this.mObservers) {
                try {
                    observer.onOpenSuccess();
                } catch (android.os.RemoteException e) {
                    com.easy.logger.EasyLog.e(TAG, "Observer.onOpenSuccess() failed.", e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyOpenFailed() {
        synchronized (this.mObservers) {
            for (com.share.connect.wifip2p.WifiP2pObserver observer : this.mObservers) {
                try {
                    observer.onOpenFailed();
                } catch (android.os.RemoteException e) {
                    com.easy.logger.EasyLog.e(TAG, "Observer.onOpenFailed() failed.", e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyDeviceChanged(java.lang.String localMacAddress) {
        synchronized (this.mObservers) {
            for (com.share.connect.wifip2p.WifiP2pObserver observer : this.mObservers) {
                try {
                    observer.onDeviceChanged(localMacAddress);
                } catch (android.os.RemoteException e) {
                    com.easy.logger.EasyLog.e(TAG, "Observer.onDeviceChanged(" + localMacAddress + ") failed.", e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyOnGroupCreated(android.net.wifi.p2p.WifiP2pGroup group, int frequency) {
        synchronized (this.mObservers) {
            for (com.share.connect.wifip2p.WifiP2pObserver observer : this.mObservers) {
                try {
                    observer.onGroupCreated(group, frequency);
                } catch (android.os.RemoteException e) {
                    com.easy.logger.EasyLog.e(TAG, "Observer.onGroupCreated(...) failed.", e);
                }
            }
        }
    }

    public void notifyOnConnected() {
        synchronized (this.mObservers) {
            for (com.share.connect.wifip2p.WifiP2pObserver observer : this.mObservers) {
                try {
                    observer.onConnected();
                } catch (android.os.RemoteException e) {
                    com.easy.logger.EasyLog.e(TAG, "Observer.onConnect() failed.", e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyOnConnectedWhenReachable(final java.net.InetAddress groupOwnerAddress, final java.lang.String iface, boolean isOwner) {
        com.share.connect.utils.WorkThread.submit(new java.lang.Runnable() { // from class: com.share.connect.wifip2p.WifiP2pService.14
            @Override // java.lang.Runnable
            public void run() throws java.lang.InterruptedException {
                try {
                    java.lang.String groupAddress = groupOwnerAddress.getHostAddress();
                    java.lang.String localAddress = com.share.connect.wifip2p.NetworkInterfaceUtils.getHostAddressByInterface(java.net.NetworkInterface.getByName(iface));
                    com.easy.logger.EasyLog.d(com.share.connect.wifip2p.WifiP2pService.TAG, "Group owner address: " + groupAddress + ", local address: " + localAddress);
                    boolean isConnected = false;
                    int i = 0;
                    while (true) {
                        if (i >= 10) {
                            break;
                        }
                        if (groupOwnerAddress.isReachable(com.ucar.vehiclesdk.audio.UCarAudioManager.AudioPlayerControl.MAX_ADJUST_BUFFERING_STEP_MS)) {
                            com.easy.logger.EasyLog.d(com.share.connect.wifip2p.WifiP2pService.TAG, "isReachable=true, ready to notifyOnConnected.");
                            com.share.connect.utils.DebugTools.check("P2p-connectGroup");
                            com.share.connect.wifip2p.WifiP2pService.this.notifyOnConnected();
                            isConnected = true;
                            break;
                        }
                        com.easy.logger.EasyLog.w(com.share.connect.wifip2p.WifiP2pService.TAG, "isReachable=false, waiting...");
                        java.lang.Thread.sleep(200L);
                        i++;
                    }
                    if (!isConnected) {
                        com.easy.logger.EasyLog.e(com.share.connect.wifip2p.WifiP2pService.TAG, "Network can't reach.");
                        com.share.connect.wifip2p.WifiP2pService.this.notifyOnConnectFailed();
                    }
                } catch (java.io.IOException | java.lang.InterruptedException e) {
                    com.easy.logger.EasyLog.e(com.share.connect.wifip2p.WifiP2pService.TAG, "Checking isReachable exception", e);
                    com.share.connect.wifip2p.WifiP2pService.this.notifyOnConnectFailed();
                }
            }
        }, "Check address reachable");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyOnDisconnected() {
        synchronized (this.mObservers) {
            for (com.share.connect.wifip2p.WifiP2pObserver observer : this.mObservers) {
                try {
                    if (this.mWifiManager.isWifiEnabled()) {
                        observer.onDisconnected(false);
                    } else {
                        observer.onDisconnected(true);
                    }
                } catch (android.os.RemoteException e) {
                    com.easy.logger.EasyLog.e(TAG, "Observer.onDisconnected() failed.", e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyCreateGroupFailed() {
        synchronized (this.mObservers) {
            for (com.share.connect.wifip2p.WifiP2pObserver observer : this.mObservers) {
                try {
                    observer.onCreateGroupFailed();
                } catch (android.os.RemoteException e) {
                    com.easy.logger.EasyLog.e(TAG, "Observer.onAcceptFailed() failed.", e);
                }
            }
        }
    }

    private void notifyOnAcceptFailed() {
        synchronized (this.mObservers) {
            for (com.share.connect.wifip2p.WifiP2pObserver observer : this.mObservers) {
                try {
                    observer.onAcceptFailed();
                } catch (android.os.RemoteException e) {
                    com.easy.logger.EasyLog.e(TAG, "Observer.onAcceptFailed() failed.", e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyOnConnectFailed() {
        synchronized (this.mObservers) {
            for (com.share.connect.wifip2p.WifiP2pObserver observer : this.mObservers) {
                try {
                    observer.onConnectFailed();
                } catch (android.os.RemoteException e) {
                    com.easy.logger.EasyLog.e(TAG, "Observer.onConnectFailed() failed.", e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isAndroidQ() {
        com.easy.logger.EasyLog.i(TAG, "Build.VERSION.SDK_INT=" + android.os.Build.VERSION.SDK_INT);
        return android.os.Build.VERSION.SDK_INT > 28;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.android.tools.r8.annotations.SynthesizedClassMap({com.share.connect.wifip2p.$$Lambda$WifiP2pService$WifiP2pStub$TIReZ7u9hDtbZ58jj65CbD4dDeA.class})
    class WifiP2pStub extends com.share.connect.wifip2p.IWifiP2p.Stub {
        private WifiP2pStub() {
        }

        @Override // com.share.connect.wifip2p.IWifiP2p
        public void open() {
            com.share.connect.wifip2p.WifiP2pService.this.open();
        }

        @Override // com.share.connect.wifip2p.IWifiP2p
        public void close() throws java.lang.InterruptedException {
            com.share.connect.wifip2p.WifiP2pService.this.close();
        }

        @Override // com.share.connect.wifip2p.IWifiP2p
        public void createGroupForClient(int preferBand, java.lang.String clientMacAddress, int channel) {
            com.easy.logger.EasyLog.i(com.share.connect.wifip2p.WifiP2pService.TAG, "Creating group for client: " + preferBand + ", " + clientMacAddress);
            com.share.connect.wifip2p.WifiP2pService.this.mPreferBand = preferBand;
            com.share.connect.wifip2p.WifiP2pService.this.mPreferChannel = channel;
            com.share.connect.wifip2p.WifiP2pService.this.setAcceptTimeout(true);
            if (com.share.connect.wifip2p.WifiP2pService.this.mGroupInfoNotifier == null) {
                if (!com.share.connect.wifip2p.WifiP2pService.this.mIsGroupCreated) {
                    com.share.connect.wifip2p.WifiP2pService.this.mIsGroupCreated = true;
                    new java.lang.Thread(new java.lang.Runnable() { // from class: com.share.connect.wifip2p.-$$Lambda$WifiP2pService$WifiP2pStub$TIReZ7u9hDtbZ58jj65CbD4dDeA
                        @Override // java.lang.Runnable
                        public final void run() throws java.lang.InterruptedException {
                            this.f$0.lambda$createGroupForClient$0$WifiP2pService$WifiP2pStub();
                        }
                    }).start();
                    return;
                } else {
                    com.easy.logger.EasyLog.i(com.share.connect.wifip2p.WifiP2pService.TAG, "createWifiP2pGroup func has been called, but Don't receive p2p broadcast!");
                    return;
                }
            }
            com.easy.logger.EasyLog.i(com.share.connect.wifip2p.WifiP2pService.TAG, "reuse existing Wifi p2p group");
            com.share.connect.wifip2p.WifiP2pService.this.mGroupInfoNotifier.run();
        }

        public /* synthetic */ void lambda$createGroupForClient$0$WifiP2pService$WifiP2pStub() throws java.lang.InterruptedException {
            com.share.connect.wifip2p.WifiP2pService.this.createWifiP2pGroup();
        }

        @Override // com.share.connect.wifip2p.IWifiP2p
        public void connectGroupOwner(java.lang.String ssid, java.lang.String password, java.lang.String address, int frequency) throws java.lang.IllegalAccessException, java.lang.InterruptedException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
            com.share.connect.wifip2p.WifiP2pService.this.connectGroupOwner(ssid, password, address, frequency);
        }

        @Override // com.share.connect.wifip2p.IWifiP2p
        public void cancelConnect() throws java.lang.InterruptedException {
            com.share.connect.wifip2p.WifiP2pService.this.setJoinTimeout(false);
            com.share.connect.wifip2p.WifiP2pService.this.setAcceptTimeout(false);
            com.share.connect.wifip2p.WifiP2pService.this.setCloseApListenerTimeout(false);
            com.share.connect.wifip2p.WifiP2pService.this.resetP2pNetworks();
        }

        @Override // com.share.connect.wifip2p.IWifiP2p
        public boolean isUserClose() {
            return !com.share.connect.wifip2p.WifiP2pService.this.mWifiManager.isWifiEnabled();
        }

        @Override // com.share.connect.wifip2p.IWifiP2p
        public void registerWifiP2pObserver(com.share.connect.wifip2p.WifiP2pObserver observer) {
            com.share.connect.wifip2p.WifiP2pService.this.registerWifiP2pObserver(observer);
        }

        @Override // com.share.connect.wifip2p.IWifiP2p
        public void unregisterWifiP2pObserver(com.share.connect.wifip2p.WifiP2pObserver observer) {
            com.share.connect.wifip2p.WifiP2pService.this.unregisterWifiP2pObserver(observer);
        }
    }
}
