package com.google.crypto.tink.streamingaead;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class AesCtrHmacStreamingKeyManager extends com.google.crypto.tink.KeyTypeManager<com.google.crypto.tink.proto.AesCtrHmacStreamingKey> {
    private static final int MIN_TAG_SIZE_IN_BYTES = 10;
    private static final int NONCE_PREFIX_IN_BYTES = 7;

    AesCtrHmacStreamingKeyManager() {
        super(com.google.crypto.tink.proto.AesCtrHmacStreamingKey.class, new com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<com.google.crypto.tink.StreamingAead, com.google.crypto.tink.proto.AesCtrHmacStreamingKey>(com.google.crypto.tink.StreamingAead.class) { // from class: com.google.crypto.tink.streamingaead.AesCtrHmacStreamingKeyManager.1
            @Override // com.google.crypto.tink.KeyTypeManager.PrimitiveFactory
            public com.google.crypto.tink.StreamingAead getPrimitive(com.google.crypto.tink.proto.AesCtrHmacStreamingKey key) throws java.security.GeneralSecurityException {
                return new com.google.crypto.tink.subtle.AesCtrHmacStreaming(key.getKeyValue().toByteArray(), com.google.crypto.tink.streamingaead.StreamingAeadUtil.toHmacAlgo(key.getParams().getHkdfHashType()), key.getParams().getDerivedKeySize(), com.google.crypto.tink.streamingaead.StreamingAeadUtil.toHmacAlgo(key.getParams().getHmacParams().getHash()), key.getParams().getHmacParams().getTagSize(), key.getParams().getCiphertextSegmentSize(), 0);
            }
        });
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public java.lang.String getKeyType() {
        return "type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey";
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
    public void validateKey(com.google.crypto.tink.proto.AesCtrHmacStreamingKey key) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.Validators.validateVersion(key.getVersion(), getVersion());
        if (key.getKeyValue().size() < 16) {
            throw new java.security.GeneralSecurityException("key_value must have at least 16 bytes");
        }
        if (key.getKeyValue().size() < key.getParams().getDerivedKeySize()) {
            throw new java.security.GeneralSecurityException("key_value must have at least as many bits as derived keys");
        }
        validateParams(key.getParams());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.AesCtrHmacStreamingKey parseKey(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return com.google.crypto.tink.proto.AesCtrHmacStreamingKey.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.AesCtrHmacStreamingKeyFormat, com.google.crypto.tink.proto.AesCtrHmacStreamingKey> keyFactory() {
        return new com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.AesCtrHmacStreamingKeyFormat, com.google.crypto.tink.proto.AesCtrHmacStreamingKey>(com.google.crypto.tink.proto.AesCtrHmacStreamingKeyFormat.class) { // from class: com.google.crypto.tink.streamingaead.AesCtrHmacStreamingKeyManager.2
            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public void validateKeyFormat(com.google.crypto.tink.proto.AesCtrHmacStreamingKeyFormat format) throws java.security.GeneralSecurityException {
                if (format.getKeySize() >= 16) {
                    com.google.crypto.tink.streamingaead.AesCtrHmacStreamingKeyManager.validateParams(format.getParams());
                    return;
                }
                throw new java.security.GeneralSecurityException("key_size must be at least 16 bytes");
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.AesCtrHmacStreamingKeyFormat parseKeyFormat(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return com.google.crypto.tink.proto.AesCtrHmacStreamingKeyFormat.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.AesCtrHmacStreamingKey createKey(com.google.crypto.tink.proto.AesCtrHmacStreamingKeyFormat format) throws java.security.GeneralSecurityException {
                return com.google.crypto.tink.proto.AesCtrHmacStreamingKey.newBuilder().setKeyValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(com.google.crypto.tink.subtle.Random.randBytes(format.getKeySize()))).setParams(format.getParams()).setVersion(com.google.crypto.tink.streamingaead.AesCtrHmacStreamingKeyManager.this.getVersion()).build();
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.AesCtrHmacStreamingKeyFormat>> keyFormats() throws java.security.GeneralSecurityException {
                java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.AesCtrHmacStreamingKeyFormat>> result = new java.util.HashMap<>();
                result.put("AES128_CTR_HMAC_SHA256_4KB", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.streamingaead.AesCtrHmacStreamingKeyManager.createKeyFormat(16, com.google.crypto.tink.proto.HashType.SHA256, 16, com.google.crypto.tink.proto.HashType.SHA256, 32, 4096), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                result.put("AES128_CTR_HMAC_SHA256_1MB", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.streamingaead.AesCtrHmacStreamingKeyManager.createKeyFormat(16, com.google.crypto.tink.proto.HashType.SHA256, 16, com.google.crypto.tink.proto.HashType.SHA256, 32, 1048576), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                result.put("AES256_CTR_HMAC_SHA256_4KB", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.streamingaead.AesCtrHmacStreamingKeyManager.createKeyFormat(32, com.google.crypto.tink.proto.HashType.SHA256, 32, com.google.crypto.tink.proto.HashType.SHA256, 32, 4096), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                result.put("AES256_CTR_HMAC_SHA256_1MB", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.streamingaead.AesCtrHmacStreamingKeyManager.createKeyFormat(32, com.google.crypto.tink.proto.HashType.SHA256, 32, com.google.crypto.tink.proto.HashType.SHA256, 32, 1048576), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                return java.util.Collections.unmodifiableMap(result);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void validateParams(com.google.crypto.tink.proto.AesCtrHmacStreamingParams params) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.Validators.validateAesKeySize(params.getDerivedKeySize());
        if (params.getHkdfHashType() == com.google.crypto.tink.proto.HashType.UNKNOWN_HASH) {
            throw new java.security.GeneralSecurityException("unknown HKDF hash type");
        }
        if (params.getHmacParams().getHash() == com.google.crypto.tink.proto.HashType.UNKNOWN_HASH) {
            throw new java.security.GeneralSecurityException("unknown HMAC hash type");
        }
        validateHmacParams(params.getHmacParams());
        if (params.getCiphertextSegmentSize() < params.getDerivedKeySize() + params.getHmacParams().getTagSize() + 2 + 7) {
            throw new java.security.GeneralSecurityException("ciphertext_segment_size must be at least (derived_key_size + tag_size + NONCE_PREFIX_IN_BYTES + 2)");
        }
    }

    private static void validateHmacParams(com.google.crypto.tink.proto.HmacParams params) throws java.security.GeneralSecurityException {
        if (params.getTagSize() < 10) {
            throw new java.security.GeneralSecurityException("tag size too small");
        }
        int i = com.google.crypto.tink.streamingaead.AesCtrHmacStreamingKeyManager.AnonymousClass3.$SwitchMap$com$google$crypto$tink$proto$HashType[params.getHash().ordinal()];
        if (i == 1) {
            if (params.getTagSize() > 20) {
                throw new java.security.GeneralSecurityException("tag size too big");
            }
        } else if (i == 2) {
            if (params.getTagSize() > 32) {
                throw new java.security.GeneralSecurityException("tag size too big");
            }
        } else {
            if (i == 3) {
                if (params.getTagSize() > 64) {
                    throw new java.security.GeneralSecurityException("tag size too big");
                }
                return;
            }
            throw new java.security.GeneralSecurityException("unknown hash type");
        }
    }

    /* renamed from: com.google.crypto.tink.streamingaead.AesCtrHmacStreamingKeyManager$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$google$crypto$tink$proto$HashType;

        static {
            int[] iArr = new int[com.google.crypto.tink.proto.HashType.values().length];
            $SwitchMap$com$google$crypto$tink$proto$HashType = iArr;
            try {
                iArr[com.google.crypto.tink.proto.HashType.SHA1.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$HashType[com.google.crypto.tink.proto.HashType.SHA256.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$HashType[com.google.crypto.tink.proto.HashType.SHA512.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e3) {
            }
        }
    }

    public static void register(boolean newKeyAllowed) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerKeyManager(new com.google.crypto.tink.streamingaead.AesCtrHmacStreamingKeyManager(), newKeyAllowed);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate aes128CtrHmacSha2564KBTemplate() {
        return createKeyTemplate(16, com.google.crypto.tink.proto.HashType.SHA256, 16, com.google.crypto.tink.proto.HashType.SHA256, 32, 4096);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate aes128CtrHmacSha2561MBTemplate() {
        return createKeyTemplate(16, com.google.crypto.tink.proto.HashType.SHA256, 16, com.google.crypto.tink.proto.HashType.SHA256, 32, 1048576);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate aes256CtrHmacSha2564KBTemplate() {
        return createKeyTemplate(32, com.google.crypto.tink.proto.HashType.SHA256, 32, com.google.crypto.tink.proto.HashType.SHA256, 32, 4096);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate aes256CtrHmacSha2561MBTemplate() {
        return createKeyTemplate(32, com.google.crypto.tink.proto.HashType.SHA256, 32, com.google.crypto.tink.proto.HashType.SHA256, 32, 1048576);
    }

    private static com.google.crypto.tink.KeyTemplate createKeyTemplate(int mainKeySize, com.google.crypto.tink.proto.HashType hkdfHashType, int derivedKeySize, com.google.crypto.tink.proto.HashType macHashType, int tagSize, int ciphertextSegmentSize) {
        com.google.crypto.tink.proto.AesCtrHmacStreamingKeyFormat format = createKeyFormat(mainKeySize, hkdfHashType, derivedKeySize, macHashType, tagSize, ciphertextSegmentSize);
        return com.google.crypto.tink.KeyTemplate.create(new com.google.crypto.tink.streamingaead.AesCtrHmacStreamingKeyManager().getKeyType(), format.toByteArray(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.proto.AesCtrHmacStreamingKeyFormat createKeyFormat(int mainKeySize, com.google.crypto.tink.proto.HashType hkdfHashType, int derivedKeySize, com.google.crypto.tink.proto.HashType macHashType, int tagSize, int ciphertextSegmentSize) {
        com.google.crypto.tink.proto.HmacParams hmacParams = com.google.crypto.tink.proto.HmacParams.newBuilder().setHash(macHashType).setTagSize(tagSize).build();
        com.google.crypto.tink.proto.AesCtrHmacStreamingParams params = com.google.crypto.tink.proto.AesCtrHmacStreamingParams.newBuilder().setCiphertextSegmentSize(ciphertextSegmentSize).setDerivedKeySize(derivedKeySize).setHkdfHashType(hkdfHashType).setHmacParams(hmacParams).build();
        return com.google.crypto.tink.proto.AesCtrHmacStreamingKeyFormat.newBuilder().setParams(params).setKeySize(mainKeySize).build();
    }
}
