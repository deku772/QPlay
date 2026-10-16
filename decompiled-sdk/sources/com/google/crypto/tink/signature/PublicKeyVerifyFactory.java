package com.google.crypto.tink.signature;

@java.lang.Deprecated
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class PublicKeyVerifyFactory {
    @java.lang.Deprecated
    public static com.google.crypto.tink.PublicKeyVerify getPrimitive(com.google.crypto.tink.KeysetHandle keysetHandle) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerPrimitiveWrapper(new com.google.crypto.tink.signature.PublicKeyVerifyWrapper());
        return (com.google.crypto.tink.PublicKeyVerify) keysetHandle.getPrimitive(com.google.crypto.tink.PublicKeyVerify.class);
    }
}
