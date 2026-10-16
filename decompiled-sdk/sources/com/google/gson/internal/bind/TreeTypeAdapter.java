package com.google.gson.internal.bind;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class TreeTypeAdapter<T> extends com.google.gson.TypeAdapter<T> {
    private final com.google.gson.internal.bind.TreeTypeAdapter<T>.GsonContextImpl context = new com.google.gson.internal.bind.TreeTypeAdapter.GsonContextImpl();
    private com.google.gson.TypeAdapter<T> delegate;
    private final com.google.gson.JsonDeserializer<T> deserializer;
    final com.google.gson.Gson gson;
    private final com.google.gson.JsonSerializer<T> serializer;
    private final com.google.gson.TypeAdapterFactory skipPast;
    private final com.google.gson.reflect.TypeToken<T> typeToken;

    public TreeTypeAdapter(com.google.gson.JsonSerializer<T> serializer, com.google.gson.JsonDeserializer<T> deserializer, com.google.gson.Gson gson, com.google.gson.reflect.TypeToken<T> typeToken, com.google.gson.TypeAdapterFactory skipPast) {
        this.serializer = serializer;
        this.deserializer = deserializer;
        this.gson = gson;
        this.typeToken = typeToken;
        this.skipPast = skipPast;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public T read2(com.google.gson.stream.JsonReader in) throws com.google.gson.JsonParseException, java.io.IOException {
        if (this.deserializer == null) {
            return delegate().read2(in);
        }
        com.google.gson.JsonElement value = com.google.gson.internal.Streams.parse(in);
        if (value.isJsonNull()) {
            return null;
        }
        return this.deserializer.deserialize(value, this.typeToken.getType(), this.context);
    }

    @Override // com.google.gson.TypeAdapter
    public void write(com.google.gson.stream.JsonWriter out, T value) throws java.io.IOException {
        com.google.gson.JsonSerializer<T> jsonSerializer = this.serializer;
        if (jsonSerializer == null) {
            delegate().write(out, value);
        } else if (value == null) {
            out.nullValue();
        } else {
            com.google.gson.JsonElement tree = jsonSerializer.serialize(value, this.typeToken.getType(), this.context);
            com.google.gson.internal.Streams.write(tree, out);
        }
    }

    private com.google.gson.TypeAdapter<T> delegate() {
        com.google.gson.TypeAdapter<T> d = this.delegate;
        if (d != null) {
            return d;
        }
        com.google.gson.TypeAdapter<T> delegateAdapter = this.gson.getDelegateAdapter(this.skipPast, this.typeToken);
        this.delegate = delegateAdapter;
        return delegateAdapter;
    }

    public static com.google.gson.TypeAdapterFactory newFactory(com.google.gson.reflect.TypeToken<?> exactType, java.lang.Object typeAdapter) {
        return new com.google.gson.internal.bind.TreeTypeAdapter.SingleTypeFactory(typeAdapter, exactType, false, null);
    }

    public static com.google.gson.TypeAdapterFactory newFactoryWithMatchRawType(com.google.gson.reflect.TypeToken<?> exactType, java.lang.Object typeAdapter) {
        boolean matchRawType = exactType.getType() == exactType.getRawType();
        return new com.google.gson.internal.bind.TreeTypeAdapter.SingleTypeFactory(typeAdapter, exactType, matchRawType, null);
    }

    public static com.google.gson.TypeAdapterFactory newTypeHierarchyFactory(java.lang.Class<?> hierarchyType, java.lang.Object typeAdapter) {
        return new com.google.gson.internal.bind.TreeTypeAdapter.SingleTypeFactory(typeAdapter, null, false, hierarchyType);
    }

    private static final class SingleTypeFactory implements com.google.gson.TypeAdapterFactory {
        private final com.google.gson.JsonDeserializer<?> deserializer;
        private final com.google.gson.reflect.TypeToken<?> exactType;
        private final java.lang.Class<?> hierarchyType;
        private final boolean matchRawType;
        private final com.google.gson.JsonSerializer<?> serializer;

        SingleTypeFactory(java.lang.Object typeAdapter, com.google.gson.reflect.TypeToken<?> exactType, boolean matchRawType, java.lang.Class<?> hierarchyType) {
            com.google.gson.JsonSerializer<?> jsonSerializer;
            if (typeAdapter instanceof com.google.gson.JsonSerializer) {
                jsonSerializer = (com.google.gson.JsonSerializer) typeAdapter;
            } else {
                jsonSerializer = null;
            }
            this.serializer = jsonSerializer;
            com.google.gson.JsonDeserializer<?> jsonDeserializer = typeAdapter instanceof com.google.gson.JsonDeserializer ? (com.google.gson.JsonDeserializer) typeAdapter : null;
            this.deserializer = jsonDeserializer;
            com.google.gson.internal.C$Gson$Preconditions.checkArgument((jsonSerializer == null && jsonDeserializer == null) ? false : true);
            this.exactType = exactType;
            this.matchRawType = matchRawType;
            this.hierarchyType = hierarchyType;
        }

        @Override // com.google.gson.TypeAdapterFactory
        public <T> com.google.gson.TypeAdapter<T> create(com.google.gson.Gson gson, com.google.gson.reflect.TypeToken<T> type) {
            boolean matches;
            com.google.gson.reflect.TypeToken<?> typeToken = this.exactType;
            if (typeToken != null) {
                matches = typeToken.equals(type) || (this.matchRawType && this.exactType.getType() == type.getRawType());
            } else {
                matches = this.hierarchyType.isAssignableFrom(type.getRawType());
            }
            if (matches) {
                return new com.google.gson.internal.bind.TreeTypeAdapter(this.serializer, this.deserializer, gson, type, this);
            }
            return null;
        }
    }

    private final class GsonContextImpl implements com.google.gson.JsonSerializationContext, com.google.gson.JsonDeserializationContext {
        private GsonContextImpl() {
        }

        @Override // com.google.gson.JsonSerializationContext
        public com.google.gson.JsonElement serialize(java.lang.Object src) {
            return com.google.gson.internal.bind.TreeTypeAdapter.this.gson.toJsonTree(src);
        }

        @Override // com.google.gson.JsonSerializationContext
        public com.google.gson.JsonElement serialize(java.lang.Object src, java.lang.reflect.Type typeOfSrc) {
            return com.google.gson.internal.bind.TreeTypeAdapter.this.gson.toJsonTree(src, typeOfSrc);
        }

        @Override // com.google.gson.JsonDeserializationContext
        public <R> R deserialize(com.google.gson.JsonElement jsonElement, java.lang.reflect.Type type) throws com.google.gson.JsonParseException {
            return (R) com.google.gson.internal.bind.TreeTypeAdapter.this.gson.fromJson(jsonElement, type);
        }
    }
}
