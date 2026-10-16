package com.google.crypto.tink.proto;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class AesCtrHmacAeadKey extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<com.google.crypto.tink.proto.AesCtrHmacAeadKey, com.google.crypto.tink.proto.AesCtrHmacAeadKey.Builder> implements com.google.crypto.tink.proto.AesCtrHmacAeadKeyOrBuilder {
    public static final int AES_CTR_KEY_FIELD_NUMBER = 2;
    private static final com.google.crypto.tink.proto.AesCtrHmacAeadKey DEFAULT_INSTANCE;
    public static final int HMAC_KEY_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.AesCtrHmacAeadKey> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private com.google.crypto.tink.proto.AesCtrKey aesCtrKey_;
    private com.google.crypto.tink.proto.HmacKey hmacKey_;
    private int version_;

    private AesCtrHmacAeadKey() {
    }

    @Override // com.google.crypto.tink.proto.AesCtrHmacAeadKeyOrBuilder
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

    @Override // com.google.crypto.tink.proto.AesCtrHmacAeadKeyOrBuilder
    public boolean hasAesCtrKey() {
        return this.aesCtrKey_ != null;
    }

    @Override // com.google.crypto.tink.proto.AesCtrHmacAeadKeyOrBuilder
    public com.google.crypto.tink.proto.AesCtrKey getAesCtrKey() {
        com.google.crypto.tink.proto.AesCtrKey aesCtrKey = this.aesCtrKey_;
        return aesCtrKey == null ? com.google.crypto.tink.proto.AesCtrKey.getDefaultInstance() : aesCtrKey;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAesCtrKey(com.google.crypto.tink.proto.AesCtrKey value) {
        value.getClass();
        this.aesCtrKey_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeAesCtrKey(com.google.crypto.tink.proto.AesCtrKey value) {
        value.getClass();
        com.google.crypto.tink.proto.AesCtrKey aesCtrKey = this.aesCtrKey_;
        if (aesCtrKey != null && aesCtrKey != com.google.crypto.tink.proto.AesCtrKey.getDefaultInstance()) {
            this.aesCtrKey_ = com.google.crypto.tink.proto.AesCtrKey.newBuilder(this.aesCtrKey_).mergeFrom((com.google.crypto.tink.proto.AesCtrKey.Builder) value).buildPartial();
        } else {
            this.aesCtrKey_ = value;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAesCtrKey() {
        this.aesCtrKey_ = null;
    }

    @Override // com.google.crypto.tink.proto.AesCtrHmacAeadKeyOrBuilder
    public boolean hasHmacKey() {
        return this.hmacKey_ != null;
    }

    @Override // com.google.crypto.tink.proto.AesCtrHmacAeadKeyOrBuilder
    public com.google.crypto.tink.proto.HmacKey getHmacKey() {
        com.google.crypto.tink.proto.HmacKey hmacKey = this.hmacKey_;
        return hmacKey == null ? com.google.crypto.tink.proto.HmacKey.getDefaultInstance() : hmacKey;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHmacKey(com.google.crypto.tink.proto.HmacKey value) {
        value.getClass();
        this.hmacKey_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeHmacKey(com.google.crypto.tink.proto.HmacKey value) {
        value.getClass();
        com.google.crypto.tink.proto.HmacKey hmacKey = this.hmacKey_;
        if (hmacKey != null && hmacKey != com.google.crypto.tink.proto.HmacKey.getDefaultInstance()) {
            this.hmacKey_ = com.google.crypto.tink.proto.HmacKey.newBuilder(this.hmacKey_).mergeFrom((com.google.crypto.tink.proto.HmacKey.Builder) value).buildPartial();
        } else {
            this.hmacKey_ = value;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHmacKey() {
        this.hmacKey_ = null;
    }

    public static com.google.crypto.tink.proto.AesCtrHmacAeadKey parseFrom(java.nio.ByteBuffer data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.AesCtrHmacAeadKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.AesCtrHmacAeadKey parseFrom(java.nio.ByteBuffer data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.AesCtrHmacAeadKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.AesCtrHmacAeadKey parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.AesCtrHmacAeadKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.AesCtrHmacAeadKey parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.AesCtrHmacAeadKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.AesCtrHmacAeadKey parseFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.AesCtrHmacAeadKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.AesCtrHmacAeadKey parseFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.AesCtrHmacAeadKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.AesCtrHmacAeadKey parseFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.AesCtrHmacAeadKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.AesCtrHmacAeadKey parseFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.AesCtrHmacAeadKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.AesCtrHmacAeadKey parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.AesCtrHmacAeadKey) parseDelimitedFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.AesCtrHmacAeadKey parseDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.AesCtrHmacAeadKey) parseDelimitedFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.AesCtrHmacAeadKey parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.AesCtrHmacAeadKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.AesCtrHmacAeadKey parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.AesCtrHmacAeadKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.AesCtrHmacAeadKey.Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static com.google.crypto.tink.proto.AesCtrHmacAeadKey.Builder newBuilder(com.google.crypto.tink.proto.AesCtrHmacAeadKey prototype) {
        return DEFAULT_INSTANCE.createBuilder(prototype);
    }

    public static final class Builder extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder<com.google.crypto.tink.proto.AesCtrHmacAeadKey, com.google.crypto.tink.proto.AesCtrHmacAeadKey.Builder> implements com.google.crypto.tink.proto.AesCtrHmacAeadKeyOrBuilder {
        /* synthetic */ Builder(com.google.crypto.tink.proto.AesCtrHmacAeadKey.AnonymousClass1 x0) {
            this();
        }

        private Builder() {
            super(com.google.crypto.tink.proto.AesCtrHmacAeadKey.DEFAULT_INSTANCE);
        }

        @Override // com.google.crypto.tink.proto.AesCtrHmacAeadKeyOrBuilder
        public int getVersion() {
            return ((com.google.crypto.tink.proto.AesCtrHmacAeadKey) this.instance).getVersion();
        }

        public com.google.crypto.tink.proto.AesCtrHmacAeadKey.Builder setVersion(int value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.AesCtrHmacAeadKey) this.instance).setVersion(value);
            return this;
        }

        public com.google.crypto.tink.proto.AesCtrHmacAeadKey.Builder clearVersion() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.AesCtrHmacAeadKey) this.instance).clearVersion();
            return this;
        }

        @Override // com.google.crypto.tink.proto.AesCtrHmacAeadKeyOrBuilder
        public boolean hasAesCtrKey() {
            return ((com.google.crypto.tink.proto.AesCtrHmacAeadKey) this.instance).hasAesCtrKey();
        }

        @Override // com.google.crypto.tink.proto.AesCtrHmacAeadKeyOrBuilder
        public com.google.crypto.tink.proto.AesCtrKey getAesCtrKey() {
            return ((com.google.crypto.tink.proto.AesCtrHmacAeadKey) this.instance).getAesCtrKey();
        }

        public com.google.crypto.tink.proto.AesCtrHmacAeadKey.Builder setAesCtrKey(com.google.crypto.tink.proto.AesCtrKey value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.AesCtrHmacAeadKey) this.instance).setAesCtrKey(value);
            return this;
        }

        public com.google.crypto.tink.proto.AesCtrHmacAeadKey.Builder setAesCtrKey(com.google.crypto.tink.proto.AesCtrKey.Builder builderForValue) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.AesCtrHmacAeadKey) this.instance).setAesCtrKey(builderForValue.build());
            return this;
        }

        public com.google.crypto.tink.proto.AesCtrHmacAeadKey.Builder mergeAesCtrKey(com.google.crypto.tink.proto.AesCtrKey value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.AesCtrHmacAeadKey) this.instance).mergeAesCtrKey(value);
            return this;
        }

        public com.google.crypto.tink.proto.AesCtrHmacAeadKey.Builder clearAesCtrKey() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.AesCtrHmacAeadKey) this.instance).clearAesCtrKey();
            return this;
        }

        @Override // com.google.crypto.tink.proto.AesCtrHmacAeadKeyOrBuilder
        public boolean hasHmacKey() {
            return ((com.google.crypto.tink.proto.AesCtrHmacAeadKey) this.instance).hasHmacKey();
        }

        @Override // com.google.crypto.tink.proto.AesCtrHmacAeadKeyOrBuilder
        public com.google.crypto.tink.proto.HmacKey getHmacKey() {
            return ((com.google.crypto.tink.proto.AesCtrHmacAeadKey) this.instance).getHmacKey();
        }

        public com.google.crypto.tink.proto.AesCtrHmacAeadKey.Builder setHmacKey(com.google.crypto.tink.proto.HmacKey value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.AesCtrHmacAeadKey) this.instance).setHmacKey(value);
            return this;
        }

        public com.google.crypto.tink.proto.AesCtrHmacAeadKey.Builder setHmacKey(com.google.crypto.tink.proto.HmacKey.Builder builderForValue) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.AesCtrHmacAeadKey) this.instance).setHmacKey(builderForValue.build());
            return this;
        }

        public com.google.crypto.tink.proto.AesCtrHmacAeadKey.Builder mergeHmacKey(com.google.crypto.tink.proto.HmacKey value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.AesCtrHmacAeadKey) this.instance).mergeHmacKey(value);
            return this;
        }

        public com.google.crypto.tink.proto.AesCtrHmacAeadKey.Builder clearHmacKey() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.AesCtrHmacAeadKey) this.instance).clearHmacKey();
            return this;
        }
    }

    /* renamed from: com.google.crypto.tink.proto.AesCtrHmacAeadKey$1, reason: invalid class name */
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
        com.google.crypto.tink.proto.AesCtrHmacAeadKey.AnonymousClass1 anonymousClass1 = null;
        switch (com.google.crypto.tink.proto.AesCtrHmacAeadKey.AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
            case 1:
                return new com.google.crypto.tink.proto.AesCtrHmacAeadKey();
            case 2:
                return new com.google.crypto.tink.proto.AesCtrHmacAeadKey.Builder(anonymousClass1);
            case 3:
                java.lang.Object[] objects = {"version_", "aesCtrKey_", "hmacKey_"};
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\t", objects);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.AesCtrHmacAeadKey> parser = PARSER;
                if (parser == null) {
                    synchronized (com.google.crypto.tink.proto.AesCtrHmacAeadKey.class) {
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
        com.google.crypto.tink.proto.AesCtrHmacAeadKey defaultInstance = new com.google.crypto.tink.proto.AesCtrHmacAeadKey();
        DEFAULT_INSTANCE = defaultInstance;
        com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.registerDefaultInstance(com.google.crypto.tink.proto.AesCtrHmacAeadKey.class, defaultInstance);
    }

    public static com.google.crypto.tink.proto.AesCtrHmacAeadKey getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.AesCtrHmacAeadKey> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
