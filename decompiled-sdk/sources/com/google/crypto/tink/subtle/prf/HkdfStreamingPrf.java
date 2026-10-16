package com.google.crypto.tink.subtle.prf;

@com.google.errorprone.annotations.Immutable
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class HkdfStreamingPrf implements com.google.crypto.tink.subtle.prf.StreamingPrf {
    private final com.google.crypto.tink.subtle.Enums.HashType hashType;
    private final byte[] ikm;
    private final byte[] salt;

    /* renamed from: com.google.crypto.tink.subtle.prf.HkdfStreamingPrf$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$crypto$tink$subtle$Enums$HashType;

        static {
            int[] iArr = new int[com.google.crypto.tink.subtle.Enums.HashType.values().length];
            $SwitchMap$com$google$crypto$tink$subtle$Enums$HashType = iArr;
            try {
                iArr[com.google.crypto.tink.subtle.Enums.HashType.SHA1.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$subtle$Enums$HashType[com.google.crypto.tink.subtle.Enums.HashType.SHA256.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$subtle$Enums$HashType[com.google.crypto.tink.subtle.Enums.HashType.SHA384.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$subtle$Enums$HashType[com.google.crypto.tink.subtle.Enums.HashType.SHA512.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError e4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.String getJavaxHmacName(com.google.crypto.tink.subtle.Enums.HashType hashType) throws java.security.GeneralSecurityException {
        int i = com.google.crypto.tink.subtle.prf.HkdfStreamingPrf.AnonymousClass1.$SwitchMap$com$google$crypto$tink$subtle$Enums$HashType[hashType.ordinal()];
        if (i == 1) {
            return "HmacSha1";
        }
        if (i == 2) {
            return "HmacSha256";
        }
        if (i == 3) {
            return "HmacSha384";
        }
        if (i == 4) {
            return "HmacSha512";
        }
        throw new java.security.GeneralSecurityException("No getJavaxHmacName for given hash " + hashType + " known");
    }

    public HkdfStreamingPrf(final com.google.crypto.tink.subtle.Enums.HashType hashType, final byte[] ikm, final byte[] salt) {
        this.hashType = hashType;
        this.ikm = java.util.Arrays.copyOf(ikm, ikm.length);
        this.salt = java.util.Arrays.copyOf(salt, salt.length);
    }

    private class HkdfInputStream extends java.io.InputStream {
        private java.nio.ByteBuffer buffer;
        private int ctr = -1;
        private final byte[] input;
        private javax.crypto.Mac mac;
        private byte[] prk;

        public HkdfInputStream(final byte[] input) {
            this.input = java.util.Arrays.copyOf(input, input.length);
        }

        private void initialize() throws java.lang.IllegalStateException, java.security.GeneralSecurityException, java.io.IOException {
            try {
                this.mac = com.google.crypto.tink.subtle.EngineFactory.MAC.getInstance(com.google.crypto.tink.subtle.prf.HkdfStreamingPrf.getJavaxHmacName(com.google.crypto.tink.subtle.prf.HkdfStreamingPrf.this.hashType));
                if (com.google.crypto.tink.subtle.prf.HkdfStreamingPrf.this.salt == null || com.google.crypto.tink.subtle.prf.HkdfStreamingPrf.this.salt.length == 0) {
                    this.mac.init(new javax.crypto.spec.SecretKeySpec(new byte[this.mac.getMacLength()], com.google.crypto.tink.subtle.prf.HkdfStreamingPrf.getJavaxHmacName(com.google.crypto.tink.subtle.prf.HkdfStreamingPrf.this.hashType)));
                } else {
                    this.mac.init(new javax.crypto.spec.SecretKeySpec(com.google.crypto.tink.subtle.prf.HkdfStreamingPrf.this.salt, com.google.crypto.tink.subtle.prf.HkdfStreamingPrf.getJavaxHmacName(com.google.crypto.tink.subtle.prf.HkdfStreamingPrf.this.hashType)));
                }
                this.mac.update(com.google.crypto.tink.subtle.prf.HkdfStreamingPrf.this.ikm);
                this.prk = this.mac.doFinal();
                java.nio.ByteBuffer byteBufferAllocateDirect = java.nio.ByteBuffer.allocateDirect(0);
                this.buffer = byteBufferAllocateDirect;
                byteBufferAllocateDirect.mark();
                this.ctr = 0;
            } catch (java.security.GeneralSecurityException e) {
                throw new java.io.IOException("Creating HMac failed", e);
            }
        }

        private void updateBuffer() throws java.lang.IllegalStateException, java.security.GeneralSecurityException, java.io.IOException {
            this.mac.init(new javax.crypto.spec.SecretKeySpec(this.prk, com.google.crypto.tink.subtle.prf.HkdfStreamingPrf.getJavaxHmacName(com.google.crypto.tink.subtle.prf.HkdfStreamingPrf.this.hashType)));
            this.buffer.reset();
            this.mac.update(this.buffer);
            this.mac.update(this.input);
            int i = this.ctr + 1;
            this.ctr = i;
            this.mac.update((byte) i);
            java.nio.ByteBuffer byteBufferWrap = java.nio.ByteBuffer.wrap(this.mac.doFinal());
            this.buffer = byteBufferWrap;
            byteBufferWrap.mark();
        }

        @Override // java.io.InputStream
        public int read() throws java.lang.IllegalStateException, java.io.IOException {
            byte[] oneByte = new byte[1];
            int ret = read(oneByte, 0, 1);
            if (ret == 1) {
                return oneByte[0] & com.google.common.primitives.UnsignedBytes.MAX_VALUE;
            }
            if (ret == -1) {
                return ret;
            }
            throw new java.io.IOException("Reading failed");
        }

        @Override // java.io.InputStream
        public int read(byte[] dst) throws java.io.IOException {
            return read(dst, 0, dst.length);
        }

        @Override // java.io.InputStream
        public int read(byte[] b, int off, int len) throws java.lang.IllegalStateException, java.io.IOException {
            int totalRead = 0;
            try {
                if (this.ctr == -1) {
                    initialize();
                }
                while (totalRead < len) {
                    if (!this.buffer.hasRemaining()) {
                        if (this.ctr == 255) {
                            return totalRead;
                        }
                        updateBuffer();
                    }
                    int toRead = java.lang.Math.min(len - totalRead, this.buffer.remaining());
                    this.buffer.get(b, off, toRead);
                    off += toRead;
                    totalRead += toRead;
                }
                return totalRead;
            } catch (java.security.GeneralSecurityException e) {
                this.mac = null;
                throw new java.io.IOException("HkdfInputStream failed", e);
            }
        }
    }

    @Override // com.google.crypto.tink.subtle.prf.StreamingPrf
    public java.io.InputStream computePrf(final byte[] input) {
        return new com.google.crypto.tink.subtle.prf.HkdfStreamingPrf.HkdfInputStream(input);
    }
}
