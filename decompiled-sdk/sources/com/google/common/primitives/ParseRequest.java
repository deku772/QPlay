package com.google.common.primitives;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
final class ParseRequest {
    final int radix;
    final java.lang.String rawValue;

    private ParseRequest(java.lang.String rawValue, int radix) {
        this.rawValue = rawValue;
        this.radix = radix;
    }

    static com.google.common.primitives.ParseRequest fromString(java.lang.String stringValue) {
        java.lang.String rawValue;
        int radix;
        if (stringValue.length() == 0) {
            throw new java.lang.NumberFormatException("empty string");
        }
        char firstChar = stringValue.charAt(0);
        if (stringValue.startsWith("0x") || stringValue.startsWith("0X")) {
            rawValue = stringValue.substring(2);
            radix = 16;
        } else if (firstChar == '#') {
            rawValue = stringValue.substring(1);
            radix = 16;
        } else if (firstChar == '0' && stringValue.length() > 1) {
            rawValue = stringValue.substring(1);
            radix = 8;
        } else {
            rawValue = stringValue;
            radix = 10;
        }
        return new com.google.common.primitives.ParseRequest(rawValue, radix);
    }
}
