package com.google.crypto.tink;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface PrivateKeyManager<P> extends com.google.crypto.tink.KeyManager<P> {
    com.google.crypto.tink.proto.KeyData getPublicKeyData(com.google.crypto.tink.shaded.protobuf.ByteString serializedKey) throws java.security.GeneralSecurityException;
}
