package com.google.crypto.tink.subtle;

@com.google.errorprone.annotations.Immutable
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class EcdsaSignJce implements com.google.crypto.tink.PublicKeySign {
    public static final com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility FIPS = com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;
    private final com.google.crypto.tink.subtle.EllipticCurves.EcdsaEncoding encoding;
    private final java.security.interfaces.ECPrivateKey privateKey;
    private final java.lang.String signatureAlgorithm;

    public EcdsaSignJce(final java.security.interfaces.ECPrivateKey priv, com.google.crypto.tink.subtle.Enums.HashType hash, com.google.crypto.tink.subtle.EllipticCurves.EcdsaEncoding encoding) throws java.security.GeneralSecurityException {
        if (!FIPS.isCompatible()) {
            throw new java.security.GeneralSecurityException("Can not use ECDSA in FIPS-mode, as BoringCrypto is not available.");
        }
        this.privateKey = priv;
        this.signatureAlgorithm = com.google.crypto.tink.subtle.SubtleUtil.toEcdsaAlgo(hash);
        this.encoding = encoding;
    }

    @Override // com.google.crypto.tink.PublicKeySign
    public byte[] sign(final byte[] data) throws java.security.GeneralSecurityException {
        java.security.Signature signer = com.google.crypto.tink.subtle.EngineFactory.SIGNATURE.getInstance(this.signatureAlgorithm);
        signer.initSign(this.privateKey);
        signer.update(data);
        byte[] signature = signer.sign();
        if (this.encoding == com.google.crypto.tink.subtle.EllipticCurves.EcdsaEncoding.IEEE_P1363) {
            java.security.spec.EllipticCurve curve = this.privateKey.getParams().getCurve();
            return com.google.crypto.tink.subtle.EllipticCurves.ecdsaDer2Ieee(signature, com.google.crypto.tink.subtle.EllipticCurves.fieldSizeInBytes(curve) * 2);
        }
        return signature;
    }
}
