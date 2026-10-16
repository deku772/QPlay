package com.google.crypto.tink.prf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class AesCmacPrfKeyManager extends com.google.crypto.tink.KeyTypeManager<com.google.crypto.tink.proto.AesCmacPrfKey> {
    private static final int KEY_SIZE_IN_BYTES = 32;
    private static final int VERSION = 0;

    AesCmacPrfKeyManager() {
        super(com.google.crypto.tink.proto.AesCmacPrfKey.class, new com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<com.google.crypto.tink.prf.Prf, com.google.crypto.tink.proto.AesCmacPrfKey>(com.google.crypto.tink.prf.Prf.class) { // from class: com.google.crypto.tink.prf.AesCmacPrfKeyManager.1
            @Override // com.google.crypto.tink.KeyTypeManager.PrimitiveFactory
            public com.google.crypto.tink.prf.Prf getPrimitive(com.google.crypto.tink.proto.AesCmacPrfKey key) throws java.security.GeneralSecurityException {
                return new com.google.crypto.tink.subtle.PrfAesCmac(key.getKeyValue().toByteArray());
            }
        });
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public java.lang.String getKeyType() {
        return "type.googleapis.com/google.crypto.tink.AesCmacPrfKey";
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public int getVersion() {
        return 0;
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.KeyData.KeyMaterialType keyMaterialType() {
        return com.google.crypto.tink.proto.KeyData.KeyMaterialType.SYMMETRIC;
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public void validateKey(com.google.crypto.tink.proto.AesCmacPrfKey key) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.Validators.validateVersion(key.getVersion(), getVersion());
        validateSize(key.getKeyValue().size());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.AesCmacPrfKey parseKey(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return com.google.crypto.tink.proto.AesCmacPrfKey.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void validateSize(int size) throws java.security.GeneralSecurityException {
        if (size != 32) {
            throw new java.security.GeneralSecurityException("AesCmacPrfKey size wrong, must be 32 bytes");
        }
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.AesCmacPrfKeyFormat, com.google.crypto.tink.proto.AesCmacPrfKey> keyFactory() {
        return new com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.AesCmacPrfKeyFormat, com.google.crypto.tink.proto.AesCmacPrfKey>(com.google.crypto.tink.proto.AesCmacPrfKeyFormat.class) { // from class: com.google.crypto.tink.prf.AesCmacPrfKeyManager.2
            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public void validateKeyFormat(com.google.crypto.tink.proto.AesCmacPrfKeyFormat format) throws java.security.GeneralSecurityException {
                com.google.crypto.tink.prf.AesCmacPrfKeyManager.validateSize(format.getKeySize());
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.AesCmacPrfKeyFormat parseKeyFormat(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return com.google.crypto.tink.proto.AesCmacPrfKeyFormat.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.AesCmacPrfKey createKey(com.google.crypto.tink.proto.AesCmacPrfKeyFormat format) {
                return com.google.crypto.tink.proto.AesCmacPrfKey.newBuilder().setVersion(0).setKeyValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(com.google.crypto.tink.subtle.Random.randBytes(format.getKeySize()))).build();
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.AesCmacPrfKeyFormat>> keyFormats() throws java.security.GeneralSecurityException {
                java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.AesCmacPrfKeyFormat>> result = new java.util.HashMap<>();
                result.put("AES256_CMAC_PRF", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.proto.AesCmacPrfKeyFormat.newBuilder().setKeySize(32).build(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                result.put("AES_CMAC_PRF", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.proto.AesCmacPrfKeyFormat.newBuilder().setKeySize(32).build(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                return java.util.Collections.unmodifiableMap(result);
            }
        };
    }

    public static void register(boolean newKeyAllowed) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerKeyManager(new com.google.crypto.tink.prf.AesCmacPrfKeyManager(), newKeyAllowed);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate aes256CmacTemplate() {
        com.google.crypto.tink.proto.AesCmacPrfKeyFormat format = com.google.crypto.tink.proto.AesCmacPrfKeyFormat.newBuilder().setKeySize(32).build();
        return com.google.crypto.tink.KeyTemplate.create(new com.google.crypto.tink.prf.AesCmacPrfKeyManager().getKeyType(), format.toByteArray(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW);
    }
}
