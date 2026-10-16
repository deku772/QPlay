package com.google.crypto.tink.shaded.protobuf;

/* loaded from: E:\WorkBuddySpace\MiAuto\source\app\libs\icar-sdk.dex */
public enum FieldType {
    DOUBLE(0, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.SCALAR, com.google.crypto.tink.shaded.protobuf.JavaType.DOUBLE),
    FLOAT(1, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.SCALAR, com.google.crypto.tink.shaded.protobuf.JavaType.FLOAT),
    INT64(2, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.SCALAR, com.google.crypto.tink.shaded.protobuf.JavaType.LONG),
    UINT64(3, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.SCALAR, com.google.crypto.tink.shaded.protobuf.JavaType.LONG),
    INT32(4, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.SCALAR, com.google.crypto.tink.shaded.protobuf.JavaType.INT),
    FIXED64(5, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.SCALAR, com.google.crypto.tink.shaded.protobuf.JavaType.LONG),
    FIXED32(6, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.SCALAR, com.google.crypto.tink.shaded.protobuf.JavaType.INT),
    BOOL(7, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.SCALAR, com.google.crypto.tink.shaded.protobuf.JavaType.BOOLEAN),
    STRING(8, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.SCALAR, com.google.crypto.tink.shaded.protobuf.JavaType.STRING),
    MESSAGE(9, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.SCALAR, com.google.crypto.tink.shaded.protobuf.JavaType.MESSAGE),
    BYTES(10, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.SCALAR, com.google.crypto.tink.shaded.protobuf.JavaType.BYTE_STRING),
    UINT32(11, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.SCALAR, com.google.crypto.tink.shaded.protobuf.JavaType.INT),
    ENUM(12, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.SCALAR, com.google.crypto.tink.shaded.protobuf.JavaType.ENUM),
    SFIXED32(13, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.SCALAR, com.google.crypto.tink.shaded.protobuf.JavaType.INT),
    SFIXED64(14, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.SCALAR, com.google.crypto.tink.shaded.protobuf.JavaType.LONG),
    SINT32(15, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.SCALAR, com.google.crypto.tink.shaded.protobuf.JavaType.INT),
    SINT64(16, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.SCALAR, com.google.crypto.tink.shaded.protobuf.JavaType.LONG),
    GROUP(17, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.SCALAR, com.google.crypto.tink.shaded.protobuf.JavaType.MESSAGE),
    DOUBLE_LIST(18, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.DOUBLE),
    FLOAT_LIST(19, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.FLOAT),
    INT64_LIST(20, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.LONG),
    UINT64_LIST(21, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.LONG),
    INT32_LIST(22, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.INT),
    FIXED64_LIST(23, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.LONG),
    FIXED32_LIST(24, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.INT),
    BOOL_LIST(25, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.BOOLEAN),
    STRING_LIST(26, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.STRING),
    MESSAGE_LIST(27, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.MESSAGE),
    BYTES_LIST(28, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.BYTE_STRING),
    UINT32_LIST(29, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.INT),
    ENUM_LIST(30, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.ENUM),
    SFIXED32_LIST(31, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.INT),
    SFIXED64_LIST(32, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.LONG),
    SINT32_LIST(33, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.INT),
    SINT64_LIST(34, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.LONG),
    DOUBLE_LIST_PACKED(35, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.PACKED_VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.DOUBLE),
    FLOAT_LIST_PACKED(36, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.PACKED_VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.FLOAT),
    INT64_LIST_PACKED(37, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.PACKED_VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.LONG),
    UINT64_LIST_PACKED(38, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.PACKED_VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.LONG),
    INT32_LIST_PACKED(39, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.PACKED_VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.INT),
    FIXED64_LIST_PACKED(40, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.PACKED_VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.LONG),
    FIXED32_LIST_PACKED(41, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.PACKED_VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.INT),
    BOOL_LIST_PACKED(42, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.PACKED_VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.BOOLEAN),
    UINT32_LIST_PACKED(43, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.PACKED_VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.INT),
    ENUM_LIST_PACKED(44, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.PACKED_VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.ENUM),
    SFIXED32_LIST_PACKED(45, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.PACKED_VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.INT),
    SFIXED64_LIST_PACKED(46, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.PACKED_VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.LONG),
    SINT32_LIST_PACKED(47, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.PACKED_VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.INT),
    SINT64_LIST_PACKED(48, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.PACKED_VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.LONG),
    GROUP_LIST(49, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.VECTOR, com.google.crypto.tink.shaded.protobuf.JavaType.MESSAGE),
    MAP(50, com.google.crypto.tink.shaded.protobuf.FieldType.Collection.MAP, com.google.crypto.tink.shaded.protobuf.JavaType.VOID);

