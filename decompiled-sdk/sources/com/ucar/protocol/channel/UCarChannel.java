package com.ucar.protocol.channel;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public interface UCarChannel extends java.io.Closeable {

    public interface MessageHandler {
        void onMessage(com.ucar.protocol.UCarMessage uCarMessage) throws java.lang.InterruptedException;
    }

    void closeQuietly();

    java.lang.String getServerAddress();

    int getServerPort();

    boolean isConnected();

    boolean isServerChannel();

    java.lang.String name();

    void onConnect();

    void onConnectError(java.lang.Throwable th);

    void onDisconnect(boolean z);

    void onMessage(com.ucar.protocol.UCarMessage uCarMessage);

    <T> java.util.concurrent.Future<T> request(com.ucar.protocol.UCarMessage uCarMessage, long j, com.ucar.protocol.channel.FutureCallback<T> futureCallback);

    java.util.concurrent.Future<java.lang.Boolean> send(com.ucar.protocol.UCarMessage uCarMessage, com.ucar.protocol.channel.SendFutureCallback sendFutureCallback);

    java.util.concurrent.Future<java.lang.Boolean> start() throws java.io.IOException;

    com.ucar.protocol.channel.ChannelType type();
}
