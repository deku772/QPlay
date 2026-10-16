package com.google.crypto.tink.aead;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class XChaCha20Poly1305KeyManager extends com.google.crypto.tink.KeyTypeManager<com.google.crypto.tink.proto.XChaCha20Poly1305Key> {
    private static final int KEY_SIZE_IN_BYTES = 32;

    XChaCha20Poly1305KeyManager() {
        super(com.google.crypto.tink.proto.XChaCha20Poly1305Key.class, new com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<com.google.crypto.tink.Aead, com.google.crypto.tink.proto.XChaCha20Poly1305Key>(com.google.crypto.tink.Aead.class) { // from class: com.google.crypto.tink.aead.XChaCha20Poly1305KeyManager.1
            @Override // com.google.crypto.tink.KeyTypeManager.PrimitiveFactory
            public com.google.crypto.tink.Aead getPrimitive(com.google.crypto.tink.proto.XChaCha20Poly1305Key key) throws java.security.GeneralSecurityException {
                return new com.google.crypto.tink.subtle.XChaCha20Poly1305(key.getKeyValue().toByteArray());
            }
        });
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public java.lang.String getKeyType() {
        return "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key";
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public int getVersion() {
        return 0;
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.KeyData.KeyMaterialType keyMaterialType() {
        return com.google.crypto.tink.proto.KeyData.KeyMaterialType.SYMMETRIC;
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public void validateKey(com.google.crypto.tink.proto.XChaCha20Poly1305Key key) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.Validators.validateVersion(key.getVersion(), getVersion());
        if (key.getKeyValue().size() != 32) {
            throw new java.security.GeneralSecurityException("invalid XChaCha20Poly1305Key: incorrect key length");
        }
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.proto.XChaCha20Poly1305Key parseKey(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return com.google.crypto.tink.proto.XChaCha20Poly1305Key.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    @Override // com.google.crypto.tink.KeyTypeManager
    public com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.XChaCha20Poly1305KeyFormat, com.google.crypto.tink.proto.XChaCha20Poly1305Key> keyFactory() {
        return new com.google.crypto.tink.KeyTypeManager.KeyFactory<com.google.crypto.tink.proto.XChaCha20Poly1305KeyFormat, com.google.crypto.tink.proto.XChaCha20Poly1305Key>(com.google.crypto.tink.proto.XChaCha20Poly1305KeyFormat.class) { // from class: com.google.crypto.tink.aead.XChaCha20Poly1305KeyManager.2
            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public void validateKeyFormat(com.google.crypto.tink.proto.XChaCha20Poly1305KeyFormat format) throws java.security.GeneralSecurityException {
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.XChaCha20Poly1305KeyFormat parseKeyFormat(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return com.google.crypto.tink.proto.XChaCha20Poly1305KeyFormat.parseFrom(byteString, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.XChaCha20Poly1305Key createKey(com.google.crypto.tink.proto.XChaCha20Poly1305KeyFormat format) throws java.security.GeneralSecurityException {
                return com.google.crypto.tink.proto.XChaCha20Poly1305Key.newBuilder().setVersion(com.google.crypto.tink.aead.XChaCha20Poly1305KeyManager.this.getVersion()).setKeyValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(com.google.crypto.tink.subtle.Random.randBytes(32))).build();
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public com.google.crypto.tink.proto.XChaCha20Poly1305Key deriveKey(com.google.crypto.tink.proto.XChaCha20Poly1305KeyFormat format, java.io.InputStream inputStream) throws java.security.GeneralSecurityException, java.io.IOException {
                com.google.crypto.tink.subtle.Validators.validateVersion(format.getVersion(), com.google.crypto.tink.aead.XChaCha20Poly1305KeyManager.this.getVersion());
                byte[] pseudorandomness = new byte[32];
                try {
                    int read = inputStream.read(pseudorandomness);
                    if (read != 32) {
                        throw new java.security.GeneralSecurityException("Not enough pseudorandomness given");
                    }
                    return com.google.crypto.tink.proto.XChaCha20Poly1305Key.newBuilder().setKeyValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(pseudorandomness)).setVersion(com.google.crypto.tink.aead.XChaCha20Poly1305KeyManager.this.getVersion()).build();
                } catch (java.io.IOException e) {
                    throw new java.security.GeneralSecurityException("Reading pseudorandomness failed", e);
                }
            }

            @Override // com.google.crypto.tink.KeyTypeManager.KeyFactory
            public java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.XChaCha20Poly1305KeyFormat>> keyFormats() throws java.security.GeneralSecurityException {
                java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<com.google.crypto.tink.proto.XChaCha20Poly1305KeyFormat>> result = new java.util.HashMap<>();
                result.put("XCHACHA20_POLY1305", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.proto.XChaCha20Poly1305KeyFormat.getDefaultInstance(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK));
                result.put("XCHACHA20_POLY1305_RAW", new com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<>(com.google.crypto.tink.proto.XChaCha20Poly1305KeyFormat.getDefaultInstance(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW));
                return java.util.Collections.unmodifiableMap(result);
            }
        };
    }

    public static void register(boolean newKeyAllowed) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.registerKeyManager(new com.google.crypto.tink.aead.XChaCha20Poly1305KeyManager(), newKeyAllowed);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate xChaCha20Poly1305Template() {
        return com.google.crypto.tink.KeyTemplate.create(new com.google.crypto.tink.aead.XChaCha20Poly1305KeyManager().getKeyType(), com.google.crypto.tink.proto.XChaCha20Poly1305KeyFormat.getDefaultInstance().toByteArray(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeyTemplate rawXChaCha20Poly1305Template() {
        return com.google.crypto.tink.KeyTemplate.create(new com.google.crypto.tink.aead.XChaCha20Poly1305KeyManager().getKeyType(), com.google.crypto.tink.proto.XChaCha20Poly1305KeyFormat.getDefaultInstance().toByteArray(), com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW);
    }
}
