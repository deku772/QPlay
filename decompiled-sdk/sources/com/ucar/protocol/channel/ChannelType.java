package com.ucar.protocol.channel;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public enum ChannelType {
    CUSTOM(0),
    UIBC(4321),
    RTSP(7236),
    RTP(15550),
    AUTH(57209),
    CONTROL(57219),
    MEDIA(57229),
    SENSOR(57239),
    CERT(57249),
    VIDEO(57259);

    private static com.ucar.protocol.channel.ChannelType[] mValues = null;
    private final int mPort;

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(java.lang.Object obj) {
        return super.compareTo((com.ucar.protocol.channel.ChannelType) obj);
    }

    ChannelType(int port) {
        this.mPort = port;
    }

    public int getPort() {
        return this.mPort;
    }

    public static com.ucar.protocol.channel.ChannelType fromPort(int port) {
        if (mValues == null) {
            mValues = values();
        }
        int i = 0;
        while (true) {
            com.ucar.protocol.channel.ChannelType[] channelTypeArr = mValues;
            if (i < channelTypeArr.length) {
                if (channelTypeArr[i].mPort != port) {
                    i++;
                } else {
                    return channelTypeArr[i];
                }
            } else {
                return CUSTOM;
            }
        }
    }
}
