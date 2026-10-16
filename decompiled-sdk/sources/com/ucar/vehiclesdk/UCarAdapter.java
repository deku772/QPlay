package com.ucar.vehiclesdk;

@com.android.tools.r8.annotations.SynthesizedClassMap({com.ucar.vehiclesdk.$$Lambda$UCarAdapter$y0UWoUNLDafu5oZM0fzCWcLVDo.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$0lr4H7NVKG9LU6OlIXc5rp_nHhg.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$68A8hC0nfsYdODFE2cBYoM3bgGM.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$6L6jFHMXySSyTVyU8fyziosoLuA.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$6hVDeI_acacwfkw5dmvctBt39HU.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$8QI7GMozhotaAiP3tbCRYY0FYU.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$9Nz293IzugZXByro9a2_X5UA2x8.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$ARY5w7ltNwUsjTCpFBA1dhysG8.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$GDkAYBzJhtlyjdRmOSx5MFl5Tbk.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$IR7nMKRDnS5ISAupn5Wv6WNumeI.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$JKpOFwg1tpbgg6qF9yTJX3AZXg.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$MEDQp1Z4EJWdO05Chqo0R4ayigI.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$OKNdk1A2vmPO_4QCxOGg_imgiM.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$Qccp1_DhoFrLnPTNz9MPmBdExc.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$RrzqCG8RDHjoFh3a4yqoCnIahfM.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$S88zABSr3BLmTOBGA5bHPz20rU.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$SNfVnHG7Qb7hRzLMTTEqeH_Q06I.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$SfPL_zK8cNUf4jmH5GeczDf4TIs.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$U2M1qCZmraiYuzKqLDvweezAzs.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$VoGwzKpzpqp8bLk_MRBZ6HuDYPs.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$anqOEep7KkidDgPf9adOAAO7bN8.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$aucLWgApZL6pWCJKi6zIXmDKBQ.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$b_h_Pl2KLjAZEVRHDITVw4U6Aqo.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$cpL1E7gSUGisKjXaSubraZJ5wFc.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$fI1TWF9E1422TLaOtMfv0zjPjnk.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$m75z0bEQBmLYVRT5kkmju2xnaeg.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$sQThVPHzaQYq3iY0NdDeeV6vt4c.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$sfSvwplCSXRWxS1rX_R44Ia8kO4.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$vYzLBf4ri37Jue06ZTJANPpD1E.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$w81cIi4M6dXZcqRX5o1okQ2Xyuc.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$wtNj38zKTaQhujmF9UyPL3v5Zu4.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$xGMP0LbSPUNyjagi3StLrN3uCjs.class})
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class UCarAdapter {
    private static final int APP_DETAIL_PAGE_SIZE_LIMIT = 20;
    private static final int DELAY_CHECK_PAUSE_CAST_TIMEOUT = 3000;
    private static volatile com.ucar.vehiclesdk.UCarAdapter INSTANCE = null;
    public static final int PROGRESS_0 = 0;
    public static final int PROGRESS_10 = 10;
    public static final int PROGRESS_100 = 100;
    public static final int PROGRESS_20 = 20;
    public static final int PROGRESS_30 = 30;
    public static final int PROGRESS_40 = 40;
    public static final int PROGRESS_50 = 50;
    public static final int PROGRESS_60 = 60;
    public static final int PROGRESS_70 = 70;
    public static final int PROGRESS_80 = 80;
    public static final int PROGRESS_90 = 90;
    public static final long SHARE_LINK_CONNECT_TIMEOUT = 3000;
    private static final java.lang.String TAG = "UCarAdapter";
    private static final int WAIT_FOR_DE_INIT_TIMEOUT = 500;
    private static final int WAIT_FOR_DISCONNECT_TIMEOUT = 200;
    private static final int WAIT_FOR_RECONFIGURE_WIFI_TIMEOUT = 500;
    private static final int WAIT_FOR_STOP_SINK_TIMEOUT = 500;
    private static final java.util.Map<java.lang.Integer, java.lang.Integer> sProgressMap = new java.util.HashMap() { // from class: com.ucar.vehiclesdk.UCarAdapter.1
        {
            put(0, 0);
            put(1, 10);
            put(2, 20);
            put(3, 20);
            put(4, 30);
            put(5, 40);
            put(6, 40);
            put(7, 50);
            put(8, 60);
            put(9, 70);
            put(10, 80);
            put(11, 90);
            put(12, 100);
        }
    };
    private com.ucar.vehiclesdk.test.TestClickActionThread mActionTestThread;
    private com.ucar.vehiclesdk.test.UCarApiTestThread mApiTestThread;
    private com.ucar.vehiclesdk.camera.CameraManager mCameraManager;
    private com.ucar.vehiclesdk.datacenter.CarCertManager mCarCertManager;
    private com.ucar.vehiclesdk.UCarConfig mCarConfig;
    private int mCastDisplayDensityDpi;
    private com.ucar.vehiclesdk.cast.CastManager mCastManager;
    private com.ucar.vehiclesdk.connect.IConnectCallback mConnectCallback;
    private com.ucar.vehiclesdk.connect.UCarConnectProxy mConnectProxy;
    private boolean mConnected;
    private android.content.Context mContext;
    private com.ucar.vehiclesdk.control.ControlManager mControlManager;
    private java.lang.String mCurrentConnectBtMac;
    private int mCurrentSourceHeight;
    private int mCurrentSourceWidth;
    private java.util.concurrent.CountDownLatch mDisconnectLatch;
    private int mDisplayFps;
    private boolean mIsSupportAvRawPacket;
    private boolean mIsSupportHevc;
    private java.lang.String mPeerAddress;
    private com.ucar.vehiclesdk.datacenter.SensorManager mSensorManager;
    private int mSourceHeight;
    private int mSourceWidth;
    private com.ucar.vehiclesdk.TimerManager mTimerManager;
    private android.os.HandlerThread mTimerThread;
    private android.os.Handler mTimerThreadHandler;
    private com.ucar.vehiclesdk.audio.UCarAudioManager mUCarAudioManager;
    private android.os.Handler mUIHandler;
    private com.ucar.vehiclesdk.control.UibcManager mUibcManager;
    private int mVideoDisplayHeight;
    private int mVideoDisplayWidth;
    private android.os.Handler mWorkerHandler;
    private android.os.HandlerThread mWorkerThread;
    private final java.util.concurrent.locks.ReentrantLock mLock = new java.util.concurrent.locks.ReentrantLock();
    private java.lang.String mDeviceID = com.ucar.vehiclesdk.MDevice.DEFAULT_DEVICE_ID;
    private boolean mIsInitialized = false;
    private volatile boolean mIsUserStopRequested = true;
    private final java.util.List<com.ucar.vehiclesdk.ICarConnectListener> mCarConnectListeners = new java.util.ArrayList();
    private final java.util.List<com.ucar.vehiclesdk.IPhoneDataListener> mPhoneDataListeners = new java.util.ArrayList();
    private com.ucar.vehiclesdk.ICarInitCallback mCarInitCallback = null;
    private final byte[] mVendorCustomField = new byte[2];
    private final byte[] mCarDeviceId = new byte[6];
    private int mCurrentConnectPhase = 0;
    private boolean mAudioInitialized = false;
    private boolean mVideoInitialized = false;
    private boolean mSensorInitialized = false;
    private java.util.concurrent.atomic.AtomicBoolean mCameraInitialized = new java.util.concurrent.atomic.AtomicBoolean(false);
    private int mDisplayMode = -1;
    private long mLastShownTime = 0;
    private final java.lang.Runnable mDelayCheckPauseCastIfNeeded = new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.UCarAdapter.2
        @Override // java.lang.Runnable
        public void run() {
            if (com.ucar.vehiclesdk.UCarAdapter.this.mCastManager != null) {
                com.ucar.vehiclesdk.UCarAdapter.this.mCastManager.clearQueue();
            }
            com.ucar.vehiclesdk.UCarAdapter.this.pauseCast();
        }
    };
    private java.util.concurrent.CountDownLatch mShareLinkLatch = new java.util.concurrent.CountDownLatch(1);

    static {
        com.easy.logger.EasyLog.setPrefix("UCar_");
        com.ucar.protocol.ProtocolConfig.setLogger(new com.ucar.protocol.log.AndroidProtocolLogger());
        com.ucar.protocol.ProtocolConfig.setSourceDevice(com.ucar.protocol.SourceDevice.CAR);
    }

    private UCarAdapter() {
    }

    public static com.ucar.vehiclesdk.UCarAdapter getInstance() {
        if (INSTANCE == null) {
            synchronized (com.ucar.vehiclesdk.UCarAdapter.class) {
                if (INSTANCE == null) {
                    INSTANCE = new com.ucar.vehiclesdk.UCarAdapter();
                }
            }
        }
        return INSTANCE;
    }

    private boolean init(@androidx.annotation.NonNull android.content.Context context) {
        this.mConnected = false;
        this.mContext = context;
        initAudioManager();
        com.ucar.vehiclesdk.UCarConfig uCarConfig = this.mCarConfig;
        if (uCarConfig != null && uCarConfig.isSupportCamera()) {
            this.mCameraManager = new com.ucar.vehiclesdk.camera.CameraManager(this.mContext);
        }
        this.mUibcManager = new com.ucar.vehiclesdk.control.UibcManager();
        this.mSensorManager = new com.ucar.vehiclesdk.datacenter.SensorManager(this.mContext);
        this.mCarCertManager = new com.ucar.vehiclesdk.datacenter.CarCertManager(this.mContext, this.mCarConfig.getCcdFilePath());
        initTimerManager();
        initCastManager();
        return initConnectProxy();
    }

    private void initAudioManager() {
        this.mUCarAudioManager = new com.ucar.vehiclesdk.audio.UCarAudioManager(this.mContext, this.mCarConfig.isSupportStereoRecord(), new com.ucar.vehiclesdk.audio.UCarAudioManager.IUCarAudioListener() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$8QI7GMozhotaAiP3t-bCRYY0FYU
            @Override // com.ucar.vehiclesdk.audio.UCarAudioManager.IUCarAudioListener
            public final void onAudioFocusChanged(com.ucar.vehiclesdk.UCarCommon.AudioType audioType, int i) {
                this.f$0.lambda$initAudioManager$0$UCarAdapter(audioType, i);
            }
        });
    }

    public /* synthetic */ void lambda$initAudioManager$0$UCarAdapter(com.ucar.vehiclesdk.UCarCommon.AudioType audioType, int focusChange) {
        for (com.ucar.vehiclesdk.IPhoneDataListener listener : this.mPhoneDataListeners) {
            if (listener != null) {
                listener.onAudioFocusChanged(audioType, focusChange);
            }
        }
    }

    @com.android.tools.r8.annotations.SynthesizedClassMap({com.ucar.vehiclesdk.$$Lambda$UCarAdapter$3$ilv9gOO2mBHlQNmdW4aJrILvc6o.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$3$xL7F7s1s7GRB4_vrKtJUcisUc80.class})
    /* renamed from: com.ucar.vehiclesdk.UCarAdapter$3, reason: invalid class name */
    class AnonymousClass3 implements com.ucar.vehiclesdk.TimerManager.ITimeOutListener {
        AnonymousClass3() {
        }

        @Override // com.ucar.vehiclesdk.TimerManager.ITimeOutListener
        public void onConnectTimeout() {
            com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.UCarAdapter.TAG, "onConnectTimeout");
            com.ucar.vehiclesdk.UCarAdapter.this.mWorkerHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$3$xL7F7s1s7GRB4_vrKtJUcisUc80
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$onConnectTimeout$0$UCarAdapter$3();
                }
            });
        }

        public /* synthetic */ void lambda$onConnectTimeout$0$UCarAdapter$3() {
            com.ucar.vehiclesdk.UCarAdapter uCarAdapter = com.ucar.vehiclesdk.UCarAdapter.this;
            uCarAdapter.handleConnectFailedRequest(uCarAdapter.mDeviceID, com.ucar.vehiclesdk.UCarConnectState.ErrorCode.ERROR_CONNECT_TIMEOUT);
            if (com.ucar.vehiclesdk.UCarAdapter.this.mConnectProxy != null) {
                com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.UCarAdapter.TAG, "connect time out, try stop advertise");
                com.ucar.vehiclesdk.UCarAdapter.this.mConnectProxy.stopAdvertise();
                com.ucar.vehiclesdk.UCarAdapter.this.mConnectProxy.close();
                com.ucar.vehiclesdk.UCarAdapter.this.mLock.lock();
                com.ucar.vehiclesdk.UCarAdapter uCarAdapter2 = com.ucar.vehiclesdk.UCarAdapter.this;
                com.ucar.vehiclesdk.MDevice device = uCarAdapter2.getDeviceInfo(uCarAdapter2.mDeviceID);
                if (device.isWireless()) {
                    if (com.ucar.vehiclesdk.UCarAdapter.this.mCurrentConnectPhase >= 20) {
                        com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.UCarAdapter.TAG, "connect time out in cast phase (wireless), try disconnect link");
                        com.ucar.vehiclesdk.UCarAdapter.this.mConnectProxy.disconnect();
                    }
                } else if (device.isWired() && com.ucar.vehiclesdk.UCarAdapter.this.mCurrentConnectPhase >= 50) {
                    com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.UCarAdapter.TAG, "connect time out in cast phase (usb), try disconnect link");
                    com.ucar.vehiclesdk.UCarAdapter.this.mConnectProxy.disconnect();
                }
                com.ucar.vehiclesdk.UCarAdapter.this.mLock.unlock();
            }
        }

        @Override // com.ucar.vehiclesdk.TimerManager.ITimeOutListener
        public void onHeartBeatTimeout() {
            com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.UCarAdapter.TAG, "onHeartBeatTimeout");
            com.ucar.vehiclesdk.UCarAdapter.this.mWorkerHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$3$ilv9gOO2mBHlQNmdW4aJrILvc6o
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$onHeartBeatTimeout$1$UCarAdapter$3();
                }
            });
        }

        public /* synthetic */ void lambda$onHeartBeatTimeout$1$UCarAdapter$3() {
            if (com.ucar.vehiclesdk.UCarAdapter.this.mConnectProxy != null) {
                com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.UCarAdapter.TAG, "heart beat time out, try disconnect link");
                com.ucar.vehiclesdk.UCarAdapter.this.mConnectProxy.disconnect();
            }
        }
    }

    private void initTimerManager() {
        com.ucar.vehiclesdk.TimerManager timerManager = new com.ucar.vehiclesdk.TimerManager();
        this.mTimerManager = timerManager;
        timerManager.registerTimeOutListener(new com.ucar.vehiclesdk.UCarAdapter.AnonymousClass3());
    }

    private boolean startHandlerThread() {
        this.mLock.lock();
        try {
            try {
                if (this.mUIHandler == null) {
                    this.mUIHandler = new android.os.Handler(android.os.Looper.getMainLooper());
                }
                if (this.mWorkerThread == null) {
                    com.easy.logger.EasyLog.d(TAG, "start worker thread");
                    android.os.HandlerThread handlerThread = new android.os.HandlerThread("WorkerThread");
                    this.mWorkerThread = handlerThread;
                    handlerThread.start();
                    android.os.Looper looper = this.mWorkerThread.getLooper();
                    if (looper == null) {
                        com.easy.logger.EasyLog.e(TAG, "failed to get valid worker thread looper!");
                        this.mWorkerHandler = null;
                        return false;
                    }
                    this.mWorkerHandler = new android.os.Handler(looper);
                }
                if (this.mTimerThread == null) {
                    com.easy.logger.EasyLog.d(TAG, "start timer thread");
                    android.os.HandlerThread handlerThread2 = new android.os.HandlerThread("UCarAdapterTimerThread");
                    this.mTimerThread = handlerThread2;
                    handlerThread2.start();
                    android.os.Looper looper2 = this.mTimerThread.getLooper();
                    if (looper2 == null) {
                        com.easy.logger.EasyLog.e(TAG, "failed to get valid timer thread looper!");
                        this.mTimerThreadHandler = null;
                        return false;
                    }
                    this.mTimerThreadHandler = new android.os.Handler(looper2);
                }
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(TAG, "failed to start HandlerThread: " + e.getMessage());
            }
            return true;
        } finally {
            this.mLock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleOnAudioPlayerControl(final com.ucar.vehiclesdk.audio.UCarAudioManager.AudioPlayerControl controlData) {
        this.mWorkerHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$MEDQp1Z4EJWdO05Chqo0R4ayigI
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$handleOnAudioPlayerControl$1$UCarAdapter(controlData);
            }
        });
    }

    public /* synthetic */ void lambda$handleOnAudioPlayerControl$1$UCarAdapter(com.ucar.vehiclesdk.audio.UCarAudioManager.AudioPlayerControl controlData) {
        this.mUCarAudioManager.handleUpdateAudioControl(controlData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAudioStateChanged(java.lang.String deviceId, final com.ucar.vehiclesdk.UCarCommon.AudioType type, final com.ucar.vehiclesdk.UCarCommon.AudioFormat audioFormat, final com.ucar.vehiclesdk.audio.UCarAudioManager.PlayerState state) {
        this.mWorkerHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$Qccp1_DhoFr-LnPTNz9MPmBdExc
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$onAudioStateChanged$2$UCarAdapter(state, type, audioFormat);
            }
        });
    }

    public /* synthetic */ void lambda$onAudioStateChanged$2$UCarAdapter(com.ucar.vehiclesdk.audio.UCarAudioManager.PlayerState state, com.ucar.vehiclesdk.UCarCommon.AudioType type, com.ucar.vehiclesdk.UCarCommon.AudioFormat audioFormat) {
        com.ucar.vehiclesdk.UCarCommon.AudioAttributes attributes;
        com.ucar.vehiclesdk.UCarCommon.AudioAttributes audioAttributes = null;
        if (state == com.ucar.vehiclesdk.audio.UCarAudioManager.PlayerState.START_PLAYER) {
            for (com.ucar.vehiclesdk.IPhoneDataListener listener : this.mPhoneDataListeners) {
                if (listener != null && (attributes = listener.getAudioAttributesByType(type)) != null) {
                    audioAttributes = attributes;
                }
            }
        }
        this.mUCarAudioManager.handleAudioStateChanged(type, audioFormat, state, audioAttributes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateConnectingStep(int step) {
        java.lang.Integer progress = sProgressMap.get(java.lang.Integer.valueOf(step));
        if (progress != null) {
            setConnectPhase(progress.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleChannelStarted() {
        updateConnectingStep(10);
        this.mTimerThreadHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$S88-zABSr3BLmTOBGA5bHPz20rU
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$handleChannelStarted$3$UCarAdapter();
            }
        });
        com.ucar.vehiclesdk.control.ControlManager controlManager = this.mControlManager;
        if (controlManager != null) {
            controlManager.startSendHeartBeatThread(new com.ucar.vehiclesdk.control.ControlManager.ISendHeartBeatErrorCallback() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$RrzqCG8RDHjoFh3a4yqoCnIahfM
                @Override // com.ucar.vehiclesdk.control.ControlManager.ISendHeartBeatErrorCallback
                public final void onSendHeartBeatError() {
                    this.f$0.lambda$handleChannelStarted$5$UCarAdapter();
                }
            });
        }
    }

    public /* synthetic */ void lambda$handleChannelStarted$3$UCarAdapter() {
        this.mTimerManager.cancelHeartBeatTimer();
        this.mTimerManager.scheduleHeartBeatTimer();
    }

    public /* synthetic */ void lambda$handleChannelStarted$5$UCarAdapter() {
        com.easy.logger.EasyLog.e(TAG, "onSendHeartBeatError");
        android.os.Handler handler = this.mWorkerHandler;
        if (handler != null) {
            handler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$ARY5w7ltNwUs-jTCpFBA1dhysG8
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$handleChannelStarted$4$UCarAdapter();
                }
            });
        }
    }

    public /* synthetic */ void lambda$handleChannelStarted$4$UCarAdapter() {
        if (this.mConnectProxy != null) {
            com.easy.logger.EasyLog.i(TAG, "send heart beat error, try disconnect link");
            this.mConnectProxy.disconnect();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateAudioPlayerControl() {
        int connectionType = getConnectType(this.mDeviceID);
        com.ucar.vehiclesdk.audio.UCarAudioManager.AudioPlayerControl control = new com.ucar.vehiclesdk.audio.UCarAudioManager.AudioPlayerControl();
        control.setAudioType(com.ucar.vehiclesdk.UCarCommon.AudioType.STREAM_CAST_MUSIC);
        if (connectionType == 2) {
            control.setBufferingCount(100);
            control.setSpeedAdjustStep(10);
        } else {
            control.setBufferingCount(com.ucar.vehiclesdk.audio.UCarAudioManager.AudioPlayerControl.MID_BUFFERING_LEN_MS);
            control.setSpeedAdjustStep(100);
        }
        this.mUCarAudioManager.handleUpdateAudioControl(control);
        com.ucar.vehiclesdk.cast.CastManager castManager = this.mCastManager;
        if (castManager != null) {
            castManager.notifyAudioLatencyChanged(com.ucar.vehiclesdk.util.AudioTrackUtil.getHWLatency(this.mContext) + control.getBufferingCount());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startUCarChannel(java.lang.String peerAddress) {
        com.easy.logger.EasyLog.i(TAG, "startUCarChannel, peerAddress: " + peerAddress);
        this.mPeerAddress = peerAddress;
        if (this.mControlManager == null) {
            com.ucar.vehiclesdk.control.ControlManager controlManager = new com.ucar.vehiclesdk.control.ControlManager();
            this.mControlManager = controlManager;
            controlManager.registerPhoneCmdListener(new com.ucar.vehiclesdk.UCarAdapter.AnonymousClass4());
        }
        com.ucar.vehiclesdk.control.ControlManager controlManager2 = this.mControlManager;
        if (controlManager2 != null) {
            controlManager2.setProtocolVersion(getDeviceInfo(this.mDeviceID).getProtocolVersion());
            this.mControlManager.start(peerAddress);
        }
        com.ucar.vehiclesdk.datacenter.SensorManager sensorManager = this.mSensorManager;
        if (sensorManager != null) {
            sensorManager.start(peerAddress);
            setSensorInitialized(true);
        }
        com.ucar.vehiclesdk.datacenter.CarCertManager carCertManager = this.mCarCertManager;
        if (carCertManager != null) {
            carCertManager.start(peerAddress);
        }
        com.ucar.vehiclesdk.audio.UCarAudioManager uCarAudioManager = this.mUCarAudioManager;
        if (uCarAudioManager != null) {
            uCarAudioManager.start(peerAddress);
            setAudioInitialized(true);
        }
    }

    @com.android.tools.r8.annotations.SynthesizedClassMap({com.ucar.vehiclesdk.$$Lambda$UCarAdapter$4$a_5t9R7yTIBBLQnIt4ogx5apZok.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$4$atClgg7u276Yv1OUN7BmBKfIU60.class})
    /* renamed from: com.ucar.vehiclesdk.UCarAdapter$4, reason: invalid class name */
    class AnonymousClass4 implements com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener {
        AnonymousClass4() {
        }

        @Override // com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener
        public void onHeartbeat(long timeStamp) {
            com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.UCarAdapter.TAG, "onHeartbeat, timeStamp = " + timeStamp);
            com.ucar.vehiclesdk.UCarAdapter.this.mTimerThreadHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$4$a_5t9R7yTIBBLQnIt4ogx5apZok
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$onHeartbeat$0$UCarAdapter$4();
                }
            });
        }

        public /* synthetic */ void lambda$onHeartbeat$0$UCarAdapter$4() {
            if (!com.ucar.vehiclesdk.UCarAdapter.this.isDeviceConnected()) {
                com.ucar.vehiclesdk.UCarAdapter.this.trySetDeviceConnected();
            }
            com.ucar.vehiclesdk.UCarAdapter.this.mTimerManager.cancelHeartBeatTimer();
            if (com.ucar.vehiclesdk.UCarAdapter.this.isConnected()) {
                com.ucar.vehiclesdk.UCarAdapter.this.mTimerManager.scheduleHeartBeatTimer();
            }
        }

        @Override // com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener
        public void onMicrophoneStateChange(boolean state, com.ucar.vehiclesdk.UCarCommon.AudioFormat audioFormat, boolean isCallActive) {
            com.ucar.vehiclesdk.UCarAdapter uCarAdapter = com.ucar.vehiclesdk.UCarAdapter.this;
            uCarAdapter.onMicRecordRequest(uCarAdapter.mDeviceID, audioFormat, state, isCallActive);
        }

        @Override // com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener
        public void onAudioPlayerStateChange(com.ucar.vehiclesdk.UCarCommon.AudioType type, com.ucar.vehiclesdk.UCarCommon.AudioFormat audioFormat, com.ucar.vehiclesdk.audio.UCarAudioManager.PlayerState state) {
            com.ucar.vehiclesdk.UCarAdapter uCarAdapter = com.ucar.vehiclesdk.UCarAdapter.this;
            uCarAdapter.onAudioStateChanged(uCarAdapter.mDeviceID, type, audioFormat, state);
        }

        @Override // com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener
        public void onMusicInfoChanged(com.ucar.vehiclesdk.UCarCommon.MusicInfo info) {
            com.ucar.vehiclesdk.UCarAdapter uCarAdapter = com.ucar.vehiclesdk.UCarAdapter.this;
            uCarAdapter.onMusicInfoReceived(uCarAdapter.mDeviceID, info);
        }

        @Override // com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener
        public void onPhoneStateChanged(com.ucar.vehiclesdk.UCarCommon.PhoneStateInfo phoneStateInfo) {
            com.ucar.vehiclesdk.UCarAdapter uCarAdapter = com.ucar.vehiclesdk.UCarAdapter.this;
            uCarAdapter.onPhoneStateInfoReceived(uCarAdapter.mDeviceID, phoneStateInfo);
        }

        @Override // com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener
        public void onNavigationInfoChanged(com.ucar.vehiclesdk.UCarCommon.NavigationInfo info) {
            com.ucar.vehiclesdk.UCarAdapter uCarAdapter = com.ucar.vehiclesdk.UCarAdapter.this;
            uCarAdapter.onNavigationInfoReceived(uCarAdapter.mDeviceID, info);
        }

        @Override // com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener
        public void onStopMirror() {
            com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.UCarAdapter.TAG, "stop mirror, not used yet.");
        }

        @Override // com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener
        public void onGoToDesktop() {
            com.ucar.vehiclesdk.UCarAdapter uCarAdapter = com.ucar.vehiclesdk.UCarAdapter.this;
            uCarAdapter.notifyConnectStateChanged(uCarAdapter.mDeviceID, 6, -1);
        }

        @Override // com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener
        public void onBackToForeground() {
            com.ucar.vehiclesdk.UCarAdapter uCarAdapter = com.ucar.vehiclesdk.UCarAdapter.this;
            uCarAdapter.notifyConnectStateChanged(uCarAdapter.mDeviceID, 7, -1);
        }

        @Override // com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener
        public void onDisconnectLink() {
            com.ucar.vehiclesdk.UCarAdapter.this.mIsUserStopRequested = true;
            com.ucar.vehiclesdk.UCarAdapter.this.mWorkerHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$4$atClgg7u276Yv1OUN7BmBKfIU60
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$onDisconnectLink$1$UCarAdapter$4();
                }
            });
        }

        public /* synthetic */ void lambda$onDisconnectLink$1$UCarAdapter$4() {
            com.ucar.vehiclesdk.UCarAdapter.this.mConnectProxy.disconnect();
        }

        @Override // com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener
        public void onAudioPlayerControl(com.ucar.vehiclesdk.audio.UCarAudioManager.AudioPlayerControl controlData) {
            com.ucar.vehiclesdk.UCarAdapter.this.handleOnAudioPlayerControl(controlData);
        }

        @Override // com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener
        public void onCameraStateChanged(com.ucar.vehiclesdk.UCarCommon.CameraAction action, com.ucar.vehiclesdk.UCarCommon.CameraActionArgs args) {
            if (com.ucar.vehiclesdk.UCarAdapter.this.mCameraManager != null && !com.ucar.vehiclesdk.UCarAdapter.this.mCameraManager.isChannelReady() && action == com.ucar.vehiclesdk.UCarCommon.CameraAction.CAMERA_OPEN) {
                com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.UCarAdapter.TAG, "CameraManager.start with address:" + com.ucar.vehiclesdk.UCarAdapter.this.mPeerAddress);
                com.ucar.vehiclesdk.UCarAdapter.this.mCameraManager.start(com.ucar.vehiclesdk.UCarAdapter.this.mPeerAddress);
                com.ucar.vehiclesdk.UCarAdapter.this.mCameraInitialized.set(true);
            }
            com.ucar.vehiclesdk.UCarAdapter uCarAdapter = com.ucar.vehiclesdk.UCarAdapter.this;
            uCarAdapter.onCarCameraStateChanged(uCarAdapter.mDeviceID, action, args);
        }

        @Override // com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener
        public void onReceiveBluetoothMac(com.ucar.vehiclesdk.UCarCommon.BluetoothMacInfo macInfo) {
            com.ucar.vehiclesdk.UCarAdapter.this.handleBluetoothMac(macInfo);
        }

        @Override // com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener
        public void onRequestUCarConfig(com.ucar.protocol.UCarMessage message) {
            com.ucar.vehiclesdk.control.ControlManager controlManager = com.ucar.vehiclesdk.UCarAdapter.this.mControlManager;
            com.ucar.vehiclesdk.UCarConfig uCarConfig = com.ucar.vehiclesdk.UCarAdapter.this.mCarConfig;
            com.ucar.vehiclesdk.UCarAdapter uCarAdapter = com.ucar.vehiclesdk.UCarAdapter.this;
            controlManager.sendGetUCarConfigResponse(uCarConfig, uCarAdapter.getDeviceInfo(uCarAdapter.mDeviceID), message);
        }

        @Override // com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener
        public void onAppStateChanged(int appId, boolean isNeedShow, int displayMode, com.ucar.vehiclesdk.UCarCommon.AppState state, long timestamp) {
            com.ucar.vehiclesdk.UCarAdapter uCarAdapter = com.ucar.vehiclesdk.UCarAdapter.this;
            uCarAdapter.notifyAppStateChanged(uCarAdapter.mDeviceID, appId, isNeedShow, displayMode, state, timestamp);
        }

        @Override // com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener
        public void onAppListChanged(java.util.List<java.lang.Integer> appIds, com.ucar.vehiclesdk.UCarCommon.AppListState state) {
            com.ucar.vehiclesdk.UCarAdapter uCarAdapter = com.ucar.vehiclesdk.UCarAdapter.this;
            uCarAdapter.notifyAppListChanged(uCarAdapter.mDeviceID, appIds, state);
        }

        @Override // com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener
        public void onCallInfoReceived(com.ucar.vehiclesdk.UCarCommon.CallInfo callInfo) {
            com.ucar.vehiclesdk.UCarAdapter uCarAdapter = com.ucar.vehiclesdk.UCarAdapter.this;
            uCarAdapter.notifyCallInfoReceived(uCarAdapter.mDeviceID, callInfo);
        }

        @Override // com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener
        public void onPOIAddressReceived(com.ucar.vehiclesdk.UCarCommon.POIAddress address) {
            com.ucar.vehiclesdk.UCarAdapter uCarAdapter = com.ucar.vehiclesdk.UCarAdapter.this;
            uCarAdapter.notifyPOIAddressReceived(uCarAdapter.mDeviceID, address);
        }

        @Override // com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener
        public void onProductIconReceived(byte[] icon, java.lang.String iconName) {
            com.ucar.vehiclesdk.UCarAdapter uCarAdapter = com.ucar.vehiclesdk.UCarAdapter.this;
            uCarAdapter.getDeviceInfo(uCarAdapter.mDeviceID).setProductIcon(icon);
            com.ucar.vehiclesdk.UCarAdapter uCarAdapter2 = com.ucar.vehiclesdk.UCarAdapter.this;
            uCarAdapter2.getDeviceInfo(uCarAdapter2.mDeviceID).setProductIconName(iconName);
        }
    }

    @com.android.tools.r8.annotations.SynthesizedClassMap({com.ucar.vehiclesdk.$$Lambda$UCarAdapter$5$5rS_teAQZobpEkL9lfDvrnqW784.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$5$R23f3qW3Q2Yep7w8vHkg2S50IaY.class})
    /* renamed from: com.ucar.vehiclesdk.UCarAdapter$5, reason: invalid class name */
    class AnonymousClass5 implements com.ucar.vehiclesdk.cast.CastListener {
        AnonymousClass5() {
        }

        @Override // com.ucar.vehiclesdk.cast.CastListener
        public void onWfdSinkReady(final java.lang.String sessionId, final int width, final int height, final boolean uibcEncryption) {
            com.ucar.vehiclesdk.UCarAdapter.this.mWorkerHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$5$R23f3qW3Q2Yep7w8vHkg2S50IaY
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$onWfdSinkReady$0$UCarAdapter$5(sessionId, width, height, uibcEncryption);
                }
            });
        }

        public /* synthetic */ void lambda$onWfdSinkReady$0$UCarAdapter$5(java.lang.String sessionId, int width, int height, boolean uibcEncryption) {
            com.easy.logger.EasyLog.i(com.ucar.vehiclesdk.UCarAdapter.TAG, "onWfdSinkReady, sessionId: " + sessionId + ", width: " + width + ", height: " + height + ", uibcEncryption: " + uibcEncryption);
            if (com.ucar.vehiclesdk.UCarAdapter.this.mUibcManager != null) {
                com.ucar.vehiclesdk.UCarAdapter.this.mUibcManager.setSessionID(sessionId);
                com.ucar.vehiclesdk.UCarAdapter.this.mUibcManager.setEncryption(uibcEncryption);
                com.ucar.vehiclesdk.UCarAdapter.this.updateVideoSourceSize(width, height);
            }
            com.ucar.vehiclesdk.UCarAdapter.this.updateConnectingStep(11);
            com.ucar.vehiclesdk.UCarAdapter uCarAdapter = com.ucar.vehiclesdk.UCarAdapter.this;
            uCarAdapter.notifyConnectStateChanged(uCarAdapter.mDeviceID, 4, -1);
        }

        @Override // com.ucar.vehiclesdk.cast.CastListener
        public void onWfdSinkStopped(final java.lang.String sessionId) {
            com.ucar.vehiclesdk.UCarAdapter.this.mWorkerHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$5$5rS_teAQZobpEkL9lfDvrnqW784
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$onWfdSinkStopped$1$UCarAdapter$5(sessionId);
                }
            });
        }

        public /* synthetic */ void lambda$onWfdSinkStopped$1$UCarAdapter$5(java.lang.String sessionId) {
            if (com.ucar.vehiclesdk.UCarAdapter.this.mConnectProxy != null) {
                com.easy.logger.EasyLog.i(com.ucar.vehiclesdk.UCarAdapter.TAG, "onWfdSinkStopped, sessionId: " + sessionId);
                if (com.ucar.vehiclesdk.UCarAdapter.this.isConnected()) {
                    com.ucar.vehiclesdk.UCarAdapter.this.mConnectProxy.disconnect();
                }
                com.ucar.vehiclesdk.UCarAdapter uCarAdapter = com.ucar.vehiclesdk.UCarAdapter.this;
                uCarAdapter.notifyConnectStateChanged(uCarAdapter.mDeviceID, 5, -1);
            }
        }

        @Override // com.ucar.vehiclesdk.cast.CastListener
        public void onWfdAudioInitialized(com.ucar.vehiclesdk.UCarCommon.AudioFormat audioFormat) {
            com.ucar.vehiclesdk.audio.UCarAudioManager uCarAudioManager = com.ucar.vehiclesdk.UCarAdapter.this.mUCarAudioManager;
            com.ucar.vehiclesdk.UCarAdapter uCarAdapter = com.ucar.vehiclesdk.UCarAdapter.this;
            uCarAudioManager.updatePhoneManufacturers(uCarAdapter.getDeviceInfo(uCarAdapter.mDeviceID).getManufacturers());
            com.ucar.vehiclesdk.UCarAdapter uCarAdapter2 = com.ucar.vehiclesdk.UCarAdapter.this;
            uCarAdapter2.onAudioStateChanged(uCarAdapter2.mDeviceID, com.ucar.vehiclesdk.UCarCommon.AudioType.STREAM_CAST_MUSIC, audioFormat, com.ucar.vehiclesdk.audio.UCarAudioManager.PlayerState.START_PLAYER);
        }
    }

    private void initCastManager() {
        this.mCastManager = new com.ucar.vehiclesdk.cast.CastManager(this.mUCarAudioManager, new com.ucar.vehiclesdk.UCarAdapter.AnonymousClass5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onMusicInfoReceived(final java.lang.String deviceID, final com.ucar.vehiclesdk.UCarCommon.MusicInfo musicInfo) {
        this.mWorkerHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$xGMP0LbSPUNyjagi3StLrN3uCjs
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$onMusicInfoReceived$6$UCarAdapter(deviceID, musicInfo);
            }
        });
    }

    public /* synthetic */ void lambda$onMusicInfoReceived$6$UCarAdapter(java.lang.String deviceID, com.ucar.vehiclesdk.UCarCommon.MusicInfo musicInfo) {
        for (com.ucar.vehiclesdk.IPhoneDataListener listener : this.mPhoneDataListeners) {
            if (listener != null) {
                listener.onMusicInfoReceived(deviceID, musicInfo);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onPhoneStateInfoReceived(final java.lang.String deviceID, final com.ucar.vehiclesdk.UCarCommon.PhoneStateInfo phoneStateInfo) {
        this.mWorkerHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$vYzLBf4ri37Jue06ZTJANPpD1-E
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$onPhoneStateInfoReceived$7$UCarAdapter(deviceID, phoneStateInfo);
            }
        });
    }

    public /* synthetic */ void lambda$onPhoneStateInfoReceived$7$UCarAdapter(java.lang.String deviceID, com.ucar.vehiclesdk.UCarCommon.PhoneStateInfo phoneStateInfo) {
        for (com.ucar.vehiclesdk.IPhoneDataListener listener : this.mPhoneDataListeners) {
            if (listener != null) {
                listener.onPhoneStateInfoReceived(deviceID, phoneStateInfo);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onNavigationInfoReceived(final java.lang.String deviceID, final com.ucar.vehiclesdk.UCarCommon.NavigationInfo navigationInfo) {
        if (navigationInfo == null) {
            return;
        }
        this.mWorkerHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$cpL1E7gSUGisKjXaSubraZJ5wFc
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$onNavigationInfoReceived$8$UCarAdapter(deviceID, navigationInfo);
            }
        });
    }

    public /* synthetic */ void lambda$onNavigationInfoReceived$8$UCarAdapter(java.lang.String deviceID, com.ucar.vehiclesdk.UCarCommon.NavigationInfo navigationInfo) {
        for (com.ucar.vehiclesdk.IPhoneDataListener listener : this.mPhoneDataListeners) {
            if (listener != null) {
                listener.onNavigationInfoReceived(deviceID, navigationInfo);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onMicRecordRequest(java.lang.String deviceID, final com.ucar.vehiclesdk.UCarCommon.AudioFormat format, final boolean isTurnOn, final boolean isCallActive) {
        this.mWorkerHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$VoGwzKpzpqp8bLk_MRBZ6HuDYPs
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$onMicRecordRequest$9$UCarAdapter(format, isTurnOn, isCallActive);
            }
        });
    }

    public /* synthetic */ void lambda$onMicRecordRequest$9$UCarAdapter(com.ucar.vehiclesdk.UCarCommon.AudioFormat format, boolean isTurnOn, boolean isCallActive) {
        this.mUCarAudioManager.handleMicRecordRequest(format, isTurnOn, isCallActive, this.mCarConfig.isUseCustomAudioRecord());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onCarCameraStateChanged(java.lang.String deviceID, com.ucar.vehiclesdk.UCarCommon.CameraAction action, com.ucar.vehiclesdk.UCarCommon.CameraActionArgs args) {
        com.ucar.vehiclesdk.camera.CameraManager cameraManager = this.mCameraManager;
        if (cameraManager != null) {
            cameraManager.onCameraRequest(deviceID, action, args);
        }
    }

    void onRethinkBluetoothConnect(final boolean isConnect) {
        this.mWorkerHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$sfSvwplCSXRWxS1rX_R44Ia8kO4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$onRethinkBluetoothConnect$10$UCarAdapter(isConnect);
            }
        });
    }

    public /* synthetic */ void lambda$onRethinkBluetoothConnect$10$UCarAdapter(boolean isConnect) {
        for (com.ucar.vehiclesdk.ICarConnectListener listener : this.mCarConnectListeners) {
            if (listener != null) {
                listener.onRethinkBluetoothConnect(isConnect);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleBluetoothMac(com.ucar.vehiclesdk.UCarCommon.BluetoothMacInfo macInfo) {
        com.share.connect.ble.CarBluetoothMacRecord macRecord = new com.share.connect.ble.CarBluetoothMacRecord(this.mContext);
        if (macInfo.getOpType() == com.ucar.vehiclesdk.UCarCommon.OPType.OP_ADD) {
            this.mCurrentConnectBtMac = macInfo.getBluetoothMac();
            if (com.share.connect.ble.CarBluetoothMacRecord.getMacInfo(this.mDeviceID, this.mContext) == null) {
                onRethinkBluetoothConnect(true);
            }
            com.easy.logger.EasyLog.d(TAG, "add mCurrentConnectBtMac: " + this.mCurrentConnectBtMac);
            macRecord.addAction(this.mDeviceID, macInfo.getBluetoothMac());
            return;
        }
        if (macInfo.getOpType() == com.ucar.vehiclesdk.UCarCommon.OPType.OP_DELETE) {
            macRecord.deleteAction(this.mDeviceID);
        }
    }

    private void setAudioInitialized(boolean isInitialized) {
        this.mLock.lock();
        this.mAudioInitialized = isInitialized;
        this.mLock.unlock();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVideoInitialized(boolean isInitialized) {
        this.mLock.lock();
        this.mVideoInitialized = isInitialized;
        this.mLock.unlock();
    }

    private void setSensorInitialized(boolean isInitialized) {
        this.mLock.lock();
        this.mSensorInitialized = isInitialized;
        this.mLock.unlock();
    }

    private boolean initConnectProxy() {
        if (this.mConnectProxy == null) {
            this.mConnectProxy = new com.ucar.vehiclesdk.connect.UCarConnectProxy(this.mContext, this.mCarConfig);
        }
        com.ucar.vehiclesdk.UCarAdapter.AnonymousClass6 anonymousClass6 = new com.ucar.vehiclesdk.UCarAdapter.AnonymousClass6();
        this.mConnectCallback = anonymousClass6;
        this.mConnectProxy.registerCallback(anonymousClass6);
        java.lang.String screenInfo = this.mCarConfig.getVideoDisplayWidth() + "_" + this.mCarConfig.getVideoDisplayHeight() + "_" + this.mCarConfig.getRealDpi();
        return this.mConnectProxy.startConnect(this.mCarDeviceId, this.mVendorCustomField, this.mCarConfig.getBleRSSIThreshold(), this.mCarConfig.getSupportWorkModesInt(), screenInfo);
    }

    @com.android.tools.r8.annotations.SynthesizedClassMap({com.ucar.vehiclesdk.$$Lambda$UCarAdapter$6$1CWEVZrwTOfTkhElBEXFfx8qD_w.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$6$BVTVC7LQoKpshuqLR2ebXqO1k94.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$6$LYrVzXwCPdMfCKBHQDcVbpiWpr4.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$6$NSNzVsZ2h8gwf4DBBY36WL3wA.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$6$ZhegAaVW4xfgtT__u3LQe0WcVA.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$6$jpVHGPxJbpAO6qRVBEMBLoFpmaY.class, com.ucar.vehiclesdk.$$Lambda$UCarAdapter$6$l39lVisa70VIuLhvHvDUxJNGdk.class})
    /* renamed from: com.ucar.vehiclesdk.UCarAdapter$6, reason: invalid class name */
    class AnonymousClass6 implements com.ucar.vehiclesdk.connect.IConnectCallback {
        AnonymousClass6() {
        }

        @Override // com.ucar.vehiclesdk.connect.IConnectCallback
        public void onPinCode(final java.lang.String pinCode, final java.lang.String deviceName) {
            com.ucar.vehiclesdk.UCarAdapter.this.mUIHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$6$LYrVzXwCPdMfCKBHQDcVbpiWpr4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$onPinCode$0$UCarAdapter$6(pinCode, deviceName);
                }
            });
        }

        public /* synthetic */ void lambda$onPinCode$0$UCarAdapter$6(java.lang.String pinCode, java.lang.String deviceName) {
            for (com.ucar.vehiclesdk.ICarConnectListener listener : com.ucar.vehiclesdk.UCarAdapter.this.mCarConnectListeners) {
                if (listener != null) {
                    listener.onPinCode(pinCode, deviceName);
                }
            }
        }

        @Override // com.ucar.vehiclesdk.connect.IConnectCallback
        public void onAuthenticationOk(java.lang.String deviceID) {
            com.ucar.vehiclesdk.UCarAdapter.this.mTimerThreadHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$6$1CWEVZrwTOfTkhElBEXFfx8qD_w
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$onAuthenticationOk$1$UCarAdapter$6();
                }
            });
        }

        public /* synthetic */ void lambda$onAuthenticationOk$1$UCarAdapter$6() {
            com.ucar.vehiclesdk.UCarAdapter.this.mTimerManager.cancelConnectTimer();
            com.ucar.vehiclesdk.UCarAdapter.this.mTimerManager.scheduleConnectTimer();
        }

        @Override // com.ucar.vehiclesdk.connect.IConnectCallback
        public void onReceivedDeviceId(java.lang.String deviceID) {
            com.ucar.vehiclesdk.UCarAdapter.this.mDeviceID = deviceID;
        }

        @Override // com.ucar.vehiclesdk.connect.IConnectCallback
        public void onReconfigureWifi(final com.share.connect.WifiOwnerConfig config) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.util.concurrent.TimeoutException {
            java.util.concurrent.Future<?> future = java.util.concurrent.Executors.newSingleThreadExecutor().submit(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.UCarAdapter.6.1
                @Override // java.lang.Runnable
                public void run() {
                    for (com.ucar.vehiclesdk.ICarConnectListener listener : com.ucar.vehiclesdk.UCarAdapter.this.mCarConnectListeners) {
                        if (listener != null) {
                            listener.onReconfigureWifiInfo(config);
                            return;
                        }
                    }
                }
            });
            try {
                future.get(500L, java.util.concurrent.TimeUnit.MILLISECONDS);
            } catch (java.lang.InterruptedException | java.util.concurrent.ExecutionException | java.util.concurrent.TimeoutException e) {
                com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.UCarAdapter.TAG, "onReconfigureWifi process timeout");
                future.cancel(true);
            }
        }

        @Override // com.ucar.vehiclesdk.connect.IConnectCallback
        public void onConnected() {
            com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.UCarAdapter.TAG, "onConnected");
            com.ucar.vehiclesdk.UCarAdapter.this.mLock.lock();
            com.ucar.vehiclesdk.UCarAdapter.this.mDisplayMode = -1;
            com.ucar.vehiclesdk.UCarAdapter.this.mLock.unlock();
        }

        @Override // com.ucar.vehiclesdk.connect.IConnectCallback
        public void onReceivedClientAddress(final java.lang.String deviceID, final java.lang.String ipAddress) {
            com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.UCarAdapter.TAG, "onReceivedClientAddress, deviceId: " + deviceID + ", ip: " + ipAddress);
            com.ucar.vehiclesdk.UCarAdapter.this.mIsUserStopRequested = false;
            if (com.ucar.vehiclesdk.UCarAdapter.this.mCastManager != null) {
                com.ucar.vehiclesdk.UCarAdapter.this.mWorkerHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$6$ZhegAaVW4xfgtT_-_u3LQe0WcVA
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$onReceivedClientAddress$2$UCarAdapter$6(ipAddress, deviceID);
                    }
                });
            }
        }

        public /* synthetic */ void lambda$onReceivedClientAddress$2$UCarAdapter$6(java.lang.String ipAddress, java.lang.String deviceID) {
            com.ucar.vehiclesdk.UCarAdapter.this.setConnectState(true);
            com.ucar.vehiclesdk.UCarAdapter.this.startUCarChannel(ipAddress);
            com.ucar.vehiclesdk.UCarAdapter.this.updateAudioPlayerControl();
            if (!com.ucar.vehiclesdk.UCarAdapter.this.isWorkInDataTransferMode(deviceID)) {
                com.ucar.vehiclesdk.UCarAdapter.this.mCastManager.setDevice(com.ucar.vehiclesdk.UCarAdapter.this.getDeviceInfo(deviceID));
                int iFlagWfdPerf = android.provider.Settings.Global.getInt(com.ucar.vehiclesdk.UCarAdapter.this.mContext.getContentResolver(), "dump_video_codectime_framerate", 0);
                com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.UCarAdapter.TAG, "iFlagWfdPerf=" + iFlagWfdPerf);
                com.ucar.vehiclesdk.UCarAdapter.this.mCastManager.setFlagWfdPerf(1 == iFlagWfdPerf);
                com.ucar.vehiclesdk.cast.CastManager castManager = com.ucar.vehiclesdk.UCarAdapter.this.mCastManager;
                int i = com.ucar.vehiclesdk.UCarAdapter.this.mVideoDisplayWidth;
                int i2 = com.ucar.vehiclesdk.UCarAdapter.this.mVideoDisplayHeight;
                int i3 = com.ucar.vehiclesdk.UCarAdapter.this.mCastDisplayDensityDpi;
                int i4 = com.ucar.vehiclesdk.UCarAdapter.this.mDisplayFps;
                boolean z = com.ucar.vehiclesdk.UCarAdapter.this.mIsSupportHevc;
                com.ucar.vehiclesdk.UCarAdapter uCarAdapter = com.ucar.vehiclesdk.UCarAdapter.this;
                castManager.startWfdServer(i, i2, i3, i4, z, uCarAdapter.isWorkInFusionCastMode(uCarAdapter.mDeviceID), com.ucar.vehiclesdk.UCarAdapter.this.mIsSupportAvRawPacket);
                com.ucar.vehiclesdk.UCarAdapter.this.setVideoInitialized(true);
            }
            com.ucar.vehiclesdk.UCarAdapter.this.handleChannelStarted();
            com.ucar.vehiclesdk.UCarAdapter.this.stopAdvertise();
        }

        @Override // com.ucar.vehiclesdk.connect.IConnectCallback
        public void onDisconnected(java.lang.String deviceID, final boolean isUserCloseWifi) {
            com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.UCarAdapter.TAG, "onDisconnected, deviceId: " + deviceID);
            if (com.ucar.vehiclesdk.UCarAdapter.this.mCarInitCallback != null) {
                com.ucar.vehiclesdk.UCarAdapter.this.mWorkerHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$6$BVTVC7LQoKpshuqLR2ebXqO1k94
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$onDisconnected$3$UCarAdapter$6(isUserCloseWifi);
                    }
                });
            } else {
                com.easy.logger.EasyLog.i(com.ucar.vehiclesdk.UCarAdapter.TAG, "mCarInitCallback is null, deInit method has called");
            }
        }

        public /* synthetic */ void lambda$onDisconnected$3$UCarAdapter$6(boolean isUserCloseWifi) {
            com.ucar.vehiclesdk.UCarAdapter.this.handleDisconnectRequest(isUserCloseWifi);
        }

        @Override // com.ucar.vehiclesdk.connect.IConnectCallback
        public void onConnectFailed(final java.lang.String deviceID, final int errorCode) {
            com.easy.logger.EasyLog.w(com.ucar.vehiclesdk.UCarAdapter.TAG, "onConnectFailed, errorCode: " + errorCode);
            com.ucar.vehiclesdk.UCarAdapter.this.mWorkerHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$6$NS-NzVsZ2-h8gwf4DBBY36WL3wA
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$onConnectFailed$5$UCarAdapter$6(deviceID, errorCode);
                }
            });
        }

        public /* synthetic */ void lambda$onConnectFailed$5$UCarAdapter$6(java.lang.String deviceID, int errorCode) {
            com.ucar.vehiclesdk.UCarAdapter.this.mTimerThreadHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$6$l39lVisa70VI-uLhvHvDUxJNGdk
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$onConnectFailed$4$UCarAdapter$6();
                }
            });
            if (!com.ucar.vehiclesdk.UCarAdapter.this.isConnected()) {
                com.ucar.vehiclesdk.UCarAdapter.this.handleConnectFailedRequest(deviceID, errorCode);
            }
        }

        public /* synthetic */ void lambda$onConnectFailed$4$UCarAdapter$6() {
            com.ucar.vehiclesdk.UCarAdapter.this.mTimerManager.cancelConnectTimer();
        }

        @Override // com.ucar.vehiclesdk.connect.IConnectCallback
        public void onShareLinkServiceConnected() {
            com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.UCarAdapter.TAG, "onShareLinkServiceConnected");
            com.ucar.vehiclesdk.UCarAdapter.this.mShareLinkLatch.countDown();
        }

        @Override // com.ucar.vehiclesdk.connect.IConnectCallback
        public void onShareLinkServiceDisconnected() {
            com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.UCarAdapter.TAG, "onShareLinkServiceDisconnected");
            com.ucar.vehiclesdk.UCarAdapter.this.mLock.lock();
            com.ucar.vehiclesdk.UCarAdapter.this.mShareLinkLatch = new java.util.concurrent.CountDownLatch(1);
            com.ucar.vehiclesdk.UCarAdapter.this.mLock.unlock();
            com.ucar.vehiclesdk.UCarAdapter.this.mWorkerHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$6$jpVHGPxJbpAO6qRVBEMBLoFpmaY
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$onShareLinkServiceDisconnected$6$UCarAdapter$6();
                }
            });
        }

        public /* synthetic */ void lambda$onShareLinkServiceDisconnected$6$UCarAdapter$6() {
            com.ucar.vehiclesdk.UCarAdapter.this.handleDisconnectRequest(false);
        }

        @Override // com.ucar.vehiclesdk.connect.IConnectCallback
        public void onProgress(java.lang.String deviceId, int step) {
            com.ucar.vehiclesdk.UCarAdapter.this.updateConnectingStep(step);
        }

        @Override // com.ucar.vehiclesdk.connect.IConnectCallback
        public void onUserInterventionNeeded(boolean isTimeout) {
            if (!isTimeout) {
                com.ucar.vehiclesdk.UCarAdapter.this.setConnectPhase(0);
            } else {
                com.ucar.vehiclesdk.UCarAdapter uCarAdapter = com.ucar.vehiclesdk.UCarAdapter.this;
                uCarAdapter.notifyConnectStateChanged(uCarAdapter.mDeviceID, 3, com.ucar.vehiclesdk.UCarConnectState.ErrorCode.ERROR_USER_INTERVENTION_TIMEOUT);
            }
        }

        @Override // com.ucar.vehiclesdk.connect.IConnectCallback
        public int onSelectWorkMode(int supportedWorkModes) {
            com.ucar.vehiclesdk.UCarAdapter uCarAdapter = com.ucar.vehiclesdk.UCarAdapter.this;
            int workMode = uCarAdapter.notifySelectWorkMode(uCarAdapter.mDeviceID, com.ucar.vehiclesdk.UCarCommon.WorkMode.fromInt(supportedWorkModes)).toInt();
            com.ucar.vehiclesdk.UCarAdapter.this.mUCarAudioManager.allowSetCallMode(com.ucar.vehiclesdk.UCarCommon.WorkMode.fromInt(workMode).isSupportNormalCast());
            return workMode;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleDisconnectRequest(boolean isUserCloseWifi) {
        com.easy.logger.EasyLog.d(TAG, "handleDisconnectRequest, isConnected: " + isConnected());
        if (this.mCurrentConnectPhase > 0) {
            updateConnectingStep(0);
        }
        if (isConnected()) {
            java.util.concurrent.CountDownLatch latch = this.mDisconnectLatch;
            if (latch != null) {
                latch.countDown();
            }
            notifyDisconnected(this.mDeviceID, this.mIsUserStopRequested || isUserCloseWifi);
            stopMiracastAndUCarChannelIfNeeded();
        }
    }

    private void stopMiracastAndUCarChannelIfNeeded() {
        if (isConnected()) {
            setConnectState(false);
            stopMiracastAndUCarChannel();
            onRethinkBluetoothConnect(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleConnectFailedRequest(java.lang.String deviceID, int errorCode) {
        stopMiracastAndUCarChannelIfNeeded();
        if (this.mCurrentConnectPhase > 0) {
            updateConnectingStep(0);
        }
        notifyConnectFailed(deviceID, errorCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConnectState(boolean state) {
        com.easy.logger.EasyLog.d(TAG, "setConnectState, state: " + state);
        this.mLock.lock();
        this.mConnected = state;
        this.mLock.unlock();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConnectPhase(int phase) {
        com.easy.logger.EasyLog.d(TAG, "setConnectPhase, phase: " + phase);
        this.mLock.lock();
        this.mCurrentConnectPhase = phase;
        this.mLock.unlock();
        notifyConnectingProgress(this.mDeviceID, phase);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isDeviceConnected() {
        return this.mCurrentConnectPhase == 100;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trySetDeviceConnected() {
        boolean phaseReached = false;
        this.mLock.lock();
        if (isWorkInDataTransferMode(this.mDeviceID)) {
            if (this.mCurrentConnectPhase >= 80) {
                phaseReached = true;
            }
        } else if (this.mCurrentConnectPhase >= 90) {
            phaseReached = true;
        }
        if (phaseReached) {
            updateConnectingStep(12);
            notifyConnectStateChanged(this.mDeviceID, 2, -1);
            com.ucar.vehiclesdk.camera.CameraManager cameraManager = this.mCameraManager;
            if (cameraManager != null) {
                cameraManager.onConnectStateChanged(2);
            }
            this.mTimerManager.cancelConnectTimer();
            java.lang.String macHash = com.share.connect.ble.CarBluetoothMacRecord.getMacInfo(this.mDeviceID, this.mContext);
            if (macHash != null) {
                this.mCurrentConnectBtMac = macHash;
                onRethinkBluetoothConnect(true);
            }
            if (com.ucar.vehiclesdk.test.TestUtil.needActionTest()) {
                startActionTestThread();
            }
            if (com.ucar.vehiclesdk.test.TestUtil.needApiTest()) {
                startApiTestThread();
            }
        }
        this.mLock.unlock();
    }

    private void notifyConnectingProgress(final java.lang.String deviceID, final int progress) {
        this.mUIHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$68A8hC0nfsYdODFE2cBYoM3bgGM
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$notifyConnectingProgress$11$UCarAdapter(deviceID, progress);
            }
        });
    }

    public /* synthetic */ void lambda$notifyConnectingProgress$11$UCarAdapter(java.lang.String deviceID, int progress) {
        for (com.ucar.vehiclesdk.ICarConnectListener listener : this.mCarConnectListeners) {
            if (listener != null) {
                listener.onConnectingProgress(deviceID, progress);
            }
        }
    }

    private void notifyDisconnected(final java.lang.String deviceID, final boolean byUser) {
        com.easy.logger.EasyLog.w(TAG, "notifyDisconnected, deviceId: " + deviceID + ", byUser: " + byUser);
        this.mWorkerHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$JKpOFwg1tpbgg6qF9yTJX3AZX-g
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$notifyDisconnected$12$UCarAdapter(deviceID, byUser);
            }
        });
    }

    public /* synthetic */ void lambda$notifyDisconnected$12$UCarAdapter(java.lang.String deviceID, boolean byUser) {
        if (this.mCurrentConnectPhase >= 90) {
            this.mConnectProxy.close();
        }
        notifyConnectStateChanged(deviceID, 1, byUser ? 11 : -1);
        com.ucar.vehiclesdk.camera.CameraManager cameraManager = this.mCameraManager;
        if (cameraManager != null) {
            cameraManager.onConnectStateChanged(1);
        }
    }

    private void notifyConnectFailed(java.lang.String deviceID, int errorCode) {
        com.easy.logger.EasyLog.w(TAG, "notifyConnectFailed, deviceId: " + deviceID + ", errorCode: " + errorCode);
        notifyConnectStateChanged(deviceID, 3, errorCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyConnectStateChanged(final java.lang.String deviceID, final int state, final int parameter) {
        this.mUIHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$w81cIi4M6dXZcqRX5o1okQ2Xyuc
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$notifyConnectStateChanged$13$UCarAdapter(deviceID, state, parameter);
            }
        });
    }

    public /* synthetic */ void lambda$notifyConnectStateChanged$13$UCarAdapter(java.lang.String deviceID, int state, int parameter) {
        for (com.ucar.vehiclesdk.ICarConnectListener listener : this.mCarConnectListeners) {
            if (listener != null) {
                listener.onConnectStateChanged(deviceID, state, parameter);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.ucar.vehiclesdk.UCarCommon.WorkMode notifySelectWorkMode(java.lang.String deviceID, com.ucar.vehiclesdk.UCarCommon.WorkMode modes) {
        com.ucar.vehiclesdk.UCarCommon.WorkMode mode;
        com.ucar.vehiclesdk.UCarCommon.WorkMode workMode = com.ucar.vehiclesdk.UCarCommon.WorkMode.NORMAL_CAST;
        for (com.ucar.vehiclesdk.ICarConnectListener listener : this.mCarConnectListeners) {
            if (listener != null && (mode = listener.onSelectWorkMode(deviceID, modes)) != null && com.ucar.vehiclesdk.UCarCommon.WorkMode.isValidSelect(mode)) {
                workMode = mode;
            }
        }
        com.easy.logger.EasyLog.d(TAG, "notifySelectWorkMode, deviceId: " + deviceID + ", selectedWorkMode: " + workMode.toInt());
        return workMode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyAppStateChanged(final java.lang.String deviceID, final int appId, final boolean isNeedShow, final int displayMode, final com.ucar.vehiclesdk.UCarCommon.AppState state, long timestamp) {
        this.mLock.lock();
        if (isNeedShow && this.mDisplayMode != displayMode && displayMode != -1) {
            this.mDisplayMode = displayMode;
        }
        if (state == com.ucar.vehiclesdk.UCarCommon.AppState.STARTED || state == com.ucar.vehiclesdk.UCarCommon.AppState.RESUMED) {
            this.mTimerThreadHandler.removeCallbacks(this.mDelayCheckPauseCastIfNeeded);
            this.mLastShownTime = timestamp;
        }
        this.mLock.unlock();
        this.mUIHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$U2M1qCZmraiYuzKqLD-vweezAzs
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$notifyAppStateChanged$14$UCarAdapter(deviceID, appId, isNeedShow, displayMode, state);
            }
        });
    }

    public /* synthetic */ void lambda$notifyAppStateChanged$14$UCarAdapter(java.lang.String deviceID, int appId, boolean isNeedShow, int displayMode, com.ucar.vehiclesdk.UCarCommon.AppState state) {
        com.easy.logger.EasyLog.d(TAG, "notifyAppStateChanged, deviceId: " + deviceID + ", appId: " + appId + ", isNeedShow: " + isNeedShow + ", displayMode: " + displayMode + ", appState: " + state);
        for (com.ucar.vehiclesdk.IPhoneDataListener listener : this.mPhoneDataListeners) {
            if (listener != null) {
                listener.onAppStateChanged(deviceID, appId, isNeedShow, this.mCurrentSourceWidth, this.mCurrentSourceHeight, state);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyAppListChanged(final java.lang.String deviceID, final java.util.List<java.lang.Integer> appIds, final com.ucar.vehiclesdk.UCarCommon.AppListState state) {
        this.mUIHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$SNfVnHG7Qb7hRzLMTTEqeH_Q06I
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$notifyAppListChanged$15$UCarAdapter(deviceID, appIds, state);
            }
        });
    }

    public /* synthetic */ void lambda$notifyAppListChanged$15$UCarAdapter(java.lang.String deviceID, java.util.List appIds, com.ucar.vehiclesdk.UCarCommon.AppListState state) {
        com.easy.logger.EasyLog.d(TAG, "notifyAppListChanged, deviceId: " + deviceID + ", appIds: " + appIds + ", appState: " + state);
        for (com.ucar.vehiclesdk.IPhoneDataListener listener : this.mPhoneDataListeners) {
            if (listener != null) {
                listener.onAppListStateChanged(deviceID, appIds, state);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyCallInfoReceived(final java.lang.String deviceID, final com.ucar.vehiclesdk.UCarCommon.CallInfo callInfo) {
        this.mUIHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$OKNdk1A2vmPO_4QCxOG-g_imgiM
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$notifyCallInfoReceived$16$UCarAdapter(deviceID, callInfo);
            }
        });
    }

    public /* synthetic */ void lambda$notifyCallInfoReceived$16$UCarAdapter(java.lang.String deviceID, com.ucar.vehiclesdk.UCarCommon.CallInfo callInfo) {
        com.easy.logger.EasyLog.d(TAG, "notifyCallInfoReceived, deviceId: " + deviceID + ", callInfo: " + callInfo);
        for (com.ucar.vehiclesdk.IPhoneDataListener listener : this.mPhoneDataListeners) {
            if (listener != null) {
                listener.onCallInfoReceived(deviceID, callInfo);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyPOIAddressReceived(final java.lang.String deviceID, final com.ucar.vehiclesdk.UCarCommon.POIAddress address) {
        this.mUIHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$SfPL_zK8cNUf4jmH5GeczDf4TIs
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$notifyPOIAddressReceived$17$UCarAdapter(deviceID, address);
            }
        });
    }

    public /* synthetic */ void lambda$notifyPOIAddressReceived$17$UCarAdapter(java.lang.String deviceID, com.ucar.vehiclesdk.UCarCommon.POIAddress address) {
        com.easy.logger.EasyLog.d(TAG, "notifyPOIAddressReceived, deviceId: " + deviceID + ", poiAddress: " + address);
        for (com.ucar.vehiclesdk.IPhoneDataListener listener : this.mPhoneDataListeners) {
            if (listener != null) {
                listener.onPOIReceived(deviceID, address);
            }
        }
    }

    private void stopMiracastAndUCarChannel() {
        com.easy.logger.EasyLog.i(TAG, "stopMiracastAndUCarChannel");
        this.mTimerThreadHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$aucLWgApZL6pWCJKi6z-IXmDKBQ
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$stopMiracastAndUCarChannel$18$UCarAdapter();
            }
        });
        boolean needExitProcess = false;
        this.mLock.lock();
        try {
            try {
                com.ucar.vehiclesdk.audio.UCarAudioManager uCarAudioManager = this.mUCarAudioManager;
                if (uCarAudioManager != null && this.mAudioInitialized) {
                    this.mAudioInitialized = false;
                    uCarAudioManager.stop();
                }
                if (this.mCameraManager != null && this.mCameraInitialized.get()) {
                    this.mCameraInitialized.set(false);
                    this.mCameraManager.stop();
                }
                com.ucar.vehiclesdk.datacenter.SensorManager sensorManager = this.mSensorManager;
                if (sensorManager != null && this.mSensorInitialized) {
                    this.mSensorInitialized = false;
                    sensorManager.stop();
                }
                com.ucar.vehiclesdk.control.ControlManager controlManager = this.mControlManager;
                if (controlManager != null) {
                    this.mCurrentConnectBtMac = null;
                    controlManager.stop();
                }
                com.ucar.vehiclesdk.datacenter.CarCertManager carCertManager = this.mCarCertManager;
                if (carCertManager != null) {
                    carCertManager.stop();
                }
                final java.util.concurrent.CountDownLatch waitForExit = new java.util.concurrent.CountDownLatch(1);
                if (this.mCastManager != null && this.mVideoInitialized) {
                    this.mVideoInitialized = false;
                    new java.lang.Thread(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$anqOEep7KkidDgPf9adOAAO7bN8
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.lambda$stopMiracastAndUCarChannel$19$UCarAdapter(waitForExit);
                        }
                    }).start();
                    try {
                        if (waitForExit.await(500L, java.util.concurrent.TimeUnit.MILLISECONDS)) {
                            com.easy.logger.EasyLog.d(TAG, "stop sink tasks have been done.");
                        } else {
                            com.easy.logger.EasyLog.e(TAG, "stop sink not be fully executed, we need exit process.");
                            needExitProcess = true;
                        }
                    } catch (java.lang.InterruptedException e) {
                        com.easy.logger.EasyLog.e(TAG, "catch InterruptedException", e);
                    }
                }
            } catch (java.lang.Throwable th) {
                this.mLock.unlock();
                throw th;
            }
        } catch (java.lang.Exception e2) {
            com.easy.logger.EasyLog.e(TAG, "stopMiracastAndUCarChannel Exception", e2);
        }
        this.mLock.unlock();
        com.easy.logger.EasyLog.d(TAG, "stopMiracastAndUCarChannel done~");
        if (needExitProcess) {
            com.easy.logger.EasyLog.e(TAG, "exit process while stop the sink failed");
            java.lang.System.exit(0);
        }
    }

    public /* synthetic */ void lambda$stopMiracastAndUCarChannel$18$UCarAdapter() {
        this.mTimerManager.cancelHeartBeatTimer();
        this.mTimerManager.cancelConnectTimer();
    }

    public /* synthetic */ void lambda$stopMiracastAndUCarChannel$19$UCarAdapter(java.util.concurrent.CountDownLatch waitForExit) {
        this.mCastManager.stopWfdServer();
        waitForExit.countDown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isConnected() {
        return this.mConnected;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.ucar.vehiclesdk.MDevice getDeviceInfo(java.lang.String deviceID) {
        com.ucar.vehiclesdk.connect.UCarConnectProxy uCarConnectProxy = this.mConnectProxy;
        return uCarConnectProxy != null ? uCarConnectProxy.getMDevice(deviceID) : new com.ucar.vehiclesdk.MDevice();
    }

    private boolean isWorkInNormalCastMode(java.lang.String deviceID) {
        return getDeviceInfo(deviceID).getSelectedWorkMode() == com.ucar.vehiclesdk.UCarCommon.WorkMode.NORMAL_CAST.toInt();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isWorkInDataTransferMode(java.lang.String deviceID) {
        return getDeviceInfo(deviceID).getSelectedWorkMode() == com.ucar.vehiclesdk.UCarCommon.WorkMode.DATA_TRANSFER.toInt();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isWorkInFusionCastMode(java.lang.String deviceID) {
        int selectedWorkMode = getDeviceInfo(deviceID).getSelectedWorkMode();
        return selectedWorkMode == com.ucar.vehiclesdk.UCarCommon.WorkMode.APP_FULLSCREEN_CAST.toInt() || selectedWorkMode == com.ucar.vehiclesdk.UCarCommon.WorkMode.APP_WINDOW_CAST.toInt();
    }

    private void startActionTestThread() {
        com.easy.logger.EasyLog.d(TAG, "Test : start send touch event.");
        if (this.mActionTestThread == null) {
            this.mActionTestThread = new com.ucar.vehiclesdk.test.TestClickActionThread(this.mVideoDisplayWidth, this.mVideoDisplayHeight);
        }
        this.mActionTestThread.start();
    }

    private void startApiTestThread() {
        com.easy.logger.EasyLog.d(TAG, "start UCarAdapter api Test");
        if (this.mApiTestThread == null) {
            this.mApiTestThread = new com.ucar.vehiclesdk.test.UCarApiTestThread(this.mContext);
        }
        if (!this.mApiTestThread.isAlive()) {
            this.mApiTestThread.start();
        }
    }

    private void closeTestThread() {
        com.ucar.vehiclesdk.test.TestClickActionThread testClickActionThread = this.mActionTestThread;
        if (testClickActionThread != null) {
            testClickActionThread.interrupt();
        }
        com.ucar.vehiclesdk.test.UCarApiTestThread uCarApiTestThread = this.mApiTestThread;
        if (uCarApiTestThread != null) {
            uCarApiTestThread.close();
        }
    }

    public int getConnectType(java.lang.String deviceID) {
        com.ucar.vehiclesdk.MDevice device;
        com.ucar.vehiclesdk.connect.UCarConnectProxy uCarConnectProxy = this.mConnectProxy;
        if (uCarConnectProxy != null && (device = uCarConnectProxy.getMDevice(deviceID)) != null) {
            return device.getConnectType();
        }
        return 1;
    }

    public int getCurrentConnectPhase() {
        this.mLock.lock();
        int progress = this.mCurrentConnectPhase;
        this.mLock.unlock();
        return progress;
    }

    private boolean startAdvertiseInternal(final boolean isReconnect, final java.lang.String phoneId) {
        if (this.mConnectProxy != null && this.mWorkerHandler != null && !isConnected() && this.mIsInitialized) {
            return this.mWorkerHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$IR7nMKRDnS5ISAupn5Wv6WNumeI
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$startAdvertiseInternal$20$UCarAdapter(isReconnect, phoneId);
                }
            });
        }
        return false;
    }

    public /* synthetic */ void lambda$startAdvertiseInternal$20$UCarAdapter(boolean isReconnect, java.lang.String phoneId) {
        this.mConnectProxy.startAdvertise(isReconnect, phoneId, this.mCarConfig);
    }

    public boolean startAdvertise() {
        return startAdvertise(null);
    }

    public boolean startAdvertise(java.lang.String phoneId) {
        if (phoneId != null) {
            java.lang.String phoneMacInfo = com.share.connect.ble.CarBluetoothMacRecord.getMacInfo(phoneId, this.mContext);
            if (phoneMacInfo == null) {
                com.easy.logger.EasyLog.e(TAG, "invalid phone id : " + phoneId);
                return false;
            }
        }
        this.mLock.lock();
        boolean isReconnect = false;
        if (!this.mIsUserStopRequested) {
            isReconnect = true;
            this.mIsUserStopRequested = true;
        }
        this.mLock.unlock();
        return startAdvertiseInternal(isReconnect, phoneId);
    }

    public boolean stopAdvertise() {
        android.os.Handler handler;
        if (this.mConnectProxy != null && (handler = this.mWorkerHandler) != null) {
            return handler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$0lr4H7NVKG9LU6OlIXc5rp_nHhg
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$stopAdvertise$21$UCarAdapter();
                }
            });
        }
        return false;
    }

    public /* synthetic */ void lambda$stopAdvertise$21$UCarAdapter() {
        this.mConnectProxy.stopAdvertise();
    }

    public void enableUsbDeviceDetection(final boolean enable) {
        android.os.Handler handler;
        if (this.mConnectProxy != null && (handler = this.mWorkerHandler) != null) {
            handler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$m75z0bEQBmLYVRT5kkmju2xnaeg
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$enableUsbDeviceDetection$22$UCarAdapter(enable);
                }
            });
        }
    }

    public /* synthetic */ void lambda$enableUsbDeviceDetection$22$UCarAdapter(boolean enable) {
        this.mConnectProxy.enableUsbDeviceScanning(enable);
    }

    public boolean init(@androidx.annotation.NonNull final android.content.Context applicationContext, @androidx.annotation.NonNull final com.ucar.vehiclesdk.UCarConfig carConfig, @androidx.annotation.NonNull final com.ucar.vehiclesdk.ICarInitCallback carInitCallback) {
        if (!startHandlerThread()) {
            carInitCallback.onInitFailed(com.ucar.vehiclesdk.UCarConnectState.ErrorCode.ERROR_INIT_FAILED);
            return false;
        }
        return this.mWorkerHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$6hVDeI_acacwfkw5dmvctBt39HU
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$init$23$UCarAdapter(carInitCallback, carConfig, applicationContext);
            }
        });
    }

    public /* synthetic */ void lambda$init$23$UCarAdapter(com.ucar.vehiclesdk.ICarInitCallback carInitCallback, com.ucar.vehiclesdk.UCarConfig carConfig, android.content.Context applicationContext) {
        com.easy.logger.EasyLog.d(TAG, "init, sdk version: v1.5.3-202401092110-支持方控");
        if (this.mIsInitialized) {
            com.easy.logger.EasyLog.w(TAG, "the adapter was initialized, just return!");
            return;
        }
        this.mCarInitCallback = carInitCallback;
        byte[] carId = carConfig.getCarBrMac();
        if (carId == null || carId.length != 6) {
            com.easy.logger.EasyLog.e(TAG, "carId is invalid, the length must be 6 size!");
            this.mCarInitCallback.onInitFailed(com.ucar.vehiclesdk.UCarConnectState.ErrorCode.ERROR_INVALID_PARAMETER);
            return;
        }
        this.mCarConfig = carConfig;
        java.lang.System.arraycopy(carId, 0, this.mCarDeviceId, 0, 6);
        this.mVideoDisplayHeight = this.mCarConfig.getVideoDisplayHeight();
        this.mVideoDisplayWidth = this.mCarConfig.getVideoDisplayWidth();
        this.mCastDisplayDensityDpi = this.mCarConfig.getDpi();
        this.mDisplayFps = this.mCarConfig.getFps();
        this.mIsSupportHevc = this.mCarConfig.isSupportHevc();
        this.mIsSupportAvRawPacket = this.mCarConfig.isSupportAvRawPacket();
        byte[] customField = carConfig.getCarCustomField();
        if (customField != null && customField.length == 2) {
            java.lang.System.arraycopy(customField, 0, this.mVendorCustomField, 0, 2);
        }
        com.easy.logger.EasyLog.d(TAG, "init adapter");
        boolean result = init(applicationContext);
        if (!result) {
            this.mCarInitCallback.onInitFailed(com.ucar.vehiclesdk.UCarConnectState.ErrorCode.ERROR_INIT_FAILED);
            com.easy.logger.EasyLog.e(TAG, "init adapter failed!");
            return;
        }
        updateVideoSourceSize(this.mVideoDisplayWidth, this.mVideoDisplayHeight);
        this.mLock.lock();
        try {
            try {
                boolean linkServerInit = this.mShareLinkLatch.await(3000L, java.util.concurrent.TimeUnit.MILLISECONDS);
                if (linkServerInit) {
                    this.mIsInitialized = true;
                    com.ucar.vehiclesdk.ICarInitCallback iCarInitCallback = this.mCarInitCallback;
                    if (iCarInitCallback != null) {
                        iCarInitCallback.onInitSuccess();
                    }
                } else {
                    this.mIsInitialized = false;
                    com.easy.logger.EasyLog.e(TAG, "init adapter failed!");
                    com.ucar.vehiclesdk.ICarInitCallback iCarInitCallback2 = this.mCarInitCallback;
                    if (iCarInitCallback2 != null) {
                        iCarInitCallback2.onInitFailed(com.ucar.vehiclesdk.UCarConnectState.ErrorCode.ERROR_INIT_FAILED);
                    }
                }
            } catch (java.lang.InterruptedException e) {
                this.mIsInitialized = false;
                com.easy.logger.EasyLog.e(TAG, "init adapter interrupt.", e);
            }
        } finally {
            this.mLock.unlock();
        }
    }

    public void deInit() {
        com.easy.logger.EasyLog.d(TAG, "deInit");
        if (this.mWorkerHandler == null) {
            com.easy.logger.EasyLog.e(TAG, "stop cast must be called after successful initialization");
            return;
        }
        final java.util.concurrent.CountDownLatch waitForExit = new java.util.concurrent.CountDownLatch(1);
        boolean postResult = this.mWorkerHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$6L6jFHMXySSyTVyU8fyziosoLuA
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$deInit$24$UCarAdapter(waitForExit);
            }
        });
        if (!postResult) {
            com.easy.logger.EasyLog.w(TAG, "add deInit tasks failed.");
        } else {
            try {
                if (waitForExit.await(500L, java.util.concurrent.TimeUnit.MILLISECONDS)) {
                    com.easy.logger.EasyLog.d(TAG, "deInit tasks have been done.");
                } else {
                    com.easy.logger.EasyLog.d(TAG, "deInit may not be fully executed.");
                }
            } catch (java.lang.InterruptedException e) {
                com.easy.logger.EasyLog.e(TAG, "catch InterruptedException", e);
            }
        }
        closeTestThread();
    }

    public /* synthetic */ void lambda$deInit$24$UCarAdapter(java.util.concurrent.CountDownLatch waitForExit) {
        this.mIsInitialized = false;
        this.mCarInitCallback = null;
        this.mIsUserStopRequested = true;
        stopAdvertise();
        com.ucar.vehiclesdk.connect.UCarConnectProxy uCarConnectProxy = this.mConnectProxy;
        if (uCarConnectProxy != null) {
            uCarConnectProxy.enableUsbDeviceScanning(false);
            this.mConnectProxy.disconnect();
        }
        handleDisconnectRequest(false);
        this.mPhoneDataListeners.clear();
        this.mCarConnectListeners.clear();
        com.ucar.vehiclesdk.camera.CameraManager cameraManager = this.mCameraManager;
        if (cameraManager != null) {
            cameraManager.unRegisterInfoListener(null);
        }
        waitForExit.countDown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateVideoSourceSize(int sourceWidth, int sourceHeight) {
        this.mLock.lock();
        this.mCurrentSourceWidth = sourceWidth;
        this.mSourceWidth = sourceWidth;
        this.mCurrentSourceHeight = sourceHeight;
        this.mSourceHeight = sourceHeight;
        this.mUibcManager.setSourceWidth(sourceWidth);
        this.mUibcManager.setSourceHeight(sourceHeight);
        this.mLock.unlock();
    }

    public boolean startCast(android.view.Surface surface, int displayWidth, int displayHeight) {
        return startCast(surface, displayWidth, displayHeight, null);
    }

    public boolean startCast(final android.view.Surface surface, final int displayWidth, final int displayHeight, final com.ucar.vehiclesdk.IAppSurfaceStateListener listener) {
        com.easy.logger.EasyLog.d(TAG, "startCast, width: " + displayWidth + ", height: " + displayHeight);
        android.os.Handler handler = this.mWorkerHandler;
        if (handler == null || !this.mIsInitialized) {
            com.easy.logger.EasyLog.e(TAG, "start cast must be called after successful initialization");
            return false;
        }
        return handler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$-y0UWoUNLDafu5oZM0fzCWcLVDo
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$startCast$25$UCarAdapter(displayWidth, displayHeight, surface, listener);
            }
        });
    }

    public /* synthetic */ void lambda$startCast$25$UCarAdapter(int displayWidth, int displayHeight, android.view.Surface surface, com.ucar.vehiclesdk.IAppSurfaceStateListener listener) {
        this.mUibcManager.setDisplayWidth(displayWidth);
        this.mUibcManager.setDisplayHeight(displayHeight);
        boolean ret = this.mCastManager.startCast(surface, this.mSourceWidth, this.mSourceHeight, this.mCarConfig.isSupportLowLatencyDecodingMode(), this.mLastShownTime, listener) && this.mControlManager.sendGotoForeground(true);
        if (!ret) {
            com.easy.logger.EasyLog.e(TAG, "start cast failed.");
        }
    }

    public boolean pauseCast() {
        return pauseCast(true);
    }

    public boolean pauseCast(boolean gotoBackground) {
        com.easy.logger.EasyLog.d(TAG, "pauseCast, gotoBackground: " + gotoBackground);
        if (this.mWorkerHandler == null || !this.mIsInitialized) {
            com.easy.logger.EasyLog.e(TAG, "start cast must be called after successful initialization");
            return false;
        }
        this.mTimerThreadHandler.removeCallbacks(this.mDelayCheckPauseCastIfNeeded);
        this.mCastManager.pauseCast();
        if (gotoBackground) {
            return this.mWorkerHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$GDkAYBzJhtlyjdRmOSx5MFl5Tbk
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$pauseCast$26$UCarAdapter();
                }
            });
        }
        return true;
    }

    public /* synthetic */ void lambda$pauseCast$26$UCarAdapter() {
        com.ucar.vehiclesdk.control.ControlManager controlManager = this.mControlManager;
        if (controlManager != null) {
            controlManager.sendGotoBackground();
        }
    }

    public void registerCarConnectListener(com.ucar.vehiclesdk.ICarConnectListener listener) {
        if (!this.mCarConnectListeners.contains(listener)) {
            this.mCarConnectListeners.add(listener);
        }
    }

    public void unregisterCarConnectListener(com.ucar.vehiclesdk.ICarConnectListener listener) {
        this.mCarConnectListeners.remove(listener);
    }

    public void registerPhoneDataListener(com.ucar.vehiclesdk.IPhoneDataListener listener) {
        if (!this.mPhoneDataListeners.contains(listener)) {
            this.mPhoneDataListeners.add(listener);
        }
    }

    public void unregisterPhoneDataListener(com.ucar.vehiclesdk.IPhoneDataListener listener) {
        this.mPhoneDataListeners.remove(listener);
    }

    public void registerCameraInfoListener(com.ucar.vehiclesdk.ICameraInfoListener listener) {
        com.ucar.vehiclesdk.camera.CameraManager cameraManager = this.mCameraManager;
        if (cameraManager != null) {
            cameraManager.registerInfoListener(listener);
        }
    }

    public void unregisterCameraInfoListener(com.ucar.vehiclesdk.ICameraInfoListener listener) {
        com.ucar.vehiclesdk.camera.CameraManager cameraManager = this.mCameraManager;
        if (cameraManager != null) {
            cameraManager.unRegisterInfoListener(listener);
        }
    }

    public void registerAudioRecorderListener(com.ucar.vehiclesdk.ICarAudioRecorderListener listener) {
        com.ucar.vehiclesdk.audio.UCarAudioManager uCarAudioManager = this.mUCarAudioManager;
        if (uCarAudioManager != null) {
            uCarAudioManager.registerAudioRecorderListener(listener);
        }
    }

    public void unregisterAudioRecorderListener(com.ucar.vehiclesdk.ICarAudioRecorderListener listener) {
        com.ucar.vehiclesdk.audio.UCarAudioManager uCarAudioManager = this.mUCarAudioManager;
        if (uCarAudioManager != null) {
            uCarAudioManager.unregisterAudioRecorderListener(listener);
        }
    }

    public boolean sendMicRecordData(int size, short[] data, long timeStamp) {
        com.ucar.vehiclesdk.audio.UCarAudioManager uCarAudioManager = this.mUCarAudioManager;
        if (uCarAudioManager != null) {
            return uCarAudioManager.sendMicRecordData(size, data, timeStamp);
        }
        return false;
    }

    public boolean sendTouchEvent(int action, int count, int[] trackID, int[] x, int[] y) {
        com.ucar.vehiclesdk.control.UibcManager uibcManager = this.mUibcManager;
        if (uibcManager != null) {
            return uibcManager.sendTouchEvent(action, count, trackID, x, y);
        }
        return false;
    }

    public boolean sendKeyEvent(com.ucar.vehiclesdk.UCarCommon.KeyEventActionType action, com.ucar.vehiclesdk.UCarCommon.KeyCodeType keycode, int metaState) {
        if (keycode == null || this.mControlManager == null) {
            return false;
        }
        com.easy.logger.EasyLog.i(TAG, "sendKeyEvent, action: " + action + ", keycode: " + keycode + ", metaState: " + metaState);
        return this.mControlManager.sendKeyEventToPhone(action, keycode, metaState);
    }

    public boolean sendGPSInfo(com.ucar.vehiclesdk.UCarCommon.GPSInfo info) {
        if (this.mSensorManager != null) {
            com.easy.logger.EasyLog.i(TAG, "sendGPSInfo");
            return this.mSensorManager.sendGpsData(info);
        }
        return false;
    }

    public boolean sendLightsInfo(com.ucar.vehiclesdk.UCarCommon.LightsInfo info) {
        if (this.mSensorManager != null) {
            com.easy.logger.EasyLog.i(TAG, "sendLightsInfo");
            return this.mSensorManager.sendLightsData(info);
        }
        return false;
    }

    public boolean sendGyroscopeInfo(com.ucar.vehiclesdk.UCarCommon.GyroscopeInfo info) {
        if (this.mSensorManager != null) {
            com.easy.logger.EasyLog.i(TAG, "sendGyroscopeInfo");
            return this.mSensorManager.sendGyroScopeData(info);
        }
        return false;
    }

    public boolean sendAccelerationInfo(com.ucar.vehiclesdk.UCarCommon.AccelerationInfo info) {
        if (this.mSensorManager != null) {
            com.easy.logger.EasyLog.i(TAG, "sendAccelerationInfo");
            return this.mSensorManager.sendAccelerationData(info);
        }
        return false;
    }

    public boolean sendOilInfo(com.ucar.vehiclesdk.UCarCommon.OilInfo info) {
        if (this.mSensorManager != null) {
            com.easy.logger.EasyLog.i(TAG, "sendOilInfo");
            return this.mSensorManager.sendOilData(info);
        }
        return false;
    }

    public boolean sendBatteryInfo(com.ucar.vehiclesdk.UCarCommon.BatteryInfo info) {
        return false;
    }

    public boolean sendGearStateInfo(com.ucar.vehiclesdk.UCarCommon.GearStateInfo info) {
        if (this.mSensorManager != null) {
            com.easy.logger.EasyLog.i(TAG, "sendGearStateInfo");
            return this.mSensorManager.sendGearData(info);
        }
        return false;
    }

    public boolean sendLightSensorInfo(com.ucar.vehiclesdk.UCarCommon.LightSensorInfo info) {
        if (this.mSensorManager != null) {
            com.easy.logger.EasyLog.i(TAG, "sendLightSensorInfo");
            return this.mSensorManager.sendLightSensorInfoData(info);
        }
        return false;
    }

    public boolean sendVRCMD(com.ucar.vehiclesdk.UCarCommon.VRCmdType type, java.lang.String source) {
        if (this.mControlManager != null) {
            com.easy.logger.EasyLog.i(TAG, "sendVRCMD, type: " + type + ", source: " + source);
            return this.mControlManager.sendVRCmdToPhone(type, source);
        }
        return false;
    }

    public boolean notifyHungUpCall() {
        com.ucar.vehiclesdk.control.ControlManager controlManager = this.mControlManager;
        if (controlManager != null) {
            return controlManager.sendCallHungUp();
        }
        return false;
    }

    public boolean notifySwitchDayOrNight(com.ucar.vehiclesdk.UCarCommon.DayNightMode mode) {
        com.easy.logger.EasyLog.d(TAG, "notifySwitchDayOrNight: " + mode);
        com.ucar.vehiclesdk.connect.UCarConnectProxy uCarConnectProxy = this.mConnectProxy;
        if (uCarConnectProxy != null) {
            uCarConnectProxy.updateDayOrNightMode(mode.getValue());
        }
        com.ucar.vehiclesdk.control.ControlManager controlManager = this.mControlManager;
        if (controlManager != null) {
            return controlManager.sendSwitchDayOrNight(mode);
        }
        return false;
    }

    public boolean awakenVoiceAssistant(byte[] pcmData, com.ucar.vehiclesdk.UCarCommon.AudioFormat audioFormat, java.lang.String source) {
        com.ucar.vehiclesdk.control.ControlManager controlManager = this.mControlManager;
        if (controlManager != null) {
            return controlManager.sendAwakenVoiceAssistant(pcmData, audioFormat, source);
        }
        return false;
    }

    public void addCamera(com.ucar.vehiclesdk.UCarCommon.CameraInfo cameraInfo) {
        com.ucar.vehiclesdk.control.ControlManager controlManager = this.mControlManager;
        if (controlManager != null && this.mCameraManager != null) {
            controlManager.notifyAddCamera(com.ucar.vehiclesdk.camera.CameraManager.createNotifyAddMessage(cameraInfo));
        }
    }

    public void removeCamera(java.lang.String[] ids) {
        com.ucar.vehiclesdk.control.ControlManager controlManager = this.mControlManager;
        if (controlManager != null && this.mCameraManager != null) {
            controlManager.notifyRemoveCamera(com.ucar.vehiclesdk.camera.CameraManager.createNotifyRemoveMessage(ids));
        }
    }

    public void notifyCameraStateChanged(java.lang.String id, com.ucar.vehiclesdk.UCarCommon.CameraState state) {
        com.ucar.vehiclesdk.control.ControlManager controlManager = this.mControlManager;
        if (controlManager != null) {
            controlManager.notifyCameraStateChanged(id, state);
        }
    }

    public void sendCameraData(com.ucar.vehiclesdk.UCarCommon.VideoType type, java.nio.ByteBuffer buffer, short frameNumber) {
        com.ucar.vehiclesdk.camera.CameraManager cameraManager = this.mCameraManager;
        if (cameraManager != null) {
            cameraManager.sendCameraData(type, buffer, frameNumber);
        }
    }

    public static java.lang.String getPhoneIdByBtMac(java.lang.String mac, android.content.Context context) {
        return com.share.connect.ble.CarBluetoothMacRecord.getPhoneIdByBtMac(mac, context);
    }

    public boolean disconnect() {
        boolean result;
        if (this.mControlManager != null) {
            this.mIsUserStopRequested = true;
            result = this.mControlManager.sendDisconnect();
        } else {
            result = false;
        }
        if (result) {
            java.util.concurrent.CountDownLatch countDownLatch = new java.util.concurrent.CountDownLatch(1);
            this.mDisconnectLatch = countDownLatch;
            try {
                if (countDownLatch.await(200L, java.util.concurrent.TimeUnit.MILLISECONDS)) {
                    com.easy.logger.EasyLog.d(TAG, "disconnect tasks have been done.");
                } else {
                    com.easy.logger.EasyLog.e(TAG, "disconnect not be fully executed.");
                    result = false;
                }
            } catch (java.lang.InterruptedException e) {
                com.easy.logger.EasyLog.e(TAG, "catch InterruptedException", e);
            }
            this.mDisconnectLatch = null;
        }
        com.easy.logger.EasyLog.d(TAG, "disconnect, result: " + result);
        return result;
    }

    public static void deletePhoneById(@androidx.annotation.NonNull android.content.Context context, @androidx.annotation.NonNull java.lang.String deviceId) {
        com.easy.logger.EasyLog.d(TAG, "deletePhoneById, deviceId: " + deviceId);
        com.share.connect.ble.CarBluetoothMacRecord macRecord = new com.share.connect.ble.CarBluetoothMacRecord(context);
        macRecord.deleteAction(deviceId);
        com.share.connect.security.ServerKeyNegotiator.deletePhoneById(context, deviceId);
    }

    public void allowGainAudioFocus() {
        com.easy.logger.EasyLog.d(TAG, "allowGainAudioFocus");
        this.mUCarAudioManager.allowGainAudioFocus();
    }

    public boolean abandonAudioFocus() {
        com.easy.logger.EasyLog.d(TAG, "abandonAudioFocus");
        return this.mUCarAudioManager.abandonAudioFocus();
    }

    public java.util.ArrayList<com.ucar.vehiclesdk.UCarCommon.AppGeneralInfo> getAppList(@androidx.annotation.NonNull java.lang.String deviceId) {
        com.easy.logger.EasyLog.d(TAG, "getAppList, deviceId: " + deviceId);
        if (isWorkInNormalCastMode(deviceId)) {
            java.util.ArrayList<com.ucar.vehiclesdk.UCarCommon.AppGeneralInfo> list = new java.util.ArrayList<>();
            list.add(new com.ucar.vehiclesdk.UCarCommon.AppGeneralInfo(0, getDeviceInfo(deviceId).getProductIconName(), com.ucar.vehiclesdk.UCarCommon.AppCategory.MEDIA));
            return list;
        }
        com.ucar.vehiclesdk.control.ControlManager controlManager = this.mControlManager;
        if (controlManager != null) {
            final java.util.ArrayList<com.ucar.vehiclesdk.UCarCommon.AppGeneralInfo> list2 = controlManager.getAppList();
            com.easy.logger.EasyLog.d(TAG, new com.easy.logger.EasyLog.LazyPrintFunction() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$fI1TWF9E1422TLaOtMfv0zjPjnk
                @Override // com.easy.logger.EasyLog.LazyPrintFunction
                public final java.lang.String lazyPrint() {
                    return com.ucar.vehiclesdk.UCarAdapter.lambda$getAppList$27(list2);
                }
            });
            return list2;
        }
        return null;
    }

    static /* synthetic */ java.lang.String lambda$getAppList$27(java.util.ArrayList list) {
        return "getAppList, list: " + list;
    }

    static /* synthetic */ java.lang.String lambda$getAppDetailInfo$28(java.lang.String deviceId, java.util.List appIds) {
        return "getAppDetailInfo, deviceId: " + deviceId + ", appIds: " + appIds;
    }

    public java.util.ArrayList<com.ucar.vehiclesdk.UCarCommon.AppDetailInfo> getAppDetailInfo(final java.lang.String deviceId, final java.util.List<java.lang.Integer> appIds) {
        com.easy.logger.EasyLog.d(TAG, new com.easy.logger.EasyLog.LazyPrintFunction() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$b_h_Pl2KLjAZEVRHDITVw4U6Aqo
            @Override // com.easy.logger.EasyLog.LazyPrintFunction
            public final java.lang.String lazyPrint() {
                return com.ucar.vehiclesdk.UCarAdapter.lambda$getAppDetailInfo$28(deviceId, appIds);
            }
        });
        if (appIds.size() > 20) {
            com.easy.logger.EasyLog.e(TAG, "app id list can not be larger than 20");
            return null;
        }
        if (isWorkInNormalCastMode(deviceId)) {
            java.util.ArrayList<com.ucar.vehiclesdk.UCarCommon.AppDetailInfo> list = new java.util.ArrayList<>(1);
            list.add(new com.ucar.vehiclesdk.UCarCommon.AppDetailInfo(new com.ucar.vehiclesdk.UCarCommon.AppGeneralInfo(0, getDeviceInfo(deviceId).getProductIconName(), com.ucar.vehiclesdk.UCarCommon.AppCategory.MEDIA), com.share.connect.ShareLinkService.ACTION_INIT_SERVICE, getDeviceInfo(deviceId).getProductIcon()));
            return list;
        }
        com.ucar.vehiclesdk.control.ControlManager controlManager = this.mControlManager;
        if (controlManager == null) {
            return null;
        }
        final java.util.ArrayList<com.ucar.vehiclesdk.UCarCommon.AppDetailInfo> list2 = controlManager.getAppDetailInfo(appIds);
        com.easy.logger.EasyLog.d(TAG, new com.easy.logger.EasyLog.LazyPrintFunction() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$wtNj38zKTaQhujmF9UyPL3v5Zu4
            @Override // com.easy.logger.EasyLog.LazyPrintFunction
            public final java.lang.String lazyPrint() {
                return com.ucar.vehiclesdk.UCarAdapter.lambda$getAppDetailInfo$29(list2);
            }
        });
        return list2;
    }

    static /* synthetic */ java.lang.String lambda$getAppDetailInfo$29(java.util.ArrayList list) {
        return "getAppDetailInfo, list: " + list;
    }

    public boolean startApp(java.lang.String str, final int i, final boolean z) {
        com.easy.logger.EasyLog.d(TAG, "startApp, deviceId: " + str + ", appId: " + i + ", isUseDefaultOrientation: " + z);
        if (isWorkInNormalCastMode(str)) {
            this.mWorkerHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$9Nz293IzugZXByro9a2_X5UA2x8
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$startApp$30$UCarAdapter(i, z);
                }
            });
            return true;
        }
        if (this.mControlManager == null) {
            return false;
        }
        this.mTimerThreadHandler.removeCallbacks(this.mDelayCheckPauseCastIfNeeded);
        this.mTimerThreadHandler.postDelayed(this.mDelayCheckPauseCastIfNeeded, 3000L);
        return this.mControlManager.sendGotoForeground(false) && this.mControlManager.invokeApp(i, com.ucar.databus.proto.UCarProto.AppInvokeCategory.START, !z ? 1 : 0);
    }

    public /* synthetic */ void lambda$startApp$30$UCarAdapter(int i, boolean z) {
        notifyAppStateChanged(this.mDeviceID, i, true, !z ? 1 : 0, com.ucar.vehiclesdk.UCarCommon.AppState.STARTED, 0L);
    }

    public boolean startApp(java.lang.String deviceId, int appId) {
        return startApp(deviceId, appId, true);
    }

    public boolean stopApp(java.lang.String deviceId, final int appId) {
        com.easy.logger.EasyLog.d(TAG, "stopApp, deviceId: " + deviceId + ", appId: " + appId);
        if (isWorkInNormalCastMode(deviceId)) {
            this.mWorkerHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.-$$Lambda$UCarAdapter$sQThVPHzaQYq3iY0NdDeeV6vt4c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$stopApp$31$UCarAdapter(appId);
                }
            });
            return true;
        }
        com.ucar.vehiclesdk.control.ControlManager controlManager = this.mControlManager;
        if (controlManager != null) {
            return controlManager.invokeApp(appId, com.ucar.databus.proto.UCarProto.AppInvokeCategory.STOP);
        }
        return false;
    }

    public /* synthetic */ void lambda$stopApp$31$UCarAdapter(int appId) {
        notifyAppStateChanged(this.mDeviceID, appId, false, this.mDisplayMode, com.ucar.vehiclesdk.UCarCommon.AppState.STOPPED, 0L);
    }

    public boolean pauseApp(java.lang.String deviceId, int appId) {
        com.easy.logger.EasyLog.d(TAG, "pauseApp, deviceId: " + deviceId + ", appId: " + appId);
        if (isWorkInNormalCastMode(deviceId)) {
            return true;
        }
        com.ucar.vehiclesdk.control.ControlManager controlManager = this.mControlManager;
        if (controlManager != null) {
            return controlManager.invokeApp(appId, com.ucar.databus.proto.UCarProto.AppInvokeCategory.PAUSE);
        }
        return false;
    }

    public boolean resumeApp(java.lang.String deviceId, int appId) {
        com.easy.logger.EasyLog.d(TAG, "resumeApp, deviceId: " + deviceId + ", appId: " + appId);
        if (isWorkInNormalCastMode(deviceId)) {
            return true;
        }
        com.ucar.vehiclesdk.control.ControlManager controlManager = this.mControlManager;
        if (controlManager != null) {
            return controlManager.invokeApp(appId, com.ucar.databus.proto.UCarProto.AppInvokeCategory.RESUME);
        }
        return false;
    }

    public boolean changeAppRotation(java.lang.String deviceId, int appId) {
        com.ucar.vehiclesdk.control.ControlManager controlManager;
        com.easy.logger.EasyLog.d(TAG, "changeAppRotation, deviceId: " + deviceId + ", appId: " + appId);
        if (isWorkInNormalCastMode(deviceId) || (controlManager = this.mControlManager) == null) {
            return false;
        }
        return controlManager.updateAppDisplayMode(appId, this.mDisplayMode == 0 ? 1 : 0);
    }

    public boolean notifyPickUpCall() {
        com.ucar.vehiclesdk.control.ControlManager controlManager = this.mControlManager;
        if (controlManager != null) {
            return controlManager.sendCallPickUp();
        }
        return false;
    }

    public com.ucar.vehiclesdk.UCarCommon.MobileDevice getMobileDevice(java.lang.String deviceId) {
        com.ucar.vehiclesdk.connect.UCarConnectProxy uCarConnectProxy = this.mConnectProxy;
        if (uCarConnectProxy == null) {
            return null;
        }
        return uCarConnectProxy.getMDevice(deviceId).toDeviceInfo();
    }

    public boolean isConnectedMDevice(java.lang.String mac) {
        java.lang.String str = this.mCurrentConnectBtMac;
        return str != null && str.equals(com.share.connect.utils.ShaUtil.sha256(mac));
    }
}
