package com.google.crypto.tink;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface KeyManager<P> {
    boolean doesSupport(java.lang.String typeUrl);

    java.lang.String getKeyType();

    P getPrimitive(com.google.crypto.tink.shaded.protobuf.ByteString serializedKey) throws java.security.GeneralSecurityException;

    P getPrimitive(com.google.crypto.tink.shaded.protobuf.MessageLite key) throws java.security.GeneralSecurityException;

    java.lang.Class<P> getPrimitiveClass();

    int getVersion();

    com.google.crypto.tink.shaded.protobuf.MessageLite newKey(com.google.crypto.tink.shaded.protobuf.ByteString serializedKeyFormat) throws java.security.GeneralSecurityException;

    com.google.crypto.tink.shaded.protobuf.MessageLite newKey(com.google.crypto.tink.shaded.protobuf.MessageLite keyFormat) throws java.security.GeneralSecurityException;

    com.google.crypto.tink.proto.KeyData newKeyData(com.google.crypto.tink.shaded.protobuf.ByteString serializedKeyFormat) throws java.security.GeneralSecurityException;
}
