package edu.umd.cs.findbugs.annotations;

@java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.CONSTRUCTOR})
@java.lang.Deprecated
@java.lang.annotation.Documented
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.CLASS)
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public @interface CheckReturnValue {
    edu.umd.cs.findbugs.annotations.Confidence confidence() default edu.umd.cs.findbugs.annotations.Confidence.MEDIUM;

    java.lang.String explanation() default "";

    @java.lang.Deprecated
    edu.umd.cs.findbugs.annotations.Priority priority() default edu.umd.cs.findbugs.annotations.Priority.MEDIUM;
}
