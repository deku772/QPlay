package com.ucar.vehiclesdk.cast;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class CastManager {
    private static final java.lang.String TAG = "CastManager";
    private static final java.lang.String kWhatAudioLatency = "kWhatAudioLatency";
    com.ucar.vehiclesdk.cast.CastListener mCastListener;
    private com.ucar.vehiclesdk.MDevice mDevice;
    private int mDisplayFps;
    private boolean mFlagWfdPerf;
    boolean mIsUibcEncryption;
    private java.lang.String mMimeType;
    com.ucar.vehiclesdk.audio.UCarAudioManager mUCarAudioManager;
    private com.ucar.vehiclesdk.player.VideoPlayerV2 mVideoPlayer;
    private final com.ucar.vehiclesdk.player.VideoQueueManager mVideoQueueManager;
    int mVideoSourceHeight;
    int mVideoSourceWidth;
    com.ucarsink.sink.natives.SinkNative.WfdListener mWfdListener;
    java.lang.String mWfdSessionId;

    public CastManager(com.ucar.vehiclesdk.audio.UCarAudioManager UCarAudioManager, com.ucar.vehiclesdk.MDevice device, com.ucar.vehiclesdk.cast.CastListener listener) {
        this.mVideoQueueManager = new com.ucar.vehiclesdk.player.VideoQueueManager();
        this.mWfdListener = new com.ucarsink.sink.natives.SinkNative.WfdListener() { // from class: com.ucar.vehiclesdk.cast.CastManager.1
            @Override // com.ucarsink.sink.natives.SinkNative.WfdListener
            public void onAudioDataReceived(java.lang.String deviceId, com.ucar.vehiclesdk.UCarCommon.AudioType type, int size, byte[] data) {
                if (com.ucar.vehiclesdk.cast.CastManager.this.mUCarAudioManager != null) {
                    com.ucar.vehiclesdk.cast.CastManager.this.mUCarAudioManager.handleAudioDataReceived(type, size, data);
                }
            }

            @Override // com.ucarsink.sink.natives.SinkNative.WfdListener
            public void onVideoDataReceived(java.lang.String deviceId, com.ucar.vehiclesdk.UCarCommon.VideoType type, int size, byte[] data, long presentationTimeUs) {
                com.ucar.vehiclesdk.cast.CastManager.this.mVideoQueueManager.putData(java.nio.ByteBuffer.wrap(data, 0, size), presentationTimeUs);
            }

            @Override // com.ucarsink.sink.natives.SinkNative.WfdListener
            public void onCastAudioInitialized(java.lang.String deviceId, java.lang.String mimeType, int sampleRate, int channelCount) {
                int channelConfig = channelCount == 1 ? 16 : 12;
                com.ucar.vehiclesdk.UCarCommon.AudioFormat audioFormat = new com.ucar.vehiclesdk.UCarCommon.AudioFormat(mimeType, 2, sampleRate, channelConfig);
                if (com.ucar.vehiclesdk.cast.CastManager.this.mCastListener != null) {
                    com.ucar.vehiclesdk.cast.CastManager.this.mCastListener.onWfdAudioInitialized(audioFormat);
                }
            }

            @Override // com.ucarsink.sink.natives.SinkNative.WfdListener
            public void onCastVideoInitialized(java.lang.String deviceId, java.lang.String mimeType, int width, int height) {
                com.ucar.vehiclesdk.cast.CastManager.this.mVideoSourceWidth = width;
                com.ucar.vehiclesdk.cast.CastManager.this.mVideoSourceHeight = height;
                com.ucar.vehiclesdk.cast.CastManager.this.mMimeType = mimeType;
                com.ucar.vehiclesdk.cast.CastManager.this.mVideoQueueManager.setMimeType(mimeType);
                if (com.ucar.vehiclesdk.cast.CastManager.this.mCastListener != null) {
                    com.ucar.vehiclesdk.cast.CastManager.this.mCastListener.onWfdSinkReady(com.ucar.vehiclesdk.cast.CastManager.this.mWfdSessionId, width, height, com.ucar.vehiclesdk.cast.CastManager.this.mIsUibcEncryption);
                }
            }

            @Override // com.ucarsink.sink.natives.SinkNative.WfdListener
            public void onWfdSinkStarted(java.lang.String sessionId) {
                com.ucar.vehiclesdk.cast.CastManager.this.mWfdSessionId = sessionId;
            }

            @Override // com.ucarsink.sink.natives.SinkNative.WfdListener
            public void onUibcEncryptionConfigured(java.lang.String sessionId, boolean enabled) {
                com.ucar.vehiclesdk.cast.CastManager.this.mWfdSessionId = sessionId;
                com.ucar.vehiclesdk.cast.CastManager.this.mIsUibcEncryption = enabled;
            }

            @Override // com.ucarsink.sink.natives.SinkNative.WfdListener
            public void onWfdSinkStopped(java.lang.String sessionId) {
                if (com.ucar.vehiclesdk.cast.CastManager.this.mCastListener != null) {
                    com.ucar.vehiclesdk.cast.CastManager.this.mCastListener.onWfdSinkStopped(sessionId);
                }
            }
        };
        this.mDevice = device;
        this.mUCarAudioManager = UCarAudioManager;
        this.mCastListener = listener;
    }

    public CastManager(com.ucar.vehiclesdk.audio.UCarAudioManager UCarAudioManager, com.ucar.vehiclesdk.cast.CastListener listener) {
        this(UCarAudioManager, null, listener);
    }

    public void setDevice(com.ucar.vehiclesdk.MDevice mDevice) {
        this.mDevice = mDevice;
    }

    public void startWfdServer(int width, int height, int dpi, int fps, boolean isSupportHevc, boolean isSupportFusion, boolean isSupportAvRawPacket) {
        com.ucar.vehiclesdk.MDevice mDevice = this.mDevice;
        if (mDevice != null && !android.text.TextUtils.isEmpty(mDevice.getAddress())) {
            this.mDisplayFps = fps;
            com.ucarsink.sink.natives.SinkNative.registerWfdListener(this.mWfdListener);
            com.ucarsink.sink.natives.SinkNative.start(this.mDevice.getAddress(), this.mDevice.getPort(), width, height, dpi, fps, isSupportHevc, isSupportFusion, isSupportAvRawPacket);
            return;
        }
        com.easy.logger.EasyLog.e(TAG, "MDevice is null, can not cast");
    }

    public void stopWfdServer() {
        com.easy.logger.EasyLog.i(TAG, "stop Cast");
        pauseCast();
        stopCast();
        com.ucarsink.sink.natives.SinkNative.stop(this.mWfdSessionId);
        com.ucarsink.sink.natives.SinkNative.unregisterCastListener();
        this.mWfdSessionId = null;
    }

    private synchronized void stopCast() {
        com.ucar.vehiclesdk.player.VideoPlayerV2 videoPlayerV2 = this.mVideoPlayer;
        if (videoPlayerV2 != null) {
            videoPlayerV2.release();
            this.mVideoPlayer = null;
        }
    }

    public synchronized boolean startCast(android.view.Surface surface, int width, int height, boolean isSupportLowLatencyDecodingMode, long lastShownTime, com.ucar.vehiclesdk.IAppSurfaceStateListener listener) {
        try {
            com.ucar.vehiclesdk.player.VideoPlayerV2 videoPlayerV2 = this.mVideoPlayer;
            if (videoPlayerV2 == null) {
                this.mVideoPlayer = new com.ucar.vehiclesdk.player.VideoPlayerV2(this.mVideoQueueManager, this.mDisplayFps, this.mMimeType);
            } else if (videoPlayerV2.hasError()) {
                this.mVideoPlayer.release();
                this.mVideoPlayer = new com.ucar.vehiclesdk.player.VideoPlayerV2(this.mVideoQueueManager, this.mDisplayFps, this.mMimeType);
            }
            this.mVideoPlayer.setFlagWfdPerf(this.mFlagWfdPerf);
            this.mVideoPlayer.init(surface, width, height, isSupportLowLatencyDecodingMode, lastShownTime, listener);
            if (!this.mVideoPlayer.isStart()) {
                this.mVideoPlayer.start();
            }
            this.mVideoPlayer.enableRender(true);
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "start cast exception", e);
            return false;
        }
        return true;
    }

    public synchronized void pauseCast() {
        com.ucar.vehiclesdk.player.VideoPlayerV2 videoPlayerV2 = this.mVideoPlayer;
        if (videoPlayerV2 != null && videoPlayerV2.isConfigured()) {
            this.mVideoPlayer.pause();
            this.mVideoPlayer.enableRender(false);
        }
    }

    public void clearQueue() {
        this.mVideoQueueManager.clearData();
    }

    public void pauseWfd(java.lang.String session) {
        com.ucarsink.sink.natives.SinkNative.pause(session);
    }

    public void resumeWfd(java.lang.String session) {
        com.ucarsink.sink.natives.SinkNative.resume(session);
    }

    public void release() {
        com.ucarsink.sink.natives.SinkNative.unregisterCastListener();
    }

    public void notifyAudioLatencyChanged(int latency) {
        java.util.HashMap<java.lang.String, java.lang.String> parameters = new java.util.HashMap<>();
        parameters.put(kWhatAudioLatency, java.lang.String.valueOf(latency));
        com.ucarsink.sink.natives.SinkNative.setParameter(this.mWfdSessionId, parameters);
    }

    public void setFlagWfdPerf(boolean bNeedDump) {
        com.easy.logger.EasyLog.d(TAG, "bNeedDump:" + bNeedDump);
        this.mFlagWfdPerf = bNeedDump;
    }
}
