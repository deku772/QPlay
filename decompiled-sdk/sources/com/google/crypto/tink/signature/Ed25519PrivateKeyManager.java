package com.google.crypto.tink.signature;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Ed25519PrivateKeyManager extends com.google.crypto.tink.PrivateKeyTypeManager<com.google.crypto.tink.proto.Ed25519PrivateKey, com.google.crypto.tink.proto.Ed25519PublicKey> {
    Ed25519PrivateKeyManager() {
        super(com.google.crypto.tink.proto.Ed25519PrivateKey.class, com.google.crypto.tink.proto.Ed25519PublicKey.class, new com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<com.google.crypto.tink.PublicKeySign, com.google.crypto.tink.proto.Ed25519PrivateKey>(com.google.crypto.tink.PublicKeySign.class) { // from class: com.google.crypto.tink.signature.Ed25519PrivateKeyManager.1
            @Override // com.google.crypto.tink.KeyTypeManager.PrimitiveFactory
            public com.google.crypto.tink.PublicKeySign getPrimitive(com.google.crypto.tink.proto.Ed25519PrivateKey keyProto) throws java.security.GeneralSecurityException {
                return new com.google.crypto.tink.subtle.Ed25519Sign(keyProto.getKeyValue().toByteArray());
            }
        });
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public java.lang.String getKeyType() {
        return "type.googleapis.com/google.crypto.tink.Ed25519PrivateKey";
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public int getVersion() {
        return 0;
    }

    @Override // com.google.crypto.tink.PrivateKeyTypeManager
    public com.google.crypto.tink.proto.Ed25519PublicKey getPublicKey(com.google.crypto.tink.proto.Ed25519PrivateKey key) throws java.security.GeneralSecurityException {
        return key.getPublicKey();
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.KeyData.KeyMaterialType keyMaterialType() {
        return com.google.crypto.tink.proto.KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE;
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.Ed25519PrivateKey parseKey(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return com.google.crypto.tink.proto.Ed25519PrivateKey.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public void validateKey(com.google.crypto.tink.proto.Ed25519PrivateKey keyProto) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.Validators.validateVersion(keyProto.getVersion(), getVersion());
        new com.google.crypto.tink.signature.Ed25519PublicKeyManager().validateKey(keyProto.getPublicKey());
        if (keyProto.getKeyValue().size() != 32) {
            throw new java.security.GeneralSecurityException("invalid Ed25519 private key: incorrect key length");
        }
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.Ed25519KeyFormat, com.google.crypto.tink.proto.Ed25519PrivateKey> keyFactory() {
        return new com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.Ed25519KeyFormat, com.google.crypto.tink.proto.Ed25519PrivateKey>(com.google.crypto.tink.proto.Ed25519KeyFormat.class) { // from class: com.google.crypto.tink.signature.Ed25519PrivateKeyManager.2
            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public void validateKeyFormat(com.google.crypto.tink.proto.Ed25519KeyFormat format) throws java.security.GeneralSecurityException {
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.Ed25519KeyFormat parseKeyFormat(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return com.google.crypto.tink.proto.Ed25519KeyFormat.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.Ed25519PrivateKey createKey(com.google.crypto.tink.proto.Ed25519KeyFormat format) throws java.security.GeneralSecurityException {
                com.google.crypto.tink.subtle.Ed25519Sign.KeyPair keyPair = com.google.crypto.tink.subtle.Ed25519Sign.KeyPair.newKeyPair();
                com.google.crypto.tink.proto.Ed25519PublicKey publicKey = com.google.crypto.tink.proto.Ed25519PublicKey.newBuilder().setVersion(com.google.crypto.tink.signature.Ed25519PrivateKeyManager.this.getVersion()).setKeyValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(keyPair.getPublicKey())).build();
                return com.google.crypto.tink.proto.Ed25519PrivateKey.newBuilder().setVersion(com.google.crypto.tink.signature.Ed25519PrivateKeyManager.this.getVersion()).setKeyValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(keyPair.getPrivateKey())).setPublicKey(publicKey).build();
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.Ed25519PrivateKey deriveKey(com.google.crypto.tink.proto.Ed25519KeyFormat format, java.io.InputStream inputStream) throws java.security.GeneralSecurityException, java.io.IOException {
                com.google.crypto.tink.subtle.Validators.validateVersion(format.getVersion(), com.google.crypto.tink.signature.Ed25519PrivateKeyManager.this.getVersion());
                byte[] pseudorandomness = new byte[32];
                try {
                    int read = inputStream.read(pseudorandomness);
                    if (read != 32) {
                        throw new java.security.GeneralSecurityException("Not enough pseudorandomness given");
                    }
                    com.google.crypto.tink.subtle.Ed25519Sign.KeyPair keyPair = com.google.crypto.tink.subtle.Ed25519Sign.KeyPair.newKeyPairFromSeed(pseudorandomness);
                    com.google.crypto.tink.proto.Ed25519PublicKey publicKey = com.google.crypto.tink.proto.Ed25519PublicKey.newBuilder().setVersion(com.google.crypto.tink.signature.Ed25519PrivateKeyManager.this.getVersion()).setKeyValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(keyPair.getPublicKey())).build();
                    return com.google.crypto.tink.proto.Ed25519PrivateKey.newBuilder().setVersion(com.google.crypto.tink.signature.Ed25519PrivateKeyManager.this.getVersion()).setKeyValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(keyPair.getPrivateKey())).setPublicKey(publicKey).build();
                } catch (java.io.IOException e) {
                    throw new java.security.GeneralSecurityException("Reading pseudorandomness failed", e);
                }
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.Ed25519KeyFormat>> keyFormats() throws java.security.GeneralSecurityException {
                java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.Ed25519KeyFormat>> result = new java.util.HashMap<>();
                result.put("ED25519", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.proto.Ed25519KeyFormat.getDefaultInstance(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("ED25519_RAW", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.proto.Ed25519KeyFormat.getDefaultInstance(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                result.put("ED25519WithRawOutput", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.proto.Ed25519KeyFormat.getDefaultInstance(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                return java.util.Collections.unmodifiableMap(result);
            }
        };
    }

    public static void registerPair(boolean newKeyAllowed) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerAsymmetricKeyManagers(new com.google.crypto.tink.signature.Ed25519PrivateKeyManager(), new com.google.crypto.tink.signature.Ed25519PublicKeyManager(), newKeyAllowed);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate ed25519Template() {
        return com.google.crypto.tink.KeyTemplate.create(new com.google.crypto.tink.signature.Ed25519PrivateKeyManager().getKeyType(), new byte[0], com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate rawEd25519Template() {
        return com.google.crypto.tink.KeyTemplate.create(new com.google.crypto.tink.signature.Ed25519PrivateKeyManager().getKeyType(), new byte[0], com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW);
    }
}
