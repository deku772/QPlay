package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class ByteString implements java.lang.Iterable<java.lang.Byte>, java.io.Serializable {
    static final int CONCATENATE_BY_COPY_SIZE = 128;
    public static final com.google.crypto.tink.shaded.protobuf.ByteString EMPTY = new com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString(com.google.crypto.tink.shaded.protobuf.Internal.EMPTY_BYTE_ARRAY);
    static final int MAX_READ_FROM_CHUNK_SIZE = 8192;
    static final int MIN_READ_FROM_CHUNK_SIZE = 256;
    private static final int UNSIGNED_BYTE_MASK = 255;
    private static final java.util.Comparator<com.google.crypto.tink.shaded.protobuf.ByteString> UNSIGNED_LEXICOGRAPHICAL_COMPARATOR;
    private static final com.google.crypto.tink.shaded.protobuf.ByteString.ByteArrayCopier byteArrayCopier;
    private int hash = 0;

    private interface ByteArrayCopier {
        byte[] copyFrom(byte[] bytes, int offset, int size);
    }

    public interface ByteIterator extends java.util.Iterator<java.lang.Byte> {
        byte nextByte();
    }

    public abstract java.nio.ByteBuffer asReadOnlyByteBuffer();

    public abstract java.util.List<java.nio.ByteBuffer> asReadOnlyByteBufferList();

    public abstract byte byteAt(int index);

    public abstract void copyTo(java.nio.ByteBuffer target);

    protected abstract void copyToInternal(byte[] target, int sourceOffset, int targetOffset, int numberToCopy);

    public abstract boolean equals(java.lang.Object o);

    protected abstract int getTreeDepth();

    abstract byte internalByteAt(int index);

    protected abstract boolean isBalanced();

    public abstract boolean isValidUtf8();

    public abstract com.google.crypto.tink.shaded.protobuf.CodedInputStream newCodedInput();

    public abstract java.io.InputStream newInput();

    protected abstract int partialHash(int h, int offset, int length);

    protected abstract int partialIsValidUtf8(int state, int offset, int length);

    public abstract int size();

    public abstract com.google.crypto.tink.shaded.protobuf.ByteString substring(int beginIndex, int endIndex);

    protected abstract java.lang.String toStringInternal(java.nio.charset.Charset charset);

    abstract void writeTo(com.google.crypto.tink.shaded.protobuf.ByteOutput byteOutput) throws java.io.IOException;

    public abstract void writeTo(java.io.OutputStream out) throws java.io.IOException;

    abstract void writeToInternal(java.io.OutputStream out, int sourceOffset, int numberToWrite) throws java.io.IOException;

    abstract void writeToReverse(com.google.crypto.tink.shaded.protobuf.ByteOutput byteOutput) throws java.io.IOException;

    static {
        byteArrayCopier = com.google.crypto.tink.shaded.protobuf.Android.isOnAndroidDevice() ? new com.google.crypto.tink.shaded.protobuf.ByteString.SystemByteArrayCopier() : new com.google.crypto.tink.shaded.protobuf.ByteString.ArraysByteArrayCopier();
        UNSIGNED_LEXICOGRAPHICAL_COMPARATOR = new java.util.Comparator<com.google.crypto.tink.shaded.protobuf.ByteString>() { // from class: com.google.crypto.tink.shaded.protobuf.ByteString.2
            /* JADX WARN: Type inference failed for: r0v0, types: [com.google.crypto.tink.shaded.protobuf.ByteString$ByteIterator] */
            /* JADX WARN: Type inference failed for: r1v0, types: [com.google.crypto.tink.shaded.protobuf.ByteString$ByteIterator] */
            @Override // java.util.Comparator
            public int compare(com.google.crypto.tink.shaded.protobuf.ByteString former, com.google.crypto.tink.shaded.protobuf.ByteString latter) {
                ?? Iterator2 = former.iterator2();
                ?? Iterator22 = latter.iterator2();
                while (Iterator2.hasNext() && Iterator22.hasNext()) {
                    int result = java.lang.Integer.compare(com.google.crypto.tink.shaded.protobuf.ByteString.toInt(Iterator2.nextByte()), com.google.crypto.tink.shaded.protobuf.ByteString.toInt(Iterator22.nextByte()));
                    if (result != 0) {
                        return result;
                    }
                }
                return java.lang.Integer.compare(former.size(), latter.size());
            }
        };
    }

    private static final class SystemByteArrayCopier implements com.google.crypto.tink.shaded.protobuf.ByteString.ByteArrayCopier {
        private SystemByteArrayCopier() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.ByteArrayCopier
        public byte[] copyFrom(byte[] bytes, int offset, int size) {
            byte[] copy = new byte[size];
            java.lang.System.arraycopy(bytes, offset, copy, 0, size);
            return copy;
        }
    }

    private static final class ArraysByteArrayCopier implements com.google.crypto.tink.shaded.protobuf.ByteString.ByteArrayCopier {
        private ArraysByteArrayCopier() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.ByteArrayCopier
        public byte[] copyFrom(byte[] bytes, int offset, int size) {
            return java.util.Arrays.copyOfRange(bytes, offset, offset + size);
        }
    }

    ByteString() {
    }

    @Override // java.lang.Iterable
    /* renamed from: iterator, reason: merged with bridge method [inline-methods] */
    public java.util.Iterator<java.lang.Byte> iterator2() {
        return new com.google.crypto.tink.shaded.protobuf.ByteString.AbstractByteIterator() { // from class: com.google.crypto.tink.shaded.protobuf.ByteString.1
            private final int limit;
            private int position = 0;

            {
                this.limit = com.google.crypto.tink.shaded.protobuf.ByteString.this.size();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.position < this.limit;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.ByteString.ByteIterator
            public byte nextByte() {
                int currentPos = this.position;
                if (currentPos >= this.limit) {
                    throw new java.util.NoSuchElementException();
                }
                this.position = currentPos + 1;
                return com.google.crypto.tink.shaded.protobuf.ByteString.this.internalByteAt(currentPos);
            }
        };
    }

    static abstract class AbstractByteIterator implements com.google.crypto.tink.shaded.protobuf.ByteString.ByteIterator {
        AbstractByteIterator() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public final java.lang.Byte next() {
            return java.lang.Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    public final boolean isEmpty() {
        return size() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int toInt(byte value) {
        return value & com.google.common.primitives.UnsignedBytes.MAX_VALUE;
    }

    public static java.util.Comparator<com.google.crypto.tink.shaded.protobuf.ByteString> unsignedLexicographicalComparator() {
        return UNSIGNED_LEXICOGRAPHICAL_COMPARATOR;
    }

    public final com.google.crypto.tink.shaded.protobuf.ByteString substring(int beginIndex) {
        return substring(beginIndex, size());
    }

    public final boolean startsWith(com.google.crypto.tink.shaded.protobuf.ByteString prefix) {
        return size() >= prefix.size() && substring(0, prefix.size()).equals(prefix);
    }

    public final boolean endsWith(com.google.crypto.tink.shaded.protobuf.ByteString suffix) {
        return size() >= suffix.size() && substring(size() - suffix.size()).equals(suffix);
    }

    public static com.google.crypto.tink.shaded.protobuf.ByteString copyFrom(byte[] bytes, int offset, int size) {
        checkRange(offset, offset + size, bytes.length);
        return new com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString(byteArrayCopier.copyFrom(bytes, offset, size));
    }

    public static com.google.crypto.tink.shaded.protobuf.ByteString copyFrom(byte[] bytes) {
        return copyFrom(bytes, 0, bytes.length);
    }

    static com.google.crypto.tink.shaded.protobuf.ByteString wrap(java.nio.ByteBuffer buffer) {
        if (buffer.hasArray()) {
            int offset = buffer.arrayOffset();
            return wrap(buffer.array(), buffer.position() + offset, buffer.remaining());
        }
        return new com.google.crypto.tink.shaded.protobuf.NioByteString(buffer);
    }

    static com.google.crypto.tink.shaded.protobuf.ByteString wrap(byte[] bytes) {
        return new com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString(bytes);
    }

    static com.google.crypto.tink.shaded.protobuf.ByteString wrap(byte[] bytes, int offset, int length) {
        return new com.google.crypto.tink.shaded.protobuf.ByteString.BoundedByteString(bytes, offset, length);
    }

    public static com.google.crypto.tink.shaded.protobuf.ByteString copyFrom(java.nio.ByteBuffer bytes, int size) {
        checkRange(0, size, bytes.remaining());
        byte[] copy = new byte[size];
        bytes.get(copy);
        return new com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString(copy);
    }

    public static com.google.crypto.tink.shaded.protobuf.ByteString copyFrom(java.nio.ByteBuffer bytes) {
        return copyFrom(bytes, bytes.remaining());
    }

    public static com.google.crypto.tink.shaded.protobuf.ByteString copyFrom(java.lang.String text, java.lang.String charsetName) throws java.io.UnsupportedEncodingException {
        return new com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString(text.getBytes(charsetName));
    }

    public static com.google.crypto.tink.shaded.protobuf.ByteString copyFrom(java.lang.String text, java.nio.charset.Charset charset) {
        return new com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString(text.getBytes(charset));
    }

    public static com.google.crypto.tink.shaded.protobuf.ByteString copyFromUtf8(java.lang.String text) {
        return new com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString(text.getBytes(com.google.crypto.tink.shaded.protobuf.Internal.UTF_8));
    }

    public static com.google.crypto.tink.shaded.protobuf.ByteString readFrom(java.io.InputStream streamToDrain) throws java.io.IOException {
        return readFrom(streamToDrain, MIN_READ_FROM_CHUNK_SIZE, MAX_READ_FROM_CHUNK_SIZE);
    }

    public static com.google.crypto.tink.shaded.protobuf.ByteString readFrom(java.io.InputStream streamToDrain, int chunkSize) throws java.io.IOException {
        return readFrom(streamToDrain, chunkSize, chunkSize);
    }

    public static com.google.crypto.tink.shaded.protobuf.ByteString readFrom(java.io.InputStream streamToDrain, int minChunkSize, int maxChunkSize) throws java.io.IOException {
        java.util.Collection<com.google.crypto.tink.shaded.protobuf.ByteString> results = new java.util.ArrayList<>();
        int chunkSize = minChunkSize;
        while (true) {
            com.google.crypto.tink.shaded.protobuf.ByteString chunk = readChunk(streamToDrain, chunkSize);
            if (chunk != null) {
                results.add(chunk);
                chunkSize = java.lang.Math.min(chunkSize * 2, maxChunkSize);
            } else {
                return copyFrom(results);
            }
        }
    }

    private static com.google.crypto.tink.shaded.protobuf.ByteString readChunk(java.io.InputStream in, final int chunkSize) throws java.io.IOException {
        byte[] buf = new byte[chunkSize];
        int bytesRead = 0;
        while (bytesRead < chunkSize) {
            int count = in.read(buf, bytesRead, chunkSize - bytesRead);
            if (count == -1) {
                break;
            }
            bytesRead += count;
        }
        if (bytesRead == 0) {
            return null;
        }
        return copyFrom(buf, 0, bytesRead);
    }

    public final com.google.crypto.tink.shaded.protobuf.ByteString concat(com.google.crypto.tink.shaded.protobuf.ByteString other) {
        if (Integer.MAX_VALUE - size() < other.size()) {
            throw new java.lang.IllegalArgumentException("ByteString would be too long: " + size() + "+" + other.size());
        }
        return com.google.crypto.tink.shaded.protobuf.RopeByteString.concatenate(this, other);
    }

    public static com.google.crypto.tink.shaded.protobuf.ByteString copyFrom(java.lang.Iterable<com.google.crypto.tink.shaded.protobuf.ByteString> byteStrings) {
        int tempSize;
        if (!(byteStrings instanceof java.util.Collection)) {
            tempSize = 0;
            java.util.Iterator<com.google.crypto.tink.shaded.protobuf.ByteString> iter = byteStrings.iterator();
            while (iter.hasNext()) {
                iter.next();
                tempSize++;
            }
        } else {
            tempSize = ((java.util.Collection) byteStrings).size();
        }
        if (tempSize == 0) {
            return EMPTY;
        }
        return balancedConcat(byteStrings.iterator(), tempSize);
    }

    private static com.google.crypto.tink.shaded.protobuf.ByteString balancedConcat(java.util.Iterator<com.google.crypto.tink.shaded.protobuf.ByteString> iterator, int length) {
        if (length < 1) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format("length (%s) must be >= 1", java.lang.Integer.valueOf(length)));
        }
        if (length == 1) {
            com.google.crypto.tink.shaded.protobuf.ByteString result = iterator.next();
            return result;
        }
        int halfLength = length >>> 1;
        com.google.crypto.tink.shaded.protobuf.ByteString left = balancedConcat(iterator, halfLength);
        com.google.crypto.tink.shaded.protobuf.ByteString right = balancedConcat(iterator, length - halfLength);
        com.google.crypto.tink.shaded.protobuf.ByteString result2 = left.concat(right);
        return result2;
    }

    public void copyTo(byte[] target, int offset) {
        copyTo(target, 0, offset, size());
    }

    @java.lang.Deprecated
    public final void copyTo(byte[] target, int sourceOffset, int targetOffset, int numberToCopy) {
        checkRange(sourceOffset, sourceOffset + numberToCopy, size());
        checkRange(targetOffset, targetOffset + numberToCopy, target.length);
        if (numberToCopy > 0) {
            copyToInternal(target, sourceOffset, targetOffset, numberToCopy);
        }
    }

    public final byte[] toByteArray() {
        int size = size();
        if (size == 0) {
            return com.google.crypto.tink.shaded.protobuf.Internal.EMPTY_BYTE_ARRAY;
        }
        byte[] result = new byte[size];
        copyToInternal(result, 0, 0, size);
        return result;
    }

    final void writeTo(java.io.OutputStream out, int sourceOffset, int numberToWrite) throws java.io.IOException {
        checkRange(sourceOffset, sourceOffset + numberToWrite, size());
        if (numberToWrite > 0) {
            writeToInternal(out, sourceOffset, numberToWrite);
        }
    }

    public final java.lang.String toString(java.lang.String charsetName) throws java.io.UnsupportedEncodingException {
        try {
            return toString(java.nio.charset.Charset.forName(charsetName));
        } catch (java.nio.charset.UnsupportedCharsetException e) {
            java.io.UnsupportedEncodingException exception = new java.io.UnsupportedEncodingException(charsetName);
            exception.initCause(e);
            throw exception;
        }
    }

    public final java.lang.String toString(java.nio.charset.Charset charset) {
        return size() == 0 ? com.share.connect.ShareLinkService.ACTION_INIT_SERVICE : toStringInternal(charset);
    }

    public final java.lang.String toStringUtf8() {
        return toString(com.google.crypto.tink.shaded.protobuf.Internal.UTF_8);
    }

    static abstract class LeafByteString extends com.google.crypto.tink.shaded.protobuf.ByteString {
        abstract boolean equalsRange(com.google.crypto.tink.shaded.protobuf.ByteString other, int offset, int length);

        LeafByteString() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        protected final int getTreeDepth() {
            return 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        protected final boolean isBalanced() {
            return true;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        void writeToReverse(com.google.crypto.tink.shaded.protobuf.ByteOutput byteOutput) throws java.io.IOException {
            writeTo(byteOutput);
        }
    }

    public final int hashCode() {
        int h = this.hash;
        if (h == 0) {
            int size = size();
            h = partialHash(size, 0, size);
            if (h == 0) {
                h = 1;
            }
            this.hash = h;
        }
        return h;
    }

    public static com.google.crypto.tink.shaded.protobuf.ByteString.Output newOutput(int initialCapacity) {
        return new com.google.crypto.tink.shaded.protobuf.ByteString.Output(initialCapacity);
    }

    public static com.google.crypto.tink.shaded.protobuf.ByteString.Output newOutput() {
        return new com.google.crypto.tink.shaded.protobuf.ByteString.Output(128);
    }

    public static final class Output extends java.io.OutputStream {
        private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];
        private byte[] buffer;
        private int bufferPos;
        private final java.util.ArrayList<com.google.crypto.tink.shaded.protobuf.ByteString> flushedBuffers;
        private int flushedBuffersTotalBytes;
        private final int initialCapacity;

        Output(int initialCapacity) {
            if (initialCapacity < 0) {
                throw new java.lang.IllegalArgumentException("Buffer size < 0");
            }
            this.initialCapacity = initialCapacity;
            this.flushedBuffers = new java.util.ArrayList<>();
            this.buffer = new byte[initialCapacity];
        }

        @Override // java.io.OutputStream
        public synchronized void write(int b) {
            if (this.bufferPos == this.buffer.length) {
                flushFullBuffer(1);
            }
            byte[] bArr = this.buffer;
            int i = this.bufferPos;
            this.bufferPos = i + 1;
            bArr[i] = (byte) b;
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] b, int offset, int length) {
            byte[] bArr = this.buffer;
            int length2 = bArr.length;
            int i = this.bufferPos;
            if (length <= length2 - i) {
                java.lang.System.arraycopy(b, offset, bArr, i, length);
                this.bufferPos += length;
            } else {
                int copySize = bArr.length - i;
                java.lang.System.arraycopy(b, offset, bArr, i, copySize);
                int length3 = length - copySize;
                flushFullBuffer(length3);
                java.lang.System.arraycopy(b, offset + copySize, this.buffer, 0, length3);
                this.bufferPos = length3;
            }
        }

        public synchronized com.google.crypto.tink.shaded.protobuf.ByteString toByteString() {
            flushLastBuffer();
            return com.google.crypto.tink.shaded.protobuf.ByteString.copyFrom(this.flushedBuffers);
        }

        private byte[] copyArray(byte[] buffer, int length) {
            byte[] result = new byte[length];
            java.lang.System.arraycopy(buffer, 0, result, 0, java.lang.Math.min(buffer.length, length));
            return result;
        }

        public void writeTo(java.io.OutputStream out) throws java.io.IOException {
            com.google.crypto.tink.shaded.protobuf.ByteString[] cachedFlushBuffers;
            byte[] cachedBuffer;
            int cachedBufferPos;
            synchronized (this) {
                java.util.ArrayList<com.google.crypto.tink.shaded.protobuf.ByteString> arrayList = this.flushedBuffers;
                cachedFlushBuffers = (com.google.crypto.tink.shaded.protobuf.ByteString[]) arrayList.toArray(new com.google.crypto.tink.shaded.protobuf.ByteString[arrayList.size()]);
                cachedBuffer = this.buffer;
                cachedBufferPos = this.bufferPos;
            }
            for (com.google.crypto.tink.shaded.protobuf.ByteString byteString : cachedFlushBuffers) {
                byteString.writeTo(out);
            }
            out.write(copyArray(cachedBuffer, cachedBufferPos));
        }

        public synchronized int size() {
            return this.flushedBuffersTotalBytes + this.bufferPos;
        }

        public synchronized void reset() {
            this.flushedBuffers.clear();
            this.flushedBuffersTotalBytes = 0;
            this.bufferPos = 0;
        }

        public java.lang.String toString() {
            return java.lang.String.format("<ByteString.Output@%s size=%d>", java.lang.Integer.toHexString(java.lang.System.identityHashCode(this)), java.lang.Integer.valueOf(size()));
        }

        private void flushFullBuffer(int minSize) {
            this.flushedBuffers.add(new com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString(this.buffer));
            int length = this.flushedBuffersTotalBytes + this.buffer.length;
            this.flushedBuffersTotalBytes = length;
            int newSize = java.lang.Math.max(this.initialCapacity, java.lang.Math.max(minSize, length >>> 1));
            this.buffer = new byte[newSize];
            this.bufferPos = 0;
        }

        private void flushLastBuffer() {
            int i = this.bufferPos;
            byte[] bArr = this.buffer;
            if (i < bArr.length) {
                if (i > 0) {
                    byte[] bufferCopy = copyArray(bArr, i);
                    this.flushedBuffers.add(new com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString(bufferCopy));
                }
            } else {
                this.flushedBuffers.add(new com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString(this.buffer));
                this.buffer = EMPTY_BYTE_ARRAY;
            }
            this.flushedBuffersTotalBytes += this.bufferPos;
            this.bufferPos = 0;
        }
    }

    static com.google.crypto.tink.shaded.protobuf.ByteString.CodedBuilder newCodedBuilder(int size) {
        return new com.google.crypto.tink.shaded.protobuf.ByteString.CodedBuilder(size);
    }

    static final class CodedBuilder {
        private final byte[] buffer;
        private final com.google.crypto.tink.shaded.protobuf.CodedOutputStream output;

        private CodedBuilder(int size) {
            byte[] bArr = new byte[size];
            this.buffer = bArr;
            this.output = com.google.crypto.tink.shaded.protobuf.CodedOutputStream.newInstance(bArr);
        }

        public com.google.crypto.tink.shaded.protobuf.ByteString build() {
            this.output.checkNoSpaceLeft();
            return new com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString(this.buffer);
        }

        public com.google.crypto.tink.shaded.protobuf.CodedOutputStream getCodedOutput() {
            return this.output;
        }
    }

    protected final int peekCachedHashCode() {
        return this.hash;
    }

    static void checkIndex(int index, int size) {
        if (((size - (index + 1)) | index) < 0) {
            if (index < 0) {
                throw new java.lang.ArrayIndexOutOfBoundsException("Index < 0: " + index);
            }
            throw new java.lang.ArrayIndexOutOfBoundsException("Index > length: " + index + ", " + size);
        }
    }

    static int checkRange(int startIndex, int endIndex, int size) {
        int length = endIndex - startIndex;
        if ((startIndex | endIndex | length | (size - endIndex)) < 0) {
            if (startIndex < 0) {
                throw new java.lang.IndexOutOfBoundsException("Beginning index: " + startIndex + " < 0");
            }
            if (endIndex < startIndex) {
                throw new java.lang.IndexOutOfBoundsException("Beginning index larger than ending index: " + startIndex + ", " + endIndex);
            }
            throw new java.lang.IndexOutOfBoundsException("End index: " + endIndex + " >= " + size);
        }
        return length;
    }

    public final java.lang.String toString() {
        return java.lang.String.format(java.util.Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", java.lang.Integer.toHexString(java.lang.System.identityHashCode(this)), java.lang.Integer.valueOf(size()), truncateAndEscapeForDisplay());
    }

    private java.lang.String truncateAndEscapeForDisplay() {
        return size() <= 50 ? com.google.crypto.tink.shaded.protobuf.TextFormatEscaper.escapeBytes(this) : com.google.crypto.tink.shaded.protobuf.TextFormatEscaper.escapeBytes(substring(0, 47)) + "...";
    }

    private static class LiteralByteString extends com.google.crypto.tink.shaded.protobuf.ByteString.LeafByteString {
        private static final long serialVersionUID = 1;
        protected final byte[] bytes;

        LiteralByteString(byte[] bytes) {
            if (bytes == null) {
                throw new java.lang.NullPointerException();
            }
            this.bytes = bytes;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public byte byteAt(int index) {
            return this.bytes[index];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        byte internalByteAt(int index) {
            return this.bytes[index];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public int size() {
            return this.bytes.length;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public final com.google.crypto.tink.shaded.protobuf.ByteString substring(int beginIndex, int endIndex) {
            int length = checkRange(beginIndex, endIndex, size());
            if (length == 0) {
                return com.google.crypto.tink.shaded.protobuf.ByteString.EMPTY;
            }
            return new com.google.crypto.tink.shaded.protobuf.ByteString.BoundedByteString(this.bytes, getOffsetIntoBytes() + beginIndex, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        protected void copyToInternal(byte[] target, int sourceOffset, int targetOffset, int numberToCopy) {
            java.lang.System.arraycopy(this.bytes, sourceOffset, target, targetOffset, numberToCopy);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public final void copyTo(java.nio.ByteBuffer target) {
            target.put(this.bytes, getOffsetIntoBytes(), size());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public final java.nio.ByteBuffer asReadOnlyByteBuffer() {
            return java.nio.ByteBuffer.wrap(this.bytes, getOffsetIntoBytes(), size()).asReadOnlyBuffer();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public final java.util.List<java.nio.ByteBuffer> asReadOnlyByteBufferList() {
            return java.util.Collections.singletonList(asReadOnlyByteBuffer());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public final void writeTo(java.io.OutputStream outputStream) throws java.io.IOException {
            outputStream.write(toByteArray());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        final void writeToInternal(java.io.OutputStream outputStream, int sourceOffset, int numberToWrite) throws java.io.IOException {
            outputStream.write(this.bytes, getOffsetIntoBytes() + sourceOffset, numberToWrite);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        final void writeTo(com.google.crypto.tink.shaded.protobuf.ByteOutput output) throws java.io.IOException {
            output.writeLazy(this.bytes, getOffsetIntoBytes(), size());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        protected final java.lang.String toStringInternal(java.nio.charset.Charset charset) {
            return new java.lang.String(this.bytes, getOffsetIntoBytes(), size(), charset);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public final boolean isValidUtf8() {
            int offset = getOffsetIntoBytes();
            return com.google.crypto.tink.shaded.protobuf.Utf8.isValidUtf8(this.bytes, offset, size() + offset);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        protected final int partialIsValidUtf8(int state, int offset, int length) {
            int index = getOffsetIntoBytes() + offset;
            return com.google.crypto.tink.shaded.protobuf.Utf8.partialIsValidUtf8(state, this.bytes, index, index + length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public final boolean equals(java.lang.Object other) {
            if (other == this) {
                return true;
            }
            if (!(other instanceof com.google.crypto.tink.shaded.protobuf.ByteString) || size() != ((com.google.crypto.tink.shaded.protobuf.ByteString) other).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (other instanceof com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString) {
                com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString otherAsLiteral = (com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString) other;
                int thisHash = peekCachedHashCode();
                int thatHash = otherAsLiteral.peekCachedHashCode();
                if (thisHash == 0 || thatHash == 0 || thisHash == thatHash) {
                    return equalsRange((com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString) other, 0, size());
                }
                return false;
            }
            return other.equals(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.LeafByteString
        final boolean equalsRange(com.google.crypto.tink.shaded.protobuf.ByteString other, int offset, int length) {
            if (length > other.size()) {
                throw new java.lang.IllegalArgumentException("Length too large: " + length + size());
            }
            if (offset + length > other.size()) {
                throw new java.lang.IllegalArgumentException("Ran off end of other: " + offset + ", " + length + ", " + other.size());
            }
            if (other instanceof com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString) {
                com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString lbsOther = (com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString) other;
                byte[] thisBytes = this.bytes;
                byte[] otherBytes = lbsOther.bytes;
                int thisLimit = getOffsetIntoBytes() + length;
                int thisIndex = getOffsetIntoBytes();
                int otherIndex = lbsOther.getOffsetIntoBytes() + offset;
                while (thisIndex < thisLimit) {
                    if (thisBytes[thisIndex] != otherBytes[otherIndex]) {
                        return false;
                    }
                    thisIndex++;
                    otherIndex++;
                }
                return true;
            }
            return other.substring(offset, offset + length).equals(substring(0, length));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        protected final int partialHash(int h, int offset, int length) {
            return com.google.crypto.tink.shaded.protobuf.Internal.partialHash(h, this.bytes, getOffsetIntoBytes() + offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public final java.io.InputStream newInput() {
            return new java.io.ByteArrayInputStream(this.bytes, getOffsetIntoBytes(), size());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public final com.google.crypto.tink.shaded.protobuf.CodedInputStream newCodedInput() {
            return com.google.crypto.tink.shaded.protobuf.CodedInputStream.newInstance(this.bytes, getOffsetIntoBytes(), size(), true);
        }

        protected int getOffsetIntoBytes() {
            return 0;
        }
    }

    private static final class BoundedByteString extends com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString {
        private static final long serialVersionUID = 1;
        private final int bytesLength;
        private final int bytesOffset;

        BoundedByteString(byte[] bytes, int offset, int length) {
            super(bytes);
            checkRange(offset, offset + length, bytes.length);
            this.bytesOffset = offset;
            this.bytesLength = length;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString, com.google.crypto.tink.shaded.protobuf.ByteString
        public byte byteAt(int index) {
            checkIndex(index, size());
            return this.bytes[this.bytesOffset + index];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString, com.google.crypto.tink.shaded.protobuf.ByteString
        byte internalByteAt(int index) {
            return this.bytes[this.bytesOffset + index];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString, com.google.crypto.tink.shaded.protobuf.ByteString
        public int size() {
            return this.bytesLength;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString
        protected int getOffsetIntoBytes() {
            return this.bytesOffset;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.LiteralByteString, com.google.crypto.tink.shaded.protobuf.ByteString
        protected void copyToInternal(byte[] target, int sourceOffset, int targetOffset, int numberToCopy) {
            java.lang.System.arraycopy(this.bytes, getOffsetIntoBytes() + sourceOffset, target, targetOffset, numberToCopy);
        }

        java.lang.Object writeReplace() {
            return com.google.crypto.tink.shaded.protobuf.ByteString.wrap(toByteArray());
        }

        private void readObject(java.io.ObjectInputStream in) throws java.io.IOException {
            throw new java.io.InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }
    }
}
