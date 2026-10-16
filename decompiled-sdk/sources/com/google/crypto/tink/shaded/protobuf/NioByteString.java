package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class NioByteString extends com.google.crypto.tink.shaded.protobuf.ByteString.LeafByteString {
    private final java.nio.ByteBuffer buffer;

    NioByteString(java.nio.ByteBuffer buffer) {
        com.google.crypto.tink.shaded.protobuf.Internal.checkNotNull(buffer, "buffer");
        this.buffer = buffer.slice().order(java.nio.ByteOrder.nativeOrder());
    }

    private java.lang.Object writeReplace() {
        return com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(this.buffer.slice());
    }

    private void readObject(java.io.ObjectInputStream in) throws java.io.IOException {
        throw new java.io.InvalidObjectException("NioByteString instances are not to be serialized directly");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public byte byteAt(int index) {
        try {
            return this.buffer.get(index);
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            throw e;
        } catch (java.lang.IndexOutOfBoundsException e2) {
            throw new java.lang.ArrayIndexOutOfBoundsException(e2.getMessage());
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public byte internalByteAt(int index) {
        return byteAt(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public int size() {
        return this.buffer.remaining();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public com.google.crypto.tink.shaded.protobuf.ByteString substring(int beginIndex, int endIndex) {
        try {
            java.nio.ByteBuffer slice = slice(beginIndex, endIndex);
            return new com.google.crypto.tink.shaded.protobuf.NioByteString(slice);
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            throw e;
        } catch (java.lang.IndexOutOfBoundsException e2) {
            throw new java.lang.ArrayIndexOutOfBoundsException(e2.getMessage());
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    protected void copyToInternal(byte[] target, int sourceOffset, int targetOffset, int numberToCopy) {
        java.nio.ByteBuffer slice = this.buffer.slice();
        slice.position(sourceOffset);
        slice.get(target, targetOffset, numberToCopy);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public void copyTo(java.nio.ByteBuffer target) {
        target.put(this.buffer.slice());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public void writeTo(java.io.OutputStream out) throws java.io.IOException {
        out.write(toByteArray());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString.LeafByteString
    boolean equalsRange(com.google.crypto.tink.shaded.protobuf.ByteString other, int offset, int length) {
        return substring(0, length).equals(other.substring(offset, offset + length));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    void writeToInternal(java.io.OutputStream out, int sourceOffset, int numberToWrite) throws java.io.IOException {
        if (this.buffer.hasArray()) {
            int bufferOffset = this.buffer.arrayOffset() + this.buffer.position() + sourceOffset;
            out.write(this.buffer.array(), bufferOffset, numberToWrite);
        } else {
            int bufferOffset2 = sourceOffset + numberToWrite;
            com.google.crypto.tink.shaded.protobuf.ByteBufferWriter.write(slice(sourceOffset, bufferOffset2), out);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    void writeTo(com.google.crypto.tink.shaded.protobuf.ByteOutput output) throws java.io.IOException {
        output.writeLazy(this.buffer.slice());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public java.nio.ByteBuffer asReadOnlyByteBuffer() {
        return this.buffer.asReadOnlyBuffer();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public java.util.List<java.nio.ByteBuffer> asReadOnlyByteBufferList() {
        return java.util.Collections.singletonList(asReadOnlyByteBuffer());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    protected java.lang.String toStringInternal(java.nio.charset.Charset charset) {
        byte[] bytes;
        int offset;
        int length;
        if (this.buffer.hasArray()) {
            bytes = this.buffer.array();
            offset = this.buffer.arrayOffset() + this.buffer.position();
            length = this.buffer.remaining();
        } else {
            bytes = toByteArray();
            offset = 0;
            length = bytes.length;
        }
        return new java.lang.String(bytes, offset, length, charset);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public boolean isValidUtf8() {
        return com.google.crypto.tink.shaded.protobuf.Utf8.isValidUtf8(this.buffer);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    protected int partialIsValidUtf8(int state, int offset, int length) {
        return com.google.crypto.tink.shaded.protobuf.Utf8.partialIsValidUtf8(state, this.buffer, offset, offset + length);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public boolean equals(java.lang.Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof com.google.crypto.tink.shaded.protobuf.ByteString)) {
            return false;
        }
        com.google.crypto.tink.shaded.protobuf.ByteString otherString = (com.google.crypto.tink.shaded.protobuf.ByteString) other;
        if (size() != otherString.size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (other instanceof com.google.crypto.tink.shaded.protobuf.NioByteString) {
            return this.buffer.equals(((com.google.crypto.tink.shaded.protobuf.NioByteString) other).buffer);
        }
        if (other instanceof com.google.crypto.tink.shaded.protobuf.RopeByteString) {
            return other.equals(this);
        }
        return this.buffer.equals(otherString.asReadOnlyByteBuffer());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    protected int partialHash(int h, int offset, int length) {
        for (int i = offset; i < offset + length; i++) {
            h = (h * 31) + this.buffer.get(i);
        }
        return h;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public java.io.InputStream newInput() {
        return new java.io.InputStream() { // from class: com.google.crypto.tink.shaded.protobuf.NioByteString.1
            private final java.nio.ByteBuffer buf;

            {
                this.buf = com.google.crypto.tink.shaded.protobuf.NioByteString.this.buffer.slice();
            }

            @Override // java.io.InputStream
            public void mark(int readlimit) {
                this.buf.mark();
            }

            @Override // java.io.InputStream
            public boolean markSupported() {
                return true;
            }

            @Override // java.io.InputStream
            public void reset() throws java.io.IOException {
                try {
                    this.buf.reset();
                } catch (java.nio.InvalidMarkException e) {
                    throw new java.io.IOException(e);
                }
            }

            @Override // java.io.InputStream
            public int available() throws java.io.IOException {
                return this.buf.remaining();
            }

            @Override // java.io.InputStream
            public int read() throws java.io.IOException {
                if (!this.buf.hasRemaining()) {
                    return -1;
                }
                return this.buf.get() & com.google.common.primitives.UnsignedBytes.MAX_VALUE;
            }

            @Override // java.io.InputStream
            public int read(byte[] bytes, int off, int len) throws java.io.IOException {
                if (!this.buf.hasRemaining()) {
                    return -1;
                }
                int len2 = java.lang.Math.min(len, this.buf.remaining());
                this.buf.get(bytes, off, len2);
                return len2;
            }
        };
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ByteString
    public com.google.crypto.tink.shaded.protobuf.CodedInputStream newCodedInput() {
        return com.google.crypto.tink.shaded.protobuf.CodedInputStream.newInstance(this.buffer, true);
    }

    private java.nio.ByteBuffer slice(int beginIndex, int endIndex) {
        if (beginIndex < this.buffer.position() || endIndex > this.buffer.limit() || beginIndex > endIndex) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format("Invalid indices [%d, %d]", java.lang.Integer.valueOf(beginIndex), java.lang.Integer.valueOf(endIndex)));
        }
        java.nio.ByteBuffer slice = this.buffer.slice();
        slice.position(beginIndex - this.buffer.position());
        slice.limit(endIndex - this.buffer.position());
        return slice;
    }
}
