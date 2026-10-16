package com.google.crypto.tink.aead;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class AeadWrapper implements com.google.crypto.tink.PrimitiveWrapper<com.google.crypto.tink.Aead, com.google.crypto.tink.Aead> {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(com.google.crypto.tink.aead.AeadWrapper.class.getName());

    private static class WrappedAead implements com.google.crypto.tink.Aead {
        private final com.google.crypto.tink.PrimitiveSet<com.google.crypto.tink.Aead> pSet;

        private WrappedAead(com.google.crypto.tink.PrimitiveSet<com.google.crypto.tink.Aead> pSet) {
            this.pSet = pSet;
        }

        @Override // com.google.crypto.tink.Aead
        public byte[] encrypt(final byte[] plaintext, final byte[] associatedData) throws java.security.GeneralSecurityException {
            return com.google.crypto.tink.subtle.Bytes.concat(this.pSet.getPrimary().getIdentifier(), this.pSet.getPrimary().getPrimitive().encrypt(plaintext, associatedData));
        }

        @Override // com.google.crypto.tink.Aead
        public byte[] decrypt(final byte[] ciphertext, final byte[] associatedData) throws java.security.GeneralSecurityException {
            if (ciphertext.length > 5) {
                byte[] prefix = java.util.Arrays.copyOfRange(ciphertext, 0, 5);
                byte[] ciphertextNoPrefix = java.util.Arrays.copyOfRange(ciphertext, 5, ciphertext.length);
                java.util.List<com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.Aead>> entries = this.pSet.getPrimitive(prefix);
                java.util.Iterator<com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.Aead>> it = entries.iterator();
                while (it.hasNext()) {
                    com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.Aead> entry = it.next();
                    try {
                        return entry.getPrimitive().decrypt(ciphertextNoPrefix, associatedData);
                    } catch (java.security.GeneralSecurityException e) {
                        com.google.crypto.tink.aead.AeadWrapper.logger.info("ciphertext prefix matches a key, but cannot decrypt: " + e.toString());
                    }
                }
            }
            java.util.List<com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.Aead>> entries2 = this.pSet.getRawPrimitives();
            java.util.Iterator<com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.Aead>> it2 = entries2.iterator();
            while (it2.hasNext()) {
                com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.Aead> entry2 = it2.next();
                try {
                    return entry2.getPrimitive().decrypt(ciphertext, associatedData);
                } catch (java.security.GeneralSecurityException e2) {
                }
            }
            throw new java.security.GeneralSecurityException("decryption failed");
        }
    }

    AeadWrapper() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.crypto.tink.PrimitiveWrapper
    public com.google.crypto.tink.Aead wrap(final com.google.crypto.tink.PrimitiveSet<com.google.crypto.tink.Aead> pset) throws java.security.GeneralSecurityException {
        return new com.google.crypto.tink.aead.AeadWrapper.WrappedAead(pset);
    }

    @Override // com.google.crypto.tink.PrimitiveWrapper
    public java.lang.Class<com.google.crypto.tink.Aead> getPrimitiveClass() {
        return com.google.crypto.tink.Aead.class;
    }

    @Override // com.google.crypto.tink.PrimitiveWrapper
    public java.lang.Class<com.google.crypto.tink.Aead> getInputPrimitiveClass() {
        return com.google.crypto.tink.Aead.class;
    }

    public static void register() throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerPrimitiveWrapper(new com.google.crypto.tink.aead.AeadWrapper());
    }
}
