package com.google.crypto.tink.hybrid.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class AeadOrDaead {
    private final com.google.crypto.tink.Aead aead;
    private final com.google.crypto.tink.DeterministicAead deterministicAead;

    public AeadOrDaead(com.google.crypto.tink.Aead aead) {
        this.aead = aead;
        this.deterministicAead = null;
    }

    public AeadOrDaead(com.google.crypto.tink.DeterministicAead deterministicAead) {
        this.aead = null;
        this.deterministicAead = deterministicAead;
    }

    public byte[] encrypt(final byte[] plaintext, final byte[] associatedData) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Aead aead = this.aead;
        if (aead != null) {
            return aead.encrypt(plaintext, associatedData);
        }
        return this.deterministicAead.encryptDeterministically(plaintext, associatedData);
    }

    public byte[] decrypt(final byte[] ciphertext, final byte[] associatedData) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.Aead aead = this.aead;
        if (aead != null) {
            return aead.decrypt(ciphertext, associatedData);
        }
        return this.deterministicAead.decryptDeterministically(ciphertext, associatedData);
    }
}
