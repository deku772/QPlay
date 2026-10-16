package com.google.common.net;

@com.google.errorprone.annotations.Immutable
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class InternetDomainName {
    private static final com.google.common.base.CharMatcher DASH_MATCHER;
    private static final com.google.common.base.CharMatcher DIGIT_MATCHER;
    private static final com.google.common.base.CharMatcher LETTER_MATCHER;
    private static final int MAX_DOMAIN_PART_LENGTH = 63;
    private static final int MAX_LENGTH = 253;
    private static final int MAX_PARTS = 127;
    private static final int NO_SUFFIX_FOUND = -1;
    private static final com.google.common.base.CharMatcher PART_CHAR_MATCHER;
    private final java.lang.String name;
    private final com.google.common.collect.ImmutableList<java.lang.String> parts;
    private final int publicSuffixIndex;
    private final int registrySuffixIndex;
    private static final com.google.common.base.CharMatcher DOTS_MATCHER = com.google.common.base.CharMatcher.anyOf(".。．｡");
    private static final com.google.common.base.Splitter DOT_SPLITTER = com.google.common.base.Splitter.on('.');
    private static final com.google.common.base.Joiner DOT_JOINER = com.google.common.base.Joiner.on('.');

    static {
        com.google.common.base.CharMatcher charMatcherAnyOf = com.google.common.base.CharMatcher.anyOf("-_");
        DASH_MATCHER = charMatcherAnyOf;
        com.google.common.base.CharMatcher charMatcherInRange = com.google.common.base.CharMatcher.inRange('0', '9');
        DIGIT_MATCHER = charMatcherInRange;
        com.google.common.base.CharMatcher charMatcherOr = com.google.common.base.CharMatcher.inRange('a', 'z').or(com.google.common.base.CharMatcher.inRange('A', 'Z'));
        LETTER_MATCHER = charMatcherOr;
        PART_CHAR_MATCHER = charMatcherInRange.or(charMatcherOr).or(charMatcherAnyOf);
    }

    InternetDomainName(java.lang.String name) {
        java.lang.String name2 = com.google.common.base.Ascii.toLowerCase(DOTS_MATCHER.replaceFrom((java.lang.CharSequence) name, '.'));
        name2 = name2.endsWith(".") ? name2.substring(0, name2.length() - 1) : name2;
        com.google.common.base.Preconditions.checkArgument(name2.length() <= MAX_LENGTH, "Domain name too long: '%s':", name2);
        this.name = name2;
        com.google.common.collect.ImmutableList<java.lang.String> immutableListCopyOf = com.google.common.collect.ImmutableList.copyOf(DOT_SPLITTER.split(name2));
        this.parts = immutableListCopyOf;
        com.google.common.base.Preconditions.checkArgument(immutableListCopyOf.size() <= MAX_PARTS, "Domain has too many parts: '%s'", name2);
        com.google.common.base.Preconditions.checkArgument(validateSyntax(immutableListCopyOf), "Not a valid domain name: '%s'", name2);
        this.publicSuffixIndex = findSuffixOfType(com.google.common.base.Optional.absent());
        this.registrySuffixIndex = findSuffixOfType(com.google.common.base.Optional.of(com.google.thirdparty.publicsuffix.PublicSuffixType.REGISTRY));
    }

    private int findSuffixOfType(com.google.common.base.Optional<com.google.thirdparty.publicsuffix.PublicSuffixType> desiredType) {
        int partsSize = this.parts.size();
        for (int i = 0; i < partsSize; i++) {
            java.lang.String ancestorName = DOT_JOINER.join(this.parts.subList(i, partsSize));
            if (matchesType(desiredType, com.google.common.base.Optional.fromNullable(com.google.thirdparty.publicsuffix.PublicSuffixPatterns.EXACT.get(ancestorName)))) {
                return i;
            }
            if (com.google.thirdparty.publicsuffix.PublicSuffixPatterns.EXCLUDED.containsKey(ancestorName)) {
                return i + 1;
            }
            if (matchesWildcardSuffixType(desiredType, ancestorName)) {
                return i;
            }
        }
        return -1;
    }

    public static com.google.common.net.InternetDomainName from(java.lang.String domain) {
        return new com.google.common.net.InternetDomainName((java.lang.String) com.google.common.base.Preconditions.checkNotNull(domain));
    }

    private static boolean validateSyntax(java.util.List<java.lang.String> parts) {
        int lastIndex = parts.size() - 1;
        if (!validatePart(parts.get(lastIndex), true)) {
            return false;
        }
        for (int i = 0; i < lastIndex; i++) {
            java.lang.String part = parts.get(i);
            if (!validatePart(part, false)) {
                return false;
            }
        }
        return true;
    }

    private static boolean validatePart(java.lang.String part, boolean isFinalPart) {
        if (part.length() < 1 || part.length() > 63) {
            return false;
        }
        java.lang.String asciiChars = com.google.common.base.CharMatcher.ascii().retainFrom(part);
        if (!PART_CHAR_MATCHER.matchesAllOf(asciiChars)) {
            return false;
        }
        com.google.common.base.CharMatcher charMatcher = DASH_MATCHER;
        if (charMatcher.matches(part.charAt(0)) || charMatcher.matches(part.charAt(part.length() - 1))) {
            return false;
        }
        return (isFinalPart && DIGIT_MATCHER.matches(part.charAt(0))) ? false : true;
    }

    public com.google.common.collect.ImmutableList<java.lang.String> parts() {
        return this.parts;
    }

    public boolean isPublicSuffix() {
        return this.publicSuffixIndex == 0;
    }

    public boolean hasPublicSuffix() {
        return this.publicSuffixIndex != -1;
    }

    public com.google.common.net.InternetDomainName publicSuffix() {
        if (hasPublicSuffix()) {
            return ancestor(this.publicSuffixIndex);
        }
        return null;
    }

    public boolean isUnderPublicSuffix() {
        return this.publicSuffixIndex > 0;
    }

    public boolean isTopPrivateDomain() {
        return this.publicSuffixIndex == 1;
    }

    public com.google.common.net.InternetDomainName topPrivateDomain() {
        if (isTopPrivateDomain()) {
            return this;
        }
        com.google.common.base.Preconditions.checkState(isUnderPublicSuffix(), "Not under a public suffix: %s", this.name);
        return ancestor(this.publicSuffixIndex - 1);
    }

    public boolean isRegistrySuffix() {
        return this.registrySuffixIndex == 0;
    }

    public boolean hasRegistrySuffix() {
        return this.registrySuffixIndex != -1;
    }

    public com.google.common.net.InternetDomainName registrySuffix() {
        if (hasRegistrySuffix()) {
            return ancestor(this.registrySuffixIndex);
        }
        return null;
    }

    public boolean isUnderRegistrySuffix() {
        return this.registrySuffixIndex > 0;
    }

    public boolean isTopDomainUnderRegistrySuffix() {
        return this.registrySuffixIndex == 1;
    }

    public com.google.common.net.InternetDomainName topDomainUnderRegistrySuffix() {
        if (isTopDomainUnderRegistrySuffix()) {
            return this;
        }
        com.google.common.base.Preconditions.checkState(isUnderRegistrySuffix(), "Not under a registry suffix: %s", this.name);
        return ancestor(this.registrySuffixIndex - 1);
    }

    public boolean hasParent() {
        return this.parts.size() > 1;
    }

    public com.google.common.net.InternetDomainName parent() {
        com.google.common.base.Preconditions.checkState(hasParent(), "Domain '%s' has no parent", this.name);
        return ancestor(1);
    }

    private com.google.common.net.InternetDomainName ancestor(int levels) {
        com.google.common.base.Joiner joiner = DOT_JOINER;
        com.google.common.collect.ImmutableList<java.lang.String> immutableList = this.parts;
        return from(joiner.join(immutableList.subList(levels, immutableList.size())));
    }

    public com.google.common.net.InternetDomainName child(java.lang.String leftParts) {
        java.lang.String str = (java.lang.String) com.google.common.base.Preconditions.checkNotNull(leftParts);
        java.lang.String str2 = this.name;
        return from(new java.lang.StringBuilder(java.lang.String.valueOf(str).length() + 1 + java.lang.String.valueOf(str2).length()).append(str).append(".").append(str2).toString());
    }

    public static boolean isValid(java.lang.String name) {
        try {
            from(name);
            return true;
        } catch (java.lang.IllegalArgumentException e) {
            return false;
        }
    }

    private static boolean matchesWildcardSuffixType(com.google.common.base.Optional<com.google.thirdparty.publicsuffix.PublicSuffixType> desiredType, java.lang.String domain) {
        java.util.List<java.lang.String> pieces = DOT_SPLITTER.limit(2).splitToList(domain);
        return pieces.size() == 2 && matchesType(desiredType, com.google.common.base.Optional.fromNullable(com.google.thirdparty.publicsuffix.PublicSuffixPatterns.UNDER.get(pieces.get(1))));
    }

    private static boolean matchesType(com.google.common.base.Optional<com.google.thirdparty.publicsuffix.PublicSuffixType> desiredType, com.google.common.base.Optional<com.google.thirdparty.publicsuffix.PublicSuffixType> actualType) {
        return desiredType.isPresent() ? desiredType.equals(actualType) : actualType.isPresent();
    }

    public java.lang.String toString() {
        return this.name;
    }

    public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof com.google.common.net.InternetDomainName) {
            com.google.common.net.InternetDomainName that = (com.google.common.net.InternetDomainName) object;
            return this.name.equals(that.name);
        }
        return false;
    }

    public int hashCode() {
        return this.name.hashCode();
    }
}
