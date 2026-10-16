package edu.umd.cs.findbugs.annotations;

@java.lang.annotation.Target({java.lang.annotation.ElementType.METHOD})
@java.lang.Deprecated
@java.lang.annotation.Documented
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.CLASS)
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public @interface OverrideMustInvoke {
    edu.umd.cs.findbugs.annotations.When value() default edu.umd.cs.findbugs.annotations.When.ANYTIME;
}
