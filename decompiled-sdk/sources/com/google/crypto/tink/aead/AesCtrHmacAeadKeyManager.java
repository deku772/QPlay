package com.google.crypto.tink.aead;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class AesCtrHmacAeadKeyManager extends com.google.crypto.tink.KeyTypeManager<com.google.crypto.tink.proto.AesCtrHmacAeadKey> {
    AesCtrHmacAeadKeyManager() {
        super(com.google.crypto.tink.proto.AesCtrHmacAeadKey.class, new com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<com.google.crypto.tink.Aead, com.google.crypto.tink.proto.AesCtrHmacAeadKey>(com.google.crypto.tink.Aead.class) { // from class: com.google.crypto.tink.aead.AesCtrHmacAeadKeyManager.1
            @Override // com.google.crypto.tink.KeyTypeManager.PrimitiveFactory
            public com.google.crypto.tink.Aead getPrimitive(com.google.crypto.tink.proto.AesCtrHmacAeadKey key) throws java.security.GeneralSecurityException {
                return new com.google.crypto.tink.subtle.EncryptThenAuthenticate((com.google.crypto.tink.subtle.IndCpaCipher) new com.google.crypto.tink.aead.AesCtrKeyManager().getPrimitive(key.getAesCtrKey(), com.google.crypto.tink.subtle.IndCpaCipher.class), (com.google.crypto.tink.Mac) new com.google.crypto.tink.mac.HmacKeyManager().getPrimitive(key.getHmacKey(), com.google.crypto.tink.Mac.class), key.getHmacKey().getParams().getTagSize());
            }
        });
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public java.lang.String getKeyType() {
        return "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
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
    public void validateKey(com.google.crypto.tink.proto.AesCtrHmacAeadKey key) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.Validators.validateVersion(key.getVersion(), getVersion());
        new com.google.crypto.tink.aead.AesCtrKeyManager().validateKey(key.getAesCtrKey());
        new com.google.crypto.tink.mac.HmacKeyManager().validateKey(key.getHmacKey());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.AesCtrHmacAeadKey parseKey(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return com.google.crypto.tink.proto.AesCtrHmacAeadKey.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat, com.google.crypto.tink.proto.AesCtrHmacAeadKey> keyFactory() {
        return new com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat, com.google.crypto.tink.proto.AesCtrHmacAeadKey>(com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat.class) { // from class: com.google.crypto.tink.aead.AesCtrHmacAeadKeyManager.2
            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public void validateKeyFormat(com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat format) throws java.security.GeneralSecurityException {
                new com.google.crypto.tink.aead.AesCtrKeyManager().keyFactory().validateKeyFormat(format.getAesCtrKeyFormat());
                new com.google.crypto.tink.mac.HmacKeyManager().keyFactory().validateKeyFormat(format.getHmacKeyFormat());
                com.google.crypto.tink.subtle.Validators.validateAesKeySize(format.getAesCtrKeyFormat().getKeySize());
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat parseKeyFormat(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.AesCtrHmacAeadKey createKey(com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat format) throws java.security.GeneralSecurityException {
                com.google.crypto.tink.proto.AesCtrKey aesCtrKey = new com.google.crypto.tink.aead.AesCtrKeyManager().keyFactory().createKey(format.getAesCtrKeyFormat());
                com.google.crypto.tink.proto.HmacKey hmacKey = new com.google.crypto.tink.mac.HmacKeyManager().keyFactory().createKey(format.getHmacKeyFormat());
                return com.google.crypto.tink.proto.AesCtrHmacAeadKey.newBuilder().setAesCtrKey(aesCtrKey).setHmacKey(hmacKey).setVersion(com.google.crypto.tink.aead.AesCtrHmacAeadKeyManager.this.getVersion()).build();
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat>> keyFormats() throws java.security.GeneralSecurityException {
                java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat>> result = new java.util.HashMap<>();
                result.put("AES128_CTR_HMAC_SHA256", com.google.crypto.tink.aead.AesCtrHmacAeadKeyManager.createKeyFormat(16, 16, 32, 16, com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("AES128_CTR_HMAC_SHA256_RAW", com.google.crypto.tink.aead.AesCtrHmacAeadKeyManager.createKeyFormat(16, 16, 32, 16, com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                result.put("AES256_CTR_HMAC_SHA256", com.google.crypto.tink.aead.AesCtrHmacAeadKeyManager.createKeyFormat(32, 16, 32, 32, com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("AES256_CTR_HMAC_SHA256_RAW", com.google.crypto.tink.aead.AesCtrHmacAeadKeyManager.createKeyFormat(32, 16, 32, 32, com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                return java.util.Collections.unmodifiableMap(result);
            }
        };
    }

    public static void register(boolean newKeyAllowed) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerKeyManager(new com.google.crypto.tink.aead.AesCtrHmacAeadKeyManager(), newKeyAllowed);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate aes128CtrHmacSha256Template() {
        return createKeyTemplate(16, 16, 32, 16, com.google.crypto.tink.proto.HashType.SHA256);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate aes256CtrHmacSha256Template() {
        return createKeyTemplate(32, 16, 32, 32, com.google.crypto.tink.proto.HashType.SHA256);
    }

    private static com.google.crypto.tink.KeyTemplate createKeyTemplate(int aesKeySize, int ivSize, int hmacKeySize, int tagSize, com.google.crypto.tink.proto.HashType hashType) {
        com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat format = createKeyFormat(aesKeySize, ivSize, hmacKeySize, tagSize, hashType);
        return com.google.crypto.tink.KeyTemplate.create(new com.google.crypto.tink.aead.AesCtrHmacAeadKeyManager().getKeyType(), format.toByteArray(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat> createKeyFormat(int aesKeySize, int ivSize, int hmacKeySize, int tagSize, com.google.crypto.tink.proto.HashType hashType, com.google.crypto.tink.KeyTemplate.OutputPrefixType prefixType) {
        return new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(createKeyFormat(aesKeySize, ivSize, hmacKeySize, tagSize, hashType), prefixType);
    }

    private static com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat createKeyFormat(int aesKeySize, int ivSize, int hmacKeySize, int tagSize, com.google.crypto.tink.proto.HashType hashType) {
        com.google.crypto.tink.proto.AesCtrKeyFormat aesCtrKeyFormat = com.google.crypto.tink.proto.AesCtrKeyFormat.newBuilder().setParams(com.google.crypto.tink.proto.AesCtrParams.newBuilder().setIvSize(ivSize).build()).setKeySize(aesKeySize).build();
        com.google.crypto.tink.proto.HmacKeyFormat hmacKeyFormat = com.google.crypto.tink.proto.HmacKeyFormat.newBuilder().setParams(com.google.crypto.tink.proto.HmacParams.newBuilder().setHash(hashType).setTagSize(tagSize).build()).setKeySize(hmacKeySize).build();
        return com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat.newBuilder().setAesCtrKeyFormat(aesCtrKeyFormat).setHmacKeyFormat(hmacKeyFormat).build();
    }
}
