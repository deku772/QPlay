package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class ExtensionSchemas {
    private static final com.google.crypto.tink.shaded.protobuf.ExtensionSchema<?> LITE_SCHEMA = new com.google.crypto.tink.shaded.protobuf.ExtensionSchemaLite();
    private static final com.google.crypto.tink.shaded.protobuf.ExtensionSchema<?> FULL_SCHEMA = loadSchemaForFullRuntime();

    ExtensionSchemas() {
    }

    private static com.google.crypto.tink.shaded.protobuf.ExtensionSchema<?> loadSchemaForFullRuntime() throws java.lang.ClassNotFoundException {
        try {
            java.lang.Class<?> clazz = java.lang.Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionSchemaFull");
            return (com.google.crypto.tink.shaded.protobuf.ExtensionSchema) clazz.getDeclaredConstructor(new java.lang.Class[0]).newInstance(new java.lang.Object[0]);
        } catch (java.lang.Exception e) {
            return null;
        }
    }

    static com.google.crypto.tink.shaded.protobuf.ExtensionSchema<?> lite() {
        return LITE_SCHEMA;
    }

    static com.google.crypto.tink.shaded.protobuf.ExtensionSchema<?> full() {
        com.google.crypto.tink.shaded.protobuf.ExtensionSchema<?> extensionSchema = FULL_SCHEMA;
        if (extensionSchema == null) {
            throw new java.lang.IllegalStateException("Protobuf runtime is not correctly loaded.");
        }
        return extensionSchema;
    }
}
