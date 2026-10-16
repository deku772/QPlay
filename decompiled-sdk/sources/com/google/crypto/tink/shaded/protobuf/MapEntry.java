package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class MapEntry<K, V> extends com.google.crypto.tink.shaded.protobuf.AbstractMessage {
    private volatile int cachedSerializedSize;
    private final K key;
    private final com.google.crypto.tink.shaded.protobuf.MapEntry.Metadata<K, V> metadata;
    private final V value;

    /* JADX INFO: Access modifiers changed from: private */
    static final class Metadata<K, V> extends com.google.crypto.tink.shaded.protobuf.MapEntryLite.Metadata<K, V> {
        public final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor;
        public final com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.MapEntry<K, V>> parser;

        public Metadata(com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor, com.google.crypto.tink.shaded.protobuf.MapEntry<K, V> defaultInstance, com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType keyType, com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType valueType) {
            super(keyType, ((com.google.crypto.tink.shaded.protobuf.MapEntry) defaultInstance).key, valueType, ((com.google.crypto.tink.shaded.protobuf.MapEntry) defaultInstance).value);
            this.descriptor = descriptor;
            this.parser = new com.google.crypto.tink.shaded.protobuf.AbstractParser<com.google.crypto.tink.shaded.protobuf.MapEntry<K, V>>() { // from class: com.google.crypto.tink.shaded.protobuf.MapEntry.Metadata.1
                @Override // com.google.crypto.tink.shaded.protobuf.Parser
                public com.google.crypto.tink.shaded.protobuf.MapEntry<K, V> parsePartialFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                    return new com.google.crypto.tink.shaded.protobuf.MapEntry<>(com.google.crypto.tink.shaded.protobuf.MapEntry.Metadata.this, input, extensionRegistry);
                }
            };
        }
    }

    private MapEntry(com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor, com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType keyType, K defaultKey, com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType valueType, V defaultValue) {
        this.cachedSerializedSize = -1;
        this.key = defaultKey;
        this.value = defaultValue;
        this.metadata = new com.google.crypto.tink.shaded.protobuf.MapEntry.Metadata<>(descriptor, this, keyType, valueType);
    }

    private MapEntry(com.google.crypto.tink.shaded.protobuf.MapEntry.Metadata metadata, K key, V value) {
        this.cachedSerializedSize = -1;
        this.key = key;
        this.value = value;
        this.metadata = metadata;
    }

    private MapEntry(com.google.crypto.tink.shaded.protobuf.MapEntry.Metadata<K, V> metadata, com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        this.cachedSerializedSize = -1;
        try {
            this.metadata = metadata;
            java.util.Map.Entry<K, V> entry = com.google.crypto.tink.shaded.protobuf.MapEntryLite.parseEntry(input, metadata, extensionRegistry);
            this.key = entry.getKey();
            this.value = entry.getValue();
        } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
            throw e.setUnfinishedMessage(this);
        } catch (java.io.IOException e2) {
            throw new com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
        }
    }

    public static <K, V> com.google.crypto.tink.shaded.protobuf.MapEntry<K, V> newDefaultInstance(com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor, com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType keyType, K defaultKey, com.google.crypto.tink.shaded.protobuf.WireFormat.FieldType valueType, V defaultValue) {
        return new com.google.crypto.tink.shaded.protobuf.MapEntry<>(descriptor, keyType, defaultKey, valueType, defaultValue);
    }

    public K getKey() {
        return this.key;
    }

    public V getValue() {
        return this.value;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageLite
    public int getSerializedSize() {
        if (this.cachedSerializedSize != -1) {
            return this.cachedSerializedSize;
        }
        int size = com.google.crypto.tink.shaded.protobuf.MapEntryLite.computeSerializedSize(this.metadata, this.key, this.value);
        this.cachedSerializedSize = size;
        return size;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageLite
    public void writeTo(com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException {
        com.google.crypto.tink.shaded.protobuf.MapEntryLite.writeTo(output, this.metadata, this.key, this.value);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
    public boolean isInitialized() {
        return isInitialized(this.metadata, this.value);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.MapEntry<K, V>> getParserForType() {
        return this.metadata.parser;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.MapEntry.Builder<K, V> newBuilderForType() {
        return new com.google.crypto.tink.shaded.protobuf.MapEntry.Builder<>(this.metadata);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.MapEntry.Builder<K, V> toBuilder() {
        return new com.google.crypto.tink.shaded.protobuf.MapEntry.Builder<>(this.metadata, this.key, this.value, true, true);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public com.google.crypto.tink.shaded.protobuf.MapEntry<K, V> getDefaultInstanceForType() {
        com.google.crypto.tink.shaded.protobuf.MapEntry.Metadata<K, V> metadata = this.metadata;
        return new com.google.crypto.tink.shaded.protobuf.MapEntry<>(metadata, metadata.defaultKey, this.metadata.defaultValue);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptorForType() {
        return this.metadata.descriptor;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> getAllFields() {
        java.util.TreeMap<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> result = new java.util.TreeMap<>();
        for (com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field : this.metadata.descriptor.getFields()) {
            if (hasField(field)) {
                result.put(field, getField(field));
            }
        }
        return java.util.Collections.unmodifiableMap(result);
    }

    private void checkFieldDescriptor(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
        if (field.getContainingType() != this.metadata.descriptor) {
            throw new java.lang.RuntimeException("Wrong FieldDescriptor \"" + field.getFullName() + "\" used in message \"" + this.metadata.descriptor.getFullName());
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public boolean hasField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
        checkFieldDescriptor(field);
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public java.lang.Object getField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
        checkFieldDescriptor(field);
        java.lang.Object result = field.getNumber() == 1 ? getKey() : getValue();
        if (field.getType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.ENUM) {
            return field.getEnumType().findValueByNumberCreatingIfUnknown(((java.lang.Integer) result).intValue());
        }
        return result;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public int getRepeatedFieldCount(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
        throw new java.lang.RuntimeException("There is no repeated field in a map entry message.");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public java.lang.Object getRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, int index) {
        throw new java.lang.RuntimeException("There is no repeated field in a map entry message.");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet getUnknownFields() {
        return com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.getDefaultInstance();
    }

    public static class Builder<K, V> extends com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder<com.google.crypto.tink.shaded.protobuf.MapEntry.Builder<K, V>> {
        private boolean hasKey;
        private boolean hasValue;
        private K key;
        private final com.google.crypto.tink.shaded.protobuf.MapEntry.Metadata<K, V> metadata;
        private V value;

        private Builder(com.google.crypto.tink.shaded.protobuf.MapEntry.Metadata<K, V> metadata) {
            this(metadata, metadata.defaultKey, metadata.defaultValue, false, false);
        }

        private Builder(com.google.crypto.tink.shaded.protobuf.MapEntry.Metadata<K, V> metadata, K key, V value, boolean hasKey, boolean hasValue) {
            this.metadata = metadata;
            this.key = key;
            this.value = value;
            this.hasKey = hasKey;
            this.hasValue = hasValue;
        }

        public K getKey() {
            return this.key;
        }

        public V getValue() {
            return this.value;
        }

        public com.google.crypto.tink.shaded.protobuf.MapEntry.Builder<K, V> setKey(K key) {
            this.key = key;
            this.hasKey = true;
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.MapEntry.Builder<K, V> clearKey() {
            this.key = this.metadata.defaultKey;
            this.hasKey = false;
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.MapEntry.Builder<K, V> setValue(V value) {
            this.value = value;
            this.hasValue = true;
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.MapEntry.Builder<K, V> clearValue() {
            this.value = this.metadata.defaultValue;
            this.hasValue = false;
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.MapEntry<K, V> build() {
            com.google.crypto.tink.shaded.protobuf.MapEntry<K, V> result = buildPartial();
            if (!result.isInitialized()) {
                throw newUninitializedMessageException((com.google.crypto.tink.shaded.protobuf.Message) result);
            }
            return result;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.MapEntry<K, V> buildPartial() {
            return new com.google.crypto.tink.shaded.protobuf.MapEntry<>(this.metadata, this.key, this.value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Message.Builder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptorForType() {
            return this.metadata.descriptor;
        }

        private void checkFieldDescriptor(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            if (field.getContainingType() != this.metadata.descriptor) {
                throw new java.lang.RuntimeException("Wrong FieldDescriptor \"" + field.getFullName() + "\" used in message \"" + this.metadata.descriptor.getFullName());
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Message.Builder newBuilderForField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            checkFieldDescriptor(field);
            if (field.getNumber() != 2 || field.getJavaType() != com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                throw new java.lang.RuntimeException("\"" + field.getFullName() + "\" is not a message value field.");
            }
            return ((com.google.crypto.tink.shaded.protobuf.Message) this.value).newBuilderForType();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.MapEntry.Builder<K, V> setField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
            checkFieldDescriptor(field);
            if (field.getNumber() == 1) {
                setKey(value);
            } else {
                if (field.getType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.ENUM) {
                    value = java.lang.Integer.valueOf(((com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor) value).getNumber());
                } else if (field.getType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.MESSAGE && value != null && !this.metadata.defaultValue.getClass().isInstance(value)) {
                    value = ((com.google.crypto.tink.shaded.protobuf.Message) this.metadata.defaultValue).toBuilder().mergeFrom((com.google.crypto.tink.shaded.protobuf.Message) value).build();
                }
                setValue(value);
            }
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.MapEntry.Builder<K, V> clearField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            checkFieldDescriptor(field);
            if (field.getNumber() == 1) {
                clearKey();
            } else {
                clearValue();
            }
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.MapEntry.Builder<K, V> setRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, int index, java.lang.Object value) {
            throw new java.lang.RuntimeException("There is no repeated field in a map entry message.");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.MapEntry.Builder<K, V> addRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
            throw new java.lang.RuntimeException("There is no repeated field in a map entry message.");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.MapEntry.Builder<K, V> setUnknownFields(com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields) {
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public com.google.crypto.tink.shaded.protobuf.MapEntry<K, V> getDefaultInstanceForType() {
            com.google.crypto.tink.shaded.protobuf.MapEntry.Metadata<K, V> metadata = this.metadata;
            return new com.google.crypto.tink.shaded.protobuf.MapEntry<>(metadata, metadata.defaultKey, this.metadata.defaultValue);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
        public boolean isInitialized() {
            return com.google.crypto.tink.shaded.protobuf.MapEntry.isInitialized(this.metadata, this.value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> getAllFields() {
            java.util.TreeMap<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> result = new java.util.TreeMap<>();
            for (com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field : this.metadata.descriptor.getFields()) {
                if (hasField(field)) {
                    result.put(field, getField(field));
                }
            }
            return java.util.Collections.unmodifiableMap(result);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public boolean hasField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            checkFieldDescriptor(field);
            return field.getNumber() == 1 ? this.hasKey : this.hasValue;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public java.lang.Object getField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            checkFieldDescriptor(field);
            java.lang.Object result = field.getNumber() == 1 ? getKey() : getValue();
            if (field.getType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.ENUM) {
                return field.getEnumType().findValueByNumberCreatingIfUnknown(((java.lang.Integer) result).intValue());
            }
            return result;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public int getRepeatedFieldCount(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            throw new java.lang.RuntimeException("There is no repeated field in a map entry message.");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public java.lang.Object getRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, int index) {
            throw new java.lang.RuntimeException("There is no repeated field in a map entry message.");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet getUnknownFields() {
            return com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.getDefaultInstance();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
        /* renamed from: clone */
        public com.google.crypto.tink.shaded.protobuf.MapEntry.Builder<K, V> mo0clone() {
            return new com.google.crypto.tink.shaded.protobuf.MapEntry.Builder<>(this.metadata, this.key, this.value, this.hasKey, this.hasValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <V> boolean isInitialized(com.google.crypto.tink.shaded.protobuf.MapEntry.Metadata metadata, V value) {
        if (metadata.valueType.getJavaType() == com.google.crypto.tink.shaded.protobuf.WireFormat.JavaType.MESSAGE) {
            return ((com.google.crypto.tink.shaded.protobuf.MessageLite) value).isInitialized();
        }
        return true;
    }

    final com.google.crypto.tink.shaded.protobuf.MapEntry.Metadata<K, V> getMetadata() {
        return this.metadata;
    }
}
