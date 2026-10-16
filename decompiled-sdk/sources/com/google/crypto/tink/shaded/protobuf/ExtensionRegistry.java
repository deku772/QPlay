package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class ExtensionRegistry extends com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite {
    static final com.google.crypto.tink.shaded.protobuf.ExtensionRegistry EMPTY_REGISTRY = new com.google.crypto.tink.shaded.protobuf.ExtensionRegistry(true);
    private final java.util.Map<java.lang.String, com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo> immutableExtensionsByName;
    private final java.util.Map<com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.DescriptorIntPair, com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo> immutableExtensionsByNumber;
    private final java.util.Map<java.lang.String, com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo> mutableExtensionsByName;
    private final java.util.Map<com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.DescriptorIntPair, com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo> mutableExtensionsByNumber;

    public static com.google.crypto.tink.shaded.protobuf.ExtensionRegistry newInstance() {
        return new com.google.crypto.tink.shaded.protobuf.ExtensionRegistry();
    }

    public static com.google.crypto.tink.shaded.protobuf.ExtensionRegistry getEmptyRegistry() {
        return EMPTY_REGISTRY;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite
    public com.google.crypto.tink.shaded.protobuf.ExtensionRegistry getUnmodifiable() {
        return new com.google.crypto.tink.shaded.protobuf.ExtensionRegistry(this);
    }

    public static final class ExtensionInfo {
        public final com.google.crypto.tink.shaded.protobuf.Message defaultInstance;
        public final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor;

        /* synthetic */ ExtensionInfo(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor x0, com.google.crypto.tink.shaded.protobuf.Message x1, com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.AnonymousClass1 x2) {
            this(x0, x1);
        }

        private ExtensionInfo(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor) {
            this.descriptor = descriptor;
            this.defaultInstance = null;
        }

        private ExtensionInfo(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor, final com.google.crypto.tink.shaded.protobuf.Message defaultInstance) {
            this.descriptor = descriptor;
            this.defaultInstance = defaultInstance;
        }
    }

    @java.lang.Deprecated
    public com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo findExtensionByName(final java.lang.String fullName) {
        return findImmutableExtensionByName(fullName);
    }

    public com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo findImmutableExtensionByName(final java.lang.String fullName) {
        return this.immutableExtensionsByName.get(fullName);
    }

    public com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo findMutableExtensionByName(final java.lang.String fullName) {
        return this.mutableExtensionsByName.get(fullName);
    }

    @java.lang.Deprecated
    public com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo findExtensionByNumber(final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor containingType, final int fieldNumber) {
        return findImmutableExtensionByNumber(containingType, fieldNumber);
    }

    public com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo findImmutableExtensionByNumber(final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor containingType, final int fieldNumber) {
        return this.immutableExtensionsByNumber.get(new com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.DescriptorIntPair(containingType, fieldNumber));
    }

    public com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo findMutableExtensionByNumber(final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor containingType, final int fieldNumber) {
        return this.mutableExtensionsByNumber.get(new com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.DescriptorIntPair(containingType, fieldNumber));
    }

    public java.util.Set<com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo> getAllMutableExtensionsByExtendedType(final java.lang.String fullName) {
        java.util.HashSet<com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo> extensions = new java.util.HashSet<>();
        for (com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.DescriptorIntPair pair : this.mutableExtensionsByNumber.keySet()) {
            if (pair.descriptor.getFullName().equals(fullName)) {
                extensions.add(this.mutableExtensionsByNumber.get(pair));
            }
        }
        return extensions;
    }

    public java.util.Set<com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo> getAllImmutableExtensionsByExtendedType(final java.lang.String fullName) {
        java.util.HashSet<com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo> extensions = new java.util.HashSet<>();
        for (com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.DescriptorIntPair pair : this.immutableExtensionsByNumber.keySet()) {
            if (pair.descriptor.getFullName().equals(fullName)) {
                extensions.add(this.immutableExtensionsByNumber.get(pair));
            }
        }
        return extensions;
    }

    public void add(final com.google.crypto.tink.shaded.protobuf.Extension<?, ?> extension) {
        if (extension.getExtensionType() != com.google.crypto.tink.shaded.protobuf.Extension.ExtensionType.IMMUTABLE && extension.getExtensionType() != com.google.crypto.tink.shaded.protobuf.Extension.ExtensionType.MUTABLE) {
            return;
        }
        add(newExtensionInfo(extension), extension.getExtensionType());
    }

    public void add(final com.google.crypto.tink.shaded.protobuf.GeneratedMessage.GeneratedExtension<?, ?> extension) {
        add((com.google.crypto.tink.shaded.protobuf.Extension<?, ?>) extension);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo newExtensionInfo(com.google.crypto.tink.shaded.protobuf.Extension<?, ?> extension) {
        com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.AnonymousClass1 anonymousClass1 = null;
        java.lang.Object[] objArr = 0;
        java.lang.Object[] objArr2 = 0;
        if (extension.getDescriptor().getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
            if (extension.getMessageDefaultInstance() == null) {
                throw new java.lang.IllegalStateException("Registered message-type extension had null default instance: " + extension.getDescriptor().getFullName());
            }
            return new com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo(extension.getDescriptor(), extension.getMessageDefaultInstance(), anonymousClass1);
        }
        return new com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo(extension.getDescriptor(), objArr2 == true ? 1 : 0, objArr == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void add(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor fieldDescriptor) {
        if (fieldDescriptor.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
            throw new java.lang.IllegalArgumentException("ExtensionRegistry.add() must be provided a default instance when adding an embedded message extension.");
        }
        com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo extensionInfo = new com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo(fieldDescriptor, null, 0 == true ? 1 : 0);
        add(extensionInfo, com.google.crypto.tink.shaded.protobuf.Extension.ExtensionType.IMMUTABLE);
        add(extensionInfo, com.google.crypto.tink.shaded.protobuf.Extension.ExtensionType.MUTABLE);
    }

    public void add(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor type, final com.google.crypto.tink.shaded.protobuf.Message defaultInstance) {
        if (type.getJavaType() != com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
            throw new java.lang.IllegalArgumentException("ExtensionRegistry.add() provided a default instance for a non-message extension.");
        }
        add(new com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo(type, defaultInstance, null), com.google.crypto.tink.shaded.protobuf.Extension.ExtensionType.IMMUTABLE);
    }

    private ExtensionRegistry() {
        this.immutableExtensionsByName = new java.util.HashMap();
        this.mutableExtensionsByName = new java.util.HashMap();
        this.immutableExtensionsByNumber = new java.util.HashMap();
        this.mutableExtensionsByNumber = new java.util.HashMap();
    }

    private ExtensionRegistry(com.google.crypto.tink.shaded.protobuf.ExtensionRegistry other) {
        super(other);
        this.immutableExtensionsByName = java.util.Collections.unmodifiableMap(other.immutableExtensionsByName);
        this.mutableExtensionsByName = java.util.Collections.unmodifiableMap(other.mutableExtensionsByName);
        this.immutableExtensionsByNumber = java.util.Collections.unmodifiableMap(other.immutableExtensionsByNumber);
        this.mutableExtensionsByNumber = java.util.Collections.unmodifiableMap(other.mutableExtensionsByNumber);
    }

    ExtensionRegistry(boolean empty) {
        super(EMPTY_REGISTRY_LITE);
        this.immutableExtensionsByName = java.util.Collections.emptyMap();
        this.mutableExtensionsByName = java.util.Collections.emptyMap();
        this.immutableExtensionsByNumber = java.util.Collections.emptyMap();
        this.mutableExtensionsByNumber = java.util.Collections.emptyMap();
    }

    private void add(final com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo extension, final com.google.crypto.tink.shaded.protobuf.Extension.ExtensionType extensionType) {
        java.util.Map<java.lang.String, com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo> extensionsByName;
        java.util.Map<com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.DescriptorIntPair, com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.ExtensionInfo> extensionsByNumber;
        if (!extension.descriptor.isExtension()) {
            throw new java.lang.IllegalArgumentException("ExtensionRegistry.add() was given a FieldDescriptor for a regular (non-extension) field.");
        }
        int i = com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.AnonymousClass1.$SwitchMap$com$google$protobuf$Extension$ExtensionType[extensionType.ordinal()];
        if (i == 1) {
            extensionsByName = this.immutableExtensionsByName;
            extensionsByNumber = this.immutableExtensionsByNumber;
        } else if (i == 2) {
            extensionsByName = this.mutableExtensionsByName;
            extensionsByNumber = this.mutableExtensionsByNumber;
        } else {
            return;
        }
        extensionsByName.put(extension.descriptor.getFullName(), extension);
        extensionsByNumber.put(new com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.DescriptorIntPair(extension.descriptor.getContainingType(), extension.descriptor.getNumber()), extension);
        com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field = extension.descriptor;
        if (field.getContainingType().getOptions().getMessageSetWireFormat() && field.getType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.MESSAGE && field.isOptional() && field.getExtensionScope() == field.getMessageType()) {
            extensionsByName.put(field.getMessageType().getFullName(), extension);
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.ExtensionRegistry$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$Extension$ExtensionType;

        static {
            int[] iArr = new int[com.google.crypto.tink.shaded.protobuf.Extension.ExtensionType.values().length];
            $SwitchMap$com$google$protobuf$Extension$ExtensionType = iArr;
            try {
                iArr[com.google.crypto.tink.shaded.protobuf.Extension.ExtensionType.IMMUTABLE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$protobuf$Extension$ExtensionType[com.google.crypto.tink.shaded.protobuf.Extension.ExtensionType.MUTABLE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
        }
    }

    private static final class DescriptorIntPair {
        private final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor;
        private final int number;

        DescriptorIntPair(final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor, final int number) {
            this.descriptor = descriptor;
            this.number = number;
        }

        public int hashCode() {
            return (this.descriptor.hashCode() * 65535) + this.number;
        }

        public boolean equals(final java.lang.Object obj) {
            if (!(obj instanceof com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.DescriptorIntPair)) {
                return false;
            }
            com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.DescriptorIntPair other = (com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.DescriptorIntPair) obj;
            return this.descriptor == other.descriptor && this.number == other.number;
        }
    }
}
