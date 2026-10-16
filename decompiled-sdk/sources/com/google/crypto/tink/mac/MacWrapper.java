package com.google.crypto.tink.mac;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class MacWrapper implements com.google.crypto.tink.PrimitiveWrapper<com.google.crypto.tink.Mac, com.google.crypto.tink.Mac> {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(com.google.crypto.tink.mac.MacWrapper.class.getName());

    private static class WrappedMac implements com.google.crypto.tink.Mac {
        private final byte[] formatVersion;
        private final com.google.crypto.tink.PrimitiveSet<com.google.crypto.tink.Mac> primitives;

        private WrappedMac(com.google.crypto.tink.PrimitiveSet<com.google.crypto.tink.Mac> primitives) {
            this.formatVersion = new byte[]{0};
            this.primitives = primitives;
        }

        @Override // com.google.crypto.tink.Mac
        public byte[] computeMac(final byte[] data) throws java.security.GeneralSecurityException {
            if (this.primitives.getPrimary().getOutputPrefixType().equals(com.google.crypto.tink.proto.OutputPrefixType.LEGACY)) {
                return com.google.crypto.tink.subtle.Bytes.concat(this.primitives.getPrimary().getIdentifier(), this.primitives.getPrimary().getPrimitive().computeMac(com.google.crypto.tink.subtle.Bytes.concat(data, this.formatVersion)));
            }
            return com.google.crypto.tink.subtle.Bytes.concat(this.primitives.getPrimary().getIdentifier(), this.primitives.getPrimary().getPrimitive().computeMac(data));
        }

        @Override // com.google.crypto.tink.Mac
        public void verifyMac(final byte[] mac, final byte[] data) throws java.security.GeneralSecurityException {
            if (mac.length <= 5) {
                throw new java.security.GeneralSecurityException("tag too short");
            }
            byte[] prefix = java.util.Arrays.copyOf(mac, 5);
            byte[] macNoPrefix = java.util.Arrays.copyOfRange(mac, 5, mac.length);
            java.util.List<com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.Mac>> entries = this.primitives.getPrimitive(prefix);
            for (com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.Mac> entry : entries) {
                try {
                    if (entry.getOutputPrefixType().equals(com.google.crypto.tink.proto.OutputPrefixType.LEGACY)) {
                        entry.getPrimitive().verifyMac(macNoPrefix, com.google.crypto.tink.subtle.Bytes.concat(data, this.formatVersion));
                        return;
                    } else {
                        entry.getPrimitive().verifyMac(macNoPrefix, data);
                        return;
                    }
                } catch (java.security.GeneralSecurityException e) {
                    com.google.crypto.tink.mac.MacWrapper.logger.info("tag prefix matches a key, but cannot verify: " + e);
                }
            }
            java.util.List<com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.Mac>> entries2 = this.primitives.getRawPrimitives();
            java.util.Iterator<com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.Mac>> it = entries2.iterator();
            while (it.hasNext()) {
                try {
                    it.next().getPrimitive().verifyMac(mac, data);
                    return;
                } catch (java.security.GeneralSecurityException e2) {
                }
            }
            throw new java.security.GeneralSecurityException("invalid MAC");
        }
    }

    MacWrapper() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.crypto.tink.PrimitiveWrapper
    public com.google.crypto.tink.Mac wrap(final com.google.crypto.tink.PrimitiveSet<com.google.crypto.tink.Mac> primitives) throws java.security.GeneralSecurityException {
        return new com.google.crypto.tink.mac.MacWrapper.WrappedMac(primitives);
    }

    @Override // com.google.crypto.tink.PrimitiveWrapper
    public java.lang.Class<com.google.crypto.tink.Mac> getPrimitiveClass() {
        return com.google.crypto.tink.Mac.class;
    }

    @Override // com.google.crypto.tink.PrimitiveWrapper
    public java.lang.Class<com.google.crypto.tink.Mac> getInputPrimitiveClass() {
        return com.google.crypto.tink.Mac.class;
    }

    public static void register() throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerPrimitiveWrapper(new com.google.crypto.tink.mac.MacWrapper());
    }
}
