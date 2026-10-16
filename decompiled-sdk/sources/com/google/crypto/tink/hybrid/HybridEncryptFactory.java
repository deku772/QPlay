package com.google.crypto.tink.hybrid;

@java.lang.Deprecated
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class HybridEncryptFactory {
    @java.lang.Deprecated
    public static com.google.crypto.tink.HybridEncrypt getPrimitive(com.google.crypto.tink.KeysetHandle keysetHandle) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerPrimitiveWrapper(new com.google.crypto.tink.hybrid.HybridEncryptWrapper());
        return (com.google.crypto.tink.HybridEncrypt) keysetHandle.getPrimitive(com.google.crypto.tink.HybridEncrypt.class);
    }
}
