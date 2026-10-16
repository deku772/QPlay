package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class DynamicMessage extends com.google.crypto.tink.shaded.protobuf.AbstractMessage {
    private final com.google.crypto.tink.shaded.protobuf.FieldSet<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> fields;
    private int memoizedSize = -1;
    private final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor[] oneofCases;
    private final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor type;
    private final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields;

    DynamicMessage(com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor type, com.google.crypto.tink.shaded.protobuf.FieldSet<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> fields, com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor[] oneofCases, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields) {
        this.type = type;
        this.fields = fields;
        this.oneofCases = oneofCases;
        this.unknownFields = unknownFields;
    }

    public static com.google.crypto.tink.shaded.protobuf.DynamicMessage getDefaultInstance(com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor type) {
        int oneofDeclCount = type.toProto().getOneofDeclCount();
        com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor[] oneofCases = new com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor[oneofDeclCount];
        return new com.google.crypto.tink.shaded.protobuf.DynamicMessage(type, com.google.crypto.tink.shaded.protobuf.FieldSet.emptySet(), oneofCases, com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.getDefaultInstance());
    }

    public static com.google.crypto.tink.shaded.protobuf.DynamicMessage parseFrom(com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor type, com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
        return newBuilder(type).mergeFrom(input).buildParsed();
    }

    public static com.google.crypto.tink.shaded.protobuf.DynamicMessage parseFrom(com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor type, com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistry extensionRegistry) throws java.io.IOException {
        return newBuilder(type).mergeFrom(input, (com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite) extensionRegistry).buildParsed();
    }

    public static com.google.crypto.tink.shaded.protobuf.DynamicMessage parseFrom(com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor type, com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return newBuilder(type).mergeFrom(data).buildParsed();
    }

    public static com.google.crypto.tink.shaded.protobuf.DynamicMessage parseFrom(com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor type, com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistry extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return newBuilder(type).mergeFrom(data, (com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite) extensionRegistry).buildParsed();
    }

    public static com.google.crypto.tink.shaded.protobuf.DynamicMessage parseFrom(com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor type, byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return newBuilder(type).mergeFrom(data).buildParsed();
    }

    public static com.google.crypto.tink.shaded.protobuf.DynamicMessage parseFrom(com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor type, byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistry extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return newBuilder(type).mergeFrom(data, (com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite) extensionRegistry).buildParsed();
    }

    public static com.google.crypto.tink.shaded.protobuf.DynamicMessage parseFrom(com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor type, java.io.InputStream input) throws java.io.IOException {
        return newBuilder(type).mergeFrom(input).buildParsed();
    }

    public static com.google.crypto.tink.shaded.protobuf.DynamicMessage parseFrom(com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor type, java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistry extensionRegistry) throws java.io.IOException {
        return newBuilder(type).mergeFrom(input, (com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite) extensionRegistry).buildParsed();
    }

    public static com.google.crypto.tink.shaded.protobuf.DynamicMessage.Builder newBuilder(com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor type) {
        return new com.google.crypto.tink.shaded.protobuf.DynamicMessage.Builder(type);
    }

    public static com.google.crypto.tink.shaded.protobuf.DynamicMessage.Builder newBuilder(com.google.crypto.tink.shaded.protobuf.Message prototype) {
        return new com.google.crypto.tink.shaded.protobuf.DynamicMessage.Builder(prototype.getDescriptorForType()).mergeFrom(prototype);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptorForType() {
        return this.type;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public com.google.crypto.tink.shaded.protobuf.DynamicMessage getDefaultInstanceForType() {
        return getDefaultInstance(this.type);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> getAllFields() {
        return this.fields.getAllFields();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public boolean hasOneof(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
        verifyOneofContainingType(oneof);
        com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field = this.oneofCases[oneof.getIndex()];
        if (field == null) {
            return false;
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor getOneofFieldDescriptor(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
        verifyOneofContainingType(oneof);
        return this.oneofCases[oneof.getIndex()];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public boolean hasField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
        verifyContainingType(field);
        return this.fields.hasField(field);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public java.lang.Object getField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
        verifyContainingType(field);
        java.lang.Object result = this.fields.getField(field);
        if (result == null) {
            if (field.isRepeated()) {
                return java.util.Collections.emptyList();
            }
            if (field.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                return getDefaultInstance(field.getMessageType());
            }
            return field.getDefaultValue();
        }
        return result;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public int getRepeatedFieldCount(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
        verifyContainingType(field);
        return this.fields.getRepeatedFieldCount(field);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public java.lang.Object getRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, int index) {
        verifyContainingType(field);
        return this.fields.getRepeatedField(field, index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet getUnknownFields() {
        return this.unknownFields;
    }

    static boolean isInitialized(com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor type, com.google.crypto.tink.shaded.protobuf.FieldSet<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> fields) {
        for (com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field : type.getFields()) {
            if (field.isRequired() && !fields.hasField(field)) {
                return false;
            }
        }
        return fields.isInitialized();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
    public boolean isInitialized() {
        return isInitialized(this.type, this.fields);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageLite
    public void writeTo(com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException {
        if (this.type.getOptions().getMessageSetWireFormat()) {
            this.fields.writeMessageSetTo(output);
            this.unknownFields.writeAsMessageSetTo(output);
        } else {
            this.fields.writeTo(output);
            this.unknownFields.writeTo(output);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageLite
    public int getSerializedSize() {
        int size;
        int size2 = this.memoizedSize;
        if (size2 != -1) {
            return size2;
        }
        if (this.type.getOptions().getMessageSetWireFormat()) {
            size = this.fields.getMessageSetSerializedSize() + this.unknownFields.getSerializedSizeAsMessageSet();
        } else {
            size = this.fields.getSerializedSize() + this.unknownFields.getSerializedSize();
        }
        this.memoizedSize = size;
        return size;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.DynamicMessage.Builder newBuilderForType() {
        return new com.google.crypto.tink.shaded.protobuf.DynamicMessage.Builder(this.type);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.DynamicMessage.Builder toBuilder() {
        return newBuilderForType().mergeFrom((com.google.crypto.tink.shaded.protobuf.Message) this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.DynamicMessage> getParserForType() {
        return new com.google.crypto.tink.shaded.protobuf.AbstractParser<com.google.crypto.tink.shaded.protobuf.DynamicMessage>() { // from class: com.google.crypto.tink.shaded.protobuf.DynamicMessage.1
            @Override // com.google.crypto.tink.shaded.protobuf.Parser
            public com.google.crypto.tink.shaded.protobuf.DynamicMessage parsePartialFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                com.google.crypto.tink.shaded.protobuf.DynamicMessage.Builder builder = com.google.crypto.tink.shaded.protobuf.DynamicMessage.newBuilder(com.google.crypto.tink.shaded.protobuf.DynamicMessage.this.type);
                try {
                    builder.mergeFrom(input, extensionRegistry);
                    return builder.buildPartial();
                } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                    throw e.setUnfinishedMessage(builder.buildPartial());
                } catch (java.io.IOException e2) {
                    throw new com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException(e2).setUnfinishedMessage(builder.buildPartial());
                }
            }
        };
    }

    private void verifyContainingType(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
        if (field.getContainingType() != this.type) {
            throw new java.lang.IllegalArgumentException("FieldDescriptor does not match message type.");
        }
    }

    private void verifyOneofContainingType(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
        if (oneof.getContainingType() != this.type) {
            throw new java.lang.IllegalArgumentException("OneofDescriptor does not match message type.");
        }
    }

    public static final class Builder extends com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder<com.google.crypto.tink.shaded.protobuf.DynamicMessage.Builder> {
        private com.google.crypto.tink.shaded.protobuf.FieldSet<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> fields;
        private final com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor[] oneofCases;
        private final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor type;
        private com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields;

        private Builder(com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor type) {
            this.type = type;
            this.fields = com.google.crypto.tink.shaded.protobuf.FieldSet.newFieldSet();
            this.unknownFields = com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.getDefaultInstance();
            this.oneofCases = new com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor[type.toProto().getOneofDeclCount()];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.DynamicMessage.Builder clear() {
            if (this.fields.isImmutable()) {
                this.fields = com.google.crypto.tink.shaded.protobuf.FieldSet.newFieldSet();
            } else {
                this.fields.clear();
            }
            this.unknownFields = com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.getDefaultInstance();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.DynamicMessage.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.Message other) {
            if (other instanceof com.google.crypto.tink.shaded.protobuf.DynamicMessage) {
                com.google.crypto.tink.shaded.protobuf.DynamicMessage otherDynamicMessage = (com.google.crypto.tink.shaded.protobuf.DynamicMessage) other;
                if (otherDynamicMessage.type != this.type) {
                    throw new java.lang.IllegalArgumentException("mergeFrom(Message) can only merge messages of the same type.");
                }
                ensureIsMutable();
                this.fields.mergeFrom(otherDynamicMessage.fields);
                mergeUnknownFields(otherDynamicMessage.unknownFields);
                int i = 0;
                while (true) {
                    com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor[] fieldDescriptorArr = this.oneofCases;
                    if (i < fieldDescriptorArr.length) {
                        if (fieldDescriptorArr[i] == null) {
                            fieldDescriptorArr[i] = otherDynamicMessage.oneofCases[i];
                        } else if (otherDynamicMessage.oneofCases[i] != null && this.oneofCases[i] != otherDynamicMessage.oneofCases[i]) {
                            this.fields.clearField(this.oneofCases[i]);
                            this.oneofCases[i] = otherDynamicMessage.oneofCases[i];
                        }
                        i++;
                    } else {
                        return this;
                    }
                }
            } else {
                return (com.google.crypto.tink.shaded.protobuf.DynamicMessage.Builder) super.mergeFrom(other);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.DynamicMessage build() {
            if (!isInitialized()) {
                com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor = this.type;
                com.google.crypto.tink.shaded.protobuf.FieldSet<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> fieldSet = this.fields;
                com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor[] fieldDescriptorArr = this.oneofCases;
                throw newUninitializedMessageException((com.google.crypto.tink.shaded.protobuf.Message) new com.google.crypto.tink.shaded.protobuf.DynamicMessage(descriptor, fieldSet, (com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor[]) java.util.Arrays.copyOf(fieldDescriptorArr, fieldDescriptorArr.length), this.unknownFields));
            }
            return buildPartial();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public com.google.crypto.tink.shaded.protobuf.DynamicMessage buildParsed() throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            if (!isInitialized()) {
                com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor = this.type;
                com.google.crypto.tink.shaded.protobuf.FieldSet<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> fieldSet = this.fields;
                com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor[] fieldDescriptorArr = this.oneofCases;
                throw newUninitializedMessageException((com.google.crypto.tink.shaded.protobuf.Message) new com.google.crypto.tink.shaded.protobuf.DynamicMessage(descriptor, fieldSet, (com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor[]) java.util.Arrays.copyOf(fieldDescriptorArr, fieldDescriptorArr.length), this.unknownFields)).asInvalidProtocolBufferException();
            }
            return buildPartial();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.DynamicMessage buildPartial() {
            if (this.type.getOptions().getMapEntry()) {
                for (com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field : this.type.getFields()) {
                    if (field.isOptional() && !this.fields.hasField(field)) {
                        if (field.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                            this.fields.setField(field, com.google.crypto.tink.shaded.protobuf.DynamicMessage.getDefaultInstance(field.getMessageType()));
                        } else {
                            this.fields.setField(field, field.getDefaultValue());
                        }
                    }
                }
            }
            this.fields.makeImmutable();
            com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor = this.type;
            com.google.crypto.tink.shaded.protobuf.FieldSet<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor> fieldSet = this.fields;
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor[] fieldDescriptorArr = this.oneofCases;
            com.google.crypto.tink.shaded.protobuf.DynamicMessage result = new com.google.crypto.tink.shaded.protobuf.DynamicMessage(descriptor, fieldSet, (com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor[]) java.util.Arrays.copyOf(fieldDescriptorArr, fieldDescriptorArr.length), this.unknownFields);
            return result;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
        /* renamed from: clone */
        public com.google.crypto.tink.shaded.protobuf.DynamicMessage.Builder mo0clone() {
            com.google.crypto.tink.shaded.protobuf.DynamicMessage.Builder result = new com.google.crypto.tink.shaded.protobuf.DynamicMessage.Builder(this.type);
            result.fields.mergeFrom(this.fields);
            result.mergeUnknownFields(this.unknownFields);
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor[] fieldDescriptorArr = this.oneofCases;
            java.lang.System.arraycopy(fieldDescriptorArr, 0, result.oneofCases, 0, fieldDescriptorArr.length);
            return result;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
        public boolean isInitialized() {
            return com.google.crypto.tink.shaded.protobuf.DynamicMessage.isInitialized(this.type, this.fields);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Message.Builder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptorForType() {
            return this.type;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public com.google.crypto.tink.shaded.protobuf.DynamicMessage getDefaultInstanceForType() {
            return com.google.crypto.tink.shaded.protobuf.DynamicMessage.getDefaultInstance(this.type);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public java.util.Map<com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor, java.lang.Object> getAllFields() {
            return this.fields.getAllFields();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.DynamicMessage.Builder newBuilderForField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            verifyContainingType(field);
            if (field.getJavaType() != com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                throw new java.lang.IllegalArgumentException("newBuilderForField is only valid for fields with message type.");
            }
            return new com.google.crypto.tink.shaded.protobuf.DynamicMessage.Builder(field.getMessageType());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public boolean hasOneof(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
            verifyOneofContainingType(oneof);
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field = this.oneofCases[oneof.getIndex()];
            if (field == null) {
                return false;
            }
            return true;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor getOneofFieldDescriptor(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
            verifyOneofContainingType(oneof);
            return this.oneofCases[oneof.getIndex()];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.DynamicMessage.Builder clearOneof(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
            verifyOneofContainingType(oneof);
            com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field = this.oneofCases[oneof.getIndex()];
            if (field != null) {
                clearField(field);
            }
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public boolean hasField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            verifyContainingType(field);
            return this.fields.hasField(field);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public java.lang.Object getField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            verifyContainingType(field);
            java.lang.Object result = this.fields.getField(field);
            if (result == null) {
                if (field.isRepeated()) {
                    return java.util.Collections.emptyList();
                }
                if (field.getJavaType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                    return com.google.crypto.tink.shaded.protobuf.DynamicMessage.getDefaultInstance(field.getMessageType());
                }
                return field.getDefaultValue();
            }
            return result;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.DynamicMessage.Builder setField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
            verifyContainingType(field);
            ensureIsMutable();
            if (field.getType() == com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.Type.ENUM) {
                ensureEnumValueDescriptor(field, value);
            }
            com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneofDescriptor = field.getContainingOneof();
            if (oneofDescriptor != null) {
                int index = oneofDescriptor.getIndex();
                com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor oldField = this.oneofCases[index];
                if (oldField != null && oldField != field) {
                    this.fields.clearField(oldField);
                }
                this.oneofCases[index] = field;
            } else if (field.getFile().getSyntax() == com.google.crypto.tink.shaded.protobuf.Descriptors.FileDescriptor.Syntax.PROTO3 && !field.isRepeated() && field.getJavaType() != com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor.JavaType.MESSAGE && value.equals(field.getDefaultValue())) {
                this.fields.clearField(field);
                return this;
            }
            this.fields.setField(field, value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.DynamicMessage.Builder clearField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            verifyContainingType(field);
            ensureIsMutable();
            com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneofDescriptor = field.getContainingOneof();
            if (oneofDescriptor != null) {
                int index = oneofDescriptor.getIndex();
                com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor[] fieldDescriptorArr = this.oneofCases;
                if (fieldDescriptorArr[index] == field) {
                    fieldDescriptorArr[index] = null;
                }
            }
            this.fields.clearField(field);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public int getRepeatedFieldCount(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            verifyContainingType(field);
            return this.fields.getRepeatedFieldCount(field);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public java.lang.Object getRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, int index) {
            verifyContainingType(field);
            return this.fields.getRepeatedField(field, index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.DynamicMessage.Builder setRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, int index, java.lang.Object value) {
            verifyContainingType(field);
            ensureIsMutable();
            this.fields.setRepeatedField(field, index, value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.DynamicMessage.Builder addRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
            verifyContainingType(field);
            ensureIsMutable();
            this.fields.addRepeatedField(field, value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public com.google.crypto.tink.shaded.protobuf.UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.DynamicMessage.Builder setUnknownFields(com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields) {
            this.unknownFields = unknownFields;
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.DynamicMessage.Builder mergeUnknownFields(com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields) {
            this.unknownFields = com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.newBuilder(this.unknownFields).mergeFrom(unknownFields).build();
            return this;
        }

        private void verifyContainingType(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            if (field.getContainingType() != this.type) {
                throw new java.lang.IllegalArgumentException("FieldDescriptor does not match message type.");
            }
        }

        private void verifyOneofContainingType(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
            if (oneof.getContainingType() != this.type) {
                throw new java.lang.IllegalArgumentException("OneofDescriptor does not match message type.");
            }
        }

        private void ensureSingularEnumValueDescriptor(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
            com.google.crypto.tink.shaded.protobuf.Internal.checkNotNull(value);
            if (!(value instanceof com.google.crypto.tink.shaded.protobuf.Descriptors.EnumValueDescriptor)) {
                throw new java.lang.IllegalArgumentException("DynamicMessage should use EnumValueDescriptor to set Enum Value.");
            }
        }

        private void ensureEnumValueDescriptor(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
            if (field.isRepeated()) {
                for (java.lang.Object item : (java.util.List) value) {
                    ensureSingularEnumValueDescriptor(field, item);
                }
                return;
            }
            ensureSingularEnumValueDescriptor(field, value);
        }

        private void ensureIsMutable() {
            if (this.fields.isImmutable()) {
                this.fields = this.fields.m1clone();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Message.Builder getFieldBuilder(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            throw new java.lang.UnsupportedOperationException("getFieldBuilder() called on a dynamic message type.");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Message.Builder getRepeatedFieldBuilder(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, int index) {
            throw new java.lang.UnsupportedOperationException("getRepeatedFieldBuilder() called on a dynamic message type.");
        }
    }
}
