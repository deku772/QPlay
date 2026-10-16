package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class MapFieldSchemas {
    private static final com.google.crypto.tink.shaded.protobuf.MapFieldSchema FULL_SCHEMA = loadSchemaForFullRuntime();
    private static final com.google.crypto.tink.shaded.protobuf.MapFieldSchema LITE_SCHEMA = new com.google.crypto.tink.shaded.protobuf.MapFieldSchemaLite();

    MapFieldSchemas() {
    }

    static com.google.crypto.tink.shaded.protobuf.MapFieldSchema full() {
        return FULL_SCHEMA;
    }

    static com.google.crypto.tink.shaded.protobuf.MapFieldSchema lite() {
        return LITE_SCHEMA;
    }

    private static com.google.crypto.tink.shaded.protobuf.MapFieldSchema loadSchemaForFullRuntime() throws java.lang.ClassNotFoundException {
        try {
            java.lang.Class<?> clazz = java.lang.Class.forName("com.google.crypto.tink.shaded.protobuf.MapFieldSchemaFull");
            return (com.google.crypto.tink.shaded.protobuf.MapFieldSchema) clazz.getDeclaredConstructor(new java.lang.Class[0]).newInstance(new java.lang.Object[0]);
        } catch (java.lang.Exception e) {
            return null;
        }
    }
}
