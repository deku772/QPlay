package com.google.common.base;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Verify {
    public static void verify(boolean expression) {
        if (!expression) {
            throw new com.google.common.base.VerifyException();
        }
    }

    public static void verify(boolean expression, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String errorMessageTemplate, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object... errorMessageArgs) {
        if (!expression) {
            throw new com.google.common.base.VerifyException(com.google.common.base.Strings.lenientFormat(errorMessageTemplate, errorMessageArgs));
        }
    }

    public static void verify(boolean expression, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String errorMessageTemplate, char p1) {
        if (!expression) {
            throw new com.google.common.base.VerifyException(com.google.common.base.Strings.lenientFormat(errorMessageTemplate, java.lang.Character.valueOf(p1)));
        }
    }

    public static void verify(boolean expression, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String errorMessageTemplate, int p1) {
        if (!expression) {
            throw new com.google.common.base.VerifyException(com.google.common.base.Strings.lenientFormat(errorMessageTemplate, java.lang.Integer.valueOf(p1)));
        }
    }

    public static void verify(boolean expression, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String errorMessageTemplate, long p1) {
        if (!expression) {
            throw new com.google.common.base.VerifyException(com.google.common.base.Strings.lenientFormat(errorMessageTemplate, java.lang.Long.valueOf(p1)));
        }
    }

    public static void verify(boolean expression, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String errorMessageTemplate, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object p1) {
        if (!expression) {
            throw new com.google.common.base.VerifyException(com.google.common.base.Strings.lenientFormat(errorMessageTemplate, p1));
        }
    }

    public static void verify(boolean expression, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String errorMessageTemplate, char p1, char p2) {
        if (!expression) {
            throw new com.google.common.base.VerifyException(com.google.common.base.Strings.lenientFormat(errorMessageTemplate, java.lang.Character.valueOf(p1), java.lang.Character.valueOf(p2)));
        }
    }

    public static void verify(boolean expression, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String errorMessageTemplate, int p1, char p2) {
        if (!expression) {
            throw new com.google.common.base.VerifyException(com.google.common.base.Strings.lenientFormat(errorMessageTemplate, java.lang.Integer.valueOf(p1), java.lang.Character.valueOf(p2)));
        }
    }

    public static void verify(boolean expression, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String errorMessageTemplate, long p1, char p2) {
        if (!expression) {
            throw new com.google.common.base.VerifyException(com.google.common.base.Strings.lenientFormat(errorMessageTemplate, java.lang.Long.valueOf(p1), java.lang.Character.valueOf(p2)));
        }
    }

    public static void verify(boolean expression, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String errorMessageTemplate, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object p1, char p2) {
        if (!expression) {
            throw new com.google.common.base.VerifyException(com.google.common.base.Strings.lenientFormat(errorMessageTemplate, p1, java.lang.Character.valueOf(p2)));
        }
    }

    public static void verify(boolean expression, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String errorMessageTemplate, char p1, int p2) {
        if (!expression) {
            throw new com.google.common.base.VerifyException(com.google.common.base.Strings.lenientFormat(errorMessageTemplate, java.lang.Character.valueOf(p1), java.lang.Integer.valueOf(p2)));
        }
    }

    public static void verify(boolean expression, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String errorMessageTemplate, int p1, int p2) {
        if (!expression) {
            throw new com.google.common.base.VerifyException(com.google.common.base.Strings.lenientFormat(errorMessageTemplate, java.lang.Integer.valueOf(p1), java.lang.Integer.valueOf(p2)));
        }
    }

    public static void verify(boolean expression, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String errorMessageTemplate, long p1, int p2) {
        if (!expression) {
            throw new com.google.common.base.VerifyException(com.google.common.base.Strings.lenientFormat(errorMessageTemplate, java.lang.Long.valueOf(p1), java.lang.Integer.valueOf(p2)));
        }
    }

    public static void verify(boolean expression, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String errorMessageTemplate, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object p1, int p2) {
        if (!expression) {
            throw new com.google.common.base.VerifyException(com.google.common.base.Strings.lenientFormat(errorMessageTemplate, p1, java.lang.Integer.valueOf(p2)));
        }
    }

    public static void verify(boolean expression, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String errorMessageTemplate, char p1, long p2) {
        if (!expression) {
            throw new com.google.common.base.VerifyException(com.google.common.base.Strings.lenientFormat(errorMessageTemplate, java.lang.Character.valueOf(p1), java.lang.Long.valueOf(p2)));
        }
    }

    public static void verify(boolean expression, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String errorMessageTemplate, int p1, long p2) {
        if (!expression) {
            throw new com.google.common.base.VerifyException(com.google.common.base.Strings.lenientFormat(errorMessageTemplate, java.lang.Integer.valueOf(p1), java.lang.Long.valueOf(p2)));
        }
    }

    public static void verify(boolean expression, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String errorMessageTemplate, long p1, long p2) {
        if (!expression) {
            throw new com.google.common.base.VerifyException(com.google.common.base.Strings.lenientFormat(errorMessageTemplate, java.lang.Long.valueOf(p1), java.lang.Long.valueOf(p2)));
        }
    }

    public static void verify(boolean expression, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String errorMessageTemplate, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object p1, long p2) {
        if (!expression) {
            throw new com.google.common.base.VerifyException(com.google.common.base.Strings.lenientFormat(errorMessageTemplate, p1, java.lang.Long.valueOf(p2)));
        }
    }

    public static void verify(boolean expression, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String errorMessageTemplate, char p1, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object p2) {
        if (!expression) {
            throw new com.google.common.base.VerifyException(com.google.common.base.Strings.lenientFormat(errorMessageTemplate, java.lang.Character.valueOf(p1), p2));
        }
    }

    public static void verify(boolean expression, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String errorMessageTemplate, int p1, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object p2) {
        if (!expression) {
            throw new com.google.common.base.VerifyException(com.google.common.base.Strings.lenientFormat(errorMessageTemplate, java.lang.Integer.valueOf(p1), p2));
        }
    }

    public static void verify(boolean expression, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String errorMessageTemplate, long p1, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object p2) {
        if (!expression) {
            throw new com.google.common.base.VerifyException(com.google.common.base.Strings.lenientFormat(errorMessageTemplate, java.lang.Long.valueOf(p1), p2));
        }
    }

    public static void verify(boolean expression, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String errorMessageTemplate, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object p1, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object p2) {
        if (!expression) {
            throw new com.google.common.base.VerifyException(com.google.common.base.Strings.lenientFormat(errorMessageTemplate, p1, p2));
        }
    }

    public static void verify(boolean expression, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String errorMessageTemplate, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object p1, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object p2, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object p3) {
        if (!expression) {
            throw new com.google.common.base.VerifyException(com.google.common.base.Strings.lenientFormat(errorMessageTemplate, p1, p2, p3));
        }
    }

    public static void verify(boolean expression, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String errorMessageTemplate, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object p1, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object p2, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object p3, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object p4) {
        if (!expression) {
            throw new com.google.common.base.VerifyException(com.google.common.base.Strings.lenientFormat(errorMessageTemplate, p1, p2, p3, p4));
        }
    }

    public static <T> T verifyNotNull(@org.checkerframework.checker.nullness.compatqual.NullableDecl T t) {
        return (T) verifyNotNull(t, "expected a non-null reference", new java.lang.Object[0]);
    }

    public static <T> T verifyNotNull(@org.checkerframework.checker.nullness.compatqual.NullableDecl T reference, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.String errorMessageTemplate, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object... errorMessageArgs) {
        verify(reference != null, errorMessageTemplate, errorMessageArgs);
        return reference;
    }

    private Verify() {
    }
}
