package com.google.crypto.tink.daead;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class AesSivKeyManager extends com.google.crypto.tink.KeyTypeManager<com.google.crypto.tink.proto.AesSivKey> {
    private static final int KEY_SIZE_IN_BYTES = 64;

    AesSivKeyManager() {
        super(com.google.crypto.tink.proto.AesSivKey.class, new com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<com.google.crypto.tink.DeterministicAead, com.google.crypto.tink.proto.AesSivKey>(com.google.crypto.tink.DeterministicAead.class) { // from class: com.google.crypto.tink.daead.AesSivKeyManager.1
            @Override // com.google.crypto.tink.KeyTypeManager.PrimitiveFactory
            public com.google.crypto.tink.DeterministicAead getPrimitive(com.google.crypto.tink.proto.AesSivKey key) throws java.security.GeneralSecurityException {
                return new com.google.crypto.tink.subtle.AesSiv(key.getKeyValue().toByteArray());
            }
        });
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public java.lang.String getKeyType() {
        return "type.googleapis.com/google.crypto.tink.AesSivKey";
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
    public void validateKey(com.google.crypto.tink.proto.AesSivKey key) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.Validators.validateVersion(key.getVersion(), getVersion());
        if (key.getKeyValue().size() != 64) {
            throw new java.security.InvalidKeyException("invalid key size: " + key.getKeyValue().size() + ". Valid keys must have 64 bytes.");
        }
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.AesSivKey parseKey(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return com.google.crypto.tink.proto.AesSivKey.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.AesSivKeyFormat, com.google.crypto.tink.proto.AesSivKey> keyFactory() {
        return new com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.AesSivKeyFormat, com.google.crypto.tink.proto.AesSivKey>(com.google.crypto.tink.proto.AesSivKeyFormat.class) { // from class: com.google.crypto.tink.daead.AesSivKeyManager.2
            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public void validateKeyFormat(com.google.crypto.tink.proto.AesSivKeyFormat format) throws java.security.GeneralSecurityException {
                if (format.getKeySize() != 64) {
                    throw new java.security.InvalidAlgorithmParameterException("invalid key size: " + format.getKeySize() + ". Valid keys must have 64 bytes.");
                }
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.AesSivKeyFormat parseKeyFormat(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return com.google.crypto.tink.proto.AesSivKeyFormat.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.AesSivKey createKey(com.google.crypto.tink.proto.AesSivKeyFormat format) throws java.security.GeneralSecurityException {
                return com.google.crypto.tink.proto.AesSivKey.newBuilder().setKeyValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(com.google.crypto.tink.subtle.Random.randBytes(format.getKeySize()))).setVersion(com.google.crypto.tink.daead.AesSivKeyManager.this.getVersion()).build();
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.AesSivKey deriveKey(com.google.crypto.tink.proto.AesSivKeyFormat format, java.io.InputStream inputStream) throws java.security.GeneralSecurityException, java.io.IOException {
                com.google.crypto.tink.subtle.Validators.validateVersion(format.getVersion(), com.google.crypto.tink.daead.AesSivKeyManager.this.getVersion());
                byte[] pseudorandomness = new byte[64];
                try {
                    int read = inputStream.read(pseudorandomness);
                    if (read != 64) {
                        throw new java.security.GeneralSecurityException("Not enough pseudorandomness given");
                    }
                    return com.google.crypto.tink.proto.AesSivKey.newBuilder().setKeyValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(pseudorandomness)).setVersion(com.google.crypto.tink.daead.AesSivKeyManager.this.getVersion()).build();
                } catch (java.io.IOException e) {
                    throw new java.security.GeneralSecurityException("Reading pseudorandomness failed", e);
                }
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.AesSivKeyFormat>> keyFormats() throws java.security.GeneralSecurityException {
                java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.AesSivKeyFormat>> result = new java.util.HashMap<>();
                result.put("AES256_SIV", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.proto.AesSivKeyFormat.newBuilder().setKeySize(64).build(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("AES256_SIV_RAW", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.proto.AesSivKeyFormat.newBuilder().setKeySize(64).build(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                return java.util.Collections.unmodifiableMap(result);
            }
        };
    }

    public static void register(boolean newKeyAllowed) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerKeyManager(new com.google.crypto.tink.daead.AesSivKeyManager(), newKeyAllowed);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate aes256SivTemplate() {
        return createKeyTemplate(64, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate rawAes256SivTemplate() {
        return createKeyTemplate(64, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW);
    }

    private static com.google.crypto.tink.KeyTemplate createKeyTemplate(int keySize, com.google.crypto.tink.KeyTemplate.OutputPrefixType prefixType) {
        com.google.crypto.tink.proto.AesSivKeyFormat format = com.google.crypto.tink.proto.AesSivKeyFormat.newBuilder().setKeySize(keySize).build();
        return com.google.crypto.tink.KeyTemplate.create(new com.google.crypto.tink.daead.AesSivKeyManager().getKeyType(), format.toByteArray(), prefixType);
    }
}
