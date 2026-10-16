package com.google.common.io;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class CharSource {
    public abstract java.io.Reader openStream() throws java.io.IOException;

    protected CharSource() {
    }

    public com.google.common.io.ByteSource asByteSource(java.nio.charset.Charset charset) {
        return new com.google.common.io.CharSource.AsByteSource(charset);
    }

    public java.io.BufferedReader openBufferedStream() throws java.io.IOException {
        java.io.Reader reader = openStream();
        if (reader instanceof java.io.BufferedReader) {
            return (java.io.BufferedReader) reader;
        }
        return new java.io.BufferedReader(reader);
    }

    public com.google.common.base.Optional<java.lang.Long> lengthIfKnown() {
        return com.google.common.base.Optional.absent();
    }

    public long length() throws java.lang.Throwable {
        com.google.common.base.Optional<java.lang.Long> lengthIfKnown = lengthIfKnown();
        if (lengthIfKnown.isPresent()) {
            return lengthIfKnown.get().longValue();
        }
        com.google.common.io.Closer closer = com.google.common.io.Closer.create();
        try {
            java.io.Reader reader = (java.io.Reader) closer.register(openStream());
            return countBySkipping(reader);
        } finally {
        }
    }

    private long countBySkipping(java.io.Reader reader) throws java.io.IOException {
        long count = 0;
        while (true) {
            long read = reader.skip(Long.MAX_VALUE);
            if (read != 0) {
                count += read;
            } else {
                return count;
            }
        }
    }

    public long copyTo(java.lang.Appendable appendable) throws java.lang.Throwable {
        com.google.common.base.Preconditions.checkNotNull(appendable);
        com.google.common.io.Closer closer = com.google.common.io.Closer.create();
        try {
            java.io.Reader reader = (java.io.Reader) closer.register(openStream());
            return com.google.common.io.CharStreams.copy(reader, appendable);
        } finally {
        }
    }

    public long copyTo(com.google.common.io.CharSink sink) throws java.lang.Throwable {
        com.google.common.base.Preconditions.checkNotNull(sink);
        com.google.common.io.Closer closer = com.google.common.io.Closer.create();
        try {
            java.io.Reader reader = (java.io.Reader) closer.register(openStream());
            java.io.Writer writer = (java.io.Writer) closer.register(sink.openStream());
            return com.google.common.io.CharStreams.copy(reader, writer);
        } finally {
        }
    }

    public java.lang.String read() throws java.lang.Throwable {
        com.google.common.io.Closer closer = com.google.common.io.Closer.create();
        try {
            java.io.Reader reader = (java.io.Reader) closer.register(openStream());
            return com.google.common.io.CharStreams.toString(reader);
        } finally {
        }
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public java.lang.String readFirstLine() throws java.lang.Throwable {
        com.google.common.io.Closer closer = com.google.common.io.Closer.create();
        try {
            java.io.BufferedReader reader = (java.io.BufferedReader) closer.register(openBufferedStream());
            return reader.readLine();
        } finally {
        }
    }

    public com.google.common.collect.ImmutableList<java.lang.String> readLines() throws java.lang.Throwable {
        com.google.common.io.Closer closer = com.google.common.io.Closer.create();
        try {
            java.io.BufferedReader reader = (java.io.BufferedReader) closer.register(openBufferedStream());
            java.util.List<java.lang.String> result = com.google.common.collect.Lists.newArrayList();
            while (true) {
                java.lang.String line = reader.readLine();
                if (line != null) {
                    result.add(line);
                } else {
                    return com.google.common.collect.ImmutableList.copyOf((java.util.Collection) result);
                }
            }
        } finally {
        }
    }

    public <T> T readLines(com.google.common.io.LineProcessor<T> lineProcessor) throws java.lang.Throwable {
        com.google.common.base.Preconditions.checkNotNull(lineProcessor);
        try {
            return (T) com.google.common.io.CharStreams.readLines((java.io.Reader) com.google.common.io.Closer.create().register(openStream()), lineProcessor);
        } finally {
        }
    }

    public boolean isEmpty() throws java.lang.Throwable {
        com.google.common.base.Optional<java.lang.Long> lengthIfKnown = lengthIfKnown();
        if (lengthIfKnown.isPresent()) {
            return lengthIfKnown.get().longValue() == 0;
        }
        com.google.common.io.Closer closer = com.google.common.io.Closer.create();
        try {
            java.io.Reader reader = (java.io.Reader) closer.register(openStream());
            return reader.read() == -1;
        } catch (java.lang.Throwable e) {
            try {
                throw closer.rethrow(e);
            } finally {
                closer.close();
            }
        }
    }

    public static com.google.common.io.CharSource concat(java.lang.Iterable<? extends com.google.common.io.CharSource> sources) {
        return new com.google.common.io.CharSource.ConcatenatedCharSource(sources);
    }

    public static com.google.common.io.CharSource concat(java.util.Iterator<? extends com.google.common.io.CharSource> sources) {
        return concat(com.google.common.collect.ImmutableList.copyOf(sources));
    }

    public static com.google.common.io.CharSource concat(com.google.common.io.CharSource... sources) {
        return concat(com.google.common.collect.ImmutableList.copyOf(sources));
    }

    public static com.google.common.io.CharSource wrap(java.lang.CharSequence charSequence) {
        if (charSequence instanceof java.lang.String) {
            return new com.google.common.io.CharSource.StringCharSource((java.lang.String) charSequence);
        }
        return new com.google.common.io.CharSource.CharSequenceCharSource(charSequence);
    }

    public static com.google.common.io.CharSource empty() {
        return com.google.common.io.CharSource.EmptyCharSource.INSTANCE;
    }

    private final class AsByteSource extends com.google.common.io.ByteSource {
        final java.nio.charset.Charset charset;

        AsByteSource(java.nio.charset.Charset charset) {
            this.charset = (java.nio.charset.Charset) com.google.common.base.Preconditions.checkNotNull(charset);
        }

        @Override // com.google.common.io.ByteSource
        public com.google.common.io.CharSource asCharSource(java.nio.charset.Charset charset) {
            if (charset.equals(this.charset)) {
                return com.google.common.io.CharSource.this;
            }
            return super.asCharSource(charset);
        }

        @Override // com.google.common.io.ByteSource
        public java.io.InputStream openStream() throws java.io.IOException {
            return new com.google.common.io.ReaderInputStream(com.google.common.io.CharSource.this.openStream(), this.charset, 8192);
        }

        public java.lang.String toString() {
            java.lang.String string = com.google.common.io.CharSource.this.toString();
            java.lang.String strValueOf = java.lang.String.valueOf(this.charset);
            return new java.lang.StringBuilder(java.lang.String.valueOf(string).length() + 15 + java.lang.String.valueOf(strValueOf).length()).append(string).append(".asByteSource(").append(strValueOf).append(")").toString();
        }
    }

    private static class CharSequenceCharSource extends com.google.common.io.CharSource {
        private static final com.google.common.base.Splitter LINE_SPLITTER = com.google.common.base.Splitter.onPattern("\r\n|\n|\r");
        protected final java.lang.CharSequence seq;

        protected CharSequenceCharSource(java.lang.CharSequence seq) {
            this.seq = (java.lang.CharSequence) com.google.common.base.Preconditions.checkNotNull(seq);
        }

        @Override // com.google.common.io.CharSource
        public java.io.Reader openStream() {
            return new com.google.common.io.CharSequenceReader(this.seq);
        }

        @Override // com.google.common.io.CharSource
        public java.lang.String read() {
            return this.seq.toString();
        }

        @Override // com.google.common.io.CharSource
        public boolean isEmpty() {
            return this.seq.length() == 0;
        }

        @Override // com.google.common.io.CharSource
        public long length() {
            return this.seq.length();
        }

        @Override // com.google.common.io.CharSource
        public com.google.common.base.Optional<java.lang.Long> lengthIfKnown() {
            return com.google.common.base.Optional.of(java.lang.Long.valueOf(this.seq.length()));
        }

        private java.util.Iterator<java.lang.String> linesIterator() {
            return new com.google.common.collect.AbstractIterator<java.lang.String>() { // from class: com.google.common.io.CharSource.CharSequenceCharSource.1
                java.util.Iterator<java.lang.String> lines;

                {
                    this.lines = com.google.common.io.CharSource.CharSequenceCharSource.LINE_SPLITTER.split(com.google.common.io.CharSource.CharSequenceCharSource.this.seq).iterator();
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.AbstractIterator
                public java.lang.String computeNext() {
                    if (this.lines.hasNext()) {
                        java.lang.String next = this.lines.next();
                        if (this.lines.hasNext() || !next.isEmpty()) {
                            return next;
                        }
                    }
                    return endOfData();
                }
            };
        }

        @Override // com.google.common.io.CharSource
        public java.lang.String readFirstLine() {
            java.util.Iterator<java.lang.String> lines = linesIterator();
            if (lines.hasNext()) {
                return lines.next();
            }
            return null;
        }

        @Override // com.google.common.io.CharSource
        public com.google.common.collect.ImmutableList<java.lang.String> readLines() {
            return com.google.common.collect.ImmutableList.copyOf(linesIterator());
        }

        @Override // com.google.common.io.CharSource
        public <T> T readLines(com.google.common.io.LineProcessor<T> processor) throws java.io.IOException {
            java.util.Iterator<java.lang.String> lines = linesIterator();
            while (lines.hasNext() && processor.processLine(lines.next())) {
            }
            return processor.getResult();
        }

        public java.lang.String toString() {
            java.lang.String strTruncate = com.google.common.base.Ascii.truncate(this.seq, 30, "...");
            return new java.lang.StringBuilder(java.lang.String.valueOf(strTruncate).length() + 17).append("CharSource.wrap(").append(strTruncate).append(")").toString();
        }
    }

    private static class StringCharSource extends com.google.common.io.CharSource.CharSequenceCharSource {
        protected StringCharSource(java.lang.String seq) {
            super(seq);
        }

        @Override // com.google.common.io.CharSource.CharSequenceCharSource, com.google.common.io.CharSource
        public java.io.Reader openStream() {
            return new java.io.StringReader((java.lang.String) this.seq);
        }

        @Override // com.google.common.io.CharSource
        public long copyTo(java.lang.Appendable appendable) throws java.io.IOException {
            appendable.append(this.seq);
            return this.seq.length();
        }

        @Override // com.google.common.io.CharSource
        public long copyTo(com.google.common.io.CharSink sink) throws java.lang.Throwable {
            com.google.common.base.Preconditions.checkNotNull(sink);
            com.google.common.io.Closer closer = com.google.common.io.Closer.create();
            try {
                java.io.Writer writer = (java.io.Writer) closer.register(sink.openStream());
                writer.write((java.lang.String) this.seq);
                return this.seq.length();
            } finally {
            }
        }
    }

    private static final class EmptyCharSource extends com.google.common.io.CharSource.StringCharSource {
        private static final com.google.common.io.CharSource.EmptyCharSource INSTANCE = new com.google.common.io.CharSource.EmptyCharSource();

        private EmptyCharSource() {
            super(com.share.connect.ShareLinkService.ACTION_INIT_SERVICE);
        }

        @Override // com.google.common.io.CharSource.CharSequenceCharSource
        public java.lang.String toString() {
            return "CharSource.empty()";
        }
    }

    private static final class ConcatenatedCharSource extends com.google.common.io.CharSource {
        private final java.lang.Iterable<? extends com.google.common.io.CharSource> sources;

        ConcatenatedCharSource(java.lang.Iterable<? extends com.google.common.io.CharSource> sources) {
            this.sources = (java.lang.Iterable) com.google.common.base.Preconditions.checkNotNull(sources);
        }

        @Override // com.google.common.io.CharSource
        public java.io.Reader openStream() throws java.io.IOException {
            return new com.google.common.io.MultiReader(this.sources.iterator());
        }

        @Override // com.google.common.io.CharSource
        public boolean isEmpty() throws java.io.IOException {
            for (com.google.common.io.CharSource source : this.sources) {
                if (!source.isEmpty()) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.io.CharSource
        public com.google.common.base.Optional<java.lang.Long> lengthIfKnown() {
            long result = 0;
            for (com.google.common.io.CharSource source : this.sources) {
                com.google.common.base.Optional<java.lang.Long> lengthIfKnown = source.lengthIfKnown();
                if (!lengthIfKnown.isPresent()) {
                    return com.google.common.base.Optional.absent();
                }
                result += lengthIfKnown.get().longValue();
            }
            return com.google.common.base.Optional.of(java.lang.Long.valueOf(result));
        }

        @Override // com.google.common.io.CharSource
        public long length() throws java.io.IOException {
            long result = 0;
            for (com.google.common.io.CharSource source : this.sources) {
                result += source.length();
            }
            return result;
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.sources);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 19).append("CharSource.concat(").append(strValueOf).append(")").toString();
        }
    }
}
