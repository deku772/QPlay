package com.google.crypto.tink.proto;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class KeysetInfo extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<com.google.crypto.tink.proto.KeysetInfo, com.google.crypto.tink.proto.KeysetInfo.Builder> implements com.google.crypto.tink.proto.KeysetInfoOrBuilder {
    private static final com.google.crypto.tink.proto.KeysetInfo DEFAULT_INSTANCE;
    public static final int KEY_INFO_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.KeysetInfo> PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<com.google.crypto.tink.proto.KeysetInfo.KeyInfo> keyInfo_ = emptyProtobufList();
    private int primaryKeyId_;

    public interface KeyInfoOrBuilder extends com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder {
        int getKeyId();

        com.google.crypto.tink.proto.OutputPrefixType getOutputPrefixType();

        int getOutputPrefixTypeValue();

        com.google.crypto.tink.proto.KeyStatusType getStatus();

        int getStatusValue();

        java.lang.String getTypeUrl();

        com.google.crypto.tink.shaded.protobuf.ByteString getTypeUrlBytes();
    }

    private KeysetInfo() {
    }

    public static final class KeyInfo extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<com.google.crypto.tink.proto.KeysetInfo.KeyInfo, com.google.crypto.tink.proto.KeysetInfo.KeyInfo.Builder> implements com.google.crypto.tink.proto.KeysetInfo.KeyInfoOrBuilder {
        private static final com.google.crypto.tink.proto.KeysetInfo.KeyInfo DEFAULT_INSTANCE;
        public static final int KEY_ID_FIELD_NUMBER = 3;
        public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
        private static volatile com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.KeysetInfo.KeyInfo> PARSER = null;
        public static final int STATUS_FIELD_NUMBER = 2;
        public static final int TYPE_URL_FIELD_NUMBER = 1;
        private int keyId_;
        private int outputPrefixType_;
        private int status_;
        private java.lang.String typeUrl_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;

        private KeyInfo() {
        }

        @Override // com.google.crypto.tink.proto.KeysetInfo.KeyInfoOrBuilder
        public java.lang.String getTypeUrl() {
            return this.typeUrl_;
        }

        @Override // com.google.crypto.tink.proto.KeysetInfo.KeyInfoOrBuilder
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

        @Override // com.google.crypto.tink.proto.KeysetInfo.KeyInfoOrBuilder
        public int getStatusValue() {
            return this.status_;
        }

        @Override // com.google.crypto.tink.proto.KeysetInfo.KeyInfoOrBuilder
        public com.google.crypto.tink.proto.KeyStatusType getStatus() {
            com.google.crypto.tink.proto.KeyStatusType result = com.google.crypto.tink.proto.KeyStatusType.forNumber(this.status_);
            return result == null ? com.google.crypto.tink.proto.KeyStatusType.UNRECOGNIZED : result;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStatusValue(int value) {
            this.status_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStatus(com.google.crypto.tink.proto.KeyStatusType value) {
            this.status_ = value.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStatus() {
            this.status_ = 0;
        }

        @Override // com.google.crypto.tink.proto.KeysetInfo.KeyInfoOrBuilder
        public int getKeyId() {
            return this.keyId_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setKeyId(int value) {
            this.keyId_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearKeyId() {
            this.keyId_ = 0;
        }

        @Override // com.google.crypto.tink.proto.KeysetInfo.KeyInfoOrBuilder
        public int getOutputPrefixTypeValue() {
            return this.outputPrefixType_;
        }

        @Override // com.google.crypto.tink.proto.KeysetInfo.KeyInfoOrBuilder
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

        public static com.google.crypto.tink.proto.KeysetInfo.KeyInfo parseFrom(java.nio.ByteBuffer data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return (com.google.crypto.tink.proto.KeysetInfo.KeyInfo) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
        }

        public static com.google.crypto.tink.proto.KeysetInfo.KeyInfo parseFrom(java.nio.ByteBuffer data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return (com.google.crypto.tink.proto.KeysetInfo.KeyInfo) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static com.google.crypto.tink.proto.KeysetInfo.KeyInfo parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return (com.google.crypto.tink.proto.KeysetInfo.KeyInfo) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
        }

        public static com.google.crypto.tink.proto.KeysetInfo.KeyInfo parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return (com.google.crypto.tink.proto.KeysetInfo.KeyInfo) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static com.google.crypto.tink.proto.KeysetInfo.KeyInfo parseFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return (com.google.crypto.tink.proto.KeysetInfo.KeyInfo) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
        }

        public static com.google.crypto.tink.proto.KeysetInfo.KeyInfo parseFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return (com.google.crypto.tink.proto.KeysetInfo.KeyInfo) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static com.google.crypto.tink.proto.KeysetInfo.KeyInfo parseFrom(java.io.InputStream input) throws java.io.IOException {
            return (com.google.crypto.tink.proto.KeysetInfo.KeyInfo) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
        }

        public static com.google.crypto.tink.proto.KeysetInfo.KeyInfo parseFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return (com.google.crypto.tink.proto.KeysetInfo.KeyInfo) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static com.google.crypto.tink.proto.KeysetInfo.KeyInfo parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
            return (com.google.crypto.tink.proto.KeysetInfo.KeyInfo) parseDelimitedFrom(DEFAULT_INSTANCE, input);
        }

        public static com.google.crypto.tink.proto.KeysetInfo.KeyInfo parseDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return (com.google.crypto.tink.proto.KeysetInfo.KeyInfo) parseDelimitedFrom(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static com.google.crypto.tink.proto.KeysetInfo.KeyInfo parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
            return (com.google.crypto.tink.proto.KeysetInfo.KeyInfo) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
        }

        public static com.google.crypto.tink.proto.KeysetInfo.KeyInfo parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return (com.google.crypto.tink.proto.KeysetInfo.KeyInfo) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static com.google.crypto.tink.proto.KeysetInfo.KeyInfo.Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static com.google.crypto.tink.proto.KeysetInfo.KeyInfo.Builder newBuilder(com.google.crypto.tink.proto.KeysetInfo.KeyInfo prototype) {
            return DEFAULT_INSTANCE.createBuilder(prototype);
        }

        public static final class Builder extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder<com.google.crypto.tink.proto.KeysetInfo.KeyInfo, com.google.crypto.tink.proto.KeysetInfo.KeyInfo.Builder> implements com.google.crypto.tink.proto.KeysetInfo.KeyInfoOrBuilder {
            /* synthetic */ Builder(com.google.crypto.tink.proto.KeysetInfo.AnonymousClass1 x0) {
                this();
            }

            private Builder() {
                super(com.google.crypto.tink.proto.KeysetInfo.KeyInfo.DEFAULT_INSTANCE);
            }

            @Override // com.google.crypto.tink.proto.KeysetInfo.KeyInfoOrBuilder
            public java.lang.String getTypeUrl() {
                return ((com.google.crypto.tink.proto.KeysetInfo.KeyInfo) this.instance).getTypeUrl();
            }

            @Override // com.google.crypto.tink.proto.KeysetInfo.KeyInfoOrBuilder
            public com.google.crypto.tink.shaded.protobuf.ByteString getTypeUrlBytes() {
                return ((com.google.crypto.tink.proto.KeysetInfo.KeyInfo) this.instance).getTypeUrlBytes();
            }

            public com.google.crypto.tink.proto.KeysetInfo.KeyInfo.Builder setTypeUrl(java.lang.String value) {
                copyOnWrite();
                ((com.google.crypto.tink.proto.KeysetInfo.KeyInfo) this.instance).setTypeUrl(value);
                return this;
            }

            public com.google.crypto.tink.proto.KeysetInfo.KeyInfo.Builder clearTypeUrl() {
                copyOnWrite();
                ((com.google.crypto.tink.proto.KeysetInfo.KeyInfo) this.instance).clearTypeUrl();
                return this;
            }

            public com.google.crypto.tink.proto.KeysetInfo.KeyInfo.Builder setTypeUrlBytes(com.google.crypto.tink.shaded.protobuf.ByteString value) {
                copyOnWrite();
                ((com.google.crypto.tink.proto.KeysetInfo.KeyInfo) this.instance).setTypeUrlBytes(value);
                return this;
            }

            @Override // com.google.crypto.tink.proto.KeysetInfo.KeyInfoOrBuilder
            public int getStatusValue() {
                return ((com.google.crypto.tink.proto.KeysetInfo.KeyInfo) this.instance).getStatusValue();
            }

            public com.google.crypto.tink.proto.KeysetInfo.KeyInfo.Builder setStatusValue(int value) {
                copyOnWrite();
                ((com.google.crypto.tink.proto.KeysetInfo.KeyInfo) this.instance).setStatusValue(value);
                return this;
            }

            @Override // com.google.crypto.tink.proto.KeysetInfo.KeyInfoOrBuilder
            public com.google.crypto.tink.proto.KeyStatusType getStatus() {
                return ((com.google.crypto.tink.proto.KeysetInfo.KeyInfo) this.instance).getStatus();
            }

            public com.google.crypto.tink.proto.KeysetInfo.KeyInfo.Builder setStatus(com.google.crypto.tink.proto.KeyStatusType value) {
                copyOnWrite();
                ((com.google.crypto.tink.proto.KeysetInfo.KeyInfo) this.instance).setStatus(value);
                return this;
            }

            public com.google.crypto.tink.proto.KeysetInfo.KeyInfo.Builder clearStatus() {
                copyOnWrite();
                ((com.google.crypto.tink.proto.KeysetInfo.KeyInfo) this.instance).clearStatus();
                return this;
            }

            @Override // com.google.crypto.tink.proto.KeysetInfo.KeyInfoOrBuilder
            public int getKeyId() {
                return ((com.google.crypto.tink.proto.KeysetInfo.KeyInfo) this.instance).getKeyId();
            }

            public com.google.crypto.tink.proto.KeysetInfo.KeyInfo.Builder setKeyId(int value) {
                copyOnWrite();
                ((com.google.crypto.tink.proto.KeysetInfo.KeyInfo) this.instance).setKeyId(value);
                return this;
            }

            public com.google.crypto.tink.proto.KeysetInfo.KeyInfo.Builder clearKeyId() {
                copyOnWrite();
                ((com.google.crypto.tink.proto.KeysetInfo.KeyInfo) this.instance).clearKeyId();
                return this;
            }

            @Override // com.google.crypto.tink.proto.KeysetInfo.KeyInfoOrBuilder
            public int getOutputPrefixTypeValue() {
                return ((com.google.crypto.tink.proto.KeysetInfo.KeyInfo) this.instance).getOutputPrefixTypeValue();
            }

            public com.google.crypto.tink.proto.KeysetInfo.KeyInfo.Builder setOutputPrefixTypeValue(int value) {
                copyOnWrite();
                ((com.google.crypto.tink.proto.KeysetInfo.KeyInfo) this.instance).setOutputPrefixTypeValue(value);
                return this;
            }

            @Override // com.google.crypto.tink.proto.KeysetInfo.KeyInfoOrBuilder
            public com.google.crypto.tink.proto.OutputPrefixType getOutputPrefixType() {
                return ((com.google.crypto.tink.proto.KeysetInfo.KeyInfo) this.instance).getOutputPrefixType();
            }

            public com.google.crypto.tink.proto.KeysetInfo.KeyInfo.Builder setOutputPrefixType(com.google.crypto.tink.proto.OutputPrefixType value) {
                copyOnWrite();
                ((com.google.crypto.tink.proto.KeysetInfo.KeyInfo) this.instance).setOutputPrefixType(value);
                return this;
            }

            public com.google.crypto.tink.proto.KeysetInfo.KeyInfo.Builder clearOutputPrefixType() {
                copyOnWrite();
                ((com.google.crypto.tink.proto.KeysetInfo.KeyInfo) this.instance).clearOutputPrefixType();
                return this;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite
        protected final java.lang.Object dynamicMethod(com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.MethodToInvoke method, java.lang.Object arg0, java.lang.Object arg1) {
            com.google.crypto.tink.proto.KeysetInfo.AnonymousClass1 anonymousClass1 = null;
            switch (com.google.crypto.tink.proto.KeysetInfo.AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new com.google.crypto.tink.proto.KeysetInfo.KeyInfo();
                case 2:
                    return new com.google.crypto.tink.proto.KeysetInfo.KeyInfo.Builder(anonymousClass1);
                case 3:
                    java.lang.Object[] objects = {"typeUrl_", "status_", "keyId_", "outputPrefixType_"};
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", objects);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.KeysetInfo.KeyInfo> parser = PARSER;
                    if (parser == null) {
                        synchronized (com.google.crypto.tink.proto.KeysetInfo.KeyInfo.class) {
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
            com.google.crypto.tink.proto.KeysetInfo.KeyInfo defaultInstance = new com.google.crypto.tink.proto.KeysetInfo.KeyInfo();
            DEFAULT_INSTANCE = defaultInstance;
            com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.registerDefaultInstance(com.google.crypto.tink.proto.KeysetInfo.KeyInfo.class, defaultInstance);
        }

        public static com.google.crypto.tink.proto.KeysetInfo.KeyInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.KeysetInfo.KeyInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* renamed from: com.google.crypto.tink.proto.KeysetInfo$KeyInfo$1, reason: invalid class name */
        class AnonymousClass1 extends com.google.crypto.tink.shaded.protobuf.AbstractParser<com.google.crypto.tink.proto.KeysetInfo.KeyInfo> {
            AnonymousClass1() {
            }

            @Override // com.google.crypto.tink.shaded.protobuf.Parser
            public com.google.crypto.tink.proto.KeysetInfo.KeyInfo parsePartialFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return new com.google.crypto.tink.proto.KeysetInfo.KeyInfo(input, extensionRegistry, null);
            }
        }
    }

    /* renamed from: com.google.crypto.tink.proto.KeysetInfo$1, reason: invalid class name */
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

    @Override // com.google.crypto.tink.proto.KeysetInfoOrBuilder
    public int getPrimaryKeyId() {
        return this.primaryKeyId_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPrimaryKeyId(int value) {
        this.primaryKeyId_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPrimaryKeyId() {
        this.primaryKeyId_ = 0;
    }

    @Override // com.google.crypto.tink.proto.KeysetInfoOrBuilder
    public java.util.List<com.google.crypto.tink.proto.KeysetInfo.KeyInfo> getKeyInfoList() {
        return this.keyInfo_;
    }

    public java.util.List<? extends com.google.crypto.tink.proto.KeysetInfo.KeyInfoOrBuilder> getKeyInfoOrBuilderList() {
        return this.keyInfo_;
    }

    @Override // com.google.crypto.tink.proto.KeysetInfoOrBuilder
    public int getKeyInfoCount() {
        return this.keyInfo_.size();
    }

    @Override // com.google.crypto.tink.proto.KeysetInfoOrBuilder
    public com.google.crypto.tink.proto.KeysetInfo.KeyInfo getKeyInfo(int index) {
        return this.keyInfo_.get(index);
    }

    public com.google.crypto.tink.proto.KeysetInfo.KeyInfoOrBuilder getKeyInfoOrBuilder(int index) {
        return this.keyInfo_.get(index);
    }

    private void ensureKeyInfoIsMutable() {
        com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<com.google.crypto.tink.proto.KeysetInfo.KeyInfo> tmp = this.keyInfo_;
        if (!tmp.isModifiable()) {
            this.keyInfo_ = com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.mutableCopy(tmp);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKeyInfo(int index, com.google.crypto.tink.proto.KeysetInfo.KeyInfo value) {
        value.getClass();
        ensureKeyInfoIsMutable();
        this.keyInfo_.set(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addKeyInfo(com.google.crypto.tink.proto.KeysetInfo.KeyInfo value) {
        value.getClass();
        ensureKeyInfoIsMutable();
        this.keyInfo_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addKeyInfo(int index, com.google.crypto.tink.proto.KeysetInfo.KeyInfo value) {
        value.getClass();
        ensureKeyInfoIsMutable();
        this.keyInfo_.add(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllKeyInfo(java.lang.Iterable<? extends com.google.crypto.tink.proto.KeysetInfo.KeyInfo> values) {
        ensureKeyInfoIsMutable();
        com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.addAll((java.lang.Iterable) values, (java.util.List) this.keyInfo_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearKeyInfo() {
        this.keyInfo_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeKeyInfo(int index) {
        ensureKeyInfoIsMutable();
        this.keyInfo_.remove(index);
    }

    public static com.google.crypto.tink.proto.KeysetInfo parseFrom(java.nio.ByteBuffer data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.KeysetInfo) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.KeysetInfo parseFrom(java.nio.ByteBuffer data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.KeysetInfo) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.KeysetInfo parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.KeysetInfo) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.KeysetInfo parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.KeysetInfo) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.KeysetInfo parseFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.KeysetInfo) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.KeysetInfo parseFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.KeysetInfo) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.KeysetInfo parseFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.KeysetInfo) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.KeysetInfo parseFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.KeysetInfo) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.KeysetInfo parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.KeysetInfo) parseDelimitedFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.KeysetInfo parseDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.KeysetInfo) parseDelimitedFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.KeysetInfo parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.KeysetInfo) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.KeysetInfo parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.KeysetInfo) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.KeysetInfo.Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static com.google.crypto.tink.proto.KeysetInfo.Builder newBuilder(com.google.crypto.tink.proto.KeysetInfo prototype) {
        return DEFAULT_INSTANCE.createBuilder(prototype);
    }

    public static final class Builder extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder<com.google.crypto.tink.proto.KeysetInfo, com.google.crypto.tink.proto.KeysetInfo.Builder> implements com.google.crypto.tink.proto.KeysetInfoOrBuilder {
        /* synthetic */ Builder(com.google.crypto.tink.proto.KeysetInfo.AnonymousClass1 x0) {
            this();
        }

        private Builder() {
            super(com.google.crypto.tink.proto.KeysetInfo.DEFAULT_INSTANCE);
        }

        @Override // com.google.crypto.tink.proto.KeysetInfoOrBuilder
        public int getPrimaryKeyId() {
            return ((com.google.crypto.tink.proto.KeysetInfo) this.instance).getPrimaryKeyId();
        }

        public com.google.crypto.tink.proto.KeysetInfo.Builder setPrimaryKeyId(int value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeysetInfo) this.instance).setPrimaryKeyId(value);
            return this;
        }

        public com.google.crypto.tink.proto.KeysetInfo.Builder clearPrimaryKeyId() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeysetInfo) this.instance).clearPrimaryKeyId();
            return this;
        }

        @Override // com.google.crypto.tink.proto.KeysetInfoOrBuilder
        public java.util.List<com.google.crypto.tink.proto.KeysetInfo.KeyInfo> getKeyInfoList() {
            return java.util.Collections.unmodifiableList(((com.google.crypto.tink.proto.KeysetInfo) this.instance).getKeyInfoList());
        }

        @Override // com.google.crypto.tink.proto.KeysetInfoOrBuilder
        public int getKeyInfoCount() {
            return ((com.google.crypto.tink.proto.KeysetInfo) this.instance).getKeyInfoCount();
        }

        @Override // com.google.crypto.tink.proto.KeysetInfoOrBuilder
        public com.google.crypto.tink.proto.KeysetInfo.KeyInfo getKeyInfo(int index) {
            return ((com.google.crypto.tink.proto.KeysetInfo) this.instance).getKeyInfo(index);
        }

        public com.google.crypto.tink.proto.KeysetInfo.Builder setKeyInfo(int index, com.google.crypto.tink.proto.KeysetInfo.KeyInfo value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeysetInfo) this.instance).setKeyInfo(index, value);
            return this;
        }

        public com.google.crypto.tink.proto.KeysetInfo.Builder setKeyInfo(int index, com.google.crypto.tink.proto.KeysetInfo.KeyInfo.Builder builderForValue) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeysetInfo) this.instance).setKeyInfo(index, builderForValue.build());
            return this;
        }

        public com.google.crypto.tink.proto.KeysetInfo.Builder addKeyInfo(com.google.crypto.tink.proto.KeysetInfo.KeyInfo value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeysetInfo) this.instance).addKeyInfo(value);
            return this;
        }

        public com.google.crypto.tink.proto.KeysetInfo.Builder addKeyInfo(int index, com.google.crypto.tink.proto.KeysetInfo.KeyInfo value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeysetInfo) this.instance).addKeyInfo(index, value);
            return this;
        }

        public com.google.crypto.tink.proto.KeysetInfo.Builder addKeyInfo(com.google.crypto.tink.proto.KeysetInfo.KeyInfo.Builder builderForValue) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeysetInfo) this.instance).addKeyInfo(builderForValue.build());
            return this;
        }

        public com.google.crypto.tink.proto.KeysetInfo.Builder addKeyInfo(int index, com.google.crypto.tink.proto.KeysetInfo.KeyInfo.Builder builderForValue) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeysetInfo) this.instance).addKeyInfo(index, builderForValue.build());
            return this;
        }

        public com.google.crypto.tink.proto.KeysetInfo.Builder addAllKeyInfo(java.lang.Iterable<? extends com.google.crypto.tink.proto.KeysetInfo.KeyInfo> values) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeysetInfo) this.instance).addAllKeyInfo(values);
            return this;
        }

        public com.google.crypto.tink.proto.KeysetInfo.Builder clearKeyInfo() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeysetInfo) this.instance).clearKeyInfo();
            return this;
        }

        public com.google.crypto.tink.proto.KeysetInfo.Builder removeKeyInfo(int index) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeysetInfo) this.instance).removeKeyInfo(index);
            return this;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite
    protected final java.lang.Object dynamicMethod(com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.MethodToInvoke method, java.lang.Object arg0, java.lang.Object arg1) {
        com.google.crypto.tink.proto.KeysetInfo.AnonymousClass1 anonymousClass1 = null;
        switch (com.google.crypto.tink.proto.KeysetInfo.AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
            case 1:
                return new com.google.crypto.tink.proto.KeysetInfo();
            case 2:
                return new com.google.crypto.tink.proto.KeysetInfo.Builder(anonymousClass1);
            case 3:
                java.lang.Object[] objects = {"primaryKeyId_", "keyInfo_", com.google.crypto.tink.proto.KeysetInfo.KeyInfo.class};
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", objects);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.KeysetInfo> parser = PARSER;
                if (parser == null) {
                    synchronized (com.google.crypto.tink.proto.KeysetInfo.class) {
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
        com.google.crypto.tink.proto.KeysetInfo defaultInstance = new com.google.crypto.tink.proto.KeysetInfo();
        DEFAULT_INSTANCE = defaultInstance;
        com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.registerDefaultInstance(com.google.crypto.tink.proto.KeysetInfo.class, defaultInstance);
    }

    public static com.google.crypto.tink.proto.KeysetInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.KeysetInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
