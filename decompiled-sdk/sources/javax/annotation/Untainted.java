package javax.annotation;

@javax.annotation.meta.TypeQualifier
@java.lang.annotation.Documented
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public @interface Untainted {
    javax.annotation.meta.When when() default javax.annotation.meta.When.ALWAYS;
}
