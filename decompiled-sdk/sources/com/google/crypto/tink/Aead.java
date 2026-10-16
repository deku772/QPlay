package com.google.crypto.tink;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface Aead {
    byte[] decrypt(final byte[] ciphertext, final byte[] associatedData) throws java.security.GeneralSecurityException;

    byte[] encrypt(final byte[] plaintext, final byte[] associatedData) throws java.security.GeneralSecurityException;
}
