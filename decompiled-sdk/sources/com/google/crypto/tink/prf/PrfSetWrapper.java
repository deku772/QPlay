package com.google.crypto.tink.prf;

@com.google.errorprone.annotations.Immutable
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class PrfSetWrapper implements com.google.crypto.tink.PrimitiveWrapper<com.google.crypto.tink.prf.Prf, com.google.crypto.tink.prf.PrfSet> {

    private static class WrappedPrfSet extends com.google.crypto.tink.prf.PrfSet {
        private final java.util.Map<java.lang.Integer, com.google.crypto.tink.prf.Prf> keyIdToPrfMap;
        private final int primaryKeyId;

        private WrappedPrfSet(com.google.crypto.tink.PrimitiveSet<com.google.crypto.tink.prf.Prf> primitives) throws java.security.GeneralSecurityException {
            if (primitives.getRawPrimitives().isEmpty()) {
                throw new java.security.GeneralSecurityException("No primitives provided.");
            }
            if (primitives.getPrimary() == null) {
                throw new java.security.GeneralSecurityException("Primary key not set.");
            }
            this.primaryKeyId = primitives.getPrimary().getKeyId();
            java.util.List<com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.prf.Prf>> entries = primitives.getRawPrimitives();
            java.util.Map<java.lang.Integer, com.google.crypto.tink.prf.Prf> mutablePrfMap = new java.util.HashMap<>();
            for (com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.prf.Prf> entry : entries) {
                if (!entry.getOutputPrefixType().equals(com.google.crypto.tink.proto.OutputPrefixType.RAW)) {
                    throw new java.security.GeneralSecurityException("Key " + entry.getKeyId() + " has non raw prefix type");
                }
                mutablePrfMap.put(java.lang.Integer.valueOf(entry.getKeyId()), entry.getPrimitive());
            }
            this.keyIdToPrfMap = java.util.Collections.unmodifiableMap(mutablePrfMap);
        }

        @Override // com.google.crypto.tink.prf.PrfSet
        public int getPrimaryId() {
            return this.primaryKeyId;
        }

        @Override // com.google.crypto.tink.prf.PrfSet
        public java.util.Map<java.lang.Integer, com.google.crypto.tink.prf.Prf> getPrfs() throws java.security.GeneralSecurityException {
            return this.keyIdToPrfMap;
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.crypto.tink.PrimitiveWrapper
    public com.google.crypto.tink.prf.PrfSet wrap(com.google.crypto.tink.PrimitiveSet<com.google.crypto.tink.prf.Prf> set) throws java.security.GeneralSecurityException {
        return new com.google.crypto.tink.prf.PrfSetWrapper.WrappedPrfSet(set);
    }

    @Override // com.google.crypto.tink.PrimitiveWrapper
    public java.lang.Class<com.google.crypto.tink.prf.PrfSet> getPrimitiveClass() {
        return com.google.crypto.tink.prf.PrfSet.class;
    }

    @Override // com.google.crypto.tink.PrimitiveWrapper
    public java.lang.Class<com.google.crypto.tink.prf.Prf> getInputPrimitiveClass() {
        return com.google.crypto.tink.prf.Prf.class;
    }

    public static void register() throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerPrimitiveWrapper(new com.google.crypto.tink.prf.PrfSetWrapper());
    }
}
