package com.google.gson.internal.bind.util;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class ISO8601Utils {
    private static final java.lang.String UTC_ID = "UTC";
    private static final java.util.TimeZone TIMEZONE_UTC = java.util.TimeZone.getTimeZone(UTC_ID);

    public static java.lang.String format(java.util.Date date) {
        return format(date, false, TIMEZONE_UTC);
    }

    public static java.lang.String format(java.util.Date date, boolean millis) {
        return format(date, millis, TIMEZONE_UTC);
    }

    public static java.lang.String format(java.util.Date date, boolean millis, java.util.TimeZone tz) {
        java.util.Calendar calendar = new java.util.GregorianCalendar(tz, java.util.Locale.US);
        calendar.setTime(date);
        int capacity = "yyyy-MM-ddThh:mm:ss".length();
        java.lang.StringBuilder formatted = new java.lang.StringBuilder(capacity + (millis ? ".sss".length() : 0) + (tz.getRawOffset() == 0 ? "Z" : "+hh:mm").length());
        padInt(formatted, calendar.get(1), "yyyy".length());
        formatted.append('-');
        padInt(formatted, calendar.get(2) + 1, "MM".length());
        formatted.append('-');
        padInt(formatted, calendar.get(5), "dd".length());
        formatted.append('T');
        padInt(formatted, calendar.get(11), "hh".length());
        formatted.append(':');
        padInt(formatted, calendar.get(12), "mm".length());
        formatted.append(':');
        padInt(formatted, calendar.get(13), "ss".length());
        if (millis) {
            formatted.append('.');
            padInt(formatted, calendar.get(14), "sss".length());
        }
        int offset = tz.getOffset(calendar.getTimeInMillis());
        if (offset != 0) {
            int hours = java.lang.Math.abs((offset / 60000) / 60);
            int minutes = java.lang.Math.abs((offset / 60000) % 60);
            formatted.append(offset >= 0 ? '+' : '-');
            padInt(formatted, hours, "hh".length());
            formatted.append(':');
            padInt(formatted, minutes, "mm".length());
        } else {
            formatted.append('Z');
        }
        return formatted.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f0 A[Catch: IllegalArgumentException -> 0x021a, NumberFormatException -> 0x021c, IndexOutOfBoundsException -> 0x021e, TryCatch #4 {IllegalArgumentException -> 0x021a, IndexOutOfBoundsException -> 0x021e, NumberFormatException -> 0x021c, blocks: (B:59:0x00ea, B:61:0x00f0, B:63:0x00fa, B:91:0x01dd, B:69:0x010e, B:70:0x012c, B:71:0x012d, B:75:0x014c, B:77:0x0159, B:89:0x01d8, B:80:0x0169, B:82:0x018b, B:85:0x01a0, B:86:0x01ca, B:74:0x0139, B:93:0x0210, B:94:0x0219), top: B:125:0x00ea }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0210 A[Catch: IllegalArgumentException -> 0x021a, NumberFormatException -> 0x021c, IndexOutOfBoundsException -> 0x021e, TryCatch #4 {IllegalArgumentException -> 0x021a, IndexOutOfBoundsException -> 0x021e, NumberFormatException -> 0x021c, blocks: (B:59:0x00ea, B:61:0x00f0, B:63:0x00fa, B:91:0x01dd, B:69:0x010e, B:70:0x012c, B:71:0x012d, B:75:0x014c, B:77:0x0159, B:89:0x01d8, B:80:0x0169, B:82:0x018b, B:85:0x01a0, B:86:0x01ca, B:74:0x0139, B:93:0x0210, B:94:0x0219), top: B:125:0x00ea }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Date parse(java.lang.String r22, java.text.ParsePosition r23) throws java.text.ParseException {
        /*
            Method dump skipped, instructions count: 673
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.util.ISO8601Utils.parse(java.lang.String, java.text.ParsePosition):java.util.Date");
    }

    private static boolean checkOffset(java.lang.String value, int offset, char expected) {
        return offset < value.length() && value.charAt(offset) == expected;
    }

    private static int parseInt(java.lang.String value, int beginIndex, int endIndex) throws java.lang.NumberFormatException {
        if (beginIndex < 0 || endIndex > value.length() || beginIndex > endIndex) {
            throw new java.lang.NumberFormatException(value);
        }
        int digit = beginIndex;
        int result = 0;
        if (digit < endIndex) {
            int i = digit + 1;
            int digit2 = java.lang.Character.digit(value.charAt(digit), 10);
            if (digit2 < 0) {
                throw new java.lang.NumberFormatException("Invalid number: " + value.substring(beginIndex, endIndex));
            }
            result = -digit2;
            digit = i;
        }
        while (digit < endIndex) {
            int i2 = digit + 1;
            int digit3 = java.lang.Character.digit(value.charAt(digit), 10);
            if (digit3 < 0) {
                throw new java.lang.NumberFormatException("Invalid number: " + value.substring(beginIndex, endIndex));
            }
            result = (result * 10) - digit3;
            digit = i2;
        }
        return -result;
    }

    private static void padInt(java.lang.StringBuilder buffer, int value, int length) {
        java.lang.String strValue = java.lang.Integer.toString(value);
        for (int i = length - strValue.length(); i > 0; i--) {
            buffer.append('0');
        }
        buffer.append(strValue);
    }

    private static int indexOfNonDigit(java.lang.String string, int offset) {
        for (int i = offset; i < string.length(); i++) {
            char c = string.charAt(i);
            if (c < '0' || c > '9') {
                return i;
            }
        }
        int i2 = string.length();
        return i2;
    }
}
