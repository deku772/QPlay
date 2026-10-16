package com.google.common.io;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class BaseEncoding {
    private static final com.google.common.io.BaseEncoding BASE64 = new com.google.common.io.BaseEncoding.Base64Encoding("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');
    private static final com.google.common.io.BaseEncoding BASE64_URL = new com.google.common.io.BaseEncoding.Base64Encoding("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');
    private static final com.google.common.io.BaseEncoding BASE32 = new com.google.common.io.BaseEncoding.StandardBaseEncoding("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');
    private static final com.google.common.io.BaseEncoding BASE32_HEX = new com.google.common.io.BaseEncoding.StandardBaseEncoding("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');
    private static final com.google.common.io.BaseEncoding BASE16 = new com.google.common.io.BaseEncoding.Base16Encoding("base16()", "0123456789ABCDEF");

    public abstract boolean canDecode(java.lang.CharSequence charSequence);

    abstract int decodeTo(byte[] bArr, java.lang.CharSequence charSequence) throws com.google.common.io.BaseEncoding.DecodingException;

    public abstract java.io.InputStream decodingStream(java.io.Reader reader);

    abstract void encodeTo(java.lang.Appendable appendable, byte[] bArr, int i, int i2) throws java.io.IOException;

    public abstract java.io.OutputStream encodingStream(java.io.Writer writer);

    public abstract com.google.common.io.BaseEncoding lowerCase();

    abstract int maxDecodedSize(int i);

    abstract int maxEncodedSize(int i);

    public abstract com.google.common.io.BaseEncoding omitPadding();

    public abstract com.google.common.io.BaseEncoding upperCase();

    public abstract com.google.common.io.BaseEncoding withPadChar(char c);

    public abstract com.google.common.io.BaseEncoding withSeparator(java.lang.String str, int i);

    BaseEncoding() {
    }

    public static final class DecodingException extends java.io.IOException {
        DecodingException(java.lang.String message) {
            super(message);
        }

        DecodingException(java.lang.Throwable cause) {
            super(cause);
        }
    }

    public java.lang.String encode(byte[] bytes) {
        return encode(bytes, 0, bytes.length);
    }

    public final java.lang.String encode(byte[] bytes, int off, int len) {
        com.google.common.base.Preconditions.checkPositionIndexes(off, off + len, bytes.length);
        java.lang.StringBuilder result = new java.lang.StringBuilder(maxEncodedSize(len));
        try {
            encodeTo(result, bytes, off, len);
            return result.toString();
        } catch (java.io.IOException impossible) {
            throw new java.lang.AssertionError(impossible);
        }
    }

    public final com.google.common.io.ByteSink encodingSink(final com.google.common.io.CharSink encodedSink) {
        com.google.common.base.Preconditions.checkNotNull(encodedSink);
        return new com.google.common.io.ByteSink() { // from class: com.google.common.io.BaseEncoding.1
            @Override // com.google.common.io.ByteSink
            public java.io.OutputStream openStream() throws java.io.IOException {
                return com.google.common.io.BaseEncoding.this.encodingStream(encodedSink.openStream());
            }
        };
    }

    private static byte[] extract(byte[] result, int length) {
        if (length == result.length) {
            return result;
        }
        byte[] trunc = new byte[length];
        java.lang.System.arraycopy(result, 0, trunc, 0, length);
        return trunc;
    }

    public final byte[] decode(java.lang.CharSequence chars) {
        try {
            return decodeChecked(chars);
        } catch (com.google.common.io.BaseEncoding.DecodingException badInput) {
            throw new java.lang.IllegalArgumentException(badInput);
        }
    }

    final byte[] decodeChecked(java.lang.CharSequence chars) throws com.google.common.io.BaseEncoding.DecodingException {
        java.lang.CharSequence chars2 = trimTrailingPadding(chars);
        byte[] tmp = new byte[maxDecodedSize(chars2.length())];
        int len = decodeTo(tmp, chars2);
        return extract(tmp, len);
    }

    public final com.google.common.io.ByteSource decodingSource(final com.google.common.io.CharSource encodedSource) {
        com.google.common.base.Preconditions.checkNotNull(encodedSource);
        return new com.google.common.io.ByteSource() { // from class: com.google.common.io.BaseEncoding.2
            @Override // com.google.common.io.ByteSource
            public java.io.InputStream openStream() throws java.io.IOException {
                return com.google.common.io.BaseEncoding.this.decodingStream(encodedSource.openStream());
            }
        };
    }

    java.lang.CharSequence trimTrailingPadding(java.lang.CharSequence chars) {
        return (java.lang.CharSequence) com.google.common.base.Preconditions.checkNotNull(chars);
    }

    public static com.google.common.io.BaseEncoding base64() {
        return BASE64;
    }

    public static com.google.common.io.BaseEncoding base64Url() {
        return BASE64_URL;
    }

    public static com.google.common.io.BaseEncoding base32() {
        return BASE32;
    }

    public static com.google.common.io.BaseEncoding base32Hex() {
        return BASE32_HEX;
    }

    public static com.google.common.io.BaseEncoding base16() {
        return BASE16;
    }

    private static final class Alphabet {
        final int bitsPerChar;
        final int bytesPerChunk;
        private final char[] chars;
        final int charsPerChunk;
        private final byte[] decodabet;
        final int mask;
        private final java.lang.String name;
        private final boolean[] validPadding;

        Alphabet(java.lang.String name, char[] chars) {
            this.name = (java.lang.String) com.google.common.base.Preconditions.checkNotNull(name);
            this.chars = (char[]) com.google.common.base.Preconditions.checkNotNull(chars);
            try {
                int iLog2 = com.google.common.math.IntMath.log2(chars.length, java.math.RoundingMode.UNNECESSARY);
                this.bitsPerChar = iLog2;
                int gcd = java.lang.Math.min(8, java.lang.Integer.lowestOneBit(iLog2));
                try {
                    this.charsPerChunk = 8 / gcd;
                    this.bytesPerChunk = iLog2 / gcd;
                    this.mask = chars.length - 1;
                    byte[] decodabet = new byte[com.ucar.protocol.UCarWorkMode.WORK_MODE_MULTI_DEVICE_CONNECT];
                    java.util.Arrays.fill(decodabet, (byte) -1);
                    for (int i = 0; i < chars.length; i++) {
                        char c = chars[i];
                        boolean z = false;
                        com.google.common.base.Preconditions.checkArgument(c < decodabet.length, "Non-ASCII character: %s", c);
                        if (decodabet[c] == -1) {
                            z = true;
                        }
                        com.google.common.base.Preconditions.checkArgument(z, "Duplicate character: %s", c);
                        decodabet[c] = (byte) i;
                    }
                    this.decodabet = decodabet;
                    boolean[] validPadding = new boolean[this.charsPerChunk];
                    for (int i2 = 0; i2 < this.bytesPerChunk; i2++) {
                        validPadding[com.google.common.math.IntMath.divide(i2 * 8, this.bitsPerChar, java.math.RoundingMode.CEILING)] = true;
                    }
                    this.validPadding = validPadding;
                } catch (java.lang.ArithmeticException e) {
                    java.lang.String strValueOf = java.lang.String.valueOf(new java.lang.String(chars));
                    throw new java.lang.IllegalArgumentException(strValueOf.length() != 0 ? "Illegal alphabet ".concat(strValueOf) : new java.lang.String("Illegal alphabet "), e);
                }
            } catch (java.lang.ArithmeticException e2) {
                throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(35).append("Illegal alphabet length ").append(chars.length).toString(), e2);
            }
        }

        char encode(int bits) {
            return this.chars[bits];
        }

        boolean isValidPaddingStartPosition(int index) {
            return this.validPadding[index % this.charsPerChunk];
        }

        boolean canDecode(char ch) {
            return ch <= 127 && this.decodabet[ch] != -1;
        }

        int decode(char ch) throws com.google.common.io.BaseEncoding.DecodingException {
            if (ch > 127) {
                java.lang.String strValueOf = java.lang.String.valueOf(java.lang.Integer.toHexString(ch));
                throw new com.google.common.io.BaseEncoding.DecodingException(strValueOf.length() != 0 ? "Unrecognized character: 0x".concat(strValueOf) : new java.lang.String("Unrecognized character: 0x"));
            }
            int result = this.decodabet[ch];
            if (result == -1) {
                if (ch <= ' ' || ch == 127) {
                    java.lang.String strValueOf2 = java.lang.String.valueOf(java.lang.Integer.toHexString(ch));
                    throw new com.google.common.io.BaseEncoding.DecodingException(strValueOf2.length() != 0 ? "Unrecognized character: 0x".concat(strValueOf2) : new java.lang.String("Unrecognized character: 0x"));
                }
                throw new com.google.common.io.BaseEncoding.DecodingException(new java.lang.StringBuilder(25).append("Unrecognized character: ").append(ch).toString());
            }
            return result;
        }

        private boolean hasLowerCase() {
            for (char c : this.chars) {
                if (com.google.common.base.Ascii.isLowerCase(c)) {
                    return true;
                }
            }
            return false;
        }

        private boolean hasUpperCase() {
            for (char c : this.chars) {
                if (com.google.common.base.Ascii.isUpperCase(c)) {
                    return true;
                }
            }
            return false;
        }

        com.google.common.io.BaseEncoding.Alphabet upperCase() {
            if (!hasLowerCase()) {
                return this;
            }
            com.google.common.base.Preconditions.checkState(!hasUpperCase(), "Cannot call upperCase() on a mixed-case alphabet");
            char[] upperCased = new char[this.chars.length];
            int i = 0;
            while (true) {
                char[] cArr = this.chars;
                if (i < cArr.length) {
                    upperCased[i] = com.google.common.base.Ascii.toUpperCase(cArr[i]);
                    i++;
                } else {
                    return new com.google.common.io.BaseEncoding.Alphabet(java.lang.String.valueOf(this.name).concat(".upperCase()"), upperCased);
                }
            }
        }

        com.google.common.io.BaseEncoding.Alphabet lowerCase() {
            if (!hasUpperCase()) {
                return this;
            }
            com.google.common.base.Preconditions.checkState(!hasLowerCase(), "Cannot call lowerCase() on a mixed-case alphabet");
            char[] lowerCased = new char[this.chars.length];
            int i = 0;
            while (true) {
                char[] cArr = this.chars;
                if (i < cArr.length) {
                    lowerCased[i] = com.google.common.base.Ascii.toLowerCase(cArr[i]);
                    i++;
                } else {
                    return new com.google.common.io.BaseEncoding.Alphabet(java.lang.String.valueOf(this.name).concat(".lowerCase()"), lowerCased);
                }
            }
        }

        public boolean matches(char c) {
            byte[] bArr = this.decodabet;
            return c < bArr.length && bArr[c] != -1;
        }

        public java.lang.String toString() {
            return this.name;
        }

        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object other) {
            if (other instanceof com.google.common.io.BaseEncoding.Alphabet) {
                com.google.common.io.BaseEncoding.Alphabet that = (com.google.common.io.BaseEncoding.Alphabet) other;
                return java.util.Arrays.equals(this.chars, that.chars);
            }
            return false;
        }

        public int hashCode() {
            return java.util.Arrays.hashCode(this.chars);
        }
    }

    static class StandardBaseEncoding extends com.google.common.io.BaseEncoding {
        final com.google.common.io.BaseEncoding.Alphabet alphabet;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        @com.google.errorprone.annotations.concurrent.LazyInit
        private transient com.google.common.io.BaseEncoding lowerCase;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        final java.lang.Character paddingChar;

        @org.checkerframework.checker.nullness.compatqual.NullableDecl
        @com.google.errorprone.annotations.concurrent.LazyInit
        private transient com.google.common.io.BaseEncoding upperCase;

        StandardBaseEncoding(java.lang.String name, java.lang.String alphabetChars, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Character paddingChar) {
            this(new com.google.common.io.BaseEncoding.Alphabet(name, alphabetChars.toCharArray()), paddingChar);
        }

        StandardBaseEncoding(com.google.common.io.BaseEncoding.Alphabet alphabet, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Character paddingChar) {
            this.alphabet = (com.google.common.io.BaseEncoding.Alphabet) com.google.common.base.Preconditions.checkNotNull(alphabet);
            com.google.common.base.Preconditions.checkArgument(paddingChar == null || !alphabet.matches(paddingChar.charValue()), "Padding character %s was already in alphabet", paddingChar);
            this.paddingChar = paddingChar;
        }

        @Override // com.google.common.io.BaseEncoding
        int maxEncodedSize(int bytes) {
            return this.alphabet.charsPerChunk * com.google.common.math.IntMath.divide(bytes, this.alphabet.bytesPerChunk, java.math.RoundingMode.CEILING);
        }

        @Override // com.google.common.io.BaseEncoding
        public java.io.OutputStream encodingStream(final java.io.Writer out) {
            com.google.common.base.Preconditions.checkNotNull(out);
            return new java.io.OutputStream() { // from class: com.google.common.io.BaseEncoding.StandardBaseEncoding.1
                int bitBuffer = 0;
                int bitBufferLength = 0;
                int writtenChars = 0;

                @Override // java.io.OutputStream
                public void write(int b) throws java.io.IOException {
                    int i = this.bitBuffer << 8;
                    this.bitBuffer = i;
                    this.bitBuffer = i | (b & 255);
                    this.bitBufferLength += 8;
                    while (this.bitBufferLength >= com.google.common.io.BaseEncoding.StandardBaseEncoding.this.alphabet.bitsPerChar) {
                        int charIndex = (this.bitBuffer >> (this.bitBufferLength - com.google.common.io.BaseEncoding.StandardBaseEncoding.this.alphabet.bitsPerChar)) & com.google.common.io.BaseEncoding.StandardBaseEncoding.this.alphabet.mask;
                        out.write(com.google.common.io.BaseEncoding.StandardBaseEncoding.this.alphabet.encode(charIndex));
                        this.writtenChars++;
                        this.bitBufferLength -= com.google.common.io.BaseEncoding.StandardBaseEncoding.this.alphabet.bitsPerChar;
                    }
                }

                @Override // java.io.OutputStream, java.io.Flushable
                public void flush() throws java.io.IOException {
                    out.flush();
                }

                @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws java.io.IOException {
                    if (this.bitBufferLength > 0) {
                        int charIndex = (this.bitBuffer << (com.google.common.io.BaseEncoding.StandardBaseEncoding.this.alphabet.bitsPerChar - this.bitBufferLength)) & com.google.common.io.BaseEncoding.StandardBaseEncoding.this.alphabet.mask;
                        out.write(com.google.common.io.BaseEncoding.StandardBaseEncoding.this.alphabet.encode(charIndex));
                        this.writtenChars++;
                        if (com.google.common.io.BaseEncoding.StandardBaseEncoding.this.paddingChar != null) {
                            while (this.writtenChars % com.google.common.io.BaseEncoding.StandardBaseEncoding.this.alphabet.charsPerChunk != 0) {
                                out.write(com.google.common.io.BaseEncoding.StandardBaseEncoding.this.paddingChar.charValue());
                                this.writtenChars++;
                            }
                        }
                    }
                    out.close();
                }
            };
        }

        @Override // com.google.common.io.BaseEncoding
        void encodeTo(java.lang.Appendable target, byte[] bytes, int off, int len) throws java.io.IOException {
            com.google.common.base.Preconditions.checkNotNull(target);
            com.google.common.base.Preconditions.checkPositionIndexes(off, off + len, bytes.length);
            int i = 0;
            while (i < len) {
                encodeChunkTo(target, bytes, off + i, java.lang.Math.min(this.alphabet.bytesPerChunk, len - i));
                i += this.alphabet.bytesPerChunk;
            }
        }

        void encodeChunkTo(java.lang.Appendable target, byte[] bytes, int off, int len) throws java.io.IOException {
            com.google.common.base.Preconditions.checkNotNull(target);
            com.google.common.base.Preconditions.checkPositionIndexes(off, off + len, bytes.length);
            com.google.common.base.Preconditions.checkArgument(len <= this.alphabet.bytesPerChunk);
            long bitBuffer = 0;
            for (int i = 0; i < len; i++) {
                bitBuffer = (bitBuffer | (bytes[off + i] & com.google.common.primitives.UnsignedBytes.MAX_VALUE)) << 8;
            }
            int i2 = len + 1;
            int bitOffset = (i2 * 8) - this.alphabet.bitsPerChar;
            int bitsProcessed = 0;
            while (bitsProcessed < len * 8) {
                int charIndex = ((int) (bitBuffer >>> (bitOffset - bitsProcessed))) & this.alphabet.mask;
                target.append(this.alphabet.encode(charIndex));
                bitsProcessed += this.alphabet.bitsPerChar;
            }
            if (this.paddingChar != null) {
                while (bitsProcessed < this.alphabet.bytesPerChunk * 8) {
                    target.append(this.paddingChar.charValue());
                    bitsProcessed += this.alphabet.bitsPerChar;
                }
            }
        }

        @Override // com.google.common.io.BaseEncoding
        int maxDecodedSize(int chars) {
            return (int) (((this.alphabet.bitsPerChar * chars) + 7) / 8);
        }

        @Override // com.google.common.io.BaseEncoding
        java.lang.CharSequence trimTrailingPadding(java.lang.CharSequence chars) {
            com.google.common.base.Preconditions.checkNotNull(chars);
            java.lang.Character ch = this.paddingChar;
            if (ch == null) {
                return chars;
            }
            char padChar = ch.charValue();
            int l = chars.length() - 1;
            while (l >= 0 && chars.charAt(l) == padChar) {
                l--;
            }
            return chars.subSequence(0, l + 1);
        }

        @Override // com.google.common.io.BaseEncoding
        public boolean canDecode(java.lang.CharSequence chars) {
            com.google.common.base.Preconditions.checkNotNull(chars);
            java.lang.CharSequence chars2 = trimTrailingPadding(chars);
            if (!this.alphabet.isValidPaddingStartPosition(chars2.length())) {
                return false;
            }
            for (int i = 0; i < chars2.length(); i++) {
                if (!this.alphabet.canDecode(chars2.charAt(i))) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.io.BaseEncoding
        int decodeTo(byte[] target, java.lang.CharSequence chars) throws com.google.common.io.BaseEncoding.DecodingException {
            com.google.common.base.Preconditions.checkNotNull(target);
            java.lang.CharSequence chars2 = trimTrailingPadding(chars);
            if (!this.alphabet.isValidPaddingStartPosition(chars2.length())) {
                throw new com.google.common.io.BaseEncoding.DecodingException(new java.lang.StringBuilder(32).append("Invalid input length ").append(chars2.length()).toString());
            }
            int bytesWritten = 0;
            int charIdx = 0;
            while (charIdx < chars2.length()) {
                long chunk = 0;
                int charsProcessed = 0;
                for (int i = 0; i < this.alphabet.charsPerChunk; i++) {
                    chunk <<= this.alphabet.bitsPerChar;
                    if (charIdx + i < chars2.length()) {
                        chunk |= this.alphabet.decode(chars2.charAt(charsProcessed + charIdx));
                        charsProcessed++;
                    }
                }
                int minOffset = (this.alphabet.bytesPerChunk * 8) - (this.alphabet.bitsPerChar * charsProcessed);
                int offset = (this.alphabet.bytesPerChunk - 1) * 8;
                while (offset >= minOffset) {
                    target[bytesWritten] = (byte) ((chunk >>> offset) & 255);
                    offset -= 8;
                    bytesWritten++;
                }
                charIdx += this.alphabet.charsPerChunk;
            }
            return bytesWritten;
        }

        @Override // com.google.common.io.BaseEncoding
        public java.io.InputStream decodingStream(final java.io.Reader reader) {
            com.google.common.base.Preconditions.checkNotNull(reader);
            return new java.io.InputStream() { // from class: com.google.common.io.BaseEncoding.StandardBaseEncoding.2
                int bitBuffer = 0;
                int bitBufferLength = 0;
                int readChars = 0;
                boolean hitPadding = false;

                /* JADX WARN: Code restructure failed: missing block: B:24:0x0081, code lost:
                
                    throw new com.google.common.io.BaseEncoding.DecodingException(new java.lang.StringBuilder(41).append("Padding cannot start at index ").append(r6.readChars).toString());
                 */
                @Override // java.io.InputStream
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public int read() throws java.io.IOException {
                    /*
                        Method dump skipped, instructions count: 225
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.google.common.io.BaseEncoding.StandardBaseEncoding.AnonymousClass2.read():int");
                }

                @Override // java.io.InputStream
                public int read(byte[] buf, int off, int len) throws java.io.IOException {
                    com.google.common.base.Preconditions.checkPositionIndexes(off, off + len, buf.length);
                    int i = off;
                    while (i < off + len) {
                        int b = read();
                        if (b == -1) {
                            int read = i - off;
                            if (read == 0) {
                                return -1;
                            }
                            return read;
                        }
                        buf[i] = (byte) b;
                        i++;
                    }
                    return i - off;
                }

                @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws java.io.IOException {
                    reader.close();
                }
            };
        }

        @Override // com.google.common.io.BaseEncoding
        public com.google.common.io.BaseEncoding omitPadding() {
            return this.paddingChar == null ? this : newInstance(this.alphabet, null);
        }

        @Override // com.google.common.io.BaseEncoding
        public com.google.common.io.BaseEncoding withPadChar(char padChar) {
            java.lang.Character ch;
            if (8 % this.alphabet.bitsPerChar == 0 || ((ch = this.paddingChar) != null && ch.charValue() == padChar)) {
                return this;
            }
            return newInstance(this.alphabet, java.lang.Character.valueOf(padChar));
        }

        @Override // com.google.common.io.BaseEncoding
        public com.google.common.io.BaseEncoding withSeparator(java.lang.String separator, int afterEveryChars) {
            int i = 0;
            while (true) {
                if (i >= separator.length()) {
                    break;
                }
                com.google.common.base.Preconditions.checkArgument(!this.alphabet.matches(separator.charAt(i)), "Separator (%s) cannot contain alphabet characters", separator);
                i++;
            }
            java.lang.Character ch = this.paddingChar;
            if (ch != null) {
                com.google.common.base.Preconditions.checkArgument(separator.indexOf(ch.charValue()) < 0, "Separator (%s) cannot contain padding character", separator);
            }
            return new com.google.common.io.BaseEncoding.SeparatedBaseEncoding(this, separator, afterEveryChars);
        }

        @Override // com.google.common.io.BaseEncoding
        public com.google.common.io.BaseEncoding upperCase() {
            com.google.common.io.BaseEncoding result = this.upperCase;
            if (result == null) {
                com.google.common.io.BaseEncoding.Alphabet upper = this.alphabet.upperCase();
                com.google.common.io.BaseEncoding result2 = upper == this.alphabet ? this : newInstance(upper, this.paddingChar);
                this.upperCase = result2;
                return result2;
            }
            return result;
        }

        @Override // com.google.common.io.BaseEncoding
        public com.google.common.io.BaseEncoding lowerCase() {
            com.google.common.io.BaseEncoding result = this.lowerCase;
            if (result == null) {
                com.google.common.io.BaseEncoding.Alphabet lower = this.alphabet.lowerCase();
                com.google.common.io.BaseEncoding result2 = lower == this.alphabet ? this : newInstance(lower, this.paddingChar);
                this.lowerCase = result2;
                return result2;
            }
            return result;
        }

        com.google.common.io.BaseEncoding newInstance(com.google.common.io.BaseEncoding.Alphabet alphabet, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Character paddingChar) {
            return new com.google.common.io.BaseEncoding.StandardBaseEncoding(alphabet, paddingChar);
        }

        public java.lang.String toString() {
            java.lang.StringBuilder builder = new java.lang.StringBuilder("BaseEncoding.");
            builder.append(this.alphabet.toString());
            if (8 % this.alphabet.bitsPerChar != 0) {
                if (this.paddingChar == null) {
                    builder.append(".omitPadding()");
                } else {
                    builder.append(".withPadChar('").append(this.paddingChar).append("')");
                }
            }
            return builder.toString();
        }

        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object other) {
            if (!(other instanceof com.google.common.io.BaseEncoding.StandardBaseEncoding)) {
                return false;
            }
            com.google.common.io.BaseEncoding.StandardBaseEncoding that = (com.google.common.io.BaseEncoding.StandardBaseEncoding) other;
            return this.alphabet.equals(that.alphabet) && com.google.common.base.Objects.equal(this.paddingChar, that.paddingChar);
        }

        public int hashCode() {
            return this.alphabet.hashCode() ^ com.google.common.base.Objects.hashCode(this.paddingChar);
        }
    }

    static final class Base16Encoding extends com.google.common.io.BaseEncoding.StandardBaseEncoding {
        final char[] encoding;

        Base16Encoding(java.lang.String name, java.lang.String alphabetChars) {
            this(new com.google.common.io.BaseEncoding.Alphabet(name, alphabetChars.toCharArray()));
        }

        private Base16Encoding(com.google.common.io.BaseEncoding.Alphabet alphabet) {
            super(alphabet, null);
            this.encoding = new char[512];
            com.google.common.base.Preconditions.checkArgument(alphabet.chars.length == 16);
            for (int i = 0; i < 256; i++) {
                this.encoding[i] = alphabet.encode(i >>> 4);
                this.encoding[i | 256] = alphabet.encode(i & 15);
            }
        }

        @Override // com.google.common.io.BaseEncoding.StandardBaseEncoding, com.google.common.io.BaseEncoding
        void encodeTo(java.lang.Appendable target, byte[] bytes, int off, int len) throws java.io.IOException {
            com.google.common.base.Preconditions.checkNotNull(target);
            com.google.common.base.Preconditions.checkPositionIndexes(off, off + len, bytes.length);
            for (int i = 0; i < len; i++) {
                int b = bytes[off + i] & 255;
                target.append(this.encoding[b]);
                target.append(this.encoding[b | 256]);
            }
        }

        @Override // com.google.common.io.BaseEncoding.StandardBaseEncoding, com.google.common.io.BaseEncoding
        int decodeTo(byte[] target, java.lang.CharSequence chars) throws com.google.common.io.BaseEncoding.DecodingException {
            com.google.common.base.Preconditions.checkNotNull(target);
            if (chars.length() % 2 == 1) {
                throw new com.google.common.io.BaseEncoding.DecodingException(new java.lang.StringBuilder(32).append("Invalid input length ").append(chars.length()).toString());
            }
            int bytesWritten = 0;
            int i = 0;
            while (i < chars.length()) {
                int decoded = (this.alphabet.decode(chars.charAt(i)) << 4) | this.alphabet.decode(chars.charAt(i + 1));
                target[bytesWritten] = (byte) decoded;
                i += 2;
                bytesWritten++;
            }
            return bytesWritten;
        }

        @Override // com.google.common.io.BaseEncoding.StandardBaseEncoding
        com.google.common.io.BaseEncoding newInstance(com.google.common.io.BaseEncoding.Alphabet alphabet, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Character paddingChar) {
            return new com.google.common.io.BaseEncoding.Base16Encoding(alphabet);
        }
    }

    static final class Base64Encoding extends com.google.common.io.BaseEncoding.StandardBaseEncoding {
        Base64Encoding(java.lang.String name, java.lang.String alphabetChars, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Character paddingChar) {
            this(new com.google.common.io.BaseEncoding.Alphabet(name, alphabetChars.toCharArray()), paddingChar);
        }

        private Base64Encoding(com.google.common.io.BaseEncoding.Alphabet alphabet, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Character paddingChar) {
            super(alphabet, paddingChar);
            com.google.common.base.Preconditions.checkArgument(alphabet.chars.length == 64);
        }

        @Override // com.google.common.io.BaseEncoding.StandardBaseEncoding, com.google.common.io.BaseEncoding
        void encodeTo(java.lang.Appendable target, byte[] bytes, int off, int len) throws java.io.IOException {
            com.google.common.base.Preconditions.checkNotNull(target);
            com.google.common.base.Preconditions.checkPositionIndexes(off, off + len, bytes.length);
            int i = off;
            int remaining = len;
            while (remaining >= 3) {
                int i2 = i + 1;
                int i3 = i2 + 1;
                int chunk = ((bytes[i] & 255) << 16) | ((bytes[i2] & 255) << 8) | (bytes[i3] & 255);
                target.append(this.alphabet.encode(chunk >>> 18));
                target.append(this.alphabet.encode((chunk >>> 12) & 63));
                target.append(this.alphabet.encode((chunk >>> 6) & 63));
                target.append(this.alphabet.encode(chunk & 63));
                remaining -= 3;
                i = i3 + 1;
            }
            int remaining2 = off + len;
            if (i < remaining2) {
                encodeChunkTo(target, bytes, i, (off + len) - i);
            }
        }

        @Override // com.google.common.io.BaseEncoding.StandardBaseEncoding, com.google.common.io.BaseEncoding
        int decodeTo(byte[] target, java.lang.CharSequence chars) throws com.google.common.io.BaseEncoding.DecodingException {
            com.google.common.base.Preconditions.checkNotNull(target);
            java.lang.CharSequence chars2 = trimTrailingPadding(chars);
            if (!this.alphabet.isValidPaddingStartPosition(chars2.length())) {
                throw new com.google.common.io.BaseEncoding.DecodingException(new java.lang.StringBuilder(32).append("Invalid input length ").append(chars2.length()).toString());
            }
            int chunk = 0;
            int chunk2 = 0;
            while (chunk2 < chars2.length()) {
                int i = chunk2 + 1;
                int i2 = i + 1;
                int chunk3 = (this.alphabet.decode(chars2.charAt(chunk2)) << 18) | (this.alphabet.decode(chars2.charAt(i)) << 12);
                int bytesWritten = chunk + 1;
                target[chunk] = (byte) (chunk3 >>> 16);
                if (i2 >= chars2.length()) {
                    chunk = bytesWritten;
                    chunk2 = i2;
                } else {
                    int i3 = i2 + 1;
                    int chunk4 = (this.alphabet.decode(chars2.charAt(i2)) << 6) | chunk3;
                    int chunk5 = bytesWritten + 1;
                    target[bytesWritten] = (byte) ((chunk4 >>> 8) & 255);
                    if (i3 >= chars2.length()) {
                        chunk = chunk5;
                        chunk2 = i3;
                    } else {
                        target[chunk5] = (byte) ((chunk4 | this.alphabet.decode(chars2.charAt(i3))) & 255);
                        chunk = chunk5 + 1;
                        chunk2 = i3 + 1;
                    }
                }
            }
            return chunk;
        }

        @Override // com.google.common.io.BaseEncoding.StandardBaseEncoding
        com.google.common.io.BaseEncoding newInstance(com.google.common.io.BaseEncoding.Alphabet alphabet, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Character paddingChar) {
            return new com.google.common.io.BaseEncoding.Base64Encoding(alphabet, paddingChar);
        }
    }

    static java.io.Reader ignoringReader(final java.io.Reader delegate, final java.lang.String toIgnore) {
        com.google.common.base.Preconditions.checkNotNull(delegate);
        com.google.common.base.Preconditions.checkNotNull(toIgnore);
        return new java.io.Reader() { // from class: com.google.common.io.BaseEncoding.3
            @Override // java.io.Reader
            public int read() throws java.io.IOException {
                int readChar;
                do {
                    readChar = delegate.read();
                    if (readChar == -1) {
                        break;
                    }
                } while (toIgnore.indexOf((char) readChar) >= 0);
                return readChar;
            }

            @Override // java.io.Reader
            public int read(char[] cbuf, int off, int len) throws java.io.IOException {
                throw new java.lang.UnsupportedOperationException();
            }

            @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws java.io.IOException {
                delegate.close();
            }
        };
    }

    static java.lang.Appendable separatingAppendable(java.lang.Appendable delegate, java.lang.String separator, int afterEveryChars) {
        com.google.common.base.Preconditions.checkNotNull(delegate);
        com.google.common.base.Preconditions.checkNotNull(separator);
        com.google.common.base.Preconditions.checkArgument(afterEveryChars > 0);
        return new java.lang.Appendable(afterEveryChars, delegate, separator) { // from class: com.google.common.io.BaseEncoding.4
            int charsUntilSeparator;
            final /* synthetic */ int val$afterEveryChars;
            final /* synthetic */ java.lang.Appendable val$delegate;
            final /* synthetic */ java.lang.String val$separator;

            {
                this.val$afterEveryChars = afterEveryChars;
                this.val$delegate = delegate;
                this.val$separator = separator;
                this.charsUntilSeparator = afterEveryChars;
            }

            @Override // java.lang.Appendable
            public java.lang.Appendable append(char c) throws java.io.IOException {
                if (this.charsUntilSeparator == 0) {
                    this.val$delegate.append(this.val$separator);
                    this.charsUntilSeparator = this.val$afterEveryChars;
                }
                this.val$delegate.append(c);
                this.charsUntilSeparator--;
                return this;
            }

            @Override // java.lang.Appendable
            public java.lang.Appendable append(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.CharSequence chars, int off, int len) throws java.io.IOException {
                throw new java.lang.UnsupportedOperationException();
            }

            @Override // java.lang.Appendable
            public java.lang.Appendable append(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.CharSequence chars) throws java.io.IOException {
                throw new java.lang.UnsupportedOperationException();
            }
        };
    }

    static java.io.Writer separatingWriter(final java.io.Writer delegate, java.lang.String separator, int afterEveryChars) {
        final java.lang.Appendable separatingAppendable = separatingAppendable(delegate, separator, afterEveryChars);
        return new java.io.Writer() { // from class: com.google.common.io.BaseEncoding.5
            @Override // java.io.Writer
            public void write(int c) throws java.io.IOException {
                separatingAppendable.append((char) c);
            }

            @Override // java.io.Writer
            public void write(char[] chars, int off, int len) throws java.io.IOException {
                throw new java.lang.UnsupportedOperationException();
            }

            @Override // java.io.Writer, java.io.Flushable
            public void flush() throws java.io.IOException {
                delegate.flush();
            }

            @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws java.io.IOException {
                delegate.close();
            }
        };
    }

    static final class SeparatedBaseEncoding extends com.google.common.io.BaseEncoding {
        private final int afterEveryChars;
        private final com.google.common.io.BaseEncoding delegate;
        private final java.lang.String separator;

        SeparatedBaseEncoding(com.google.common.io.BaseEncoding delegate, java.lang.String separator, int afterEveryChars) {
            this.delegate = (com.google.common.io.BaseEncoding) com.google.common.base.Preconditions.checkNotNull(delegate);
            this.separator = (java.lang.String) com.google.common.base.Preconditions.checkNotNull(separator);
            this.afterEveryChars = afterEveryChars;
            com.google.common.base.Preconditions.checkArgument(afterEveryChars > 0, "Cannot add a separator after every %s chars", afterEveryChars);
        }

        @Override // com.google.common.io.BaseEncoding
        java.lang.CharSequence trimTrailingPadding(java.lang.CharSequence chars) {
            return this.delegate.trimTrailingPadding(chars);
        }

        @Override // com.google.common.io.BaseEncoding
        int maxEncodedSize(int bytes) {
            int unseparatedSize = this.delegate.maxEncodedSize(bytes);
            return (this.separator.length() * com.google.common.math.IntMath.divide(java.lang.Math.max(0, unseparatedSize - 1), this.afterEveryChars, java.math.RoundingMode.FLOOR)) + unseparatedSize;
        }

        @Override // com.google.common.io.BaseEncoding
        public java.io.OutputStream encodingStream(java.io.Writer output) {
            return this.delegate.encodingStream(separatingWriter(output, this.separator, this.afterEveryChars));
        }

        @Override // com.google.common.io.BaseEncoding
        void encodeTo(java.lang.Appendable target, byte[] bytes, int off, int len) throws java.io.IOException {
            this.delegate.encodeTo(separatingAppendable(target, this.separator, this.afterEveryChars), bytes, off, len);
        }

        @Override // com.google.common.io.BaseEncoding
        int maxDecodedSize(int chars) {
            return this.delegate.maxDecodedSize(chars);
        }

        @Override // com.google.common.io.BaseEncoding
        public boolean canDecode(java.lang.CharSequence chars) {
            java.lang.StringBuilder builder = new java.lang.StringBuilder();
            for (int i = 0; i < chars.length(); i++) {
                char c = chars.charAt(i);
                if (this.separator.indexOf(c) < 0) {
                    builder.append(c);
                }
            }
            return this.delegate.canDecode(builder);
        }

        @Override // com.google.common.io.BaseEncoding
        int decodeTo(byte[] target, java.lang.CharSequence chars) throws com.google.common.io.BaseEncoding.DecodingException {
            java.lang.StringBuilder stripped = new java.lang.StringBuilder(chars.length());
            for (int i = 0; i < chars.length(); i++) {
                char c = chars.charAt(i);
                if (this.separator.indexOf(c) < 0) {
                    stripped.append(c);
                }
            }
            return this.delegate.decodeTo(target, stripped);
        }

        @Override // com.google.common.io.BaseEncoding
        public java.io.InputStream decodingStream(java.io.Reader reader) {
            return this.delegate.decodingStream(ignoringReader(reader, this.separator));
        }

        @Override // com.google.common.io.BaseEncoding
        public com.google.common.io.BaseEncoding omitPadding() {
            return this.delegate.omitPadding().withSeparator(this.separator, this.afterEveryChars);
        }

        @Override // com.google.common.io.BaseEncoding
        public com.google.common.io.BaseEncoding withPadChar(char padChar) {
            return this.delegate.withPadChar(padChar).withSeparator(this.separator, this.afterEveryChars);
        }

        @Override // com.google.common.io.BaseEncoding
        public com.google.common.io.BaseEncoding withSeparator(java.lang.String separator, int afterEveryChars) {
            throw new java.lang.UnsupportedOperationException("Already have a separator");
        }

        @Override // com.google.common.io.BaseEncoding
        public com.google.common.io.BaseEncoding upperCase() {
            return this.delegate.upperCase().withSeparator(this.separator, this.afterEveryChars);
        }

        @Override // com.google.common.io.BaseEncoding
        public com.google.common.io.BaseEncoding lowerCase() {
            return this.delegate.lowerCase().withSeparator(this.separator, this.afterEveryChars);
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.delegate);
            java.lang.String str = this.separator;
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 31 + java.lang.String.valueOf(str).length()).append(strValueOf).append(".withSeparator(\"").append(str).append("\", ").append(this.afterEveryChars).append(")").toString();
        }
    }
}
