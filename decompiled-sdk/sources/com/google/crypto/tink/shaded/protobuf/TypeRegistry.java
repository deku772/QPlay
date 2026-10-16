package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class TypeRegistry {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(com.google.crypto.tink.shaded.protobuf.TypeRegistry.class.getName());
    private final java.util.Map<java.lang.String, com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor> types;

    private static class EmptyTypeRegistryHolder {
        private static final com.google.crypto.tink.shaded.protobuf.TypeRegistry EMPTY = new com.google.crypto.tink.shaded.protobuf.TypeRegistry(java.util.Collections.emptyMap());

        private EmptyTypeRegistryHolder() {
        }
    }

    public static com.google.crypto.tink.shaded.protobuf.TypeRegistry getEmptyTypeRegistry() {
        return com.google.crypto.tink.shaded.protobuf.TypeRegistry.EmptyTypeRegistryHolder.EMPTY;
    }

    public static com.google.crypto.tink.shaded.protobuf.TypeRegistry.Builder newBuilder() {
        return new com.google.crypto.tink.shaded.protobuf.TypeRegistry.Builder();
    }

    public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor find(java.lang.String name) {
        return this.types.get(name);
    }

    public final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptorForTypeUrl(java.lang.String typeUrl) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return find(getTypeName(typeUrl));
    }

    TypeRegistry(java.util.Map<java.lang.String, com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor> types) {
        this.types = types;
    }

    private static java.lang.String getTypeName(java.lang.String typeUrl) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        java.lang.String[] parts = typeUrl.split("/");
        if (parts.length == 1) {
            throw new com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException("Invalid type url found: " + typeUrl);
        }
        return parts[parts.length - 1];
    }

    public static final class Builder {
        private final java.util.Set<java.lang.String> files;
        private java.util.Map<java.lang.String, com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor> types;

        private Builder() {
            this.files = new java.util.HashSet();
            this.types = new java.util.HashMap();
        }

        public com.google.crypto.tink.shaded.protobuf.TypeRegistry.Builder add(com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor messageType) {
            if (this.types == null) {
                throw new java.lang.IllegalStateException("A TypeRegistry.Builder can only be used once.");
            }
            addFile(messageType.getFile());
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.TypeRegistry.Builder add(java.lang.Iterable<com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor> messageTypes) {
            if (this.types == null) {
                throw new java.lang.IllegalStateException("A TypeRegistry.Builder can only be used once.");
            }
            for (com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor type : messageTypes) {
                addFile(type.getFile());
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.TypeRegistry build() {
            com.google.crypto.tink.shaded.protobuf.TypeRegistry result = new com.google.crypto.tink.shaded.protobuf.TypeRegistry(this.types);
            this.types = null;
            return result;
        }

        private void addFile(com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor file) {
            if (!this.files.add(file.getFullName())) {
                return;
            }
            for (com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor dependency : file.getDependencies()) {
                addFile(dependency);
            }
            for (com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor message : file.getMessageTypes()) {
                addMessage(message);
            }
        }

        private void addMessage(com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor message) {
            for (com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor nestedType : message.getNestedTypes()) {
                addMessage(nestedType);
            }
            if (this.types.containsKey(message.getFullName())) {
                com.google.crypto.tink.shaded.protobuf.TypeRegistry.logger.warning("Type " + message.getFullName() + " is added multiple times.");
            } else {
                this.types.put(message.getFullName(), message);
            }
        }
    }
}
