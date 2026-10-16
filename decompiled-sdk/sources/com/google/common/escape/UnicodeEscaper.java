package com.google.common.escape;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class UnicodeEscaper extends com.google.common.escape.Escaper {
    private static final int DEST_PAD = 32;

    protected abstract char[] escape(int i);

    protected UnicodeEscaper() {
    }

    @Override // com.google.common.escape.Escaper
    public java.lang.String escape(java.lang.String string) {
        com.google.common.base.Preconditions.checkNotNull(string);
        int end = string.length();
        int index = nextEscapeIndex(string, 0, end);
        return index == end ? string : escapeSlow(string, index);
    }

    protected int nextEscapeIndex(java.lang.CharSequence csq, int start, int end) {
        int index = start;
        while (index < end) {
            int cp = codePointAt(csq, index, end);
            if (cp < 0 || escape(cp) != null) {
                break;
            }
            index += java.lang.Character.isSupplementaryCodePoint(cp) ? 2 : 1;
        }
        return index;
    }

    protected final java.lang.String escapeSlow(java.lang.String s, int index) {
        int end = s.length();
        char[] dest = com.google.common.escape.Platform.charBufferFromThreadLocal();
        int destIndex = 0;
        int unescapedChunkStart = 0;
        while (index < end) {
            int cp = codePointAt(s, index, end);
            if (cp < 0) {
                throw new java.lang.IllegalArgumentException("Trailing high surrogate at end of input");
            }
            char[] escaped = escape(cp);
            int nextIndex = (java.lang.Character.isSupplementaryCodePoint(cp) ? 2 : 1) + index;
            if (escaped != null) {
                int charsSkipped = index - unescapedChunkStart;
                int sizeNeeded = destIndex + charsSkipped + escaped.length;
                if (dest.length < sizeNeeded) {
                    int destLength = (end - index) + sizeNeeded + 32;
                    dest = growBuffer(dest, destIndex, destLength);
                }
                if (charsSkipped > 0) {
                    s.getChars(unescapedChunkStart, index, dest, destIndex);
                    destIndex += charsSkipped;
                }
                if (escaped.length > 0) {
                    java.lang.System.arraycopy(escaped, 0, dest, destIndex, escaped.length);
                    destIndex += escaped.length;
                }
                unescapedChunkStart = nextIndex;
            }
            index = nextEscapeIndex(s, nextIndex, end);
        }
        int cp2 = end - unescapedChunkStart;
        if (cp2 > 0) {
            int endIndex = destIndex + cp2;
            if (dest.length < endIndex) {
                dest = growBuffer(dest, destIndex, endIndex);
            }
            s.getChars(unescapedChunkStart, end, dest, destIndex);
            destIndex = endIndex;
        }
        return new java.lang.String(dest, 0, destIndex);
    }

    protected static int codePointAt(java.lang.CharSequence seq, int index, int end) {
        com.google.common.base.Preconditions.checkNotNull(seq);
        if (index < end) {
            int index2 = index + 1;
            char c1 = seq.charAt(index);
            if (c1 < 55296 || c1 > 57343) {
                return c1;
            }
            if (c1 <= 56319) {
                if (index2 == end) {
                    return -c1;
                }
                char c2 = seq.charAt(index2);
                if (java.lang.Character.isLowSurrogate(c2)) {
                    return java.lang.Character.toCodePoint(c1, c2);
                }
                java.lang.String strValueOf = java.lang.String.valueOf(seq);
                throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 89).append("Expected low surrogate but got char '").append(c2).append("' with value ").append((int) c2).append(" at index ").append(index2).append(" in '").append(strValueOf).append("'").toString());
            }
            java.lang.String strValueOf2 = java.lang.String.valueOf(seq);
            throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf2).length() + 88).append("Unexpected low surrogate character '").append(c1).append("' with value ").append((int) c1).append(" at index ").append(index2 - 1).append(" in '").append(strValueOf2).append("'").toString());
        }
        throw new java.lang.IndexOutOfBoundsException("Index exceeds specified range");
    }

    private static char[] growBuffer(char[] dest, int index, int size) {
        if (size < 0) {
            throw new java.lang.AssertionError("Cannot increase internal buffer any further");
        }
        char[] copy = new char[size];
        if (index > 0) {
            java.lang.System.arraycopy(dest, 0, copy, 0, index);
        }
        return copy;
    }
}
