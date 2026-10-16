package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class AtomicDouble extends java.lang.Number implements java.io.Serializable {
    private static final long serialVersionUID = 0;
    private transient java.util.concurrent.atomic.AtomicLong value;

    public AtomicDouble(double initialValue) {
        this.value = new java.util.concurrent.atomic.AtomicLong(java.lang.Double.doubleToRawLongBits(initialValue));
    }

    public AtomicDouble() {
        this(0.0d);
    }

    public final double get() {
        return java.lang.Double.longBitsToDouble(this.value.get());
    }

    public final void set(double newValue) {
        long next = java.lang.Double.doubleToRawLongBits(newValue);
        this.value.set(next);
    }

    public final void lazySet(double newValue) {
        long next = java.lang.Double.doubleToRawLongBits(newValue);
        this.value.lazySet(next);
    }

    public final double getAndSet(double newValue) {
        long next = java.lang.Double.doubleToRawLongBits(newValue);
        return java.lang.Double.longBitsToDouble(this.value.getAndSet(next));
    }

    public final boolean compareAndSet(double expect, double update) {
        return this.value.compareAndSet(java.lang.Double.doubleToRawLongBits(expect), java.lang.Double.doubleToRawLongBits(update));
    }

    public final boolean weakCompareAndSet(double expect, double update) {
        return this.value.weakCompareAndSet(java.lang.Double.doubleToRawLongBits(expect), java.lang.Double.doubleToRawLongBits(update));
    }

    public final double getAndAdd(double delta) {
        long current;
        double currentVal;
        long next;
        do {
            current = this.value.get();
            currentVal = java.lang.Double.longBitsToDouble(current);
            double nextVal = currentVal + delta;
            next = java.lang.Double.doubleToRawLongBits(nextVal);
        } while (!this.value.compareAndSet(current, next));
        return currentVal;
    }

    public final double addAndGet(double delta) {
        long current;
        double nextVal;
        long next;
        do {
            current = this.value.get();
            double currentVal = java.lang.Double.longBitsToDouble(current);
            nextVal = currentVal + delta;
            next = java.lang.Double.doubleToRawLongBits(nextVal);
        } while (!this.value.compareAndSet(current, next));
        return nextVal;
    }

    public java.lang.String toString() {
        return java.lang.Double.toString(get());
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) get();
    }

    @Override // java.lang.Number
    public long longValue() {
        return (long) get();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return (float) get();
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return get();
    }

    private void writeObject(java.io.ObjectOutputStream s) throws java.io.IOException {
        s.defaultWriteObject();
        s.writeDouble(get());
    }

    private void readObject(java.io.ObjectInputStream s) throws java.lang.ClassNotFoundException, java.io.IOException {
        s.defaultReadObject();
        this.value = new java.util.concurrent.atomic.AtomicLong();
        set(s.readDouble());
    }
}
