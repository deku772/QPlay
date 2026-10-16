package com.ucar.vehiclesdk.camera;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface AbstractCamera {
    void changeConfiguration(@androidx.annotation.NonNull android.view.Surface surface, android.util.Size size, android.util.Range<java.lang.Integer> range);

    void close();

    com.ucar.vehiclesdk.UCarCommon.CameraInfo getInfo() throws java.lang.Exception;

    void open(@androidx.annotation.NonNull com.ucar.vehiclesdk.camera.CameraProvider.ICameraStateCallback iCameraStateCallback);

    void startPreview(@androidx.annotation.NonNull android.view.Surface surface, @androidx.annotation.NonNull android.util.Range<java.lang.Integer> range);

    void takePicture();
}
