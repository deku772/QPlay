package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class LazyStringArrayList extends com.google.crypto.tink.shaded.protobuf.AbstractProtobufList<java.lang.String> implements com.google.crypto.tink.shaded.protobuf.LazyStringList, java.util.RandomAccess {
    public static final com.google.crypto.tink.shaded.protobuf.LazyStringList EMPTY;
    private static final com.google.crypto.tink.shaded.protobuf.LazyStringArrayList EMPTY_LIST;
    private final java.util.List<java.lang.Object> list;

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(java.lang.Object e) {
        return super.add((com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) e);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(java.lang.Object o) {
        return super.equals(o);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList
    public /* bridge */ /* synthetic */ boolean isModifiable() {
        return super.isModifiable();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(java.lang.Object o) {
        return super.remove(o);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(java.util.Collection c) {
        return super.removeAll(c);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(java.util.Collection c) {
        return super.retainAll(c);
    }

    static {
        com.google.crypto.tink.shaded.protobuf.LazyStringArrayList lazyStringArrayList = new com.google.crypto.tink.shaded.protobuf.LazyStringArrayList();
        EMPTY_LIST = lazyStringArrayList;
        lazyStringArrayList.makeImmutable();
        EMPTY = lazyStringArrayList;
    }

    static com.google.crypto.tink.shaded.protobuf.LazyStringArrayList emptyList() {
        return EMPTY_LIST;
    }

    public LazyStringArrayList() {
        this(10);
    }

    public LazyStringArrayList(int initialCapacity) {
        this((java.util.ArrayList<java.lang.Object>) new java.util.ArrayList(initialCapacity));
    }

    public LazyStringArrayList(com.google.crypto.tink.shaded.protobuf.LazyStringList from) {
        this.list = new java.util.ArrayList(from.size());
        addAll(from);
    }

    public LazyStringArrayList(java.util.List<java.lang.String> from) {
        this((java.util.ArrayList<java.lang.Object>) new java.util.ArrayList(from));
    }

    private LazyStringArrayList(java.util.ArrayList<java.lang.Object> list) {
        this.list = list;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.ProtobufList, com.google.crypto.tink.shaded.protobuf.Internal.BooleanList
    /* renamed from: mutableCopyWithCapacity */
    public com.google.crypto.tink.shaded.protobuf.LazyStringArrayList mutableCopyWithCapacity2(int capacity) {
        if (capacity < size()) {
            throw new java.lang.IllegalArgumentException();
        }
        java.util.ArrayList<java.lang.Object> newList = new java.util.ArrayList<>(capacity);
        newList.addAll(this.list);
        return new com.google.crypto.tink.shaded.protobuf.LazyStringArrayList(newList);
    }

    @Override // java.util.AbstractList, java.util.List
    public java.lang.String get(int index) {
        java.lang.Object o = this.list.get(index);
        if (o instanceof java.lang.String) {
            return (java.lang.String) o;
        }
        if (o instanceof com.google.crypto.tink.shaded.protobuf.ByteString) {
            com.google.crypto.tink.shaded.protobuf.ByteString bs = (com.google.crypto.tink.shaded.protobuf.ByteString) o;
            java.lang.String s = bs.toStringUtf8();
            if (bs.isValidUtf8()) {
                this.list.set(index, s);
            }
            return s;
        }
        byte[] ba = (byte[]) o;
        java.lang.String s2 = com.google.crypto.tink.shaded.protobuf.Internal.toStringUtf8(ba);
        if (com.google.crypto.tink.shaded.protobuf.Internal.isValidUtf8(ba)) {
            this.list.set(index, s2);
        }
        return s2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.list.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public java.lang.String set(int index, java.lang.String s) {
        ensureIsMutable();
        java.lang.Object o = this.list.set(index, s);
        return asString(o);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public void add(int index, java.lang.String element) {
        ensureIsMutable();
        this.list.add(index, element);
        this.modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void add(int index, com.google.crypto.tink.shaded.protobuf.ByteString element) {
        ensureIsMutable();
        this.list.add(index, element);
        this.modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void add(int index, byte[] element) {
        ensureIsMutable();
        this.list.add(index, element);
        this.modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(java.util.Collection<? extends java.lang.String> c) {
        return addAll(size(), c);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public boolean addAll(int index, java.util.Collection<? extends java.lang.String> c) {
        ensureIsMutable();
        boolean ret = this.list.addAll(index, c instanceof com.google.crypto.tink.shaded.protobuf.LazyStringList ? ((com.google.crypto.tink.shaded.protobuf.LazyStringList) c).getUnderlyingElements() : c);
        this.modCount++;
        return ret;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    public boolean addAllByteString(java.util.Collection<? extends com.google.crypto.tink.shaded.protobuf.ByteString> values) {
        ensureIsMutable();
        boolean ret = this.list.addAll(values);
        this.modCount++;
        return ret;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    public boolean addAllByteArray(java.util.Collection<byte[]> c) {
        ensureIsMutable();
        boolean ret = this.list.addAll(c);
        this.modCount++;
        return ret;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public java.lang.String remove(int index) {
        ensureIsMutable();
        java.lang.Object o = this.list.remove(index);
        this.modCount++;
        return asString(o);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        ensureIsMutable();
        this.list.clear();
        this.modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    public void add(com.google.crypto.tink.shaded.protobuf.ByteString element) {
        ensureIsMutable();
        this.list.add(element);
        this.modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    public void add(byte[] element) {
        ensureIsMutable();
        this.list.add(element);
        this.modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    public java.lang.Object getRaw(int index) {
        return this.list.get(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    public com.google.crypto.tink.shaded.protobuf.ByteString getByteString(int index) {
        java.lang.Object o = this.list.get(index);
        com.google.crypto.tink.shaded.protobuf.ByteString b = asByteString(o);
        if (b != o) {
            this.list.set(index, b);
        }
        return b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    public byte[] getByteArray(int index) {
        java.lang.Object o = this.list.get(index);
        byte[] bArrAsByteArray = asByteArray(o);
        if (bArrAsByteArray != o) {
            this.list.set(index, bArrAsByteArray);
        }
        return bArrAsByteArray;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    public void set(int index, com.google.crypto.tink.shaded.protobuf.ByteString s) {
        setAndReturn(index, s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public java.lang.Object setAndReturn(int index, com.google.crypto.tink.shaded.protobuf.ByteString s) {
        ensureIsMutable();
        return this.list.set(index, s);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    public void set(int index, byte[] s) {
        setAndReturn(index, s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public java.lang.Object setAndReturn(int index, byte[] s) {
        ensureIsMutable();
        return this.list.set(index, s);
    }

    private static java.lang.String asString(java.lang.Object o) {
        if (o instanceof java.lang.String) {
            return (java.lang.String) o;
        }
        if (o instanceof com.google.crypto.tink.shaded.protobuf.ByteString) {
            return ((com.google.crypto.tink.shaded.protobuf.ByteString) o).toStringUtf8();
        }
        return com.google.crypto.tink.shaded.protobuf.Internal.toStringUtf8((byte[]) o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.crypto.tink.shaded.protobuf.ByteString asByteString(java.lang.Object o) {
        if (o instanceof com.google.crypto.tink.shaded.protobuf.ByteString) {
            return (com.google.crypto.tink.shaded.protobuf.ByteString) o;
        }
        if (o instanceof java.lang.String) {
            return com.google.crypto.tink.shaded.protobuf.ByteString.copyFromUtf8((java.lang.String) o);
        }
        return com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom((byte[]) o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] asByteArray(java.lang.Object o) {
        if (o instanceof byte[]) {
            return (byte[]) o;
        }
        if (o instanceof java.lang.String) {
            return com.google.crypto.tink.shaded.protobuf.Internal.toByteArray((java.lang.String) o);
        }
        return ((com.google.crypto.tink.shaded.protobuf.ByteString) o).toByteArray();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    public java.util.List<?> getUnderlyingElements() {
        return java.util.Collections.unmodifiableList(this.list);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    public void mergeFrom(com.google.crypto.tink.shaded.protobuf.LazyStringList other) {
        ensureIsMutable();
        for (java.lang.Object o : other.getUnderlyingElements()) {
            if (o instanceof byte[]) {
                byte[] b = (byte[]) o;
                this.list.add(java.util.Arrays.copyOf(b, b.length));
            } else {
                this.list.add(o);
            }
        }
    }

    private static class ByteArrayListView extends java.util.AbstractList<byte[]> implements java.util.RandomAccess {
        private final com.google.crypto.tink.shaded.protobuf.LazyStringArrayList list;

        ByteArrayListView(com.google.crypto.tink.shaded.protobuf.LazyStringArrayList list) {
            this.list = list;
        }

        @Override // java.util.AbstractList, java.util.List
        public byte[] get(int index) {
            return this.list.getByteArray(index);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.list.size();
        }

        @Override // java.util.AbstractList, java.util.List
        public byte[] set(int index, byte[] s) {
            java.lang.Object o = this.list.setAndReturn(index, s);
            this.modCount++;
            return com.google.crypto.tink.shaded.protobuf.LazyStringArrayList.asByteArray(o);
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int index, byte[] s) {
            this.list.add(index, s);
            this.modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        public byte[] remove(int index) {
            java.lang.Object o = this.list.remove(index);
            this.modCount++;
            return com.google.crypto.tink.shaded.protobuf.LazyStringArrayList.asByteArray(o);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    public java.util.List<byte[]> asByteArrayList() {
        return new com.google.crypto.tink.shaded.protobuf.LazyStringArrayList.ByteArrayListView(this);
    }

    private static class ByteStringListView extends java.util.AbstractList<com.google.crypto.tink.shaded.protobuf.ByteString> implements java.util.RandomAccess {
        private final com.google.crypto.tink.shaded.protobuf.LazyStringArrayList list;

        ByteStringListView(com.google.crypto.tink.shaded.protobuf.LazyStringArrayList list) {
            this.list = list;
        }

        @Override // java.util.AbstractList, java.util.List
        public com.google.crypto.tink.shaded.protobuf.ByteString get(int index) {
            return this.list.getByteString(index);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.list.size();
        }

        @Override // java.util.AbstractList, java.util.List
        public com.google.crypto.tink.shaded.protobuf.ByteString set(int index, com.google.crypto.tink.shaded.protobuf.ByteString s) {
            java.lang.Object o = this.list.setAndReturn(index, s);
            this.modCount++;
            return com.google.crypto.tink.shaded.protobuf.LazyStringArrayList.asByteString(o);
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int index, com.google.crypto.tink.shaded.protobuf.ByteString s) {
            this.list.add(index, s);
            this.modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        public com.google.crypto.tink.shaded.protobuf.ByteString remove(int index) {
            java.lang.Object o = this.list.remove(index);
            this.modCount++;
            return com.google.crypto.tink.shaded.protobuf.LazyStringArrayList.asByteString(o);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ProtocolStringList
    public java.util.List<com.google.crypto.tink.shaded.protobuf.ByteString> asByteStringList() {
        return new com.google.crypto.tink.shaded.protobuf.LazyStringArrayList.ByteStringListView(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    public com.google.crypto.tink.shaded.protobuf.LazyStringList getUnmodifiableView() {
        if (isModifiable()) {
            return new com.google.crypto.tink.shaded.protobuf.UnmodifiableLazyStringList(this);
        }
        return this;
    }
}
