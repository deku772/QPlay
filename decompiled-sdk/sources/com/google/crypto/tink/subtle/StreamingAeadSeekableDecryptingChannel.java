package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class StreamingAeadSeekableDecryptingChannel implements java.nio.channels.SeekableByteChannel {
    private static final int PLAINTEXT_SEGMENT_EXTRA_SIZE = 16;
    private final byte[] aad;
    private final java.nio.channels.SeekableByteChannel ciphertextChannel;
    private final long ciphertextChannelSize;
    private final int ciphertextOffset;
    private final java.nio.ByteBuffer ciphertextSegment;
    private final int ciphertextSegmentSize;
    private int currentSegmentNr;
    private final com.google.crypto.tink.subtle.StreamSegmentDecrypter decrypter;
    private final int firstSegmentOffset;
    private final java.nio.ByteBuffer header;
    private boolean headerRead;
    private boolean isCurrentSegmentDecrypted;
    private boolean isopen;
    private final int lastCiphertextSegmentSize;
    private final int numberOfSegments;
    private long plaintextPosition;
    private final java.nio.ByteBuffer plaintextSegment;
    private final int plaintextSegmentSize;
    private long plaintextSize;

    public StreamingAeadSeekableDecryptingChannel(com.google.crypto.tink.subtle.NonceBasedStreamingAead streamAead, java.nio.channels.SeekableByteChannel ciphertext, byte[] associatedData) throws java.security.GeneralSecurityException, java.io.IOException {
        this.decrypter = streamAead.newStreamSegmentDecrypter();
        this.ciphertextChannel = ciphertext;
        this.header = java.nio.ByteBuffer.allocate(streamAead.getHeaderLength());
        int ciphertextSegmentSize = streamAead.getCiphertextSegmentSize();
        this.ciphertextSegmentSize = ciphertextSegmentSize;
        this.ciphertextSegment = java.nio.ByteBuffer.allocate(ciphertextSegmentSize);
        int plaintextSegmentSize = streamAead.getPlaintextSegmentSize();
        this.plaintextSegmentSize = plaintextSegmentSize;
        this.plaintextSegment = java.nio.ByteBuffer.allocate(plaintextSegmentSize + 16);
        this.plaintextPosition = 0L;
        this.headerRead = false;
        this.currentSegmentNr = -1;
        this.isCurrentSegmentDecrypted = false;
        long size = ciphertext.size();
        this.ciphertextChannelSize = size;
        this.aad = java.util.Arrays.copyOf(associatedData, associatedData.length);
        this.isopen = ciphertext.isOpen();
        int fullSegments = (int) (size / ciphertextSegmentSize);
        int remainder = (int) (size % ciphertextSegmentSize);
        int ciphertextOverhead = streamAead.getCiphertextOverhead();
        if (remainder > 0) {
            this.numberOfSegments = fullSegments + 1;
            if (remainder < ciphertextOverhead) {
                throw new java.io.IOException("Invalid ciphertext size");
            }
            this.lastCiphertextSegmentSize = remainder;
        } else {
            this.numberOfSegments = fullSegments;
            this.lastCiphertextSegmentSize = ciphertextSegmentSize;
        }
        int ciphertextOffset = streamAead.getCiphertextOffset();
        this.ciphertextOffset = ciphertextOffset;
        int headerLength = ciphertextOffset - streamAead.getHeaderLength();
        this.firstSegmentOffset = headerLength;
        if (headerLength < 0) {
            throw new java.io.IOException("Invalid ciphertext offset or header length");
        }
        long overhead = (this.numberOfSegments * ciphertextOverhead) + ciphertextOffset;
        if (overhead > size) {
            throw new java.io.IOException("Ciphertext is too short");
        }
        this.plaintextSize = size - overhead;
    }

    public synchronized java.lang.String toString() {
        java.lang.StringBuilder res;
        java.lang.String ctChannel;
        res = new java.lang.StringBuilder();
        try {
            ctChannel = "position:" + this.ciphertextChannel.position();
        } catch (java.io.IOException e) {
            ctChannel = "position: n/a";
        }
        res.append("StreamingAeadSeekableDecryptingChannel").append("\nciphertextChannel").append(ctChannel).append("\nciphertextChannelSize:").append(this.ciphertextChannelSize).append("\nplaintextSize:").append(this.plaintextSize).append("\nciphertextSegmentSize:").append(this.ciphertextSegmentSize).append("\nnumberOfSegments:").append(this.numberOfSegments).append("\nheaderRead:").append(this.headerRead).append("\nplaintextPosition:").append(this.plaintextPosition).append("\nHeader").append(" position:").append(this.header.position()).append(" limit:").append(this.header.position()).append("\ncurrentSegmentNr:").append(this.currentSegmentNr).append("\nciphertextSgement").append(" position:").append(this.ciphertextSegment.position()).append(" limit:").append(this.ciphertextSegment.limit()).append("\nisCurrentSegmentDecrypted:").append(this.isCurrentSegmentDecrypted).append("\nplaintextSegment").append(" position:").append(this.plaintextSegment.position()).append(" limit:").append(this.plaintextSegment.limit());
        return res.toString();
    }

    @Override // java.nio.channels.SeekableByteChannel
    public synchronized long position() {
        return this.plaintextPosition;
    }

    @Override // java.nio.channels.SeekableByteChannel
    public synchronized java.nio.channels.SeekableByteChannel position(long newPosition) {
        this.plaintextPosition = newPosition;
        return this;
    }

    private boolean tryReadHeader() throws java.io.IOException {
        this.ciphertextChannel.position(this.header.position() + this.firstSegmentOffset);
        this.ciphertextChannel.read(this.header);
        if (this.header.remaining() > 0) {
            return false;
        }
        this.header.flip();
        try {
            this.decrypter.init(this.header, this.aad);
            this.headerRead = true;
            return true;
        } catch (java.security.GeneralSecurityException ex) {
            throw new java.io.IOException(ex);
        }
    }

    private int getSegmentNr(long plaintextPosition) {
        return (int) ((this.ciphertextOffset + plaintextPosition) / this.plaintextSegmentSize);
    }

    private boolean tryLoadSegment(int segmentNr) throws java.io.IOException {
        int i;
        if (segmentNr < 0 || segmentNr >= (i = this.numberOfSegments)) {
            throw new java.io.IOException("Invalid position");
        }
        boolean isLast = segmentNr == i - 1;
        if (segmentNr == this.currentSegmentNr) {
            if (this.isCurrentSegmentDecrypted) {
                return true;
            }
        } else {
            long ciphertextPosition = segmentNr * this.ciphertextSegmentSize;
            int segmentSize = this.ciphertextSegmentSize;
            if (isLast) {
                segmentSize = this.lastCiphertextSegmentSize;
            }
            if (segmentNr == 0) {
                int i2 = this.ciphertextOffset;
                segmentSize -= i2;
                ciphertextPosition = i2;
            }
            this.ciphertextChannel.position(ciphertextPosition);
            this.ciphertextSegment.clear();
            this.ciphertextSegment.limit(segmentSize);
            this.currentSegmentNr = segmentNr;
            this.isCurrentSegmentDecrypted = false;
        }
        if (this.ciphertextSegment.remaining() > 0) {
            this.ciphertextChannel.read(this.ciphertextSegment);
        }
        if (this.ciphertextSegment.remaining() > 0) {
            return false;
        }
        this.ciphertextSegment.flip();
        this.plaintextSegment.clear();
        try {
            this.decrypter.decryptSegment(this.ciphertextSegment, segmentNr, isLast, this.plaintextSegment);
            this.plaintextSegment.flip();
            this.isCurrentSegmentDecrypted = true;
            return true;
        } catch (java.security.GeneralSecurityException ex) {
            this.currentSegmentNr = -1;
            throw new java.io.IOException("Failed to decrypt", ex);
        }
    }

    private boolean reachedEnd() {
        return this.isCurrentSegmentDecrypted && this.currentSegmentNr == this.numberOfSegments - 1 && this.plaintextSegment.remaining() == 0;
    }

    public synchronized int read(java.nio.ByteBuffer dst, long start) throws java.io.IOException {
        long oldPosition = position();
        try {
            position(start);
        } finally {
            position(oldPosition);
        }
        return read(dst);
    }

    @Override // java.nio.channels.SeekableByteChannel, java.nio.channels.ReadableByteChannel
    public synchronized int read(java.nio.ByteBuffer dst) throws java.io.IOException {
        int segmentOffset;
        if (!this.isopen) {
            throw new java.nio.channels.ClosedChannelException();
        }
        if (!this.headerRead && !tryReadHeader()) {
            return 0;
        }
        int startPos = dst.position();
        while (dst.remaining() > 0) {
            long j = this.plaintextPosition;
            if (j < this.plaintextSize) {
                int segmentNr = getSegmentNr(j);
                if (segmentNr == 0) {
                    segmentOffset = (int) this.plaintextPosition;
                } else {
                    segmentOffset = (int) ((this.plaintextPosition + this.ciphertextOffset) % this.plaintextSegmentSize);
                }
                if (!tryLoadSegment(segmentNr)) {
                    break;
                }
                this.plaintextSegment.position(segmentOffset);
                if (this.plaintextSegment.remaining() <= dst.remaining()) {
                    this.plaintextPosition += this.plaintextSegment.remaining();
                    dst.put(this.plaintextSegment);
                } else {
                    int sliceSize = dst.remaining();
                    java.nio.ByteBuffer slice = this.plaintextSegment.duplicate();
                    slice.limit(slice.position() + sliceSize);
                    dst.put(slice);
                    this.plaintextPosition += sliceSize;
                    java.nio.ByteBuffer byteBuffer = this.plaintextSegment;
                    byteBuffer.position(byteBuffer.position() + sliceSize);
                }
            } else {
                break;
            }
        }
        int read = dst.position() - startPos;
        if (read == 0 && reachedEnd()) {
            return -1;
        }
        return read;
    }

    @Override // java.nio.channels.SeekableByteChannel
    public long size() {
        return this.plaintextSize;
    }

    public synchronized long verifiedSize() throws java.io.IOException {
        if (tryLoadSegment(this.numberOfSegments - 1)) {
        } else {
            throw new java.io.IOException("could not verify the size");
        }
        return this.plaintextSize;
    }

    @Override // java.nio.channels.SeekableByteChannel
    public java.nio.channels.SeekableByteChannel truncate(long size) throws java.nio.channels.NonWritableChannelException {
        throw new java.nio.channels.NonWritableChannelException();
    }

    @Override // java.nio.channels.SeekableByteChannel, java.nio.channels.WritableByteChannel
    public int write(java.nio.ByteBuffer src) throws java.nio.channels.NonWritableChannelException {
        throw new java.nio.channels.NonWritableChannelException();
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws java.io.IOException {
        this.ciphertextChannel.close();
        this.isopen = false;
    }

    @Override // java.nio.channels.Channel
    public synchronized boolean isOpen() {
        return this.isopen;
    }
}
