package com.ucar.vehiclesdk.recorder;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class AudioConfig implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.ucar.vehiclesdk.recorder.AudioConfig> CREATOR = new android.os.Parcelable.Creator<com.ucar.vehiclesdk.recorder.AudioConfig>() { // from class: com.ucar.vehiclesdk.recorder.AudioConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public com.ucar.vehiclesdk.recorder.AudioConfig createFromParcel(android.os.Parcel in) {
            return new com.ucar.vehiclesdk.recorder.AudioConfig(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public com.ucar.vehiclesdk.recorder.AudioConfig[] newArray(int size) {
            return new com.ucar.vehiclesdk.recorder.AudioConfig[size];
        }
    };
    private int mChannel;
    private int mFormat;
    private int mSampleRate;
    private int mSource;

    public java.lang.String toString() {
        return "AudioConfig{sample rate=" + this.mSampleRate + ", format=" + this.mFormat + ", source=" + this.mSource + ", channel=" + this.mChannel + '}';
    }

    public AudioConfig(int sampleRate, int format, int source, int channel) {
        this.mSampleRate = com.ucar.databus.proto.UCarProto.SampleRate.SAMPLE_RATE_8000_VALUE;
        this.mFormat = 2;
        this.mSource = 3;
        this.mChannel = 3;
        this.mSampleRate = sampleRate;
        this.mFormat = format;
        this.mSource = source;
        this.mChannel = channel;
    }

    protected AudioConfig(android.os.Parcel in) {
        this.mSampleRate = com.ucar.databus.proto.UCarProto.SampleRate.SAMPLE_RATE_8000_VALUE;
        this.mFormat = 2;
        this.mSource = 3;
        this.mChannel = 3;
        this.mSampleRate = in.readInt();
        this.mFormat = in.readInt();
        this.mSource = in.readInt();
        this.mChannel = in.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel dest, int flags) {
        dest.writeInt(this.mSampleRate);
        dest.writeInt(this.mFormat);
        dest.writeInt(this.mSource);
        dest.writeInt(this.mChannel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static com.ucar.vehiclesdk.recorder.AudioConfig getCarConfig(com.ucar.vehiclesdk.UCarCommon.AudioFormat format) {
        return new com.ucar.vehiclesdk.recorder.AudioConfig(format.getSampleRate(), format.getEncodingFormat(), 1, format.getChannelConfig());
    }

    public int getSampleRate() {
        return this.mSampleRate;
    }

    public void setSampleRate(int sampleRate) {
        this.mSampleRate = sampleRate;
    }

    public int getFormat() {
        return this.mFormat;
    }

    public void setFormat(int format) {
        this.mFormat = format;
    }

    public int getSource() {
        return this.mSource;
    }

    public void setSource(int source) {
        this.mSource = source;
    }

    public int getChannel() {
        return this.mChannel;
    }

    public void setChannel(int channel) {
        this.mChannel = channel;
    }
}
