package com.share.connect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class Device implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.share.connect.Device> CREATOR = new android.os.Parcelable.Creator<com.share.connect.Device>() { // from class: com.share.connect.Device.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public com.share.connect.Device createFromParcel(android.os.Parcel in) {
            return new com.share.connect.Device(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public com.share.connect.Device[] newArray(int size) {
            return new com.share.connect.Device[size];
        }
    };
    public static final com.share.connect.Device UNKNOWN_CAR = new com.share.connect.Device().setVin("101010101010").setVid(com.ucar.vehiclesdk.connect.UCarConnectProxy.DEFAULT_CUSTOM_DATA).setVName("未知车企").setPName("未知车型").setPid(com.ucar.vehiclesdk.connect.UCarConnectProxy.DEFAULT_CUSTOM_DATA).setShortName("未知车型");
    private java.lang.String mPName;
    private java.lang.String mPid;
    private java.lang.String mShortName;
    private java.lang.String mVName;
    private java.lang.String mVid;
    private java.lang.String mVin;

    public Device() {
    }

    public java.lang.String getVin() {
        return this.mVin;
    }

    public java.lang.String getPName() {
        return "MiAutoCar";
    }

    public java.lang.String getVid() {
        return this.mVid;
    }

    public java.lang.String getPid() {
        return this.mPid;
    }

    public java.lang.String getCertServerId() {
        return this.mVid + this.mPid;
    }

    public java.lang.String getShortName() {
        return "MiAutoCar";
    }

    public java.lang.String getVName() {
        return this.mVName;
    }

    public com.share.connect.Device setShortName(java.lang.String mShortName) {
        this.mShortName = mShortName;
        return this;
    }

    public com.share.connect.Device setVName(java.lang.String mVName) {
        this.mVName = mVName;
        return this;
    }

    public com.share.connect.Device setVin(java.lang.String vin) {
        this.mVin = vin;
        return this;
    }

    public com.share.connect.Device setPName(java.lang.String name) {
        this.mPName = name;
        return this;
    }

    public com.share.connect.Device setVid(java.lang.String vid) {
        this.mVid = vid;
        return this;
    }

    public com.share.connect.Device setPid(java.lang.String pid) {
        this.mPid = pid;
        return this;
    }

    protected Device(android.os.Parcel in) {
        this.mVin = in.readString();
        this.mPName = in.readString();
        this.mVName = in.readString();
        this.mVid = in.readString();
        this.mPid = in.readString();
        this.mShortName = in.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel dest, int flags) {
        dest.writeString(this.mVin);
        dest.writeString(this.mPName);
        dest.writeString(this.mVName);
        dest.writeString(this.mVid);
        dest.writeString(this.mPid);
        dest.writeString(this.mShortName);
    }

    public boolean equals(java.lang.Object obj) {
        if (super.equals(obj)) {
            return true;
        }
        if (obj instanceof com.share.connect.Device) {
            return android.text.TextUtils.equals(this.mVin, ((com.share.connect.Device) obj).mVin);
        }
        return false;
    }

    public int hashCode() {
        return super.hashCode();
    }
}
