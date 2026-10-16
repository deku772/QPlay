package com.google.common.io;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class ByteSource {
    public abstract java.io.InputStream openStream() throws java.io.IOException;

    protected ByteSource() {
    }

    public com.google.common.io.CharSource asCharSource(java.nio.charset.Charset charset) {
        return new com.google.common.io.ByteSource.AsCharSource(charset);
    }

    public java.io.InputStream openBufferedStream() throws java.io.IOException {
        java.io.InputStream in = openStream();
        if (in instanceof java.io.BufferedInputStream) {
            return (java.io.BufferedInputStream) in;
        }
        return new java.io.BufferedInputStream(in);
    }

    public com.google.common.io.ByteSource slice(long offset, long length) {
        return new com.google.common.io.ByteSource.SlicedByteSource(offset, length);
    }

    public boolean isEmpty() throws java.lang.Throwable {
        com.google.common.base.Optional<java.lang.Long> sizeIfKnown = sizeIfKnown();
        if (sizeIfKnown.isPresent()) {
            return sizeIfKnown.get().longValue() == 0;
        }
        com.google.common.io.Closer closer = com.google.common.io.Closer.create();
        try {
            java.io.InputStream in = (java.io.InputStream) closer.register(openStream());
            return in.read() == -1;
        } catch (java.lang.Throwable e) {
            try {
                throw closer.rethrow(e);
            } finally {
                closer.close();
            }
        }
    }

    public com.google.common.base.Optional<java.lang.Long> sizeIfKnown() {
        return com.google.common.base.Optional.absent();
    }

    public long size() throws java.lang.Throwable {
        com.google.common.base.Optional<java.lang.Long> sizeIfKnown = sizeIfKnown();
        if (sizeIfKnown.isPresent()) {
            return sizeIfKnown.get().longValue();
        }
        com.google.common.io.Closer closer = com.google.common.io.Closer.create();
        try {
            java.io.InputStream in = (java.io.InputStream) closer.register(openStream());
            return countBySkipping(in);
        } catch (java.io.IOException e) {
            closer.close();
            closer = com.google.common.io.Closer.create();
            try {
                java.io.InputStream in2 = (java.io.InputStream) closer.register(openStream());
                return com.google.common.io.ByteStreams.exhaust(in2);
            } finally {
            }
        } finally {
        }
    }

    private long countBySkipping(java.io.InputStream in) throws java.io.IOException {
        long count = 0;
        while (true) {
            long skipped = com.google.common.io.ByteStreams.skipUpTo(in, 2147483647L);
            if (skipped > 0) {
                count += skipped;
            } else {
                return count;
            }
        }
    }

    public long copyTo(java.io.OutputStream output) throws java.lang.Throwable {
        com.google.common.base.Preconditions.checkNotNull(output);
        com.google.common.io.Closer closer = com.google.common.io.Closer.create();
        try {
            java.io.InputStream in = (java.io.InputStream) closer.register(openStream());
            return com.google.common.io.ByteStreams.copy(in, output);
        } finally {
        }
    }

    public long copyTo(com.google.common.io.ByteSink sink) throws java.lang.Throwable {
        com.google.common.base.Preconditions.checkNotNull(sink);
        com.google.common.io.Closer closer = com.google.common.io.Closer.create();
        try {
            java.io.InputStream in = (java.io.InputStream) closer.register(openStream());
            java.io.OutputStream out = (java.io.OutputStream) closer.register(sink.openStream());
            return com.google.common.io.ByteStreams.copy(in, out);
        } finally {
        }
    }

    public byte[] read() throws java.lang.Throwable {
        byte[] byteArray;
        com.google.common.io.Closer closer = com.google.common.io.Closer.create();
        try {
            java.io.InputStream in = (java.io.InputStream) closer.register(openStream());
            com.google.common.base.Optional<java.lang.Long> size = sizeIfKnown();
            if (size.isPresent()) {
                byteArray = com.google.common.io.ByteStreams.toByteArray(in, size.get().longValue());
            } else {
                byteArray = com.google.common.io.ByteStreams.toByteArray(in);
            }
            return byteArray;
        } catch (java.lang.Throwable e) {
            try {
                throw closer.rethrow(e);
            } finally {
                closer.close();
            }
        }
    }

    public <T> T read(com.google.common.io.ByteProcessor<T> byteProcessor) throws java.lang.Throwable {
        com.google.common.base.Preconditions.checkNotNull(byteProcessor);
        try {
            return (T) com.google.common.io.ByteStreams.readBytes((java.io.InputStream) com.google.common.io.Closer.create().register(openStream()), byteProcessor);
        } finally {
        }
    }

    public com.google.common.hash.HashCode hash(com.google.common.hash.HashFunction hashFunction) throws java.lang.Throwable {
        com.google.common.hash.Hasher hasher = hashFunction.newHasher();
        copyTo(com.google.common.hash.Funnels.asOutputStream(hasher));
        return hasher.hash();
    }

    public boolean contentEquals(com.google.common.io.ByteSource other) throws java.lang.Throwable {
        int read1;
        com.google.common.base.Preconditions.checkNotNull(other);
        byte[] buf1 = com.google.common.io.ByteStreams.createBuffer();
        byte[] buf2 = com.google.common.io.ByteStreams.createBuffer();
        com.google.common.io.Closer closer = com.google.common.io.Closer.create();
        try {
            java.io.InputStream in1 = (java.io.InputStream) closer.register(openStream());
            java.io.InputStream in2 = (java.io.InputStream) closer.register(other.openStream());
            do {
                read1 = com.google.common.io.ByteStreams.read(in1, buf1, 0, buf1.length);
                int read2 = com.google.common.io.ByteStreams.read(in2, buf2, 0, buf2.length);
                if (read1 == read2 && java.util.Arrays.equals(buf1, buf2)) {
                }
                return false;
            } while (read1 == buf1.length);
            return true;
        } finally {
        }
    }

    public static com.google.common.io.ByteSource concat(java.lang.Iterable<? extends com.google.common.io.ByteSource> sources) {
        return new com.google.common.io.ByteSource.ConcatenatedByteSource(sources);
    }

    public static com.google.common.io.ByteSource concat(java.util.Iterator<? extends com.google.common.io.ByteSource> sources) {
        return concat(com.google.common.collect.ImmutableList.copyOf(sources));
    }

    public static com.google.common.io.ByteSource concat(com.google.common.io.ByteSource... sources) {
        return concat(com.google.common.collect.ImmutableList.copyOf(sources));
    }

    public static com.google.common.io.ByteSource wrap(byte[] b) {
        return new com.google.common.io.ByteSource.ByteArrayByteSource(b);
    }

    public static com.google.common.io.ByteSource empty() {
        return com.google.common.io.ByteSource.EmptyByteSource.INSTANCE;
    }

    class AsCharSource extends com.google.common.io.CharSource {
        final java.nio.charset.Charset charset;

        AsCharSource(java.nio.charset.Charset charset) {
            this.charset = (java.nio.charset.Charset) com.google.common.base.Preconditions.checkNotNull(charset);
        }

        @Override // com.google.common.io.CharSource
        public com.google.common.io.ByteSource asByteSource(java.nio.charset.Charset charset) {
            if (charset.equals(this.charset)) {
                return com.google.common.io.ByteSource.this;
            }
            return super.asByteSource(charset);
        }

        @Override // com.google.common.io.CharSource
        public java.io.Reader openStream() throws java.io.IOException {
            return new java.io.InputStreamReader(com.google.common.io.ByteSource.this.openStream(), this.charset);
        }

        @Override // com.google.common.io.CharSource
        public java.lang.String read() throws java.io.IOException {
            return new java.lang.String(com.google.common.io.ByteSource.this.read(), this.charset);
        }

        public java.lang.String toString() {
            java.lang.String string = com.google.common.io.ByteSource.this.toString();
            java.lang.String strValueOf = java.lang.String.valueOf(this.charset);
            return new java.lang.StringBuilder(java.lang.String.valueOf(string).length() + 15 + java.lang.String.valueOf(strValueOf).length()).append(string).append(".asCharSource(").append(strValueOf).append(")").toString();
        }
    }

    private final class SlicedByteSource extends com.google.common.io.ByteSource {
        final long length;
        final long offset;

        SlicedByteSource(long offset, long length) {
            com.google.common.base.Preconditions.checkArgument(offset >= 0, "offset (%s) may not be negative", offset);
            com.google.common.base.Preconditions.checkArgument(length >= 0, "length (%s) may not be negative", length);
            this.offset = offset;
            this.length = length;
        }

        @Override // com.google.common.io.ByteSource
        public java.io.InputStream openStream() throws java.io.IOException {
            return sliceStream(com.google.common.io.ByteSource.this.openStream());
        }

        @Override // com.google.common.io.ByteSource
        public java.io.InputStream openBufferedStream() throws java.io.IOException {
            return sliceStream(com.google.common.io.ByteSource.this.openBufferedStream());
        }

        private java.io.InputStream sliceStream(java.io.InputStream in) throws java.lang.Throwable {
            long j = this.offset;
            if (j > 0) {
                try {
                    long skipped = com.google.common.io.ByteStreams.skipUpTo(in, j);
                    if (skipped < this.offset) {
                        in.close();
                        return new java.io.ByteArrayInputStream(new byte[0]);
                    }
                } finally {
                }
            }
            return com.google.common.io.ByteStreams.limit(in, this.length);
        }

        @Override // com.google.common.io.ByteSource
        public com.google.common.io.ByteSource slice(long offset, long length) {
            com.google.common.base.Preconditions.checkArgument(offset >= 0, "offset (%s) may not be negative", offset);
            com.google.common.base.Preconditions.checkArgument(length >= 0, "length (%s) may not be negative", length);
            long maxLength = this.length - offset;
            if (maxLength <= 0) {
                return com.google.common.io.ByteSource.empty();
            }
            return com.google.common.io.ByteSource.this.slice(this.offset + offset, java.lang.Math.min(length, maxLength));
        }

        @Override // com.google.common.io.ByteSource
        public boolean isEmpty() throws java.io.IOException {
            return this.length == 0 || super.isEmpty();
        }

        @Override // com.google.common.io.ByteSource
        public com.google.common.base.Optional<java.lang.Long> sizeIfKnown() {
            com.google.common.base.Optional<java.lang.Long> optionalUnslicedSize = com.google.common.io.ByteSource.this.sizeIfKnown();
            if (optionalUnslicedSize.isPresent()) {
                long unslicedSize = optionalUnslicedSize.get().longValue();
                long off = java.lang.Math.min(this.offset, unslicedSize);
                return com.google.common.base.Optional.of(java.lang.Long.valueOf(java.lang.Math.min(this.length, unslicedSize - off)));
            }
            return com.google.common.base.Optional.absent();
        }

        public java.lang.String toString() {
            java.lang.String string = com.google.common.io.ByteSource.this.toString();
            long j = this.offset;
            return new java.lang.StringBuilder(java.lang.String.valueOf(string).length() + 50).append(string).append(".slice(").append(j).append(", ").append(this.length).append(")").toString();
        }
    }

    private static class ByteArrayByteSource extends com.google.common.io.ByteSource {
        final byte[] bytes;
        final int length;
        final int offset;

        ByteArrayByteSource(byte[] bytes) {
            this(bytes, 0, bytes.length);
        }

        ByteArrayByteSource(byte[] bytes, int offset, int length) {
            this.bytes = bytes;
            this.offset = offset;
            this.length = length;
        }

        @Override // com.google.common.io.ByteSource
        public java.io.InputStream openStream() {
            return new java.io.ByteArrayInputStream(this.bytes, this.offset, this.length);
        }

        @Override // com.google.common.io.ByteSource
        public java.io.InputStream openBufferedStream() throws java.io.IOException {
            return openStream();
        }

        @Override // com.google.common.io.ByteSource
        public boolean isEmpty() {
            return this.length == 0;
        }

        @Override // com.google.common.io.ByteSource
        public long size() {
            return this.length;
        }

        @Override // com.google.common.io.ByteSource
        public com.google.common.base.Optional<java.lang.Long> sizeIfKnown() {
            return com.google.common.base.Optional.of(java.lang.Long.valueOf(this.length));
        }

        @Override // com.google.common.io.ByteSource
        public byte[] read() {
            byte[] bArr = this.bytes;
            int i = this.offset;
            return java.util.Arrays.copyOfRange(bArr, i, this.length + i);
        }

        @Override // com.google.common.io.ByteSource
        public <T> T read(com.google.common.io.ByteProcessor<T> processor) throws java.io.IOException {
            processor.processBytes(this.bytes, this.offset, this.length);
            return processor.getResult();
        }

        @Override // com.google.common.io.ByteSource
        public long copyTo(java.io.OutputStream output) throws java.io.IOException {
            output.write(this.bytes, this.offset, this.length);
            return this.length;
        }

        @Override // com.google.common.io.ByteSource
        public com.google.common.hash.HashCode hash(com.google.common.hash.HashFunction hashFunction) throws java.io.IOException {
            return hashFunction.hashBytes(this.bytes, this.offset, this.length);
        }

        @Override // com.google.common.io.ByteSource
        public com.google.common.io.ByteSource slice(long offset, long length) {
            com.google.common.base.Preconditions.checkArgument(offset >= 0, "offset (%s) may not be negative", offset);
            com.google.common.base.Preconditions.checkArgument(length >= 0, "length (%s) may not be negative", length);
            long offset2 = java.lang.Math.min(offset, this.length);
            long length2 = java.lang.Math.min(length, this.length - offset2);
            int newOffset = this.offset + ((int) offset2);
            return new com.google.common.io.ByteSource.ByteArrayByteSource(this.bytes, newOffset, (int) length2);
        }

        public java.lang.String toString() {
            java.lang.String strTruncate = com.google.common.base.Ascii.truncate(com.google.common.io.BaseEncoding.base16().encode(this.bytes, this.offset, this.length), 30, "...");
            return new java.lang.StringBuilder(java.lang.String.valueOf(strTruncate).length() + 17).append("ByteSource.wrap(").append(strTruncate).append(")").toString();
        }
    }

    private static final class EmptyByteSource extends com.google.common.io.ByteSource.ByteArrayByteSource {
        static final com.google.common.io.ByteSource.EmptyByteSource INSTANCE = new com.google.common.io.ByteSource.EmptyByteSource();

        EmptyByteSource() {
            super(new byte[0]);
        }

        @Override // com.google.common.io.ByteSource
        public com.google.common.io.CharSource asCharSource(java.nio.charset.Charset charset) {
            com.google.common.base.Preconditions.checkNotNull(charset);
            return com.google.common.io.CharSource.empty();
        }

        @Override // com.google.common.io.ByteSource.ByteArrayByteSource, com.google.common.io.ByteSource
        public byte[] read() {
            return this.bytes;
        }

        @Override // com.google.common.io.ByteSource.ByteArrayByteSource
        public java.lang.String toString() {
            return "ByteSource.empty()";
        }
    }

    private static final class ConcatenatedByteSource extends com.google.common.io.ByteSource {
        final java.lang.Iterable<? extends com.google.common.io.ByteSource> sources;

        ConcatenatedByteSource(java.lang.Iterable<? extends com.google.common.io.ByteSource> sources) {
            this.sources = (java.lang.Iterable) com.google.common.base.Preconditions.checkNotNull(sources);
        }

        @Override // com.google.common.io.ByteSource
        public java.io.InputStream openStream() throws java.io.IOException {
            return new com.google.common.io.MultiInputStream(this.sources.iterator());
        }

        @Override // com.google.common.io.ByteSource
        public boolean isEmpty() throws java.io.IOException {
            for (com.google.common.io.ByteSource source : this.sources) {
                if (!source.isEmpty()) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.io.ByteSource
        public com.google.common.base.Optional<java.lang.Long> sizeIfKnown() {
            java.lang.Iterable<? extends com.google.common.io.ByteSource> iterable = this.sources;
            if (!(iterable instanceof java.util.Collection)) {
                return com.google.common.base.Optional.absent();
            }
            long result = 0;
            for (com.google.common.io.ByteSource source : iterable) {
                com.google.common.base.Optional<java.lang.Long> sizeIfKnown = source.sizeIfKnown();
                if (!sizeIfKnown.isPresent()) {
                    return com.google.common.base.Optional.absent();
                }
                result += sizeIfKnown.get().longValue();
                if (result < 0) {
                    return com.google.common.base.Optional.of(Long.MAX_VALUE);
                }
            }
            return com.google.common.base.Optional.of(java.lang.Long.valueOf(result));
        }

        @Override // com.google.common.io.ByteSource
        public long size() throws java.io.IOException {
            long result = 0;
            for (com.google.common.io.ByteSource source : this.sources) {
                result += source.size();
                if (result < 0) {
                    return Long.MAX_VALUE;
                }
            }
            return result;
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.sources);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 19).append("ByteSource.concat(").append(strValueOf).append(")").toString();
        }
    }
}
