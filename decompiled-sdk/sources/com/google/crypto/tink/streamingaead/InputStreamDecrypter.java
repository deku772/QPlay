package com.google.crypto.tink.streamingaead;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class InputStreamDecrypter extends java.io.InputStream {
    byte[] associatedData;
    java.io.InputStream ciphertextStream;
    com.google.crypto.tink.PrimitiveSet<com.google.crypto.tink.StreamingAead> primitives;
    boolean attemptedMatching = false;
    java.io.InputStream matchingStream = null;

    public InputStreamDecrypter(com.google.crypto.tink.PrimitiveSet<com.google.crypto.tink.StreamingAead> primitives, java.io.InputStream ciphertextStream, final byte[] associatedData) {
        this.primitives = primitives;
        if (ciphertextStream.markSupported()) {
            this.ciphertextStream = ciphertextStream;
        } else {
            this.ciphertextStream = new java.io.BufferedInputStream(ciphertextStream);
        }
        this.ciphertextStream.mark(Integer.MAX_VALUE);
        this.associatedData = (byte[]) associatedData.clone();
    }

    private void rewind() throws java.io.IOException {
        this.ciphertextStream.reset();
    }

    private void disableRewinding() throws java.io.IOException {
        this.ciphertextStream.mark(0);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.InputStream
    public synchronized int available() throws java.io.IOException {
        java.io.InputStream inputStream = this.matchingStream;
        if (inputStream == null) {
            return 0;
        }
        return inputStream.available();
    }

    @Override // java.io.InputStream
    public synchronized int read() throws java.io.IOException {
        byte[] oneByte = new byte[1];
        if (read(oneByte) == 1) {
            return oneByte[0];
        }
        return -1;
    }

    @Override // java.io.InputStream
    public synchronized int read(byte[] b) throws java.io.IOException {
        return read(b, 0, b.length);
    }

    @Override // java.io.InputStream
    public synchronized int read(byte[] b, int offset, int len) throws java.io.IOException {
        if (len == 0) {
            return 0;
        }
        java.io.InputStream inputStream = this.matchingStream;
        if (inputStream != null) {
            return inputStream.read(b, offset, len);
        }
        if (this.attemptedMatching) {
            throw new java.io.IOException("No matching key found for the ciphertext in the stream.");
        }
        this.attemptedMatching = true;
        java.util.List<com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.StreamingAead>> entries = this.primitives.getRawPrimitives();
        for (com.google.crypto.tink.PrimitiveSet.Entry<com.google.crypto.tink.StreamingAead> entry : entries) {
            try {
                java.io.InputStream attemptedStream = entry.getPrimitive().newDecryptingStream(this.ciphertextStream, this.associatedData);
                int retValue = attemptedStream.read(b, offset, len);
                if (retValue == 0) {
                    throw new java.io.IOException("Could not read bytes from the ciphertext stream");
                }
                this.matchingStream = attemptedStream;
                disableRewinding();
                return retValue;
            } catch (java.io.IOException e) {
                rewind();
            } catch (java.security.GeneralSecurityException e2) {
                rewind();
            }
        }
        throw new java.io.IOException("No matching key found for the ciphertext in the stream.");
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws java.io.IOException {
        this.ciphertextStream.close();
    }
}
