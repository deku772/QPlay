package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class TextFormatParseLocation {
    public static final com.google.crypto.tink.shaded.protobuf.TextFormatParseLocation EMPTY = new com.google.crypto.tink.shaded.protobuf.TextFormatParseLocation(-1, -1);
    private final int column;
    private final int line;

    static com.google.crypto.tink.shaded.protobuf.TextFormatParseLocation create(int line, int column) {
        if (line == -1 && column == -1) {
            return EMPTY;
        }
        if (line < 0 || column < 0) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format("line and column values must be >= 0: line %d, column: %d", java.lang.Integer.valueOf(line), java.lang.Integer.valueOf(column)));
        }
        return new com.google.crypto.tink.shaded.protobuf.TextFormatParseLocation(line, column);
    }

    private TextFormatParseLocation(int line, int column) {
        this.line = line;
        this.column = column;
    }

    public int getLine() {
        return this.line;
    }

    public int getColumn() {
        return this.column;
    }

    public java.lang.String toString() {
        return java.lang.String.format("ParseLocation{line=%d, column=%d}", java.lang.Integer.valueOf(this.line), java.lang.Integer.valueOf(this.column));
    }

    public boolean equals(java.lang.Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof com.google.crypto.tink.shaded.protobuf.TextFormatParseLocation)) {
            return false;
        }
        com.google.crypto.tink.shaded.protobuf.TextFormatParseLocation that = (com.google.crypto.tink.shaded.protobuf.TextFormatParseLocation) o;
        return this.line == that.getLine() && this.column == that.getColumn();
    }

    public int hashCode() {
        int[] values = {this.line, this.column};
        return java.util.Arrays.hashCode(values);
    }
}
