package com.google.crypto.tink.streamingaead;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class SeekableByteChannelDecrypter implements java.nio.channels.SeekableByteChannel {
    byte[] associatedData;
    long cachedPosition;
    java.nio.channels.SeekableByteChannel ciphertextChannel;
    long startingPosition;
    java.nio.channels.SeekableByteChannel attemptingChannel = null;
    java.nio.channels.SeekableByteChannel matchingChannel = null;
    java.util.Deque<com.google.crypto.tink.StreamingAead> remainingPrimitives = new java.util.ArrayDeque();

    public SeekableByteChannelDecrypter(com.google.crypto.tink.PrimitiveSet<com.google.crypto.tink.StreamingAead> primitives, java.nio.channels.SeekableByteChannel ciphertextChannel, final byte[] associatedData) throws java.io.IOException {
        for (com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.StreamingAead> entry : primitives.getRawPrimitives()) {
            this.remainingPrimitives.add(entry.getPrimitive());
        }
        this.ciphertextChannel = ciphertextChannel;
        this.cachedPosition = -1L;
        this.startingPosition = ciphertextChannel.position();
        this.associatedData = (byte[]) associatedData.clone();
    }

    private synchronized java.nio.channels.SeekableByteChannel nextAttemptingChannel() throws java.io.IOException {
        java.nio.channels.SeekableByteChannel decChannel;
        while (!this.remainingPrimitives.isEmpty()) {
            this.ciphertextChannel.position(this.startingPosition);
            com.google.crypto.tink.StreamingAead streamingAead = this.remainingPrimitives.removeFirst();
            try {
                decChannel = streamingAead.newSeekableDecryptingChannel(this.ciphertextChannel, this.associatedData);
                long j = this.cachedPosition;
                if (j >= 0) {
                    decChannel.position(j);
                }
            } catch (java.security.GeneralSecurityException e) {
            }
        }
        throw new java.io.IOException("No matching key found for the ciphertext in the stream.");
        return decChannel;
    }

    @Override // java.nio.channels.SeekableByteChannel, java.nio.channels.ReadableByteChannel
    public synchronized int read(java.nio.ByteBuffer dst) throws java.io.IOException {
        if (dst.remaining() == 0) {
            return 0;
        }
        java.nio.channels.SeekableByteChannel seekableByteChannel = this.matchingChannel;
        if (seekableByteChannel != null) {
            return seekableByteChannel.read(dst);
        }
        if (this.attemptingChannel == null) {
            this.attemptingChannel = nextAttemptingChannel();
        }
        while (true) {
            try {
                int retValue = this.attemptingChannel.read(dst);
                if (retValue == 0) {
                    return 0;
                }
                this.matchingChannel = this.attemptingChannel;
                this.attemptingChannel = null;
                return retValue;
            } catch (java.io.IOException e) {
                this.attemptingChannel = nextAttemptingChannel();
            }
        }
    }

    @Override // java.nio.channels.SeekableByteChannel
    public synchronized java.nio.channels.SeekableByteChannel position(long newPosition) throws java.io.IOException {
        java.nio.channels.SeekableByteChannel seekableByteChannel = this.matchingChannel;
        if (seekableByteChannel != null) {
            seekableByteChannel.position(newPosition);
        } else {
            if (newPosition < 0) {
                throw new java.lang.IllegalArgumentException("Position must be non-negative");
            }
            this.cachedPosition = newPosition;
            java.nio.channels.SeekableByteChannel seekableByteChannel2 = this.attemptingChannel;
            if (seekableByteChannel2 != null) {
                seekableByteChannel2.position(newPosition);
            }
        }
        return this;
    }

    @Override // java.nio.channels.SeekableByteChannel
    public synchronized long position() throws java.io.IOException {
        java.nio.channels.SeekableByteChannel seekableByteChannel = this.matchingChannel;
        if (seekableByteChannel != null) {
            return seekableByteChannel.position();
        }
        return this.cachedPosition;
    }

    @Override // java.nio.channels.SeekableByteChannel
    public synchronized long size() throws java.io.IOException {
        java.nio.channels.SeekableByteChannel seekableByteChannel;
        seekableByteChannel = this.matchingChannel;
        if (seekableByteChannel != null) {
        } else {
            throw new java.io.IOException("Cannot determine size before first read()-call.");
        }
        return seekableByteChannel.size();
    }

    @Override // java.nio.channels.SeekableByteChannel
    public java.nio.channels.SeekableByteChannel truncate(long size) throws java.io.IOException {
        throw new java.nio.channels.NonWritableChannelException();
    }

    @Override // java.nio.channels.SeekableByteChannel, java.nio.channels.WritableByteChannel
    public int write(java.nio.ByteBuffer src) throws java.io.IOException {
        throw new java.nio.channels.NonWritableChannelException();
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws java.io.IOException {
        this.ciphertextChannel.close();
    }

    @Override // java.nio.channels.Channel
    public synchronized boolean isOpen() {
        return this.ciphertextChannel.isOpen();
    }
}
