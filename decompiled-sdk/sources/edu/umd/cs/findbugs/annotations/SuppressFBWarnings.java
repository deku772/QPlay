package edu.umd.cs.findbugs.annotations;

@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.CLASS)
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public @interface SuppressFBWarnings {
    java.lang.String justification() default "";

    java.lang.String[] value() default {};
}
