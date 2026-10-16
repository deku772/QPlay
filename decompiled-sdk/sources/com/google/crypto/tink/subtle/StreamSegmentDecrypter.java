package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface StreamSegmentDecrypter {
    void decryptSegment(java.nio.ByteBuffer ciphertext, int segmentNr, boolean isLastSegment, java.nio.ByteBuffer plaintext) throws java.security.GeneralSecurityException;

    void init(java.nio.ByteBuffer header, byte[] aad) throws java.security.GeneralSecurityException;
}
