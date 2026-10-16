package com.google.gson.internal.bind;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class JsonTreeWriter extends com.google.gson.stream.JsonWriter {
    private java.lang.String pendingName;
    private com.google.gson.JsonElement product;
    private final java.util.List<com.google.gson.JsonElement> stack;
    private static final java.io.Writer UNWRITABLE_WRITER = new java.io.Writer() { // from class: com.google.gson.internal.bind.JsonTreeWriter.1
        @Override // java.io.Writer
        public void write(char[] buffer, int offset, int counter) {
            throw new java.lang.AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() throws java.io.IOException {
            throw new java.lang.AssertionError();
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.io.IOException {
            throw new java.lang.AssertionError();
        }
    };
    private static final com.google.gson.JsonPrimitive SENTINEL_CLOSED = new com.google.gson.JsonPrimitive("closed");

    public JsonTreeWriter() {
        super(UNWRITABLE_WRITER);
        this.stack = new java.util.ArrayList();
        this.product = com.google.gson.JsonNull.INSTANCE;
    }

    public com.google.gson.JsonElement get() {
        if (!this.stack.isEmpty()) {
            throw new java.lang.IllegalStateException("Expected one JSON element but was " + this.stack);
        }
        return this.product;
    }

    private com.google.gson.JsonElement peek() {
        return this.stack.get(r0.size() - 1);
    }

    private void put(com.google.gson.JsonElement value) {
        if (this.pendingName != null) {
            if (!value.isJsonNull() || getSerializeNulls()) {
                com.google.gson.JsonObject object = (com.google.gson.JsonObject) peek();
                object.add(this.pendingName, value);
            }
            this.pendingName = null;
            return;
        }
        if (this.stack.isEmpty()) {
            this.product = value;
            return;
        }
        com.google.gson.JsonElement element = peek();
        if (element instanceof com.google.gson.JsonArray) {
            ((com.google.gson.JsonArray) element).add(value);
            return;
        }
        throw new java.lang.IllegalStateException();
    }

    @Override // com.google.gson.stream.JsonWriter
    public com.google.gson.stream.JsonWriter beginArray() throws java.io.IOException {
        com.google.gson.JsonArray array = new com.google.gson.JsonArray();
        put(array);
        this.stack.add(array);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public com.google.gson.stream.JsonWriter endArray() throws java.io.IOException {
        if (this.stack.isEmpty() || this.pendingName != null) {
            throw new java.lang.IllegalStateException();
        }
        com.google.gson.JsonElement element = peek();
        if (element instanceof com.google.gson.JsonArray) {
            this.stack.remove(r1.size() - 1);
            return this;
        }
        throw new java.lang.IllegalStateException();
    }

    @Override // com.google.gson.stream.JsonWriter
    public com.google.gson.stream.JsonWriter beginObject() throws java.io.IOException {
        com.google.gson.JsonObject object = new com.google.gson.JsonObject();
        put(object);
        this.stack.add(object);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public com.google.gson.stream.JsonWriter endObject() throws java.io.IOException {
        if (this.stack.isEmpty() || this.pendingName != null) {
            throw new java.lang.IllegalStateException();
        }
        com.google.gson.JsonElement element = peek();
        if (element instanceof com.google.gson.JsonObject) {
            this.stack.remove(r1.size() - 1);
            return this;
        }
        throw new java.lang.IllegalStateException();
    }

    @Override // com.google.gson.stream.JsonWriter
    public com.google.gson.stream.JsonWriter name(java.lang.String name) throws java.io.IOException {
        if (this.stack.isEmpty() || this.pendingName != null) {
            throw new java.lang.IllegalStateException();
        }
        com.google.gson.JsonElement element = peek();
        if (element instanceof com.google.gson.JsonObject) {
            this.pendingName = name;
            return this;
        }
        throw new java.lang.IllegalStateException();
    }

    @Override // com.google.gson.stream.JsonWriter
    public com.google.gson.stream.JsonWriter value(java.lang.String value) throws java.io.IOException {
        if (value == null) {
            return nullValue();
        }
        put(new com.google.gson.JsonPrimitive(value));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public com.google.gson.stream.JsonWriter nullValue() throws java.io.IOException {
        put(com.google.gson.JsonNull.INSTANCE);
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public com.google.gson.stream.JsonWriter value(boolean value) throws java.io.IOException {
        put(new com.google.gson.JsonPrimitive(java.lang.Boolean.valueOf(value)));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public com.google.gson.stream.JsonWriter value(java.lang.Boolean value) throws java.io.IOException {
        if (value == null) {
            return nullValue();
        }
        put(new com.google.gson.JsonPrimitive(value));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public com.google.gson.stream.JsonWriter value(double value) throws java.io.IOException {
        if (!isLenient() && (java.lang.Double.isNaN(value) || java.lang.Double.isInfinite(value))) {
            throw new java.lang.IllegalArgumentException("JSON forbids NaN and infinities: " + value);
        }
        put(new com.google.gson.JsonPrimitive(java.lang.Double.valueOf(value)));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public com.google.gson.stream.JsonWriter value(long value) throws java.io.IOException {
        put(new com.google.gson.JsonPrimitive(java.lang.Long.valueOf(value)));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter
    public com.google.gson.stream.JsonWriter value(java.lang.Number value) throws java.io.IOException {
        if (value == null) {
            return nullValue();
        }
        if (!isLenient()) {
            double d = value.doubleValue();
            if (java.lang.Double.isNaN(d) || java.lang.Double.isInfinite(d)) {
                throw new java.lang.IllegalArgumentException("JSON forbids NaN and infinities: " + value);
            }
        }
        put(new com.google.gson.JsonPrimitive(value));
        return this;
    }

    @Override // com.google.gson.stream.JsonWriter, java.io.Flushable
    public void flush() throws java.io.IOException {
    }

    @Override // com.google.gson.stream.JsonWriter, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        if (!this.stack.isEmpty()) {
            throw new java.io.IOException("Incomplete document");
        }
        this.stack.add(SENTINEL_CLOSED);
    }
}
