package com.share.connect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class WifiOwnerConfig implements android.os.Parcelable {
    public static final int CONN_WIFI_AP = 1002;
    public static final int CONN_WIFI_P2P = 1001;
    public static final android.os.Parcelable.Creator<com.share.connect.WifiOwnerConfig> CREATOR = new android.os.Parcelable.Creator<com.share.connect.WifiOwnerConfig>() { // from class: com.share.connect.WifiOwnerConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public com.share.connect.WifiOwnerConfig createFromParcel(android.os.Parcel in) {
            return new com.share.connect.WifiOwnerConfig(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public com.share.connect.WifiOwnerConfig[] newArray(int size) {
            return new com.share.connect.WifiOwnerConfig[size];
        }
    };
    private int mFrequency;
    private java.lang.String mMac;
    private java.lang.String mPassphrase;
    private java.lang.String mSsid;
    private int mType;

    public WifiOwnerConfig() {
    }

    protected WifiOwnerConfig(android.os.Parcel in) {
        this.mSsid = in.readString();
        this.mPassphrase = in.readString();
        this.mMac = in.readString();
        this.mFrequency = in.readInt();
        this.mType = in.readInt();
    }

    public void readFromParcel(android.os.Parcel in) {
        this.mSsid = in.readString();
        this.mPassphrase = in.readString();
        this.mMac = in.readString();
        this.mFrequency = in.readInt();
        this.mType = in.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel dest, int flags) {
        dest.writeString(this.mSsid);
        dest.writeString(this.mPassphrase);
        dest.writeString(this.mMac);
        dest.writeInt(this.mFrequency);
        dest.writeInt(this.mType);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public java.lang.String getSsid() {
        return this.mSsid;
    }

    public void setSsid(java.lang.String ssid) {
        this.mSsid = ssid;
    }

    public java.lang.String getPassphrase() {
        return this.mPassphrase;
    }

    public void setPassphrase(java.lang.String passphrase) {
        this.mPassphrase = passphrase;
    }

    public java.lang.String getMac() {
        return this.mMac;
    }

    public void setMac(java.lang.String mac) {
        this.mMac = mac;
    }

    public int getFrequency() {
        return this.mFrequency;
    }

    public void setFrequency(int channel) {
        this.mFrequency = channel;
    }

    public int getType() {
        return this.mType;
    }

    protected void setType(int type) {
        this.mType = type;
    }

    @androidx.annotation.NonNull
    public java.lang.String toString() {
        return "wifi info: ssid = " + this.mSsid + " channel: " + this.mFrequency + " mac: " + this.mMac + " connect type: " + this.mType + "\n";
    }
}
