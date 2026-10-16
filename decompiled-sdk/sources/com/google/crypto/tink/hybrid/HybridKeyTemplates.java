package com.google.crypto.tink.hybrid;

@java.lang.Deprecated
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class HybridKeyTemplates {
    public static final com.google.crypto.tink.proto.KeyTemplate ECIES_P256_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256;
    public static final com.google.crypto.tink.proto.KeyTemplate ECIES_P256_HKDF_HMAC_SHA256_AES128_GCM;
    public static final com.google.crypto.tink.proto.KeyTemplate ECIES_P256_HKDF_HMAC_SHA256_AES128_GCM_COMPRESSED_WITHOUT_PREFIX;
    private static final byte[] EMPTY_SALT;

    static {
        byte[] bArr = new byte[0];
        EMPTY_SALT = bArr;
        ECIES_P256_HKDF_HMAC_SHA256_AES128_GCM = createEciesAeadHkdfKeyTemplate(com.google.crypto.tink.proto.EllipticCurveType.NIST_P256, com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.proto.EcPointFormat.UNCOMPRESSED, com.google.crypto.tink.aead.AeadKeyTemplates.AES128_GCM, com.google.crypto.tink.proto.OutputPrefixType.TINK, bArr);
        ECIES_P256_HKDF_HMAC_SHA256_AES128_GCM_COMPRESSED_WITHOUT_PREFIX = createEciesAeadHkdfKeyTemplate(com.google.crypto.tink.proto.EllipticCurveType.NIST_P256, com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.proto.EcPointFormat.COMPRESSED, com.google.crypto.tink.aead.AeadKeyTemplates.AES128_GCM, com.google.crypto.tink.proto.OutputPrefixType.RAW, bArr);
        ECIES_P256_HKDF_HMAC_SHA256_AES128_CTR_HMAC_SHA256 = createEciesAeadHkdfKeyTemplate(com.google.crypto.tink.proto.EllipticCurveType.NIST_P256, com.google.crypto.tink.proto.HashType.SHA256, com.google.crypto.tink.proto.EcPointFormat.UNCOMPRESSED, com.google.crypto.tink.aead.AeadKeyTemplates.AES128_CTR_HMAC_SHA256, com.google.crypto.tink.proto.OutputPrefixType.TINK, bArr);
    }

    public static com.google.crypto.tink.proto.KeyTemplate createEciesAeadHkdfKeyTemplate(com.google.crypto.tink.proto.EllipticCurveType curve, com.google.crypto.tink.proto.HashType hashType, com.google.crypto.tink.proto.EcPointFormat ecPointFormat, com.google.crypto.tink.proto.KeyTemplate demKeyTemplate, com.google.crypto.tink.proto.OutputPrefixType outputPrefixType, byte[] salt) {
        com.google.crypto.tink.proto.EciesAeadHkdfKeyFormat format = com.google.crypto.tink.proto.EciesAeadHkdfKeyFormat.newBuilder().setParams(createEciesAeadHkdfParams(curve, hashType, ecPointFormat, demKeyTemplate, salt)).build();
        return com.google.crypto.tink.proto.KeyTemplate.newBuilder().setTypeUrl(new com.google.crypto.tink.hybrid.EciesAeadHkdfPrivateKeyManager().getKeyType()).setOutputPrefixType(outputPrefixType).setValue(format.toByteString()).build();
    }

    public static com.google.crypto.tink.proto.EciesAeadHkdfParams createEciesAeadHkdfParams(com.google.crypto.tink.proto.EllipticCurveType curve, com.google.crypto.tink.proto.HashType hashType, com.google.crypto.tink.proto.EcPointFormat ecPointFormat, com.google.crypto.tink.proto.KeyTemplate demKeyTemplate, byte[] salt) {
        com.google.crypto.tink.proto.EciesHkdfKemParams kemParams = com.google.crypto.tink.proto.EciesHkdfKemParams.newBuilder().setCurveType(curve).setHkdfHashType(hashType).setHkdfSalt(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(salt)).build();
        com.google.crypto.tink.proto.EciesAeadDemParams demParams = com.google.crypto.tink.proto.EciesAeadDemParams.newBuilder().setAeadDem(demKeyTemplate).build();
        return com.google.crypto.tink.proto.EciesAeadHkdfParams.newBuilder().setKemParams(kemParams).setDemParams(demParams).setEcPointFormat(ecPointFormat).build();
    }
}
