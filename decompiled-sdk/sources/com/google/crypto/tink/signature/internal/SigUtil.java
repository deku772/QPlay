package com.google.crypto.tink.signature.internal;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class SigUtil {
    static final java.lang.String INVALID_PARAMS = "Invalid ECDSA parameters";

    public static void validateEcdsaParams(com.google.crypto.tink.proto.EcdsaParams params) throws java.security.GeneralSecurityException {
        com.google.crypto.tink.proto.EcdsaSignatureEncoding encoding = params.getEncoding();
        com.google.crypto.tink.proto.HashType hash = params.getHashType();
        com.google.crypto.tink.proto.EllipticCurveType curve = params.getCurve();
        int i = com.google.crypto.tink.signature.internal.SigUtil.AnonymousClass1.$SwitchMap$com$google$crypto$tink$proto$EcdsaSignatureEncoding[encoding.ordinal()];
        if (i != 1 && i != 2) {
            throw new java.security.GeneralSecurityException("unsupported signature encoding");
        }
        int i2 = com.google.crypto.tink.signature.internal.SigUtil.AnonymousClass1.$SwitchMap$com$google$crypto$tink$proto$EllipticCurveType[curve.ordinal()];
        if (i2 == 1) {
            if (hash != com.google.crypto.tink.proto.HashType.SHA256) {
                throw new java.security.GeneralSecurityException(INVALID_PARAMS);
            }
        } else if (i2 == 2) {
            if (hash != com.google.crypto.tink.proto.HashType.SHA384 && hash != com.google.crypto.tink.proto.HashType.SHA512) {
                throw new java.security.GeneralSecurityException(INVALID_PARAMS);
            }
        } else {
            if (i2 == 3) {
                if (hash != com.google.crypto.tink.proto.HashType.SHA512) {
                    throw new java.security.GeneralSecurityException(INVALID_PARAMS);
                }
                return;
            }
            throw new java.security.GeneralSecurityException(INVALID_PARAMS);
        }
    }

    public static void validateRsaSsaPkcs1Params(com.google.crypto.tink.proto.RsaSsaPkcs1Params params) throws java.security.GeneralSecurityException {
        toHashType(params.getHashType());
    }

    public static void validateRsaSsaPssParams(com.google.crypto.tink.proto.RsaSsaPssParams params) throws java.security.GeneralSecurityException {
        toHashType(params.getSigHash());
        if (params.getSigHash() != params.getMgf1Hash()) {
            throw new java.security.GeneralSecurityException("MGF1 hash is different from signature hash");
        }
        if (params.getSaltLength() < 0) {
            throw new java.security.GeneralSecurityException("salt length is negative");
        }
    }

    /* renamed from: com.google.crypto.tink.signature.internal.SigUtil$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$crypto$tink$proto$EcdsaSignatureEncoding;
        static final /* synthetic */ int[] $SwitchMap$com$google$crypto$tink$proto$EllipticCurveType;
        static final /* synthetic */ int[] $SwitchMap$com$google$crypto$tink$proto$HashType;

        static {
            int[] iArr = new int[com.google.crypto.tink.proto.HashType.values().length];
            $SwitchMap$com$google$crypto$tink$proto$HashType = iArr;
            try {
                iArr[com.google.crypto.tink.proto.HashType.SHA256.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$HashType[com.google.crypto.tink.proto.HashType.SHA384.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$HashType[com.google.crypto.tink.proto.HashType.SHA512.ordinal()] = 3;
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
            int[] iArr3 = new int[com.google.crypto.tink.proto.EcdsaSignatureEncoding.values().length];
            $SwitchMap$com$google$crypto$tink$proto$EcdsaSignatureEncoding = iArr3;
            try {
                iArr3[com.google.crypto.tink.proto.EcdsaSignatureEncoding.DER.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$EcdsaSignatureEncoding[com.google.crypto.tink.proto.EcdsaSignatureEncoding.IEEE_P1363.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e8) {
            }
        }
    }

    public static com.google.crypto.tink.subtle.Enums.HashType toHashType(com.google.crypto.tink.proto.HashType hash) throws java.security.GeneralSecurityException {
        int i = com.google.crypto.tink.signature.internal.SigUtil.AnonymousClass1.$SwitchMap$com$google$crypto$tink$proto$HashType[hash.ordinal()];
        if (i == 1) {
            return com.google.crypto.tink.subtle.Enums.HashType.SHA256;
        }
        if (i == 2) {
            return com.google.crypto.tink.subtle.Enums.HashType.SHA384;
        }
        if (i == 3) {
            return com.google.crypto.tink.subtle.Enums.HashType.SHA512;
        }
        throw new java.security.GeneralSecurityException("unsupported hash type: " + hash.name());
    }

    public static com.google.crypto.tink.subtle.EllipticCurves.CurveType toCurveType(com.google.crypto.tink.proto.EllipticCurveType type) throws java.security.GeneralSecurityException {
        int i = com.google.crypto.tink.signature.internal.SigUtil.AnonymousClass1.$SwitchMap$com$google$crypto$tink$proto$EllipticCurveType[type.ordinal()];
        if (i == 1) {
            return com.google.crypto.tink.subtle.EllipticCurves.CurveType.NIST_P256;
        }
        if (i == 2) {
            return com.google.crypto.tink.subtle.EllipticCurves.CurveType.NIST_P384;
        }
        if (i == 3) {
            return com.google.crypto.tink.subtle.EllipticCurves.CurveType.NIST_P521;
        }
        throw new java.security.GeneralSecurityException("unknown curve type: " + type.name());
    }

    public static com.google.crypto.tink.subtle.EllipticCurves.EcdsaEncoding toEcdsaEncoding(com.google.crypto.tink.proto.EcdsaSignatureEncoding encoding) throws java.security.GeneralSecurityException {
        int i = com.google.crypto.tink.signature.internal.SigUtil.AnonymousClass1.$SwitchMap$com$google$crypto$tink$proto$EcdsaSignatureEncoding[encoding.ordinal()];
        if (i == 1) {
            return com.google.crypto.tink.subtle.EllipticCurves.EcdsaEncoding.DER;
        }
        if (i == 2) {
            return com.google.crypto.tink.subtle.EllipticCurves.EcdsaEncoding.IEEE_P1363;
        }
        throw new java.security.GeneralSecurityException("unknown ECDSA encoding: " + encoding.name());
    }

    private SigUtil() {
    }
}
