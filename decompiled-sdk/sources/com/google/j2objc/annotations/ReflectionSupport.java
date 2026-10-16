package com.google.j2objc.annotations;

@java.lang.annotation.Target({java.lang.annotation.ElementType.TYPE, java.lang.annotation.ElementType.PACKAGE})
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.CLASS)
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public @interface ReflectionSupport {

    public enum Level {
        NATIVE_ONLY,
        FULL
    }

    com.google.j2objc.annotations.ReflectionSupport.Level value();
}
