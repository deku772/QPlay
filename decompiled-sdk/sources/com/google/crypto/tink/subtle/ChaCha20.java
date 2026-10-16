package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class ChaCha20 extends com.google.crypto.tink.subtle.ChaCha20Base {
    ChaCha20(final byte[] key, int initialCounter) throws java.security.InvalidKeyException {
        super(key, initialCounter);
    }

    @Override // com.google.crypto.tink.subtle.ChaCha20Base
    int[] createInitialState(final int[] nonce, int counter) {
        if (nonce.length != nonceSizeInBytes() / 4) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format("ChaCha20 uses 96-bit nonces, but got a %d-bit nonce", java.lang.Integer.valueOf(nonce.length * 32)));
        }
        int[] state = new int[16];
        com.google.crypto.tink.subtle.ChaCha20Base.setSigmaAndKey(state, this.key);
        state[12] = counter;
        java.lang.System.arraycopy(nonce, 0, state, 13, nonce.length);
        return state;
    }

    @Override // com.google.crypto.tink.subtle.ChaCha20Base
    int nonceSizeInBytes() {
        return 12;
    }
}
