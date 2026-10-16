package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Ed25519Verify implements com.google.crypto.tink.PublicKeyVerify {
    public static final com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility FIPS = com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;
    public static final int PUBLIC_KEY_LEN = 32;
    public static final int SIGNATURE_LEN = 64;
    private final com.google.crypto.tink.subtle.ImmutableByteArray publicKey;

    public Ed25519Verify(final byte[] publicKey) {
        if (!FIPS.isCompatible()) {
            throw new java.lang.IllegalStateException(new java.security.GeneralSecurityException("Can not use Ed25519 in FIPS-mode."));
        }
        if (publicKey.length != 32) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format("Given public key's length is not %s.", 32));
        }
        this.publicKey = com.google.crypto.tink.subtle.ImmutableByteArray.of(publicKey);
    }

    @Override // com.google.crypto.tink.PublicKeyVerify
    public void verify(byte[] signature, byte[] data) throws java.security.GeneralSecurityException {
        if (signature.length != 64) {
            throw new java.security.GeneralSecurityException(java.lang.String.format("The length of the signature is not %s.", 64));
        }
        if (!com.google.crypto.tink.subtle.Ed25519.verify(data, signature, this.publicKey.getBytes())) {
            throw new java.security.GeneralSecurityException("Signature check failed.");
        }
    }
}
