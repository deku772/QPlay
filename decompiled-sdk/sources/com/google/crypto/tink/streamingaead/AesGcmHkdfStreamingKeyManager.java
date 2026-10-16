package com.google.crypto.tink.streamingaead;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class AesGcmHkdfStreamingKeyManager extends com.google.crypto.tink.KeyTypeManager<com.google.crypto.tink.proto.AesGcmHkdfStreamingKey> {
    private static final int NONCE_PREFIX_IN_BYTES = 7;
    private static final int TAG_SIZE_IN_BYTES = 16;

    AesGcmHkdfStreamingKeyManager() {
        super(com.google.crypto.tink.proto.AesGcmHkdfStreamingKey.class, new com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<com.google.crypto.tink.StreamingAead, com.google.crypto.tink.proto.AesGcmHkdfStreamingKey>(com.google.crypto.tink.StreamingAead.class) { // from class: com.google.crypto.tink.streamingaead.AesGcmHkdfStreamingKeyManager.1
            @Override // com.google.crypto.tink.KeyTypeManager.PrimitiveFactory
            public com.google.crypto.tink.StreamingAead getPrimitive(com.google.crypto.tink.proto.AesGcmHkdfStreamingKey key) throws java.security.GeneralSecurityException {
                return new com.google.crypto.tink.subtle.AesGcmHkdfStreaming(key.getKeyValue().toByteArray(), com.google.crypto.tink.streamingaead.StreamingAeadUtil.toHmacAlgo(key.getParams().getHkdfHashType()), key.getParams().getDerivedKeySize(), key.getParams().getCiphertextSegmentSize(), 0);
            }
        });
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public java.lang.String getKeyType() {
        return "type.googleapis.com/google.crypto.tink.AesGcmHkdfStreamingKey";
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
    public void validateKey(com.google.crypto.tink.proto.AesGcmHkdfStreamingKey key) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.Validators.validateVersion(key.getVersion(), getVersion());
        validateParams(key.getParams());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.AesGcmHkdfStreamingKey parseKey(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return com.google.crypto.tink.proto.AesGcmHkdfStreamingKey.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.AesGcmHkdfStreamingKeyFormat, com.google.crypto.tink.proto.AesGcmHkdfStreamingKey> keyFactory() {
        return new com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.AesGcmHkdfStreamingKeyFormat, com.google.crypto.tink.proto.AesGcmHkdfStreamingKey>(com.google.crypto.tink.proto.AesGcmHkdfStreamingKeyFormat.class) { // from class: com.google.crypto.tink.streamingaead.AesGcmHkdfStreamingKeyManager.2
            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public void validateKeyFormat(com.google.crypto.tink.proto.AesGcmHkdfStreamingKeyFormat format) throws java.security.GeneralSecurityException {
                if (format.getKeySize() >= 16) {
                    com.google.crypto.tink.streamingaead.AesGcmHkdfStreamingKeyManager.validateParams(format.getParams());
                    return;
                }
                throw new java.security.GeneralSecurityException("key_size must be at least 16 bytes");
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.AesGcmHkdfStreamingKeyFormat parseKeyFormat(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return com.google.crypto.tink.proto.AesGcmHkdfStreamingKeyFormat.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.AesGcmHkdfStreamingKey createKey(com.google.crypto.tink.proto.AesGcmHkdfStreamingKeyFormat format) throws java.security.GeneralSecurityException {
                return com.google.crypto.tink.proto.AesGcmHkdfStreamingKey.newBuilder().setKeyValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(com.google.crypto.tink.subtle.Random.randBytes(format.getKeySize()))).setParams(format.getParams()).setVersion(com.google.crypto.tink.streamingaead.AesGcmHkdfStreamingKeyManager.this.getVersion()).build();
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.AesGcmHkdfStreamingKey deriveKey(com.google.crypto.tink.proto.AesGcmHkdfStreamingKeyFormat format, java.io.InputStream inputStream) throws java.security.GeneralSecurityException, java.io.IOException {
                com.google.crypto.tink.subtle.Validators.validateVersion(format.getVersion(), com.google.crypto.tink.streamingaead.AesGcmHkdfStreamingKeyManager.this.getVersion());
                byte[] pseudorandomness = new byte[format.getKeySize()];
                try {
                    int read = inputStream.read(pseudorandomness);
                    if (read != format.getKeySize()) {
                        throw new java.security.GeneralSecurityException("Not enough pseudorandomness given");
                    }
                    return com.google.crypto.tink.proto.AesGcmHkdfStreamingKey.newBuilder().setKeyValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(pseudorandomness)).setParams(format.getParams()).setVersion(com.google.crypto.tink.streamingaead.AesGcmHkdfStreamingKeyManager.this.getVersion()).build();
                } catch (java.io.IOException e) {
                    throw new java.security.GeneralSecurityException("Reading pseudorandomness failed", e);
                }
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.AesGcmHkdfStreamingKeyFormat>> keyFormats() throws java.security.GeneralSecurityException {
                java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.AesGcmHkdfStreamingKeyFormat>> result = new java.util.HashMap<>();
                result.put("AES128_GCM_HKDF_4KB", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.streamingaead.AesGcmHkdfStreamingKeyManager.createKeyFormat(16, com.google.crypto.tink.proto.HashType.SHA256, 16, 4096), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                result.put("AES128_GCM_HKDF_1MB", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.streamingaead.AesGcmHkdfStreamingKeyManager.createKeyFormat(16, com.google.crypto.tink.proto.HashType.SHA256, 16, 1048576), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                result.put("AES256_GCM_HKDF_4KB", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.streamingaead.AesGcmHkdfStreamingKeyManager.createKeyFormat(32, com.google.crypto.tink.proto.HashType.SHA256, 32, 4096), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                result.put("AES256_GCM_HKDF_1MB", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.streamingaead.AesGcmHkdfStreamingKeyManager.createKeyFormat(32, com.google.crypto.tink.proto.HashType.SHA256, 32, 1048576), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                return java.util.Collections.unmodifiableMap(result);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void validateParams(com.google.crypto.tink.proto.AesGcmHkdfStreamingParams params) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.Validators.validateAesKeySize(params.getDerivedKeySize());
        if (params.getHkdfHashType() == com.google.crypto.tink.proto.HashType.UNKNOWN_HASH) {
            throw new java.security.GeneralSecurityException("unknown HKDF hash type");
        }
        if (params.getCiphertextSegmentSize() < params.getDerivedKeySize() + 7 + 16 + 2) {
            throw new java.security.GeneralSecurityException("ciphertext_segment_size must be at least (derived_key_size + NONCE_PREFIX_IN_BYTES + TAG_SIZE_IN_BYTES + 2)");
        }
    }

    public static void register(boolean newKeyAllowed) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerKeyManager(new com.google.crypto.tink.streamingaead.AesGcmHkdfStreamingKeyManager(), newKeyAllowed);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate aes128GcmHkdf4KBTemplate() {
        return createKeyTemplate(16, com.google.crypto.tink.proto.HashType.SHA256, 16, 4096);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate aes128GcmHkdf1MBTemplate() {
        return createKeyTemplate(16, com.google.crypto.tink.proto.HashType.SHA256, 16, 1048576);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate aes256GcmHkdf4KBTemplate() {
        return createKeyTemplate(32, com.google.crypto.tink.proto.HashType.SHA256, 32, 4096);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate aes256GcmHkdf1MBTemplate() {
        return createKeyTemplate(32, com.google.crypto.tink.proto.HashType.SHA256, 32, 1048576);
    }

    private static com.google.crypto.tink.KeyTemplate createKeyTemplate(int mainKeySize, com.google.crypto.tink.proto.HashType hkdfHashType, int derivedKeySize, int ciphertextSegmentSize) {
        com.google.crypto.tink.proto.AesGcmHkdfStreamingKeyFormat format = createKeyFormat(mainKeySize, hkdfHashType, derivedKeySize, ciphertextSegmentSize);
        return com.google.crypto.tink.KeyTemplate.create(new com.google.crypto.tink.streamingaead.AesGcmHkdfStreamingKeyManager().getKeyType(), format.toByteArray(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.proto.AesGcmHkdfStreamingKeyFormat createKeyFormat(int mainKeySize, com.google.crypto.tink.proto.HashType hkdfHashType, int derivedKeySize, int ciphertextSegmentSize) {
        com.google.crypto.tink.proto.AesGcmHkdfStreamingParams keyParams = com.google.crypto.tink.proto.AesGcmHkdfStreamingParams.newBuilder().setCiphertextSegmentSize(ciphertextSegmentSize).setDerivedKeySize(derivedKeySize).setHkdfHashType(hkdfHashType).build();
        return com.google.crypto.tink.proto.AesGcmHkdfStreamingKeyFormat.newBuilder().setKeySize(mainKeySize).setParams(keyParams).build();
    }
}
