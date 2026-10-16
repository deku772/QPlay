package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class AbstractMessage extends com.google.crypto.tink.shaded.protobuf.AbstractMessageLite implements com.google.crypto.tink.shaded.protobuf.Message {
    protected int memoizedSize = -1;

    /* JADX INFO: Access modifiers changed from: protected */
    public interface BuilderParent {
        void markDirty();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
    public boolean isInitialized() {
        return com.google.crypto.tink.shaded.protobuf.MessageReflection.isInitialized(this);
    }

    protected com.google.crypto.tink.shaded.protobuf.Message.Builder newBuilderForType(com.google.crypto.tink.shaded.protobuf.AbstractMessage.BuilderParent parent) {
        throw new java.lang.UnsupportedOperationException("Nested builder is not supported for this type.");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public java.util.List<java.lang.String> findInitializationErrors() {
        return com.google.crypto.tink.shaded.protobuf.MessageReflection.findMissingFields(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public java.lang.String getInitializationErrorString() {
        return com.google.crypto.tink.shaded.protobuf.MessageReflection.delimitWithCommas(findInitializationErrors());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public boolean hasOneof(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
        throw new java.lang.UnsupportedOperationException("hasOneof() is not implemented.");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor getOneofFieldDescriptor(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
        throw new java.lang.UnsupportedOperationException("getOneofFieldDescriptor() is not implemented.");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Message
    public final java.lang.String toString() {
        return com.google.crypto.tink.shaded.protobuf.TextFormat.printer().printToString(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    public void writeTo(final com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException {
        com.google.crypto.tink.shaded.protobuf.MessageReflection.writeMessageTo(this, getAllFields(), output, false);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite
    int getMemoizedSerializedSize() {
        return this.memoizedSize;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite
    void setMemoizedSerializedSize(int size) {
        this.memoizedSize = size;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    public int getSerializedSize() {
        int size = this.memoizedSize;
        if (size != -1) {
            return size;
        }
        int serializedSize = com.google.crypto.tink.shaded.protobuf.MessageReflection.getSerializedSize(this, getAllFields());
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Message
    public boolean equals(final java.lang.Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof com.google.crypto.tink.shaded.protobuf.Message)) {
            return false;
        }
        com.google.crypto.tink.shaded.protobuf.Message otherMessage = (com.google.crypto.tink.shaded.protobuf.Message) other;
        if (getDescriptorForType() != otherMessage.getDescriptorForType()) {
            return false;
        }
        return compareFields(getAllFields(), otherMessage.getAllFields()) && getUnknownFields().equals(otherMessage.getUnknownFields());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Message
    public int hashCode() {
        int hash = this.memoizedHashCode;
        if (hash == 0) {
            int hash2 = (hashFields((41 * 19) + getDescriptorForType().hashCode(), getAllFields()) * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = hash2;
            return hash2;
        }
        return hash;
    }

    private static com.google.crypto.tink.shaded.protobuf.ByteString toByteString(java.lang.Object value) {
        if (value instanceof byte[]) {
            return com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom((byte[]) value);
        }
        return (com.google.crypto.tink.shaded.protobuf.ByteString) value;
    }

    private static boolean compareBytes(java.lang.Object a, java.lang.Object b) {
        if ((a instanceof byte[]) && (b instanceof byte[])) {
            return java.util.Arrays.equals((byte[]) a, (byte[]) b);
        }
        return toByteString(a).equals(toByteString(b));
    }

    private static java.util.Map convertMapEntryListToMap(java.util.List list) {
        if (list.isEmpty()) {
            return java.util.Collections.emptyMap();
        }
        java.util.Map result = new java.util.HashMap();
        java.util.Iterator iterator = list.iterator();
        com.google.crypto.tink.shaded.protobuf.Message entry = (com.google.crypto.tink.shaded.protobuf.Message) iterator.next();
        com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor = entry.getDescriptorForType();
        com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor key = descriptor.findFieldByName("key");
        com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor value = descriptor.findFieldByName("value");
        java.lang.Object fieldValue = entry.getField(value);
        if (fieldValue instanceof com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor) {
            fieldValue = java.lang.Integer.valueOf(((com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor) fieldValue).getNumber());
        }
        result.put(entry.getField(key), fieldValue);
        while (iterator.hasNext()) {
            com.google.crypto.tink.shaded.protobuf.Message entry2 = (com.google.crypto.tink.shaded.protobuf.Message) iterator.next();
            java.lang.Object fieldValue2 = entry2.getField(value);
            if (fieldValue2 instanceof com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor) {
                fieldValue2 = java.lang.Integer.valueOf(((com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor) fieldValue2).getNumber());
            }
            result.put(entry2.getField(key), fieldValue2);
        }
        return result;
    }

    private static boolean compareMapField(java.lang.Object a, java.lang.Object b) {
        java.util.Map ma = convertMapEntryListToMap((java.util.List) a);
        java.util.Map mb = convertMapEntryListToMap((java.util.List) b);
        return com.google.crypto.tink.shaded.protobuf.MapFieldLite.equals(ma, mb);
    }

    static boolean compareFields(java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> a, java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> b) {
        if (a.size() != b.size()) {
            return false;
        }
        for (com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor descriptor : a.keySet()) {
            if (!b.containsKey(descriptor)) {
                return false;
            }
            java.lang.Object value1 = a.get(descriptor);
            java.lang.Object value2 = b.get(descriptor);
            if (descriptor.getType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.BYTES) {
                if (descriptor.isRepeated()) {
                    java.util.List list1 = (java.util.List) value1;
                    java.util.List list2 = (java.util.List) value2;
                    if (list1.size() != list2.size()) {
                        return false;
                    }
                    for (int i = 0; i < list1.size(); i++) {
                        if (!compareBytes(list1.get(i), list2.get(i))) {
                            return false;
                        }
                    }
                } else if (!compareBytes(value1, value2)) {
                    return false;
                }
            } else if (descriptor.isMapField()) {
                if (!compareMapField(value1, value2)) {
                    return false;
                }
            } else if (!value1.equals(value2)) {
                return false;
            }
        }
        return true;
    }

    private static int hashMapField(java.lang.Object value) {
        return com.google.crypto.tink.shaded.protobuf.MapFieldLite.calculateHashCodeForMap(convertMapEntryListToMap((java.util.List) value));
    }

    protected static int hashFields(int hash, java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> map) {
        for (java.util.Map.Entry<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> entry : map.entrySet()) {
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field = entry.getKey();
            java.lang.Object value = entry.getValue();
            int hash2 = (hash * 37) + field.getNumber();
            if (field.isMapField()) {
                hash = (hash2 * 53) + hashMapField(value);
            } else if (field.getType() != com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.ENUM) {
                hash = (hash2 * 53) + value.hashCode();
            } else if (field.isRepeated()) {
                java.util.List<? extends com.google.crypto.tink.shaded.protobuf.Internal.EnumLite> list = (java.util.List) value;
                hash = (hash2 * 53) + com.google.crypto.tink.shaded.protobuf.Internal.hashEnumList(list);
            } else {
                hash = (hash2 * 53) + com.google.crypto.tink.shaded.protobuf.Internal.hashEnum((com.google.crypto.tink.shaded.protobuf.Internal.EnumLite) value);
            }
        }
        return hash;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite
    com.google.crypto.tink.shaded.protobuf.UninitializedMessageException newUninitializedMessageException() {
        return com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder.newUninitializedMessageException((com.google.crypto.tink.shaded.protobuf.Message) this);
    }

    public static abstract class Builder<BuilderType extends com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder<BuilderType>> extends com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder implements com.google.crypto.tink.shaded.protobuf.Message.Builder {
        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
        /* renamed from: clone */
        public BuilderType mo0clone() {
            throw new java.lang.UnsupportedOperationException("clone() should be implemented in subclasses.");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public boolean hasOneof(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
            throw new java.lang.UnsupportedOperationException("hasOneof() is not implemented.");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor getOneofFieldDescriptor(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
            throw new java.lang.UnsupportedOperationException("getOneofFieldDescriptor() is not implemented.");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType clearOneof(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
            throw new java.lang.UnsupportedOperationException("clearOneof() is not implemented.");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType clear() {
            for (java.util.Map.Entry<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> entry : getAllFields().entrySet()) {
                clearField(entry.getKey());
            }
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public java.util.List<java.lang.String> findInitializationErrors() {
            return com.google.crypto.tink.shaded.protobuf.MessageReflection.findMissingFields(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public java.lang.String getInitializationErrorString() {
            return com.google.crypto.tink.shaded.protobuf.MessageReflection.delimitWithCommas(findInitializationErrors());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
        public BuilderType internalMergeFrom(com.google.crypto.tink.shaded.protobuf.AbstractMessageLite abstractMessageLite) {
            return (BuilderType) mergeFrom((com.google.crypto.tink.shaded.protobuf.Message) abstractMessageLite);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType mergeFrom(com.google.crypto.tink.shaded.protobuf.Message message) {
            return (BuilderType) mergeFrom(message, message.getAllFields());
        }

        BuilderType mergeFrom(final com.google.crypto.tink.shaded.protobuf.Message other, java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> allFields) {
            if (other.getDescriptorForType() != getDescriptorForType()) {
                throw new java.lang.IllegalArgumentException("mergeFrom(Message) can only merge messages of the same type.");
            }
            for (java.util.Map.Entry<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> entry : allFields.entrySet()) {
                com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field = entry.getKey();
                if (field.isRepeated()) {
                    for (java.lang.Object element : (java.util.List) entry.getValue()) {
                        addRepeatedField(field, element);
                    }
                } else if (field.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                    com.google.crypto.tink.shaded.protobuf.Message existingValue = (com.google.crypto.tink.shaded.protobuf.Message) getField(field);
                    if (existingValue == existingValue.getDefaultInstanceForType()) {
                        setField(field, entry.getValue());
                    } else {
                        setField(field, existingValue.newBuilderForType().mergeFrom(existingValue).mergeFrom((com.google.crypto.tink.shaded.protobuf.Message) entry.getValue()).build());
                    }
                } else {
                    setField(field, entry.getValue());
                }
            }
            mergeUnknownFields(other.getUnknownFields());
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType mergeFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream codedInputStream) throws java.io.IOException {
            return (BuilderType) mergeFrom(codedInputStream, (com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite) com.google.crypto.tink.shaded.protobuf.ExtensionRegistry.getEmptyRegistry());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType mergeFrom(final com.google.crypto.tink.shaded.protobuf.CodedInputStream input, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            int tag;
            com.google.crypto.tink.shaded.protobuf.MessageReflection.BuilderAdapter builderAdapter;
            boolean discardUnknown = input.shouldDiscardUnknownFields();
            com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder unknownFields = discardUnknown ? null : com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.newBuilder(getUnknownFields());
            do {
                tag = input.readTag();
                if (tag == 0) {
                    break;
                }
                builderAdapter = new com.google.crypto.tink.shaded.protobuf.MessageReflection.BuilderAdapter(this);
            } while (com.google.crypto.tink.shaded.protobuf.MessageReflection.mergeFieldFrom(input, unknownFields, extensionRegistry, getDescriptorForType(), builderAdapter, tag));
            if (unknownFields != null) {
                setUnknownFields(unknownFields.build());
            }
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType mergeUnknownFields(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields) {
            setUnknownFields(com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.newBuilder(getUnknownFields()).mergeFrom(unknownFields).build());
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Message.Builder getFieldBuilder(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            throw new java.lang.UnsupportedOperationException("getFieldBuilder() called on an unsupported message type.");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Message.Builder getRepeatedFieldBuilder(final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, int index) {
            throw new java.lang.UnsupportedOperationException("getRepeatedFieldBuilder() called on an unsupported message type.");
        }

        public java.lang.String toString() {
            return com.google.crypto.tink.shaded.protobuf.TextFormat.printer().printToString(this);
        }

        protected static com.google.crypto.tink.shaded.protobuf.UninitializedMessageException newUninitializedMessageException(com.google.crypto.tink.shaded.protobuf.Message message) {
            return new com.google.crypto.tink.shaded.protobuf.UninitializedMessageException(com.google.crypto.tink.shaded.protobuf.MessageReflection.findMissingFields(message));
        }

        void markClean() {
            throw new java.lang.IllegalStateException("Should be overridden by subclasses.");
        }

        void dispose() {
            throw new java.lang.IllegalStateException("Should be overridden by subclasses.");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType mergeFrom(final com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return (BuilderType) super.mergeFrom(data);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType mergeFrom(final com.google.crypto.tink.shaded.protobuf.ByteString data, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return (BuilderType) super.mergeFrom(data, extensionRegistry);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType mergeFrom(final byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return (BuilderType) super.mergeFrom(data);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType mergeFrom(final byte[] data, final int off, final int len) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return (BuilderType) super.mergeFrom(data, off, len);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType mergeFrom(final byte[] data, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return (BuilderType) super.mergeFrom(data, extensionRegistry);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType mergeFrom(final byte[] data, final int off, final int len, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return (BuilderType) super.mergeFrom(data, off, len, extensionRegistry);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType mergeFrom(final java.io.InputStream input) throws java.io.IOException {
            return (BuilderType) super.mergeFrom(input);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public BuilderType mergeFrom(final java.io.InputStream input, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return (BuilderType) super.mergeFrom(input, extensionRegistry);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public boolean mergeDelimitedFrom(final java.io.InputStream input) throws java.io.IOException {
            return super.mergeDelimitedFrom(input);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public boolean mergeDelimitedFrom(final java.io.InputStream input, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return super.mergeDelimitedFrom(input, extensionRegistry);
        }
    }

    @java.lang.Deprecated
    protected static int hashLong(long n) {
        return (int) ((n >>> 32) ^ n);
    }

    @java.lang.Deprecated
    protected static int hashBoolean(boolean b) {
        return b ? 1231 : 1237;
    }

    @java.lang.Deprecated
    protected static int hashEnum(com.google.crypto.tink.shaded.protobuf.Internal.EnumLite e) {
        return e.getNumber();
    }

    @java.lang.Deprecated
    protected static int hashEnumList(java.util.List<? extends com.google.crypto.tink.shaded.protobuf.Internal.EnumLite> list) {
        int hash = 1;
        for (com.google.crypto.tink.shaded.protobuf.Internal.EnumLite e : list) {
            hash = (hash * 31) + hashEnum(e);
        }
        return hash;
    }
}
