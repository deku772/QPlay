package com.google.crypto.tink;

@java.lang.Deprecated
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface Catalogue<P> {
    com.google.crypto.tink.KeyManager<P> getKeyManager(java.lang.String typeUrl, java.lang.String primitiveName, int minVersion) throws java.security.GeneralSecurityException;

    com.google.crypto.tink.PrimitiveWrapper<?, P> getPrimitiveWrapper() throws java.security.GeneralSecurityException;
}
