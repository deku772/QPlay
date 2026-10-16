package com.ucar.vehiclesdk;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface ICameraInfoListener {
    java.util.ArrayList<com.ucar.vehiclesdk.UCarCommon.CameraInfo> getAndroidCameraInfo();

    java.util.ArrayList<com.ucar.vehiclesdk.camera.AbstractCamera> getNativeCamera();
}
