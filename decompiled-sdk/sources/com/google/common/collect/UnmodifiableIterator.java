package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class UnmodifiableIterator<E> implements java.util.Iterator<E> {
    protected UnmodifiableIterator() {
    }

    @Override // java.util.Iterator
    @java.lang.Deprecated
    public final void remove() {
        throw new java.lang.UnsupportedOperationException();
    }
}
