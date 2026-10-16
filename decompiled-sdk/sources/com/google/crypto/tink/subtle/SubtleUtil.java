package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class SubtleUtil {
    public static java.lang.String toEcdsaAlgo(com.google.crypto.tink.subtle.Enums.HashType hash) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.Validators.validateSignatureHash(hash);
        return hash + "withECDSA";
    }

    public static java.lang.String toRsaSsaPkcs1Algo(com.google.crypto.tink.subtle.Enums.HashType hash) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.Validators.validateSignatureHash(hash);
        return hash + "withRSA";
    }

    /* renamed from: com.google.crypto.tink.subtle.SubtleUtil$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$crypto$tink$subtle$Enums$HashType;

        static {
            int[] iArr = new int[com.google.crypto.tink.subtle.Enums.HashType.values().length];
            $SwitchMap$com$google$crypto$tink$subtle$Enums$HashType = iArr;
            try {
                iArr[com.google.crypto.tink.subtle.Enums.HashType.SHA1.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$subtle$Enums$HashType[com.google.crypto.tink.subtle.Enums.HashType.SHA224.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$subtle$Enums$HashType[com.google.crypto.tink.subtle.Enums.HashType.SHA256.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$subtle$Enums$HashType[com.google.crypto.tink.subtle.Enums.HashType.SHA384.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$subtle$Enums$HashType[com.google.crypto.tink.subtle.Enums.HashType.SHA512.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError e5) {
            }
        }
    }

    public static java.lang.String toDigestAlgo(com.google.crypto.tink.subtle.Enums.HashType hash) throws java.security.GeneralSecurityException {
        int i = com.google.crypto.tink.subtle.SubtleUtil.AnonymousClass1.$SwitchMap$com$google$crypto$tink$subtle$Enums$HashType[hash.ordinal()];
        if (i == 1) {
            return "SHA-1";
        }
        if (i == 2) {
            return "SHA-224";
        }
        if (i == 3) {
            return "SHA-256";
        }
        if (i == 4) {
            return "SHA-384";
        }
        if (i == 5) {
            return "SHA-512";
        }
        throw new java.security.GeneralSecurityException("Unsupported hash " + hash);
    }

    public static boolean isAndroid() throws java.lang.ClassNotFoundException {
        try {
            java.lang.Class.forName("android.app.Application", false, null);
            return true;
        } catch (java.lang.Exception e) {
            return false;
        }
    }

    public static int androidApiLevel() throws java.lang.ClassNotFoundException {
        try {
            java.lang.Class<?> buildVersion = java.lang.Class.forName("android.os.Build$VERSION");
            return buildVersion.getDeclaredField("SDK_INT").getInt(null);
        } catch (java.lang.ClassNotFoundException | java.lang.IllegalAccessException | java.lang.NoSuchFieldException e) {
            return -1;
        }
    }

    public static java.math.BigInteger bytes2Integer(byte[] bs) {
        return new java.math.BigInteger(1, bs);
    }

    public static byte[] integer2Bytes(java.math.BigInteger num, int intendedLength) throws java.security.GeneralSecurityException {
        byte[] b = num.toByteArray();
        if (b.length == intendedLength) {
            return b;
        }
        if (b.length > intendedLength + 1) {
            throw new java.security.GeneralSecurityException("integer too large");
        }
        if (b.length == intendedLength + 1) {
            if (b[0] == 0) {
                return java.util.Arrays.copyOfRange(b, 1, b.length);
            }
            throw new java.security.GeneralSecurityException("integer too large");
        }
        byte[] res = new byte[intendedLength];
        java.lang.System.arraycopy(b, 0, res, intendedLength - b.length, b.length);
        return res;
    }

    public static byte[] mgf1(byte[] mgfSeed, int maskLen, com.google.crypto.tink.subtle.Enums.HashType mgfHash) throws java.security.GeneralSecurityException {
        java.security.MessageDigest digest = com.google.crypto.tink.subtle.EngineFactory.MESSAGE_DIGEST.getInstance(toDigestAlgo(mgfHash));
        int hLen = digest.getDigestLength();
        byte[] t = new byte[maskLen];
        int tPos = 0;
        for (int counter = 0; counter <= (maskLen - 1) / hLen; counter++) {
            digest.reset();
            digest.update(mgfSeed);
            digest.update(integer2Bytes(java.math.BigInteger.valueOf(counter), 4));
            byte[] c = digest.digest();
            java.lang.System.arraycopy(c, 0, t, tPos, java.lang.Math.min(c.length, t.length - tPos));
            tPos += c.length;
        }
        return t;
    }

    public static void putAsUnsigedInt(java.nio.ByteBuffer buffer, long value) throws java.security.GeneralSecurityException {
        if (0 > value || value >= 4294967296L) {
            throw new java.security.GeneralSecurityException("Index out of range");
        }
        buffer.putInt((int) value);
    }
}
