package com.google.common.reflect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
abstract class TypeCapture<T> {
    TypeCapture() {
    }

    final java.lang.reflect.Type capture() {
        java.lang.reflect.Type superclass = getClass().getGenericSuperclass();
        com.google.common.base.Preconditions.checkArgument(superclass instanceof java.lang.reflect.ParameterizedType, "%s isn't parameterized", superclass);
        return ((java.lang.reflect.ParameterizedType) superclass).getActualTypeArguments()[0];
    }
}
