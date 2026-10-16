package com.google.crypto.tink.hybrid;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class HybridDecryptWrapper implements com.google.crypto.tink.PrimitiveWrapper<com.google.crypto.tink.HybridDecrypt, com.google.crypto.tink.HybridDecrypt> {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(com.google.crypto.tink.hybrid.HybridDecryptWrapper.class.getName());

    private static class WrappedHybridDecrypt implements com.google.crypto.tink.HybridDecrypt {
        private final com.google.crypto.tink.PrimitiveSet<com.google.crypto.tink.HybridDecrypt> primitives;

        public WrappedHybridDecrypt(final com.google.crypto.tink.PrimitiveSet<com.google.crypto.tink.HybridDecrypt> primitives) {
            this.primitives = primitives;
        }

        @Override // com.google.crypto.tink.HybridDecrypt
        public byte[] decrypt(final byte[] ciphertext, final byte[] contextInfo) throws java.security.GeneralSecurityException {
            if (ciphertext.length > 5) {
                byte[] prefix = java.util.Arrays.copyOfRange(ciphertext, 0, 5);
                byte[] ciphertextNoPrefix = java.util.Arrays.copyOfRange(ciphertext, 5, ciphertext.length);
                java.util.List<com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.HybridDecrypt>> entries = this.primitives.getPrimitive(prefix);
                java.util.Iterator<com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.HybridDecrypt>> it = entries.iterator();
                while (it.hasNext()) {
                    com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.HybridDecrypt> entry = it.next();
                    try {
                        return entry.getPrimitive().decrypt(ciphertextNoPrefix, contextInfo);
                    } catch (java.security.GeneralSecurityException e) {
                        com.google.crypto.tink.hybrid.HybridDecryptWrapper.logger.info("ciphertext prefix matches a key, but cannot decrypt: " + e.toString());
                    }
                }
            }
            java.util.List<com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.HybridDecrypt>> entries2 = this.primitives.getRawPrimitives();
            java.util.Iterator<com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.HybridDecrypt>> it2 = entries2.iterator();
            while (it2.hasNext()) {
                com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.HybridDecrypt> entry2 = it2.next();
                try {
                    return entry2.getPrimitive().decrypt(ciphertext, contextInfo);
                } catch (java.security.GeneralSecurityException e2) {
                }
            }
            throw new java.security.GeneralSecurityException("decryption failed");
        }
    }

    HybridDecryptWrapper() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.crypto.tink.PrimitiveWrapper
    public com.google.crypto.tink.HybridDecrypt wrap(final com.google.crypto.tink.PrimitiveSet<com.google.crypto.tink.HybridDecrypt> primitives) {
        return new com.google.crypto.tink.hybrid.HybridDecryptWrapper.WrappedHybridDecrypt(primitives);
    }

    @Override // com.google.crypto.tink.PrimitiveWrapper
    public java.lang.Class<com.google.crypto.tink.HybridDecrypt> getPrimitiveClass() {
        return com.google.crypto.tink.HybridDecrypt.class;
    }

    @Override // com.google.crypto.tink.PrimitiveWrapper
    public java.lang.Class<com.google.crypto.tink.HybridDecrypt> getInputPrimitiveClass() {
        return com.google.crypto.tink.HybridDecrypt.class;
    }

    public static void register() throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerPrimitiveWrapper(new com.google.crypto.tink.hybrid.HybridDecryptWrapper());
    }
}
