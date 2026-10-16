package com.google.crypto.tink.signature;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class PublicKeyVerifyWrapper implements com.google.crypto.tink.PrimitiveWrapper<com.google.crypto.tink.PublicKeyVerify, com.google.crypto.tink.PublicKeyVerify> {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(com.google.crypto.tink.signature.PublicKeyVerifyWrapper.class.getName());

    PublicKeyVerifyWrapper() {
    }

    private static class WrappedPublicKeyVerify implements com.google.crypto.tink.PublicKeyVerify {
        private final com.google.crypto.tink.PrimitiveSet<com.google.crypto.tink.PublicKeyVerify> primitives;

        public WrappedPublicKeyVerify(com.google.crypto.tink.PrimitiveSet<com.google.crypto.tink.PublicKeyVerify> primitives) {
            this.primitives = primitives;
        }

        @Override // com.google.crypto.tink.PublicKeyVerify
        public void verify(final byte[] signature, final byte[] data) throws java.security.GeneralSecurityException {
            if (signature.length <= 5) {
                throw new java.security.GeneralSecurityException("signature too short");
            }
            byte[] prefix = java.util.Arrays.copyOf(signature, 5);
            byte[] sigNoPrefix = java.util.Arrays.copyOfRange(signature, 5, signature.length);
            java.util.List<com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.PublicKeyVerify>> entries = this.primitives.getPrimitive(prefix);
            for (com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.PublicKeyVerify> entry : entries) {
                try {
                    if (entry.getOutputPrefixType().equals(com.google.crypto.tink.proto.OutputPrefixType.LEGACY)) {
                        byte[] formatVersion = {0};
                        byte[] dataWithFormatVersion = com.google.crypto.tink.subtle.Bytes.concat(data, formatVersion);
                        entry.getPrimitive().verify(sigNoPrefix, dataWithFormatVersion);
                        return;
                    }
                    entry.getPrimitive().verify(sigNoPrefix, data);
                    return;
                } catch (java.security.GeneralSecurityException e) {
                    com.google.crypto.tink.signature.PublicKeyVerifyWrapper.logger.info("signature prefix matches a key, but cannot verify: " + e.toString());
                }
            }
            java.util.List<com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.PublicKeyVerify>> entries2 = this.primitives.getRawPrimitives();
            java.util.Iterator<com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.PublicKeyVerify>> it = entries2.iterator();
            while (it.hasNext()) {
                try {
                    it.next().getPrimitive().verify(signature, data);
                    return;
                } catch (java.security.GeneralSecurityException e2) {
                }
            }
            throw new java.security.GeneralSecurityException("invalid signature");
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.crypto.tink.PrimitiveWrapper
    public com.google.crypto.tink.PublicKeyVerify wrap(final com.google.crypto.tink.PrimitiveSet<com.google.crypto.tink.PublicKeyVerify> primitives) {
        return new com.google.crypto.tink.signature.PublicKeyVerifyWrapper.WrappedPublicKeyVerify(primitives);
    }

    @Override // com.google.crypto.tink.PrimitiveWrapper
    public java.lang.Class<com.google.crypto.tink.PublicKeyVerify> getPrimitiveClass() {
        return com.google.crypto.tink.PublicKeyVerify.class;
    }

    @Override // com.google.crypto.tink.PrimitiveWrapper
    public java.lang.Class<com.google.crypto.tink.PublicKeyVerify> getInputPrimitiveClass() {
        return com.google.crypto.tink.PublicKeyVerify.class;
    }

    public static void register() throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerPrimitiveWrapper(new com.google.crypto.tink.signature.PublicKeyVerifyWrapper());
    }
}
