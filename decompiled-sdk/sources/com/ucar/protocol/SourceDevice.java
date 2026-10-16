package com.ucar.protocol;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public enum SourceDevice {
    CAR(0),
    PHONE(1);

    private final int mValue;

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(java.lang.Object obj) {
        return super.compareTo((com.ucar.protocol.SourceDevice) obj);
    }

    public final int getValue() {
        return this.mValue;
    }

    SourceDevice(int value) {
        this.mValue = value;
    }
}
