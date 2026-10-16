package com.google.crypto.tink;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class Util {
    public static final java.nio.charset.Charset UTF_8 = java.nio.charset.Charset.forName(com.ucar.vehiclesdk.datacenter.ByteUtil.DECODE_FORMAT);

    Util() {
    }

    public static com.google.crypto.tink.proto.KeysetInfo getKeysetInfo(com.google.crypto.tink.proto.Keyset keyset) {
        com.google.crypto.tink.proto.KeysetInfo.Builder info = com.google.crypto.tink.proto.KeysetInfo.newBuilder().setPrimaryKeyId(keyset.getPrimaryKeyId());
        for (com.google.crypto.tink.proto.Keyset.Key key : keyset.getKeyList()) {
            info.addKeyInfo(getKeyInfo(key));
        }
        return info.build();
    }

    public static com.google.crypto.tink.proto.KeysetInfo.KeyInfo getKeyInfo(com.google.crypto.tink.proto.Keyset.Key key) {
        return com.google.crypto.tink.proto.KeysetInfo.KeyInfo.newBuilder().setTypeUrl(key.getKeyData().getTypeUrl()).setStatus(key.getStatus()).setOutputPrefixType(key.getOutputPrefixType()).setKeyId(key.getKeyId()).build();
    }

    public static void validateKey(com.google.crypto.tink.proto.Keyset.Key key) throws java.security.GeneralSecurityException {
        if (!key.hasKeyData()) {
            throw new java.security.GeneralSecurityException(java.lang.String.format("key %d has no key data", java.lang.Integer.valueOf(key.getKeyId())));
        }
        if (key.getOutputPrefixType() == com.google.crypto.tink.proto.OutputPrefixType.UNKNOWN_PREFIX) {
            throw new java.security.GeneralSecurityException(java.lang.String.format("key %d has unknown prefix", java.lang.Integer.valueOf(key.getKeyId())));
        }
        if (key.getStatus() == com.google.crypto.tink.proto.KeyStatusType.UNKNOWN_STATUS) {
            throw new java.security.GeneralSecurityException(java.lang.String.format("key %d has unknown status", java.lang.Integer.valueOf(key.getKeyId())));
        }
    }

    public static void validateKeyset(com.google.crypto.tink.proto.Keyset keyset) throws java.security.GeneralSecurityException {
        int primaryKeyId = keyset.getPrimaryKeyId();
        boolean hasPrimaryKey = false;
        boolean containsOnlyPublicKeyMaterial = true;
        int numEnabledKeys = 0;
        for (com.google.crypto.tink.proto.Keyset.Key key : keyset.getKeyList()) {
            if (key.getStatus() == com.google.crypto.tink.proto.KeyStatusType.ENABLED) {
                validateKey(key);
                if (key.getKeyId() == primaryKeyId) {
                    if (hasPrimaryKey) {
                        throw new java.security.GeneralSecurityException("keyset contains multiple primary keys");
                    }
                    hasPrimaryKey = true;
                }
                if (key.getKeyData().getKeyMaterialType() != com.google.crypto.tink.proto.KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC) {
                    containsOnlyPublicKeyMaterial = false;
                }
                numEnabledKeys++;
            }
        }
        if (numEnabledKeys == 0) {
            throw new java.security.GeneralSecurityException("keyset must contain at least one ENABLED key");
        }
        if (!hasPrimaryKey && !containsOnlyPublicKeyMaterial) {
            throw new java.security.GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
    }

    public static byte[] readAll(java.io.InputStream inputStream) throws java.io.IOException {
        java.io.ByteArrayOutputStream result = new java.io.ByteArrayOutputStream();
        byte[] buf = new byte[1024];
        while (true) {
            int count = inputStream.read(buf);
            if (count != -1) {
                result.write(buf, 0, count);
            } else {
                return result.toByteArray();
            }
        }
    }
}
