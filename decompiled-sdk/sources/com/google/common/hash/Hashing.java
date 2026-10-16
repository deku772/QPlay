package com.google.common.hash;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Hashing {
    static final int GOOD_FAST_HASH_SEED = (int) java.lang.System.currentTimeMillis();

    public static com.google.common.hash.HashFunction goodFastHash(int minimumBits) {
        int bits = checkPositiveAndMakeMultipleOf32(minimumBits);
        if (bits == 32) {
            return com.google.common.hash.Murmur3_32HashFunction.GOOD_FAST_HASH_32;
        }
        if (bits > 128) {
            int hashFunctionsNeeded = (bits + 127) / com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT;
            com.google.common.hash.HashFunction[] hashFunctions = new com.google.common.hash.HashFunction[hashFunctionsNeeded];
            hashFunctions[0] = com.google.common.hash.Murmur3_128HashFunction.GOOD_FAST_HASH_128;
            int seed = GOOD_FAST_HASH_SEED;
            for (int i = 1; i < hashFunctionsNeeded; i++) {
                seed += 1500450271;
                hashFunctions[i] = murmur3_128(seed);
            }
            return new com.google.common.hash.Hashing.ConcatenatedHashFunction(hashFunctions);
        }
        return com.google.common.hash.Murmur3_128HashFunction.GOOD_FAST_HASH_128;
    }

    public static com.google.common.hash.HashFunction murmur3_32(int seed) {
        return new com.google.common.hash.Murmur3_32HashFunction(seed);
    }

    public static com.google.common.hash.HashFunction murmur3_32() {
        return com.google.common.hash.Murmur3_32HashFunction.MURMUR3_32;
    }

    public static com.google.common.hash.HashFunction murmur3_128(int seed) {
        return new com.google.common.hash.Murmur3_128HashFunction(seed);
    }

    public static com.google.common.hash.HashFunction murmur3_128() {
        return com.google.common.hash.Murmur3_128HashFunction.MURMUR3_128;
    }

    public static com.google.common.hash.HashFunction sipHash24() {
        return com.google.common.hash.SipHashFunction.SIP_HASH_24;
    }

    public static com.google.common.hash.HashFunction sipHash24(long k0, long k1) {
        return new com.google.common.hash.SipHashFunction(2, 4, k0, k1);
    }

    @java.lang.Deprecated
    public static com.google.common.hash.HashFunction md5() {
        return com.google.common.hash.Hashing.Md5Holder.MD5;
    }

    private static class Md5Holder {
        static final com.google.common.hash.HashFunction MD5 = new com.google.common.hash.MessageDigestHashFunction("MD5", "Hashing.md5()");

        private Md5Holder() {
        }
    }

    @java.lang.Deprecated
    public static com.google.common.hash.HashFunction sha1() {
        return com.google.common.hash.Hashing.Sha1Holder.SHA_1;
    }

    private static class Sha1Holder {
        static final com.google.common.hash.HashFunction SHA_1 = new com.google.common.hash.MessageDigestHashFunction("SHA-1", "Hashing.sha1()");

        private Sha1Holder() {
        }
    }

    public static com.google.common.hash.HashFunction sha256() {
        return com.google.common.hash.Hashing.Sha256Holder.SHA_256;
    }

    private static class Sha256Holder {
        static final com.google.common.hash.HashFunction SHA_256 = new com.google.common.hash.MessageDigestHashFunction("SHA-256", "Hashing.sha256()");

        private Sha256Holder() {
        }
    }

    public static com.google.common.hash.HashFunction sha384() {
        return com.google.common.hash.Hashing.Sha384Holder.SHA_384;
    }

    private static class Sha384Holder {
        static final com.google.common.hash.HashFunction SHA_384 = new com.google.common.hash.MessageDigestHashFunction("SHA-384", "Hashing.sha384()");

        private Sha384Holder() {
        }
    }

    public static com.google.common.hash.HashFunction sha512() {
        return com.google.common.hash.Hashing.Sha512Holder.SHA_512;
    }

    private static class Sha512Holder {
        static final com.google.common.hash.HashFunction SHA_512 = new com.google.common.hash.MessageDigestHashFunction("SHA-512", "Hashing.sha512()");

        private Sha512Holder() {
        }
    }

    public static com.google.common.hash.HashFunction hmacMd5(java.security.Key key) {
        return new com.google.common.hash.MacHashFunction("HmacMD5", key, hmacToString("hmacMd5", key));
    }

    public static com.google.common.hash.HashFunction hmacMd5(byte[] key) {
        return hmacMd5(new javax.crypto.spec.SecretKeySpec((byte[]) com.google.common.base.Preconditions.checkNotNull(key), "HmacMD5"));
    }

    public static com.google.common.hash.HashFunction hmacSha1(java.security.Key key) {
        return new com.google.common.hash.MacHashFunction("HmacSHA1", key, hmacToString("hmacSha1", key));
    }

    public static com.google.common.hash.HashFunction hmacSha1(byte[] key) {
        return hmacSha1(new javax.crypto.spec.SecretKeySpec((byte[]) com.google.common.base.Preconditions.checkNotNull(key), "HmacSHA1"));
    }

    public static com.google.common.hash.HashFunction hmacSha256(java.security.Key key) {
        return new com.google.common.hash.MacHashFunction("HmacSHA256", key, hmacToString("hmacSha256", key));
    }

    public static com.google.common.hash.HashFunction hmacSha256(byte[] key) {
        return hmacSha256(new javax.crypto.spec.SecretKeySpec((byte[]) com.google.common.base.Preconditions.checkNotNull(key), "HmacSHA256"));
    }

    public static com.google.common.hash.HashFunction hmacSha512(java.security.Key key) {
        return new com.google.common.hash.MacHashFunction("HmacSHA512", key, hmacToString("hmacSha512", key));
    }

    public static com.google.common.hash.HashFunction hmacSha512(byte[] key) {
        return hmacSha512(new javax.crypto.spec.SecretKeySpec((byte[]) com.google.common.base.Preconditions.checkNotNull(key), "HmacSHA512"));
    }

    private static java.lang.String hmacToString(java.lang.String methodName, java.security.Key key) {
        return java.lang.String.format("Hashing.%s(Key[algorithm=%s, format=%s])", methodName, key.getAlgorithm(), key.getFormat());
    }

    public static com.google.common.hash.HashFunction crc32c() {
        return com.google.common.hash.Crc32cHashFunction.CRC_32_C;
    }

    public static com.google.common.hash.HashFunction crc32() {
        return com.google.common.hash.Hashing.ChecksumType.CRC_32.hashFunction;
    }

    public static com.google.common.hash.HashFunction adler32() {
        return com.google.common.hash.Hashing.ChecksumType.ADLER_32.hashFunction;
    }

    @com.google.errorprone.annotations.Immutable
    enum ChecksumType implements com.google.common.hash.ImmutableSupplier<java.util.zip.Checksum> {
        CRC_32("Hashing.crc32()") { // from class: com.google.common.hash.Hashing.ChecksumType.1
            @Override // com.google.common.base.Supplier
            public java.util.zip.Checksum get() {
                return new java.util.zip.CRC32();
            }
        },
        ADLER_32("Hashing.adler32()") { // from class: com.google.common.hash.Hashing.ChecksumType.2
            @Override // com.google.common.base.Supplier
            public java.util.zip.Checksum get() {
                return new java.util.zip.Adler32();
            }
        };

        public final com.google.common.hash.HashFunction hashFunction;

        ChecksumType(java.lang.String toString) {
            this.hashFunction = new com.google.common.hash.ChecksumHashFunction(this, 32, toString);
        }
    }

    public static com.google.common.hash.HashFunction farmHashFingerprint64() {
        return com.google.common.hash.FarmHashFingerprint64.FARMHASH_FINGERPRINT_64;
    }

    public static int consistentHash(com.google.common.hash.HashCode hashCode, int buckets) {
        return consistentHash(hashCode.padToLong(), buckets);
    }

    public static int consistentHash(long input, int buckets) {
        com.google.common.base.Preconditions.checkArgument(buckets > 0, "buckets must be positive: %s", buckets);
        com.google.common.hash.Hashing.LinearCongruentialGenerator generator = new com.google.common.hash.Hashing.LinearCongruentialGenerator(input);
        int candidate = 0;
        while (true) {
            int next = (int) ((candidate + 1) / generator.nextDouble());
            if (next < 0 || next >= buckets) {
                break;
            }
            candidate = next;
        }
        return candidate;
    }

    public static com.google.common.hash.HashCode combineOrdered(java.lang.Iterable<com.google.common.hash.HashCode> hashCodes) {
        java.util.Iterator<com.google.common.hash.HashCode> iterator = hashCodes.iterator();
        com.google.common.base.Preconditions.checkArgument(iterator.hasNext(), "Must be at least 1 hash code to combine.");
        int bits = iterator.next().bits();
        byte[] resultBytes = new byte[bits / 8];
        for (com.google.common.hash.HashCode hashCode : hashCodes) {
            byte[] nextBytes = hashCode.asBytes();
            com.google.common.base.Preconditions.checkArgument(nextBytes.length == resultBytes.length, "All hashcodes must have the same bit length.");
            for (int i = 0; i < nextBytes.length; i++) {
                resultBytes[i] = (byte) ((resultBytes[i] * 37) ^ nextBytes[i]);
            }
        }
        return com.google.common.hash.HashCode.fromBytesNoCopy(resultBytes);
    }

    public static com.google.common.hash.HashCode combineUnordered(java.lang.Iterable<com.google.common.hash.HashCode> hashCodes) {
        java.util.Iterator<com.google.common.hash.HashCode> iterator = hashCodes.iterator();
        com.google.common.base.Preconditions.checkArgument(iterator.hasNext(), "Must be at least 1 hash code to combine.");
        byte[] resultBytes = new byte[iterator.next().bits() / 8];
        for (com.google.common.hash.HashCode hashCode : hashCodes) {
            byte[] nextBytes = hashCode.asBytes();
            com.google.common.base.Preconditions.checkArgument(nextBytes.length == resultBytes.length, "All hashcodes must have the same bit length.");
            for (int i = 0; i < nextBytes.length; i++) {
                resultBytes[i] = (byte) (resultBytes[i] + nextBytes[i]);
            }
        }
        return com.google.common.hash.HashCode.fromBytesNoCopy(resultBytes);
    }

    static int checkPositiveAndMakeMultipleOf32(int bits) {
        com.google.common.base.Preconditions.checkArgument(bits > 0, "Number of bits must be positive");
        return (bits + 31) & (-32);
    }

    public static com.google.common.hash.HashFunction concatenating(com.google.common.hash.HashFunction first, com.google.common.hash.HashFunction second, com.google.common.hash.HashFunction... rest) {
        java.util.List<com.google.common.hash.HashFunction> list = new java.util.ArrayList<>();
        list.add(first);
        list.add(second);
        list.addAll(java.util.Arrays.asList(rest));
        return new com.google.common.hash.Hashing.ConcatenatedHashFunction((com.google.common.hash.HashFunction[]) list.toArray(new com.google.common.hash.HashFunction[0]));
    }

    public static com.google.common.hash.HashFunction concatenating(java.lang.Iterable<com.google.common.hash.HashFunction> hashFunctions) {
        com.google.common.base.Preconditions.checkNotNull(hashFunctions);
        java.util.List<com.google.common.hash.HashFunction> list = new java.util.ArrayList<>();
        for (com.google.common.hash.HashFunction hashFunction : hashFunctions) {
            list.add(hashFunction);
        }
        com.google.common.base.Preconditions.checkArgument(list.size() > 0, "number of hash functions (%s) must be > 0", list.size());
        return new com.google.common.hash.Hashing.ConcatenatedHashFunction((com.google.common.hash.HashFunction[]) list.toArray(new com.google.common.hash.HashFunction[0]));
    }

    private static final class ConcatenatedHashFunction extends com.google.common.hash.AbstractCompositeHashFunction {
        private ConcatenatedHashFunction(com.google.common.hash.HashFunction... functions) {
            super(functions);
            for (com.google.common.hash.HashFunction function : functions) {
                com.google.common.base.Preconditions.checkArgument(function.bits() % 8 == 0, "the number of bits (%s) in hashFunction (%s) must be divisible by 8", function.bits(), (java.lang.Object) function);
            }
        }

        @Override // com.google.common.hash.AbstractCompositeHashFunction
        com.google.common.hash.HashCode makeHash(com.google.common.hash.Hasher[] hashers) {
            byte[] bytes = new byte[bits() / 8];
            int i = 0;
            for (com.google.common.hash.Hasher hasher : hashers) {
                com.google.common.hash.HashCode newHash = hasher.hash();
                i += newHash.writeBytesTo(bytes, i, newHash.bits() / 8);
            }
            return com.google.common.hash.HashCode.fromBytesNoCopy(bytes);
        }

        @Override // com.google.common.hash.HashFunction
        public int bits() {
            int bitSum = 0;
            for (com.google.common.hash.HashFunction function : this.functions) {
                bitSum += function.bits();
            }
            return bitSum;
        }

        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
            if (object instanceof com.google.common.hash.Hashing.ConcatenatedHashFunction) {
                com.google.common.hash.Hashing.ConcatenatedHashFunction other = (com.google.common.hash.Hashing.ConcatenatedHashFunction) object;
                return java.util.Arrays.equals(this.functions, other.functions);
            }
            return false;
        }

        public int hashCode() {
            return java.util.Arrays.hashCode(this.functions);
        }
    }

    private static final class LinearCongruentialGenerator {
        private long state;

        public LinearCongruentialGenerator(long seed) {
            this.state = seed;
        }

        public double nextDouble() {
            this.state = (this.state * 2862933555777941757L) + 1;
            return (((int) (r0 >>> 33)) + 1) / 2.147483648E9d;
        }
    }

    private Hashing() {
    }
}
