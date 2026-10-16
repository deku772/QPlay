package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Random {
    private static final java.lang.ThreadLocal<java.security.SecureRandom> localRandom = new java.lang.ThreadLocal<java.security.SecureRandom>() { // from class: com.google.crypto.tink.subtle.Random.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public java.security.SecureRandom initialValue() {
            return com.google.crypto.tink.subtle.Random.newDefaultSecureRandom();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static java.security.SecureRandom newDefaultSecureRandom() {
        java.security.SecureRandom retval = new java.security.SecureRandom();
        retval.nextLong();
        return retval;
    }

    public static byte[] randBytes(int size) {
        byte[] rand = new byte[size];
        localRandom.get().nextBytes(rand);
        return rand;
    }

    public static final int randInt(int max) {
        return localRandom.get().nextInt(max);
    }

    public static final int randInt() {
        return localRandom.get().nextInt();
    }
}
