package com.google.crypto.tink;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class PrimitiveSet<P> {
    private com.google.crypto.tink.PrimitiveSet.Entry<P> primary;
    private final java.lang.Class<P> primitiveClass;
    private final java.util.concurrent.ConcurrentMap<com.google.crypto.tink.PrimitiveSet.Prefix, java.util.List<com.google.crypto.tink.PrimitiveSet.Entry<P>>> primitives = new java.util.concurrent.ConcurrentHashMap();

    public static final class Entry<P> {
        private final byte[] identifier;
        private final int keyId;
        private final com.google.crypto.tink.proto.OutputPrefixType outputPrefixType;
        private final P primitive;
        private final com.google.crypto.tink.proto.KeyStatusType status;

        Entry(P primitive, final byte[] identifier, com.google.crypto.tink.proto.KeyStatusType status, com.google.crypto.tink.proto.OutputPrefixType outputPrefixType, int keyId) {
            this.primitive = primitive;
            this.identifier = java.util.Arrays.copyOf(identifier, identifier.length);
            this.status = status;
            this.outputPrefixType = outputPrefixType;
            this.keyId = keyId;
        }

        public P getPrimitive() {
            return this.primitive;
        }

        public com.google.crypto.tink.proto.KeyStatusType getStatus() {
            return this.status;
        }

        public com.google.crypto.tink.proto.OutputPrefixType getOutputPrefixType() {
            return this.outputPrefixType;
        }

        public final byte[] getIdentifier() {
            byte[] bArr = this.identifier;
            if (bArr == null) {
                return null;
            }
            return java.util.Arrays.copyOf(bArr, bArr.length);
        }

        public int getKeyId() {
            return this.keyId;
        }
    }

    public com.google.crypto.tink.PrimitiveSet.Entry<P> getPrimary() {
        return this.primary;
    }

    public java.util.List<com.google.crypto.tink.PrimitiveSet.Entry<P>> getRawPrimitives() {
        return getPrimitive(com.google.crypto.tink.CryptoFormat.RAW_PREFIX);
    }

    public java.util.List<com.google.crypto.tink.PrimitiveSet.Entry<P>> getPrimitive(final byte[] identifier) {
        java.util.List<com.google.crypto.tink.PrimitiveSet.Entry<P>> found = this.primitives.get(new com.google.crypto.tink.PrimitiveSet.Prefix(identifier));
        return found != null ? found : java.util.Collections.emptyList();
    }

    protected java.util.List<com.google.crypto.tink.PrimitiveSet.Entry<P>> getPrimitive(com.google.crypto.tink.proto.Keyset.Key key) throws java.security.GeneralSecurityException {
        return getPrimitive(com.google.crypto.tink.CryptoFormat.getOutputPrefix(key));
    }

    public java.util.Collection<java.util.List<com.google.crypto.tink.PrimitiveSet.Entry<P>>> getAll() {
        return this.primitives.values();
    }

    private PrimitiveSet(java.lang.Class<P> primitiveClass) {
        this.primitiveClass = primitiveClass;
    }

    public static <P> com.google.crypto.tink.PrimitiveSet<P> newPrimitiveSet(java.lang.Class<P> primitiveClass) {
        return new com.google.crypto.tink.PrimitiveSet<>(primitiveClass);
    }

    public void setPrimary(final com.google.crypto.tink.PrimitiveSet.Entry<P> primary) {
        if (primary == null) {
            throw new java.lang.IllegalArgumentException("the primary entry must be non-null");
        }
        if (primary.getStatus() != com.google.crypto.tink.proto.KeyStatusType.ENABLED) {
            throw new java.lang.IllegalArgumentException("the primary entry has to be ENABLED");
        }
        java.util.List<com.google.crypto.tink.PrimitiveSet.Entry<P>> entries = getPrimitive(primary.getIdentifier());
        if (entries.isEmpty()) {
            throw new java.lang.IllegalArgumentException("the primary entry cannot be set to an entry which is not held by this primitive set");
        }
        this.primary = primary;
    }

    public com.google.crypto.tink.PrimitiveSet.Entry<P> addPrimitive(final P primitive, com.google.crypto.tink.proto.Keyset.Key key) throws java.security.GeneralSecurityException {
        if (key.getStatus() != com.google.crypto.tink.proto.KeyStatusType.ENABLED) {
            throw new java.security.GeneralSecurityException("only ENABLED key is allowed");
        }
        com.google.crypto.tink.PrimitiveSet.Entry<P> entry = new com.google.crypto.tink.PrimitiveSet.Entry<>(primitive, com.google.crypto.tink.CryptoFormat.getOutputPrefix(key), key.getStatus(), key.getOutputPrefixType(), key.getKeyId());
        java.util.List<com.google.crypto.tink.PrimitiveSet.Entry<P>> list = new java.util.ArrayList<>();
        list.add(entry);
        com.google.crypto.tink.PrimitiveSet.Prefix identifier = new com.google.crypto.tink.PrimitiveSet.Prefix(entry.getIdentifier());
        java.util.Collection<? extends com.google.crypto.tink.PrimitiveSet.Entry<P>> existing = (java.util.List) this.primitives.put(identifier, java.util.Collections.unmodifiableList(list));
        if (existing != null) {
            java.util.List<com.google.crypto.tink.PrimitiveSet.Entry<P>> newList = new java.util.ArrayList<>();
            newList.addAll(existing);
            newList.add(entry);
            this.primitives.put(identifier, java.util.Collections.unmodifiableList(newList));
        }
        return entry;
    }

    public java.lang.Class<P> getPrimitiveClass() {
        return this.primitiveClass;
    }

    private static class Prefix implements java.lang.Comparable<com.google.crypto.tink.PrimitiveSet.Prefix> {
        private final byte[] prefix;

        private Prefix(byte[] prefix) {
            this.prefix = java.util.Arrays.copyOf(prefix, prefix.length);
        }

        public int hashCode() {
            return java.util.Arrays.hashCode(this.prefix);
        }

        public boolean equals(java.lang.Object o) {
            if (!(o instanceof com.google.crypto.tink.PrimitiveSet.Prefix)) {
                return false;
            }
            com.google.crypto.tink.PrimitiveSet.Prefix other = (com.google.crypto.tink.PrimitiveSet.Prefix) o;
            return java.util.Arrays.equals(this.prefix, other.prefix);
        }

        @Override // java.lang.Comparable
        public int compareTo(com.google.crypto.tink.PrimitiveSet.Prefix o) {
            byte[] bArr = this.prefix;
            int length = bArr.length;
            byte[] bArr2 = o.prefix;
            if (length != bArr2.length) {
                return bArr.length - bArr2.length;
            }
            int i = 0;
            while (true) {
                byte[] bArr3 = this.prefix;
                if (i < bArr3.length) {
                    byte b = bArr3[i];
                    byte[] bArr4 = o.prefix;
                    if (b == bArr4[i]) {
                        i++;
                    } else {
                        return bArr3[i] - bArr4[i];
                    }
                } else {
                    return 0;
                }
            }
        }

        public java.lang.String toString() {
            return com.google.crypto.tink.subtle.Hex.encode(this.prefix);
        }
    }
}
