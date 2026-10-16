package com.google.crypto.tink.aead;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class AesGcmSivKeyManager extends com.google.crypto.tink.KeyTypeManager<com.google.crypto.tink.proto.AesGcmSivKey> {
    AesGcmSivKeyManager() {
        super(com.google.crypto.tink.proto.AesGcmSivKey.class, new com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<com.google.crypto.tink.Aead, com.google.crypto.tink.proto.AesGcmSivKey>(com.google.crypto.tink.Aead.class) { // from class: com.google.crypto.tink.aead.AesGcmSivKeyManager.1
            @Override // com.google.crypto.tink.KeyTypeManager.PrimitiveFactory
            public com.google.crypto.tink.Aead getPrimitive(com.google.crypto.tink.proto.AesGcmSivKey key) throws java.security.GeneralSecurityException {
                return new com.google.crypto.tink.aead.subtle.AesGcmSiv(key.getKeyValue().toByteArray());
            }
        });
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public java.lang.String getKeyType() {
        return "type.googleapis.com/google.crypto.tink.AesGcmSivKey";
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
    public void validateKey(com.google.crypto.tink.proto.AesGcmSivKey key) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.Validators.validateVersion(key.getVersion(), getVersion());
        com.google.crypto.tink.subtle.Validators.validateAesKeySize(key.getKeyValue().size());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.AesGcmSivKey parseKey(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return com.google.crypto.tink.proto.AesGcmSivKey.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.AesGcmSivKeyFormat, com.google.crypto.tink.proto.AesGcmSivKey> keyFactory() {
        return new com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.AesGcmSivKeyFormat, com.google.crypto.tink.proto.AesGcmSivKey>(com.google.crypto.tink.proto.AesGcmSivKeyFormat.class) { // from class: com.google.crypto.tink.aead.AesGcmSivKeyManager.2
            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public void validateKeyFormat(com.google.crypto.tink.proto.AesGcmSivKeyFormat format) throws java.security.GeneralSecurityException {
                com.google.crypto.tink.subtle.Validators.validateAesKeySize(format.getKeySize());
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.AesGcmSivKeyFormat parseKeyFormat(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return com.google.crypto.tink.proto.AesGcmSivKeyFormat.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.AesGcmSivKey createKey(com.google.crypto.tink.proto.AesGcmSivKeyFormat format) {
                return com.google.crypto.tink.proto.AesGcmSivKey.newBuilder().setKeyValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(com.google.crypto.tink.subtle.Random.randBytes(format.getKeySize()))).setVersion(com.google.crypto.tink.aead.AesGcmSivKeyManager.this.getVersion()).build();
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.AesGcmSivKey deriveKey(com.google.crypto.tink.proto.AesGcmSivKeyFormat format, java.io.InputStream inputStream) throws java.security.GeneralSecurityException, java.io.IOException {
                com.google.crypto.tink.subtle.Validators.validateVersion(format.getVersion(), com.google.crypto.tink.aead.AesGcmSivKeyManager.this.getVersion());
                byte[] pseudorandomness = new byte[format.getKeySize()];
                try {
                    int read = inputStream.read(pseudorandomness);
                    if (read != format.getKeySize()) {
                        throw new java.security.GeneralSecurityException("Not enough pseudorandomness given");
                    }
                    return com.google.crypto.tink.proto.AesGcmSivKey.newBuilder().setKeyValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(pseudorandomness)).setVersion(com.google.crypto.tink.aead.AesGcmSivKeyManager.this.getVersion()).build();
                } catch (java.io.IOException e) {
                    throw new java.security.GeneralSecurityException("Reading pseudorandomness failed", e);
                }
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.AesGcmSivKeyFormat>> keyFormats() throws java.security.GeneralSecurityException {
                java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.AesGcmSivKeyFormat>> result = new java.util.HashMap<>();
                result.put("AES128_GCM_SIV", com.google.crypto.tink.aead.AesGcmSivKeyManager.createKeyFormat(16, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("AES128_GCM_SIV_RAW", com.google.crypto.tink.aead.AesGcmSivKeyManager.createKeyFormat(16, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                result.put("AES256_GCM_SIV", com.google.crypto.tink.aead.AesGcmSivKeyManager.createKeyFormat(32, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("AES256_GCM_SIV_RAW", com.google.crypto.tink.aead.AesGcmSivKeyManager.createKeyFormat(32, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                return java.util.Collections.unmodifiableMap(result);
            }
        };
    }

    private static boolean canUseAesGcmSive() throws javax.crypto.NoSuchPaddingException, java.security.NoSuchAlgorithmException {
        try {
            javax.crypto.Cipher.getInstance("AES/GCM-SIV/NoPadding");
            return true;
        } catch (java.security.NoSuchAlgorithmException | javax.crypto.NoSuchPaddingException e) {
            return false;
        }
    }

    public static void register(boolean newKeyAllowed) throws java.security.GeneralSecurityException {
        if (canUseAesGcmSive()) {
            com.google.crypto.tink.Registry.registerKeyManager(new com.google.crypto.tink.aead.AesGcmSivKeyManager(), newKeyAllowed);
        }
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate aes128GcmSivTemplate() {
        return createKeyTemplate(16, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate rawAes128GcmSivTemplate() {
        return createKeyTemplate(16, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate aes256GcmSivTemplate() {
        return createKeyTemplate(32, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate rawAes256GcmSivTemplate() {
        return createKeyTemplate(32, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW);
    }

    private static com.google.crypto.tink.KeyTemplate createKeyTemplate(int keySize, com.google.crypto.tink.KeyTemplate.OutputPrefixType prefixType) {
        com.google.crypto.tink.proto.AesGcmSivKeyFormat format = com.google.crypto.tink.proto.AesGcmSivKeyFormat.newBuilder().setKeySize(keySize).build();
        return com.google.crypto.tink.KeyTemplate.create(new com.google.crypto.tink.aead.AesGcmSivKeyManager().getKeyType(), format.toByteArray(), prefixType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.AesGcmSivKeyFormat> createKeyFormat(int keySize, com.google.crypto.tink.KeyTemplate.OutputPrefixType prefixType) {
        com.google.crypto.tink.proto.AesGcmSivKeyFormat format = com.google.crypto.tink.proto.AesGcmSivKeyFormat.newBuilder().setKeySize(keySize).build();
        return new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(format, prefixType);
    }
}
