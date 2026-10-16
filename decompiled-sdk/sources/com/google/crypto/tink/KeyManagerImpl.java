package com.google.crypto.tink;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class KeyManagerImpl<PrimitiveT, KeyProtoT extends com.google.crypto.tink.shaded.protobuf.MessageLite> implements com.google.crypto.tink.KeyManager<PrimitiveT> {
    private final com.google.crypto.tink.KeyTypeManager<KeyProtoT> keyTypeManager;
    private final java.lang.Class<PrimitiveT> primitiveClass;

    public KeyManagerImpl(com.google.crypto.tink.KeyTypeManager<KeyProtoT> keyTypeManager, java.lang.Class<PrimitiveT> primitiveClass) {
        if (!keyTypeManager.supportedPrimitives().contains(primitiveClass) && !java.lang.Void.class.equals(primitiveClass)) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format("Given internalKeyMananger %s does not support primitive class %s", keyTypeManager.toString(), primitiveClass.getName()));
        }
        this.keyTypeManager = keyTypeManager;
        this.primitiveClass = primitiveClass;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static <CastedT> CastedT castOrThrowSecurityException(java.lang.Object objectToCast, java.lang.String exceptionText, java.lang.Class<CastedT> classObject) throws java.security.GeneralSecurityException {
        if (!classObject.isInstance(objectToCast)) {
            throw new java.security.GeneralSecurityException(exceptionText);
        }
        return objectToCast;
    }

    @Override // com.google.crypto.tink.KeyManager
    public final PrimitiveT getPrimitive(com.google.crypto.tink.shaded.protobuf.ByteString serializedKey) throws java.security.GeneralSecurityException {
        try {
            return validateKeyAndGetPrimitive(this.keyTypeManager.parseKey(serializedKey));
        } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
            throw new java.security.GeneralSecurityException("Failures parsing proto of type " + this.keyTypeManager.getKeyClass().getName(), e);
        }
    }

    @Override // com.google.crypto.tink.KeyManager
    public final PrimitiveT getPrimitive(com.google.crypto.tink.shaded.protobuf.MessageLite key) throws java.security.GeneralSecurityException {
        return validateKeyAndGetPrimitive((com.google.crypto.tink.shaded.protobuf.MessageLite) castOrThrowSecurityException(key, "Expected proto of type " + this.keyTypeManager.getKeyClass().getName(), this.keyTypeManager.getKeyClass()));
    }

    @Override // com.google.crypto.tink.KeyManager
    public final com.google.crypto.tink.shaded.protobuf.MessageLite newKey(com.google.crypto.tink.shaded.protobuf.ByteString serializedKeyFormat) throws java.security.GeneralSecurityException {
        try {
            return keyFactoryHelper().parseValidateCreate(serializedKeyFormat);
        } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
            throw new java.security.GeneralSecurityException("Failures parsing proto of type " + this.keyTypeManager.keyFactory().getKeyFormatClass().getName(), e);
        }
    }

    @Override // com.google.crypto.tink.KeyManager
    public final com.google.crypto.tink.shaded.protobuf.MessageLite newKey(com.google.crypto.tink.shaded.protobuf.MessageLite keyFormat) throws java.security.GeneralSecurityException {
        return keyFactoryHelper().castValidateCreate(keyFormat);
    }

    @Override // com.google.crypto.tink.KeyManager
    public final boolean doesSupport(java.lang.String typeUrl) {
        return typeUrl.equals(getKeyType());
    }

    @Override // com.google.crypto.tink.KeyManager
    public final java.lang.String getKeyType() {
        return this.keyTypeManager.getKeyType();
    }

    @Override // com.google.crypto.tink.KeyManager
    public int getVersion() {
        return this.keyTypeManager.getVersion();
    }

    @Override // com.google.crypto.tink.KeyManager
    public final com.google.crypto.tink.proto.KeyData newKeyData(com.google.crypto.tink.shaded.protobuf.ByteString serializedKeyFormat) throws java.security.GeneralSecurityException {
        try {
            return com.google.crypto.tink.proto.KeyData.newBuilder().setTypeUrl(getKeyType()).setValue(keyFactoryHelper().parseValidateCreate(serializedKeyFormat).toByteString()).setKeyMaterialType(this.keyTypeManager.keyMaterialType()).build();
        } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
            throw new java.security.GeneralSecurityException("Unexpected proto", e);
        }
    }

    @Override // com.google.crypto.tink.KeyManager
    public final java.lang.Class<PrimitiveT> getPrimitiveClass() {
        return this.primitiveClass;
    }

    private PrimitiveT validateKeyAndGetPrimitive(KeyProtoT keyprotot) throws java.security.GeneralSecurityException {
        if (java.lang.Void.class.equals(this.primitiveClass)) {
            throw new java.security.GeneralSecurityException("Cannot create a primitive for Void");
        }
        this.keyTypeManager.validateKey(keyprotot);
        return (PrimitiveT) this.keyTypeManager.getPrimitive(keyprotot, this.primitiveClass);
    }

    private static class KeyFactoryHelper<KeyFormatProtoT extends com.google.crypto.tink.shaded.protobuf.MessageLite, KeyProtoT extends com.google.crypto.tink.shaded.protobuf.MessageLite> {
        final com.google.crypto.tink.KeyTypeManager.KeyFactory<KeyFormatProtoT, KeyProtoT> keyFactory;

        KeyFactoryHelper(com.google.crypto.tink.KeyTypeManager.KeyFactory<KeyFormatProtoT, KeyProtoT> keyFactory) {
            this.keyFactory = keyFactory;
        }

        private KeyProtoT validateCreate(KeyFormatProtoT keyFormat) throws java.security.GeneralSecurityException {
            this.keyFactory.validateKeyFormat(keyFormat);
            return this.keyFactory.createKey(keyFormat);
        }

        KeyProtoT parseValidateCreate(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException, java.security.GeneralSecurityException {
            return (KeyProtoT) validateCreate(this.keyFactory.parseKeyFormat(byteString));
        }

        KeyProtoT castValidateCreate(com.google.crypto.tink.shaded.protobuf.MessageLite messageLite) throws java.security.GeneralSecurityException {
            return (KeyProtoT) validateCreate((com.google.crypto.tink.shaded.protobuf.MessageLite) com.google.crypto.tink.KeyManagerImpl.castOrThrowSecurityException(messageLite, "Expected proto of type " + this.keyFactory.getKeyFormatClass().getName(), this.keyFactory.getKeyFormatClass()));
        }
    }

    private com.google.crypto.tink.KeyManagerImpl.KeyFactoryHelper<?, KeyProtoT> keyFactoryHelper() {
        return new com.google.crypto.tink.KeyManagerImpl.KeyFactoryHelper<>(this.keyTypeManager.keyFactory());
    }
}
