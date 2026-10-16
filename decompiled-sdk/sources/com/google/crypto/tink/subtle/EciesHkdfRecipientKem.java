package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class EciesHkdfRecipientKem {
    private java.security.interfaces.ECPrivateKey recipientPrivateKey;

    public EciesHkdfRecipientKem(final java.security.interfaces.ECPrivateKey recipientPrivateKey) {
        this.recipientPrivateKey = recipientPrivateKey;
    }

    public byte[] generateKey(byte[] kemBytes, java.lang.String hmacAlgo, final byte[] hkdfSalt, final byte[] hkdfInfo, int keySizeInBytes, com.google.crypto.tink.subtle.EllipticCurves.PointFormatType pointFormat) throws java.security.GeneralSecurityException {
        java.security.interfaces.ECPublicKey ephemeralPublicKey = com.google.crypto.tink.subtle.EllipticCurves.getEcPublicKey(this.recipientPrivateKey.getParams(), pointFormat, kemBytes);
        byte[] sharedSecret = com.google.crypto.tink.subtle.EllipticCurves.computeSharedSecret(this.recipientPrivateKey, ephemeralPublicKey);
        return com.google.crypto.tink.subtle.Hkdf.computeEciesHkdfSymmetricKey(kemBytes, sharedSecret, hmacAlgo, hkdfSalt, hkdfInfo, keySizeInBytes);
    }
}
