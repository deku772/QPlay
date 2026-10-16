package com.google.crypto.tink.proto;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class AesCtrHmacAeadKeyFormat extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat, com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat.Builder> implements com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormatOrBuilder {
    public static final int AES_CTR_KEY_FORMAT_FIELD_NUMBER = 1;
    private static final com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat DEFAULT_INSTANCE;
    public static final int HMAC_KEY_FORMAT_FIELD_NUMBER = 2;
    private static volatile com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat> PARSER;
    private com.google.crypto.tink.proto.AesCtrKeyFormat aesCtrKeyFormat_;
    private com.google.crypto.tink.proto.HmacKeyFormat hmacKeyFormat_;

    private AesCtrHmacAeadKeyFormat() {
    }

    @Override // com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormatOrBuilder
    public boolean hasAesCtrKeyFormat() {
        return this.aesCtrKeyFormat_ != null;
    }

    @Override // com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormatOrBuilder
    public com.google.crypto.tink.proto.AesCtrKeyFormat getAesCtrKeyFormat() {
        com.google.crypto.tink.proto.AesCtrKeyFormat aesCtrKeyFormat = this.aesCtrKeyFormat_;
        return aesCtrKeyFormat == null ? com.google.crypto.tink.proto.AesCtrKeyFormat.getDefaultInstance() : aesCtrKeyFormat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAesCtrKeyFormat(com.google.crypto.tink.proto.AesCtrKeyFormat value) {
        value.getClass();
        this.aesCtrKeyFormat_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeAesCtrKeyFormat(com.google.crypto.tink.proto.AesCtrKeyFormat value) {
        value.getClass();
        com.google.crypto.tink.proto.AesCtrKeyFormat aesCtrKeyFormat = this.aesCtrKeyFormat_;
        if (aesCtrKeyFormat != null && aesCtrKeyFormat != com.google.crypto.tink.proto.AesCtrKeyFormat.getDefaultInstance()) {
            this.aesCtrKeyFormat_ = com.google.crypto.tink.proto.AesCtrKeyFormat.newBuilder(this.aesCtrKeyFormat_).mergeFrom((com.google.crypto.tink.proto.AesCtrKeyFormat.Builder) value).buildPartial();
        } else {
            this.aesCtrKeyFormat_ = value;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAesCtrKeyFormat() {
        this.aesCtrKeyFormat_ = null;
    }

    @Override // com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormatOrBuilder
    public boolean hasHmacKeyFormat() {
        return this.hmacKeyFormat_ != null;
    }

    @Override // com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormatOrBuilder
    public com.google.crypto.tink.proto.HmacKeyFormat getHmacKeyFormat() {
        com.google.crypto.tink.proto.HmacKeyFormat hmacKeyFormat = this.hmacKeyFormat_;
        return hmacKeyFormat == null ? com.google.crypto.tink.proto.HmacKeyFormat.getDefaultInstance() : hmacKeyFormat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHmacKeyFormat(com.google.crypto.tink.proto.HmacKeyFormat value) {
        value.getClass();
        this.hmacKeyFormat_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeHmacKeyFormat(com.google.crypto.tink.proto.HmacKeyFormat value) {
        value.getClass();
        com.google.crypto.tink.proto.HmacKeyFormat hmacKeyFormat = this.hmacKeyFormat_;
        if (hmacKeyFormat != null && hmacKeyFormat != com.google.crypto.tink.proto.HmacKeyFormat.getDefaultInstance()) {
            this.hmacKeyFormat_ = com.google.crypto.tink.proto.HmacKeyFormat.newBuilder(this.hmacKeyFormat_).mergeFrom((com.google.crypto.tink.proto.HmacKeyFormat.Builder) value).buildPartial();
        } else {
            this.hmacKeyFormat_ = value;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHmacKeyFormat() {
        this.hmacKeyFormat_ = null;
    }

    public static com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat parseFrom(java.nio.ByteBuffer data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat parseFrom(java.nio.ByteBuffer data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat parseFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat parseFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat parseFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat parseFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat) parseDelimitedFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat parseDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat) parseDelimitedFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat.Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat.Builder newBuilder(com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat prototype) {
        return DEFAULT_INSTANCE.createBuilder(prototype);
    }

    public static final class Builder extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder<com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat, com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat.Builder> implements com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormatOrBuilder {
        /* synthetic */ Builder(com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat.AnonymousClass1 x0) {
            this();
        }

        private Builder() {
            super(com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat.DEFAULT_INSTANCE);
        }

        @Override // com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormatOrBuilder
        public boolean hasAesCtrKeyFormat() {
            return ((com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat) this.instance).hasAesCtrKeyFormat();
        }

        @Override // com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormatOrBuilder
        public com.google.crypto.tink.proto.AesCtrKeyFormat getAesCtrKeyFormat() {
            return ((com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat) this.instance).getAesCtrKeyFormat();
        }

        public com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat.Builder setAesCtrKeyFormat(com.google.crypto.tink.proto.AesCtrKeyFormat value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat) this.instance).setAesCtrKeyFormat(value);
            return this;
        }

        public com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat.Builder setAesCtrKeyFormat(com.google.crypto.tink.proto.AesCtrKeyFormat.Builder builderForValue) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat) this.instance).setAesCtrKeyFormat(builderForValue.build());
            return this;
        }

        public com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat.Builder mergeAesCtrKeyFormat(com.google.crypto.tink.proto.AesCtrKeyFormat value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat) this.instance).mergeAesCtrKeyFormat(value);
            return this;
        }

        public com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat.Builder clearAesCtrKeyFormat() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat) this.instance).clearAesCtrKeyFormat();
            return this;
        }

        @Override // com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormatOrBuilder
        public boolean hasHmacKeyFormat() {
            return ((com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat) this.instance).hasHmacKeyFormat();
        }

        @Override // com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormatOrBuilder
        public com.google.crypto.tink.proto.HmacKeyFormat getHmacKeyFormat() {
            return ((com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat) this.instance).getHmacKeyFormat();
        }

        public com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat.Builder setHmacKeyFormat(com.google.crypto.tink.proto.HmacKeyFormat value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat) this.instance).setHmacKeyFormat(value);
            return this;
        }

        public com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat.Builder setHmacKeyFormat(com.google.crypto.tink.proto.HmacKeyFormat.Builder builderForValue) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat) this.instance).setHmacKeyFormat(builderForValue.build());
            return this;
        }

        public com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat.Builder mergeHmacKeyFormat(com.google.crypto.tink.proto.HmacKeyFormat value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat) this.instance).mergeHmacKeyFormat(value);
            return this;
        }

        public com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat.Builder clearHmacKeyFormat() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat) this.instance).clearHmacKeyFormat();
            return this;
        }
    }

    /* renamed from: com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat$1, reason: invalid class name */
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
        com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat.AnonymousClass1 anonymousClass1 = null;
        switch (com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat.AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
            case 1:
                return new com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat();
            case 2:
                return new com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat.Builder(anonymousClass1);
            case 3:
                java.lang.Object[] objects = {"aesCtrKeyFormat_", "hmacKeyFormat_"};
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\t", objects);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat> parser = PARSER;
                if (parser == null) {
                    synchronized (com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat.class) {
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
        com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat defaultInstance = new com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat();
        DEFAULT_INSTANCE = defaultInstance;
        com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.registerDefaultInstance(com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat.class, defaultInstance);
    }

    public static com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
