package com.google.gson.internal;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Streams {
    private Streams() {
        throw new java.lang.UnsupportedOperationException();
    }

    public static com.google.gson.JsonElement parse(com.google.gson.stream.JsonReader reader) throws com.google.gson.JsonParseException {
        boolean isEmpty = true;
        try {
            reader.peek();
            isEmpty = false;
            return com.google.gson.internal.bind.TypeAdapters.JSON_ELEMENT.read2(reader);
        } catch (com.google.gson.stream.MalformedJsonException e) {
            throw new com.google.gson.JsonSyntaxException(e);
        } catch (java.io.EOFException e2) {
            if (isEmpty) {
                return com.google.gson.JsonNull.INSTANCE;
            }
            throw new com.google.gson.JsonSyntaxException(e2);
        } catch (java.io.IOException e3) {
            throw new com.google.gson.JsonIOException(e3);
        } catch (java.lang.NumberFormatException e4) {
            throw new com.google.gson.JsonSyntaxException(e4);
        }
    }

    public static void write(com.google.gson.JsonElement element, com.google.gson.stream.JsonWriter writer) throws java.io.IOException {
        com.google.gson.internal.bind.TypeAdapters.JSON_ELEMENT.write(writer, element);
    }

    public static java.io.Writer writerForAppendable(java.lang.Appendable appendable) {
        return appendable instanceof java.io.Writer ? (java.io.Writer) appendable : new com.google.gson.internal.Streams.AppendableWriter(appendable);
    }

    private static final class AppendableWriter extends java.io.Writer {
        private final java.lang.Appendable appendable;
        private final com.google.gson.internal.Streams.AppendableWriter.CurrentWrite currentWrite = new com.google.gson.internal.Streams.AppendableWriter.CurrentWrite();

        AppendableWriter(java.lang.Appendable appendable) {
            this.appendable = appendable;
        }

        @Override // java.io.Writer
        public void write(char[] chars, int offset, int length) throws java.io.IOException {
            this.currentWrite.chars = chars;
            this.appendable.append(this.currentWrite, offset, offset + length);
        }

        @Override // java.io.Writer
        public void write(int i) throws java.io.IOException {
            this.appendable.append((char) i);
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        static class CurrentWrite implements java.lang.CharSequence {
            char[] chars;

            CurrentWrite() {
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.chars.length;
            }

            @Override // java.lang.CharSequence
            public char charAt(int i) {
                return this.chars[i];
            }

            @Override // java.lang.CharSequence
            public java.lang.CharSequence subSequence(int start, int end) {
                return new java.lang.String(this.chars, start, end - start);
            }
        }
    }
}
