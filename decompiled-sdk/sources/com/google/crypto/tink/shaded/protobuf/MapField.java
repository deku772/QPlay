package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class MapField<K, V> implements com.google.crypto.tink.shaded.protobuf.MutabilityOracle {
    private final com.google.crypto.tink.shaded.protobuf.MapField.Converter<K, V> converter;
    private volatile boolean isMutable;
    private java.util.List<com.google.crypto.tink.shaded.protobuf.Message> listData;
    private com.google.crypto.tink.shaded.protobuf.MapField.MutatabilityAwareMap<K, V> mapData;
    private volatile com.google.crypto.tink.shaded.protobuf.MapField.StorageMode mode;

    private interface Converter<K, V> {
        com.google.crypto.tink.shaded.protobuf.Message convertKeyAndValueToMessage(K key, V value);

        void convertMessageToKeyAndValue(com.google.crypto.tink.shaded.protobuf.Message message, java.util.Map<K, V> map);

        com.google.crypto.tink.shaded.protobuf.Message getMessageDefaultInstance();
    }

    private enum StorageMode {
        MAP,
        LIST,
        BOTH
    }

    private static class ImmutableMessageConverter<K, V> implements com.google.crypto.tink.shaded.protobuf.MapField.Converter<K, V> {
        private final com.google.crypto.tink.shaded.protobuf.MapEntry<K, V> defaultEntry;

        public ImmutableMessageConverter(com.google.crypto.tink.shaded.protobuf.MapEntry<K, V> defaultEntry) {
            this.defaultEntry = defaultEntry;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MapField.Converter
        public com.google.crypto.tink.shaded.protobuf.Message convertKeyAndValueToMessage(K key, V value) {
            return this.defaultEntry.newBuilderForType().setKey(key).setValue(value).buildPartial();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MapField.Converter
        public void convertMessageToKeyAndValue(com.google.crypto.tink.shaded.protobuf.Message message, java.util.Map<K, V> map) {
            com.google.crypto.tink.shaded.protobuf.MapEntry<K, V> entry = (com.google.crypto.tink.shaded.protobuf.MapEntry) message;
            map.put(entry.getKey(), entry.getValue());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MapField.Converter
        public com.google.crypto.tink.shaded.protobuf.Message getMessageDefaultInstance() {
            return this.defaultEntry;
        }
    }

    private MapField(com.google.crypto.tink.shaded.protobuf.MapField.Converter<K, V> converter, com.google.crypto.tink.shaded.protobuf.MapField.StorageMode mode, java.util.Map<K, V> mapData) {
        this.converter = converter;
        this.isMutable = true;
        this.mode = mode;
        this.mapData = new com.google.crypto.tink.shaded.protobuf.MapField.MutatabilityAwareMap<>(this, mapData);
        this.listData = null;
    }

    private MapField(com.google.crypto.tink.shaded.protobuf.MapEntry<K, V> defaultEntry, com.google.crypto.tink.shaded.protobuf.MapField.StorageMode mode, java.util.Map<K, V> mapData) {
        this(new com.google.crypto.tink.shaded.protobuf.MapField.ImmutableMessageConverter(defaultEntry), mode, mapData);
    }

    public static <K, V> com.google.crypto.tink.shaded.protobuf.MapField<K, V> emptyMapField(com.google.crypto.tink.shaded.protobuf.MapEntry<K, V> defaultEntry) {
        return new com.google.crypto.tink.shaded.protobuf.MapField<>(defaultEntry, com.google.crypto.tink.shaded.protobuf.MapField.StorageMode.MAP, java.util.Collections.emptyMap());
    }

    public static <K, V> com.google.crypto.tink.shaded.protobuf.MapField<K, V> newMapField(com.google.crypto.tink.shaded.protobuf.MapEntry<K, V> defaultEntry) {
        return new com.google.crypto.tink.shaded.protobuf.MapField<>(defaultEntry, com.google.crypto.tink.shaded.protobuf.MapField.StorageMode.MAP, new java.util.LinkedHashMap());
    }

    private com.google.crypto.tink.shaded.protobuf.Message convertKeyAndValueToMessage(K key, V value) {
        return this.converter.convertKeyAndValueToMessage(key, value);
    }

    private void convertMessageToKeyAndValue(com.google.crypto.tink.shaded.protobuf.Message message, java.util.Map<K, V> map) {
        this.converter.convertMessageToKeyAndValue(message, map);
    }

    private java.util.List<com.google.crypto.tink.shaded.protobuf.Message> convertMapToList(com.google.crypto.tink.shaded.protobuf.MapField.MutatabilityAwareMap<K, V> mapData) {
        java.util.List<com.google.crypto.tink.shaded.protobuf.Message> listData = new java.util.ArrayList<>();
        for (java.util.Map.Entry<K, V> entry : mapData.entrySet()) {
            listData.add(convertKeyAndValueToMessage(entry.getKey(), entry.getValue()));
        }
        return listData;
    }

    private com.google.crypto.tink.shaded.protobuf.MapField.MutatabilityAwareMap<K, V> convertListToMap(java.util.List<com.google.crypto.tink.shaded.protobuf.Message> listData) {
        java.util.Map<K, V> mapData = new java.util.LinkedHashMap<>();
        for (com.google.crypto.tink.shaded.protobuf.Message item : listData) {
            convertMessageToKeyAndValue(item, mapData);
        }
        return new com.google.crypto.tink.shaded.protobuf.MapField.MutatabilityAwareMap<>(this, mapData);
    }

    public java.util.Map<K, V> getMap() {
        if (this.mode == com.google.crypto.tink.shaded.protobuf.MapField.StorageMode.LIST) {
            synchronized (this) {
                if (this.mode == com.google.crypto.tink.shaded.protobuf.MapField.StorageMode.LIST) {
                    this.mapData = convertListToMap(this.listData);
                    this.mode = com.google.crypto.tink.shaded.protobuf.MapField.StorageMode.BOTH;
                }
            }
        }
        return java.util.Collections.unmodifiableMap(this.mapData);
    }

    public java.util.Map<K, V> getMutableMap() {
        if (this.mode != com.google.crypto.tink.shaded.protobuf.MapField.StorageMode.MAP) {
            if (this.mode == com.google.crypto.tink.shaded.protobuf.MapField.StorageMode.LIST) {
                this.mapData = convertListToMap(this.listData);
            }
            this.listData = null;
            this.mode = com.google.crypto.tink.shaded.protobuf.MapField.StorageMode.MAP;
        }
        return this.mapData;
    }

    public void mergeFrom(com.google.crypto.tink.shaded.protobuf.MapField<K, V> other) {
        getMutableMap().putAll(com.google.crypto.tink.shaded.protobuf.MapFieldLite.copy((java.util.Map) other.getMap()));
    }

    public void clear() {
        this.mapData = new com.google.crypto.tink.shaded.protobuf.MapField.MutatabilityAwareMap<>(this, new java.util.LinkedHashMap());
        this.mode = com.google.crypto.tink.shaded.protobuf.MapField.StorageMode.MAP;
    }

    public boolean equals(java.lang.Object object) {
        if (!(object instanceof com.google.crypto.tink.shaded.protobuf.MapField)) {
            return false;
        }
        com.google.crypto.tink.shaded.protobuf.MapField<K, V> other = (com.google.crypto.tink.shaded.protobuf.MapField) object;
        return com.google.crypto.tink.shaded.protobuf.MapFieldLite.equals((java.util.Map) getMap(), (java.util.Map) other.getMap());
    }

    public int hashCode() {
        return com.google.crypto.tink.shaded.protobuf.MapFieldLite.calculateHashCodeForMap(getMap());
    }

    public com.google.crypto.tink.shaded.protobuf.MapField<K, V> copy() {
        return new com.google.crypto.tink.shaded.protobuf.MapField<>(this.converter, com.google.crypto.tink.shaded.protobuf.MapField.StorageMode.MAP, com.google.crypto.tink.shaded.protobuf.MapFieldLite.copy((java.util.Map) getMap()));
    }

    java.util.List<com.google.crypto.tink.shaded.protobuf.Message> getList() {
        if (this.mode == com.google.crypto.tink.shaded.protobuf.MapField.StorageMode.MAP) {
            synchronized (this) {
                if (this.mode == com.google.crypto.tink.shaded.protobuf.MapField.StorageMode.MAP) {
                    this.listData = convertMapToList(this.mapData);
                    this.mode = com.google.crypto.tink.shaded.protobuf.MapField.StorageMode.BOTH;
                }
            }
        }
        return java.util.Collections.unmodifiableList(this.listData);
    }

    java.util.List<com.google.crypto.tink.shaded.protobuf.Message> getMutableList() {
        if (this.mode != com.google.crypto.tink.shaded.protobuf.MapField.StorageMode.LIST) {
            if (this.mode == com.google.crypto.tink.shaded.protobuf.MapField.StorageMode.MAP) {
                this.listData = convertMapToList(this.mapData);
            }
            this.mapData = null;
            this.mode = com.google.crypto.tink.shaded.protobuf.MapField.StorageMode.LIST;
        }
        return this.listData;
    }

    com.google.crypto.tink.shaded.protobuf.Message getMapEntryMessageDefaultInstance() {
        return this.converter.getMessageDefaultInstance();
    }

    public void makeImmutable() {
        this.isMutable = false;
    }

    public boolean isMutable() {
        return this.isMutable;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MutabilityOracle
    public void ensureMutable() {
        if (!isMutable()) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    private static class MutatabilityAwareMap<K, V> implements java.util.Map<K, V> {
        private final java.util.Map<K, V> delegate;
        private final com.google.crypto.tink.shaded.protobuf.MutabilityOracle mutabilityOracle;

        MutatabilityAwareMap(com.google.crypto.tink.shaded.protobuf.MutabilityOracle mutabilityOracle, java.util.Map<K, V> delegate) {
            this.mutabilityOracle = mutabilityOracle;
            this.delegate = delegate;
        }

        @Override // java.util.Map
        public int size() {
            return this.delegate.size();
        }

        @Override // java.util.Map
        public boolean isEmpty() {
            return this.delegate.isEmpty();
        }

        @Override // java.util.Map
        public boolean containsKey(java.lang.Object key) {
            return this.delegate.containsKey(key);
        }

        @Override // java.util.Map
        public boolean containsValue(java.lang.Object value) {
            return this.delegate.containsValue(value);
        }

        @Override // java.util.Map
        public V get(java.lang.Object key) {
            return this.delegate.get(key);
        }

        @Override // java.util.Map
        public V put(K key, V value) {
            this.mutabilityOracle.ensureMutable();
            com.google.crypto.tink.shaded.protobuf.Internal.checkNotNull(key);
            com.google.crypto.tink.shaded.protobuf.Internal.checkNotNull(value);
            return this.delegate.put(key, value);
        }

        @Override // java.util.Map
        public V remove(java.lang.Object key) {
            this.mutabilityOracle.ensureMutable();
            return this.delegate.remove(key);
        }

        @Override // java.util.Map
        public void putAll(java.util.Map<? extends K, ? extends V> m) {
            this.mutabilityOracle.ensureMutable();
            for (K key : m.keySet()) {
                com.google.crypto.tink.shaded.protobuf.Internal.checkNotNull(key);
                com.google.crypto.tink.shaded.protobuf.Internal.checkNotNull(m.get(key));
            }
            this.delegate.putAll(m);
        }

        @Override // java.util.Map
        public void clear() {
            this.mutabilityOracle.ensureMutable();
            this.delegate.clear();
        }

        @Override // java.util.Map
        public java.util.Set<K> keySet() {
            return new com.google.crypto.tink.shaded.protobuf.MapField.MutatabilityAwareMap.MutatabilityAwareSet(this.mutabilityOracle, this.delegate.keySet());
        }

        @Override // java.util.Map
        public java.util.Collection<V> values() {
            return new com.google.crypto.tink.shaded.protobuf.MapField.MutatabilityAwareMap.MutatabilityAwareCollection(this.mutabilityOracle, this.delegate.values());
        }

        @Override // java.util.Map
        public java.util.Set<java.util.Map.Entry<K, V>> entrySet() {
            return new com.google.crypto.tink.shaded.protobuf.MapField.MutatabilityAwareMap.MutatabilityAwareSet(this.mutabilityOracle, this.delegate.entrySet());
        }

        @Override // java.util.Map
        public boolean equals(java.lang.Object o) {
            return this.delegate.equals(o);
        }

        @Override // java.util.Map
        public int hashCode() {
            return this.delegate.hashCode();
        }

        public java.lang.String toString() {
            return this.delegate.toString();
        }

        private static class MutatabilityAwareCollection<E> implements java.util.Collection<E> {
            private final java.util.Collection<E> delegate;
            private final com.google.crypto.tink.shaded.protobuf.MutabilityOracle mutabilityOracle;

            MutatabilityAwareCollection(com.google.crypto.tink.shaded.protobuf.MutabilityOracle mutabilityOracle, java.util.Collection<E> delegate) {
                this.mutabilityOracle = mutabilityOracle;
                this.delegate = delegate;
            }

            @Override // java.util.Collection
            public int size() {
                return this.delegate.size();
            }

            @Override // java.util.Collection
            public boolean isEmpty() {
                return this.delegate.isEmpty();
            }

            @Override // java.util.Collection
            public boolean contains(java.lang.Object o) {
                return this.delegate.contains(o);
            }

            @Override // java.util.Collection, java.lang.Iterable
            public java.util.Iterator<E> iterator() {
                return new com.google.crypto.tink.shaded.protobuf.MapField.MutatabilityAwareMap.MutatabilityAwareIterator(this.mutabilityOracle, this.delegate.iterator());
            }

            @Override // java.util.Collection
            public java.lang.Object[] toArray() {
                return this.delegate.toArray();
            }

            @Override // java.util.Collection
            public <T> T[] toArray(T[] tArr) {
                return (T[]) this.delegate.toArray(tArr);
            }

            @Override // java.util.Collection
            public boolean add(E e) {
                throw new java.lang.UnsupportedOperationException();
            }

            @Override // java.util.Collection
            public boolean remove(java.lang.Object o) {
                this.mutabilityOracle.ensureMutable();
                return this.delegate.remove(o);
            }

            @Override // java.util.Collection
            public boolean containsAll(java.util.Collection<?> c) {
                return this.delegate.containsAll(c);
            }

            @Override // java.util.Collection
            public boolean addAll(java.util.Collection<? extends E> c) {
                throw new java.lang.UnsupportedOperationException();
            }

            @Override // java.util.Collection
            public boolean removeAll(java.util.Collection<?> c) {
                this.mutabilityOracle.ensureMutable();
                return this.delegate.removeAll(c);
            }

            @Override // java.util.Collection
            public boolean retainAll(java.util.Collection<?> c) {
                this.mutabilityOracle.ensureMutable();
                return this.delegate.retainAll(c);
            }

            @Override // java.util.Collection
            public void clear() {
                this.mutabilityOracle.ensureMutable();
                this.delegate.clear();
            }

            @Override // java.util.Collection
            public boolean equals(java.lang.Object o) {
                return this.delegate.equals(o);
            }

            @Override // java.util.Collection
            public int hashCode() {
                return this.delegate.hashCode();
            }

            public java.lang.String toString() {
                return this.delegate.toString();
            }
        }

        private static class MutatabilityAwareSet<E> implements java.util.Set<E> {
            private final java.util.Set<E> delegate;
            private final com.google.crypto.tink.shaded.protobuf.MutabilityOracle mutabilityOracle;

            MutatabilityAwareSet(com.google.crypto.tink.shaded.protobuf.MutabilityOracle mutabilityOracle, java.util.Set<E> delegate) {
                this.mutabilityOracle = mutabilityOracle;
                this.delegate = delegate;
            }

            @Override // java.util.Set, java.util.Collection
            public int size() {
                return this.delegate.size();
            }

            @Override // java.util.Set, java.util.Collection
            public boolean isEmpty() {
                return this.delegate.isEmpty();
            }

            @Override // java.util.Set, java.util.Collection
            public boolean contains(java.lang.Object o) {
                return this.delegate.contains(o);
            }

            @Override // java.util.Set, java.util.Collection, java.lang.Iterable
            public java.util.Iterator<E> iterator() {
                return new com.google.crypto.tink.shaded.protobuf.MapField.MutatabilityAwareMap.MutatabilityAwareIterator(this.mutabilityOracle, this.delegate.iterator());
            }

            @Override // java.util.Set, java.util.Collection
            public java.lang.Object[] toArray() {
                return this.delegate.toArray();
            }

            @Override // java.util.Set, java.util.Collection
            public <T> T[] toArray(T[] tArr) {
                return (T[]) this.delegate.toArray(tArr);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean add(E e) {
                this.mutabilityOracle.ensureMutable();
                return this.delegate.add(e);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean remove(java.lang.Object o) {
                this.mutabilityOracle.ensureMutable();
                return this.delegate.remove(o);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean containsAll(java.util.Collection<?> c) {
                return this.delegate.containsAll(c);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean addAll(java.util.Collection<? extends E> c) {
                this.mutabilityOracle.ensureMutable();
                return this.delegate.addAll(c);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean retainAll(java.util.Collection<?> c) {
                this.mutabilityOracle.ensureMutable();
                return this.delegate.retainAll(c);
            }

            @Override // java.util.Set, java.util.Collection
            public boolean removeAll(java.util.Collection<?> c) {
                this.mutabilityOracle.ensureMutable();
                return this.delegate.removeAll(c);
            }

            @Override // java.util.Set, java.util.Collection
            public void clear() {
                this.mutabilityOracle.ensureMutable();
                this.delegate.clear();
            }

            @Override // java.util.Set, java.util.Collection
            public boolean equals(java.lang.Object o) {
                return this.delegate.equals(o);
            }

            @Override // java.util.Set, java.util.Collection
            public int hashCode() {
                return this.delegate.hashCode();
            }

            public java.lang.String toString() {
                return this.delegate.toString();
            }
        }

        private static class MutatabilityAwareIterator<E> implements java.util.Iterator<E> {
            private final java.util.Iterator<E> delegate;
            private final com.google.crypto.tink.shaded.protobuf.MutabilityOracle mutabilityOracle;

            MutatabilityAwareIterator(com.google.crypto.tink.shaded.protobuf.MutabilityOracle mutabilityOracle, java.util.Iterator<E> delegate) {
                this.mutabilityOracle = mutabilityOracle;
                this.delegate = delegate;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.delegate.hasNext();
            }

            @Override // java.util.Iterator
            public E next() {
                return this.delegate.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.mutabilityOracle.ensureMutable();
                this.delegate.remove();
            }

            public boolean equals(java.lang.Object obj) {
                return this.delegate.equals(obj);
            }

            public int hashCode() {
                return this.delegate.hashCode();
            }

            public java.lang.String toString() {
                return this.delegate.toString();
            }
        }
    }
}
