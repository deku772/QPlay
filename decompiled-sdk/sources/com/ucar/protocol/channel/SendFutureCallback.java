package com.ucar.protocol.channel;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface SendFutureCallback extends com.ucar.protocol.channel.FutureCallback<java.lang.Boolean> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ucar.protocol.channel.FutureCallback
    @java.lang.Deprecated
    default java.lang.Boolean convertMessage(com.ucar.protocol.UCarMessage message) {
        if (message != null) {
            message.release();
        }
        return java.lang.Boolean.valueOf(message != null);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ucar.protocol.channel.FutureCallback
    default void completed(java.lang.Boolean res) {
    }
}
