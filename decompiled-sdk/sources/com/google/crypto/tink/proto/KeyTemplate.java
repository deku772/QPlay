package com.google.crypto.tink.proto;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class KeyTemplate extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<com.google.crypto.tink.proto.KeyTemplate, com.google.crypto.tink.proto.KeyTemplate.Builder> implements com.google.crypto.tink.proto.KeyTemplateOrBuilder {
    private static final com.google.crypto.tink.proto.KeyTemplate DEFAULT_INSTANCE;
    public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.KeyTemplate> PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int outputPrefixType_;
    private java.lang.String typeUrl_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
    private com.google.crypto.tink.shaded.protobuf.ByteString value_ = com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY;

    private KeyTemplate() {
    }

    @Override // com.google.crypto.tink.proto.KeyTemplateOrBuilder
    public java.lang.String getTypeUrl() {
        return this.typeUrl_;
    }

    @Override // com.google.crypto.tink.proto.KeyTemplateOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ByteString getTypeUrlBytes() {
        return com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8(this.typeUrl_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypeUrl(java.lang.String value) {
        value.getClass();
        this.typeUrl_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTypeUrl() {
        this.typeUrl_ = getDefaultInstance().getTypeUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypeUrlBytes(com.google.crypto.tink.shaded.protobuf.ByteString value) {
        checkByteStringIsUtf8(value);
        this.typeUrl_ = value.toStringUtf8();
    }

    @Override // com.google.crypto.tink.proto.KeyTemplateOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ByteString getValue() {
        return this.value_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValue(com.google.crypto.tink.shaded.protobuf.ByteString value) {
        value.getClass();
        this.value_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValue() {
        this.value_ = getDefaultInstance().getValue();
    }

    @Override // com.google.crypto.tink.proto.KeyTemplateOrBuilder
    public int getOutputPrefixTypeValue() {
        return this.outputPrefixType_;
    }

    @Override // com.google.crypto.tink.proto.KeyTemplateOrBuilder
    public com.google.crypto.tink.proto.OutputPrefixType getOutputPrefixType() {
        com.google.crypto.tink.proto.OutputPrefixType result = com.google.crypto.tink.proto.OutputPrefixType.forNumber(this.outputPrefixType_);
        return result == null ? com.google.crypto.tink.proto.OutputPrefixType.UNRECOGNIZED : result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOutputPrefixTypeValue(int value) {
        this.outputPrefixType_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOutputPrefixType(com.google.crypto.tink.proto.OutputPrefixType value) {
        this.outputPrefixType_ = value.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOutputPrefixType() {
        this.outputPrefixType_ = 0;
    }

    public static com.google.crypto.tink.proto.KeyTemplate parseFrom(java.nio.ByteBuffer data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.KeyTemplate) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.KeyTemplate parseFrom(java.nio.ByteBuffer data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.KeyTemplate) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.KeyTemplate parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.KeyTemplate) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.KeyTemplate parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.KeyTemplate) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.KeyTemplate parseFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.KeyTemplate) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.KeyTemplate parseFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.KeyTemplate) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.KeyTemplate parseFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.KeyTemplate) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.KeyTemplate parseFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.KeyTemplate) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.KeyTemplate parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.KeyTemplate) parseDelimitedFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.KeyTemplate parseDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.KeyTemplate) parseDelimitedFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.KeyTemplate parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.KeyTemplate) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.KeyTemplate parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.KeyTemplate) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.KeyTemplate.Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static com.google.crypto.tink.proto.KeyTemplate.Builder newBuilder(com.google.crypto.tink.proto.KeyTemplate prototype) {
        return DEFAULT_INSTANCE.createBuilder(prototype);
    }

    public static final class Builder extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder<com.google.crypto.tink.proto.KeyTemplate, com.google.crypto.tink.proto.KeyTemplate.Builder> implements com.google.crypto.tink.proto.KeyTemplateOrBuilder {
        /* synthetic */ Builder(com.google.crypto.tink.proto.KeyTemplate.AnonymousClass1 x0) {
            this();
        }

        private Builder() {
            super(com.google.crypto.tink.proto.KeyTemplate.DEFAULT_INSTANCE);
        }

        @Override // com.google.crypto.tink.proto.KeyTemplateOrBuilder
        public java.lang.String getTypeUrl() {
            return ((com.google.crypto.tink.proto.KeyTemplate) this.instance).getTypeUrl();
        }

        @Override // com.google.crypto.tink.proto.KeyTemplateOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ByteString getTypeUrlBytes() {
            return ((com.google.crypto.tink.proto.KeyTemplate) this.instance).getTypeUrlBytes();
        }

        public com.google.crypto.tink.proto.KeyTemplate.Builder setTypeUrl(java.lang.String value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeyTemplate) this.instance).setTypeUrl(value);
            return this;
        }

        public com.google.crypto.tink.proto.KeyTemplate.Builder clearTypeUrl() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeyTemplate) this.instance).clearTypeUrl();
            return this;
        }

        public com.google.crypto.tink.proto.KeyTemplate.Builder setTypeUrlBytes(com.google.crypto.tink.shaded.protobuf.ByteString value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeyTemplate) this.instance).setTypeUrlBytes(value);
            return this;
        }

        @Override // com.google.crypto.tink.proto.KeyTemplateOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ByteString getValue() {
            return ((com.google.crypto.tink.proto.KeyTemplate) this.instance).getValue();
        }

        public com.google.crypto.tink.proto.KeyTemplate.Builder setValue(com.google.crypto.tink.shaded.protobuf.ByteString value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeyTemplate) this.instance).setValue(value);
            return this;
        }

        public com.google.crypto.tink.proto.KeyTemplate.Builder clearValue() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeyTemplate) this.instance).clearValue();
            return this;
        }

        @Override // com.google.crypto.tink.proto.KeyTemplateOrBuilder
        public int getOutputPrefixTypeValue() {
            return ((com.google.crypto.tink.proto.KeyTemplate) this.instance).getOutputPrefixTypeValue();
        }

        public com.google.crypto.tink.proto.KeyTemplate.Builder setOutputPrefixTypeValue(int value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeyTemplate) this.instance).setOutputPrefixTypeValue(value);
            return this;
        }

        @Override // com.google.crypto.tink.proto.KeyTemplateOrBuilder
        public com.google.crypto.tink.proto.OutputPrefixType getOutputPrefixType() {
            return ((com.google.crypto.tink.proto.KeyTemplate) this.instance).getOutputPrefixType();
        }

        public com.google.crypto.tink.proto.KeyTemplate.Builder setOutputPrefixType(com.google.crypto.tink.proto.OutputPrefixType value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeyTemplate) this.instance).setOutputPrefixType(value);
            return this;
        }

        public com.google.crypto.tink.proto.KeyTemplate.Builder clearOutputPrefixType() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeyTemplate) this.instance).clearOutputPrefixType();
            return this;
        }
    }

    /* renamed from: com.google.crypto.tink.proto.KeyTemplate$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError e7) {
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite
    protected final java.lang.Object dynamicMethod(com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.MethodToInvoke method, java.lang.Object arg0, java.lang.Object arg1) {
        com.google.crypto.tink.proto.KeyTemplate.AnonymousClass1 anonymousClass1 = null;
        switch (com.google.crypto.tink.proto.KeyTemplate.AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
            case 1:
                return new com.google.crypto.tink.proto.KeyTemplate();
            case 2:
                return new com.google.crypto.tink.proto.KeyTemplate.Builder(anonymousClass1);
            case 3:
                java.lang.Object[] objects = {"typeUrl_", "value_", "outputPrefixType_"};
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", objects);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.KeyTemplate> parser = PARSER;
                if (parser == null) {
                    synchronized (com.google.crypto.tink.proto.KeyTemplate.class) {
                        parser = PARSER;
                        if (parser == null) {
                            parser = new com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                            PARSER = parser;
                        }
                    }
                }
                return parser;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new java.lang.UnsupportedOperationException();
        }
    }

    static {
        com.google.crypto.tink.proto.KeyTemplate defaultInstance = new com.google.crypto.tink.proto.KeyTemplate();
        DEFAULT_INSTANCE = defaultInstance;
        com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.registerDefaultInstance(com.google.crypto.tink.proto.KeyTemplate.class, defaultInstance);
    }

    public static com.google.crypto.tink.proto.KeyTemplate getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.KeyTemplate> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
