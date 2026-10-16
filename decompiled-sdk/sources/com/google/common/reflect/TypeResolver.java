package com.google.common.reflect;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public final class TypeResolver {
    private final com.google.common.reflect.TypeResolver.TypeTable typeTable;

    public TypeResolver() {
        this.typeTable = new com.google.common.reflect.TypeResolver.TypeTable();
    }

    private TypeResolver(com.google.common.reflect.TypeResolver.TypeTable typeTable) {
        this.typeTable = typeTable;
    }

    static com.google.common.reflect.TypeResolver covariantly(java.lang.reflect.Type contextType) {
        return new com.google.common.reflect.TypeResolver().where(com.google.common.reflect.TypeResolver.TypeMappingIntrospector.getTypeMappings(contextType));
    }

    static com.google.common.reflect.TypeResolver invariantly(java.lang.reflect.Type contextType) {
        java.lang.reflect.Type invariantContext = com.google.common.reflect.TypeResolver.WildcardCapturer.INSTANCE.capture(contextType);
        return new com.google.common.reflect.TypeResolver().where(com.google.common.reflect.TypeResolver.TypeMappingIntrospector.getTypeMappings(invariantContext));
    }

    public com.google.common.reflect.TypeResolver where(java.lang.reflect.Type formal, java.lang.reflect.Type actual) {
        java.util.Map<com.google.common.reflect.TypeResolver.TypeVariableKey, java.lang.reflect.Type> mappings = com.google.common.collect.Maps.newHashMap();
        populateTypeMappings(mappings, (java.lang.reflect.Type) com.google.common.base.Preconditions.checkNotNull(formal), (java.lang.reflect.Type) com.google.common.base.Preconditions.checkNotNull(actual));
        return where(mappings);
    }

    com.google.common.reflect.TypeResolver where(java.util.Map<com.google.common.reflect.TypeResolver.TypeVariableKey, ? extends java.lang.reflect.Type> mappings) {
        return new com.google.common.reflect.TypeResolver(this.typeTable.where(mappings));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void populateTypeMappings(final java.util.Map<com.google.common.reflect.TypeResolver.TypeVariableKey, java.lang.reflect.Type> mappings, java.lang.reflect.Type from, final java.lang.reflect.Type to) {
        if (from.equals(to)) {
            return;
        }
        new com.google.common.reflect.TypeVisitor() { // from class: com.google.common.reflect.TypeResolver.1
            @Override // com.google.common.reflect.TypeVisitor
            void visitTypeVariable(java.lang.reflect.TypeVariable<?> typeVariable) {
                mappings.put(new com.google.common.reflect.TypeResolver.TypeVariableKey(typeVariable), to);
            }

            @Override // com.google.common.reflect.TypeVisitor
            void visitWildcardType(java.lang.reflect.WildcardType fromWildcardType) {
                java.lang.reflect.Type type = to;
                if (!(type instanceof java.lang.reflect.WildcardType)) {
                    return;
                }
                java.lang.reflect.WildcardType toWildcardType = (java.lang.reflect.WildcardType) type;
                java.lang.reflect.Type[] fromUpperBounds = fromWildcardType.getUpperBounds();
                java.lang.reflect.Type[] toUpperBounds = toWildcardType.getUpperBounds();
                java.lang.reflect.Type[] fromLowerBounds = fromWildcardType.getLowerBounds();
                java.lang.reflect.Type[] toLowerBounds = toWildcardType.getLowerBounds();
                com.google.common.base.Preconditions.checkArgument(fromUpperBounds.length == toUpperBounds.length && fromLowerBounds.length == toLowerBounds.length, "Incompatible type: %s vs. %s", fromWildcardType, to);
                for (int i = 0; i < fromUpperBounds.length; i++) {
                    com.google.common.reflect.TypeResolver.populateTypeMappings(mappings, fromUpperBounds[i], toUpperBounds[i]);
                }
                for (int i2 = 0; i2 < fromLowerBounds.length; i2++) {
                    com.google.common.reflect.TypeResolver.populateTypeMappings(mappings, fromLowerBounds[i2], toLowerBounds[i2]);
                }
            }

            @Override // com.google.common.reflect.TypeVisitor
            void visitParameterizedType(java.lang.reflect.ParameterizedType fromParameterizedType) {
                java.lang.reflect.Type type = to;
                if (!(type instanceof java.lang.reflect.WildcardType)) {
                    java.lang.reflect.ParameterizedType toParameterizedType = (java.lang.reflect.ParameterizedType) com.google.common.reflect.TypeResolver.expectArgument(java.lang.reflect.ParameterizedType.class, type);
                    if (fromParameterizedType.getOwnerType() != null && toParameterizedType.getOwnerType() != null) {
                        com.google.common.reflect.TypeResolver.populateTypeMappings(mappings, fromParameterizedType.getOwnerType(), toParameterizedType.getOwnerType());
                    }
                    com.google.common.base.Preconditions.checkArgument(fromParameterizedType.getRawType().equals(toParameterizedType.getRawType()), "Inconsistent raw type: %s vs. %s", fromParameterizedType, to);
                    java.lang.reflect.Type[] fromArgs = fromParameterizedType.getActualTypeArguments();
                    java.lang.reflect.Type[] toArgs = toParameterizedType.getActualTypeArguments();
                    com.google.common.base.Preconditions.checkArgument(fromArgs.length == toArgs.length, "%s not compatible with %s", fromParameterizedType, toParameterizedType);
                    for (int i = 0; i < fromArgs.length; i++) {
                        com.google.common.reflect.TypeResolver.populateTypeMappings(mappings, fromArgs[i], toArgs[i]);
                    }
                }
            }

            @Override // com.google.common.reflect.TypeVisitor
            void visitGenericArrayType(java.lang.reflect.GenericArrayType fromArrayType) {
                java.lang.reflect.Type type = to;
                if (type instanceof java.lang.reflect.WildcardType) {
                    return;
                }
                java.lang.reflect.Type componentType = com.google.common.reflect.Types.getComponentType(type);
                com.google.common.base.Preconditions.checkArgument(componentType != null, "%s is not an array type.", to);
                com.google.common.reflect.TypeResolver.populateTypeMappings(mappings, fromArrayType.getGenericComponentType(), componentType);
            }

            @Override // com.google.common.reflect.TypeVisitor
            void visitClass(java.lang.Class<?> fromClass) {
                if (to instanceof java.lang.reflect.WildcardType) {
                    return;
                }
                java.lang.String strValueOf = java.lang.String.valueOf(fromClass);
                java.lang.String strValueOf2 = java.lang.String.valueOf(to);
                throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 25 + java.lang.String.valueOf(strValueOf2).length()).append("No type mapping from ").append(strValueOf).append(" to ").append(strValueOf2).toString());
            }
        }.visit(from);
    }

    public java.lang.reflect.Type resolveType(java.lang.reflect.Type type) {
        com.google.common.base.Preconditions.checkNotNull(type);
        if (type instanceof java.lang.reflect.TypeVariable) {
            return this.typeTable.resolve((java.lang.reflect.TypeVariable) type);
        }
        if (type instanceof java.lang.reflect.ParameterizedType) {
            return resolveParameterizedType((java.lang.reflect.ParameterizedType) type);
        }
        if (type instanceof java.lang.reflect.GenericArrayType) {
            return resolveGenericArrayType((java.lang.reflect.GenericArrayType) type);
        }
        if (type instanceof java.lang.reflect.WildcardType) {
            return resolveWildcardType((java.lang.reflect.WildcardType) type);
        }
        return type;
    }

    java.lang.reflect.Type[] resolveTypesInPlace(java.lang.reflect.Type[] types) {
        for (int i = 0; i < types.length; i++) {
            types[i] = resolveType(types[i]);
        }
        return types;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public java.lang.reflect.Type[] resolveTypes(java.lang.reflect.Type[] types) {
        java.lang.reflect.Type[] result = new java.lang.reflect.Type[types.length];
        for (int i = 0; i < types.length; i++) {
            result[i] = resolveType(types[i]);
        }
        return result;
    }

    private java.lang.reflect.WildcardType resolveWildcardType(java.lang.reflect.WildcardType type) {
        java.lang.reflect.Type[] lowerBounds = type.getLowerBounds();
        java.lang.reflect.Type[] upperBounds = type.getUpperBounds();
        return new com.google.common.reflect.Types.WildcardTypeImpl(resolveTypes(lowerBounds), resolveTypes(upperBounds));
    }

    private java.lang.reflect.Type resolveGenericArrayType(java.lang.reflect.GenericArrayType type) {
        java.lang.reflect.Type componentType = type.getGenericComponentType();
        java.lang.reflect.Type resolvedComponentType = resolveType(componentType);
        return com.google.common.reflect.Types.newArrayType(resolvedComponentType);
    }

    private java.lang.reflect.ParameterizedType resolveParameterizedType(java.lang.reflect.ParameterizedType type) {
        java.lang.reflect.Type owner = type.getOwnerType();
        java.lang.reflect.Type resolvedOwner = owner == null ? null : resolveType(owner);
        java.lang.reflect.Type resolvedRawType = resolveType(type.getRawType());
        java.lang.reflect.Type[] args = type.getActualTypeArguments();
        java.lang.reflect.Type[] resolvedArgs = resolveTypes(args);
        return com.google.common.reflect.Types.newParameterizedTypeWithOwner(resolvedOwner, (java.lang.Class) resolvedRawType, resolvedArgs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> T expectArgument(java.lang.Class<T> type, java.lang.Object arg) {
        try {
            return type.cast(arg);
        } catch (java.lang.ClassCastException e) {
            java.lang.String strValueOf = java.lang.String.valueOf(arg);
            java.lang.String simpleName = type.getSimpleName();
            throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 10 + java.lang.String.valueOf(simpleName).length()).append(strValueOf).append(" is not a ").append(simpleName).toString());
        }
    }

    private static class TypeTable {
        private final com.google.common.collect.ImmutableMap<com.google.common.reflect.TypeResolver.TypeVariableKey, java.lang.reflect.Type> map;

        TypeTable() {
            this.map = com.google.common.collect.ImmutableMap.of();
        }

        private TypeTable(com.google.common.collect.ImmutableMap<com.google.common.reflect.TypeResolver.TypeVariableKey, java.lang.reflect.Type> map) {
            this.map = map;
        }

        final com.google.common.reflect.TypeResolver.TypeTable where(java.util.Map<com.google.common.reflect.TypeResolver.TypeVariableKey, ? extends java.lang.reflect.Type> mappings) {
            com.google.common.collect.ImmutableMap.Builder<com.google.common.reflect.TypeResolver.TypeVariableKey, java.lang.reflect.Type> builder = com.google.common.collect.ImmutableMap.builder();
            builder.putAll(this.map);
            for (java.util.Map.Entry<com.google.common.reflect.TypeResolver.TypeVariableKey, ? extends java.lang.reflect.Type> mapping : mappings.entrySet()) {
                com.google.common.reflect.TypeResolver.TypeVariableKey variable = mapping.getKey();
                java.lang.reflect.Type type = mapping.getValue();
                com.google.common.base.Preconditions.checkArgument(!variable.equalsType(type), "Type variable %s bound to itself", variable);
                builder.put(variable, type);
            }
            return new com.google.common.reflect.TypeResolver.TypeTable(builder.build());
        }

        final java.lang.reflect.Type resolve(final java.lang.reflect.TypeVariable<?> var) {
            com.google.common.reflect.TypeResolver.TypeTable guarded = new com.google.common.reflect.TypeResolver.TypeTable(this) { // from class: com.google.common.reflect.TypeResolver.TypeTable.1
                @Override // com.google.common.reflect.TypeResolver.TypeTable
                public java.lang.reflect.Type resolveInternal(java.lang.reflect.TypeVariable<?> intermediateVar, com.google.common.reflect.TypeResolver.TypeTable forDependent) {
                    if (intermediateVar.getGenericDeclaration().equals(var.getGenericDeclaration())) {
                        return intermediateVar;
                    }
                    return this.resolveInternal(intermediateVar, forDependent);
                }
            };
            return resolveInternal(var, guarded);
        }

        java.lang.reflect.Type resolveInternal(java.lang.reflect.TypeVariable<?> var, com.google.common.reflect.TypeResolver.TypeTable forDependants) {
            java.lang.reflect.Type type = this.map.get(new com.google.common.reflect.TypeResolver.TypeVariableKey(var));
            if (type == null) {
                java.lang.reflect.Type[] bounds = var.getBounds();
                if (bounds.length != 0) {
                    java.lang.reflect.Type[] resolvedBounds = new com.google.common.reflect.TypeResolver(forDependants).resolveTypes(bounds);
                    if (com.google.common.reflect.Types.NativeTypeVariableEquals.NATIVE_TYPE_VARIABLE_ONLY && java.util.Arrays.equals(bounds, resolvedBounds)) {
                        return var;
                    }
                    return com.google.common.reflect.Types.newArtificialTypeVariable(var.getGenericDeclaration(), var.getName(), resolvedBounds);
                }
                return var;
            }
            return new com.google.common.reflect.TypeResolver(forDependants).resolveType(type);
        }
    }

    private static final class TypeMappingIntrospector extends com.google.common.reflect.TypeVisitor {
        private final java.util.Map<com.google.common.reflect.TypeResolver.TypeVariableKey, java.lang.reflect.Type> mappings = com.google.common.collect.Maps.newHashMap();

        private TypeMappingIntrospector() {
        }

        static com.google.common.collect.ImmutableMap<com.google.common.reflect.TypeResolver.TypeVariableKey, java.lang.reflect.Type> getTypeMappings(java.lang.reflect.Type contextType) {
            com.google.common.base.Preconditions.checkNotNull(contextType);
            com.google.common.reflect.TypeResolver.TypeMappingIntrospector introspector = new com.google.common.reflect.TypeResolver.TypeMappingIntrospector();
            introspector.visit(contextType);
            return com.google.common.collect.ImmutableMap.copyOf((java.util.Map) introspector.mappings);
        }

        @Override // com.google.common.reflect.TypeVisitor
        void visitClass(java.lang.Class<?> clazz) {
            visit(clazz.getGenericSuperclass());
            visit(clazz.getGenericInterfaces());
        }

        @Override // com.google.common.reflect.TypeVisitor
        void visitParameterizedType(java.lang.reflect.ParameterizedType parameterizedType) {
            java.lang.Class<?> rawClass = (java.lang.Class) parameterizedType.getRawType();
            java.lang.reflect.TypeVariable<?>[] vars = rawClass.getTypeParameters();
            java.lang.reflect.Type[] typeArgs = parameterizedType.getActualTypeArguments();
            com.google.common.base.Preconditions.checkState(vars.length == typeArgs.length);
            for (int i = 0; i < vars.length; i++) {
                map(new com.google.common.reflect.TypeResolver.TypeVariableKey(vars[i]), typeArgs[i]);
            }
            visit(rawClass);
            visit(parameterizedType.getOwnerType());
        }

        @Override // com.google.common.reflect.TypeVisitor
        void visitTypeVariable(java.lang.reflect.TypeVariable<?> t) {
            visit(t.getBounds());
        }

        @Override // com.google.common.reflect.TypeVisitor
        void visitWildcardType(java.lang.reflect.WildcardType t) {
            visit(t.getUpperBounds());
        }

        private void map(com.google.common.reflect.TypeResolver.TypeVariableKey var, java.lang.reflect.Type arg) {
            if (this.mappings.containsKey(var)) {
                return;
            }
            java.lang.reflect.Type t = arg;
            while (t != null) {
                if (!var.equalsType(t)) {
                    t = this.mappings.get(com.google.common.reflect.TypeResolver.TypeVariableKey.forLookup(t));
                } else {
                    java.lang.reflect.Type x = arg;
                    while (x != null) {
                        x = this.mappings.remove(com.google.common.reflect.TypeResolver.TypeVariableKey.forLookup(x));
                    }
                    return;
                }
            }
            this.mappings.put(var, arg);
        }
    }

    private static class WildcardCapturer {
        static final com.google.common.reflect.TypeResolver.WildcardCapturer INSTANCE = new com.google.common.reflect.TypeResolver.WildcardCapturer();
        private final java.util.concurrent.atomic.AtomicInteger id;

        private WildcardCapturer() {
            this(new java.util.concurrent.atomic.AtomicInteger());
        }

        private WildcardCapturer(java.util.concurrent.atomic.AtomicInteger id) {
            this.id = id;
        }

        final java.lang.reflect.Type capture(java.lang.reflect.Type type) {
            com.google.common.base.Preconditions.checkNotNull(type);
            if ((type instanceof java.lang.Class) || (type instanceof java.lang.reflect.TypeVariable)) {
                return type;
            }
            if (type instanceof java.lang.reflect.GenericArrayType) {
                java.lang.reflect.GenericArrayType arrayType = (java.lang.reflect.GenericArrayType) type;
                return com.google.common.reflect.Types.newArrayType(notForTypeVariable().capture(arrayType.getGenericComponentType()));
            }
            if (type instanceof java.lang.reflect.ParameterizedType) {
                java.lang.reflect.ParameterizedType parameterizedType = (java.lang.reflect.ParameterizedType) type;
                java.lang.Class<?> rawType = (java.lang.Class) parameterizedType.getRawType();
                java.lang.reflect.TypeVariable<?>[] typeVars = rawType.getTypeParameters();
                java.lang.reflect.Type[] typeArgs = parameterizedType.getActualTypeArguments();
                for (int i = 0; i < typeArgs.length; i++) {
                    typeArgs[i] = forTypeVariable(typeVars[i]).capture(typeArgs[i]);
                }
                return com.google.common.reflect.Types.newParameterizedTypeWithOwner(notForTypeVariable().captureNullable(parameterizedType.getOwnerType()), rawType, typeArgs);
            }
            if (type instanceof java.lang.reflect.WildcardType) {
                java.lang.reflect.WildcardType wildcardType = (java.lang.reflect.WildcardType) type;
                java.lang.reflect.Type[] lowerBounds = wildcardType.getLowerBounds();
                if (lowerBounds.length == 0) {
                    return captureAsTypeVariable(wildcardType.getUpperBounds());
                }
                return type;
            }
            throw new java.lang.AssertionError("must have been one of the known types");
        }

        java.lang.reflect.TypeVariable<?> captureAsTypeVariable(java.lang.reflect.Type[] upperBounds) {
            int iIncrementAndGet = this.id.incrementAndGet();
            java.lang.String strJoin = com.google.common.base.Joiner.on('&').join(upperBounds);
            java.lang.String name = new java.lang.StringBuilder(java.lang.String.valueOf(strJoin).length() + 33).append("capture#").append(iIncrementAndGet).append("-of ? extends ").append(strJoin).toString();
            return com.google.common.reflect.Types.newArtificialTypeVariable(com.google.common.reflect.TypeResolver.WildcardCapturer.class, name, upperBounds);
        }

        private com.google.common.reflect.TypeResolver.WildcardCapturer forTypeVariable(final java.lang.reflect.TypeVariable<?> typeParam) {
            return new com.google.common.reflect.TypeResolver.WildcardCapturer(this, this.id) { // from class: com.google.common.reflect.TypeResolver.WildcardCapturer.1
                @Override // com.google.common.reflect.TypeResolver.WildcardCapturer
                java.lang.reflect.TypeVariable<?> captureAsTypeVariable(java.lang.reflect.Type[] upperBounds) {
                    java.util.Set<java.lang.reflect.Type> combined = new java.util.LinkedHashSet<>(java.util.Arrays.asList(upperBounds));
                    combined.addAll(java.util.Arrays.asList(typeParam.getBounds()));
                    if (combined.size() > 1) {
                        combined.remove(java.lang.Object.class);
                    }
                    return super.captureAsTypeVariable((java.lang.reflect.Type[]) combined.toArray(new java.lang.reflect.Type[0]));
                }
            };
        }

        private com.google.common.reflect.TypeResolver.WildcardCapturer notForTypeVariable() {
            return new com.google.common.reflect.TypeResolver.WildcardCapturer(this.id);
        }

        private java.lang.reflect.Type captureNullable(@org.checkerframework.checker.nullness.compatqual.NullableDecl java.lang.reflect.Type type) {
            if (type == null) {
                return null;
            }
            return capture(type);
        }
    }

    static final class TypeVariableKey {
        private final java.lang.reflect.TypeVariable<?> var;

        TypeVariableKey(java.lang.reflect.TypeVariable<?> var) {
            this.var = (java.lang.reflect.TypeVariable) com.google.common.base.Preconditions.checkNotNull(var);
        }

        public int hashCode() {
            return com.google.common.base.Objects.hashCode(this.var.getGenericDeclaration(), this.var.getName());
        }

        public boolean equals(java.lang.Object obj) {
            if (obj instanceof com.google.common.reflect.TypeResolver.TypeVariableKey) {
                com.google.common.reflect.TypeResolver.TypeVariableKey that = (com.google.common.reflect.TypeResolver.TypeVariableKey) obj;
                return equalsTypeVariable(that.var);
            }
            return false;
        }

        public java.lang.String toString() {
            return this.var.toString();
        }

        static com.google.common.reflect.TypeResolver.TypeVariableKey forLookup(java.lang.reflect.Type t) {
            if (t instanceof java.lang.reflect.TypeVariable) {
                return new com.google.common.reflect.TypeResolver.TypeVariableKey((java.lang.reflect.TypeVariable) t);
            }
            return null;
        }

        boolean equalsType(java.lang.reflect.Type type) {
            if (type instanceof java.lang.reflect.TypeVariable) {
                return equalsTypeVariable((java.lang.reflect.TypeVariable) type);
            }
            return false;
        }

        private boolean equalsTypeVariable(java.lang.reflect.TypeVariable<?> that) {
            return this.var.getGenericDeclaration().equals(that.getGenericDeclaration()) && this.var.getName().equals(that.getName());
        }
    }
}
