package com.google.gson;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Gson {
    static final boolean DEFAULT_COMPLEX_MAP_KEYS = false;
    static final boolean DEFAULT_ESCAPE_HTML = true;
    static final boolean DEFAULT_JSON_NON_EXECUTABLE = false;
    static final boolean DEFAULT_LENIENT = false;
    static final boolean DEFAULT_PRETTY_PRINT = false;
    static final boolean DEFAULT_SERIALIZE_NULLS = false;
    static final boolean DEFAULT_SPECIALIZE_FLOAT_VALUES = false;
    private static final java.lang.String JSON_NON_EXECUTABLE_PREFIX = ")]}'\n";
    private static final com.google.gson.reflect.TypeToken<?> NULL_KEY_SURROGATE = com.google.gson.reflect.TypeToken.get(java.lang.Object.class);
    final java.util.List<com.google.gson.TypeAdapterFactory> builderFactories;
    final java.util.List<com.google.gson.TypeAdapterFactory> builderHierarchyFactories;
    private final java.lang.ThreadLocal<java.util.Map<com.google.gson.reflect.TypeToken<?>, com.google.gson.Gson.FutureTypeAdapter<?>>> calls;
    final boolean complexMapKeySerialization;
    private final com.google.gson.internal.ConstructorConstructor constructorConstructor;
    final java.lang.String datePattern;
    final int dateStyle;
    final com.google.gson.internal.Excluder excluder;
    final java.util.List<com.google.gson.TypeAdapterFactory> factories;
    final com.google.gson.FieldNamingStrategy fieldNamingStrategy;
    final boolean generateNonExecutableJson;
    final boolean htmlSafe;
    final java.util.Map<java.lang.reflect.Type, com.google.gson.InstanceCreator<?>> instanceCreators;
    private final com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory jsonAdapterFactory;
    final boolean lenient;
    final com.google.gson.LongSerializationPolicy longSerializationPolicy;
    final boolean prettyPrinting;
    final boolean serializeNulls;
    final boolean serializeSpecialFloatingPointValues;
    final int timeStyle;
    private final java.util.Map<com.google.gson.reflect.TypeToken<?>, com.google.gson.TypeAdapter<?>> typeTokenCache;

    public Gson() {
        this(com.google.gson.internal.Excluder.DEFAULT, com.google.gson.FieldNamingPolicy.IDENTITY, java.util.Collections.emptyMap(), false, false, false, DEFAULT_ESCAPE_HTML, false, false, false, com.google.gson.LongSerializationPolicy.DEFAULT, null, 2, 2, java.util.Collections.emptyList(), java.util.Collections.emptyList(), java.util.Collections.emptyList());
    }

    Gson(com.google.gson.internal.Excluder excluder, com.google.gson.FieldNamingStrategy fieldNamingStrategy, java.util.Map<java.lang.reflect.Type, com.google.gson.InstanceCreator<?>> instanceCreators, boolean serializeNulls, boolean complexMapKeySerialization, boolean generateNonExecutableGson, boolean htmlSafe, boolean prettyPrinting, boolean lenient, boolean serializeSpecialFloatingPointValues, com.google.gson.LongSerializationPolicy longSerializationPolicy, java.lang.String datePattern, int dateStyle, int timeStyle, java.util.List<com.google.gson.TypeAdapterFactory> builderFactories, java.util.List<com.google.gson.TypeAdapterFactory> builderHierarchyFactories, java.util.List<com.google.gson.TypeAdapterFactory> factoriesToBeAdded) {
        this.calls = new java.lang.ThreadLocal<>();
        this.typeTokenCache = new java.util.concurrent.ConcurrentHashMap();
        this.excluder = excluder;
        this.fieldNamingStrategy = fieldNamingStrategy;
        this.instanceCreators = instanceCreators;
        com.google.gson.internal.ConstructorConstructor constructorConstructor = new com.google.gson.internal.ConstructorConstructor(instanceCreators);
        this.constructorConstructor = constructorConstructor;
        this.serializeNulls = serializeNulls;
        this.complexMapKeySerialization = complexMapKeySerialization;
        this.generateNonExecutableJson = generateNonExecutableGson;
        this.htmlSafe = htmlSafe;
        this.prettyPrinting = prettyPrinting;
        this.lenient = lenient;
        this.serializeSpecialFloatingPointValues = serializeSpecialFloatingPointValues;
        this.longSerializationPolicy = longSerializationPolicy;
        this.datePattern = datePattern;
        this.dateStyle = dateStyle;
        this.timeStyle = timeStyle;
        this.builderFactories = builderFactories;
        this.builderHierarchyFactories = builderHierarchyFactories;
        java.util.List<com.google.gson.TypeAdapterFactory> factories = new java.util.ArrayList<>();
        factories.add(com.google.gson.internal.bind.TypeAdapters.JSON_ELEMENT_FACTORY);
        factories.add(com.google.gson.internal.bind.ObjectTypeAdapter.FACTORY);
        factories.add(excluder);
        factories.addAll(factoriesToBeAdded);
        factories.add(com.google.gson.internal.bind.TypeAdapters.STRING_FACTORY);
        factories.add(com.google.gson.internal.bind.TypeAdapters.INTEGER_FACTORY);
        factories.add(com.google.gson.internal.bind.TypeAdapters.BOOLEAN_FACTORY);
        factories.add(com.google.gson.internal.bind.TypeAdapters.BYTE_FACTORY);
        factories.add(com.google.gson.internal.bind.TypeAdapters.SHORT_FACTORY);
        com.google.gson.TypeAdapter<java.lang.Number> longAdapter = longAdapter(longSerializationPolicy);
        factories.add(com.google.gson.internal.bind.TypeAdapters.newFactory(java.lang.Long.TYPE, java.lang.Long.class, longAdapter));
        factories.add(com.google.gson.internal.bind.TypeAdapters.newFactory(java.lang.Double.TYPE, java.lang.Double.class, doubleAdapter(serializeSpecialFloatingPointValues)));
        factories.add(com.google.gson.internal.bind.TypeAdapters.newFactory(java.lang.Float.TYPE, java.lang.Float.class, floatAdapter(serializeSpecialFloatingPointValues)));
        factories.add(com.google.gson.internal.bind.TypeAdapters.NUMBER_FACTORY);
        factories.add(com.google.gson.internal.bind.TypeAdapters.ATOMIC_INTEGER_FACTORY);
        factories.add(com.google.gson.internal.bind.TypeAdapters.ATOMIC_BOOLEAN_FACTORY);
        factories.add(com.google.gson.internal.bind.TypeAdapters.newFactory(java.util.concurrent.atomic.AtomicLong.class, atomicLongAdapter(longAdapter)));
        factories.add(com.google.gson.internal.bind.TypeAdapters.newFactory(java.util.concurrent.atomic.AtomicLongArray.class, atomicLongArrayAdapter(longAdapter)));
        factories.add(com.google.gson.internal.bind.TypeAdapters.ATOMIC_INTEGER_ARRAY_FACTORY);
        factories.add(com.google.gson.internal.bind.TypeAdapters.CHARACTER_FACTORY);
        factories.add(com.google.gson.internal.bind.TypeAdapters.STRING_BUILDER_FACTORY);
        factories.add(com.google.gson.internal.bind.TypeAdapters.STRING_BUFFER_FACTORY);
        factories.add(com.google.gson.internal.bind.TypeAdapters.newFactory(java.math.BigDecimal.class, com.google.gson.internal.bind.TypeAdapters.BIG_DECIMAL));
        factories.add(com.google.gson.internal.bind.TypeAdapters.newFactory(java.math.BigInteger.class, com.google.gson.internal.bind.TypeAdapters.BIG_INTEGER));
        factories.add(com.google.gson.internal.bind.TypeAdapters.URL_FACTORY);
        factories.add(com.google.gson.internal.bind.TypeAdapters.URI_FACTORY);
        factories.add(com.google.gson.internal.bind.TypeAdapters.UUID_FACTORY);
        factories.add(com.google.gson.internal.bind.TypeAdapters.CURRENCY_FACTORY);
        factories.add(com.google.gson.internal.bind.TypeAdapters.LOCALE_FACTORY);
        factories.add(com.google.gson.internal.bind.TypeAdapters.INET_ADDRESS_FACTORY);
        factories.add(com.google.gson.internal.bind.TypeAdapters.BIT_SET_FACTORY);
        factories.add(com.google.gson.internal.bind.DateTypeAdapter.FACTORY);
        factories.add(com.google.gson.internal.bind.TypeAdapters.CALENDAR_FACTORY);
        factories.add(com.google.gson.internal.bind.TimeTypeAdapter.FACTORY);
        factories.add(com.google.gson.internal.bind.SqlDateTypeAdapter.FACTORY);
        factories.add(com.google.gson.internal.bind.TypeAdapters.TIMESTAMP_FACTORY);
        factories.add(com.google.gson.internal.bind.ArrayTypeAdapter.FACTORY);
        factories.add(com.google.gson.internal.bind.TypeAdapters.CLASS_FACTORY);
        factories.add(new com.google.gson.internal.bind.CollectionTypeAdapterFactory(constructorConstructor));
        factories.add(new com.google.gson.internal.bind.MapTypeAdapterFactory(constructorConstructor, complexMapKeySerialization));
        com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory = new com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory(constructorConstructor);
        this.jsonAdapterFactory = jsonAdapterAnnotationTypeAdapterFactory;
        factories.add(jsonAdapterAnnotationTypeAdapterFactory);
        factories.add(com.google.gson.internal.bind.TypeAdapters.ENUM_FACTORY);
        factories.add(new com.google.gson.internal.bind.ReflectiveTypeAdapterFactory(constructorConstructor, fieldNamingStrategy, excluder, jsonAdapterAnnotationTypeAdapterFactory));
        this.factories = java.util.Collections.unmodifiableList(factories);
    }

    public com.google.gson.GsonBuilder newBuilder() {
        return new com.google.gson.GsonBuilder(this);
    }

    public com.google.gson.internal.Excluder excluder() {
        return this.excluder;
    }

    public com.google.gson.FieldNamingStrategy fieldNamingStrategy() {
        return this.fieldNamingStrategy;
    }

    public boolean serializeNulls() {
        return this.serializeNulls;
    }

    public boolean htmlSafe() {
        return this.htmlSafe;
    }

    private com.google.gson.TypeAdapter<java.lang.Number> doubleAdapter(boolean serializeSpecialFloatingPointValues) {
        if (serializeSpecialFloatingPointValues) {
            return com.google.gson.internal.bind.TypeAdapters.DOUBLE;
        }
        return new com.google.gson.TypeAdapter<java.lang.Number>() { // from class: com.google.gson.Gson.1
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: merged with bridge method [inline-methods] */
            public java.lang.Number read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                if (in.peek() == com.google.gson.stream.JsonToken.NULL) {
                    in.nextNull();
                    return null;
                }
                return java.lang.Double.valueOf(in.nextDouble());
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, java.lang.Number value) throws java.io.IOException {
                if (value == null) {
                    out.nullValue();
                    return;
                }
                double doubleValue = value.doubleValue();
                com.google.gson.Gson.checkValidFloatingPoint(doubleValue);
                out.value(value);
            }
        };
    }

    private com.google.gson.TypeAdapter<java.lang.Number> floatAdapter(boolean serializeSpecialFloatingPointValues) {
        if (serializeSpecialFloatingPointValues) {
            return com.google.gson.internal.bind.TypeAdapters.FLOAT;
        }
        return new com.google.gson.TypeAdapter<java.lang.Number>() { // from class: com.google.gson.Gson.2
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public java.lang.Number read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                if (in.peek() == com.google.gson.stream.JsonToken.NULL) {
                    in.nextNull();
                    return null;
                }
                return java.lang.Float.valueOf((float) in.nextDouble());
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, java.lang.Number value) throws java.io.IOException {
                if (value == null) {
                    out.nullValue();
                    return;
                }
                float floatValue = value.floatValue();
                com.google.gson.Gson.checkValidFloatingPoint(floatValue);
                out.value(value);
            }
        };
    }

    static void checkValidFloatingPoint(double value) {
        if (java.lang.Double.isNaN(value) || java.lang.Double.isInfinite(value)) {
            throw new java.lang.IllegalArgumentException(value + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    private static com.google.gson.TypeAdapter<java.lang.Number> longAdapter(com.google.gson.LongSerializationPolicy longSerializationPolicy) {
        if (longSerializationPolicy == com.google.gson.LongSerializationPolicy.DEFAULT) {
            return com.google.gson.internal.bind.TypeAdapters.LONG;
        }
        return new com.google.gson.TypeAdapter<java.lang.Number>() { // from class: com.google.gson.Gson.3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public java.lang.Number read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                if (in.peek() == com.google.gson.stream.JsonToken.NULL) {
                    in.nextNull();
                    return null;
                }
                return java.lang.Long.valueOf(in.nextLong());
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, java.lang.Number value) throws java.io.IOException {
                if (value == null) {
                    out.nullValue();
                } else {
                    out.value(value.toString());
                }
            }
        };
    }

    private static com.google.gson.TypeAdapter<java.util.concurrent.atomic.AtomicLong> atomicLongAdapter(final com.google.gson.TypeAdapter<java.lang.Number> longAdapter) {
        return new com.google.gson.TypeAdapter<java.util.concurrent.atomic.AtomicLong>() { // from class: com.google.gson.Gson.4
            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, java.util.concurrent.atomic.AtomicLong value) throws java.io.IOException {
                longAdapter.write(out, java.lang.Long.valueOf(value.get()));
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method */
            public java.util.concurrent.atomic.AtomicLong read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                java.lang.Number value = (java.lang.Number) longAdapter.read2(in);
                return new java.util.concurrent.atomic.AtomicLong(value.longValue());
            }
        }.nullSafe();
    }

    private static com.google.gson.TypeAdapter<java.util.concurrent.atomic.AtomicLongArray> atomicLongArrayAdapter(final com.google.gson.TypeAdapter<java.lang.Number> longAdapter) {
        return new com.google.gson.TypeAdapter<java.util.concurrent.atomic.AtomicLongArray>() { // from class: com.google.gson.Gson.5
            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, java.util.concurrent.atomic.AtomicLongArray value) throws java.io.IOException {
                out.beginArray();
                int length = value.length();
                for (int i = 0; i < length; i++) {
                    longAdapter.write(out, java.lang.Long.valueOf(value.get(i)));
                }
                out.endArray();
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method */
            public java.util.concurrent.atomic.AtomicLongArray read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                java.util.List<java.lang.Long> list = new java.util.ArrayList<>();
                in.beginArray();
                while (in.hasNext()) {
                    long value = ((java.lang.Number) longAdapter.read2(in)).longValue();
                    list.add(java.lang.Long.valueOf(value));
                }
                in.endArray();
                int length = list.size();
                java.util.concurrent.atomic.AtomicLongArray array = new java.util.concurrent.atomic.AtomicLongArray(length);
                for (int i = 0; i < length; i++) {
                    array.set(i, list.get(i).longValue());
                }
                return array;
            }
        }.nullSafe();
    }

    public <T> com.google.gson.TypeAdapter<T> getAdapter(com.google.gson.reflect.TypeToken<T> type) {
        com.google.gson.TypeAdapter<T> typeAdapter = (com.google.gson.TypeAdapter) this.typeTokenCache.get(type == null ? NULL_KEY_SURROGATE : type);
        if (typeAdapter != null) {
            return typeAdapter;
        }
        java.util.Map<com.google.gson.reflect.TypeToken<?>, com.google.gson.Gson.FutureTypeAdapter<?>> threadCalls = this.calls.get();
        boolean requiresThreadLocalCleanup = false;
        if (threadCalls == null) {
            threadCalls = new java.util.HashMap();
            this.calls.set(threadCalls);
            requiresThreadLocalCleanup = DEFAULT_ESCAPE_HTML;
        }
        com.google.gson.Gson.FutureTypeAdapter<?> futureTypeAdapter = threadCalls.get(type);
        if (futureTypeAdapter != null) {
            return futureTypeAdapter;
        }
        try {
            com.google.gson.Gson.FutureTypeAdapter<?> futureTypeAdapter2 = new com.google.gson.Gson.FutureTypeAdapter<>();
            threadCalls.put(type, futureTypeAdapter2);
            for (com.google.gson.TypeAdapterFactory factory : this.factories) {
                com.google.gson.TypeAdapter<T> candidate = factory.create(this, type);
                if (candidate != null) {
                    futureTypeAdapter2.setDelegate(candidate);
                    this.typeTokenCache.put(type, candidate);
                    return candidate;
                }
            }
            throw new java.lang.IllegalArgumentException("GSON (2.8.6) cannot handle " + type);
        } finally {
            threadCalls.remove(type);
            if (requiresThreadLocalCleanup) {
                this.calls.remove();
            }
        }
    }

    public <T> com.google.gson.TypeAdapter<T> getDelegateAdapter(com.google.gson.TypeAdapterFactory skipPast, com.google.gson.reflect.TypeToken<T> type) {
        if (!this.factories.contains(skipPast)) {
            skipPast = this.jsonAdapterFactory;
        }
        boolean skipPastFound = false;
        for (com.google.gson.TypeAdapterFactory factory : this.factories) {
            if (!skipPastFound) {
                if (factory == skipPast) {
                    skipPastFound = DEFAULT_ESCAPE_HTML;
                }
            } else {
                com.google.gson.TypeAdapter<T> candidate = factory.create(this, type);
                if (candidate != null) {
                    return candidate;
                }
            }
        }
        throw new java.lang.IllegalArgumentException("GSON cannot serialize " + type);
    }

    public <T> com.google.gson.TypeAdapter<T> getAdapter(java.lang.Class<T> type) {
        return getAdapter(com.google.gson.reflect.TypeToken.get((java.lang.Class) type));
    }

    public com.google.gson.JsonElement toJsonTree(java.lang.Object src) {
        if (src == null) {
            return com.google.gson.JsonNull.INSTANCE;
        }
        return toJsonTree(src, src.getClass());
    }

    public com.google.gson.JsonElement toJsonTree(java.lang.Object src, java.lang.reflect.Type typeOfSrc) throws com.google.gson.JsonIOException {
        com.google.gson.internal.bind.JsonTreeWriter writer = new com.google.gson.internal.bind.JsonTreeWriter();
        toJson(src, typeOfSrc, writer);
        return writer.get();
    }

    public java.lang.String toJson(java.lang.Object src) {
        if (src == null) {
            return toJson((com.google.gson.JsonElement) com.google.gson.JsonNull.INSTANCE);
        }
        return toJson(src, src.getClass());
    }

    public java.lang.String toJson(java.lang.Object src, java.lang.reflect.Type typeOfSrc) throws com.google.gson.JsonIOException {
        java.io.StringWriter writer = new java.io.StringWriter();
        toJson(src, typeOfSrc, writer);
        return writer.toString();
    }

    public void toJson(java.lang.Object src, java.lang.Appendable writer) throws com.google.gson.JsonIOException {
        if (src != null) {
            toJson(src, src.getClass(), writer);
        } else {
            toJson((com.google.gson.JsonElement) com.google.gson.JsonNull.INSTANCE, writer);
        }
    }

    public void toJson(java.lang.Object src, java.lang.reflect.Type typeOfSrc, java.lang.Appendable writer) throws com.google.gson.JsonIOException {
        try {
            com.google.gson.stream.JsonWriter jsonWriter = newJsonWriter(com.google.gson.internal.Streams.writerForAppendable(writer));
            toJson(src, typeOfSrc, jsonWriter);
        } catch (java.io.IOException e) {
            throw new com.google.gson.JsonIOException(e);
        }
    }

    public void toJson(java.lang.Object src, java.lang.reflect.Type typeOfSrc, com.google.gson.stream.JsonWriter writer) throws com.google.gson.JsonIOException {
        com.google.gson.TypeAdapter<?> adapter = getAdapter(com.google.gson.reflect.TypeToken.get(typeOfSrc));
        boolean oldLenient = writer.isLenient();
        writer.setLenient(DEFAULT_ESCAPE_HTML);
        boolean oldHtmlSafe = writer.isHtmlSafe();
        writer.setHtmlSafe(this.htmlSafe);
        boolean oldSerializeNulls = writer.getSerializeNulls();
        writer.setSerializeNulls(this.serializeNulls);
        try {
            try {
                try {
                    adapter.write(writer, src);
                } catch (java.io.IOException e) {
                    throw new com.google.gson.JsonIOException(e);
                }
            } catch (java.lang.AssertionError e2) {
                java.lang.AssertionError error = new java.lang.AssertionError("AssertionError (GSON 2.8.6): " + e2.getMessage());
                error.initCause(e2);
                throw error;
            }
        } finally {
            writer.setLenient(oldLenient);
            writer.setHtmlSafe(oldHtmlSafe);
            writer.setSerializeNulls(oldSerializeNulls);
        }
    }

    public java.lang.String toJson(com.google.gson.JsonElement jsonElement) throws com.google.gson.JsonIOException {
        java.io.StringWriter writer = new java.io.StringWriter();
        toJson(jsonElement, (java.lang.Appendable) writer);
        return writer.toString();
    }

    public void toJson(com.google.gson.JsonElement jsonElement, java.lang.Appendable writer) throws com.google.gson.JsonIOException {
        try {
            com.google.gson.stream.JsonWriter jsonWriter = newJsonWriter(com.google.gson.internal.Streams.writerForAppendable(writer));
            toJson(jsonElement, jsonWriter);
        } catch (java.io.IOException e) {
            throw new com.google.gson.JsonIOException(e);
        }
    }

    public com.google.gson.stream.JsonWriter newJsonWriter(java.io.Writer writer) throws java.io.IOException {
        if (this.generateNonExecutableJson) {
            writer.write(JSON_NON_EXECUTABLE_PREFIX);
        }
        com.google.gson.stream.JsonWriter jsonWriter = new com.google.gson.stream.JsonWriter(writer);
        if (this.prettyPrinting) {
            jsonWriter.setIndent("  ");
        }
        jsonWriter.setSerializeNulls(this.serializeNulls);
        return jsonWriter;
    }

    public com.google.gson.stream.JsonReader newJsonReader(java.io.Reader reader) {
        com.google.gson.stream.JsonReader jsonReader = new com.google.gson.stream.JsonReader(reader);
        jsonReader.setLenient(this.lenient);
        return jsonReader;
    }

    public void toJson(com.google.gson.JsonElement jsonElement, com.google.gson.stream.JsonWriter writer) throws com.google.gson.JsonIOException {
        boolean oldLenient = writer.isLenient();
        writer.setLenient(DEFAULT_ESCAPE_HTML);
        boolean oldHtmlSafe = writer.isHtmlSafe();
        writer.setHtmlSafe(this.htmlSafe);
        boolean oldSerializeNulls = writer.getSerializeNulls();
        writer.setSerializeNulls(this.serializeNulls);
        try {
            try {
                com.google.gson.internal.Streams.write(jsonElement, writer);
            } catch (java.io.IOException e) {
                throw new com.google.gson.JsonIOException(e);
            } catch (java.lang.AssertionError e2) {
                java.lang.AssertionError error = new java.lang.AssertionError("AssertionError (GSON 2.8.6): " + e2.getMessage());
                error.initCause(e2);
                throw error;
            }
        } finally {
            writer.setLenient(oldLenient);
            writer.setHtmlSafe(oldHtmlSafe);
            writer.setSerializeNulls(oldSerializeNulls);
        }
    }

    public <T> T fromJson(java.lang.String str, java.lang.Class<T> cls) throws com.google.gson.JsonSyntaxException {
        return (T) com.google.gson.internal.Primitives.wrap(cls).cast(fromJson(str, (java.lang.reflect.Type) cls));
    }

    public <T> T fromJson(java.lang.String str, java.lang.reflect.Type type) throws com.google.gson.JsonSyntaxException {
        if (str == null) {
            return null;
        }
        return (T) fromJson(new java.io.StringReader(str), type);
    }

    public <T> T fromJson(java.io.Reader reader, java.lang.Class<T> cls) throws com.google.gson.JsonSyntaxException, com.google.gson.JsonIOException {
        com.google.gson.stream.JsonReader jsonReaderNewJsonReader = newJsonReader(reader);
        java.lang.Object objFromJson = fromJson(jsonReaderNewJsonReader, cls);
        assertFullConsumption(objFromJson, jsonReaderNewJsonReader);
        return (T) com.google.gson.internal.Primitives.wrap(cls).cast(objFromJson);
    }

    public <T> T fromJson(java.io.Reader reader, java.lang.reflect.Type type) throws com.google.gson.JsonSyntaxException, com.google.gson.JsonIOException {
        com.google.gson.stream.JsonReader jsonReaderNewJsonReader = newJsonReader(reader);
        T t = (T) fromJson(jsonReaderNewJsonReader, type);
        assertFullConsumption(t, jsonReaderNewJsonReader);
        return t;
    }

    private static void assertFullConsumption(java.lang.Object obj, com.google.gson.stream.JsonReader reader) {
        if (obj != null) {
            try {
                if (reader.peek() != com.google.gson.stream.JsonToken.END_DOCUMENT) {
                    throw new com.google.gson.JsonIOException("JSON document was not fully consumed.");
                }
            } catch (com.google.gson.stream.MalformedJsonException e) {
                throw new com.google.gson.JsonSyntaxException(e);
            } catch (java.io.IOException e2) {
                throw new com.google.gson.JsonIOException(e2);
            }
        }
    }

    public <T> T fromJson(com.google.gson.stream.JsonReader reader, java.lang.reflect.Type typeOfT) throws com.google.gson.JsonSyntaxException, com.google.gson.JsonIOException {
        boolean isEmpty = DEFAULT_ESCAPE_HTML;
        boolean oldLenient = reader.isLenient();
        reader.setLenient(DEFAULT_ESCAPE_HTML);
        try {
            try {
                try {
                    reader.peek();
                    isEmpty = false;
                    com.google.gson.TypeAdapter<T> typeAdapter = getAdapter(com.google.gson.reflect.TypeToken.get(typeOfT));
                    T object = typeAdapter.read2(reader);
                    reader.setLenient(oldLenient);
                    return object;
                } catch (java.io.EOFException e) {
                    if (!isEmpty) {
                        throw new com.google.gson.JsonSyntaxException(e);
                    }
                    reader.setLenient(oldLenient);
                    return null;
                } catch (java.io.IOException e2) {
                    throw new com.google.gson.JsonSyntaxException(e2);
                }
            } catch (java.lang.AssertionError e3) {
                java.lang.AssertionError error = new java.lang.AssertionError("AssertionError (GSON 2.8.6): " + e3.getMessage());
                error.initCause(e3);
                throw error;
            } catch (java.lang.IllegalStateException e4) {
                throw new com.google.gson.JsonSyntaxException(e4);
            }
        } catch (java.lang.Throwable th) {
            reader.setLenient(oldLenient);
            throw th;
        }
    }

    public <T> T fromJson(com.google.gson.JsonElement jsonElement, java.lang.Class<T> cls) throws com.google.gson.JsonSyntaxException {
        return (T) com.google.gson.internal.Primitives.wrap(cls).cast(fromJson(jsonElement, (java.lang.reflect.Type) cls));
    }

    public <T> T fromJson(com.google.gson.JsonElement jsonElement, java.lang.reflect.Type type) throws com.google.gson.JsonSyntaxException {
        if (jsonElement == null) {
            return null;
        }
        return (T) fromJson(new com.google.gson.internal.bind.JsonTreeReader(jsonElement), type);
    }

    static class FutureTypeAdapter<T> extends com.google.gson.TypeAdapter<T> {
        private com.google.gson.TypeAdapter<T> delegate;

        FutureTypeAdapter() {
        }

        public void setDelegate(com.google.gson.TypeAdapter<T> typeAdapter) {
            if (this.delegate != null) {
                throw new java.lang.AssertionError();
            }
            this.delegate = typeAdapter;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public T read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
            com.google.gson.TypeAdapter<T> typeAdapter = this.delegate;
            if (typeAdapter == null) {
                throw new java.lang.IllegalStateException();
            }
            return typeAdapter.read2(in);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(com.google.gson.stream.JsonWriter out, T value) throws java.io.IOException {
            com.google.gson.TypeAdapter<T> typeAdapter = this.delegate;
            if (typeAdapter == null) {
                throw new java.lang.IllegalStateException();
            }
            typeAdapter.write(out, value);
        }
    }

    public java.lang.String toString() {
        return "{serializeNulls:" + this.serializeNulls + ",factories:" + this.factories + ",instanceCreators:" + this.constructorConstructor + "}";
    }
}
