package com.google.common.base;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class Joiner {
    private final java.lang.String separator;

    public static com.google.common.base.Joiner on(java.lang.String separator) {
        return new com.google.common.base.Joiner(separator);
    }

    public static com.google.common.base.Joiner on(char separator) {
        return new com.google.common.base.Joiner(java.lang.String.valueOf(separator));
    }

    private Joiner(java.lang.String separator) {
        this.separator = (java.lang.String) com.google.common.base.Preconditions.checkNotNull(separator);
    }

    private Joiner(com.google.common.base.Joiner prototype) {
        this.separator = prototype.separator;
    }

    public <A extends java.lang.Appendable> A appendTo(A a, java.lang.Iterable<?> iterable) throws java.io.IOException {
        return (A) appendTo((com.google.common.base.Joiner) a, iterable.iterator());
    }

    public <A extends java.lang.Appendable> A appendTo(A appendable, java.util.Iterator<?> parts) throws java.io.IOException {
        com.google.common.base.Preconditions.checkNotNull(appendable);
        if (parts.hasNext()) {
            appendable.append(toString(parts.next()));
            while (parts.hasNext()) {
                appendable.append(this.separator);
                appendable.append(toString(parts.next()));
            }
        }
        return appendable;
    }

    public final <A extends java.lang.Appendable> A appendTo(A a, java.lang.Object[] objArr) throws java.io.IOException {
        return (A) appendTo((com.google.common.base.Joiner) a, (java.lang.Iterable<?>) java.util.Arrays.asList(objArr));
    }

    public final <A extends java.lang.Appendable> A appendTo(A a, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj2, java.lang.Object... objArr) throws java.io.IOException {
        return (A) appendTo((com.google.common.base.Joiner) a, iterable(obj, obj2, objArr));
    }

    public final java.lang.StringBuilder appendTo(java.lang.StringBuilder builder, java.lang.Iterable<?> parts) {
        return appendTo(builder, parts.iterator());
    }

    public final java.lang.StringBuilder appendTo(java.lang.StringBuilder builder, java.util.Iterator<?> parts) {
        try {
            appendTo((com.google.common.base.Joiner) builder, parts);
            return builder;
        } catch (java.io.IOException impossible) {
            throw new java.lang.AssertionError(impossible);
        }
    }

    public final java.lang.StringBuilder appendTo(java.lang.StringBuilder builder, java.lang.Object[] parts) {
        return appendTo(builder, (java.lang.Iterable<?>) java.util.Arrays.asList(parts));
    }

    public final java.lang.StringBuilder appendTo(java.lang.StringBuilder builder, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object first, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object second, java.lang.Object... rest) {
        return appendTo(builder, iterable(first, second, rest));
    }

    public final java.lang.String join(java.lang.Iterable<?> parts) {
        return join(parts.iterator());
    }

    public final java.lang.String join(java.util.Iterator<?> parts) {
        return appendTo(new java.lang.StringBuilder(), parts).toString();
    }

    public final java.lang.String join(java.lang.Object[] parts) {
        return join(java.util.Arrays.asList(parts));
    }

    public final java.lang.String join(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object first, @org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object second, java.lang.Object... rest) {
        return join(iterable(first, second, rest));
    }

    public com.google.common.base.Joiner useForNull(final java.lang.String nullText) {
        com.google.common.base.Preconditions.checkNotNull(nullText);
        return new com.google.common.base.Joiner(this) { // from class: com.google.common.base.Joiner.1
            @Override // com.google.common.base.Joiner
            java.lang.CharSequence toString(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object part) {
                return part == null ? nullText : com.google.common.base.Joiner.this.toString(part);
            }

            @Override // com.google.common.base.Joiner
            public com.google.common.base.Joiner useForNull(java.lang.String nullText2) {
                throw new java.lang.UnsupportedOperationException("already specified useForNull");
            }

            @Override // com.google.common.base.Joiner
            public com.google.common.base.Joiner skipNulls() {
                throw new java.lang.UnsupportedOperationException("already specified useForNull");
            }
        };
    }

    public com.google.common.base.Joiner skipNulls() {
        return new com.google.common.base.Joiner(this) { // from class: com.google.common.base.Joiner.2
            @Override // com.google.common.base.Joiner
            public <A extends java.lang.Appendable> A appendTo(A appendable, java.util.Iterator<?> parts) throws java.io.IOException {
                com.google.common.base.Preconditions.checkNotNull(appendable, "appendable");
                com.google.common.base.Preconditions.checkNotNull(parts, "parts");
                while (true) {
                    if (!parts.hasNext()) {
                        break;
                    }
                    java.lang.Object part = parts.next();
                    if (part != null) {
                        appendable.append(com.google.common.base.Joiner.this.toString(part));
                        break;
                    }
                }
                while (parts.hasNext()) {
                    java.lang.Object part2 = parts.next();
                    if (part2 != null) {
                        appendable.append(com.google.common.base.Joiner.this.separator);
                        appendable.append(com.google.common.base.Joiner.this.toString(part2));
                    }
                }
                return appendable;
            }

            @Override // com.google.common.base.Joiner
            public com.google.common.base.Joiner useForNull(java.lang.String nullText) {
                throw new java.lang.UnsupportedOperationException("already specified skipNulls");
            }

            @Override // com.google.common.base.Joiner
            public com.google.common.base.Joiner.MapJoiner withKeyValueSeparator(java.lang.String kvs) {
                throw new java.lang.UnsupportedOperationException("can't use .skipNulls() with maps");
            }
        };
    }

    public com.google.common.base.Joiner.MapJoiner withKeyValueSeparator(char keyValueSeparator) {
        return withKeyValueSeparator(java.lang.String.valueOf(keyValueSeparator));
    }

    public com.google.common.base.Joiner.MapJoiner withKeyValueSeparator(java.lang.String keyValueSeparator) {
        return new com.google.common.base.Joiner.MapJoiner(keyValueSeparator);
    }

    public static final class MapJoiner {
        private final com.google.common.base.Joiner joiner;
        private final java.lang.String keyValueSeparator;

        private MapJoiner(com.google.common.base.Joiner joiner, java.lang.String keyValueSeparator) {
            this.joiner = joiner;
            this.keyValueSeparator = (java.lang.String) com.google.common.base.Preconditions.checkNotNull(keyValueSeparator);
        }

        public <A extends java.lang.Appendable> A appendTo(A a, java.util.Map<?, ?> map) throws java.io.IOException {
            return (A) appendTo((com.google.common.base.Joiner.MapJoiner) a, (java.lang.Iterable<? extends java.util.Map.Entry<?, ?>>) map.entrySet());
        }

        public java.lang.StringBuilder appendTo(java.lang.StringBuilder builder, java.util.Map<?, ?> map) {
            return appendTo(builder, (java.lang.Iterable<? extends java.util.Map.Entry<?, ?>>) map.entrySet());
        }

        public <A extends java.lang.Appendable> A appendTo(A a, java.lang.Iterable<? extends java.util.Map.Entry<?, ?>> iterable) throws java.io.IOException {
            return (A) appendTo((com.google.common.base.Joiner.MapJoiner) a, iterable.iterator());
        }

        public <A extends java.lang.Appendable> A appendTo(A appendable, java.util.Iterator<? extends java.util.Map.Entry<?, ?>> parts) throws java.io.IOException {
            com.google.common.base.Preconditions.checkNotNull(appendable);
            if (parts.hasNext()) {
                java.util.Map.Entry<?, ?> entry = parts.next();
                appendable.append(this.joiner.toString(entry.getKey()));
                appendable.append(this.keyValueSeparator);
                appendable.append(this.joiner.toString(entry.getValue()));
                while (parts.hasNext()) {
                    appendable.append(this.joiner.separator);
                    java.util.Map.Entry<?, ?> e = parts.next();
                    appendable.append(this.joiner.toString(e.getKey()));
                    appendable.append(this.keyValueSeparator);
                    appendable.append(this.joiner.toString(e.getValue()));
                }
            }
            return appendable;
        }

        public java.lang.StringBuilder appendTo(java.lang.StringBuilder builder, java.lang.Iterable<? extends java.util.Map.Entry<?, ?>> entries) {
            return appendTo(builder, entries.iterator());
        }

        public java.lang.StringBuilder appendTo(java.lang.StringBuilder builder, java.util.Iterator<? extends java.util.Map.Entry<?, ?>> entries) {
            try {
                appendTo((com.google.common.base.Joiner.MapJoiner) builder, entries);
                return builder;
            } catch (java.io.IOException impossible) {
                throw new java.lang.AssertionError(impossible);
            }
        }

        public java.lang.String join(java.util.Map<?, ?> map) {
            return join(map.entrySet());
        }

        public java.lang.String join(java.lang.Iterable<? extends java.util.Map.Entry<?, ?>> entries) {
            return join(entries.iterator());
        }

        public java.lang.String join(java.util.Iterator<? extends java.util.Map.Entry<?, ?>> entries) {
            return appendTo(new java.lang.StringBuilder(), entries).toString();
        }

        public com.google.common.base.Joiner.MapJoiner useForNull(java.lang.String nullText) {
            return new com.google.common.base.Joiner.MapJoiner(this.joiner.useForNull(nullText), this.keyValueSeparator);
        }
    }

    java.lang.CharSequence toString(java.lang.Object part) {
        com.google.common.base.Preconditions.checkNotNull(part);
        return part instanceof java.lang.CharSequence ? (java.lang.CharSequence) part : part.toString();
    }

    private static java.lang.Iterable<java.lang.Object> iterable(final java.lang.Object first, final java.lang.Object second, final java.lang.Object[] rest) {
        com.google.common.base.Preconditions.checkNotNull(rest);
        return new java.util.AbstractList<java.lang.Object>() { // from class: com.google.common.base.Joiner.3
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return rest.length + 2;
            }

            @Override // java.util.AbstractList, java.util.List
            public java.lang.Object get(int index) {
                if (index == 0) {
                    return first;
                }
                if (index == 1) {
                    return second;
                }
                return rest[index - 2];
            }
        };
    }
}
