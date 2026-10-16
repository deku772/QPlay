package com.google.crypto.tink.tinkkey;

@com.google.errorprone.annotations.Immutable
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class KeyAccess {
    private final boolean canAccessSecret;

    private KeyAccess(boolean canAccessSecret) {
        this.canAccessSecret = canAccessSecret;
    }

    public static com.google.crypto.tink.tinkkey.KeyAccess publicAccess() {
        return new com.google.crypto.tink.tinkkey.KeyAccess(false);
    }

    static com.google.crypto.tink.tinkkey.KeyAccess secretAccess() {
        return new com.google.crypto.tink.tinkkey.KeyAccess(true);
    }

    public boolean canAccessSecret() {
        return this.canAccessSecret;
    }
}
