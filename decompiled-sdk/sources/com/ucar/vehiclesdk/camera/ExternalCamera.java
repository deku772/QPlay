package com.ucar.vehiclesdk.camera;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class ExternalCamera implements com.ucar.vehiclesdk.camera.AbstractCamera {
    private static final java.lang.String TAG = "ExternalCamera";
    public com.ucar.vehiclesdk.UCarCommon.CameraInfo mCameraInfo;

    @Override // com.ucar.vehiclesdk.camera.AbstractCamera
    public com.ucar.vehiclesdk.UCarCommon.CameraInfo getInfo() throws java.lang.Exception {
        return null;
    }

    @Override // com.ucar.vehiclesdk.camera.AbstractCamera
    public void open(@androidx.annotation.NonNull com.ucar.vehiclesdk.camera.CameraProvider.ICameraStateCallback callback) {
        com.easy.logger.EasyLog.w(TAG, "open is not implemented yet");
    }

    @Override // com.ucar.vehiclesdk.camera.AbstractCamera
    public void close() {
        com.easy.logger.EasyLog.w(TAG, "close is not implemented yet");
    }

    @Override // com.ucar.vehiclesdk.camera.AbstractCamera
    public void startPreview(@androidx.annotation.NonNull android.view.Surface surface, @androidx.annotation.NonNull android.util.Range<java.lang.Integer> fpsRange) {
        com.easy.logger.EasyLog.w(TAG, "startPreview is not implemented yet");
    }

    @Override // com.ucar.vehiclesdk.camera.AbstractCamera
    public void changeConfiguration(@androidx.annotation.NonNull android.view.Surface surface, android.util.Size previewSize, android.util.Range<java.lang.Integer> fpsRange) {
        com.easy.logger.EasyLog.w(TAG, "changeConfiguration is not implemented yet");
    }

    @Override // com.ucar.vehiclesdk.camera.AbstractCamera
    public void takePicture() {
        com.easy.logger.EasyLog.w(TAG, "takePicture is not implemented yet");
    }
}
