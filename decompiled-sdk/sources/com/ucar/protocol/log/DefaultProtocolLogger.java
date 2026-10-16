package com.ucar.protocol.log;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class DefaultProtocolLogger implements com.ucar.protocol.log.ProtocolLogger {
    private int mLevel = 4;
    private boolean mDebug = false;

    @Override // com.ucar.protocol.log.ProtocolLogger
    public void v(java.lang.String tag, java.lang.String msg) {
        if (this.mLevel > 2) {
            return;
        }
        message(tag, msg, "V");
    }

    @Override // com.ucar.protocol.log.ProtocolLogger
    public void d(java.lang.String tag, java.lang.String msg) {
        if (this.mLevel > 3) {
            return;
        }
        message(tag, msg, "D");
    }

    @Override // com.ucar.protocol.log.ProtocolLogger
    public void i(java.lang.String tag, java.lang.String msg) {
        if (this.mLevel > 4) {
            return;
        }
        message(tag, msg, "I");
    }

    @Override // com.ucar.protocol.log.ProtocolLogger
    public void w(java.lang.String tag, java.lang.String msg) {
        if (this.mLevel > 5) {
            return;
        }
        message(tag, msg, "W");
    }

    @Override // com.ucar.protocol.log.ProtocolLogger
    public void w(java.lang.String tag, java.lang.String msg, java.lang.Throwable e) {
        if (this.mLevel > 5) {
            return;
        }
        message(tag, msg, "W");
        printStackTrace(e, tag, "W");
    }

    @Override // com.ucar.protocol.log.ProtocolLogger
    public void e(java.lang.String tag, java.lang.String msg) {
        if (this.mLevel > 6) {
            return;
        }
        message(tag, msg, "E");
    }

    @Override // com.ucar.protocol.log.ProtocolLogger
    public void e(java.lang.String tag, java.lang.String msg, java.lang.Throwable e) {
        if (this.mLevel > 6) {
            return;
        }
        message(tag, msg, "E");
        printStackTrace(e, tag, "E");
    }

    private synchronized void printStackTrace(java.lang.Throwable throwable, java.lang.String tag, java.lang.String level) {
        if (throwable == null) {
            return;
        }
        java.lang.StackTraceElement[] stackTrace = throwable.getStackTrace();
        java.io.PrintStream s = java.lang.System.out;
        if (level.equals("E")) {
            s = java.lang.System.err;
        }
        long tid = java.lang.Thread.currentThread().getId();
        java.lang.String tName = java.lang.Thread.currentThread().getName();
        s.println(java.lang.System.currentTimeMillis() + " " + tid + " " + level + "/" + tag + "(" + tName + "): " + throwable.toString());
        for (java.lang.StackTraceElement stackTraceElement : stackTrace) {
            s.println(java.lang.System.currentTimeMillis() + " " + tid + " " + level + "/" + tag + "(" + tName + "): \tat " + stackTraceElement.toString());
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

    private synchronized void message(java.lang.String tag, java.lang.String msg, java.lang.String level) {
        java.lang.String[] split = msg.split("\n");
        for (java.lang.String s : split) {
            java.lang.System.out.println(java.lang.System.currentTimeMillis() + " " + java.lang.Thread.currentThread().getId() + " " + level + "/" + tag + "(" + java.lang.Thread.currentThread().getName() + "): " + s);
        }
    }
}
