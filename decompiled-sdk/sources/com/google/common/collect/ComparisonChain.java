package com.google.common.collect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class ComparisonChain {
    private static final com.google.common.collect.ComparisonChain ACTIVE = new com.google.common.collect.ComparisonChain() { // from class: com.google.common.collect.ComparisonChain.1
        @Override // com.google.common.collect.ComparisonChain
        public com.google.common.collect.ComparisonChain compare(java.lang.Comparable left, java.lang.Comparable right) {
            return classify(left.compareTo(right));
        }

        @Override // com.google.common.collect.ComparisonChain
        public <T> com.google.common.collect.ComparisonChain compare(@org.checkerframework.checker.nullness.compatqual.NullableDecl T left, @org.checkerframework.checker.nullness.compatqual.NullableDecl T right, java.util.Comparator<T> comparator) {
            return classify(comparator.compare(left, right));
        }

        @Override // com.google.common.collect.ComparisonChain
        public com.google.common.collect.ComparisonChain compare(int left, int right) {
            return classify(com.google.common.primitives.Ints.compare(left, right));
        }

        @Override // com.google.common.collect.ComparisonChain
        public com.google.common.collect.ComparisonChain compare(long left, long right) {
            return classify(com.google.common.primitives.Longs.compare(left, right));
        }

        @Override // com.google.common.collect.ComparisonChain
        public com.google.common.collect.ComparisonChain compare(float left, float right) {
            return classify(java.lang.Float.compare(left, right));
        }

        @Override // com.google.common.collect.ComparisonChain
        public com.google.common.collect.ComparisonChain compare(double left, double right) {
            return classify(java.lang.Double.compare(left, right));
        }

        @Override // com.google.common.collect.ComparisonChain
        public com.google.common.collect.ComparisonChain compareTrueFirst(boolean left, boolean right) {
            return classify(com.google.common.primitives.Booleans.compare(right, left));
        }

        @Override // com.google.common.collect.ComparisonChain
        public com.google.common.collect.ComparisonChain compareFalseFirst(boolean left, boolean right) {
            return classify(com.google.common.primitives.Booleans.compare(left, right));
        }

        com.google.common.collect.ComparisonChain classify(int result) {
            if (result < 0) {
                return com.google.common.collect.ComparisonChain.LESS;
            }
            return result > 0 ? com.google.common.collect.ComparisonChain.GREATER : com.google.common.collect.ComparisonChain.ACTIVE;
        }

        @Override // com.google.common.collect.ComparisonChain
        public int result() {
            return 0;
        }
    };
    private static final com.google.common.collect.ComparisonChain LESS = new com.google.common.collect.ComparisonChain.InactiveComparisonChain(-1);
    private static final com.google.common.collect.ComparisonChain GREATER = new com.google.common.collect.ComparisonChain.InactiveComparisonChain(1);

    public abstract com.google.common.collect.ComparisonChain compare(double d, double d2);

    public abstract com.google.common.collect.ComparisonChain compare(float f, float f2);

    public abstract com.google.common.collect.ComparisonChain compare(int i, int i2);

    public abstract com.google.common.collect.ComparisonChain compare(long j, long j2);

    public abstract com.google.common.collect.ComparisonChain compare(java.lang.Comparable<?> comparable, java.lang.Comparable<?> comparable2);

    public abstract <T> com.google.common.collect.ComparisonChain compare(@org.checkerframework.checker.nullness.compatqual.NullableDecl T t, @org.checkerframework.checker.nullness.compatqual.NullableDecl T t2, java.util.Comparator<T> comparator);

    public abstract com.google.common.collect.ComparisonChain compareFalseFirst(boolean z, boolean z2);

    public abstract com.google.common.collect.ComparisonChain compareTrueFirst(boolean z, boolean z2);

    public abstract int result();

    private ComparisonChain() {
    }

    public static com.google.common.collect.ComparisonChain start() {
        return ACTIVE;
    }

    private static final class InactiveComparisonChain extends com.google.common.collect.ComparisonChain {
        final int result;

        InactiveComparisonChain(int result) {
            super();
            this.result = result;
        }

        @Override // com.google.common.collect.ComparisonChain
        public com.google.common.collect.ComparisonChain compare(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Comparable left, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Comparable right) {
            return this;
        }

        @Override // com.google.common.collect.ComparisonChain
        public <T> com.google.common.collect.ComparisonChain compare(@org.checkerframework.checker.nullness.compatqual.NullableDecl T left, @org.checkerframework.checker.nullness.compatqual.NullableDecl T right, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.util.Comparator<T> comparator) {
            return this;
        }

        @Override // com.google.common.collect.ComparisonChain
        public com.google.common.collect.ComparisonChain compare(int left, int right) {
            return this;
        }

        @Override // com.google.common.collect.ComparisonChain
        public com.google.common.collect.ComparisonChain compare(long left, long right) {
            return this;
        }

        @Override // com.google.common.collect.ComparisonChain
        public com.google.common.collect.ComparisonChain compare(float left, float right) {
            return this;
        }

        @Override // com.google.common.collect.ComparisonChain
        public com.google.common.collect.ComparisonChain compare(double left, double right) {
            return this;
        }

        @Override // com.google.common.collect.ComparisonChain
        public com.google.common.collect.ComparisonChain compareTrueFirst(boolean left, boolean right) {
            return this;
        }

        @Override // com.google.common.collect.ComparisonChain
        public com.google.common.collect.ComparisonChain compareFalseFirst(boolean left, boolean right) {
            return this;
        }

        @Override // com.google.common.collect.ComparisonChain
        public int result() {
            return this.result;
        }
    }

    @java.lang.Deprecated
    public final com.google.common.collect.ComparisonChain compare(java.lang.Boolean left, java.lang.Boolean right) {
        return compareFalseFirst(left.booleanValue(), right.booleanValue());
    }
}
