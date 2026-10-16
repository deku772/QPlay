package com.google.thirdparty.publicsuffix;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class TrieParser {
    private static final com.google.common.base.Joiner PREFIX_JOINER = com.google.common.base.Joiner.on(com.share.connect.ShareLinkService.ACTION_INIT_SERVICE);

    TrieParser() {
    }

    static com.google.common.collect.ImmutableMap<java.lang.String, com.google.thirdparty.publicsuffix.PublicSuffixType> parseTrie(java.lang.CharSequence encoded) {
        com.google.common.collect.ImmutableMap.Builder<java.lang.String, com.google.thirdparty.publicsuffix.PublicSuffixType> builder = com.google.common.collect.ImmutableMap.builder();
        int encodedLen = encoded.length();
        int idx = 0;
        while (idx < encodedLen) {
            idx += doParseTrieToBuilder(com.google.common.collect.Lists.newLinkedList(), encoded, idx, builder);
        }
        return builder.build();
    }

    private static int doParseTrieToBuilder(java.util.List<java.lang.CharSequence> stack, java.lang.CharSequence encoded, int start, com.google.common.collect.ImmutableMap.Builder<java.lang.String, com.google.thirdparty.publicsuffix.PublicSuffixType> builder) {
        int encodedLen = encoded.length();
        int idx = start;
        char c = 0;
        while (idx < encodedLen && (c = encoded.charAt(idx)) != '&' && c != '?' && c != '!' && c != ':' && c != ',') {
            idx++;
        }
        stack.add(0, reverse(encoded.subSequence(start, idx)));
        if (c == '!' || c == '?' || c == ':' || c == ',') {
            java.lang.String domain = PREFIX_JOINER.join(stack);
            if (domain.length() > 0) {
                builder.put(domain, com.google.thirdparty.publicsuffix.PublicSuffixType.fromCode(c));
            }
        }
        int idx2 = idx + 1;
        if (c != '?' && c != ',') {
            while (idx2 < encodedLen) {
                idx2 += doParseTrieToBuilder(stack, encoded, idx2, builder);
                if (encoded.charAt(idx2) == '?' || encoded.charAt(idx2) == ',') {
                    idx2++;
                    break;
                }
            }
        }
        stack.remove(0);
        return idx2 - start;
    }

    private static java.lang.CharSequence reverse(java.lang.CharSequence s) {
        return new java.lang.StringBuilder(s).reverse();
    }
}
