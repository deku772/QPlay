package com.google.crypto.tink.signature;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class Ed25519PublicKeyManager extends com.google.crypto.tink.KeyTypeManager<com.google.crypto.tink.proto.Ed25519PublicKey> {
    public Ed25519PublicKeyManager() {
        super(com.google.crypto.tink.proto.Ed25519PublicKey.class, new com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<com.google.crypto.tink.PublicKeyVerify, com.google.crypto.tink.proto.Ed25519PublicKey>(com.google.crypto.tink.PublicKeyVerify.class) { // from class: com.google.crypto.tink.signature.Ed25519PublicKeyManager.1
            @Override // com.google.crypto.tink.KeyTypeManager.PrimitiveFactory
            public com.google.crypto.tink.PublicKeyVerify getPrimitive(com.google.crypto.tink.proto.Ed25519PublicKey keyProto) {
                return new com.google.crypto.tink.subtle.Ed25519Verify(keyProto.getKeyValue().toByteArray());
            }
        });
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public java.lang.String getKeyType() {
        return "type.googleapis.com/google.crypto.tink.Ed25519PublicKey";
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
    public com.google.crypto.tink.proto.Ed25519PublicKey parseKey(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return com.google.crypto.tink.proto.Ed25519PublicKey.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public void validateKey(com.google.crypto.tink.proto.Ed25519PublicKey keyProto) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.Validators.validateVersion(keyProto.getVersion(), getVersion());
        if (keyProto.getKeyValue().size() != 32) {
            throw new java.security.GeneralSecurityException("invalid Ed25519 public key: incorrect key length");
        }
    }
}
