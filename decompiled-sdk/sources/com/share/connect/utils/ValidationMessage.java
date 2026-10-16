package com.share.connect.utils;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class ValidationMessage {
    private java.lang.String authentication;
    private long deadline;
    private java.lang.String deviceId;

    public java.lang.String getDeviceId() {
        return this.deviceId;
    }

    public void setDeviceId(java.lang.String deviceId) {
        this.deviceId = deviceId;
    }

    public java.lang.String getAuthentication() {
        return this.authentication;
    }

    public void setAuthentication(java.lang.String authentication) {
        this.authentication = authentication;
    }

    public long getDeadline() {
        return this.deadline;
    }

    public void setDeadline(long deadline) {
        this.deadline = deadline;
    }

    public java.lang.String toString() {
        return "ValidationMessage{deviceId='" + this.deviceId + "', authentication='" + this.authentication + "', deadline=" + this.deadline + '}';
    }
}
