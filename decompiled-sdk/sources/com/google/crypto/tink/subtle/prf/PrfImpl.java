package com.google.crypto.tink.subtle.prf;

@com.google.errorprone.annotations.Immutable
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class PrfImpl implements com.google.crypto.tink.prf.Prf {
    private final com.google.crypto.tink.subtle.prf.StreamingPrf prfStreamer;

    private PrfImpl(com.google.crypto.tink.subtle.prf.StreamingPrf prfStreamer) {
        this.prfStreamer = prfStreamer;
    }

    public static com.google.crypto.tink.subtle.prf.PrfImpl wrap(com.google.crypto.tink.subtle.prf.StreamingPrf prfStreamer) {
        return new com.google.crypto.tink.subtle.prf.PrfImpl(prfStreamer);
    }

    private static byte[] readBytesFromStream(java.io.InputStream stream, int outputLength) throws java.security.GeneralSecurityException, java.io.IOException {
        try {
            byte[] output = new byte[outputLength];
            int offset = 0;
            while (offset < outputLength) {
                int bytesRead = stream.read(output, offset, outputLength - offset);
                if (bytesRead <= 0) {
                    throw new java.security.GeneralSecurityException("Provided StreamingPrf terminated before providing requested number of bytes.");
                }
                offset += bytesRead;
            }
            return output;
        } catch (java.io.IOException exception) {
            throw new java.security.GeneralSecurityException(exception);
        }
    }

    @Override // com.google.crypto.tink.prf.Prf
    public byte[] compute(byte[] input, int outputLength) throws java.security.GeneralSecurityException {
        if (input == null) {
            throw new java.security.GeneralSecurityException("Invalid input provided.");
        }
        if (outputLength <= 0) {
            throw new java.security.GeneralSecurityException("Invalid outputLength specified.");
        }
        java.io.InputStream prfStream = this.prfStreamer.computePrf(input);
        return readBytesFromStream(prfStream, outputLength);
    }
}
