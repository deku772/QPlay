package com.google.gson;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class JsonParser {
    @java.lang.Deprecated
    public JsonParser() {
    }

    public static com.google.gson.JsonElement parseString(java.lang.String json) throws com.google.gson.JsonSyntaxException {
        return parseReader(new java.io.StringReader(json));
    }

    public static com.google.gson.JsonElement parseReader(java.io.Reader reader) throws com.google.gson.JsonSyntaxException, com.google.gson.JsonIOException {
        try {
            com.google.gson.stream.JsonReader jsonReader = new com.google.gson.stream.JsonReader(reader);
            com.google.gson.JsonElement element = parseReader(jsonReader);
            if (!element.isJsonNull() && jsonReader.peek() != com.google.gson.stream.JsonToken.END_DOCUMENT) {
                throw new com.google.gson.JsonSyntaxException("Did not consume the entire document.");
            }
            return element;
        } catch (com.google.gson.stream.MalformedJsonException e) {
            throw new com.google.gson.JsonSyntaxException(e);
        } catch (java.io.IOException e2) {
            throw new com.google.gson.JsonIOException(e2);
        } catch (java.lang.NumberFormatException e3) {
            throw new com.google.gson.JsonSyntaxException(e3);
        }
    }

    public static com.google.gson.JsonElement parseReader(com.google.gson.stream.JsonReader reader) throws com.google.gson.JsonSyntaxException, com.google.gson.JsonIOException {
        boolean lenient = reader.isLenient();
        reader.setLenient(true);
        try {
            try {
                return com.google.gson.internal.Streams.parse(reader);
            } catch (java.lang.OutOfMemoryError e) {
                throw new com.google.gson.JsonParseException("Failed parsing JSON source: " + reader + " to Json", e);
            } catch (java.lang.StackOverflowError e2) {
                throw new com.google.gson.JsonParseException("Failed parsing JSON source: " + reader + " to Json", e2);
            }
        } finally {
            reader.setLenient(lenient);
        }
    }

    @java.lang.Deprecated
    public com.google.gson.JsonElement parse(java.lang.String json) throws com.google.gson.JsonSyntaxException {
        return parseString(json);
    }

    @java.lang.Deprecated
    public com.google.gson.JsonElement parse(java.io.Reader json) throws com.google.gson.JsonSyntaxException, com.google.gson.JsonIOException {
        return parseReader(json);
    }

    @java.lang.Deprecated
    public com.google.gson.JsonElement parse(com.google.gson.stream.JsonReader json) throws com.google.gson.JsonSyntaxException, com.google.gson.JsonIOException {
        return parseReader(json);
    }
}
