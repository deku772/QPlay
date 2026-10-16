package com.google.common.hash;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
enum BloomFilterStrategies implements com.google.common.hash.BloomFilter.Strategy {
    MURMUR128_MITZ_32 { // from class: com.google.common.hash.BloomFilterStrategies.1
        @Override // com.google.common.hash.BloomFilter.Strategy
        public <T> boolean put(T object, com.google.common.hash.Funnel<? super T> funnel, int numHashFunctions, com.google.common.hash.BloomFilterStrategies.LockFreeBitArray bits) {
            long bitSize = bits.bitSize();
            long hash64 = com.google.common.hash.Hashing.murmur3_128().hashObject(object, funnel).asLong();
            int hash1 = (int) hash64;
            int hash2 = (int) (hash64 >>> 32);
            boolean bitsChanged = false;
            for (int i = 1; i <= numHashFunctions; i++) {
                int combinedHash = (i * hash2) + hash1;
                if (combinedHash < 0) {
                    combinedHash = ~combinedHash;
                }
                bitsChanged |= bits.set(combinedHash % bitSize);
            }
            return bitsChanged;
        }

        @Override // com.google.common.hash.BloomFilter.Strategy
        public <T> boolean mightContain(T object, com.google.common.hash.Funnel<? super T> funnel, int numHashFunctions, com.google.common.hash.BloomFilterStrategies.LockFreeBitArray bits) {
            long bitSize = bits.bitSize();
            long hash64 = com.google.common.hash.Hashing.murmur3_128().hashObject(object, funnel).asLong();
            int hash1 = (int) hash64;
            int hash2 = (int) (hash64 >>> 32);
            for (int i = 1; i <= numHashFunctions; i++) {
                int combinedHash = (i * hash2) + hash1;
                if (combinedHash < 0) {
                    combinedHash = ~combinedHash;
                }
                if (!bits.get(combinedHash % bitSize)) {
                    return false;
                }
            }
            return true;
        }
    },
    MURMUR128_MITZ_64 { // from class: com.google.common.hash.BloomFilterStrategies.2
        @Override // com.google.common.hash.BloomFilter.Strategy
        public <T> boolean put(T object, com.google.common.hash.Funnel<? super T> funnel, int numHashFunctions, com.google.common.hash.BloomFilterStrategies.LockFreeBitArray bits) {
            long bitSize = bits.bitSize();
            byte[] bytes = com.google.common.hash.Hashing.murmur3_128().hashObject(object, funnel).getBytesInternal();
            long hash1 = lowerEight(bytes);
            long hash2 = upperEight(bytes);
            boolean bitsChanged = false;
            long combinedHash = hash1;
            int i = 0;
            while (i < numHashFunctions) {
                bitsChanged |= bits.set((Long.MAX_VALUE & combinedHash) % bitSize);
                combinedHash += hash2;
                i++;
                bytes = bytes;
            }
            return bitsChanged;
        }

        @Override // com.google.common.hash.BloomFilter.Strategy
        public <T> boolean mightContain(T object, com.google.common.hash.Funnel<? super T> funnel, int numHashFunctions, com.google.common.hash.BloomFilterStrategies.LockFreeBitArray bits) {
            long bitSize = bits.bitSize();
            byte[] bytes = com.google.common.hash.Hashing.murmur3_128().hashObject(object, funnel).getBytesInternal();
            long hash1 = lowerEight(bytes);
            long hash2 = upperEight(bytes);
            long combinedHash = hash1;
            for (int i = 0; i < numHashFunctions; i++) {
                if (!bits.get((Long.MAX_VALUE & combinedHash) % bitSize)) {
                    return false;
                }
                combinedHash += hash2;
            }
            return true;
        }

        private long lowerEight(byte[] bytes) {
            return com.google.common.primitives.Longs.fromBytes(bytes[7], bytes[6], bytes[5], bytes[4], bytes[3], bytes[2], bytes[1], bytes[0]);
        }

        private long upperEight(byte[] bytes) {
            return com.google.common.primitives.Longs.fromBytes(bytes[15], bytes[14], bytes[13], bytes[12], bytes[11], bytes[10], bytes[9], bytes[8]);
        }
    };

