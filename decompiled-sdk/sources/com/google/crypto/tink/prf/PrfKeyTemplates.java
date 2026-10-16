package com.google.crypto.tink.prf;

@java.lang.Deprecated
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class PrfKeyTemplates {
    public static final com.google.crypto.tink.proto.KeyTemplate HKDF_SHA256 = createHkdfKeyTemplate();
    public static final com.google.crypto.tink.proto.KeyTemplate HMAC_SHA256_PRF = createHmacTemplate(32, com.google.crypto.tink.proto.HashType.SHA256);
    public static final com.google.crypto.tink.proto.KeyTemplate HMAC_SHA512_PRF = createHmacTemplate(64, com.google.crypto.tink.proto.HashType.SHA512);
    public static final com.google.crypto.tink.proto.KeyTemplate AES_CMAC_PRF = createAes256CmacTemplate();

    private PrfKeyTemplates() {
    }

    private static com.google.crypto.tink.proto.KeyTemplate createHkdfKeyTemplate() {
        com.google.crypto.tink.proto.HkdfPrfKeyFormat format = com.google.crypto.tink.proto.HkdfPrfKeyFormat.newBuilder().setKeySize(32).setParams(com.google.crypto.tink.proto.HkdfPrfParams.newBuilder().setHash(com.google.crypto.tink.proto.HashType.SHA256)).build();
        return com.google.crypto.tink.proto.KeyTemplate.newBuilder().setValue(format.toByteString()).setTypeUrl(com.google.crypto.tink.prf.HkdfPrfKeyManager.staticKeyType()).setOutputPrefixType(com.google.crypto.tink.proto.OutputPrefixType.RAW).build();
    }

    private static com.google.crypto.tink.proto.KeyTemplate createHmacTemplate(int keySize, com.google.crypto.tink.proto.HashType hashType) {
        com.google.crypto.tink.proto.HmacPrfParams params = com.google.crypto.tink.proto.HmacPrfParams.newBuilder().setHash(hashType).build();
        com.google.crypto.tink.proto.HmacPrfKeyFormat format = com.google.crypto.tink.proto.HmacPrfKeyFormat.newBuilder().setParams(params).setKeySize(keySize).build();
        return com.google.crypto.tink.proto.KeyTemplate.newBuilder().setTypeUrl(new com.google.crypto.tink.prf.HmacPrfKeyManager().getKeyType()).setValue(format.toByteString()).setOutputPrefixType(com.google.crypto.tink.proto.OutputPrefixType.RAW).build();
    }

    private static com.google.crypto.tink.proto.KeyTemplate createAes256CmacTemplate() {
        com.google.crypto.tink.proto.AesCmacPrfKeyFormat format = com.google.crypto.tink.proto.AesCmacPrfKeyFormat.newBuilder().setKeySize(32).build();
        return com.google.crypto.tink.proto.KeyTemplate.newBuilder().setTypeUrl(new com.google.crypto.tink.prf.AesCmacPrfKeyManager().getKeyType()).setValue(format.toByteString()).setOutputPrefixType(com.google.crypto.tink.proto.OutputPrefixType.RAW).build();
    }
}
