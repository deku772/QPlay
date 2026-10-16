package com.google.crypto.tink.proto;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class RsaSsaPssPublicKey extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<com.google.crypto.tink.proto.RsaSsaPssPublicKey, com.google.crypto.tink.proto.RsaSsaPssPublicKey.Builder> implements com.google.crypto.tink.proto.RsaSsaPssPublicKeyOrBuilder {
    private static final com.google.crypto.tink.proto.RsaSsaPssPublicKey DEFAULT_INSTANCE;
    public static final int E_FIELD_NUMBER = 4;
    public static final int N_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.RsaSsaPssPublicKey> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private com.google.crypto.tink.proto.RsaSsaPssParams params_;
    private int version_;
    private com.google.crypto.tink.shaded.protobuf.ByteString n_ = com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY;
    private com.google.crypto.tink.shaded.protobuf.ByteString e_ = com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY;

    private RsaSsaPssPublicKey() {
    }

    @Override // com.google.crypto.tink.proto.RsaSsaPssPublicKeyOrBuilder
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

    @Override // com.google.crypto.tink.proto.RsaSsaPssPublicKeyOrBuilder
    public boolean hasParams() {
        return this.params_ != null;
    }

    @Override // com.google.crypto.tink.proto.RsaSsaPssPublicKeyOrBuilder
    public com.google.crypto.tink.proto.RsaSsaPssParams getParams() {
        com.google.crypto.tink.proto.RsaSsaPssParams rsaSsaPssParams = this.params_;
        return rsaSsaPssParams == null ? com.google.crypto.tink.proto.RsaSsaPssParams.getDefaultInstance() : rsaSsaPssParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setParams(com.google.crypto.tink.proto.RsaSsaPssParams value) {
        value.getClass();
        this.params_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeParams(com.google.crypto.tink.proto.RsaSsaPssParams value) {
        value.getClass();
        com.google.crypto.tink.proto.RsaSsaPssParams rsaSsaPssParams = this.params_;
        if (rsaSsaPssParams != null && rsaSsaPssParams != com.google.crypto.tink.proto.RsaSsaPssParams.getDefaultInstance()) {
            this.params_ = com.google.crypto.tink.proto.RsaSsaPssParams.newBuilder(this.params_).mergeFrom((com.google.crypto.tink.proto.RsaSsaPssParams.Builder) value).buildPartial();
        } else {
            this.params_ = value;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearParams() {
        this.params_ = null;
    }

    @Override // com.google.crypto.tink.proto.RsaSsaPssPublicKeyOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ByteString getN() {
        return this.n_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setN(com.google.crypto.tink.shaded.protobuf.ByteString value) {
        value.getClass();
        this.n_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearN() {
        this.n_ = getDefaultInstance().getN();
    }

    @Override // com.google.crypto.tink.proto.RsaSsaPssPublicKeyOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ByteString getE() {
        return this.e_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setE(com.google.crypto.tink.shaded.protobuf.ByteString value) {
        value.getClass();
        this.e_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearE() {
        this.e_ = getDefaultInstance().getE();
    }

    public static com.google.crypto.tink.proto.RsaSsaPssPublicKey parseFrom(java.nio.ByteBuffer data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.RsaSsaPssPublicKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.RsaSsaPssPublicKey parseFrom(java.nio.ByteBuffer data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.RsaSsaPssPublicKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.RsaSsaPssPublicKey parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.RsaSsaPssPublicKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.RsaSsaPssPublicKey parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.RsaSsaPssPublicKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.RsaSsaPssPublicKey parseFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.RsaSsaPssPublicKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.RsaSsaPssPublicKey parseFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.RsaSsaPssPublicKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.RsaSsaPssPublicKey parseFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.RsaSsaPssPublicKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.RsaSsaPssPublicKey parseFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.RsaSsaPssPublicKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.RsaSsaPssPublicKey parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.RsaSsaPssPublicKey) parseDelimitedFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.RsaSsaPssPublicKey parseDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.RsaSsaPssPublicKey) parseDelimitedFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.RsaSsaPssPublicKey parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.RsaSsaPssPublicKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.RsaSsaPssPublicKey parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.RsaSsaPssPublicKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.RsaSsaPssPublicKey.Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static com.google.crypto.tink.proto.RsaSsaPssPublicKey.Builder newBuilder(com.google.crypto.tink.proto.RsaSsaPssPublicKey prototype) {
        return DEFAULT_INSTANCE.createBuilder(prototype);
    }

    public static final class Builder extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder<com.google.crypto.tink.proto.RsaSsaPssPublicKey, com.google.crypto.tink.proto.RsaSsaPssPublicKey.Builder> implements com.google.crypto.tink.proto.RsaSsaPssPublicKeyOrBuilder {
        /* synthetic */ Builder(com.google.crypto.tink.proto.RsaSsaPssPublicKey.AnonymousClass1 x0) {
            this();
        }

        private Builder() {
            super(com.google.crypto.tink.proto.RsaSsaPssPublicKey.DEFAULT_INSTANCE);
        }

        @Override // com.google.crypto.tink.proto.RsaSsaPssPublicKeyOrBuilder
        public int getVersion() {
            return ((com.google.crypto.tink.proto.RsaSsaPssPublicKey) this.instance).getVersion();
        }

        public com.google.crypto.tink.proto.RsaSsaPssPublicKey.Builder setVersion(int value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RsaSsaPssPublicKey) this.instance).setVersion(value);
            return this;
        }

        public com.google.crypto.tink.proto.RsaSsaPssPublicKey.Builder clearVersion() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RsaSsaPssPublicKey) this.instance).clearVersion();
            return this;
        }

        @Override // com.google.crypto.tink.proto.RsaSsaPssPublicKeyOrBuilder
        public boolean hasParams() {
            return ((com.google.crypto.tink.proto.RsaSsaPssPublicKey) this.instance).hasParams();
        }

        @Override // com.google.crypto.tink.proto.RsaSsaPssPublicKeyOrBuilder
        public com.google.crypto.tink.proto.RsaSsaPssParams getParams() {
            return ((com.google.crypto.tink.proto.RsaSsaPssPublicKey) this.instance).getParams();
        }

        public com.google.crypto.tink.proto.RsaSsaPssPublicKey.Builder setParams(com.google.crypto.tink.proto.RsaSsaPssParams value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RsaSsaPssPublicKey) this.instance).setParams(value);
            return this;
        }

        public com.google.crypto.tink.proto.RsaSsaPssPublicKey.Builder setParams(com.google.crypto.tink.proto.RsaSsaPssParams.Builder builderForValue) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RsaSsaPssPublicKey) this.instance).setParams(builderForValue.build());
            return this;
        }

        public com.google.crypto.tink.proto.RsaSsaPssPublicKey.Builder mergeParams(com.google.crypto.tink.proto.RsaSsaPssParams value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RsaSsaPssPublicKey) this.instance).mergeParams(value);
            return this;
        }

        public com.google.crypto.tink.proto.RsaSsaPssPublicKey.Builder clearParams() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RsaSsaPssPublicKey) this.instance).clearParams();
            return this;
        }

        @Override // com.google.crypto.tink.proto.RsaSsaPssPublicKeyOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ByteString getN() {
            return ((com.google.crypto.tink.proto.RsaSsaPssPublicKey) this.instance).getN();
        }

        public com.google.crypto.tink.proto.RsaSsaPssPublicKey.Builder setN(com.google.crypto.tink.shaded.protobuf.ByteString value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RsaSsaPssPublicKey) this.instance).setN(value);
            return this;
        }

        public com.google.crypto.tink.proto.RsaSsaPssPublicKey.Builder clearN() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RsaSsaPssPublicKey) this.instance).clearN();
            return this;
        }

        @Override // com.google.crypto.tink.proto.RsaSsaPssPublicKeyOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ByteString getE() {
            return ((com.google.crypto.tink.proto.RsaSsaPssPublicKey) this.instance).getE();
        }

        public com.google.crypto.tink.proto.RsaSsaPssPublicKey.Builder setE(com.google.crypto.tink.shaded.protobuf.ByteString value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RsaSsaPssPublicKey) this.instance).setE(value);
            return this;
        }

        public com.google.crypto.tink.proto.RsaSsaPssPublicKey.Builder clearE() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RsaSsaPssPublicKey) this.instance).clearE();
            return this;
        }
    }

    /* renamed from: com.google.crypto.tink.proto.RsaSsaPssPublicKey$1, reason: invalid class name */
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
        com.google.crypto.tink.proto.RsaSsaPssPublicKey.AnonymousClass1 anonymousClass1 = null;
        switch (com.google.crypto.tink.proto.RsaSsaPssPublicKey.AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
            case 1:
                return new com.google.crypto.tink.proto.RsaSsaPssPublicKey();
            case 2:
                return new com.google.crypto.tink.proto.RsaSsaPssPublicKey.Builder(anonymousClass1);
            case 3:
                java.lang.Object[] objects = {"version_", "params_", "n_", "e_"};
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n\u0004\n", objects);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.RsaSsaPssPublicKey> parser = PARSER;
                if (parser == null) {
                    synchronized (com.google.crypto.tink.proto.RsaSsaPssPublicKey.class) {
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
        com.google.crypto.tink.proto.RsaSsaPssPublicKey defaultInstance = new com.google.crypto.tink.proto.RsaSsaPssPublicKey();
        DEFAULT_INSTANCE = defaultInstance;
        com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.registerDefaultInstance(com.google.crypto.tink.proto.RsaSsaPssPublicKey.class, defaultInstance);
    }

    public static com.google.crypto.tink.proto.RsaSsaPssPublicKey getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.RsaSsaPssPublicKey> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
