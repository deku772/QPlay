package com.ucar.vehiclesdk.util;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class PlatformUtil {
    private static final java.lang.String HARDWARE_QCOM = "qcom";

    private PlatformUtil() {
    }

    public static boolean isQCOMPlatform() {
        java.lang.String hardware = android.os.Build.HARDWARE;
        if (!android.text.TextUtils.isEmpty(hardware)) {
            return hardware.matches(HARDWARE_QCOM);
        }
        return false;
    }
}
