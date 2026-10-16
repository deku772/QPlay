package com.share.connect.channel;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class ConnectChannel extends com.ucar.protocol.channel.socket.SocketChannel {
    public ConnectChannel(com.ucar.protocol.channel.ChannelType channelType) {
        super(channelType);
    }

    public ConnectChannel(com.ucar.protocol.channel.ChannelType channelType, boolean isServerChannel) {
        this(channelType, isServerChannel, true);
    }

    public ConnectChannel(com.ucar.protocol.channel.ChannelType channelType, boolean isServerChannel, boolean isEncrypted) {
        super(channelType, isServerChannel, isEncrypted);
    }

    @Override // com.ucar.protocol.channel.socket.SocketChannel, com.ucar.protocol.channel.socket.NetChannel
    public void onServerBound() {
        com.ucar.connect.ConnectManager.getInstance().registerServerSocket(getServerPort(), true);
    }
}
