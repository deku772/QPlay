package com.google.gson.internal.bind;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class CollectionTypeAdapterFactory implements com.google.gson.TypeAdapterFactory {
    private final com.google.gson.internal.ConstructorConstructor constructorConstructor;

    public CollectionTypeAdapterFactory(com.google.gson.internal.ConstructorConstructor constructorConstructor) {
        this.constructorConstructor = constructorConstructor;
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> com.google.gson.TypeAdapter<T> create(com.google.gson.Gson gson, com.google.gson.reflect.TypeToken<T> typeToken) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        java.lang.reflect.Type type = typeToken.getType();
        java.lang.Class<? super T> rawType = typeToken.getRawType();
        if (!java.util.Collection.class.isAssignableFrom(rawType)) {
            return null;
        }
        java.lang.reflect.Type elementType = com.google.gson.internal.C$Gson$Types.getCollectionElementType(type, rawType);
        com.google.gson.TypeAdapter<T> adapter = gson.getAdapter(com.google.gson.reflect.TypeToken.get(elementType));
        com.google.gson.internal.ObjectConstructor<T> constructor = this.constructorConstructor.get(typeToken);
        com.google.gson.TypeAdapter<T> result = new com.google.gson.internal.bind.CollectionTypeAdapterFactory.Adapter<>(gson, elementType, adapter, constructor);
        return result;
    }

    private static final class Adapter<E> extends com.google.gson.TypeAdapter<java.util.Collection<E>> {
        private final com.google.gson.internal.ObjectConstructor<? extends java.util.Collection<E>> constructor;
        private final com.google.gson.TypeAdapter<E> elementTypeAdapter;

        public Adapter(com.google.gson.Gson context, java.lang.reflect.Type elementType, com.google.gson.TypeAdapter<E> elementTypeAdapter, com.google.gson.internal.ObjectConstructor<? extends java.util.Collection<E>> constructor) {
            this.elementTypeAdapter = new com.google.gson.internal.bind.TypeAdapterRuntimeTypeWrapper(context, elementTypeAdapter, elementType);
            this.constructor = constructor;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public java.util.Collection<E> read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
            if (in.peek() == com.google.gson.stream.JsonToken.NULL) {
                in.nextNull();
                return null;
            }
            java.util.Collection<E> collection = this.constructor.construct();
            in.beginArray();
            while (in.hasNext()) {
                E instance = this.elementTypeAdapter.read2(in);
                collection.add(instance);
            }
            in.endArray();
            return collection;
        }

        @Override // com.google.gson.TypeAdapter
        public void write(com.google.gson.stream.JsonWriter out, java.util.Collection<E> collection) throws java.io.IOException {
            if (collection == null) {
                out.nullValue();
                return;
            }
            out.beginArray();
            for (E element : collection) {
                this.elementTypeAdapter.write(out, element);
            }
            out.endArray();
        }
    }
}
