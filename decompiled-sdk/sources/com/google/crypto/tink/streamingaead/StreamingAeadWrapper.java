package com.google.crypto.tink.streamingaead;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class StreamingAeadWrapper implements com.google.crypto.tink.PrimitiveWrapper<com.google.crypto.tink.StreamingAead, com.google.crypto.tink.StreamingAead> {
    StreamingAeadWrapper() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.crypto.tink.PrimitiveWrapper
    public com.google.crypto.tink.StreamingAead wrap(final com.google.crypto.tink.PrimitiveSet<com.google.crypto.tink.StreamingAead> primitives) throws java.security.GeneralSecurityException {
        return new com.google.crypto.tink.streamingaead.StreamingAeadHelper(primitives);
    }

    @Override // com.google.crypto.tink.PrimitiveWrapper
    public java.lang.Class<com.google.crypto.tink.StreamingAead> getPrimitiveClass() {
        return com.google.crypto.tink.StreamingAead.class;
    }

    @Override // com.google.crypto.tink.PrimitiveWrapper
    public java.lang.Class<com.google.crypto.tink.StreamingAead> getInputPrimitiveClass() {
        return com.google.crypto.tink.StreamingAead.class;
    }

    public static void register() throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerPrimitiveWrapper(new com.google.crypto.tink.streamingaead.StreamingAeadWrapper());
    }
}
