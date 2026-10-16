package com.google.errorprone.annotations;

@java.lang.annotation.Target({java.lang.annotation.ElementType.CONSTRUCTOR, java.lang.annotation.ElementType.METHOD})
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public @interface RestrictedApi {
    java.lang.String allowedOnPath() default "";

    java.lang.String explanation();

    java.lang.String link();

    java.lang.Class<? extends java.lang.annotation.Annotation>[] whitelistAnnotations() default {};

    java.lang.Class<? extends java.lang.annotation.Annotation>[] whitelistWithWarningAnnotations() default {};
}
