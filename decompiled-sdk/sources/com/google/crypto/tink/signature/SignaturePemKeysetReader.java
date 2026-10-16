package com.google.crypto.tink.signature;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class SignaturePemKeysetReader implements com.google.crypto.tink.KeysetReader {
    private java.util.List<com.google.crypto.tink.signature.SignaturePemKeysetReader.PemKey> pemKeys;

    SignaturePemKeysetReader(java.util.List<com.google.crypto.tink.signature.SignaturePemKeysetReader.PemKey> pemKeys) {
        this.pemKeys = pemKeys;
    }

    public static com.google.crypto.tink.signature.SignaturePemKeysetReader.Builder newBuilder() {
        return new com.google.crypto.tink.signature.SignaturePemKeysetReader.Builder();
    }

    public static final class Builder {
        private java.util.List<com.google.crypto.tink.signature.SignaturePemKeysetReader.PemKey> pemKeys = new java.util.ArrayList();

        Builder() {
        }

        public com.google.crypto.tink.KeysetReader build() {
            return new com.google.crypto.tink.signature.SignaturePemKeysetReader(this.pemKeys);
        }

        public com.google.crypto.tink.signature.SignaturePemKeysetReader.Builder addPem(java.lang.String pem, com.google.crypto.tink.PemKeyType keyType) {
            com.google.crypto.tink.signature.SignaturePemKeysetReader.PemKey pemKey = new com.google.crypto.tink.signature.SignaturePemKeysetReader.PemKey(null);
            pemKey.reader = new java.io.BufferedReader(new java.io.StringReader(pem));
            pemKey.type = keyType;
            this.pemKeys.add(pemKey);
            return this;
        }
    }

    private static final class PemKey {
        java.io.BufferedReader reader;
        com.google.crypto.tink.PemKeyType type;

        private PemKey() {
        }

        /* synthetic */ PemKey(com.google.crypto.tink.signature.SignaturePemKeysetReader.AnonymousClass1 x0) {
            this();
        }
    }

    @Override // com.google.crypto.tink.KeysetReader
    public com.google.crypto.tink.proto.Keyset read() throws java.io.IOException {
        com.google.crypto.tink.proto.Keyset.Builder keyset = com.google.crypto.tink.proto.Keyset.newBuilder();
        for (com.google.crypto.tink.signature.SignaturePemKeysetReader.PemKey pemKey : this.pemKeys) {
            for (com.google.crypto.tink.proto.Keyset.Key key = readKey(pemKey.reader, pemKey.type); key != null; key = readKey(pemKey.reader, pemKey.type)) {
                keyset.addKey(key);
            }
        }
        if (keyset.getKeyCount() == 0) {
            throw new java.io.IOException("cannot find any key");
        }
        keyset.setPrimaryKeyId(keyset.getKey(0).getKeyId());
        return keyset.build();
    }

    @Override // com.google.crypto.tink.KeysetReader
    public com.google.crypto.tink.proto.EncryptedKeyset readEncrypted() throws java.io.IOException {
        throw new java.lang.UnsupportedOperationException();
    }

    private static com.google.crypto.tink.proto.Keyset.Key readKey(java.io.BufferedReader reader, com.google.crypto.tink.PemKeyType pemKeyType) throws java.io.IOException {
        com.google.crypto.tink.proto.KeyData keyData;
        java.security.Key key = pemKeyType.readKey(reader);
        if (key == null) {
            return null;
        }
        if (key instanceof java.security.interfaces.RSAPublicKey) {
            keyData = convertRsaPublicKey(pemKeyType, (java.security.interfaces.RSAPublicKey) key);
        } else {
            if (!(key instanceof java.security.interfaces.ECPublicKey)) {
                return null;
            }
            keyData = convertEcPublicKey(pemKeyType, (java.security.interfaces.ECPublicKey) key);
        }
        return com.google.crypto.tink.proto.Keyset.Key.newBuilder().setKeyData(keyData).setStatus(com.google.crypto.tink.proto.KeyStatusType.ENABLED).setOutputPrefixType(com.google.crypto.tink.proto.OutputPrefixType.RAW).setKeyId(com.google.crypto.tink.subtle.Random.randInt()).build();
    }

    private static com.google.crypto.tink.proto.KeyData convertRsaPublicKey(com.google.crypto.tink.PemKeyType pemKeyType, java.security.interfaces.RSAPublicKey key) throws java.io.IOException {
        if (pemKeyType.algorithm.equals("RSASSA-PKCS1-v1_5")) {
            com.google.crypto.tink.proto.RsaSsaPkcs1Params params = com.google.crypto.tink.proto.RsaSsaPkcs1Params.newBuilder().setHashType(getHashType(pemKeyType)).build();
            com.google.crypto.tink.proto.RsaSsaPkcs1PublicKey pkcs1PubKey = com.google.crypto.tink.proto.RsaSsaPkcs1PublicKey.newBuilder().setVersion(new com.google.crypto.tink.signature.RsaSsaPkcs1VerifyKeyManager().getVersion()).setParams(params).setE(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(key.getPublicExponent().toByteArray())).setN(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(key.getModulus().toByteArray())).build();
            return com.google.crypto.tink.proto.KeyData.newBuilder().setTypeUrl(new com.google.crypto.tink.signature.RsaSsaPkcs1VerifyKeyManager().getKeyType()).setValue(pkcs1PubKey.toByteString()).setKeyMaterialType(com.google.crypto.tink.proto.KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC).build();
        }
        if (pemKeyType.algorithm.equals("RSASSA-PSS")) {
            com.google.crypto.tink.proto.RsaSsaPssParams params2 = com.google.crypto.tink.proto.RsaSsaPssParams.newBuilder().setSigHash(getHashType(pemKeyType)).setMgf1Hash(getHashType(pemKeyType)).setSaltLength(getDigestSizeInBytes(pemKeyType)).build();
            com.google.crypto.tink.proto.RsaSsaPssPublicKey pssPubKey = com.google.crypto.tink.proto.RsaSsaPssPublicKey.newBuilder().setVersion(new com.google.crypto.tink.signature.RsaSsaPssVerifyKeyManager().getVersion()).setParams(params2).setE(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(key.getPublicExponent().toByteArray())).setN(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(key.getModulus().toByteArray())).build();
            return com.google.crypto.tink.proto.KeyData.newBuilder().setTypeUrl(new com.google.crypto.tink.signature.RsaSsaPssVerifyKeyManager().getKeyType()).setValue(pssPubKey.toByteString()).setKeyMaterialType(com.google.crypto.tink.proto.KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC).build();
        }
        throw new java.io.IOException("unsupported RSA signature algorithm: " + pemKeyType.algorithm);
    }

    private static com.google.crypto.tink.proto.KeyData convertEcPublicKey(com.google.crypto.tink.PemKeyType pemKeyType, java.security.interfaces.ECPublicKey key) throws java.io.IOException {
        if (pemKeyType.algorithm.equals("ECDSA")) {
            com.google.crypto.tink.proto.EcdsaParams params = com.google.crypto.tink.proto.EcdsaParams.newBuilder().setHashType(getHashType(pemKeyType)).setCurve(getCurveType(pemKeyType)).setEncoding(com.google.crypto.tink.proto.EcdsaSignatureEncoding.DER).build();
            com.google.crypto.tink.proto.EcdsaPublicKey ecdsaPubKey = com.google.crypto.tink.proto.EcdsaPublicKey.newBuilder().setVersion(new com.google.crypto.tink.signature.EcdsaVerifyKeyManager().getVersion()).setParams(params).setX(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(key.getW().getAffineX().toByteArray())).setY(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(key.getW().getAffineY().toByteArray())).build();
            return com.google.crypto.tink.proto.KeyData.newBuilder().setTypeUrl(new com.google.crypto.tink.signature.EcdsaVerifyKeyManager().getKeyType()).setValue(ecdsaPubKey.toByteString()).setKeyMaterialType(com.google.crypto.tink.proto.KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC).build();
        }
        throw new java.io.IOException("unsupported EC signature algorithm: " + pemKeyType.algorithm);
    }

    /* renamed from: com.google.crypto.tink.signature.SignaturePemKeysetReader$1, reason: invalid class name */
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

    private static com.google.crypto.tink.proto.HashType getHashType(com.google.crypto.tink.PemKeyType pemKeyType) {
        int i = com.google.crypto.tink.signature.SignaturePemKeysetReader.AnonymousClass1.$SwitchMap$com$google$crypto$tink$subtle$Enums$HashType[pemKeyType.hash.ordinal()];
        if (i == 1) {
            return com.google.crypto.tink.proto.HashType.SHA256;
        }
        if (i == 2) {
            return com.google.crypto.tink.proto.HashType.SHA384;
        }
        if (i == 3) {
            return com.google.crypto.tink.proto.HashType.SHA512;
        }
        throw new java.lang.IllegalArgumentException("unsupported hash type: " + pemKeyType.hash.name());
    }

    private static int getDigestSizeInBytes(com.google.crypto.tink.PemKeyType pemKeyType) {
        int i = com.google.crypto.tink.signature.SignaturePemKeysetReader.AnonymousClass1.$SwitchMap$com$google$crypto$tink$subtle$Enums$HashType[pemKeyType.hash.ordinal()];
        if (i == 1) {
            return 32;
        }
        if (i == 2) {
            return 48;
        }
        if (i == 3) {
            return 64;
        }
        throw new java.lang.IllegalArgumentException("unsupported hash type: " + pemKeyType.hash.name());
    }

    private static com.google.crypto.tink.proto.EllipticCurveType getCurveType(com.google.crypto.tink.PemKeyType pemKeyType) {
        int i = pemKeyType.keySizeInBits;
        if (i == 256) {
            return com.google.crypto.tink.proto.EllipticCurveType.NIST_P256;
        }
        if (i == 384) {
            return com.google.crypto.tink.proto.EllipticCurveType.NIST_P384;
        }
        if (i == 521) {
            return com.google.crypto.tink.proto.EllipticCurveType.NIST_P521;
        }
        throw new java.lang.IllegalArgumentException("unsupported curve for key size: " + pemKeyType.keySizeInBits);
    }
}
