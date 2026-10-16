package com.share.connect.ble;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class EmojiUtils {
    private static final java.lang.String TAG = "EmojiUtils";

    public static java.lang.String substring(java.lang.String origin, int start, int end) {
        if (origin == null) {
            return null;
        }
        try {
            return origin.substring(origin.offsetByCodePoints(0, start), origin.offsetByCodePoints(0, end));
        } catch (java.lang.Exception e) {
            com.easy.logger.EasyLog.w(TAG, "Get substring by codePoint failed.", e);
            return origin.substring(start, end);
        }
    }

    public static int length(java.lang.String origin) {
        if (origin == null) {
            return 0;
        }
        return origin.codePointCount(0, origin.length());
    }
}
