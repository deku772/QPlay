package com.google.crypto.tink.hybrid;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class HybridUtil {
    HybridUtil() {
    }

    public static void validate(com.google.crypto.tink.proto.EciesAeadHkdfParams params) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.subtle.EllipticCurves.getCurveSpec(toCurveType(params.getKemParams().getCurveType()));
        toHmacAlgo(params.getKemParams().getHkdfHashType());
        if (params.getEcPointFormat() == com.google.crypto.tink.proto.EcPointFormat.UNKNOWN_FORMAT) {
            throw new java.security.GeneralSecurityException("unknown EC point format");
        }
        com.google.crypto.tink.Registry.newKeyData(params.getDemParams().getAeadDem());
    }

    public static java.lang.String toHmacAlgo(com.google.crypto.tink.proto.HashType hash) throws java.security.NoSuchAlgorithmException {
        int i = com.google.crypto.tink.hybrid.HybridUtil.AnonymousClass1.$SwitchMap$com$google$crypto$tink$proto$HashType[hash.ordinal()];
        if (i == 1) {
            return "HmacSha1";
        }
        if (i == 2) {
            return "HmacSha224";
        }
        if (i == 3) {
            return "HmacSha256";
        }
        if (i == 4) {
            return "HmacSha384";
        }
        if (i == 5) {
            return "HmacSha512";
        }
        throw new java.security.NoSuchAlgorithmException("hash unsupported for HMAC: " + hash);
    }

    public static com.google.crypto.tink.subtle.EllipticCurves.CurveType toCurveType(com.google.crypto.tink.proto.EllipticCurveType type) throws java.security.GeneralSecurityException {
        int i = com.google.crypto.tink.hybrid.HybridUtil.AnonymousClass1.$SwitchMap$com$google$crypto$tink$proto$EllipticCurveType[type.ordinal()];
        if (i == 1) {
            return com.google.crypto.tink.subtle.EllipticCurves.CurveType.NIST_P256;
        }
        if (i == 2) {
            return com.google.crypto.tink.subtle.EllipticCurves.CurveType.NIST_P384;
        }
        if (i == 3) {
            return com.google.crypto.tink.subtle.EllipticCurves.CurveType.NIST_P521;
        }
        throw new java.security.GeneralSecurityException("unknown curve type: " + type);
    }

    /* renamed from: com.google.crypto.tink.hybrid.HybridUtil$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$crypto$tink$proto$EcPointFormat;
        static final /* synthetic */ int[] $SwitchMap$com$google$crypto$tink$proto$EllipticCurveType;
        static final /* synthetic */ int[] $SwitchMap$com$google$crypto$tink$proto$HashType;

        static {
            int[] iArr = new int[com.google.crypto.tink.proto.EcPointFormat.values().length];
            $SwitchMap$com$google$crypto$tink$proto$EcPointFormat = iArr;
            try {
                iArr[com.google.crypto.tink.proto.EcPointFormat.UNCOMPRESSED.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$EcPointFormat[com.google.crypto.tink.proto.EcPointFormat.DO_NOT_USE_CRUNCHY_UNCOMPRESSED.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$EcPointFormat[com.google.crypto.tink.proto.EcPointFormat.COMPRESSED.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e3) {
            }
            int[] iArr2 = new int[com.google.crypto.tink.proto.EllipticCurveType.values().length];
            $SwitchMap$com$google$crypto$tink$proto$EllipticCurveType = iArr2;
            try {
                iArr2[com.google.crypto.tink.proto.EllipticCurveType.NIST_P256.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$EllipticCurveType[com.google.crypto.tink.proto.EllipticCurveType.NIST_P384.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$EllipticCurveType[com.google.crypto.tink.proto.EllipticCurveType.NIST_P521.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e6) {
            }
            int[] iArr3 = new int[com.google.crypto.tink.proto.HashType.values().length];
            $SwitchMap$com$google$crypto$tink$proto$HashType = iArr3;
            try {
                iArr3[com.google.crypto.tink.proto.HashType.SHA1.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$HashType[com.google.crypto.tink.proto.HashType.SHA224.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$HashType[com.google.crypto.tink.proto.HashType.SHA256.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$HashType[com.google.crypto.tink.proto.HashType.SHA384.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$HashType[com.google.crypto.tink.proto.HashType.SHA512.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError e11) {
            }
        }
    }

    public static com.google.crypto.tink.subtle.EllipticCurves.PointFormatType toPointFormatType(com.google.crypto.tink.proto.EcPointFormat format) throws java.security.GeneralSecurityException {
        int i = com.google.crypto.tink.hybrid.HybridUtil.AnonymousClass1.$SwitchMap$com$google$crypto$tink$proto$EcPointFormat[format.ordinal()];
        if (i == 1) {
            return com.google.crypto.tink.subtle.EllipticCurves.PointFormatType.UNCOMPRESSED;
        }
        if (i == 2) {
            return com.google.crypto.tink.subtle.EllipticCurves.PointFormatType.DO_NOT_USE_CRUNCHY_UNCOMPRESSED;
        }
        if (i == 3) {
            return com.google.crypto.tink.subtle.EllipticCurves.PointFormatType.COMPRESSED;
        }
        throw new java.security.GeneralSecurityException("unknown point format: " + format);
    }
}
