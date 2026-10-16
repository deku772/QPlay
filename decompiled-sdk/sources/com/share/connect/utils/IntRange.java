package com.share.connect.utils;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class IntRange {
    private int mEnd;
    private int mStart;

    private IntRange(int start, int end) {
        this.mStart = start;
        this.mEnd = end;
    }

    public static com.share.connect.utils.IntRange of(int start, int end) {
        if (end <= start) {
            throw new java.lang.IllegalArgumentException("The end integer must greater than the start integer.");
        }
        return new com.share.connect.utils.IntRange(start, end);
    }

    public boolean contains(int value) {
        return this.mStart <= value && value < this.mEnd;
    }
}
