package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Validators {
    private static final int MIN_RSA_MODULUS_SIZE = 2048;
    private static final java.lang.String TYPE_URL_PREFIX = "type.googleapis.com/";
    private static final java.lang.String URI_UNRESERVED_CHARS = "([0-9a-zA-Z\\-\\.\\_~])+";
    private static final java.util.regex.Pattern GCP_KMS_CRYPTO_KEY_PATTERN = java.util.regex.Pattern.compile(java.lang.String.format("^projects/%s/locations/%s/keyRings/%s/cryptoKeys/%s$", URI_UNRESERVED_CHARS, URI_UNRESERVED_CHARS, URI_UNRESERVED_CHARS, URI_UNRESERVED_CHARS), 2);
    private static final java.util.regex.Pattern GCP_KMS_CRYPTO_KEY_VERSION_PATTERN = java.util.regex.Pattern.compile(java.lang.String.format("^projects/%s/locations/%s/keyRings/%s/cryptoKeys/%s/cryptoKeyVersions/%s$", URI_UNRESERVED_CHARS, URI_UNRESERVED_CHARS, URI_UNRESERVED_CHARS, URI_UNRESERVED_CHARS, URI_UNRESERVED_CHARS), 2);

    private Validators() {
    }

    public static void validateTypeUrl(java.lang.String typeUrl) throws java.security.GeneralSecurityException {
        if (typeUrl.startsWith(TYPE_URL_PREFIX)) {
            if (typeUrl.length() == TYPE_URL_PREFIX.length()) {
                throw new java.security.GeneralSecurityException(java.lang.String.format("Error: type URL %s is invalid; it has no message name.\n", typeUrl));
            }
            return;
        }
        throw new java.security.GeneralSecurityException(java.lang.String.format("Error: type URL %s is invalid; it must start with %s.\n", typeUrl, TYPE_URL_PREFIX));
    }

    public static void validateAesKeySize(int sizeInBytes) throws java.security.InvalidAlgorithmParameterException {
        if (sizeInBytes != 16 && sizeInBytes != 32) {
            throw new java.security.InvalidAlgorithmParameterException(java.lang.String.format("invalid key size %d; only 128-bit and 256-bit AES keys are supported", java.lang.Integer.valueOf(sizeInBytes * 8)));
        }
    }

    public static void validateVersion(int candidate, int maxExpected) throws java.security.GeneralSecurityException {
        if (candidate < 0 || candidate > maxExpected) {
            throw new java.security.GeneralSecurityException(java.lang.String.format("key has version %d; only keys with version in range [0..%d] are supported", java.lang.Integer.valueOf(candidate), java.lang.Integer.valueOf(maxExpected)));
        }
    }

    /* renamed from: com.google.crypto.tink.subtle.Validators$1, reason: invalid class name */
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

    public static void validateSignatureHash(com.google.crypto.tink.subtle.Enums.HashType hash) throws java.security.GeneralSecurityException {
        int i = com.google.crypto.tink.subtle.Validators.AnonymousClass1.$SwitchMap$com$google$crypto$tink$subtle$Enums$HashType[hash.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
        } else {
            throw new java.security.GeneralSecurityException("Unsupported hash: " + hash.name());
        }
    }

    public static void validateRsaModulusSize(int modulusSize) throws java.security.GeneralSecurityException {
        if (modulusSize < MIN_RSA_MODULUS_SIZE) {
            throw new java.security.GeneralSecurityException(java.lang.String.format("Modulus size is %d; only modulus size >= 2048-bit is supported", java.lang.Integer.valueOf(modulusSize)));
        }
        if (com.google.crypto.tink.config.TinkFips.useOnlyFips() && modulusSize != 3072) {
            throw new java.security.GeneralSecurityException(java.lang.String.format("Modulus size is %d; only modulus size 3072-bit is supported in FIPS mode", java.lang.Integer.valueOf(modulusSize)));
        }
    }

    public static void validateRsaPublicExponent(java.math.BigInteger publicExponent) throws java.security.GeneralSecurityException {
        if (!publicExponent.testBit(0)) {
            throw new java.security.GeneralSecurityException("Public exponent must be odd.");
        }
        if (publicExponent.compareTo(java.math.BigInteger.valueOf(65536L)) <= 0) {
            throw new java.security.GeneralSecurityException("Public exponent must be greater than 65536.");
        }
    }

    public static void validateNotExists(java.io.File f) throws java.io.IOException {
        if (f.exists()) {
            throw new java.io.IOException(java.lang.String.format("%s exists, please choose another file\n", f));
        }
    }

    public static void validateExists(java.io.File f) throws java.io.IOException {
        if (!f.exists()) {
            throw new java.io.IOException(java.lang.String.format("Error: %s doesn't exist, please choose another file\n", f));
        }
    }

    public static java.lang.String validateKmsKeyUriAndRemovePrefix(java.lang.String expectedPrefix, java.lang.String kmsKeyUri) {
        if (!kmsKeyUri.toLowerCase(java.util.Locale.US).startsWith(expectedPrefix)) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format("key URI must start with %s", expectedPrefix));
        }
        return kmsKeyUri.substring(expectedPrefix.length());
    }

    public static void validateCryptoKeyUri(java.lang.String kmsKeyUri) throws java.security.GeneralSecurityException {
        if (!GCP_KMS_CRYPTO_KEY_PATTERN.matcher(kmsKeyUri).matches()) {
            if (GCP_KMS_CRYPTO_KEY_VERSION_PATTERN.matcher(kmsKeyUri).matches()) {
                throw new java.security.GeneralSecurityException("Invalid Google Cloud KMS Key URI. The URI must point to a CryptoKey, not a CryptoKeyVersion");
            }
            throw new java.security.GeneralSecurityException("Invalid Google Cloud KMS Key URI. The URI must point to a CryptoKey in the format projects/*/locations/*/keyRings/*/cryptoKeys/*. See https://cloud.google.com/kms/docs/reference/rest/v1/projects.locations.keyRings.cryptoKeys#CryptoKey");
        }
    }
}
