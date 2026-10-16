package com.google.crypto.tink.proto;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class KmsEnvelopeAeadKeyFormat extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat, com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat.Builder> implements com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormatOrBuilder {
    private static final com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat DEFAULT_INSTANCE;
    public static final int DEK_TEMPLATE_FIELD_NUMBER = 2;
    public static final int KEK_URI_FIELD_NUMBER = 1;
    private static volatile com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat> PARSER;
    private com.google.crypto.tink.proto.KeyTemplate dekTemplate_;
    private java.lang.String kekUri_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;

    private KmsEnvelopeAeadKeyFormat() {
    }

    @Override // com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormatOrBuilder
    public java.lang.String getKekUri() {
        return this.kekUri_;
    }

    @Override // com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormatOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ByteString getKekUriBytes() {
        return com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8(this.kekUri_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKekUri(java.lang.String value) {
        value.getClass();
        this.kekUri_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearKekUri() {
        this.kekUri_ = getDefaultInstance().getKekUri();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKekUriBytes(com.google.crypto.tink.shaded.protobuf.ByteString value) {
        checkByteStringIsUtf8(value);
        this.kekUri_ = value.toStringUtf8();
    }

    @Override // com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormatOrBuilder
    public boolean hasDekTemplate() {
        return this.dekTemplate_ != null;
    }

    @Override // com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormatOrBuilder
    public com.google.crypto.tink.proto.KeyTemplate getDekTemplate() {
        com.google.crypto.tink.proto.KeyTemplate keyTemplate = this.dekTemplate_;
        return keyTemplate == null ? com.google.crypto.tink.proto.KeyTemplate.getDefaultInstance() : keyTemplate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDekTemplate(com.google.crypto.tink.proto.KeyTemplate value) {
        value.getClass();
        this.dekTemplate_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeDekTemplate(com.google.crypto.tink.proto.KeyTemplate value) {
        value.getClass();
        com.google.crypto.tink.proto.KeyTemplate keyTemplate = this.dekTemplate_;
        if (keyTemplate != null && keyTemplate != com.google.crypto.tink.proto.KeyTemplate.getDefaultInstance()) {
            this.dekTemplate_ = com.google.crypto.tink.proto.KeyTemplate.newBuilder(this.dekTemplate_).mergeFrom((com.google.crypto.tink.proto.KeyTemplate.Builder) value).buildPartial();
        } else {
            this.dekTemplate_ = value;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDekTemplate() {
        this.dekTemplate_ = null;
    }

    public static com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat parseFrom(java.nio.ByteBuffer data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat parseFrom(java.nio.ByteBuffer data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat parseFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat parseFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat parseFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat parseFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat) parseDelimitedFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat parseDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat) parseDelimitedFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat.Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat.Builder newBuilder(com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat prototype) {
        return DEFAULT_INSTANCE.createBuilder(prototype);
    }

    public static final class Builder extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder<com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat, com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat.Builder> implements com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormatOrBuilder {
        /* synthetic */ Builder(com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat.AnonymousClass1 x0) {
            this();
        }

        private Builder() {
            super(com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat.DEFAULT_INSTANCE);
        }

        @Override // com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormatOrBuilder
        public java.lang.String getKekUri() {
            return ((com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat) this.instance).getKekUri();
        }

        @Override // com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormatOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ByteString getKekUriBytes() {
            return ((com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat) this.instance).getKekUriBytes();
        }

        public com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat.Builder setKekUri(java.lang.String value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat) this.instance).setKekUri(value);
            return this;
        }

        public com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat.Builder clearKekUri() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat) this.instance).clearKekUri();
            return this;
        }

        public com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat.Builder setKekUriBytes(com.google.crypto.tink.shaded.protobuf.ByteString value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat) this.instance).setKekUriBytes(value);
            return this;
        }

        @Override // com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormatOrBuilder
        public boolean hasDekTemplate() {
            return ((com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat) this.instance).hasDekTemplate();
        }

        @Override // com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormatOrBuilder
        public com.google.crypto.tink.proto.KeyTemplate getDekTemplate() {
            return ((com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat) this.instance).getDekTemplate();
        }

        public com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat.Builder setDekTemplate(com.google.crypto.tink.proto.KeyTemplate value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat) this.instance).setDekTemplate(value);
            return this;
        }

        public com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat.Builder setDekTemplate(com.google.crypto.tink.proto.KeyTemplate.Builder builderForValue) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat) this.instance).setDekTemplate(builderForValue.build());
            return this;
        }

        public com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat.Builder mergeDekTemplate(com.google.crypto.tink.proto.KeyTemplate value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat) this.instance).mergeDekTemplate(value);
            return this;
        }

        public com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat.Builder clearDekTemplate() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat) this.instance).clearDekTemplate();
            return this;
        }
    }

    /* renamed from: com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat$1, reason: invalid class name */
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
        com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat.AnonymousClass1 anonymousClass1 = null;
        switch (com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat.AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
            case 1:
                return new com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat();
            case 2:
                return new com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat.Builder(anonymousClass1);
            case 3:
                java.lang.Object[] objects = {"kekUri_", "dekTemplate_"};
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\t", objects);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat> parser = PARSER;
                if (parser == null) {
                    synchronized (com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat.class) {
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
        com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat defaultInstance = new com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat();
        DEFAULT_INSTANCE = defaultInstance;
        com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.registerDefaultInstance(com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat.class, defaultInstance);
    }

    public static com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
