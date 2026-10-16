package com.ucar.vehiclesdk.player;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class MediaSessionProvider {
    private final java.lang.String TAG;
    private android.content.Context mContext;
    private int mSessionId;

    private static class MediaSessionProviderHolder {

        @android.annotation.SuppressLint({"StaticFieldLeak"})
        private static final com.ucar.vehiclesdk.player.MediaSessionProvider INSTANCE = new com.ucar.vehiclesdk.player.MediaSessionProvider();

        private MediaSessionProviderHolder() {
        }
    }

    private MediaSessionProvider() {
        this.TAG = "MediaSessionProvider";
        this.mSessionId = 0;
    }

    private synchronized int createMediaSession() {
        int i = this.mSessionId;
        if (i != 0) {
            return i;
        }
        android.media.AudioManager audioManager = (android.media.AudioManager) this.mContext.getSystemService("audio");
        if (audioManager == null) {
            throw new java.lang.UnsupportedOperationException("can't get audio service");
        }
        this.mSessionId = audioManager.generateAudioSessionId();
        com.easy.logger.EasyLog.i("MediaSessionProvider", "session id is " + this.mSessionId);
        return this.mSessionId;
    }

    public static int getSessionId() {
        return getInstance().createMediaSession();
    }

    public static com.ucar.vehiclesdk.player.MediaSessionProvider getInstance() {
        return getInstance(null);
    }

    public static com.ucar.vehiclesdk.player.MediaSessionProvider getInstance(android.content.Context context) {
        com.ucar.vehiclesdk.player.MediaSessionProvider instance = com.ucar.vehiclesdk.player.MediaSessionProvider.MediaSessionProviderHolder.INSTANCE;
        if (instance.mContext == null) {
            instance.mContext = context;
        }
        return instance;
    }
}
