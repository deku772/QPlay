package com.google.common.hash;

@com.google.errorprone.annotations.Immutable
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class Murmur3_128HashFunction extends com.google.common.hash.AbstractHashFunction implements java.io.Serializable {
    private static final long serialVersionUID = 0;
    private final int seed;
    static final com.google.common.hash.HashFunction MURMUR3_128 = new com.google.common.hash.Murmur3_128HashFunction(0);
    static final com.google.common.hash.HashFunction GOOD_FAST_HASH_128 = new com.google.common.hash.Murmur3_128HashFunction(com.google.common.hash.Hashing.GOOD_FAST_HASH_SEED);

    Murmur3_128HashFunction(int seed) {
        this.seed = seed;
    }

    @Override // com.google.common.hash.HashFunction
    public int bits() {
        return com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT;
    }

    @Override // com.google.common.hash.HashFunction
    public com.google.common.hash.Hasher newHasher() {
        return new com.google.common.hash.Murmur3_128HashFunction.Murmur3_128Hasher(this.seed);
    }

    public java.lang.String toString() {
        return new java.lang.StringBuilder(32).append("Hashing.murmur3_128(").append(this.seed).append(")").toString();
    }

    public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
        if (!(object instanceof com.google.common.hash.Murmur3_128HashFunction)) {
            return false;
        }
        com.google.common.hash.Murmur3_128HashFunction other = (com.google.common.hash.Murmur3_128HashFunction) object;
        return this.seed == other.seed;
    }

    public int hashCode() {
        return getClass().hashCode() ^ this.seed;
    }

    private static final class Murmur3_128Hasher extends com.google.common.hash.AbstractStreamingHasher {
        private static final long C1 = -8663945395140668459L;
        private static final long C2 = 5545529020109919103L;
        private static final int CHUNK_SIZE = 16;
        private long h1;
        private long h2;
        private int length;

        Murmur3_128Hasher(int seed) {
            super(16);
            this.h1 = seed;
            this.h2 = seed;
            this.length = 0;
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        protected void process(java.nio.ByteBuffer bb) {
            long k1 = bb.getLong();
            long k2 = bb.getLong();
            bmix64(k1, k2);
            this.length += 16;
        }

        private void bmix64(long k1, long k2) {
            long jMixK1 = this.h1 ^ mixK1(k1);
            this.h1 = jMixK1;
            long jRotateLeft = java.lang.Long.rotateLeft(jMixK1, 27);
            this.h1 = jRotateLeft;
            long j = this.h2;
            long j2 = jRotateLeft + j;
            this.h1 = j2;
            this.h1 = (j2 * 5) + 1390208809;
            long jMixK2 = mixK2(k2) ^ j;
            this.h2 = jMixK2;
            long jRotateLeft2 = java.lang.Long.rotateLeft(jMixK2, 31);
            this.h2 = jRotateLeft2;
            long j3 = jRotateLeft2 + this.h1;
            this.h2 = j3;
            this.h2 = (j3 * 5) + 944331445;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.common.hash.AbstractStreamingHasher
        protected void processRemaining(java.nio.ByteBuffer bb) {
            long k1;
            long k12 = 0;
            long k2 = 0;
            this.length += bb.remaining();
            switch (bb.remaining()) {
                case 1:
                    k1 = k12 ^ com.google.common.primitives.UnsignedBytes.toInt(bb.get(0));
                    this.h1 ^= mixK1(k1);
                    this.h2 ^= mixK2(k2);
                    return;
                case 2:
                    k12 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(1)) << 8;
                    k1 = k12 ^ com.google.common.primitives.UnsignedBytes.toInt(bb.get(0));
                    this.h1 ^= mixK1(k1);
                    this.h2 ^= mixK2(k2);
                    return;
                case 3:
                    k12 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(2)) << 16;
                    k12 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(1)) << 8;
                    k1 = k12 ^ com.google.common.primitives.UnsignedBytes.toInt(bb.get(0));
                    this.h1 ^= mixK1(k1);
                    this.h2 ^= mixK2(k2);
                    return;
                case 4:
                    k12 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(3)) << 24;
                    k12 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(2)) << 16;
                    k12 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(1)) << 8;
                    k1 = k12 ^ com.google.common.primitives.UnsignedBytes.toInt(bb.get(0));
                    this.h1 ^= mixK1(k1);
                    this.h2 ^= mixK2(k2);
                    return;
                case 5:
                    k12 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(4)) << 32;
                    k12 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(3)) << 24;
                    k12 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(2)) << 16;
                    k12 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(1)) << 8;
                    k1 = k12 ^ com.google.common.primitives.UnsignedBytes.toInt(bb.get(0));
                    this.h1 ^= mixK1(k1);
                    this.h2 ^= mixK2(k2);
                    return;
                case 6:
                    k12 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(5)) << 40;
                    k12 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(4)) << 32;
                    k12 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(3)) << 24;
                    k12 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(2)) << 16;
                    k12 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(1)) << 8;
                    k1 = k12 ^ com.google.common.primitives.UnsignedBytes.toInt(bb.get(0));
                    this.h1 ^= mixK1(k1);
                    this.h2 ^= mixK2(k2);
                    return;
                case 7:
                    k12 = 0 ^ (com.google.common.primitives.UnsignedBytes.toInt(bb.get(6)) << 48);
                    k12 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(5)) << 40;
                    k12 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(4)) << 32;
                    k12 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(3)) << 24;
                    k12 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(2)) << 16;
                    k12 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(1)) << 8;
                    k1 = k12 ^ com.google.common.primitives.UnsignedBytes.toInt(bb.get(0));
                    this.h1 ^= mixK1(k1);
                    this.h2 ^= mixK2(k2);
                    return;
                case 8:
                    k1 = 0 ^ bb.getLong();
                    this.h1 ^= mixK1(k1);
                    this.h2 ^= mixK2(k2);
                    return;
                case 9:
                    k2 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(8));
                    k1 = 0 ^ bb.getLong();
                    this.h1 ^= mixK1(k1);
                    this.h2 ^= mixK2(k2);
                    return;
                case 10:
                    k2 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(9)) << 8;
                    k2 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(8));
                    k1 = 0 ^ bb.getLong();
                    this.h1 ^= mixK1(k1);
                    this.h2 ^= mixK2(k2);
                    return;
                case 11:
                    k2 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(10)) << 16;
                    k2 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(9)) << 8;
                    k2 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(8));
                    k1 = 0 ^ bb.getLong();
                    this.h1 ^= mixK1(k1);
                    this.h2 ^= mixK2(k2);
                    return;
                case 12:
                    k2 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(11)) << 24;
                    k2 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(10)) << 16;
                    k2 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(9)) << 8;
                    k2 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(8));
                    k1 = 0 ^ bb.getLong();
                    this.h1 ^= mixK1(k1);
                    this.h2 ^= mixK2(k2);
                    return;
                case 13:
                    k2 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(12)) << 32;
                    k2 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(11)) << 24;
                    k2 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(10)) << 16;
                    k2 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(9)) << 8;
                    k2 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(8));
                    k1 = 0 ^ bb.getLong();
                    this.h1 ^= mixK1(k1);
                    this.h2 ^= mixK2(k2);
                    return;
                case 14:
                    k2 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(13)) << 40;
                    k2 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(12)) << 32;
                    k2 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(11)) << 24;
                    k2 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(10)) << 16;
                    k2 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(9)) << 8;
                    k2 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(8));
                    k1 = 0 ^ bb.getLong();
                    this.h1 ^= mixK1(k1);
                    this.h2 ^= mixK2(k2);
                    return;
                case 15:
                    k2 = 0 ^ (com.google.common.primitives.UnsignedBytes.toInt(bb.get(14)) << 48);
                    k2 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(13)) << 40;
                    k2 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(12)) << 32;
                    k2 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(11)) << 24;
                    k2 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(10)) << 16;
                    k2 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(9)) << 8;
                    k2 ^= com.google.common.primitives.UnsignedBytes.toInt(bb.get(8));
                    k1 = 0 ^ bb.getLong();
                    this.h1 ^= mixK1(k1);
                    this.h2 ^= mixK2(k2);
                    return;
                default:
                    throw new java.lang.AssertionError("Should never get here.");
            }
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        protected com.google.common.hash.HashCode makeHash() {
            long j = this.h1;
            int i = this.length;
            long j2 = j ^ i;
            this.h1 = j2;
            long j3 = this.h2 ^ i;
            this.h2 = j3;
            long j4 = j2 + j3;
            this.h1 = j4;
            this.h2 = j3 + j4;
            this.h1 = fmix64(j4);
            long jFmix64 = fmix64(this.h2);
            this.h2 = jFmix64;
            long j5 = this.h1 + jFmix64;
            this.h1 = j5;
            this.h2 = jFmix64 + j5;
            return com.google.common.hash.HashCode.fromBytesNoCopy(java.nio.ByteBuffer.wrap(new byte[16]).order(java.nio.ByteOrder.LITTLE_ENDIAN).putLong(this.h1).putLong(this.h2).array());
        }

        private static long fmix64(long k) {
            long k2 = (k ^ (k >>> 33)) * (-49064778989728563L);
            long k3 = (k2 ^ (k2 >>> 33)) * (-4265267296055464877L);
            return k3 ^ (k3 >>> 33);
        }

        private static long mixK1(long k1) {
            return java.lang.Long.rotateLeft(k1 * C1, 31) * C2;
        }

        private static long mixK2(long k2) {
            return java.lang.Long.rotateLeft(k2 * C2, 33) * C1;
        }
    }
}
