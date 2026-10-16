package edu.umd.cs.findbugs.annotations;

@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.CLASS)
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public @interface DesireWarning {
    edu.umd.cs.findbugs.annotations.Confidence confidence() default edu.umd.cs.findbugs.annotations.Confidence.LOW;

    int num() default 1;

    int rank() default 20;

    java.lang.String value();
}
