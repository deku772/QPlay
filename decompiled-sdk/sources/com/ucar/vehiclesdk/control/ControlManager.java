package com.ucar.vehiclesdk.control;

@com.android.tools.r8.annotations.SynthesizedClassMap({com.ucar.vehiclesdk.control.$$Lambda$ControlManager$C4eu9iHHpw0oyv_h3OqaovC4.class, com.ucar.vehiclesdk.control.$$Lambda$ControlManager$j4yMzyF_JqgQERRvQmAED_sVa60.class})
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class ControlManager {
    private static final int ACK_TIME_OUT = 500;
    private static final int DISPLAY_MODE_NO_CHANGED = -1;
    private static final int ENCODING_PCM_24BIT = 268435456;
    private static final int ENCODING_PCM_32BIT = 536870912;
    private static final int MIN_SUPPORT_FUSION_MAJOR_VERSION = 1;
    private static final int MIN_SUPPORT_FUSION_MINOR_VERSION = 5;
    private static final int PRODUCT_APP_ID = 1;
    private static final int RESPONSE_TIME_OUT = 3000;
    private static final java.lang.String TAG = "ControlManager";
    private static final int WAIT_FOR_CONNECTED_TIME_OUT = 1000;
    private com.share.connect.channel.ConnectChannel mControlSocketChannel;
    private com.ucar.vehiclesdk.UCarCommon.CallState mLastCallState;
    private com.ucar.vehiclesdk.UCarCommon.MusicInfo mLastMusicInfo;
    private com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener mPhoneCmdListener;
    private com.ucar.vehiclesdk.UCarCommon.PhoneStateInfo mPhoneStateInfo;
    private int mProtocolVersion;
    private boolean mRunning;
    private java.lang.Thread mSendHeartBeatThread;
    private java.util.concurrent.CountDownLatch mWaitForConnect;
    private android.os.Handler mWorkerHandler;
    private android.os.HandlerThread mWorkerThread;
    private boolean mIsWorkerThreadStarted = false;
    private final java.lang.Object mObject = new java.lang.Object();
    private java.lang.String mLastMusicId = null;
    private volatile boolean mIsOnForeground = false;

    public interface IPhoneCmdListener {
        void onAppListChanged(java.util.List<java.lang.Integer> list, com.ucar.vehiclesdk.UCarCommon.AppListState appListState);

        void onAppStateChanged(int i, boolean z, int i2, com.ucar.vehiclesdk.UCarCommon.AppState appState, long j);

        void onAudioPlayerControl(com.ucar.vehiclesdk.audio.UCarAudioManager.AudioPlayerControl audioPlayerControl);

        void onAudioPlayerStateChange(com.ucar.vehiclesdk.UCarCommon.AudioType audioType, com.ucar.vehiclesdk.UCarCommon.AudioFormat audioFormat, com.ucar.vehiclesdk.audio.UCarAudioManager.PlayerState playerState);

        void onBackToForeground();

        void onCallInfoReceived(com.ucar.vehiclesdk.UCarCommon.CallInfo callInfo);

        void onCameraStateChanged(com.ucar.vehiclesdk.UCarCommon.CameraAction cameraAction, com.ucar.vehiclesdk.UCarCommon.CameraActionArgs cameraActionArgs);

        void onDisconnectLink();

        void onGoToDesktop();

        void onHeartbeat(long j);

        void onMicrophoneStateChange(boolean z, com.ucar.vehiclesdk.UCarCommon.AudioFormat audioFormat, boolean z2);

        void onMusicInfoChanged(com.ucar.vehiclesdk.UCarCommon.MusicInfo musicInfo);

        void onNavigationInfoChanged(com.ucar.vehiclesdk.UCarCommon.NavigationInfo navigationInfo);

        void onPOIAddressReceived(com.ucar.vehiclesdk.UCarCommon.POIAddress pOIAddress);

        void onPhoneStateChanged(com.ucar.vehiclesdk.UCarCommon.PhoneStateInfo phoneStateInfo);

        void onProductIconReceived(byte[] bArr, java.lang.String str);

        void onReceiveBluetoothMac(com.ucar.vehiclesdk.UCarCommon.BluetoothMacInfo bluetoothMacInfo);

        void onRequestUCarConfig(com.ucar.protocol.UCarMessage uCarMessage);

        void onStopMirror();
    }

    public interface ISendHeartBeatErrorCallback {
        void onSendHeartBeatError();
    }

    public void registerPhoneCmdListener(com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener phoneCmdListener) {
        this.mPhoneCmdListener = phoneCmdListener;
    }

    private int micChannelMaskToInt(com.ucar.databus.proto.UCarProto.ChannelMask channelMask) {
        if (channelMask.equals(com.ucar.databus.proto.UCarProto.ChannelMask.CHANNEL_MONO)) {
            return 16;
        }
        if (channelMask.equals(com.ucar.databus.proto.UCarProto.ChannelMask.CHANNEL_STEREO)) {
            return 12;
        }
        return -1;
    }

    private int playerChannelMaskToInt(com.ucar.databus.proto.UCarProto.ChannelMask channelMask) {
        if (channelMask.equals(com.ucar.databus.proto.UCarProto.ChannelMask.CHANNEL_MONO)) {
            return 4;
        }
        if (channelMask.equals(com.ucar.databus.proto.UCarProto.ChannelMask.CHANNEL_STEREO)) {
            return 12;
        }
        return -1;
    }

    private int encodingFormatToInt(com.ucar.databus.proto.UCarProto.EncodingFormat encodingFormat) {
        if (encodingFormat.equals(com.ucar.databus.proto.UCarProto.EncodingFormat.ENCODING_PCM_8BIT)) {
            return 3;
        }
        if (encodingFormat.equals(com.ucar.databus.proto.UCarProto.EncodingFormat.ENCODING_PCM_16BIT)) {
            return 2;
        }
        return (encodingFormat.equals(com.ucar.databus.proto.UCarProto.EncodingFormat.ENCODING_PCM_24BIT_PACKED) || encodingFormat.equals(com.ucar.databus.proto.UCarProto.EncodingFormat.ENCODING_PCM_32BIT) || !encodingFormat.equals(com.ucar.databus.proto.UCarProto.EncodingFormat.ENCODING_PCM_FLOAT)) ? -1 : 4;
    }

    private int sampleRateToInt(com.ucar.databus.proto.UCarProto.SampleRate sampleRate) {
        return sampleRate.getNumber();
    }

    private com.ucar.databus.proto.UCarProto.ChannelMask intToChannelMask(int channelMask) {
        if (channelMask != 4) {
            if (channelMask == 12) {
                return com.ucar.databus.proto.UCarProto.ChannelMask.CHANNEL_STEREO;
            }
            if (channelMask != 16) {
                return com.ucar.databus.proto.UCarProto.ChannelMask.UNKNOWN_CHANNEL;
            }
        }
        return com.ucar.databus.proto.UCarProto.ChannelMask.CHANNEL_MONO;
    }

    private com.ucar.databus.proto.UCarProto.EncodingFormat intToEncodingFormat(int encodingFormat) {
        if (encodingFormat == 2) {
            return com.ucar.databus.proto.UCarProto.EncodingFormat.ENCODING_PCM_16BIT;
        }
        if (encodingFormat == 3) {
            return com.ucar.databus.proto.UCarProto.EncodingFormat.ENCODING_PCM_8BIT;
        }
        if (encodingFormat == 4) {
            return com.ucar.databus.proto.UCarProto.EncodingFormat.ENCODING_PCM_FLOAT;
        }
        if (encodingFormat == ENCODING_PCM_24BIT) {
            return com.ucar.databus.proto.UCarProto.EncodingFormat.ENCODING_PCM_24BIT_PACKED;
        }
        if (encodingFormat == ENCODING_PCM_32BIT) {
            return com.ucar.databus.proto.UCarProto.EncodingFormat.ENCODING_PCM_32BIT;
        }
        return com.ucar.databus.proto.UCarProto.EncodingFormat.UNKNOWN_FORMAT;
    }

    private com.ucar.databus.proto.UCarProto.SampleRate intToSampleRate(int sampleRate) {
        return com.ucar.databus.proto.UCarProto.SampleRate.forNumber(sampleRate);
    }

    public ControlManager() {
        checkAndInitWorkerThread();
        com.share.connect.channel.ConnectChannel connectChannel = new com.share.connect.channel.ConnectChannel(com.ucar.protocol.channel.ChannelType.CONTROL, false, true) { // from class: com.ucar.vehiclesdk.control.ControlManager.1
            @Override // com.ucar.protocol.channel.socket.SocketChannel, com.ucar.protocol.channel.UCarChannel
            public void onConnect() {
                super.onConnect();
                synchronized (com.ucar.vehiclesdk.control.ControlManager.this.mObject) {
                    if (com.ucar.vehiclesdk.control.ControlManager.this.mWaitForConnect != null) {
                        com.ucar.vehiclesdk.control.ControlManager.this.mWaitForConnect.countDown();
                    }
                }
            }
        };
        this.mControlSocketChannel = connectChannel;
        connectChannel.setMessageHandler(new com.ucar.protocol.channel.UCarChannel.MessageHandler() { // from class: com.ucar.vehiclesdk.control.-$$Lambda$ControlManager$C4eu9iHHpw0oyv_--h3Oq-aovC4
            @Override // com.ucar.protocol.channel.UCarChannel.MessageHandler
            public final void onMessage(com.ucar.protocol.UCarMessage uCarMessage) throws java.lang.InterruptedException {
                this.f$0.lambda$new$1$ControlManager(uCarMessage);
            }
        });
        this.mPhoneStateInfo = new com.ucar.vehiclesdk.UCarCommon.PhoneStateInfo();
    }

    public /* synthetic */ void lambda$new$1$ControlManager(final com.ucar.protocol.UCarMessage message) throws java.lang.InterruptedException {
        if (message == null) {
            com.easy.logger.EasyLog.e(TAG, "received message cannot be null");
            return;
        }
        android.os.Handler handler = this.mWorkerHandler;
        if (handler != null) {
            handler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.control.-$$Lambda$ControlManager$j4yMzyF_JqgQERRvQmAED_sVa60
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$new$0$ControlManager(message);
                }
            });
        }
    }

    public void start(java.lang.String hostIpAddress) {
        checkAndInitWorkerThread();
        com.share.connect.channel.ConnectChannel connectChannel = this.mControlSocketChannel;
        if (connectChannel == null) {
            com.easy.logger.EasyLog.e(TAG, "control socket channel init failed");
            return;
        }
        if (connectChannel.isConnected()) {
            com.easy.logger.EasyLog.e(TAG, "control socket channel has opened");
            return;
        }
        com.easy.logger.EasyLog.i(TAG, "start control channel");
        try {
            java.util.Map<java.lang.String, java.lang.Integer> options = new java.util.HashMap<>();
            options.put(com.ucar.protocol.channel.socket.SocketChannel.SO_TCP_NO_DELAY, 1);
            options.put(com.ucar.protocol.channel.socket.SocketChannel.SO_REUSE_ADDRESS, 1);
            options.put(com.ucar.protocol.channel.socket.SocketChannel.SO_LINGER_MODE, 1);
            options.put(com.ucar.protocol.channel.socket.SocketChannel.SO_LINGER, 0);
            options.put(com.ucar.protocol.channel.socket.SocketChannel.SO_TRAFFIC_CLASS, java.lang.Integer.valueOf(com.ucar.protocol.channel.socket.SocketChannel.QOS_CS6));
            this.mControlSocketChannel.start(0, hostIpAddress, options);
        } catch (java.io.IOException e) {
            com.easy.logger.EasyLog.e(TAG, "Start control channel error.", e);
        }
    }

    public void stop() {
        synchronized (this.mObject) {
            stopSendHeartBeatThread();
            stopWorkThread();
            if (this.mControlSocketChannel != null) {
                com.easy.logger.EasyLog.i(TAG, "close control channel");
                this.mControlSocketChannel.closeQuietly();
            }
            java.util.concurrent.CountDownLatch countDownLatch = this.mWaitForConnect;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
            this.mWaitForConnect = null;
        }
    }

    private void stopWorkThread() {
        android.os.HandlerThread handlerThread = this.mWorkerThread;
        if (handlerThread != null && this.mIsWorkerThreadStarted) {
            handlerThread.quitSafely();
            this.mWorkerThread = null;
            this.mWorkerHandler = null;
            this.mIsWorkerThreadStarted = false;
        }
    }

    private boolean isControlSocketChannelAvailable() {
        com.share.connect.channel.ConnectChannel connectChannel = this.mControlSocketChannel;
        return connectChannel != null && connectChannel.isConnected();
    }

    private long getTimeStamp() {
        return java.lang.System.currentTimeMillis();
    }

    public void setProtocolVersion(int protocolVersion) {
        this.mProtocolVersion = protocolVersion;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: handleReceivedPhoneMessage, reason: merged with bridge method [inline-methods] */
    public void lambda$new$0$ControlManager(com.ucar.protocol.UCarMessage message) {
        if (!isControlSocketChannelAvailable()) {
            com.easy.logger.EasyLog.e(TAG, "control socket channel not ready, please check!");
            return;
        }
        int messageMethodType = message.getMethod();
        if (messageMethodType == 1) {
            handlePhoneHeartbeat(message);
            return;
        }
        if (messageMethodType == 17) {
            handleAudioPlayerControl(message);
            return;
        }
        if (messageMethodType == 20) {
            handleCameraState(message);
            return;
        }
        if (messageMethodType == 22) {
            handleBluetoothMacInfo(message);
            return;
        }
        if (messageMethodType != 24) {
            switch (messageMethodType) {
                case 6:
                    handleMicroPhoneState(message);
                    break;
                case 7:
                    handleMirrorState(message);
                    break;
                case 8:
                    handleAudioPlayerState(message);
                    break;
                case 9:
                    handlePhoneState(message);
                    break;
                case 10:
                    handleMusicInfo(message);
                    break;
                case 11:
                    handleNavigationInfo(message);
                    break;
                default:
                    switch (messageMethodType) {
                        case 31:
                            handleAppStateChanged(message);
                            break;
                        case 32:
                            handleAppListChanged(message);
                            break;
                        case 33:
                            handlePOIReceived(message);
                            break;
                        case 34:
                            handleCallInfoReceived(message);
                            break;
                        default:
                            com.easy.logger.EasyLog.e(TAG, "unknown message method type: " + messageMethodType);
                            break;
                    }
            }
            return;
        }
        handleGetUCarConfigRequest(message);
    }

    private void handleGetUCarConfigRequest(com.ucar.protocol.UCarMessage message) {
        com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener iPhoneCmdListener = this.mPhoneCmdListener;
        if (iPhoneCmdListener != null) {
            iPhoneCmdListener.onRequestUCarConfig(message);
        }
    }

    private void handleBluetoothMacInfo(com.ucar.protocol.UCarMessage message) {
        com.easy.logger.EasyLog.d(TAG, "handleBluetoothMacInfo");
        com.ucar.databus.proto.UCarProto.BluetoothMacInfo bluetoothMacInfo = com.ucar.protocol.UCarControlProtocol.parseBluetoothMacInfo(message);
        if (bluetoothMacInfo == null) {
            com.easy.logger.EasyLog.e(TAG, "camera state cannot be null");
            return;
        }
        com.ucar.vehiclesdk.UCarCommon.BluetoothMacInfo macInfo = new com.ucar.vehiclesdk.UCarCommon.BluetoothMacInfo(com.ucar.vehiclesdk.UCarCommon.OPType.fromType(bluetoothMacInfo.getOpTypeValue()), bluetoothMacInfo.getBluetoothMac());
        com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener iPhoneCmdListener = this.mPhoneCmdListener;
        if (iPhoneCmdListener != null) {
            iPhoneCmdListener.onReceiveBluetoothMac(macInfo);
        }
    }

    private void handlePhoneHeartbeat(com.ucar.protocol.UCarMessage message) {
        com.easy.logger.EasyLog.d(TAG, "handlePhoneHeartbeat");
        com.ucar.databus.proto.UCarProto.Heartbeat heartbeat = com.ucar.protocol.UCarControlProtocol.parseHeartbeatMessage(message);
        if (heartbeat == null) {
            com.easy.logger.EasyLog.e(TAG, "heart beat cannot be null");
            return;
        }
        com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener iPhoneCmdListener = this.mPhoneCmdListener;
        if (iPhoneCmdListener != null) {
            iPhoneCmdListener.onHeartbeat(heartbeat.getTimestamp());
        }
    }

    private void handleMicroPhoneState(com.ucar.protocol.UCarMessage message) {
        com.easy.logger.EasyLog.d(TAG, "handleMicroPhoneState");
        com.ucar.databus.proto.UCarProto.NotifyMicrophoneState microphoneState = com.ucar.protocol.UCarControlProtocol.parseNotifyMicrophoneStateMessage(message);
        if (microphoneState == null) {
            com.easy.logger.EasyLog.e(TAG, "micro phone state cannot be null");
            return;
        }
        int channelMask = micChannelMaskToInt(microphoneState.getChannelMask());
        int encodingFormat = encodingFormatToInt(microphoneState.getEncodingFormat());
        int sampleRate = sampleRateToInt(microphoneState.getSampleRate());
        boolean state = microphoneState.getState();
        com.ucar.vehiclesdk.UCarCommon.AudioFormat format = new com.ucar.vehiclesdk.UCarCommon.AudioFormat(com.ucar.vehiclesdk.UCarCommon.AudioFormat.MIME_TYPE_PCM, encodingFormat, sampleRate, channelMask);
        boolean isCallActive = !(com.ucar.vehiclesdk.UCarCommon.CallState.UNKNOWN_STATE.equals(this.mPhoneStateInfo.getModemCallState()) || com.ucar.vehiclesdk.UCarCommon.CallState.IDLE.equals(this.mPhoneStateInfo.getModemCallState())) || this.mPhoneStateInfo.isVoipCall();
        com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener iPhoneCmdListener = this.mPhoneCmdListener;
        if (iPhoneCmdListener != null) {
            iPhoneCmdListener.onMicrophoneStateChange(state, format, isCallActive);
        }
        this.mPhoneStateInfo.setUseMicrophone(state);
        updatePhoneState();
    }

    private void handleAudioPlayerState(com.ucar.protocol.UCarMessage message) {
        com.easy.logger.EasyLog.d(TAG, "handleAudioPlayerState");
        com.ucar.databus.proto.UCarProto.NotifyAudioPlayerState audioPlayerState = com.ucar.protocol.UCarControlProtocol.parseNotifyAudioPlayerStateMessage(message);
        if (audioPlayerState == null) {
            com.easy.logger.EasyLog.e(TAG, "audio player cannot be null");
            return;
        }
        int channelMask = playerChannelMaskToInt(audioPlayerState.getChannelMask());
        int encodingFormat = encodingFormatToInt(audioPlayerState.getEncodingFormat());
        int sampleRate = sampleRateToInt(audioPlayerState.getSampleRate());
        com.ucar.vehiclesdk.UCarCommon.AudioType audioType = com.ucar.vehiclesdk.UCarCommon.AudioType.fromInt(audioPlayerState.getTypeValue());
        com.ucar.vehiclesdk.UCarCommon.AudioFormat audioFormat = new com.ucar.vehiclesdk.UCarCommon.AudioFormat(audioPlayerState.hasMimeType() ? audioPlayerState.getMimeType() : com.ucar.vehiclesdk.UCarCommon.AudioFormat.MIME_TYPE_PCM, encodingFormat, sampleRate, channelMask);
        com.ucar.vehiclesdk.audio.UCarAudioManager.PlayerState state = com.ucar.vehiclesdk.audio.UCarAudioManager.PlayerState.fromInt(audioPlayerState.getStateValue());
        com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener iPhoneCmdListener = this.mPhoneCmdListener;
        if (iPhoneCmdListener != null) {
            iPhoneCmdListener.onAudioPlayerStateChange(audioType, audioFormat, state);
        }
    }

    private void handleMirrorState(com.ucar.protocol.UCarMessage message) {
        com.ucar.databus.proto.UCarProto.NotifyMirrorState mirrorState = com.ucar.protocol.UCarControlProtocol.parseNotifyMirrorStateMessage(message);
        if (mirrorState == null) {
            com.easy.logger.EasyLog.e(TAG, "mirror state cannot be null");
            return;
        }
        if (this.mPhoneCmdListener != null) {
            int state = mirrorState.getMirrorStateValue();
            com.easy.logger.EasyLog.d(TAG, "handleMirrorState" + state);
            if (state == 0) {
                this.mPhoneCmdListener.onStopMirror();
                return;
            }
            if (state == 1) {
                this.mPhoneCmdListener.onDisconnectLink();
            } else if (state == 2) {
                this.mPhoneCmdListener.onGoToDesktop();
            } else if (state == 3) {
                this.mPhoneCmdListener.onBackToForeground();
            }
        }
    }

    private void handleMusicInfo(com.ucar.protocol.UCarMessage message) {
        com.easy.logger.EasyLog.d(TAG, "handleMusicInfo");
        com.ucar.databus.proto.UCarProto.NotifyMusicInfo phoneMusicInfo = com.ucar.protocol.UCarControlProtocol.parseNotifyMusicInfoMessage(message);
        if (phoneMusicInfo == null) {
            com.easy.logger.EasyLog.e(TAG, "music info cannot be null");
            return;
        }
        com.ucar.vehiclesdk.UCarCommon.MusicInfo musicInfo = createMusicInfo(phoneMusicInfo);
        com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener iPhoneCmdListener = this.mPhoneCmdListener;
        if (iPhoneCmdListener != null) {
            iPhoneCmdListener.onMusicInfoChanged(musicInfo);
        }
    }

    private void handlePhoneState(com.ucar.protocol.UCarMessage message) {
        com.easy.logger.EasyLog.d(TAG, "handlePhoneState");
        com.ucar.databus.proto.UCarProto.NotifyPhoneState phoneState = com.ucar.protocol.UCarControlProtocol.parseNotifyPhoneStateMessage(message);
        if (phoneState == null) {
            com.easy.logger.EasyLog.e(TAG, "phone state cannot be null");
            return;
        }
        this.mPhoneStateInfo.setModemCallState(parseCallStateFromProto(phoneState.getCsValue()));
        this.mPhoneStateInfo.setScreenLocked(phoneState.getIsScreenLocked());
        this.mPhoneStateInfo.setVoipCall(phoneState.getIsWechatQqCall());
        this.mPhoneStateInfo.setVoiceAssistantActive(phoneState.getIsVoiceAssistantActive());
        this.mPhoneStateInfo.setLowPower(phoneState.hasIsLowPower() && phoneState.getIsLowPower());
        this.mPhoneStateInfo.setOverheat(phoneState.hasIsOverheat() && phoneState.getIsOverheat());
        updatePhoneState();
        tryMockCallInfoIfNeeded(this.mPhoneStateInfo.getModemCallState());
    }

    private void handleNavigationInfo(com.ucar.protocol.UCarMessage message) {
        com.easy.logger.EasyLog.d(TAG, "handleNavigationInfo");
        com.ucar.databus.proto.UCarProto.NotifyNavigationInfo navigationInfo = com.ucar.protocol.UCarControlProtocol.parseNotifyNavigationInfoMessage(message);
        if (navigationInfo == null) {
            com.easy.logger.EasyLog.e(TAG, "navigation cannot be null");
            return;
        }
        com.ucar.vehiclesdk.UCarCommon.NavigationInfo navInfo = new com.ucar.vehiclesdk.UCarCommon.NavigationInfo(navigationInfo.getIsNavigating(), navigationInfo.getDirectionIcon().toByteArray(), navigationInfo.getDistance(), navigationInfo.getDistanceUnit(), navigationInfo.getOperation(), navigationInfo.getWhere(), navigationInfo.getTitle1(), navigationInfo.getTitle2());
        com.easy.logger.EasyLog.d(TAG, "navigation info, isNavigating: " + navInfo.isNavigating() + ", distance: " + navInfo.getDistance() + ", distanceUnit: " + navInfo.getDistanceUnit() + ", operation" + navInfo.getOperation());
        com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener iPhoneCmdListener = this.mPhoneCmdListener;
        if (iPhoneCmdListener != null) {
            iPhoneCmdListener.onNavigationInfoChanged(navInfo);
        }
    }

    private void handleAudioPlayerControl(com.ucar.protocol.UCarMessage message) {
        com.easy.logger.EasyLog.d(TAG, "handleAudioPlayerControl");
        if (this.mPhoneCmdListener == null) {
            com.easy.logger.EasyLog.i(TAG, "mPhoneCmdListener is null, ignore AudioPlayerControl");
            return;
        }
        com.ucar.databus.proto.UCarProto.AudioPlayerControl audioPlayerControl = com.ucar.protocol.UCarControlProtocol.parseAudioPlayerControl(message);
        com.ucar.vehiclesdk.UCarCommon.AudioType audioType = com.ucar.vehiclesdk.UCarCommon.AudioType.fromInt(audioPlayerControl.getAudioType().getNumber());
        com.ucar.vehiclesdk.audio.UCarAudioManager.AudioPlayerControl controlData = new com.ucar.vehiclesdk.audio.UCarAudioManager.AudioPlayerControl();
        controlData.setAudioType(audioType);
        controlData.setBufferingCount(audioPlayerControl.getBufferingCount());
        controlData.setSpeedAdjustStep(audioPlayerControl.getSpeedAdjustStep());
        this.mPhoneCmdListener.onAudioPlayerControl(controlData);
    }

    private void handleCameraState(com.ucar.protocol.UCarMessage message) {
        com.easy.logger.EasyLog.d(TAG, "handleCameraState");
        com.ucar.databus.proto.UCarProto.SetCameraState cameraState = com.ucar.protocol.UCarControlProtocol.parseSetCameraStateMessage(message);
        if (cameraState == null) {
            com.easy.logger.EasyLog.e(TAG, "camera state cannot be null");
            return;
        }
        com.ucar.vehiclesdk.UCarCommon.CameraActionArgs args = new com.ucar.vehiclesdk.UCarCommon.CameraActionArgs(cameraState.getCameraId(), new android.util.Range(java.lang.Integer.valueOf(cameraState.getFpsRange().getMin()), java.lang.Integer.valueOf(cameraState.getFpsRange().getMax())), new android.util.Size(cameraState.getPictureSize().getWidth(), cameraState.getPictureSize().getHeight()));
        com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener iPhoneCmdListener = this.mPhoneCmdListener;
        if (iPhoneCmdListener != null) {
            iPhoneCmdListener.onCameraStateChanged(com.ucar.vehiclesdk.UCarCommon.CameraAction.fromInt(cameraState.getActionValue()), args);
        }
    }

    private void handleAppStateChanged(com.ucar.protocol.UCarMessage message) {
        com.ucar.databus.proto.UCarProto.AppStateChanged state = com.ucar.protocol.UCarControlProtocol.parseAppStateChangedMessage(message);
        if (state == null) {
            com.easy.logger.EasyLog.e(TAG, "app state cannot be null");
        } else if (this.mPhoneCmdListener != null && state.getStateValue() < com.ucar.vehiclesdk.UCarCommon.AppState.values().length) {
            this.mPhoneCmdListener.onAppStateChanged(state.getId(), state.getIsNeedShow(), state.getDisplayMode(), com.ucar.vehiclesdk.UCarCommon.AppState.values()[state.getStateValue()], state.getTimestamp());
        }
    }

    private void handleAppListChanged(com.ucar.protocol.UCarMessage message) {
        com.ucar.databus.proto.UCarProto.AppListChanged listState = com.ucar.protocol.UCarControlProtocol.parseAppListChangedMessage(message);
        if (listState == null) {
            com.easy.logger.EasyLog.e(TAG, "app list state cannot be null");
        } else if (this.mPhoneCmdListener != null && listState.getStateValue() < com.ucar.vehiclesdk.UCarCommon.AppListState.values().length) {
            this.mPhoneCmdListener.onAppListChanged(listState.getIdList(), com.ucar.vehiclesdk.UCarCommon.AppListState.values()[listState.getStateValue()]);
        }
    }

    private void handlePOIReceived(com.ucar.protocol.UCarMessage message) {
        com.ucar.databus.proto.UCarProto.POIAddress protoPOIAddress = com.ucar.protocol.UCarControlProtocol.parsePOIAddressMessage(message);
        if (protoPOIAddress == null) {
            com.easy.logger.EasyLog.e(TAG, "poi address cannot be null");
            return;
        }
        if (this.mPhoneCmdListener != null) {
            java.lang.String name = protoPOIAddress.getName();
            com.ucar.vehiclesdk.UCarCommon.POIAddress poiAddress = new com.ucar.vehiclesdk.UCarCommon.POIAddress(name);
            if (protoPOIAddress.hasAddress()) {
                poiAddress.setAddress(protoPOIAddress.getAddress());
            }
            if (protoPOIAddress.hasPoiInfo()) {
                com.ucar.databus.proto.UCarProto.POIDetailInfo protoDetailInfo = protoPOIAddress.getPoiInfo();
                com.ucar.vehiclesdk.UCarCommon.POIDetailInfo detailInfo = new com.ucar.vehiclesdk.UCarCommon.POIDetailInfo(com.ucar.vehiclesdk.UCarCommon.CoordinateType.fromType(protoDetailInfo.getTypeValue()), protoDetailInfo.getLatitude(), protoDetailInfo.getLongitude());
                if (protoDetailInfo.hasAltitude()) {
                    detailInfo.setAltitude(protoDetailInfo.getAltitude());
                }
                poiAddress.setDetailInfo(detailInfo);
            }
            this.mPhoneCmdListener.onPOIAddressReceived(poiAddress);
        }
    }

    private void handleCallInfoReceived(com.ucar.protocol.UCarMessage message) {
        com.ucar.databus.proto.UCarProto.CallInfo callInfo = com.ucar.protocol.UCarControlProtocol.parseCallInfoMessage(message);
        if (callInfo == null) {
            com.easy.logger.EasyLog.e(TAG, "call info cannot be null");
        } else if (this.mPhoneCmdListener != null) {
            com.ucar.vehiclesdk.UCarCommon.CallInfo info = new com.ucar.vehiclesdk.UCarCommon.CallInfo(parseCallStateFromProto(callInfo.getCallStateValue()), callInfo.getNumber(), callInfo.getName(), callInfo.getIsIPCall(), callInfo.getConnectedTime(), callInfo.getIsNeedShowFloatingWindow(), callInfo.getInCallAppId());
            this.mPhoneCmdListener.onCallInfoReceived(info);
        }
    }

    public boolean sendGotoForeground(boolean realOnForeground) {
        if (realOnForeground) {
            this.mIsOnForeground = true;
        }
        if (isControlSocketChannelAvailable()) {
            java.util.concurrent.Future<java.lang.Boolean> future = this.mControlSocketChannel.send(com.ucar.protocol.UCarControlProtocol.createNotifyCarToForegroundMessage(), new com.ucar.protocol.channel.SendFutureCallback() { // from class: com.ucar.vehiclesdk.control.ControlManager.2
                @Override // com.ucar.protocol.channel.FutureCallback
                public void failed(java.lang.Exception cause) {
                    com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.control.ControlManager.TAG, "failed to sendGotoForeground", cause);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.ucar.protocol.channel.SendFutureCallback, com.ucar.protocol.channel.FutureCallback
                public void completed(java.lang.Boolean res) {
                    com.easy.logger.EasyLog.i(com.ucar.vehiclesdk.control.ControlManager.TAG, "sendGotoForeground succeed");
                }
            });
            try {
                boolean result = future.get(500L, java.util.concurrent.TimeUnit.MILLISECONDS).booleanValue();
                return result;
            } catch (java.lang.InterruptedException | java.util.concurrent.ExecutionException e) {
                com.easy.logger.EasyLog.e(TAG, "sendGotoForeground exception:", e);
                return false;
            } catch (java.util.concurrent.TimeoutException e2) {
                com.easy.logger.EasyLog.e(TAG, "sendGotoForeground get ack time out");
                return false;
            }
        }
        com.easy.logger.EasyLog.e(TAG, " sendGotoForeground() Channel not ready");
        return false;
    }

    public boolean sendGotoBackground() {
        this.mIsOnForeground = false;
        if (isControlSocketChannelAvailable()) {
            java.util.concurrent.Future<java.lang.Boolean> future = this.mControlSocketChannel.send(com.ucar.protocol.UCarControlProtocol.createNotifyCarToBackgroundMessage(), new com.ucar.protocol.channel.SendFutureCallback() { // from class: com.ucar.vehiclesdk.control.ControlManager.3
                @Override // com.ucar.protocol.channel.FutureCallback
                public void failed(java.lang.Exception cause) {
                    com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.control.ControlManager.TAG, "failed to sendGotoBackground");
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.ucar.protocol.channel.SendFutureCallback, com.ucar.protocol.channel.FutureCallback
                public void completed(java.lang.Boolean res) {
                    com.easy.logger.EasyLog.i(com.ucar.vehiclesdk.control.ControlManager.TAG, "sendGotoBackground succeed");
                }
            });
            try {
                boolean result = future.get(500L, java.util.concurrent.TimeUnit.MILLISECONDS).booleanValue();
                return result;
            } catch (java.lang.InterruptedException | java.util.concurrent.ExecutionException e) {
                com.easy.logger.EasyLog.e(TAG, "sendGotoBackground exception:", e);
                return false;
            } catch (java.util.concurrent.TimeoutException e2) {
                com.easy.logger.EasyLog.e(TAG, "sendGotoBackground get ack time out");
                return false;
            }
        }
        com.easy.logger.EasyLog.e(TAG, " sendGotoBackground Channel not ready");
        return false;
    }

    public boolean sendKeyEventToPhone(com.ucar.vehiclesdk.UCarCommon.KeyEventActionType action, com.ucar.vehiclesdk.UCarCommon.KeyCodeType keycode, int metaState) {
        if (action == null || keycode == null || action == com.ucar.vehiclesdk.UCarCommon.KeyEventActionType.KEY_EVENT_ACTION_UNDEFINED || keycode == com.ucar.vehiclesdk.UCarCommon.KeyCodeType.KEY_CODE_UNDEFINED) {
            com.easy.logger.EasyLog.e(TAG, " sendKeyEventToPhone() args error");
            return false;
        }
        if (isControlSocketChannelAvailable()) {
            com.ucar.databus.proto.UCarProto.CustomKeyEvent customKeyEvent = com.ucar.databus.proto.UCarProto.CustomKeyEvent.newBuilder().setTimestamp(getTimeStamp()).setAction(action.getValue()).setKeycodeValue(keycode.getValue()).setMetaState(metaState).build();
            this.mControlSocketChannel.send(com.ucar.protocol.UCarControlProtocol.createCustomKeyEventMessage(customKeyEvent), new com.ucar.protocol.channel.SendFutureCallback() { // from class: com.ucar.vehiclesdk.control.ControlManager.4
                @Override // com.ucar.protocol.channel.FutureCallback
                public void failed(java.lang.Exception cause) {
                    com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.control.ControlManager.TAG, "failed to sendKeyEventToPhone");
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.ucar.protocol.channel.SendFutureCallback, com.ucar.protocol.channel.FutureCallback
                public void completed(java.lang.Boolean res) {
                    com.easy.logger.EasyLog.i(com.ucar.vehiclesdk.control.ControlManager.TAG, "sendKeyEventToPhone succeed");
                }
            });
            return true;
        }
        com.easy.logger.EasyLog.e(TAG, " sendKeyEventToPhone() Channel not ready");
        return false;
    }

    public boolean sendVRCmdToPhone(com.ucar.vehiclesdk.UCarCommon.VRCmdType type, java.lang.String source) {
        if (type == null || source == null) {
            com.easy.logger.EasyLog.e(TAG, "sendVRCmdToPhone() args error");
            return false;
        }
        if (isControlSocketChannelAvailable()) {
            com.ucar.databus.proto.UCarProto.VRCmdToPhone vrCmdToPhone = com.ucar.databus.proto.UCarProto.VRCmdToPhone.newBuilder().setCmdValue(type.getValue()).setSource(source).build();
            this.mControlSocketChannel.send(com.ucar.protocol.UCarControlProtocol.createVRCmdToPhoneMsgMessage(vrCmdToPhone), new com.ucar.protocol.channel.SendFutureCallback() { // from class: com.ucar.vehiclesdk.control.ControlManager.5
                @Override // com.ucar.protocol.channel.FutureCallback
                public void failed(java.lang.Exception cause) {
                    com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.control.ControlManager.TAG, "failed to sendVRCmdToPhone");
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.ucar.protocol.channel.SendFutureCallback, com.ucar.protocol.channel.FutureCallback
                public void completed(java.lang.Boolean res) {
                    com.easy.logger.EasyLog.i(com.ucar.vehiclesdk.control.ControlManager.TAG, "sendVRCmdToPhone succeed");
                }
            });
            return true;
        }
        com.easy.logger.EasyLog.e(TAG, " sendVRCmdToPhone() Channel not ready");
        return false;
    }

    public boolean sendCallHungUp() {
        if (isControlSocketChannelAvailable()) {
            com.ucar.databus.proto.UCarProto.NotifyCallHungUp notifyCallHungUp = com.ucar.databus.proto.UCarProto.NotifyCallHungUp.newBuilder().setTimestamp(getTimeStamp()).build();
            this.mControlSocketChannel.send(com.ucar.protocol.UCarControlProtocol.createNotifyCallHungUpMessage(notifyCallHungUp), new com.ucar.protocol.channel.SendFutureCallback() { // from class: com.ucar.vehiclesdk.control.ControlManager.6
                @Override // com.ucar.protocol.channel.FutureCallback
                public void failed(java.lang.Exception cause) {
                    com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.control.ControlManager.TAG, "failed to sendCallHungUp");
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.ucar.protocol.channel.SendFutureCallback, com.ucar.protocol.channel.FutureCallback
                public void completed(java.lang.Boolean res) {
                    com.easy.logger.EasyLog.i(com.ucar.vehiclesdk.control.ControlManager.TAG, "sendCallHungUp succeed");
                }
            });
            return true;
        }
        com.easy.logger.EasyLog.e(TAG, " sendCallHungUp() Channel not ready");
        return false;
    }

    public boolean sendSwitchDayOrNight(com.ucar.vehiclesdk.UCarCommon.DayNightMode mode) {
        if (mode == null || mode == com.ucar.vehiclesdk.UCarCommon.DayNightMode.UNKNOWN_MODE) {
            com.easy.logger.EasyLog.e(TAG, " sendSwitchDayOrNight() args error");
            return false;
        }
        if (isControlSocketChannelAvailable()) {
            com.ucar.databus.proto.UCarProto.NotifySwitchDayOrNight notifySwitchDayOrNight = com.ucar.databus.proto.UCarProto.NotifySwitchDayOrNight.newBuilder().setModeValue(mode.getValue()).build();
            this.mControlSocketChannel.send(com.ucar.protocol.UCarControlProtocol.createNotifySwitchDayOrNightMessage(notifySwitchDayOrNight), new com.ucar.protocol.channel.SendFutureCallback() { // from class: com.ucar.vehiclesdk.control.ControlManager.7
                @Override // com.ucar.protocol.channel.FutureCallback
                public void failed(java.lang.Exception cause) {
                    com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.control.ControlManager.TAG, "failed to sendSwitchDayOrNight");
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.ucar.protocol.channel.SendFutureCallback, com.ucar.protocol.channel.FutureCallback
                public void completed(java.lang.Boolean res) {
                    com.easy.logger.EasyLog.i(com.ucar.vehiclesdk.control.ControlManager.TAG, "sendSwitchDayOrNight succeed");
                }
            });
            return true;
        }
        com.easy.logger.EasyLog.e(TAG, " sendSwitchDayOrNight Channel not ready");
        return false;
    }

    public boolean sendAwakenVoiceAssistant(byte[] pcmData, com.ucar.vehiclesdk.UCarCommon.AudioFormat audioFormat, java.lang.String source) {
        if (isControlSocketChannelAvailable()) {
            com.ucar.databus.proto.UCarProto.SampleRate uCarSampleRate = intToSampleRate(audioFormat.getSampleRate());
            com.ucar.databus.proto.UCarProto.ChannelMask uCarChannelMask = intToChannelMask(audioFormat.getChannelConfig());
            com.ucar.databus.proto.UCarProto.EncodingFormat uCarEncodingFormat = intToEncodingFormat(audioFormat.getEncodingFormat());
            com.ucar.databus.proto.UCarProto.AwakenVoiceAssistant awakenVoiceAssistant = com.ucar.databus.proto.UCarProto.AwakenVoiceAssistant.newBuilder().setPcmData(com.google.protobuf.ByteString.copyFrom(pcmData)).setSampleRate(uCarSampleRate).setChannelMask(uCarChannelMask).setEncodingFormat(uCarEncodingFormat).setTimestamp(getTimeStamp()).setSource(source).build();
            this.mControlSocketChannel.send(com.ucar.protocol.UCarControlProtocol.createAwakenVoiceAssistantMessage(awakenVoiceAssistant), new com.ucar.protocol.channel.SendFutureCallback() { // from class: com.ucar.vehiclesdk.control.ControlManager.8
                @Override // com.ucar.protocol.channel.FutureCallback
                public void failed(java.lang.Exception cause) {
                    com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.control.ControlManager.TAG, "failed to sendAwakenVoiceAssistant");
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.ucar.protocol.channel.SendFutureCallback, com.ucar.protocol.channel.FutureCallback
                public void completed(java.lang.Boolean res) {
                    com.easy.logger.EasyLog.i(com.ucar.vehiclesdk.control.ControlManager.TAG, "sendAwakenVoiceAssistant succeed");
                }
            });
            return true;
        }
        com.easy.logger.EasyLog.e(TAG, " sendAwakenVoiceAssistant() Channel not ready");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendHeartBeat(final com.ucar.vehiclesdk.control.ControlManager.ISendHeartBeatErrorCallback cb) {
        com.easy.logger.EasyLog.d(TAG, "sendHeartBeat");
        if (isControlSocketChannelAvailable()) {
            final com.ucar.databus.proto.UCarProto.Heartbeat heartbeat = com.ucar.databus.proto.UCarProto.Heartbeat.newBuilder().setTimestamp(java.lang.System.currentTimeMillis()).build();
            com.ucar.protocol.UCarMessage message = com.ucar.protocol.UCarControlProtocol.createHeartbeatMessage(heartbeat);
            this.mControlSocketChannel.send(message, new com.ucar.protocol.channel.SendFutureCallback() { // from class: com.ucar.vehiclesdk.control.ControlManager.9
                @Override // com.ucar.protocol.channel.FutureCallback
                public void failed(java.lang.Exception cause) throws java.lang.InterruptedException {
                    com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.control.ControlManager.TAG, "failed to sendHeartBeat");
                    com.ucar.vehiclesdk.control.ControlManager.ISendHeartBeatErrorCallback iSendHeartBeatErrorCallback = cb;
                    if (iSendHeartBeatErrorCallback != null) {
                        iSendHeartBeatErrorCallback.onSendHeartBeatError();
                    }
                    com.ucar.vehiclesdk.control.ControlManager.this.stopSendHeartBeatThread();
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.ucar.protocol.channel.SendFutureCallback, com.ucar.protocol.channel.FutureCallback
                public void completed(java.lang.Boolean res) {
                    com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.control.ControlManager.TAG, "sendHeartBeat to phone succeeded," + heartbeat.getTimestamp());
                }
            });
        }
    }

    public void startSendHeartBeatThread(final com.ucar.vehiclesdk.control.ControlManager.ISendHeartBeatErrorCallback cb) {
        com.easy.logger.EasyLog.d(TAG, "startSendHeartBeatThread");
        this.mRunning = true;
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.control.ControlManager.10
            @Override // java.lang.Runnable
            public void run() throws java.lang.InterruptedException {
                while (com.ucar.vehiclesdk.control.ControlManager.this.mRunning) {
                    try {
                        com.ucar.vehiclesdk.control.ControlManager.this.sendHeartBeat(cb);
                        java.lang.Thread.sleep(2000L);
                    } catch (java.lang.Exception e) {
                        com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.control.ControlManager.TAG, "startSendHeartBeatThread Exception", e);
                    }
                }
            }
        });
        this.mSendHeartBeatThread = thread;
        thread.start();
    }

    public void stopSendHeartBeatThread() throws java.lang.InterruptedException {
        com.easy.logger.EasyLog.i(TAG, "stopSendHeartBeatThread");
        this.mRunning = false;
        java.lang.Thread thread = this.mSendHeartBeatThread;
        if (thread != null) {
            try {
                thread.interrupt();
                this.mSendHeartBeatThread.join();
                this.mSendHeartBeatThread = null;
            } catch (java.lang.InterruptedException e) {
                com.easy.logger.EasyLog.e(TAG, "stopSendHeartBeatThread Exception", e);
            }
        }
    }

    public boolean notifyAddCamera(com.ucar.databus.proto.UCarProto.NotifyAddCamera addCamera) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.util.concurrent.TimeoutException {
        com.easy.logger.EasyLog.i(TAG, "add camera");
        if (isControlSocketChannelAvailable()) {
            com.easy.logger.EasyLog.i(TAG, "add camera start");
            try {
                this.mControlSocketChannel.send(com.ucar.protocol.UCarControlProtocol.createNotifyAddCameraMessage(addCamera), new com.ucar.protocol.channel.SendFutureCallback() { // from class: com.ucar.vehiclesdk.control.ControlManager.11
                    @Override // com.ucar.protocol.channel.FutureCallback
                    public void failed(java.lang.Exception cause) {
                        com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.control.ControlManager.TAG, "failed to add camera");
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.ucar.protocol.channel.SendFutureCallback, com.ucar.protocol.channel.FutureCallback
                    public void completed(java.lang.Boolean res) {
                        com.easy.logger.EasyLog.i(com.ucar.vehiclesdk.control.ControlManager.TAG, "add camera succeeded");
                    }
                }).get(50L, java.util.concurrent.TimeUnit.MILLISECONDS);
                return true;
            } catch (java.lang.InterruptedException | java.util.concurrent.ExecutionException e) {
                com.easy.logger.EasyLog.e(TAG, "notifyAddCamera exception:", e);
                return true;
            } catch (java.util.concurrent.TimeoutException e2) {
                com.easy.logger.EasyLog.e(TAG, "notifyAddCamera time out");
                return true;
            }
        }
        return false;
    }

    public boolean notifyRemoveCamera(com.ucar.databus.proto.UCarProto.NotifyRemoveCamera removeCamera) {
        com.easy.logger.EasyLog.i(TAG, "remove camera");
        if (!isControlSocketChannelAvailable()) {
            com.easy.logger.EasyLog.e(TAG, " notifyRemoveCamera() Channel not ready");
            return false;
        }
        this.mControlSocketChannel.send(com.ucar.protocol.UCarControlProtocol.createNotifyRemoveCameraMessage(removeCamera), new com.ucar.protocol.channel.SendFutureCallback() { // from class: com.ucar.vehiclesdk.control.ControlManager.12
            @Override // com.ucar.protocol.channel.FutureCallback
            public void failed(java.lang.Exception cause) {
                com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.control.ControlManager.TAG, "failed to remove camera");
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ucar.protocol.channel.SendFutureCallback, com.ucar.protocol.channel.FutureCallback
            public void completed(java.lang.Boolean res) {
                com.easy.logger.EasyLog.i(com.ucar.vehiclesdk.control.ControlManager.TAG, "remove camera succeeded");
            }
        });
        return true;
    }

    public boolean notifyCameraStateChanged(java.lang.String cameraId, com.ucar.vehiclesdk.UCarCommon.CameraState state) {
        com.easy.logger.EasyLog.i(TAG, "onCameraStateChanged, state = " + state);
        if (isControlSocketChannelAvailable()) {
            com.ucar.databus.proto.UCarProto.NotifyCameraStateChanged protoState = com.ucar.databus.proto.UCarProto.NotifyCameraStateChanged.newBuilder().setCameraId(cameraId).setStateValue(state.getValue()).build();
            this.mControlSocketChannel.send(com.ucar.protocol.UCarControlProtocol.createCameraStateChangedMessage(protoState), new com.ucar.protocol.channel.SendFutureCallback() { // from class: com.ucar.vehiclesdk.control.ControlManager.13
                @Override // com.ucar.protocol.channel.FutureCallback
                public void failed(java.lang.Exception cause) {
                    com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.control.ControlManager.TAG, "failed to notify camera state");
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.ucar.protocol.channel.SendFutureCallback, com.ucar.protocol.channel.FutureCallback
                public void completed(java.lang.Boolean res) {
                    com.easy.logger.EasyLog.i(com.ucar.vehiclesdk.control.ControlManager.TAG, "notify camera state succeeded");
                }
            });
            return true;
        }
        com.easy.logger.EasyLog.e(TAG, " notifyCameraStateChanged() Channel not ready");
        return false;
    }

    public boolean sendGetUCarConfigResponse(com.ucar.vehiclesdk.UCarConfig config, com.ucar.vehiclesdk.MDevice device, com.ucar.protocol.UCarMessage message) {
        if (isControlSocketChannelAvailable()) {
            com.ucar.databus.proto.UCarProto.GetUCarConfigResponse response = com.ucar.databus.proto.UCarProto.GetUCarConfigResponse.newBuilder().setCarBrMac(com.google.protobuf.ByteString.copyFrom(config.getCarBrMac())).setScreenWidth(config.getScreenWidth()).setScreenHeight(config.getScreenHeight()).setDpi(config.getDpi()).setVideoDisplayWidth(config.getVideoDisplayWidth()).setVideoDisplayHeight(config.getVideoDisplayHeight()).setFps(config.getFps()).setIsSupportP2P(config.isSupportP2P()).setIsSupportSoftAP(config.isSupportSoftAP()).setIsDataTransMode(device.getSelectedWorkMode() == 2).setDefault5GChannel(config.getAllowed5gChannels()[0]).setIsSupportCamera(config.isSupportCamera()).setIsSupportMic(config.isSupportMic()).setIsSupportLowLatencyDecodingMode(config.isSupportLowLatencyDecodingMode()).setIsSupportVoiceWaken(config.isSupportVoiceWaken()).setCarCustomField(com.google.protobuf.ByteString.copyFrom(config.getCarCustomField())).setSdkVersion(com.ucar.sdk.BuildConfig.SDK_VERSION).setWorkModes(config.getSupportWorkModesInt()).setIsSupportPOINav(config.isIsSupportPOINav()).setIsSupportRotation(config.isSupportRotation()).setIsSupportHomeKey(config.isSupportHomeKey()).setIsSupportBackKey(config.isSupportBackKey()).setIsSupportHevc(config.isSupportHevc()).setRealDpi(config.getRealDpi()).build();
            this.mControlSocketChannel.send(com.ucar.protocol.UCarControlProtocol.createGetUCarConfigResponseMessage(response, message.getSeqId()), new com.ucar.protocol.channel.SendFutureCallback() { // from class: com.ucar.vehiclesdk.control.ControlManager.14
                @Override // com.ucar.protocol.channel.FutureCallback
                public void failed(java.lang.Exception cause) {
                    com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.control.ControlManager.TAG, "failed to sendGetUCarConfigResponse");
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.ucar.protocol.channel.SendFutureCallback, com.ucar.protocol.channel.FutureCallback
                public void completed(java.lang.Boolean res) {
                    com.easy.logger.EasyLog.i(com.ucar.vehiclesdk.control.ControlManager.TAG, "sendGetUCarConfigResponse succeed");
                }
            });
            return true;
        }
        com.easy.logger.EasyLog.e(TAG, " sendGetUCarConfigResponse() Channel not ready");
        return false;
    }

    private void updatePhoneState() {
        if (this.mPhoneCmdListener != null) {
            com.easy.logger.EasyLog.d(TAG, "update phone state:" + this.mPhoneStateInfo);
            this.mPhoneCmdListener.onPhoneStateChanged(this.mPhoneStateInfo);
        }
    }

    public boolean sendDisconnect() {
        com.ucar.databus.proto.UCarProto.Disconnect disconnect = com.ucar.databus.proto.UCarProto.Disconnect.newBuilder().build();
        if (isControlSocketChannelAvailable()) {
            java.util.concurrent.Future<java.lang.Boolean> future = this.mControlSocketChannel.send(com.ucar.protocol.UCarControlProtocol.createDisconnectMessage(disconnect), new com.ucar.protocol.channel.SendFutureCallback() { // from class: com.ucar.vehiclesdk.control.ControlManager.15
                @Override // com.ucar.protocol.channel.FutureCallback
                public void failed(java.lang.Exception cause) {
                    com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.control.ControlManager.TAG, "failed to sendDisconnect", cause);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.ucar.protocol.channel.SendFutureCallback, com.ucar.protocol.channel.FutureCallback
                public void completed(java.lang.Boolean res) {
                    com.easy.logger.EasyLog.i(com.ucar.vehiclesdk.control.ControlManager.TAG, "sendDisconnect succeed");
                }
            }, true, 500L);
            try {
                boolean result = future.get(500L, java.util.concurrent.TimeUnit.MILLISECONDS).booleanValue();
                return result;
            } catch (java.lang.InterruptedException | java.util.concurrent.ExecutionException e) {
                com.easy.logger.EasyLog.e(TAG, "sendDisconnect exception:", e);
                return false;
            } catch (java.util.concurrent.TimeoutException e2) {
                com.easy.logger.EasyLog.e(TAG, "sendDisconnect get ack time out");
                return false;
            }
        }
        com.easy.logger.EasyLog.e(TAG, "sendDisconnect Channel not ready");
        return false;
    }

    private com.ucar.vehiclesdk.UCarCommon.MusicInfo createMusicInfo(com.ucar.databus.proto.UCarProto.NotifyMusicInfo notifyMusicInfo) {
        java.lang.String musicId = generateMusicId(notifyMusicInfo);
        if (android.text.TextUtils.equals(musicId, this.mLastMusicId) && this.mLastMusicInfo != null) {
            if (notifyMusicInfo.hasCoverArtBitmap() && notifyMusicInfo.getCoverArtBitmap() != null) {
                byte[] cover = notifyMusicInfo.getCoverArtBitmap().toByteArray();
                this.mLastMusicInfo.setCover(cover);
            }
            this.mLastMusicInfo.setPlaying(notifyMusicInfo.getIsPlaying());
            this.mLastMusicInfo.setPlayingCurrentTimeMs(notifyMusicInfo.getPlayingCurrentTimeMs());
            this.mLastMusicInfo.setLyrics(notifyMusicInfo.getLyrics());
            this.mLastMusicInfo.setFavorite(notifyMusicInfo.getIsFavorite());
            if (notifyMusicInfo.hasId()) {
                int appId = notifyMusicInfo.getId();
                this.mLastMusicInfo.setDestroyed(appId == -1);
                if (appId == -1) {
                    this.mLastMusicInfo.setPlaying(false);
                } else {
                    this.mLastMusicInfo.setAppId(appId);
                }
            }
            return this.mLastMusicInfo;
        }
        com.ucar.vehiclesdk.UCarCommon.MusicInfo musicInfo = new com.ucar.vehiclesdk.UCarCommon.MusicInfo(notifyMusicInfo.getArtistName(), notifyMusicInfo.getAlbumName(), notifyMusicInfo.getCoverArt(), notifyMusicInfo.getLyrics(), notifyMusicInfo.getPlayingTimesMs(), notifyMusicInfo.getTitle(), notifyMusicInfo.getAuthorName(), notifyMusicInfo.getWriterName(), notifyMusicInfo.getComposerName(), notifyMusicInfo.getPlayingCurrentTimeMs(), notifyMusicInfo.getIsFavorite(), notifyMusicInfo.getIsPlaying());
        if (notifyMusicInfo.hasCoverArtBitmap() && notifyMusicInfo.getCoverArtBitmap() != null) {
            byte[] cover2 = notifyMusicInfo.getCoverArtBitmap().toByteArray();
            musicInfo.setCover(cover2);
        }
        if (notifyMusicInfo.hasId()) {
            int appId2 = notifyMusicInfo.getId();
            musicInfo.setDestroyed(appId2 == -1);
            if (appId2 == -1) {
                musicInfo.setPlaying(false);
            } else {
                musicInfo.setAppId(appId2);
            }
        }
        this.mLastMusicId = musicId;
        this.mLastMusicInfo = musicInfo;
        return musicInfo;
    }

    private static java.lang.String generateMusicId(com.ucar.databus.proto.UCarProto.NotifyMusicInfo info) {
        return info.getTitle() + info.getAlbumName() + info.getArtistName() + info.getPlayingTimesMs();
    }

    public java.util.ArrayList<com.ucar.vehiclesdk.UCarCommon.AppGeneralInfo> getAppList() {
        com.ucar.databus.proto.UCarProto.GetAppListResponse result = null;
        com.ucar.databus.proto.UCarProto.GetAppListRequest request = com.ucar.databus.proto.UCarProto.GetAppListRequest.newBuilder().build();
        if (!isControlSocketChannelAvailable()) {
            java.util.concurrent.CountDownLatch latch = null;
            synchronized (this.mObject) {
                if (this.mWaitForConnect == null) {
                    java.util.concurrent.CountDownLatch countDownLatch = new java.util.concurrent.CountDownLatch(1);
                    this.mWaitForConnect = countDownLatch;
                    latch = countDownLatch;
                }
            }
            if (latch != null) {
                com.easy.logger.EasyLog.e(TAG, "control channel not ready, waiting for connect");
                try {
                    if (!latch.await(1000L, java.util.concurrent.TimeUnit.MILLISECONDS) && !isControlSocketChannelAvailable()) {
                        com.easy.logger.EasyLog.e(TAG, "control channel not ready");
                        return null;
                    }
                } catch (java.lang.InterruptedException e) {
                    com.easy.logger.EasyLog.e(TAG, "catch InterruptedException", e);
                    return null;
                }
            } else {
                com.easy.logger.EasyLog.e(TAG, "control channel not ready");
                return null;
            }
        }
        java.util.concurrent.Future<com.ucar.databus.proto.UCarProto.GetAppListResponse> future = this.mControlSocketChannel.request(com.ucar.protocol.UCarControlProtocol.createGetAppListRequestMessage(request), new com.ucar.protocol.channel.FutureCallback<com.ucar.databus.proto.UCarProto.GetAppListResponse>() { // from class: com.ucar.vehiclesdk.control.ControlManager.16
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.ucar.protocol.channel.FutureCallback
            public com.ucar.databus.proto.UCarProto.GetAppListResponse convertMessage(com.ucar.protocol.UCarMessage message) {
                return com.ucar.protocol.UCarControlProtocol.parseGetAppListResponseMessage(message);
            }

            @Override // com.ucar.protocol.channel.FutureCallback
            public void completed(com.ucar.databus.proto.UCarProto.GetAppListResponse response) {
                com.easy.logger.EasyLog.i(com.ucar.vehiclesdk.control.ControlManager.TAG, "GetAppList succeed");
            }

            @Override // com.ucar.protocol.channel.FutureCallback
            public void failed(java.lang.Exception cause) {
                com.easy.logger.EasyLog.i(com.ucar.vehiclesdk.control.ControlManager.TAG, "GetAppList failed: ", cause);
            }
        });
        try {
            result = future.get(3000L, java.util.concurrent.TimeUnit.MILLISECONDS);
        } catch (java.lang.InterruptedException | java.util.concurrent.ExecutionException e2) {
            com.easy.logger.EasyLog.e(TAG, "send GetAppListRequest exception:", e2);
        } catch (java.util.concurrent.TimeoutException e3) {
            com.easy.logger.EasyLog.e(TAG, "get AppListRequest ack time out");
        }
        java.util.ArrayList<com.ucar.vehiclesdk.UCarCommon.AppGeneralInfo> appGeneralInfoList = null;
        if (result != null && result.getTotal() > 0 && result.getTotal() == result.getAppInfoCount()) {
            appGeneralInfoList = new java.util.ArrayList<>(result.getTotal());
            for (int i = 0; i < result.getTotal(); i++) {
                com.ucar.databus.proto.UCarProto.AppGeneralInfoMessage message = result.getAppInfo(i);
                if (message.getCategoryValue() < com.ucar.vehiclesdk.UCarCommon.AppCategory.values().length) {
                    com.ucar.vehiclesdk.UCarCommon.AppGeneralInfo appGeneralInfo = new com.ucar.vehiclesdk.UCarCommon.AppGeneralInfo(message.getId(), message.getLabel(), com.ucar.vehiclesdk.UCarCommon.AppCategory.values()[message.getCategoryValue()]);
                    appGeneralInfoList.add(appGeneralInfo);
                }
            }
        }
        return appGeneralInfoList;
    }

    public java.util.ArrayList<com.ucar.vehiclesdk.UCarCommon.AppDetailInfo> getAppDetailInfo(java.util.List<java.lang.Integer> appIds) {
        com.ucar.databus.proto.UCarProto.GetAppDetailInfoRequest request;
        com.ucar.databus.proto.UCarProto.GetAppDetailInfoResponse result = null;
        if (!appIds.contains(1)) {
            request = com.ucar.databus.proto.UCarProto.GetAppDetailInfoRequest.newBuilder().addAllId(appIds).addId(1).build();
        } else {
            request = com.ucar.databus.proto.UCarProto.GetAppDetailInfoRequest.newBuilder().addAllId(appIds).build();
        }
        if (isControlSocketChannelAvailable()) {
            java.util.concurrent.Future<com.ucar.databus.proto.UCarProto.GetAppDetailInfoResponse> future = this.mControlSocketChannel.request(com.ucar.protocol.UCarControlProtocol.createGetAppDetailInfoRequestMessage(request), new com.ucar.protocol.channel.FutureCallback<com.ucar.databus.proto.UCarProto.GetAppDetailInfoResponse>() { // from class: com.ucar.vehiclesdk.control.ControlManager.17
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.ucar.protocol.channel.FutureCallback
                public com.ucar.databus.proto.UCarProto.GetAppDetailInfoResponse convertMessage(com.ucar.protocol.UCarMessage message) {
                    return com.ucar.protocol.UCarControlProtocol.parseGetAppDetailInfoResponseMessage(message);
                }

                @Override // com.ucar.protocol.channel.FutureCallback
                public void completed(com.ucar.databus.proto.UCarProto.GetAppDetailInfoResponse response) {
                    com.easy.logger.EasyLog.i(com.ucar.vehiclesdk.control.ControlManager.TAG, "getAppDetailInfo succeed");
                }

                @Override // com.ucar.protocol.channel.FutureCallback
                public void failed(java.lang.Exception cause) {
                    com.easy.logger.EasyLog.i(com.ucar.vehiclesdk.control.ControlManager.TAG, "getAppDetailInfo failed: ", cause);
                }
            });
            try {
                result = future.get(3000L, java.util.concurrent.TimeUnit.MILLISECONDS);
            } catch (java.lang.InterruptedException | java.util.concurrent.ExecutionException e) {
                com.easy.logger.EasyLog.e(TAG, "send GetAppDetailInfoRequest exception:", e);
            } catch (java.util.concurrent.TimeoutException e2) {
                com.easy.logger.EasyLog.e(TAG, "get AppDetailInfo ack time out");
            }
        } else {
            com.easy.logger.EasyLog.e(TAG, "control channel not ready");
        }
        java.util.ArrayList<com.ucar.vehiclesdk.UCarCommon.AppDetailInfo> appDetailInfoList = null;
        if (result != null && result.getTotal() > 0 && result.getTotal() == result.getAppDetailInfoCount()) {
            appDetailInfoList = new java.util.ArrayList<>(result.getTotal());
            for (int i = 0; i < result.getTotal(); i++) {
                com.ucar.databus.proto.UCarProto.AppDetailInfoMessage message = result.getAppDetailInfo(i);
                if (message.getCategoryValue() < com.ucar.vehiclesdk.UCarCommon.AppCategory.values().length) {
                    if (message.getId() == 1) {
                        com.ucar.vehiclesdk.control.ControlManager.IPhoneCmdListener iPhoneCmdListener = this.mPhoneCmdListener;
                        if (iPhoneCmdListener != null) {
                            iPhoneCmdListener.onProductIconReceived(message.getIcon().toByteArray(), message.getLabel());
                        }
                    } else {
                        com.ucar.vehiclesdk.UCarCommon.AppGeneralInfo appGeneralInfo = new com.ucar.vehiclesdk.UCarCommon.AppGeneralInfo(message.getId(), message.getLabel(), com.ucar.vehiclesdk.UCarCommon.AppCategory.values()[message.getCategoryValue()]);
                        com.ucar.vehiclesdk.UCarCommon.AppDetailInfo appDetailInfo = new com.ucar.vehiclesdk.UCarCommon.AppDetailInfo(appGeneralInfo, message.getPackageName(), message.getIcon().toByteArray());
                        appDetailInfoList.add(appDetailInfo);
                    }
                }
            }
        }
        return appDetailInfoList;
    }

    public boolean invokeApp(int appId, com.ucar.databus.proto.UCarProto.AppInvokeCategory category, int displayMode) {
        com.ucar.databus.proto.UCarProto.InvokeApp action = com.ucar.databus.proto.UCarProto.InvokeApp.newBuilder().setId(appId).setInvokeState(category).setDisplayMode(displayMode).build();
        if (isControlSocketChannelAvailable()) {
            java.util.concurrent.Future<java.lang.Boolean> future = this.mControlSocketChannel.send(com.ucar.protocol.UCarControlProtocol.createInvokeAppMessage(action), new com.ucar.protocol.channel.SendFutureCallback() { // from class: com.ucar.vehiclesdk.control.ControlManager.18
                @Override // com.ucar.protocol.channel.FutureCallback
                public void failed(java.lang.Exception cause) {
                    com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.control.ControlManager.TAG, "failed to send InvokeApp", cause);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.ucar.protocol.channel.SendFutureCallback, com.ucar.protocol.channel.FutureCallback
                public void completed(java.lang.Boolean res) {
                    com.easy.logger.EasyLog.i(com.ucar.vehiclesdk.control.ControlManager.TAG, "send InvokeApp succeed");
                }
            }, true, 500L);
            try {
                boolean result = future.get(500L, java.util.concurrent.TimeUnit.MILLISECONDS).booleanValue();
                return result;
            } catch (java.lang.InterruptedException | java.util.concurrent.ExecutionException e) {
                com.easy.logger.EasyLog.e(TAG, "send InvokeApp exception:", e);
                return false;
            } catch (java.util.concurrent.TimeoutException e2) {
                com.easy.logger.EasyLog.e(TAG, "send InvokeApp get ack time out");
                return false;
            }
        }
        com.easy.logger.EasyLog.e(TAG, "control channel not ready");
        return false;
    }

    public boolean invokeApp(int appId, com.ucar.databus.proto.UCarProto.AppInvokeCategory category) {
        return invokeApp(appId, category, -1);
    }

    public boolean updateAppDisplayMode(int appId, int displayMode) {
        return invokeApp(appId, com.ucar.databus.proto.UCarProto.AppInvokeCategory.UPDATE, displayMode);
    }

    public boolean sendCallPickUp() {
        com.ucar.databus.proto.UCarProto.PickUpCall action = com.ucar.databus.proto.UCarProto.PickUpCall.newBuilder().setTimestamp(getTimeStamp()).build();
        if (isControlSocketChannelAvailable()) {
            java.util.concurrent.Future<java.lang.Boolean> future = this.mControlSocketChannel.send(com.ucar.protocol.UCarControlProtocol.createPickUpCallMessage(action), new com.ucar.protocol.channel.SendFutureCallback() { // from class: com.ucar.vehiclesdk.control.ControlManager.19
                @Override // com.ucar.protocol.channel.FutureCallback
                public void failed(java.lang.Exception cause) {
                    com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.control.ControlManager.TAG, "failed to send CallPickUp", cause);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.ucar.protocol.channel.SendFutureCallback, com.ucar.protocol.channel.FutureCallback
                public void completed(java.lang.Boolean res) {
                    com.easy.logger.EasyLog.i(com.ucar.vehiclesdk.control.ControlManager.TAG, "send CallPickUp succeed");
                }
            }, true, 500L);
            try {
                boolean result = future.get(500L, java.util.concurrent.TimeUnit.MILLISECONDS).booleanValue();
                return result;
            } catch (java.lang.InterruptedException | java.util.concurrent.ExecutionException e) {
                com.easy.logger.EasyLog.e(TAG, "send CallPickUp exception:", e);
                return false;
            } catch (java.util.concurrent.TimeoutException e2) {
                com.easy.logger.EasyLog.e(TAG, "send CallPickUp get ack time out");
                return false;
            }
        }
        com.easy.logger.EasyLog.e(TAG, "control channel not ready");
        return false;
    }

    private static com.ucar.vehiclesdk.UCarCommon.CallState parseCallStateFromProto(int state) {
        if (state == 1) {
            return com.ucar.vehiclesdk.UCarCommon.CallState.IDLE;
        }
        if (state == 2) {
            return com.ucar.vehiclesdk.UCarCommon.CallState.INCOMING;
        }
        if (state == 3) {
            return com.ucar.vehiclesdk.UCarCommon.CallState.ACTIVE;
        }
        if (state == 4) {
            return com.ucar.vehiclesdk.UCarCommon.CallState.INCOMING;
        }
        if (state == 5) {
            return com.ucar.vehiclesdk.UCarCommon.CallState.DIALING;
        }
        if (state == 6) {
            return com.ucar.vehiclesdk.UCarCommon.CallState.ALERTING;
        }
        if (state == 7) {
            return com.ucar.vehiclesdk.UCarCommon.CallState.ACTIVE;
        }
        if (state == 8) {
            return com.ucar.vehiclesdk.UCarCommon.CallState.HOLDING;
        }
        return com.ucar.vehiclesdk.UCarCommon.CallState.UNKNOWN_STATE;
    }

    private void tryMockCallInfoIfNeeded(com.ucar.vehiclesdk.UCarCommon.CallState state) {
        if (com.ucar.protocol.ProtocolParser.getMajorVersion(this.mProtocolVersion) <= 1 && com.ucar.protocol.ProtocolParser.getMinorVersion(this.mProtocolVersion) < 5) {
            com.ucar.vehiclesdk.UCarCommon.CallState callState = this.mLastCallState;
            if (callState == null || callState != state) {
                this.mLastCallState = state;
                if (this.mPhoneCmdListener != null) {
                    com.ucar.vehiclesdk.UCarCommon.CallInfo info = new com.ucar.vehiclesdk.UCarCommon.CallInfo(state, com.share.connect.ShareLinkService.ACTION_INIT_SERVICE, com.share.connect.ShareLinkService.ACTION_INIT_SERVICE, this.mPhoneStateInfo.isVoipCall(), 0, (this.mIsOnForeground || state == com.ucar.vehiclesdk.UCarCommon.CallState.UNKNOWN_STATE || state == com.ucar.vehiclesdk.UCarCommon.CallState.IDLE) ? false : true, 0);
                    this.mPhoneCmdListener.onCallInfoReceived(info);
                }
            }
        }
    }

    private void checkAndInitWorkerThread() {
        if (!this.mIsWorkerThreadStarted) {
            com.easy.logger.EasyLog.d(TAG, "start worker thread");
            android.os.HandlerThread handlerThread = new android.os.HandlerThread("ControlManager_WorkerThread");
            this.mWorkerThread = handlerThread;
            handlerThread.start();
            android.os.Looper looper = this.mWorkerThread.getLooper();
            if (looper == null) {
                com.easy.logger.EasyLog.e(TAG, "failed to get valid worker thread looper!");
                this.mWorkerHandler = null;
                this.mIsWorkerThreadStarted = false;
            } else {
                this.mWorkerHandler = new android.os.Handler(looper);
                this.mIsWorkerThreadStarted = true;
            }
        }
    }
}
