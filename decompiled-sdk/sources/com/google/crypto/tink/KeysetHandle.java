package com.google.crypto.tink;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class KeysetHandle {
    private final com.google.crypto.tink.proto.Keyset keyset;

    private KeysetHandle(com.google.crypto.tink.proto.Keyset keyset) {
        this.keyset = keyset;
    }

    static final com.google.crypto.tink.KeysetHandle fromKeyset(com.google.crypto.tink.proto.Keyset keyset) throws java.security.GeneralSecurityException {
        assertEnoughKeyMaterial(keyset);
        return new com.google.crypto.tink.KeysetHandle(keyset);
    }

    com.google.crypto.tink.proto.Keyset getKeyset() {
        return this.keyset;
    }

    public com.google.crypto.tink.proto.KeysetInfo getKeysetInfo() {
        return com.google.crypto.tink.Util.getKeysetInfo(this.keyset);
    }

    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeysetHandle generateNew(com.google.crypto.tink.proto.KeyTemplate keyTemplate) throws java.security.GeneralSecurityException {
        return com.google.crypto.tink.KeysetManager.withEmptyKeyset().rotate(keyTemplate).getKeysetHandle();
    }

    public static final com.google.crypto.tink.KeysetHandle generateNew(com.google.crypto.tink.KeyTemplate keyTemplate) throws java.security.GeneralSecurityException {
        return com.google.crypto.tink.KeysetManager.withEmptyKeyset().rotate(keyTemplate.getProto()).getKeysetHandle();
    }

    public static final com.google.crypto.tink.KeysetHandle createFromKey(com.google.crypto.tink.tinkkey.KeyHandle keyHandle, com.google.crypto.tink.tinkkey.KeyAccess access) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.KeysetManager km = com.google.crypto.tink.KeysetManager.withEmptyKeyset().add(keyHandle, access);
        km.setPrimary(km.getKeysetHandle().getKeysetInfo().getKeyInfo(0).getKeyId());
        return km.getKeysetHandle();
    }

    public static final com.google.crypto.tink.KeysetHandle read(com.google.crypto.tink.KeysetReader reader, com.google.crypto.tink.Aead masterKey) throws java.security.GeneralSecurityException, java.io.IOException {
        com.google.crypto.tink.proto.EncryptedKeyset encryptedKeyset = reader.readEncrypted();
        assertEnoughEncryptedKeyMaterial(encryptedKeyset);
        return new com.google.crypto.tink.KeysetHandle(decrypt(encryptedKeyset, masterKey));
    }

    public static final com.google.crypto.tink.KeysetHandle readNoSecret(com.google.crypto.tink.KeysetReader reader) throws java.security.GeneralSecurityException, java.io.IOException {
        try {
            com.google.crypto.tink.proto.Keyset keyset = reader.read();
            assertNoSecretKeyMaterial(keyset);
            return fromKeyset(keyset);
        } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
            throw new java.security.GeneralSecurityException("invalid keyset");
        }
    }

    public static final com.google.crypto.tink.KeysetHandle readNoSecret(final byte[] serialized) throws java.security.GeneralSecurityException {
        try {
            com.google.crypto.tink.proto.Keyset keyset = com.google.crypto.tink.proto.Keyset.parseFrom(serialized, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
            assertNoSecretKeyMaterial(keyset);
            return fromKeyset(keyset);
        } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
            throw new java.security.GeneralSecurityException("invalid keyset");
        }
    }

    public void write(com.google.crypto.tink.KeysetWriter keysetWriter, com.google.crypto.tink.Aead masterKey) throws java.security.GeneralSecurityException, java.io.IOException {
        com.google.crypto.tink.proto.EncryptedKeyset encryptedKeyset = encrypt(this.keyset, masterKey);
        keysetWriter.write(encryptedKeyset);
    }

    public void writeNoSecret(com.google.crypto.tink.KeysetWriter writer) throws java.security.GeneralSecurityException, java.io.IOException {
        assertNoSecretKeyMaterial(this.keyset);
        writer.write(this.keyset);
    }

    private static com.google.crypto.tink.proto.EncryptedKeyset encrypt(com.google.crypto.tink.proto.Keyset keyset, com.google.crypto.tink.Aead masterKey) throws java.security.GeneralSecurityException {
        byte[] encryptedKeyset = masterKey.encrypt(keyset.toByteArray(), new byte[0]);
        try {
            com.google.crypto.tink.proto.Keyset keyset2 = com.google.crypto.tink.proto.Keyset.parseFrom(masterKey.decrypt(encryptedKeyset, new byte[0]), com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
            if (!keyset2.equals(keyset)) {
                throw new java.security.GeneralSecurityException("cannot encrypt keyset");
            }
            return com.google.crypto.tink.proto.EncryptedKeyset.newBuilder().setEncryptedKeyset(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(encryptedKeyset)).setKeysetInfo(com.google.crypto.tink.Util.getKeysetInfo(keyset)).build();
        } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
            throw new java.security.GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    private static com.google.crypto.tink.proto.Keyset decrypt(com.google.crypto.tink.proto.EncryptedKeyset encryptedKeyset, com.google.crypto.tink.Aead masterKey) throws java.security.GeneralSecurityException {
        try {
            com.google.crypto.tink.proto.Keyset keyset = com.google.crypto.tink.proto.Keyset.parseFrom(masterKey.decrypt(encryptedKeyset.getEncryptedKeyset().toByteArray(), new byte[0]), com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
            assertEnoughKeyMaterial(keyset);
            return keyset;
        } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
            throw new java.security.GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    public com.google.crypto.tink.KeysetHandle getPublicKeysetHandle() throws java.security.GeneralSecurityException {
        if (this.keyset == null) {
            throw new java.security.GeneralSecurityException("cleartext keyset is not available");
        }
        com.google.crypto.tink.proto.Keyset.Builder keysetBuilder = com.google.crypto.tink.proto.Keyset.newBuilder();
        for (com.google.crypto.tink.proto.Keyset.Key key : this.keyset.getKeyList()) {
            com.google.crypto.tink.proto.KeyData keyData = createPublicKeyData(key.getKeyData());
            keysetBuilder.addKey(com.google.crypto.tink.proto.Keyset.Key.newBuilder().mergeFrom((com.google.crypto.tink.proto.Keyset.Key.Builder) key).setKeyData(keyData).build());
        }
        keysetBuilder.setPrimaryKeyId(this.keyset.getPrimaryKeyId());
        return new com.google.crypto.tink.KeysetHandle(keysetBuilder.build());
    }

    private static com.google.crypto.tink.proto.KeyData createPublicKeyData(com.google.crypto.tink.proto.KeyData privateKeyData) throws java.security.GeneralSecurityException {
        if (privateKeyData.getKeyMaterialType() != com.google.crypto.tink.proto.KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE) {
            throw new java.security.GeneralSecurityException("The keyset contains a non-private key");
        }
        com.google.crypto.tink.proto.KeyData publicKeyData = com.google.crypto.tink.Registry.getPublicKeyData(privateKeyData.getTypeUrl(), privateKeyData.getValue());
        validate(publicKeyData);
        return publicKeyData;
    }

    private static void validate(com.google.crypto.tink.proto.KeyData keyData) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Registry.getPrimitive(keyData);
    }

    public java.lang.String toString() {
        return getKeysetInfo().toString();
    }

    private static void assertNoSecretKeyMaterial(com.google.crypto.tink.proto.Keyset keyset) throws java.security.GeneralSecurityException {
        for (com.google.crypto.tink.proto.Keyset.Key key : keyset.getKeyList()) {
            if (key.getKeyData().getKeyMaterialType() == com.google.crypto.tink.proto.KeyData.KeyMaterialType.UNKNOWN_KEYMATERIAL || key.getKeyData().getKeyMaterialType() == com.google.crypto.tink.proto.KeyData.KeyMaterialType.SYMMETRIC || key.getKeyData().getKeyMaterialType() == com.google.crypto.tink.proto.KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE) {
                throw new java.security.GeneralSecurityException(java.lang.String.format("keyset contains key material of type %s for type url %s", key.getKeyData().getKeyMaterialType().name(), key.getKeyData().getTypeUrl()));
            }
        }
    }

    public static void assertEnoughKeyMaterial(com.google.crypto.tink.proto.Keyset keyset) throws java.security.GeneralSecurityException {
        if (keyset == null || keyset.getKeyCount() <= 0) {
            throw new java.security.GeneralSecurityException("empty keyset");
        }
    }

    public static void assertEnoughEncryptedKeyMaterial(com.google.crypto.tink.proto.EncryptedKeyset keyset) throws java.security.GeneralSecurityException {
        if (keyset == null || keyset.getEncryptedKeyset().size() == 0) {
            throw new java.security.GeneralSecurityException("empty keyset");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <B, P> P getPrimitiveWithKnownInputPrimitive(java.lang.Class<P> cls, java.lang.Class<B> cls2) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Util.validateKeyset(this.keyset);
        com.google.crypto.tink.PrimitiveSet primitiveSetNewPrimitiveSet = com.google.crypto.tink.PrimitiveSet.newPrimitiveSet(cls2);
        for (com.google.crypto.tink.proto.Keyset.Key key : this.keyset.getKeyList()) {
            if (key.getStatus() == com.google.crypto.tink.proto.KeyStatusType.ENABLED) {
                com.google.crypto.tink.PrimitiveSet.Entry entryAddPrimitive = primitiveSetNewPrimitiveSet.addPrimitive(com.google.crypto.tink.Registry.getPrimitive(key.getKeyData(), cls2), key);
                if (key.getKeyId() == this.keyset.getPrimaryKeyId()) {
                    primitiveSetNewPrimitiveSet.setPrimary(entryAddPrimitive);
                }
            }
        }
        return (P) com.google.crypto.tink.Registry.wrap(primitiveSetNewPrimitiveSet, cls);
    }

    public <P> P getPrimitive(java.lang.Class<P> cls) throws java.security.GeneralSecurityException {
        java.lang.Class<?> inputPrimitive = com.google.crypto.tink.Registry.getInputPrimitive(cls);
        if (inputPrimitive == null) {
            throw new java.security.GeneralSecurityException("No wrapper found for " + cls.getName());
        }
        return (P) getPrimitiveWithKnownInputPrimitive(cls, inputPrimitive);
    }

    public com.google.crypto.tink.tinkkey.KeyHandle primaryKey() throws java.security.GeneralSecurityException {
        int primaryKeyId = this.keyset.getPrimaryKeyId();
        for (com.google.crypto.tink.proto.Keyset.Key key : this.keyset.getKeyList()) {
            if (key.getKeyId() == primaryKeyId) {
                return com.google.crypto.tink.tinkkey.KeyHandle.createFromKey(key.getKeyData(), com.google.crypto.tink.KeyTemplate.fromProto(key.getOutputPrefixType()));
            }
        }
        throw new java.security.GeneralSecurityException("No primary key found in keyset.");
    }
}
