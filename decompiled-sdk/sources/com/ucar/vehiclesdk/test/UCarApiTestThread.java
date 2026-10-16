package com.ucar.vehiclesdk.test;

@com.android.tools.r8.annotations.SynthesizedClassMap({com.ucar.vehiclesdk.test.$$Lambda$UCarApiTestThread$FehxZ5MpwSu9nsvzMyF5JdmrXMw.class, com.ucar.vehiclesdk.test.$$Lambda$UCarApiTestThread$FjItAesnxpBAVaIMP8uWfT0uKCQ.class})
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class UCarApiTestThread extends java.lang.Thread {
    private static final int API_TEST_PORT = 54321;
    private final java.lang.String TAG = com.ucar.vehiclesdk.test.UCarApiTestThread.class.getSimpleName();
    private boolean isRunning;
    private android.media.AudioManager mAudioManager;
    private final android.content.Context mContext;
    private boolean mIsMicphoneMute;
    private volatile boolean mKeepAlive;
    private java.net.ServerSocket mServerSocket;

    public UCarApiTestThread(android.content.Context context) {
        this.mContext = context;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws java.io.IOException {
        if (!this.isRunning) {
            this.isRunning = true;
            startTestSocket();
        } else {
            android.util.Log.d(this.TAG, "is Running, ignore");
        }
    }

    private void startTestSocket() throws java.io.IOException {
        java.lang.String str;
        java.lang.String message;
        try {
            this.mServerSocket = new java.net.ServerSocket(API_TEST_PORT);
            this.mKeepAlive = true;
            while (this.mKeepAlive) {
                java.net.Socket s = null;
                java.io.InputStream is = null;
                java.io.InputStreamReader isr = null;
                java.io.BufferedReader br = null;
                try {
                    try {
                        android.util.Log.d(this.TAG, "waiting for in socket");
                        s = this.mServerSocket.accept();
                        is = s.getInputStream();
                        isr = new java.io.InputStreamReader(is);
                        br = new java.io.BufferedReader(isr);
                        java.lang.String lastValidData = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
                        while (true) {
                            java.lang.String data = br.readLine();
                            if (data == null) {
                                break;
                            }
                            lastValidData = data;
                            android.util.Log.d(this.TAG, "received: " + lastValidData);
                        }
                        br.close();
                        isr.close();
                        is.close();
                        s.close();
                        parseApi(lastValidData);
                        try {
                            isr.close();
                            if (is != null) {
                                is.close();
                            }
                            if (s != null) {
                                s.close();
                            }
                            br.close();
                        } catch (java.io.IOException e) {
                            e = e;
                            str = this.TAG;
                            message = e.getMessage();
                            android.util.Log.e(str, message, e);
                        }
                    } finally {
                        if (isr != null) {
                            try {
                            } catch (java.io.IOException e2) {
                            }
                        }
                    }
                } catch (java.lang.Exception e3) {
                    android.util.Log.e(this.TAG, e3.getMessage(), e3);
                    if (isr != null) {
                        try {
                            isr.close();
                        } catch (java.io.IOException e4) {
                            e = e4;
                            str = this.TAG;
                            message = e.getMessage();
                            android.util.Log.e(str, message, e);
                        }
                    }
                    if (is != null) {
                        is.close();
                    }
                    if (s != null) {
                        s.close();
                    }
                    if (br != null) {
                        br.close();
                    }
                }
            }
            android.util.Log.d(this.TAG, "service stoped");
        } catch (java.lang.Exception e5) {
            android.util.Log.e(this.TAG, e5.getMessage(), e5);
        }
    }

    public void close() {
        try {
            android.util.Log.d(this.TAG, "close");
            this.mKeepAlive = false;
            this.mServerSocket.close();
        } catch (java.io.IOException e) {
            android.util.Log.d(this.TAG, e.getMessage(), e);
        }
    }

    private void resetMicrophone() {
        if (!this.mIsMicphoneMute) {
            this.mAudioManager.setMicrophoneMute(false);
        }
    }

    private void setMicrophoneMute() {
        android.media.AudioManager audioManager = (android.media.AudioManager) this.mContext.getSystemService("audio");
        this.mAudioManager = audioManager;
        this.mIsMicphoneMute = audioManager.isMicrophoneMute();
        this.mAudioManager.setMicrophoneMute(true);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void parseApi(java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 1148
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ucar.vehiclesdk.test.UCarApiTestThread.parseApi(java.lang.String):void");
    }

    static /* synthetic */ boolean lambda$parseApi$0(java.lang.String f) {
        return !f.equals(com.share.connect.ShareLinkService.ACTION_INIT_SERVICE);
    }
}
