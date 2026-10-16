package com.google.crypto.tink.streamingaead;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class ReadableByteChannelDecrypter implements java.nio.channels.ReadableByteChannel {
    byte[] associatedData;
    com.google.crypto.tink.subtle.RewindableReadableByteChannel ciphertextChannel;
    java.nio.channels.ReadableByteChannel attemptingChannel = null;
    java.nio.channels.ReadableByteChannel matchingChannel = null;
    java.util.Deque<com.google.crypto.tink.StreamingAead> remainingPrimitives = new java.util.ArrayDeque();

    public ReadableByteChannelDecrypter(com.google.crypto.tink.PrimitiveSet<com.google.crypto.tink.StreamingAead> primitives, java.nio.channels.ReadableByteChannel ciphertextChannel, final byte[] associatedData) {
        for (com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.StreamingAead> entry : primitives.getRawPrimitives()) {
            this.remainingPrimitives.add(entry.getPrimitive());
        }
        this.ciphertextChannel = new com.google.crypto.tink.subtle.RewindableReadableByteChannel(ciphertextChannel);
        this.associatedData = (byte[]) associatedData.clone();
    }

    private synchronized java.nio.channels.ReadableByteChannel nextAttemptingChannel() throws java.io.IOException {
        java.nio.channels.ReadableByteChannel decChannel;
        while (!this.remainingPrimitives.isEmpty()) {
            com.google.crypto.tink.StreamingAead streamingAead = this.remainingPrimitives.removeFirst();
            try {
                decChannel = streamingAead.newDecryptingChannel(this.ciphertextChannel, this.associatedData);
            } catch (java.security.GeneralSecurityException e) {
                this.ciphertextChannel.rewind();
            }
        }
        throw new java.io.IOException("No matching key found for the ciphertext in the stream.");
        return decChannel;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public synchronized int read(java.nio.ByteBuffer dst) throws java.io.IOException {
        if (dst.remaining() == 0) {
            return 0;
        }
        java.nio.channels.ReadableByteChannel readableByteChannel = this.matchingChannel;
        if (readableByteChannel != null) {
            return readableByteChannel.read(dst);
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
                this.ciphertextChannel.disableRewinding();
                return retValue;
            } catch (java.io.IOException e) {
                this.ciphertextChannel.rewind();
                this.attemptingChannel = nextAttemptingChannel();
            }
        }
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
