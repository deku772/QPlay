package com.google.common.base;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Strings {
    private Strings() {
    }

    public static java.lang.String nullToEmpty(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String string) {
        return com.google.common.base.Platform.nullToEmpty(string);
    }

    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public static java.lang.String emptyToNull(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String string) {
        return com.google.common.base.Platform.emptyToNull(string);
    }

    public static boolean isNullOrEmpty(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String string) {
        return com.google.common.base.Platform.stringIsNullOrEmpty(string);
    }

    public static java.lang.String padStart(java.lang.String string, int minLength, char padChar) {
        com.google.common.base.Preconditions.checkNotNull(string);
        if (string.length() >= minLength) {
            return string;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(minLength);
        for (int i = string.length(); i < minLength; i++) {
            sb.append(padChar);
        }
        sb.append(string);
        return sb.toString();
    }

    public static java.lang.String padEnd(java.lang.String string, int minLength, char padChar) {
        com.google.common.base.Preconditions.checkNotNull(string);
        if (string.length() >= minLength) {
            return string;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(minLength);
        sb.append(string);
        for (int i = string.length(); i < minLength; i++) {
            sb.append(padChar);
        }
        return sb.toString();
    }

    public static java.lang.String repeat(java.lang.String string, int count) {
        com.google.common.base.Preconditions.checkNotNull(string);
        if (count <= 1) {
            com.google.common.base.Preconditions.checkArgument(count >= 0, "invalid count: %s", count);
            return count == 0 ? com.share.connect.ShareLinkService.ACTION_INIT_SERVICE : string;
        }
        int len = string.length();
        long longSize = len * count;
        int size = (int) longSize;
        if (size != longSize) {
            throw new java.lang.ArrayIndexOutOfBoundsException(new java.lang.StringBuilder(51).append("Required array size too large: ").append(longSize).toString());
        }
        char[] array = new char[size];
        string.getChars(0, len, array, 0);
        int n = len;
        while (n < size - n) {
            java.lang.System.arraycopy(array, 0, array, n, n);
            n <<= 1;
        }
        java.lang.System.arraycopy(array, 0, array, n, size - n);
        return new java.lang.String(array);
    }

    public static java.lang.String commonPrefix(java.lang.CharSequence a, java.lang.CharSequence b) {
        com.google.common.base.Preconditions.checkNotNull(a);
        com.google.common.base.Preconditions.checkNotNull(b);
        int maxPrefixLength = java.lang.Math.min(a.length(), b.length());
        int p = 0;
        while (p < maxPrefixLength && a.charAt(p) == b.charAt(p)) {
            p++;
        }
        if (validSurrogatePairAt(a, p - 1) || validSurrogatePairAt(b, p - 1)) {
            p--;
        }
        return a.subSequence(0, p).toString();
    }

    public static java.lang.String commonSuffix(java.lang.CharSequence a, java.lang.CharSequence b) {
        com.google.common.base.Preconditions.checkNotNull(a);
        com.google.common.base.Preconditions.checkNotNull(b);
        int maxSuffixLength = java.lang.Math.min(a.length(), b.length());
        int s = 0;
        while (s < maxSuffixLength && a.charAt((a.length() - s) - 1) == b.charAt((b.length() - s) - 1)) {
            s++;
        }
        if (validSurrogatePairAt(a, (a.length() - s) - 1) || validSurrogatePairAt(b, (b.length() - s) - 1)) {
            s--;
        }
        return a.subSequence(a.length() - s, a.length()).toString();
    }

    static boolean validSurrogatePairAt(java.lang.CharSequence string, int index) {
        return index >= 0 && index <= string.length() + (-2) && java.lang.Character.isHighSurrogate(string.charAt(index)) && java.lang.Character.isLowSurrogate(string.charAt(index + 1));
    }

    public static java.lang.String lenientFormat(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String template, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object... args) {
        int placeholderStart;
        java.lang.String template2 = java.lang.String.valueOf(template);
        if (args == null) {
            args = new java.lang.Object[]{"(Object[])null"};
        } else {
            for (int i = 0; i < args.length; i++) {
                args[i] = lenientToString(args[i]);
            }
        }
        java.lang.StringBuilder builder = new java.lang.StringBuilder(template2.length() + (args.length * 16));
        int templateStart = 0;
        int i2 = 0;
        while (i2 < args.length && (placeholderStart = template2.indexOf("%s", templateStart)) != -1) {
            builder.append((java.lang.CharSequence) template2, templateStart, placeholderStart);
            builder.append(args[i2]);
            templateStart = placeholderStart + 2;
            i2++;
        }
        builder.append((java.lang.CharSequence) template2, templateStart, template2.length());
        if (i2 < args.length) {
            builder.append(" [");
            int i3 = i2 + 1;
            builder.append(args[i2]);
            while (true) {
                int i4 = i3;
                int i5 = args.length;
                if (i4 >= i5) {
                    break;
                }
                builder.append(", ");
                i3 = i4 + 1;
                builder.append(args[i4]);
            }
            builder.append(']');
        }
        return builder.toString();
    }

    private static java.lang.String lenientToString(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
        if (o == null) {
            return "null";
        }
        try {
            return o.toString();
        } catch (java.lang.Exception e) {
            java.lang.String name = o.getClass().getName();
            java.lang.String hexString = java.lang.Integer.toHexString(java.lang.System.identityHashCode(o));
            java.lang.String objectToString = new java.lang.StringBuilder(java.lang.String.valueOf(name).length() + 1 + java.lang.String.valueOf(hexString).length()).append(name).append('@').append(hexString).toString();
            java.util.logging.Logger logger = java.util.logging.Logger.getLogger("com.google.common.base.Strings");
            java.util.logging.Level level = java.util.logging.Level.WARNING;
            java.lang.String strValueOf = java.lang.String.valueOf(objectToString);
            logger.log(level, strValueOf.length() != 0 ? "Exception during lenientFormat for ".concat(strValueOf) : new java.lang.String("Exception during lenientFormat for "), (java.lang.Throwable) e);
            java.lang.String name2 = e.getClass().getName();
            return new java.lang.StringBuilder(java.lang.String.valueOf(objectToString).length() + 9 + java.lang.String.valueOf(name2).length()).append("<").append(objectToString).append(" threw ").append(name2).append(">").toString();
        }
    }
}
