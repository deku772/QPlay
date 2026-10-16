package com.google.common.hash;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class HashCode {
    private static final char[] hexDigits = "0123456789abcdef".toCharArray();

    public abstract byte[] asBytes();

    public abstract int asInt();

    public abstract long asLong();

    public abstract int bits();

    abstract boolean equalsSameBits(com.google.common.hash.HashCode hashCode);

    public abstract long padToLong();

    abstract void writeBytesToImpl(byte[] bArr, int i, int i2);

    HashCode() {
    }

    public int writeBytesTo(byte[] dest, int offset, int maxLength) {
        int maxLength2 = com.google.common.primitives.Ints.min(maxLength, bits() / 8);
        com.google.common.base.Preconditions.checkPositionIndexes(offset, offset + maxLength2, dest.length);
        writeBytesToImpl(dest, offset, maxLength2);
        return maxLength2;
    }

    byte[] getBytesInternal() {
        return asBytes();
    }

    public static com.google.common.hash.HashCode fromInt(int hash) {
        return new com.google.common.hash.HashCode.IntHashCode(hash);
    }

    private static final class IntHashCode extends com.google.common.hash.HashCode implements java.io.Serializable {
        private static final long serialVersionUID = 0;
        final int hash;

        IntHashCode(int hash) {
            this.hash = hash;
        }

        @Override // com.google.common.hash.HashCode
        public int bits() {
            return 32;
        }

        @Override // com.google.common.hash.HashCode
        public byte[] asBytes() {
            int i = this.hash;
            return new byte[]{(byte) i, (byte) (i >> 8), (byte) (i >> 16), (byte) (i >> 24)};
        }

        @Override // com.google.common.hash.HashCode
        public int asInt() {
            return this.hash;
        }

        @Override // com.google.common.hash.HashCode
        public long asLong() {
            throw new java.lang.IllegalStateException("this HashCode only has 32 bits; cannot create a long");
        }

        @Override // com.google.common.hash.HashCode
        public long padToLong() {
            return com.google.common.primitives.UnsignedInts.toLong(this.hash);
        }

        @Override // com.google.common.hash.HashCode
        void writeBytesToImpl(byte[] dest, int offset, int maxLength) {
            for (int i = 0; i < maxLength; i++) {
                dest[offset + i] = (byte) (this.hash >> (i * 8));
            }
        }

        @Override // com.google.common.hash.HashCode
        boolean equalsSameBits(com.google.common.hash.HashCode that) {
            return this.hash == that.asInt();
        }
    }

    public static com.google.common.hash.HashCode fromLong(long hash) {
        return new com.google.common.hash.HashCode.LongHashCode(hash);
    }

    private static final class LongHashCode extends com.google.common.hash.HashCode implements java.io.Serializable {
        private static final long serialVersionUID = 0;
        final long hash;

        LongHashCode(long hash) {
            this.hash = hash;
        }

        @Override // com.google.common.hash.HashCode
        public int bits() {
            return 64;
        }

        @Override // com.google.common.hash.HashCode
        public byte[] asBytes() {
            return new byte[]{(byte) this.hash, (byte) (r2 >> 8), (byte) (r2 >> 16), (byte) (r2 >> 24), (byte) (r2 >> 32), (byte) (r2 >> 40), (byte) (r2 >> 48), (byte) (r2 >> 56)};
        }

        @Override // com.google.common.hash.HashCode
        public int asInt() {
            return (int) this.hash;
        }

        @Override // com.google.common.hash.HashCode
        public long asLong() {
            return this.hash;
        }

        @Override // com.google.common.hash.HashCode
        public long padToLong() {
            return this.hash;
        }

        @Override // com.google.common.hash.HashCode
        void writeBytesToImpl(byte[] dest, int offset, int maxLength) {
            for (int i = 0; i < maxLength; i++) {
                dest[offset + i] = (byte) (this.hash >> (i * 8));
            }
        }

        @Override // com.google.common.hash.HashCode
        boolean equalsSameBits(com.google.common.hash.HashCode that) {
            return this.hash == that.asLong();
        }
    }

    public static com.google.common.hash.HashCode fromBytes(byte[] bytes) {
        com.google.common.base.Preconditions.checkArgument(bytes.length >= 1, "A HashCode must contain at least 1 byte.");
        return fromBytesNoCopy((byte[]) bytes.clone());
    }

    static com.google.common.hash.HashCode fromBytesNoCopy(byte[] bytes) {
        return new com.google.common.hash.HashCode.BytesHashCode(bytes);
    }

    private static final class BytesHashCode extends com.google.common.hash.HashCode implements java.io.Serializable {
        private static final long serialVersionUID = 0;
        final byte[] bytes;

        BytesHashCode(byte[] bytes) {
            this.bytes = (byte[]) com.google.common.base.Preconditions.checkNotNull(bytes);
        }

        @Override // com.google.common.hash.HashCode
        public int bits() {
            return this.bytes.length * 8;
        }

        @Override // com.google.common.hash.HashCode
        public byte[] asBytes() {
            return (byte[]) this.bytes.clone();
        }

        @Override // com.google.common.hash.HashCode
        public int asInt() {
            byte[] bArr = this.bytes;
            com.google.common.base.Preconditions.checkState(bArr.length >= 4, "HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", bArr.length);
            byte[] bArr2 = this.bytes;
            return ((bArr2[3] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 24) | (bArr2[0] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) | ((bArr2[1] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 8) | ((bArr2[2] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << 16);
        }

        @Override // com.google.common.hash.HashCode
        public long asLong() {
            byte[] bArr = this.bytes;
            com.google.common.base.Preconditions.checkState(bArr.length >= 8, "HashCode#asLong() requires >= 8 bytes (it only has %s bytes).", bArr.length);
            return padToLong();
        }

        @Override // com.google.common.hash.HashCode
        public long padToLong() {
            long retVal = this.bytes[0] & com.google.common.primitives.UnsignedBytes.MAX_VALUE;
            for (int i = 1; i < java.lang.Math.min(this.bytes.length, 8); i++) {
                retVal |= (this.bytes[i] & 255) << (i * 8);
            }
            return retVal;
        }

        @Override // com.google.common.hash.HashCode
        void writeBytesToImpl(byte[] dest, int offset, int maxLength) {
            java.lang.System.arraycopy(this.bytes, 0, dest, offset, maxLength);
        }

        @Override // com.google.common.hash.HashCode
        byte[] getBytesInternal() {
            return this.bytes;
        }

        @Override // com.google.common.hash.HashCode
        boolean equalsSameBits(com.google.common.hash.HashCode that) {
            if (this.bytes.length != that.getBytesInternal().length) {
                return false;
            }
            boolean areEqual = true;
            int i = 0;
            while (true) {
                byte[] bArr = this.bytes;
                if (i < bArr.length) {
                    areEqual &= bArr[i] == that.getBytesInternal()[i];
                    i++;
                } else {
                    return areEqual;
                }
            }
        }
    }

    public static com.google.common.hash.HashCode fromString(java.lang.String string) {
        com.google.common.base.Preconditions.checkArgument(string.length() >= 2, "input string (%s) must have at least 2 characters", string);
        com.google.common.base.Preconditions.checkArgument(string.length() % 2 == 0, "input string (%s) must have an even number of characters", string);
        byte[] bytes = new byte[string.length() / 2];
        for (int i = 0; i < string.length(); i += 2) {
            int ch1 = decode(string.charAt(i)) << 4;
            int ch2 = decode(string.charAt(i + 1));
            bytes[i / 2] = (byte) (ch1 + ch2);
        }
        return fromBytesNoCopy(bytes);
    }

    private static int decode(char ch) {
        if (ch >= '0' && ch <= '9') {
            return ch - '0';
        }
        if (ch >= 'a' && ch <= 'f') {
            return (ch - 'a') + 10;
        }
        throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(32).append("Illegal hexadecimal character: ").append(ch).toString());
    }

    public final boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
        if (!(object instanceof com.google.common.hash.HashCode)) {
            return false;
        }
        com.google.common.hash.HashCode that = (com.google.common.hash.HashCode) object;
        return bits() == that.bits() && equalsSameBits(that);
    }

    public final int hashCode() {
        if (bits() >= 32) {
            return asInt();
        }
        byte[] bytes = getBytesInternal();
        int val = bytes[0] & com.google.common.primitives.UnsignedBytes.MAX_VALUE;
        for (int i = 1; i < bytes.length; i++) {
            val |= (bytes[i] & com.google.common.primitives.UnsignedBytes.MAX_VALUE) << (i * 8);
        }
        return val;
    }

    public final java.lang.String toString() {
        byte[] bytes = getBytesInternal();
        java.lang.StringBuilder sb = new java.lang.StringBuilder(bytes.length * 2);
        for (byte b : bytes) {
            char[] cArr = hexDigits;
            sb.append(cArr[(b >> 4) & 15]).append(cArr[b & com.google.common.base.Ascii.SI]);
        }
        return sb.toString();
    }
}
