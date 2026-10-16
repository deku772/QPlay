package com.google.crypto.tink.signature;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class EcdsaVerifyKeyManager extends com.google.crypto.tink.KeyTypeManager<com.google.crypto.tink.proto.EcdsaPublicKey> {
    public EcdsaVerifyKeyManager() {
        super(com.google.crypto.tink.proto.EcdsaPublicKey.class, new com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<com.google.crypto.tink.PublicKeyVerify, com.google.crypto.tink.proto.EcdsaPublicKey>(com.google.crypto.tink.PublicKeyVerify.class) { // from class: com.google.crypto.tink.signature.EcdsaVerifyKeyManager.1
            @Override // com.google.crypto.tink.KeyTypeManager.PrimitiveFactory
            public com.google.crypto.tink.PublicKeyVerify getPrimitive(com.google.crypto.tink.proto.EcdsaPublicKey keyProto) throws java.security.GeneralSecurityException {
                java.security.interfaces.ECPublicKey publicKey = com.google.crypto.tink.subtle.EllipticCurves.getEcPublicKey(com.google.crypto.tink.signature.internal.SigUtil.toCurveType(keyProto.getParams().getCurve()), keyProto.getX().toByteArray(), keyProto.getY().toByteArray());
                return new com.google.crypto.tink.subtle.EcdsaVerifyJce(publicKey, com.google.crypto.tink.signature.internal.SigUtil.toHashType(keyProto.getParams().getHashType()), com.google.crypto.tink.signature.internal.SigUtil.toEcdsaEncoding(keyProto.getParams().getEncoding()));
            }
        });
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public java.lang.String getKeyType() {
        return "type.googleapis.com/google.crypto.tink.EcdsaPublicKey";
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
    public com.google.crypto.tink.proto.EcdsaPublicKey parseKey(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return com.google.crypto.tink.proto.EcdsaPublicKey.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public void validateKey(com.google.crypto.tink.proto.EcdsaPublicKey pubKey) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.Validators.validateVersion(pubKey.getVersion(), getVersion());
        com.google.crypto.tink.signature.internal.SigUtil.validateEcdsaParams(pubKey.getParams());
    }
}
