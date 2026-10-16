package com.google.gson.reflect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public class TypeToken<T> {
    final int hashCode;
    final java.lang.Class<? super T> rawType;
    final java.lang.reflect.Type type;

    protected TypeToken() {
        java.lang.reflect.Type superclassTypeParameter = getSuperclassTypeParameter(getClass());
        this.type = superclassTypeParameter;
        this.rawType = (java.lang.Class<? super T>) com.google.gson.internal.C$Gson$Types.getRawType(superclassTypeParameter);
        this.hashCode = superclassTypeParameter.hashCode();
    }

    TypeToken(java.lang.reflect.Type type) {
        java.lang.reflect.Type typeCanonicalize = com.google.gson.internal.C$Gson$Types.canonicalize((java.lang.reflect.Type) com.google.gson.internal.C$Gson$Preconditions.checkNotNull(type));
        this.type = typeCanonicalize;
        this.rawType = (java.lang.Class<? super T>) com.google.gson.internal.C$Gson$Types.getRawType(typeCanonicalize);
        this.hashCode = typeCanonicalize.hashCode();
    }

    static java.lang.reflect.Type getSuperclassTypeParameter(java.lang.Class<?> subclass) {
        java.lang.reflect.Type superclass = subclass.getGenericSuperclass();
        if (superclass instanceof java.lang.Class) {
            throw new java.lang.RuntimeException("Missing type parameter.");
        }
        java.lang.reflect.ParameterizedType parameterized = (java.lang.reflect.ParameterizedType) superclass;
        return com.google.gson.internal.C$Gson$Types.canonicalize(parameterized.getActualTypeArguments()[0]);
    }

    public final java.lang.Class<? super T> getRawType() {
        return this.rawType;
    }

    public final java.lang.reflect.Type getType() {
        return this.type;
    }

    @java.lang.Deprecated
    public boolean isAssignableFrom(java.lang.Class<?> cls) {
        return isAssignableFrom((java.lang.reflect.Type) cls);
    }

    @java.lang.Deprecated
    public boolean isAssignableFrom(java.lang.reflect.Type from) {
        if (from == null) {
            return false;
        }
        if (this.type.equals(from)) {
            return true;
        }
        java.lang.reflect.Type type = this.type;
        if (type instanceof java.lang.Class) {
            return this.rawType.isAssignableFrom(com.google.gson.internal.C$Gson$Types.getRawType(from));
        }
        if (type instanceof java.lang.reflect.ParameterizedType) {
            return isAssignableFrom(from, (java.lang.reflect.ParameterizedType) type, new java.util.HashMap());
        }
        if (type instanceof java.lang.reflect.GenericArrayType) {
            return this.rawType.isAssignableFrom(com.google.gson.internal.C$Gson$Types.getRawType(from)) && isAssignableFrom(from, (java.lang.reflect.GenericArrayType) this.type);
        }
        throw buildUnexpectedTypeError(type, java.lang.Class.class, java.lang.reflect.ParameterizedType.class, java.lang.reflect.GenericArrayType.class);
    }

    @java.lang.Deprecated
    public boolean isAssignableFrom(com.google.gson.reflect.TypeToken<?> token) {
        return isAssignableFrom(token.getType());
    }

    private static boolean isAssignableFrom(java.lang.reflect.Type from, java.lang.reflect.GenericArrayType to) {
        java.lang.reflect.Type toGenericComponentType = to.getGenericComponentType();
        if (toGenericComponentType instanceof java.lang.reflect.ParameterizedType) {
            java.lang.reflect.Type t = from;
            if (from instanceof java.lang.reflect.GenericArrayType) {
                t = ((java.lang.reflect.GenericArrayType) from).getGenericComponentType();
            } else if (from instanceof java.lang.Class) {
                java.lang.Class<?> classType = (java.lang.Class) from;
                while (classType.isArray()) {
                    classType = classType.getComponentType();
                }
                t = classType;
            }
            return isAssignableFrom(t, (java.lang.reflect.ParameterizedType) toGenericComponentType, new java.util.HashMap());
        }
        return true;
    }

    private static boolean isAssignableFrom(java.lang.reflect.Type from, java.lang.reflect.ParameterizedType to, java.util.Map<java.lang.String, java.lang.reflect.Type> typeVarMap) {
        if (from == null) {
            return false;
        }
        if (to.equals(from)) {
            return true;
        }
        java.lang.Class<?> clazz = com.google.gson.internal.C$Gson$Types.getRawType(from);
        java.lang.reflect.ParameterizedType ptype = null;
        if (from instanceof java.lang.reflect.ParameterizedType) {
            ptype = (java.lang.reflect.ParameterizedType) from;
        }
        if (ptype != null) {
            java.lang.reflect.Type[] tArgs = ptype.getActualTypeArguments();
            java.lang.reflect.TypeVariable<?>[] tParams = clazz.getTypeParameters();
            for (int i = 0; i < tArgs.length; i++) {
                java.lang.reflect.Type arg = tArgs[i];
                java.lang.reflect.TypeVariable<?> var = tParams[i];
                while (arg instanceof java.lang.reflect.TypeVariable) {
                    java.lang.reflect.TypeVariable<?> v = (java.lang.reflect.TypeVariable) arg;
                    java.lang.reflect.Type arg2 = typeVarMap.get(v.getName());
                    arg = arg2;
                }
                typeVarMap.put(var.getName(), arg);
            }
            if (typeEquals(ptype, to, typeVarMap)) {
                return true;
            }
        }
        java.lang.reflect.Type[] tArgs2 = clazz.getGenericInterfaces();
        for (java.lang.reflect.Type itype : tArgs2) {
            if (isAssignableFrom(itype, to, new java.util.HashMap(typeVarMap))) {
                return true;
            }
        }
        java.lang.reflect.Type sType = clazz.getGenericSuperclass();
        return isAssignableFrom(sType, to, new java.util.HashMap(typeVarMap));
    }

    private static boolean typeEquals(java.lang.reflect.ParameterizedType from, java.lang.reflect.ParameterizedType to, java.util.Map<java.lang.String, java.lang.reflect.Type> typeVarMap) {
        if (!from.getRawType().equals(to.getRawType())) {
            return false;
        }
        java.lang.reflect.Type[] fromArgs = from.getActualTypeArguments();
        java.lang.reflect.Type[] toArgs = to.getActualTypeArguments();
        for (int i = 0; i < fromArgs.length; i++) {
            if (!matches(fromArgs[i], toArgs[i], typeVarMap)) {
                return false;
            }
        }
        return true;
    }

    private static java.lang.AssertionError buildUnexpectedTypeError(java.lang.reflect.Type token, java.lang.Class<?>... expected) {
        java.lang.StringBuilder exceptionMessage = new java.lang.StringBuilder("Unexpected type. Expected one of: ");
        for (java.lang.Class<?> clazz : expected) {
            exceptionMessage.append(clazz.getName()).append(", ");
        }
        exceptionMessage.append("but got: ").append(token.getClass().getName()).append(", for type token: ").append(token.toString()).append('.');
        return new java.lang.AssertionError(exceptionMessage.toString());
    }

    private static boolean matches(java.lang.reflect.Type from, java.lang.reflect.Type to, java.util.Map<java.lang.String, java.lang.reflect.Type> typeMap) {
        return to.equals(from) || ((from instanceof java.lang.reflect.TypeVariable) && to.equals(typeMap.get(((java.lang.reflect.TypeVariable) from).getName())));
    }

    public final int hashCode() {
        return this.hashCode;
    }

    public final boolean equals(java.lang.Object o) {
        return (o instanceof com.google.gson.reflect.TypeToken) && com.google.gson.internal.C$Gson$Types.equals(this.type, ((com.google.gson.reflect.TypeToken) o).type);
    }

    public final java.lang.String toString() {
        return com.google.gson.internal.C$Gson$Types.typeToString(this.type);
    }

    public static com.google.gson.reflect.TypeToken<?> get(java.lang.reflect.Type type) {
        return new com.google.gson.reflect.TypeToken<>(type);
    }

    public static <T> com.google.gson.reflect.TypeToken<T> get(java.lang.Class<T> type) {
        return new com.google.gson.reflect.TypeToken<>(type);
    }

    public static com.google.gson.reflect.TypeToken<?> getParameterized(java.lang.reflect.Type rawType, java.lang.reflect.Type... typeArguments) {
        return new com.google.gson.reflect.TypeToken<>(com.google.gson.internal.C$Gson$Types.newParameterizedTypeWithOwner(null, rawType, typeArguments));
    }

    public static com.google.gson.reflect.TypeToken<?> getArray(java.lang.reflect.Type componentType) {
        return new com.google.gson.reflect.TypeToken<>(com.google.gson.internal.C$Gson$Types.arrayOf(componentType));
    }
}
