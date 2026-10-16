package com.google.crypto.tink;

@java.lang.Deprecated
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class NoSecretKeysetHandle {
    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeysetHandle parseFrom(final byte[] serialized) throws java.security.GeneralSecurityException {
        try {
            com.google.crypto.tink.proto.Keyset keyset = com.google.crypto.tink.proto.Keyset.parseFrom(serialized, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
            validate(keyset);
            return com.google.crypto.tink.KeysetHandle.fromKeyset(keyset);
        } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
            throw new java.security.GeneralSecurityException("invalid keyset");
        }
    }

    public static final com.google.crypto.tink.KeysetHandle read(com.google.crypto.tink.KeysetReader reader) throws java.security.GeneralSecurityException, java.io.IOException {
        com.google.crypto.tink.proto.Keyset keyset = reader.read();
        validate(keyset);
        return com.google.crypto.tink.KeysetHandle.fromKeyset(keyset);
    }

    private static void validate(com.google.crypto.tink.proto.Keyset keyset) throws java.security.GeneralSecurityException {
        for (com.google.crypto.tink.proto.Keyset.Key key : keyset.getKeyList()) {
            if (key.getKeyData().getKeyMaterialType() == com.google.crypto.tink.proto.KeyData.KeyMaterialType.UNKNOWN_KEYMATERIAL || key.getKeyData().getKeyMaterialType() == com.google.crypto.tink.proto.KeyData.KeyMaterialType.SYMMETRIC || key.getKeyData().getKeyMaterialType() == com.google.crypto.tink.proto.KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE) {
                throw new java.security.GeneralSecurityException("keyset contains secret key material");
            }
        }
    }
}
