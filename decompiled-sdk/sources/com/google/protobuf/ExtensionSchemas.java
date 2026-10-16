package com.google.protobuf;

@com.google.protobuf.CheckReturnValue
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class ExtensionSchemas {
    private static final com.google.protobuf.ExtensionSchema<?> LITE_SCHEMA = new com.google.protobuf.ExtensionSchemaLite();
    private static final com.google.protobuf.ExtensionSchema<?> FULL_SCHEMA = loadSchemaForFullRuntime();

    ExtensionSchemas() {
    }

    private static com.google.protobuf.ExtensionSchema<?> loadSchemaForFullRuntime() throws java.lang.ClassNotFoundException {
        try {
            java.lang.Class<?> clazz = java.lang.Class.forName("com.google.protobuf.ExtensionSchemaFull");
            return (com.google.protobuf.ExtensionSchema) clazz.getDeclaredConstructor(new java.lang.Class[0]).newInstance(new java.lang.Object[0]);
        } catch (java.lang.Exception e) {
            return null;
        }
    }

    static com.google.protobuf.ExtensionSchema<?> lite() {
        return LITE_SCHEMA;
    }

    static com.google.protobuf.ExtensionSchema<?> full() {
        com.google.protobuf.ExtensionSchema<?> extensionSchema = FULL_SCHEMA;
        if (extensionSchema == null) {
            throw new java.lang.IllegalStateException("Protobuf runtime is not correctly loaded.");
        }
        return extensionSchema;
    }
}
