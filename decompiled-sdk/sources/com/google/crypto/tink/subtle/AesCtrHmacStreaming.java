package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class AesCtrHmacStreaming extends com.google.crypto.tink.subtle.NonceBasedStreamingAead {
    public static final com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility FIPS = com.google.crypto.tink.config.TinkFips.AlgorithmFipsCompatibility.ALGORITHM_NOT_FIPS;
    private static final int HMAC_KEY_SIZE_IN_BYTES = 32;
    private static final int NONCE_PREFIX_IN_BYTES = 7;
    private static final int NONCE_SIZE_IN_BYTES = 16;
    private final int ciphertextSegmentSize;
    private final int firstSegmentOffset;
    private final java.lang.String hkdfAlgo;
    private final byte[] ikm;
    private final int keySizeInBytes;
    private final int plaintextSegmentSize;
    private final java.lang.String tagAlgo;
    private final int tagSizeInBytes;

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

    public AesCtrHmacStreaming(byte[] ikm, java.lang.String hkdfAlgo, int keySizeInBytes, java.lang.String tagAlgo, int tagSizeInBytes, int ciphertextSegmentSize, int firstSegmentOffset) throws java.security.GeneralSecurityException {
        if (!FIPS.isCompatible()) {
            throw new java.security.GeneralSecurityException("Can not use AES-CTR-HMAC streaming in FIPS-mode.");
        }
        validateParameters(ikm.length, keySizeInBytes, tagAlgo, tagSizeInBytes, ciphertextSegmentSize, firstSegmentOffset);
        this.ikm = java.util.Arrays.copyOf(ikm, ikm.length);
        this.hkdfAlgo = hkdfAlgo;
        this.keySizeInBytes = keySizeInBytes;
        this.tagAlgo = tagAlgo;
        this.tagSizeInBytes = tagSizeInBytes;
        this.ciphertextSegmentSize = ciphertextSegmentSize;
        this.firstSegmentOffset = firstSegmentOffset;
        this.plaintextSegmentSize = ciphertextSegmentSize - tagSizeInBytes;
    }

    private static void validateParameters(int ikmSize, int keySizeInBytes, java.lang.String tagAlgo, int tagSizeInBytes, int ciphertextSegmentSize, int firstSegmentOffset) throws java.security.InvalidAlgorithmParameterException {
        if (ikmSize < 16 || ikmSize < keySizeInBytes) {
            throw new java.security.InvalidAlgorithmParameterException("ikm too short, must be >= " + java.lang.Math.max(16, keySizeInBytes));
        }
        com.google.crypto.tink.subtle.Validators.validateAesKeySize(keySizeInBytes);
        if (tagSizeInBytes < 10) {
            throw new java.security.InvalidAlgorithmParameterException("tag size too small " + tagSizeInBytes);
        }
        if ((tagAlgo.equals("HmacSha1") && tagSizeInBytes > 20) || ((tagAlgo.equals("HmacSha256") && tagSizeInBytes > 32) || (tagAlgo.equals("HmacSha512") && tagSizeInBytes > 64))) {
            throw new java.security.InvalidAlgorithmParameterException("tag size too big");
        }
        int firstPlaintextSegment = ((((ciphertextSegmentSize - firstSegmentOffset) - tagSizeInBytes) - keySizeInBytes) - 7) - 1;
        if (firstPlaintextSegment <= 0) {
            throw new java.security.InvalidAlgorithmParameterException("ciphertextSegmentSize too small");
        }
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public com.google.crypto.tink.subtle.AesCtrHmacStreaming.AesCtrHmacStreamEncrypter newStreamSegmentEncrypter(byte[] aad) throws java.security.GeneralSecurityException {
        return new com.google.crypto.tink.subtle.AesCtrHmacStreaming.AesCtrHmacStreamEncrypter(aad);
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public com.google.crypto.tink.subtle.AesCtrHmacStreaming.AesCtrHmacStreamDecrypter newStreamSegmentDecrypter() throws java.security.GeneralSecurityException {
        return new com.google.crypto.tink.subtle.AesCtrHmacStreaming.AesCtrHmacStreamDecrypter();
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public int getCiphertextSegmentSize() {
        return this.ciphertextSegmentSize;
    }

    @Override // com.google.crypto.tink.subtle.NonceBasedStreamingAead
    public int getPlaintextSegmentSize() {
        return this.plaintextSegmentSize;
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
        return this.tagSizeInBytes;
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
            return ciphertextSize + this.tagSizeInBytes + lastSegmentSize;
        }
        return ciphertextSize;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static javax.crypto.Cipher cipherInstance() throws java.security.GeneralSecurityException {
        return com.google.crypto.tink.subtle.EngineFactory.CIPHER.getInstance("AES/CTR/NoPadding");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public javax.crypto.Mac macInstance() throws java.security.GeneralSecurityException {
        return com.google.crypto.tink.subtle.EngineFactory.MAC.getInstance(this.tagAlgo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] randomSalt() {
        return com.google.crypto.tink.subtle.Random.randBytes(this.keySizeInBytes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] nonceForSegment(byte[] bArr, long j, boolean z) throws java.security.GeneralSecurityException {
        java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(16);
        byteBufferAllocate.order(java.nio.ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.put(bArr);
        com.google.crypto.tink.subtle.SubtleUtil.putAsUnsigedInt(byteBufferAllocate, j);
        byteBufferAllocate.put(z ? (byte) 1 : (byte) 0);
        byteBufferAllocate.putInt(0);
        return byteBufferAllocate.array();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] randomNonce() {
        return com.google.crypto.tink.subtle.Random.randBytes(7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] deriveKeyMaterial(byte[] salt, byte[] aad) throws java.security.GeneralSecurityException {
        int keyMaterialSize = this.keySizeInBytes + 32;
        return com.google.crypto.tink.subtle.Hkdf.computeHkdf(this.hkdfAlgo, this.ikm, salt, aad, keyMaterialSize);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public javax.crypto.spec.SecretKeySpec deriveKeySpec(byte[] keyMaterial) throws java.security.GeneralSecurityException {
        return new javax.crypto.spec.SecretKeySpec(keyMaterial, 0, this.keySizeInBytes, "AES");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public javax.crypto.spec.SecretKeySpec deriveHmacKeySpec(byte[] keyMaterial) throws java.security.GeneralSecurityException {
        return new javax.crypto.spec.SecretKeySpec(keyMaterial, this.keySizeInBytes, 32, this.tagAlgo);
    }

    class AesCtrHmacStreamEncrypter implements com.google.crypto.tink.subtle.StreamSegmentEncrypter {
        private final javax.crypto.Cipher cipher = com.google.crypto.tink.subtle.AesCtrHmacStreaming.cipherInstance();
        private long encryptedSegments;
        private java.nio.ByteBuffer header;
        private final javax.crypto.spec.SecretKeySpec hmacKeySpec;
        private final javax.crypto.spec.SecretKeySpec keySpec;
        private final javax.crypto.Mac mac;
        private final byte[] noncePrefix;

        public AesCtrHmacStreamEncrypter(byte[] aad) throws java.security.GeneralSecurityException {
            this.encryptedSegments = 0L;
            this.mac = com.google.crypto.tink.subtle.AesCtrHmacStreaming.this.macInstance();
            this.encryptedSegments = 0L;
            byte[] salt = com.google.crypto.tink.subtle.AesCtrHmacStreaming.this.randomSalt();
            byte[] bArrRandomNonce = com.google.crypto.tink.subtle.AesCtrHmacStreaming.this.randomNonce();
            this.noncePrefix = bArrRandomNonce;
            java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(com.google.crypto.tink.subtle.AesCtrHmacStreaming.this.getHeaderLength());
            this.header = byteBufferAllocate;
            byteBufferAllocate.put((byte) com.google.crypto.tink.subtle.AesCtrHmacStreaming.this.getHeaderLength());
            this.header.put(salt);
            this.header.put(bArrRandomNonce);
            this.header.flip();
            byte[] keymaterial = com.google.crypto.tink.subtle.AesCtrHmacStreaming.this.deriveKeyMaterial(salt, aad);
            this.keySpec = com.google.crypto.tink.subtle.AesCtrHmacStreaming.this.deriveKeySpec(keymaterial);
            this.hmacKeySpec = com.google.crypto.tink.subtle.AesCtrHmacStreaming.this.deriveHmacKeySpec(keymaterial);
        }

        @Override // com.google.crypto.tink.subtle.StreamSegmentEncrypter
        public java.nio.ByteBuffer getHeader() {
            return this.header.asReadOnlyBuffer();
        }

        @Override // com.google.crypto.tink.subtle.StreamSegmentEncrypter
        public synchronized void encryptSegment(java.nio.ByteBuffer plaintext, boolean isLastSegment, java.nio.ByteBuffer ciphertext) throws java.security.GeneralSecurityException {
            int position = ciphertext.position();
            byte[] nonce = com.google.crypto.tink.subtle.AesCtrHmacStreaming.this.nonceForSegment(this.noncePrefix, this.encryptedSegments, isLastSegment);
            this.cipher.init(1, this.keySpec, new javax.crypto.spec.IvParameterSpec(nonce));
            this.encryptedSegments++;
            this.cipher.doFinal(plaintext, ciphertext);
            java.nio.ByteBuffer ctCopy = ciphertext.duplicate();
            ctCopy.flip();
            ctCopy.position(position);
            this.mac.init(this.hmacKeySpec);
            this.mac.update(nonce);
            this.mac.update(ctCopy);
            byte[] tag = this.mac.doFinal();
            ciphertext.put(tag, 0, com.google.crypto.tink.subtle.AesCtrHmacStreaming.this.tagSizeInBytes);
        }

        @Override // com.google.crypto.tink.subtle.StreamSegmentEncrypter
        public synchronized void encryptSegment(java.nio.ByteBuffer part1, java.nio.ByteBuffer part2, boolean isLastSegment, java.nio.ByteBuffer ciphertext) throws java.security.GeneralSecurityException {
            int position = ciphertext.position();
            byte[] nonce = com.google.crypto.tink.subtle.AesCtrHmacStreaming.this.nonceForSegment(this.noncePrefix, this.encryptedSegments, isLastSegment);
            this.cipher.init(1, this.keySpec, new javax.crypto.spec.IvParameterSpec(nonce));
            this.encryptedSegments++;
            this.cipher.update(part1, ciphertext);
            this.cipher.doFinal(part2, ciphertext);
            java.nio.ByteBuffer ctCopy = ciphertext.duplicate();
            ctCopy.flip();
            ctCopy.position(position);
            this.mac.init(this.hmacKeySpec);
            this.mac.update(nonce);
            this.mac.update(ctCopy);
            byte[] tag = this.mac.doFinal();
            ciphertext.put(tag, 0, com.google.crypto.tink.subtle.AesCtrHmacStreaming.this.tagSizeInBytes);
        }
    }

    class AesCtrHmacStreamDecrypter implements com.google.crypto.tink.subtle.StreamSegmentDecrypter {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private javax.crypto.Cipher cipher;
        private javax.crypto.spec.SecretKeySpec hmacKeySpec;
        private javax.crypto.spec.SecretKeySpec keySpec;
        private javax.crypto.Mac mac;
        private byte[] noncePrefix;

        AesCtrHmacStreamDecrypter() {
        }

        @Override // com.google.crypto.tink.subtle.StreamSegmentDecrypter
        public synchronized void init(java.nio.ByteBuffer header, byte[] aad) throws java.security.GeneralSecurityException {
            if (header.remaining() != com.google.crypto.tink.subtle.AesCtrHmacStreaming.this.getHeaderLength()) {
                throw new java.security.InvalidAlgorithmParameterException("Invalid header length");
            }
            byte firstByte = header.get();
            if (firstByte != com.google.crypto.tink.subtle.AesCtrHmacStreaming.this.getHeaderLength()) {
                throw new java.security.GeneralSecurityException("Invalid ciphertext");
            }
            this.noncePrefix = new byte[7];
            byte[] salt = new byte[com.google.crypto.tink.subtle.AesCtrHmacStreaming.this.keySizeInBytes];
            header.get(salt);
            header.get(this.noncePrefix);
            byte[] keymaterial = com.google.crypto.tink.subtle.AesCtrHmacStreaming.this.deriveKeyMaterial(salt, aad);
            this.keySpec = com.google.crypto.tink.subtle.AesCtrHmacStreaming.this.deriveKeySpec(keymaterial);
            this.hmacKeySpec = com.google.crypto.tink.subtle.AesCtrHmacStreaming.this.deriveHmacKeySpec(keymaterial);
            this.cipher = com.google.crypto.tink.subtle.AesCtrHmacStreaming.cipherInstance();
            this.mac = com.google.crypto.tink.subtle.AesCtrHmacStreaming.this.macInstance();
        }

        @Override // com.google.crypto.tink.subtle.StreamSegmentDecrypter
        public synchronized void decryptSegment(java.nio.ByteBuffer ciphertext, int segmentNr, boolean isLastSegment, java.nio.ByteBuffer plaintext) throws java.security.GeneralSecurityException {
            int position = ciphertext.position();
            byte[] nonce = com.google.crypto.tink.subtle.AesCtrHmacStreaming.this.nonceForSegment(this.noncePrefix, segmentNr, isLastSegment);
            int ctLength = ciphertext.remaining();
            if (ctLength < com.google.crypto.tink.subtle.AesCtrHmacStreaming.this.tagSizeInBytes) {
                throw new java.security.GeneralSecurityException("Ciphertext too short");
            }
            int ptLength = ctLength - com.google.crypto.tink.subtle.AesCtrHmacStreaming.this.tagSizeInBytes;
            int startOfTag = position + ptLength;
            java.nio.ByteBuffer ct = ciphertext.duplicate();
            ct.limit(startOfTag);
            java.nio.ByteBuffer tagBuffer = ciphertext.duplicate();
            tagBuffer.position(startOfTag);
            javax.crypto.Mac mac = this.mac;
            if (mac == null) {
                throw new java.lang.AssertionError();
            }
            javax.crypto.spec.SecretKeySpec secretKeySpec = this.hmacKeySpec;
            if (secretKeySpec == null) {
                throw new java.lang.AssertionError();
            }
            mac.init(secretKeySpec);
            this.mac.update(nonce);
            this.mac.update(ct);
            byte[] tag = java.util.Arrays.copyOf(this.mac.doFinal(), com.google.crypto.tink.subtle.AesCtrHmacStreaming.this.tagSizeInBytes);
            byte[] expectedTag = new byte[com.google.crypto.tink.subtle.AesCtrHmacStreaming.this.tagSizeInBytes];
            if (tagBuffer.remaining() != com.google.crypto.tink.subtle.AesCtrHmacStreaming.this.tagSizeInBytes) {
                throw new java.lang.AssertionError();
            }
            tagBuffer.get(expectedTag);
            if (expectedTag.length != tag.length) {
                throw new java.lang.AssertionError();
            }
            if (!com.google.crypto.tink.subtle.Bytes.equal(expectedTag, tag)) {
                throw new java.security.GeneralSecurityException("Tag mismatch");
            }
            ciphertext.limit(startOfTag);
            this.cipher.init(1, this.keySpec, new javax.crypto.spec.IvParameterSpec(nonce));
            this.cipher.doFinal(ciphertext, plaintext);
        }
    }
}
