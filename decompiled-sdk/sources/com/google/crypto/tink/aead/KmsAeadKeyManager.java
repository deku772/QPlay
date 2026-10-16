package com.google.crypto.tink.aead;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class KmsAeadKeyManager extends com.google.crypto.tink.KeyTypeManager<com.google.crypto.tink.proto.KmsAeadKey> {
    KmsAeadKeyManager() {
        super(com.google.crypto.tink.proto.KmsAeadKey.class, new com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<com.google.crypto.tink.Aead, com.google.crypto.tink.proto.KmsAeadKey>(com.google.crypto.tink.Aead.class) { // from class: com.google.crypto.tink.aead.KmsAeadKeyManager.1
            @Override // com.google.crypto.tink.KeyTypeManager.PrimitiveFactory
            public com.google.crypto.tink.Aead getPrimitive(com.google.crypto.tink.proto.KmsAeadKey keyProto) throws java.security.GeneralSecurityException {
                java.lang.String keyUri = keyProto.getParams().getKeyUri();
                com.google.crypto.tink.KmsClient kmsClient = com.google.crypto.tink.KmsClients.get(keyUri);
                return kmsClient.getAead(keyUri);
            }
        });
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public java.lang.String getKeyType() {
        return "type.googleapis.com/google.crypto.tink.KmsAeadKey";
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public int getVersion() {
        return 0;
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.KeyData.KeyMaterialType keyMaterialType() {
        return com.google.crypto.tink.proto.KeyData.KeyMaterialType.REMOTE;
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public void validateKey(com.google.crypto.tink.proto.KmsAeadKey key) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.Validators.validateVersion(key.getVersion(), getVersion());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.KmsAeadKey parseKey(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return com.google.crypto.tink.proto.KmsAeadKey.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.KmsAeadKeyFormat, com.google.crypto.tink.proto.KmsAeadKey> keyFactory() {
        return new com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.KmsAeadKeyFormat, com.google.crypto.tink.proto.KmsAeadKey>(com.google.crypto.tink.proto.KmsAeadKeyFormat.class) { // from class: com.google.crypto.tink.aead.KmsAeadKeyManager.2
            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public void validateKeyFormat(com.google.crypto.tink.proto.KmsAeadKeyFormat format) throws java.security.GeneralSecurityException {
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.KmsAeadKeyFormat parseKeyFormat(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return com.google.crypto.tink.proto.KmsAeadKeyFormat.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.KmsAeadKey createKey(com.google.crypto.tink.proto.KmsAeadKeyFormat format) throws java.security.GeneralSecurityException {
                return com.google.crypto.tink.proto.KmsAeadKey.newBuilder().setParams(format).setVersion(com.google.crypto.tink.aead.KmsAeadKeyManager.this.getVersion()).build();
            }
        };
    }

    public static void register(boolean newKeyAllowed) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerKeyManager(new com.google.crypto.tink.aead.KmsAeadKeyManager(), newKeyAllowed);
    }

    public static com.google.crypto.tink.KeyTemplate createKeyTemplate(java.lang.String kekUri) {
        com.google.crypto.tink.proto.KmsAeadKeyFormat format = createKeyFormat(kekUri);
        return com.google.crypto.tink.KeyTemplate.create(new com.google.crypto.tink.aead.KmsAeadKeyManager().getKeyType(), format.toByteArray(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW);
    }

    static com.google.crypto.tink.proto.KmsAeadKeyFormat createKeyFormat(java.lang.String keyUri) {
        return com.google.crypto.tink.proto.KmsAeadKeyFormat.newBuilder().setKeyUri(keyUri).build();
    }
}
