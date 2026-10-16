package com.google.common.io;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class CharSink {
    public abstract java.io.Writer openStream() throws java.io.IOException;

    protected CharSink() {
    }

    public java.io.Writer openBufferedStream() throws java.io.IOException {
        java.io.Writer writer = openStream();
        if (writer instanceof java.io.BufferedWriter) {
            return (java.io.BufferedWriter) writer;
        }
        return new java.io.BufferedWriter(writer);
    }

    public void write(java.lang.CharSequence charSequence) throws java.lang.Throwable {
        com.google.common.base.Preconditions.checkNotNull(charSequence);
        com.google.common.io.Closer closer = com.google.common.io.Closer.create();
        try {
            java.io.Writer out = (java.io.Writer) closer.register(openStream());
            out.append(charSequence);
            out.flush();
        } finally {
        }
    }

    public void writeLines(java.lang.Iterable<? extends java.lang.CharSequence> lines) throws java.lang.Throwable {
        writeLines(lines, java.lang.System.getProperty("line.separator"));
    }

    public void writeLines(java.lang.Iterable<? extends java.lang.CharSequence> lines, java.lang.String lineSeparator) throws java.lang.Throwable {
        com.google.common.base.Preconditions.checkNotNull(lines);
        com.google.common.base.Preconditions.checkNotNull(lineSeparator);
        com.google.common.io.Closer closer = com.google.common.io.Closer.create();
        try {
            java.io.Writer out = (java.io.Writer) closer.register(openBufferedStream());
            for (java.lang.CharSequence line : lines) {
                out.append(line).append((java.lang.CharSequence) lineSeparator);
            }
            out.flush();
        } finally {
        }
    }

    public long writeFrom(java.lang.Readable readable) throws java.lang.Throwable {
        com.google.common.base.Preconditions.checkNotNull(readable);
        com.google.common.io.Closer closer = com.google.common.io.Closer.create();
        try {
            java.io.Writer out = (java.io.Writer) closer.register(openStream());
            long written = com.google.common.io.CharStreams.copy(readable, out);
            out.flush();
            return written;
        } finally {
        }
    }
}
