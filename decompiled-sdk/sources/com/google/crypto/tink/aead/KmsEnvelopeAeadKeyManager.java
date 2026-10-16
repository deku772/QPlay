package com.google.crypto.tink.aead;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class KmsEnvelopeAeadKeyManager extends com.google.crypto.tink.KeyTypeManager<com.google.crypto.tink.proto.KmsEnvelopeAeadKey> {
    KmsEnvelopeAeadKeyManager() {
        super(com.google.crypto.tink.proto.KmsEnvelopeAeadKey.class, new com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<com.google.crypto.tink.Aead, com.google.crypto.tink.proto.KmsEnvelopeAeadKey>(com.google.crypto.tink.Aead.class) { // from class: com.google.crypto.tink.aead.KmsEnvelopeAeadKeyManager.1
            @Override // com.google.crypto.tink.KeyTypeManager.PrimitiveFactory
            public com.google.crypto.tink.Aead getPrimitive(com.google.crypto.tink.proto.KmsEnvelopeAeadKey keyProto) throws java.security.GeneralSecurityException {
                java.lang.String keyUri = keyProto.getParams().getKekUri();
                com.google.crypto.tink.KmsClient kmsClient = com.google.crypto.tink.KmsClients.get(keyUri);
                com.google.crypto.tink.Aead remote = kmsClient.getAead(keyUri);
                return new com.google.crypto.tink.aead.KmsEnvelopeAead(keyProto.getParams().getDekTemplate(), remote);
            }
        });
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public java.lang.String getKeyType() {
        return "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";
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
    public void validateKey(com.google.crypto.tink.proto.KmsEnvelopeAeadKey key) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.Validators.validateVersion(key.getVersion(), getVersion());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.KmsEnvelopeAeadKey parseKey(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return com.google.crypto.tink.proto.KmsEnvelopeAeadKey.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat, com.google.crypto.tink.proto.KmsEnvelopeAeadKey> keyFactory() {
        return new com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat, com.google.crypto.tink.proto.KmsEnvelopeAeadKey>(com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat.class) { // from class: com.google.crypto.tink.aead.KmsEnvelopeAeadKeyManager.2
            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public void validateKeyFormat(com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat format) throws java.security.GeneralSecurityException {
                if (format.getKekUri().isEmpty() || !format.hasDekTemplate()) {
                    throw new java.security.GeneralSecurityException("invalid key format: missing KEK URI or DEK template");
                }
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat parseKeyFormat(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.KmsEnvelopeAeadKey createKey(com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat format) throws java.security.GeneralSecurityException {
                return com.google.crypto.tink.proto.KmsEnvelopeAeadKey.newBuilder().setParams(format).setVersion(com.google.crypto.tink.aead.KmsEnvelopeAeadKeyManager.this.getVersion()).build();
            }
        };
    }

    public static com.google.crypto.tink.KeyTemplate createKeyTemplate(java.lang.String kekUri, com.google.crypto.tink.KeyTemplate dekTemplate) {
        com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat format = createKeyFormat(kekUri, dekTemplate);
        return com.google.crypto.tink.KeyTemplate.create(new com.google.crypto.tink.aead.KmsEnvelopeAeadKeyManager().getKeyType(), format.toByteArray(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW);
    }

    public static void register(boolean newKeyAllowed) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerKeyManager(new com.google.crypto.tink.aead.KmsEnvelopeAeadKeyManager(), newKeyAllowed);
    }

    static com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat createKeyFormat(java.lang.String kekUri, com.google.crypto.tink.KeyTemplate dekTemplate) {
        return com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat.newBuilder().setDekTemplate(com.google.crypto.tink.proto.KeyTemplate.newBuilder().setTypeUrl(dekTemplate.getTypeUrl()).setValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(dekTemplate.getValue())).build()).setKekUri(kekUri).build();
    }
}
