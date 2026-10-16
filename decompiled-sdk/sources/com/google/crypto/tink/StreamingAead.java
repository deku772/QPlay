package com.google.crypto.tink;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface StreamingAead {
    java.nio.channels.ReadableByteChannel newDecryptingChannel(java.nio.channels.ReadableByteChannel ciphertextSource, byte[] associatedData) throws java.security.GeneralSecurityException, java.io.IOException;

    java.io.InputStream newDecryptingStream(java.io.InputStream ciphertextSource, byte[] associatedData) throws java.security.GeneralSecurityException, java.io.IOException;

    java.nio.channels.WritableByteChannel newEncryptingChannel(java.nio.channels.WritableByteChannel ciphertextDestination, byte[] associatedData) throws java.security.GeneralSecurityException, java.io.IOException;

    java.io.OutputStream newEncryptingStream(java.io.OutputStream ciphertextDestination, byte[] associatedData) throws java.security.GeneralSecurityException, java.io.IOException;

    java.nio.channels.SeekableByteChannel newSeekableDecryptingChannel(java.nio.channels.SeekableByteChannel ciphertextSource, byte[] associatedData) throws java.security.GeneralSecurityException, java.io.IOException;
}
