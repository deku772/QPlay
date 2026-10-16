package com.google.crypto.tink.mac;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class AesCmacKeyManager extends com.google.crypto.tink.KeyTypeManager<com.google.crypto.tink.proto.AesCmacKey> {
    private static final int KEY_SIZE_IN_BYTES = 32;
    private static final int MAX_TAG_SIZE_IN_BYTES = 16;
    private static final int MIN_TAG_SIZE_IN_BYTES = 10;
    private static final int VERSION = 0;

    AesCmacKeyManager() {
        super(com.google.crypto.tink.proto.AesCmacKey.class, new com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<com.google.crypto.tink.Mac, com.google.crypto.tink.proto.AesCmacKey>(com.google.crypto.tink.Mac.class) { // from class: com.google.crypto.tink.mac.AesCmacKeyManager.1
            @Override // com.google.crypto.tink.KeyTypeManager.PrimitiveFactory
            public com.google.crypto.tink.Mac getPrimitive(com.google.crypto.tink.proto.AesCmacKey key) throws java.security.GeneralSecurityException {
                return new com.google.crypto.tink.subtle.PrfMac(new com.google.crypto.tink.subtle.PrfAesCmac(key.getKeyValue().toByteArray()), key.getParams().getTagSize());
            }
        });
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public java.lang.String getKeyType() {
        return "type.googleapis.com/google.crypto.tink.AesCmacKey";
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
    public void validateKey(com.google.crypto.tink.proto.AesCmacKey key) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.Validators.validateVersion(key.getVersion(), getVersion());
        validateSize(key.getKeyValue().size());
        validateParams(key.getParams());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.AesCmacKey parseKey(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return com.google.crypto.tink.proto.AesCmacKey.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void validateParams(com.google.crypto.tink.proto.AesCmacParams params) throws java.security.GeneralSecurityException {
        if (params.getTagSize() < 10) {
            throw new java.security.GeneralSecurityException("tag size too short");
        }
        if (params.getTagSize() > 16) {
            throw new java.security.GeneralSecurityException("tag size too long");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void validateSize(int size) throws java.security.GeneralSecurityException {
        if (size != 32) {
            throw new java.security.GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
        }
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.AesCmacKeyFormat, com.google.crypto.tink.proto.AesCmacKey> keyFactory() {
        return new com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.AesCmacKeyFormat, com.google.crypto.tink.proto.AesCmacKey>(com.google.crypto.tink.proto.AesCmacKeyFormat.class) { // from class: com.google.crypto.tink.mac.AesCmacKeyManager.2
            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public void validateKeyFormat(com.google.crypto.tink.proto.AesCmacKeyFormat format) throws java.security.GeneralSecurityException {
                com.google.crypto.tink.mac.AesCmacKeyManager.validateParams(format.getParams());
                com.google.crypto.tink.mac.AesCmacKeyManager.validateSize(format.getKeySize());
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.AesCmacKeyFormat parseKeyFormat(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return com.google.crypto.tink.proto.AesCmacKeyFormat.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.AesCmacKey createKey(com.google.crypto.tink.proto.AesCmacKeyFormat format) throws java.security.GeneralSecurityException {
                return com.google.crypto.tink.proto.AesCmacKey.newBuilder().setVersion(0).setKeyValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(com.google.crypto.tink.subtle.Random.randBytes(format.getKeySize()))).setParams(format.getParams()).build();
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.AesCmacKeyFormat>> keyFormats() throws java.security.GeneralSecurityException {
                java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.AesCmacKeyFormat>> result = new java.util.HashMap<>();
                result.put("AES_CMAC", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.proto.AesCmacKeyFormat.newBuilder().setKeySize(32).setParams(com.google.crypto.tink.proto.AesCmacParams.newBuilder().setTagSize(16).build()).build(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("AES256_CMAC", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.proto.AesCmacKeyFormat.newBuilder().setKeySize(32).setParams(com.google.crypto.tink.proto.AesCmacParams.newBuilder().setTagSize(16).build()).build(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("AES256_CMAC_RAW", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.proto.AesCmacKeyFormat.newBuilder().setKeySize(32).setParams(com.google.crypto.tink.proto.AesCmacParams.newBuilder().setTagSize(16).build()).build(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                return java.util.Collections.unmodifiableMap(result);
            }
        };
    }

    public static void register(boolean newKeyAllowed) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerKeyManager(new com.google.crypto.tink.mac.AesCmacKeyManager(), newKeyAllowed);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate aes256CmacTemplate() {
        com.google.crypto.tink.proto.AesCmacKeyFormat format = com.google.crypto.tink.proto.AesCmacKeyFormat.newBuilder().setKeySize(32).setParams(com.google.crypto.tink.proto.AesCmacParams.newBuilder().setTagSize(16).build()).build();
        return com.google.crypto.tink.KeyTemplate.create(new com.google.crypto.tink.mac.AesCmacKeyManager().getKeyType(), format.toByteArray(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate rawAes256CmacTemplate() {
        com.google.crypto.tink.proto.AesCmacKeyFormat format = com.google.crypto.tink.proto.AesCmacKeyFormat.newBuilder().setKeySize(32).setParams(com.google.crypto.tink.proto.AesCmacParams.newBuilder().setTagSize(16).build()).build();
        return com.google.crypto.tink.KeyTemplate.create(new com.google.crypto.tink.mac.AesCmacKeyManager().getKeyType(), format.toByteArray(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW);
    }
}
