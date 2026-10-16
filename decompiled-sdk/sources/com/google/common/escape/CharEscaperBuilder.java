package com.google.common.escape;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class CharEscaperBuilder {
    private int max = -1;
    private final java.util.Map<java.lang.Character, java.lang.String> map = new java.util.HashMap();

    private static class CharArrayDecorator extends com.google.common.escape.CharEscaper {
        private final int replaceLength;
        private final char[][] replacements;

        CharArrayDecorator(char[][] replacements) {
            this.replacements = replacements;
            this.replaceLength = replacements.length;
        }

        @Override // com.google.common.escape.CharEscaper, com.google.common.escape.Escaper
        public java.lang.String escape(java.lang.String s) {
            int slen = s.length();
            for (int index = 0; index < slen; index++) {
                char c = s.charAt(index);
                char[][] cArr = this.replacements;
                if (c < cArr.length && cArr[c] != null) {
                    return escapeSlow(s, index);
                }
            }
            return s;
        }

        @Override // com.google.common.escape.CharEscaper
        protected char[] escape(char c) {
            if (c < this.replaceLength) {
                return this.replacements[c];
            }
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public com.google.common.escape.CharEscaperBuilder addEscape(char c, java.lang.String r) {
        this.map.put(java.lang.Character.valueOf(c), com.google.common.base.Preconditions.checkNotNull(r));
        if (c > this.max) {
            this.max = c;
        }
        return this;
    }

    public com.google.common.escape.CharEscaperBuilder addEscapes(char[] cs, java.lang.String r) {
        com.google.common.base.Preconditions.checkNotNull(r);
        for (char c : cs) {
            addEscape(c, r);
        }
        return this;
    }

    public char[][] toArray() {
        char[][] result = new char[this.max + 1][];
        for (java.util.Map.Entry<java.lang.Character, java.lang.String> entry : this.map.entrySet()) {
            result[entry.getKey().charValue()] = entry.getValue().toCharArray();
        }
        return result;
    }

    public com.google.common.escape.Escaper toEscaper() {
        return new com.google.common.escape.CharEscaperBuilder.CharArrayDecorator(toArray());
    }
}
