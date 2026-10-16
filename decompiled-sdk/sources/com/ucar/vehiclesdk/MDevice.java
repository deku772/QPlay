package com.ucar.vehiclesdk;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class MDevice implements android.os.Parcelable {
    public static final int CONNECT_TYPE_DEFAULT = 1;
    public static final int CONNECT_TYPE_SOFTAP = 3;
    public static final int CONNECT_TYPE_USB = 2;
    public static final int CONNECT_TYPE_WIFIP2P = 1;
    public static final android.os.Parcelable.Creator<com.ucar.vehiclesdk.MDevice> CREATOR = new android.os.Parcelable.Creator<com.ucar.vehiclesdk.MDevice>() { // from class: com.ucar.vehiclesdk.MDevice.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public com.ucar.vehiclesdk.MDevice createFromParcel(android.os.Parcel in) {
            return new com.ucar.vehiclesdk.MDevice(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public com.ucar.vehiclesdk.MDevice[] newArray(int size) {
            return new com.ucar.vehiclesdk.MDevice[size];
        }
    };
    public static final java.lang.String DEFAULT_DEVICE_ID = "-1";
    private static final int DEFAULT_PORT = 7236;
    public static final java.lang.String MANUFACTURERS_MEIZU = "meizu";
    public static final java.lang.String MANUFACTURERS_OPPO = "oppo";
    public static final java.lang.String MANUFACTURERS_VIVO = "vivo";
    public static final java.lang.String MANUFACTURERS_XIAOMI = "xiaomi";
    private java.lang.String mAddress;
    private int mConnectType;
    private java.lang.String mId;
    private java.lang.String mManufacturers;
    private java.lang.String mModel;
    private java.lang.String mName;
    private int mPort;
    private byte[] mProductIcon;
    private java.lang.String mProductIconName;
    private java.lang.String mProductName;
    private int mProtocolVersion;
    private int mSelectedWorkMode;

    public MDevice() {
        this.mId = DEFAULT_DEVICE_ID;
        this.mModel = "GENERIC PHONE";
        this.mName = "UNKNOWN";
        this.mAddress = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        this.mPort = DEFAULT_PORT;
        this.mConnectType = 1;
        this.mProductName = "ICCOA Carlink";
        this.mProductIconName = "ICCOA Carlink";
        this.mProductIcon = new byte[0];
        this.mSelectedWorkMode = com.ucar.vehiclesdk.UCarCommon.WorkMode.NORMAL_CAST.toInt();
        this.mProtocolVersion = 1;
    }

    public int getPort() {
        return this.mPort;
    }

    public void setPort(int mPort) {
        this.mPort = mPort;
    }

    public java.lang.String getAddress() {
        return this.mAddress;
    }

    public void setAddress(java.lang.String mAddress) {
        this.mAddress = mAddress;
    }

    public java.lang.String getId() {
        return this.mId;
    }

    public void setId(java.lang.String id) {
        this.mId = id;
    }

    public java.lang.String getModel() {
        return this.mModel;
    }

    public void setModel(java.lang.String model) {
        this.mModel = model;
    }

    public java.lang.String getName() {
        return this.mName;
    }

    public void setName(java.lang.String name) {
        this.mName = name;
    }

    public int getConnectType() {
        return this.mConnectType;
    }

    public void setConnectType(int type) {
        this.mConnectType = type;
    }

    public java.lang.String getProductIconName() {
        return this.mProductIconName;
    }

    public void setProductIconName(java.lang.String iconName) {
        if (iconName != null) {
            this.mProductIconName = iconName;
        }
    }

    public java.lang.String getProductName() {
        return this.mProductName;
    }

    public void setProductName(java.lang.String productName) {
        if (productName != null) {
            this.mProductName = productName;
        }
    }

    public byte[] getProductIcon() {
        return this.mProductIcon;
    }

    public void setProductIcon(byte[] icon) {
        this.mProductIcon = icon;
    }

    public int getSelectedWorkMode() {
        return this.mSelectedWorkMode;
    }

    public void setSelectedWorkMode(int workMode) {
        this.mSelectedWorkMode = workMode;
    }

    public int getProtocolVersion() {
        return this.mProtocolVersion;
    }

    public void setProtocolVersion(int mProtocolVersion) {
        this.mProtocolVersion = mProtocolVersion;
    }

    public void setManufacturers(java.lang.String manufacturers) {
        this.mManufacturers = manufacturers;
    }

    public java.lang.String getManufacturers() {
        return this.mManufacturers;
    }

    protected MDevice(android.os.Parcel in) {
        this.mId = DEFAULT_DEVICE_ID;
        this.mModel = "GENERIC PHONE";
        this.mName = "UNKNOWN";
        this.mAddress = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
        this.mPort = DEFAULT_PORT;
        this.mConnectType = 1;
        this.mProductName = "ICCOA Carlink";
        this.mProductIconName = "ICCOA Carlink";
        this.mProductIcon = new byte[0];
        this.mSelectedWorkMode = com.ucar.vehiclesdk.UCarCommon.WorkMode.NORMAL_CAST.toInt();
        this.mProtocolVersion = 1;
        this.mId = in.readString();
        this.mProductName = in.readString();
        this.mProductIconName = in.readString();
        int iconLength = in.readInt();
        if (iconLength >= 0) {
            byte[] bArr = new byte[iconLength];
            this.mProductIcon = bArr;
            in.readByteArray(bArr);
        }
        this.mModel = in.readString();
        this.mName = in.readString();
        this.mAddress = in.readString();
        this.mPort = in.readInt();
        this.mConnectType = in.readInt();
        this.mSelectedWorkMode = in.readInt();
        this.mProtocolVersion = in.readInt();
        this.mManufacturers = in.readString();
    }

    com.ucar.vehiclesdk.UCarCommon.MobileDevice toDeviceInfo() {
        return new com.ucar.vehiclesdk.UCarCommon.MobileDevice(this.mId, this.mProductName, this.mProductIconName, this.mProductIcon, this.mModel, this.mConnectType);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel dest, int flags) {
        dest.writeString(this.mId);
        dest.writeString(this.mProductName);
        dest.writeString(this.mProductIconName);
        byte[] bArr = this.mProductIcon;
        if (bArr != null) {
            dest.writeInt(bArr.length);
            dest.writeByteArray(this.mProductIcon);
        } else {
            dest.writeInt(-1);
        }
        dest.writeString(this.mModel);
        dest.writeString(this.mName);
        dest.writeString(this.mAddress);
        dest.writeInt(this.mPort);
        dest.writeInt(this.mConnectType);
        dest.writeInt(this.mSelectedWorkMode);
        dest.writeInt(this.mProtocolVersion);
        dest.writeString(this.mManufacturers);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sbAppend = new java.lang.StringBuilder().append("CarDevice{id='").append(this.mId).append('\'').append(", productName='").append(this.mProductName).append('\'').append(", productIconName='").append(this.mProductIconName).append('\'').append(", productIcon='");
        byte[] bArr = this.mProductIcon;
        return sbAppend.append(bArr == null ? null : java.lang.Integer.valueOf(bArr.length)).append('\'').append(", model='").append(this.mModel).append('\'').append(", name='").append(this.mName).append('\'').append(", address='").append(this.mAddress).append('\'').append(", port='").append(this.mPort).append('\'').append(", connectType=").append(this.mConnectType).append(", selectedWorkMode=").append(this.mSelectedWorkMode).append(", protocolVersion=").append(this.mProtocolVersion).append(", manufacturers=").append(this.mManufacturers).append('}').toString();
    }

    public boolean isWireless() {
        int i = this.mConnectType;
        return 1 == i || 3 == i;
    }

    public boolean isWired() {
        return 2 == this.mConnectType;
    }
}
