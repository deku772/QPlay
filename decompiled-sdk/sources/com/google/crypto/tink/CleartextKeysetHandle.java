package com.google.crypto.tink;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class CleartextKeysetHandle {
    @java.lang.Deprecated
    public static final com.google.crypto.tink.KeysetHandle parseFrom(final byte[] serialized) throws java.security.GeneralSecurityException {
        try {
            com.google.crypto.tink.proto.Keyset keyset = com.google.crypto.tink.proto.Keyset.parseFrom(serialized, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
            return com.google.crypto.tink.KeysetHandle.fromKeyset(keyset);
        } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException e) {
            throw new java.security.GeneralSecurityException("invalid keyset");
        }
    }

    public static com.google.crypto.tink.KeysetHandle read(com.google.crypto.tink.KeysetReader reader) throws java.security.GeneralSecurityException, java.io.IOException {
        return com.google.crypto.tink.KeysetHandle.fromKeyset(reader.read());
    }

    public static com.google.crypto.tink.proto.Keyset getKeyset(com.google.crypto.tink.KeysetHandle keysetHandle) {
        return keysetHandle.getKeyset();
    }

    public static com.google.crypto.tink.KeysetHandle fromKeyset(com.google.crypto.tink.proto.Keyset keyset) throws java.security.GeneralSecurityException {
        return com.google.crypto.tink.KeysetHandle.fromKeyset(keyset);
    }

    public static void write(com.google.crypto.tink.KeysetHandle handle, com.google.crypto.tink.KeysetWriter keysetWriter) throws java.io.IOException {
        keysetWriter.write(handle.getKeyset());
    }
}
