package com.google.common.io;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class ByteSink {
    public abstract java.io.OutputStream openStream() throws java.io.IOException;

    protected ByteSink() {
    }

    public com.google.common.io.CharSink asCharSink(java.nio.charset.Charset charset) {
        return new com.google.common.io.ByteSink.AsCharSink(charset);
    }

    public java.io.OutputStream openBufferedStream() throws java.io.IOException {
        java.io.OutputStream out = openStream();
        if (out instanceof java.io.BufferedOutputStream) {
            return (java.io.BufferedOutputStream) out;
        }
        return new java.io.BufferedOutputStream(out);
    }

    public void write(byte[] bytes) throws java.lang.Throwable {
        com.google.common.base.Preconditions.checkNotNull(bytes);
        com.google.common.io.Closer closer = com.google.common.io.Closer.create();
        try {
            java.io.OutputStream out = (java.io.OutputStream) closer.register(openStream());
            out.write(bytes);
            out.flush();
        } finally {
        }
    }

    public long writeFrom(java.io.InputStream input) throws java.lang.Throwable {
        com.google.common.base.Preconditions.checkNotNull(input);
        com.google.common.io.Closer closer = com.google.common.io.Closer.create();
        try {
            java.io.OutputStream out = (java.io.OutputStream) closer.register(openStream());
            long written = com.google.common.io.ByteStreams.copy(input, out);
            out.flush();
            return written;
        } finally {
        }
    }

    private final class AsCharSink extends com.google.common.io.CharSink {
        private final java.nio.charset.Charset charset;

        private AsCharSink(java.nio.charset.Charset charset) {
            this.charset = (java.nio.charset.Charset) com.google.common.base.Preconditions.checkNotNull(charset);
        }

        @Override // com.google.common.io.CharSink
        public java.io.Writer openStream() throws java.io.IOException {
            return new java.io.OutputStreamWriter(com.google.common.io.ByteSink.this.openStream(), this.charset);
        }

        public java.lang.String toString() {
            java.lang.String string = com.google.common.io.ByteSink.this.toString();
            java.lang.String strValueOf = java.lang.String.valueOf(this.charset);
            return new java.lang.StringBuilder(java.lang.String.valueOf(string).length() + 13 + java.lang.String.valueOf(strValueOf).length()).append(string).append(".asCharSink(").append(strValueOf).append(")").toString();
        }
    }
}
