package com.google.crypto.tink.subtle;

@com.google.errorprone.annotations.Immutable
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class PrfMac implements com.google.crypto.tink.Mac {
    static final int MIN_TAG_SIZE_IN_BYTES = 10;
    private final int tagSize;
    private final com.google.crypto.tink.prf.Prf wrappedPrf;

    public PrfMac(com.google.crypto.tink.prf.Prf wrappedPrf, int tagSize) throws java.security.GeneralSecurityException {
        this.wrappedPrf = wrappedPrf;
        this.tagSize = tagSize;
        if (tagSize < 10) {
            throw new java.security.InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
        }
        wrappedPrf.compute(new byte[0], tagSize);
    }

    @Override // com.google.crypto.tink.Mac
    public byte[] computeMac(byte[] data) throws java.security.GeneralSecurityException {
        return this.wrappedPrf.compute(data, this.tagSize);
    }

    @Override // com.google.crypto.tink.Mac
    public void verifyMac(byte[] mac, byte[] data) throws java.security.GeneralSecurityException {
        if (!com.google.crypto.tink.subtle.Bytes.equal(computeMac(data), mac)) {
            throw new java.security.GeneralSecurityException("invalid MAC");
        }
    }
}
