package com.google.common.io;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
abstract class LineBuffer {
    private java.lang.StringBuilder line = new java.lang.StringBuilder();
    private boolean sawReturn;

    protected abstract void handleLine(java.lang.String str, java.lang.String str2) throws java.io.IOException;

    LineBuffer() {
    }

    protected void add(char[] cbuf, int off, int len) throws java.io.IOException {
        int pos = off;
        if (this.sawReturn && len > 0) {
            if (finishLine(cbuf[pos] == '\n')) {
                pos++;
            }
        }
        int start = pos;
        int end = off + len;
        while (pos < end) {
            char c = cbuf[pos];
            if (c == '\n') {
                this.line.append(cbuf, start, pos - start);
                finishLine(true);
                start = pos + 1;
            } else if (c == '\r') {
                this.line.append(cbuf, start, pos - start);
                this.sawReturn = true;
                if (pos + 1 < end) {
                    if (finishLine(cbuf[pos + 1] == '\n')) {
                        pos++;
                    }
                }
                start = pos + 1;
            }
            pos++;
        }
        this.line.append(cbuf, start, (off + len) - start);
    }

    private boolean finishLine(boolean sawNewline) throws java.io.IOException {
        java.lang.String separator = this.sawReturn ? sawNewline ? "\r\n" : "\r" : sawNewline ? "\n" : com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        handleLine(this.line.toString(), separator);
        this.line = new java.lang.StringBuilder();
        this.sawReturn = false;
        return sawNewline;
    }

    protected void finish() throws java.io.IOException {
        if (this.sawReturn || this.line.length() > 0) {
            finishLine(false);
        }
    }
}
