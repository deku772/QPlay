package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Any extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 implements com.google.crypto.tink.shaded.protobuf.AnyOrBuilder {
    private static final com.google.crypto.tink.shaded.protobuf.Any DEFAULT_INSTANCE = new com.google.crypto.tink.shaded.protobuf.Any();
    private static final com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.Any> PARSER = new com.google.crypto.tink.shaded.protobuf.AbstractParser<com.google.crypto.tink.shaded.protobuf.Any>() { // from class: com.google.crypto.tink.shaded.protobuf.Any.1
        @Override // com.google.crypto.tink.shaded.protobuf.Parser
        public com.google.crypto.tink.shaded.protobuf.Any parsePartialFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return new com.google.crypto.tink.shaded.protobuf.Any(input, extensionRegistry);
        }
    };
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private volatile com.google.crypto.tink.shaded.protobuf.Message cachedUnpackValue;
    private byte memoizedIsInitialized;
    private volatile java.lang.Object typeUrl_;
    private com.google.crypto.tink.shaded.protobuf.ByteString value_;

    private Any(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.memoizedIsInitialized = (byte) -1;
    }

    private Any() {
        this.memoizedIsInitialized = (byte) -1;
        this.typeUrl_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        this.value_ = com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
    protected java.lang.Object newInstance(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused) {
        return new com.google.crypto.tink.shaded.protobuf.Any();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet getUnknownFields() {
        return this.unknownFields;
    }

    private Any(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        this();
        if (extensionRegistry == null) {
            throw new java.lang.NullPointerException();
        }
        com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.Builder unknownFields = com.google.crypto.tink.shaded.protobuf.UnknownFieldSet.newBuilder();
        boolean done = false;
        while (!done) {
            try {
                try {
                    try {
                        int tag = input.readTag();
                        if (tag == 0) {
                            done = true;
                        } else if (tag == 10) {
                            java.lang.String s = input.readStringRequireUtf8();
                            this.typeUrl_ = s;
                        } else if (tag == 18) {
                            this.value_ = input.readBytes();
                        } else if (!parseUnknownField(input, unknownFields, extensionRegistry, tag)) {
                            done = true;
                        }
                    } catch (java.io.IOException e) {
                        throw new com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException(e).setUnfinishedMessage(this);
                    }
                } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e2) {
                    throw e2.setUnfinishedMessage(this);
                }
            } finally {
                this.unknownFields = unknownFields.build();
                makeExtensionsImmutable();
            }
        }
    }

    public static final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptor() {
        return com.google.crypto.tink.shaded.protobuf.AnyProto.internal_static_google_protobuf_Any_descriptor;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
    protected com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return com.google.crypto.tink.shaded.protobuf.AnyProto.internal_static_google_protobuf_Any_fieldAccessorTable.ensureFieldAccessorsInitialized(com.google.crypto.tink.shaded.protobuf.Any.class, com.google.crypto.tink.shaded.protobuf.Any.Builder.class);
    }

    private static java.lang.String getTypeUrl(java.lang.String typeUrlPrefix, com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor descriptor) {
        if (!typeUrlPrefix.endsWith("/")) {
            return typeUrlPrefix + "/" + descriptor.getFullName();
        }
        return typeUrlPrefix + descriptor.getFullName();
    }

    private static java.lang.String getTypeNameFromTypeUrl(java.lang.String typeUrl) {
        int pos = typeUrl.lastIndexOf(47);
        return pos == -1 ? com.share.connect.ShareLinkService.ACTION_INIT_SERVICE : typeUrl.substring(pos + 1);
    }

    public static <T extends com.google.crypto.tink.shaded.protobuf.Message> com.google.crypto.tink.shaded.protobuf.Any pack(T message) {
        return newBuilder().setTypeUrl(getTypeUrl("type.googleapis.com", message.getDescriptorForType())).setValue(message.toByteString()).build();
    }

    public static <T extends com.google.crypto.tink.shaded.protobuf.Message> com.google.crypto.tink.shaded.protobuf.Any pack(T message, java.lang.String typeUrlPrefix) {
        return newBuilder().setTypeUrl(getTypeUrl(typeUrlPrefix, message.getDescriptorForType())).setValue(message.toByteString()).build();
    }

    public <T extends com.google.crypto.tink.shaded.protobuf.Message> boolean is(java.lang.Class<T> clazz) {
        return getTypeNameFromTypeUrl(getTypeUrl()).equals(((com.google.crypto.tink.shaded.protobuf.Message) com.google.crypto.tink.shaded.protobuf.Internal.getDefaultInstance(clazz)).getDescriptorForType().getFullName());
    }

    public <T extends com.google.crypto.tink.shaded.protobuf.Message> T unpack(java.lang.Class<T> cls) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        boolean z = false;
        if (this.cachedUnpackValue != null) {
            if (this.cachedUnpackValue.getClass() == cls) {
                return (T) this.cachedUnpackValue;
            }
            z = true;
        }
        if (z || !is(cls)) {
            throw new com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException("Type of the Any message does not match the given class.");
        }
        T t = (T) ((com.google.crypto.tink.shaded.protobuf.Message) com.google.crypto.tink.shaded.protobuf.Internal.getDefaultInstance(cls)).getParserForType().parseFrom(getValue());
        this.cachedUnpackValue = t;
        return t;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AnyOrBuilder
    public java.lang.String getTypeUrl() {
        java.lang.Object ref = this.typeUrl_;
        if (ref instanceof java.lang.String) {
            return (java.lang.String) ref;
        }
        com.google.crypto.tink.shaded.protobuf.ByteString bs = (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
        java.lang.String s = bs.toStringUtf8();
        this.typeUrl_ = s;
        return s;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AnyOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ByteString getTypeUrlBytes() {
        java.lang.Object ref = this.typeUrl_;
        if (ref instanceof java.lang.String) {
            com.google.crypto.tink.shaded.protobuf.ByteString b = com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8((java.lang.String) ref);
            this.typeUrl_ = b;
            return b;
        }
        return (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AnyOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ByteString getValue() {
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
        if (!getTypeUrlBytes().isEmpty()) {
            com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.writeString(output, 1, this.typeUrl_);
        }
        if (!this.value_.isEmpty()) {
            output.writeBytes(2, this.value_);
        }
        this.unknownFields.writeTo(output);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageLite
    public int getSerializedSize() {
        int size = this.memoizedSize;
        if (size != -1) {
            return size;
        }
        int size2 = getTypeUrlBytes().isEmpty() ? 0 : 0 + com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.computeStringSize(1, this.typeUrl_);
        if (!this.value_.isEmpty()) {
            size2 += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeBytesSize(2, this.value_);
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
        if (!(obj instanceof com.google.crypto.tink.shaded.protobuf.Any)) {
            return super.equals(obj);
        }
        com.google.crypto.tink.shaded.protobuf.Any other = (com.google.crypto.tink.shaded.protobuf.Any) obj;
        return getTypeUrl().equals(other.getTypeUrl()) && getValue().equals(other.getValue()) && this.unknownFields.equals(other.unknownFields);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.Message
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int hash = (((((((((((41 * 19) + getDescriptor().hashCode()) * 37) + 1) * 53) + getTypeUrl().hashCode()) * 37) + 2) * 53) + getValue().hashCode()) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = hash;
        return hash;
    }

    public static com.google.crypto.tink.shaded.protobuf.Any parseFrom(java.nio.ByteBuffer data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data);
    }

    public static com.google.crypto.tink.shaded.protobuf.Any parseFrom(java.nio.ByteBuffer data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.Any parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data);
    }

    public static com.google.crypto.tink.shaded.protobuf.Any parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.Any parseFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data);
    }

    public static com.google.crypto.tink.shaded.protobuf.Any parseFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.Any parseFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.Any) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static com.google.crypto.tink.shaded.protobuf.Any parseFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.Any) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.Any parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.Any) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
    }

    public static com.google.crypto.tink.shaded.protobuf.Any parseDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.Any) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.Any parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.Any) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static com.google.crypto.tink.shaded.protobuf.Any parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.Any) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.Any.Builder newBuilderForType() {
        return newBuilder();
    }

    public static com.google.crypto.tink.shaded.protobuf.Any.Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static com.google.crypto.tink.shaded.protobuf.Any.Builder newBuilder(com.google.crypto.tink.shaded.protobuf.Any prototype) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.Any.Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new com.google.crypto.tink.shaded.protobuf.Any.Builder() : new com.google.crypto.tink.shaded.protobuf.Any.Builder().mergeFrom(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
    public com.google.crypto.tink.shaded.protobuf.Any.Builder newBuilderForType(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.BuilderParent parent) {
        com.google.crypto.tink.shaded.protobuf.Any.Builder builder = new com.google.crypto.tink.shaded.protobuf.Any.Builder(parent);
        return builder;
    }

    public static final class Builder extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<com.google.crypto.tink.shaded.protobuf.Any.Builder> implements com.google.crypto.tink.shaded.protobuf.AnyOrBuilder {
        private java.lang.Object typeUrl_;
        private com.google.crypto.tink.shaded.protobuf.ByteString value_;

        public static final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptor() {
            return com.google.crypto.tink.shaded.protobuf.AnyProto.internal_static_google_protobuf_Any_descriptor;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder
        protected com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return com.google.crypto.tink.shaded.protobuf.AnyProto.internal_static_google_protobuf_Any_fieldAccessorTable.ensureFieldAccessorsInitialized(com.google.crypto.tink.shaded.protobuf.Any.class, com.google.crypto.tink.shaded.protobuf.Any.Builder.class);
        }

        private Builder() {
            this.typeUrl_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            this.value_ = com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY;
            maybeForceBuilderInitialization();
        }

        private Builder(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.BuilderParent parent) {
            super(parent);
            this.typeUrl_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            this.value_ = com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY;
            maybeForceBuilderInitialization();
        }

        private void maybeForceBuilderInitialization() {
            boolean z = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.alwaysUseFieldBuilders;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Any.Builder clear() {
            super.clear();
            this.typeUrl_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            this.value_ = com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY;
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptorForType() {
            return com.google.crypto.tink.shaded.protobuf.AnyProto.internal_static_google_protobuf_Any_descriptor;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public com.google.crypto.tink.shaded.protobuf.Any getDefaultInstanceForType() {
            return com.google.crypto.tink.shaded.protobuf.Any.getDefaultInstance();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Any build() {
            com.google.crypto.tink.shaded.protobuf.Any result = buildPartial();
            if (!result.isInitialized()) {
                throw newUninitializedMessageException((com.google.crypto.tink.shaded.protobuf.Message) result);
            }
            return result;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Any buildPartial() {
            com.google.crypto.tink.shaded.protobuf.Any result = new com.google.crypto.tink.shaded.protobuf.Any(this);
            result.typeUrl_ = this.typeUrl_;
            result.value_ = this.value_;
            onBuilt();
            return result;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
        /* renamed from: clone */
        public com.google.crypto.tink.shaded.protobuf.Any.Builder mo0clone() {
            return (com.google.crypto.tink.shaded.protobuf.Any.Builder) super.mo0clone();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Any.Builder setField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
            return (com.google.crypto.tink.shaded.protobuf.Any.Builder) super.setField(field, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Any.Builder clearField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            return (com.google.crypto.tink.shaded.protobuf.Any.Builder) super.clearField(field);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Any.Builder clearOneof(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
            return (com.google.crypto.tink.shaded.protobuf.Any.Builder) super.clearOneof(oneof);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Any.Builder setRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, int index, java.lang.Object value) {
            return (com.google.crypto.tink.shaded.protobuf.Any.Builder) super.setRepeatedField(field, index, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Any.Builder addRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
            return (com.google.crypto.tink.shaded.protobuf.Any.Builder) super.addRepeatedField(field, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Any.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.Message other) {
            if (other instanceof com.google.crypto.tink.shaded.protobuf.Any) {
                return mergeFrom((com.google.crypto.tink.shaded.protobuf.Any) other);
            }
            super.mergeFrom(other);
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Any.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.Any other) {
            if (other == com.google.crypto.tink.shaded.protobuf.Any.getDefaultInstance()) {
                return this;
            }
            if (!other.getTypeUrl().isEmpty()) {
                this.typeUrl_ = other.typeUrl_;
                onChanged();
            }
            if (other.getValue() != com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY) {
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
        public com.google.crypto.tink.shaded.protobuf.Any.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            com.google.crypto.tink.shaded.protobuf.Any parsedMessage = null;
            try {
                try {
                    parsedMessage = (com.google.crypto.tink.shaded.protobuf.Any) com.google.crypto.tink.shaded.protobuf.Any.PARSER.parsePartialFrom(input, extensionRegistry);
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

        @Override // com.google.crypto.tink.shaded.protobuf.AnyOrBuilder
        public java.lang.String getTypeUrl() {
            java.lang.Object ref = this.typeUrl_;
            if (!(ref instanceof java.lang.String)) {
                com.google.crypto.tink.shaded.protobuf.ByteString bs = (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
                java.lang.String s = bs.toStringUtf8();
                this.typeUrl_ = s;
                return s;
            }
            return (java.lang.String) ref;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AnyOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ByteString getTypeUrlBytes() {
            java.lang.Object ref = this.typeUrl_;
            if (ref instanceof java.lang.String) {
                com.google.crypto.tink.shaded.protobuf.ByteString b = com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8((java.lang.String) ref);
                this.typeUrl_ = b;
                return b;
            }
            return (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
        }

        public com.google.crypto.tink.shaded.protobuf.Any.Builder setTypeUrl(java.lang.String value) {
            if (value == null) {
                throw new java.lang.NullPointerException();
            }
            this.typeUrl_ = value;
            onChanged();
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Any.Builder clearTypeUrl() {
            this.typeUrl_ = com.google.crypto.tink.shaded.protobuf.Any.getDefaultInstance().getTypeUrl();
            onChanged();
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Any.Builder setTypeUrlBytes(com.google.crypto.tink.shaded.protobuf.ByteString value) throws java.lang.IllegalArgumentException {
            if (value == null) {
                throw new java.lang.NullPointerException();
            }
            com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.checkByteStringIsUtf8(value);
            this.typeUrl_ = value;
            onChanged();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AnyOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ByteString getValue() {
            return this.value_;
        }

        public com.google.crypto.tink.shaded.protobuf.Any.Builder setValue(com.google.crypto.tink.shaded.protobuf.ByteString value) {
            if (value == null) {
                throw new java.lang.NullPointerException();
            }
            this.value_ = value;
            onChanged();
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Any.Builder clearValue() {
            this.value_ = com.google.crypto.tink.shaded.protobuf.Any.getDefaultInstance().getValue();
            onChanged();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public final com.google.crypto.tink.shaded.protobuf.Any.Builder setUnknownFields(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields) {
            return (com.google.crypto.tink.shaded.protobuf.Any.Builder) super.setUnknownFields(unknownFields);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public final com.google.crypto.tink.shaded.protobuf.Any.Builder mergeUnknownFields(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields) {
            return (com.google.crypto.tink.shaded.protobuf.Any.Builder) super.mergeUnknownFields(unknownFields);
        }
    }

    public static com.google.crypto.tink.shaded.protobuf.Any getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.Any> parser() {
        return PARSER;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.Any> getParserForType() {
        return PARSER;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public com.google.crypto.tink.shaded.protobuf.Any getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }
}
