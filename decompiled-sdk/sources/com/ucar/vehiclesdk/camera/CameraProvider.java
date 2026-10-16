package com.ucar.vehiclesdk.camera;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class CameraProvider {
    private static final java.lang.String CAMERA_ID = "1";
    private static final java.lang.String CAMERA_NAME = "Car_Camera_1";
    private static volatile com.ucar.vehiclesdk.camera.CameraProvider INSTANCE = null;
    private static final java.lang.String TAG = "CameraProvider";
    private android.content.Context mContext;
    private static short mFrameNumber = 0;
    private static android.hardware.camera2.CameraManager mCameraManager = null;
    private final java.util.Map<java.lang.String, com.ucar.vehiclesdk.camera.AbstractCamera> mCameras = new java.util.concurrent.ConcurrentHashMap();
    private com.ucar.vehiclesdk.camera.VideoEncoder mEncoder = null;
    private java.lang.String mActiveCameraId = null;
    private java.lang.String mClosingCameraId = null;
    private final com.ucar.vehiclesdk.camera.VideoEncoder.Callback mEncoderCallback = new com.ucar.vehiclesdk.camera.VideoEncoder.Callback() { // from class: com.ucar.vehiclesdk.camera.CameraProvider.2
        @Override // com.ucar.vehiclesdk.camera.VideoEncoder.Callback
        public void onFrameReady(java.nio.ByteBuffer buffer, int flag) {
            com.ucar.vehiclesdk.UCarAdapter.getInstance().sendCameraData(com.ucar.vehiclesdk.UCarCommon.VideoType.STREAM_CAMERA_PREVIEW, buffer, com.ucar.vehiclesdk.camera.CameraProvider.access$208());
        }

        @Override // com.ucar.vehiclesdk.camera.VideoEncoder.Callback
        public void onError(java.lang.String msg) {
            com.ucar.vehiclesdk.UCarAdapter.getInstance().notifyCameraStateChanged(com.ucar.vehiclesdk.camera.CameraProvider.this.mActiveCameraId, com.ucar.vehiclesdk.UCarCommon.CameraState.CAMERA_STATE_ERROR);
        }
    };

    public interface ICameraStateCallback {
        void onClosed();

        void onDisconnected();

        void onError(int i, java.lang.String str);

        void onOpened();
    }

    static /* synthetic */ short access$208() {
        short s = mFrameNumber;
        mFrameNumber = (short) (s + 1);
        return s;
    }

    public static synchronized com.ucar.vehiclesdk.camera.CameraProvider getInstance(@androidx.annotation.NonNull android.content.Context context) {
        if (INSTANCE == null) {
            INSTANCE = new com.ucar.vehiclesdk.camera.CameraProvider(context);
        }
        return INSTANCE;
    }

    public CameraProvider(@androidx.annotation.NonNull android.content.Context context) {
        this.mContext = context;
        mCameraManager = (android.hardware.camera2.CameraManager) context.getSystemService("camera");
        com.easy.logger.EasyLog.d(TAG, "CarCameraProvider getSystemService: context=" + context);
        mCameraManager.registerAvailabilityCallback(new android.hardware.camera2.CameraManager.AvailabilityCallback() { // from class: com.ucar.vehiclesdk.camera.CameraProvider.1
            @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
            public void onCameraAvailable(@androidx.annotation.NonNull java.lang.String cameraId) {
                com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.camera.CameraProvider.TAG, "onCameraAvailable " + cameraId);
                if (cameraId.equals(com.ucar.vehiclesdk.camera.CameraProvider.this.mClosingCameraId)) {
                    com.ucar.vehiclesdk.camera.CameraProvider.this.mClosingCameraId = null;
                } else if (cameraId.equals(com.ucar.vehiclesdk.camera.CameraProvider.this.mActiveCameraId)) {
                    com.ucar.vehiclesdk.UCarAdapter.getInstance().notifyCameraStateChanged(cameraId, com.ucar.vehiclesdk.UCarCommon.CameraState.CAMERA_STATE_PREEMPTED);
                }
            }

            @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
            public void onCameraUnavailable(@androidx.annotation.NonNull java.lang.String cameraId) {
                com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.camera.CameraProvider.TAG, "onCameraUnavailable " + cameraId);
            }
        }, (android.os.Handler) null);
    }

    public void registerCarCameras(java.util.ArrayList<com.ucar.vehiclesdk.UCarCommon.CameraInfo> cameras) {
        com.easy.logger.EasyLog.d(TAG, "registerCarCameras: register android builtin Cameras");
        java.util.Iterator<com.ucar.vehiclesdk.UCarCommon.CameraInfo> it = cameras.iterator();
        while (it.hasNext()) {
            com.ucar.vehiclesdk.UCarCommon.CameraInfo info = it.next();
            java.lang.String id = info.getId();
            if (!this.mCameras.containsKey(id)) {
                com.ucar.vehiclesdk.camera.AbstractCamera camera = new com.ucar.vehiclesdk.camera.BuiltInCamera(mCameraManager, id, info.getName());
                addCamera(camera);
            }
        }
    }

    public void registerExternalCarCameras(java.util.ArrayList<com.ucar.vehiclesdk.camera.AbstractCamera> externalCameras) {
        com.easy.logger.EasyLog.w(TAG, "registerExternalCarCameras: This feature is not implemented yet");
    }

    public void unregisterCameras() {
        try {
            com.easy.logger.EasyLog.d(TAG, "unregister all Cameras");
            com.ucar.vehiclesdk.UCarAdapter.getInstance().removeCamera((java.lang.String[]) this.mCameras.keySet().toArray(new java.lang.String[this.mCameras.size()]));
            release();
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "unregisterCameras" + e.getMessage());
        }
    }

    public void onCarCameraRequest(java.lang.String deviceID, com.ucar.vehiclesdk.UCarCommon.CameraAction action, android.util.Size previewSize, android.util.Range<java.lang.Integer> fpsRange) {
        android.util.Log.d(TAG, "onCarCameraRequest action = " + action);
        int i = com.ucar.vehiclesdk.camera.CameraProvider.AnonymousClass4.$SwitchMap$com$ucar$vehiclesdk$UCarCommon$CameraAction[action.ordinal()];
        if (i != 1) {
            if (i == 2) {
                closeCamera(deviceID);
            }
        } else if (androidx.core.app.ActivityCompat.checkSelfPermission(this.mContext, "android.permission.CAMERA") != 0) {
            com.ucar.vehiclesdk.UCarAdapter.getInstance().notifyCameraStateChanged(deviceID, com.ucar.vehiclesdk.UCarCommon.CameraState.CAMERA_STATE_NO_PERMISSION);
        } else {
            openCamera(deviceID, previewSize, fpsRange);
        }
    }

    /* renamed from: com.ucar.vehiclesdk.camera.CameraProvider$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$ucar$vehiclesdk$UCarCommon$CameraAction;

        static {
            int[] iArr = new int[com.ucar.vehiclesdk.UCarCommon.CameraAction.values().length];
            $SwitchMap$com$ucar$vehiclesdk$UCarCommon$CameraAction = iArr;
            try {
                iArr[com.ucar.vehiclesdk.UCarCommon.CameraAction.CAMERA_OPEN.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$ucar$vehiclesdk$UCarCommon$CameraAction[com.ucar.vehiclesdk.UCarCommon.CameraAction.CAMERA_CLOSE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
        }
    }

    protected void finalize() throws java.lang.Throwable {
        try {
            release();
        } finally {
            super.finalize();
        }
    }

    public void addCamera(com.ucar.vehiclesdk.camera.AbstractCamera camera) {
        try {
            com.ucar.vehiclesdk.UCarAdapter.getInstance().addCamera(camera.getInfo());
            this.mCameras.put(camera.getInfo().getId(), camera);
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "addCamera" + e.getMessage());
        }
    }

    public void removeCamera(com.ucar.vehiclesdk.camera.AbstractCamera camera) {
        try {
            com.ucar.vehiclesdk.UCarAdapter.getInstance().removeCamera(new java.lang.String[]{camera.getInfo().getId()});
            this.mCameras.remove(camera.getInfo().getId());
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.e(TAG, "removeCamera" + e.getMessage());
        }
    }

    public synchronized void openCamera(final java.lang.String cameraId, final android.util.Size previewSize, final android.util.Range<java.lang.Integer> fpsRange) {
        com.ucar.vehiclesdk.camera.AbstractCamera last;
        com.easy.logger.EasyLog.d(TAG, "openCamera cameraId=" + cameraId + ", width=" + previewSize.getWidth() + ", height=" + previewSize.getHeight() + ", fpsRange=(" + fpsRange.getLower() + ", " + fpsRange.getUpper() + ")");
        if (android.text.TextUtils.isEmpty(cameraId.trim())) {
            com.easy.logger.EasyLog.w(TAG, "openCamera: cameraId should never be empty");
            return;
        }
        final com.ucar.vehiclesdk.camera.AbstractCamera camera = this.mCameras.get(cameraId);
        if (camera == null) {
            com.easy.logger.EasyLog.w(TAG, "openCamera: camera:" + cameraId + " is not available");
            return;
        }
        if (cameraId.equals(this.mActiveCameraId)) {
            com.easy.logger.EasyLog.d(TAG, "openCamera: already exist, configure camera:" + cameraId);
            com.ucar.vehiclesdk.camera.VideoEncoder videoEncoder = this.mEncoder;
            if (videoEncoder != null) {
                videoEncoder.stop();
                this.mEncoder = null;
            }
            com.ucar.vehiclesdk.camera.VideoEncoder videoEncoder2 = new com.ucar.vehiclesdk.camera.VideoEncoder(previewSize, ((java.lang.Integer) fpsRange.getUpper()).intValue(), this.mEncoderCallback);
            this.mEncoder = videoEncoder2;
            android.view.Surface surface = videoEncoder2.createInputSurface();
            if (surface != null) {
                camera.changeConfiguration(surface, previewSize, fpsRange);
                this.mEncoder.start();
            }
            return;
        }
        if (!android.text.TextUtils.isEmpty(this.mActiveCameraId) && (last = this.mCameras.get(this.mActiveCameraId)) != null) {
            last.close();
        }
        mFrameNumber = (short) 0;
        camera.open(new com.ucar.vehiclesdk.camera.CameraProvider.ICameraStateCallback() { // from class: com.ucar.vehiclesdk.camera.CameraProvider.3
            @Override // com.ucar.vehiclesdk.camera.CameraProvider.ICameraStateCallback
            public void onOpened() throws java.io.IOException {
                com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.camera.CameraProvider.TAG, "onOpened");
                com.ucar.vehiclesdk.UCarAdapter.getInstance().notifyCameraStateChanged(cameraId, com.ucar.vehiclesdk.UCarCommon.CameraState.CAMERA_STATE_OPENED);
                com.ucar.vehiclesdk.camera.CameraProvider.this.mEncoder = new com.ucar.vehiclesdk.camera.VideoEncoder(previewSize, ((java.lang.Integer) fpsRange.getUpper()).intValue(), com.ucar.vehiclesdk.camera.CameraProvider.this.mEncoderCallback);
                android.view.Surface surface2 = com.ucar.vehiclesdk.camera.CameraProvider.this.mEncoder.createInputSurface();
                if (surface2 != null) {
                    camera.startPreview(surface2, fpsRange);
                    com.ucar.vehiclesdk.camera.CameraProvider.this.mEncoder.start();
                }
            }

            @Override // com.ucar.vehiclesdk.camera.CameraProvider.ICameraStateCallback
            public void onDisconnected() {
                com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.camera.CameraProvider.TAG, "onDisconnected");
                com.ucar.vehiclesdk.camera.CameraProvider.this.closeCamera(cameraId);
            }

            @Override // com.ucar.vehiclesdk.camera.CameraProvider.ICameraStateCallback
            public void onError(int code, java.lang.String reason) {
                com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.camera.CameraProvider.TAG, "onError");
                com.ucar.vehiclesdk.UCarAdapter.getInstance().notifyCameraStateChanged(cameraId, com.ucar.vehiclesdk.UCarCommon.CameraState.CAMERA_STATE_ERROR);
                com.ucar.vehiclesdk.camera.CameraProvider.this.closeCamera(cameraId);
            }

            @Override // com.ucar.vehiclesdk.camera.CameraProvider.ICameraStateCallback
            public void onClosed() {
                com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.camera.CameraProvider.TAG, "onClosed");
                com.ucar.vehiclesdk.UCarAdapter.getInstance().notifyCameraStateChanged(cameraId, com.ucar.vehiclesdk.UCarCommon.CameraState.CAMERA_STATE_CLOSED);
            }
        });
        this.mActiveCameraId = cameraId;
    }

    public synchronized void closeCamera(java.lang.String cameraId) {
        com.ucar.vehiclesdk.camera.AbstractCamera camera;
        if (cameraId == null) {
            return;
        }
        this.mClosingCameraId = cameraId;
        this.mActiveCameraId = null;
        mFrameNumber = (short) 0;
        if (this.mCameras.containsKey(cameraId) && (camera = this.mCameras.get(cameraId)) != null) {
            camera.close();
        }
        com.ucar.vehiclesdk.camera.VideoEncoder videoEncoder = this.mEncoder;
        if (videoEncoder != null) {
            videoEncoder.stop();
            this.mEncoder = null;
        }
    }

    public void release() {
        closeCamera(this.mActiveCameraId);
        this.mCameras.clear();
    }
}
