package com.google.crypto.tink.aead.subtle;

@com.google.errorprone.annotations.Immutable
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface AeadFactory {
    com.google.crypto.tink.Aead createAead(final byte[] symmetricKey) throws java.security.GeneralSecurityException;

    int getKeySizeInBytes();
}
