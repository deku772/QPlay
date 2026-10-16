package com.ucar.protocol;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public enum CmdCategory {
    NONE(0),
    CONTROL(1),
    SENSOR(2),
    AUTH(3),
    AUDIO(4),
    VIDEO(5),
    CERT(6),
    ACK(7);

    private final int mValue;

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(java.lang.Object obj) {
        return super.compareTo((com.ucar.protocol.CmdCategory) obj);
    }

    public final int getValue() {
        return this.mValue;
    }

    CmdCategory(int value) {
        this.mValue = value;
    }
}
