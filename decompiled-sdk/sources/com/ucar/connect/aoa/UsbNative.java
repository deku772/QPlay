package com.ucar.connect.aoa;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class UsbNative {
    private static final int MAX_USBFS_BUFFER_SIZE = 16384;
    private static final java.lang.String TAG = "UsbNative";
    private static int sTargetSdkVersion;

    private static native int nativeBulkRead(int i, int i2, byte[] bArr, int i3, int i4, long j);

    private static native int nativeBulkWrite(int i, int i2, byte[] bArr, int i3, int i4, long j);

    static {
        java.lang.System.loadLibrary("usbio");
        sTargetSdkVersion = -1;
    }

    private static int getMaxTransferLength(int request) {
        int i = sTargetSdkVersion;
        if (i == -1) {
            return -1;
        }
        if (i < 28 && request > MAX_USBFS_BUFFER_SIZE) {
            return MAX_USBFS_BUFFER_SIZE;
        }
        return request;
    }

    public static void initialize(int sdkVersion) {
        sTargetSdkVersion = sdkVersion;
    }

    public static int bulkRead(android.hardware.usb.UsbDeviceConnection connection, android.hardware.usb.UsbEndpoint ep, byte[] data, int offset, int len, long timeout) {
        int len2 = getMaxTransferLength(len);
        if (connection == null || data == null || ep == null || len2 < 0 || offset < 0 || offset + len2 > data.length) {
            com.easy.logger.EasyLog.e(TAG, "invalid parameter for bulkRead");
            return -android.system.OsConstants.EINVAL;
        }
        if (ep.getDirection() != 128) {
            com.easy.logger.EasyLog.e(TAG, "wrong direction of usb endpoint for bulkRead");
            return -android.system.OsConstants.EINVAL;
        }
        return nativeBulkRead(connection.getFileDescriptor(), ep.getAddress(), data, offset, len2, timeout);
    }

    public static int bulkWrite(android.hardware.usb.UsbDeviceConnection connection, android.hardware.usb.UsbEndpoint ep, byte[] data, int offset, int len, long timeout) {
        int len2 = getMaxTransferLength(len);
        if (connection == null || data == null || ep == null || len2 < 0 || offset < 0 || offset + len2 > data.length) {
            com.easy.logger.EasyLog.e(TAG, "invalid parameter for bulkWrite");
            return -android.system.OsConstants.EINVAL;
        }
        if (ep.getDirection() != 0) {
            com.easy.logger.EasyLog.e(TAG, "wrong direction of usb endpoint for bulkWrite");
            return -android.system.OsConstants.EINVAL;
        }
        return nativeBulkWrite(connection.getFileDescriptor(), ep.getAddress(), data, offset, len2, timeout);
    }
}
