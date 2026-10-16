package com.google.common.io;

@com.google.errorprone.annotations.DoNotMock("Implement it normally")
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface ByteProcessor<T> {
    T getResult();

    boolean processBytes(byte[] bArr, int i, int i2) throws java.io.IOException;
}
