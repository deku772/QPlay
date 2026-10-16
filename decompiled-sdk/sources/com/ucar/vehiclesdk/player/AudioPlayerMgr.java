package com.ucar.vehiclesdk.player;

@com.android.tools.r8.annotations.SynthesizedClassMap({com.ucar.vehiclesdk.player.$$Lambda$AudioPlayerMgr$ETLDxW_kk4FnJSL6xeZl2JCZsQ.class, com.ucar.vehiclesdk.player.$$Lambda$AudioPlayerMgr$R7Mq_oQcPBwWWPvEHNC1ksd3R0.class, com.ucar.vehiclesdk.player.$$Lambda$AudioPlayerMgr$RfvhPe3ZVAUrphgef4x62C4IyMM.class, com.ucar.vehiclesdk.player.$$Lambda$AudioPlayerMgr$SawQuM8swHgyrqVwnWp1ek3ERK0.class, com.ucar.vehiclesdk.player.$$Lambda$AudioPlayerMgr$VZ3BJH2o57ahguBDJd7ImU3KsxQ.class, com.ucar.vehiclesdk.player.$$Lambda$AudioPlayerMgr$xVLllRcGD9M52qu8i9GXCm1OKmI.class, com.ucar.vehiclesdk.player.$$Lambda$AudioPlayerMgr$xfAMz_yZUbXQ1kdFWKMrmwokua0.class})
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class AudioPlayerMgr {
    private static final int OPPO_IGNORE_DATA_DURATION_WHEN_LOSS_FOCUS = 4000;
    private static final int OTHER_IGNORE_DATA_DURATION_WHEN_LOSS_FOCUS = 2000;
    private static final java.lang.String TAG = "AudioPlayerMgr";
    private final android.media.AudioManager mAudioManager;
    private com.ucar.vehiclesdk.player.AudioPlayerMgr.AudioFocusState mCallState;
    private final android.content.Context mContext;
    private final android.os.Handler mHandler;
    private java.lang.String mManufacturers;
    private final com.ucar.vehiclesdk.audio.UCarAudioManager.IUCarAudioListener mUCarAudioListener;
    private final java.util.Map<com.ucar.vehiclesdk.UCarCommon.AudioType, com.ucar.vehiclesdk.player.AudioPlayerV2> mPlayers = new java.util.HashMap();
    private final java.util.Map<com.ucar.vehiclesdk.UCarCommon.AudioType, com.ucar.vehiclesdk.audio.UCarAudioManager.AudioPlayerControl> mPlayersParams = new java.util.HashMap();
    private final java.util.Map<com.ucar.vehiclesdk.UCarCommon.AudioType, com.ucar.vehiclesdk.UCarCommon.AudioAttributes> mAttributesMap = new java.util.HashMap();
    private final java.util.Map<java.lang.String, com.ucar.vehiclesdk.player.AudioPlayerMgr.AudioFocusState> mFocusStateMap = new java.util.HashMap();
    private volatile boolean mEnabledAudioFocusGain = true;
    private volatile boolean mEnabledSetCallMode = false;
    private long mLastLossAudioFocusTime = 0;
    private int mMusicBuffingDiff = 0;

    private static class AudioFocusState {
        boolean mHasFocus;
        com.ucar.vehiclesdk.player.AudioPlayerMgr.AudioFocusChangeListener mListener;
        android.media.AudioFocusRequest mRequest;

        private AudioFocusState() {
        }

        /* synthetic */ AudioFocusState(com.ucar.vehiclesdk.player.AudioPlayerMgr.AnonymousClass1 x0) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @com.android.tools.r8.annotations.SynthesizedClassMap({com.ucar.vehiclesdk.player.$$Lambda$AudioPlayerMgr$AudioFocusChangeListener$JOZzjtoeFjxj0b56iiEhtE0Ej8.class})
    class AudioFocusChangeListener implements android.media.AudioManager.OnAudioFocusChangeListener {
        private final com.ucar.vehiclesdk.UCarCommon.AudioAttributes mAudioAttributes;
        private final java.util.List<com.ucar.vehiclesdk.UCarCommon.AudioType> mAudioTypes;

        /* synthetic */ AudioFocusChangeListener(com.ucar.vehiclesdk.player.AudioPlayerMgr x0, com.ucar.vehiclesdk.UCarCommon.AudioAttributes x1, com.ucar.vehiclesdk.UCarCommon.AudioType x2, com.ucar.vehiclesdk.player.AudioPlayerMgr.AnonymousClass1 x3) {
            this(x1, x2);
        }

        private AudioFocusChangeListener(com.ucar.vehiclesdk.UCarCommon.AudioAttributes audioAttributes, com.ucar.vehiclesdk.UCarCommon.AudioType audioType) {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            this.mAudioTypes = arrayList;
            arrayList.add(audioType);
            this.mAudioAttributes = audioAttributes;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addFocusAudioType(com.ucar.vehiclesdk.UCarCommon.AudioType audioType) {
            if (!this.mAudioTypes.contains(audioType)) {
                this.mAudioTypes.add(audioType);
                com.ucar.vehiclesdk.player.AudioPlayerMgr.this.notifyAudioFocusChanged(this.mAudioTypes, 1);
            }
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int focusChange) {
            com.ucar.vehiclesdk.player.AudioPlayerMgr.this.mHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.player.-$$Lambda$AudioPlayerMgr$AudioFocusChangeListener$JOZzjtoeFjxj0-b56iiEhtE0Ej8
                @Override // java.lang.Runnable
                public final void run() throws java.lang.IllegalStateException {
                    this.f$0.lambda$onAudioFocusChange$0$AudioPlayerMgr$AudioFocusChangeListener(focusChange);
                }
            });
        }

        public /* synthetic */ void lambda$onAudioFocusChange$0$AudioPlayerMgr$AudioFocusChangeListener(int focusChange) throws java.lang.IllegalStateException {
            com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.player.AudioPlayerMgr.TAG, "onAudioFocusChange, audioTypes: " + this.mAudioTypes + " new focus: " + focusChange);
            if (focusChange == -3) {
                com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.player.AudioPlayerMgr.TAG, "onAudioFocus loss transient can duck, need pause or lower the volume");
            } else if (focusChange == -2) {
                com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.player.AudioPlayerMgr.TAG, "onAudioFocus loss transient, need pause");
                com.ucar.vehiclesdk.player.AudioPlayerMgr.this.handleLossAudioFocus(this.mAudioAttributes, this.mAudioTypes, true);
            } else if (focusChange == -1) {
                com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.player.AudioPlayerMgr.TAG, "onAudioFocus loss, need stop");
                com.ucar.vehiclesdk.player.AudioPlayerMgr.this.handleLossAudioFocus(this.mAudioAttributes, this.mAudioTypes, false);
            } else if (focusChange == 1) {
                com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.player.AudioPlayerMgr.TAG, "onAudioFocus gain, now play");
                com.ucar.vehiclesdk.player.AudioPlayerMgr.this.handleGainAudioFocus(this.mAudioAttributes, this.mAudioTypes);
            } else {
                com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.player.AudioPlayerMgr.TAG, "onAudioFocusChange:" + focusChange);
            }
            com.ucar.vehiclesdk.player.AudioPlayerMgr.this.notifyAudioFocusChanged(this.mAudioTypes, focusChange);
        }
    }

    public AudioPlayerMgr(android.content.Context applicationContext, com.ucar.vehiclesdk.audio.UCarAudioManager.IUCarAudioListener listener) {
        this.mContext = applicationContext;
        this.mAudioManager = (android.media.AudioManager) applicationContext.getSystemService("audio");
        com.ucar.vehiclesdk.player.MediaSessionProvider.getInstance(applicationContext);
        this.mUCarAudioListener = listener;
        android.os.HandlerThread thread = new android.os.HandlerThread("AudioPlayerManagerThread");
        thread.start();
        this.mHandler = new android.os.Handler(thread.getLooper());
    }

    public void allowSetCallMode(boolean isAllow) {
        com.easy.logger.EasyLog.d(TAG, "allowSetCallMode: " + isAllow);
        this.mEnabledSetCallMode = isAllow;
    }

    public void allowGainAudioFocus() {
        com.easy.logger.EasyLog.d(TAG, "allowGainAudioFocus");
        this.mEnabledAudioFocusGain = true;
    }

    public void updatePhoneManufacturers(java.lang.String manufacturers) {
        this.mManufacturers = manufacturers;
    }

    private void requestAudioFocus(com.ucar.vehiclesdk.UCarCommon.AudioType audioType, com.ucar.vehiclesdk.player.AudioPlayerMgr.AudioFocusState bean, com.ucar.vehiclesdk.UCarCommon.AudioAttributes playAttributes) throws java.lang.IllegalStateException {
        int result;
        com.easy.logger.EasyLog.d(TAG, "requestAudioFocus, type: " + audioType);
        notifyAudioFocusChanged(audioType, 0);
        com.ucar.vehiclesdk.player.AudioPlayerMgr.AnonymousClass1 anonymousClass1 = null;
        if (android.os.Build.VERSION.SDK_INT >= 26) {
            if (bean.mRequest == null) {
                com.ucar.vehiclesdk.player.AudioPlayerMgr.AudioFocusChangeListener listener = new com.ucar.vehiclesdk.player.AudioPlayerMgr.AudioFocusChangeListener(this, playAttributes, audioType, anonymousClass1);
                bean.mRequest = new android.media.AudioFocusRequest.Builder(playAttributes.getFocusGain()).setAudioAttributes(playAttributes.getAudioFocusAudioAttributes()).setOnAudioFocusChangeListener(listener).build();
                bean.mListener = listener;
            }
            result = this.mAudioManager.requestAudioFocus(bean.mRequest);
        } else {
            if (bean.mListener == null) {
                bean.mListener = new com.ucar.vehiclesdk.player.AudioPlayerMgr.AudioFocusChangeListener(this, playAttributes, audioType, anonymousClass1);
            }
            result = this.mAudioManager.requestAudioFocus(bean.mListener, playAttributes.getStreamType(), playAttributes.getFocusGain());
        }
        if (result == 1) {
            handleGainAudioFocus(playAttributes, bean.mListener.mAudioTypes);
            notifyAudioFocusChanged(bean.mListener.mAudioTypes, 1);
        } else {
            notifyAudioFocusChanged(bean.mListener.mAudioTypes, -4);
        }
    }

    public boolean abandonAudioFocus() {
        java.lang.Runnable runnable = new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.player.-$$Lambda$AudioPlayerMgr$VZ3BJH2o57ahguBDJd7ImU3KsxQ
            @Override // java.lang.Runnable
            public final void run() throws java.lang.IllegalStateException {
                this.f$0.lambda$abandonAudioFocus$0$AudioPlayerMgr();
            }
        };
        if (java.lang.Thread.currentThread() == this.mHandler.getLooper().getThread()) {
            runnable.run();
            return true;
        }
        this.mHandler.post(runnable);
        return true;
    }

    public /* synthetic */ void lambda$abandonAudioFocus$0$AudioPlayerMgr() throws java.lang.IllegalStateException {
        com.easy.logger.EasyLog.d(TAG, "abandonAudioFocus");
        this.mEnabledAudioFocusGain = false;
        this.mLastLossAudioFocusTime = 0L;
        java.util.Collection<com.ucar.vehiclesdk.player.AudioPlayerMgr.AudioFocusState> values = this.mFocusStateMap.values();
        for (com.ucar.vehiclesdk.player.AudioPlayerMgr.AudioFocusState entry : values) {
            abandonAudioFocus(entry);
        }
        this.mCallState = null;
        this.mFocusStateMap.clear();
        java.util.Collection<com.ucar.vehiclesdk.player.AudioPlayerV2> playerV2s = this.mPlayers.values();
        for (com.ucar.vehiclesdk.player.AudioPlayerV2 player : playerV2s) {
            if (player != null) {
                player.pause();
            }
        }
    }

    private boolean abandonAudioFocus(com.ucar.vehiclesdk.player.AudioPlayerMgr.AudioFocusState bean) {
        int result = 0;
        if (android.os.Build.VERSION.SDK_INT >= 26) {
            if (bean != null && bean.mRequest != null) {
                result = this.mAudioManager.abandonAudioFocusRequest(bean.mRequest);
            }
        } else if (bean != null && bean.mListener != null) {
            result = this.mAudioManager.abandonAudioFocus(bean.mListener);
        }
        if (result == 1) {
            com.easy.logger.EasyLog.d(TAG, "abandon audio focus succeed, audioAttributes: " + bean.mListener.mAudioAttributes);
            bean.mHasFocus = false;
            tryResetAudioMode(bean.mListener.mAudioAttributes);
            notifyAudioFocusChanged(bean.mListener.mAudioTypes, -5);
            return true;
        }
        if (bean != null && bean.mListener != null) {
            com.easy.logger.EasyLog.e(TAG, "abandon audio focus failed, audioAttributes: " + bean.mListener.mAudioAttributes);
        } else {
            com.easy.logger.EasyLog.e(TAG, "abandon audio focus failed");
        }
        return false;
    }

    public void managePlayer(final com.ucar.vehiclesdk.UCarCommon.AudioType type, final com.ucar.vehiclesdk.UCarCommon.AudioFormat format, final com.ucar.vehiclesdk.audio.UCarAudioManager.PlayerState state, final com.ucar.vehiclesdk.UCarCommon.AudioAttributes audioAttributes) {
        this.mHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.player.-$$Lambda$AudioPlayerMgr$xVLllRcGD9M52qu8i9GXCm1OKmI
            @Override // java.lang.Runnable
            public final void run() throws java.lang.IllegalStateException, java.lang.InterruptedException {
                this.f$0.lambda$managePlayer$1$AudioPlayerMgr(format, type, state, audioAttributes);
            }
        });
    }

    public /* synthetic */ void lambda$managePlayer$1$AudioPlayerMgr(com.ucar.vehiclesdk.UCarCommon.AudioFormat format, com.ucar.vehiclesdk.UCarCommon.AudioType type, com.ucar.vehiclesdk.audio.UCarAudioManager.PlayerState state, com.ucar.vehiclesdk.UCarCommon.AudioAttributes audioAttributes) throws java.lang.IllegalStateException, java.lang.InterruptedException {
        if (format == null) {
            com.easy.logger.EasyLog.e(TAG, "format null");
            return;
        }
        com.easy.logger.EasyLog.d(TAG, "managePlayer, type: " + type + ", format: " + format + ", state: " + state);
        int i = com.ucar.vehiclesdk.player.AudioPlayerMgr.AnonymousClass1.$SwitchMap$com$ucar$vehiclesdk$audio$UCarAudioManager$PlayerState[state.ordinal()];
        if (i == 1) {
            createPlayer(type, format, audioAttributes);
            return;
        }
        if (i == 2) {
            resumePlayer(type);
            return;
        }
        if (i == 3) {
            pausePlayer(type);
        } else if (i != 4) {
            com.easy.logger.EasyLog.e(TAG, "player state is unknown!");
        } else {
            stopPlayer(type);
        }
    }

    /* renamed from: com.ucar.vehiclesdk.player.AudioPlayerMgr$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$ucar$vehiclesdk$audio$UCarAudioManager$PlayerState;

        static {
            int[] iArr = new int[com.ucar.vehiclesdk.audio.UCarAudioManager.PlayerState.values().length];
            $SwitchMap$com$ucar$vehiclesdk$audio$UCarAudioManager$PlayerState = iArr;
            try {
                iArr[com.ucar.vehiclesdk.audio.UCarAudioManager.PlayerState.START_PLAYER.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$ucar$vehiclesdk$audio$UCarAudioManager$PlayerState[com.ucar.vehiclesdk.audio.UCarAudioManager.PlayerState.RESUME_PLAYER.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$ucar$vehiclesdk$audio$UCarAudioManager$PlayerState[com.ucar.vehiclesdk.audio.UCarAudioManager.PlayerState.PAUSE_PLAYER.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$ucar$vehiclesdk$audio$UCarAudioManager$PlayerState[com.ucar.vehiclesdk.audio.UCarAudioManager.PlayerState.STOP_PLAYER.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError e4) {
            }
        }
    }

    private void createPlayer(com.ucar.vehiclesdk.UCarCommon.AudioType type, com.ucar.vehiclesdk.UCarCommon.AudioFormat format, com.ucar.vehiclesdk.UCarCommon.AudioAttributes audioAttributes) {
        com.ucar.vehiclesdk.UCarCommon.AudioAttributes playAttributes;
        int sessionId;
        com.ucar.vehiclesdk.player.AudioPlayerV2.IAudioBuffingChangedListener iAudioBuffingChangedListener;
        if (this.mPlayers.get(type) == null) {
            com.easy.logger.EasyLog.i(TAG, "createPlayer, type: " + type + ", format: " + format + ", audioAttributes: " + audioAttributes);
            if (audioAttributes == null) {
                playAttributes = new com.ucar.vehiclesdk.UCarCommon.AudioAttributes(new android.media.AudioAttributes.Builder().setUsage(1).setContentType(2).build(), 1, 3);
            } else {
                playAttributes = audioAttributes;
            }
            if (!isVoiceCommunication(playAttributes)) {
                sessionId = 0;
            } else {
                int sessionId2 = com.ucar.vehiclesdk.player.MediaSessionProvider.getSessionId();
                sessionId = sessionId2;
            }
            try {
                android.content.Context context = this.mContext;
                android.media.AudioAttributes audioAttributes2 = playAttributes.getAudioAttributes();
                com.ucar.vehiclesdk.player.AudioPlayerMgr.AnonymousClass1 anonymousClass1 = null;
                if (type == com.ucar.vehiclesdk.UCarCommon.AudioType.STREAM_CAST_MUSIC) {
                    iAudioBuffingChangedListener = new com.ucar.vehiclesdk.player.AudioPlayerV2.IAudioBuffingChangedListener() { // from class: com.ucar.vehiclesdk.player.-$$Lambda$AudioPlayerMgr$R7Mq_oQc-PBwWWPvEHNC1ksd3R0
                        @Override // com.ucar.vehiclesdk.player.AudioPlayerV2.IAudioBuffingChangedListener
                        public final void onBufferingChanged(int i) {
                            this.f$0.lambda$createPlayer$2$AudioPlayerMgr(i);
                        }
                    };
                } else {
                    iAudioBuffingChangedListener = null;
                }
                com.ucar.vehiclesdk.player.AudioPlayerV2 player = new com.ucar.vehiclesdk.player.AudioPlayerV2(context, audioAttributes2, type, format, sessionId, iAudioBuffingChangedListener);
                this.mPlayers.put(type, player);
                com.ucar.vehiclesdk.audio.UCarAudioManager.AudioPlayerControl params = this.mPlayersParams.get(type);
                if (params != null) {
                    updateAudioPlayerControlData(type, params.getBufferingCount(), params.getSpeedAdjustStep());
                }
                player.play();
                this.mAttributesMap.put(type, playAttributes);
                this.mFocusStateMap.putIfAbsent(getKey(playAttributes), new com.ucar.vehiclesdk.player.AudioPlayerMgr.AudioFocusState(anonymousClass1));
                if (playAttributes.getFocusGain() == 1) {
                    this.mEnabledAudioFocusGain = true;
                    return;
                }
                return;
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(TAG, "create audio player failed.", e);
                return;
            }
        }
        if (audioAttributes != null && audioAttributes.getFocusGain() == 1) {
            this.mEnabledAudioFocusGain = true;
        }
    }

    public /* synthetic */ void lambda$createPlayer$2$AudioPlayerMgr(int diff) {
        this.mMusicBuffingDiff = diff;
    }

    private boolean isVoiceCommunication(com.ucar.vehiclesdk.UCarCommon.AudioAttributes audioAttributes) {
        return audioAttributes.getAudioAttributes().getUsage() == 2 && audioAttributes.getAudioAttributes().getContentType() == 1;
    }

    private void resumePlayer(com.ucar.vehiclesdk.UCarCommon.AudioType type) throws java.lang.IllegalStateException {
        com.ucar.vehiclesdk.player.AudioPlayerV2 player = this.mPlayers.get(type);
        if (player != null) {
            player.resume();
            com.easy.logger.EasyLog.d(TAG, "resumePlayer, audioType: " + type);
        }
    }

    private void pausePlayer(com.ucar.vehiclesdk.UCarCommon.AudioType type) throws java.lang.IllegalStateException {
        com.ucar.vehiclesdk.player.AudioPlayerV2 player = this.mPlayers.get(type);
        if (player != null) {
            player.pause();
            com.easy.logger.EasyLog.d(TAG, "pausePlayer, audioType: " + type);
        }
    }

    private void stopPlayer(com.ucar.vehiclesdk.UCarCommon.AudioType audioType) throws java.lang.InterruptedException {
        java.lang.String key;
        com.ucar.vehiclesdk.player.AudioPlayerMgr.AudioFocusState state;
        com.easy.logger.EasyLog.d(TAG, "stopPlayer, audioType: " + audioType);
        com.ucar.vehiclesdk.player.AudioPlayerV2 player = this.mPlayers.remove(audioType);
        if (player != null) {
            player.stop();
            player.release();
            com.ucar.vehiclesdk.UCarCommon.AudioAttributes audioAttributes = this.mAttributesMap.remove(audioType);
            if (audioAttributes != null && (state = this.mFocusStateMap.get((key = getKey(audioAttributes)))) != null && state.mListener != null && state.mListener.mAudioTypes.contains(audioType)) {
                if (state.mListener.mAudioTypes.size() == 1) {
                    if (abandonAudioFocus(state)) {
                        state.mListener.mAudioTypes.remove(audioType);
                        this.mFocusStateMap.remove(key);
                        return;
                    }
                    return;
                }
                notifyAudioFocusChanged(audioType, -5);
                state.mListener.mAudioTypes.remove(audioType);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleLossAudioFocus(com.ucar.vehiclesdk.UCarCommon.AudioAttributes audioAttributes, java.util.List<com.ucar.vehiclesdk.UCarCommon.AudioType> audioTypes, boolean isTransient) throws java.lang.IllegalStateException {
        if (audioAttributes.getFocusGain() == 1 && !isTransient) {
            this.mLastLossAudioFocusTime = android.os.SystemClock.uptimeMillis();
            com.ucar.vehiclesdk.UCarAdapter.getInstance().sendKeyEvent(com.ucar.vehiclesdk.UCarCommon.KeyEventActionType.KEY_EVENT_ACTION_DOWN, com.ucar.vehiclesdk.UCarCommon.KeyCodeType.KEY_CODE_MEDIA_PAUSE, 0);
            com.ucar.vehiclesdk.UCarAdapter.getInstance().sendKeyEvent(com.ucar.vehiclesdk.UCarCommon.KeyEventActionType.KEY_EVENT_ACTION_UP, com.ucar.vehiclesdk.UCarCommon.KeyCodeType.KEY_CODE_MEDIA_PAUSE, 0);
        }
        com.ucar.vehiclesdk.player.AudioPlayerMgr.AudioFocusState bean = this.mFocusStateMap.get(getKey(audioAttributes));
        if (bean != null && !isTransient) {
            bean.mHasFocus = false;
        }
        tryResetAudioMode(audioAttributes);
        for (com.ucar.vehiclesdk.UCarCommon.AudioType type : audioTypes) {
            com.ucar.vehiclesdk.player.AudioPlayerV2 player = this.mPlayers.get(type);
            if (player != null) {
                player.pause();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleGainAudioFocus(com.ucar.vehiclesdk.UCarCommon.AudioAttributes audioAttributes, java.util.List<com.ucar.vehiclesdk.UCarCommon.AudioType> audioTypes) throws java.lang.IllegalStateException {
        int requestMode;
        if (isVoiceCommunication(audioAttributes) || isCallActive()) {
            requestMode = 3;
        } else {
            requestMode = 0;
        }
        if (this.mAudioManager.getMode() != requestMode && this.mEnabledSetCallMode) {
            this.mAudioManager.setMode(requestMode);
        }
        com.ucar.vehiclesdk.player.AudioPlayerMgr.AudioFocusState bean = this.mFocusStateMap.get(getKey(audioAttributes));
        if (bean != null) {
            bean.mHasFocus = true;
            if (isVoiceCommunication(audioAttributes)) {
                this.mCallState = bean;
            }
        }
        this.mAudioManager.setSpeakerphoneOn(isCallActive());
        for (com.ucar.vehiclesdk.UCarCommon.AudioType type : audioTypes) {
            com.ucar.vehiclesdk.player.AudioPlayerV2 playerV2 = getAudioPlayer(type);
            if (playerV2 != null) {
                playerV2.resume();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyAudioFocusChanged(java.util.List<com.ucar.vehiclesdk.UCarCommon.AudioType> types, final int focusChange) {
        if (this.mUCarAudioListener != null) {
            com.easy.logger.EasyLog.d(TAG, "notifyAudioFocusChanged, audioTypes: " + types + ", focusChange: " + focusChange);
            types.forEach(new java.util.function.Consumer() { // from class: com.ucar.vehiclesdk.player.-$$Lambda$AudioPlayerMgr$SawQuM8swHgyrqVwnWp1ek3ERK0
                @Override // java.util.function.Consumer
                public final void accept(java.lang.Object obj) {
                    this.f$0.lambda$notifyAudioFocusChanged$3$AudioPlayerMgr(focusChange, (com.ucar.vehiclesdk.UCarCommon.AudioType) obj);
                }
            });
        }
    }

    public /* synthetic */ void lambda$notifyAudioFocusChanged$3$AudioPlayerMgr(int focusChange, com.ucar.vehiclesdk.UCarCommon.AudioType type) {
        this.mUCarAudioListener.onAudioFocusChanged(type, focusChange);
    }

    private void notifyAudioFocusChanged(com.ucar.vehiclesdk.UCarCommon.AudioType type, int focusChange) {
        if (this.mUCarAudioListener != null) {
            com.easy.logger.EasyLog.d(TAG, "notifyAudioFocusChanged, audioType: " + type + ", focusChange: " + focusChange);
            this.mUCarAudioListener.onAudioFocusChanged(type, focusChange);
        }
    }

    public void write(final com.ucar.vehiclesdk.UCarCommon.AudioType type, final java.nio.ByteBuffer data) {
        this.mHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.player.-$$Lambda$AudioPlayerMgr$RfvhPe3ZVAUrphgef4x62C4IyMM
            @Override // java.lang.Runnable
            public final void run() throws java.lang.IllegalStateException {
                this.f$0.lambda$write$4$AudioPlayerMgr(type, data);
            }
        });
    }

    public /* synthetic */ void lambda$write$4$AudioPlayerMgr(com.ucar.vehiclesdk.UCarCommon.AudioType type, java.nio.ByteBuffer data) throws java.lang.IllegalStateException {
        com.ucar.vehiclesdk.player.AudioPlayerV2 player = getAudioPlayer(type);
        if (player == null) {
            com.easy.logger.EasyLog.i(TAG, "no player, drop data, type = " + type);
            return;
        }
        com.ucar.vehiclesdk.UCarCommon.AudioAttributes attributes = this.mAttributesMap.get(type);
        if (attributes != null) {
            java.lang.String key = getKey(attributes);
            com.ucar.vehiclesdk.player.AudioPlayerMgr.AudioFocusState bean = this.mFocusStateMap.get(key);
            if (bean == null) {
                bean = new com.ucar.vehiclesdk.player.AudioPlayerMgr.AudioFocusState(null);
                this.mFocusStateMap.put(key, bean);
            }
            if (attributes.getFocusGain() == 1) {
                if (this.mEnabledAudioFocusGain) {
                    if (!bean.mHasFocus) {
                        if (!ignoreRequestAudioFocusIfNeeded()) {
                            requestAudioFocus(type, bean, attributes);
                            this.mEnabledAudioFocusGain = false;
                        } else {
                            return;
                        }
                    } else {
                        this.mEnabledAudioFocusGain = false;
                    }
                }
            } else if (!bean.mHasFocus) {
                requestAudioFocus(type, bean, attributes);
            } else if (bean.mListener != null) {
                bean.mListener.addFocusAudioType(type);
            }
            if (bean.mHasFocus) {
                player.write(data);
                return;
            }
        }
        com.easy.logger.EasyLog.i(TAG, "no focus, drop data, type = " + type);
    }

    private boolean ignoreRequestAudioFocusIfNeeded() {
        int duration;
        if (android.text.TextUtils.equals(com.ucar.vehiclesdk.MDevice.MANUFACTURERS_OPPO, this.mManufacturers)) {
            duration = OPPO_IGNORE_DATA_DURATION_WHEN_LOSS_FOCUS;
        } else {
            duration = OTHER_IGNORE_DATA_DURATION_WHEN_LOSS_FOCUS;
        }
        if (android.os.SystemClock.uptimeMillis() - this.mLastLossAudioFocusTime >= duration) {
            return false;
        }
        com.easy.logger.EasyLog.w(TAG, "we should drop audio data if the last focus loss time is less than " + duration + " ms.");
        return true;
    }

    private com.ucar.vehiclesdk.player.AudioPlayerV2 getAudioPlayer(com.ucar.vehiclesdk.UCarCommon.AudioType type) {
        return this.mPlayers.get(type);
    }

    private boolean isCallActive() {
        com.ucar.vehiclesdk.player.AudioPlayerMgr.AudioFocusState audioFocusState = this.mCallState;
        return (audioFocusState != null && audioFocusState.mHasFocus) || this.mAudioManager.getMode() == 3;
    }

    public void updateAudioPlayerControlData(final com.ucar.vehiclesdk.audio.UCarAudioManager.AudioPlayerControl controlData) {
        this.mHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.player.-$$Lambda$AudioPlayerMgr$xfAMz_yZUbXQ1kdFWKMrmwokua0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$updateAudioPlayerControlData$5$AudioPlayerMgr(controlData);
            }
        });
    }

    public /* synthetic */ void lambda$updateAudioPlayerControlData$5$AudioPlayerMgr(com.ucar.vehiclesdk.audio.UCarAudioManager.AudioPlayerControl controlData) {
        if (controlData.getAudioType() == com.ucar.vehiclesdk.UCarCommon.AudioType.STREAM_UNDEFINED) {
            for (java.util.Map.Entry<com.ucar.vehiclesdk.UCarCommon.AudioType, com.ucar.vehiclesdk.player.AudioPlayerV2> entry : this.mPlayers.entrySet()) {
                com.ucar.vehiclesdk.UCarCommon.AudioType audioType = entry.getKey();
                updateAudioPlayerControlData(audioType, controlData.getBufferingCount(), controlData.getSpeedAdjustStep());
            }
        } else {
            updateAudioPlayerControlData(controlData.getAudioType(), controlData.getBufferingCount(), controlData.getSpeedAdjustStep());
        }
        this.mPlayersParams.put(controlData.getAudioType(), controlData);
    }

    private void updateAudioPlayerControlData(com.ucar.vehiclesdk.UCarCommon.AudioType audioType, int bufferingCount, int speedStep) {
        com.ucar.vehiclesdk.player.AudioPlayerV2 player = getAudioPlayer(audioType);
        if (player == null) {
            com.easy.logger.EasyLog.w(TAG, "player is not created: " + audioType);
        } else if (audioType == com.ucar.vehiclesdk.UCarCommon.AudioType.STREAM_CAST_MUSIC) {
            player.updateAudioPlayParams(bufferingCount, this.mMusicBuffingDiff, speedStep);
        } else {
            player.updateAudioPlayParams(bufferingCount, 0, speedStep);
        }
    }

    public void stopAndClearAudioPlayers() {
        this.mHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.player.-$$Lambda$AudioPlayerMgr$ETLDxW_kk4FnJSL6xeZl2-JCZsQ
            @Override // java.lang.Runnable
            public final void run() throws java.lang.InterruptedException {
                this.f$0.lambda$stopAndClearAudioPlayers$6$AudioPlayerMgr();
            }
        });
    }

    public /* synthetic */ void lambda$stopAndClearAudioPlayers$6$AudioPlayerMgr() throws java.lang.InterruptedException {
        com.easy.logger.EasyLog.d(TAG, "stopAndClearAudioPlayers");
        java.util.Collection<com.ucar.vehiclesdk.player.AudioPlayerV2> playerV2s = this.mPlayers.values();
        for (com.ucar.vehiclesdk.player.AudioPlayerV2 player : playerV2s) {
            if (player != null) {
                player.stop();
                player.release();
            }
        }
        this.mPlayers.clear();
        this.mAttributesMap.clear();
        abandonAudioFocus();
        this.mMusicBuffingDiff = 0;
    }

    private void tryResetAudioMode(com.ucar.vehiclesdk.UCarCommon.AudioAttributes audioAttributes) {
        if (isVoiceCommunication(audioAttributes) && this.mAudioManager.getMode() == 3 && this.mEnabledSetCallMode) {
            this.mAudioManager.setMode(0);
        }
    }

    private static java.lang.String getKey(com.ucar.vehiclesdk.UCarCommon.AudioAttributes audioAttributes) {
        return audioAttributes.getFocusGain() + "_" + audioAttributes.getAudioFocusAudioAttributes().getUsage() + "_" + audioAttributes.getAudioFocusAudioAttributes().getContentType();
    }
}
