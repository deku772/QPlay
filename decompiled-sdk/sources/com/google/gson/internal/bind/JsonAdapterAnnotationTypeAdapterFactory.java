package com.google.gson.internal.bind;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class JsonAdapterAnnotationTypeAdapterFactory implements com.google.gson.TypeAdapterFactory {
    private final com.google.gson.internal.ConstructorConstructor constructorConstructor;

    public JsonAdapterAnnotationTypeAdapterFactory(com.google.gson.internal.ConstructorConstructor constructorConstructor) {
        this.constructorConstructor = constructorConstructor;
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> com.google.gson.TypeAdapter<T> create(com.google.gson.Gson gson, com.google.gson.reflect.TypeToken<T> typeToken) {
        com.google.gson.annotations.JsonAdapter jsonAdapter = (com.google.gson.annotations.JsonAdapter) typeToken.getRawType().getAnnotation(com.google.gson.annotations.JsonAdapter.class);
        if (jsonAdapter == null) {
            return null;
        }
        return (com.google.gson.TypeAdapter<T>) getTypeAdapter(this.constructorConstructor, gson, typeToken, jsonAdapter);
    }

    com.google.gson.TypeAdapter<?> getTypeAdapter(com.google.gson.internal.ConstructorConstructor constructorConstructor, com.google.gson.Gson gson, com.google.gson.reflect.TypeToken<?> type, com.google.gson.annotations.JsonAdapter annotation) {
        com.google.gson.JsonSerializer<?> serializer;
        com.google.gson.JsonDeserializer<?> deserializer;
        com.google.gson.TypeAdapter<?> typeAdapter;
        java.lang.Object instance = constructorConstructor.get(com.google.gson.reflect.TypeToken.get((java.lang.Class) annotation.value())).construct();
        if (instance instanceof com.google.gson.TypeAdapter) {
            typeAdapter = (com.google.gson.TypeAdapter) instance;
        } else if (instance instanceof com.google.gson.TypeAdapterFactory) {
            typeAdapter = ((com.google.gson.TypeAdapterFactory) instance).create(gson, type);
        } else if ((instance instanceof com.google.gson.JsonSerializer) || (instance instanceof com.google.gson.JsonDeserializer)) {
            if (instance instanceof com.google.gson.JsonSerializer) {
                serializer = (com.google.gson.JsonSerializer) instance;
            } else {
                serializer = null;
            }
            if (instance instanceof com.google.gson.JsonDeserializer) {
                deserializer = (com.google.gson.JsonDeserializer) instance;
            } else {
                deserializer = null;
            }
            typeAdapter = new com.google.gson.internal.bind.TreeTypeAdapter<>(serializer, deserializer, gson, type, null);
        } else {
            throw new java.lang.IllegalArgumentException("Invalid attempt to bind an instance of " + instance.getClass().getName() + " as a @JsonAdapter for " + type.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
        }
        if (typeAdapter != null && annotation.nullSafe()) {
            return typeAdapter.nullSafe();
        }
        return typeAdapter;
    }
}
