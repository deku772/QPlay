package com.google.crypto.tink.signature;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class RsaSsaPssVerifyKeyManager extends com.google.crypto.tink.KeyTypeManager<com.google.crypto.tink.proto.RsaSsaPssPublicKey> {
    public RsaSsaPssVerifyKeyManager() {
        super(com.google.crypto.tink.proto.RsaSsaPssPublicKey.class, new com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<com.google.crypto.tink.PublicKeyVerify, com.google.crypto.tink.proto.RsaSsaPssPublicKey>(com.google.crypto.tink.PublicKeyVerify.class) { // from class: com.google.crypto.tink.signature.RsaSsaPssVerifyKeyManager.1
            @Override // com.google.crypto.tink.KeyTypeManager.PrimitiveFactory
            public com.google.crypto.tink.PublicKeyVerify getPrimitive(com.google.crypto.tink.proto.RsaSsaPssPublicKey keyProto) throws java.security.GeneralSecurityException {
                java.security.KeyFactory kf = com.google.crypto.tink.subtle.EngineFactory.KEY_FACTORY.getInstance("RSA");
                java.math.BigInteger modulus = new java.math.BigInteger(1, keyProto.getN().toByteArray());
                java.math.BigInteger exponent = new java.math.BigInteger(1, keyProto.getE().toByteArray());
                java.security.interfaces.RSAPublicKey publicKey = (java.security.interfaces.RSAPublicKey) kf.generatePublic(new java.security.spec.RSAPublicKeySpec(modulus, exponent));
                com.google.crypto.tink.proto.RsaSsaPssParams params = keyProto.getParams();
                return new com.google.crypto.tink.subtle.RsaSsaPssVerifyJce(publicKey, com.google.crypto.tink.signature.internal.SigUtil.toHashType(params.getSigHash()), com.google.crypto.tink.signature.internal.SigUtil.toHashType(params.getMgf1Hash()), params.getSaltLength());
            }
        });
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public java.lang.String getKeyType() {
        return "type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey";
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public int getVersion() {
        return 0;
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.KeyData.KeyMaterialType keyMaterialType() {
        return com.google.crypto.tink.proto.KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC;
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.RsaSsaPssPublicKey parseKey(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return com.google.crypto.tink.proto.RsaSsaPssPublicKey.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public void validateKey(com.google.crypto.tink.proto.RsaSsaPssPublicKey pubKey) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.Validators.validateVersion(pubKey.getVersion(), getVersion());
        com.google.crypto.tink.subtle.Validators.validateRsaModulusSize(new java.math.BigInteger(1, pubKey.getN().toByteArray()).bitLength());
        com.google.crypto.tink.subtle.Validators.validateRsaPublicExponent(new java.math.BigInteger(1, pubKey.getE().toByteArray()));
        com.google.crypto.tink.signature.internal.SigUtil.validateRsaSsaPssParams(pubKey.getParams());
    }
}
