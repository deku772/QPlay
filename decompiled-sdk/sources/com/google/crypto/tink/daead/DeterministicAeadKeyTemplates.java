package com.google.crypto.tink.daead;

@java.lang.Deprecated
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class DeterministicAeadKeyTemplates {
    public static final com.google.crypto.tink.proto.KeyTemplate AES256_SIV = createAesSivKeyTemplate(64);

    public static com.google.crypto.tink.proto.KeyTemplate createAesSivKeyTemplate(int keySize) {
        com.google.crypto.tink.proto.AesSivKeyFormat format = com.google.crypto.tink.proto.AesSivKeyFormat.newBuilder().setKeySize(keySize).build();
        return com.google.crypto.tink.proto.KeyTemplate.newBuilder().setValue(format.toByteString()).setTypeUrl(new com.google.crypto.tink.daead.AesSivKeyManager().getKeyType()).setOutputPrefixType(com.google.crypto.tink.proto.OutputPrefixType.TINK).build();
    }
}
