package com.ucar.vehiclesdk;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class UCarConfig implements android.os.Parcelable {
    private static final int BR_MAC_SIZE = 6;
    private static final int CAR_CUSTOM_FIELD_SIZE = 2;
    public static final android.os.Parcelable.Creator<com.ucar.vehiclesdk.UCarConfig> CREATOR = new android.os.Parcelable.Creator<com.ucar.vehiclesdk.UCarConfig>() { // from class: com.ucar.vehiclesdk.UCarConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public com.ucar.vehiclesdk.UCarConfig createFromParcel(android.os.Parcel in) {
            return new com.ucar.vehiclesdk.UCarConfig(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public com.ucar.vehiclesdk.UCarConfig[] newArray(int size) {
            return new com.ucar.vehiclesdk.UCarConfig[size];
        }
    };
    private static final int DEFAULT_ADVERTISING_RSSI_THRESHOLD = -60;
    private static final int DEFAULT_DPI = 320;
    private static final int DEFAULT_FPS = 30;
    private static final int MAX_5G_CHANNEL = 165;
    private static final int MAX_DPI = 640;
    private static final int MAX_FPS = 60;
    private static final int MAX_PASSWORD_BYTES = 63;
    private static final int MAX_SSID_BYTES = 32;
    private static final int MIN_5G_CHANNEL = 36;
    private static final int MIN_ADVERTISING_RSSI_THRESHOLD = -80;
    private static final int MIN_DPI = 120;
    private static final int MIN_FPS = 15;
    private static final int MIN_PASSWORD_BYTES = 8;
    private static final int MIN_SSID_BYTES = 9;
    private static final java.lang.String TAG = "UCarConfig";
    private int[] mAllowed5gChannels;
    private int mBleRSSIThreshold;
    private byte[] mCarBrMac;
    private byte[] mCarCustomField;
    private java.lang.String mCcdFilePath;
    private int mDpi;
    private int mFps;
    private boolean mIsApStaCoexist;
    private boolean mIsReconfigureWifi;
    private boolean mIsSupportAvRawPacket;
    private boolean mIsSupportBackKey;
    private boolean mIsSupportCamera;
    private boolean mIsSupportHevc;
    private boolean mIsSupportHomeKey;
    private boolean mIsSupportLowLatencyDecodingMode;
    private boolean mIsSupportMic;
    private boolean mIsSupportP2P;
    private boolean mIsSupportPOINav;
    private boolean mIsSupportRealWifiAddress;
    private boolean mIsSupportRotation;
    private boolean mIsSupportSoftAP;
    private boolean mIsSupportStereoRecord;
    private boolean mIsSupportVoiceWaken;
    private java.lang.String mPassword;
    private int mRealDpi;
    private int mScreenHeight;
    private int mScreenWidth;
    private java.lang.String mSsid;
    private com.ucar.vehiclesdk.UCarCommon.WorkMode mSupportWorkModes;
    private int mVideoDisplayHeight;
    private int mVideoDisplayWidth;
    private boolean misUseCustomAudioRecord;

    private UCarConfig() {
        this.mCarBrMac = new byte[6];
        this.mAllowed5gChannels = new int[0];
        this.mCarCustomField = new byte[2];
        this.mIsSupportPOINav = false;
        this.mBleRSSIThreshold = DEFAULT_ADVERTISING_RSSI_THRESHOLD;
        this.mIsSupportRotation = false;
        this.mIsSupportHomeKey = false;
        this.mIsSupportBackKey = false;
        this.mIsSupportAvRawPacket = true;
    }

    protected UCarConfig(com.ucar.vehiclesdk.UCarConfig source) {
        this.mCarBrMac = new byte[6];
        this.mAllowed5gChannels = new int[0];
        this.mCarCustomField = new byte[2];
        this.mIsSupportPOINav = false;
        this.mBleRSSIThreshold = DEFAULT_ADVERTISING_RSSI_THRESHOLD;
        this.mIsSupportRotation = false;
        this.mIsSupportHomeKey = false;
        this.mIsSupportBackKey = false;
        this.mIsSupportAvRawPacket = true;
        byte[] bArr = source.mCarBrMac;
        if (bArr != null) {
            this.mCarBrMac = java.util.Arrays.copyOf(bArr, 6);
        }
        this.mScreenWidth = source.mScreenWidth;
        this.mScreenHeight = source.mScreenHeight;
        this.mDpi = source.mDpi;
        this.mRealDpi = source.mRealDpi;
        this.mVideoDisplayWidth = source.mVideoDisplayWidth;
        this.mVideoDisplayHeight = source.mVideoDisplayHeight;
        this.mFps = source.mFps;
        this.mIsSupportP2P = source.mIsSupportP2P;
        this.mIsSupportSoftAP = source.mIsSupportSoftAP;
        this.mIsApStaCoexist = source.mIsApStaCoexist;
        this.mSsid = source.mSsid;
        this.mPassword = source.mPassword;
        this.mIsReconfigureWifi = source.mIsReconfigureWifi;
        this.mAllowed5gChannels = source.mAllowed5gChannels;
        this.mIsSupportCamera = source.mIsSupportCamera;
        this.mIsSupportMic = source.mIsSupportMic;
        this.mIsSupportLowLatencyDecodingMode = source.mIsSupportLowLatencyDecodingMode;
        this.mIsSupportVoiceWaken = source.mIsSupportVoiceWaken;
        this.mIsSupportRealWifiAddress = source.mIsSupportRealWifiAddress;
        byte[] bArr2 = source.mCarCustomField;
        if (bArr2 != null) {
            this.mCarCustomField = java.util.Arrays.copyOf(bArr2, 2);
        }
        this.mIsSupportStereoRecord = source.mIsSupportStereoRecord;
        this.mCcdFilePath = source.mCcdFilePath;
        this.mIsSupportPOINav = source.mIsSupportPOINav;
        this.mSupportWorkModes = source.mSupportWorkModes;
        this.mBleRSSIThreshold = source.mBleRSSIThreshold;
        this.mIsSupportRotation = source.mIsSupportRotation;
        this.mIsSupportHomeKey = source.mIsSupportHomeKey;
        this.mIsSupportBackKey = source.mIsSupportBackKey;
        this.mIsSupportHevc = source.mIsSupportHevc;
        this.mIsSupportAvRawPacket = source.mIsSupportAvRawPacket;
        this.misUseCustomAudioRecord = source.misUseCustomAudioRecord;
    }

    private UCarConfig(android.os.Parcel in) {
        this.mCarBrMac = new byte[6];
        this.mAllowed5gChannels = new int[0];
        this.mCarCustomField = new byte[2];
        this.mIsSupportPOINav = false;
        this.mBleRSSIThreshold = DEFAULT_ADVERTISING_RSSI_THRESHOLD;
        this.mIsSupportRotation = false;
        this.mIsSupportHomeKey = false;
        this.mIsSupportBackKey = false;
        this.mIsSupportAvRawPacket = true;
        readFromParcel(in);
    }

    private UCarConfig(com.ucar.vehiclesdk.UCarConfig.Builder b) {
        this.mCarBrMac = new byte[6];
        this.mAllowed5gChannels = new int[0];
        this.mCarCustomField = new byte[2];
        this.mIsSupportPOINav = false;
        this.mBleRSSIThreshold = DEFAULT_ADVERTISING_RSSI_THRESHOLD;
        this.mIsSupportRotation = false;
        this.mIsSupportHomeKey = false;
        this.mIsSupportBackKey = false;
        this.mIsSupportAvRawPacket = true;
        if (b.mCarBrMac == null) {
            throw new java.security.InvalidParameterException("Car Br Mac is invalid");
        }
        this.mCarBrMac = java.util.Arrays.copyOf(b.mCarBrMac, b.mCarBrMac.length);
        this.mScreenWidth = b.mScreenWidth;
        this.mScreenHeight = b.mScreenHeight;
        this.mDpi = b.mDpi;
        this.mRealDpi = b.mRealDpi;
        this.mVideoDisplayWidth = b.mVideoDisplayWidth;
        this.mVideoDisplayHeight = b.mVideoDisplayHeight;
        this.mFps = b.mFps;
        this.mIsSupportP2P = b.mIsSupportP2P;
        this.mIsSupportSoftAP = b.mIsSupportSoftAP;
        this.mIsApStaCoexist = b.mIsApStaCoexist;
        this.mSsid = b.mSsid;
        this.mPassword = b.mPassword;
        this.mIsReconfigureWifi = b.mIsReconfigureWifi;
        this.mAllowed5gChannels = b.mAllowed5gChannels;
        this.mIsSupportCamera = b.mIsSupportCamera;
        this.mIsSupportMic = b.mIsSupportMic;
        this.mIsSupportLowLatencyDecodingMode = b.mIsSupportLowLatencyDecodingMode;
        this.mIsSupportVoiceWaken = b.mIsSupportVoiceWaken;
        this.mIsSupportRealWifiAddress = b.mIsSupportRealWifiAddress;
        if (b.mCarCustomField != null) {
            this.mCarCustomField = java.util.Arrays.copyOf(b.mCarCustomField, b.mCarCustomField.length);
        }
        this.mIsSupportStereoRecord = b.mIsSupportStereoRecord;
        this.mCcdFilePath = b.mCcdFilePath;
        this.mIsSupportPOINav = b.mIsSupportPOINav;
        this.mSupportWorkModes = b.mSupportWorkModes;
        this.mBleRSSIThreshold = b.mBleRSSIThreshold;
        this.mIsSupportRotation = b.mIsSupportRotation;
        this.mIsSupportHomeKey = b.mIsSupportHomeKey;
        this.mIsSupportBackKey = b.mIsSupportBackKey;
        this.mIsSupportHevc = b.mIsSupportHevc;
        this.mIsSupportAvRawPacket = b.mIsSupportAvRawPacket;
        this.misUseCustomAudioRecord = b.misUseCustomAudioRecord;
    }

    public byte[] getCarBrMac() {
        return this.mCarBrMac;
    }

    public int getScreenWidth() {
        return this.mScreenWidth;
    }

    public int getScreenHeight() {
        return this.mScreenHeight;
    }

    public int getDpi() {
        return this.mDpi;
    }

    public int getRealDpi() {
        return this.mRealDpi;
    }

    public int getVideoDisplayWidth() {
        return this.mVideoDisplayWidth;
    }

    public int getVideoDisplayHeight() {
        return this.mVideoDisplayHeight;
    }

    public int getFps() {
        return this.mFps;
    }

    public boolean isSupportP2P() {
        return this.mIsSupportP2P;
    }

    public boolean isSupportSoftAP() {
        return this.mIsSupportSoftAP;
    }

    public boolean isReconfigureWifi() {
        return this.mIsReconfigureWifi;
    }

    public boolean isSupportCamera() {
        return this.mIsSupportCamera;
    }

    public boolean isUseCustomAudioRecord() {
        return this.misUseCustomAudioRecord;
    }

    public boolean isSupportMic() {
        return this.mIsSupportMic;
    }

    public boolean isSupportLowLatencyDecodingMode() {
        return this.mIsSupportLowLatencyDecodingMode;
    }

    public boolean isSupportVoiceWaken() {
        return this.mIsSupportVoiceWaken;
    }

    public boolean isSupportRealWifiAddress() {
        return this.mIsSupportRealWifiAddress;
    }

    public int[] getAllowed5gChannels() {
        return this.mAllowed5gChannels;
    }

    public byte[] getCarCustomField() {
        return this.mCarCustomField;
    }

    public boolean isApStaCoexist() {
        return this.mIsApStaCoexist;
    }

    public java.lang.String getWifiSsid() {
        return this.mSsid;
    }

    public java.lang.String getWifiPassword() {
        return this.mPassword;
    }

    public boolean isSupportStereoRecord() {
        return this.mIsSupportStereoRecord;
    }

    public boolean isIsSupportPOINav() {
        return this.mIsSupportPOINav;
    }

    public java.lang.String getCcdFilePath() {
        return this.mCcdFilePath;
    }

    public boolean isSupportHevc() {
        return this.mIsSupportHevc;
    }

    public boolean isSupportAvRawPacket() {
        return this.mIsSupportAvRawPacket;
    }

    public int getBleRSSIThreshold() {
        return this.mBleRSSIThreshold;
    }

    public com.ucar.vehiclesdk.UCarCommon.WorkMode getSupportWorkModes() {
        return this.mSupportWorkModes;
    }

    public boolean isSupportRotation() {
        return this.mIsSupportRotation;
    }

    public boolean isSupportHomeKey() {
        return this.mIsSupportHomeKey;
    }

    public boolean isSupportBackKey() {
        return this.mIsSupportBackKey;
    }

    public int getSupportWorkModesInt() {
        return this.mSupportWorkModes.toInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i) {
        parcel.writeByteArray(this.mCarBrMac);
        parcel.writeInt(this.mScreenWidth);
        parcel.writeInt(this.mScreenHeight);
        parcel.writeInt(this.mDpi);
        parcel.writeInt(this.mRealDpi);
        parcel.writeInt(this.mVideoDisplayWidth);
        parcel.writeInt(this.mVideoDisplayHeight);
        parcel.writeInt(this.mFps);
        parcel.writeInt(this.mIsSupportP2P ? 1 : 0);
        parcel.writeInt(this.mIsSupportSoftAP ? 1 : 0);
        parcel.writeInt(this.mIsApStaCoexist ? 1 : 0);
        parcel.writeString(this.mSsid);
        parcel.writeString(this.mPassword);
        parcel.writeInt(this.mIsReconfigureWifi ? 1 : 0);
        parcel.writeIntArray(this.mAllowed5gChannels);
        parcel.writeInt(this.mIsSupportCamera ? 1 : 0);
        parcel.writeInt(this.mIsSupportMic ? 1 : 0);
        parcel.writeInt(this.mIsSupportLowLatencyDecodingMode ? 1 : 0);
        parcel.writeInt(this.mIsSupportVoiceWaken ? 1 : 0);
        parcel.writeInt(this.mIsSupportRealWifiAddress ? 1 : 0);
        parcel.writeByteArray(this.mCarCustomField);
        parcel.writeInt(this.mIsSupportStereoRecord ? 1 : 0);
        parcel.writeString(this.mCcdFilePath);
        parcel.writeInt(this.mIsSupportPOINav ? 1 : 0);
        parcel.writeInt(this.mSupportWorkModes.toInt());
        parcel.writeInt(this.mBleRSSIThreshold);
        parcel.writeInt(this.mIsSupportRotation ? 1 : 0);
        parcel.writeInt(this.mIsSupportHomeKey ? 1 : 0);
        parcel.writeInt(this.mIsSupportBackKey ? 1 : 0);
        parcel.writeInt(this.mIsSupportHevc ? 1 : 0);
        parcel.writeInt(this.mIsSupportAvRawPacket ? 1 : 0);
        parcel.writeInt(this.misUseCustomAudioRecord ? 1 : 0);
    }

    public void readFromParcel(android.os.Parcel in) {
        in.readByteArray(this.mCarBrMac);
        this.mScreenWidth = in.readInt();
        this.mScreenHeight = in.readInt();
        this.mDpi = in.readInt();
        this.mRealDpi = in.readInt();
        this.mVideoDisplayWidth = in.readInt();
        this.mVideoDisplayHeight = in.readInt();
        this.mFps = in.readInt();
        this.mIsSupportP2P = in.readInt() == 1;
        this.mIsSupportSoftAP = in.readInt() == 1;
        this.mIsApStaCoexist = in.readInt() == 1;
        this.mSsid = in.readString();
        this.mPassword = in.readString();
        this.mIsReconfigureWifi = in.readInt() == 1;
        in.readIntArray(this.mAllowed5gChannels);
        this.mIsSupportCamera = in.readInt() == 1;
        this.mIsSupportMic = in.readInt() == 1;
        this.mIsSupportLowLatencyDecodingMode = in.readInt() == 1;
        this.mIsSupportVoiceWaken = in.readInt() == 1;
        this.mIsSupportRealWifiAddress = in.readInt() == 1;
        in.readByteArray(this.mCarCustomField);
        this.mIsSupportStereoRecord = in.readInt() == 1;
        this.mCcdFilePath = in.readString();
        this.mIsSupportPOINav = in.readInt() == 1;
        this.mSupportWorkModes = com.ucar.vehiclesdk.UCarCommon.WorkMode.fromInt(in.readInt());
        this.mBleRSSIThreshold = in.readInt();
        this.mIsSupportRotation = in.readInt() == 1;
        this.mIsSupportHomeKey = in.readInt() == 1;
        this.mIsSupportBackKey = in.readInt() == 1;
        this.mIsSupportHevc = in.readInt() == 1;
        this.mIsSupportAvRawPacket = in.readInt() == 1;
        this.misUseCustomAudioRecord = in.readInt() == 1;
    }

    @androidx.annotation.NonNull
    public java.lang.String toString() {
        return "CarID: " + java.util.Arrays.toString(this.mCarBrMac) + "\nScreen Width: " + this.mScreenWidth + "\nScreen Height: " + this.mScreenHeight + "\nDpi: " + this.mDpi + "\nRealDpi: " + this.mRealDpi + "\nVideo Display Width: " + this.mVideoDisplayWidth + "\nVideo Display Height: " + this.mVideoDisplayHeight + "\nFPS: " + this.mFps + "\nSupport P2P: " + this.mIsSupportP2P + "\nSupport SoftAP: " + this.mIsSupportSoftAP + "\nSupport Ap Sta Coexist: " + this.mIsApStaCoexist + "\nSupport Reconfigure WifiInfo: " + this.mIsReconfigureWifi + "\nSupport Camera: " + this.mIsSupportCamera + "\nSupport Mic: " + this.mIsSupportMic + "\nSupport Low Latency Decoding Mode: " + this.mIsSupportLowLatencyDecodingMode + "\nSupport Voice Waken: " + this.mIsSupportVoiceWaken + "\nSupport Real Wifi Address: " + this.mIsSupportRealWifiAddress + "\nallowed 5g Channels: " + this.mAllowed5gChannels + "\nCustom Field: " + java.util.Arrays.toString(this.mCarCustomField) + "\nSupport Stereo Record: " + this.mIsSupportStereoRecord + "\nCcd File Path: " + this.mCcdFilePath + "Support POI Navigation: " + this.mIsSupportPOINav + "\nSupport Work Mode:" + this.mSupportWorkModes + "\nBluetooth Rssi Threshold: " + this.mBleRSSIThreshold + "\nSupport Rotation: " + this.mIsSupportHomeKey + "\nSupport Home Key: " + this.mIsSupportHomeKey + "\nSupport Back Key: " + this.mIsSupportBackKey + "\nSupport Hevc: " + this.mIsSupportHevc + "\nSupport AVRawPacket: " + this.mIsSupportAvRawPacket + "\nSupport custom Audio Record " + this.misUseCustomAudioRecord;
    }

    public static class Builder {
        private java.lang.String mCcdFilePath;
        private java.lang.String mPassword;
        private int mScreenHeight;
        private int mScreenWidth;
        private java.lang.String mSsid;
        private int mVideoDisplayHeight;
        private int mVideoDisplayWidth;
        private boolean misUseCustomAudioRecord;
        private byte[] mCarBrMac = new byte[6];
        private int mDpi = com.ucar.vehiclesdk.UCarConfig.DEFAULT_DPI;
        private int mRealDpi = com.ucar.vehiclesdk.UCarConfig.DEFAULT_DPI;
        private int mFps = 30;
        private boolean mIsSupportP2P = true;
        private boolean mIsSupportSoftAP = false;
        private boolean mIsApStaCoexist = false;
        private boolean mIsReconfigureWifi = false;
        private int[] mAllowed5gChannels = {36, 40, 44, 48, 149, 153, 157, 161, 165};
        private boolean mIsSupportCamera = false;
        private boolean mIsSupportMic = true;
        private boolean mIsSupportLowLatencyDecodingMode = true;
        private boolean mIsSupportVoiceWaken = true;
        private boolean mIsSupportRealWifiAddress = true;
        private byte[] mCarCustomField = new byte[2];
        private boolean mIsSupportStereoRecord = true;
        private boolean mIsSupportPOINav = false;
        private com.ucar.vehiclesdk.UCarCommon.WorkMode mSupportWorkModes = com.ucar.vehiclesdk.UCarCommon.WorkMode.NORMAL_CAST;
        private int mBleRSSIThreshold = com.ucar.vehiclesdk.UCarConfig.DEFAULT_ADVERTISING_RSSI_THRESHOLD;
        private boolean mIsSupportRotation = false;
        private boolean mIsSupportHomeKey = false;
        private boolean mIsSupportBackKey = false;
        private boolean mIsSupportHevc = false;
        private boolean mIsSupportAvRawPacket = true;

        public com.ucar.vehiclesdk.UCarConfig.Builder from(com.ucar.vehiclesdk.UCarConfig carConfig) {
            this.mCarBrMac = carConfig.mCarBrMac;
            this.mScreenWidth = carConfig.mScreenWidth;
            this.mScreenHeight = carConfig.mScreenHeight;
            this.mDpi = carConfig.mDpi;
            this.mRealDpi = carConfig.mRealDpi;
            this.mVideoDisplayWidth = carConfig.mVideoDisplayWidth;
            this.mVideoDisplayHeight = carConfig.mVideoDisplayHeight;
            this.mFps = carConfig.mFps;
            this.mIsSupportP2P = carConfig.mIsSupportP2P;
            this.mIsSupportSoftAP = carConfig.mIsSupportSoftAP;
            this.mIsApStaCoexist = carConfig.mIsApStaCoexist;
            this.mSsid = carConfig.mSsid;
            this.mPassword = carConfig.mPassword;
            this.mAllowed5gChannels = carConfig.mAllowed5gChannels;
            this.mIsSupportCamera = carConfig.mIsSupportCamera;
            this.mIsSupportMic = carConfig.mIsSupportMic;
            this.mIsSupportLowLatencyDecodingMode = carConfig.mIsSupportLowLatencyDecodingMode;
            this.mCarCustomField = carConfig.mCarCustomField;
            this.mIsSupportStereoRecord = carConfig.mIsSupportStereoRecord;
            this.mCcdFilePath = carConfig.mCcdFilePath;
            this.mIsSupportPOINav = carConfig.mIsSupportPOINav;
            this.mSupportWorkModes = carConfig.mSupportWorkModes;
            this.mBleRSSIThreshold = carConfig.mBleRSSIThreshold;
            this.mIsSupportRotation = carConfig.mIsSupportRotation;
            this.mIsSupportHomeKey = carConfig.mIsSupportHomeKey;
            this.mIsSupportBackKey = carConfig.mIsSupportBackKey;
            this.mIsSupportHevc = carConfig.mIsSupportHevc;
            this.mIsSupportAvRawPacket = carConfig.mIsSupportAvRawPacket;
            this.misUseCustomAudioRecord = carConfig.misUseCustomAudioRecord;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setCarBrMac(byte[] brMac) {
            if (brMac == null || brMac.length != 6) {
                com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.UCarConfig.TAG, "Car Br Mac is invalid, the length must be 6 size!");
                throw new java.security.InvalidParameterException("Car Br Mac is invalid");
            }
            java.lang.System.arraycopy(brMac, 0, this.mCarBrMac, 0, 6);
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setScreenWidth(int screenWidth) {
            if (screenWidth < 0) {
                throw new java.security.InvalidParameterException("screen width cannot be negative!");
            }
            this.mScreenWidth = screenWidth;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setScreenHeight(int screenHeight) {
            if (screenHeight < 0) {
                throw new java.security.InvalidParameterException("screen height cannot be negative!");
            }
            this.mScreenHeight = screenHeight;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setDpi(int dpi) {
            if (dpi < 120 || dpi > com.ucar.vehiclesdk.UCarConfig.MAX_DPI) {
                throw new java.security.InvalidParameterException("dpi must be between 120 and 640");
            }
            this.mDpi = dpi;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setRealDpi(int dpi) {
            if (dpi < 120 || dpi > com.ucar.vehiclesdk.UCarConfig.MAX_DPI) {
                throw new java.security.InvalidParameterException("real dpi must be between 120 and 640");
            }
            this.mRealDpi = dpi;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setVideoDisplayWidth(int videoDisplayWidth) {
            if (videoDisplayWidth < 0) {
                throw new java.security.InvalidParameterException("video display height cannot be negative!");
            }
            this.mVideoDisplayWidth = videoDisplayWidth;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setVideoDisplayHeight(int videoDisplayHeight) {
            if (videoDisplayHeight < 0) {
                throw new java.security.InvalidParameterException("video display height cannot be negative!");
            }
            this.mVideoDisplayHeight = videoDisplayHeight;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setFps(int fps) {
            if (fps < 15 || fps > 60) {
                throw new java.security.InvalidParameterException("fps must be between 15 and 60");
            }
            this.mFps = fps;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setSupportP2P(boolean isSupportP2P) {
            this.mIsSupportP2P = isSupportP2P;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setSupportSoftAP(boolean isSupportSoftAP) {
            this.mIsSupportSoftAP = isSupportSoftAP;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setApStaCoexist(boolean isCoexist) {
            this.mIsApStaCoexist = isCoexist;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setWifiSsid(@androidx.annotation.NonNull java.lang.String ssid) {
            if (android.text.TextUtils.isEmpty(ssid)) {
                throw new java.lang.IllegalArgumentException("ssid must be non-empty.");
            }
            if (ssid.getBytes(java.nio.charset.StandardCharsets.UTF_8).length < 9 || ssid.getBytes(java.nio.charset.StandardCharsets.UTF_8).length > 32) {
                throw new java.lang.IllegalArgumentException("ssid byte length error! it should between 9 and 32");
            }
            this.mSsid = ssid;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setWifiPassword(java.lang.String password) {
            if (android.text.TextUtils.isEmpty(password)) {
                throw new java.lang.IllegalArgumentException("passphrase must be non-empty.");
            }
            if (password.length() < 8 || password.length() > 63) {
                throw new java.lang.IllegalArgumentException("The length of a passphrase must be between 8 and 63");
            }
            this.mPassword = password;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setReconfigureWifi(boolean isReconfigureWifi) {
            this.mIsReconfigureWifi = isReconfigureWifi;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setDataTransMode(boolean isDataTransMode) {
            com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.UCarConfig.TAG, "On current protocol calls this method is not effect");
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setAllowed5gChannels(int[] channels) {
            if (channels == null || channels.length == 0) {
                throw new java.security.InvalidParameterException("channels can't be null");
            }
            java.util.Arrays.sort(channels);
            if (channels[0] < 36 || channels[channels.length - 1] > 165) {
                throw new java.security.InvalidParameterException("5G channel must be between 36 and 165");
            }
            this.mAllowed5gChannels = channels;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setSupportCamera(boolean isSupportCamera) {
            this.mIsSupportCamera = isSupportCamera;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setSupportMic(boolean isSupportMic) {
            this.mIsSupportMic = isSupportMic;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setSupportLowLatencyDecodingMode(boolean isSupportLowLatencyDecodingMode) {
            this.mIsSupportLowLatencyDecodingMode = isSupportLowLatencyDecodingMode;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setSupportVoiceWaken(boolean supportVoiceWaken) {
            this.mIsSupportVoiceWaken = supportVoiceWaken;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setSupportRealWifiAddress(boolean supportRealWifiAddress) {
            this.mIsSupportRealWifiAddress = supportRealWifiAddress;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setCarCustomField(byte[] carCustomFiled) {
            if (carCustomFiled == null || carCustomFiled.length != 2) {
                com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.UCarConfig.TAG, "Car custom filed is invalid, the length must be 2 size!");
                throw new java.security.InvalidParameterException("Car custom filed is invalid");
            }
            java.lang.System.arraycopy(carCustomFiled, 0, this.mCarCustomField, 0, 2);
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setSupportStereoRecord(boolean enable) {
            this.mIsSupportStereoRecord = enable;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setCcdFilePath(java.lang.String ccdFilePath) {
            this.mCcdFilePath = ccdFilePath;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setSupportedWorkModes(com.ucar.vehiclesdk.UCarCommon.WorkMode workModes) {
            this.mSupportWorkModes = workModes;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setSupportPOINav(boolean enable) {
            this.mIsSupportPOINav = enable;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setBleRSSIThreshold(int threshold) {
            if (threshold >= 0) {
                com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.UCarConfig.TAG, "The bluetooth rssi threshold must be negative value!");
                throw new java.security.InvalidParameterException("Bluetooth rssi threshold is invalid");
            }
            if (threshold <= com.ucar.vehiclesdk.UCarConfig.MIN_ADVERTISING_RSSI_THRESHOLD) {
                com.easy.logger.EasyLog.e(com.ucar.vehiclesdk.UCarConfig.TAG, "The bluetooth rssi threshold can not be less than -80");
                throw new java.security.InvalidParameterException("Bluetooth rssi threshold is invalid");
            }
            this.mBleRSSIThreshold = threshold;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setSupportRotation(boolean enable) {
            this.mIsSupportRotation = enable;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setSupportHomeKey(boolean enable) {
            this.mIsSupportHomeKey = enable;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setSupportBackKey(boolean enable) {
            this.mIsSupportBackKey = enable;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setSupportHevc(boolean supportHevc) {
            this.mIsSupportHevc = supportHevc;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setSupportAvRawPacket(boolean bIsSupportAvRawPacket) {
            this.mIsSupportAvRawPacket = bIsSupportAvRawPacket;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig.Builder setUseCustomAudioRecord(boolean isUseCustomAudioRecord) {
            this.misUseCustomAudioRecord = isUseCustomAudioRecord;
            return this;
        }

        public com.ucar.vehiclesdk.UCarConfig build() {
            return new com.ucar.vehiclesdk.UCarConfig(this);
        }
    }
}
