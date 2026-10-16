package com.google.crypto.tink.hybrid;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class EciesAeadHkdfPrivateKeyManager extends com.google.crypto.tink.PrivateKeyTypeManager<com.google.crypto.tink.proto.EciesAeadHkdfPrivateKey, com.google.crypto.tink.proto.EciesAeadHkdfPublicKey> {
    private static final byte[] EMPTY_SALT = new byte[0];

    EciesAeadHkdfPrivateKeyManager() {
        super(com.google.crypto.tink.proto.EciesAeadHkdfPrivateKey.class, com.google.crypto.tink.proto.EciesAeadHkdfPublicKey.class, new com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<com.google.crypto.tink.HybridDecrypt, com.google.crypto.tink.proto.EciesAeadHkdfPrivateKey>(com.google.crypto.tink.HybridDecrypt.class) { // from class: com.google.crypto.tink.hybrid.EciesAeadHkdfPrivateKeyManager.1
            @Override // com.google.crypto.tink.KeyTypeManager.PrimitiveFactory
            public com.google.crypto.tink.HybridDecrypt getPrimitive(com.google.crypto.tink.proto.EciesAeadHkdfPrivateKey recipientKeyProto) throws java.security.GeneralSecurityException {
                com.google.crypto.tink.proto.EciesAeadHkdfParams eciesParams = recipientKeyProto.getPublicKey().getParams();
                com.google.crypto.tink.proto.EciesHkdfKemParams kemParams = eciesParams.getKemParams();
                java.security.interfaces.ECPrivateKey recipientPrivateKey = com.google.crypto.tink.subtle.EllipticCurves.getEcPrivateKey(com.google.crypto.tink.hybrid.HybridUtil.toCurveType(kemParams.getCurveType()), recipientKeyProto.getKeyValue().toByteArray());
                com.google.crypto.tink.subtle.EciesAeadHkdfDemHelper demHelper = new com.google.crypto.tink.hybrid.RegistryEciesAeadHkdfDemHelper(eciesParams.getDemParams().getAeadDem());
                return new com.google.crypto.tink.subtle.EciesAeadHkdfHybridDecrypt(recipientPrivateKey, kemParams.getHkdfSalt().toByteArray(), com.google.crypto.tink.hybrid.HybridUtil.toHmacAlgo(kemParams.getHkdfHashType()), com.google.crypto.tink.hybrid.HybridUtil.toPointFormatType(eciesParams.getEcPointFormat()), demHelper);
            }
        });
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public java.lang.String getKeyType() {
        return "type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey";
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public int getVersion() {
        return 0;
    }

    @Override // com.google.crypto.tink.PrivateKeyTypeManager
    public com.google.crypto.tink.proto.EciesAeadHkdfPublicKey getPublicKey(com.google.crypto.tink.proto.EciesAeadHkdfPrivateKey key) throws java.security.GeneralSecurityException {
        return key.getPublicKey();
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.KeyData.KeyMaterialType keyMaterialType() {
        return com.google.crypto.tink.proto.KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE;
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.EciesAeadHkdfPrivateKey parseKey(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return com.google.crypto.tink.proto.EciesAeadHkdfPrivateKey.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public void validateKey(com.google.crypto.tink.proto.EciesAeadHkdfPrivateKey keyProto) throws java.security.GeneralSecurityException {
        if (keyProto.getKeyValue().isEmpty()) {
            throw new java.security.GeneralSecurityException("invalid ECIES private key");
        }
        com.google.crypto.tink.subtle.Validators.validateVersion(keyProto.getVersion(), getVersion());
        com.google.crypto.tink.hybrid.HybridUtil.validate(keyProto.getPublicKey().getParams());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.EciesAeadHkdfKeyFormat, com.google.crypto.tink.proto.EciesAeadHkdfPrivateKey> keyFactory() {
        return new com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.EciesAeadHkdfKeyFormat, com.google.crypto.tink.proto.EciesAeadHkdfPrivateKey>(com.google.crypto.tink.proto.EciesAeadHkdfKeyFormat.class) { // from class: com.google.crypto.tink.hybrid.EciesAeadHkdfPrivateKeyManager.2
            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public void validateKeyFormat(com.google.crypto.tink.proto.EciesAeadHkdfKeyFormat eciesKeyFormat) throws java.security.GeneralSecurityException {
                com.google.crypto.tink.hybrid.HybridUtil.validate(eciesKeyFormat.getParams());
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.EciesAeadHkdfKeyFormat parseKeyFormat(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return com.google.crypto.tink.proto.EciesAeadHkdfKeyFormat.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.EciesAeadHkdfPrivateKey createKey(com.google.crypto.tink.proto.EciesAeadHkdfKeyFormat eciesKeyFormat) throws java.security.GeneralSecurityException {
                com.google.crypto.tink.proto.EciesHkdfKemParams kemParams = eciesKeyFormat.getParams().getKemParams();
                java.security.KeyPair keyPair = com.google.crypto.tink.subtle.EllipticCurves.generateKeyPair(com.google.crypto.tink.hybrid.HybridUtil.toCurveType(kemParams.getCurveType()));
                java.security.interfaces.ECPublicKey pubKey = (java.security.interfaces.ECPublicKey) keyPair.getPublic();
                java.security.interfaces.ECPrivateKey privKey = (java.security.interfaces.ECPrivateKey) keyPair.getPrivate();
                java.security.spec.ECPoint w = pubKey.getW();
                com.google.crypto.tink.proto.EciesAeadHkdfPublicKey eciesPublicKey = com.google.crypto.tink.proto.EciesAeadHkdfPublicKey.newBuilder().setVersion(com.google.crypto.tink.hybrid.EciesAeadHkdfPrivateKeyManager.this.getVersion()).setParams(eciesKeyFormat.getParams()).setX(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(w.getAffineX().toByteArray())).setY(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(w.getAffineY().toByteArray())).build();
                return com.google.crypto.tink.proto.EciesAeadHkdfPrivateKey.newBuilder().setVersion(com.google.crypto.tink.hybrid.EciesAeadHkdfPrivateKeyManager.this.getVersion()).setPublicKey(eciesPublicKey).setKeyValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(privKey.getS().toByteArray())).build();
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.EciesAeadHkdfKeyFormat>> keyFormats() throws java.security.GeneralSecurityException {
                java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.EciesAeadHkdfKeyFormat>> result = new java.util.HashMap<>();
                result.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_GCM", com.google.crypto.tink.hybrid.EciesAeadHkdfPrivateKeyManager.createKeyFormat(com.google.crypto.tink.proto.EllipticCurveType.NIST_P256, com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.proto.EcPointFormat.UNCOMPRESSED, com.google.crypto.tink.KeyTemplates.get("AES128_GCM"), com.google.crypto.tink.hybrid.EciesAeadHkdfPrivateKeyManager.EMPTY_SALT, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_GCM_RAW", com.google.crypto.tink.hybrid.EciesAeadHkdfPrivateKeyManager.createKeyFormat(com.google.crypto.tink.proto.EllipticCurveType.NIST_P256, com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.proto.EcPointFormat.UNCOMPRESSED, com.google.crypto.tink.KeyTemplates.get("AES128_GCM"), com.google.crypto.tink.hybrid.EciesAeadHkdfPrivateKeyManager.EMPTY_SALT, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                result.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_GCM", com.google.crypto.tink.hybrid.EciesAeadHkdfPrivateKeyManager.createKeyFormat(com.google.crypto.tink.proto.EllipticCurveType.NIST_P256, com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.proto.EcPointFormat.COMPRESSED, com.google.crypto.tink.KeyTemplates.get("AES128_GCM"), com.google.crypto.tink.hybrid.EciesAeadHkdfPrivateKeyManager.EMPTY_SALT, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_GCM_RAW", com.google.crypto.tink.hybrid.EciesAeadHkdfPrivateKeyManager.createKeyFormat(com.google.crypto.tink.proto.EllipticCurveType.NIST_P256, com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.proto.EcPointFormat.COMPRESSED, com.google.crypto.tink.KeyTemplates.get("AES128_GCM"), com.google.crypto.tink.hybrid.EciesAeadHkdfPrivateKeyManager.EMPTY_SALT, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                result.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_GCM_COMPRESSED_WITHOUT_PREFIX", com.google.crypto.tink.hybrid.EciesAeadHkdfPrivateKeyManager.createKeyFormat(com.google.crypto.tink.proto.EllipticCurveType.NIST_P256, com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.proto.EcPointFormat.COMPRESSED, com.google.crypto.tink.KeyTemplates.get("AES128_GCM"), com.google.crypto.tink.hybrid.EciesAeadHkdfPrivateKeyManager.EMPTY_SALT, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                result.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256", com.google.crypto.tink.hybrid.EciesAeadHkdfPrivateKeyManager.createKeyFormat(com.google.crypto.tink.proto.EllipticCurveType.NIST_P256, com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.proto.EcPointFormat.UNCOMPRESSED, com.google.crypto.tink.KeyTemplates.get("AES128_CTR_HMAC_SHA256"), com.google.crypto.tink.hybrid.EciesAeadHkdfPrivateKeyManager.EMPTY_SALT, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("ECIES_P256_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256_RAW", com.google.crypto.tink.hybrid.EciesAeadHkdfPrivateKeyManager.createKeyFormat(com.google.crypto.tink.proto.EllipticCurveType.NIST_P256, com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.proto.EcPointFormat.UNCOMPRESSED, com.google.crypto.tink.KeyTemplates.get("AES128_CTR_HMAC_SHA256"), com.google.crypto.tink.hybrid.EciesAeadHkdfPrivateKeyManager.EMPTY_SALT, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                result.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256", com.google.crypto.tink.hybrid.EciesAeadHkdfPrivateKeyManager.createKeyFormat(com.google.crypto.tink.proto.EllipticCurveType.NIST_P256, com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.proto.EcPointFormat.COMPRESSED, com.google.crypto.tink.KeyTemplates.get("AES128_CTR_HMAC_SHA256"), com.google.crypto.tink.hybrid.EciesAeadHkdfPrivateKeyManager.EMPTY_SALT, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("ECIES_P256_COMPRESSED_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256_RAW", com.google.crypto.tink.hybrid.EciesAeadHkdfPrivateKeyManager.createKeyFormat(com.google.crypto.tink.proto.EllipticCurveType.NIST_P256, com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.proto.EcPointFormat.COMPRESSED, com.google.crypto.tink.KeyTemplates.get("AES128_CTR_HMAC_SHA256"), com.google.crypto.tink.hybrid.EciesAeadHkdfPrivateKeyManager.EMPTY_SALT, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                return java.util.Collections.unmodifiableMap(result);
            }
        };
    }

    public static void registerPair(boolean newKeyAllowed) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerAsymmetricKeyManagers(new com.google.crypto.tink.hybrid.EciesAeadHkdfPrivateKeyManager(), new com.google.crypto.tink.hybrid.EciesAeadHkdfPublicKeyManager(), newKeyAllowed);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate eciesP256HkdfHmacSha256Aes128GcmTemplate() {
        return createKeyTemplate(com.google.crypto.tink.proto.EllipticCurveType.NIST_P256, com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.proto.EcPointFormat.UNCOMPRESSED, com.google.crypto.tink.aead.AesGcmKeyManager.aes128GcmTemplate(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK, EMPTY_SALT);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate rawEciesP256HkdfHmacSha256Aes128GcmCompressedTemplate() {
        return createKeyTemplate(com.google.crypto.tink.proto.EllipticCurveType.NIST_P256, com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.proto.EcPointFormat.COMPRESSED, com.google.crypto.tink.aead.AesGcmKeyManager.aes128GcmTemplate(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW, EMPTY_SALT);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate eciesP256HkdfHmacSha256Aes128CtrHmacSha256Template() {
        return createKeyTemplate(com.google.crypto.tink.proto.EllipticCurveType.NIST_P256, com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.proto.EcPointFormat.UNCOMPRESSED, com.google.crypto.tink.aead.AesCtrHmacAeadKeyManager.aes128CtrHmacSha256Template(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK, EMPTY_SALT);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate rawEciesP256HkdfHmacSha256Aes128CtrHmacSha256CompressedTemplate() {
        return createKeyTemplate(com.google.crypto.tink.proto.EllipticCurveType.NIST_P256, com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.proto.EcPointFormat.COMPRESSED, com.google.crypto.tink.aead.AesCtrHmacAeadKeyManager.aes128CtrHmacSha256Template(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW, EMPTY_SALT);
    }

    private static com.google.crypto.tink.KeyTemplate createKeyTemplate(com.google.crypto.tink.proto.EllipticCurveType curve, com.google.crypto.tink.proto.HashType hashType, com.google.crypto.tink.proto.EcPointFormat ecPointFormat, com.google.crypto.tink.KeyTemplate demKeyTemplate, com.google.crypto.tink.KeyTemplate.OutputPrefixType outputPrefixType, byte[] salt) {
        com.google.crypto.tink.proto.EciesAeadHkdfKeyFormat format = com.google.crypto.tink.proto.EciesAeadHkdfKeyFormat.newBuilder().setParams(createParams(curve, hashType, ecPointFormat, demKeyTemplate, salt)).build();
        return com.google.crypto.tink.KeyTemplate.create(new com.google.crypto.tink.hybrid.EciesAeadHkdfPrivateKeyManager().getKeyType(), format.toByteArray(), outputPrefixType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.EciesAeadHkdfKeyFormat> createKeyFormat(com.google.crypto.tink.proto.EllipticCurveType curve, com.google.crypto.tink.proto.HashType hashType, com.google.crypto.tink.proto.EcPointFormat ecPointFormat, com.google.crypto.tink.KeyTemplate demKeyTemplate, byte[] salt, com.google.crypto.tink.KeyTemplate.OutputPrefixType prefixType) {
        return new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.proto.EciesAeadHkdfKeyFormat.newBuilder().setParams(createParams(curve, hashType, ecPointFormat, demKeyTemplate, salt)).build(), prefixType);
    }

    static com.google.crypto.tink.proto.EciesAeadHkdfParams createParams(com.google.crypto.tink.proto.EllipticCurveType curve, com.google.crypto.tink.proto.HashType hashType, com.google.crypto.tink.proto.EcPointFormat ecPointFormat, com.google.crypto.tink.KeyTemplate demKeyTemplate, byte[] salt) {
        com.google.crypto.tink.proto.EciesHkdfKemParams kemParams = com.google.crypto.tink.proto.EciesHkdfKemParams.newBuilder().setCurveType(curve).setHkdfHashType(hashType).setHkdfSalt(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(salt)).build();
        com.google.crypto.tink.proto.KeyTemplate protoKt = com.google.crypto.tink.proto.KeyTemplate.newBuilder().setTypeUrl(demKeyTemplate.getTypeUrl()).setValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(demKeyTemplate.getValue())).setOutputPrefixType(toProto(demKeyTemplate.getOutputPrefixType())).build();
        com.google.crypto.tink.proto.EciesAeadDemParams demParams = com.google.crypto.tink.proto.EciesAeadDemParams.newBuilder().setAeadDem(protoKt).build();
        return com.google.crypto.tink.proto.EciesAeadHkdfParams.newBuilder().setKemParams(kemParams).setDemParams(demParams).setEcPointFormat(ecPointFormat).build();
    }

    /* renamed from: com.google.crypto.tink.hybrid.EciesAeadHkdfPrivateKeyManager$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$google$crypto$tink$KeyTemplate$OutputPrefixType;

        static {
            int[] iArr = new int[com.google.crypto.tink.KeyTemplate.OutputPrefixType.values().length];
            $SwitchMap$com$google$crypto$tink$KeyTemplate$OutputPrefixType = iArr;
            try {
                iArr[com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$KeyTemplate$OutputPrefixType[com.google.crypto.tink.KeyTemplate.OutputPrefixType.LEGACY.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$KeyTemplate$OutputPrefixType[com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$KeyTemplate$OutputPrefixType[com.google.crypto.tink.KeyTemplate.OutputPrefixType.CRUNCHY.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError e4) {
            }
        }
    }

    private static com.google.crypto.tink.proto.OutputPrefixType toProto(com.google.crypto.tink.KeyTemplate.OutputPrefixType outputPrefixType) {
        int i = com.google.crypto.tink.hybrid.EciesAeadHkdfPrivateKeyManager.AnonymousClass3.$SwitchMap$com$google$crypto$tink$KeyTemplate$OutputPrefixType[outputPrefixType.ordinal()];
        if (i == 1) {
            return com.google.crypto.tink.proto.OutputPrefixType.TINK;
        }
        if (i == 2) {
            return com.google.crypto.tink.proto.OutputPrefixType.LEGACY;
        }
        if (i == 3) {
            return com.google.crypto.tink.proto.OutputPrefixType.RAW;
        }
        if (i == 4) {
            return com.google.crypto.tink.proto.OutputPrefixType.CRUNCHY;
        }
        throw new java.lang.IllegalArgumentException("Unknown output prefix type");
    }
}
