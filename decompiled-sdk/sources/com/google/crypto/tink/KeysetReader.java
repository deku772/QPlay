package com.google.crypto.tink;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface KeysetReader {
    com.google.crypto.tink.proto.Keyset read() throws java.io.IOException;

    com.google.crypto.tink.proto.EncryptedKeyset readEncrypted() throws java.io.IOException;
}
