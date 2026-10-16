package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class CodedInputStream {
    private static final int DEFAULT_BUFFER_SIZE = 4096;
    private static final int DEFAULT_RECURSION_LIMIT = 100;
    private static final int DEFAULT_SIZE_LIMIT = Integer.MAX_VALUE;
    int recursionDepth;
    int recursionLimit;
    private boolean shouldDiscardUnknownFields;
    int sizeLimit;
    com.google.crypto.tink.shaded.protobuf.CodedInputStreamReader wrapper;

    public abstract void checkLastTagWas(final int value) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

    public abstract void enableAliasing(boolean enabled);

    public abstract int getBytesUntilLimit();

    public abstract int getLastTag();

    public abstract int getTotalBytesRead();

    public abstract boolean isAtEnd() throws java.io.IOException;

    public abstract void popLimit(final int oldLimit);

    public abstract int pushLimit(int byteLimit) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

    public abstract boolean readBool() throws java.io.IOException;

    public abstract byte[] readByteArray() throws java.io.IOException;

    public abstract java.nio.ByteBuffer readByteBuffer() throws java.io.IOException;

    public abstract com.google.crypto.tink.shaded.protobuf.ByteString readBytes() throws java.io.IOException;

    public abstract double readDouble() throws java.io.IOException;

    public abstract int readEnum() throws java.io.IOException;

    public abstract int readFixed32() throws java.io.IOException;

    public abstract long readFixed64() throws java.io.IOException;

    public abstract float readFloat() throws java.io.IOException;

    public abstract <T extends com.google.crypto.tink.shaded.protobuf.MessageLite> T readGroup(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.Parser<T> parser, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException;

    public abstract void readGroup(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite.Builder builder, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException;

    public abstract int readInt32() throws java.io.IOException;

    public abstract long readInt64() throws java.io.IOException;

    public abstract <T extends com.google.crypto.tink.shaded.protobuf.MessageLite> T readMessage(final com.google.crypto.tink.shaded.protobuf.Parser<T> parser, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException;

    public abstract void readMessage(final com.google.crypto.tink.shaded.protobuf.MessageLite.Builder builder, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException;

    public abstract byte readRawByte() throws java.io.IOException;

    public abstract byte[] readRawBytes(final int size) throws java.io.IOException;

    public abstract int readRawLittleEndian32() throws java.io.IOException;

    public abstract long readRawLittleEndian64() throws java.io.IOException;

    public abstract int readRawVarint32() throws java.io.IOException;

    public abstract long readRawVarint64() throws java.io.IOException;

    abstract long readRawVarint64SlowPath() throws java.io.IOException;

    public abstract int readSFixed32() throws java.io.IOException;

    public abstract long readSFixed64() throws java.io.IOException;

    public abstract int readSInt32() throws java.io.IOException;

    public abstract long readSInt64() throws java.io.IOException;

    public abstract java.lang.String readString() throws java.io.IOException;

    public abstract java.lang.String readStringRequireUtf8() throws java.io.IOException;

    public abstract int readTag() throws java.io.IOException;

    public abstract int readUInt32() throws java.io.IOException;

    public abstract long readUInt64() throws java.io.IOException;

    @java.lang.Deprecated
    public abstract void readUnknownGroup(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite.Builder builder) throws java.io.IOException;

    public abstract void resetSizeCounter();

    public abstract boolean skipField(final int tag) throws java.io.IOException;

    @java.lang.Deprecated
    public abstract boolean skipField(final int tag, final com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException;

    public abstract void skipMessage() throws java.io.IOException;

    public abstract void skipMessage(com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException;

    public abstract void skipRawBytes(final int size) throws java.io.IOException;

    public static com.google.crypto.tink.shaded.protobuf.CodedInputStream newInstance(final java.io.InputStream input) {
        return newInstance(input, 4096);
    }

    public static com.google.crypto.tink.shaded.protobuf.CodedInputStream newInstance(final java.io.InputStream input, int bufferSize) {
        if (bufferSize <= 0) {
            throw new java.lang.IllegalArgumentException("bufferSize must be > 0");
        }
        if (input == null) {
            return newInstance(com.google.crypto.tink.shaded.protobuf.Internal.EMPTY_BYTE_ARRAY);
        }
        return new com.google.crypto.tink.shaded.protobuf.CodedInputStream.StreamDecoder(input, bufferSize);
    }

    public static com.google.crypto.tink.shaded.protobuf.CodedInputStream newInstance(final java.lang.Iterable<java.nio.ByteBuffer> input) {
        if (!com.google.crypto.tink.shaded.protobuf.CodedInputStream.UnsafeDirectNioDecoder.isSupported()) {
            return newInstance(new com.google.crypto.tink.shaded.protobuf.IterableByteBufferInputStream(input));
        }
        return newInstance(input, false);
    }

    static com.google.crypto.tink.shaded.protobuf.CodedInputStream newInstance(final java.lang.Iterable<java.nio.ByteBuffer> bufs, final boolean bufferIsImmutable) {
        int flag = 0;
        int totalSize = 0;
        for (java.nio.ByteBuffer buf : bufs) {
            totalSize += buf.remaining();
            if (buf.hasArray()) {
                flag |= 1;
            } else if (buf.isDirect()) {
                flag |= 2;
            } else {
                flag |= 4;
            }
        }
        if (flag == 2) {
            return new com.google.crypto.tink.shaded.protobuf.CodedInputStream.IterableDirectByteBufferDecoder(bufs, totalSize, bufferIsImmutable);
        }
        return newInstance(new com.google.crypto.tink.shaded.protobuf.IterableByteBufferInputStream(bufs));
    }

    public static com.google.crypto.tink.shaded.protobuf.CodedInputStream newInstance(final byte[] buf) {
        return newInstance(buf, 0, buf.length);
    }

    public static com.google.crypto.tink.shaded.protobuf.CodedInputStream newInstance(final byte[] buf, final int off, final int len) {
        return newInstance(buf, off, len, false);
    }

    static com.google.crypto.tink.shaded.protobuf.CodedInputStream newInstance(final byte[] buf, final int off, final int len, final boolean bufferIsImmutable) {
        com.google.crypto.tink.shaded.protobuf.CodedInputStream.ArrayDecoder result = new com.google.crypto.tink.shaded.protobuf.CodedInputStream.ArrayDecoder(buf, off, len, bufferIsImmutable);
        try {
            result.pushLimit(len);
            return result;
        } catch (com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException ex) {
            throw new java.lang.IllegalArgumentException(ex);
        }
    }

    public static com.google.crypto.tink.shaded.protobuf.CodedInputStream newInstance(java.nio.ByteBuffer buf) {
        return newInstance(buf, false);
    }

    static com.google.crypto.tink.shaded.protobuf.CodedInputStream newInstance(java.nio.ByteBuffer buf, boolean bufferIsImmutable) {
        if (buf.hasArray()) {
            return newInstance(buf.array(), buf.arrayOffset() + buf.position(), buf.remaining(), bufferIsImmutable);
        }
        if (buf.isDirect() && com.google.crypto.tink.shaded.protobuf.CodedInputStream.UnsafeDirectNioDecoder.isSupported()) {
            return new com.google.crypto.tink.shaded.protobuf.CodedInputStream.UnsafeDirectNioDecoder(buf, bufferIsImmutable);
        }
        byte[] buffer = new byte[buf.remaining()];
        buf.duplicate().get(buffer);
        return newInstance(buffer, 0, buffer.length, true);
    }

    private CodedInputStream() {
        this.recursionLimit = 100;
        this.sizeLimit = Integer.MAX_VALUE;
        this.shouldDiscardUnknownFields = false;
    }

    public final int setRecursionLimit(final int limit) {
        if (limit < 0) {
            throw new java.lang.IllegalArgumentException("Recursion limit cannot be negative: " + limit);
        }
        int oldLimit = this.recursionLimit;
        this.recursionLimit = limit;
        return oldLimit;
    }

    public final int setSizeLimit(final int limit) {
        if (limit < 0) {
            throw new java.lang.IllegalArgumentException("Size limit cannot be negative: " + limit);
        }
        int oldLimit = this.sizeLimit;
        this.sizeLimit = limit;
        return oldLimit;
    }

    final void discardUnknownFields() {
        this.shouldDiscardUnknownFields = true;
    }

    final void unsetDiscardUnknownFields() {
        this.shouldDiscardUnknownFields = false;
    }

    final boolean shouldDiscardUnknownFields() {
        return this.shouldDiscardUnknownFields;
    }

    public static int decodeZigZag32(final int n) {
        return (n >>> 1) ^ (-(n & 1));
    }

    public static long decodeZigZag64(final long n) {
        return (n >>> 1) ^ (-(1 & n));
    }

    public static int readRawVarint32(final int firstByte, final java.io.InputStream input) throws java.io.IOException {
        if ((firstByte & com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT) == 0) {
            return firstByte;
        }
        int result = firstByte & 127;
        int offset = 7;
        while (offset < 32) {
            int b = input.read();
            if (b == -1) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            result |= (b & 127) << offset;
            if ((b & com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT) != 0) {
                offset += 7;
            } else {
                return result;
            }
        }
        while (offset < 64) {
            int b2 = input.read();
            if (b2 == -1) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            if ((b2 & com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT) != 0) {
                offset += 7;
            } else {
                return result;
            }
        }
        throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.malformedVarint();
    }

    static int readRawVarint32(final java.io.InputStream input) throws java.io.IOException {
        int firstByte = input.read();
        if (firstByte == -1) {
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }
        return readRawVarint32(firstByte, input);
    }

    private static final class ArrayDecoder extends com.google.crypto.tink.shaded.protobuf.CodedInputStream {
        private final byte[] buffer;
        private int bufferSizeAfterLimit;
        private int currentLimit;
        private boolean enableAliasing;
        private final boolean immutable;
        private int lastTag;
        private int limit;
        private int pos;
        private int startPos;

        private ArrayDecoder(final byte[] buffer, final int offset, final int len, boolean immutable) {
            super();
            this.currentLimit = Integer.MAX_VALUE;
            this.buffer = buffer;
            this.limit = offset + len;
            this.pos = offset;
            this.startPos = offset;
            this.immutable = immutable;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readTag() throws java.io.IOException {
            if (isAtEnd()) {
                this.lastTag = 0;
                return 0;
            }
            int rawVarint32 = readRawVarint32();
            this.lastTag = rawVarint32;
            if (com.google.crypto.tink.shaded.protobuf.WireFormat.getTagFieldNumber(rawVarint32) == 0) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidTag();
            }
            return this.lastTag;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void checkLastTagWas(final int value) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            if (this.lastTag != value) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidEndTag();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int getLastTag() {
            return this.lastTag;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean skipField(final int tag) throws java.io.IOException {
            int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(tag);
            if (tagWireType == 0) {
                skipRawVarint();
                return true;
            }
            if (tagWireType == 1) {
                skipRawBytes(8);
                return true;
            }
            if (tagWireType == 2) {
                skipRawBytes(readRawVarint32());
                return true;
            }
            if (tagWireType == 3) {
                skipMessage();
                checkLastTagWas(com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(com.google.crypto.tink.shaded.protobuf.WireFormat.getTagFieldNumber(tag), 4));
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType == 5) {
                skipRawBytes(4);
                return true;
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean skipField(final int tag, final com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException {
            int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(tag);
            if (tagWireType == 0) {
                long value = readInt64();
                output.writeRawVarint32(tag);
                output.writeUInt64NoTag(value);
                return true;
            }
            if (tagWireType == 1) {
                long value2 = readRawLittleEndian64();
                output.writeRawVarint32(tag);
                output.writeFixed64NoTag(value2);
                return true;
            }
            if (tagWireType == 2) {
                com.google.crypto.tink.shaded.protobuf.ByteString value3 = readBytes();
                output.writeRawVarint32(tag);
                output.writeBytesNoTag(value3);
                return true;
            }
            if (tagWireType == 3) {
                output.writeRawVarint32(tag);
                skipMessage(output);
                int endtag = com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(com.google.crypto.tink.shaded.protobuf.WireFormat.getTagFieldNumber(tag), 4);
                checkLastTagWas(endtag);
                output.writeRawVarint32(endtag);
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType == 5) {
                int value4 = readRawLittleEndian32();
                output.writeRawVarint32(tag);
                output.writeFixed32NoTag(value4);
                return true;
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void skipMessage() throws java.io.IOException {
            int tag;
            do {
                tag = readTag();
                if (tag == 0) {
                    return;
                }
            } while (skipField(tag));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void skipMessage(com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException {
            int tag;
            do {
                tag = readTag();
                if (tag == 0) {
                    return;
                }
            } while (skipField(tag, output));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public double readDouble() throws java.io.IOException {
            return java.lang.Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public float readFloat() throws java.io.IOException {
            return java.lang.Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long readUInt64() throws java.io.IOException {
            return readRawVarint64();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long readInt64() throws java.io.IOException {
            return readRawVarint64();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readInt32() throws java.io.IOException {
            return readRawVarint32();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long readFixed64() throws java.io.IOException {
            return readRawLittleEndian64();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readFixed32() throws java.io.IOException {
            return readRawLittleEndian32();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean readBool() throws java.io.IOException {
            return readRawVarint64() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public java.lang.String readString() throws java.io.IOException {
            int size = readRawVarint32();
            if (size > 0 && size <= this.limit - this.pos) {
                java.lang.String result = new java.lang.String(this.buffer, this.pos, size, com.google.crypto.tink.shaded.protobuf.Internal.UTF_8);
                this.pos += size;
                return result;
            }
            if (size == 0) {
                return com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            }
            if (size < 0) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public java.lang.String readStringRequireUtf8() throws java.io.IOException {
            int size = readRawVarint32();
            if (size > 0) {
                int i = this.limit;
                int i2 = this.pos;
                if (size <= i - i2) {
                    java.lang.String result = com.google.crypto.tink.shaded.protobuf.Utf8.decodeUtf8(this.buffer, i2, size);
                    this.pos += size;
                    return result;
                }
            }
            if (size == 0) {
                return com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            }
            if (size <= 0) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void readGroup(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite.Builder builder, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            if (this.recursionDepth >= this.recursionLimit) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.recursionLimitExceeded();
            }
            this.recursionDepth++;
            builder.mergeFrom(this, extensionRegistry);
            checkLastTagWas(com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(fieldNumber, 4));
            this.recursionDepth--;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public <T extends com.google.crypto.tink.shaded.protobuf.MessageLite> T readGroup(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.Parser<T> parser, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            if (this.recursionDepth >= this.recursionLimit) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.recursionLimitExceeded();
            }
            this.recursionDepth++;
            T result = parser.parsePartialFrom(this, extensionRegistry);
            checkLastTagWas(com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(fieldNumber, 4));
            this.recursionDepth--;
            return result;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        @java.lang.Deprecated
        public void readUnknownGroup(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite.Builder builder) throws java.io.IOException {
            readGroup(fieldNumber, builder, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void readMessage(final com.google.crypto.tink.shaded.protobuf.MessageLite.Builder builder, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            int length = readRawVarint32();
            if (this.recursionDepth >= this.recursionLimit) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.recursionLimitExceeded();
            }
            int oldLimit = pushLimit(length);
            this.recursionDepth++;
            builder.mergeFrom(this, extensionRegistry);
            checkLastTagWas(0);
            this.recursionDepth--;
            popLimit(oldLimit);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public <T extends com.google.crypto.tink.shaded.protobuf.MessageLite> T readMessage(final com.google.crypto.tink.shaded.protobuf.Parser<T> parser, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            int length = readRawVarint32();
            if (this.recursionDepth >= this.recursionLimit) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.recursionLimitExceeded();
            }
            int oldLimit = pushLimit(length);
            this.recursionDepth++;
            T result = parser.parsePartialFrom(this, extensionRegistry);
            checkLastTagWas(0);
            this.recursionDepth--;
            popLimit(oldLimit);
            return result;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public com.google.crypto.tink.shaded.protobuf.ByteString readBytes() throws java.io.IOException {
            com.google.crypto.tink.shaded.protobuf.ByteString result;
            int size = readRawVarint32();
            if (size > 0) {
                int i = this.limit;
                int i2 = this.pos;
                if (size <= i - i2) {
                    if (this.immutable && this.enableAliasing) {
                        result = com.google.crypto.tink.shaded.protobuf.ByteString.wrap(this.buffer, i2, size);
                    } else {
                        result = com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(this.buffer, i2, size);
                    }
                    this.pos += size;
                    return result;
                }
            }
            if (size == 0) {
                return com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY;
            }
            return com.google.crypto.tink.shaded.protobuf.ByteString.wrap(readRawBytes(size));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public byte[] readByteArray() throws java.io.IOException {
            int size = readRawVarint32();
            return readRawBytes(size);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public java.nio.ByteBuffer readByteBuffer() throws java.io.IOException {
            java.nio.ByteBuffer result;
            int size = readRawVarint32();
            if (size > 0) {
                int i = this.limit;
                int i2 = this.pos;
                if (size <= i - i2) {
                    if (!this.immutable && this.enableAliasing) {
                        result = java.nio.ByteBuffer.wrap(this.buffer, i2, size).slice();
                    } else {
                        result = java.nio.ByteBuffer.wrap(java.util.Arrays.copyOfRange(this.buffer, i2, i2 + size));
                    }
                    this.pos += size;
                    return result;
                }
            }
            if (size == 0) {
                return com.google.crypto.tink.shaded.protobuf.Internal.EMPTY_BYTE_BUFFER;
            }
            if (size < 0) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readUInt32() throws java.io.IOException {
            return readRawVarint32();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readEnum() throws java.io.IOException {
            return readRawVarint32();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readSFixed32() throws java.io.IOException {
            return readRawLittleEndian32();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long readSFixed64() throws java.io.IOException {
            return readRawLittleEndian64();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readSInt32() throws java.io.IOException {
            return decodeZigZag32(readRawVarint32());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long readSInt64() throws java.io.IOException {
            return decodeZigZag64(readRawVarint64());
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x006f, code lost:
        
            if (r2[r1] < 0) goto L33;
         */
        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int readRawVarint32() throws java.io.IOException {
            /*
                r6 = this;
                int r0 = r6.pos
                int r1 = r6.limit
                if (r1 != r0) goto L8
                goto L72
            L8:
                byte[] r2 = r6.buffer
                int r3 = r0 + 1
                r0 = r2[r0]
                r4 = r0
                if (r0 < 0) goto L14
                r6.pos = r3
                return r4
            L14:
                int r1 = r1 - r3
                r0 = 9
                if (r1 >= r0) goto L1a
                goto L72
            L1a:
                int r0 = r3 + 1
                r1 = r2[r3]
                int r1 = r1 << 7
                r1 = r1 ^ r4
                r3 = r1
                if (r1 >= 0) goto L27
                r1 = r3 ^ (-128(0xffffffffffffff80, float:NaN))
                goto L7d
            L27:
                int r1 = r0 + 1
                r0 = r2[r0]
                int r0 = r0 << 14
                r0 = r0 ^ r3
                r3 = r0
                if (r0 < 0) goto L37
                r0 = r3 ^ 16256(0x3f80, float:2.278E-41)
                r5 = r1
                r1 = r0
                r0 = r5
                goto L7d
            L37:
                int r0 = r1 + 1
                r1 = r2[r1]
                int r1 = r1 << 21
                r1 = r1 ^ r3
                r3 = r1
                if (r1 >= 0) goto L46
                r1 = -2080896(0xffffffffffe03f80, float:NaN)
                r1 = r1 ^ r3
                goto L7d
            L46:
                int r1 = r0 + 1
                r0 = r2[r0]
                int r4 = r0 << 28
                r3 = r3 ^ r4
                r4 = 266354560(0xfe03f80, float:2.2112565E-29)
                r3 = r3 ^ r4
                if (r0 >= 0) goto L7b
                int r4 = r1 + 1
                r1 = r2[r1]
                if (r1 >= 0) goto L78
                int r1 = r4 + 1
                r4 = r2[r4]
                if (r4 >= 0) goto L7b
                int r4 = r1 + 1
                r1 = r2[r1]
                if (r1 >= 0) goto L78
                int r1 = r4 + 1
                r4 = r2[r4]
                if (r4 >= 0) goto L7b
                int r4 = r1 + 1
                r1 = r2[r1]
                if (r1 >= 0) goto L78
            L72:
                long r0 = r6.readRawVarint64SlowPath()
                int r0 = (int) r0
                return r0
            L78:
                r1 = r3
                r0 = r4
                goto L7d
            L7b:
                r0 = r1
                r1 = r3
            L7d:
                r6.pos = r0
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.CodedInputStream.ArrayDecoder.readRawVarint32():int");
        }

        private void skipRawVarint() throws java.io.IOException {
            if (this.limit - this.pos >= 10) {
                skipRawVarintFastPath();
            } else {
                skipRawVarintSlowPath();
            }
        }

        private void skipRawVarintFastPath() throws java.io.IOException {
            for (int i = 0; i < 10; i++) {
                byte[] bArr = this.buffer;
                int i2 = this.pos;
                this.pos = i2 + 1;
                if (bArr[i2] >= 0) {
                    return;
                }
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.malformedVarint();
        }

        private void skipRawVarintSlowPath() throws java.io.IOException {
            for (int i = 0; i < 10; i++) {
                if (readRawByte() >= 0) {
                    return;
                }
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.malformedVarint();
        }

        /* JADX WARN: Code restructure failed: missing block: B:36:0x00bd, code lost:
        
            if (r2[r1] < 0) goto L37;
         */
        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public long readRawVarint64() throws java.io.IOException {
            /*
                Method dump skipped, instructions count: 201
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.CodedInputStream.ArrayDecoder.readRawVarint64():long");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        long readRawVarint64SlowPath() throws java.io.IOException {
            long result = 0;
            for (int shift = 0; shift < 64; shift += 7) {
                byte b = readRawByte();
                result |= (b & com.google.common.base.Ascii.DEL) << shift;
                if ((b & com.google.common.primitives.UnsignedBytes.MAX_POWER_OF_TWO) == 0) {
                    return result;
                }
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readRawLittleEndian32() throws java.io.IOException {
            int tempPos = this.pos;
            if (this.limit - tempPos < 4) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] buffer = this.buffer;
            this.pos = tempPos + 4;
            return (buffer[tempPos] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) | ((buffer[tempPos + 1] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 8) | ((buffer[tempPos + 2] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 16) | ((buffer[tempPos + 3] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 24);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long readRawLittleEndian64() throws java.io.IOException {
            int tempPos = this.pos;
            if (this.limit - tempPos < 8) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] buffer = this.buffer;
            this.pos = tempPos + 8;
            return (buffer[tempPos] & 255) | ((buffer[tempPos + 1] & 255) << 8) | ((buffer[tempPos + 2] & 255) << 16) | ((buffer[tempPos + 3] & 255) << 24) | ((buffer[tempPos + 4] & 255) << 32) | ((buffer[tempPos + 5] & 255) << 40) | ((buffer[tempPos + 6] & 255) << 48) | ((buffer[tempPos + 7] & 255) << 56);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void enableAliasing(boolean enabled) {
            this.enableAliasing = enabled;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void resetSizeCounter() {
            this.startPos = this.pos;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int pushLimit(int byteLimit) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            if (byteLimit < 0) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            int byteLimit2 = byteLimit + getTotalBytesRead();
            int oldLimit = this.currentLimit;
            if (byteLimit2 > oldLimit) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            this.currentLimit = byteLimit2;
            recomputeBufferSizeAfterLimit();
            return oldLimit;
        }

        private void recomputeBufferSizeAfterLimit() {
            int i = this.limit + this.bufferSizeAfterLimit;
            this.limit = i;
            int bufferEnd = i - this.startPos;
            int i2 = this.currentLimit;
            if (bufferEnd > i2) {
                int i3 = bufferEnd - i2;
                this.bufferSizeAfterLimit = i3;
                this.limit = i - i3;
                return;
            }
            this.bufferSizeAfterLimit = 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void popLimit(final int oldLimit) {
            this.currentLimit = oldLimit;
            recomputeBufferSizeAfterLimit();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int getBytesUntilLimit() {
            int i = this.currentLimit;
            if (i == Integer.MAX_VALUE) {
                return -1;
            }
            return i - getTotalBytesRead();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean isAtEnd() throws java.io.IOException {
            return this.pos == this.limit;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int getTotalBytesRead() {
            return this.pos - this.startPos;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public byte readRawByte() throws java.io.IOException {
            int i = this.pos;
            if (i == this.limit) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.buffer;
            this.pos = i + 1;
            return bArr[i];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public byte[] readRawBytes(final int length) throws java.io.IOException {
            if (length > 0) {
                int i = this.limit;
                int i2 = this.pos;
                if (length <= i - i2) {
                    int tempPos = this.pos;
                    int i3 = i2 + length;
                    this.pos = i3;
                    return java.util.Arrays.copyOfRange(this.buffer, tempPos, i3);
                }
            }
            if (length <= 0) {
                if (length == 0) {
                    return com.google.crypto.tink.shaded.protobuf.Internal.EMPTY_BYTE_ARRAY;
                }
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void skipRawBytes(final int length) throws java.io.IOException {
            if (length >= 0) {
                int i = this.limit;
                int i2 = this.pos;
                if (length <= i - i2) {
                    this.pos = i2 + length;
                    return;
                }
            }
            if (length < 0) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }
    }

    private static final class UnsafeDirectNioDecoder extends com.google.crypto.tink.shaded.protobuf.CodedInputStream {
        private final long address;
        private final java.nio.ByteBuffer buffer;
        private int bufferSizeAfterLimit;
        private int currentLimit;
        private boolean enableAliasing;
        private final boolean immutable;
        private int lastTag;
        private long limit;
        private long pos;
        private long startPos;

        static boolean isSupported() {
            return com.google.crypto.tink.shaded.protobuf.UnsafeUtil.hasUnsafeByteBufferOperations();
        }

        private UnsafeDirectNioDecoder(java.nio.ByteBuffer buffer, boolean immutable) {
            super();
            this.currentLimit = Integer.MAX_VALUE;
            this.buffer = buffer;
            long jAddressOffset = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.addressOffset(buffer);
            this.address = jAddressOffset;
            this.limit = buffer.limit() + jAddressOffset;
            long jPosition = jAddressOffset + buffer.position();
            this.pos = jPosition;
            this.startPos = jPosition;
            this.immutable = immutable;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readTag() throws java.io.IOException {
            if (isAtEnd()) {
                this.lastTag = 0;
                return 0;
            }
            int rawVarint32 = readRawVarint32();
            this.lastTag = rawVarint32;
            if (com.google.crypto.tink.shaded.protobuf.WireFormat.getTagFieldNumber(rawVarint32) == 0) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidTag();
            }
            return this.lastTag;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void checkLastTagWas(final int value) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            if (this.lastTag != value) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidEndTag();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int getLastTag() {
            return this.lastTag;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean skipField(final int tag) throws java.io.IOException {
            int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(tag);
            if (tagWireType == 0) {
                skipRawVarint();
                return true;
            }
            if (tagWireType == 1) {
                skipRawBytes(8);
                return true;
            }
            if (tagWireType == 2) {
                skipRawBytes(readRawVarint32());
                return true;
            }
            if (tagWireType == 3) {
                skipMessage();
                checkLastTagWas(com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(com.google.crypto.tink.shaded.protobuf.WireFormat.getTagFieldNumber(tag), 4));
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType == 5) {
                skipRawBytes(4);
                return true;
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean skipField(final int tag, final com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException {
            int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(tag);
            if (tagWireType == 0) {
                long value = readInt64();
                output.writeRawVarint32(tag);
                output.writeUInt64NoTag(value);
                return true;
            }
            if (tagWireType == 1) {
                long value2 = readRawLittleEndian64();
                output.writeRawVarint32(tag);
                output.writeFixed64NoTag(value2);
                return true;
            }
            if (tagWireType == 2) {
                com.google.crypto.tink.shaded.protobuf.ByteString value3 = readBytes();
                output.writeRawVarint32(tag);
                output.writeBytesNoTag(value3);
                return true;
            }
            if (tagWireType == 3) {
                output.writeRawVarint32(tag);
                skipMessage(output);
                int endtag = com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(com.google.crypto.tink.shaded.protobuf.WireFormat.getTagFieldNumber(tag), 4);
                checkLastTagWas(endtag);
                output.writeRawVarint32(endtag);
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType == 5) {
                int value4 = readRawLittleEndian32();
                output.writeRawVarint32(tag);
                output.writeFixed32NoTag(value4);
                return true;
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void skipMessage() throws java.io.IOException {
            int tag;
            do {
                tag = readTag();
                if (tag == 0) {
                    return;
                }
            } while (skipField(tag));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void skipMessage(com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException {
            int tag;
            do {
                tag = readTag();
                if (tag == 0) {
                    return;
                }
            } while (skipField(tag, output));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public double readDouble() throws java.io.IOException {
            return java.lang.Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public float readFloat() throws java.io.IOException {
            return java.lang.Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long readUInt64() throws java.io.IOException {
            return readRawVarint64();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long readInt64() throws java.io.IOException {
            return readRawVarint64();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readInt32() throws java.io.IOException {
            return readRawVarint32();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long readFixed64() throws java.io.IOException {
            return readRawLittleEndian64();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readFixed32() throws java.io.IOException {
            return readRawLittleEndian32();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean readBool() throws java.io.IOException {
            return readRawVarint64() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public java.lang.String readString() throws java.io.IOException {
            int size = readRawVarint32();
            if (size > 0 && size <= remaining()) {
                byte[] bytes = new byte[size];
                com.google.crypto.tink.shaded.protobuf.UnsafeUtil.copyMemory(this.pos, bytes, 0L, size);
                java.lang.String result = new java.lang.String(bytes, com.google.crypto.tink.shaded.protobuf.Internal.UTF_8);
                this.pos += size;
                return result;
            }
            if (size == 0) {
                return com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            }
            if (size < 0) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public java.lang.String readStringRequireUtf8() throws java.io.IOException {
            int size = readRawVarint32();
            if (size > 0 && size <= remaining()) {
                int bufferPos = bufferPos(this.pos);
                java.lang.String result = com.google.crypto.tink.shaded.protobuf.Utf8.decodeUtf8(this.buffer, bufferPos, size);
                this.pos += size;
                return result;
            }
            if (size == 0) {
                return com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            }
            if (size <= 0) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void readGroup(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite.Builder builder, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            if (this.recursionDepth >= this.recursionLimit) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.recursionLimitExceeded();
            }
            this.recursionDepth++;
            builder.mergeFrom(this, extensionRegistry);
            checkLastTagWas(com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(fieldNumber, 4));
            this.recursionDepth--;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public <T extends com.google.crypto.tink.shaded.protobuf.MessageLite> T readGroup(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.Parser<T> parser, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            if (this.recursionDepth >= this.recursionLimit) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.recursionLimitExceeded();
            }
            this.recursionDepth++;
            T result = parser.parsePartialFrom(this, extensionRegistry);
            checkLastTagWas(com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(fieldNumber, 4));
            this.recursionDepth--;
            return result;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        @java.lang.Deprecated
        public void readUnknownGroup(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite.Builder builder) throws java.io.IOException {
            readGroup(fieldNumber, builder, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void readMessage(final com.google.crypto.tink.shaded.protobuf.MessageLite.Builder builder, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            int length = readRawVarint32();
            if (this.recursionDepth >= this.recursionLimit) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.recursionLimitExceeded();
            }
            int oldLimit = pushLimit(length);
            this.recursionDepth++;
            builder.mergeFrom(this, extensionRegistry);
            checkLastTagWas(0);
            this.recursionDepth--;
            popLimit(oldLimit);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public <T extends com.google.crypto.tink.shaded.protobuf.MessageLite> T readMessage(final com.google.crypto.tink.shaded.protobuf.Parser<T> parser, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            int length = readRawVarint32();
            if (this.recursionDepth >= this.recursionLimit) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.recursionLimitExceeded();
            }
            int oldLimit = pushLimit(length);
            this.recursionDepth++;
            T result = parser.parsePartialFrom(this, extensionRegistry);
            checkLastTagWas(0);
            this.recursionDepth--;
            popLimit(oldLimit);
            return result;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public com.google.crypto.tink.shaded.protobuf.ByteString readBytes() throws java.io.IOException {
            int size = readRawVarint32();
            if (size > 0 && size <= remaining()) {
                if (this.immutable && this.enableAliasing) {
                    long j = this.pos;
                    java.nio.ByteBuffer result = slice(j, size + j);
                    this.pos += size;
                    return com.google.crypto.tink.shaded.protobuf.ByteString.wrap(result);
                }
                byte[] bytes = new byte[size];
                com.google.crypto.tink.shaded.protobuf.UnsafeUtil.copyMemory(this.pos, bytes, 0L, size);
                this.pos += size;
                return com.google.crypto.tink.shaded.protobuf.ByteString.wrap(bytes);
            }
            if (size == 0) {
                return com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY;
            }
            if (size < 0) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public byte[] readByteArray() throws java.io.IOException {
            return readRawBytes(readRawVarint32());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public java.nio.ByteBuffer readByteBuffer() throws java.io.IOException {
            int size = readRawVarint32();
            if (size > 0 && size <= remaining()) {
                if (!this.immutable && this.enableAliasing) {
                    long j = this.pos;
                    java.nio.ByteBuffer result = slice(j, size + j);
                    this.pos += size;
                    return result;
                }
                byte[] bytes = new byte[size];
                com.google.crypto.tink.shaded.protobuf.UnsafeUtil.copyMemory(this.pos, bytes, 0L, size);
                this.pos += size;
                return java.nio.ByteBuffer.wrap(bytes);
            }
            if (size == 0) {
                return com.google.crypto.tink.shaded.protobuf.Internal.EMPTY_BYTE_BUFFER;
            }
            if (size < 0) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readUInt32() throws java.io.IOException {
            return readRawVarint32();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readEnum() throws java.io.IOException {
            return readRawVarint32();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readSFixed32() throws java.io.IOException {
            return readRawLittleEndian32();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long readSFixed64() throws java.io.IOException {
            return readRawLittleEndian64();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readSInt32() throws java.io.IOException {
            return decodeZigZag32(readRawVarint32());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long readSInt64() throws java.io.IOException {
            return decodeZigZag64(readRawVarint64());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readRawVarint32() throws java.io.IOException {
            int y;
            long tempPos = this.pos;
            if (this.limit != tempPos) {
                long tempPos2 = tempPos + 1;
                int x = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos);
                if (x >= 0) {
                    this.pos = tempPos2;
                    return x;
                }
                if (this.limit - tempPos2 >= 9) {
                    long tempPos3 = tempPos2 + 1;
                    int x2 = (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos2) << 7) ^ x;
                    if (x2 < 0) {
                        y = x2 ^ (-128);
                    } else {
                        long tempPos4 = tempPos3 + 1;
                        int x3 = (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos3) << com.google.common.base.Ascii.SO) ^ x2;
                        if (x3 >= 0) {
                            y = x3 ^ 16256;
                            tempPos3 = tempPos4;
                        } else {
                            tempPos3 = tempPos4 + 1;
                            int x4 = (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos4) << com.google.common.base.Ascii.NAK) ^ x3;
                            if (x4 < 0) {
                                y = (-2080896) ^ x4;
                            } else {
                                long tempPos5 = tempPos3 + 1;
                                int y2 = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos3);
                                int x5 = (x4 ^ (y2 << 28)) ^ 266354560;
                                if (y2 < 0) {
                                    tempPos3 = tempPos5 + 1;
                                    if (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos5) < 0) {
                                        long tempPos6 = tempPos3 + 1;
                                        if (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos3) < 0) {
                                            tempPos3 = tempPos6 + 1;
                                            if (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos6) < 0) {
                                                long tempPos7 = tempPos3 + 1;
                                                if (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos3) < 0) {
                                                    tempPos3 = tempPos7 + 1;
                                                    if (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos7) >= 0) {
                                                        y = x5;
                                                    }
                                                } else {
                                                    y = x5;
                                                    tempPos3 = tempPos7;
                                                }
                                            } else {
                                                y = x5;
                                            }
                                        } else {
                                            y = x5;
                                            tempPos3 = tempPos6;
                                        }
                                    } else {
                                        y = x5;
                                    }
                                } else {
                                    y = x5;
                                    tempPos3 = tempPos5;
                                }
                            }
                        }
                    }
                    this.pos = tempPos3;
                    return y;
                }
            }
            return (int) readRawVarint64SlowPath();
        }

        private void skipRawVarint() throws java.io.IOException {
            if (remaining() >= 10) {
                skipRawVarintFastPath();
            } else {
                skipRawVarintSlowPath();
            }
        }

        private void skipRawVarintFastPath() throws java.io.IOException {
            for (int i = 0; i < 10; i++) {
                long j = this.pos;
                this.pos = 1 + j;
                if (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(j) >= 0) {
                    return;
                }
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.malformedVarint();
        }

        private void skipRawVarintSlowPath() throws java.io.IOException {
            for (int i = 0; i < 10; i++) {
                if (readRawByte() >= 0) {
                    return;
                }
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long readRawVarint64() throws java.io.IOException {
            long x;
            long tempPos = this.pos;
            if (this.limit != tempPos) {
                long tempPos2 = tempPos + 1;
                int y = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos);
                if (y >= 0) {
                    this.pos = tempPos2;
                    return y;
                }
                if (this.limit - tempPos2 >= 9) {
                    long tempPos3 = tempPos2 + 1;
                    int y2 = (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos2) << 7) ^ y;
                    if (y2 < 0) {
                        x = y2 ^ (-128);
                    } else {
                        long tempPos4 = tempPos3 + 1;
                        int y3 = (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos3) << com.google.common.base.Ascii.SO) ^ y2;
                        if (y3 >= 0) {
                            x = y3 ^ 16256;
                            tempPos3 = tempPos4;
                        } else {
                            tempPos3 = tempPos4 + 1;
                            int y4 = (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos4) << com.google.common.base.Ascii.NAK) ^ y3;
                            if (y4 >= 0) {
                                long tempPos5 = tempPos3 + 1;
                                long x2 = y4 ^ (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos3) << 28);
                                if (x2 >= 0) {
                                    x = 266354560 ^ x2;
                                    tempPos3 = tempPos5;
                                } else {
                                    long tempPos6 = tempPos5 + 1;
                                    long x3 = (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos5) << 35) ^ x2;
                                    if (x3 < 0) {
                                        x = (-34093383808L) ^ x3;
                                        tempPos3 = tempPos6;
                                    } else {
                                        long tempPos7 = tempPos6 + 1;
                                        long x4 = (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos6) << 42) ^ x3;
                                        if (x4 >= 0) {
                                            x = 4363953127296L ^ x4;
                                            tempPos3 = tempPos7;
                                        } else {
                                            long tempPos8 = tempPos7 + 1;
                                            long x5 = (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos7) << 49) ^ x4;
                                            if (x5 < 0) {
                                                x = (-558586000294016L) ^ x5;
                                                tempPos3 = tempPos8;
                                            } else {
                                                long tempPos9 = tempPos8 + 1;
                                                long x6 = ((com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos8) << 56) ^ x5) ^ 71499008037633920L;
                                                if (x6 >= 0) {
                                                    x = x6;
                                                    tempPos3 = tempPos9;
                                                } else {
                                                    tempPos3 = tempPos9 + 1;
                                                    if (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos9) >= 0) {
                                                        x = x6;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                x = (-2080896) ^ y4;
                            }
                        }
                    }
                    this.pos = tempPos3;
                    return x;
                }
            }
            return readRawVarint64SlowPath();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        long readRawVarint64SlowPath() throws java.io.IOException {
            long result = 0;
            for (int shift = 0; shift < 64; shift += 7) {
                byte b = readRawByte();
                result |= (b & com.google.common.base.Ascii.DEL) << shift;
                if ((b & com.google.common.primitives.UnsignedBytes.MAX_POWER_OF_TWO) == 0) {
                    return result;
                }
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readRawLittleEndian32() throws java.io.IOException {
            long tempPos = this.pos;
            if (this.limit - tempPos < 4) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            this.pos = 4 + tempPos;
            return (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos) & com.google.common.primitives.UnsignedBytes.MAX_VALUE) | ((com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(1 + tempPos) & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 8) | ((com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(2 + tempPos) & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 16) | ((com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(3 + tempPos) & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 24);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long readRawLittleEndian64() throws java.io.IOException {
            long tempPos = this.pos;
            if (this.limit - tempPos < 8) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            this.pos = 8 + tempPos;
            return (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos) & 255) | ((com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(1 + tempPos) & 255) << 8) | ((com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(2 + tempPos) & 255) << 16) | ((com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(3 + tempPos) & 255) << 24) | ((com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(4 + tempPos) & 255) << 32) | ((com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(5 + tempPos) & 255) << 40) | ((com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(6 + tempPos) & 255) << 48) | ((255 & com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(7 + tempPos)) << 56);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void enableAliasing(boolean enabled) {
            this.enableAliasing = enabled;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void resetSizeCounter() {
            this.startPos = this.pos;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int pushLimit(int byteLimit) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            if (byteLimit < 0) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            int byteLimit2 = byteLimit + getTotalBytesRead();
            int oldLimit = this.currentLimit;
            if (byteLimit2 > oldLimit) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            this.currentLimit = byteLimit2;
            recomputeBufferSizeAfterLimit();
            return oldLimit;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void popLimit(final int oldLimit) {
            this.currentLimit = oldLimit;
            recomputeBufferSizeAfterLimit();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int getBytesUntilLimit() {
            int i = this.currentLimit;
            if (i == Integer.MAX_VALUE) {
                return -1;
            }
            return i - getTotalBytesRead();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean isAtEnd() throws java.io.IOException {
            return this.pos == this.limit;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int getTotalBytesRead() {
            return (int) (this.pos - this.startPos);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public byte readRawByte() throws java.io.IOException {
            long j = this.pos;
            if (j == this.limit) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            this.pos = 1 + j;
            return com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(j);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public byte[] readRawBytes(final int length) throws java.io.IOException {
            if (length >= 0 && length <= remaining()) {
                byte[] bytes = new byte[length];
                long j = this.pos;
                slice(j, length + j).get(bytes);
                this.pos += length;
                return bytes;
            }
            if (length <= 0) {
                if (length == 0) {
                    return com.google.crypto.tink.shaded.protobuf.Internal.EMPTY_BYTE_ARRAY;
                }
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void skipRawBytes(final int length) throws java.io.IOException {
            if (length >= 0 && length <= remaining()) {
                this.pos += length;
            } else {
                if (length < 0) {
                    throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
                }
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
        }

        private void recomputeBufferSizeAfterLimit() {
            long j = this.limit + this.bufferSizeAfterLimit;
            this.limit = j;
            int bufferEnd = (int) (j - this.startPos);
            int i = this.currentLimit;
            if (bufferEnd > i) {
                int i2 = bufferEnd - i;
                this.bufferSizeAfterLimit = i2;
                this.limit = j - i2;
                return;
            }
            this.bufferSizeAfterLimit = 0;
        }

        private int remaining() {
            return (int) (this.limit - this.pos);
        }

        private int bufferPos(long pos) {
            return (int) (pos - this.address);
        }

        private java.nio.ByteBuffer slice(long begin, long end) throws java.io.IOException {
            int prevPos = this.buffer.position();
            int prevLimit = this.buffer.limit();
            try {
                try {
                    this.buffer.position(bufferPos(begin));
                    this.buffer.limit(bufferPos(end));
                    return this.buffer.slice();
                } catch (java.lang.IllegalArgumentException e) {
                    throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
                }
            } finally {
                this.buffer.position(prevPos);
                this.buffer.limit(prevLimit);
            }
        }
    }

    private static final class StreamDecoder extends com.google.crypto.tink.shaded.protobuf.CodedInputStream {
        private final byte[] buffer;
        private int bufferSize;
        private int bufferSizeAfterLimit;
        private int currentLimit;
        private final java.io.InputStream input;
        private int lastTag;
        private int pos;
        private com.google.crypto.tink.shaded.protobuf.CodedInputStream.StreamDecoder.RefillCallback refillCallback;
        private int totalBytesRetired;

        private interface RefillCallback {
            void onRefill();
        }

        private StreamDecoder(final java.io.InputStream input, int bufferSize) {
            super();
            this.currentLimit = Integer.MAX_VALUE;
            this.refillCallback = null;
            com.google.crypto.tink.shaded.protobuf.Internal.checkNotNull(input, "input");
            this.input = input;
            this.buffer = new byte[bufferSize];
            this.bufferSize = 0;
            this.pos = 0;
            this.totalBytesRetired = 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readTag() throws java.io.IOException {
            if (isAtEnd()) {
                this.lastTag = 0;
                return 0;
            }
            int rawVarint32 = readRawVarint32();
            this.lastTag = rawVarint32;
            if (com.google.crypto.tink.shaded.protobuf.WireFormat.getTagFieldNumber(rawVarint32) == 0) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidTag();
            }
            return this.lastTag;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void checkLastTagWas(final int value) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            if (this.lastTag != value) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidEndTag();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int getLastTag() {
            return this.lastTag;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean skipField(final int tag) throws java.io.IOException {
            int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(tag);
            if (tagWireType == 0) {
                skipRawVarint();
                return true;
            }
            if (tagWireType == 1) {
                skipRawBytes(8);
                return true;
            }
            if (tagWireType == 2) {
                skipRawBytes(readRawVarint32());
                return true;
            }
            if (tagWireType == 3) {
                skipMessage();
                checkLastTagWas(com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(com.google.crypto.tink.shaded.protobuf.WireFormat.getTagFieldNumber(tag), 4));
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType == 5) {
                skipRawBytes(4);
                return true;
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean skipField(final int tag, final com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException {
            int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(tag);
            if (tagWireType == 0) {
                long value = readInt64();
                output.writeRawVarint32(tag);
                output.writeUInt64NoTag(value);
                return true;
            }
            if (tagWireType == 1) {
                long value2 = readRawLittleEndian64();
                output.writeRawVarint32(tag);
                output.writeFixed64NoTag(value2);
                return true;
            }
            if (tagWireType == 2) {
                com.google.crypto.tink.shaded.protobuf.ByteString value3 = readBytes();
                output.writeRawVarint32(tag);
                output.writeBytesNoTag(value3);
                return true;
            }
            if (tagWireType == 3) {
                output.writeRawVarint32(tag);
                skipMessage(output);
                int endtag = com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(com.google.crypto.tink.shaded.protobuf.WireFormat.getTagFieldNumber(tag), 4);
                checkLastTagWas(endtag);
                output.writeRawVarint32(endtag);
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType == 5) {
                int value4 = readRawLittleEndian32();
                output.writeRawVarint32(tag);
                output.writeFixed32NoTag(value4);
                return true;
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void skipMessage() throws java.io.IOException {
            int tag;
            do {
                tag = readTag();
                if (tag == 0) {
                    return;
                }
            } while (skipField(tag));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void skipMessage(com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException {
            int tag;
            do {
                tag = readTag();
                if (tag == 0) {
                    return;
                }
            } while (skipField(tag, output));
        }

        private class SkippedDataSink implements com.google.crypto.tink.shaded.protobuf.CodedInputStream.StreamDecoder.RefillCallback {
            private java.io.ByteArrayOutputStream byteArrayStream;
            private int lastPos;

            private SkippedDataSink() {
                this.lastPos = com.google.crypto.tink.shaded.protobuf.CodedInputStream.StreamDecoder.this.pos;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream.StreamDecoder.RefillCallback
            public void onRefill() {
                if (this.byteArrayStream == null) {
                    this.byteArrayStream = new java.io.ByteArrayOutputStream();
                }
                this.byteArrayStream.write(com.google.crypto.tink.shaded.protobuf.CodedInputStream.StreamDecoder.this.buffer, this.lastPos, com.google.crypto.tink.shaded.protobuf.CodedInputStream.StreamDecoder.this.pos - this.lastPos);
                this.lastPos = 0;
            }

            java.nio.ByteBuffer getSkippedData() {
                java.io.ByteArrayOutputStream byteArrayOutputStream = this.byteArrayStream;
                if (byteArrayOutputStream == null) {
                    return java.nio.ByteBuffer.wrap(com.google.crypto.tink.shaded.protobuf.CodedInputStream.StreamDecoder.this.buffer, this.lastPos, com.google.crypto.tink.shaded.protobuf.CodedInputStream.StreamDecoder.this.pos - this.lastPos);
                }
                byteArrayOutputStream.write(com.google.crypto.tink.shaded.protobuf.CodedInputStream.StreamDecoder.this.buffer, this.lastPos, com.google.crypto.tink.shaded.protobuf.CodedInputStream.StreamDecoder.this.pos);
                return java.nio.ByteBuffer.wrap(this.byteArrayStream.toByteArray());
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public double readDouble() throws java.io.IOException {
            return java.lang.Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public float readFloat() throws java.io.IOException {
            return java.lang.Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long readUInt64() throws java.io.IOException {
            return readRawVarint64();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long readInt64() throws java.io.IOException {
            return readRawVarint64();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readInt32() throws java.io.IOException {
            return readRawVarint32();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long readFixed64() throws java.io.IOException {
            return readRawLittleEndian64();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readFixed32() throws java.io.IOException {
            return readRawLittleEndian32();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean readBool() throws java.io.IOException {
            return readRawVarint64() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public java.lang.String readString() throws java.io.IOException {
            int size = readRawVarint32();
            if (size > 0 && size <= this.bufferSize - this.pos) {
                java.lang.String result = new java.lang.String(this.buffer, this.pos, size, com.google.crypto.tink.shaded.protobuf.Internal.UTF_8);
                this.pos += size;
                return result;
            }
            if (size == 0) {
                return com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            }
            if (size <= this.bufferSize) {
                refillBuffer(size);
                java.lang.String result2 = new java.lang.String(this.buffer, this.pos, size, com.google.crypto.tink.shaded.protobuf.Internal.UTF_8);
                this.pos += size;
                return result2;
            }
            return new java.lang.String(readRawBytesSlowPath(size, false), com.google.crypto.tink.shaded.protobuf.Internal.UTF_8);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public java.lang.String readStringRequireUtf8() throws java.io.IOException {
            byte[] bytes;
            int tempPos;
            int size = readRawVarint32();
            int oldPos = this.pos;
            int i = this.bufferSize;
            if (size <= i - oldPos && size > 0) {
                bytes = this.buffer;
                this.pos = oldPos + size;
                tempPos = oldPos;
            } else {
                if (size == 0) {
                    return com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
                }
                if (size <= i) {
                    refillBuffer(size);
                    bytes = this.buffer;
                    tempPos = 0;
                    this.pos = 0 + size;
                } else {
                    bytes = readRawBytesSlowPath(size, false);
                    tempPos = 0;
                }
            }
            return com.google.crypto.tink.shaded.protobuf.Utf8.decodeUtf8(bytes, tempPos, size);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void readGroup(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite.Builder builder, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            if (this.recursionDepth >= this.recursionLimit) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.recursionLimitExceeded();
            }
            this.recursionDepth++;
            builder.mergeFrom(this, extensionRegistry);
            checkLastTagWas(com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(fieldNumber, 4));
            this.recursionDepth--;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public <T extends com.google.crypto.tink.shaded.protobuf.MessageLite> T readGroup(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.Parser<T> parser, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            if (this.recursionDepth >= this.recursionLimit) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.recursionLimitExceeded();
            }
            this.recursionDepth++;
            T result = parser.parsePartialFrom(this, extensionRegistry);
            checkLastTagWas(com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(fieldNumber, 4));
            this.recursionDepth--;
            return result;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        @java.lang.Deprecated
        public void readUnknownGroup(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite.Builder builder) throws java.io.IOException {
            readGroup(fieldNumber, builder, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void readMessage(final com.google.crypto.tink.shaded.protobuf.MessageLite.Builder builder, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            int length = readRawVarint32();
            if (this.recursionDepth >= this.recursionLimit) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.recursionLimitExceeded();
            }
            int oldLimit = pushLimit(length);
            this.recursionDepth++;
            builder.mergeFrom(this, extensionRegistry);
            checkLastTagWas(0);
            this.recursionDepth--;
            popLimit(oldLimit);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public <T extends com.google.crypto.tink.shaded.protobuf.MessageLite> T readMessage(final com.google.crypto.tink.shaded.protobuf.Parser<T> parser, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            int length = readRawVarint32();
            if (this.recursionDepth >= this.recursionLimit) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.recursionLimitExceeded();
            }
            int oldLimit = pushLimit(length);
            this.recursionDepth++;
            T result = parser.parsePartialFrom(this, extensionRegistry);
            checkLastTagWas(0);
            this.recursionDepth--;
            popLimit(oldLimit);
            return result;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public com.google.crypto.tink.shaded.protobuf.ByteString readBytes() throws java.io.IOException {
            int size = readRawVarint32();
            int i = this.bufferSize;
            int i2 = this.pos;
            if (size <= i - i2 && size > 0) {
                com.google.crypto.tink.shaded.protobuf.ByteString result = com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(this.buffer, i2, size);
                this.pos += size;
                return result;
            }
            if (size == 0) {
                return com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY;
            }
            return readBytesSlowPath(size);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public byte[] readByteArray() throws java.io.IOException {
            int size = readRawVarint32();
            int i = this.bufferSize;
            int i2 = this.pos;
            if (size <= i - i2 && size > 0) {
                byte[] result = java.util.Arrays.copyOfRange(this.buffer, i2, i2 + size);
                this.pos += size;
                return result;
            }
            return readRawBytesSlowPath(size, false);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public java.nio.ByteBuffer readByteBuffer() throws java.io.IOException {
            int size = readRawVarint32();
            int i = this.bufferSize;
            int i2 = this.pos;
            if (size <= i - i2 && size > 0) {
                java.nio.ByteBuffer result = java.nio.ByteBuffer.wrap(java.util.Arrays.copyOfRange(this.buffer, i2, i2 + size));
                this.pos += size;
                return result;
            }
            if (size == 0) {
                return com.google.crypto.tink.shaded.protobuf.Internal.EMPTY_BYTE_BUFFER;
            }
            return java.nio.ByteBuffer.wrap(readRawBytesSlowPath(size, true));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readUInt32() throws java.io.IOException {
            return readRawVarint32();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readEnum() throws java.io.IOException {
            return readRawVarint32();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readSFixed32() throws java.io.IOException {
            return readRawLittleEndian32();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long readSFixed64() throws java.io.IOException {
            return readRawLittleEndian64();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readSInt32() throws java.io.IOException {
            return decodeZigZag32(readRawVarint32());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long readSInt64() throws java.io.IOException {
            return decodeZigZag64(readRawVarint64());
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x006f, code lost:
        
            if (r2[r1] < 0) goto L33;
         */
        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int readRawVarint32() throws java.io.IOException {
            /*
                r6 = this;
                int r0 = r6.pos
                int r1 = r6.bufferSize
                if (r1 != r0) goto L8
                goto L72
            L8:
                byte[] r2 = r6.buffer
                int r3 = r0 + 1
                r0 = r2[r0]
                r4 = r0
                if (r0 < 0) goto L14
                r6.pos = r3
                return r4
            L14:
                int r1 = r1 - r3
                r0 = 9
                if (r1 >= r0) goto L1a
                goto L72
            L1a:
                int r0 = r3 + 1
                r1 = r2[r3]
                int r1 = r1 << 7
                r1 = r1 ^ r4
                r3 = r1
                if (r1 >= 0) goto L27
                r1 = r3 ^ (-128(0xffffffffffffff80, float:NaN))
                goto L7d
            L27:
                int r1 = r0 + 1
                r0 = r2[r0]
                int r0 = r0 << 14
                r0 = r0 ^ r3
                r3 = r0
                if (r0 < 0) goto L37
                r0 = r3 ^ 16256(0x3f80, float:2.278E-41)
                r5 = r1
                r1 = r0
                r0 = r5
                goto L7d
            L37:
                int r0 = r1 + 1
                r1 = r2[r1]
                int r1 = r1 << 21
                r1 = r1 ^ r3
                r3 = r1
                if (r1 >= 0) goto L46
                r1 = -2080896(0xffffffffffe03f80, float:NaN)
                r1 = r1 ^ r3
                goto L7d
            L46:
                int r1 = r0 + 1
                r0 = r2[r0]
                int r4 = r0 << 28
                r3 = r3 ^ r4
                r4 = 266354560(0xfe03f80, float:2.2112565E-29)
                r3 = r3 ^ r4
                if (r0 >= 0) goto L7b
                int r4 = r1 + 1
                r1 = r2[r1]
                if (r1 >= 0) goto L78
                int r1 = r4 + 1
                r4 = r2[r4]
                if (r4 >= 0) goto L7b
                int r4 = r1 + 1
                r1 = r2[r1]
                if (r1 >= 0) goto L78
                int r1 = r4 + 1
                r4 = r2[r4]
                if (r4 >= 0) goto L7b
                int r4 = r1 + 1
                r1 = r2[r1]
                if (r1 >= 0) goto L78
            L72:
                long r0 = r6.readRawVarint64SlowPath()
                int r0 = (int) r0
                return r0
            L78:
                r1 = r3
                r0 = r4
                goto L7d
            L7b:
                r0 = r1
                r1 = r3
            L7d:
                r6.pos = r0
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.CodedInputStream.StreamDecoder.readRawVarint32():int");
        }

        private void skipRawVarint() throws java.io.IOException {
            if (this.bufferSize - this.pos >= 10) {
                skipRawVarintFastPath();
            } else {
                skipRawVarintSlowPath();
            }
        }

        private void skipRawVarintFastPath() throws java.io.IOException {
            for (int i = 0; i < 10; i++) {
                byte[] bArr = this.buffer;
                int i2 = this.pos;
                this.pos = i2 + 1;
                if (bArr[i2] >= 0) {
                    return;
                }
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.malformedVarint();
        }

        private void skipRawVarintSlowPath() throws java.io.IOException {
            for (int i = 0; i < 10; i++) {
                if (readRawByte() >= 0) {
                    return;
                }
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.malformedVarint();
        }

        /* JADX WARN: Code restructure failed: missing block: B:36:0x00bd, code lost:
        
            if (r2[r1] < 0) goto L37;
         */
        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public long readRawVarint64() throws java.io.IOException {
            /*
                Method dump skipped, instructions count: 201
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.CodedInputStream.StreamDecoder.readRawVarint64():long");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        long readRawVarint64SlowPath() throws java.io.IOException {
            long result = 0;
            for (int shift = 0; shift < 64; shift += 7) {
                byte b = readRawByte();
                result |= (b & com.google.common.base.Ascii.DEL) << shift;
                if ((b & com.google.common.primitives.UnsignedBytes.MAX_POWER_OF_TWO) == 0) {
                    return result;
                }
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readRawLittleEndian32() throws java.io.IOException {
            int tempPos = this.pos;
            if (this.bufferSize - tempPos < 4) {
                refillBuffer(4);
                tempPos = this.pos;
            }
            byte[] buffer = this.buffer;
            this.pos = tempPos + 4;
            return (buffer[tempPos] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) | ((buffer[tempPos + 1] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 8) | ((buffer[tempPos + 2] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 16) | ((buffer[tempPos + 3] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 24);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long readRawLittleEndian64() throws java.io.IOException {
            int tempPos = this.pos;
            if (this.bufferSize - tempPos < 8) {
                refillBuffer(8);
                tempPos = this.pos;
            }
            byte[] buffer = this.buffer;
            this.pos = tempPos + 8;
            return (buffer[tempPos] & 255) | ((buffer[tempPos + 1] & 255) << 8) | ((buffer[tempPos + 2] & 255) << 16) | ((buffer[tempPos + 3] & 255) << 24) | ((buffer[tempPos + 4] & 255) << 32) | ((buffer[tempPos + 5] & 255) << 40) | ((buffer[tempPos + 6] & 255) << 48) | ((buffer[tempPos + 7] & 255) << 56);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void enableAliasing(boolean enabled) {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void resetSizeCounter() {
            this.totalBytesRetired = -this.pos;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int pushLimit(int byteLimit) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            if (byteLimit < 0) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            int byteLimit2 = byteLimit + this.totalBytesRetired + this.pos;
            int oldLimit = this.currentLimit;
            if (byteLimit2 > oldLimit) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            this.currentLimit = byteLimit2;
            recomputeBufferSizeAfterLimit();
            return oldLimit;
        }

        private void recomputeBufferSizeAfterLimit() {
            int i = this.bufferSize + this.bufferSizeAfterLimit;
            this.bufferSize = i;
            int bufferEnd = this.totalBytesRetired + i;
            int i2 = this.currentLimit;
            if (bufferEnd > i2) {
                int i3 = bufferEnd - i2;
                this.bufferSizeAfterLimit = i3;
                this.bufferSize = i - i3;
                return;
            }
            this.bufferSizeAfterLimit = 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void popLimit(final int oldLimit) {
            this.currentLimit = oldLimit;
            recomputeBufferSizeAfterLimit();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int getBytesUntilLimit() {
            int i = this.currentLimit;
            if (i == Integer.MAX_VALUE) {
                return -1;
            }
            int currentAbsolutePosition = this.totalBytesRetired + this.pos;
            return i - currentAbsolutePosition;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean isAtEnd() throws java.io.IOException {
            return this.pos == this.bufferSize && !tryRefillBuffer(1);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int getTotalBytesRead() {
            return this.totalBytesRetired + this.pos;
        }

        private void refillBuffer(int n) throws java.io.IOException {
            if (!tryRefillBuffer(n)) {
                if (n > (this.sizeLimit - this.totalBytesRetired) - this.pos) {
                    throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.sizeLimitExceeded();
                }
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
        }

        private boolean tryRefillBuffer(int n) throws java.io.IOException {
            if (this.pos + n <= this.bufferSize) {
                throw new java.lang.IllegalStateException("refillBuffer() called when " + n + " bytes were already available in buffer");
            }
            int i = this.sizeLimit;
            int i2 = this.totalBytesRetired;
            int i3 = this.pos;
            if (n > (i - i2) - i3 || i2 + i3 + n > this.currentLimit) {
                return false;
            }
            com.google.crypto.tink.shaded.protobuf.CodedInputStream.StreamDecoder.RefillCallback refillCallback = this.refillCallback;
            if (refillCallback != null) {
                refillCallback.onRefill();
            }
            int tempPos = this.pos;
            if (tempPos > 0) {
                int i4 = this.bufferSize;
                if (i4 > tempPos) {
                    byte[] bArr = this.buffer;
                    java.lang.System.arraycopy(bArr, tempPos, bArr, 0, i4 - tempPos);
                }
                this.totalBytesRetired += tempPos;
                this.bufferSize -= tempPos;
                this.pos = 0;
            }
            java.io.InputStream inputStream = this.input;
            byte[] bArr2 = this.buffer;
            int i5 = this.bufferSize;
            int bytesRead = inputStream.read(bArr2, i5, java.lang.Math.min(bArr2.length - i5, (this.sizeLimit - this.totalBytesRetired) - this.bufferSize));
            if (bytesRead == 0 || bytesRead < -1 || bytesRead > this.buffer.length) {
                throw new java.lang.IllegalStateException(this.input.getClass() + "#read(byte[]) returned invalid result: " + bytesRead + "\nThe InputStream implementation is buggy.");
            }
            if (bytesRead <= 0) {
                return false;
            }
            this.bufferSize += bytesRead;
            recomputeBufferSizeAfterLimit();
            if (this.bufferSize >= n) {
                return true;
            }
            return tryRefillBuffer(n);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public byte readRawByte() throws java.io.IOException {
            if (this.pos == this.bufferSize) {
                refillBuffer(1);
            }
            byte[] bArr = this.buffer;
            int i = this.pos;
            this.pos = i + 1;
            return bArr[i];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public byte[] readRawBytes(final int size) throws java.io.IOException {
            int tempPos = this.pos;
            if (size <= this.bufferSize - tempPos && size > 0) {
                this.pos = tempPos + size;
                return java.util.Arrays.copyOfRange(this.buffer, tempPos, tempPos + size);
            }
            return readRawBytesSlowPath(size, false);
        }

        private byte[] readRawBytesSlowPath(final int size, boolean ensureNoLeakedReferences) throws java.io.IOException {
            byte[] result = readRawBytesSlowPathOneChunk(size);
            if (result != null) {
                return ensureNoLeakedReferences ? (byte[]) result.clone() : result;
            }
            int originalBufferPos = this.pos;
            int i = this.bufferSize;
            int bufferedBytes = i - this.pos;
            this.totalBytesRetired += i;
            this.pos = 0;
            this.bufferSize = 0;
            int sizeLeft = size - bufferedBytes;
            java.util.List<byte[]> chunks = readRawBytesSlowPathRemainingChunks(sizeLeft);
            byte[] bytes = new byte[size];
            java.lang.System.arraycopy(this.buffer, originalBufferPos, bytes, 0, bufferedBytes);
            int tempPos = bufferedBytes;
            for (byte[] chunk : chunks) {
                java.lang.System.arraycopy(chunk, 0, bytes, tempPos, chunk.length);
                tempPos += chunk.length;
            }
            return bytes;
        }

        private byte[] readRawBytesSlowPathOneChunk(final int size) throws java.io.IOException {
            if (size == 0) {
                return com.google.crypto.tink.shaded.protobuf.Internal.EMPTY_BYTE_ARRAY;
            }
            if (size < 0) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            int currentMessageSize = this.totalBytesRetired + this.pos + size;
            if (currentMessageSize - this.sizeLimit > 0) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.sizeLimitExceeded();
            }
            int i = this.currentLimit;
            if (currentMessageSize > i) {
                skipRawBytes((i - this.totalBytesRetired) - this.pos);
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            int bufferedBytes = this.bufferSize - this.pos;
            int sizeLeft = size - bufferedBytes;
            if (sizeLeft < 4096 || sizeLeft <= this.input.available()) {
                byte[] bytes = new byte[size];
                java.lang.System.arraycopy(this.buffer, this.pos, bytes, 0, bufferedBytes);
                this.totalBytesRetired += this.bufferSize;
                this.pos = 0;
                this.bufferSize = 0;
                int tempPos = bufferedBytes;
                while (tempPos < bytes.length) {
                    int n = this.input.read(bytes, tempPos, size - tempPos);
                    if (n == -1) {
                        throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
                    }
                    this.totalBytesRetired += n;
                    tempPos += n;
                }
                return bytes;
            }
            return null;
        }

        private java.util.List<byte[]> readRawBytesSlowPathRemainingChunks(int sizeLeft) throws java.io.IOException {
            java.util.List<byte[]> chunks = new java.util.ArrayList<>();
            while (sizeLeft > 0) {
                byte[] chunk = new byte[java.lang.Math.min(sizeLeft, 4096)];
                int tempPos = 0;
                while (tempPos < chunk.length) {
                    int n = this.input.read(chunk, tempPos, chunk.length - tempPos);
                    if (n == -1) {
                        throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
                    }
                    this.totalBytesRetired += n;
                    tempPos += n;
                }
                sizeLeft -= chunk.length;
                chunks.add(chunk);
            }
            return chunks;
        }

        private com.google.crypto.tink.shaded.protobuf.ByteString readBytesSlowPath(final int size) throws java.io.IOException {
            byte[] result = readRawBytesSlowPathOneChunk(size);
            if (result != null) {
                return com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(result);
            }
            int originalBufferPos = this.pos;
            int i = this.bufferSize;
            int bufferedBytes = i - this.pos;
            this.totalBytesRetired += i;
            this.pos = 0;
            this.bufferSize = 0;
            int sizeLeft = size - bufferedBytes;
            java.util.List<byte[]> chunks = readRawBytesSlowPathRemainingChunks(sizeLeft);
            byte[] bytes = new byte[size];
            java.lang.System.arraycopy(this.buffer, originalBufferPos, bytes, 0, bufferedBytes);
            int tempPos = bufferedBytes;
            for (byte[] chunk : chunks) {
                java.lang.System.arraycopy(chunk, 0, bytes, tempPos, chunk.length);
                tempPos += chunk.length;
            }
            return com.google.crypto.tink.shaded.protobuf.ByteString.wrap(bytes);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void skipRawBytes(final int size) throws java.io.IOException {
            int i = this.bufferSize;
            int i2 = this.pos;
            if (size <= i - i2 && size >= 0) {
                this.pos = i2 + size;
            } else {
                skipRawBytesSlowPath(size);
            }
        }

        private void skipRawBytesSlowPath(final int size) throws java.io.IOException {
            if (size < 0) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            int i = this.totalBytesRetired;
            int i2 = this.pos;
            int i3 = i + i2 + size;
            int i4 = this.currentLimit;
            if (i3 > i4) {
                skipRawBytes((i4 - i) - i2);
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            int totalSkipped = 0;
            if (this.refillCallback == null) {
                this.totalBytesRetired = i + i2;
                int totalSkipped2 = this.bufferSize - i2;
                this.bufferSize = 0;
                this.pos = 0;
                totalSkipped = totalSkipped2;
                while (totalSkipped < size) {
                    int toSkip = size - totalSkipped;
                    try {
                        long skipped = this.input.skip(toSkip);
                        if (skipped < 0 || skipped > toSkip) {
                            throw new java.lang.IllegalStateException(this.input.getClass() + "#skip returned invalid result: " + skipped + "\nThe InputStream implementation is buggy.");
                        }
                        if (skipped == 0) {
                            break;
                        } else {
                            totalSkipped += (int) skipped;
                        }
                    } finally {
                        this.totalBytesRetired += totalSkipped;
                        recomputeBufferSizeAfterLimit();
                    }
                }
            }
            if (totalSkipped < size) {
                int i5 = this.bufferSize;
                int tempPos = i5 - this.pos;
                this.pos = i5;
                refillBuffer(1);
                while (true) {
                    int i6 = size - tempPos;
                    int i7 = this.bufferSize;
                    if (i6 > i7) {
                        tempPos += i7;
                        this.pos = i7;
                        refillBuffer(1);
                    } else {
                        this.pos = size - tempPos;
                        return;
                    }
                }
            }
        }
    }

    private static final class IterableDirectByteBufferDecoder extends com.google.crypto.tink.shaded.protobuf.CodedInputStream {
        private int bufferSizeAfterCurrentLimit;
        private long currentAddress;
        private java.nio.ByteBuffer currentByteBuffer;
        private long currentByteBufferLimit;
        private long currentByteBufferPos;
        private long currentByteBufferStartPos;
        private int currentLimit;
        private boolean enableAliasing;
        private boolean immutable;
        private java.lang.Iterable<java.nio.ByteBuffer> input;
        private java.util.Iterator<java.nio.ByteBuffer> iterator;
        private int lastTag;
        private int startOffset;
        private int totalBufferSize;
        private int totalBytesRead;

        private IterableDirectByteBufferDecoder(java.lang.Iterable<java.nio.ByteBuffer> inputBufs, int size, boolean immutableFlag) {
            super();
            this.currentLimit = Integer.MAX_VALUE;
            this.totalBufferSize = size;
            this.input = inputBufs;
            this.iterator = inputBufs.iterator();
            this.immutable = immutableFlag;
            this.totalBytesRead = 0;
            this.startOffset = 0;
            if (size == 0) {
                this.currentByteBuffer = com.google.crypto.tink.shaded.protobuf.Internal.EMPTY_BYTE_BUFFER;
                this.currentByteBufferPos = 0L;
                this.currentByteBufferStartPos = 0L;
                this.currentByteBufferLimit = 0L;
                this.currentAddress = 0L;
                return;
            }
            tryGetNextByteBuffer();
        }

        private void getNextByteBuffer() throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            if (!this.iterator.hasNext()) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            tryGetNextByteBuffer();
        }

        private void tryGetNextByteBuffer() {
            java.nio.ByteBuffer next = this.iterator.next();
            this.currentByteBuffer = next;
            this.totalBytesRead += (int) (this.currentByteBufferPos - this.currentByteBufferStartPos);
            long jPosition = next.position();
            this.currentByteBufferPos = jPosition;
            this.currentByteBufferStartPos = jPosition;
            this.currentByteBufferLimit = this.currentByteBuffer.limit();
            long jAddressOffset = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.addressOffset(this.currentByteBuffer);
            this.currentAddress = jAddressOffset;
            this.currentByteBufferPos += jAddressOffset;
            this.currentByteBufferStartPos += jAddressOffset;
            this.currentByteBufferLimit += jAddressOffset;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readTag() throws java.io.IOException {
            if (isAtEnd()) {
                this.lastTag = 0;
                return 0;
            }
            int rawVarint32 = readRawVarint32();
            this.lastTag = rawVarint32;
            if (com.google.crypto.tink.shaded.protobuf.WireFormat.getTagFieldNumber(rawVarint32) == 0) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidTag();
            }
            return this.lastTag;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void checkLastTagWas(final int value) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            if (this.lastTag != value) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidEndTag();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int getLastTag() {
            return this.lastTag;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean skipField(final int tag) throws java.io.IOException {
            int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(tag);
            if (tagWireType == 0) {
                skipRawVarint();
                return true;
            }
            if (tagWireType == 1) {
                skipRawBytes(8);
                return true;
            }
            if (tagWireType == 2) {
                skipRawBytes(readRawVarint32());
                return true;
            }
            if (tagWireType == 3) {
                skipMessage();
                checkLastTagWas(com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(com.google.crypto.tink.shaded.protobuf.WireFormat.getTagFieldNumber(tag), 4));
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType == 5) {
                skipRawBytes(4);
                return true;
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean skipField(final int tag, final com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException {
            int tagWireType = com.google.crypto.tink.shaded.protobuf.WireFormat.getTagWireType(tag);
            if (tagWireType == 0) {
                long value = readInt64();
                output.writeRawVarint32(tag);
                output.writeUInt64NoTag(value);
                return true;
            }
            if (tagWireType == 1) {
                long value2 = readRawLittleEndian64();
                output.writeRawVarint32(tag);
                output.writeFixed64NoTag(value2);
                return true;
            }
            if (tagWireType == 2) {
                com.google.crypto.tink.shaded.protobuf.ByteString value3 = readBytes();
                output.writeRawVarint32(tag);
                output.writeBytesNoTag(value3);
                return true;
            }
            if (tagWireType == 3) {
                output.writeRawVarint32(tag);
                skipMessage(output);
                int endtag = com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(com.google.crypto.tink.shaded.protobuf.WireFormat.getTagFieldNumber(tag), 4);
                checkLastTagWas(endtag);
                output.writeRawVarint32(endtag);
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType == 5) {
                int value4 = readRawLittleEndian32();
                output.writeRawVarint32(tag);
                output.writeFixed32NoTag(value4);
                return true;
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.invalidWireType();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void skipMessage() throws java.io.IOException {
            int tag;
            do {
                tag = readTag();
                if (tag == 0) {
                    return;
                }
            } while (skipField(tag));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void skipMessage(com.google.crypto.tink.shaded.protobuf.CodedOutputStream output) throws java.io.IOException {
            int tag;
            do {
                tag = readTag();
                if (tag == 0) {
                    return;
                }
            } while (skipField(tag, output));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public double readDouble() throws java.io.IOException {
            return java.lang.Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public float readFloat() throws java.io.IOException {
            return java.lang.Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long readUInt64() throws java.io.IOException {
            return readRawVarint64();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long readInt64() throws java.io.IOException {
            return readRawVarint64();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readInt32() throws java.io.IOException {
            return readRawVarint32();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long readFixed64() throws java.io.IOException {
            return readRawLittleEndian64();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readFixed32() throws java.io.IOException {
            return readRawLittleEndian32();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean readBool() throws java.io.IOException {
            return readRawVarint64() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public java.lang.String readString() throws java.io.IOException {
            int size = readRawVarint32();
            if (size > 0) {
                long j = size;
                long j2 = this.currentByteBufferLimit;
                long j3 = this.currentByteBufferPos;
                if (j <= j2 - j3) {
                    byte[] bytes = new byte[size];
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.copyMemory(j3, bytes, 0L, size);
                    java.lang.String result = new java.lang.String(bytes, com.google.crypto.tink.shaded.protobuf.Internal.UTF_8);
                    this.currentByteBufferPos += size;
                    return result;
                }
            }
            if (size > 0 && size <= remaining()) {
                byte[] bytes2 = new byte[size];
                readRawBytesTo(bytes2, 0, size);
                java.lang.String result2 = new java.lang.String(bytes2, com.google.crypto.tink.shaded.protobuf.Internal.UTF_8);
                return result2;
            }
            if (size == 0) {
                return com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            }
            if (size < 0) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public java.lang.String readStringRequireUtf8() throws java.io.IOException {
            int size = readRawVarint32();
            if (size > 0) {
                long j = size;
                long j2 = this.currentByteBufferLimit;
                long j3 = this.currentByteBufferPos;
                if (j <= j2 - j3) {
                    int bufferPos = (int) (j3 - this.currentByteBufferStartPos);
                    java.lang.String result = com.google.crypto.tink.shaded.protobuf.Utf8.decodeUtf8(this.currentByteBuffer, bufferPos, size);
                    this.currentByteBufferPos += size;
                    return result;
                }
            }
            if (size >= 0 && size <= remaining()) {
                byte[] bytes = new byte[size];
                readRawBytesTo(bytes, 0, size);
                return com.google.crypto.tink.shaded.protobuf.Utf8.decodeUtf8(bytes, 0, size);
            }
            if (size == 0) {
                return com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            }
            if (size <= 0) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void readGroup(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite.Builder builder, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            if (this.recursionDepth >= this.recursionLimit) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.recursionLimitExceeded();
            }
            this.recursionDepth++;
            builder.mergeFrom(this, extensionRegistry);
            checkLastTagWas(com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(fieldNumber, 4));
            this.recursionDepth--;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public <T extends com.google.crypto.tink.shaded.protobuf.MessageLite> T readGroup(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.Parser<T> parser, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            if (this.recursionDepth >= this.recursionLimit) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.recursionLimitExceeded();
            }
            this.recursionDepth++;
            T result = parser.parsePartialFrom(this, extensionRegistry);
            checkLastTagWas(com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(fieldNumber, 4));
            this.recursionDepth--;
            return result;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        @java.lang.Deprecated
        public void readUnknownGroup(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite.Builder builder) throws java.io.IOException {
            readGroup(fieldNumber, builder, com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite.getEmptyRegistry());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void readMessage(final com.google.crypto.tink.shaded.protobuf.MessageLite.Builder builder, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            int length = readRawVarint32();
            if (this.recursionDepth >= this.recursionLimit) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.recursionLimitExceeded();
            }
            int oldLimit = pushLimit(length);
            this.recursionDepth++;
            builder.mergeFrom(this, extensionRegistry);
            checkLastTagWas(0);
            this.recursionDepth--;
            popLimit(oldLimit);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public <T extends com.google.crypto.tink.shaded.protobuf.MessageLite> T readMessage(final com.google.crypto.tink.shaded.protobuf.Parser<T> parser, final com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            int length = readRawVarint32();
            if (this.recursionDepth >= this.recursionLimit) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.recursionLimitExceeded();
            }
            int oldLimit = pushLimit(length);
            this.recursionDepth++;
            T result = parser.parsePartialFrom(this, extensionRegistry);
            checkLastTagWas(0);
            this.recursionDepth--;
            popLimit(oldLimit);
            return result;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public com.google.crypto.tink.shaded.protobuf.ByteString readBytes() throws java.io.IOException {
            int size = readRawVarint32();
            if (size > 0) {
                long j = size;
                long j2 = this.currentByteBufferLimit;
                long j3 = this.currentByteBufferPos;
                if (j <= j2 - j3) {
                    if (this.immutable && this.enableAliasing) {
                        int idx = (int) (j3 - this.currentAddress);
                        com.google.crypto.tink.shaded.protobuf.ByteString result = com.google.crypto.tink.shaded.protobuf.ByteString.wrap(slice(idx, idx + size));
                        this.currentByteBufferPos += size;
                        return result;
                    }
                    byte[] bytes = new byte[size];
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.copyMemory(j3, bytes, 0L, size);
                    this.currentByteBufferPos += size;
                    return com.google.crypto.tink.shaded.protobuf.ByteString.wrap(bytes);
                }
            }
            if (size > 0 && size <= remaining()) {
                byte[] temp = new byte[size];
                readRawBytesTo(temp, 0, size);
                return com.google.crypto.tink.shaded.protobuf.ByteString.wrap(temp);
            }
            if (size == 0) {
                return com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY;
            }
            if (size < 0) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public byte[] readByteArray() throws java.io.IOException {
            return readRawBytes(readRawVarint32());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public java.nio.ByteBuffer readByteBuffer() throws java.io.IOException {
            int size = readRawVarint32();
            if (size > 0 && size <= currentRemaining()) {
                if (!this.immutable && this.enableAliasing) {
                    long j = this.currentByteBufferPos + size;
                    this.currentByteBufferPos = j;
                    long j2 = this.currentAddress;
                    return slice((int) ((j - j2) - size), (int) (j - j2));
                }
                byte[] bytes = new byte[size];
                com.google.crypto.tink.shaded.protobuf.UnsafeUtil.copyMemory(this.currentByteBufferPos, bytes, 0L, size);
                this.currentByteBufferPos += size;
                return java.nio.ByteBuffer.wrap(bytes);
            }
            if (size > 0 && size <= remaining()) {
                byte[] temp = new byte[size];
                readRawBytesTo(temp, 0, size);
                return java.nio.ByteBuffer.wrap(temp);
            }
            if (size == 0) {
                return com.google.crypto.tink.shaded.protobuf.Internal.EMPTY_BYTE_BUFFER;
            }
            if (size < 0) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readUInt32() throws java.io.IOException {
            return readRawVarint32();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readEnum() throws java.io.IOException {
            return readRawVarint32();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readSFixed32() throws java.io.IOException {
            return readRawLittleEndian32();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long readSFixed64() throws java.io.IOException {
            return readRawLittleEndian64();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readSInt32() throws java.io.IOException {
            return decodeZigZag32(readRawVarint32());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long readSInt64() throws java.io.IOException {
            return decodeZigZag64(readRawVarint64());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readRawVarint32() throws java.io.IOException {
            int y;
            long tempPos = this.currentByteBufferPos;
            if (this.currentByteBufferLimit != this.currentByteBufferPos) {
                long tempPos2 = tempPos + 1;
                int x = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos);
                if (x >= 0) {
                    this.currentByteBufferPos++;
                    return x;
                }
                if (this.currentByteBufferLimit - this.currentByteBufferPos >= 10) {
                    long tempPos3 = tempPos2 + 1;
                    int x2 = (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos2) << 7) ^ x;
                    if (x2 < 0) {
                        y = x2 ^ (-128);
                    } else {
                        long tempPos4 = tempPos3 + 1;
                        int x3 = (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos3) << com.google.common.base.Ascii.SO) ^ x2;
                        if (x3 >= 0) {
                            y = x3 ^ 16256;
                            tempPos3 = tempPos4;
                        } else {
                            tempPos3 = tempPos4 + 1;
                            int x4 = (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos4) << com.google.common.base.Ascii.NAK) ^ x3;
                            if (x4 < 0) {
                                y = (-2080896) ^ x4;
                            } else {
                                long tempPos5 = tempPos3 + 1;
                                int y2 = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos3);
                                int x5 = (x4 ^ (y2 << 28)) ^ 266354560;
                                if (y2 < 0) {
                                    tempPos3 = tempPos5 + 1;
                                    if (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos5) < 0) {
                                        long tempPos6 = tempPos3 + 1;
                                        if (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos3) < 0) {
                                            tempPos3 = tempPos6 + 1;
                                            if (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos6) < 0) {
                                                long tempPos7 = tempPos3 + 1;
                                                if (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos3) < 0) {
                                                    tempPos3 = tempPos7 + 1;
                                                    if (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos7) >= 0) {
                                                        y = x5;
                                                    }
                                                } else {
                                                    y = x5;
                                                    tempPos3 = tempPos7;
                                                }
                                            } else {
                                                y = x5;
                                            }
                                        } else {
                                            y = x5;
                                            tempPos3 = tempPos6;
                                        }
                                    } else {
                                        y = x5;
                                    }
                                } else {
                                    y = x5;
                                    tempPos3 = tempPos5;
                                }
                            }
                        }
                    }
                    this.currentByteBufferPos = tempPos3;
                    return y;
                }
            }
            return (int) readRawVarint64SlowPath();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long readRawVarint64() throws java.io.IOException {
            long x;
            long tempPos = this.currentByteBufferPos;
            if (this.currentByteBufferLimit != this.currentByteBufferPos) {
                long tempPos2 = tempPos + 1;
                int y = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos);
                if (y >= 0) {
                    this.currentByteBufferPos++;
                    return y;
                }
                if (this.currentByteBufferLimit - this.currentByteBufferPos >= 10) {
                    long tempPos3 = tempPos2 + 1;
                    int y2 = (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos2) << 7) ^ y;
                    if (y2 < 0) {
                        x = y2 ^ (-128);
                    } else {
                        long tempPos4 = tempPos3 + 1;
                        int y3 = (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos3) << com.google.common.base.Ascii.SO) ^ y2;
                        if (y3 >= 0) {
                            x = y3 ^ 16256;
                            tempPos3 = tempPos4;
                        } else {
                            tempPos3 = tempPos4 + 1;
                            int y4 = (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos4) << com.google.common.base.Ascii.NAK) ^ y3;
                            if (y4 >= 0) {
                                long tempPos5 = tempPos3 + 1;
                                long x2 = y4 ^ (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos3) << 28);
                                if (x2 >= 0) {
                                    x = 266354560 ^ x2;
                                    tempPos3 = tempPos5;
                                } else {
                                    long tempPos6 = tempPos5 + 1;
                                    long x3 = (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos5) << 35) ^ x2;
                                    if (x3 < 0) {
                                        x = (-34093383808L) ^ x3;
                                        tempPos3 = tempPos6;
                                    } else {
                                        long tempPos7 = tempPos6 + 1;
                                        long x4 = (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos6) << 42) ^ x3;
                                        if (x4 >= 0) {
                                            x = 4363953127296L ^ x4;
                                            tempPos3 = tempPos7;
                                        } else {
                                            long tempPos8 = tempPos7 + 1;
                                            long x5 = (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos7) << 49) ^ x4;
                                            if (x5 < 0) {
                                                x = (-558586000294016L) ^ x5;
                                                tempPos3 = tempPos8;
                                            } else {
                                                long tempPos9 = tempPos8 + 1;
                                                long x6 = ((com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos8) << 56) ^ x5) ^ 71499008037633920L;
                                                if (x6 >= 0) {
                                                    x = x6;
                                                    tempPos3 = tempPos9;
                                                } else {
                                                    tempPos3 = tempPos9 + 1;
                                                    if (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos9) >= 0) {
                                                        x = x6;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                x = (-2080896) ^ y4;
                            }
                        }
                    }
                    this.currentByteBufferPos = tempPos3;
                    return x;
                }
            }
            return readRawVarint64SlowPath();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        long readRawVarint64SlowPath() throws java.io.IOException {
            long result = 0;
            for (int shift = 0; shift < 64; shift += 7) {
                byte b = readRawByte();
                result |= (b & com.google.common.base.Ascii.DEL) << shift;
                if ((b & com.google.common.primitives.UnsignedBytes.MAX_POWER_OF_TWO) == 0) {
                    return result;
                }
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int readRawLittleEndian32() throws java.io.IOException {
            if (currentRemaining() >= 4) {
                long tempPos = this.currentByteBufferPos;
                this.currentByteBufferPos += 4;
                return (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos) & com.google.common.primitives.UnsignedBytes.MAX_VALUE) | ((com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(1 + tempPos) & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 8) | ((com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(2 + tempPos) & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 16) | ((com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(3 + tempPos) & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 24);
            }
            return (readRawByte() & com.google.common.primitives.UnsignedBytes.MAX_VALUE) | ((readRawByte() & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 8) | ((readRawByte() & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 16) | ((readRawByte() & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 24);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public long readRawLittleEndian64() throws java.io.IOException {
            if (currentRemaining() >= 8) {
                long tempPos = this.currentByteBufferPos;
                this.currentByteBufferPos += 8;
                return ((com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(7 + tempPos) & 255) << 56) | (com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(tempPos) & 255) | ((com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(1 + tempPos) & 255) << 8) | ((com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(2 + tempPos) & 255) << 16) | ((com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(3 + tempPos) & 255) << 24) | ((com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(4 + tempPos) & 255) << 32) | ((com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(5 + tempPos) & 255) << 40) | ((com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(6 + tempPos) & 255) << 48);
            }
            return ((readRawByte() & 255) << 56) | (readRawByte() & 255) | ((readRawByte() & 255) << 8) | ((readRawByte() & 255) << 16) | ((readRawByte() & 255) << 24) | ((readRawByte() & 255) << 32) | ((readRawByte() & 255) << 40) | ((readRawByte() & 255) << 48);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void enableAliasing(boolean enabled) {
            this.enableAliasing = enabled;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void resetSizeCounter() {
            this.startOffset = (int) ((this.totalBytesRead + this.currentByteBufferPos) - this.currentByteBufferStartPos);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int pushLimit(int byteLimit) throws com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException {
            if (byteLimit < 0) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            int byteLimit2 = byteLimit + getTotalBytesRead();
            int oldLimit = this.currentLimit;
            if (byteLimit2 > oldLimit) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
            }
            this.currentLimit = byteLimit2;
            recomputeBufferSizeAfterLimit();
            return oldLimit;
        }

        private void recomputeBufferSizeAfterLimit() {
            int i = this.totalBufferSize + this.bufferSizeAfterCurrentLimit;
            this.totalBufferSize = i;
            int bufferEnd = i - this.startOffset;
            int i2 = this.currentLimit;
            if (bufferEnd > i2) {
                int i3 = bufferEnd - i2;
                this.bufferSizeAfterCurrentLimit = i3;
                this.totalBufferSize = i - i3;
                return;
            }
            this.bufferSizeAfterCurrentLimit = 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void popLimit(final int oldLimit) {
            this.currentLimit = oldLimit;
            recomputeBufferSizeAfterLimit();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int getBytesUntilLimit() {
            int i = this.currentLimit;
            if (i == Integer.MAX_VALUE) {
                return -1;
            }
            return i - getTotalBytesRead();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public boolean isAtEnd() throws java.io.IOException {
            return (((long) this.totalBytesRead) + this.currentByteBufferPos) - this.currentByteBufferStartPos == ((long) this.totalBufferSize);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public int getTotalBytesRead() {
            return (int) (((this.totalBytesRead - this.startOffset) + this.currentByteBufferPos) - this.currentByteBufferStartPos);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public byte readRawByte() throws java.io.IOException {
            if (currentRemaining() == 0) {
                getNextByteBuffer();
            }
            long j = this.currentByteBufferPos;
            this.currentByteBufferPos = 1 + j;
            return com.google.crypto.tink.shaded.protobuf.UnsafeUtil.getByte(j);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public byte[] readRawBytes(final int length) throws java.io.IOException {
            if (length >= 0 && length <= currentRemaining()) {
                byte[] bytes = new byte[length];
                com.google.crypto.tink.shaded.protobuf.UnsafeUtil.copyMemory(this.currentByteBufferPos, bytes, 0L, length);
                this.currentByteBufferPos += length;
                return bytes;
            }
            if (length >= 0 && length <= remaining()) {
                byte[] bytes2 = new byte[length];
                readRawBytesTo(bytes2, 0, length);
                return bytes2;
            }
            if (length <= 0) {
                if (length == 0) {
                    return com.google.crypto.tink.shaded.protobuf.Internal.EMPTY_BYTE_ARRAY;
                }
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }

        private void readRawBytesTo(byte[] bytes, int offset, final int length) throws java.io.IOException {
            if (length >= 0 && length <= remaining()) {
                int l = length;
                while (l > 0) {
                    if (currentRemaining() == 0) {
                        getNextByteBuffer();
                    }
                    int bytesToCopy = java.lang.Math.min(l, (int) currentRemaining());
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.copyMemory(this.currentByteBufferPos, bytes, (length - l) + offset, bytesToCopy);
                    l -= bytesToCopy;
                    this.currentByteBufferPos += bytesToCopy;
                }
                return;
            }
            if (length <= 0) {
                if (length == 0) {
                    return;
                } else {
                    throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
                }
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedInputStream
        public void skipRawBytes(final int length) throws java.io.IOException {
            if (length >= 0 && length <= ((this.totalBufferSize - this.totalBytesRead) - this.currentByteBufferPos) + this.currentByteBufferStartPos) {
                int l = length;
                while (l > 0) {
                    if (currentRemaining() == 0) {
                        getNextByteBuffer();
                    }
                    int rl = java.lang.Math.min(l, (int) currentRemaining());
                    l -= rl;
                    this.currentByteBufferPos += rl;
                }
                return;
            }
            if (length < 0) {
                throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.negativeSize();
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
        }

        private void skipRawVarint() throws java.io.IOException {
            for (int i = 0; i < 10; i++) {
                if (readRawByte() >= 0) {
                    return;
                }
            }
            throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.malformedVarint();
        }

        private int remaining() {
            return (int) (((this.totalBufferSize - this.totalBytesRead) - this.currentByteBufferPos) + this.currentByteBufferStartPos);
        }

        private long currentRemaining() {
            return this.currentByteBufferLimit - this.currentByteBufferPos;
        }

        private java.nio.ByteBuffer slice(int begin, int end) throws java.io.IOException {
            int prevPos = this.currentByteBuffer.position();
            int prevLimit = this.currentByteBuffer.limit();
            try {
                try {
                    this.currentByteBuffer.position(begin);
                    this.currentByteBuffer.limit(end);
                    return this.currentByteBuffer.slice();
                } catch (java.lang.IllegalArgumentException e) {
                    throw com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException.truncatedMessage();
                }
            } finally {
                this.currentByteBuffer.position(prevPos);
                this.currentByteBuffer.limit(prevLimit);
            }
        }
    }
}
