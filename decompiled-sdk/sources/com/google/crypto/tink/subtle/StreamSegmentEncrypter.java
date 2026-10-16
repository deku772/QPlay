package com.google.crypto.tink.subtle;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface StreamSegmentEncrypter {
    void encryptSegment(java.nio.ByteBuffer part1, java.nio.ByteBuffer part2, boolean isLastSegment, java.nio.ByteBuffer ciphertext) throws java.security.GeneralSecurityException;

    void encryptSegment(java.nio.ByteBuffer plaintext, boolean isLastSegment, java.nio.ByteBuffer ciphertext) throws java.security.GeneralSecurityException;

    java.nio.ByteBuffer getHeader();
}
