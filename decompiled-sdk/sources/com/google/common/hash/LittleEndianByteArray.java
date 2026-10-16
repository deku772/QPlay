package com.google.common.hash;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class LittleEndianByteArray {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final com.google.common.hash.LittleEndianByteArray.LittleEndianBytes byteArray;

    private enum JavaLittleEndianBytes implements com.google.common.hash.LittleEndianByteArray.LittleEndianBytes {
        INSTANCE { // from class: com.google.common.hash.LittleEndianByteArray.JavaLittleEndianBytes.1
            @Override // com.google.common.hash.LittleEndianByteArray.LittleEndianBytes
            public long getLongLittleEndian(byte[] source, int offset) {
                return com.google.common.primitives.Longs.fromBytes(source[offset + 7], source[offset + 6], source[offset + 5], source[offset + 4], source[offset + 3], source[offset + 2], source[offset + 1], source[offset]);
            }

            @Override // com.google.common.hash.LittleEndianByteArray.LittleEndianBytes
            public void putLongLittleEndian(byte[] sink, int offset, long value) {
                long mask = 255;
                for (int i = 0; i < 8; i++) {
                    sink[offset + i] = (byte) ((value & mask) >> (i * 8));
                    mask <<= 8;
                }
            }
        }
    }

    private interface LittleEndianBytes {
        long getLongLittleEndian(byte[] bArr, int i);

        void putLongLittleEndian(byte[] bArr, int i, long j);
    }

    static {
        com.google.common.hash.LittleEndianByteArray.LittleEndianBytes littleEndianBytes;
        com.google.common.hash.LittleEndianByteArray.LittleEndianBytes theGetter = com.google.common.hash.LittleEndianByteArray.JavaLittleEndianBytes.INSTANCE;
        try {
            java.lang.String arch = java.lang.System.getProperty("os.arch");
            if ("amd64".equals(arch)) {
                if (java.nio.ByteOrder.nativeOrder().equals(java.nio.ByteOrder.LITTLE_ENDIAN)) {
                    littleEndianBytes = com.google.common.hash.LittleEndianByteArray.UnsafeByteArray.UNSAFE_LITTLE_ENDIAN;
                } else {
                    littleEndianBytes = com.google.common.hash.LittleEndianByteArray.UnsafeByteArray.UNSAFE_BIG_ENDIAN;
                }
                theGetter = littleEndianBytes;
            }
        } catch (java.lang.Throwable th) {
        }
        byteArray = theGetter;
    }

    static long load64(byte[] input, int offset) {
        if (input.length < offset + 8) {
            throw new java.lang.AssertionError();
        }
        return byteArray.getLongLittleEndian(input, offset);
    }

    static long load64Safely(byte[] input, int offset, int length) {
        long result = 0;
        int limit = java.lang.Math.min(length, 8);
        for (int i = 0; i < limit; i++) {
            result |= (input[offset + i] & 255) << (i * 8);
        }
        return result;
    }

    static void store64(byte[] sink, int offset, long value) {
        if (offset < 0 || offset + 8 > sink.length) {
            throw new java.lang.AssertionError();
        }
        byteArray.putLongLittleEndian(sink, offset, value);
    }

    static int load32(byte[] source, int offset) {
        return (source[offset] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) | ((source[offset + 1] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 8) | ((source[offset + 2] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 16) | ((source[offset + 3] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 24);
    }

    static boolean usingUnsafe() {
        return byteArray instanceof com.google.common.hash.LittleEndianByteArray.UnsafeByteArray;
    }

    private enum UnsafeByteArray implements com.google.common.hash.LittleEndianByteArray.LittleEndianBytes {
        UNSAFE_LITTLE_ENDIAN { // from class: com.google.common.hash.LittleEndianByteArray.UnsafeByteArray.1
            @Override // com.google.common.hash.LittleEndianByteArray.LittleEndianBytes
            public long getLongLittleEndian(byte[] array, int offset) {
                return com.google.common.hash.LittleEndianByteArray.UnsafeByteArray.theUnsafe.getLong(array, offset + com.google.common.hash.LittleEndianByteArray.UnsafeByteArray.BYTE_ARRAY_BASE_OFFSET);
            }

            @Override // com.google.common.hash.LittleEndianByteArray.LittleEndianBytes
            public void putLongLittleEndian(byte[] array, int offset, long value) {
                com.google.common.hash.LittleEndianByteArray.UnsafeByteArray.theUnsafe.putLong(array, offset + com.google.common.hash.LittleEndianByteArray.UnsafeByteArray.BYTE_ARRAY_BASE_OFFSET, value);
            }
        },
        UNSAFE_BIG_ENDIAN { // from class: com.google.common.hash.LittleEndianByteArray.UnsafeByteArray.2
            @Override // com.google.common.hash.LittleEndianByteArray.LittleEndianBytes
            public long getLongLittleEndian(byte[] array, int offset) {
                long bigEndian = com.google.common.hash.LittleEndianByteArray.UnsafeByteArray.theUnsafe.getLong(array, offset + com.google.common.hash.LittleEndianByteArray.UnsafeByteArray.BYTE_ARRAY_BASE_OFFSET);
                return java.lang.Long.reverseBytes(bigEndian);
            }

            @Override // com.google.common.hash.LittleEndianByteArray.LittleEndianBytes
            public void putLongLittleEndian(byte[] array, int offset, long value) {
                long littleEndianValue = java.lang.Long.reverseBytes(value);
                com.google.common.hash.LittleEndianByteArray.UnsafeByteArray.theUnsafe.putLong(array, offset + com.google.common.hash.LittleEndianByteArray.UnsafeByteArray.BYTE_ARRAY_BASE_OFFSET, littleEndianValue);
            }
        };

        private static final int BYTE_ARRAY_BASE_OFFSET;
        private static final sun.misc.Unsafe theUnsafe;

        static {
            sun.misc.Unsafe unsafe = getUnsafe();
            theUnsafe = unsafe;
            BYTE_ARRAY_BASE_OFFSET = unsafe.arrayBaseOffset(byte[].class);
            if (unsafe.arrayIndexScale(byte[].class) != 1) {
                throw new java.lang.AssertionError();
            }
        }

        private static sun.misc.Unsafe getUnsafe() {
            try {
                return sun.misc.Unsafe.getUnsafe();
            } catch (java.lang.SecurityException e) {
                try {
                    return (sun.misc.Unsafe) java.security.AccessController.doPrivileged(new java.security.PrivilegedExceptionAction<sun.misc.Unsafe>() { // from class: com.google.common.hash.LittleEndianByteArray.UnsafeByteArray.3
                        @Override // java.security.PrivilegedExceptionAction
                        public sun.misc.Unsafe run() throws java.lang.Exception {
                            for (java.lang.reflect.Field f : sun.misc.Unsafe.class.getDeclaredFields()) {
                                f.setAccessible(true);
                                java.lang.Object x = f.get(null);
                                if (sun.misc.Unsafe.class.isInstance(x)) {
                                    return (sun.misc.Unsafe) sun.misc.Unsafe.class.cast(x);
                                }
                            }
                            throw new java.lang.NoSuchFieldError("the Unsafe");
                        }
                    });
                } catch (java.security.PrivilegedActionException e2) {
                    throw new java.lang.RuntimeException("Could not initialize intrinsics", e2.getCause());
                }
            }
        }
    }

    private LittleEndianByteArray() {
    }
}
