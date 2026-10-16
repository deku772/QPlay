package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class RegularImmutableMap<K, V> extends com.google.common.collect.ImmutableMap<K, V> {
    private static final byte ABSENT = -1;
    private static final int BYTE_MASK = 255;
    private static final int BYTE_MAX_SIZE = 128;
    static final com.google.common.collect.ImmutableMap<java.lang.Object, java.lang.Object> EMPTY = new com.google.common.collect.RegularImmutableMap(null, new java.lang.Object[0], 0);
    private static final int SHORT_MASK = 65535;
    private static final int SHORT_MAX_SIZE = 32768;
    private static final long serialVersionUID = 0;
    final transient java.lang.Object[] alternatingKeysAndValues;
    private final transient java.lang.Object hashTable;
    private final transient int size;

    static <K, V> com.google.common.collect.RegularImmutableMap<K, V> create(int n, java.lang.Object[] alternatingKeysAndValues) {
        if (n == 0) {
            return (com.google.common.collect.RegularImmutableMap) EMPTY;
        }
        if (n == 1) {
            com.google.common.collect.CollectPreconditions.checkEntryNotNull(alternatingKeysAndValues[0], alternatingKeysAndValues[1]);
            return new com.google.common.collect.RegularImmutableMap<>(null, alternatingKeysAndValues, 1);
        }
        com.google.common.base.Preconditions.checkPositionIndex(n, alternatingKeysAndValues.length >> 1);
        int tableSize = com.google.common.collect.ImmutableSet.chooseTableSize(n);
        java.lang.Object hashTable = createHashTable(alternatingKeysAndValues, n, tableSize, 0);
        return new com.google.common.collect.RegularImmutableMap<>(hashTable, alternatingKeysAndValues, n);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0039, code lost:
    
        r1[r6] = (byte) r3;
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007b, code lost:
    
        r1[r6] = (short) r3;
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b4, code lost:
    
        r1[r7] = r4;
        r3 = r3 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static java.lang.Object createHashTable(java.lang.Object[] r10, int r11, int r12, int r13) {
        /*
            r0 = 1
            if (r11 != r0) goto Le
            r0 = r10[r13]
            r1 = r13 ^ 1
            r1 = r10[r1]
            com.google.common.collect.CollectPreconditions.checkEntryNotNull(r0, r1)
            r0 = 0
            return r0
        Le:
            int r0 = r12 + (-1)
            r1 = 128(0x80, float:1.794E-43)
            r2 = -1
            if (r12 > r1) goto L51
            byte[] r1 = new byte[r12]
            java.util.Arrays.fill(r1, r2)
            r2 = 0
        L1b:
            if (r2 >= r11) goto L50
            int r3 = r2 * 2
            int r3 = r3 + r13
            r4 = r10[r3]
            r5 = r3 ^ 1
            r5 = r10[r5]
            com.google.common.collect.CollectPreconditions.checkEntryNotNull(r4, r5)
            int r6 = r4.hashCode()
            int r6 = com.google.common.collect.Hashing.smear(r6)
        L31:
            r6 = r6 & r0
            r7 = r1[r6]
            r8 = 255(0xff, float:3.57E-43)
            r7 = r7 & r8
            if (r7 != r8) goto L40
            byte r8 = (byte) r3
            r1[r6] = r8
            int r2 = r2 + 1
            goto L1b
        L40:
            r8 = r10[r7]
            boolean r8 = r8.equals(r4)
            if (r8 != 0) goto L4b
            int r6 = r6 + 1
            goto L31
        L4b:
            java.lang.IllegalArgumentException r8 = duplicateKeyException(r4, r5, r10, r7)
            throw r8
        L50:
            return r1
        L51:
            r1 = 32768(0x8000, float:4.5918E-41)
            if (r12 > r1) goto L93
            short[] r1 = new short[r12]
            java.util.Arrays.fill(r1, r2)
            r2 = 0
        L5c:
            if (r2 >= r11) goto L92
            int r3 = r2 * 2
            int r3 = r3 + r13
            r4 = r10[r3]
            r5 = r3 ^ 1
            r5 = r10[r5]
            com.google.common.collect.CollectPreconditions.checkEntryNotNull(r4, r5)
            int r6 = r4.hashCode()
            int r6 = com.google.common.collect.Hashing.smear(r6)
        L72:
            r6 = r6 & r0
            short r7 = r1[r6]
            r8 = 65535(0xffff, float:9.1834E-41)
            r7 = r7 & r8
            if (r7 != r8) goto L82
            short r8 = (short) r3
            r1[r6] = r8
            int r2 = r2 + 1
            goto L5c
        L82:
            r8 = r10[r7]
            boolean r8 = r8.equals(r4)
            if (r8 != 0) goto L8d
            int r6 = r6 + 1
            goto L72
        L8d:
            java.lang.IllegalArgumentException r8 = duplicateKeyException(r4, r5, r10, r7)
            throw r8
        L92:
            return r1
        L93:
            int[] r1 = new int[r12]
            java.util.Arrays.fill(r1, r2)
            r3 = 0
        L99:
            if (r3 >= r11) goto Lca
            int r4 = r3 * 2
            int r4 = r4 + r13
            r5 = r10[r4]
            r6 = r4 ^ 1
            r6 = r10[r6]
            com.google.common.collect.CollectPreconditions.checkEntryNotNull(r5, r6)
            int r7 = r5.hashCode()
            int r7 = com.google.common.collect.Hashing.smear(r7)
        Laf:
            r7 = r7 & r0
            r8 = r1[r7]
            if (r8 != r2) goto Lba
            r1[r7] = r4
            int r3 = r3 + 1
            goto L99
        Lba:
            r9 = r10[r8]
            boolean r9 = r9.equals(r5)
            if (r9 != 0) goto Lc5
            int r7 = r7 + 1
            goto Laf
        Lc5:
            java.lang.IllegalArgumentException r2 = duplicateKeyException(r5, r6, r10, r8)
            throw r2
        Lca:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.collect.RegularImmutableMap.createHashTable(java.lang.Object[], int, int, int):java.lang.Object");
    }

    private static java.lang.IllegalArgumentException duplicateKeyException(java.lang.Object key, java.lang.Object value, java.lang.Object[] alternatingKeysAndValues, int previousKeyIndex) {
        java.lang.String strValueOf = java.lang.String.valueOf(key);
        java.lang.String strValueOf2 = java.lang.String.valueOf(value);
        java.lang.String strValueOf3 = java.lang.String.valueOf(alternatingKeysAndValues[previousKeyIndex]);
        java.lang.String strValueOf4 = java.lang.String.valueOf(alternatingKeysAndValues[previousKeyIndex ^ 1]);
        return new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 39 + java.lang.String.valueOf(strValueOf2).length() + java.lang.String.valueOf(strValueOf3).length() + java.lang.String.valueOf(strValueOf4).length()).append("Multiple entries with same key: ").append(strValueOf).append("=").append(strValueOf2).append(" and ").append(strValueOf3).append("=").append(strValueOf4).toString());
    }

    private RegularImmutableMap(java.lang.Object hashTable, java.lang.Object[] alternatingKeysAndValues, int size) {
        this.hashTable = hashTable;
        this.alternatingKeysAndValues = alternatingKeysAndValues;
        this.size = size;
    }

    @Override // java.util.Map
    public int size() {
        return this.size;
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public V get(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        return (V) get(this.hashTable, this.alternatingKeysAndValues, this.size, 0, obj);
    }

    static java.lang.Object get(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object hashTableObject, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object[] alternatingKeysAndValues, int size, int keyOffset, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object key) {
        if (key == null) {
            return null;
        }
        if (size == 1) {
            if (!alternatingKeysAndValues[keyOffset].equals(key)) {
                return null;
            }
            return alternatingKeysAndValues[keyOffset ^ 1];
        }
        if (hashTableObject == null) {
            return null;
        }
        if (hashTableObject instanceof byte[]) {
            byte[] hashTable = (byte[]) hashTableObject;
            int mask = hashTable.length - 1;
            int h = com.google.common.collect.Hashing.smear(key.hashCode());
            while (true) {
                int h2 = h & mask;
                int keyIndex = hashTable[h2] & BYTE_MASK;
                if (keyIndex == BYTE_MASK) {
                    return null;
                }
                if (!alternatingKeysAndValues[keyIndex].equals(key)) {
                    h = h2 + 1;
                } else {
                    return alternatingKeysAndValues[keyIndex ^ 1];
                }
            }
        } else if (hashTableObject instanceof short[]) {
            short[] hashTable2 = (short[]) hashTableObject;
            int mask2 = hashTable2.length - 1;
            int h3 = com.google.common.collect.Hashing.smear(key.hashCode());
            while (true) {
                int h4 = h3 & mask2;
                int keyIndex2 = hashTable2[h4] & SHORT_MASK;
                if (keyIndex2 == SHORT_MASK) {
                    return null;
                }
                if (!alternatingKeysAndValues[keyIndex2].equals(key)) {
                    h3 = h4 + 1;
                } else {
                    return alternatingKeysAndValues[keyIndex2 ^ 1];
                }
            }
        } else {
            int[] hashTable3 = (int[]) hashTableObject;
            int mask3 = hashTable3.length - 1;
            int h5 = com.google.common.collect.Hashing.smear(key.hashCode());
            while (true) {
                int h6 = h5 & mask3;
                int keyIndex3 = hashTable3[h6];
                if (keyIndex3 == -1) {
                    return null;
                }
                if (!alternatingKeysAndValues[keyIndex3].equals(key)) {
                    h5 = h6 + 1;
                } else {
                    return alternatingKeysAndValues[keyIndex3 ^ 1];
                }
            }
        }
    }

    @Override // com.google.common.collect.ImmutableMap
    com.google.common.collect.ImmutableSet<java.util.Map.Entry<K, V>> createEntrySet() {
        return new com.google.common.collect.RegularImmutableMap.EntrySet(this, this.alternatingKeysAndValues, 0, this.size);
    }

    static class EntrySet<K, V> extends com.google.common.collect.ImmutableSet<java.util.Map.Entry<K, V>> {
        private final transient java.lang.Object[] alternatingKeysAndValues;
        private final transient int keyOffset;
        private final transient com.google.common.collect.ImmutableMap<K, V> map;
        private final transient int size;

        EntrySet(com.google.common.collect.ImmutableMap<K, V> map, java.lang.Object[] alternatingKeysAndValues, int keyOffset, int size) {
            this.map = map;
            this.alternatingKeysAndValues = alternatingKeysAndValues;
            this.keyOffset = keyOffset;
            this.size = size;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.SortedIterable
        public com.google.common.collect.UnmodifiableIterator<java.util.Map.Entry<K, V>> iterator() {
            return asList().iterator();
        }

        @Override // com.google.common.collect.ImmutableCollection
        int copyIntoArray(java.lang.Object[] dst, int offset) {
            return asList().copyIntoArray(dst, offset);
        }

        @Override // com.google.common.collect.ImmutableSet
        com.google.common.collect.ImmutableList<java.util.Map.Entry<K, V>> createAsList() {
            return new com.google.common.collect.ImmutableList<java.util.Map.Entry<K, V>>() { // from class: com.google.common.collect.RegularImmutableMap.EntrySet.1
                @Override // java.util.List
                public java.util.Map.Entry<K, V> get(int index) {
                    com.google.common.base.Preconditions.checkElementIndex(index, com.google.common.collect.RegularImmutableMap.EntrySet.this.size);
                    return new java.util.AbstractMap.SimpleImmutableEntry(com.google.common.collect.RegularImmutableMap.EntrySet.this.alternatingKeysAndValues[(index * 2) + com.google.common.collect.RegularImmutableMap.EntrySet.this.keyOffset], com.google.common.collect.RegularImmutableMap.EntrySet.this.alternatingKeysAndValues[(index * 2) + (com.google.common.collect.RegularImmutableMap.EntrySet.this.keyOffset ^ 1)]);
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
                public int size() {
                    return com.google.common.collect.RegularImmutableMap.EntrySet.this.size;
                }

                @Override // com.google.common.collect.ImmutableCollection
                public boolean isPartialView() {
                    return true;
                }
            };
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(java.lang.Object object) {
            if (!(object instanceof java.util.Map.Entry)) {
                return false;
            }
            java.util.Map.Entry<?, ?> entry = (java.util.Map.Entry) object;
            java.lang.Object k = entry.getKey();
            java.lang.Object v = entry.getValue();
            return v != null && v.equals(this.map.get(k));
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.size;
        }
    }

    @Override // com.google.common.collect.ImmutableMap
    com.google.common.collect.ImmutableSet<K> createKeySet() {
        com.google.common.collect.ImmutableList<K> keyList = new com.google.common.collect.RegularImmutableMap.KeysOrValuesAsList(this.alternatingKeysAndValues, 0, this.size);
        return new com.google.common.collect.RegularImmutableMap.KeySet(this, keyList);
    }

    static final class KeysOrValuesAsList extends com.google.common.collect.ImmutableList<java.lang.Object> {
        private final transient java.lang.Object[] alternatingKeysAndValues;
        private final transient int offset;
        private final transient int size;

        KeysOrValuesAsList(java.lang.Object[] alternatingKeysAndValues, int offset, int size) {
            this.alternatingKeysAndValues = alternatingKeysAndValues;
            this.offset = offset;
            this.size = size;
        }

        @Override // java.util.List
        public java.lang.Object get(int index) {
            com.google.common.base.Preconditions.checkElementIndex(index, this.size);
            return this.alternatingKeysAndValues[(index * 2) + this.offset];
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.size;
        }
    }

    static final class KeySet<K> extends com.google.common.collect.ImmutableSet<K> {
        private final transient com.google.common.collect.ImmutableList<K> list;
        private final transient com.google.common.collect.ImmutableMap<K, ?> map;

        KeySet(com.google.common.collect.ImmutableMap<K, ?> map, com.google.common.collect.ImmutableList<K> list) {
            this.map = map;
            this.list = list;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.SortedIterable
        public com.google.common.collect.UnmodifiableIterator<K> iterator() {
            return asList().iterator();
        }

        @Override // com.google.common.collect.ImmutableCollection
        int copyIntoArray(java.lang.Object[] dst, int offset) {
            return asList().copyIntoArray(dst, offset);
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public com.google.common.collect.ImmutableList<K> asList() {
            return this.list;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
            return this.map.get(object) != null;
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.map.size();
        }
    }

    @Override // com.google.common.collect.ImmutableMap
    com.google.common.collect.ImmutableCollection<V> createValues() {
        return new com.google.common.collect.RegularImmutableMap.KeysOrValuesAsList(this.alternatingKeysAndValues, 1, this.size);
    }

    @Override // com.google.common.collect.ImmutableMap
    boolean isPartialView() {
        return false;
    }
}
