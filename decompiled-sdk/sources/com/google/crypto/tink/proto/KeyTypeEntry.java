package com.google.crypto.tink.proto;

@java.lang.Deprecated
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class KeyTypeEntry extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite<com.google.crypto.tink.proto.KeyTypeEntry, com.google.crypto.tink.proto.KeyTypeEntry.Builder> implements com.google.crypto.tink.proto.KeyTypeEntryOrBuilder {
    public static final int CATALOGUE_NAME_FIELD_NUMBER = 5;
    private static final com.google.crypto.tink.proto.KeyTypeEntry DEFAULT_INSTANCE;
    public static final int KEY_MANAGER_VERSION_FIELD_NUMBER = 3;
    public static final int NEW_KEY_ALLOWED_FIELD_NUMBER = 4;
    private static volatile com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.KeyTypeEntry> PARSER = null;
    public static final int PRIMITIVE_NAME_FIELD_NUMBER = 1;
    public static final int TYPE_URL_FIELD_NUMBER = 2;
    private int keyManagerVersion_;
    private boolean newKeyAllowed_;
    private java.lang.String primitiveName_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
    private java.lang.String typeUrl_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
    private java.lang.String catalogueName_ = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;

    private KeyTypeEntry() {
    }

    @Override // com.google.crypto.tink.proto.KeyTypeEntryOrBuilder
    public java.lang.String getPrimitiveName() {
        return this.primitiveName_;
    }

    @Override // com.google.crypto.tink.proto.KeyTypeEntryOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ByteString getPrimitiveNameBytes() {
        return com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8(this.primitiveName_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPrimitiveName(java.lang.String value) {
        value.getClass();
        this.primitiveName_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPrimitiveName() {
        this.primitiveName_ = getDefaultInstance().getPrimitiveName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPrimitiveNameBytes(com.google.crypto.tink.shaded.protobuf.ByteString value) {
        checkByteStringIsUtf8(value);
        this.primitiveName_ = value.toStringUtf8();
    }

    @Override // com.google.crypto.tink.proto.KeyTypeEntryOrBuilder
    public java.lang.String getTypeUrl() {
        return this.typeUrl_;
    }

    @Override // com.google.crypto.tink.proto.KeyTypeEntryOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ByteString getTypeUrlBytes() {
        return com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8(this.typeUrl_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypeUrl(java.lang.String value) {
        value.getClass();
        this.typeUrl_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTypeUrl() {
        this.typeUrl_ = getDefaultInstance().getTypeUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypeUrlBytes(com.google.crypto.tink.shaded.protobuf.ByteString value) {
        checkByteStringIsUtf8(value);
        this.typeUrl_ = value.toStringUtf8();
    }

    @Override // com.google.crypto.tink.proto.KeyTypeEntryOrBuilder
    public int getKeyManagerVersion() {
        return this.keyManagerVersion_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKeyManagerVersion(int value) {
        this.keyManagerVersion_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearKeyManagerVersion() {
        this.keyManagerVersion_ = 0;
    }

    @Override // com.google.crypto.tink.proto.KeyTypeEntryOrBuilder
    public boolean getNewKeyAllowed() {
        return this.newKeyAllowed_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNewKeyAllowed(boolean value) {
        this.newKeyAllowed_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNewKeyAllowed() {
        this.newKeyAllowed_ = false;
    }

    @Override // com.google.crypto.tink.proto.KeyTypeEntryOrBuilder
    public java.lang.String getCatalogueName() {
        return this.catalogueName_;
    }

    @Override // com.google.crypto.tink.proto.KeyTypeEntryOrBuilder
    public com.google.crypto.tink.shaded.protobuf.ByteString getCatalogueNameBytes() {
        return com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8(this.catalogueName_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCatalogueName(java.lang.String value) {
        value.getClass();
        this.catalogueName_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCatalogueName() {
        this.catalogueName_ = getDefaultInstance().getCatalogueName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCatalogueNameBytes(com.google.crypto.tink.shaded.protobuf.ByteString value) {
        checkByteStringIsUtf8(value);
        this.catalogueName_ = value.toStringUtf8();
    }

    public static com.google.crypto.tink.proto.KeyTypeEntry parseFrom(java.nio.ByteBuffer data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.KeyTypeEntry) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.KeyTypeEntry parseFrom(java.nio.ByteBuffer data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.KeyTypeEntry) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.KeyTypeEntry parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.KeyTypeEntry) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.KeyTypeEntry parseFrom(com.google.crypto.tink.shaded.protobuf.ByteString data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.KeyTypeEntry) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.KeyTypeEntry parseFrom(byte[] data) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.KeyTypeEntry) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
    }

    public static com.google.crypto.tink.proto.KeyTypeEntry parseFrom(byte[] data, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
        return (com.google.crypto.tink.proto.KeyTypeEntry) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.KeyTypeEntry parseFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.KeyTypeEntry) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.KeyTypeEntry parseFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.KeyTypeEntry) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.KeyTypeEntry parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.KeyTypeEntry) parseDelimitedFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.KeyTypeEntry parseDelimitedFrom(java.io.InputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.KeyTypeEntry) parseDelimitedFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.KeyTypeEntry parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input) throws java.io.IOException {
        return (com.google.crypto.tink.proto.KeyTypeEntry) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input);
    }

    public static com.google.crypto.tink.proto.KeyTypeEntry parseFrom(com.google.crypto.tink.shaded.protobuf.CodedInputStream input, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
        return (com.google.crypto.tink.proto.KeyTypeEntry) com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static com.google.crypto.tink.proto.KeyTypeEntry.Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static com.google.crypto.tink.proto.KeyTypeEntry.Builder newBuilder(com.google.crypto.tink.proto.KeyTypeEntry prototype) {
        return DEFAULT_INSTANCE.createBuilder(prototype);
    }

    public static final class Builder extends com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder<com.google.crypto.tink.proto.KeyTypeEntry, com.google.crypto.tink.proto.KeyTypeEntry.Builder> implements com.google.crypto.tink.proto.KeyTypeEntryOrBuilder {
        /* synthetic */ Builder(com.google.crypto.tink.proto.KeyTypeEntry.AnonymousClass1 x0) {
            this();
        }

        private Builder() {
            super(com.google.crypto.tink.proto.KeyTypeEntry.DEFAULT_INSTANCE);
        }

        @Override // com.google.crypto.tink.proto.KeyTypeEntryOrBuilder
        public java.lang.String getPrimitiveName() {
            return ((com.google.crypto.tink.proto.KeyTypeEntry) this.instance).getPrimitiveName();
        }

        @Override // com.google.crypto.tink.proto.KeyTypeEntryOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ByteString getPrimitiveNameBytes() {
            return ((com.google.crypto.tink.proto.KeyTypeEntry) this.instance).getPrimitiveNameBytes();
        }

        public com.google.crypto.tink.proto.KeyTypeEntry.Builder setPrimitiveName(java.lang.String value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeyTypeEntry) this.instance).setPrimitiveName(value);
            return this;
        }

        public com.google.crypto.tink.proto.KeyTypeEntry.Builder clearPrimitiveName() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeyTypeEntry) this.instance).clearPrimitiveName();
            return this;
        }

        public com.google.crypto.tink.proto.KeyTypeEntry.Builder setPrimitiveNameBytes(com.google.crypto.tink.shaded.protobuf.ByteString value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeyTypeEntry) this.instance).setPrimitiveNameBytes(value);
            return this;
        }

        @Override // com.google.crypto.tink.proto.KeyTypeEntryOrBuilder
        public java.lang.String getTypeUrl() {
            return ((com.google.crypto.tink.proto.KeyTypeEntry) this.instance).getTypeUrl();
        }

        @Override // com.google.crypto.tink.proto.KeyTypeEntryOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ByteString getTypeUrlBytes() {
            return ((com.google.crypto.tink.proto.KeyTypeEntry) this.instance).getTypeUrlBytes();
        }

        public com.google.crypto.tink.proto.KeyTypeEntry.Builder setTypeUrl(java.lang.String value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeyTypeEntry) this.instance).setTypeUrl(value);
            return this;
        }

        public com.google.crypto.tink.proto.KeyTypeEntry.Builder clearTypeUrl() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeyTypeEntry) this.instance).clearTypeUrl();
            return this;
        }

        public com.google.crypto.tink.proto.KeyTypeEntry.Builder setTypeUrlBytes(com.google.crypto.tink.shaded.protobuf.ByteString value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeyTypeEntry) this.instance).setTypeUrlBytes(value);
            return this;
        }

        @Override // com.google.crypto.tink.proto.KeyTypeEntryOrBuilder
        public int getKeyManagerVersion() {
            return ((com.google.crypto.tink.proto.KeyTypeEntry) this.instance).getKeyManagerVersion();
        }

        public com.google.crypto.tink.proto.KeyTypeEntry.Builder setKeyManagerVersion(int value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeyTypeEntry) this.instance).setKeyManagerVersion(value);
            return this;
        }

        public com.google.crypto.tink.proto.KeyTypeEntry.Builder clearKeyManagerVersion() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeyTypeEntry) this.instance).clearKeyManagerVersion();
            return this;
        }

        @Override // com.google.crypto.tink.proto.KeyTypeEntryOrBuilder
        public boolean getNewKeyAllowed() {
            return ((com.google.crypto.tink.proto.KeyTypeEntry) this.instance).getNewKeyAllowed();
        }

        public com.google.crypto.tink.proto.KeyTypeEntry.Builder setNewKeyAllowed(boolean value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeyTypeEntry) this.instance).setNewKeyAllowed(value);
            return this;
        }

        public com.google.crypto.tink.proto.KeyTypeEntry.Builder clearNewKeyAllowed() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeyTypeEntry) this.instance).clearNewKeyAllowed();
            return this;
        }

        @Override // com.google.crypto.tink.proto.KeyTypeEntryOrBuilder
        public java.lang.String getCatalogueName() {
            return ((com.google.crypto.tink.proto.KeyTypeEntry) this.instance).getCatalogueName();
        }

        @Override // com.google.crypto.tink.proto.KeyTypeEntryOrBuilder
        public com.google.crypto.tink.shaded.protobuf.ByteString getCatalogueNameBytes() {
            return ((com.google.crypto.tink.proto.KeyTypeEntry) this.instance).getCatalogueNameBytes();
        }

        public com.google.crypto.tink.proto.KeyTypeEntry.Builder setCatalogueName(java.lang.String value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeyTypeEntry) this.instance).setCatalogueName(value);
            return this;
        }

        public com.google.crypto.tink.proto.KeyTypeEntry.Builder clearCatalogueName() {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeyTypeEntry) this.instance).clearCatalogueName();
            return this;
        }

        public com.google.crypto.tink.proto.KeyTypeEntry.Builder setCatalogueNameBytes(com.google.crypto.tink.shaded.protobuf.ByteString value) {
            copyOnWrite();
            ((com.google.crypto.tink.proto.KeyTypeEntry) this.instance).setCatalogueNameBytes(value);
            return this;
        }
    }

    /* renamed from: com.google.crypto.tink.proto.KeyTypeEntry$1, reason: invalid class name */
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
        com.google.crypto.tink.proto.KeyTypeEntry.AnonymousClass1 anonymousClass1 = null;
        switch (com.google.crypto.tink.proto.KeyTypeEntry.AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
            case 1:
                return new com.google.crypto.tink.proto.KeyTypeEntry();
            case 2:
                return new com.google.crypto.tink.proto.KeyTypeEntry.Builder(anonymousClass1);
            case 3:
                java.lang.Object[] objects = {"primitiveName_", "typeUrl_", "keyManagerVersion_", "newKeyAllowed_", "catalogueName_"};
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u000b\u0004\u0007\u0005Ȉ", objects);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.KeyTypeEntry> parser = PARSER;
                if (parser == null) {
                    synchronized (com.google.crypto.tink.proto.KeyTypeEntry.class) {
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
        com.google.crypto.tink.proto.KeyTypeEntry defaultInstance = new com.google.crypto.tink.proto.KeyTypeEntry();
        DEFAULT_INSTANCE = defaultInstance;
        com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.registerDefaultInstance(com.google.crypto.tink.proto.KeyTypeEntry.class, defaultInstance);
    }

    public static com.google.crypto.tink.proto.KeyTypeEntry getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static com.google.crypto.tink.shaded.protobuf.Parser<com.google.crypto.tink.proto.KeyTypeEntry> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
