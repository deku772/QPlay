package com.ucar.vehiclesdk.audio;

@com.android.tools.r8.annotations.SynthesizedClassMap({com.ucar.vehiclesdk.audio.$$Lambda$UCarAudioManager$on2vzfykO1ed1r9IyIhthh_gq0Y.class, com.ucar.vehiclesdk.audio.$$Lambda$UCarAudioManager$urcoXhGRx45BmpwWzr_4NHQoACg.class})
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class UCarAudioManager {
    private static final java.lang.String TAG = "UCarAudioManager";
    private com.share.connect.channel.ConnectChannel mAudioChannel;
    private com.ucar.vehiclesdk.player.AudioPlayerMgr mAudioPlayerMgr;
    private com.ucar.vehiclesdk.ICarAudioRecorderListener mAudioRecordListener;
    private java.util.concurrent.Future<java.lang.Boolean> mStartFuture;
    private boolean mSupportStereoRecord;
    private boolean mIsConnected = false;
    private com.ucar.vehiclesdk.recorder.CarAudioRecorder mCarAudioRecorder = null;

    public interface IUCarAudioListener {
        void onAudioFocusChanged(com.ucar.vehiclesdk.UCarCommon.AudioType audioType, int i);
    }

    public UCarAudioManager(android.content.Context applicationContext, boolean supportStereoRecord, com.ucar.vehiclesdk.audio.UCarAudioManager.IUCarAudioListener listener) {
        this.mSupportStereoRecord = supportStereoRecord;
        com.share.connect.channel.ConnectChannel connectChannel = new com.share.connect.channel.ConnectChannel(com.ucar.protocol.channel.ChannelType.MEDIA, false, true) { // from class: com.ucar.vehiclesdk.audio.UCarAudioManager.1
            @Override // com.ucar.protocol.channel.socket.SocketChannel, com.ucar.protocol.channel.UCarChannel
            public void onMessage(com.ucar.protocol.UCarMessage message) {
                super.onMessage(message);
                if (message != null && com.ucar.protocol.UCarRawProtocol.isAudioMessage(message)) {
                    com.ucar.databus.proto.UCarProto.AudioType type = com.ucar.protocol.UCarRawProtocol.parseAudioType(message);
                    com.ucar.vehiclesdk.UCarCommon.AudioType audioType = com.ucar.vehiclesdk.UCarCommon.AudioType.fromInt(type.getNumber());
                    byte[] data = com.ucar.protocol.UCarRawProtocol.parseAudioMessage(message);
                    com.ucar.vehiclesdk.audio.UCarAudioManager.this.handleAudioDataReceived(audioType, data.length, data);
                }
            }

            @Override // com.ucar.protocol.channel.socket.SocketChannel, com.ucar.protocol.channel.UCarChannel
            public void onConnect() {
                com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.audio.UCarAudioManager.TAG, "audio channel ready.");
                com.ucar.vehiclesdk.audio.UCarAudioManager.this.mIsConnected = true;
            }

            @Override // com.ucar.protocol.channel.socket.SocketChannel, com.ucar.protocol.channel.UCarChannel
            public void onDisconnect(boolean client) {
                com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.audio.UCarAudioManager.TAG, "audio channel closed.");
                com.ucar.vehiclesdk.audio.UCarAudioManager.this.mIsConnected = false;
            }
        };
        this.mAudioChannel = connectChannel;
        connectChannel.useMessagePool(true);
        this.mAudioPlayerMgr = new com.ucar.vehiclesdk.player.AudioPlayerMgr(applicationContext, listener);
    }

    public void handleAudioStateChanged(com.ucar.vehiclesdk.UCarCommon.AudioType type, com.ucar.vehiclesdk.UCarCommon.AudioFormat format, com.ucar.vehiclesdk.audio.UCarAudioManager.PlayerState state, com.ucar.vehiclesdk.UCarCommon.AudioAttributes audioAttributes) {
        com.easy.logger.EasyLog.d(TAG, "handleAudioStateChanged, type: " + type + ", format: " + format + ", state: " + state + ", attributes: " + audioAttributes);
        this.mAudioPlayerMgr.managePlayer(type, format, state, audioAttributes);
    }

    public void handleAudioDataReceived(com.ucar.vehiclesdk.UCarCommon.AudioType type, int size, byte[] data) {
        this.mAudioPlayerMgr.write(type, java.nio.ByteBuffer.wrap(data, 0, size));
    }

    public void handleUpdateAudioControl(com.ucar.vehiclesdk.audio.UCarAudioManager.AudioPlayerControl controlData) {
        if (controlData != null) {
            this.mAudioPlayerMgr.updateAudioPlayerControlData(controlData);
        }
    }

    public void registerAudioRecorderListener(com.ucar.vehiclesdk.ICarAudioRecorderListener listener) {
        this.mAudioRecordListener = listener;
    }

    public void unregisterAudioRecorderListener(com.ucar.vehiclesdk.ICarAudioRecorderListener listener) {
        this.mAudioRecordListener = null;
    }

    public void allowGainAudioFocus() {
        this.mAudioPlayerMgr.allowGainAudioFocus();
    }

    public void allowSetCallMode(boolean isAllow) {
        this.mAudioPlayerMgr.allowSetCallMode(isAllow);
    }

    public boolean abandonAudioFocus() {
        return this.mAudioPlayerMgr.abandonAudioFocus();
    }

    public void updatePhoneManufacturers(java.lang.String manufacturers) {
        this.mAudioPlayerMgr.updatePhoneManufacturers(manufacturers);
    }

    public void handleMicRecordRequest(com.ucar.vehiclesdk.UCarCommon.AudioFormat format, boolean isTurnOn, boolean isCallActive, boolean isUseCustomAudioRecord) {
        com.easy.logger.EasyLog.i(TAG, "onMicRecordRequest, isTurnOn: " + isTurnOn);
        if (isTurnOn) {
            if (isUseCustomAudioRecord) {
                this.mAudioRecordListener.onStartRecorder(format, isCallActive);
                return;
            } else {
                startAudioRecord(format, isCallActive);
                return;
            }
        }
        if (isUseCustomAudioRecord) {
            this.mAudioRecordListener.onStopRecorder();
        } else {
            stopAudioRecord();
        }
    }

    public boolean sendMicRecordData(int size, short[] data, long timeStamp) {
        if (!isChannelReady()) {
            com.easy.logger.EasyLog.e(TAG, "sendMicRecordData, Channel not ready");
            return false;
        }
        int dataLength = size * 2;
        byte[] tempArray = com.ucar.protocol.MemUtil.tempArray(dataLength);
        java.nio.ByteBuffer.wrap(tempArray).order(java.nio.ByteOrder.LITTLE_ENDIAN).asShortBuffer().put(data);
        com.ucar.protocol.UCarMessage message = com.ucar.protocol.UCarRawProtocol.obtainAudioMessage(java.nio.ByteBuffer.wrap(tempArray, 0, dataLength), com.ucar.databus.proto.UCarProto.AudioType.STREAM_MICROPHONE);
        this.mAudioChannel.send(message, new com.ucar.protocol.channel.SendFutureCallback() { // from class: com.ucar.vehiclesdk.audio.-$$Lambda$UCarAudioManager$on2vzfykO1ed1r9IyIhthh_gq0Y
            @Override // com.ucar.protocol.channel.FutureCallback
            public final void failed(java.lang.Exception exc) {
                com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.audio.UCarAudioManager.TAG, "Send mic record data error", exc);
            }
        });
        return true;
    }

    public void start(java.lang.String address) {
        com.easy.logger.EasyLog.d(TAG, "start, address: " + address);
        try {
            this.mStartFuture = this.mAudioChannel.start(0, address);
        } catch (java.io.IOException e) {
            com.easy.logger.EasyLog.e(TAG, "start audio channel error.", e);
        }
    }

    public void stop() {
        com.easy.logger.EasyLog.d(TAG, "stop");
        try {
            clearAudioResources();
            this.mAudioChannel.closeQuietly();
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "stop audio channel error: " + e);
        }
    }

    private boolean isChannelReady() throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
        java.util.concurrent.Future<java.lang.Boolean> future;
        if (!this.mIsConnected && (future = this.mStartFuture) != null) {
            try {
                future.get();
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(TAG, "wait start audio channel error.", e);
            }
        }
        return this.mAudioChannel.isConnected();
    }

    public void startAudioRecord(com.ucar.vehiclesdk.UCarCommon.AudioFormat format, boolean isCallActive) {
        com.easy.logger.EasyLog.d(TAG, "startAudioRecord");
        com.ucar.vehiclesdk.recorder.CarAudioRecorder carAudioRecorder = this.mCarAudioRecorder;
        if (carAudioRecorder != null) {
            carAudioRecorder.stopRecording();
            this.mCarAudioRecorder = null;
        }
        com.ucar.vehiclesdk.recorder.AudioConfig config = com.ucar.vehiclesdk.recorder.AudioConfig.getCarConfig(format);
        if (isCallActive) {
            config.setSource(7);
        }
        com.ucar.vehiclesdk.recorder.CarAudioRecorder.Callback callback = new com.ucar.vehiclesdk.recorder.CarAudioRecorder.Callback() { // from class: com.ucar.vehiclesdk.audio.-$$Lambda$UCarAudioManager$urcoXhGRx45BmpwWzr_4NHQoACg
            @Override // com.ucar.vehiclesdk.recorder.CarAudioRecorder.Callback
            public final void onCarCallDataCallback(short[] sArr, int i) {
                com.ucar.vehiclesdk.audio.UCarAudioManager.lambda$startAudioRecord$1(sArr, i);
            }
        };
        com.ucar.vehiclesdk.recorder.CarAudioRecorder carAudioRecorder2 = new com.ucar.vehiclesdk.recorder.CarAudioRecorder(config, this.mSupportStereoRecord, callback);
        this.mCarAudioRecorder = carAudioRecorder2;
        carAudioRecorder2.startRecording();
    }

    static /* synthetic */ void lambda$startAudioRecord$1(short[] data, int dataLen) {
        com.easy.logger.EasyLog.i(TAG, "onCarAudioRtpDataCallback, bodyLen: " + dataLen);
        com.ucar.vehiclesdk.UCarAdapter.getInstance().sendMicRecordData(dataLen, data, 0L);
    }

    public void stopAudioRecord() {
        com.easy.logger.EasyLog.d(TAG, "stopAudioRecord");
        com.ucar.vehiclesdk.recorder.CarAudioRecorder carAudioRecorder = this.mCarAudioRecorder;
        if (carAudioRecorder != null) {
            carAudioRecorder.stopRecording();
            this.mCarAudioRecorder = null;
        }
    }

    private void clearAudioResources() {
        com.easy.logger.EasyLog.d(TAG, "clearAudioResources");
        stopAudioRecord();
        stopAndClearAudioPlayers();
    }

    private void stopAndClearAudioPlayers() {
        com.easy.logger.EasyLog.d(TAG, "stopAndClearAudioPlayers");
        this.mAudioPlayerMgr.stopAndClearAudioPlayers();
    }

    public enum PlayerState {
        START_PLAYER(0),
        STOP_PLAYER(1),
        PAUSE_PLAYER(2),
        RESUME_PLAYER(3);

        private static com.ucar.vehiclesdk.audio.UCarAudioManager.PlayerState[] values = null;
        private final int mValue;

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(java.lang.Object obj) {
            return super.compareTo((com.ucar.vehiclesdk.audio.UCarAudioManager.PlayerState) obj);
        }

        PlayerState(int value) {
            this.mValue = value;
        }

        public int getValue() {
            return this.mValue;
        }

        public static com.ucar.vehiclesdk.audio.UCarAudioManager.PlayerState fromInt(int value) {
            if (values == null) {
                values = values();
            }
            int i = 0;
            while (true) {
                com.ucar.vehiclesdk.audio.UCarAudioManager.PlayerState[] playerStateArr = values;
                if (i < playerStateArr.length) {
                    if (playerStateArr[i].mValue != value) {
                        i++;
                    } else {
                        return playerStateArr[i];
                    }
                } else {
                    return STOP_PLAYER;
                }
            }
        }
    }

    public static class AudioPlayerControl {
        public static final int MAX_ADJUST_BUFFERING_STEP_MS = 200;
        public static final int MAX_BUFFERING_LEN_MS = 600;
        public static final int MID_ADJUST_BUFFERING_STEP_MS = 100;
        public static final int MID_BUFFERING_LEN_MS = 300;
        public static final int MIN_ADJUST_BUFFERING_STEP_MS = 10;
        public static final int MIN_BUFFERING_LEN_MS = 100;
        private com.ucar.vehiclesdk.UCarCommon.AudioType mAudioType = com.ucar.vehiclesdk.UCarCommon.AudioType.STREAM_UNDEFINED;
        private int mBufferingCount = -1;
        private int mSpeedAdjustStep = -1;

        public com.ucar.vehiclesdk.UCarCommon.AudioType getAudioType() {
            return this.mAudioType;
        }

        public void setAudioType(com.ucar.vehiclesdk.UCarCommon.AudioType audioType) {
            this.mAudioType = audioType;
        }

        public int getBufferingCount() {
            return this.mBufferingCount;
        }

        public void setBufferingCount(int bufferingCount) {
            this.mBufferingCount = bufferingCount;
        }

        public int getSpeedAdjustStep() {
            return this.mSpeedAdjustStep;
        }

        public void setSpeedAdjustStep(int speedAdjustStep) {
            this.mSpeedAdjustStep = speedAdjustStep;
        }

        public java.lang.String toString() {
            return "AudioPlayerControl{mAudioType=" + this.mAudioType + ", mBufferingCount=" + this.mBufferingCount + ", mSpeedAdjustStep=" + this.mSpeedAdjustStep + '}';
        }
    }
}
