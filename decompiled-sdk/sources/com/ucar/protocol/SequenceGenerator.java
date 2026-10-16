package com.ucar.protocol;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class SequenceGenerator {
    private static final java.util.concurrent.atomic.AtomicInteger ID = new java.util.concurrent.atomic.AtomicInteger(1);

    public static int getId() {
        return ID.getAndIncrement();
    }
}
