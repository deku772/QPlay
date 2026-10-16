package com.google.common.escape;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Escapers {
    private static final com.google.common.escape.Escaper NULL_ESCAPER = new com.google.common.escape.CharEscaper() { // from class: com.google.common.escape.Escapers.1
        @Override // com.google.common.escape.CharEscaper, com.google.common.escape.Escaper
        public java.lang.String escape(java.lang.String string) {
            return (java.lang.String) com.google.common.base.Preconditions.checkNotNull(string);
        }

        @Override // com.google.common.escape.CharEscaper
        protected char[] escape(char c) {
            return null;
        }
    };

    private Escapers() {
    }

    public static com.google.common.escape.Escaper nullEscaper() {
        return NULL_ESCAPER;
    }

    public static com.google.common.escape.Escapers.Builder builder() {
        return new com.google.common.escape.Escapers.Builder();
    }

    public static final class Builder {
        private final java.util.Map<java.lang.Character, java.lang.String> replacementMap;
        private char safeMax;
        private char safeMin;
        private java.lang.String unsafeReplacement;

        private Builder() {
            this.replacementMap = new java.util.HashMap();
            this.safeMin = (char) 0;
            this.safeMax = (char) 65535;
            this.unsafeReplacement = null;
        }

        public com.google.common.escape.Escapers.Builder setSafeRange(char safeMin, char safeMax) {
            this.safeMin = safeMin;
            this.safeMax = safeMax;
            return this;
        }

        public com.google.common.escape.Escapers.Builder setUnsafeReplacement(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String unsafeReplacement) {
            this.unsafeReplacement = unsafeReplacement;
            return this;
        }

        public com.google.common.escape.Escapers.Builder addEscape(char c, java.lang.String replacement) {
            com.google.common.base.Preconditions.checkNotNull(replacement);
            this.replacementMap.put(java.lang.Character.valueOf(c), replacement);
            return this;
        }

        public com.google.common.escape.Escaper build() {
            return new com.google.common.escape.ArrayBasedCharEscaper(this.replacementMap, this.safeMin, this.safeMax) { // from class: com.google.common.escape.Escapers.Builder.1
                private final char[] replacementChars;

                {
                    this.replacementChars = com.google.common.escape.Escapers.Builder.this.unsafeReplacement != null ? com.google.common.escape.Escapers.Builder.this.unsafeReplacement.toCharArray() : null;
                }

                @Override // com.google.common.escape.ArrayBasedCharEscaper
                protected char[] escapeUnsafe(char c) {
                    return this.replacementChars;
                }
            };
        }
    }

    static com.google.common.escape.UnicodeEscaper asUnicodeEscaper(com.google.common.escape.Escaper escaper) {
        com.google.common.base.Preconditions.checkNotNull(escaper);
        if (escaper instanceof com.google.common.escape.UnicodeEscaper) {
            return (com.google.common.escape.UnicodeEscaper) escaper;
        }
        if (escaper instanceof com.google.common.escape.CharEscaper) {
            return wrap((com.google.common.escape.CharEscaper) escaper);
        }
        java.lang.String strValueOf = java.lang.String.valueOf(escaper.getClass().getName());
        throw new java.lang.IllegalArgumentException(strValueOf.length() != 0 ? "Cannot create a UnicodeEscaper from: ".concat(strValueOf) : new java.lang.String("Cannot create a UnicodeEscaper from: "));
    }

    public static java.lang.String computeReplacement(com.google.common.escape.CharEscaper escaper, char c) {
        return stringOrNull(escaper.escape(c));
    }

    public static java.lang.String computeReplacement(com.google.common.escape.UnicodeEscaper escaper, int cp) {
        return stringOrNull(escaper.escape(cp));
    }

    private static java.lang.String stringOrNull(char[] in) {
        if (in == null) {
            return null;
        }
        return new java.lang.String(in);
    }

    private static com.google.common.escape.UnicodeEscaper wrap(final com.google.common.escape.CharEscaper escaper) {
        return new com.google.common.escape.UnicodeEscaper() { // from class: com.google.common.escape.Escapers.2
            @Override // com.google.common.escape.UnicodeEscaper
            protected char[] escape(int cp) {
                if (cp < 65536) {
                    return escaper.escape((char) cp);
                }
                char[] surrogateChars = new char[2];
                java.lang.Character.toChars(cp, surrogateChars, 0);
                char[] hiChars = escaper.escape(surrogateChars[0]);
                char[] loChars = escaper.escape(surrogateChars[1]);
                if (hiChars == null && loChars == null) {
                    return null;
                }
                int hiCount = hiChars != null ? hiChars.length : 1;
                int loCount = loChars != null ? loChars.length : 1;
                char[] output = new char[hiCount + loCount];
                if (hiChars == null) {
                    output[0] = surrogateChars[0];
                } else {
                    for (int n = 0; n < hiChars.length; n++) {
                        output[n] = hiChars[n];
                    }
                }
                if (loChars != null) {
                    for (int n2 = 0; n2 < loChars.length; n2++) {
                        output[hiCount + n2] = loChars[n2];
                    }
                } else {
                    output[hiCount] = surrogateChars[1];
                }
                return output;
            }
        };
    }
}
