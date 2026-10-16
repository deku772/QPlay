package com.google.crypto.tink.subtle;

@com.google.errorprone.annotations.Immutable
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class EcdsaVerifyJce implements com.google.crypto.tink.PublicKeyVerify {
    public static final com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility FIPS = com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;
    private final com.google.crypto.tink.subtle.EllipticCurves.EcdsaEncoding encoding;
    private final java.security.interfaces.ECPublicKey publicKey;
    private final java.lang.String signatureAlgorithm;

    public EcdsaVerifyJce(final java.security.interfaces.ECPublicKey pubKey, com.google.crypto.tink.subtle.Enums.HashType hash, com.google.crypto.tink.subtle.EllipticCurves.EcdsaEncoding encoding) throws java.security.GeneralSecurityException {
        if (!FIPS.isCompatible()) {
            throw new java.security.GeneralSecurityException("Can not use ECDSA in FIPS-mode, as BoringCrypto is not available.");
        }
        com.google.crypto.tink.subtle.EllipticCurves.checkPublicKey(pubKey);
        this.signatureAlgorithm = com.google.crypto.tink.subtle.SubtleUtil.toEcdsaAlgo(hash);
        this.publicKey = pubKey;
        this.encoding = encoding;
    }

    @Override // com.google.crypto.tink.PublicKeyVerify
    public void verify(final byte[] signature, final byte[] data) throws java.security.GeneralSecurityException {
        boolean verified;
        byte[] derSignature = signature;
        if (this.encoding == com.google.crypto.tink.subtle.EllipticCurves.EcdsaEncoding.IEEE_P1363) {
            java.security.spec.EllipticCurve curve = this.publicKey.getParams().getCurve();
            if (signature.length != com.google.crypto.tink.subtle.EllipticCurves.fieldSizeInBytes(curve) * 2) {
                throw new java.security.GeneralSecurityException("Invalid signature");
            }
            derSignature = com.google.crypto.tink.subtle.EllipticCurves.ecdsaIeee2Der(signature);
        }
        if (!com.google.crypto.tink.subtle.EllipticCurves.isValidDerEncoding(derSignature)) {
            throw new java.security.GeneralSecurityException("Invalid signature");
        }
        java.security.Signature verifier = com.google.crypto.tink.subtle.EngineFactory.SIGNATURE.getInstance(this.signatureAlgorithm);
        verifier.initVerify(this.publicKey);
        verifier.update(data);
        try {
            verified = verifier.verify(derSignature);
        } catch (java.lang.RuntimeException e) {
            verified = false;
        }
        if (!verified) {
            throw new java.security.GeneralSecurityException("Invalid signature");
        }
    }
}
