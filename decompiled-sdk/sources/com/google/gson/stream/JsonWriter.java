package com.google.gson.stream;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class JsonWriter implements java.io.Closeable, java.io.Flushable {
    private static final java.lang.String[] HTML_SAFE_REPLACEMENT_CHARS;
    private static final java.lang.String[] REPLACEMENT_CHARS = new java.lang.String[com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT];
    private java.lang.String deferredName;
    private boolean htmlSafe;
    private java.lang.String indent;
    private boolean lenient;
    private final java.io.Writer out;
    private java.lang.String separator;
    private boolean serializeNulls;
    private int[] stack = new int[32];
    private int stackSize = 0;

    static {
        for (int i = 0; i <= 31; i++) {
            REPLACEMENT_CHARS[i] = java.lang.String.format("\\u%04x", java.lang.Integer.valueOf(i));
        }
        java.lang.String[] strArr = REPLACEMENT_CHARS;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        java.lang.String[] strArr2 = (java.lang.String[]) strArr.clone();
        HTML_SAFE_REPLACEMENT_CHARS = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public JsonWriter(java.io.Writer out) {
        push(6);
        this.separator = ":";
        this.serializeNulls = true;
        if (out == null) {
            throw new java.lang.NullPointerException("out == null");
        }
        this.out = out;
    }

    public final void setIndent(java.lang.String indent) {
        if (indent.length() == 0) {
            this.indent = null;
            this.separator = ":";
        } else {
            this.indent = indent;
            this.separator = ": ";
        }
    }

    public final void setLenient(boolean lenient) {
        this.lenient = lenient;
    }

    public boolean isLenient() {
        return this.lenient;
    }

    public final void setHtmlSafe(boolean htmlSafe) {
        this.htmlSafe = htmlSafe;
    }

    public final boolean isHtmlSafe() {
        return this.htmlSafe;
    }

    public final void setSerializeNulls(boolean serializeNulls) {
        this.serializeNulls = serializeNulls;
    }

    public final boolean getSerializeNulls() {
        return this.serializeNulls;
    }

    public com.google.gson.stream.JsonWriter beginArray() throws java.io.IOException {
        writeDeferredName();
        return open(1, '[');
    }

    public com.google.gson.stream.JsonWriter endArray() throws java.io.IOException {
        return close(1, 2, ']');
    }

    public com.google.gson.stream.JsonWriter beginObject() throws java.io.IOException {
        writeDeferredName();
        return open(3, '{');
    }

    public com.google.gson.stream.JsonWriter endObject() throws java.io.IOException {
        return close(3, 5, '}');
    }

    private com.google.gson.stream.JsonWriter open(int empty, char openBracket) throws java.io.IOException {
        beforeValue();
        push(empty);
        this.out.write(openBracket);
        return this;
    }

    private com.google.gson.stream.JsonWriter close(int empty, int nonempty, char closeBracket) throws java.io.IOException {
        int context = peek();
        if (context != nonempty && context != empty) {
            throw new java.lang.IllegalStateException("Nesting problem.");
        }
        if (this.deferredName != null) {
            throw new java.lang.IllegalStateException("Dangling name: " + this.deferredName);
        }
        this.stackSize--;
        if (context == nonempty) {
            newline();
        }
        this.out.write(closeBracket);
        return this;
    }

    private void push(int newTop) {
        int i = this.stackSize;
        int[] iArr = this.stack;
        if (i == iArr.length) {
            this.stack = java.util.Arrays.copyOf(iArr, i * 2);
        }
        int[] iArr2 = this.stack;
        int i2 = this.stackSize;
        this.stackSize = i2 + 1;
        iArr2[i2] = newTop;
    }

    private int peek() {
        int i = this.stackSize;
        if (i == 0) {
            throw new java.lang.IllegalStateException("JsonWriter is closed.");
        }
        return this.stack[i - 1];
    }

    private void replaceTop(int topOfStack) {
        this.stack[this.stackSize - 1] = topOfStack;
    }

    public com.google.gson.stream.JsonWriter name(java.lang.String name) throws java.io.IOException {
        if (name == null) {
            throw new java.lang.NullPointerException("name == null");
        }
        if (this.deferredName != null) {
            throw new java.lang.IllegalStateException();
        }
        if (this.stackSize == 0) {
            throw new java.lang.IllegalStateException("JsonWriter is closed.");
        }
        this.deferredName = name;
        return this;
    }

    private void writeDeferredName() throws java.io.IOException {
        if (this.deferredName != null) {
            beforeName();
            string(this.deferredName);
            this.deferredName = null;
        }
    }

    public com.google.gson.stream.JsonWriter value(java.lang.String value) throws java.io.IOException {
        if (value == null) {
            return nullValue();
        }
        writeDeferredName();
        beforeValue();
        string(value);
        return this;
    }

    public com.google.gson.stream.JsonWriter jsonValue(java.lang.String value) throws java.io.IOException {
        if (value == null) {
            return nullValue();
        }
        writeDeferredName();
        beforeValue();
        this.out.append((java.lang.CharSequence) value);
        return this;
    }

    public com.google.gson.stream.JsonWriter nullValue() throws java.io.IOException {
        if (this.deferredName != null) {
            if (this.serializeNulls) {
                writeDeferredName();
            } else {
                this.deferredName = null;
                return this;
            }
        }
        beforeValue();
        this.out.write("null");
        return this;
    }

    public com.google.gson.stream.JsonWriter value(boolean value) throws java.io.IOException {
        writeDeferredName();
        beforeValue();
        this.out.write(value ? "true" : "false");
        return this;
    }

    public com.google.gson.stream.JsonWriter value(java.lang.Boolean value) throws java.io.IOException {
        if (value == null) {
            return nullValue();
        }
        writeDeferredName();
        beforeValue();
        this.out.write(value.booleanValue() ? "true" : "false");
        return this;
    }

    public com.google.gson.stream.JsonWriter value(double value) throws java.io.IOException {
        writeDeferredName();
        if (!this.lenient && (java.lang.Double.isNaN(value) || java.lang.Double.isInfinite(value))) {
            throw new java.lang.IllegalArgumentException("Numeric values must be finite, but was " + value);
        }
        beforeValue();
        this.out.append((java.lang.CharSequence) java.lang.Double.toString(value));
        return this;
    }

    public com.google.gson.stream.JsonWriter value(long value) throws java.io.IOException {
        writeDeferredName();
        beforeValue();
        this.out.write(java.lang.Long.toString(value));
        return this;
    }

    public com.google.gson.stream.JsonWriter value(java.lang.Number value) throws java.io.IOException {
        if (value == null) {
            return nullValue();
        }
        writeDeferredName();
        java.lang.String string = value.toString();
        if (!this.lenient && (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            throw new java.lang.IllegalArgumentException("Numeric values must be finite, but was " + value);
        }
        beforeValue();
        this.out.append((java.lang.CharSequence) string);
        return this;
    }

    public void flush() throws java.io.IOException {
        if (this.stackSize == 0) {
            throw new java.lang.IllegalStateException("JsonWriter is closed.");
        }
        this.out.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        this.out.close();
        int size = this.stackSize;
        if (size > 1 || (size == 1 && this.stack[size - 1] != 7)) {
            throw new java.io.IOException("Incomplete document");
        }
        this.stackSize = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void string(java.lang.String r10) throws java.io.IOException {
        /*
            r9 = this;
            boolean r0 = r9.htmlSafe
            if (r0 == 0) goto L7
            java.lang.String[] r0 = com.google.gson.stream.JsonWriter.HTML_SAFE_REPLACEMENT_CHARS
            goto L9
        L7:
            java.lang.String[] r0 = com.google.gson.stream.JsonWriter.REPLACEMENT_CHARS
        L9:
            java.io.Writer r1 = r9.out
            r2 = 34
            r1.write(r2)
            r1 = 0
            int r3 = r10.length()
            r4 = 0
        L16:
            if (r4 >= r3) goto L45
            char r5 = r10.charAt(r4)
            r6 = 128(0x80, float:1.794E-43)
            if (r5 >= r6) goto L25
            r6 = r0[r5]
            if (r6 != 0) goto L32
            goto L42
        L25:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L2c
            java.lang.String r6 = "\\u2028"
            goto L32
        L2c:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L42
            java.lang.String r6 = "\\u2029"
        L32:
            if (r1 >= r4) goto L3b
            java.io.Writer r7 = r9.out
            int r8 = r4 - r1
            r7.write(r10, r1, r8)
        L3b:
            java.io.Writer r7 = r9.out
            r7.write(r6)
            int r1 = r4 + 1
        L42:
            int r4 = r4 + 1
            goto L16
        L45:
            if (r1 >= r3) goto L4e
            java.io.Writer r4 = r9.out
            int r5 = r3 - r1
            r4.write(r10, r1, r5)
        L4e:
            java.io.Writer r4 = r9.out
            r4.write(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.JsonWriter.string(java.lang.String):void");
    }

    private void newline() throws java.io.IOException {
        if (this.indent == null) {
            return;
        }
        this.out.write(10);
        int size = this.stackSize;
        for (int i = 1; i < size; i++) {
            this.out.write(this.indent);
        }
    }

    private void beforeName() throws java.io.IOException {
        int context = peek();
        if (context == 5) {
            this.out.write(44);
        } else if (context != 3) {
            throw new java.lang.IllegalStateException("Nesting problem.");
        }
        newline();
        replaceTop(4);
    }

    private void beforeValue() throws java.io.IOException {
        int iPeek = peek();
        if (iPeek == 1) {
            replaceTop(2);
            newline();
            return;
        }
        if (iPeek == 2) {
            this.out.append(',');
            newline();
        } else {
            if (iPeek != 4) {
                if (iPeek != 6) {
                    if (iPeek == 7) {
                        if (!this.lenient) {
                            throw new java.lang.IllegalStateException("JSON must have only one top-level value.");
                        }
                    } else {
                        throw new java.lang.IllegalStateException("Nesting problem.");
                    }
                }
                replaceTop(7);
                return;
            }
            this.out.append((java.lang.CharSequence) this.separator);
            replaceTop(5);
        }
    }
}
