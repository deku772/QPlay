package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class ExtensionRegistryFactory {
    static final java.lang.Class<?> EXTENSION_REGISTRY_CLASS = reflectExtensionRegistry();
    static final java.lang.String FULL_REGISTRY_CLASS_NAME = "com.google.crypto.tink.shaded.protobuf.ExtensionRegistry";

    ExtensionRegistryFactory() {
    }

    static java.lang.Class<?> reflectExtensionRegistry() {
        try {
            return java.lang.Class.forName(FULL_REGISTRY_CLASS_NAME);
        } catch (java.lang.ClassNotFoundException e) {
            return null;
        }
    }

    public static com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite create() {
        com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite result = invokeSubclassFactory("newInstance");
        return result != null ? result : new com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite();
    }

    public static com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite createEmpty() {
        com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite result = invokeSubclassFactory("getEmptyRegistry");
        return result != null ? result : com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.EMPTY_REGISTRY_LITE;
    }

    static boolean isFullRegistry(com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite registry) {
        java.lang.Class<?> cls = EXTENSION_REGISTRY_CLASS;
        return cls != null && cls.isAssignableFrom(registry.getClass());
    }

    private static final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite invokeSubclassFactory(java.lang.String methodName) {
        java.lang.Class<?> cls = EXTENSION_REGISTRY_CLASS;
        if (cls == null) {
            return null;
        }
        try {
            return (com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite) cls.getDeclaredMethod(methodName, new java.lang.Class[0]).invoke(null, new java.lang.Object[0]);
        } catch (java.lang.Exception e) {
            return null;
        }
    }
}
