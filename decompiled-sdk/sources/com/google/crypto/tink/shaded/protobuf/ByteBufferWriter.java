package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class ByteBufferWriter {
    private static final java.lang.ThreadLocal<java.lang.ref.SoftReference<byte[]>> BUFFER = new java.lang.ThreadLocal<>();
    private static final float BUFFER_REALLOCATION_THRESHOLD = 0.5f;
    private static final long CHANNEL_FIELD_OFFSET;
    private static final java.lang.Class<?> FILE_OUTPUT_STREAM_CLASS;
    private static final int MAX_CACHED_BUFFER_SIZE = 16384;
    private static final int MIN_CACHED_BUFFER_SIZE = 1024;

    private ByteBufferWriter() {
    }

    static {
        java.lang.Class<?> clsSafeGetClass = safeGetClass("java.io.FileOutputStream");
        FILE_OUTPUT_STREAM_CLASS = clsSafeGetClass;
        CHANNEL_FIELD_OFFSET = getChannelFieldOffset(clsSafeGetClass);
    }

    static void clearCachedBuffer() {
        BUFFER.set(null);
    }

    static void write(java.nio.ByteBuffer buffer, java.io.OutputStream output) throws java.io.IOException {
        int initialPos = buffer.position();
        try {
            if (buffer.hasArray()) {
                output.write(buffer.array(), buffer.arrayOffset() + buffer.position(), buffer.remaining());
            } else if (!writeToChannel(buffer, output)) {
                byte[] array = getOrCreateBuffer(buffer.remaining());
                while (buffer.hasRemaining()) {
                    int length = java.lang.Math.min(buffer.remaining(), array.length);
                    buffer.get(array, 0, length);
                    output.write(array, 0, length);
                }
            }
        } finally {
            buffer.position(initialPos);
        }
    }

    private static byte[] getOrCreateBuffer(int requestedSize) {
        int requestedSize2 = java.lang.Math.max(requestedSize, MIN_CACHED_BUFFER_SIZE);
        byte[] buffer = getBuffer();
        if (buffer == null || needToReallocate(requestedSize2, buffer.length)) {
            buffer = new byte[requestedSize2];
            if (requestedSize2 <= MAX_CACHED_BUFFER_SIZE) {
                setBuffer(buffer);
            }
        }
        return buffer;
    }

    private static boolean needToReallocate(int requestedSize, int bufferLength) {
        return bufferLength < requestedSize && ((float) bufferLength) < ((float) requestedSize) * BUFFER_REALLOCATION_THRESHOLD;
    }

    private static byte[] getBuffer() {
        java.lang.ref.SoftReference<byte[]> sr = BUFFER.get();
        if (sr == null) {
            return null;
        }
        return sr.get();
    }

    private static void setBuffer(byte[] value) {
        BUFFER.set(new java.lang.ref.SoftReference<>(value));
    }

    private static boolean writeToChannel(java.nio.ByteBuffer buffer, java.io.OutputStream output) throws java.io.IOException {
        long j = CHANNEL_FIELD_OFFSET;
        if (j >= 0 && FILE_OUTPUT_STREAM_CLASS.isInstance(output)) {
            java.nio.channels.WritableByteChannel channel = null;
            try {
                channel = (java.nio.channels.WritableByteChannel) com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getObject(output, j);
            } catch (java.lang.ClassCastException e) {
            }
            if (channel != null) {
                channel.write(buffer);
                return true;
            }
            return false;
        }
        return false;
    }

    private static java.lang.Class<?> safeGetClass(java.lang.String className) {
        try {
            return java.lang.Class.forName(className);
        } catch (java.lang.ClassNotFoundException e) {
            return null;
        }
    }

    private static long getChannelFieldOffset(java.lang.Class<?> clazz) {
        if (clazz != null) {
            try {
                if (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.hasUnsafeArrayOperations()) {
                    java.lang.reflect.Field field = clazz.getDeclaredField("channel");
                    return com.google.crypto.tink.shaded.protobuf.UnsafeUtil.objectFieldOffset(field);
                }
                return -1L;
            } catch (java.lang.Throwable th) {
                return -1L;
            }
        }
        return -1L;
    }
}
