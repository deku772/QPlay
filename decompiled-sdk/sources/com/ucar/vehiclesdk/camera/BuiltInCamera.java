package com.ucar.vehiclesdk.camera;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class BuiltInCamera implements com.ucar.vehiclesdk.camera.AbstractCamera {
    private static final java.lang.String TAG = "BuiltInCamera";
    private final android.hardware.camera2.CameraManager mCameraManager;
    private android.view.Surface mEncoderSurface;
    private final java.lang.String mId;
    private final java.lang.String mName;
    private android.hardware.camera2.CameraDevice mCameraDevice = null;
    private android.hardware.camera2.CaptureRequest.Builder mCaptureRequestBuilder = null;
    private android.hardware.camera2.CameraCaptureSession mCaptureSession = null;
    private final java.util.concurrent.atomic.AtomicBoolean mOpened = new java.util.concurrent.atomic.AtomicBoolean(false);
    private final android.hardware.camera2.CameraCaptureSession.StateCallback mSessionCallback = new android.hardware.camera2.CameraCaptureSession.StateCallback() { // from class: com.ucar.vehiclesdk.camera.BuiltInCamera.2
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(@androidx.annotation.NonNull android.hardware.camera2.CameraCaptureSession session) throws android.hardware.camera2.CameraAccessException {
            if (!com.ucar.vehiclesdk.camera.BuiltInCamera.this.mOpened.get()) {
                com.easy.logger.EasyLog.d(com.ucar.vehiclesdk.camera.BuiltInCamera.TAG, "onConfigured, camera " + com.ucar.vehiclesdk.camera.BuiltInCamera.this.mId + " has closed");
                return;
            }
            com.ucar.vehiclesdk.camera.BuiltInCamera.this.mCaptureSession = session;
            try {
                com.ucar.vehiclesdk.camera.BuiltInCamera.this.mCaptureSession.setRepeatingRequest(com.ucar.vehiclesdk.camera.BuiltInCamera.this.mCaptureRequestBuilder.build(), null, null);
            } catch (android.hardware.camera2.CameraAccessException | java.lang.IllegalStateException e) {
                com.ucar.vehiclesdk.camera.BuiltInCamera.this.mOpened.set(false);
                com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.camera.BuiltInCamera.TAG, "onConfigured, setRepeatingRequest: " + e.getMessage());
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(@androidx.annotation.NonNull android.hardware.camera2.CameraCaptureSession session) {
            com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.camera.BuiltInCamera.TAG, "onConfigureFailed");
            com.ucar.vehiclesdk.camera.BuiltInCamera.this.mOpened.set(false);
        }
    };

    public BuiltInCamera(@androidx.annotation.NonNull android.hardware.camera2.CameraManager cameraManager, java.lang.String id, java.lang.String name) {
        this.mCameraManager = cameraManager;
        this.mId = id;
        this.mName = name;
    }

    @Override // com.ucar.vehiclesdk.camera.AbstractCamera
    public com.ucar.vehiclesdk.UCarCommon.CameraInfo getInfo() throws java.lang.Exception {
        android.hardware.camera2.CameraCharacteristics characteristics = this.mCameraManager.getCameraCharacteristics(this.mId);
        int lensFacing = ((java.lang.Integer) characteristics.get(android.hardware.camera2.CameraCharacteristics.LENS_FACING)).intValue();
        if (lensFacing == 0) {
            lensFacing = 1;
        } else if (lensFacing == 1) {
            lensFacing = 0;
        }
        int orientation = ((java.lang.Integer) characteristics.get(android.hardware.camera2.CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
        android.hardware.camera2.params.StreamConfigurationMap map = (android.hardware.camera2.params.StreamConfigurationMap) characteristics.get(android.hardware.camera2.CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        android.util.Size[] size = map.getOutputSizes(android.view.SurfaceHolder.class);
        android.util.Range<java.lang.Integer>[] fpsRanges = (android.util.Range[]) characteristics.get(android.hardware.camera2.CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        return new com.ucar.vehiclesdk.UCarCommon.CameraInfo(this.mId, this.mName, com.ucar.vehiclesdk.UCarCommon.LensFacing.fromInt(lensFacing), com.ucar.vehiclesdk.UCarCommon.Orientation.fromInt(orientation), size, fpsRanges);
    }

    @Override // com.ucar.vehiclesdk.camera.AbstractCamera
    @android.annotation.SuppressLint({"MissingPermission"})
    public void open(@androidx.annotation.NonNull final com.ucar.vehiclesdk.camera.CameraProvider.ICameraStateCallback callback) throws android.hardware.camera2.CameraAccessException {
        com.easy.logger.EasyLog.d(TAG, "open");
        try {
            this.mCameraManager.openCamera(this.mId, new android.hardware.camera2.CameraDevice.StateCallback() { // from class: com.ucar.vehiclesdk.camera.BuiltInCamera.1
                @Override // android.hardware.camera2.CameraDevice.StateCallback
                public void onOpened(android.hardware.camera2.CameraDevice camera) {
                    com.ucar.vehiclesdk.camera.BuiltInCamera.this.mOpened.set(true);
                    com.ucar.vehiclesdk.camera.BuiltInCamera.this.mCameraDevice = camera;
                    callback.onOpened();
                }

                @Override // android.hardware.camera2.CameraDevice.StateCallback
                public void onDisconnected(android.hardware.camera2.CameraDevice camera) {
                    com.ucar.vehiclesdk.camera.BuiltInCamera.this.mOpened.set(false);
                    com.ucar.vehiclesdk.camera.BuiltInCamera.this.mCameraDevice = null;
                    callback.onDisconnected();
                }

                @Override // android.hardware.camera2.CameraDevice.StateCallback
                public void onError(android.hardware.camera2.CameraDevice camera, int error) {
                    com.ucar.vehiclesdk.camera.BuiltInCamera.this.mOpened.set(false);
                    com.ucar.vehiclesdk.camera.BuiltInCamera.this.mCameraDevice = null;
                    callback.onError(error, com.share.connect.ShareLinkService.ACTION_INIT_SERVICE);
                }

                @Override // android.hardware.camera2.CameraDevice.StateCallback
                public void onClosed(android.hardware.camera2.CameraDevice camera) {
                    com.ucar.vehiclesdk.camera.BuiltInCamera.this.mOpened.set(false);
                    com.ucar.vehiclesdk.camera.BuiltInCamera.this.mCameraDevice = null;
                    callback.onClosed();
                }
            }, (android.os.Handler) null);
        } catch (android.hardware.camera2.CameraAccessException | java.lang.IllegalArgumentException e) {
            this.mOpened.set(false);
            com.easy.logger.EasyLog.e(TAG, "open, openCamera: " + e.getMessage());
            callback.onError(-1, e.getMessage());
        }
    }

    @Override // com.ucar.vehiclesdk.camera.AbstractCamera
    public void close() throws android.hardware.camera2.CameraAccessException {
        com.easy.logger.EasyLog.d(TAG, "close");
        this.mOpened.set(false);
        android.hardware.camera2.CameraCaptureSession cameraCaptureSession = this.mCaptureSession;
        if (cameraCaptureSession != null) {
            try {
                cameraCaptureSession.stopRepeating();
                this.mCaptureSession = null;
            } catch (android.hardware.camera2.CameraAccessException | java.lang.IllegalStateException e) {
                com.easy.logger.EasyLog.e(TAG, "close, stopRepeating: " + e.getMessage());
            }
        }
        android.hardware.camera2.CameraDevice cameraDevice = this.mCameraDevice;
        if (cameraDevice != null) {
            cameraDevice.close();
            this.mCameraDevice = null;
        }
    }

    @Override // com.ucar.vehiclesdk.camera.AbstractCamera
    public void startPreview(@androidx.annotation.NonNull android.view.Surface surface, @androidx.annotation.NonNull android.util.Range<java.lang.Integer> fpsRange) throws android.hardware.camera2.CameraAccessException {
        try {
            android.hardware.camera2.CaptureRequest.Builder builderCreateCaptureRequest = this.mCameraDevice.createCaptureRequest(1);
            this.mCaptureRequestBuilder = builderCreateCaptureRequest;
            builderCreateCaptureRequest.set(android.hardware.camera2.CaptureRequest.CONTROL_AF_MODE, 3);
            this.mCaptureRequestBuilder.set(android.hardware.camera2.CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, fpsRange);
            this.mCaptureRequestBuilder.addTarget(surface);
            this.mEncoderSurface = surface;
            this.mCameraDevice.createCaptureSession(java.util.Collections.singletonList(surface), this.mSessionCallback, null);
        } catch (android.hardware.camera2.CameraAccessException e) {
            this.mOpened.set(false);
            com.easy.logger.EasyLog.e(TAG, "startPreview, createCaptureSession: " + e.getMessage());
        }
    }

    @Override // com.ucar.vehiclesdk.camera.AbstractCamera
    public void changeConfiguration(@androidx.annotation.NonNull android.view.Surface surface, android.util.Size previewSize, android.util.Range<java.lang.Integer> fpsRange) throws android.hardware.camera2.CameraAccessException {
        android.hardware.camera2.CameraCaptureSession cameraCaptureSession = this.mCaptureSession;
        if (cameraCaptureSession != null) {
            try {
                cameraCaptureSession.stopRepeating();
            } catch (android.hardware.camera2.CameraAccessException e) {
                com.easy.logger.EasyLog.e(TAG, "changeConfiguration, stopRepeating: " + e.getMessage());
            }
        }
        android.hardware.camera2.CaptureRequest.Builder builder = this.mCaptureRequestBuilder;
        if (builder != null && this.mCameraDevice != null) {
            builder.removeTarget(this.mEncoderSurface);
            this.mEncoderSurface = surface;
            this.mCaptureRequestBuilder.addTarget(surface);
            try {
                this.mCameraDevice.createCaptureSession(java.util.Collections.singletonList(surface), this.mSessionCallback, null);
            } catch (android.hardware.camera2.CameraAccessException e2) {
                this.mOpened.set(false);
                com.easy.logger.EasyLog.e(TAG, "changeConfiguration, createCaptureSession: " + e2.getMessage());
            }
        }
    }

    @Override // com.ucar.vehiclesdk.camera.AbstractCamera
    public void takePicture() {
        com.easy.logger.EasyLog.w(TAG, "This feature is not implemented yet");
    }
}
