package com.google.gson.internal.bind;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class JsonTreeReader extends com.google.gson.stream.JsonReader {
    private int[] pathIndices;
    private java.lang.String[] pathNames;
    private java.lang.Object[] stack;
    private int stackSize;
    private static final java.io.Reader UNREADABLE_READER = new java.io.Reader() { // from class: com.google.gson.internal.bind.JsonTreeReader.1
        @Override // java.io.Reader
        public int read(char[] buffer, int offset, int count) throws java.io.IOException {
            throw new java.lang.AssertionError();
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.io.IOException {
            throw new java.lang.AssertionError();
        }
    };
    private static final java.lang.Object SENTINEL_CLOSED = new java.lang.Object();

    public JsonTreeReader(com.google.gson.JsonElement element) {
        super(UNREADABLE_READER);
        this.stack = new java.lang.Object[32];
        this.stackSize = 0;
        this.pathNames = new java.lang.String[32];
        this.pathIndices = new int[32];
        push(element);
    }

    @Override // com.google.gson.stream.JsonReader
    public void beginArray() throws java.io.IOException {
        expect(com.google.gson.stream.JsonToken.BEGIN_ARRAY);
        com.google.gson.JsonArray array = (com.google.gson.JsonArray) peekStack();
        push(array.iterator());
        this.pathIndices[this.stackSize - 1] = 0;
    }

    @Override // com.google.gson.stream.JsonReader
    public void endArray() throws java.io.IOException {
        expect(com.google.gson.stream.JsonToken.END_ARRAY);
        popStack();
        popStack();
        int i = this.stackSize;
        if (i > 0) {
            int[] iArr = this.pathIndices;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public void beginObject() throws java.io.IOException {
        expect(com.google.gson.stream.JsonToken.BEGIN_OBJECT);
        com.google.gson.JsonObject object = (com.google.gson.JsonObject) peekStack();
        push(object.entrySet().iterator());
    }

    @Override // com.google.gson.stream.JsonReader
    public void endObject() throws java.io.IOException {
        expect(com.google.gson.stream.JsonToken.END_OBJECT);
        popStack();
        popStack();
        int i = this.stackSize;
        if (i > 0) {
            int[] iArr = this.pathIndices;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public boolean hasNext() throws java.io.IOException {
        com.google.gson.stream.JsonToken token = peek();
        return (token == com.google.gson.stream.JsonToken.END_OBJECT || token == com.google.gson.stream.JsonToken.END_ARRAY) ? false : true;
    }

    @Override // com.google.gson.stream.JsonReader
    public com.google.gson.stream.JsonToken peek() throws java.io.IOException {
        if (this.stackSize == 0) {
            return com.google.gson.stream.JsonToken.END_DOCUMENT;
        }
        java.lang.Object o = peekStack();
        if (o instanceof java.util.Iterator) {
            boolean isObject = this.stack[this.stackSize - 2] instanceof com.google.gson.JsonObject;
            java.util.Iterator<?> iterator = (java.util.Iterator) o;
            if (!iterator.hasNext()) {
                return isObject ? com.google.gson.stream.JsonToken.END_OBJECT : com.google.gson.stream.JsonToken.END_ARRAY;
            }
            if (isObject) {
                return com.google.gson.stream.JsonToken.NAME;
            }
            push(iterator.next());
            return peek();
        }
        if (o instanceof com.google.gson.JsonObject) {
            return com.google.gson.stream.JsonToken.BEGIN_OBJECT;
        }
        if (o instanceof com.google.gson.JsonArray) {
            return com.google.gson.stream.JsonToken.BEGIN_ARRAY;
        }
        if (o instanceof com.google.gson.JsonPrimitive) {
            com.google.gson.JsonPrimitive primitive = (com.google.gson.JsonPrimitive) o;
            if (primitive.isString()) {
                return com.google.gson.stream.JsonToken.STRING;
            }
            if (primitive.isBoolean()) {
                return com.google.gson.stream.JsonToken.BOOLEAN;
            }
            if (primitive.isNumber()) {
                return com.google.gson.stream.JsonToken.NUMBER;
            }
            throw new java.lang.AssertionError();
        }
        if (o instanceof com.google.gson.JsonNull) {
            return com.google.gson.stream.JsonToken.NULL;
        }
        if (o == SENTINEL_CLOSED) {
            throw new java.lang.IllegalStateException("JsonReader is closed");
        }
        throw new java.lang.AssertionError();
    }

    private java.lang.Object peekStack() {
        return this.stack[this.stackSize - 1];
    }

    private java.lang.Object popStack() {
        java.lang.Object[] objArr = this.stack;
        int i = this.stackSize - 1;
        this.stackSize = i;
        java.lang.Object result = objArr[i];
        objArr[i] = null;
        return result;
    }

    private void expect(com.google.gson.stream.JsonToken expected) throws java.io.IOException {
        if (peek() != expected) {
            throw new java.lang.IllegalStateException("Expected " + expected + " but was " + peek() + locationString());
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public java.lang.String nextName() throws java.io.IOException {
        expect(com.google.gson.stream.JsonToken.NAME);
        java.util.Iterator<?> i = (java.util.Iterator) peekStack();
        java.util.Map.Entry<?, ?> entry = (java.util.Map.Entry) i.next();
        java.lang.String result = (java.lang.String) entry.getKey();
        this.pathNames[this.stackSize - 1] = result;
        push(entry.getValue());
        return result;
    }

    @Override // com.google.gson.stream.JsonReader
    public java.lang.String nextString() throws java.io.IOException {
        com.google.gson.stream.JsonToken token = peek();
        if (token != com.google.gson.stream.JsonToken.STRING && token != com.google.gson.stream.JsonToken.NUMBER) {
            throw new java.lang.IllegalStateException("Expected " + com.google.gson.stream.JsonToken.STRING + " but was " + token + locationString());
        }
        java.lang.String result = ((com.google.gson.JsonPrimitive) popStack()).getAsString();
        int i = this.stackSize;
        if (i > 0) {
            int[] iArr = this.pathIndices;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return result;
    }

    @Override // com.google.gson.stream.JsonReader
    public boolean nextBoolean() throws java.io.IOException {
        expect(com.google.gson.stream.JsonToken.BOOLEAN);
        boolean result = ((com.google.gson.JsonPrimitive) popStack()).getAsBoolean();
        int i = this.stackSize;
        if (i > 0) {
            int[] iArr = this.pathIndices;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return result;
    }

    @Override // com.google.gson.stream.JsonReader
    public void nextNull() throws java.io.IOException {
        expect(com.google.gson.stream.JsonToken.NULL);
        popStack();
        int i = this.stackSize;
        if (i > 0) {
            int[] iArr = this.pathIndices;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public double nextDouble() throws java.io.IOException {
        com.google.gson.stream.JsonToken token = peek();
        if (token != com.google.gson.stream.JsonToken.NUMBER && token != com.google.gson.stream.JsonToken.STRING) {
            throw new java.lang.IllegalStateException("Expected " + com.google.gson.stream.JsonToken.NUMBER + " but was " + token + locationString());
        }
        double result = ((com.google.gson.JsonPrimitive) peekStack()).getAsDouble();
        if (!isLenient() && (java.lang.Double.isNaN(result) || java.lang.Double.isInfinite(result))) {
            throw new java.lang.NumberFormatException("JSON forbids NaN and infinities: " + result);
        }
        popStack();
        int i = this.stackSize;
        if (i > 0) {
            int[] iArr = this.pathIndices;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return result;
    }

    @Override // com.google.gson.stream.JsonReader
    public long nextLong() throws java.io.IOException {
        com.google.gson.stream.JsonToken token = peek();
        if (token != com.google.gson.stream.JsonToken.NUMBER && token != com.google.gson.stream.JsonToken.STRING) {
            throw new java.lang.IllegalStateException("Expected " + com.google.gson.stream.JsonToken.NUMBER + " but was " + token + locationString());
        }
        long result = ((com.google.gson.JsonPrimitive) peekStack()).getAsLong();
        popStack();
        int i = this.stackSize;
        if (i > 0) {
            int[] iArr = this.pathIndices;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return result;
    }

    @Override // com.google.gson.stream.JsonReader
    public int nextInt() throws java.io.IOException {
        com.google.gson.stream.JsonToken token = peek();
        if (token != com.google.gson.stream.JsonToken.NUMBER && token != com.google.gson.stream.JsonToken.STRING) {
            throw new java.lang.IllegalStateException("Expected " + com.google.gson.stream.JsonToken.NUMBER + " but was " + token + locationString());
        }
        int result = ((com.google.gson.JsonPrimitive) peekStack()).getAsInt();
        popStack();
        int i = this.stackSize;
        if (i > 0) {
            int[] iArr = this.pathIndices;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return result;
    }

    @Override // com.google.gson.stream.JsonReader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        this.stack = new java.lang.Object[]{SENTINEL_CLOSED};
        this.stackSize = 1;
    }

    @Override // com.google.gson.stream.JsonReader
    public void skipValue() throws java.io.IOException {
        if (peek() == com.google.gson.stream.JsonToken.NAME) {
            nextName();
            this.pathNames[this.stackSize - 2] = "null";
        } else {
            popStack();
            int i = this.stackSize;
            if (i > 0) {
                this.pathNames[i - 1] = "null";
            }
        }
        int i2 = this.stackSize;
        if (i2 > 0) {
            int[] iArr = this.pathIndices;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    @Override // com.google.gson.stream.JsonReader
    public java.lang.String toString() {
        return getClass().getSimpleName();
    }

    public void promoteNameToValue() throws java.io.IOException {
        expect(com.google.gson.stream.JsonToken.NAME);
        java.util.Iterator<?> i = (java.util.Iterator) peekStack();
        java.util.Map.Entry<?, ?> entry = (java.util.Map.Entry) i.next();
        push(entry.getValue());
        push(new com.google.gson.JsonPrimitive((java.lang.String) entry.getKey()));
    }

    private void push(java.lang.Object newTop) {
        int i = this.stackSize;
        java.lang.Object[] objArr = this.stack;
        if (i == objArr.length) {
            int newLength = i * 2;
            this.stack = java.util.Arrays.copyOf(objArr, newLength);
            this.pathIndices = java.util.Arrays.copyOf(this.pathIndices, newLength);
            this.pathNames = (java.lang.String[]) java.util.Arrays.copyOf(this.pathNames, newLength);
        }
        java.lang.Object[] objArr2 = this.stack;
        int i2 = this.stackSize;
        this.stackSize = i2 + 1;
        objArr2[i2] = newTop;
    }

    @Override // com.google.gson.stream.JsonReader
    public java.lang.String getPath() {
        java.lang.StringBuilder result = new java.lang.StringBuilder().append('$');
        int i = 0;
        while (i < this.stackSize) {
            java.lang.Object[] objArr = this.stack;
            if (objArr[i] instanceof com.google.gson.JsonArray) {
                i++;
                if (objArr[i] instanceof java.util.Iterator) {
                    result.append('[').append(this.pathIndices[i]).append(']');
                }
            } else if (objArr[i] instanceof com.google.gson.JsonObject) {
                i++;
                if (objArr[i] instanceof java.util.Iterator) {
                    result.append('.');
                    java.lang.String[] strArr = this.pathNames;
                    if (strArr[i] != null) {
                        result.append(strArr[i]);
                    }
                }
            }
            i++;
        }
        return result.toString();
    }

    private java.lang.String locationString() {
        return " at path " + getPath();
    }
}
