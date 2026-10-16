package com.google.crypto.tink.signature;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class PublicKeySignWrapper implements com.google.crypto.tink.PrimitiveWrapper<com.google.crypto.tink.PublicKeySign, com.google.crypto.tink.PublicKeySign> {

    private static class WrappedPublicKeySign implements com.google.crypto.tink.PublicKeySign {
        private final com.google.crypto.tink.PrimitiveSet<com.google.crypto.tink.PublicKeySign> primitives;

        public WrappedPublicKeySign(final com.google.crypto.tink.PrimitiveSet<com.google.crypto.tink.PublicKeySign> primitives) {
            this.primitives = primitives;
        }

        @Override // com.google.crypto.tink.PublicKeySign
        public byte[] sign(final byte[] data) throws java.security.GeneralSecurityException {
            if (this.primitives.getPrimary().getOutputPrefixType().equals(com.google.crypto.tink.proto.OutputPrefixType.LEGACY)) {
                byte[] formatVersion = {0};
                return com.google.crypto.tink.subtle.Bytes.concat(this.primitives.getPrimary().getIdentifier(), this.primitives.getPrimary().getPrimitive().sign(com.google.crypto.tink.subtle.Bytes.concat(data, formatVersion)));
            }
            return com.google.crypto.tink.subtle.Bytes.concat(this.primitives.getPrimary().getIdentifier(), this.primitives.getPrimary().getPrimitive().sign(data));
        }
    }

    PublicKeySignWrapper() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.crypto.tink.PrimitiveWrapper
    public com.google.crypto.tink.PublicKeySign wrap(final com.google.crypto.tink.PrimitiveSet<com.google.crypto.tink.PublicKeySign> primitives) {
        return new com.google.crypto.tink.signature.PublicKeySignWrapper.WrappedPublicKeySign(primitives);
    }

    @Override // com.google.crypto.tink.PrimitiveWrapper
    public java.lang.Class<com.google.crypto.tink.PublicKeySign> getPrimitiveClass() {
        return com.google.crypto.tink.PublicKeySign.class;
    }

    @Override // com.google.crypto.tink.PrimitiveWrapper
    public java.lang.Class<com.google.crypto.tink.PublicKeySign> getInputPrimitiveClass() {
        return com.google.crypto.tink.PublicKeySign.class;
    }

    public static void register() throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerPrimitiveWrapper(new com.google.crypto.tink.signature.PublicKeySignWrapper());
    }
}
