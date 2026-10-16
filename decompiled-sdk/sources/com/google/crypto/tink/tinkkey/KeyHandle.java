package com.google.crypto.tink.tinkkey;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class KeyHandle {
    private final com.google.crypto.tink.tinkkey.TinkKey key;

    public static com.google.crypto.tink.tinkkey.KeyHandle createFromKey(com.google.crypto.tink.tinkkey.TinkKey key, com.google.crypto.tink.tinkkey.KeyAccess access) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.tinkkey.KeyHandle result = new com.google.crypto.tink.tinkkey.KeyHandle(key);
        result.checkAccess(access);
        return result;
    }

    public static com.google.crypto.tink.tinkkey.KeyHandle createFromKey(com.google.crypto.tink.proto.KeyData keyData, com.google.crypto.tink.KeyTemplate.OutputPrefixType opt) {
        return new com.google.crypto.tink.tinkkey.KeyHandle(new com.google.crypto.tink.tinkkey.ProtoKey(keyData, opt));
    }

    private KeyHandle(com.google.crypto.tink.tinkkey.TinkKey key) {
        this.key = key;
    }

    public boolean hasSecret() {
        return this.key.hasSecret();
    }

    public com.google.crypto.tink.tinkkey.TinkKey getKey(com.google.crypto.tink.tinkkey.KeyAccess access) throws java.security.GeneralSecurityException {
        checkAccess(access);
        return this.key;
    }

    private void checkAccess(com.google.crypto.tink.tinkkey.KeyAccess access) throws java.security.GeneralSecurityException {
        if (hasSecret() && !access.canAccessSecret()) {
            throw new java.security.GeneralSecurityException("No access");
        }
    }
}
