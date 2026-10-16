package com.ucar.vehiclesdk.player;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class VideoBufferUnit {
    private java.nio.ByteBuffer data;
    private boolean isKeyFrame;
    private long presentationTimeUs;

    public VideoBufferUnit(java.nio.ByteBuffer data, long timeUs, boolean isKeyFrame) {
        this.data = data;
        this.presentationTimeUs = timeUs;
        this.isKeyFrame = isKeyFrame;
    }

    public void reuse(java.nio.ByteBuffer data, long timeUs, boolean isKeyFrame) {
        this.data = data;
        this.presentationTimeUs = timeUs;
        this.isKeyFrame = isKeyFrame;
    }

    public void reuse(long timeUs, boolean isKeyFrame) {
        this.presentationTimeUs = timeUs;
        this.isKeyFrame = isKeyFrame;
    }

    public java.nio.ByteBuffer data() {
        return this.data;
    }

    public long presentationTimeUs() {
        return this.presentationTimeUs;
    }

    public boolean isKeyFrame() {
        return this.isKeyFrame;
    }
}
