package com.google.gson.internal;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Primitives {
    private Primitives() {
    }

    public static boolean isPrimitive(java.lang.reflect.Type type) {
        return (type instanceof java.lang.Class) && ((java.lang.Class) type).isPrimitive();
    }

    public static boolean isWrapperType(java.lang.reflect.Type type) {
        return type == java.lang.Integer.class || type == java.lang.Float.class || type == java.lang.Byte.class || type == java.lang.Double.class || type == java.lang.Long.class || type == java.lang.Character.class || type == java.lang.Boolean.class || type == java.lang.Short.class || type == java.lang.Void.class;
    }

    public static <T> java.lang.Class<T> wrap(java.lang.Class<T> type) {
        return type == java.lang.Integer.TYPE ? java.lang.Integer.class : type == java.lang.Float.TYPE ? java.lang.Float.class : type == java.lang.Byte.TYPE ? java.lang.Byte.class : type == java.lang.Double.TYPE ? java.lang.Double.class : type == java.lang.Long.TYPE ? java.lang.Long.class : type == java.lang.Character.TYPE ? java.lang.Character.class : type == java.lang.Boolean.TYPE ? java.lang.Boolean.class : type == java.lang.Short.TYPE ? java.lang.Short.class : type == java.lang.Void.TYPE ? java.lang.Void.class : type;
    }

    public static <T> java.lang.Class<T> unwrap(java.lang.Class<T> type) {
        return type == java.lang.Integer.class ? java.lang.Integer.TYPE : type == java.lang.Float.class ? java.lang.Float.TYPE : type == java.lang.Byte.class ? java.lang.Byte.TYPE : type == java.lang.Double.class ? java.lang.Double.TYPE : type == java.lang.Long.class ? java.lang.Long.TYPE : type == java.lang.Character.class ? java.lang.Character.TYPE : type == java.lang.Boolean.class ? java.lang.Boolean.TYPE : type == java.lang.Short.class ? java.lang.Short.TYPE : type == java.lang.Void.class ? java.lang.Void.TYPE : type;
    }
}
