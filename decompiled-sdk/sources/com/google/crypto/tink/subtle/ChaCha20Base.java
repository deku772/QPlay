package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
abstract class ChaCha20Base implements com.google.crypto.tink.subtle.IndCpaCipher {
    public static final int BLOCK_SIZE_IN_BYTES = 64;
    public static final int BLOCK_SIZE_IN_INTS = 16;
    public static final int KEY_SIZE_IN_BYTES = 32;
    public static final int KEY_SIZE_IN_INTS = 8;
    private static final int[] SIGMA = toIntArray(new byte[]{101, 120, 112, 97, 110, 100, 32, 51, 50, 45, 98, 121, 116, 101, 32, 107});
    private final int initialCounter;
    int[] key;

    abstract int[] createInitialState(final int[] nonce, int counter);

    abstract int nonceSizeInBytes();

    ChaCha20Base(final byte[] key, int initialCounter) throws java.security.InvalidKeyException {
        if (key.length != 32) {
            throw new java.security.InvalidKeyException("The key length in bytes must be 32.");
        }
        this.key = toIntArray(key);
        this.initialCounter = initialCounter;
    }

    @Override // com.google.crypto.tink.subtle.IndCpaCipher
    public byte[] encrypt(final byte[] plaintext) throws java.security.GeneralSecurityException {
        if (plaintext.length > Integer.MAX_VALUE - nonceSizeInBytes()) {
            throw new java.security.GeneralSecurityException("plaintext too long");
        }
        java.nio.ByteBuffer ciphertext = java.nio.ByteBuffer.allocate(nonceSizeInBytes() + plaintext.length);
        encrypt(ciphertext, plaintext);
        return ciphertext.array();
    }

    void encrypt(java.nio.ByteBuffer output, final byte[] plaintext) throws java.security.GeneralSecurityException {
        if (output.remaining() - nonceSizeInBytes() < plaintext.length) {
            throw new java.lang.IllegalArgumentException("Given ByteBuffer output is too small");
        }
        byte[] nonce = com.google.crypto.tink.subtle.Random.randBytes(nonceSizeInBytes());
        output.put(nonce);
        process(nonce, output, java.nio.ByteBuffer.wrap(plaintext));
    }

    @Override // com.google.crypto.tink.subtle.IndCpaCipher
    public byte[] decrypt(final byte[] ciphertext) throws java.security.GeneralSecurityException {
        return decrypt(java.nio.ByteBuffer.wrap(ciphertext));
    }

    byte[] decrypt(java.nio.ByteBuffer ciphertext) throws java.security.GeneralSecurityException {
        if (ciphertext.remaining() < nonceSizeInBytes()) {
            throw new java.security.GeneralSecurityException("ciphertext too short");
        }
        byte[] nonce = new byte[nonceSizeInBytes()];
        ciphertext.get(nonce);
        java.nio.ByteBuffer plaintext = java.nio.ByteBuffer.allocate(ciphertext.remaining());
        process(nonce, plaintext, ciphertext);
        return plaintext.array();
    }

    private void process(final byte[] nonce, java.nio.ByteBuffer output, java.nio.ByteBuffer input) throws java.security.GeneralSecurityException {
        int length = input.remaining();
        int numBlocks = (length / 64) + 1;
        for (int i = 0; i < numBlocks; i++) {
            java.nio.ByteBuffer keyStreamBlock = chacha20Block(nonce, this.initialCounter + i);
            if (i == numBlocks - 1) {
                com.google.crypto.tink.subtle.Bytes.xor(output, input, keyStreamBlock, length % 64);
            } else {
                com.google.crypto.tink.subtle.Bytes.xor(output, input, keyStreamBlock, 64);
            }
        }
    }

    java.nio.ByteBuffer chacha20Block(final byte[] nonce, int counter) {
        int[] state = createInitialState(toIntArray(nonce), counter);
        int[] workingState = (int[]) state.clone();
        shuffleState(workingState);
        for (int i = 0; i < state.length; i++) {
            state[i] = state[i] + workingState[i];
        }
        java.nio.ByteBuffer out = java.nio.ByteBuffer.allocate(64).order(java.nio.ByteOrder.LITTLE_ENDIAN);
        out.asIntBuffer().put(state, 0, 16);
        return out;
    }

    static void setSigmaAndKey(int[] state, final int[] key) {
        int[] iArr = SIGMA;
        java.lang.System.arraycopy(iArr, 0, state, 0, iArr.length);
        java.lang.System.arraycopy(key, 0, state, iArr.length, 8);
    }

    static void shuffleState(final int[] state) {
        for (int i = 0; i < 10; i++) {
            quarterRound(state, 0, 4, 8, 12);
            quarterRound(state, 1, 5, 9, 13);
            quarterRound(state, 2, 6, 10, 14);
            quarterRound(state, 3, 7, 11, 15);
            quarterRound(state, 0, 5, 10, 15);
            quarterRound(state, 1, 6, 11, 12);
            quarterRound(state, 2, 7, 8, 13);
            quarterRound(state, 3, 4, 9, 14);
        }
    }

    static void quarterRound(int[] x, int a, int b, int c, int d) {
        x[a] = x[a] + x[b];
        x[d] = rotateLeft(x[d] ^ x[a], 16);
        x[c] = x[c] + x[d];
        x[b] = rotateLeft(x[b] ^ x[c], 12);
        x[a] = x[a] + x[b];
        x[d] = rotateLeft(x[d] ^ x[a], 8);
        x[c] = x[c] + x[d];
        x[b] = rotateLeft(x[b] ^ x[c], 7);
    }

    static int[] toIntArray(final byte[] input) {
        java.nio.IntBuffer intBuffer = java.nio.ByteBuffer.wrap(input).order(java.nio.ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] ret = new int[intBuffer.remaining()];
        intBuffer.get(ret);
        return ret;
    }

    private static int rotateLeft(int x, int y) {
        return (x << y) | (x >>> (-y));
    }
}
