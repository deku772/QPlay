package com.google.gson.internal.bind;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class MapTypeAdapterFactory implements com.google.gson.TypeAdapterFactory {
    final boolean complexMapKeySerialization;
    private final com.google.gson.internal.ConstructorConstructor constructorConstructor;

    public MapTypeAdapterFactory(com.google.gson.internal.ConstructorConstructor constructorConstructor, boolean complexMapKeySerialization) {
        this.constructorConstructor = constructorConstructor;
        this.complexMapKeySerialization = complexMapKeySerialization;
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> com.google.gson.TypeAdapter<T> create(com.google.gson.Gson gson, com.google.gson.reflect.TypeToken<T> typeToken) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        java.lang.reflect.Type type = typeToken.getType();
        java.lang.Class<? super T> rawType = typeToken.getRawType();
        if (!java.util.Map.class.isAssignableFrom(rawType)) {
            return null;
        }
        java.lang.Class<?> rawTypeOfSrc = com.google.gson.internal.C$Gson$Types.getRawType(type);
        java.lang.reflect.Type[] keyAndValueTypes = com.google.gson.internal.C$Gson$Types.getMapKeyAndValueTypes(type, rawTypeOfSrc);
        com.google.gson.TypeAdapter<?> keyAdapter = getKeyAdapter(gson, keyAndValueTypes[0]);
        com.google.gson.TypeAdapter<T> adapter = gson.getAdapter(com.google.gson.reflect.TypeToken.get(keyAndValueTypes[1]));
        com.google.gson.internal.ObjectConstructor<T> constructor = this.constructorConstructor.get(typeToken);
        com.google.gson.TypeAdapter<T> result = new com.google.gson.internal.bind.MapTypeAdapterFactory.Adapter<>(gson, keyAndValueTypes[0], keyAdapter, keyAndValueTypes[1], adapter, constructor);
        return result;
    }

    private com.google.gson.TypeAdapter<?> getKeyAdapter(com.google.gson.Gson context, java.lang.reflect.Type keyType) {
        if (keyType == java.lang.Boolean.TYPE || keyType == java.lang.Boolean.class) {
            return com.google.gson.internal.bind.TypeAdapters.BOOLEAN_AS_STRING;
        }
        return context.getAdapter(com.google.gson.reflect.TypeToken.get(keyType));
    }

    private final class Adapter<K, V> extends com.google.gson.TypeAdapter<java.util.Map<K, V>> {
        private final com.google.gson.internal.ObjectConstructor<? extends java.util.Map<K, V>> constructor;
        private final com.google.gson.TypeAdapter<K> keyTypeAdapter;
        private final com.google.gson.TypeAdapter<V> valueTypeAdapter;

        public Adapter(com.google.gson.Gson context, java.lang.reflect.Type keyType, com.google.gson.TypeAdapter<K> keyTypeAdapter, java.lang.reflect.Type valueType, com.google.gson.TypeAdapter<V> valueTypeAdapter, com.google.gson.internal.ObjectConstructor<? extends java.util.Map<K, V>> constructor) {
            this.keyTypeAdapter = new com.google.gson.internal.bind.TypeAdapterRuntimeTypeWrapper(context, keyTypeAdapter, keyType);
            this.valueTypeAdapter = new com.google.gson.internal.bind.TypeAdapterRuntimeTypeWrapper(context, valueTypeAdapter, valueType);
            this.constructor = constructor;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public java.util.Map<K, V> read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
            com.google.gson.stream.JsonToken peek = in.peek();
            if (peek == com.google.gson.stream.JsonToken.NULL) {
                in.nextNull();
                return null;
            }
            java.util.Map<K, V> map = this.constructor.construct();
            if (peek == com.google.gson.stream.JsonToken.BEGIN_ARRAY) {
                in.beginArray();
                while (in.hasNext()) {
                    in.beginArray();
                    K key = this.keyTypeAdapter.read2(in);
                    V value = this.valueTypeAdapter.read2(in);
                    V replaced = map.put(key, value);
                    if (replaced != null) {
                        throw new com.google.gson.JsonSyntaxException("duplicate key: " + key);
                    }
                    in.endArray();
                }
                in.endArray();
            } else {
                in.beginObject();
                while (in.hasNext()) {
                    com.google.gson.internal.JsonReaderInternalAccess.INSTANCE.promoteNameToValue(in);
                    K key2 = this.keyTypeAdapter.read2(in);
                    V value2 = this.valueTypeAdapter.read2(in);
                    V replaced2 = map.put(key2, value2);
                    if (replaced2 != null) {
                        throw new com.google.gson.JsonSyntaxException("duplicate key: " + key2);
                    }
                }
                in.endObject();
            }
            return map;
        }

        @Override // com.google.gson.TypeAdapter
        public void write(com.google.gson.stream.JsonWriter jsonWriter, java.util.Map<K, V> map) throws java.io.IOException {
            if (map == null) {
                jsonWriter.nullValue();
                return;
            }
            if (!com.google.gson.internal.bind.MapTypeAdapterFactory.this.complexMapKeySerialization) {
                jsonWriter.beginObject();
                for (java.util.Map.Entry<K, V> entry : map.entrySet()) {
                    jsonWriter.name(java.lang.String.valueOf(entry.getKey()));
                    this.valueTypeAdapter.write(jsonWriter, entry.getValue());
                }
                jsonWriter.endObject();
                return;
            }
            boolean z = false;
            java.util.ArrayList arrayList = new java.util.ArrayList(map.size());
            java.util.ArrayList arrayList2 = new java.util.ArrayList(map.size());
            for (java.util.Map.Entry<K, V> entry2 : map.entrySet()) {
                com.google.gson.JsonElement jsonTree = this.keyTypeAdapter.toJsonTree(entry2.getKey());
                arrayList.add(jsonTree);
                arrayList2.add(entry2.getValue());
                z |= jsonTree.isJsonArray() || jsonTree.isJsonObject();
            }
            if (z) {
                jsonWriter.beginArray();
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    jsonWriter.beginArray();
                    com.google.gson.internal.Streams.write((com.google.gson.JsonElement) arrayList.get(i), jsonWriter);
                    this.valueTypeAdapter.write(jsonWriter, arrayList2.get(i));
                    jsonWriter.endArray();
                }
                jsonWriter.endArray();
                return;
            }
            jsonWriter.beginObject();
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                jsonWriter.name(keyToString((com.google.gson.JsonElement) arrayList.get(i2)));
                this.valueTypeAdapter.write(jsonWriter, arrayList2.get(i2));
            }
            jsonWriter.endObject();
        }

        private java.lang.String keyToString(com.google.gson.JsonElement keyElement) {
            if (keyElement.isJsonPrimitive()) {
                com.google.gson.JsonPrimitive primitive = keyElement.getAsJsonPrimitive();
                if (primitive.isNumber()) {
                    return java.lang.String.valueOf(primitive.getAsNumber());
                }
                if (primitive.isBoolean()) {
                    return java.lang.Boolean.toString(primitive.getAsBoolean());
                }
                if (primitive.isString()) {
                    return primitive.getAsString();
                }
                throw new java.lang.AssertionError();
            }
            if (keyElement.isJsonNull()) {
                return "null";
            }
            throw new java.lang.AssertionError();
        }
    }
}
