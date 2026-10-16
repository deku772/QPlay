package com.google.crypto.tink.integration.android;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class AndroidKeystoreAesGcm implements com.google.crypto.tink.Aead {
    private static final int IV_SIZE_IN_BYTES = 12;
    private static final int MAX_WAIT_TIME_MILLISECONDS_BEFORE_RETRY = 100;
    private static final java.lang.String TAG = com.google.crypto.tink.integration.android.AndroidKeystoreAesGcm.class.getSimpleName();
    private static final int TAG_SIZE_IN_BYTES = 16;
    private final javax.crypto.SecretKey key;

    public AndroidKeystoreAesGcm(java.lang.String keyId) throws java.security.GeneralSecurityException, java.io.IOException {
        java.security.KeyStore keyStore = java.security.KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        javax.crypto.SecretKey secretKey = (javax.crypto.SecretKey) keyStore.getKey(keyId, null);
        this.key = secretKey;
        if (secretKey == null) {
            throw new java.security.InvalidKeyException("Keystore cannot load the key with ID: " + keyId);
        }
    }

    AndroidKeystoreAesGcm(java.lang.String keyId, java.security.KeyStore keyStore) throws java.security.GeneralSecurityException {
        javax.crypto.SecretKey secretKey = (javax.crypto.SecretKey) keyStore.getKey(keyId, null);
        this.key = secretKey;
        if (secretKey == null) {
            throw new java.security.InvalidKeyException("Keystore cannot load the key with ID: " + keyId);
        }
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] encrypt(final byte[] plaintext, final byte[] aad) throws java.security.GeneralSecurityException, java.lang.InterruptedException {
        try {
            return encryptInternal(plaintext, aad);
        } catch (java.security.GeneralSecurityException | java.security.ProviderException ex) {
            android.util.Log.w(TAG, "encountered a potentially transient KeyStore error, will wait and retry", ex);
            sleep();
            return encryptInternal(plaintext, aad);
        }
    }

    private byte[] encryptInternal(final byte[] plaintext, final byte[] aad) throws java.security.GeneralSecurityException {
        if (plaintext.length > 2147483619) {
            throw new java.security.GeneralSecurityException("plaintext too long");
        }
        byte[] ciphertext = new byte[plaintext.length + 12 + 16];
        javax.crypto.Cipher cipher = javax.crypto.Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, this.key);
        cipher.updateAAD(aad);
        cipher.doFinal(plaintext, 0, plaintext.length, ciphertext, 12);
        java.lang.System.arraycopy(cipher.getIV(), 0, ciphertext, 0, 12);
        return ciphertext;
    }

    @Override // com.google.crypto.tink.Aead
    public byte[] decrypt(final byte[] ciphertext, final byte[] aad) throws java.security.GeneralSecurityException, java.lang.InterruptedException {
        try {
            return decryptInternal(ciphertext, aad);
        } catch (java.security.GeneralSecurityException | java.security.ProviderException ex) {
            android.util.Log.w(TAG, "encountered a potentially transient KeyStore error, will wait and retry", ex);
            sleep();
            return decryptInternal(ciphertext, aad);
        }
    }

    private byte[] decryptInternal(final byte[] ciphertext, final byte[] aad) throws java.security.GeneralSecurityException {
        if (ciphertext.length < 28) {
            throw new java.security.GeneralSecurityException("ciphertext too short");
        }
        javax.crypto.spec.GCMParameterSpec params = new javax.crypto.spec.GCMParameterSpec(com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT, ciphertext, 0, 12);
        javax.crypto.Cipher cipher = javax.crypto.Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, this.key, params);
        cipher.updateAAD(aad);
        return cipher.doFinal(ciphertext, 12, ciphertext.length - 12);
    }

    private static void sleep() throws java.lang.InterruptedException {
        int waitTimeMillis = (int) (java.lang.Math.random() * 100.0d);
        try {
            java.lang.Thread.sleep(waitTimeMillis);
        } catch (java.lang.InterruptedException e) {
        }
    }
}
