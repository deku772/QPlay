package com.google.crypto.tink.signature;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class RsaSsaPkcs1SignKeyManager extends com.google.crypto.tink.PrivateKeyTypeManager<com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey, com.google.crypto.tink.proto.RsaSsaPkcs1PublicKey> {
    RsaSsaPkcs1SignKeyManager() {
        super(com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.class, com.google.crypto.tink.proto.RsaSsaPkcs1PublicKey.class, new com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<com.google.crypto.tink.PublicKeySign, com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey>(com.google.crypto.tink.PublicKeySign.class) { // from class: com.google.crypto.tink.signature.RsaSsaPkcs1SignKeyManager.1
            @Override // com.google.crypto.tink.KeyTypeManager.PrimitiveFactory
            public com.google.crypto.tink.PublicKeySign getPrimitive(com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey keyProto) throws java.security.GeneralSecurityException {
                java.security.KeyFactory kf = com.google.crypto.tink.subtle.EngineFactory.KEY_FACTORY.getInstance("RSA");
                java.security.interfaces.RSAPrivateCrtKey privateKey = (java.security.interfaces.RSAPrivateCrtKey) kf.generatePrivate(new java.security.spec.RSAPrivateCrtKeySpec(new java.math.BigInteger(1, keyProto.getPublicKey().getN().toByteArray()), new java.math.BigInteger(1, keyProto.getPublicKey().getE().toByteArray()), new java.math.BigInteger(1, keyProto.getD().toByteArray()), new java.math.BigInteger(1, keyProto.getP().toByteArray()), new java.math.BigInteger(1, keyProto.getQ().toByteArray()), new java.math.BigInteger(1, keyProto.getDp().toByteArray()), new java.math.BigInteger(1, keyProto.getDq().toByteArray()), new java.math.BigInteger(1, keyProto.getCrt().toByteArray())));
                com.google.crypto.tink.proto.RsaSsaPkcs1Params params = keyProto.getPublicKey().getParams();
                java.security.interfaces.RSAPublicKey publicKey = (java.security.interfaces.RSAPublicKey) kf.generatePublic(new java.security.spec.RSAPublicKeySpec(new java.math.BigInteger(1, keyProto.getPublicKey().getN().toByteArray()), new java.math.BigInteger(1, keyProto.getPublicKey().getE().toByteArray())));
                com.google.crypto.tink.subtle.SelfKeyTestValidators.validateRsaSsaPkcs1(privateKey, publicKey, com.google.crypto.tink.signature.internal.SigUtil.toHashType(params.getHashType()));
                return new com.google.crypto.tink.subtle.RsaSsaPkcs1SignJce(privateKey, com.google.crypto.tink.signature.internal.SigUtil.toHashType(params.getHashType()));
            }
        });
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public java.lang.String getKeyType() {
        return "type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey";
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public int getVersion() {
        return 0;
    }

    @Override // com.google.crypto.tink.PrivateKeyTypeManager
    public com.google.crypto.tink.proto.RsaSsaPkcs1PublicKey getPublicKey(com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey privKeyProto) throws java.security.GeneralSecurityException {
        return privKeyProto.getPublicKey();
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.KeyData.KeyMaterialType keyMaterialType() {
        return com.google.crypto.tink.proto.KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE;
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey parseKey(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public void validateKey(com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey privKey) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.Validators.validateVersion(privKey.getVersion(), getVersion());
        com.google.crypto.tink.subtle.Validators.validateRsaModulusSize(new java.math.BigInteger(1, privKey.getPublicKey().getN().toByteArray()).bitLength());
        com.google.crypto.tink.subtle.Validators.validateRsaPublicExponent(new java.math.BigInteger(1, privKey.getPublicKey().getE().toByteArray()));
        com.google.crypto.tink.signature.internal.SigUtil.validateRsaSsaPkcs1Params(privKey.getPublicKey().getParams());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.RsaSsaPkcs1KeyFormat, com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey> keyFactory() {
        return new com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.RsaSsaPkcs1KeyFormat, com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey>(com.google.crypto.tink.proto.RsaSsaPkcs1KeyFormat.class) { // from class: com.google.crypto.tink.signature.RsaSsaPkcs1SignKeyManager.2
            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public void validateKeyFormat(com.google.crypto.tink.proto.RsaSsaPkcs1KeyFormat keyFormat) throws java.security.GeneralSecurityException {
                com.google.crypto.tink.signature.internal.SigUtil.validateRsaSsaPkcs1Params(keyFormat.getParams());
                com.google.crypto.tink.subtle.Validators.validateRsaModulusSize(keyFormat.getModulusSizeInBits());
                com.google.crypto.tink.subtle.Validators.validateRsaPublicExponent(new java.math.BigInteger(1, keyFormat.getPublicExponent().toByteArray()));
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.RsaSsaPkcs1KeyFormat parseKeyFormat(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return com.google.crypto.tink.proto.RsaSsaPkcs1KeyFormat.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey createKey(com.google.crypto.tink.proto.RsaSsaPkcs1KeyFormat format) throws java.security.GeneralSecurityException {
                com.google.crypto.tink.proto.RsaSsaPkcs1Params params = format.getParams();
                java.security.KeyPairGenerator keyGen = com.google.crypto.tink.subtle.EngineFactory.KEY_PAIR_GENERATOR.getInstance("RSA");
                java.security.spec.RSAKeyGenParameterSpec spec = new java.security.spec.RSAKeyGenParameterSpec(format.getModulusSizeInBits(), new java.math.BigInteger(1, format.getPublicExponent().toByteArray()));
                keyGen.initialize(spec);
                java.security.KeyPair keyPair = keyGen.generateKeyPair();
                java.security.interfaces.RSAPublicKey pubKey = (java.security.interfaces.RSAPublicKey) keyPair.getPublic();
                java.security.interfaces.RSAPrivateCrtKey privKey = (java.security.interfaces.RSAPrivateCrtKey) keyPair.getPrivate();
                com.google.crypto.tink.proto.RsaSsaPkcs1PublicKey pkcs1PubKey = com.google.crypto.tink.proto.RsaSsaPkcs1PublicKey.newBuilder().setVersion(com.google.crypto.tink.signature.RsaSsaPkcs1SignKeyManager.this.getVersion()).setParams(params).setE(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(pubKey.getPublicExponent().toByteArray())).setN(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(pubKey.getModulus().toByteArray())).build();
                return com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.newBuilder().setVersion(com.google.crypto.tink.signature.RsaSsaPkcs1SignKeyManager.this.getVersion()).setPublicKey(pkcs1PubKey).setD(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(privKey.getPrivateExponent().toByteArray())).setP(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(privKey.getPrimeP().toByteArray())).setQ(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(privKey.getPrimeQ().toByteArray())).setDp(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(privKey.getPrimeExponentP().toByteArray())).setDq(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(privKey.getPrimeExponentQ().toByteArray())).setCrt(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(privKey.getCrtCoefficient().toByteArray())).build();
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.RsaSsaPkcs1KeyFormat>> keyFormats() throws java.security.GeneralSecurityException {
                java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.RsaSsaPkcs1KeyFormat>> result = new java.util.HashMap<>();
                result.put("RSA_SSA_PKCS1_3072_SHA256_F4", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.signature.RsaSsaPkcs1SignKeyManager.createKeyFormat(com.google.crypto.tink.proto.HashType.SHA256, 3072, java.security.spec.RSAKeyGenParameterSpec.F4), com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("RSA_SSA_PKCS1_3072_SHA256_F4_RAW", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.signature.RsaSsaPkcs1SignKeyManager.createKeyFormat(com.google.crypto.tink.proto.HashType.SHA256, 3072, java.security.spec.RSAKeyGenParameterSpec.F4), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                result.put("RSA_SSA_PKCS1_3072_SHA256_F4_WITHOUT_PREFIX", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.signature.RsaSsaPkcs1SignKeyManager.createKeyFormat(com.google.crypto.tink.proto.HashType.SHA256, 3072, java.security.spec.RSAKeyGenParameterSpec.F4), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                result.put("RSA_SSA_PKCS1_4096_SHA512_F4", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.signature.RsaSsaPkcs1SignKeyManager.createKeyFormat(com.google.crypto.tink.proto.HashType.SHA512, 4096, java.security.spec.RSAKeyGenParameterSpec.F4), com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("RSA_SSA_PKCS1_4096_SHA512_F4_RAW", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.signature.RsaSsaPkcs1SignKeyManager.createKeyFormat(com.google.crypto.tink.proto.HashType.SHA512, 4096, java.security.spec.RSAKeyGenParameterSpec.F4), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                return java.util.Collections.unmodifiableMap(result);
            }
        };
    }

    public static void registerPair(boolean newKeyAllowed) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerAsymmetricKeyManagers(new com.google.crypto.tink.signature.RsaSsaPkcs1SignKeyManager(), new com.google.crypto.tink.signature.RsaSsaPkcs1VerifyKeyManager(), newKeyAllowed);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate rsa3072SsaPkcs1Sha256F4Template() {
        return createKeyTemplate(com.google.crypto.tink.proto.HashType.SHA256, 3072, java.security.spec.RSAKeyGenParameterSpec.F4, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate rawRsa3072SsaPkcs1Sha256F4Template() {
        return createKeyTemplate(com.google.crypto.tink.proto.HashType.SHA256, 3072, java.security.spec.RSAKeyGenParameterSpec.F4, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate rsa4096SsaPkcs1Sha512F4Template() {
        return createKeyTemplate(com.google.crypto.tink.proto.HashType.SHA512, 4096, java.security.spec.RSAKeyGenParameterSpec.F4, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate rawRsa4096SsaPkcs1Sha512F4Template() {
        return createKeyTemplate(com.google.crypto.tink.proto.HashType.SHA512, 4096, java.security.spec.RSAKeyGenParameterSpec.F4, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW);
    }

    private static com.google.crypto.tink.KeyTemplate createKeyTemplate(com.google.crypto.tink.proto.HashType hashType, int modulusSize, java.math.BigInteger publicExponent, com.google.crypto.tink.KeyTemplate.OutputPrefixType prefixType) {
        com.google.crypto.tink.proto.RsaSsaPkcs1KeyFormat format = createKeyFormat(hashType, modulusSize, publicExponent);
        return com.google.crypto.tink.KeyTemplate.create(new com.google.crypto.tink.signature.RsaSsaPkcs1SignKeyManager().getKeyType(), format.toByteArray(), prefixType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.proto.RsaSsaPkcs1KeyFormat createKeyFormat(com.google.crypto.tink.proto.HashType hashType, int modulusSize, java.math.BigInteger publicExponent) {
        com.google.crypto.tink.proto.RsaSsaPkcs1Params params = com.google.crypto.tink.proto.RsaSsaPkcs1Params.newBuilder().setHashType(hashType).build();
        return com.google.crypto.tink.proto.RsaSsaPkcs1KeyFormat.newBuilder().setParams(params).setModulusSizeInBits(modulusSize).setPublicExponent(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(publicExponent.toByteArray())).build();
    }
}
