package com.google.crypto.tink.signature;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class EcdsaSignKeyManager extends com.google.crypto.tink.PrivateKeyTypeManager<com.google.crypto.tink.proto.EcdsaPrivateKey, com.google.crypto.tink.proto.EcdsaPublicKey> {
    EcdsaSignKeyManager() {
        super(com.google.crypto.tink.proto.EcdsaPrivateKey.class, com.google.crypto.tink.proto.EcdsaPublicKey.class, new com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<com.google.crypto.tink.PublicKeySign, com.google.crypto.tink.proto.EcdsaPrivateKey>(com.google.crypto.tink.PublicKeySign.class) { // from class: com.google.crypto.tink.signature.EcdsaSignKeyManager.1
            @Override // com.google.crypto.tink.KeyTypeManager.PrimitiveFactory
            public com.google.crypto.tink.PublicKeySign getPrimitive(com.google.crypto.tink.proto.EcdsaPrivateKey key) throws java.security.GeneralSecurityException {
                java.security.interfaces.ECPrivateKey privateKey = com.google.crypto.tink.subtle.EllipticCurves.getEcPrivateKey(com.google.crypto.tink.signature.internal.SigUtil.toCurveType(key.getPublicKey().getParams().getCurve()), key.getKeyValue().toByteArray());
                java.security.interfaces.ECPublicKey publicKey = com.google.crypto.tink.subtle.EllipticCurves.getEcPublicKey(com.google.crypto.tink.signature.internal.SigUtil.toCurveType(key.getPublicKey().getParams().getCurve()), key.getPublicKey().getX().toByteArray(), key.getPublicKey().getY().toByteArray());
                com.google.crypto.tink.subtle.SelfKeyTestValidators.validateEcdsa(privateKey, publicKey, com.google.crypto.tink.signature.internal.SigUtil.toHashType(key.getPublicKey().getParams().getHashType()), com.google.crypto.tink.signature.internal.SigUtil.toEcdsaEncoding(key.getPublicKey().getParams().getEncoding()));
                return new com.google.crypto.tink.subtle.EcdsaSignJce(privateKey, com.google.crypto.tink.signature.internal.SigUtil.toHashType(key.getPublicKey().getParams().getHashType()), com.google.crypto.tink.signature.internal.SigUtil.toEcdsaEncoding(key.getPublicKey().getParams().getEncoding()));
            }
        });
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public java.lang.String getKeyType() {
        return "type.googleapis.com/google.crypto.tink.EcdsaPrivateKey";
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public int getVersion() {
        return 0;
    }

    @Override // com.google.crypto.tink.PrivateKeyTypeManager
    public com.google.crypto.tink.proto.EcdsaPublicKey getPublicKey(com.google.crypto.tink.proto.EcdsaPrivateKey key) throws java.security.GeneralSecurityException {
        return key.getPublicKey();
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.KeyData.KeyMaterialType keyMaterialType() {
        return com.google.crypto.tink.proto.KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE;
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.EcdsaPrivateKey parseKey(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return com.google.crypto.tink.proto.EcdsaPrivateKey.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public void validateKey(com.google.crypto.tink.proto.EcdsaPrivateKey privKey) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.Validators.validateVersion(privKey.getVersion(), getVersion());
        com.google.crypto.tink.signature.internal.SigUtil.validateEcdsaParams(privKey.getPublicKey().getParams());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.EcdsaKeyFormat, com.google.crypto.tink.proto.EcdsaPrivateKey> keyFactory() {
        return new com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.EcdsaKeyFormat, com.google.crypto.tink.proto.EcdsaPrivateKey>(com.google.crypto.tink.proto.EcdsaKeyFormat.class) { // from class: com.google.crypto.tink.signature.EcdsaSignKeyManager.2
            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public void validateKeyFormat(com.google.crypto.tink.proto.EcdsaKeyFormat format) throws java.security.GeneralSecurityException {
                com.google.crypto.tink.signature.internal.SigUtil.validateEcdsaParams(format.getParams());
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.EcdsaKeyFormat parseKeyFormat(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return com.google.crypto.tink.proto.EcdsaKeyFormat.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.EcdsaPrivateKey createKey(com.google.crypto.tink.proto.EcdsaKeyFormat format) throws java.security.GeneralSecurityException {
                com.google.crypto.tink.proto.EcdsaParams ecdsaParams = format.getParams();
                java.security.KeyPair keyPair = com.google.crypto.tink.subtle.EllipticCurves.generateKeyPair(com.google.crypto.tink.signature.internal.SigUtil.toCurveType(ecdsaParams.getCurve()));
                java.security.interfaces.ECPublicKey pubKey = (java.security.interfaces.ECPublicKey) keyPair.getPublic();
                java.security.interfaces.ECPrivateKey privKey = (java.security.interfaces.ECPrivateKey) keyPair.getPrivate();
                java.security.spec.ECPoint w = pubKey.getW();
                com.google.crypto.tink.proto.EcdsaPublicKey ecdsaPubKey = com.google.crypto.tink.proto.EcdsaPublicKey.newBuilder().setVersion(com.google.crypto.tink.signature.EcdsaSignKeyManager.this.getVersion()).setParams(ecdsaParams).setX(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(w.getAffineX().toByteArray())).setY(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(w.getAffineY().toByteArray())).build();
                return com.google.crypto.tink.proto.EcdsaPrivateKey.newBuilder().setVersion(com.google.crypto.tink.signature.EcdsaSignKeyManager.this.getVersion()).setPublicKey(ecdsaPubKey).setKeyValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(privKey.getS().toByteArray())).build();
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.EcdsaKeyFormat>> keyFormats() throws java.security.GeneralSecurityException {
                java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.EcdsaKeyFormat>> result = new java.util.HashMap<>();
                result.put("ECDSA_P256", com.google.crypto.tink.signature.EcdsaSignKeyManager.createKeyFormat(com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.proto.EllipticCurveType.NIST_P256, com.google.crypto.tink.proto.EcdsaSignatureEncoding.DER, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("ECDSA_P256_IEEE_P1363", com.google.crypto.tink.signature.EcdsaSignKeyManager.createKeyFormat(com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.proto.EllipticCurveType.NIST_P256, com.google.crypto.tink.proto.EcdsaSignatureEncoding.IEEE_P1363, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("ECDSA_P256_RAW", com.google.crypto.tink.signature.EcdsaSignKeyManager.createKeyFormat(com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.proto.EllipticCurveType.NIST_P256, com.google.crypto.tink.proto.EcdsaSignatureEncoding.IEEE_P1363, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                result.put("ECDSA_P256_IEEE_P1363_WITHOUT_PREFIX", com.google.crypto.tink.signature.EcdsaSignKeyManager.createKeyFormat(com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.proto.EllipticCurveType.NIST_P256, com.google.crypto.tink.proto.EcdsaSignatureEncoding.IEEE_P1363, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                result.put("ECDSA_P384", com.google.crypto.tink.signature.EcdsaSignKeyManager.createKeyFormat(com.google.crypto.tink.proto.HashType.SHA512, com.google.crypto.tink.proto.EllipticCurveType.NIST_P384, com.google.crypto.tink.proto.EcdsaSignatureEncoding.DER, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("ECDSA_P384_IEEE_P1363", com.google.crypto.tink.signature.EcdsaSignKeyManager.createKeyFormat(com.google.crypto.tink.proto.HashType.SHA512, com.google.crypto.tink.proto.EllipticCurveType.NIST_P384, com.google.crypto.tink.proto.EcdsaSignatureEncoding.IEEE_P1363, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("ECDSA_P521", com.google.crypto.tink.signature.EcdsaSignKeyManager.createKeyFormat(com.google.crypto.tink.proto.HashType.SHA512, com.google.crypto.tink.proto.EllipticCurveType.NIST_P521, com.google.crypto.tink.proto.EcdsaSignatureEncoding.DER, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("ECDSA_P521_IEEE_P1363", com.google.crypto.tink.signature.EcdsaSignKeyManager.createKeyFormat(com.google.crypto.tink.proto.HashType.SHA512, com.google.crypto.tink.proto.EllipticCurveType.NIST_P521, com.google.crypto.tink.proto.EcdsaSignatureEncoding.IEEE_P1363, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                return java.util.Collections.unmodifiableMap(result);
            }
        };
    }

    public static void registerPair(boolean newKeyAllowed) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerAsymmetricKeyManagers(new com.google.crypto.tink.signature.EcdsaSignKeyManager(), new com.google.crypto.tink.signature.EcdsaVerifyKeyManager(), newKeyAllowed);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate ecdsaP256Template() {
        return createKeyTemplate(com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.proto.EllipticCurveType.NIST_P256, com.google.crypto.tink.proto.EcdsaSignatureEncoding.DER, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate rawEcdsaP256Template() {
        return createKeyTemplate(com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.proto.EllipticCurveType.NIST_P256, com.google.crypto.tink.proto.EcdsaSignatureEncoding.IEEE_P1363, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW);
    }

    public static com.google.crypto.tink.KeyTemplate createKeyTemplate(com.google.crypto.tink.proto.HashType hashType, com.google.crypto.tink.proto.EllipticCurveType curve, com.google.crypto.tink.proto.EcdsaSignatureEncoding encoding, com.google.crypto.tink.KeyTemplate.OutputPrefixType prefixType) {
        com.google.crypto.tink.proto.EcdsaParams params = com.google.crypto.tink.proto.EcdsaParams.newBuilder().setHashType(hashType).setCurve(curve).setEncoding(encoding).build();
        com.google.crypto.tink.proto.EcdsaKeyFormat format = com.google.crypto.tink.proto.EcdsaKeyFormat.newBuilder().setParams(params).build();
        return com.google.crypto.tink.KeyTemplate.create(new com.google.crypto.tink.signature.EcdsaSignKeyManager().getKeyType(), format.toByteArray(), prefixType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.EcdsaKeyFormat> createKeyFormat(com.google.crypto.tink.proto.HashType hashType, com.google.crypto.tink.proto.EllipticCurveType curve, com.google.crypto.tink.proto.EcdsaSignatureEncoding encoding, com.google.crypto.tink.KeyTemplate.OutputPrefixType prefixType) {
        com.google.crypto.tink.proto.EcdsaParams params = com.google.crypto.tink.proto.EcdsaParams.newBuilder().setHashType(hashType).setCurve(curve).setEncoding(encoding).build();
        com.google.crypto.tink.proto.EcdsaKeyFormat format = com.google.crypto.tink.proto.EcdsaKeyFormat.newBuilder().setParams(params).build();
        return new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(format, prefixType);
    }
}
