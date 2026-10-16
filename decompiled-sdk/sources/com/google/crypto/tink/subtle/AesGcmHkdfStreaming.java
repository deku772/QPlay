package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class AesGcmHkdfStreaming extends com.google.crypto.tink.subtle.NonceBasedStreamingAead {
    private static final int NONCE_PREFIX_IN_BYTES = 7;
    private static final int NONCE_SIZE_IN_BYTES = 12;
    private static final int TAG_SIZE_IN_BYTES = 16;
    private final int ciphertextSegmentSize;
    private final int firstSegmentOffset;
    private final java.lang.String hkdfAlg;
    private final byte[] ikm;
    private final int keySizeInBytes;
    private final int plaintextSegmentSize;

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead, com.google.crypto.tink.StreamingAead
    public /* bridge */ /* synthetic */ java.nio.channels.ReadableByteChannel newDecryptingChannel(java.nio.channels.ReadableByteChannel ciphertextChannel, byte[] associatedData) throws java.security.GeneralSecurityException, java.io.IOException {
        return super.newDecryptingChannel(ciphertextChannel, associatedData);
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead, com.google.crypto.tink.StreamingAead
    public /* bridge */ /* synthetic */ java.io.InputStream newDecryptingStream(java.io.InputStream ciphertextStream, byte[] associatedData) throws java.security.GeneralSecurityException, java.io.IOException {
        return super.newDecryptingStream(ciphertextStream, associatedData);
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead, com.google.crypto.tink.StreamingAead
    public /* bridge */ /* synthetic */ java.nio.channels.WritableByteChannel newEncryptingChannel(java.nio.channels.WritableByteChannel ciphertextChannel, byte[] associatedData) throws java.security.GeneralSecurityException, java.io.IOException {
        return super.newEncryptingChannel(ciphertextChannel, associatedData);
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead, com.google.crypto.tink.StreamingAead
    public /* bridge */ /* synthetic */ java.io.OutputStream newEncryptingStream(java.io.OutputStream ciphertext, byte[] associatedData) throws java.security.GeneralSecurityException, java.io.IOException {
        return super.newEncryptingStream(ciphertext, associatedData);
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead, com.google.crypto.tink.StreamingAead
    public /* bridge */ /* synthetic */ java.nio.channels.SeekableByteChannel newSeekableDecryptingChannel(java.nio.channels.SeekableByteChannel ciphertextSource, byte[] associatedData) throws java.security.GeneralSecurityException, java.io.IOException {
        return super.newSeekableDecryptingChannel(ciphertextSource, associatedData);
    }

    public AesGcmHkdfStreaming(byte[] ikm, java.lang.String hkdfAlg, int keySizeInBytes, int ciphertextSegmentSize, int firstSegmentOffset) throws java.security.InvalidAlgorithmParameterException {
        if (ikm.length < 16 || ikm.length < keySizeInBytes) {
            throw new java.security.InvalidAlgorithmParameterException("ikm too short, must be >= " + java.lang.Math.max(16, keySizeInBytes));
        }
        com.google.crypto.tink.subtle.Validators.validateAesKeySize(keySizeInBytes);
        if (ciphertextSegmentSize <= getHeaderLength() + firstSegmentOffset + 16) {
            throw new java.security.InvalidAlgorithmParameterException("ciphertextSegmentSize too small");
        }
        this.ikm = java.util.Arrays.copyOf(ikm, ikm.length);
        this.hkdfAlg = hkdfAlg;
        this.keySizeInBytes = keySizeInBytes;
        this.ciphertextSegmentSize = ciphertextSegmentSize;
        this.firstSegmentOffset = firstSegmentOffset;
        this.plaintextSegmentSize = ciphertextSegmentSize - 16;
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public com.google.crypto.tink.subtle.AesGcmHkdfStreaming.AesGcmHkdfStreamEncrypter newStreamSegmentEncrypter(byte[] aad) throws java.security.GeneralSecurityException {
        return new com.google.crypto.tink.subtle.AesGcmHkdfStreaming.AesGcmHkdfStreamEncrypter(aad);
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public com.google.crypto.tink.subtle.AesGcmHkdfStreaming.AesGcmHkdfStreamDecrypter newStreamSegmentDecrypter() throws java.security.GeneralSecurityException {
        return new com.google.crypto.tink.subtle.AesGcmHkdfStreaming.AesGcmHkdfStreamDecrypter();
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public int getPlaintextSegmentSize() {
        return this.plaintextSegmentSize;
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public int getCiphertextSegmentSize() {
        return this.ciphertextSegmentSize;
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public int getHeaderLength() {
        return this.keySizeInBytes + 1 + 7;
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public int getCiphertextOffset() {
        return getHeaderLength() + this.firstSegmentOffset;
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public int getCiphertextOverhead() {
        return 16;
    }

    public int getFirstSegmentOffset() {
        return this.firstSegmentOffset;
    }

    public long expectedCiphertextSize(long plaintextSize) {
        long offset = getCiphertextOffset();
        int i = this.plaintextSegmentSize;
        long fullSegments = (plaintextSize + offset) / i;
        long ciphertextSize = this.ciphertextSegmentSize * fullSegments;
        long lastSegmentSize = (plaintextSize + offset) % i;
        if (lastSegmentSize > 0) {
            return ciphertextSize + 16 + lastSegmentSize;
        }
        return ciphertextSize;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static javax.crypto.Cipher cipherInstance() throws java.security.GeneralSecurityException {
        return com.google.crypto.tink.subtle.EngineFactory.CIPHER.getInstance("AES/GCM/NoPadding");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] randomSalt() {
        return com.google.crypto.tink.subtle.Random.randBytes(this.keySizeInBytes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static javax.crypto.spec.GCMParameterSpec paramsForSegment(byte[] bArr, long j, boolean z) throws java.security.GeneralSecurityException {
        java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(12);
        byteBufferAllocate.order(java.nio.ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.put(bArr);
        com.google.crypto.tink.subtle.SubtleUtil.putAsUnsigedInt(byteBufferAllocate, j);
        byteBufferAllocate.put(z ? (byte) 1 : (byte) 0);
        return new javax.crypto.spec.GCMParameterSpec(com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT, byteBufferAllocate.array());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] randomNonce() {
        return com.google.crypto.tink.subtle.Random.randBytes(7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public javax.crypto.spec.SecretKeySpec deriveKeySpec(byte[] salt, byte[] aad) throws java.lang.IllegalStateException, java.security.GeneralSecurityException {
        byte[] key = com.google.crypto.tink.subtle.Hkdf.computeHkdf(this.hkdfAlg, this.ikm, salt, aad, this.keySizeInBytes);
        return new javax.crypto.spec.SecretKeySpec(key, "AES");
    }

    class AesGcmHkdfStreamEncrypter implements com.google.crypto.tink.subtle.StreamSegmentEncrypter {
        private final javax.crypto.Cipher cipher = com.google.crypto.tink.subtle.AesGcmHkdfStreaming.cipherInstance();
        private long encryptedSegments;
        private final java.nio.ByteBuffer header;
        private final javax.crypto.spec.SecretKeySpec keySpec;
        private final byte[] noncePrefix;

        public AesGcmHkdfStreamEncrypter(byte[] aad) throws java.security.GeneralSecurityException {
            this.encryptedSegments = 0L;
            this.encryptedSegments = 0L;
            byte[] salt = com.google.crypto.tink.subtle.AesGcmHkdfStreaming.this.randomSalt();
            byte[] bArrRandomNonce = com.google.crypto.tink.subtle.AesGcmHkdfStreaming.randomNonce();
            this.noncePrefix = bArrRandomNonce;
            java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(com.google.crypto.tink.subtle.AesGcmHkdfStreaming.this.getHeaderLength());
            this.header = byteBufferAllocate;
            byteBufferAllocate.put((byte) com.google.crypto.tink.subtle.AesGcmHkdfStreaming.this.getHeaderLength());
            byteBufferAllocate.put(salt);
            byteBufferAllocate.put(bArrRandomNonce);
            byteBufferAllocate.flip();
            this.keySpec = com.google.crypto.tink.subtle.AesGcmHkdfStreaming.this.deriveKeySpec(salt, aad);
        }

        @Override // com.google.crypto.tink.subtle.StreamSegmentEncrypter
        public java.nio.ByteBuffer getHeader() {
            return this.header.asReadOnlyBuffer();
        }

        @Override // com.google.crypto.tink.subtle.StreamSegmentEncrypter
        public synchronized void encryptSegment(java.nio.ByteBuffer plaintext, boolean isLastSegment, java.nio.ByteBuffer ciphertext) throws java.security.GeneralSecurityException {
            this.cipher.init(1, this.keySpec, com.google.crypto.tink.subtle.AesGcmHkdfStreaming.paramsForSegment(this.noncePrefix, this.encryptedSegments, isLastSegment));
            this.encryptedSegments++;
            this.cipher.doFinal(plaintext, ciphertext);
        }

        @Override // com.google.crypto.tink.subtle.StreamSegmentEncrypter
        public synchronized void encryptSegment(java.nio.ByteBuffer part1, java.nio.ByteBuffer part2, boolean isLastSegment, java.nio.ByteBuffer ciphertext) throws java.security.GeneralSecurityException {
            this.cipher.init(1, this.keySpec, com.google.crypto.tink.subtle.AesGcmHkdfStreaming.paramsForSegment(this.noncePrefix, this.encryptedSegments, isLastSegment));
            this.encryptedSegments++;
            if (part2.hasRemaining()) {
                this.cipher.update(part1, ciphertext);
                this.cipher.doFinal(part2, ciphertext);
            } else {
                this.cipher.doFinal(part1, ciphertext);
            }
        }
    }

    class AesGcmHkdfStreamDecrypter implements com.google.crypto.tink.subtle.StreamSegmentDecrypter {
        private javax.crypto.Cipher cipher;
        private javax.crypto.spec.SecretKeySpec keySpec;
        private byte[] noncePrefix;

        AesGcmHkdfStreamDecrypter() {
        }

        @Override // com.google.crypto.tink.subtle.StreamSegmentDecrypter
        public synchronized void init(java.nio.ByteBuffer header, byte[] aad) throws java.security.GeneralSecurityException {
            if (header.remaining() != com.google.crypto.tink.subtle.AesGcmHkdfStreaming.this.getHeaderLength()) {
                throw new java.security.InvalidAlgorithmParameterException("Invalid header length");
            }
            byte firstByte = header.get();
            if (firstByte != com.google.crypto.tink.subtle.AesGcmHkdfStreaming.this.getHeaderLength()) {
                throw new java.security.GeneralSecurityException("Invalid ciphertext");
            }
            this.noncePrefix = new byte[7];
            byte[] salt = new byte[com.google.crypto.tink.subtle.AesGcmHkdfStreaming.this.keySizeInBytes];
            header.get(salt);
            header.get(this.noncePrefix);
            this.keySpec = com.google.crypto.tink.subtle.AesGcmHkdfStreaming.this.deriveKeySpec(salt, aad);
            this.cipher = com.google.crypto.tink.subtle.AesGcmHkdfStreaming.cipherInstance();
        }

        @Override // com.google.crypto.tink.subtle.StreamSegmentDecrypter
        public synchronized void decryptSegment(java.nio.ByteBuffer ciphertext, int segmentNr, boolean isLastSegment, java.nio.ByteBuffer plaintext) throws java.security.GeneralSecurityException {
            javax.crypto.spec.GCMParameterSpec params = com.google.crypto.tink.subtle.AesGcmHkdfStreaming.paramsForSegment(this.noncePrefix, segmentNr, isLastSegment);
            this.cipher.init(2, this.keySpec, params);
            this.cipher.doFinal(ciphertext, plaintext);
        }
    }
}
