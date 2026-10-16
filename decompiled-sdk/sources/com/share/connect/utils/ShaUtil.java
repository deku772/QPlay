package com.share.connect.utils;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class ShaUtil {
    private static final java.lang.String TAG = "ShaUtil";

    public static java.lang.String sha256(java.lang.String string) throws java.security.NoSuchAlgorithmException {
        if (android.text.TextUtils.isEmpty(string)) {
            return com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        }
        try {
            java.security.MessageDigest md5 = java.security.MessageDigest.getInstance("sha-256");
            byte[] bytes = md5.digest(string.getBytes());
            java.lang.String result = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            for (byte b : bytes) {
                java.lang.String temp = java.lang.Integer.toHexString(b & com.google.common.primitives.UnsignedBytes.MAX_VALUE);
                if (temp.length() == 1) {
                    temp = "0" + temp;
                }
                result = result + temp;
            }
            return result;
        } catch (java.security.NoSuchAlgorithmException e) {
            com.easy.logger.EasyLog.e(TAG, "ShaUtil error", e);
            return com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        }
    }
}
