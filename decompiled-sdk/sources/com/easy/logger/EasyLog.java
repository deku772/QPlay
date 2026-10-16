package com.easy.logger;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class EasyLog {
    public static final int ALL = 0;
    public static final int ASSERT = 7;
    public static final int DEBUG = 3;
    public static final int ERROR = 6;
    public static final int INFO = 4;
    public static final int VERBOSE = 2;
    public static final int WARN = 5;
    private static java.lang.String PREFIX = "easylog_";
    private static int level = 0;

    public interface LazyPrintFunction {
        java.lang.String lazyPrint();
    }

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface LogLevel {
    }

    public static void setPrefix(@androidx.annotation.NonNull java.lang.String prefix) {
        if (android.text.TextUtils.isEmpty(prefix)) {
            prefix = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        }
        PREFIX = prefix;
    }

    public static void setLevel(int level2) {
        level = level2;
    }

    public static void v(@androidx.annotation.NonNull java.lang.String tag, java.lang.String message) {
        if (level <= 2) {
            android.util.Log.v(PREFIX + tag, message);
        }
    }

    public static void v(@androidx.annotation.NonNull java.lang.String tag, java.lang.String message, java.lang.Throwable t) {
        if (level <= 2) {
            android.util.Log.v(PREFIX + tag, message, t);
        }
    }

    public static void d(@androidx.annotation.NonNull java.lang.String tag, java.lang.String message) {
        if (level <= 3) {
            android.util.Log.i(PREFIX + tag, message);
        }
    }

    public static void d(@androidx.annotation.NonNull java.lang.String tag, com.easy.logger.EasyLog.LazyPrintFunction function) {
        if (level <= 3) {
            android.util.Log.i(PREFIX + tag, function.lazyPrint());
        }
    }

    public static void d(@androidx.annotation.NonNull java.lang.String tag, java.lang.String message, java.lang.Throwable t) {
        if (level <= 3) {
            android.util.Log.i(PREFIX + tag, message, t);
        }
    }

    public static void i(java.lang.String tag, java.lang.String message) {
        if (level <= 4) {
            android.util.Log.i(PREFIX + tag, message);
        }
    }

    public static void i(java.lang.String tag, java.lang.String message, java.lang.Throwable t) {
        if (level <= 4) {
            android.util.Log.i(PREFIX + tag, message, t);
        }
    }

    public static void w(java.lang.String tag, java.lang.String message) {
        if (level <= 5) {
            android.util.Log.w(PREFIX + tag, message);
        }
    }

    public static void w(java.lang.String tag, java.lang.String message, java.lang.Throwable t) {
        if (level <= 5) {
            android.util.Log.w(PREFIX + tag, message, t);
        }
    }

    public static void e(java.lang.String tag, java.lang.String message) {
        if (level <= 6) {
            android.util.Log.e(PREFIX + tag, message);
        }
    }

    public static void e(java.lang.String tag, java.lang.String message, java.lang.Throwable t) {
        if (level <= 6) {
            android.util.Log.e(PREFIX + tag, message, t);
        }
    }
}
