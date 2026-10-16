package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Value extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3 implements com.google.crypto.tink.shaded.protobuf.ValueOrBuilder {
    public static final int BOOL_VALUE_FIELD_NUMBER = 4;
    public static final int LIST_VALUE_FIELD_NUMBER = 6;
    public static final int NULL_VALUE_FIELD_NUMBER = 1;
    public static final int NUMBER_VALUE_FIELD_NUMBER = 2;
    public static final int STRING_VALUE_FIELD_NUMBER = 3;
    public static final int STRUCT_VALUE_FIELD_NUMBER = 5;
    private static final long serialVersionUID = 0;
    private int kindCase_;
    private java.lang.Object kind_;
    private byte memoizedIsInitialized;
    private static final com.google.crypto.tink.shaded.protobuf.Value DEFAULT_INSTANCE = new com.google.crypto.tink.shaded.protobuf.Value();
    private static final com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.Value> PARSER = new com.google.crypto.tink.shaded.protobuf.AbstractParser<com.google.crypto.tink.shaded.protobuf.Value>() { // from class: com.google.crypto.tink.shaded.protobuf.Value.1
        @Override // com.google.crypto.tink.shaded.protobuf.Parser
        public com.google.crypto.tink.shaded.protobuf.Value parsePartialFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return new com.google.crypto.tink.shaded.protobuf.Value(input, extensionRegistry);
        }
    };

    private Value(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.kindCase_ = 0;
        this.memoizedIsInitialized = (byte) -1;
    }

    private Value() {
        this.kindCase_ = 0;
        this.memoizedIsInitialized = (byte) -1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
    protected java.lang.Object newInstance(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.UnusedPrivateParameter unused) {
        return new com.google.crypto.tink.shaded.protobuf.Value();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet getUnknownFields() {
        return this.unknownFields;
    }

    private Value(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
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
                    } else if (tag == 8) {
                        int rawValue = input.readEnum();
                        this.kindCase_ = 1;
                        this.kind_ = java.lang.Integer.valueOf(rawValue);
                    } else if (tag == 17) {
                        this.kindCase_ = 2;
                        this.kind_ = java.lang.Double.valueOf(input.readDouble());
                    } else if (tag == 26) {
                        java.lang.String s = input.readStringRequireUtf8();
                        this.kindCase_ = 3;
                        this.kind_ = s;
                    } else if (tag == 32) {
                        this.kindCase_ = 4;
                        this.kind_ = java.lang.Boolean.valueOf(input.readBool());
                    } else if (tag == 42) {
                        com.google.crypto.tink.shaded.protobuf.Struct.Builder subBuilder = this.kindCase_ == 5 ? ((com.google.crypto.tink.shaded.protobuf.Struct) this.kind_).toBuilder() : null;
                        com.google.crypto.tink.shaded.protobuf.MessageLite message = input.readMessage(com.google.crypto.tink.shaded.protobuf.Struct.parser(), extensionRegistry);
                        this.kind_ = message;
                        if (subBuilder != null) {
                            subBuilder.mergeFrom((com.google.crypto.tink.shaded.protobuf.Struct) message);
                            this.kind_ = subBuilder.buildPartial();
                        }
                        this.kindCase_ = 5;
                    } else if (tag == 50) {
                        com.google.crypto.tink.shaded.protobuf.ListValue.Builder subBuilder2 = this.kindCase_ == 6 ? ((com.google.crypto.tink.shaded.protobuf.ListValue) this.kind_).toBuilder() : null;
                        com.google.crypto.tink.shaded.protobuf.MessageLite message2 = input.readMessage(com.google.crypto.tink.shaded.protobuf.ListValue.parser(), extensionRegistry);
                        this.kind_ = message2;
                        if (subBuilder2 != null) {
                            subBuilder2.mergeFrom((com.google.crypto.tink.shaded.protobuf.ListValue) message2);
                            this.kind_ = subBuilder2.buildPartial();
                        }
                        this.kindCase_ = 6;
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
        return com.google.crypto.tink.shaded.protobuf.StructProto.internal_static_google_protobuf_Value_descriptor;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
    protected com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return com.google.crypto.tink.shaded.protobuf.StructProto.internal_static_google_protobuf_Value_fieldAccessorTable.ensureFieldAccessorsInitialized(com.google.crypto.tink.shaded.protobuf.Value.class, com.google.crypto.tink.shaded.protobuf.Value.Builder.class);
    }

    public enum KindCase implements com.google.crypto.tink.shaded.protobuf.Internal.EnumLite, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.InternalOneOfEnum {
        NULL_VALUE(1),
        NUMBER_VALUE(2),
        STRING_VALUE(3),
        BOOL_VALUE(4),
        STRUCT_VALUE(5),
        LIST_VALUE(6),
        KIND_NOT_SET(0);

        private final int value;

        KindCase(int value) {
            this.value = value;
        }

        @java.lang.Deprecated
        public static com.google.crypto.tink.shaded.protobuf.Value.KindCase valueOf(int value) {
            return forNumber(value);
        }

        public static com.google.crypto.tink.shaded.protobuf.Value.KindCase forNumber(int value) {
            switch (value) {
                case 0:
                    return KIND_NOT_SET;
                case 1:
                    return NULL_VALUE;
                case 2:
                    return NUMBER_VALUE;
                case 3:
                    return STRING_VALUE;
                case 4:
                    return BOOL_VALUE;
                case 5:
                    return STRUCT_VALUE;
                case 6:
                    return LIST_VALUE;
                default:
                    return null;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumLite
        public int getNumber() {
            return this.value;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ValueOrBuilder
    public com.google.crypto.tink.shaded.protobuf.Value.KindCase getKindCase() {
        return com.google.crypto.tink.shaded.protobuf.Value.KindCase.forNumber(this.kindCase_);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ValueOrBuilder
    public int getNullValueValue() {
        if (this.kindCase_ == 1) {
            return ((java.lang.Integer) this.kind_).intValue();
        }
        return 0;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ValueOrBuilder
    public com.google.crypto.tink.shaded.protobuf.NullValue getNullValue() {
        if (this.kindCase_ == 1) {
            com.google.crypto.tink.shaded.protobuf.NullValue result = com.google.crypto.tink.shaded.protobuf.NullValue.valueOf(((java.lang.Integer) this.kind_).intValue());
            return result == null ? com.google.crypto.tink.shaded.protobuf.NullValue.UNRECOGNIZED : result;
        }
        return com.google.crypto.tink.shaded.protobuf.NullValue.NULL_VALUE;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ValueOrBuilder
    public double getNumberValue() {
        if (this.kindCase_ == 2) {
            return ((java.lang.Double) this.kind_).doubleValue();
        }
        return 0.0d;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ValueOrBuilder
    public java.lang.String getStringValue() {
        java.lang.Object ref = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        if (this.kindCase_ == 3) {
            ref = this.kind_;
        }
        if (ref instanceof java.lang.String) {
            return (java.lang.String) ref;
        }
        com.google.crypto.tink.shaded.protobuf.ByteString bs = (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
        java.lang.String s = bs.toStringUtf8();
        if (this.kindCase_ == 3) {
            this.kind_ = s;
        }
        return s;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ValueOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ByteString getStringValueBytes() {
        java.lang.Object ref = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        if (this.kindCase_ == 3) {
            ref = this.kind_;
        }
        if (ref instanceof java.lang.String) {
            com.google.crypto.tink.shaded.protobuf.ByteString b = com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8((java.lang.String) ref);
            if (this.kindCase_ == 3) {
                this.kind_ = b;
            }
            return b;
        }
        return (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ValueOrBuilder
    public boolean getBoolValue() {
        if (this.kindCase_ == 4) {
            return ((java.lang.Boolean) this.kind_).booleanValue();
        }
        return false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ValueOrBuilder
    public boolean hasStructValue() {
        return this.kindCase_ == 5;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ValueOrBuilder
    public com.google.crypto.tink.shaded.protobuf.Struct getStructValue() {
        if (this.kindCase_ == 5) {
            return (com.google.crypto.tink.shaded.protobuf.Struct) this.kind_;
        }
        return com.google.crypto.tink.shaded.protobuf.Struct.getDefaultInstance();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ValueOrBuilder
    public com.google.crypto.tink.shaded.protobuf.StructOrBuilder getStructValueOrBuilder() {
        if (this.kindCase_ == 5) {
            return (com.google.crypto.tink.shaded.protobuf.Struct) this.kind_;
        }
        return com.google.crypto.tink.shaded.protobuf.Struct.getDefaultInstance();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ValueOrBuilder
    public boolean hasListValue() {
        return this.kindCase_ == 6;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ValueOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ListValue getListValue() {
        if (this.kindCase_ == 6) {
            return (com.google.crypto.tink.shaded.protobuf.ListValue) this.kind_;
        }
        return com.google.crypto.tink.shaded.protobuf.ListValue.getDefaultInstance();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ValueOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ListValueOrBuilder getListValueOrBuilder() {
        if (this.kindCase_ == 6) {
            return (com.google.crypto.tink.shaded.protobuf.ListValue) this.kind_;
        }
        return com.google.crypto.tink.shaded.protobuf.ListValue.getDefaultInstance();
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
        if (this.kindCase_ == 1) {
            output.writeEnum(1, ((java.lang.Integer) this.kind_).intValue());
        }
        if (this.kindCase_ == 2) {
            output.writeDouble(2, ((java.lang.Double) this.kind_).doubleValue());
        }
        if (this.kindCase_ == 3) {
            com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.writeString(output, 3, this.kind_);
        }
        if (this.kindCase_ == 4) {
            output.writeBool(4, ((java.lang.Boolean) this.kind_).booleanValue());
        }
        if (this.kindCase_ == 5) {
            output.writeMessage(5, (com.google.crypto.tink.shaded.protobuf.Struct) this.kind_);
        }
        if (this.kindCase_ == 6) {
            output.writeMessage(6, (com.google.crypto.tink.shaded.protobuf.ListValue) this.kind_);
        }
        this.unknownFields.writeTo(output);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.MessageLite
    public int getSerializedSize() {
        int size = this.memoizedSize;
        if (size != -1) {
            return size;
        }
        int size2 = this.kindCase_ == 1 ? 0 + com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeEnumSize(1, ((java.lang.Integer) this.kind_).intValue()) : 0;
        if (this.kindCase_ == 2) {
            size2 += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeDoubleSize(2, ((java.lang.Double) this.kind_).doubleValue());
        }
        if (this.kindCase_ == 3) {
            size2 += com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.computeStringSize(3, this.kind_);
        }
        if (this.kindCase_ == 4) {
            size2 += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeBoolSize(4, ((java.lang.Boolean) this.kind_).booleanValue());
        }
        if (this.kindCase_ == 5) {
            size2 += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeMessageSize(5, (com.google.crypto.tink.shaded.protobuf.Struct) this.kind_);
        }
        if (this.kindCase_ == 6) {
            size2 += com.google.crypto.tink.shaded.protobuf.CodedOutputStream.computeMessageSize(6, (com.google.crypto.tink.shaded.protobuf.ListValue) this.kind_);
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
        if (!(obj instanceof com.google.crypto.tink.shaded.protobuf.Value)) {
            return super.equals(obj);
        }
        com.google.crypto.tink.shaded.protobuf.Value other = (com.google.crypto.tink.shaded.protobuf.Value) obj;
        if (!getKindCase().equals(other.getKindCase())) {
            return false;
        }
        switch (this.kindCase_) {
            case 1:
                if (getNullValueValue() != other.getNullValueValue()) {
                    return false;
                }
                break;
            case 2:
                if (java.lang.Double.doubleToLongBits(getNumberValue()) != java.lang.Double.doubleToLongBits(other.getNumberValue())) {
                    return false;
                }
                break;
            case 3:
                if (!getStringValue().equals(other.getStringValue())) {
                    return false;
                }
                break;
            case 4:
                if (getBoolValue() != other.getBoolValue()) {
                    return false;
                }
                break;
            case 5:
                if (!getStructValue().equals(other.getStructValue())) {
                    return false;
                }
                break;
            case 6:
                if (!getListValue().equals(other.getListValue())) {
                    return false;
                }
                break;
        }
        return this.unknownFields.equals(other.unknownFields);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage, com.google.crypto.tink.shaded.protobuf.Message
    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        int hash = (41 * 19) + getDescriptor().hashCode();
        switch (this.kindCase_) {
            case 1:
                hash = (((hash * 37) + 1) * 53) + getNullValueValue();
                break;
            case 2:
                hash = (((hash * 37) + 2) * 53) + com.google.crypto.tink.shaded.protobuf.Internal.hashLong(java.lang.Double.doubleToLongBits(getNumberValue()));
                break;
            case 3:
                hash = (((hash * 37) + 3) * 53) + getStringValue().hashCode();
                break;
            case 4:
                hash = (((hash * 37) + 4) * 53) + com.google.crypto.tink.shaded.protobuf.Internal.hashBoolean(getBoolValue());
                break;
            case 5:
                hash = (((hash * 37) + 5) * 53) + getStructValue().hashCode();
                break;
            case 6:
                hash = (((hash * 37) + 6) * 53) + getListValue().hashCode();
                break;
        }
        int hash2 = (hash * 29) + this.unknownFields.hashCode();
        this.memoizedHashCode = hash2;
        return hash2;
    }

    public static com.google.crypto.tink.shaded.protobuf.Value parseFrom(java.nio.ByteBuffer data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data);
    }

    public static com.google.crypto.tink.shaded.protobuf.Value parseFrom(java.nio.ByteBuffer data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.Value parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data);
    }

    public static com.google.crypto.tink.shaded.protobuf.Value parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.Value parseFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data);
    }

    public static com.google.crypto.tink.shaded.protobuf.Value parseFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return PARSER.parseFrom(data, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.Value parseFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.Value) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static com.google.crypto.tink.shaded.protobuf.Value parseFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.Value) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.Value parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.Value) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
    }

    public static com.google.crypto.tink.shaded.protobuf.Value parseDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.Value) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.Value parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.Value) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input);
    }

    public static com.google.crypto.tink.shaded.protobuf.Value parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.shaded.protobuf.Value) com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.Value.Builder newBuilderForType() {
        return newBuilder();
    }

    public static com.google.crypto.tink.shaded.protobuf.Value.Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static com.google.crypto.tink.shaded.protobuf.Value.Builder newBuilder(com.google.crypto.tink.shaded.protobuf.Value prototype) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.Value.Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new com.google.crypto.tink.shaded.protobuf.Value.Builder() : new com.google.crypto.tink.shaded.protobuf.Value.Builder().mergeFrom(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3
    public com.google.crypto.tink.shaded.protobuf.Value.Builder newBuilderForType(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.BuilderParent parent) {
        com.google.crypto.tink.shaded.protobuf.Value.Builder builder = new com.google.crypto.tink.shaded.protobuf.Value.Builder(parent);
        return builder;
    }

    public static final class Builder extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder<com.google.crypto.tink.shaded.protobuf.Value.Builder> implements com.google.crypto.tink.shaded.protobuf.ValueOrBuilder {
        private int kindCase_;
        private java.lang.Object kind_;
        private com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.ListValue, com.google.crypto.tink.shaded.protobuf.ListValue.Builder, com.google.crypto.tink.shaded.protobuf.ListValueOrBuilder> listValueBuilder_;
        private com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Struct, com.google.crypto.tink.shaded.protobuf.Struct.Builder, com.google.crypto.tink.shaded.protobuf.StructOrBuilder> structValueBuilder_;

        public static final com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptor() {
            return com.google.crypto.tink.shaded.protobuf.StructProto.internal_static_google_protobuf_Value_descriptor;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder
        protected com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return com.google.crypto.tink.shaded.protobuf.StructProto.internal_static_google_protobuf_Value_fieldAccessorTable.ensureFieldAccessorsInitialized(com.google.crypto.tink.shaded.protobuf.Value.class, com.google.crypto.tink.shaded.protobuf.Value.Builder.class);
        }

        private Builder() {
            this.kindCase_ = 0;
            maybeForceBuilderInitialization();
        }

        private Builder(com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.BuilderParent parent) {
            super(parent);
            this.kindCase_ = 0;
            maybeForceBuilderInitialization();
        }

        private void maybeForceBuilderInitialization() {
            boolean z = com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.alwaysUseFieldBuilders;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Value.Builder clear() {
            super.clear();
            this.kindCase_ = 0;
            this.kind_ = null;
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public com.google.crypto.tink.shaded.protobuf.Descriptors.Descriptor getDescriptorForType() {
            return com.google.crypto.tink.shaded.protobuf.StructProto.internal_static_google_protobuf_Value_descriptor;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
        public com.google.crypto.tink.shaded.protobuf.Value getDefaultInstanceForType() {
            return com.google.crypto.tink.shaded.protobuf.Value.getDefaultInstance();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Value build() {
            com.google.crypto.tink.shaded.protobuf.Value result = buildPartial();
            if (!result.isInitialized()) {
                throw newUninitializedMessageException((com.google.crypto.tink.shaded.protobuf.Message) result);
            }
            return result;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Value buildPartial() {
            com.google.crypto.tink.shaded.protobuf.Value result = new com.google.crypto.tink.shaded.protobuf.Value(this);
            if (this.kindCase_ == 1) {
                result.kind_ = this.kind_;
            }
            if (this.kindCase_ == 2) {
                result.kind_ = this.kind_;
            }
            if (this.kindCase_ == 3) {
                result.kind_ = this.kind_;
            }
            if (this.kindCase_ == 4) {
                result.kind_ = this.kind_;
            }
            if (this.kindCase_ == 5) {
                com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Struct, com.google.crypto.tink.shaded.protobuf.Struct.Builder, com.google.crypto.tink.shaded.protobuf.StructOrBuilder> singleFieldBuilderV3 = this.structValueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    result.kind_ = this.kind_;
                } else {
                    result.kind_ = singleFieldBuilderV3.build();
                }
            }
            if (this.kindCase_ == 6) {
                com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.ListValue, com.google.crypto.tink.shaded.protobuf.ListValue.Builder, com.google.crypto.tink.shaded.protobuf.ListValueOrBuilder> singleFieldBuilderV32 = this.listValueBuilder_;
                if (singleFieldBuilderV32 == null) {
                    result.kind_ = this.kind_;
                } else {
                    result.kind_ = singleFieldBuilderV32.build();
                }
            }
            result.kindCase_ = this.kindCase_;
            onBuilt();
            return result;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
        /* renamed from: clone */
        public com.google.crypto.tink.shaded.protobuf.Value.Builder mo0clone() {
            return (com.google.crypto.tink.shaded.protobuf.Value.Builder) super.mo0clone();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Value.Builder setField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
            return (com.google.crypto.tink.shaded.protobuf.Value.Builder) super.setField(field, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Value.Builder clearField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field) {
            return (com.google.crypto.tink.shaded.protobuf.Value.Builder) super.clearField(field);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Value.Builder clearOneof(com.google.crypto.tink.shaded.protobuf.Descriptors.OneofDescriptor oneof) {
            return (com.google.crypto.tink.shaded.protobuf.Value.Builder) super.clearOneof(oneof);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Value.Builder setRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, int index, java.lang.Object value) {
            return (com.google.crypto.tink.shaded.protobuf.Value.Builder) super.setRepeatedField(field, index, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Value.Builder addRepeatedField(com.google.crypto.tink.shaded.protobuf.Descriptors.FieldDescriptor field, java.lang.Object value) {
            return (com.google.crypto.tink.shaded.protobuf.Value.Builder) super.addRepeatedField(field, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public com.google.crypto.tink.shaded.protobuf.Value.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.Message other) {
            if (other instanceof com.google.crypto.tink.shaded.protobuf.Value) {
                return mergeFrom((com.google.crypto.tink.shaded.protobuf.Value) other);
            }
            super.mergeFrom(other);
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Value.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.Value other) {
            if (other == com.google.crypto.tink.shaded.protobuf.Value.getDefaultInstance()) {
                return this;
            }
            switch (com.google.crypto.tink.shaded.protobuf.Value.AnonymousClass2.$SwitchMap$com$google$protobuf$Value$KindCase[other.getKindCase().ordinal()]) {
                case 1:
                    setNullValueValue(other.getNullValueValue());
                    break;
                case 2:
                    setNumberValue(other.getNumberValue());
                    break;
                case 3:
                    this.kindCase_ = 3;
                    this.kind_ = other.kind_;
                    onChanged();
                    break;
                case 4:
                    setBoolValue(other.getBoolValue());
                    break;
                case 5:
                    mergeStructValue(other.getStructValue());
                    break;
                case 6:
                    mergeListValue(other.getListValue());
                    break;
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
        public com.google.crypto.tink.shaded.protobuf.Value.Builder mergeFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            com.google.crypto.tink.shaded.protobuf.Value parsedMessage = null;
            try {
                try {
                    parsedMessage = (com.google.crypto.tink.shaded.protobuf.Value) com.google.crypto.tink.shaded.protobuf.Value.PARSER.parsePartialFrom(input, extensionRegistry);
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

        @Override // com.google.crypto.tink.shaded.protobuf.ValueOrBuilder
        public com.google.crypto.tink.shaded.protobuf.Value.KindCase getKindCase() {
            return com.google.crypto.tink.shaded.protobuf.Value.KindCase.forNumber(this.kindCase_);
        }

        public com.google.crypto.tink.shaded.protobuf.Value.Builder clearKind() {
            this.kindCase_ = 0;
            this.kind_ = null;
            onChanged();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ValueOrBuilder
        public int getNullValueValue() {
            if (this.kindCase_ == 1) {
                return ((java.lang.Integer) this.kind_).intValue();
            }
            return 0;
        }

        public com.google.crypto.tink.shaded.protobuf.Value.Builder setNullValueValue(int value) {
            this.kindCase_ = 1;
            this.kind_ = java.lang.Integer.valueOf(value);
            onChanged();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ValueOrBuilder
        public com.google.crypto.tink.shaded.protobuf.NullValue getNullValue() {
            if (this.kindCase_ == 1) {
                com.google.crypto.tink.shaded.protobuf.NullValue result = com.google.crypto.tink.shaded.protobuf.NullValue.valueOf(((java.lang.Integer) this.kind_).intValue());
                return result == null ? com.google.crypto.tink.shaded.protobuf.NullValue.UNRECOGNIZED : result;
            }
            return com.google.crypto.tink.shaded.protobuf.NullValue.NULL_VALUE;
        }

        public com.google.crypto.tink.shaded.protobuf.Value.Builder setNullValue(com.google.crypto.tink.shaded.protobuf.NullValue value) {
            if (value == null) {
                throw new java.lang.NullPointerException();
            }
            this.kindCase_ = 1;
            this.kind_ = java.lang.Integer.valueOf(value.getNumber());
            onChanged();
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Value.Builder clearNullValue() {
            if (this.kindCase_ == 1) {
                this.kindCase_ = 0;
                this.kind_ = null;
                onChanged();
            }
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ValueOrBuilder
        public double getNumberValue() {
            if (this.kindCase_ == 2) {
                return ((java.lang.Double) this.kind_).doubleValue();
            }
            return 0.0d;
        }

        public com.google.crypto.tink.shaded.protobuf.Value.Builder setNumberValue(double value) {
            this.kindCase_ = 2;
            this.kind_ = java.lang.Double.valueOf(value);
            onChanged();
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Value.Builder clearNumberValue() {
            if (this.kindCase_ == 2) {
                this.kindCase_ = 0;
                this.kind_ = null;
                onChanged();
            }
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ValueOrBuilder
        public java.lang.String getStringValue() {
            java.lang.Object ref = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            if (this.kindCase_ == 3) {
                ref = this.kind_;
            }
            if (!(ref instanceof java.lang.String)) {
                com.google.crypto.tink.shaded.protobuf.ByteString bs = (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
                java.lang.String s = bs.toStringUtf8();
                if (this.kindCase_ == 3) {
                    this.kind_ = s;
                }
                return s;
            }
            return (java.lang.String) ref;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ValueOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ByteString getStringValueBytes() {
            java.lang.Object ref = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            if (this.kindCase_ == 3) {
                ref = this.kind_;
            }
            if (ref instanceof java.lang.String) {
                com.google.crypto.tink.shaded.protobuf.ByteString b = com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8((java.lang.String) ref);
                if (this.kindCase_ == 3) {
                    this.kind_ = b;
                }
                return b;
            }
            return (com.google.crypto.tink.shaded.protobuf.ByteString) ref;
        }

        public com.google.crypto.tink.shaded.protobuf.Value.Builder setStringValue(java.lang.String value) {
            if (value == null) {
                throw new java.lang.NullPointerException();
            }
            this.kindCase_ = 3;
            this.kind_ = value;
            onChanged();
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Value.Builder clearStringValue() {
            if (this.kindCase_ == 3) {
                this.kindCase_ = 0;
                this.kind_ = null;
                onChanged();
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Value.Builder setStringValueBytes(com.google.crypto.tink.shaded.protobuf.ByteString value) throws java.lang.IllegalArgumentException {
            if (value == null) {
                throw new java.lang.NullPointerException();
            }
            com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.checkByteStringIsUtf8(value);
            this.kindCase_ = 3;
            this.kind_ = value;
            onChanged();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ValueOrBuilder
        public boolean getBoolValue() {
            if (this.kindCase_ == 4) {
                return ((java.lang.Boolean) this.kind_).booleanValue();
            }
            return false;
        }

        public com.google.crypto.tink.shaded.protobuf.Value.Builder setBoolValue(boolean value) {
            this.kindCase_ = 4;
            this.kind_ = java.lang.Boolean.valueOf(value);
            onChanged();
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Value.Builder clearBoolValue() {
            if (this.kindCase_ == 4) {
                this.kindCase_ = 0;
                this.kind_ = null;
                onChanged();
            }
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ValueOrBuilder
        public boolean hasStructValue() {
            return this.kindCase_ == 5;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ValueOrBuilder
        public com.google.crypto.tink.shaded.protobuf.Struct getStructValue() {
            com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Struct, com.google.crypto.tink.shaded.protobuf.Struct.Builder, com.google.crypto.tink.shaded.protobuf.StructOrBuilder> singleFieldBuilderV3 = this.structValueBuilder_;
            if (singleFieldBuilderV3 == null) {
                if (this.kindCase_ == 5) {
                    return (com.google.crypto.tink.shaded.protobuf.Struct) this.kind_;
                }
                return com.google.crypto.tink.shaded.protobuf.Struct.getDefaultInstance();
            }
            if (this.kindCase_ == 5) {
                return (com.google.crypto.tink.shaded.protobuf.Struct) singleFieldBuilderV3.getMessage();
            }
            return com.google.crypto.tink.shaded.protobuf.Struct.getDefaultInstance();
        }

        public com.google.crypto.tink.shaded.protobuf.Value.Builder setStructValue(com.google.crypto.tink.shaded.protobuf.Struct value) {
            com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Struct, com.google.crypto.tink.shaded.protobuf.Struct.Builder, com.google.crypto.tink.shaded.protobuf.StructOrBuilder> singleFieldBuilderV3 = this.structValueBuilder_;
            if (singleFieldBuilderV3 == null) {
                if (value == null) {
                    throw new java.lang.NullPointerException();
                }
                this.kind_ = value;
                onChanged();
            } else {
                singleFieldBuilderV3.setMessage(value);
            }
            this.kindCase_ = 5;
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Value.Builder setStructValue(com.google.crypto.tink.shaded.protobuf.Struct.Builder builderForValue) {
            com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Struct, com.google.crypto.tink.shaded.protobuf.Struct.Builder, com.google.crypto.tink.shaded.protobuf.StructOrBuilder> singleFieldBuilderV3 = this.structValueBuilder_;
            if (singleFieldBuilderV3 == null) {
                this.kind_ = builderForValue.build();
                onChanged();
            } else {
                singleFieldBuilderV3.setMessage(builderForValue.build());
            }
            this.kindCase_ = 5;
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Value.Builder mergeStructValue(com.google.crypto.tink.shaded.protobuf.Struct value) {
            com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Struct, com.google.crypto.tink.shaded.protobuf.Struct.Builder, com.google.crypto.tink.shaded.protobuf.StructOrBuilder> singleFieldBuilderV3 = this.structValueBuilder_;
            if (singleFieldBuilderV3 == null) {
                if (this.kindCase_ == 5 && this.kind_ != com.google.crypto.tink.shaded.protobuf.Struct.getDefaultInstance()) {
                    this.kind_ = com.google.crypto.tink.shaded.protobuf.Struct.newBuilder((com.google.crypto.tink.shaded.protobuf.Struct) this.kind_).mergeFrom(value).buildPartial();
                } else {
                    this.kind_ = value;
                }
                onChanged();
            } else {
                if (this.kindCase_ == 5) {
                    singleFieldBuilderV3.mergeFrom(value);
                }
                this.structValueBuilder_.setMessage(value);
            }
            this.kindCase_ = 5;
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Value.Builder clearStructValue() {
            com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Struct, com.google.crypto.tink.shaded.protobuf.Struct.Builder, com.google.crypto.tink.shaded.protobuf.StructOrBuilder> singleFieldBuilderV3 = this.structValueBuilder_;
            if (singleFieldBuilderV3 == null) {
                if (this.kindCase_ == 5) {
                    this.kindCase_ = 0;
                    this.kind_ = null;
                    onChanged();
                }
            } else {
                if (this.kindCase_ == 5) {
                    this.kindCase_ = 0;
                    this.kind_ = null;
                }
                singleFieldBuilderV3.clear();
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Struct.Builder getStructValueBuilder() {
            return (com.google.crypto.tink.shaded.protobuf.Struct.Builder) getStructValueFieldBuilder().getBuilder();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ValueOrBuilder
        public com.google.crypto.tink.shaded.protobuf.StructOrBuilder getStructValueOrBuilder() {
            com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Struct, com.google.crypto.tink.shaded.protobuf.Struct.Builder, com.google.crypto.tink.shaded.protobuf.StructOrBuilder> singleFieldBuilderV3;
            int i = this.kindCase_;
            if (i == 5 && (singleFieldBuilderV3 = this.structValueBuilder_) != null) {
                return (com.google.crypto.tink.shaded.protobuf.StructOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }
            if (i == 5) {
                return (com.google.crypto.tink.shaded.protobuf.Struct) this.kind_;
            }
            return com.google.crypto.tink.shaded.protobuf.Struct.getDefaultInstance();
        }

        private com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.Struct, com.google.crypto.tink.shaded.protobuf.Struct.Builder, com.google.crypto.tink.shaded.protobuf.StructOrBuilder> getStructValueFieldBuilder() {
            if (this.structValueBuilder_ == null) {
                if (this.kindCase_ != 5) {
                    this.kind_ = com.google.crypto.tink.shaded.protobuf.Struct.getDefaultInstance();
                }
                this.structValueBuilder_ = new com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<>((com.google.crypto.tink.shaded.protobuf.Struct) this.kind_, getParentForChildren(), isClean());
                this.kind_ = null;
            }
            this.kindCase_ = 5;
            onChanged();
            return this.structValueBuilder_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ValueOrBuilder
        public boolean hasListValue() {
            return this.kindCase_ == 6;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ValueOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ListValue getListValue() {
            com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.ListValue, com.google.crypto.tink.shaded.protobuf.ListValue.Builder, com.google.crypto.tink.shaded.protobuf.ListValueOrBuilder> singleFieldBuilderV3 = this.listValueBuilder_;
            if (singleFieldBuilderV3 == null) {
                if (this.kindCase_ == 6) {
                    return (com.google.crypto.tink.shaded.protobuf.ListValue) this.kind_;
                }
                return com.google.crypto.tink.shaded.protobuf.ListValue.getDefaultInstance();
            }
            if (this.kindCase_ == 6) {
                return (com.google.crypto.tink.shaded.protobuf.ListValue) singleFieldBuilderV3.getMessage();
            }
            return com.google.crypto.tink.shaded.protobuf.ListValue.getDefaultInstance();
        }

        public com.google.crypto.tink.shaded.protobuf.Value.Builder setListValue(com.google.crypto.tink.shaded.protobuf.ListValue value) {
            com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.ListValue, com.google.crypto.tink.shaded.protobuf.ListValue.Builder, com.google.crypto.tink.shaded.protobuf.ListValueOrBuilder> singleFieldBuilderV3 = this.listValueBuilder_;
            if (singleFieldBuilderV3 == null) {
                if (value == null) {
                    throw new java.lang.NullPointerException();
                }
                this.kind_ = value;
                onChanged();
            } else {
                singleFieldBuilderV3.setMessage(value);
            }
            this.kindCase_ = 6;
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Value.Builder setListValue(com.google.crypto.tink.shaded.protobuf.ListValue.Builder builderForValue) {
            com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.ListValue, com.google.crypto.tink.shaded.protobuf.ListValue.Builder, com.google.crypto.tink.shaded.protobuf.ListValueOrBuilder> singleFieldBuilderV3 = this.listValueBuilder_;
            if (singleFieldBuilderV3 == null) {
                this.kind_ = builderForValue.build();
                onChanged();
            } else {
                singleFieldBuilderV3.setMessage(builderForValue.build());
            }
            this.kindCase_ = 6;
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Value.Builder mergeListValue(com.google.crypto.tink.shaded.protobuf.ListValue value) {
            com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.ListValue, com.google.crypto.tink.shaded.protobuf.ListValue.Builder, com.google.crypto.tink.shaded.protobuf.ListValueOrBuilder> singleFieldBuilderV3 = this.listValueBuilder_;
            if (singleFieldBuilderV3 == null) {
                if (this.kindCase_ == 6 && this.kind_ != com.google.crypto.tink.shaded.protobuf.ListValue.getDefaultInstance()) {
                    this.kind_ = com.google.crypto.tink.shaded.protobuf.ListValue.newBuilder((com.google.crypto.tink.shaded.protobuf.ListValue) this.kind_).mergeFrom(value).buildPartial();
                } else {
                    this.kind_ = value;
                }
                onChanged();
            } else {
                if (this.kindCase_ == 6) {
                    singleFieldBuilderV3.mergeFrom(value);
                }
                this.listValueBuilder_.setMessage(value);
            }
            this.kindCase_ = 6;
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.Value.Builder clearListValue() {
            com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.ListValue, com.google.crypto.tink.shaded.protobuf.ListValue.Builder, com.google.crypto.tink.shaded.protobuf.ListValueOrBuilder> singleFieldBuilderV3 = this.listValueBuilder_;
            if (singleFieldBuilderV3 == null) {
                if (this.kindCase_ == 6) {
                    this.kindCase_ = 0;
                    this.kind_ = null;
                    onChanged();
                }
            } else {
                if (this.kindCase_ == 6) {
                    this.kindCase_ = 0;
                    this.kind_ = null;
                }
                singleFieldBuilderV3.clear();
            }
            return this;
        }

        public com.google.crypto.tink.shaded.protobuf.ListValue.Builder getListValueBuilder() {
            return (com.google.crypto.tink.shaded.protobuf.ListValue.Builder) getListValueFieldBuilder().getBuilder();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ValueOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ListValueOrBuilder getListValueOrBuilder() {
            com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.ListValue, com.google.crypto.tink.shaded.protobuf.ListValue.Builder, com.google.crypto.tink.shaded.protobuf.ListValueOrBuilder> singleFieldBuilderV3;
            int i = this.kindCase_;
            if (i == 6 && (singleFieldBuilderV3 = this.listValueBuilder_) != null) {
                return (com.google.crypto.tink.shaded.protobuf.ListValueOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }
            if (i == 6) {
                return (com.google.crypto.tink.shaded.protobuf.ListValue) this.kind_;
            }
            return com.google.crypto.tink.shaded.protobuf.ListValue.getDefaultInstance();
        }

        private com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<com.google.crypto.tink.shaded.protobuf.ListValue, com.google.crypto.tink.shaded.protobuf.ListValue.Builder, com.google.crypto.tink.shaded.protobuf.ListValueOrBuilder> getListValueFieldBuilder() {
            if (this.listValueBuilder_ == null) {
                if (this.kindCase_ != 6) {
                    this.kind_ = com.google.crypto.tink.shaded.protobuf.ListValue.getDefaultInstance();
                }
                this.listValueBuilder_ = new com.google.crypto.tink.shaded.protobuf.SingleFieldBuilderV3<>((com.google.crypto.tink.shaded.protobuf.ListValue) this.kind_, getParentForChildren(), isClean());
                this.kind_ = null;
            }
            this.kindCase_ = 6;
            onChanged();
            return this.listValueBuilder_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public final com.google.crypto.tink.shaded.protobuf.Value.Builder setUnknownFields(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields) {
            return (com.google.crypto.tink.shaded.protobuf.Value.Builder) super.setUnknownFields(unknownFields);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessage.Builder, com.google.crypto.tink.shaded.protobuf.Message.Builder
        public final com.google.crypto.tink.shaded.protobuf.Value.Builder mergeUnknownFields(final com.google.crypto.tink.shaded.protobuf.UnknownFieldSet unknownFields) {
            return (com.google.crypto.tink.shaded.protobuf.Value.Builder) super.mergeUnknownFields(unknownFields);
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.Value$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$Value$KindCase;

        static {
            int[] iArr = new int[com.google.crypto.tink.shaded.protobuf.Value.KindCase.values().length];
            $SwitchMap$com$google$protobuf$Value$KindCase = iArr;
            try {
                iArr[com.google.crypto.tink.shaded.protobuf.Value.KindCase.NULL_VALUE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$protobuf$Value$KindCase[com.google.crypto.tink.shaded.protobuf.Value.KindCase.NUMBER_VALUE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$protobuf$Value$KindCase[com.google.crypto.tink.shaded.protobuf.Value.KindCase.STRING_VALUE.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$protobuf$Value$KindCase[com.google.crypto.tink.shaded.protobuf.Value.KindCase.BOOL_VALUE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$protobuf$Value$KindCase[com.google.crypto.tink.shaded.protobuf.Value.KindCase.STRUCT_VALUE.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$protobuf$Value$KindCase[com.google.crypto.tink.shaded.protobuf.Value.KindCase.LIST_VALUE.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$protobuf$Value$KindCase[com.google.crypto.tink.shaded.protobuf.Value.KindCase.KIND_NOT_SET.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError e7) {
            }
        }
    }

    public static com.google.crypto.tink.shaded.protobuf.Value getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.Value> parser() {
        return PARSER;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3, com.google.crypto.tink.shaded.protobuf.MessageLite, com.google.crypto.tink.shaded.protobuf.Message
    public com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.shaded.protobuf.Value> getParserForType() {
        return PARSER;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder, com.google.crypto.tink.shaded.protobuf.MessageOrBuilder
    public com.google.crypto.tink.shaded.protobuf.Value getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }
}
