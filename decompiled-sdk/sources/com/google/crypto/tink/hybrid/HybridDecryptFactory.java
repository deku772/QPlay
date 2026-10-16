package com.google.crypto.tink.hybrid;

@java.lang.Deprecated
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class HybridDecryptFactory {
    @java.lang.Deprecated
    public static com.google.crypto.tink.HybridDecrypt getPrimitive(com.google.crypto.tink.KeysetHandle keysetHandle) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerPrimitiveWrapper(new com.google.crypto.tink.hybrid.HybridDecryptWrapper());
        return (com.google.crypto.tink.HybridDecrypt) keysetHandle.getPrimitive(com.google.crypto.tink.HybridDecrypt.class);
    }
}
