package com.google.common.reflect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class Parameter implements java.lang.reflect.AnnotatedElement {
    private final com.google.common.collect.ImmutableList<java.lang.annotation.Annotation> annotations;
    private final com.google.common.reflect.Invokable<?, ?> declaration;
    private final int position;
    private final com.google.common.reflect.TypeToken<?> type;

    Parameter(com.google.common.reflect.Invokable<?, ?> declaration, int position, com.google.common.reflect.TypeToken<?> type, java.lang.annotation.Annotation[] annotations) {
        this.declaration = declaration;
        this.position = position;
        this.type = type;
        this.annotations = com.google.common.collect.ImmutableList.copyOf(annotations);
    }

    public com.google.common.reflect.TypeToken<?> getType() {
        return this.type;
    }

    public com.google.common.reflect.Invokable<?, ?> getDeclaringInvokable() {
        return this.declaration;
    }

    @Override // java.lang.reflect.AnnotatedElement
    public boolean isAnnotationPresent(java.lang.Class<? extends java.lang.annotation.Annotation> annotationType) {
        return getAnnotation(annotationType) != null;
    }

    @Override // java.lang.reflect.AnnotatedElement
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public <A extends java.lang.annotation.Annotation> A getAnnotation(java.lang.Class<A> annotationType) {
        com.google.common.base.Preconditions.checkNotNull(annotationType);
        com.google.common.collect.UnmodifiableIterator<java.lang.annotation.Annotation> it = this.annotations.iterator();
        while (it.hasNext()) {
            java.lang.annotation.Annotation annotation = it.next();
            if (annotationType.isInstance(annotation)) {
                return annotationType.cast(annotation);
            }
        }
        return null;
    }

    @Override // java.lang.reflect.AnnotatedElement
    public java.lang.annotation.Annotation[] getAnnotations() {
        return getDeclaredAnnotations();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public <A extends java.lang.annotation.Annotation> A[] getAnnotationsByType(java.lang.Class<A> cls) {
        return (A[]) getDeclaredAnnotationsByType(cls);
    }

    @Override // java.lang.reflect.AnnotatedElement
    public java.lang.annotation.Annotation[] getDeclaredAnnotations() {
        return (java.lang.annotation.Annotation[]) this.annotations.toArray(new java.lang.annotation.Annotation[0]);
    }

    @Override // java.lang.reflect.AnnotatedElement
    @org.checkerframework.checker.nullness.compatqual.NullableDecl
    public <A extends java.lang.annotation.Annotation> A getDeclaredAnnotation(java.lang.Class<A> annotationType) {
        com.google.common.base.Preconditions.checkNotNull(annotationType);
        return (A) com.google.common.collect.FluentIterable.from(this.annotations).filter(annotationType).first().orNull();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public <A extends java.lang.annotation.Annotation> A[] getDeclaredAnnotationsByType(java.lang.Class<A> cls) {
        return (A[]) ((java.lang.annotation.Annotation[]) com.google.common.collect.FluentIterable.from(this.annotations).filter(cls).toArray(cls));
    }

    public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        if (!(obj instanceof com.google.common.reflect.Parameter)) {
            return false;
        }
        com.google.common.reflect.Parameter that = (com.google.common.reflect.Parameter) obj;
        return this.position == that.position && this.declaration.equals(that.declaration);
    }

    public int hashCode() {
        return this.position;
    }

    public java.lang.String toString() {
        java.lang.String strValueOf = java.lang.String.valueOf(this.type);
        return new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 15).append(strValueOf).append(" arg").append(this.position).toString();
    }
}
