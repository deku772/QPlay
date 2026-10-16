package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class EllipticCurves {

    public enum CurveType {
        NIST_P256,
        NIST_P384,
        NIST_P521
    }

    public enum EcdsaEncoding {
        IEEE_P1363,
        DER
    }

    public enum PointFormatType {
        UNCOMPRESSED,
        COMPRESSED,
        DO_NOT_USE_CRUNCHY_UNCOMPRESSED
    }

    public static java.security.spec.ECParameterSpec getNistP256Params() {
        return getNistCurveSpec("115792089210356248762697446949407573530086143415290314195533631308867097853951", "115792089210356248762697446949407573529996955224135760342422259061068512044369", "5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b", "6b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296", "4fe342e2fe1a7f9b8ee7eb4a7c0f9e162bce33576b315ececbb6406837bf51f5");
    }

    public static java.security.spec.ECParameterSpec getNistP384Params() {
        return getNistCurveSpec("39402006196394479212279040100143613805079739270465446667948293404245721771496870329047266088258938001861606973112319", "39402006196394479212279040100143613805079739270465446667946905279627659399113263569398956308152294913554433653942643", "b3312fa7e23ee7e4988e056be3f82d19181d9c6efe8141120314088f5013875ac656398d8a2ed19d2a85c8edd3ec2aef", "aa87ca22be8b05378eb1c71ef320ad746e1d3b628ba79b9859f741e082542a385502f25dbf55296c3a545e3872760ab7", "3617de4a96262c6f5d9e98bf9292dc29f8f41dbd289a147ce9da3113b5f0b8c00a60b1ce1d7e819d7a431d7c90ea0e5f");
    }

    public static java.security.spec.ECParameterSpec getNistP521Params() {
        return getNistCurveSpec("6864797660130609714981900799081393217269435300143305409394463459185543183397656052122559640661454554977296311391480858037121987999716643812574028291115057151", "6864797660130609714981900799081393217269435300143305409394463459185543183397655394245057746333217197532963996371363321113864768612440380340372808892707005449", "051953eb9618e1c9a1f929a21a0b68540eea2da725b99b315f3b8b489918ef109e156193951ec7e937b1652c0bd3bb1bf073573df883d2c34f1ef451fd46b503f00", "c6858e06b70404e9cd9e3ecb662395b4429c648139053fb521f828af606b4d3dbaa14b5e77efe75928fe1dc127a2ffa8de3348b3c1856a429bf97e7e31c2e5bd66", "11839296a789a3bc0045c8a5fb42c7d1bd998f54449579b446817afbd17273e662c97ee72995ef42640c550b9013fad0761353c7086a272c24088be94769fd16650");
    }

    static void checkPointOnCurve(java.security.spec.ECPoint point, java.security.spec.EllipticCurve ec) throws java.security.GeneralSecurityException {
        java.math.BigInteger p = getModulus(ec);
        java.math.BigInteger x = point.getAffineX();
        java.math.BigInteger y = point.getAffineY();
        if (x == null || y == null) {
            throw new java.security.GeneralSecurityException("point is at infinity");
        }
        if (x.signum() == -1 || x.compareTo(p) >= 0) {
            throw new java.security.GeneralSecurityException("x is out of range");
        }
        if (y.signum() == -1 || y.compareTo(p) >= 0) {
            throw new java.security.GeneralSecurityException("y is out of range");
        }
        java.math.BigInteger lhs = y.multiply(y).mod(p);
        java.math.BigInteger rhs = x.multiply(x).add(ec.getA()).multiply(x).add(ec.getB()).mod(p);
        if (!lhs.equals(rhs)) {
            throw new java.security.GeneralSecurityException("Point is not on curve");
        }
    }

    static void checkPublicKey(java.security.interfaces.ECPublicKey key) throws java.security.GeneralSecurityException {
        checkPointOnCurve(key.getW(), key.getParams().getCurve());
    }

    public static boolean isNistEcParameterSpec(java.security.spec.ECParameterSpec spec) {
        return isSameEcParameterSpec(spec, getNistP256Params()) || isSameEcParameterSpec(spec, getNistP384Params()) || isSameEcParameterSpec(spec, getNistP521Params());
    }

    public static boolean isSameEcParameterSpec(java.security.spec.ECParameterSpec one, java.security.spec.ECParameterSpec two) {
        return one.getCurve().equals(two.getCurve()) && one.getGenerator().equals(two.getGenerator()) && one.getOrder().equals(two.getOrder()) && one.getCofactor() == two.getCofactor();
    }

    public static void validatePublicKey(java.security.interfaces.ECPublicKey publicKey, java.security.interfaces.ECPrivateKey privateKey) throws java.security.GeneralSecurityException {
        validatePublicKeySpec(publicKey, privateKey);
        checkPointOnCurve(publicKey.getW(), privateKey.getParams().getCurve());
    }

    static void validatePublicKeySpec(java.security.interfaces.ECPublicKey publicKey, java.security.interfaces.ECPrivateKey privateKey) throws java.security.GeneralSecurityException {
        try {
            java.security.spec.ECParameterSpec publicKeySpec = publicKey.getParams();
            java.security.spec.ECParameterSpec privateKeySpec = privateKey.getParams();
            if (!isSameEcParameterSpec(publicKeySpec, privateKeySpec)) {
                throw new java.security.GeneralSecurityException("invalid public key spec");
            }
        } catch (java.lang.IllegalArgumentException | java.lang.NullPointerException ex) {
            throw new java.security.GeneralSecurityException(ex.toString());
        }
    }

    public static java.math.BigInteger getModulus(java.security.spec.EllipticCurve curve) throws java.security.GeneralSecurityException {
        java.security.spec.ECField field = curve.getField();
        if (field instanceof java.security.spec.ECFieldFp) {
            return ((java.security.spec.ECFieldFp) field).getP();
        }
        throw new java.security.GeneralSecurityException("Only curves over prime order fields are supported");
    }

    public static int fieldSizeInBits(java.security.spec.EllipticCurve curve) throws java.security.GeneralSecurityException {
        return getModulus(curve).subtract(java.math.BigInteger.ONE).bitLength();
    }

    public static int fieldSizeInBytes(java.security.spec.EllipticCurve curve) throws java.security.GeneralSecurityException {
        return (fieldSizeInBits(curve) + 7) / 8;
    }

    private static java.security.spec.ECParameterSpec getNistCurveSpec(java.lang.String decimalP, java.lang.String decimalN, java.lang.String hexB, java.lang.String hexGX, java.lang.String hexGY) {
        java.math.BigInteger p = new java.math.BigInteger(decimalP);
        java.math.BigInteger n = new java.math.BigInteger(decimalN);
        java.math.BigInteger three = new java.math.BigInteger("3");
        java.math.BigInteger a = p.subtract(three);
        java.math.BigInteger b = new java.math.BigInteger(hexB, 16);
        java.math.BigInteger gx = new java.math.BigInteger(hexGX, 16);
        java.math.BigInteger gy = new java.math.BigInteger(hexGY, 16);
        java.security.spec.ECFieldFp fp = new java.security.spec.ECFieldFp(p);
        java.security.spec.EllipticCurve curveSpec = new java.security.spec.EllipticCurve(fp, a, b);
        java.security.spec.ECPoint g = new java.security.spec.ECPoint(gx, gy);
        java.security.spec.ECParameterSpec ecSpec = new java.security.spec.ECParameterSpec(curveSpec, g, n, 1);
        return ecSpec;
    }

    protected static java.math.BigInteger modSqrt(java.math.BigInteger x, java.math.BigInteger p) throws java.security.GeneralSecurityException {
        if (p.signum() != 1) {
            throw new java.security.InvalidAlgorithmParameterException("p must be positive");
        }
        java.math.BigInteger x2 = x.mod(p);
        java.math.BigInteger squareRoot = null;
        if (x2.equals(java.math.BigInteger.ZERO)) {
            return java.math.BigInteger.ZERO;
        }
        if (!p.testBit(0) || !p.testBit(1)) {
            if (p.testBit(0) && !p.testBit(1)) {
                java.math.BigInteger a = java.math.BigInteger.ONE;
                java.math.BigInteger q1 = p.subtract(java.math.BigInteger.ONE).shiftRight(1);
                int tries = 0;
                while (true) {
                    java.math.BigInteger d = a.multiply(a).subtract(x2).mod(p);
                    if (d.equals(java.math.BigInteger.ZERO)) {
                        return a;
                    }
                    java.math.BigInteger t = d.modPow(q1, p);
                    if (!t.add(java.math.BigInteger.ONE).equals(p)) {
                        java.math.BigInteger v = java.math.BigInteger.ONE;
                        if (!t.equals(v)) {
                            throw new java.security.InvalidAlgorithmParameterException("p is not prime");
                        }
                        a = a.add(java.math.BigInteger.ONE);
                        tries++;
                        if (tries == 128 && !p.isProbablePrime(80)) {
                            throw new java.security.InvalidAlgorithmParameterException("p is not prime");
                        }
                    } else {
                        java.math.BigInteger q = p.add(java.math.BigInteger.ONE).shiftRight(1);
                        java.math.BigInteger u = a;
                        java.math.BigInteger v2 = java.math.BigInteger.ONE;
                        for (int bit = q.bitLength() - 2; bit >= 0; bit--) {
                            java.math.BigInteger tmp = u.multiply(v2);
                            u = u.multiply(u).add(v2.multiply(v2).mod(p).multiply(d)).mod(p);
                            v2 = tmp.add(tmp).mod(p);
                            if (q.testBit(bit)) {
                                java.math.BigInteger tmp2 = u.multiply(a).add(v2.multiply(d)).mod(p);
                                v2 = a.multiply(v2).add(u).mod(p);
                                u = tmp2;
                            }
                        }
                        squareRoot = u;
                    }
                }
            }
        } else {
            squareRoot = x2.modPow(p.add(java.math.BigInteger.ONE).shiftRight(2), p);
        }
        if (squareRoot != null && squareRoot.multiply(squareRoot).mod(p).compareTo(x2) != 0) {
            throw new java.security.GeneralSecurityException("Could not find a modular square root");
        }
        return squareRoot;
    }

    public static java.math.BigInteger getY(java.math.BigInteger x, boolean lsb, java.security.spec.EllipticCurve curve) throws java.security.GeneralSecurityException {
        java.math.BigInteger p = getModulus(curve);
        java.math.BigInteger a = curve.getA();
        java.math.BigInteger b = curve.getB();
        java.math.BigInteger rhs = x.multiply(x).add(a).multiply(x).add(b).mod(p);
        java.math.BigInteger y = modSqrt(rhs, p);
        if (lsb != y.testBit(0)) {
            return p.subtract(y).mod(p);
        }
        return y;
    }

    private static byte[] toMinimalSignedNumber(byte[] bs) {
        int start = 0;
        while (start < bs.length && bs[start] == 0) {
            start++;
        }
        if (start == bs.length) {
            start = bs.length - 1;
        }
        int extraZero = 0;
        if ((bs[start] & com.google.common.primitives.UnsignedBytes.MAX_POWER_OF_TWO) == 128) {
            extraZero = 1;
        }
        byte[] res = new byte[(bs.length - start) + extraZero];
        java.lang.System.arraycopy(bs, start, res, extraZero, bs.length - start);
        return res;
    }

    public static byte[] ecdsaIeee2Der(byte[] ieee) throws java.security.GeneralSecurityException {
        byte[] der;
        int offset;
        if (ieee.length % 2 != 0 || ieee.length == 0 || ieee.length > 132) {
            throw new java.security.GeneralSecurityException("Invalid IEEE_P1363 encoding");
        }
        byte[] r = toMinimalSignedNumber(java.util.Arrays.copyOf(ieee, ieee.length / 2));
        byte[] s = toMinimalSignedNumber(java.util.Arrays.copyOfRange(ieee, ieee.length / 2, ieee.length));
        int length = r.length + 2 + 1 + 1 + s.length;
        if (length >= 128) {
            der = new byte[length + 3];
            int offset2 = 0 + 1;
            der[0] = 48;
            int offset3 = offset2 + 1;
            der[offset2] = -127;
            offset = offset3 + 1;
            der[offset3] = (byte) length;
        } else {
            der = new byte[length + 2];
            int offset4 = 0 + 1;
            der[0] = 48;
            offset = offset4 + 1;
            der[offset4] = (byte) length;
        }
        int offset5 = offset + 1;
        der[offset] = 2;
        int offset6 = offset5 + 1;
        der[offset5] = (byte) r.length;
        java.lang.System.arraycopy(r, 0, der, offset6, r.length);
        int offset7 = offset6 + r.length;
        int offset8 = offset7 + 1;
        der[offset7] = 2;
        der[offset8] = (byte) s.length;
        java.lang.System.arraycopy(s, 0, der, offset8 + 1, s.length);
        return der;
    }

    public static byte[] ecdsaDer2Ieee(byte[] der, int ieeeLength) throws java.security.GeneralSecurityException {
        if (!isValidDerEncoding(der)) {
            throw new java.security.GeneralSecurityException("Invalid DER encoding");
        }
        byte[] ieee = new byte[ieeeLength];
        int length = der[1] & 255;
        int offset = 2;
        if (length >= 128) {
            offset = 2 + 1;
        }
        int offset2 = offset + 1;
        int offset3 = offset2 + 1;
        int rLength = der[offset2];
        int extraZero = 0;
        if (der[offset3] == 0) {
            extraZero = 1;
        }
        java.lang.System.arraycopy(der, offset3 + extraZero, ieee, ((ieeeLength / 2) - rLength) + extraZero, rLength - extraZero);
        int offset4 = offset3 + rLength + 1;
        int offset5 = offset4 + 1;
        int sLength = der[offset4];
        int extraZero2 = 0;
        if (der[offset5] == 0) {
            extraZero2 = 1;
        }
        java.lang.System.arraycopy(der, offset5 + extraZero2, ieee, (ieeeLength - sLength) + extraZero2, sLength - extraZero2);
        return ieee;
    }

    public static boolean isValidDerEncoding(final byte[] sig) {
        if (sig.length < 8 || sig[0] != 48) {
            return false;
        }
        int totalLen = sig[1] & com.google.common.primitives.UnsignedBytes.MAX_VALUE;
        int totalLenLen = 1;
        if (totalLen == 129) {
            totalLenLen = 2;
            totalLen = sig[2] & com.google.common.primitives.UnsignedBytes.MAX_VALUE;
            if (totalLen < 128) {
                return false;
            }
        } else if (totalLen == 128 || totalLen > 129) {
            return false;
        }
        if (totalLen != (sig.length - 1) - totalLenLen || sig[totalLenLen + 1] != 2) {
            return false;
        }
        int rLen = sig[totalLenLen + 1 + 1] & com.google.common.primitives.UnsignedBytes.MAX_VALUE;
        if (totalLenLen + 1 + 1 + 1 + rLen + 1 >= sig.length || rLen == 0 || (sig[totalLenLen + 3] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) >= 128) {
            return false;
        }
        if ((rLen > 1 && sig[totalLenLen + 3] == 0 && (sig[totalLenLen + 4] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) < 128) || sig[totalLenLen + 3 + rLen] != 2) {
            return false;
        }
        int sLen = sig[totalLenLen + 1 + 1 + 1 + rLen + 1] & com.google.common.primitives.UnsignedBytes.MAX_VALUE;
        if (totalLenLen + 1 + 1 + 1 + rLen + 1 + 1 + sLen == sig.length && sLen != 0 && (sig[totalLenLen + 5 + rLen] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) < 128) {
            return sLen <= 1 || sig[(totalLenLen + 5) + rLen] != 0 || (sig[(totalLenLen + 6) + rLen] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) >= 128;
        }
        return false;
    }

    public static int encodingSizeInBytes(java.security.spec.EllipticCurve curve, com.google.crypto.tink.subtle.EllipticCurves.PointFormatType format) throws java.security.GeneralSecurityException {
        int coordinateSize = fieldSizeInBytes(curve);
        int i = com.google.crypto.tink.subtle.EllipticCurves.AnonymousClass1.$SwitchMap$com$google$crypto$tink$subtle$EllipticCurves$PointFormatType[format.ordinal()];
        if (i == 1) {
            return (coordinateSize * 2) + 1;
        }
        if (i == 2) {
            return coordinateSize * 2;
        }
        if (i == 3) {
            return coordinateSize + 1;
        }
        throw new java.security.GeneralSecurityException("unknown EC point format");
    }

    @java.lang.Deprecated
    public static java.security.spec.ECPoint ecPointDecode(java.security.spec.EllipticCurve curve, com.google.crypto.tink.subtle.EllipticCurves.PointFormatType format, byte[] encoded) throws java.security.GeneralSecurityException {
        return pointDecode(curve, format, encoded);
    }

    public static java.security.spec.ECPoint pointDecode(com.google.crypto.tink.subtle.EllipticCurves.CurveType curveType, com.google.crypto.tink.subtle.EllipticCurves.PointFormatType format, byte[] encoded) throws java.security.GeneralSecurityException {
        return pointDecode(getCurveSpec(curveType).getCurve(), format, encoded);
    }

    public static java.security.spec.ECPoint pointDecode(java.security.spec.EllipticCurve curve, com.google.crypto.tink.subtle.EllipticCurves.PointFormatType format, byte[] encoded) throws java.security.GeneralSecurityException {
        boolean lsb;
        int coordinateSize = fieldSizeInBytes(curve);
        int i = com.google.crypto.tink.subtle.EllipticCurves.AnonymousClass1.$SwitchMap$com$google$crypto$tink$subtle$EllipticCurves$PointFormatType[format.ordinal()];
        if (i == 1) {
            if (encoded.length != (coordinateSize * 2) + 1) {
                throw new java.security.GeneralSecurityException("invalid point size");
            }
            if (encoded[0] != 4) {
                throw new java.security.GeneralSecurityException("invalid point format");
            }
            java.math.BigInteger x = new java.math.BigInteger(1, java.util.Arrays.copyOfRange(encoded, 1, coordinateSize + 1));
            java.math.BigInteger y = new java.math.BigInteger(1, java.util.Arrays.copyOfRange(encoded, coordinateSize + 1, encoded.length));
            java.security.spec.ECPoint point = new java.security.spec.ECPoint(x, y);
            checkPointOnCurve(point, curve);
            return point;
        }
        if (i == 2) {
            if (encoded.length != coordinateSize * 2) {
                throw new java.security.GeneralSecurityException("invalid point size");
            }
            java.math.BigInteger x2 = new java.math.BigInteger(1, java.util.Arrays.copyOfRange(encoded, 0, coordinateSize));
            java.math.BigInteger y2 = new java.math.BigInteger(1, java.util.Arrays.copyOfRange(encoded, coordinateSize, encoded.length));
            java.security.spec.ECPoint point2 = new java.security.spec.ECPoint(x2, y2);
            checkPointOnCurve(point2, curve);
            return point2;
        }
        if (i == 3) {
            java.math.BigInteger p = getModulus(curve);
            if (encoded.length != coordinateSize + 1) {
                throw new java.security.GeneralSecurityException("compressed point has wrong length");
            }
            if (encoded[0] == 2) {
                lsb = false;
            } else if (encoded[0] == 3) {
                lsb = true;
            } else {
                throw new java.security.GeneralSecurityException("invalid format");
            }
            java.math.BigInteger x3 = new java.math.BigInteger(1, java.util.Arrays.copyOfRange(encoded, 1, encoded.length));
            if (x3.signum() == -1 || x3.compareTo(p) >= 0) {
                throw new java.security.GeneralSecurityException("x is out of range");
            }
            java.math.BigInteger y3 = getY(x3, lsb, curve);
            return new java.security.spec.ECPoint(x3, y3);
        }
        throw new java.security.GeneralSecurityException("invalid format:" + format);
    }

    public static byte[] pointEncode(com.google.crypto.tink.subtle.EllipticCurves.CurveType curveType, com.google.crypto.tink.subtle.EllipticCurves.PointFormatType format, java.security.spec.ECPoint point) throws java.security.GeneralSecurityException {
        return pointEncode(getCurveSpec(curveType).getCurve(), format, point);
    }

    public static byte[] pointEncode(java.security.spec.EllipticCurve curve, com.google.crypto.tink.subtle.EllipticCurves.PointFormatType format, java.security.spec.ECPoint point) throws java.security.GeneralSecurityException {
        checkPointOnCurve(point, curve);
        int coordinateSize = fieldSizeInBytes(curve);
        int i = com.google.crypto.tink.subtle.EllipticCurves.AnonymousClass1.$SwitchMap$com$google$crypto$tink$subtle$EllipticCurves$PointFormatType[format.ordinal()];
        if (i == 1) {
            byte[] encoded = new byte[(coordinateSize * 2) + 1];
            byte[] x = point.getAffineX().toByteArray();
            byte[] y = point.getAffineY().toByteArray();
            java.lang.System.arraycopy(y, 0, encoded, ((coordinateSize * 2) + 1) - y.length, y.length);
            java.lang.System.arraycopy(x, 0, encoded, (coordinateSize + 1) - x.length, x.length);
            encoded[0] = 4;
            return encoded;
        }
        if (i != 2) {
            if (i == 3) {
                byte[] encoded2 = new byte[coordinateSize + 1];
                byte[] x2 = point.getAffineX().toByteArray();
                java.lang.System.arraycopy(x2, 0, encoded2, (coordinateSize + 1) - x2.length, x2.length);
                encoded2[0] = (byte) (point.getAffineY().testBit(0) ? 3 : 2);
                return encoded2;
            }
            throw new java.security.GeneralSecurityException("invalid format:" + format);
        }
        byte[] encoded3 = new byte[coordinateSize * 2];
        byte[] x3 = point.getAffineX().toByteArray();
        if (x3.length > coordinateSize) {
            x3 = java.util.Arrays.copyOfRange(x3, x3.length - coordinateSize, x3.length);
        }
        byte[] y2 = point.getAffineY().toByteArray();
        if (y2.length > coordinateSize) {
            y2 = java.util.Arrays.copyOfRange(y2, y2.length - coordinateSize, y2.length);
        }
        java.lang.System.arraycopy(y2, 0, encoded3, (coordinateSize * 2) - y2.length, y2.length);
        java.lang.System.arraycopy(x3, 0, encoded3, coordinateSize - x3.length, x3.length);
        return encoded3;
    }

    /* renamed from: com.google.crypto.tink.subtle.EllipticCurves$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$crypto$tink$subtle$EllipticCurves$CurveType;
        static final /* synthetic */ int[] $SwitchMap$com$google$crypto$tink$subtle$EllipticCurves$PointFormatType;

        static {
            int[] iArr = new int[com.google.crypto.tink.subtle.EllipticCurves.CurveType.values().length];
            $SwitchMap$com$google$crypto$tink$subtle$EllipticCurves$CurveType = iArr;
            try {
                iArr[com.google.crypto.tink.subtle.EllipticCurves.CurveType.NIST_P256.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$subtle$EllipticCurves$CurveType[com.google.crypto.tink.subtle.EllipticCurves.CurveType.NIST_P384.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$subtle$EllipticCurves$CurveType[com.google.crypto.tink.subtle.EllipticCurves.CurveType.NIST_P521.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e3) {
            }
            int[] iArr2 = new int[com.google.crypto.tink.subtle.EllipticCurves.PointFormatType.values().length];
            $SwitchMap$com$google$crypto$tink$subtle$EllipticCurves$PointFormatType = iArr2;
            try {
                iArr2[com.google.crypto.tink.subtle.EllipticCurves.PointFormatType.UNCOMPRESSED.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$subtle$EllipticCurves$PointFormatType[com.google.crypto.tink.subtle.EllipticCurves.PointFormatType.DO_NOT_USE_CRUNCHY_UNCOMPRESSED.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$subtle$EllipticCurves$PointFormatType[com.google.crypto.tink.subtle.EllipticCurves.PointFormatType.COMPRESSED.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e6) {
            }
        }
    }

    public static java.security.spec.ECParameterSpec getCurveSpec(com.google.crypto.tink.subtle.EllipticCurves.CurveType curve) throws java.security.NoSuchAlgorithmException {
        int i = com.google.crypto.tink.subtle.EllipticCurves.AnonymousClass1.$SwitchMap$com$google$crypto$tink$subtle$EllipticCurves$CurveType[curve.ordinal()];
        if (i == 1) {
            return getNistP256Params();
        }
        if (i == 2) {
            return getNistP384Params();
        }
        if (i == 3) {
            return getNistP521Params();
        }
        throw new java.security.NoSuchAlgorithmException("curve not implemented:" + curve);
    }

    public static java.security.interfaces.ECPublicKey getEcPublicKey(final byte[] x509PublicKey) throws java.security.GeneralSecurityException {
        java.security.KeyFactory kf = com.google.crypto.tink.subtle.EngineFactory.KEY_FACTORY.getInstance("EC");
        return (java.security.interfaces.ECPublicKey) kf.generatePublic(new java.security.spec.X509EncodedKeySpec(x509PublicKey));
    }

    public static java.security.interfaces.ECPublicKey getEcPublicKey(com.google.crypto.tink.subtle.EllipticCurves.CurveType curve, com.google.crypto.tink.subtle.EllipticCurves.PointFormatType pointFormat, final byte[] publicKey) throws java.security.GeneralSecurityException {
        return getEcPublicKey(getCurveSpec(curve), pointFormat, publicKey);
    }

    public static java.security.interfaces.ECPublicKey getEcPublicKey(java.security.spec.ECParameterSpec spec, com.google.crypto.tink.subtle.EllipticCurves.PointFormatType pointFormat, final byte[] publicKey) throws java.security.GeneralSecurityException {
        java.security.spec.ECPoint point = pointDecode(spec.getCurve(), pointFormat, publicKey);
        java.security.spec.ECPublicKeySpec pubSpec = new java.security.spec.ECPublicKeySpec(point, spec);
        java.security.KeyFactory kf = com.google.crypto.tink.subtle.EngineFactory.KEY_FACTORY.getInstance("EC");
        return (java.security.interfaces.ECPublicKey) kf.generatePublic(pubSpec);
    }

    public static java.security.interfaces.ECPublicKey getEcPublicKey(com.google.crypto.tink.subtle.EllipticCurves.CurveType curve, final byte[] x, final byte[] y) throws java.security.GeneralSecurityException {
        java.security.spec.ECParameterSpec ecParams = getCurveSpec(curve);
        java.math.BigInteger pubX = new java.math.BigInteger(1, x);
        java.math.BigInteger pubY = new java.math.BigInteger(1, y);
        java.security.spec.ECPoint w = new java.security.spec.ECPoint(pubX, pubY);
        checkPointOnCurve(w, ecParams.getCurve());
        java.security.spec.ECPublicKeySpec spec = new java.security.spec.ECPublicKeySpec(w, ecParams);
        java.security.KeyFactory kf = com.google.crypto.tink.subtle.EngineFactory.KEY_FACTORY.getInstance("EC");
        return (java.security.interfaces.ECPublicKey) kf.generatePublic(spec);
    }

    public static java.security.interfaces.ECPrivateKey getEcPrivateKey(final byte[] pkcs8PrivateKey) throws java.security.GeneralSecurityException {
        java.security.KeyFactory kf = com.google.crypto.tink.subtle.EngineFactory.KEY_FACTORY.getInstance("EC");
        return (java.security.interfaces.ECPrivateKey) kf.generatePrivate(new java.security.spec.PKCS8EncodedKeySpec(pkcs8PrivateKey));
    }

    public static java.security.interfaces.ECPrivateKey getEcPrivateKey(com.google.crypto.tink.subtle.EllipticCurves.CurveType curve, final byte[] keyValue) throws java.security.GeneralSecurityException {
        java.security.spec.ECParameterSpec ecParams = getCurveSpec(curve);
        java.math.BigInteger privValue = new java.math.BigInteger(1, keyValue);
        java.security.spec.ECPrivateKeySpec spec = new java.security.spec.ECPrivateKeySpec(privValue, ecParams);
        java.security.KeyFactory kf = com.google.crypto.tink.subtle.EngineFactory.KEY_FACTORY.getInstance("EC");
        return (java.security.interfaces.ECPrivateKey) kf.generatePrivate(spec);
    }

    public static java.security.KeyPair generateKeyPair(com.google.crypto.tink.subtle.EllipticCurves.CurveType curve) throws java.security.GeneralSecurityException {
        return generateKeyPair(getCurveSpec(curve));
    }

    public static java.security.KeyPair generateKeyPair(java.security.spec.ECParameterSpec spec) throws java.security.GeneralSecurityException {
        java.security.KeyPairGenerator keyGen = com.google.crypto.tink.subtle.EngineFactory.KEY_PAIR_GENERATOR.getInstance("EC");
        keyGen.initialize(spec);
        return keyGen.generateKeyPair();
    }

    private static void validateSharedSecret(byte[] secret, java.security.interfaces.ECPrivateKey privateKey) throws java.security.GeneralSecurityException {
        java.security.spec.EllipticCurve privateKeyCurve = privateKey.getParams().getCurve();
        java.math.BigInteger x = new java.math.BigInteger(1, secret);
        if (x.signum() == -1 || x.compareTo(getModulus(privateKeyCurve)) >= 0) {
            throw new java.security.GeneralSecurityException("shared secret is out of range");
        }
        getY(x, true, privateKeyCurve);
    }

    public static byte[] computeSharedSecret(java.security.interfaces.ECPrivateKey myPrivateKey, java.security.interfaces.ECPublicKey peerPublicKey) throws java.security.GeneralSecurityException {
        validatePublicKeySpec(peerPublicKey, myPrivateKey);
        return computeSharedSecret(myPrivateKey, peerPublicKey.getW());
    }

    public static byte[] computeSharedSecret(java.security.interfaces.ECPrivateKey myPrivateKey, java.security.spec.ECPoint publicPoint) throws java.lang.IllegalStateException, java.security.GeneralSecurityException {
        checkPointOnCurve(publicPoint, myPrivateKey.getParams().getCurve());
        java.security.spec.ECParameterSpec privSpec = myPrivateKey.getParams();
        java.security.spec.ECPublicKeySpec publicKeySpec = new java.security.spec.ECPublicKeySpec(publicPoint, privSpec);
        java.security.KeyFactory kf = com.google.crypto.tink.subtle.EngineFactory.KEY_FACTORY.getInstance("EC");
        java.security.PublicKey publicKey = kf.generatePublic(publicKeySpec);
        javax.crypto.KeyAgreement ka = com.google.crypto.tink.subtle.EngineFactory.KEY_AGREEMENT.getInstance("ECDH");
        ka.init(myPrivateKey);
        try {
            ka.doPhase(publicKey, true);
            byte[] secret = ka.generateSecret();
            validateSharedSecret(secret, myPrivateKey);
            return secret;
        } catch (java.lang.IllegalStateException ex) {
            throw new java.security.GeneralSecurityException(ex.toString());
        }
    }
}
