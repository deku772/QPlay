package com.google.crypto.tink.daead;

@java.lang.Deprecated
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class DeterministicAeadFactory {
    @java.lang.Deprecated
    public static com.google.crypto.tink.DeterministicAead getPrimitive(com.google.crypto.tink.KeysetHandle keysetHandle) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerPrimitiveWrapper(new com.google.crypto.tink.daead.DeterministicAeadWrapper());
        return (com.google.crypto.tink.DeterministicAead) keysetHandle.getPrimitive(com.google.crypto.tink.DeterministicAead.class);
    }
}
