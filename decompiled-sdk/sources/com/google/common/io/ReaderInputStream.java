package com.google.common.io;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class ReaderInputStream extends java.io.InputStream {
    private java.nio.ByteBuffer byteBuffer;
    private java.nio.CharBuffer charBuffer;
    private boolean doneFlushing;
    private boolean draining;
    private final java.nio.charset.CharsetEncoder encoder;
    private boolean endOfInput;
    private final java.io.Reader reader;
    private final byte[] singleByte;

    ReaderInputStream(java.io.Reader reader, java.nio.charset.Charset charset, int bufferSize) {
        this(reader, charset.newEncoder().onMalformedInput(java.nio.charset.CodingErrorAction.REPLACE).onUnmappableCharacter(java.nio.charset.CodingErrorAction.REPLACE), bufferSize);
    }

    ReaderInputStream(java.io.Reader reader, java.nio.charset.CharsetEncoder encoder, int bufferSize) {
        this.singleByte = new byte[1];
        this.reader = (java.io.Reader) com.google.common.base.Preconditions.checkNotNull(reader);
        this.encoder = (java.nio.charset.CharsetEncoder) com.google.common.base.Preconditions.checkNotNull(encoder);
        com.google.common.base.Preconditions.checkArgument(bufferSize > 0, "bufferSize must be positive: %s", bufferSize);
        encoder.reset();
        java.nio.CharBuffer charBufferAllocate = java.nio.CharBuffer.allocate(bufferSize);
        this.charBuffer = charBufferAllocate;
        com.google.common.io.Java8Compatibility.flip(charBufferAllocate);
        this.byteBuffer = java.nio.ByteBuffer.allocate(bufferSize);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        this.reader.close();
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        if (read(this.singleByte) == 1) {
            return com.google.common.primitives.UnsignedBytes.toInt(this.singleByte[0]);
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
    
        if (r1 <= 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:?, code lost:
    
        return r1;
     */
    @Override // java.io.InputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int read(byte[] r8, int r9, int r10) throws java.io.IOException {
        /*
            r7 = this;
            int r0 = r9 + r10
            int r1 = r8.length
            com.google.common.base.Preconditions.checkPositionIndexes(r9, r0, r1)
            r0 = 0
            if (r10 != 0) goto La
            return r0
        La:
            r1 = 0
            boolean r2 = r7.endOfInput
        Ld:
            boolean r3 = r7.draining
            if (r3 == 0) goto L2f
            int r3 = r9 + r1
            int r4 = r10 - r1
            int r3 = r7.drain(r8, r3, r4)
            int r1 = r1 + r3
            if (r1 == r10) goto L29
            boolean r3 = r7.doneFlushing
            if (r3 == 0) goto L21
            goto L29
        L21:
            r7.draining = r0
            java.nio.ByteBuffer r3 = r7.byteBuffer
            com.google.common.io.Java8Compatibility.clear(r3)
            goto L2f
        L29:
            if (r1 <= 0) goto L2d
            r0 = r1
            goto L2e
        L2d:
            r0 = -1
        L2e:
            return r0
        L2f:
            boolean r3 = r7.doneFlushing
            if (r3 == 0) goto L36
            java.nio.charset.CoderResult r3 = java.nio.charset.CoderResult.UNDERFLOW
            goto L4d
        L36:
            if (r2 == 0) goto L41
            java.nio.charset.CharsetEncoder r3 = r7.encoder
            java.nio.ByteBuffer r4 = r7.byteBuffer
            java.nio.charset.CoderResult r3 = r3.flush(r4)
            goto L4d
        L41:
            java.nio.charset.CharsetEncoder r3 = r7.encoder
            java.nio.CharBuffer r4 = r7.charBuffer
            java.nio.ByteBuffer r5 = r7.byteBuffer
            boolean r6 = r7.endOfInput
            java.nio.charset.CoderResult r3 = r3.encode(r4, r5, r6)
        L4d:
            boolean r4 = r3.isOverflow()
            r5 = 1
            if (r4 == 0) goto L58
            r7.startDraining(r5)
            goto Ld
        L58:
            boolean r4 = r3.isUnderflow()
            if (r4 == 0) goto L70
            if (r2 == 0) goto L66
            r7.doneFlushing = r5
            r7.startDraining(r0)
            goto Ld
        L66:
            boolean r4 = r7.endOfInput
            if (r4 == 0) goto L6c
            r2 = 1
            goto L7a
        L6c:
            r7.readMoreChars()
            goto L7a
        L70:
            boolean r4 = r3.isError()
            if (r4 == 0) goto L7a
            r3.throwException()
            return r0
        L7a:
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.io.ReaderInputStream.read(byte[], int, int):int");
    }

    private static java.nio.CharBuffer grow(java.nio.CharBuffer buf) {
        char[] copy = java.util.Arrays.copyOf(buf.array(), buf.capacity() * 2);
        java.nio.CharBuffer bigger = java.nio.CharBuffer.wrap(copy);
        com.google.common.io.Java8Compatibility.position(bigger, buf.position());
        com.google.common.io.Java8Compatibility.limit(bigger, buf.limit());
        return bigger;
    }

    private void readMoreChars() throws java.io.IOException {
        if (availableCapacity(this.charBuffer) == 0) {
            if (this.charBuffer.position() > 0) {
                com.google.common.io.Java8Compatibility.flip(this.charBuffer.compact());
            } else {
                this.charBuffer = grow(this.charBuffer);
            }
        }
        int limit = this.charBuffer.limit();
        int numChars = this.reader.read(this.charBuffer.array(), limit, availableCapacity(this.charBuffer));
        if (numChars == -1) {
            this.endOfInput = true;
        } else {
            com.google.common.io.Java8Compatibility.limit(this.charBuffer, limit + numChars);
        }
    }

    private static int availableCapacity(java.nio.Buffer buffer) {
        return buffer.capacity() - buffer.limit();
    }

    private void startDraining(boolean overflow) {
        com.google.common.io.Java8Compatibility.flip(this.byteBuffer);
        if (overflow && this.byteBuffer.remaining() == 0) {
            this.byteBuffer = java.nio.ByteBuffer.allocate(this.byteBuffer.capacity() * 2);
        } else {
            this.draining = true;
        }
    }

    private int drain(byte[] b, int off, int len) {
        int remaining = java.lang.Math.min(len, this.byteBuffer.remaining());
        this.byteBuffer.get(b, off, remaining);
        return remaining;
    }
}
