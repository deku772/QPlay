package com.google.crypto.tink.proto;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class EncryptedKeyset extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<com.google.crypto.tink.proto.EncryptedKeyset, com.google.crypto.tink.proto.EncryptedKeyset.Builder> implements com.google.crypto.tink.proto.EncryptedKeysetOrBuilder {
    private static final com.google.crypto.tink.proto.EncryptedKeyset DEFAULT_INSTANCE;
    public static final int ENCRYPTED_KEYSET_FIELD_NUMBER = 2;
    public static final int KEYSET_INFO_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.EncryptedKeyset> PARSER;
    private com.google.crypto.tink.shaded.protobuf.ByteString encryptedKeyset_ = com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY;
    private com.google.crypto.tink.proto.KeysetInfo keysetInfo_;

    private EncryptedKeyset() {
    }

    @Override // com.google.crypto.tink.proto.EncryptedKeysetOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ByteString getEncryptedKeyset() {
        return this.encryptedKeyset_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEncryptedKeyset(com.google.crypto.tink.shaded.protobuf.ByteString value) {
        value.getClass();
        this.encryptedKeyset_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEncryptedKeyset() {
        this.encryptedKeyset_ = getDefaultInstance().getEncryptedKeyset();
    }

    @Override // com.google.crypto.tink.proto.EncryptedKeysetOrBuilder
    public boolean hasKeysetInfo() {
        return this.keysetInfo_ != null;
    }

    @Override // com.google.crypto.tink.proto.EncryptedKeysetOrBuilder
    public com.google.crypto.tink.proto.KeysetInfo getKeysetInfo() {
        com.google.crypto.tink.proto.KeysetInfo keysetInfo = this.keysetInfo_;
        return keysetInfo == null ? com.google.crypto.tink.proto.KeysetInfo.getDefaultInstance() : keysetInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKeysetInfo(com.google.crypto.tink.proto.KeysetInfo value) {
        value.getClass();
        this.keysetInfo_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeKeysetInfo(com.google.crypto.tink.proto.KeysetInfo value) {
        value.getClass();
        com.google.crypto.tink.proto.KeysetInfo keysetInfo = this.keysetInfo_;
        if (keysetInfo != null && keysetInfo != com.google.crypto.tink.proto.KeysetInfo.getDefaultInstance()) {
            this.keysetInfo_ = com.google.crypto.tink.proto.KeysetInfo.newBuilder(this.keysetInfo_).mergeFrom((com.google.crypto.tink.proto.KeysetInfo.Builder) value).buildPartial();
        } else {
            this.keysetInfo_ = value;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearKeysetInfo() {
        this.keysetInfo_ = null;
    }

    public static com.google.crypto.tink.proto.EncryptedKeyset parseFrom(java.nio.ByteBuffer data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.EncryptedKeyset) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.EncryptedKeyset parseFrom(java.nio.ByteBuffer data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.EncryptedKeyset) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.EncryptedKeyset parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.EncryptedKeyset) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.EncryptedKeyset parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.EncryptedKeyset) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.EncryptedKeyset parseFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.EncryptedKeyset) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.EncryptedKeyset parseFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.EncryptedKeyset) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.EncryptedKeyset parseFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.EncryptedKeyset) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.EncryptedKeyset parseFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.EncryptedKeyset) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.EncryptedKeyset parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.EncryptedKeyset) parseDelimitedFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.EncryptedKeyset parseDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.EncryptedKeyset) parseDelimitedFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.EncryptedKeyset parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.EncryptedKeyset) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.EncryptedKeyset parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.EncryptedKeyset) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.EncryptedKeyset.Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static com.google.crypto.tink.proto.EncryptedKeyset.Builder newBuilder(com.google.crypto.tink.proto.EncryptedKeyset prototype) {
        return DEFAULT_INSTANCE.createBuilder(prototype);
    }

    public static final class Builder extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder<com.google.crypto.tink.proto.EncryptedKeyset, com.google.crypto.tink.proto.EncryptedKeyset.Builder> implements com.google.crypto.tink.proto.EncryptedKeysetOrBuilder {
        /* synthetic */ Builder(com.google.crypto.tink.proto.EncryptedKeyset.AnonymousClass1 x0) {
            this();
        }

        private Builder() {
            super(com.google.crypto.tink.proto.EncryptedKeyset.DEFAULT_INSTANCE);
        }

        @Override // com.google.crypto.tink.proto.EncryptedKeysetOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ByteString getEncryptedKeyset() {
            return ((com.google.crypto.tink.proto.EncryptedKeyset) this.instance).getEncryptedKeyset();
        }

        public com.google.crypto.tink.proto.EncryptedKeyset.Builder setEncryptedKeyset(com.google.crypto.tink.shaded.protobuf.ByteString value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.EncryptedKeyset) this.instance).setEncryptedKeyset(value);
            return this;
        }

        public com.google.crypto.tink.proto.EncryptedKeyset.Builder clearEncryptedKeyset() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.EncryptedKeyset) this.instance).clearEncryptedKeyset();
            return this;
        }

        @Override // com.google.crypto.tink.proto.EncryptedKeysetOrBuilder
        public boolean hasKeysetInfo() {
            return ((com.google.crypto.tink.proto.EncryptedKeyset) this.instance).hasKeysetInfo();
        }

        @Override // com.google.crypto.tink.proto.EncryptedKeysetOrBuilder
        public com.google.crypto.tink.proto.KeysetInfo getKeysetInfo() {
            return ((com.google.crypto.tink.proto.EncryptedKeyset) this.instance).getKeysetInfo();
        }

        public com.google.crypto.tink.proto.EncryptedKeyset.Builder setKeysetInfo(com.google.crypto.tink.proto.KeysetInfo value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.EncryptedKeyset) this.instance).setKeysetInfo(value);
            return this;
        }

        public com.google.crypto.tink.proto.EncryptedKeyset.Builder setKeysetInfo(com.google.crypto.tink.proto.KeysetInfo.Builder builderForValue) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.EncryptedKeyset) this.instance).setKeysetInfo(builderForValue.build());
            return this;
        }

        public com.google.crypto.tink.proto.EncryptedKeyset.Builder mergeKeysetInfo(com.google.crypto.tink.proto.KeysetInfo value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.EncryptedKeyset) this.instance).mergeKeysetInfo(value);
            return this;
        }

        public com.google.crypto.tink.proto.EncryptedKeyset.Builder clearKeysetInfo() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.EncryptedKeyset) this.instance).clearKeysetInfo();
            return this;
        }
    }

    /* renamed from: com.google.crypto.tink.proto.EncryptedKeyset$1, reason: invalid class name */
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
        com.google.crypto.tink.proto.EncryptedKeyset.AnonymousClass1 anonymousClass1 = null;
        switch (com.google.crypto.tink.proto.EncryptedKeyset.AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
            case 1:
                return new com.google.crypto.tink.proto.EncryptedKeyset();
            case 2:
                return new com.google.crypto.tink.proto.EncryptedKeyset.Builder(anonymousClass1);
            case 3:
                java.lang.Object[] objects = {"encryptedKeyset_", "keysetInfo_"};
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\n\u0003\t", objects);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.EncryptedKeyset> parser = PARSER;
                if (parser == null) {
                    synchronized (com.google.crypto.tink.proto.EncryptedKeyset.class) {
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
        com.google.crypto.tink.proto.EncryptedKeyset defaultInstance = new com.google.crypto.tink.proto.EncryptedKeyset();
        DEFAULT_INSTANCE = defaultInstance;
        com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.registerDefaultInstance(com.google.crypto.tink.proto.EncryptedKeyset.class, defaultInstance);
    }

    public static com.google.crypto.tink.proto.EncryptedKeyset getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.EncryptedKeyset> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
