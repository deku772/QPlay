package com.google.crypto.tink;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class KeyTemplates {
    public static com.google.crypto.tink.KeyTemplate get(java.lang.String name) throws java.security.GeneralSecurityException {
        if (!com.google.crypto.tink.Registry.keyTemplateMap().containsKey(name)) {
            throw new java.security.GeneralSecurityException("cannot find key template: " + name);
        }
        return com.google.crypto.tink.Registry.keyTemplateMap().get(name);
    }

    private KeyTemplates() {
    }
}