    static final class LockFreeBitArray {
        private static final int LONG_ADDRESSABLE_BITS = 6;
        private final com.google.common.hash.LongAddable bitCount;
        final java.util.concurrent.atomic.AtomicLongArray data;

        LockFreeBitArray(long bits) {
            com.google.common.base.Preconditions.checkArgument(bits > 0, "data length is zero!");
            this.data = new java.util.concurrent.atomic.AtomicLongArray(com.google.common.primitives.Ints.checkedCast(com.google.common.math.LongMath.divide(bits, 64L, java.math.RoundingMode.CEILING)));
            this.bitCount = com.google.common.hash.LongAddables.create();
        }

        LockFreeBitArray(long[] data) {
            com.google.common.base.Preconditions.checkArgument(data.length > 0, "data length is zero!");
            this.data = new java.util.concurrent.atomic.AtomicLongArray(data);
            this.bitCount = com.google.common.hash.LongAddables.create();
            long bitCount = 0;
            for (long value : data) {
                bitCount += java.lang.Long.bitCount(value);
            }
            this.bitCount.add(bitCount);
        }

        boolean set(long bitIndex) {
            long oldValue;
            long newValue;
            if (get(bitIndex)) {
                return false;
            }
            int longIndex = (int) (bitIndex >>> 6);
            long mask = 1 << ((int) bitIndex);
            do {
                oldValue = this.data.get(longIndex);
                newValue = oldValue | mask;
                if (oldValue == newValue) {
                    return false;
                }
            } while (!this.data.compareAndSet(longIndex, oldValue, newValue));
            this.bitCount.increment();
            return true;
        }

        boolean get(long bitIndex) {
            return (this.data.get((int) (bitIndex >>> 6)) & (1 << ((int) bitIndex))) != 0;
        }

        public static long[] toPlainArray(java.util.concurrent.atomic.AtomicLongArray atomicLongArray) {
            long[] array = new long[atomicLongArray.length()];
            for (int i = 0; i < array.length; i++) {
                array[i] = atomicLongArray.get(i);
            }
            return array;
        }

        long bitSize() {
            return this.data.length() * 64;
        }

        long bitCount() {
            return this.bitCount.sum();
        }

        com.google.common.hash.BloomFilterStrategies.LockFreeBitArray copy() {
            return new com.google.common.hash.BloomFilterStrategies.LockFreeBitArray(toPlainArray(this.data));
        }

        void putAll(com.google.common.hash.BloomFilterStrategies.LockFreeBitArray other) {
            long ourLongOld;
            long ourLongNew;
            com.google.common.base.Preconditions.checkArgument(this.data.length() == other.data.length(), "BitArrays must be of equal length (%s != %s)", this.data.length(), other.data.length());
            for (int i = 0; i < this.data.length(); i++) {
                long otherLong = other.data.get(i);
                boolean changedAnyBits = true;
                while (true) {
                    ourLongOld = this.data.get(i);
                    ourLongNew = ourLongOld | otherLong;
                    if (ourLongOld == ourLongNew) {
                        changedAnyBits = false;
                        break;
                    } else if (this.data.compareAndSet(i, ourLongOld, ourLongNew)) {
                        break;
                    }
                }
                if (changedAnyBits) {
                    int bitsAdded = java.lang.Long.bitCount(ourLongNew) - java.lang.Long.bitCount(ourLongOld);
                    this.bitCount.add(bitsAdded);
                }
            }
        }

        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
            if (o instanceof com.google.common.hash.BloomFilterStrategies.LockFreeBitArray) {
                com.google.common.hash.BloomFilterStrategies.LockFreeBitArray lockFreeBitArray = (com.google.common.hash.BloomFilterStrategies.LockFreeBitArray) o;
                return java.util.Arrays.equals(toPlainArray(this.data), toPlainArray(lockFreeBitArray.data));
            }
            return false;
        }

        public int hashCode() {
            return java.util.Arrays.hashCode(toPlainArray(this.data));
        }
    }
}
