package com.google.crypto.tink.integration.android;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class AndroidKeystoreKmsClient implements com.google.crypto.tink.KmsClient {
    public static final java.lang.String PREFIX = "android-keystore://";
    private static final java.lang.String TAG = com.google.crypto.tink.integration.android.AndroidKeystoreKmsClient.class.getSimpleName();
    private static final int WAIT_TIME_MILLISECONDS_BEFORE_RETRY = 20;
    private java.security.KeyStore keyStore;
    private final java.lang.String keyUri;

    public AndroidKeystoreKmsClient() throws java.security.GeneralSecurityException {
        this(new com.google.crypto.tink.integration.android.AndroidKeystoreKmsClient.Builder());
    }

    @java.lang.Deprecated
    public AndroidKeystoreKmsClient(java.lang.String uri) {
        this(new com.google.crypto.tink.integration.android.AndroidKeystoreKmsClient.Builder().setKeyUri(uri));
    }

    private AndroidKeystoreKmsClient(com.google.crypto.tink.integration.android.AndroidKeystoreKmsClient.Builder builder) {
        this.keyUri = builder.keyUri;
        this.keyStore = builder.keyStore;
    }

    public static final class Builder {
        java.security.KeyStore keyStore;
        java.lang.String keyUri = null;

        public Builder() throws java.security.NoSuchAlgorithmException, java.io.IOException, java.security.KeyStoreException, java.security.cert.CertificateException {
            this.keyStore = null;
            if (!com.google.crypto.tink.integration.android.AndroidKeystoreKmsClient.isAtLeastM()) {
                throw new java.lang.IllegalStateException("need Android Keystore on Android M or newer");
            }
            try {
                java.security.KeyStore keyStore = java.security.KeyStore.getInstance("AndroidKeyStore");
                this.keyStore = keyStore;
                keyStore.load(null);
            } catch (java.io.IOException | java.security.GeneralSecurityException ex) {
                throw new java.lang.IllegalStateException(ex);
            }
        }

        public com.google.crypto.tink.integration.android.AndroidKeystoreKmsClient.Builder setKeyUri(java.lang.String val) {
            if (val == null || !val.toLowerCase(java.util.Locale.US).startsWith(com.google.crypto.tink.integration.android.AndroidKeystoreKmsClient.PREFIX)) {
                throw new java.lang.IllegalArgumentException("val must start with android-keystore://");
            }
            this.keyUri = val;
            return this;
        }

        public com.google.crypto.tink.integration.android.AndroidKeystoreKmsClient.Builder setKeyStore(java.security.KeyStore val) {
            if (val == null) {
                throw new java.lang.IllegalArgumentException("val cannot be null");
            }
            this.keyStore = val;
            return this;
        }

        public com.google.crypto.tink.integration.android.AndroidKeystoreKmsClient build() {
            return new com.google.crypto.tink.integration.android.AndroidKeystoreKmsClient(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0021  */
    @Override // com.google.crypto.tink.KmsClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean doesSupport(java.lang.String r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.lang.String r0 = r3.keyUri     // Catch: java.lang.Throwable -> L24
            r1 = 1
            if (r0 == 0) goto Le
            boolean r0 = r0.equals(r4)     // Catch: java.lang.Throwable -> L24
            if (r0 == 0) goto Le
            monitor-exit(r3)
            return r1
        Le:
            java.lang.String r0 = r3.keyUri     // Catch: java.lang.Throwable -> L24
            if (r0 != 0) goto L21
            java.util.Locale r0 = java.util.Locale.US     // Catch: java.lang.Throwable -> L24
            java.lang.String r0 = r4.toLowerCase(r0)     // Catch: java.lang.Throwable -> L24
            java.lang.String r2 = "android-keystore://"
            boolean r0 = r0.startsWith(r2)     // Catch: java.lang.Throwable -> L24
            if (r0 == 0) goto L21
            goto L22
        L21:
            r1 = 0
        L22:
            monitor-exit(r3)
            return r1
        L24:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.integration.android.AndroidKeystoreKmsClient.doesSupport(java.lang.String):boolean");
    }

    @Override // com.google.crypto.tink.KmsClient
    public com.google.crypto.tink.KmsClient withCredentials(java.lang.String unused) throws java.security.GeneralSecurityException {
        return new com.google.crypto.tink.integration.android.AndroidKeystoreKmsClient();
    }

    @Override // com.google.crypto.tink.KmsClient
    public com.google.crypto.tink.KmsClient withDefaultCredentials() throws java.security.GeneralSecurityException {
        return new com.google.crypto.tink.integration.android.AndroidKeystoreKmsClient();
    }

    @Override // com.google.crypto.tink.KmsClient
    public synchronized com.google.crypto.tink.Aead getAead(java.lang.String uri) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Aead aead;
        java.lang.String str = this.keyUri;
        if (str != null && !str.equals(uri)) {
            throw new java.security.GeneralSecurityException(java.lang.String.format("this client is bound to %s, cannot load keys bound to %s", this.keyUri, uri));
        }
        aead = new com.google.crypto.tink.integration.android.AndroidKeystoreAesGcm(com.google.crypto.tink.subtle.Validators.validateKmsKeyUriAndRemovePrefix(PREFIX, uri), this.keyStore);
        return validateAead(aead);
    }

    public synchronized void deleteKey(java.lang.String keyUri) throws java.security.GeneralSecurityException {
        java.lang.String keyId = com.google.crypto.tink.subtle.Validators.validateKmsKeyUriAndRemovePrefix(PREFIX, keyUri);
        this.keyStore.deleteEntry(keyId);
    }

    synchronized boolean hasKey(java.lang.String keyUri) throws java.security.GeneralSecurityException {
        java.lang.String keyId;
        keyId = com.google.crypto.tink.subtle.Validators.validateKmsKeyUriAndRemovePrefix(PREFIX, keyUri);
        try {
        } catch (java.lang.NullPointerException e) {
            android.util.Log.w(TAG, "Keystore is temporarily unavailable, wait 20ms, reinitialize Keystore and try again.");
            try {
                java.lang.Thread.sleep(20L);
                java.security.KeyStore keyStore = java.security.KeyStore.getInstance("AndroidKeyStore");
                this.keyStore = keyStore;
                keyStore.load(null);
            } catch (java.io.IOException ex2) {
                throw new java.security.GeneralSecurityException(ex2);
            } catch (java.lang.InterruptedException e2) {
            }
            return this.keyStore.containsAlias(keyId);
        }
        return this.keyStore.containsAlias(keyId);
    }

    public static com.google.crypto.tink.Aead getOrGenerateNewAeadKey(java.lang.String keyUri) throws java.security.GeneralSecurityException, java.io.IOException {
        com.google.crypto.tink.integration.android.AndroidKeystoreKmsClient client = new com.google.crypto.tink.integration.android.AndroidKeystoreKmsClient();
        if (!client.hasKey(keyUri)) {
            android.util.Log.i(TAG, java.lang.String.format("key URI %s doesn't exist, generating a new one", keyUri));
            generateNewAeadKey(keyUri);
        }
        return client.getAead(keyUri);
    }

    public static void generateNewAeadKey(java.lang.String keyUri) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.integration.android.AndroidKeystoreKmsClient client = new com.google.crypto.tink.integration.android.AndroidKeystoreKmsClient();
        if (client.hasKey(keyUri)) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format("cannot generate a new key %s because it already exists; please delete it with deleteKey() and try again", keyUri));
        }
        java.lang.String keyId = com.google.crypto.tink.subtle.Validators.validateKmsKeyUriAndRemovePrefix(PREFIX, keyUri);
        javax.crypto.KeyGenerator keyGenerator = javax.crypto.KeyGenerator.getInstance("AES", "AndroidKeyStore");
        android.security.keystore.KeyGenParameterSpec spec = new android.security.keystore.KeyGenParameterSpec.Builder(keyId, 3).setKeySize(256).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build();
        keyGenerator.init(spec);
        keyGenerator.generateKey();
    }

    private static com.google.crypto.tink.Aead validateAead(com.google.crypto.tink.Aead aead) throws java.security.GeneralSecurityException {
        byte[] message = com.google.crypto.tink.subtle.Random.randBytes(10);
        byte[] aad = new byte[0];
        byte[] ciphertext = aead.encrypt(message, aad);
        byte[] decrypted = aead.decrypt(ciphertext, aad);
        if (!java.util.Arrays.equals(message, decrypted)) {
            throw new java.security.KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");
        }
        return aead;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isAtLeastM() {
        return android.os.Build.VERSION.SDK_INT >= 23;
    }
}
