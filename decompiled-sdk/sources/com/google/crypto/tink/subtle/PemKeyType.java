package com.google.crypto.tink.subtle;

@java.lang.Deprecated
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public enum PemKeyType {
    RSA_PSS_2048_SHA256("RSA", "RSASSA-PSS", 2048, com.google.crypto.tink.subtle.Enums.HashType.SHA256),
    RSA_PSS_3072_SHA256("RSA", "RSASSA-PSS", 3072, com.google.crypto.tink.subtle.Enums.HashType.SHA256),
    RSA_PSS_4096_SHA256("RSA", "RSASSA-PSS", 4096, com.google.crypto.tink.subtle.Enums.HashType.SHA256),
    RSA_PSS_4096_SHA512("RSA", "RSASSA-PSS", 4096, com.google.crypto.tink.subtle.Enums.HashType.SHA512),
    RSA_SIGN_PKCS1_2048_SHA256("RSA", "RSASSA-PKCS1-v1_5", 2048, com.google.crypto.tink.subtle.Enums.HashType.SHA256),
    RSA_SIGN_PKCS1_3072_SHA256("RSA", "RSASSA-PKCS1-v1_5", 3072, com.google.crypto.tink.subtle.Enums.HashType.SHA256),
    RSA_SIGN_PKCS1_4096_SHA256("RSA", "RSASSA-PKCS1-v1_5", 4096, com.google.crypto.tink.subtle.Enums.HashType.SHA256),
    RSA_SIGN_PKCS1_4096_SHA512("RSA", "RSASSA-PKCS1-v1_5", 4096, com.google.crypto.tink.subtle.Enums.HashType.SHA512),
    ECDSA_P256_SHA256("EC", "ECDSA", 256, com.google.crypto.tink.subtle.Enums.HashType.SHA256),
    ECDSA_P384_SHA384("EC", "ECDSA", 384, com.google.crypto.tink.subtle.Enums.HashType.SHA384),
    ECDSA_P521_SHA512("EC", "ECDSA", 521, com.google.crypto.tink.subtle.Enums.HashType.SHA512);

    private static final java.lang.String BEGIN = "-----BEGIN ";
    private static final java.lang.String END = "-----END ";
    private static final java.lang.String MARKER = "-----";
    private static final java.lang.String PRIVATE_KEY = "PRIVATE KEY";
    private static final java.lang.String PUBLIC_KEY = "PUBLIC KEY";
    public final java.lang.String algorithm;
    public final com.google.crypto.tink.subtle.Enums.HashType hash;
    public final int keySizeInBits;
    public final java.lang.String keyType;

    PemKeyType(java.lang.String keyType, java.lang.String algorithm, int keySizeInBits, com.google.crypto.tink.subtle.Enums.HashType hash) {
        this.keyType = keyType;
        this.algorithm = algorithm;
        this.keySizeInBits = keySizeInBits;
        this.hash = hash;
    }

    public java.security.Key readKey(java.io.BufferedReader reader) throws java.io.IOException {
        java.lang.String line;
        int index;
        java.lang.String line2 = reader.readLine();
        while (line2 != null && !line2.startsWith(BEGIN)) {
            line2 = reader.readLine();
        }
        if (line2 == null || (index = (line = line2.trim().substring(BEGIN.length())).indexOf(MARKER)) < 0) {
            return null;
        }
        java.lang.String type = line.substring(0, index);
        java.lang.String endMarker = END + type + MARKER;
        java.lang.StringBuilder base64key = new java.lang.StringBuilder();
        while (true) {
            java.lang.String line3 = reader.readLine();
            if (line3 != null) {
                if (line3.indexOf(":") <= 0) {
                    if (!line3.contains(endMarker)) {
                        base64key.append(line3);
                    }
                }
            }
            try {
                byte[] key = com.google.crypto.tink.subtle.Base64.decode(base64key.toString(), 0);
                if (type.contains(PUBLIC_KEY)) {
                    return getPublicKey(key);
                }
                if (!type.contains(PRIVATE_KEY)) {
                    return null;
                }
                return getPrivateKey(key);
            } catch (java.lang.IllegalArgumentException | java.security.GeneralSecurityException e) {
                return null;
            }
        }
    }

    private java.security.Key getPublicKey(final byte[] key) throws java.security.GeneralSecurityException {
        java.security.KeyFactory keyFactory = com.google.crypto.tink.subtle.EngineFactory.KEY_FACTORY.getInstance(this.keyType);
        return validate(keyFactory.generatePublic(new java.security.spec.X509EncodedKeySpec(key)));
    }

    private java.security.Key getPrivateKey(final byte[] key) throws java.security.GeneralSecurityException {
        java.security.KeyFactory keyFactory = com.google.crypto.tink.subtle.EngineFactory.KEY_FACTORY.getInstance(this.keyType);
        return validate(keyFactory.generatePrivate(new java.security.spec.PKCS8EncodedKeySpec(key)));
    }

    private java.security.Key validate(java.security.Key key) throws java.security.GeneralSecurityException {
        if (this.keyType.equals("RSA")) {
            java.security.interfaces.RSAKey rsaKey = (java.security.interfaces.RSAKey) key;
            int foundKeySizeInBits = rsaKey.getModulus().bitLength();
            if (foundKeySizeInBits != this.keySizeInBits) {
                throw new java.security.GeneralSecurityException(java.lang.String.format("invalid RSA key size, want %d got %d", java.lang.Integer.valueOf(this.keySizeInBits), java.lang.Integer.valueOf(foundKeySizeInBits)));
            }
        } else {
            java.security.interfaces.ECKey ecKey = (java.security.interfaces.ECKey) key;
            java.security.spec.ECParameterSpec ecParams = ecKey.getParams();
            if (!com.google.crypto.tink.subtle.EllipticCurves.isNistEcParameterSpec(ecParams)) {
                throw new java.security.GeneralSecurityException("unsupport EC spec: " + ecParams.toString());
            }
            int foundKeySizeInBits2 = com.google.crypto.tink.subtle.EllipticCurves.fieldSizeInBits(ecParams.getCurve());
            if (foundKeySizeInBits2 != this.keySizeInBits) {
                throw new java.security.GeneralSecurityException(java.lang.String.format("invalid EC key size, want %d got %d", java.lang.Integer.valueOf(this.keySizeInBits), java.lang.Integer.valueOf(foundKeySizeInBits2)));
            }
        }
        return key;
    }
}
