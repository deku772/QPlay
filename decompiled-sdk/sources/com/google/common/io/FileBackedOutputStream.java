package com.google.common.io;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class FileBackedOutputStream extends java.io.OutputStream {

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private java.io.File file;
    private final int fileThreshold;
    private com.google.common.io.FileBackedOutputStream.MemoryOutput memory;
    private java.io.OutputStream out;

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    private final java.io.File parentDirectory;
    private final boolean resetOnFinalize;
    private final com.google.common.io.ByteSource source;

    private static class MemoryOutput extends java.io.ByteArrayOutputStream {
        private MemoryOutput() {
        }

        byte[] getBuffer() {
            return this.buf;
        }

        int getCount() {
            return this.count;
        }
    }

    synchronized java.io.File getFile() {
        return this.file;
    }

    public FileBackedOutputStream(int fileThreshold) {
        this(fileThreshold, false);
    }

    public FileBackedOutputStream(int fileThreshold, boolean resetOnFinalize) {
        this(fileThreshold, resetOnFinalize, null);
    }

    private FileBackedOutputStream(int fileThreshold, boolean resetOnFinalize, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.io.File parentDirectory) {
        this.fileThreshold = fileThreshold;
        this.resetOnFinalize = resetOnFinalize;
        this.parentDirectory = parentDirectory;
        com.google.common.io.FileBackedOutputStream.MemoryOutput memoryOutput = new com.google.common.io.FileBackedOutputStream.MemoryOutput();
        this.memory = memoryOutput;
        this.out = memoryOutput;
        if (resetOnFinalize) {
            this.source = new com.google.common.io.ByteSource() { // from class: com.google.common.io.FileBackedOutputStream.1
                @Override // com.google.common.io.ByteSource
                public java.io.InputStream openStream() throws java.io.IOException {
                    return com.google.common.io.FileBackedOutputStream.this.openInputStream();
                }

                protected void finalize() {
                    try {
                        com.google.common.io.FileBackedOutputStream.this.reset();
                    } catch (java.lang.Throwable t) {
                        t.printStackTrace(java.lang.System.err);
                    }
                }
            };
        } else {
            this.source = new com.google.common.io.ByteSource() { // from class: com.google.common.io.FileBackedOutputStream.2
                @Override // com.google.common.io.ByteSource
                public java.io.InputStream openStream() throws java.io.IOException {
                    return com.google.common.io.FileBackedOutputStream.this.openInputStream();
                }
            };
        }
    }

    public com.google.common.io.ByteSource asByteSource() {
        return this.source;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized java.io.InputStream openInputStream() throws java.io.IOException {
        if (this.file != null) {
            return new java.io.FileInputStream(this.file);
        }
        return new java.io.ByteArrayInputStream(this.memory.getBuffer(), 0, this.memory.getCount());
    }

    public synchronized void reset() throws java.io.IOException {
        try {
            close();
            com.google.common.io.FileBackedOutputStream.MemoryOutput memoryOutput = this.memory;
            if (memoryOutput == null) {
                this.memory = new com.google.common.io.FileBackedOutputStream.MemoryOutput();
            } else {
                memoryOutput.reset();
            }
            this.out = this.memory;
            java.io.File deleteMe = this.file;
            if (deleteMe != null) {
                this.file = null;
                if (!deleteMe.delete()) {
                    java.lang.String strValueOf = java.lang.String.valueOf(deleteMe);
                    throw new java.io.IOException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 18).append("Could not delete: ").append(strValueOf).toString());
                }
            }
        } catch (java.lang.Throwable th) {
            if (this.memory == null) {
                this.memory = new com.google.common.io.FileBackedOutputStream.MemoryOutput();
            } else {
                this.memory.reset();
            }
            this.out = this.memory;
            java.io.File deleteMe2 = this.file;
            if (deleteMe2 != null) {
                this.file = null;
                if (!deleteMe2.delete()) {
                    java.lang.String strValueOf2 = java.lang.String.valueOf(deleteMe2);
                    throw new java.io.IOException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf2).length() + 18).append("Could not delete: ").append(strValueOf2).toString());
                }
            }
            throw th;
        }
    }

    @Override // java.io.OutputStream
    public synchronized void write(int b) throws java.io.IOException {
        update(1);
        this.out.write(b);
    }

    @Override // java.io.OutputStream
    public synchronized void write(byte[] b) throws java.io.IOException {
        write(b, 0, b.length);
    }

    @Override // java.io.OutputStream
    public synchronized void write(byte[] b, int off, int len) throws java.io.IOException {
        update(len);
        this.out.write(b, off, len);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws java.io.IOException {
        this.out.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public synchronized void flush() throws java.io.IOException {
        this.out.flush();
    }

    private void update(int len) throws java.io.IOException {
        if (this.file == null && this.memory.getCount() + len > this.fileThreshold) {
            java.io.File temp = java.io.File.createTempFile("FileBackedOutputStream", null, this.parentDirectory);
            if (this.resetOnFinalize) {
                temp.deleteOnExit();
            }
            java.io.FileOutputStream transfer = new java.io.FileOutputStream(temp);
            transfer.write(this.memory.getBuffer(), 0, this.memory.getCount());
            transfer.flush();
            this.out = transfer;
            this.file = temp;
            this.memory = null;
        }
    }
}
