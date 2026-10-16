package com.google.gson;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class TypeAdapter<T> {
    /* renamed from: read */
    public abstract T read2(com.google.gson.stream.JsonReader jsonReader) throws java.io.IOException;

    public abstract void write(com.google.gson.stream.JsonWriter jsonWriter, T t) throws java.io.IOException;

    public final void toJson(java.io.Writer out, T value) throws java.io.IOException {
        com.google.gson.stream.JsonWriter writer = new com.google.gson.stream.JsonWriter(out);
        write(writer, value);
    }

    public final com.google.gson.TypeAdapter<T> nullSafe() {
        return new com.google.gson.TypeAdapter<T>() { // from class: com.google.gson.TypeAdapter.1
            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter out, T value) throws java.io.IOException {
                if (value == null) {
                    out.nullValue();
                } else {
                    com.google.gson.TypeAdapter.this.write(out, value);
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public T read2(com.google.gson.stream.JsonReader jsonReader) throws java.io.IOException {
                if (jsonReader.peek() == com.google.gson.stream.JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                return (T) com.google.gson.TypeAdapter.this.read2(jsonReader);
            }
        };
    }

    public final java.lang.String toJson(T value) {
        java.io.StringWriter stringWriter = new java.io.StringWriter();
        try {
            toJson(stringWriter, value);
            return stringWriter.toString();
        } catch (java.io.IOException e) {
            throw new java.lang.AssertionError(e);
        }
    }

    public final com.google.gson.JsonElement toJsonTree(T value) {
        try {
            com.google.gson.internal.bind.JsonTreeWriter jsonWriter = new com.google.gson.internal.bind.JsonTreeWriter();
            write(jsonWriter, value);
            return jsonWriter.get();
        } catch (java.io.IOException e) {
            throw new com.google.gson.JsonIOException(e);
        }
    }

    public final T fromJson(java.io.Reader in) throws java.io.IOException {
        com.google.gson.stream.JsonReader reader = new com.google.gson.stream.JsonReader(in);
        return read2(reader);
    }

    public final T fromJson(java.lang.String json) throws java.io.IOException {
        return fromJson(new java.io.StringReader(json));
    }

    public final T fromJsonTree(com.google.gson.JsonElement jsonTree) {
        try {
            com.google.gson.stream.JsonReader jsonReader = new com.google.gson.internal.bind.JsonTreeReader(jsonTree);
            return read2(jsonReader);
        } catch (java.io.IOException e) {
            throw new com.google.gson.JsonIOException(e);
        }
    }
}
