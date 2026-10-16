package com.google.common.io;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class PatternFilenameFilter implements java.io.FilenameFilter {
    private final java.util.regex.Pattern pattern;

    public PatternFilenameFilter(java.lang.String patternStr) {
        this(java.util.regex.Pattern.compile(patternStr));
    }

    public PatternFilenameFilter(java.util.regex.Pattern pattern) {
        this.pattern = (java.util.regex.Pattern) com.google.common.base.Preconditions.checkNotNull(pattern);
    }

    @Override // java.io.FilenameFilter
    public boolean accept(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.io.File dir, java.lang.String fileName) {
        return this.pattern.matcher(fileName).matches();
    }
}
