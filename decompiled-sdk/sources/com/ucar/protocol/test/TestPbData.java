package com.ucar.protocol.test;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class TestPbData {

    public interface TestUserDataOrBuilder extends com.google.protobuf.MessageLiteOrBuilder {
        int getAge();

        java.lang.String getEmail();

        com.google.protobuf.ByteString getEmailBytes();

        double getHeight();

        long getId();

        java.lang.String getUsername();

        com.google.protobuf.ByteString getUsernameBytes();

        float getWight();
    }

    private TestPbData() {
    }

    public static void registerAllExtensions(com.google.protobuf.ExtensionRegistryLite registry) {
    }

    public static final class TestUserData extends com.google.protobuf.GeneratedMessageLite<com.ucar.protocol.test.TestPbData.TestUserData, com.ucar.protocol.test.TestPbData.TestUserData.Builder> implements com.ucar.protocol.test.TestPbData.TestUserDataOrBuilder {
        public static final int AGE_FIELD_NUMBER = 4;
        private static final com.ucar.protocol.test.TestPbData.TestUserData DEFAULT_INSTANCE;
        public static final int EMAIL_FIELD_NUMBER = 3;
        public static final int HEIGHT_FIELD_NUMBER = 5;
        public static final int ID_FIELD_NUMBER = 1;
        private static volatile com.google.protobuf.Parser<com.ucar.protocol.test.TestPbData.TestUserData> PARSER = null;
        public static final int USERNAME_FIELD_NUMBER = 2;
        public static final int WIGHT_FIELD_NUMBER = 6;
        private int age_;
        private double height_;
        private long id_;
        private float wight_;
        private java.lang.String username_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        private java.lang.String email_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;

        private TestUserData() {
        }

        @Override // com.ucar.protocol.test.TestPbData.TestUserDataOrBuilder
        public long getId() {
            return this.id_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setId(long value) {
            this.id_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearId() {
            this.id_ = 0L;
        }

        @Override // com.ucar.protocol.test.TestPbData.TestUserDataOrBuilder
        public java.lang.String getUsername() {
            return this.username_;
        }

        @Override // com.ucar.protocol.test.TestPbData.TestUserDataOrBuilder
        public com.google.protobuf.ByteString getUsernameBytes() {
            return com.google.protobuf.ByteString.copyFromUtf8(this.username_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUsername(java.lang.String value) {
            value.getClass();
            this.username_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUsername() {
            this.username_ = getDefaultInstance().getUsername();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUsernameBytes(com.google.protobuf.ByteString value) {
            checkByteStringIsUtf8(value);
            this.username_ = value.toStringUtf8();
        }

        @Override // com.ucar.protocol.test.TestPbData.TestUserDataOrBuilder
        public java.lang.String getEmail() {
            return this.email_;
        }

        @Override // com.ucar.protocol.test.TestPbData.TestUserDataOrBuilder
        public com.google.protobuf.ByteString getEmailBytes() {
            return com.google.protobuf.ByteString.copyFromUtf8(this.email_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEmail(java.lang.String value) {
            value.getClass();
            this.email_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEmail() {
            this.email_ = getDefaultInstance().getEmail();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEmailBytes(com.google.protobuf.ByteString value) {
            checkByteStringIsUtf8(value);
            this.email_ = value.toStringUtf8();
        }

        @Override // com.ucar.protocol.test.TestPbData.TestUserDataOrBuilder
        public int getAge() {
            return this.age_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAge(int value) {
            this.age_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAge() {
            this.age_ = 0;
        }

        @Override // com.ucar.protocol.test.TestPbData.TestUserDataOrBuilder
        public double getHeight() {
            return this.height_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHeight(double value) {
            this.height_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHeight() {
            this.height_ = 0.0d;
        }

        @Override // com.ucar.protocol.test.TestPbData.TestUserDataOrBuilder
        public float getWight() {
            return this.wight_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWight(float value) {
            this.wight_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWight() {
            this.wight_ = 0.0f;
        }

        public static com.ucar.protocol.test.TestPbData.TestUserData parseFrom(java.nio.ByteBuffer data) throws com.google.protobuf.InvalidProtocolBufferException {
            return (com.ucar.protocol.test.TestPbData.TestUserData) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
        }

        public static com.ucar.protocol.test.TestPbData.TestUserData parseFrom(java.nio.ByteBuffer data, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.protobuf.InvalidProtocolBufferException {
            return (com.ucar.protocol.test.TestPbData.TestUserData) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static com.ucar.protocol.test.TestPbData.TestUserData parseFrom(com.google.protobuf.ByteString data) throws com.google.protobuf.InvalidProtocolBufferException {
            return (com.ucar.protocol.test.TestPbData.TestUserData) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
        }

        public static com.ucar.protocol.test.TestPbData.TestUserData parseFrom(com.google.protobuf.ByteString data, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.protobuf.InvalidProtocolBufferException {
            return (com.ucar.protocol.test.TestPbData.TestUserData) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static com.ucar.protocol.test.TestPbData.TestUserData parseFrom(byte[] data) throws com.google.protobuf.InvalidProtocolBufferException {
            return (com.ucar.protocol.test.TestPbData.TestUserData) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
        }

        public static com.ucar.protocol.test.TestPbData.TestUserData parseFrom(byte[] data, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.protobuf.InvalidProtocolBufferException {
            return (com.ucar.protocol.test.TestPbData.TestUserData) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static com.ucar.protocol.test.TestPbData.TestUserData parseFrom(java.io.InputStream input) throws java.io.IOException {
            return (com.ucar.protocol.test.TestPbData.TestUserData) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
        }

        public static com.ucar.protocol.test.TestPbData.TestUserData parseFrom(java.io.InputStream input, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return (com.ucar.protocol.test.TestPbData.TestUserData) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static com.ucar.protocol.test.TestPbData.TestUserData parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
            return (com.ucar.protocol.test.TestPbData.TestUserData) parseDelimitedFrom(DEFAULT_INSTANCE, input);
        }

        public static com.ucar.protocol.test.TestPbData.TestUserData parseDelimitedFrom(java.io.InputStream input, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return (com.ucar.protocol.test.TestPbData.TestUserData) parseDelimitedFrom(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static com.ucar.protocol.test.TestPbData.TestUserData parseFrom(com.google.protobuf.CodedInputStream input) throws java.io.IOException {
            return (com.ucar.protocol.test.TestPbData.TestUserData) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
        }

        public static com.ucar.protocol.test.TestPbData.TestUserData parseFrom(com.google.protobuf.CodedInputStream input, com.google.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return (com.ucar.protocol.test.TestPbData.TestUserData) com.google.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
        }

        public static com.ucar.protocol.test.TestPbData.TestUserData.Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static com.ucar.protocol.test.TestPbData.TestUserData.Builder newBuilder(com.ucar.protocol.test.TestPbData.TestUserData prototype) {
            return DEFAULT_INSTANCE.createBuilder(prototype);
        }

        public static final class Builder extends com.google.protobuf.GeneratedMessageLite.Builder<com.ucar.protocol.test.TestPbData.TestUserData, com.ucar.protocol.test.TestPbData.TestUserData.Builder> implements com.ucar.protocol.test.TestPbData.TestUserDataOrBuilder {
            /* synthetic */ Builder(com.ucar.protocol.test.TestPbData.AnonymousClass1 x0) {
                this();
            }

            private Builder() {
                super(com.ucar.protocol.test.TestPbData.TestUserData.DEFAULT_INSTANCE);
            }

            @Override // com.ucar.protocol.test.TestPbData.TestUserDataOrBuilder
            public long getId() {
                return ((com.ucar.protocol.test.TestPbData.TestUserData) this.instance).getId();
            }

            public com.ucar.protocol.test.TestPbData.TestUserData.Builder setId(long value) {
                copyOnWrite();
                ((com.ucar.protocol.test.TestPbData.TestUserData) this.instance).setId(value);
                return this;
            }

            public com.ucar.protocol.test.TestPbData.TestUserData.Builder clearId() {
                copyOnWrite();
                ((com.ucar.protocol.test.TestPbData.TestUserData) this.instance).clearId();
                return this;
            }

            @Override // com.ucar.protocol.test.TestPbData.TestUserDataOrBuilder
            public java.lang.String getUsername() {
                return ((com.ucar.protocol.test.TestPbData.TestUserData) this.instance).getUsername();
            }

            @Override // com.ucar.protocol.test.TestPbData.TestUserDataOrBuilder
            public com.google.protobuf.ByteString getUsernameBytes() {
                return ((com.ucar.protocol.test.TestPbData.TestUserData) this.instance).getUsernameBytes();
            }

            public com.ucar.protocol.test.TestPbData.TestUserData.Builder setUsername(java.lang.String value) {
                copyOnWrite();
                ((com.ucar.protocol.test.TestPbData.TestUserData) this.instance).setUsername(value);
                return this;
            }

            public com.ucar.protocol.test.TestPbData.TestUserData.Builder clearUsername() {
                copyOnWrite();
                ((com.ucar.protocol.test.TestPbData.TestUserData) this.instance).clearUsername();
                return this;
            }

            public com.ucar.protocol.test.TestPbData.TestUserData.Builder setUsernameBytes(com.google.protobuf.ByteString value) {
                copyOnWrite();
                ((com.ucar.protocol.test.TestPbData.TestUserData) this.instance).setUsernameBytes(value);
                return this;
            }

            @Override // com.ucar.protocol.test.TestPbData.TestUserDataOrBuilder
            public java.lang.String getEmail() {
                return ((com.ucar.protocol.test.TestPbData.TestUserData) this.instance).getEmail();
            }

            @Override // com.ucar.protocol.test.TestPbData.TestUserDataOrBuilder
            public com.google.protobuf.ByteString getEmailBytes() {
                return ((com.ucar.protocol.test.TestPbData.TestUserData) this.instance).getEmailBytes();
            }

            public com.ucar.protocol.test.TestPbData.TestUserData.Builder setEmail(java.lang.String value) {
                copyOnWrite();
                ((com.ucar.protocol.test.TestPbData.TestUserData) this.instance).setEmail(value);
                return this;
            }

            public com.ucar.protocol.test.TestPbData.TestUserData.Builder clearEmail() {
                copyOnWrite();
                ((com.ucar.protocol.test.TestPbData.TestUserData) this.instance).clearEmail();
                return this;
            }

            public com.ucar.protocol.test.TestPbData.TestUserData.Builder setEmailBytes(com.google.protobuf.ByteString value) {
                copyOnWrite();
                ((com.ucar.protocol.test.TestPbData.TestUserData) this.instance).setEmailBytes(value);
                return this;
            }

            @Override // com.ucar.protocol.test.TestPbData.TestUserDataOrBuilder
            public int getAge() {
                return ((com.ucar.protocol.test.TestPbData.TestUserData) this.instance).getAge();
            }

            public com.ucar.protocol.test.TestPbData.TestUserData.Builder setAge(int value) {
                copyOnWrite();
                ((com.ucar.protocol.test.TestPbData.TestUserData) this.instance).setAge(value);
                return this;
            }

            public com.ucar.protocol.test.TestPbData.TestUserData.Builder clearAge() {
                copyOnWrite();
                ((com.ucar.protocol.test.TestPbData.TestUserData) this.instance).clearAge();
                return this;
            }

            @Override // com.ucar.protocol.test.TestPbData.TestUserDataOrBuilder
            public double getHeight() {
                return ((com.ucar.protocol.test.TestPbData.TestUserData) this.instance).getHeight();
            }

            public com.ucar.protocol.test.TestPbData.TestUserData.Builder setHeight(double value) {
                copyOnWrite();
                ((com.ucar.protocol.test.TestPbData.TestUserData) this.instance).setHeight(value);
                return this;
            }

            public com.ucar.protocol.test.TestPbData.TestUserData.Builder clearHeight() {
                copyOnWrite();
                ((com.ucar.protocol.test.TestPbData.TestUserData) this.instance).clearHeight();
                return this;
            }

            @Override // com.ucar.protocol.test.TestPbData.TestUserDataOrBuilder
            public float getWight() {
                return ((com.ucar.protocol.test.TestPbData.TestUserData) this.instance).getWight();
            }

            public com.ucar.protocol.test.TestPbData.TestUserData.Builder setWight(float value) {
                copyOnWrite();
                ((com.ucar.protocol.test.TestPbData.TestUserData) this.instance).setWight(value);
                return this;
            }

            public com.ucar.protocol.test.TestPbData.TestUserData.Builder clearWight() {
                copyOnWrite();
                ((com.ucar.protocol.test.TestPbData.TestUserData) this.instance).clearWight();
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final java.lang.Object dynamicMethod(com.google.protobuf.GeneratedMessageLite.MethodToInvoke method, java.lang.Object arg0, java.lang.Object arg1) {
            com.ucar.protocol.test.TestPbData.AnonymousClass1 anonymousClass1 = null;
            switch (com.ucar.protocol.test.TestPbData.AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new com.ucar.protocol.test.TestPbData.TestUserData();
                case 2:
                    return new com.ucar.protocol.test.TestPbData.TestUserData.Builder(anonymousClass1);
                case 3:
                    java.lang.Object[] objects = {"id_", "username_", "email_", "age_", "height_", "wight_"};
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u0002\u0002Ȉ\u0003Ȉ\u0004\u0004\u0005\u0000\u0006\u0001", objects);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    com.google.protobuf.Parser<com.ucar.protocol.test.TestPbData.TestUserData> parser = PARSER;
                    if (parser == null) {
                        synchronized (com.ucar.protocol.test.TestPbData.TestUserData.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new com.google.protobuf.GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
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
            com.ucar.protocol.test.TestPbData.TestUserData defaultInstance = new com.ucar.protocol.test.TestPbData.TestUserData();
            DEFAULT_INSTANCE = defaultInstance;
            com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.ucar.protocol.test.TestPbData.TestUserData.class, defaultInstance);
        }

        public static com.ucar.protocol.test.TestPbData.TestUserData getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static com.google.protobuf.Parser<com.ucar.protocol.test.TestPbData.TestUserData> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* renamed from: com.ucar.protocol.test.TestPbData$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[com.google.protobuf.GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[com.google.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[com.google.protobuf.GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[com.google.protobuf.GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[com.google.protobuf.GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[com.google.protobuf.GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[com.google.protobuf.GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[com.google.protobuf.GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError e7) {
            }
        }
    }
}
