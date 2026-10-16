package com.google.common.base;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class MoreObjects {
    public static <T> T firstNonNull(@org.checkerframework.checker.nullness.compatqual.NullableDecl T first, @org.checkerframework.checker.nullness.compatqual.NullableDecl T second) {
        if (first != null) {
            return first;
        }
        if (second != null) {
            return second;
        }
        throw new java.lang.NullPointerException("Both parameters are null");
    }

    public static com.google.common.base.MoreObjects.ToStringHelper toStringHelper(java.lang.Object self) {
        return new com.google.common.base.MoreObjects.ToStringHelper(self.getClass().getSimpleName());
    }

    public static com.google.common.base.MoreObjects.ToStringHelper toStringHelper(java.lang.Class<?> clazz) {
        return new com.google.common.base.MoreObjects.ToStringHelper(clazz.getSimpleName());
    }

    public static com.google.common.base.MoreObjects.ToStringHelper toStringHelper(java.lang.String className) {
        return new com.google.common.base.MoreObjects.ToStringHelper(className);
    }

    public static final class ToStringHelper {
        private final java.lang.String className;
        private final com.google.common.base.MoreObjects.ToStringHelper.ValueHolder holderHead;
        private com.google.common.base.MoreObjects.ToStringHelper.ValueHolder holderTail;
        private boolean omitNullValues;

        private ToStringHelper(java.lang.String className) {
            com.google.common.base.MoreObjects.ToStringHelper.ValueHolder valueHolder = new com.google.common.base.MoreObjects.ToStringHelper.ValueHolder();
            this.holderHead = valueHolder;
            this.holderTail = valueHolder;
            this.omitNullValues = false;
            this.className = (java.lang.String) com.google.common.base.Preconditions.checkNotNull(className);
        }

        public com.google.common.base.MoreObjects.ToStringHelper omitNullValues() {
            this.omitNullValues = true;
            return this;
        }

        public com.google.common.base.MoreObjects.ToStringHelper add(java.lang.String name, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object value) {
            return addHolder(name, value);
        }

        public com.google.common.base.MoreObjects.ToStringHelper add(java.lang.String name, boolean value) {
            return addHolder(name, java.lang.String.valueOf(value));
        }

        public com.google.common.base.MoreObjects.ToStringHelper add(java.lang.String name, char value) {
            return addHolder(name, java.lang.String.valueOf(value));
        }

        public com.google.common.base.MoreObjects.ToStringHelper add(java.lang.String name, double value) {
            return addHolder(name, java.lang.String.valueOf(value));
        }

        public com.google.common.base.MoreObjects.ToStringHelper add(java.lang.String name, float value) {
            return addHolder(name, java.lang.String.valueOf(value));
        }

        public com.google.common.base.MoreObjects.ToStringHelper add(java.lang.String name, int value) {
            return addHolder(name, java.lang.String.valueOf(value));
        }

        public com.google.common.base.MoreObjects.ToStringHelper add(java.lang.String name, long value) {
            return addHolder(name, java.lang.String.valueOf(value));
        }

        public com.google.common.base.MoreObjects.ToStringHelper addValue(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object value) {
            return addHolder(value);
        }

        public com.google.common.base.MoreObjects.ToStringHelper addValue(boolean value) {
            return addHolder(java.lang.String.valueOf(value));
        }

        public com.google.common.base.MoreObjects.ToStringHelper addValue(char value) {
            return addHolder(java.lang.String.valueOf(value));
        }

        public com.google.common.base.MoreObjects.ToStringHelper addValue(double value) {
            return addHolder(java.lang.String.valueOf(value));
        }

        public com.google.common.base.MoreObjects.ToStringHelper addValue(float value) {
            return addHolder(java.lang.String.valueOf(value));
        }

        public com.google.common.base.MoreObjects.ToStringHelper addValue(int value) {
            return addHolder(java.lang.String.valueOf(value));
        }

        public com.google.common.base.MoreObjects.ToStringHelper addValue(long value) {
            return addHolder(java.lang.String.valueOf(value));
        }

        public java.lang.String toString() {
            boolean omitNullValuesSnapshot = this.omitNullValues;
            java.lang.String nextSeparator = com.share.connect.ShareLinkService.ACTION_INIT_SERVICE;
            java.lang.StringBuilder builder = new java.lang.StringBuilder(32).append(this.className).append('{');
            for (com.google.common.base.MoreObjects.ToStringHelper.ValueHolder valueHolder = this.holderHead.next; valueHolder != null; valueHolder = valueHolder.next) {
                java.lang.Object value = valueHolder.value;
                if (!omitNullValuesSnapshot || value != null) {
                    builder.append(nextSeparator);
                    nextSeparator = ", ";
                    if (valueHolder.name != null) {
                        builder.append(valueHolder.name).append('=');
                    }
                    if (value != null && value.getClass().isArray()) {
                        java.lang.Object[] objectArray = {value};
                        java.lang.String arrayString = java.util.Arrays.deepToString(objectArray);
                        builder.append((java.lang.CharSequence) arrayString, 1, arrayString.length() - 1);
                    } else {
                        builder.append(value);
                    }
                }
            }
            return builder.append('}').toString();
        }

        private com.google.common.base.MoreObjects.ToStringHelper.ValueHolder addHolder() {
            com.google.common.base.MoreObjects.ToStringHelper.ValueHolder valueHolder = new com.google.common.base.MoreObjects.ToStringHelper.ValueHolder();
            this.holderTail.next = valueHolder;
            this.holderTail = valueHolder;
            return valueHolder;
        }

        private com.google.common.base.MoreObjects.ToStringHelper addHolder(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object value) {
            com.google.common.base.MoreObjects.ToStringHelper.ValueHolder valueHolder = addHolder();
            valueHolder.value = value;
            return this;
        }

        private com.google.common.base.MoreObjects.ToStringHelper addHolder(java.lang.String name, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object value) {
            com.google.common.base.MoreObjects.ToStringHelper.ValueHolder valueHolder = addHolder();
            valueHolder.value = value;
            valueHolder.name = (java.lang.String) com.google.common.base.Preconditions.checkNotNull(name);
            return this;
        }

        private static final class ValueHolder {

            @org.checkerframework.checker.nullness.compatqual.NullableDecl
            java.lang.String name;

            @org.checkerframework.checker.nullness.compatqual.NullableDecl
            com.google.common.base.MoreObjects.ToStringHelper.ValueHolder next;

            @org.checkerframework.checker.nullness.compatqual.NullableDecl
            java.lang.Object value;

            private ValueHolder() {
            }
        }
    }

    private MoreObjects() {
    }
}