    private static final java.lang.reflect.Type[] EMPTY_TYPES = new java.lang.reflect.Type[0];
    private static final com.google.crypto.tink.shaded.protobuf.FieldType[] VALUES;
    private final com.google.crypto.tink.shaded.protobuf.FieldType.Collection collection;
    private final java.lang.Class<?> elementType;
    private final int id;
    private final com.google.crypto.tink.shaded.protobuf.JavaType javaType;
    private final boolean primitiveScalar;

    static {
        com.google.crypto.tink.shaded.protobuf.FieldType[] values = values();
        VALUES = new com.google.crypto.tink.shaded.protobuf.FieldType[values.length];
        for (com.google.crypto.tink.shaded.protobuf.FieldType type : values) {
            VALUES[type.id] = type;
        }
    }

    FieldType(int id, com.google.crypto.tink.shaded.protobuf.FieldType.Collection collection, com.google.crypto.tink.shaded.protobuf.JavaType javaType) {
        int i;
        this.id = id;
        this.collection = collection;
        this.javaType = javaType;
        int i2 = com.google.crypto.tink.shaded.protobuf.FieldType.AnonymousClass1.$SwitchMap$com$google$protobuf$FieldType$Collection[collection.ordinal()];
        if (i2 == 1 || i2 == 2) {
            this.elementType = javaType.getBoxedType();
        } else {
            this.elementType = null;
        }
        boolean primitiveScalar = false;
        if (collection == com.google.crypto.tink.shaded.protobuf.FieldType.Collection.SCALAR && (i = com.google.crypto.tink.shaded.protobuf.FieldType.AnonymousClass1.$SwitchMap$com$google$protobuf$JavaType[javaType.ordinal()]) != 1 && i != 2 && i != 3) {
            primitiveScalar = true;
        }
        this.primitiveScalar = primitiveScalar;
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.FieldType$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$FieldType$Collection;
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$JavaType;

        static {
            int[] iArr = new int[com.google.crypto.tink.shaded.protobuf.JavaType.values().length];
            $SwitchMap$com$google$protobuf$JavaType = iArr;
            try {
                iArr[com.google.crypto.tink.shaded.protobuf.JavaType.BYTE_STRING.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$protobuf$JavaType[com.google.crypto.tink.shaded.protobuf.JavaType.MESSAGE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$protobuf$JavaType[com.google.crypto.tink.shaded.protobuf.JavaType.STRING.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e3) {
            }
            int[] iArr2 = new int[com.google.crypto.tink.shaded.protobuf.FieldType.Collection.values().length];
            $SwitchMap$com$google$protobuf$FieldType$Collection = iArr2;
            try {
                iArr2[com.google.crypto.tink.shaded.protobuf.FieldType.Collection.MAP.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$protobuf$FieldType$Collection[com.google.crypto.tink.shaded.protobuf.FieldType.Collection.VECTOR.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$protobuf$FieldType$Collection[com.google.crypto.tink.shaded.protobuf.FieldType.Collection.SCALAR.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError e6) {
            }
        }
    }

    public int id() {
        return this.id;
    }

    public com.google.crypto.tink.shaded.protobuf.JavaType getJavaType() {
        return this.javaType;
    }

    public boolean isPacked() {
        return com.google.crypto.tink.shaded.protobuf.FieldType.Collection.PACKED_VECTOR.equals(this.collection);
    }

    public boolean isPrimitiveScalar() {
        return this.primitiveScalar;
    }

    public boolean isScalar() {
        return this.collection == com.google.crypto.tink.shaded.protobuf.FieldType.Collection.SCALAR;
    }

    public boolean isList() {
        return this.collection.isList();
    }

    public boolean isMap() {
        return this.collection == com.google.crypto.tink.shaded.protobuf.FieldType.Collection.MAP;
    }

    public boolean isValidForField(java.lang.reflect.Field field) {
        if (com.google.crypto.tink.shaded.protobuf.FieldType.Collection.VECTOR.equals(this.collection)) {
            return isValidForList(field);
        }
        return this.javaType.getType().isAssignableFrom(field.getType());
    }

    private boolean isValidForList(java.lang.reflect.Field field) {
        java.lang.Class<?> clazz = field.getType();
        if (!this.javaType.getType().isAssignableFrom(clazz)) {
            return false;
        }
        java.lang.reflect.Type[] types = EMPTY_TYPES;
        java.lang.reflect.Type genericType = field.getGenericType();
        if (genericType instanceof java.lang.reflect.ParameterizedType) {
            types = ((java.lang.reflect.ParameterizedType) field.getGenericType()).getActualTypeArguments();
        }
        java.lang.reflect.Type listParameter = getListParameter(clazz, types);
        if (!(listParameter instanceof java.lang.Class)) {
            return true;
        }
        return this.elementType.isAssignableFrom((java.lang.Class) listParameter);
    }

    public static com.google.crypto.tink.shaded.protobuf.FieldType forId(int id) {
        if (id < 0) {
            return null;
        }
        com.google.crypto.tink.shaded.protobuf.FieldType[] fieldTypeArr = VALUES;
        if (id >= fieldTypeArr.length) {
            return null;
        }
        return fieldTypeArr[id];
    }

    private static java.lang.reflect.Type getGenericSuperList(java.lang.Class<?> clazz) {
        java.lang.reflect.Type[] genericInterfaces = clazz.getGenericInterfaces();
        for (java.lang.reflect.Type genericInterface : genericInterfaces) {
            if (genericInterface instanceof java.lang.reflect.ParameterizedType) {
                java.lang.reflect.ParameterizedType parameterizedType = (java.lang.reflect.ParameterizedType) genericInterface;
                java.lang.Class<?> rawType = (java.lang.Class) parameterizedType.getRawType();
                if (java.util.List.class.isAssignableFrom(rawType)) {
                    return genericInterface;
                }
            }
        }
        java.lang.reflect.Type type = clazz.getGenericSuperclass();
        if (type instanceof java.lang.reflect.ParameterizedType) {
            java.lang.reflect.ParameterizedType parameterizedType2 = (java.lang.reflect.ParameterizedType) type;
            java.lang.Class<?> rawType2 = (java.lang.Class) parameterizedType2.getRawType();
            if (java.util.List.class.isAssignableFrom(rawType2)) {
                return type;
            }
            return null;
        }
        return null;
    }

    private static java.lang.reflect.Type getListParameter(java.lang.Class<?> clazz, java.lang.reflect.Type[] realTypes) {
        while (true) {
            int i = 0;
            if (clazz != java.util.List.class) {
                java.lang.reflect.Type genericType = getGenericSuperList(clazz);
                if (genericType instanceof java.lang.reflect.ParameterizedType) {
                    java.lang.reflect.ParameterizedType parameterizedType = (java.lang.reflect.ParameterizedType) genericType;
                    java.lang.reflect.Type[] superArgs = parameterizedType.getActualTypeArguments();
                    for (int i2 = 0; i2 < superArgs.length; i2++) {
                        java.lang.reflect.Type superArg = superArgs[i2];
                        if (superArg instanceof java.lang.reflect.TypeVariable) {
                            java.lang.reflect.TypeVariable<?>[] clazzParams = clazz.getTypeParameters();
                            if (realTypes.length != clazzParams.length) {
                                throw new java.lang.RuntimeException("Type array mismatch");
                            }
                            boolean foundReplacement = false;
                            int j = 0;
                            while (true) {
                                if (j >= clazzParams.length) {
                                    break;
                                }
                                if (superArg != clazzParams[j]) {
                                    j++;
                                } else {
                                    java.lang.reflect.Type realType = realTypes[j];
                                    superArgs[i2] = realType;
                                    foundReplacement = true;
                                    break;
                                }
                            }
                            if (!foundReplacement) {
                                throw new java.lang.RuntimeException("Unable to find replacement for " + superArg);
                            }
                        }
                    }
                    java.lang.Class<?> parent = (java.lang.Class) parameterizedType.getRawType();
                    realTypes = superArgs;
                    clazz = parent;
                } else {
                    realTypes = EMPTY_TYPES;
                    java.lang.Class<?>[] interfaces = clazz.getInterfaces();
                    int length = interfaces.length;
                    while (true) {
                        if (i < length) {
                            java.lang.Class<?> iface = interfaces[i];
                            if (!java.util.List.class.isAssignableFrom(iface)) {
                                i++;
                            } else {
                                clazz = iface;
                                break;
                            }
                        } else {
                            clazz = clazz.getSuperclass();
                            break;
                        }
                    }
                }
            } else {
                if (realTypes.length != 1) {
                    throw new java.lang.RuntimeException("Unable to identify parameter type for List<T>");
                }
                return realTypes[0];
            }
        }
    }

    enum Collection {
        SCALAR(false),
        VECTOR(true),
        PACKED_VECTOR(true),
        MAP(false);

        private final boolean isList;

        Collection(boolean isList) {
            this.isList = isList;
        }

        public boolean isList() {
            return this.isList;
        }
    }
}
