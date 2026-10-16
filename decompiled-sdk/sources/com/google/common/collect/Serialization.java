package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class Serialization {
    private Serialization() {
    }

    static int readCount(java.io.ObjectInputStream stream) throws java.io.IOException {
        return stream.readInt();
    }

    static <K, V> void writeMap(java.util.Map<K, V> map, java.io.ObjectOutputStream stream) throws java.io.IOException {
        stream.writeInt(map.size());
        for (java.util.Map.Entry<K, V> entry : map.entrySet()) {
            stream.writeObject(entry.getKey());
            stream.writeObject(entry.getValue());
        }
    }

    static <K, V> void populateMap(java.util.Map<K, V> map, java.io.ObjectInputStream stream) throws java.io.IOException, java.lang.ClassNotFoundException {
        int size = stream.readInt();
        populateMap(map, stream, size);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <K, V> void populateMap(java.util.Map<K, V> map, java.io.ObjectInputStream stream, int size) throws java.io.IOException, java.lang.ClassNotFoundException {
        for (int i = 0; i < size; i++) {
            map.put(stream.readObject(), stream.readObject());
        }
    }

    static <E> void writeMultiset(com.google.common.collect.Multiset<E> multiset, java.io.ObjectOutputStream stream) throws java.io.IOException {
        int entryCount = multiset.entrySet().size();
        stream.writeInt(entryCount);
        for (com.google.common.collect.Multiset.Entry<E> entry : multiset.entrySet()) {
            stream.writeObject(entry.getElement());
            stream.writeInt(entry.getCount());
        }
    }

    static <E> void populateMultiset(com.google.common.collect.Multiset<E> multiset, java.io.ObjectInputStream stream) throws java.io.IOException, java.lang.ClassNotFoundException {
        int distinctElements = stream.readInt();
        populateMultiset(multiset, stream, distinctElements);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <E> void populateMultiset(com.google.common.collect.Multiset<E> multiset, java.io.ObjectInputStream stream, int distinctElements) throws java.lang.ClassNotFoundException, java.io.IOException {
        for (int i = 0; i < distinctElements; i++) {
            java.lang.Object object = stream.readObject();
            int count = stream.readInt();
            multiset.add(object, count);
        }
    }

    static <K, V> void writeMultimap(com.google.common.collect.Multimap<K, V> multimap, java.io.ObjectOutputStream stream) throws java.io.IOException {
        stream.writeInt(multimap.asMap().size());
        for (java.util.Map.Entry<K, java.util.Collection<V>> entry : multimap.asMap().entrySet()) {
            stream.writeObject(entry.getKey());
            stream.writeInt(entry.getValue().size());
            for (V value : entry.getValue()) {
                stream.writeObject(value);
            }
        }
    }

    static <K, V> void populateMultimap(com.google.common.collect.Multimap<K, V> multimap, java.io.ObjectInputStream stream) throws java.io.IOException, java.lang.ClassNotFoundException {
        int distinctKeys = stream.readInt();
        populateMultimap(multimap, stream, distinctKeys);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <K, V> void populateMultimap(com.google.common.collect.Multimap<K, V> multimap, java.io.ObjectInputStream stream, int distinctKeys) throws java.io.IOException, java.lang.ClassNotFoundException {
        for (int i = 0; i < distinctKeys; i++) {
            java.util.Collection collection = multimap.get(stream.readObject());
            int valueCount = stream.readInt();
            for (int j = 0; j < valueCount; j++) {
                collection.add(stream.readObject());
            }
        }
    }

    static <T> com.google.common.collect.Serialization.FieldSetter<T> getFieldSetter(java.lang.Class<T> clazz, java.lang.String fieldName) throws java.lang.NoSuchFieldException {
        try {
            java.lang.reflect.Field field = clazz.getDeclaredField(fieldName);
            return new com.google.common.collect.Serialization.FieldSetter<>(field);
        } catch (java.lang.NoSuchFieldException e) {
            throw new java.lang.AssertionError(e);
        }
    }

    static final class FieldSetter<T> {
        private final java.lang.reflect.Field field;

        private FieldSetter(java.lang.reflect.Field field) {
            this.field = field;
            field.setAccessible(true);
        }

        void set(T instance, java.lang.Object value) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
            try {
                this.field.set(instance, value);
            } catch (java.lang.IllegalAccessException impossible) {
                throw new java.lang.AssertionError(impossible);
            }
        }

        void set(T instance, int value) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
            try {
                this.field.set(instance, java.lang.Integer.valueOf(value));
            } catch (java.lang.IllegalAccessException impossible) {
                throw new java.lang.AssertionError(impossible);
            }
        }
    }
}
