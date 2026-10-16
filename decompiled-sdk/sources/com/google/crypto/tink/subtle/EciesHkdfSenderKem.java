package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class EciesHkdfSenderKem {
    private java.security.interfaces.ECPublicKey recipientPublicKey;

    public static final class KemKey {
        private final com.google.crypto.tink.subtle.ImmutableByteArray kemBytes;
        private final com.google.crypto.tink.subtle.ImmutableByteArray symmetricKey;

        public KemKey(final byte[] kemBytes, final byte[] symmetricKey) {
            this.kemBytes = com.google.crypto.tink.subtle.ImmutableByteArray.of(kemBytes);
            this.symmetricKey = com.google.crypto.tink.subtle.ImmutableByteArray.of(symmetricKey);
        }

        public byte[] getKemBytes() {
            com.google.crypto.tink.subtle.ImmutableByteArray immutableByteArray = this.kemBytes;
            if (immutableByteArray == null) {
                return null;
            }
            return immutableByteArray.getBytes();
        }

        public byte[] getSymmetricKey() {
            com.google.crypto.tink.subtle.ImmutableByteArray immutableByteArray = this.symmetricKey;
            if (immutableByteArray == null) {
                return null;
            }
            return immutableByteArray.getBytes();
        }
    }

    public EciesHkdfSenderKem(final java.security.interfaces.ECPublicKey recipientPublicKey) {
        this.recipientPublicKey = recipientPublicKey;
    }

    public com.google.crypto.tink.subtle.EciesHkdfSenderKem.KemKey generateKey(java.lang.String hmacAlgo, final byte[] hkdfSalt, final byte[] hkdfInfo, int keySizeInBytes, com.google.crypto.tink.subtle.EllipticCurves.PointFormatType pointFormat) throws java.security.GeneralSecurityException {
        java.security.KeyPair ephemeralKeyPair = com.google.crypto.tink.subtle.EllipticCurves.generateKeyPair(this.recipientPublicKey.getParams());
        java.security.interfaces.ECPublicKey ephemeralPublicKey = (java.security.interfaces.ECPublicKey) ephemeralKeyPair.getPublic();
        java.security.interfaces.ECPrivateKey ephemeralPrivateKey = (java.security.interfaces.ECPrivateKey) ephemeralKeyPair.getPrivate();
        byte[] sharedSecret = com.google.crypto.tink.subtle.EllipticCurves.computeSharedSecret(ephemeralPrivateKey, this.recipientPublicKey);
        byte[] kemBytes = com.google.crypto.tink.subtle.EllipticCurves.pointEncode(ephemeralPublicKey.getParams().getCurve(), pointFormat, ephemeralPublicKey.getW());
        byte[] symmetricKey = com.google.crypto.tink.subtle.Hkdf.computeEciesHkdfSymmetricKey(kemBytes, sharedSecret, hmacAlgo, hkdfSalt, hkdfInfo, keySizeInBytes);
        return new com.google.crypto.tink.subtle.EciesHkdfSenderKem.KemKey(kemBytes, symmetricKey);
    }
}
