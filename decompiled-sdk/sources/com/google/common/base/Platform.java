package com.google.common.base;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class Platform {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(com.google.common.base.Platform.class.getName());
    private static final com.google.common.base.PatternCompiler patternCompiler = loadPatternCompiler();

    private Platform() {
    }

    static long systemNanoTime() {
        return java.lang.System.nanoTime();
    }

    static com.google.common.base.CharMatcher precomputeCharMatcher(com.google.common.base.CharMatcher matcher) {
        return matcher.precomputedInternal();
    }

    static <T extends java.lang.Enum<T>> com.google.common.base.Optional<T> getEnumIfPresent(java.lang.Class<T> enumClass, java.lang.String value) {
        java.lang.ref.WeakReference<? extends java.lang.Enum<?>> ref = com.google.common.base.Enums.getEnumConstants(enumClass).get(value);
        return ref == null ? com.google.common.base.Optional.absent() : com.google.common.base.Optional.of(enumClass.cast(ref.get()));
    }

    static java.lang.String formatCompact4Digits(double value) {
        return java.lang.String.format(java.util.Locale.ROOT, "%.4g", java.lang.Double.valueOf(value));
    }

    static boolean stringIsNullOrEmpty(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String string) {
        return string == null || string.isEmpty();
    }

    static java.lang.String nullToEmpty(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String string) {
        return string == null ? com.share.connect.ShareLinkService.ACTION_INIT_SERVICE : string;
    }

    static java.lang.String emptyToNull(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String string) {
        if (stringIsNullOrEmpty(string)) {
            return null;
        }
        return string;
    }

    static com.google.common.base.CommonPattern compilePattern(java.lang.String pattern) {
        com.google.common.base.Preconditions.checkNotNull(pattern);
        return patternCompiler.compile(pattern);
    }

    static boolean patternCompilerIsPcreLike() {
        return patternCompiler.isPcreLike();
    }

    private static com.google.common.base.PatternCompiler loadPatternCompiler() {
        return new com.google.common.base.Platform.JdkPatternCompiler();
    }

    private static void logPatternCompilerError(java.util.ServiceConfigurationError e) {
        logger.log(java.util.logging.Level.WARNING, "Error loading regex compiler, falling back to next option", (java.lang.Throwable) e);
    }

    private static final class JdkPatternCompiler implements com.google.common.base.PatternCompiler {
        private JdkPatternCompiler() {
        }

        @Override // com.google.common.base.PatternCompiler
        public com.google.common.base.CommonPattern compile(java.lang.String pattern) {
            return new com.google.common.base.JdkPattern(java.util.regex.Pattern.compile(pattern));
        }

        @Override // com.google.common.base.PatternCompiler
        public boolean isPcreLike() {
            return true;
        }
    }

    static void checkGwtRpcEnabled() {
    }
}
