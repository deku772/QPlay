package com.google.crypto.tink.mac;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class HmacKeyManager extends com.google.crypto.tink.KeyTypeManager<com.google.crypto.tink.proto.HmacKey> {
    private static final int MIN_KEY_SIZE_IN_BYTES = 16;
    private static final int MIN_TAG_SIZE_IN_BYTES = 10;

    public HmacKeyManager() {
        super(com.google.crypto.tink.proto.HmacKey.class, new com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<com.google.crypto.tink.Mac, com.google.crypto.tink.proto.HmacKey>(com.google.crypto.tink.Mac.class) { // from class: com.google.crypto.tink.mac.HmacKeyManager.1
            @Override // com.google.crypto.tink.KeyTypeManager.PrimitiveFactory
            public com.google.crypto.tink.Mac getPrimitive(com.google.crypto.tink.proto.HmacKey key) throws java.security.GeneralSecurityException {
                com.google.crypto.tink.proto.HashType hash = key.getParams().getHash();
                byte[] keyValue = key.getKeyValue().toByteArray();
                javax.crypto.spec.SecretKeySpec keySpec = new javax.crypto.spec.SecretKeySpec(keyValue, "HMAC");
                int tagSize = key.getParams().getTagSize();
                int i = com.google.crypto.tink.mac.HmacKeyManager.AnonymousClass3.$SwitchMap$com$google$crypto$tink$proto$HashType[hash.ordinal()];
                if (i == 1) {
                    return new com.google.crypto.tink.subtle.PrfMac(new com.google.crypto.tink.subtle.PrfHmacJce("HMACSHA1", keySpec), tagSize);
                }
                if (i == 2) {
                    return new com.google.crypto.tink.subtle.PrfMac(new com.google.crypto.tink.subtle.PrfHmacJce("HMACSHA224", keySpec), tagSize);
                }
                if (i == 3) {
                    return new com.google.crypto.tink.subtle.PrfMac(new com.google.crypto.tink.subtle.PrfHmacJce("HMACSHA256", keySpec), tagSize);
                }
                if (i == 4) {
                    return new com.google.crypto.tink.subtle.PrfMac(new com.google.crypto.tink.subtle.PrfHmacJce("HMACSHA384", keySpec), tagSize);
                }
                if (i == 5) {
                    return new com.google.crypto.tink.subtle.PrfMac(new com.google.crypto.tink.subtle.PrfHmacJce("HMACSHA512", keySpec), tagSize);
                }
                throw new java.security.GeneralSecurityException("unknown hash");
            }
        });
    }

    /* renamed from: com.google.crypto.tink.mac.HmacKeyManager$3, reason: invalid class name */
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
                $SwitchMap$com$google$crypto$tink$proto$HashType[com.google.crypto.tink.proto.HashType.SHA224.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$HashType[com.google.crypto.tink.proto.HashType.SHA256.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$HashType[com.google.crypto.tink.proto.HashType.SHA384.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$HashType[com.google.crypto.tink.proto.HashType.SHA512.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError e5) {
            }
        }
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public java.lang.String getKeyType() {
        return "type.googleapis.com/google.crypto.tink.HmacKey";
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
    public void validateKey(com.google.crypto.tink.proto.HmacKey key) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.Validators.validateVersion(key.getVersion(), getVersion());
        if (key.getKeyValue().size() < 16) {
            throw new java.security.GeneralSecurityException("key too short");
        }
        validateParams(key.getParams());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.HmacKey parseKey(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return com.google.crypto.tink.proto.HmacKey.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void validateParams(com.google.crypto.tink.proto.HmacParams params) throws java.security.GeneralSecurityException {
        if (params.getTagSize() < 10) {
            throw new java.security.GeneralSecurityException("tag size too small");
        }
        int i = com.google.crypto.tink.mac.HmacKeyManager.AnonymousClass3.$SwitchMap$com$google$crypto$tink$proto$HashType[params.getHash().ordinal()];
        if (i == 1) {
            if (params.getTagSize() > 20) {
                throw new java.security.GeneralSecurityException("tag size too big");
            }
            return;
        }
        if (i == 2) {
            if (params.getTagSize() > 28) {
                throw new java.security.GeneralSecurityException("tag size too big");
            }
            return;
        }
        if (i == 3) {
            if (params.getTagSize() > 32) {
                throw new java.security.GeneralSecurityException("tag size too big");
            }
        } else if (i == 4) {
            if (params.getTagSize() > 48) {
                throw new java.security.GeneralSecurityException("tag size too big");
            }
        } else {
            if (i == 5) {
                if (params.getTagSize() > 64) {
                    throw new java.security.GeneralSecurityException("tag size too big");
                }
                return;
            }
            throw new java.security.GeneralSecurityException("unknown hash type");
        }
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.HmacKeyFormat, com.google.crypto.tink.proto.HmacKey> keyFactory() {
        return new com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.HmacKeyFormat, com.google.crypto.tink.proto.HmacKey>(com.google.crypto.tink.proto.HmacKeyFormat.class) { // from class: com.google.crypto.tink.mac.HmacKeyManager.2
            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public void validateKeyFormat(com.google.crypto.tink.proto.HmacKeyFormat format) throws java.security.GeneralSecurityException {
                if (format.getKeySize() >= 16) {
                    com.google.crypto.tink.mac.HmacKeyManager.validateParams(format.getParams());
                    return;
                }
                throw new java.security.GeneralSecurityException("key too short");
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.HmacKeyFormat parseKeyFormat(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return com.google.crypto.tink.proto.HmacKeyFormat.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.HmacKey createKey(com.google.crypto.tink.proto.HmacKeyFormat format) throws java.security.GeneralSecurityException {
                return com.google.crypto.tink.proto.HmacKey.newBuilder().setVersion(com.google.crypto.tink.mac.HmacKeyManager.this.getVersion()).setParams(format.getParams()).setKeyValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(com.google.crypto.tink.subtle.Random.randBytes(format.getKeySize()))).build();
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.HmacKey deriveKey(com.google.crypto.tink.proto.HmacKeyFormat format, java.io.InputStream inputStream) throws java.security.GeneralSecurityException, java.io.IOException {
                com.google.crypto.tink.subtle.Validators.validateVersion(format.getVersion(), com.google.crypto.tink.mac.HmacKeyManager.this.getVersion());
                byte[] pseudorandomness = new byte[format.getKeySize()];
                try {
                    int read = inputStream.read(pseudorandomness);
                    if (read != format.getKeySize()) {
                        throw new java.security.GeneralSecurityException("Not enough pseudorandomness given");
                    }
                    return com.google.crypto.tink.proto.HmacKey.newBuilder().setVersion(com.google.crypto.tink.mac.HmacKeyManager.this.getVersion()).setParams(format.getParams()).setKeyValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(pseudorandomness)).build();
                } catch (java.io.IOException e) {
                    throw new java.security.GeneralSecurityException("Reading pseudorandomness failed", e);
                }
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.HmacKeyFormat>> keyFormats() throws java.security.GeneralSecurityException {
                java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.HmacKeyFormat>> result = new java.util.HashMap<>();
                result.put("HMAC_SHA256_128BITTAG", com.google.crypto.tink.mac.HmacKeyManager.createKeyFormat(32, 16, com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("HMAC_SHA256_128BITTAG_RAW", com.google.crypto.tink.mac.HmacKeyManager.createKeyFormat(32, 16, com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                result.put("HMAC_SHA256_256BITTAG", com.google.crypto.tink.mac.HmacKeyManager.createKeyFormat(32, 32, com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("HMAC_SHA256_256BITTAG_RAW", com.google.crypto.tink.mac.HmacKeyManager.createKeyFormat(32, 32, com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                result.put("HMAC_SHA512_128BITTAG", com.google.crypto.tink.mac.HmacKeyManager.createKeyFormat(64, 16, com.google.crypto.tink.proto.HashType.SHA512, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("HMAC_SHA512_128BITTAG_RAW", com.google.crypto.tink.mac.HmacKeyManager.createKeyFormat(64, 16, com.google.crypto.tink.proto.HashType.SHA512, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                result.put("HMAC_SHA512_256BITTAG", com.google.crypto.tink.mac.HmacKeyManager.createKeyFormat(64, 32, com.google.crypto.tink.proto.HashType.SHA512, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("HMAC_SHA512_256BITTAG_RAW", com.google.crypto.tink.mac.HmacKeyManager.createKeyFormat(64, 32, com.google.crypto.tink.proto.HashType.SHA512, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                result.put("HMAC_SHA512_512BITTAG", com.google.crypto.tink.mac.HmacKeyManager.createKeyFormat(64, 64, com.google.crypto.tink.proto.HashType.SHA512, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("HMAC_SHA512_512BITTAG_RAW", com.google.crypto.tink.mac.HmacKeyManager.createKeyFormat(64, 64, com.google.crypto.tink.proto.HashType.SHA512, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                return java.util.Collections.unmodifiableMap(result);
            }
        };
    }

    public static void register(boolean newKeyAllowed) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerKeyManager(new com.google.crypto.tink.mac.HmacKeyManager(), newKeyAllowed);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate hmacSha256HalfDigestTemplate() {
        return createTemplate(32, 16, com.google.crypto.tink.proto.HashType.SHA256);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate hmacSha256Template() {
        return createTemplate(32, 32, com.google.crypto.tink.proto.HashType.SHA256);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate hmacSha512HalfDigestTemplate() {
        return createTemplate(64, 32, com.google.crypto.tink.proto.HashType.SHA512);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate hmacSha512Template() {
        return createTemplate(64, 64, com.google.crypto.tink.proto.HashType.SHA512);
    }

    private static com.google.crypto.tink.KeyTemplate createTemplate(int keySize, int tagSize, com.google.crypto.tink.proto.HashType hashType) {
        com.google.crypto.tink.proto.HmacParams params = com.google.crypto.tink.proto.HmacParams.newBuilder().setHash(hashType).setTagSize(tagSize).build();
        com.google.crypto.tink.proto.HmacKeyFormat format = com.google.crypto.tink.proto.HmacKeyFormat.newBuilder().setParams(params).setKeySize(keySize).build();
        return com.google.crypto.tink.KeyTemplate.create(new com.google.crypto.tink.mac.HmacKeyManager().getKeyType(), format.toByteArray(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.HmacKeyFormat> createKeyFormat(int keySize, int tagSize, com.google.crypto.tink.proto.HashType hashType, com.google.crypto.tink.KeyTemplate.OutputPrefixType prefixType) {
        return new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.proto.HmacKeyFormat.newBuilder().setParams(com.google.crypto.tink.proto.HmacParams.newBuilder().setHash(hashType).setTagSize(tagSize).build()).setKeySize(keySize).build(), prefixType);
    }
}
