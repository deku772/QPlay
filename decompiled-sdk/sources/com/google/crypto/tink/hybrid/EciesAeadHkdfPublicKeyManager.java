package com.google.crypto.tink.hybrid;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class EciesAeadHkdfPublicKeyManager extends com.google.crypto.tink.KeyTypeManager<com.google.crypto.tink.proto.EciesAeadHkdfPublicKey> {
    public EciesAeadHkdfPublicKeyManager() {
        super(com.google.crypto.tink.proto.EciesAeadHkdfPublicKey.class, new com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<com.google.crypto.tink.HybridEncrypt, com.google.crypto.tink.proto.EciesAeadHkdfPublicKey>(com.google.crypto.tink.HybridEncrypt.class) { // from class: com.google.crypto.tink.hybrid.EciesAeadHkdfPublicKeyManager.1
            @Override // com.google.crypto.tink.KeyTypeManager.PrimitiveFactory
            public com.google.crypto.tink.HybridEncrypt getPrimitive(com.google.crypto.tink.proto.EciesAeadHkdfPublicKey recipientKeyProto) throws java.security.GeneralSecurityException {
                com.google.crypto.tink.proto.EciesAeadHkdfParams eciesParams = recipientKeyProto.getParams();
                com.google.crypto.tink.proto.EciesHkdfKemParams kemParams = eciesParams.getKemParams();
                java.security.interfaces.ECPublicKey recipientPublicKey = com.google.crypto.tink.subtle.EllipticCurves.getEcPublicKey(com.google.crypto.tink.hybrid.HybridUtil.toCurveType(kemParams.getCurveType()), recipientKeyProto.getX().toByteArray(), recipientKeyProto.getY().toByteArray());
                com.google.crypto.tink.subtle.EciesAeadHkdfDemHelper demHelper = new com.google.crypto.tink.hybrid.RegistryEciesAeadHkdfDemHelper(eciesParams.getDemParams().getAeadDem());
                return new com.google.crypto.tink.subtle.EciesAeadHkdfHybridEncrypt(recipientPublicKey, kemParams.getHkdfSalt().toByteArray(), com.google.crypto.tink.hybrid.HybridUtil.toHmacAlgo(kemParams.getHkdfHashType()), com.google.crypto.tink.hybrid.HybridUtil.toPointFormatType(eciesParams.getEcPointFormat()), demHelper);
            }
        });
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public java.lang.String getKeyType() {
        return "type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey";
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
    public com.google.crypto.tink.proto.EciesAeadHkdfPublicKey parseKey(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return com.google.crypto.tink.proto.EciesAeadHkdfPublicKey.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public void validateKey(com.google.crypto.tink.proto.EciesAeadHkdfPublicKey key) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.Validators.validateVersion(key.getVersion(), getVersion());
        com.google.crypto.tink.hybrid.HybridUtil.validate(key.getParams());
    }
}
