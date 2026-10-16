package edu.umd.cs.findbugs.annotations;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public enum Confidence {
    HIGH(1),
    MEDIUM(2),
    LOW(3),
    IGNORE(5);

    private final int confidenceValue;

    @javax.annotation.Nonnull
    public static edu.umd.cs.findbugs.annotations.Confidence getConfidence(int prio) {
        for (edu.umd.cs.findbugs.annotations.Confidence c : values()) {
            if (prio <= c.confidenceValue) {
                return c;
            }
        }
        return IGNORE;
    }

    public int getConfidenceValue() {
        return this.confidenceValue;
    }

    Confidence(int p) {
        this.confidenceValue = p;
    }
}
