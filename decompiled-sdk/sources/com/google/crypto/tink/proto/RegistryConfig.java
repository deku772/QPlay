package com.google.crypto.tink.proto;

@java.lang.Deprecated
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class RegistryConfig extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<com.google.crypto.tink.proto.RegistryConfig, com.google.crypto.tink.proto.RegistryConfig.Builder> implements com.google.crypto.tink.proto.RegistryConfigOrBuilder {
    public static final int CONFIG_NAME_FIELD_NUMBER = 1;
    private static final com.google.crypto.tink.proto.RegistryConfig DEFAULT_INSTANCE;
    public static final int ENTRY_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.RegistryConfig> PARSER;
    private java.lang.String configName_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
    private com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<com.google.crypto.tink.proto.KeyTypeEntry> entry_ = emptyProtobufList();

    private RegistryConfig() {
    }

    @Override // com.google.crypto.tink.proto.RegistryConfigOrBuilder
    public java.lang.String getConfigName() {
        return this.configName_;
    }

    @Override // com.google.crypto.tink.proto.RegistryConfigOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ByteString getConfigNameBytes() {
        return com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8(this.configName_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConfigName(java.lang.String value) {
        value.getClass();
        this.configName_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearConfigName() {
        this.configName_ = getDefaultInstance().getConfigName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConfigNameBytes(com.google.crypto.tink.shaded.protobuf.ByteString value) {
        checkByteStringIsUtf8(value);
        this.configName_ = value.toStringUtf8();
    }

    @Override // com.google.crypto.tink.proto.RegistryConfigOrBuilder
    public java.util.List<com.google.crypto.tink.proto.KeyTypeEntry> getEntryList() {
        return this.entry_;
    }

    public java.util.List<? extends com.google.crypto.tink.proto.KeyTypeEntryOrBuilder> getEntryOrBuilderList() {
        return this.entry_;
    }

    @Override // com.google.crypto.tink.proto.RegistryConfigOrBuilder
    public int getEntryCount() {
        return this.entry_.size();
    }

    @Override // com.google.crypto.tink.proto.RegistryConfigOrBuilder
    public com.google.crypto.tink.proto.KeyTypeEntry getEntry(int index) {
        return this.entry_.get(index);
    }

    public com.google.crypto.tink.proto.KeyTypeEntryOrBuilder getEntryOrBuilder(int index) {
        return this.entry_.get(index);
    }

    private void ensureEntryIsMutable() {
        com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<com.google.crypto.tink.proto.KeyTypeEntry> tmp = this.entry_;
        if (!tmp.isModifiable()) {
            this.entry_ = com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.mutableCopy(tmp);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEntry(int index, com.google.crypto.tink.proto.KeyTypeEntry value) {
        value.getClass();
        ensureEntryIsMutable();
        this.entry_.set(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEntry(com.google.crypto.tink.proto.KeyTypeEntry value) {
        value.getClass();
        ensureEntryIsMutable();
        this.entry_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEntry(int index, com.google.crypto.tink.proto.KeyTypeEntry value) {
        value.getClass();
        ensureEntryIsMutable();
        this.entry_.add(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllEntry(java.lang.Iterable<? extends com.google.crypto.tink.proto.KeyTypeEntry> values) {
        ensureEntryIsMutable();
        com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.addAll((java.lang.Iterable) values, (java.util.List) this.entry_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEntry() {
        this.entry_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeEntry(int index) {
        ensureEntryIsMutable();
        this.entry_.remove(index);
    }

    public static com.google.crypto.tink.proto.RegistryConfig parseFrom(java.nio.ByteBuffer data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.RegistryConfig) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.RegistryConfig parseFrom(java.nio.ByteBuffer data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.RegistryConfig) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.RegistryConfig parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.RegistryConfig) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.RegistryConfig parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.RegistryConfig) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.RegistryConfig parseFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.RegistryConfig) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.RegistryConfig parseFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.RegistryConfig) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.RegistryConfig parseFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.RegistryConfig) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.RegistryConfig parseFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.RegistryConfig) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.RegistryConfig parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.RegistryConfig) parseDelimitedFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.RegistryConfig parseDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.RegistryConfig) parseDelimitedFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.RegistryConfig parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.RegistryConfig) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.RegistryConfig parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.RegistryConfig) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.RegistryConfig.Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static com.google.crypto.tink.proto.RegistryConfig.Builder newBuilder(com.google.crypto.tink.proto.RegistryConfig prototype) {
        return DEFAULT_INSTANCE.createBuilder(prototype);
    }

    public static final class Builder extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder<com.google.crypto.tink.proto.RegistryConfig, com.google.crypto.tink.proto.RegistryConfig.Builder> implements com.google.crypto.tink.proto.RegistryConfigOrBuilder {
        /* synthetic */ Builder(com.google.crypto.tink.proto.RegistryConfig.AnonymousClass1 x0) {
            this();
        }

        private Builder() {
            super(com.google.crypto.tink.proto.RegistryConfig.DEFAULT_INSTANCE);
        }

        @Override // com.google.crypto.tink.proto.RegistryConfigOrBuilder
        public java.lang.String getConfigName() {
            return ((com.google.crypto.tink.proto.RegistryConfig) this.instance).getConfigName();
        }

        @Override // com.google.crypto.tink.proto.RegistryConfigOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ByteString getConfigNameBytes() {
            return ((com.google.crypto.tink.proto.RegistryConfig) this.instance).getConfigNameBytes();
        }

        public com.google.crypto.tink.proto.RegistryConfig.Builder setConfigName(java.lang.String value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RegistryConfig) this.instance).setConfigName(value);
            return this;
        }

        public com.google.crypto.tink.proto.RegistryConfig.Builder clearConfigName() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RegistryConfig) this.instance).clearConfigName();
            return this;
        }

        public com.google.crypto.tink.proto.RegistryConfig.Builder setConfigNameBytes(com.google.crypto.tink.shaded.protobuf.ByteString value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RegistryConfig) this.instance).setConfigNameBytes(value);
            return this;
        }

        @Override // com.google.crypto.tink.proto.RegistryConfigOrBuilder
        public java.util.List<com.google.crypto.tink.proto.KeyTypeEntry> getEntryList() {
            return java.util.Collections.unmodifiableList(((com.google.crypto.tink.proto.RegistryConfig) this.instance).getEntryList());
        }

        @Override // com.google.crypto.tink.proto.RegistryConfigOrBuilder
        public int getEntryCount() {
            return ((com.google.crypto.tink.proto.RegistryConfig) this.instance).getEntryCount();
        }

        @Override // com.google.crypto.tink.proto.RegistryConfigOrBuilder
        public com.google.crypto.tink.proto.KeyTypeEntry getEntry(int index) {
            return ((com.google.crypto.tink.proto.RegistryConfig) this.instance).getEntry(index);
        }

        public com.google.crypto.tink.proto.RegistryConfig.Builder setEntry(int index, com.google.crypto.tink.proto.KeyTypeEntry value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RegistryConfig) this.instance).setEntry(index, value);
            return this;
        }

        public com.google.crypto.tink.proto.RegistryConfig.Builder setEntry(int index, com.google.crypto.tink.proto.KeyTypeEntry.Builder builderForValue) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RegistryConfig) this.instance).setEntry(index, builderForValue.build());
            return this;
        }

        public com.google.crypto.tink.proto.RegistryConfig.Builder addEntry(com.google.crypto.tink.proto.KeyTypeEntry value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RegistryConfig) this.instance).addEntry(value);
            return this;
        }

        public com.google.crypto.tink.proto.RegistryConfig.Builder addEntry(int index, com.google.crypto.tink.proto.KeyTypeEntry value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RegistryConfig) this.instance).addEntry(index, value);
            return this;
        }

        public com.google.crypto.tink.proto.RegistryConfig.Builder addEntry(com.google.crypto.tink.proto.KeyTypeEntry.Builder builderForValue) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RegistryConfig) this.instance).addEntry(builderForValue.build());
            return this;
        }

        public com.google.crypto.tink.proto.RegistryConfig.Builder addEntry(int index, com.google.crypto.tink.proto.KeyTypeEntry.Builder builderForValue) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RegistryConfig) this.instance).addEntry(index, builderForValue.build());
            return this;
        }

        public com.google.crypto.tink.proto.RegistryConfig.Builder addAllEntry(java.lang.Iterable<? extends com.google.crypto.tink.proto.KeyTypeEntry> values) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RegistryConfig) this.instance).addAllEntry(values);
            return this;
        }

        public com.google.crypto.tink.proto.RegistryConfig.Builder clearEntry() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RegistryConfig) this.instance).clearEntry();
            return this;
        }

        public com.google.crypto.tink.proto.RegistryConfig.Builder removeEntry(int index) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RegistryConfig) this.instance).removeEntry(index);
            return this;
        }
    }

    /* renamed from: com.google.crypto.tink.proto.RegistryConfig$1, reason: invalid class name */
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
        com.google.crypto.tink.proto.RegistryConfig.AnonymousClass1 anonymousClass1 = null;
        switch (com.google.crypto.tink.proto.RegistryConfig.AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
            case 1:
                return new com.google.crypto.tink.proto.RegistryConfig();
            case 2:
                return new com.google.crypto.tink.proto.RegistryConfig.Builder(anonymousClass1);
            case 3:
                java.lang.Object[] objects = {"configName_", "entry_", com.google.crypto.tink.proto.KeyTypeEntry.class};
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", objects);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.RegistryConfig> parser = PARSER;
                if (parser == null) {
                    synchronized (com.google.crypto.tink.proto.RegistryConfig.class) {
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
        com.google.crypto.tink.proto.RegistryConfig defaultInstance = new com.google.crypto.tink.proto.RegistryConfig();
        DEFAULT_INSTANCE = defaultInstance;
        com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.registerDefaultInstance(com.google.crypto.tink.proto.RegistryConfig.class, defaultInstance);
    }

    public static com.google.crypto.tink.proto.RegistryConfig getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.RegistryConfig> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
