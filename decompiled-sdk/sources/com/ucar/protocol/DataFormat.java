package com.ucar.protocol;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public enum DataFormat {
    RAW(0),
    PB3(1);

    private final int mValue;

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(java.lang.Object obj) {
        return super.compareTo((com.ucar.protocol.DataFormat) obj);
    }

    public final int getValue() {
        return this.mValue;
    }

    DataFormat(int value) {
        this.mValue = value;
    }
}
