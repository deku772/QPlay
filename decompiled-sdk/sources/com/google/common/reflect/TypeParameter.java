package com.google.common.reflect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public abstract class TypeParameter<T> extends com.google.common.reflect.TypeCapture<T> {
    final java.lang.reflect.TypeVariable<?> typeVariable;

    protected TypeParameter() {
        java.lang.reflect.Type type = capture();
        com.google.common.base.Preconditions.checkArgument(type instanceof java.lang.reflect.TypeVariable, "%s should be a type variable.", type);
        this.typeVariable = (java.lang.reflect.TypeVariable) type;
    }

    public final int hashCode() {
        return this.typeVariable.hashCode();
    }

    public final boolean equals(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.Object o) {
        if (o instanceof com.google.common.reflect.TypeParameter) {
            com.google.common.reflect.TypeParameter<?> that = (com.google.common.reflect.TypeParameter) o;
            return this.typeVariable.equals(that.typeVariable);
        }
        return false;
    }

    public java.lang.String toString() {
        return this.typeVariable.toString();
    }
}
