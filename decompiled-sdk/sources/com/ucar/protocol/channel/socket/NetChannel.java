package com.ucar.protocol.channel.socket;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class NetChannel implements com.ucar.protocol.channel.UCarChannel {
    protected static final java.lang.String LOCAL_SERVER_ADDRESS = "127.0.0.1";
    private static final java.lang.String TAG = "NetChannel";
    private java.lang.String mChannelName;
    private final com.ucar.protocol.channel.ChannelType mChannelType;
    private final boolean mIsServerChannel;
    private java.lang.String mServerAddress;
    protected int mServerPort;

    public abstract void onServerBound();

    public abstract void onServerUnbound();

    public NetChannel(com.ucar.protocol.channel.ChannelType channelType) {
        this(channelType, false);
    }

    public NetChannel(com.ucar.protocol.channel.ChannelType channelType, boolean isServerChannel) {
        this.mServerPort = 0;
        this.mServerAddress = "127.0.0.1";
        this.mChannelType = channelType;
        this.mIsServerChannel = isServerChannel;
        this.mChannelName = channelType.name();
    }

    @Override // com.ucar.protocol.channel.UCarChannel
    public com.ucar.protocol.channel.ChannelType type() {
        return this.mChannelType;
    }

    @Override // com.ucar.protocol.channel.UCarChannel
    public java.lang.String name() {
        return this.mChannelName;
    }

    @Override // com.ucar.protocol.channel.UCarChannel
    public int getServerPort() {
        return this.mServerPort;
    }

    public void setName(java.lang.String channelName) {
        if (channelName == null) {
            return;
        }
        this.mChannelName = channelName;
    }

    @Override // com.ucar.protocol.channel.UCarChannel
    public void closeQuietly() {
        try {
            close();
        } catch (java.io.IOException e) {
            com.ucar.protocol.ProtocolConfig.getLogger().w(TAG, "Close error: " + e.getMessage(), e);
        }
    }

    @Override // com.ucar.protocol.channel.UCarChannel
    public boolean isServerChannel() {
        return this.mIsServerChannel;
    }

    public void setServerPort(int serverPort) {
        if (this.mChannelType == com.ucar.protocol.channel.ChannelType.CUSTOM) {
            if (serverPort == 0 && !isServerChannel()) {
                throw new java.lang.IllegalArgumentException("Can not set " + name() + " channel port to 0.");
            }
            this.mServerPort = serverPort;
            return;
        }
        throw new java.lang.IllegalArgumentException("Can not set " + name() + " channel port to " + this.mServerAddress);
    }

    @Override // com.ucar.protocol.channel.UCarChannel
    public java.lang.String getServerAddress() {
        return this.mServerAddress;
    }

    public void setServerAddress(java.lang.String serverAddress) {
        if (serverAddress == null) {
            return;
        }
        this.mServerAddress = serverAddress;
    }

    protected java.lang.String getThreadName(java.lang.String tag) {
        int serverPort;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.lang.String threadName = name();
        if (name().equals(com.ucar.protocol.channel.ChannelType.CUSTOM.name()) && (serverPort = getServerPort()) != 0) {
            threadName = java.lang.Integer.toString(serverPort);
        }
        return sb.append(this.mIsServerChannel ? "S-" : "C-").append(tag).append("-").append(threadName).append("-").append(java.lang.Thread.currentThread().getId()).toString();
    }
}
