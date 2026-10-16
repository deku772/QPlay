package com.ucar.protocol.channel;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface FutureCallback<T> {
    void completed(T t);

    T convertMessage(com.ucar.protocol.UCarMessage uCarMessage);

    void failed(java.lang.Exception exc);
}
