package com.google.common.io;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class CharStreams {
    private static final int DEFAULT_BUF_SIZE = 2048;

    static java.nio.CharBuffer createBuffer() {
        return java.nio.CharBuffer.allocate(DEFAULT_BUF_SIZE);
    }

    private CharStreams() {
    }

    public static long copy(java.lang.Readable from, java.lang.Appendable to) throws java.io.IOException {
        if (from instanceof java.io.Reader) {
            if (to instanceof java.lang.StringBuilder) {
                return copyReaderToBuilder((java.io.Reader) from, (java.lang.StringBuilder) to);
            }
            return copyReaderToWriter((java.io.Reader) from, asWriter(to));
        }
        com.google.common.base.Preconditions.checkNotNull(from);
        com.google.common.base.Preconditions.checkNotNull(to);
        long total = 0;
        java.nio.CharBuffer buf = createBuffer();
        while (from.read(buf) != -1) {
            com.google.common.io.Java8Compatibility.flip(buf);
            to.append(buf);
            total += buf.remaining();
            com.google.common.io.Java8Compatibility.clear(buf);
        }
        return total;
    }

    static long copyReaderToBuilder(java.io.Reader from, java.lang.StringBuilder to) throws java.io.IOException {
        com.google.common.base.Preconditions.checkNotNull(from);
        com.google.common.base.Preconditions.checkNotNull(to);
        char[] buf = new char[DEFAULT_BUF_SIZE];
        long total = 0;
        while (true) {
            int nRead = from.read(buf);
            if (nRead != -1) {
                to.append(buf, 0, nRead);
                total += nRead;
            } else {
                return total;
            }
        }
    }

    static long copyReaderToWriter(java.io.Reader from, java.io.Writer to) throws java.io.IOException {
        com.google.common.base.Preconditions.checkNotNull(from);
        com.google.common.base.Preconditions.checkNotNull(to);
        char[] buf = new char[DEFAULT_BUF_SIZE];
        long total = 0;
        while (true) {
            int nRead = from.read(buf);
            if (nRead != -1) {
                to.write(buf, 0, nRead);
                total += nRead;
            } else {
                return total;
            }
        }
    }

    public static java.lang.String toString(java.lang.Readable r) throws java.io.IOException {
        return toStringBuilder(r).toString();
    }

    private static java.lang.StringBuilder toStringBuilder(java.lang.Readable r) throws java.io.IOException {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        if (r instanceof java.io.Reader) {
            copyReaderToBuilder((java.io.Reader) r, sb);
        } else {
            copy(r, sb);
        }
        return sb;
    }

    public static java.util.List<java.lang.String> readLines(java.lang.Readable r) throws java.io.IOException {
        java.util.List<java.lang.String> result = new java.util.ArrayList<>();
        com.google.common.io.LineReader lineReader = new com.google.common.io.LineReader(r);
        while (true) {
            java.lang.String line = lineReader.readLine();
            if (line != null) {
                result.add(line);
            } else {
                return result;
            }
        }
    }

    public static <T> T readLines(java.lang.Readable readable, com.google.common.io.LineProcessor<T> processor) throws java.io.IOException {
        java.lang.String line;
        com.google.common.base.Preconditions.checkNotNull(readable);
        com.google.common.base.Preconditions.checkNotNull(processor);
        com.google.common.io.LineReader lineReader = new com.google.common.io.LineReader(readable);
        do {
            line = lineReader.readLine();
            if (line == null) {
                break;
            }
        } while (processor.processLine(line));
        return processor.getResult();
    }

    public static long exhaust(java.lang.Readable readable) throws java.io.IOException {
        long total = 0;
        java.nio.CharBuffer buf = createBuffer();
        while (true) {
            long read = readable.read(buf);
            if (read != -1) {
                total += read;
                com.google.common.io.Java8Compatibility.clear(buf);
            } else {
                return total;
            }
        }
    }

    public static void skipFully(java.io.Reader reader, long n) throws java.io.IOException {
        com.google.common.base.Preconditions.checkNotNull(reader);
        while (n > 0) {
            long amt = reader.skip(n);
            if (amt == 0) {
                throw new java.io.EOFException();
            }
            n -= amt;
        }
    }

    public static java.io.Writer nullWriter() {
        return com.google.common.io.CharStreams.NullWriter.INSTANCE;
    }

    private static final class NullWriter extends java.io.Writer {
        private static final com.google.common.io.CharStreams.NullWriter INSTANCE = new com.google.common.io.CharStreams.NullWriter();

        private NullWriter() {
        }

        @Override // java.io.Writer
        public void write(int c) {
        }

        @Override // java.io.Writer
        public void write(char[] cbuf) {
            com.google.common.base.Preconditions.checkNotNull(cbuf);
        }

        @Override // java.io.Writer
        public void write(char[] cbuf, int off, int len) {
            com.google.common.base.Preconditions.checkPositionIndexes(off, off + len, cbuf.length);
        }

        @Override // java.io.Writer
        public void write(java.lang.String str) {
            com.google.common.base.Preconditions.checkNotNull(str);
        }

        @Override // java.io.Writer
        public void write(java.lang.String str, int off, int len) {
            com.google.common.base.Preconditions.checkPositionIndexes(off, off + len, str.length());
        }

        @Override // java.io.Writer, java.lang.Appendable
        public java.io.Writer append(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.CharSequence csq) {
            return this;
        }

        @Override // java.io.Writer, java.lang.Appendable
        public java.io.Writer append(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.CharSequence csq, int start, int end) {
            com.google.common.base.Preconditions.checkPositionIndexes(start, end, csq == null ? "null".length() : csq.length());
            return this;
        }

        @Override // java.io.Writer, java.lang.Appendable
        public java.io.Writer append(char c) {
            return this;
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        public java.lang.String toString() {
            return "CharStreams.nullWriter()";
        }
    }

    public static java.io.Writer asWriter(java.lang.Appendable target) {
        if (target instanceof java.io.Writer) {
            return (java.io.Writer) target;
        }
        return new com.google.common.io.AppendableWriter(target);
    }
}
