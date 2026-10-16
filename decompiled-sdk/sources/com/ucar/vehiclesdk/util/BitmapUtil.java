package com.ucar.vehiclesdk.util;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class BitmapUtil {
    public static byte[] decodeResource(android.content.Context context, int id) {
        android.graphics.Bitmap bitmap = android.graphics.BitmapFactory.decodeResource(context.getResources(), id);
        java.io.ByteArrayOutputStream outputStream = new java.io.ByteArrayOutputStream();
        bitmap.compress(android.graphics.Bitmap.CompressFormat.PNG, 100, outputStream);
        bitmap.recycle();
        return outputStream.toByteArray();
    }
}
