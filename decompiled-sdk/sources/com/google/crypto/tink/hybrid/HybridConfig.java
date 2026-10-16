package com.google.crypto.tink.hybrid;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class HybridConfig {
    public static final java.lang.String ECIES_AEAD_HKDF_PUBLIC_KEY_TYPE_URL = new com.google.crypto.tink.hybrid.EciesAeadHkdfPublicKeyManager().getKeyType();
    public static final java.lang.String ECIES_AEAD_HKDF_PRIVATE_KEY_TYPE_URL = new com.google.crypto.tink.hybrid.EciesAeadHkdfPrivateKeyManager().getKeyType();

    @java.lang.Deprecated
    public static final com.google.crypto.tink.proto.RegistryConfig TINK_1_0_0 = com.google.crypto.tink.proto.RegistryConfig.getDefaultInstance();

    @java.lang.Deprecated
    public static final com.google.crypto.tink.proto.RegistryConfig TINK_1_1_0 = com.google.crypto.tink.proto.RegistryConfig.getDefaultInstance();

    @java.lang.Deprecated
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
        com.google.crypto.tink.hybrid.HybridDecryptWrapper.register();
        com.google.crypto.tink.hybrid.HybridEncryptWrapper.register();
        com.google.crypto.tink.aead.AeadConfig.register();
        if (com.google.crypto.tink.config.TinkFips.useOnlyFips()) {
            return;
        }
        com.google.crypto.tink.hybrid.EciesAeadHkdfPrivateKeyManager.registerPair(true);
    }
}
