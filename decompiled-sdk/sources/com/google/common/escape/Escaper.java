package com.google.common.escape;

@com.google.errorprone.annotations.DoNotMock("Use Escapers.nullEscaper() or another methods from the *Escapers classes")
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class Escaper {
    private final com.google.common.base.Function<java.lang.String, java.lang.String> asFunction = new com.google.common.base.Function<java.lang.String, java.lang.String>() { // from class: com.google.common.escape.Escaper.1
        @Override // com.google.common.base.Function
        public java.lang.String apply(java.lang.String from) {
            return com.google.common.escape.Escaper.this.escape(from);
        }
    };

    public abstract java.lang.String escape(java.lang.String str);

    protected Escaper() {
    }

    public final com.google.common.base.Function<java.lang.String, java.lang.String> asFunction() {
        return this.asFunction;
    }
}
