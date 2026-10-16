package com.google.gson.internal.bind;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class ReflectiveTypeAdapterFactory implements com.google.gson.TypeAdapterFactory {
    private final com.google.gson.internal.reflect.ReflectionAccessor accessor = com.google.gson.internal.reflect.ReflectionAccessor.getInstance();
    private final com.google.gson.internal.ConstructorConstructor constructorConstructor;
    private final com.google.gson.internal.Excluder excluder;
    private final com.google.gson.FieldNamingStrategy fieldNamingPolicy;
    private final com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory jsonAdapterFactory;

    public ReflectiveTypeAdapterFactory(com.google.gson.internal.ConstructorConstructor constructorConstructor, com.google.gson.FieldNamingStrategy fieldNamingPolicy, com.google.gson.internal.Excluder excluder, com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory jsonAdapterFactory) {
        this.constructorConstructor = constructorConstructor;
        this.fieldNamingPolicy = fieldNamingPolicy;
        this.excluder = excluder;
        this.jsonAdapterFactory = jsonAdapterFactory;
    }

    public boolean excludeField(java.lang.reflect.Field f, boolean serialize) {
        return excludeField(f, serialize, this.excluder);
    }

    static boolean excludeField(java.lang.reflect.Field f, boolean serialize, com.google.gson.internal.Excluder excluder) {
        return (excluder.excludeClass(f.getType(), serialize) || excluder.excludeField(f, serialize)) ? false : true;
    }

    private java.util.List<java.lang.String> getFieldNames(java.lang.reflect.Field f) {
        com.google.gson.annotations.SerializedName annotation = (com.google.gson.annotations.SerializedName) f.getAnnotation(com.google.gson.annotations.SerializedName.class);
        if (annotation == null) {
            java.lang.String name = this.fieldNamingPolicy.translateName(f);
            return java.util.Collections.singletonList(name);
        }
        java.lang.String serializedName = annotation.value();
        java.lang.String[] alternates = annotation.alternate();
        if (alternates.length == 0) {
            return java.util.Collections.singletonList(serializedName);
        }
        java.util.List<java.lang.String> fieldNames = new java.util.ArrayList<>(alternates.length + 1);
        fieldNames.add(serializedName);
        for (java.lang.String alternate : alternates) {
            fieldNames.add(alternate);
        }
        return fieldNames;
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> com.google.gson.TypeAdapter<T> create(com.google.gson.Gson gson, com.google.gson.reflect.TypeToken<T> type) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        java.lang.Class<? super T> raw = type.getRawType();
        if (!java.lang.Object.class.isAssignableFrom(raw)) {
            return null;
        }
        com.google.gson.internal.ObjectConstructor<T> constructor = this.constructorConstructor.get(type);
        return new com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter(constructor, getBoundFields(gson, type, raw));
    }

    private com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField createBoundField(final com.google.gson.Gson context, final java.lang.reflect.Field field, java.lang.String name, final com.google.gson.reflect.TypeToken<?> fieldType, boolean serialize, boolean deserialize) {
        final boolean isPrimitive = com.google.gson.internal.Primitives.isPrimitive(fieldType.getRawType());
        com.google.gson.annotations.JsonAdapter annotation = (com.google.gson.annotations.JsonAdapter) field.getAnnotation(com.google.gson.annotations.JsonAdapter.class);
        com.google.gson.TypeAdapter<?> mapped = null;
        if (annotation != null) {
            mapped = this.jsonAdapterFactory.getTypeAdapter(this.constructorConstructor, context, fieldType, annotation);
        }
        final boolean jsonAdapterPresent = mapped != null;
        if (mapped == null) {
            mapped = context.getAdapter(fieldType);
        }
        final com.google.gson.TypeAdapter<?> mapped2 = mapped;
        return new com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField(name, serialize, deserialize) { // from class: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.1
            @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField
            void write(com.google.gson.stream.JsonWriter writer, java.lang.Object value) throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException {
                java.lang.Object fieldValue = field.get(value);
                com.google.gson.TypeAdapter t = jsonAdapterPresent ? mapped2 : new com.google.gson.internal.bind.TypeAdapterRuntimeTypeWrapper(context, mapped2, fieldType.getType());
                t.write(writer, fieldValue);
            }

            @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField
            void read(com.google.gson.stream.JsonReader reader, java.lang.Object value) throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException {
                java.lang.Object fieldValue = mapped2.read2(reader);
                if (fieldValue != null || !isPrimitive) {
                    field.set(value, fieldValue);
                }
            }

            @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField
            public boolean writeField(java.lang.Object value) throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException {
                if (!this.serialized) {
                    return false;
                }
                java.lang.Object fieldValue = field.get(value);
                return fieldValue != value;
            }
        };
    }

    private java.util.Map<java.lang.String, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField> getBoundFields(com.google.gson.Gson context, com.google.gson.reflect.TypeToken<?> type, java.lang.Class<?> raw) {
        java.util.Map<java.lang.String, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField> result = new java.util.LinkedHashMap<>();
        if (raw.isInterface()) {
            return result;
        }
        java.lang.reflect.Type declaredType = type.getType();
        com.google.gson.reflect.TypeToken<?> type2 = type;
        java.lang.Class<?> raw2 = raw;
        while (raw2 != java.lang.Object.class) {
            java.lang.reflect.Field[] fields = raw2.getDeclaredFields();
            int length = fields.length;
            boolean z = false;
            int i = 0;
            while (i < length) {
                java.lang.reflect.Field field = fields[i];
                boolean serialize = excludeField(field, true);
                boolean deserialize = excludeField(field, z);
                if (serialize || deserialize) {
                    this.accessor.makeAccessible(field);
                    java.lang.reflect.Type fieldType = com.google.gson.internal.C$Gson$Types.resolve(type2.getType(), raw2, field.getGenericType());
                    java.util.List<java.lang.String> fieldNames = getFieldNames(field);
                    int i2 = 0;
                    int size = fieldNames.size();
                    com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField previous = null;
                    while (i2 < size) {
                        java.lang.String name = fieldNames.get(i2);
                        if (i2 != 0) {
                            serialize = false;
                        }
                        boolean serialize2 = serialize;
                        int i3 = i2;
                        com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField previous2 = previous;
                        int size2 = size;
                        java.util.List<java.lang.String> fieldNames2 = fieldNames;
                        java.lang.reflect.Field field2 = field;
                        com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField boundField = createBoundField(context, field, name, com.google.gson.reflect.TypeToken.get(fieldType), serialize2, deserialize);
                        com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField replaced = result.put(name, boundField);
                        previous = previous2 == null ? replaced : previous2;
                        i2 = i3 + 1;
                        serialize = serialize2;
                        fieldNames = fieldNames2;
                        size = size2;
                        field = field2;
                    }
                    com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField previous3 = previous;
                    if (previous3 != null) {
                        throw new java.lang.IllegalArgumentException(declaredType + " declares multiple JSON fields named " + previous3.name);
                    }
                }
                i++;
                z = false;
            }
            type2 = com.google.gson.reflect.TypeToken.get(com.google.gson.internal.C$Gson$Types.resolve(type2.getType(), raw2, raw2.getGenericSuperclass()));
            raw2 = type2.getRawType();
        }
        return result;
    }

    static abstract class BoundField {
        final boolean deserialized;
        final java.lang.String name;
        final boolean serialized;

        abstract void read(com.google.gson.stream.JsonReader jsonReader, java.lang.Object obj) throws java.lang.IllegalAccessException, java.io.IOException;

        abstract void write(com.google.gson.stream.JsonWriter jsonWriter, java.lang.Object obj) throws java.lang.IllegalAccessException, java.io.IOException;

        abstract boolean writeField(java.lang.Object obj) throws java.lang.IllegalAccessException, java.io.IOException;

        protected BoundField(java.lang.String name, boolean serialized, boolean deserialized) {
            this.name = name;
            this.serialized = serialized;
            this.deserialized = deserialized;
        }
    }

    public static final class Adapter<T> extends com.google.gson.TypeAdapter<T> {
        private final java.util.Map<java.lang.String, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField> boundFields;
        private final com.google.gson.internal.ObjectConstructor<T> constructor;

        Adapter(com.google.gson.internal.ObjectConstructor<T> constructor, java.util.Map<java.lang.String, com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField> boundFields) {
            this.constructor = constructor;
            this.boundFields = boundFields;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public T read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
            if (in.peek() == com.google.gson.stream.JsonToken.NULL) {
                in.nextNull();
                return null;
            }
            T instance = this.constructor.construct();
            try {
                in.beginObject();
                while (in.hasNext()) {
                    java.lang.String name = in.nextName();
                    com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField field = this.boundFields.get(name);
                    if (field == null || !field.deserialized) {
                        in.skipValue();
                    } else {
                        field.read(in, instance);
                    }
                }
                in.endObject();
                return instance;
            } catch (java.lang.IllegalAccessException e) {
                throw new java.lang.AssertionError(e);
            } catch (java.lang.IllegalStateException e2) {
                throw new com.google.gson.JsonSyntaxException(e2);
            }
        }

        @Override // com.google.gson.TypeAdapter
        public void write(com.google.gson.stream.JsonWriter out, T value) throws java.io.IOException {
            if (value == null) {
                out.nullValue();
                return;
            }
            out.beginObject();
            try {
                for (com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField boundField : this.boundFields.values()) {
                    if (boundField.writeField(value)) {
                        out.name(boundField.name);
                        boundField.write(out, value);
                    }
                }
                out.endObject();
            } catch (java.lang.IllegalAccessException e) {
                throw new java.lang.AssertionError(e);
            }
        }
    }
}
