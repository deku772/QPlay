package com.google.gson.internal.bind;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class TypeAdapters {
    public static final com.google.gson.TypeAdapter<java.util.concurrent.atomic.AtomicBoolean> ATOMIC_BOOLEAN;
    public static final com.google.gson.TypeAdapterFactory ATOMIC_BOOLEAN_FACTORY;
    public static final com.google.gson.TypeAdapter<java.util.concurrent.atomic.AtomicInteger> ATOMIC_INTEGER;
    public static final com.google.gson.TypeAdapter<java.util.concurrent.atomic.AtomicIntegerArray> ATOMIC_INTEGER_ARRAY;
    public static final com.google.gson.TypeAdapterFactory ATOMIC_INTEGER_ARRAY_FACTORY;
    public static final com.google.gson.TypeAdapterFactory ATOMIC_INTEGER_FACTORY;
    public static final com.google.gson.TypeAdapter<java.math.BigDecimal> BIG_DECIMAL;
    public static final com.google.gson.TypeAdapter<java.math.BigInteger> BIG_INTEGER;
    public static final com.google.gson.TypeAdapter<java.util.BitSet> BIT_SET;
    public static final com.google.gson.TypeAdapterFactory BIT_SET_FACTORY;
    public static final com.google.gson.TypeAdapter<java.lang.Boolean> BOOLEAN;
    public static final com.google.gson.TypeAdapter<java.lang.Boolean> BOOLEAN_AS_STRING;
    public static final com.google.gson.TypeAdapterFactory BOOLEAN_FACTORY;
    public static final com.google.gson.TypeAdapter<java.lang.Number> BYTE;
    public static final com.google.gson.TypeAdapterFactory BYTE_FACTORY;
    public static final com.google.gson.TypeAdapter<java.util.Calendar> CALENDAR;
    public static final com.google.gson.TypeAdapterFactory CALENDAR_FACTORY;
    public static final com.google.gson.TypeAdapter<java.lang.Character> CHARACTER;
    public static final com.google.gson.TypeAdapterFactory CHARACTER_FACTORY;
    public static final com.google.gson.TypeAdapter<java.lang.Class> CLASS;
    public static final com.google.gson.TypeAdapterFactory CLASS_FACTORY;
    public static final com.google.gson.TypeAdapter<java.util.Currency> CURRENCY;
    public static final com.google.gson.TypeAdapterFactory CURRENCY_FACTORY;
    public static final com.google.gson.TypeAdapter<java.lang.Number> DOUBLE;
    public static final com.google.gson.TypeAdapterFactory ENUM_FACTORY;
    public static final com.google.gson.TypeAdapter<java.lang.Number> FLOAT;
    public static final com.google.gson.TypeAdapter<java.net.InetAddress> INET_ADDRESS;
    public static final com.google.gson.TypeAdapterFactory INET_ADDRESS_FACTORY;
    public static final com.google.gson.TypeAdapter<java.lang.Number> INTEGER;
    public static final com.google.gson.TypeAdapterFactory INTEGER_FACTORY;
    public static final com.google.gson.TypeAdapter<com.google.gson.JsonElement> JSON_ELEMENT;
    public static final com.google.gson.TypeAdapterFactory JSON_ELEMENT_FACTORY;
    public static final com.google.gson.TypeAdapter<java.util.Locale> LOCALE;
    public static final com.google.gson.TypeAdapterFactory LOCALE_FACTORY;
    public static final com.google.gson.TypeAdapter<java.lang.Number> LONG;
    public static final com.google.gson.TypeAdapter<java.lang.Number> NUMBER;
    public static final com.google.gson.TypeAdapterFactory NUMBER_FACTORY;
    public static final com.google.gson.TypeAdapter<java.lang.Number> SHORT;
    public static final com.google.gson.TypeAdapterFactory SHORT_FACTORY;
    public static final com.google.gson.TypeAdapter<java.lang.String> STRING;
    public static final com.google.gson.TypeAdapter<java.lang.StringBuffer> STRING_BUFFER;
    public static final com.google.gson.TypeAdapterFactory STRING_BUFFER_FACTORY;
    public static final com.google.gson.TypeAdapter<java.lang.StringBuilder> STRING_BUILDER;
    public static final com.google.gson.TypeAdapterFactory STRING_BUILDER_FACTORY;
    public static final com.google.gson.TypeAdapterFactory STRING_FACTORY;
    public static final com.google.gson.TypeAdapterFactory TIMESTAMP_FACTORY;
    public static final com.google.gson.TypeAdapter<java.net.URI> URI;
    public static final com.google.gson.TypeAdapterFactory URI_FACTORY;
    public static final com.google.gson.TypeAdapter<java.net.URL> URL;
    public static final com.google.gson.TypeAdapterFactory URL_FACTORY;
    public static final com.google.gson.TypeAdapter<java.util.UUID> UUID;
    public static final com.google.gson.TypeAdapterFactory UUID_FACTORY;

    private TypeAdapters() {
        throw new java.lang.UnsupportedOperationException();
    }

    static {
        com.google.gson.TypeAdapter<java.lang.Class> typeAdapterNullSafe = new com.google.gson.TypeAdapter<java.lang.Class>() { // from class: com.google.gson.internal.bind.TypeAdapters.1
            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, java.lang.Class value) throws java.io.IOException {
                throw new java.lang.UnsupportedOperationException("Attempted to serialize java.lang.Class: " + value.getName() + ". Forgot to register a type adapter?");
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public java.lang.Class read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                throw new java.lang.UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
            }
        }.nullSafe();
        CLASS = typeAdapterNullSafe;
        CLASS_FACTORY = newFactory(java.lang.Class.class, typeAdapterNullSafe);
        com.google.gson.TypeAdapter<java.util.BitSet> typeAdapterNullSafe2 = new com.google.gson.TypeAdapter<java.util.BitSet>() { // from class: com.google.gson.internal.bind.TypeAdapters.2
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method */
            public java.util.BitSet read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                java.util.BitSet bitset = new java.util.BitSet();
                in.beginArray();
                int i = 0;
                com.google.gson.stream.JsonToken tokenType = in.peek();
                while (tokenType != com.google.gson.stream.JsonToken.END_ARRAY) {
                    int i2 = com.google.gson.internal.bind.TypeAdapters.AnonymousClass36.$SwitchMap$com$google$gson$stream$JsonToken[tokenType.ordinal()];
                    boolean set = false;
                    if (i2 != 1) {
                        if (i2 == 2) {
                            set = in.nextBoolean();
                        } else if (i2 == 3) {
                            java.lang.String stringValue = in.nextString();
                            try {
                                if (java.lang.Integer.parseInt(stringValue) != 0) {
                                    set = true;
                                }
                            } catch (java.lang.NumberFormatException e) {
                                throw new com.google.gson.JsonSyntaxException("Error: Expecting: bitset number value (1, 0), Found: " + stringValue);
                            }
                        } else {
                            throw new com.google.gson.JsonSyntaxException("Invalid bitset value type: " + tokenType);
                        }
                    } else if (in.nextInt() != 0) {
                        set = true;
                    }
                    if (set) {
                        bitset.set(i);
                    }
                    i++;
                    tokenType = in.peek();
                }
                in.endArray();
                return bitset;
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter jsonWriter, java.util.BitSet bitSet) throws java.io.IOException {
                jsonWriter.beginArray();
                int length = bitSet.length();
                for (int i = 0; i < length; i++) {
                    jsonWriter.value(bitSet.get(i) ? 1L : 0L);
                }
                jsonWriter.endArray();
            }
        }.nullSafe();
        BIT_SET = typeAdapterNullSafe2;
        BIT_SET_FACTORY = newFactory(java.util.BitSet.class, typeAdapterNullSafe2);
        com.google.gson.TypeAdapter<java.lang.Boolean> typeAdapter = new com.google.gson.TypeAdapter<java.lang.Boolean>() { // from class: com.google.gson.internal.bind.TypeAdapters.3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public java.lang.Boolean read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                com.google.gson.stream.JsonToken peek = in.peek();
                if (peek == com.google.gson.stream.JsonToken.NULL) {
                    in.nextNull();
                    return null;
                }
                if (peek == com.google.gson.stream.JsonToken.STRING) {
                    return java.lang.Boolean.valueOf(java.lang.Boolean.parseBoolean(in.nextString()));
                }
                return java.lang.Boolean.valueOf(in.nextBoolean());
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, java.lang.Boolean value) throws java.io.IOException {
                out.value(value);
            }
        };
        BOOLEAN = typeAdapter;
        BOOLEAN_AS_STRING = new com.google.gson.TypeAdapter<java.lang.Boolean>() { // from class: com.google.gson.internal.bind.TypeAdapters.4
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public java.lang.Boolean read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                if (in.peek() == com.google.gson.stream.JsonToken.NULL) {
                    in.nextNull();
                    return null;
                }
                return java.lang.Boolean.valueOf(in.nextString());
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, java.lang.Boolean value) throws java.io.IOException {
                out.value(value == null ? "null" : value.toString());
            }
        };
        BOOLEAN_FACTORY = newFactory(java.lang.Boolean.TYPE, java.lang.Boolean.class, typeAdapter);
        com.google.gson.TypeAdapter<java.lang.Number> typeAdapter2 = new com.google.gson.TypeAdapter<java.lang.Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public java.lang.Number read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                if (in.peek() == com.google.gson.stream.JsonToken.NULL) {
                    in.nextNull();
                    return null;
                }
                try {
                    int intValue = in.nextInt();
                    return java.lang.Byte.valueOf((byte) intValue);
                } catch (java.lang.NumberFormatException e) {
                    throw new com.google.gson.JsonSyntaxException(e);
                }
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, java.lang.Number value) throws java.io.IOException {
                out.value(value);
            }
        };
        BYTE = typeAdapter2;
        BYTE_FACTORY = newFactory(java.lang.Byte.TYPE, java.lang.Byte.class, typeAdapter2);
        com.google.gson.TypeAdapter<java.lang.Number> typeAdapter3 = new com.google.gson.TypeAdapter<java.lang.Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public java.lang.Number read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                if (in.peek() == com.google.gson.stream.JsonToken.NULL) {
                    in.nextNull();
                    return null;
                }
                try {
                    return java.lang.Short.valueOf((short) in.nextInt());
                } catch (java.lang.NumberFormatException e) {
                    throw new com.google.gson.JsonSyntaxException(e);
                }
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, java.lang.Number value) throws java.io.IOException {
                out.value(value);
            }
        };
        SHORT = typeAdapter3;
        SHORT_FACTORY = newFactory(java.lang.Short.TYPE, java.lang.Short.class, typeAdapter3);
        com.google.gson.TypeAdapter<java.lang.Number> typeAdapter4 = new com.google.gson.TypeAdapter<java.lang.Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.7
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public java.lang.Number read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                if (in.peek() == com.google.gson.stream.JsonToken.NULL) {
                    in.nextNull();
                    return null;
                }
                try {
                    return java.lang.Integer.valueOf(in.nextInt());
                } catch (java.lang.NumberFormatException e) {
                    throw new com.google.gson.JsonSyntaxException(e);
                }
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, java.lang.Number value) throws java.io.IOException {
                out.value(value);
            }
        };
        INTEGER = typeAdapter4;
        INTEGER_FACTORY = newFactory(java.lang.Integer.TYPE, java.lang.Integer.class, typeAdapter4);
        com.google.gson.TypeAdapter<java.util.concurrent.atomic.AtomicInteger> typeAdapterNullSafe3 = new com.google.gson.TypeAdapter<java.util.concurrent.atomic.AtomicInteger>() { // from class: com.google.gson.internal.bind.TypeAdapters.8
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method */
            public java.util.concurrent.atomic.AtomicInteger read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                try {
                    return new java.util.concurrent.atomic.AtomicInteger(in.nextInt());
                } catch (java.lang.NumberFormatException e) {
                    throw new com.google.gson.JsonSyntaxException(e);
                }
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, java.util.concurrent.atomic.AtomicInteger value) throws java.io.IOException {
                out.value(value.get());
            }
        }.nullSafe();
        ATOMIC_INTEGER = typeAdapterNullSafe3;
        ATOMIC_INTEGER_FACTORY = newFactory(java.util.concurrent.atomic.AtomicInteger.class, typeAdapterNullSafe3);
        com.google.gson.TypeAdapter<java.util.concurrent.atomic.AtomicBoolean> typeAdapterNullSafe4 = new com.google.gson.TypeAdapter<java.util.concurrent.atomic.AtomicBoolean>() { // from class: com.google.gson.internal.bind.TypeAdapters.9
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method */
            public java.util.concurrent.atomic.AtomicBoolean read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                return new java.util.concurrent.atomic.AtomicBoolean(in.nextBoolean());
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, java.util.concurrent.atomic.AtomicBoolean value) throws java.io.IOException {
                out.value(value.get());
            }
        }.nullSafe();
        ATOMIC_BOOLEAN = typeAdapterNullSafe4;
        ATOMIC_BOOLEAN_FACTORY = newFactory(java.util.concurrent.atomic.AtomicBoolean.class, typeAdapterNullSafe4);
        com.google.gson.TypeAdapter<java.util.concurrent.atomic.AtomicIntegerArray> typeAdapterNullSafe5 = new com.google.gson.TypeAdapter<java.util.concurrent.atomic.AtomicIntegerArray>() { // from class: com.google.gson.internal.bind.TypeAdapters.10
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method */
            public java.util.concurrent.atomic.AtomicIntegerArray read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                java.util.List<java.lang.Integer> list = new java.util.ArrayList<>();
                in.beginArray();
                while (in.hasNext()) {
                    try {
                        int integer = in.nextInt();
                        list.add(java.lang.Integer.valueOf(integer));
                    } catch (java.lang.NumberFormatException e) {
                        throw new com.google.gson.JsonSyntaxException(e);
                    }
                }
                in.endArray();
                int length = list.size();
                java.util.concurrent.atomic.AtomicIntegerArray array = new java.util.concurrent.atomic.AtomicIntegerArray(length);
                for (int i = 0; i < length; i++) {
                    array.set(i, list.get(i).intValue());
                }
                return array;
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, java.util.concurrent.atomic.AtomicIntegerArray value) throws java.io.IOException {
                out.beginArray();
                int length = value.length();
                for (int i = 0; i < length; i++) {
                    out.value(value.get(i));
                }
                out.endArray();
            }
        }.nullSafe();
        ATOMIC_INTEGER_ARRAY = typeAdapterNullSafe5;
        ATOMIC_INTEGER_ARRAY_FACTORY = newFactory(java.util.concurrent.atomic.AtomicIntegerArray.class, typeAdapterNullSafe5);
        LONG = new com.google.gson.TypeAdapter<java.lang.Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.11
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public java.lang.Number read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                if (in.peek() == com.google.gson.stream.JsonToken.NULL) {
                    in.nextNull();
                    return null;
                }
                try {
                    return java.lang.Long.valueOf(in.nextLong());
                } catch (java.lang.NumberFormatException e) {
                    throw new com.google.gson.JsonSyntaxException(e);
                }
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, java.lang.Number value) throws java.io.IOException {
                out.value(value);
            }
        };
        FLOAT = new com.google.gson.TypeAdapter<java.lang.Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.12
            /* JADX WARN: Can't rename method to resolve collision */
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
                out.value(value);
            }
        };
        DOUBLE = new com.google.gson.TypeAdapter<java.lang.Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.13
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public java.lang.Number read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                if (in.peek() == com.google.gson.stream.JsonToken.NULL) {
                    in.nextNull();
                    return null;
                }
                return java.lang.Double.valueOf(in.nextDouble());
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, java.lang.Number value) throws java.io.IOException {
                out.value(value);
            }
        };
        com.google.gson.TypeAdapter<java.lang.Number> typeAdapter5 = new com.google.gson.TypeAdapter<java.lang.Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.14
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public java.lang.Number read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                com.google.gson.stream.JsonToken jsonToken = in.peek();
                int i = com.google.gson.internal.bind.TypeAdapters.AnonymousClass36.$SwitchMap$com$google$gson$stream$JsonToken[jsonToken.ordinal()];
                if (i == 1 || i == 3) {
                    return new com.google.gson.internal.LazilyParsedNumber(in.nextString());
                }
                if (i == 4) {
                    in.nextNull();
                    return null;
                }
                throw new com.google.gson.JsonSyntaxException("Expecting number, got: " + jsonToken);
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, java.lang.Number value) throws java.io.IOException {
                out.value(value);
            }
        };
        NUMBER = typeAdapter5;
        NUMBER_FACTORY = newFactory(java.lang.Number.class, typeAdapter5);
        com.google.gson.TypeAdapter<java.lang.Character> typeAdapter6 = new com.google.gson.TypeAdapter<java.lang.Character>() { // from class: com.google.gson.internal.bind.TypeAdapters.15
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public java.lang.Character read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                if (in.peek() == com.google.gson.stream.JsonToken.NULL) {
                    in.nextNull();
                    return null;
                }
                java.lang.String str = in.nextString();
                if (str.length() != 1) {
                    throw new com.google.gson.JsonSyntaxException("Expecting character, got: " + str);
                }
                return java.lang.Character.valueOf(str.charAt(0));
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, java.lang.Character value) throws java.io.IOException {
                out.value(value == null ? null : java.lang.String.valueOf(value));
            }
        };
        CHARACTER = typeAdapter6;
        CHARACTER_FACTORY = newFactory(java.lang.Character.TYPE, java.lang.Character.class, typeAdapter6);
        com.google.gson.TypeAdapter<java.lang.String> typeAdapter7 = new com.google.gson.TypeAdapter<java.lang.String>() { // from class: com.google.gson.internal.bind.TypeAdapters.16
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method */
            public java.lang.String read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                com.google.gson.stream.JsonToken peek = in.peek();
                if (peek == com.google.gson.stream.JsonToken.NULL) {
                    in.nextNull();
                    return null;
                }
                if (peek == com.google.gson.stream.JsonToken.BOOLEAN) {
                    return java.lang.Boolean.toString(in.nextBoolean());
                }
                return in.nextString();
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, java.lang.String value) throws java.io.IOException {
                out.value(value);
            }
        };
        STRING = typeAdapter7;
        BIG_DECIMAL = new com.google.gson.TypeAdapter<java.math.BigDecimal>() { // from class: com.google.gson.internal.bind.TypeAdapters.17
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method */
            public java.math.BigDecimal read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                if (in.peek() == com.google.gson.stream.JsonToken.NULL) {
                    in.nextNull();
                    return null;
                }
                try {
                    return new java.math.BigDecimal(in.nextString());
                } catch (java.lang.NumberFormatException e) {
                    throw new com.google.gson.JsonSyntaxException(e);
                }
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, java.math.BigDecimal value) throws java.io.IOException {
                out.value(value);
            }
        };
        BIG_INTEGER = new com.google.gson.TypeAdapter<java.math.BigInteger>() { // from class: com.google.gson.internal.bind.TypeAdapters.18
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method */
            public java.math.BigInteger read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                if (in.peek() == com.google.gson.stream.JsonToken.NULL) {
                    in.nextNull();
                    return null;
                }
                try {
                    return new java.math.BigInteger(in.nextString());
                } catch (java.lang.NumberFormatException e) {
                    throw new com.google.gson.JsonSyntaxException(e);
                }
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, java.math.BigInteger value) throws java.io.IOException {
                out.value(value);
            }
        };
        STRING_FACTORY = newFactory(java.lang.String.class, typeAdapter7);
        com.google.gson.TypeAdapter<java.lang.StringBuilder> typeAdapter8 = new com.google.gson.TypeAdapter<java.lang.StringBuilder>() { // from class: com.google.gson.internal.bind.TypeAdapters.19
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method */
            public java.lang.StringBuilder read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                if (in.peek() == com.google.gson.stream.JsonToken.NULL) {
                    in.nextNull();
                    return null;
                }
                return new java.lang.StringBuilder(in.nextString());
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, java.lang.StringBuilder value) throws java.io.IOException {
                out.value(value == null ? null : value.toString());
            }
        };
        STRING_BUILDER = typeAdapter8;
        STRING_BUILDER_FACTORY = newFactory(java.lang.StringBuilder.class, typeAdapter8);
        com.google.gson.TypeAdapter<java.lang.StringBuffer> typeAdapter9 = new com.google.gson.TypeAdapter<java.lang.StringBuffer>() { // from class: com.google.gson.internal.bind.TypeAdapters.20
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method */
            public java.lang.StringBuffer read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                if (in.peek() == com.google.gson.stream.JsonToken.NULL) {
                    in.nextNull();
                    return null;
                }
                return new java.lang.StringBuffer(in.nextString());
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, java.lang.StringBuffer value) throws java.io.IOException {
                out.value(value == null ? null : value.toString());
            }
        };
        STRING_BUFFER = typeAdapter9;
        STRING_BUFFER_FACTORY = newFactory(java.lang.StringBuffer.class, typeAdapter9);
        com.google.gson.TypeAdapter<java.net.URL> typeAdapter10 = new com.google.gson.TypeAdapter<java.net.URL>() { // from class: com.google.gson.internal.bind.TypeAdapters.21
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method */
            public java.net.URL read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                if (in.peek() == com.google.gson.stream.JsonToken.NULL) {
                    in.nextNull();
                    return null;
                }
                java.lang.String nextString = in.nextString();
                if ("null".equals(nextString)) {
                    return null;
                }
                return new java.net.URL(nextString);
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, java.net.URL value) throws java.io.IOException {
                out.value(value == null ? null : value.toExternalForm());
            }
        };
        URL = typeAdapter10;
        URL_FACTORY = newFactory(java.net.URL.class, typeAdapter10);
        com.google.gson.TypeAdapter<java.net.URI> typeAdapter11 = new com.google.gson.TypeAdapter<java.net.URI>() { // from class: com.google.gson.internal.bind.TypeAdapters.22
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method */
            public java.net.URI read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                if (in.peek() == com.google.gson.stream.JsonToken.NULL) {
                    in.nextNull();
                    return null;
                }
                try {
                    java.lang.String nextString = in.nextString();
                    return "null".equals(nextString) ? null : new java.net.URI(nextString);
                } catch (java.net.URISyntaxException e) {
                    throw new com.google.gson.JsonIOException(e);
                }
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, java.net.URI value) throws java.io.IOException {
                out.value(value == null ? null : value.toASCIIString());
            }
        };
        URI = typeAdapter11;
        URI_FACTORY = newFactory(java.net.URI.class, typeAdapter11);
        com.google.gson.TypeAdapter<java.net.InetAddress> typeAdapter12 = new com.google.gson.TypeAdapter<java.net.InetAddress>() { // from class: com.google.gson.internal.bind.TypeAdapters.23
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method */
            public java.net.InetAddress read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                if (in.peek() == com.google.gson.stream.JsonToken.NULL) {
                    in.nextNull();
                    return null;
                }
                return java.net.InetAddress.getByName(in.nextString());
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, java.net.InetAddress value) throws java.io.IOException {
                out.value(value == null ? null : value.getHostAddress());
            }
        };
        INET_ADDRESS = typeAdapter12;
        INET_ADDRESS_FACTORY = newTypeHierarchyFactory(java.net.InetAddress.class, typeAdapter12);
        com.google.gson.TypeAdapter<java.util.UUID> typeAdapter13 = new com.google.gson.TypeAdapter<java.util.UUID>() { // from class: com.google.gson.internal.bind.TypeAdapters.24
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method */
            public java.util.UUID read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                if (in.peek() == com.google.gson.stream.JsonToken.NULL) {
                    in.nextNull();
                    return null;
                }
                return java.util.UUID.fromString(in.nextString());
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, java.util.UUID value) throws java.io.IOException {
                out.value(value == null ? null : value.toString());
            }
        };
        UUID = typeAdapter13;
        UUID_FACTORY = newFactory(java.util.UUID.class, typeAdapter13);
        com.google.gson.TypeAdapter<java.util.Currency> typeAdapterNullSafe6 = new com.google.gson.TypeAdapter<java.util.Currency>() { // from class: com.google.gson.internal.bind.TypeAdapters.25
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method */
            public java.util.Currency read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                return java.util.Currency.getInstance(in.nextString());
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, java.util.Currency value) throws java.io.IOException {
                out.value(value.getCurrencyCode());
            }
        }.nullSafe();
        CURRENCY = typeAdapterNullSafe6;
        CURRENCY_FACTORY = newFactory(java.util.Currency.class, typeAdapterNullSafe6);
        TIMESTAMP_FACTORY = new com.google.gson.TypeAdapterFactory() { // from class: com.google.gson.internal.bind.TypeAdapters.26
            @Override // com.google.gson.TypeAdapterFactory
            public <T> com.google.gson.TypeAdapter<T> create(com.google.gson.Gson gson, com.google.gson.reflect.TypeToken<T> typeToken) {
                if (typeToken.getRawType() != java.sql.Timestamp.class) {
                    return null;
                }
                final com.google.gson.TypeAdapter<T> adapter = gson.getAdapter(java.util.Date.class);
                return (com.google.gson.TypeAdapter<T>) new com.google.gson.TypeAdapter<java.sql.Timestamp>() { // from class: com.google.gson.internal.bind.TypeAdapters.26.1
                    @Override // com.google.gson.TypeAdapter
                    /* renamed from: read, reason: avoid collision after fix types in other method */
                    public java.sql.Timestamp read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                        java.util.Date date = (java.util.Date) adapter.read2(in);
                        if (date != null) {
                            return new java.sql.Timestamp(date.getTime());
                        }
                        return null;
                    }

                    @Override // com.google.gson.TypeAdapter
                    public void write(com.google.gson.stream.JsonWriter out, java.sql.Timestamp value) throws java.io.IOException {
                        adapter.write(out, value);
                    }
                };
            }
        };
        com.google.gson.TypeAdapter<java.util.Calendar> typeAdapter14 = new com.google.gson.TypeAdapter<java.util.Calendar>() { // from class: com.google.gson.internal.bind.TypeAdapters.27
            private static final java.lang.String DAY_OF_MONTH = "dayOfMonth";
            private static final java.lang.String HOUR_OF_DAY = "hourOfDay";
            private static final java.lang.String MINUTE = "minute";
            private static final java.lang.String MONTH = "month";
            private static final java.lang.String SECOND = "second";
            private static final java.lang.String YEAR = "year";

            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method */
            public java.util.Calendar read2(com.google.gson.stream.JsonReader in) throws java.io.IOException, java.lang.NumberFormatException {
                if (in.peek() == com.google.gson.stream.JsonToken.NULL) {
                    in.nextNull();
                    return null;
                }
                in.beginObject();
                int year = 0;
                int month = 0;
                int dayOfMonth = 0;
                int hourOfDay = 0;
                int minute = 0;
                int second = 0;
                while (in.peek() != com.google.gson.stream.JsonToken.END_OBJECT) {
                    java.lang.String name = in.nextName();
                    int value = in.nextInt();
                    if (YEAR.equals(name)) {
                        year = value;
                    } else if (MONTH.equals(name)) {
                        month = value;
                    } else if (DAY_OF_MONTH.equals(name)) {
                        dayOfMonth = value;
                    } else if (HOUR_OF_DAY.equals(name)) {
                        hourOfDay = value;
                    } else if (MINUTE.equals(name)) {
                        minute = value;
                    } else if (SECOND.equals(name)) {
                        second = value;
                    }
                }
                in.endObject();
                return new java.util.GregorianCalendar(year, month, dayOfMonth, hourOfDay, minute, second);
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, java.util.Calendar value) throws java.io.IOException {
                if (value == null) {
                    out.nullValue();
                    return;
                }
                out.beginObject();
                out.name(YEAR);
                out.value(value.get(1));
                out.name(MONTH);
                out.value(value.get(2));
                out.name(DAY_OF_MONTH);
                out.value(value.get(5));
                out.name(HOUR_OF_DAY);
                out.value(value.get(11));
                out.name(MINUTE);
                out.value(value.get(12));
                out.name(SECOND);
                out.value(value.get(13));
                out.endObject();
            }
        };
        CALENDAR = typeAdapter14;
        CALENDAR_FACTORY = newFactoryForMultipleTypes(java.util.Calendar.class, java.util.GregorianCalendar.class, typeAdapter14);
        com.google.gson.TypeAdapter<java.util.Locale> typeAdapter15 = new com.google.gson.TypeAdapter<java.util.Locale>() { // from class: com.google.gson.internal.bind.TypeAdapters.28
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method */
            public java.util.Locale read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                if (in.peek() == com.google.gson.stream.JsonToken.NULL) {
                    in.nextNull();
                    return null;
                }
                java.lang.String locale = in.nextString();
                java.util.StringTokenizer tokenizer = new java.util.StringTokenizer(locale, "_");
                java.lang.String language = null;
                java.lang.String country = null;
                java.lang.String variant = null;
                if (tokenizer.hasMoreElements()) {
                    language = tokenizer.nextToken();
                }
                if (tokenizer.hasMoreElements()) {
                    country = tokenizer.nextToken();
                }
                if (tokenizer.hasMoreElements()) {
                    variant = tokenizer.nextToken();
                }
                if (country == null && variant == null) {
                    return new java.util.Locale(language);
                }
                if (variant == null) {
                    return new java.util.Locale(language, country);
                }
                return new java.util.Locale(language, country, variant);
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, java.util.Locale value) throws java.io.IOException {
                out.value(value == null ? null : value.toString());
            }
        };
        LOCALE = typeAdapter15;
        LOCALE_FACTORY = newFactory(java.util.Locale.class, typeAdapter15);
        com.google.gson.TypeAdapter<com.google.gson.JsonElement> typeAdapter16 = new com.google.gson.TypeAdapter<com.google.gson.JsonElement>() { // from class: com.google.gson.internal.bind.TypeAdapters.29
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public com.google.gson.JsonElement read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
                switch (com.google.gson.internal.bind.TypeAdapters.AnonymousClass36.$SwitchMap$com$google$gson$stream$JsonToken[in.peek().ordinal()]) {
                    case 1:
                        java.lang.String number = in.nextString();
                        return new com.google.gson.JsonPrimitive(new com.google.gson.internal.LazilyParsedNumber(number));
                    case 2:
                        return new com.google.gson.JsonPrimitive(java.lang.Boolean.valueOf(in.nextBoolean()));
                    case 3:
                        return new com.google.gson.JsonPrimitive(in.nextString());
                    case 4:
                        in.nextNull();
                        return com.google.gson.JsonNull.INSTANCE;
                    case 5:
                        com.google.gson.JsonArray array = new com.google.gson.JsonArray();
                        in.beginArray();
                        while (in.hasNext()) {
                            array.add(read2(in));
                        }
                        in.endArray();
                        return array;
                    case 6:
                        com.google.gson.JsonObject object = new com.google.gson.JsonObject();
                        in.beginObject();
                        while (in.hasNext()) {
                            object.add(in.nextName(), read2(in));
                        }
                        in.endObject();
                        return object;
                    default:
                        throw new java.lang.IllegalArgumentException();
                }
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, com.google.gson.JsonElement value) throws java.io.IOException {
                if (value == null || value.isJsonNull()) {
                    out.nullValue();
                    return;
                }
                if (value.isJsonPrimitive()) {
                    com.google.gson.JsonPrimitive primitive = value.getAsJsonPrimitive();
                    if (primitive.isNumber()) {
                        out.value(primitive.getAsNumber());
                        return;
                    } else if (primitive.isBoolean()) {
                        out.value(primitive.getAsBoolean());
                        return;
                    } else {
                        out.value(primitive.getAsString());
                        return;
                    }
                }
                if (value.isJsonArray()) {
                    out.beginArray();
                    java.util.Iterator<com.google.gson.JsonElement> it = value.getAsJsonArray().iterator();
                    while (it.hasNext()) {
                        write(out, it.next());
                    }
                    out.endArray();
                    return;
                }
                if (value.isJsonObject()) {
                    out.beginObject();
                    for (java.util.Map.Entry<java.lang.String, com.google.gson.JsonElement> e : value.getAsJsonObject().entrySet()) {
                        out.name(e.getKey());
                        write(out, e.getValue());
                    }
                    out.endObject();
                    return;
                }
                throw new java.lang.IllegalArgumentException("Couldn't write " + value.getClass());
            }
        };
        JSON_ELEMENT = typeAdapter16;
        JSON_ELEMENT_FACTORY = newTypeHierarchyFactory(com.google.gson.JsonElement.class, typeAdapter16);
        ENUM_FACTORY = new com.google.gson.TypeAdapterFactory() { // from class: com.google.gson.internal.bind.TypeAdapters.30
            @Override // com.google.gson.TypeAdapterFactory
            public <T> com.google.gson.TypeAdapter<T> create(com.google.gson.Gson gson, com.google.gson.reflect.TypeToken<T> typeToken) {
                java.lang.Class<? super T> rawType = typeToken.getRawType();
                if (!java.lang.Enum.class.isAssignableFrom(rawType) || rawType == java.lang.Enum.class) {
                    return null;
                }
                if (!rawType.isEnum()) {
                    rawType = rawType.getSuperclass();
                }
                return new com.google.gson.internal.bind.TypeAdapters.EnumTypeAdapter(rawType);
            }
        };
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$36, reason: invalid class name */
    static /* synthetic */ class AnonymousClass36 {
        static final /* synthetic */ int[] $SwitchMap$com$google$gson$stream$JsonToken;

        static {
            int[] iArr = new int[com.google.gson.stream.JsonToken.values().length];
            $SwitchMap$com$google$gson$stream$JsonToken = iArr;
            try {
                iArr[com.google.gson.stream.JsonToken.NUMBER.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[com.google.gson.stream.JsonToken.BOOLEAN.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[com.google.gson.stream.JsonToken.STRING.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[com.google.gson.stream.JsonToken.NULL.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[com.google.gson.stream.JsonToken.BEGIN_ARRAY.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[com.google.gson.stream.JsonToken.BEGIN_OBJECT.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[com.google.gson.stream.JsonToken.END_DOCUMENT.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[com.google.gson.stream.JsonToken.NAME.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[com.google.gson.stream.JsonToken.END_OBJECT.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[com.google.gson.stream.JsonToken.END_ARRAY.ordinal()] = 10;
            } catch (java.lang.NoSuchFieldError e10) {
            }
        }
    }

    private static final class EnumTypeAdapter<T extends java.lang.Enum<T>> extends com.google.gson.TypeAdapter<T> {
        private final java.util.Map<java.lang.String, T> nameToConstant = new java.util.HashMap();
        private final java.util.Map<T, java.lang.String> constantToName = new java.util.HashMap();

        public EnumTypeAdapter(java.lang.Class<T> classOfT) {
            try {
                for (T constant : classOfT.getEnumConstants()) {
                    java.lang.String name = constant.name();
                    com.google.gson.annotations.SerializedName annotation = (com.google.gson.annotations.SerializedName) classOfT.getField(name).getAnnotation(com.google.gson.annotations.SerializedName.class);
                    if (annotation != null) {
                        name = annotation.value();
                        for (java.lang.String alternate : annotation.alternate()) {
                            this.nameToConstant.put(alternate, constant);
                        }
                    }
                    this.nameToConstant.put(name, constant);
                    this.constantToName.put(constant, name);
                }
            } catch (java.lang.NoSuchFieldException e) {
                throw new java.lang.AssertionError(e);
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public T read2(com.google.gson.stream.JsonReader in) throws java.io.IOException {
            if (in.peek() == com.google.gson.stream.JsonToken.NULL) {
                in.nextNull();
                return null;
            }
            return this.nameToConstant.get(in.nextString());
        }

        @Override // com.google.gson.TypeAdapter
        public void write(com.google.gson.stream.JsonWriter out, T value) throws java.io.IOException {
            out.value(value == null ? null : this.constantToName.get(value));
        }
    }

    public static <TT> com.google.gson.TypeAdapterFactory newFactory(final com.google.gson.reflect.TypeToken<TT> type, final com.google.gson.TypeAdapter<TT> typeAdapter) {
        return new com.google.gson.TypeAdapterFactory() { // from class: com.google.gson.internal.bind.TypeAdapters.31
            @Override // com.google.gson.TypeAdapterFactory
            public <T> com.google.gson.TypeAdapter<T> create(com.google.gson.Gson gson, com.google.gson.reflect.TypeToken<T> typeToken) {
                if (typeToken.equals(type)) {
                    return typeAdapter;
                }
                return null;
            }
        };
    }

    public static <TT> com.google.gson.TypeAdapterFactory newFactory(final java.lang.Class<TT> type, final com.google.gson.TypeAdapter<TT> typeAdapter) {
        return new com.google.gson.TypeAdapterFactory() { // from class: com.google.gson.internal.bind.TypeAdapters.32
            @Override // com.google.gson.TypeAdapterFactory
            public <T> com.google.gson.TypeAdapter<T> create(com.google.gson.Gson gson, com.google.gson.reflect.TypeToken<T> typeToken) {
                if (typeToken.getRawType() == type) {
                    return typeAdapter;
                }
                return null;
            }

            public java.lang.String toString() {
                return "Factory[type=" + type.getName() + ",adapter=" + typeAdapter + "]";
            }
        };
    }

    public static <TT> com.google.gson.TypeAdapterFactory newFactory(final java.lang.Class<TT> unboxed, final java.lang.Class<TT> boxed, final com.google.gson.TypeAdapter<? super TT> typeAdapter) {
        return new com.google.gson.TypeAdapterFactory() { // from class: com.google.gson.internal.bind.TypeAdapters.33
            @Override // com.google.gson.TypeAdapterFactory
            public <T> com.google.gson.TypeAdapter<T> create(com.google.gson.Gson gson, com.google.gson.reflect.TypeToken<T> typeToken) {
                java.lang.Class<? super T> rawType = typeToken.getRawType();
                if (rawType == unboxed || rawType == boxed) {
                    return typeAdapter;
                }
                return null;
            }

            public java.lang.String toString() {
                return "Factory[type=" + boxed.getName() + "+" + unboxed.getName() + ",adapter=" + typeAdapter + "]";
            }
        };
    }

    public static <TT> com.google.gson.TypeAdapterFactory newFactoryForMultipleTypes(final java.lang.Class<TT> base, final java.lang.Class<? extends TT> sub, final com.google.gson.TypeAdapter<? super TT> typeAdapter) {
        return new com.google.gson.TypeAdapterFactory() { // from class: com.google.gson.internal.bind.TypeAdapters.34
            @Override // com.google.gson.TypeAdapterFactory
            public <T> com.google.gson.TypeAdapter<T> create(com.google.gson.Gson gson, com.google.gson.reflect.TypeToken<T> typeToken) {
                java.lang.Class<? super T> rawType = typeToken.getRawType();
                if (rawType == base || rawType == sub) {
                    return typeAdapter;
                }
                return null;
            }

            public java.lang.String toString() {
                return "Factory[type=" + base.getName() + "+" + sub.getName() + ",adapter=" + typeAdapter + "]";
            }
        };
    }

    public static <T1> com.google.gson.TypeAdapterFactory newTypeHierarchyFactory(final java.lang.Class<T1> clazz, final com.google.gson.TypeAdapter<T1> typeAdapter) {
        return new com.google.gson.TypeAdapterFactory() { // from class: com.google.gson.internal.bind.TypeAdapters.35
            @Override // com.google.gson.TypeAdapterFactory
            public <T2> com.google.gson.TypeAdapter<T2> create(com.google.gson.Gson gson, com.google.gson.reflect.TypeToken<T2> typeToken) {
                final java.lang.Class<? super T2> rawType = typeToken.getRawType();
                if (!clazz.isAssignableFrom(rawType)) {
                    return null;
                }
                return (com.google.gson.TypeAdapter<T2>) new com.google.gson.TypeAdapter<T1>() { // from class: com.google.gson.internal.bind.TypeAdapters.35.1
                    @Override // com.google.gson.TypeAdapter
                    public void write(com.google.gson.stream.JsonWriter out, T1 value) throws java.io.IOException {
                        typeAdapter.write(out, value);
                    }

                    @Override // com.google.gson.TypeAdapter
                    /* renamed from: read */
                    public T1 read2(com.google.gson.stream.JsonReader jsonReader) throws java.io.IOException {
                        T1 t1 = (T1) typeAdapter.read2(jsonReader);
                        if (t1 != null && !rawType.isInstance(t1)) {
                            throw new com.google.gson.JsonSyntaxException("Expected a " + rawType.getName() + " but was " + t1.getClass().getName());
                        }
                        return t1;
                    }
                };
            }

            public java.lang.String toString() {
                return "Factory[typeHierarchy=" + clazz.getName() + ",adapter=" + typeAdapter + "]";
            }
        };
    }
}
