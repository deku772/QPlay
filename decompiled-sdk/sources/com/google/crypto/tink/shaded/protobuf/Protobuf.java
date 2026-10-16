package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class Protobuf {
    private static final com.google.crypto.tink.shaded.protobuf.Protobuf INSTANCE = new com.google.crypto.tink.shaded.protobuf.Protobuf();
    private final java.util.concurrent.ConcurrentMap<java.lang.Class<?>, com.google.crypto.tink.shaded.protobuf.Schema<?>> schemaCache = new java.util.concurrent.ConcurrentHashMap();
    private final com.google.crypto.tink.shaded.protobuf.SchemaFactory schemaFactory = new com.google.crypto.tink.shaded.protobuf.ManifestSchemaFactory();

    public static com.google.crypto.tink.shaded.protobuf.Protobuf getInstance() {
        return INSTANCE;
    }

    public <T> void writeTo(T message, com.google.crypto.tink.shaded.protobuf.Writer writer) throws java.io.IOException {
        schemaFor((com.google.crypto.tink.shaded.protobuf.Protobuf) message).writeTo(message, writer);
    }

    public <T> void mergeFrom(T message, com.google.crypto.tink.shaded.protobuf.Reader reader) throws java.io.IOException {
        mergeFrom(message, reader, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
    }

    public <T> void mergeFrom(T message, com.google.crypto.tink.shaded.protobuf.Reader reader, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        schemaFor((com.google.crypto.tink.shaded.protobuf.Protobuf) message).mergeFrom(message, reader, extensionRegistry);
    }

    public <T> void makeImmutable(T message) {
        schemaFor((com.google.crypto.tink.shaded.protobuf.Protobuf) message).makeImmutable(message);
    }

    <T> boolean isInitialized(T message) {
        return schemaFor((com.google.crypto.tink.shaded.protobuf.Protobuf) message).isInitialized(message);
    }

    public <T> com.google.crypto.tink.shaded.protobuf.Schema<T> schemaFor(java.lang.Class<T> cls) {
        com.google.crypto.tink.shaded.protobuf.Internal.checkNotNull(cls, "messageType");
        com.google.crypto.tink.shaded.protobuf.Schema<T> schema = (com.google.crypto.tink.shaded.protobuf.Schema) this.schemaCache.get(cls);
        if (schema == null) {
            com.google.crypto.tink.shaded.protobuf.Schema<T> schemaCreateSchema = this.schemaFactory.createSchema(cls);
            com.google.crypto.tink.shaded.protobuf.Schema<T> schema2 = (com.google.crypto.tink.shaded.protobuf.Schema<T>) registerSchema(cls, schemaCreateSchema);
            if (schema2 != null) {
                return schema2;
            }
            return schemaCreateSchema;
        }
        return schema;
    }

    public <T> com.google.crypto.tink.shaded.protobuf.Schema<T> schemaFor(T message) {
        return schemaFor((java.lang.Class) message.getClass());
    }

    public com.google.crypto.tink.shaded.protobuf.Schema<?> registerSchema(java.lang.Class<?> messageType, com.google.crypto.tink.shaded.protobuf.Schema<?> schema) {
        com.google.crypto.tink.shaded.protobuf.Internal.checkNotNull(messageType, "messageType");
        com.google.crypto.tink.shaded.protobuf.Internal.checkNotNull(schema, "schema");
        return this.schemaCache.putIfAbsent(messageType, schema);
    }

    public com.google.crypto.tink.shaded.protobuf.Schema<?> registerSchemaOverride(java.lang.Class<?> messageType, com.google.crypto.tink.shaded.protobuf.Schema<?> schema) {
        com.google.crypto.tink.shaded.protobuf.Internal.checkNotNull(messageType, "messageType");
        com.google.crypto.tink.shaded.protobuf.Internal.checkNotNull(schema, "schema");
        return this.schemaCache.put(messageType, schema);
    }

    private Protobuf() {
    }

    int getTotalSchemaSize() {
        int result = 0;
        for (com.google.crypto.tink.shaded.protobuf.Schema<?> schema : this.schemaCache.values()) {
            if (schema instanceof com.google.crypto.tink.shaded.protobuf.MessageSchema) {
                result += ((com.google.crypto.tink.shaded.protobuf.MessageSchema) schema).getSchemaSize();
            }
        }
        return result;
    }
}
