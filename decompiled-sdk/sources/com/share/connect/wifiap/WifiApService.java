package com.share.connect.wifiap;

@com.android.tools.r8.annotations.SynthesizedClassMap({com.share.connect.wifiap.$$Lambda$WifiApService$oDKD7M9aKccdSbS4T2c3A1FqX5E.class, com.share.connect.wifiap.$$Lambda$WifiApService$vVpmIikdS7FPLzaNWBhPnZ2DhPA.class})
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class WifiApService extends android.app.Service {
    private static final java.lang.String ACTION_TETHER_STATE_CHANGED = "android.net.conn.TETHER_STATE_CHANGED";
    private static final int ANDROID_P_BAND_5GHZ = 1;
    private static final int ANDROID_R_BAND_5GHZ = 2;
    private static final int AP_ACCEPT_TIMEOUT = 20000;
    private static final java.lang.String DEFAULT_COUNTRY_CODE = "CN";
    private static final java.lang.String EXTRA_ACTIVE_TETHER = "tetherArray";
    private static final java.lang.String EXTRA_WIFI_AP_STATE = "wifi_state";
    private static final int MAX_NETWORK_NAME_BYTES = 32;
    private static final int MIN_NETWORK_NAME_BYTES = 9;
    private static final java.lang.String SSID_KEYWORD = "DIRECT-ICCOA-";
    private static final java.lang.String TAG = "WifiApService";
    private static final java.lang.String TETHERING_SERVICE = "tethering";
    private static final int TETHERING_WIFI = 0;
    private static final int TETHER_RESET_INTERVAL = 2000;
    private static final java.lang.String WIFI_AP_STATE_CHANGED_ACTION = "android.net.wifi.WIFI_AP_STATE_CHANGED";
    private static final int WIFI_AP_STATE_DISABLED = 11;
    private static final int WIFI_AP_STATE_DISABLING = 10;
    private static final int WIFI_AP_STATE_ENABLED = 13;
    private static final int WIFI_AP_STATE_ENABLING = 12;
    private static final int WIFI_AP_STATE_FAILED = 14;
    private java.lang.Object mApCallback;
    private java.lang.Runnable mApInfoNotifier;
    private android.net.ConnectivityManager mConnectivityManager;
    private android.net.wifi.WifiManager mWifiManager;
    private final com.share.connect.wifiap.WifiApService.WifiApStub mStub = new com.share.connect.wifiap.WifiApService.WifiApStub(this, null);
    private android.os.Handler mMainHandler = null;
    private java.lang.String mSsid = null;
    private java.lang.String mPassphrase = null;
    private java.lang.String mMac = null;
    private java.lang.String mIpAddress = null;
    private int mChannel = 36;
    private boolean mIsApCreated = false;
    private boolean mIsApConnected = false;
    private boolean mIsSystemApEnabled = false;
    private boolean mSsidNeedPrefix = false;
    private boolean mIsApStaCoexist = false;
    private boolean mIsApClosedByUCar = false;
    private java.util.concurrent.CountDownLatch mTetherReady = null;
    private java.util.concurrent.CountDownLatch mTetherReset = null;
    private final java.util.List<com.share.connect.wifiap.WifiApObserver> mObservers = new java.util.ArrayList();
    private final android.content.BroadcastReceiver mReceiver = new com.share.connect.wifiap.WifiApService.AnonymousClass1();
    private final java.lang.Runnable mAcceptStopper = new java.lang.Runnable() { // from class: com.share.connect.wifiap.-$$Lambda$WifiApService$oDKD7M9aKccdSbS4T2c3A1FqX5E
        @Override // java.lang.Runnable
        public final void run() throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.NoSuchMethodException, java.lang.ClassNotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
            this.f$0.lambda$new$1$WifiApService();
        }
    };

    @com.android.tools.r8.annotations.SynthesizedClassMap({com.share.connect.wifiap.$$Lambda$WifiApService$1$dQ6aBv3gBbQLRl9IyZemxfynxrk.class})
    /* renamed from: com.share.connect.wifiap.WifiApService$1, reason: invalid class name */
    class AnonymousClass1 extends android.content.BroadcastReceiver {
        AnonymousClass1() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(android.content.Context context, android.content.Intent intent) throws java.net.SocketException {
            java.lang.String action = intent.getAction();
            if (com.share.connect.wifiap.WifiApService.WIFI_AP_STATE_CHANGED_ACTION.equals(action)) {
                int state = intent.getIntExtra(com.share.connect.wifiap.WifiApService.EXTRA_WIFI_AP_STATE, 14);
                com.easy.logger.EasyLog.d(com.share.connect.wifiap.WifiApService.TAG, "receiver WIFI_AP_STATE_CHANGED_ACTION,  state = " + state + " connect state = " + com.share.connect.ConnectState.getInstance().getCurrentState());
                if (state == 11) {
                    com.share.connect.wifiap.WifiApService.this.mIsApCreated = false;
                    com.share.connect.wifiap.WifiApService.this.mIsApConnected = false;
                    com.share.connect.wifiap.WifiApService.this.mIsSystemApEnabled = false;
                    com.share.connect.wifiap.WifiApService.this.mApInfoNotifier = null;
                    com.share.connect.wifiap.WifiApService.this.mTetherReady = null;
                    com.share.connect.wifiap.WifiApService.this.mPassphrase = null;
                    com.share.connect.wifiap.WifiApService.this.mApCallback = null;
                    com.share.connect.wifiap.WifiApService.this.mSsid = null;
                    if (com.share.connect.wifiap.WifiApService.this.mTetherReset != null) {
                        com.easy.logger.EasyLog.d(com.share.connect.wifiap.WifiApService.TAG, "tethering has been disabled !");
                        com.share.connect.wifiap.WifiApService.this.mTetherReset.countDown();
                        return;
                    }
                    return;
                }
                return;
            }
            if (com.share.connect.wifiap.WifiApService.ACTION_TETHER_STATE_CHANGED.equals(action)) {
                com.easy.logger.EasyLog.d(com.share.connect.wifiap.WifiApService.TAG, "ACTION_TETHER_STATE_CHANGED !");
                java.util.ArrayList<java.lang.String> tetherList = intent.getStringArrayListExtra(com.share.connect.wifiap.WifiApService.EXTRA_ACTIVE_TETHER);
                if (tetherList != null && !tetherList.isEmpty()) {
                    com.share.connect.wifiap.WifiApService.this.setAddress(tetherList.get(0));
                    try {
                        if (!com.share.connect.wifiap.WifiApService.this.mIsApCreated) {
                            if (com.share.connect.wifiap.WifiApService.this.mSsid == null) {
                                com.share.connect.wifiap.WifiApConfigHelper config = new com.share.connect.wifiap.WifiApConfigHelper.Builder(com.share.connect.wifiap.WifiApService.this.mWifiManager).build();
                                if (com.share.connect.wifiap.WifiApService.this.isValidSsid(config.getSsid()) && !android.text.TextUtils.isEmpty(config.getPassword()) && com.share.connect.wifiap.WifiApService.this.is5GBand(config.getBand())) {
                                    com.easy.logger.EasyLog.d(com.share.connect.wifiap.WifiApService.TAG, "the existing soft ap config ---- " + config);
                                    com.share.connect.wifiap.WifiApService.this.registerSoftApCallback();
                                    com.share.connect.wifiap.WifiApService.this.mSsid = config.getSsid();
                                    com.share.connect.wifiap.WifiApService.this.mChannel = config.getChannel();
                                    com.share.connect.wifiap.WifiApService.this.mPassphrase = config.getPassword();
                                    com.share.connect.wifiap.WifiApService.this.mIsSystemApEnabled = true;
                                } else {
                                    com.easy.logger.EasyLog.d(com.share.connect.wifiap.WifiApService.TAG, "the existing soft ap config is invalid");
                                    return;
                                }
                            }
                            if (android.os.Build.VERSION.SDK_INT >= 30) {
                                if (com.share.connect.wifiap.WifiApService.this.mTetherReady != null) {
                                    com.share.connect.wifiap.WifiApService.this.mTetherReady.countDown();
                                }
                            } else {
                                if (android.os.Build.VERSION.SDK_INT >= 28) {
                                    com.share.connect.wifiap.WifiApService.this.mApInfoNotifier = new java.lang.Runnable() { // from class: com.share.connect.wifiap.-$$Lambda$WifiApService$1$dQ6aBv3gBbQLRl9IyZemxfynxrk
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.f$0.lambda$onReceive$0$WifiApService$1();
                                        }
                                    };
                                    com.share.connect.wifiap.WifiApService.this.mApInfoNotifier.run();
                                    return;
                                }
                                com.easy.logger.EasyLog.i(com.share.connect.wifiap.WifiApService.TAG, "the version less than Android P don't support");
                            }
                        }
                    } catch (java.lang.Exception e) {
                        com.easy.logger.EasyLog.e(com.share.connect.wifiap.WifiApService.TAG, "onReceive ACTION_TETHER_STATE_CHANGED error: ", e);
                    }
                }
            }
        }

        public /* synthetic */ void lambda$onReceive$0$WifiApService$1() {
            com.share.connect.wifiap.WifiApService wifiApService = com.share.connect.wifiap.WifiApService.this;
            wifiApService.notifyOnApCreated(wifiApService.mSsid, com.share.connect.wifiap.WifiApService.this.mPassphrase, com.share.connect.wifiap.WifiApService.this.mIpAddress, com.share.connect.wifiap.WifiApService.this.mMac, com.share.connect.wifip2p.WifiUtils.getFrequencyByChannel(com.share.connect.wifiap.WifiApService.this.mChannel));
            com.share.connect.wifiap.WifiApService.this.mIsApCreated = true;
        }
    }

    public void open() {
        com.easy.logger.EasyLog.i(TAG, "WifiApService open");
        notifyOpenSuccess();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.mWifiManager = (android.net.wifi.WifiManager) getSystemService(com.share.connect.ConnectState.CONN_TYPE_WIFI);
        this.mConnectivityManager = (android.net.ConnectivityManager) getSystemService("connectivity");
        this.mMainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        android.content.IntentFilter filter = new android.content.IntentFilter(WIFI_AP_STATE_CHANGED_ACTION);
        filter.addAction(ACTION_TETHER_STATE_CHANGED);
        registerReceiver(this.mReceiver, filter);
    }

    @Override // android.app.Service
    public void onDestroy() throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.NoSuchMethodException, java.lang.ClassNotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        super.onDestroy();
        stopTethering();
        unregisterReceiver(this.mReceiver);
    }

    @Override // android.app.Service
    public android.os.IBinder onBind(android.content.Intent intent) {
        return this.mStub;
    }

    public void registerWifiApObserver(com.share.connect.wifiap.WifiApObserver observer) {
        synchronized (this.mObservers) {
            if (!this.mObservers.contains(observer)) {
                this.mObservers.add(observer);
            }
        }
    }

    public void unregisterWifiApObserver(com.share.connect.wifiap.WifiApObserver observer) {
        synchronized (this.mObservers) {
            this.mObservers.remove(observer);
        }
    }

    public void stopTethering() throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.NoSuchMethodException, java.lang.ClassNotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        if (this.mIsSystemApEnabled) {
            com.easy.logger.EasyLog.d(TAG, "we should keep system softAp alive");
            return;
        }
        if (this.mConnectivityManager != null) {
            if (this.mApCallback != null) {
                try {
                    java.lang.Class callBackClass = java.lang.Class.forName("android.net.wifi.WifiManager$SoftApCallback");
                    java.lang.reflect.Method unregisterSoftApCallbackMethod = android.net.wifi.WifiManager.class.getMethod("unregisterSoftApCallback", callBackClass);
                    unregisterSoftApCallbackMethod.invoke(this.mWifiManager, this.mApCallback);
                    this.mApCallback = null;
                } catch (java.lang.Exception e) {
                    com.easy.logger.EasyLog.e(TAG, "call unregisterSoftApCallback error", e);
                }
            }
            if (getWifiApState() == 13 || getWifiApState() == 12 || getWifiApState() == 14) {
                com.easy.logger.EasyLog.i(TAG, "wifi ap state = " + getWifiApState() + ", stopTethering");
                this.mIsApClosedByUCar = true;
                if (android.os.Build.VERSION.SDK_INT >= 30) {
                    try {
                        java.lang.reflect.Method stopTetheringMethod = java.lang.Class.forName("android.net.TetheringManager").getMethod("stopTethering", java.lang.Integer.TYPE);
                        java.lang.Object TetheringManagerObject = getSystemService(TETHERING_SERVICE);
                        stopTetheringMethod.invoke(TetheringManagerObject, 0);
                        return;
                    } catch (java.lang.Exception e2) {
                        com.easy.logger.EasyLog.e(TAG, "call stopTetheringMethod error", e2);
                        return;
                    }
                }
                try {
                    java.lang.reflect.Field internalConnectivityManagerField = android.net.ConnectivityManager.class.getDeclaredField("mService");
                    internalConnectivityManagerField.setAccessible(true);
                    java.lang.Object service = internalConnectivityManagerField.get(this.mConnectivityManager);
                    java.lang.Class<?> iConnectivityManagerClass = java.lang.Class.forName("android.net.IConnectivityManager");
                    java.lang.reflect.Method stopTetheringMethod2 = iConnectivityManagerClass.getDeclaredMethod("stopTethering", java.lang.Integer.TYPE, java.lang.String.class);
                    stopTetheringMethod2.invoke(service, 0, getPackageName());
                } catch (java.lang.Exception e3) {
                    com.easy.logger.EasyLog.e(TAG, "call old function for stopTethering error", e3);
                }
            }
        }
    }

    public void startTethering(int channel, java.lang.String ssid, java.lang.String password) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.NoSuchMethodException, java.lang.InstantiationException, java.lang.SecurityException, java.lang.ClassNotFoundException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        this.mChannel = com.share.connect.wifip2p.WifiUtils.selectChannel(1, channel, this.mWifiManager);
        if (getWifiApState() == 12 || getWifiApState() == 13) {
            com.easy.logger.EasyLog.i(TAG, "the current soft ap can't be used, we need to recreate it");
            recreateSoftAp(ssid, password);
        } else {
            startTetheringInternal(ssid, password);
        }
    }

    private void startTetheringInternal(java.lang.String ssid, java.lang.String password) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.NoSuchMethodException, java.lang.InstantiationException, java.lang.SecurityException, java.lang.ClassNotFoundException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        this.mIsApCreated = false;
        this.mSsid = ssid;
        this.mPassphrase = password;
        if (android.os.Build.VERSION.SDK_INT >= 30) {
            com.easy.logger.EasyLog.d(TAG, "call new function for startTethering");
            newStartSoftAp();
        } else {
            com.easy.logger.EasyLog.d(TAG, "call old function for startTethering");
            oldStartSoftAp();
        }
    }

    private void recreateSoftAp(final java.lang.String ssid, final java.lang.String password) {
        try {
            com.share.connect.utils.WorkThread.submit(new java.lang.Runnable() { // from class: com.share.connect.wifiap.-$$Lambda$WifiApService$vVpmIikdS7FPLzaNWBhPnZ2DhPA
                @Override // java.lang.Runnable
                public final void run() throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.NoSuchMethodException, java.lang.InstantiationException, java.lang.ClassNotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
                    this.f$0.lambda$recreateSoftAp$0$WifiApService(ssid, password);
                }
            }, "reCreate soft ap");
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "useExistSoftAp error: ", e);
        }
    }

    public /* synthetic */ void lambda$recreateSoftAp$0$WifiApService(java.lang.String ssid, java.lang.String password) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.NoSuchMethodException, java.lang.InstantiationException, java.lang.ClassNotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        this.mIsSystemApEnabled = false;
        stopTethering();
        java.util.concurrent.CountDownLatch countDownLatch = new java.util.concurrent.CountDownLatch(1);
        this.mTetherReset = countDownLatch;
        try {
            if (countDownLatch.await(2000L, java.util.concurrent.TimeUnit.MILLISECONDS)) {
                startTetheringInternal(ssid, password);
            } else {
                notifyOnApCreateFailed();
            }
        } catch (java.lang.InterruptedException e) {
            com.easy.logger.EasyLog.e(TAG, "tetherReset thread error: ", e);
            notifyOnApCreateFailed();
        }
        this.mTetherReset = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerSoftApCallback() throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.ClassNotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        if (this.mApCallback == null) {
            com.easy.logger.EasyLog.d(TAG, "register SoftAp Callback");
            com.share.connect.wifiap.WifiApService.AnonymousClass1 anonymousClass1 = null;
            try {
                java.lang.Class callBackClass = java.lang.Class.forName("android.net.wifi.WifiManager$SoftApCallback");
                this.mApCallback = java.lang.reflect.Proxy.newProxyInstance(callBackClass.getClassLoader(), new java.lang.Class[]{callBackClass}, new com.share.connect.wifiap.WifiApService.ApCallbackHandler(this, anonymousClass1));
                if (android.os.Build.VERSION.SDK_INT >= 30) {
                    this.mTetherReady = new java.util.concurrent.CountDownLatch(1);
                    java.lang.reflect.Method registerSoftApCallbackMethod = android.net.wifi.WifiManager.class.getMethod("registerSoftApCallback", java.util.concurrent.Executor.class, callBackClass);
                    registerSoftApCallbackMethod.invoke(this.mWifiManager, java.util.concurrent.Executors.newSingleThreadExecutor(), this.mApCallback);
                } else {
                    java.lang.reflect.Method registerSoftApCallbackMethod2 = android.net.wifi.WifiManager.class.getMethod("registerSoftApCallback", callBackClass, android.os.Handler.class);
                    registerSoftApCallbackMethod2.invoke(this.mWifiManager, this.mApCallback, new android.os.Handler(android.os.Looper.getMainLooper()));
                }
            } catch (java.lang.Exception e) {
                this.mApCallback = null;
                com.easy.logger.EasyLog.e(TAG, "registerSoftApCallback reflect error!", e);
            }
        }
    }

    @androidx.annotation.RequiresApi(api = 28)
    private void oldStartSoftAp() throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.ClassNotFoundException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        if (this.mConnectivityManager != null) {
            try {
                com.share.connect.wifiap.WifiApConfigHelper configHelper = new com.share.connect.wifiap.WifiApConfigHelper.Builder().setSsid(this.mSsid).setPassword(this.mPassphrase).setChannel(this.mChannel).setBand(1).build();
                java.lang.reflect.Method setCountryCodeMethod = android.net.wifi.WifiManager.class.getMethod("setCountryCode", java.lang.String.class);
                java.lang.reflect.Method getCountryCodeMethod = android.net.wifi.WifiManager.class.getMethod("getCountryCode", new java.lang.Class[0]);
                if (((java.lang.String) getCountryCodeMethod.invoke(this.mWifiManager, new java.lang.Object[0])) == null) {
                    com.easy.logger.EasyLog.e(TAG, "getCountryCode is null, reset it");
                    setCountryCodeMethod.invoke(this.mWifiManager, DEFAULT_COUNTRY_CODE);
                }
                java.lang.reflect.Method setCfgMethod = android.net.wifi.WifiManager.class.getMethod("setWifiApConfiguration", android.net.wifi.WifiConfiguration.class);
                setCfgMethod.invoke(this.mWifiManager, configHelper.getConfig());
                registerSoftApCallback();
                java.lang.reflect.Field serviceField = android.net.ConnectivityManager.class.getDeclaredField("mService");
                serviceField.setAccessible(true);
                java.lang.Object service = serviceField.get(this.mConnectivityManager);
                java.lang.Class<?> iConnectivityManagerClass = java.lang.Class.forName("android.net.IConnectivityManager");
                java.lang.reflect.Method startTetheringMethod = iConnectivityManagerClass.getDeclaredMethod("startTethering", java.lang.Integer.TYPE, android.os.ResultReceiver.class, java.lang.Boolean.TYPE, java.lang.String.class);
                startTetheringMethod.invoke(service, 0, new android.os.ResultReceiver(null) { // from class: com.share.connect.wifiap.WifiApService.2
                    @Override // android.os.ResultReceiver
                    protected void onReceiveResult(int resultCode, android.os.Bundle resultData) {
                        super.onReceiveResult(resultCode, resultData);
                    }
                }, true, getPackageName());
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(TAG, "start old startTethering method error: ", e);
            }
        }
    }

    @androidx.annotation.RequiresApi(api = 30)
    private void newStartSoftAp() throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.InstantiationException, java.lang.SecurityException, java.lang.ClassNotFoundException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        if (this.mConnectivityManager != null) {
            try {
                com.share.connect.wifiap.WifiApConfigHelper.Builder builder = new com.share.connect.wifiap.WifiApConfigHelper.Builder().setSsid(this.mSsid).setPassword(this.mPassphrase);
                int i = this.mChannel;
                if (i != 0) {
                    builder.setChannel(i);
                } else {
                    builder.setBand(2);
                }
                com.share.connect.wifiap.WifiApConfigHelper configHelper = builder.build();
                android.net.wifi.WifiManager wifiManager = (android.net.wifi.WifiManager) getApplicationContext().getSystemService(com.share.connect.ConnectState.CONN_TYPE_WIFI);
                java.lang.reflect.Method mMethod = wifiManager.getClass().getMethod("setSoftApConfiguration", android.net.wifi.SoftApConfiguration.class);
                mMethod.invoke(wifiManager, configHelper.getConfig());
                registerSoftApCallback();
                java.lang.Class tetheringRequestBuilderClass = java.lang.Class.forName("android.net.TetheringManager$TetheringRequest$Builder");
                java.lang.reflect.Constructor constructor = tetheringRequestBuilderClass.getConstructor(java.lang.Integer.TYPE);
                java.lang.Object tetheringRequestBuilder = constructor.newInstance(0);
                java.lang.reflect.Method setShouldShowEntitlementUiMethod = tetheringRequestBuilderClass.getMethod("setShouldShowEntitlementUi", java.lang.Boolean.TYPE);
                java.lang.reflect.Method tetheringRequestBuildMethod = tetheringRequestBuilderClass.getMethod("build", new java.lang.Class[0]);
                setShouldShowEntitlementUiMethod.invoke(tetheringRequestBuilder, true);
                java.lang.Object tetheringRequest = tetheringRequestBuildMethod.invoke(tetheringRequestBuilder, new java.lang.Object[0]);
                java.lang.Class startTetherCallbackClass = java.lang.Class.forName("android.net.TetheringManager$StartTetheringCallback");
                java.lang.Object startTetheringCallback = java.lang.reflect.Proxy.newProxyInstance(startTetherCallbackClass.getClassLoader(), new java.lang.Class[]{startTetherCallbackClass}, new com.share.connect.wifiap.WifiApService.startTetheringCallbackHandler(this, null));
                java.lang.reflect.Method startTetheringMethod = java.lang.Class.forName("android.net.TetheringManager").getMethod("startTethering", java.lang.Class.forName("android.net.TetheringManager$TetheringRequest"), java.util.concurrent.Executor.class, startTetherCallbackClass);
                java.lang.Object TetheringManagerObject = getSystemService(TETHERING_SERVICE);
                startTetheringMethod.invoke(TetheringManagerObject, tetheringRequest, java.util.concurrent.Executors.newSingleThreadExecutor(), startTetheringCallback);
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(TAG, "start new startTethering method error: ", e);
            }
        }
    }

    private void checkDisableWifi(boolean isApStaCoexist) {
        if (this.mWifiManager != null && !isApStaCoexist && com.share.connect.ConnectState.getInstance().isWirelessConnecting()) {
            if (this.mWifiManager.getWifiState() == 3 || this.mWifiManager.getWifiState() == 2) {
                com.easy.logger.EasyLog.d(TAG, "disable wifi, before start startTethering");
                this.mWifiManager.setWifiEnabled(false);
            }
        }
    }

    private java.lang.String toStringForMacAddress(byte[] macArray) {
        if (macArray == null) {
            com.easy.logger.EasyLog.e(TAG, "MacAddress params is null");
            return null;
        }
        java.lang.StringBuffer hs = new java.lang.StringBuffer(macArray.length);
        int len = macArray.length;
        for (int n = 0; n < len; n++) {
            java.lang.String stmp = java.lang.Integer.toHexString(macArray[n] & com.google.common.primitives.UnsignedBytes.MAX_VALUE);
            if (stmp.length() == 1) {
                hs = hs.append("0").append(stmp);
            } else {
                hs = hs.append(stmp);
            }
            if (n < len - 1) {
                hs.append(":");
            }
        }
        return java.lang.String.valueOf(hs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isValidSsid(java.lang.String networkName) {
        if (android.text.TextUtils.isEmpty(networkName)) {
            return false;
        }
        byte[] ssidBytes = networkName.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        if (ssidBytes.length < 9 || ssidBytes.length > 32) {
            return false;
        }
        return !this.mSsidNeedPrefix || networkName.matches("^DIRECT-[a-zA-Z0-9]{2}.*");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean is5GBand(int band) {
        if (android.os.Build.VERSION.SDK_INT < 30 || band == 2) {
            return android.os.Build.VERSION.SDK_INT >= 30 || band == 1;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyOnApCreated(java.lang.String ssid, java.lang.String password, java.lang.String ipAddress, java.lang.String mac, int frequency) {
        synchronized (this.mObservers) {
            for (com.share.connect.wifiap.WifiApObserver observer : this.mObservers) {
                try {
                    observer.onApCreated(ipAddress, ssid, password, mac, frequency);
                } catch (android.os.RemoteException e) {
                    com.easy.logger.EasyLog.e(TAG, "Observer.notifyOnApCreated(...) failed.", e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyOnApCreateFailed() {
        synchronized (this.mObservers) {
            for (com.share.connect.wifiap.WifiApObserver observer : this.mObservers) {
                try {
                    observer.onApCreateFailed();
                } catch (android.os.RemoteException e) {
                    com.easy.logger.EasyLog.e(TAG, "Observer.notifyOnApCreateFailed() failed.", e);
                }
            }
        }
    }

    private void notifyOnAcceptFailed() {
        synchronized (this.mObservers) {
            for (com.share.connect.wifiap.WifiApObserver observer : this.mObservers) {
                try {
                    observer.onAcceptFailed();
                } catch (android.os.RemoteException e) {
                    com.easy.logger.EasyLog.e(TAG, "Observer.onAcceptFailed() failed.", e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyOnConnected() {
        synchronized (this.mObservers) {
            this.mIsApClosedByUCar = false;
            checkDisableWifi(this.mIsApStaCoexist);
            for (com.share.connect.wifiap.WifiApObserver observer : this.mObservers) {
                try {
                    observer.onConnected();
                } catch (android.os.RemoteException e) {
                    com.easy.logger.EasyLog.e(TAG, "Observer.notifyOnConnected() failed.", e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyOnDisconnected() {
        synchronized (this.mObservers) {
            for (com.share.connect.wifiap.WifiApObserver observer : this.mObservers) {
                try {
                    if (getWifiApState() == 10 || getWifiApState() == 11) {
                        observer.onDisconnected(true);
                    } else {
                        observer.onDisconnected(false);
                    }
                } catch (android.os.RemoteException e) {
                    com.easy.logger.EasyLog.e(TAG, "Observer.onDisconnected() failed.", e);
                }
            }
        }
    }

    private void notifyOpenSuccess() {
        synchronized (this.mObservers) {
            for (com.share.connect.wifiap.WifiApObserver observer : this.mObservers) {
                try {
                    observer.onOpenSuccess();
                } catch (android.os.RemoteException e) {
                    com.easy.logger.EasyLog.e(TAG, "Observer.onOpenSuccess error: ", e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAddress(java.lang.String netName) throws java.net.SocketException {
        try {
            java.net.NetworkInterface tetherInterface = java.net.NetworkInterface.getByName(netName);
            if (tetherInterface != null) {
                this.mMac = toStringForMacAddress(tetherInterface.getHardwareAddress());
                java.util.Enumeration<java.net.InetAddress> IpAddresses = tetherInterface.getInetAddresses();
                while (IpAddresses.hasMoreElements()) {
                    java.net.InetAddress inetAddress = IpAddresses.nextElement();
                    if (!inetAddress.isLoopbackAddress() && isIpv4Address(inetAddress.getHostAddress())) {
                        this.mIpAddress = inetAddress.getHostAddress();
                    }
                }
            }
            com.easy.logger.EasyLog.d(TAG, "IpAddress = " + this.mIpAddress + " mac = " + this.mMac);
        } catch (java.net.SocketException e) {
            com.easy.logger.EasyLog.e(TAG, "setApAddress error: ", e);
        }
    }

    private boolean isIpv4Address(java.lang.String address) throws java.net.UnknownHostException {
        try {
            java.net.InetAddress inetAddress = java.net.InetAddress.getByName(address);
            return inetAddress instanceof java.net.Inet4Address;
        } catch (java.net.UnknownHostException e) {
            return false;
        }
    }

    public /* synthetic */ void lambda$new$1$WifiApService() throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.NoSuchMethodException, java.lang.ClassNotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        if (!this.mIsApConnected) {
            com.easy.logger.EasyLog.w(TAG, "No client join. notifyOnAcceptFailed");
            stopTethering();
            notifyOnAcceptFailed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAcceptTimeout(boolean enable) {
        com.easy.logger.EasyLog.i(TAG, "setAcceptTimeout: " + enable);
        this.mMainHandler.removeCallbacks(this.mAcceptStopper);
        if (enable) {
            this.mMainHandler.postDelayed(this.mAcceptStopper, 20000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isAcceptTimeoutPending() {
        return this.mMainHandler.hasCallbacks(this.mAcceptStopper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getWifiApState() throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        try {
            java.lang.reflect.Method getWifiApStateMethod = android.net.wifi.WifiManager.class.getMethod("getWifiApState", new java.lang.Class[0]);
            int apState = ((java.lang.Integer) getWifiApStateMethod.invoke(this.mWifiManager, new java.lang.Object[0])).intValue();
            return apState;
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "call getWifiApState method error: ", e);
            return 0;
        }
    }

    private final class startTetheringCallbackHandler implements java.lang.reflect.InvocationHandler {
        private startTetheringCallbackHandler() {
        }

        /* synthetic */ startTetheringCallbackHandler(com.share.connect.wifiap.WifiApService x0, com.share.connect.wifiap.WifiApService.AnonymousClass1 x1) {
            this();
        }

        @Override // java.lang.reflect.InvocationHandler
        public java.lang.Object invoke(java.lang.Object proxy, java.lang.reflect.Method method, java.lang.Object[] args) throws java.lang.Throwable {
            if (android.text.TextUtils.equals("onTetheringStarted", method.getName())) {
                com.easy.logger.EasyLog.d(com.share.connect.wifiap.WifiApService.TAG, "WifiApService startTethering Success");
                return null;
            }
            if (android.text.TextUtils.equals("onTetheringFailed", method.getName())) {
                com.easy.logger.EasyLog.d(com.share.connect.wifiap.WifiApService.TAG, "WifiApService startTethering failed, error num: " + args[0]);
                com.share.connect.wifiap.WifiApService.this.notifyOnApCreateFailed();
                return null;
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.android.tools.r8.annotations.SynthesizedClassMap({com.share.connect.wifiap.$$Lambda$WifiApService$ApCallbackHandler$jujJ4cXGscCGB9SF8BQKnTJ7YfM.class})
    final class ApCallbackHandler implements java.lang.reflect.InvocationHandler {
        private static final int TETHER_CREATE_TIMEOUT = 3;
        private static final int VERSION_S_CLIENT_CHANGE_ARGS = 2;

        private ApCallbackHandler() {
        }

        /* synthetic */ ApCallbackHandler(com.share.connect.wifiap.WifiApService x0, com.share.connect.wifiap.WifiApService.AnonymousClass1 x1) {
            this();
        }

        @Override // java.lang.reflect.InvocationHandler
        public java.lang.Object invoke(java.lang.Object proxy, java.lang.reflect.Method method, java.lang.Object[] args) throws java.lang.Throwable {
            final int freq;
            java.util.List<?> wifiClients;
            if (android.os.Build.VERSION.SDK_INT >= 30) {
                if (android.text.TextUtils.equals("onConnectedClientsChanged", method.getName())) {
                    com.easy.logger.EasyLog.d(com.share.connect.wifiap.WifiApService.TAG, "onConnectedClientsChanged");
                    if (args.length == 2) {
                        wifiClients = (java.util.List) args[1];
                    } else {
                        wifiClients = (java.util.List) args[0];
                    }
                    if (wifiClients.size() > 0) {
                        com.share.connect.wifiap.WifiApService.this.setAcceptTimeout(false);
                        if (wifiClients.get(0) != null && !com.share.connect.wifiap.WifiApService.this.mIsApConnected) {
                            com.easy.logger.EasyLog.d(com.share.connect.wifiap.WifiApService.TAG, "onConnectedClientsChanged WifiClient = " + wifiClients.get(0));
                            com.share.connect.wifiap.WifiApService.this.notifyOnConnected();
                            com.share.connect.wifiap.WifiApService.this.mIsApConnected = true;
                        }
                    } else if (com.share.connect.wifiap.WifiApService.this.mIsApConnected && !com.share.connect.wifiap.WifiApService.this.isAcceptTimeoutPending()) {
                        com.share.connect.wifiap.WifiApService.this.mIsApConnected = false;
                        com.share.connect.wifiap.WifiApService.this.notifyOnDisconnected();
                    }
                    return null;
                }
                if (android.text.TextUtils.equals("onInfoChanged", method.getName())) {
                    try {
                        java.lang.Class softApInfoClass = java.lang.Class.forName("android.net.wifi.SoftApInfo");
                        java.lang.reflect.Method getFreqMethod = softApInfoClass.getMethod("getFrequency", new java.lang.Class[0]);
                        if (args[0] instanceof java.util.List) {
                            if (((java.util.List) args[0]).size() > 0) {
                                freq = ((java.lang.Integer) getFreqMethod.invoke(((java.util.List) args[0]).get(0), new java.lang.Object[0])).intValue();
                            } else {
                                com.easy.logger.EasyLog.e(com.share.connect.wifiap.WifiApService.TAG, "onInfoChanged SoftApInfo list size is 0");
                                return null;
                            }
                        } else {
                            freq = ((java.lang.Integer) getFreqMethod.invoke(args[0], new java.lang.Object[0])).intValue();
                        }
                        java.lang.reflect.Method getApconfigMethod = android.net.wifi.WifiManager.class.getMethod("getSoftApConfiguration", new java.lang.Class[0]);
                        final android.net.wifi.SoftApConfiguration config = (android.net.wifi.SoftApConfiguration) getApconfigMethod.invoke(com.share.connect.wifiap.WifiApService.this.mWifiManager, new java.lang.Object[0]);
                        com.easy.logger.EasyLog.d(com.share.connect.wifiap.WifiApService.TAG, "SoftApInfo freq = " + freq + " ssid = " + config.getSsid());
                        if (!com.share.connect.wifiap.WifiApService.this.mIsApCreated && freq != 0) {
                            if (com.share.connect.wifiap.WifiApService.this.mTetherReady != null && com.share.connect.wifiap.WifiApService.this.mTetherReady.await(3L, java.util.concurrent.TimeUnit.SECONDS)) {
                                com.share.connect.wifiap.WifiApService.this.mApInfoNotifier = new java.lang.Runnable() { // from class: com.share.connect.wifiap.-$$Lambda$WifiApService$ApCallbackHandler$jujJ4cXGscCGB9SF8BQKnTJ7YfM
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f$0.lambda$invoke$0$WifiApService$ApCallbackHandler(config, freq);
                                    }
                                };
                                if (!com.share.connect.wifiap.WifiApService.this.mIsSystemApEnabled) {
                                    com.share.connect.wifiap.WifiApService.this.mApInfoNotifier.run();
                                }
                            } else {
                                com.easy.logger.EasyLog.e(com.share.connect.wifiap.WifiApService.TAG, "soft Ap create fail !");
                                com.share.connect.wifiap.WifiApService.this.notifyOnApCreateFailed();
                            }
                        }
                        return null;
                    } catch (java.lang.Exception e) {
                        com.easy.logger.EasyLog.e(com.share.connect.wifiap.WifiApService.TAG, "onInfoChanged reflect error: ", e);
                        return null;
                    }
                }
            } else {
                if (android.text.TextUtils.equals("onStateChanged", method.getName())) {
                    com.easy.logger.EasyLog.d(com.share.connect.wifiap.WifiApService.TAG, "onStateChanged state = " + args[0]);
                    return null;
                }
                if (android.text.TextUtils.equals("onNumClientsChanged", method.getName())) {
                    com.easy.logger.EasyLog.d(com.share.connect.wifiap.WifiApService.TAG, "onNumClientsChanged WifiClient size = " + args[0]);
                    if (com.share.connect.wifiap.WifiApService.this.getWifiApState() != 13 || ((java.lang.Integer) args[0]).intValue() <= 0) {
                        if (com.share.connect.wifiap.WifiApService.this.mIsApConnected && ((java.lang.Integer) args[0]).intValue() == 0 && !com.share.connect.wifiap.WifiApService.this.isAcceptTimeoutPending()) {
                            com.share.connect.wifiap.WifiApService.this.mIsApConnected = false;
                            com.share.connect.wifiap.WifiApService.this.notifyOnDisconnected();
                        }
                    } else {
                        com.share.connect.wifiap.WifiApService.this.setAcceptTimeout(false);
                        if (!com.share.connect.wifiap.WifiApService.this.mIsApConnected) {
                            com.share.connect.wifiap.WifiApService.this.notifyOnConnected();
                            com.share.connect.wifiap.WifiApService.this.mIsApConnected = true;
                        }
                    }
                    return null;
                }
            }
            if (java.lang.String.class == method.getReturnType()) {
                return com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            }
            if (java.lang.Integer.class == method.getReturnType() || java.lang.Integer.TYPE == method.getReturnType()) {
                return 0;
            }
            if (java.lang.Boolean.class == method.getReturnType()) {
                return java.lang.Boolean.FALSE;
            }
            return java.lang.Boolean.TYPE == method.getReturnType() ? false : null;
        }

        public /* synthetic */ void lambda$invoke$0$WifiApService$ApCallbackHandler(android.net.wifi.SoftApConfiguration config, int freq) {
            com.share.connect.wifiap.WifiApService.this.notifyOnApCreated(config.getSsid(), config.getPassphrase(), com.share.connect.wifiap.WifiApService.this.mIpAddress, com.share.connect.wifiap.WifiApService.this.mMac, freq);
            com.share.connect.wifiap.WifiApService.this.mIsApCreated = true;
        }
    }

    private class WifiApStub extends com.share.connect.wifiap.IWifiAp.Stub {
        private WifiApStub() {
        }

        /* synthetic */ WifiApStub(com.share.connect.wifiap.WifiApService x0, com.share.connect.wifiap.WifiApService.AnonymousClass1 x1) {
            this();
        }

        @Override // com.share.connect.wifiap.IWifiAp
        public void open() {
            com.share.connect.wifiap.WifiApService.this.open();
        }

        @Override // com.share.connect.wifiap.IWifiAp
        public void close() throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.NoSuchMethodException, java.lang.ClassNotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
            com.share.connect.wifiap.WifiApService.this.stopTethering();
        }

        @Override // com.share.connect.wifiap.IWifiAp
        public void createSoftAp(int channel, java.lang.String ssid, java.lang.String password, boolean isApStaCoexist, boolean ssidNeedPrefix) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.NoSuchMethodException, java.lang.InstantiationException, java.lang.ClassNotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
            java.lang.String actualSsid;
            com.share.connect.wifiap.WifiApService.this.mSsidNeedPrefix = ssidNeedPrefix;
            com.share.connect.wifiap.WifiApService.this.mIsApStaCoexist = isApStaCoexist;
            com.share.connect.wifiap.WifiApConfigHelper config = new com.share.connect.wifiap.WifiApConfigHelper.Builder(com.share.connect.wifiap.WifiApService.this.mWifiManager).build();
            if (com.share.connect.wifiap.WifiApService.this.isValidSsid(config.getSsid())) {
                actualSsid = config.getSsid();
            } else if (android.text.TextUtils.isEmpty(ssid)) {
                actualSsid = com.share.connect.wifiap.WifiApService.SSID_KEYWORD + java.util.UUID.randomUUID().toString().substring(0, 3).toUpperCase();
            } else {
                actualSsid = (!ssidNeedPrefix || ssid.matches("^DIRECT-[a-zA-Z0-9]{2}.*")) ? ssid : com.share.connect.wifiap.WifiApService.SSID_KEYWORD + java.util.UUID.randomUUID().toString().substring(0, 3).toUpperCase();
            }
            java.lang.String actualPassphrase = config.getPassword();
            if (android.text.TextUtils.isEmpty(actualPassphrase)) {
                actualPassphrase = !android.text.TextUtils.isEmpty(password) ? password : java.util.UUID.randomUUID().toString().substring(0, 8);
            }
            com.share.connect.wifiap.WifiApService.this.setAcceptTimeout(true);
            if (com.share.connect.wifiap.WifiApService.this.mSsid != null && com.share.connect.wifiap.WifiApService.this.mSsid.equals(actualSsid) && com.share.connect.wifiap.WifiApService.this.getWifiApState() == 13) {
                com.easy.logger.EasyLog.i(com.share.connect.wifiap.WifiApService.TAG, "reuse existing Wifi softAp");
                if (com.share.connect.wifiap.WifiApService.this.mApInfoNotifier != null) {
                    com.share.connect.wifiap.WifiApService.this.mApInfoNotifier.run();
                    return;
                } else {
                    if (com.share.connect.ConnectState.getInstance().isWirelessConnecting()) {
                        com.easy.logger.EasyLog.i(com.share.connect.wifiap.WifiApService.TAG, "Wireless is connecting, but the softAp is not ready");
                        com.share.connect.wifiap.WifiApService.this.startTethering(channel, actualSsid, actualPassphrase);
                        return;
                    }
                    return;
                }
            }
            com.share.connect.wifiap.WifiApService.this.startTethering(channel, actualSsid, actualPassphrase);
        }

        @Override // com.share.connect.wifiap.IWifiAp
        public void cancelConnect() throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.NoSuchMethodException, java.lang.ClassNotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
            com.share.connect.wifiap.WifiApService.this.stopTethering();
        }

        @Override // com.share.connect.wifiap.IWifiAp
        public boolean isUserClose() {
            return !com.share.connect.wifiap.WifiApService.this.mIsApClosedByUCar && (com.share.connect.wifiap.WifiApService.this.getWifiApState() == 10 || com.share.connect.wifiap.WifiApService.this.getWifiApState() == 11);
        }

        @Override // com.share.connect.wifiap.IWifiAp
        public void registerWifiApObserver(com.share.connect.wifiap.WifiApObserver observer) {
            com.share.connect.wifiap.WifiApService.this.registerWifiApObserver(observer);
        }

        @Override // com.share.connect.wifiap.IWifiAp
        public void unregisterWifiApObserver(com.share.connect.wifiap.WifiApObserver observer) {
            com.share.connect.wifiap.WifiApService.this.unregisterWifiApObserver(observer);
        }
    }
}
