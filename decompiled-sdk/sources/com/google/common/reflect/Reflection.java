package com.google.common.reflect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Reflection {
    public static java.lang.String getPackageName(java.lang.Class<?> clazz) {
        return getPackageName(clazz.getName());
    }

    public static java.lang.String getPackageName(java.lang.String classFullName) {
        int lastDot = classFullName.lastIndexOf(46);
        return lastDot < 0 ? com.share.connect.ShareLinkService.ACTION_INIT_SERVICE : classFullName.substring(0, lastDot);
    }

    public static void initialize(java.lang.Class<?>... classes) throws java.lang.ClassNotFoundException {
        for (java.lang.Class<?> clazz : classes) {
            try {
                java.lang.Class.forName(clazz.getName(), true, clazz.getClassLoader());
            } catch (java.lang.ClassNotFoundException e) {
                throw new java.lang.AssertionError(e);
            }
        }
    }

    public static <T> T newProxy(java.lang.Class<T> interfaceType, java.lang.reflect.InvocationHandler handler) throws java.lang.IllegalArgumentException {
        com.google.common.base.Preconditions.checkNotNull(handler);
        com.google.common.base.Preconditions.checkArgument(interfaceType.isInterface(), "%s is not an interface", interfaceType);
        java.lang.Object object = java.lang.reflect.Proxy.newProxyInstance(interfaceType.getClassLoader(), new java.lang.Class[]{interfaceType}, handler);
        return interfaceType.cast(object);
    }

    private Reflection() {
    }
}
