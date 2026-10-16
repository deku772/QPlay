package com.google.common.math;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Stats implements java.io.Serializable {
    static final int BYTES = 40;
    private static final long serialVersionUID = 0;
    private final long count;
    private final double max;
    private final double mean;
    private final double min;
    private final double sumOfSquaresOfDeltas;

    Stats(long count, double mean, double sumOfSquaresOfDeltas, double min, double max) {
        this.count = count;
        this.mean = mean;
        this.sumOfSquaresOfDeltas = sumOfSquaresOfDeltas;
        this.min = min;
        this.max = max;
    }

    public static com.google.common.math.Stats of(java.lang.Iterable<? extends java.lang.Number> values) {
        com.google.common.math.StatsAccumulator accumulator = new com.google.common.math.StatsAccumulator();
        accumulator.addAll(values);
        return accumulator.snapshot();
    }

    public static com.google.common.math.Stats of(java.util.Iterator<? extends java.lang.Number> values) {
        com.google.common.math.StatsAccumulator accumulator = new com.google.common.math.StatsAccumulator();
        accumulator.addAll(values);
        return accumulator.snapshot();
    }

    public static com.google.common.math.Stats of(double... values) {
        com.google.common.math.StatsAccumulator acummulator = new com.google.common.math.StatsAccumulator();
        acummulator.addAll(values);
        return acummulator.snapshot();
    }

    public static com.google.common.math.Stats of(int... values) {
        com.google.common.math.StatsAccumulator acummulator = new com.google.common.math.StatsAccumulator();
        acummulator.addAll(values);
        return acummulator.snapshot();
    }

    public static com.google.common.math.Stats of(long... values) {
        com.google.common.math.StatsAccumulator acummulator = new com.google.common.math.StatsAccumulator();
        acummulator.addAll(values);
        return acummulator.snapshot();
    }

    public long count() {
        return this.count;
    }

    public double mean() {
        com.google.common.base.Preconditions.checkState(this.count != 0);
        return this.mean;
    }

    public double sum() {
        return this.mean * this.count;
    }

    public double populationVariance() {
        com.google.common.base.Preconditions.checkState(this.count > 0);
        if (java.lang.Double.isNaN(this.sumOfSquaresOfDeltas)) {
            return Double.NaN;
        }
        if (this.count == 1) {
            return 0.0d;
        }
        return com.google.common.math.DoubleUtils.ensureNonNegative(this.sumOfSquaresOfDeltas) / count();
    }

    public double populationStandardDeviation() {
        return java.lang.Math.sqrt(populationVariance());
    }

    public double sampleVariance() {
        com.google.common.base.Preconditions.checkState(this.count > 1);
        if (java.lang.Double.isNaN(this.sumOfSquaresOfDeltas)) {
            return Double.NaN;
        }
        return com.google.common.math.DoubleUtils.ensureNonNegative(this.sumOfSquaresOfDeltas) / (this.count - 1);
    }

    public double sampleStandardDeviation() {
        return java.lang.Math.sqrt(sampleVariance());
    }

    public double min() {
        com.google.common.base.Preconditions.checkState(this.count != 0);
        return this.min;
    }

    public double max() {
        com.google.common.base.Preconditions.checkState(this.count != 0);
        return this.max;
    }

    public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        com.google.common.math.Stats other = (com.google.common.math.Stats) obj;
        return this.count == other.count && java.lang.Double.doubleToLongBits(this.mean) == java.lang.Double.doubleToLongBits(other.mean) && java.lang.Double.doubleToLongBits(this.sumOfSquaresOfDeltas) == java.lang.Double.doubleToLongBits(other.sumOfSquaresOfDeltas) && java.lang.Double.doubleToLongBits(this.min) == java.lang.Double.doubleToLongBits(other.min) && java.lang.Double.doubleToLongBits(this.max) == java.lang.Double.doubleToLongBits(other.max);
    }

    public int hashCode() {
        return com.google.common.base.Objects.hashCode(java.lang.Long.valueOf(this.count), java.lang.Double.valueOf(this.mean), java.lang.Double.valueOf(this.sumOfSquaresOfDeltas), java.lang.Double.valueOf(this.min), java.lang.Double.valueOf(this.max));
    }

    public java.lang.String toString() {
        if (count() > 0) {
            return com.google.common.base.MoreObjects.toStringHelper(this).add("count", this.count).add("mean", this.mean).add("populationStandardDeviation", populationStandardDeviation()).add("min", this.min).add("max", this.max).toString();
        }
        return com.google.common.base.MoreObjects.toStringHelper(this).add("count", this.count).toString();
    }

    double sumOfSquaresOfDeltas() {
        return this.sumOfSquaresOfDeltas;
    }

    public static double meanOf(java.lang.Iterable<? extends java.lang.Number> values) {
        return meanOf(values.iterator());
    }

    public static double meanOf(java.util.Iterator<? extends java.lang.Number> values) {
        com.google.common.base.Preconditions.checkArgument(values.hasNext());
        long count = 1;
        double mean = values.next().doubleValue();
        while (values.hasNext()) {
            double value = values.next().doubleValue();
            count++;
            if (com.google.common.primitives.Doubles.isFinite(value) && com.google.common.primitives.Doubles.isFinite(mean)) {
                mean += (value - mean) / count;
            } else {
                mean = com.google.common.math.StatsAccumulator.calculateNewMeanNonFinite(mean, value);
            }
        }
        return mean;
    }

    public static double meanOf(double... values) {
        com.google.common.base.Preconditions.checkArgument(values.length > 0);
        double mean = values[0];
        for (int index = 1; index < values.length; index++) {
            double value = values[index];
            if (com.google.common.primitives.Doubles.isFinite(value) && com.google.common.primitives.Doubles.isFinite(mean)) {
                mean += (value - mean) / (index + 1);
            } else {
                mean = com.google.common.math.StatsAccumulator.calculateNewMeanNonFinite(mean, value);
            }
        }
        return mean;
    }

    public static double meanOf(int... values) {
        com.google.common.base.Preconditions.checkArgument(values.length > 0);
        double mean = values[0];
        for (int index = 1; index < values.length; index++) {
            double value = values[index];
            if (com.google.common.primitives.Doubles.isFinite(value) && com.google.common.primitives.Doubles.isFinite(mean)) {
                mean += (value - mean) / (index + 1);
            } else {
                mean = com.google.common.math.StatsAccumulator.calculateNewMeanNonFinite(mean, value);
            }
        }
        return mean;
    }

    public static double meanOf(long... values) {
        com.google.common.base.Preconditions.checkArgument(values.length > 0);
        double mean = values[0];
        for (int index = 1; index < values.length; index++) {
            double value = values[index];
            if (com.google.common.primitives.Doubles.isFinite(value) && com.google.common.primitives.Doubles.isFinite(mean)) {
                mean += (value - mean) / (index + 1);
            } else {
                mean = com.google.common.math.StatsAccumulator.calculateNewMeanNonFinite(mean, value);
            }
        }
        return mean;
    }

    public byte[] toByteArray() {
        java.nio.ByteBuffer buff = java.nio.ByteBuffer.allocate(40).order(java.nio.ByteOrder.LITTLE_ENDIAN);
        writeTo(buff);
        return buff.array();
    }

    void writeTo(java.nio.ByteBuffer buffer) {
        com.google.common.base.Preconditions.checkNotNull(buffer);
        com.google.common.base.Preconditions.checkArgument(buffer.remaining() >= 40, "Expected at least Stats.BYTES = %s remaining , got %s", 40, buffer.remaining());
        buffer.putLong(this.count).putDouble(this.mean).putDouble(this.sumOfSquaresOfDeltas).putDouble(this.min).putDouble(this.max);
    }

    public static com.google.common.math.Stats fromByteArray(byte[] byteArray) {
        com.google.common.base.Preconditions.checkNotNull(byteArray);
        com.google.common.base.Preconditions.checkArgument(byteArray.length == 40, "Expected Stats.BYTES = %s remaining , got %s", 40, byteArray.length);
        return readFrom(java.nio.ByteBuffer.wrap(byteArray).order(java.nio.ByteOrder.LITTLE_ENDIAN));
    }

    static com.google.common.math.Stats readFrom(java.nio.ByteBuffer buffer) {
        com.google.common.base.Preconditions.checkNotNull(buffer);
        com.google.common.base.Preconditions.checkArgument(buffer.remaining() >= 40, "Expected at least Stats.BYTES = %s remaining , got %s", 40, buffer.remaining());
        return new com.google.common.math.Stats(buffer.getLong(), buffer.getDouble(), buffer.getDouble(), buffer.getDouble(), buffer.getDouble());
    }
}
