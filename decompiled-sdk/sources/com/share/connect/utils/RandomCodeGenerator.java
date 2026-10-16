package com.share.connect.utils;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class RandomCodeGenerator {
    public static java.lang.String generateAuthentication(int length) {
        java.util.Random random = new java.util.Random(java.util.UUID.randomUUID().getMostSignificantBits());
        char[] chars = "`-=~!@#$%^&*()_+,./;'[]\\<>?:\"{}|abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".toCharArray();
        java.lang.StringBuilder builder = new java.lang.StringBuilder();
        for (int i = 0; i < length; i++) {
            int index = random.nextInt(chars.length);
            builder.append(chars[index]);
        }
        return builder.toString();
    }

    public static java.lang.String generatePinCode(int length) {
        java.lang.StringBuilder stringBuilder = new java.lang.StringBuilder();
        java.util.Random random = new java.util.Random();
        if (length > 0) {
            for (int i = 0; i < length; i++) {
                stringBuilder.append(random.nextInt(10));
            }
        }
        return stringBuilder.toString();
    }
}
