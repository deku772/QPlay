package com.ucar.vehiclesdk.recorder;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class CarAudioRecorder extends java.lang.Thread {
    private static final long INTERVAL_RETRY = 10;
    public static final int MAX_RETRY_COUNT = 15;
    private static final java.lang.String TAG = "CarAudioRecorder";
    private static final java.util.concurrent.atomic.AtomicInteger sId = new java.util.concurrent.atomic.AtomicInteger(0);
    private final com.ucar.vehiclesdk.recorder.CarAudioRecorder.Callback mAudioCallback;
    private final com.ucar.vehiclesdk.recorder.AudioConfig mAudioConfig;
    private android.media.AudioRecord mAudioRecord;
    private android.media.audiofx.AcousticEchoCanceler mCanceler;
    private boolean mSupportStereoRecord;
    private final java.lang.String mTag = "CarAudioRecorder-" + sId.incrementAndGet();
    private int mAudioBufSize = 0;
    private boolean mIsRunning = false;

    public interface Callback {
        void onCarCallDataCallback(short[] sArr, int i);
    }

    public CarAudioRecorder(@androidx.annotation.NonNull com.ucar.vehiclesdk.recorder.AudioConfig audioConfig, boolean supportStereoRecord, @androidx.annotation.NonNull com.ucar.vehiclesdk.recorder.CarAudioRecorder.Callback callback) {
        this.mSupportStereoRecord = true;
        this.mAudioCallback = callback;
        this.mAudioConfig = audioConfig;
        this.mSupportStereoRecord = supportStereoRecord;
    }

    public synchronized void startRecording() {
        com.easy.logger.EasyLog.i(this.mTag, "startRecording, supportStereo: " + this.mSupportStereoRecord);
        if (initBuffer() && initRecorder()) {
            this.mIsRunning = true;
            start();
        }
    }

    private boolean initRecorder() throws java.lang.UnsupportedOperationException, java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        if (this.mAudioRecord == null) {
            android.media.AudioRecord.Builder builder = createAudioRecordBuilder();
            setSessionId(builder, com.ucar.vehiclesdk.player.MediaSessionProvider.getSessionId());
            try {
                android.media.AudioRecord audioRecordBuild = builder.build();
                this.mAudioRecord = audioRecordBuild;
                initAEC(audioRecordBuild.getAudioSessionId());
                return true;
            } catch (java.lang.UnsupportedOperationException e) {
                setSessionId(builder, 0);
                try {
                    android.media.AudioRecord audioRecordBuild2 = builder.build();
                    this.mAudioRecord = audioRecordBuild2;
                    initAEC(audioRecordBuild2.getAudioSessionId());
                    return true;
                } catch (java.lang.UnsupportedOperationException exception) {
                    com.easy.logger.EasyLog.w(this.mTag, "initRecorder failed.", exception);
                }
            }
        }
        return false;
    }

    private android.media.AudioRecord.Builder createAudioRecordBuilder() {
        android.media.AudioFormat.Builder audioFormatBuilder = new android.media.AudioFormat.Builder();
        if (12 == this.mAudioConfig.getChannel()) {
            audioFormatBuilder.setSampleRate(this.mSupportStereoRecord ? this.mAudioConfig.getSampleRate() : this.mAudioConfig.getSampleRate() * 2).setChannelMask(this.mSupportStereoRecord ? this.mAudioConfig.getChannel() : 16);
        } else {
            audioFormatBuilder.setSampleRate(this.mAudioConfig.getSampleRate()).setChannelMask(this.mAudioConfig.getChannel());
        }
        android.media.AudioFormat format = audioFormatBuilder.setEncoding(this.mAudioConfig.getFormat()).build();
        return new android.media.AudioRecord.Builder().setAudioFormat(format).setAudioSource(this.mAudioConfig.getSource()).setBufferSizeInBytes(this.mAudioBufSize);
    }

    private boolean initBuffer() {
        if (12 == this.mAudioConfig.getChannel()) {
            this.mAudioBufSize = android.media.AudioRecord.getMinBufferSize(this.mSupportStereoRecord ? this.mAudioConfig.getSampleRate() : this.mAudioConfig.getSampleRate() * 2, this.mSupportStereoRecord ? this.mAudioConfig.getChannel() : 16, this.mAudioConfig.getFormat());
        } else {
            this.mAudioBufSize = android.media.AudioRecord.getMinBufferSize(this.mAudioConfig.getSampleRate(), this.mAudioConfig.getChannel(), this.mAudioConfig.getFormat());
        }
        boolean result = this.mAudioBufSize != -2;
        if (!result) {
            com.easy.logger.EasyLog.e(this.mTag, "initBuffer error!");
        }
        return result;
    }

    public synchronized void stopRecording() {
        this.mIsRunning = false;
        interrupt();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean isRecording() {
        /*
            r2 = this;
            monitor-enter(r2)
            android.media.AudioRecord r0 = r2.mAudioRecord     // Catch: java.lang.Throwable -> L11
            if (r0 == 0) goto Le
            int r0 = r0.getRecordingState()     // Catch: java.lang.Throwable -> L11
            r1 = 3
            if (r0 != r1) goto Le
            r0 = 1
            goto Lf
        Le:
            r0 = 0
        Lf:
            monitor-exit(r2)
            return r0
        L11:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ucar.vehiclesdk.recorder.CarAudioRecorder.isRecording():boolean");
    }

    public boolean initAEC(int audioSession) {
        if (this.mCanceler != null) {
            return false;
        }
        if (!android.media.audiofx.AcousticEchoCanceler.isAvailable()) {
            com.easy.logger.EasyLog.i(TAG, "AcousticEchoCanceler is not available");
            return false;
        }
        android.media.audiofx.AcousticEchoCanceler acousticEchoCancelerCreate = android.media.audiofx.AcousticEchoCanceler.create(audioSession);
        this.mCanceler = acousticEchoCancelerCreate;
        if (acousticEchoCancelerCreate != null) {
            acousticEchoCancelerCreate.setEnabled(true);
            return this.mCanceler.getEnabled();
        }
        com.easy.logger.EasyLog.i(TAG, "AcousticEchoCanceler create failed");
        return false;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws java.lang.IllegalStateException, java.lang.InterruptedException {
        com.easy.logger.EasyLog.i(this.mTag, "audio recorder start");
        if (this.mAudioRecord.getState() != 0) {
            int retryCount = 15;
            while (true) {
                int retryCount2 = retryCount - 1;
                if (retryCount > 0 && this.mIsRunning) {
                    this.mAudioRecord.startRecording();
                    if (this.mAudioRecord.getRecordingState() == 3) {
                        break;
                    }
                    try {
                        java.lang.Thread.sleep(INTERVAL_RETRY);
                        retryCount = retryCount2;
                    } catch (java.lang.InterruptedException e) {
                        com.easy.logger.EasyLog.e(this.mTag, "sleep duration start recording error.", e);
                    }
                } else {
                    break;
                }
            }
            if (this.mAudioRecord.getRecordingState() == 3) {
                int size = this.mAudioBufSize / 2;
                short[] samples = new short[size];
                while (this.mIsRunning) {
                    int bufferRead = this.mAudioRecord.read(samples, 0, size);
                    if (bufferRead > 0) {
                        this.mAudioCallback.onCarCallDataCallback(samples, bufferRead);
                    }
                }
            }
        }
        this.mAudioRecord.release();
        this.mAudioRecord = null;
        android.media.audiofx.AcousticEchoCanceler acousticEchoCanceler = this.mCanceler;
        if (acousticEchoCanceler != null) {
            acousticEchoCanceler.release();
            this.mCanceler = null;
        }
        this.mIsRunning = false;
        com.easy.logger.EasyLog.d(this.mTag, "audio record released.");
    }

    private void setSessionId(@javax.annotation.Nullable android.media.AudioRecord.Builder builder, int sessionId) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        com.easy.logger.EasyLog.d(this.mTag, "setSessionId, id: " + sessionId);
        try {
            java.lang.reflect.Method method = android.media.AudioRecord.Builder.class.getDeclaredMethod("setSessionId", java.lang.Integer.TYPE);
            method.invoke(builder, java.lang.Integer.valueOf(sessionId));
        } catch (java.lang.IllegalAccessException | java.lang.NoSuchMethodException | java.lang.reflect.InvocationTargetException exception) {
            com.easy.logger.EasyLog.e(this.mTag, "set session id error, error msg = " + exception.getMessage());
        }
    }
}
