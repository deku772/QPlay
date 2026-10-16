package com.google.crypto.tink.proto;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class EciesAeadDemParams extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<com.google.crypto.tink.proto.EciesAeadDemParams, com.google.crypto.tink.proto.EciesAeadDemParams.Builder> implements com.google.crypto.tink.proto.EciesAeadDemParamsOrBuilder {
    public static final int AEAD_DEM_FIELD_NUMBER = 2;
    private static final com.google.crypto.tink.proto.EciesAeadDemParams DEFAULT_INSTANCE;
    private static volatile com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.EciesAeadDemParams> PARSER;
    private com.google.crypto.tink.proto.KeyTemplate aeadDem_;

    private EciesAeadDemParams() {
    }

    @Override // com.google.crypto.tink.proto.EciesAeadDemParamsOrBuilder
    public boolean hasAeadDem() {
        return this.aeadDem_ != null;
    }

    @Override // com.google.crypto.tink.proto.EciesAeadDemParamsOrBuilder
    public com.google.crypto.tink.proto.KeyTemplate getAeadDem() {
        com.google.crypto.tink.proto.KeyTemplate keyTemplate = this.aeadDem_;
        return keyTemplate == null ? com.google.crypto.tink.proto.KeyTemplate.getDefaultInstance() : keyTemplate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAeadDem(com.google.crypto.tink.proto.KeyTemplate value) {
        value.getClass();
        this.aeadDem_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeAeadDem(com.google.crypto.tink.proto.KeyTemplate value) {
        value.getClass();
        com.google.crypto.tink.proto.KeyTemplate keyTemplate = this.aeadDem_;
        if (keyTemplate != null && keyTemplate != com.google.crypto.tink.proto.KeyTemplate.getDefaultInstance()) {
            this.aeadDem_ = com.google.crypto.tink.proto.KeyTemplate.newBuilder(this.aeadDem_).mergeFrom((com.google.crypto.tink.proto.KeyTemplate.Builder) value).buildPartial();
        } else {
            this.aeadDem_ = value;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAeadDem() {
        this.aeadDem_ = null;
    }

    public static com.google.crypto.tink.proto.EciesAeadDemParams parseFrom(java.nio.ByteBuffer data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.EciesAeadDemParams) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.EciesAeadDemParams parseFrom(java.nio.ByteBuffer data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.EciesAeadDemParams) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.EciesAeadDemParams parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.EciesAeadDemParams) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.EciesAeadDemParams parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.EciesAeadDemParams) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.EciesAeadDemParams parseFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.EciesAeadDemParams) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.EciesAeadDemParams parseFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.EciesAeadDemParams) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.EciesAeadDemParams parseFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.EciesAeadDemParams) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.EciesAeadDemParams parseFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.EciesAeadDemParams) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.EciesAeadDemParams parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.EciesAeadDemParams) parseDelimitedFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.EciesAeadDemParams parseDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.EciesAeadDemParams) parseDelimitedFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.EciesAeadDemParams parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.EciesAeadDemParams) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.EciesAeadDemParams parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.EciesAeadDemParams) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.EciesAeadDemParams.Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static com.google.crypto.tink.proto.EciesAeadDemParams.Builder newBuilder(com.google.crypto.tink.proto.EciesAeadDemParams prototype) {
        return DEFAULT_INSTANCE.createBuilder(prototype);
    }

    public static final class Builder extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder<com.google.crypto.tink.proto.EciesAeadDemParams, com.google.crypto.tink.proto.EciesAeadDemParams.Builder> implements com.google.crypto.tink.proto.EciesAeadDemParamsOrBuilder {
        /* synthetic */ Builder(com.google.crypto.tink.proto.EciesAeadDemParams.AnonymousClass1 x0) {
            this();
        }

        private Builder() {
            super(com.google.crypto.tink.proto.EciesAeadDemParams.DEFAULT_INSTANCE);
        }

        @Override // com.google.crypto.tink.proto.EciesAeadDemParamsOrBuilder
        public boolean hasAeadDem() {
            return ((com.google.crypto.tink.proto.EciesAeadDemParams) this.instance).hasAeadDem();
        }

        @Override // com.google.crypto.tink.proto.EciesAeadDemParamsOrBuilder
        public com.google.crypto.tink.proto.KeyTemplate getAeadDem() {
            return ((com.google.crypto.tink.proto.EciesAeadDemParams) this.instance).getAeadDem();
        }

        public com.google.crypto.tink.proto.EciesAeadDemParams.Builder setAeadDem(com.google.crypto.tink.proto.KeyTemplate value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.EciesAeadDemParams) this.instance).setAeadDem(value);
            return this;
        }

        public com.google.crypto.tink.proto.EciesAeadDemParams.Builder setAeadDem(com.google.crypto.tink.proto.KeyTemplate.Builder builderForValue) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.EciesAeadDemParams) this.instance).setAeadDem(builderForValue.build());
            return this;
        }

        public com.google.crypto.tink.proto.EciesAeadDemParams.Builder mergeAeadDem(com.google.crypto.tink.proto.KeyTemplate value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.EciesAeadDemParams) this.instance).mergeAeadDem(value);
            return this;
        }

        public com.google.crypto.tink.proto.EciesAeadDemParams.Builder clearAeadDem() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.EciesAeadDemParams) this.instance).clearAeadDem();
            return this;
        }
    }

    /* renamed from: com.google.crypto.tink.proto.EciesAeadDemParams$1, reason: invalid class name */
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
        com.google.crypto.tink.proto.EciesAeadDemParams.AnonymousClass1 anonymousClass1 = null;
        switch (com.google.crypto.tink.proto.EciesAeadDemParams.AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
            case 1:
                return new com.google.crypto.tink.proto.EciesAeadDemParams();
            case 2:
                return new com.google.crypto.tink.proto.EciesAeadDemParams.Builder(anonymousClass1);
            case 3:
                java.lang.Object[] objects = {"aeadDem_"};
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0000\u0000\u0002\t", objects);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.EciesAeadDemParams> parser = PARSER;
                if (parser == null) {
                    synchronized (com.google.crypto.tink.proto.EciesAeadDemParams.class) {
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
        com.google.crypto.tink.proto.EciesAeadDemParams defaultInstance = new com.google.crypto.tink.proto.EciesAeadDemParams();
        DEFAULT_INSTANCE = defaultInstance;
        com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.registerDefaultInstance(com.google.crypto.tink.proto.EciesAeadDemParams.class, defaultInstance);
    }

    public static com.google.crypto.tink.proto.EciesAeadDemParams getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.EciesAeadDemParams> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
