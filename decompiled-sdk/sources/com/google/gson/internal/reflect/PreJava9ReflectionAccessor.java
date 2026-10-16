package com.google.gson.internal.reflect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class PreJava9ReflectionAccessor extends com.google.gson.internal.reflect.ReflectionAccessor {
    PreJava9ReflectionAccessor() {
    }

    @Override // com.google.gson.internal.reflect.ReflectionAccessor
    public void makeAccessible(java.lang.reflect.AccessibleObject ao) throws java.lang.SecurityException {
        ao.setAccessible(true);
    }
}
