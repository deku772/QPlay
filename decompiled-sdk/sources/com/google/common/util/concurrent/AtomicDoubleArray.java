package com.google.common.util.concurrent;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class AtomicDoubleArray implements java.io.Serializable {
    private static final long serialVersionUID = 0;
    private transient java.util.concurrent.atomic.AtomicLongArray longs;

    public AtomicDoubleArray(int length) {
        this.longs = new java.util.concurrent.atomic.AtomicLongArray(length);
    }

    public AtomicDoubleArray(double[] array) {
        int len = array.length;
        long[] longArray = new long[len];
        for (int i = 0; i < len; i++) {
            longArray[i] = java.lang.Double.doubleToRawLongBits(array[i]);
        }
        this.longs = new java.util.concurrent.atomic.AtomicLongArray(longArray);
    }

    public final int length() {
        return this.longs.length();
    }

    public final double get(int i) {
        return java.lang.Double.longBitsToDouble(this.longs.get(i));
    }

    public final void set(int i, double newValue) {
        long next = java.lang.Double.doubleToRawLongBits(newValue);
        this.longs.set(i, next);
    }

    public final void lazySet(int i, double newValue) {
        long next = java.lang.Double.doubleToRawLongBits(newValue);
        this.longs.lazySet(i, next);
    }

    public final double getAndSet(int i, double newValue) {
        long next = java.lang.Double.doubleToRawLongBits(newValue);
        return java.lang.Double.longBitsToDouble(this.longs.getAndSet(i, next));
    }

    public final boolean compareAndSet(int i, double expect, double update) {
        return this.longs.compareAndSet(i, java.lang.Double.doubleToRawLongBits(expect), java.lang.Double.doubleToRawLongBits(update));
    }

    public final boolean weakCompareAndSet(int i, double expect, double update) {
        return this.longs.weakCompareAndSet(i, java.lang.Double.doubleToRawLongBits(expect), java.lang.Double.doubleToRawLongBits(update));
    }

    public final double getAndAdd(int i, double delta) {
        long current;
        double currentVal;
        long next;
        do {
            current = this.longs.get(i);
            currentVal = java.lang.Double.longBitsToDouble(current);
            double nextVal = currentVal + delta;
            next = java.lang.Double.doubleToRawLongBits(nextVal);
        } while (!this.longs.compareAndSet(i, current, next));
        return currentVal;
    }

    public double addAndGet(int i, double delta) {
        long current;
        double nextVal;
        long next;
        do {
            current = this.longs.get(i);
            double currentVal = java.lang.Double.longBitsToDouble(current);
            nextVal = currentVal + delta;
            next = java.lang.Double.doubleToRawLongBits(nextVal);
        } while (!this.longs.compareAndSet(i, current, next));
        return nextVal;
    }

    public java.lang.String toString() {
        int iMax = length() - 1;
        if (iMax == -1) {
            return "[]";
        }
        java.lang.StringBuilder b = new java.lang.StringBuilder((iMax + 1) * 19);
        b.append('[');
        int i = 0;
        while (true) {
            b.append(java.lang.Double.longBitsToDouble(this.longs.get(i)));
            if (i == iMax) {
                return b.append(']').toString();
            }
            b.append(',').append(' ');
            i++;
        }
    }

    private void writeObject(java.io.ObjectOutputStream s) throws java.io.IOException {
        s.defaultWriteObject();
        int length = length();
        s.writeInt(length);
        for (int i = 0; i < length; i++) {
            s.writeDouble(get(i));
        }
    }

    private void readObject(java.io.ObjectInputStream s) throws java.lang.ClassNotFoundException, java.io.IOException {
        s.defaultReadObject();
        int length = s.readInt();
        com.google.common.primitives.ImmutableLongArray.Builder builder = com.google.common.primitives.ImmutableLongArray.builder();
        for (int i = 0; i < length; i++) {
            builder.add(java.lang.Double.doubleToRawLongBits(s.readDouble()));
        }
        this.longs = new java.util.concurrent.atomic.AtomicLongArray(builder.build().toArray());
    }
}
