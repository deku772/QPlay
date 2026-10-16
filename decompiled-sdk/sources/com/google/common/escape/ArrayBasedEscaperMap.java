package com.google.common.escape;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class ArrayBasedEscaperMap {
    private static final char[][] EMPTY_REPLACEMENT_ARRAY = (char[][]) java.lang.reflect.Array.newInstance((java.lang.Class<?>) char.class, 0, 0);
    private final char[][] replacementArray;

    public static com.google.common.escape.ArrayBasedEscaperMap create(java.util.Map<java.lang.Character, java.lang.String> replacements) {
        return new com.google.common.escape.ArrayBasedEscaperMap(createReplacementArray(replacements));
    }

    private ArrayBasedEscaperMap(char[][] replacementArray) {
        this.replacementArray = replacementArray;
    }

    char[][] getReplacementArray() {
        return this.replacementArray;
    }

    static char[][] createReplacementArray(java.util.Map<java.lang.Character, java.lang.String> map) {
        com.google.common.base.Preconditions.checkNotNull(map);
        if (map.isEmpty()) {
            return EMPTY_REPLACEMENT_ARRAY;
        }
        char max = ((java.lang.Character) java.util.Collections.max(map.keySet())).charValue();
        char[][] replacements = new char[max + 1][];
        java.util.Iterator<java.lang.Character> it = map.keySet().iterator();
        while (it.hasNext()) {
            char c = it.next().charValue();
            replacements[c] = map.get(java.lang.Character.valueOf(c)).toCharArray();
        }
        return replacements;
    }
}
