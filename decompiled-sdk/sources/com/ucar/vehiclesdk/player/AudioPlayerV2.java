package com.ucar.vehiclesdk.player;

@com.android.tools.r8.annotations.SynthesizedClassMap({com.ucar.vehiclesdk.player.$$Lambda$AudioPlayerV2$t1RkkwrdpFB6RFXjMz7wIADpY9w.class})
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class AudioPlayerV2 {
    private static final int MAX_TEMP_ARRAY_SIZE = 131072;
    private static final java.lang.String TAG = "AudioPlayer";
    private static final java.lang.ThreadLocal<byte[]> TEMP_BYTES = java.lang.ThreadLocal.withInitial(new java.util.function.Supplier() { // from class: com.ucar.vehiclesdk.player.-$$Lambda$AudioPlayerV2$t1RkkwrdpFB6RFXjMz7wIADpY9w
        @Override // java.util.function.Supplier
        public final java.lang.Object get() {
            return com.ucar.vehiclesdk.player.AudioPlayerV2.lambda$static$0();
        }
    });
    private static final int WAIT_TIME_MS = 50;
    private com.ucar.vehiclesdk.player.AudioPlayerV2.AudioDecoder mAudioDecoder;
    private final com.ucar.vehiclesdk.player.AudioQueueManager mInputDataQueue;
    private boolean mIsPaused = false;
    private com.ucar.vehiclesdk.player.AudioPlayerV2.PlayThread mPcmPlayThread;
    private final int mUsage;

    interface IAudioBuffingChangedListener {
        void onBufferingChanged(int i);
    }

    static /* synthetic */ byte[] lambda$static$0() {
        return new byte[131072];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] getTempBytes(int minLen) {
        if (minLen < 131072) {
            return TEMP_BYTES.get();
        }
        com.easy.logger.EasyLog.w(TAG, "getTempBytes not use thread local array, maybe MAX_TEMP_ARRAY_SIZE is too small, require:" + minLen);
        return new byte[minLen];
    }

    public AudioPlayerV2(android.content.Context context, android.media.AudioAttributes audioAttributes, com.ucar.vehiclesdk.UCarCommon.AudioType type, com.ucar.vehiclesdk.UCarCommon.AudioFormat format, int sessionId, com.ucar.vehiclesdk.player.AudioPlayerV2.IAudioBuffingChangedListener listener) {
        this.mAudioDecoder = null;
        this.mUsage = audioAttributes.getUsage();
        int encoding = format.getEncodingFormat();
        int sampleRate = format.getSampleRate();
        int channelConfig = format.getChannelConfig();
        java.lang.String mimeType = format.getMimeType();
        this.mPcmPlayThread = new com.ucar.vehiclesdk.player.AudioPlayerV2.PlayThread(context, encoding, sampleRate, channelConfig, audioAttributes, sessionId, type, listener);
        if (mimeType.equals(com.ucar.vehiclesdk.UCarCommon.AudioFormat.MIME_TYPE_PCM)) {
            this.mInputDataQueue = this.mPcmPlayThread.getInputBufferQueue();
            return;
        }
        com.ucar.vehiclesdk.player.AudioPlayerV2.AudioDecoder audioDecoder = new com.ucar.vehiclesdk.player.AudioPlayerV2.AudioDecoder(this.mPcmPlayThread.getInputBufferQueue(), type, mimeType, channelConfig, sampleRate);
        this.mAudioDecoder = audioDecoder;
        audioDecoder.start();
        this.mInputDataQueue = this.mAudioDecoder.getInputBufferQueue();
    }

    public void play() {
        this.mPcmPlayThread.start();
    }

    public void pause() throws java.lang.IllegalStateException {
        com.easy.logger.EasyLog.d(TAG, "pause, usage: " + this.mUsage);
        if (this.mPcmPlayThread != null && !this.mIsPaused) {
            this.mIsPaused = true;
            this.mInputDataQueue.clearData();
            this.mPcmPlayThread.pausePlay();
        }
    }

    public void resume() throws java.lang.IllegalStateException {
        com.easy.logger.EasyLog.d(TAG, "resume, usage: " + this.mUsage);
        if (this.mPcmPlayThread != null && this.mIsPaused) {
            this.mIsPaused = false;
            this.mInputDataQueue.clearData();
            this.mPcmPlayThread.resumePlay();
        }
    }

    public void stop() throws java.lang.InterruptedException {
        com.easy.logger.EasyLog.d(TAG, "stop, usage: " + this.mUsage);
        com.ucar.vehiclesdk.player.AudioPlayerV2.AudioDecoder audioDecoder = this.mAudioDecoder;
        if (audioDecoder != null) {
            audioDecoder.stop();
        }
        com.ucar.vehiclesdk.player.AudioPlayerV2.PlayThread playThread = this.mPcmPlayThread;
        if (playThread != null) {
            playThread.stopPlay();
        }
    }

    public void release() {
        com.easy.logger.EasyLog.d(TAG, "release, usage: " + this.mUsage);
        this.mAudioDecoder = null;
        this.mPcmPlayThread = null;
    }

    public void write(java.nio.ByteBuffer data) {
        if (!this.mIsPaused) {
            this.mInputDataQueue.putData(data);
        }
    }

    public void updateAudioPlayParams(int count, int different, int speedStep) {
        if (count <= 0 || speedStep <= 0) {
            com.easy.logger.EasyLog.e(TAG, "error count = " + count + ", step = " + speedStep);
            return;
        }
        com.easy.logger.EasyLog.d(TAG, "updateAudioPlayParams, count: " + count + ", speedStep: " + speedStep);
        com.ucar.vehiclesdk.player.AudioPlayerV2.PlayThread playThread = this.mPcmPlayThread;
        if (playThread != null) {
            playThread.updateAudioPlayParams(true, count, different, speedStep);
        }
    }

    private static class PlayThread extends java.lang.Thread {
        private static final int BUFFER_DIV = 2;
        private static final int BUFFER_MOD = 16;
        private static final float FASTEST_SPEED = 1.2f;
        private static final int FOUR_BYTES_PER_SAMPLE = 4;
        private static final float NATURAL_SPEED = 1.0f;
        private static final int ONE_BYTES_PER_SAMPLE = 1;
        private static final int TWO_BYTES_PER_SAMPLE = 2;
        private static final int UN_SET = -1;
        private final int mBufferSize;
        private int mBuffingBytes;
        private final com.ucar.vehiclesdk.player.AudioPlayerV2.IAudioBuffingChangedListener mBuffingChangedListener;
        private final int mBytesPerSecond;
        private int mFastBufferingBytes;
        private final int mMaxBufferingLen;
        private final int mMaxBufferingStep;
        private final com.ucar.vehiclesdk.player.AudioQueueManager mPcmQueue;
        private int mRestoreBufferingBytes;
        private final java.lang.String mTag;
        private android.media.AudioTrack mTrack;
        private int mAdjustSpeedStep = 100;
        private float mCurrentSpeed = NATURAL_SPEED;
        private volatile boolean mRunning = false;
        private volatile boolean mPaused = false;
        private int mBuffingCountInMs = -1;
        private int mCurBuffingCountInMs = -1;

        public PlayThread(android.content.Context context, int encoding, int sampleRate, int channelConfig, android.media.AudioAttributes audioAttributes, int sessionId, com.ucar.vehiclesdk.UCarCommon.AudioType audioType, com.ucar.vehiclesdk.player.AudioPlayerV2.IAudioBuffingChangedListener listener) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
            this.mTag = "AudioPlayer@" + audioType + ".Play";
            this.mPcmQueue = new com.ucar.vehiclesdk.player.AudioQueueManager("pcm@" + audioType);
            this.mBytesPerSecond = getBytesPerSample(encoding) * java.lang.Integer.bitCount(channelConfig) * sampleRate;
            this.mBuffingChangedListener = listener;
            int iBestBufferSize = bestBufferSize(encoding, sampleRate, channelConfig);
            this.mBufferSize = iBestBufferSize;
            if (audioType == com.ucar.vehiclesdk.UCarCommon.AudioType.STREAM_CAST_MUSIC) {
                this.mMaxBufferingLen = com.ucar.vehiclesdk.audio.UCarAudioManager.AudioPlayerControl.MAX_BUFFERING_LEN_MS;
                this.mMaxBufferingStep = com.ucar.vehiclesdk.audio.UCarAudioManager.AudioPlayerControl.MAX_ADJUST_BUFFERING_STEP_MS;
            } else {
                this.mMaxBufferingLen = com.ucar.vehiclesdk.audio.UCarAudioManager.AudioPlayerControl.MID_BUFFERING_LEN_MS;
                this.mMaxBufferingStep = 100;
                updateAudioPlayParams(false, 100, 0, 10);
            }
            android.media.AudioTrack audioTrackCreateTrack = createTrack(encoding, sampleRate, channelConfig, iBestBufferSize, audioAttributes, sessionId);
            this.mTrack = audioTrackCreateTrack;
            com.ucar.vehiclesdk.util.AudioTrackUtil.tryRefreshHWLatency(context, audioTrackCreateTrack);
        }

        private int getBytesPerSample(int audioFormat) {
            if (audioFormat != 1 && audioFormat != 2) {
                if (audioFormat == 3) {
                    return 1;
                }
                if (audioFormat == 4) {
                    return 4;
                }
                if (audioFormat != 13) {
                    throw new java.lang.IllegalArgumentException("Bad audio format " + audioFormat);
                }
            }
            return 2;
        }

        synchronized void updateAudioPlayParams(boolean updateByRemote, int buffingCount, int different, int speedStep) {
            int i;
            int i2 = this.mMaxBufferingLen;
            if (buffingCount <= i2 && speedStep <= this.mMaxBufferingStep) {
                if (buffingCount >= 100 && speedStep >= 10) {
                    if (updateByRemote || (i = this.mCurBuffingCountInMs) == -1 || i == buffingCount) {
                        this.mAdjustSpeedStep = speedStep;
                        int iMin = java.lang.Math.min(buffingCount + different, i2);
                        this.mCurBuffingCountInMs = iMin;
                        int i3 = this.mBuffingCountInMs;
                        if (i3 == -1 || updateByRemote) {
                            this.mBuffingCountInMs = buffingCount;
                        } else {
                            com.ucar.vehiclesdk.player.AudioPlayerV2.IAudioBuffingChangedListener iAudioBuffingChangedListener = this.mBuffingChangedListener;
                            if (iAudioBuffingChangedListener != null) {
                                iAudioBuffingChangedListener.onBufferingChanged(java.lang.Math.max(iMin - i3, 0));
                            }
                        }
                        int buffingBytes = (this.mBytesPerSecond * this.mCurBuffingCountInMs) / 1000;
                        int iMax = java.lang.Math.max(buffingBytes, this.mBufferSize);
                        this.mBuffingBytes = iMax;
                        this.mFastBufferingBytes = iMax * 2;
                        this.mRestoreBufferingBytes = iMax / 2;
                        com.easy.logger.EasyLog.i(this.mTag, "updateAudioPlayParams, bytesPerSecond: " + this.mBytesPerSecond + ", buffingBytes: " + buffingBytes + ", adjustBuffingBytes: " + this.mBuffingBytes + ", buffingCount: " + this.mCurBuffingCountInMs + "ms");
                    }
                }
            }
        }

        public com.ucar.vehiclesdk.player.AudioQueueManager getInputBufferQueue() {
            return this.mPcmQueue;
        }

        private android.media.AudioTrack createTrack(int encoding, int sampleRate, int channelConfig, int bufferSize, android.media.AudioAttributes audioAttributes, int sessionId) {
            android.media.AudioFormat format = new android.media.AudioFormat.Builder().setEncoding(encoding).setSampleRate(sampleRate).setChannelMask(channelConfig).build();
            com.easy.logger.EasyLog.i(this.mTag, "createTrack, encoding: " + encoding + ", sampleRate: " + sampleRate + ", adjustStep: " + this.mAdjustSpeedStep + "ms, channelConfig: " + channelConfig + ", bufferSize: " + bufferSize + ", attributes: " + audioAttributes);
            return new android.media.AudioTrack.Builder().setAudioAttributes(audioAttributes).setAudioFormat(format).setTransferMode(1).setBufferSizeInBytes(bufferSize).setSessionId(sessionId).build();
        }

        private int bestBufferSize(int encoding, int sampleRate, int channelConfig) {
            int minBufferSize = android.media.AudioTrack.getMinBufferSize(sampleRate, channelConfig, encoding);
            int buffSize = (int) java.lang.Math.ceil(minBufferSize * FASTEST_SPEED);
            return ((buffSize / 16) + 1) * 16;
        }

        private void setSpeed(float speed) {
            if (speed == this.mCurrentSpeed) {
                return;
            }
            com.easy.logger.EasyLog.d(this.mTag, "try adjust playback speed from x" + this.mCurrentSpeed + " to x" + speed);
            try {
                android.media.AudioTrack audioTrack = this.mTrack;
                if (audioTrack != null) {
                    android.media.PlaybackParams playbackParams = audioTrack.getPlaybackParams();
                    playbackParams.setSpeed(speed);
                    this.mTrack.setPlaybackParams(playbackParams);
                    this.mCurrentSpeed = speed;
                }
            } catch (java.lang.IllegalArgumentException e) {
                com.easy.logger.EasyLog.w(this.mTag, "setSpeed failed.", e);
            }
        }

        public boolean waitBufferFilled(int toFillBytes) {
            com.easy.logger.EasyLog.d(this.mTag, "wait buffer to fill bytes: " + toFillBytes);
            while (this.mPcmQueue.getDataRemaining() < toFillBytes) {
                this.mPcmQueue.waitDataComing();
                if (!this.mRunning) {
                    return false;
                }
            }
            com.easy.logger.EasyLog.d(this.mTag, "buffer fill done, number: " + this.mPcmQueue.getDataSize() + ", bytes: " + this.mPcmQueue.getDataRemaining());
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() throws java.lang.IllegalStateException, java.lang.InterruptedException {
            /*
                Method dump skipped, instructions count: 247
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ucar.vehiclesdk.player.AudioPlayerV2.PlayThread.run():void");
        }

        public void stopPlay() {
            this.mRunning = false;
            try {
                interrupt();
                join(50L);
            } catch (java.lang.InterruptedException e) {
                com.easy.logger.EasyLog.e(this.mTag, "stopPlay failed.", e);
            }
        }

        public void pausePlay() throws java.lang.IllegalStateException {
            this.mPaused = true;
            this.mPcmQueue.clearData();
            android.media.AudioTrack audioTrack = this.mTrack;
            if (audioTrack != null && audioTrack.getPlayState() == 3) {
                this.mTrack.pause();
                this.mTrack.flush();
            }
        }

        public void resumePlay() throws java.lang.IllegalStateException {
            this.mPaused = false;
            this.mPcmQueue.clearData();
            android.media.AudioTrack audioTrack = this.mTrack;
            if (audioTrack == null) {
                com.easy.logger.EasyLog.w(this.mTag, "track is null");
            } else if (audioTrack.getPlayState() == 2) {
                this.mTrack.play();
            }
        }
    }

    private static class AudioDecoder {
        private static final java.lang.String INPUT_THREAD_NAME = "adec-input";
        private static final java.lang.String OUTPUT_THREAD_NAME = "adec-output";
        private static final long PRESENT_TIMEOUT_MS = 1000;
        private static final long QUEUE_TIMEOUT_US = 500000;
        private static final java.lang.String TAG = "AudioPlayer.Decode";
        private android.media.MediaCodec mCodec;
        private final com.ucar.vehiclesdk.player.AudioQueueManager mInputDataQueue;
        private java.lang.Thread mInputThread;
        private final com.ucar.vehiclesdk.player.AudioQueueManager mOutputDataQueue;
        private final java.util.concurrent.atomic.AtomicInteger mRef = new java.util.concurrent.atomic.AtomicInteger(0);
        private final java.util.concurrent.atomic.AtomicBoolean isRunning = new java.util.concurrent.atomic.AtomicBoolean(false);

        public AudioDecoder(@androidx.annotation.NonNull com.ucar.vehiclesdk.player.AudioQueueManager output, com.ucar.vehiclesdk.UCarCommon.AudioType audioType, java.lang.String mimeType, int channelMask, int sampleRate) throws java.io.IOException {
            this.mInputDataQueue = new com.ucar.vehiclesdk.player.AudioQueueManager("aac@" + audioType);
            this.mOutputDataQueue = output;
            int channels = channelMask == 4 ? 1 : 2;
            android.media.MediaFormat mediaFormat = android.media.MediaFormat.createAudioFormat(mimeType, sampleRate, channels);
            if (mimeType.equals("audio/mp4a-latm")) {
                com.easy.logger.EasyLog.d(TAG, "init Sync Codec, mimeType is AAC channels = " + channels);
                mediaFormat.setInteger("aac-profile", 2);
                mediaFormat.setInteger("is-adts", 1);
                mediaFormat.setByteBuffer("csd-0", java.nio.ByteBuffer.wrap(new byte[]{17, -112}));
                try {
                    android.media.MediaCodec mediaCodecCreateDecoderByType = android.media.MediaCodec.createDecoderByType(mimeType);
                    this.mCodec = mediaCodecCreateDecoderByType;
                    mediaCodecCreateDecoderByType.configure(mediaFormat, (android.view.Surface) null, (android.media.MediaCrypto) null, 0);
                    this.mCodec.start();
                    return;
                } catch (java.io.IOException e) {
                    throw new java.lang.RuntimeException("failed to create decoder");
                }
            }
            throw new java.lang.RuntimeException("not support " + mimeType);
        }

        public void start() {
            if (this.isRunning.get()) {
                return;
            }
            this.isRunning.set(true);
            java.lang.Thread thread = new java.lang.Thread(INPUT_THREAD_NAME) { // from class: com.ucar.vehiclesdk.player.AudioPlayerV2.AudioDecoder.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() throws java.lang.InterruptedException {
                    com.ucar.vehiclesdk.player.AudioPlayerV2.AudioDecoder.this.mRef.incrementAndGet();
                    while (com.ucar.vehiclesdk.player.AudioPlayerV2.AudioDecoder.this.isRunning.get()) {
                        com.ucar.vehiclesdk.player.AudioPlayerV2.AudioDecoder.this.processInputBuffer();
                    }
                    if (com.ucar.vehiclesdk.player.AudioPlayerV2.AudioDecoder.this.mRef.decrementAndGet() <= 0) {
                        com.ucar.vehiclesdk.player.AudioPlayerV2.AudioDecoder.this.release();
                    }
                }
            };
            this.mInputThread = thread;
            thread.start();
            java.lang.Thread outputThread = new java.lang.Thread(OUTPUT_THREAD_NAME) { // from class: com.ucar.vehiclesdk.player.AudioPlayerV2.AudioDecoder.2
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    com.ucar.vehiclesdk.player.AudioPlayerV2.AudioDecoder.this.mRef.incrementAndGet();
                    while (com.ucar.vehiclesdk.player.AudioPlayerV2.AudioDecoder.this.isRunning.get()) {
                        com.ucar.vehiclesdk.player.AudioPlayerV2.AudioDecoder.this.processOutputBuffer();
                    }
                    if (com.ucar.vehiclesdk.player.AudioPlayerV2.AudioDecoder.this.mRef.decrementAndGet() <= 0) {
                        com.ucar.vehiclesdk.player.AudioPlayerV2.AudioDecoder.this.release();
                    }
                }
            };
            outputThread.start();
        }

        public com.ucar.vehiclesdk.player.AudioQueueManager getInputBufferQueue() {
            return this.mInputDataQueue;
        }

        public void stop() throws java.lang.InterruptedException {
            com.easy.logger.EasyLog.d(TAG, "stop");
            this.isRunning.set(false);
            java.lang.Thread thread = this.mInputThread;
            if (thread != null) {
                try {
                    thread.interrupt();
                    this.mInputThread.join(50L);
                } catch (java.lang.InterruptedException e) {
                    com.easy.logger.EasyLog.e(TAG, "stop failed.", e);
                }
                this.mInputThread = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void processInputBuffer() throws java.lang.InterruptedException {
            java.nio.ByteBuffer data = this.mInputDataQueue.getData();
            if (data == null || data.remaining() == 0) {
                return;
            }
            int index = this.mCodec.dequeueInputBuffer(QUEUE_TIMEOUT_US);
            if (index < 0) {
                return;
            }
            long pts = java.lang.System.currentTimeMillis();
            try {
                try {
                    int dataSize = data.remaining();
                    java.nio.ByteBuffer inputBuffer = this.mCodec.getInputBuffer(index);
                    inputBuffer.clear();
                    inputBuffer.limit(dataSize);
                    inputBuffer.put(data);
                    this.mCodec.queueInputBuffer(index, 0, dataSize, pts, 0);
                } catch (java.lang.Exception e) {
                    com.easy.logger.EasyLog.e(TAG, "queueInputBuffer failed.", e);
                }
            } finally {
                this.mInputDataQueue.release(data);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void processOutputBuffer() {
            android.media.MediaCodec.BufferInfo info = new android.media.MediaCodec.BufferInfo();
            int index = this.mCodec.dequeueOutputBuffer(info, QUEUE_TIMEOUT_US);
            if (index < 0 || info.size == 0) {
                return;
            }
            long pts = info.presentationTimeUs;
            long dt = java.lang.System.currentTimeMillis() - pts;
            if (dt < PRESENT_TIMEOUT_MS) {
                java.nio.ByteBuffer outputBuffer = this.mCodec.getOutputBuffer(index);
                this.mOutputDataQueue.putData(outputBuffer);
                outputBuffer.clear();
            }
            this.mCodec.releaseOutputBuffer(index, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void release() {
            com.easy.logger.EasyLog.d(TAG, "release");
            try {
                try {
                    android.media.MediaCodec mediaCodec = this.mCodec;
                    if (mediaCodec != null) {
                        mediaCodec.stop();
                    }
                } finally {
                    android.media.MediaCodec mediaCodec2 = this.mCodec;
                    if (mediaCodec2 != null) {
                        try {
                            mediaCodec2.release();
                        } catch (java.lang.Exception e) {
                            com.easy.logger.EasyLog.e(TAG, "release audio decoder exception", e);
                        }
                        this.mCodec = null;
                    }
                }
            } catch (java.lang.Exception e2) {
                com.easy.logger.EasyLog.e(TAG, "release audio decoder exception", e2);
                android.media.MediaCodec mediaCodec3 = this.mCodec;
                if (mediaCodec3 == null) {
                    return;
                }
                try {
                    mediaCodec3.release();
                } catch (java.lang.Exception e3) {
                    e = e3;
                }
            }
        }
    }
}
