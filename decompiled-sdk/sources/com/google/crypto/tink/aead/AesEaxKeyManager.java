package com.google.crypto.tink.aead;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class AesEaxKeyManager extends com.google.crypto.tink.KeyTypeManager<com.google.crypto.tink.proto.AesEaxKey> {
    AesEaxKeyManager() {
        super(com.google.crypto.tink.proto.AesEaxKey.class, new com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<com.google.crypto.tink.Aead, com.google.crypto.tink.proto.AesEaxKey>(com.google.crypto.tink.Aead.class) { // from class: com.google.crypto.tink.aead.AesEaxKeyManager.1
            @Override // com.google.crypto.tink.KeyTypeManager.PrimitiveFactory
            public com.google.crypto.tink.Aead getPrimitive(com.google.crypto.tink.proto.AesEaxKey key) throws java.security.GeneralSecurityException {
                return new com.google.crypto.tink.subtle.AesEaxJce(key.getKeyValue().toByteArray(), key.getParams().getIvSize());
            }
        });
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public java.lang.String getKeyType() {
        return "type.googleapis.com/google.crypto.tink.AesEaxKey";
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
    public void validateKey(com.google.crypto.tink.proto.AesEaxKey key) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.Validators.validateVersion(key.getVersion(), getVersion());
        com.google.crypto.tink.subtle.Validators.validateAesKeySize(key.getKeyValue().size());
        if (key.getParams().getIvSize() != 12 && key.getParams().getIvSize() != 16) {
            throw new java.security.GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
        }
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.AesEaxKey parseKey(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return com.google.crypto.tink.proto.AesEaxKey.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.AesEaxKeyFormat, com.google.crypto.tink.proto.AesEaxKey> keyFactory() {
        return new com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.AesEaxKeyFormat, com.google.crypto.tink.proto.AesEaxKey>(com.google.crypto.tink.proto.AesEaxKeyFormat.class) { // from class: com.google.crypto.tink.aead.AesEaxKeyManager.2
            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public void validateKeyFormat(com.google.crypto.tink.proto.AesEaxKeyFormat format) throws java.security.GeneralSecurityException {
                com.google.crypto.tink.subtle.Validators.validateAesKeySize(format.getKeySize());
                if (format.getParams().getIvSize() != 12 && format.getParams().getIvSize() != 16) {
                    throw new java.security.GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
                }
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.AesEaxKeyFormat parseKeyFormat(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return com.google.crypto.tink.proto.AesEaxKeyFormat.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.AesEaxKey createKey(com.google.crypto.tink.proto.AesEaxKeyFormat format) throws java.security.GeneralSecurityException {
                return com.google.crypto.tink.proto.AesEaxKey.newBuilder().setKeyValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(com.google.crypto.tink.subtle.Random.randBytes(format.getKeySize()))).setParams(format.getParams()).setVersion(com.google.crypto.tink.aead.AesEaxKeyManager.this.getVersion()).build();
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.AesEaxKeyFormat>> keyFormats() throws java.security.GeneralSecurityException {
                java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.AesEaxKeyFormat>> result = new java.util.HashMap<>();
                result.put("AES128_EAX", com.google.crypto.tink.aead.AesEaxKeyManager.createKeyFormat(16, 16, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("AES128_EAX_RAW", com.google.crypto.tink.aead.AesEaxKeyManager.createKeyFormat(16, 16, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                result.put("AES256_EAX", com.google.crypto.tink.aead.AesEaxKeyManager.createKeyFormat(32, 16, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("AES256_EAX_RAW", com.google.crypto.tink.aead.AesEaxKeyManager.createKeyFormat(32, 16, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                return java.util.Collections.unmodifiableMap(result);
            }
        };
    }

    public static void register(boolean newKeyAllowed) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerKeyManager(new com.google.crypto.tink.aead.AesEaxKeyManager(), newKeyAllowed);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate aes128EaxTemplate() {
        return createKeyTemplate(16, 16, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate rawAes128EaxTemplate() {
        return createKeyTemplate(16, 16, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate aes256EaxTemplate() {
        return createKeyTemplate(32, 16, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate rawAes256EaxTemplate() {
        return createKeyTemplate(32, 16, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW);
    }

    private static com.google.crypto.tink.KeyTemplate createKeyTemplate(int keySize, int ivSize, com.google.crypto.tink.KeyTemplate.OutputPrefixType prefixType) {
        com.google.crypto.tink.proto.AesEaxKeyFormat format = com.google.crypto.tink.proto.AesEaxKeyFormat.newBuilder().setKeySize(keySize).setParams(com.google.crypto.tink.proto.AesEaxParams.newBuilder().setIvSize(ivSize).build()).build();
        return com.google.crypto.tink.KeyTemplate.create(new com.google.crypto.tink.aead.AesEaxKeyManager().getKeyType(), format.toByteArray(), prefixType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.AesEaxKeyFormat> createKeyFormat(int keySize, int ivSize, com.google.crypto.tink.KeyTemplate.OutputPrefixType prefixType) {
        com.google.crypto.tink.proto.AesEaxKeyFormat format = com.google.crypto.tink.proto.AesEaxKeyFormat.newBuilder().setKeySize(keySize).setParams(com.google.crypto.tink.proto.AesEaxParams.newBuilder().setIvSize(ivSize).build()).build();
        return new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(format, prefixType);
    }
}
