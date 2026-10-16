package com.google.crypto.tink.daead;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class DeterministicAeadWrapper implements com.google.crypto.tink.PrimitiveWrapper<com.google.crypto.tink.DeterministicAead, com.google.crypto.tink.DeterministicAead> {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(com.google.crypto.tink.daead.DeterministicAeadWrapper.class.getName());

    private static class WrappedDeterministicAead implements com.google.crypto.tink.DeterministicAead {
        private com.google.crypto.tink.PrimitiveSet<com.google.crypto.tink.DeterministicAead> primitives;

        public WrappedDeterministicAead(com.google.crypto.tink.PrimitiveSet<com.google.crypto.tink.DeterministicAead> primitives) {
            this.primitives = primitives;
        }

        @Override // com.google.crypto.tink.DeterministicAead
        public byte[] encryptDeterministically(final byte[] plaintext, final byte[] associatedData) throws java.security.GeneralSecurityException {
            return com.google.crypto.tink.subtle.Bytes.concat(this.primitives.getPrimary().getIdentifier(), this.primitives.getPrimary().getPrimitive().encryptDeterministically(plaintext, associatedData));
        }

        @Override // com.google.crypto.tink.DeterministicAead
        public byte[] decryptDeterministically(final byte[] ciphertext, final byte[] associatedData) throws java.security.GeneralSecurityException {
            if (ciphertext.length > 5) {
                byte[] prefix = java.util.Arrays.copyOfRange(ciphertext, 0, 5);
                byte[] ciphertextNoPrefix = java.util.Arrays.copyOfRange(ciphertext, 5, ciphertext.length);
                java.util.List<com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.DeterministicAead>> entries = this.primitives.getPrimitive(prefix);
                java.util.Iterator<com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.DeterministicAead>> it = entries.iterator();
                while (it.hasNext()) {
                    com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.DeterministicAead> entry = it.next();
                    try {
                        return entry.getPrimitive().decryptDeterministically(ciphertextNoPrefix, associatedData);
                    } catch (java.security.GeneralSecurityException e) {
                        com.google.crypto.tink.daead.DeterministicAeadWrapper.logger.info("ciphertext prefix matches a key, but cannot decrypt: " + e.toString());
                    }
                }
            }
            java.util.List<com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.DeterministicAead>> entries2 = this.primitives.getRawPrimitives();
            java.util.Iterator<com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.DeterministicAead>> it2 = entries2.iterator();
            while (it2.hasNext()) {
                com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.DeterministicAead> entry2 = it2.next();
                try {
                    return entry2.getPrimitive().decryptDeterministically(ciphertext, associatedData);
                } catch (java.security.GeneralSecurityException e2) {
                }
            }
            throw new java.security.GeneralSecurityException("decryption failed");
        }
    }

    DeterministicAeadWrapper() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.crypto.tink.PrimitiveWrapper
    public com.google.crypto.tink.DeterministicAead wrap(final com.google.crypto.tink.PrimitiveSet<com.google.crypto.tink.DeterministicAead> primitives) {
        return new com.google.crypto.tink.daead.DeterministicAeadWrapper.WrappedDeterministicAead(primitives);
    }

    @Override // com.google.crypto.tink.PrimitiveWrapper
    public java.lang.Class<com.google.crypto.tink.DeterministicAead> getPrimitiveClass() {
        return com.google.crypto.tink.DeterministicAead.class;
    }

    @Override // com.google.crypto.tink.PrimitiveWrapper
    public java.lang.Class<com.google.crypto.tink.DeterministicAead> getInputPrimitiveClass() {
        return com.google.crypto.tink.DeterministicAead.class;
    }

    public static void register() throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerPrimitiveWrapper(new com.google.crypto.tink.daead.DeterministicAeadWrapper());
    }
}
