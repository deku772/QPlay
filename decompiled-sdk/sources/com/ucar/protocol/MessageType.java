package com.ucar.protocol;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public enum MessageType {
    SEND(0),
    REQ(1),
    RES(2),
    SEND_SYNC(3);

    private final int mValue;

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(java.lang.Object obj) {
        return super.compareTo((com.ucar.protocol.MessageType) obj);
    }

    public final int getValue() {
        return this.mValue;
    }

    MessageType(int value) {
        this.mValue = value;
    }
}
