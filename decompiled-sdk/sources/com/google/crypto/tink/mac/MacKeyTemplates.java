package com.google.crypto.tink.mac;

@java.lang.Deprecated
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class MacKeyTemplates {
    public static final com.google.crypto.tink.proto.KeyTemplate HMAC_SHA256_128BITTAG = createHmacKeyTemplate(32, 16, com.google.crypto.tink.proto.HashType.SHA256);
    public static final com.google.crypto.tink.proto.KeyTemplate HMAC_SHA256_256BITTAG = createHmacKeyTemplate(32, 32, com.google.crypto.tink.proto.HashType.SHA256);
    public static final com.google.crypto.tink.proto.KeyTemplate HMAC_SHA512_256BITTAG = createHmacKeyTemplate(64, 32, com.google.crypto.tink.proto.HashType.SHA512);
    public static final com.google.crypto.tink.proto.KeyTemplate HMAC_SHA512_512BITTAG = createHmacKeyTemplate(64, 64, com.google.crypto.tink.proto.HashType.SHA512);
    public static final com.google.crypto.tink.proto.KeyTemplate AES_CMAC = com.google.crypto.tink.proto.KeyTemplate.newBuilder().setValue(com.google.crypto.tink.proto.AesCmacKeyFormat.newBuilder().setKeySize(32).setParams(com.google.crypto.tink.proto.AesCmacParams.newBuilder().setTagSize(16).build()).build().toByteString()).setTypeUrl(new com.google.crypto.tink.mac.AesCmacKeyManager().getKeyType()).setOutputPrefixType(com.google.crypto.tink.proto.OutputPrefixType.TINK).build();

    public static com.google.crypto.tink.proto.KeyTemplate createHmacKeyTemplate(int keySize, int tagSize, com.google.crypto.tink.proto.HashType hashType) {
        com.google.crypto.tink.proto.HmacParams params = com.google.crypto.tink.proto.HmacParams.newBuilder().setHash(hashType).setTagSize(tagSize).build();
        com.google.crypto.tink.proto.HmacKeyFormat format = com.google.crypto.tink.proto.HmacKeyFormat.newBuilder().setParams(params).setKeySize(keySize).build();
        return com.google.crypto.tink.proto.KeyTemplate.newBuilder().setValue(format.toByteString()).setTypeUrl(new com.google.crypto.tink.mac.HmacKeyManager().getKeyType()).setOutputPrefixType(com.google.crypto.tink.proto.OutputPrefixType.TINK).build();
    }

    private MacKeyTemplates() {
    }
}
