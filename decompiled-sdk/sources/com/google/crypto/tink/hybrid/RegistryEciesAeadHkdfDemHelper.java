package com.google.crypto.tink.hybrid;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class RegistryEciesAeadHkdfDemHelper implements com.google.crypto.tink.subtle.EciesAeadHkdfDemHelper {
    private com.google.crypto.tink.proto.AesCtrHmacAeadKey aesCtrHmacAeadKey;
    private int aesCtrKeySize;
    private com.google.crypto.tink.proto.AesGcmKey aesGcmKey;
    private com.google.crypto.tink.proto.AesSivKey aesSivKey;
    private final java.lang.String demKeyTypeUrl;
    private final int symmetricKeySize;

    RegistryEciesAeadHkdfDemHelper(com.google.crypto.tink.proto.KeyTemplate demTemplate) throws java.security.GeneralSecurityException {
        java.lang.String typeUrl = demTemplate.getTypeUrl();
        this.demKeyTypeUrl = typeUrl;
        if (typeUrl.equals(com.google.crypto.tink.aead.AeadConfig.AES_GCM_TYPE_URL)) {
            try {
                com.google.crypto.tink.proto.AesGcmKeyFormat gcmKeyFormat = com.google.crypto.tink.proto.AesGcmKeyFormat.parseFrom(demTemplate.getValue(), com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
                this.aesGcmKey = (com.google.crypto.tink.proto.AesGcmKey) com.google.crypto.tink.Registry.newKey(demTemplate);
                this.symmetricKeySize = gcmKeyFormat.getKeySize();
                return;
            } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
                throw new java.security.GeneralSecurityException("invalid KeyFormat protobuf, expected AesGcmKeyFormat", e);
            }
        }
        if (typeUrl.equals(com.google.crypto.tink.aead.AeadConfig.AES_CTR_HMAC_AEAD_TYPE_URL)) {
            try {
                com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat aesCtrHmacAeadKeyFormat = com.google.crypto.tink.proto.AesCtrHmacAeadKeyFormat.parseFrom(demTemplate.getValue(), com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
                this.aesCtrHmacAeadKey = (com.google.crypto.tink.proto.AesCtrHmacAeadKey) com.google.crypto.tink.Registry.newKey(demTemplate);
                this.aesCtrKeySize = aesCtrHmacAeadKeyFormat.getAesCtrKeyFormat().getKeySize();
                int hmacKeySize = aesCtrHmacAeadKeyFormat.getHmacKeyFormat().getKeySize();
                this.symmetricKeySize = this.aesCtrKeySize + hmacKeySize;
                return;
            } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e2) {
                throw new java.security.GeneralSecurityException("invalid KeyFormat protobuf, expected AesCtrHmacAeadKeyFormat", e2);
            }
        }
        if (typeUrl.equals(com.google.crypto.tink.daead.DeterministicAeadConfig.AES_SIV_TYPE_URL)) {
            try {
                com.google.crypto.tink.proto.AesSivKeyFormat aesSivKeyFormat = com.google.crypto.tink.proto.AesSivKeyFormat.parseFrom(demTemplate.getValue(), com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
                this.aesSivKey = (com.google.crypto.tink.proto.AesSivKey) com.google.crypto.tink.Registry.newKey(demTemplate);
                this.symmetricKeySize = aesSivKeyFormat.getKeySize();
                return;
            } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e3) {
                throw new java.security.GeneralSecurityException("invalid KeyFormat protobuf, expected AesCtrHmacAeadKeyFormat", e3);
            }
        }
        throw new java.security.GeneralSecurityException("unsupported AEAD DEM key type: " + typeUrl);
    }

    @Override // com.google.crypto.tink.subtle.EciesAeadHkdfDemHelper
    public int getSymmetricKeySizeInBytes() {
        return this.symmetricKeySize;
    }

    @Override // com.google.crypto.tink.subtle.EciesAeadHkdfDemHelper
    public com.google.crypto.tink.hybrid.subtle.AeadOrDaead getAeadOrDaead(final byte[] symmetricKeyValue) throws java.security.GeneralSecurityException {
        if (symmetricKeyValue.length != getSymmetricKeySizeInBytes()) {
            throw new java.security.GeneralSecurityException("Symmetric key has incorrect length");
        }
        if (this.demKeyTypeUrl.equals(com.google.crypto.tink.aead.AeadConfig.AES_GCM_TYPE_URL)) {
            com.google.crypto.tink.proto.AesGcmKey aeadKey = com.google.crypto.tink.proto.AesGcmKey.newBuilder().mergeFrom((com.google.crypto.tink.proto.AesGcmKey.Builder) this.aesGcmKey).setKeyValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(symmetricKeyValue, 0, this.symmetricKeySize)).build();
            return new com.google.crypto.tink.hybrid.subtle.AeadOrDaead((com.google.crypto.tink.Aead) com.google.crypto.tink.Registry.getPrimitive(this.demKeyTypeUrl, aeadKey, com.google.crypto.tink.Aead.class));
        }
        if (this.demKeyTypeUrl.equals(com.google.crypto.tink.aead.AeadConfig.AES_CTR_HMAC_AEAD_TYPE_URL)) {
            byte[] aesCtrKeyValue = java.util.Arrays.copyOfRange(symmetricKeyValue, 0, this.aesCtrKeySize);
            byte[] hmacKeyValue = java.util.Arrays.copyOfRange(symmetricKeyValue, this.aesCtrKeySize, this.symmetricKeySize);
            com.google.crypto.tink.proto.AesCtrKey aesCtrKey = com.google.crypto.tink.proto.AesCtrKey.newBuilder().mergeFrom((com.google.crypto.tink.proto.AesCtrKey.Builder) this.aesCtrHmacAeadKey.getAesCtrKey()).setKeyValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(aesCtrKeyValue)).build();
            com.google.crypto.tink.proto.HmacKey hmacKey = com.google.crypto.tink.proto.HmacKey.newBuilder().mergeFrom((com.google.crypto.tink.proto.HmacKey.Builder) this.aesCtrHmacAeadKey.getHmacKey()).setKeyValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(hmacKeyValue)).build();
            com.google.crypto.tink.proto.AesCtrHmacAeadKey aeadKey2 = com.google.crypto.tink.proto.AesCtrHmacAeadKey.newBuilder().setVersion(this.aesCtrHmacAeadKey.getVersion()).setAesCtrKey(aesCtrKey).setHmacKey(hmacKey).build();
            return new com.google.crypto.tink.hybrid.subtle.AeadOrDaead((com.google.crypto.tink.Aead) com.google.crypto.tink.Registry.getPrimitive(this.demKeyTypeUrl, aeadKey2, com.google.crypto.tink.Aead.class));
        }
        if (this.demKeyTypeUrl.equals(com.google.crypto.tink.daead.DeterministicAeadConfig.AES_SIV_TYPE_URL)) {
            com.google.crypto.tink.proto.AesSivKey daeadKey = com.google.crypto.tink.proto.AesSivKey.newBuilder().mergeFrom((com.google.crypto.tink.proto.AesSivKey.Builder) this.aesSivKey).setKeyValue(com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(symmetricKeyValue, 0, this.symmetricKeySize)).build();
            return new com.google.crypto.tink.hybrid.subtle.AeadOrDaead((com.google.crypto.tink.DeterministicAead) com.google.crypto.tink.Registry.getPrimitive(this.demKeyTypeUrl, daeadKey, com.google.crypto.tink.DeterministicAead.class));
        }
        throw new java.security.GeneralSecurityException("unknown DEM key type");
    }
}
