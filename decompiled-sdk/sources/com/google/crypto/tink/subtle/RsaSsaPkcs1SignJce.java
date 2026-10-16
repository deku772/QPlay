package com.google.crypto.tink.subtle;

@com.google.errorprone.annotations.Immutable
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class RsaSsaPkcs1SignJce implements com.google.crypto.tink.PublicKeySign {
    public static final com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility FIPS = com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;
    private final java.security.interfaces.RSAPrivateCrtKey privateKey;
    private final java.security.interfaces.RSAPublicKey publicKey;
    private final java.lang.String signatureAlgorithm;

    public RsaSsaPkcs1SignJce(final java.security.interfaces.RSAPrivateCrtKey priv, com.google.crypto.tink.subtle.Enums.HashType hash) throws java.security.GeneralSecurityException {
        if (!FIPS.isCompatible()) {
            throw new java.security.GeneralSecurityException("Can not use RSA PKCS1.5 in FIPS-mode, as BoringCrypto module is not available.");
        }
        com.google.crypto.tink.subtle.Validators.validateSignatureHash(hash);
        com.google.crypto.tink.subtle.Validators.validateRsaModulusSize(priv.getModulus().bitLength());
        com.google.crypto.tink.subtle.Validators.validateRsaPublicExponent(priv.getPublicExponent());
        this.privateKey = priv;
        this.signatureAlgorithm = com.google.crypto.tink.subtle.SubtleUtil.toRsaSsaPkcs1Algo(hash);
        java.security.KeyFactory kf = com.google.crypto.tink.subtle.EngineFactory.KEY_FACTORY.getInstance("RSA");
        this.publicKey = (java.security.interfaces.RSAPublicKey) kf.generatePublic(new java.security.spec.RSAPublicKeySpec(priv.getModulus(), priv.getPublicExponent()));
    }

    @Override // com.google.crypto.tink.PublicKeySign
    public byte[] sign(final byte[] data) throws java.security.GeneralSecurityException {
        java.security.Signature signer = com.google.crypto.tink.subtle.EngineFactory.SIGNATURE.getInstance(this.signatureAlgorithm);
        signer.initSign(this.privateKey);
        signer.update(data);
        byte[] signature = signer.sign();
        java.security.Signature verifier = com.google.crypto.tink.subtle.EngineFactory.SIGNATURE.getInstance(this.signatureAlgorithm);
        verifier.initVerify(this.publicKey);
        verifier.update(data);
        if (!verifier.verify(signature)) {
            throw new java.lang.RuntimeException("Security bug: RSA signature computation error");
        }
        return signature;
    }
}
