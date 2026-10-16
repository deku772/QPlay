package com.google.common.reflect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
abstract class TypeVisitor {
    private final java.util.Set<java.lang.reflect.Type> visited = com.google.common.collect.Sets.newHashSet();

    TypeVisitor() {
    }

    public final void visit(java.lang.reflect.Type... types) {
        int length = types.length;
        for (int i = 0; i < length; i++) {
            java.lang.reflect.Type type = types[i];
            if (type != null && this.visited.add(type)) {
                boolean succeeded = false;
                try {
                    if (type instanceof java.lang.reflect.TypeVariable) {
                        visitTypeVariable((java.lang.reflect.TypeVariable) type);
                    } else if (type instanceof java.lang.reflect.WildcardType) {
                        visitWildcardType((java.lang.reflect.WildcardType) type);
                    } else if (type instanceof java.lang.reflect.ParameterizedType) {
                        visitParameterizedType((java.lang.reflect.ParameterizedType) type);
                    } else if (type instanceof java.lang.Class) {
                        visitClass((java.lang.Class) type);
                    } else if (type instanceof java.lang.reflect.GenericArrayType) {
                        visitGenericArrayType((java.lang.reflect.GenericArrayType) type);
                    } else {
                        java.lang.String strValueOf = java.lang.String.valueOf(type);
                        throw new java.lang.AssertionError(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 14).append("Unknown type: ").append(strValueOf).toString());
                    }
                    succeeded = true;
                } finally {
                    if (!succeeded) {
                        this.visited.remove(type);
                    }
                }
            }
        }
    }

    void visitClass(java.lang.Class<?> t) {
    }

    void visitGenericArrayType(java.lang.reflect.GenericArrayType t) {
    }

    void visitParameterizedType(java.lang.reflect.ParameterizedType t) {
    }

    void visitTypeVariable(java.lang.reflect.TypeVariable<?> t) {
    }

    void visitWildcardType(java.lang.reflect.WildcardType t) {
    }
}
