package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Type extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 implements com.google.crypto.tink.shaded.protobuf.TypeOrBuilder {
    public static final int FIELDS_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int ONEOFS_FIELD_NUMBER = 3;
    public static final int OPTIONS_FIELD_NUMBER = 4;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 5;
    public static final int SYNTAX_FIELD_NUMBER = 6;
    private static final long serialVersionUID = 0;
    private java.util.List<com.google.crypto.tink.shaded.protobuf.Field> fields_;
    private byte memoizedIsInitialized;
    private volatile java.lang.Object name_;
    private com.google.crypto.tink.shaded.protobuf.LazyStringList oneofs_;
    private java.util.List<com.google.crypto.tink.shaded.protobuf.Option> options_;
    private com.google.crypto.tink.shaded.protobuf.SourceContext sourceContext_;
    private int syntax_;
    private static final com.google.crypto.tink.shaded.protobuf.Type DEFAULT_INSTANCE = new com.google.crypto.tink.shaded.protobuf.Type();
    private static final com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.Type> PARSER = new com.google.crypto.tink.shaded.protobuf.AbstractParser<com.google.crypto.tink.shaded.protobuf.Type>() { // from class: com.google.crypto.tink.shaded.protobuf.Type.1
        @Override // com.google.crypto.tink.shaded.protobuf.Parser
        public com.google.crypto.tink.shaded.protobuf.Type parsePartialFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return new com.google.crypto.tink.shaded.protobuf.Type(input, extensionRegistry);
        }
    };

    private Type(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.memoizedIsInitialized = (byte) -1;
    }

    private Type() {
        this.memoizedIsInitialized = (byte) -1;
        this.name_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        this.fields_ = java.util.Collections.emptyList();
        this.oneofs_ = com.google.crypto.tink.shaded.protobuf.LazyStringArrayList.EMPTY;
        this.options_ = java.util.Collections.emptyList();
        this.syntax_ = 0;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
    protected java.lang.Object newInstance(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused) {
        return new com.google.crypto.tink.shaded.protobuf.Type();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet getUnknownFields() {
        return this.unknownFields;
    }

    private Type(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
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
                                this.fields_ = new java.util.ArrayList();
                                mutable_bitField0_ |= 1;
                            }
                            this.fields_.add((com.google.crypto.tink.shaded.protobuf.Field) input.readMessage(com.google.crypto.tink.shaded.protobuf.Field.parser(), extensionRegistry));
                        } else if (tag == 26) {
                            java.lang.String s2 = input.readStringRequireUtf8();
                            if ((mutable_bitField0_ & 2) == 0) {
                                this.oneofs_ = new com.google.crypto.tink.shaded.protobuf.LazyStringArrayList();
                                mutable_bitField0_ |= 2;
                            }
                            this.oneofs_.add(s2);
                        } else if (tag == 34) {
                            if ((mutable_bitField0_ & 4) == 0) {
                                this.options_ = new java.util.ArrayList();
                                mutable_bitField0_ |= 4;
                            }
                            this.options_.add((com.google.crypto.tink.shaded.protobuf.Option) input.readMessage(com.google.crypto.tink.shaded.protobuf.Option.parser(), extensionRegistry));
                        } else if (tag == 42) {
                            com.google.crypto.tink.shaded.protobuf.SourceContext sourceContext = this.sourceContext_;
                            com.google.crypto.tink.shaded.protobuf.SourceContext.Builder subBuilder = sourceContext != null ? sourceContext.toBuilder() : null;
                            com.google.crypto.tink.shaded.protobuf.SourceContext sourceContext2 = (com.google.crypto.tink.shaded.protobuf.SourceContext) input.readMessage(com.google.crypto.tink.shaded.protobuf.SourceContext.parser(), extensionRegistry);
                            this.sourceContext_ = sourceContext2;
                            if (subBuilder != null) {
                                subBuilder.mergeFrom(sourceContext2);
                                this.sourceContext_ = subBuilder.buildPartial();
                            }
                        } else if (tag == 48) {
                            int rawValue = input.readEnum();
                            this.syntax_ = rawValue;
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
                    this.fields_ = java.util.Collections.unmodifiableList(this.fields_);
                }
                if ((mutable_bitField0_ & 2) != 0) {
                    this.oneofs_ = this.oneofs_.getUnmodifiableView();
                }
                if ((mutable_bitField0_ & 4) != 0) {
                    this.options_ = java.util.Collections.unmodifiableList(this.options_);
                }
                this.unknownFields = unknownFields.build();
                makeExtensionsImmutable();
            }
        }
    }

    public static final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptor() {
        return com.google.crypto.tink.shaded.protobuf.TypeProto.internal_static_google_protobuf_Type_descriptor;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
    protected com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return com.google.crypto.tink.shaded.protobuf.TypeProto.internal_static_google_protobuf_Type_fieldAccessorTable.ensureFieldAccessorsInitialized(com.google.crypto.tink.shaded.protobuf.Type.class, com.google.crypto.tink.shaded.protobuf.Type.Builder.class);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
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

    @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ByteString getNameBytes() {
        java.lang.Object ref = this.name_;
        if (ref instanceof java.lang.String) {
            com.google.crypto.tink.shaded.protobuf.ByteString b = com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8((java.lang.String) ref);
            this.name_ = b;
            return b;
        }
        return (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
    public java.util.List<com.google.crypto.tink.shaded.protobuf.Field> getFieldsList() {
        return this.fields_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
    public java.util.List<? extends com.google.crypto.tink.shaded.protobuf.FieldOrBuilder> getFieldsOrBuilderList() {
        return this.fields_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
    public int getFieldsCount() {
        return this.fields_.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
    public com.google.crypto.tink.shaded.protobuf.Field getFields(int index) {
        return this.fields_.get(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
    public com.google.crypto.tink.shaded.protobuf.FieldOrBuilder getFieldsOrBuilder(int index) {
        return this.fields_.get(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ProtocolStringList getOneofsList() {
        return this.oneofs_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
    public int getOneofsCount() {
        return this.oneofs_.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
    public java.lang.String getOneofs(int index) {
        return (java.lang.String) this.oneofs_.get(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ByteString getOneofsBytes(int index) {
        return this.oneofs_.getByteString(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
    public java.util.List<com.google.crypto.tink.shaded.protobuf.Option> getOptionsList() {
        return this.options_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
    public java.util.List<? extends com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> getOptionsOrBuilderList() {
        return this.options_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
    public int getOptionsCount() {
        return this.options_.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
    public com.google.crypto.tink.shaded.protobuf.Option getOptions(int index) {
        return this.options_.get(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
    public com.google.crypto.tink.shaded.protobuf.OptionOrBuilder getOptionsOrBuilder(int index) {
        return this.options_.get(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
    public boolean hasSourceContext() {
        return this.sourceContext_ != null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
    public com.google.crypto.tink.shaded.protobuf.SourceContext getSourceContext() {
        com.google.crypto.tink.shaded.protobuf.SourceContext sourceContext = this.sourceContext_;
        return sourceContext == null ? com.google.crypto.tink.shaded.protobuf.SourceContext.getDefaultInstance() : sourceContext;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
    public com.google.crypto.tink.shaded.protobuf.SourceContextOrBuilder getSourceContextOrBuilder() {
        return getSourceContext();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
    public int getSyntaxValue() {
        return this.syntax_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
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
        for (int i = 0; i < this.fields_.size(); i++) {
            output.writeMessage(2, this.fields_.get(i));
        }
        for (int i2 = 0; i2 < this.oneofs_.size(); i2++) {
            com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.writeString(output, 3, this.oneofs_.getRaw(i2));
        }
        for (int i3 = 0; i3 < this.options_.size(); i3++) {
            output.writeMessage(4, this.options_.get(i3));
        }
        if (this.sourceContext_ != null) {
            output.writeMessage(5, getSourceContext());
        }
        if (this.syntax_ != com.google.crypto.tink.shaded.protobuf.Syntax.SYNTAX_PROTO2.getNumber()) {
            output.writeEnum(6, this.syntax_);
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
        for (int i = 0; i < this.fields_.size(); i++) {
            size2 += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeMessageSize(2, this.fields_.get(i));
        }
        int dataSize = 0;
        for (int i2 = 0; i2 < this.oneofs_.size(); i2++) {
            dataSize += computeStringSizeNoTag(this.oneofs_.getRaw(i2));
        }
        int size3 = size2 + dataSize + (getOneofsList().size() * 1);
        for (int i3 = 0; i3 < this.options_.size(); i3++) {
            size3 += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeMessageSize(4, this.options_.get(i3));
        }
        if (this.sourceContext_ != null) {
            size3 += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeMessageSize(5, getSourceContext());
        }
        if (this.syntax_ != com.google.crypto.tink.shaded.protobuf.Syntax.SYNTAX_PROTO2.getNumber()) {
            size3 += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeEnumSize(6, this.syntax_);
        }
        int size4 = size3 + this.unknownFields.getSerializedSize();
        this.memoizedSize = size4;
        return size4;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.Message
    public boolean equals(final java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof com.google.crypto.tink.shaded.protobuf.Type)) {
            return super.equals(obj);
        }
        com.google.crypto.tink.shaded.protobuf.Type other = (com.google.crypto.tink.shaded.protobuf.Type) obj;
        if (getName().equals(other.getName()) && getFieldsList().equals(other.getFieldsList()) && getOneofsList().equals(other.getOneofsList()) && getOptionsList().equals(other.getOptionsList()) && hasSourceContext() == other.hasSourceContext()) {
            return (!hasSourceContext() || getSourceContext().equals(other.getSourceContext())) && this.syntax_ == other.syntax_ && this.unknownFields.equals(other.unknownFields);
        }
        return false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.Message
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int hash = (((((41 * 19) + getDescriptor().hashCode()) * 37) + 1) * 53) + getName().hashCode();
        if (getFieldsCount() > 0) {
            hash = (((hash * 37) + 2) * 53) + getFieldsList().hashCode();
        }
        if (getOneofsCount() > 0) {
            hash = (((hash * 37) + 3) * 53) + getOneofsList().hashCode();
        }
        if (getOptionsCount() > 0) {
            hash = (((hash * 37) + 4) * 53) + getOptionsList().hashCode();
        }
        if (hasSourceContext()) {
            hash = (((hash * 37) + 5) * 53) + getSourceContext().hashCode();
        }
        int hash2 = (((((hash * 37) + 6) * 53) + this.syntax_) * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = hash2;
        return hash2;
    }

    public static com.google.crypto.tink.shaded.protobuf.Type parseFrom(java.nio.ByteBuffer data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data);
    }

    public static com.google.crypto.tink.shaded.protobuf.Type parseFrom(java.nio.ByteBuffer data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.Type parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data);
    }

    public static com.google.crypto.tink.shaded.protobuf.Type parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.Type parseFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data);
    }

    public static com.google.crypto.tink.shaded.protobuf.Type parseFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.Type parseFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.Type) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static com.google.crypto.tink.shaded.protobuf.Type parseFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.Type) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.Type parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.Type) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
    }

    public static com.google.crypto.tink.shaded.protobuf.Type parseDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.Type) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.Type parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.Type) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static com.google.crypto.tink.shaded.protobuf.Type parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.Type) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.Type.Builder newBuilderForType() {
        return newBuilder();
    }

    public static com.google.crypto.tink.shaded.protobuf.Type.Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static com.google.crypto.tink.shaded.protobuf.Type.Builder newBuilder(com.google.crypto.tink.shaded.protobuf.Type prototype) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.Type.Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new com.google.crypto.tink.shaded.protobuf.Type.Builder() : new com.google.crypto.tink.shaded.protobuf.Type.Builder().mergeFrom(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
    public com.google.crypto.tink.shaded.protobuf.Type.Builder newBuilderForType(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.BuilderParent parent) {
        com.google.crypto.tink.shaded.protobuf.Type.Builder builder = new com.google.crypto.tink.shaded.protobuf.Type.Builder(parent);
        return builder;
    }

    public static final class Builder extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<com.google.crypto.tink.shaded.protobuf.Type.Builder> implements com.google.crypto.tink.shaded.protobuf.TypeOrBuilder {
        private int bitField0_;
        private com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Field, com.google.crypto.tink.shaded.protobuf.Field.Builder, com.google.crypto.tink.shaded.protobuf.FieldOrBuilder> fieldsBuilder_;
        private java.util.List<com.google.crypto.tink.shaded.protobuf.Field> fields_;
        private java.lang.Object name_;
        private com.google.crypto.tink.shaded.protobuf.LazyStringList oneofs_;
        private com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> optionsBuilder_;
        private java.util.List<com.google.crypto.tink.shaded.protobuf.Option> options_;
        private com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.SourceContext, com.google.crypto.tink.shaded.protobuf.SourceContext.Builder, com.google.crypto.tink.shaded.protobuf.SourceContextOrBuilder> sourceContextBuilder_;
        private com.google.crypto.tink.shaded.protobuf.SourceContext sourceContext_;
        private int syntax_;

        public static final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptor() {
            return com.google.crypto.tink.shaded.protobuf.TypeProto.internal_static_google_protobuf_Type_descriptor;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder
        protected com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return com.google.crypto.tink.shaded.protobuf.TypeProto.internal_static_google_protobuf_Type_fieldAccessorTable.ensureFieldAccessorsInitialized(com.google.crypto.tink.shaded.protobuf.Type.class, com.google.crypto.tink.shaded.protobuf.Type.Builder.class);
        }

        private Builder() {
            this.name_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            this.fields_ = java.util.Collections.emptyList();
            this.oneofs_ = com.google.crypto.tink.shaded.protobuf.LazyStringArrayList.EMPTY;
            this.options_ = java.util.Collections.emptyList();
            this.syntax_ = 0;
            maybeForceBuilderInitialization();
        }

        private Builder(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.BuilderParent parent) {
            super(parent);
            this.name_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            this.fields_ = java.util.Collections.emptyList();
            this.oneofs_ = com.google.crypto.tink.shaded.protobuf.LazyStringArrayList.EMPTY;
            this.options_ = java.util.Collections.emptyList();
            this.syntax_ = 0;
            maybeForceBuilderInitialization();
        }

        private void maybeForceBuilderInitialization() {
            if (com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.alwaysUseFieldBuilders) {
                getFieldsFieldBuilder();
                getOptionsFieldBuilder();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Type.Builder clear() {
            super.clear();
            this.name_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Field, com.google.crypto.tink.shaded.protobuf.Field.Builder, com.google.crypto.tink.shaded.protobuf.FieldOrBuilder> repeatedFieldBuilderV3 = this.fieldsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                this.fields_ = java.util.Collections.emptyList();
                this.bitField0_ &= -2;
            } else {
                repeatedFieldBuilderV3.clear();
            }
            this.oneofs_ = com.google.crypto.tink.shaded.protobuf.LazyStringArrayList.EMPTY;
            this.bitField0_ &= -3;
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> repeatedFieldBuilderV32 = this.optionsBuilder_;
            if (repeatedFieldBuilderV32 == null) {
                this.options_ = java.util.Collections.emptyList();
                this.bitField0_ &= -5;
            } else {
                repeatedFieldBuilderV32.clear();
            }
            if (this.sourceContextBuilder_ == null) {
                this.sourceContext_ = null;
            } else {
                this.sourceContext_ = null;
                this.sourceContextBuilder_ = null;
            }
            this.syntax_ = 0;
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptorForType() {
            return com.google.crypto.tink.shaded.protobuf.TypeProto.internal_static_google_protobuf_Type_descriptor;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public com.google.crypto.tink.shaded.protobuf.Type getDefaultInstanceForType() {
            return com.google.crypto.tink.shaded.protobuf.Type.getDefaultInstance();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Type build() {
            com.google.crypto.tink.shaded.protobuf.Type result = buildPartial();
            if (!result.isInitialized()) {
                throw newUninitializedMessageException((com.google.crypto.tink.shaded.protobuf.Message) result);
            }
            return result;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Type buildPartial() {
            com.google.crypto.tink.shaded.protobuf.Type result = new com.google.crypto.tink.shaded.protobuf.Type(this);
            int i = this.bitField0_;
            result.name_ = this.name_;
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Field, com.google.crypto.tink.shaded.protobuf.Field.Builder, com.google.crypto.tink.shaded.protobuf.FieldOrBuilder> repeatedFieldBuilderV3 = this.fieldsBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                result.fields_ = repeatedFieldBuilderV3.build();
            } else {
                if ((this.bitField0_ & 1) != 0) {
                    this.fields_ = java.util.Collections.unmodifiableList(this.fields_);
                    this.bitField0_ &= -2;
                }
                result.fields_ = this.fields_;
            }
            if ((this.bitField0_ & 2) != 0) {
                this.oneofs_ = this.oneofs_.getUnmodifiableView();
                this.bitField0_ &= -3;
            }
            result.oneofs_ = this.oneofs_;
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> repeatedFieldBuilderV32 = this.optionsBuilder_;
            if (repeatedFieldBuilderV32 != null) {
                result.options_ = repeatedFieldBuilderV32.build();
            } else {
                if ((this.bitField0_ & 4) != 0) {
                    this.options_ = java.util.Collections.unmodifiableList(this.options_);
                    this.bitField0_ &= -5;
                }
                result.options_ = this.options_;
            }
            com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.SourceContext, com.google.crypto.tink.shaded.protobuf.SourceContext.Builder, com.google.crypto.tink.shaded.protobuf.SourceContextOrBuilder> singleFieldBuilderV3 = this.sourceContextBuilder_;
            if (singleFieldBuilderV3 == null) {
                result.sourceContext_ = this.sourceContext_;
            } else {
                result.sourceContext_ = (com.google.crypto.tink.shaded.protobuf.SourceContext) singleFieldBuilderV3.build();
            }
            result.syntax_ = this.syntax_;
            onBuilt();
            return result;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
        /* renamed from: clone */
        public com.google.crypto.tink.shaded.protobuf.Type.Builder mo0clone() {
            return (com.google.crypto.tink.shaded.protobuf.Type.Builder) super.mo0clone();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Type.Builder setField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
            return (com.google.crypto.tink.shaded.protobuf.Type.Builder) super.setField(field, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Type.Builder clearField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            return (com.google.crypto.tink.shaded.protobuf.Type.Builder) super.clearField(field);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Type.Builder clearOneof(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
            return (com.google.crypto.tink.shaded.protobuf.Type.Builder) super.clearOneof(oneof);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Type.Builder setRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, int index, java.lang.Object value) {
            return (com.google.crypto.tink.shaded.protobuf.Type.Builder) super.setRepeatedField(field, index, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Type.Builder addRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
            return (com.google.crypto.tink.shaded.protobuf.Type.Builder) super.addRepeatedField(field, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Type.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.Message other) {
            if (other instanceof com.google.crypto.tink.shaded.protobuf.Type) {
                return mergeFrom((com.google.crypto.tink.shaded.protobuf.Type) other);
            }
            super.mergeFrom(other);
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Type.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.Type other) {
            if (other == com.google.crypto.tink.shaded.protobuf.Type.getDefaultInstance()) {
                return this;
            }
            if (!other.getName().isEmpty()) {
                this.name_ = other.name_;
                onChanged();
            }
            if (this.fieldsBuilder_ == null) {
                if (!other.fields_.isEmpty()) {
                    if (this.fields_.isEmpty()) {
                        this.fields_ = other.fields_;
                        this.bitField0_ &= -2;
                    } else {
                        ensureFieldsIsMutable();
                        this.fields_.addAll(other.fields_);
                    }
                    onChanged();
                }
            } else if (!other.fields_.isEmpty()) {
                if (!this.fieldsBuilder_.isEmpty()) {
                    this.fieldsBuilder_.addAllMessages(other.fields_);
                } else {
                    this.fieldsBuilder_.dispose();
                    this.fieldsBuilder_ = null;
                    this.fields_ = other.fields_;
                    this.bitField0_ &= -2;
                    this.fieldsBuilder_ = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.alwaysUseFieldBuilders ? getFieldsFieldBuilder() : null;
                }
            }
            if (!other.oneofs_.isEmpty()) {
                if (this.oneofs_.isEmpty()) {
                    this.oneofs_ = other.oneofs_;
                    this.bitField0_ &= -3;
                } else {
                    ensureOneofsIsMutable();
                    this.oneofs_.addAll(other.oneofs_);
                }
                onChanged();
            }
            if (this.optionsBuilder_ == null) {
                if (!other.options_.isEmpty()) {
                    if (this.options_.isEmpty()) {
                        this.options_ = other.options_;
                        this.bitField0_ &= -5;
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
                    this.bitField0_ &= -5;
                    this.optionsBuilder_ = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.alwaysUseFieldBuilders ? getOptionsFieldBuilder() : null;
                }
            }
            if (other.hasSourceContext()) {
                mergeSourceContext(other.getSourceContext());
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
        public com.google.crypto.tink.shaded.protobuf.Type.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            com.google.crypto.tink.shaded.protobuf.Type parsedMessage = null;
            try {
                try {
                    parsedMessage = (com.google.crypto.tink.shaded.protobuf.Type) com.google.crypto.tink.shaded.protobuf.Type.PARSER.parsePartialFrom(input, extensionRegistry);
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

        @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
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

        @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ByteString getNameBytes() {
            java.lang.Object ref = this.name_;
            if (ref instanceof java.lang.String) {
                com.google.crypto.tink.shaded.protobuf.ByteString b = com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8((java.lang.String) ref);
                this.name_ = b;
                return b;
            }
            return (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
        }

        public com.google.crypto.tink.shaded.protobuf.Type.Builder setName(java.lang.String value) {
            if (value == null) {
                throw new java.lang.NullPointerException();
            }
            this.name_ = value;
            onChanged();
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Type.Builder clearName() {
            this.name_ = com.google.crypto.tink.shaded.protobuf.Type.getDefaultInstance().getName();
            onChanged();
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Type.Builder setNameBytes(com.google.crypto.tink.shaded.protobuf.ByteString value) throws java.lang.IllegalArgumentException {
            if (value == null) {
                throw new java.lang.NullPointerException();
            }
            com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.checkByteStringIsUtf8(value);
            this.name_ = value;
            onChanged();
            return this;
        }

        private void ensureFieldsIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.fields_ = new java.util.ArrayList(this.fields_);
                this.bitField0_ |= 1;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
        public java.util.List<com.google.crypto.tink.shaded.protobuf.Field> getFieldsList() {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Field, com.google.crypto.tink.shaded.protobuf.Field.Builder, com.google.crypto.tink.shaded.protobuf.FieldOrBuilder> repeatedFieldBuilderV3 = this.fieldsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                return java.util.Collections.unmodifiableList(this.fields_);
            }
            return repeatedFieldBuilderV3.getMessageList();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
        public int getFieldsCount() {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Field, com.google.crypto.tink.shaded.protobuf.Field.Builder, com.google.crypto.tink.shaded.protobuf.FieldOrBuilder> repeatedFieldBuilderV3 = this.fieldsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                return this.fields_.size();
            }
            return repeatedFieldBuilderV3.getCount();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
        public com.google.crypto.tink.shaded.protobuf.Field getFields(int index) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Field, com.google.crypto.tink.shaded.protobuf.Field.Builder, com.google.crypto.tink.shaded.protobuf.FieldOrBuilder> repeatedFieldBuilderV3 = this.fieldsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                return this.fields_.get(index);
            }
            return (com.google.crypto.tink.shaded.protobuf.Field) repeatedFieldBuilderV3.getMessage(index);
        }

        public com.google.crypto.tink.shaded.protobuf.Type.Builder setFields(int index, com.google.crypto.tink.shaded.protobuf.Field value) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Field, com.google.crypto.tink.shaded.protobuf.Field.Builder, com.google.crypto.tink.shaded.protobuf.FieldOrBuilder> repeatedFieldBuilderV3 = this.fieldsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                if (value == null) {
                    throw new java.lang.NullPointerException();
                }
                ensureFieldsIsMutable();
                this.fields_.set(index, value);
                onChanged();
            } else {
                repeatedFieldBuilderV3.setMessage(index, value);
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Type.Builder setFields(int index, com.google.crypto.tink.shaded.protobuf.Field.Builder builderForValue) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Field, com.google.crypto.tink.shaded.protobuf.Field.Builder, com.google.crypto.tink.shaded.protobuf.FieldOrBuilder> repeatedFieldBuilderV3 = this.fieldsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureFieldsIsMutable();
                this.fields_.set(index, builderForValue.build());
                onChanged();
            } else {
                repeatedFieldBuilderV3.setMessage(index, builderForValue.build());
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Type.Builder addFields(com.google.crypto.tink.shaded.protobuf.Field value) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Field, com.google.crypto.tink.shaded.protobuf.Field.Builder, com.google.crypto.tink.shaded.protobuf.FieldOrBuilder> repeatedFieldBuilderV3 = this.fieldsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                if (value == null) {
                    throw new java.lang.NullPointerException();
                }
                ensureFieldsIsMutable();
                this.fields_.add(value);
                onChanged();
            } else {
                repeatedFieldBuilderV3.addMessage(value);
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Type.Builder addFields(int index, com.google.crypto.tink.shaded.protobuf.Field value) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Field, com.google.crypto.tink.shaded.protobuf.Field.Builder, com.google.crypto.tink.shaded.protobuf.FieldOrBuilder> repeatedFieldBuilderV3 = this.fieldsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                if (value == null) {
                    throw new java.lang.NullPointerException();
                }
                ensureFieldsIsMutable();
                this.fields_.add(index, value);
                onChanged();
            } else {
                repeatedFieldBuilderV3.addMessage(index, value);
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Type.Builder addFields(com.google.crypto.tink.shaded.protobuf.Field.Builder builderForValue) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Field, com.google.crypto.tink.shaded.protobuf.Field.Builder, com.google.crypto.tink.shaded.protobuf.FieldOrBuilder> repeatedFieldBuilderV3 = this.fieldsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureFieldsIsMutable();
                this.fields_.add(builderForValue.build());
                onChanged();
            } else {
                repeatedFieldBuilderV3.addMessage(builderForValue.build());
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Type.Builder addFields(int index, com.google.crypto.tink.shaded.protobuf.Field.Builder builderForValue) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Field, com.google.crypto.tink.shaded.protobuf.Field.Builder, com.google.crypto.tink.shaded.protobuf.FieldOrBuilder> repeatedFieldBuilderV3 = this.fieldsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureFieldsIsMutable();
                this.fields_.add(index, builderForValue.build());
                onChanged();
            } else {
                repeatedFieldBuilderV3.addMessage(index, builderForValue.build());
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Type.Builder addAllFields(java.lang.Iterable<? extends com.google.crypto.tink.shaded.protobuf.Field> values) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Field, com.google.crypto.tink.shaded.protobuf.Field.Builder, com.google.crypto.tink.shaded.protobuf.FieldOrBuilder> repeatedFieldBuilderV3 = this.fieldsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureFieldsIsMutable();
                com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder.addAll((java.lang.Iterable) values, (java.util.List) this.fields_);
                onChanged();
            } else {
                repeatedFieldBuilderV3.addAllMessages(values);
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Type.Builder clearFields() {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Field, com.google.crypto.tink.shaded.protobuf.Field.Builder, com.google.crypto.tink.shaded.protobuf.FieldOrBuilder> repeatedFieldBuilderV3 = this.fieldsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                this.fields_ = java.util.Collections.emptyList();
                this.bitField0_ &= -2;
                onChanged();
            } else {
                repeatedFieldBuilderV3.clear();
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Type.Builder removeFields(int index) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Field, com.google.crypto.tink.shaded.protobuf.Field.Builder, com.google.crypto.tink.shaded.protobuf.FieldOrBuilder> repeatedFieldBuilderV3 = this.fieldsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                ensureFieldsIsMutable();
                this.fields_.remove(index);
                onChanged();
            } else {
                repeatedFieldBuilderV3.remove(index);
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Field.Builder getFieldsBuilder(int index) {
            return (com.google.crypto.tink.shaded.protobuf.Field.Builder) getFieldsFieldBuilder().getBuilder(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
        public com.google.crypto.tink.shaded.protobuf.FieldOrBuilder getFieldsOrBuilder(int index) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Field, com.google.crypto.tink.shaded.protobuf.Field.Builder, com.google.crypto.tink.shaded.protobuf.FieldOrBuilder> repeatedFieldBuilderV3 = this.fieldsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                return this.fields_.get(index);
            }
            return (com.google.crypto.tink.shaded.protobuf.FieldOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
        public java.util.List<? extends com.google.crypto.tink.shaded.protobuf.FieldOrBuilder> getFieldsOrBuilderList() {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Field, com.google.crypto.tink.shaded.protobuf.Field.Builder, com.google.crypto.tink.shaded.protobuf.FieldOrBuilder> repeatedFieldBuilderV3 = this.fieldsBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                return repeatedFieldBuilderV3.getMessageOrBuilderList();
            }
            return java.util.Collections.unmodifiableList(this.fields_);
        }

        public com.google.crypto.tink.shaded.protobuf.Field.Builder addFieldsBuilder() {
            return (com.google.crypto.tink.shaded.protobuf.Field.Builder) getFieldsFieldBuilder().addBuilder(com.google.crypto.tink.shaded.protobuf.Field.getDefaultInstance());
        }

        public com.google.crypto.tink.shaded.protobuf.Field.Builder addFieldsBuilder(int index) {
            return (com.google.crypto.tink.shaded.protobuf.Field.Builder) getFieldsFieldBuilder().addBuilder(index, com.google.crypto.tink.shaded.protobuf.Field.getDefaultInstance());
        }

        public java.util.List<com.google.crypto.tink.shaded.protobuf.Field.Builder> getFieldsBuilderList() {
            return getFieldsFieldBuilder().getBuilderList();
        }

        private com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Field, com.google.crypto.tink.shaded.protobuf.Field.Builder, com.google.crypto.tink.shaded.protobuf.FieldOrBuilder> getFieldsFieldBuilder() {
            if (this.fieldsBuilder_ == null) {
                this.fieldsBuilder_ = new com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<>(this.fields_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                this.fields_ = null;
            }
            return this.fieldsBuilder_;
        }

        private void ensureOneofsIsMutable() {
            if ((this.bitField0_ & 2) == 0) {
                this.oneofs_ = new com.google.crypto.tink.shaded.protobuf.LazyStringArrayList(this.oneofs_);
                this.bitField0_ |= 2;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ProtocolStringList getOneofsList() {
            return this.oneofs_.getUnmodifiableView();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
        public int getOneofsCount() {
            return this.oneofs_.size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
        public java.lang.String getOneofs(int index) {
            return (java.lang.String) this.oneofs_.get(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ByteString getOneofsBytes(int index) {
            return this.oneofs_.getByteString(index);
        }

        public com.google.crypto.tink.shaded.protobuf.Type.Builder setOneofs(int index, java.lang.String value) {
            if (value == null) {
                throw new java.lang.NullPointerException();
            }
            ensureOneofsIsMutable();
            this.oneofs_.set(index, value);
            onChanged();
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Type.Builder addOneofs(java.lang.String value) {
            if (value == null) {
                throw new java.lang.NullPointerException();
            }
            ensureOneofsIsMutable();
            this.oneofs_.add(value);
            onChanged();
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Type.Builder addAllOneofs(java.lang.Iterable<java.lang.String> values) {
            ensureOneofsIsMutable();
            com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder.addAll((java.lang.Iterable) values, (java.util.List) this.oneofs_);
            onChanged();
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Type.Builder clearOneofs() {
            this.oneofs_ = com.google.crypto.tink.shaded.protobuf.LazyStringArrayList.EMPTY;
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Type.Builder addOneofsBytes(com.google.crypto.tink.shaded.protobuf.ByteString value) throws java.lang.IllegalArgumentException {
            if (value == null) {
                throw new java.lang.NullPointerException();
            }
            com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.checkByteStringIsUtf8(value);
            ensureOneofsIsMutable();
            this.oneofs_.add(value);
            onChanged();
            return this;
        }

        private void ensureOptionsIsMutable() {
            if ((this.bitField0_ & 4) == 0) {
                this.options_ = new java.util.ArrayList(this.options_);
                this.bitField0_ |= 4;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
        public java.util.List<com.google.crypto.tink.shaded.protobuf.Option> getOptionsList() {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> repeatedFieldBuilderV3 = this.optionsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                return java.util.Collections.unmodifiableList(this.options_);
            }
            return repeatedFieldBuilderV3.getMessageList();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
        public int getOptionsCount() {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> repeatedFieldBuilderV3 = this.optionsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                return this.options_.size();
            }
            return repeatedFieldBuilderV3.getCount();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
        public com.google.crypto.tink.shaded.protobuf.Option getOptions(int index) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> repeatedFieldBuilderV3 = this.optionsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                return this.options_.get(index);
            }
            return (com.google.crypto.tink.shaded.protobuf.Option) repeatedFieldBuilderV3.getMessage(index);
        }

        public com.google.crypto.tink.shaded.protobuf.Type.Builder setOptions(int index, com.google.crypto.tink.shaded.protobuf.Option value) {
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

        public com.google.crypto.tink.shaded.protobuf.Type.Builder setOptions(int index, com.google.crypto.tink.shaded.protobuf.Option.Builder builderForValue) {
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

        public com.google.crypto.tink.shaded.protobuf.Type.Builder addOptions(com.google.crypto.tink.shaded.protobuf.Option value) {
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

        public com.google.crypto.tink.shaded.protobuf.Type.Builder addOptions(int index, com.google.crypto.tink.shaded.protobuf.Option value) {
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

        public com.google.crypto.tink.shaded.protobuf.Type.Builder addOptions(com.google.crypto.tink.shaded.protobuf.Option.Builder builderForValue) {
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

        public com.google.crypto.tink.shaded.protobuf.Type.Builder addOptions(int index, com.google.crypto.tink.shaded.protobuf.Option.Builder builderForValue) {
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

        public com.google.crypto.tink.shaded.protobuf.Type.Builder addAllOptions(java.lang.Iterable<? extends com.google.crypto.tink.shaded.protobuf.Option> values) {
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

        public com.google.crypto.tink.shaded.protobuf.Type.Builder clearOptions() {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> repeatedFieldBuilderV3 = this.optionsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                this.options_ = java.util.Collections.emptyList();
                this.bitField0_ &= -5;
                onChanged();
            } else {
                repeatedFieldBuilderV3.clear();
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Type.Builder removeOptions(int index) {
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

        @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
        public com.google.crypto.tink.shaded.protobuf.OptionOrBuilder getOptionsOrBuilder(int index) {
            com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Option, com.google.crypto.tink.shaded.protobuf.Option.Builder, com.google.crypto.tink.shaded.protobuf.OptionOrBuilder> repeatedFieldBuilderV3 = this.optionsBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                return this.options_.get(index);
            }
            return (com.google.crypto.tink.shaded.protobuf.OptionOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(index);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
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
                this.optionsBuilder_ = new com.google.crypto.tink.shaded.protobuf.RepeatedFieldBuilderV3<>(this.options_, (this.bitField0_ & 4) != 0, getParentForChildren(), isClean());
                this.options_ = null;
            }
            return this.optionsBuilder_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
        public boolean hasSourceContext() {
            return (this.sourceContextBuilder_ == null && this.sourceContext_ == null) ? false : true;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
        public com.google.crypto.tink.shaded.protobuf.SourceContext getSourceContext() {
            com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.SourceContext, com.google.crypto.tink.shaded.protobuf.SourceContext.Builder, com.google.crypto.tink.shaded.protobuf.SourceContextOrBuilder> singleFieldBuilderV3 = this.sourceContextBuilder_;
            if (singleFieldBuilderV3 == null) {
                com.google.crypto.tink.shaded.protobuf.SourceContext sourceContext = this.sourceContext_;
                return sourceContext == null ? com.google.crypto.tink.shaded.protobuf.SourceContext.getDefaultInstance() : sourceContext;
            }
            return (com.google.crypto.tink.shaded.protobuf.SourceContext) singleFieldBuilderV3.getMessage();
        }

        public com.google.crypto.tink.shaded.protobuf.Type.Builder setSourceContext(com.google.crypto.tink.shaded.protobuf.SourceContext value) {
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

        public com.google.crypto.tink.shaded.protobuf.Type.Builder setSourceContext(com.google.crypto.tink.shaded.protobuf.SourceContext.Builder builderForValue) {
            com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.SourceContext, com.google.crypto.tink.shaded.protobuf.SourceContext.Builder, com.google.crypto.tink.shaded.protobuf.SourceContextOrBuilder> singleFieldBuilderV3 = this.sourceContextBuilder_;
            if (singleFieldBuilderV3 == null) {
                this.sourceContext_ = builderForValue.build();
                onChanged();
            } else {
                singleFieldBuilderV3.setMessage(builderForValue.build());
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Type.Builder mergeSourceContext(com.google.crypto.tink.shaded.protobuf.SourceContext value) {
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

        public com.google.crypto.tink.shaded.protobuf.Type.Builder clearSourceContext() {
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

        @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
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

        @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
        public int getSyntaxValue() {
            return this.syntax_;
        }

        public com.google.crypto.tink.shaded.protobuf.Type.Builder setSyntaxValue(int value) {
            this.syntax_ = value;
            onChanged();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.TypeOrBuilder
        public com.google.crypto.tink.shaded.protobuf.Syntax getSyntax() {
            com.google.crypto.tink.shaded.protobuf.Syntax result = com.google.crypto.tink.shaded.protobuf.Syntax.valueOf(this.syntax_);
            return result == null ? com.google.crypto.tink.shaded.protobuf.Syntax.UNRECOGNIZED : result;
        }

        public com.google.crypto.tink.shaded.protobuf.Type.Builder setSyntax(com.google.crypto.tink.shaded.protobuf.Syntax value) {
            if (value == null) {
                throw new java.lang.NullPointerException();
            }
            this.syntax_ = value.getNumber();
            onChanged();
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Type.Builder clearSyntax() {
            this.syntax_ = 0;
            onChanged();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public final com.google.crypto.tink.shaded.protobuf.Type.Builder setUnknownFields(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields) {
            return (com.google.crypto.tink.shaded.protobuf.Type.Builder) super.setUnknownFields(unknownFields);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public final com.google.crypto.tink.shaded.protobuf.Type.Builder mergeUnknownFields(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields) {
            return (com.google.crypto.tink.shaded.protobuf.Type.Builder) super.mergeUnknownFields(unknownFields);
        }
    }

    public static com.google.crypto.tink.shaded.protobuf.Type getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.Type> parser() {
        return PARSER;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.Type> getParserForType() {
        return PARSER;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public com.google.crypto.tink.shaded.protobuf.Type getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }
}
