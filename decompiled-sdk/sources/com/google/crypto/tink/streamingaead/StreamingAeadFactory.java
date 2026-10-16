package com.google.crypto.tink.streamingaead;

@java.lang.Deprecated
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class StreamingAeadFactory {
    public static com.google.crypto.tink.StreamingAead getPrimitive(com.google.crypto.tink.KeysetHandle keysetHandle) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerPrimitiveWrapper(new com.google.crypto.tink.streamingaead.StreamingAeadWrapper());
        return (com.google.crypto.tink.StreamingAead) keysetHandle.getPrimitive(com.google.crypto.tink.StreamingAead.class);
    }
}
