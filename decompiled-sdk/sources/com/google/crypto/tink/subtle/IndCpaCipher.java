package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface IndCpaCipher {
    byte[] decrypt(final byte[] ciphertext) throws java.security.GeneralSecurityException;

    byte[] encrypt(final byte[] plaintext) throws java.security.GeneralSecurityException;
}
