package com.ucar.vehiclesdk.camera;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class VideoEncoder extends android.media.MediaCodec.Callback {
    private static final int FRAME_RATE = 60;
    private static final int HEIGHT_1080 = 1080;
    private static final int HIGH_BIT_RATE = 10485760;
    private static final int I_FRAME_INTERVAL = 15;
    private static final int MAIN_BIT_RATE = 5242880;
    private static final java.lang.String TAG = "VideoEncoder";
    private static final int WIDTH_1920 = 1920;
    private final com.ucar.vehiclesdk.camera.VideoEncoder.Callback callback;
    private final int frameRate;
    private final android.util.Size frameSize;
    private android.os.HandlerThread handlerThread;
    private android.media.MediaCodec mediaCodec;

    public interface Callback {
        void onError(java.lang.String str);

        void onFrameReady(java.nio.ByteBuffer byteBuffer, int i);
    }

    public VideoEncoder(@androidx.annotation.NonNull android.util.Size frameSize, int frameRate, @androidx.annotation.NonNull com.ucar.vehiclesdk.camera.VideoEncoder.Callback callback) {
        this.frameSize = frameSize;
        if (frameRate > 0 && frameRate < 60) {
            this.frameRate = frameRate;
        } else {
            this.frameRate = 60;
        }
        this.callback = callback;
    }

    private android.media.MediaFormat getMediaFormat() {
        android.media.MediaFormat format = android.media.MediaFormat.createVideoFormat("video/avc", this.frameSize.getWidth(), this.frameSize.getHeight());
        int bitRate = MAIN_BIT_RATE;
        if (this.frameSize.getWidth() >= WIDTH_1920 && this.frameSize.getHeight() >= HEIGHT_1080) {
            bitRate = HIGH_BIT_RATE;
        }
        format.setInteger("bitrate", bitRate);
        format.setInteger("bitrate-mode", 1);
        format.setInteger("frame-rate", this.frameRate);
        format.setInteger("color-format", 2130708361);
        format.setInteger("i-frame-interval", 15);
        format.setInteger("profile", 1);
        format.setInteger("level", 1);
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            format.setInteger("max-bframes", 0);
        }
        return format;
    }

    public final android.view.Surface createInputSurface() throws java.io.IOException {
        try {
            android.media.MediaCodec mediaCodecCreateEncoderByType = android.media.MediaCodec.createEncoderByType("video/avc");
            this.mediaCodec = mediaCodecCreateEncoderByType;
            mediaCodecCreateEncoderByType.configure(getMediaFormat(), (android.view.Surface) null, (android.media.MediaCrypto) null, 1);
            return this.mediaCodec.createInputSurface();
        } catch (java.io.IOException e) {
            com.easy.logger.EasyLog.e(TAG, "createInputSurface" + e.getMessage());
            return null;
        }
    }

    public void start() {
        try {
            android.os.HandlerThread handlerThread = new android.os.HandlerThread(TAG);
            this.handlerThread = handlerThread;
            handlerThread.start();
            this.mediaCodec.setCallback(this, new android.os.Handler(this.handlerThread.getLooper()));
            this.mediaCodec.start();
            com.easy.logger.EasyLog.d(TAG, "started");
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "start failed");
        }
    }

    public void stop() {
        try {
            android.media.MediaCodec mediaCodec = this.mediaCodec;
            if (mediaCodec != null) {
                mediaCodec.stop();
                this.mediaCodec.release();
                this.mediaCodec = null;
            }
            android.os.HandlerThread handlerThread = this.handlerThread;
            if (handlerThread != null) {
                handlerThread.quitSafely();
                this.handlerThread = null;
            }
            com.easy.logger.EasyLog.d(TAG, "stopped");
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "stop failed");
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(android.media.MediaCodec codec, int index) {
        com.easy.logger.EasyLog.d(TAG, "onInputBufferAvailable");
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(android.media.MediaCodec codec, int index, android.media.MediaCodec.BufferInfo info) {
        try {
            com.easy.logger.EasyLog.d(TAG, "onOutputBufferAvailable " + index + ", timestamps = " + java.lang.System.currentTimeMillis());
            java.nio.ByteBuffer outPutByteBuffer = codec.getOutputBuffer(index);
            this.callback.onFrameReady(outPutByteBuffer, info.flags);
            codec.releaseOutputBuffer(index, false);
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "onOutputBufferAvailable exception : " + e.getMessage());
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(android.media.MediaCodec codec, android.media.MediaCodec.CodecException e) {
        com.easy.logger.EasyLog.d(TAG, "onError " + e.getMessage());
        this.callback.onError(e.getMessage());
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(android.media.MediaCodec codec, android.media.MediaFormat format) {
        com.easy.logger.EasyLog.d(TAG, "onOutputFormatChanged " + format);
    }
}
