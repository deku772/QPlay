package com.ucar.protocol.channel;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface RequestFutureCallback<T> extends com.ucar.protocol.channel.FutureCallback<T> {
    @Override // com.ucar.protocol.channel.FutureCallback
    default void completed(T t) {
    }

    @Override // com.ucar.protocol.channel.FutureCallback
    default void failed(java.lang.Exception cause) {
    }
}
