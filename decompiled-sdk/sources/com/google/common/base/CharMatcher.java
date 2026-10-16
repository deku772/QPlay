package com.google.common.base;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class CharMatcher implements com.google.common.base.Predicate<java.lang.Character> {
    private static final int DISTINCT_CHARS = 65536;

    public abstract boolean matches(char c);

    public static com.google.common.base.CharMatcher any() {
        return com.google.common.base.CharMatcher.Any.INSTANCE;
    }

    public static com.google.common.base.CharMatcher none() {
        return com.google.common.base.CharMatcher.None.INSTANCE;
    }

    public static com.google.common.base.CharMatcher whitespace() {
        return com.google.common.base.CharMatcher.Whitespace.INSTANCE;
    }

    public static com.google.common.base.CharMatcher breakingWhitespace() {
        return com.google.common.base.CharMatcher.BreakingWhitespace.INSTANCE;
    }

    public static com.google.common.base.CharMatcher ascii() {
        return com.google.common.base.CharMatcher.Ascii.INSTANCE;
    }

    @java.lang.Deprecated
    public static com.google.common.base.CharMatcher digit() {
        return com.google.common.base.CharMatcher.Digit.INSTANCE;
    }

    @java.lang.Deprecated
    public static com.google.common.base.CharMatcher javaDigit() {
        return com.google.common.base.CharMatcher.JavaDigit.INSTANCE;
    }

    @java.lang.Deprecated
    public static com.google.common.base.CharMatcher javaLetter() {
        return com.google.common.base.CharMatcher.JavaLetter.INSTANCE;
    }

    @java.lang.Deprecated
    public static com.google.common.base.CharMatcher javaLetterOrDigit() {
        return com.google.common.base.CharMatcher.JavaLetterOrDigit.INSTANCE;
    }

    @java.lang.Deprecated
    public static com.google.common.base.CharMatcher javaUpperCase() {
        return com.google.common.base.CharMatcher.JavaUpperCase.INSTANCE;
    }

    @java.lang.Deprecated
    public static com.google.common.base.CharMatcher javaLowerCase() {
        return com.google.common.base.CharMatcher.JavaLowerCase.INSTANCE;
    }

    public static com.google.common.base.CharMatcher javaIsoControl() {
        return com.google.common.base.CharMatcher.JavaIsoControl.INSTANCE;
    }

    @java.lang.Deprecated
    public static com.google.common.base.CharMatcher invisible() {
        return com.google.common.base.CharMatcher.Invisible.INSTANCE;
    }

    @java.lang.Deprecated
    public static com.google.common.base.CharMatcher singleWidth() {
        return com.google.common.base.CharMatcher.SingleWidth.INSTANCE;
    }

    public static com.google.common.base.CharMatcher is(char match) {
        return new com.google.common.base.CharMatcher.Is(match);
    }

    public static com.google.common.base.CharMatcher isNot(char match) {
        return new com.google.common.base.CharMatcher.IsNot(match);
    }

    public static com.google.common.base.CharMatcher anyOf(java.lang.CharSequence sequence) {
        int length = sequence.length();
        if (length == 0) {
            return none();
        }
        if (length == 1) {
            return is(sequence.charAt(0));
        }
        if (length == 2) {
            return isEither(sequence.charAt(0), sequence.charAt(1));
        }
        return new com.google.common.base.CharMatcher.AnyOf(sequence);
    }

    public static com.google.common.base.CharMatcher noneOf(java.lang.CharSequence sequence) {
        return anyOf(sequence).negate();
    }

    public static com.google.common.base.CharMatcher inRange(char startInclusive, char endInclusive) {
        return new com.google.common.base.CharMatcher.InRange(startInclusive, endInclusive);
    }

    public static com.google.common.base.CharMatcher forPredicate(com.google.common.base.Predicate<? super java.lang.Character> predicate) {
        return predicate instanceof com.google.common.base.CharMatcher ? (com.google.common.base.CharMatcher) predicate : new com.google.common.base.CharMatcher.ForPredicate(predicate);
    }

    protected CharMatcher() {
    }

    public com.google.common.base.CharMatcher negate() {
        return new com.google.common.base.CharMatcher.Negated(this);
    }

    public com.google.common.base.CharMatcher and(com.google.common.base.CharMatcher other) {
        return new com.google.common.base.CharMatcher.And(this, other);
    }

    public com.google.common.base.CharMatcher or(com.google.common.base.CharMatcher other) {
        return new com.google.common.base.CharMatcher.Or(this, other);
    }

    public com.google.common.base.CharMatcher precomputed() {
        return com.google.common.base.Platform.precomputeCharMatcher(this);
    }

    com.google.common.base.CharMatcher precomputedInternal() {
        java.lang.String negatedDescription;
        java.util.BitSet table = new java.util.BitSet();
        setBits(table);
        int totalCharacters = table.cardinality();
        if (totalCharacters * 2 <= 65536) {
            return precomputedPositive(totalCharacters, table, toString());
        }
        table.flip(0, 65536);
        int negatedCharacters = 65536 - totalCharacters;
        final java.lang.String description = toString();
        if (description.endsWith(".negate()")) {
            negatedDescription = description.substring(0, description.length() - ".negate()".length());
        } else {
            java.lang.String strValueOf = java.lang.String.valueOf(description);
            java.lang.String strValueOf2 = java.lang.String.valueOf(".negate()");
            negatedDescription = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new java.lang.String(strValueOf);
        }
        return new com.google.common.base.CharMatcher.NegatedFastMatcher(this, precomputedPositive(negatedCharacters, table, negatedDescription)) { // from class: com.google.common.base.CharMatcher.1
            @Override // com.google.common.base.CharMatcher.Negated, com.google.common.base.CharMatcher
            public java.lang.String toString() {
                return description;
            }
        };
    }

    private static com.google.common.base.CharMatcher precomputedPositive(int totalCharacters, java.util.BitSet table, java.lang.String description) {
        if (totalCharacters == 0) {
            return none();
        }
        if (totalCharacters == 1) {
            return is((char) table.nextSetBit(0));
        }
        if (totalCharacters == 2) {
            char c1 = (char) table.nextSetBit(0);
            char c2 = (char) table.nextSetBit(c1 + 1);
            return isEither(c1, c2);
        }
        if (isSmall(totalCharacters, table.length())) {
            return com.google.common.base.SmallCharMatcher.from(table, description);
        }
        return new com.google.common.base.CharMatcher.BitSetMatcher(table, description);
    }

    private static boolean isSmall(int totalCharacters, int tableLength) {
        return totalCharacters <= 1023 && tableLength > (totalCharacters * 4) * 16;
    }

    void setBits(java.util.BitSet table) {
        for (int c = 65535; c >= 0; c--) {
            if (matches((char) c)) {
                table.set(c);
            }
        }
    }

    public boolean matchesAnyOf(java.lang.CharSequence sequence) {
        return !matchesNoneOf(sequence);
    }

    public boolean matchesAllOf(java.lang.CharSequence sequence) {
        for (int i = sequence.length() - 1; i >= 0; i--) {
            if (!matches(sequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public boolean matchesNoneOf(java.lang.CharSequence sequence) {
        return indexIn(sequence) == -1;
    }

    public int indexIn(java.lang.CharSequence sequence) {
        return indexIn(sequence, 0);
    }

    public int indexIn(java.lang.CharSequence sequence, int start) {
        int length = sequence.length();
        com.google.common.base.Preconditions.checkPositionIndex(start, length);
        for (int i = start; i < length; i++) {
            if (matches(sequence.charAt(i))) {
                return i;
            }
        }
        return -1;
    }

    public int lastIndexIn(java.lang.CharSequence sequence) {
        for (int i = sequence.length() - 1; i >= 0; i--) {
            if (matches(sequence.charAt(i))) {
                return i;
            }
        }
        return -1;
    }

    public int countIn(java.lang.CharSequence sequence) {
        int count = 0;
        for (int i = 0; i < sequence.length(); i++) {
            if (matches(sequence.charAt(i))) {
                count++;
            }
        }
        return count;
    }

    public java.lang.String removeFrom(java.lang.CharSequence sequence) {
        java.lang.String string = sequence.toString();
        int pos = indexIn(string);
        if (pos == -1) {
            return string;
        }
        char[] chars = string.toCharArray();
        int spread = 1;
        while (true) {
            while (true) {
                pos++;
                if (pos != chars.length) {
                    if (matches(chars[pos])) {
                        break;
                    }
                    chars[pos - spread] = chars[pos];
                } else {
                    return new java.lang.String(chars, 0, pos - spread);
                }
            }
            spread++;
        }
    }

    public java.lang.String retainFrom(java.lang.CharSequence sequence) {
        return negate().removeFrom(sequence);
    }

    public java.lang.String replaceFrom(java.lang.CharSequence sequence, char replacement) {
        java.lang.String string = sequence.toString();
        int pos = indexIn(string);
        if (pos == -1) {
            return string;
        }
        char[] chars = string.toCharArray();
        chars[pos] = replacement;
        for (int i = pos + 1; i < chars.length; i++) {
            if (matches(chars[i])) {
                chars[i] = replacement;
            }
        }
        return new java.lang.String(chars);
    }

    public java.lang.String replaceFrom(java.lang.CharSequence sequence, java.lang.CharSequence replacement) {
        int replacementLen = replacement.length();
        if (replacementLen == 0) {
            return removeFrom(sequence);
        }
        if (replacementLen == 1) {
            return replaceFrom(sequence, replacement.charAt(0));
        }
        java.lang.String string = sequence.toString();
        int pos = indexIn(string);
        if (pos == -1) {
            return string;
        }
        int len = string.length();
        java.lang.StringBuilder buf = new java.lang.StringBuilder(((len * 3) / 2) + 16);
        int oldpos = 0;
        do {
            buf.append((java.lang.CharSequence) string, oldpos, pos);
            buf.append(replacement);
            oldpos = pos + 1;
            pos = indexIn(string, oldpos);
        } while (pos != -1);
        buf.append((java.lang.CharSequence) string, oldpos, len);
        return buf.toString();
    }

    public java.lang.String trimFrom(java.lang.CharSequence sequence) {
        int len = sequence.length();
        int first = 0;
        while (first < len && matches(sequence.charAt(first))) {
            first++;
        }
        int last = len - 1;
        while (last > first && matches(sequence.charAt(last))) {
            last--;
        }
        return sequence.subSequence(first, last + 1).toString();
    }

    public java.lang.String trimLeadingFrom(java.lang.CharSequence sequence) {
        int len = sequence.length();
        for (int first = 0; first < len; first++) {
            if (!matches(sequence.charAt(first))) {
                return sequence.subSequence(first, len).toString();
            }
        }
        return com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
    }

    public java.lang.String trimTrailingFrom(java.lang.CharSequence sequence) {
        int len = sequence.length();
        for (int last = len - 1; last >= 0; last--) {
            if (!matches(sequence.charAt(last))) {
                return sequence.subSequence(0, last + 1).toString();
            }
        }
        return com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
    }

    public java.lang.String collapseFrom(java.lang.CharSequence sequence, char replacement) {
        int len = sequence.length();
        int i = 0;
        while (i < len) {
            char c = sequence.charAt(i);
            if (matches(c)) {
                if (c == replacement && (i == len - 1 || !matches(sequence.charAt(i + 1)))) {
                    i++;
                } else {
                    java.lang.StringBuilder builder = new java.lang.StringBuilder(len).append(sequence, 0, i).append(replacement);
                    return finishCollapseFrom(sequence, i + 1, len, replacement, builder, true);
                }
            }
            i++;
        }
        return sequence.toString();
    }

    public java.lang.String trimAndCollapseFrom(java.lang.CharSequence sequence, char replacement) {
        int len = sequence.length();
        int first = 0;
        int last = len - 1;
        while (first < len && matches(sequence.charAt(first))) {
            first++;
        }
        while (last > first && matches(sequence.charAt(last))) {
            last--;
        }
        if (first == 0 && last == len - 1) {
            return collapseFrom(sequence, replacement);
        }
        return finishCollapseFrom(sequence, first, last + 1, replacement, new java.lang.StringBuilder((last + 1) - first), false);
    }

    private java.lang.String finishCollapseFrom(java.lang.CharSequence sequence, int start, int end, char replacement, java.lang.StringBuilder builder, boolean inMatchingGroup) {
        for (int i = start; i < end; i++) {
            char c = sequence.charAt(i);
            if (matches(c)) {
                if (!inMatchingGroup) {
                    builder.append(replacement);
                    inMatchingGroup = true;
                }
            } else {
                builder.append(c);
                inMatchingGroup = false;
            }
        }
        return builder.toString();
    }

    @Override // com.google.common.base.Predicate
    @java.lang.Deprecated
    public boolean apply(java.lang.Character character) {
        return matches(character.charValue());
    }

    public java.lang.String toString() {
        return super.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.String showCharacter(char c) {
        char[] tmp = {'\\', 'u', 0, 0, 0, 0};
        for (int i = 0; i < 4; i++) {
            tmp[5 - i] = "0123456789ABCDEF".charAt(c & 15);
            c = (char) (c >> 4);
        }
        return java.lang.String.copyValueOf(tmp);
    }

    static abstract class FastMatcher extends com.google.common.base.CharMatcher {
        FastMatcher() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ boolean apply(java.lang.Character ch) {
            return super.apply(ch);
        }

        @Override // com.google.common.base.CharMatcher
        public final com.google.common.base.CharMatcher precomputed() {
            return this;
        }

        @Override // com.google.common.base.CharMatcher
        public com.google.common.base.CharMatcher negate() {
            return new com.google.common.base.CharMatcher.NegatedFastMatcher(this);
        }
    }

    static abstract class NamedFastMatcher extends com.google.common.base.CharMatcher.FastMatcher {
        private final java.lang.String description;

        NamedFastMatcher(java.lang.String description) {
            this.description = (java.lang.String) com.google.common.base.Preconditions.checkNotNull(description);
        }

        @Override // com.google.common.base.CharMatcher
        public final java.lang.String toString() {
            return this.description;
        }
    }

    static class NegatedFastMatcher extends com.google.common.base.CharMatcher.Negated {
        NegatedFastMatcher(com.google.common.base.CharMatcher original) {
            super(original);
        }

        @Override // com.google.common.base.CharMatcher
        public final com.google.common.base.CharMatcher precomputed() {
            return this;
        }
    }

    private static final class BitSetMatcher extends com.google.common.base.CharMatcher.NamedFastMatcher {
        private final java.util.BitSet table;

        private BitSetMatcher(java.util.BitSet table, java.lang.String description) {
            super(description);
            this.table = table.length() + 64 < table.size() ? (java.util.BitSet) table.clone() : table;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return this.table.get(c);
        }

        @Override // com.google.common.base.CharMatcher
        void setBits(java.util.BitSet bitSet) {
            bitSet.or(this.table);
        }
    }

    private static final class Any extends com.google.common.base.CharMatcher.NamedFastMatcher {
        static final com.google.common.base.CharMatcher.Any INSTANCE = new com.google.common.base.CharMatcher.Any();

        private Any() {
            super("CharMatcher.any()");
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return true;
        }

        @Override // com.google.common.base.CharMatcher
        public int indexIn(java.lang.CharSequence sequence) {
            return sequence.length() == 0 ? -1 : 0;
        }

        @Override // com.google.common.base.CharMatcher
        public int indexIn(java.lang.CharSequence sequence, int start) {
            int length = sequence.length();
            com.google.common.base.Preconditions.checkPositionIndex(start, length);
            if (start == length) {
                return -1;
            }
            return start;
        }

        @Override // com.google.common.base.CharMatcher
        public int lastIndexIn(java.lang.CharSequence sequence) {
            return sequence.length() - 1;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matchesAllOf(java.lang.CharSequence sequence) {
            com.google.common.base.Preconditions.checkNotNull(sequence);
            return true;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matchesNoneOf(java.lang.CharSequence sequence) {
            return sequence.length() == 0;
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String removeFrom(java.lang.CharSequence sequence) {
            com.google.common.base.Preconditions.checkNotNull(sequence);
            return com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String replaceFrom(java.lang.CharSequence sequence, char replacement) {
            char[] array = new char[sequence.length()];
            java.util.Arrays.fill(array, replacement);
            return new java.lang.String(array);
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String replaceFrom(java.lang.CharSequence sequence, java.lang.CharSequence replacement) {
            java.lang.StringBuilder result = new java.lang.StringBuilder(sequence.length() * replacement.length());
            for (int i = 0; i < sequence.length(); i++) {
                result.append(replacement);
            }
            return result.toString();
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String collapseFrom(java.lang.CharSequence sequence, char replacement) {
            return sequence.length() == 0 ? com.share.connect.ShareLinkService.ACTION_INIT_SERVICE : java.lang.String.valueOf(replacement);
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String trimFrom(java.lang.CharSequence sequence) {
            com.google.common.base.Preconditions.checkNotNull(sequence);
            return com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        }

        @Override // com.google.common.base.CharMatcher
        public int countIn(java.lang.CharSequence sequence) {
            return sequence.length();
        }

        @Override // com.google.common.base.CharMatcher
        public com.google.common.base.CharMatcher and(com.google.common.base.CharMatcher other) {
            return (com.google.common.base.CharMatcher) com.google.common.base.Preconditions.checkNotNull(other);
        }

        @Override // com.google.common.base.CharMatcher
        public com.google.common.base.CharMatcher or(com.google.common.base.CharMatcher other) {
            com.google.common.base.Preconditions.checkNotNull(other);
            return this;
        }

        @Override // com.google.common.base.CharMatcher.FastMatcher, com.google.common.base.CharMatcher
        public com.google.common.base.CharMatcher negate() {
            return none();
        }
    }

    private static final class None extends com.google.common.base.CharMatcher.NamedFastMatcher {
        static final com.google.common.base.CharMatcher.None INSTANCE = new com.google.common.base.CharMatcher.None();

        private None() {
            super("CharMatcher.none()");
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return false;
        }

        @Override // com.google.common.base.CharMatcher
        public int indexIn(java.lang.CharSequence sequence) {
            com.google.common.base.Preconditions.checkNotNull(sequence);
            return -1;
        }

        @Override // com.google.common.base.CharMatcher
        public int indexIn(java.lang.CharSequence sequence, int start) {
            int length = sequence.length();
            com.google.common.base.Preconditions.checkPositionIndex(start, length);
            return -1;
        }

        @Override // com.google.common.base.CharMatcher
        public int lastIndexIn(java.lang.CharSequence sequence) {
            com.google.common.base.Preconditions.checkNotNull(sequence);
            return -1;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matchesAllOf(java.lang.CharSequence sequence) {
            return sequence.length() == 0;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matchesNoneOf(java.lang.CharSequence sequence) {
            com.google.common.base.Preconditions.checkNotNull(sequence);
            return true;
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String removeFrom(java.lang.CharSequence sequence) {
            return sequence.toString();
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String replaceFrom(java.lang.CharSequence sequence, char replacement) {
            return sequence.toString();
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String replaceFrom(java.lang.CharSequence sequence, java.lang.CharSequence replacement) {
            com.google.common.base.Preconditions.checkNotNull(replacement);
            return sequence.toString();
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String collapseFrom(java.lang.CharSequence sequence, char replacement) {
            return sequence.toString();
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String trimFrom(java.lang.CharSequence sequence) {
            return sequence.toString();
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String trimLeadingFrom(java.lang.CharSequence sequence) {
            return sequence.toString();
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String trimTrailingFrom(java.lang.CharSequence sequence) {
            return sequence.toString();
        }

        @Override // com.google.common.base.CharMatcher
        public int countIn(java.lang.CharSequence sequence) {
            com.google.common.base.Preconditions.checkNotNull(sequence);
            return 0;
        }

        @Override // com.google.common.base.CharMatcher
        public com.google.common.base.CharMatcher and(com.google.common.base.CharMatcher other) {
            com.google.common.base.Preconditions.checkNotNull(other);
            return this;
        }

        @Override // com.google.common.base.CharMatcher
        public com.google.common.base.CharMatcher or(com.google.common.base.CharMatcher other) {
            return (com.google.common.base.CharMatcher) com.google.common.base.Preconditions.checkNotNull(other);
        }

        @Override // com.google.common.base.CharMatcher.FastMatcher, com.google.common.base.CharMatcher
        public com.google.common.base.CharMatcher negate() {
            return any();
        }
    }

    static final class Whitespace extends com.google.common.base.CharMatcher.NamedFastMatcher {
        static final int MULTIPLIER = 1682554634;
        static final java.lang.String TABLE = "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000";
        static final int SHIFT = java.lang.Integer.numberOfLeadingZeros(TABLE.length() - 1);
        static final com.google.common.base.CharMatcher.Whitespace INSTANCE = new com.google.common.base.CharMatcher.Whitespace();

        Whitespace() {
            super("CharMatcher.whitespace()");
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return TABLE.charAt((MULTIPLIER * c) >>> SHIFT) == c;
        }

        @Override // com.google.common.base.CharMatcher
        void setBits(java.util.BitSet table) {
            for (int i = 0; i < TABLE.length(); i++) {
                table.set(TABLE.charAt(i));
            }
        }
    }

    private static final class BreakingWhitespace extends com.google.common.base.CharMatcher {
        static final com.google.common.base.CharMatcher INSTANCE = new com.google.common.base.CharMatcher.BreakingWhitespace();

        private BreakingWhitespace() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ boolean apply(java.lang.Character ch) {
            return super.apply(ch);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            if (c != ' ' && c != 133 && c != 5760) {
                if (c == 8199) {
                    return false;
                }
                if (c != 8287 && c != 12288 && c != 8232 && c != 8233) {
                    switch (c) {
                        case '\t':
                        case '\n':
                        case 11:
                        case '\f':
                        case '\r':
                            break;
                        default:
                            if (c < 8192 || c > 8202) {
                                break;
                            }
                            break;
                    }
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            return "CharMatcher.breakingWhitespace()";
        }
    }

    private static final class Ascii extends com.google.common.base.CharMatcher.NamedFastMatcher {
        static final com.google.common.base.CharMatcher.Ascii INSTANCE = new com.google.common.base.CharMatcher.Ascii();

        Ascii() {
            super("CharMatcher.ascii()");
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return c <= 127;
        }
    }

    private static class RangesMatcher extends com.google.common.base.CharMatcher {
        private final java.lang.String description;
        private final char[] rangeEnds;
        private final char[] rangeStarts;

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ boolean apply(java.lang.Character ch) {
            return super.apply(ch);
        }

        RangesMatcher(java.lang.String description, char[] rangeStarts, char[] rangeEnds) {
            this.description = description;
            this.rangeStarts = rangeStarts;
            this.rangeEnds = rangeEnds;
            com.google.common.base.Preconditions.checkArgument(rangeStarts.length == rangeEnds.length);
            for (int i = 0; i < rangeStarts.length; i++) {
                com.google.common.base.Preconditions.checkArgument(rangeStarts[i] <= rangeEnds[i]);
                if (i + 1 < rangeStarts.length) {
                    com.google.common.base.Preconditions.checkArgument(rangeEnds[i] < rangeStarts[i + 1]);
                }
            }
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            int index = java.util.Arrays.binarySearch(this.rangeStarts, c);
            if (index >= 0) {
                return true;
            }
            int index2 = (~index) - 1;
            return index2 >= 0 && c <= this.rangeEnds[index2];
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            return this.description;
        }
    }

    private static final class Digit extends com.google.common.base.CharMatcher.RangesMatcher {
        static final com.google.common.base.CharMatcher.Digit INSTANCE = new com.google.common.base.CharMatcher.Digit();
        private static final java.lang.String ZEROES = "0٠۰߀०০੦૦୦௦౦೦൦෦๐໐༠၀႐០᠐᥆᧐᪀᪐᭐᮰᱀᱐꘠꣐꤀꧐꧰꩐꯰０";

        private static char[] zeroes() {
            return ZEROES.toCharArray();
        }

        private static char[] nines() {
            char[] nines = new char[ZEROES.length()];
            for (int i = 0; i < ZEROES.length(); i++) {
                nines[i] = (char) (ZEROES.charAt(i) + '\t');
            }
            return nines;
        }

        private Digit() {
            super("CharMatcher.digit()", zeroes(), nines());
        }
    }

    private static final class JavaDigit extends com.google.common.base.CharMatcher {
        static final com.google.common.base.CharMatcher.JavaDigit INSTANCE = new com.google.common.base.CharMatcher.JavaDigit();

        private JavaDigit() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ boolean apply(java.lang.Character ch) {
            return super.apply(ch);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return java.lang.Character.isDigit(c);
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            return "CharMatcher.javaDigit()";
        }
    }

    private static final class JavaLetter extends com.google.common.base.CharMatcher {
        static final com.google.common.base.CharMatcher.JavaLetter INSTANCE = new com.google.common.base.CharMatcher.JavaLetter();

        private JavaLetter() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ boolean apply(java.lang.Character ch) {
            return super.apply(ch);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return java.lang.Character.isLetter(c);
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            return "CharMatcher.javaLetter()";
        }
    }

    private static final class JavaLetterOrDigit extends com.google.common.base.CharMatcher {
        static final com.google.common.base.CharMatcher.JavaLetterOrDigit INSTANCE = new com.google.common.base.CharMatcher.JavaLetterOrDigit();

        private JavaLetterOrDigit() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ boolean apply(java.lang.Character ch) {
            return super.apply(ch);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return java.lang.Character.isLetterOrDigit(c);
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            return "CharMatcher.javaLetterOrDigit()";
        }
    }

    private static final class JavaUpperCase extends com.google.common.base.CharMatcher {
        static final com.google.common.base.CharMatcher.JavaUpperCase INSTANCE = new com.google.common.base.CharMatcher.JavaUpperCase();

        private JavaUpperCase() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ boolean apply(java.lang.Character ch) {
            return super.apply(ch);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return java.lang.Character.isUpperCase(c);
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            return "CharMatcher.javaUpperCase()";
        }
    }

    private static final class JavaLowerCase extends com.google.common.base.CharMatcher {
        static final com.google.common.base.CharMatcher.JavaLowerCase INSTANCE = new com.google.common.base.CharMatcher.JavaLowerCase();

        private JavaLowerCase() {
        }

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ boolean apply(java.lang.Character ch) {
            return super.apply(ch);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return java.lang.Character.isLowerCase(c);
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            return "CharMatcher.javaLowerCase()";
        }
    }

    private static final class JavaIsoControl extends com.google.common.base.CharMatcher.NamedFastMatcher {
        static final com.google.common.base.CharMatcher.JavaIsoControl INSTANCE = new com.google.common.base.CharMatcher.JavaIsoControl();

        private JavaIsoControl() {
            super("CharMatcher.javaIsoControl()");
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return c <= 31 || (c >= 127 && c <= 159);
        }
    }

    private static final class Invisible extends com.google.common.base.CharMatcher.RangesMatcher {
        static final com.google.common.base.CharMatcher.Invisible INSTANCE = new com.google.common.base.CharMatcher.Invisible();
        private static final java.lang.String RANGE_ENDS = "  \u00ad\u0605\u061c\u06dd\u070f\u08e2\u1680\u180e\u200f \u2064\u206f\u3000\uf8ff\ufeff\ufffb";
        private static final java.lang.String RANGE_STARTS = "\u0000\u007f\u00ad\u0600\u061c\u06dd\u070f\u08e2\u1680\u180e\u2000\u2028\u205f\u2066\u3000\ud800\ufeff\ufff9";

        private Invisible() {
            super("CharMatcher.invisible()", RANGE_STARTS.toCharArray(), RANGE_ENDS.toCharArray());
        }
    }

    private static final class SingleWidth extends com.google.common.base.CharMatcher.RangesMatcher {
        static final com.google.common.base.CharMatcher.SingleWidth INSTANCE = new com.google.common.base.CharMatcher.SingleWidth();

        private SingleWidth() {
            super("CharMatcher.singleWidth()", "\u0000־א׳\u0600ݐ\u0e00Ḁ℀ﭐﹰ｡".toCharArray(), "ӹ־ת״ۿݿ\u0e7f₯℺\ufdff\ufeffￜ".toCharArray());
        }
    }

    private static class Negated extends com.google.common.base.CharMatcher {
        final com.google.common.base.CharMatcher original;

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ boolean apply(java.lang.Character ch) {
            return super.apply(ch);
        }

        Negated(com.google.common.base.CharMatcher original) {
            this.original = (com.google.common.base.CharMatcher) com.google.common.base.Preconditions.checkNotNull(original);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return !this.original.matches(c);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matchesAllOf(java.lang.CharSequence sequence) {
            return this.original.matchesNoneOf(sequence);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matchesNoneOf(java.lang.CharSequence sequence) {
            return this.original.matchesAllOf(sequence);
        }

        @Override // com.google.common.base.CharMatcher
        public int countIn(java.lang.CharSequence sequence) {
            return sequence.length() - this.original.countIn(sequence);
        }

        @Override // com.google.common.base.CharMatcher
        void setBits(java.util.BitSet table) {
            java.util.BitSet tmp = new java.util.BitSet();
            this.original.setBits(tmp);
            tmp.flip(0, 65536);
            table.or(tmp);
        }

        @Override // com.google.common.base.CharMatcher
        public com.google.common.base.CharMatcher negate() {
            return this.original;
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.original);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 9).append(strValueOf).append(".negate()").toString();
        }
    }

    private static final class And extends com.google.common.base.CharMatcher {
        final com.google.common.base.CharMatcher first;
        final com.google.common.base.CharMatcher second;

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ boolean apply(java.lang.Character ch) {
            return super.apply(ch);
        }

        And(com.google.common.base.CharMatcher a, com.google.common.base.CharMatcher b) {
            this.first = (com.google.common.base.CharMatcher) com.google.common.base.Preconditions.checkNotNull(a);
            this.second = (com.google.common.base.CharMatcher) com.google.common.base.Preconditions.checkNotNull(b);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return this.first.matches(c) && this.second.matches(c);
        }

        @Override // com.google.common.base.CharMatcher
        void setBits(java.util.BitSet table) {
            java.util.BitSet tmp1 = new java.util.BitSet();
            this.first.setBits(tmp1);
            java.util.BitSet tmp2 = new java.util.BitSet();
            this.second.setBits(tmp2);
            tmp1.and(tmp2);
            table.or(tmp1);
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.first);
            java.lang.String strValueOf2 = java.lang.String.valueOf(this.second);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 19 + java.lang.String.valueOf(strValueOf2).length()).append("CharMatcher.and(").append(strValueOf).append(", ").append(strValueOf2).append(")").toString();
        }
    }

    private static final class Or extends com.google.common.base.CharMatcher {
        final com.google.common.base.CharMatcher first;
        final com.google.common.base.CharMatcher second;

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ boolean apply(java.lang.Character ch) {
            return super.apply(ch);
        }

        Or(com.google.common.base.CharMatcher a, com.google.common.base.CharMatcher b) {
            this.first = (com.google.common.base.CharMatcher) com.google.common.base.Preconditions.checkNotNull(a);
            this.second = (com.google.common.base.CharMatcher) com.google.common.base.Preconditions.checkNotNull(b);
        }

        @Override // com.google.common.base.CharMatcher
        void setBits(java.util.BitSet table) {
            this.first.setBits(table);
            this.second.setBits(table);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return this.first.matches(c) || this.second.matches(c);
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.first);
            java.lang.String strValueOf2 = java.lang.String.valueOf(this.second);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 18 + java.lang.String.valueOf(strValueOf2).length()).append("CharMatcher.or(").append(strValueOf).append(", ").append(strValueOf2).append(")").toString();
        }
    }

    private static final class Is extends com.google.common.base.CharMatcher.FastMatcher {
        private final char match;

        Is(char match) {
            this.match = match;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return c == this.match;
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String replaceFrom(java.lang.CharSequence sequence, char replacement) {
            return sequence.toString().replace(this.match, replacement);
        }

        @Override // com.google.common.base.CharMatcher
        public com.google.common.base.CharMatcher and(com.google.common.base.CharMatcher other) {
            return other.matches(this.match) ? this : none();
        }

        @Override // com.google.common.base.CharMatcher
        public com.google.common.base.CharMatcher or(com.google.common.base.CharMatcher other) {
            return other.matches(this.match) ? other : super.or(other);
        }

        @Override // com.google.common.base.CharMatcher.FastMatcher, com.google.common.base.CharMatcher
        public com.google.common.base.CharMatcher negate() {
            return isNot(this.match);
        }

        @Override // com.google.common.base.CharMatcher
        void setBits(java.util.BitSet table) {
            table.set(this.match);
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            java.lang.String strShowCharacter = com.google.common.base.CharMatcher.showCharacter(this.match);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strShowCharacter).length() + 18).append("CharMatcher.is('").append(strShowCharacter).append("')").toString();
        }
    }

    private static final class IsNot extends com.google.common.base.CharMatcher.FastMatcher {
        private final char match;

        IsNot(char match) {
            this.match = match;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return c != this.match;
        }

        @Override // com.google.common.base.CharMatcher
        public com.google.common.base.CharMatcher and(com.google.common.base.CharMatcher other) {
            return other.matches(this.match) ? super.and(other) : other;
        }

        @Override // com.google.common.base.CharMatcher
        public com.google.common.base.CharMatcher or(com.google.common.base.CharMatcher other) {
            return other.matches(this.match) ? any() : this;
        }

        @Override // com.google.common.base.CharMatcher
        void setBits(java.util.BitSet table) {
            table.set(0, this.match);
            table.set(this.match + 1, 65536);
        }

        @Override // com.google.common.base.CharMatcher.FastMatcher, com.google.common.base.CharMatcher
        public com.google.common.base.CharMatcher negate() {
            return is(this.match);
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            java.lang.String strShowCharacter = com.google.common.base.CharMatcher.showCharacter(this.match);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strShowCharacter).length() + 21).append("CharMatcher.isNot('").append(strShowCharacter).append("')").toString();
        }
    }

    private static com.google.common.base.CharMatcher.IsEither isEither(char c1, char c2) {
        return new com.google.common.base.CharMatcher.IsEither(c1, c2);
    }

    private static final class IsEither extends com.google.common.base.CharMatcher.FastMatcher {
        private final char match1;
        private final char match2;

        IsEither(char match1, char match2) {
            this.match1 = match1;
            this.match2 = match2;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return c == this.match1 || c == this.match2;
        }

        @Override // com.google.common.base.CharMatcher
        void setBits(java.util.BitSet table) {
            table.set(this.match1);
            table.set(this.match2);
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            java.lang.String strShowCharacter = com.google.common.base.CharMatcher.showCharacter(this.match1);
            java.lang.String strShowCharacter2 = com.google.common.base.CharMatcher.showCharacter(this.match2);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strShowCharacter).length() + 21 + java.lang.String.valueOf(strShowCharacter2).length()).append("CharMatcher.anyOf(\"").append(strShowCharacter).append(strShowCharacter2).append("\")").toString();
        }
    }

    private static final class AnyOf extends com.google.common.base.CharMatcher {
        private final char[] chars;

        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ boolean apply(java.lang.Character ch) {
            return super.apply(ch);
        }

        public AnyOf(java.lang.CharSequence chars) {
            char[] charArray = chars.toString().toCharArray();
            this.chars = charArray;
            java.util.Arrays.sort(charArray);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return java.util.Arrays.binarySearch(this.chars, c) >= 0;
        }

        @Override // com.google.common.base.CharMatcher
        void setBits(java.util.BitSet table) {
            for (char c : this.chars) {
                table.set(c);
            }
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            java.lang.StringBuilder description = new java.lang.StringBuilder("CharMatcher.anyOf(\"");
            for (char c : this.chars) {
                description.append(com.google.common.base.CharMatcher.showCharacter(c));
            }
            description.append("\")");
            return description.toString();
        }
    }

    private static final class InRange extends com.google.common.base.CharMatcher.FastMatcher {
        private final char endInclusive;
        private final char startInclusive;

        InRange(char startInclusive, char endInclusive) {
            com.google.common.base.Preconditions.checkArgument(endInclusive >= startInclusive);
            this.startInclusive = startInclusive;
            this.endInclusive = endInclusive;
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return this.startInclusive <= c && c <= this.endInclusive;
        }

        @Override // com.google.common.base.CharMatcher
        void setBits(java.util.BitSet table) {
            table.set(this.startInclusive, this.endInclusive + 1);
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            java.lang.String strShowCharacter = com.google.common.base.CharMatcher.showCharacter(this.startInclusive);
            java.lang.String strShowCharacter2 = com.google.common.base.CharMatcher.showCharacter(this.endInclusive);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strShowCharacter).length() + 27 + java.lang.String.valueOf(strShowCharacter2).length()).append("CharMatcher.inRange('").append(strShowCharacter).append("', '").append(strShowCharacter2).append("')").toString();
        }
    }

    private static final class ForPredicate extends com.google.common.base.CharMatcher {
        private final com.google.common.base.Predicate<? super java.lang.Character> predicate;

        ForPredicate(com.google.common.base.Predicate<? super java.lang.Character> predicate) {
            this.predicate = (com.google.common.base.Predicate) com.google.common.base.Preconditions.checkNotNull(predicate);
        }

        @Override // com.google.common.base.CharMatcher
        public boolean matches(char c) {
            return this.predicate.apply(java.lang.Character.valueOf(c));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.common.base.CharMatcher, com.google.common.base.Predicate
        public boolean apply(java.lang.Character character) {
            return this.predicate.apply(com.google.common.base.Preconditions.checkNotNull(character));
        }

        @Override // com.google.common.base.CharMatcher
        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.predicate);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 26).append("CharMatcher.forPredicate(").append(strValueOf).append(")").toString();
        }
    }
}
