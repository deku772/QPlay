package com.ucarsink.sink.natives;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class SinkNative {
    private static final java.lang.String TAG = "SinkNative";
    private static volatile com.ucarsink.sink.natives.SinkNative mSinkNative = null;
    private static com.ucarsink.sink.natives.SinkNative.WfdListener mWfdListener;

    public interface WfdListener {
        void onAudioDataReceived(java.lang.String str, com.ucar.vehiclesdk.UCarCommon.AudioType audioType, int i, byte[] bArr);

        void onCastAudioInitialized(java.lang.String str, java.lang.String str2, int i, int i2);

        void onCastVideoInitialized(java.lang.String str, java.lang.String str2, int i, int i2);

        void onUibcEncryptionConfigured(java.lang.String str, boolean z);

        void onVideoDataReceived(java.lang.String str, com.ucar.vehiclesdk.UCarCommon.VideoType videoType, int i, byte[] bArr, long j);

        void onWfdSinkStarted(java.lang.String str);

        void onWfdSinkStopped(java.lang.String str);
    }

    public static native boolean onUibcEvent(java.lang.String str, byte[] bArr);

    public static native boolean pause(java.lang.String str);

    public static native boolean resume(java.lang.String str);

    public static native boolean setParameter(java.lang.String str, java.util.HashMap<java.lang.String, java.lang.String> map);

    public static native boolean start(java.lang.String str, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3);

    public static native boolean stop(java.lang.String str);

    static {
        java.lang.System.loadLibrary("ovmsink");
    }

    public static com.ucarsink.sink.natives.SinkNative getInstance() {
        if (mSinkNative == null) {
            synchronized (com.ucarsink.sink.natives.SinkNative.class) {
                if (mSinkNative == null) {
                    mSinkNative = new com.ucarsink.sink.natives.SinkNative();
                }
            }
        }
        return mSinkNative;
    }

    private SinkNative() {
    }

    public static void registerWfdListener(com.ucarsink.sink.natives.SinkNative.WfdListener handler) {
        mWfdListener = handler;
    }

    public static void unregisterCastListener() {
        mWfdListener = null;
    }

    public static void onNativeAudioDataReceived(java.lang.String deviceId, int type, int size, byte[] data) {
        if (mWfdListener == null) {
            return;
        }
        com.ucar.vehiclesdk.UCarCommon.AudioType audioType = com.ucar.vehiclesdk.UCarCommon.AudioType.fromInt(type);
        mWfdListener.onAudioDataReceived(deviceId, audioType, size, data);
    }

    public static void onNativeVideoDataReceived(java.lang.String deviceId, int type, int size, byte[] data, long pts) {
        if (mWfdListener == null) {
            return;
        }
        com.ucar.vehiclesdk.UCarCommon.VideoType audioType = com.ucar.vehiclesdk.UCarCommon.VideoType.fromInt(type);
        mWfdListener.onVideoDataReceived(deviceId, audioType, size, data, pts);
    }

    public static void onNativeCastAudioInitialized(java.lang.String deviceId, java.lang.String mimeType, int sampleRate, int channelCount) {
        com.easy.logger.EasyLog.i(TAG, "onNativeCastAudioInitialized, deviceId: " + deviceId + ", mimeType: " + mimeType + ", sampleRate: " + sampleRate + ", channelCount: " + channelCount);
        com.ucarsink.sink.natives.SinkNative.WfdListener wfdListener = mWfdListener;
        if (wfdListener == null) {
            return;
        }
        wfdListener.onCastAudioInitialized(deviceId, mimeType, sampleRate, channelCount);
    }

    public static void onNativeCastVideoInitialized(java.lang.String deviceId, java.lang.String mimeType, int width, int height) {
        com.easy.logger.EasyLog.i(TAG, "onNativeCastVideoInitialized, deviceId: " + deviceId + ", mimeType: " + mimeType + ", width: " + width + ", height: " + height);
        com.ucarsink.sink.natives.SinkNative.WfdListener wfdListener = mWfdListener;
        if (wfdListener == null) {
            return;
        }
        wfdListener.onCastVideoInitialized(deviceId, mimeType, width, height);
    }

    public static void onNativeWfdSinkStarted(java.lang.String sessionId) {
        com.easy.logger.EasyLog.i(TAG, "onNativeWfdSinkStarted, session: " + sessionId);
        com.ucarsink.sink.natives.SinkNative.WfdListener wfdListener = mWfdListener;
        if (wfdListener != null) {
            wfdListener.onWfdSinkStarted(sessionId);
        }
    }

    public static void onNativeWfdSinkStopped(java.lang.String sessionId) {
        com.easy.logger.EasyLog.i(TAG, "onNativeWfdSinkStopped, session: " + sessionId);
        com.ucarsink.sink.natives.SinkNative.WfdListener wfdListener = mWfdListener;
        if (wfdListener != null) {
            wfdListener.onWfdSinkStopped(sessionId);
        }
    }

    public static void onUibcEncrypted(java.lang.String sessionId, boolean enable) {
        com.easy.logger.EasyLog.i(TAG, "onUibcEncrypted, session: " + sessionId + ", enable: " + enable);
        com.ucarsink.sink.natives.SinkNative.WfdListener wfdListener = mWfdListener;
        if (wfdListener != null) {
            wfdListener.onUibcEncryptionConfigured(sessionId, enable);
        }
    }
}
