package edu.umd.cs.findbugs.annotations;

@java.lang.Deprecated
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public enum Priority {
    HIGH(1),
    MEDIUM(2),
    LOW(3),
    IGNORE(5);

    private final int priorityValue;

    public int getPriorityValue() {
        return this.priorityValue;
    }

    Priority(int p) {
        this.priorityValue = p;
    }
}
