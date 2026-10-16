package com.google.common.io;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface LineProcessor<T> {
    T getResult();

    boolean processLine(java.lang.String str) throws java.io.IOException;
}
