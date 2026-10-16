package com.ucar.protocol.channel.socket;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class DefaultFutureCallback implements com.ucar.protocol.channel.FutureCallback<com.ucar.protocol.UCarMessage> {
    private static final com.ucar.protocol.channel.socket.DefaultFutureCallback INSTANCE = new com.ucar.protocol.channel.socket.DefaultFutureCallback();
    private static final java.lang.String TAG = "DefaultFutureCallback";

    public static com.ucar.protocol.channel.socket.DefaultFutureCallback get() {
        return INSTANCE;
    }

    private DefaultFutureCallback() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ucar.protocol.channel.FutureCallback
    public com.ucar.protocol.UCarMessage convertMessage(com.ucar.protocol.UCarMessage message) {
        return message;
    }

    @Override // com.ucar.protocol.channel.FutureCallback
    public void completed(com.ucar.protocol.UCarMessage message) {
    }

    @Override // com.ucar.protocol.channel.FutureCallback
    public void failed(java.lang.Exception cause) {
        com.ucar.protocol.ProtocolConfig.getLogger().e(TAG, "request error: " + cause.getMessage(), cause);
    }
}
