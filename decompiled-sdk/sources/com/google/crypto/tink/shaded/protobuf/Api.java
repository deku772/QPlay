package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Api extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 implements com.google.crypto.tink.shaded.protobuf.ApiOrBuilder {
    public static final int METHODS_FIELD_NUMBER = 2;
    public static final int MIXINS_FIELD_NUMBER = 6;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 5;
    public static final int SYNTAX_FIELD_NUMBER = 7;
    public static final int VERSION_FIELD_NUMBER = 4;
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;
    private java.util.List<com.google.crypto.tink.shaded.protobuf.Method> methods_;
    private java.util.List<com.google.crypto.tink.shaded.protobuf.Mixin> mixins_;
    private volatile java.lang.Object name_;
    private java.util.List<com.google.crypto.tink.shaded.protobuf.Option> options_;
    private com.google.crypto.tink.shaded.protobuf.SourceContext sourceContext_;
    private int syntax_;
    private volatile java.lang.Object version_;
    private static final com.google.crypto.tink.shaded.protobuf.Api DEFAULT_INSTANCE = new com.google.crypto.tink.shaded.protobuf.Api();
    private static final com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.Api> PARSER = new com.google.crypto.tink.shaded.protobuf.AbstractParser<com.google.crypto.tink.shaded.protobuf.Api>() { // from class: com.google.crypto.tink.shaded.protobuf.Api.1
        @Override // com.google.crypto.tink.shaded.protobuf.Parser
        public com.google.crypto.tink.shaded.protobuf.Api parsePartialFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return new com.google.crypto.tink.shaded.protobuf.Api(input, extensionRegistry);
        }
    };

    private Api(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.memoizedIsInitialized = (byte) -1;
    }

    private Api() {
        this.memoizedIsInitialized = (byte) -1;
        this.name_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        this.methods_ = java.util.Collections.emptyList();
        this.options_ = java.util.Collections.emptyList();
        this.version_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        this.mixins_ = java.util.Collections.emptyList();
        this.syntax_ = 0;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
    protected java.lang.Object newInstance(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused) {
        return new com.google.crypto.tink.shaded.protobuf.Api();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet getUnknownFields() {
        return this.unknownFields;
    }

    private Api(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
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
                            if ((mutable_bitField0_ & 1) == 0) {
                                this.methods_ = new java.util.ArrayList();
                                mutable_bitField0_ |= 1;
                            }
                            this.methods_.add((com.google.crypto.tink.shaded.protobuf.Method) input.readMessage(com.google.crypto.tink.shaded.protobuf.Method.parser(), extensionRegistry));
                        } else if (tag == 26) {
                            if ((mutable_bitField0_ & 2) == 0) {
                                this.options_ = new java.util.ArrayList();
                                mutable_bitField0_ |= 2;
                            }
                            this.options_.add((com.google.crypto.tink.shaded.protobuf.Option) input.readMessage(com.google.crypto.tink.shaded.protobuf.Option.parser(), extensionRegistry));
                        } else if (tag == 34) {
                            java.lang.String s2 = input.readStringRequireUtf8();
                            this.version_ = s2;
                        } else if (tag == 42) {
                            com.google.crypto.tink.shaded.protobuf.SourceContext sourceContext = this.sourceContext_;
                            com.google.crypto.tink.shaded.protobuf.SourceContext.Builder subBuilder = sourceContext != null ? sourceContext.toBuilder() : null;
                            com.google.crypto.tink.shaded.protobuf.SourceContext sourceContext2 = (com.google.crypto.tink.shaded.protobuf.SourceContext) input.readMessage(com.google.crypto.tink.shaded.protobuf.SourceContext.parser(), extensionRegistry);
                            this.sourceContext_ = sourceContext2;
                            if (subBuilder != null) {
                                subBuilder.mergeFrom(sourceContext2);
                                this.sourceContext_ = subBuilder.buildPartial();
                            }
                        } else if (tag == 50) {
                            int rawValue = mutable_bitField0_ & 4;
                            if (rawValue == 0) {
                                this.mixins_ = new java.util.ArrayList();
                                mutable_bitField0_ |= 4;
                            }
                            this.mixins_.add((com.google.crypto.tink.shaded.protobuf.Mixin) input.readMessage(com.google.crypto.tink.shaded.protobuf.Mixin.parser(), extensionRegistry));
                        } else if (tag == 56) {
                            int rawValue2 = input.readEnum();
                            this.syntax_ = rawValue2;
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
                if ((mutable_bitField0_ & 1) != 0) {
                    this.methods_ = java.util.Collections.unmodifiableList(this.methods_);
                }
                if ((mutable_bitField0_ & 2) != 0) {
                    this.options_ = java.util.Collections.unmodifiableList(this.options_);
                }
                if ((mutable_bitField0_ & 4) != 0) {
                    this.mixins_ = java.util.Collections.unmodifiableList(this.mixins_);
                }
                this.unknownFields = unknownFields.build();
                makeExtensionsImmutable();
            }
        }
    }

    public static final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptor() {
        return com.google.crypto.tink.shaded.protobuf.ApiProto.internal_static_google_protobuf_Api_descriptor;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
    protected com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return com.google.crypto.tink.shaded.protobuf.ApiProto.internal_static_google_protobuf_Api_fieldAccessorTable.ensureFieldAccessorsInitialized(com.google.crypto.tink.shaded.protobuf.Api.class, com.google.crypto.tink.shaded.protobuf.Api.Builder.class);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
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

    @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ByteString getNameBytes() {
        java.lang.Object ref = this.name_;
        if (ref instanceof java.lang.String) {
            com.google.crypto.tink.shaded.protobuf.ByteString b = com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8((java.lang.String) ref);
            this.name_ = b;
            return b;
        }
        return (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
    public java.util.List<com.google.crypto.tink.shaded.protobuf.Method> getMethodsList() {
        return this.methods_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
    public java.util.List<? extends com.google.crypto.tink.shaded.protobuf.MethodOrBuilder> getMethodsOrBuilderList() {
        return this.methods_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
    public int getMethodsCount() {
        return this.methods_.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
    public com.google.crypto.tink.shaded.protobuf.Method getMethods(int index) {
        return this.methods_.get(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
    public com.google.crypto.tink.shaded.protobuf.MethodOrBuilder getMethodsOrBuilder(int index) {
        return this.methods_.get(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
    public java.util.List<com.google.crypto.tink.shaded.protobuf.Option> getOptionsList() {
        return this.options_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
    public java.util.List<? extends com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> getOptionsOrBuilderList() {
        return this.options_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
    public int getOptionsCount() {
        return this.options_.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
    public com.google.crypto.tink.shaded.protobuf.Option getOptions(int index) {
        return this.options_.get(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
    public com.google.crypto.tink.shaded.protobuf.OptionOrBuilder getOptionsOrBuilder(int index) {
        return this.options_.get(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
    public java.lang.String getVersion() {
        java.lang.Object ref = this.version_;
        if (ref instanceof java.lang.String) {
            return (java.lang.String) ref;
        }
        com.google.crypto.tink.shaded.protobuf.ByteString bs = (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
        java.lang.String s = bs.toStringUtf8();
        this.version_ = s;
        return s;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ByteString getVersionBytes() {
        java.lang.Object ref = this.version_;
        if (ref instanceof java.lang.String) {
            com.google.crypto.tink.shaded.protobuf.ByteString b = com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8((java.lang.String) ref);
            this.version_ = b;
            return b;
        }
        return (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
    public boolean hasSourceContext() {
        return this.sourceContext_ != null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
    public com.google.crypto.tink.shaded.protobuf.SourceContext getSourceContext() {
        com.google.crypto.tink.shaded.protobuf.SourceContext sourceContext = this.sourceContext_;
        return sourceContext == null ? com.google.crypto.tink.shaded.protobuf.SourceContext.getDefaultInstance() : sourceContext;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
    public com.google.crypto.tink.shaded.protobuf.SourceContextOrBuilder getSourceContextOrBuilder() {
        return getSourceContext();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
    public java.util.List<com.google.crypto.tink.shaded.protobuf.Mixin> getMixinsList() {
        return this.mixins_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
    public java.util.List<? extends com.google.crypto.tink.shaded.protobuf.MixinOrBuilder> getMixinsOrBuilderList() {
        return this.mixins_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
    public int getMixinsCount() {
        return this.mixins_.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
    public com.google.crypto.tink.shaded.protobuf.Mixin getMixins(int index) {
        return this.mixins_.get(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
    public com.google.crypto.tink.shaded.protobuf.MixinOrBuilder getMixinsOrBuilder(int index) {
        return this.mixins_.get(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
    public int getSyntaxValue() {
        return this.syntax_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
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
        for (int i = 0; i < this.methods_.size(); i++) {
            output.writeMessage(2, this.methods_.get(i));
        }
        for (int i2 = 0; i2 < this.options_.size(); i2++) {
            output.writeMessage(3, this.options_.get(i2));
        }
        if (!getVersionBytes().isEmpty()) {
            com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.writeString(output, 4, this.version_);
        }
        if (this.sourceContext_ != null) {
            output.writeMessage(5, getSourceContext());
        }
        for (int i3 = 0; i3 < this.mixins_.size(); i3++) {
            output.writeMessage(6, this.mixins_.get(i3));
        }
        int i4 = this.syntax_;
        if (i4 != com.google.crypto.tink.shaded.protobuf.Syntax.SYNTAX_PROTO2.getNumber()) {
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
        for (int i = 0; i < this.methods_.size(); i++) {
            size2 += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeMessageSize(2, this.methods_.get(i));
        }
        for (int i2 = 0; i2 < this.options_.size(); i2++) {
            size2 += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeMessageSize(3, this.options_.get(i2));
        }
        if (!getVersionBytes().isEmpty()) {
            size2 += com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.computeStringSize(4, this.version_);
        }
        if (this.sourceContext_ != null) {
            size2 += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeMessageSize(5, getSourceContext());
        }
        for (int i3 = 0; i3 < this.mixins_.size(); i3++) {
            size2 += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeMessageSize(6, this.mixins_.get(i3));
        }
        int i4 = this.syntax_;
        if (i4 != com.google.crypto.tink.shaded.protobuf.Syntax.SYNTAX_PROTO2.getNumber()) {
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
        if (!(obj instanceof com.google.crypto.tink.shaded.protobuf.Api)) {
            return super.equals(obj);
        }
        com.google.crypto.tink.shaded.protobuf.Api other = (com.google.crypto.tink.shaded.protobuf.Api) obj;
        if (getName().equals(other.getName()) && getMethodsList().equals(other.getMethodsList()) && getOptionsList().equals(other.getOptionsList()) && getVersion().equals(other.getVersion()) && hasSourceContext() == other.hasSourceContext()) {
            return (!hasSourceContext() || getSourceContext().equals(other.getSourceContext())) && getMixinsList().equals(other.getMixinsList()) && this.syntax_ == other.syntax_ && this.unknownFields.equals(other.unknownFields);
        }
        return false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.Message
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int hash = (((((41 * 19) + getDescriptor().hashCode()) * 37) + 1) * 53) + getName().hashCode();
        if (getMethodsCount() > 0) {
            hash = (((hash * 37) + 2) * 53) + getMethodsList().hashCode();
        }
        if (getOptionsCount() > 0) {
            hash = (((hash * 37) + 3) * 53) + getOptionsList().hashCode();
        }
        int hash2 = (((hash * 37) + 4) * 53) + getVersion().hashCode();
        if (hasSourceContext()) {
            hash2 = (((hash2 * 37) + 5) * 53) + getSourceContext().hashCode();
        }
        if (getMixinsCount() > 0) {
            hash2 = (((hash2 * 37) + 6) * 53) + getMixinsList().hashCode();
        }
        int hash3 = (((((hash2 * 37) + 7) * 53) + this.syntax_) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = hash3;
        return hash3;
    }

    public static com.google.crypto.tink.shaded.protobuf.Api parseFrom(java.nio.ByteBuffer data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data);
    }

    public static com.google.crypto.tink.shaded.protobuf.Api parseFrom(java.nio.ByteBuffer data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.Api parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data);
    }

    public static com.google.crypto.tink.shaded.protobuf.Api parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.Api parseFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data);
    }

    public static com.google.crypto.tink.shaded.protobuf.Api parseFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.Api parseFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.Api) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static com.google.crypto.tink.shaded.protobuf.Api parseFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.Api) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.Api parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.Api) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
    }

    public static com.google.crypto.tink.shaded.protobuf.Api parseDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.Api) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.Api parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.Api) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static com.google.crypto.tink.shaded.protobuf.Api parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.Api) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.Api.Builder newBuilderForType() {
        return newBuilder();
    }

    public static com.google.crypto.tink.shaded.protobuf.Api.Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static com.google.crypto.tink.shaded.protobuf.Api.Builder newBuilder(com.google.crypto.tink.shaded.protobuf.Api prototype) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.Api.Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new com.google.crypto.tink.shaded.protobuf.Api.Builder() : new com.google.crypto.tink.shaded.protobuf.Api.Builder().mergeFrom(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
    public com.google.crypto.tink.shaded.protobuf.Api.Builder newBuilderForType(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.BuilderParent parent) {
        com.google.crypto.tink.shaded.protobuf.Api.Builder builder = new com.google.crypto.tink.shaded.protobuf.Api.Builder(parent);
        return builder;
    }

    public static final class Builder extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<com.google.crypto.tink.shaded.protobuf.Api.Builder> implements com.google.crypto.tink.shaded.protobuf.ApiOrBuilder {
        private int bitField0_;
        private com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Method, com.google.crypto.tink.shaded.protobuf.Method.Builder, com.google.crypto.tink.shaded.protobuf.MethodOrBuilder> methodsBuilder_;
        private java.util.List<com.google.crypto.tink.shaded.protobuf.Method> methods_;
        private com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Mixin, com.google.crypto.tink.shaded.protobuf.Mixin.Builder, com.google.crypto.tink.shaded.protobuf.MixinOrBuilder> mixinsBuilder_;
        private java.util.List<com.google.crypto.tink.shaded.protobuf.Mixin> mixins_;
        private java.lang.Object name_;
        private com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> optionsBuilder_;
        private java.util.List<com.google.crypto.tink.shaded.protobuf.Option> options_;
        private com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.SourceContext, com.google.crypto.tink.shaded.protobuf.SourceContext.Builder, com.google.crypto.tink.shaded.protobuf.SourceContextOrBuilder> sourceContextBuilder_;
        private com.google.crypto.tink.shaded.protobuf.SourceContext sourceContext_;
        private int syntax_;
        private java.lang.Object version_;

        public static final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptor() {
            return com.google.crypto.tink.shaded.protobuf.ApiProto.internal_static_google_protobuf_Api_descriptor;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder
        protected com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return com.google.crypto.tink.shaded.protobuf.ApiProto.internal_static_google_protobuf_Api_fieldAccessorTable.ensureFieldAccessorsInitialized(com.google.crypto.tink.shaded.protobuf.Api.class, com.google.crypto.tink.shaded.protobuf.Api.Builder.class);
        }

        private Builder() {
            this.name_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            this.methods_ = java.util.Collections.emptyList();
            this.options_ = java.util.Collections.emptyList();
            this.version_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            this.mixins_ = java.util.Collections.emptyList();
            this.syntax_ = 0;
            maybeForceBuilderInitialization();
        }

        private Builder(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.BuilderParent parent) {
            super(parent);
            this.name_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            this.methods_ = java.util.Collections.emptyList();
            this.options_ = java.util.Collections.emptyList();
            this.version_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            this.mixins_ = java.util.Collections.emptyList();
            this.syntax_ = 0;
            maybeForceBuilderInitialization();
        }

        private void maybeForceBuilderInitialization() {
            if (com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.alwaysUseFieldBuilders) {
                getMethodsFieldBuilder();
                getOptionsFieldBuilder();
                getMixinsFieldBuilder();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Api.Builder clear() {
            super.clear();
            this.name_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Method, com.google.crypto.tink.shaded.protobuf.Method.Builder, com.google.crypto.tink.shaded.protobuf.MethodOrBuilder> repeatedFieldBuilderV3 = this.methodsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                this.methods_ = java.util.Collections.emptyList();
                this.bitField0_ &= -2;
            } else {
                repeatedFieldBuilderV3.clear();
            }
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> repeatedFieldBuilderV32 = this.optionsBuilder_;
            if (repeatedFieldBuilderV32 == null) {
                this.options_ = java.util.Collections.emptyList();
                this.bitField0_ &= -3;
            } else {
                repeatedFieldBuilderV32.clear();
            }
            this.version_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            if (this.sourceContextBuilder_ == null) {
                this.sourceContext_ = null;
            } else {
                this.sourceContext_ = null;
                this.sourceContextBuilder_ = null;
            }
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Mixin, com.google.crypto.tink.shaded.protobuf.Mixin.Builder, com.google.crypto.tink.shaded.protobuf.MixinOrBuilder> repeatedFieldBuilderV33 = this.mixinsBuilder_;
            if (repeatedFieldBuilderV33 == null) {
                this.mixins_ = java.util.Collections.emptyList();
                this.bitField0_ &= -5;
            } else {
                repeatedFieldBuilderV33.clear();
            }
            this.syntax_ = 0;
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptorForType() {
            return com.google.crypto.tink.shaded.protobuf.ApiProto.internal_static_google_protobuf_Api_descriptor;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public com.google.crypto.tink.shaded.protobuf.Api getDefaultInstanceForType() {
            return com.google.crypto.tink.shaded.protobuf.Api.getDefaultInstance();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Api build() {
            com.google.crypto.tink.shaded.protobuf.Api result = buildPartial();
            if (!result.isInitialized()) {
                throw newUninitializedMessageException((com.google.crypto.tink.shaded.protobuf.Message) result);
            }
            return result;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Api buildPartial() {
            com.google.crypto.tink.shaded.protobuf.Api result = new com.google.crypto.tink.shaded.protobuf.Api(this);
            int i = this.bitField0_;
            result.name_ = this.name_;
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Method, com.google.crypto.tink.shaded.protobuf.Method.Builder, com.google.crypto.tink.shaded.protobuf.MethodOrBuilder> repeatedFieldBuilderV3 = this.methodsBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                result.methods_ = repeatedFieldBuilderV3.build();
            } else {
                if ((this.bitField0_ & 1) != 0) {
                    this.methods_ = java.util.Collections.unmodifiableList(this.methods_);
                    this.bitField0_ &= -2;
                }
                result.methods_ = this.methods_;
            }
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> repeatedFieldBuilderV32 = this.optionsBuilder_;
            if (repeatedFieldBuilderV32 != null) {
                result.options_ = repeatedFieldBuilderV32.build();
            } else {
                if ((this.bitField0_ & 2) != 0) {
                    this.options_ = java.util.Collections.unmodifiableList(this.options_);
                    this.bitField0_ &= -3;
                }
                result.options_ = this.options_;
            }
            result.version_ = this.version_;
            com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.SourceContext, com.google.crypto.tink.shaded.protobuf.SourceContext.Builder, com.google.crypto.tink.shaded.protobuf.SourceContextOrBuilder> singleFieldBuilderV3 = this.sourceContextBuilder_;
            if (singleFieldBuilderV3 == null) {
                result.sourceContext_ = this.sourceContext_;
            } else {
                result.sourceContext_ = (com.google.crypto.tink.shaded.protobuf.SourceContext) singleFieldBuilderV3.build();
            }
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Mixin, com.google.crypto.tink.shaded.protobuf.Mixin.Builder, com.google.crypto.tink.shaded.protobuf.MixinOrBuilder> repeatedFieldBuilderV33 = this.mixinsBuilder_;
            if (repeatedFieldBuilderV33 != null) {
                result.mixins_ = repeatedFieldBuilderV33.build();
            } else {
                if ((this.bitField0_ & 4) != 0) {
                    this.mixins_ = java.util.Collections.unmodifiableList(this.mixins_);
                    this.bitField0_ &= -5;
                }
                result.mixins_ = this.mixins_;
            }
            result.syntax_ = this.syntax_;
            onBuilt();
            return result;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
        /* renamed from: clone */
        public com.google.crypto.tink.shaded.protobuf.Api.Builder mo0clone() {
            return (com.google.crypto.tink.shaded.protobuf.Api.Builder) super.mo0clone();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Api.Builder setField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
            return (com.google.crypto.tink.shaded.protobuf.Api.Builder) super.setField(field, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Api.Builder clearField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            return (com.google.crypto.tink.shaded.protobuf.Api.Builder) super.clearField(field);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Api.Builder clearOneof(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
            return (com.google.crypto.tink.shaded.protobuf.Api.Builder) super.clearOneof(oneof);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Api.Builder setRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, int index, java.lang.Object value) {
            return (com.google.crypto.tink.shaded.protobuf.Api.Builder) super.setRepeatedField(field, index, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Api.Builder addRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
            return (com.google.crypto.tink.shaded.protobuf.Api.Builder) super.addRepeatedField(field, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Api.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.Message other) {
            if (other instanceof com.google.crypto.tink.shaded.protobuf.Api) {
                return mergeFrom((com.google.crypto.tink.shaded.protobuf.Api) other);
            }
            super.mergeFrom(other);
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.Api other) {
            if (other == com.google.crypto.tink.shaded.protobuf.Api.getDefaultInstance()) {
                return this;
            }
            if (!other.getName().isEmpty()) {
                this.name_ = other.name_;
                onChanged();
            }
            if (this.methodsBuilder_ == null) {
                if (!other.methods_.isEmpty()) {
                    if (this.methods_.isEmpty()) {
                        this.methods_ = other.methods_;
                        this.bitField0_ &= -2;
                    } else {
                        ensureMethodsIsMutable();
                        this.methods_.addAll(other.methods_);
                    }
                    onChanged();
                }
            } else if (!other.methods_.isEmpty()) {
                if (!this.methodsBuilder_.isEmpty()) {
                    this.methodsBuilder_.addAllMessages(other.methods_);
                } else {
                    this.methodsBuilder_.dispose();
                    this.methodsBuilder_ = null;
                    this.methods_ = other.methods_;
                    this.bitField0_ &= -2;
                    this.methodsBuilder_ = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.alwaysUseFieldBuilders ? getMethodsFieldBuilder() : null;
                }
            }
            if (this.optionsBuilder_ == null) {
                if (!other.options_.isEmpty()) {
                    if (this.options_.isEmpty()) {
                        this.options_ = other.options_;
                        this.bitField0_ &= -3;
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
                    this.optionsBuilder_ = null;
                    this.options_ = other.options_;
                    this.bitField0_ &= -3;
                    this.optionsBuilder_ = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.alwaysUseFieldBuilders ? getOptionsFieldBuilder() : null;
                }
            }
            if (!other.getVersion().isEmpty()) {
                this.version_ = other.version_;
                onChanged();
            }
            if (other.hasSourceContext()) {
                mergeSourceContext(other.getSourceContext());
            }
            if (this.mixinsBuilder_ == null) {
                if (!other.mixins_.isEmpty()) {
                    if (this.mixins_.isEmpty()) {
                        this.mixins_ = other.mixins_;
                        this.bitField0_ &= -5;
                    } else {
                        ensureMixinsIsMutable();
                        this.mixins_.addAll(other.mixins_);
                    }
                    onChanged();
                }
            } else if (!other.mixins_.isEmpty()) {
                if (!this.mixinsBuilder_.isEmpty()) {
                    this.mixinsBuilder_.addAllMessages(other.mixins_);
                } else {
                    this.mixinsBuilder_.dispose();
                    this.mixinsBuilder_ = null;
                    this.mixins_ = other.mixins_;
                    this.bitField0_ &= -5;
                    this.mixinsBuilder_ = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.alwaysUseFieldBuilders ? getMixinsFieldBuilder() : null;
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
        public com.google.crypto.tink.shaded.protobuf.Api.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            com.google.crypto.tink.shaded.protobuf.Api parsedMessage = null;
            try {
                try {
                    parsedMessage = (com.google.crypto.tink.shaded.protobuf.Api) com.google.crypto.tink.shaded.protobuf.Api.PARSER.parsePartialFrom(input, extensionRegistry);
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

        @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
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

        @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ByteString getNameBytes() {
            java.lang.Object ref = this.name_;
            if (ref instanceof java.lang.String) {
                com.google.crypto.tink.shaded.protobuf.ByteString b = com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8((java.lang.String) ref);
                this.name_ = b;
                return b;
            }
            return (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder setName(java.lang.String value) {
            if (value == null) {
                throw new java.lang.NullPointerException();
            }
            this.name_ = value;
            onChanged();
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder clearName() {
            this.name_ = com.google.crypto.tink.shaded.protobuf.Api.getDefaultInstance().getName();
            onChanged();
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder setNameBytes(com.google.crypto.tink.shaded.protobuf.ByteString value) throws java.lang.IllegalArgumentException {
            if (value == null) {
                throw new java.lang.NullPointerException();
            }
            com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.checkByteStringIsUtf8(value);
            this.name_ = value;
            onChanged();
            return this;
        }

        private void ensureMethodsIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.methods_ = new java.util.ArrayList(this.methods_);
                this.bitField0_ |= 1;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
        public java.util.List<com.google.crypto.tink.shaded.protobuf.Method> getMethodsList() {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Method, com.google.crypto.tink.shaded.protobuf.Method.Builder, com.google.crypto.tink.shaded.protobuf.MethodOrBuilder> repeatedFieldBuilderV3 = this.methodsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                return java.util.Collections.unmodifiableList(this.methods_);
            }
            return repeatedFieldBuilderV3.getMessageList();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
        public int getMethodsCount() {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Method, com.google.crypto.tink.shaded.protobuf.Method.Builder, com.google.crypto.tink.shaded.protobuf.MethodOrBuilder> repeatedFieldBuilderV3 = this.methodsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                return this.methods_.size();
            }
            return repeatedFieldBuilderV3.getCount();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
        public com.google.crypto.tink.shaded.protobuf.Method getMethods(int index) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Method, com.google.crypto.tink.shaded.protobuf.Method.Builder, com.google.crypto.tink.shaded.protobuf.MethodOrBuilder> repeatedFieldBuilderV3 = this.methodsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                return this.methods_.get(index);
            }
            return (com.google.crypto.tink.shaded.protobuf.Method) repeatedFieldBuilderV3.getMessage(index);
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder setMethods(int index, com.google.crypto.tink.shaded.protobuf.Method value) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Method, com.google.crypto.tink.shaded.protobuf.Method.Builder, com.google.crypto.tink.shaded.protobuf.MethodOrBuilder> repeatedFieldBuilderV3 = this.methodsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                if (value == null) {
                    throw new java.lang.NullPointerException();
                }
                ensureMethodsIsMutable();
                this.methods_.set(index, value);
                onChanged();
            } else {
                repeatedFieldBuilderV3.setMessage(index, value);
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder setMethods(int index, com.google.crypto.tink.shaded.protobuf.Method.Builder builderForValue) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Method, com.google.crypto.tink.shaded.protobuf.Method.Builder, com.google.crypto.tink.shaded.protobuf.MethodOrBuilder> repeatedFieldBuilderV3 = this.methodsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureMethodsIsMutable();
                this.methods_.set(index, builderForValue.build());
                onChanged();
            } else {
                repeatedFieldBuilderV3.setMessage(index, builderForValue.build());
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder addMethods(com.google.crypto.tink.shaded.protobuf.Method value) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Method, com.google.crypto.tink.shaded.protobuf.Method.Builder, com.google.crypto.tink.shaded.protobuf.MethodOrBuilder> repeatedFieldBuilderV3 = this.methodsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                if (value == null) {
                    throw new java.lang.NullPointerException();
                }
                ensureMethodsIsMutable();
                this.methods_.add(value);
                onChanged();
            } else {
                repeatedFieldBuilderV3.addMessage(value);
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder addMethods(int index, com.google.crypto.tink.shaded.protobuf.Method value) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Method, com.google.crypto.tink.shaded.protobuf.Method.Builder, com.google.crypto.tink.shaded.protobuf.MethodOrBuilder> repeatedFieldBuilderV3 = this.methodsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                if (value == null) {
                    throw new java.lang.NullPointerException();
                }
                ensureMethodsIsMutable();
                this.methods_.add(index, value);
                onChanged();
            } else {
                repeatedFieldBuilderV3.addMessage(index, value);
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder addMethods(com.google.crypto.tink.shaded.protobuf.Method.Builder builderForValue) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Method, com.google.crypto.tink.shaded.protobuf.Method.Builder, com.google.crypto.tink.shaded.protobuf.MethodOrBuilder> repeatedFieldBuilderV3 = this.methodsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureMethodsIsMutable();
                this.methods_.add(builderForValue.build());
                onChanged();
            } else {
                repeatedFieldBuilderV3.addMessage(builderForValue.build());
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder addMethods(int index, com.google.crypto.tink.shaded.protobuf.Method.Builder builderForValue) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Method, com.google.crypto.tink.shaded.protobuf.Method.Builder, com.google.crypto.tink.shaded.protobuf.MethodOrBuilder> repeatedFieldBuilderV3 = this.methodsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureMethodsIsMutable();
                this.methods_.add(index, builderForValue.build());
                onChanged();
            } else {
                repeatedFieldBuilderV3.addMessage(index, builderForValue.build());
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder addAllMethods(java.lang.Iterable<? extends com.google.crypto.tink.shaded.protobuf.Method> values) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Method, com.google.crypto.tink.shaded.protobuf.Method.Builder, com.google.crypto.tink.shaded.protobuf.MethodOrBuilder> repeatedFieldBuilderV3 = this.methodsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureMethodsIsMutable();
                com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder.addAll((java.lang.Iterable) values, (java.util.List) this.methods_);
                onChanged();
            } else {
                repeatedFieldBuilderV3.addAllMessages(values);
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder clearMethods() {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Method, com.google.crypto.tink.shaded.protobuf.Method.Builder, com.google.crypto.tink.shaded.protobuf.MethodOrBuilder> repeatedFieldBuilderV3 = this.methodsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                this.methods_ = java.util.Collections.emptyList();
                this.bitField0_ &= -2;
                onChanged();
            } else {
                repeatedFieldBuilderV3.clear();
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder removeMethods(int index) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Method, com.google.crypto.tink.shaded.protobuf.Method.Builder, com.google.crypto.tink.shaded.protobuf.MethodOrBuilder> repeatedFieldBuilderV3 = this.methodsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureMethodsIsMutable();
                this.methods_.remove(index);
                onChanged();
            } else {
                repeatedFieldBuilderV3.remove(index);
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Method.Builder getMethodsBuilder(int index) {
            return (com.google.crypto.tink.shaded.protobuf.Method.Builder) getMethodsFieldBuilder().getBuilder(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
        public com.google.crypto.tink.shaded.protobuf.MethodOrBuilder getMethodsOrBuilder(int index) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Method, com.google.crypto.tink.shaded.protobuf.Method.Builder, com.google.crypto.tink.shaded.protobuf.MethodOrBuilder> repeatedFieldBuilderV3 = this.methodsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                return this.methods_.get(index);
            }
            return (com.google.crypto.tink.shaded.protobuf.MethodOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
        public java.util.List<? extends com.google.crypto.tink.shaded.protobuf.MethodOrBuilder> getMethodsOrBuilderList() {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Method, com.google.crypto.tink.shaded.protobuf.Method.Builder, com.google.crypto.tink.shaded.protobuf.MethodOrBuilder> repeatedFieldBuilderV3 = this.methodsBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                return repeatedFieldBuilderV3.getMessageOrBuilderList();
            }
            return java.util.Collections.unmodifiableList(this.methods_);
        }

        public com.google.crypto.tink.shaded.protobuf.Method.Builder addMethodsBuilder() {
            return (com.google.crypto.tink.shaded.protobuf.Method.Builder) getMethodsFieldBuilder().addBuilder(com.google.crypto.tink.shaded.protobuf.Method.getDefaultInstance());
        }

        public com.google.crypto.tink.shaded.protobuf.Method.Builder addMethodsBuilder(int index) {
            return (com.google.crypto.tink.shaded.protobuf.Method.Builder) getMethodsFieldBuilder().addBuilder(index, com.google.crypto.tink.shaded.protobuf.Method.getDefaultInstance());
        }

        public java.util.List<com.google.crypto.tink.shaded.protobuf.Method.Builder> getMethodsBuilderList() {
            return getMethodsFieldBuilder().getBuilderList();
        }

        private com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Method, com.google.crypto.tink.shaded.protobuf.Method.Builder, com.google.crypto.tink.shaded.protobuf.MethodOrBuilder> getMethodsFieldBuilder() {
            if (this.methodsBuilder_ == null) {
                this.methodsBuilder_ = new com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<>(this.methods_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                this.methods_ = null;
            }
            return this.methodsBuilder_;
        }

        private void ensureOptionsIsMutable() {
            if ((this.bitField0_ & 2) == 0) {
                this.options_ = new java.util.ArrayList(this.options_);
                this.bitField0_ |= 2;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
        public java.util.List<com.google.crypto.tink.shaded.protobuf.Option> getOptionsList() {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> repeatedFieldBuilderV3 = this.optionsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                return java.util.Collections.unmodifiableList(this.options_);
            }
            return repeatedFieldBuilderV3.getMessageList();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
        public int getOptionsCount() {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> repeatedFieldBuilderV3 = this.optionsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                return this.options_.size();
            }
            return repeatedFieldBuilderV3.getCount();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
        public com.google.crypto.tink.shaded.protobuf.Option getOptions(int index) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> repeatedFieldBuilderV3 = this.optionsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                return this.options_.get(index);
            }
            return (com.google.crypto.tink.shaded.protobuf.Option) repeatedFieldBuilderV3.getMessage(index);
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder setOptions(int index, com.google.crypto.tink.shaded.protobuf.Option value) {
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

        public com.google.crypto.tink.shaded.protobuf.Api.Builder setOptions(int index, com.google.crypto.tink.shaded.protobuf.Option.Builder builderForValue) {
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

        public com.google.crypto.tink.shaded.protobuf.Api.Builder addOptions(com.google.crypto.tink.shaded.protobuf.Option value) {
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

        public com.google.crypto.tink.shaded.protobuf.Api.Builder addOptions(int index, com.google.crypto.tink.shaded.protobuf.Option value) {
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

        public com.google.crypto.tink.shaded.protobuf.Api.Builder addOptions(com.google.crypto.tink.shaded.protobuf.Option.Builder builderForValue) {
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

        public com.google.crypto.tink.shaded.protobuf.Api.Builder addOptions(int index, com.google.crypto.tink.shaded.protobuf.Option.Builder builderForValue) {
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

        public com.google.crypto.tink.shaded.protobuf.Api.Builder addAllOptions(java.lang.Iterable<? extends com.google.crypto.tink.shaded.protobuf.Option> values) {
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

        public com.google.crypto.tink.shaded.protobuf.Api.Builder clearOptions() {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> repeatedFieldBuilderV3 = this.optionsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                this.options_ = java.util.Collections.emptyList();
                this.bitField0_ &= -3;
                onChanged();
            } else {
                repeatedFieldBuilderV3.clear();
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder removeOptions(int index) {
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

        @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
        public com.google.crypto.tink.shaded.protobuf.OptionOrBuilder getOptionsOrBuilder(int index) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> repeatedFieldBuilderV3 = this.optionsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                return this.options_.get(index);
            }
            return (com.google.crypto.tink.shaded.protobuf.OptionOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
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
                this.optionsBuilder_ = new com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<>(this.options_, (this.bitField0_ & 2) != 0, getParentForChildren(), isClean());
                this.options_ = null;
            }
            return this.optionsBuilder_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
        public java.lang.String getVersion() {
            java.lang.Object ref = this.version_;
            if (!(ref instanceof java.lang.String)) {
                com.google.crypto.tink.shaded.protobuf.ByteString bs = (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
                java.lang.String s = bs.toStringUtf8();
                this.version_ = s;
                return s;
            }
            return (java.lang.String) ref;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ByteString getVersionBytes() {
            java.lang.Object ref = this.version_;
            if (ref instanceof java.lang.String) {
                com.google.crypto.tink.shaded.protobuf.ByteString b = com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8((java.lang.String) ref);
                this.version_ = b;
                return b;
            }
            return (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder setVersion(java.lang.String value) {
            if (value == null) {
                throw new java.lang.NullPointerException();
            }
            this.version_ = value;
            onChanged();
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder clearVersion() {
            this.version_ = com.google.crypto.tink.shaded.protobuf.Api.getDefaultInstance().getVersion();
            onChanged();
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder setVersionBytes(com.google.crypto.tink.shaded.protobuf.ByteString value) throws java.lang.IllegalArgumentException {
            if (value == null) {
                throw new java.lang.NullPointerException();
            }
            com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.checkByteStringIsUtf8(value);
            this.version_ = value;
            onChanged();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
        public boolean hasSourceContext() {
            return (this.sourceContextBuilder_ == null && this.sourceContext_ == null) ? false : true;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
        public com.google.crypto.tink.shaded.protobuf.SourceContext getSourceContext() {
            com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.SourceContext, com.google.crypto.tink.shaded.protobuf.SourceContext.Builder, com.google.crypto.tink.shaded.protobuf.SourceContextOrBuilder> singleFieldBuilderV3 = this.sourceContextBuilder_;
            if (singleFieldBuilderV3 == null) {
                com.google.crypto.tink.shaded.protobuf.SourceContext sourceContext = this.sourceContext_;
                return sourceContext == null ? com.google.crypto.tink.shaded.protobuf.SourceContext.getDefaultInstance() : sourceContext;
            }
            return (com.google.crypto.tink.shaded.protobuf.SourceContext) singleFieldBuilderV3.getMessage();
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder setSourceContext(com.google.crypto.tink.shaded.protobuf.SourceContext value) {
            com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.SourceContext, com.google.crypto.tink.shaded.protobuf.SourceContext.Builder, com.google.crypto.tink.shaded.protobuf.SourceContextOrBuilder> singleFieldBuilderV3 = this.sourceContextBuilder_;
            if (singleFieldBuilderV3 == null) {
                if (value == null) {
                    throw new java.lang.NullPointerException();
                }
                this.sourceContext_ = value;
                onChanged();
            } else {
                singleFieldBuilderV3.setMessage(value);
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder setSourceContext(com.google.crypto.tink.shaded.protobuf.SourceContext.Builder builderForValue) {
            com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.SourceContext, com.google.crypto.tink.shaded.protobuf.SourceContext.Builder, com.google.crypto.tink.shaded.protobuf.SourceContextOrBuilder> singleFieldBuilderV3 = this.sourceContextBuilder_;
            if (singleFieldBuilderV3 == null) {
                this.sourceContext_ = builderForValue.build();
                onChanged();
            } else {
                singleFieldBuilderV3.setMessage(builderForValue.build());
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder mergeSourceContext(com.google.crypto.tink.shaded.protobuf.SourceContext value) {
            com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.SourceContext, com.google.crypto.tink.shaded.protobuf.SourceContext.Builder, com.google.crypto.tink.shaded.protobuf.SourceContextOrBuilder> singleFieldBuilderV3 = this.sourceContextBuilder_;
            if (singleFieldBuilderV3 == null) {
                com.google.crypto.tink.shaded.protobuf.SourceContext sourceContext = this.sourceContext_;
                if (sourceContext != null) {
                    this.sourceContext_ = com.google.crypto.tink.shaded.protobuf.SourceContext.newBuilder(sourceContext).mergeFrom(value).buildPartial();
                } else {
                    this.sourceContext_ = value;
                }
                onChanged();
            } else {
                singleFieldBuilderV3.mergeFrom(value);
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder clearSourceContext() {
            if (this.sourceContextBuilder_ == null) {
                this.sourceContext_ = null;
                onChanged();
            } else {
                this.sourceContext_ = null;
                this.sourceContextBuilder_ = null;
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.SourceContext.Builder getSourceContextBuilder() {
            onChanged();
            return (com.google.crypto.tink.shaded.protobuf.SourceContext.Builder) getSourceContextFieldBuilder().getBuilder();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
        public com.google.crypto.tink.shaded.protobuf.SourceContextOrBuilder getSourceContextOrBuilder() {
            com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.SourceContext, com.google.crypto.tink.shaded.protobuf.SourceContext.Builder, com.google.crypto.tink.shaded.protobuf.SourceContextOrBuilder> singleFieldBuilderV3 = this.sourceContextBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (com.google.crypto.tink.shaded.protobuf.SourceContextOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }
            com.google.crypto.tink.shaded.protobuf.SourceContext sourceContext = this.sourceContext_;
            if (sourceContext != null) {
                return sourceContext;
            }
            return com.google.crypto.tink.shaded.protobuf.SourceContext.getDefaultInstance();
        }

        private com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.SourceContext, com.google.crypto.tink.shaded.protobuf.SourceContext.Builder, com.google.crypto.tink.shaded.protobuf.SourceContextOrBuilder> getSourceContextFieldBuilder() {
            if (this.sourceContextBuilder_ == null) {
                this.sourceContextBuilder_ = new com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<>(getSourceContext(), getParentForChildren(), isClean());
                this.sourceContext_ = null;
            }
            return this.sourceContextBuilder_;
        }

        private void ensureMixinsIsMutable() {
            if ((this.bitField0_ & 4) == 0) {
                this.mixins_ = new java.util.ArrayList(this.mixins_);
                this.bitField0_ |= 4;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
        public java.util.List<com.google.crypto.tink.shaded.protobuf.Mixin> getMixinsList() {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Mixin, com.google.crypto.tink.shaded.protobuf.Mixin.Builder, com.google.crypto.tink.shaded.protobuf.MixinOrBuilder> repeatedFieldBuilderV3 = this.mixinsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                return java.util.Collections.unmodifiableList(this.mixins_);
            }
            return repeatedFieldBuilderV3.getMessageList();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
        public int getMixinsCount() {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Mixin, com.google.crypto.tink.shaded.protobuf.Mixin.Builder, com.google.crypto.tink.shaded.protobuf.MixinOrBuilder> repeatedFieldBuilderV3 = this.mixinsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                return this.mixins_.size();
            }
            return repeatedFieldBuilderV3.getCount();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
        public com.google.crypto.tink.shaded.protobuf.Mixin getMixins(int index) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Mixin, com.google.crypto.tink.shaded.protobuf.Mixin.Builder, com.google.crypto.tink.shaded.protobuf.MixinOrBuilder> repeatedFieldBuilderV3 = this.mixinsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                return this.mixins_.get(index);
            }
            return (com.google.crypto.tink.shaded.protobuf.Mixin) repeatedFieldBuilderV3.getMessage(index);
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder setMixins(int index, com.google.crypto.tink.shaded.protobuf.Mixin value) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Mixin, com.google.crypto.tink.shaded.protobuf.Mixin.Builder, com.google.crypto.tink.shaded.protobuf.MixinOrBuilder> repeatedFieldBuilderV3 = this.mixinsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                if (value == null) {
                    throw new java.lang.NullPointerException();
                }
                ensureMixinsIsMutable();
                this.mixins_.set(index, value);
                onChanged();
            } else {
                repeatedFieldBuilderV3.setMessage(index, value);
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder setMixins(int index, com.google.crypto.tink.shaded.protobuf.Mixin.Builder builderForValue) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Mixin, com.google.crypto.tink.shaded.protobuf.Mixin.Builder, com.google.crypto.tink.shaded.protobuf.MixinOrBuilder> repeatedFieldBuilderV3 = this.mixinsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureMixinsIsMutable();
                this.mixins_.set(index, builderForValue.build());
                onChanged();
            } else {
                repeatedFieldBuilderV3.setMessage(index, builderForValue.build());
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder addMixins(com.google.crypto.tink.shaded.protobuf.Mixin value) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Mixin, com.google.crypto.tink.shaded.protobuf.Mixin.Builder, com.google.crypto.tink.shaded.protobuf.MixinOrBuilder> repeatedFieldBuilderV3 = this.mixinsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                if (value == null) {
                    throw new java.lang.NullPointerException();
                }
                ensureMixinsIsMutable();
                this.mixins_.add(value);
                onChanged();
            } else {
                repeatedFieldBuilderV3.addMessage(value);
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder addMixins(int index, com.google.crypto.tink.shaded.protobuf.Mixin value) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Mixin, com.google.crypto.tink.shaded.protobuf.Mixin.Builder, com.google.crypto.tink.shaded.protobuf.MixinOrBuilder> repeatedFieldBuilderV3 = this.mixinsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                if (value == null) {
                    throw new java.lang.NullPointerException();
                }
                ensureMixinsIsMutable();
                this.mixins_.add(index, value);
                onChanged();
            } else {
                repeatedFieldBuilderV3.addMessage(index, value);
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder addMixins(com.google.crypto.tink.shaded.protobuf.Mixin.Builder builderForValue) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Mixin, com.google.crypto.tink.shaded.protobuf.Mixin.Builder, com.google.crypto.tink.shaded.protobuf.MixinOrBuilder> repeatedFieldBuilderV3 = this.mixinsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureMixinsIsMutable();
                this.mixins_.add(builderForValue.build());
                onChanged();
            } else {
                repeatedFieldBuilderV3.addMessage(builderForValue.build());
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder addMixins(int index, com.google.crypto.tink.shaded.protobuf.Mixin.Builder builderForValue) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Mixin, com.google.crypto.tink.shaded.protobuf.Mixin.Builder, com.google.crypto.tink.shaded.protobuf.MixinOrBuilder> repeatedFieldBuilderV3 = this.mixinsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureMixinsIsMutable();
                this.mixins_.add(index, builderForValue.build());
                onChanged();
            } else {
                repeatedFieldBuilderV3.addMessage(index, builderForValue.build());
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder addAllMixins(java.lang.Iterable<? extends com.google.crypto.tink.shaded.protobuf.Mixin> values) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Mixin, com.google.crypto.tink.shaded.protobuf.Mixin.Builder, com.google.crypto.tink.shaded.protobuf.MixinOrBuilder> repeatedFieldBuilderV3 = this.mixinsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureMixinsIsMutable();
                com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder.addAll((java.lang.Iterable) values, (java.util.List) this.mixins_);
                onChanged();
            } else {
                repeatedFieldBuilderV3.addAllMessages(values);
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder clearMixins() {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Mixin, com.google.crypto.tink.shaded.protobuf.Mixin.Builder, com.google.crypto.tink.shaded.protobuf.MixinOrBuilder> repeatedFieldBuilderV3 = this.mixinsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                this.mixins_ = java.util.Collections.emptyList();
                this.bitField0_ &= -5;
                onChanged();
            } else {
                repeatedFieldBuilderV3.clear();
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder removeMixins(int index) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Mixin, com.google.crypto.tink.shaded.protobuf.Mixin.Builder, com.google.crypto.tink.shaded.protobuf.MixinOrBuilder> repeatedFieldBuilderV3 = this.mixinsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureMixinsIsMutable();
                this.mixins_.remove(index);
                onChanged();
            } else {
                repeatedFieldBuilderV3.remove(index);
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Mixin.Builder getMixinsBuilder(int index) {
            return (com.google.crypto.tink.shaded.protobuf.Mixin.Builder) getMixinsFieldBuilder().getBuilder(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
        public com.google.crypto.tink.shaded.protobuf.MixinOrBuilder getMixinsOrBuilder(int index) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Mixin, com.google.crypto.tink.shaded.protobuf.Mixin.Builder, com.google.crypto.tink.shaded.protobuf.MixinOrBuilder> repeatedFieldBuilderV3 = this.mixinsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                return this.mixins_.get(index);
            }
            return (com.google.crypto.tink.shaded.protobuf.MixinOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
        public java.util.List<? extends com.google.crypto.tink.shaded.protobuf.MixinOrBuilder> getMixinsOrBuilderList() {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Mixin, com.google.crypto.tink.shaded.protobuf.Mixin.Builder, com.google.crypto.tink.shaded.protobuf.MixinOrBuilder> repeatedFieldBuilderV3 = this.mixinsBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                return repeatedFieldBuilderV3.getMessageOrBuilderList();
            }
            return java.util.Collections.unmodifiableList(this.mixins_);
        }

        public com.google.crypto.tink.shaded.protobuf.Mixin.Builder addMixinsBuilder() {
            return (com.google.crypto.tink.shaded.protobuf.Mixin.Builder) getMixinsFieldBuilder().addBuilder(com.google.crypto.tink.shaded.protobuf.Mixin.getDefaultInstance());
        }

        public com.google.crypto.tink.shaded.protobuf.Mixin.Builder addMixinsBuilder(int index) {
            return (com.google.crypto.tink.shaded.protobuf.Mixin.Builder) getMixinsFieldBuilder().addBuilder(index, com.google.crypto.tink.shaded.protobuf.Mixin.getDefaultInstance());
        }

        public java.util.List<com.google.crypto.tink.shaded.protobuf.Mixin.Builder> getMixinsBuilderList() {
            return getMixinsFieldBuilder().getBuilderList();
        }

        private com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Mixin, com.google.crypto.tink.shaded.protobuf.Mixin.Builder, com.google.crypto.tink.shaded.protobuf.MixinOrBuilder> getMixinsFieldBuilder() {
            if (this.mixinsBuilder_ == null) {
                this.mixinsBuilder_ = new com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<>(this.mixins_, (this.bitField0_ & 4) != 0, getParentForChildren(), isClean());
                this.mixins_ = null;
            }
            return this.mixinsBuilder_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
        public int getSyntaxValue() {
            return this.syntax_;
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder setSyntaxValue(int value) {
            this.syntax_ = value;
            onChanged();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ApiOrBuilder
        public com.google.crypto.tink.shaded.protobuf.Syntax getSyntax() {
            com.google.crypto.tink.shaded.protobuf.Syntax result = com.google.crypto.tink.shaded.protobuf.Syntax.valueOf(this.syntax_);
            return result == null ? com.google.crypto.tink.shaded.protobuf.Syntax.UNRECOGNIZED : result;
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder setSyntax(com.google.crypto.tink.shaded.protobuf.Syntax value) {
            if (value == null) {
                throw new java.lang.NullPointerException();
            }
            this.syntax_ = value.getNumber();
            onChanged();
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Api.Builder clearSyntax() {
            this.syntax_ = 0;
            onChanged();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public final com.google.crypto.tink.shaded.protobuf.Api.Builder setUnknownFields(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields) {
            return (com.google.crypto.tink.shaded.protobuf.Api.Builder) super.setUnknownFields(unknownFields);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public final com.google.crypto.tink.shaded.protobuf.Api.Builder mergeUnknownFields(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields) {
            return (com.google.crypto.tink.shaded.protobuf.Api.Builder) super.mergeUnknownFields(unknownFields);
        }
    }

    public static com.google.crypto.tink.shaded.protobuf.Api getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.Api> parser() {
        return PARSER;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.Api> getParserForType() {
        return PARSER;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public com.google.crypto.tink.shaded.protobuf.Api getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }
}
