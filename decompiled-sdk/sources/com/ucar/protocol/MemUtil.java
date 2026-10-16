package com.ucar.protocol;

@com.android.tools.r8.annotations.SynthesizedClassMap({com.ucar.protocol.$$Lambda$MemUtil$81QaAMc0al0LwkAos2aGAy5mRg.class, com.ucar.protocol.$$Lambda$MemUtil$ce3hx_R0FLtsSw4J7Nmbyqpm5Go.class})
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class MemUtil {
    private static final java.lang.ThreadLocal<byte[]> BYTE_ARRAYS = java.lang.ThreadLocal.withInitial(new java.util.function.Supplier() { // from class: com.ucar.protocol.-$$Lambda$MemUtil$ce3hx_R0FLtsSw4J7Nmbyqpm5Go
        @Override // java.util.function.Supplier
        public final java.lang.Object get() {
            return com.ucar.protocol.MemUtil.lambda$static$0();
        }
    });
    private static final java.lang.ThreadLocal<java.nio.ByteBuffer> BYTE_BUFFER = java.lang.ThreadLocal.withInitial(new java.util.function.Supplier() { // from class: com.ucar.protocol.-$$Lambda$MemUtil$81QaAMc0al0LwkAos-2aGAy5mRg
        @Override // java.util.function.Supplier
        public final java.lang.Object get() {
            return java.nio.ByteBuffer.wrap(com.ucar.protocol.MemUtil.tempArray(131072));
        }
    });
    public static final byte[] EMPTY_BYTE_ARRAY;
    public static final java.nio.ByteBuffer EMPTY_BYTE_BUFFER;
    private static final int MAX_TL_ARRAY_LEN = 131072;

    static {
        byte[] bArr = new byte[0];
        EMPTY_BYTE_ARRAY = bArr;
        EMPTY_BYTE_BUFFER = java.nio.ByteBuffer.wrap(bArr);
    }

    static /* synthetic */ byte[] lambda$static$0() {
        return new byte[131072];
    }

    public static byte[] tempArray(int minLength) {
        return minLength <= 131072 ? BYTE_ARRAYS.get() : new byte[minLength];
    }

    public static java.nio.ByteBuffer tempBuffer(int minLength) {
        java.nio.ByteBuffer buffer = minLength <= 131072 ? BYTE_BUFFER.get() : java.nio.ByteBuffer.allocate(minLength);
        if (buffer != null) {
            buffer.clear();
            buffer.limit(minLength);
        }
        return buffer;
    }
}
