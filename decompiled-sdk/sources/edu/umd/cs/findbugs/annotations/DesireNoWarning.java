package edu.umd.cs.findbugs.annotations;

@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.CLASS)
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public @interface DesireNoWarning {
    edu.umd.cs.findbugs.annotations.Confidence confidence() default edu.umd.cs.findbugs.annotations.Confidence.LOW;

    int num() default 0;

    @java.lang.Deprecated
    edu.umd.cs.findbugs.annotations.Priority priority() default edu.umd.cs.findbugs.annotations.Priority.LOW;

    java.lang.String value();
}
