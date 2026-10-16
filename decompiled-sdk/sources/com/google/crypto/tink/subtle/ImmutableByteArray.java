package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class ImmutableByteArray {
    private final byte[] data;

    public static com.google.crypto.tink.subtle.ImmutableByteArray of(final byte[] data) {
        if (data == null) {
            return null;
        }
        return of(data, 0, data.length);
    }

    public static com.google.crypto.tink.subtle.ImmutableByteArray of(final byte[] data, final int start, final int len) {
        return new com.google.crypto.tink.subtle.ImmutableByteArray(data, start, len);
    }

    public byte[] getBytes() {
        byte[] bArr = this.data;
        byte[] result = new byte[bArr.length];
        java.lang.System.arraycopy(bArr, 0, result, 0, bArr.length);
        return result;
    }

    public int getLength() {
        return this.data.length;
    }

    private ImmutableByteArray(final byte[] buf, final int start, final int len) {
        byte[] bArr = new byte[len];
        this.data = bArr;
        java.lang.System.arraycopy(buf, start, bArr, 0, len);
    }
}
