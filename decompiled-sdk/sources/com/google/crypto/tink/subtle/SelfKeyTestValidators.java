package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class SelfKeyTestValidators {
    private static final com.google.crypto.tink.shaded.protobuf.ByteString TEST_MESSAGE = com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8("Tink and Wycheproof.");

    private SelfKeyTestValidators() {
    }

    public static final void validateRsaSsaPss(java.security.interfaces.RSAPrivateCrtKey privateKey, java.security.interfaces.RSAPublicKey publicKey, com.google.crypto.tink.subtle.Enums.HashType sigHash, com.google.crypto.tink.subtle.Enums.HashType mgf1Hash, int saltLength) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.RsaSsaPssSignJce rsaSigner = new com.google.crypto.tink.subtle.RsaSsaPssSignJce(privateKey, sigHash, mgf1Hash, saltLength);
        com.google.crypto.tink.subtle.RsaSsaPssVerifyJce rsaVerifier = new com.google.crypto.tink.subtle.RsaSsaPssVerifyJce(publicKey, sigHash, mgf1Hash, saltLength);
        try {
            com.google.crypto.tink.shaded.protobuf.ByteString byteString = TEST_MESSAGE;
            rsaVerifier.verify(rsaSigner.sign(byteString.toByteArray()), byteString.toByteArray());
        } catch (java.security.GeneralSecurityException e) {
            throw new java.security.GeneralSecurityException("RSA PSS signing with private key followed by verifying with public key failed. The key may be corrupted.", e);
        }
    }

    public static final void validateRsaSsaPkcs1(java.security.interfaces.RSAPrivateCrtKey privateKey, java.security.interfaces.RSAPublicKey publicKey, com.google.crypto.tink.subtle.Enums.HashType sigHash) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.RsaSsaPkcs1SignJce rsaSigner = new com.google.crypto.tink.subtle.RsaSsaPkcs1SignJce(privateKey, sigHash);
        com.google.crypto.tink.subtle.RsaSsaPkcs1VerifyJce rsaVerifier = new com.google.crypto.tink.subtle.RsaSsaPkcs1VerifyJce(publicKey, sigHash);
        try {
            com.google.crypto.tink.shaded.protobuf.ByteString byteString = TEST_MESSAGE;
            rsaVerifier.verify(rsaSigner.sign(byteString.toByteArray()), byteString.toByteArray());
        } catch (java.security.GeneralSecurityException e) {
            throw new java.security.GeneralSecurityException("RSA PKCS1 signing with private key followed by verifying with public key failed. The key may be corrupted.", e);
        }
    }

    public static final void validateEcdsa(java.security.interfaces.ECPrivateKey privateKey, java.security.interfaces.ECPublicKey publicKey, com.google.crypto.tink.subtle.Enums.HashType hash, com.google.crypto.tink.subtle.EllipticCurves.EcdsaEncoding encoding) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.EcdsaSignJce ecdsaSigner = new com.google.crypto.tink.subtle.EcdsaSignJce(privateKey, hash, encoding);
        com.google.crypto.tink.subtle.EcdsaVerifyJce ecdsaverifier = new com.google.crypto.tink.subtle.EcdsaVerifyJce(publicKey, hash, encoding);
        try {
            com.google.crypto.tink.shaded.protobuf.ByteString byteString = TEST_MESSAGE;
            ecdsaverifier.verify(ecdsaSigner.sign(byteString.toByteArray()), byteString.toByteArray());
        } catch (java.security.GeneralSecurityException e) {
            throw new java.security.GeneralSecurityException("ECDSA signing with private key followed by verifying with public key failed. The key may be corrupted.", e);
        }
    }
}
