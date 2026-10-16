package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Ed25519Sign implements com.google.crypto.tink.PublicKeySign {
    public static final com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility FIPS = com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;
    public static final int SECRET_KEY_LEN = 32;
    private final byte[] hashedPrivateKey;
    private final byte[] publicKey;

    public Ed25519Sign(final byte[] privateKey) throws java.security.GeneralSecurityException {
        if (!FIPS.isCompatible()) {
            throw new java.security.GeneralSecurityException("Can not use Ed25519 in FIPS-mode.");
        }
        if (privateKey.length != 32) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format("Given private key's length is not %s", 32));
        }
        byte[] hashedScalar = com.google.crypto.tink.subtle.Ed25519.getHashedScalar(privateKey);
        this.hashedPrivateKey = hashedScalar;
        this.publicKey = com.google.crypto.tink.subtle.Ed25519.scalarMultWithBaseToBytes(hashedScalar);
    }

    @Override // com.google.crypto.tink.PublicKeySign
    public byte[] sign(final byte[] data) throws java.security.GeneralSecurityException {
        return com.google.crypto.tink.subtle.Ed25519.sign(data, this.publicKey, this.hashedPrivateKey);
    }

    public static final class KeyPair {
        private final byte[] privateKey;
        private final byte[] publicKey;

        private KeyPair(final byte[] publicKey, final byte[] privateKey) {
            this.publicKey = publicKey;
            this.privateKey = privateKey;
        }

        public byte[] getPublicKey() {
            byte[] bArr = this.publicKey;
            return java.util.Arrays.copyOf(bArr, bArr.length);
        }

        public byte[] getPrivateKey() {
            byte[] bArr = this.privateKey;
            return java.util.Arrays.copyOf(bArr, bArr.length);
        }

        public static com.google.crypto.tink.subtle.Ed25519Sign.KeyPair newKeyPair() throws java.security.GeneralSecurityException {
            return newKeyPairFromSeed(com.google.crypto.tink.subtle.Random.randBytes(32));
        }

        public static com.google.crypto.tink.subtle.Ed25519Sign.KeyPair newKeyPairFromSeed(byte[] secretSeed) throws java.security.GeneralSecurityException {
            if (secretSeed.length != 32) {
                throw new java.lang.IllegalArgumentException(java.lang.String.format("Given secret seed length is not %s", 32));
            }
            byte[] publicKey = com.google.crypto.tink.subtle.Ed25519.scalarMultWithBaseToBytes(com.google.crypto.tink.subtle.Ed25519.getHashedScalar(secretSeed));
            return new com.google.crypto.tink.subtle.Ed25519Sign.KeyPair(publicKey, secretSeed);
        }
    }
}
