package com.ucar.vehiclesdk.player;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class VideoPlayerV2 {
    private static final float ACCELERATION_FRAME_STEP = 15.0f;
    private static final java.lang.String KEY_QCOM_DEC_LOW_LATENCY_ENABLE = "vendor.qti-ext-dec-low-latency.enable";
    private static final java.lang.String KEY_QCOM_DEC_PICTURE_ORDER_ENABLE = "vendor.qti-ext-dec-picture-order.enable";
    static final java.lang.String MIME_TYPE_AVC = "video/avc";
    static final java.lang.String MIME_TYPE_HEVC = "video/hevc";
    private static final long MODULO = 8589934592L;
    private static final java.lang.String TAG = "VideoPlayerV2";
    private static final int TIME_INTERNAL = 5;
    private android.media.MediaCodec mCodec;
    private int mCountFramerate;
    private int mCountFrames;
    private final int mDisplayFps;
    private int mDisplayHeight;
    private int mDisplayWidth;
    private android.view.Surface mDummySurface;
    private android.graphics.SurfaceTexture mDummyTexture;
    private int mFramesStatisticsCnt;
    private android.os.Handler mInputDataHandler;
    private android.os.HandlerThread mInputThread;
    private boolean mIsSurfaceAlReady;
    private long mLastReadyCountTime;
    private long mLastShownTime;
    private java.lang.String mMimeType;
    private long mStartSysTime;
    private com.ucar.vehiclesdk.IAppSurfaceStateListener mSurfaceListener;
    private com.ucar.vehiclesdk.player.VideoQueueManager mVideoQueueManager;
    private volatile boolean mIsConfigured = false;
    private volatile boolean mIsFirstLaunch = false;
    private volatile boolean mIsStarted = false;
    private volatile boolean mNeedRender = false;
    private volatile boolean mHasError = false;
    private long mCount = 0;
    private java.util.concurrent.ConcurrentHashMap<java.lang.Long, java.lang.Long> mHashMapOfDumpDecode = new java.util.concurrent.ConcurrentHashMap<>();
    private boolean mFlagWfdPerf = false;
    private int mTimeFrameEncode = 0;
    private int mNumFrameEncode = 0;

    static /* synthetic */ int access$1008(com.ucar.vehiclesdk.player.VideoPlayerV2 x0) {
        int i = x0.mCountFrames;
        x0.mCountFrames = i + 1;
        return i;
    }

    static /* synthetic */ long access$1708(com.ucar.vehiclesdk.player.VideoPlayerV2 x0) {
        long j = x0.mCount;
        x0.mCount = 1 + j;
        return j;
    }

    static /* synthetic */ int access$308(com.ucar.vehiclesdk.player.VideoPlayerV2 x0) {
        int i = x0.mNumFrameEncode;
        x0.mNumFrameEncode = i + 1;
        return i;
    }

    static /* synthetic */ int access$414(com.ucar.vehiclesdk.player.VideoPlayerV2 x0, long x1) {
        int i = (int) (x0.mTimeFrameEncode + x1);
        x0.mTimeFrameEncode = i;
        return i;
    }

    public VideoPlayerV2(com.ucar.vehiclesdk.player.VideoQueueManager queueManager, int fps, java.lang.String mimeType) {
        int i = com.ucar.vehiclesdk.audio.UCarAudioManager.AudioPlayerControl.MID_BUFFERING_LEN_MS;
        this.mFramesStatisticsCnt = com.ucar.vehiclesdk.audio.UCarAudioManager.AudioPlayerControl.MID_BUFFERING_LEN_MS;
        this.mCountFrames = 0;
        this.mStartSysTime = 0L;
        this.mCountFramerate = 0;
        this.mDisplayFps = fps;
        this.mFramesStatisticsCnt = fps > 0 ? fps * 10 : i;
        this.mVideoQueueManager = queueManager;
        android.os.HandlerThread handlerThread = new android.os.HandlerThread("VideoSinkInputThread");
        this.mInputThread = handlerThread;
        handlerThread.start();
        if (MIME_TYPE_AVC.equals(mimeType)) {
            this.mMimeType = MIME_TYPE_AVC;
        } else if (MIME_TYPE_HEVC.equals(mimeType)) {
            this.mMimeType = MIME_TYPE_HEVC;
        }
        android.os.Looper looper = this.mInputThread.getLooper();
        if (looper != null) {
            this.mInputDataHandler = new android.os.Handler(looper);
            try {
                com.easy.logger.EasyLog.d(TAG, "createDecoderByType " + mimeType);
                this.mCodec = android.media.MediaCodec.createDecoderByType(mimeType);
                return;
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(TAG, "createDecoderByType failed", e);
                return;
            }
        }
        throw new java.lang.RuntimeException("Failed to start wait input thread!");
    }

    private void createDummySurface() {
        if (this.mDummyTexture == null || this.mDummySurface == null) {
            destroyDummySurface();
            android.graphics.SurfaceTexture surfaceTexture = new android.graphics.SurfaceTexture(0);
            this.mDummyTexture = surfaceTexture;
            surfaceTexture.setDefaultBufferSize(this.mDisplayWidth, this.mDisplayHeight);
            this.mDummySurface = new android.view.Surface(this.mDummyTexture);
        }
    }

    private void destroyDummySurface() {
        android.graphics.SurfaceTexture surfaceTexture = this.mDummyTexture;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.release();
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(TAG, "dummy texture release failed", e);
            }
            this.mDummyTexture = null;
        }
        android.view.Surface surface = this.mDummySurface;
        if (surface != null) {
            try {
                surface.release();
            } catch (java.lang.Exception e2) {
                com.easy.logger.EasyLog.e(TAG, "dummy surface release failed", e2);
            }
            this.mDummySurface = null;
        }
    }

    public void enableRender(boolean render) {
        com.easy.logger.EasyLog.i(TAG, "enableRender " + render);
        this.mNeedRender = render;
    }

    public synchronized void init(android.view.Surface surface, int width, int height, boolean isSupportLowLatencyDecodingMode, long lastShownTime, com.ucar.vehiclesdk.IAppSurfaceStateListener listener) throws java.lang.IllegalStateException, java.lang.IllegalArgumentException {
        if (surface == null || width <= 0 || height <= 0) {
            com.easy.logger.EasyLog.e(TAG, "failed to init");
            return;
        }
        if (!this.mIsConfigured) {
            com.easy.logger.EasyLog.d(TAG, "init, configureDecoder");
            android.media.MediaFormat mediaFormat = android.media.MediaFormat.createVideoFormat(this.mMimeType, width, height);
            if (isSupportLowLatencyDecodingMode) {
                if (com.ucar.vehiclesdk.util.PlatformUtil.isQCOMPlatform()) {
                    mediaFormat.setInteger(KEY_QCOM_DEC_LOW_LATENCY_ENABLE, 1);
                    mediaFormat.setInteger(KEY_QCOM_DEC_PICTURE_ORDER_ENABLE, 1);
                } else if (android.os.Build.VERSION.SDK_INT >= 30) {
                    mediaFormat.setInteger("low-latency", 1);
                }
            }
            try {
                this.mCodec.configure(mediaFormat, surface, (android.media.MediaCrypto) null, 0);
                android.os.Bundle codecParameters = new android.os.Bundle();
                codecParameters.putFloat("operating-rate", this.mDisplayFps + ACCELERATION_FRAME_STEP);
                this.mCodec.setParameters(codecParameters);
                this.mIsConfigured = true;
                this.mIsFirstLaunch = true;
                this.mVideoQueueManager.clearDataIfNeeded();
            } catch (java.lang.IllegalArgumentException | java.lang.IllegalStateException e) {
                com.easy.logger.EasyLog.e(TAG, "codec configured failed", e);
            }
            this.mDisplayWidth = width;
            this.mDisplayHeight = height;
            this.mLastShownTime = lastShownTime;
            this.mLastReadyCountTime = -1L;
            this.mIsSurfaceAlReady = false;
            this.mSurfaceListener = listener;
            com.easy.logger.EasyLog.d(TAG, "init done");
        }
        com.easy.logger.EasyLog.i(TAG, "init, mHasConfigured is true, reset output surface");
        try {
            this.mCodec.setOutputSurface(surface);
        } catch (java.lang.IllegalStateException e2) {
            com.easy.logger.EasyLog.e(TAG, "init: setOutputSurface failed", e2);
            this.mHasError = true;
        }
        this.mDisplayWidth = width;
        this.mDisplayHeight = height;
        this.mLastShownTime = lastShownTime;
        this.mLastReadyCountTime = -1L;
        this.mIsSurfaceAlReady = false;
        this.mSurfaceListener = listener;
        com.easy.logger.EasyLog.d(TAG, "init done");
    }

    public synchronized void pause() {
        com.easy.logger.EasyLog.d(TAG, "pause");
        createDummySurface();
        try {
            this.mCodec.setOutputSurface(this.mDummySurface);
        } catch (java.lang.IllegalStateException e) {
            com.easy.logger.EasyLog.e(TAG, "pause: setOutputSurface failed", e);
            this.mHasError = true;
        }
    }

    public synchronized void start() {
        com.easy.logger.EasyLog.d(TAG, "startCodec");
        if (!this.mIsStarted) {
            this.mCodec.setCallback(new com.ucar.vehiclesdk.player.VideoPlayerV2.AnonymousClass1());
            this.mCodec.start();
            this.mIsStarted = true;
        }
    }

    @com.android.tools.r8.annotations.SynthesizedClassMap({com.ucar.vehiclesdk.player.$$Lambda$VideoPlayerV2$1$F38Wos1i1CDniuQtJo76BBMpTVk.class})
    /* renamed from: com.ucar.vehiclesdk.player.VideoPlayerV2$1, reason: invalid class name */
    class AnonymousClass1 extends android.media.MediaCodec.Callback {
        AnonymousClass1() {
        }

        @Override // android.media.MediaCodec.Callback
        public void onInputBufferAvailable(final android.media.MediaCodec codec, final int index) {
            if (index >= 0) {
                if (com.ucar.vehiclesdk.player.VideoPlayerV2.this.mIsStarted) {
                    com.ucar.vehiclesdk.player.VideoPlayerV2.this.mInputDataHandler.post(new java.lang.Runnable() { // from class: com.ucar.vehiclesdk.player.-$$Lambda$VideoPlayerV2$1$F38Wos1i1CDniuQtJo76BBMpTVk
                        @Override // java.lang.Runnable
                        public final void run() throws java.lang.InterruptedException {
                            this.f$0.lambda$onInputBufferAvailable$0$VideoPlayerV2$1(codec, index);
                        }
                    });
                    return;
                }
                return;
            }
            com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.player.VideoPlayerV2.TAG, " index " + index);
        }

        public /* synthetic */ void lambda$onInputBufferAvailable$0$VideoPlayerV2$1(android.media.MediaCodec codec, int index) throws java.lang.InterruptedException {
            com.ucar.vehiclesdk.player.VideoBufferUnit data = null;
            while (true) {
                if (!com.ucar.vehiclesdk.player.VideoPlayerV2.this.mIsStarted) {
                    break;
                }
                data = com.ucar.vehiclesdk.player.VideoPlayerV2.this.mVideoQueueManager.getData();
                if (com.ucar.vehiclesdk.player.VideoPlayerV2.this.mIsFirstLaunch) {
                    if (data != null && data.isKeyFrame()) {
                        com.ucar.vehiclesdk.player.VideoPlayerV2.this.mIsFirstLaunch = false;
                        break;
                    } else if (data != null) {
                    }
                } else if (data != null) {
                    break;
                }
            }
            if (data != null && data.data().remaining() > 0) {
                if (!com.ucar.vehiclesdk.player.VideoPlayerV2.this.mIsSurfaceAlReady && com.ucar.vehiclesdk.player.VideoPlayerV2.this.mLastReadyCountTime == -1) {
                    if (com.ucar.vehiclesdk.player.VideoPlayerV2.this.mLastShownTime == 0) {
                        com.ucar.vehiclesdk.player.VideoPlayerV2 videoPlayerV2 = com.ucar.vehiclesdk.player.VideoPlayerV2.this;
                        videoPlayerV2.mLastReadyCountTime = videoPlayerV2.mCount * 5;
                    } else if (data.presentationTimeUs() > com.ucar.vehiclesdk.player.VideoPlayerV2.this.mLastShownTime) {
                        if (data.presentationTimeUs() - com.ucar.vehiclesdk.player.VideoPlayerV2.this.mLastShownTime < 4294967296L) {
                            com.ucar.vehiclesdk.player.VideoPlayerV2 videoPlayerV22 = com.ucar.vehiclesdk.player.VideoPlayerV2.this;
                            videoPlayerV22.mLastReadyCountTime = videoPlayerV22.mCount * 5;
                        }
                    } else if (data.presentationTimeUs() == com.ucar.vehiclesdk.player.VideoPlayerV2.this.mLastShownTime) {
                        com.ucar.vehiclesdk.player.VideoPlayerV2 videoPlayerV23 = com.ucar.vehiclesdk.player.VideoPlayerV2.this;
                        videoPlayerV23.mLastReadyCountTime = videoPlayerV23.mCount * 5;
                    } else if (com.ucar.vehiclesdk.player.VideoPlayerV2.this.mLastShownTime - data.presentationTimeUs() > 4294967296L) {
                        com.ucar.vehiclesdk.player.VideoPlayerV2 videoPlayerV24 = com.ucar.vehiclesdk.player.VideoPlayerV2.this;
                        videoPlayerV24.mLastReadyCountTime = videoPlayerV24.mCount * 5;
                    }
                }
                try {
                    try {
                        java.nio.ByteBuffer inputBuffer = codec.getInputBuffer(index);
                        inputBuffer.clear();
                        int dataLen = data.data().remaining();
                        inputBuffer.limit(dataLen);
                        inputBuffer.put(data.data());
                        com.ucar.vehiclesdk.player.VideoPlayerV2 videoPlayerV25 = com.ucar.vehiclesdk.player.VideoPlayerV2.this;
                        videoPlayerV25.addNodeOfDumpDecode(java.lang.Long.valueOf(videoPlayerV25.mCount * 5), java.lang.System.currentTimeMillis());
                        codec.queueInputBuffer(index, 0, dataLen, com.ucar.vehiclesdk.player.VideoPlayerV2.this.mCount * 5, 0);
                        com.ucar.vehiclesdk.player.VideoPlayerV2.access$1708(com.ucar.vehiclesdk.player.VideoPlayerV2.this);
                    } catch (java.lang.IllegalStateException e) {
                        com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.player.VideoPlayerV2.TAG, "get input buffer failed ", e);
                        com.ucar.vehiclesdk.player.VideoPlayerV2.this.mHasError = true;
                    }
                } finally {
                    com.ucar.vehiclesdk.player.VideoPlayerV2.this.mVideoQueueManager.release(data);
                }
            }
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputBufferAvailable(android.media.MediaCodec codec, int index, android.media.MediaCodec.BufferInfo info) {
            if (com.ucar.vehiclesdk.player.VideoPlayerV2.this.mFlagWfdPerf) {
                long lInputTime = com.ucar.vehiclesdk.player.VideoPlayerV2.this.getInputTimeOfIndex(java.lang.Long.valueOf(info.presentationTimeUs));
                if (lInputTime > 0) {
                    com.ucar.vehiclesdk.player.VideoPlayerV2.access$308(com.ucar.vehiclesdk.player.VideoPlayerV2.this);
                    com.ucar.vehiclesdk.player.VideoPlayerV2.access$414(com.ucar.vehiclesdk.player.VideoPlayerV2.this, java.lang.System.currentTimeMillis() - lInputTime);
                    if (com.ucar.vehiclesdk.player.VideoPlayerV2.this.mFramesStatisticsCnt == com.ucar.vehiclesdk.player.VideoPlayerV2.this.mNumFrameEncode) {
                        com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.player.VideoPlayerV2.TAG, "Statis codec decoded now diff timeUs avg:" + (com.ucar.vehiclesdk.player.VideoPlayerV2.this.mTimeFrameEncode / com.ucar.vehiclesdk.player.VideoPlayerV2.this.mFramesStatisticsCnt));
                        com.ucar.vehiclesdk.player.VideoPlayerV2.this.mNumFrameEncode = 0;
                        com.ucar.vehiclesdk.player.VideoPlayerV2.this.mTimeFrameEncode = 0;
                    }
                }
            }
            boolean render = com.ucar.vehiclesdk.player.VideoPlayerV2.this.mNeedRender;
            if (render && !com.ucar.vehiclesdk.player.VideoPlayerV2.this.mIsSurfaceAlReady && com.ucar.vehiclesdk.player.VideoPlayerV2.this.mLastReadyCountTime != -1 && com.ucar.vehiclesdk.player.VideoPlayerV2.this.mLastReadyCountTime < info.presentationTimeUs) {
                com.ucar.vehiclesdk.player.VideoPlayerV2.this.mIsSurfaceAlReady = true;
                if (com.ucar.vehiclesdk.player.VideoPlayerV2.this.mSurfaceListener != null) {
                    com.ucar.vehiclesdk.player.VideoPlayerV2.this.mSurfaceListener.onSurfaceReady();
                }
            }
            try {
                if (render) {
                    if (com.ucar.vehiclesdk.player.VideoPlayerV2.this.mFlagWfdPerf) {
                        if (com.ucar.vehiclesdk.player.VideoPlayerV2.this.mCountFrames % com.ucar.vehiclesdk.player.VideoPlayerV2.this.mFramesStatisticsCnt == 0 && com.ucar.vehiclesdk.player.VideoPlayerV2.this.mCountFrames != 0) {
                            long nowMs = java.lang.System.currentTimeMillis();
                            com.ucar.vehiclesdk.player.VideoPlayerV2.this.mCountFramerate = (int) ((r6.mCountFrames * 1000) / (nowMs - com.ucar.vehiclesdk.player.VideoPlayerV2.this.mStartSysTime));
                            com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.player.VideoPlayerV2.TAG, "framerate = " + com.ucar.vehiclesdk.player.VideoPlayerV2.this.mCountFramerate);
                            com.ucar.vehiclesdk.player.VideoPlayerV2.this.mCountFrames = 0;
                            com.ucar.vehiclesdk.player.VideoPlayerV2.this.mStartSysTime = java.lang.System.currentTimeMillis();
                        }
                        com.ucar.vehiclesdk.player.VideoPlayerV2.access$1008(com.ucar.vehiclesdk.player.VideoPlayerV2.this);
                    }
                    codec.releaseOutputBuffer(index, java.lang.System.nanoTime());
                    return;
                }
                codec.releaseOutputBuffer(index, false);
            } catch (java.lang.Exception e) {
                com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.player.VideoPlayerV2.TAG, "release output buffer failed,", e);
                com.ucar.vehiclesdk.player.VideoPlayerV2.this.mHasError = true;
            }
        }

        @Override // android.media.MediaCodec.Callback
        public void onError(android.media.MediaCodec codec, android.media.MediaCodec.CodecException e) {
            com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.player.VideoPlayerV2.TAG, "onError: when decode data. errorCode: " + e.getErrorCode() + ", isTransient: " + e.isTransient() + ", isRecoverable: " + e.isRecoverable() + ", message: " + e.getMessage());
            com.ucar.vehiclesdk.player.VideoPlayerV2.this.mHasError = true;
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputFormatChanged(android.media.MediaCodec codec, android.media.MediaFormat format) {
            com.easy.logger.EasyLog.w(com.ucar.vehiclesdk.player.VideoPlayerV2.TAG, "onOutputFormatChanged: " + format);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a A[Catch: all -> 0x0047, IllegalStateException -> 0x0049, TRY_LEAVE, TryCatch #3 {IllegalStateException -> 0x0049, blocks: (B:13:0x0036, B:15:0x003a), top: B:40:0x0036, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0041 A[Catch: all -> 0x0068, TryCatch #2 {, blocks: (B:3:0x0001, B:4:0x0011, B:6:0x0015, B:7:0x0024, B:9:0x0028, B:16:0x003d, B:18:0x0041, B:19:0x0044, B:28:0x0059, B:31:0x005e, B:33:0x0062, B:34:0x0067, B:25:0x0051, B:27:0x0055, B:12:0x002f, B:13:0x0036, B:15:0x003a, B:24:0x004a), top: B:41:0x0001, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void release() {
        /*
            r4 = this;
            monitor-enter(r4)
            java.lang.String r0 = "VideoPlayerV2"
            java.lang.String r1 = "release"
            com.easy.logger.EasyLog.d(r0, r1)     // Catch: java.lang.Throwable -> L68
            android.os.Handler r0 = r4.mInputDataHandler     // Catch: java.lang.Throwable -> L68
            r1 = 0
            r0.removeCallbacksAndMessages(r1)     // Catch: java.lang.Throwable -> L68
            r0 = 0
            r4.mIsStarted = r0     // Catch: java.lang.Throwable -> L68
            android.os.HandlerThread r0 = r4.mInputThread     // Catch: java.lang.Throwable -> L2e java.lang.Throwable -> L68
            if (r0 == 0) goto L24
            r0.quit()     // Catch: java.lang.Throwable -> L2e java.lang.Throwable -> L68
            android.os.HandlerThread r0 = r4.mInputThread     // Catch: java.lang.Throwable -> L2e java.lang.Throwable -> L68
            r0.interrupt()     // Catch: java.lang.Throwable -> L2e java.lang.Throwable -> L68
            android.os.HandlerThread r0 = r4.mInputThread     // Catch: java.lang.Throwable -> L2e java.lang.Throwable -> L68
            r0.join()     // Catch: java.lang.Throwable -> L2e java.lang.Throwable -> L68
            r4.mInputThread = r1     // Catch: java.lang.Throwable -> L2e java.lang.Throwable -> L68
        L24:
            com.ucar.vehiclesdk.player.VideoQueueManager r0 = r4.mVideoQueueManager     // Catch: java.lang.Throwable -> L2e java.lang.Throwable -> L68
            if (r0 == 0) goto L2d
            r0.clearData()     // Catch: java.lang.Throwable -> L2e java.lang.Throwable -> L68
            r4.mVideoQueueManager = r1     // Catch: java.lang.Throwable -> L2e java.lang.Throwable -> L68
        L2d:
            goto L36
        L2e:
            r0 = move-exception
            java.lang.String r2 = "VideoPlayerV2"
            java.lang.String r3 = "release video player exception"
            com.easy.logger.EasyLog.e(r2, r3, r0)     // Catch: java.lang.Throwable -> L68
        L36:
            android.media.MediaCodec r0 = r4.mCodec     // Catch: java.lang.Throwable -> L47 java.lang.IllegalStateException -> L49
            if (r0 == 0) goto L3d
            r0.stop()     // Catch: java.lang.Throwable -> L47 java.lang.IllegalStateException -> L49
        L3d:
            android.media.MediaCodec r0 = r4.mCodec     // Catch: java.lang.Throwable -> L68
            if (r0 == 0) goto L59
            r0.release()     // Catch: java.lang.Throwable -> L68
        L44:
            r4.mCodec = r1     // Catch: java.lang.Throwable -> L68
            goto L59
        L47:
            r0 = move-exception
            goto L5e
        L49:
            r0 = move-exception
            java.lang.String r2 = "VideoPlayerV2"
            java.lang.String r3 = "release video player exception"
            com.easy.logger.EasyLog.e(r2, r3, r0)     // Catch: java.lang.Throwable -> L47
            android.media.MediaCodec r0 = r4.mCodec     // Catch: java.lang.Throwable -> L68
            if (r0 == 0) goto L59
            r0.release()     // Catch: java.lang.Throwable -> L68
            goto L44
        L59:
            r4.destroyDummySurface()     // Catch: java.lang.Throwable -> L68
            monitor-exit(r4)
            return
        L5e:
            android.media.MediaCodec r2 = r4.mCodec     // Catch: java.lang.Throwable -> L68
            if (r2 == 0) goto L67
            r2.release()     // Catch: java.lang.Throwable -> L68
            r4.mCodec = r1     // Catch: java.lang.Throwable -> L68
        L67:
            throw r0     // Catch: java.lang.Throwable -> L68
        L68:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ucar.vehiclesdk.player.VideoPlayerV2.release():void");
    }

    public synchronized boolean isConfigured() {
        return this.mIsConfigured;
    }

    public synchronized boolean isStart() {
        return this.mIsStarted;
    }

    public synchronized boolean hasError() {
        return this.mHasError;
    }

    public void addNodeOfDumpDecode(java.lang.Long lIndex, long lTime) {
        if (this.mFlagWfdPerf) {
            if (this.mHashMapOfDumpDecode.containsKey(lIndex)) {
                com.easy.logger.EasyLog.d(TAG, "lIndex:" + lIndex + " is alreadly existed");
            } else {
                this.mHashMapOfDumpDecode.put(lIndex, java.lang.Long.valueOf(lTime));
            }
        }
    }

    public long getInputTimeOfIndex(java.lang.Long lIndex) {
        java.lang.Long lInputTime;
        if (!this.mFlagWfdPerf || (lInputTime = this.mHashMapOfDumpDecode.remove(lIndex)) == null) {
            return -1L;
        }
        return lInputTime.longValue();
    }

    public void setFlagWfdPerf(boolean bNeedDump) {
        com.easy.logger.EasyLog.d(TAG, "bNeedDump:" + bNeedDump);
        this.mFlagWfdPerf = bNeedDump;
    }
}
