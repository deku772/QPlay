package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class NewInstanceSchemas {
    private static final com.google.crypto.tink.shaded.protobuf.NewInstanceSchema FULL_SCHEMA = loadSchemaForFullRuntime();
    private static final com.google.crypto.tink.shaded.protobuf.NewInstanceSchema LITE_SCHEMA = new com.google.crypto.tink.shaded.protobuf.NewInstanceSchemaLite();

    NewInstanceSchemas() {
    }

    static com.google.crypto.tink.shaded.protobuf.NewInstanceSchema full() {
        return FULL_SCHEMA;
    }

    static com.google.crypto.tink.shaded.protobuf.NewInstanceSchema lite() {
        return LITE_SCHEMA;
    }

    private static com.google.crypto.tink.shaded.protobuf.NewInstanceSchema loadSchemaForFullRuntime() throws java.lang.ClassNotFoundException {
        try {
            java.lang.Class<?> clazz = java.lang.Class.forName("com.google.crypto.tink.shaded.protobuf.NewInstanceSchemaFull");
            return (com.google.crypto.tink.shaded.protobuf.NewInstanceSchema) clazz.getDeclaredConstructor(new java.lang.Class[0]).newInstance(new java.lang.Object[0]);
        } catch (java.lang.Exception e) {
            return null;
        }
    }
}
