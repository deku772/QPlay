package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class UnsafeByteOperations {
    private UnsafeByteOperations() {
    }

    public static com.google.crypto.tink.shaded.protobuf.ByteString unsafeWrap(byte[] buffer) {
        return com.google.crypto.tink.shaded.protobuf.ByteString.wrap(buffer);
    }

    public static com.google.crypto.tink.shaded.protobuf.ByteString unsafeWrap(byte[] buffer, int offset, int length) {
        return com.google.crypto.tink.shaded.protobuf.ByteString.wrap(buffer, offset, length);
    }

    public static com.google.crypto.tink.shaded.protobuf.ByteString unsafeWrap(java.nio.ByteBuffer buffer) {
        return com.google.crypto.tink.shaded.protobuf.ByteString.wrap(buffer);
    }

    public static void unsafeWriteTo(com.google.crypto.tink.shaded.protobuf.ByteString bytes, com.google.crypto.tink.shaded.protobuf.ByteOutput output) throws java.io.IOException {
        bytes.writeTo(output);
    }
}
