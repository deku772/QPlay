package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class ExtensionRegistryLite {
    static final java.lang.String EXTENSION_CLASS_NAME = "com.google.crypto.tink.shaded.protobuf.Extension";
    private static volatile com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite emptyRegistry;
    private final java.util.Map<com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.ObjectIntPair, com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.GeneratedExtension<?, ?>> extensionsByNumber;
    private static volatile boolean eagerlyParseMessageSets = false;
    private static boolean doFullRuntimeInheritanceCheck = true;
    static final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite EMPTY_REGISTRY_LITE = new com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite(true);

    private static class ExtensionClassHolder {
        static final java.lang.Class<?> INSTANCE = resolveExtensionClass();

        private ExtensionClassHolder() {
        }

        static java.lang.Class<?> resolveExtensionClass() {
            try {
                return java.lang.Class.forName(com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.EXTENSION_CLASS_NAME);
            } catch (java.lang.ClassNotFoundException e) {
                return null;
            }
        }
    }

    public static boolean isEagerlyParseMessageSets() {
        return eagerlyParseMessageSets;
    }

    public static void setEagerlyParseMessageSets(boolean isEagerlyParse) {
        eagerlyParseMessageSets = isEagerlyParse;
    }

    public static com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite newInstance() {
        if (doFullRuntimeInheritanceCheck) {
            return com.google.crypto.tink.shaded.protobuf.ExtensionRegistryFactory.create();
        }
        return new com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite();
    }

    public static com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite getEmptyRegistry() {
        com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistryLiteCreateEmpty;
        com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite result = emptyRegistry;
        if (result == null) {
            synchronized (com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.class) {
                result = emptyRegistry;
                if (result == null) {
                    if (doFullRuntimeInheritanceCheck) {
                        extensionRegistryLiteCreateEmpty = com.google.crypto.tink.shaded.protobuf.ExtensionRegistryFactory.createEmpty();
                    } else {
                        extensionRegistryLiteCreateEmpty = EMPTY_REGISTRY_LITE;
                    }
                    emptyRegistry = extensionRegistryLiteCreateEmpty;
                    result = extensionRegistryLiteCreateEmpty;
                }
            }
        }
        return result;
    }

    public com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite getUnmodifiable() {
        return new com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite(this);
    }

    public <ContainingType extends com.google.crypto.tink.shaded.protobuf.MessageLite> com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.GeneratedExtension<ContainingType, ?> findLiteExtensionByNumber(final ContainingType containingTypeDefaultInstance, final int fieldNumber) {
        return (com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.GeneratedExtension) this.extensionsByNumber.get(new com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.ObjectIntPair(containingTypeDefaultInstance, fieldNumber));
    }

    public final void add(final com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.GeneratedExtension<?, ?> extension) {
        this.extensionsByNumber.put(new com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.ObjectIntPair(extension.getContainingTypeDefaultInstance(), extension.getNumber()), extension);
    }

    public final void add(com.google.crypto.tink.shaded.protobuf.ExtensionLite<?, ?> extension) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        if (com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.GeneratedExtension.class.isAssignableFrom(extension.getClass())) {
            add((com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.GeneratedExtension<?, ?>) extension);
        }
        if (!doFullRuntimeInheritanceCheck || !com.google.crypto.tink.shaded.protobuf.ExtensionRegistryFactory.isFullRegistry(this)) {
            return;
        }
        try {
            getClass().getMethod("add", com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.ExtensionClassHolder.INSTANCE).invoke(this, extension);
        } catch (java.lang.Exception e) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format("Could not invoke ExtensionRegistry#add for %s", extension), e);
        }
    }

    ExtensionRegistryLite() {
        this.extensionsByNumber = new java.util.HashMap();
    }

    ExtensionRegistryLite(com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite other) {
        if (other == EMPTY_REGISTRY_LITE) {
            this.extensionsByNumber = java.util.Collections.emptyMap();
        } else {
            this.extensionsByNumber = java.util.Collections.unmodifiableMap(other.extensionsByNumber);
        }
    }

    ExtensionRegistryLite(boolean empty) {
        this.extensionsByNumber = java.util.Collections.emptyMap();
    }

    private static final class ObjectIntPair {
        private final int number;
        private final java.lang.Object object;

        ObjectIntPair(final java.lang.Object object, final int number) {
            this.object = object;
            this.number = number;
        }

        public int hashCode() {
            return (java.lang.System.identityHashCode(this.object) * 65535) + this.number;
        }

        public boolean equals(final java.lang.Object obj) {
            if (!(obj instanceof com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.ObjectIntPair)) {
                return false;
            }
            com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.ObjectIntPair other = (com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.ObjectIntPair) obj;
            return this.object == other.object && this.number == other.number;
        }
    }
}
