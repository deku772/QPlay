package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Method extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 implements com.google.crypto.tink.shaded.protobuf.MethodOrBuilder {
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 6;
    public static final int REQUEST_STREAMING_FIELD_NUMBER = 3;
    public static final int REQUEST_TYPE_URL_FIELD_NUMBER = 2;
    public static final int RESPONSE_STREAMING_FIELD_NUMBER = 5;
    public static final int RESPONSE_TYPE_URL_FIELD_NUMBER = 4;
    public static final int SYNTAX_FIELD_NUMBER = 7;
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;
    private volatile java.lang.Object name_;
    private java.util.List<com.google.crypto.tink.shaded.protobuf.Option> options_;
    private boolean requestStreaming_;
    private volatile java.lang.Object requestTypeUrl_;
    private boolean responseStreaming_;
    private volatile java.lang.Object responseTypeUrl_;
    private int syntax_;
    private static final com.google.crypto.tink.shaded.protobuf.Method DEFAULT_INSTANCE = new com.google.crypto.tink.shaded.protobuf.Method();
    private static final com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.Method> PARSER = new com.google.crypto.tink.shaded.protobuf.AbstractParser<com.google.crypto.tink.shaded.protobuf.Method>() { // from class: com.google.crypto.tink.shaded.protobuf.Method.1
        @Override // com.google.crypto.tink.shaded.protobuf.Parser
        public com.google.crypto.tink.shaded.protobuf.Method parsePartialFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return new com.google.crypto.tink.shaded.protobuf.Method(input, extensionRegistry);
        }
    };

    private Method(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.memoizedIsInitialized = (byte) -1;
    }

    private Method() {
        this.memoizedIsInitialized = (byte) -1;
        this.name_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        this.requestTypeUrl_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        this.responseTypeUrl_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        this.options_ = java.util.Collections.emptyList();
        this.syntax_ = 0;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
    protected java.lang.Object newInstance(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused) {
        return new com.google.crypto.tink.shaded.protobuf.Method();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet getUnknownFields() {
        return this.unknownFields;
    }

    private Method(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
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
                    try {
                        int tag = input.readTag();
                        if (tag == 0) {
                            done = true;
                        } else if (tag == 10) {
                            java.lang.String s = input.readStringRequireUtf8();
                            this.name_ = s;
                        } else if (tag == 18) {
                            java.lang.String s2 = input.readStringRequireUtf8();
                            this.requestTypeUrl_ = s2;
                        } else if (tag == 24) {
                            this.requestStreaming_ = input.readBool();
                        } else if (tag == 34) {
                            java.lang.String s3 = input.readStringRequireUtf8();
                            this.responseTypeUrl_ = s3;
                        } else if (tag == 40) {
                            this.responseStreaming_ = input.readBool();
                        } else if (tag == 50) {
                            int rawValue = mutable_bitField0_ & 1;
                            if (rawValue == 0) {
                                this.options_ = new java.util.ArrayList();
                                mutable_bitField0_ |= 1;
                            }
                            this.options_.add((com.google.crypto.tink.shaded.protobuf.Option) input.readMessage(com.google.crypto.tink.shaded.protobuf.Option.parser(), extensionRegistry));
                        } else if (tag == 56) {
                            int rawValue2 = input.readEnum();
                            this.syntax_ = rawValue2;
                        } else if (!parseUnknownField(input, unknownFields, extensionRegistry, tag)) {
                            done = true;
                        }
                    } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                        throw e.setUnfinishedMessage(this);
                    }
                } catch (java.io.IOException e2) {
                    throw new com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                }
            } finally {
                if ((mutable_bitField0_ & 1) != 0) {
                    this.options_ = java.util.Collections.unmodifiableList(this.options_);
                }
                this.unknownFields = unknownFields.build();
                makeExtensionsImmutable();
            }
        }
    }

    public static final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptor() {
        return com.google.crypto.tink.shaded.protobuf.ApiProto.internal_static_google_protobuf_Method_descriptor;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
    protected com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return com.google.crypto.tink.shaded.protobuf.ApiProto.internal_static_google_protobuf_Method_fieldAccessorTable.ensureFieldAccessorsInitialized(com.google.crypto.tink.shaded.protobuf.Method.class, com.google.crypto.tink.shaded.protobuf.Method.Builder.class);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MethodOrBuilder
    public java.lang.String getName() {
        java.lang.Object ref = this.name_;
        if (ref instanceof java.lang.String) {
            return (java.lang.String) ref;
        }
        com.google.crypto.tink.shaded.protobuf.ByteString bs = (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
        java.lang.String s = bs.toStringUtf8();
        this.name_ = s;
        return s;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MethodOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ByteString getNameBytes() {
        java.lang.Object ref = this.name_;
        if (ref instanceof java.lang.String) {
            com.google.crypto.tink.shaded.protobuf.ByteString b = com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8((java.lang.String) ref);
            this.name_ = b;
            return b;
        }
        return (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MethodOrBuilder
    public java.lang.String getRequestTypeUrl() {
        java.lang.Object ref = this.requestTypeUrl_;
        if (ref instanceof java.lang.String) {
            return (java.lang.String) ref;
        }
        com.google.crypto.tink.shaded.protobuf.ByteString bs = (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
        java.lang.String s = bs.toStringUtf8();
        this.requestTypeUrl_ = s;
        return s;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MethodOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ByteString getRequestTypeUrlBytes() {
        java.lang.Object ref = this.requestTypeUrl_;
        if (ref instanceof java.lang.String) {
            com.google.crypto.tink.shaded.protobuf.ByteString b = com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8((java.lang.String) ref);
            this.requestTypeUrl_ = b;
            return b;
        }
        return (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MethodOrBuilder
    public boolean getRequestStreaming() {
        return this.requestStreaming_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MethodOrBuilder
    public java.lang.String getResponseTypeUrl() {
        java.lang.Object ref = this.responseTypeUrl_;
        if (ref instanceof java.lang.String) {
            return (java.lang.String) ref;
        }
        com.google.crypto.tink.shaded.protobuf.ByteString bs = (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
        java.lang.String s = bs.toStringUtf8();
        this.responseTypeUrl_ = s;
        return s;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MethodOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ByteString getResponseTypeUrlBytes() {
        java.lang.Object ref = this.responseTypeUrl_;
        if (ref instanceof java.lang.String) {
            com.google.crypto.tink.shaded.protobuf.ByteString b = com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8((java.lang.String) ref);
            this.responseTypeUrl_ = b;
            return b;
        }
        return (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MethodOrBuilder
    public boolean getResponseStreaming() {
        return this.responseStreaming_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MethodOrBuilder
    public java.util.List<com.google.crypto.tink.shaded.protobuf.Option> getOptionsList() {
        return this.options_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MethodOrBuilder
    public java.util.List<? extends com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> getOptionsOrBuilderList() {
        return this.options_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MethodOrBuilder
    public int getOptionsCount() {
        return this.options_.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MethodOrBuilder
    public com.google.crypto.tink.shaded.protobuf.Option getOptions(int index) {
        return this.options_.get(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MethodOrBuilder
    public com.google.crypto.tink.shaded.protobuf.OptionOrBuilder getOptionsOrBuilder(int index) {
        return this.options_.get(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MethodOrBuilder
    public int getSyntaxValue() {
        return this.syntax_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MethodOrBuilder
    public com.google.crypto.tink.shaded.protobuf.Syntax getSyntax() {
        com.google.crypto.tink.shaded.protobuf.Syntax result = com.google.crypto.tink.shaded.protobuf.Syntax.valueOf(this.syntax_);
        return result == null ? com.google.crypto.tink.shaded.protobuf.Syntax.UNRECOGNIZED : result;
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
        if (!getNameBytes().isEmpty()) {
            com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.writeString(output, 1, this.name_);
        }
        if (!getRequestTypeUrlBytes().isEmpty()) {
            com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.writeString(output, 2, this.requestTypeUrl_);
        }
        boolean z = this.requestStreaming_;
        if (z) {
            output.writeBool(3, z);
        }
        if (!getResponseTypeUrlBytes().isEmpty()) {
            com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.writeString(output, 4, this.responseTypeUrl_);
        }
        boolean z2 = this.responseStreaming_;
        if (z2) {
            output.writeBool(5, z2);
        }
        for (int i = 0; i < this.options_.size(); i++) {
            output.writeMessage(6, this.options_.get(i));
        }
        int i2 = this.syntax_;
        if (i2 != com.google.crypto.tink.shaded.protobuf.Syntax.SYNTAX_PROTO2.getNumber()) {
            output.writeEnum(7, this.syntax_);
        }
        this.unknownFields.writeTo(output);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageLite
    public int getSerializedSize() {
        int size = this.memoizedSize;
        if (size != -1) {
            return size;
        }
        int size2 = getNameBytes().isEmpty() ? 0 : 0 + com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.computeStringSize(1, this.name_);
        if (!getRequestTypeUrlBytes().isEmpty()) {
            size2 += com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.computeStringSize(2, this.requestTypeUrl_);
        }
        boolean z = this.requestStreaming_;
        if (z) {
            size2 += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeBoolSize(3, z);
        }
        if (!getResponseTypeUrlBytes().isEmpty()) {
            size2 += com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.computeStringSize(4, this.responseTypeUrl_);
        }
        boolean z2 = this.responseStreaming_;
        if (z2) {
            size2 += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeBoolSize(5, z2);
        }
        for (int i = 0; i < this.options_.size(); i++) {
            size2 += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeMessageSize(6, this.options_.get(i));
        }
        int i2 = this.syntax_;
        if (i2 != com.google.crypto.tink.shaded.protobuf.Syntax.SYNTAX_PROTO2.getNumber()) {
            size2 += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeEnumSize(7, this.syntax_);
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
        if (!(obj instanceof com.google.crypto.tink.shaded.protobuf.Method)) {
            return super.equals(obj);
        }
        com.google.crypto.tink.shaded.protobuf.Method other = (com.google.crypto.tink.shaded.protobuf.Method) obj;
        return getName().equals(other.getName()) && getRequestTypeUrl().equals(other.getRequestTypeUrl()) && getRequestStreaming() == other.getRequestStreaming() && getResponseTypeUrl().equals(other.getResponseTypeUrl()) && getResponseStreaming() == other.getResponseStreaming() && getOptionsList().equals(other.getOptionsList()) && this.syntax_ == other.syntax_ && this.unknownFields.equals(other.unknownFields);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.Message
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int hash = (((((((((((((((((((((41 * 19) + getDescriptor().hashCode()) * 37) + 1) * 53) + getName().hashCode()) * 37) + 2) * 53) + getRequestTypeUrl().hashCode()) * 37) + 3) * 53) + com.google.crypto.tink.shaded.protobuf.Internal.hashBoolean(getRequestStreaming())) * 37) + 4) * 53) + getResponseTypeUrl().hashCode()) * 37) + 5) * 53) + com.google.crypto.tink.shaded.protobuf.Internal.hashBoolean(getResponseStreaming());
        if (getOptionsCount() > 0) {
            hash = (((hash * 37) + 6) * 53) + getOptionsList().hashCode();
        }
        int hash2 = (((((hash * 37) + 7) * 53) + this.syntax_) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = hash2;
        return hash2;
    }

    public static com.google.crypto.tink.shaded.protobuf.Method parseFrom(java.nio.ByteBuffer data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data);
    }

    public static com.google.crypto.tink.shaded.protobuf.Method parseFrom(java.nio.ByteBuffer data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.Method parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data);
    }

    public static com.google.crypto.tink.shaded.protobuf.Method parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.Method parseFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data);
    }

    public static com.google.crypto.tink.shaded.protobuf.Method parseFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.Method parseFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.Method) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static com.google.crypto.tink.shaded.protobuf.Method parseFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.Method) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.Method parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.Method) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
    }

    public static com.google.crypto.tink.shaded.protobuf.Method parseDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.Method) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.Method parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.Method) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static com.google.crypto.tink.shaded.protobuf.Method parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.Method) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.Method.Builder newBuilderForType() {
        return newBuilder();
    }

    public static com.google.crypto.tink.shaded.protobuf.Method.Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static com.google.crypto.tink.shaded.protobuf.Method.Builder newBuilder(com.google.crypto.tink.shaded.protobuf.Method prototype) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.Method.Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new com.google.crypto.tink.shaded.protobuf.Method.Builder() : new com.google.crypto.tink.shaded.protobuf.Method.Builder().mergeFrom(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
    public com.google.crypto.tink.shaded.protobuf.Method.Builder newBuilderForType(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.BuilderParent parent) {
        com.google.crypto.tink.shaded.protobuf.Method.Builder builder = new com.google.crypto.tink.shaded.protobuf.Method.Builder(parent);
        return builder;
    }

    public static final class Builder extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<com.google.crypto.tink.shaded.protobuf.Method.Builder> implements com.google.crypto.tink.shaded.protobuf.MethodOrBuilder {
        private int bitField0_;
        private java.lang.Object name_;
        private com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> optionsBuilder_;
        private java.util.List<com.google.crypto.tink.shaded.protobuf.Option> options_;
        private boolean requestStreaming_;
        private java.lang.Object requestTypeUrl_;
        private boolean responseStreaming_;
        private java.lang.Object responseTypeUrl_;
        private int syntax_;

        public static final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptor() {
            return com.google.crypto.tink.shaded.protobuf.ApiProto.internal_static_google_protobuf_Method_descriptor;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder
        protected com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return com.google.crypto.tink.shaded.protobuf.ApiProto.internal_static_google_protobuf_Method_fieldAccessorTable.ensureFieldAccessorsInitialized(com.google.crypto.tink.shaded.protobuf.Method.class, com.google.crypto.tink.shaded.protobuf.Method.Builder.class);
        }

        private Builder() {
            this.name_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            this.requestTypeUrl_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            this.responseTypeUrl_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            this.options_ = java.util.Collections.emptyList();
            this.syntax_ = 0;
            maybeForceBuilderInitialization();
        }

        private Builder(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.BuilderParent parent) {
            super(parent);
            this.name_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            this.requestTypeUrl_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            this.responseTypeUrl_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            this.options_ = java.util.Collections.emptyList();
            this.syntax_ = 0;
            maybeForceBuilderInitialization();
        }

        private void maybeForceBuilderInitialization() {
            if (com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.alwaysUseFieldBuilders) {
                getOptionsFieldBuilder();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Method.Builder clear() {
            super.clear();
            this.name_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            this.requestTypeUrl_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            this.requestStreaming_ = false;
            this.responseTypeUrl_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            this.responseStreaming_ = false;
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> repeatedFieldBuilderV3 = this.optionsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                this.options_ = java.util.Collections.emptyList();
                this.bitField0_ &= -2;
            } else {
                repeatedFieldBuilderV3.clear();
            }
            this.syntax_ = 0;
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptorForType() {
            return com.google.crypto.tink.shaded.protobuf.ApiProto.internal_static_google_protobuf_Method_descriptor;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public com.google.crypto.tink.shaded.protobuf.Method getDefaultInstanceForType() {
            return com.google.crypto.tink.shaded.protobuf.Method.getDefaultInstance();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Method build() {
            com.google.crypto.tink.shaded.protobuf.Method result = buildPartial();
            if (!result.isInitialized()) {
                throw newUninitializedMessageException((com.google.crypto.tink.shaded.protobuf.Message) result);
            }
            return result;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Method buildPartial() {
            com.google.crypto.tink.shaded.protobuf.Method result = new com.google.crypto.tink.shaded.protobuf.Method(this);
            int i = this.bitField0_;
            result.name_ = this.name_;
            result.requestTypeUrl_ = this.requestTypeUrl_;
            result.requestStreaming_ = this.requestStreaming_;
            result.responseTypeUrl_ = this.responseTypeUrl_;
            result.responseStreaming_ = this.responseStreaming_;
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> repeatedFieldBuilderV3 = this.optionsBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                result.options_ = repeatedFieldBuilderV3.build();
            } else {
                if ((this.bitField0_ & 1) != 0) {
                    this.options_ = java.util.Collections.unmodifiableList(this.options_);
                    this.bitField0_ &= -2;
                }
                result.options_ = this.options_;
            }
            result.syntax_ = this.syntax_;
            onBuilt();
            return result;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
        /* renamed from: clone */
        public com.google.crypto.tink.shaded.protobuf.Method.Builder mo0clone() {
            return (com.google.crypto.tink.shaded.protobuf.Method.Builder) super.mo0clone();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Method.Builder setField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
            return (com.google.crypto.tink.shaded.protobuf.Method.Builder) super.setField(field, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Method.Builder clearField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            return (com.google.crypto.tink.shaded.protobuf.Method.Builder) super.clearField(field);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Method.Builder clearOneof(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
            return (com.google.crypto.tink.shaded.protobuf.Method.Builder) super.clearOneof(oneof);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Method.Builder setRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, int index, java.lang.Object value) {
            return (com.google.crypto.tink.shaded.protobuf.Method.Builder) super.setRepeatedField(field, index, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Method.Builder addRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
            return (com.google.crypto.tink.shaded.protobuf.Method.Builder) super.addRepeatedField(field, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Method.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.Message other) {
            if (other instanceof com.google.crypto.tink.shaded.protobuf.Method) {
                return mergeFrom((com.google.crypto.tink.shaded.protobuf.Method) other);
            }
            super.mergeFrom(other);
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Method.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.Method other) {
            if (other == com.google.crypto.tink.shaded.protobuf.Method.getDefaultInstance()) {
                return this;
            }
            if (!other.getName().isEmpty()) {
                this.name_ = other.name_;
                onChanged();
            }
            if (!other.getRequestTypeUrl().isEmpty()) {
                this.requestTypeUrl_ = other.requestTypeUrl_;
                onChanged();
            }
            if (other.getRequestStreaming()) {
                setRequestStreaming(other.getRequestStreaming());
            }
            if (!other.getResponseTypeUrl().isEmpty()) {
                this.responseTypeUrl_ = other.responseTypeUrl_;
                onChanged();
            }
            if (other.getResponseStreaming()) {
                setResponseStreaming(other.getResponseStreaming());
            }
            if (this.optionsBuilder_ == null) {
                if (!other.options_.isEmpty()) {
                    if (this.options_.isEmpty()) {
                        this.options_ = other.options_;
                        this.bitField0_ &= -2;
                    } else {
                        ensureOptionsIsMutable();
                        this.options_.addAll(other.options_);
                    }
                    onChanged();
                }
            } else if (!other.options_.isEmpty()) {
                if (!this.optionsBuilder_.isEmpty()) {
                    this.optionsBuilder_.addAllMessages(other.options_);
                } else {
                    this.optionsBuilder_.dispose();
                    com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> optionsFieldBuilder = null;
                    this.optionsBuilder_ = null;
                    this.options_ = other.options_;
                    this.bitField0_ &= -2;
                    if (com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.alwaysUseFieldBuilders) {
                        optionsFieldBuilder = getOptionsFieldBuilder();
                    }
                    this.optionsBuilder_ = optionsFieldBuilder;
                }
            }
            if (other.syntax_ != 0) {
                setSyntaxValue(other.getSyntaxValue());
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
        public com.google.crypto.tink.shaded.protobuf.Method.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            com.google.crypto.tink.shaded.protobuf.Method parsedMessage = null;
            try {
                try {
                    parsedMessage = (com.google.crypto.tink.shaded.protobuf.Method) com.google.crypto.tink.shaded.protobuf.Method.PARSER.parsePartialFrom(input, extensionRegistry);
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

        @Override // com.google.crypto.tink.shaded.protobuf.MethodOrBuilder
        public java.lang.String getName() {
            java.lang.Object ref = this.name_;
            if (!(ref instanceof java.lang.String)) {
                com.google.crypto.tink.shaded.protobuf.ByteString bs = (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
                java.lang.String s = bs.toStringUtf8();
                this.name_ = s;
                return s;
            }
            return (java.lang.String) ref;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MethodOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ByteString getNameBytes() {
            java.lang.Object ref = this.name_;
            if (ref instanceof java.lang.String) {
                com.google.crypto.tink.shaded.protobuf.ByteString b = com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8((java.lang.String) ref);
                this.name_ = b;
                return b;
            }
            return (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
        }

        public com.google.crypto.tink.shaded.protobuf.Method.Builder setName(java.lang.String value) {
            if (value == null) {
                throw new java.lang.NullPointerException();
            }
            this.name_ = value;
            onChanged();
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Method.Builder clearName() {
            this.name_ = com.google.crypto.tink.shaded.protobuf.Method.getDefaultInstance().getName();
            onChanged();
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Method.Builder setNameBytes(com.google.crypto.tink.shaded.protobuf.ByteString value) throws java.lang.IllegalArgumentException {
            if (value == null) {
                throw new java.lang.NullPointerException();
            }
            com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.checkByteStringIsUtf8(value);
            this.name_ = value;
            onChanged();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MethodOrBuilder
        public java.lang.String getRequestTypeUrl() {
            java.lang.Object ref = this.requestTypeUrl_;
            if (!(ref instanceof java.lang.String)) {
                com.google.crypto.tink.shaded.protobuf.ByteString bs = (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
                java.lang.String s = bs.toStringUtf8();
                this.requestTypeUrl_ = s;
                return s;
            }
            return (java.lang.String) ref;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MethodOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ByteString getRequestTypeUrlBytes() {
            java.lang.Object ref = this.requestTypeUrl_;
            if (ref instanceof java.lang.String) {
                com.google.crypto.tink.shaded.protobuf.ByteString b = com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8((java.lang.String) ref);
                this.requestTypeUrl_ = b;
                return b;
            }
            return (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
        }

        public com.google.crypto.tink.shaded.protobuf.Method.Builder setRequestTypeUrl(java.lang.String value) {
            if (value == null) {
                throw new java.lang.NullPointerException();
            }
            this.requestTypeUrl_ = value;
            onChanged();
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Method.Builder clearRequestTypeUrl() {
            this.requestTypeUrl_ = com.google.crypto.tink.shaded.protobuf.Method.getDefaultInstance().getRequestTypeUrl();
            onChanged();
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Method.Builder setRequestTypeUrlBytes(com.google.crypto.tink.shaded.protobuf.ByteString value) throws java.lang.IllegalArgumentException {
            if (value == null) {
                throw new java.lang.NullPointerException();
            }
            com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.checkByteStringIsUtf8(value);
            this.requestTypeUrl_ = value;
            onChanged();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MethodOrBuilder
        public boolean getRequestStreaming() {
            return this.requestStreaming_;
        }

        public com.google.crypto.tink.shaded.protobuf.Method.Builder setRequestStreaming(boolean value) {
            this.requestStreaming_ = value;
            onChanged();
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Method.Builder clearRequestStreaming() {
            this.requestStreaming_ = false;
            onChanged();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MethodOrBuilder
        public java.lang.String getResponseTypeUrl() {
            java.lang.Object ref = this.responseTypeUrl_;
            if (!(ref instanceof java.lang.String)) {
                com.google.crypto.tink.shaded.protobuf.ByteString bs = (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
                java.lang.String s = bs.toStringUtf8();
                this.responseTypeUrl_ = s;
                return s;
            }
            return (java.lang.String) ref;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MethodOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ByteString getResponseTypeUrlBytes() {
            java.lang.Object ref = this.responseTypeUrl_;
            if (ref instanceof java.lang.String) {
                com.google.crypto.tink.shaded.protobuf.ByteString b = com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8((java.lang.String) ref);
                this.responseTypeUrl_ = b;
                return b;
            }
            return (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
        }

        public com.google.crypto.tink.shaded.protobuf.Method.Builder setResponseTypeUrl(java.lang.String value) {
            if (value == null) {
                throw new java.lang.NullPointerException();
            }
            this.responseTypeUrl_ = value;
            onChanged();
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Method.Builder clearResponseTypeUrl() {
            this.responseTypeUrl_ = com.google.crypto.tink.shaded.protobuf.Method.getDefaultInstance().getResponseTypeUrl();
            onChanged();
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Method.Builder setResponseTypeUrlBytes(com.google.crypto.tink.shaded.protobuf.ByteString value) throws java.lang.IllegalArgumentException {
            if (value == null) {
                throw new java.lang.NullPointerException();
            }
            com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.checkByteStringIsUtf8(value);
            this.responseTypeUrl_ = value;
            onChanged();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MethodOrBuilder
        public boolean getResponseStreaming() {
            return this.responseStreaming_;
        }

        public com.google.crypto.tink.shaded.protobuf.Method.Builder setResponseStreaming(boolean value) {
            this.responseStreaming_ = value;
            onChanged();
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Method.Builder clearResponseStreaming() {
            this.responseStreaming_ = false;
            onChanged();
            return this;
        }

        private void ensureOptionsIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.options_ = new java.util.ArrayList(this.options_);
                this.bitField0_ |= 1;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MethodOrBuilder
        public java.util.List<com.google.crypto.tink.shaded.protobuf.Option> getOptionsList() {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> repeatedFieldBuilderV3 = this.optionsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                return java.util.Collections.unmodifiableList(this.options_);
            }
            return repeatedFieldBuilderV3.getMessageList();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MethodOrBuilder
        public int getOptionsCount() {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> repeatedFieldBuilderV3 = this.optionsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                return this.options_.size();
            }
            return repeatedFieldBuilderV3.getCount();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MethodOrBuilder
        public com.google.crypto.tink.shaded.protobuf.Option getOptions(int index) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> repeatedFieldBuilderV3 = this.optionsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                return this.options_.get(index);
            }
            return (com.google.crypto.tink.shaded.protobuf.Option) repeatedFieldBuilderV3.getMessage(index);
        }

        public com.google.crypto.tink.shaded.protobuf.Method.Builder setOptions(int index, com.google.crypto.tink.shaded.protobuf.Option value) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> repeatedFieldBuilderV3 = this.optionsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                if (value == null) {
                    throw new java.lang.NullPointerException();
                }
                ensureOptionsIsMutable();
                this.options_.set(index, value);
                onChanged();
            } else {
                repeatedFieldBuilderV3.setMessage(index, value);
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Method.Builder setOptions(int index, com.google.crypto.tink.shaded.protobuf.Option.Builder builderForValue) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> repeatedFieldBuilderV3 = this.optionsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureOptionsIsMutable();
                this.options_.set(index, builderForValue.build());
                onChanged();
            } else {
                repeatedFieldBuilderV3.setMessage(index, builderForValue.build());
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Method.Builder addOptions(com.google.crypto.tink.shaded.protobuf.Option value) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> repeatedFieldBuilderV3 = this.optionsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                if (value == null) {
                    throw new java.lang.NullPointerException();
                }
                ensureOptionsIsMutable();
                this.options_.add(value);
                onChanged();
            } else {
                repeatedFieldBuilderV3.addMessage(value);
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Method.Builder addOptions(int index, com.google.crypto.tink.shaded.protobuf.Option value) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> repeatedFieldBuilderV3 = this.optionsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                if (value == null) {
                    throw new java.lang.NullPointerException();
                }
                ensureOptionsIsMutable();
                this.options_.add(index, value);
                onChanged();
            } else {
                repeatedFieldBuilderV3.addMessage(index, value);
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Method.Builder addOptions(com.google.crypto.tink.shaded.protobuf.Option.Builder builderForValue) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> repeatedFieldBuilderV3 = this.optionsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureOptionsIsMutable();
                this.options_.add(builderForValue.build());
                onChanged();
            } else {
                repeatedFieldBuilderV3.addMessage(builderForValue.build());
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Method.Builder addOptions(int index, com.google.crypto.tink.shaded.protobuf.Option.Builder builderForValue) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> repeatedFieldBuilderV3 = this.optionsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureOptionsIsMutable();
                this.options_.add(index, builderForValue.build());
                onChanged();
            } else {
                repeatedFieldBuilderV3.addMessage(index, builderForValue.build());
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Method.Builder addAllOptions(java.lang.Iterable<? extends com.google.crypto.tink.shaded.protobuf.Option> values) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> repeatedFieldBuilderV3 = this.optionsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureOptionsIsMutable();
                com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder.addAll((java.lang.Iterable) values, (java.util.List) this.options_);
                onChanged();
            } else {
                repeatedFieldBuilderV3.addAllMessages(values);
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Method.Builder clearOptions() {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> repeatedFieldBuilderV3 = this.optionsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                this.options_ = java.util.Collections.emptyList();
                this.bitField0_ &= -2;
                onChanged();
            } else {
                repeatedFieldBuilderV3.clear();
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Method.Builder removeOptions(int index) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> repeatedFieldBuilderV3 = this.optionsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureOptionsIsMutable();
                this.options_.remove(index);
                onChanged();
            } else {
                repeatedFieldBuilderV3.remove(index);
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Option.Builder getOptionsBuilder(int index) {
            return (com.google.crypto.tink.shaded.protobuf.Option.Builder) getOptionsFieldBuilder().getBuilder(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MethodOrBuilder
        public com.google.crypto.tink.shaded.protobuf.OptionOrBuilder getOptionsOrBuilder(int index) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> repeatedFieldBuilderV3 = this.optionsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                return this.options_.get(index);
            }
            return (com.google.crypto.tink.shaded.protobuf.OptionOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MethodOrBuilder
        public java.util.List<? extends com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> getOptionsOrBuilderList() {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> repeatedFieldBuilderV3 = this.optionsBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                return repeatedFieldBuilderV3.getMessageOrBuilderList();
            }
            return java.util.Collections.unmodifiableList(this.options_);
        }

        public com.google.crypto.tink.shaded.protobuf.Option.Builder addOptionsBuilder() {
            return (com.google.crypto.tink.shaded.protobuf.Option.Builder) getOptionsFieldBuilder().addBuilder(com.google.crypto.tink.shaded.protobuf.Option.getDefaultInstance());
        }

        public com.google.crypto.tink.shaded.protobuf.Option.Builder addOptionsBuilder(int index) {
            return (com.google.crypto.tink.shaded.protobuf.Option.Builder) getOptionsFieldBuilder().addBuilder(index, com.google.crypto.tink.shaded.protobuf.Option.getDefaultInstance());
        }

        public java.util.List<com.google.crypto.tink.shaded.protobuf.Option.Builder> getOptionsBuilderList() {
            return getOptionsFieldBuilder().getBuilderList();
        }

        private com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> getOptionsFieldBuilder() {
            if (this.optionsBuilder_ == null) {
                this.optionsBuilder_ = new com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<>(this.options_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                this.options_ = null;
            }
            return this.optionsBuilder_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MethodOrBuilder
        public int getSyntaxValue() {
            return this.syntax_;
        }

        public com.google.crypto.tink.shaded.protobuf.Method.Builder setSyntaxValue(int value) {
            this.syntax_ = value;
            onChanged();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MethodOrBuilder
        public com.google.crypto.tink.shaded.protobuf.Syntax getSyntax() {
            com.google.crypto.tink.shaded.protobuf.Syntax result = com.google.crypto.tink.shaded.protobuf.Syntax.valueOf(this.syntax_);
            return result == null ? com.google.crypto.tink.shaded.protobuf.Syntax.UNRECOGNIZED : result;
        }

        public com.google.crypto.tink.shaded.protobuf.Method.Builder setSyntax(com.google.crypto.tink.shaded.protobuf.Syntax value) {
            if (value == null) {
                throw new java.lang.NullPointerException();
            }
            this.syntax_ = value.getNumber();
            onChanged();
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Method.Builder clearSyntax() {
            this.syntax_ = 0;
            onChanged();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public final com.google.crypto.tink.shaded.protobuf.Method.Builder setUnknownFields(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields) {
            return (com.google.crypto.tink.shaded.protobuf.Method.Builder) super.setUnknownFields(unknownFields);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public final com.google.crypto.tink.shaded.protobuf.Method.Builder mergeUnknownFields(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields) {
            return (com.google.crypto.tink.shaded.protobuf.Method.Builder) super.mergeUnknownFields(unknownFields);
        }
    }

    public static com.google.crypto.tink.shaded.protobuf.Method getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.Method> parser() {
        return PARSER;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.Method> getParserForType() {
        return PARSER;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public com.google.crypto.tink.shaded.protobuf.Method getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }
}
