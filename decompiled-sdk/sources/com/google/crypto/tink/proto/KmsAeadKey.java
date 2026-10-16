package com.google.crypto.tink.proto;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class KmsAeadKey extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<com.google.crypto.tink.proto.KmsAeadKey, com.google.crypto.tink.proto.KmsAeadKey.Builder> implements com.google.crypto.tink.proto.KmsAeadKeyOrBuilder {
    private static final com.google.crypto.tink.proto.KmsAeadKey DEFAULT_INSTANCE;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.KmsAeadKey> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private com.google.crypto.tink.proto.KmsAeadKeyFormat params_;
    private int version_;

    private KmsAeadKey() {
    }

    @Override // com.google.crypto.tink.proto.KmsAeadKeyOrBuilder
    public int getVersion() {
        return this.version_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVersion(int value) {
        this.version_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearVersion() {
        this.version_ = 0;
    }

    @Override // com.google.crypto.tink.proto.KmsAeadKeyOrBuilder
    public boolean hasParams() {
        return this.params_ != null;
    }

    @Override // com.google.crypto.tink.proto.KmsAeadKeyOrBuilder
    public com.google.crypto.tink.proto.KmsAeadKeyFormat getParams() {
        com.google.crypto.tink.proto.KmsAeadKeyFormat kmsAeadKeyFormat = this.params_;
        return kmsAeadKeyFormat == null ? com.google.crypto.tink.proto.KmsAeadKeyFormat.getDefaultInstance() : kmsAeadKeyFormat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setParams(com.google.crypto.tink.proto.KmsAeadKeyFormat value) {
        value.getClass();
        this.params_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeParams(com.google.crypto.tink.proto.KmsAeadKeyFormat value) {
        value.getClass();
        com.google.crypto.tink.proto.KmsAeadKeyFormat kmsAeadKeyFormat = this.params_;
        if (kmsAeadKeyFormat != null && kmsAeadKeyFormat != com.google.crypto.tink.proto.KmsAeadKeyFormat.getDefaultInstance()) {
            this.params_ = com.google.crypto.tink.proto.KmsAeadKeyFormat.newBuilder(this.params_).mergeFrom((com.google.crypto.tink.proto.KmsAeadKeyFormat.Builder) value).buildPartial();
        } else {
            this.params_ = value;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearParams() {
        this.params_ = null;
    }

    public static com.google.crypto.tink.proto.KmsAeadKey parseFrom(java.nio.ByteBuffer data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.KmsAeadKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.KmsAeadKey parseFrom(java.nio.ByteBuffer data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.KmsAeadKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.KmsAeadKey parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.KmsAeadKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.KmsAeadKey parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.KmsAeadKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.KmsAeadKey parseFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.KmsAeadKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.KmsAeadKey parseFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.KmsAeadKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.KmsAeadKey parseFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.KmsAeadKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.KmsAeadKey parseFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.KmsAeadKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.KmsAeadKey parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.KmsAeadKey) parseDelimitedFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.KmsAeadKey parseDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.KmsAeadKey) parseDelimitedFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.KmsAeadKey parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.KmsAeadKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.KmsAeadKey parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.KmsAeadKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.KmsAeadKey.Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static com.google.crypto.tink.proto.KmsAeadKey.Builder newBuilder(com.google.crypto.tink.proto.KmsAeadKey prototype) {
        return DEFAULT_INSTANCE.createBuilder(prototype);
    }

    public static final class Builder extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder<com.google.crypto.tink.proto.KmsAeadKey, com.google.crypto.tink.proto.KmsAeadKey.Builder> implements com.google.crypto.tink.proto.KmsAeadKeyOrBuilder {
        /* synthetic */ Builder(com.google.crypto.tink.proto.KmsAeadKey.AnonymousClass1 x0) {
            this();
        }

        private Builder() {
            super(com.google.crypto.tink.proto.KmsAeadKey.DEFAULT_INSTANCE);
        }

        @Override // com.google.crypto.tink.proto.KmsAeadKeyOrBuilder
        public int getVersion() {
            return ((com.google.crypto.tink.proto.KmsAeadKey) this.instance).getVersion();
        }

        public com.google.crypto.tink.proto.KmsAeadKey.Builder setVersion(int value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KmsAeadKey) this.instance).setVersion(value);
            return this;
        }

        public com.google.crypto.tink.proto.KmsAeadKey.Builder clearVersion() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KmsAeadKey) this.instance).clearVersion();
            return this;
        }

        @Override // com.google.crypto.tink.proto.KmsAeadKeyOrBuilder
        public boolean hasParams() {
            return ((com.google.crypto.tink.proto.KmsAeadKey) this.instance).hasParams();
        }

        @Override // com.google.crypto.tink.proto.KmsAeadKeyOrBuilder
        public com.google.crypto.tink.proto.KmsAeadKeyFormat getParams() {
            return ((com.google.crypto.tink.proto.KmsAeadKey) this.instance).getParams();
        }

        public com.google.crypto.tink.proto.KmsAeadKey.Builder setParams(com.google.crypto.tink.proto.KmsAeadKeyFormat value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KmsAeadKey) this.instance).setParams(value);
            return this;
        }

        public com.google.crypto.tink.proto.KmsAeadKey.Builder setParams(com.google.crypto.tink.proto.KmsAeadKeyFormat.Builder builderForValue) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KmsAeadKey) this.instance).setParams(builderForValue.build());
            return this;
        }

        public com.google.crypto.tink.proto.KmsAeadKey.Builder mergeParams(com.google.crypto.tink.proto.KmsAeadKeyFormat value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KmsAeadKey) this.instance).mergeParams(value);
            return this;
        }

        public com.google.crypto.tink.proto.KmsAeadKey.Builder clearParams() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KmsAeadKey) this.instance).clearParams();
            return this;
        }
    }

    /* renamed from: com.google.crypto.tink.proto.KmsAeadKey$1, reason: invalid class name */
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
        com.google.crypto.tink.proto.KmsAeadKey.AnonymousClass1 anonymousClass1 = null;
        switch (com.google.crypto.tink.proto.KmsAeadKey.AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
            case 1:
                return new com.google.crypto.tink.proto.KmsAeadKey();
            case 2:
                return new com.google.crypto.tink.proto.KmsAeadKey.Builder(anonymousClass1);
            case 3:
                java.lang.Object[] objects = {"version_", "params_"};
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\t", objects);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.KmsAeadKey> parser = PARSER;
                if (parser == null) {
                    synchronized (com.google.crypto.tink.proto.KmsAeadKey.class) {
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
        com.google.crypto.tink.proto.KmsAeadKey defaultInstance = new com.google.crypto.tink.proto.KmsAeadKey();
        DEFAULT_INSTANCE = defaultInstance;
        com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.registerDefaultInstance(com.google.crypto.tink.proto.KmsAeadKey.class, defaultInstance);
    }

    public static com.google.crypto.tink.proto.KmsAeadKey getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.KmsAeadKey> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
