package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class EngineFactory<T_WRAPPER extends com.google.crypto.tink.subtle.EngineWrapper<T_ENGINE>, T_ENGINE> {
    public static final com.google.crypto.tink.subtle.EngineFactory<com.google.crypto.tink.subtle.EngineWrapper.TCipher, javax.crypto.Cipher> CIPHER;
    public static final com.google.crypto.tink.subtle.EngineFactory<com.google.crypto.tink.subtle.EngineWrapper.TKeyAgreement, javax.crypto.KeyAgreement> KEY_AGREEMENT;
    public static final com.google.crypto.tink.subtle.EngineFactory<com.google.crypto.tink.subtle.EngineWrapper.TKeyFactory, java.security.KeyFactory> KEY_FACTORY;
    public static final com.google.crypto.tink.subtle.EngineFactory<com.google.crypto.tink.subtle.EngineWrapper.TKeyPairGenerator, java.security.KeyPairGenerator> KEY_PAIR_GENERATOR;
    private static final boolean LET_FALLBACK;
    public static final com.google.crypto.tink.subtle.EngineFactory<com.google.crypto.tink.subtle.EngineWrapper.TMac, javax.crypto.Mac> MAC;
    public static final com.google.crypto.tink.subtle.EngineFactory<com.google.crypto.tink.subtle.EngineWrapper.TMessageDigest, java.security.MessageDigest> MESSAGE_DIGEST;
    public static final com.google.crypto.tink.subtle.EngineFactory<com.google.crypto.tink.subtle.EngineWrapper.TSignature, java.security.Signature> SIGNATURE;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(com.google.crypto.tink.subtle.EngineFactory.class.getName());
    private static final java.util.List<java.security.Provider> policy;
    private final T_WRAPPER instanceBuilder;

    static {
        if (com.google.crypto.tink.config.TinkFips.useOnlyFips()) {
            policy = toProviderList("GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt");
            LET_FALLBACK = false;
        } else if (com.google.crypto.tink.subtle.SubtleUtil.isAndroid()) {
            policy = toProviderList("GmsCore_OpenSSL", "AndroidOpenSSL");
            LET_FALLBACK = true;
        } else {
            policy = new java.util.ArrayList();
            LET_FALLBACK = true;
        }
        CIPHER = new com.google.crypto.tink.subtle.EngineFactory<>(new com.google.crypto.tink.subtle.EngineWrapper.TCipher());
        MAC = new com.google.crypto.tink.subtle.EngineFactory<>(new com.google.crypto.tink.subtle.EngineWrapper.TMac());
        SIGNATURE = new com.google.crypto.tink.subtle.EngineFactory<>(new com.google.crypto.tink.subtle.EngineWrapper.TSignature());
        MESSAGE_DIGEST = new com.google.crypto.tink.subtle.EngineFactory<>(new com.google.crypto.tink.subtle.EngineWrapper.TMessageDigest());
        KEY_AGREEMENT = new com.google.crypto.tink.subtle.EngineFactory<>(new com.google.crypto.tink.subtle.EngineWrapper.TKeyAgreement());
        KEY_PAIR_GENERATOR = new com.google.crypto.tink.subtle.EngineFactory<>(new com.google.crypto.tink.subtle.EngineWrapper.TKeyPairGenerator());
        KEY_FACTORY = new com.google.crypto.tink.subtle.EngineFactory<>(new com.google.crypto.tink.subtle.EngineWrapper.TKeyFactory());
    }

    public static java.util.List<java.security.Provider> toProviderList(java.lang.String... providerNames) {
        java.util.List<java.security.Provider> providers = new java.util.ArrayList<>();
        for (java.lang.String s : providerNames) {
            java.security.Provider p = java.security.Security.getProvider(s);
            if (p != null) {
                providers.add(p);
            } else {
                logger.info(java.lang.String.format("Provider %s not available", s));
            }
        }
        return providers;
    }

    public EngineFactory(T_WRAPPER instanceBuilder) {
        this.instanceBuilder = instanceBuilder;
    }

    public T_ENGINE getInstance(java.lang.String str) throws java.security.GeneralSecurityException {
        java.lang.Exception exc = null;
        java.util.Iterator<java.security.Provider> it = policy.iterator();
        while (it.hasNext()) {
            try {
                return (T_ENGINE) this.instanceBuilder.getInstance(str, it.next());
            } catch (java.lang.Exception e) {
                if (exc == null) {
                    exc = e;
                }
            }
        }
        if (LET_FALLBACK) {
            return (T_ENGINE) this.instanceBuilder.getInstance(str, null);
        }
        throw new java.security.GeneralSecurityException("No good Provider found.", exc);
    }
}
