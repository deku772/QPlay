package com.google.crypto.tink.proto;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class RsaSsaPkcs1PrivateKey extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey, com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.Builder> implements com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKeyOrBuilder {
    public static final int CRT_FIELD_NUMBER = 8;
    private static final com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey DEFAULT_INSTANCE;
    public static final int DP_FIELD_NUMBER = 6;
    public static final int DQ_FIELD_NUMBER = 7;
    public static final int D_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey> PARSER = null;
    public static final int PUBLIC_KEY_FIELD_NUMBER = 2;
    public static final int P_FIELD_NUMBER = 4;
    public static final int Q_FIELD_NUMBER = 5;
    public static final int VERSION_FIELD_NUMBER = 1;
    private com.google.crypto.tink.proto.RsaSsaPkcs1PublicKey publicKey_;
    private int version_;
    private com.google.crypto.tink.shaded.protobuf.ByteString d_ = com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY;
    private com.google.crypto.tink.shaded.protobuf.ByteString p_ = com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY;
    private com.google.crypto.tink.shaded.protobuf.ByteString q_ = com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY;
    private com.google.crypto.tink.shaded.protobuf.ByteString dp_ = com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY;
    private com.google.crypto.tink.shaded.protobuf.ByteString dq_ = com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY;
    private com.google.crypto.tink.shaded.protobuf.ByteString crt_ = com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY;

    private RsaSsaPkcs1PrivateKey() {
    }

    @Override // com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKeyOrBuilder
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

    @Override // com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKeyOrBuilder
    public boolean hasPublicKey() {
        return this.publicKey_ != null;
    }

    @Override // com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKeyOrBuilder
    public com.google.crypto.tink.proto.RsaSsaPkcs1PublicKey getPublicKey() {
        com.google.crypto.tink.proto.RsaSsaPkcs1PublicKey rsaSsaPkcs1PublicKey = this.publicKey_;
        return rsaSsaPkcs1PublicKey == null ? com.google.crypto.tink.proto.RsaSsaPkcs1PublicKey.getDefaultInstance() : rsaSsaPkcs1PublicKey;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPublicKey(com.google.crypto.tink.proto.RsaSsaPkcs1PublicKey value) {
        value.getClass();
        this.publicKey_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergePublicKey(com.google.crypto.tink.proto.RsaSsaPkcs1PublicKey value) {
        value.getClass();
        com.google.crypto.tink.proto.RsaSsaPkcs1PublicKey rsaSsaPkcs1PublicKey = this.publicKey_;
        if (rsaSsaPkcs1PublicKey != null && rsaSsaPkcs1PublicKey != com.google.crypto.tink.proto.RsaSsaPkcs1PublicKey.getDefaultInstance()) {
            this.publicKey_ = com.google.crypto.tink.proto.RsaSsaPkcs1PublicKey.newBuilder(this.publicKey_).mergeFrom((com.google.crypto.tink.proto.RsaSsaPkcs1PublicKey.Builder) value).buildPartial();
        } else {
            this.publicKey_ = value;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPublicKey() {
        this.publicKey_ = null;
    }

    @Override // com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKeyOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ByteString getD() {
        return this.d_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setD(com.google.crypto.tink.shaded.protobuf.ByteString value) {
        value.getClass();
        this.d_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearD() {
        this.d_ = getDefaultInstance().getD();
    }

    @Override // com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKeyOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ByteString getP() {
        return this.p_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setP(com.google.crypto.tink.shaded.protobuf.ByteString value) {
        value.getClass();
        this.p_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearP() {
        this.p_ = getDefaultInstance().getP();
    }

    @Override // com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKeyOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ByteString getQ() {
        return this.q_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setQ(com.google.crypto.tink.shaded.protobuf.ByteString value) {
        value.getClass();
        this.q_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearQ() {
        this.q_ = getDefaultInstance().getQ();
    }

    @Override // com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKeyOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ByteString getDp() {
        return this.dp_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDp(com.google.crypto.tink.shaded.protobuf.ByteString value) {
        value.getClass();
        this.dp_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDp() {
        this.dp_ = getDefaultInstance().getDp();
    }

    @Override // com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKeyOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ByteString getDq() {
        return this.dq_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDq(com.google.crypto.tink.shaded.protobuf.ByteString value) {
        value.getClass();
        this.dq_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDq() {
        this.dq_ = getDefaultInstance().getDq();
    }

    @Override // com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKeyOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ByteString getCrt() {
        return this.crt_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCrt(com.google.crypto.tink.shaded.protobuf.ByteString value) {
        value.getClass();
        this.crt_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCrt() {
        this.crt_ = getDefaultInstance().getCrt();
    }

    public static com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey parseFrom(java.nio.ByteBuffer data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey parseFrom(java.nio.ByteBuffer data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey parseFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey parseFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey parseFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey parseFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) parseDelimitedFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey parseDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) parseDelimitedFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.Builder newBuilder(com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey prototype) {
        return DEFAULT_INSTANCE.createBuilder(prototype);
    }

    public static final class Builder extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder<com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey, com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.Builder> implements com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKeyOrBuilder {
        /* synthetic */ Builder(com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.AnonymousClass1 x0) {
            this();
        }

        private Builder() {
            super(com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.DEFAULT_INSTANCE);
        }

        @Override // com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKeyOrBuilder
        public int getVersion() {
            return ((com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) this.instance).getVersion();
        }

        public com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.Builder setVersion(int value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) this.instance).setVersion(value);
            return this;
        }

        public com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.Builder clearVersion() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) this.instance).clearVersion();
            return this;
        }

        @Override // com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKeyOrBuilder
        public boolean hasPublicKey() {
            return ((com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) this.instance).hasPublicKey();
        }

        @Override // com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKeyOrBuilder
        public com.google.crypto.tink.proto.RsaSsaPkcs1PublicKey getPublicKey() {
            return ((com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) this.instance).getPublicKey();
        }

        public com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.Builder setPublicKey(com.google.crypto.tink.proto.RsaSsaPkcs1PublicKey value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) this.instance).setPublicKey(value);
            return this;
        }

        public com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.Builder setPublicKey(com.google.crypto.tink.proto.RsaSsaPkcs1PublicKey.Builder builderForValue) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) this.instance).setPublicKey(builderForValue.build());
            return this;
        }

        public com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.Builder mergePublicKey(com.google.crypto.tink.proto.RsaSsaPkcs1PublicKey value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) this.instance).mergePublicKey(value);
            return this;
        }

        public com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.Builder clearPublicKey() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) this.instance).clearPublicKey();
            return this;
        }

        @Override // com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKeyOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ByteString getD() {
            return ((com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) this.instance).getD();
        }

        public com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.Builder setD(com.google.crypto.tink.shaded.protobuf.ByteString value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) this.instance).setD(value);
            return this;
        }

        public com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.Builder clearD() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) this.instance).clearD();
            return this;
        }

        @Override // com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKeyOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ByteString getP() {
            return ((com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) this.instance).getP();
        }

        public com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.Builder setP(com.google.crypto.tink.shaded.protobuf.ByteString value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) this.instance).setP(value);
            return this;
        }

        public com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.Builder clearP() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) this.instance).clearP();
            return this;
        }

        @Override // com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKeyOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ByteString getQ() {
            return ((com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) this.instance).getQ();
        }

        public com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.Builder setQ(com.google.crypto.tink.shaded.protobuf.ByteString value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) this.instance).setQ(value);
            return this;
        }

        public com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.Builder clearQ() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) this.instance).clearQ();
            return this;
        }

        @Override // com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKeyOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ByteString getDp() {
            return ((com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) this.instance).getDp();
        }

        public com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.Builder setDp(com.google.crypto.tink.shaded.protobuf.ByteString value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) this.instance).setDp(value);
            return this;
        }

        public com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.Builder clearDp() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) this.instance).clearDp();
            return this;
        }

        @Override // com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKeyOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ByteString getDq() {
            return ((com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) this.instance).getDq();
        }

        public com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.Builder setDq(com.google.crypto.tink.shaded.protobuf.ByteString value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) this.instance).setDq(value);
            return this;
        }

        public com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.Builder clearDq() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) this.instance).clearDq();
            return this;
        }

        @Override // com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKeyOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ByteString getCrt() {
            return ((com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) this.instance).getCrt();
        }

        public com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.Builder setCrt(com.google.crypto.tink.shaded.protobuf.ByteString value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) this.instance).setCrt(value);
            return this;
        }

        public com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.Builder clearCrt() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey) this.instance).clearCrt();
            return this;
        }
    }

    /* renamed from: com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey$1, reason: invalid class name */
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
        com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.AnonymousClass1 anonymousClass1 = null;
        switch (com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
            case 1:
                return new com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey();
            case 2:
                return new com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.Builder(anonymousClass1);
            case 3:
                java.lang.Object[] objects = {"version_", "publicKey_", "d_", "p_", "q_", "dp_", "dq_", "crt_"};
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0000\u0001\b\b\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n\u0004\n\u0005\n\u0006\n\u0007\n\b\n", objects);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey> parser = PARSER;
                if (parser == null) {
                    synchronized (com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.class) {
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
        com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey defaultInstance = new com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey();
        DEFAULT_INSTANCE = defaultInstance;
        com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.registerDefaultInstance(com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey.class, defaultInstance);
    }

    public static com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.RsaSsaPkcs1PrivateKey> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
