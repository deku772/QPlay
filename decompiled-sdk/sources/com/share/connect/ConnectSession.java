package com.share.connect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class ConnectSession {
    private static final java.lang.String TAG = "ConnectSession";
    private int mClientBand = 1;
    private int mClientConnectType;
    private java.lang.String mClientId;
    private java.lang.String mClientName;
    private java.lang.String mClientP2pMac;

    ConnectSession() {
    }

    public java.lang.String getClientId() {
        return this.mClientId;
    }

    public com.share.connect.ConnectSession setClientId(java.lang.String clientId) {
        this.mClientId = clientId;
        return this;
    }

    public java.lang.String getClientName() {
        return this.mClientName;
    }

    public com.share.connect.ConnectSession setClientName(java.lang.String clientName) {
        this.mClientName = clientName;
        return this;
    }

    public int getClientBand() {
        return this.mClientBand;
    }

    public com.share.connect.ConnectSession setClientBand(int clientBand) {
        this.mClientBand = clientBand;
        return this;
    }

    public java.lang.String getClientP2pMac() {
        return this.mClientP2pMac;
    }

    public com.share.connect.ConnectSession setClientP2pMac(java.lang.String clientP2pMac) {
        this.mClientP2pMac = clientP2pMac;
        return this;
    }

    public int getClientConnectType() {
        return this.mClientConnectType;
    }

    public com.share.connect.ConnectSession setClientConnectType(int clientConnectType) {
        this.mClientConnectType = clientConnectType;
        return this;
    }

    public void reset() {
        com.easy.logger.EasyLog.i(TAG, "Reset.");
        setClientId(null);
        setClientName(null);
        setClientBand(1);
        setClientP2pMac(null);
        setClientConnectType(0);
    }

    public java.lang.String toString() {
        return "ConnectSession{Id='" + this.mClientId + "', Name=" + this.mClientName + ", Band=" + this.mClientBand + ", P2pMac=" + this.mClientP2pMac + ", ConnectType=" + this.mClientConnectType + '}';
    }
}
