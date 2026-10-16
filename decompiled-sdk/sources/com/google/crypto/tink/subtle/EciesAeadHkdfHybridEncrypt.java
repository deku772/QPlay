package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class EciesAeadHkdfHybridEncrypt implements com.google.crypto.tink.HybridEncrypt {
    private static final byte[] EMPTY_AAD = new byte[0];
    private final com.google.crypto.tink.subtle.EciesAeadHkdfDemHelper demHelper;
    private final com.google.crypto.tink.subtle.EllipticCurves.PointFormatType ecPointFormat;
    private final java.lang.String hkdfHmacAlgo;
    private final byte[] hkdfSalt;
    private final com.google.crypto.tink.subtle.EciesHkdfSenderKem senderKem;

    public EciesAeadHkdfHybridEncrypt(final java.security.interfaces.ECPublicKey recipientPublicKey, final byte[] hkdfSalt, java.lang.String hkdfHmacAlgo, com.google.crypto.tink.subtle.EllipticCurves.PointFormatType ecPointFormat, com.google.crypto.tink.subtle.EciesAeadHkdfDemHelper demHelper) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.EllipticCurves.checkPublicKey(recipientPublicKey);
        this.senderKem = new com.google.crypto.tink.subtle.EciesHkdfSenderKem(recipientPublicKey);
        this.hkdfSalt = hkdfSalt;
        this.hkdfHmacAlgo = hkdfHmacAlgo;
        this.ecPointFormat = ecPointFormat;
        this.demHelper = demHelper;
    }

    @Override // com.google.crypto.tink.HybridEncrypt
    public byte[] encrypt(final byte[] plaintext, final byte[] contextInfo) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.EciesHkdfSenderKem.KemKey kemKey = this.senderKem.generateKey(this.hkdfHmacAlgo, this.hkdfSalt, contextInfo, this.demHelper.getSymmetricKeySizeInBytes(), this.ecPointFormat);
        com.google.crypto.tink.hybrid.subtle.AeadOrDaead aead = this.demHelper.getAeadOrDaead(kemKey.getSymmetricKey());
        byte[] ciphertext = aead.encrypt(plaintext, EMPTY_AAD);
        byte[] header = kemKey.getKemBytes();
        return java.nio.ByteBuffer.allocate(header.length + ciphertext.length).put(header).put(ciphertext).array();
    }
}
