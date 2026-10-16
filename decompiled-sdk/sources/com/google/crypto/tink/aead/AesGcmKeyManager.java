package com.google.crypto.tink.aead;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class AesGcmKeyManager extends com.google.crypto.tink.KeyTypeManager<com.google.crypto.tink.proto.AesGcmKey> {
    AesGcmKeyManager() {
        super(com.google.crypto.tink.proto.AesGcmKey.class, new com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<com.google.crypto.tink.Aead, com.google.crypto.tink.proto.AesGcmKey>(com.google.crypto.tink.Aead.class) { // from class: com.google.crypto.tink.aead.AesGcmKeyManager.1
            @Override // com.google.crypto.tink.KeyTypeManager.PrimitiveFactory
            public com.google.crypto.tink.Aead getPrimitive(com.google.crypto.tink.proto.AesGcmKey key) throws java.security.GeneralSecurityException {
                return new com.google.crypto.tink.subtle.AesGcmJce(key.getKeyValue().toByteArray());
            }
        });
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public java.lang.String getKeyType() {
        return "type.googleapis.com/google.crypto.tink.AesGcmKey";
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
    public void validateKey(com.google.crypto.tink.proto.AesGcmKey key) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.Validators.validateVersion(key.getVersion(), getVersion());
        com.google.crypto.tink.subtle.Validators.validateAesKeySize(key.getKeyValue().size());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.AesGcmKey parseKey(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return com.google.crypto.tink.proto.AesGcmKey.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.AesGcmKeyFormat, com.google.crypto.tink.proto.AesGcmKey> keyFactory() {
        return new com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.AesGcmKeyFormat, com.google.crypto.tink.proto.AesGcmKey>(com.google.crypto.tink.proto.AesGcmKeyFormat.class) { // from class: com.google.crypto.tink.aead.AesGcmKeyManager.2
            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public void validateKeyFormat(com.google.crypto.tink.proto.AesGcmKeyFormat format) throws java.security.GeneralSecurityException {
                com.google.crypto.tink.subtle.Validators.validateAesKeySize(format.getKeySize());
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.AesGcmKeyFormat parseKeyFormat(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return com.google.crypto.tink.proto.AesGcmKeyFormat.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.AesGcmKey createKey(com.google.crypto.tink.proto.AesGcmKeyFormat format) throws java.security.GeneralSecurityException {
                return com.google.crypto.tink.proto.AesGcmKey.newBuilder().setKeyValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(com.google.crypto.tink.subtle.Random.randBytes(format.getKeySize()))).setVersion(com.google.crypto.tink.aead.AesGcmKeyManager.this.getVersion()).build();
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.AesGcmKey deriveKey(com.google.crypto.tink.proto.AesGcmKeyFormat format, java.io.InputStream inputStream) throws java.security.GeneralSecurityException, java.io.IOException {
                com.google.crypto.tink.subtle.Validators.validateVersion(format.getVersion(), com.google.crypto.tink.aead.AesGcmKeyManager.this.getVersion());
                byte[] pseudorandomness = new byte[format.getKeySize()];
                try {
                    int read = inputStream.read(pseudorandomness);
                    if (read != format.getKeySize()) {
                        throw new java.security.GeneralSecurityException("Not enough pseudorandomness given");
                    }
                    return com.google.crypto.tink.proto.AesGcmKey.newBuilder().setKeyValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(pseudorandomness)).setVersion(com.google.crypto.tink.aead.AesGcmKeyManager.this.getVersion()).build();
                } catch (java.io.IOException e) {
                    throw new java.security.GeneralSecurityException("Reading pseudorandomness failed", e);
                }
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.AesGcmKeyFormat>> keyFormats() throws java.security.GeneralSecurityException {
                java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.AesGcmKeyFormat>> result = new java.util.HashMap<>();
                result.put("AES128_GCM", com.google.crypto.tink.aead.AesGcmKeyManager.createKeyFormat(16, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("AES128_GCM_RAW", com.google.crypto.tink.aead.AesGcmKeyManager.createKeyFormat(16, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                result.put("AES256_GCM", com.google.crypto.tink.aead.AesGcmKeyManager.createKeyFormat(32, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("AES256_GCM_RAW", com.google.crypto.tink.aead.AesGcmKeyManager.createKeyFormat(32, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                return java.util.Collections.unmodifiableMap(result);
            }
        };
    }

    public static void register(boolean newKeyAllowed) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerKeyManager(new com.google.crypto.tink.aead.AesGcmKeyManager(), newKeyAllowed);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate aes128GcmTemplate() {
        return createKeyTemplate(16, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate rawAes128GcmTemplate() {
        return createKeyTemplate(16, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate aes256GcmTemplate() {
        return createKeyTemplate(32, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate rawAes256GcmTemplate() {
        return createKeyTemplate(32, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW);
    }

    private static com.google.crypto.tink.KeyTemplate createKeyTemplate(int keySize, com.google.crypto.tink.KeyTemplate.OutputPrefixType prefixType) {
        com.google.crypto.tink.proto.AesGcmKeyFormat format = com.google.crypto.tink.proto.AesGcmKeyFormat.newBuilder().setKeySize(keySize).build();
        return com.google.crypto.tink.KeyTemplate.create(new com.google.crypto.tink.aead.AesGcmKeyManager().getKeyType(), format.toByteArray(), prefixType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.AesGcmKeyFormat> createKeyFormat(int keySize, com.google.crypto.tink.KeyTemplate.OutputPrefixType prefixType) {
        com.google.crypto.tink.proto.AesGcmKeyFormat format = com.google.crypto.tink.proto.AesGcmKeyFormat.newBuilder().setKeySize(keySize).build();
        return new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(format, prefixType);
    }
}
