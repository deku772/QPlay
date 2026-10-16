package com.google.crypto.tink.aead;

@java.lang.Deprecated
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class AeadKeyTemplates {
    public static final com.google.crypto.tink.proto.KeyTemplate AES128_GCM = createAesGcmKeyTemplate(16);
    public static final com.google.crypto.tink.proto.KeyTemplate AES256_GCM = createAesGcmKeyTemplate(32);
    public static final com.google.crypto.tink.proto.KeyTemplate AES128_EAX = createAesEaxKeyTemplate(16, 16);
    public static final com.google.crypto.tink.proto.KeyTemplate AES256_EAX = createAesEaxKeyTemplate(32, 16);
    public static final com.google.crypto.tink.proto.KeyTemplate AES128_CTR_HMAC_SHA256 = createAesCtrHmacAeadKeyTemplate(16, 16, 32, 16, com.google.crypto.tink.proto.HashType.SHA256);
    public static final com.google.crypto.tink.proto.KeyTemplate AES256_CTR_HMAC_SHA256 = createAesCtrHmacAeadKeyTemplate(32, 16, 32, 32, com.google.crypto.tink.proto.HashType.SHA256);
    public static final com.google.crypto.tink.proto.KeyTemplate CHACHA20_POLY1305 = com.google.crypto.tink.proto.KeyTemplate.newBuilder().setTypeUrl(new com.google.crypto.tink.aead.ChaCha20Poly1305KeyManager().getKeyType()).setOutputPrefixType(com.google.crypto.tink.proto.OutputPrefixType.TINK).build();
    public static final com.google.crypto.tink.proto.KeyTemplate XCHACHA20_POLY1305 = com.google.crypto.tink.proto.KeyTemplate.newBuilder().setTypeUrl(new com.google.crypto.tink.aead.XChaCha20Poly1305KeyManager().getKeyType()).setOutputPrefixType(com.google.crypto.tink.proto.OutputPrefixType.TINK).build();

    public static com.google.crypto.tink.proto.KeyTemplate createAesGcmKeyTemplate(int keySize) {
        com.google.crypto.tink.proto.AesGcmKeyFormat format = com.google.crypto.tink.proto.AesGcmKeyFormat.newBuilder().setKeySize(keySize).build();
        return com.google.crypto.tink.proto.KeyTemplate.newBuilder().setValue(format.toByteString()).setTypeUrl(new com.google.crypto.tink.aead.AesGcmKeyManager().getKeyType()).setOutputPrefixType(com.google.crypto.tink.proto.OutputPrefixType.TINK).build();
    }

    public static com.google.crypto.tink.proto.KeyTemplate createAesEaxKeyTemplate(int keySize, int ivSize) {
        com.google.crypto.tink.proto.AesEaxKeyFormat format = com.google.crypto.tink.proto.AesEaxKeyFormat.newBuilder().setKeySize(keySize).setParams(com.google.crypto.tink.proto.AesEaxParams.newBuilder().setIvSize(ivSize).build()).build();
        return com.google.crypto.tink.proto.KeyTemplate.newBuilder().setValue(format.toByteString()).setTypeUrl(new com.google.crypto.tink.aead.AesEaxKeyManager().getKeyType()).setOutputPrefixType(com.google.crypto.tink.proto.OutputPrefixType.TINK).build();
    }

    public static com.google.crypto.tink.proto.KeyTemplate createAesCtrHmacAeadKeyTemplate(int aesKeySize, int ivSize, int hmacKeySize, int tagSize, com.google.crypto.tink.proto.HashType hashType) {
        com.google.crypto.tink.proto.AesCtrKeyFormat aesCtrKeyFormat = com.google.crypto.tink.proto.AesCtrKeyFormat.newBuilder().setParams(com.google.crypto.tink.proto.AesCtrParams.newBuilder().setIvSize(ivSize).build()).setKeySize(aesKeySize).build();
        com.google.crypto.tink.proto.HmacKeyFormat hmacKeyFormat = com.google.crypto.tink.proto.HmacKeyFormat.newBuilder().setParams(com.google.crypto.tink.proto.HmacParams.newBuilder().setHash(hashType).setTagSize(tagSize).build()).setKeySize(hmacKeySize).build();
        com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat format = com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat.newBuilder().setAesCtrKeyFormat(aesCtrKeyFormat).setHmacKeyFormat(hmacKeyFormat).build();
        return com.google.crypto.tink.proto.KeyTemplate.newBuilder().setValue(format.toByteString()).setTypeUrl(new com.google.crypto.tink.aead.AesCtrHmacAeadKeyManager().getKeyType()).setOutputPrefixType(com.google.crypto.tink.proto.OutputPrefixType.TINK).build();
    }

    public static com.google.crypto.tink.proto.KeyTemplate createKmsAeadKeyTemplate(java.lang.String keyUri) {
        com.google.crypto.tink.proto.KmsAeadKeyFormat format = com.google.crypto.tink.proto.KmsAeadKeyFormat.newBuilder().setKeyUri(keyUri).build();
        return com.google.crypto.tink.proto.KeyTemplate.newBuilder().setValue(format.toByteString()).setTypeUrl(new com.google.crypto.tink.aead.KmsAeadKeyManager().getKeyType()).setOutputPrefixType(com.google.crypto.tink.proto.OutputPrefixType.TINK).build();
    }

    public static com.google.crypto.tink.proto.KeyTemplate createKmsEnvelopeAeadKeyTemplate(java.lang.String kekUri, com.google.crypto.tink.proto.KeyTemplate dekTemplate) {
        com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat format = com.google.crypto.tink.proto.KmsEnvelopeAeadKeyFormat.newBuilder().setDekTemplate(dekTemplate).setKekUri(kekUri).build();
        return com.google.crypto.tink.proto.KeyTemplate.newBuilder().setValue(format.toByteString()).setTypeUrl(new com.google.crypto.tink.aead.KmsEnvelopeAeadKeyManager().getKeyType()).setOutputPrefixType(com.google.crypto.tink.proto.OutputPrefixType.RAW).build();
    }

    private AeadKeyTemplates() {
    }
}
