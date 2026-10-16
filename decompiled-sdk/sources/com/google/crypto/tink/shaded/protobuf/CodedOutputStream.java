package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class CodedOutputStream extends com.google.crypto.tink.shaded.protobuf.ByteOutput {
    public static final int DEFAULT_BUFFER_SIZE = 4096;

    @java.lang.Deprecated
    public static final int LITTLE_ENDIAN_32_SIZE = 4;
    private boolean serializationDeterministic;
    com.google.crypto.tink.shaded.protobuf.CodedOutputStreamWriter wrapper;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(com.google.crypto.tink.shaded.protobuf.CodedOutputStream.class.getName());
    private static final boolean HAS_UNSAFE_ARRAY_OPERATIONS = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.hasUnsafeArrayOperations();

    public abstract void flush() throws java.io.IOException;

    public abstract int getTotalBytesWritten();

    public abstract int spaceLeft();

    @Override // com.google.crypto.tink.shaded.protobuf.ByteOutput
    public abstract void write(byte value) throws java.io.IOException;

    @Override // com.google.crypto.tink.shaded.protobuf.ByteOutput
    public abstract void write(java.nio.ByteBuffer value) throws java.io.IOException;

    @Override // com.google.crypto.tink.shaded.protobuf.ByteOutput
    public abstract void write(byte[] value, int offset, int length) throws java.io.IOException;

    public abstract void writeBool(int fieldNumber, boolean value) throws java.io.IOException;

    public abstract void writeByteArray(int fieldNumber, byte[] value) throws java.io.IOException;

    public abstract void writeByteArray(int fieldNumber, byte[] value, int offset, int length) throws java.io.IOException;

    abstract void writeByteArrayNoTag(final byte[] value, final int offset, final int length) throws java.io.IOException;

    public abstract void writeByteBuffer(int fieldNumber, java.nio.ByteBuffer value) throws java.io.IOException;

    public abstract void writeBytes(int fieldNumber, com.google.crypto.tink.shaded.protobuf.ByteString value) throws java.io.IOException;

    public abstract void writeBytesNoTag(final com.google.crypto.tink.shaded.protobuf.ByteString value) throws java.io.IOException;

    public abstract void writeFixed32(int fieldNumber, int value) throws java.io.IOException;

    public abstract void writeFixed32NoTag(int value) throws java.io.IOException;

    public abstract void writeFixed64(int fieldNumber, long value) throws java.io.IOException;

    public abstract void writeFixed64NoTag(long value) throws java.io.IOException;

    public abstract void writeInt32(int fieldNumber, int value) throws java.io.IOException;

    public abstract void writeInt32NoTag(final int value) throws java.io.IOException;

    @Override // com.google.crypto.tink.shaded.protobuf.ByteOutput
    public abstract void writeLazy(java.nio.ByteBuffer value) throws java.io.IOException;

    @Override // com.google.crypto.tink.shaded.protobuf.ByteOutput
    public abstract void writeLazy(byte[] value, int offset, int length) throws java.io.IOException;

    public abstract void writeMessage(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite value) throws java.io.IOException;

    abstract void writeMessage(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite value, com.google.crypto.tink.shaded.protobuf.Schema schema) throws java.io.IOException;

    public abstract void writeMessageNoTag(final com.google.crypto.tink.shaded.protobuf.MessageLite value) throws java.io.IOException;

    abstract void writeMessageNoTag(final com.google.crypto.tink.shaded.protobuf.MessageLite value, com.google.crypto.tink.shaded.protobuf.Schema schema) throws java.io.IOException;

    public abstract void writeMessageSetExtension(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite value) throws java.io.IOException;

    public abstract void writeRawBytes(final java.nio.ByteBuffer value) throws java.io.IOException;

    public abstract void writeRawMessageSetExtension(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.ByteString value) throws java.io.IOException;

    public abstract void writeString(int fieldNumber, java.lang.String value) throws java.io.IOException;

    public abstract void writeStringNoTag(java.lang.String value) throws java.io.IOException;

    public abstract void writeTag(int fieldNumber, int wireType) throws java.io.IOException;

    public abstract void writeUInt32(int fieldNumber, int value) throws java.io.IOException;

    public abstract void writeUInt32NoTag(int value) throws java.io.IOException;

    public abstract void writeUInt64(int fieldNumber, long value) throws java.io.IOException;

    public abstract void writeUInt64NoTag(long value) throws java.io.IOException;

    static int computePreferredBufferSize(int dataLength) {
        if (dataLength > 4096) {
            return 4096;
        }
        return dataLength;
    }

    public static com.google.crypto.tink.shaded.protobuf.CodedOutputStream newInstance(final java.io.OutputStream output) {
        return newInstance(output, 4096);
    }

    public static com.google.crypto.tink.shaded.protobuf.CodedOutputStream newInstance(final java.io.OutputStream output, final int bufferSize) {
        return new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.OutputStreamEncoder(output, bufferSize);
    }

    public static com.google.crypto.tink.shaded.protobuf.CodedOutputStream newInstance(final byte[] flatArray) {
        return newInstance(flatArray, 0, flatArray.length);
    }

    public static com.google.crypto.tink.shaded.protobuf.CodedOutputStream newInstance(final byte[] flatArray, final int offset, final int length) {
        return new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.ArrayEncoder(flatArray, offset, length);
    }

    public static com.google.crypto.tink.shaded.protobuf.CodedOutputStream newInstance(java.nio.ByteBuffer buffer) {
        if (buffer.hasArray()) {
            return new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.HeapNioEncoder(buffer);
        }
        if (buffer.isDirect() && !buffer.isReadOnly()) {
            if (com.google.crypto.tink.shaded.protobuf.CodedOutputStream.UnsafeDirectNioEncoder.isSupported()) {
                return newUnsafeInstance(buffer);
            }
            return newSafeInstance(buffer);
        }
        throw new java.lang.IllegalArgumentException("ByteBuffer is read-only");
    }

    static com.google.crypto.tink.shaded.protobuf.CodedOutputStream newUnsafeInstance(java.nio.ByteBuffer buffer) {
        return new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.UnsafeDirectNioEncoder(buffer);
    }

    static com.google.crypto.tink.shaded.protobuf.CodedOutputStream newSafeInstance(java.nio.ByteBuffer buffer) {
        return new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.SafeDirectNioEncoder(buffer);
    }

    public void useDeterministicSerialization() {
        this.serializationDeterministic = true;
    }

    boolean isSerializationDeterministic() {
        return this.serializationDeterministic;
    }

    @java.lang.Deprecated
    public static com.google.crypto.tink.shaded.protobuf.CodedOutputStream newInstance(java.nio.ByteBuffer byteBuffer, int unused) {
        return newInstance(byteBuffer);
    }

    static com.google.crypto.tink.shaded.protobuf.CodedOutputStream newInstance(com.google.crypto.tink.shaded.protobuf.ByteOutput byteOutput, int bufferSize) {
        if (bufferSize < 0) {
            throw new java.lang.IllegalArgumentException("bufferSize must be positive");
        }
        return new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.ByteOutputEncoder(byteOutput, bufferSize);
    }

    private CodedOutputStream() {
    }

    public final void writeSInt32(final int fieldNumber, final int value) throws java.io.IOException {
        writeUInt32(fieldNumber, encodeZigZag32(value));
    }

    public final void writeSFixed32(final int fieldNumber, final int value) throws java.io.IOException {
        writeFixed32(fieldNumber, value);
    }

    public final void writeInt64(final int fieldNumber, final long value) throws java.io.IOException {
        writeUInt64(fieldNumber, value);
    }

    public final void writeSInt64(final int fieldNumber, final long value) throws java.io.IOException {
        writeUInt64(fieldNumber, encodeZigZag64(value));
    }

    public final void writeSFixed64(final int fieldNumber, final long value) throws java.io.IOException {
        writeFixed64(fieldNumber, value);
    }

    public final void writeFloat(final int fieldNumber, final float value) throws java.io.IOException {
        writeFixed32(fieldNumber, java.lang.Float.floatToRawIntBits(value));
    }

    public final void writeDouble(final int fieldNumber, final double value) throws java.io.IOException {
        writeFixed64(fieldNumber, java.lang.Double.doubleToRawLongBits(value));
    }

    public final void writeEnum(final int fieldNumber, final int value) throws java.io.IOException {
        writeInt32(fieldNumber, value);
    }

    public final void writeRawByte(final byte value) throws java.io.IOException {
        write(value);
    }

    public final void writeRawByte(final int value) throws java.io.IOException {
        write((byte) value);
    }

    public final void writeRawBytes(final byte[] value) throws java.io.IOException {
        write(value, 0, value.length);
    }

    public final void writeRawBytes(final byte[] value, int offset, int length) throws java.io.IOException {
        write(value, offset, length);
    }

    public final void writeRawBytes(final com.google.crypto.tink.shaded.protobuf.ByteString value) throws java.io.IOException {
        value.writeTo(this);
    }

    public final void writeSInt32NoTag(final int value) throws java.io.IOException {
        writeUInt32NoTag(encodeZigZag32(value));
    }

    public final void writeSFixed32NoTag(final int value) throws java.io.IOException {
        writeFixed32NoTag(value);
    }

    public final void writeInt64NoTag(final long value) throws java.io.IOException {
        writeUInt64NoTag(value);
    }

    public final void writeSInt64NoTag(final long value) throws java.io.IOException {
        writeUInt64NoTag(encodeZigZag64(value));
    }

    public final void writeSFixed64NoTag(final long value) throws java.io.IOException {
        writeFixed64NoTag(value);
    }

    public final void writeFloatNoTag(final float value) throws java.io.IOException {
        writeFixed32NoTag(java.lang.Float.floatToRawIntBits(value));
    }

    public final void writeDoubleNoTag(final double value) throws java.io.IOException {
        writeFixed64NoTag(java.lang.Double.doubleToRawLongBits(value));
    }

    public final void writeBoolNoTag(boolean z) throws java.io.IOException {
        write(z ? (byte) 1 : (byte) 0);
    }

    public final void writeEnumNoTag(final int value) throws java.io.IOException {
        writeInt32NoTag(value);
    }

    public final void writeByteArrayNoTag(final byte[] value) throws java.io.IOException {
        writeByteArrayNoTag(value, 0, value.length);
    }

    public static int computeInt32Size(final int fieldNumber, final int value) {
        return computeTagSize(fieldNumber) + computeInt32SizeNoTag(value);
    }

    public static int computeUInt32Size(final int fieldNumber, final int value) {
        return computeTagSize(fieldNumber) + computeUInt32SizeNoTag(value);
    }

    public static int computeSInt32Size(final int fieldNumber, final int value) {
        return computeTagSize(fieldNumber) + computeSInt32SizeNoTag(value);
    }

    public static int computeFixed32Size(final int fieldNumber, final int value) {
        return computeTagSize(fieldNumber) + computeFixed32SizeNoTag(value);
    }

    public static int computeSFixed32Size(final int fieldNumber, final int value) {
        return computeTagSize(fieldNumber) + computeSFixed32SizeNoTag(value);
    }

    public static int computeInt64Size(final int fieldNumber, final long value) {
        return computeTagSize(fieldNumber) + computeInt64SizeNoTag(value);
    }

    public static int computeUInt64Size(final int fieldNumber, final long value) {
        return computeTagSize(fieldNumber) + computeUInt64SizeNoTag(value);
    }

    public static int computeSInt64Size(final int fieldNumber, final long value) {
        return computeTagSize(fieldNumber) + computeSInt64SizeNoTag(value);
    }

    public static int computeFixed64Size(final int fieldNumber, final long value) {
        return computeTagSize(fieldNumber) + computeFixed64SizeNoTag(value);
    }

    public static int computeSFixed64Size(final int fieldNumber, final long value) {
        return computeTagSize(fieldNumber) + computeSFixed64SizeNoTag(value);
    }

    public static int computeFloatSize(final int fieldNumber, final float value) {
        return computeTagSize(fieldNumber) + computeFloatSizeNoTag(value);
    }

    public static int computeDoubleSize(final int fieldNumber, final double value) {
        return computeTagSize(fieldNumber) + computeDoubleSizeNoTag(value);
    }

    public static int computeBoolSize(final int fieldNumber, final boolean value) {
        return computeTagSize(fieldNumber) + computeBoolSizeNoTag(value);
    }

    public static int computeEnumSize(final int fieldNumber, final int value) {
        return computeTagSize(fieldNumber) + computeEnumSizeNoTag(value);
    }

    public static int computeStringSize(final int fieldNumber, final java.lang.String value) {
        return computeTagSize(fieldNumber) + computeStringSizeNoTag(value);
    }

    public static int computeBytesSize(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.ByteString value) {
        return computeTagSize(fieldNumber) + computeBytesSizeNoTag(value);
    }

    public static int computeByteArraySize(final int fieldNumber, final byte[] value) {
        return computeTagSize(fieldNumber) + computeByteArraySizeNoTag(value);
    }

    public static int computeByteBufferSize(final int fieldNumber, final java.nio.ByteBuffer value) {
        return computeTagSize(fieldNumber) + computeByteBufferSizeNoTag(value);
    }

    public static int computeLazyFieldSize(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.LazyFieldLite value) {
        return computeTagSize(fieldNumber) + computeLazyFieldSizeNoTag(value);
    }

    public static int computeMessageSize(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite value) {
        return computeTagSize(fieldNumber) + computeMessageSizeNoTag(value);
    }

    static int computeMessageSize(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite value, final com.google.crypto.tink.shaded.protobuf.Schema schema) {
        return computeTagSize(fieldNumber) + computeMessageSizeNoTag(value, schema);
    }

    public static int computeMessageSetExtensionSize(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite value) {
        return (computeTagSize(1) * 2) + computeUInt32Size(2, fieldNumber) + computeMessageSize(3, value);
    }

    public static int computeRawMessageSetExtensionSize(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.ByteString value) {
        return (computeTagSize(1) * 2) + computeUInt32Size(2, fieldNumber) + computeBytesSize(3, value);
    }

    public static int computeLazyFieldMessageSetExtensionSize(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.LazyFieldLite value) {
        return (computeTagSize(1) * 2) + computeUInt32Size(2, fieldNumber) + computeLazyFieldSize(3, value);
    }

    public static int computeTagSize(final int fieldNumber) {
        return computeUInt32SizeNoTag(com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(fieldNumber, 0));
    }

    public static int computeInt32SizeNoTag(final int value) {
        if (value >= 0) {
            return computeUInt32SizeNoTag(value);
        }
        return 10;
    }

    public static int computeUInt32SizeNoTag(final int value) {
        if ((value & (-128)) == 0) {
            return 1;
        }
        if ((value & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & value) == 0) {
            return 3;
        }
        if (((-268435456) & value) == 0) {
            return 4;
        }
        return 5;
    }

    public static int computeSInt32SizeNoTag(final int value) {
        return computeUInt32SizeNoTag(encodeZigZag32(value));
    }

    public static int computeFixed32SizeNoTag(final int unused) {
        return 4;
    }

    public static int computeSFixed32SizeNoTag(final int unused) {
        return 4;
    }

    public static int computeInt64SizeNoTag(final long value) {
        return computeUInt64SizeNoTag(value);
    }

    public static int computeUInt64SizeNoTag(long value) {
        if (((-128) & value) == 0) {
            return 1;
        }
        if (value < 0) {
            return 10;
        }
        int n = 2;
        if (((-34359738368L) & value) != 0) {
            n = 2 + 4;
            value >>>= 28;
        }
        if (((-2097152) & value) != 0) {
            n += 2;
            value >>>= 14;
        }
        if (((-16384) & value) != 0) {
            return n + 1;
        }
        return n;
    }

    public static int computeSInt64SizeNoTag(final long value) {
        return computeUInt64SizeNoTag(encodeZigZag64(value));
    }

    public static int computeFixed64SizeNoTag(final long unused) {
        return 8;
    }

    public static int computeSFixed64SizeNoTag(final long unused) {
        return 8;
    }

    public static int computeFloatSizeNoTag(final float unused) {
        return 4;
    }

    public static int computeDoubleSizeNoTag(final double unused) {
        return 8;
    }

    public static int computeBoolSizeNoTag(final boolean unused) {
        return 1;
    }

    public static int computeEnumSizeNoTag(final int value) {
        return computeInt32SizeNoTag(value);
    }

    public static int computeStringSizeNoTag(final java.lang.String value) {
        int length;
        try {
            length = com.google.crypto.tink.shaded.protobuf.Utf8.encodedLength(value);
        } catch (com.google.crypto.tink.shaded.protobuf.Utf8.UnpairedSurrogateException e) {
            byte[] bytes = value.getBytes(com.google.crypto.tink.shaded.protobuf.Internal.UTF_8);
            length = bytes.length;
        }
        return computeLengthDelimitedFieldSize(length);
    }

    public static int computeLazyFieldSizeNoTag(final com.google.crypto.tink.shaded.protobuf.LazyFieldLite value) {
        return computeLengthDelimitedFieldSize(value.getSerializedSize());
    }

    public static int computeBytesSizeNoTag(final com.google.crypto.tink.shaded.protobuf.ByteString value) {
        return computeLengthDelimitedFieldSize(value.size());
    }

    public static int computeByteArraySizeNoTag(final byte[] value) {
        return computeLengthDelimitedFieldSize(value.length);
    }

    public static int computeByteBufferSizeNoTag(final java.nio.ByteBuffer value) {
        return computeLengthDelimitedFieldSize(value.capacity());
    }

    public static int computeMessageSizeNoTag(final com.google.crypto.tink.shaded.protobuf.MessageLite value) {
        return computeLengthDelimitedFieldSize(value.getSerializedSize());
    }

    static int computeMessageSizeNoTag(final com.google.crypto.tink.shaded.protobuf.MessageLite value, final com.google.crypto.tink.shaded.protobuf.Schema schema) {
        return computeLengthDelimitedFieldSize(((com.google.crypto.tink.shaded.protobuf.AbstractMessageLite) value).getSerializedSize(schema));
    }

    static int computeLengthDelimitedFieldSize(int fieldLength) {
        return computeUInt32SizeNoTag(fieldLength) + fieldLength;
    }

    public static int encodeZigZag32(final int n) {
        return (n << 1) ^ (n >> 31);
    }

    public static long encodeZigZag64(final long n) {
        return (n << 1) ^ (n >> 63);
    }

    public final void checkNoSpaceLeft() {
        if (spaceLeft() != 0) {
            throw new java.lang.IllegalStateException("Did not write as much data as expected.");
        }
    }

    public static class OutOfSpaceException extends java.io.IOException {
        private static final java.lang.String MESSAGE = "CodedOutputStream was writing to a flat byte array and ran out of space.";
        private static final long serialVersionUID = -6947486886997889499L;

        OutOfSpaceException() {
            super(MESSAGE);
        }

        OutOfSpaceException(java.lang.String explanationMessage) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + explanationMessage);
        }

        OutOfSpaceException(java.lang.Throwable cause) {
            super(MESSAGE, cause);
        }

        OutOfSpaceException(java.lang.String explanationMessage, java.lang.Throwable cause) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + explanationMessage, cause);
        }
    }

    final void inefficientWriteStringNoTag(java.lang.String value, com.google.crypto.tink.shaded.protobuf.Utf8.UnpairedSurrogateException cause) throws java.io.IOException {
        logger.log(java.util.logging.Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (java.lang.Throwable) cause);
        byte[] bytes = value.getBytes(com.google.crypto.tink.shaded.protobuf.Internal.UTF_8);
        try {
            writeUInt32NoTag(bytes.length);
            writeLazy(bytes, 0, bytes.length);
        } catch (com.google.crypto.tink.shaded.protobuf.CodedOutputStream.OutOfSpaceException e) {
            throw e;
        } catch (java.lang.IndexOutOfBoundsException e2) {
            throw new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.OutOfSpaceException(e2);
        }
    }

    @java.lang.Deprecated
    public final void writeGroup(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite value) throws java.io.IOException {
        writeTag(fieldNumber, 3);
        writeGroupNoTag(value);
        writeTag(fieldNumber, 4);
    }

    @java.lang.Deprecated
    final void writeGroup(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite value, com.google.crypto.tink.shaded.protobuf.Schema schema) throws java.io.IOException {
        writeTag(fieldNumber, 3);
        writeGroupNoTag(value, schema);
        writeTag(fieldNumber, 4);
    }

    @java.lang.Deprecated
    public final void writeGroupNoTag(final com.google.crypto.tink.shaded.protobuf.MessageLite value) throws java.io.IOException {
        value.writeTo(this);
    }

    @java.lang.Deprecated
    final void writeGroupNoTag(final com.google.crypto.tink.shaded.protobuf.MessageLite value, com.google.crypto.tink.shaded.protobuf.Schema schema) throws java.io.IOException {
        schema.writeTo(value, this.wrapper);
    }

    @java.lang.Deprecated
    public static int computeGroupSize(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite value) {
        return (computeTagSize(fieldNumber) * 2) + computeGroupSizeNoTag(value);
    }

    @java.lang.Deprecated
    static int computeGroupSize(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite value, com.google.crypto.tink.shaded.protobuf.Schema schema) {
        return (computeTagSize(fieldNumber) * 2) + computeGroupSizeNoTag(value, schema);
    }

    @java.lang.Deprecated
    public static int computeGroupSizeNoTag(final com.google.crypto.tink.shaded.protobuf.MessageLite value) {
        return value.getSerializedSize();
    }

    @java.lang.Deprecated
    static int computeGroupSizeNoTag(final com.google.crypto.tink.shaded.protobuf.MessageLite value, com.google.crypto.tink.shaded.protobuf.Schema schema) {
        return ((com.google.crypto.tink.shaded.protobuf.AbstractMessageLite) value).getSerializedSize(schema);
    }

    @java.lang.Deprecated
    public final void writeRawVarint32(int value) throws java.io.IOException {
        writeUInt32NoTag(value);
    }

    @java.lang.Deprecated
    public final void writeRawVarint64(long value) throws java.io.IOException {
        writeUInt64NoTag(value);
    }

    @java.lang.Deprecated
    public static int computeRawVarint32Size(final int value) {
        return computeUInt32SizeNoTag(value);
    }

    @java.lang.Deprecated
    public static int computeRawVarint64Size(long value) {
        return computeUInt64SizeNoTag(value);
    }

    @java.lang.Deprecated
    public final void writeRawLittleEndian32(final int value) throws java.io.IOException {
        writeFixed32NoTag(value);
    }

    @java.lang.Deprecated
    public final void writeRawLittleEndian64(final long value) throws java.io.IOException {
        writeFixed64NoTag(value);
    }

    private static class ArrayEncoder extends com.google.crypto.tink.shaded.protobuf.CodedOutputStream {
        private final byte[] buffer;
        private final int limit;
        private final int offset;
        private int position;

        ArrayEncoder(byte[] buffer, int offset, int length) {
            super();
            if (buffer == null) {
                throw new java.lang.NullPointerException("buffer");
            }
            if ((offset | length | (buffer.length - (offset + length))) < 0) {
                throw new java.lang.IllegalArgumentException(java.lang.String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", java.lang.Integer.valueOf(buffer.length), java.lang.Integer.valueOf(offset), java.lang.Integer.valueOf(length)));
            }
            this.buffer = buffer;
            this.offset = offset;
            this.position = offset;
            this.limit = offset + length;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeTag(final int fieldNumber, final int wireType) throws java.io.IOException {
            writeUInt32NoTag(com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(fieldNumber, wireType));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeInt32(final int fieldNumber, final int value) throws java.io.IOException {
            writeTag(fieldNumber, 0);
            writeInt32NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeUInt32(final int fieldNumber, final int value) throws java.io.IOException {
            writeTag(fieldNumber, 0);
            writeUInt32NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeFixed32(final int fieldNumber, final int value) throws java.io.IOException {
            writeTag(fieldNumber, 5);
            writeFixed32NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeUInt64(final int fieldNumber, final long value) throws java.io.IOException {
            writeTag(fieldNumber, 0);
            writeUInt64NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeFixed64(final int fieldNumber, final long value) throws java.io.IOException {
            writeTag(fieldNumber, 1);
            writeFixed64NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeBool(int i, boolean z) throws java.io.IOException {
            writeTag(i, 0);
            write(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeString(final int fieldNumber, final java.lang.String value) throws java.io.IOException {
            writeTag(fieldNumber, 2);
            writeStringNoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeBytes(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.ByteString value) throws java.io.IOException {
            writeTag(fieldNumber, 2);
            writeBytesNoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeByteArray(final int fieldNumber, final byte[] value) throws java.io.IOException {
            writeByteArray(fieldNumber, value, 0, value.length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeByteArray(final int fieldNumber, final byte[] value, final int offset, final int length) throws java.io.IOException {
            writeTag(fieldNumber, 2);
            writeByteArrayNoTag(value, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeByteBuffer(final int fieldNumber, final java.nio.ByteBuffer value) throws java.io.IOException {
            writeTag(fieldNumber, 2);
            writeUInt32NoTag(value.capacity());
            writeRawBytes(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeBytesNoTag(final com.google.crypto.tink.shaded.protobuf.ByteString value) throws java.io.IOException {
            writeUInt32NoTag(value.size());
            value.writeTo(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeByteArrayNoTag(final byte[] value, int offset, int length) throws java.io.IOException {
            writeUInt32NoTag(length);
            write(value, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeRawBytes(final java.nio.ByteBuffer value) throws java.io.IOException {
            if (value.hasArray()) {
                write(value.array(), value.arrayOffset(), value.capacity());
                return;
            }
            java.nio.ByteBuffer duplicated = value.duplicate();
            duplicated.clear();
            write(duplicated);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeMessage(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite value) throws java.io.IOException {
            writeTag(fieldNumber, 2);
            writeMessageNoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        final void writeMessage(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite value, com.google.crypto.tink.shaded.protobuf.Schema schema) throws java.io.IOException {
            writeTag(fieldNumber, 2);
            writeUInt32NoTag(((com.google.crypto.tink.shaded.protobuf.AbstractMessageLite) value).getSerializedSize(schema));
            schema.writeTo(value, this.wrapper);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeMessageSetExtension(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite value) throws java.io.IOException {
            writeTag(1, 3);
            writeUInt32(2, fieldNumber);
            writeMessage(3, value);
            writeTag(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeRawMessageSetExtension(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.ByteString value) throws java.io.IOException {
            writeTag(1, 3);
            writeUInt32(2, fieldNumber);
            writeBytes(3, value);
            writeTag(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeMessageNoTag(final com.google.crypto.tink.shaded.protobuf.MessageLite value) throws java.io.IOException {
            writeUInt32NoTag(value.getSerializedSize());
            value.writeTo(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        final void writeMessageNoTag(final com.google.crypto.tink.shaded.protobuf.MessageLite value, com.google.crypto.tink.shaded.protobuf.Schema schema) throws java.io.IOException {
            writeUInt32NoTag(((com.google.crypto.tink.shaded.protobuf.AbstractMessageLite) value).getSerializedSize(schema));
            schema.writeTo(value, this.wrapper);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        public final void write(byte value) throws java.io.IOException {
            try {
                byte[] bArr = this.buffer;
                int i = this.position;
                this.position = i + 1;
                bArr[i] = value;
            } catch (java.lang.IndexOutOfBoundsException e) {
                throw new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.OutOfSpaceException(java.lang.String.format("Pos: %d, limit: %d, len: %d", java.lang.Integer.valueOf(this.position), java.lang.Integer.valueOf(this.limit), 1), e);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeInt32NoTag(int value) throws java.io.IOException {
            if (value >= 0) {
                writeUInt32NoTag(value);
            } else {
                writeUInt64NoTag(value);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeUInt32NoTag(int value) throws java.io.IOException {
            if (com.google.crypto.tink.shaded.protobuf.CodedOutputStream.HAS_UNSAFE_ARRAY_OPERATIONS && !com.google.crypto.tink.shaded.protobuf.Android.isOnAndroidDevice() && spaceLeft() >= 5) {
                if ((value & (-128)) == 0) {
                    byte[] bArr = this.buffer;
                    int i = this.position;
                    this.position = i + 1;
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putByte(bArr, i, (byte) value);
                    return;
                }
                byte[] bArr2 = this.buffer;
                int i2 = this.position;
                this.position = i2 + 1;
                com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putByte(bArr2, i2, (byte) (value | com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT));
                int value2 = value >>> 7;
                if ((value2 & (-128)) == 0) {
                    byte[] bArr3 = this.buffer;
                    int i3 = this.position;
                    this.position = i3 + 1;
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putByte(bArr3, i3, (byte) value2);
                    return;
                }
                byte[] bArr4 = this.buffer;
                int i4 = this.position;
                this.position = i4 + 1;
                com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putByte(bArr4, i4, (byte) (value2 | com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT));
                int value3 = value2 >>> 7;
                if ((value3 & (-128)) == 0) {
                    byte[] bArr5 = this.buffer;
                    int i5 = this.position;
                    this.position = i5 + 1;
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putByte(bArr5, i5, (byte) value3);
                    return;
                }
                byte[] bArr6 = this.buffer;
                int i6 = this.position;
                this.position = i6 + 1;
                com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putByte(bArr6, i6, (byte) (value3 | com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT));
                int value4 = value3 >>> 7;
                if ((value4 & (-128)) == 0) {
                    byte[] bArr7 = this.buffer;
                    int i7 = this.position;
                    this.position = i7 + 1;
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putByte(bArr7, i7, (byte) value4);
                    return;
                }
                byte[] bArr8 = this.buffer;
                int i8 = this.position;
                this.position = i8 + 1;
                com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putByte(bArr8, i8, (byte) (value4 | com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT));
                byte[] bArr9 = this.buffer;
                int i9 = this.position;
                this.position = i9 + 1;
                com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putByte(bArr9, i9, (byte) (value4 >>> 7));
                return;
            }
            while ((value & (-128)) != 0) {
                try {
                    byte[] bArr10 = this.buffer;
                    int i10 = this.position;
                    this.position = i10 + 1;
                    bArr10[i10] = (byte) ((value & 127) | com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT);
                    value >>>= 7;
                } catch (java.lang.IndexOutOfBoundsException e) {
                    throw new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.OutOfSpaceException(java.lang.String.format("Pos: %d, limit: %d, len: %d", java.lang.Integer.valueOf(this.position), java.lang.Integer.valueOf(this.limit), 1), e);
                }
            }
            byte[] bArr11 = this.buffer;
            int i11 = this.position;
            this.position = i11 + 1;
            bArr11[i11] = (byte) value;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeFixed32NoTag(int value) throws java.io.IOException {
            try {
                byte[] bArr = this.buffer;
                int i = this.position;
                int i2 = i + 1;
                this.position = i2;
                bArr[i] = (byte) (value & 255);
                int i3 = i2 + 1;
                this.position = i3;
                bArr[i2] = (byte) ((value >> 8) & 255);
                int i4 = i3 + 1;
                this.position = i4;
                bArr[i3] = (byte) ((value >> 16) & 255);
                this.position = i4 + 1;
                bArr[i4] = (byte) ((value >> 24) & 255);
            } catch (java.lang.IndexOutOfBoundsException e) {
                throw new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.OutOfSpaceException(java.lang.String.format("Pos: %d, limit: %d, len: %d", java.lang.Integer.valueOf(this.position), java.lang.Integer.valueOf(this.limit), 1), e);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeUInt64NoTag(long value) throws java.io.IOException {
            if (com.google.crypto.tink.shaded.protobuf.CodedOutputStream.HAS_UNSAFE_ARRAY_OPERATIONS && spaceLeft() >= 10) {
                while ((value & (-128)) != 0) {
                    byte[] bArr = this.buffer;
                    int i = this.position;
                    this.position = i + 1;
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putByte(bArr, i, (byte) ((((int) value) & 127) | com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT));
                    value >>>= 7;
                }
                byte[] bArr2 = this.buffer;
                int i2 = this.position;
                this.position = i2 + 1;
                com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putByte(bArr2, i2, (byte) value);
                return;
            }
            while ((value & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.buffer;
                    int i3 = this.position;
                    this.position = i3 + 1;
                    bArr3[i3] = (byte) ((((int) value) & 127) | com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT);
                    value >>>= 7;
                } catch (java.lang.IndexOutOfBoundsException e) {
                    throw new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.OutOfSpaceException(java.lang.String.format("Pos: %d, limit: %d, len: %d", java.lang.Integer.valueOf(this.position), java.lang.Integer.valueOf(this.limit), 1), e);
                }
            }
            byte[] bArr4 = this.buffer;
            int i4 = this.position;
            this.position = i4 + 1;
            bArr4[i4] = (byte) value;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeFixed64NoTag(long value) throws java.io.IOException {
            try {
                byte[] bArr = this.buffer;
                int i = this.position;
                int i2 = i + 1;
                this.position = i2;
                bArr[i] = (byte) (((int) value) & 255);
                int i3 = i2 + 1;
                this.position = i3;
                bArr[i2] = (byte) (((int) (value >> 8)) & 255);
                int i4 = i3 + 1;
                this.position = i4;
                bArr[i3] = (byte) (((int) (value >> 16)) & 255);
                int i5 = i4 + 1;
                this.position = i5;
                bArr[i4] = (byte) (((int) (value >> 24)) & 255);
                int i6 = i5 + 1;
                this.position = i6;
                bArr[i5] = (byte) (((int) (value >> 32)) & 255);
                int i7 = i6 + 1;
                this.position = i7;
                bArr[i6] = (byte) (((int) (value >> 40)) & 255);
                int i8 = i7 + 1;
                this.position = i8;
                bArr[i7] = (byte) (((int) (value >> 48)) & 255);
                this.position = i8 + 1;
                bArr[i8] = (byte) (((int) (value >> 56)) & 255);
            } catch (java.lang.IndexOutOfBoundsException e) {
                throw new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.OutOfSpaceException(java.lang.String.format("Pos: %d, limit: %d, len: %d", java.lang.Integer.valueOf(this.position), java.lang.Integer.valueOf(this.limit), 1), e);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        public final void write(byte[] value, int offset, int length) throws java.io.IOException {
            try {
                java.lang.System.arraycopy(value, offset, this.buffer, this.position, length);
                this.position += length;
            } catch (java.lang.IndexOutOfBoundsException e) {
                throw new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.OutOfSpaceException(java.lang.String.format("Pos: %d, limit: %d, len: %d", java.lang.Integer.valueOf(this.position), java.lang.Integer.valueOf(this.limit), java.lang.Integer.valueOf(length)), e);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        public final void writeLazy(byte[] value, int offset, int length) throws java.io.IOException {
            write(value, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        public final void write(java.nio.ByteBuffer value) throws java.io.IOException {
            int length = value.remaining();
            try {
                value.get(this.buffer, this.position, length);
                this.position += length;
            } catch (java.lang.IndexOutOfBoundsException e) {
                throw new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.OutOfSpaceException(java.lang.String.format("Pos: %d, limit: %d, len: %d", java.lang.Integer.valueOf(this.position), java.lang.Integer.valueOf(this.limit), java.lang.Integer.valueOf(length)), e);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        public final void writeLazy(java.nio.ByteBuffer value) throws java.io.IOException {
            write(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void writeStringNoTag(java.lang.String value) throws java.io.IOException {
            int oldPosition = this.position;
            try {
                int maxLength = value.length() * 3;
                int maxLengthVarIntSize = computeUInt32SizeNoTag(maxLength);
                int minLengthVarIntSize = computeUInt32SizeNoTag(value.length());
                if (minLengthVarIntSize == maxLengthVarIntSize) {
                    int i = oldPosition + minLengthVarIntSize;
                    this.position = i;
                    int newPosition = com.google.crypto.tink.shaded.protobuf.Utf8.encode(value, this.buffer, i, spaceLeft());
                    this.position = oldPosition;
                    int length = (newPosition - oldPosition) - minLengthVarIntSize;
                    writeUInt32NoTag(length);
                    this.position = newPosition;
                } else {
                    int length2 = com.google.crypto.tink.shaded.protobuf.Utf8.encodedLength(value);
                    writeUInt32NoTag(length2);
                    this.position = com.google.crypto.tink.shaded.protobuf.Utf8.encode(value, this.buffer, this.position, spaceLeft());
                }
            } catch (com.google.crypto.tink.shaded.protobuf.Utf8.UnpairedSurrogateException e) {
                this.position = oldPosition;
                inefficientWriteStringNoTag(value, e);
            } catch (java.lang.IndexOutOfBoundsException e2) {
                throw new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.OutOfSpaceException(e2);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void flush() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final int spaceLeft() {
            return this.limit - this.position;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final int getTotalBytesWritten() {
            return this.position - this.offset;
        }
    }

    private static final class HeapNioEncoder extends com.google.crypto.tink.shaded.protobuf.CodedOutputStream.ArrayEncoder {
        private final java.nio.ByteBuffer byteBuffer;
        private int initialPosition;

        HeapNioEncoder(java.nio.ByteBuffer byteBuffer) {
            super(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            this.byteBuffer = byteBuffer;
            this.initialPosition = byteBuffer.position();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream.ArrayEncoder, com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void flush() {
            this.byteBuffer.position(this.initialPosition + getTotalBytesWritten());
        }
    }

    private static final class SafeDirectNioEncoder extends com.google.crypto.tink.shaded.protobuf.CodedOutputStream {
        private final java.nio.ByteBuffer buffer;
        private final int initialPosition;
        private final java.nio.ByteBuffer originalBuffer;

        SafeDirectNioEncoder(java.nio.ByteBuffer buffer) {
            super();
            this.originalBuffer = buffer;
            this.buffer = buffer.duplicate().order(java.nio.ByteOrder.LITTLE_ENDIAN);
            this.initialPosition = buffer.position();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeTag(final int fieldNumber, final int wireType) throws java.io.IOException {
            writeUInt32NoTag(com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(fieldNumber, wireType));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeInt32(final int fieldNumber, final int value) throws java.io.IOException {
            writeTag(fieldNumber, 0);
            writeInt32NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeUInt32(final int fieldNumber, final int value) throws java.io.IOException {
            writeTag(fieldNumber, 0);
            writeUInt32NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeFixed32(final int fieldNumber, final int value) throws java.io.IOException {
            writeTag(fieldNumber, 5);
            writeFixed32NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeUInt64(final int fieldNumber, final long value) throws java.io.IOException {
            writeTag(fieldNumber, 0);
            writeUInt64NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeFixed64(final int fieldNumber, final long value) throws java.io.IOException {
            writeTag(fieldNumber, 1);
            writeFixed64NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeBool(int i, boolean z) throws java.io.IOException {
            writeTag(i, 0);
            write(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeString(final int fieldNumber, final java.lang.String value) throws java.io.IOException {
            writeTag(fieldNumber, 2);
            writeStringNoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeBytes(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.ByteString value) throws java.io.IOException {
            writeTag(fieldNumber, 2);
            writeBytesNoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeByteArray(final int fieldNumber, final byte[] value) throws java.io.IOException {
            writeByteArray(fieldNumber, value, 0, value.length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeByteArray(final int fieldNumber, final byte[] value, final int offset, final int length) throws java.io.IOException {
            writeTag(fieldNumber, 2);
            writeByteArrayNoTag(value, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeByteBuffer(final int fieldNumber, final java.nio.ByteBuffer value) throws java.io.IOException {
            writeTag(fieldNumber, 2);
            writeUInt32NoTag(value.capacity());
            writeRawBytes(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeMessage(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite value) throws java.io.IOException {
            writeTag(fieldNumber, 2);
            writeMessageNoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        void writeMessage(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite value, com.google.crypto.tink.shaded.protobuf.Schema schema) throws java.io.IOException {
            writeTag(fieldNumber, 2);
            writeMessageNoTag(value, schema);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeMessageSetExtension(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite value) throws java.io.IOException {
            writeTag(1, 3);
            writeUInt32(2, fieldNumber);
            writeMessage(3, value);
            writeTag(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeRawMessageSetExtension(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.ByteString value) throws java.io.IOException {
            writeTag(1, 3);
            writeUInt32(2, fieldNumber);
            writeBytes(3, value);
            writeTag(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeMessageNoTag(final com.google.crypto.tink.shaded.protobuf.MessageLite value) throws java.io.IOException {
            writeUInt32NoTag(value.getSerializedSize());
            value.writeTo(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        void writeMessageNoTag(final com.google.crypto.tink.shaded.protobuf.MessageLite value, com.google.crypto.tink.shaded.protobuf.Schema schema) throws java.io.IOException {
            writeUInt32NoTag(((com.google.crypto.tink.shaded.protobuf.AbstractMessageLite) value).getSerializedSize(schema));
            schema.writeTo(value, this.wrapper);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void write(byte value) throws java.io.IOException {
            try {
                this.buffer.put(value);
            } catch (java.nio.BufferOverflowException e) {
                throw new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.OutOfSpaceException(e);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeBytesNoTag(final com.google.crypto.tink.shaded.protobuf.ByteString value) throws java.io.IOException {
            writeUInt32NoTag(value.size());
            value.writeTo(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeByteArrayNoTag(final byte[] value, int offset, int length) throws java.io.IOException {
            writeUInt32NoTag(length);
            write(value, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeRawBytes(final java.nio.ByteBuffer value) throws java.io.IOException {
            if (value.hasArray()) {
                write(value.array(), value.arrayOffset(), value.capacity());
                return;
            }
            java.nio.ByteBuffer duplicated = value.duplicate();
            duplicated.clear();
            write(duplicated);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeInt32NoTag(int value) throws java.io.IOException {
            if (value >= 0) {
                writeUInt32NoTag(value);
            } else {
                writeUInt64NoTag(value);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeUInt32NoTag(int value) throws java.io.IOException {
            while ((value & (-128)) != 0) {
                try {
                    this.buffer.put((byte) ((value & 127) | com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT));
                    value >>>= 7;
                } catch (java.nio.BufferOverflowException e) {
                    throw new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.OutOfSpaceException(e);
                }
            }
            this.buffer.put((byte) value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeFixed32NoTag(int value) throws java.io.IOException {
            try {
                this.buffer.putInt(value);
            } catch (java.nio.BufferOverflowException e) {
                throw new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.OutOfSpaceException(e);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeUInt64NoTag(long value) throws java.io.IOException {
            while (((-128) & value) != 0) {
                try {
                    this.buffer.put((byte) ((((int) value) & 127) | com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT));
                    value >>>= 7;
                } catch (java.nio.BufferOverflowException e) {
                    throw new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.OutOfSpaceException(e);
                }
            }
            this.buffer.put((byte) value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeFixed64NoTag(long value) throws java.io.IOException {
            try {
                this.buffer.putLong(value);
            } catch (java.nio.BufferOverflowException e) {
                throw new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.OutOfSpaceException(e);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void write(byte[] value, int offset, int length) throws java.io.IOException {
            try {
                this.buffer.put(value, offset, length);
            } catch (java.lang.IndexOutOfBoundsException e) {
                throw new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.OutOfSpaceException(e);
            } catch (java.nio.BufferOverflowException e2) {
                throw new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.OutOfSpaceException(e2);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void writeLazy(byte[] value, int offset, int length) throws java.io.IOException {
            write(value, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void write(java.nio.ByteBuffer value) throws java.io.IOException {
            try {
                this.buffer.put(value);
            } catch (java.nio.BufferOverflowException e) {
                throw new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.OutOfSpaceException(e);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void writeLazy(java.nio.ByteBuffer value) throws java.io.IOException {
            write(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeStringNoTag(java.lang.String value) throws java.io.IOException {
            int startPos = this.buffer.position();
            try {
                int maxEncodedSize = value.length() * 3;
                int maxLengthVarIntSize = computeUInt32SizeNoTag(maxEncodedSize);
                int minLengthVarIntSize = computeUInt32SizeNoTag(value.length());
                if (minLengthVarIntSize == maxLengthVarIntSize) {
                    int startOfBytes = this.buffer.position() + minLengthVarIntSize;
                    this.buffer.position(startOfBytes);
                    encode(value);
                    int endOfBytes = this.buffer.position();
                    this.buffer.position(startPos);
                    writeUInt32NoTag(endOfBytes - startOfBytes);
                    this.buffer.position(endOfBytes);
                } else {
                    int length = com.google.crypto.tink.shaded.protobuf.Utf8.encodedLength(value);
                    writeUInt32NoTag(length);
                    encode(value);
                }
            } catch (com.google.crypto.tink.shaded.protobuf.Utf8.UnpairedSurrogateException e) {
                this.buffer.position(startPos);
                inefficientWriteStringNoTag(value, e);
            } catch (java.lang.IllegalArgumentException e2) {
                throw new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.OutOfSpaceException(e2);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void flush() {
            this.originalBuffer.position(this.buffer.position());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public int spaceLeft() {
            return this.buffer.remaining();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public int getTotalBytesWritten() {
            return this.buffer.position() - this.initialPosition;
        }

        private void encode(java.lang.String value) throws java.io.IOException {
            try {
                com.google.crypto.tink.shaded.protobuf.Utf8.encodeUtf8(value, this.buffer);
            } catch (java.lang.IndexOutOfBoundsException e) {
                throw new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.OutOfSpaceException(e);
            }
        }
    }

    private static final class UnsafeDirectNioEncoder extends com.google.crypto.tink.shaded.protobuf.CodedOutputStream {
        private final long address;
        private final java.nio.ByteBuffer buffer;
        private final long initialPosition;
        private final long limit;
        private final long oneVarintLimit;
        private final java.nio.ByteBuffer originalBuffer;
        private long position;

        UnsafeDirectNioEncoder(java.nio.ByteBuffer buffer) {
            super();
            this.originalBuffer = buffer;
            this.buffer = buffer.duplicate().order(java.nio.ByteOrder.LITTLE_ENDIAN);
            long jAddressOffset = com.google.crypto.tink.shaded.protobuf.UnsafeUtil.addressOffset(buffer);
            this.address = jAddressOffset;
            long jPosition = buffer.position() + jAddressOffset;
            this.initialPosition = jPosition;
            long jLimit = jAddressOffset + buffer.limit();
            this.limit = jLimit;
            this.oneVarintLimit = jLimit - 10;
            this.position = jPosition;
        }

        static boolean isSupported() {
            return com.google.crypto.tink.shaded.protobuf.UnsafeUtil.hasUnsafeByteBufferOperations();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeTag(int fieldNumber, int wireType) throws java.io.IOException {
            writeUInt32NoTag(com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(fieldNumber, wireType));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeInt32(int fieldNumber, int value) throws java.io.IOException {
            writeTag(fieldNumber, 0);
            writeInt32NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeUInt32(int fieldNumber, int value) throws java.io.IOException {
            writeTag(fieldNumber, 0);
            writeUInt32NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeFixed32(int fieldNumber, int value) throws java.io.IOException {
            writeTag(fieldNumber, 5);
            writeFixed32NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeUInt64(int fieldNumber, long value) throws java.io.IOException {
            writeTag(fieldNumber, 0);
            writeUInt64NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeFixed64(int fieldNumber, long value) throws java.io.IOException {
            writeTag(fieldNumber, 1);
            writeFixed64NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeBool(int i, boolean z) throws java.io.IOException {
            writeTag(i, 0);
            write(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeString(int fieldNumber, java.lang.String value) throws java.io.IOException {
            writeTag(fieldNumber, 2);
            writeStringNoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeBytes(int fieldNumber, com.google.crypto.tink.shaded.protobuf.ByteString value) throws java.io.IOException {
            writeTag(fieldNumber, 2);
            writeBytesNoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeByteArray(int fieldNumber, byte[] value) throws java.io.IOException {
            writeByteArray(fieldNumber, value, 0, value.length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeByteArray(int fieldNumber, byte[] value, int offset, int length) throws java.io.IOException {
            writeTag(fieldNumber, 2);
            writeByteArrayNoTag(value, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeByteBuffer(int fieldNumber, java.nio.ByteBuffer value) throws java.io.IOException {
            writeTag(fieldNumber, 2);
            writeUInt32NoTag(value.capacity());
            writeRawBytes(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeMessage(int fieldNumber, com.google.crypto.tink.shaded.protobuf.MessageLite value) throws java.io.IOException {
            writeTag(fieldNumber, 2);
            writeMessageNoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        void writeMessage(int fieldNumber, com.google.crypto.tink.shaded.protobuf.MessageLite value, com.google.crypto.tink.shaded.protobuf.Schema schema) throws java.io.IOException {
            writeTag(fieldNumber, 2);
            writeMessageNoTag(value, schema);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeMessageSetExtension(int fieldNumber, com.google.crypto.tink.shaded.protobuf.MessageLite value) throws java.io.IOException {
            writeTag(1, 3);
            writeUInt32(2, fieldNumber);
            writeMessage(3, value);
            writeTag(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeRawMessageSetExtension(int fieldNumber, com.google.crypto.tink.shaded.protobuf.ByteString value) throws java.io.IOException {
            writeTag(1, 3);
            writeUInt32(2, fieldNumber);
            writeBytes(3, value);
            writeTag(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeMessageNoTag(com.google.crypto.tink.shaded.protobuf.MessageLite value) throws java.io.IOException {
            writeUInt32NoTag(value.getSerializedSize());
            value.writeTo(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        void writeMessageNoTag(com.google.crypto.tink.shaded.protobuf.MessageLite value, com.google.crypto.tink.shaded.protobuf.Schema schema) throws java.io.IOException {
            writeUInt32NoTag(((com.google.crypto.tink.shaded.protobuf.AbstractMessageLite) value).getSerializedSize(schema));
            schema.writeTo(value, this.wrapper);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void write(byte value) throws java.io.IOException {
            long j = this.position;
            if (j >= this.limit) {
                throw new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.OutOfSpaceException(java.lang.String.format("Pos: %d, limit: %d, len: %d", java.lang.Long.valueOf(this.position), java.lang.Long.valueOf(this.limit), 1));
            }
            this.position = 1 + j;
            com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putByte(j, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeBytesNoTag(com.google.crypto.tink.shaded.protobuf.ByteString value) throws java.io.IOException {
            writeUInt32NoTag(value.size());
            value.writeTo(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeByteArrayNoTag(byte[] value, int offset, int length) throws java.io.IOException {
            writeUInt32NoTag(length);
            write(value, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeRawBytes(java.nio.ByteBuffer value) throws java.io.IOException {
            if (value.hasArray()) {
                write(value.array(), value.arrayOffset(), value.capacity());
                return;
            }
            java.nio.ByteBuffer duplicated = value.duplicate();
            duplicated.clear();
            write(duplicated);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeInt32NoTag(int value) throws java.io.IOException {
            if (value >= 0) {
                writeUInt32NoTag(value);
            } else {
                writeUInt64NoTag(value);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeUInt32NoTag(int value) throws java.io.IOException {
            if (this.position <= this.oneVarintLimit) {
                while ((value & (-128)) != 0) {
                    long j = this.position;
                    this.position = j + 1;
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putByte(j, (byte) ((value & 127) | com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT));
                    value >>>= 7;
                }
                long j2 = this.position;
                this.position = 1 + j2;
                com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putByte(j2, (byte) value);
                return;
            }
            while (true) {
                long j3 = this.position;
                if (j3 < this.limit) {
                    if ((value & (-128)) == 0) {
                        this.position = 1 + j3;
                        com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putByte(j3, (byte) value);
                        return;
                    } else {
                        this.position = j3 + 1;
                        com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putByte(j3, (byte) ((value & 127) | com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT));
                        value >>>= 7;
                    }
                } else {
                    throw new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.OutOfSpaceException(java.lang.String.format("Pos: %d, limit: %d, len: %d", java.lang.Long.valueOf(this.position), java.lang.Long.valueOf(this.limit), 1));
                }
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeFixed32NoTag(int value) throws java.io.IOException {
            this.buffer.putInt(bufferPos(this.position), value);
            this.position += 4;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeUInt64NoTag(long value) throws java.io.IOException {
            if (this.position <= this.oneVarintLimit) {
                while ((value & (-128)) != 0) {
                    long j = this.position;
                    this.position = j + 1;
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putByte(j, (byte) ((((int) value) & 127) | com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT));
                    value >>>= 7;
                }
                long j2 = this.position;
                this.position = 1 + j2;
                com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putByte(j2, (byte) value);
                return;
            }
            while (true) {
                long j3 = this.position;
                if (j3 >= this.limit) {
                    throw new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.OutOfSpaceException(java.lang.String.format("Pos: %d, limit: %d, len: %d", java.lang.Long.valueOf(this.position), java.lang.Long.valueOf(this.limit), 1));
                }
                if ((value & (-128)) == 0) {
                    this.position = 1 + j3;
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putByte(j3, (byte) value);
                    return;
                } else {
                    this.position = j3 + 1;
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putByte(j3, (byte) ((((int) value) & 127) | com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT));
                    value >>>= 7;
                }
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeFixed64NoTag(long value) throws java.io.IOException {
            this.buffer.putLong(bufferPos(this.position), value);
            this.position += 8;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void write(byte[] value, int offset, int length) throws java.io.IOException {
            if (value != null && offset >= 0 && length >= 0 && value.length - length >= offset) {
                long j = this.limit - length;
                long j2 = this.position;
                if (j >= j2) {
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.copyMemory(value, offset, j2, length);
                    this.position += length;
                    return;
                }
            }
            if (value == null) {
                throw new java.lang.NullPointerException("value");
            }
            throw new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.OutOfSpaceException(java.lang.String.format("Pos: %d, limit: %d, len: %d", java.lang.Long.valueOf(this.position), java.lang.Long.valueOf(this.limit), java.lang.Integer.valueOf(length)));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void writeLazy(byte[] value, int offset, int length) throws java.io.IOException {
            write(value, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void write(java.nio.ByteBuffer value) throws java.io.IOException {
            try {
                int length = value.remaining();
                repositionBuffer(this.position);
                this.buffer.put(value);
                this.position += length;
            } catch (java.nio.BufferOverflowException e) {
                throw new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.OutOfSpaceException(e);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void writeLazy(java.nio.ByteBuffer value) throws java.io.IOException {
            write(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeStringNoTag(java.lang.String value) throws java.io.IOException {
            long prevPos = this.position;
            try {
                int maxEncodedSize = value.length() * 3;
                int maxLengthVarIntSize = computeUInt32SizeNoTag(maxEncodedSize);
                int minLengthVarIntSize = computeUInt32SizeNoTag(value.length());
                if (minLengthVarIntSize == maxLengthVarIntSize) {
                    int stringStart = bufferPos(this.position) + minLengthVarIntSize;
                    this.buffer.position(stringStart);
                    com.google.crypto.tink.shaded.protobuf.Utf8.encodeUtf8(value, this.buffer);
                    int length = this.buffer.position() - stringStart;
                    writeUInt32NoTag(length);
                    this.position += length;
                } else {
                    int length2 = com.google.crypto.tink.shaded.protobuf.Utf8.encodedLength(value);
                    writeUInt32NoTag(length2);
                    repositionBuffer(this.position);
                    com.google.crypto.tink.shaded.protobuf.Utf8.encodeUtf8(value, this.buffer);
                    this.position += length2;
                }
            } catch (com.google.crypto.tink.shaded.protobuf.Utf8.UnpairedSurrogateException e) {
                this.position = prevPos;
                repositionBuffer(prevPos);
                inefficientWriteStringNoTag(value, e);
            } catch (java.lang.IllegalArgumentException e2) {
                throw new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.OutOfSpaceException(e2);
            } catch (java.lang.IndexOutOfBoundsException e3) {
                throw new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.OutOfSpaceException(e3);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void flush() {
            this.originalBuffer.position(bufferPos(this.position));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public int spaceLeft() {
            return (int) (this.limit - this.position);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public int getTotalBytesWritten() {
            return (int) (this.position - this.initialPosition);
        }

        private void repositionBuffer(long pos) {
            this.buffer.position(bufferPos(pos));
        }

        private int bufferPos(long pos) {
            return (int) (pos - this.address);
        }
    }

    private static abstract class AbstractBufferedEncoder extends com.google.crypto.tink.shaded.protobuf.CodedOutputStream {
        final byte[] buffer;
        final int limit;
        int position;
        int totalBytesWritten;

        AbstractBufferedEncoder(int bufferSize) {
            super();
            if (bufferSize < 0) {
                throw new java.lang.IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[java.lang.Math.max(bufferSize, 20)];
            this.buffer = bArr;
            this.limit = bArr.length;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final int spaceLeft() {
            throw new java.lang.UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final int getTotalBytesWritten() {
            return this.totalBytesWritten;
        }

        final void buffer(byte value) {
            byte[] bArr = this.buffer;
            int i = this.position;
            this.position = i + 1;
            bArr[i] = value;
            this.totalBytesWritten++;
        }

        final void bufferTag(final int fieldNumber, final int wireType) {
            bufferUInt32NoTag(com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(fieldNumber, wireType));
        }

        final void bufferInt32NoTag(final int value) {
            if (value >= 0) {
                bufferUInt32NoTag(value);
            } else {
                bufferUInt64NoTag(value);
            }
        }

        final void bufferUInt32NoTag(int value) {
            if (com.google.crypto.tink.shaded.protobuf.CodedOutputStream.HAS_UNSAFE_ARRAY_OPERATIONS) {
                long originalPos = this.position;
                while ((value & (-128)) != 0) {
                    byte[] bArr = this.buffer;
                    int i = this.position;
                    this.position = i + 1;
                    com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putByte(bArr, i, (byte) ((value & 127) | com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT));
                    value >>>= 7;
                }
                byte[] bArr2 = this.buffer;
                int i2 = this.position;
                this.position = i2 + 1;
                com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putByte(bArr2, i2, (byte) value);
                int delta = (int) (this.position - originalPos);
                this.totalBytesWritten += delta;
                return;
            }
            while ((value & (-128)) != 0) {
                byte[] bArr3 = this.buffer;
                int i3 = this.position;
                this.position = i3 + 1;
                bArr3[i3] = (byte) ((value & 127) | com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT);
                this.totalBytesWritten++;
                value >>>= 7;
            }
            byte[] bArr4 = this.buffer;
            int i4 = this.position;
            this.position = i4 + 1;
            bArr4[i4] = (byte) value;
            this.totalBytesWritten++;
        }

        /* JADX WARN: Incorrect condition in loop: B:11:0x0047 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        final void bufferUInt64NoTag(long r12) {
            /*
                r11 = this;
                boolean r0 = com.google.crypto.tink.shaded.protobuf.CodedOutputStream.access$100()
                r1 = 7
                r2 = 0
                r4 = -128(0xffffffffffffff80, double:NaN)
                if (r0 == 0) goto L43
                int r0 = r11.position
                long r6 = (long) r0
            Le:
                long r8 = r12 & r4
                int r0 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
                if (r0 != 0) goto L2f
                byte[] r0 = r11.buffer
                int r1 = r11.position
                int r2 = r1 + 1
                r11.position = r2
                long r1 = (long) r1
                int r3 = (int) r12
                byte r3 = (byte) r3
                com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putByte(r0, r1, r3)
                int r0 = r11.position
                long r0 = (long) r0
                long r0 = r0 - r6
                int r0 = (int) r0
                int r1 = r11.totalBytesWritten
                int r1 = r1 + r0
                r11.totalBytesWritten = r1
                return
            L2f:
                byte[] r0 = r11.buffer
                int r8 = r11.position
                int r9 = r8 + 1
                r11.position = r9
                long r8 = (long) r8
                int r10 = (int) r12
                r10 = r10 & 127(0x7f, float:1.78E-43)
                r10 = r10 | 128(0x80, float:1.794E-43)
                byte r10 = (byte) r10
                com.google.crypto.tink.shaded.protobuf.UnsafeUtil.putByte(r0, r8, r10)
                long r12 = r12 >>> r1
                goto Le
            L43:
                long r6 = r12 & r4
                int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
                if (r0 != 0) goto L5c
                byte[] r0 = r11.buffer
                int r1 = r11.position
                int r2 = r1 + 1
                r11.position = r2
                int r2 = (int) r12
                byte r2 = (byte) r2
                r0[r1] = r2
                int r0 = r11.totalBytesWritten
                int r0 = r0 + 1
                r11.totalBytesWritten = r0
                return
            L5c:
                byte[] r0 = r11.buffer
                int r6 = r11.position
                int r7 = r6 + 1
                r11.position = r7
                int r7 = (int) r12
                r7 = r7 & 127(0x7f, float:1.78E-43)
                r7 = r7 | 128(0x80, float:1.794E-43)
                byte r7 = (byte) r7
                r0[r6] = r7
                int r0 = r11.totalBytesWritten
                int r0 = r0 + 1
                r11.totalBytesWritten = r0
                long r12 = r12 >>> r1
                goto L43
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.CodedOutputStream.AbstractBufferedEncoder.bufferUInt64NoTag(long):void");
        }

        final void bufferFixed32NoTag(int value) {
            byte[] bArr = this.buffer;
            int i = this.position;
            int i2 = i + 1;
            this.position = i2;
            bArr[i] = (byte) (value & 255);
            int i3 = i2 + 1;
            this.position = i3;
            bArr[i2] = (byte) ((value >> 8) & 255);
            int i4 = i3 + 1;
            this.position = i4;
            bArr[i3] = (byte) ((value >> 16) & 255);
            this.position = i4 + 1;
            bArr[i4] = (byte) ((value >> 24) & 255);
            this.totalBytesWritten += 4;
        }

        final void bufferFixed64NoTag(long value) {
            byte[] bArr = this.buffer;
            int i = this.position;
            int i2 = i + 1;
            this.position = i2;
            bArr[i] = (byte) (value & 255);
            int i3 = i2 + 1;
            this.position = i3;
            bArr[i2] = (byte) ((value >> 8) & 255);
            int i4 = i3 + 1;
            this.position = i4;
            bArr[i3] = (byte) ((value >> 16) & 255);
            int i5 = i4 + 1;
            this.position = i5;
            bArr[i4] = (byte) (255 & (value >> 24));
            int i6 = i5 + 1;
            this.position = i6;
            bArr[i5] = (byte) (((int) (value >> 32)) & 255);
            int i7 = i6 + 1;
            this.position = i7;
            bArr[i6] = (byte) (((int) (value >> 40)) & 255);
            int i8 = i7 + 1;
            this.position = i8;
            bArr[i7] = (byte) (((int) (value >> 48)) & 255);
            this.position = i8 + 1;
            bArr[i8] = (byte) (((int) (value >> 56)) & 255);
            this.totalBytesWritten += 8;
        }
    }

    private static final class ByteOutputEncoder extends com.google.crypto.tink.shaded.protobuf.CodedOutputStream.AbstractBufferedEncoder {
        private final com.google.crypto.tink.shaded.protobuf.ByteOutput out;

        ByteOutputEncoder(com.google.crypto.tink.shaded.protobuf.ByteOutput out, int bufferSize) {
            super(bufferSize);
            if (out == null) {
                throw new java.lang.NullPointerException("out");
            }
            this.out = out;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeTag(final int fieldNumber, final int wireType) throws java.io.IOException {
            writeUInt32NoTag(com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(fieldNumber, wireType));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeInt32(final int fieldNumber, final int value) throws java.io.IOException {
            flushIfNotAvailable(20);
            bufferTag(fieldNumber, 0);
            bufferInt32NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeUInt32(final int fieldNumber, final int value) throws java.io.IOException {
            flushIfNotAvailable(20);
            bufferTag(fieldNumber, 0);
            bufferUInt32NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeFixed32(final int fieldNumber, final int value) throws java.io.IOException {
            flushIfNotAvailable(14);
            bufferTag(fieldNumber, 5);
            bufferFixed32NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeUInt64(final int fieldNumber, final long value) throws java.io.IOException {
            flushIfNotAvailable(20);
            bufferTag(fieldNumber, 0);
            bufferUInt64NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeFixed64(final int fieldNumber, final long value) throws java.io.IOException {
            flushIfNotAvailable(18);
            bufferTag(fieldNumber, 1);
            bufferFixed64NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeBool(int i, boolean z) throws java.io.IOException {
            flushIfNotAvailable(11);
            bufferTag(i, 0);
            buffer(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeString(final int fieldNumber, final java.lang.String value) throws java.io.IOException {
            writeTag(fieldNumber, 2);
            writeStringNoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeBytes(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.ByteString value) throws java.io.IOException {
            writeTag(fieldNumber, 2);
            writeBytesNoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeByteArray(final int fieldNumber, final byte[] value) throws java.io.IOException {
            writeByteArray(fieldNumber, value, 0, value.length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeByteArray(final int fieldNumber, final byte[] value, final int offset, final int length) throws java.io.IOException {
            writeTag(fieldNumber, 2);
            writeByteArrayNoTag(value, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeByteBuffer(final int fieldNumber, final java.nio.ByteBuffer value) throws java.io.IOException {
            writeTag(fieldNumber, 2);
            writeUInt32NoTag(value.capacity());
            writeRawBytes(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeBytesNoTag(final com.google.crypto.tink.shaded.protobuf.ByteString value) throws java.io.IOException {
            writeUInt32NoTag(value.size());
            value.writeTo(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeByteArrayNoTag(final byte[] value, int offset, int length) throws java.io.IOException {
            writeUInt32NoTag(length);
            write(value, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeRawBytes(final java.nio.ByteBuffer value) throws java.io.IOException {
            if (value.hasArray()) {
                write(value.array(), value.arrayOffset(), value.capacity());
                return;
            }
            java.nio.ByteBuffer duplicated = value.duplicate();
            duplicated.clear();
            write(duplicated);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeMessage(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite value) throws java.io.IOException {
            writeTag(fieldNumber, 2);
            writeMessageNoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        void writeMessage(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite value, com.google.crypto.tink.shaded.protobuf.Schema schema) throws java.io.IOException {
            writeTag(fieldNumber, 2);
            writeMessageNoTag(value, schema);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeMessageSetExtension(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite value) throws java.io.IOException {
            writeTag(1, 3);
            writeUInt32(2, fieldNumber);
            writeMessage(3, value);
            writeTag(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeRawMessageSetExtension(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.ByteString value) throws java.io.IOException {
            writeTag(1, 3);
            writeUInt32(2, fieldNumber);
            writeBytes(3, value);
            writeTag(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeMessageNoTag(final com.google.crypto.tink.shaded.protobuf.MessageLite value) throws java.io.IOException {
            writeUInt32NoTag(value.getSerializedSize());
            value.writeTo(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        void writeMessageNoTag(final com.google.crypto.tink.shaded.protobuf.MessageLite value, com.google.crypto.tink.shaded.protobuf.Schema schema) throws java.io.IOException {
            writeUInt32NoTag(((com.google.crypto.tink.shaded.protobuf.AbstractMessageLite) value).getSerializedSize(schema));
            schema.writeTo(value, this.wrapper);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void write(byte value) throws java.io.IOException {
            if (this.position == this.limit) {
                doFlush();
            }
            buffer(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeInt32NoTag(int value) throws java.io.IOException {
            if (value >= 0) {
                writeUInt32NoTag(value);
            } else {
                writeUInt64NoTag(value);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeUInt32NoTag(int value) throws java.io.IOException {
            flushIfNotAvailable(5);
            bufferUInt32NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeFixed32NoTag(final int value) throws java.io.IOException {
            flushIfNotAvailable(4);
            bufferFixed32NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeUInt64NoTag(long value) throws java.io.IOException {
            flushIfNotAvailable(10);
            bufferUInt64NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeFixed64NoTag(final long value) throws java.io.IOException {
            flushIfNotAvailable(8);
            bufferFixed64NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeStringNoTag(java.lang.String value) throws java.io.IOException {
            int maxLength = value.length() * 3;
            int maxLengthVarIntSize = computeUInt32SizeNoTag(maxLength);
            if (maxLengthVarIntSize + maxLength > this.limit) {
                byte[] encodedBytes = new byte[maxLength];
                int actualLength = com.google.crypto.tink.shaded.protobuf.Utf8.encode(value, encodedBytes, 0, maxLength);
                writeUInt32NoTag(actualLength);
                writeLazy(encodedBytes, 0, actualLength);
                return;
            }
            if (maxLengthVarIntSize + maxLength > this.limit - this.position) {
                doFlush();
            }
            int oldPosition = this.position;
            try {
                int minLengthVarIntSize = computeUInt32SizeNoTag(value.length());
                if (minLengthVarIntSize == maxLengthVarIntSize) {
                    this.position = oldPosition + minLengthVarIntSize;
                    int newPosition = com.google.crypto.tink.shaded.protobuf.Utf8.encode(value, this.buffer, this.position, this.limit - this.position);
                    this.position = oldPosition;
                    int length = (newPosition - oldPosition) - minLengthVarIntSize;
                    bufferUInt32NoTag(length);
                    this.position = newPosition;
                    this.totalBytesWritten += length;
                } else {
                    int length2 = com.google.crypto.tink.shaded.protobuf.Utf8.encodedLength(value);
                    bufferUInt32NoTag(length2);
                    this.position = com.google.crypto.tink.shaded.protobuf.Utf8.encode(value, this.buffer, this.position, length2);
                    this.totalBytesWritten += length2;
                }
            } catch (com.google.crypto.tink.shaded.protobuf.Utf8.UnpairedSurrogateException e) {
                this.totalBytesWritten -= this.position - oldPosition;
                this.position = oldPosition;
                inefficientWriteStringNoTag(value, e);
            } catch (java.lang.IndexOutOfBoundsException e2) {
                throw new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.OutOfSpaceException(e2);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void flush() throws java.io.IOException {
            if (this.position > 0) {
                doFlush();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void write(byte[] value, int offset, int length) throws java.io.IOException {
            flush();
            this.out.write(value, offset, length);
            this.totalBytesWritten += length;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void writeLazy(byte[] value, int offset, int length) throws java.io.IOException {
            flush();
            this.out.writeLazy(value, offset, length);
            this.totalBytesWritten += length;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void write(java.nio.ByteBuffer value) throws java.io.IOException {
            flush();
            int length = value.remaining();
            this.out.write(value);
            this.totalBytesWritten += length;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void writeLazy(java.nio.ByteBuffer value) throws java.io.IOException {
            flush();
            int length = value.remaining();
            this.out.writeLazy(value);
            this.totalBytesWritten += length;
        }

        private void flushIfNotAvailable(int requiredSize) throws java.io.IOException {
            if (this.limit - this.position < requiredSize) {
                doFlush();
            }
        }

        private void doFlush() throws java.io.IOException {
            this.out.write(this.buffer, 0, this.position);
            this.position = 0;
        }
    }

    private static final class OutputStreamEncoder extends com.google.crypto.tink.shaded.protobuf.CodedOutputStream.AbstractBufferedEncoder {
        private final java.io.OutputStream out;

        OutputStreamEncoder(java.io.OutputStream out, int bufferSize) {
            super(bufferSize);
            if (out == null) {
                throw new java.lang.NullPointerException("out");
            }
            this.out = out;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeTag(final int fieldNumber, final int wireType) throws java.io.IOException {
            writeUInt32NoTag(com.google.crypto.tink.shaded.protobuf.WireFormat.makeTag(fieldNumber, wireType));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeInt32(final int fieldNumber, final int value) throws java.io.IOException {
            flushIfNotAvailable(20);
            bufferTag(fieldNumber, 0);
            bufferInt32NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeUInt32(final int fieldNumber, final int value) throws java.io.IOException {
            flushIfNotAvailable(20);
            bufferTag(fieldNumber, 0);
            bufferUInt32NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeFixed32(final int fieldNumber, final int value) throws java.io.IOException {
            flushIfNotAvailable(14);
            bufferTag(fieldNumber, 5);
            bufferFixed32NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeUInt64(final int fieldNumber, final long value) throws java.io.IOException {
            flushIfNotAvailable(20);
            bufferTag(fieldNumber, 0);
            bufferUInt64NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeFixed64(final int fieldNumber, final long value) throws java.io.IOException {
            flushIfNotAvailable(18);
            bufferTag(fieldNumber, 1);
            bufferFixed64NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeBool(int i, boolean z) throws java.io.IOException {
            flushIfNotAvailable(11);
            bufferTag(i, 0);
            buffer(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeString(final int fieldNumber, final java.lang.String value) throws java.io.IOException {
            writeTag(fieldNumber, 2);
            writeStringNoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeBytes(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.ByteString value) throws java.io.IOException {
            writeTag(fieldNumber, 2);
            writeBytesNoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeByteArray(final int fieldNumber, final byte[] value) throws java.io.IOException {
            writeByteArray(fieldNumber, value, 0, value.length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeByteArray(final int fieldNumber, final byte[] value, final int offset, final int length) throws java.io.IOException {
            writeTag(fieldNumber, 2);
            writeByteArrayNoTag(value, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeByteBuffer(final int fieldNumber, final java.nio.ByteBuffer value) throws java.io.IOException {
            writeTag(fieldNumber, 2);
            writeUInt32NoTag(value.capacity());
            writeRawBytes(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeBytesNoTag(final com.google.crypto.tink.shaded.protobuf.ByteString value) throws java.io.IOException {
            writeUInt32NoTag(value.size());
            value.writeTo(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeByteArrayNoTag(final byte[] value, int offset, int length) throws java.io.IOException {
            writeUInt32NoTag(length);
            write(value, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeRawBytes(final java.nio.ByteBuffer value) throws java.io.IOException {
            if (value.hasArray()) {
                write(value.array(), value.arrayOffset(), value.capacity());
                return;
            }
            java.nio.ByteBuffer duplicated = value.duplicate();
            duplicated.clear();
            write(duplicated);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeMessage(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite value) throws java.io.IOException {
            writeTag(fieldNumber, 2);
            writeMessageNoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        void writeMessage(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite value, com.google.crypto.tink.shaded.protobuf.Schema schema) throws java.io.IOException {
            writeTag(fieldNumber, 2);
            writeMessageNoTag(value, schema);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeMessageSetExtension(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.MessageLite value) throws java.io.IOException {
            writeTag(1, 3);
            writeUInt32(2, fieldNumber);
            writeMessage(3, value);
            writeTag(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeRawMessageSetExtension(final int fieldNumber, final com.google.crypto.tink.shaded.protobuf.ByteString value) throws java.io.IOException {
            writeTag(1, 3);
            writeUInt32(2, fieldNumber);
            writeBytes(3, value);
            writeTag(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeMessageNoTag(final com.google.crypto.tink.shaded.protobuf.MessageLite value) throws java.io.IOException {
            writeUInt32NoTag(value.getSerializedSize());
            value.writeTo(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        void writeMessageNoTag(final com.google.crypto.tink.shaded.protobuf.MessageLite value, com.google.crypto.tink.shaded.protobuf.Schema schema) throws java.io.IOException {
            writeUInt32NoTag(((com.google.crypto.tink.shaded.protobuf.AbstractMessageLite) value).getSerializedSize(schema));
            schema.writeTo(value, this.wrapper);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void write(byte value) throws java.io.IOException {
            if (this.position == this.limit) {
                doFlush();
            }
            buffer(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeInt32NoTag(int value) throws java.io.IOException {
            if (value >= 0) {
                writeUInt32NoTag(value);
            } else {
                writeUInt64NoTag(value);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeUInt32NoTag(int value) throws java.io.IOException {
            flushIfNotAvailable(5);
            bufferUInt32NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeFixed32NoTag(final int value) throws java.io.IOException {
            flushIfNotAvailable(4);
            bufferFixed32NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeUInt64NoTag(long value) throws java.io.IOException {
            flushIfNotAvailable(10);
            bufferUInt64NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeFixed64NoTag(final long value) throws java.io.IOException {
            flushIfNotAvailable(8);
            bufferFixed64NoTag(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void writeStringNoTag(java.lang.String value) throws java.io.IOException {
            int length;
            try {
                int maxLength = value.length() * 3;
                int maxLengthVarIntSize = computeUInt32SizeNoTag(maxLength);
                if (maxLengthVarIntSize + maxLength > this.limit) {
                    byte[] encodedBytes = new byte[maxLength];
                    int actualLength = com.google.crypto.tink.shaded.protobuf.Utf8.encode(value, encodedBytes, 0, maxLength);
                    writeUInt32NoTag(actualLength);
                    writeLazy(encodedBytes, 0, actualLength);
                    return;
                }
                if (maxLengthVarIntSize + maxLength > this.limit - this.position) {
                    doFlush();
                }
                int minLengthVarIntSize = computeUInt32SizeNoTag(value.length());
                int oldPosition = this.position;
                try {
                    if (minLengthVarIntSize == maxLengthVarIntSize) {
                        this.position = oldPosition + minLengthVarIntSize;
                        int newPosition = com.google.crypto.tink.shaded.protobuf.Utf8.encode(value, this.buffer, this.position, this.limit - this.position);
                        this.position = oldPosition;
                        length = (newPosition - oldPosition) - minLengthVarIntSize;
                        bufferUInt32NoTag(length);
                        this.position = newPosition;
                    } else {
                        length = com.google.crypto.tink.shaded.protobuf.Utf8.encodedLength(value);
                        bufferUInt32NoTag(length);
                        this.position = com.google.crypto.tink.shaded.protobuf.Utf8.encode(value, this.buffer, this.position, length);
                    }
                    this.totalBytesWritten += length;
                } catch (com.google.crypto.tink.shaded.protobuf.Utf8.UnpairedSurrogateException e) {
                    this.totalBytesWritten -= this.position - oldPosition;
                    this.position = oldPosition;
                    throw e;
                } catch (java.lang.ArrayIndexOutOfBoundsException e2) {
                    throw new com.google.crypto.tink.shaded.protobuf.CodedOutputStream.OutOfSpaceException(e2);
                }
            } catch (com.google.crypto.tink.shaded.protobuf.Utf8.UnpairedSurrogateException e3) {
                inefficientWriteStringNoTag(value, e3);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void flush() throws java.io.IOException {
            if (this.position > 0) {
                doFlush();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void write(byte[] value, int offset, int length) throws java.io.IOException {
            if (this.limit - this.position >= length) {
                java.lang.System.arraycopy(value, offset, this.buffer, this.position, length);
                this.position += length;
                this.totalBytesWritten += length;
                return;
            }
            int bytesWritten = this.limit - this.position;
            java.lang.System.arraycopy(value, offset, this.buffer, this.position, bytesWritten);
            int offset2 = offset + bytesWritten;
            int length2 = length - bytesWritten;
            this.position = this.limit;
            this.totalBytesWritten += bytesWritten;
            doFlush();
            if (length2 <= this.limit) {
                java.lang.System.arraycopy(value, offset2, this.buffer, 0, length2);
                this.position = length2;
            } else {
                this.out.write(value, offset2, length2);
            }
            this.totalBytesWritten += length2;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void writeLazy(byte[] value, int offset, int length) throws java.io.IOException {
            write(value, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void write(java.nio.ByteBuffer value) throws java.io.IOException {
            int length = value.remaining();
            if (this.limit - this.position >= length) {
                value.get(this.buffer, this.position, length);
                this.position += length;
                this.totalBytesWritten += length;
                return;
            }
            int bytesWritten = this.limit - this.position;
            value.get(this.buffer, this.position, bytesWritten);
            int length2 = length - bytesWritten;
            this.position = this.limit;
            this.totalBytesWritten += bytesWritten;
            doFlush();
            while (length2 > this.limit) {
                value.get(this.buffer, 0, this.limit);
                this.out.write(this.buffer, 0, this.limit);
                length2 -= this.limit;
                this.totalBytesWritten += this.limit;
            }
            value.get(this.buffer, 0, length2);
            this.position = length2;
            this.totalBytesWritten += length2;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.ByteOutput
        public void writeLazy(java.nio.ByteBuffer value) throws java.io.IOException {
            write(value);
        }

        private void flushIfNotAvailable(int requiredSize) throws java.io.IOException {
            if (this.limit - this.position < requiredSize) {
                doFlush();
            }
        }

        private void doFlush() throws java.io.IOException {
            this.out.write(this.buffer, 0, this.position);
            this.position = 0;
        }
    }
}
