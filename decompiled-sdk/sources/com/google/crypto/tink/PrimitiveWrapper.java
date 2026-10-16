package com.google.crypto.tink;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface PrimitiveWrapper<B, P> {
    java.lang.Class<B> getInputPrimitiveClass();

    java.lang.Class<P> getPrimitiveClass();

    P wrap(com.google.crypto.tink.PrimitiveSet<B> set) throws java.security.GeneralSecurityException;
}
