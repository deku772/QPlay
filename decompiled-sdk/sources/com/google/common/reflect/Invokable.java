package com.google.common.reflect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class Invokable<T, R> extends com.google.common.reflect.Element implements java.lang.reflect.GenericDeclaration {
    abstract java.lang.reflect.Type[] getGenericExceptionTypes();

    abstract java.lang.reflect.Type[] getGenericParameterTypes();

    abstract java.lang.reflect.Type getGenericReturnType();

    abstract java.lang.annotation.Annotation[][] getParameterAnnotations();

    abstract java.lang.Object invokeInternal(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj, java.lang.Object[] objArr) throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException;

    public abstract boolean isOverridable();

    public abstract boolean isVarArgs();

    @Override // com.google.common.reflect.Element
    public /* bridge */ /* synthetic */ boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.reflect.Element
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.reflect.Element
    public /* bridge */ /* synthetic */ java.lang.String toString() {
        return super.toString();
    }

    <M extends java.lang.reflect.AccessibleObject & java.lang.reflect.Member> Invokable(M member) {
        super(member);
    }

    public static com.google.common.reflect.Invokable<?, java.lang.Object> from(java.lang.reflect.Method method) {
        return new com.google.common.reflect.Invokable.MethodInvokable(method);
    }

    public static <T> com.google.common.reflect.Invokable<T, T> from(java.lang.reflect.Constructor<T> constructor) {
        return new com.google.common.reflect.Invokable.ConstructorInvokable(constructor);
    }

    public final R invoke(@org.checkerframework.checker.nullness.compatqual.NullableDecl T t, java.lang.Object... objArr) throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
        return (R) invokeInternal(t, (java.lang.Object[]) com.google.common.base.Preconditions.checkNotNull(objArr));
    }

    public final com.google.common.reflect.TypeToken<? extends R> getReturnType() {
        return (com.google.common.reflect.TypeToken<? extends R>) com.google.common.reflect.TypeToken.of(getGenericReturnType());
    }

    public final com.google.common.collect.ImmutableList<com.google.common.reflect.Parameter> getParameters() {
        java.lang.reflect.Type[] parameterTypes = getGenericParameterTypes();
        java.lang.annotation.Annotation[][] annotations = getParameterAnnotations();
        com.google.common.collect.ImmutableList.Builder<com.google.common.reflect.Parameter> builder = com.google.common.collect.ImmutableList.builder();
        for (int i = 0; i < parameterTypes.length; i++) {
            builder.add((com.google.common.collect.ImmutableList.Builder<com.google.common.reflect.Parameter>) new com.google.common.reflect.Parameter(this, i, com.google.common.reflect.TypeToken.of(parameterTypes[i]), annotations[i]));
        }
        return builder.build();
    }

    public final com.google.common.collect.ImmutableList<com.google.common.reflect.TypeToken<? extends java.lang.Throwable>> getExceptionTypes() {
        com.google.common.collect.ImmutableList.Builder builder = com.google.common.collect.ImmutableList.builder();
        for (java.lang.reflect.Type type : getGenericExceptionTypes()) {
            builder.add((com.google.common.collect.ImmutableList.Builder) com.google.common.reflect.TypeToken.of(type));
        }
        return builder.build();
    }

    public final <R1 extends R> com.google.common.reflect.Invokable<T, R1> returning(java.lang.Class<R1> returnType) {
        return returning(com.google.common.reflect.TypeToken.of((java.lang.Class) returnType));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R1 extends R> com.google.common.reflect.Invokable<T, R1> returning(com.google.common.reflect.TypeToken<R1> returnType) {
        if (!returnType.isSupertypeOf(getReturnType())) {
            java.lang.String strValueOf = java.lang.String.valueOf(getReturnType());
            java.lang.String strValueOf2 = java.lang.String.valueOf(returnType);
            throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 35 + java.lang.String.valueOf(strValueOf2).length()).append("Invokable is known to return ").append(strValueOf).append(", not ").append(strValueOf2).toString());
        }
        return this;
    }

    @Override // com.google.common.reflect.Element, java.lang.reflect.Member
    public final java.lang.Class<? super T> getDeclaringClass() {
        return (java.lang.Class<? super T>) super.getDeclaringClass();
    }

    @Override // com.google.common.reflect.Element
    public com.google.common.reflect.TypeToken<T> getOwnerType() {
        return com.google.common.reflect.TypeToken.of((java.lang.Class) getDeclaringClass());
    }

    static class MethodInvokable<T> extends com.google.common.reflect.Invokable<T, java.lang.Object> {
        final java.lang.reflect.Method method;

        MethodInvokable(java.lang.reflect.Method method) {
            super(method);
            this.method = method;
        }

        @Override // com.google.common.reflect.Invokable
        final java.lang.Object invokeInternal(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object receiver, java.lang.Object[] args) throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
            return this.method.invoke(receiver, args);
        }

        @Override // com.google.common.reflect.Invokable
        java.lang.reflect.Type getGenericReturnType() {
            return this.method.getGenericReturnType();
        }

        @Override // com.google.common.reflect.Invokable
        java.lang.reflect.Type[] getGenericParameterTypes() {
            return this.method.getGenericParameterTypes();
        }

        @Override // com.google.common.reflect.Invokable
        java.lang.reflect.Type[] getGenericExceptionTypes() {
            return this.method.getGenericExceptionTypes();
        }

        @Override // com.google.common.reflect.Invokable
        final java.lang.annotation.Annotation[][] getParameterAnnotations() {
            return this.method.getParameterAnnotations();
        }

        @Override // java.lang.reflect.GenericDeclaration
        public final java.lang.reflect.TypeVariable<?>[] getTypeParameters() {
            return this.method.getTypeParameters();
        }

        @Override // com.google.common.reflect.Invokable
        public final boolean isOverridable() {
            return (isFinal() || isPrivate() || isStatic() || java.lang.reflect.Modifier.isFinal(getDeclaringClass().getModifiers())) ? false : true;
        }

        @Override // com.google.common.reflect.Invokable
        public final boolean isVarArgs() {
            return this.method.isVarArgs();
        }
    }

    static class ConstructorInvokable<T> extends com.google.common.reflect.Invokable<T, T> {
        final java.lang.reflect.Constructor<?> constructor;

        ConstructorInvokable(java.lang.reflect.Constructor<?> constructor) {
            super(constructor);
            this.constructor = constructor;
        }

        @Override // com.google.common.reflect.Invokable
        final java.lang.Object invokeInternal(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object receiver, java.lang.Object[] args) throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
            try {
                return this.constructor.newInstance(args);
            } catch (java.lang.InstantiationException e) {
                java.lang.String strValueOf = java.lang.String.valueOf(this.constructor);
                throw new java.lang.RuntimeException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 8).append(strValueOf).append(" failed.").toString(), e);
            }
        }

        @Override // com.google.common.reflect.Invokable
        java.lang.reflect.Type getGenericReturnType() {
            java.lang.Class<?> declaringClass = getDeclaringClass();
            java.lang.reflect.TypeVariable<?>[] typeParams = declaringClass.getTypeParameters();
            if (typeParams.length > 0) {
                return com.google.common.reflect.Types.newParameterizedType(declaringClass, typeParams);
            }
            return declaringClass;
        }

        @Override // com.google.common.reflect.Invokable
        java.lang.reflect.Type[] getGenericParameterTypes() {
            java.lang.reflect.Type[] types = this.constructor.getGenericParameterTypes();
            if (types.length > 0 && mayNeedHiddenThis()) {
                java.lang.Class<?>[] rawParamTypes = this.constructor.getParameterTypes();
                if (types.length == rawParamTypes.length && rawParamTypes[0] == getDeclaringClass().getEnclosingClass()) {
                    return (java.lang.reflect.Type[]) java.util.Arrays.copyOfRange(types, 1, types.length);
                }
            }
            return types;
        }

        @Override // com.google.common.reflect.Invokable
        java.lang.reflect.Type[] getGenericExceptionTypes() {
            return this.constructor.getGenericExceptionTypes();
        }

        @Override // com.google.common.reflect.Invokable
        final java.lang.annotation.Annotation[][] getParameterAnnotations() {
            return this.constructor.getParameterAnnotations();
        }

        @Override // java.lang.reflect.GenericDeclaration
        public final java.lang.reflect.TypeVariable<?>[] getTypeParameters() {
            java.lang.reflect.TypeVariable<?>[] declaredByClass = getDeclaringClass().getTypeParameters();
            java.lang.reflect.TypeVariable<?>[] declaredByConstructor = this.constructor.getTypeParameters();
            java.lang.reflect.TypeVariable<?>[] result = new java.lang.reflect.TypeVariable[declaredByClass.length + declaredByConstructor.length];
            java.lang.System.arraycopy(declaredByClass, 0, result, 0, declaredByClass.length);
            java.lang.System.arraycopy(declaredByConstructor, 0, result, declaredByClass.length, declaredByConstructor.length);
            return result;
        }

        @Override // com.google.common.reflect.Invokable
        public final boolean isOverridable() {
            return false;
        }

        @Override // com.google.common.reflect.Invokable
        public final boolean isVarArgs() {
            return this.constructor.isVarArgs();
        }

        private boolean mayNeedHiddenThis() {
            java.lang.Class<?> declaringClass = this.constructor.getDeclaringClass();
            if (declaringClass.getEnclosingConstructor() != null) {
                return true;
            }
            java.lang.reflect.Method enclosingMethod = declaringClass.getEnclosingMethod();
            if (enclosingMethod != null) {
                return true ^ java.lang.reflect.Modifier.isStatic(enclosingMethod.getModifiers());
            }
            return (declaringClass.getEnclosingClass() == null || java.lang.reflect.Modifier.isStatic(declaringClass.getModifiers())) ? false : true;
        }
    }
}
