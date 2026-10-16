package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Internal {
    private static final int DEFAULT_BUFFER_SIZE = 4096;
    public static final byte[] EMPTY_BYTE_ARRAY;
    public static final java.nio.ByteBuffer EMPTY_BYTE_BUFFER;
    public static final com.google.crypto.tink.shaded.protobuf.CodedInputStream EMPTY_CODED_INPUT_STREAM;
    static final java.nio.charset.Charset UTF_8 = java.nio.charset.Charset.forName(com.ucar.vehiclesdk.datacenter.ByteUtil.DECODE_FORMAT);
    static final java.nio.charset.Charset ISO_8859_1 = java.nio.charset.Charset.forName("ISO-8859-1");

    public interface BooleanList extends com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<java.lang.Boolean> {
        void addBoolean(boolean element);

        boolean getBoolean(int index);

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList, com.google.crypto.tink.shaded.protobuf.Internal.BooleanList
        /* renamed from: mutableCopyWithCapacity, reason: merged with bridge method [inline-methods] */
        com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<java.lang.Boolean> mutableCopyWithCapacity2(int capacity);

        boolean setBoolean(int index, boolean element);
    }

    public interface DoubleList extends com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<java.lang.Double> {
        void addDouble(double element);

        double getDouble(int index);

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList, com.google.crypto.tink.shaded.protobuf.Internal.BooleanList
        /* renamed from: mutableCopyWithCapacity */
        com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<java.lang.Double> mutableCopyWithCapacity2(int capacity);

        double setDouble(int index, double element);
    }

    public interface EnumLite {
        int getNumber();
    }

    public interface EnumLiteMap<T extends com.google.crypto.tink.shaded.protobuf.Internal.EnumLite> {
        T findValueByNumber(int number);
    }

    public interface EnumVerifier {
        boolean isInRange(int number);
    }

    public interface FloatList extends com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<java.lang.Float> {
        void addFloat(float element);

        float getFloat(int index);

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList, com.google.crypto.tink.shaded.protobuf.Internal.BooleanList
        /* renamed from: mutableCopyWithCapacity */
        com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<java.lang.Float> mutableCopyWithCapacity2(int capacity);

        float setFloat(int index, float element);
    }

    public interface IntList extends com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<java.lang.Integer> {
        void addInt(int element);

        int getInt(int index);

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList, com.google.crypto.tink.shaded.protobuf.Internal.BooleanList
        /* renamed from: mutableCopyWithCapacity */
        com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<java.lang.Integer> mutableCopyWithCapacity2(int capacity);

        int setInt(int index, int element);
    }

    public interface LongList extends com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<java.lang.Long> {
        void addLong(long element);

        long getLong(int index);

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList, com.google.crypto.tink.shaded.protobuf.Internal.BooleanList
        /* renamed from: mutableCopyWithCapacity */
        com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<java.lang.Long> mutableCopyWithCapacity2(int capacity);

        long setLong(int index, long element);
    }

    public interface ProtobufList<E> extends java.util.List<E>, java.util.RandomAccess {
        boolean isModifiable();

        void makeImmutable();

        /* renamed from: mutableCopyWithCapacity */
        com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList<E> mutableCopyWithCapacity2(int capacity);
    }

    private Internal() {
    }

    static {
        byte[] bArr = new byte[0];
        EMPTY_BYTE_ARRAY = bArr;
        EMPTY_BYTE_BUFFER = java.nio.ByteBuffer.wrap(bArr);
        EMPTY_CODED_INPUT_STREAM = com.google.crypto.tink.shaded.protobuf.CodedInputStream.newInstance(bArr);
    }

    static <T> T checkNotNull(T obj) {
        if (obj == null) {
            throw new java.lang.NullPointerException();
        }
        return obj;
    }

    static <T> T checkNotNull(T obj, java.lang.String message) {
        if (obj == null) {
            throw new java.lang.NullPointerException(message);
        }
        return obj;
    }

    public static java.lang.String stringDefaultValue(java.lang.String bytes) {
        return new java.lang.String(bytes.getBytes(ISO_8859_1), UTF_8);
    }

    public static com.google.crypto.tink.shaded.protobuf.ByteString bytesDefaultValue(java.lang.String bytes) {
        return com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(bytes.getBytes(ISO_8859_1));
    }

    public static byte[] byteArrayDefaultValue(java.lang.String bytes) {
        return bytes.getBytes(ISO_8859_1);
    }

    public static java.nio.ByteBuffer byteBufferDefaultValue(java.lang.String bytes) {
        return java.nio.ByteBuffer.wrap(byteArrayDefaultValue(bytes));
    }

    public static java.nio.ByteBuffer copyByteBuffer(java.nio.ByteBuffer source) {
        java.nio.ByteBuffer temp = source.duplicate();
        temp.clear();
        java.nio.ByteBuffer result = java.nio.ByteBuffer.allocate(temp.capacity());
        result.put(temp);
        result.clear();
        return result;
    }

    public static boolean isValidUtf8(com.google.crypto.tink.shaded.protobuf.ByteString byteString) {
        return byteString.isValidUtf8();
    }

    public static boolean isValidUtf8(byte[] byteArray) {
        return com.google.crypto.tink.shaded.protobuf.Utf8.isValidUtf8(byteArray);
    }

    public static byte[] toByteArray(java.lang.String value) {
        return value.getBytes(UTF_8);
    }

    public static java.lang.String toStringUtf8(byte[] bytes) {
        return new java.lang.String(bytes, UTF_8);
    }

    public static int hashLong(long n) {
        return (int) ((n >>> 32) ^ n);
    }

    public static int hashBoolean(boolean b) {
        return b ? 1231 : 1237;
    }

    public static int hashEnum(com.google.crypto.tink.shaded.protobuf.Internal.EnumLite e) {
        return e.getNumber();
    }

    public static int hashEnumList(java.util.List<? extends com.google.crypto.tink.shaded.protobuf.Internal.EnumLite> list) {
        int hash = 1;
        for (com.google.crypto.tink.shaded.protobuf.Internal.EnumLite e : list) {
            hash = (hash * 31) + hashEnum(e);
        }
        return hash;
    }

    public static boolean equals(java.util.List<byte[]> a, java.util.List<byte[]> b) {
        if (a.size() != b.size()) {
            return false;
        }
        for (int i = 0; i < a.size(); i++) {
            if (!java.util.Arrays.equals(a.get(i), b.get(i))) {
                return false;
            }
        }
        return true;
    }

    public static int hashCode(java.util.List<byte[]> list) {
        int hash = 1;
        for (byte[] bytes : list) {
            hash = (hash * 31) + hashCode(bytes);
        }
        return hash;
    }

    public static int hashCode(byte[] bytes) {
        return hashCode(bytes, 0, bytes.length);
    }

    static int hashCode(byte[] bytes, int offset, int length) {
        int h = partialHash(length, bytes, offset, length);
        if (h == 0) {
            return 1;
        }
        return h;
    }

    static int partialHash(int h, byte[] bytes, int offset, int length) {
        for (int i = offset; i < offset + length; i++) {
            h = (h * 31) + bytes[i];
        }
        return h;
    }

    public static boolean equalsByteBuffer(java.nio.ByteBuffer a, java.nio.ByteBuffer b) {
        if (a.capacity() != b.capacity()) {
            return false;
        }
        return a.duplicate().clear().equals(b.duplicate().clear());
    }

    public static boolean equalsByteBuffer(java.util.List<java.nio.ByteBuffer> a, java.util.List<java.nio.ByteBuffer> b) {
        if (a.size() != b.size()) {
            return false;
        }
        for (int i = 0; i < a.size(); i++) {
            if (!equalsByteBuffer(a.get(i), b.get(i))) {
                return false;
            }
        }
        return true;
    }

    public static int hashCodeByteBuffer(java.util.List<java.nio.ByteBuffer> list) {
        int hash = 1;
        for (java.nio.ByteBuffer bytes : list) {
            hash = (hash * 31) + hashCodeByteBuffer(bytes);
        }
        return hash;
    }

    public static int hashCodeByteBuffer(java.nio.ByteBuffer bytes) {
        if (bytes.hasArray()) {
            int h = partialHash(bytes.capacity(), bytes.array(), bytes.arrayOffset(), bytes.capacity());
            if (h == 0) {
                return 1;
            }
            return h;
        }
        int h2 = bytes.capacity();
        int bufferSize = h2 <= 4096 ? bytes.capacity() : 4096;
        byte[] buffer = new byte[bufferSize];
        java.nio.ByteBuffer duplicated = bytes.duplicate();
        duplicated.clear();
        int h3 = bytes.capacity();
        while (duplicated.remaining() > 0) {
            int length = duplicated.remaining() <= bufferSize ? duplicated.remaining() : bufferSize;
            duplicated.get(buffer, 0, length);
            h3 = partialHash(h3, buffer, 0, length);
        }
        if (h3 == 0) {
            return 1;
        }
        return h3;
    }

    public static <T extends com.google.crypto.tink.shaded.protobuf.MessageLite> T getDefaultInstance(java.lang.Class<T> clazz) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        try {
            java.lang.reflect.Method method = clazz.getMethod("getDefaultInstance", new java.lang.Class[0]);
            return (T) method.invoke(method, new java.lang.Object[0]);
        } catch (java.lang.Exception e) {
            throw new java.lang.RuntimeException("Failed to get default instance for " + clazz, e);
        }
    }

    static java.lang.Object mergeMessage(java.lang.Object destination, java.lang.Object source) {
        return ((com.google.crypto.tink.shaded.protobuf.MessageLite) destination).toBuilder().mergeFrom((com.google.crypto.tink.shaded.protobuf.MessageLite) source).buildPartial();
    }

    public static class ListAdapter<F, T> extends java.util.AbstractList<T> {
        private final com.google.crypto.tink.shaded.protobuf.Internal.ListAdapter.Converter<F, T> converter;
        private final java.util.List<F> fromList;

        public interface Converter<F, T> {
            T convert(F from);
        }

        public ListAdapter(java.util.List<F> fromList, com.google.crypto.tink.shaded.protobuf.Internal.ListAdapter.Converter<F, T> converter) {
            this.fromList = fromList;
            this.converter = converter;
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int i) {
            return (T) this.converter.convert(this.fromList.get(i));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.fromList.size();
        }
    }

    public static class MapAdapter<K, V, RealValue> extends java.util.AbstractMap<K, V> {
        private final java.util.Map<K, RealValue> realMap;
        private final com.google.crypto.tink.shaded.protobuf.Internal.MapAdapter.Converter<RealValue, V> valueConverter;

        public interface Converter<A, B> {
            A doBackward(B object);

            B doForward(A object);
        }

        public static <T extends com.google.crypto.tink.shaded.protobuf.Internal.EnumLite> com.google.crypto.tink.shaded.protobuf.Internal.MapAdapter.Converter<java.lang.Integer, T> newEnumConverter(final com.google.crypto.tink.shaded.protobuf.Internal.EnumLiteMap<T> enumLiteMap, final T t) {
            return (com.google.crypto.tink.shaded.protobuf.Internal.MapAdapter.Converter<java.lang.Integer, T>) new com.google.crypto.tink.shaded.protobuf.Internal.MapAdapter.Converter<java.lang.Integer, T>() { // from class: com.google.crypto.tink.shaded.protobuf.Internal.MapAdapter.1
                /* JADX WARN: Incorrect return type in method signature: (Ljava/lang/Integer;)TT; */
                @Override // com.google.crypto.tink.shaded.protobuf.Internal.MapAdapter.Converter
                public com.google.crypto.tink.shaded.protobuf.Internal.EnumLite doForward(java.lang.Integer value) {
                    com.google.crypto.tink.shaded.protobuf.Internal.EnumLite enumLiteFindValueByNumber = enumLiteMap.findValueByNumber(value.intValue());
                    return enumLiteFindValueByNumber == null ? t : enumLiteFindValueByNumber;
                }

                /* JADX WARN: Incorrect types in method signature: (TT;)Ljava/lang/Integer; */
                @Override // com.google.crypto.tink.shaded.protobuf.Internal.MapAdapter.Converter
                public java.lang.Integer doBackward(com.google.crypto.tink.shaded.protobuf.Internal.EnumLite value) {
                    return java.lang.Integer.valueOf(value.getNumber());
                }
            };
        }

        public MapAdapter(java.util.Map<K, RealValue> realMap, com.google.crypto.tink.shaded.protobuf.Internal.MapAdapter.Converter<RealValue, V> valueConverter) {
            this.realMap = realMap;
            this.valueConverter = valueConverter;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(java.lang.Object key) {
            RealValue result = this.realMap.get(key);
            if (result == null) {
                return null;
            }
            return this.valueConverter.doForward(result);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V put(K k, V v) {
            java.lang.Object objPut = this.realMap.put(k, this.valueConverter.doBackward(v));
            if (objPut == null) {
                return null;
            }
            return (V) this.valueConverter.doForward(objPut);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public java.util.Set<java.util.Map.Entry<K, V>> entrySet() {
            return new com.google.crypto.tink.shaded.protobuf.Internal.MapAdapter.SetAdapter(this.realMap.entrySet());
        }

        private class SetAdapter extends java.util.AbstractSet<java.util.Map.Entry<K, V>> {
            private final java.util.Set<java.util.Map.Entry<K, RealValue>> realSet;

            public SetAdapter(java.util.Set<java.util.Map.Entry<K, RealValue>> realSet) {
                this.realSet = realSet;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public java.util.Iterator<java.util.Map.Entry<K, V>> iterator() {
                return new com.google.crypto.tink.shaded.protobuf.Internal.MapAdapter.IteratorAdapter(this.realSet.iterator());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.realSet.size();
            }
        }

        private class IteratorAdapter implements java.util.Iterator<java.util.Map.Entry<K, V>> {
            private final java.util.Iterator<java.util.Map.Entry<K, RealValue>> realIterator;

            public IteratorAdapter(java.util.Iterator<java.util.Map.Entry<K, RealValue>> realIterator) {
                this.realIterator = realIterator;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.realIterator.hasNext();
            }

            @Override // java.util.Iterator
            public java.util.Map.Entry<K, V> next() {
                return new com.google.crypto.tink.shaded.protobuf.Internal.MapAdapter.EntryAdapter(this.realIterator.next());
            }

            @Override // java.util.Iterator
            public void remove() {
                this.realIterator.remove();
            }
        }

        private class EntryAdapter implements java.util.Map.Entry<K, V> {
            private final java.util.Map.Entry<K, RealValue> realEntry;

            public EntryAdapter(java.util.Map.Entry<K, RealValue> realEntry) {
                this.realEntry = realEntry;
            }

            @Override // java.util.Map.Entry
            public K getKey() {
                return this.realEntry.getKey();
            }

            @Override // java.util.Map.Entry
            public V getValue() {
                return (V) com.google.crypto.tink.shaded.protobuf.Internal.MapAdapter.this.valueConverter.doForward(this.realEntry.getValue());
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Map.Entry
            public V setValue(V v) {
                java.lang.Object value = this.realEntry.setValue(com.google.crypto.tink.shaded.protobuf.Internal.MapAdapter.this.valueConverter.doBackward(v));
                if (value != null) {
                    return (V) com.google.crypto.tink.shaded.protobuf.Internal.MapAdapter.this.valueConverter.doForward(value);
                }
                return null;
            }

            @Override // java.util.Map.Entry
            public boolean equals(java.lang.Object o) {
                if (o == this) {
                    return true;
                }
                if (!(o instanceof java.util.Map.Entry)) {
                    return false;
                }
                java.util.Map.Entry<?, ?> other = (java.util.Map.Entry) o;
                return getKey().equals(other.getKey()) && getValue().equals(getValue());
            }

            @Override // java.util.Map.Entry
            public int hashCode() {
                return this.realEntry.hashCode();
            }
        }
    }
}
