package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class ForwardingObject {
    protected abstract java.lang.Object delegate();

    protected ForwardingObject() {
    }

    public java.lang.String toString() {
        return delegate().toString();
    }
}
