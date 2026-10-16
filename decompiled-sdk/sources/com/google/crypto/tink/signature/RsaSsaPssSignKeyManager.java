package com.google.crypto.tink.signature;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class RsaSsaPssSignKeyManager extends com.google.crypto.tink.PrivateKeyTypeManager<com.google.crypto.tink.proto.RsaSsaPssPrivateKey, com.google.crypto.tink.proto.RsaSsaPssPublicKey> {
    RsaSsaPssSignKeyManager() {
        super(com.google.crypto.tink.proto.RsaSsaPssPrivateKey.class, com.google.crypto.tink.proto.RsaSsaPssPublicKey.class, new com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<com.google.crypto.tink.PublicKeySign, com.google.crypto.tink.proto.RsaSsaPssPrivateKey>(com.google.crypto.tink.PublicKeySign.class) { // from class: com.google.crypto.tink.signature.RsaSsaPssSignKeyManager.1
            @Override // com.google.crypto.tink.KeyTypeManager.PrimitiveFactory
            public com.google.crypto.tink.PublicKeySign getPrimitive(com.google.crypto.tink.proto.RsaSsaPssPrivateKey keyProto) throws java.security.GeneralSecurityException {
                java.security.KeyFactory kf = com.google.crypto.tink.subtle.EngineFactory.KEY_FACTORY.getInstance("RSA");
                java.security.interfaces.RSAPrivateCrtKey privateKey = (java.security.interfaces.RSAPrivateCrtKey) kf.generatePrivate(new java.security.spec.RSAPrivateCrtKeySpec(new java.math.BigInteger(1, keyProto.getPublicKey().getN().toByteArray()), new java.math.BigInteger(1, keyProto.getPublicKey().getE().toByteArray()), new java.math.BigInteger(1, keyProto.getD().toByteArray()), new java.math.BigInteger(1, keyProto.getP().toByteArray()), new java.math.BigInteger(1, keyProto.getQ().toByteArray()), new java.math.BigInteger(1, keyProto.getDp().toByteArray()), new java.math.BigInteger(1, keyProto.getDq().toByteArray()), new java.math.BigInteger(1, keyProto.getCrt().toByteArray())));
                com.google.crypto.tink.proto.RsaSsaPssParams params = keyProto.getPublicKey().getParams();
                java.security.interfaces.RSAPublicKey publicKey = (java.security.interfaces.RSAPublicKey) kf.generatePublic(new java.security.spec.RSAPublicKeySpec(new java.math.BigInteger(1, keyProto.getPublicKey().getN().toByteArray()), new java.math.BigInteger(1, keyProto.getPublicKey().getE().toByteArray())));
                com.google.crypto.tink.subtle.SelfKeyTestValidators.validateRsaSsaPss(privateKey, publicKey, com.google.crypto.tink.signature.internal.SigUtil.toHashType(params.getSigHash()), com.google.crypto.tink.signature.internal.SigUtil.toHashType(params.getMgf1Hash()), params.getSaltLength());
                return new com.google.crypto.tink.subtle.RsaSsaPssSignJce(privateKey, com.google.crypto.tink.signature.internal.SigUtil.toHashType(params.getSigHash()), com.google.crypto.tink.signature.internal.SigUtil.toHashType(params.getMgf1Hash()), params.getSaltLength());
            }
        });
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public java.lang.String getKeyType() {
        return "type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey";
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public int getVersion() {
        return 0;
    }

    @Override // com.google.crypto.tink.PrivateKeyTypeManager
    public com.google.crypto.tink.proto.RsaSsaPssPublicKey getPublicKey(com.google.crypto.tink.proto.RsaSsaPssPrivateKey privKeyProto) throws java.security.GeneralSecurityException {
        return privKeyProto.getPublicKey();
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.KeyData.KeyMaterialType keyMaterialType() {
        return com.google.crypto.tink.proto.KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE;
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.RsaSsaPssPrivateKey parseKey(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return com.google.crypto.tink.proto.RsaSsaPssPrivateKey.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public void validateKey(com.google.crypto.tink.proto.RsaSsaPssPrivateKey keyProto) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.Validators.validateVersion(keyProto.getVersion(), getVersion());
        com.google.crypto.tink.subtle.Validators.validateRsaModulusSize(new java.math.BigInteger(1, keyProto.getPublicKey().getN().toByteArray()).bitLength());
        com.google.crypto.tink.subtle.Validators.validateRsaPublicExponent(new java.math.BigInteger(1, keyProto.getPublicKey().getE().toByteArray()));
        com.google.crypto.tink.signature.internal.SigUtil.validateRsaSsaPssParams(keyProto.getPublicKey().getParams());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.RsaSsaPssKeyFormat, com.google.crypto.tink.proto.RsaSsaPssPrivateKey> keyFactory() {
        return new com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.RsaSsaPssKeyFormat, com.google.crypto.tink.proto.RsaSsaPssPrivateKey>(com.google.crypto.tink.proto.RsaSsaPssKeyFormat.class) { // from class: com.google.crypto.tink.signature.RsaSsaPssSignKeyManager.2
            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public void validateKeyFormat(com.google.crypto.tink.proto.RsaSsaPssKeyFormat format) throws java.security.GeneralSecurityException {
                com.google.crypto.tink.signature.internal.SigUtil.validateRsaSsaPssParams(format.getParams());
                com.google.crypto.tink.subtle.Validators.validateRsaModulusSize(format.getModulusSizeInBits());
                com.google.crypto.tink.subtle.Validators.validateRsaPublicExponent(new java.math.BigInteger(1, format.getPublicExponent().toByteArray()));
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.RsaSsaPssKeyFormat parseKeyFormat(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return com.google.crypto.tink.proto.RsaSsaPssKeyFormat.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.RsaSsaPssPrivateKey createKey(com.google.crypto.tink.proto.RsaSsaPssKeyFormat format) throws java.security.GeneralSecurityException {
                com.google.crypto.tink.proto.RsaSsaPssParams params = format.getParams();
                com.google.crypto.tink.subtle.Validators.validateRsaModulusSize(format.getModulusSizeInBits());
                com.google.crypto.tink.subtle.Validators.validateSignatureHash(com.google.crypto.tink.signature.internal.SigUtil.toHashType(params.getSigHash()));
                java.security.KeyPairGenerator keyGen = com.google.crypto.tink.subtle.EngineFactory.KEY_PAIR_GENERATOR.getInstance("RSA");
                java.security.spec.RSAKeyGenParameterSpec spec = new java.security.spec.RSAKeyGenParameterSpec(format.getModulusSizeInBits(), new java.math.BigInteger(1, format.getPublicExponent().toByteArray()));
                keyGen.initialize(spec);
                java.security.KeyPair keyPair = keyGen.generateKeyPair();
                java.security.interfaces.RSAPublicKey pubKey = (java.security.interfaces.RSAPublicKey) keyPair.getPublic();
                java.security.interfaces.RSAPrivateCrtKey privKey = (java.security.interfaces.RSAPrivateCrtKey) keyPair.getPrivate();
                com.google.crypto.tink.proto.RsaSsaPssPublicKey pssPubKey = com.google.crypto.tink.proto.RsaSsaPssPublicKey.newBuilder().setVersion(com.google.crypto.tink.signature.RsaSsaPssSignKeyManager.this.getVersion()).setParams(params).setE(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(pubKey.getPublicExponent().toByteArray())).setN(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(pubKey.getModulus().toByteArray())).build();
                return com.google.crypto.tink.proto.RsaSsaPssPrivateKey.newBuilder().setVersion(com.google.crypto.tink.signature.RsaSsaPssSignKeyManager.this.getVersion()).setPublicKey(pssPubKey).setD(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(privKey.getPrivateExponent().toByteArray())).setP(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(privKey.getPrimeP().toByteArray())).setQ(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(privKey.getPrimeQ().toByteArray())).setDp(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(privKey.getPrimeExponentP().toByteArray())).setDq(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(privKey.getPrimeExponentQ().toByteArray())).setCrt(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(privKey.getCrtCoefficient().toByteArray())).build();
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.RsaSsaPssKeyFormat>> keyFormats() throws java.security.GeneralSecurityException {
                java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.RsaSsaPssKeyFormat>> result = new java.util.HashMap<>();
                result.put("RSA_SSA_PSS_3072_SHA256_F4", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.signature.RsaSsaPssSignKeyManager.createKeyFormat(com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.proto.HashType.SHA256, 32, 3072, java.security.spec.RSAKeyGenParameterSpec.F4), com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("RSA_SSA_PSS_3072_SHA256_F4_RAW", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.signature.RsaSsaPssSignKeyManager.createKeyFormat(com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.proto.HashType.SHA256, 32, 3072, java.security.spec.RSAKeyGenParameterSpec.F4), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                result.put("RSA_SSA_PSS_3072_SHA256_SHA256_32_F4", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.signature.RsaSsaPssSignKeyManager.createKeyFormat(com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.proto.HashType.SHA256, 32, 3072, java.security.spec.RSAKeyGenParameterSpec.F4), com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("RSA_SSA_PSS_4096_SHA512_F4", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.signature.RsaSsaPssSignKeyManager.createKeyFormat(com.google.crypto.tink.proto.HashType.SHA512, com.google.crypto.tink.proto.HashType.SHA512, 64, 4096, java.security.spec.RSAKeyGenParameterSpec.F4), com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("RSA_SSA_PSS_4096_SHA512_F4_RAW", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.signature.RsaSsaPssSignKeyManager.createKeyFormat(com.google.crypto.tink.proto.HashType.SHA512, com.google.crypto.tink.proto.HashType.SHA512, 64, 4096, java.security.spec.RSAKeyGenParameterSpec.F4), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                result.put("RSA_SSA_PSS_4096_SHA512_SHA512_64_F4", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.signature.RsaSsaPssSignKeyManager.createKeyFormat(com.google.crypto.tink.proto.HashType.SHA512, com.google.crypto.tink.proto.HashType.SHA512, 64, 4096, java.security.spec.RSAKeyGenParameterSpec.F4), com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                return java.util.Collections.unmodifiableMap(result);
            }
        };
    }

    public static void registerPair(boolean newKeyAllowed) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerAsymmetricKeyManagers(new com.google.crypto.tink.signature.RsaSsaPssSignKeyManager(), new com.google.crypto.tink.signature.RsaSsaPssVerifyKeyManager(), newKeyAllowed);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate rsa3072PssSha256F4Template() {
        return createKeyTemplate(com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.proto.HashType.SHA256, 32, 3072, java.security.spec.RSAKeyGenParameterSpec.F4, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate rawRsa3072PssSha256F4Template() {
        return createKeyTemplate(com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.proto.HashType.SHA256, 32, 3072, java.security.spec.RSAKeyGenParameterSpec.F4, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate rsa4096PssSha512F4Template() {
        return createKeyTemplate(com.google.crypto.tink.proto.HashType.SHA512, com.google.crypto.tink.proto.HashType.SHA512, 64, 4096, java.security.spec.RSAKeyGenParameterSpec.F4, com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate rawRsa4096PssSha512F4Template() {
        return createKeyTemplate(com.google.crypto.tink.proto.HashType.SHA512, com.google.crypto.tink.proto.HashType.SHA512, 64, 4096, java.security.spec.RSAKeyGenParameterSpec.F4, com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW);
    }

    private static com.google.crypto.tink.KeyTemplate createKeyTemplate(com.google.crypto.tink.proto.HashType sigHash, com.google.crypto.tink.proto.HashType mgf1Hash, int saltLength, int modulusSize, java.math.BigInteger publicExponent, com.google.crypto.tink.KeyTemplate.OutputPrefixType prefixType) {
        com.google.crypto.tink.proto.RsaSsaPssKeyFormat format = createKeyFormat(sigHash, mgf1Hash, saltLength, modulusSize, publicExponent);
        return com.google.crypto.tink.KeyTemplate.create(new com.google.crypto.tink.signature.RsaSsaPssSignKeyManager().getKeyType(), format.toByteArray(), prefixType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.proto.RsaSsaPssKeyFormat createKeyFormat(com.google.crypto.tink.proto.HashType sigHash, com.google.crypto.tink.proto.HashType mgf1Hash, int saltLength, int modulusSize, java.math.BigInteger publicExponent) {
        com.google.crypto.tink.proto.RsaSsaPssParams params = com.google.crypto.tink.proto.RsaSsaPssParams.newBuilder().setSigHash(sigHash).setMgf1Hash(mgf1Hash).setSaltLength(saltLength).build();
        return com.google.crypto.tink.proto.RsaSsaPssKeyFormat.newBuilder().setParams(params).setModulusSizeInBits(modulusSize).setPublicExponent(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(publicExponent.toByteArray())).build();
    }
}
