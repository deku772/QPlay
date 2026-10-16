package com.google.common.base;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class Ticker {
    private static final com.google.common.base.Ticker SYSTEM_TICKER = new com.google.common.base.Ticker() { // from class: com.google.common.base.Ticker.1
        @Override // com.google.common.base.Ticker
        public long read() {
            return com.google.common.base.Platform.systemNanoTime();
        }
    };

    public abstract long read();

    protected Ticker() {
    }

    public static com.google.common.base.Ticker systemTicker() {
        return SYSTEM_TICKER;
    }
}
