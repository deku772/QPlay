package com.google.crypto.tink.hybrid;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class HybridEncryptWrapper implements com.google.crypto.tink.PrimitiveWrapper<com.google.crypto.tink.HybridEncrypt, com.google.crypto.tink.HybridEncrypt> {
    HybridEncryptWrapper() {
    }

    private static class WrappedHybridEncrypt implements com.google.crypto.tink.HybridEncrypt {
        final com.google.crypto.tink.PrimitiveSet<com.google.crypto.tink.HybridEncrypt> primitives;

        public WrappedHybridEncrypt(final com.google.crypto.tink.PrimitiveSet<com.google.crypto.tink.HybridEncrypt> primitives) {
            this.primitives = primitives;
        }

        @Override // com.google.crypto.tink.HybridEncrypt
        public byte[] encrypt(final byte[] plaintext, final byte[] contextInfo) throws java.security.GeneralSecurityException {
            return com.google.crypto.tink.subtle.Bytes.concat(this.primitives.getPrimary().getIdentifier(), this.primitives.getPrimary().getPrimitive().encrypt(plaintext, contextInfo));
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.crypto.tink.PrimitiveWrapper
    public com.google.crypto.tink.HybridEncrypt wrap(final com.google.crypto.tink.PrimitiveSet<com.google.crypto.tink.HybridEncrypt> primitives) {
        return new com.google.crypto.tink.hybrid.HybridEncryptWrapper.WrappedHybridEncrypt(primitives);
    }

    @Override // com.google.crypto.tink.PrimitiveWrapper
    public java.lang.Class<com.google.crypto.tink.HybridEncrypt> getPrimitiveClass() {
        return com.google.crypto.tink.HybridEncrypt.class;
    }

    @Override // com.google.crypto.tink.PrimitiveWrapper
    public java.lang.Class<com.google.crypto.tink.HybridEncrypt> getInputPrimitiveClass() {
        return com.google.crypto.tink.HybridEncrypt.class;
    }

    public static void register() throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerPrimitiveWrapper(new com.google.crypto.tink.hybrid.HybridEncryptWrapper());
    }
}
