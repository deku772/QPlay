package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class ListValue extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 implements com.google.crypto.tink.shaded.protobuf.ListValueOrBuilder {
    private static final com.google.crypto.tink.shaded.protobuf.ListValue DEFAULT_INSTANCE = new com.google.crypto.tink.shaded.protobuf.ListValue();
    private static final com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.ListValue> PARSER = new com.google.crypto.tink.shaded.protobuf.AbstractParser<com.google.crypto.tink.shaded.protobuf.ListValue>() { // from class: com.google.crypto.tink.shaded.protobuf.ListValue.1
        @Override // com.google.crypto.tink.shaded.protobuf.Parser
        public com.google.crypto.tink.shaded.protobuf.ListValue parsePartialFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return new com.google.crypto.tink.shaded.protobuf.ListValue(input, extensionRegistry);
        }
    };
    public static final int VALUES_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;
    private java.util.List<com.google.crypto.tink.shaded.protobuf.Value> values_;

    private ListValue(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.memoizedIsInitialized = (byte) -1;
    }

    private ListValue() {
        this.memoizedIsInitialized = (byte) -1;
        this.values_ = java.util.Collections.emptyList();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
    protected java.lang.Object newInstance(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused) {
        return new com.google.crypto.tink.shaded.protobuf.ListValue();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet getUnknownFields() {
        return this.unknownFields;
    }

    private ListValue(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        this();
        if (extensionRegistry == null) {
            throw new java.lang.NullPointerException();
        }
        int mutable_bitField0_ = 0;
        com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder unknownFields = com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.newBuilder();
        boolean done = false;
        while (!done) {
            try {
                try {
                    int tag = input.readTag();
                    if (tag == 0) {
                        done = true;
                    } else if (tag == 10) {
                        if ((mutable_bitField0_ & 1) == 0) {
                            this.values_ = new java.util.ArrayList();
                            mutable_bitField0_ |= 1;
                        }
                        this.values_.add((com.google.crypto.tink.shaded.protobuf.Value) input.readMessage(com.google.crypto.tink.shaded.protobuf.Value.parser(), extensionRegistry));
                    } else if (!parseUnknownField(input, unknownFields, extensionRegistry, tag)) {
                        done = true;
                    }
                } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                    throw e.setUnfinishedMessage(this);
                } catch (java.io.IOException e2) {
                    throw new com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                }
            } finally {
                if ((mutable_bitField0_ & 1) != 0) {
                    this.values_ = java.util.Collections.unmodifiableList(this.values_);
                }
                this.unknownFields = unknownFields.build();
                makeExtensionsImmutable();
            }
        }
    }

    public static final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptor() {
        return com.google.crypto.tink.shaded.protobuf.StructProto.internal_static_google_protobuf_ListValue_descriptor;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
    protected com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return com.google.crypto.tink.shaded.protobuf.StructProto.internal_static_google_protobuf_ListValue_fieldAccessorTable.ensureFieldAccessorsInitialized(com.google.crypto.tink.shaded.protobuf.ListValue.class, com.google.crypto.tink.shaded.protobuf.ListValue.Builder.class);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ListValueOrBuilder
    public java.util.List<com.google.crypto.tink.shaded.protobuf.Value> getValuesList() {
        return this.values_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ListValueOrBuilder
    public java.util.List<? extends com.google.crypto.tink.shaded.protobuf.ValueOrBuilder> getValuesOrBuilderList() {
        return this.values_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ListValueOrBuilder
    public int getValuesCount() {
        return this.values_.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ListValueOrBuilder
    public com.google.crypto.tink.shaded.protobuf.Value getValues(int index) {
        return this.values_.get(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ListValueOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ValueOrBuilder getValuesOrBuilder(int index) {
        return this.values_.get(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        byte isInitialized = this.memoizedIsInitialized;
        if (isInitialized == 1) {
            return true;
        }
        if (isInitialized == 0) {
            return false;
        }
        this.memoizedIsInitialized = (byte) 1;
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageLite
    public void writeTo(com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException {
        for (int i = 0; i < this.values_.size(); i++) {
            output.writeMessage(1, this.values_.get(i));
        }
        this.unknownFields.writeTo(output);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageLite
    public int getSerializedSize() {
        int size = this.memoizedSize;
        if (size != -1) {
            return size;
        }
        int size2 = 0;
        for (int i = 0; i < this.values_.size(); i++) {
            size2 += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeMessageSize(1, this.values_.get(i));
        }
        int size3 = size2 + this.unknownFields.getSerializedSize();
        this.memoizedSize = size3;
        return size3;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.Message
    public boolean equals(final java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof com.google.crypto.tink.shaded.protobuf.ListValue)) {
            return super.equals(obj);
        }
        com.google.crypto.tink.shaded.protobuf.ListValue other = (com.google.crypto.tink.shaded.protobuf.ListValue) obj;
        return getValuesList().equals(other.getValuesList()) && this.unknownFields.equals(other.unknownFields);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.Message
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int hash = (41 * 19) + getDescriptor().hashCode();
        if (getValuesCount() > 0) {
            hash = (((hash * 37) + 1) * 53) + getValuesList().hashCode();
        }
        int hash2 = (hash * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = hash2;
        return hash2;
    }

    public static com.google.crypto.tink.shaded.protobuf.ListValue parseFrom(java.nio.ByteBuffer data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data);
    }

    public static com.google.crypto.tink.shaded.protobuf.ListValue parseFrom(java.nio.ByteBuffer data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.ListValue parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data);
    }

    public static com.google.crypto.tink.shaded.protobuf.ListValue parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.ListValue parseFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data);
    }

    public static com.google.crypto.tink.shaded.protobuf.ListValue parseFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.ListValue parseFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.ListValue) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static com.google.crypto.tink.shaded.protobuf.ListValue parseFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.ListValue) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.ListValue parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.ListValue) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
    }

    public static com.google.crypto.tink.shaded.protobuf.ListValue parseDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.ListValue) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.ListValue parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.ListValue) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static com.google.crypto.tink.shaded.protobuf.ListValue parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.ListValue) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.ListValue.Builder newBuilderForType() {
        return newBuilder();
    }

    public static com.google.crypto.tink.shaded.protobuf.ListValue.Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static com.google.crypto.tink.shaded.protobuf.ListValue.Builder newBuilder(com.google.crypto.tink.shaded.protobuf.ListValue prototype) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.ListValue.Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new com.google.crypto.tink.shaded.protobuf.ListValue.Builder() : new com.google.crypto.tink.shaded.protobuf.ListValue.Builder().mergeFrom(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
    public com.google.crypto.tink.shaded.protobuf.ListValue.Builder newBuilderForType(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.BuilderParent parent) {
        com.google.crypto.tink.shaded.protobuf.ListValue.Builder builder = new com.google.crypto.tink.shaded.protobuf.ListValue.Builder(parent);
        return builder;
    }

    public static final class Builder extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<com.google.crypto.tink.shaded.protobuf.ListValue.Builder> implements com.google.crypto.tink.shaded.protobuf.ListValueOrBuilder {
        private int bitField0_;
        private com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Value, com.google.crypto.tink.shaded.protobuf.Value.Builder, com.google.crypto.tink.shaded.protobuf.ValueOrBuilder> valuesBuilder_;
        private java.util.List<com.google.crypto.tink.shaded.protobuf.Value> values_;

        public static final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptor() {
            return com.google.crypto.tink.shaded.protobuf.StructProto.internal_static_google_protobuf_ListValue_descriptor;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder
        protected com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return com.google.crypto.tink.shaded.protobuf.StructProto.internal_static_google_protobuf_ListValue_fieldAccessorTable.ensureFieldAccessorsInitialized(com.google.crypto.tink.shaded.protobuf.ListValue.class, com.google.crypto.tink.shaded.protobuf.ListValue.Builder.class);
        }

        private Builder() {
            this.values_ = java.util.Collections.emptyList();
            maybeForceBuilderInitialization();
        }

        private Builder(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.BuilderParent parent) {
            super(parent);
            this.values_ = java.util.Collections.emptyList();
            maybeForceBuilderInitialization();
        }

        private void maybeForceBuilderInitialization() {
            if (com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.alwaysUseFieldBuilders) {
                getValuesFieldBuilder();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.ListValue.Builder clear() {
            super.clear();
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Value, com.google.crypto.tink.shaded.protobuf.Value.Builder, com.google.crypto.tink.shaded.protobuf.ValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                this.values_ = java.util.Collections.emptyList();
                this.bitField0_ &= -2;
            } else {
                repeatedFieldBuilderV3.clear();
            }
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptorForType() {
            return com.google.crypto.tink.shaded.protobuf.StructProto.internal_static_google_protobuf_ListValue_descriptor;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ListValue getDefaultInstanceForType() {
            return com.google.crypto.tink.shaded.protobuf.ListValue.getDefaultInstance();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.ListValue build() {
            com.google.crypto.tink.shaded.protobuf.ListValue result = buildPartial();
            if (!result.isInitialized()) {
                throw newUninitializedMessageException((com.google.crypto.tink.shaded.protobuf.Message) result);
            }
            return result;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.ListValue buildPartial() {
            com.google.crypto.tink.shaded.protobuf.ListValue result = new com.google.crypto.tink.shaded.protobuf.ListValue(this);
            int i = this.bitField0_;
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Value, com.google.crypto.tink.shaded.protobuf.Value.Builder, com.google.crypto.tink.shaded.protobuf.ValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                result.values_ = repeatedFieldBuilderV3.build();
            } else {
                if ((this.bitField0_ & 1) != 0) {
                    this.values_ = java.util.Collections.unmodifiableList(this.values_);
                    this.bitField0_ &= -2;
                }
                result.values_ = this.values_;
            }
            onBuilt();
            return result;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
        /* renamed from: clone */
        public com.google.crypto.tink.shaded.protobuf.ListValue.Builder mo0clone() {
            return (com.google.crypto.tink.shaded.protobuf.ListValue.Builder) super.mo0clone();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.ListValue.Builder setField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
            return (com.google.crypto.tink.shaded.protobuf.ListValue.Builder) super.setField(field, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.ListValue.Builder clearField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            return (com.google.crypto.tink.shaded.protobuf.ListValue.Builder) super.clearField(field);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.ListValue.Builder clearOneof(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
            return (com.google.crypto.tink.shaded.protobuf.ListValue.Builder) super.clearOneof(oneof);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.ListValue.Builder setRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, int index, java.lang.Object value) {
            return (com.google.crypto.tink.shaded.protobuf.ListValue.Builder) super.setRepeatedField(field, index, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.ListValue.Builder addRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
            return (com.google.crypto.tink.shaded.protobuf.ListValue.Builder) super.addRepeatedField(field, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.ListValue.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.Message other) {
            if (other instanceof com.google.crypto.tink.shaded.protobuf.ListValue) {
                return mergeFrom((com.google.crypto.tink.shaded.protobuf.ListValue) other);
            }
            super.mergeFrom(other);
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.ListValue.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.ListValue other) {
            if (other == com.google.crypto.tink.shaded.protobuf.ListValue.getDefaultInstance()) {
                return this;
            }
            if (this.valuesBuilder_ == null) {
                if (!other.values_.isEmpty()) {
                    if (this.values_.isEmpty()) {
                        this.values_ = other.values_;
                        this.bitField0_ &= -2;
                    } else {
                        ensureValuesIsMutable();
                        this.values_.addAll(other.values_);
                    }
                    onChanged();
                }
            } else if (!other.values_.isEmpty()) {
                if (!this.valuesBuilder_.isEmpty()) {
                    this.valuesBuilder_.addAllMessages(other.values_);
                } else {
                    this.valuesBuilder_.dispose();
                    com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Value, com.google.crypto.tink.shaded.protobuf.Value.Builder, com.google.crypto.tink.shaded.protobuf.ValueOrBuilder> valuesFieldBuilder = null;
                    this.valuesBuilder_ = null;
                    this.values_ = other.values_;
                    this.bitField0_ &= -2;
                    if (com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.alwaysUseFieldBuilders) {
                        valuesFieldBuilder = getValuesFieldBuilder();
                    }
                    this.valuesBuilder_ = valuesFieldBuilder;
                }
            }
            mergeUnknownFields(other.unknownFields);
            onChanged();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.ListValue.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            com.google.crypto.tink.shaded.protobuf.ListValue parsedMessage = null;
            try {
                try {
                    parsedMessage = (com.google.crypto.tink.shaded.protobuf.ListValue) com.google.crypto.tink.shaded.protobuf.ListValue.PARSER.parsePartialFrom(input, extensionRegistry);
                    return this;
                } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                    throw e.unwrapIOException();
                }
            } finally {
                if (parsedMessage != null) {
                    mergeFrom(parsedMessage);
                }
            }
        }

        private void ensureValuesIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.values_ = new java.util.ArrayList(this.values_);
                this.bitField0_ |= 1;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ListValueOrBuilder
        public java.util.List<com.google.crypto.tink.shaded.protobuf.Value> getValuesList() {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Value, com.google.crypto.tink.shaded.protobuf.Value.Builder, com.google.crypto.tink.shaded.protobuf.ValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                return java.util.Collections.unmodifiableList(this.values_);
            }
            return repeatedFieldBuilderV3.getMessageList();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ListValueOrBuilder
        public int getValuesCount() {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Value, com.google.crypto.tink.shaded.protobuf.Value.Builder, com.google.crypto.tink.shaded.protobuf.ValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                return this.values_.size();
            }
            return repeatedFieldBuilderV3.getCount();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ListValueOrBuilder
        public com.google.crypto.tink.shaded.protobuf.Value getValues(int index) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Value, com.google.crypto.tink.shaded.protobuf.Value.Builder, com.google.crypto.tink.shaded.protobuf.ValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                return this.values_.get(index);
            }
            return (com.google.crypto.tink.shaded.protobuf.Value) repeatedFieldBuilderV3.getMessage(index);
        }

        public com.google.crypto.tink.shaded.protobuf.ListValue.Builder setValues(int index, com.google.crypto.tink.shaded.protobuf.Value value) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Value, com.google.crypto.tink.shaded.protobuf.Value.Builder, com.google.crypto.tink.shaded.protobuf.ValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                if (value == null) {
                    throw new java.lang.NullPointerException();
                }
                ensureValuesIsMutable();
                this.values_.set(index, value);
                onChanged();
            } else {
                repeatedFieldBuilderV3.setMessage(index, value);
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.ListValue.Builder setValues(int index, com.google.crypto.tink.shaded.protobuf.Value.Builder builderForValue) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Value, com.google.crypto.tink.shaded.protobuf.Value.Builder, com.google.crypto.tink.shaded.protobuf.ValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureValuesIsMutable();
                this.values_.set(index, builderForValue.build());
                onChanged();
            } else {
                repeatedFieldBuilderV3.setMessage(index, builderForValue.build());
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.ListValue.Builder addValues(com.google.crypto.tink.shaded.protobuf.Value value) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Value, com.google.crypto.tink.shaded.protobuf.Value.Builder, com.google.crypto.tink.shaded.protobuf.ValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                if (value == null) {
                    throw new java.lang.NullPointerException();
                }
                ensureValuesIsMutable();
                this.values_.add(value);
                onChanged();
            } else {
                repeatedFieldBuilderV3.addMessage(value);
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.ListValue.Builder addValues(int index, com.google.crypto.tink.shaded.protobuf.Value value) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Value, com.google.crypto.tink.shaded.protobuf.Value.Builder, com.google.crypto.tink.shaded.protobuf.ValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                if (value == null) {
                    throw new java.lang.NullPointerException();
                }
                ensureValuesIsMutable();
                this.values_.add(index, value);
                onChanged();
            } else {
                repeatedFieldBuilderV3.addMessage(index, value);
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.ListValue.Builder addValues(com.google.crypto.tink.shaded.protobuf.Value.Builder builderForValue) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Value, com.google.crypto.tink.shaded.protobuf.Value.Builder, com.google.crypto.tink.shaded.protobuf.ValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureValuesIsMutable();
                this.values_.add(builderForValue.build());
                onChanged();
            } else {
                repeatedFieldBuilderV3.addMessage(builderForValue.build());
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.ListValue.Builder addValues(int index, com.google.crypto.tink.shaded.protobuf.Value.Builder builderForValue) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Value, com.google.crypto.tink.shaded.protobuf.Value.Builder, com.google.crypto.tink.shaded.protobuf.ValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureValuesIsMutable();
                this.values_.add(index, builderForValue.build());
                onChanged();
            } else {
                repeatedFieldBuilderV3.addMessage(index, builderForValue.build());
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.ListValue.Builder addAllValues(java.lang.Iterable<? extends com.google.crypto.tink.shaded.protobuf.Value> values) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Value, com.google.crypto.tink.shaded.protobuf.Value.Builder, com.google.crypto.tink.shaded.protobuf.ValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureValuesIsMutable();
                com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder.addAll((java.lang.Iterable) values, (java.util.List) this.values_);
                onChanged();
            } else {
                repeatedFieldBuilderV3.addAllMessages(values);
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.ListValue.Builder clearValues() {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Value, com.google.crypto.tink.shaded.protobuf.Value.Builder, com.google.crypto.tink.shaded.protobuf.ValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                this.values_ = java.util.Collections.emptyList();
                this.bitField0_ &= -2;
                onChanged();
            } else {
                repeatedFieldBuilderV3.clear();
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.ListValue.Builder removeValues(int index) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Value, com.google.crypto.tink.shaded.protobuf.Value.Builder, com.google.crypto.tink.shaded.protobuf.ValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureValuesIsMutable();
                this.values_.remove(index);
                onChanged();
            } else {
                repeatedFieldBuilderV3.remove(index);
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Value.Builder getValuesBuilder(int index) {
            return (com.google.crypto.tink.shaded.protobuf.Value.Builder) getValuesFieldBuilder().getBuilder(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ListValueOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ValueOrBuilder getValuesOrBuilder(int index) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Value, com.google.crypto.tink.shaded.protobuf.Value.Builder, com.google.crypto.tink.shaded.protobuf.ValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                return this.values_.get(index);
            }
            return (com.google.crypto.tink.shaded.protobuf.ValueOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ListValueOrBuilder
        public java.util.List<? extends com.google.crypto.tink.shaded.protobuf.ValueOrBuilder> getValuesOrBuilderList() {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Value, com.google.crypto.tink.shaded.protobuf.Value.Builder, com.google.crypto.tink.shaded.protobuf.ValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                return repeatedFieldBuilderV3.getMessageOrBuilderList();
            }
            return java.util.Collections.unmodifiableList(this.values_);
        }

        public com.google.crypto.tink.shaded.protobuf.Value.Builder addValuesBuilder() {
            return (com.google.crypto.tink.shaded.protobuf.Value.Builder) getValuesFieldBuilder().addBuilder(com.google.crypto.tink.shaded.protobuf.Value.getDefaultInstance());
        }

        public com.google.crypto.tink.shaded.protobuf.Value.Builder addValuesBuilder(int index) {
            return (com.google.crypto.tink.shaded.protobuf.Value.Builder) getValuesFieldBuilder().addBuilder(index, com.google.crypto.tink.shaded.protobuf.Value.getDefaultInstance());
        }

        public java.util.List<com.google.crypto.tink.shaded.protobuf.Value.Builder> getValuesBuilderList() {
            return getValuesFieldBuilder().getBuilderList();
        }

        private com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Value, com.google.crypto.tink.shaded.protobuf.Value.Builder, com.google.crypto.tink.shaded.protobuf.ValueOrBuilder> getValuesFieldBuilder() {
            if (this.valuesBuilder_ == null) {
                this.valuesBuilder_ = new com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<>(this.values_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                this.values_ = null;
            }
            return this.valuesBuilder_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public final com.google.crypto.tink.shaded.protobuf.ListValue.Builder setUnknownFields(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields) {
            return (com.google.crypto.tink.shaded.protobuf.ListValue.Builder) super.setUnknownFields(unknownFields);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public final com.google.crypto.tink.shaded.protobuf.ListValue.Builder mergeUnknownFields(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields) {
            return (com.google.crypto.tink.shaded.protobuf.ListValue.Builder) super.mergeUnknownFields(unknownFields);
        }
    }

    public static com.google.crypto.tink.shaded.protobuf.ListValue getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.ListValue> parser() {
        return PARSER;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.ListValue> getParserForType() {
        return PARSER;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ListValue getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }
}
