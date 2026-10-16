package com.google.crypto.tink.proto;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class EciesAeadHkdfParams extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<com.google.crypto.tink.proto.EciesAeadHkdfParams, com.google.crypto.tink.proto.EciesAeadHkdfParams.Builder> implements com.google.crypto.tink.proto.EciesAeadHkdfParamsOrBuilder {
    private static final com.google.crypto.tink.proto.EciesAeadHkdfParams DEFAULT_INSTANCE;
    public static final int DEM_PARAMS_FIELD_NUMBER = 2;
    public static final int EC_POINT_FORMAT_FIELD_NUMBER = 3;
    public static final int KEM_PARAMS_FIELD_NUMBER = 1;
    private static volatile com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.EciesAeadHkdfParams> PARSER;
    private com.google.crypto.tink.proto.EciesAeadDemParams demParams_;
    private int ecPointFormat_;
    private com.google.crypto.tink.proto.EciesHkdfKemParams kemParams_;

    private EciesAeadHkdfParams() {
    }

    @Override // com.google.crypto.tink.proto.EciesAeadHkdfParamsOrBuilder
    public boolean hasKemParams() {
        return this.kemParams_ != null;
    }

    @Override // com.google.crypto.tink.proto.EciesAeadHkdfParamsOrBuilder
    public com.google.crypto.tink.proto.EciesHkdfKemParams getKemParams() {
        com.google.crypto.tink.proto.EciesHkdfKemParams eciesHkdfKemParams = this.kemParams_;
        return eciesHkdfKemParams == null ? com.google.crypto.tink.proto.EciesHkdfKemParams.getDefaultInstance() : eciesHkdfKemParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKemParams(com.google.crypto.tink.proto.EciesHkdfKemParams value) {
        value.getClass();
        this.kemParams_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeKemParams(com.google.crypto.tink.proto.EciesHkdfKemParams value) {
        value.getClass();
        com.google.crypto.tink.proto.EciesHkdfKemParams eciesHkdfKemParams = this.kemParams_;
        if (eciesHkdfKemParams != null && eciesHkdfKemParams != com.google.crypto.tink.proto.EciesHkdfKemParams.getDefaultInstance()) {
            this.kemParams_ = com.google.crypto.tink.proto.EciesHkdfKemParams.newBuilder(this.kemParams_).mergeFrom((com.google.crypto.tink.proto.EciesHkdfKemParams.Builder) value).buildPartial();
        } else {
            this.kemParams_ = value;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearKemParams() {
        this.kemParams_ = null;
    }

    @Override // com.google.crypto.tink.proto.EciesAeadHkdfParamsOrBuilder
    public boolean hasDemParams() {
        return this.demParams_ != null;
    }

    @Override // com.google.crypto.tink.proto.EciesAeadHkdfParamsOrBuilder
    public com.google.crypto.tink.proto.EciesAeadDemParams getDemParams() {
        com.google.crypto.tink.proto.EciesAeadDemParams eciesAeadDemParams = this.demParams_;
        return eciesAeadDemParams == null ? com.google.crypto.tink.proto.EciesAeadDemParams.getDefaultInstance() : eciesAeadDemParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDemParams(com.google.crypto.tink.proto.EciesAeadDemParams value) {
        value.getClass();
        this.demParams_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeDemParams(com.google.crypto.tink.proto.EciesAeadDemParams value) {
        value.getClass();
        com.google.crypto.tink.proto.EciesAeadDemParams eciesAeadDemParams = this.demParams_;
        if (eciesAeadDemParams != null && eciesAeadDemParams != com.google.crypto.tink.proto.EciesAeadDemParams.getDefaultInstance()) {
            this.demParams_ = com.google.crypto.tink.proto.EciesAeadDemParams.newBuilder(this.demParams_).mergeFrom((com.google.crypto.tink.proto.EciesAeadDemParams.Builder) value).buildPartial();
        } else {
            this.demParams_ = value;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDemParams() {
        this.demParams_ = null;
    }

    @Override // com.google.crypto.tink.proto.EciesAeadHkdfParamsOrBuilder
    public int getEcPointFormatValue() {
        return this.ecPointFormat_;
    }

    @Override // com.google.crypto.tink.proto.EciesAeadHkdfParamsOrBuilder
    public com.google.crypto.tink.proto.EcPointFormat getEcPointFormat() {
        com.google.crypto.tink.proto.EcPointFormat result = com.google.crypto.tink.proto.EcPointFormat.forNumber(this.ecPointFormat_);
        return result == null ? com.google.crypto.tink.proto.EcPointFormat.UNRECOGNIZED : result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEcPointFormatValue(int value) {
        this.ecPointFormat_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEcPointFormat(com.google.crypto.tink.proto.EcPointFormat value) {
        this.ecPointFormat_ = value.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEcPointFormat() {
        this.ecPointFormat_ = 0;
    }

    public static com.google.crypto.tink.proto.EciesAeadHkdfParams parseFrom(java.nio.ByteBuffer data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.EciesAeadHkdfParams) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.EciesAeadHkdfParams parseFrom(java.nio.ByteBuffer data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.EciesAeadHkdfParams) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.EciesAeadHkdfParams parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.EciesAeadHkdfParams) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.EciesAeadHkdfParams parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.EciesAeadHkdfParams) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.EciesAeadHkdfParams parseFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.EciesAeadHkdfParams) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.EciesAeadHkdfParams parseFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.EciesAeadHkdfParams) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.EciesAeadHkdfParams parseFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.EciesAeadHkdfParams) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.EciesAeadHkdfParams parseFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.EciesAeadHkdfParams) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.EciesAeadHkdfParams parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.EciesAeadHkdfParams) parseDelimitedFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.EciesAeadHkdfParams parseDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.EciesAeadHkdfParams) parseDelimitedFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.EciesAeadHkdfParams parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.EciesAeadHkdfParams) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.EciesAeadHkdfParams parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.EciesAeadHkdfParams) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.EciesAeadHkdfParams.Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static com.google.crypto.tink.proto.EciesAeadHkdfParams.Builder newBuilder(com.google.crypto.tink.proto.EciesAeadHkdfParams prototype) {
        return DEFAULT_INSTANCE.createBuilder(prototype);
    }

    public static final class Builder extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder<com.google.crypto.tink.proto.EciesAeadHkdfParams, com.google.crypto.tink.proto.EciesAeadHkdfParams.Builder> implements com.google.crypto.tink.proto.EciesAeadHkdfParamsOrBuilder {
        /* synthetic */ Builder(com.google.crypto.tink.proto.EciesAeadHkdfParams.AnonymousClass1 x0) {
            this();
        }

        private Builder() {
            super(com.google.crypto.tink.proto.EciesAeadHkdfParams.DEFAULT_INSTANCE);
        }

        @Override // com.google.crypto.tink.proto.EciesAeadHkdfParamsOrBuilder
        public boolean hasKemParams() {
            return ((com.google.crypto.tink.proto.EciesAeadHkdfParams) this.instance).hasKemParams();
        }

        @Override // com.google.crypto.tink.proto.EciesAeadHkdfParamsOrBuilder
        public com.google.crypto.tink.proto.EciesHkdfKemParams getKemParams() {
            return ((com.google.crypto.tink.proto.EciesAeadHkdfParams) this.instance).getKemParams();
        }

        public com.google.crypto.tink.proto.EciesAeadHkdfParams.Builder setKemParams(com.google.crypto.tink.proto.EciesHkdfKemParams value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.EciesAeadHkdfParams) this.instance).setKemParams(value);
            return this;
        }

        public com.google.crypto.tink.proto.EciesAeadHkdfParams.Builder setKemParams(com.google.crypto.tink.proto.EciesHkdfKemParams.Builder builderForValue) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.EciesAeadHkdfParams) this.instance).setKemParams(builderForValue.build());
            return this;
        }

        public com.google.crypto.tink.proto.EciesAeadHkdfParams.Builder mergeKemParams(com.google.crypto.tink.proto.EciesHkdfKemParams value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.EciesAeadHkdfParams) this.instance).mergeKemParams(value);
            return this;
        }

        public com.google.crypto.tink.proto.EciesAeadHkdfParams.Builder clearKemParams() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.EciesAeadHkdfParams) this.instance).clearKemParams();
            return this;
        }

        @Override // com.google.crypto.tink.proto.EciesAeadHkdfParamsOrBuilder
        public boolean hasDemParams() {
            return ((com.google.crypto.tink.proto.EciesAeadHkdfParams) this.instance).hasDemParams();
        }

        @Override // com.google.crypto.tink.proto.EciesAeadHkdfParamsOrBuilder
        public com.google.crypto.tink.proto.EciesAeadDemParams getDemParams() {
            return ((com.google.crypto.tink.proto.EciesAeadHkdfParams) this.instance).getDemParams();
        }

        public com.google.crypto.tink.proto.EciesAeadHkdfParams.Builder setDemParams(com.google.crypto.tink.proto.EciesAeadDemParams value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.EciesAeadHkdfParams) this.instance).setDemParams(value);
            return this;
        }

        public com.google.crypto.tink.proto.EciesAeadHkdfParams.Builder setDemParams(com.google.crypto.tink.proto.EciesAeadDemParams.Builder builderForValue) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.EciesAeadHkdfParams) this.instance).setDemParams(builderForValue.build());
            return this;
        }

        public com.google.crypto.tink.proto.EciesAeadHkdfParams.Builder mergeDemParams(com.google.crypto.tink.proto.EciesAeadDemParams value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.EciesAeadHkdfParams) this.instance).mergeDemParams(value);
            return this;
        }

        public com.google.crypto.tink.proto.EciesAeadHkdfParams.Builder clearDemParams() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.EciesAeadHkdfParams) this.instance).clearDemParams();
            return this;
        }

        @Override // com.google.crypto.tink.proto.EciesAeadHkdfParamsOrBuilder
        public int getEcPointFormatValue() {
            return ((com.google.crypto.tink.proto.EciesAeadHkdfParams) this.instance).getEcPointFormatValue();
        }

        public com.google.crypto.tink.proto.EciesAeadHkdfParams.Builder setEcPointFormatValue(int value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.EciesAeadHkdfParams) this.instance).setEcPointFormatValue(value);
            return this;
        }

        @Override // com.google.crypto.tink.proto.EciesAeadHkdfParamsOrBuilder
        public com.google.crypto.tink.proto.EcPointFormat getEcPointFormat() {
            return ((com.google.crypto.tink.proto.EciesAeadHkdfParams) this.instance).getEcPointFormat();
        }

        public com.google.crypto.tink.proto.EciesAeadHkdfParams.Builder setEcPointFormat(com.google.crypto.tink.proto.EcPointFormat value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.EciesAeadHkdfParams) this.instance).setEcPointFormat(value);
            return this;
        }

        public com.google.crypto.tink.proto.EciesAeadHkdfParams.Builder clearEcPointFormat() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.EciesAeadHkdfParams) this.instance).clearEcPointFormat();
            return this;
        }
    }

    /* renamed from: com.google.crypto.tink.proto.EciesAeadHkdfParams$1, reason: invalid class name */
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
        com.google.crypto.tink.proto.EciesAeadHkdfParams.AnonymousClass1 anonymousClass1 = null;
        switch (com.google.crypto.tink.proto.EciesAeadHkdfParams.AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
            case 1:
                return new com.google.crypto.tink.proto.EciesAeadHkdfParams();
            case 2:
                return new com.google.crypto.tink.proto.EciesAeadHkdfParams.Builder(anonymousClass1);
            case 3:
                java.lang.Object[] objects = {"kemParams_", "demParams_", "ecPointFormat_"};
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\t\u0003\f", objects);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.EciesAeadHkdfParams> parser = PARSER;
                if (parser == null) {
                    synchronized (com.google.crypto.tink.proto.EciesAeadHkdfParams.class) {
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
        com.google.crypto.tink.proto.EciesAeadHkdfParams defaultInstance = new com.google.crypto.tink.proto.EciesAeadHkdfParams();
        DEFAULT_INSTANCE = defaultInstance;
        com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.registerDefaultInstance(com.google.crypto.tink.proto.EciesAeadHkdfParams.class, defaultInstance);
    }

    public static com.google.crypto.tink.proto.EciesAeadHkdfParams getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.EciesAeadHkdfParams> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
