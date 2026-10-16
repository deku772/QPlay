package com.google.crypto.tink.subtle;

@com.google.errorprone.annotations.Immutable
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class RsaSsaPkcs1VerifyJce implements com.google.crypto.tink.PublicKeyVerify {
    private static final java.lang.String ASN_PREFIX_SHA256 = "3031300d060960864801650304020105000420";
    private static final java.lang.String ASN_PREFIX_SHA384 = "3041300d060960864801650304020205000430";
    private static final java.lang.String ASN_PREFIX_SHA512 = "3051300d060960864801650304020305000440";
    public static final com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility FIPS = com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;
    private final com.google.crypto.tink.subtle.Enums.HashType hash;
    private final java.security.interfaces.RSAPublicKey publicKey;

    public RsaSsaPkcs1VerifyJce(final java.security.interfaces.RSAPublicKey pubKey, com.google.crypto.tink.subtle.Enums.HashType hash) throws java.security.GeneralSecurityException {
        if (!FIPS.isCompatible()) {
            throw new java.security.GeneralSecurityException("Can not use RSA-PKCS1.5 in FIPS-mode, as BoringCrypto module is not available.");
        }
        com.google.crypto.tink.subtle.Validators.validateSignatureHash(hash);
        com.google.crypto.tink.subtle.Validators.validateRsaModulusSize(pubKey.getModulus().bitLength());
        com.google.crypto.tink.subtle.Validators.validateRsaPublicExponent(pubKey.getPublicExponent());
        this.publicKey = pubKey;
        this.hash = hash;
    }

    @Override // com.google.crypto.tink.PublicKeyVerify
    public void verify(final byte[] signature, final byte[] data) throws java.security.GeneralSecurityException {
        java.math.BigInteger e = this.publicKey.getPublicExponent();
        java.math.BigInteger n = this.publicKey.getModulus();
        int nLengthInBytes = (n.bitLength() + 7) / 8;
        if (nLengthInBytes != signature.length) {
            throw new java.security.GeneralSecurityException("invalid signature's length");
        }
        java.math.BigInteger s = com.google.crypto.tink.subtle.SubtleUtil.bytes2Integer(signature);
        if (s.compareTo(n) >= 0) {
            throw new java.security.GeneralSecurityException("signature out of range");
        }
        java.math.BigInteger m = s.modPow(e, n);
        byte[] em = com.google.crypto.tink.subtle.SubtleUtil.integer2Bytes(m, nLengthInBytes);
        byte[] expectedEm = emsaPkcs1(data, nLengthInBytes, this.hash);
        if (!com.google.crypto.tink.subtle.Bytes.equal(em, expectedEm)) {
            throw new java.security.GeneralSecurityException("invalid signature");
        }
    }

    private byte[] emsaPkcs1(byte[] m, int emLen, com.google.crypto.tink.subtle.Enums.HashType hash) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.Validators.validateSignatureHash(hash);
        java.security.MessageDigest digest = com.google.crypto.tink.subtle.EngineFactory.MESSAGE_DIGEST.getInstance(com.google.crypto.tink.subtle.SubtleUtil.toDigestAlgo(this.hash));
        digest.update(m);
        byte[] h = digest.digest();
        byte[] asnPrefix = toAsnPrefix(hash);
        int tLen = asnPrefix.length + h.length;
        if (emLen < tLen + 11) {
            throw new java.security.GeneralSecurityException("intended encoded message length too short");
        }
        byte[] em = new byte[emLen];
        int offset = 0 + 1;
        em[0] = 0;
        int offset2 = offset + 1;
        em[offset] = 1;
        int i = 0;
        while (i < (emLen - tLen) - 3) {
            em[offset2] = -1;
            i++;
            offset2++;
        }
        int i2 = offset2 + 1;
        em[offset2] = 0;
        java.lang.System.arraycopy(asnPrefix, 0, em, i2, asnPrefix.length);
        java.lang.System.arraycopy(h, 0, em, asnPrefix.length + i2, h.length);
        return em;
    }

    /* renamed from: com.google.crypto.tink.subtle.RsaSsaPkcs1VerifyJce$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$crypto$tink$subtle$Enums$HashType;

        static {
            int[] iArr = new int[com.google.crypto.tink.subtle.Enums.HashType.values().length];
            $SwitchMap$com$google$crypto$tink$subtle$Enums$HashType = iArr;
            try {
                iArr[com.google.crypto.tink.subtle.Enums.HashType.SHA256.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$subtle$Enums$HashType[com.google.crypto.tink.subtle.Enums.HashType.SHA384.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$subtle$Enums$HashType[com.google.crypto.tink.subtle.Enums.HashType.SHA512.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e3) {
            }
        }
    }

    private byte[] toAsnPrefix(com.google.crypto.tink.subtle.Enums.HashType hash) throws java.security.GeneralSecurityException {
        int i = com.google.crypto.tink.subtle.RsaSsaPkcs1VerifyJce.AnonymousClass1.$SwitchMap$com$google$crypto$tink$subtle$Enums$HashType[hash.ordinal()];
        if (i == 1) {
            return com.google.crypto.tink.subtle.Hex.decode(ASN_PREFIX_SHA256);
        }
        if (i == 2) {
            return com.google.crypto.tink.subtle.Hex.decode(ASN_PREFIX_SHA384);
        }
        if (i == 3) {
            return com.google.crypto.tink.subtle.Hex.decode(ASN_PREFIX_SHA512);
        }
        throw new java.security.GeneralSecurityException("Unsupported hash " + hash);
    }
}
