package com.google.common.base;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Predicates {
    private Predicates() {
    }

    public static <T> com.google.common.base.Predicate<T> alwaysTrue() {
        return com.google.common.base.Predicates.ObjectPredicate.ALWAYS_TRUE.withNarrowedType();
    }

    public static <T> com.google.common.base.Predicate<T> alwaysFalse() {
        return com.google.common.base.Predicates.ObjectPredicate.ALWAYS_FALSE.withNarrowedType();
    }

    public static <T> com.google.common.base.Predicate<T> isNull() {
        return com.google.common.base.Predicates.ObjectPredicate.IS_NULL.withNarrowedType();
    }

    public static <T> com.google.common.base.Predicate<T> notNull() {
        return com.google.common.base.Predicates.ObjectPredicate.NOT_NULL.withNarrowedType();
    }

    public static <T> com.google.common.base.Predicate<T> not(com.google.common.base.Predicate<T> predicate) {
        return new com.google.common.base.Predicates.NotPredicate(predicate);
    }

    public static <T> com.google.common.base.Predicate<T> and(java.lang.Iterable<? extends com.google.common.base.Predicate<? super T>> components) {
        return new com.google.common.base.Predicates.AndPredicate(defensiveCopy(components));
    }

    @java.lang.SafeVarargs
    public static <T> com.google.common.base.Predicate<T> and(com.google.common.base.Predicate<? super T>... components) {
        return new com.google.common.base.Predicates.AndPredicate(defensiveCopy(components));
    }

    public static <T> com.google.common.base.Predicate<T> and(com.google.common.base.Predicate<? super T> first, com.google.common.base.Predicate<? super T> second) {
        return new com.google.common.base.Predicates.AndPredicate(asList((com.google.common.base.Predicate) com.google.common.base.Preconditions.checkNotNull(first), (com.google.common.base.Predicate) com.google.common.base.Preconditions.checkNotNull(second)));
    }

    public static <T> com.google.common.base.Predicate<T> or(java.lang.Iterable<? extends com.google.common.base.Predicate<? super T>> components) {
        return new com.google.common.base.Predicates.OrPredicate(defensiveCopy(components));
    }

    @java.lang.SafeVarargs
    public static <T> com.google.common.base.Predicate<T> or(com.google.common.base.Predicate<? super T>... components) {
        return new com.google.common.base.Predicates.OrPredicate(defensiveCopy(components));
    }

    public static <T> com.google.common.base.Predicate<T> or(com.google.common.base.Predicate<? super T> first, com.google.common.base.Predicate<? super T> second) {
        return new com.google.common.base.Predicates.OrPredicate(asList((com.google.common.base.Predicate) com.google.common.base.Preconditions.checkNotNull(first), (com.google.common.base.Predicate) com.google.common.base.Preconditions.checkNotNull(second)));
    }

    public static <T> com.google.common.base.Predicate<T> equalTo(@org.checkerframework.checker.nullness.compatqual.NullableDecl T target) {
        return target == null ? isNull() : new com.google.common.base.Predicates.IsEqualToPredicate(target);
    }

    public static com.google.common.base.Predicate<java.lang.Object> instanceOf(java.lang.Class<?> clazz) {
        return new com.google.common.base.Predicates.InstanceOfPredicate(clazz);
    }

    public static com.google.common.base.Predicate<java.lang.Class<?>> subtypeOf(java.lang.Class<?> clazz) {
        return new com.google.common.base.Predicates.SubtypeOfPredicate(clazz);
    }

    public static <T> com.google.common.base.Predicate<T> in(java.util.Collection<? extends T> target) {
        return new com.google.common.base.Predicates.InPredicate(target);
    }

    public static <A, B> com.google.common.base.Predicate<A> compose(com.google.common.base.Predicate<B> predicate, com.google.common.base.Function<A, ? extends B> function) {
        return new com.google.common.base.Predicates.CompositionPredicate(predicate, function);
    }

    public static com.google.common.base.Predicate<java.lang.CharSequence> containsPattern(java.lang.String pattern) {
        return new com.google.common.base.Predicates.ContainsPatternFromStringPredicate(pattern);
    }

    public static com.google.common.base.Predicate<java.lang.CharSequence> contains(java.util.regex.Pattern pattern) {
        return new com.google.common.base.Predicates.ContainsPatternPredicate(new com.google.common.base.JdkPattern(pattern));
    }

    enum ObjectPredicate implements com.google.common.base.Predicate<java.lang.Object> {
        ALWAYS_TRUE { // from class: com.google.common.base.Predicates.ObjectPredicate.1
            @Override // com.google.common.base.Predicate
            public boolean apply(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
                return true;
            }

            @Override // java.lang.Enum
            public java.lang.String toString() {
                return "Predicates.alwaysTrue()";
            }
        },
        ALWAYS_FALSE { // from class: com.google.common.base.Predicates.ObjectPredicate.2
            @Override // com.google.common.base.Predicate
            public boolean apply(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
                return false;
            }

            @Override // java.lang.Enum
            public java.lang.String toString() {
                return "Predicates.alwaysFalse()";
            }
        },
        IS_NULL { // from class: com.google.common.base.Predicates.ObjectPredicate.3
            @Override // com.google.common.base.Predicate
            public boolean apply(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
                return o == null;
            }

            @Override // java.lang.Enum
            public java.lang.String toString() {
                return "Predicates.isNull()";
            }
        },
        NOT_NULL { // from class: com.google.common.base.Predicates.ObjectPredicate.4
            @Override // com.google.common.base.Predicate
            public boolean apply(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
                return o != null;
            }

            @Override // java.lang.Enum
            public java.lang.String toString() {
                return "Predicates.notNull()";
            }
        };

        <T> com.google.common.base.Predicate<T> withNarrowedType() {
            return this;
        }
    }

    private static class NotPredicate<T> implements com.google.common.base.Predicate<T>, java.io.Serializable {
        private static final long serialVersionUID = 0;
        final com.google.common.base.Predicate<T> predicate;

        NotPredicate(com.google.common.base.Predicate<T> predicate) {
            this.predicate = (com.google.common.base.Predicate) com.google.common.base.Preconditions.checkNotNull(predicate);
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(@org.checkerframework.checker.nullness.compatqual.NullableDecl T t) {
            return !this.predicate.apply(t);
        }

        public int hashCode() {
            return ~this.predicate.hashCode();
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
            if (obj instanceof com.google.common.base.Predicates.NotPredicate) {
                com.google.common.base.Predicates.NotPredicate<?> that = (com.google.common.base.Predicates.NotPredicate) obj;
                return this.predicate.equals(that.predicate);
            }
            return false;
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.predicate);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 16).append("Predicates.not(").append(strValueOf).append(")").toString();
        }
    }

    private static class AndPredicate<T> implements com.google.common.base.Predicate<T>, java.io.Serializable {
        private static final long serialVersionUID = 0;
        private final java.util.List<? extends com.google.common.base.Predicate<? super T>> components;

        private AndPredicate(java.util.List<? extends com.google.common.base.Predicate<? super T>> components) {
            this.components = components;
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(@org.checkerframework.checker.nullness.compatqual.NullableDecl T t) {
            for (int i = 0; i < this.components.size(); i++) {
                if (!this.components.get(i).apply(t)) {
                    return false;
                }
            }
            return true;
        }

        public int hashCode() {
            return this.components.hashCode() + 306654252;
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
            if (obj instanceof com.google.common.base.Predicates.AndPredicate) {
                com.google.common.base.Predicates.AndPredicate<?> that = (com.google.common.base.Predicates.AndPredicate) obj;
                return this.components.equals(that.components);
            }
            return false;
        }

        public java.lang.String toString() {
            return com.google.common.base.Predicates.toStringHelper("and", this.components);
        }
    }

    private static class OrPredicate<T> implements com.google.common.base.Predicate<T>, java.io.Serializable {
        private static final long serialVersionUID = 0;
        private final java.util.List<? extends com.google.common.base.Predicate<? super T>> components;

        private OrPredicate(java.util.List<? extends com.google.common.base.Predicate<? super T>> components) {
            this.components = components;
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(@org.checkerframework.checker.nullness.compatqual.NullableDecl T t) {
            for (int i = 0; i < this.components.size(); i++) {
                if (this.components.get(i).apply(t)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.components.hashCode() + 87855567;
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
            if (obj instanceof com.google.common.base.Predicates.OrPredicate) {
                com.google.common.base.Predicates.OrPredicate<?> that = (com.google.common.base.Predicates.OrPredicate) obj;
                return this.components.equals(that.components);
            }
            return false;
        }

        public java.lang.String toString() {
            return com.google.common.base.Predicates.toStringHelper("or", this.components);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.String toStringHelper(java.lang.String methodName, java.lang.Iterable<?> components) {
        java.lang.StringBuilder builder = new java.lang.StringBuilder("Predicates.").append(methodName).append('(');
        boolean first = true;
        for (java.lang.Object o : components) {
            if (!first) {
                builder.append(',');
            }
            builder.append(o);
            first = false;
        }
        return builder.append(')').toString();
    }

    private static class IsEqualToPredicate<T> implements com.google.common.base.Predicate<T>, java.io.Serializable {
        private static final long serialVersionUID = 0;
        private final T target;

        private IsEqualToPredicate(T target) {
            this.target = target;
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(T t) {
            return this.target.equals(t);
        }

        public int hashCode() {
            return this.target.hashCode();
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
            if (obj instanceof com.google.common.base.Predicates.IsEqualToPredicate) {
                com.google.common.base.Predicates.IsEqualToPredicate<?> that = (com.google.common.base.Predicates.IsEqualToPredicate) obj;
                return this.target.equals(that.target);
            }
            return false;
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.target);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 20).append("Predicates.equalTo(").append(strValueOf).append(")").toString();
        }
    }

    private static class InstanceOfPredicate implements com.google.common.base.Predicate<java.lang.Object>, java.io.Serializable {
        private static final long serialVersionUID = 0;
        private final java.lang.Class<?> clazz;

        private InstanceOfPredicate(java.lang.Class<?> clazz) {
            this.clazz = (java.lang.Class) com.google.common.base.Preconditions.checkNotNull(clazz);
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
            return this.clazz.isInstance(o);
        }

        public int hashCode() {
            return this.clazz.hashCode();
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
            if (!(obj instanceof com.google.common.base.Predicates.InstanceOfPredicate)) {
                return false;
            }
            com.google.common.base.Predicates.InstanceOfPredicate that = (com.google.common.base.Predicates.InstanceOfPredicate) obj;
            return this.clazz == that.clazz;
        }

        public java.lang.String toString() {
            java.lang.String name = this.clazz.getName();
            return new java.lang.StringBuilder(java.lang.String.valueOf(name).length() + 23).append("Predicates.instanceOf(").append(name).append(")").toString();
        }
    }

    private static class SubtypeOfPredicate implements com.google.common.base.Predicate<java.lang.Class<?>>, java.io.Serializable {
        private static final long serialVersionUID = 0;
        private final java.lang.Class<?> clazz;

        private SubtypeOfPredicate(java.lang.Class<?> clazz) {
            this.clazz = (java.lang.Class) com.google.common.base.Preconditions.checkNotNull(clazz);
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(java.lang.Class<?> input) {
            return this.clazz.isAssignableFrom(input);
        }

        public int hashCode() {
            return this.clazz.hashCode();
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
            if (!(obj instanceof com.google.common.base.Predicates.SubtypeOfPredicate)) {
                return false;
            }
            com.google.common.base.Predicates.SubtypeOfPredicate that = (com.google.common.base.Predicates.SubtypeOfPredicate) obj;
            return this.clazz == that.clazz;
        }

        public java.lang.String toString() {
            java.lang.String name = this.clazz.getName();
            return new java.lang.StringBuilder(java.lang.String.valueOf(name).length() + 22).append("Predicates.subtypeOf(").append(name).append(")").toString();
        }
    }

    private static class InPredicate<T> implements com.google.common.base.Predicate<T>, java.io.Serializable {
        private static final long serialVersionUID = 0;
        private final java.util.Collection<?> target;

        private InPredicate(java.util.Collection<?> target) {
            this.target = (java.util.Collection) com.google.common.base.Preconditions.checkNotNull(target);
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(@org.checkerframework.checker.nullness.compatqual.NullableDecl T t) {
            try {
                return this.target.contains(t);
            } catch (java.lang.ClassCastException | java.lang.NullPointerException e) {
                return false;
            }
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
            if (obj instanceof com.google.common.base.Predicates.InPredicate) {
                com.google.common.base.Predicates.InPredicate<?> that = (com.google.common.base.Predicates.InPredicate) obj;
                return this.target.equals(that.target);
            }
            return false;
        }

        public int hashCode() {
            return this.target.hashCode();
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.target);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 15).append("Predicates.in(").append(strValueOf).append(")").toString();
        }
    }

    private static class CompositionPredicate<A, B> implements com.google.common.base.Predicate<A>, java.io.Serializable {
        private static final long serialVersionUID = 0;
        final com.google.common.base.Function<A, ? extends B> f;
        final com.google.common.base.Predicate<B> p;

        private CompositionPredicate(com.google.common.base.Predicate<B> p, com.google.common.base.Function<A, ? extends B> f) {
            this.p = (com.google.common.base.Predicate) com.google.common.base.Preconditions.checkNotNull(p);
            this.f = (com.google.common.base.Function) com.google.common.base.Preconditions.checkNotNull(f);
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(@org.checkerframework.checker.nullness.compatqual.NullableDecl A a) {
            return this.p.apply(this.f.apply(a));
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
            if (!(obj instanceof com.google.common.base.Predicates.CompositionPredicate)) {
                return false;
            }
            com.google.common.base.Predicates.CompositionPredicate<?, ?> that = (com.google.common.base.Predicates.CompositionPredicate) obj;
            return this.f.equals(that.f) && this.p.equals(that.p);
        }

        public int hashCode() {
            return this.f.hashCode() ^ this.p.hashCode();
        }

        public java.lang.String toString() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.p);
            java.lang.String strValueOf2 = java.lang.String.valueOf(this.f);
            return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 2 + java.lang.String.valueOf(strValueOf2).length()).append(strValueOf).append("(").append(strValueOf2).append(")").toString();
        }
    }

    private static class ContainsPatternPredicate implements com.google.common.base.Predicate<java.lang.CharSequence>, java.io.Serializable {
        private static final long serialVersionUID = 0;
        final com.google.common.base.CommonPattern pattern;

        ContainsPatternPredicate(com.google.common.base.CommonPattern pattern) {
            this.pattern = (com.google.common.base.CommonPattern) com.google.common.base.Preconditions.checkNotNull(pattern);
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(java.lang.CharSequence t) {
            return this.pattern.matcher(t).find();
        }

        public int hashCode() {
            return com.google.common.base.Objects.hashCode(this.pattern.pattern(), java.lang.Integer.valueOf(this.pattern.flags()));
        }

        @Override // com.google.common.base.Predicate
        public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
            if (!(obj instanceof com.google.common.base.Predicates.ContainsPatternPredicate)) {
                return false;
            }
            com.google.common.base.Predicates.ContainsPatternPredicate that = (com.google.common.base.Predicates.ContainsPatternPredicate) obj;
            return com.google.common.base.Objects.equal(this.pattern.pattern(), that.pattern.pattern()) && this.pattern.flags() == that.pattern.flags();
        }

        public java.lang.String toString() {
            java.lang.String patternString = com.google.common.base.MoreObjects.toStringHelper(this.pattern).add("pattern", this.pattern.pattern()).add("pattern.flags", this.pattern.flags()).toString();
            return new java.lang.StringBuilder(java.lang.String.valueOf(patternString).length() + 21).append("Predicates.contains(").append(patternString).append(")").toString();
        }
    }

    private static class ContainsPatternFromStringPredicate extends com.google.common.base.Predicates.ContainsPatternPredicate {
        private static final long serialVersionUID = 0;

        ContainsPatternFromStringPredicate(java.lang.String string) {
            super(com.google.common.base.Platform.compilePattern(string));
        }

        @Override // com.google.common.base.Predicates.ContainsPatternPredicate
        public java.lang.String toString() {
            java.lang.String strPattern = this.pattern.pattern();
            return new java.lang.StringBuilder(java.lang.String.valueOf(strPattern).length() + 28).append("Predicates.containsPattern(").append(strPattern).append(")").toString();
        }
    }

    private static <T> java.util.List<com.google.common.base.Predicate<? super T>> asList(com.google.common.base.Predicate<? super T> first, com.google.common.base.Predicate<? super T> second) {
        return java.util.Arrays.asList(first, second);
    }

    private static <T> java.util.List<T> defensiveCopy(T... array) {
        return defensiveCopy(java.util.Arrays.asList(array));
    }

    static <T> java.util.List<T> defensiveCopy(java.lang.Iterable<T> iterable) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (T element : iterable) {
            arrayList.add(com.google.common.base.Preconditions.checkNotNull(element));
        }
        return arrayList;
    }
}
