package com.google.common.hash;

@com.google.errorprone.annotations.Immutable
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class Murmur3_32HashFunction extends com.google.common.hash.AbstractHashFunction implements java.io.Serializable {
    private static final int C1 = -862048943;
    private static final int C2 = 461845907;
    private static final int CHUNK_SIZE = 4;
    private static final long serialVersionUID = 0;
    private final int seed;
    static final com.google.common.hash.HashFunction MURMUR3_32 = new com.google.common.hash.Murmur3_32HashFunction(0);
    static final com.google.common.hash.HashFunction GOOD_FAST_HASH_32 = new com.google.common.hash.Murmur3_32HashFunction(com.google.common.hash.Hashing.GOOD_FAST_HASH_SEED);

    Murmur3_32HashFunction(int seed) {
        this.seed = seed;
    }

    @Override // com.google.common.hash.HashFunction
    public int bits() {
        return 32;
    }

    @Override // com.google.common.hash.HashFunction
    public com.google.common.hash.Hasher newHasher() {
        return new com.google.common.hash.Murmur3_32HashFunction.Murmur3_32Hasher(this.seed);
    }

    public java.lang.String toString() {
        return new java.lang.StringBuilder(31).append("Hashing.murmur3_32(").append(this.seed).append(")").toString();
    }

    public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
        if (!(object instanceof com.google.common.hash.Murmur3_32HashFunction)) {
            return false;
        }
        com.google.common.hash.Murmur3_32HashFunction other = (com.google.common.hash.Murmur3_32HashFunction) object;
        return this.seed == other.seed;
    }

    public int hashCode() {
        return getClass().hashCode() ^ this.seed;
    }

    @Override // com.google.common.hash.AbstractHashFunction, com.google.common.hash.HashFunction
    public com.google.common.hash.HashCode hashInt(int input) {
        int k1 = mixK1(input);
        int h1 = mixH1(this.seed, k1);
        return fmix(h1, 4);
    }

    @Override // com.google.common.hash.AbstractHashFunction, com.google.common.hash.HashFunction
    public com.google.common.hash.HashCode hashLong(long input) {
        int low = (int) input;
        int high = (int) (input >>> 32);
        int k1 = mixK1(low);
        int h1 = mixH1(this.seed, k1);
        int k12 = mixK1(high);
        return fmix(mixH1(h1, k12), 8);
    }

    @Override // com.google.common.hash.AbstractHashFunction, com.google.common.hash.HashFunction
    public com.google.common.hash.HashCode hashUnencodedChars(java.lang.CharSequence input) {
        int h1 = this.seed;
        for (int i = 1; i < input.length(); i += 2) {
            int k1 = input.charAt(i - 1) | (input.charAt(i) << 16);
            h1 = mixH1(h1, mixK1(k1));
        }
        int i2 = input.length();
        if ((i2 & 1) == 1) {
            int k12 = input.charAt(input.length() - 1);
            h1 ^= mixK1(k12);
        }
        int k13 = input.length();
        return fmix(h1, k13 * 2);
    }

    @Override // com.google.common.hash.AbstractHashFunction, com.google.common.hash.HashFunction
    public com.google.common.hash.HashCode hashString(java.lang.CharSequence input, java.nio.charset.Charset charset) {
        if (com.google.common.base.Charsets.UTF_8.equals(charset)) {
            int utf16Length = input.length();
            int h1 = this.seed;
            int i = 0;
            int len = 0;
            while (i + 4 <= utf16Length) {
                char c0 = input.charAt(i);
                char c1 = input.charAt(i + 1);
                char c2 = input.charAt(i + 2);
                char c3 = input.charAt(i + 3);
                if (c0 >= 128 || c1 >= 128 || c2 >= 128 || c3 >= 128) {
                    break;
                }
                int k1 = (c1 << '\b') | c0 | (c2 << 16) | (c3 << 24);
                h1 = mixH1(h1, mixK1(k1));
                i += 4;
                len += 4;
            }
            long buffer = 0;
            int shift = 0;
            while (i < utf16Length) {
                char c = input.charAt(i);
                if (c < 128) {
                    buffer |= c << shift;
                    shift += 8;
                    len++;
                } else if (c < 2048) {
                    buffer |= charToTwoUtf8Bytes(c) << shift;
                    shift += 16;
                    len += 2;
                } else if (c < 55296 || c > 57343) {
                    buffer |= charToThreeUtf8Bytes(c) << shift;
                    shift += 24;
                    len += 3;
                } else {
                    int codePoint = java.lang.Character.codePointAt(input, i);
                    if (codePoint == c) {
                        return hashBytes(input.toString().getBytes(charset));
                    }
                    i++;
                    buffer |= codePointToFourUtf8Bytes(codePoint) << shift;
                    len += 4;
                }
                if (shift >= 32) {
                    int k12 = mixK1((int) buffer);
                    h1 = mixH1(h1, k12);
                    buffer >>>= 32;
                    shift -= 32;
                }
                i++;
            }
            int k13 = mixK1((int) buffer);
            return fmix(h1 ^ k13, len);
        }
        return hashBytes(input.toString().getBytes(charset));
    }

    @Override // com.google.common.hash.AbstractHashFunction, com.google.common.hash.HashFunction
    public com.google.common.hash.HashCode hashBytes(byte[] input, int off, int len) {
        com.google.common.base.Preconditions.checkPositionIndexes(off, off + len, input.length);
        int h1 = this.seed;
        int i = 0;
        while (i + 4 <= len) {
            int k1 = mixK1(getIntLittleEndian(input, off + i));
            h1 = mixH1(h1, k1);
            i += 4;
        }
        int k12 = 0;
        int shift = 0;
        while (i < len) {
            k12 ^= com.google.common.primitives.UnsignedBytes.toInt(input[off + i]) << shift;
            i++;
            shift += 8;
        }
        int shift2 = mixK1(k12);
        return fmix(h1 ^ shift2, len);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getIntLittleEndian(byte[] input, int offset) {
        return com.google.common.primitives.Ints.fromBytes(input[offset + 3], input[offset + 2], input[offset + 1], input[offset]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int mixK1(int k1) {
        return java.lang.Integer.rotateLeft(k1 * C1, 15) * C2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int mixH1(int h1, int k1) {
        return (java.lang.Integer.rotateLeft(h1 ^ k1, 13) * 5) - 430675100;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.common.hash.HashCode fmix(int h1, int length) {
        int h12 = h1 ^ length;
        int h13 = (h12 ^ (h12 >>> 16)) * (-2048144789);
        int h14 = (h13 ^ (h13 >>> 13)) * (-1028477387);
        return com.google.common.hash.HashCode.fromInt(h14 ^ (h14 >>> 16));
    }

    private static final class Murmur3_32Hasher extends com.google.common.hash.AbstractHasher {
        private long buffer;
        private int h1;
        private int shift;
        private int length = 0;
        private boolean isDone = false;

        Murmur3_32Hasher(int seed) {
            this.h1 = seed;
        }

        private void update(int nBytes, long update) {
            long j = this.buffer;
            int i = this.shift;
            long j2 = j | ((4294967295L & update) << i);
            this.buffer = j2;
            int i2 = i + (nBytes * 8);
            this.shift = i2;
            this.length += nBytes;
            if (i2 >= 32) {
                this.h1 = com.google.common.hash.Murmur3_32HashFunction.mixH1(this.h1, com.google.common.hash.Murmur3_32HashFunction.mixK1((int) j2));
                this.buffer >>>= 32;
                this.shift -= 32;
            }
        }

        @Override // com.google.common.hash.PrimitiveSink
        public com.google.common.hash.Hasher putByte(byte b) {
            update(1, b & com.google.common.primitives.UnsignedBytes.MAX_VALUE);
            return this;
        }

        @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.PrimitiveSink
        public com.google.common.hash.Hasher putBytes(byte[] bytes, int off, int len) {
            com.google.common.base.Preconditions.checkPositionIndexes(off, off + len, bytes.length);
            int i = 0;
            while (i + 4 <= len) {
                update(4, com.google.common.hash.Murmur3_32HashFunction.getIntLittleEndian(bytes, off + i));
                i += 4;
            }
            while (i < len) {
                putByte(bytes[off + i]);
                i++;
            }
            return this;
        }

        @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.PrimitiveSink
        public com.google.common.hash.Hasher putBytes(java.nio.ByteBuffer buffer) {
            java.nio.ByteOrder bo = buffer.order();
            buffer.order(java.nio.ByteOrder.LITTLE_ENDIAN);
            while (buffer.remaining() >= 4) {
                putInt(buffer.getInt());
            }
            while (buffer.hasRemaining()) {
                putByte(buffer.get());
            }
            buffer.order(bo);
            return this;
        }

        @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.PrimitiveSink
        public com.google.common.hash.Hasher putInt(int i) {
            update(4, i);
            return this;
        }

        @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.PrimitiveSink
        public com.google.common.hash.Hasher putLong(long l) {
            update(4, (int) l);
            update(4, l >>> 32);
            return this;
        }

        @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.PrimitiveSink
        public com.google.common.hash.Hasher putChar(char c) {
            update(2, c);
            return this;
        }

        @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.PrimitiveSink
        public com.google.common.hash.Hasher putString(java.lang.CharSequence input, java.nio.charset.Charset charset) {
            if (com.google.common.base.Charsets.UTF_8.equals(charset)) {
                int utf16Length = input.length();
                int i = 0;
                while (i + 4 <= utf16Length) {
                    char c0 = input.charAt(i);
                    char c1 = input.charAt(i + 1);
                    char c2 = input.charAt(i + 2);
                    char c3 = input.charAt(i + 3);
                    if (c0 >= 128 || c1 >= 128 || c2 >= 128 || c3 >= 128) {
                        break;
                    }
                    update(4, (c1 << '\b') | c0 | (c2 << 16) | (c3 << 24));
                    i += 4;
                }
                while (i < utf16Length) {
                    char c = input.charAt(i);
                    if (c < 128) {
                        update(1, c);
                    } else if (c < 2048) {
                        update(2, com.google.common.hash.Murmur3_32HashFunction.charToTwoUtf8Bytes(c));
                    } else if (c < 55296 || c > 57343) {
                        update(3, com.google.common.hash.Murmur3_32HashFunction.charToThreeUtf8Bytes(c));
                    } else {
                        int codePoint = java.lang.Character.codePointAt(input, i);
                        if (codePoint == c) {
                            putBytes(input.subSequence(i, utf16Length).toString().getBytes(charset));
                            return this;
                        }
                        i++;
                        update(4, com.google.common.hash.Murmur3_32HashFunction.codePointToFourUtf8Bytes(codePoint));
                    }
                    i++;
                }
                return this;
            }
            return super.putString(input, charset);
        }

        @Override // com.google.common.hash.Hasher
        public com.google.common.hash.HashCode hash() {
            com.google.common.base.Preconditions.checkState(!this.isDone);
            this.isDone = true;
            int iMixK1 = this.h1 ^ com.google.common.hash.Murmur3_32HashFunction.mixK1((int) this.buffer);
            this.h1 = iMixK1;
            return com.google.common.hash.Murmur3_32HashFunction.fmix(iMixK1, this.length);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long codePointToFourUtf8Bytes(int codePoint) {
        return (((codePoint >>> 18) | 240) & 255) | ((((codePoint >>> 12) & 63) | 128) << 8) | ((((codePoint >>> 6) & 63) | 128) << 16) | (((codePoint & 63) | 128) << 24);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long charToThreeUtf8Bytes(char c) {
        return (((c >>> '\f') | 480) & 255) | ((((c >>> 6) & 63) | com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT) << 8) | (((c & '?') | com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT) << 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long charToTwoUtf8Bytes(char c) {
        return (((c >>> 6) | 960) & 255) | (((c & '?') | com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT) << 8);
    }
}
