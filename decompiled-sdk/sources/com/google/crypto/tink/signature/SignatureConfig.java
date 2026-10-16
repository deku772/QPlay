package com.google.crypto.tink.signature;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class SignatureConfig {
    public static final java.lang.String ECDSA_PUBLIC_KEY_TYPE_URL = new com.google.crypto.tink.signature.EcdsaVerifyKeyManager().getKeyType();
    public static final java.lang.String ECDSA_PRIVATE_KEY_TYPE_URL = new com.google.crypto.tink.signature.EcdsaSignKeyManager().getKeyType();
    public static final java.lang.String ED25519_PUBLIC_KEY_TYPE_URL = new com.google.crypto.tink.signature.Ed25519PublicKeyManager().getKeyType();
    public static final java.lang.String ED25519_PRIVATE_KEY_TYPE_URL = new com.google.crypto.tink.signature.Ed25519PrivateKeyManager().getKeyType();
    public static final java.lang.String RSA_PKCS1_PRIVATE_KEY_TYPE_URL = new com.google.crypto.tink.signature.RsaSsaPkcs1SignKeyManager().getKeyType();
    public static final java.lang.String RSA_PKCS1_PUBLIC_KEY_TYPE_URL = new com.google.crypto.tink.signature.RsaSsaPkcs1VerifyKeyManager().getKeyType();
    public static final java.lang.String RSA_PSS_PRIVATE_KEY_TYPE_URL = new com.google.crypto.tink.signature.RsaSsaPssSignKeyManager().getKeyType();
    public static final java.lang.String RSA_PSS_PUBLIC_KEY_TYPE_URL = new com.google.crypto.tink.signature.RsaSsaPssVerifyKeyManager().getKeyType();

    @java.lang.Deprecated
    public static final com.google.crypto.tink.proto.RegistryConfig TINK_1_0_0 = com.google.crypto.tink.proto.RegistryConfig.getDefaultInstance();

    @java.lang.Deprecated
    public static final com.google.crypto.tink.proto.RegistryConfig TINK_1_1_0 = com.google.crypto.tink.proto.RegistryConfig.getDefaultInstance();
    public static final com.google.crypto.tink.proto.RegistryConfig LATEST = com.google.crypto.tink.proto.RegistryConfig.getDefaultInstance();

    static {
        try {
            init();
        } catch (java.security.GeneralSecurityException e) {
            throw new java.lang.ExceptionInInitializerError(e);
        }
    }

    @java.lang.Deprecated
    public static void init() throws java.security.GeneralSecurityException {
        register();
    }

    public static void register() throws java.security.GeneralSecurityException {
        com.google.crypto.tink.signature.PublicKeySignWrapper.register();
        com.google.crypto.tink.signature.PublicKeyVerifyWrapper.register();
        com.google.crypto.tink.signature.EcdsaSignKeyManager.registerPair(true);
        com.google.crypto.tink.signature.RsaSsaPkcs1SignKeyManager.registerPair(true);
        if (com.google.crypto.tink.config.TinkFips.useOnlyFips()) {
            return;
        }
        com.google.crypto.tink.signature.RsaSsaPssSignKeyManager.registerPair(true);
        com.google.crypto.tink.signature.Ed25519PrivateKeyManager.registerPair(true);
    }
}
