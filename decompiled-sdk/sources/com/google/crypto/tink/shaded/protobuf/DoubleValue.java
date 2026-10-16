package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class DoubleValue extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 implements com.google.crypto.tink.shaded.protobuf.DoubleValueOrBuilder {
    private static final com.google.crypto.tink.shaded.protobuf.DoubleValue DEFAULT_INSTANCE = new com.google.crypto.tink.shaded.protobuf.DoubleValue();
    private static final com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.DoubleValue> PARSER = new com.google.crypto.tink.shaded.protobuf.AbstractParser<com.google.crypto.tink.shaded.protobuf.DoubleValue>() { // from class: com.google.crypto.tink.shaded.protobuf.DoubleValue.1
        @Override // com.google.crypto.tink.shaded.protobuf.Parser
        public com.google.crypto.tink.shaded.protobuf.DoubleValue parsePartialFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return new com.google.crypto.tink.shaded.protobuf.DoubleValue(input, extensionRegistry);
        }
    };
    public static final int VALUE_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;
    private double value_;

    private DoubleValue(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.memoizedIsInitialized = (byte) -1;
    }

    private DoubleValue() {
        this.memoizedIsInitialized = (byte) -1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
    protected java.lang.Object newInstance(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused) {
        return new com.google.crypto.tink.shaded.protobuf.DoubleValue();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet getUnknownFields() {
        return this.unknownFields;
    }

    private DoubleValue(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        this();
        if (extensionRegistry == null) {
            throw new java.lang.NullPointerException();
        }
        com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder unknownFields = com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.newBuilder();
        boolean done = false;
        while (!done) {
            try {
                try {
                    int tag = input.readTag();
                    if (tag == 0) {
                        done = true;
                    } else if (tag == 9) {
                        this.value_ = input.readDouble();
                    } else if (!parseUnknownField(input, unknownFields, extensionRegistry, tag)) {
                        done = true;
                    }
                } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                    throw e.setUnfinishedMessage(this);
                } catch (java.io.IOException e2) {
                    throw new com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                }
            } finally {
                this.unknownFields = unknownFields.build();
                makeExtensionsImmutable();
            }
        }
    }

    public static final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptor() {
        return com.google.crypto.tink.shaded.protobuf.WrappersProto.internal_static_google_protobuf_DoubleValue_descriptor;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
    protected com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return com.google.crypto.tink.shaded.protobuf.WrappersProto.internal_static_google_protobuf_DoubleValue_fieldAccessorTable.ensureFieldAccessorsInitialized(com.google.crypto.tink.shaded.protobuf.DoubleValue.class, com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder.class);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.DoubleValueOrBuilder
    public double getValue() {
        return this.value_;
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
        double d = this.value_;
        if (d != 0.0d) {
            output.writeDouble(1, d);
        }
        this.unknownFields.writeTo(output);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageLite
    public int getSerializedSize() {
        int size = this.memoizedSize;
        if (size != -1) {
            return size;
        }
        double d = this.value_;
        int size2 = (d != 0.0d ? 0 + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeDoubleSize(1, d) : 0) + this.unknownFields.getSerializedSize();
        this.memoizedSize = size2;
        return size2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.Message
    public boolean equals(final java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof com.google.crypto.tink.shaded.protobuf.DoubleValue)) {
            return super.equals(obj);
        }
        com.google.crypto.tink.shaded.protobuf.DoubleValue other = (com.google.crypto.tink.shaded.protobuf.DoubleValue) obj;
        return java.lang.Double.doubleToLongBits(getValue()) == java.lang.Double.doubleToLongBits(other.getValue()) && this.unknownFields.equals(other.unknownFields);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.Message
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int hash = (((((((41 * 19) + getDescriptor().hashCode()) * 37) + 1) * 53) + com.google.crypto.tink.shaded.protobuf.Internal.hashLong(java.lang.Double.doubleToLongBits(getValue()))) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = hash;
        return hash;
    }

    public static com.google.crypto.tink.shaded.protobuf.DoubleValue parseFrom(java.nio.ByteBuffer data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data);
    }

    public static com.google.crypto.tink.shaded.protobuf.DoubleValue parseFrom(java.nio.ByteBuffer data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.DoubleValue parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data);
    }

    public static com.google.crypto.tink.shaded.protobuf.DoubleValue parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.DoubleValue parseFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data);
    }

    public static com.google.crypto.tink.shaded.protobuf.DoubleValue parseFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.DoubleValue parseFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.DoubleValue) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static com.google.crypto.tink.shaded.protobuf.DoubleValue parseFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.DoubleValue) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.DoubleValue parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.DoubleValue) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
    }

    public static com.google.crypto.tink.shaded.protobuf.DoubleValue parseDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.DoubleValue) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.DoubleValue parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.DoubleValue) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static com.google.crypto.tink.shaded.protobuf.DoubleValue parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.DoubleValue) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder newBuilderForType() {
        return newBuilder();
    }

    public static com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder newBuilder(com.google.crypto.tink.shaded.protobuf.DoubleValue prototype) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder() : new com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder().mergeFrom(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
    public com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder newBuilderForType(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.BuilderParent parent) {
        com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder builder = new com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder(parent);
        return builder;
    }

    public static final class Builder extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder> implements com.google.crypto.tink.shaded.protobuf.DoubleValueOrBuilder {
        private double value_;

        public static final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptor() {
            return com.google.crypto.tink.shaded.protobuf.WrappersProto.internal_static_google_protobuf_DoubleValue_descriptor;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder
        protected com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return com.google.crypto.tink.shaded.protobuf.WrappersProto.internal_static_google_protobuf_DoubleValue_fieldAccessorTable.ensureFieldAccessorsInitialized(com.google.crypto.tink.shaded.protobuf.DoubleValue.class, com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder.class);
        }

        private Builder() {
            maybeForceBuilderInitialization();
        }

        private Builder(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.BuilderParent parent) {
            super(parent);
            maybeForceBuilderInitialization();
        }

        private void maybeForceBuilderInitialization() {
            boolean z = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.alwaysUseFieldBuilders;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder clear() {
            super.clear();
            this.value_ = 0.0d;
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptorForType() {
            return com.google.crypto.tink.shaded.protobuf.WrappersProto.internal_static_google_protobuf_DoubleValue_descriptor;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public com.google.crypto.tink.shaded.protobuf.DoubleValue getDefaultInstanceForType() {
            return com.google.crypto.tink.shaded.protobuf.DoubleValue.getDefaultInstance();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.DoubleValue build() {
            com.google.crypto.tink.shaded.protobuf.DoubleValue result = buildPartial();
            if (!result.isInitialized()) {
                throw newUninitializedMessageException((com.google.crypto.tink.shaded.protobuf.Message) result);
            }
            return result;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.DoubleValue buildPartial() {
            com.google.crypto.tink.shaded.protobuf.DoubleValue result = new com.google.crypto.tink.shaded.protobuf.DoubleValue(this);
            result.value_ = this.value_;
            onBuilt();
            return result;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
        /* renamed from: clone */
        public com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder mo0clone() {
            return (com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder) super.mo0clone();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder setField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
            return (com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder) super.setField(field, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder clearField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            return (com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder) super.clearField(field);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder clearOneof(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
            return (com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder) super.clearOneof(oneof);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder setRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, int index, java.lang.Object value) {
            return (com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder) super.setRepeatedField(field, index, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder addRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
            return (com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder) super.addRepeatedField(field, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.Message other) {
            if (other instanceof com.google.crypto.tink.shaded.protobuf.DoubleValue) {
                return mergeFrom((com.google.crypto.tink.shaded.protobuf.DoubleValue) other);
            }
            super.mergeFrom(other);
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.DoubleValue other) {
            if (other == com.google.crypto.tink.shaded.protobuf.DoubleValue.getDefaultInstance()) {
                return this;
            }
            if (other.getValue() != 0.0d) {
                setValue(other.getValue());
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
        public com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            com.google.crypto.tink.shaded.protobuf.DoubleValue parsedMessage = null;
            try {
                try {
                    parsedMessage = (com.google.crypto.tink.shaded.protobuf.DoubleValue) com.google.crypto.tink.shaded.protobuf.DoubleValue.PARSER.parsePartialFrom(input, extensionRegistry);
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

        @Override // com.google.crypto.tink.shaded.protobuf.DoubleValueOrBuilder
        public double getValue() {
            return this.value_;
        }

        public com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder setValue(double value) {
            this.value_ = value;
            onChanged();
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder clearValue() {
            this.value_ = 0.0d;
            onChanged();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public final com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder setUnknownFields(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields) {
            return (com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder) super.setUnknownFields(unknownFields);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public final com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder mergeUnknownFields(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields) {
            return (com.google.crypto.tink.shaded.protobuf.DoubleValue.Builder) super.mergeUnknownFields(unknownFields);
        }
    }

    public static com.google.crypto.tink.shaded.protobuf.DoubleValue getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static com.google.crypto.tink.shaded.protobuf.DoubleValue of(double value) {
        return newBuilder().setValue(value).build();
    }

    public static com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.DoubleValue> parser() {
        return PARSER;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.DoubleValue> getParserForType() {
        return PARSER;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public com.google.crypto.tink.shaded.protobuf.DoubleValue getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }
}
