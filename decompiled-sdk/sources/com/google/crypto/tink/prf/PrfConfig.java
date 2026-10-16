package com.google.crypto.tink.prf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class PrfConfig {
    public static final java.lang.String PRF_TYPE_URL = new com.google.crypto.tink.prf.HkdfPrfKeyManager().getKeyType();

    public static void register() throws java.security.GeneralSecurityException {
        com.google.crypto.tink.prf.AesCmacPrfKeyManager.register(true);
        com.google.crypto.tink.prf.HkdfPrfKeyManager.register(true);
        com.google.crypto.tink.prf.HmacPrfKeyManager.register(true);
        com.google.crypto.tink.prf.PrfSetWrapper.register();
    }

    private PrfConfig() {
    }
}
