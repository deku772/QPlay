package com.google.crypto.tink;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class KeyTypeManager<KeyProtoT extends com.google.crypto.tink.shaded.protobuf.MessageLite> {
    private final java.lang.Class<KeyProtoT> clazz;
    private final java.util.Map<java.lang.Class<?>, com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<?, KeyProtoT>> factories;
    private final java.lang.Class<?> firstPrimitiveClass;

    public abstract java.lang.String getKeyType();

    public abstract int getVersion();

    public abstract com.google.crypto.tink.proto.KeyData.KeyMaterialType keyMaterialType();

    public abstract KeyProtoT parseKey(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

    public abstract void validateKey(KeyProtoT keyProto) throws java.security.GeneralSecurityException;

    /* JADX INFO: Access modifiers changed from: protected */
    public static abstract class PrimitiveFactory<PrimitiveT, KeyT> {
        private final java.lang.Class<PrimitiveT> clazz;

        public abstract PrimitiveT getPrimitive(KeyT key) throws java.security.GeneralSecurityException;

        public PrimitiveFactory(java.lang.Class<PrimitiveT> clazz) {
            this.clazz = clazz;
        }

        final java.lang.Class<PrimitiveT> getPrimitiveClass() {
            return this.clazz;
        }
    }

    @java.lang.SafeVarargs
    protected KeyTypeManager(java.lang.Class<KeyProtoT> clazz, com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<?, KeyProtoT>... factories) {
        this.clazz = clazz;
        java.util.Map<java.lang.Class<?>, com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<?, KeyProtoT>> factoriesMap = new java.util.HashMap<>();
        for (com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<?, KeyProtoT> factory : factories) {
            if (factoriesMap.containsKey(factory.getPrimitiveClass())) {
                throw new java.lang.IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + factory.getPrimitiveClass().getCanonicalName());
            }
            factoriesMap.put(factory.getPrimitiveClass(), factory);
        }
        if (factories.length > 0) {
            this.firstPrimitiveClass = factories[0].getPrimitiveClass();
        } else {
            this.firstPrimitiveClass = java.lang.Void.class;
        }
        this.factories = java.util.Collections.unmodifiableMap(factoriesMap);
    }

    public final java.lang.Class<KeyProtoT> getKeyClass() {
        return this.clazz;
    }

    public final <P> P getPrimitive(KeyProtoT keyprotot, java.lang.Class<P> cls) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.KeyTypeManager.PrimitiveFactory<?, KeyProtoT> primitiveFactory = this.factories.get(cls);
        if (primitiveFactory == null) {
            throw new java.lang.IllegalArgumentException("Requested primitive class " + cls.getCanonicalName() + " not supported.");
        }
        return (P) primitiveFactory.getPrimitive(keyprotot);
    }

    public final java.util.Set<java.lang.Class<?>> supportedPrimitives() {
        return this.factories.keySet();
    }

    final java.lang.Class<?> firstSupportedPrimitiveClass() {
        return this.firstPrimitiveClass;
    }

    public static abstract class KeyFactory<KeyFormatProtoT extends com.google.crypto.tink.shaded.protobuf.MessageLite, KeyT> {
        private final java.lang.Class<KeyFormatProtoT> clazz;

        public abstract KeyT createKey(KeyFormatProtoT keyFormat) throws java.security.GeneralSecurityException;

        public abstract KeyFormatProtoT parseKeyFormat(com.google.crypto.tink.shaded.protobuf.ByteString byteString) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

        public abstract void validateKeyFormat(KeyFormatProtoT keyFormatProto) throws java.security.GeneralSecurityException;

        public KeyFactory(java.lang.Class<KeyFormatProtoT> clazz) {
            this.clazz = clazz;
        }

        public static final class KeyFormat<KeyFormatProtoT> {
            public KeyFormatProtoT keyFormat;
            public com.google.crypto.tink.KeyTemplate.OutputPrefixType outputPrefixType;

            public KeyFormat(KeyFormatProtoT keyFormat, com.google.crypto.tink.KeyTemplate.OutputPrefixType outputPrefixType) {
                this.keyFormat = keyFormat;
                this.outputPrefixType = outputPrefixType;
            }
        }

        public final java.lang.Class<KeyFormatProtoT> getKeyFormatClass() {
            return this.clazz;
        }

        public KeyT deriveKey(KeyFormatProtoT keyFormat, java.io.InputStream pseudoRandomness) throws java.security.GeneralSecurityException {
            throw new java.security.GeneralSecurityException("deriveKey not implemented for key of type " + this.clazz);
        }

        public java.util.Map<java.lang.String, com.google.crypto.tink.KeyTypeManager.KeyFactory.KeyFormat<KeyFormatProtoT>> keyFormats() throws java.security.GeneralSecurityException {
            return java.util.Collections.emptyMap();
        }
    }

    public com.google.crypto.tink.KeyTypeManager.KeyFactory<?, KeyProtoT> keyFactory() {
        throw new java.lang.UnsupportedOperationException("Creating keys is not supported.");
    }
}
