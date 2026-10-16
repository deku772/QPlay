package com.google.crypto.tink.subtle;

@com.google.errorprone.annotations.Immutable
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class RsaSsaPssSignJce implements com.google.crypto.tink.PublicKeySign {
    public static final com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility FIPS = com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;
    private static final java.lang.String RAW_RSA_ALGORITHM = "RSA/ECB/NOPADDING";
    private final com.google.crypto.tink.subtle.Enums.HashType mgf1Hash;
    private final java.security.interfaces.RSAPrivateCrtKey privateKey;
    private final java.security.interfaces.RSAPublicKey publicKey;
    private final int saltLength;
    private final com.google.crypto.tink.subtle.Enums.HashType sigHash;

    public RsaSsaPssSignJce(final java.security.interfaces.RSAPrivateCrtKey priv, com.google.crypto.tink.subtle.Enums.HashType sigHash, com.google.crypto.tink.subtle.Enums.HashType mgf1Hash, int saltLength) throws java.security.GeneralSecurityException {
        if (!FIPS.isCompatible()) {
            throw new java.security.GeneralSecurityException("Can not use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
        }
        com.google.crypto.tink.subtle.Validators.validateSignatureHash(sigHash);
        com.google.crypto.tink.subtle.Validators.validateRsaModulusSize(priv.getModulus().bitLength());
        com.google.crypto.tink.subtle.Validators.validateRsaPublicExponent(priv.getPublicExponent());
        this.privateKey = priv;
        java.security.KeyFactory kf = com.google.crypto.tink.subtle.EngineFactory.KEY_FACTORY.getInstance("RSA");
        this.publicKey = (java.security.interfaces.RSAPublicKey) kf.generatePublic(new java.security.spec.RSAPublicKeySpec(priv.getModulus(), priv.getPublicExponent()));
        this.sigHash = sigHash;
        this.mgf1Hash = mgf1Hash;
        this.saltLength = saltLength;
    }

    @Override // com.google.crypto.tink.PublicKeySign
    public byte[] sign(final byte[] data) throws java.security.GeneralSecurityException {
        int modBits = this.publicKey.getModulus().bitLength();
        byte[] em = emsaPssEncode(data, modBits - 1);
        return rsasp1(em);
    }

    private byte[] rsasp1(byte[] m) throws java.security.GeneralSecurityException {
        javax.crypto.Cipher decryptCipher = com.google.crypto.tink.subtle.EngineFactory.CIPHER.getInstance(RAW_RSA_ALGORITHM);
        decryptCipher.init(2, this.privateKey);
        byte[] c = decryptCipher.doFinal(m);
        javax.crypto.Cipher encryptCipher = com.google.crypto.tink.subtle.EngineFactory.CIPHER.getInstance(RAW_RSA_ALGORITHM);
        encryptCipher.init(1, this.publicKey);
        byte[] m0 = encryptCipher.doFinal(c);
        if (!new java.math.BigInteger(1, m).equals(new java.math.BigInteger(1, m0))) {
            throw new java.lang.RuntimeException("Security bug: RSA signature computation error");
        }
        return c;
    }

    private byte[] emsaPssEncode(byte[] m, int emBits) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.Validators.validateSignatureHash(this.sigHash);
        java.security.MessageDigest digest = com.google.crypto.tink.subtle.EngineFactory.MESSAGE_DIGEST.getInstance(com.google.crypto.tink.subtle.SubtleUtil.toDigestAlgo(this.sigHash));
        byte[] mHash = digest.digest(m);
        int hLen = digest.getDigestLength();
        int emLen = ((emBits - 1) / 8) + 1;
        int i = this.saltLength;
        if (emLen < hLen + i + 2) {
            throw new java.security.GeneralSecurityException("encoding error");
        }
        byte[] salt = com.google.crypto.tink.subtle.Random.randBytes(i);
        byte[] mPrime = new byte[hLen + 8 + this.saltLength];
        java.lang.System.arraycopy(mHash, 0, mPrime, 8, hLen);
        java.lang.System.arraycopy(salt, 0, mPrime, hLen + 8, salt.length);
        byte[] h = digest.digest(mPrime);
        byte[] db = new byte[(emLen - hLen) - 1];
        int i2 = this.saltLength;
        db[((emLen - i2) - hLen) - 2] = 1;
        java.lang.System.arraycopy(salt, 0, db, ((emLen - i2) - hLen) - 1, salt.length);
        byte[] dbMask = com.google.crypto.tink.subtle.SubtleUtil.mgf1(h, (emLen - hLen) - 1, this.mgf1Hash);
        byte[] maskedDb = new byte[(emLen - hLen) - 1];
        for (int i3 = 0; i3 < maskedDb.length; i3++) {
            maskedDb[i3] = (byte) (db[i3] ^ dbMask[i3]);
        }
        int i4 = 0;
        while (true) {
            byte[] salt2 = salt;
            java.security.MessageDigest digest2 = digest;
            byte[] db2 = db;
            byte[] dbMask2 = dbMask;
            if (i4 < (emLen * 8) - emBits) {
                int bytePos = i4 / 8;
                int bitPos = 7 - (i4 % 8);
                maskedDb[bytePos] = (byte) (maskedDb[bytePos] & (~(1 << bitPos)));
                i4++;
                salt = salt2;
                digest = digest2;
                db = db2;
                dbMask = dbMask2;
            } else {
                byte[] em = new byte[maskedDb.length + hLen + 1];
                java.lang.System.arraycopy(maskedDb, 0, em, 0, maskedDb.length);
                java.lang.System.arraycopy(h, 0, em, maskedDb.length, h.length);
                em[maskedDb.length + hLen] = -68;
                return em;
            }
        }
    }
}
