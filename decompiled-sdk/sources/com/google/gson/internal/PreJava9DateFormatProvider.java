package com.google.gson.internal;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class PreJava9DateFormatProvider {
    public static java.text.DateFormat getUSDateFormat(int style) {
        return new java.text.SimpleDateFormat(getDateFormatPattern(style), java.util.Locale.US);
    }

    public static java.text.DateFormat getUSDateTimeFormat(int dateStyle, int timeStyle) {
        java.lang.String pattern = getDatePartOfDateTimePattern(dateStyle) + " " + getTimePartOfDateTimePattern(timeStyle);
        return new java.text.SimpleDateFormat(pattern, java.util.Locale.US);
    }

    private static java.lang.String getDateFormatPattern(int style) {
        if (style == 0) {
            return "EEEE, MMMM d, y";
        }
        if (style == 1) {
            return "MMMM d, y";
        }
        if (style == 2) {
            return "MMM d, y";
        }
        if (style == 3) {
            return "M/d/yy";
        }
        throw new java.lang.IllegalArgumentException("Unknown DateFormat style: " + style);
    }

    private static java.lang.String getDatePartOfDateTimePattern(int dateStyle) {
        if (dateStyle == 0) {
            return "EEEE, MMMM d, yyyy";
        }
        if (dateStyle == 1) {
            return "MMMM d, yyyy";
        }
        if (dateStyle == 2) {
            return "MMM d, yyyy";
        }
        if (dateStyle == 3) {
            return "M/d/yy";
        }
        throw new java.lang.IllegalArgumentException("Unknown DateFormat style: " + dateStyle);
    }

    private static java.lang.String getTimePartOfDateTimePattern(int timeStyle) {
        if (timeStyle == 0 || timeStyle == 1) {
            return "h:mm:ss a z";
        }
        if (timeStyle == 2) {
            return "h:mm:ss a";
        }
        if (timeStyle == 3) {
            return "h:mm a";
        }
        throw new java.lang.IllegalArgumentException("Unknown DateFormat style: " + timeStyle);
    }
}
