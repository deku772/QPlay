package com.google.crypto.tink.integration.android;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class AndroidKeysetManager {
    private static final java.lang.String TAG = com.google.crypto.tink.integration.android.AndroidKeysetManager.class.getSimpleName();
    private com.google.crypto.tink.KeysetManager keysetManager;
    private final com.google.crypto.tink.Aead masterKey;
    private final com.google.crypto.tink.KeysetWriter writer;

    /* synthetic */ AndroidKeysetManager(com.google.crypto.tink.integration.android.AndroidKeysetManager.Builder x0, com.google.crypto.tink.integration.android.AndroidKeysetManager.AnonymousClass1 x1) throws java.security.GeneralSecurityException, java.io.IOException {
        this(x0);
    }

    private AndroidKeysetManager(com.google.crypto.tink.integration.android.AndroidKeysetManager.Builder builder) throws java.security.GeneralSecurityException, java.io.IOException {
        this.writer = builder.writer;
        this.masterKey = builder.masterKey;
        this.keysetManager = builder.keysetManager;
    }

    public static final class Builder {
        private com.google.crypto.tink.KeysetManager keysetManager;
        private com.google.crypto.tink.KeysetReader reader = null;
        private com.google.crypto.tink.KeysetWriter writer = null;
        private java.lang.String masterKeyUri = null;
        private com.google.crypto.tink.Aead masterKey = null;
        private boolean useKeystore = true;
        private com.google.crypto.tink.KeyTemplate keyTemplate = null;
        private java.security.KeyStore keyStore = null;

        public com.google.crypto.tink.integration.android.AndroidKeysetManager.Builder withSharedPref(android.content.Context context, java.lang.String keysetName, java.lang.String prefFileName) throws java.io.IOException {
            if (context == null) {
                throw new java.lang.IllegalArgumentException("need an Android context");
            }
            if (keysetName == null) {
                throw new java.lang.IllegalArgumentException("need a keyset name");
            }
            this.reader = new com.google.crypto.tink.integration.android.SharedPrefKeysetReader(context, keysetName, prefFileName);
            this.writer = new com.google.crypto.tink.integration.android.SharedPrefKeysetWriter(context, keysetName, prefFileName);
            return this;
        }

        public com.google.crypto.tink.integration.android.AndroidKeysetManager.Builder withMasterKeyUri(java.lang.String val) {
            if (!val.startsWith(com.google.crypto.tink.integration.android.AndroidKeystoreKmsClient.PREFIX)) {
                throw new java.lang.IllegalArgumentException("key URI must start with android-keystore://");
            }
            if (!this.useKeystore) {
                throw new java.lang.IllegalArgumentException("cannot call withMasterKeyUri() after calling doNotUseKeystore()");
            }
            this.masterKeyUri = val;
            return this;
        }

        @java.lang.Deprecated
        public com.google.crypto.tink.integration.android.AndroidKeysetManager.Builder withKeyTemplate(com.google.crypto.tink.proto.KeyTemplate val) {
            this.keyTemplate = com.google.crypto.tink.KeyTemplate.create(val.getTypeUrl(), val.getValue().toByteArray(), com.google.crypto.tink.integration.android.AndroidKeysetManager.fromProto(val.getOutputPrefixType()));
            return this;
        }

        public com.google.crypto.tink.integration.android.AndroidKeysetManager.Builder withKeyTemplate(com.google.crypto.tink.KeyTemplate val) {
            this.keyTemplate = val;
            return this;
        }

        @java.lang.Deprecated
        public com.google.crypto.tink.integration.android.AndroidKeysetManager.Builder doNotUseKeystore() {
            this.masterKeyUri = null;
            this.useKeystore = false;
            return this;
        }

        com.google.crypto.tink.integration.android.AndroidKeysetManager.Builder withKeyStore(java.security.KeyStore val) {
            this.keyStore = val;
            return this;
        }

        public synchronized com.google.crypto.tink.integration.android.AndroidKeysetManager build() throws java.security.GeneralSecurityException, java.io.IOException {
            if (this.masterKeyUri != null) {
                this.masterKey = readOrGenerateNewMasterKey();
            }
            this.keysetManager = readOrGenerateNewKeyset();
            return new com.google.crypto.tink.integration.android.AndroidKeysetManager(this, null);
        }

        private com.google.crypto.tink.Aead readOrGenerateNewMasterKey() throws java.security.GeneralSecurityException {
            com.google.crypto.tink.integration.android.AndroidKeystoreKmsClient client;
            if (!com.google.crypto.tink.integration.android.AndroidKeysetManager.isAtLeastM()) {
                android.util.Log.w(com.google.crypto.tink.integration.android.AndroidKeysetManager.TAG, "Android Keystore requires at least Android M");
                return null;
            }
            if (this.keyStore != null) {
                client = new com.google.crypto.tink.integration.android.AndroidKeystoreKmsClient.Builder().setKeyStore(this.keyStore).build();
            } else {
                client = new com.google.crypto.tink.integration.android.AndroidKeystoreKmsClient();
            }
            boolean existed = client.hasKey(this.masterKeyUri);
            if (!existed) {
                try {
                    com.google.crypto.tink.integration.android.AndroidKeystoreKmsClient.generateNewAeadKey(this.masterKeyUri);
                } catch (java.security.GeneralSecurityException | java.security.ProviderException ex) {
                    android.util.Log.w(com.google.crypto.tink.integration.android.AndroidKeysetManager.TAG, "cannot use Android Keystore, it'll be disabled", ex);
                    return null;
                }
            }
            try {
                return client.getAead(this.masterKeyUri);
            } catch (java.security.GeneralSecurityException | java.security.ProviderException ex2) {
                if (!existed) {
                    android.util.Log.w(com.google.crypto.tink.integration.android.AndroidKeysetManager.TAG, "cannot use Android Keystore, it'll be disabled", ex2);
                    return null;
                }
                throw new java.security.KeyStoreException(java.lang.String.format("the master key %s exists but is unusable", this.masterKeyUri), ex2);
            }
        }

        private com.google.crypto.tink.KeysetManager readOrGenerateNewKeyset() throws java.security.GeneralSecurityException, java.io.IOException {
            try {
                return read();
            } catch (java.io.FileNotFoundException ex) {
                android.util.Log.i(com.google.crypto.tink.integration.android.AndroidKeysetManager.TAG, "keyset not found, will generate a new one", ex);
                if (this.keyTemplate != null) {
                    com.google.crypto.tink.KeysetManager manager = com.google.crypto.tink.KeysetManager.withEmptyKeyset().add(this.keyTemplate);
                    int keyId = manager.getKeysetHandle().getKeysetInfo().getKeyInfo(0).getKeyId();
                    com.google.crypto.tink.KeysetManager manager2 = manager.setPrimary(keyId);
                    if (this.masterKey != null) {
                        manager2.getKeysetHandle().write(this.writer, this.masterKey);
                    } else {
                        com.google.crypto.tink.CleartextKeysetHandle.write(manager2.getKeysetHandle(), this.writer);
                    }
                    return manager2;
                }
                throw new java.security.GeneralSecurityException("cannot read or generate keyset");
            }
        }

        private com.google.crypto.tink.KeysetManager read() throws java.security.GeneralSecurityException, java.io.IOException {
            com.google.crypto.tink.Aead aead = this.masterKey;
            if (aead != null) {
                try {
                    return com.google.crypto.tink.KeysetManager.withKeysetHandle(com.google.crypto.tink.KeysetHandle.read(this.reader, aead));
                } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException | java.security.GeneralSecurityException ex) {
                    android.util.Log.w(com.google.crypto.tink.integration.android.AndroidKeysetManager.TAG, "cannot decrypt keyset: ", ex);
                }
            }
            return com.google.crypto.tink.KeysetManager.withKeysetHandle(com.google.crypto.tink.CleartextKeysetHandle.read(this.reader));
        }
    }

    public synchronized com.google.crypto.tink.KeysetHandle getKeysetHandle() throws java.security.GeneralSecurityException {
        return this.keysetManager.getKeysetHandle();
    }

    @java.lang.Deprecated
    public synchronized com.google.crypto.tink.integration.android.AndroidKeysetManager rotate(com.google.crypto.tink.proto.KeyTemplate keyTemplate) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.KeysetManager keysetManagerRotate = this.keysetManager.rotate(keyTemplate);
        this.keysetManager = keysetManagerRotate;
        write(keysetManagerRotate);
        return this;
    }

    @java.lang.Deprecated
    public synchronized com.google.crypto.tink.integration.android.AndroidKeysetManager add(com.google.crypto.tink.proto.KeyTemplate keyTemplate) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.KeysetManager keysetManagerAdd = this.keysetManager.add(keyTemplate);
        this.keysetManager = keysetManagerAdd;
        write(keysetManagerAdd);
        return this;
    }

    public synchronized com.google.crypto.tink.integration.android.AndroidKeysetManager add(com.google.crypto.tink.KeyTemplate keyTemplate) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.KeysetManager keysetManagerAdd = this.keysetManager.add(keyTemplate);
        this.keysetManager = keysetManagerAdd;
        write(keysetManagerAdd);
        return this;
    }

    public synchronized com.google.crypto.tink.integration.android.AndroidKeysetManager setPrimary(int keyId) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.KeysetManager primary = this.keysetManager.setPrimary(keyId);
        this.keysetManager = primary;
        write(primary);
        return this;
    }

    @java.lang.Deprecated
    public synchronized com.google.crypto.tink.integration.android.AndroidKeysetManager promote(int keyId) throws java.security.GeneralSecurityException {
        return setPrimary(keyId);
    }

    public synchronized com.google.crypto.tink.integration.android.AndroidKeysetManager enable(int keyId) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.KeysetManager keysetManagerEnable = this.keysetManager.enable(keyId);
        this.keysetManager = keysetManagerEnable;
        write(keysetManagerEnable);
        return this;
    }

    public synchronized com.google.crypto.tink.integration.android.AndroidKeysetManager disable(int keyId) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.KeysetManager keysetManagerDisable = this.keysetManager.disable(keyId);
        this.keysetManager = keysetManagerDisable;
        write(keysetManagerDisable);
        return this;
    }

    public synchronized com.google.crypto.tink.integration.android.AndroidKeysetManager delete(int keyId) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.KeysetManager keysetManagerDelete = this.keysetManager.delete(keyId);
        this.keysetManager = keysetManagerDelete;
        write(keysetManagerDelete);
        return this;
    }

    public synchronized com.google.crypto.tink.integration.android.AndroidKeysetManager destroy(int keyId) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.KeysetManager keysetManagerDestroy = this.keysetManager.destroy(keyId);
        this.keysetManager = keysetManagerDestroy;
        write(keysetManagerDestroy);
        return this;
    }

    public synchronized boolean isUsingKeystore() {
        return shouldUseKeystore();
    }

    private void write(com.google.crypto.tink.KeysetManager manager) throws java.security.GeneralSecurityException {
        try {
            if (shouldUseKeystore()) {
                manager.getKeysetHandle().write(this.writer, this.masterKey);
            } else {
                com.google.crypto.tink.CleartextKeysetHandle.write(manager.getKeysetHandle(), this.writer);
            }
        } catch (java.io.IOException e) {
            throw new java.security.GeneralSecurityException(e);
        }
    }

    private boolean shouldUseKeystore() {
        return this.masterKey != null && isAtLeastM();
    }

    /* renamed from: com.google.crypto.tink.integration.android.AndroidKeysetManager$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$crypto$tink$proto$OutputPrefixType;

        static {
            int[] iArr = new int[com.google.crypto.tink.proto.OutputPrefixType.values().length];
            $SwitchMap$com$google$crypto$tink$proto$OutputPrefixType = iArr;
            try {
                iArr[com.google.crypto.tink.proto.OutputPrefixType.TINK.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$OutputPrefixType[com.google.crypto.tink.proto.OutputPrefixType.LEGACY.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$OutputPrefixType[com.google.crypto.tink.proto.OutputPrefixType.RAW.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$OutputPrefixType[com.google.crypto.tink.proto.OutputPrefixType.CRUNCHY.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError e4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.KeyTemplate.OutputPrefixType fromProto(com.google.crypto.tink.proto.OutputPrefixType outputPrefixType) {
        int i = com.google.crypto.tink.integration.android.AndroidKeysetManager.AnonymousClass1.$SwitchMap$com$google$crypto$tink$proto$OutputPrefixType[outputPrefixType.ordinal()];
        if (i == 1) {
            return com.google.crypto.tink.KeyTemplate.OutputPrefixType.TINK;
        }
        if (i == 2) {
            return com.google.crypto.tink.KeyTemplate.OutputPrefixType.LEGACY;
        }
        if (i == 3) {
            return com.google.crypto.tink.KeyTemplate.OutputPrefixType.RAW;
        }
        if (i == 4) {
            return com.google.crypto.tink.KeyTemplate.OutputPrefixType.CRUNCHY;
        }
        throw new java.lang.IllegalArgumentException("Unknown output prefix type");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isAtLeastM() {
        return android.os.Build.VERSION.SDK_INT >= 23;
    }
}
