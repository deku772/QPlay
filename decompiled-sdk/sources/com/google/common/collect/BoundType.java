package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public enum BoundType {
    OPEN(false),
    CLOSED(true);

    final boolean inclusive;

    BoundType(boolean inclusive) {
        this.inclusive = inclusive;
    }

    static com.google.common.collect.BoundType forBoolean(boolean inclusive) {
        return inclusive ? CLOSED : OPEN;
    }

    com.google.common.collect.BoundType flip() {
        return forBoolean(!this.inclusive);
    }
}
