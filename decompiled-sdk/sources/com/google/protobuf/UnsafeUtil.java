package com.google.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class UnsafeUtil {
    private static final long BOOLEAN_ARRAY_BASE_OFFSET;
    private static final long BOOLEAN_ARRAY_INDEX_SCALE;
    private static final long BUFFER_ADDRESS_OFFSET;
    private static final int BYTE_ARRAY_ALIGNMENT;
    static final long BYTE_ARRAY_BASE_OFFSET;
    private static final long DOUBLE_ARRAY_BASE_OFFSET;
    private static final long DOUBLE_ARRAY_INDEX_SCALE;
    private static final long FLOAT_ARRAY_BASE_OFFSET;
    private static final long FLOAT_ARRAY_INDEX_SCALE;
    private static final long INT_ARRAY_BASE_OFFSET;
    private static final long INT_ARRAY_INDEX_SCALE;
    static final boolean IS_BIG_ENDIAN;
    private static final long LONG_ARRAY_BASE_OFFSET;
    private static final long LONG_ARRAY_INDEX_SCALE;
    private static final long OBJECT_ARRAY_BASE_OFFSET;
    private static final long OBJECT_ARRAY_INDEX_SCALE;
    private static final int STRIDE = 8;
    private static final int STRIDE_ALIGNMENT_MASK = 7;
    private static final sun.misc.Unsafe UNSAFE = getUnsafe();
    private static final java.lang.Class<?> MEMORY_CLASS = com.google.protobuf.Android.getMemoryClass();
    private static final boolean IS_ANDROID_64 = determineAndroidSupportByAddressSize(java.lang.Long.TYPE);
    private static final boolean IS_ANDROID_32 = determineAndroidSupportByAddressSize(java.lang.Integer.TYPE);
    private static final com.google.protobuf.UnsafeUtil.MemoryAccessor MEMORY_ACCESSOR = getMemoryAccessor();
    private static final boolean HAS_UNSAFE_BYTEBUFFER_OPERATIONS = supportsUnsafeByteBufferOperations();
    private static final boolean HAS_UNSAFE_ARRAY_OPERATIONS = supportsUnsafeArrayOperations();

    static {
        long jArrayBaseOffset = arrayBaseOffset(byte[].class);
        BYTE_ARRAY_BASE_OFFSET = jArrayBaseOffset;
        BOOLEAN_ARRAY_BASE_OFFSET = arrayBaseOffset(boolean[].class);
        BOOLEAN_ARRAY_INDEX_SCALE = arrayIndexScale(boolean[].class);
        INT_ARRAY_BASE_OFFSET = arrayBaseOffset(int[].class);
        INT_ARRAY_INDEX_SCALE = arrayIndexScale(int[].class);
        LONG_ARRAY_BASE_OFFSET = arrayBaseOffset(long[].class);
        LONG_ARRAY_INDEX_SCALE = arrayIndexScale(long[].class);
        FLOAT_ARRAY_BASE_OFFSET = arrayBaseOffset(float[].class);
        FLOAT_ARRAY_INDEX_SCALE = arrayIndexScale(float[].class);
        DOUBLE_ARRAY_BASE_OFFSET = arrayBaseOffset(double[].class);
        DOUBLE_ARRAY_INDEX_SCALE = arrayIndexScale(double[].class);
        OBJECT_ARRAY_BASE_OFFSET = arrayBaseOffset(java.lang.Object[].class);
        OBJECT_ARRAY_INDEX_SCALE = arrayIndexScale(java.lang.Object[].class);
        BUFFER_ADDRESS_OFFSET = fieldOffset(bufferAddressField());
        BYTE_ARRAY_ALIGNMENT = (int) (7 & jArrayBaseOffset);
        IS_BIG_ENDIAN = java.nio.ByteOrder.nativeOrder() == java.nio.ByteOrder.BIG_ENDIAN;
    }

    private UnsafeUtil() {
    }

    static boolean hasUnsafeArrayOperations() {
        return HAS_UNSAFE_ARRAY_OPERATIONS;
    }

    static boolean hasUnsafeByteBufferOperations() {
        return HAS_UNSAFE_BYTEBUFFER_OPERATIONS;
    }

    static boolean isAndroid64() {
        return IS_ANDROID_64;
    }

    static <T> T allocateInstance(java.lang.Class<T> cls) {
        try {
            return (T) UNSAFE.allocateInstance(cls);
        } catch (java.lang.InstantiationException e) {
            throw new java.lang.IllegalStateException(e);
        }
    }

    static long objectFieldOffset(java.lang.reflect.Field field) {
        return MEMORY_ACCESSOR.objectFieldOffset(field);
    }

    private static int arrayBaseOffset(java.lang.Class<?> clazz) {
        if (HAS_UNSAFE_ARRAY_OPERATIONS) {
            return MEMORY_ACCESSOR.arrayBaseOffset(clazz);
        }
        return -1;
    }

    private static int arrayIndexScale(java.lang.Class<?> clazz) {
        if (HAS_UNSAFE_ARRAY_OPERATIONS) {
            return MEMORY_ACCESSOR.arrayIndexScale(clazz);
        }
        return -1;
    }

    static byte getByte(java.lang.Object target, long offset) {
        return MEMORY_ACCESSOR.getByte(target, offset);
    }

    static void putByte(java.lang.Object target, long offset, byte value) {
        MEMORY_ACCESSOR.putByte(target, offset, value);
    }

    static int getInt(java.lang.Object target, long offset) {
        return MEMORY_ACCESSOR.getInt(target, offset);
    }

    static void putInt(java.lang.Object target, long offset, int value) {
        MEMORY_ACCESSOR.putInt(target, offset, value);
    }

    static long getLong(java.lang.Object target, long offset) {
        return MEMORY_ACCESSOR.getLong(target, offset);
    }

    static void putLong(java.lang.Object target, long offset, long value) {
        MEMORY_ACCESSOR.putLong(target, offset, value);
    }

    static boolean getBoolean(java.lang.Object target, long offset) {
        return MEMORY_ACCESSOR.getBoolean(target, offset);
    }

    static void putBoolean(java.lang.Object target, long offset, boolean value) {
        MEMORY_ACCESSOR.putBoolean(target, offset, value);
    }

    static float getFloat(java.lang.Object target, long offset) {
        return MEMORY_ACCESSOR.getFloat(target, offset);
    }

    static void putFloat(java.lang.Object target, long offset, float value) {
        MEMORY_ACCESSOR.putFloat(target, offset, value);
    }

    static double getDouble(java.lang.Object target, long offset) {
        return MEMORY_ACCESSOR.getDouble(target, offset);
    }

    static void putDouble(java.lang.Object target, long offset, double value) {
        MEMORY_ACCESSOR.putDouble(target, offset, value);
    }

    static java.lang.Object getObject(java.lang.Object target, long offset) {
        return MEMORY_ACCESSOR.getObject(target, offset);
    }

    static void putObject(java.lang.Object target, long offset, java.lang.Object value) {
        MEMORY_ACCESSOR.putObject(target, offset, value);
    }

    static byte getByte(byte[] target, long index) {
        return MEMORY_ACCESSOR.getByte(target, BYTE_ARRAY_BASE_OFFSET + index);
    }

    static void putByte(byte[] target, long index, byte value) {
        MEMORY_ACCESSOR.putByte(target, BYTE_ARRAY_BASE_OFFSET + index, value);
    }

    static int getInt(int[] target, long index) {
        return MEMORY_ACCESSOR.getInt(target, INT_ARRAY_BASE_OFFSET + (INT_ARRAY_INDEX_SCALE * index));
    }

    static void putInt(int[] target, long index, int value) {
        MEMORY_ACCESSOR.putInt(target, INT_ARRAY_BASE_OFFSET + (INT_ARRAY_INDEX_SCALE * index), value);
    }

    static long getLong(long[] target, long index) {
        return MEMORY_ACCESSOR.getLong(target, LONG_ARRAY_BASE_OFFSET + (LONG_ARRAY_INDEX_SCALE * index));
    }

    static void putLong(long[] target, long index, long value) {
        MEMORY_ACCESSOR.putLong(target, LONG_ARRAY_BASE_OFFSET + (LONG_ARRAY_INDEX_SCALE * index), value);
    }

    static boolean getBoolean(boolean[] target, long index) {
        return MEMORY_ACCESSOR.getBoolean(target, BOOLEAN_ARRAY_BASE_OFFSET + (BOOLEAN_ARRAY_INDEX_SCALE * index));
    }

    static void putBoolean(boolean[] target, long index, boolean value) {
        MEMORY_ACCESSOR.putBoolean(target, BOOLEAN_ARRAY_BASE_OFFSET + (BOOLEAN_ARRAY_INDEX_SCALE * index), value);
    }

    static float getFloat(float[] target, long index) {
        return MEMORY_ACCESSOR.getFloat(target, FLOAT_ARRAY_BASE_OFFSET + (FLOAT_ARRAY_INDEX_SCALE * index));
    }

    static void putFloat(float[] target, long index, float value) {
        MEMORY_ACCESSOR.putFloat(target, FLOAT_ARRAY_BASE_OFFSET + (FLOAT_ARRAY_INDEX_SCALE * index), value);
    }

    static double getDouble(double[] target, long index) {
        return MEMORY_ACCESSOR.getDouble(target, DOUBLE_ARRAY_BASE_OFFSET + (DOUBLE_ARRAY_INDEX_SCALE * index));
    }

    static void putDouble(double[] target, long index, double value) {
        MEMORY_ACCESSOR.putDouble(target, DOUBLE_ARRAY_BASE_OFFSET + (DOUBLE_ARRAY_INDEX_SCALE * index), value);
    }

    static java.lang.Object getObject(java.lang.Object[] target, long index) {
        return MEMORY_ACCESSOR.getObject(target, OBJECT_ARRAY_BASE_OFFSET + (OBJECT_ARRAY_INDEX_SCALE * index));
    }

    static void putObject(java.lang.Object[] target, long index, java.lang.Object value) {
        MEMORY_ACCESSOR.putObject(target, OBJECT_ARRAY_BASE_OFFSET + (OBJECT_ARRAY_INDEX_SCALE * index), value);
    }

    static void copyMemory(byte[] src, long srcIndex, long targetOffset, long length) {
        MEMORY_ACCESSOR.copyMemory(src, srcIndex, targetOffset, length);
    }

    static void copyMemory(long srcOffset, byte[] target, long targetIndex, long length) {
        MEMORY_ACCESSOR.copyMemory(srcOffset, target, targetIndex, length);
    }

    static void copyMemory(byte[] src, long srcIndex, byte[] target, long targetIndex, long length) {
        java.lang.System.arraycopy(src, (int) srcIndex, target, (int) targetIndex, (int) length);
    }

    static byte getByte(long address) {
        return MEMORY_ACCESSOR.getByte(address);
    }

    static void putByte(long address, byte value) {
        MEMORY_ACCESSOR.putByte(address, value);
    }

    static int getInt(long address) {
        return MEMORY_ACCESSOR.getInt(address);
    }

    static void putInt(long address, int value) {
        MEMORY_ACCESSOR.putInt(address, value);
    }

    static long getLong(long address) {
        return MEMORY_ACCESSOR.getLong(address);
    }

    static void putLong(long address, long value) {
        MEMORY_ACCESSOR.putLong(address, value);
    }

    static long addressOffset(java.nio.ByteBuffer buffer) {
        return MEMORY_ACCESSOR.getLong(buffer, BUFFER_ADDRESS_OFFSET);
    }

    static java.lang.Object getStaticObject(java.lang.reflect.Field field) {
        return MEMORY_ACCESSOR.getStaticObject(field);
    }

    static sun.misc.Unsafe getUnsafe() {
        try {
            sun.misc.Unsafe unsafe = (sun.misc.Unsafe) java.security.AccessController.doPrivileged(new java.security.PrivilegedExceptionAction<sun.misc.Unsafe>() { // from class: com.google.protobuf.UnsafeUtil.1
                @Override // java.security.PrivilegedExceptionAction
                public sun.misc.Unsafe run() throws java.lang.Exception {
                    for (java.lang.reflect.Field f : sun.misc.Unsafe.class.getDeclaredFields()) {
                        f.setAccessible(true);
                        java.lang.Object x = f.get(null);
                        if (sun.misc.Unsafe.class.isInstance(x)) {
                            return (sun.misc.Unsafe) sun.misc.Unsafe.class.cast(x);
                        }
                    }
                    return null;
                }
            });
            return unsafe;
        } catch (java.lang.Throwable th) {
            return null;
        }
    }

    private static com.google.protobuf.UnsafeUtil.MemoryAccessor getMemoryAccessor() {
        sun.misc.Unsafe unsafe = UNSAFE;
        if (unsafe == null) {
            return null;
        }
        if (com.google.protobuf.Android.isOnAndroidDevice()) {
            if (IS_ANDROID_64) {
                return new com.google.protobuf.UnsafeUtil.Android64MemoryAccessor(unsafe);
            }
            if (IS_ANDROID_32) {
                return new com.google.protobuf.UnsafeUtil.Android32MemoryAccessor(unsafe);
            }
            return null;
        }
        return new com.google.protobuf.UnsafeUtil.JvmMemoryAccessor(unsafe);
    }

    private static boolean supportsUnsafeArrayOperations() {
        com.google.protobuf.UnsafeUtil.MemoryAccessor memoryAccessor = MEMORY_ACCESSOR;
        if (memoryAccessor == null) {
            return false;
        }
        return memoryAccessor.supportsUnsafeArrayOperations();
    }

    private static boolean supportsUnsafeByteBufferOperations() {
        com.google.protobuf.UnsafeUtil.MemoryAccessor memoryAccessor = MEMORY_ACCESSOR;
        if (memoryAccessor == null) {
            return false;
        }
        return memoryAccessor.supportsUnsafeByteBufferOperations();
    }

    static boolean determineAndroidSupportByAddressSize(java.lang.Class<?> addressClass) {
        if (!com.google.protobuf.Android.isOnAndroidDevice()) {
            return false;
        }
        try {
            java.lang.Class<?> clazz = MEMORY_CLASS;
            clazz.getMethod("peekLong", addressClass, java.lang.Boolean.TYPE);
            clazz.getMethod("pokeLong", addressClass, java.lang.Long.TYPE, java.lang.Boolean.TYPE);
            clazz.getMethod("pokeInt", addressClass, java.lang.Integer.TYPE, java.lang.Boolean.TYPE);
            clazz.getMethod("peekInt", addressClass, java.lang.Boolean.TYPE);
            clazz.getMethod("pokeByte", addressClass, java.lang.Byte.TYPE);
            clazz.getMethod("peekByte", addressClass);
            clazz.getMethod("pokeByteArray", addressClass, byte[].class, java.lang.Integer.TYPE, java.lang.Integer.TYPE);
            clazz.getMethod("peekByteArray", addressClass, byte[].class, java.lang.Integer.TYPE, java.lang.Integer.TYPE);
            return true;
        } catch (java.lang.Throwable th) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.reflect.Field bufferAddressField() {
        java.lang.reflect.Field field;
        if (com.google.protobuf.Android.isOnAndroidDevice() && (field = field(java.nio.Buffer.class, "effectiveDirectAddress")) != null) {
            return field;
        }
        java.lang.reflect.Field field2 = field(java.nio.Buffer.class, "address");
        if (field2 == null || field2.getType() != java.lang.Long.TYPE) {
            return null;
        }
        return field2;
    }

    private static int firstDifferingByteIndexNativeEndian(long left, long right) {
        int n;
        if (IS_BIG_ENDIAN) {
            n = java.lang.Long.numberOfLeadingZeros(left ^ right);
        } else {
            n = java.lang.Long.numberOfTrailingZeros(left ^ right);
        }
        return n >> 3;
    }

    static int mismatch(byte[] left, int leftOff, byte[] right, int rightOff, int length) {
        if (leftOff < 0 || rightOff < 0 || length < 0 || leftOff + length > left.length || rightOff + length > right.length) {
            throw new java.lang.IndexOutOfBoundsException();
        }
        int index = 0;
        if (HAS_UNSAFE_ARRAY_OPERATIONS) {
            for (int leftAlignment = (BYTE_ARRAY_ALIGNMENT + leftOff) & 7; index < length && (leftAlignment & 7) != 0; leftAlignment++) {
                if (left[leftOff + index] == right[rightOff + index]) {
                    index++;
                } else {
                    return index;
                }
            }
            int strideLength = ((length - index) & (-8)) + index;
            while (index < strideLength) {
                long j = BYTE_ARRAY_BASE_OFFSET;
                long leftLongWord = getLong((java.lang.Object) left, leftOff + j + index);
                long rightLongWord = getLong((java.lang.Object) right, j + rightOff + index);
                if (leftLongWord == rightLongWord) {
                    index += 8;
                } else {
                    return firstDifferingByteIndexNativeEndian(leftLongWord, rightLongWord) + index;
                }
            }
        }
        while (index < length) {
            if (left[leftOff + index] == right[rightOff + index]) {
                index++;
            } else {
                return index;
            }
        }
        return -1;
    }

    private static long fieldOffset(java.lang.reflect.Field field) {
        com.google.protobuf.UnsafeUtil.MemoryAccessor memoryAccessor;
        if (field == null || (memoryAccessor = MEMORY_ACCESSOR) == null) {
            return -1L;
        }
        return memoryAccessor.objectFieldOffset(field);
    }

    private static java.lang.reflect.Field field(java.lang.Class<?> clazz, java.lang.String fieldName) {
        try {
            java.lang.reflect.Field field = clazz.getDeclaredField(fieldName);
            return field;
        } catch (java.lang.Throwable th) {
            return null;
        }
    }

    private static abstract class MemoryAccessor {
        sun.misc.Unsafe unsafe;

        public abstract void copyMemory(long j, byte[] bArr, long j2, long j3);

        public abstract void copyMemory(byte[] bArr, long j, long j2, long j3);

        public abstract boolean getBoolean(java.lang.Object obj, long j);

        public abstract byte getByte(long j);

        public abstract byte getByte(java.lang.Object obj, long j);

        public abstract double getDouble(java.lang.Object obj, long j);

        public abstract float getFloat(java.lang.Object obj, long j);

        public abstract int getInt(long j);

        public abstract long getLong(long j);

        public abstract java.lang.Object getStaticObject(java.lang.reflect.Field field);

        public abstract void putBoolean(java.lang.Object obj, long j, boolean z);

        public abstract void putByte(long j, byte b);

        public abstract void putByte(java.lang.Object obj, long j, byte b);

        public abstract void putDouble(java.lang.Object obj, long j, double d);

        public abstract void putFloat(java.lang.Object obj, long j, float f);

        public abstract void putInt(long j, int i);

        public abstract void putLong(long j, long j2);

        MemoryAccessor(sun.misc.Unsafe unsafe) {
            this.unsafe = unsafe;
        }

        public final long objectFieldOffset(java.lang.reflect.Field field) {
            return this.unsafe.objectFieldOffset(field);
        }

        public final int arrayBaseOffset(java.lang.Class<?> clazz) {
            return this.unsafe.arrayBaseOffset(clazz);
        }

        public final int arrayIndexScale(java.lang.Class<?> clazz) {
            return this.unsafe.arrayIndexScale(clazz);
        }

        public boolean supportsUnsafeArrayOperations() {
            sun.misc.Unsafe unsafe = this.unsafe;
            if (unsafe == null) {
                return false;
            }
            try {
                java.lang.Class<?> clazz = unsafe.getClass();
                clazz.getMethod("objectFieldOffset", java.lang.reflect.Field.class);
                clazz.getMethod("arrayBaseOffset", java.lang.Class.class);
                clazz.getMethod("arrayIndexScale", java.lang.Class.class);
                clazz.getMethod("getInt", java.lang.Object.class, java.lang.Long.TYPE);
                clazz.getMethod("putInt", java.lang.Object.class, java.lang.Long.TYPE, java.lang.Integer.TYPE);
                clazz.getMethod("getLong", java.lang.Object.class, java.lang.Long.TYPE);
                clazz.getMethod("putLong", java.lang.Object.class, java.lang.Long.TYPE, java.lang.Long.TYPE);
                clazz.getMethod("getObject", java.lang.Object.class, java.lang.Long.TYPE);
                clazz.getMethod("putObject", java.lang.Object.class, java.lang.Long.TYPE, java.lang.Object.class);
                return true;
            } catch (java.lang.Throwable e) {
                com.google.protobuf.UnsafeUtil.logMissingMethod(e);
                return false;
            }
        }

        public final int getInt(java.lang.Object target, long offset) {
            return this.unsafe.getInt(target, offset);
        }

        public final void putInt(java.lang.Object target, long offset, int value) {
            this.unsafe.putInt(target, offset, value);
        }

        public final long getLong(java.lang.Object target, long offset) {
            return this.unsafe.getLong(target, offset);
        }

        public final void putLong(java.lang.Object target, long offset, long value) {
            this.unsafe.putLong(target, offset, value);
        }

        public final java.lang.Object getObject(java.lang.Object target, long offset) {
            return this.unsafe.getObject(target, offset);
        }

        public final void putObject(java.lang.Object target, long offset, java.lang.Object value) {
            this.unsafe.putObject(target, offset, value);
        }

        public boolean supportsUnsafeByteBufferOperations() {
            sun.misc.Unsafe unsafe = this.unsafe;
            if (unsafe == null) {
                return false;
            }
            try {
                java.lang.Class<?> clazz = unsafe.getClass();
                clazz.getMethod("objectFieldOffset", java.lang.reflect.Field.class);
                clazz.getMethod("getLong", java.lang.Object.class, java.lang.Long.TYPE);
                return com.google.protobuf.UnsafeUtil.bufferAddressField() != null;
            } catch (java.lang.Throwable e) {
                com.google.protobuf.UnsafeUtil.logMissingMethod(e);
                return false;
            }
        }
    }

    private static final class JvmMemoryAccessor extends com.google.protobuf.UnsafeUtil.MemoryAccessor {
        JvmMemoryAccessor(sun.misc.Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public java.lang.Object getStaticObject(java.lang.reflect.Field field) {
            return getObject(this.unsafe.staticFieldBase(field), this.unsafe.staticFieldOffset(field));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public boolean supportsUnsafeArrayOperations() {
            if (!super.supportsUnsafeArrayOperations()) {
                return false;
            }
            try {
                java.lang.Class<?> clazz = this.unsafe.getClass();
                clazz.getMethod("getByte", java.lang.Object.class, java.lang.Long.TYPE);
                clazz.getMethod("putByte", java.lang.Object.class, java.lang.Long.TYPE, java.lang.Byte.TYPE);
                clazz.getMethod("getBoolean", java.lang.Object.class, java.lang.Long.TYPE);
                clazz.getMethod("putBoolean", java.lang.Object.class, java.lang.Long.TYPE, java.lang.Boolean.TYPE);
                clazz.getMethod("getFloat", java.lang.Object.class, java.lang.Long.TYPE);
                clazz.getMethod("putFloat", java.lang.Object.class, java.lang.Long.TYPE, java.lang.Float.TYPE);
                clazz.getMethod("getDouble", java.lang.Object.class, java.lang.Long.TYPE);
                clazz.getMethod("putDouble", java.lang.Object.class, java.lang.Long.TYPE, java.lang.Double.TYPE);
                return true;
            } catch (java.lang.Throwable e) {
                com.google.protobuf.UnsafeUtil.logMissingMethod(e);
                return false;
            }
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public byte getByte(java.lang.Object target, long offset) {
            return this.unsafe.getByte(target, offset);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putByte(java.lang.Object target, long offset, byte value) {
            this.unsafe.putByte(target, offset, value);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public boolean getBoolean(java.lang.Object target, long offset) {
            return this.unsafe.getBoolean(target, offset);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putBoolean(java.lang.Object target, long offset, boolean value) {
            this.unsafe.putBoolean(target, offset, value);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public float getFloat(java.lang.Object target, long offset) {
            return this.unsafe.getFloat(target, offset);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putFloat(java.lang.Object target, long offset, float value) {
            this.unsafe.putFloat(target, offset, value);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public double getDouble(java.lang.Object target, long offset) {
            return this.unsafe.getDouble(target, offset);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putDouble(java.lang.Object target, long offset, double value) {
            this.unsafe.putDouble(target, offset, value);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public boolean supportsUnsafeByteBufferOperations() {
            if (!super.supportsUnsafeByteBufferOperations()) {
                return false;
            }
            try {
                java.lang.Class<?> clazz = this.unsafe.getClass();
                clazz.getMethod("getByte", java.lang.Long.TYPE);
                clazz.getMethod("putByte", java.lang.Long.TYPE, java.lang.Byte.TYPE);
                clazz.getMethod("getInt", java.lang.Long.TYPE);
                clazz.getMethod("putInt", java.lang.Long.TYPE, java.lang.Integer.TYPE);
                clazz.getMethod("getLong", java.lang.Long.TYPE);
                clazz.getMethod("putLong", java.lang.Long.TYPE, java.lang.Long.TYPE);
                clazz.getMethod("copyMemory", java.lang.Long.TYPE, java.lang.Long.TYPE, java.lang.Long.TYPE);
                clazz.getMethod("copyMemory", java.lang.Object.class, java.lang.Long.TYPE, java.lang.Object.class, java.lang.Long.TYPE, java.lang.Long.TYPE);
                return true;
            } catch (java.lang.Throwable e) {
                com.google.protobuf.UnsafeUtil.logMissingMethod(e);
                return false;
            }
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public byte getByte(long address) {
            return this.unsafe.getByte(address);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putByte(long address, byte value) {
            this.unsafe.putByte(address, value);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public int getInt(long address) {
            return this.unsafe.getInt(address);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putInt(long address, int value) {
            this.unsafe.putInt(address, value);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public long getLong(long address) {
            return this.unsafe.getLong(address);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putLong(long address, long value) {
            this.unsafe.putLong(address, value);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void copyMemory(long srcOffset, byte[] target, long targetIndex, long length) {
            this.unsafe.copyMemory((java.lang.Object) null, srcOffset, target, com.google.protobuf.UnsafeUtil.BYTE_ARRAY_BASE_OFFSET + targetIndex, length);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void copyMemory(byte[] src, long srcIndex, long targetOffset, long length) {
            this.unsafe.copyMemory(src, com.google.protobuf.UnsafeUtil.BYTE_ARRAY_BASE_OFFSET + srcIndex, (java.lang.Object) null, targetOffset, length);
        }
    }

    private static final class Android64MemoryAccessor extends com.google.protobuf.UnsafeUtil.MemoryAccessor {
        Android64MemoryAccessor(sun.misc.Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public java.lang.Object getStaticObject(java.lang.reflect.Field field) {
            try {
                return field.get(null);
            } catch (java.lang.IllegalAccessException e) {
                return null;
            }
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public byte getByte(java.lang.Object target, long offset) {
            return com.google.protobuf.UnsafeUtil.IS_BIG_ENDIAN ? com.google.protobuf.UnsafeUtil.getByteBigEndian(target, offset) : com.google.protobuf.UnsafeUtil.getByteLittleEndian(target, offset);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putByte(java.lang.Object target, long offset, byte value) {
            if (com.google.protobuf.UnsafeUtil.IS_BIG_ENDIAN) {
                com.google.protobuf.UnsafeUtil.putByteBigEndian(target, offset, value);
            } else {
                com.google.protobuf.UnsafeUtil.putByteLittleEndian(target, offset, value);
            }
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public boolean getBoolean(java.lang.Object target, long offset) {
            return com.google.protobuf.UnsafeUtil.IS_BIG_ENDIAN ? com.google.protobuf.UnsafeUtil.getBooleanBigEndian(target, offset) : com.google.protobuf.UnsafeUtil.getBooleanLittleEndian(target, offset);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putBoolean(java.lang.Object target, long offset, boolean value) {
            if (com.google.protobuf.UnsafeUtil.IS_BIG_ENDIAN) {
                com.google.protobuf.UnsafeUtil.putBooleanBigEndian(target, offset, value);
            } else {
                com.google.protobuf.UnsafeUtil.putBooleanLittleEndian(target, offset, value);
            }
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public float getFloat(java.lang.Object target, long offset) {
            return java.lang.Float.intBitsToFloat(getInt(target, offset));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putFloat(java.lang.Object target, long offset, float value) {
            putInt(target, offset, java.lang.Float.floatToIntBits(value));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public double getDouble(java.lang.Object target, long offset) {
            return java.lang.Double.longBitsToDouble(getLong(target, offset));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putDouble(java.lang.Object target, long offset, double value) {
            putLong(target, offset, java.lang.Double.doubleToLongBits(value));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public boolean supportsUnsafeByteBufferOperations() {
            return false;
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public byte getByte(long address) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putByte(long address, byte value) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public int getInt(long address) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putInt(long address, int value) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public long getLong(long address) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putLong(long address, long value) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void copyMemory(long srcOffset, byte[] target, long targetIndex, long length) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void copyMemory(byte[] src, long srcIndex, long targetOffset, long length) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    private static final class Android32MemoryAccessor extends com.google.protobuf.UnsafeUtil.MemoryAccessor {
        private static final long SMALL_ADDRESS_MASK = -1;

        private static int smallAddress(long address) {
            return (int) ((-1) & address);
        }

        Android32MemoryAccessor(sun.misc.Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public java.lang.Object getStaticObject(java.lang.reflect.Field field) {
            try {
                return field.get(null);
            } catch (java.lang.IllegalAccessException e) {
                return null;
            }
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public byte getByte(java.lang.Object target, long offset) {
            return com.google.protobuf.UnsafeUtil.IS_BIG_ENDIAN ? com.google.protobuf.UnsafeUtil.getByteBigEndian(target, offset) : com.google.protobuf.UnsafeUtil.getByteLittleEndian(target, offset);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putByte(java.lang.Object target, long offset, byte value) {
            if (com.google.protobuf.UnsafeUtil.IS_BIG_ENDIAN) {
                com.google.protobuf.UnsafeUtil.putByteBigEndian(target, offset, value);
            } else {
                com.google.protobuf.UnsafeUtil.putByteLittleEndian(target, offset, value);
            }
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public boolean getBoolean(java.lang.Object target, long offset) {
            return com.google.protobuf.UnsafeUtil.IS_BIG_ENDIAN ? com.google.protobuf.UnsafeUtil.getBooleanBigEndian(target, offset) : com.google.protobuf.UnsafeUtil.getBooleanLittleEndian(target, offset);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putBoolean(java.lang.Object target, long offset, boolean value) {
            if (com.google.protobuf.UnsafeUtil.IS_BIG_ENDIAN) {
                com.google.protobuf.UnsafeUtil.putBooleanBigEndian(target, offset, value);
            } else {
                com.google.protobuf.UnsafeUtil.putBooleanLittleEndian(target, offset, value);
            }
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public float getFloat(java.lang.Object target, long offset) {
            return java.lang.Float.intBitsToFloat(getInt(target, offset));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putFloat(java.lang.Object target, long offset, float value) {
            putInt(target, offset, java.lang.Float.floatToIntBits(value));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public double getDouble(java.lang.Object target, long offset) {
            return java.lang.Double.longBitsToDouble(getLong(target, offset));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putDouble(java.lang.Object target, long offset, double value) {
            putLong(target, offset, java.lang.Double.doubleToLongBits(value));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public boolean supportsUnsafeByteBufferOperations() {
            return false;
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public byte getByte(long address) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putByte(long address, byte value) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public int getInt(long address) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putInt(long address, int value) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public long getLong(long address) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void putLong(long address, long value) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void copyMemory(long srcOffset, byte[] target, long targetIndex, long length) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        public void copyMemory(byte[] src, long srcIndex, long targetOffset, long length) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte getByteBigEndian(java.lang.Object target, long offset) {
        return (byte) ((getInt(target, (-4) & offset) >>> ((int) (((~offset) & 3) << 3))) & 255);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte getByteLittleEndian(java.lang.Object target, long offset) {
        return (byte) ((getInt(target, (-4) & offset) >>> ((int) ((3 & offset) << 3))) & 255);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void putByteBigEndian(java.lang.Object target, long offset, byte value) {
        int intValue = getInt(target, offset & (-4));
        int shift = ((~((int) offset)) & 3) << 3;
        int output = ((~(255 << shift)) & intValue) | ((value & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << shift);
        putInt(target, (-4) & offset, output);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void putByteLittleEndian(java.lang.Object target, long offset, byte value) {
        int intValue = getInt(target, offset & (-4));
        int shift = (((int) offset) & 3) << 3;
        int output = ((~(255 << shift)) & intValue) | ((value & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << shift);
        putInt(target, (-4) & offset, output);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean getBooleanBigEndian(java.lang.Object target, long offset) {
        return getByteBigEndian(target, offset) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean getBooleanLittleEndian(java.lang.Object target, long offset) {
        return getByteLittleEndian(target, offset) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void putBooleanBigEndian(java.lang.Object obj, long j, boolean z) {
        putByteBigEndian(obj, j, z ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void putBooleanLittleEndian(java.lang.Object obj, long j, boolean z) {
        putByteLittleEndian(obj, j, z ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void logMissingMethod(java.lang.Throwable e) {
        java.util.logging.Logger.getLogger(com.google.protobuf.UnsafeUtil.class.getName()).log(java.util.logging.Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + e);
    }
}
