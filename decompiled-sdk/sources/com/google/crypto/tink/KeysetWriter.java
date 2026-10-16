package com.google.crypto.tink;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface KeysetWriter {
    void write(com.google.crypto.tink.proto.EncryptedKeyset keyset) throws java.io.IOException;

    void write(com.google.crypto.tink.proto.Keyset keyset) throws java.io.IOException;
}
