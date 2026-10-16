package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class EciesAeadHkdfHybridDecrypt implements com.google.crypto.tink.HybridDecrypt {
    private static final byte[] EMPTY_AAD = new byte[0];
    private final com.google.crypto.tink.subtle.EciesAeadHkdfDemHelper demHelper;
    private final com.google.crypto.tink.subtle.EllipticCurves.PointFormatType ecPointFormat;
    private final java.lang.String hkdfHmacAlgo;
    private final byte[] hkdfSalt;
    private final com.google.crypto.tink.subtle.EciesHkdfRecipientKem recipientKem;
    private final java.security.interfaces.ECPrivateKey recipientPrivateKey;

    public EciesAeadHkdfHybridDecrypt(final java.security.interfaces.ECPrivateKey recipientPrivateKey, final byte[] hkdfSalt, java.lang.String hkdfHmacAlgo, com.google.crypto.tink.subtle.EllipticCurves.PointFormatType ecPointFormat, com.google.crypto.tink.subtle.EciesAeadHkdfDemHelper demHelper) throws java.security.GeneralSecurityException {
        this.recipientPrivateKey = recipientPrivateKey;
        this.recipientKem = new com.google.crypto.tink.subtle.EciesHkdfRecipientKem(recipientPrivateKey);
        this.hkdfSalt = hkdfSalt;
        this.hkdfHmacAlgo = hkdfHmacAlgo;
        this.ecPointFormat = ecPointFormat;
        this.demHelper = demHelper;
    }

    @Override // com.google.crypto.tink.HybridDecrypt
    public byte[] decrypt(final byte[] ciphertext, final byte[] contextInfo) throws java.security.GeneralSecurityException {
        java.security.spec.EllipticCurve curve = this.recipientPrivateKey.getParams().getCurve();
        int headerSize = com.google.crypto.tink.subtle.EllipticCurves.encodingSizeInBytes(curve, this.ecPointFormat);
        if (ciphertext.length < headerSize) {
            throw new java.security.GeneralSecurityException("ciphertext too short");
        }
        byte[] kemBytes = java.util.Arrays.copyOfRange(ciphertext, 0, headerSize);
        byte[] symmetricKey = this.recipientKem.generateKey(kemBytes, this.hkdfHmacAlgo, this.hkdfSalt, contextInfo, this.demHelper.getSymmetricKeySizeInBytes(), this.ecPointFormat);
        com.google.crypto.tink.hybrid.subtle.AeadOrDaead aead = this.demHelper.getAeadOrDaead(symmetricKey);
        return aead.decrypt(java.util.Arrays.copyOfRange(ciphertext, headerSize, ciphertext.length), EMPTY_AAD);
    }
}
