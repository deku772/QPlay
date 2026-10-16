package com.google.crypto.tink.subtle;

@com.google.errorprone.annotations.Immutable
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class RsaSsaPssVerifyJce implements com.google.crypto.tink.PublicKeyVerify {
    public static final com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility FIPS = com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;
    private final com.google.crypto.tink.subtle.Enums.HashType mgf1Hash;
    private final java.security.interfaces.RSAPublicKey publicKey;
    private final int saltLength;
    private final com.google.crypto.tink.subtle.Enums.HashType sigHash;

    public RsaSsaPssVerifyJce(final java.security.interfaces.RSAPublicKey pubKey, com.google.crypto.tink.subtle.Enums.HashType sigHash, com.google.crypto.tink.subtle.Enums.HashType mgf1Hash, int saltLength) throws java.security.GeneralSecurityException {
        if (!FIPS.isCompatible()) {
            throw new java.security.GeneralSecurityException("Can not use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
        }
        com.google.crypto.tink.subtle.Validators.validateSignatureHash(sigHash);
        com.google.crypto.tink.subtle.Validators.validateRsaModulusSize(pubKey.getModulus().bitLength());
        com.google.crypto.tink.subtle.Validators.validateRsaPublicExponent(pubKey.getPublicExponent());
        this.publicKey = pubKey;
        this.sigHash = sigHash;
        this.mgf1Hash = mgf1Hash;
        this.saltLength = saltLength;
    }

    @Override // com.google.crypto.tink.PublicKeyVerify
    public void verify(final byte[] signature, final byte[] data) throws java.security.GeneralSecurityException {
        java.math.BigInteger e = this.publicKey.getPublicExponent();
        java.math.BigInteger n = this.publicKey.getModulus();
        int nLengthInBytes = (n.bitLength() + 7) / 8;
        int mLen = ((n.bitLength() - 1) + 7) / 8;
        if (nLengthInBytes != signature.length) {
            throw new java.security.GeneralSecurityException("invalid signature's length");
        }
        java.math.BigInteger s = com.google.crypto.tink.subtle.SubtleUtil.bytes2Integer(signature);
        if (s.compareTo(n) >= 0) {
            throw new java.security.GeneralSecurityException("signature out of range");
        }
        java.math.BigInteger m = s.modPow(e, n);
        byte[] em = com.google.crypto.tink.subtle.SubtleUtil.integer2Bytes(m, mLen);
        emsaPssVerify(data, em, n.bitLength() - 1);
    }

    private void emsaPssVerify(byte[] m, byte[] em, int emBits) throws java.security.GeneralSecurityException {
        java.lang.String str;
        com.google.crypto.tink.subtle.Validators.validateSignatureHash(this.sigHash);
        java.security.MessageDigest digest = com.google.crypto.tink.subtle.EngineFactory.MESSAGE_DIGEST.getInstance(com.google.crypto.tink.subtle.SubtleUtil.toDigestAlgo(this.sigHash));
        byte[] mHash = digest.digest(m);
        int hLen = digest.getDigestLength();
        int emLen = em.length;
        java.lang.String str2 = "inconsistent";
        if (emLen < this.saltLength + hLen + 2) {
            throw new java.security.GeneralSecurityException("inconsistent");
        }
        if (em[em.length - 1] != -68) {
            throw new java.security.GeneralSecurityException("inconsistent");
        }
        byte[] maskedDb = java.util.Arrays.copyOf(em, (emLen - hLen) - 1);
        byte[] h = java.util.Arrays.copyOfRange(em, maskedDb.length, maskedDb.length + hLen);
        int i = 0;
        while (true) {
            byte[] h2 = h;
            java.security.MessageDigest digest2 = digest;
            if (i >= (emLen * 8) - emBits) {
                byte[] dbMask = com.google.crypto.tink.subtle.SubtleUtil.mgf1(h2, (emLen - hLen) - 1, this.mgf1Hash);
                byte[] db = new byte[dbMask.length];
                for (int i2 = 0; i2 < db.length; i2++) {
                    db[i2] = (byte) (dbMask[i2] ^ maskedDb[i2]);
                }
                int i3 = 0;
                while (true) {
                    byte[] maskedDb2 = maskedDb;
                    str = str2;
                    if (i3 > (emLen * 8) - emBits) {
                        break;
                    }
                    int bytePos = i3 / 8;
                    int bitPos = 7 - (i3 % 8);
                    db[bytePos] = (byte) (db[bytePos] & (~(1 << bitPos)));
                    i3++;
                    str2 = str;
                    maskedDb = maskedDb2;
                }
                int i4 = 0;
                while (true) {
                    int i5 = this.saltLength;
                    if (i4 < ((emLen - hLen) - i5) - 2) {
                        if (db[i4] == 0) {
                            i4++;
                        } else {
                            throw new java.security.GeneralSecurityException(str);
                        }
                    } else {
                        int i6 = emLen - hLen;
                        if (db[(i6 - i5) - 2] != 1) {
                            throw new java.security.GeneralSecurityException(str);
                        }
                        byte[] salt = java.util.Arrays.copyOfRange(db, db.length - i5, db.length);
                        byte[] mPrime = new byte[hLen + 8 + this.saltLength];
                        java.lang.System.arraycopy(mHash, 0, mPrime, 8, mHash.length);
                        java.lang.System.arraycopy(salt, 0, mPrime, hLen + 8, salt.length);
                        byte[] hPrime = digest2.digest(mPrime);
                        if (!com.google.crypto.tink.subtle.Bytes.equal(hPrime, h2)) {
                            throw new java.security.GeneralSecurityException(str);
                        }
                        return;
                    }
                }
            } else {
                int bitPos2 = 7 - (i % 8);
                if (((maskedDb[i / 8] >> bitPos2) & 1) == 0) {
                    i++;
                    h = h2;
                    digest = digest2;
                } else {
                    throw new java.security.GeneralSecurityException("inconsistent");
                }
            }
        }
    }
}
