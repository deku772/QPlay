package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class CompactHashing {
    private static final int BYTE_MASK = 255;
    private static final int BYTE_MAX_SIZE = 256;
    static final int DEFAULT_SIZE = 3;
    static final int HASH_TABLE_BITS_MASK = 31;
    private static final int HASH_TABLE_BITS_MAX_BITS = 5;
    static final int MAX_SIZE = 1073741823;
    private static final int MIN_HASH_TABLE_SIZE = 4;
    static final int MODIFICATION_COUNT_INCREMENT = 32;
    private static final int SHORT_MASK = 65535;
    private static final int SHORT_MAX_SIZE = 65536;
    static final byte UNSET = 0;

    private CompactHashing() {
    }

    static int tableSize(int expectedSize) {
        return java.lang.Math.max(4, com.google.common.collect.Hashing.closedTableSize(expectedSize + 1, 1.0d));
    }

    static java.lang.Object createTable(int buckets) {
        if (buckets < 2 || buckets > 1073741824 || java.lang.Integer.highestOneBit(buckets) != buckets) {
            throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(52).append("must be power of 2 between 2^1 and 2^30: ").append(buckets).toString());
        }
        if (buckets <= BYTE_MAX_SIZE) {
            return new byte[buckets];
        }
        if (buckets <= 65536) {
            return new short[buckets];
        }
        return new int[buckets];
    }

    static void tableClear(java.lang.Object table) {
        if (table instanceof byte[]) {
            java.util.Arrays.fill((byte[]) table, (byte) 0);
        } else if (table instanceof short[]) {
            java.util.Arrays.fill((short[]) table, (short) 0);
        } else {
            java.util.Arrays.fill((int[]) table, 0);
        }
    }

    static int tableGet(java.lang.Object table, int index) {
        if (table instanceof byte[]) {
            return ((byte[]) table)[index] & com.google.common.primitives.UnsignedBytes.MAX_VALUE;
        }
        if (table instanceof short[]) {
            return ((short[]) table)[index] & SHORT_MASK;
        }
        return ((int[]) table)[index];
    }

    static void tableSet(java.lang.Object table, int index, int entry) {
        if (table instanceof byte[]) {
            ((byte[]) table)[index] = (byte) entry;
        } else if (table instanceof short[]) {
            ((short[]) table)[index] = (short) entry;
        } else {
            ((int[]) table)[index] = entry;
        }
    }

    static int newCapacity(int mask) {
        return (mask < 32 ? 4 : 2) * (mask + 1);
    }

    static int getHashPrefix(int value, int mask) {
        return (~mask) & value;
    }

    static int getNext(int entry, int mask) {
        return entry & mask;
    }

    static int maskCombine(int prefix, int suffix, int mask) {
        return ((~mask) & prefix) | (suffix & mask);
    }

    static int remove(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object value, int mask, java.lang.Object table, int[] entries, java.lang.Object[] keys, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object[] values) {
        int hash = com.google.common.collect.Hashing.smearedHash(key);
        int tableIndex = hash & mask;
        int next = tableGet(table, tableIndex);
        if (next == 0) {
            return -1;
        }
        int hashPrefix = getHashPrefix(hash, mask);
        int lastEntryIndex = -1;
        do {
            int entryIndex = next - 1;
            int entry = entries[entryIndex];
            if (getHashPrefix(entry, mask) == hashPrefix && com.google.common.base.Objects.equal(key, keys[entryIndex]) && (values == null || com.google.common.base.Objects.equal(value, values[entryIndex]))) {
                int newNext = getNext(entry, mask);
                if (lastEntryIndex == -1) {
                    tableSet(table, tableIndex, newNext);
                } else {
                    entries[lastEntryIndex] = maskCombine(entries[lastEntryIndex], newNext, mask);
                }
                return entryIndex;
            }
            lastEntryIndex = entryIndex;
            next = getNext(entry, mask);
        } while (next != 0);
        return -1;
    }
}
