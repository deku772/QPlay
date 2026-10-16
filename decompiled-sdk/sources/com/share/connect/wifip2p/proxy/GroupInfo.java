package com.share.connect.wifip2p.proxy;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class GroupInfo {
    private int mBand;
    private int mFrequency;
    private java.lang.String mGroupOwnerMac;
    private boolean mIsGroupOwner;
    private java.lang.String mNetworkName;
    private java.lang.String mPassphrase;

    public com.share.connect.wifip2p.proxy.GroupInfo setNetworkName(java.lang.String networkName) {
        this.mNetworkName = networkName;
        return this;
    }

    public java.lang.String getNetworkName() {
        return this.mNetworkName;
    }

    public com.share.connect.wifip2p.proxy.GroupInfo setPassphrase(java.lang.String passphrase) {
        this.mPassphrase = passphrase;
        return this;
    }

    public java.lang.String getPassphrase() {
        return this.mPassphrase;
    }

    public com.share.connect.wifip2p.proxy.GroupInfo setFrequency(int frequency) {
        this.mFrequency = frequency;
        return this;
    }

    public int getFrequency() {
        return this.mFrequency;
    }

    public com.share.connect.wifip2p.proxy.GroupInfo setIsGroupOwner(boolean isGroupOwner) {
        this.mIsGroupOwner = isGroupOwner;
        return this;
    }

    public boolean isGroupOwner() {
        return this.mIsGroupOwner;
    }

    public com.share.connect.wifip2p.proxy.GroupInfo setGroupOwner(java.lang.String ownerMac) {
        this.mGroupOwnerMac = ownerMac;
        return this;
    }

    public java.lang.String getOwnerMac() {
        return this.mGroupOwnerMac;
    }

    public int getBand() {
        return this.mBand;
    }

    public com.share.connect.wifip2p.proxy.GroupInfo setBand(int band) {
        this.mBand = band;
        return this;
    }

    public java.lang.String toString() {
        return "GroupInfo{mNetworkName='" + this.mNetworkName + "', mPassphrase='" + this.mPassphrase + "', mFrequency=" + this.mFrequency + ", mIsGroupOwner=" + this.mIsGroupOwner + ", mGroupOwnerMac='" + this.mGroupOwnerMac + "'}";
    }
}
