package com.ucar.protocol.log;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface ProtocolLogger {
    public static final int DEBUG = 3;
    public static final int ERROR = 6;
    public static final int INFO = 4;
    public static final int VERBOSE = 2;
    public static final int WARN = 5;

    void d(java.lang.String str, java.lang.String str2);

    void e(java.lang.String str, java.lang.String str2);

    void e(java.lang.String str, java.lang.String str2, java.lang.Throwable th);

    void i(java.lang.String str, java.lang.String str2);

    boolean isDebugEnable();

    void setDebug(boolean z);

    void setLevel(int i);

    void v(java.lang.String str, java.lang.String str2);

    void w(java.lang.String str, java.lang.String str2);

    void w(java.lang.String str, java.lang.String str2, java.lang.Throwable th);
}
