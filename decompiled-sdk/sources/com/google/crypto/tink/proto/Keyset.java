package com.google.crypto.tink.proto;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Keyset extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<com.google.crypto.tink.proto.Keyset, com.google.crypto.tink.proto.Keyset.Builder> implements com.google.crypto.tink.proto.KeysetOrBuilder {
    private static final com.google.crypto.tink.proto.Keyset DEFAULT_INSTANCE;
    public static final int KEY_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.Keyset> PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<com.google.crypto.tink.proto.Keyset.Key> key_ = emptyProtobufList();
    private int primaryKeyId_;

    public interface KeyOrBuilder extends com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder {
        com.google.crypto.tink.proto.KeyData getKeyData();

        int getKeyId();

        com.google.crypto.tink.proto.OutputPrefixType getOutputPrefixType();

        int getOutputPrefixTypeValue();

        com.google.crypto.tink.proto.KeyStatusType getStatus();

        int getStatusValue();

        boolean hasKeyData();
    }

    private Keyset() {
    }

    public static final class Key extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<com.google.crypto.tink.proto.Keyset.Key, com.google.crypto.tink.proto.Keyset.Key.Builder> implements com.google.crypto.tink.proto.Keyset.KeyOrBuilder {
        private static final com.google.crypto.tink.proto.Keyset.Key DEFAULT_INSTANCE;
        public static final int KEY_DATA_FIELD_NUMBER = 1;
        public static final int KEY_ID_FIELD_NUMBER = 3;
        public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
        private static volatile com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.Keyset.Key> PARSER = null;
        public static final int STATUS_FIELD_NUMBER = 2;
        private com.google.crypto.tink.proto.KeyData keyData_;
        private int keyId_;
        private int outputPrefixType_;
        private int status_;

        private Key() {
        }

        @Override // com.google.crypto.tink.proto.Keyset.KeyOrBuilder
        public boolean hasKeyData() {
            return this.keyData_ != null;
        }

        @Override // com.google.crypto.tink.proto.Keyset.KeyOrBuilder
        public com.google.crypto.tink.proto.KeyData getKeyData() {
            com.google.crypto.tink.proto.KeyData keyData = this.keyData_;
            return keyData == null ? com.google.crypto.tink.proto.KeyData.getDefaultInstance() : keyData;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setKeyData(com.google.crypto.tink.proto.KeyData value) {
            value.getClass();
            this.keyData_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeKeyData(com.google.crypto.tink.proto.KeyData value) {
            value.getClass();
            com.google.crypto.tink.proto.KeyData keyData = this.keyData_;
            if (keyData != null && keyData != com.google.crypto.tink.proto.KeyData.getDefaultInstance()) {
                this.keyData_ = com.google.crypto.tink.proto.KeyData.newBuilder(this.keyData_).mergeFrom((com.google.crypto.tink.proto.KeyData.Builder) value).buildPartial();
            } else {
                this.keyData_ = value;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearKeyData() {
            this.keyData_ = null;
        }

        @Override // com.google.crypto.tink.proto.Keyset.KeyOrBuilder
        public int getStatusValue() {
            return this.status_;
        }

        @Override // com.google.crypto.tink.proto.Keyset.KeyOrBuilder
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

        @Override // com.google.crypto.tink.proto.Keyset.KeyOrBuilder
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

        @Override // com.google.crypto.tink.proto.Keyset.KeyOrBuilder
        public int getOutputPrefixTypeValue() {
            return this.outputPrefixType_;
        }

        @Override // com.google.crypto.tink.proto.Keyset.KeyOrBuilder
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

        public static com.google.crypto.tink.proto.Keyset.Key parseFrom(java.nio.ByteBuffer data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return (com.google.crypto.tink.proto.Keyset.Key) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
        }

        public static com.google.crypto.tink.proto.Keyset.Key parseFrom(java.nio.ByteBuffer data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return (com.google.crypto.tink.proto.Keyset.Key) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static com.google.crypto.tink.proto.Keyset.Key parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return (com.google.crypto.tink.proto.Keyset.Key) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
        }

        public static com.google.crypto.tink.proto.Keyset.Key parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return (com.google.crypto.tink.proto.Keyset.Key) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static com.google.crypto.tink.proto.Keyset.Key parseFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return (com.google.crypto.tink.proto.Keyset.Key) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
        }

        public static com.google.crypto.tink.proto.Keyset.Key parseFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            return (com.google.crypto.tink.proto.Keyset.Key) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static com.google.crypto.tink.proto.Keyset.Key parseFrom(java.io.InputStream input) throws java.io.IOException {
            return (com.google.crypto.tink.proto.Keyset.Key) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
        }

        public static com.google.crypto.tink.proto.Keyset.Key parseFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return (com.google.crypto.tink.proto.Keyset.Key) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static com.google.crypto.tink.proto.Keyset.Key parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
            return (com.google.crypto.tink.proto.Keyset.Key) parseDelimitedFrom(DEFAULT_INSTANCE, input);
        }

        public static com.google.crypto.tink.proto.Keyset.Key parseDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return (com.google.crypto.tink.proto.Keyset.Key) parseDelimitedFrom(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static com.google.crypto.tink.proto.Keyset.Key parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
            return (com.google.crypto.tink.proto.Keyset.Key) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
        }

        public static com.google.crypto.tink.proto.Keyset.Key parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return (com.google.crypto.tink.proto.Keyset.Key) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static com.google.crypto.tink.proto.Keyset.Key.Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static com.google.crypto.tink.proto.Keyset.Key.Builder newBuilder(com.google.crypto.tink.proto.Keyset.Key prototype) {
            return DEFAULT_INSTANCE.createBuilder(prototype);
        }

        public static final class Builder extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder<com.google.crypto.tink.proto.Keyset.Key, com.google.crypto.tink.proto.Keyset.Key.Builder> implements com.google.crypto.tink.proto.Keyset.KeyOrBuilder {
            /* synthetic */ Builder(com.google.crypto.tink.proto.Keyset.AnonymousClass1 x0) {
                this();
            }

            private Builder() {
                super(com.google.crypto.tink.proto.Keyset.Key.DEFAULT_INSTANCE);
            }

            @Override // com.google.crypto.tink.proto.Keyset.KeyOrBuilder
            public boolean hasKeyData() {
                return ((com.google.crypto.tink.proto.Keyset.Key) this.instance).hasKeyData();
            }

            @Override // com.google.crypto.tink.proto.Keyset.KeyOrBuilder
            public com.google.crypto.tink.proto.KeyData getKeyData() {
                return ((com.google.crypto.tink.proto.Keyset.Key) this.instance).getKeyData();
            }

            public com.google.crypto.tink.proto.Keyset.Key.Builder setKeyData(com.google.crypto.tink.proto.KeyData value) {
                copyOnWrite();
                ((com.google.crypto.tink.proto.Keyset.Key) this.instance).setKeyData(value);
                return this;
            }

            public com.google.crypto.tink.proto.Keyset.Key.Builder setKeyData(com.google.crypto.tink.proto.KeyData.Builder builderForValue) {
                copyOnWrite();
                ((com.google.crypto.tink.proto.Keyset.Key) this.instance).setKeyData(builderForValue.build());
                return this;
            }

            public com.google.crypto.tink.proto.Keyset.Key.Builder mergeKeyData(com.google.crypto.tink.proto.KeyData value) {
                copyOnWrite();
                ((com.google.crypto.tink.proto.Keyset.Key) this.instance).mergeKeyData(value);
                return this;
            }

            public com.google.crypto.tink.proto.Keyset.Key.Builder clearKeyData() {
                copyOnWrite();
                ((com.google.crypto.tink.proto.Keyset.Key) this.instance).clearKeyData();
                return this;
            }

            @Override // com.google.crypto.tink.proto.Keyset.KeyOrBuilder
            public int getStatusValue() {
                return ((com.google.crypto.tink.proto.Keyset.Key) this.instance).getStatusValue();
            }

            public com.google.crypto.tink.proto.Keyset.Key.Builder setStatusValue(int value) {
                copyOnWrite();
                ((com.google.crypto.tink.proto.Keyset.Key) this.instance).setStatusValue(value);
                return this;
            }

            @Override // com.google.crypto.tink.proto.Keyset.KeyOrBuilder
            public com.google.crypto.tink.proto.KeyStatusType getStatus() {
                return ((com.google.crypto.tink.proto.Keyset.Key) this.instance).getStatus();
            }

            public com.google.crypto.tink.proto.Keyset.Key.Builder setStatus(com.google.crypto.tink.proto.KeyStatusType value) {
                copyOnWrite();
                ((com.google.crypto.tink.proto.Keyset.Key) this.instance).setStatus(value);
                return this;
            }

            public com.google.crypto.tink.proto.Keyset.Key.Builder clearStatus() {
                copyOnWrite();
                ((com.google.crypto.tink.proto.Keyset.Key) this.instance).clearStatus();
                return this;
            }

            @Override // com.google.crypto.tink.proto.Keyset.KeyOrBuilder
            public int getKeyId() {
                return ((com.google.crypto.tink.proto.Keyset.Key) this.instance).getKeyId();
            }

            public com.google.crypto.tink.proto.Keyset.Key.Builder setKeyId(int value) {
                copyOnWrite();
                ((com.google.crypto.tink.proto.Keyset.Key) this.instance).setKeyId(value);
                return this;
            }

            public com.google.crypto.tink.proto.Keyset.Key.Builder clearKeyId() {
                copyOnWrite();
                ((com.google.crypto.tink.proto.Keyset.Key) this.instance).clearKeyId();
                return this;
            }

            @Override // com.google.crypto.tink.proto.Keyset.KeyOrBuilder
            public int getOutputPrefixTypeValue() {
                return ((com.google.crypto.tink.proto.Keyset.Key) this.instance).getOutputPrefixTypeValue();
            }

            public com.google.crypto.tink.proto.Keyset.Key.Builder setOutputPrefixTypeValue(int value) {
                copyOnWrite();
                ((com.google.crypto.tink.proto.Keyset.Key) this.instance).setOutputPrefixTypeValue(value);
                return this;
            }

            @Override // com.google.crypto.tink.proto.Keyset.KeyOrBuilder
            public com.google.crypto.tink.proto.OutputPrefixType getOutputPrefixType() {
                return ((com.google.crypto.tink.proto.Keyset.Key) this.instance).getOutputPrefixType();
            }

            public com.google.crypto.tink.proto.Keyset.Key.Builder setOutputPrefixType(com.google.crypto.tink.proto.OutputPrefixType value) {
                copyOnWrite();
                ((com.google.crypto.tink.proto.Keyset.Key) this.instance).setOutputPrefixType(value);
                return this;
            }

            public com.google.crypto.tink.proto.Keyset.Key.Builder clearOutputPrefixType() {
                copyOnWrite();
                ((com.google.crypto.tink.proto.Keyset.Key) this.instance).clearOutputPrefixType();
                return this;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite
        protected final java.lang.Object dynamicMethod(com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.MethodToInvoke method, java.lang.Object arg0, java.lang.Object arg1) {
            com.google.crypto.tink.proto.Keyset.AnonymousClass1 anonymousClass1 = null;
            switch (com.google.crypto.tink.proto.Keyset.AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new com.google.crypto.tink.proto.Keyset.Key();
                case 2:
                    return new com.google.crypto.tink.proto.Keyset.Key.Builder(anonymousClass1);
                case 3:
                    java.lang.Object[] objects = {"keyData_", "status_", "keyId_", "outputPrefixType_"};
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002\f\u0003\u000b\u0004\f", objects);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.Keyset.Key> parser = PARSER;
                    if (parser == null) {
                        synchronized (com.google.crypto.tink.proto.Keyset.Key.class) {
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
            com.google.crypto.tink.proto.Keyset.Key defaultInstance = new com.google.crypto.tink.proto.Keyset.Key();
            DEFAULT_INSTANCE = defaultInstance;
            com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.registerDefaultInstance(com.google.crypto.tink.proto.Keyset.Key.class, defaultInstance);
        }

        public static com.google.crypto.tink.proto.Keyset.Key getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.Keyset.Key> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* renamed from: com.google.crypto.tink.proto.Keyset$Key$1, reason: invalid class name */
        class AnonymousClass1 extends com.google.crypto.tink.shaded.protobuf.AbstractParser<com.google.crypto.tink.proto.Keyset.Key> {
            AnonymousClass1() {
            }

            @Override // com.google.crypto.tink.shaded.protobuf.Parser
            public com.google.crypto.tink.proto.Keyset.Key parsePartialFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
                return new com.google.crypto.tink.proto.Keyset.Key(input, extensionRegistry, null);
            }
        }
    }

    /* renamed from: com.google.crypto.tink.proto.Keyset$1, reason: invalid class name */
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

    @Override // com.google.crypto.tink.proto.KeysetOrBuilder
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

    @Override // com.google.crypto.tink.proto.KeysetOrBuilder
    public java.util.List<com.google.crypto.tink.proto.Keyset.Key> getKeyList() {
        return this.key_;
    }

    public java.util.List<? extends com.google.crypto.tink.proto.Keyset.KeyOrBuilder> getKeyOrBuilderList() {
        return this.key_;
    }

    @Override // com.google.crypto.tink.proto.KeysetOrBuilder
    public int getKeyCount() {
        return this.key_.size();
    }

    @Override // com.google.crypto.tink.proto.KeysetOrBuilder
    public com.google.crypto.tink.proto.Keyset.Key getKey(int index) {
        return this.key_.get(index);
    }

    public com.google.crypto.tink.proto.Keyset.KeyOrBuilder getKeyOrBuilder(int index) {
        return this.key_.get(index);
    }

    private void ensureKeyIsMutable() {
        com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<com.google.crypto.tink.proto.Keyset.Key> tmp = this.key_;
        if (!tmp.isModifiable()) {
            this.key_ = com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.mutableCopy(tmp);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKey(int index, com.google.crypto.tink.proto.Keyset.Key value) {
        value.getClass();
        ensureKeyIsMutable();
        this.key_.set(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addKey(com.google.crypto.tink.proto.Keyset.Key value) {
        value.getClass();
        ensureKeyIsMutable();
        this.key_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addKey(int index, com.google.crypto.tink.proto.Keyset.Key value) {
        value.getClass();
        ensureKeyIsMutable();
        this.key_.add(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllKey(java.lang.Iterable<? extends com.google.crypto.tink.proto.Keyset.Key> values) {
        ensureKeyIsMutable();
        com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.addAll((java.lang.Iterable) values, (java.util.List) this.key_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearKey() {
        this.key_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeKey(int index) {
        ensureKeyIsMutable();
        this.key_.remove(index);
    }

    public static com.google.crypto.tink.proto.Keyset parseFrom(java.nio.ByteBuffer data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.Keyset) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.Keyset parseFrom(java.nio.ByteBuffer data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.Keyset) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.Keyset parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.Keyset) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.Keyset parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.Keyset) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.Keyset parseFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.Keyset) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.Keyset parseFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.Keyset) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.Keyset parseFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.Keyset) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.Keyset parseFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.Keyset) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.Keyset parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.Keyset) parseDelimitedFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.Keyset parseDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.Keyset) parseDelimitedFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.Keyset parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.Keyset) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.Keyset parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.Keyset) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.Keyset.Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static com.google.crypto.tink.proto.Keyset.Builder newBuilder(com.google.crypto.tink.proto.Keyset prototype) {
        return DEFAULT_INSTANCE.createBuilder(prototype);
    }

    public static final class Builder extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder<com.google.crypto.tink.proto.Keyset, com.google.crypto.tink.proto.Keyset.Builder> implements com.google.crypto.tink.proto.KeysetOrBuilder {
        /* synthetic */ Builder(com.google.crypto.tink.proto.Keyset.AnonymousClass1 x0) {
            this();
        }

        private Builder() {
            super(com.google.crypto.tink.proto.Keyset.DEFAULT_INSTANCE);
        }

        @Override // com.google.crypto.tink.proto.KeysetOrBuilder
        public int getPrimaryKeyId() {
            return ((com.google.crypto.tink.proto.Keyset) this.instance).getPrimaryKeyId();
        }

        public com.google.crypto.tink.proto.Keyset.Builder setPrimaryKeyId(int value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.Keyset) this.instance).setPrimaryKeyId(value);
            return this;
        }

        public com.google.crypto.tink.proto.Keyset.Builder clearPrimaryKeyId() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.Keyset) this.instance).clearPrimaryKeyId();
            return this;
        }

        @Override // com.google.crypto.tink.proto.KeysetOrBuilder
        public java.util.List<com.google.crypto.tink.proto.Keyset.Key> getKeyList() {
            return java.util.Collections.unmodifiableList(((com.google.crypto.tink.proto.Keyset) this.instance).getKeyList());
        }

        @Override // com.google.crypto.tink.proto.KeysetOrBuilder
        public int getKeyCount() {
            return ((com.google.crypto.tink.proto.Keyset) this.instance).getKeyCount();
        }

        @Override // com.google.crypto.tink.proto.KeysetOrBuilder
        public com.google.crypto.tink.proto.Keyset.Key getKey(int index) {
            return ((com.google.crypto.tink.proto.Keyset) this.instance).getKey(index);
        }

        public com.google.crypto.tink.proto.Keyset.Builder setKey(int index, com.google.crypto.tink.proto.Keyset.Key value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.Keyset) this.instance).setKey(index, value);
            return this;
        }

        public com.google.crypto.tink.proto.Keyset.Builder setKey(int index, com.google.crypto.tink.proto.Keyset.Key.Builder builderForValue) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.Keyset) this.instance).setKey(index, builderForValue.build());
            return this;
        }

        public com.google.crypto.tink.proto.Keyset.Builder addKey(com.google.crypto.tink.proto.Keyset.Key value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.Keyset) this.instance).addKey(value);
            return this;
        }

        public com.google.crypto.tink.proto.Keyset.Builder addKey(int index, com.google.crypto.tink.proto.Keyset.Key value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.Keyset) this.instance).addKey(index, value);
            return this;
        }

        public com.google.crypto.tink.proto.Keyset.Builder addKey(com.google.crypto.tink.proto.Keyset.Key.Builder builderForValue) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.Keyset) this.instance).addKey(builderForValue.build());
            return this;
        }

        public com.google.crypto.tink.proto.Keyset.Builder addKey(int index, com.google.crypto.tink.proto.Keyset.Key.Builder builderForValue) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.Keyset) this.instance).addKey(index, builderForValue.build());
            return this;
        }

        public com.google.crypto.tink.proto.Keyset.Builder addAllKey(java.lang.Iterable<? extends com.google.crypto.tink.proto.Keyset.Key> values) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.Keyset) this.instance).addAllKey(values);
            return this;
        }

        public com.google.crypto.tink.proto.Keyset.Builder clearKey() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.Keyset) this.instance).clearKey();
            return this;
        }

        public com.google.crypto.tink.proto.Keyset.Builder removeKey(int index) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.Keyset) this.instance).removeKey(index);
            return this;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite
    protected final java.lang.Object dynamicMethod(com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.MethodToInvoke method, java.lang.Object arg0, java.lang.Object arg1) {
        com.google.crypto.tink.proto.Keyset.AnonymousClass1 anonymousClass1 = null;
        switch (com.google.crypto.tink.proto.Keyset.AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
            case 1:
                return new com.google.crypto.tink.proto.Keyset();
            case 2:
                return new com.google.crypto.tink.proto.Keyset.Builder(anonymousClass1);
            case 3:
                java.lang.Object[] objects = {"primaryKeyId_", "key_", com.google.crypto.tink.proto.Keyset.Key.class};
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", objects);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.Keyset> parser = PARSER;
                if (parser == null) {
                    synchronized (com.google.crypto.tink.proto.Keyset.class) {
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
        com.google.crypto.tink.proto.Keyset defaultInstance = new com.google.crypto.tink.proto.Keyset();
        DEFAULT_INSTANCE = defaultInstance;
        com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.registerDefaultInstance(com.google.crypto.tink.proto.Keyset.class, defaultInstance);
    }

    public static com.google.crypto.tink.proto.Keyset getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.Keyset> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
