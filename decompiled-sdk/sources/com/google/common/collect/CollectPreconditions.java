package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class CollectPreconditions {
    CollectPreconditions() {
    }

    static void checkEntryNotNull(java.lang.Object key, java.lang.Object value) {
        if (key == null) {
            java.lang.String strValueOf = java.lang.String.valueOf(value);
            throw new java.lang.NullPointerException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 24).append("null key in entry: null=").append(strValueOf).toString());
        }
        if (value == null) {
            java.lang.String strValueOf2 = java.lang.String.valueOf(key);
            throw new java.lang.NullPointerException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf2).length() + 26).append("null value in entry: ").append(strValueOf2).append("=null").toString());
        }
    }

    static int checkNonnegative(int value, java.lang.String name) {
        if (value < 0) {
            throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(name).length() + 40).append(name).append(" cannot be negative but was: ").append(value).toString());
        }
        return value;
    }

    static long checkNonnegative(long value, java.lang.String name) {
        if (value < 0) {
            throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(name).length() + 49).append(name).append(" cannot be negative but was: ").append(value).toString());
        }
        return value;
    }

    static void checkPositive(int value, java.lang.String name) {
        if (value <= 0) {
            throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(name).length() + 38).append(name).append(" must be positive but was: ").append(value).toString());
        }
    }

    static void checkRemove(boolean canRemove) {
        com.google.common.base.Preconditions.checkState(canRemove, "no calls to next() since the last call to remove()");
    }
}
