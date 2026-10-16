package com.ucar.protocol.log;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class AndroidProtocolLogger implements com.ucar.protocol.log.ProtocolLogger {
    private static final java.lang.String TAG = "UCarProtocol";
    private int mLevel = 4;
    private boolean mDebug = false;

    @Override // com.ucar.protocol.log.ProtocolLogger
    public void v(java.lang.String tag, java.lang.String msg) {
        if (this.mLevel > 2) {
            return;
        }
        android.util.Log.v(TAG, tag + "(" + java.lang.Thread.currentThread().getName() + "): " + msg);
    }

    @Override // com.ucar.protocol.log.ProtocolLogger
    public void d(java.lang.String tag, java.lang.String msg) {
        if (this.mLevel > 3) {
            return;
        }
        android.util.Log.d(TAG, tag + "(" + java.lang.Thread.currentThread().getName() + "): " + msg);
    }

    @Override // com.ucar.protocol.log.ProtocolLogger
    public void i(java.lang.String tag, java.lang.String msg) {
        if (this.mLevel > 4) {
            return;
        }
        android.util.Log.i(TAG, tag + "(" + java.lang.Thread.currentThread().getName() + "): " + msg);
    }

    @Override // com.ucar.protocol.log.ProtocolLogger
    public void w(java.lang.String tag, java.lang.String msg) {
        if (this.mLevel > 5) {
            return;
        }
        android.util.Log.w(TAG, tag + "(" + java.lang.Thread.currentThread().getName() + "): " + msg);
    }

    @Override // com.ucar.protocol.log.ProtocolLogger
    public void w(java.lang.String tag, java.lang.String msg, java.lang.Throwable e) {
        if (this.mLevel > 5) {
            return;
        }
        if (e == null) {
            android.util.Log.w(TAG, tag + "(" + java.lang.Thread.currentThread().getName() + "): " + msg);
        } else {
            android.util.Log.w(TAG, tag + "(" + java.lang.Thread.currentThread().getName() + "): " + msg, e);
        }
    }

    @Override // com.ucar.protocol.log.ProtocolLogger
    public void e(java.lang.String tag, java.lang.String msg) {
        if (this.mLevel > 6) {
            return;
        }
        android.util.Log.e(TAG, tag + "(" + java.lang.Thread.currentThread().getName() + "): " + msg);
    }

    @Override // com.ucar.protocol.log.ProtocolLogger
    public void e(java.lang.String tag, java.lang.String msg, java.lang.Throwable e) {
        if (this.mLevel > 6) {
            return;
        }
        if (e == null) {
            android.util.Log.e(TAG, tag + "(" + java.lang.Thread.currentThread().getName() + "): " + msg);
        } else {
            android.util.Log.e(TAG, tag + "(" + java.lang.Thread.currentThread().getName() + "): " + msg, e);
        }
    }

    @Override // com.ucar.protocol.log.ProtocolLogger
    public void setLevel(int level) {
        if (level > 6) {
            this.mLevel = 6;
        }
        if (level < 2) {
            this.mLevel = 2;
        }
        this.mLevel = level;
    }

    @Override // com.ucar.protocol.log.ProtocolLogger
    public boolean isDebugEnable() {
        return this.mDebug;
    }

    @Override // com.ucar.protocol.log.ProtocolLogger
    public void setDebug(boolean debug) {
        if (debug) {
            this.mDebug = true;
            this.mLevel = 2;
        } else {
            this.mDebug = false;
            this.mLevel = 4;
        }
    }
}
