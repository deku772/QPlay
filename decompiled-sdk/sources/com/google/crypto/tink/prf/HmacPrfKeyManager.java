package com.google.crypto.tink.prf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class HmacPrfKeyManager extends com.google.crypto.tink.KeyTypeManager<com.google.crypto.tink.proto.HmacPrfKey> {
    private static final int MIN_KEY_SIZE_IN_BYTES = 16;

    public HmacPrfKeyManager() {
        super(com.google.crypto.tink.proto.HmacPrfKey.class, new com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<com.google.crypto.tink.prf.Prf, com.google.crypto.tink.proto.HmacPrfKey>(com.google.crypto.tink.prf.Prf.class) { // from class: com.google.crypto.tink.prf.HmacPrfKeyManager.1
            @Override // com.google.crypto.tink.KeyTypeManager.PrimitiveFactory
            public com.google.crypto.tink.prf.Prf getPrimitive(com.google.crypto.tink.proto.HmacPrfKey key) throws java.security.GeneralSecurityException {
                com.google.crypto.tink.proto.HashType hash = key.getParams().getHash();
                byte[] keyValue = key.getKeyValue().toByteArray();
                javax.crypto.spec.SecretKeySpec keySpec = new javax.crypto.spec.SecretKeySpec(keyValue, "HMAC");
                int i = com.google.crypto.tink.prf.HmacPrfKeyManager.AnonymousClass3.$SwitchMap$com$google$crypto$tink$proto$HashType[hash.ordinal()];
                if (i == 1) {
                    return new com.google.crypto.tink.subtle.PrfHmacJce("HMACSHA1", keySpec);
                }
                if (i == 2) {
                    return new com.google.crypto.tink.subtle.PrfHmacJce("HMACSHA224", keySpec);
                }
                if (i == 3) {
                    return new com.google.crypto.tink.subtle.PrfHmacJce("HMACSHA256", keySpec);
                }
                if (i == 4) {
                    return new com.google.crypto.tink.subtle.PrfHmacJce("HMACSHA384", keySpec);
                }
                if (i == 5) {
                    return new com.google.crypto.tink.subtle.PrfHmacJce("HMACSHA512", keySpec);
                }
                throw new java.security.GeneralSecurityException("unknown hash");
            }
        });
    }

    /* renamed from: com.google.crypto.tink.prf.HmacPrfKeyManager$3, reason: invalid class name */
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
        return "type.googleapis.com/google.crypto.tink.HmacPrfKey";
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
    public void validateKey(com.google.crypto.tink.proto.HmacPrfKey key) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.Validators.validateVersion(key.getVersion(), getVersion());
        if (key.getKeyValue().size() < 16) {
            throw new java.security.GeneralSecurityException("key too short");
        }
        validateParams(key.getParams());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.HmacPrfKey parseKey(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return com.google.crypto.tink.proto.HmacPrfKey.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void validateParams(com.google.crypto.tink.proto.HmacPrfParams params) throws java.security.GeneralSecurityException {
        if (params.getHash() != com.google.crypto.tink.proto.HashType.SHA1 && params.getHash() != com.google.crypto.tink.proto.HashType.SHA224 && params.getHash() != com.google.crypto.tink.proto.HashType.SHA256 && params.getHash() != com.google.crypto.tink.proto.HashType.SHA384 && params.getHash() != com.google.crypto.tink.proto.HashType.SHA512) {
            throw new java.security.GeneralSecurityException("unknown hash type");
        }
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.HmacPrfKeyFormat, com.google.crypto.tink.proto.HmacPrfKey> keyFactory() {
        return new com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.HmacPrfKeyFormat, com.google.crypto.tink.proto.HmacPrfKey>(com.google.crypto.tink.proto.HmacPrfKeyFormat.class) { // from class: com.google.crypto.tink.prf.HmacPrfKeyManager.2
            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public void validateKeyFormat(com.google.crypto.tink.proto.HmacPrfKeyFormat format) throws java.security.GeneralSecurityException {
                if (format.getKeySize() >= 16) {
                    com.google.crypto.tink.prf.HmacPrfKeyManager.validateParams(format.getParams());
                    return;
                }
                throw new java.security.GeneralSecurityException("key too short");
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.HmacPrfKeyFormat parseKeyFormat(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return com.google.crypto.tink.proto.HmacPrfKeyFormat.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.HmacPrfKey createKey(com.google.crypto.tink.proto.HmacPrfKeyFormat format) {
                return com.google.crypto.tink.proto.HmacPrfKey.newBuilder().setVersion(com.google.crypto.tink.prf.HmacPrfKeyManager.this.getVersion()).setParams(format.getParams()).setKeyValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(com.google.crypto.tink.subtle.Random.randBytes(format.getKeySize()))).build();
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.HmacPrfKey deriveKey(com.google.crypto.tink.proto.HmacPrfKeyFormat format, java.io.InputStream inputStream) throws java.security.GeneralSecurityException, java.io.IOException {
                com.google.crypto.tink.subtle.Validators.validateVersion(format.getVersion(), com.google.crypto.tink.prf.HmacPrfKeyManager.this.getVersion());
                byte[] pseudorandomness = new byte[format.getKeySize()];
                try {
                    int read = inputStream.read(pseudorandomness);
                    if (read != format.getKeySize()) {
                        throw new java.security.GeneralSecurityException("Not enough pseudorandomness given");
                    }
                    return com.google.crypto.tink.proto.HmacPrfKey.newBuilder().setVersion(com.google.crypto.tink.prf.HmacPrfKeyManager.this.getVersion()).setParams(format.getParams()).setKeyValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(pseudorandomness)).build();
                } catch (java.io.IOException e) {
                    throw new java.security.GeneralSecurityException("Reading pseudorandomness failed", e);
                }
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.HmacPrfKeyFormat>> keyFormats() throws java.security.GeneralSecurityException {
                java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.HmacPrfKeyFormat>> result = new java.util.HashMap<>();
                result.put("HMAC_SHA256_PRF", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.proto.HmacPrfKeyFormat.newBuilder().setParams(com.google.crypto.tink.proto.HmacPrfParams.newBuilder().setHash(com.google.crypto.tink.proto.HashType.SHA256).build()).setKeySize(32).build(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                result.put("HMAC_SHA512_PRF", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.proto.HmacPrfKeyFormat.newBuilder().setParams(com.google.crypto.tink.proto.HmacPrfParams.newBuilder().setHash(com.google.crypto.tink.proto.HashType.SHA512).build()).setKeySize(64).build(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                return java.util.Collections.unmodifiableMap(result);
            }
        };
    }

    public static void register(boolean newKeyAllowed) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerKeyManager(new com.google.crypto.tink.prf.HmacPrfKeyManager(), newKeyAllowed);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate hmacSha256Template() {
        return createTemplate(32, com.google.crypto.tink.proto.HashType.SHA256);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate hmacSha512Template() {
        return createTemplate(64, com.google.crypto.tink.proto.HashType.SHA512);
    }

    private static com.google.crypto.tink.KeyTemplate createTemplate(int keySize, com.google.crypto.tink.proto.HashType hashType) {
        com.google.crypto.tink.proto.HmacPrfParams params = com.google.crypto.tink.proto.HmacPrfParams.newBuilder().setHash(hashType).build();
        com.google.crypto.tink.proto.HmacPrfKeyFormat format = com.google.crypto.tink.proto.HmacPrfKeyFormat.newBuilder().setParams(params).setKeySize(keySize).build();
        return com.google.crypto.tink.KeyTemplate.create(new com.google.crypto.tink.prf.HmacPrfKeyManager().getKeyType(), format.toByteArray(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW);
    }
}
