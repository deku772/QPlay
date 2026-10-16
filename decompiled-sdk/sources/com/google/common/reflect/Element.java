package com.google.common.reflect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
class Element extends java.lang.reflect.AccessibleObject implements java.lang.reflect.Member {
    private final java.lang.reflect.AccessibleObject accessibleObject;
    private final java.lang.reflect.Member member;

    <M extends java.lang.reflect.AccessibleObject & java.lang.reflect.Member> Element(M member) {
        com.google.common.base.Preconditions.checkNotNull(member);
        this.accessibleObject = member;
        this.member = member;
    }

    public com.google.common.reflect.TypeToken<?> getOwnerType() {
        return com.google.common.reflect.TypeToken.of((java.lang.Class) getDeclaringClass());
    }

    @Override // java.lang.reflect.AccessibleObject, java.lang.reflect.AnnotatedElement
    public final boolean isAnnotationPresent(java.lang.Class<? extends java.lang.annotation.Annotation> annotationClass) {
        return this.accessibleObject.isAnnotationPresent(annotationClass);
    }

    @Override // java.lang.reflect.AccessibleObject, java.lang.reflect.AnnotatedElement
    public final <A extends java.lang.annotation.Annotation> A getAnnotation(java.lang.Class<A> cls) {
        return (A) this.accessibleObject.getAnnotation(cls);
    }

    @Override // java.lang.reflect.AccessibleObject, java.lang.reflect.AnnotatedElement
    public final java.lang.annotation.Annotation[] getAnnotations() {
        return this.accessibleObject.getAnnotations();
    }

    @Override // java.lang.reflect.AccessibleObject, java.lang.reflect.AnnotatedElement
    public final java.lang.annotation.Annotation[] getDeclaredAnnotations() {
        return this.accessibleObject.getDeclaredAnnotations();
    }

    @Override // java.lang.reflect.AccessibleObject
    public final void setAccessible(boolean flag) throws java.lang.SecurityException {
        this.accessibleObject.setAccessible(flag);
    }

    @Override // java.lang.reflect.AccessibleObject
    public final boolean isAccessible() {
        return this.accessibleObject.isAccessible();
    }

    @Override // java.lang.reflect.Member
    public java.lang.Class<?> getDeclaringClass() {
        return this.member.getDeclaringClass();
    }

    @Override // java.lang.reflect.Member
    public final java.lang.String getName() {
        return this.member.getName();
    }

    @Override // java.lang.reflect.Member
    public final int getModifiers() {
        return this.member.getModifiers();
    }

    @Override // java.lang.reflect.Member
    public final boolean isSynthetic() {
        return this.member.isSynthetic();
    }

    public final boolean isPublic() {
        return java.lang.reflect.Modifier.isPublic(getModifiers());
    }

    public final boolean isProtected() {
        return java.lang.reflect.Modifier.isProtected(getModifiers());
    }

    public final boolean isPackagePrivate() {
        return (isPrivate() || isPublic() || isProtected()) ? false : true;
    }

    public final boolean isPrivate() {
        return java.lang.reflect.Modifier.isPrivate(getModifiers());
    }

    public final boolean isStatic() {
        return java.lang.reflect.Modifier.isStatic(getModifiers());
    }

    public final boolean isFinal() {
        return java.lang.reflect.Modifier.isFinal(getModifiers());
    }

    public final boolean isAbstract() {
        return java.lang.reflect.Modifier.isAbstract(getModifiers());
    }

    public final boolean isNative() {
        return java.lang.reflect.Modifier.isNative(getModifiers());
    }

    public final boolean isSynchronized() {
        return java.lang.reflect.Modifier.isSynchronized(getModifiers());
    }

    final boolean isVolatile() {
        return java.lang.reflect.Modifier.isVolatile(getModifiers());
    }

    final boolean isTransient() {
        return java.lang.reflect.Modifier.isTransient(getModifiers());
    }

    public boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        if (!(obj instanceof com.google.common.reflect.Element)) {
            return false;
        }
        com.google.common.reflect.Element that = (com.google.common.reflect.Element) obj;
        return getOwnerType().equals(that.getOwnerType()) && this.member.equals(that.member);
    }

    public int hashCode() {
        return this.member.hashCode();
    }

    public java.lang.String toString() {
        return this.member.toString();
    }
}
