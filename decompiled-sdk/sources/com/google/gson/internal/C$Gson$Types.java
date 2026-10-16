package com.google.gson.internal;

/* renamed from: com.google.gson.internal.$Gson$Types, reason: invalid class name */
/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class C$Gson$Types {
    static final java.lang.reflect.Type[] EMPTY_TYPE_ARRAY = new java.lang.reflect.Type[0];

    private C$Gson$Types() {
        throw new java.lang.UnsupportedOperationException();
    }

    public static java.lang.reflect.ParameterizedType newParameterizedTypeWithOwner(java.lang.reflect.Type ownerType, java.lang.reflect.Type rawType, java.lang.reflect.Type... typeArguments) {
        return new com.google.gson.internal.C$Gson$Types.ParameterizedTypeImpl(ownerType, rawType, typeArguments);
    }

    public static java.lang.reflect.GenericArrayType arrayOf(java.lang.reflect.Type componentType) {
        return new com.google.gson.internal.C$Gson$Types.GenericArrayTypeImpl(componentType);
    }

    public static java.lang.reflect.WildcardType subtypeOf(java.lang.reflect.Type bound) {
        java.lang.reflect.Type[] upperBounds;
        if (bound instanceof java.lang.reflect.WildcardType) {
            upperBounds = ((java.lang.reflect.WildcardType) bound).getUpperBounds();
        } else {
            upperBounds = new java.lang.reflect.Type[]{bound};
        }
        return new com.google.gson.internal.C$Gson$Types.WildcardTypeImpl(upperBounds, EMPTY_TYPE_ARRAY);
    }

    public static java.lang.reflect.WildcardType supertypeOf(java.lang.reflect.Type bound) {
        java.lang.reflect.Type[] lowerBounds;
        if (bound instanceof java.lang.reflect.WildcardType) {
            lowerBounds = ((java.lang.reflect.WildcardType) bound).getLowerBounds();
        } else {
            lowerBounds = new java.lang.reflect.Type[]{bound};
        }
        return new com.google.gson.internal.C$Gson$Types.WildcardTypeImpl(new java.lang.reflect.Type[]{java.lang.Object.class}, lowerBounds);
    }

    public static java.lang.reflect.Type canonicalize(java.lang.reflect.Type type) {
        if (type instanceof java.lang.Class) {
            java.lang.Class<?> c = (java.lang.Class) type;
            return c.isArray() ? new com.google.gson.internal.C$Gson$Types.GenericArrayTypeImpl(canonicalize(c.getComponentType())) : c;
        }
        if (type instanceof java.lang.reflect.ParameterizedType) {
            java.lang.reflect.ParameterizedType p = (java.lang.reflect.ParameterizedType) type;
            return new com.google.gson.internal.C$Gson$Types.ParameterizedTypeImpl(p.getOwnerType(), p.getRawType(), p.getActualTypeArguments());
        }
        if (type instanceof java.lang.reflect.GenericArrayType) {
            java.lang.reflect.GenericArrayType g = (java.lang.reflect.GenericArrayType) type;
            return new com.google.gson.internal.C$Gson$Types.GenericArrayTypeImpl(g.getGenericComponentType());
        }
        if (type instanceof java.lang.reflect.WildcardType) {
            java.lang.reflect.WildcardType w = (java.lang.reflect.WildcardType) type;
            return new com.google.gson.internal.C$Gson$Types.WildcardTypeImpl(w.getUpperBounds(), w.getLowerBounds());
        }
        return type;
    }

    public static java.lang.Class<?> getRawType(java.lang.reflect.Type type) {
        if (type instanceof java.lang.Class) {
            return (java.lang.Class) type;
        }
        if (type instanceof java.lang.reflect.ParameterizedType) {
            java.lang.reflect.ParameterizedType parameterizedType = (java.lang.reflect.ParameterizedType) type;
            java.lang.reflect.Type rawType = parameterizedType.getRawType();
            com.google.gson.internal.C$Gson$Preconditions.checkArgument(rawType instanceof java.lang.Class);
            return (java.lang.Class) rawType;
        }
        if (type instanceof java.lang.reflect.GenericArrayType) {
            java.lang.reflect.Type componentType = ((java.lang.reflect.GenericArrayType) type).getGenericComponentType();
            return java.lang.reflect.Array.newInstance(getRawType(componentType), 0).getClass();
        }
        if (type instanceof java.lang.reflect.TypeVariable) {
            return java.lang.Object.class;
        }
        if (type instanceof java.lang.reflect.WildcardType) {
            return getRawType(((java.lang.reflect.WildcardType) type).getUpperBounds()[0]);
        }
        java.lang.String className = type == null ? "null" : type.getClass().getName();
        throw new java.lang.IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + className);
    }

    static boolean equal(java.lang.Object a, java.lang.Object b) {
        return a == b || (a != null && a.equals(b));
    }

    public static boolean equals(java.lang.reflect.Type a, java.lang.reflect.Type b) {
        if (a == b) {
            return true;
        }
        if (a instanceof java.lang.Class) {
            return a.equals(b);
        }
        if (a instanceof java.lang.reflect.ParameterizedType) {
            if (!(b instanceof java.lang.reflect.ParameterizedType)) {
                return false;
            }
            java.lang.reflect.ParameterizedType pa = (java.lang.reflect.ParameterizedType) a;
            java.lang.reflect.ParameterizedType pb = (java.lang.reflect.ParameterizedType) b;
            return equal(pa.getOwnerType(), pb.getOwnerType()) && pa.getRawType().equals(pb.getRawType()) && java.util.Arrays.equals(pa.getActualTypeArguments(), pb.getActualTypeArguments());
        }
        if (a instanceof java.lang.reflect.GenericArrayType) {
            if (!(b instanceof java.lang.reflect.GenericArrayType)) {
                return false;
            }
            java.lang.reflect.GenericArrayType ga = (java.lang.reflect.GenericArrayType) a;
            java.lang.reflect.GenericArrayType gb = (java.lang.reflect.GenericArrayType) b;
            return equals(ga.getGenericComponentType(), gb.getGenericComponentType());
        }
        if (a instanceof java.lang.reflect.WildcardType) {
            if (!(b instanceof java.lang.reflect.WildcardType)) {
                return false;
            }
            java.lang.reflect.WildcardType wa = (java.lang.reflect.WildcardType) a;
            java.lang.reflect.WildcardType wb = (java.lang.reflect.WildcardType) b;
            return java.util.Arrays.equals(wa.getUpperBounds(), wb.getUpperBounds()) && java.util.Arrays.equals(wa.getLowerBounds(), wb.getLowerBounds());
        }
        if (!(a instanceof java.lang.reflect.TypeVariable) || !(b instanceof java.lang.reflect.TypeVariable)) {
            return false;
        }
        java.lang.reflect.TypeVariable<?> va = (java.lang.reflect.TypeVariable) a;
        java.lang.reflect.TypeVariable<?> vb = (java.lang.reflect.TypeVariable) b;
        return va.getGenericDeclaration() == vb.getGenericDeclaration() && va.getName().equals(vb.getName());
    }

    static int hashCodeOrZero(java.lang.Object o) {
        if (o != null) {
            return o.hashCode();
        }
        return 0;
    }

    public static java.lang.String typeToString(java.lang.reflect.Type type) {
        return type instanceof java.lang.Class ? ((java.lang.Class) type).getName() : type.toString();
    }

    static java.lang.reflect.Type getGenericSupertype(java.lang.reflect.Type context, java.lang.Class<?> rawType, java.lang.Class<?> toResolve) {
        if (toResolve == rawType) {
            return context;
        }
        if (toResolve.isInterface()) {
            java.lang.Class<?>[] interfaces = rawType.getInterfaces();
            int length = interfaces.length;
            for (int i = 0; i < length; i++) {
                if (interfaces[i] == toResolve) {
                    return rawType.getGenericInterfaces()[i];
                }
                if (toResolve.isAssignableFrom(interfaces[i])) {
                    return getGenericSupertype(rawType.getGenericInterfaces()[i], interfaces[i], toResolve);
                }
            }
        }
        if (!rawType.isInterface()) {
            while (rawType != java.lang.Object.class) {
                java.lang.Class<?> rawSupertype = rawType.getSuperclass();
                if (rawSupertype == toResolve) {
                    return rawType.getGenericSuperclass();
                }
                if (toResolve.isAssignableFrom(rawSupertype)) {
                    return getGenericSupertype(rawType.getGenericSuperclass(), rawSupertype, toResolve);
                }
                rawType = rawSupertype;
            }
        }
        return toResolve;
    }

    static java.lang.reflect.Type getSupertype(java.lang.reflect.Type context, java.lang.Class<?> contextRawType, java.lang.Class<?> supertype) {
        if (context instanceof java.lang.reflect.WildcardType) {
            context = ((java.lang.reflect.WildcardType) context).getUpperBounds()[0];
        }
        com.google.gson.internal.C$Gson$Preconditions.checkArgument(supertype.isAssignableFrom(contextRawType));
        return resolve(context, contextRawType, getGenericSupertype(context, contextRawType, supertype));
    }

    public static java.lang.reflect.Type getArrayComponentType(java.lang.reflect.Type array) {
        if (array instanceof java.lang.reflect.GenericArrayType) {
            return ((java.lang.reflect.GenericArrayType) array).getGenericComponentType();
        }
        return ((java.lang.Class) array).getComponentType();
    }

    public static java.lang.reflect.Type getCollectionElementType(java.lang.reflect.Type context, java.lang.Class<?> contextRawType) {
        java.lang.reflect.Type collectionType = getSupertype(context, contextRawType, java.util.Collection.class);
        if (collectionType instanceof java.lang.reflect.WildcardType) {
            collectionType = ((java.lang.reflect.WildcardType) collectionType).getUpperBounds()[0];
        }
        if (collectionType instanceof java.lang.reflect.ParameterizedType) {
            return ((java.lang.reflect.ParameterizedType) collectionType).getActualTypeArguments()[0];
        }
        return java.lang.Object.class;
    }

    public static java.lang.reflect.Type[] getMapKeyAndValueTypes(java.lang.reflect.Type context, java.lang.Class<?> contextRawType) {
        if (context == java.util.Properties.class) {
            return new java.lang.reflect.Type[]{java.lang.String.class, java.lang.String.class};
        }
        java.lang.reflect.Type mapType = getSupertype(context, contextRawType, java.util.Map.class);
        if (mapType instanceof java.lang.reflect.ParameterizedType) {
            java.lang.reflect.ParameterizedType mapParameterizedType = (java.lang.reflect.ParameterizedType) mapType;
            return mapParameterizedType.getActualTypeArguments();
        }
        return new java.lang.reflect.Type[]{java.lang.Object.class, java.lang.Object.class};
    }

    public static java.lang.reflect.Type resolve(java.lang.reflect.Type context, java.lang.Class<?> contextRawType, java.lang.reflect.Type toResolve) {
        return resolve(context, contextRawType, toResolve, new java.util.HashSet());
    }

    private static java.lang.reflect.Type resolve(java.lang.reflect.Type context, java.lang.Class<?> contextRawType, java.lang.reflect.Type toResolve, java.util.Collection<java.lang.reflect.TypeVariable> visitedTypeVariables) {
        java.lang.reflect.Type upperBound;
        while (toResolve instanceof java.lang.reflect.TypeVariable) {
            java.lang.reflect.TypeVariable<?> typeVariable = (java.lang.reflect.TypeVariable) toResolve;
            if (visitedTypeVariables.contains(typeVariable)) {
                return toResolve;
            }
            visitedTypeVariables.add(typeVariable);
            toResolve = resolveTypeVariable(context, contextRawType, typeVariable);
            if (toResolve == typeVariable) {
                return toResolve;
            }
        }
        if ((toResolve instanceof java.lang.Class) && ((java.lang.Class) toResolve).isArray()) {
            java.lang.Class<?> original = (java.lang.Class) toResolve;
            java.lang.reflect.Type componentType = original.getComponentType();
            java.lang.reflect.Type newComponentType = resolve(context, contextRawType, componentType, visitedTypeVariables);
            if (componentType == newComponentType) {
                return original;
            }
            return arrayOf(newComponentType);
        }
        if (toResolve instanceof java.lang.reflect.GenericArrayType) {
            java.lang.reflect.GenericArrayType original2 = (java.lang.reflect.GenericArrayType) toResolve;
            java.lang.reflect.Type componentType2 = original2.getGenericComponentType();
            java.lang.reflect.Type newComponentType2 = resolve(context, contextRawType, componentType2, visitedTypeVariables);
            if (componentType2 == newComponentType2) {
                return original2;
            }
            return arrayOf(newComponentType2);
        }
        if (toResolve instanceof java.lang.reflect.ParameterizedType) {
            java.lang.reflect.ParameterizedType original3 = (java.lang.reflect.ParameterizedType) toResolve;
            java.lang.reflect.Type ownerType = original3.getOwnerType();
            java.lang.reflect.Type newOwnerType = resolve(context, contextRawType, ownerType, visitedTypeVariables);
            boolean changed = newOwnerType != ownerType;
            java.lang.reflect.Type[] args = original3.getActualTypeArguments();
            int length = args.length;
            for (int t = 0; t < length; t++) {
                java.lang.reflect.Type resolvedTypeArgument = resolve(context, contextRawType, args[t], visitedTypeVariables);
                if (resolvedTypeArgument != args[t]) {
                    if (!changed) {
                        args = (java.lang.reflect.Type[]) args.clone();
                        changed = true;
                    }
                    args[t] = resolvedTypeArgument;
                }
            }
            if (changed) {
                return newParameterizedTypeWithOwner(newOwnerType, original3.getRawType(), args);
            }
            return original3;
        }
        if (toResolve instanceof java.lang.reflect.WildcardType) {
            java.lang.reflect.WildcardType original4 = (java.lang.reflect.WildcardType) toResolve;
            java.lang.reflect.Type[] originalLowerBound = original4.getLowerBounds();
            java.lang.reflect.Type[] originalUpperBound = original4.getUpperBounds();
            if (originalLowerBound.length == 1) {
                java.lang.reflect.Type lowerBound = resolve(context, contextRawType, originalLowerBound[0], visitedTypeVariables);
                if (lowerBound != originalLowerBound[0]) {
                    return supertypeOf(lowerBound);
                }
            } else if (originalUpperBound.length == 1 && (upperBound = resolve(context, contextRawType, originalUpperBound[0], visitedTypeVariables)) != originalUpperBound[0]) {
                return subtypeOf(upperBound);
            }
            return original4;
        }
        return toResolve;
    }

    static java.lang.reflect.Type resolveTypeVariable(java.lang.reflect.Type context, java.lang.Class<?> contextRawType, java.lang.reflect.TypeVariable<?> unknown) {
        java.lang.Class<?> declaredByRaw = declaringClassOf(unknown);
        if (declaredByRaw == null) {
            return unknown;
        }
        java.lang.reflect.Type declaredBy = getGenericSupertype(context, contextRawType, declaredByRaw);
        if (declaredBy instanceof java.lang.reflect.ParameterizedType) {
            int index = indexOf(declaredByRaw.getTypeParameters(), unknown);
            return ((java.lang.reflect.ParameterizedType) declaredBy).getActualTypeArguments()[index];
        }
        return unknown;
    }

    private static int indexOf(java.lang.Object[] array, java.lang.Object toFind) {
        int length = array.length;
        for (int i = 0; i < length; i++) {
            if (toFind.equals(array[i])) {
                return i;
            }
        }
        throw new java.util.NoSuchElementException();
    }

    private static java.lang.Class<?> declaringClassOf(java.lang.reflect.TypeVariable<?> typeVariable) {
        java.lang.reflect.GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof java.lang.Class) {
            return (java.lang.Class) genericDeclaration;
        }
        return null;
    }

    static void checkNotPrimitive(java.lang.reflect.Type type) {
        com.google.gson.internal.C$Gson$Preconditions.checkArgument(((type instanceof java.lang.Class) && ((java.lang.Class) type).isPrimitive()) ? false : true);
    }

    /* compiled from: $Gson$Types.java */
    /* renamed from: com.google.gson.internal.$Gson$Types$ParameterizedTypeImpl */
    private static final class ParameterizedTypeImpl implements java.lang.reflect.ParameterizedType, java.io.Serializable {
        private static final long serialVersionUID = 0;
        private final java.lang.reflect.Type ownerType;
        private final java.lang.reflect.Type rawType;
        private final java.lang.reflect.Type[] typeArguments;

        public ParameterizedTypeImpl(java.lang.reflect.Type ownerType, java.lang.reflect.Type rawType, java.lang.reflect.Type... typeArguments) {
            if (rawType instanceof java.lang.Class) {
                java.lang.Class<?> rawTypeAsClass = (java.lang.Class) rawType;
                boolean isStaticOrTopLevelClass = java.lang.reflect.Modifier.isStatic(rawTypeAsClass.getModifiers()) || rawTypeAsClass.getEnclosingClass() == null;
                com.google.gson.internal.C$Gson$Preconditions.checkArgument(ownerType != null || isStaticOrTopLevelClass);
            }
            this.ownerType = ownerType == null ? null : com.google.gson.internal.C$Gson$Types.canonicalize(ownerType);
            this.rawType = com.google.gson.internal.C$Gson$Types.canonicalize(rawType);
            java.lang.reflect.Type[] typeArr = (java.lang.reflect.Type[]) typeArguments.clone();
            this.typeArguments = typeArr;
            int length = typeArr.length;
            for (int t = 0; t < length; t++) {
                com.google.gson.internal.C$Gson$Preconditions.checkNotNull(this.typeArguments[t]);
                com.google.gson.internal.C$Gson$Types.checkNotPrimitive(this.typeArguments[t]);
                java.lang.reflect.Type[] typeArr2 = this.typeArguments;
                typeArr2[t] = com.google.gson.internal.C$Gson$Types.canonicalize(typeArr2[t]);
            }
        }

        @Override // java.lang.reflect.ParameterizedType
        public java.lang.reflect.Type[] getActualTypeArguments() {
            return (java.lang.reflect.Type[]) this.typeArguments.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public java.lang.reflect.Type getRawType() {
            return this.rawType;
        }

        @Override // java.lang.reflect.ParameterizedType
        public java.lang.reflect.Type getOwnerType() {
            return this.ownerType;
        }

        public boolean equals(java.lang.Object other) {
            return (other instanceof java.lang.reflect.ParameterizedType) && com.google.gson.internal.C$Gson$Types.equals(this, (java.lang.reflect.ParameterizedType) other);
        }

        public int hashCode() {
            return (java.util.Arrays.hashCode(this.typeArguments) ^ this.rawType.hashCode()) ^ com.google.gson.internal.C$Gson$Types.hashCodeOrZero(this.ownerType);
        }

        public java.lang.String toString() {
            int length = this.typeArguments.length;
            if (length == 0) {
                return com.google.gson.internal.C$Gson$Types.typeToString(this.rawType);
            }
            java.lang.StringBuilder stringBuilder = new java.lang.StringBuilder((length + 1) * 30);
            stringBuilder.append(com.google.gson.internal.C$Gson$Types.typeToString(this.rawType)).append("<").append(com.google.gson.internal.C$Gson$Types.typeToString(this.typeArguments[0]));
            for (int i = 1; i < length; i++) {
                stringBuilder.append(", ").append(com.google.gson.internal.C$Gson$Types.typeToString(this.typeArguments[i]));
            }
            return stringBuilder.append(">").toString();
        }
    }

    /* compiled from: $Gson$Types.java */
    /* renamed from: com.google.gson.internal.$Gson$Types$GenericArrayTypeImpl */
    private static final class GenericArrayTypeImpl implements java.lang.reflect.GenericArrayType, java.io.Serializable {
        private static final long serialVersionUID = 0;
        private final java.lang.reflect.Type componentType;

        public GenericArrayTypeImpl(java.lang.reflect.Type componentType) {
            this.componentType = com.google.gson.internal.C$Gson$Types.canonicalize(componentType);
        }

        @Override // java.lang.reflect.GenericArrayType
        public java.lang.reflect.Type getGenericComponentType() {
            return this.componentType;
        }

        public boolean equals(java.lang.Object o) {
            return (o instanceof java.lang.reflect.GenericArrayType) && com.google.gson.internal.C$Gson$Types.equals(this, (java.lang.reflect.GenericArrayType) o);
        }

        public int hashCode() {
            return this.componentType.hashCode();
        }

        public java.lang.String toString() {
            return com.google.gson.internal.C$Gson$Types.typeToString(this.componentType) + "[]";
        }
    }

    /* compiled from: $Gson$Types.java */
    /* renamed from: com.google.gson.internal.$Gson$Types$WildcardTypeImpl */
    private static final class WildcardTypeImpl implements java.lang.reflect.WildcardType, java.io.Serializable {
        private static final long serialVersionUID = 0;
        private final java.lang.reflect.Type lowerBound;
        private final java.lang.reflect.Type upperBound;

        public WildcardTypeImpl(java.lang.reflect.Type[] upperBounds, java.lang.reflect.Type[] lowerBounds) {
            com.google.gson.internal.C$Gson$Preconditions.checkArgument(lowerBounds.length <= 1);
            com.google.gson.internal.C$Gson$Preconditions.checkArgument(upperBounds.length == 1);
            if (lowerBounds.length == 1) {
                com.google.gson.internal.C$Gson$Preconditions.checkNotNull(lowerBounds[0]);
                com.google.gson.internal.C$Gson$Types.checkNotPrimitive(lowerBounds[0]);
                com.google.gson.internal.C$Gson$Preconditions.checkArgument(upperBounds[0] == java.lang.Object.class);
                this.lowerBound = com.google.gson.internal.C$Gson$Types.canonicalize(lowerBounds[0]);
                this.upperBound = java.lang.Object.class;
                return;
            }
            com.google.gson.internal.C$Gson$Preconditions.checkNotNull(upperBounds[0]);
            com.google.gson.internal.C$Gson$Types.checkNotPrimitive(upperBounds[0]);
            this.lowerBound = null;
            this.upperBound = com.google.gson.internal.C$Gson$Types.canonicalize(upperBounds[0]);
        }

        @Override // java.lang.reflect.WildcardType
        public java.lang.reflect.Type[] getUpperBounds() {
            return new java.lang.reflect.Type[]{this.upperBound};
        }

        @Override // java.lang.reflect.WildcardType
        public java.lang.reflect.Type[] getLowerBounds() {
            java.lang.reflect.Type type = this.lowerBound;
            return type != null ? new java.lang.reflect.Type[]{type} : com.google.gson.internal.C$Gson$Types.EMPTY_TYPE_ARRAY;
        }

        public boolean equals(java.lang.Object other) {
            return (other instanceof java.lang.reflect.WildcardType) && com.google.gson.internal.C$Gson$Types.equals(this, (java.lang.reflect.WildcardType) other);
        }

        public int hashCode() {
            java.lang.reflect.Type type = this.lowerBound;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.upperBound.hashCode() + 31);
        }

        public java.lang.String toString() {
            if (this.lowerBound != null) {
                return "? super " + com.google.gson.internal.C$Gson$Types.typeToString(this.lowerBound);
            }
            if (this.upperBound == java.lang.Object.class) {
                return "?";
            }
            return "? extends " + com.google.gson.internal.C$Gson$Types.typeToString(this.upperBound);
        }
    }
}
