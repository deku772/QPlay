package com.ucar.vehiclesdk.test;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class TestUtil {
    public static boolean needApiTest() throws java.lang.NoSuchMethodException, java.lang.ClassNotFoundException, java.lang.SecurityException {
        java.lang.String enable = getProperty("ucar.test.mode", "false");
        return enable != null && enable.equals("true");
    }

    public static boolean needActionTest() throws java.lang.NoSuchMethodException, java.lang.ClassNotFoundException, java.lang.SecurityException {
        java.lang.String enable = getProperty("ucar.test.action", "false");
        return enable != null && enable.equals("true");
    }

    private static java.lang.String getProperty(java.lang.String key, java.lang.String defaultValue) throws java.lang.NoSuchMethodException, java.lang.ClassNotFoundException, java.lang.SecurityException {
        try {
            java.lang.Class<?> c = java.lang.Class.forName("android.os.SystemProperties");
            java.lang.reflect.Method get = c.getMethod("get", java.lang.String.class, java.lang.String.class);
            java.lang.String value = (java.lang.String) get.invoke(c, key, defaultValue);
            return value;
        } catch (java.lang.Exception e) {
            e.printStackTrace();
            return defaultValue;
        }
    }
}
